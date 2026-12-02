// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xnb {
    public final int a;
    public final int b;

    public xnb(int i, int i2) {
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
        if (obj == null || xnb.class != obj.getClass()) {
            return false;
        }
        xnb xnbVar = (xnb) obj;
        return this.b == xnbVar.b && this.a == xnbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
