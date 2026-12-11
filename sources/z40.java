// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z40 {
    public final sr4 a;
    public final xt5 b;
    public final j0c c;
    public final b57 d;

    public z40(mga mgaVar) {
        this.a = (sr4) mgaVar.b;
        this.b = (xt5) mgaVar.c;
        this.c = (j0c) mgaVar.d;
        this.d = (b57) mgaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z40)) {
            return false;
        }
        z40 z40Var = (z40) obj;
        return this.a.equals(z40Var.a) && Objects.equals(this.b, z40Var.b) && this.c.equals(z40Var.c) && Objects.equals(this.d, z40Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        xt5 xt5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (xt5Var == null ? 0 : xt5Var.hashCode())) * 31)) * 31;
        b57 b57Var = this.d;
        return hashCode2 + (b57Var != null ? b57Var.hashCode() : 0);
    }
}
