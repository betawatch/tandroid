// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wa0 extends a53 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final hb0 k;
    public final cb0 l;
    public final za0 m;

    public wa0(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, hb0 hb0Var, cb0 cb0Var, za0 za0Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = hb0Var;
        this.l = cb0Var;
        this.m = za0Var;
    }

    public final va0 a() {
        va0 va0Var = new va0();
        va0Var.a = this.b;
        va0Var.b = this.c;
        va0Var.c = this.d;
        va0Var.d = this.e;
        va0Var.e = this.f;
        va0Var.f = this.g;
        va0Var.g = this.h;
        va0Var.h = this.i;
        va0Var.i = this.j;
        va0Var.j = this.k;
        va0Var.k = this.l;
        va0Var.l = this.m;
        va0Var.m = (byte) 1;
        return va0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a53)) {
            return false;
        }
        wa0 wa0Var = (wa0) ((a53) obj);
        if (!this.b.equals(wa0Var.b) || !this.c.equals(wa0Var.c) || this.d != wa0Var.d || !this.e.equals(wa0Var.e)) {
            return false;
        }
        String str = wa0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = wa0Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = wa0Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(wa0Var.i) || !this.j.equals(wa0Var.j)) {
            return false;
        }
        hb0 hb0Var = wa0Var.k;
        hb0 hb0Var2 = this.k;
        if (hb0Var2 == null) {
            if (hb0Var != null) {
                return false;
            }
        } else if (!hb0Var2.equals(hb0Var)) {
            return false;
        }
        cb0 cb0Var = wa0Var.l;
        cb0 cb0Var2 = this.l;
        if (cb0Var2 == null) {
            if (cb0Var != null) {
                return false;
            }
        } else if (!cb0Var2.equals(cb0Var)) {
            return false;
        }
        za0 za0Var = wa0Var.m;
        za0 za0Var2 = this.m;
        return za0Var2 == null ? za0Var == null : za0Var2.equals(za0Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        hb0 hb0Var = this.k;
        int hashCode5 = (hashCode4 ^ (hb0Var == null ? 0 : hb0Var.hashCode())) * 1000003;
        cb0 cb0Var = this.l;
        int hashCode6 = (hashCode5 ^ (cb0Var == null ? 0 : cb0Var.hashCode())) * 1000003;
        za0 za0Var = this.m;
        return hashCode6 ^ (za0Var != null ? za0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
