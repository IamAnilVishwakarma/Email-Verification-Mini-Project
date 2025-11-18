const { chromium } = require('playwright');

(async () => {
  const browser = await chromium.launch({ headless: true });
  const page = await browser.newPage();
  await page.goto('https://www.youtube.com/playlist?list=PLW44Ou4bcDZEQ-zH9JnnV9eHpd-6UYfTN');

  // Wait for initial load
  await page.waitForSelector('a#video-title', { timeout: 10000 });

  // Scroll to load all videos
  let previousCount = 0;
  let currentCount = await page.locator('a#video-title').count();
  while (currentCount > previousCount) {
    previousCount = currentCount;
    await page.evaluate(() => window.scrollTo(0, document.body.scrollHeight));
    await page.waitForTimeout(2000); // Wait for load
    currentCount = await page.locator('a#video-title').count();
  }

  // Extract titles and URLs
  const titles = await page.locator('a#video-title').allTextContents();
  const urls = await page.locator('a#video-title').evaluateAll(anchors => anchors.map(a => a.href));
  console.log(JSON.stringify({titles, urls}));

  await browser.close();
})();