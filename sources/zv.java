// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lub lubVar = ((o) ((jo5) obj)).Q0;
                if (lubVar != null && lubVar.w()) {
                    lubVar.v();
                    break;
                }
                break;
            default:
                oc4 oc4Var = (oc4) obj;
                float f = oc4Var.d0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < oc4Var.a0; i5++) {
                            if (oc4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                oc4Var.requestLayout();
                break;
        }
    }
}
