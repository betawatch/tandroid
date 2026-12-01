// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
