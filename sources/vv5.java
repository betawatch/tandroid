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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vv5 implements o89 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    public vv5(a89 a89Var, Context context) {
        this.b = a89Var;
        o53 o53Var = new o53(context, new t79(this));
        a89Var.O1 = o53Var;
        ((bw4) o53Var.b).t = false;
    }

    @Override // o89
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                zv5 zv5Var = (zv5) this.b;
                zq3 zq3Var = zv5Var.M;
                ((GestureDetector) zv5Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = zv5Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (zv5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(zv5Var.x);
                    if (findPointerIndex >= 0) {
                        zv5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    z89 z89Var = zv5Var.c;
                    if (z89Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    zv5Var.t(zv5Var.I, findPointerIndex, motionEvent);
                                    zv5Var.p(z89Var);
                                    zv5Var.L.removeCallbacks(zq3Var);
                                    zq3Var.run();
                                    zv5Var.L.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = zv5Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == zv5Var.x) {
                                    zv5Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    zv5Var.t(zv5Var.I, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        zv5Var.q(null, 0);
                        zv5Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // o89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View H;
        r79 r79Var;
        byte b = this.a;
        Object obj = this.b;
        wv5 wv5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                zv5 zv5Var = (zv5) obj;
                ((GestureDetector) zv5Var.R.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    zv5Var.x = motionEvent.getPointerId(0);
                    zv5Var.d = motionEvent.getX();
                    zv5Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = zv5Var.N;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    zv5Var.N = VelocityTracker.obtain();
                    if (zv5Var.c == null) {
                        ArrayList arrayList = zv5Var.J;
                        if (!arrayList.isEmpty()) {
                            View m = zv5Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    wv5 wv5Var2 = (wv5) arrayList.get(size);
                                    if (wv5Var2.e.a == m) {
                                        wv5Var = wv5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (wv5Var != null) {
                            z89 z89Var = wv5Var.e;
                            zv5Var.d -= wv5Var.r;
                            zv5Var.e -= wv5Var.s;
                            zv5Var.l(z89Var, true);
                            if (zv5Var.a.remove(z89Var.a)) {
                                zv5Var.y.a(zv5Var.L, z89Var);
                            }
                            zv5Var.q(z89Var, wv5Var.f);
                            zv5Var.t(zv5Var.I, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        zv5Var.x = -1;
                        z = false;
                        zv5Var.q(null, 0);
                        velocityTracker = zv5Var.N;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (zv5Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = zv5Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        zv5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = zv5Var.N;
                if (velocityTracker != null) {
                }
                if (zv5Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                a89 a89Var = (a89) obj;
                Rect rect = a89Var.I1;
                boolean z2 = a89Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && a89Var.P1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    a89Var.b1 = false;
                    i89 itemAnimator = a89Var.getItemAnimator();
                    if ((a89Var.m1 || itemAnimator == null || !itemAnimator.k()) && a89Var.L0(y) && (H = a89Var.H(x, y)) != null && a89Var.M0(H)) {
                        a89Var.P1 = H;
                    }
                    if (a89Var.P1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - a89Var.P1.getLeft();
                        float y2 = motionEvent.getY() - a89Var.P1.getTop();
                        ViewGroup viewGroup = (ViewGroup) a89Var.P1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    a89Var.P1 = null;
                                }
                            }
                        }
                    }
                    a89Var.Q1 = -1;
                    View view = a89Var.P1;
                    if (view != null) {
                        if (a89Var.j1) {
                            a89Var.Q1 = RecyclerView.V(view);
                        } else {
                            a89Var.Q1 = RecyclerView.U(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - a89Var.P1.getLeft(), motionEvent.getY() - a89Var.P1.getTop(), 0);
                        if (a89Var.P1.onTouchEvent(obtain)) {
                            a89Var.R1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (a89Var.P1 != null && !a89Var.R1) {
                    try {
                        a89Var.O1.e0(motionEvent);
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (a89Var.R1 || a89Var.P1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        vt4 vt4Var = new vt4(this, x3, y3, b2);
                        a89Var.g1 = vt4Var;
                        pm.i3(vt4Var, ViewConfiguration.getTapTimeout());
                        if (a89Var.P1.isEnabled()) {
                            View view2 = a89Var.P1;
                            if (a89Var.O0(view2, x3 - view2.getX(), y3 - a89Var.P1.getY())) {
                                a89Var.t1(a89Var.Q1, a89Var.P1);
                                km9 km9Var = a89Var.F1;
                                if (km9Var != null) {
                                    Drawable current = km9Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (a89Var.Z0 == null && a89Var.Y0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    a89Var.F1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                a89Var.H1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && a89Var.P1 != null) {
                    vt4 vt4Var2 = a89Var.g1;
                    if (vt4Var2 != null) {
                        pm.r(vt4Var2);
                        a89Var.g1 = null;
                    }
                    View view3 = a89Var.P1;
                    a89Var.s1(view3, 0.0f, 0.0f, false);
                    a89Var.P1 = null;
                    a89Var.R1 = false;
                    a89Var.v1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (r79Var = a89Var.a1) != null && a89Var.b1) {
                        r79Var.h();
                        a89Var.b1 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // o89
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((zv5) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((a89) obj).P0(true);
                break;
        }
    }

    public vv5(zv5 zv5Var) {
        this.b = zv5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
