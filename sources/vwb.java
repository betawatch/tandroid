// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vwb extends te7 implements SubMenu {
    public final xe7 A;
    public final te7 z;

    public vwb(Context context, te7 te7Var, xe7 xe7Var) {
        super(context);
        this.z = te7Var;
        this.A = xe7Var;
    }

    @Override // te7
    public final boolean d(xe7 xe7Var) {
        return this.z.d(xe7Var);
    }

    @Override // te7
    public final boolean e(te7 te7Var, MenuItem menuItem) {
        return super.e(te7Var, menuItem) || this.z.e(te7Var, menuItem);
    }

    @Override // te7
    public final boolean f(xe7 xe7Var) {
        return this.z.f(xe7Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // te7
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return uwb.i(i, "android:menu:actionviewstates:");
    }

    @Override // te7
    public final te7 k() {
        return this.z.k();
    }

    @Override // te7
    public final boolean m() {
        return this.z.m();
    }

    @Override // te7
    public final boolean n() {
        return this.z.n();
    }

    @Override // te7
    public final boolean o() {
        return this.z.o();
    }

    @Override // te7, android.view.Menu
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

    @Override // te7, android.view.Menu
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
