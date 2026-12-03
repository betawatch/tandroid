// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xf8 implements x25, im0 {
    public final vm0 a;
    public final /* synthetic */ PhotoViewer b;

    public xf8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new vm0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override // im0
    public final hm0 b() {
        hm0 hm0Var = new hm0(this, this, this);
        this.b.a0.add(hm0Var);
        return hm0Var;
    }

    @Override // x25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // im0
    public final void c(hm0 hm0Var) {
    }
}
