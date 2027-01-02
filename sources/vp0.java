// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vp0 extends na {
    public final String c;
    public final yfb d;
    public dpc e;
    public boolean f;
    public final int g;

    public vp0(yfb yfbVar, boolean z, int i) {
        super(5, true);
        this.d = yfbVar;
        this.f = z;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        dpc dpcVar;
        boolean z = this.f;
        if (this == obj) {
            return true;
        }
        if (obj == null || vp0.class != obj.getClass()) {
            return false;
        }
        vp0 vp0Var = (vp0) obj;
        yfb yfbVar = vp0Var.d;
        boolean z2 = vp0Var.f;
        dpc dpcVar2 = this.e;
        if (dpcVar2 != null && (dpcVar = vp0Var.e) != null) {
            return dpcVar2.id == dpcVar.id && z == z2;
        }
        yfb yfbVar2 = this.d;
        if (yfbVar2 == null || yfbVar == null) {
            return true;
        }
        return yfbVar2.id.hashCode() == yfbVar.id.hashCode() && z == z2 && this.g == vp0Var.g;
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.d, this.e, Boolean.valueOf(this.f), Integer.valueOf(this.g));
    }

    public vp0(int i, String str) {
        super(i, false);
        this.c = str;
    }
}
