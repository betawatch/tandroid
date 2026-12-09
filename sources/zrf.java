// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.net.Uri;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.text.style.CharacterStyle;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zrf implements ts2, sga, kbc, v61, d68, dnb, au3, xnc, rcd, im0, wya, pd2, me8 {
    public static zrf b;
    public static final zrf c = new zrf(1);
    public static final zrf d = new zrf(2);
    public static final /* synthetic */ zrf e = new zrf(4);
    public static final zrf f = new zrf(5);
    public static final zrf h = new zrf(6);
    public static final zrf n = new zrf(7);
    public static final zrf r = new zrf(8);
    public static final /* synthetic */ zrf s = new zrf(9);
    public static final zrf w = new zrf(10);
    public static final zrf x = new zrf(11);
    public static final /* synthetic */ zrf y = new zrf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ zrf(byte b2) {
        this.a = b2;
    }

    public static al0 C(byte[][] bArr, int i) {
        int i2 = i << 1;
        al0 al0Var = new al0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = al0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (al0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    al0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return al0Var;
    }

    public static byte[][] Q3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void T3(String str) {
        if (str == null || str.length() == 0) {
            throw new e60("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new e60("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void W3(n1e n1eVar, rd6 rd6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (n1eVar.G) {
            a0e a0eVar = (a0e) n1eVar.G.remove(rd6Var);
            if (a0eVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            ib4 ib4Var = null;
            a0eVar.b.j().b = null;
            if (z) {
                t0f t0fVar = n1eVar.B;
                ib4[] ib4VarArr = t0fVar == null ? null : t0fVar.b;
                if (ib4VarArr != null) {
                    int length = ib4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        ib4 ib4Var2 = ib4VarArr[i];
                        if ("location_updates_with_callback".equals(ib4Var2.a)) {
                            ib4Var = ib4Var2;
                            break;
                        }
                        i++;
                    }
                    if (ib4Var != null && ib4Var.b() >= 1) {
                        vgf vgfVar = (vgf) n1eVar.k();
                        yxd yxdVar = new yxd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = vgfVar.R();
                        int i2 = nud.a;
                        R.writeInt(1);
                        int r2 = r7f.r(R, 20293);
                        r7f.q(R, 1, 4);
                        R.writeInt(2);
                        r7f.f(R, 3, a0eVar);
                        r7f.s(R, r2);
                        nud.c(R, yxdVar);
                        vgfVar.V(R, 89);
                    }
                }
                vgf vgfVar2 = (vgf) n1eVar.k();
                kyd kydVar = new kyd(taskCompletionSource);
                int i3 = a0e.c;
                IInterface queryLocalInterface = a0eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface glfVar = queryLocalInterface instanceof wof ? (wof) queryLocalInterface : new glf(a0eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = kydVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface rveVar = queryLocalInterface2 instanceof c6f ? (c6f) queryLocalInterface2 : new rve(kydVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = vgfVar2.R();
                int i4 = nud.a;
                R2.writeInt(1);
                int r3 = r7f.r(R2, 20293);
                r7f.q(R2, 1, 4);
                R2.writeInt(2);
                r7f.f(R2, 5, glfVar.asBinder());
                r7f.f(R2, 6, rveVar.asBinder());
                r7f.s(R2, r3);
                vgfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // dnb
    public final int A(ur4 ur4Var) {
        String str = ur4Var.t;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        jh6.j(k10.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // pd2
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
        byte b2 = this.a;
    }

    @Override // me8
    public final /* bridge */ /* synthetic */ Object B(em9 em9Var) {
        return null;
    }

    @Override // pd2
    public final void B0(vd2 vd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void B1() {
        byte b2 = this.a;
    }

    @Override // im0
    public final int C0() {
        return 0;
    }

    @Override // pd2
    public final boolean C1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void D0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // im0
    public final int E1() {
        return 0;
    }

    @Override // pd2
    public final void F(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void G(vd2 vd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // im0
    public final float G0() {
        return -1.0f;
    }

    @Override // pd2
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void H1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // im0
    public final float I0() {
        return -1.0f;
    }

    @Override // pd2
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void J1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void K0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final em8 K1() {
        byte b2 = this.a;
        return null;
    }

    @Override // pd2
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void L1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void M0(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean M1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // pd2
    public final String N0(vd2 vd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // pd2
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void O(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void O0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void O1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final int P(vd2 vd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // pd2
    public final void Q(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final tw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override // pd2
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void S(pa7 pa7Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void S0() {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean S1(pa7 pa7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // pd2
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // im0
    public final int U() {
        return 0;
    }

    @Override // pd2
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void V(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void W0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean X1(vd2 vd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final CharacterStyle Z(vd2 vd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // im0
    public final int Z1() {
        return 0;
    }

    @Override // pd2
    public final void a1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // kbc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // pd2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void b2(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // au3
    public final ut3 c(xt3 xt3Var, ur4 ur4Var) {
        if (ur4Var.x == null) {
            return null;
        }
        return new d74(new tt3(6001, new wic()));
    }

    @Override // pd2
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void c1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // sga
    public final Object d() {
        return new rp7(true);
    }

    @Override // pd2
    public final void d0(pa7 pa7Var) {
        byte b2 = this.a;
    }

    @Override // au3
    public final zt3 e(xt3 xt3Var, ur4 ur4Var) {
        return zt3.t;
    }

    @Override // ts2
    public final Object e0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new r89(dhc.class, Executor.class));
                f2.getClass();
                return new y74((Executor) f2);
            case 4:
                return new ro7(ao2Var.H(qo7.class));
            default:
                return new qo7(ao2Var.c(g1e.class));
        }
    }

    @Override // pd2
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void e2() {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override // pd2
    public final void f2(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void g() {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void h0(vd2 vd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // v61
    public final byte[] i(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // pd2
    public final void i1(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // dnb
    public final boolean j(ur4 ur4Var) {
        String str = ur4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // pd2
    public final void j0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void j1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean j2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void k(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean k0(vd2 vd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // xnc
    public final boolean l() {
        w50 w50Var = nwb.d5;
        if (w50Var == null) {
            w50Var = new w50();
            nwb.d5 = w50Var;
        }
        return w50Var.i != null;
    }

    @Override // pd2
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean l1() {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void l2() {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final /* synthetic */ boolean m1(pa7 pa7Var) {
        byte b2 = this.a;
        return nq1.a(pa7Var);
    }

    @Override // pd2
    public final qub m2() {
        byte b2 = this.a;
        return null;
    }

    @Override // sga
    public final void n(Object obj, fhc fhcVar) {
        ly4 a;
        Map a2 = ((rp7) obj).a();
        ds8 n2 = fs8.n();
        for (Map.Entry entry : a2.entrySet()) {
            as8 as8Var = (as8) entry.getKey();
            Object value = entry.getValue();
            String str = as8Var.a;
            if (value instanceof Boolean) {
                is8 v = ks8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((ks8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                is8 v2 = ks8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((ks8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                is8 v3 = ks8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((ks8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                is8 v4 = ks8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((ks8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                is8 v5 = ks8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((ks8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                is8 v6 = ks8.v();
                v6.c();
                ((ks8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                is8 v7 = ks8.v();
                gs8 o = hs8.o();
                o.c();
                ((hs8) o.b).l((Set) value);
                v7.c();
                ((ks8) v7.b).D((hs8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    bqb.d("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                is8 v8 = ks8.v();
                byte[] bArr = (byte[]) value;
                w61 j = w61.j(0, bArr.length, bArr);
                v8.c();
                ((ks8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((fs8) n2.b).m().put(str, (ks8) a);
        }
        fs8 fs8Var = (fs8) n2.a();
        int a3 = fs8Var.a(null);
        Logger logger = xm2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        xm2 xm2Var = new xm2(fhcVar, a3);
        fs8Var.b(xm2Var);
        if (xm2Var.d > 0) {
            xm2Var.j();
        }
    }

    @Override // pd2
    public final void n0(vd2 vd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean n1(vd2 vd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void n2(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // wya
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        int i;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i5 = i2 - intValue;
                if (i2 + i5 <= stackTraceElementArr.length) {
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (stackTraceElementArr[intValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                        }
                    }
                    int intValue2 = i2 - num.intValue();
                    if (i4 < 10) {
                        System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr2, i3, intValue2);
                        i3 += intValue2;
                        i4++;
                    }
                    i = (intValue2 - 1) + i2;
                    hashMap.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
            }
            stackTraceElementArr2[i3] = stackTraceElementArr[i2];
            i3++;
            i4 = 1;
            i = i2;
            hashMap.put(stackTraceElement, Integer.valueOf(i2));
            i2 = i + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i3];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i3);
        return i3 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    @Override // pd2
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void o1(vd2 vd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // sga
    public final Object p(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            fs8 o = fs8.o(fileInputStream);
            rp7 rp7Var = new rp7(false);
            bs8[] bs8VarArr = (bs8[]) Arrays.copyOf(new bs8[0], 0);
            rp7Var.b();
            if (bs8VarArr.length > 0) {
                bs8 bs8Var = bs8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                ks8 ks8Var = (ks8) entry.getValue();
                str.getClass();
                ks8Var.getClass();
                int u = ks8Var.u();
                switch (u == 0 ? -1 : cs8.a[js8.F(u)]) {
                    case -1:
                        throw new g03("Value case is null.", null);
                    case 0:
                    default:
                        throw new zr2();
                    case 1:
                        rp7Var.d(new as8(str), Boolean.valueOf(ks8Var.l()));
                        break;
                    case 2:
                        rp7Var.d(new as8(str), Float.valueOf(ks8Var.p()));
                        break;
                    case 3:
                        rp7Var.d(new as8(str), Double.valueOf(ks8Var.o()));
                        break;
                    case 4:
                        rp7Var.d(new as8(str), Integer.valueOf(ks8Var.q()));
                        break;
                    case 5:
                        rp7Var.d(new as8(str), Long.valueOf(ks8Var.r()));
                        break;
                    case 6:
                        as8 as8Var = new as8(str);
                        String s2 = ks8Var.s();
                        s2.getClass();
                        rp7Var.d(as8Var, s2);
                        break;
                    case 7:
                        as8 as8Var2 = new as8(str);
                        bx5 n2 = ks8Var.t().n();
                        n2.getClass();
                        rp7Var.d(as8Var2, sn2.m(n2));
                        break;
                    case 8:
                        as8 as8Var3 = new as8(str);
                        w61 m = ks8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = cx5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        rp7Var.d(as8Var3, bArr);
                        break;
                    case 9:
                        throw new g03("Value not set.", null);
                }
            }
            return new rp7(new LinkedHashMap(rp7Var.a()), true);
        } catch (px5 e2) {
            throw new g03("Unable to parse preferences proto.", e2);
        }
    }

    @Override // im0
    public final int p0() {
        return 0;
    }

    @Override // pd2
    public final void p1(ma7 ma7Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void q0(vd2 vd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // im0
    public final float q1() {
        return 0.0f;
    }

    @Override // xnc
    public final void r(boolean z, float[] fArr) {
        w50 w50Var = nwb.d5;
        if (w50Var == null) {
            w50Var = new w50();
            nwb.d5 = w50Var;
        }
        w50Var.d(z, fArr);
    }

    @Override // pd2
    public final void r0() {
        byte b2 = this.a;
    }

    @Override // im0
    public final int r1() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // rcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final al0 s(String str, jg0 jg0Var, EnumMap enumMap) {
        int i;
        u54 u54Var;
        kv3 kv3Var;
        boolean z;
        char c2;
        char c3;
        boolean z2;
        int i2;
        int i3;
        int[][] iArr;
        int i4;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        char charAt;
        int i7;
        char charAt2;
        if (jg0Var != jg0.c) {
            jh6.i(jg0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        u54 u54Var2 = u54.d;
        boolean parseBoolean = enumMap.containsKey(u54Var2) ? Boolean.parseBoolean(enumMap.get(u54Var2).toString()) : false;
        u54 u54Var3 = u54.e;
        if (enumMap.containsKey(u54Var3)) {
            String obj = enumMap.get(u54Var3).toString();
            if (obj == null) {
                c9d.i("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    jh6.j("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                u54Var = u54.f;
                if (enumMap.containsKey(u54Var)) {
                    enumMap.get(u54Var).getClass();
                    ffc.d();
                    return null;
                }
                u54 u54Var4 = u54.c;
                int parseInt = enumMap.containsKey(u54Var4) ? Integer.parseInt(enumMap.get(u54Var4).toString()) : 30;
                u54 u54Var5 = u54.a;
                int parseInt2 = enumMap.containsKey(u54Var5) ? Integer.parseInt(enumMap.get(u54Var5).toString()) : 2;
                u54 u54Var6 = u54.b;
                Charset forName = enumMap.containsKey(u54Var6) ? Charset.forName(enumMap.get(u54Var6).toString()) : null;
                u54 u54Var7 = u54.h;
                boolean z5 = enumMap.containsKey(u54Var7) && Boolean.parseBoolean(enumMap.get(u54Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    jh6.j("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = f28.a;
                if (str.isEmpty()) {
                    throw new d50("Empty message not allowed");
                }
                if (2 == i) {
                    f28.a(dv7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    f28.a(dv7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    kv3Var = new tm4(str, forName);
                } else {
                    e26 e26Var = new e26((byte) 1);
                    e26Var.b = str;
                    Charset charset = f28.e;
                    if (forName == null) {
                        forName = charset;
                        kv3Var = e26Var;
                    } else {
                        kv3Var = e26Var;
                        if (!charset.equals(forName)) {
                            vl1 a = vl1.a(forName);
                            kv3Var = e26Var;
                            if (a != null) {
                                f28.f(a.a[0], sb);
                                kv3Var = e26Var;
                            }
                        }
                    }
                }
                int length = kv3Var.length();
                int F = js8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    f28.e(0, length, 0, kv3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        f28.c(0, kv3Var.length(), 0, kv3Var, sb);
                    } else {
                        byte[] bytes = kv3Var.toString().getBytes(forName);
                        f28.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (kv3Var.C(i9)) {
                                f28.f(kv3Var.A(i9), sb);
                                i9++;
                            } else {
                                int length2 = kv3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !kv3Var.C(i12)) {
                                        char charAt3 = kv3Var.charAt(i12);
                                        if (charAt3 < c4 || charAt3 > '9') {
                                            break;
                                        }
                                        i13++;
                                        i12++;
                                        c4 = '0';
                                    }
                                    i4 = i13;
                                } else {
                                    i4 = 0;
                                }
                                int i14 = 13;
                                if (i4 >= 13) {
                                    sb.append((char) 902);
                                    f28.d(kv3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = kv3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !kv3Var.C(i15)) {
                                            char charAt4 = kv3Var.charAt(i15);
                                            z4 = z5;
                                            if (charAt4 < '0' || charAt4 > '9') {
                                                i7 = 13;
                                                break;
                                            }
                                            i16++;
                                            i15++;
                                            z5 = z4;
                                            i14 = 13;
                                        }
                                        z4 = z5;
                                        i7 = i14;
                                        if (i16 >= i7) {
                                            i5 = (i15 - i9) - i16;
                                            break;
                                        }
                                        if (i16 <= 0) {
                                            if (kv3Var.C(i15) || ((charAt2 = kv3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
                                                break;
                                            }
                                            i15++;
                                        }
                                        parseBoolean = z3;
                                        z5 = z4;
                                        i14 = 13;
                                    }
                                    i5 = i15 - i9;
                                    if (i5 >= 5 || i4 == length) {
                                        if (i10 != 0) {
                                            sb.append((char) 900);
                                            i6 = 0;
                                            i10 = 0;
                                        } else {
                                            i6 = i11;
                                        }
                                        int e2 = f28.e(i9, i5, i6, kv3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = kv3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !kv3Var.C(i18) && (charAt = kv3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(kv3Var.charAt(i17))) {
                                                char charAt5 = kv3Var.charAt(i17);
                                                throw new d50("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : kv3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    f28.c(i9, 1, 0, kv3Var, sb);
                                                } else {
                                                    f28.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            f28.c(i9, i9 + i20, i10, kv3Var, sb);
                                        } else {
                                            f28.b(bytes2.length, i10, sb, bytes2);
                                        }
                                        i10 = 1;
                                        i11 = 0;
                                        i9 += i20;
                                    }
                                }
                                parseBoolean = z3;
                                z5 = z4;
                            }
                        }
                        break loop0;
                    }
                    z = parseBoolean;
                } else {
                    z = parseBoolean;
                    sb.append((char) 902);
                    f28.d(kv3Var, 0, length, sb);
                }
                String sb2 = sb.toString();
                int length5 = sb2.length();
                float f2 = 0.0f;
                int[] iArr2 = null;
                int i21 = 2;
                int i22 = 2;
                while (true) {
                    if (i21 > 30) {
                        i21 = i22;
                        break;
                    }
                    int i23 = length5 + 1 + i8;
                    int i24 = i23 / i21;
                    int i25 = i24 + 1;
                    if (i21 * i25 < i23 + i21) {
                        i24 = i25;
                    }
                    if (i24 < 2) {
                        break;
                    }
                    if (i24 <= 30) {
                        float f3 = (((i21 * 17) + 69) * 0.357f) / (i24 * 2.0f);
                        if (iArr2 == null || Math.abs(f3 - 3.0f) <= Math.abs(f2 - 3.0f)) {
                            iArr2 = new int[]{i21, i24};
                            f2 = f3;
                        }
                    }
                    i22 = i21;
                    i21++;
                }
                if (iArr2 == null) {
                    int i26 = length5 + 1 + i8;
                    int i27 = i26 / i21;
                    int i28 = i27 + 1;
                    if (i21 * i28 < i26 + i21) {
                        i27 = i28;
                    }
                    if (i27 < 2) {
                        c2 = 0;
                        c3 = 1;
                        iArr2 = new int[]{2, 2};
                        if (iArr2 != null) {
                            throw new d50("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new d50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                        }
                        int i32 = length5 + i31 + 1;
                        StringBuilder sb3 = new StringBuilder(i32);
                        sb3.append((char) i32);
                        sb3.append(sb2);
                        for (int i33 = 0; i33 < i31; i33++) {
                            sb3.append((char) 900);
                        }
                        String sb4 = sb3.toString();
                        if (parseInt2 < 0 || parseInt2 > 8) {
                            jh6.j("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = wpd.a;
                                if (i35 >= 1) {
                                    cArr[i35] = (char) ((cArr[i35 - 1] + (929 - ((iArr[parseInt2][i35] * charAt6) % 929))) % 929);
                                    i35--;
                                }
                            }
                            cArr[0] = (char) ((929 - ((charAt6 * iArr[parseInt2][0]) % 929)) % 929);
                        }
                        StringBuilder sb5 = new StringBuilder(i8);
                        for (int i36 = i8 - 1; i36 >= 0; i36--) {
                            char c5 = cArr[i36];
                            if (c5 != 0) {
                                cArr[i36] = (char) (929 - c5);
                            }
                            sb5.append(cArr[i36]);
                        }
                        String sb6 = sb5.toString();
                        kg0 kg0Var = new kg0();
                        kg0Var.d = new lg0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((lg0[]) kg0Var.d)[i37] = new lg0(((i29 + 4) * 17) + 1);
                        }
                        kg0Var.c = i29 * 17;
                        kg0Var.b = i30;
                        kg0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            kg0Var.a++;
                            vpd.a(130728, 17, kg0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = js8.g(i30, 1, 3, i41);
                                i3 = (i29 - 1) + i41;
                            } else if (i40 == 1) {
                                int i42 = (i39 / 3) * 30;
                                int i43 = i30 - 1;
                                int i44 = (parseInt2 * 3) + i42 + (i43 % 3);
                                int i45 = i42 + (i43 / 3);
                                i2 = i44;
                                i3 = i45;
                            } else {
                                int i46 = (i39 / 3) * 30;
                                i2 = (i29 - 1) + i46;
                                i3 = (parseInt2 * 3) + i46 + ((i30 - 1) % 3);
                            }
                            int[][] iArr3 = vpd.a;
                            vpd.a(iArr3[i40][i2], 17, kg0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                vpd.a(iArr3[i40][concat.charAt(i38)], 17, kg0Var.b());
                                i38++;
                            }
                            if (z) {
                                vpd.a(260649, 1, kg0Var.b());
                            } else {
                                vpd.a(iArr3[i40][i3], 17, kg0Var.b());
                                vpd.a(260649, 18, kg0Var.b());
                            }
                        }
                        byte[][] d2 = kg0Var.d(1, 4);
                        if (d2[0].length < d2.length) {
                            d2 = Q3(d2);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d2[0].length, 0 / d2.length);
                        if (min <= 1) {
                            return C(d2, parseInt);
                        }
                        byte[][] d3 = kg0Var.d(min, min << 2);
                        if (z2) {
                            d3 = Q3(d3);
                        }
                        return C(d3, parseInt);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            u54Var = u54.f;
            if (enumMap.containsKey(u54Var)) {
            }
        }
        i = 1;
        u54Var = u54.f;
        if (enumMap.containsKey(u54Var)) {
        }
    }

    @Override // pd2
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // pd2
    public final void t1(vd2 vd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void u(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void u0(vd2 vd2Var, long j) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // dnb
    public final fnb v(ur4 ur4Var) {
        char c2;
        String str = ur4Var.t;
        List list = ur4Var.w;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    xs2 xs2Var = new xs2();
                    z58 z58Var = new z58((byte[]) list.get(0));
                    int H = z58Var.H();
                    int H2 = z58Var.H();
                    Paint paint = new Paint();
                    xs2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    xs2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    xs2Var.c = new Canvas();
                    xs2Var.d = new tu3(719, 575, 0, 719, 0, 575);
                    xs2Var.e = new su3(0, new int[]{0, -1, -16777216, -8421505}, xs2.j(), xs2.k());
                    xs2Var.f = new yu3(H, H2);
                    return xs2Var;
                case 1:
                    return new t7d((byte) 12);
                case 2:
                    return new wr3();
                case 3:
                    return new vec((byte) 5);
                case 4:
                    return new ggc(list);
                case 5:
                    return new iya(list);
                case 6:
                    return new yvc(list);
                case 7:
                    return new smb();
                case '\b':
                    return new cfc();
            }
        }
        jh6.j(k10.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override // pd2
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // d68
    public final Object w(Uri uri, u93 u93Var) {
        return Long.valueOf(wkc.W(new BufferedReader(new InputStreamReader(u93Var)).readLine()));
    }

    @Override // pd2
    public final boolean w0(vd2 vd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(vd2Var.getContext(), str);
    }

    @Override // au3
    public final int x(ur4 ur4Var) {
        return ur4Var.x != null ? 1 : 0;
    }

    @Override // pd2
    public final void x1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // pd2
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final boolean y1() {
        byte b2 = this.a;
        return false;
    }

    @Override // pd2
    public final void z(vd2 vd2Var) {
        byte b2 = this.a;
    }

    private final void E0() {
    }

    private final void F0() {
    }

    private final void K3() {
    }

    private final void L3() {
    }

    private final void O3() {
    }

    private final void P3() {
    }

    private final void U3() {
    }

    private final void V3() {
    }

    private final void Y2() {
    }

    private final void Z2() {
    }

    private final void i0() {
    }

    private final void m0() {
    }

    private final void y2() {
    }

    private final void z2() {
    }

    @Override // au3
    public final void a() {
    }

    @Override // au3
    public final void release() {
    }

    private final void A0(vd2 vd2Var) {
    }

    private final void D1(vd2 vd2Var) {
    }

    private final void I2(vd2 vd2Var) {
    }

    private final void J2(vd2 vd2Var) {
    }

    private final void L0(vd2 vd2Var) {
    }

    private final void M3(int i) {
    }

    private final void N3(int i) {
    }

    private final void O2(vd2 vd2Var) {
    }

    private final void P0(vd2 vd2Var) {
    }

    private final void P1(vd2 vd2Var) {
    }

    private final void P2(vd2 vd2Var) {
    }

    private final void Q1(vd2 vd2Var) {
    }

    private final void Q2(vd2 vd2Var) {
    }

    private final void R2(vd2 vd2Var) {
    }

    private final void R3(pa7 pa7Var) {
    }

    private final void S2(vd2 vd2Var) {
    }

    private final void S3(pa7 pa7Var) {
    }

    private final void T2(vd2 vd2Var) {
    }

    private final void U0(vd2 vd2Var) {
    }

    private final void V0(vd2 vd2Var) {
    }

    private final void W2(vd2 vd2Var) {
    }

    private final void X2(vd2 vd2Var) {
    }

    private final void Y1(vd2 vd2Var) {
    }

    private final void a2(vd2 vd2Var) {
    }

    private final void f1(vd2 vd2Var) {
    }

    private final void g1(vd2 vd2Var) {
    }

    private final void g3(String str) {
    }

    private final void h3(String str) {
    }

    private final void k1(ma7 ma7Var) {
    }

    private final void m3(vd2 vd2Var) {
    }

    private final void n3(vd2 vd2Var) {
    }

    private final void q2(vd2 vd2Var) {
    }

    private final void q3(vd2 vd2Var) {
    }

    private final void r2(vd2 vd2Var) {
    }

    private final void r3(vd2 vd2Var) {
    }

    private final void s1(ma7 ma7Var) {
    }

    private final void s2(vd2 vd2Var) {
    }

    private final void s3(pa7 pa7Var) {
    }

    private final void t2(vd2 vd2Var) {
    }

    private final void t3(pa7 pa7Var) {
    }

    private final void u3(vd2 vd2Var) {
    }

    private final void v0(vd2 vd2Var) {
    }

    private final void v3(vd2 vd2Var) {
    }

    private final void x0(vd2 vd2Var) {
    }

    private final void y3(vd2 vd2Var) {
    }

    private final void z0(vd2 vd2Var) {
    }

    private final void z1(vd2 vd2Var) {
    }

    private final void z3(vd2 vd2Var) {
    }

    private final void A3(vd2 vd2Var, boolean z) {
    }

    private final void C3(vd2 vd2Var, boolean z) {
    }

    private final void E3(vd2 vd2Var, boolean z) {
    }

    private final void F1(vd2 vd2Var, qr0 qr0Var) {
    }

    private final void G3(vd2 vd2Var, boolean z) {
    }

    private final void I1(vd2 vd2Var, qr0 qr0Var) {
    }

    private final void K(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void K2(String str, String str2) {
    }

    private final void L2(String str, String str2) {
    }

    private final void Q0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void R1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void T0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void a0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void g2(vd2 vd2Var, int i) {
    }

    private final void h2(vd2 vd2Var, int i) {
    }

    private final void i3(vd2 vd2Var, long j) {
    }

    private final void j3(vd2 vd2Var, long j) {
    }

    private final void o2(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void p2(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void w2(vd2 vd2Var, int i) {
    }

    private final void w3(vd2 vd2Var, lb8 lb8Var) {
    }

    private final void x2(vd2 vd2Var, int i) {
    }

    private final void x3(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override // au3
    public final void h(Looper looper, jo8 jo8Var) {
    }

    private final void A2(vd2 vd2Var, float f2, float f3) {
    }

    private final void B2(vd2 vd2Var, float f2, float f3) {
    }

    private final void B3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void D3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void F3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void H(vd2 vd2Var, float f2, float f3) {
    }

    private final void H3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void I(vd2 vd2Var, float f2, float f3) {
    }

    private final void M2(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void U2(vd2 vd2Var, float f2, float f3) {
    }

    private final void V2(vd2 vd2Var, float f2, float f3) {
    }

    private final void a3(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void b1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    private final void b3(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void c2(vd2 vd2Var, int i, int i2) {
    }

    private final void d1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    private final void d2(vd2 vd2Var, int i, int i2) {
    }

    private final void o3(vd2 vd2Var, float f2, float f3) {
    }

    private final void p3(vd2 vd2Var, float f2, float f3) {
    }

    private final void C2(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void D2(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void c3(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void d3(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void e3(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void f3(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void u2(vd2 vd2Var, float f2, float f3, boolean z) {
    }

    private final void v2(vd2 vd2Var, float f2, float f3, boolean z) {
    }

    private final void E2(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void F2(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void G2(vd2 vd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void H2(vd2 vd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void k3(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void l3(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Y0(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void Z0(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void I3(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void J3(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
