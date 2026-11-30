// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class vyc extends FrameLayout {
    public final /* synthetic */ xyc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vyc(xyc xycVar, Context context) {
        super(context);
        this.a = xycVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        myc mycVar = this.a.j;
        mycVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (mycVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
