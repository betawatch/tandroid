// default package

import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vw5 implements Iterable {
    public static final vw5 d = new vw5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public vw5(int i, int i2, int i3) {
        if (i3 == 0) {
            jh6.j("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            jh6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = e6f.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vw5)) {
            return false;
        }
        if (isEmpty() && ((vw5) obj).isEmpty()) {
            return true;
        }
        vw5 vw5Var = (vw5) obj;
        return this.a == vw5Var.a && this.b == vw5Var.b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    public final boolean isEmpty() {
        return this.a > this.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new uw5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
