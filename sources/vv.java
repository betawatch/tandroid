// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ttb ttbVar = ((o) ((gn5) obj)).Q0;
                if (ttbVar != null && ttbVar.w()) {
                    ttbVar.v();
                    break;
                }
                break;
            default:
                mc4 mc4Var = (mc4) obj;
                float f = mc4Var.d0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < mc4Var.a0; i5++) {
                            if (mc4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                mc4Var.requestLayout();
                break;
        }
    }
}
