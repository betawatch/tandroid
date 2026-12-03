// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class wjb extends e67 implements SubMenu {
    public final i67 A;
    public final e67 z;

    public wjb(Context context, e67 e67Var, i67 i67Var) {
        super(context);
        this.z = e67Var;
        this.A = i67Var;
    }

    @Override // e67
    public final boolean d(i67 i67Var) {
        return this.z.d(i67Var);
    }

    @Override // e67
    public final boolean e(e67 e67Var, MenuItem menuItem) {
        return super.e(e67Var, menuItem) || this.z.e(e67Var, menuItem);
    }

    @Override // e67
    public final boolean f(i67 i67Var) {
        return this.z.f(i67Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // e67
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return ep9.j(i, "android:menu:actionviewstates:");
    }

    @Override // e67
    public final e67 k() {
        return this.z.k();
    }

    @Override // e67
    public final boolean m() {
        return this.z.m();
    }

    @Override // e67
    public final boolean n() {
        return this.z.n();
    }

    @Override // e67
    public final boolean o() {
        return this.z.o();
    }

    @Override // e67, android.view.Menu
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

    @Override // e67, android.view.Menu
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
