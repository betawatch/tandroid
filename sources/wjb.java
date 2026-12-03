// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wjb extends d67 implements SubMenu {
    public final h67 A;
    public final d67 z;

    public wjb(Context context, d67 d67Var, h67 h67Var) {
        super(context);
        this.z = d67Var;
        this.A = h67Var;
    }

    @Override // d67
    public final boolean d(h67 h67Var) {
        return this.z.d(h67Var);
    }

    @Override // d67
    public final boolean e(d67 d67Var, MenuItem menuItem) {
        return super.e(d67Var, menuItem) || this.z.e(d67Var, menuItem);
    }

    @Override // d67
    public final boolean f(h67 h67Var) {
        return this.z.f(h67Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // d67
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return dn9.k(i, "android:menu:actionviewstates:");
    }

    @Override // d67
    public final d67 k() {
        return this.z.k();
    }

    @Override // d67
    public final boolean m() {
        return this.z.m();
    }

    @Override // d67
    public final boolean n() {
        return this.z.n();
    }

    @Override // d67
    public final boolean o() {
        return this.z.o();
    }

    @Override // d67, android.view.Menu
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

    @Override // d67, android.view.Menu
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
