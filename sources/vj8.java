// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vj8 extends kdf {
    private final Path w0;
    public final xn0 x0;
    public final /* synthetic */ PhotoViewer y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.y0 = photoViewer;
        this.w0 = new Path();
        this.x0 = new xn0(photoViewer.f0, this, 0, false);
    }

    @Override // kdf
    public final void c(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        float f = -getX();
        PhotoViewer photoViewer = this.y0;
        canvas.translate(f - photoViewer.b8.getX(), (-getY()) - photoViewer.b8.getY());
        photoViewer.P(canvas, this.x0, -14803426, 855638016, false, true, false);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (fna.X && ((b = this.y0.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.y0.i0.invalidate();
        }
    }
}
