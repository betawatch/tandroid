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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wo implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ bp e;

    public wo(bp bpVar, Window.Callback callback) {
        this.e = bpVar;
        if (callback != null) {
            this.a = callback;
        } else {
            wd6.i("Window callback may not be null");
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
        a6d.a(this.a, list, menu, i);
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
        l47 l47Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            bp bpVar = this.e;
            e6d p = bpVar.p();
            if (p != null) {
                d6d d6dVar = p.i;
                if (d6dVar == null || (l47Var = d6dVar.d) == null) {
                    z = false;
                } else {
                    l47Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = l47Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            ap apVar = bpVar.W;
            if (apVar == null || !bpVar.t(apVar, keyEvent.getKeyCode(), keyEvent)) {
                if (bpVar.W == null) {
                    ap o = bpVar.o(0);
                    bpVar.u(o, keyEvent);
                    boolean t = bpVar.t(o, keyEvent.getKeyCode(), keyEvent);
                    o.k = false;
                    if (!t) {
                    }
                }
                return false;
            }
            ap apVar2 = bpVar.W;
            if (apVar2 != null) {
                apVar2.l = true;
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
        if (i != 0 || (menu instanceof l47)) {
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
        e6d p;
        b(i, menu);
        if (i == 108 && (p = this.e.p()) != null) {
            ArrayList arrayList = p.m;
            if (true != p.l) {
                p.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    fhc.d();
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
        bp bpVar = this.e;
        if (i != 108) {
            if (i == 0) {
                ap o = bpVar.o(i);
                if (o.m) {
                    bpVar.h(o, false);
                    return;
                }
                return;
            }
            return;
        }
        e6d p = bpVar.p();
        if (p != null) {
            ArrayList arrayList = p.m;
            if (p.l) {
                p.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    fhc.d();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        b6d.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        l47 l47Var = menu instanceof l47 ? (l47) menu : null;
        if (i == 0 && l47Var == null) {
            return false;
        }
        if (l47Var != null) {
            l47Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (l47Var != null) {
            l47Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        l47 l47Var = this.e.o(0).h;
        if (l47Var != null) {
            d(list, l47Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return z5d.a(this.a, searchEvent);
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
        bp bpVar = this.e;
        Context context = bpVar.e;
        if (!bpVar.I || i != 0) {
            return z5d.b(this.a, callback, i);
        }
        nca ncaVar = new nca();
        ncaVar.b = context;
        ncaVar.a = callback;
        ncaVar.c = new ArrayList();
        boolean z2 = false;
        ncaVar.d = new npa(0);
        f9 f9Var = bpVar.y;
        if (f9Var != null) {
            f9Var.b();
        }
        uh2 uh2Var = new uh2(bpVar, ncaVar, z2, (byte) 5);
        e6d p = bpVar.p();
        byte b = 1;
        if (p != null) {
            d6d d6dVar = p.i;
            if (d6dVar != null) {
                d6dVar.b();
            }
            p.c.setHideOnContentScrollEnabled(false);
            p.f.e();
            d6d d6dVar2 = new d6d(p, p.f.getContext(), uh2Var);
            l47 l47Var = d6dVar2.d;
            l47Var.w();
            try {
                if (((nca) d6dVar2.e.b).C(d6dVar2, l47Var)) {
                    p.i = d6dVar2;
                    d6dVar2.h();
                    p.f.c(d6dVar2);
                    p.a(true);
                } else {
                    d6dVar2 = null;
                }
                bpVar.y = d6dVar2;
            } finally {
                l47Var.v();
            }
        }
        if (bpVar.y == null) {
            ymc ymcVar = bpVar.H;
            if (ymcVar != null) {
                ymcVar.b();
            }
            f9 f9Var2 = bpVar.y;
            if (f9Var2 != null) {
                f9Var2.b();
            }
            if (bpVar.E == null) {
                if (bpVar.S) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        jx2 jx2Var = new jx2(context, 0);
                        jx2Var.getTheme().setTo(newTheme);
                        context = jx2Var;
                    }
                    bpVar.E = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    bpVar.F = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    bpVar.F.setContentView(bpVar.E);
                    bpVar.F.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    bpVar.E.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    bpVar.F.setHeight(-2);
                    bpVar.G = new qo(bpVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) bpVar.K.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(bpVar.m()));
                        bpVar.E = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (bpVar.E != null) {
                ymc ymcVar2 = bpVar.H;
                if (ymcVar2 != null) {
                    ymcVar2.b();
                }
                bpVar.E.e();
                Context context2 = bpVar.E.getContext();
                ActionBarContextView actionBarContextView = bpVar.E;
                nua nuaVar = new nua();
                nuaVar.c = context2;
                nuaVar.d = actionBarContextView;
                nuaVar.e = uh2Var;
                l47 l47Var2 = new l47(actionBarContextView.getContext());
                l47Var2.l = true;
                nuaVar.n = l47Var2;
                l47Var2.e = nuaVar;
                if (ncaVar.C(nuaVar, l47Var2)) {
                    nuaVar.h();
                    bpVar.E.c(nuaVar);
                    bpVar.y = nuaVar;
                    if (bpVar.J && (viewGroup = bpVar.K) != null) {
                        WeakHashMap weakHashMap = hlc.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = bpVar.E;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                bpVar.E.setVisibility(0);
                                if (bpVar.E.getParent() instanceof View) {
                                    View view = (View) bpVar.E.getParent();
                                    WeakHashMap weakHashMap2 = hlc.a;
                                    xkc.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                ymc a = hlc.a(bpVar.E);
                                a.a(1.0f);
                                bpVar.H = a;
                                a.d(new ro(bpVar, b));
                            }
                            if (bpVar.F != null) {
                                bpVar.f.getDecorView().post(bpVar.G);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = bpVar.E;
                    if (z) {
                    }
                    if (bpVar.F != null) {
                    }
                } else {
                    bpVar.y = null;
                }
            }
            bpVar.w();
            bpVar.y = bpVar.y;
        }
        bpVar.w();
        f9 f9Var3 = bpVar.y;
        if (f9Var3 != null) {
            return ncaVar.q(f9Var3);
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
