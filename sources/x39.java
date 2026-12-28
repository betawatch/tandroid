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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class x39 extends FrameLayout implements uv7 {
    public final qs0 a;
    public final sff b;
    public final sdb c;
    public final w39 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final qy8 x;

    public x39(Context context, sdb sdbVar, final ewf ewfVar, wie wieVar) {
        super(context);
        this.w = new Rect();
        this.c = sdbVar;
        Objects.requireNonNull(sdbVar);
        this.x = new qy8(sdbVar, (byte) 9);
        final noa noaVar = (noa) this;
        qs0 qs0Var = new qs0(noaVar, context, wieVar, ewfVar, (byte) 2);
        this.a = qs0Var;
        final byte b = 1;
        qs0Var.setAllowDisallowInterceptTouch(true);
        w39 w39Var = new w39(noaVar);
        this.d = w39Var;
        w39Var.a = sdbVar.a();
        qs0Var.setAdapter(w39Var);
        qs0Var.setTranslationY(nm.M(42.0f));
        sff l = qs0Var.l(10, true);
        this.b = l;
        l.i(aje.pi, aje.A6, aje.ni, aje.qi, aje.m8);
        l.r = 12;
        final byte b2 = 0;
        l.setPreTabClick(new x7f() { // from class: v39
            @Override // x7f
            public final Object h(Integer num, Object obj) {
                deb storiesController;
                byte b3 = b2;
                final ewf ewfVar2 = ewfVar;
                noa noaVar2 = noaVar;
                switch (b3) {
                    case 0:
                        if (!noaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                qk.P((Context) ewfVar2.b, (e) ewfVar2.c, (wie) ewfVar2.d, new saa(ewfVar2, (byte) 4));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !noaVar2.f) {
                            uqa uqaVar = (uqa) ewfVar2.e;
                            e eVar = uqaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = uqaVar.getStoriesController();
                            if (storiesController.h(uqaVar.c1)) {
                                g16 K = g16.K(eVar, view);
                                K.Z(new f29(ewfVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, ki6.M0(2131744251, null), new Runnable() { // from class: moa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b5) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                break;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                break;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                break;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                uqaVar.h(new ph8(K, (byte) 18), eVar, uqaVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ki6.M0(2131744246, null), new Runnable() { // from class: moa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b52) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                break;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                break;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                break;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ki6.M0(2131744243, null), new Runnable() { // from class: moa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b52) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                break;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                break;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                break;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ki6.M0(2131744249, null), new Runnable() { // from class: moa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b52) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                break;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                break;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                break;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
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
        l.setOnTabLongClick(new x7f() { // from class: v39
            @Override // x7f
            public final Object h(Integer num, Object obj) {
                deb storiesController;
                byte b3 = b;
                final ewf ewfVar2 = ewfVar;
                noa noaVar2 = noaVar;
                switch (b3) {
                    case 0:
                        if (!noaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                qk.P((Context) ewfVar2.b, (e) ewfVar2.c, (wie) ewfVar2.d, new saa(ewfVar2, (byte) 4));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !noaVar2.f) {
                            uqa uqaVar = (uqa) ewfVar2.e;
                            e eVar = uqaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = uqaVar.getStoriesController();
                            if (storiesController.h(uqaVar.c1)) {
                                g16 K = g16.K(eVar, view);
                                K.Z(new f29(ewfVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, ki6.M0(2131744251, null), new Runnable() { // from class: moa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b52) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                break;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                break;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                break;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                uqaVar.h(new ph8(K, (byte) 18), eVar, uqaVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ki6.M0(2131744246, null), new Runnable() { // from class: moa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b52) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                break;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                break;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                break;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ki6.M0(2131744243, null), new Runnable() { // from class: moa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b52) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                break;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                break;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                break;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ki6.M0(2131744249, null), new Runnable() { // from class: moa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        ewf ewfVar3 = ewfVar2;
                                        switch (b52) {
                                            case 0:
                                                uqa uqaVar2 = (uqa) ewfVar3.e;
                                                uqaVar2.b1(i, uqaVar2.c1, uqaVar2.k1);
                                                break;
                                            case 1:
                                                uqa uqaVar3 = (uqa) ewfVar3.e;
                                                uqaVar3.d1(i, uqaVar3.c1, uqaVar3.k1);
                                                break;
                                            case 2:
                                                ((uqa) ewfVar3.e).v1(i);
                                                break;
                                            default:
                                                uqa uqaVar4 = (uqa) ewfVar3.e;
                                                uqaVar4.c1(i, uqaVar4.c1, uqaVar4.k1);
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
        addView(l, nqh.e(-1, 42, 48));
        e(!sdbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((xdb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        sff sffVar = this.b;
        int currentTabId = sffVar != null ? sffVar.getCurrentTabId() : 0;
        sdb sdbVar = this.c;
        boolean a = sdbVar.a();
        w39 w39Var = this.d;
        w39Var.a = a;
        byte b = 1;
        this.a.n(true);
        e(!sdbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (w39Var.i(i) != -1) {
                nm.i3(new u39(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (sffVar == null || currentTabId <= 0 || sdbVar.b(currentTabId) != null) {
            return;
        }
        sffVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            sff sffVar = this.b;
            sffVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            uqa uqaVar = ((noa) this).y;
            uqaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            uqaVar.M1(true);
            uqaVar.X0();
            if (z) {
                return;
            }
            nm.r(this.x);
            int currentPosition = sffVar.getCurrentPosition();
            w39 w39Var = this.d;
            int f = w39Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            sdb sdbVar = this.c;
            if (z2) {
                if (z5) {
                    sdbVar.f();
                    sdbVar.g(false);
                }
            } else if (z5) {
                sdbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.n(z4);
            int i = w39Var.i(f);
            sffVar.g(0.0f, i, i);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(h63.h);
            this.n.addUpdateListener(new py8(this, (byte) 4));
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
        sdb sdbVar = this.c;
        yv7.f(sdbVar.a).b(this, yv7.p3);
        if (this.s == sdbVar.h.isEmpty() || this.d.a != sdbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.c.a).n(this, yv7.p3);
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
            nm.i3(new u39(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
