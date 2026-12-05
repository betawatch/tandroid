// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vz4 extends ChatActivityEnterView {
    public final /* synthetic */ zz4 Z7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz4(zz4 zz4Var, Activity activity, uz4 uz4Var) {
        super(activity, uz4Var, null, false, null);
        this.Z7 = zz4Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void E0(Menu menu) {
        bw1.E6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        zz4 zz4Var = this.Z7;
        zz4Var.l1.setInputBubbleHeight(f);
        zz4Var.y0();
    }
}
