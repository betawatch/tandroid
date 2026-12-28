// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xf3 extends eg3 implements Comparable {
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
    public final bg3 n;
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
    public xf3(int i, wwe wweVar, int i2, bg3 bg3Var, int i3, boolean z, vf3 vf3Var, int i4) {
        super(i, wweVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] K;
        int i7;
        int i8;
        int i9;
        dt4 dt4Var;
        boolean z3;
        bg3 bg3Var2;
        boolean z4;
        dxe dxeVar;
        boolean z5;
        this.n = bg3Var;
        boolean z6 = bg3Var.z0;
        oh9 oh9Var = bg3Var.v;
        oh9 oh9Var2 = bg3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.H = false;
        this.h = gg3.h(this.d.d);
        this.r = g59.c(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = oh9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = gg3.g(this.d, (String) oh9Var2.get(i11), false);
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
        int i14 = bg3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = gg3.f(this.d, bg3Var.r);
        dt4 dt4Var2 = this.d;
        int i15 = dt4Var2.f;
        this.I = i15 == 0 || (i15 & 1) != 0;
        this.L = (dt4Var2.e & 1) != 0;
        String str = dt4Var2.t;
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
            int i16 = dt4Var2.N;
            this.M = i16;
            this.N = dt4Var2.P;
            int i17 = dt4Var2.k;
            this.O = i17;
            this.f = (i17 != -1 || i17 <= bg3Var.u) && (i16 == -1 || i16 <= bg3Var.t) && vf3Var.apply(dt4Var2);
            K = t7f.K();
            i7 = 0;
            while (true) {
                if (i7 >= K.length) {
                    i8 = gg3.g(this.d, K[i7], false);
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
                if (i9 < oh9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(oh9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.P = i5;
            this.Q = (i3 & 384) != 128;
            this.R = (i3 & 64) != 64;
            dt4Var = this.d;
            z3 = this.f;
            bg3Var2 = this.n;
            z4 = bg3Var2.B0;
            dxeVar = bg3Var2.w;
            if (g59.c(i3, z4) && ((z3 || bg3Var2.y0) && (dxeVar.a != 2 || gg3.j(bg3Var2, i3, dt4Var)))) {
                b = (g59.c(i3, false) || !z3 || dt4Var.k == -1 || bg3Var2.G || bg3Var2.F || (!bg3Var2.C0 && z) || dxeVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.S = z2;
        int i162 = dt4Var2.N;
        this.M = i162;
        this.N = dt4Var2.P;
        int i172 = dt4Var2.k;
        this.O = i172;
        this.f = (i172 != -1 || i172 <= bg3Var.u) && (i162 == -1 || i162 <= bg3Var.t) && vf3Var.apply(dt4Var2);
        K = t7f.K();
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
            if (i9 < oh9Var.d) {
            }
            i9++;
        }
        this.P = i5;
        this.Q = (i3 & 384) != 128;
        this.R = (i3 & 64) != 64;
        dt4Var = this.d;
        z3 = this.f;
        bg3Var2 = this.n;
        z4 = bg3Var2.B0;
        dxeVar = bg3Var2.w;
        if (g59.c(i3, z4)) {
            if (g59.c(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // eg3
    public final int a() {
        return this.e;
    }

    @Override // eg3
    public final boolean b(eg3 eg3Var) {
        int i;
        String str;
        xf3 xf3Var = (xf3) eg3Var;
        dt4 dt4Var = xf3Var.d;
        this.n.getClass();
        dt4 dt4Var2 = this.d;
        int i2 = dt4Var2.N;
        if (i2 == -1 || i2 != dt4Var.N) {
            return false;
        }
        return (this.H || ((str = dt4Var2.t) != null && TextUtils.equals(str, dt4Var.t))) && (i = dt4Var2.P) != -1 && i == dt4Var.P && this.Q == xf3Var.Q && this.R == xf3Var.R;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(xf3 xf3Var) {
        z28 z28Var;
        z28 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = gg3.l;
            z28Var = a;
        } else {
            z28 z28Var2 = gg3.l;
            z28Var = z28Var2;
            a = z28Var2.a();
        }
        boolean z3 = xf3Var.r;
        int i = xf3Var.O;
        lr2 d = lr2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(xf3Var.w);
        lr7 lr7Var = lr7.c;
        lr2 c = d.c(valueOf, valueOf2, lr7Var).a(this.s, xf3Var.s).a(this.x, xf3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(xf3Var.y), lr7Var).d(this.L, xf3Var.L).d(this.I, xf3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(xf3Var.J), lr7Var).a(this.K, xf3Var.K).d(z2, xf3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(xf3Var.P), lr7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), z28Var.a());
        }
        lr2 c2 = c.d(this.Q, xf3Var.Q).d(this.R, xf3Var.R).d(this.S, xf3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(xf3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(xf3Var.N), a);
        if (Objects.equals(this.h, xf3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
