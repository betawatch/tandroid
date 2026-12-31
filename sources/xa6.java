// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xa6 implements j67, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public p57 c;
    public ExpandedMenuView d;
    public i67 e;
    public wa6 f;

    public xa6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // j67
    public final boolean b(chb chbVar) {
        boolean hasVisibleItems = chbVar.hasVisibleItems();
        Context context = chbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        q57 q57Var = new q57();
        q57Var.a = chbVar;
        pe peVar = new pe(context);
        ae aeVar = (ae) peVar.c;
        xa6 xa6Var = new xa6((ContextThemeWrapper) aeVar.c);
        q57Var.c = xa6Var;
        xa6Var.e = q57Var;
        chbVar.b(xa6Var, context);
        xa6 xa6Var2 = q57Var.c;
        wa6 wa6Var = xa6Var2.f;
        if (wa6Var == null) {
            wa6Var = new wa6(xa6Var2);
            xa6Var2.f = wa6Var;
        }
        aeVar.l = wa6Var;
        aeVar.m = q57Var;
        View view = chbVar.o;
        if (view != null) {
            aeVar.h = view;
        } else {
            aeVar.e = chbVar.n;
            aeVar.f = chbVar.m;
        }
        aeVar.k = q57Var;
        cf s = peVar.s();
        q57Var.b = s;
        s.setOnDismissListener(q57Var);
        WindowManager.LayoutParams attributes = q57Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        q57Var.b.show();
        i67 i67Var = this.e;
        if (i67Var == null) {
            return true;
        }
        i67Var.l0(chbVar);
        return true;
    }

    @Override // j67
    public final boolean c() {
        return false;
    }

    @Override // j67
    public final void d(p57 p57Var, boolean z) {
        i67 i67Var = this.e;
        if (i67Var != null) {
            i67Var.d(p57Var, z);
        }
    }

    @Override // j67
    public final boolean g(t57 t57Var) {
        return false;
    }

    @Override // j67
    public final void h(i67 i67Var) {
        throw null;
    }

    @Override // j67
    public final boolean i(t57 t57Var) {
        return false;
    }

    @Override // j67
    public final void j() {
        wa6 wa6Var = this.f;
        if (wa6Var != null) {
            wa6Var.notifyDataSetChanged();
        }
    }

    @Override // j67
    public final void k(Context context, p57 p57Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = p57Var;
        wa6 wa6Var = this.f;
        if (wa6Var != null) {
            wa6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
