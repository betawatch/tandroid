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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wa9 {
    public final rb9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public wa9(rb9 rb9Var, boolean z) {
        this.a = rb9Var;
        this.e = z;
        rb9Var.setItemsEnterAnimator(this);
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
            rb9 rb9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                rb9Var.invalidate();
                this.d = true;
                return;
            }
            rb9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        rb9 rb9Var = this.a;
        int childCount = rb9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = rb9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof zm4)) {
                view = childAt;
            }
        }
        cc9 layoutManager = rb9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            rb9Var.removeView(view);
            this.c.add(view);
            rb9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new j68(this, (zm4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        v32 v32Var = new v32(this, (zm4) view, i, (byte) 3);
        this.h.add(v32Var);
        rb9Var.getViewTreeObserver().addOnPreDrawListener(v32Var);
    }
}
