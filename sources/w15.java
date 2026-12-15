// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w15 extends ChatActivityEnterView {
    public final /* synthetic */ a25 V7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w15(a25 a25Var, Activity activity, v15 v15Var) {
        super(activity, v15Var, null, false, null);
        this.V7 = a25Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        gw1.D6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        a25 a25Var = this.V7;
        a25Var.l1.setInputBubbleHeight(f);
        a25Var.y0();
    }
}
