// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vq8 extends h1d {
    private final Path k0;
    public final xn0 l0;
    public final /* synthetic */ PhotoViewer m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.m0 = photoViewer;
        this.k0 = new Path();
        this.l0 = new xn0(photoViewer.f0, this, 0, false);
    }

    @Override // h1d
    public final void b(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        float f = -getX();
        PhotoViewer photoViewer = this.m0;
        canvas.translate(f - photoViewer.b8.getX(), (-getY()) - photoViewer.b8.getY());
        photoViewer.P(canvas, this.l0, -14803426, 855638016, false, true, false);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (hwa.Y && ((b = this.m0.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.m0.i0.invalidate();
        }
    }
}
