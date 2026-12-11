// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ztb extends ww3 {
    public final /* synthetic */ bub i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ztb(bub bubVar, Context context) {
        super(context);
        this.i2 = bubVar;
    }

    @Override // mw3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o64 o64Var = this.i2.J;
        if (o64Var == null || o64Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // mw3, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i2.m();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i2.m();
    }
}
