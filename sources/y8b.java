// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class y8b extends a9b {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ y8b(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // a9b
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                js8 js8Var = (js8) obj;
                js8Var.U = false;
                js8Var.invalidate();
                break;
            case 1:
                f98 x = ((v9b) obj).x();
                if (x != null) {
                    x.W(true);
                    break;
                }
                break;
            default:
                vf0 vf0Var = (vf0) obj;
                vf0Var.post(new x7b(vf0Var, (byte) 3));
                break;
        }
    }

    @Override // a9b
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                js8 js8Var = (js8) obj;
                js8Var.U = true;
                js8Var.invalidate();
                break;
            case 1:
                f98 x = ((v9b) obj).x();
                if (x != null) {
                    x.W(false);
                }
                m88 m88Var = this.f;
                if (m88Var != null) {
                    m88Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((vf0) obj).setVisibility(0);
                break;
        }
    }
}
