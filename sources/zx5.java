// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zx5 extends gs5 {
    public final String b;
    public final String c;
    public final String d;

    public zx5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zx5.class != obj.getClass()) {
            return false;
        }
        zx5 zx5Var = (zx5) obj;
        return this.c.equals(zx5Var.c) && this.b.equals(zx5Var.b) && this.d.equals(zx5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + zu2.h(zu2.h(527, 31, this.b), 31, this.c);
    }

    @Override // gs5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
