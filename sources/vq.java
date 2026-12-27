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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
            po6.j("Window callback may not be null");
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
        w8f.a(this.a, list, menu, i);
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
        hf7 hf7Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            ar arVar = this.e;
            a9f p = arVar.p();
            if (p != null) {
                z8f z8fVar = p.i;
                if (z8fVar == null || (hf7Var = z8fVar.d) == null) {
                    z = false;
                } else {
                    hf7Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = hf7Var.performShortcut(keyCode, keyEvent, 0);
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
        if (i != 0 || (menu instanceof hf7)) {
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
        a9f p;
        b(i, menu);
        if (i == 108 && (p = this.e.p()) != null) {
            ArrayList arrayList = p.m;
            if (true != p.l) {
                p.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    zwd.f();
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
        a9f p = arVar.p();
        if (p != null) {
            ArrayList arrayList = p.m;
            if (p.l) {
                p.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    zwd.f();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        x8f.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        hf7 hf7Var = menu instanceof hf7 ? (hf7) menu : null;
        if (i == 0 && hf7Var == null) {
            return false;
        }
        if (hf7Var != null) {
            hf7Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (hf7Var != null) {
            hf7Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        hf7 hf7Var = this.e.o(0).h;
        if (hf7Var != null) {
            d(list, hf7Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return v8f.a(this.a, searchEvent);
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
            return v8f.b(this.a, callback, i);
        }
        t5f t5fVar = new t5f(context, callback);
        i9 i9Var = arVar.y;
        if (i9Var != null) {
            i9Var.b();
        }
        sa7 sa7Var = new sa7(arVar, t5fVar, false, (byte) 4);
        a9f p = arVar.p();
        byte b = 1;
        if (p != null) {
            z8f z8fVar = p.i;
            if (z8fVar != null) {
                z8fVar.b();
            }
            p.c.setHideOnContentScrollEnabled(false);
            p.f.e();
            z8f z8fVar2 = new z8f(p, p.f.getContext(), sa7Var);
            hf7 hf7Var = z8fVar2.d;
            hf7Var.w();
            try {
                if (((t5f) z8fVar2.e.b).E(z8fVar2, hf7Var)) {
                    p.i = z8fVar2;
                    z8fVar2.h();
                    p.f.c(z8fVar2);
                    p.a(true);
                } else {
                    z8fVar2 = null;
                }
                arVar.y = z8fVar2;
            } finally {
                hf7Var.v();
            }
        }
        if (arVar.y == null) {
            jpe jpeVar = arVar.K;
            if (jpeVar != null) {
                jpeVar.b();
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
                        o13 o13Var = new o13(context, 0);
                        o13Var.getTheme().setTo(newTheme);
                        context = o13Var;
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
                jpe jpeVar2 = arVar.K;
                if (jpeVar2 != null) {
                    jpeVar2.b();
                }
                arVar.H.e();
                Context context2 = arVar.H.getContext();
                ActionBarContextView actionBarContextView = arVar.H;
                v9b v9bVar = new v9b();
                v9bVar.c = context2;
                v9bVar.d = actionBarContextView;
                v9bVar.e = sa7Var;
                hf7 hf7Var2 = new hf7(actionBarContextView.getContext());
                hf7Var2.l = true;
                v9bVar.n = hf7Var2;
                hf7Var2.e = v9bVar;
                if (t5fVar.E(v9bVar, hf7Var2)) {
                    v9bVar.h();
                    arVar.H.c(v9bVar);
                    arVar.y = v9bVar;
                    if (arVar.M && (viewGroup = arVar.N) != null) {
                        WeakHashMap weakHashMap = sne.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = arVar.H;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                arVar.H.setVisibility(0);
                                if (arVar.H.getParent() instanceof View) {
                                    View view = (View) arVar.H.getParent();
                                    WeakHashMap weakHashMap2 = sne.a;
                                    ine.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                jpe a = sne.a(arVar.H);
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
            return t5fVar.n(i9Var3);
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
