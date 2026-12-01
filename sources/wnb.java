// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wnb {
    public final int a;
    public final int b;

    public wnb(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wnb.class != obj.getClass()) {
            return false;
        }
        wnb wnbVar = (wnb) obj;
        return this.b == wnbVar.b && this.a == wnbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
