// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class zjb extends bkb {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    public /* synthetic */ zjb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override // bkb
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                my8 my8Var = (my8) obj;
                my8Var.R = false;
                my8Var.invalidate();
                break;
            case 1:
                ie8 w = ((zkb) obj).w();
                if (w != null) {
                    w.W(true);
                    break;
                }
                break;
            default:
                lf0 lf0Var = (lf0) obj;
                lf0Var.post(new n7b((Object) lf0Var, (byte) 22));
                break;
        }
    }

    @Override // bkb
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                my8 my8Var = (my8) obj;
                my8Var.R = true;
                my8Var.invalidate();
                break;
            case 1:
                ie8 w = ((zkb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                od8 od8Var = this.f;
                if (od8Var != null) {
                    od8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    break;
                }
                break;
            default:
                ((lf0) obj).setVisibility(0);
                break;
        }
    }
}
