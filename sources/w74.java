// default package

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class w74 extends bca {
    public float A0;
    public boolean B0;
    public float C0;
    public float D0;
    public boolean E0;
    public boolean F0;
    public VelocityTracker G0;
    public final /* synthetic */ n94 H0;
    public final int y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w74(n94 n94Var, Context context, z6c z6cVar) {
        super(z6cVar, context, n94Var.l2);
        this.H0 = n94Var;
        this.B0 = true;
        this.y0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // bca, android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s != null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0) {
            n94 n94Var = this.H0;
            if (n94Var.S0 != null && Math.abs(motionEvent.getRawY() - this.D0) >= this.y0) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((pxc) n94Var.S0).d();
                if (this.z0) {
                    n94Var.h.i();
                    this.z0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // bca, android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        n94 n94Var = this.H0;
        x04 x04Var = n94Var.i2;
        d74 d74Var = n94Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.B0) {
            this.B0 = false;
            this.A0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            n94Var.a2 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0 && n94Var.S0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.C0);
            float f = this.y0;
            if (abs >= f && canScrollHorizontally((int) (this.C0 - motionEvent.getRawX()))) {
                this.F0 = true;
                cn.r(x04Var);
                n94Var.b2 = true;
                n94Var.Y();
            } else if (Math.abs(motionEvent.getRawY() - this.D0) >= f) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((pxc) n94Var.S0).d();
                if (this.z0) {
                    d74Var.i();
                    this.z0 = false;
                }
            }
        }
        if (n94Var.b2 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            cn.h3(x04Var, 1500L);
        }
        if (!this.E0) {
            float translationX = getTranslationX();
            if (getScrollX() == 0 && translationX == 0.0f) {
                if (this.z0 || this.A0 - motionEvent.getX() >= 0.0f) {
                    if (this.z0 && this.A0 - motionEvent.getX() > 0.0f && d74Var.i0) {
                        d74Var.i();
                        this.z0 = false;
                    }
                } else if (!d74Var.Q) {
                    d74Var.i0 = true;
                    d74Var.setScrollState(1);
                    d74Var.V = 0.0f;
                    d74Var.a0 = 0.0f;
                    VelocityTracker velocityTracker = d74Var.d0;
                    if (velocityTracker == null) {
                        d74Var.d0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    d74Var.d0.addMovement(obtain);
                    obtain.recycle();
                    this.z0 = true;
                    getTranslationX();
                }
            }
            if (this.z0) {
                motionEvent.getX();
            }
            this.A0 = motionEvent.getX();
            if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.B0 = true;
                this.F0 = false;
                this.E0 = false;
                if (this.z0) {
                    d74Var.i();
                    this.z0 = false;
                }
            }
            return this.z0 || super.onTouchEvent(motionEvent);
        }
        VelocityTracker velocityTracker2 = this.G0;
        if (velocityTracker2 == null) {
            velocityTracker2 = VelocityTracker.obtain();
            this.G0 = velocityTracker2;
        }
        velocityTracker2.addMovement(motionEvent);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.G0.computeCurrentVelocity(1000);
            float yVelocity = this.G0.getYVelocity();
            this.G0.recycle();
            this.G0 = null;
            int action = motionEvent.getAction();
            v74 v74Var = n94Var.S0;
            if (action == 1) {
                pxc pxcVar = (pxc) v74Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) pxcVar.c;
                if (pxcVar.a()) {
                    chatActivityEnterView.w4 = false;
                    if ((!pxcVar.a || yVelocity < cn.M(200.0f)) && (pxcVar.a || yVelocity > cn.M(-200.0f))) {
                        boolean z = pxcVar.a;
                        float f2 = chatActivityEnterView.u4;
                        if (!z ? f2 < 0.4f : f2 > 0.6f) {
                            chatActivityEnterView.g2(z, true, true, true);
                        }
                    }
                    chatActivityEnterView.g2(!pxcVar.a, true, true, true);
                }
            } else {
                pxc pxcVar2 = (pxc) v74Var;
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) pxcVar2.c;
                if (chatActivityEnterView2.p4) {
                    chatActivityEnterView2.w4 = false;
                    chatActivityEnterView2.g2(pxcVar2.a, true, false, true);
                }
            }
            this.B0 = true;
            this.F0 = false;
            this.E0 = false;
        } else {
            v74 v74Var2 = n94Var.S0;
            int round = Math.round(motionEvent.getRawY() - this.D0);
            pxc pxcVar3 = (pxc) v74Var2;
            ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) pxcVar3.c;
            if (pxcVar3.a()) {
                Point point = cn.q;
                int max = Math.max(Math.min(round + pxcVar3.b, 0), -(chatActivityEnterView3.v4 - (point.x > point.y ? chatActivityEnterView3.q3 : chatActivityEnterView3.p3)));
                if (chatActivityEnterView3.d9 == null) {
                    float f3 = max;
                    chatActivityEnterView3.Y0.setTranslationY(f3);
                    chatActivityEnterView3.setTranslationY(f3);
                }
                chatActivityEnterView3.u4 = max / (-(chatActivityEnterView3.v4 - r4));
                chatActivityEnterView3.e2.invalidate();
            }
        }
        cancelLongPress();
        return true;
    }
}
