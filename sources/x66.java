// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x66 implements fo9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public x66(pn9 pn9Var, Context context) {
        this.b = pn9Var;
        al3 al3Var = new al3(context, new in9(this));
        pn9Var.O1 = al3Var;
        ((k45) al3Var.b).t = false;
    }

    @Override // fo9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                c76 c76Var = (c76) this.b;
                t04 t04Var = c76Var.M;
                ((GestureDetector) c76Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = c76Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (c76Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(c76Var.x);
                    if (findPointerIndex >= 0) {
                        c76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    qo9 qo9Var = c76Var.c;
                    if (qo9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    c76Var.t(c76Var.I, findPointerIndex, motionEvent);
                                    c76Var.p(qo9Var);
                                    c76Var.L.removeCallbacks(t04Var);
                                    t04Var.run();
                                    c76Var.L.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = c76Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == c76Var.x) {
                                    c76Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    c76Var.t(c76Var.I, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        c76Var.q(null, 0);
                        c76Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // fo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View H;
        gn9 gn9Var;
        byte b = this.a;
        Object obj = this.b;
        y66 y66Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                c76 c76Var = (c76) obj;
                ((GestureDetector) c76Var.R.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    c76Var.x = motionEvent.getPointerId(0);
                    c76Var.d = motionEvent.getX();
                    c76Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = c76Var.N;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    c76Var.N = VelocityTracker.obtain();
                    if (c76Var.c == null) {
                        ArrayList arrayList = c76Var.J;
                        if (!arrayList.isEmpty()) {
                            View m = c76Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    y66 y66Var2 = (y66) arrayList.get(size);
                                    if (y66Var2.e.a == m) {
                                        y66Var = y66Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (y66Var != null) {
                            qo9 qo9Var = y66Var.e;
                            c76Var.d -= y66Var.r;
                            c76Var.e -= y66Var.s;
                            c76Var.l(qo9Var, true);
                            if (c76Var.a.remove(qo9Var.a)) {
                                c76Var.y.a(c76Var.L, qo9Var);
                            }
                            c76Var.q(qo9Var, y66Var.f);
                            c76Var.t(c76Var.I, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        c76Var.x = -1;
                        z = false;
                        c76Var.q(null, 0);
                        velocityTracker = c76Var.N;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (c76Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = c76Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        c76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = c76Var.N;
                if (velocityTracker != null) {
                }
                if (c76Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                pn9 pn9Var = (pn9) obj;
                Rect rect = pn9Var.I1;
                boolean z2 = pn9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && pn9Var.P1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    pn9Var.b1 = false;
                    zn9 itemAnimator = pn9Var.getItemAnimator();
                    if ((pn9Var.m1 || itemAnimator == null || !itemAnimator.k()) && pn9Var.L0(y) && (H = pn9Var.H(x, y)) != null && pn9Var.M0(H)) {
                        pn9Var.P1 = H;
                    }
                    if (pn9Var.P1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - pn9Var.P1.getLeft();
                        float y2 = motionEvent.getY() - pn9Var.P1.getTop();
                        ViewGroup viewGroup = (ViewGroup) pn9Var.P1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    pn9Var.P1 = null;
                                }
                            }
                        }
                    }
                    pn9Var.Q1 = -1;
                    View view = pn9Var.P1;
                    if (view != null) {
                        if (pn9Var.j1) {
                            pn9Var.Q1 = RecyclerView.V(view);
                        } else {
                            pn9Var.Q1 = RecyclerView.U(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - pn9Var.P1.getLeft(), motionEvent.getY() - pn9Var.P1.getTop(), 0);
                        if (pn9Var.P1.onTouchEvent(obtain)) {
                            pn9Var.R1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (pn9Var.P1 != null && !pn9Var.R1) {
                    try {
                        pn9Var.O1.P(motionEvent);
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (pn9Var.R1 || pn9Var.P1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        d25 d25Var = new d25(this, x3, y3, b2);
                        pn9Var.g1 = d25Var;
                        an.i3(d25Var, ViewConfiguration.getTapTimeout());
                        if (pn9Var.P1.isEnabled()) {
                            View view2 = pn9Var.P1;
                            if (pn9Var.O0(view2, x3 - view2.getX(), y3 - pn9Var.P1.getY())) {
                                pn9Var.t1(pn9Var.Q1, pn9Var.P1);
                                f3a f3aVar = pn9Var.F1;
                                if (f3aVar != null) {
                                    Drawable current = f3aVar.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (pn9Var.Z0 == null && pn9Var.Y0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    pn9Var.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                pn9Var.H1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && pn9Var.P1 != null) {
                    d25 d25Var2 = pn9Var.g1;
                    if (d25Var2 != null) {
                        an.r(d25Var2);
                        pn9Var.g1 = null;
                    }
                    View view3 = pn9Var.P1;
                    pn9Var.s1(view3, 0.0f, 0.0f, false);
                    pn9Var.P1 = null;
                    pn9Var.R1 = false;
                    pn9Var.v1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (gn9Var = pn9Var.a1) != null && pn9Var.b1) {
                        gn9Var.g();
                        pn9Var.b1 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // fo9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((c76) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((pn9) obj).P0(true);
                break;
        }
    }

    public x66(c76 c76Var) {
        this.b = c76Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
