// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yb0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final vj2 f;

    /* JADX WARN: Multi-variable type inference failed */
    public yb0(String str, String str2, String str3, String str4, int i, vj2 vj2Var) {
        if (str == null) {
            xad.f("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            xad.f("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            xad.f("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            xad.f("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = vj2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yb0) {
            yb0 yb0Var = (yb0) obj;
            return this.a.equals(yb0Var.a) && this.b.equals(yb0Var.b) && this.c.equals(yb0Var.c) && this.d.equals(yb0Var.d) && this.e == yb0Var.e && this.f == yb0Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + ((int) this.e) + ", developmentPlatformProvider=" + this.f + "}";
    }
}
