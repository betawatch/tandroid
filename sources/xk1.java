// default package

import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xk1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new xk1((char) 1, (char) 0);
    }

    public xk1(char c, char c2) {
        this.a = c;
        this.b = (char) k7i.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xk1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (mt5.b(c, c2) > 0) {
            xk1 xk1Var = (xk1) obj;
            if (mt5.b(xk1Var.a, xk1Var.b) > 0) {
                return true;
            }
        }
        xk1 xk1Var2 = (xk1) obj;
        return c == xk1Var2.a && c2 == xk1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (mt5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new wk1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
