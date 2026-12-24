// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vf3 extends cg3 implements Comparable {
    public final boolean E;
    public final boolean F;
    public final int G;
    public final int H;
    public final boolean I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final byte e;
    public final boolean f;
    public final String h;
    public final zf3 n;
    public final boolean r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00e7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vf3(int i, sec secVar, int i2, zf3 zf3Var, int i3, boolean z, tf3 tf3Var, int i4) {
        super(i, secVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] I;
        int i7;
        int i8;
        int i9;
        is4 is4Var;
        boolean z3;
        zf3 zf3Var2;
        boolean z4;
        zec zecVar;
        boolean z5;
        this.n = zf3Var;
        boolean z6 = zf3Var.z0;
        gk9 gk9Var = zf3Var.v;
        gk9 gk9Var2 = zf3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.E = false;
        this.h = eg3.h(this.d.d);
        this.r = j47.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = gk9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = eg3.g(this.d, (String) gk9Var2.get(i11), false);
                if (i6 > 0) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        this.w = i11;
        this.s = i6;
        int i13 = this.d.f;
        int i14 = zf3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = eg3.f(this.d, zf3Var.r);
        is4 is4Var2 = this.d;
        int i15 = is4Var2.f;
        this.F = i15 == 0 || (i15 & 1) != 0;
        this.I = (is4Var2.e & 1) != 0;
        String str = is4Var2.t;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals("audio/eac3-joc")) {
                        z5 = false;
                        break;
                    }
                    z5 = -1;
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        z5 = true;
                        break;
                    }
                    z5 = -1;
                    break;
                case 1504698186:
                    if (str.equals("audio/iamf")) {
                        z5 = 2;
                        break;
                    }
                    z5 = -1;
                    break;
                default:
                    z5 = -1;
                    break;
            }
            switch (z5) {
                case false:
                case true:
                case true:
                    z2 = true;
                    break;
            }
            this.P = z2;
            int i16 = is4Var2.N;
            this.J = i16;
            this.K = is4Var2.P;
            int i17 = is4Var2.k;
            this.L = i17;
            this.f = (i17 != -1 || i17 <= zf3Var.u) && (i16 == -1 || i16 <= zf3Var.t) && tf3Var.apply(is4Var2);
            I = spc.I();
            i7 = 0;
            while (true) {
                if (i7 >= I.length) {
                    i8 = eg3.g(this.d, I[i7], false);
                    if (i8 <= 0) {
                        i7++;
                    }
                } else {
                    i8 = 0;
                    i7 = Integer.MAX_VALUE;
                }
            }
            this.G = i7;
            this.H = i8;
            i9 = 0;
            while (true) {
                if (i9 < gk9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(gk9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.M = i5;
            this.N = (i3 & 384) != 128;
            this.O = (i3 & 64) != 64;
            is4Var = this.d;
            z3 = this.f;
            zf3Var2 = this.n;
            z4 = zf3Var2.B0;
            zecVar = zf3Var2.w;
            if (j47.c(i3, z4) && ((z3 || zf3Var2.y0) && (zecVar.a != 2 || eg3.j(zf3Var2, i3, is4Var)))) {
                b = (j47.c(i3, false) || !z3 || is4Var.k == -1 || zf3Var2.G || zf3Var2.F || (!zf3Var2.C0 && z) || zecVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.P = z2;
        int i162 = is4Var2.N;
        this.J = i162;
        this.K = is4Var2.P;
        int i172 = is4Var2.k;
        this.L = i172;
        this.f = (i172 != -1 || i172 <= zf3Var.u) && (i162 == -1 || i162 <= zf3Var.t) && tf3Var.apply(is4Var2);
        I = spc.I();
        i7 = 0;
        while (true) {
            if (i7 >= I.length) {
            }
            i7++;
        }
        this.G = i7;
        this.H = i8;
        i9 = 0;
        while (true) {
            if (i9 < gk9Var.d) {
            }
            i9++;
        }
        this.M = i5;
        this.N = (i3 & 384) != 128;
        this.O = (i3 & 64) != 64;
        is4Var = this.d;
        z3 = this.f;
        zf3Var2 = this.n;
        z4 = zf3Var2.B0;
        zecVar = zf3Var2.w;
        if (j47.c(i3, z4)) {
            if (j47.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // cg3
    public final int a() {
        return this.e;
    }

    @Override // cg3
    public final boolean b(cg3 cg3Var) {
        int i;
        String str;
        vf3 vf3Var = (vf3) cg3Var;
        is4 is4Var = vf3Var.d;
        this.n.getClass();
        is4 is4Var2 = this.d;
        int i2 = is4Var2.N;
        if (i2 == -1 || i2 != is4Var.N) {
            return false;
        }
        return (this.E || ((str = is4Var2.t) != null && TextUtils.equals(str, is4Var.t))) && (i = is4Var2.P) != -1 && i == is4Var.P && this.N == vf3Var.N && this.O == vf3Var.O;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(vf3 vf3Var) {
        h48 h48Var;
        h48 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = eg3.l;
            h48Var = a;
        } else {
            h48 h48Var2 = eg3.l;
            h48Var = h48Var2;
            a = h48Var2.a();
        }
        boolean z3 = vf3Var.r;
        int i = vf3Var.L;
        yr2 c = yr2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(vf3Var.w);
        is7 is7Var = is7.c;
        yr2 b = c.b(valueOf, valueOf2, is7Var).a(this.s, vf3Var.s).a(this.x, vf3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(vf3Var.y), is7Var).c(this.I, vf3Var.I).c(this.F, vf3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(vf3Var.G), is7Var).a(this.H, vf3Var.H).c(z2, vf3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(vf3Var.M), is7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), h48Var.a());
        }
        yr2 b2 = b.c(this.N, vf3Var.N).c(this.O, vf3Var.O).c(this.P, vf3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(vf3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(vf3Var.K), a);
        if (Objects.equals(this.h, vf3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
