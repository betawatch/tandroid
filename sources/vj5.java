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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vj5 extends kp6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final n83 G;
    public final t83 H;
    public final c41 I;
    public final boolean J;
    public final boolean K;
    public final zxb L;
    public final oc3 M;
    public final List N;
    public final os3 O;
    public final vo5 P;
    public final n28 Q;
    public final boolean R;
    public final boolean S;
    public c41 T;
    public vk5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public de9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public vj5(oc3 oc3Var, n83 n83Var, t83 t83Var, jq4 jq4Var, boolean z, n83 n83Var2, t83 t83Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, zxb zxbVar, os3 os3Var, c41 c41Var, vo5 vo5Var, n28 n28Var, boolean z6, boolean z7, yk8 yk8Var, String str) {
        super(n83Var, t83Var, jq4Var, i, obj, j, j2, j3, str);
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
        this.L = zxbVar;
        this.K = z4;
        this.M = oc3Var;
        this.N = list;
        this.O = os3Var;
        this.I = c41Var;
        this.P = vo5Var;
        this.Q = n28Var;
        this.c0 = z6;
        this.E = z7;
        mr5 mr5Var = or5.b;
        this.Z = de9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (hxd.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // td6
    public final void a() {
        c41 c41Var;
        this.U.getClass();
        if (this.T == null && (c41Var = this.I) != null) {
            k94 a = ((k94) c41Var.b).a();
            if ((a instanceof obc) || (a instanceof ft4)) {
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
            while (!this.X && ((k94) this.T.b).b(i2, c41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = t83Var.f;
                            if (j != -1 && i2.d >= t83Var.e + j) {
                                throw q28.a(null, e);
                            }
                            throw e;
                        }
                        ((k94) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - t83Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            dne.a(n83Var);
            throw th;
        }
        dne.a(n83Var);
    }

    @Override // td6
    public final void e() {
        this.X = true;
    }

    public final int g(int i) {
        y1f.p(!this.c0);
        de9 de9Var = this.Z;
        if (i >= de9Var.d) {
            return 0;
        }
        return ((Integer) de9Var.get(i)).intValue();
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
    
        if (((qr8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [k94] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, k94] */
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
        jq4 jq4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        k94 f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        k94 dl7Var;
        ej7 ej7Var;
        long j5 = this.h;
        zxb zxbVar = this.L;
        long open = n83Var.open(t83Var);
        try {
            zxbVar.h(j5, this.J);
            ic3 ic3Var2 = new ic3(n83Var, t83Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                n28 n28Var = this.Q;
                ic3Var2.f = 0;
                try {
                    n28Var.K(10);
                    ic3Var2.d(n28Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    ic3Var = null;
                    j = -9223372036854775807L;
                }
                if (n28Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    ic3Var = null;
                    j = -9223372036854775807L;
                } else {
                    n28Var.O(3);
                    int z2 = n28Var.z();
                    int i10 = z2 + 10;
                    ic3Var = null;
                    byte[] bArr = n28Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        n28Var.K(i10);
                        System.arraycopy(bArr, 0, n28Var.a, 0, 10);
                    }
                    ic3Var2.d(n28Var.a, 10, z2, false);
                    gj7 c = this.P.c(z2, n28Var.a);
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
                            if (qr8.class.isAssignableFrom(ej7Var2.getClass())) {
                                ej7Var = (ej7) qr8.class.cast(ej7Var2);
                            }
                            ej7Var = null;
                            if (ej7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        qr8 qr8Var = (qr8) ej7Var;
                        if (qr8Var != null) {
                            System.arraycopy(qr8Var.c, 0, n28Var.a, 0, 8);
                            n28Var.N(0);
                            n28Var.M(8);
                            j2 = n28Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                ic3Var2.f = 0;
                c41 c41Var3 = this.I;
                if (c41Var3 != null) {
                    zxb zxbVar2 = (zxb) c41Var3.d;
                    k94 k94Var = (k94) c41Var3.b;
                    k94 a = k94Var.a();
                    y1f.p(!((a instanceof obc) || (a instanceof ft4)));
                    boolean z3 = k94Var.a() == k94Var;
                    Class<?> cls = k94Var.getClass();
                    if (!z3) {
                        rmb.g(c5f.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return ic3Var;
                    }
                    if (k94Var instanceof l5d) {
                        dl7Var = new l5d(((jq4) c41Var3.c).d, zxbVar2, (mof) c41Var3.e, c41Var3.a);
                    } else if (k94Var instanceof kb) {
                        dl7Var = new kb(0);
                    } else if (k94Var instanceof f4) {
                        dl7Var = new f4();
                    } else if (k94Var instanceof h4) {
                        dl7Var = new h4();
                    } else {
                        if (!(k94Var instanceof dl7)) {
                            rmb.g("Unexpected extractor type for recreation: ".concat(k94Var.getClass().getSimpleName()));
                            return ic3Var;
                        }
                        dl7Var = new dl7(0);
                    }
                    c41Var2 = new c41(dl7Var, (jq4) c41Var3.c, zxbVar2, (mof) c41Var3.e, c41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = t83Var.a;
                    Map responseHeaders = n83Var.getResponseHeaders();
                    oc3 oc3Var = this.M;
                    oc3Var.getClass();
                    jq4 jq4Var2 = this.d;
                    int a2 = dre.a(jq4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = dre.a((list == null || list.isEmpty()) ? ic3Var : (String) list.get(0));
                    int b = dre.b(uri);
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
                            c41Var = new c41(ic3Var3, jq4Var2, zxbVar, (mof) oc3Var.c, oc3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            jq4Var = jq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            jq4Var = jq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            jq4Var = jq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new kb(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            tjb tjbVar = tjb.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    tjb tjbVar2 = (mof) oc3Var.c;
                                    boolean z4 = oc3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        iq4 iq4Var = new iq4();
                                        iq4Var.s = pj7.n("application/cea-608");
                                        list2 = Collections.singletonList(new jq4(iq4Var));
                                        i8 = 16;
                                    }
                                    String str = jq4Var2.l;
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
                                        tjbVar = tjbVar2;
                                    }
                                    arrayList = arrayList2;
                                    jq4Var = jq4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    zxb zxbVar3 = zxbVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    zxbVar = zxbVar3;
                                    r5 = new obc(2, r30 ^ 1, tjbVar, zxbVar3, new dd(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    jq4Var = jq4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = ic3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    jq4Var = jq4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new l5d(jq4Var2.d, zxbVar, (mof) oc3Var.c, oc3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(ic3Var2);
                                int i16 = 0;
                                ic3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    c41Var = new c41(r5, jq4Var, zxbVar, (mof) oc3Var.c, oc3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                jq4Var2 = jq4Var;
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
                                jq4Var = jq4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                tjb tjbVar3 = (mof) oc3Var.c;
                                boolean z6 = oc3Var.a;
                                byte b2 = oc3Var.b;
                                if (z6) {
                                    tjbVar = tjbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | ft4.g(b2);
                                if (list3 == null) {
                                    mr5 mr5Var = or5.b;
                                    list3 = de9.e;
                                }
                                i3 = intValue;
                                f4Var = new ft4(tjbVar, g, zxbVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            jq4Var = jq4Var2;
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
                k94 a4 = ((k94) c41Var4.b).a();
                if ((a4 instanceof kb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof dl7)) {
                    vk5 vk5Var = this.U;
                    long b3 = j2 != j ? zxbVar.b(j2) : j3;
                    if (vk5Var.n0 != b3) {
                        vk5Var.n0 = b3;
                        uk5[] uk5VarArr = vk5Var.M;
                        int length2 = uk5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            uk5 uk5Var = uk5VarArr[i18];
                            if (uk5Var.I != b3) {
                                uk5Var.I = b3;
                                uk5Var.C = true;
                            }
                        }
                    }
                } else {
                    vk5 vk5Var2 = this.U;
                    if (vk5Var2.n0 != j4) {
                        vk5Var2.n0 = j4;
                        uk5[] uk5VarArr2 = vk5Var2.M;
                        int length3 = uk5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            uk5 uk5Var2 = uk5VarArr2[i19];
                            if (uk5Var2.I != j4) {
                                uk5Var2.I = j4;
                                uk5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((k94) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            vk5 vk5Var3 = this.U;
            os3 os3Var = vk5Var3.o0;
            os3 os3Var2 = this.O;
            if (!Objects.equals(os3Var, os3Var2)) {
                vk5Var3.o0 = os3Var2;
                int i20 = i;
                while (true) {
                    uk5[] uk5VarArr3 = vk5Var3.M;
                    if (i20 >= uk5VarArr3.length) {
                        break;
                    }
                    if (vk5Var3.f0[i20]) {
                        uk5 uk5Var3 = uk5VarArr3[i20];
                        uk5Var3.L = os3Var2;
                        uk5Var3.C = true;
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
