// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class va3 {
    public final eh9 a;
    public final boolean b;

    public va3(eh9 eh9Var, boolean z) {
        this.a = eh9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof va3) {
            va3 va3Var = (va3) obj;
            if (va3Var.a.equals(this.a) && va3Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
