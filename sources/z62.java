// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z62 implements o7, dv5, fv5, wd, ji0 {
    public final /* synthetic */ k72 a;

    public /* synthetic */ z62(k72 k72Var) {
        this.a = k72Var;
    }

    @Override // dv5
    public final boolean a(MotionEvent motionEvent, mb5 mb5Var) {
        MotionEvent motionEvent2;
        k72 k72Var = this.a;
        if (k72Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-k72Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = mb5Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // ji0
    public final void b() {
        k72 k72Var = this.a;
        k72Var.z0 = false;
        k72Var.x0();
    }

    @Override // fv5
    public final void c(int i) {
        View childAt;
        k72 k72Var = this.a;
        ev evVar = k72Var.j0;
        k72Var.r0();
        if (i != 1 || k72Var.f0 || evVar.getChildCount() <= 0 || (childAt = evVar.getChildAt(0)) == null) {
            return;
        }
        View I = evVar.I(childAt);
        co9 W = I == null ? null : evVar.W(I);
        if (W == null || W.b() != 0) {
            return;
        }
        int M = k72Var.J0 == 0 ? 0 : cm.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            l55 d = k72Var.b0.d();
            k72Var.d0 = ((ewe) a.j()).newCameraUpdateLatLngZoom((ev5) d.b, d.a);
            evVar.C0(0, top + M, null);
        }
    }

    @Override // o7
    public final void g(int i) {
        jb5 jb5Var = this.a.b0;
        if (jb5Var != null) {
            if (i == 2) {
                jb5Var.j(0);
            } else if (i == 3) {
                jb5Var.j(1);
            } else if (i == 4) {
                jb5Var.j(2);
            }
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        this.a.p0();
    }
}
