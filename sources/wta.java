// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wta extends i9 implements n57 {
    public Context c;
    public ActionBarContextView d;
    public e17 e;
    public WeakReference f;
    public boolean h;
    public p57 n;

    @Override // i9
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.n(this);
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
    public final p57 d() {
        return this.n;
    }

    @Override // i9
    public final uib e() {
        return new uib(this.d.getContext());
    }

    @Override // n57
    public final boolean f(p57 p57Var, MenuItem menuItem) {
        return ((sca) this.e.b).x(this, menuItem);
    }

    @Override // i9
    public final CharSequence g() {
        return this.d.getSubtitle();
    }

    @Override // i9
    public final CharSequence h() {
        return this.d.getTitle();
    }

    @Override // i9
    public final void i() {
        this.e.r(this, this.n);
    }

    @Override // i9
    public final boolean j() {
        return this.d.M;
    }

    @Override // i9
    public final void m(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // i9
    public final void n(int i) {
        o(this.c.getString(i));
    }

    @Override // i9
    public final void o(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // n57
    public final void p(p57 p57Var) {
        i();
        e9 e9Var = this.d.d;
        if (e9Var != null) {
            e9Var.l();
        }
    }

    @Override // i9
    public final void q(int i) {
        r(this.c.getString(i));
    }

    @Override // i9
    public final void r(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // i9
    public final void s(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
