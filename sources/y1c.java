// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y1c {
    public final int a;
    public final int b;

    public y1c(int i, int i2) {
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
        if (obj == null || y1c.class != obj.getClass()) {
            return false;
        }
        y1c y1cVar = (y1c) obj;
        return this.b == y1cVar.b && this.a == y1cVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
