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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w06 implements wg9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    public w06(gg9 gg9Var, Context context) {
        this.b = gg9Var;
        yl4 yl4Var = new yl4(context, new zf9(this));
        gg9Var.L1 = yl4Var;
        ((lz4) yl4Var.b).t = false;
    }

    @Override // wg9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                b16 b16Var = (b16) this.b;
                ex3 ex3Var = b16Var.J;
                ((GestureDetector) b16Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = b16Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (b16Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(b16Var.x);
                    if (findPointerIndex >= 0) {
                        b16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    hh9 hh9Var = b16Var.c;
                    if (hh9Var != null) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                if (findPointerIndex >= 0) {
                                    b16Var.t(b16Var.F, findPointerIndex, motionEvent);
                                    b16Var.p(hh9Var);
                                    b16Var.I.removeCallbacks(ex3Var);
                                    ex3Var.run();
                                    b16Var.I.invalidate();
                                    break;
                                }
                            } else if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = b16Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == b16Var.x) {
                                    b16Var.x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                                    b16Var.t(b16Var.F, actionIndex, motionEvent);
                                    break;
                                }
                            }
                        }
                        b16Var.q(null, 0);
                        b16Var.x = -1;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0285  */
    @Override // wg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int findPointerIndex;
        VelocityTracker velocityTracker;
        View G;
        xf9 xf9Var;
        byte b = this.a;
        Object obj = this.b;
        x06 x06Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                b16 b16Var = (b16) obj;
                ((GestureDetector) b16Var.O.b).onTouchEvent(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    b16Var.x = motionEvent.getPointerId(0);
                    b16Var.d = motionEvent.getX();
                    b16Var.e = motionEvent.getY();
                    VelocityTracker velocityTracker2 = b16Var.K;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                    }
                    b16Var.K = VelocityTracker.obtain();
                    if (b16Var.c == null) {
                        ArrayList arrayList = b16Var.G;
                        if (!arrayList.isEmpty()) {
                            View m = b16Var.m(motionEvent);
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    x06 x06Var2 = (x06) arrayList.get(size);
                                    if (x06Var2.e.a == m) {
                                        x06Var = x06Var2;
                                    } else {
                                        size--;
                                    }
                                }
                            }
                        }
                        if (x06Var != null) {
                            hh9 hh9Var = x06Var.e;
                            b16Var.d -= x06Var.r;
                            b16Var.e -= x06Var.s;
                            b16Var.l(hh9Var, true);
                            if (b16Var.a.remove(hh9Var.a)) {
                                b16Var.y.a(b16Var.I, hh9Var);
                            }
                            b16Var.q(hh9Var, x06Var.f);
                            b16Var.t(b16Var.F, 0, motionEvent);
                        }
                    }
                } else {
                    if (actionMasked == 3 || actionMasked == 1) {
                        b16Var.x = -1;
                        z = false;
                        b16Var.q(null, 0);
                        velocityTracker = b16Var.K;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (b16Var.c == null) {
                            return true;
                        }
                        return z;
                    }
                    int i = b16Var.x;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                        b16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                }
                z = false;
                velocityTracker = b16Var.K;
                if (velocityTracker != null) {
                }
                if (b16Var.c == null) {
                }
                break;
            default:
                int actionMasked2 = motionEvent.getActionMasked();
                gg9 gg9Var = (gg9) obj;
                Rect rect = gg9Var.F1;
                boolean z2 = gg9Var.getScrollState() == 0;
                if ((actionMasked2 == 0 || actionMasked2 == 5) && gg9Var.M1 == null && z2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    gg9Var.Y0 = false;
                    qg9 itemAnimator = gg9Var.getItemAnimator();
                    if ((gg9Var.j1 || itemAnimator == null || !itemAnimator.k()) && gg9Var.K0(y) && (G = gg9Var.G(x, y)) != null && gg9Var.L0(G)) {
                        gg9Var.M1 = G;
                    }
                    if (gg9Var.M1 instanceof ViewGroup) {
                        float x2 = motionEvent.getX() - gg9Var.M1.getLeft();
                        float y2 = motionEvent.getY() - gg9Var.M1.getTop();
                        ViewGroup viewGroup = (ViewGroup) gg9Var.M1;
                        int childCount = viewGroup.getChildCount() - 1;
                        while (true) {
                            if (childCount >= 0) {
                                View childAt = viewGroup.getChildAt(childCount);
                                if (x2 < childAt.getLeft() || x2 > childAt.getRight() || y2 < childAt.getTop() || y2 > childAt.getBottom() || !childAt.isClickable()) {
                                    childCount--;
                                } else {
                                    gg9Var.M1 = null;
                                }
                            }
                        }
                    }
                    gg9Var.N1 = -1;
                    View view = gg9Var.M1;
                    if (view != null) {
                        if (gg9Var.g1) {
                            gg9Var.N1 = RecyclerView.U(view);
                        } else {
                            gg9Var.N1 = RecyclerView.T(view);
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), motionEvent.getX() - gg9Var.M1.getLeft(), motionEvent.getY() - gg9Var.M1.getTop(), 0);
                        if (gg9Var.M1.onTouchEvent(obtain)) {
                            gg9Var.O1 = true;
                        }
                        obtain.recycle();
                    }
                }
                if (gg9Var.M1 != null && !gg9Var.O1) {
                    try {
                        gg9Var.L1.y(motionEvent);
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    if (gg9Var.O1 || gg9Var.M1 == null) {
                        rect.setEmpty();
                    } else {
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        dx4 dx4Var = new dx4(this, x3, y3, b2);
                        gg9Var.d1 = dx4Var;
                        bm.g3(dx4Var, ViewConfiguration.getTapTimeout());
                        if (gg9Var.M1.isEnabled()) {
                            View view2 = gg9Var.M1;
                            if (gg9Var.N0(view2, x3 - view2.getX(), y3 - gg9Var.M1.getY())) {
                                gg9Var.s1(gg9Var.N1, gg9Var.M1);
                                zv9 zv9Var = gg9Var.C1;
                                if (zv9Var != null) {
                                    Drawable current = zv9Var.getCurrent();
                                    if (current instanceof TransitionDrawable) {
                                        if (gg9Var.W0 == null && gg9Var.V0 == null) {
                                            ((TransitionDrawable) current).resetTransition();
                                        } else {
                                            ((TransitionDrawable) current).startTransition(ViewConfiguration.getLongPressTimeout());
                                        }
                                    }
                                    gg9Var.C1.setHotspot(motionEvent.getX(), motionEvent.getY());
                                }
                                gg9Var.F1();
                            }
                        }
                        rect.setEmpty();
                    }
                } else if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3 || !z2) && gg9Var.M1 != null) {
                    dx4 dx4Var2 = gg9Var.d1;
                    if (dx4Var2 != null) {
                        bm.r(dx4Var2);
                        gg9Var.d1 = null;
                    }
                    View view3 = gg9Var.M1;
                    gg9Var.r1(view3, 0.0f, 0.0f, false);
                    gg9Var.M1 = null;
                    gg9Var.O1 = false;
                    gg9Var.u1(view3, motionEvent);
                    if ((actionMasked2 == 1 || actionMasked2 == 6 || actionMasked2 == 3) && (xf9Var = gg9Var.X0) != null && gg9Var.Y0) {
                        xf9Var.e();
                        gg9Var.Y0 = false;
                        return false;
                    }
                }
                return false;
        }
    }

    @Override // wg9
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((b16) obj).q(null, 0);
                    break;
                }
                break;
            default:
                ((gg9) obj).O0(true);
                break;
        }
    }

    public w06(b16 b16Var) {
        this.b = b16Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
