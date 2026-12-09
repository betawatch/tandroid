// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class v90 extends h23 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final w90 g;
    public final va0 h;
    public final ua0 i;
    public final z90 j;
    public final List k;
    public final int l;

    public v90(String str, String str2, String str3, long j, Long l, boolean z, w90 w90Var, va0 va0Var, ua0 ua0Var, z90 z90Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = w90Var;
        this.h = va0Var;
        this.i = ua0Var;
        this.j = z90Var;
        this.k = list;
        this.l = i;
    }

    public final u90 a() {
        u90 u90Var = new u90();
        u90Var.a = this.a;
        u90Var.b = this.b;
        u90Var.c = this.c;
        u90Var.d = this.d;
        u90Var.e = this.e;
        u90Var.f = this.f;
        u90Var.g = this.g;
        u90Var.h = this.h;
        u90Var.i = this.i;
        u90Var.j = this.j;
        u90Var.k = this.k;
        u90Var.l = this.l;
        u90Var.m = (byte) 7;
        return u90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h23)) {
            return false;
        }
        v90 v90Var = (v90) ((h23) obj);
        if (!this.a.equals(v90Var.a) || !this.b.equals(v90Var.b)) {
            return false;
        }
        String str = v90Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != v90Var.d) {
            return false;
        }
        Long l = v90Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != v90Var.f || !this.g.equals(v90Var.g)) {
            return false;
        }
        va0 va0Var = v90Var.h;
        va0 va0Var2 = this.h;
        if (va0Var2 == null) {
            if (va0Var != null) {
                return false;
            }
        } else if (!va0Var2.equals(va0Var)) {
            return false;
        }
        ua0 ua0Var = v90Var.i;
        ua0 ua0Var2 = this.i;
        if (ua0Var2 == null) {
            if (ua0Var != null) {
                return false;
            }
        } else if (!ua0Var2.equals(ua0Var)) {
            return false;
        }
        z90 z90Var = v90Var.j;
        z90 z90Var2 = this.j;
        if (z90Var2 == null) {
            if (z90Var != null) {
                return false;
            }
        } else if (!z90Var2.equals(z90Var)) {
            return false;
        }
        List list = v90Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == v90Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        va0 va0Var = this.h;
        int hashCode4 = (hashCode3 ^ (va0Var == null ? 0 : va0Var.hashCode())) * 1000003;
        ua0 ua0Var = this.i;
        int hashCode5 = (hashCode4 ^ (ua0Var == null ? 0 : ua0Var.hashCode())) * 1000003;
        z90 z90Var = this.j;
        int hashCode6 = (hashCode5 ^ (z90Var == null ? 0 : z90Var.hashCode())) * 1000003;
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
        return op9.l(sb, this.l, "}");
    }
}
