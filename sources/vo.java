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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vo implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ ap e;

    public vo(ap apVar, Window.Callback callback) {
        this.e = apVar;
        if (callback != null) {
            this.a = callback;
        } else {
            ue6.j("Window callback may not be null");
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
        e7d.a(this.a, list, menu, i);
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
        k57 k57Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            ap apVar = this.e;
            i7d p = apVar.p();
            if (p != null) {
                h7d h7dVar = p.i;
                if (h7dVar == null || (k57Var = h7dVar.d) == null) {
                    z = false;
                } else {
                    k57Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = k57Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            zo zoVar = apVar.W;
            if (zoVar == null || !apVar.t(zoVar, keyEvent.getKeyCode(), keyEvent)) {
                if (apVar.W == null) {
                    zo o = apVar.o(0);
                    apVar.u(o, keyEvent);
                    boolean t = apVar.t(o, keyEvent.getKeyCode(), keyEvent);
                    o.k = false;
                    if (!t) {
                    }
                }
                return false;
            }
            zo zoVar2 = apVar.W;
            if (zoVar2 != null) {
                zoVar2.l = true;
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
        if (i != 0 || (menu instanceof k57)) {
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
        i7d p;
        b(i, menu);
        if (i == 108 && (p = this.e.p()) != null) {
            ArrayList arrayList = p.m;
            if (true != p.l) {
                p.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    kic.d();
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
        ap apVar = this.e;
        if (i != 108) {
            if (i == 0) {
                zo o = apVar.o(i);
                if (o.m) {
                    apVar.h(o, false);
                    return;
                }
                return;
            }
            return;
        }
        i7d p = apVar.p();
        if (p != null) {
            ArrayList arrayList = p.m;
            if (p.l) {
                p.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    kic.d();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        f7d.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        k57 k57Var = menu instanceof k57 ? (k57) menu : null;
        if (i == 0 && k57Var == null) {
            return false;
        }
        if (k57Var != null) {
            k57Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (k57Var != null) {
            k57Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        k57 k57Var = this.e.o(0).h;
        if (k57Var != null) {
            d(list, k57Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return d7d.a(this.a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a8  */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        boolean z;
        ViewGroup viewGroup;
        ap apVar = this.e;
        Context context = apVar.e;
        if (!apVar.I || i != 0) {
            return d7d.b(this.a, callback, i);
        }
        rda rdaVar = new rda();
        rdaVar.b = context;
        rdaVar.a = callback;
        rdaVar.c = new ArrayList();
        boolean z2 = false;
        rdaVar.d = new uqa(0);
        f9 f9Var = apVar.y;
        if (f9Var != null) {
            f9Var.b();
        }
        ni2 ni2Var = new ni2(apVar, rdaVar, z2, (byte) 5);
        i7d p = apVar.p();
        byte b = 1;
        if (p != null) {
            h7d h7dVar = p.i;
            if (h7dVar != null) {
                h7dVar.b();
            }
            p.c.setHideOnContentScrollEnabled(false);
            p.f.e();
            h7d h7dVar2 = new h7d(p, p.f.getContext(), ni2Var);
            k57 k57Var = h7dVar2.d;
            k57Var.w();
            try {
                if (((rda) h7dVar2.e.b).A(h7dVar2, k57Var)) {
                    p.i = h7dVar2;
                    h7dVar2.h();
                    p.f.c(h7dVar2);
                    p.a(true);
                } else {
                    h7dVar2 = null;
                }
                apVar.y = h7dVar2;
            } finally {
                k57Var.v();
            }
        }
        if (apVar.y == null) {
            coc cocVar = apVar.H;
            if (cocVar != null) {
                cocVar.b();
            }
            f9 f9Var2 = apVar.y;
            if (f9Var2 != null) {
                f9Var2.b();
            }
            if (apVar.E == null) {
                if (apVar.S) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        cy2 cy2Var = new cy2(context, 0);
                        cy2Var.getTheme().setTo(newTheme);
                        context = cy2Var;
                    }
                    apVar.E = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    apVar.F = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    apVar.F.setContentView(apVar.E);
                    apVar.F.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    apVar.E.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    apVar.F.setHeight(-2);
                    apVar.G = new po(apVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) apVar.K.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(apVar.m()));
                        apVar.E = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (apVar.E != null) {
                coc cocVar2 = apVar.H;
                if (cocVar2 != null) {
                    cocVar2.b();
                }
                apVar.E.e();
                Context context2 = apVar.E.getContext();
                ActionBarContextView actionBarContextView = apVar.E;
                rva rvaVar = new rva();
                rvaVar.c = context2;
                rvaVar.d = actionBarContextView;
                rvaVar.e = ni2Var;
                k57 k57Var2 = new k57(actionBarContextView.getContext());
                k57Var2.l = true;
                rvaVar.n = k57Var2;
                k57Var2.e = rvaVar;
                if (rdaVar.A(rvaVar, k57Var2)) {
                    rvaVar.h();
                    apVar.E.c(rvaVar);
                    apVar.y = rvaVar;
                    if (apVar.J && (viewGroup = apVar.K) != null) {
                        WeakHashMap weakHashMap = lmc.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = apVar.E;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                apVar.E.setVisibility(0);
                                if (apVar.E.getParent() instanceof View) {
                                    View view = (View) apVar.E.getParent();
                                    WeakHashMap weakHashMap2 = lmc.a;
                                    bmc.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                coc a = lmc.a(apVar.E);
                                a.a(1.0f);
                                apVar.H = a;
                                a.d(new qo(apVar, b));
                            }
                            if (apVar.F != null) {
                                apVar.f.getDecorView().post(apVar.G);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = apVar.E;
                    if (z) {
                    }
                    if (apVar.F != null) {
                    }
                } else {
                    apVar.y = null;
                }
            }
            apVar.w();
            apVar.y = apVar.y;
        }
        apVar.w();
        f9 f9Var3 = apVar.y;
        if (f9Var3 != null) {
            return rdaVar.o(f9Var3);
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
