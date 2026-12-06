// default package

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xw8 extends ce9 implements beb {
    public final /* synthetic */ ProfileActivity g3;
    public VelocityTracker h3;
    public final /* synthetic */ ProfileActivity i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw8(ProfileActivity profileActivity, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.i3 = profileActivity;
        this.g3 = profileActivity;
    }

    @Override // ce9
    public final boolean K0(View view) {
        return view != this.i3.O;
    }

    @Override // ce9
    public final boolean M0(View view, float f, float f2) {
        return !(view instanceof t1);
    }

    @Override // beb
    public final void b(int[] iArr) {
        a aVar;
        aVar = ((e) this.g3).actionBar;
        iArr[0] = aVar.getMeasuredHeight();
        iArr[1] = getMeasuredHeight() - getPaddingBottom();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        View view = this.i3.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vw8 vw8Var = this.i3.O;
        if (vw8Var == null || !vw8Var.r0()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = ProfileActivity.s7;
        this.i3.T3();
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View m;
        a aVar;
        int d2;
        int action = motionEvent.getAction();
        ProfileActivity profileActivity = this.i3;
        if (action == 0) {
            VelocityTracker velocityTracker2 = this.h3;
            if (velocityTracker2 == null) {
                this.h3 = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.h3.addMovement(motionEvent);
        } else if (action == 2) {
            VelocityTracker velocityTracker3 = this.h3;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.h3.computeCurrentVelocity(1000);
                profileActivity.j2 = this.h3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        } else if ((action == 1 || action == 3) && (velocityTracker = this.h3) != null) {
            if (action == 1) {
                velocityTracker.addMovement(motionEvent);
                this.h3.computeCurrentVelocity(1000);
                profileActivity.j2 = this.h3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            this.h3.recycle();
            this.h3 = null;
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (action == 2) {
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            aVar = ((e) profileActivity).actionBar;
            int i = currentActionBarHeight + (aVar.getOccupyStatusBar() ? ul.m : 0);
            if (!profileActivity.o2 || profileActivity.J0) {
                i = profileActivity.a.getMeasuredWidth();
                d2 = profileActivity.d2();
            } else {
                d2 = profileActivity.n2();
            }
            if (profileActivity.Q1 >= (d2 + i) - 1.0f) {
                profileActivity.k3(true);
                onTouchEvent = false;
            }
        }
        if ((action == 1 || action == 3) && (m = profileActivity.c.m(0)) != null) {
            if (profileActivity.O1) {
                profileActivity.O1 = false;
                profileActivity.a.P0 = true;
            }
            profileActivity.K3(m, profileActivity.j2);
        }
        return onTouchEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void v0(View view, View view2) {
    }
}
