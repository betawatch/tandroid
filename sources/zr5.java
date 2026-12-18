// default package

import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zr5 extends vy6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final ib3 J;
    public final ob3 K;
    public final q51 L;
    public final boolean M;
    public final boolean N;
    public final pbc O;
    public final zf3 P;
    public final List Q;
    public final vw3 R;
    public final ax5 S;
    public final jd8 T;
    public final boolean U;
    public final boolean V;
    public q51 W;
    public zs5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public hp9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public zr5(zf3 zf3Var, ib3 ib3Var, ob3 ob3Var, ew4 ew4Var, boolean z, ib3 ib3Var2, ob3 ob3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, pbc pbcVar, vw3 vw3Var, q51 q51Var, ax5 ax5Var, jd8 jd8Var, boolean z6, boolean z7, wv8 wv8Var, String str) {
        super(ib3Var, ob3Var, ew4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = ob3Var2;
        this.J = ib3Var2;
        this.Z = ob3Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = pbcVar;
        this.N = z4;
        this.P = zf3Var;
        this.Q = list;
        this.R = vw3Var;
        this.L = q51Var;
        this.S = ax5Var;
        this.T = jd8Var;
        this.f0 = z6;
        this.H = z7;
        xu4 xu4Var = uz5.b;
        this.c0 = hp9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] e(String str) {
        if (vde.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // nm6
    public final void a() {
        q51 q51Var;
        this.X.getClass();
        if (this.W == null && (q51Var = this.L) != null) {
            pe4 a = ((pe4) q51Var.b).a();
            if ((a instanceof kpc) || (a instanceof iz4)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        ob3 ob3Var = this.K;
        ib3 ib3Var = this.J;
        if (this.Z) {
            ib3Var.getClass();
            ob3Var.getClass();
            d(ib3Var, ob3Var, this.V);
            this.Y = 0;
            this.Z = false;
        }
        if (this.a0) {
            return;
        }
        if (!this.N) {
            d(this.r, this.b, this.U);
        }
        this.b0 = !this.a0;
    }

    public final void d(ib3 ib3Var, ob3 ob3Var, boolean z) {
        ob3 b;
        boolean z2;
        int i = this.Y;
        if (z) {
            z2 = i != 0;
            b = ob3Var;
        } else {
            b = ob3Var.b(i);
            z2 = false;
        }
        try {
            tf3 i2 = i(ib3Var, b);
            if (z2) {
                i2.h(this.Y, false);
            }
            while (!this.a0 && ((pe4) this.W.b).b(i2, q51.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = ob3Var.f;
                            if (j != -1 && i2.d >= ob3Var.e + j) {
                                throw md8.a(null, e);
                            }
                            throw e;
                        }
                        ((pe4) this.W.b).d(0L, 0L);
                    }
                } finally {
                    this.Y = (int) (i2.d - ob3Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            o3f.a(ib3Var);
            throw th;
        }
        o3f.a(ib3Var);
    }

    public final int f(int i) {
        nif.q(!this.f0);
        hp9 hp9Var = this.c0;
        if (i >= hp9Var.d) {
            return 0;
        }
        return ((Integer) hp9Var.get(i)).intValue();
    }

    @Override // nm6
    public final void g() {
        this.a0 = true;
    }

    public final boolean h() {
        return this.e0 != -9223372036854775807L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:105|(2:107|(2:109|(2:111|(2:113|(7:115|(2:117|(1:119)(1:146))(7:147|(1:149)(1:163)|150|151|(4:153|(1:155)|156|(1:158))(1:162)|(1:160)|161)|120|121|122|123|(2:138|139)(3:125|(2:135|136)|134))(5:164|(1:166)(1:172)|167|(1:169)|170))(1:173))(1:174))(1:175))(1:176)|171|120|121|122|123|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0334, code lost:
    
        r6 = 0;
        r8.f = 0;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x032f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0330, code lost:
    
        r8.f = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0333, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x009a, code lost:
    
        if (((r29) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x033a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v4, types: [pe4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, pe4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tf3 i(ib3 ib3Var, ob3 ob3Var) {
        int i;
        tf3 tf3Var;
        long j;
        long j2;
        long j3;
        long j4;
        q51 q51Var;
        q51 q51Var2;
        int i2;
        int i3;
        ew4 ew4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        Object f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        pe4 xt7Var;
        cs7 cs7Var;
        long j5 = this.h;
        pbc pbcVar = this.O;
        long open = ib3Var.open(ob3Var);
        try {
            pbcVar.h(j5, this.M);
            tf3 tf3Var2 = new tf3(ib3Var, ob3Var.e, open);
            int i9 = 0;
            if (this.W == null) {
                jd8 jd8Var = this.T;
                tf3Var2.f = 0;
                try {
                    jd8Var.K(10);
                    tf3Var2.l(jd8Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    tf3Var = null;
                    j = -9223372036854775807L;
                }
                if (jd8Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    tf3Var = null;
                    j = -9223372036854775807L;
                } else {
                    jd8Var.O(3);
                    int z2 = jd8Var.z();
                    int i10 = z2 + 10;
                    tf3Var = null;
                    byte[] bArr = jd8Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        jd8Var.K(i10);
                        System.arraycopy(bArr, 0, jd8Var.a, 0, 10);
                    }
                    tf3Var2.l(jd8Var.a, 10, z2, false);
                    es7 c = this.S.c(z2, jd8Var.a);
                    if (c != null) {
                        cs7[] cs7VarArr = c.a;
                        int length = cs7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                cs7Var = null;
                                break;
                            }
                            cs7 cs7Var2 = cs7VarArr[i11];
                            if (r29.class.isAssignableFrom(cs7Var2.getClass())) {
                                cs7Var = (cs7) r29.class.cast(cs7Var2);
                            }
                            cs7Var = null;
                            if (cs7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        r29 r29Var = (r29) cs7Var;
                        if (r29Var != null) {
                            System.arraycopy(r29Var.c, 0, jd8Var.a, 0, 8);
                            jd8Var.N(0);
                            jd8Var.M(8);
                            j2 = jd8Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                tf3Var2.f = 0;
                q51 q51Var3 = this.L;
                if (q51Var3 != null) {
                    pbc pbcVar2 = (pbc) q51Var3.d;
                    pe4 pe4Var = (pe4) q51Var3.b;
                    pe4 a = pe4Var.a();
                    nif.q(!((a instanceof kpc) || (a instanceof iz4)));
                    nif.s(pe4Var.a() == pe4Var, "Can't recreate wrapped extractors. Outer type: %s", pe4Var.getClass());
                    if (pe4Var instanceof fld) {
                        xt7Var = new fld(((ew4) q51Var3.c).d, pbcVar2, (jsf) q51Var3.e, q51Var3.a);
                    } else if (pe4Var instanceof ob) {
                        xt7Var = new ob(0);
                    } else if (pe4Var instanceof f4) {
                        xt7Var = new f4();
                    } else if (pe4Var instanceof h4) {
                        xt7Var = new h4();
                    } else {
                        if (!(pe4Var instanceof xt7)) {
                            wzb.b("Unexpected extractor type for recreation: ".concat(pe4Var.getClass().getSimpleName()));
                            return tf3Var;
                        }
                        xt7Var = new xt7(0);
                    }
                    q51Var2 = new q51(xt7Var, (ew4) q51Var3.c, pbcVar2, (jsf) q51Var3.e, q51Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = ob3Var.a;
                    Map responseHeaders = ib3Var.getResponseHeaders();
                    zf3 zf3Var = this.P;
                    zf3Var.getClass();
                    ew4 ew4Var2 = this.d;
                    int a2 = d8f.a(ew4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = d8f.a((list == null || list.isEmpty()) ? tf3Var : (String) list.get(0));
                    int b = d8f.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    zf3.d(a2, arrayList2);
                    zf3.d(a3, arrayList2);
                    zf3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        zf3.d(zf3.d[i12], arrayList2);
                        i12++;
                    }
                    tf3Var2.f = 0;
                    int i14 = 0;
                    tf3 tf3Var3 = tf3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            tf3Var3.getClass();
                            q51Var = new q51(tf3Var3, ew4Var2, pbcVar, (jsf) zf3Var.c, zf3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ew4Var = ew4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ew4Var = ew4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ew4Var = ew4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ob(0);
                        } else if (intValue != 7) {
                            List list2 = this.Q;
                            wwb wwbVar = wwb.E;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    wwb wwbVar2 = (jsf) zf3Var.c;
                                    boolean z3 = zf3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        dw4 dw4Var = new dw4();
                                        dw4Var.s = ns7.n("application/cea-608");
                                        list2 = Collections.singletonList(new ew4(dw4Var));
                                        i8 = 16;
                                    }
                                    String str = ew4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z3;
                                    } else {
                                        boolean z4 = z3;
                                        if (ns7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z4;
                                        if (ns7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z4;
                                        }
                                    }
                                    if (r30 != 0) {
                                        wwbVar = wwbVar2;
                                    }
                                    arrayList = arrayList2;
                                    ew4Var = ew4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    pbc pbcVar3 = pbcVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    pbcVar = pbcVar3;
                                    r5 = new kpc(2, r30 ^ 1, wwbVar, pbcVar3, new rd(i8, list2, (byte) 5));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    ew4Var = ew4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = tf3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    ew4Var = ew4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new fld(ew4Var2.d, pbcVar, (jsf) zf3Var.c, zf3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(tf3Var2);
                                int i16 = 0;
                                tf3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    q51Var = new q51(r5, ew4Var, pbcVar, (jsf) zf3Var.c, zf3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                ew4Var2 = ew4Var;
                                if (tf3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    tf3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                ew4Var = ew4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                wwb wwbVar3 = (jsf) zf3Var.c;
                                boolean z5 = zf3Var.a;
                                byte b2 = zf3Var.b;
                                if (z5) {
                                    wwbVar = wwbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | iz4.g(b2);
                                if (list3 == null) {
                                    xu4 xu4Var = uz5.b;
                                    list3 = hp9.e;
                                }
                                i3 = intValue;
                                f4Var = new iz4(wwbVar, g, pbcVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ew4Var = ew4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new xt7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(tf3Var2);
                        int i162 = 0;
                        tf3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    q51Var2 = q51Var;
                }
                q51 q51Var4 = q51Var2;
                this.W = q51Var4;
                pe4 a4 = ((pe4) q51Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof xt7)) {
                    zs5 zs5Var = this.X;
                    long b3 = j2 != j ? pbcVar.b(j2) : j3;
                    if (zs5Var.q0 != b3) {
                        zs5Var.q0 = b3;
                        ys5[] ys5VarArr = zs5Var.P;
                        int length2 = ys5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            ys5 ys5Var = ys5VarArr[i18];
                            if (ys5Var.I != b3) {
                                ys5Var.I = b3;
                                ys5Var.C = true;
                            }
                        }
                    }
                } else {
                    zs5 zs5Var2 = this.X;
                    if (zs5Var2.q0 != j4) {
                        zs5Var2.q0 = j4;
                        ys5[] ys5VarArr2 = zs5Var2.P;
                        int length3 = ys5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            ys5 ys5Var2 = ys5VarArr2[i19];
                            if (ys5Var2.I != j4) {
                                ys5Var2.I = j4;
                                ys5Var2.C = true;
                            }
                        }
                    }
                }
                this.X.R.clear();
                ((pe4) this.W.b).f(this.X);
            } else {
                i = 0;
            }
            zs5 zs5Var3 = this.X;
            vw3 vw3Var = zs5Var3.r0;
            vw3 vw3Var2 = this.R;
            if (!Objects.equals(vw3Var, vw3Var2)) {
                zs5Var3.r0 = vw3Var2;
                int i20 = i;
                while (true) {
                    ys5[] ys5VarArr3 = zs5Var3.P;
                    if (i20 >= ys5VarArr3.length) {
                        break;
                    }
                    if (zs5Var3.i0[i20]) {
                        ys5 ys5Var3 = ys5VarArr3[i20];
                        ys5Var3.L = vw3Var2;
                        ys5Var3.C = true;
                    }
                    i20++;
                }
            }
            return tf3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
