// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ya0 {
    public final Integer a;
    public final Object b;
    public final jv8 c;
    public final sb0 d;

    public ya0(Integer num, Object obj, jv8 jv8Var, sb0 sb0Var) {
        this.a = num;
        if (obj == null) {
            oad.f("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = jv8Var;
        this.d = sb0Var;
    }

    public static ya0 a(Object obj) {
        return new ya0(null, obj, jv8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ya0)) {
            return false;
        }
        ya0 ya0Var = (ya0) obj;
        Integer num = ya0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(ya0Var.b) || !this.c.equals(ya0Var.c)) {
            return false;
        }
        sb0 sb0Var = ya0Var.d;
        sb0 sb0Var2 = this.d;
        return sb0Var2 == null ? sb0Var == null : sb0Var2.equals(sb0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        sb0 sb0Var = this.d;
        return (hashCode ^ (sb0Var != null ? sb0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
