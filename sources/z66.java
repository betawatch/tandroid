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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z66 implements ep9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public z66(oo9 oo9Var, Context context) {
        this.b = oo9Var;
        bl3 bl3Var = new bl3(context, new ho9(this));
        oo9Var.O1 = bl3Var;
        ((l45) bl3Var.b).t = false;
    }

    @Override // ep9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                e76 e76Var = (e76) this.b;
                u04 u04Var = e76Var.M;
                ((GestureDetector) e76Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = e76Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (e76Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(e76Var.x);
                    if (findPointerIndex >= 0) {
                        e76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    pp9 pp9Var = e76Var.c;
                    if (pp9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    e76Var.t(e76Var.I, findPointerIndex, motionEvent);
                                    e76Var.p(pp9Var);
                                    e76Var.L.removeCallbacks(u04Var);
                                    u04Var.run();
                                    e76Var.L.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = e76Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == e76Var.x) {
                                    e76Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    e76Var.t(e76Var.I, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        e76Var.q(null, 0);
                        e76Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // ep9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View H;
        fo9 fo9Var;
        byte b = this.a;
        Object obj = this.b;
        a76 a76Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                e76 e76Var = (e76) obj;
                ((GestureDetector) e76Var.R.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    e76Var.x = motionEvent.getPointerId(0);
                    e76Var.d = motionEvent.getX();
                    e76Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = e76Var.N;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    e76Var.N = VelocityTracker.obtain();
                    if (e76Var.c == null) {
                        ArrayList arrayList = e76Var.J;
                        if (!arrayList.isEmpty()) {
                            View m = e76Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    a76 a76Var2 = (a76) arrayList.get(size);
                                    if (a76Var2.e.a == m) {
                                        a76Var = a76Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (a76Var != null) {
                            pp9 pp9Var = a76Var.e;
                            e76Var.d -= a76Var.r;
                            e76Var.e -= a76Var.s;
                            e76Var.l(pp9Var, true);
                            if (e76Var.a.remove(pp9Var.a)) {
                                e76Var.y.a(e76Var.L, pp9Var);
                            }
                            e76Var.q(pp9Var, a76Var.f);
                            e76Var.t(e76Var.I, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        e76Var.x = -1;
                        z = false;
                        e76Var.q(null, 0);
                        velocityTracker = e76Var.N;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (e76Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = e76Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        e76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = e76Var.N;
                if (velocityTracker != null) {
                }
                if (e76Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                oo9 oo9Var = (oo9) obj;
                Rect rect = oo9Var.I1;
                boolean z2 = oo9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && oo9Var.P1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    oo9Var.b1 = false;
                    yo9 itemAnimator = oo9Var.getItemAnimator();
                    if ((oo9Var.m1 || itemAnimator == null || !itemAnimator.k()) && oo9Var.L0(y) && (H = oo9Var.H(x, y)) != null && oo9Var.M0(H)) {
                        oo9Var.P1 = H;
                    }
                    if (oo9Var.P1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - oo9Var.P1.getLeft();
                        float y2 = motionEvent.getY() - oo9Var.P1.getTop();
                        ViewGroup viewGroup = (ViewGroup) oo9Var.P1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    oo9Var.P1 = null;
                                }
                            }
                        }
                    }
                    oo9Var.Q1 = -1;
                    View view = oo9Var.P1;
                    if (view != null) {
                        if (oo9Var.j1) {
                            oo9Var.Q1 = RecyclerView.V(view);
                        } else {
                            oo9Var.Q1 = RecyclerView.U(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - oo9Var.P1.getLeft(), motionEvent.getY() - oo9Var.P1.getTop(), 0);
                        if (oo9Var.P1.onTouchEvent(obtain)) {
                            oo9Var.R1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (oo9Var.P1 != null && !oo9Var.R1) {
                    try {
                        oo9Var.O1.P(motionEvent);
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (oo9Var.R1 || oo9Var.P1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        e25 e25Var = new e25(this, x3, y3, b2);
                        oo9Var.g1 = e25Var;
                        an.i3(e25Var, ViewConfiguration.getTapTimeout());
                        if (oo9Var.P1.isEnabled()) {
                            View view2 = oo9Var.P1;
                            if (oo9Var.O0(view2, x3 - view2.getX(), y3 - oo9Var.P1.getY())) {
                                oo9Var.t1(oo9Var.Q1, oo9Var.P1);
                                e4a e4aVar = oo9Var.F1;
                                if (e4aVar != null) {
                                    Drawable current = e4aVar.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (oo9Var.Z0 == null && oo9Var.Y0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    oo9Var.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                oo9Var.H1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && oo9Var.P1 != null) {
                    e25 e25Var2 = oo9Var.g1;
                    if (e25Var2 != null) {
                        an.r(e25Var2);
                        oo9Var.g1 = null;
                    }
                    View view3 = oo9Var.P1;
                    oo9Var.s1(view3, 0.0f, 0.0f, false);
                    oo9Var.P1 = null;
                    oo9Var.R1 = false;
                    oo9Var.v1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (fo9Var = oo9Var.a1) != null && oo9Var.b1) {
                        fo9Var.g();
                        oo9Var.b1 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // ep9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((e76) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((oo9) obj).P0(true);
                break;
        }
    }

    public z66(e76 e76Var) {
        this.b = e76Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
