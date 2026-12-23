/*
 * webview app
 * Developer: Md. Shajib Sikder
 * WhatsApp: +8801732763317
 * Website: weekmotion.com
 * Company: Weekmotion tech
 */
package com.weekmotion.webview_pro.helper;

public interface MyHelper {
    void loading();
    void finishLoading();
    void webGoBack();

    void webLoadUrl(String url);
    void errorLoading();

} // myHelper End Here ===========
