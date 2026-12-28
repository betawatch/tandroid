// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wl1 implements Iterable {
    public final char a;
    public final char b;

    static {
        new wl1((char) 1, (char) 0);
    }

    public wl1(char c, char c2) {
        this.a = c;
        this.b = (char) nvh.a(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wl1)) {
            return false;
        }
        char c = this.a;
        char c2 = this.b;
        if (uy5.d(c, c2) > 0) {
            wl1 wl1Var = (wl1) obj;
            if (uy5.d(wl1Var.a, wl1Var.b) > 0) {
                return true;
            }
        }
        wl1 wl1Var2 = (wl1) obj;
        return c == wl1Var2.a && c2 == wl1Var2.b;
    }

    public final int hashCode() {
        char c = this.a;
        char c2 = this.b;
        if (uy5.d(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new vl1(this.a, this.b);
    }

    public final String toString() {
        return this.a + ".." + this.b;
    }
}
