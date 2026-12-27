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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xs5 extends yz6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final ec3 J;
    public final kc3 K;
    public final k61 L;
    public final boolean M;
    public final boolean N;
    public final ywd O;
    public final vg3 P;
    public final List Q;
    public final xx3 R;
    public final yx5 S;
    public final te8 T;
    public final boolean U;
    public final boolean V;
    public k61 W;
    public xt5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public tq9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public xs5(vg3 vg3Var, ec3 ec3Var, kc3 kc3Var, cx4 cx4Var, boolean z, ec3 ec3Var2, kc3 kc3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, ywd ywdVar, xx3 xx3Var, k61 k61Var, yx5 yx5Var, te8 te8Var, boolean z6, boolean z7, ex8 ex8Var, String str) {
        super(ec3Var, kc3Var, cx4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = kc3Var2;
        this.J = ec3Var2;
        this.Z = kc3Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = ywdVar;
        this.N = z4;
        this.P = vg3Var;
        this.Q = list;
        this.R = xx3Var;
        this.L = k61Var;
        this.S = yx5Var;
        this.T = te8Var;
        this.f0 = z6;
        this.H = z7;
        vv4 vv4Var = t06.b;
        this.c0 = tq9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] e(String str) {
        if (xzf.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // pn6
    public final void a() {
        k61 k61Var;
        this.X.getClass();
        if (this.W == null && (k61Var = this.L) != null) {
            mf4 a = ((mf4) k61Var.b).a();
            if ((a instanceof tae) || (a instanceof h05)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        kc3 kc3Var = this.K;
        ec3 ec3Var = this.J;
        if (this.Z) {
            ec3Var.getClass();
            kc3Var.getClass();
            d(ec3Var, kc3Var, this.V);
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

    public final void d(ec3 ec3Var, kc3 kc3Var, boolean z) {
        kc3 b;
        boolean z2;
        int i = this.Y;
        if (z) {
            z2 = i != 0;
            b = kc3Var;
        } else {
            b = kc3Var.b(i);
            z2 = false;
        }
        try {
            pg3 h = h(ec3Var, b);
            if (z2) {
                h.j(this.Y, false);
            }
            while (!this.a0 && ((mf4) this.W.b).b(h, k61.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = kc3Var.f;
                            if (j != -1 && h.d >= kc3Var.e + j) {
                                throw we8.a(null, e);
                            }
                            throw e;
                        }
                        ((mf4) this.W.b).d(0L, 0L);
                    }
                } finally {
                    this.Y = (int) (h.d - kc3Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            lpg.a(ec3Var);
            throw th;
        }
        lpg.a(ec3Var);
    }

    public final int f(int i) {
        i4h.q(!this.f0);
        tq9 tq9Var = this.c0;
        if (i >= tq9Var.d) {
            return 0;
        }
        return ((Integer) tq9Var.get(i)).intValue();
    }

    public final boolean g() {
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
    
        if (((z39) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [mf4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, mf4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pg3 h(ec3 ec3Var, kc3 kc3Var) {
        int i;
        pg3 pg3Var;
        long j;
        long j2;
        long j3;
        long j4;
        k61 k61Var;
        k61 k61Var2;
        int i2;
        int i3;
        cx4 cx4Var;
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
        mf4 fv7Var;
        kt7 kt7Var;
        long j5 = this.h;
        ywd ywdVar = this.O;
        long open = ec3Var.open(kc3Var);
        try {
            ywdVar.h(j5, this.M);
            pg3 pg3Var2 = new pg3(ec3Var, kc3Var.e, open);
            int i9 = 0;
            if (this.W == null) {
                te8 te8Var = this.T;
                pg3Var2.f = 0;
                try {
                    te8Var.K(10);
                    pg3Var2.e(te8Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    pg3Var = null;
                    j = -9223372036854775807L;
                }
                if (te8Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    pg3Var = null;
                    j = -9223372036854775807L;
                } else {
                    te8Var.O(3);
                    int z2 = te8Var.z();
                    int i10 = z2 + 10;
                    pg3Var = null;
                    byte[] bArr = te8Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        te8Var.K(i10);
                        System.arraycopy(bArr, 0, te8Var.a, 0, 10);
                    }
                    pg3Var2.e(te8Var.a, 10, z2, false);
                    mt7 c = this.S.c(z2, te8Var.a);
                    if (c != null) {
                        kt7[] kt7VarArr = c.a;
                        int length = kt7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                kt7Var = null;
                                break;
                            }
                            kt7 kt7Var2 = kt7VarArr[i11];
                            if (z39.class.isAssignableFrom(kt7Var2.getClass())) {
                                kt7Var = (kt7) z39.class.cast(kt7Var2);
                            }
                            kt7Var = null;
                            if (kt7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        z39 z39Var = (z39) kt7Var;
                        if (z39Var != null) {
                            System.arraycopy(z39Var.c, 0, te8Var.a, 0, 8);
                            te8Var.N(0);
                            te8Var.M(8);
                            j2 = te8Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                pg3Var2.f = 0;
                k61 k61Var3 = this.L;
                if (k61Var3 != null) {
                    ywd ywdVar2 = (ywd) k61Var3.d;
                    mf4 mf4Var = (mf4) k61Var3.b;
                    mf4 a = mf4Var.a();
                    i4h.q(!((a instanceof tae) || (a instanceof h05)));
                    i4h.s(mf4Var.a() == mf4Var, "Can't recreate wrapped extractors. Outer type: %s", mf4Var.getClass());
                    if (mf4Var instanceof a7f) {
                        fv7Var = new a7f(((cx4) k61Var3.c).d, ywdVar2, (ceh) k61Var3.e, k61Var3.a);
                    } else if (mf4Var instanceof ob) {
                        fv7Var = new ob(0);
                    } else if (mf4Var instanceof f4) {
                        fv7Var = new f4();
                    } else if (mf4Var instanceof h4) {
                        fv7Var = new h4();
                    } else {
                        if (!(mf4Var instanceof fv7)) {
                            dld.b("Unexpected extractor type for recreation: ".concat(mf4Var.getClass().getSimpleName()));
                            return pg3Var;
                        }
                        fv7Var = new fv7(0);
                    }
                    k61Var2 = new k61(fv7Var, (cx4) k61Var3.c, ywdVar2, (ceh) k61Var3.e, k61Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = kc3Var.a;
                    Map responseHeaders = ec3Var.getResponseHeaders();
                    vg3 vg3Var = this.P;
                    vg3Var.getClass();
                    cx4 cx4Var2 = this.d;
                    int a2 = cug.a(cx4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = cug.a((list == null || list.isEmpty()) ? pg3Var : (String) list.get(0));
                    int b = cug.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    vg3.d(a2, arrayList2);
                    vg3.d(a3, arrayList2);
                    vg3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        vg3.d(vg3.d[i12], arrayList2);
                        i12++;
                    }
                    pg3Var2.f = 0;
                    int i14 = 0;
                    pg3 pg3Var3 = pg3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            pg3Var3.getClass();
                            k61Var = new k61(pg3Var3, cx4Var2, ywdVar, (ceh) vg3Var.c, vg3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            cx4Var = cx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            cx4Var = cx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            cx4Var = cx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ob(0);
                        } else if (intValue != 7) {
                            List list2 = this.Q;
                            syb sybVar = syb.E;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    syb sybVar2 = (ceh) vg3Var.c;
                                    boolean z3 = vg3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        bx4 bx4Var = new bx4();
                                        bx4Var.s = vt7.n("application/cea-608");
                                        list2 = Collections.singletonList(new cx4(bx4Var));
                                        i8 = 16;
                                    }
                                    String str = cx4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z3;
                                    } else {
                                        boolean z4 = z3;
                                        if (vt7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z4;
                                        if (vt7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z4;
                                        }
                                    }
                                    if (r30 != 0) {
                                        sybVar = sybVar2;
                                    }
                                    arrayList = arrayList2;
                                    cx4Var = cx4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    ywd ywdVar3 = ywdVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    ywdVar = ywdVar3;
                                    r5 = new tae(2, r30 ^ 1, sybVar, ywdVar3, new re(i8, list2, (byte) 5));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    cx4Var = cx4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = pg3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    cx4Var = cx4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new a7f(cx4Var2.d, ywdVar, (ceh) vg3Var.c, vg3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(pg3Var2);
                                int i16 = 0;
                                pg3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    k61Var = new k61(r5, cx4Var, ywdVar, (ceh) vg3Var.c, vg3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                cx4Var2 = cx4Var;
                                if (pg3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    pg3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                cx4Var = cx4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                syb sybVar3 = (ceh) vg3Var.c;
                                boolean z5 = vg3Var.a;
                                byte b2 = vg3Var.b;
                                if (z5) {
                                    sybVar = sybVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | h05.g(b2);
                                if (list3 == null) {
                                    vv4 vv4Var = t06.b;
                                    list3 = tq9.e;
                                }
                                i3 = intValue;
                                f4Var = new h05(sybVar, g, ywdVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            cx4Var = cx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new fv7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(pg3Var2);
                        int i162 = 0;
                        pg3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    k61Var2 = k61Var;
                }
                k61 k61Var4 = k61Var2;
                this.W = k61Var4;
                mf4 a4 = ((mf4) k61Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof fv7)) {
                    xt5 xt5Var = this.X;
                    long b3 = j2 != j ? ywdVar.b(j2) : j3;
                    if (xt5Var.q0 != b3) {
                        xt5Var.q0 = b3;
                        wt5[] wt5VarArr = xt5Var.P;
                        int length2 = wt5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            wt5 wt5Var = wt5VarArr[i18];
                            if (wt5Var.I != b3) {
                                wt5Var.I = b3;
                                wt5Var.C = true;
                            }
                        }
                    }
                } else {
                    xt5 xt5Var2 = this.X;
                    if (xt5Var2.q0 != j4) {
                        xt5Var2.q0 = j4;
                        wt5[] wt5VarArr2 = xt5Var2.P;
                        int length3 = wt5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            wt5 wt5Var2 = wt5VarArr2[i19];
                            if (wt5Var2.I != j4) {
                                wt5Var2.I = j4;
                                wt5Var2.C = true;
                            }
                        }
                    }
                }
                this.X.R.clear();
                ((mf4) this.W.b).f(this.X);
            } else {
                i = 0;
            }
            xt5 xt5Var3 = this.X;
            xx3 xx3Var = xt5Var3.r0;
            xx3 xx3Var2 = this.R;
            if (!Objects.equals(xx3Var, xx3Var2)) {
                xt5Var3.r0 = xx3Var2;
                int i20 = i;
                while (true) {
                    wt5[] wt5VarArr3 = xt5Var3.P;
                    if (i20 >= wt5VarArr3.length) {
                        break;
                    }
                    if (xt5Var3.i0[i20]) {
                        wt5 wt5Var3 = wt5VarArr3[i20];
                        wt5Var3.L = xx3Var2;
                        wt5Var3.C = true;
                    }
                    i20++;
                }
            }
            return pg3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }

    @Override // pn6
    public final void p() {
        this.a0 = true;
    }
}
