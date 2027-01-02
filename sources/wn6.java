// default package

import android.util.LongSparseArray;
import android.util.SparseArray;
import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wn6 implements e84 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public sn6 A;
    public vn6 B;
    public boolean C;
    public int D;
    public long E;
    public final SparseArray F;
    public boolean G;
    public long H;
    public int I;
    public long J;
    public long K;
    public int L;
    public boolean M;
    public long N;
    public long O;
    public long P;
    public boolean Q;
    public long R;
    public boolean S;
    public long T;
    public boolean U;
    public byte V;
    public long W;
    public long X;
    public int Y;
    public int Z;
    public final pa3 a;
    public int[] a0;
    public final kkf b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final LongSparseArray d;
    public int d0;
    public final boolean e;
    public int e0;
    public final boolean f;
    public boolean f0;
    public final boolean g;
    public long g0;
    public final kcb h;
    public int h0;
    public final r18 i;
    public int i0;
    public final r18 j;
    public int j0;
    public final r18 k;
    public boolean k0;
    public final r18 l;
    public boolean l0;
    public final r18 m;
    public boolean m0;
    public final r18 n;
    public short n0;
    public final r18 o;
    public byte o0;
    public final r18 p;
    public boolean p0;
    public final r18 q;
    public g84 q0;
    public final r18 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = ojf.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        op1.p(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        op1.p(jq7.J2, hashMap, "htc_video_rotA-180", jq7.s4, "htc_video_rotA-270");
        w0 = DesugarCollections.unmodifiableMap(hashMap);
    }

    public wn6(kcb kcbVar, int i) {
        pa3 pa3Var = new pa3();
        this.u = -1L;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        this.L = -1;
        this.N = -1L;
        this.O = -1L;
        this.P = -1L;
        this.R = -1L;
        this.T = -9223372036854775807L;
        this.a = pa3Var;
        pa3Var.d = new se3(this, (byte) 22);
        this.h = kcbVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new kkf();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new r18(4);
        this.l = new r18(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new r18(4);
        this.i = new r18(dpg.a);
        this.j = new r18(4);
        this.n = new r18();
        this.o = new r18();
        this.p = new r18(8);
        this.q = new r18();
        this.r = new r18();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        d7i.f(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = ojf.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            ab3 ab3Var = (ab3) f84Var;
            boolean a = this.a.a(ab3Var);
            if (a) {
                long j = ab3Var.d;
                if (this.Q) {
                    this.R = j;
                    y21Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j2 = this.R;
                    if (j2 != -1) {
                        y21Var.a = j2;
                        this.R = -1L;
                        return 1;
                    }
                }
                long j3 = ((ab3) f84Var).d;
                if (this.M) {
                    this.O = j3;
                    y21Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j4 = this.O;
                    if (j4 != -1) {
                        y21Var.a = j4;
                        this.O = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            }
            z = a;
        }
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return -1;
            }
            vn6 vn6Var = (vn6) sparseArray.valueAt(i);
            vn6Var.d0.getClass();
            gdf gdfVar = vn6Var.W;
            if (gdfVar != null) {
                gdfVar.a(vn6Var.d0, vn6Var.l);
            }
            i++;
        }
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        pe peVar = new pe((byte) 18);
        r18 r18Var = (r18) peVar.c;
        ab3 ab3Var = (ab3) f84Var;
        long j = ab3Var.c;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        ab3Var.j(r18Var.a, 0, 4, false);
        long C = r18Var.C();
        peVar.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = peVar.b + 1;
                peVar.b = i2;
                if (i2 == i) {
                    break;
                }
                ab3Var.j(r18Var.a, 0, 1, false);
                C = ((C << 8) & (-256)) | (r18Var.a[0] & 255);
            } else {
                long P0 = peVar.P0(ab3Var);
                long j3 = peVar.b;
                if (P0 != Long.MIN_VALUE && (j == -1 || j3 + P0 < j)) {
                    while (true) {
                        long j4 = peVar.b;
                        long j5 = j3 + P0;
                        if (j4 < j5) {
                            if (peVar.P0(ab3Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long P02 = peVar.P0(ab3Var);
                            if (P02 < 0 || P02 > 2147483647L) {
                                break;
                            }
                            if (P02 != 0) {
                                int i3 = (int) P02;
                                ab3Var.a(i3, false);
                                peVar.b += i3;
                            }
                        } else if (j4 == j5) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // e84
    public final void d(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        pa3 pa3Var = this.a;
        pa3Var.e = (byte) 0;
        pa3Var.b.clear();
        kkf kkfVar = pa3Var.c;
        kkfVar.a = false;
        kkfVar.b = 0;
        kkf kkfVar2 = this.b;
        kkfVar2.a = false;
        kkfVar2.b = 0;
        o();
        this.G = false;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        if (!this.C) {
            this.F.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return;
            }
            gdf gdfVar = ((vn6) sparseArray.valueAt(i)).W;
            if (gdfVar != null) {
                gdfVar.b = false;
                gdfVar.c = 0;
            }
            i++;
        }
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        if (this.g) {
            g84Var = new mi4(g84Var, this.h);
        }
        this.q0 = g84Var;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw u18.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw u18.a("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(vn6 vn6Var, long j, int i, int i2, int i3) {
        byte[] j2;
        int i4;
        int i5;
        gdf gdfVar = vn6Var.W;
        if (gdfVar != null) {
            gdfVar.b(vn6Var.d0, j, i, i2, i3, vn6Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(vn6Var.c) || "S_TEXT/ASS".equals(vn6Var.c) || "S_TEXT/SSA".equals(vn6Var.c) || "S_TEXT/WEBVTT".equals(vn6Var.c)) {
                if (this.Z > 1) {
                    dog.g("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.X;
                    if (j3 == -9223372036854775807L) {
                        dog.g("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = vn6Var.c;
                        r18 r18Var = this.o;
                        byte[] bArr = r18Var.a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                j2 = j(j3, 10000L, "%01d:%02d:%02d:%02d");
                                i4 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                j2 = j(j3, 1000L, "%02d:%02d:%02d.%03d");
                                i4 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                j2 = j(j3, 1000L, "%02d:%02d:%02d,%03d");
                                i4 = 19;
                                break;
                            default:
                                r28.d();
                                return;
                        }
                        System.arraycopy(j2, 0, bArr, i4, j2.length);
                        int i6 = r18Var.b;
                        while (true) {
                            if (i6 < r18Var.c) {
                                if (r18Var.a[i6] == 0) {
                                    r18Var.M(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        vn6Var.d0.e(r18Var.c, r18Var);
                        i5 = i2 + r18Var.c;
                        if ((i & TLObject.FLAG_28) != 0) {
                            int i7 = this.Z;
                            r18 r18Var2 = this.r;
                            if (i7 > 1) {
                                r18Var2.K(0);
                            } else {
                                int i8 = r18Var2.c;
                                vn6Var.d0.b(r18Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        vn6Var.d0.a(j, i, i5, i3, vn6Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & TLObject.FLAG_28) != 0) {
            }
            vn6Var.d0.a(j, i, i5, i3, vn6Var.l);
        }
        this.U = true;
    }

    public final sn6 k(int i) {
        sn6 sn6Var = this.A;
        if (sn6Var != null) {
            return sn6Var;
        }
        throw u18.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (!this.z) {
            return;
        }
        if (this.P != -1 && !this.S) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                g84 g84Var = this.q0;
                g84Var.getClass();
                g84Var.J0();
                this.z = false;
                return;
            }
            if (((vn6) sparseArray.valueAt(i)).X) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m() {
        if (this.C) {
            return;
        }
        if (this.e && this.N != -1) {
            this.M = true;
            return;
        }
        g84 g84Var = this.q0;
        g84Var.getClass();
        g84Var.I1(new je0(this.x));
        this.C = true;
    }

    public final void n(ab3 ab3Var, int i) {
        r18 r18Var = this.k;
        if (r18Var.c >= i) {
            return;
        }
        byte[] bArr = r18Var.a;
        if (bArr.length < i) {
            r18Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = r18Var.a;
        int i2 = r18Var.c;
        ab3Var.f(bArr2, i2, i - i2, false);
        r18Var.M(i);
    }

    public final void o() {
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = (short) 0;
        this.o0 = (byte) 0;
        this.p0 = false;
        this.n.K(0);
    }

    public final long p(long j) {
        long j2 = this.v;
        if (j2 == -9223372036854775807L) {
            throw u18.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = ojf.a;
        return ojf.g0(j, j2, 1000L, RoundingMode.DOWN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r29v10 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(vn6 vn6Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        ?? r29;
        boolean z2;
        tg7 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!vn6Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    sn6 sn6Var = (sn6) longSparseArray.valueAt(i2);
                    long j7 = sn6Var.e;
                    if (j7 == 0 || j7 == vn6Var.e) {
                        long j8 = sn6Var.b;
                        String str = ojf.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = sn6Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new jk1(j9, j10, sn6Var.d, sn6Var.f != null ? new h06(sn6Var.g, sn6Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    wo4 wo4Var = vn6Var.e0;
                    wo4Var.getClass();
                    vo4 a2 = wo4Var.a();
                    tg7 tg7Var = vn6Var.e0.m;
                    a2.l = tg7Var != null ? tg7Var.a((rg7[]) arrayList.toArray(new hk1[0])) : new tg7(arrayList);
                    vn6Var.e0 = new wo4(a2);
                    vn6Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (vn6Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(vn6Var.d);
        if (vn6Var.Z || list == null || list.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            j = -9223372036854775807L;
            z3 = false;
        } else {
            int min = Math.min(list.size(), 20);
            double d = 0.0d;
            j = -9223372036854775807L;
            int i3 = 0;
            int i4 = -1;
            while (true) {
                if (i3 >= min) {
                    z = z4;
                    break;
                }
                long j14 = j6;
                tn6 tn6Var = (tn6) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = tn6Var.a;
                z = z5;
                int i5 = i;
                long j17 = tn6Var.c;
                long j18 = j12;
                long j19 = tn6Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    tn6 tn6Var2 = (tn6) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (tn6Var2.b + tn6Var2.c) - (j19 + j17);
                    j5 = tn6Var2.a - j16;
                } else {
                    j3 = j13;
                    j4 = (j18 + j3) - (j19 + j17);
                    j5 = j15 - j16;
                }
                if (j5 > j14) {
                    double d2 = j4 / j5;
                    if (d2 > d) {
                        i4 = i3;
                        d = d2;
                    }
                }
                i3++;
                z4 = z ? 1 : 0;
                j6 = j14;
                j11 = j15;
                j12 = j18;
                j13 = j3;
                i = 1;
            }
            z3 = z;
            if (i4 != -1) {
                j2 = ((tn6) list.get(i4)).a;
                r29 = z;
                if (j2 == j) {
                    wo4 wo4Var2 = vn6Var.e0;
                    wo4Var2.getClass();
                    tg7 tg7Var2 = wo4Var2.m;
                    kye kyeVar = new kye(j2);
                    if (tg7Var2 == null) {
                        z2 = true;
                        rg7[] rg7VarArr = new rg7[1];
                        rg7VarArr[r29] = kyeVar;
                        a = new tg7(rg7VarArr);
                    } else {
                        z2 = true;
                        rg7[] rg7VarArr2 = new rg7[1];
                        rg7VarArr2[r29] = kyeVar;
                        a = tg7Var2.a(rg7VarArr2);
                    }
                    vo4 a3 = vn6Var.e0.a();
                    a3.l = a;
                    vn6Var.e0 = new wo4(a3);
                    vn6Var.Z = z2;
                    return;
                }
                return;
            }
        }
        j2 = j;
        r29 = z3;
        if (j2 == j) {
        }
    }

    /* JADX WARN: Type inference failed for: r6v64, types: [int, short] */
    public final int r(ab3 ab3Var, vn6 vn6Var, int i, boolean z) {
        int f;
        int f2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(vn6Var.c)) {
            s(ab3Var, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(vn6Var.c) || "S_TEXT/SSA".equals(vn6Var.c)) {
            s(ab3Var, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(vn6Var.c)) {
            s(ab3Var, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (vn6Var.X) {
            vn6Var.e0.getClass();
            wo4 j = oef.j(ab3Var, i, vn6Var.e0);
            vn6Var.e0 = j;
            vn6Var.d0.g(j);
            vn6Var.X = false;
            l();
        }
        p8f p8fVar = vn6Var.d0;
        boolean z2 = this.k0;
        r18 r18Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = vn6Var.j;
            r18 r18Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    ab3Var.f(r18Var2.a, 0, 1, false);
                    this.h0++;
                    byte b = r18Var2.a[0];
                    if ((b & 128) == 128) {
                        throw u18.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.d0 |= TLObject.FLAG_30;
                    if (!this.p0) {
                        r18 r18Var3 = this.p;
                        ab3Var.f(r18Var3.a, 0, 8, false);
                        this.h0 += 8;
                        this.p0 = true;
                        r18Var2.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        r18Var2.N(0);
                        p8fVar.b(r18Var2, 1, 1);
                        this.i0++;
                        r18Var3.N(0);
                        p8fVar.b(r18Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z4) {
                        if (!this.m0) {
                            ab3Var.f(r18Var2.a, 0, 1, false);
                            this.h0++;
                            r18Var2.N(0);
                            this.n0 = r18Var2.A();
                            this.m0 = true;
                        }
                        int i7 = this.n0 << 2;
                        r18Var2.K(i7);
                        ab3Var.f(r18Var2.a, 0, i7, false);
                        this.h0 += i7;
                        short s2 = (short) ((this.n0 / 2) + 1);
                        int i8 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.s;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.s = ByteBuffer.allocate(i8);
                        }
                        this.s.position(0);
                        this.s.putShort(s2);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            s = this.n0;
                            if (i9 >= s) {
                                break;
                            }
                            int E = r18Var2.E();
                            int i11 = i9 % 2;
                            int i12 = i6;
                            ByteBuffer byteBuffer2 = this.s;
                            int i13 = E - i10;
                            if (i11 == 0) {
                                byteBuffer2.putShort((short) i13);
                            } else {
                                byteBuffer2.putInt(i13);
                            }
                            i9++;
                            i10 = E;
                            i6 = i12;
                        }
                        i2 = i6;
                        int i14 = (i - this.h0) - i10;
                        int i15 = s % 2;
                        ByteBuffer byteBuffer3 = this.s;
                        if (i15 == 1) {
                            byteBuffer3.putInt(i14);
                        } else {
                            byteBuffer3.putShort((short) i14);
                            this.s.putInt(0);
                        }
                        byte[] array = this.s.array();
                        r18 r18Var4 = this.q;
                        r18Var4.L(i8, array);
                        p8fVar.b(r18Var4, i8, 1);
                        this.i0 += i8;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = vn6Var.k;
                if (bArr != null) {
                    r18Var.L(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(vn6Var.c) ? z : vn6Var.h > 0) {
                this.d0 |= TLObject.FLAG_28;
                this.r.K(0);
                int i16 = (r18Var.c + i) - this.h0;
                r18Var2.K(4);
                byte[] bArr2 = r18Var2.a;
                bArr2[0] = (byte) ((i16 >> 24) & jq7.d4);
                bArr2[1] = (byte) ((i16 >> 16) & jq7.d4);
                bArr2[i2] = (byte) ((i16 >> 8) & jq7.d4);
                bArr2[3] = (byte) (i16 & jq7.d4);
                p8fVar.b(r18Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i17 = i + r18Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(vn6Var.c) && !"V_MPEGH/ISO/HEVC".equals(vn6Var.c)) {
            if (vn6Var.W != null) {
                d7i.q(r18Var.c == 0);
                vn6Var.W.c(ab3Var);
            }
            while (true) {
                int i18 = this.h0;
                if (i18 >= i17) {
                    break;
                }
                int i19 = i17 - i18;
                int a = r18Var.a();
                if (a > 0) {
                    f2 = Math.min(i19, a);
                    p8fVar.e(f2, r18Var);
                } else {
                    f2 = p8fVar.f(ab3Var, i19, false);
                }
                this.h0 += f2;
                this.i0 += f2;
            }
        } else {
            r18 r18Var5 = this.j;
            byte[] bArr3 = r18Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i20 = vn6Var.f0;
            int i21 = 4 - i20;
            while (this.h0 < i17) {
                int i22 = this.j0;
                if (i22 == 0) {
                    int min = Math.min(i20, r18Var.a());
                    ab3Var.f(bArr3, i21 + min, i20 - min, false);
                    if (min > 0) {
                        r18Var.k(i21, min, bArr3);
                    }
                    this.h0 += i20;
                    r18Var5.N(0);
                    this.j0 = r18Var5.E();
                    r18 r18Var6 = this.i;
                    r18Var6.N(0);
                    p8fVar.e(4, r18Var6);
                    this.i0 += 4;
                } else {
                    int a2 = r18Var.a();
                    if (a2 > 0) {
                        f = Math.min(i22, a2);
                        p8fVar.e(f, r18Var);
                    } else {
                        f = p8fVar.f(ab3Var, i22, false);
                    }
                    this.h0 += f;
                    this.i0 += f;
                    this.j0 -= f;
                }
            }
        }
        if ("A_VORBIS".equals(vn6Var.c)) {
            r18 r18Var7 = this.l;
            r18Var7.N(0);
            p8fVar.e(4, r18Var7);
            this.i0 += 4;
        }
        int i23 = this.i0;
        o();
        return i23;
    }

    public final void s(ab3 ab3Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        r18 r18Var = this.o;
        byte[] bArr2 = r18Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            r18Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        ab3Var.f(r18Var.a, bArr.length, i, false);
        r18Var.N(0);
        r18Var.M(length);
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
