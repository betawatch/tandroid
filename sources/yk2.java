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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yk2 implements ry2, m2d, zr2, s7e, z5c, d40, xz1, i40, iz8, vc2, pr5, cx8, bm0, rea, j33 {
    public final /* synthetic */ byte a;
    public static final /* synthetic */ yk2 b = new yk2(1);
    public static final String[] c = new String[0];
    public static final yk2 d = new yk2(3);
    public static final /* synthetic */ yk2 e = new yk2(4);
    public static final /* synthetic */ yk2 f = new yk2(5);
    public static final yk2 h = new yk2(6);
    public static final yk2 n = new yk2(7);
    public static final yk2 r = new yk2(8);
    public static final yk2 s = new yk2(9);
    public static final yk2 w = new yk2(10);
    public static final yk2 x = new yk2(11);
    public static final yk2 y = new yk2(12);
    public static final /* synthetic */ yk2 E = new yk2(13);

    public yk2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static my2 X1(Editable editable, int i) {
        my2[] my2VarArr = (my2[]) editable.getSpans(0, editable.length(), my2.class);
        if (my2VarArr.length == 0) {
            return null;
        }
        for (int length = my2VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(my2VarArr[i2]) == 17) {
                my2 my2Var = my2VarArr[i2];
                if (my2Var.a == i) {
                    return my2Var;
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
                String a = ly2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new hn(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), hn.class);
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
                Object obj2 = (hn) obj;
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
                editable.setSpan(new my2(0), editable.length(), editable.length(), 17);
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
                String a2 = ly2.a("language", attributes);
                if (a2 == null) {
                    a2 = ly2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = ly2.a("lng", attributes);
                }
                editable.setSpan(new my2(a2), editable.length(), editable.length(), 17);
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
                    editable.setSpan(new my2(3), editable.length(), editable.length(), 17);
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
            String a3 = ly2.a("class", attributes);
            if (ly2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new my2(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        my2[] my2VarArr = (my2[]) editable.getSpans(0, editable.length(), my2.class);
        for (int length2 = my2VarArr.length - 1; length2 >= 0; length2--) {
            my2 my2Var = my2VarArr[length2];
            if (editable.getSpanFlags(my2Var) == 17 && ((b2 = my2Var.a) == 2 || b2 == 3)) {
                obj = my2Var;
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

    @Override // vc2
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override // bm0
    public final float B0() {
        return -1.0f;
    }

    @Override // cx8
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // bm0
    public final float D0() {
        return -1.0f;
    }

    @Override // vc2
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // xz1
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override // xz1
    public final boolean F0(long j) {
        return false;
    }

    @Override // vc2
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // xz1
    public final boolean H0() {
        return false;
    }

    @Override // xz1
    public final ov1 J() {
        return null;
    }

    @Override // vc2
    public final og8 J1() {
        return null;
    }

    @Override // vc2
    public final boolean K() {
        return false;
    }

    @Override // vc2
    public final boolean L1(long j) {
        return false;
    }

    @Override // vc2
    public final boolean M() {
        return false;
    }

    @Override // vc2
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override // vc2
    public final int N() {
        return 0;
    }

    @Override // m2d
    public final String[] O0() {
        return c;
    }

    @Override // vc2
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override // vc2
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // bm0
    public final int Q1() {
        return 1711276032;
    }

    @Override // vc2
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override // vc2
    public final iw1 S() {
        return null;
    }

    @Override // xz1
    public final boolean S0() {
        return false;
    }

    @Override // xz1
    public final boolean V() {
        return true;
    }

    @Override // vc2
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override // vc2
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override // bm0
    public final int X() {
        return 872415231;
    }

    @Override // vc2
    public final boolean Z() {
        return false;
    }

    @Override // vc2
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override // z5c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // vc2
    public final boolean b() {
        return false;
    }

    @Override // zr2
    public final Object b0(hn2 hn2Var) {
        return new gpd((l1e) hn2Var.a(l1e.class), (u64) hn2Var.a(u64.class));
    }

    @Override // vc2
    public final boolean c0() {
        return false;
    }

    @Override // m2d
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // xz1
    public final boolean d1() {
        return false;
    }

    @Override // cx8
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

    @Override // xz1
    public final boolean g() {
        return false;
    }

    @Override // pr5
    public final or5 g1(do4 do4Var) {
        return new qr5(do4Var);
    }

    @Override // jz8
    public final Object get() {
        return xfc.a;
    }

    @Override // m2d
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // vc2
    public final boolean h() {
        return true;
    }

    @Override // i40
    public final void i0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        switch (this.a) {
            case 17:
                (i == 6 ? i40.l : i > i2 ? i40.i : i < i2 ? i40.j : i40.k).i0(shortBuffer, i, shortBuffer2, i2);
                break;
            default:
                if (i2 != 1 && i2 != 2) {
                    no5.i("Output must be 2 or 1 channels");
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
                            shortBuffer2.put(iaf.z3(s2, s3));
                        }
                    }
                    break;
                }
        }
    }

    @Override // vc2
    public final boolean i1() {
        return false;
    }

    @Override // vc2
    public final boolean i2(int i) {
        return false;
    }

    @Override // xz1
    public final int j() {
        return 0;
    }

    @Override // vc2
    public final /* synthetic */ boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override // vc2
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        return false;
    }

    @Override // vc2
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override // vc2
    public final boolean k1(bd2 bd2Var, int i) {
        return false;
    }

    @Override // xz1
    public final TLRPC.Peer l() {
        return null;
    }

    @Override // vc2
    public final dpb l2() {
        return null;
    }

    @Override // bm0
    public final float m1() {
        return 0.0f;
    }

    @Override // vc2
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // bm0
    public final int p0() {
        return 0;
    }

    @Override // bm0
    public final int p1() {
        return 0;
    }

    @Override // vc2
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // i40
    public final int s1(int i, int i2, int i3) {
        switch (this.a) {
            case 17:
                return (i2 == 6 ? i40.l : i2 > i3 ? i40.i : i2 < i3 ? i40.j : i40.k).s1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override // vc2
    public final String t(long j) {
        return null;
    }

    @Override // rea
    public final aea t0(i7f i7fVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        g40 g40Var = jSONObject.has("session") ? new g40(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new g40(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new aea(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), g40Var, new j10(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // vc2
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    @Override // vc2
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean w1() {
        return false;
    }

    @Override // xz1
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override // bm0
    public final int x0() {
        return 352321535;
    }

    @Override // bm0
    public final int x1() {
        return 0;
    }

    @Override // vc2
    public final boolean y0(long j) {
        return false;
    }

    @Override // xz1
    public final int z0() {
        return 0;
    }

    @Override // s7e
    public final Object zza() {
        throw new IllegalStateException();
    }

    public /* synthetic */ yk2(byte b2) {
        this.a = b2;
    }

    @Override // xz1
    public final void B() {
    }

    @Override // xz1
    public final void B1() {
    }

    @Override // xz1
    public final void D1() {
    }

    @Override // xz1
    public final void I() {
    }

    @Override // xz1
    public final void O1() {
    }

    @Override // xz1
    public final void P1() {
    }

    @Override // vc2
    public final void Q0() {
    }

    @Override // xz1
    public final void R() {
    }

    @Override // xz1
    public final void R0() {
    }

    @Override // xz1
    public final void S1() {
    }

    @Override // xz1
    public final void V0() {
    }

    @Override // xz1
    public final void W0() {
    }

    @Override // xz1
    public final void Y0() {
    }

    @Override // xz1
    public final void a() {
    }

    @Override // vc2
    public final void d() {
    }

    @Override // vc2
    public final void d2() {
    }

    @Override // xz1
    public final void e() {
    }

    @Override // xz1
    public final void e0() {
    }

    @Override // xz1
    public final void e1() {
    }

    @Override // xz1
    public final void f0() {
    }

    @Override // vc2
    public final void i() {
    }

    @Override // vc2
    public final void k2() {
    }

    @Override // xz1
    public final void m0() {
    }

    @Override // xz1
    public final void n() {
    }

    @Override // xz1
    public final void o1() {
    }

    @Override // vc2
    public final void q() {
    }

    @Override // xz1
    public final void r() {
    }

    @Override // vc2
    public final void r0() {
    }

    @Override // xz1
    public final void v() {
    }

    @Override // vc2
    public final void z1() {
    }

    @Override // vc2
    public final void A(bd2 bd2Var) {
    }

    @Override // xz1
    public final void C(boolean z) {
    }

    @Override // vc2
    public final void C0(bd2 bd2Var) {
    }

    @Override // xz1
    public final void C1(int i) {
    }

    @Override // xz1
    public final void E1(boolean z) {
    }

    @Override // vc2
    public final void G(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void I1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void J0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void O(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Q(bd2 bd2Var) {
    }

    @Override // vc2
    public final void T(s67 s67Var) {
    }

    @Override // vc2
    public final void T0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void X0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Y(int i) {
    }

    @Override // vc2
    public final void Z0(bd2 bd2Var) {
    }

    @Override // d40
    public final void c(String str) {
    }

    @Override // xz1
    public final void c1(CharSequence charSequence) {
    }

    @Override // vc2
    public final void d0(s67 s67Var) {
    }

    @Override // vc2
    public final void e2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void g0(String str) {
    }

    @Override // vc2
    public final void h1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void j0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void k(bd2 bd2Var) {
    }

    @Override // vc2
    public final void m2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void n1(p67 p67Var) {
    }

    @Override // xz1
    public final void o(float f2) {
    }

    @Override // xz1
    public final void p(boolean z) {
    }

    @Override // xz1
    public final void v0(int i) {
    }

    @Override // vc2
    public final void v1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void K1(String str, String str2) {
    }

    @Override // vc2
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override // vc2
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // vc2
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // vc2
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void q1(bd2 bd2Var, int i) {
    }

    @Override // d40
    public final void s(String str, Throwable th) {
    }

    @Override // vc2
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override // xz1
    public final void y(float f2, int i) {
    }

    @Override // vc2
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    @Override // vc2
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // vc2
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override // vc2
    public final void K0(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // xz1
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // xz1
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override // vc2
    public final void a2(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void f1(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override // vc2
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void u(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void W(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // vc2
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // vc2
    public final void q0(bd2 bd2Var, float f2, float f3, boolean z) {
    }

    @Override // vc2
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // vc2
    public final void H(bd2 bd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // vc2
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // vc2
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // xz1
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // xz1
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override // vc2
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // vc2
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
