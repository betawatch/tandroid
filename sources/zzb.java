// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zzb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ w0c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzb(w0c w0cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = w0cVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        w0c w0cVar = this.c;
        Drawable drawable = w0cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(w0cVar.X.getLeft() - rect.left, 0, w0cVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        w0cVar.r.draw(canvas);
    }
}
