// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wh3 extends di3 implements Comparable {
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
    public final ai3 n;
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
    public wh3(int i, nkc nkcVar, int i2, ai3 ai3Var, int i3, boolean z, uh3 uh3Var, int i4) {
        super(i, nkcVar, i2);
        int i5;
        int i6;
        boolean z2;
        String[] K;
        int i7;
        int i8;
        int i9;
        ew4 ew4Var;
        boolean z3;
        ai3 ai3Var2;
        boolean z4;
        ukc ukcVar;
        boolean z5;
        this.n = ai3Var;
        boolean z6 = ai3Var.z0;
        hp9 hp9Var = ai3Var.v;
        hp9 hp9Var2 = ai3Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.H = false;
        this.h = fi3.h(this.d.d);
        this.r = le9.d(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = hp9Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = fi3.g(this.d, (String) hp9Var2.get(i11), false);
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
        int i14 = ai3Var.s;
        this.x = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.y = fi3.f(this.d, ai3Var.r);
        ew4 ew4Var2 = this.d;
        int i15 = ew4Var2.f;
        this.I = i15 == 0 || (i15 & 1) != 0;
        this.L = (ew4Var2.e & 1) != 0;
        String str = ew4Var2.t;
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
            int i16 = ew4Var2.N;
            this.M = i16;
            this.N = ew4Var2.P;
            int i17 = ew4Var2.k;
            this.O = i17;
            this.f = (i17 != -1 || i17 <= ai3Var.u) && (i16 == -1 || i16 <= ai3Var.t) && uh3Var.apply(ew4Var2);
            K = ovc.K();
            i7 = 0;
            while (true) {
                if (i7 >= K.length) {
                    i8 = fi3.g(this.d, K[i7], false);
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
                if (i9 < hp9Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(hp9Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                    }
                }
            }
            this.P = i5;
            this.Q = (i3 & 384) != 128;
            this.R = (i3 & 64) != 64;
            ew4Var = this.d;
            z3 = this.f;
            ai3Var2 = this.n;
            z4 = ai3Var2.B0;
            ukcVar = ai3Var2.w;
            if (le9.d(i3, z4) && ((z3 || ai3Var2.y0) && (ukcVar.a != 2 || fi3.j(ai3Var2, i3, ew4Var)))) {
                b = (le9.d(i3, false) || !z3 || ew4Var.k == -1 || ai3Var2.G || ai3Var2.F || (!ai3Var2.C0 && z) || ukcVar.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.S = z2;
        int i162 = ew4Var2.N;
        this.M = i162;
        this.N = ew4Var2.P;
        int i172 = ew4Var2.k;
        this.O = i172;
        this.f = (i172 != -1 || i172 <= ai3Var.u) && (i162 == -1 || i162 <= ai3Var.t) && uh3Var.apply(ew4Var2);
        K = ovc.K();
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
            if (i9 < hp9Var.d) {
            }
            i9++;
        }
        this.P = i5;
        this.Q = (i3 & 384) != 128;
        this.R = (i3 & 64) != 64;
        ew4Var = this.d;
        z3 = this.f;
        ai3Var2 = this.n;
        z4 = ai3Var2.B0;
        ukcVar = ai3Var2.w;
        if (le9.d(i3, z4)) {
            if (le9.d(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // di3
    public final int a() {
        return this.e;
    }

    @Override // di3
    public final boolean b(di3 di3Var) {
        int i;
        String str;
        wh3 wh3Var = (wh3) di3Var;
        ew4 ew4Var = wh3Var.d;
        this.n.getClass();
        ew4 ew4Var2 = this.d;
        int i2 = ew4Var2.N;
        if (i2 == -1 || i2 != ew4Var.N) {
            return false;
        }
        return (this.H || ((str = ew4Var2.t) != null && TextUtils.equals(str, ew4Var.t))) && (i = ew4Var2.P) != -1 && i == ew4Var.P && this.Q == wh3Var.Q && this.R == wh3Var.R;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(wh3 wh3Var) {
        f98 f98Var;
        f98 a;
        boolean z = this.r;
        boolean z2 = this.f;
        if (z2 && z) {
            a = fi3.l;
            f98Var = a;
        } else {
            f98 f98Var2 = fi3.l;
            f98Var = f98Var2;
            a = f98Var2.a();
        }
        boolean z3 = wh3Var.r;
        int i = wh3Var.O;
        ft2 d = ft2.a.d(z, z3);
        Integer valueOf = Integer.valueOf(this.w);
        Integer valueOf2 = Integer.valueOf(wh3Var.w);
        jx7 jx7Var = jx7.c;
        ft2 c = d.c(valueOf, valueOf2, jx7Var).a(this.s, wh3Var.s).a(this.x, wh3Var.x).c(Integer.valueOf(this.y), Integer.valueOf(wh3Var.y), jx7Var).d(this.L, wh3Var.L).d(this.I, wh3Var.I).c(Integer.valueOf(this.J), Integer.valueOf(wh3Var.J), jx7Var).a(this.K, wh3Var.K).d(z2, wh3Var.f).c(Integer.valueOf(this.P), Integer.valueOf(wh3Var.P), jx7Var);
        boolean z4 = this.n.F;
        int i2 = this.O;
        if (z4) {
            c = c.c(Integer.valueOf(i2), Integer.valueOf(i), f98Var.a());
        }
        ft2 c2 = c.d(this.Q, wh3Var.Q).d(this.R, wh3Var.R).d(this.S, wh3Var.S).c(Integer.valueOf(this.M), Integer.valueOf(wh3Var.M), a).c(Integer.valueOf(this.N), Integer.valueOf(wh3Var.N), a);
        if (Objects.equals(this.h, wh3Var.h)) {
            c2 = c2.c(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return c2.f();
    }
}
