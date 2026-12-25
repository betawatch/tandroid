// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v66 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ d76 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v66(d76 d76Var, Context context, z6c z6cVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, z6cVar, context);
        this.a0 = d76Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        d76 d76Var = this.a0;
        if (this == d76Var.H && (i3 = d76Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
