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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yi5 extends mo6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final t73 G;
    public final z73 H;
    public final r31 I;
    public final boolean J;
    public final boolean K;
    public final rwb L;
    public final ub3 M;
    public final List N;
    public final ur3 O;
    public final yn5 P;
    public final i18 Q;
    public final boolean R;
    public final boolean S;
    public r31 T;
    public yj5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public yc9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public yi5(ub3 ub3Var, t73 t73Var, z73 z73Var, np4 np4Var, boolean z, t73 t73Var2, z73 z73Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, rwb rwbVar, ur3 ur3Var, r31 r31Var, yn5 yn5Var, i18 i18Var, boolean z6, boolean z7, sj8 sj8Var, String str) {
        super(t73Var, z73Var, np4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = z73Var2;
        this.G = t73Var2;
        this.W = z73Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = rwbVar;
        this.K = z4;
        this.M = ub3Var;
        this.N = list;
        this.O = ur3Var;
        this.I = r31Var;
        this.P = yn5Var;
        this.Q = i18Var;
        this.c0 = z6;
        this.E = z7;
        qq5 qq5Var = sq5.b;
        this.Z = yc9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (dwd.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // wc6
    public final void a() {
        r31 r31Var;
        this.U.getClass();
        if (this.T == null && (r31Var = this.I) != null) {
            p84 a = ((p84) r31Var.b).a();
            if ((a instanceof gac) || (a instanceof js4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        z73 z73Var = this.H;
        t73 t73Var = this.G;
        if (this.W) {
            t73Var.getClass();
            z73Var.getClass();
            e(t73Var, z73Var, this.S);
            this.V = 0;
            this.W = false;
        }
        if (this.X) {
            return;
        }
        if (!this.K) {
            e(this.r, this.b, this.R);
        }
        this.Y = !this.X;
    }

    @Override // wc6
    public final void c() {
        this.X = true;
    }

    public final void e(t73 t73Var, z73 z73Var, boolean z) {
        z73 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = z73Var;
        } else {
            b = z73Var.b(i);
            z2 = false;
        }
        try {
            ob3 i2 = i(t73Var, b);
            if (z2) {
                i2.m(this.V, false);
            }
            while (!this.X && ((p84) this.T.b).b(i2, r31.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = z73Var.f;
                            if (j != -1 && i2.d >= z73Var.e + j) {
                                throw l18.a(null, e);
                            }
                            throw e;
                        }
                        ((p84) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - z73Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            tle.a(t73Var);
            throw th;
        }
        tle.a(t73Var);
    }

    public final int g(int i) {
        u0f.p(!this.c0);
        yc9 yc9Var = this.Z;
        if (i >= yc9Var.d) {
            return 0;
        }
        return ((Integer) yc9Var.get(i)).intValue();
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
    
        if (((lq8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [p84] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, p84] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ob3 i(t73 t73Var, z73 z73Var) {
        int i;
        ob3 ob3Var;
        long j;
        long j2;
        long j3;
        long j4;
        r31 r31Var;
        r31 r31Var2;
        int i2;
        int i3;
        np4 np4Var;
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
        p84 ck7Var;
        di7 di7Var;
        long j5 = this.h;
        rwb rwbVar = this.L;
        long open = t73Var.open(z73Var);
        try {
            rwbVar.h(j5, this.J);
            ob3 ob3Var2 = new ob3(t73Var, z73Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                i18 i18Var = this.Q;
                ob3Var2.f = 0;
                try {
                    i18Var.K(10);
                    ob3Var2.d(i18Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    ob3Var = null;
                    j = -9223372036854775807L;
                }
                if (i18Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    ob3Var = null;
                    j = -9223372036854775807L;
                } else {
                    i18Var.O(3);
                    int z2 = i18Var.z();
                    int i10 = z2 + 10;
                    ob3Var = null;
                    byte[] bArr = i18Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        i18Var.K(i10);
                        System.arraycopy(bArr, 0, i18Var.a, 0, 10);
                    }
                    ob3Var2.d(i18Var.a, 10, z2, false);
                    fi7 c = this.P.c(z2, i18Var.a);
                    if (c != null) {
                        di7[] di7VarArr = c.a;
                        int length = di7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                di7Var = null;
                                break;
                            }
                            di7 di7Var2 = di7VarArr[i11];
                            if (lq8.class.isAssignableFrom(di7Var2.getClass())) {
                                di7Var = (di7) lq8.class.cast(di7Var2);
                            }
                            di7Var = null;
                            if (di7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        lq8 lq8Var = (lq8) di7Var;
                        if (lq8Var != null) {
                            System.arraycopy(lq8Var.c, 0, i18Var.a, 0, 8);
                            i18Var.N(0);
                            i18Var.M(8);
                            j2 = i18Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                ob3Var2.f = 0;
                r31 r31Var3 = this.I;
                if (r31Var3 != null) {
                    rwb rwbVar2 = (rwb) r31Var3.d;
                    p84 p84Var = (p84) r31Var3.b;
                    p84 a = p84Var.a();
                    u0f.p(!((a instanceof gac) || (a instanceof js4)));
                    boolean z3 = p84Var.a() == p84Var;
                    Class<?> cls = p84Var.getClass();
                    if (!z3) {
                        llb.g(y3f.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return ob3Var;
                    }
                    if (p84Var instanceof g4d) {
                        ck7Var = new g4d(((np4) r31Var3.c).d, rwbVar2, (jnf) r31Var3.e, r31Var3.a);
                    } else if (p84Var instanceof lb) {
                        ck7Var = new lb(0);
                    } else if (p84Var instanceof f4) {
                        ck7Var = new f4();
                    } else if (p84Var instanceof h4) {
                        ck7Var = new h4();
                    } else {
                        if (!(p84Var instanceof ck7)) {
                            llb.g("Unexpected extractor type for recreation: ".concat(p84Var.getClass().getSimpleName()));
                            return ob3Var;
                        }
                        ck7Var = new ck7(0);
                    }
                    r31Var2 = new r31(ck7Var, (np4) r31Var3.c, rwbVar2, (jnf) r31Var3.e, r31Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = z73Var.a;
                    Map responseHeaders = t73Var.getResponseHeaders();
                    ub3 ub3Var = this.M;
                    ub3Var.getClass();
                    np4 np4Var2 = this.d;
                    int a2 = wpe.a(np4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = wpe.a((list == null || list.isEmpty()) ? ob3Var : (String) list.get(0));
                    int b = wpe.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    ub3.d(a2, arrayList2);
                    ub3.d(a3, arrayList2);
                    ub3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        ub3.d(ub3.d[i12], arrayList2);
                        i12++;
                    }
                    ob3Var2.f = 0;
                    int i14 = 0;
                    ob3 ob3Var3 = ob3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            ob3Var3.getClass();
                            r31Var = new r31(ob3Var3, np4Var2, rwbVar, (jnf) ub3Var.c, ub3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            np4Var = np4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            np4Var = np4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            np4Var = np4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new lb(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            nib nibVar = nib.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    nib nibVar2 = (jnf) ub3Var.c;
                                    boolean z4 = ub3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        mp4 mp4Var = new mp4();
                                        mp4Var.s = oi7.n("application/cea-608");
                                        list2 = Collections.singletonList(new np4(mp4Var));
                                        i8 = 16;
                                    }
                                    String str = np4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (oi7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (oi7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        nibVar = nibVar2;
                                    }
                                    arrayList = arrayList2;
                                    np4Var = np4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    rwb rwbVar3 = rwbVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    rwbVar = rwbVar3;
                                    r5 = new gac(2, r30 ^ 1, nibVar, rwbVar3, new ed(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    np4Var = np4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = ob3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    np4Var = np4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new g4d(np4Var2.d, rwbVar, (jnf) ub3Var.c, ub3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(ob3Var2);
                                int i16 = 0;
                                ob3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    r31Var = new r31(r5, np4Var, rwbVar, (jnf) ub3Var.c, ub3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                np4Var2 = np4Var;
                                if (ob3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    ob3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                np4Var = np4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                nib nibVar3 = (jnf) ub3Var.c;
                                boolean z6 = ub3Var.a;
                                byte b2 = ub3Var.b;
                                if (z6) {
                                    nibVar = nibVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | js4.g(b2);
                                if (list3 == null) {
                                    qq5 qq5Var = sq5.b;
                                    list3 = yc9.e;
                                }
                                i3 = intValue;
                                f4Var = new js4(nibVar, g, rwbVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            np4Var = np4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ck7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(ob3Var2);
                        int i162 = 0;
                        ob3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    r31Var2 = r31Var;
                }
                r31 r31Var4 = r31Var2;
                this.T = r31Var4;
                p84 a4 = ((p84) r31Var4.b).a();
                if ((a4 instanceof lb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof ck7)) {
                    yj5 yj5Var = this.U;
                    long b3 = j2 != j ? rwbVar.b(j2) : j3;
                    if (yj5Var.n0 != b3) {
                        yj5Var.n0 = b3;
                        xj5[] xj5VarArr = yj5Var.M;
                        int length2 = xj5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            xj5 xj5Var = xj5VarArr[i18];
                            if (xj5Var.I != b3) {
                                xj5Var.I = b3;
                                xj5Var.C = true;
                            }
                        }
                    }
                } else {
                    yj5 yj5Var2 = this.U;
                    if (yj5Var2.n0 != j4) {
                        yj5Var2.n0 = j4;
                        xj5[] xj5VarArr2 = yj5Var2.M;
                        int length3 = xj5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            xj5 xj5Var2 = xj5VarArr2[i19];
                            if (xj5Var2.I != j4) {
                                xj5Var2.I = j4;
                                xj5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((p84) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            yj5 yj5Var3 = this.U;
            ur3 ur3Var = yj5Var3.o0;
            ur3 ur3Var2 = this.O;
            if (!Objects.equals(ur3Var, ur3Var2)) {
                yj5Var3.o0 = ur3Var2;
                int i20 = i;
                while (true) {
                    xj5[] xj5VarArr3 = yj5Var3.M;
                    if (i20 >= xj5VarArr3.length) {
                        break;
                    }
                    if (yj5Var3.f0[i20]) {
                        xj5 xj5Var3 = xj5VarArr3[i20];
                        xj5Var3.L = ur3Var2;
                        xj5Var3.C = true;
                    }
                    i20++;
                }
            }
            return ob3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
