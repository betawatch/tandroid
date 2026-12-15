// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wsb {
    public final int a;
    public final int b;

    public wsb(int i, int i2) {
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
        if (obj == null || wsb.class != obj.getClass()) {
            return false;
        }
        wsb wsbVar = (wsb) obj;
        return this.b == wsbVar.b && this.a == wsbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
