// default package

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vx4 extends ChatActivityEnterView {
    public final /* synthetic */ zx4 Y7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx4(zx4 zx4Var, Activity activity, ux4 ux4Var) {
        super(activity, ux4Var, null, false, null);
        this.Y7 = zx4Var;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void F0(Menu menu) {
        cv1.D6(menu, null, false, false, false, false);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        zx4 zx4Var = this.Y7;
        zx4Var.p1.setInputBubbleHeight(f);
        zx4Var.E0();
    }
}
