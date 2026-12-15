// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class x49 extends View {
    public final /* synthetic */ y49 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x49(y49 y49Var, Context context) {
        super(context);
        this.a = y49Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        y49 y49Var = this.a;
        RectF rectF = y49Var.E;
        Bitmap bitmap = y49Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(y49Var.H, (Rect) null, rectF, y49Var.y);
    }
}
