// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vc8 implements j05, kl0 {
    public final xl0 a;
    public final /* synthetic */ PhotoViewer b;

    public vc8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new xl0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override // kl0
    public final jl0 b() {
        jl0 jl0Var = new jl0(this, this, this);
        this.b.a0.add(jl0Var);
        return jl0Var;
    }

    @Override // j05
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.P(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // kl0
    public final void c(jl0 jl0Var) {
    }
}
