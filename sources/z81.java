// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z81 extends na {
    public final r81 c;

    public z81(int i, r81 r81Var) {
        super(i, false);
        this.c = r81Var;
    }

    public final boolean equals(Object obj) {
        r81 r81Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || z81.class != obj.getClass()) {
            return false;
        }
        z81 z81Var = (z81) obj;
        if (this.a != z81Var.a) {
            return false;
        }
        r81 r81Var2 = this.c;
        return r81Var2 == null || (r81Var = z81Var.c) == null || r81Var2.a == r81Var.a;
    }
}
