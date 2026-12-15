// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class w49 extends View {
    public final /* synthetic */ x49 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w49(x49 x49Var, Context context) {
        super(context);
        this.a = x49Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        x49 x49Var = this.a;
        RectF rectF = x49Var.E;
        Bitmap bitmap = x49Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(x49Var.H, (Rect) null, rectF, x49Var.y);
    }
}
