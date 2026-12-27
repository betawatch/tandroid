// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yh3 {
    public final String a;
    public int b;
    public long c;
    public final jc7 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ zh3 g;

    public yh3(zh3 zh3Var, String str, int i, jc7 jc7Var) {
        this.g = zh3Var;
        this.a = str;
        this.b = i;
        this.c = jc7Var == null ? -1L : jc7Var.d;
        if (jc7Var == null || !jc7Var.c()) {
            return;
        }
        this.d = jc7Var;
    }

    public final boolean a(nl nlVar) {
        jc7 jc7Var = nlVar.d;
        nud nudVar = nlVar.b;
        if (jc7Var == null) {
            return this.b != nlVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (jc7Var.d > j) {
            return true;
        }
        jc7 jc7Var2 = this.d;
        if (jc7Var2 == null) {
            return false;
        }
        int i = jc7Var2.b;
        int b = nudVar.b(jc7Var.a);
        int b2 = nudVar.b(jc7Var2.a);
        if (jc7Var.d < jc7Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!jc7Var.c()) {
            int i2 = jc7Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = jc7Var.b;
        int i4 = jc7Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > jc7Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(nud nudVar, nud nudVar2) {
        jc7 jc7Var;
        int i = this.b;
        if (i < nudVar.o()) {
            zh3 zh3Var = this.g;
            mud mudVar = zh3Var.a;
            nudVar.n(i, mudVar);
            for (int i2 = mudVar.m; i2 <= mudVar.n; i2++) {
                int b = nudVar2.b(nudVar.l(i2));
                if (b != -1) {
                    i = nudVar2.f(b, zh3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((jc7Var = this.d) == null || nudVar2.b(jc7Var.a) != -1);
    }
}
