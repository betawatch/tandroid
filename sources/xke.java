// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xke extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ ple c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xke(ple pleVar, Context context, int i, Rect rect) {
        super(context);
        this.c = pleVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ple pleVar = this.c;
        Drawable drawable = pleVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(pleVar.a0.getLeft() - rect.left, 0, pleVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        pleVar.r.draw(canvas);
    }
}
