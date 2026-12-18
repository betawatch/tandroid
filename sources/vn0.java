// default package

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                y2c y2cVar = (y2c) obj2;
                y2cVar.k = cn.update(y2cVar.l, (View) obj, y2cVar.k, y2cVar.b);
                break;
            default:
                aad aadVar = (aad) obj2;
                z9d z9dVar = aadVar.m;
                if (z9dVar != null) {
                    z9dVar.setPaused(!aadVar.n);
                }
                aadVar.a.isAttachedToWindow();
                int i = aadVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        v18.f(i).n(aadVar.x0, 70);
                    }
                    aadVar.v0 = -1;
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
                cn.release((View) obj, ((y2c) obj2).k);
                break;
            default:
                aad aadVar = (aad) obj2;
                oj2 oj2Var = aadVar.a;
                aadVar.o();
                aadVar.M = false;
                aadVar.N = 0L;
                aadVar.s();
                j7b j7bVar = aadVar.Z;
                if (j7bVar != null) {
                    j7bVar.d();
                    aadVar.Z = null;
                }
                aadVar.a0 = 1.0f;
                oj2Var.invalidate();
                if (oj2Var.getParent() instanceof View) {
                    ((View) oj2Var.getParent()).invalidate();
                }
                aadVar.t();
                jcd jcdVar = aadVar.k;
                WeakHashMap weakHashMap = jcdVar.e;
                weakHashMap.remove((oj2) obj);
                if (weakHashMap.isEmpty()) {
                    jcdVar.a();
                }
                oj2Var.isAttachedToWindow();
                int i = aadVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        v18.f(i).n(aadVar.x0, 70);
                    }
                    aadVar.v0 = -1;
                }
                z9d z9dVar = aadVar.m;
                if (z9dVar != null) {
                    z9dVar.setPaused(true);
                }
                aadVar.l.stop();
                aadVar.H = false;
                break;
        }
    }
}
