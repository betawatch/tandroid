// default package

import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x26 implements Iterable {
    public static final x26 d = new x26(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public x26(int i, int i2, int i3) {
        if (i3 == 0) {
            nn6.k("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            nn6.k("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = xif.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x26)) {
            return false;
        }
        if (isEmpty() && ((x26) obj).isEmpty()) {
            return true;
        }
        x26 x26Var = (x26) obj;
        return this.a == x26Var.a && this.b == x26Var.b;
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
        return new w26(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
