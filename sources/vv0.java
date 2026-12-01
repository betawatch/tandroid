// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.LinearLayout;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class vv0 extends WebChromeClient {
    public hd a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ yv0 e;

    public vv0(yv0 yv0Var, Context context, boolean z, long j) {
        this.e = yv0Var;
        this.b = context;
        this.c = z;
        this.d = j;
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
    }

    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        gv0 gv0Var;
        yv0 yv0Var = this.e;
        yv0Var.b("onCloseWindow " + webView);
        cw0 cw0Var = yv0Var.R;
        if (cw0Var == null || (gv0Var = cw0Var.c) == null) {
            Runnable runnable = yv0Var.V;
            if (runnable != null) {
                runnable.run();
                yv0Var.V = null;
            }
        } else {
            gv0Var.z();
        }
        super.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        yv0 yv0Var = this.e;
        yv0Var.b(str);
        String url = yv0Var.getUrl();
        if (!fg7.s1(bgc.t0).S2()) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebViewClient(new uv0(this, webView2));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
        if (yv0Var.R == null || (S = LaunchActivity.S()) == null) {
            return false;
        }
        if (S.getParentLayout() instanceof ActionBarLayout) {
            S = ((ActionBarLayout) S.getParentLayout()).getSheetFragment();
        }
        o createArticleViewer = S.createArticleViewer(true);
        if (createArticleViewer.v0 != null) {
            int i = 0;
            while (true) {
                m[] mVarArr = createArticleViewer.v0;
                if (i >= mVarArr.length) {
                    break;
                }
                m mVar = mVarArr[i];
                if (mVar != null) {
                    mVar.f.setOpener(yv0Var);
                }
                i++;
            }
        }
        yv0 yv0Var2 = null;
        createArticleViewer.L(null, null, null, null);
        m mVar2 = createArticleViewer.v0[0];
        if (mVar2 != null && mVar2.e()) {
            if (createArticleViewer.v0[0].getWebView() == null) {
                createArticleViewer.v0[0].f.a();
            }
            yv0Var2 = createArticleViewer.v0[0].getWebView();
        }
        if (!TextUtils.isEmpty(url)) {
            yv0Var2.E = url;
        }
        yv0Var.b("onCreateWindow: newWebView=" + yv0Var2);
        if (yv0Var2 == null) {
            createArticleViewer.l(true, true);
            return false;
        }
        ((WebView.WebViewTransport) message.obj).setWebView(yv0Var2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        hd hdVar = this.a;
        yv0 yv0Var = this.e;
        if (hdVar == null) {
            yv0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
            return;
        }
        yv0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        yv0 yv0Var = this.e;
        cw0 cw0Var = yv0Var.R;
        byte b = 0;
        if (cw0Var == null || cw0Var.a0 == null) {
            yv0Var.b("onGeolocationPermissionsShowPrompt: no container");
            callback.invoke(str, false, false);
            return;
        }
        yv0Var.b("onGeolocationPermissionsShowPrompt " + str);
        boolean z = this.c;
        String r = z ? ogc.r(yv0Var.R.V) : gl.K0(yv0Var.getUrl(), false);
        cw0 cw0Var2 = yv0Var.R;
        hd W = ij.W(cw0Var2.a0, cw0Var2.e, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, R.raw.permission_request_location, ve6.a0(null, null, z ? 2131752876 : 2131742456, r), ve6.a0(null, null, z ? 2131752875 : 2131742455, r), new pv0(this, callback, str, b));
        this.a = W;
        W.show();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        boolean[] zArr = {false};
        cw0 cw0Var = this.e.R;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw0Var == null ? null : cw0Var.e, this.b);
        String k = this.c ? bh3.k(bgc.t0, this.d) : ve6.a0(null, null, 2131742452, str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = k;
        hdVar.U = str2;
        alertDialog$Builder.j(ve6.M0(2131747550, null), new rv0(zArr, jsResult, (byte) 2));
        hdVar.setOnDismissListener(new sv0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        byte b = 1;
        byte b2 = 0;
        boolean[] zArr = {false};
        cw0 cw0Var = this.e.R;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw0Var == null ? null : cw0Var.e, this.b);
        String k = this.c ? bh3.k(bgc.t0, this.d) : ve6.a0(null, null, 2131742452, str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = k;
        hdVar.U = str2;
        alertDialog$Builder.g(ve6.M0(2131752562, null), new rv0(zArr, jsResult, b2));
        alertDialog$Builder.j(ve6.M0(2131747550, null), new rv0(zArr, jsResult, b));
        hdVar.setOnDismissListener(new sv0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        cw0 cw0Var = this.e.R;
        ysb ysbVar = cw0Var == null ? null : cw0Var.e;
        byte b = 0;
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
        String k = this.c ? bh3.k(bgc.t0, this.d) : ve6.a0(null, null, 2131742452, str);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = k;
        hdVar.U = str2;
        gv3 gv3Var = new gv3(context, ysbVar);
        gv3Var.s0 = true;
        gv3Var.setTextSize(1, 18.0f);
        aub.X(gv3Var, ctb.j5, ysbVar);
        aub.l(gv3Var, 34, ctb.Oi, ysbVar);
        gv3Var.setFocusable(true);
        gv3Var.setInputType(147457);
        aub.F(gv3Var, ctb.k6, ctb.l6, ctb.p7, ysbVar);
        gv3Var.setImeOptions(6);
        gv3Var.setBackgroundDrawable(null);
        gv3Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        gv3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(gv3Var, uxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        alertDialog$Builder.g(ve6.M0(2131752562, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(ve6.M0(2131747550, null), new he(zArr, (Object) jsPromptResult, (Object) gv3Var, (byte) 6));
        alertDialog$Builder.i(new ff(zArr, jsPromptResult, (byte) 8));
        hdVar.P = new qv0(gv3Var, b);
        gv3Var.setOnEditorActionListener(new tv0(zArr, jsPromptResult, gv3Var, alertDialog$Builder.o(), (byte) 0));
        gl.d3(new gs0(gv3Var, (byte) 2));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        hd hdVar = this.a;
        if (hdVar != null) {
            hdVar.dismiss();
            this.a = null;
        }
        yv0 yv0Var = this.e;
        if (yv0Var.R == null) {
            yv0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        yv0Var.b("onPermissionRequest " + permissionRequest);
        byte b = 0;
        boolean z = this.c;
        String r = z ? ogc.r(yv0Var.R.V) : gl.K0(yv0Var.getUrl(), false);
        String[] resources = permissionRequest.getResources();
        byte b2 = 1;
        if (resources.length != 1) {
            if (resources.length == 2) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                    if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                        cw0 cw0Var = yv0Var.R;
                        hd W = ij.W(cw0Var.a0, cw0Var.e, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, R.raw.permission_request_camera, ve6.a0(null, null, z ? 2131752881 : 2131742460, r), ve6.a0(null, null, z ? 2131752880 : 2131742459, r), new ov0(this, permissionRequest, resources, b));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        String str = resources[0];
        cw0 cw0Var2 = yv0Var.R;
        if (cw0Var2.a0 == null) {
            permissionRequest.deny();
            return;
        }
        if (cw0Var2.Q0 != null) {
            permissionRequest.grant(resources);
            return;
        }
        str.getClass();
        if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
            cw0 cw0Var3 = yv0Var.R;
            hd W2 = ij.W(cw0Var3.a0, cw0Var3.e, new String[]{"android.permission.CAMERA"}, R.raw.permission_request_camera, ve6.a0(null, null, z ? 2131752879 : 2131742458, r), ve6.a0(null, null, z ? 2131752878 : 2131742457, r), new nv0(this, permissionRequest, str, b2));
            this.a = W2;
            W2.show();
            return;
        }
        if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
            cw0 cw0Var4 = yv0Var.R;
            hd W3 = ij.W(cw0Var4.a0, cw0Var4.e, new String[]{"android.permission.RECORD_AUDIO"}, R.raw.permission_request_microphone, ve6.a0(null, null, z ? 2131752874 : 2131742454, r), ve6.a0(null, null, z ? 2131752873 : 2131742453, r), new nv0(this, permissionRequest, str, b));
            this.a = W3;
            W3.show();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        hd hdVar = this.a;
        yv0 yv0Var = this.e;
        if (hdVar == null) {
            yv0Var.b("onPermissionRequestCanceled: no dialog");
            return;
        }
        yv0Var.b("onPermissionRequestCanceled: dialog.dismiss");
        this.a.dismiss();
        this.a = null;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        yv0 yv0Var = this.e;
        cw0 cw0Var = yv0Var.R;
        if (cw0Var == null || cw0Var.x == null) {
            yv0Var.b("onProgressChanged " + i + "%: no container");
            return;
        }
        yv0Var.b("onProgressChanged " + i + "%");
        yv0Var.R.x.accept(Float.valueOf(((float) i) / 100.0f));
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        yv0 yv0Var = this.e;
        HashMap hashMap = yv0Var.Q;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        yv0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(yv0Var.getUrl(), yv0Var.M) || yv0Var.P == null || bitmap.getWidth() > yv0Var.P.getWidth())) {
            yv0Var.P = bitmap;
            yv0Var.M = yv0Var.getUrl();
            yv0Var.N = true;
            yv0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(yv0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(yv0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        yv0 yv0Var = this.e;
        yv0Var.b("onReceivedTitle title=" + str);
        if (!yv0Var.h) {
            yv0Var.K = true;
            yv0Var.L = str;
        }
        cw0 cw0Var = yv0Var.R;
        if (cw0Var != null) {
            cw0Var.F();
        }
        super.onReceivedTitle(webView, str);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        this.e.b("onReceivedTouchIconUrl url=" + str + " precomposed=" + z);
        super.onReceivedTouchIconUrl(webView, str, z);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        yv0 yv0Var = this.e;
        Activity X = gl.X(yv0Var.getContext());
        if (X == null) {
            yv0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        cw0 cw0Var = yv0Var.R;
        if (cw0Var == null) {
            yv0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = cw0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        yv0Var.R.y = valueCallback;
        boolean z = fileChooserParams.getMode() == 1;
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        yv0Var.b("onShowFileChooser: true");
        return true;
    }
}
