// default package

import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class x80 extends e13 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final y80 g;
    public final x90 h;
    public final w90 i;
    public final b90 j;
    public final List k;
    public final int l;

    public x80(String str, String str2, String str3, long j, Long l, boolean z, y80 y80Var, x90 x90Var, w90 w90Var, b90 b90Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = y80Var;
        this.h = x90Var;
        this.i = w90Var;
        this.j = b90Var;
        this.k = list;
        this.l = i;
    }

    public final w80 a() {
        w80 w80Var = new w80();
        w80Var.a = this.a;
        w80Var.b = this.b;
        w80Var.c = this.c;
        w80Var.d = this.d;
        w80Var.e = this.e;
        w80Var.f = this.f;
        w80Var.g = this.g;
        w80Var.h = this.h;
        w80Var.i = this.i;
        w80Var.j = this.j;
        w80Var.k = this.k;
        w80Var.l = this.l;
        w80Var.m = (byte) 7;
        return w80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e13)) {
            return false;
        }
        x80 x80Var = (x80) ((e13) obj);
        if (!this.a.equals(x80Var.a) || !this.b.equals(x80Var.b)) {
            return false;
        }
        String str = x80Var.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.d != x80Var.d) {
            return false;
        }
        Long l = x80Var.e;
        Long l2 = this.e;
        if (l2 == null) {
            if (l != null) {
                return false;
            }
        } else if (!l2.equals(l)) {
            return false;
        }
        if (this.f != x80Var.f || !this.g.equals(x80Var.g)) {
            return false;
        }
        x90 x90Var = x80Var.h;
        x90 x90Var2 = this.h;
        if (x90Var2 == null) {
            if (x90Var != null) {
                return false;
            }
        } else if (!x90Var2.equals(x90Var)) {
            return false;
        }
        w90 w90Var = x80Var.i;
        w90 w90Var2 = this.i;
        if (w90Var2 == null) {
            if (w90Var != null) {
                return false;
            }
        } else if (!w90Var2.equals(w90Var)) {
            return false;
        }
        b90 b90Var = x80Var.j;
        b90 b90Var2 = this.j;
        if (b90Var2 == null) {
            if (b90Var != null) {
                return false;
            }
        } else if (!b90Var2.equals(b90Var)) {
            return false;
        }
        List list = x80Var.k;
        List list2 = this.k;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else if (!list2.equals(list)) {
            return false;
        }
        return this.l == x80Var.l;
    }

    public final int hashCode() {
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        x90 x90Var = this.h;
        int hashCode4 = (hashCode3 ^ (x90Var == null ? 0 : x90Var.hashCode())) * 1000003;
        w90 w90Var = this.i;
        int hashCode5 = (hashCode4 ^ (w90Var == null ? 0 : w90Var.hashCode())) * 1000003;
        b90 b90Var = this.j;
        int hashCode6 = (hashCode5 ^ (b90Var == null ? 0 : b90Var.hashCode())) * 1000003;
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
        return nm9.k(sb, this.l, "}");
    }
}
