// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy8 implements wd, wvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wy8 b;

    public /* synthetic */ vy8(wy8 wy8Var, byte b) {
        this.a = b;
        this.b = wy8Var;
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((zqc) obj).d == 1) {
            f3c f3cVar = (f3c) view;
            boolean z = !f3cVar.e.h;
            wy8 wy8Var = this.b;
            wy8Var.n = z;
            f3cVar.setChecked(z);
            wy8Var.d.k3.O(true);
            wy8Var.g0(true);
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        wy8 wy8Var = this.b;
        switch (b) {
            case 0:
                wy8Var.k0();
                break;
            default:
                wy8Var.finishFragment();
                break;
        }
    }
}
