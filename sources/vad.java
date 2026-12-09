// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vad extends h9 implements w77 {
    public final Context c;
    public final y77 d;
    public jj2 e;
    public WeakReference f;
    public final /* synthetic */ wad h;

    public vad(wad wadVar, Context context, jj2 jj2Var) {
        this.h = wadVar;
        this.c = context;
        this.e = jj2Var;
        y77 y77Var = new y77(context);
        y77Var.l = true;
        this.d = y77Var;
        y77Var.e = this;
    }

    @Override // w77
    public final boolean A(y77 y77Var, MenuItem menuItem) {
        jj2 jj2Var = this.e;
        if (jj2Var != null) {
            return ((t7d) jj2Var.b).n(this, menuItem);
        }
        return false;
    }

    @Override // w77
    public final void R1(y77 y77Var) {
        if (this.e != null) {
            h();
            d9 d9Var = this.h.f.d;
            if (d9Var != null) {
                d9Var.l();
            }
        }
    }

    @Override // h9
    public final void b() {
        wad wadVar = this.h;
        if (wadVar.i != this) {
            return;
        }
        if (wadVar.p) {
            wadVar.j = this;
            wadVar.k = this.e;
        } else {
            this.e.w(this);
        }
        this.e = null;
        wadVar.a(false);
        ActionBarContextView actionBarContextView = wadVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        wadVar.c.setHideOnContentScrollEnabled(wadVar.t);
        wadVar.i = null;
    }

    @Override // h9
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // h9
    public final y77 d() {
        return this.d;
    }

    @Override // h9
    public final gob e() {
        return new gob(this.c);
    }

    @Override // h9
    public final CharSequence f() {
        return this.h.f.getSubtitle();
    }

    @Override // h9
    public final CharSequence g() {
        return this.h.f.getTitle();
    }

    @Override // h9
    public final void h() {
        if (this.h.i != this) {
            return;
        }
        y77 y77Var = this.d;
        y77Var.w();
        try {
            this.e.A(this, y77Var);
        } finally {
            y77Var.v();
        }
    }

    @Override // h9
    public final boolean i() {
        return this.h.f.J;
    }

    @Override // h9
    public final void l(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // h9
    public final void m(int i) {
        n(this.h.a.getResources().getString(i));
    }

    @Override // h9
    public final void n(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override // h9
    public final void o(int i) {
        p(this.h.a.getResources().getString(i));
    }

    @Override // h9
    public final void p(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override // h9
    public final void q(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
