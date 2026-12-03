// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vj3 extends fd9 {
    public boolean a;
    public final /* synthetic */ rl3 b;
    public final /* synthetic */ ll3 c;
    public final /* synthetic */ sl3 d;

    public vj3(sl3 sl3Var, rl3 rl3Var, ll3 ll3Var) {
        this.d = sl3Var;
        this.b = rl3Var;
        this.c = ll3Var;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        sl3 sl3Var = this.d;
        if (i == 1) {
            this.a = true;
            sl3Var.g3 = true;
            xp xpVar = sl3Var.f0[0].b;
            ValueAnimator valueAnimator = (ValueAnimator) xpVar.c;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ((ValueAnimator) xpVar.c).cancel();
                xpVar.c = null;
            }
            if (sl3Var.Y.r.getText().length() == 0 && sl3Var.Y.r.hasFocus()) {
                pl.v1(sl3Var.Y.r);
                sl3Var.Y.r.clearFocus();
            }
        } else {
            sl3Var.g3 = false;
        }
        if (i == 0) {
            this.a = false;
            sl3Var.g2 = false;
            boolean z2 = sl3Var.d1;
            rl3 rl3Var = this.b;
            if (z2) {
                sl3Var.d1 = false;
                if (sl3Var.f1) {
                    ol3 ol3Var = rl3Var.a;
                    int i2 = ol3.C3;
                    ol3Var.K1();
                    sl3Var.f1 = false;
                }
                rl3Var.d.f();
            }
            sl3Var.J2(rl3Var);
        }
        z = ((e) sl3Var).isPaused;
        if (z) {
            return;
        }
        sl3Var.w4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean] */
    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vs3 vs3Var;
        ol3 ol3Var;
        a aVar;
        a aVar2;
        View childAt;
        boolean z;
        Object[] objArr;
        this.c.X();
        rl3 rl3Var = this.b;
        rj3 rj3Var = rl3Var.y;
        int i3 = -i2;
        ArrayList arrayList = rj3Var.x;
        ArrayList arrayList2 = rj3Var.o;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = ((pd9) arrayList2.get(i4)).a;
                view.setTranslationY(view.getTranslationY() + i3);
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = ((pd9) arrayList.get(i5)).a;
                view2.setTranslationY(view2.getTranslationY() + i3);
            }
        }
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < recyclerView.getChildCount(); i8++) {
            int S = RecyclerView.S(recyclerView.getChildAt(i8));
            if (S >= 0) {
                if (i6 == -1 || S > i6) {
                    i6 = S;
                }
                if (i7 == -1 || S < i7) {
                    i7 = S;
                }
            }
        }
        sl3 sl3Var = this.d;
        sl3Var.M2(rl3Var);
        sl3Var.R = true;
        View view3 = sl3Var.fragmentView;
        if (view3 != null) {
            view3.invalidate();
        }
        if (sl3Var.T0 != 10 && this.a && recyclerView.getChildCount() > 0 && i7 != -1) {
            pd9 L = recyclerView.L(i7);
            if (!sl3Var.y3() || (L != null && L.b() >= 0)) {
                int top = L != null ? L.a.getTop() : 0;
                int i9 = sl3Var.a2;
                if (i9 == i7) {
                    int i10 = sl3Var.b2;
                    int i11 = i10 - top;
                    z = top < i10;
                    if (Math.abs(i11) <= 1) {
                        objArr = false;
                        if (objArr != false && sl3Var.c2 && (z || sl3Var.g3)) {
                            sl3Var.B3(z);
                        }
                        sl3Var.a2 = i7;
                        sl3Var.b2 = top;
                        sl3Var.c2 = true;
                    }
                } else {
                    z = i7 > i9;
                }
                objArr = true;
                if (objArr != false) {
                    sl3Var.B3(z);
                }
                sl3Var.a2 = i7;
                sl3Var.b2 = top;
                sl3Var.c2 = true;
            }
        }
        if (!sl3Var.L && recyclerView == sl3Var.f0[0].a && !sl3Var.l2) {
            aVar = ((e) sl3Var).actionBar;
            if (aVar != null) {
                aVar2 = ((e) sl3Var).actionBar;
                if (!aVar2.B() && !sl3Var.g2 && !sl3Var.H3.c()) {
                    if (i2 > 0 && sl3Var.y3() && sl3Var.f0[0].s == 0 && (childAt = recyclerView.getChildAt(0)) != null && recyclerView.U(childAt).b() == 0) {
                        int top2 = (childAt.getTop() - recyclerView.getPaddingTop()) + childAt.getMeasuredHeight();
                        if (top2 + i2 > 0) {
                            if (top2 >= 0) {
                                return;
                            } else {
                                i2 = -top2;
                            }
                        }
                    }
                    sl3Var.R = true;
                    View view4 = sl3Var.fragmentView;
                    if (view4 != null) {
                        view4.invalidate();
                    }
                }
            }
        }
        kk3 kk3Var = sl3Var.H3;
        if (kk3Var != null && kk3Var.c() && (ol3Var = rl3Var.a) != null) {
            ol3Var.invalidate();
        }
        hk3 hk3Var = sl3Var.F0;
        if (hk3Var != null && hk3Var.getPremiumHint() != null && sl3Var.F0.getPremiumHint().W) {
            sl3Var.F0.getPremiumHint().f(true);
        }
        ?? y3 = sl3Var.y3();
        View childAt2 = rl3Var.a.getChildAt(y3 == true ? 1 : 0);
        sl3Var.e.a(i7 > y3 || (((float) (childAt2 != null ? childAt2.getTop() : 0)) - sl3Var.O) + ((float) pl.M(5.0f)) < ((float) rl3Var.a.getPaddingTop()), true);
        if (i2 == 0 || (vs3Var = sl3Var.r4) == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        vs3Var.f(i, i2);
    }
}
