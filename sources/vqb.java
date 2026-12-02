// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class vqb extends uv3 {
    public final /* synthetic */ xqb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vqb(xqb xqbVar, Context context) {
        super(context);
        this.i2 = xqbVar;
    }

    @Override // jv3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        n54 n54Var = this.i2.J;
        if (n54Var == null || n54Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // jv3, android.widget.TextView, android.view.View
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
