// default package

import android.view.ScaleGestureDetector;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class zjb extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ akb a;

    public zjb(akb akbVar) {
        this.a = akbVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        gjb gjbVar;
        akb akbVar = this.a;
        bkb bkbVar = akbVar.e0;
        if (!akbVar.a0 || (gjbVar = bkbVar.C0) == null || bkbVar.g0 != 0 || gjbVar.s || bkbVar.B0.getFilledProgress() >= 1.0f) {
            return false;
        }
        float scaleFactor = bkbVar.U1 + ((scaleGestureDetector.getScaleFactor() - 1.0f) * 0.75f);
        bkbVar.U1 = scaleFactor;
        bkbVar.U1 = Utilities.i(scaleFactor, 1.0f, 0.0f);
        bkbVar.C0.setZoom(bkbVar.U1);
        ocd ocdVar = bkbVar.W0;
        if (ocdVar != null) {
            ocdVar.b(false, bkbVar.U1);
        }
        bkbVar.j0(true);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        akb akbVar = this.a;
        bkb bkbVar = akbVar.e0;
        if (bkbVar.C0 == null || bkbVar.g0 != 0 || bkbVar.L0) {
            return false;
        }
        akbVar.a0 = true;
        return super.onScaleBegin(scaleGestureDetector);
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        akb akbVar = this.a;
        akbVar.a0 = false;
        bkb bkbVar = akbVar.e0;
        bkbVar.d(false);
        bkbVar.c();
        super.onScaleEnd(scaleGestureDetector);
    }
}
