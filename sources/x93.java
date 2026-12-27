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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x93 {
    public eo0 A;
    public boolean D;
    public final w93 a;
    public final WindowManager b;
    public final pga c;
    public final boolean d;
    public float e;
    public float g;
    public float h;
    public float j;
    public boolean k;
    public boolean l;
    public final t93 m;
    public final vl9 n;
    public final ArrayList p;
    public d99 q;
    public boolean r;
    public final e s;
    public final krd t;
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
    public x93(int i, e eVar, ArrayList arrayList, HashSet hashSet, vl9 vl9Var, krd krdVar, boolean z) {
        int i2;
        byte b = 0;
        this.z = i;
        this.p = arrayList;
        this.s = eVar;
        this.t = krdVar;
        Context context = eVar != null ? eVar.getContext() : vl9Var.getContext();
        pga pgaVar = new pga(this, context);
        this.c = pgaVar;
        pgaVar.setOnClickListener(new t91(this, (byte) 26));
        boolean z2 = i == 2 || i == 4 || i == 5 || z;
        this.d = z2;
        w93 w93Var = new w93(this, context);
        this.a = w93Var;
        boolean z3 = z2;
        t93 t93Var = new t93(this, eVar, context, vl9Var.getWindowType(), i != 1, krdVar, vl9Var, eVar);
        this.m = t93Var;
        t93Var.setOutlineProvider(new u93(this));
        t93Var.setClipToOutline(true);
        boolean z4 = vl9Var.k1;
        boolean z5 = vl9Var.l1;
        if (t93Var.P1 != z4) {
            t93Var.P1 = z4;
            t93Var.Q1 = z5;
            nia niaVar = t93Var.l0;
            if (niaVar != null) {
                niaVar.invalidate();
            }
            dia diaVar = t93Var.m0;
            if (diaVar != null) {
                diaVar.invalidate();
            }
        }
        t93Var.setOnLongPressedListener(new mgf((Object) vl9Var, (byte) 25));
        t93Var.setOnRecentClearedListener(new sr5());
        t93Var.setRecentReactions(arrayList);
        t93Var.setSelectedReactions((HashSet<jm9>) hashSet);
        t93Var.setDrawBackground(false);
        t93Var.q(null);
        w93Var.addView(t93Var, tzg.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        if (i == 5) {
            w93Var.setClipChildren(false);
            w93Var.setClipToPadding(false);
            pgaVar.setClipChildren(false);
            pgaVar.setClipToPadding(false);
            i2 = 2;
        } else {
            i2 = 16;
        }
        float f = i2;
        pgaVar.addView(w93Var, tzg.d(-1, -1.0f, i == 5 ? 85 : 48, f, f, f, 16.0f));
        pgaVar.setClipChildren(false);
        if (i == 1 || (vl9Var.getDelegate() != null && vl9Var.getDelegate().F0())) {
            t93Var.setBackgroundDelegate(new eb2((Object) this, (Object) vl9Var, (byte) 15));
        }
        if (z3) {
            ((ViewGroup) vl9Var.getParent()).addView(pgaVar);
        } else {
            WindowManager.LayoutParams b2 = b(false);
            WindowManager windowManager = an.X(context).getWindowManager();
            this.b = windowManager;
            an.x3(windowManager, pgaVar, b2);
            windowManager.addView(pgaVar, b2);
        }
        this.n = vl9Var;
        vl9Var.setOnSwitchedToLoopView(new r93(this, b));
        vl9Var.g1 = true;
        vl9Var.invalidate();
        an.i3(new sz2((Object) this, (Object) vl9Var, (byte) 22), 50L);
        if (i != 5) {
            e38.e().k(e38.l1, 7);
        }
    }

    public static void g(View view, float f) {
        if (view instanceof zia) {
            ((zia) view).setAnimatedScale(f);
        } else if (view instanceof r54) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public final void a(boolean z) {
        View view;
        if (this.F.isEmpty()) {
            h(false);
            tu5.a();
            this.C.e();
            t93 t93Var = this.m;
            t93Var.setEnterAnimationInProgress(false);
            nia niaVar = t93Var.l0;
            if (z) {
                t93Var.h0.m(false);
                niaVar.invalidate();
                niaVar.n1();
                t93Var.j0.a();
                t93Var.sendAccessibilityEvent(32);
                vl9 vl9Var = this.n;
                vl9Var.setImportantForAccessibility(4);
                int i = 0;
                while (true) {
                    if (i >= niaVar.getChildCount()) {
                        view = null;
                        break;
                    } else {
                        if (niaVar.getChildAt(i) instanceof zia) {
                            view = niaVar.getChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
                if (view != null) {
                    view.performAccessibilityAction(64, null);
                } else {
                    t93Var.performAccessibilityAction(64, null);
                }
                if (vl9Var.getPullingLeftProgress() > 0.0f) {
                    vl9Var.S0 = false;
                    ValueAnimator valueAnimator = vl9Var.C0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    vl9Var.F0 = 0.0f;
                    pga pgaVar = vl9Var.W;
                    if (pgaVar != null) {
                        pgaVar.invalidate();
                    }
                    vl9Var.invalidate();
                } else {
                    vl9Var.S0 = true;
                    ValueAnimator valueAnimator2 = vl9Var.C0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    vl9Var.F0 = 0.0f;
                    pga pgaVar2 = vl9Var.W;
                    if (pgaVar2 != null) {
                        pgaVar2.invalidate();
                    }
                    vl9Var.invalidate();
                }
                dia diaVar = t93Var.m0;
                for (int i2 = 0; i2 < niaVar.i3.size(); i2++) {
                    ArrayList arrayList = (ArrayList) niaVar.i3.valueAt(i2);
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        if (((zia) arrayList.get(i3)).b) {
                            ((zia) arrayList.get(i3)).b = false;
                            ((zia) arrayList.get(i3)).invalidate();
                        }
                    }
                }
                niaVar.invalidate();
                for (int i4 = 0; i4 < diaVar.i3.size(); i4++) {
                    ArrayList arrayList2 = (ArrayList) diaVar.i3.valueAt(i4);
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (((zia) arrayList2.get(i5)).b) {
                            ((zia) arrayList2.get(i5)).b = false;
                            ((zia) arrayList2.get(i5)).invalidate();
                        }
                    }
                }
                diaVar.invalidate();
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
        h9b h9bVar;
        boolean z4;
        t93 t93Var = this.m;
        byte b = this.z;
        pga pgaVar = this.c;
        int[] iArr = this.B;
        w93 w93Var = this.a;
        RectF rectF = this.f;
        vl9 vl9Var = this.n;
        rectF.set(vl9Var.x);
        this.e = vl9Var.H;
        int[] iArr2 = new int[2];
        if (z) {
            vl9Var.getLocationOnScreen(iArr);
        }
        pgaVar.getLocationOnScreen(iArr2);
        float topOffset = vl9Var.getTopOffset() + ((((iArr[1] - iArr2[1]) - an.M(44.0f)) - an.M(52.0f)) - (t93Var.S0 ? an.M(26.0f) : 0));
        if (vl9Var.J0) {
            topOffset = (iArr[1] - iArr2[1]) - an.M(12.0f);
        }
        if (w93Var.getMeasuredHeight() + topOffset > pgaVar.getMeasuredHeight() - an.M(32.0f)) {
            topOffset = (pgaVar.getMeasuredHeight() - an.M(32.0f)) - w93Var.getMeasuredHeight();
        }
        if (topOffset < an.M(16.0f)) {
            topOffset = an.M(16.0f);
        }
        if (b == 5) {
            topOffset = Math.min(topOffset, 0.0f);
        }
        if (b == 1) {
            r18 = 1;
            w93Var.setTranslationX(((pgaVar.getMeasuredWidth() - w93Var.getMeasuredWidth()) / 2.0f) - an.M(16.0f));
        } else {
            boolean z5 = true;
            if (b == 2 || b == 4) {
                w93Var.setTranslationX((iArr[0] - iArr2[0]) - an.M(18.0f));
                r18 = z5;
            } else {
                w93Var.setTranslationX((iArr[0] - iArr2[0]) - an.M(2.0f));
                r18 = z5;
            }
        }
        if (z) {
            this.u = topOffset;
            w93Var.setTranslationY(topOffset);
        } else {
            this.u = w93Var.getTranslationY();
        }
        float x = (iArr[0] - iArr2[0]) - w93Var.getX();
        this.g = x;
        float y = (iArr[r18] - iArr2[r18]) - w93Var.getY();
        this.h = y;
        rectF.offset(x, y);
        vl9Var.setCustomEmojiEnterProgress(this.j);
        if (z) {
            z2 = (pxa.o() < 2 || !il6.e(8200)) ? false : r18;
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
        t93Var.setEnterAnimationInProgress(z3);
        t93Var.h0.m(z && this.x);
        this.C.d();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = true;
        float f = this.j;
        if (b == 4) {
            h9bVar = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
        } else {
            float[] fArr = {f, z ? 1.0f : 0.0f};
            h9b h9bVar2 = new h9b();
            h9bVar2.a = 0;
            h9bVar2.b = 0;
            h9bVar2.setFloatValues(fArr);
            h9bVar = h9bVar2;
        }
        this.y = h9bVar;
        h9bVar.addUpdateListener(new t40((byte) 3, this, z));
        if (!z) {
            i();
        }
        byte b2 = 26;
        this.y.addListener(new a8(b2, this, z));
        if (b == 4) {
            this.y.setDuration(420L);
            this.y.setInterpolator(d93.h);
        } else {
            boolean z6 = this.x;
            ValueAnimator valueAnimator2 = this.y;
            if (z6) {
                valueAnimator2.setDuration(450L);
                w50.p(0.5f, this.y);
            } else {
                valueAnimator2.setDuration(350L);
                this.y.setInterpolator(d93.f);
            }
        }
        w93Var.invalidate();
        h(true);
        if (z) {
            vl9Var.setCustomEmojiReactionsBackground(false);
            ValueAnimator valueAnimator3 = this.y;
            Objects.requireNonNull(valueAnimator3);
            xc2 xc2Var = new xc2(valueAnimator3, b2);
            tu5.f = this.x;
            tu5.e = true;
            tu5.g = false;
            if (tu5.d) {
                tu5.d = false;
            }
            tu5.c = xc2Var;
        } else {
            vl9Var.S0 = true;
            vl9Var.invalidate();
            this.y.setStartDelay(30L);
            this.y.start();
        }
        HashSet hashSet = tu5.a;
        i13 i13Var = nz5.z().p;
        if (((CountDownLatch) i13Var.c) == null) {
            z4 = true;
            i13Var.c = new CountDownLatch(1);
        } else {
            z4 = true;
        }
        tu5.b = z4;
        tu5.e = false;
        tu5.g = false;
    }

    public final void d() {
        if (this.r) {
            return;
        }
        vl9 vl9Var = this.n;
        if (vl9Var != null) {
            ValueAnimator valueAnimator = vl9Var.C0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            vl9Var.F0 = 0.0f;
            pga pgaVar = vl9Var.W;
            if (pgaVar != null) {
                pgaVar.invalidate();
            }
            vl9Var.invalidate();
        }
        q51.e();
        this.r = true;
        an.x1(this.c);
        c(false);
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof rx1) {
                ((rx1) eVar).ta(true, true);
            }
        }
    }

    public final void e() {
        if (this.r) {
            return;
        }
        q51.e();
        this.r = true;
        pga pgaVar = this.c;
        an.x1(pgaVar);
        pgaVar.animate().alpha(0.0f).setDuration(150L).setListener(new v93(this, (byte) 1));
        if (this.w) {
            e eVar = this.s;
            if (eVar instanceof rx1) {
                ((rx1) eVar).ta(true, true);
            }
        }
    }

    public final void f() {
        byte b = 1;
        if (this.z != 5) {
            e38.e().k(e38.m1, 7);
        }
        an.h3(new r93(this, b));
    }

    public final void h(boolean z) {
        int i = z ? 2 : 0;
        t93 t93Var = this.m;
        t93Var.l0.setLayerType(i, null);
        t93Var.j0.setLayerType(i, null);
        if (!this.x) {
            t93Var.i0.setLayerType(i, null);
            t93Var.h0.setLayerType(i, null);
        } else {
            for (int i2 = 0; i2 < Math.min(t93Var.h0.b.getChildCount(), 16); i2++) {
                t93Var.h0.b.getChildAt(i2).setLayerType(i, null);
            }
        }
    }

    public final void i() {
        int i = 0;
        while (true) {
            t93 t93Var = this.m;
            nia niaVar = t93Var.l0;
            nia niaVar2 = t93Var.l0;
            if (i >= niaVar.getChildCount()) {
                return;
            }
            if (niaVar2.getChildAt(i) instanceof zia) {
                zia ziaVar = (zia) niaVar2.getChildAt(i);
                if (ziaVar.x != null) {
                    ziaVar.b = false;
                    ziaVar.invalidate();
                }
            }
            i++;
        }
    }

    public final void j(boolean z, float f) {
        RectF rectF;
        HashSet hashSet;
        t93 t93Var = this.m;
        float y = t93Var.getY();
        kia kiaVar = t93Var.e0;
        float y2 = kiaVar.getY() + y;
        nia niaVar = t93Var.l0;
        int y3 = (int) (niaVar.getY() + y2);
        ArrayList arrayList = null;
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = niaVar.getChildCount();
            rectF = this.i;
            hashSet = this.E;
            if (i >= childCount) {
                break;
            }
            View childAt = niaVar.getChildAt(i);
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
        int y4 = (int) (t93Var.h0.getY() + kiaVar.getY() + t93Var.getY());
        for (int i2 = 0; i2 < t93Var.h0.b.getChildCount(); i2++) {
            View childAt2 = t93Var.h0.b.getChildAt(i2);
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
            t93Var.o0.invalidate();
        }
        if (arrayList != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new em(this, arrayList, (byte) 11));
            this.F.add(ofFloat);
            ofFloat.addListener(new oy((Object) this, (Object) ofFloat, z, (byte) 3));
            if (this.z == 4) {
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(d93.h);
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
        t93 t93Var = this.m;
        t93Var.j0.setAlpha(this.j);
        t93Var.l0.setAlpha(this.j);
        t93Var.m0.setAlpha(this.j);
        t93Var.h0.setAlpha(this.j);
        t93Var.i0.setAlpha(this.j);
    }

    public final void l() {
        t93 t93Var = this.m;
        kia kiaVar = t93Var.e0;
        kia kiaVar2 = t93Var.e0;
        boolean z = this.x;
        w93 w93Var = this.a;
        kiaVar.setTranslationX(z ? 0.0f : w93Var.f);
        kiaVar2.setTranslationY(w93Var.h);
        kiaVar2.setPivotX(w93Var.r);
        kiaVar2.setPivotY(w93Var.s);
        kiaVar2.setScaleX(w93Var.n);
        kiaVar2.setScaleY(w93Var.n);
    }
}
