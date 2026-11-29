// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class vx8 extends FrameLayout implements kp7 {
    public final ur0 a;
    public final wlc b;
    public final o8b c;
    public final ux8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final aj8 w;

    public vx8(Context context, o8b o8bVar, final zia ziaVar) {
        super(context);
        this.s = new Rect();
        this.c = o8bVar;
        Objects.requireNonNull(o8bVar);
        this.w = new aj8(o8bVar, (byte) 18);
        final aja ajaVar = (aja) this;
        ur0 ur0Var = new ur0(ajaVar, context, ziaVar, (byte) 2);
        this.a = ur0Var;
        final byte b = 1;
        ur0Var.setAllowDisallowInterceptTouch(true);
        ux8 ux8Var = new ux8(ajaVar);
        this.d = ux8Var;
        ux8Var.a = o8bVar.a();
        ur0Var.setAdapter(ux8Var);
        ur0Var.setTranslationY(hm.L(42.0f));
        wlc l = ur0Var.l(10, true);
        this.b = l;
        l.h(brb.xi, brb.G6, brb.vi, brb.yi, brb.s8);
        l.r = 12;
        final byte b2 = 0;
        l.setPreTabClick(new lfc() { // from class: sx8
            @Override // lfc
            public final Object i(Integer num, Object obj) {
                z8b storiesController;
                byte b3 = b2;
                final byte b4 = 2;
                final zia ziaVar2 = ziaVar;
                aja ajaVar2 = ajaVar;
                switch (b3) {
                    case 0:
                        if (!ajaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                jk.P(ziaVar2.a, ziaVar2.b, ziaVar2.c, new eha(ziaVar2, (byte) 2));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ajaVar2.f) {
                            final int intValue = num.intValue();
                            zla zlaVar = ziaVar2.d;
                            e eVar = zlaVar.y1;
                            storiesController = zlaVar.getStoriesController();
                            if (storiesController.h(zlaVar.m1)) {
                                bw5 I = bw5.I(eVar, view);
                                I.X(new cw8(ziaVar2));
                                final byte b5 = 0;
                                I.b(R.drawable.menu_add_stories, nd6.M0(2131744423, null), new Runnable() { // from class: yia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b6) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                break;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                break;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                break;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                zlaVar.g(new dr8(I, (byte) 16), eVar, zlaVar.m1, intValue);
                                final byte b6 = 1;
                                I.b(R.drawable.msg_edit, nd6.M0(2131744418, null), new Runnable() { // from class: yia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b62) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                break;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                break;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                break;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                I.b(R.drawable.tabs_reorder, nd6.M0(2131744415, null), new Runnable() { // from class: yia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b4;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b62) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                break;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                break;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                break;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                I.b(R.drawable.msg_delete, nd6.M0(2131744421, null), new Runnable() { // from class: yia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b62) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                break;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                break;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                break;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                break;
                                        }
                                    }
                                }, true);
                                I.a0();
                            }
                            break;
                        } else {
                            break;
                        }
                        break;
                }
                return Boolean.FALSE;
            }
        });
        l.setOnTabLongClick(new lfc() { // from class: sx8
            @Override // lfc
            public final Object i(Integer num, Object obj) {
                z8b storiesController;
                byte b3 = b;
                final byte b4 = 2;
                final zia ziaVar2 = ziaVar;
                aja ajaVar2 = ajaVar;
                switch (b3) {
                    case 0:
                        if (!ajaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                jk.P(ziaVar2.a, ziaVar2.b, ziaVar2.c, new eha(ziaVar2, (byte) 2));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ajaVar2.f) {
                            final int intValue = num.intValue();
                            zla zlaVar = ziaVar2.d;
                            e eVar = zlaVar.y1;
                            storiesController = zlaVar.getStoriesController();
                            if (storiesController.h(zlaVar.m1)) {
                                bw5 I = bw5.I(eVar, view);
                                I.X(new cw8(ziaVar2));
                                final byte b5 = 0;
                                I.b(R.drawable.menu_add_stories, nd6.M0(2131744423, null), new Runnable() { // from class: yia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b5;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b62) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                break;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                break;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                break;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                zlaVar.g(new dr8(I, (byte) 16), eVar, zlaVar.m1, intValue);
                                final byte b6 = 1;
                                I.b(R.drawable.msg_edit, nd6.M0(2131744418, null), new Runnable() { // from class: yia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b62) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                break;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                break;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                break;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                I.b(R.drawable.tabs_reorder, nd6.M0(2131744415, null), new Runnable() { // from class: yia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b4;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b62) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                break;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                break;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                break;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                I.b(R.drawable.msg_delete, nd6.M0(2131744421, null), new Runnable() { // from class: yia
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        int i = intValue;
                                        zia ziaVar3 = ziaVar2;
                                        switch (b62) {
                                            case 0:
                                                zla zlaVar2 = ziaVar3.d;
                                                zlaVar2.U0(i, zlaVar2.m1, zlaVar2.y1);
                                                break;
                                            case 1:
                                                zla zlaVar3 = ziaVar3.d;
                                                zlaVar3.W0(i, zlaVar3.m1, zlaVar3.y1);
                                                break;
                                            case 2:
                                                ziaVar3.d.o1(i);
                                                break;
                                            default:
                                                zla zlaVar4 = ziaVar3.d;
                                                zlaVar4.V0(i, zlaVar4.m1, zlaVar4.y1);
                                                break;
                                        }
                                    }
                                }, true);
                                I.a0();
                            }
                            break;
                        } else {
                            break;
                        }
                        break;
                }
                return Boolean.FALSE;
            }
        });
        addView(l, dve.e(-1, 42, 48));
        c(!o8bVar.h.isEmpty(), false, true);
    }

    public final void a() {
        wlc wlcVar = this.b;
        int currentTabId = wlcVar != null ? wlcVar.getCurrentTabId() : 0;
        o8b o8bVar = this.c;
        boolean a = o8bVar.a();
        ux8 ux8Var = this.d;
        ux8Var.a = a;
        byte b = 1;
        this.a.m(true);
        c(!o8bVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (ux8Var.i(i) != -1) {
                hm.d3(new tx8(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (wlcVar == null || currentTabId <= 0 || o8bVar.b(currentTabId) != null) {
            return;
        }
        wlcVar.e(0, 0);
    }

    public abstract void b();

    public final void c(boolean z, boolean z2, boolean z3) {
        if (this.r != z || z3) {
            this.r = z;
            setEnabled(z);
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.h = null;
            }
            if (!z2) {
                this.n = z ? 1.0f : 0.0f;
                b();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, z ? 1.0f : 0.0f);
            this.h = ofFloat;
            ofFloat.setDuration(480L);
            this.h.setInterpolator(r53.h);
            this.h.addUpdateListener(new fx7(this, (byte) 22));
            this.h.start();
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.r && super.dispatchTouchEvent(motionEvent);
    }

    public int getCurrentAlbumId() {
        return this.d.f(this.b.getCurrentPosition());
    }

    public float getVisibilityFactor() {
        return this.n;
    }

    public float getVisualHeight() {
        return getMeasuredHeight() * this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o8b o8bVar = this.c;
        op7.f(o8bVar.a).b(this, op7.k3);
        if (this.r == o8bVar.h.isEmpty() || this.d.a != o8bVar.a()) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.c.a).n(this, op7.k3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.s;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            hm.d3(new tx8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        if (this.f != z) {
            this.f = z;
            wlc wlcVar = this.b;
            wlcVar.setReordering(z);
            boolean z2 = this.f;
            aja ajaVar = (aja) this;
            zla zlaVar = ajaVar.x;
            TextView textView = zlaVar.t0;
            textView.setVisibility(0);
            textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.4f).scaleY(z2 ? 1.0f : 0.4f).withEndAction(new z58((byte) 14, (Object) ajaVar, z2)).start();
            byte b = 1;
            zlaVar.G1(true);
            zlaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.n3(false);
                    hm.c3(new fw8(profileActivity, b));
                }
            }
            if (z) {
                return;
            }
            hm.r(this.w);
            o8b o8bVar = this.c;
            o8bVar.e();
            o8bVar.f(false);
            int currentPosition = wlcVar.getCurrentPosition();
            ux8 ux8Var = this.d;
            int f = ux8Var.f(currentPosition);
            this.a.m(true);
            int i = ux8Var.i(f);
            wlcVar.f(0.0f, i, i);
        }
    }
}
