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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class zz8 extends FrameLayout implements kr7 {
    public final fr0 a;
    public final aoc b;
    public final tab c;
    public final yz8 d;
    public int e;
    public boolean f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public final Rect s;
    public final bj8 w;

    public zz8(Context context, tab tabVar, final ela elaVar) {
        super(context);
        this.s = new Rect();
        this.c = tabVar;
        Objects.requireNonNull(tabVar);
        this.w = new bj8(tabVar, (byte) 21);
        final fla flaVar = (fla) this;
        fr0 fr0Var = new fr0(flaVar, context, elaVar, (byte) 2);
        this.a = fr0Var;
        final byte b = 1;
        fr0Var.setAllowDisallowInterceptTouch(true);
        yz8 yz8Var = new yz8(flaVar);
        this.d = yz8Var;
        yz8Var.a = tabVar.a();
        fr0Var.setAdapter(yz8Var);
        fr0Var.setTranslationY(gl.M(42.0f));
        aoc k = fr0Var.k(10, true);
        this.b = k;
        k.h(etb.xi, etb.G6, etb.vi, etb.yi, etb.s8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new phc() { // from class: vz8
            @Override // phc
            public final Object g(Integer num, Object obj) {
                ebb storiesController;
                byte b3 = b2;
                final ela elaVar2 = elaVar;
                fla flaVar2 = flaVar;
                switch (b3) {
                    case 0:
                        if (!flaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                ij.P(elaVar2.a, elaVar2.b, elaVar2.c, new tj9(elaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !flaVar2.f) {
                            final int intValue = num.intValue();
                            foa foaVar = elaVar2.d;
                            e eVar = foaVar.y1;
                            storiesController = foaVar.getStoriesController();
                            if (storiesController.h(foaVar.m1)) {
                                hx5 K = hx5.K(eVar, view);
                                K.Z(new gy8(elaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, ue6.M0(2131744445, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b5) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                break;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                foaVar.g(new jc9(K, (byte) 11), eVar, foaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ue6.M0(2131744440, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                break;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ue6.M0(2131744437, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                break;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ue6.M0(2131744443, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                break;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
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
        k.setOnTabLongClick(new phc() { // from class: vz8
            @Override // phc
            public final Object g(Integer num, Object obj) {
                ebb storiesController;
                byte b3 = b;
                final ela elaVar2 = elaVar;
                fla flaVar2 = flaVar;
                switch (b3) {
                    case 0:
                        if (!flaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                ij.P(elaVar2.a, elaVar2.b, elaVar2.c, new tj9(elaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !flaVar2.f) {
                            final int intValue = num.intValue();
                            foa foaVar = elaVar2.d;
                            e eVar = foaVar.y1;
                            storiesController = foaVar.getStoriesController();
                            if (storiesController.h(foaVar.m1)) {
                                hx5 K = hx5.K(eVar, view);
                                K.Z(new gy8(elaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, ue6.M0(2131744445, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                break;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                foaVar.g(new jc9(K, (byte) 11), eVar, foaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ue6.M0(2131744440, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                break;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ue6.M0(2131744437, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                break;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ue6.M0(2131744443, null), new Runnable() { // from class: dla
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ela elaVar3 = elaVar2;
                                        switch (b52) {
                                            case 0:
                                                foa foaVar2 = elaVar3.d;
                                                foaVar2.U0(i, foaVar2.m1, foaVar2.y1);
                                                break;
                                            case 1:
                                                foa foaVar3 = elaVar3.d;
                                                foaVar3.W0(i, foaVar3.m1, foaVar3.y1);
                                                break;
                                            case 2:
                                                elaVar3.d.o1(i);
                                                break;
                                            default:
                                                foa foaVar4 = elaVar3.d;
                                                foaVar4.V0(i, foaVar4.m1, foaVar4.y1);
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
        addView(k, vxe.e(-1, 42, 48));
        c(!tabVar.h.isEmpty(), false, true);
    }

    public final void a() {
        aoc aocVar = this.b;
        int currentTabId = aocVar != null ? aocVar.getCurrentTabId() : 0;
        tab tabVar = this.c;
        boolean a = tabVar.a();
        yz8 yz8Var = this.d;
        yz8Var.a = a;
        byte b = 1;
        this.a.l(true);
        c(!tabVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (yz8Var.i(i) != -1) {
                gl.e3(new wz8(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (aocVar == null || currentTabId <= 0 || tabVar.b(currentTabId) != null) {
            return;
        }
        aocVar.e(0, 0);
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
            this.h.addUpdateListener(new ws7(this, (byte) 24));
            this.h.start();
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        tab tabVar = this.c;
        or7.f(tabVar.a).b(this, or7.k3);
        if (this.r == tabVar.h.isEmpty() || this.d.a != tabVar.a()) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.c.a).n(this, or7.k3);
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
            gl.e3(new wz8(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        if (this.f != z) {
            this.f = z;
            aoc aocVar = this.b;
            aocVar.setReordering(z);
            boolean z2 = this.f;
            fla flaVar = (fla) this;
            foa foaVar = flaVar.x;
            TextView textView = foaVar.t0;
            byte b = 0;
            textView.setVisibility(0);
            textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.4f).scaleY(z2 ? 1.0f : 0.4f).withEndAction(new b88((byte) 14, (Object) flaVar, z2)).start();
            foaVar.G1(true);
            foaVar.Q0();
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
                    gl.d3(new xz8(profileActivity, b));
                }
            }
            if (z) {
                return;
            }
            gl.r(this.w);
            tab tabVar = this.c;
            tabVar.e();
            tabVar.f(false);
            int currentPosition = aocVar.getCurrentPosition();
            yz8 yz8Var = this.d;
            int f = yz8Var.f(currentPosition);
            this.a.l(true);
            int i = yz8Var.i(f);
            aocVar.f(0.0f, i, i);
        }
    }
}
