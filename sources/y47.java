// default package

import android.content.ComponentName;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import j$.util.Objects;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class y47 implements Menu {
    public final bw5 a;
    public final ew0 b;
    public final Runnable c;
    public final yg0 d;

    public y47(bw5 bw5Var, gv3 gv3Var) {
        Objects.requireNonNull(gv3Var);
        ew0 ew0Var = new ew0(gv3Var, (byte) 1);
        Runnable onPremiumMenuLockClickListener = gv3Var.getOnPremiumMenuLockClickListener();
        yg0 yg0Var = new yg0(gv3Var, (byte) 3);
        this.a = bw5Var;
        this.b = ew0Var;
        this.c = onPremiumMenuLockClickListener;
        this.d = yg0Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        if (i2 != R.id.menu_quote || ((Boolean) this.d.run()).booleanValue()) {
            Runnable runnable = this.c;
            if ((i2 != R.id.menu_regular || runnable == null) && (runnable == null || !on4.r.contains(Integer.valueOf(i2)) || !ye7.t1(aec.t0).N3())) {
                om3 om3Var = new om3(this, i2, (byte) 24);
                bw5 bw5Var = this.a;
                bw5Var.b(0, charSequence, om3Var, false);
                if (runnable != null && on4.r.contains(Integer.valueOf(i2))) {
                    bw5Var.N(runnable);
                }
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        return 0;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return null;
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return false;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return false;
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return false;
    }

    @Override // android.view.Menu
    public final int size() {
        return 0;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return null;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return null;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return null;
    }

    @Override // android.view.Menu
    public final void clear() {
    }

    @Override // android.view.Menu
    public final void close() {
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        add(i, i2, i3, nd6.M0(i4, null));
        return null;
    }
}
