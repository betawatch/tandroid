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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class x4d implements c8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public hb3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public w4d i;
    public w4d j;
    public nz6 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public dmc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final v4d u = new v4d(this, 0);
    public final v4d v = new v4d(this, 1);
    public final et8 w = new et8((Object) this, (byte) 24);

    public x4d(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        bmc i;
        bmc bmcVar;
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
        WeakHashMap weakHashMap = lkc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        hb3 hb3Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((k0c) hb3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((k0c) hb3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            k0c k0cVar = (k0c) hb3Var;
            i = lkc.a(k0cVar.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new j0c(k0cVar, 4));
            bmcVar = this.f.i(0, 200L);
        } else {
            k0c k0cVar2 = (k0c) hb3Var;
            bmc a = lkc.a(k0cVar2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new j0c(k0cVar2, 0));
            i = this.f.i(8, 100L);
            bmcVar = a;
        }
        dmc dmcVar = new dmc();
        ArrayList arrayList = (ArrayList) dmcVar.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) bmcVar.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(bmcVar);
        dmcVar.b();
    }

    public final void b(View view) {
        hb3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(org.telegram.messenger.beta.R.id.action_bar);
        if (findViewById instanceof hb3) {
            wrapper = (hb3) findViewById;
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
        hb3 hb3Var = this.e;
        if (hb3Var == null || this.f == null || actionBarContainer == null) {
            okb.g(x4d.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((k0c) hb3Var).a.getContext();
        this.a = context;
        if ((((k0c) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(org.telegram.messenger.beta.R.bool.abc_action_bar_embed_tabs)) {
            this.d.setTabContainer(null);
            ((k0c) this.e).getClass();
        } else {
            ((k0c) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((k0c) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, l49.a, org.telegram.messenger.beta.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.n) {
                okb.g("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = lkc.a;
            dkc.h(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        k0c k0cVar = (k0c) this.e;
        int i2 = k0cVar.b;
        this.h = true;
        k0cVar.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        byte b = 29;
        et8 et8Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                dmc dmcVar = this.s;
                if (dmcVar != null) {
                    dmcVar.a();
                }
                int i = this.n;
                v4d v4dVar = this.u;
                if (i != 0 || !z) {
                    v4dVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                dmc dmcVar2 = new dmc();
                ArrayList arrayList = (ArrayList) dmcVar2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                bmc a = lkc.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(et8Var != null ? new ll(et8Var, view2, b) : null);
                }
                if (!dmcVar2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    bmc a2 = lkc.a(view);
                    a2.e(f);
                    if (!dmcVar2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = dmcVar2.b;
                if (!z4) {
                    dmcVar2.d = x;
                }
                if (!z4) {
                    dmcVar2.a = 250L;
                }
                if (!z4) {
                    dmcVar2.e = v4dVar;
                }
                this.s = dmcVar2;
                dmcVar2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        dmc dmcVar3 = this.s;
        if (dmcVar3 != null) {
            dmcVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        v4d v4dVar2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            dmc dmcVar4 = new dmc();
            ArrayList arrayList2 = (ArrayList) dmcVar4.c;
            bmc a3 = lkc.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(et8Var != null ? new ll(et8Var, view3, b) : null);
            }
            if (!dmcVar4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                bmc a4 = lkc.a(view);
                a4.e(0.0f);
                if (!dmcVar4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = dmcVar4.b;
            if (!z5) {
                dmcVar4.d = y;
            }
            if (!z5) {
                dmcVar4.a = 250L;
            }
            if (!z5) {
                dmcVar4.e = v4dVar2;
            }
            this.s = dmcVar4;
            dmcVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            v4dVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = lkc.a;
            bkc.c(actionBarOverlayLayout);
        }
    }

    public x4d(dq dqVar) {
        b(dqVar.getWindow().getDecorView());
    }
}
