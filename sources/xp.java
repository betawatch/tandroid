// default package

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xp implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ cq e;

    public xp(cq cqVar, Window.Callback callback) {
        this.e = cqVar;
        if (callback != null) {
            this.a = callback;
        } else {
            nn6.k("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.b = true;
            callback.onContentChanged();
        } finally {
            this.b = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.a.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.a.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        cnd.a(this.a, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.c;
        Window.Callback callback = this.a;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.e.i(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (r0 == false) goto L17;
     */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        boolean z;
        de7 de7Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            cq cqVar = this.e;
            gnd p = cqVar.p();
            if (p != null) {
                fnd fndVar = p.i;
                if (fndVar == null || (de7Var = fndVar.d) == null) {
                    z = false;
                } else {
                    de7Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = de7Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            bq bqVar = cqVar.Z;
            if (bqVar == null || !cqVar.t(bqVar, keyEvent.getKeyCode(), keyEvent)) {
                if (cqVar.Z == null) {
                    bq o = cqVar.o(0);
                    cqVar.u(o, keyEvent);
                    boolean t = cqVar.t(o, keyEvent.getKeyCode(), keyEvent);
                    o.k = false;
                    if (!t) {
                    }
                }
                return false;
            }
            bq bqVar2 = cqVar.Z;
            if (bqVar2 != null) {
                bqVar2.l = true;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.b) {
            this.a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof de7)) {
            return this.a.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        gnd p;
        b(i, menu);
        if (i == 108 && (p = this.e.p()) != null) {
            ArrayList arrayList = p.m;
            if (true != p.l) {
                p.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    nhc.g();
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.d) {
            this.a.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        cq cqVar = this.e;
        if (i != 108) {
            if (i == 0) {
                bq o = cqVar.o(i);
                if (o.m) {
                    cqVar.h(o, false);
                    return;
                }
                return;
            }
            return;
        }
        gnd p = cqVar.p();
        if (p != null) {
            ArrayList arrayList = p.m;
            if (p.l) {
                p.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    nhc.g();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        dnd.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        de7 de7Var = menu instanceof de7 ? (de7) menu : null;
        if (i == 0 && de7Var == null) {
            return false;
        }
        if (de7Var != null) {
            de7Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (de7Var != null) {
            de7Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        de7 de7Var = this.e.o(0).h;
        if (de7Var != null) {
            d(list, de7Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return bnd.a(this.a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0196  */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        boolean z;
        ViewGroup viewGroup;
        cq cqVar = this.e;
        Context context = cqVar.e;
        if (!cqVar.L || i != 0) {
            return bnd.b(this.a, callback, i);
        }
        zpa zpaVar = new zpa(context, callback);
        i9 i9Var = cqVar.y;
        if (i9Var != null) {
            i9Var.b();
        }
        yk2 yk2Var = new yk2(cqVar, zpaVar, false, (byte) 5);
        gnd p = cqVar.p();
        byte b = 1;
        if (p != null) {
            fnd fndVar = p.i;
            if (fndVar != null) {
                fndVar.b();
            }
            p.c.setHideOnContentScrollEnabled(false);
            p.f.e();
            fnd fndVar2 = new fnd(p, p.f.getContext(), yk2Var);
            de7 de7Var = fndVar2.d;
            de7Var.w();
            try {
                if (((zpa) fndVar2.e.b).R(fndVar2, de7Var)) {
                    p.i = fndVar2;
                    fndVar2.h();
                    p.f.c(fndVar2);
                    p.a(true);
                } else {
                    fndVar2 = null;
                }
                cqVar.y = fndVar2;
            } finally {
                de7Var.v();
            }
        }
        if (cqVar.y == null) {
            t3d t3dVar = cqVar.K;
            if (t3dVar != null) {
                t3dVar.b();
            }
            i9 i9Var2 = cqVar.y;
            if (i9Var2 != null) {
                i9Var2.b();
            }
            if (cqVar.H == null) {
                if (cqVar.V) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        u03 u03Var = new u03(context, 0);
                        u03Var.getTheme().setTo(newTheme);
                        context = u03Var;
                    }
                    cqVar.H = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    cqVar.I = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    cqVar.I.setContentView(cqVar.H);
                    cqVar.I.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    cqVar.H.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    cqVar.I.setHeight(-2);
                    cqVar.J = new rp(cqVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) cqVar.N.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(cqVar.m()));
                        cqVar.H = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (cqVar.H != null) {
                t3d t3dVar2 = cqVar.K;
                if (t3dVar2 != null) {
                    t3dVar2.b();
                }
                cqVar.H.e();
                Context context2 = cqVar.H.getContext();
                ActionBarContextView actionBarContextView = cqVar.H;
                g8b g8bVar = new g8b();
                g8bVar.c = context2;
                g8bVar.d = actionBarContextView;
                g8bVar.e = yk2Var;
                de7 de7Var2 = new de7(actionBarContextView.getContext());
                de7Var2.l = true;
                g8bVar.n = de7Var2;
                de7Var2.e = g8bVar;
                if (zpaVar.R(g8bVar, de7Var2)) {
                    g8bVar.h();
                    cqVar.H.c(g8bVar);
                    cqVar.y = g8bVar;
                    if (cqVar.M && (viewGroup = cqVar.N) != null) {
                        WeakHashMap weakHashMap = c2d.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = cqVar.H;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                cqVar.H.setVisibility(0);
                                if (cqVar.H.getParent() instanceof View) {
                                    View view = (View) cqVar.H.getParent();
                                    WeakHashMap weakHashMap2 = c2d.a;
                                    s1d.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                t3d a = c2d.a(cqVar.H);
                                a.a(1.0f);
                                cqVar.K = a;
                                a.d(new sp(cqVar, b));
                            }
                            if (cqVar.I != null) {
                                cqVar.f.getDecorView().post(cqVar.J);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = cqVar.H;
                    if (z) {
                    }
                    if (cqVar.I != null) {
                    }
                } else {
                    cqVar.y = null;
                }
            }
            cqVar.w();
            cqVar.y = cqVar.y;
        }
        cqVar.w();
        i9 i9Var3 = cqVar.y;
        if (i9Var3 != null) {
            return zpaVar.v(i9Var3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
