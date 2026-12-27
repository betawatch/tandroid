// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zg9 {
    public final Class a;
    public final Class b;

    public zg9(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static zg9 a(Class cls) {
        return new zg9(yg9.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zg9.class != obj.getClass()) {
            return false;
        }
        zg9 zg9Var = (zg9) obj;
        if (this.b.equals(zg9Var.b)) {
            return this.a.equals(zg9Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == yg9.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
