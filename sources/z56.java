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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z56 implements rn9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public z56(bn9 bn9Var, Context context) {
        this.b = bn9Var;
        kn4 kn4Var = new kn4(context, new um9(this));
        bn9Var.O1 = kn4Var;
        ((m35) kn4Var.a).t = false;
    }

    @Override // rn9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                e66 e66Var = (e66) this.b;
                rz3 rz3Var = e66Var.M;
                ((GestureDetector) e66Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = e66Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (e66Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(e66Var.x);
                    if (findPointerIndex >= 0) {
                        e66Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    co9 co9Var = e66Var.c;
                    if (co9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    e66Var.t(e66Var.I, findPointerIndex, motionEvent);
                                    e66Var.p(co9Var);
                                    e66Var.L.removeCallbacks(rz3Var);
                                    rz3Var.run();
                                    e66Var.L.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = e66Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == e66Var.x) {
                                    e66Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    e66Var.t(e66Var.I, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        e66Var.q(null, 0);
                        e66Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // rn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View H;
        sm9 sm9Var;
        byte b = this.a;
        Object obj = this.b;
        a66 a66Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                e66 e66Var = (e66) obj;
                ((GestureDetector) e66Var.R.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    e66Var.x = motionEvent.getPointerId(0);
                    e66Var.d = motionEvent.getX();
                    e66Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = e66Var.N;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    e66Var.N = VelocityTracker.obtain();
                    if (e66Var.c == null) {
                        ArrayList arrayList = e66Var.J;
                        if (!arrayList.isEmpty()) {
                            View m = e66Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    a66 a66Var2 = (a66) arrayList.get(size);
                                    if (a66Var2.e.a == m) {
                                        a66Var = a66Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (a66Var != null) {
                            co9 co9Var = a66Var.e;
                            e66Var.d -= a66Var.r;
                            e66Var.e -= a66Var.s;
                            e66Var.l(co9Var, true);
                            if (e66Var.a.remove(co9Var.a)) {
                                e66Var.y.a(e66Var.L, co9Var);
                            }
                            e66Var.q(co9Var, a66Var.f);
                            e66Var.t(e66Var.I, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        e66Var.x = -1;
                        z = false;
                        e66Var.q(null, 0);
                        velocityTracker = e66Var.N;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (e66Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = e66Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        e66Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = e66Var.N;
                if (velocityTracker != null) {
                }
                if (e66Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                bn9 bn9Var = (bn9) obj;
                Rect rect = bn9Var.I1;
                boolean z2 = bn9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && bn9Var.P1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    bn9Var.b1 = false;
                    ln9 itemAnimator = bn9Var.getItemAnimator();
                    if ((bn9Var.m1 || itemAnimator == null || !itemAnimator.k()) && bn9Var.K0(y) && (H = bn9Var.H(x, y)) != null && bn9Var.L0(H)) {
                        bn9Var.P1 = H;
                    }
                    if (bn9Var.P1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - bn9Var.P1.getLeft();
                        float y2 = motionEvent.getY() - bn9Var.P1.getTop();
                        ViewGroup viewGroup = (ViewGroup) bn9Var.P1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    bn9Var.P1 = null;
                                }
                            }
                        }
                    }
                    bn9Var.Q1 = -1;
                    View view = bn9Var.P1;
                    if (view != null) {
                        if (bn9Var.j1) {
                            bn9Var.Q1 = RecyclerView.V(view);
                        } else {
                            bn9Var.Q1 = RecyclerView.U(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - bn9Var.P1.getLeft(), motionEvent.getY() - bn9Var.P1.getTop(), 0);
                        if (bn9Var.P1.onTouchEvent(obtain)) {
                            bn9Var.R1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (bn9Var.P1 != null && !bn9Var.R1) {
                    try {
                        bn9Var.O1.u(motionEvent);
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (bn9Var.R1 || bn9Var.P1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        f15 f15Var = new f15(this, x3, y3, b2);
                        bn9Var.g1 = f15Var;
                        cm.g3(f15Var, ViewConfiguration.getTapTimeout());
                        if (bn9Var.P1.isEnabled()) {
                            View view2 = bn9Var.P1;
                            if (bn9Var.N0(view2, x3 - view2.getX(), y3 - bn9Var.P1.getY())) {
                                bn9Var.s1(bn9Var.Q1, bn9Var.P1);
                                w2a w2aVar = bn9Var.F1;
                                if (w2aVar != null) {
                                    Drawable current = w2aVar.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (bn9Var.Z0 == null && bn9Var.Y0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    bn9Var.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                bn9Var.F1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && bn9Var.P1 != null) {
                    f15 f15Var2 = bn9Var.g1;
                    if (f15Var2 != null) {
                        cm.r(f15Var2);
                        bn9Var.g1 = null;
                    }
                    View view3 = bn9Var.P1;
                    bn9Var.r1(view3, 0.0f, 0.0f, false);
                    bn9Var.P1 = null;
                    bn9Var.R1 = false;
                    bn9Var.u1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (sm9Var = bn9Var.a1) != null && bn9Var.b1) {
                        sm9Var.e();
                        bn9Var.b1 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // rn9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((e66) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((bn9) obj).O0(true);
                break;
        }
    }

    public z56(e66 e66Var) {
        this.b = e66Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
