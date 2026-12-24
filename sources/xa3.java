// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xa3 {
    public final ei9 a;
    public final boolean b;

    public xa3(ei9 ei9Var, boolean z) {
        this.a = ei9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xa3) {
            xa3 xa3Var = (xa3) obj;
            if (xa3Var.a.equals(this.a) && xa3Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
