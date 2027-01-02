// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yu9 {
    public static final yu9 b;
    public final jq5 a;

    static {
        vm7 vm7Var = new vm7((byte) 20);
        vm7Var.b = jq5.p(2, 1, 5);
        b = new yu9(vm7Var);
    }

    public yu9(vm7 vm7Var) {
        this.a = (jq5) vm7Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof yu9) && this.a.equals(((yu9) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
