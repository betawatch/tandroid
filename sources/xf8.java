// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xf8 implements w25, hm0 {
    public final um0 a;
    public final /* synthetic */ PhotoViewer b;

    public xf8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new um0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override // hm0
    public final gm0 b() {
        gm0 gm0Var = new gm0(this, this, this);
        this.b.a0.add(gm0Var);
        return gm0Var;
    }

    @Override // w25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // hm0
    public final void c(gm0 gm0Var) {
    }
}
