// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w90 extends r23 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final x90 g;
    public final wa0 h;
    public final va0 i;
    public final aa0 j;
    public final List k;
    public final int l;

    public w90(String str, String str2, String str3, long j, Long l, boolean z, x90 x90Var, wa0 wa0Var, va0 va0Var, aa0 aa0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = x90Var;
        this.h = wa0Var;
        this.i = va0Var;
        this.j = aa0Var;
        this.k = list;
        this.l = i;
    }

    public final v90 a() {
        v90 v90Var = new v90();
        v90Var.a = this.a;
        v90Var.b = this.b;
        v90Var.c = this.c;
        v90Var.d = this.d;
        v90Var.e = this.e;
        v90Var.f = this.f;
        v90Var.g = this.g;
        v90Var.h = this.h;
        v90Var.i = this.i;
        v90Var.j = this.j;
        v90Var.k = this.k;
        v90Var.l = this.l;
        v90Var.m = (byte) 7;
        return v90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r23)) {
            return false;
        }
        w90 w90Var = (w90) ((r23) obj);
        if (!this.a.equals(w90Var.a) || !this.b.equals(w90Var.b)) {
            return false;
        }
        String str = w90Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != w90Var.d) {
            return false;
        }
        Long l = w90Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != w90Var.f || !this.g.equals(w90Var.g)) {
            return false;
        }
        wa0 wa0Var = w90Var.h;
        wa0 wa0Var2 = this.h;
        if (wa0Var2 == null) {
            if (wa0Var != null) {
                return false;
            }
        } else if (!wa0Var2.equals(wa0Var)) {
            return false;
        }
        va0 va0Var = w90Var.i;
        va0 va0Var2 = this.i;
        if (va0Var2 == null) {
            if (va0Var != null) {
                return false;
            }
        } else if (!va0Var2.equals(va0Var)) {
            return false;
        }
        aa0 aa0Var = w90Var.j;
        aa0 aa0Var2 = this.j;
        if (aa0Var2 == null) {
            if (aa0Var != null) {
                return false;
            }
        } else if (!aa0Var2.equals(aa0Var)) {
            return false;
        }
        List list = w90Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == w90Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        wa0 wa0Var = this.h;
        int hashCode4 = (hashCode3 ^ (wa0Var == null ? 0 : wa0Var.hashCode())) * 1000003;
        va0 va0Var = this.i;
        int hashCode5 = (hashCode4 ^ (va0Var == null ? 0 : va0Var.hashCode())) * 1000003;
        aa0 aa0Var = this.j;
        int hashCode6 = (hashCode5 ^ (aa0Var == null ? 0 : aa0Var.hashCode())) * 1000003;
        List list = this.k;
        return ((hashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.a);
        sb.append(", identifier=");
        sb.append(this.b);
        sb.append(", appQualitySessionId=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", endedAt=");
        sb.append(this.e);
        sb.append(", crashed=");
        sb.append(this.f);
        sb.append(", app=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.h);
        sb.append(", os=");
        sb.append(this.i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.k);
        sb.append(", generatorType=");
        return ms9.k(sb, this.l, "}");
    }
}
