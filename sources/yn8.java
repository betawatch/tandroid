// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn8 implements ed, thc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn8 b;

    public /* synthetic */ yn8(zn8 zn8Var, byte b) {
        this.a = b;
        this.b = zn8Var;
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((hdc) obj).d == 1) {
            bqb bqbVar = (bqb) view;
            boolean z = !bqbVar.e.h;
            zn8 zn8Var = this.b;
            zn8Var.n = z;
            bqbVar.setChecked(z);
            zn8Var.d.g3.O(true);
            zn8Var.Z(true);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        zn8 zn8Var = this.b;
        switch (b) {
            case 0:
                zn8Var.d0();
                break;
            default:
                zn8Var.finishFragment();
                break;
        }
    }
}
