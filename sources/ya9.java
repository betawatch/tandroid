// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ya9 {
    public final ub9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public ya9(ub9 ub9Var, boolean z) {
        this.a = ub9Var;
        this.e = z;
        ub9Var.setItemsEnterAnimator(this);
    }

    public final void a() {
        ArrayList arrayList = this.g;
        int i = 0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                ((AnimatorSet) arrayList2.get(i2)).end();
                ((AnimatorSet) arrayList2.get(i2)).cancel();
            }
        }
        arrayList.clear();
        while (true) {
            ArrayList arrayList3 = this.h;
            int size = arrayList3.size();
            ub9 ub9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                ub9Var.invalidate();
                this.d = true;
                return;
            }
            ub9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        ub9 ub9Var = this.a;
        int childCount = ub9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ub9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof rm4)) {
                view = childAt;
            }
        }
        kc9 layoutManager = ub9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            ub9Var.removeView(view);
            this.c.add(view);
            ub9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new ki8(this, (rm4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        m42 m42Var = new m42(this, (rm4) view, i, (byte) 3);
        this.h.add(m42Var);
        ub9Var.getViewTreeObserver().addOnPreDrawListener(m42Var);
    }
}
