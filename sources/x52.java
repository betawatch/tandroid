// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x52 implements o7, io5, ko5, td, qh0 {
    public final /* synthetic */ h62 a;

    public /* synthetic */ x52(h62 h62Var) {
        this.a = h62Var;
    }

    @Override // io5
    public final boolean a(MotionEvent motionEvent, z45 z45Var) {
        MotionEvent motionEvent2;
        h62 h62Var = this.a;
        if (h62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-h62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = z45Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override // qh0
    public final void b() {
        h62 h62Var = this.a;
        h62Var.w0 = false;
        h62Var.x0();
    }

    @Override // ko5
    public final void c(int i) {
        View childAt;
        h62 h62Var = this.a;
        xu xuVar = h62Var.g0;
        h62Var.r0();
        if (i != 1 || h62Var.c0 || xuVar.getChildCount() <= 0 || (childAt = xuVar.getChildAt(0)) == null) {
            return;
        }
        View G = xuVar.G(childAt);
        ef9 U = G == null ? null : xuVar.U(G);
        if (U == null || U.b() != 0) {
            return;
        }
        int M = h62Var.G0 == 0 ? 0 : ul.M(66.0f);
        int top = childAt.getTop();
        if (top < (-M)) {
            v26 d = h62Var.V.d();
            h62Var.a0 = ((lcf) a.j()).newCameraUpdateLatLngZoom((jo5) d.b, d.c);
            xuVar.A0(0, top + M, null);
        }
    }

    @Override // o7
    public final void g(int i) {
        w45 w45Var = this.a.V;
        if (w45Var != null) {
            if (i == 2) {
                w45Var.j(0);
            } else if (i == 3) {
                w45Var.j(1);
            } else if (i == 4) {
                w45Var.j(2);
            }
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        this.a.p0();
    }
}
