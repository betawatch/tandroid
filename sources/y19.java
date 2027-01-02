// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y19 {
    public final Class a;
    public final Class b;

    public y19(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static y19 a(Class cls) {
        return new y19(x19.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y19.class != obj.getClass()) {
            return false;
        }
        y19 y19Var = (y19) obj;
        if (this.b.equals(y19Var.b)) {
            return this.a.equals(y19Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == x19.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
