// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
