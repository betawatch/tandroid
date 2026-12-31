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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xx5 implements gc9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public xx5(rb9 rb9Var, Context context) {
        this.b = rb9Var;
        b93 b93Var = new b93(context, new kb9(this));
        rb9Var.O1 = b93Var;
        ((vx4) b93Var.a).t = false;
    }

    @Override // gc9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                cy5 cy5Var = (cy5) this.b;
                bt3 bt3Var = cy5Var.M;
                ((GestureDetector) cy5Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = cy5Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (cy5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(cy5Var.x);
                    if (findPointerIndex >= 0) {
                        cy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    rc9 rc9Var = cy5Var.c;
                    if (rc9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    cy5Var.t(cy5Var.I, findPointerIndex, motionEvent);
                                    cy5Var.p(rc9Var);
                                    cy5Var.L.removeCallbacks(bt3Var);
                                    bt3Var.run();
                                    cy5Var.L.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = cy5Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == cy5Var.x) {
                                    cy5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    cy5Var.t(cy5Var.I, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        cy5Var.q(null, 0);
                        cy5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // gc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View H;
        ib9 ib9Var;
        byte b = this.a;
        Object obj = this.b;
        yx5 yx5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                cy5 cy5Var = (cy5) obj;
                ((GestureDetector) cy5Var.R.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    cy5Var.x = motionEvent.getPointerId(0);
                    cy5Var.d = motionEvent.getX();
                    cy5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = cy5Var.N;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    cy5Var.N = VelocityTracker.obtain();
                    if (cy5Var.c == null) {
                        ArrayList arrayList = cy5Var.J;
                        if (!arrayList.isEmpty()) {
                            View m = cy5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    yx5 yx5Var2 = (yx5) arrayList.get(size);
                                    if (yx5Var2.e.a == m) {
                                        yx5Var = yx5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (yx5Var != null) {
                            rc9 rc9Var = yx5Var.e;
                            cy5Var.d -= yx5Var.r;
                            cy5Var.e -= yx5Var.s;
                            cy5Var.l(rc9Var, true);
                            if (cy5Var.a.remove(rc9Var.a)) {
                                cy5Var.y.a(cy5Var.L, rc9Var);
                            }
                            cy5Var.q(rc9Var, yx5Var.f);
                            cy5Var.t(cy5Var.I, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        cy5Var.x = -1;
                        z = false;
                        cy5Var.q(null, 0);
                        velocityTracker = cy5Var.N;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (cy5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = cy5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        cy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = cy5Var.N;
                if (velocityTracker != null) {
                }
                if (cy5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                rb9 rb9Var = (rb9) obj;
                Rect rect = rb9Var.I1;
                boolean z2 = rb9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && rb9Var.P1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    rb9Var.b1 = false;
                    ac9 itemAnimator = rb9Var.getItemAnimator();
                    if ((rb9Var.m1 || itemAnimator == null || !itemAnimator.k()) && rb9Var.L0(y) && (H = rb9Var.H(x, y)) != null && rb9Var.M0(H)) {
                        rb9Var.P1 = H;
                    }
                    if (rb9Var.P1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - rb9Var.P1.getLeft();
                        float y2 = motionEvent.getY() - rb9Var.P1.getTop();
                        ViewGroup viewGroup = (ViewGroup) rb9Var.P1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    rb9Var.P1 = null;
                                }
                            }
                        }
                    }
                    rb9Var.Q1 = -1;
                    View view = rb9Var.P1;
                    if (view != null) {
                        if (rb9Var.j1) {
                            rb9Var.Q1 = RecyclerView.V(view);
                        } else {
                            rb9Var.Q1 = RecyclerView.U(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - rb9Var.P1.getLeft(), motionEvent.getY() - rb9Var.P1.getTop(), 0);
                        if (rb9Var.P1.onTouchEvent(obtain)) {
                            rb9Var.R1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (rb9Var.P1 != null && !rb9Var.R1) {
                    try {
                        rb9Var.O1.B(motionEvent);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (rb9Var.R1 || rb9Var.P1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        pv4 pv4Var = new pv4(this, x3, y3, b2);
                        rb9Var.g1 = pv4Var;
                        pm.i3(pv4Var, ViewConfiguration.getTapTimeout());
                        if (rb9Var.P1.isEnabled()) {
                            View view2 = rb9Var.P1;
                            if (rb9Var.O0(view2, x3 - view2.getX(), y3 - rb9Var.P1.getY())) {
                                rb9Var.t1(rb9Var.Q1, rb9Var.P1);
                                rq9 rq9Var = rb9Var.F1;
                                if (rq9Var != null) {
                                    Drawable current = rq9Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (rb9Var.Z0 == null && rb9Var.Y0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    rb9Var.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                rb9Var.H1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && rb9Var.P1 != null) {
                    pv4 pv4Var2 = rb9Var.g1;
                    if (pv4Var2 != null) {
                        pm.r(pv4Var2);
                        rb9Var.g1 = null;
                    }
                    View view3 = rb9Var.P1;
                    rb9Var.s1(view3, 0.0f, 0.0f, false);
                    rb9Var.P1 = null;
                    rb9Var.R1 = false;
                    rb9Var.v1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (ib9Var = rb9Var.a1) != null && rb9Var.b1) {
                        ib9Var.g();
                        rb9Var.b1 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // gc9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((cy5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((rb9) obj).P0(true);
                break;
        }
    }

    public xx5(cy5 cy5Var) {
        this.b = cy5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
