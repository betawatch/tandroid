// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vl5 implements fg4 {
    public final gg4 a;
    public final gg4 b;
    public final ep0 c;
    public final ep0 d;
    public final i8d e;
    public final w85 f;
    public boolean h;

    public vl5(i8d i8dVar, w85 w85Var) {
        k93 k93Var = k93.h;
        this.a = new gg4(1, this, k93Var, 350L);
        this.b = new gg4(2, this, k93Var, 350L);
        this.c = new ep0(0, this, k93Var, 350L, true);
        this.d = new ep0(3, this, k93Var, 350L, true);
        this.h = true;
        this.e = i8dVar;
        this.f = w85Var;
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        i8d i8dVar = this.e;
        if (i == 1) {
            i8dVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            i8dVar.setTranslationY(this.b.f);
        }
        ep0 ep0Var = this.d;
        ep0 ep0Var2 = this.c;
        if (i == 0) {
            i8dVar.setAlpha(cn.V1(0.5f, 1.0f, ep0Var.e) * ep0Var2.e);
            i8dVar.setScaleX(cn.V1(0.3f, 1.0f, f));
            i8dVar.setScaleY(cn.V1(0.3f, 1.0f, f));
            i8dVar.setVisibility(f > 0.0f ? 0 : 8);
        }
        if (i == 3) {
            i8dVar.setAlpha(cn.V1(0.5f, 1.0f, ep0Var.e) * ep0Var2.e);
        }
        w85 w85Var = this.f;
        if (w85Var != null) {
            w85Var.run();
        }
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
