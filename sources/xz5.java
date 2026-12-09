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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xz5 implements xf9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public xz5(hf9 hf9Var, Context context) {
        this.b = hf9Var;
        so4 so4Var = new so4(context, new af9(this));
        hf9Var.L1 = so4Var;
        ((uy4) so4Var.b).t = false;
    }

    @Override // xf9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                c06 c06Var = (c06) this.b;
                qw3 qw3Var = c06Var.J;
                ((GestureDetector) c06Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = c06Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (c06Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(c06Var.x);
                    if (findPointerIndex >= 0) {
                        c06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    ig9 ig9Var = c06Var.c;
                    if (ig9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    c06Var.t(c06Var.F, findPointerIndex, motionEvent);
                                    c06Var.p(ig9Var);
                                    c06Var.I.removeCallbacks(qw3Var);
                                    qw3Var.run();
                                    c06Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = c06Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == c06Var.x) {
                                    c06Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    c06Var.t(c06Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        c06Var.q(null, 0);
                        c06Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // xf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View F;
        ye9 ye9Var;
        byte b = this.a;
        Object obj = this.b;
        yz5 yz5Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                c06 c06Var = (c06) obj;
                ((GestureDetector) c06Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    c06Var.x = motionEvent.getPointerId(0);
                    c06Var.d = motionEvent.getX();
                    c06Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = c06Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    c06Var.K = VelocityTracker.obtain();
                    if (c06Var.c == null) {
                        ArrayList arrayList = c06Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = c06Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    yz5 yz5Var2 = (yz5) arrayList.get(size);
                                    if (yz5Var2.e.a == m) {
                                        yz5Var = yz5Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (yz5Var != null) {
                            ig9 ig9Var = yz5Var.e;
                            c06Var.d -= yz5Var.r;
                            c06Var.e -= yz5Var.s;
                            c06Var.l(ig9Var, true);
                            if (c06Var.a.remove(ig9Var.a)) {
                                c06Var.y.a(c06Var.I, ig9Var);
                            }
                            c06Var.q(ig9Var, yz5Var.f);
                            c06Var.t(c06Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        c06Var.x = -1;
                        z = false;
                        c06Var.q(null, 0);
                        velocityTracker = c06Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (c06Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = c06Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        c06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = c06Var.K;
                if (velocityTracker != null) {
                }
                if (c06Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                hf9 hf9Var = (hf9) obj;
                Rect rect = hf9Var.F1;
                boolean z2 = hf9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && hf9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    hf9Var.Y0 = false;
                    rf9 itemAnimator = hf9Var.getItemAnimator();
                    if ((hf9Var.j1 || itemAnimator == null || !itemAnimator.k()) && hf9Var.J0(y) && (F = hf9Var.F(x, y)) != null && hf9Var.K0(F)) {
                        hf9Var.M1 = F;
                    }
                    if (hf9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - hf9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - hf9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) hf9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    hf9Var.M1 = null;
                                }
                            }
                        }
                    }
                    hf9Var.N1 = -1;
                    View view = hf9Var.M1;
                    if (view != null) {
                        if (hf9Var.g1) {
                            hf9Var.N1 = RecyclerView.T(view);
                        } else {
                            hf9Var.N1 = RecyclerView.S(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - hf9Var.M1.getLeft(), motionEvent.getY() - hf9Var.M1.getTop(), 0);
                        if (hf9Var.M1.onTouchEvent(obtain)) {
                            hf9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (hf9Var.M1 != null && !hf9Var.O1) {
                    try {
                        hf9Var.L1.I(motionEvent);
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (hf9Var.O1 || hf9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        nw4 nw4Var = new nw4(this, x3, y3, b2);
                        hf9Var.d1 = nw4Var;
                        bm.g3(nw4Var, ViewConfiguration.getTapTimeout());
                        if (hf9Var.M1.isEnabled()) {
                            View view2 = hf9Var.M1;
                            if (hf9Var.M0(view2, x3 - view2.getX(), y3 - hf9Var.M1.getY())) {
                                hf9Var.s1(hf9Var.N1, hf9Var.M1);
                                pg0 pg0Var = hf9Var.C1;
                                if (pg0Var != null) {
                                    Drawable current = pg0Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (hf9Var.W0 == null && hf9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    hf9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                hf9Var.F1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && hf9Var.M1 != null) {
                    nw4 nw4Var2 = hf9Var.d1;
                    if (nw4Var2 != null) {
                        bm.r(nw4Var2);
                        hf9Var.d1 = null;
                    }
                    View view3 = hf9Var.M1;
                    hf9Var.r1(view3, 0.0f, 0.0f, false);
                    hf9Var.M1 = null;
                    hf9Var.O1 = false;
                    hf9Var.u1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (ye9Var = hf9Var.X0) != null && hf9Var.Y0) {
                        ye9Var.j();
                        hf9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // xf9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((c06) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((hf9) obj).N0(true);
                break;
        }
    }

    public xz5(c06 c06Var) {
        this.b = c06Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
