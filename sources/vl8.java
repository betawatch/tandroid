// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vl8 extends huc {
    private final Path t0;
    public final en0 u0;
    public final /* synthetic */ PhotoViewer v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.v0 = photoViewer;
        this.t0 = new Path();
        this.u0 = new en0(photoViewer.c0, this, 0, false);
    }

    @Override // huc
    public final void c(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        float f = -getX();
        PhotoViewer photoViewer = this.v0;
        canvas.translate(f - photoViewer.Y7.getX(), (-getY()) - photoViewer.Y7.getY());
        photoViewer.Q(canvas, this.u0, -14803426, 855638016, false, true, false);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (hqa.X && ((b = this.v0.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.v0.f0.invalidate();
        }
    }
}
