// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yb0 extends wf6 {
    public final long a;
    public final Integer b;
    public final w90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final bc0 h;
    public final pb0 i;

    public yb0(long j, Integer num, w90 w90Var, long j2, byte[] bArr, String str, long j3, bc0 bc0Var, pb0 pb0Var) {
        this.a = j;
        this.b = num;
        this.c = w90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = bc0Var;
        this.i = pb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wf6)) {
            return false;
        }
        wf6 wf6Var = (wf6) obj;
        yb0 yb0Var = (yb0) wf6Var;
        if (this.a != yb0Var.a) {
            return false;
        }
        Integer num = yb0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        w90 w90Var = yb0Var.c;
        w90 w90Var2 = this.c;
        if (w90Var2 == null) {
            if (w90Var != null) {
                return false;
            }
        } else if (!w90Var2.equals(w90Var)) {
            return false;
        }
        if (this.d != yb0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (wf6Var instanceof yb0 ? (yb0) wf6Var : yb0Var).e)) {
            return false;
        }
        String str = yb0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != yb0Var.g) {
            return false;
        }
        bc0 bc0Var = yb0Var.h;
        bc0 bc0Var2 = this.h;
        if (bc0Var2 == null) {
            if (bc0Var != null) {
                return false;
            }
        } else if (!bc0Var2.equals(bc0Var)) {
            return false;
        }
        pb0 pb0Var = yb0Var.i;
        pb0 pb0Var2 = this.i;
        return pb0Var2 == null ? pb0Var == null : pb0Var2.equals(pb0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        w90 w90Var = this.c;
        int hashCode2 = (hashCode ^ (w90Var == null ? 0 : w90Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        bc0 bc0Var = this.h;
        int hashCode5 = (i2 ^ (bc0Var == null ? 0 : bc0Var.hashCode())) * 1000003;
        pb0 pb0Var = this.i;
        return hashCode5 ^ (pb0Var != null ? pb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
