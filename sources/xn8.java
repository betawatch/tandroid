// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn8 implements ed, qhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn8 b;

    public /* synthetic */ xn8(yn8 yn8Var, byte b) {
        this.a = b;
        this.b = yn8Var;
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((fdc) obj).d == 1) {
            zpb zpbVar = (zpb) view;
            boolean z = !zpbVar.e.h;
            yn8 yn8Var = this.b;
            yn8Var.n = z;
            zpbVar.setChecked(z);
            yn8Var.d.g3.O(true);
            yn8Var.Y(true);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        yn8 yn8Var = this.b;
        switch (b) {
            case 0:
                yn8Var.c0();
                break;
            default:
                yn8Var.finishFragment();
                break;
        }
    }
}
