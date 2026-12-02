// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vx5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ cy5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx5(cy5 cy5Var, Context context, stb stbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, stbVar, context);
        this.U = cy5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        cy5 cy5Var = this.U;
        if (this == cy5Var.F && (i3 = cy5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
