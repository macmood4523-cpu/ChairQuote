from playwright.sync_api import sync_playwright
from pathlib import Path
with sync_playwright() as pw:
    browser=pw.chromium.launch()
    page=browser.new_page(viewport={'width':360,'height':800})
    page.set_default_timeout(5000)
    errors=[]
    page.on('pageerror',lambda e: errors.append(str(e)))
    page.goto(Path('app/src/main/assets/index.html').resolve().as_uri())
    assert page.inner_text('#total')=='$235.00'
    assert page.evaluate('document.documentElement.scrollWidth <= innerWidth')
    page.screenshot(path='phone.png',full_page=True)
    page.fill('#hours','0')
    assert page.is_disabled('#save')
    page.fill('#hours','2.5')
    page.fill('#brand','My salon')
    page.click('#saveStyle')
    page.fill('dialog input','Festival braids')
    page.click('dialog .primary')
    page.click('#save')
    page.reload()
    page.click('#menu')
    page.fill('dialog input','fest')
    page.click('article button:first-of-type')
    assert page.inner_text('#due')=='$108.00'
    page.click('#share')
    msg=page.input_value('textarea')
    assert 'My salon' in msg and 'Festival braids' in msg and '$135.00' in msg and '$34.00' not in msg
    page.click('dialog .light')
    for trigger in ['#saved','#menu']:
        page.click(trigger)
        page.click('article button:last-child')
        page.click('article button:last-child')
        assert page.locator('article').count()==0
        page.click('dialog .light')
    assert not errors,errors
    browser.close()
