// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class yb9 extends FrameLayout implements r28 {
    public final st0 a;
    public final n4d b;
    public final job c;
    public final xb9 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final s69 x;

    public yb9(Context context, job jobVar, final fya fyaVar, z6c z6cVar) {
        super(context);
        this.w = new Rect();
        this.c = jobVar;
        Objects.requireNonNull(jobVar);
        this.x = new s69(jobVar, (byte) 8);
        final gya gyaVar = (gya) this;
        st0 st0Var = new st0(gyaVar, context, z6cVar, fyaVar, (byte) 2);
        this.a = st0Var;
        final byte b = 1;
        st0Var.setAllowDisallowInterceptTouch(true);
        xb9 xb9Var = new xb9(gyaVar);
        this.d = xb9Var;
        xb9Var.a = jobVar.a();
        st0Var.setAdapter(xb9Var);
        st0Var.setTranslationY(cn.M(42.0f));
        n4d m = st0Var.m(10, true);
        this.b = m;
        m.i(d7c.pi, d7c.A6, d7c.ni, d7c.qi, d7c.m8);
        m.r = 12;
        final byte b2 = 0;
        m.setPreTabClick(new wwc() { // from class: wb9
            @Override // wwc
            public final Object i(Integer num, Object obj) {
                uob storiesController;
                byte b3 = b2;
                final fya fyaVar2 = fyaVar;
                gya gyaVar2 = gyaVar;
                switch (b3) {
                    case 0:
                        if (!gyaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                el.P(fyaVar2.a, fyaVar2.b, fyaVar2.c, new cka(fyaVar2, (byte) 4));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !gyaVar2.f) {
                            final int intValue = num.intValue();
                            a1b a1bVar = fyaVar2.d;
                            e eVar = a1bVar.k1;
                            storiesController = a1bVar.getStoriesController();
                            if (storiesController.h(a1bVar.c1)) {
                                d76 K = d76.K(eVar, view);
                                K.Z(new da9(fyaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, uo6.M0(2131744251, null), new Runnable() { // from class: eya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b5) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                break;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                break;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                break;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                a1bVar.h(new dv8(K, (byte) 18), eVar, a1bVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, uo6.M0(2131744246, null), new Runnable() { // from class: eya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b52) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                break;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                break;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                break;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, uo6.M0(2131744243, null), new Runnable() { // from class: eya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b52) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                break;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                break;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                break;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, uo6.M0(2131744249, null), new Runnable() { // from class: eya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b52) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                break;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                break;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                break;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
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
        m.setOnTabLongClick(new wwc() { // from class: wb9
            @Override // wwc
            public final Object i(Integer num, Object obj) {
                uob storiesController;
                byte b3 = b;
                final fya fyaVar2 = fyaVar;
                gya gyaVar2 = gyaVar;
                switch (b3) {
                    case 0:
                        if (!gyaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                el.P(fyaVar2.a, fyaVar2.b, fyaVar2.c, new cka(fyaVar2, (byte) 4));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !gyaVar2.f) {
                            final int intValue = num.intValue();
                            a1b a1bVar = fyaVar2.d;
                            e eVar = a1bVar.k1;
                            storiesController = a1bVar.getStoriesController();
                            if (storiesController.h(a1bVar.c1)) {
                                d76 K = d76.K(eVar, view);
                                K.Z(new da9(fyaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, uo6.M0(2131744251, null), new Runnable() { // from class: eya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b52) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                break;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                break;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                break;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                a1bVar.h(new dv8(K, (byte) 18), eVar, a1bVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, uo6.M0(2131744246, null), new Runnable() { // from class: eya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b52) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                break;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                break;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                break;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, uo6.M0(2131744243, null), new Runnable() { // from class: eya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b52) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                break;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                break;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                break;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, uo6.M0(2131744249, null), new Runnable() { // from class: eya
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        fya fyaVar3 = fyaVar2;
                                        switch (b52) {
                                            case 0:
                                                a1b a1bVar2 = fyaVar3.d;
                                                a1bVar2.a1(i, a1bVar2.c1, a1bVar2.k1);
                                                break;
                                            case 1:
                                                a1b a1bVar3 = fyaVar3.d;
                                                a1bVar3.c1(i, a1bVar3.c1, a1bVar3.k1);
                                                break;
                                            case 2:
                                                fyaVar3.d.u1(i);
                                                break;
                                            default:
                                                a1b a1bVar4 = fyaVar3.d;
                                                a1bVar4.b1(i, a1bVar4.c1, a1bVar4.k1);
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
        addView(m, eff.e(-1, 42, 48));
        e(!jobVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((oob) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        n4d n4dVar = this.b;
        int currentTabId = n4dVar != null ? n4dVar.getCurrentTabId() : 0;
        job jobVar = this.c;
        boolean a = jobVar.a();
        xb9 xb9Var = this.d;
        xb9Var.a = a;
        byte b = 1;
        this.a.n(true);
        e(!jobVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (xb9Var.i(i) != -1) {
                cn.h3(new vb9(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (n4dVar == null || currentTabId <= 0 || jobVar.b(currentTabId) != null) {
            return;
        }
        n4dVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            n4d n4dVar = this.b;
            n4dVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            a1b a1bVar = ((gya) this).y;
            a1bVar.setReorderSaveShown(z3);
            boolean z4 = true;
            a1bVar.L1(true);
            a1bVar.W0();
            if (z) {
                return;
            }
            cn.r(this.x);
            int currentPosition = n4dVar.getCurrentPosition();
            xb9 xb9Var = this.d;
            int f = xb9Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            job jobVar = this.c;
            if (z2) {
                if (z5) {
                    jobVar.f();
                    jobVar.g(false);
                }
            } else if (z5) {
                jobVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.n(z4);
            int i = xb9Var.i(f);
            n4dVar.g(0.0f, i, i);
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.s && super.dispatchTouchEvent(motionEvent);
    }

    public final void e(boolean z, boolean z2, boolean z3) {
        if (this.s != z || z3) {
            this.s = z;
            setEnabled(z);
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.n = null;
            }
            if (!z2) {
                this.r = z ? 1.0f : 0.0f;
                c();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, z ? 1.0f : 0.0f);
            this.n = ofFloat;
            ofFloat.setDuration(480L);
            this.n.setInterpolator(k93.h);
            this.n.addUpdateListener(new j69(this, (byte) 4));
            this.n.start();
        }
    }

    public int getCurrentAlbumId() {
        return this.d.f(this.b.getCurrentPosition());
    }

    public float getVisibilityFactor() {
        return this.r;
    }

    public float getVisualHeight() {
        return getMeasuredHeight() * this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        job jobVar = this.c;
        v28.f(jobVar.a).b(this, v28.p3);
        if (this.s == jobVar.h.isEmpty() || this.d.a != jobVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.c.a).n(this, v28.p3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            cn.h3(new vb9(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
