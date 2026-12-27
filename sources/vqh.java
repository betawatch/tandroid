// default package

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.util.Log;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vqh implements ev2, bra, b7e, g60, ie9, pf2, a26, xb9, wn0, oua, z50, w63 {
    public static vqh I;
    public static vqh b;
    public final /* synthetic */ byte a;
    public static final vqh c = new vqh(1);
    public static final vqh d = new vqh(2);
    public static final /* synthetic */ vqh e = new vqh(3);
    public static final /* synthetic */ vqh f = new vqh(4);
    public static final vqh h = new vqh(5);
    public static final vqh n = new vqh(6);
    public static final vqh r = new vqh(7);
    public static final /* synthetic */ vqh s = new vqh(8);
    public static final vqh w = new vqh(9);
    public static final vqh x = new vqh(10);
    public static final vqh y = new vqh(11);
    public static final vqh H = new vqh(12);

    public /* synthetic */ vqh(byte b2) {
        this.a = b2;
    }

    public static synchronized void e() {
        synchronized (vqh.class) {
            if (b == null) {
                b = new vqh((byte) 0);
            }
        }
    }

    @Override // pf2
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override // wn0
    public final int E1() {
        return 0;
    }

    @Override // g60
    public final void G(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            g60.o.G(shortBuffer, i, shortBuffer2, i2, i3);
            return;
        }
        if (i > i2) {
            g60.m.G(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            po6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // wn0
    public final int G0() {
        return 352321535;
    }

    @Override // pf2
    public final boolean J() {
        return false;
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    @Override // wn0
    public final float K0() {
        return -1.0f;
    }

    @Override // pf2
    public final yu8 K1() {
        return null;
    }

    @Override // pf2
    public final boolean L() {
        return false;
    }

    @Override // pf2
    public final boolean M1(long j) {
        return false;
    }

    @Override // pf2
    public final int O() {
        return 0;
    }

    @Override // pf2
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override // pf2
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override // pf2
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override // pf2
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // pf2
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override // pf2
    public final by1 T() {
        return null;
    }

    @Override // pf2
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override // pf2
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override // xb9
    public final void a(int i, Serializable serializable) {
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

    @Override // pf2
    public final boolean a0() {
        return false;
    }

    @Override // b7e
    public final Object apply(Object obj) {
        sfh sfhVar = (sfh) obj;
        try {
            int i = sfhVar.i();
            byte[] bArr = new byte[i];
            zph zphVar = new zph(i, bArr);
            msh a = jsh.c.a(sfh.class);
            fqh fqhVar = zphVar.a;
            if (fqhVar == null) {
                fqhVar = new fqh(zphVar);
            }
            a.b(sfhVar, fqhVar);
            if (i - zphVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            zwd.h(qz6.n("Serializing ", sfhVar.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // pf2
    public final boolean b() {
        return false;
    }

    @Override // pf2
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    @Override // bra
    public final Object c() {
        return new mx7(true);
    }

    @Override // oua
    public final xta c1(yhg yhgVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        x50 x50Var = jSONObject.has("session") ? new x50(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new x50(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new xta(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), x50Var, new a30(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // xb9
    public final void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // pf2
    public final boolean d0() {
        return false;
    }

    @Override // bra
    public final void f(Object obj, yce yceVar) {
        c45 a;
        Map a2 = ((mx7) obj).a();
        a19 n2 = c19.n();
        for (Map.Entry entry : a2.entrySet()) {
            x09 x09Var = (x09) entry.getKey();
            Object value = entry.getValue();
            String str = x09Var.a;
            if (value instanceof Boolean) {
                f19 v = h19.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((h19) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                f19 v2 = h19.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((h19) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                f19 v3 = h19.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((h19) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                f19 v4 = h19.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((h19) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                f19 v5 = h19.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((h19) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                f19 v6 = h19.v();
                v6.c();
                ((h19) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                f19 v7 = h19.v();
                d19 o = e19.o();
                o.c();
                ((e19) o.b).l((Set) value);
                v7.c();
                ((h19) v7.b).D((e19) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    dld.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                f19 v8 = h19.v();
                byte[] bArr = (byte[]) value;
                k81 h2 = k81.h(0, bArr.length, bArr);
                v8.c();
                ((h19) v8.b).x(h2);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((c19) n2.b).m().put(str, (h19) a);
        }
        c19 c19Var = (c19) n2.a();
        int a3 = c19Var.a(null);
        Logger logger = gp2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        gp2 gp2Var = new gp2(yceVar, a3);
        c19Var.b(gp2Var);
        if (gp2Var.d > 0) {
            gp2Var.j();
        }
    }

    @Override // bra
    public final Object g(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            c19 o = c19.o(fileInputStream);
            mx7 mx7Var = new mx7(false);
            y09[] y09VarArr = (y09[]) Arrays.copyOf(new y09[0], 0);
            mx7Var.b();
            if (y09VarArr.length > 0) {
                y09 y09Var = y09VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                h19 h19Var = (h19) entry.getValue();
                str.getClass();
                h19Var.getClass();
                int u = h19Var.u();
                switch (u == 0 ? -1 : z09.a[g19.F(u)]) {
                    case -1:
                        throw new p23("Value case is null.", null);
                    case 0:
                    default:
                        throw new ku2();
                    case 1:
                        mx7Var.d(new x09(str), Boolean.valueOf(h19Var.l()));
                        break;
                    case 2:
                        mx7Var.d(new x09(str), Float.valueOf(h19Var.p()));
                        break;
                    case 3:
                        mx7Var.d(new x09(str), Double.valueOf(h19Var.o()));
                        break;
                    case 4:
                        mx7Var.d(new x09(str), Integer.valueOf(h19Var.q()));
                        break;
                    case 5:
                        mx7Var.d(new x09(str), Long.valueOf(h19Var.r()));
                        break;
                    case 6:
                        x09 x09Var = new x09(str);
                        String s2 = h19Var.s();
                        s2.getClass();
                        mx7Var.d(x09Var, s2);
                        break;
                    case 7:
                        x09 x09Var2 = new x09(str);
                        c46 n2 = h19Var.t().n();
                        n2.getClass();
                        mx7Var.d(x09Var2, bq2.m(n2));
                        break;
                    case 8:
                        x09 x09Var3 = new x09(str);
                        k81 m = h19Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = d46.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        mx7Var.d(x09Var3, bArr);
                        break;
                    case 9:
                        throw new p23("Value not set.", null);
                }
            }
            return new mx7(new LinkedHashMap(mx7Var.a()), true);
        } catch (r46 e2) {
            throw new p23("Unable to parse preferences proto.", e2);
        }
    }

    @Override // je9
    public final Object get() {
        return whe.a;
    }

    @Override // z50
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        if (i2 != 1 && i2 != 2) {
            po6.j("Output must be 2 or 1 channels");
            return;
        }
        int min = Math.min(shortBuffer.remaining() / i, shortBuffer2.remaining() / i2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            short s3 = shortBuffer.get();
            shortBuffer.position(shortBuffer.position() + 4);
            if (i2 == 2) {
                shortBuffer2.put(s2);
                shortBuffer2.put(s3);
            } else if (i2 == 1) {
                shortBuffer2.put(yhg.l(s2, s3));
            }
        }
    }

    @Override // pf2
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override // pf2
    public final boolean i() {
        return true;
    }

    @Override // pf2
    public final boolean i1() {
        return false;
    }

    @Override // pf2
    public final boolean i2(int i) {
        return false;
    }

    @Override // pf2
    public final /* synthetic */ boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override // pf2
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override // z50
    public final int k(int i, int i2, int i3) {
        return (i / i2) * i3;
    }

    @Override // pf2
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override // pf2
    public final boolean k1(wf2 wf2Var, int i) {
        return false;
    }

    @Override // wn0
    public final int l() {
        return 1711276032;
    }

    @Override // pf2
    public final rpd l2() {
        return null;
    }

    @Override // wn0
    public final int m0() {
        return 872415231;
    }

    @Override // pf2
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // wn0
    public final float o1() {
        return 0.0f;
    }

    @Override // wn0
    public final int p1() {
        return 0;
    }

    @Override // pf2
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // pf2
    public final String u(long j) {
        return null;
    }

    @Override // pf2
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override // pf2
    public final int v0() {
        return 0;
    }

    @Override // pf2
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 1:
                Object g = jq2Var.g(new yh9(wce.class, Executor.class));
                g.getClass();
                return new kc4((Executor) g);
            case 2:
            default:
                return new hzf((h5g) jq2Var.a(h5g.class), (lc4) jq2Var.a(lc4.class));
            case 3:
                return new i5g((bu7) jq2Var.a(bu7.class));
        }
    }

    @Override // pf2
    public final boolean x1() {
        return false;
    }

    @Override // a26
    public final z16 y(ti4 ti4Var) {
        return new b26(ti4Var);
    }

    @Override // pf2
    public final boolean y0(long j) {
        return false;
    }

    @Override // wn0
    public final int z0() {
        return 0;
    }

    @Override // pf2
    public final void A1() {
    }

    @Override // pf2
    public final void S0() {
    }

    @Override // pf2
    public final void d2() {
    }

    @Override // pf2
    public final void j() {
    }

    @Override // pf2
    public final void k2() {
    }

    @Override // pf2
    public final void q0() {
    }

    @Override // pf2
    public final void r() {
    }

    @Override // pf2
    public final void B(wf2 wf2Var) {
    }

    @Override // pf2
    public final void D0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void F(wf2 wf2Var) {
    }

    @Override // pf2
    public final void H1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void J1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void L0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void P(wf2 wf2Var) {
    }

    @Override // pf2
    public final void P1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void Q0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void R(wf2 wf2Var) {
    }

    @Override // pf2
    public final void T0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void U(vh7 vh7Var) {
    }

    @Override // pf2
    public final void W0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void Z(int i) {
    }

    @Override // pf2
    public final void Z0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void e0(vh7 vh7Var) {
    }

    @Override // pf2
    public final void e2(wf2 wf2Var) {
    }

    @Override // pf2
    public final void f0(String str) {
    }

    @Override // pf2
    public final void g1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void i0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void m1(sh7 sh7Var) {
    }

    @Override // pf2
    public final void m2(wf2 wf2Var) {
    }

    @Override // pf2
    public final void n(wf2 wf2Var) {
    }

    @Override // pf2
    public final void w1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override // pf2
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pf2
    public final void L1(String str, String str2) {
    }

    @Override // pf2
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // pf2
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // pf2
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override // pf2
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override // pf2
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pf2
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override // pf2
    public final void r1(wf2 wf2Var, int i) {
    }

    @Override // pf2
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override // pf2
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override // pf2
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // pf2
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override // pf2
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // pf2
    public final void M0(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void c2(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void f1(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override // pf2
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override // pf2
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override // pf2
    public final void w(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // pf2
    public final void X(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // pf2
    public final void p0(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    @Override // pf2
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // pf2
    public final void H(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // pf2
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // pf2
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // pf2
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // pf2
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
