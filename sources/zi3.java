// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zi3 extends gj3 implements Comparable {
    public final boolean H;
    public final boolean I;
    public final int J;
    public final int K;
    public final boolean L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public final byte e;
    public final boolean f;
    public final String h;
    public final dj3 n;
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
    public zi3(int i, hlc hlcVar, int i2, dj3 dj3Var, int i3, boolean z, xi3 xi3Var, int i4) {
        super(i, hlcVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] K;
        int i7;
        int i8;
        int i9;
        gx4 gx4Var;
        boolean z3;
        dj3 dj3Var2;
        boolean z4;
        olc olcVar;
        boolean z5;
        this.n = dj3Var;
        boolean z6 = dj3Var.z0;
        zp9 zp9Var = dj3Var.v;
        zp9 zp9Var2 = dj3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.H = false;
        this.h = ij3.h(this.d.d);
        this.r = hd9.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = zp9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = ij3.g(this.d, (String) zp9Var2.get(i11), false);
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
        int i14 = dj3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = ij3.f(this.d, dj3Var.r);
        gx4 gx4Var2 = this.d;
        int i15 = gx4Var2.f;
        this.I = i15 == 0 || (i15 & 1) != 0;
        this.L = (gx4Var2.e & 1) != 0;
        String str = gx4Var2.t;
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
            this.S = z2;
            int i16 = gx4Var2.N;
            this.M = i16;
            this.N = gx4Var2.P;
            int i17 = gx4Var2.k;
            this.O = i17;
            this.f = (i17 != -1 || i17 <= dj3Var.u) && (i16 == -1 || i16 <= dj3Var.t) && xi3Var.apply(gx4Var2);
            K = swc.K();
            i7 = 0;
            while (true) {
                if (i7 >= K.length) {
                    i8 = ij3.g(this.d, K[i7], false);
                    if (i8 <= 0) {
                        i7++;
                    }
                } else {
                    i8 = 0;
                    i7 = Integer.MAX_VALUE;
                }
            }
            this.J = i7;
            this.K = i8;
            i9 = 0;
            while (true) {
                if (i9 < zp9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(zp9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.P = i5;
            this.Q = (i3 & 384) != 128;
            this.R = (i3 & 64) != 64;
            gx4Var = this.d;
            z3 = this.f;
            dj3Var2 = this.n;
            z4 = dj3Var2.B0;
            olcVar = dj3Var2.w;
            if (hd9.c(i3, z4) && ((z3 || dj3Var2.y0) && (olcVar.a != 2 || ij3.j(dj3Var2, i3, gx4Var)))) {
                b = (hd9.c(i3, false) || !z3 || gx4Var.k == -1 || dj3Var2.G || dj3Var2.F || (!dj3Var2.C0 && z) || olcVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.S = z2;
        int i162 = gx4Var2.N;
        this.M = i162;
        this.N = gx4Var2.P;
        int i172 = gx4Var2.k;
        this.O = i172;
        this.f = (i172 != -1 || i172 <= dj3Var.u) && (i162 == -1 || i162 <= dj3Var.t) && xi3Var.apply(gx4Var2);
        K = swc.K();
        i7 = 0;
        while (true) {
            if (i7 >= K.length) {
            }
            i7++;
        }
        this.J = i7;
        this.K = i8;
        i9 = 0;
        while (true) {
            if (i9 < zp9Var.d) {
            }
            i9++;
        }
        this.P = i5;
        this.Q = (i3 & 384) != 128;
        this.R = (i3 & 64) != 64;
        gx4Var = this.d;
        z3 = this.f;
        dj3Var2 = this.n;
        z4 = dj3Var2.B0;
        olcVar = dj3Var2.w;
        if (hd9.c(i3, z4)) {
            if (hd9.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // gj3
    public final int a() {
        return this.e;
    }

    @Override // gj3
    public final boolean b(gj3 gj3Var) {
        int i;
        String str;
        zi3 zi3Var = (zi3) gj3Var;
        gx4 gx4Var = zi3Var.d;
        this.n.getClass();
        gx4 gx4Var2 = this.d;
        int i2 = gx4Var2.N;
        if (i2 == -1 || i2 != gx4Var.N) {
            return false;
        }
        return (this.H || ((str = gx4Var2.t) != null && TextUtils.equals(str, gx4Var.t))) && (i = gx4Var2.P) != -1 && i == gx4Var.P && this.Q == zi3Var.Q && this.R == zi3Var.R;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zi3 zi3Var) {
        x98 x98Var;
        x98 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = ij3.l;
            x98Var = a;
        } else {
            x98 x98Var2 = ij3.l;
            x98Var = x98Var2;
            a = x98Var2.a();
        }
        boolean z3 = zi3Var.r;
        int i = zi3Var.O;
        gu2 d = gu2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(zi3Var.w);
        gy7 gy7Var = gy7.c;
        gu2 c = d.c(valueOf, valueOf2, gy7Var).a(this.s, zi3Var.s).a(this.x, zi3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(zi3Var.y), gy7Var).d(this.L, zi3Var.L).d(this.I, zi3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(zi3Var.J), gy7Var).a(this.K, zi3Var.K).d(z2, zi3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(zi3Var.P), gy7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), x98Var.a());
        }
        gu2 c2 = c.d(this.Q, zi3Var.Q).d(this.R, zi3Var.R).d(this.S, zi3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(zi3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(zi3Var.N), a);
        if (Objects.equals(this.h, zi3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
