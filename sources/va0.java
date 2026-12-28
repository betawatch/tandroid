// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class va0 extends t13 {
    public final long a;
    public final String b;
    public final xa0 c;
    public final hb0 d;
    public final ib0 e;
    public final mb0 f;

    public va0(long j, String str, xa0 xa0Var, hb0 hb0Var, ib0 ib0Var, mb0 mb0Var) {
        this.a = j;
        this.b = str;
        this.c = xa0Var;
        this.d = hb0Var;
        this.e = ib0Var;
        this.f = mb0Var;
    }

    public final ua0 a() {
        ua0 ua0Var = new ua0();
        ua0Var.b = this.a;
        ua0Var.c = this.b;
        ua0Var.d = this.c;
        ua0Var.e = this.d;
        ua0Var.f = this.e;
        ua0Var.g = this.f;
        ua0Var.a = (byte) 1;
        return ua0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t13)) {
            return false;
        }
        va0 va0Var = (va0) ((t13) obj);
        if (this.a != va0Var.a || !this.b.equals(va0Var.b) || !this.c.equals(va0Var.c) || !this.d.equals(va0Var.d)) {
            return false;
        }
        ib0 ib0Var = va0Var.e;
        ib0 ib0Var2 = this.e;
        if (ib0Var2 == null) {
            if (ib0Var != null) {
                return false;
            }
        } else if (!ib0Var2.equals(ib0Var)) {
            return false;
        }
        mb0 mb0Var = va0Var.f;
        mb0 mb0Var2 = this.f;
        return mb0Var2 == null ? mb0Var == null : mb0Var2.equals(mb0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        ib0 ib0Var = this.e;
        int hashCode2 = (hashCode ^ (ib0Var == null ? 0 : ib0Var.hashCode())) * 1000003;
        mb0 mb0Var = this.f;
        return hashCode2 ^ (mb0Var != null ? mb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
