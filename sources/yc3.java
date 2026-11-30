// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yc3 {
    public final String a;
    public int b;
    public long c;
    public final a27 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ zc3 g;

    public yc3(zc3 zc3Var, String str, int i, a27 a27Var) {
        this.g = zc3Var;
        this.a = str;
        this.b = i;
        this.c = a27Var == null ? -1L : a27Var.d;
        if (a27Var == null || !a27Var.c()) {
            return;
        }
        this.d = a27Var;
    }

    public final boolean a(uj ujVar) {
        a27 a27Var = ujVar.d;
        xvb xvbVar = ujVar.b;
        if (a27Var == null) {
            return this.b != ujVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (a27Var.d > j) {
            return true;
        }
        a27 a27Var2 = this.d;
        if (a27Var2 == null) {
            return false;
        }
        int i = a27Var2.b;
        int b = xvbVar.b(a27Var.a);
        int b2 = xvbVar.b(a27Var2.a);
        if (a27Var.d < a27Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!a27Var.c()) {
            int i2 = a27Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = a27Var.b;
        int i4 = a27Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > a27Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(xvb xvbVar, xvb xvbVar2) {
        a27 a27Var;
        int i = this.b;
        if (i < xvbVar.o()) {
            zc3 zc3Var = this.g;
            wvb wvbVar = zc3Var.a;
            xvbVar.n(i, wvbVar);
            for (int i2 = wvbVar.m; i2 <= wvbVar.n; i2++) {
                int b = xvbVar2.b(xvbVar.l(i2));
                if (b != -1) {
                    i = xvbVar2.f(b, zc3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((a27Var = this.d) == null || xvbVar2.b(a27Var.a) != -1);
    }
}
