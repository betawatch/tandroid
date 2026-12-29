// default package

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                mie mieVar = (mie) obj2;
                mieVar.k = nn.update(mieVar.l, (View) obj, mieVar.k, mieVar.b);
                break;
            default:
                aqf aqfVar = (aqf) obj2;
                zpf zpfVar = aqfVar.m;
                if (zpfVar != null) {
                    zpfVar.setPaused(!aqfVar.n);
                }
                aqfVar.a.isAttachedToWindow();
                int i = aqfVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ex7.f(i).n(aqfVar.x0, 70);
                    }
                    aqfVar.v0 = -1;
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
                nn.release((View) obj, ((mie) obj2).k);
                break;
            default:
                aqf aqfVar = (aqf) obj2;
                xh2 xh2Var = aqfVar.a;
                aqfVar.o();
                aqfVar.M = false;
                aqfVar.N = 0L;
                aqfVar.s();
                sza szaVar = aqfVar.Z;
                if (szaVar != null) {
                    szaVar.d();
                    aqfVar.Z = null;
                }
                aqfVar.a0 = 1.0f;
                xh2Var.invalidate();
                if (xh2Var.getParent() instanceof View) {
                    ((View) xh2Var.getParent()).invalidate();
                }
                aqfVar.t();
                ksf ksfVar = aqfVar.k;
                WeakHashMap weakHashMap = ksfVar.e;
                weakHashMap.remove((xh2) obj);
                if (weakHashMap.isEmpty()) {
                    ksfVar.a();
                }
                xh2Var.isAttachedToWindow();
                int i = aqfVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        ex7.f(i).n(aqfVar.x0, 70);
                    }
                    aqfVar.v0 = -1;
                }
                zpf zpfVar = aqfVar.m;
                if (zpfVar != null) {
                    zpfVar.setPaused(true);
                }
                aqfVar.l.stop();
                aqfVar.H = false;
                break;
        }
    }
}
