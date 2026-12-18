// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ww0 extends WebViewClient {
    public boolean a = true;
    public final vw0 b = new vw0(this, 0);
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ix0 e;

    public ww0(ix0 ix0Var, boolean z, Context context) {
        this.e = ix0Var;
        this.c = z;
        this.d = context;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        n21 n21Var;
        boolean z2 = this.c;
        ix0 ix0Var = this.e;
        if (!z2 && ((n21Var = ix0Var.e) == null || !TextUtils.equals(n21Var.c, str))) {
            n21 n21Var2 = new n21();
            ix0Var.e = n21Var2;
            n21Var2.a = Utilities.c.nextLong();
            ix0Var.e.b = System.currentTimeMillis();
            ix0Var.e.c = nx0.r(ix0Var.getUrl());
            ix0Var.e.d = kjd.a(ix0Var);
            cge.c(ix0Var.e);
        }
        ix0Var.b("doUpdateVisitedHistory " + str + " " + z);
        nx0 nx0Var = ix0Var.U;
        if (nx0Var != null) {
            nx0Var.G(!ix0Var.canGoBack(), !ix0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        nx0 nx0Var;
        ix0 ix0Var = this.e;
        ix0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !pkd.a("DOCUMENT_START_SCRIPT") && (nx0Var = ix0Var.U) != null) {
            boolean z2 = nx0.U0;
            if (nx0Var.o()) {
                ix0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (z) {
            ix0Var.R = true;
            String y2 = cm.y2(null, R.raw.webview_app_ext);
            boolean z3 = g31.a;
            ix0Var.c(y2.replace("$DEBUG$", "true"));
        } else {
            ix0Var.R = true;
            String y22 = cm.y2(null, R.raw.webview_ext);
            boolean z4 = g31.a;
            ix0Var.c(y22.replace("$DEBUG$", "true"));
            ix0Var.c(cm.y2(null, R.raw.webview_share));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        nx0 nx0Var;
        ix0 ix0Var = this.e;
        ix0Var.b = true;
        ix0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !pkd.a("DOCUMENT_START_SCRIPT") && (nx0Var = ix0Var.U) != null) {
            boolean z2 = nx0.U0;
            if (nx0Var.o()) {
                ix0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        nx0 nx0Var2 = ix0Var.U;
        if (nx0Var2 != null) {
            nx0Var2.S(str, true);
        } else {
            ix0Var.b("onPageFinished: no container");
        }
        if (z) {
            ix0Var.R = true;
            String y2 = cm.y2(null, R.raw.webview_app_ext);
            boolean z3 = g31.a;
            ix0Var.c(y2.replace("$DEBUG$", "true"));
        } else {
            ix0Var.R = true;
            String y22 = cm.y2(null, R.raw.webview_ext);
            boolean z4 = g31.a;
            ix0Var.c(y22.replace("$DEBUG$", "true"));
            ix0Var.c(cm.y2(null, R.raw.webview_share));
        }
        ix0Var.e();
        nx0 nx0Var3 = ix0Var.U;
        if (nx0Var3 != null) {
            if (!ix0Var.I) {
                ix0Var.getUrl();
            }
            nx0Var3.G(!ix0Var.canGoBack(), !ix0Var.canGoForward());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r0.T0 == null) goto L11;
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        String str2;
        nx0 nx0Var;
        boolean z = this.c;
        ix0 ix0Var = this.e;
        if (z && (nx0Var = ix0Var.U) != null) {
            nx0Var.w0++;
        }
        nx0 nx0Var2 = ix0Var.U;
        if (nx0Var2 != null) {
            boolean z2 = nx0.U0;
        }
        ix0Var.getSettings().setMediaPlaybackRequiresUserGesture(true);
        jz0 jz0Var = ix0Var.J;
        if (jz0Var != null) {
            jz0Var.dismiss();
            ix0Var.J = null;
        }
        ix0Var.e = null;
        ix0Var.r = null;
        ix0Var.s = false;
        ix0Var.w = false;
        ix0Var.Q = false;
        ix0Var.b("onPageStarted " + str);
        if (ix0Var.U != null && ix0Var.h && ((str2 = ix0Var.n) == null || !TextUtils.equals(str2, str))) {
            cm.g3(this.b, 40L);
        }
        nx0 nx0Var3 = ix0Var.U;
        if (nx0Var3 != null) {
            nx0Var3.G(!ix0Var.canGoBack(), !ix0Var.canGoForward());
        }
        super.onPageStarted(webView, str, bitmap);
        ix0Var.R = false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String str = "onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription());
        ix0 ix0Var = this.e;
        ix0Var.b(str);
        if (ix0Var.U != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            cm.r(this.b);
            ix0Var.r = null;
            ix0Var.s = false;
            ix0Var.w = false;
            ix0Var.Q = false;
            ix0Var.N = false;
            ix0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? ix0Var.getUrl() : webResourceRequest.getUrl().toString();
            nx0 nx0Var = ix0Var.U;
            ix0Var.O = null;
            nx0Var.F();
            nx0 nx0Var2 = ix0Var.U;
            ix0Var.S = null;
            nx0Var2.getClass();
            nx0 nx0Var3 = ix0Var.U;
            ix0Var.h = true;
            webResourceError.getErrorCode();
            nx0Var3.B(true, webResourceError.getDescription() != null ? webResourceError.getDescription().toString() : null);
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        StringBuilder sb = new StringBuilder("onReceivedHttpError: statusCode=");
        sb.append(webResourceResponse == null ? null : Integer.valueOf(webResourceResponse.getStatusCode()));
        sb.append(" request=");
        sb.append(webResourceRequest == null ? null : webResourceRequest.getUrl());
        String sb2 = sb.toString();
        ix0 ix0Var = this.e;
        ix0Var.b(sb2);
        if (ix0Var.U != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                cm.r(this.b);
                ix0Var.r = null;
                ix0Var.s = false;
                ix0Var.w = false;
                ix0Var.Q = false;
                ix0Var.N = false;
                ix0Var.n = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? ix0Var.getUrl() : webResourceRequest.getUrl().toString();
                nx0 nx0Var = ix0Var.U;
                ix0Var.O = null;
                nx0Var.F();
                nx0 nx0Var2 = ix0Var.U;
                ix0Var.S = null;
                nx0Var2.getClass();
                nx0 nx0Var3 = ix0Var.U;
                ix0Var.h = true;
                webResourceResponse.getStatusCode();
                nx0Var3.B(true, webResourceResponse.getReasonPhrase());
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        StringBuilder sb = new StringBuilder("onReceivedSslError: error=");
        sb.append(sslError);
        sb.append(" url=");
        sb.append(sslError == null ? null : sslError.getUrl());
        this.e.b(sb.toString());
        sslErrorHandler.cancel();
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = Build.VERSION.SDK_INT;
        ix0 ix0Var = this.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("onRenderProcessGone priority=");
            sb.append(renderProcessGoneDetail == null ? null : Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
            sb.append(" didCrash=");
            sb.append(renderProcessGoneDetail == null ? null : Boolean.valueOf(renderProcessGoneDetail.didCrash()));
            ix0Var.b(sb.toString());
        } else {
            ix0Var.b("onRenderProcessGone");
        }
        try {
            if (!cm.N1(ix0Var.getContext())) {
                return true;
            }
            Context context = ix0Var.getContext();
            nx0 nx0Var = ix0Var.U;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nx0Var == null ? null : nx0Var.e, context);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = on6.M0(2131752063, null);
            eeVar.X = cm.Q2(on6.M0(2131752064, null), -1, 0, new vw0(this, (byte) 2), null);
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            eeVar.setOnDismissListener(new n1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            pj4.g(e, true);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        HttpURLConnection httpURLConnection;
        StringBuilder sb = new StringBuilder("shouldInterceptRequest ");
        HttpURLConnection httpURLConnection2 = null;
        sb.append(webResourceRequest == null ? null : webResourceRequest.getUrl());
        String sb2 = sb.toString();
        ix0 ix0Var = this.e;
        ix0Var.b(sb2);
        if (webResourceRequest != null && nx0.n(webResourceRequest.getUrl())) {
            ix0Var.b("proxying ton");
            this.a = false;
            return nx0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && ix0Var.f != null && this.a) {
            byte b = 1;
            try {
                httpURLConnection = (HttpURLConnection) new URL(webResourceRequest.getUrl().toString()).openConnection();
            } catch (Exception e) {
                e = e;
            }
            try {
                httpURLConnection.setRequestMethod(webResourceRequest.getMethod());
                if (webResourceRequest.getRequestHeaders() != null) {
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.connect();
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                    String key = entry2.getKey();
                    if (key != null) {
                        hashMap.put(key, TextUtils.join(", ", entry2.getValue()));
                        if (!ix0Var.I && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    ix0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    ix0Var.I = true;
                                    cm.f3(new vw0(this, b));
                                    break;
                                }
                            }
                        }
                    }
                }
                String contentType = httpURLConnection.getContentType();
                String contentEncoding = httpURLConnection.getContentEncoding();
                if (contentType.indexOf("; ") >= 0) {
                    String[] split = contentType.split("; ");
                    if (!TextUtils.isEmpty(split[0])) {
                        contentType = split[0];
                    }
                    for (int i = 1; i < split.length; i++) {
                        if (split[i].startsWith("charset=")) {
                            contentEncoding = split[i].substring(8);
                        }
                    }
                }
                this.a = false;
                return new WebResourceResponse(contentType, contentEncoding, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), hashMap, httpURLConnection.getInputStream());
            } catch (Exception e2) {
                e = e2;
                httpURLConnection2 = httpURLConnection;
                pj4.g(e, true);
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                this.a = false;
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
        }
        this.a = false;
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        qw0 qw0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            ix0 ix0Var = this.e;
            if (startsWith) {
                if (ix0Var.f != null) {
                    qw0 qw0Var2 = ix0Var.U.c;
                    if (qw0Var2 != null) {
                        qw0Var2.j();
                    } else {
                        Runnable runnable = ix0Var.b0;
                        if (runnable != null) {
                            runnable.run();
                            ix0Var.b0 = null;
                        }
                    }
                }
                l21.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (l21.n(context, str, true)) {
                    ix0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!ix0Var.b && !ix0Var.canGoBack()) {
                        qw0 qw0Var3 = ix0Var.U.c;
                        if (qw0Var3 != null) {
                            qw0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = ix0Var.b0;
                        if (runnable2 != null) {
                            runnable2.run();
                            ix0Var.b0 = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            ix0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    ix0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    l21.r(ix0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (ix0Var.U == null || !l21.g(parse, false, null)) {
                if (parse != null) {
                    parse.toString();
                }
                ix0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
                return false;
            }
            if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                if (ep7.s1(ix0Var.U.Q).P3 != null && ep7.s1(ix0Var.U.Q).P3.contains(parse.getScheme())) {
                    nx0 nx0Var = ix0Var.U;
                    if (ix0Var.f != null) {
                        qw0 qw0Var4 = nx0Var.c;
                        if (qw0Var4 != null) {
                            qw0Var4.j();
                        } else {
                            Runnable runnable3 = ix0Var.b0;
                            if (runnable3 != null) {
                                runnable3.run();
                                ix0Var.b0 = null;
                            }
                        }
                        nx0 nx0Var2 = ix0Var.f.U;
                        if (nx0Var2 != null && (qw0Var = nx0Var2.c) != null) {
                            qw0Var.b();
                        }
                    }
                    nx0Var.E(parse, null, !nx0Var.s0, false, false);
                }
                ix0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
                return true;
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.e.b("onReceivedError: " + i + " " + str + " url=" + str2);
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        ix0 ix0Var = this.e;
        ix0Var.b("shouldInterceptRequest " + str);
        boolean z = nx0.U0;
        if (str != null && nx0.n(Uri.parse(str))) {
            ix0Var.b("proxying ton");
            return nx0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
