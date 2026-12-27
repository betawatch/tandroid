// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ym1 extends fn1 {
    public final fn1 a;
    public final fn1 b;

    public ym1(fn1 fn1Var, fn1 fn1Var2) {
        this.a = fn1Var;
        fn1Var2.getClass();
        this.b = fn1Var2;
    }

    @Override // fn1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
