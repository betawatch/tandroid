// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
