// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vjb extends c67 implements SubMenu {
    public final g67 A;
    public final c67 z;

    public vjb(Context context, c67 c67Var, g67 g67Var) {
        super(context);
        this.z = c67Var;
        this.A = g67Var;
    }

    @Override // c67
    public final boolean d(g67 g67Var) {
        return this.z.d(g67Var);
    }

    @Override // c67
    public final boolean e(c67 c67Var, MenuItem menuItem) {
        return super.e(c67Var, menuItem) || this.z.e(c67Var, menuItem);
    }

    @Override // c67
    public final boolean f(g67 g67Var) {
        return this.z.f(g67Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // c67
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return cn9.k(i, "android:menu:actionviewstates:");
    }

    @Override // c67
    public final c67 k() {
        return this.z.k();
    }

    @Override // c67
    public final boolean m() {
        return this.z.m();
    }

    @Override // c67
    public final boolean n() {
        return this.z.n();
    }

    @Override // c67
    public final boolean o() {
        return this.z.o();
    }

    @Override // c67, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // c67, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
