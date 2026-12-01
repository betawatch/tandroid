// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
