// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vzd implements nf7 {
    public te7 a;
    public xe7 b;
    public final /* synthetic */ Toolbar c;

    public vzd(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // nf7
    public final boolean b(vwb vwbVar) {
        return false;
    }

    @Override // nf7
    public final boolean c() {
        return false;
    }

    @Override // nf7
    public final boolean g(xe7 xe7Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof up2) {
            ((up2) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.r);
        toolbar.removeView(toolbar.n);
        toolbar.r = null;
        ArrayList arrayList = toolbar.b0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        xe7Var.C = false;
        xe7Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // nf7
    public final boolean i(xe7 xe7Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = xe7Var.getActionView();
        toolbar.r = actionView;
        this.b = xe7Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            wzd h = Toolbar.h();
            h.a = (toolbar.H & q28.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((wzd) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.b0.add(childAt);
            }
        }
        toolbar.requestLayout();
        xe7Var.C = true;
        xe7Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof up2) {
            ((up2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // nf7
    public final void j() {
        if (this.b != null) {
            te7 te7Var = this.a;
            if (te7Var != null) {
                int size = te7Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            g(this.b);
        }
    }

    @Override // nf7
    public final void k(Context context, te7 te7Var) {
        xe7 xe7Var;
        te7 te7Var2 = this.a;
        if (te7Var2 != null && (xe7Var = this.b) != null) {
            te7Var2.d(xe7Var);
        }
        this.a = te7Var;
    }

    @Override // nf7
    public final void e(te7 te7Var, boolean z) {
    }
}
