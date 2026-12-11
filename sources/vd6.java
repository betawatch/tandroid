// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vd6 {
    public final Object a;
    public w41 b = new w41();
    public boolean c;
    public boolean d;

    public vd6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vd6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((vd6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
