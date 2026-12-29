// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yf3 extends fg3 implements Comparable {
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
    public final cg3 n;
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
    public yf3(int i, a0f a0fVar, int i2, cg3 cg3Var, int i3, boolean z, wf3 wf3Var, int i4) {
        super(i, a0fVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] K;
        int i7;
        int i8;
        int i9;
        et4 et4Var;
        boolean z3;
        cg3 cg3Var2;
        boolean z4;
        h0f h0fVar;
        boolean z5;
        this.n = cg3Var;
        boolean z6 = cg3Var.z0;
        gj9 gj9Var = cg3Var.v;
        gj9 gj9Var2 = cg3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.H = false;
        this.h = hg3.h(this.d.d);
        this.r = y69.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = gj9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = hg3.g(this.d, (String) gj9Var2.get(i11), false);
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
        int i14 = cg3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = hg3.f(this.d, cg3Var.r);
        et4 et4Var2 = this.d;
        int i15 = et4Var2.f;
        this.I = i15 == 0 || (i15 & 1) != 0;
        this.L = (et4Var2.e & 1) != 0;
        String str = et4Var2.t;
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
            int i16 = et4Var2.N;
            this.M = i16;
            this.N = et4Var2.P;
            int i17 = et4Var2.k;
            this.O = i17;
            this.f = (i17 != -1 || i17 <= cg3Var.u) && (i16 == -1 || i16 <= cg3Var.t) && wf3Var.apply(et4Var2);
            K = lbf.K();
            i7 = 0;
            while (true) {
                if (i7 >= K.length) {
                    i8 = hg3.g(this.d, K[i7], false);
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
                if (i9 < gj9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(gj9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.P = i5;
            this.Q = (i3 & 384) != 128;
            this.R = (i3 & 64) != 64;
            et4Var = this.d;
            z3 = this.f;
            cg3Var2 = this.n;
            z4 = cg3Var2.B0;
            h0fVar = cg3Var2.w;
            if (y69.c(i3, z4) && ((z3 || cg3Var2.y0) && (h0fVar.a != 2 || hg3.j(cg3Var2, i3, et4Var)))) {
                b = (y69.c(i3, false) || !z3 || et4Var.k == -1 || cg3Var2.G || cg3Var2.F || (!cg3Var2.C0 && z) || h0fVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.S = z2;
        int i162 = et4Var2.N;
        this.M = i162;
        this.N = et4Var2.P;
        int i172 = et4Var2.k;
        this.O = i172;
        this.f = (i172 != -1 || i172 <= cg3Var.u) && (i162 == -1 || i162 <= cg3Var.t) && wf3Var.apply(et4Var2);
        K = lbf.K();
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
            if (i9 < gj9Var.d) {
            }
            i9++;
        }
        this.P = i5;
        this.Q = (i3 & 384) != 128;
        this.R = (i3 & 64) != 64;
        et4Var = this.d;
        z3 = this.f;
        cg3Var2 = this.n;
        z4 = cg3Var2.B0;
        h0fVar = cg3Var2.w;
        if (y69.c(i3, z4)) {
            if (y69.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // fg3
    public final int a() {
        return this.e;
    }

    @Override // fg3
    public final boolean b(fg3 fg3Var) {
        int i;
        String str;
        yf3 yf3Var = (yf3) fg3Var;
        et4 et4Var = yf3Var.d;
        this.n.getClass();
        et4 et4Var2 = this.d;
        int i2 = et4Var2.N;
        if (i2 == -1 || i2 != et4Var.N) {
            return false;
        }
        return (this.H || ((str = et4Var2.t) != null && TextUtils.equals(str, et4Var.t))) && (i = et4Var2.P) != -1 && i == et4Var.P && this.Q == yf3Var.Q && this.R == yf3Var.R;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(yf3 yf3Var) {
        q48 q48Var;
        q48 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = hg3.l;
            q48Var = a;
        } else {
            q48 q48Var2 = hg3.l;
            q48Var = q48Var2;
            a = q48Var2.a();
        }
        boolean z3 = yf3Var.r;
        int i = yf3Var.O;
        mr2 d = mr2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(yf3Var.w);
        qs7 qs7Var = qs7.c;
        mr2 c = d.c(valueOf, valueOf2, qs7Var).a(this.s, yf3Var.s).a(this.x, yf3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(yf3Var.y), qs7Var).d(this.L, yf3Var.L).d(this.I, yf3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(yf3Var.J), qs7Var).a(this.K, yf3Var.K).d(z2, yf3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(yf3Var.P), qs7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), q48Var.a());
        }
        mr2 c2 = c.d(this.Q, yf3Var.Q).d(this.R, yf3Var.R).d(this.S, yf3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(yf3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(yf3Var.N), a);
        if (Objects.equals(this.h, yf3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
