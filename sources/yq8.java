// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq8 implements ud, vkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zq8 b;

    public /* synthetic */ yq8(zq8 zq8Var, byte b) {
        this.a = b;
        this.b = zq8Var;
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((ggc) obj).d == 1) {
            ftb ftbVar = (ftb) view;
            boolean z = !ftbVar.e.h;
            zq8 zq8Var = this.b;
            zq8Var.n = z;
            ftbVar.setChecked(z);
            zq8Var.d.h3.O(true);
            zq8Var.a0(true);
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        zq8 zq8Var = this.b;
        switch (b) {
            case 0:
                zq8Var.e0();
                break;
            default:
                zq8Var.finishFragment();
                break;
        }
    }
}
