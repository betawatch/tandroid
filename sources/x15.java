// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x15 extends ChatActivityEnterView {
    public final /* synthetic */ b25 V7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x15(b25 b25Var, Activity activity, w15 w15Var) {
        super(activity, w15Var, null, false, null);
        this.V7 = b25Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        gw1.D6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        b25 b25Var = this.V7;
        b25Var.l1.setInputBubbleHeight(f);
        b25Var.y0();
    }
}
