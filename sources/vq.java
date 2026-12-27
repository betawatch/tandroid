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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vq implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ ar e;

    public vq(ar arVar, Window.Callback callback) {
        this.e = arVar;
        if (callback != null) {
            this.a = callback;
        } else {
            no6.j("Window callback may not be null");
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
        h7f.a(this.a, list, menu, i);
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
        te7 te7Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            ar arVar = this.e;
            l7f p = arVar.p();
            if (p != null) {
                k7f k7fVar = p.i;
                if (k7fVar == null || (te7Var = k7fVar.d) == null) {
                    z = false;
                } else {
                    te7Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = te7Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            zq zqVar = arVar.Z;
            if (zqVar == null || !arVar.u(zqVar, keyEvent.getKeyCode(), keyEvent)) {
                if (arVar.Z == null) {
                    zq o = arVar.o(0);
                    arVar.v(o, keyEvent);
                    boolean u = arVar.u(o, keyEvent.getKeyCode(), keyEvent);
                    o.k = false;
                    if (!u) {
                    }
                }
                return false;
            }
            zq zqVar2 = arVar.Z;
            if (zqVar2 != null) {
                zqVar2.l = true;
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
        if (i != 0 || (menu instanceof te7)) {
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
        l7f p;
        b(i, menu);
        if (i == 108 && (p = this.e.p()) != null) {
            ArrayList arrayList = p.m;
            if (true != p.l) {
                p.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    mvd.f();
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
        ar arVar = this.e;
        if (i != 108) {
            if (i == 0) {
                zq o = arVar.o(i);
                if (o.m) {
                    arVar.h(o, false);
                    return;
                }
                return;
            }
            return;
        }
        l7f p = arVar.p();
        if (p != null) {
            ArrayList arrayList = p.m;
            if (p.l) {
                p.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    mvd.f();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        i7f.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        te7 te7Var = menu instanceof te7 ? (te7) menu : null;
        if (i == 0 && te7Var == null) {
            return false;
        }
        if (te7Var != null) {
            te7Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (te7Var != null) {
            te7Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        te7 te7Var = this.e.o(0).h;
        if (te7Var != null) {
            d(list, te7Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return g7f.a(this.a, searchEvent);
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
        ar arVar = this.e;
        Context context = arVar.e;
        if (!arVar.L || i != 0) {
            return g7f.b(this.a, callback, i);
        }
        e4f e4fVar = new e4f(context, callback);
        i9 i9Var = arVar.y;
        if (i9Var != null) {
            i9Var.b();
        }
        ea7 ea7Var = new ea7(arVar, e4fVar, false, (byte) 4);
        l7f p = arVar.p();
        byte b = 1;
        if (p != null) {
            k7f k7fVar = p.i;
            if (k7fVar != null) {
                k7fVar.b();
            }
            p.c.setHideOnContentScrollEnabled(false);
            p.f.e();
            k7f k7fVar2 = new k7f(p, p.f.getContext(), ea7Var);
            te7 te7Var = k7fVar2.d;
            te7Var.w();
            try {
                if (((e4f) k7fVar2.e.b).E(k7fVar2, te7Var)) {
                    p.i = k7fVar2;
                    k7fVar2.h();
                    p.f.c(k7fVar2);
                    p.a(true);
                } else {
                    k7fVar2 = null;
                }
                arVar.y = k7fVar2;
            } finally {
                te7Var.v();
            }
        }
        if (arVar.y == null) {
            une uneVar = arVar.K;
            if (uneVar != null) {
                uneVar.b();
            }
            i9 i9Var2 = arVar.y;
            if (i9Var2 != null) {
                i9Var2.b();
            }
            if (arVar.H == null) {
                if (arVar.V) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        n13 n13Var = new n13(context, 0);
                        n13Var.getTheme().setTo(newTheme);
                        context = n13Var;
                    }
                    arVar.H = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    arVar.I = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    arVar.I.setContentView(arVar.H);
                    arVar.I.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    arVar.H.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    arVar.I.setHeight(-2);
                    arVar.J = new pq(arVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) arVar.N.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(arVar.m()));
                        arVar.H = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (arVar.H != null) {
                une uneVar2 = arVar.K;
                if (uneVar2 != null) {
                    uneVar2.b();
                }
                arVar.H.e();
                Context context2 = arVar.H.getContext();
                ActionBarContextView actionBarContextView = arVar.H;
                w8b w8bVar = new w8b();
                w8bVar.c = context2;
                w8bVar.d = actionBarContextView;
                w8bVar.e = ea7Var;
                te7 te7Var2 = new te7(actionBarContextView.getContext());
                te7Var2.l = true;
                w8bVar.n = te7Var2;
                te7Var2.e = w8bVar;
                if (e4fVar.E(w8bVar, te7Var2)) {
                    w8bVar.h();
                    arVar.H.c(w8bVar);
                    arVar.y = w8bVar;
                    if (arVar.M && (viewGroup = arVar.N) != null) {
                        WeakHashMap weakHashMap = dme.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = arVar.H;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                arVar.H.setVisibility(0);
                                if (arVar.H.getParent() instanceof View) {
                                    View view = (View) arVar.H.getParent();
                                    WeakHashMap weakHashMap2 = dme.a;
                                    tle.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                une a = dme.a(arVar.H);
                                a.a(1.0f);
                                arVar.K = a;
                                a.d(new qq(arVar, b));
                            }
                            if (arVar.I != null) {
                                arVar.f.getDecorView().post(arVar.J);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = arVar.H;
                    if (z) {
                    }
                    if (arVar.I != null) {
                    }
                } else {
                    arVar.y = null;
                }
            }
            arVar.x();
            arVar.y = arVar.y;
        }
        arVar.x();
        i9 i9Var3 = arVar.y;
        if (i9Var3 != null) {
            return e4fVar.n(i9Var3);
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
