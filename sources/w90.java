// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w90 extends x33 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final ha0 k;
    public final ca0 l;
    public final z90 m;

    public w90(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, ha0 ha0Var, ca0 ca0Var, z90 z90Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = ha0Var;
        this.l = ca0Var;
        this.m = z90Var;
    }

    public final v90 a() {
        v90 v90Var = new v90();
        v90Var.a = this.b;
        v90Var.b = this.c;
        v90Var.c = this.d;
        v90Var.d = this.e;
        v90Var.e = this.f;
        v90Var.f = this.g;
        v90Var.g = this.h;
        v90Var.h = this.i;
        v90Var.i = this.j;
        v90Var.j = this.k;
        v90Var.k = this.l;
        v90Var.l = this.m;
        v90Var.m = (byte) 1;
        return v90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x33)) {
            return false;
        }
        w90 w90Var = (w90) ((x33) obj);
        if (!this.b.equals(w90Var.b) || !this.c.equals(w90Var.c) || this.d != w90Var.d || !this.e.equals(w90Var.e)) {
            return false;
        }
        String str = w90Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = w90Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = w90Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(w90Var.i) || !this.j.equals(w90Var.j)) {
            return false;
        }
        ha0 ha0Var = w90Var.k;
        ha0 ha0Var2 = this.k;
        if (ha0Var2 == null) {
            if (ha0Var != null) {
                return false;
            }
        } else if (!ha0Var2.equals(ha0Var)) {
            return false;
        }
        ca0 ca0Var = w90Var.l;
        ca0 ca0Var2 = this.l;
        if (ca0Var2 == null) {
            if (ca0Var != null) {
                return false;
            }
        } else if (!ca0Var2.equals(ca0Var)) {
            return false;
        }
        z90 z90Var = w90Var.m;
        z90 z90Var2 = this.m;
        return z90Var2 == null ? z90Var == null : z90Var2.equals(z90Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        ha0 ha0Var = this.k;
        int hashCode5 = (hashCode4 ^ (ha0Var == null ? 0 : ha0Var.hashCode())) * 1000003;
        ca0 ca0Var = this.l;
        int hashCode6 = (hashCode5 ^ (ca0Var == null ? 0 : ca0Var.hashCode())) * 1000003;
        z90 z90Var = this.m;
        return hashCode6 ^ (z90Var != null ? z90Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
