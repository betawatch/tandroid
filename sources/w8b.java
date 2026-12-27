// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class w8b extends i9 implements re7 {
    public Context c;
    public ActionBarContextView d;
    public ea7 e;
    public WeakReference f;
    public boolean h;
    public te7 n;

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
    public final te7 d() {
        return this.n;
    }

    @Override // i9
    public final oyb e() {
        return new oyb(this.d.getContext());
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

    @Override // re7
    public final boolean s(te7 te7Var, MenuItem menuItem) {
        return ((e4f) this.e.b).D(this, menuItem);
    }

    @Override // re7
    public final void u0(te7 te7Var) {
        h();
        e9 e9Var = this.d.d;
        if (e9Var != null) {
            e9Var.l();
        }
    }
}
