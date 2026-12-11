// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zad extends yad {
    public zad() {
    }

    @Override // yad, abd
    public void c(int i, xv5 xv5Var) {
        this.c.setInsets(jbd.a(i), xv5Var.d());
    }

    @Override // yad, abd
    public void d(int i, xv5 xv5Var) {
        this.c.setInsetsIgnoringVisibility(jbd.a(i), xv5Var.d());
    }

    @Override // yad, abd
    public void j(int i, boolean z) {
        this.c.setVisible(jbd.a(i), z);
    }

    public zad(kbd kbdVar) {
        super(kbdVar);
    }
}
