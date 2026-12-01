// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ wc() {
        this.a = (byte) 8;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((ly) this.b).c(null);
                break;
            case 1:
                ((qy8) this.b).b(view);
                break;
            case 2:
                ((qc0) this.b).b.I();
                break;
            case 3:
                em0 em0Var = (em0) this.b;
                ArrayList arrayList = em0Var.c;
                arrayList.clear();
                for (View view2 = em0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                j22 j22Var = (j22) this.b;
                viewTreeObserver.addOnPreDrawListener(j22Var.a4);
                j22Var.S0(true);
                break;
            case 7:
                ((uq2) this.b).a();
                break;
            case 8:
                nr7.e().b((rw2) this.b, nr7.l4);
                break;
            case 9:
                ((od7) this.b).run();
                break;
            case 10:
                ((e05) this.b).l.a();
                break;
            case 11:
                ((rq5) this.b).b.I();
                break;
            case 12:
                ((hz7) this.b).f.I();
                break;
            case 13:
                tl tlVar = ((k88) this.b).i;
                if (tlVar != null) {
                    tlVar.a();
                    break;
                }
                break;
            case 14:
                tf9 tf9Var = (tf9) this.b;
                tl tlVar2 = tf9Var.t;
                if (tlVar2 != null) {
                    tlVar2.a();
                }
                tl tlVar3 = tf9Var.u;
                if (tlVar3 != null) {
                    tlVar3.a();
                    break;
                }
                break;
            case 15:
                oh9 oh9Var = (oh9) this.b;
                mh9 mh9Var = oh9Var.b0;
                if (mh9Var != null) {
                    mh9Var.b(oh9Var.c);
                    break;
                }
                break;
            case 16:
                uh9 uh9Var = (uh9) this.b;
                sh9 sh9Var = uh9Var.b0;
                if (sh9Var != null) {
                    sh9Var.b(uh9Var.c);
                    break;
                }
                break;
            case 17:
                xh9 xh9Var = (xh9) this.b;
                vh9 vh9Var = xh9Var.b0;
                if (vh9Var != null) {
                    vh9Var.b(xh9Var.c);
                    break;
                }
                break;
            case 18:
                break;
            case 19:
                lga lgaVar = (lga) this.b;
                lgaVar.h.a();
                lgaVar.n.a();
                break;
            case 20:
                break;
            case 21:
                ArrayList arrayList2 = ((iza) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    gza gzaVar = (gza) obj;
                    if (gzaVar.c) {
                        gzaVar.d.I();
                    }
                }
                break;
            default:
                gs9 gs9Var = (gs9) this.b;
                aoc aocVar = (aoc) gs9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) gs9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) gs9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) gs9Var.d).removeOnPreDrawListener(aocVar);
                        }
                        gs9Var.d = null;
                    }
                    gs9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(aocVar);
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
                ((ly) this.b).b(null);
                break;
            case 1:
                ((qy8) this.b).o(view);
                break;
            case 2:
                ((qc0) this.b).b.K();
                break;
            case 3:
                ((em0) this.b).c.clear();
                break;
            case 4:
                h31 h31Var = (h31) this.b;
                h31Var.e.removeOnAttachStateChangeListener(this);
                h31Var.c(0L, false);
                break;
            case 5:
                td1 td1Var = (td1) this.b;
                ViewTreeObserver viewTreeObserver = td1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        td1Var.O = view.getViewTreeObserver();
                    }
                    td1Var.O.removeGlobalOnLayoutListener(td1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                j22 j22Var = (j22) this.b;
                viewTreeObserver2.removeOnPreDrawListener(j22Var.a4);
                j22Var.S0(false);
                break;
            case 7:
                ((uq2) this.b).b();
                break;
            case 8:
                nr7.e().n((rw2) this.b, nr7.l4);
                break;
            case 9:
                break;
            case 10:
                ((e05) this.b).l.b();
                break;
            case 11:
                ((rq5) this.b).b.K();
                break;
            case 12:
                ((hz7) this.b).f.K();
                break;
            case 13:
                tl tlVar = ((k88) this.b).i;
                if (tlVar != null) {
                    tlVar.b();
                    break;
                }
                break;
            case 14:
                tf9 tf9Var = (tf9) this.b;
                tl tlVar2 = tf9Var.t;
                if (tlVar2 != null) {
                    tlVar2.b();
                }
                tl tlVar3 = tf9Var.u;
                if (tlVar3 != null) {
                    tlVar3.a();
                    break;
                }
                break;
            case 15:
                oh9 oh9Var = (oh9) this.b;
                mh9 mh9Var = oh9Var.b0;
                if (mh9Var != null) {
                    mh9Var.o(oh9Var.c);
                    break;
                }
                break;
            case 16:
                uh9 uh9Var = (uh9) this.b;
                sh9 sh9Var = uh9Var.b0;
                if (sh9Var != null) {
                    sh9Var.o(uh9Var.c);
                    break;
                }
                break;
            case 17:
                xh9 xh9Var = (xh9) this.b;
                vh9 vh9Var = xh9Var.b0;
                if (vh9Var != null) {
                    vh9Var.o(xh9Var.c);
                    break;
                }
                break;
            case 18:
                view.removeCallbacks((Runnable) ((m3a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 19:
                lga lgaVar = (lga) this.b;
                lgaVar.h.b();
                lgaVar.n.b();
                break;
            case 20:
                tva tvaVar = (tva) this.b;
                ViewTreeObserver viewTreeObserver3 = tvaVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        tvaVar.F = view.getViewTreeObserver();
                    }
                    tvaVar.F.removeGlobalOnLayoutListener(tvaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 21:
                ArrayList arrayList = ((iza) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((gza) obj).a();
                }
                break;
            default:
                gs9 gs9Var = (gs9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) gs9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) gs9Var.d).removeOnPreDrawListener((aoc) gs9Var.c);
                    }
                    gs9Var.d = null;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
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
