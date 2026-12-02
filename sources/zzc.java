// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class zzc extends FrameLayout {
    public final /* synthetic */ b0d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(b0d b0dVar, Context context) {
        super(context);
        this.a = b0dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        rzc rzcVar = this.a.j;
        rzcVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (rzcVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
