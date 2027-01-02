// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z32 implements o7, kl5, ml5, te, gi0 {
    public final /* synthetic */ k42 a;

    public /* synthetic */ z32(k42 k42Var) {
        this.a = k42Var;
    }

    @Override // kl5
    public final boolean a(MotionEvent motionEvent, w35 w35Var) {
        MotionEvent motionEvent2;
        k42 k42Var = this.a;
        if (k42Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-k42Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = w35Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // gi0
    public final void b() {
        k42 k42Var = this.a;
        k42Var.z0 = false;
        k42Var.y0();
    }

    @Override // ml5
    public final void c(int i) {
        View childAt;
        k42 k42Var = this.a;
        pv pvVar = k42Var.j0;
        k42Var.s0();
        if (i != 1 || k42Var.f0 || pvVar.getChildCount() <= 0 || (childAt = pvVar.getChildAt(0)) == null) {
            return;
        }
        View I = pvVar.I(childAt);
        z89 W = I == null ? null : pvVar.W(I);
        if (W == null || W.b() != 0) {
            return;
        }
        int M = k42Var.J0 == 0 ? 0 : pm.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            by4 d = k42Var.b0.d();
            k42Var.d0 = ((qii) a.j()).newCameraUpdateLatLngZoom((ll5) d.b, d.a);
            pvVar.C0(0, top + M, null);
        }
    }

    @Override // o7
    public final void o(int i) {
        t35 t35Var = this.a.b0;
        if (t35Var != null) {
            if (i == 2) {
                t35Var.j(0);
            } else if (i == 3) {
                t35Var.j(1);
            } else if (i == 4) {
                t35Var.j(2);
            }
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        this.a.q0();
    }
}
