// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
