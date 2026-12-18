// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z3c extends zz3 {
    public final /* synthetic */ b4c l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3c(b4c b4cVar, Context context) {
        super(context);
        this.l2 = b4cVar;
    }

    @Override // pz3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ba4 ba4Var = this.l2.M;
        if (ba4Var == null || ba4Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // pz3, android.widget.TextView, android.view.View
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
