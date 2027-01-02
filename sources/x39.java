// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x39 implements xl8, Serializable {
    public static final /* synthetic */ int c = 0;
    public final x43 a;
    public final x43 b;

    static {
        new x39(v43.d, v43.c);
    }

    public x39(x43 x43Var, x43 x43Var2) {
        this.a = x43Var;
        this.b = x43Var2;
        if (x43Var.compareTo(x43Var2) > 0 || x43Var == v43.c || x43Var2 == v43.d) {
            StringBuilder sb = new StringBuilder(16);
            x43Var.b(sb);
            sb.append("..");
            x43Var2.c(sb);
            ld6.l("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    public static x39 a(Long l, Long l2) {
        return new x39(new v43(l, (byte) 2), new w43(l2));
    }

    @Override // xl8
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        return this.a.e(comparable) && !this.b.e(comparable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x39)) {
            return false;
        }
        x39 x39Var = (x39) obj;
        return this.a.equals(x39Var.a) && this.b.equals(x39Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.a.b(sb);
        sb.append("..");
        this.b.c(sb);
        return sb.toString();
    }
}
