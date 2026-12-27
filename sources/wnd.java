// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wnd extends b14 {
    public final /* synthetic */ ynd l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnd(ynd yndVar, Context context) {
        super(context);
        this.l2 = yndVar;
    }

    @Override // r04, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        bb4 bb4Var = this.l2.M;
        if (bb4Var == null || bb4Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // r04, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.l2.m();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.l2.m();
    }
}
