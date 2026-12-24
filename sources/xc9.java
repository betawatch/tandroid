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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class xc9 extends FrameLayout implements f38 {
    public final tt0 a;
    public final y5d b;
    public final ipb c;
    public final wc9 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final h99 x;

    public xc9(Context context, ipb ipbVar, final fza fzaVar, h8c h8cVar) {
        super(context);
        this.w = new Rect();
        this.c = ipbVar;
        Objects.requireNonNull(ipbVar);
        this.x = new h99(ipbVar, (byte) 6);
        final gza gzaVar = (gza) this;
        tt0 tt0Var = new tt0(gzaVar, context, h8cVar, fzaVar, (byte) 2);
        this.a = tt0Var;
        final byte b = 1;
        tt0Var.setAllowDisallowInterceptTouch(true);
        wc9 wc9Var = new wc9(gzaVar);
        this.d = wc9Var;
        wc9Var.a = ipbVar.a();
        tt0Var.setAdapter(wc9Var);
        tt0Var.setTranslationY(cn.M(42.0f));
        y5d m = tt0Var.m(10, true);
        this.b = m;
        m.i(l8c.pi, l8c.A6, l8c.ni, l8c.qi, l8c.m8);
        m.r = 12;
        final byte b2 = 0;
        m.setPreTabClick(new eyc() { // from class: vc9
            @Override // eyc
            public final Object i(Integer num, Object obj) {
                upb storiesController;
                byte b3 = b2;
                final fza fzaVar2 = fzaVar;
                gza gzaVar2 = gzaVar;
                switch (b3) {
                    case 0:
                        if (!gzaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                el.P(fzaVar2.a, fzaVar2.b, fzaVar2.c, new wka(fzaVar2, (byte) 5));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !gzaVar2.f) {
                            final int intValue = num.intValue();
                            a2b a2bVar = fzaVar2.d;
                            e eVar = a2bVar.k1;
                            storiesController = a2bVar.getStoriesController();
                            if (storiesController.h(a2bVar.c1)) {
                                g76 K = g76.K(eVar, view);
                                K.Z(new cb9(fzaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, xo6.M0(2131744248, null), new Runnable() { // from class: eza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        fza fzaVar3 = fzaVar2;
                                        switch (b5) {
                                            case 0:
                                                a2b a2bVar2 = fzaVar3.d;
                                                a2bVar2.a1(i, a2bVar2.c1, a2bVar2.k1);
                                                break;
                                            case 1:
                                                a2b a2bVar3 = fzaVar3.d;
                                                a2bVar3.c1(i, a2bVar3.c1, a2bVar3.k1);
                                                break;
                                            case 2:
                                                fzaVar3.d.u1(i);
                                                break;
                                            default:
                                                a2b a2bVar4 = fzaVar3.d;
                                                a2bVar4.b1(i, a2bVar4.c1, a2bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                a2bVar.h(new dw8(K, (byte) 18), eVar, a2bVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, xo6.M0(2131744243, null), new Runnable() { // from class: eza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        fza fzaVar3 = fzaVar2;
                                        switch (b52) {
                                            case 0:
                                                a2b a2bVar2 = fzaVar3.d;
                                                a2bVar2.a1(i, a2bVar2.c1, a2bVar2.k1);
                                                break;
                                            case 1:
                                                a2b a2bVar3 = fzaVar3.d;
                                                a2bVar3.c1(i, a2bVar3.c1, a2bVar3.k1);
                                                break;
                                            case 2:
                                                fzaVar3.d.u1(i);
                                                break;
                                            default:
                                                a2b a2bVar4 = fzaVar3.d;
                                                a2bVar4.b1(i, a2bVar4.c1, a2bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, xo6.M0(2131744240, null), new Runnable() { // from class: eza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        fza fzaVar3 = fzaVar2;
                                        switch (b52) {
                                            case 0:
                                                a2b a2bVar2 = fzaVar3.d;
                                                a2bVar2.a1(i, a2bVar2.c1, a2bVar2.k1);
                                                break;
                                            case 1:
                                                a2b a2bVar3 = fzaVar3.d;
                                                a2bVar3.c1(i, a2bVar3.c1, a2bVar3.k1);
                                                break;
                                            case 2:
                                                fzaVar3.d.u1(i);
                                                break;
                                            default:
                                                a2b a2bVar4 = fzaVar3.d;
                                                a2bVar4.b1(i, a2bVar4.c1, a2bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, xo6.M0(2131744246, null), new Runnable() { // from class: eza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        fza fzaVar3 = fzaVar2;
                                        switch (b52) {
                                            case 0:
                                                a2b a2bVar2 = fzaVar3.d;
                                                a2bVar2.a1(i, a2bVar2.c1, a2bVar2.k1);
                                                break;
                                            case 1:
                                                a2b a2bVar3 = fzaVar3.d;
                                                a2bVar3.c1(i, a2bVar3.c1, a2bVar3.k1);
                                                break;
                                            case 2:
                                                fzaVar3.d.u1(i);
                                                break;
                                            default:
                                                a2b a2bVar4 = fzaVar3.d;
                                                a2bVar4.b1(i, a2bVar4.c1, a2bVar4.k1);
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
        m.setOnTabLongClick(new eyc() { // from class: vc9
            @Override // eyc
            public final Object i(Integer num, Object obj) {
                upb storiesController;
                byte b3 = b;
                final fza fzaVar2 = fzaVar;
                gza gzaVar2 = gzaVar;
                switch (b3) {
                    case 0:
                        if (!gzaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                el.P(fzaVar2.a, fzaVar2.b, fzaVar2.c, new wka(fzaVar2, (byte) 5));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !gzaVar2.f) {
                            final int intValue = num.intValue();
                            a2b a2bVar = fzaVar2.d;
                            e eVar = a2bVar.k1;
                            storiesController = a2bVar.getStoriesController();
                            if (storiesController.h(a2bVar.c1)) {
                                g76 K = g76.K(eVar, view);
                                K.Z(new cb9(fzaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, xo6.M0(2131744248, null), new Runnable() { // from class: eza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        fza fzaVar3 = fzaVar2;
                                        switch (b52) {
                                            case 0:
                                                a2b a2bVar2 = fzaVar3.d;
                                                a2bVar2.a1(i, a2bVar2.c1, a2bVar2.k1);
                                                break;
                                            case 1:
                                                a2b a2bVar3 = fzaVar3.d;
                                                a2bVar3.c1(i, a2bVar3.c1, a2bVar3.k1);
                                                break;
                                            case 2:
                                                fzaVar3.d.u1(i);
                                                break;
                                            default:
                                                a2b a2bVar4 = fzaVar3.d;
                                                a2bVar4.b1(i, a2bVar4.c1, a2bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                a2bVar.h(new dw8(K, (byte) 18), eVar, a2bVar.c1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, xo6.M0(2131744243, null), new Runnable() { // from class: eza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        fza fzaVar3 = fzaVar2;
                                        switch (b52) {
                                            case 0:
                                                a2b a2bVar2 = fzaVar3.d;
                                                a2bVar2.a1(i, a2bVar2.c1, a2bVar2.k1);
                                                break;
                                            case 1:
                                                a2b a2bVar3 = fzaVar3.d;
                                                a2bVar3.c1(i, a2bVar3.c1, a2bVar3.k1);
                                                break;
                                            case 2:
                                                fzaVar3.d.u1(i);
                                                break;
                                            default:
                                                a2b a2bVar4 = fzaVar3.d;
                                                a2bVar4.b1(i, a2bVar4.c1, a2bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, xo6.M0(2131744240, null), new Runnable() { // from class: eza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        fza fzaVar3 = fzaVar2;
                                        switch (b52) {
                                            case 0:
                                                a2b a2bVar2 = fzaVar3.d;
                                                a2bVar2.a1(i, a2bVar2.c1, a2bVar2.k1);
                                                break;
                                            case 1:
                                                a2b a2bVar3 = fzaVar3.d;
                                                a2bVar3.c1(i, a2bVar3.c1, a2bVar3.k1);
                                                break;
                                            case 2:
                                                fzaVar3.d.u1(i);
                                                break;
                                            default:
                                                a2b a2bVar4 = fzaVar3.d;
                                                a2bVar4.b1(i, a2bVar4.c1, a2bVar4.k1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, xo6.M0(2131744246, null), new Runnable() { // from class: eza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        fza fzaVar3 = fzaVar2;
                                        switch (b52) {
                                            case 0:
                                                a2b a2bVar2 = fzaVar3.d;
                                                a2bVar2.a1(i, a2bVar2.c1, a2bVar2.k1);
                                                break;
                                            case 1:
                                                a2b a2bVar3 = fzaVar3.d;
                                                a2bVar3.c1(i, a2bVar3.c1, a2bVar3.k1);
                                                break;
                                            case 2:
                                                fzaVar3.d.u1(i);
                                                break;
                                            default:
                                                a2b a2bVar4 = fzaVar3.d;
                                                a2bVar4.b1(i, a2bVar4.c1, a2bVar4.k1);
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
        addView(m, mgf.e(-1, 42, 48));
        e(!ipbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((npb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        y5d y5dVar = this.b;
        int currentTabId = y5dVar != null ? y5dVar.getCurrentTabId() : 0;
        ipb ipbVar = this.c;
        boolean a = ipbVar.a();
        wc9 wc9Var = this.d;
        wc9Var.a = a;
        byte b = 1;
        this.a.n(true);
        e(!ipbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (wc9Var.i(i) != -1) {
                cn.h3(new uc9(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (y5dVar == null || currentTabId <= 0 || ipbVar.b(currentTabId) != null) {
            return;
        }
        y5dVar.f(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            y5d y5dVar = this.b;
            y5dVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            a2b a2bVar = ((gza) this).y;
            a2bVar.setReorderSaveShown(z3);
            boolean z4 = true;
            a2bVar.L1(true);
            a2bVar.W0();
            if (z) {
                return;
            }
            cn.r(this.x);
            int currentPosition = y5dVar.getCurrentPosition();
            wc9 wc9Var = this.d;
            int f = wc9Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            ipb ipbVar = this.c;
            if (z2) {
                if (z5) {
                    ipbVar.f();
                    ipbVar.g(false);
                }
            } else if (z5) {
                ipbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.n(z4);
            int i = wc9Var.i(f);
            y5dVar.g(0.0f, i, i);
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(m93.h);
            this.n.addUpdateListener(new f99(this, (byte) 3));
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
        ipb ipbVar = this.c;
        j38.f(ipbVar.a).b(this, j38.p3);
        if (this.s == ipbVar.h.isEmpty() || this.d.a != ipbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.c.a).n(this, j38.p3);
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
            cn.h3(new uc9(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
