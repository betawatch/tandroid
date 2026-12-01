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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wj5 extends lp6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final n83 G;
    public final t83 H;
    public final c41 I;
    public final boolean J;
    public final boolean K;
    public final xxb L;
    public final oc3 M;
    public final List N;
    public final ps3 O;
    public final wo5 P;
    public final m28 Q;
    public final boolean R;
    public final boolean S;
    public c41 T;
    public wk5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public ce9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public wj5(oc3 oc3Var, n83 n83Var, t83 t83Var, kq4 kq4Var, boolean z, n83 n83Var2, t83 t83Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, xxb xxbVar, ps3 ps3Var, c41 c41Var, wo5 wo5Var, m28 m28Var, boolean z6, boolean z7, wk8 wk8Var, String str) {
        super(n83Var, t83Var, kq4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = t83Var2;
        this.G = n83Var2;
        this.W = t83Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = xxbVar;
        this.K = z4;
        this.M = oc3Var;
        this.N = list;
        this.O = ps3Var;
        this.I = c41Var;
        this.P = wo5Var;
        this.Q = m28Var;
        this.c0 = z6;
        this.E = z7;
        nr5 nr5Var = pr5.b;
        this.Z = ce9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (gxd.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // ud6
    public final void a() {
        c41 c41Var;
        this.U.getClass();
        if (this.T == null && (c41Var = this.I) != null) {
            l94 a = ((l94) c41Var.b).a();
            if ((a instanceof lbc) || (a instanceof gt4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        t83 t83Var = this.H;
        n83 n83Var = this.G;
        if (this.W) {
            n83Var.getClass();
            t83Var.getClass();
            d(n83Var, t83Var, this.S);
            this.V = 0;
            this.W = false;
        }
        if (this.X) {
            return;
        }
        if (!this.K) {
            d(this.r, this.b, this.R);
        }
        this.Y = !this.X;
    }

    public final void d(n83 n83Var, t83 t83Var, boolean z) {
        t83 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = t83Var;
        } else {
            b = t83Var.b(i);
            z2 = false;
        }
        try {
            ic3 i2 = i(n83Var, b);
            if (z2) {
                i2.l(this.V, false);
            }
            while (!this.X && ((l94) this.T.b).b(i2, c41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = t83Var.f;
                            if (j != -1 && i2.d >= t83Var.e + j) {
                                throw p28.a(null, e);
                            }
                            throw e;
                        }
                        ((l94) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - t83Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            cne.a(n83Var);
            throw th;
        }
        cne.a(n83Var);
    }

    @Override // ud6
    public final void e() {
        this.X = true;
    }

    public final int g(int i) {
        x1f.p(!this.c0);
        ce9 ce9Var = this.Z;
        if (i >= ce9Var.d) {
            return 0;
        }
        return ((Integer) ce9Var.get(i)).intValue();
    }

    public final boolean h() {
        return this.b0 != -9223372036854775807L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:109|(2:111|(2:113|(2:115|(2:117|(7:119|(2:121|(1:123)(1:150))(7:151|(1:153)(1:167)|154|155|(4:157|(1:159)|160|(1:162))(1:166)|(1:164)|165)|124|125|126|127|(2:142|143)(3:129|(2:139|140)|138))(5:168|(1:170)(1:176)|171|(1:173)|174))(1:177))(1:178))(1:179))(1:180)|175|124|125|126|127|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x033f, code lost:
    
        r6 = 0;
        r8.f = 0;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x033a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x033b, code lost:
    
        r8.f = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x033e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x009a, code lost:
    
        if (((pr8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0345 A[SYNTHETIC] */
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
    /* JADX WARN: Type inference failed for: r5v4, types: [l94] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, l94] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ic3 i(n83 n83Var, t83 t83Var) {
        int i;
        ic3 ic3Var;
        long j;
        long j2;
        long j3;
        long j4;
        c41 c41Var;
        c41 c41Var2;
        int i2;
        int i3;
        kq4 kq4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        l94 f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        l94 dl7Var;
        ej7 ej7Var;
        long j5 = this.h;
        xxb xxbVar = this.L;
        long open = n83Var.open(t83Var);
        try {
            xxbVar.h(j5, this.J);
            ic3 ic3Var2 = new ic3(n83Var, t83Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                m28 m28Var = this.Q;
                ic3Var2.f = 0;
                try {
                    m28Var.K(10);
                    ic3Var2.d(m28Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    ic3Var = null;
                    j = -9223372036854775807L;
                }
                if (m28Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    ic3Var = null;
                    j = -9223372036854775807L;
                } else {
                    m28Var.O(3);
                    int z2 = m28Var.z();
                    int i10 = z2 + 10;
                    ic3Var = null;
                    byte[] bArr = m28Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        m28Var.K(i10);
                        System.arraycopy(bArr, 0, m28Var.a, 0, 10);
                    }
                    ic3Var2.d(m28Var.a, 10, z2, false);
                    gj7 c = this.P.c(z2, m28Var.a);
                    if (c != null) {
                        ej7[] ej7VarArr = c.a;
                        int length = ej7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                ej7Var = null;
                                break;
                            }
                            ej7 ej7Var2 = ej7VarArr[i11];
                            if (pr8.class.isAssignableFrom(ej7Var2.getClass())) {
                                ej7Var = (ej7) pr8.class.cast(ej7Var2);
                            }
                            ej7Var = null;
                            if (ej7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        pr8 pr8Var = (pr8) ej7Var;
                        if (pr8Var != null) {
                            System.arraycopy(pr8Var.c, 0, m28Var.a, 0, 8);
                            m28Var.N(0);
                            m28Var.M(8);
                            j2 = m28Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                ic3Var2.f = 0;
                c41 c41Var3 = this.I;
                if (c41Var3 != null) {
                    xxb xxbVar2 = (xxb) c41Var3.d;
                    l94 l94Var = (l94) c41Var3.b;
                    l94 a = l94Var.a();
                    x1f.p(!((a instanceof lbc) || (a instanceof gt4)));
                    boolean z3 = l94Var.a() == l94Var;
                    Class<?> cls = l94Var.getClass();
                    if (!z3) {
                        qmb.g(b5f.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return ic3Var;
                    }
                    if (l94Var instanceof j5d) {
                        dl7Var = new j5d(((kq4) c41Var3.c).d, xxbVar2, (lof) c41Var3.e, c41Var3.a);
                    } else if (l94Var instanceof kb) {
                        dl7Var = new kb(0);
                    } else if (l94Var instanceof f4) {
                        dl7Var = new f4();
                    } else if (l94Var instanceof h4) {
                        dl7Var = new h4();
                    } else {
                        if (!(l94Var instanceof dl7)) {
                            qmb.g("Unexpected extractor type for recreation: ".concat(l94Var.getClass().getSimpleName()));
                            return ic3Var;
                        }
                        dl7Var = new dl7(0);
                    }
                    c41Var2 = new c41(dl7Var, (kq4) c41Var3.c, xxbVar2, (lof) c41Var3.e, c41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = t83Var.a;
                    Map responseHeaders = n83Var.getResponseHeaders();
                    oc3 oc3Var = this.M;
                    oc3Var.getClass();
                    kq4 kq4Var2 = this.d;
                    int a2 = cre.a(kq4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = cre.a((list == null || list.isEmpty()) ? ic3Var : (String) list.get(0));
                    int b = cre.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    oc3.d(a2, arrayList2);
                    oc3.d(a3, arrayList2);
                    oc3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        oc3.d(oc3.d[i12], arrayList2);
                        i12++;
                    }
                    ic3Var2.f = 0;
                    int i14 = 0;
                    ic3 ic3Var3 = ic3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            ic3Var3.getClass();
                            c41Var = new c41(ic3Var3, kq4Var2, xxbVar, (lof) oc3Var.c, oc3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            kq4Var = kq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            kq4Var = kq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            kq4Var = kq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new kb(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            sjb sjbVar = sjb.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    sjb sjbVar2 = (lof) oc3Var.c;
                                    boolean z4 = oc3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        jq4 jq4Var = new jq4();
                                        jq4Var.s = pj7.n("application/cea-608");
                                        list2 = Collections.singletonList(new kq4(jq4Var));
                                        i8 = 16;
                                    }
                                    String str = kq4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (pj7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (pj7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        sjbVar = sjbVar2;
                                    }
                                    arrayList = arrayList2;
                                    kq4Var = kq4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    xxb xxbVar3 = xxbVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    xxbVar = xxbVar3;
                                    r5 = new lbc(2, r30 ^ 1, sjbVar, xxbVar3, new dd(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    kq4Var = kq4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = ic3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    kq4Var = kq4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new j5d(kq4Var2.d, xxbVar, (lof) oc3Var.c, oc3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(ic3Var2);
                                int i16 = 0;
                                ic3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    c41Var = new c41(r5, kq4Var, xxbVar, (lof) oc3Var.c, oc3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                kq4Var2 = kq4Var;
                                if (ic3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    ic3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                kq4Var = kq4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                sjb sjbVar3 = (lof) oc3Var.c;
                                boolean z6 = oc3Var.a;
                                byte b2 = oc3Var.b;
                                if (z6) {
                                    sjbVar = sjbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | gt4.g(b2);
                                if (list3 == null) {
                                    nr5 nr5Var = pr5.b;
                                    list3 = ce9.e;
                                }
                                i3 = intValue;
                                f4Var = new gt4(sjbVar, g, xxbVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            kq4Var = kq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new dl7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(ic3Var2);
                        int i162 = 0;
                        ic3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    c41Var2 = c41Var;
                }
                c41 c41Var4 = c41Var2;
                this.T = c41Var4;
                l94 a4 = ((l94) c41Var4.b).a();
                if ((a4 instanceof kb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof dl7)) {
                    wk5 wk5Var = this.U;
                    long b3 = j2 != j ? xxbVar.b(j2) : j3;
                    if (wk5Var.n0 != b3) {
                        wk5Var.n0 = b3;
                        vk5[] vk5VarArr = wk5Var.M;
                        int length2 = vk5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            vk5 vk5Var = vk5VarArr[i18];
                            if (vk5Var.I != b3) {
                                vk5Var.I = b3;
                                vk5Var.C = true;
                            }
                        }
                    }
                } else {
                    wk5 wk5Var2 = this.U;
                    if (wk5Var2.n0 != j4) {
                        wk5Var2.n0 = j4;
                        vk5[] vk5VarArr2 = wk5Var2.M;
                        int length3 = vk5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            vk5 vk5Var2 = vk5VarArr2[i19];
                            if (vk5Var2.I != j4) {
                                vk5Var2.I = j4;
                                vk5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((l94) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            wk5 wk5Var3 = this.U;
            ps3 ps3Var = wk5Var3.o0;
            ps3 ps3Var2 = this.O;
            if (!Objects.equals(ps3Var, ps3Var2)) {
                wk5Var3.o0 = ps3Var2;
                int i20 = i;
                while (true) {
                    vk5[] vk5VarArr3 = wk5Var3.M;
                    if (i20 >= vk5VarArr3.length) {
                        break;
                    }
                    if (wk5Var3.f0[i20]) {
                        vk5 vk5Var3 = vk5VarArr3[i20];
                        vk5Var3.L = ps3Var2;
                        vk5Var3.C = true;
                    }
                    i20++;
                }
            }
            return ic3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
