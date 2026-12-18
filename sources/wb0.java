// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wb0 extends cq6 {
    public final long a;
    public final Integer b;
    public final u90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final zb0 h;
    public final nb0 i;

    public wb0(long j, Integer num, u90 u90Var, long j2, byte[] bArr, String str, long j3, zb0 zb0Var, nb0 nb0Var) {
        this.a = j;
        this.b = num;
        this.c = u90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = zb0Var;
        this.i = nb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cq6)) {
            return false;
        }
        cq6 cq6Var = (cq6) obj;
        wb0 wb0Var = (wb0) cq6Var;
        if (this.a != wb0Var.a) {
            return false;
        }
        Integer num = wb0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        u90 u90Var = wb0Var.c;
        u90 u90Var2 = this.c;
        if (u90Var2 == null) {
            if (u90Var != null) {
                return false;
            }
        } else if (!u90Var2.equals(u90Var)) {
            return false;
        }
        if (this.d != wb0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (cq6Var instanceof wb0 ? (wb0) cq6Var : wb0Var).e)) {
            return false;
        }
        String str = wb0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != wb0Var.g) {
            return false;
        }
        zb0 zb0Var = wb0Var.h;
        zb0 zb0Var2 = this.h;
        if (zb0Var2 == null) {
            if (zb0Var != null) {
                return false;
            }
        } else if (!zb0Var2.equals(zb0Var)) {
            return false;
        }
        nb0 nb0Var = wb0Var.i;
        nb0 nb0Var2 = this.i;
        return nb0Var2 == null ? nb0Var == null : nb0Var2.equals(nb0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        u90 u90Var = this.c;
        int hashCode2 = (hashCode ^ (u90Var == null ? 0 : u90Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        zb0 zb0Var = this.h;
        int hashCode5 = (i2 ^ (zb0Var == null ? 0 : zb0Var.hashCode())) * 1000003;
        nb0 nb0Var = this.i;
        return hashCode5 ^ (nb0Var != null ? nb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
