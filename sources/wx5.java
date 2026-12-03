// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wx5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ dy5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx5(dy5 dy5Var, Context context, stb stbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, stbVar, context);
        this.U = dy5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        dy5 dy5Var = this.U;
        if (this == dy5Var.F && (i3 = dy5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
