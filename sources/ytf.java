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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ytf implements et2, vha, idc, y61, z68, wob, pu3, rpc, ped, jm0, g0b, sd2, lf8 {
    public static ytf b;
    public static final ytf c = new ytf(1);
    public static final ytf d = new ytf(2);
    public static final /* synthetic */ ytf e = new ytf(4);
    public static final ytf f = new ytf(5);
    public static final ytf h = new ytf(6);
    public static final ytf n = new ytf(7);
    public static final ytf r = new ytf(8);
    public static final /* synthetic */ ytf s = new ytf(9);
    public static final ytf w = new ytf(10);
    public static final ytf x = new ytf(11);
    public static final /* synthetic */ ytf y = new ytf(12);
    public final /* synthetic */ byte a;

    public /* synthetic */ ytf(byte b2) {
        this.a = b2;
    }

    public static byte[][] R3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void U3(String str) {
        if (str == null || str.length() == 0) {
            throw new f60("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new f60("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static void X3(m3e m3eVar, re6 re6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (m3eVar.G) {
            a2e a2eVar = (a2e) m3eVar.G.remove(re6Var);
            if (a2eVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            yb4 yb4Var = null;
            a2eVar.b.j().b = null;
            if (z) {
                r2f r2fVar = m3eVar.B;
                yb4[] yb4VarArr = r2fVar == null ? null : r2fVar.b;
                if (yb4VarArr != null) {
                    int length = yb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        yb4 yb4Var2 = yb4VarArr[i];
                        if ("location_updates_with_callback".equals(yb4Var2.a)) {
                            yb4Var = yb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (yb4Var != null && yb4Var.b() >= 1) {
                        tif tifVar = (tif) m3eVar.k();
                        xzd xzdVar = new xzd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = tifVar.R();
                        int i2 = mwd.a;
                        R.writeInt(1);
                        int r2 = q9f.r(R, 20293);
                        q9f.q(R, 1, 4);
                        R.writeInt(2);
                        q9f.f(R, 3, a2eVar);
                        q9f.s(R, r2);
                        mwd.c(R, xzdVar);
                        tifVar.V(R, 89);
                    }
                }
                tif tifVar2 = (tif) m3eVar.k();
                j0e j0eVar = new j0e(taskCompletionSource);
                int i3 = a2e.c;
                IInterface queryLocalInterface = a2eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface enfVar = queryLocalInterface instanceof vqf ? (vqf) queryLocalInterface : new enf(a2eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = j0eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface qxeVar = queryLocalInterface2 instanceof a8f ? (a8f) queryLocalInterface2 : new qxe(j0eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = tifVar2.R();
                int i4 = mwd.a;
                R2.writeInt(1);
                int r3 = q9f.r(R2, 20293);
                q9f.q(R2, 1, 4);
                R2.writeInt(2);
                q9f.f(R2, 5, enfVar.asBinder());
                q9f.f(R2, 6, qxeVar.asBinder());
                q9f.s(R2, r3);
                tifVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    public static bl0 z(byte[][] bArr, int i) {
        int i2 = i << 1;
        bl0 bl0Var = new bl0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = bl0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (bl0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    bl0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return bl0Var;
    }

    @Override // jm0
    public final int A0() {
        return 0;
    }

    @Override // sd2
    public final /* synthetic */ boolean A1(db7 db7Var) {
        byte b2 = this.a;
        return ds1.a(db7Var);
    }

    @Override // sd2
    public final void B(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final kwb B2() {
        byte b2 = this.a;
        return null;
    }

    @Override // sd2
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void D0() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void D1(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void E(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void E1(ab7 ab7Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void G0(yd2 yd2Var, long j) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object l = mo2Var.l(new p99(vic.class, Executor.class));
                l.getClass();
                return new o84((Executor) l);
            case 4:
                return new gp7(mo2Var.H(fp7.class));
            default:
                return new fp7(mo2Var.e(f3e.class));
        }
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final int I0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // sd2
    public final void I1(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(yd2Var.getContext(), str);
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        return 0;
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final int M() {
        return 0;
    }

    @Override // sd2
    public final boolean M1() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean N0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean P() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void Q0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void Q1() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean R() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void R0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean S1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final int W() {
        byte b2 = this.a;
        return 0;
    }

    @Override // sd2
    public final void W1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void X(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void X1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final int Y(yd2 yd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // sd2
    public final an8 Y1() {
        byte b2 = this.a;
        return null;
    }

    @Override // sd2
    public final void Z(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final qw1 a0() {
        byte b2 = this.a;
        return null;
    }

    @Override // sd2
    public final void a1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void a2(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // idc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // sd2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void b0(db7 db7Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void b1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean b2(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // pu3
    public final ju3 c(mu3 mu3Var, is4 is4Var) {
        if (is4Var.x == null) {
            return null;
        }
        return new t74(new iu3(6001, new qkc()));
    }

    @Override // sd2
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // sd2
    public final void c2(yd2 yd2Var, kc8 kc8Var) {
        byte b2 = this.a;
    }

    @Override // vha
    public final Object d() {
        return new gq7(true);
    }

    @Override // sd2
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void d2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // pu3
    public final ou3 e(mu3 mu3Var, is4 is4Var) {
        return ou3.t;
    }

    @Override // sd2
    public final void e0(int i) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // y61
    public final byte[] f(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // sd2
    public final boolean f0() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void f1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean f2(db7 db7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // wob
    public final boolean g(is4 is4Var) {
        String str = is4Var.t;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // vha
    public final void h(Object obj, xic xicVar) {
        cz4 a;
        Map a2 = ((gq7) obj).a();
        zs8 n2 = bt8.n();
        for (Map.Entry entry : a2.entrySet()) {
            ws8 ws8Var = (ws8) entry.getKey();
            Object value = entry.getValue();
            String str = ws8Var.a;
            if (value instanceof Boolean) {
                et8 v = gt8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((gt8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                et8 v2 = gt8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((gt8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                et8 v3 = gt8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((gt8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                et8 v4 = gt8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((gt8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                et8 v5 = gt8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((gt8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                et8 v6 = gt8.v();
                v6.c();
                ((gt8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                et8 v7 = gt8.v();
                ct8 o = dt8.o();
                o.c();
                ((dt8) o.b).l((Set) value);
                v7.c();
                ((gt8) v7.b).D((dt8) o.a());
                a = v7.a();
            } else {
                if (!(value instanceof byte[])) {
                    vrb.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                et8 v8 = gt8.v();
                byte[] bArr = (byte[]) value;
                z61 j = z61.j(0, bArr.length, bArr);
                v8.c();
                ((gt8) v8.b).x(j);
                a = v8.a();
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((bt8) n2.b).m().put(str, (gt8) a);
        }
        bt8 bt8Var = (bt8) n2.a();
        int a3 = bt8Var.a(null);
        Logger logger = jn2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        jn2 jn2Var = new jn2(xicVar, a3);
        bt8Var.b(jn2Var);
        if (jn2Var.d > 0) {
            jn2Var.j();
        }
    }

    @Override // jm0
    public final int h1() {
        return 0;
    }

    @Override // sd2
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0547  */
    @Override // ped
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bl0 i(String str, kg0 kg0Var, EnumMap enumMap) {
        int i;
        j64 j64Var;
        zv3 zv3Var;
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
        if (kg0Var != kg0.c) {
            ji6.i(kg0Var, "Can only encode PDF_417, but got ");
            return null;
        }
        j64 j64Var2 = j64.d;
        boolean parseBoolean = enumMap.containsKey(j64Var2) ? Boolean.parseBoolean(enumMap.get(j64Var2).toString()) : false;
        j64 j64Var3 = j64.e;
        if (enumMap.containsKey(j64Var3)) {
            String obj = enumMap.get(j64Var3).toString();
            if (obj == null) {
                bbd.f("Name is null");
            } else if (!obj.equals("AUTO")) {
                if (obj.equals("TEXT")) {
                    i = 2;
                } else if (obj.equals("BYTE")) {
                    i = 3;
                } else if (obj.equals("NUMERIC")) {
                    i = 4;
                } else {
                    ji6.j("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                }
                j64Var = j64.f;
                if (enumMap.containsKey(j64Var)) {
                    enumMap.get(j64Var).getClass();
                    rfc.e();
                    return null;
                }
                j64 j64Var4 = j64.c;
                int parseInt = enumMap.containsKey(j64Var4) ? Integer.parseInt(enumMap.get(j64Var4).toString()) : 30;
                j64 j64Var5 = j64.a;
                int parseInt2 = enumMap.containsKey(j64Var5) ? Integer.parseInt(enumMap.get(j64Var5).toString()) : 2;
                j64 j64Var6 = j64.b;
                Charset forName = enumMap.containsKey(j64Var6) ? Charset.forName(enumMap.get(j64Var6).toString()) : null;
                j64 j64Var7 = j64.h;
                boolean z5 = enumMap.containsKey(j64Var7) && Boolean.parseBoolean(enumMap.get(j64Var7).toString());
                if (parseInt2 < 0 || parseInt2 > 8) {
                    ji6.j("Error correction level must be between 0 and 8!");
                    return null;
                }
                int i8 = 1 << (parseInt2 + 1);
                byte[] bArr = e38.a;
                if (str.isEmpty()) {
                    throw new e50("Empty message not allowed");
                }
                if (2 == i) {
                    e38.a(uv7.K1, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                }
                if (forName == null && !z5) {
                    e38.a(uv7.d4, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                }
                StringBuilder sb = new StringBuilder(str.length());
                if (z5) {
                    zv3Var = new he1(str, forName);
                } else {
                    d36 d36Var = new d36();
                    d36Var.b = str;
                    Charset charset = e38.e;
                    if (forName == null) {
                        forName = charset;
                        zv3Var = d36Var;
                    } else {
                        zv3Var = d36Var;
                        if (!charset.equals(forName)) {
                            vl1 a = vl1.a(forName);
                            zv3Var = d36Var;
                            if (a != null) {
                                e38.f(a.a[0], sb);
                                zv3Var = d36Var;
                            }
                        }
                    }
                }
                int length = zv3Var.length();
                int F = ft8.F(i);
                if (F == 1) {
                    z = parseBoolean;
                    e38.e(0, length, 0, zv3Var, sb);
                } else if (F == 2) {
                    z = parseBoolean;
                    if (z5) {
                        e38.c(0, zv3Var.length(), 0, zv3Var, sb);
                    } else {
                        byte[] bytes = zv3Var.toString().getBytes(forName);
                        e38.b(bytes.length, 1, sb, bytes);
                    }
                } else if (F != 3) {
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    loop0: while (i9 < length) {
                        while (i9 < length) {
                            if (zv3Var.b(i9)) {
                                e38.f(zv3Var.a(i9), sb);
                                i9++;
                            } else {
                                int length2 = zv3Var.length();
                                char c4 = '0';
                                if (i9 < length2) {
                                    int i12 = i9;
                                    int i13 = 0;
                                    while (i12 < length2 && !zv3Var.b(i12)) {
                                        char charAt3 = zv3Var.charAt(i12);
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
                                    e38.d(zv3Var, i9, i4, sb);
                                    i9 += i4;
                                    z3 = parseBoolean;
                                    z4 = z5;
                                    i10 = 2;
                                    i11 = 0;
                                } else {
                                    int length3 = zv3Var.length();
                                    int i15 = i9;
                                    while (true) {
                                        z3 = parseBoolean;
                                        if (i15 >= length3) {
                                            z4 = z5;
                                            break;
                                        }
                                        int i16 = 0;
                                        while (i16 < i14 && i15 < length3 && !zv3Var.b(i15)) {
                                            char charAt4 = zv3Var.charAt(i15);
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
                                            if (zv3Var.b(i15) || ((charAt2 = zv3Var.charAt(i15)) != '\t' && charAt2 != '\n' && charAt2 != '\r' && (charAt2 < ' ' || charAt2 > '~'))) {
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
                                        int e2 = e38.e(i9, i5, i6, zv3Var, sb);
                                        i9 += i5;
                                        i11 = e2;
                                    } else {
                                        Charset charset2 = z4 ? null : forName;
                                        CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                        int length4 = zv3Var.length();
                                        int i17 = i9;
                                        while (i17 < length4) {
                                            int i18 = i17;
                                            int i19 = 0;
                                            while (i19 < 13 && !zv3Var.b(i18) && (charAt = zv3Var.charAt(i18)) >= '0' && charAt <= '9' && (i18 = i17 + (i19 = i19 + 1)) < length4) {
                                            }
                                            if (i19 >= 13) {
                                                break;
                                            }
                                            if (newEncoder != null && !newEncoder.canEncode(zv3Var.charAt(i17))) {
                                                char charAt5 = zv3Var.charAt(i17);
                                                throw new e50("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                            }
                                            i17++;
                                        }
                                        int i20 = i17 - i9;
                                        if (i20 == 0) {
                                            i20 = 1;
                                        }
                                        byte[] bytes2 = z4 ? null : zv3Var.subSequence(i9, i9 + i20).toString().getBytes(forName);
                                        if (bytes2 != null ? bytes2.length == 1 : i20 == 1) {
                                            if (i10 == 0) {
                                                if (z4) {
                                                    e38.c(i9, 1, 0, zv3Var, sb);
                                                } else {
                                                    e38.b(1, 0, sb, bytes2);
                                                }
                                                i9 += i20;
                                            }
                                        }
                                        if (z4) {
                                            e38.c(i9, i9 + i20, i10, zv3Var, sb);
                                        } else {
                                            e38.b(bytes2.length, i10, sb, bytes2);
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
                    e38.d(zv3Var, 0, length, sb);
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
                            throw new e50("Unable to fit message in columns");
                        }
                        int i29 = iArr2[c2];
                        int i30 = iArr2[c3];
                        int i31 = (i29 * i30) - i8 > length5 + 1 ? (r5 - length5) - 1 : 0;
                        if (length5 + i8 + 1 > 929) {
                            throw new e50("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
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
                            ji6.j("Error correction level must be between 0 and 8!");
                            return null;
                        }
                        char[] cArr = new char[i8];
                        int length6 = sb4.length();
                        for (int i34 = 0; i34 < length6; i34++) {
                            int i35 = i8 - 1;
                            int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                            while (true) {
                                iArr = vrd.a;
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
                        lg0 lg0Var = new lg0();
                        lg0Var.d = new mg0[i30];
                        for (int i37 = 0; i37 < i30; i37++) {
                            ((mg0[]) lg0Var.d)[i37] = new mg0(((i29 + 4) * 17) + 1);
                        }
                        lg0Var.c = i29 * 17;
                        lg0Var.b = i30;
                        lg0Var.a = -1;
                        String concat = sb4.concat(sb6);
                        int i38 = 0;
                        for (int i39 = 0; i39 < i30; i39++) {
                            int i40 = i39 % 3;
                            lg0Var.a++;
                            urd.a(130728, 17, lg0Var.b());
                            if (i40 == 0) {
                                int i41 = (i39 / 3) * 30;
                                i2 = ft8.g(i30, 1, 3, i41);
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
                            int[][] iArr3 = urd.a;
                            urd.a(iArr3[i40][i2], 17, lg0Var.b());
                            for (int i47 = 0; i47 < i29; i47++) {
                                urd.a(iArr3[i40][concat.charAt(i38)], 17, lg0Var.b());
                                i38++;
                            }
                            if (z) {
                                urd.a(260649, 1, lg0Var.b());
                            } else {
                                urd.a(iArr3[i40][i3], 17, lg0Var.b());
                                urd.a(260649, 18, lg0Var.b());
                            }
                        }
                        byte[][] d2 = lg0Var.d(1, 4);
                        if (d2[0].length < d2.length) {
                            d2 = R3(d2);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int min = Math.min(0 / d2[0].length, 0 / d2.length);
                        if (min <= 1) {
                            return z(d2, parseInt);
                        }
                        byte[][] d3 = lg0Var.d(min, min << 2);
                        if (z2) {
                            d3 = R3(d3);
                        }
                        return z(d3, parseInt);
                    }
                }
                c2 = 0;
                c3 = 1;
                if (iArr2 != null) {
                }
            }
            i = 0;
            j64Var = j64.f;
            if (enumMap.containsKey(j64Var)) {
            }
        }
        i = 1;
        j64Var = j64.f;
        if (enumMap.containsKey(j64Var)) {
        }
    }

    @Override // sd2
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // rpc
    public final boolean j() {
        x50 x50Var = gyb.X4;
        if (x50Var == null) {
            x50Var = new x50();
            gyb.X4 = x50Var;
        }
        return x50Var.i != null;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // g0b
    public final StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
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

    @Override // sd2
    public final boolean k0() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void k1() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // vha
    public final Object l(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            bt8 o = bt8.o(fileInputStream);
            gq7 gq7Var = new gq7(false);
            xs8[] xs8VarArr = (xs8[]) Arrays.copyOf(new xs8[0], 0);
            gq7Var.b();
            if (xs8VarArr.length > 0) {
                xs8 xs8Var = xs8VarArr[0];
                throw null;
            }
            Map l = o.l();
            l.getClass();
            for (Map.Entry entry : l.entrySet()) {
                String str = (String) entry.getKey();
                gt8 gt8Var = (gt8) entry.getValue();
                str.getClass();
                gt8Var.getClass();
                int u = gt8Var.u();
                switch (u == 0 ? -1 : ys8.a[ft8.F(u)]) {
                    case -1:
                        throw new q03("Value case is null.", null);
                    case 0:
                    default:
                        throw new ks2();
                    case 1:
                        gq7Var.d(new ws8(str), Boolean.valueOf(gt8Var.l()));
                        break;
                    case 2:
                        gq7Var.d(new ws8(str), Float.valueOf(gt8Var.p()));
                        break;
                    case 3:
                        gq7Var.d(new ws8(str), Double.valueOf(gt8Var.o()));
                        break;
                    case 4:
                        gq7Var.d(new ws8(str), Integer.valueOf(gt8Var.q()));
                        break;
                    case 5:
                        gq7Var.d(new ws8(str), Long.valueOf(gt8Var.r()));
                        break;
                    case 6:
                        ws8 ws8Var = new ws8(str);
                        String s2 = gt8Var.s();
                        s2.getClass();
                        gq7Var.d(ws8Var, s2);
                        break;
                    case 7:
                        ws8 ws8Var2 = new ws8(str);
                        ay5 n2 = gt8Var.t().n();
                        n2.getClass();
                        gq7Var.d(ws8Var2, eo2.m(n2));
                        break;
                    case 8:
                        ws8 ws8Var3 = new ws8(str);
                        z61 m = gt8Var.m();
                        int size = m.size();
                        if (size == 0) {
                            bArr = by5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m.k(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        gq7Var.d(ws8Var3, bArr);
                        break;
                    case 9:
                        throw new q03("Value not set.", null);
                }
            }
            return new gq7(new LinkedHashMap(gq7Var.a()), true);
        } catch (oy5 e2) {
            throw new q03("Unable to parse preferences proto.", e2);
        }
    }

    @Override // sd2
    public final void l0(db7 db7Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean m() {
        byte b2 = this.a;
        return true;
    }

    @Override // sd2
    public final void n0(String str) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void n1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // pu3
    public final int o(is4 is4Var) {
        return is4Var.x != null ? 1 : 0;
    }

    @Override // sd2
    public final void o0(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // wob
    public final yob p(is4 is4Var) {
        char c2;
        String str = is4Var.t;
        List list = is4Var.w;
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
                    it2 it2Var = new it2();
                    v68 v68Var = new v68((byte[]) list.get(0));
                    int H = v68Var.H();
                    int H2 = v68Var.H();
                    Paint paint = new Paint();
                    it2Var.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    it2Var.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    it2Var.c = new Canvas();
                    it2Var.d = new iv3(719, 575, 0, 719, 0, 575);
                    it2Var.e = new hv3(0, new int[]{0, -1, -16777216, -8421505}, it2.g(), it2.h());
                    it2Var.f = new nv3(H, H2);
                    return it2Var;
                case 1:
                    return new s9d((byte) 12);
                case 2:
                    return new xl4((byte) 21);
                case 3:
                    return new ugc((byte) 5);
                case 4:
                    return new yhc(list);
                case 5:
                    return new sza(list);
                case 6:
                    return new vxc(list);
                case 7:
                    return new lob();
                case '\b':
                    return new bhc();
            }
        }
        ji6.j(o40.j("Unsupported MIME type: ", str));
        return null;
    }

    @Override // sd2
    public final void p1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void q2(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void r(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // z68
    public final Object s(Uri uri, ga3 ga3Var) {
        return Long.valueOf(smc.W(new BufferedReader(new InputStreamReader(ga3Var)).readLine()));
    }

    @Override // sd2
    public final void s1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void s2() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void t0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void t2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void u() {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean u0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // rpc
    public final void v(boolean z, float[] fArr) {
        x50 x50Var = gyb.X4;
        if (x50Var == null) {
            x50Var = new x50();
            gyb.X4 = x50Var;
        }
        x50Var.d(z, fArr);
    }

    @Override // lf8
    public final /* bridge */ /* synthetic */ Object w(gn9 gn9Var) {
        return null;
    }

    @Override // sd2
    public final void w1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean w2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final String x(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // sd2
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // wob
    public final int y(is4 is4Var) {
        String str = is4Var.t;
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
        ji6.j(o40.j("Unsupported MIME type: ", str));
        return 0;
    }

    @Override // sd2
    public final void y0(yd2 yd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final void y1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, db7 db7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    @Override // sd2
    public final void z2() {
        byte b2 = this.a;
    }

    private final void L() {
    }

    private final void L3() {
    }

    private final void M3() {
    }

    private final void P3() {
    }

    private final void Q3() {
    }

    private final void S() {
    }

    private final void V3() {
    }

    private final void W3() {
    }

    private final void Z2() {
    }

    private final void a3() {
    }

    private final void p0() {
    }

    private final void q0() {
    }

    private final void r2() {
    }

    private final void v2() {
    }

    @Override // pu3
    public final void a() {
    }

    @Override // pu3
    public final void release() {
    }

    private final void A3(yd2 yd2Var) {
    }

    private final void C1(yd2 yd2Var) {
    }

    private final void E0(yd2 yd2Var) {
    }

    private final void J2(yd2 yd2Var) {
    }

    private final void K2(yd2 yd2Var) {
    }

    private final void L0(yd2 yd2Var) {
    }

    private final void N3(int i) {
    }

    private final void O3(int i) {
    }

    private final void P2(yd2 yd2Var) {
    }

    private final void Q2(yd2 yd2Var) {
    }

    private final void R2(yd2 yd2Var) {
    }

    private final void S2(yd2 yd2Var) {
    }

    private final void S3(db7 db7Var) {
    }

    private final void T0(yd2 yd2Var) {
    }

    private final void T2(yd2 yd2Var) {
    }

    private final void T3(db7 db7Var) {
    }

    private final void U(yd2 yd2Var) {
    }

    private final void U0(yd2 yd2Var) {
    }

    private final void U2(yd2 yd2Var) {
    }

    private final void V(yd2 yd2Var) {
    }

    private final void V0(ab7 ab7Var) {
    }

    private final void X2(yd2 yd2Var) {
    }

    private final void Y0(ab7 ab7Var) {
    }

    private final void Y2(yd2 yd2Var) {
    }

    private final void Z1(yd2 yd2Var) {
    }

    private final void d1(yd2 yd2Var) {
    }

    private final void e2(yd2 yd2Var) {
    }

    private final void g2(yd2 yd2Var) {
    }

    private final void h0(yd2 yd2Var) {
    }

    private final void h3(String str) {
    }

    private final void i1(yd2 yd2Var) {
    }

    private final void i3(String str) {
    }

    private final void l2(yd2 yd2Var) {
    }

    private final void m0(yd2 yd2Var) {
    }

    private final void n3(yd2 yd2Var) {
    }

    private final void o3(yd2 yd2Var) {
    }

    private final void q1(yd2 yd2Var) {
    }

    private final void r1(yd2 yd2Var) {
    }

    private final void r3(yd2 yd2Var) {
    }

    private final void s0(yd2 yd2Var) {
    }

    private final void s3(yd2 yd2Var) {
    }

    private final void t3(db7 db7Var) {
    }

    private final void u3(db7 db7Var) {
    }

    private final void v0(yd2 yd2Var) {
    }

    private final void v3(yd2 yd2Var) {
    }

    private final void w3(yd2 yd2Var) {
    }

    private final void x1(yd2 yd2Var) {
    }

    private final void z3(yd2 yd2Var) {
    }

    private final void B0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void B3(yd2 yd2Var, boolean z) {
    }

    private final void D3(yd2 yd2Var, boolean z) {
    }

    private final void F(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void F3(yd2 yd2Var, boolean z) {
    }

    private final void H3(yd2 yd2Var, boolean z) {
    }

    private final void I(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L2(String str, String str2) {
    }

    private final void M2(String str, String str2) {
    }

    private final void P1(yd2 yd2Var, int i) {
    }

    private final void R1(yd2 yd2Var, int i) {
    }

    private final void T1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void U1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void j3(yd2 yd2Var, long j) {
    }

    private final void k3(yd2 yd2Var, long j) {
    }

    private final void l1(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void m1(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void o2(yd2 yd2Var, int i) {
    }

    private final void p2(yd2 yd2Var, int i) {
    }

    private final void u1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void v1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void w0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void x3(yd2 yd2Var, kc8 kc8Var) {
    }

    private final void y3(yd2 yd2Var, kc8 kc8Var) {
    }

    @Override // pu3
    public final void n(Looper looper, fp8 fp8Var) {
    }

    private final void A(yd2 yd2Var, float f2, float f3) {
    }

    private final void A2(yd2 yd2Var, float f2, float f3) {
    }

    private final void C(yd2 yd2Var, float f2, float f3) {
    }

    private final void C3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void E3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void F1(yd2 yd2Var, int i, int i2) {
    }

    private final void G3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void I3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void N2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void O1(yd2 yd2Var, int i, int i2) {
    }

    private final void O2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void P0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void S0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void V2(yd2 yd2Var, float f2, float f3) {
    }

    private final void W2(yd2 yd2Var, float f2, float f3) {
    }

    private final void b3(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void c3(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void p3(yd2 yd2Var, float f2, float f3) {
    }

    private final void q3(yd2 yd2Var, float f2, float f3) {
    }

    private final void x2(yd2 yd2Var, float f2, float f3) {
    }

    private final void C2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void D2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void e3(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void f3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void g3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void m2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void n2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void F2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void G2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void H2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void I2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void l3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void m3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void M0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void O0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void J3(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void K3(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
