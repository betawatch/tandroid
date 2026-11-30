// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x3d extends e {
    public WebView a;
    public r7 b;
    public hx2 c;
    public final String d;
    public final String e;
    public final String f;
    public final String h;
    public final a77 n;
    public final String r;
    public mqa s;

    public x3d(String str, String str2, String str3, String str4, a77 a77Var) {
        super(null);
        this.s = new mqa((Object) this, (byte) 17);
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.n = a77Var;
        this.r = str4;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(ef7.s1(this.currentAccount).N2);
        sb.append("/");
        sb.append(str2);
        sb.append(TextUtils.isEmpty(str4) ? "" : b00.i("?game=", str4));
        this.h = sb.toString();
    }

    public static void Z(String str, a77 a77Var, Activity activity, String str2, String str3) {
        String str4;
        try {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("botshare", 0);
            String string = sharedPreferences.getString(String.valueOf(a77Var.e1()), null);
            StringBuilder sb = new StringBuilder(string != null ? string : "");
            StringBuilder sb2 = new StringBuilder("tgShareScoreUrl=" + URLEncoder.encode("tgb://share_game_score?hash=", "UTF-8"));
            if (string == null) {
                char[] cArr = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
                for (int i = 0; i < 20; i++) {
                    sb.append(cArr[Utilities.b.nextInt(52)]);
                }
            }
            sb2.append((CharSequence) sb);
            int indexOf = str.indexOf(35);
            if (indexOf < 0) {
                str4 = str + "#" + ((Object) sb2);
            } else {
                String substring = str.substring(indexOf + 1);
                if (substring.indexOf(61) >= 0 || substring.indexOf(63) >= 0) {
                    str4 = str + "&" + ((Object) sb2);
                } else if (substring.length() > 0) {
                    str4 = str + "?" + ((Object) sb2);
                } else {
                    str4 = str + ((Object) sb2);
                }
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putInt(((Object) sb) + "_date", (int) (System.currentTimeMillis() / 1000));
            SerializedData serializedData = new SerializedData(a77Var.k.getObjectSize());
            a77Var.k.serializeToStream(serializedData);
            edit.putString(((Object) sb) + "_m", Utilities.f(serializedData.toByteArray()));
            String str5 = ((Object) sb) + "_link";
            StringBuilder sb3 = new StringBuilder();
            sb3.append("https://");
            sb3.append(ef7.s1(a77Var.K1).N2);
            sb3.append("/");
            sb3.append(str3);
            sb3.append(TextUtils.isEmpty(str2) ? "" : "?game=" + str2);
            edit.putString(str5, sb3.toString());
            edit.commit();
            n01.q(activity, str4, false);
            serializedData.cleanup();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.I7));
        hashSet.add(Integer.valueOf(xrb.H7));
        hashSet.add(Integer.valueOf(xrb.d6));
        hashSet.add(Integer.valueOf(xrb.E7));
        hashSet.add(Integer.valueOf(xrb.D7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new v3d(this));
        r6 t = this.actionBar.t();
        this.b = t.g(1, R.drawable.share, hl.M(54.0f));
        t.a(0, R.drawable.ic_ab_other).e(2, R.drawable.msg_openin, xd6.M0(2131747515, null));
        this.actionBar.setTitle(this.f);
        this.actionBar.setSubtitle("@" + this.e);
        hx2 hx2Var = new hx2(context, 1);
        this.c = hx2Var;
        this.b.addView(hx2Var, rwe.c(-1.0f, -1));
        this.c.setAlpha(0.0f);
        this.c.setScaleX(0.1f);
        this.c.setScaleY(0.1f);
        this.c.setVisibility(4);
        hl.u(context, true);
        WebView webView = new WebView(context);
        this.a = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.a.getSettings().setDomStorageEnabled(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.a.setLayerType(2, null);
        this.a.getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
        this.a.getSettings().setMediaPlaybackRequiresUserGesture(false);
        this.a.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.a, true);
        this.a.addJavascriptInterface(new w3d(this), "TelegramWebviewProxy");
        this.a.setWebViewClient(new su(this, (byte) 4));
        frameLayout.addView(this.a, rwe.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G8));
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.E8));
        arrayList.add(new xsb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.F8));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hl.u(getParentActivity(), false);
        hl.r(this.s);
        this.a.setLayerType(0, null);
        this.s = null;
        try {
            ViewParent parent = this.a.getParent();
            if (parent != null) {
                ((FrameLayout) parent).removeView(this.a);
            }
            this.a.stopLoading();
            this.a.loadUrl("about:blank");
            this.a.destroy();
            this.a = null;
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hl.r(this.s);
        this.s.run();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.I(xrb.w0(null, xrb.G8, false), false);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        WebView webView;
        if (!z || z2 || (webView = this.a) == null) {
            return;
        }
        webView.loadUrl(this.d);
    }
}
