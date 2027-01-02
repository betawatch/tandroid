// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z43 {
    public final y19 a;
    public final boolean b;

    public z43(y19 y19Var, boolean z) {
        this.a = y19Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z43) {
            z43 z43Var = (z43) obj;
            if (z43Var.a.equals(this.a) && z43Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
