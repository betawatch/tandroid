// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xya extends h9 implements k77 {
    public Context c;
    public ActionBarContextView d;
    public jj2 e;
    public WeakReference f;
    public boolean h;
    public m77 n;

    @Override // k77
    public final boolean A(m77 m77Var, MenuItem menuItem) {
        return ((k7d) this.e.b).m(this, menuItem);
    }

    @Override // k77
    public final void Q1(m77 m77Var) {
        h();
        d9 d9Var = this.d.d;
        if (d9Var != null) {
            d9Var.l();
        }
    }

    @Override // h9
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.C(this);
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
    public final m77 d() {
        return this.n;
    }

    @Override // h9
    public final cob e() {
        return new cob(this.d.getContext());
    }

    @Override // h9
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override // h9
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override // h9
    public final void h() {
        this.e.I(this, this.n);
    }

    @Override // h9
    public final boolean i() {
        return this.d.J;
    }

    @Override // h9
    public final void l(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // h9
    public final void m(int i) {
        n(this.c.getString(i));
    }

    @Override // h9
    public final void n(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // h9
    public final void o(int i) {
        p(this.c.getString(i));
    }

    @Override // h9
    public final void p(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // h9
    public final void q(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
