// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zj2 implements ux2, c2d, cr2, e7e, p5c, d30, az1, i30, zy8, yb2, tq5, sw8, bl0, lea, m23 {
    public final /* synthetic */ byte a;
    public static final /* synthetic */ zj2 b = new zj2(1);
    public static final String[] c = new String[0];
    public static final zj2 d = new zj2(3);
    public static final /* synthetic */ zj2 e = new zj2(4);
    public static final /* synthetic */ zj2 f = new zj2(5);
    public static final zj2 h = new zj2(6);
    public static final zj2 n = new zj2(7);
    public static final zj2 r = new zj2(8);
    public static final zj2 s = new zj2(9);
    public static final zj2 w = new zj2(10);
    public static final zj2 x = new zj2(11);
    public static final zj2 y = new zj2(12);
    public static final /* synthetic */ zj2 E = new zj2(13);

    public zj2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static px2 X1(Editable editable, int i) {
        px2[] px2VarArr = (px2[]) editable.getSpans(0, editable.length(), px2.class);
        if (px2VarArr.length == 0) {
            return null;
        }
        for (int length = px2VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(px2VarArr[i2]) == 17) {
                px2 px2Var = px2VarArr[i2];
                if (px2Var.a == i) {
                    return px2Var;
                }
            }
        }
        return null;
    }

    public static boolean Y1(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = ox2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new gm(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), gm.class);
                if (spans.length != 0) {
                    int length = spans.length;
                    while (true) {
                        if (length <= 0) {
                            break;
                        }
                        int i = length - 1;
                        if (editable.getSpanFlags(spans[i]) == 17) {
                            obj = spans[i];
                            break;
                        }
                        length--;
                    }
                }
                Object obj2 = (gm) obj;
                if (obj2 != null) {
                    int spanStart = editable.getSpanStart(obj2);
                    editable.removeSpan(obj2);
                    if (spanStart != editable.length()) {
                        editable.setSpan(obj2, spanStart, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
            }
            return false;
        }
        if (str.equals("spoiler")) {
            if (z) {
                editable.setSpan(new px2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object X1 = X1(editable, 0);
            if (X1 != null) {
                int spanStart2 = editable.getSpanStart(X1);
                editable.removeSpan(X1);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(X1, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (str.equals("pre")) {
            if (z) {
                String a2 = ox2.a("language", attributes);
                if (a2 == null) {
                    a2 = ox2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = ox2.a("lng", attributes);
                }
                editable.setSpan(new px2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object X12 = X1(editable, 1);
            if (X12 != null) {
                int spanStart3 = editable.getSpanStart(X12);
                editable.removeSpan(X12);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(X12, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (!str.equals("blockquote")) {
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new px2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object X13 = X1(editable, 3);
                if (X13 != null) {
                    int spanStart4 = editable.getSpanStart(X13);
                    editable.removeSpan(X13);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(X13, spanStart4, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
        if (z) {
            String a3 = ox2.a("class", attributes);
            if (ox2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new px2(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        px2[] px2VarArr = (px2[]) editable.getSpans(0, editable.length(), px2.class);
        for (int length2 = px2VarArr.length - 1; length2 >= 0; length2--) {
            px2 px2Var = px2VarArr[length2];
            if (editable.getSpanFlags(px2Var) == 17 && ((b2 = px2Var.a) == 2 || b2 == 3)) {
                obj = px2Var;
                break;
            }
        }
        if (obj != null) {
            int spanStart5 = editable.getSpanStart(obj);
            editable.removeSpan(obj);
            if (spanStart5 != editable.length()) {
                editable.setSpan(obj, spanStart5, editable.length(), 33);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // yb2
    public final boolean A1(gm gmVar) {
        return false;
    }

    @Override // bl0
    public final float B0() {
        return -1.0f;
    }

    @Override // bl0
    public final float D0() {
        return -1.0f;
    }

    @Override // yb2
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // az1
    public final int E0() {
        return 0;
    }

    @Override // az1
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override // yb2
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // az1
    public final boolean H0(long j) {
        return false;
    }

    @Override // sw8
    public final void I() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // yb2
    public final fg8 J1() {
        return null;
    }

    @Override // yb2
    public final boolean K() {
        return false;
    }

    @Override // az1
    public final boolean L0() {
        return false;
    }

    @Override // yb2
    public final boolean L1(long j) {
        return false;
    }

    @Override // yb2
    public final boolean M() {
        return false;
    }

    @Override // yb2
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override // yb2
    public final int N() {
        return 0;
    }

    @Override // c2d
    public final String[] O0() {
        return c;
    }

    @Override // yb2
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override // yb2
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // bl0
    public final int Q1() {
        return 1711276032;
    }

    @Override // az1
    public final ru1 R() {
        return null;
    }

    @Override // yb2
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override // yb2
    public final lv1 S() {
        return null;
    }

    @Override // az1
    public final boolean T0() {
        return false;
    }

    @Override // yb2
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        return false;
    }

    @Override // yb2
    public final boolean W1(ec2 ec2Var) {
        return false;
    }

    @Override // bl0
    public final int X() {
        return 872415231;
    }

    @Override // yb2
    public final boolean Z() {
        return false;
    }

    @Override // yb2
    public final CharacterStyle a0(ec2 ec2Var) {
        return null;
    }

    @Override // p5c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // yb2
    public final boolean b() {
        return false;
    }

    @Override // cr2
    public final Object b0(jm2 jm2Var) {
        return new uod((y0e) jm2Var.a(y0e.class), (z54) jm2Var.a(z54.class));
    }

    @Override // yb2
    public final boolean c0() {
        return false;
    }

    @Override // c2d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // az1
    public final boolean e0() {
        return true;
    }

    @Override // az1
    public final boolean e1() {
        return false;
    }

    @Override // sw8
    public final void f(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // az1
    public final boolean g() {
        return false;
    }

    @Override // az8
    public final Object get() {
        return mfc.a;
    }

    @Override // c2d
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // yb2
    public final boolean h() {
        return true;
    }

    @Override // yb2
    public final boolean i1() {
        return false;
    }

    @Override // yb2
    public final boolean i2(int i) {
        return false;
    }

    @Override // az1
    public final int j() {
        return 0;
    }

    @Override // yb2
    public final /* synthetic */ boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override // yb2
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        return false;
    }

    @Override // az1
    public final TLRPC.Peer k() {
        return null;
    }

    @Override // yb2
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override // yb2
    public final boolean k1(ec2 ec2Var, int i) {
        return false;
    }

    @Override // yb2
    public final rob l2() {
        return null;
    }

    @Override // bl0
    public final int m0() {
        return 0;
    }

    @Override // bl0
    public final float m1() {
        return 0.0f;
    }

    @Override // yb2
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // bl0
    public final int o1() {
        return 0;
    }

    @Override // i30
    public final void p0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 17:
                (i == 6 ? i30.l : i > i2 ? i30.i : i < i2 ? i30.j : i30.k).p0(shortBuffer, i, shortBuffer2, i2);
                break;
            default:
                if (i2 != 1 && i2 != 2) {
                    kr5.i("Output must be 2 or 1 channels");
                    break;
                } else {
                    int min = Math.min(shortBuffer.remaining() / i, shortBuffer2.remaining() / i2);
                    for (int i3 = 0; i3 < min; i3++) {
                        short s2 = shortBuffer.get();
                        short s3 = shortBuffer.get();
                        shortBuffer.position(shortBuffer.position() + 4);
                        if (i2 == 2) {
                            shortBuffer2.put(s2);
                            shortBuffer2.put(s3);
                        } else if (i2 == 1) {
                            shortBuffer2.put(w9f.z3(s2, s3));
                        }
                    }
                    break;
                }
        }
    }

    @Override // tq5
    public final sq5 q(rn4 rn4Var) {
        return new uq5(rn4Var);
    }

    @Override // yb2
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // i30
    public final int s1(int i, int i2, int i3) {
        switch (this.a) {
            case 17:
                return (i2 == 6 ? i30.l : i2 > i3 ? i30.i : i2 < i3 ? i30.j : i30.k).s1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override // yb2
    public final String u(long j) {
        return null;
    }

    @Override // yb2
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    @Override // lea
    public final uda v0(w6f w6fVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        g30 g30Var = jSONObject.has("session") ? new g30(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new g30(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new uda(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), g30Var, new j00(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // yb2
    public final boolean w0(ec2 ec2Var) {
        return false;
    }

    @Override // yb2
    public final boolean w1() {
        return false;
    }

    @Override // bl0
    public final int x0() {
        return 352321535;
    }

    @Override // bl0
    public final int x1() {
        return 0;
    }

    @Override // az1
    public final TLRPC.TL_channels_sendAsPeers y() {
        return null;
    }

    @Override // yb2
    public final boolean y0(long j) {
        return false;
    }

    @Override // e7e
    public final Object zza() {
        throw new IllegalStateException();
    }

    public /* synthetic */ zj2(byte b2) {
        this.a = b2;
    }

    @Override // az1
    public final void B1() {
    }

    @Override // az1
    public final void C() {
    }

    @Override // az1
    public final void D1() {
    }

    @Override // az1
    public final void J() {
    }

    @Override // az1
    public final void O1() {
    }

    @Override // az1
    public final void P1() {
    }

    @Override // yb2
    public final void Q0() {
    }

    @Override // az1
    public final void S0() {
    }

    @Override // az1
    public final void S1() {
    }

    @Override // az1
    public final void V() {
    }

    @Override // az1
    public final void W0() {
    }

    @Override // az1
    public final void X0() {
    }

    @Override // az1
    public final void Z0() {
    }

    @Override // az1
    public final void a() {
    }

    @Override // yb2
    public final void d() {
    }

    @Override // yb2
    public final void d2() {
    }

    @Override // az1
    public final void e() {
    }

    @Override // az1
    public final void f0() {
    }

    @Override // az1
    public final void g1() {
    }

    @Override // yb2
    public final void i() {
    }

    @Override // az1
    public final void i0() {
    }

    @Override // yb2
    public final void k2() {
    }

    @Override // az1
    public final void n() {
    }

    @Override // az1
    public final void p1() {
    }

    @Override // yb2
    public final void r() {
    }

    @Override // yb2
    public final void r0() {
    }

    @Override // az1
    public final void s() {
    }

    @Override // az1
    public final void t0() {
    }

    @Override // az1
    public final void w() {
    }

    @Override // yb2
    public final void z1() {
    }

    @Override // yb2
    public final void A(ec2 ec2Var) {
    }

    @Override // yb2
    public final void C0(ec2 ec2Var) {
    }

    @Override // az1
    public final void C1(int i) {
    }

    @Override // az1
    public final void D(boolean z) {
    }

    @Override // az1
    public final void E1(boolean z) {
    }

    @Override // yb2
    public final void G(ec2 ec2Var) {
    }

    @Override // yb2
    public final void G1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void I1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void J0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void N0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void N1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void O(ec2 ec2Var) {
    }

    @Override // yb2
    public final void Q(ec2 ec2Var) {
    }

    @Override // yb2
    public final void T(y57 y57Var) {
    }

    @Override // yb2
    public final void U0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void Y(int i) {
    }

    @Override // yb2
    public final void Y0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void a1(ec2 ec2Var) {
    }

    @Override // d30
    public final void c(String str) {
    }

    @Override // yb2
    public final void d0(y57 y57Var) {
    }

    @Override // az1
    public final void d1(CharSequence charSequence) {
    }

    @Override // yb2
    public final void e2(ec2 ec2Var) {
    }

    @Override // yb2
    public final void g0(String str) {
    }

    @Override // yb2
    public final void h1(ec2 ec2Var) {
    }

    @Override // yb2
    public final void j0(ec2 ec2Var) {
    }

    @Override // yb2
    public final void l(ec2 ec2Var) {
    }

    @Override // yb2
    public final void m2(ec2 ec2Var) {
    }

    @Override // yb2
    public final void n1(v57 v57Var) {
    }

    @Override // az1
    public final void o(float f2) {
    }

    @Override // az1
    public final void p(boolean z) {
    }

    @Override // yb2
    public final void v1(ec2 ec2Var) {
    }

    @Override // az1
    public final void z0(int i) {
    }

    @Override // yb2
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override // az1
    public final void B(float f2, int i) {
    }

    @Override // yb2
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // yb2
    public final void K1(String str, String str2) {
    }

    @Override // yb2
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override // yb2
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // yb2
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // yb2
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override // yb2
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // yb2
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override // yb2
    public final void q1(ec2 ec2Var, int i) {
    }

    @Override // d30
    public final void t(String str, Throwable th) {
    }

    @Override // yb2
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override // yb2
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    @Override // yb2
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // yb2
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override // yb2
    public final void K0(ec2 ec2Var, float f2, float f3) {
    }

    @Override // yb2
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // az1
    public final void R0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // yb2
    public final void a2(ec2 ec2Var, float f2, float f3) {
    }

    @Override // az1
    public final void b1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // yb2
    public final void f1(ec2 ec2Var, float f2, float f3) {
    }

    @Override // yb2
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override // yb2
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override // yb2
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override // yb2
    public final void v(ec2 ec2Var, float f2, float f3) {
    }

    @Override // yb2
    public final void W(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // yb2
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // yb2
    public final void q0(ec2 ec2Var, float f2, float f3, boolean z) {
    }

    @Override // yb2
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // yb2
    public final void H(ec2 ec2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // yb2
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // yb2
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // az1
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // az1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override // yb2
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // yb2
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
