// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x52 implements o7, lq5, nq5, vd, xh0 {
    public final /* synthetic */ i62 a;

    public /* synthetic */ x52(i62 i62Var) {
        this.a = i62Var;
    }

    @Override // lq5
    public final boolean a(MotionEvent motionEvent, y65 y65Var) {
        MotionEvent motionEvent2;
        i62 i62Var = this.a;
        if (i62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-i62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = y65Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // xh0
    public final void b() {
        i62 i62Var = this.a;
        i62Var.w0 = false;
        i62Var.y0();
    }

    @Override // nq5
    public final void c(int i) {
        View childAt;
        i62 i62Var = this.a;
        cv cvVar = i62Var.g0;
        i62Var.s0();
        if (i != 1 || i62Var.c0 || cvVar.getChildCount() <= 0 || (childAt = cvVar.getChildAt(0)) == null) {
            return;
        }
        View H = cvVar.H(childAt);
        hh9 V = H == null ? null : cvVar.V(H);
        if (V == null || V.b() != 0) {
            return;
        }
        int M = i62Var.G0 == 0 ? 0 : bm.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            k15 d = i62Var.V.d();
            i62Var.a0 = ((cff) a.j()).newCameraUpdateLatLngZoom((mq5) d.b, d.a);
            cvVar.B0(0, top + M, null);
        }
    }

    @Override // o7
    public final void l(int i) {
        v65 v65Var = this.a.V;
        if (v65Var != null) {
            if (i == 2) {
                v65Var.j(0);
            } else if (i == 3) {
                v65Var.j(1);
            } else if (i == 4) {
                v65Var.j(2);
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.q0();
    }
}
