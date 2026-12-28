// default package

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class vn0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vn0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                tn0 tn0Var = (tn0) obj;
                if (tn0Var != null) {
                    tn0Var.d.add((xn0) obj2);
                    break;
                }
                break;
            case 1:
                qfe qfeVar = (qfe) obj2;
                qfeVar.k = nn.update(qfeVar.l, (View) obj, qfeVar.k, qfeVar.b);
                break;
            default:
                gmf gmfVar = (gmf) obj2;
                fmf fmfVar = gmfVar.m;
                if (fmfVar != null) {
                    fmfVar.setPaused(!gmfVar.n);
                }
                gmfVar.a.isAttachedToWindow();
                int i = gmfVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        yv7.f(i).n(gmfVar.x0, 70);
                    }
                    gmfVar.v0 = -1;
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                xn0 xn0Var = (xn0) obj2;
                tn0 tn0Var = (tn0) obj;
                if (tn0Var != null) {
                    ArrayList arrayList = tn0Var.d;
                    arrayList.remove(xn0Var);
                    if (tn0Var.e.isEmpty() && arrayList.isEmpty()) {
                        tn0Var.n.a();
                    }
                }
                xn0Var.n = null;
                Paint paint = xn0Var.h;
                xn0Var.o = null;
                paint.setShader(null);
                break;
            case 1:
                nn.release((View) obj, ((qfe) obj2).k);
                break;
            default:
                gmf gmfVar = (gmf) obj2;
                wh2 wh2Var = gmfVar.a;
                gmfVar.o();
                gmfVar.M = false;
                gmfVar.N = 0L;
                gmfVar.s();
                xxa xxaVar = gmfVar.Z;
                if (xxaVar != null) {
                    xxaVar.d();
                    gmfVar.Z = null;
                }
                gmfVar.a0 = 1.0f;
                wh2Var.invalidate();
                if (wh2Var.getParent() instanceof View) {
                    ((View) wh2Var.getParent()).invalidate();
                }
                gmfVar.t();
                qof qofVar = gmfVar.k;
                WeakHashMap weakHashMap = qofVar.e;
                weakHashMap.remove((wh2) obj);
                if (weakHashMap.isEmpty()) {
                    qofVar.a();
                }
                wh2Var.isAttachedToWindow();
                int i = gmfVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        yv7.f(i).n(gmfVar.x0, 70);
                    }
                    gmfVar.v0 = -1;
                }
                fmf fmfVar = gmfVar.m;
                if (fmfVar != null) {
                    fmfVar.setPaused(true);
                }
                gmfVar.l.stop();
                gmfVar.H = false;
                break;
        }
    }
}
