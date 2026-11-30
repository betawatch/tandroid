// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class xx8 extends View {
    public final /* synthetic */ yx8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx8(yx8 yx8Var, Context context) {
        super(context);
        this.a = yx8Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        yx8 yx8Var = this.a;
        RectF rectF = yx8Var.E;
        Bitmap bitmap = yx8Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(yx8Var.H, (Rect) null, rectF, yx8Var.y);
    }
}
