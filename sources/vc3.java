// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vc3 {
    public final String a;
    public int b;
    public long c;
    public final z07 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ wc3 g;

    public vc3(wc3 wc3Var, String str, int i, z07 z07Var) {
        this.g = wc3Var;
        this.a = str;
        this.b = i;
        this.c = z07Var == null ? -1L : z07Var.d;
        if (z07Var == null || !z07Var.c()) {
            return;
        }
        this.d = z07Var;
    }

    public final boolean a(tj tjVar) {
        z07 z07Var = tjVar.d;
        qub qubVar = tjVar.b;
        if (z07Var == null) {
            return this.b != tjVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (z07Var.d > j) {
            return true;
        }
        z07 z07Var2 = this.d;
        if (z07Var2 == null) {
            return false;
        }
        int i = z07Var2.b;
        int b = qubVar.b(z07Var.a);
        int b2 = qubVar.b(z07Var2.a);
        if (z07Var.d < z07Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!z07Var.c()) {
            int i2 = z07Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = z07Var.b;
        int i4 = z07Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > z07Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(qub qubVar, qub qubVar2) {
        z07 z07Var;
        int i = this.b;
        if (i < qubVar.o()) {
            wc3 wc3Var = this.g;
            pub pubVar = wc3Var.a;
            qubVar.n(i, pubVar);
            for (int i2 = pubVar.m; i2 <= pubVar.n; i2++) {
                int b = qubVar2.b(qubVar.l(i2));
                if (b != -1) {
                    i = qubVar2.f(b, wc3Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((z07Var = this.d) == null || qubVar2.b(z07Var.a) != -1);
    }
}
