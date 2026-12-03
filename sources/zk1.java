// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zk1 extends gl1 {
    public final gl1 a;
    public final gl1 b;

    public zk1(gl1 gl1Var, gl1 gl1Var2) {
        this.a = gl1Var;
        gl1Var2.getClass();
        this.b = gl1Var2;
    }

    @Override // gl1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
