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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wp implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ bq e;

    public wp(bq bqVar, Window.Callback callback) {
        this.e = bqVar;
        if (callback != null) {
            this.a = callback;
        } else {
            hi6.j("Window callback may not be null");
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
        pcd.a(this.a, list, menu, i);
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
        l87 l87Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            bq bqVar = this.e;
            tcd p = bqVar.p();
            if (p != null) {
                scd scdVar = p.i;
                if (scdVar == null || (l87Var = scdVar.d) == null) {
                    z = false;
                } else {
                    l87Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = l87Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            aq aqVar = bqVar.W;
            if (aqVar == null || !bqVar.t(aqVar, keyEvent.getKeyCode(), keyEvent)) {
                if (bqVar.W == null) {
                    aq o = bqVar.o(0);
                    bqVar.u(o, keyEvent);
                    boolean t = bqVar.t(o, keyEvent.getKeyCode(), keyEvent);
                    o.k = false;
                    if (!t) {
                    }
                }
                return false;
            }
            aq aqVar2 = bqVar.W;
            if (aqVar2 != null) {
                aqVar2.l = true;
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
        if (i != 0 || (menu instanceof l87)) {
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
        tcd p;
        b(i, menu);
        if (i == 108 && (p = this.e.p()) != null) {
            ArrayList arrayList = p.m;
            if (true != p.l) {
                p.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    pfc.e();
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
        bq bqVar = this.e;
        if (i != 108) {
            if (i == 0) {
                aq o = bqVar.o(i);
                if (o.m) {
                    bqVar.h(o, false);
                    return;
                }
                return;
            }
            return;
        }
        tcd p = bqVar.p();
        if (p != null) {
            ArrayList arrayList = p.m;
            if (p.l) {
                p.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    pfc.e();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        qcd.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        l87 l87Var = menu instanceof l87 ? (l87) menu : null;
        if (i == 0 && l87Var == null) {
            return false;
        }
        if (l87Var != null) {
            l87Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (l87Var != null) {
            l87Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        l87 l87Var = this.e.o(0).h;
        if (l87Var != null) {
            d(list, l87Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return ocd.a(this.a, searchEvent);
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
        bq bqVar = this.e;
        Context context = bqVar.e;
        if (!bqVar.I || i != 0) {
            return ocd.b(this.a, callback, i);
        }
        q9d q9dVar = new q9d();
        q9dVar.b = context;
        q9dVar.a = callback;
        q9dVar.c = new ArrayList();
        boolean z2 = false;
        q9dVar.d = new mva(0);
        i9 i9Var = bqVar.y;
        if (i9Var != null) {
            i9Var.b();
        }
        vj2 vj2Var = new vj2(bqVar, q9dVar, z2, (byte) 5);
        tcd p = bqVar.p();
        byte b = 1;
        if (p != null) {
            scd scdVar = p.i;
            if (scdVar != null) {
                scdVar.b();
            }
            p.c.setHideOnContentScrollEnabled(false);
            p.f.e();
            scd scdVar2 = new scd(p, p.f.getContext(), vj2Var);
            l87 l87Var = scdVar2.d;
            l87Var.w();
            try {
                if (((q9d) scdVar2.e.b).o(scdVar2, l87Var)) {
                    p.i = scdVar2;
                    scdVar2.h();
                    p.f.c(scdVar2);
                    p.a(true);
                } else {
                    scdVar2 = null;
                }
                bqVar.y = scdVar2;
            } finally {
                l87Var.v();
            }
        }
        if (bqVar.y == null) {
            jtc jtcVar = bqVar.H;
            if (jtcVar != null) {
                jtcVar.b();
            }
            i9 i9Var2 = bqVar.y;
            if (i9Var2 != null) {
                i9Var2.b();
            }
            if (bqVar.E == null) {
                if (bqVar.S) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        pz2 pz2Var = new pz2(context, 0);
                        pz2Var.getTheme().setTo(newTheme);
                        context = pz2Var;
                    }
                    bqVar.E = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    bqVar.F = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    bqVar.F.setContentView(bqVar.E);
                    bqVar.F.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    bqVar.E.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    bqVar.F.setHeight(-2);
                    bqVar.G = new qp(bqVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) bqVar.K.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(bqVar.m()));
                        bqVar.E = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (bqVar.E != null) {
                jtc jtcVar2 = bqVar.H;
                if (jtcVar2 != null) {
                    jtcVar2.b();
                }
                bqVar.E.e();
                Context context2 = bqVar.E.getContext();
                ActionBarContextView actionBarContextView = bqVar.E;
                l0b l0bVar = new l0b();
                l0bVar.c = context2;
                l0bVar.d = actionBarContextView;
                l0bVar.e = vj2Var;
                l87 l87Var2 = new l87(actionBarContextView.getContext());
                l87Var2.l = true;
                l0bVar.n = l87Var2;
                l87Var2.e = l0bVar;
                if (q9dVar.o(l0bVar, l87Var2)) {
                    l0bVar.h();
                    bqVar.E.c(l0bVar);
                    bqVar.y = l0bVar;
                    if (bqVar.J && (viewGroup = bqVar.K) != null) {
                        WeakHashMap weakHashMap = trc.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = bqVar.E;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                bqVar.E.setVisibility(0);
                                if (bqVar.E.getParent() instanceof View) {
                                    View view = (View) bqVar.E.getParent();
                                    WeakHashMap weakHashMap2 = trc.a;
                                    jrc.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                jtc a = trc.a(bqVar.E);
                                a.a(1.0f);
                                bqVar.H = a;
                                a.d(new rp(bqVar, b));
                            }
                            if (bqVar.F != null) {
                                bqVar.f.getDecorView().post(bqVar.G);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = bqVar.E;
                    if (z) {
                    }
                    if (bqVar.F != null) {
                    }
                } else {
                    bqVar.y = null;
                }
            }
            bqVar.w();
            bqVar.y = bqVar.y;
        }
        bqVar.w();
        i9 i9Var3 = bqVar.y;
        if (i9Var3 != null) {
            return q9dVar.h(i9Var3);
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
