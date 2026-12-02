// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
