// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class za0 extends ci6 {
    public final long a;
    public final Integer b;
    public final x80 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final cb0 h;
    public final qa0 i;

    public za0(long j, Integer num, x80 x80Var, long j2, byte[] bArr, String str, long j3, cb0 cb0Var, qa0 qa0Var) {
        this.a = j;
        this.b = num;
        this.c = x80Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = cb0Var;
        this.i = qa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ci6)) {
            return false;
        }
        ci6 ci6Var = (ci6) obj;
        za0 za0Var = (za0) ci6Var;
        if (this.a != za0Var.a) {
            return false;
        }
        Integer num = za0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        x80 x80Var = za0Var.c;
        x80 x80Var2 = this.c;
        if (x80Var2 == null) {
            if (x80Var != null) {
                return false;
            }
        } else if (!x80Var2.equals(x80Var)) {
            return false;
        }
        if (this.d != za0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (ci6Var instanceof za0 ? (za0) ci6Var : za0Var).e)) {
            return false;
        }
        String str = za0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != za0Var.g) {
            return false;
        }
        cb0 cb0Var = za0Var.h;
        cb0 cb0Var2 = this.h;
        if (cb0Var2 == null) {
            if (cb0Var != null) {
                return false;
            }
        } else if (!cb0Var2.equals(cb0Var)) {
            return false;
        }
        qa0 qa0Var = za0Var.i;
        qa0 qa0Var2 = this.i;
        return qa0Var2 == null ? qa0Var == null : qa0Var2.equals(qa0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        x80 x80Var = this.c;
        int hashCode2 = (hashCode ^ (x80Var == null ? 0 : x80Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        cb0 cb0Var = this.h;
        int hashCode5 = (i2 ^ (cb0Var == null ? 0 : cb0Var.hashCode())) * 1000003;
        qa0 qa0Var = this.i;
        return hashCode5 ^ (qa0Var != null ? qa0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
