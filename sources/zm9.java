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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zm9 {
    public final un9 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public zm9(un9 un9Var, boolean z) {
        this.a = un9Var;
        this.e = z;
        un9Var.setItemsEnterAnimator(this);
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
            un9 un9Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                un9Var.invalidate();
                this.d = true;
                return;
            }
            un9Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        un9 un9Var = this.a;
        int childCount = un9Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = un9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && (childAt instanceof nt4)) {
                view = childAt;
            }
        }
        go9 layoutManager = un9Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            un9Var.removeView(view);
            this.c.add(view);
            un9Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new fg8(this, (nt4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        b72 b72Var = new b72(this, (nt4) view, i, (byte) 3);
        this.h.add(b72Var);
        un9Var.getViewTreeObserver().addOnPreDrawListener(b72Var);
    }
}
