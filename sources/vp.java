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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vp implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ aq e;

    public vp(aq aqVar, Window.Callback callback) {
        this.e = aqVar;
        if (callback != null) {
            this.a = callback;
        } else {
            ih6.i("Window callback may not be null");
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
        kad.a(this.a, list, menu, i);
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
        m77 m77Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            aq aqVar = this.e;
            oad p = aqVar.p();
            if (p != null) {
                nad nadVar = p.i;
                if (nadVar == null || (m77Var = nadVar.d) == null) {
                    z = false;
                } else {
                    m77Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = m77Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            zp zpVar = aqVar.W;
            if (zpVar == null || !aqVar.t(zpVar, keyEvent.getKeyCode(), keyEvent)) {
                if (aqVar.W == null) {
                    zp o = aqVar.o(0);
                    aqVar.u(o, keyEvent);
                    boolean t = aqVar.t(o, keyEvent.getKeyCode(), keyEvent);
                    o.k = false;
                    if (!t) {
                    }
                }
                return false;
            }
            zp zpVar2 = aqVar.W;
            if (zpVar2 != null) {
                zpVar2.l = true;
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
        if (i != 0 || (menu instanceof m77)) {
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
        oad p;
        b(i, menu);
        if (i == 108 && (p = this.e.p()) != null) {
            ArrayList arrayList = p.m;
            if (true != p.l) {
                p.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    odc.d();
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
        aq aqVar = this.e;
        if (i != 108) {
            if (i == 0) {
                zp o = aqVar.o(i);
                if (o.m) {
                    aqVar.h(o, false);
                    return;
                }
                return;
            }
            return;
        }
        oad p = aqVar.p();
        if (p != null) {
            ArrayList arrayList = p.m;
            if (p.l) {
                p.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    odc.d();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        lad.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        m77 m77Var = menu instanceof m77 ? (m77) menu : null;
        if (i == 0 && m77Var == null) {
            return false;
        }
        if (m77Var != null) {
            m77Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (m77Var != null) {
            m77Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        m77 m77Var = this.e.o(0).h;
        if (m77Var != null) {
            d(list, m77Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return jad.a(this.a, searchEvent);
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
        aq aqVar = this.e;
        Context context = aqVar.e;
        if (!aqVar.I || i != 0) {
            return jad.b(this.a, callback, i);
        }
        k7d k7dVar = new k7d();
        k7dVar.b = context;
        k7dVar.a = callback;
        k7dVar.c = new ArrayList();
        boolean z2 = false;
        k7dVar.d = new aua(0);
        h9 h9Var = aqVar.y;
        if (h9Var != null) {
            h9Var.b();
        }
        jj2 jj2Var = new jj2(aqVar, k7dVar, z2, (byte) 5);
        oad p = aqVar.p();
        byte b = 1;
        if (p != null) {
            nad nadVar = p.i;
            if (nadVar != null) {
                nadVar.b();
            }
            p.c.setHideOnContentScrollEnabled(false);
            p.f.e();
            nad nadVar2 = new nad(p, p.f.getContext(), jj2Var);
            m77 m77Var = nadVar2.d;
            m77Var.w();
            try {
                if (((k7d) nadVar2.e.b).n(nadVar2, m77Var)) {
                    p.i = nadVar2;
                    nadVar2.h();
                    p.f.c(nadVar2);
                    p.a(true);
                } else {
                    nadVar2 = null;
                }
                aqVar.y = nadVar2;
            } finally {
                m77Var.v();
            }
        }
        if (aqVar.y == null) {
            grc grcVar = aqVar.H;
            if (grcVar != null) {
                grcVar.b();
            }
            h9 h9Var2 = aqVar.y;
            if (h9Var2 != null) {
                h9Var2.b();
            }
            if (aqVar.E == null) {
                if (aqVar.S) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        cz2 cz2Var = new cz2(context, 0);
                        cz2Var.getTheme().setTo(newTheme);
                        context = cz2Var;
                    }
                    aqVar.E = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    aqVar.F = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    aqVar.F.setContentView(aqVar.E);
                    aqVar.F.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    aqVar.E.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    aqVar.F.setHeight(-2);
                    aqVar.G = new pp(aqVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) aqVar.K.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(aqVar.m()));
                        aqVar.E = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (aqVar.E != null) {
                grc grcVar2 = aqVar.H;
                if (grcVar2 != null) {
                    grcVar2.b();
                }
                aqVar.E.e();
                Context context2 = aqVar.E.getContext();
                ActionBarContextView actionBarContextView = aqVar.E;
                xya xyaVar = new xya();
                xyaVar.c = context2;
                xyaVar.d = actionBarContextView;
                xyaVar.e = jj2Var;
                m77 m77Var2 = new m77(actionBarContextView.getContext());
                m77Var2.l = true;
                xyaVar.n = m77Var2;
                m77Var2.e = xyaVar;
                if (k7dVar.n(xyaVar, m77Var2)) {
                    xyaVar.h();
                    aqVar.E.c(xyaVar);
                    aqVar.y = xyaVar;
                    if (aqVar.J && (viewGroup = aqVar.K) != null) {
                        WeakHashMap weakHashMap = qpc.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = aqVar.E;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                aqVar.E.setVisibility(0);
                                if (aqVar.E.getParent() instanceof View) {
                                    View view = (View) aqVar.E.getParent();
                                    WeakHashMap weakHashMap2 = qpc.a;
                                    gpc.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                grc a = qpc.a(aqVar.E);
                                a.a(1.0f);
                                aqVar.H = a;
                                a.d(new qp(aqVar, b));
                            }
                            if (aqVar.F != null) {
                                aqVar.f.getDecorView().post(aqVar.G);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = aqVar.E;
                    if (z) {
                    }
                    if (aqVar.F != null) {
                    }
                } else {
                    aqVar.y = null;
                }
            }
            aqVar.w();
            aqVar.y = aqVar.y;
        }
        aqVar.w();
        h9 h9Var3 = aqVar.y;
        if (h9Var3 != null) {
            return k7dVar.h(h9Var3);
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
