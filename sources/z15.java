// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z15 extends ChatActivityEnterView {
    public final /* synthetic */ d25 V7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z15(d25 d25Var, Activity activity, y15 y15Var) {
        super(activity, y15Var, null, false, null);
        this.V7 = d25Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        gw1.D6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        d25 d25Var = this.V7;
        d25Var.l1.setInputBubbleHeight(f);
        d25Var.y0();
    }
}
