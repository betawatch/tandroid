// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zq1 extends e24 {
    public final /* synthetic */ byte P1;
    public final /* synthetic */ yv1 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zq1(yv1 yv1Var, e eVar, Activity activity, wie wieVar, ArrayList arrayList, byte b) {
        super(eVar, activity, wieVar, arrayList);
        this.P1 = b;
        this.Q1 = yv1Var;
    }

    @Override // e24, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        byte b = this.P1;
        yv1 yv1Var = this.Q1;
        switch (b) {
            case 0:
                super.dismiss();
                yv1Var.F6(false, true, 0.0f);
                break;
            default:
                super.dismiss();
                yv1Var.F6(false, true, 0.0f);
                break;
        }
    }
}
