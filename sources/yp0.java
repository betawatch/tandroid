// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yp0 extends na {
    public final String c;
    public final glb d;
    public upc e;
    public boolean f;
    public final int g;

    public yp0(glb glbVar, boolean z, int i) {
        super(5, true);
        this.d = glbVar;
        this.f = z;
        this.g = i;
    }

    public final boolean equals(Object obj) {
        upc upcVar;
        boolean z = this.f;
        if (this == obj) {
            return true;
        }
        if (obj == null || yp0.class != obj.getClass()) {
            return false;
        }
        yp0 yp0Var = (yp0) obj;
        glb glbVar = yp0Var.d;
        boolean z2 = yp0Var.f;
        upc upcVar2 = this.e;
        if (upcVar2 != null && (upcVar = yp0Var.e) != null) {
            return upcVar2.id == upcVar.id && z == z2;
        }
        glb glbVar2 = this.d;
        if (glbVar2 == null || glbVar == null) {
            return true;
        }
        return glbVar2.id.hashCode() == glbVar.id.hashCode() && z == z2 && this.g == yp0Var.g;
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.d, this.e, Boolean.valueOf(this.f), Integer.valueOf(this.g));
    }

    public yp0(int i, String str) {
        super(i, false);
        this.c = str;
    }
}
