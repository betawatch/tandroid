// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yk1 extends fl1 {
    public final fl1 a;
    public final fl1 b;

    public yk1(fl1 fl1Var, fl1 fl1Var2) {
        this.a = fl1Var;
        fl1Var2.getClass();
        this.b = fl1Var2;
    }

    @Override // fl1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
