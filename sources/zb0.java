// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zb0 extends bi6 {
    public final long a;
    public final Integer b;
    public final x90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final cc0 h;
    public final qb0 i;

    public zb0(long j, Integer num, x90 x90Var, long j2, byte[] bArr, String str, long j3, cc0 cc0Var, qb0 qb0Var) {
        this.a = j;
        this.b = num;
        this.c = x90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = cc0Var;
        this.i = qb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bi6)) {
            return false;
        }
        bi6 bi6Var = (bi6) obj;
        zb0 zb0Var = (zb0) bi6Var;
        if (this.a != zb0Var.a) {
            return false;
        }
        Integer num = zb0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        x90 x90Var = zb0Var.c;
        x90 x90Var2 = this.c;
        if (x90Var2 == null) {
            if (x90Var != null) {
                return false;
            }
        } else if (!x90Var2.equals(x90Var)) {
            return false;
        }
        if (this.d != zb0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (bi6Var instanceof zb0 ? (zb0) bi6Var : zb0Var).e)) {
            return false;
        }
        String str = zb0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != zb0Var.g) {
            return false;
        }
        cc0 cc0Var = zb0Var.h;
        cc0 cc0Var2 = this.h;
        if (cc0Var2 == null) {
            if (cc0Var != null) {
                return false;
            }
        } else if (!cc0Var2.equals(cc0Var)) {
            return false;
        }
        qb0 qb0Var = zb0Var.i;
        qb0 qb0Var2 = this.i;
        return qb0Var2 == null ? qb0Var == null : qb0Var2.equals(qb0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        x90 x90Var = this.c;
        int hashCode2 = (hashCode ^ (x90Var == null ? 0 : x90Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        cc0 cc0Var = this.h;
        int hashCode5 = (i2 ^ (cc0Var == null ? 0 : cc0Var.hashCode())) * 1000003;
        qb0 qb0Var = this.i;
        return hashCode5 ^ (qb0Var != null ? qb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
