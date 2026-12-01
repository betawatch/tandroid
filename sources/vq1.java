// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vq1 extends uz3 {
    public final /* synthetic */ ov1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq1(ov1 ov1Var, e eVar, Activity activity, ysb ysbVar, ArrayList arrayList) {
        super(eVar, activity, ysbVar, arrayList);
        this.M1 = ov1Var;
    }

    @Override // uz3, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        ov1 ov1Var = this.M1;
        ov1Var.getClass();
        ov1Var.x6(false, true, 0.0f);
    }
}
