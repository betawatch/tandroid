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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class x19 extends FrameLayout implements nt7 {
    public final sr0 a;
    public final lqc b;
    public final bdb c;
    public final w19 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final vj8 x;

    public x19(Context context, bdb bdbVar, final cna cnaVar) {
        super(context);
        this.w = new Rect();
        this.c = bdbVar;
        Objects.requireNonNull(bdbVar);
        this.x = new vj8(bdbVar, (byte) 25);
        final dna dnaVar = (dna) this;
        sr0 sr0Var = new sr0(dnaVar, context, cnaVar, (byte) 2);
        this.a = sr0Var;
        final byte b = 1;
        sr0Var.setAllowDisallowInterceptTouch(true);
        w19 w19Var = new w19(dnaVar);
        this.d = w19Var;
        w19Var.a = bdbVar.a();
        sr0Var.setAdapter(w19Var);
        sr0Var.setTranslationY(pl.M(42.0f));
        lqc k = sr0Var.k(10, true);
        this.b = k;
        k.h(lvb.xi, lvb.G6, lvb.vi, lvb.yi, lvb.s8);
        k.r = 12;
        final byte b2 = 0;
        k.setPreTabClick(new zjc() { // from class: u19
            @Override // zjc
            public final Object g(Integer num, Object obj) {
                mdb storiesController;
                byte b3 = b2;
                final cna cnaVar2 = cnaVar;
                dna dnaVar2 = dnaVar;
                switch (b3) {
                    case 0:
                        if (!dnaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                rj.P(cnaVar2.a, cnaVar2.b, cnaVar2.c, new pl9(cnaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !dnaVar2.f) {
                            final int intValue = num.intValue();
                            bqa bqaVar = cnaVar2.d;
                            e eVar = bqaVar.y1;
                            storiesController = bqaVar.getStoriesController();
                            if (storiesController.h(bqaVar.m1)) {
                                ny5 K = ny5.K(eVar, view);
                                K.Z(new f09(cnaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, ag6.M0(2131744396, null), new Runnable() { // from class: bna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b5) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                break;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                break;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                break;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                bqaVar.h(new vp8(K, (byte) 17), eVar, bqaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ag6.M0(2131744391, null), new Runnable() { // from class: bna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b52) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                break;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                break;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                break;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ag6.M0(2131744388, null), new Runnable() { // from class: bna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b52) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                break;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                break;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                break;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ag6.M0(2131744394, null), new Runnable() { // from class: bna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b52) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                break;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                break;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                break;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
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
        k.setOnTabLongClick(new zjc() { // from class: u19
            @Override // zjc
            public final Object g(Integer num, Object obj) {
                mdb storiesController;
                byte b3 = b;
                final cna cnaVar2 = cnaVar;
                dna dnaVar2 = dnaVar;
                switch (b3) {
                    case 0:
                        if (!dnaVar2.f) {
                            if (num.intValue() != -1) {
                                break;
                            } else {
                                rj.P(cnaVar2.a, cnaVar2.b, cnaVar2.c, new pl9(cnaVar2, (byte) 29));
                                break;
                            }
                        } else {
                            break;
                        }
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !dnaVar2.f) {
                            final int intValue = num.intValue();
                            bqa bqaVar = cnaVar2.d;
                            e eVar = bqaVar.y1;
                            storiesController = bqaVar.getStoriesController();
                            if (storiesController.h(bqaVar.m1)) {
                                ny5 K = ny5.K(eVar, view);
                                K.Z(new f09(cnaVar2));
                                final byte b4 = 0;
                                K.b(R.drawable.menu_add_stories, ag6.M0(2131744396, null), new Runnable() { // from class: bna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b4;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b52) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                break;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                break;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                break;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                bqaVar.h(new vp8(K, (byte) 17), eVar, bqaVar.m1, intValue);
                                final byte b5 = 1;
                                K.b(R.drawable.msg_edit, ag6.M0(2131744391, null), new Runnable() { // from class: bna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b52) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                break;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                break;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                break;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b6 = 2;
                                K.b(R.drawable.tabs_reorder, ag6.M0(2131744388, null), new Runnable() { // from class: bna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b52) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                break;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                break;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                break;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
                                                break;
                                        }
                                    }
                                }, false);
                                final byte b7 = 3;
                                K.b(R.drawable.msg_delete, ag6.M0(2131744394, null), new Runnable() { // from class: bna
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b7;
                                        int i = intValue;
                                        cna cnaVar3 = cnaVar2;
                                        switch (b52) {
                                            case 0:
                                                bqa bqaVar2 = cnaVar3.d;
                                                bqaVar2.Y0(i, bqaVar2.m1, bqaVar2.y1);
                                                break;
                                            case 1:
                                                bqa bqaVar3 = cnaVar3.d;
                                                bqaVar3.a1(i, bqaVar3.m1, bqaVar3.y1);
                                                break;
                                            case 2:
                                                cnaVar3.d.s1(i);
                                                break;
                                            default:
                                                bqa bqaVar4 = cnaVar3.d;
                                                bqaVar4.Z0(i, bqaVar4.m1, bqaVar4.y1);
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
        addView(k, j0f.e(-1, 42, 48));
        e(!bdbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((gdb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        return (!this.f || (arrayList = this.h) == null || arrayList.equals(getAlbumIds())) ? false : true;
    }

    public final void b() {
        lqc lqcVar = this.b;
        int currentTabId = lqcVar != null ? lqcVar.getCurrentTabId() : 0;
        bdb bdbVar = this.c;
        boolean a = bdbVar.a();
        w19 w19Var = this.d;
        w19Var.a = a;
        byte b = 1;
        this.a.l(true);
        e(!bdbVar.h.isEmpty(), true, false);
        int i = this.e;
        if (i > 0) {
            if (w19Var.i(i) != -1) {
                pl.f3(new v19(this, this.e, b), 500L);
                this.e = 0;
                return;
            }
            return;
        }
        if (lqcVar == null || currentTabId <= 0 || bdbVar.b(currentTabId) != null) {
            return;
        }
        lqcVar.e(0, 0);
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        if (this.f != z) {
            this.f = z;
            lqc lqcVar = this.b;
            lqcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z3 = this.f;
            bqa bqaVar = ((dna) this).y;
            bqaVar.setReorderSaveShown(z3);
            boolean z4 = true;
            bqaVar.L1(true);
            bqaVar.U0();
            if (z) {
                return;
            }
            pl.r(this.x);
            int currentPosition = lqcVar.getCurrentPosition();
            w19 w19Var = this.d;
            int f = w19Var.f(currentPosition);
            ArrayList arrayList = this.h;
            boolean z5 = arrayList == null || !arrayList.equals(getAlbumIds());
            bdb bdbVar = this.c;
            if (z2) {
                if (z5) {
                    bdbVar.f();
                    bdbVar.g(false);
                }
            } else if (z5) {
                bdbVar.e(this.h);
            }
            this.h = null;
            if (!z2 && z5) {
                z4 = false;
            }
            this.a.l(z4);
            int i = w19Var.i(f);
            lqcVar.f(0.0f, i, i);
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
            this.n.setInterpolator(j63.h);
            this.n.addUpdateListener(new pd6(this, (byte) 28));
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
        bdb bdbVar = this.c;
        rt7.f(bdbVar.a).b(this, rt7.m3);
        if (this.s == bdbVar.h.isEmpty() || this.d.a != bdbVar.a()) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.c.a).n(this, rt7.m3);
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
            pl.f3(new v19(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
