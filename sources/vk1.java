// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vk1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new vk1((char) 1, (char) 0);
    }

    public vk1(char c, char c2) {
        this.a = c;
        this.b = (char) d2f.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vk1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (vu5.b(c, c2) > 0) {
            vk1 vk1Var = (vk1) obj;
            if (vu5.b(vk1Var.a, vk1Var.b) > 0) {
                return true;
            }
        }
        vk1 vk1Var2 = (vk1) obj;
        return c == vk1Var2.a && c2 == vk1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (vu5.b(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new uk1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
