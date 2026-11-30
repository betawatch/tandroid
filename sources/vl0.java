// default package

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vl0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vl0(Object obj, Object obj2, byte b) {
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
                tl0 tl0Var = (tl0) obj;
                if (tl0Var != null) {
                    tl0Var.d.add((xl0) obj2);
                    break;
                }
                break;
            case 1:
                mob mobVar = (mob) obj2;
                mobVar.k = hm.update(mobVar.l, (View) obj, mobVar.k, mobVar.b);
                break;
            default:
                dtc dtcVar = (dtc) obj2;
                ctc ctcVar = dtcVar.m;
                if (ctcVar != null) {
                    ctcVar.setPaused(!dtcVar.n);
                }
                dtcVar.a.isAttachedToWindow();
                int i = dtcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        lq7.f(i).n(dtcVar.x0, 68);
                    }
                    dtcVar.v0 = -1;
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
                xl0 xl0Var = (xl0) obj2;
                tl0 tl0Var = (tl0) obj;
                if (tl0Var != null) {
                    ArrayList arrayList = tl0Var.d;
                    arrayList.remove(xl0Var);
                    if (tl0Var.e.isEmpty() && arrayList.isEmpty()) {
                        tl0Var.n.a();
                    }
                }
                xl0Var.n = null;
                Paint paint = xl0Var.h;
                xl0Var.o = null;
                paint.setShader(null);
                break;
            case 1:
                hm.release((View) obj, ((mob) obj2).k);
                break;
            default:
                dtc dtcVar = (dtc) obj2;
                fl1 fl1Var = dtcVar.a;
                dtcVar.f();
                dtcVar.M = false;
                dtcVar.N = 0L;
                dtcVar.k();
                pta ptaVar = dtcVar.Z;
                if (ptaVar != null) {
                    ptaVar.d();
                    dtcVar.Z = null;
                }
                dtcVar.a0 = 1.0f;
                fl1Var.invalidate();
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                }
                dtcVar.l();
                nvc nvcVar = dtcVar.k;
                WeakHashMap weakHashMap = nvcVar.e;
                weakHashMap.remove((fl1) obj);
                if (weakHashMap.isEmpty()) {
                    nvcVar.a();
                }
                fl1Var.isAttachedToWindow();
                int i = dtcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        lq7.f(i).n(dtcVar.x0, 68);
                    }
                    dtcVar.v0 = -1;
                }
                ctc ctcVar = dtcVar.m;
                if (ctcVar != null) {
                    ctcVar.setPaused(true);
                }
                dtcVar.l.stop();
                dtcVar.H = false;
                break;
        }
    }
}
