// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wb5 implements s84 {
    public final t84 a;
    public final t84 b;
    public final wn0 c;
    public final wn0 d;
    public final ivf e;
    public final c55 f;
    public boolean h;

    public wb5(ivf ivfVar, c55 c55Var) {
        q33 q33Var = q33.h;
        this.a = new t84(1, this, q33Var, 350L);
        this.b = new t84(2, this, q33Var, 350L);
        this.c = new wn0(0, this, q33Var, 350L, true);
        this.d = new wn0(3, this, q33Var, 350L, true);
        this.h = true;
        this.e = ivfVar;
        this.f = c55Var;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        ivf ivfVar = this.e;
        if (i == 1) {
            ivfVar.setTranslationX(this.a.f);
        }
        if (i == 2) {
            ivfVar.setTranslationY(this.b.f);
        }
        wn0 wn0Var = this.d;
        wn0 wn0Var2 = this.c;
        if (i == 0) {
            ivfVar.setAlpha(pm.V1(0.5f, 1.0f, wn0Var.e) * wn0Var2.e);
            ivfVar.setScaleX(pm.V1(0.3f, 1.0f, f));
            ivfVar.setScaleY(pm.V1(0.3f, 1.0f, f));
            ivfVar.setVisibility(f > 0.0f ? 0 : 8);
        }
        if (i == 3) {
            ivfVar.setAlpha(pm.V1(0.5f, 1.0f, wn0Var.e) * wn0Var2.e);
        }
        c55 c55Var = this.f;
        if (c55Var != null) {
            c55Var.run();
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
