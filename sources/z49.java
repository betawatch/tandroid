// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class z49 extends View {
    public final /* synthetic */ a59 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z49(a59 a59Var, Context context) {
        super(context);
        this.a = a59Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a59 a59Var = this.a;
        RectF rectF = a59Var.E;
        Bitmap bitmap = a59Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(a59Var.H, (Rect) null, rectF, a59Var.y);
    }
}
