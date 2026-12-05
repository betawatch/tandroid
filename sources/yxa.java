// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yxa extends g9 implements m67 {
    public Context c;
    public ActionBarContextView d;
    public aj2 e;
    public WeakReference f;
    public boolean h;
    public o67 n;

    @Override // m67
    public final boolean B(o67 o67Var, MenuItem menuItem) {
        return ((ofa) this.e.b).B(this, menuItem);
    }

    @Override // m67
    public final void R1(o67 o67Var) {
        h();
        c9 c9Var = this.d.d;
        if (c9Var != null) {
            c9Var.l();
        }
    }

    @Override // g9
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.F(this);
    }

    @Override // g9
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // g9
    public final o67 d() {
        return this.n;
    }

    @Override // g9
    public final cnb e() {
        return new cnb(this.d.getContext());
    }

    @Override // g9
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override // g9
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override // g9
    public final void h() {
        this.e.K(this, this.n);
    }

    @Override // g9
    public final boolean i() {
        return this.d.J;
    }

    @Override // g9
    public final void l(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // g9
    public final void m(int i) {
        n(this.c.getString(i));
    }

    @Override // g9
    public final void n(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // g9
    public final void o(int i) {
        p(this.c.getString(i));
    }

    @Override // g9
    public final void p(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // g9
    public final void q(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
