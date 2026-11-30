// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wa2 extends RadioButton {
    public final /* synthetic */ xa2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa2(xa2 xa2Var, Context context) {
        super(context);
        this.y = xa2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
