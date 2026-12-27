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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vs5 extends kz6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final dc3 J;
    public final jc3 K;
    public final j61 L;
    public final boolean M;
    public final boolean N;
    public final lvd O;
    public final ug3 P;
    public final List Q;
    public final wx3 R;
    public final wx5 S;
    public final td8 T;
    public final boolean U;
    public final boolean V;
    public j61 W;
    public vt5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public up9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public vs5(ug3 ug3Var, dc3 dc3Var, jc3 jc3Var, bx4 bx4Var, boolean z, dc3 dc3Var2, jc3 jc3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, lvd lvdVar, wx3 wx3Var, j61 j61Var, wx5 wx5Var, td8 td8Var, boolean z6, boolean z7, ew8 ew8Var, String str) {
        super(dc3Var, jc3Var, bx4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = jc3Var2;
        this.J = dc3Var2;
        this.Z = jc3Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = lvdVar;
        this.N = z4;
        this.P = ug3Var;
        this.Q = list;
        this.R = wx3Var;
        this.L = j61Var;
        this.S = wx5Var;
        this.T = td8Var;
        this.f0 = z6;
        this.H = z7;
        uv4 uv4Var = r06.b;
        this.c0 = up9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] e(String str) {
        if (jyf.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // nn6
    public final void a() {
        j61 j61Var;
        this.X.getClass();
        if (this.W == null && (j61Var = this.L) != null) {
            lf4 a = ((lf4) j61Var.b).a();
            if ((a instanceof h9e) || (a instanceof g05)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        jc3 jc3Var = this.K;
        dc3 dc3Var = this.J;
        if (this.Z) {
            dc3Var.getClass();
            jc3Var.getClass();
            d(dc3Var, jc3Var, this.V);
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

    public final void d(dc3 dc3Var, jc3 jc3Var, boolean z) {
        jc3 b;
        boolean z2;
        int i = this.Y;
        if (z) {
            z2 = i != 0;
            b = jc3Var;
        } else {
            b = jc3Var.b(i);
            z2 = false;
        }
        try {
            og3 h = h(dc3Var, b);
            if (z2) {
                h.j(this.Y, false);
            }
            while (!this.a0 && ((lf4) this.W.b).b(h, j61.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = jc3Var.f;
                            if (j != -1 && h.d >= jc3Var.e + j) {
                                throw wd8.a(null, e);
                            }
                            throw e;
                        }
                        ((lf4) this.W.b).d(0L, 0L);
                    }
                } finally {
                    this.Y = (int) (h.d - jc3Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            xng.a(dc3Var);
            throw th;
        }
        xng.a(dc3Var);
    }

    public final int f(int i) {
        v2h.q(!this.f0);
        up9 up9Var = this.c0;
        if (i >= up9Var.d) {
            return 0;
        }
        return ((Integer) up9Var.get(i)).intValue();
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
    
        if (((z29) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [lf4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, lf4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final og3 h(dc3 dc3Var, jc3 jc3Var) {
        int i;
        og3 og3Var;
        long j;
        long j2;
        long j3;
        long j4;
        j61 j61Var;
        j61 j61Var2;
        int i2;
        int i3;
        bx4 bx4Var;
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
        lf4 ru7Var;
        ws7 ws7Var;
        long j5 = this.h;
        lvd lvdVar = this.O;
        long open = dc3Var.open(jc3Var);
        try {
            lvdVar.h(j5, this.M);
            og3 og3Var2 = new og3(dc3Var, jc3Var.e, open);
            int i9 = 0;
            if (this.W == null) {
                td8 td8Var = this.T;
                og3Var2.f = 0;
                try {
                    td8Var.K(10);
                    og3Var2.e(td8Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    og3Var = null;
                    j = -9223372036854775807L;
                }
                if (td8Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    og3Var = null;
                    j = -9223372036854775807L;
                } else {
                    td8Var.O(3);
                    int z2 = td8Var.z();
                    int i10 = z2 + 10;
                    og3Var = null;
                    byte[] bArr = td8Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        td8Var.K(i10);
                        System.arraycopy(bArr, 0, td8Var.a, 0, 10);
                    }
                    og3Var2.e(td8Var.a, 10, z2, false);
                    ys7 c = this.S.c(z2, td8Var.a);
                    if (c != null) {
                        ws7[] ws7VarArr = c.a;
                        int length = ws7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                ws7Var = null;
                                break;
                            }
                            ws7 ws7Var2 = ws7VarArr[i11];
                            if (z29.class.isAssignableFrom(ws7Var2.getClass())) {
                                ws7Var = (ws7) z29.class.cast(ws7Var2);
                            }
                            ws7Var = null;
                            if (ws7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        z29 z29Var = (z29) ws7Var;
                        if (z29Var != null) {
                            System.arraycopy(z29Var.c, 0, td8Var.a, 0, 8);
                            td8Var.N(0);
                            td8Var.M(8);
                            j2 = td8Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                og3Var2.f = 0;
                j61 j61Var3 = this.L;
                if (j61Var3 != null) {
                    lvd lvdVar2 = (lvd) j61Var3.d;
                    lf4 lf4Var = (lf4) j61Var3.b;
                    lf4 a = lf4Var.a();
                    v2h.q(!((a instanceof h9e) || (a instanceof g05)));
                    v2h.s(lf4Var.a() == lf4Var, "Can't recreate wrapped extractors. Outer type: %s", lf4Var.getClass());
                    if (lf4Var instanceof l5f) {
                        ru7Var = new l5f(((bx4) j61Var3.c).d, lvdVar2, (nch) j61Var3.e, j61Var3.a);
                    } else if (lf4Var instanceof ob) {
                        ru7Var = new ob(0);
                    } else if (lf4Var instanceof f4) {
                        ru7Var = new f4();
                    } else if (lf4Var instanceof h4) {
                        ru7Var = new h4();
                    } else {
                        if (!(lf4Var instanceof ru7)) {
                            ujd.b("Unexpected extractor type for recreation: ".concat(lf4Var.getClass().getSimpleName()));
                            return og3Var;
                        }
                        ru7Var = new ru7(0);
                    }
                    j61Var2 = new j61(ru7Var, (bx4) j61Var3.c, lvdVar2, (nch) j61Var3.e, j61Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = jc3Var.a;
                    Map responseHeaders = dc3Var.getResponseHeaders();
                    ug3 ug3Var = this.P;
                    ug3Var.getClass();
                    bx4 bx4Var2 = this.d;
                    int a2 = osg.a(bx4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = osg.a((list == null || list.isEmpty()) ? og3Var : (String) list.get(0));
                    int b = osg.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    ug3.d(a2, arrayList2);
                    ug3.d(a3, arrayList2);
                    ug3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        ug3.d(ug3.d[i12], arrayList2);
                        i12++;
                    }
                    og3Var2.f = 0;
                    int i14 = 0;
                    og3 og3Var3 = og3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            og3Var3.getClass();
                            j61Var = new j61(og3Var3, bx4Var2, lvdVar, (nch) ug3Var.c, ug3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            bx4Var = bx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            bx4Var = bx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            bx4Var = bx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ob(0);
                        } else if (intValue != 7) {
                            List list2 = this.Q;
                            lxb lxbVar = lxb.E;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    lxb lxbVar2 = (nch) ug3Var.c;
                                    boolean z3 = ug3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        ax4 ax4Var = new ax4();
                                        ax4Var.s = ht7.n("application/cea-608");
                                        list2 = Collections.singletonList(new bx4(ax4Var));
                                        i8 = 16;
                                    }
                                    String str = bx4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z3;
                                    } else {
                                        boolean z4 = z3;
                                        if (ht7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z4;
                                        if (ht7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z4;
                                        }
                                    }
                                    if (r30 != 0) {
                                        lxbVar = lxbVar2;
                                    }
                                    arrayList = arrayList2;
                                    bx4Var = bx4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    lvd lvdVar3 = lvdVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    lvdVar = lvdVar3;
                                    r5 = new h9e(2, r30 ^ 1, lxbVar, lvdVar3, new re(i8, list2, (byte) 5));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    bx4Var = bx4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = og3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    bx4Var = bx4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new l5f(bx4Var2.d, lvdVar, (nch) ug3Var.c, ug3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(og3Var2);
                                int i16 = 0;
                                og3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    j61Var = new j61(r5, bx4Var, lvdVar, (nch) ug3Var.c, ug3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                bx4Var2 = bx4Var;
                                if (og3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    og3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                bx4Var = bx4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                lxb lxbVar3 = (nch) ug3Var.c;
                                boolean z5 = ug3Var.a;
                                byte b2 = ug3Var.b;
                                if (z5) {
                                    lxbVar = lxbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | g05.g(b2);
                                if (list3 == null) {
                                    uv4 uv4Var = r06.b;
                                    list3 = up9.e;
                                }
                                i3 = intValue;
                                f4Var = new g05(lxbVar, g, lvdVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            bx4Var = bx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ru7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(og3Var2);
                        int i162 = 0;
                        og3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    j61Var2 = j61Var;
                }
                j61 j61Var4 = j61Var2;
                this.W = j61Var4;
                lf4 a4 = ((lf4) j61Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof ru7)) {
                    vt5 vt5Var = this.X;
                    long b3 = j2 != j ? lvdVar.b(j2) : j3;
                    if (vt5Var.q0 != b3) {
                        vt5Var.q0 = b3;
                        ut5[] ut5VarArr = vt5Var.P;
                        int length2 = ut5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            ut5 ut5Var = ut5VarArr[i18];
                            if (ut5Var.I != b3) {
                                ut5Var.I = b3;
                                ut5Var.C = true;
                            }
                        }
                    }
                } else {
                    vt5 vt5Var2 = this.X;
                    if (vt5Var2.q0 != j4) {
                        vt5Var2.q0 = j4;
                        ut5[] ut5VarArr2 = vt5Var2.P;
                        int length3 = ut5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            ut5 ut5Var2 = ut5VarArr2[i19];
                            if (ut5Var2.I != j4) {
                                ut5Var2.I = j4;
                                ut5Var2.C = true;
                            }
                        }
                    }
                }
                this.X.R.clear();
                ((lf4) this.W.b).f(this.X);
            } else {
                i = 0;
            }
            vt5 vt5Var3 = this.X;
            wx3 wx3Var = vt5Var3.r0;
            wx3 wx3Var2 = this.R;
            if (!Objects.equals(wx3Var, wx3Var2)) {
                vt5Var3.r0 = wx3Var2;
                int i20 = i;
                while (true) {
                    ut5[] ut5VarArr3 = vt5Var3.P;
                    if (i20 >= ut5VarArr3.length) {
                        break;
                    }
                    if (vt5Var3.i0[i20]) {
                        ut5 ut5Var3 = ut5VarArr3[i20];
                        ut5Var3.L = wx3Var2;
                        ut5Var3.C = true;
                    }
                    i20++;
                }
            }
            return og3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }

    @Override // nn6
    public final void p() {
        this.a0 = true;
    }
}
