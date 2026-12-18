// default package

import android.content.ComponentName;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import j$.util.Objects;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ye7 implements Menu {
    public final y56 a;
    public final ax0 b;
    public final Runnable c;
    public final rh0 d;

    public ye7(y56 y56Var, lz3 lz3Var) {
        Objects.requireNonNull(lz3Var);
        ax0 ax0Var = new ax0(lz3Var, (byte) 1);
        Runnable onPremiumMenuLockClickListener = lz3Var.getOnPremiumMenuLockClickListener();
        rh0 rh0Var = new rh0(lz3Var, (byte) 4);
        this.a = y56Var;
        this.b = ax0Var;
        this.c = onPremiumMenuLockClickListener;
        this.d = rh0Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        if (i2 != R.id.menu_quote || ((Boolean) this.d.run()).booleanValue()) {
            Runnable runnable = this.c;
            if ((i2 != R.id.menu_regular || runnable == null) && (runnable == null || !cu4.r.contains(Integer.valueOf(i2)) || !ep7.s1(ztc.w0).N3())) {
                k43 k43Var = new k43(this, i2, (byte) 26);
                y56 y56Var = this.a;
                y56Var.b(0, charSequence, k43Var, false);
                if (runnable != null && cu4.r.contains(Integer.valueOf(i2))) {
                    y56Var.P(runnable);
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
        add(i, i2, i3, on6.M0(i4, null));
        return null;
    }
}
