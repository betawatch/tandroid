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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class yz8 extends FrameLayout implements jr7 {
    public final fr0 a;
    public final wnc b;
    public final sab c;
    public final xz8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final dl8 w;

    public yz8(Context context, sab sabVar, final ela elaVar) {
        super(context);
        this.s = new Rect();
        this.c = sabVar;
        Objects.requireNonNull(sabVar);
        this.w = new dl8(sabVar, (byte) 19);
        final fla flaVar = (fla) this;
        fr0 fr0Var = new fr0(flaVar, context, elaVar, (byte) 2);
        this.a = fr0Var;
        final byte b = 1;
        fr0Var.setAllowDisallowInterceptTouch(true);
        xz8 xz8Var = new xz8(flaVar);
        this.d = xz8Var;
        xz8Var.a = sabVar.a();
        fr0Var.setAdapter(xz8Var);
        fr0Var.setTranslationY(gl.M(42.0f));
        wnc k = fr0Var.k(10, true);
        this.b = k;
        k.h(ctb.xi, ctb.G6, ctb.vi, ctb.yi, ctb.s8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new mhc() { // from class: uz8
            @Override // mhc
            public final Object g(Integer num, Object obj) {
                dbb storiesController;
                byte b3 = b2;
                final ela elaVar2 = elaVar;
                fla flaVar2 = flaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!flaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                ij.P(elaVar2.a, elaVar2.b, elaVar2.c, new cla(elaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !flaVar2.f) {
                            final int intValue = num.intValue();
                            eoa eoaVar = elaVar2.d;
                            e eVar = eoaVar.y1;
                            storiesController = eoaVar.getStoriesController();
                            if (storiesController.h(eoaVar.m1)) {
                                ix5 K = ix5.K(eVar, view);
                                K.Z(new fy8(elaVar2));
                                K.b(R.drawable.menu_add_stories, ve6.M0(2131744447, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b5) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                break;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                eoaVar.g(new ic9(K, (byte) 11), eVar, eoaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ve6.M0(2131744442, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                break;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ve6.M0(2131744439, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                break;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ve6.M0(2131744445, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                break;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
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
        k.setOnTabLongClick(new mhc() { // from class: uz8
            @Override // mhc
            public final Object g(Integer num, Object obj) {
                dbb storiesController;
                byte b3 = b;
                final ela elaVar2 = elaVar;
                fla flaVar2 = flaVar;
                final byte b4 = 0;
                switch (b3) {
                    case 0:
                        if (!flaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                ij.P(elaVar2.a, elaVar2.b, elaVar2.c, new cla(elaVar2, (byte) 0));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !flaVar2.f) {
                            final int intValue = num.intValue();
                            eoa eoaVar = elaVar2.d;
                            e eVar = eoaVar.y1;
                            storiesController = eoaVar.getStoriesController();
                            if (storiesController.h(eoaVar.m1)) {
                                ix5 K = ix5.K(eVar, view);
                                K.Z(new fy8(elaVar2));
                                K.b(R.drawable.menu_add_stories, ve6.M0(2131744447, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                break;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                eoaVar.g(new ic9(K, (byte) 11), eVar, eoaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ve6.M0(2131744442, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                break;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ve6.M0(2131744439, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                break;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ve6.M0(2131744445, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                eoa eoaVar2 = elaVar3.d;
                                                eoaVar2.U0(i, eoaVar2.m1, eoaVar2.y1);
                                                break;
                                            case 1:
                                                eoa eoaVar3 = elaVar3.d;
                                                eoaVar3.W0(i, eoaVar3.m1, eoaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                eoa eoaVar4 = elaVar3.d;
                                                eoaVar4.V0(i, eoaVar4.m1, eoaVar4.y1);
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
        addView(k, uxe.e(-1, 42, 48));
        c(!sabVar.h.isEmpty(), false, true);
    }

    public final void a() {
        wnc wncVar = this.b;
        int currentTabId = wncVar != null ? wncVar.getCurrentTabId() : 0;
        sab sabVar = this.c;
        boolean a = sabVar.a();
        xz8 xz8Var = this.d;
        xz8Var.a = a;
        byte b = 1;
        this.a.l(true);
        c(!sabVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (xz8Var.i(i) != -1) {
                gl.e3(new vz8(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (wncVar == null || currentTabId <= 0 || sabVar.b(currentTabId) != null) {
            return;
        }
        wncVar.e(0, 0);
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
            this.h.setInterpolator(q53.h);
            this.h.addUpdateListener(new vs7(this, (byte) 24));
            this.h.start();
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        sab sabVar = this.c;
        nr7.f(sabVar.a).b(this, nr7.k3);
        if (this.r == sabVar.h.isEmpty() || this.d.a != sabVar.a()) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.c.a).n(this, nr7.k3);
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
            gl.e3(new vz8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        if (this.f != z) {
            this.f = z;
            wnc wncVar = this.b;
            wncVar.setReordering(z);
            boolean z2 = this.f;
            fla flaVar = (fla) this;
            eoa eoaVar = flaVar.x;
            TextView textView = eoaVar.t0;
            byte b = 0;
            textView.setVisibility(0);
            textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.4f).scaleY(z2 ? 1.0f : 0.4f).withEndAction(new a88((byte) 14, (Object) flaVar, z2)).start();
            eoaVar.G1(true);
            eoaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    gl.d3(new wz8(profileActivity, b));
                }
            }
            if (z) {
                return;
            }
            gl.r(this.w);
            sab sabVar = this.c;
            sabVar.e();
            sabVar.f(false);
            int currentPosition = wncVar.getCurrentPosition();
            xz8 xz8Var = this.d;
            int f = xz8Var.f(currentPosition);
            this.a.l(true);
            int i = xz8Var.i(f);
            wncVar.f(0.0f, i, i);
        }
    }
}
