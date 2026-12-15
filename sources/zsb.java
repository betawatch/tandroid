// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zsb {
    public final int a;
    public final int b;

    public zsb(int i, int i2) {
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
        if (obj == null || zsb.class != obj.getClass()) {
            return false;
        }
        zsb zsbVar = (zsb) obj;
        return this.b == zsbVar.b && this.a == zsbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
