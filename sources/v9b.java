// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class v9b extends i9 implements ff7 {
    public Context c;
    public ActionBarContextView d;
    public sa7 e;
    public WeakReference f;
    public boolean h;
    public hf7 n;

    @Override // i9
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.t(this);
    }

    @Override // i9
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // i9
    public final hf7 d() {
        return this.n;
    }

    @Override // i9
    public final vzb e() {
        return new vzb(this.d.getContext());
    }

    @Override // i9
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override // i9
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override // i9
    public final void h() {
        this.e.A(this, this.n);
    }

    @Override // i9
    public final boolean i() {
        return this.d.M;
    }

    @Override // i9
    public final void l(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // i9
    public final void m(int i) {
        n(this.c.getString(i));
    }

    @Override // i9
    public final void n(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // i9
    public final void o(int i) {
        p(this.c.getString(i));
    }

    @Override // i9
    public final void p(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // i9
    public final void q(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }

    @Override // ff7
    public final boolean s(hf7 hf7Var, MenuItem menuItem) {
        return ((t5f) this.e.b).D(this, menuItem);
    }

    @Override // ff7
    public final void u0(hf7 hf7Var) {
        h();
        e9 e9Var = this.d.d;
        if (e9Var != null) {
            e9Var.l();
        }
    }
}
