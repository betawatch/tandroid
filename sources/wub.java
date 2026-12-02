// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wub extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ uvb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wub(uvb uvbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = uvbVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        uvb uvbVar = this.c;
        Drawable drawable = uvbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(uvbVar.X.getLeft() - rect.left, 0, uvbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        uvbVar.r.draw(canvas);
    }
}
