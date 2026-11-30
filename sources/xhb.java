// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xhb extends l47 implements SubMenu {
    public final p47 A;
    public final l47 z;

    public xhb(Context context, l47 l47Var, p47 p47Var) {
        super(context);
        this.z = l47Var;
        this.A = p47Var;
    }

    @Override // l47
    public final boolean d(p47 p47Var) {
        return this.z.d(p47Var);
    }

    @Override // l47
    public final boolean e(l47 l47Var, MenuItem menuItem) {
        return super.e(l47Var, menuItem) || this.z.e(l47Var, menuItem);
    }

    @Override // l47
    public final boolean f(p47 p47Var) {
        return this.z.f(p47Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // l47
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return jl9.j(i, "android:menu:actionviewstates:");
    }

    @Override // l47
    public final l47 k() {
        return this.z.k();
    }

    @Override // l47
    public final boolean m() {
        return this.z.m();
    }

    @Override // l47
    public final boolean n() {
        return this.z.n();
    }

    @Override // l47
    public final boolean o() {
        return this.z.o();
    }

    @Override // l47, android.view.Menu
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

    @Override // l47, android.view.Menu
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
