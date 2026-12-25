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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
            to6.k("Window callback may not be null");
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
        hod.a(this.a, list, menu, i);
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
        bf7 bf7Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            cr crVar = this.e;
            lod q = crVar.q();
            if (q != null) {
                kod kodVar = q.i;
                if (kodVar == null || (bf7Var = kodVar.d) == null) {
                    z = false;
                } else {
                    bf7Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = bf7Var.performShortcut(keyCode, keyEvent, 0);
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
        if (i != 0 || (menu instanceof bf7)) {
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
        lod q;
        b(i, menu);
        if (i == 108 && (q = this.e.q()) != null) {
            ArrayList arrayList = q.m;
            if (true != q.l) {
                q.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    qac.n();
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
        lod q = crVar.q();
        if (q != null) {
            ArrayList arrayList = q.m;
            if (q.l) {
                q.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    qac.n();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        iod.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        bf7 bf7Var = menu instanceof bf7 ? (bf7) menu : null;
        if (i == 0 && bf7Var == null) {
            return false;
        }
        if (bf7Var != null) {
            bf7Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (bf7Var != null) {
            bf7Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        bf7 bf7Var = this.e.p(0).h;
        if (bf7Var != null) {
            d(list, bf7Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return god.a(this.a, searchEvent);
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
            return god.b(this.a, callback, i);
        }
        qqa qqaVar = new qqa(context, callback);
        i9 i9Var = crVar.y;
        if (i9Var != null) {
            i9Var.b();
        }
        la7 la7Var = new la7(crVar, qqaVar, false, (byte) 4);
        lod q = crVar.q();
        byte b = 1;
        if (q != null) {
            kod kodVar = q.i;
            if (kodVar != null) {
                kodVar.b();
            }
            q.c.setHideOnContentScrollEnabled(false);
            q.f.e();
            kod kodVar2 = new kod(q, q.f.getContext(), la7Var);
            bf7 bf7Var = kodVar2.d;
            bf7Var.w();
            try {
                if (((qqa) kodVar2.e.b).R(kodVar2, bf7Var)) {
                    q.i = kodVar2;
                    kodVar2.h();
                    q.f.c(kodVar2);
                    q.a(true);
                } else {
                    kodVar2 = null;
                }
                crVar.y = kodVar2;
            } finally {
                bf7Var.v();
            }
        }
        if (crVar.y == null) {
            s4d s4dVar = crVar.K;
            if (s4dVar != null) {
                s4dVar.b();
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
                        u13 u13Var = new u13(context, 0);
                        u13Var.getTheme().setTo(newTheme);
                        context = u13Var;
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
                s4d s4dVar2 = crVar.K;
                if (s4dVar2 != null) {
                    s4dVar2.b();
                }
                crVar.H.e();
                Context context2 = crVar.H.getContext();
                ActionBarContextView actionBarContextView = crVar.H;
                d9b d9bVar = new d9b();
                d9bVar.c = context2;
                d9bVar.d = actionBarContextView;
                d9bVar.e = la7Var;
                bf7 bf7Var2 = new bf7(actionBarContextView.getContext());
                bf7Var2.l = true;
                d9bVar.n = bf7Var2;
                bf7Var2.e = d9bVar;
                if (qqaVar.R(d9bVar, bf7Var2)) {
                    d9bVar.h();
                    crVar.H.c(d9bVar);
                    crVar.y = d9bVar;
                    if (crVar.M && (viewGroup = crVar.N) != null) {
                        WeakHashMap weakHashMap = b3d.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = crVar.H;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                crVar.H.setVisibility(0);
                                if (crVar.H.getParent() instanceof View) {
                                    View view = (View) crVar.H.getParent();
                                    WeakHashMap weakHashMap2 = b3d.a;
                                    r2d.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                s4d a = b3d.a(crVar.H);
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
            return qqaVar.v(i9Var3);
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
