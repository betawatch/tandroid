// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class za0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final ni2 f;

    /* JADX WARN: Multi-variable type inference failed */
    public za0(String str, String str2, String str3, String str4, int i, ni2 ni2Var) {
        if (str == null) {
            s5d.j("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            s5d.j("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            s5d.j("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            s5d.j("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = ni2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof za0) {
            za0 za0Var = (za0) obj;
            return this.a.equals(za0Var.a) && this.b.equals(za0Var.b) && this.c.equals(za0Var.c) && this.d.equals(za0Var.d) && this.e == za0Var.e && this.f == za0Var.f;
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
