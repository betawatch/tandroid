// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
