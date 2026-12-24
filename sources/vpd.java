// default package

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vpd implements e8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public if3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public upd i;
    public upd j;
    public ab7 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public f6d s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final tpd u = new tpd(this, 0);
    public final tpd v = new tpd(this, 1);
    public final r39 w = new r39((Object) this, (byte) 25);

    public vpd(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        d6d i;
        d6d d6dVar;
        boolean z2 = this.q;
        if (z) {
            if (!z2) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                d(false);
            }
        } else if (z2) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            d(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        WeakHashMap weakHashMap = m4d.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        if3 if3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((jic) if3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((jic) if3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            jic jicVar = (jic) if3Var;
            i = m4d.a(jicVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new iic(jicVar, 4));
            d6dVar = this.f.i(0, 200L);
        } else {
            jic jicVar2 = (jic) if3Var;
            d6d a = m4d.a(jicVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new iic(jicVar2, 0));
            i = this.f.i(8, 100L);
            d6dVar = a;
        }
        f6d f6dVar = new f6d();
        ArrayList arrayList = (ArrayList) f6dVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) d6dVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(d6dVar);
        f6dVar.b();
    }

    public final void b(View view) {
        if3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof if3) {
            wrapper = (if3) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(org.telegram.messenger.beta.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(org.telegram.messenger.beta.R.id.action_bar_container);
        this.d = actionBarContainer;
        if3 if3Var = this.e;
        if (if3Var == null || this.f == null || actionBarContainer == null) {
            w5c.h(vpd.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((jic) if3Var).a.getContext();
        this.a = context;
        if ((((jic) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((jic) this.e).getClass();
        } else {
            ((jic) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((jic) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, qj9.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                w5c.h("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = m4d.a;
            e4d.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        jic jicVar = (jic) this.e;
        int i2 = jicVar.b;
        this.h = true;
        jicVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 2;
        r39 r39Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                f6d f6dVar = this.s;
                if (f6dVar != null) {
                    f6dVar.a();
                }
                int i = this.n;
                tpd tpdVar = this.u;
                if (i != 0 || !z) {
                    tpdVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                f6d f6dVar2 = new f6d();
                ArrayList arrayList = (ArrayList) f6dVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                d6d a = m4d.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(r39Var != null ? new rob(r39Var, view2, b) : null);
                }
                if (!f6dVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    d6d a2 = m4d.a(view);
                    a2.e(f);
                    if (!f6dVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = f6dVar2.b;
                if (!z4) {
                    f6dVar2.d = x;
                }
                if (!z4) {
                    f6dVar2.a = 250L;
                }
                if (!z4) {
                    f6dVar2.e = tpdVar;
                }
                this.s = f6dVar2;
                f6dVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        f6d f6dVar3 = this.s;
        if (f6dVar3 != null) {
            f6dVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        tpd tpdVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            f6d f6dVar4 = new f6d();
            ArrayList arrayList2 = (ArrayList) f6dVar4.c;
            d6d a3 = m4d.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(r39Var != null ? new rob(r39Var, view3, b) : null);
            }
            if (!f6dVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                d6d a4 = m4d.a(view);
                a4.e(0.0f);
                if (!f6dVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = f6dVar4.b;
            if (!z5) {
                f6dVar4.d = y;
            }
            if (!z5) {
                f6dVar4.a = 250L;
            }
            if (!z5) {
                f6dVar4.e = tpdVar2;
            }
            this.s = f6dVar4;
            f6dVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            tpdVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = m4d.a;
            c4d.c(actionBarOverlayLayout);
        }
    }

    public vpd(er erVar) {
        b(erVar.getWindow().getDecorView());
    }
}
