// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class z29 {
    public final Class a;
    public final Class b;

    public z29(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static z29 a(Class cls) {
        return new z29(y29.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z29.class != obj.getClass()) {
            return false;
        }
        z29 z29Var = (z29) obj;
        if (this.b.equals(z29Var.b)) {
            return this.a.equals(z29Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == y29.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
