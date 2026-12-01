// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xv1 {
    public jr1 a;
    public int b;
    public long c;
    public int d;
    public boolean e;

    public final boolean a(a87 a87Var) {
        if (a87Var == null) {
            return false;
        }
        if (a87Var.e1() != this.b) {
            return this.c != 0 && a87Var.c1() == this.c;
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
