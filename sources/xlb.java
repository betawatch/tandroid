// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class xlb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ ylb a;

    public xlb(ylb ylbVar) {
        this.a = ylbVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        elb elbVar;
        ylb ylbVar = this.a;
        zlb zlbVar = ylbVar.f0;
        if (!ylbVar.b0 || (elbVar = zlbVar.C0) == null || zlbVar.g0 != 0 || elbVar.s || zlbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = zlbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        zlbVar.U1 = scaleFactor;
        zlbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        zlbVar.C0.setZoom(zlbVar.U1);
        ued uedVar = zlbVar.W0;
        if (uedVar != null) {
            uedVar.b(false, zlbVar.U1);
        }
        zlbVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        ylb ylbVar = this.a;
        zlb zlbVar = ylbVar.f0;
        if (zlbVar.C0 == null || zlbVar.g0 != 0 || zlbVar.L0) {
            return false;
        }
        ylbVar.b0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        ylb ylbVar = this.a;
        ylbVar.b0 = false;
        zlb zlbVar = ylbVar.f0;
        zlbVar.d(false);
        zlbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
