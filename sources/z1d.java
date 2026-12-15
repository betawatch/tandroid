// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class z1d extends FrameLayout {
    public final /* synthetic */ c2d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1d(c2d c2dVar, Context context) {
        super(context);
        this.a = c2dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        v4d v4dVar = this.a.j;
        v4dVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (v4dVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
