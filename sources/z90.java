// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class z90 {
    public final Integer a;
    public final Object b;
    public final gr8 c;
    public final ta0 d;

    public z90(Integer num, Object obj, gr8 gr8Var, ta0 ta0Var) {
        this.a = num;
        if (obj == null) {
            s5d.j("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = gr8Var;
        this.d = ta0Var;
    }

    public static z90 a(Object obj) {
        return new z90(null, obj, gr8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z90)) {
            return false;
        }
        z90 z90Var = (z90) obj;
        Integer num = z90Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(z90Var.b) || !this.c.equals(z90Var.c)) {
            return false;
        }
        ta0 ta0Var = z90Var.d;
        ta0 ta0Var2 = this.d;
        return ta0Var2 == null ? ta0Var == null : ta0Var2.equals(ta0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        ta0 ta0Var = this.d;
        return (hashCode ^ (ta0Var != null ? ta0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
