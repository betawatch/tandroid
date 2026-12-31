// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z90 extends j03 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final ka0 k;
    public final fa0 l;
    public final ca0 m;

    public z90(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, ka0 ka0Var, fa0 fa0Var, ca0 ca0Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = ka0Var;
        this.l = fa0Var;
        this.m = ca0Var;
    }

    public final y90 a() {
        y90 y90Var = new y90();
        y90Var.a = this.b;
        y90Var.b = this.c;
        y90Var.c = this.d;
        y90Var.d = this.e;
        y90Var.e = this.f;
        y90Var.f = this.g;
        y90Var.g = this.h;
        y90Var.h = this.i;
        y90Var.i = this.j;
        y90Var.j = this.k;
        y90Var.k = this.l;
        y90Var.l = this.m;
        y90Var.m = (byte) 1;
        return y90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j03)) {
            return false;
        }
        z90 z90Var = (z90) ((j03) obj);
        if (!this.b.equals(z90Var.b) || !this.c.equals(z90Var.c) || this.d != z90Var.d || !this.e.equals(z90Var.e)) {
            return false;
        }
        String str = z90Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = z90Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = z90Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(z90Var.i) || !this.j.equals(z90Var.j)) {
            return false;
        }
        ka0 ka0Var = z90Var.k;
        ka0 ka0Var2 = this.k;
        if (ka0Var2 == null) {
            if (ka0Var != null) {
                return false;
            }
        } else if (!ka0Var2.equals(ka0Var)) {
            return false;
        }
        fa0 fa0Var = z90Var.l;
        fa0 fa0Var2 = this.l;
        if (fa0Var2 == null) {
            if (fa0Var != null) {
                return false;
            }
        } else if (!fa0Var2.equals(fa0Var)) {
            return false;
        }
        ca0 ca0Var = z90Var.m;
        ca0 ca0Var2 = this.m;
        return ca0Var2 == null ? ca0Var == null : ca0Var2.equals(ca0Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        ka0 ka0Var = this.k;
        int hashCode5 = (hashCode4 ^ (ka0Var == null ? 0 : ka0Var.hashCode())) * 1000003;
        fa0 fa0Var = this.l;
        int hashCode6 = (hashCode5 ^ (fa0Var == null ? 0 : fa0Var.hashCode())) * 1000003;
        ca0 ca0Var = this.m;
        return hashCode6 ^ (ca0Var != null ? ca0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
