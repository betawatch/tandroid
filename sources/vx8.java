// default package

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vx8 implements hv6, g84, ub6, yb6, ps9 {
    public static final Map o0;
    public static final wo4 p0;
    public final yy6 H;
    public final fr2 I;
    public final px8 J;
    public final px8 K;
    public final Handler L;
    public gv6 M;
    public cn5 N;
    public rx8[] O;
    public qs9[] P;
    public ux8[] Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public f8a V;
    public qy9 W;
    public long X;
    public boolean Y;
    public byte Z;
    public final Uri a;
    public long a0 = Long.MIN_VALUE;
    public final p63 b;
    public boolean b0;
    public final fs3 c;
    public boolean c0;
    public final kfi d;
    public boolean d0;
    public final yq e;
    public boolean e0;
    public final cs3 f;
    public int f0;
    public final ArrayList g0;
    public final xx8 h;
    public boolean h0;
    public long i0;
    public long j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public final qg2 n;
    public boolean n0;
    public final String r;
    public final long s;
    public final wo4 w;
    public final long x;
    public final yy6 y;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        o0 = DesugarCollections.unmodifiableMap(hashMap);
        vo4 vo4Var = new vo4();
        vo4Var.a = "icy";
        vo4Var.s = ch7.n("application/x-icy");
        p0 = new wo4(vo4Var);
    }

    public vx8(Uri uri, p63 p63Var, yy6 yy6Var, fs3 fs3Var, cs3 cs3Var, kfi kfiVar, yq yqVar, xx8 xx8Var, qg2 qg2Var, String str, int i, wo4 wo4Var, long j, la9 la9Var) {
        this.a = uri;
        this.b = p63Var;
        this.c = fs3Var;
        this.f = cs3Var;
        this.d = kfiVar;
        this.e = yqVar;
        this.h = xx8Var;
        this.n = qg2Var;
        this.r = str;
        this.s = i;
        this.w = wo4Var;
        this.y = la9Var != null ? new yy6((Object) la9Var, (byte) 5) : new yy6("ProgressiveMediaPeriod");
        this.H = yy6Var;
        this.x = j;
        this.I = new fr2();
        this.J = new px8(this, (byte) 1);
        this.K = new px8(this, (byte) 2);
        this.L = ojf.r(null);
        this.Q = new ux8[0];
        this.P = new qs9[0];
        this.O = new rx8[0];
        this.g0 = new ArrayList();
        this.j0 = -9223372036854775807L;
        this.Z = (byte) 1;
    }

    public final void A(qy9 qy9Var) {
        this.W = this.N == null ? qy9Var : new je0(-9223372036854775807L);
        this.X = qy9Var.h();
        boolean z = !this.h0 && qy9Var.h() == -9223372036854775807L;
        this.Y = z;
        this.Z = z ? (byte) 7 : (byte) 1;
        if (this.S) {
            this.h.v(this.X, qy9Var, z);
        } else {
            w();
        }
    }

    public final void B() {
        sx8 sx8Var = new sx8(this, this.a, this.b, this.H, this, this.I);
        if (this.S) {
            d7i.q(o());
            long j = this.a0;
            if (j == Long.MIN_VALUE) {
                j = this.X;
            }
            if (j != -9223372036854775807L && this.j0 > j) {
                this.m0 = true;
                this.j0 = -9223372036854775807L;
                return;
            }
            qy9 qy9Var = this.W;
            qy9Var.getClass();
            long j2 = qy9Var.f(this.j0).a.b;
            long j3 = this.j0;
            sx8Var.h.a = j2;
            sx8Var.s = j3;
            sx8Var.r = true;
            sx8Var.y = false;
            for (qs9 qs9Var : this.P) {
                qs9Var.t = this.j0;
            }
            this.j0 = -9223372036854775807L;
        }
        this.l0 = j();
        this.y.v0(sx8Var, this, this.d.e(this.Z));
    }

    public final boolean C() {
        return this.c0 || o();
    }

    @Override // g84
    public final p8f D1(int i, int i2) {
        return z(new ux8(i, false));
    }

    @Override // ub6
    public final void H(xb6 xb6Var, long j, long j2) {
        sx8 sx8Var = (sx8) xb6Var;
        if (this.X == -9223372036854775807L && this.W != null) {
            long n = n(true);
            long j3 = n == Long.MIN_VALUE ? 0L : n + 10000;
            this.X = j3;
            this.h.v(j3, this.W, this.Y);
        }
        wza wzaVar = sx8Var.c;
        rb6 rb6Var = new rb6(sx8Var.a, sx8Var.w, j);
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        this.d.getClass();
        this.e.E(sb6Var, 1, -1, null, 0, null, sx8Var.s, this.X);
        this.m0 = true;
        gv6 gv6Var = this.M;
        gv6Var.getClass();
        gv6Var.n(this);
    }

    @Override // g84
    public final void I1(qy9 qy9Var) {
        this.L.post(new xo8(this, qy9Var, (byte) 27));
    }

    @Override // g84
    public final void J0() {
        this.R = true;
        this.L.post(this.J);
    }

    @Override // ub6
    public final void S(xb6 xb6Var, long j, long j2, int i) {
        sx8 sx8Var = (sx8) xb6Var;
        wza wzaVar = sx8Var.c;
        rb6 rb6Var = new rb6(sx8Var.a, sx8Var.w, j);
        if (i != 0) {
            rb6Var.d = wzaVar.c;
            rb6Var.e = wzaVar.d;
            rb6Var.f = j2;
            rb6Var.g = wzaVar.b;
        }
        this.e.K(new sb6(rb6Var), 1, -1, null, 0, null, sx8Var.s, this.X, i);
    }

    @Override // ps9
    public final void a() {
        this.L.post(this.J);
    }

    @Override // hv6
    public final long b(long j) {
        this.a0 = j;
        for (qs9 qs9Var : this.P) {
            qs9Var.K(j);
        }
        return j;
    }

    @Override // yb6
    public final void c() {
        for (qs9 qs9Var : this.P) {
            qs9Var.G(true);
            zr3 zr3Var = qs9Var.h;
            if (zr3Var != null) {
                zr3Var.c(qs9Var.e);
                qs9Var.h = null;
                qs9Var.g = null;
            }
        }
        yy6 yy6Var = this.H;
        e84 e84Var = (e84) yy6Var.c;
        if (e84Var != null) {
            e84Var.release();
            yy6Var.c = null;
        }
        yy6Var.d = null;
    }

    @Override // o7a
    public final boolean d() {
        boolean z;
        if (this.m0 || !this.y.V()) {
            return false;
        }
        fr2 fr2Var = this.I;
        synchronized (fr2Var) {
            z = fr2Var.b;
        }
        return z;
    }

    public final void e() {
        d7i.q(this.S);
        this.V.getClass();
        this.W.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [j47, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // hv6
    public final long f(z64[] z64VarArr, boolean[] zArr, ss9[] ss9VarArr, boolean[] zArr2, long j) {
        int i;
        ?? r9;
        ArrayList arrayList;
        boolean[] zArr3;
        m8f m8fVar;
        z64 z64Var;
        z64[] z64VarArr2 = z64VarArr;
        long j2 = j;
        e();
        f8a f8aVar = this.V;
        m8f m8fVar2 = (m8f) f8aVar.a;
        boolean[] zArr4 = (boolean[]) f8aVar.c;
        int i2 = this.f0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= z64VarArr2.length) {
                r9 = false;
                break;
            }
            z64 z64Var2 = z64VarArr2[i4];
            if (z64Var2 != null && Objects.equals(m8fVar2.a(m8fVar2.b(z64Var2.c())).d[0].t, "application/x-itut-t35")) {
                r9 = true;
                break;
            }
            i4++;
        }
        int i5 = 0;
        while (true) {
            int length = z64VarArr2.length;
            arrayList = this.g0;
            if (i5 >= length) {
                break;
            }
            ss9 ss9Var = ss9VarArr[i5];
            if (ss9Var != null && (z64VarArr2[i5] == null || !zArr[i5] || (r9 != false && (ss9Var instanceof j47)))) {
                if (ss9Var instanceof j47) {
                    j47 j47Var = (j47) ss9Var;
                    arrayList.remove(j47Var);
                    int i6 = j47Var.a.a;
                    d7i.q(zArr4[i6]);
                    this.f0--;
                    zArr4[i6] = false;
                    int i7 = j47Var.b.a;
                    d7i.q(zArr4[i7]);
                    this.f0--;
                    zArr4[i7] = false;
                } else {
                    int i8 = ((tx8) ss9Var).a;
                    d7i.q(zArr4[i8]);
                    this.f0--;
                    zArr4[i8] = false;
                }
                ss9VarArr[i5] = null;
            }
            i5++;
        }
        boolean z = !this.b0 ? j2 == 0 || this.U : i2 != 0;
        int i9 = 0;
        boolean z2 = false;
        while (i9 < z64VarArr2.length) {
            if (ss9VarArr[i9] != null || (z64Var = z64VarArr2[i9]) == null) {
                zArr3 = zArr4;
                m8fVar = m8fVar2;
            } else {
                d7i.q(z64Var.length() == i ? i : i3);
                d7i.q(z64Var.j(i3) == 0 ? i : i3);
                int b = m8fVar2.b(z64Var.c());
                d7i.q(!zArr4[b]);
                boolean z3 = i;
                this.f0++;
                zArr4[b] = z3;
                z2 |= z64Var.n().z;
                int i10 = i3;
                tx8 tx8Var = new tx8(this, b, z64Var.n().z);
                if (Build.VERSION.SDK_INT >= 37 && r9 == false && ch7.m(z64Var.n().t)) {
                    int i11 = i10;
                    while (i11 < m8fVar2.a) {
                        if (dk2.f(m8fVar2.a(i11).d[i10])) {
                            d7i.q(!zArr4[i11]);
                            this.f0++;
                            zArr4[i11] = z3;
                            zArr3 = zArr4;
                            m8fVar = m8fVar2;
                            ?? j47Var2 = new j47(tx8Var, new tx8(this, i11, i10), z64Var.n());
                            arrayList.add(j47Var2);
                            tx8Var = j47Var2;
                            break;
                        }
                        i11++;
                        i10 = 0;
                    }
                }
                zArr3 = zArr4;
                m8fVar = m8fVar2;
                ss9VarArr[i9] = tx8Var;
                zArr2[i9] = z3;
                if (!z) {
                    qs9 qs9Var = this.P[b];
                    z = (qs9Var.v() == 0 || qs9Var.J(j2, z3)) ? false : true;
                }
            }
            i9++;
            z64VarArr2 = z64VarArr;
            zArr4 = zArr3;
            m8fVar2 = m8fVar;
            i3 = 0;
            i = 1;
        }
        if (this.d0 || !this.b0) {
            this.d0 = z2;
        }
        if (this.f0 == 0) {
            this.k0 = false;
            this.c0 = false;
            this.d0 = false;
            yy6 yy6Var = this.y;
            if (yy6Var.V()) {
                for (qs9 qs9Var2 : this.P) {
                    qs9Var2.l();
                }
                yy6Var.r();
            } else {
                boolean z4 = false;
                this.m0 = false;
                qs9[] qs9VarArr = this.P;
                int length2 = qs9VarArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    qs9VarArr[i12].G(z4);
                    i12++;
                    z4 = false;
                }
            }
        } else if (z) {
            j2 = l(j2);
            for (int i13 = 0; i13 < ss9VarArr.length; i13++) {
                ss9 ss9Var2 = ss9VarArr[i13];
                if (ss9Var2 != null) {
                    zArr2[i13] = true;
                    if (ss9Var2 instanceof j47) {
                        j47 j47Var3 = (j47) ss9Var2;
                        j47Var3.e.clear();
                        j47Var3.h = null;
                        j47Var3.n = -9223372036854775807L;
                        j47Var3.r = false;
                        j47Var3.s = false;
                        j47Var3.d.clear();
                    }
                }
            }
        }
        this.b0 = true;
        return j2;
    }

    @Override // hv6
    public final void g() {
        this.e0 = true;
    }

    @Override // o7a
    public final long h() {
        return t();
    }

    @Override // ub6
    public final vb6 h2(xb6 xb6Var, long j, long j2, IOException iOException, int i) {
        long min;
        vb6 vb6Var;
        qy9 qy9Var;
        sx8 sx8Var = (sx8) xb6Var;
        wza wzaVar = sx8Var.c;
        rb6 rb6Var = new rb6(sx8Var.a, sx8Var.w, j);
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        String str = ojf.a;
        this.d.getClass();
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof u18) || (th instanceof FileNotFoundException) || (th instanceof xj5) || (th instanceof zb6) || ((th instanceof s63) && ((s63) th).a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            vb6Var = yy6.H;
        } else {
            int j3 = j();
            int i2 = j3 > this.l0 ? 1 : 0;
            if (this.h0 || !((qy9Var = this.W) == null || qy9Var.h() == -9223372036854775807L)) {
                this.l0 = j3;
            } else if (!this.S || C()) {
                this.c0 = this.S;
                this.i0 = 0L;
                this.l0 = 0;
                for (qs9 qs9Var : this.P) {
                    qs9Var.G(false);
                }
                sx8Var.h.a = 0L;
                sx8Var.s = 0L;
                sx8Var.r = true;
                sx8Var.y = false;
            } else {
                this.k0 = true;
                vb6Var = yy6.y;
            }
            vb6Var = new vb6(i2, min);
        }
        this.e.G(sb6Var, 1, -1, null, 0, null, sx8Var.s, this.X, iOException, !vb6Var.a());
        return vb6Var;
    }

    @Override // hv6
    public final long i(long j, ry9 ry9Var) {
        e();
        if (!this.W.d()) {
            return 0L;
        }
        py9 f = this.W.f(j);
        return ry9Var.a(j, f.a.a, f.b.a);
    }

    public final int j() {
        int i = 0;
        for (qs9 qs9Var : this.P) {
            i += qs9Var.z();
        }
        return i;
    }

    @Override // hv6
    public final void k() {
        int e = this.d.e(this.Z);
        yy6 yy6Var = this.y;
        IOException iOException = (IOException) yy6Var.d;
        if (iOException != null) {
            throw iOException;
        }
        wb6 wb6Var = (wb6) yy6Var.c;
        if (wb6Var != null) {
            if (e == Integer.MIN_VALUE) {
                e = wb6Var.a;
            }
            IOException iOException2 = wb6Var.e;
            if (iOException2 != null && wb6Var.f > e) {
                throw iOException2;
            }
        }
        if (this.m0 && !this.S) {
            throw u18.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // hv6
    public final long l(long j) {
        int i;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j47 j47Var = (j47) obj;
            j47Var.e.clear();
            j47Var.h = null;
            j47Var.n = -9223372036854775807L;
            j47Var.r = false;
            j47Var.s = false;
            j47Var.d.clear();
        }
        e();
        boolean[] zArr = (boolean[]) this.V.b;
        if (!this.W.d()) {
            j = 0;
        }
        this.c0 = false;
        boolean z = this.i0 == j;
        this.i0 = j;
        if (o()) {
            this.j0 = j;
            return j;
        }
        byte b = this.Z;
        yy6 yy6Var = this.y;
        if (b != 7 && (this.m0 || yy6Var.V())) {
            int length = this.P.length;
            for (int i3 = 0; i3 < length; i3++) {
                qs9 qs9Var = this.P[i3];
                if (!this.O[i3].d.get()) {
                    if (this.U) {
                        qs9Var.I(qs9Var.q);
                    } else {
                        long r = qs9Var.r();
                        if (r != Long.MIN_VALUE && j <= r && (i = qs9Var.q) == 0 && z) {
                            qs9Var.I(i);
                        } else if (qs9Var.J(j, this.m0)) {
                            continue;
                        } else if (!zArr[i3] && this.T) {
                        }
                    }
                }
            }
            return j;
        }
        this.k0 = false;
        this.j0 = j;
        this.m0 = false;
        this.d0 = false;
        if (yy6Var.V()) {
            for (qs9 qs9Var2 : this.P) {
                qs9Var2.l();
            }
            yy6Var.r();
            return j;
        }
        yy6Var.d = null;
        for (qs9 qs9Var3 : this.P) {
            qs9Var3.G(false);
        }
        return j;
    }

    @Override // hv6
    public final void m(long j) {
        if (this.U) {
            return;
        }
        e();
        if (o()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.V.c;
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            this.P[i].k(j, zArr[i]);
        }
    }

    public final long n(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (i < this.P.length) {
            if (!z) {
                f8a f8aVar = this.V;
                f8aVar.getClass();
                i = ((boolean[]) f8aVar.c)[i] ? 0 : i + 1;
            }
            j = Math.max(j, this.P[i].s());
        }
        return j;
    }

    public final boolean o() {
        return this.j0 != -9223372036854775807L;
    }

    @Override // hv6
    public final long p() {
        if (!this.e0 && this.d0) {
            this.d0 = false;
            return this.i0;
        }
        if (!this.c0) {
            return -9223372036854775807L;
        }
        if (!this.m0 && j() <= this.l0) {
            return -9223372036854775807L;
        }
        this.c0 = false;
        return this.i0;
    }

    @Override // hv6
    public final void q(gv6 gv6Var, long j) {
        this.M = gv6Var;
        wo4 wo4Var = this.w;
        if (wo4Var == null) {
            this.I.e();
            B();
        } else {
            D1(0, 3).g(wo4Var);
            A(new vq5(-9223372036854775807L, new long[]{0}, new long[]{0}));
            J0();
            this.j0 = j;
        }
    }

    @Override // hv6
    public final m8f r() {
        e();
        return (m8f) this.V.a;
    }

    @Override // o7a
    public final boolean s(gc6 gc6Var) {
        if (this.m0) {
            return false;
        }
        yy6 yy6Var = this.y;
        if (yy6Var.S() || this.k0) {
            return false;
        }
        if ((this.S || this.w != null) && this.f0 == 0) {
            return false;
        }
        boolean e = this.I.e();
        if (yy6Var.V()) {
            return e;
        }
        B();
        return true;
    }

    @Override // o7a
    public final long t() {
        long j;
        boolean z;
        e();
        if (this.m0 || this.f0 == 0) {
            return Long.MIN_VALUE;
        }
        if (o()) {
            return this.j0;
        }
        if (this.T) {
            int length = this.P.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                f8a f8aVar = this.V;
                if (((boolean[]) f8aVar.b)[i] && ((boolean[]) f8aVar.c)[i]) {
                    qs9 qs9Var = this.P[i];
                    synchronized (qs9Var) {
                        z = qs9Var.z;
                    }
                    if (!z) {
                        j = Math.min(j, this.P[i].s());
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = n(false);
        }
        return j == Long.MIN_VALUE ? this.i0 : j;
    }

    @Override // o7a
    public final void u(long j) {
        boolean z;
        if (this.f0 <= 0 || o()) {
            return;
        }
        boolean z2 = false;
        if (this.a0 != Long.MIN_VALUE) {
            e();
            boolean z3 = true;
            int i = 0;
            while (true) {
                qs9[] qs9VarArr = this.P;
                if (i >= qs9VarArr.length) {
                    break;
                }
                f8a f8aVar = this.V;
                if (((boolean[]) f8aVar.c)[i] && (((boolean[]) f8aVar.b)[i] || !this.T)) {
                    qs9 qs9Var = qs9VarArr[i];
                    synchronized (qs9Var) {
                        z = qs9Var.x != -1;
                    }
                    z3 &= z;
                }
                i++;
            }
            z2 = z3;
        }
        if (z2) {
            this.m0 = true;
        }
    }

    @Override // ub6
    public final void v(xb6 xb6Var, long j, long j2, boolean z) {
        sx8 sx8Var = (sx8) xb6Var;
        wza wzaVar = sx8Var.c;
        rb6 rb6Var = new rb6(sx8Var.a, sx8Var.w, j);
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        this.d.getClass();
        this.e.y(sb6Var, 1, -1, null, 0, null, sx8Var.s, this.X);
        if (z) {
            return;
        }
        for (qs9 qs9Var : this.P) {
            qs9Var.G(false);
        }
        if (this.f0 > 0) {
            gv6 gv6Var = this.M;
            gv6Var.getClass();
            gv6Var.n(this);
        }
    }

    public final void w() {
        long j;
        if (this.n0 || this.S || !this.R || this.W == null) {
            return;
        }
        for (qs9 qs9Var : this.P) {
            if (qs9Var.y() == null) {
                return;
            }
        }
        this.I.d();
        int length = this.P.length;
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            char c = 1;
            if (i2 >= length) {
                break;
            }
            wo4 y = this.P[i2].y();
            y.getClass();
            int h = ch7.h(y.t);
            char c2 = h != 1 ? h != 2 ? h != 3 ? h != 4 ? (char) 0 : (char) 2 : (char) 1 : (char) 4 : (char) 3;
            if (i == 1) {
                c = 3;
            } else if (i == 2) {
                c = 4;
            } else if (i != 3) {
                c = i != 4 ? (char) 0 : (char) 2;
            }
            if (c2 > c) {
                i3 = i2;
                i = h;
            }
            i2++;
        }
        l8f[] l8fVarArr = new l8f[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (true) {
            j = this.x;
            if (i4 >= length) {
                break;
            }
            wo4 y2 = this.P[i4].y();
            y2.getClass();
            String str = y2.t;
            boolean i5 = ch7.i(str);
            boolean z = i5 || ch7.m(str);
            zArr[i4] = z;
            this.T |= z;
            this.U = j != -9223372036854775807L && length == 1 && ch7.k(str);
            cn5 cn5Var = this.N;
            if (cn5Var != null) {
                int i6 = cn5Var.a;
                if (i5 || this.Q[i4].b) {
                    tg7 tg7Var = y2.m;
                    tg7 tg7Var2 = tg7Var == null ? new tg7(cn5Var) : tg7Var.a(cn5Var);
                    vo4 a = y2.a();
                    a.l = tg7Var2;
                    y2 = new wo4(a);
                }
                if (i5 && y2.i == -1 && y2.j == -1 && i6 != -1) {
                    vo4 a2 = y2.a();
                    a2.i = i6;
                    y2 = new wo4(a2);
                }
            }
            int u = this.c.u(y2);
            vo4 a3 = y2.a();
            a3.W = u;
            wo4 wo4Var = new wo4(a3);
            if (i4 != i3) {
                vo4 a4 = wo4Var.a();
                a4.m = Integer.toString(i3);
                wo4Var = new wo4(a4);
            }
            l8fVarArr[i4] = new l8f(Integer.toString(i4), wo4Var);
            this.P[i4].K(this.a0);
            i4++;
        }
        m8f m8fVar = new m8f(l8fVarArr);
        f8a f8aVar = new f8a();
        f8aVar.a = m8fVar;
        f8aVar.b = zArr;
        int i7 = m8fVar.a;
        f8aVar.c = new boolean[i7];
        f8aVar.d = new boolean[i7];
        this.V = f8aVar;
        if (this.U && this.X == -9223372036854775807L) {
            this.X = j;
            this.W = new qx8(this, this.W);
        }
        this.h.v(this.X, this.W, this.Y);
        this.S = true;
        gv6 gv6Var = this.M;
        gv6Var.getClass();
        gv6Var.a(this);
    }

    public final void x(int i) {
        e();
        f8a f8aVar = this.V;
        boolean[] zArr = (boolean[]) f8aVar.d;
        if (zArr[i]) {
            return;
        }
        wo4 wo4Var = ((m8f) f8aVar.a).a(i).d[0];
        this.e.n(ch7.h(wo4Var.t), wo4Var, 0, null, this.i0);
        zArr[i] = true;
    }

    public final void y(int i) {
        e();
        if (this.k0) {
            if ((!this.T || ((boolean[]) this.V.b)[i]) && !this.P[i].A(false)) {
                this.j0 = 0L;
                this.k0 = false;
                this.c0 = true;
                this.i0 = 0L;
                this.l0 = 0;
                for (qs9 qs9Var : this.P) {
                    qs9Var.G(false);
                }
                gv6 gv6Var = this.M;
                gv6Var.getClass();
                gv6Var.n(this);
            }
        }
    }

    public final p8f z(ux8 ux8Var) {
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            if (ux8Var.equals(this.Q[i])) {
                return this.P[i];
            }
        }
        if (this.R) {
            dog.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + ux8Var.a + ") after finishing tracks.");
            return new gp3();
        }
        qs9 qs9Var = new qs9(this.n, this.c, this.f);
        rx8 rx8Var = new rx8(qs9Var);
        qs9Var.f = this;
        int i2 = length + 1;
        ux8[] ux8VarArr = (ux8[]) Arrays.copyOf(this.Q, i2);
        ux8VarArr[length] = ux8Var;
        String str = ojf.a;
        this.Q = ux8VarArr;
        qs9[] qs9VarArr = (qs9[]) Arrays.copyOf(this.P, i2);
        qs9VarArr[length] = qs9Var;
        this.P = qs9VarArr;
        rx8[] rx8VarArr = (rx8[]) Arrays.copyOf(this.O, i2);
        rx8VarArr[length] = rx8Var;
        this.O = rx8VarArr;
        return rx8Var;
    }
}
