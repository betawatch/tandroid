// default package

import android.content.Context;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class va2 extends RadioButton {
    public final /* synthetic */ wa2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va2(wa2 wa2Var, Context context) {
        super(context);
        this.y = wa2Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
