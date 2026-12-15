// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zu5 extends v2 {
    public final bv5 d;

    public zu5(bv5 bv5Var, int i) {
        super(bv5Var.size(), i);
        this.d = bv5Var;
    }

    @Override // v2
    public final Object a(int i) {
        return this.d.get(i);
    }
}
