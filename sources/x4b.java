// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x4b {
    public static final x4b c = new x4b(-1, -1);
    public final int a;
    public final int b;

    static {
        new x4b(0, 0);
        String str = ufe.a;
    }

    public x4b(int i, int i2) {
        v2h.f((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof x4b) {
            x4b x4bVar = (x4b) obj;
            if (this.a == x4bVar.a && this.b == x4bVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return this.b ^ ((i << 16) | (i >>> 16));
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
