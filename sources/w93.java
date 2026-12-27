// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w93 {
    public eo0 A;
    public boolean D;
    public final v93 a;
    public final WindowManager b;
    public final qfa c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final s93 m;
    public final wk9 n;
    public final ArrayList p;
    public e89 q;
    public boolean r;
    public final e s;
    public final bqd t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public ValueAnimator y;
    public final byte z;
    public final RectF f = new RectF();
    public final RectF i = new RectF();
    private final Path o = new Path();
    public final int[] B = new int[2];
    public final pp C = new pp((int[]) null);
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public int G = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public w93(int i, e eVar, ArrayList arrayList, HashSet hashSet, wk9 wk9Var, bqd bqdVar, boolean z) {
        int i2;
        byte b = 0;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = bqdVar;
        Context context = eVar != null ? eVar.getContext() : wk9Var.getContext();
        qfa qfaVar = new qfa(this, context);
        this.c = qfaVar;
        qfaVar.setOnClickListener(new s91(this, (byte) 26));
        boolean z2 = i == 2 || i == 4 || i == 5 || z;
        this.d = z2;
        v93 v93Var = new v93(this, context);
        this.a = v93Var;
        boolean z3 = z2;
        s93 s93Var = new s93(this, eVar, context, wk9Var.getWindowType(), i != 1, bqdVar, wk9Var, eVar);
        this.m = s93Var;
        s93Var.setOutlineProvider(new t93(this));
        s93Var.setClipToOutline(true);
        boolean z4 = wk9Var.k1;
        boolean z5 = wk9Var.l1;
        if (s93Var.P1 != z4) {
            s93Var.P1 = z4;
            s93Var.Q1 = z5;
            nha nhaVar = s93Var.l0;
            if (nhaVar != null) {
                nhaVar.invalidate();
            }
            dha dhaVar = s93Var.m0;
            if (dhaVar != null) {
                dhaVar.invalidate();
            }
        }
        s93Var.setOnLongPressedListener(new xef((Object) wk9Var, (byte) 25));
        s93Var.setOnRecentClearedListener(new qr5());
        s93Var.setRecentReactions(arrayList);
        s93Var.setSelectedReactions((HashSet<kl9>) hashSet);
        s93Var.setDrawBackground(false);
        s93Var.q(null);
        v93Var.addView(s93Var, hyg.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            v93Var.setClipChildren(false);
            v93Var.setClipToPadding(false);
            qfaVar.setClipChildren(false);
            qfaVar.setClipToPadding(false);
            i2 = 2;
        } else {
            i2 = 16;
        }
        float f = i2;
        qfaVar.addView(v93Var, hyg.d(-1, -1.0f, i == 5 ? 85 : 48, f, f, f, 16.0f));
        qfaVar.setClipChildren(false);
        if (i == 1 || (wk9Var.getDelegate() != null && wk9Var.getDelegate().E0())) {
            s93Var.setBackgroundDelegate(new db2((Object) this, (Object) wk9Var, (byte) 15));
        }
        if (z3) {
            ((ViewGroup) wk9Var.getParent()).addView(qfaVar);
        } else {
            WindowManager.LayoutParams b2 = b(false);
            WindowManager windowManager = an.X(context).getWindowManager();
            this.b = windowManager;
            an.x3(windowManager, qfaVar, b2);
            windowManager.addView(qfaVar, b2);
        }
        this.n = wk9Var;
        wk9Var.setOnSwitchedToLoopView(new q93(this, b));
        wk9Var.g1 = true;
        wk9Var.invalidate();
        an.i3(new rz2((Object) this, (Object) wk9Var, (byte) 22), 50L);
        if (i != 5) {
            q28.e().k(q28.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof zha) {
            ((zha) view).setAnimatedScale(f);
        } else if (view instanceof q54) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            ru5.a();
            this.C.e();
            s93 s93Var = this.m;
            s93Var.setEnterAnimationInProgress(false);
            nha nhaVar = s93Var.l0;
            if (z) {
                s93Var.h0.m(false);
                nhaVar.invalidate();
                nhaVar.n1();
                s93Var.j0.a();
                s93Var.sendAccessibilityEvent(32);
                wk9 wk9Var = this.n;
                wk9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i >= nhaVar.getChildCount()) {
                        view = null;
                        break;
                    } else {
                        if (nhaVar.getChildAt(i) instanceof zha) {
                            view = nhaVar.getChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    s93Var.performAccessibilityAction(64, null);
                }
                if (wk9Var.getPullingLeftProgress() > 0.0f) {
                    wk9Var.S0 = false;
                    ValueAnimator valueAnimator = wk9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    wk9Var.F0 = 0.0f;
                    qfa qfaVar = wk9Var.W;
                    if (qfaVar != null) {
                        qfaVar.invalidate();
                    }
                    wk9Var.invalidate();
                } else {
                    wk9Var.S0 = true;
                    ValueAnimator valueAnimator2 = wk9Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    wk9Var.F0 = 0.0f;
                    qfa qfaVar2 = wk9Var.W;
                    if (qfaVar2 != null) {
                        qfaVar2.invalidate();
                    }
                    wk9Var.invalidate();
                }
                dha dhaVar = s93Var.m0;
                for (int i2 = 0; i2 < nhaVar.i3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) nhaVar.i3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((zha) arrayList.get(i3)).b) {
                            ((zha) arrayList.get(i3)).b = false;
                            ((zha) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                nhaVar.invalidate();
                for (int i4 = 0; i4 < dhaVar.i3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) dhaVar.i3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((zha) arrayList2.get(i5)).b) {
                            ((zha) arrayList2.get(i5)).b = false;
                            ((zha) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                dhaVar.invalidate();
                i();
                this.a.invalidate();
            }
        }
    }

    public final WindowManager.LayoutParams b(boolean z) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        byte b = this.z;
        layoutParams.type = (b == 0 || b == 3) ? 1000 : 99;
        layoutParams.softInputMode = 16;
        if (z) {
            layoutParams.flags = 65792;
        } else {
            layoutParams.flags = 65800;
        }
        layoutParams.format = -3;
        return layoutParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r2v15, types: [android.animation.ValueAnimator] */
    public final void c(boolean z) {
        ?? r18;
        boolean z2;
        boolean z3;
        i8b i8bVar;
        boolean z4;
        s93 s93Var = this.m;
        byte b = this.z;
        qfa qfaVar = this.c;
        int[] iArr = this.B;
        v93 v93Var = this.a;
        RectF rectF = this.f;
        wk9 wk9Var = this.n;
        rectF.set(wk9Var.x);
        this.e = wk9Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            wk9Var.getLocationOnScreen(iArr);
        }
        qfaVar.getLocationOnScreen(iArr2);
        float topOffset = wk9Var.getTopOffset() + ((((iArr[1] - iArr2[1]) - an.M(44.0f)) - an.M(52.0f)) - (s93Var.S0 ? an.M(26.0f) : 0));
        if (wk9Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - an.M(12.0f);
        }
        if (v93Var.getMeasuredHeight() + topOffset > qfaVar.getMeasuredHeight() - an.M(32.0f)) {
            topOffset = (qfaVar.getMeasuredHeight() - an.M(32.0f)) - v93Var.getMeasuredHeight();
        }
        if (topOffset < an.M(16.0f)) {
            topOffset = an.M(16.0f);
        }
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            v93Var.setTranslationX(((qfaVar.getMeasuredWidth() - v93Var.getMeasuredWidth()) / 2.0f) - an.M(16.0f));
        } else {
            boolean z5 = true;
            if (b == 2 || b == 4) {
                v93Var.setTranslationX((iArr[0] - iArr2[0]) - an.M(18.0f));
                r18 = z5;
            } else {
                v93Var.setTranslationX((iArr[0] - iArr2[0]) - an.M(2.0f));
                r18 = z5;
            }
        }
        if (z) {
            this.u = topOffset;
            v93Var.setTranslationY(topOffset);
        } else {
            this.u = v93Var.getTranslationY();
        }
        float x = (iArr[0] - iArr2[0]) - v93Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - v93Var.getY();
        this.h = y;
        rectF.offset(x, y);
        wk9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            z2 = (pwa.o() < 2 || !gl6.e(8200)) ? false : r18;
            this.x = z2;
            this.k = false;
        } else {
            this.x = false;
            z2 = false;
        }
        if (z2) {
            z3 = r18;
            j(z3, 0.0f);
        } else {
            z3 = r18;
        }
        k();
        s93Var.setEnterAnimationInProgress(z3);
        s93Var.h0.m(z && this.x);
        this.C.d();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = true;
        float f = this.j;
        if (b == 4) {
            i8bVar = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        } else {
            float[] fArr = {f, z ? 1.0f : 0.0f};
            i8b i8bVar2 = new i8b();
            i8bVar2.a = 0;
            i8bVar2.b = 0;
            i8bVar2.setFloatValues(fArr);
            i8bVar = i8bVar2;
        }
        this.y = i8bVar;
        i8bVar.addUpdateListener(new t40((byte) 3, this, z));
        if (!z) {
            i();
        }
        byte b2 = 26;
        this.y.addListener(new a8(b2, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(c93.h);
        } else {
            boolean z6 = this.x;
            ValueAnimator valueAnimator2 = this.y;
            if (z6) {
                valueAnimator2.setDuration(450L);
                w50.p(0.5f, this.y);
            } else {
                valueAnimator2.setDuration(350L);
                this.y.setInterpolator(c93.f);
            }
        }
        v93Var.invalidate();
        h(true);
        if (z) {
            wk9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator3 = this.y;
            Objects.requireNonNull(valueAnimator3);
            wc2 wc2Var = new wc2(valueAnimator3, b2);
            ru5.f = this.x;
            ru5.e = true;
            ru5.g = false;
            if (ru5.d) {
                ru5.d = false;
            }
            ru5.c = wc2Var;
        } else {
            wk9Var.S0 = true;
            wk9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        }
        HashSet hashSet = ru5.a;
        h13 h13Var = lz5.z().p;
        if (((CountDownLatch) h13Var.c) == null) {
            z4 = true;
            h13Var.c = new CountDownLatch(1);
        } else {
            z4 = true;
        }
        ru5.b = z4;
        ru5.e = false;
        ru5.g = false;
    }

    public final void d() {
        if (this.r) {
            return;
        }
        wk9 wk9Var = this.n;
        if (wk9Var != null) {
            ValueAnimator valueAnimator = wk9Var.C0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            wk9Var.F0 = 0.0f;
            qfa qfaVar = wk9Var.W;
            if (qfaVar != null) {
                qfaVar.invalidate();
            }
            wk9Var.invalidate();
        }
        p51.e();
        this.r = true;
        an.x1(this.c);
        c(false);
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof qx1) {
                ((qx1) eVar).ta(true, true);
            }
        }
    }

    public final void e() {
        if (this.r) {
            return;
        }
        p51.e();
        this.r = true;
        qfa qfaVar = this.c;
        an.x1(qfaVar);
        qfaVar.animate().alpha(0.0f).setDuration(150L).setListener(new u93(this, (byte) 1));
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof qx1) {
                ((qx1) eVar).ta(true, true);
            }
        }
    }

    public final void f() {
        byte b = 1;
        if (this.z != 5) {
            q28.e().k(q28.m1, 7);
        }
        an.h3(new q93(this, b));
    }

    public final void h(boolean z) {
        int i = z ? 2 : 0;
        s93 s93Var = this.m;
        s93Var.l0.setLayerType(i, null);
        s93Var.j0.setLayerType(i, null);
        if (!this.x) {
            s93Var.i0.setLayerType(i, null);
            s93Var.h0.setLayerType(i, null);
        } else {
            for (int i2 = 0; i2 < Math.min(s93Var.h0.b.getChildCount(), 16); i2++) {
                s93Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
        }
    }

    public final void i() {
        int i = 0;
        while (true) {
            s93 s93Var = this.m;
            nha nhaVar = s93Var.l0;
            nha nhaVar2 = s93Var.l0;
            if (i >= nhaVar.getChildCount()) {
                return;
            }
            if (nhaVar2.getChildAt(i) instanceof zha) {
                zha zhaVar = (zha) nhaVar2.getChildAt(i);
                if (zhaVar.x != null) {
                    zhaVar.b = false;
                    zhaVar.invalidate();
                }
            }
            i++;
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        s93 s93Var = this.m;
        float y = s93Var.getY();
        kha khaVar = s93Var.e0;
        float y2 = khaVar.getY() + y;
        nha nhaVar = s93Var.l0;
        int y3 = (int) (nhaVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = nhaVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = nhaVar.getChildAt(i);
            if (!hashSet.contains(childAt)) {
                float measuredHeight = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop() + y3;
                if (measuredHeight >= rectF.bottom || measuredHeight <= rectF.top || f == 0.0f) {
                    g(childAt, 0.0f);
                    z2 = true;
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(childAt);
                    hashSet.add(childAt);
                }
            }
            i++;
        }
        int y4 = (int) (s93Var.h0.getY() + khaVar.getY() + s93Var.getY());
        for (int i2 = 0; i2 < s93Var.h0.b.getChildCount(); i2++) {
            View childAt2 = s93Var.h0.b.getChildAt(i2);
            if (!hashSet.contains(childAt2)) {
                float measuredHeight2 = (childAt2.getMeasuredHeight() / 2.0f) + childAt2.getTop() + y4;
                if (measuredHeight2 >= rectF.bottom || measuredHeight2 <= rectF.top || f == 0.0f) {
                    g(childAt2, 0.0f);
                    z2 = true;
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(childAt2);
                    hashSet.add(childAt2);
                }
            }
        }
        if (z2) {
            s93Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new em(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new oy((Object) this, (Object) ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(c93.h);
            } else {
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(new OvershootInterpolator(1.0f));
            }
            ofFloat.start();
        }
    }

    public final void k() {
        if (this.x) {
            return;
        }
        s93 s93Var = this.m;
        s93Var.j0.setAlpha(this.j);
        s93Var.l0.setAlpha(this.j);
        s93Var.m0.setAlpha(this.j);
        s93Var.h0.setAlpha(this.j);
        s93Var.i0.setAlpha(this.j);
    }

    public final void l() {
        s93 s93Var = this.m;
        kha khaVar = s93Var.e0;
        kha khaVar2 = s93Var.e0;
        boolean z = this.x;
        v93 v93Var = this.a;
        khaVar.setTranslationX(z ? 0.0f : v93Var.f);
        khaVar2.setTranslationY(v93Var.h);
        khaVar2.setPivotX(v93Var.r);
        khaVar2.setPivotY(v93Var.s);
        khaVar2.setScaleX(v93Var.n);
        khaVar2.setScaleY(v93Var.n);
    }
}
