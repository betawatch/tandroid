// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;

    public /* synthetic */ vo1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        pa7 pa7Var;
        pa7 pa7Var2;
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                return kw1Var.M9();
            case 1:
                kw1 kw1Var2 = this.b;
                byte b2 = kw1Var2.mc;
                if (b2 == 1 && (pa7Var2 = kw1Var2.H5) != null) {
                    kw1Var2.k(pa7Var2.f1(), 0, true, 0, true, 0);
                    return true;
                }
                if (kw1Var2.x5 == null || b2 != 2 || (pa7Var = kw1Var2.F5) == null) {
                    return false;
                }
                kw1Var2.k(pa7Var.f1(), 0, true, 0, true, 0);
                return true;
            default:
                pa7 pa7Var3 = kw1Var.v5;
                if (pa7Var3 == null) {
                    return false;
                }
                if (!bm.g(pa7Var3.T0)) {
                    return true;
                }
                new m41(x21.a(kw1Var.getParentActivity()), kw1Var.Da).k(false).j();
                return true;
        }
    }
}
