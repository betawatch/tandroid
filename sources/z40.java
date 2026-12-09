// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z40 {
    public final ur4 a;
    public final yt5 b;
    public final o0c c;
    public final n57 d;

    public z40(uga ugaVar) {
        this.a = (ur4) ugaVar.b;
        this.b = (yt5) ugaVar.c;
        this.c = (o0c) ugaVar.d;
        this.d = (n57) ugaVar.e;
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
        yt5 yt5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (yt5Var == null ? 0 : yt5Var.hashCode())) * 31)) * 31;
        n57 n57Var = this.d;
        return hashCode2 + (n57Var != null ? n57Var.hashCode() : 0);
    }
}
