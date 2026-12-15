// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr8 implements vd, omc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr8 b;

    public /* synthetic */ yr8(zr8 zr8Var, byte b) {
        this.a = b;
        this.b = zr8Var;
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((zhc) obj).d == 1) {
            tub tubVar = (tub) view;
            boolean z = !tubVar.e.h;
            zr8 zr8Var = this.b;
            zr8Var.n = z;
            tubVar.setChecked(z);
            zr8Var.d.h3.O(true);
            zr8Var.a0(true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        zr8 zr8Var = this.b;
        switch (b) {
            case 0:
                zr8Var.e0();
                break;
            default:
                zr8Var.finishFragment();
                break;
        }
    }
}
