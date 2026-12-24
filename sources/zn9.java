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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zn9 {
    public final uo9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public zn9(uo9 uo9Var, boolean z) {
        this.a = uo9Var;
        this.e = z;
        uo9Var.setItemsEnterAnimator(this);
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
            uo9 uo9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                uo9Var.invalidate();
                this.d = true;
                return;
            }
            uo9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        uo9 uo9Var = this.a;
        int childCount = uo9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = uo9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof pt4)) {
                view = childAt;
            }
        }
        gp9 layoutManager = uo9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            uo9Var.removeView(view);
            this.c.add(view);
            uo9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new fh8(this, (pt4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        d72 d72Var = new d72(this, (pt4) view, i, (byte) 3);
        this.h.add(d72Var);
        uo9Var.getViewTreeObserver().addOnPreDrawListener(d72Var);
    }
}
