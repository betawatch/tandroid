// default package

import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zu5 implements Iterable {
    public static final zu5 d = new zu5(1, 0, 1);
    public final int a;
    public final int b;
    public final int c;

    public zu5(int i, int i2, int i3) {
        if (i3 == 0) {
            qf6.j("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            qf6.j("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i;
        this.b = h7i.a(i, i2, i3);
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zu5)) {
            return false;
        }
        if (isEmpty() && ((zu5) obj).isEmpty()) {
            return true;
        }
        zu5 zu5Var = (zu5) obj;
        return this.a == zu5Var.a && this.b == zu5Var.b;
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
        return new yu5(this.a, this.b, this.c);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
