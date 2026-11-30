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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class vy8 extends FrameLayout implements hq7 {
    public final uq0 a;
    public final tmc b;
    public final o9b c;
    public final uy8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final hk8 w;

    public vy8(Context context, o9b o9bVar, final yja yjaVar) {
        super(context);
        this.s = new Rect();
        this.c = o9bVar;
        Objects.requireNonNull(o9bVar);
        this.w = new hk8(o9bVar, (byte) 17);
        final zja zjaVar = (zja) this;
        uq0 uq0Var = new uq0(zjaVar, context, yjaVar, (byte) 2);
        this.a = uq0Var;
        final byte b = 1;
        uq0Var.setAllowDisallowInterceptTouch(true);
        uy8 uy8Var = new uy8(zjaVar);
        this.d = uy8Var;
        uy8Var.a = o9bVar.a();
        uq0Var.setAdapter(uy8Var);
        uq0Var.setTranslationY(hl.M(42.0f));
        tmc l = uq0Var.l(10, true);
        this.b = l;
        l.h(xrb.xi, xrb.G6, xrb.vi, xrb.yi, xrb.s8);
        l.r = 12;
        final byte b2 = 0;
        l.setPreTabClick(new hgc() { // from class: ry8
            @Override // hgc
            public final Object g(Integer num, Object obj) {
                z9b storiesController;
                byte b3 = b2;
                final yja yjaVar2 = yjaVar;
                zja zjaVar2 = zjaVar;
                switch (b3) {
                    case 0:
                        if (!zjaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                jj.P(yjaVar2.a, yjaVar2.b, yjaVar2.c, new pi9(yjaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !zjaVar2.f) {
                            final int intValue = num.intValue();
                            yma ymaVar = yjaVar2.d;
                            e eVar = ymaVar.y1;
                            storiesController = ymaVar.getStoriesController();
                            if (storiesController.h(ymaVar.m1)) {
                                jw5 K = jw5.K(eVar, view);
                                K.Z(new cx8(yjaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, xd6.M0(2131744447, null), new Runnable() { // from class: xja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b5) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                break;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                break;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                break;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                ymaVar.g(new es8(K, (byte) 16), eVar, ymaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, xd6.M0(2131744442, null), new Runnable() { // from class: xja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b52) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                break;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                break;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                break;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, xd6.M0(2131744439, null), new Runnable() { // from class: xja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b52) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                break;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                break;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                break;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, xd6.M0(2131744445, null), new Runnable() { // from class: xja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b52) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                break;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                break;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                break;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                break;
                                        }
                                    }
                                }, true);
                                K.c0();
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
        l.setOnTabLongClick(new hgc() { // from class: ry8
            @Override // hgc
            public final Object g(Integer num, Object obj) {
                z9b storiesController;
                byte b3 = b;
                final yja yjaVar2 = yjaVar;
                zja zjaVar2 = zjaVar;
                switch (b3) {
                    case 0:
                        if (!zjaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                jj.P(yjaVar2.a, yjaVar2.b, yjaVar2.c, new pi9(yjaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !zjaVar2.f) {
                            final int intValue = num.intValue();
                            yma ymaVar = yjaVar2.d;
                            e eVar = ymaVar.y1;
                            storiesController = ymaVar.getStoriesController();
                            if (storiesController.h(ymaVar.m1)) {
                                jw5 K = jw5.K(eVar, view);
                                K.Z(new cx8(yjaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, xd6.M0(2131744447, null), new Runnable() { // from class: xja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b52) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                break;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                break;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                break;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                ymaVar.g(new es8(K, (byte) 16), eVar, ymaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, xd6.M0(2131744442, null), new Runnable() { // from class: xja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b52) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                break;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                break;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                break;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, xd6.M0(2131744439, null), new Runnable() { // from class: xja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b52) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                break;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                break;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                break;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, xd6.M0(2131744445, null), new Runnable() { // from class: xja
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        yja yjaVar3 = yjaVar2;
                                        switch (b52) {
                                            case 0:
                                                yma ymaVar2 = yjaVar3.d;
                                                ymaVar2.U0(i, ymaVar2.m1, ymaVar2.y1);
                                                break;
                                            case 1:
                                                yma ymaVar3 = yjaVar3.d;
                                                ymaVar3.W0(i, ymaVar3.m1, ymaVar3.y1);
                                                break;
                                            case 2:
                                                yjaVar3.d.o1(i);
                                                break;
                                            default:
                                                yma ymaVar4 = yjaVar3.d;
                                                ymaVar4.V0(i, ymaVar4.m1, ymaVar4.y1);
                                                break;
                                        }
                                    }
                                }, true);
                                K.c0();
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
        addView(l, rwe.e(-1, 42, 48));
        c(!o9bVar.h.isEmpty(), false, true);
    }

    public final void a() {
        tmc tmcVar = this.b;
        int currentTabId = tmcVar != null ? tmcVar.getCurrentTabId() : 0;
        o9b o9bVar = this.c;
        boolean a = o9bVar.a();
        uy8 uy8Var = this.d;
        uy8Var.a = a;
        byte b = 1;
        this.a.m(true);
        c(!o9bVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (uy8Var.i(i) != -1) {
                hl.e3(new sy8(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (tmcVar == null || currentTabId <= 0 || o9bVar.b(currentTabId) != null) {
            return;
        }
        tmcVar.e(0, 0);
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
            this.h.setInterpolator(v43.h);
            this.h.addUpdateListener(new p18(this, (byte) 20));
            this.h.start();
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        o9b o9bVar = this.c;
        lq7.f(o9bVar.a).b(this, lq7.k3);
        if (this.r == o9bVar.h.isEmpty() || this.d.a != o9bVar.a()) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.c.a).n(this, lq7.k3);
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
            hl.e3(new sy8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        if (this.f != z) {
            this.f = z;
            tmc tmcVar = this.b;
            tmcVar.setReordering(z);
            boolean z2 = this.f;
            zja zjaVar = (zja) this;
            yma ymaVar = zjaVar.x;
            TextView textView = ymaVar.t0;
            byte b = 0;
            textView.setVisibility(0);
            textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.4f).scaleY(z2 ? 1.0f : 0.4f).withEndAction(new x68((byte) 14, (Object) zjaVar, z2)).start();
            ymaVar.G1(true);
            ymaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    hl.d3(new ty8(profileActivity, b));
                }
            }
            if (z) {
                return;
            }
            hl.r(this.w);
            o9b o9bVar = this.c;
            o9bVar.e();
            o9bVar.f(false);
            int currentPosition = tmcVar.getCurrentPosition();
            uy8 uy8Var = this.d;
            int f = uy8Var.f(currentPosition);
            this.a.m(true);
            int i = uy8Var.i(f);
            tmcVar.f(0.0f, i, i);
        }
    }
}
