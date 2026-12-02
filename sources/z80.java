// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class z80 extends y13 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final k90 k;
    public final f90 l;
    public final c90 m;

    public z80(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, k90 k90Var, f90 f90Var, c90 c90Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = k90Var;
        this.l = f90Var;
        this.m = c90Var;
    }

    public final y80 a() {
        y80 y80Var = new y80();
        y80Var.a = this.b;
        y80Var.b = this.c;
        y80Var.c = this.d;
        y80Var.d = this.e;
        y80Var.e = this.f;
        y80Var.f = this.g;
        y80Var.g = this.h;
        y80Var.h = this.i;
        y80Var.i = this.j;
        y80Var.j = this.k;
        y80Var.k = this.l;
        y80Var.l = this.m;
        y80Var.m = (byte) 1;
        return y80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y13)) {
            return false;
        }
        z80 z80Var = (z80) ((y13) obj);
        if (!this.b.equals(z80Var.b) || !this.c.equals(z80Var.c) || this.d != z80Var.d || !this.e.equals(z80Var.e)) {
            return false;
        }
        String str = z80Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = z80Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = z80Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(z80Var.i) || !this.j.equals(z80Var.j)) {
            return false;
        }
        k90 k90Var = z80Var.k;
        k90 k90Var2 = this.k;
        if (k90Var2 == null) {
            if (k90Var != null) {
                return false;
            }
        } else if (!k90Var2.equals(k90Var)) {
            return false;
        }
        f90 f90Var = z80Var.l;
        f90 f90Var2 = this.l;
        if (f90Var2 == null) {
            if (f90Var != null) {
                return false;
            }
        } else if (!f90Var2.equals(f90Var)) {
            return false;
        }
        c90 c90Var = z80Var.m;
        c90 c90Var2 = this.m;
        return c90Var2 == null ? c90Var == null : c90Var2.equals(c90Var);
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        k90 k90Var = this.k;
        int hashCode5 = (hashCode4 ^ (k90Var == null ? 0 : k90Var.hashCode())) * 1000003;
        f90 f90Var = this.l;
        int hashCode6 = (hashCode5 ^ (f90Var == null ? 0 : f90Var.hashCode())) * 1000003;
        c90 c90Var = this.m;
        return hashCode6 ^ (c90Var != null ? c90Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
