// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zh3 {
    public final String a;
    public int b;
    public long c;
    public final xc7 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ ai3 g;

    public zh3(ai3 ai3Var, String str, int i, xc7 xc7Var) {
        this.g = ai3Var;
        this.a = str;
        this.b = i;
        this.c = xc7Var == null ? -1L : xc7Var.d;
        if (xc7Var == null || !xc7Var.c()) {
            return;
        }
        this.d = xc7Var;
    }

    public final boolean a(nl nlVar) {
        xc7 xc7Var = nlVar.d;
        awd awdVar = nlVar.b;
        if (xc7Var == null) {
            return this.b != nlVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (xc7Var.d > j) {
            return true;
        }
        xc7 xc7Var2 = this.d;
        if (xc7Var2 == null) {
            return false;
        }
        int i = xc7Var2.b;
        int b = awdVar.b(xc7Var.a);
        int b2 = awdVar.b(xc7Var2.a);
        if (xc7Var.d < xc7Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!xc7Var.c()) {
            int i2 = xc7Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = xc7Var.b;
        int i4 = xc7Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > xc7Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(awd awdVar, awd awdVar2) {
        xc7 xc7Var;
        int i = this.b;
        if (i < awdVar.o()) {
            ai3 ai3Var = this.g;
            zvd zvdVar = ai3Var.a;
            awdVar.n(i, zvdVar);
            for (int i2 = zvdVar.m; i2 <= zvdVar.n; i2++) {
                int b = awdVar2.b(awdVar.l(i2));
                if (b != -1) {
                    i = awdVar2.f(b, ai3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((xc7Var = this.d) == null || awdVar2.b(xc7Var.a) != -1);
    }
}
