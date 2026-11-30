// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ wc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((yx) this.b).c(null);
                break;
            case 1:
                ((ew8) this.b).b(view);
                break;
            case 2:
                ((gc0) this.b).b.I();
                break;
            case 3:
                tl0 tl0Var = (tl0) this.b;
                ArrayList arrayList = tl0Var.c;
                arrayList.clear();
                for (View view2 = tl0Var.b; view2 != null; view2 = (View) view2.getParent()) {
                    arrayList.add(0, view2);
                    if (!(view2.getParent() instanceof View)) {
                        break;
                    }
                }
                break;
            case 4:
            case 5:
                break;
            case 6:
                ((aq2) this.b).a();
                break;
            case 7:
                ep7.e().b((wv2) this.b, ep7.l4);
                break;
            case 8:
                ((lb7) this.b).run();
                break;
            case 9:
                ((my4) this.b).l.a();
                break;
            case 10:
                ((qo5) this.b).b.I();
                break;
            case 11:
                ((ww7) this.b).f.I();
                break;
            case 12:
                tl tlVar = ((a68) this.b).i;
                if (tlVar != null) {
                    tlVar.a();
                    break;
                }
                break;
            case 13:
                id9 id9Var = (id9) this.b;
                tl tlVar2 = id9Var.t;
                if (tlVar2 != null) {
                    tlVar2.a();
                }
                tl tlVar3 = id9Var.u;
                if (tlVar3 != null) {
                    tlVar3.a();
                    break;
                }
                break;
            case 14:
                df9 df9Var = (df9) this.b;
                bf9 bf9Var = df9Var.b0;
                if (bf9Var != null) {
                    bf9Var.b(df9Var.c);
                    break;
                }
                break;
            case 15:
                jf9 jf9Var = (jf9) this.b;
                hf9 hf9Var = jf9Var.b0;
                if (hf9Var != null) {
                    hf9Var.b(jf9Var.c);
                    break;
                }
                break;
            case 16:
                mf9 mf9Var = (mf9) this.b;
                kf9 kf9Var = mf9Var.b0;
                if (kf9Var != null) {
                    kf9Var.b(mf9Var.c);
                    break;
                }
                break;
            case 17:
                break;
            case 18:
                bea beaVar = (bea) this.b;
                beaVar.h.a();
                beaVar.n.a();
                break;
            case 19:
                break;
            case 20:
                ArrayList arrayList2 = ((wwa) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    uwa uwaVar = (uwa) obj;
                    if (uwaVar.c) {
                        uwaVar.d.I();
                    }
                }
                break;
            default:
                uq9 uq9Var = (uq9) this.b;
                plc plcVar = (plc) uq9Var.c;
                ViewTreeObserver viewTreeObserver = ((View) uq9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver2 = (ViewTreeObserver) uq9Var.d;
                if (viewTreeObserver2 != viewTreeObserver) {
                    if (viewTreeObserver2 != null) {
                        if (viewTreeObserver2.isAlive()) {
                            ((ViewTreeObserver) uq9Var.d).removeOnPreDrawListener(plcVar);
                        }
                        uq9Var.d = null;
                    }
                    uq9Var.d = viewTreeObserver;
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnPreDrawListener(plcVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((yx) this.b).b(null);
                break;
            case 1:
                ((ew8) this.b).o(view);
                break;
            case 2:
                ((gc0) this.b).b.K();
                break;
            case 3:
                ((tl0) this.b).c.clear();
                break;
            case 4:
                w21 w21Var = (w21) this.b;
                w21Var.e.removeOnAttachStateChangeListener(this);
                w21Var.c(0L, false);
                break;
            case 5:
                hd1 hd1Var = (hd1) this.b;
                ViewTreeObserver viewTreeObserver = hd1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        hd1Var.O = view.getViewTreeObserver();
                    }
                    hd1Var.O.removeGlobalOnLayoutListener(hd1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 6:
                ((aq2) this.b).b();
                break;
            case 7:
                ep7.e().n((wv2) this.b, ep7.l4);
                break;
            case 8:
                break;
            case 9:
                ((my4) this.b).l.b();
                break;
            case 10:
                ((qo5) this.b).b.K();
                break;
            case 11:
                ((ww7) this.b).f.K();
                break;
            case 12:
                tl tlVar = ((a68) this.b).i;
                if (tlVar != null) {
                    tlVar.b();
                    break;
                }
                break;
            case 13:
                id9 id9Var = (id9) this.b;
                tl tlVar2 = id9Var.t;
                if (tlVar2 != null) {
                    tlVar2.b();
                }
                tl tlVar3 = id9Var.u;
                if (tlVar3 != null) {
                    tlVar3.a();
                    break;
                }
                break;
            case 14:
                df9 df9Var = (df9) this.b;
                bf9 bf9Var = df9Var.b0;
                if (bf9Var != null) {
                    bf9Var.o(df9Var.c);
                    break;
                }
                break;
            case 15:
                jf9 jf9Var = (jf9) this.b;
                hf9 hf9Var = jf9Var.b0;
                if (hf9Var != null) {
                    hf9Var.o(jf9Var.c);
                    break;
                }
                break;
            case 16:
                mf9 mf9Var = (mf9) this.b;
                kf9 kf9Var = mf9Var.b0;
                if (kf9Var != null) {
                    kf9Var.o(mf9Var.c);
                    break;
                }
                break;
            case 17:
                view.removeCallbacks((Runnable) ((d1a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 18:
                bea beaVar = (bea) this.b;
                beaVar.h.b();
                beaVar.n.b();
                break;
            case 19:
                hta htaVar = (hta) this.b;
                ViewTreeObserver viewTreeObserver2 = htaVar.F;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        htaVar.F = view.getViewTreeObserver();
                    }
                    htaVar.F.removeGlobalOnLayoutListener(htaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 20:
                ArrayList arrayList = ((wwa) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((uwa) obj).a();
                }
                break;
            default:
                uq9 uq9Var = (uq9) this.b;
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) uq9Var.d;
                if (viewTreeObserver3 != null) {
                    if (viewTreeObserver3.isAlive()) {
                        ((ViewTreeObserver) uq9Var.d).removeOnPreDrawListener((plc) uq9Var.c);
                    }
                    uq9Var.d = null;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wc() {
        this.a = (byte) 7;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }
}
