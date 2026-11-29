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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x89 {
    public final u99 a;
    public boolean d;
    public final boolean e;
    public final SparseArray b = new SparseArray();
    public final HashSet c = new HashSet();
    public final boolean f = true;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public x89(u99 u99Var, boolean z) {
        this.a = u99Var;
        this.e = z;
        u99Var.setItemsEnterAnimator(this);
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
            u99 u99Var = this.a;
            if (i >= size) {
                arrayList3.clear();
                this.b.clear();
                u99Var.invalidate();
                this.d = true;
                return;
            }
            u99Var.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) arrayList3.get(i));
            i++;
        }
    }

    public final void b(int i) {
        u99 u99Var = this.a;
        int childCount = u99Var.getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = u99Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && (childAt instanceof xl4)) {
                view = childAt;
            }
        }
        ia9 layoutManager = u99Var.getLayoutManager();
        if (view != null && layoutManager != null) {
            u99Var.removeView(view);
            this.c.add(view);
            u99Var.addView(view);
            layoutManager.L(view);
            Animator ofFloat = this.f ? ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), 0.0f) : ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addListener(new gg8(this, (xl4) view, layoutManager));
            ofFloat.start();
            i--;
        }
        s42 s42Var = new s42(this, (xl4) view, i, (byte) 3);
        this.h.add(s42Var);
        u99Var.getViewTreeObserver().addOnPreDrawListener(s42Var);
    }
}
