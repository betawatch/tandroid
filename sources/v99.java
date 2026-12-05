// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v99 extends bf0 {
    public final /* synthetic */ boolean H;
    public final /* synthetic */ w99 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v99(w99 w99Var, Context context, int i) {
        super(context);
        this.I = w99Var;
        this.H = i;
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        w99 w99Var = this.I;
        o92 o92Var = w99Var.F;
        ka7 ka7Var = w99.I;
        if (!this.H) {
            super.onDraw(canvas);
        } else {
            o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            deb.h(w99Var.E, canvas, getImageReceiver(), o92Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.I.F.a(this, motionEvent);
    }
}
