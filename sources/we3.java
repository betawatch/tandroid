// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class we3 {
    public final String a;
    public int b;
    public long c;
    public final n57 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ xe3 g;

    public we3(xe3 xe3Var, String str, int i, n57 n57Var) {
        this.g = xe3Var;
        this.a = str;
        this.b = i;
        this.c = n57Var == null ? -1L : n57Var.d;
        if (n57Var == null || !n57Var.c()) {
            return;
        }
        this.d = n57Var;
    }

    public final boolean a(ok okVar) {
        n57 n57Var = okVar.d;
        o0c o0cVar = okVar.b;
        if (n57Var == null) {
            return this.b != okVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (n57Var.d > j) {
            return true;
        }
        n57 n57Var2 = this.d;
        if (n57Var2 == null) {
            return false;
        }
        int i = n57Var2.b;
        int b = o0cVar.b(n57Var.a);
        int b2 = o0cVar.b(n57Var2.a);
        if (n57Var.d < n57Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!n57Var.c()) {
            int i2 = n57Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = n57Var.b;
        int i4 = n57Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > n57Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(o0c o0cVar, o0c o0cVar2) {
        n57 n57Var;
        int i = this.b;
        if (i < o0cVar.o()) {
            xe3 xe3Var = this.g;
            n0c n0cVar = xe3Var.a;
            o0cVar.n(i, n0cVar);
            for (int i2 = n0cVar.m; i2 <= n0cVar.n; i2++) {
                int b = o0cVar2.b(o0cVar.l(i2));
                if (b != -1) {
                    i = o0cVar2.f(b, xe3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((n57Var = this.d) == null || o0cVar2.b(n57Var.a) != -1);
    }
}
