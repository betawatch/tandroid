// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wc0 extends lr6 {
    public final long a;
    public final Integer b;
    public final ua0 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final zc0 h;
    public final nc0 i;

    public wc0(long j, Integer num, ua0 ua0Var, long j2, byte[] bArr, String str, long j3, zc0 zc0Var, nc0 nc0Var) {
        this.a = j;
        this.b = num;
        this.c = ua0Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = zc0Var;
        this.i = nc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lr6)) {
            return false;
        }
        lr6 lr6Var = (lr6) obj;
        wc0 wc0Var = (wc0) lr6Var;
        if (this.a != wc0Var.a) {
            return false;
        }
        Integer num = wc0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        ua0 ua0Var = wc0Var.c;
        ua0 ua0Var2 = this.c;
        if (ua0Var2 == null) {
            if (ua0Var != null) {
                return false;
            }
        } else if (!ua0Var2.equals(ua0Var)) {
            return false;
        }
        if (this.d != wc0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (lr6Var instanceof wc0 ? (wc0) lr6Var : wc0Var).e)) {
            return false;
        }
        String str = wc0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != wc0Var.g) {
            return false;
        }
        zc0 zc0Var = wc0Var.h;
        zc0 zc0Var2 = this.h;
        if (zc0Var2 == null) {
            if (zc0Var != null) {
                return false;
            }
        } else if (!zc0Var2.equals(zc0Var)) {
            return false;
        }
        nc0 nc0Var = wc0Var.i;
        nc0 nc0Var2 = this.i;
        return nc0Var2 == null ? nc0Var == null : nc0Var2.equals(nc0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        ua0 ua0Var = this.c;
        int hashCode2 = (hashCode ^ (ua0Var == null ? 0 : ua0Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        zc0 zc0Var = this.h;
        int hashCode5 = (i2 ^ (zc0Var == null ? 0 : zc0Var.hashCode())) * 1000003;
        nc0 nc0Var = this.i;
        return hashCode5 ^ (nc0Var != null ? nc0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
