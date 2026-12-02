// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xv1 {
    public jr1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(z77 z77Var) {
        if (z77Var == null) {
            return false;
        }
        if (z77Var.e1() != this.b) {
            return this.c != 0 && z77Var.c1() == this.c;
        }
        return true;
    }

    public final boolean b(int i, long j) {
        if (this.b == i && this.c == j) {
            return false;
        }
        this.b = i;
        this.c = j;
        if (i != 0) {
            return true;
        }
        this.e = false;
        return true;
    }
}
