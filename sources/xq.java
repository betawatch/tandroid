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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xq implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ cr e;

    public xq(cr crVar, Window.Callback callback) {
        this.e = crVar;
        if (callback != null) {
            this.a = callback;
        } else {
            wo6.j("Window callback may not be null");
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
        rpd.a(this.a, list, menu, i);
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
        qf7 qf7Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            cr crVar = this.e;
            vpd q = crVar.q();
            if (q != null) {
                upd updVar = q.i;
                if (updVar == null || (qf7Var = updVar.d) == null) {
                    z = false;
                } else {
                    qf7Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = qf7Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            br brVar = crVar.Z;
            if (brVar == null || !crVar.u(brVar, keyEvent.getKeyCode(), keyEvent)) {
                if (crVar.Z == null) {
                    br p = crVar.p(0);
                    crVar.v(p, keyEvent);
                    boolean u = crVar.u(p, keyEvent.getKeyCode(), keyEvent);
                    p.k = false;
                    if (!u) {
                    }
                }
                return false;
            }
            br brVar2 = crVar.Z;
            if (brVar2 != null) {
                brVar2.l = true;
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
        if (i != 0 || (menu instanceof qf7)) {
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
        vpd q;
        b(i, menu);
        if (i == 108 && (q = this.e.q()) != null) {
            ArrayList arrayList = q.m;
            if (true != q.l) {
                q.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    w5c.o();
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
        cr crVar = this.e;
        if (i != 108) {
            if (i == 0) {
                br p = crVar.p(i);
                if (p.m) {
                    crVar.h(p, false);
                    return;
                }
                return;
            }
            return;
        }
        vpd q = crVar.q();
        if (q != null) {
            ArrayList arrayList = q.m;
            if (q.l) {
                q.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    w5c.o();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        spd.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        qf7 qf7Var = menu instanceof qf7 ? (qf7) menu : null;
        if (i == 0 && qf7Var == null) {
            return false;
        }
        if (qf7Var != null) {
            qf7Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (qf7Var != null) {
            qf7Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        qf7 qf7Var = this.e.p(0).h;
        if (qf7Var != null) {
            d(list, qf7Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return qpd.a(this.a, searchEvent);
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
        cr crVar = this.e;
        Context context = crVar.e;
        if (!crVar.L || i != 0) {
            return qpd.b(this.a, callback, i);
        }
        qra qraVar = new qra(context, callback);
        i9 i9Var = crVar.y;
        if (i9Var != null) {
            i9Var.b();
        }
        ab7 ab7Var = new ab7(crVar, qraVar, false, (byte) 4);
        vpd q = crVar.q();
        byte b = 1;
        if (q != null) {
            upd updVar = q.i;
            if (updVar != null) {
                updVar.b();
            }
            q.c.setHideOnContentScrollEnabled(false);
            q.f.e();
            upd updVar2 = new upd(q, q.f.getContext(), ab7Var);
            qf7 qf7Var = updVar2.d;
            qf7Var.w();
            try {
                if (((qra) updVar2.e.b).R(updVar2, qf7Var)) {
                    q.i = updVar2;
                    updVar2.h();
                    q.f.c(updVar2);
                    q.a(true);
                } else {
                    updVar2 = null;
                }
                crVar.y = updVar2;
            } finally {
                qf7Var.v();
            }
        }
        if (crVar.y == null) {
            d6d d6dVar = crVar.K;
            if (d6dVar != null) {
                d6dVar.b();
            }
            i9 i9Var2 = crVar.y;
            if (i9Var2 != null) {
                i9Var2.b();
            }
            if (crVar.H == null) {
                if (crVar.V) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        w13 w13Var = new w13(context, 0);
                        w13Var.getTheme().setTo(newTheme);
                        context = w13Var;
                    }
                    crVar.H = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    crVar.I = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    crVar.I.setContentView(crVar.H);
                    crVar.I.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    crVar.H.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    crVar.I.setHeight(-2);
                    crVar.J = new rq(crVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) crVar.N.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(crVar.n()));
                        crVar.H = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (crVar.H != null) {
                d6d d6dVar2 = crVar.K;
                if (d6dVar2 != null) {
                    d6dVar2.b();
                }
                crVar.H.e();
                Context context2 = crVar.H.getContext();
                ActionBarContextView actionBarContextView = crVar.H;
                cab cabVar = new cab();
                cabVar.c = context2;
                cabVar.d = actionBarContextView;
                cabVar.e = ab7Var;
                qf7 qf7Var2 = new qf7(actionBarContextView.getContext());
                qf7Var2.l = true;
                cabVar.n = qf7Var2;
                qf7Var2.e = cabVar;
                if (qraVar.R(cabVar, qf7Var2)) {
                    cabVar.h();
                    crVar.H.c(cabVar);
                    crVar.y = cabVar;
                    if (crVar.M && (viewGroup = crVar.N) != null) {
                        WeakHashMap weakHashMap = m4d.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = crVar.H;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                crVar.H.setVisibility(0);
                                if (crVar.H.getParent() instanceof View) {
                                    View view = (View) crVar.H.getParent();
                                    WeakHashMap weakHashMap2 = m4d.a;
                                    c4d.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                d6d a = m4d.a(crVar.H);
                                a.a(1.0f);
                                crVar.K = a;
                                a.d(new sq(crVar, b));
                            }
                            if (crVar.I != null) {
                                crVar.f.getDecorView().post(crVar.J);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = crVar.H;
                    if (z) {
                    }
                    if (crVar.I != null) {
                    }
                } else {
                    crVar.y = null;
                }
            }
            crVar.x();
            crVar.y = crVar.y;
        }
        crVar.x();
        i9 i9Var3 = crVar.y;
        if (i9Var3 != null) {
            return qraVar.v(i9Var3);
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
