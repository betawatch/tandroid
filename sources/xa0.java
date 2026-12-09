// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xa0 {
    public final Integer a;
    public final Object b;
    public final su8 c;
    public final rb0 d;

    public xa0(Integer num, Object obj, su8 su8Var, rb0 rb0Var) {
        this.a = num;
        if (obj == null) {
            c9d.i("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = su8Var;
        this.d = rb0Var;
    }

    public static xa0 a(Object obj) {
        return new xa0(null, obj, su8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xa0)) {
            return false;
        }
        xa0 xa0Var = (xa0) obj;
        Integer num = xa0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(xa0Var.b) || !this.c.equals(xa0Var.c)) {
            return false;
        }
        rb0 rb0Var = xa0Var.d;
        rb0 rb0Var2 = this.d;
        return rb0Var2 == null ? rb0Var == null : rb0Var2.equals(rb0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        rb0 rb0Var = this.d;
        return (hashCode ^ (rb0Var != null ? rb0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
