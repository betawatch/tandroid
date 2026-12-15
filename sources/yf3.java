// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yf3 extends fg3 implements Comparable {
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
    public yf3(int i, sbc sbcVar, int i2, cg3 cg3Var, int i3, boolean z, wf3 wf3Var, int i4) {
        super(i, sbcVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] I;
        int i7;
        int i8;
        int i9;
        fs4 fs4Var;
        boolean z3;
        cg3 cg3Var2;
        boolean z4;
        zbc zbcVar;
        boolean z5;
        this.n = cg3Var;
        boolean z6 = cg3Var.z0;
        fi9 fi9Var = cg3Var.v;
        fi9 fi9Var2 = cg3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.E = false;
        this.h = hg3.h(this.d.d);
        this.r = a37.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = fi9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = hg3.g(this.d, (String) fi9Var2.get(i11), false);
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
        fs4 fs4Var2 = this.d;
        int i15 = fs4Var2.f;
        this.F = i15 == 0 || (i15 & 1) != 0;
        this.I = (fs4Var2.e & 1) != 0;
        String str = fs4Var2.t;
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
            int i16 = fs4Var2.N;
            this.J = i16;
            this.K = fs4Var2.P;
            int i17 = fs4Var2.k;
            this.L = i17;
            this.f = (i17 != -1 || i17 <= cg3Var.u) && (i16 == -1 || i16 <= cg3Var.t) && wf3Var.apply(fs4Var2);
            I = gmc.I();
            i7 = 0;
            while (true) {
                if (i7 >= I.length) {
                    i8 = hg3.g(this.d, I[i7], false);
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
                if (i9 < fi9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(fi9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.M = i5;
            this.N = (i3 & 384) != 128;
            this.O = (i3 & 64) != 64;
            fs4Var = this.d;
            z3 = this.f;
            cg3Var2 = this.n;
            z4 = cg3Var2.B0;
            zbcVar = cg3Var2.w;
            if (a37.c(i3, z4) && ((z3 || cg3Var2.y0) && (zbcVar.a != 2 || hg3.j(cg3Var2, i3, fs4Var)))) {
                b = (a37.c(i3, false) || !z3 || fs4Var.k == -1 || cg3Var2.G || cg3Var2.F || (!cg3Var2.C0 && z) || zbcVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.P = z2;
        int i162 = fs4Var2.N;
        this.J = i162;
        this.K = fs4Var2.P;
        int i172 = fs4Var2.k;
        this.L = i172;
        this.f = (i172 != -1 || i172 <= cg3Var.u) && (i162 == -1 || i162 <= cg3Var.t) && wf3Var.apply(fs4Var2);
        I = gmc.I();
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
            if (i9 < fi9Var.d) {
            }
            i9++;
        }
        this.M = i5;
        this.N = (i3 & 384) != 128;
        this.O = (i3 & 64) != 64;
        fs4Var = this.d;
        z3 = this.f;
        cg3Var2 = this.n;
        z4 = cg3Var2.B0;
        zbcVar = cg3Var2.w;
        if (a37.c(i3, z4)) {
            if (a37.c(i3, false)) {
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
        fs4 fs4Var = yf3Var.d;
        this.n.getClass();
        fs4 fs4Var2 = this.d;
        int i2 = fs4Var2.N;
        if (i2 == -1 || i2 != fs4Var.N) {
            return false;
        }
        return (this.E || ((str = fs4Var2.t) != null && TextUtils.equals(str, fs4Var.t))) && (i = fs4Var2.P) != -1 && i == fs4Var.P && this.N == yf3Var.N && this.O == yf3Var.O;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(yf3 yf3Var) {
        n28 n28Var;
        n28 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = hg3.l;
            n28Var = a;
        } else {
            n28 n28Var2 = hg3.l;
            n28Var = n28Var2;
            a = n28Var2.a();
        }
        boolean z3 = yf3Var.r;
        int i = yf3Var.L;
        as2 c = as2.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(yf3Var.w);
        ar7 ar7Var = ar7.c;
        as2 b = c.b(valueOf, valueOf2, ar7Var).a(this.s, yf3Var.s).a(this.x, yf3Var.x).b(Integer.valueOf(this.y), Integer.valueOf(yf3Var.y), ar7Var).c(this.I, yf3Var.I).c(this.F, yf3Var.F).b(Integer.valueOf(this.G), Integer.valueOf(yf3Var.G), ar7Var).a(this.H, yf3Var.H).c(z2, yf3Var.f).b(Integer.valueOf(this.M), Integer.valueOf(yf3Var.M), ar7Var);
        boolean z4 = this.n.F;
        int i2 = this.L;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), n28Var.a());
        }
        as2 b2 = b.c(this.N, yf3Var.N).c(this.O, yf3Var.O).c(this.P, yf3Var.P).b(Integer.valueOf(this.J), Integer.valueOf(yf3Var.J), a).b(Integer.valueOf(this.K), Integer.valueOf(yf3Var.K), a);
        if (Objects.equals(this.h, yf3Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
