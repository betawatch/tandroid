// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vk1 extends cl1 {
    public final cl1 a;
    public final cl1 b;

    public vk1(cl1 cl1Var, cl1 cl1Var2) {
        this.a = cl1Var;
        cl1Var2.getClass();
        this.b = cl1Var2;
    }

    @Override // cl1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return this.a + ".and(" + this.b + ")";
    }
}
