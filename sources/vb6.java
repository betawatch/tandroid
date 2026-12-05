// default package

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vb6 implements i77, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public o67 c;
    public ExpandedMenuView d;
    public h77 e;
    public ub6 f;

    public vb6(ContextWrapper contextWrapper) {
        this.a = contextWrapper;
        this.b = LayoutInflater.from(contextWrapper);
    }

    @Override // i77
    public final boolean b(jlb jlbVar) {
        boolean hasVisibleItems = jlbVar.hasVisibleItems();
        Context context = jlbVar.a;
        if (!hasVisibleItems) {
            return false;
        }
        p67 p67Var = new p67();
        p67Var.a = jlbVar;
        md mdVar = new md(context, (byte) 0);
        yc ycVar = (yc) mdVar.c;
        vb6 vb6Var = new vb6(ycVar.a);
        p67Var.c = vb6Var;
        vb6Var.e = p67Var;
        jlbVar.b(vb6Var, context);
        vb6 vb6Var2 = p67Var.c;
        ub6 ub6Var = vb6Var2.f;
        if (ub6Var == null) {
            ub6Var = new ub6(vb6Var2);
            vb6Var2.f = ub6Var;
        }
        ycVar.i = ub6Var;
        ycVar.j = p67Var;
        View view = jlbVar.o;
        if (view != null) {
            ycVar.e = view;
        } else {
            ycVar.c = jlbVar.n;
            ycVar.d = jlbVar.m;
        }
        ycVar.h = p67Var;
        rd b0 = mdVar.b0();
        p67Var.b = b0;
        b0.setOnDismissListener(p67Var);
        WindowManager.LayoutParams attributes = p67Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        p67Var.b.show();
        h77 h77Var = this.e;
        if (h77Var == null) {
            return true;
        }
        h77Var.L(jlbVar);
        return true;
    }

    @Override // i77
    public final boolean c() {
        return false;
    }

    @Override // i77
    public final boolean d(s67 s67Var) {
        return false;
    }

    @Override // i77
    public final void f(o67 o67Var, boolean z) {
        h77 h77Var = this.e;
        if (h77Var != null) {
            h77Var.f(o67Var, z);
        }
    }

    @Override // i77
    public final void h(h77 h77Var) {
        throw null;
    }

    @Override // i77
    public final boolean i(s67 s67Var) {
        return false;
    }

    @Override // i77
    public final void j() {
        ub6 ub6Var = this.f;
        if (ub6Var != null) {
            ub6Var.notifyDataSetChanged();
        }
    }

    @Override // i77
    public final void k(Context context, o67 o67Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = o67Var;
        ub6 ub6Var = this.f;
        if (ub6Var != null) {
            ub6Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.c.q(this.f.getItem(i), this, 0);
    }
}
