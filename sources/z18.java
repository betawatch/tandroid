// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z18 extends qb9 {
    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override // vb9
    public final int b() {
        return y18.a().size();
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        o18 o18Var = (o18) rc9Var.a;
        y18 y18Var = (y18) y18.a().get(i);
        o18Var.getClass();
        o18Var.setTypeface(y18Var.b());
        String str = y18Var.c;
        if (str == null) {
            str = rf6.N0(y18Var.b);
        }
        o18Var.setText(str);
    }
}
