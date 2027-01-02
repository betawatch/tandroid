// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y90 extends jz2 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final ja0 k;
    public final ea0 l;
    public final ba0 m;

    public y90(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, ja0 ja0Var, ea0 ea0Var, ba0 ba0Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = ja0Var;
        this.l = ea0Var;
        this.m = ba0Var;
    }

    public final x90 a() {
        x90 x90Var = new x90();
        x90Var.a = this.b;
        x90Var.b = this.c;
        x90Var.c = this.d;
        x90Var.d = this.e;
        x90Var.e = this.f;
        x90Var.f = this.g;
        x90Var.g = this.h;
        x90Var.h = this.i;
        x90Var.i = this.j;
        x90Var.j = this.k;
        x90Var.k = this.l;
        x90Var.l = this.m;
        x90Var.m = (byte) 1;
        return x90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jz2)) {
            return false;
        }
        y90 y90Var = (y90) ((jz2) obj);
        if (!this.b.equals(y90Var.b) || !this.c.equals(y90Var.c) || this.d != y90Var.d || !this.e.equals(y90Var.e)) {
            return false;
        }
        String str = y90Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = y90Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = y90Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(y90Var.i) || !this.j.equals(y90Var.j)) {
            return false;
        }
        ja0 ja0Var = y90Var.k;
        ja0 ja0Var2 = this.k;
        if (ja0Var2 == null) {
            if (ja0Var != null) {
                return false;
            }
        } else if (!ja0Var2.equals(ja0Var)) {
            return false;
        }
        ea0 ea0Var = y90Var.l;
        ea0 ea0Var2 = this.l;
        if (ea0Var2 == null) {
            if (ea0Var != null) {
                return false;
            }
        } else if (!ea0Var2.equals(ea0Var)) {
            return false;
        }
        ba0 ba0Var = y90Var.m;
        ba0 ba0Var2 = this.m;
        return ba0Var2 == null ? ba0Var == null : ba0Var2.equals(ba0Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        ja0 ja0Var = this.k;
        int hashCode5 = (hashCode4 ^ (ja0Var == null ? 0 : ja0Var.hashCode())) * 1000003;
        ea0 ea0Var = this.l;
        int hashCode6 = (hashCode5 ^ (ea0Var == null ? 0 : ea0Var.hashCode())) * 1000003;
        ba0 ba0Var = this.m;
        return hashCode6 ^ (ba0Var != null ? ba0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
