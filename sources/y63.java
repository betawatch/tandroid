// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class y63 {
    public final c59 a;
    public final boolean b;

    public y63(c59 c59Var, boolean z) {
        this.a = c59Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y63) {
            y63 y63Var = (y63) obj;
            if (y63Var.a.equals(this.a) && y63Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
