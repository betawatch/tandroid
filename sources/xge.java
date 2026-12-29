// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xge {
    public final int a;
    public final int b;

    public xge(int i, int i2) {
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
        if (obj == null || xge.class != obj.getClass()) {
            return false;
        }
        xge xgeVar = (xge) obj;
        return this.b == xgeVar.b && this.a == xgeVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
