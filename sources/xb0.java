// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xb0 {
    public final yb0 a;
    public final ac0 b;
    public final zb0 c;

    public xb0(yb0 yb0Var, ac0 ac0Var, zb0 zb0Var) {
        this.a = yb0Var;
        this.b = ac0Var;
        this.c = zb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xb0)) {
            return false;
        }
        xb0 xb0Var = (xb0) obj;
        return this.a.equals(xb0Var.a) && this.b.equals(xb0Var.b) && this.c.equals(xb0Var.c);
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.a + ", osData=" + this.b + ", deviceData=" + this.c + "}";
    }
}
