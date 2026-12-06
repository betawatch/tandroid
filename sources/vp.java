// default package

import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class vp extends ms2 {
    public tp d;
    public final up e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [up] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vp(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, r2);
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        this.e = new a26() { // from class: up
            @Override // a26
            public final boolean i(KeyEvent keyEvent) {
                return vp.this.d(keyEvent);
            }
        };
        hp c = c();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((tp) c).d0 = i;
        c.a();
    }

    @Override // ms2, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        tp tpVar = (tp) c();
        tpVar.k();
        ((ViewGroup) tpVar.K.findViewById(android.R.id.content)).addView(view, layoutParams);
        tpVar.h.a(tpVar.f.getCallback());
    }

    public final hp c() {
        tp tpVar = this.d;
        if (tpVar != null) {
            return tpVar;
        }
        int i = hp.a;
        tp tpVar2 = new tp(this, this);
        this.d = tpVar2;
        return tpVar2;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        tp tpVar = (tp) c();
        vp vpVar = tpVar.d;
        if (tpVar.i0) {
            tpVar.f.getDecorView().removeCallbacks(tpVar.k0);
        }
        tpVar.a0 = true;
        if (tpVar.c0 != -100) {
            vp vpVar2 = tpVar.d;
        }
        tp.r0.remove(tpVar.d.getClass().getName());
        pp ppVar = tpVar.g0;
        if (ppVar != null) {
            ppVar.c();
        }
        pp ppVar2 = tpVar.h0;
        if (ppVar2 != null) {
            ppVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return lze.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        tp tpVar = (tp) c();
        tpVar.k();
        return tpVar.f.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        tp tpVar = (tp) c();
        if (tpVar.n != null) {
            tpVar.p().getClass();
            tpVar.q(0);
        }
    }

    @Override // ms2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        tp tpVar = (tp) c();
        LayoutInflater from = LayoutInflater.from(tpVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(tpVar);
        } else if (!(from.getFactory2() instanceof tp)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override // ms2, android.app.Dialog
    public final void onStop() {
        zqc zqcVar;
        super.onStop();
        dad p = ((tp) c()).p();
        if (p == null || (zqcVar = p.s) == null) {
            return;
        }
        zqcVar.a();
    }

    @Override // ms2, android.app.Dialog
    public final void setContentView(int i) {
        tp tpVar = (tp) c();
        tpVar.k();
        ViewGroup viewGroup = (ViewGroup) tpVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(tpVar.e).inflate(i, viewGroup);
        tpVar.h.a(tpVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        hp c = c();
        String string = getContext().getString(i);
        tp tpVar = (tp) c;
        tpVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = tpVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        dad dadVar = tpVar.n;
        if (dadVar == null) {
            TextView textView = tpVar.L;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        e5c e5cVar = (e5c) dadVar.e;
        if (e5cVar.g) {
            return;
        }
        Toolbar toolbar = e5cVar.a;
        e5cVar.h = string;
        if ((e5cVar.b & 8) != 0) {
            toolbar.setTitle(string);
            if (e5cVar.g) {
                gpc.m(toolbar.getRootView(), string);
            }
        }
    }

    @Override // ms2, android.app.Dialog
    public final void setContentView(View view) {
        tp tpVar = (tp) c();
        tpVar.k();
        ViewGroup viewGroup = (ViewGroup) tpVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        tpVar.h.a(tpVar.f.getCallback());
    }

    @Override // ms2, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        tp tpVar = (tp) c();
        tpVar.k();
        ViewGroup viewGroup = (ViewGroup) tpVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        tpVar.h.a(tpVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        tp tpVar = (tp) c();
        tpVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = tpVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        dad dadVar = tpVar.n;
        if (dadVar != null) {
            e5c e5cVar = (e5c) dadVar.e;
            if (e5cVar.g) {
                return;
            }
            Toolbar toolbar = e5cVar.a;
            e5cVar.h = charSequence;
            if ((e5cVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (e5cVar.g) {
                    gpc.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = tpVar.L;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
