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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vz5 implements of9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public vz5(ye9 ye9Var, Context context) {
        this.b = ye9Var;
        fj4 fj4Var = new fj4(context, new re9(this));
        ye9Var.L1 = fj4Var;
        ((sy4) fj4Var.b).t = false;
    }

    @Override // of9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                a06 a06Var = (a06) this.b;
                ow3 ow3Var = a06Var.J;
                ((GestureDetector) a06Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = a06Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (a06Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(a06Var.x);
                    if (findPointerIndex >= 0) {
                        a06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    zf9 zf9Var = a06Var.c;
                    if (zf9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    a06Var.t(a06Var.F, findPointerIndex, motionEvent);
                                    a06Var.p(zf9Var);
                                    a06Var.I.removeCallbacks(ow3Var);
                                    ow3Var.run();
                                    a06Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = a06Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == a06Var.x) {
                                    a06Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    a06Var.t(a06Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        a06Var.q(null, 0);
                        a06Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        pe9 pe9Var;
        byte b = this.a;
        Object obj = this.b;
        wz5 wz5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                a06 a06Var = (a06) obj;
                ((GestureDetector) a06Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    a06Var.x = motionEvent.getPointerId(0);
                    a06Var.d = motionEvent.getX();
                    a06Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = a06Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    a06Var.K = VelocityTracker.obtain();
                    if (a06Var.c == null) {
                        ArrayList arrayList = a06Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = a06Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    wz5 wz5Var2 = (wz5) arrayList.get(size);
                                    if (wz5Var2.e.a == m) {
                                        wz5Var = wz5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (wz5Var != null) {
                            zf9 zf9Var = wz5Var.e;
                            a06Var.d -= wz5Var.r;
                            a06Var.e -= wz5Var.s;
                            a06Var.l(zf9Var, true);
                            if (a06Var.a.remove(zf9Var.a)) {
                                a06Var.y.a(a06Var.I, zf9Var);
                            }
                            a06Var.q(zf9Var, wz5Var.f);
                            a06Var.t(a06Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        a06Var.x = -1;
                        z = false;
                        a06Var.q(null, 0);
                        velocityTracker = a06Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (a06Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = a06Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        a06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = a06Var.K;
                if (velocityTracker != null) {
                }
                if (a06Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                ye9 ye9Var = (ye9) obj;
                Rect rect = ye9Var.F1;
                boolean z2 = ye9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && ye9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    ye9Var.Y0 = false;
                    if9 itemAnimator = ye9Var.getItemAnimator();
                    if ((ye9Var.j1 || itemAnimator == null || !itemAnimator.k()) && ye9Var.J0(y) && (F = ye9Var.F(x, y)) != null && ye9Var.K0(F)) {
                        ye9Var.M1 = F;
                    }
                    if (ye9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - ye9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - ye9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) ye9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    ye9Var.M1 = null;
                                }
                            }
                        }
                    }
                    ye9Var.N1 = -1;
                    View view = ye9Var.M1;
                    if (view != null) {
                        if (ye9Var.g1) {
                            ye9Var.N1 = RecyclerView.T(view);
                        } else {
                            ye9Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - ye9Var.M1.getLeft(), motionEvent.getY() - ye9Var.M1.getTop(), 0);
                        if (ye9Var.M1.onTouchEvent(obtain)) {
                            ye9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (ye9Var.M1 != null && !ye9Var.O1) {
                    try {
                        ye9Var.L1.U(motionEvent);
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (ye9Var.O1 || ye9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        lw4 lw4Var = new lw4(this, x3, y3, b2);
                        ye9Var.d1 = lw4Var;
                        am.g3(lw4Var, ViewConfiguration.getTapTimeout());
                        if (ye9Var.M1.isEnabled()) {
                            View view2 = ye9Var.M1;
                            if (ye9Var.M0(view2, x3 - view2.getX(), y3 - ye9Var.M1.getY())) {
                                ye9Var.s1(ye9Var.N1, ye9Var.M1);
                                pg0 pg0Var = ye9Var.C1;
                                if (pg0Var != null) {
                                    Drawable current = pg0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (ye9Var.W0 == null && ye9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    ye9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                ye9Var.F1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && ye9Var.M1 != null) {
                    lw4 lw4Var2 = ye9Var.d1;
                    if (lw4Var2 != null) {
                        am.r(lw4Var2);
                        ye9Var.d1 = null;
                    }
                    View view3 = ye9Var.M1;
                    ye9Var.r1(view3, 0.0f, 0.0f, false);
                    ye9Var.M1 = null;
                    ye9Var.O1 = false;
                    ye9Var.u1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (pe9Var = ye9Var.X0) != null && ye9Var.Y0) {
                        pe9Var.g();
                        ye9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // of9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((a06) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((ye9) obj).N0(true);
                break;
        }
    }

    public vz5(a06 a06Var) {
        this.b = a06Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
