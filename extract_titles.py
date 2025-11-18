from playwright.sync_api import sync_playwright

with sync_playwright() as p:
    browser = p.chromium.launch()
    page = browser.new_page()
    page.goto("https://www.youtube.com/playlist?list=PLW44Ou4bcDZEQ-zH9JnnV9eHpd-6UYfTN")
    page.wait_for_load_state('networkidle')
    
    previous_count = 0
    while True:
        videos = page.query_selector_all('a#video-title')
        if len(videos) >= 64 or len(videos) == previous_count:
            break
        previous_count = len(videos)
        page.evaluate("window.scrollTo(0, document.body.scrollHeight)")
        page.wait_for_timeout(2000)
    
    titles = [video.inner_text() for video in videos[:64]]  # Limit to 64
    for i, title in enumerate(titles, 1):
        print(f"{i}. {title}")
    
    browser.close()