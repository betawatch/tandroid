// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yfc implements xe7 {
    public de7 a;
    public he7 b;
    public final /* synthetic */ Toolbar c;

    public yfc(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // xe7
    public final boolean b(gwb gwbVar) {
        return false;
    }

    @Override // xe7
    public final boolean c() {
        return false;
    }

    @Override // xe7
    public final boolean e(he7 he7Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof bp2) {
            ((bp2) callback).onActionViewCollapsed();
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
        he7Var.C = false;
        he7Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // xe7
    public final boolean i(he7 he7Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = he7Var.getActionView();
        toolbar.r = actionView;
        this.b = he7Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            zfc h = Toolbar.h();
            h.a = (toolbar.H & v18.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((zfc) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.b0.add(childAt);
            }
        }
        toolbar.requestLayout();
        he7Var.C = true;
        he7Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof bp2) {
            ((bp2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // xe7
    public final void j() {
        if (this.b != null) {
            de7 de7Var = this.a;
            if (de7Var != null) {
                int size = de7Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            e(this.b);
        }
    }

    @Override // xe7
    public final void k(Context context, de7 de7Var) {
        he7 he7Var;
        de7 de7Var2 = this.a;
        if (de7Var2 != null && (he7Var = this.b) != null) {
            de7Var2.d(he7Var);
        }
        this.a = de7Var;
    }

    @Override // xe7
    public final void f(de7 de7Var, boolean z) {
    }
}
