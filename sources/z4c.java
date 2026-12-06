// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class z4c implements o77 {
    public u67 a;
    public y67 b;
    public final /* synthetic */ Toolbar c;

    public z4c(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // o77
    public final boolean b(rlb rlbVar) {
        return false;
    }

    @Override // o77
    public final boolean c() {
        return false;
    }

    @Override // o77
    public final boolean f(y67 y67Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof hn2) {
            ((hn2) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.r);
        toolbar.removeView(toolbar.n);
        toolbar.r = null;
        ArrayList arrayList = toolbar.V;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        y67Var.C = false;
        y67Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // o77
    public final boolean i(y67 y67Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.n.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.n);
            }
            toolbar.addView(toolbar.n);
        }
        View actionView = y67Var.getActionView();
        toolbar.r = actionView;
        this.b = y67Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.r);
            }
            a5c h = Toolbar.h();
            h.a = (toolbar.E & yt7.w1) | 8388611;
            h.b = (byte) 2;
            toolbar.r.setLayoutParams(h);
            toolbar.addView(toolbar.r);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((a5c) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.V.add(childAt);
            }
        }
        toolbar.requestLayout();
        y67Var.C = true;
        y67Var.n.p(false);
        KeyEvent.Callback callback = toolbar.r;
        if (callback instanceof hn2) {
            ((hn2) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // o77
    public final void j() {
        if (this.b != null) {
            u67 u67Var = this.a;
            if (u67Var != null) {
                int size = u67Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            f(this.b);
        }
    }

    @Override // o77
    public final void k(Context context, u67 u67Var) {
        y67 y67Var;
        u67 u67Var2 = this.a;
        if (u67Var2 != null && (y67Var = this.b) != null) {
            u67Var2.d(y67Var);
        }
        this.a = u67Var;
    }

    @Override // o77
    public final void e(u67 u67Var, boolean z) {
    }
}
