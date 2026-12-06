// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w90 extends z13 {
    public final long a;
    public final String b;
    public final y90 c;
    public final ia0 d;
    public final ja0 e;
    public final na0 f;

    public w90(long j, String str, y90 y90Var, ia0 ia0Var, ja0 ja0Var, na0 na0Var) {
        this.a = j;
        this.b = str;
        this.c = y90Var;
        this.d = ia0Var;
        this.e = ja0Var;
        this.f = na0Var;
    }

    public final v90 a() {
        v90 v90Var = new v90();
        v90Var.a = this.a;
        v90Var.b = this.b;
        v90Var.c = this.c;
        v90Var.d = this.d;
        v90Var.e = this.e;
        v90Var.f = this.f;
        v90Var.g = (byte) 1;
        return v90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z13)) {
            return false;
        }
        w90 w90Var = (w90) ((z13) obj);
        if (this.a != w90Var.a || !this.b.equals(w90Var.b) || !this.c.equals(w90Var.c) || !this.d.equals(w90Var.d)) {
            return false;
        }
        ja0 ja0Var = w90Var.e;
        ja0 ja0Var2 = this.e;
        if (ja0Var2 == null) {
            if (ja0Var != null) {
                return false;
            }
        } else if (!ja0Var2.equals(ja0Var)) {
            return false;
        }
        na0 na0Var = w90Var.f;
        na0 na0Var2 = this.f;
        return na0Var2 == null ? na0Var == null : na0Var2.equals(na0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        ja0 ja0Var = this.e;
        int hashCode2 = (hashCode ^ (ja0Var == null ? 0 : ja0Var.hashCode())) * 1000003;
        na0 na0Var = this.f;
        return hashCode2 ^ (na0Var != null ? na0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
