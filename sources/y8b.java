// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y8b extends df7 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public mf7 H;
    public ViewTreeObserver I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean N;
    public final Context b;
    public final te7 c;
    public final qe7 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final lf7 n;
    public ef7 w;
    public View x;
    public View y;
    public final tr r = new tr(this, 6);
    public final ke s = new ke(this, 19);
    public int M = 0;

    public y8b(Context context, te7 te7Var, View view, int i, boolean z) {
        this.b = context;
        this.c = te7Var;
        this.e = z;
        this.d = new qe7(te7Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new lf7(context, null, i);
        te7Var.b(this, context);
    }

    @Override // b2b
    public final boolean a() {
        return !this.J && this.n.S.isShowing();
    }

    @Override // nf7
    public final boolean b(vwb vwbVar) {
        boolean z;
        if (vwbVar.hasVisibleItems()) {
            gf7 gf7Var = new gf7(this.b, vwbVar, this.y, this.e, this.h, 0);
            mf7 mf7Var = this.H;
            gf7Var.h = mf7Var;
            df7 df7Var = gf7Var.i;
            if (df7Var != null) {
                df7Var.h(mf7Var);
            }
            int size = vwbVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = vwbVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            gf7Var.g = z;
            df7 df7Var2 = gf7Var.i;
            if (df7Var2 != null) {
                df7Var2.o(z);
            }
            gf7Var.j = this.w;
            this.w = null;
            this.c.c(false);
            lf7 lf7Var = this.n;
            int i2 = lf7Var.f;
            int n = lf7Var.n();
            int i3 = this.M;
            View view = this.x;
            WeakHashMap weakHashMap = dme.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!gf7Var.b()) {
                if (gf7Var.e != null) {
                    gf7Var.d(i2, n, true, true);
                }
            }
            mf7 mf7Var2 = this.H;
            if (mf7Var2 != null) {
                mf7Var2.E0(vwbVar);
            }
            return true;
        }
        return false;
    }

    @Override // nf7
    public final boolean c() {
        return false;
    }

    @Override // b2b
    public final ky3 d() {
        return this.n.c;
    }

    @Override // b2b
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // nf7
    public final void e(te7 te7Var, boolean z) {
        if (te7Var == this.c) {
            dismiss();
            mf7 mf7Var = this.H;
            if (mf7Var != null) {
                mf7Var.e(te7Var, z);
            }
        }
    }

    @Override // b2b
    public final void f() {
        View view;
        if (a()) {
            return;
        }
        if (this.J || (view = this.x) == null) {
            ujd.b("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        lf7 lf7Var = this.n;
        mr mrVar = lf7Var.S;
        mr mrVar2 = lf7Var.S;
        mrVar.setOnDismissListener(this);
        lf7Var.J = this;
        lf7Var.R = true;
        mrVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.I == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.I = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        lf7Var.I = view2;
        lf7Var.x = this.M;
        boolean z2 = this.K;
        Context context = this.b;
        qe7 qe7Var = this.d;
        if (!z2) {
            this.L = df7.m(qe7Var, context, this.f);
            this.K = true;
        }
        lf7Var.q(this.L);
        mrVar2.setInputMethodMode(2);
        Rect rect = this.a;
        lf7Var.Q = rect != null ? new Rect(rect) : null;
        lf7Var.f();
        ky3 ky3Var = lf7Var.c;
        ky3Var.setOnKeyListener(this);
        if (this.N) {
            te7 te7Var = this.c;
            if (te7Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) ky3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(te7Var.m);
                }
                frameLayout.setEnabled(false);
                ky3Var.addHeaderView(frameLayout, null, false);
            }
        }
        lf7Var.o(qe7Var);
        lf7Var.f();
    }

    @Override // nf7
    public final void h(mf7 mf7Var) {
        this.H = mf7Var;
    }

    @Override // nf7
    public final void j() {
        this.K = false;
        qe7 qe7Var = this.d;
        if (qe7Var != null) {
            qe7Var.notifyDataSetChanged();
        }
    }

    @Override // df7
    public final void n(View view) {
        this.x = view;
    }

    @Override // df7
    public final void o(boolean z) {
        this.d.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.J = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.I;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.I = this.y.getViewTreeObserver();
            }
            this.I.removeGlobalOnLayoutListener(this.r);
            this.I = null;
        }
        this.y.removeOnAttachStateChangeListener(this.s);
        ef7 ef7Var = this.w;
        if (ef7Var != null) {
            ef7Var.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // df7
    public final void p(int i) {
        this.M = i;
    }

    @Override // df7
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // df7
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (ef7) onDismissListener;
    }

    @Override // df7
    public final void s(boolean z) {
        this.N = z;
    }

    @Override // df7
    public final void t(int i) {
        this.n.k(i);
    }
}
