// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wx4 extends ChatActivityEnterView {
    public final /* synthetic */ ay4 g8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx4(ay4 ay4Var, Activity activity, vx4 vx4Var) {
        super(activity, vx4Var, null, false, null);
        this.g8 = ay4Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        zv1.E6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(float f) {
        ay4 ay4Var = this.g8;
        ay4Var.p1.setInputBubbleHeight(f);
        ay4Var.E0();
    }
}
