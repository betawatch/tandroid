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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zya extends w77 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public f87 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final m77 c;
    public final j77 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final e87 n;
    public x77 w;
    public View x;
    public View y;
    public final tq r = new tq(this, 6);
    public final hd s = new hd(this, 19);
    public int J = 0;

    public zya(Context context, m77 m77Var, View view, int i, boolean z) {
        this.b = context;
        this.c = m77Var;
        this.e = z;
        this.d = new j77(m77Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new e87(context, null, i);
        m77Var.b(this, context);
    }

    @Override // msa
    public final boolean a() {
        return !this.G && this.n.P.isShowing();
    }

    @Override // g87
    public final boolean b(imb imbVar) {
        boolean z;
        if (imbVar.hasVisibleItems()) {
            z77 z77Var = new z77(this.b, imbVar, this.y, this.e, this.h, 0);
            f87 f87Var = this.E;
            z77Var.h = f87Var;
            w77 w77Var = z77Var.i;
            if (w77Var != null) {
                w77Var.h(f87Var);
            }
            int size = imbVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = imbVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            z77Var.g = z;
            w77 w77Var2 = z77Var.i;
            if (w77Var2 != null) {
                w77Var2.o(z);
            }
            z77Var.j = this.w;
            this.w = null;
            this.c.c(false);
            e87 e87Var = this.n;
            int i2 = e87Var.f;
            int n = e87Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = qpc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!z77Var.b()) {
                if (z77Var.e != null) {
                    z77Var.d(i2, n, true, true);
                }
            }
            f87 f87Var2 = this.E;
            if (f87Var2 != null) {
                f87Var2.K(imbVar);
            }
            return true;
        }
        return false;
    }

    @Override // g87
    public final boolean c() {
        return false;
    }

    @Override // msa
    public final eu3 d() {
        return this.n.c;
    }

    @Override // msa
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // g87
    public final void e(m77 m77Var, boolean z) {
        if (m77Var == this.c) {
            dismiss();
            f87 f87Var = this.E;
            if (f87Var != null) {
                f87Var.e(m77Var, z);
            }
        }
    }

    @Override // msa
    public final void f() {
        View view;
        if (a()) {
            return;
        }
        if (this.G || (view = this.x) == null) {
            xpb.d("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        e87 e87Var = this.n;
        mq mqVar = e87Var.P;
        mq mqVar2 = e87Var.P;
        mqVar.setOnDismissListener(this);
        e87Var.G = this;
        e87Var.O = true;
        mqVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.F == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.F = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        e87Var.F = view2;
        e87Var.x = this.J;
        boolean z2 = this.H;
        Context context = this.b;
        j77 j77Var = this.d;
        if (!z2) {
            this.I = w77.m(j77Var, context, this.f);
            this.H = true;
        }
        e87Var.r(this.I);
        mqVar2.setInputMethodMode(2);
        Rect rect = this.a;
        e87Var.N = rect != null ? new Rect(rect) : null;
        e87Var.f();
        eu3 eu3Var = e87Var.c;
        eu3Var.setOnKeyListener(this);
        if (this.K) {
            m77 m77Var = this.c;
            if (m77Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) eu3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(m77Var.m);
                }
                frameLayout.setEnabled(false);
                eu3Var.addHeaderView(frameLayout, null, false);
            }
        }
        e87Var.o(j77Var);
        e87Var.f();
    }

    @Override // g87
    public final void h(f87 f87Var) {
        this.E = f87Var;
    }

    @Override // g87
    public final void j() {
        this.H = false;
        j77 j77Var = this.d;
        if (j77Var != null) {
            j77Var.notifyDataSetChanged();
        }
    }

    @Override // w77
    public final void n(View view) {
        this.x = view;
    }

    @Override // w77
    public final void o(boolean z) {
        this.d.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.G = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.F;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.F = this.y.getViewTreeObserver();
            }
            this.F.removeGlobalOnLayoutListener(this.r);
            this.F = null;
        }
        this.y.removeOnAttachStateChangeListener(this.s);
        x77 x77Var = this.w;
        if (x77Var != null) {
            x77Var.onDismiss();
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

    @Override // w77
    public final void p(int i) {
        this.J = i;
    }

    @Override // w77
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // w77
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (x77) onDismissListener;
    }

    @Override // w77
    public final void s(boolean z) {
        this.K = z;
    }

    @Override // w77
    public final void t(int i) {
        this.n.k(i);
    }
}
