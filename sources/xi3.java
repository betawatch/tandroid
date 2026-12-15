// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xi3 extends e {
    public static final ui3 y = new ui3((byte) 0);
    public om3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public wi3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.addThemeColorKeys(hashSet);
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.addThemeColorKeys(hashSet);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        ContactsActivity contactsActivity = this.b;
        om3 om3Var = this.a;
        wi3[] wi3VarArr = this.f;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setTitle(ki6.M0(2131753673, null));
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(bm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 12));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new y20(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, l3f.e(-1, 44, 83));
        this.e.setDelegate(new aj9(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        vi3 vi3Var = new vi3(this, context);
        this.fragmentView = vi3Var;
        vi3Var.setWillNotDraw(false);
        om3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < wi3VarArr.length) {
            wi3 wi3Var = new wi3(this, context);
            wi3VarArr[i] = wi3Var;
            vi3Var.addView(wi3Var, l3f.c(-1.0f, -1));
            if (i == 0) {
                wi3 wi3Var2 = wi3VarArr[i];
                wi3Var2.a = om3Var;
                f = f2;
                wi3Var2.d = om3Var.f0[0].a;
                om3Var.i3();
                vl3 vl3Var = om3Var.D0;
                wi3Var2.e = vl3Var != null ? vl3Var.b0 : null;
            } else {
                f = f2;
                if (i == 1) {
                    wi3 wi3Var3 = wi3VarArr[i];
                    wi3Var3.a = contactsActivity;
                    wi3Var3.d = contactsActivity.d;
                    wi3Var3.setVisibility(8);
                }
            }
            wi3VarArr[i].d.setScrollingTouchSlop(1);
            wi3 wi3Var4 = wi3VarArr[i];
            wi3Var4.b = (FrameLayout) wi3Var4.a.getFragmentView();
            wi3 wi3Var5 = wi3VarArr[i];
            wi3Var5.c = wi3Var5.a.getActionBar() != null ? wi3VarArr[i].a.getActionBar() : wi3VarArr[i].a.getSimpleActionBar();
            wi3 wi3Var6 = wi3VarArr[i];
            wi3Var6.addView(wi3Var6.b, l3f.c(-1.0f, -1));
            bm.E2(wi3VarArr[i].c);
            wi3 wi3Var7 = wi3VarArr[i];
            wi3Var7.addView(wi3Var7.c, l3f.c(-2.0f, -1));
            wi3VarArr[i].c.setVisibility(8);
            int i2 = 0;
            while (i2 < 2) {
                gg9 gg9Var = i2 == 0 ? wi3VarArr[i].d : wi3VarArr[i].e;
                if (gg9Var != null) {
                    gg9Var.setClipToPadding(false);
                    gg9Var.setOnScrollListener(new ok1(this, gg9Var.getOnScrollListener(), (byte) 3));
                }
                i2++;
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        vi3Var.addView(this.actionBar, l3f.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, ki6.M0(2131753676, null), null);
            this.e.a(1, ki6.M0(2131753675, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                wi3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        s0(false);
        this.x = this.e.getCurrentTabId() == this.e.getFirstTabId();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.C8));
        arrayList.add(new kzb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.D8));
        arrayList.add(new kzb(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.E8));
        arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (jzb) null, gyb.F8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.onFragmentDestroy();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.onResume();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onResume();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            om3 om3Var = this.a;
            if (om3Var != null && om3Var.fragmentView != null) {
                om3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity == null || contactsActivity.fragmentView == null) {
                return;
            }
            contactsActivity.onThemeColorsChanged();
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    public final void p0(TLRPC.User user) {
        if (oj7.K2(user)) {
            dk.t0(ki6.M0(2131751064, null), this);
        } else {
            oj7.s1(this.currentAccount).u(user.id);
            dk.t0(ki6.M0(2131743319, null), this);
        }
        finishFragment();
    }

    public final void q0(float f) {
        wi3[] wi3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < wi3VarArr.length; i++) {
            int i2 = (int) f;
            wi3VarArr[i].d.setPinnedSectionOffsetY(i2);
            zc9 zc9Var = wi3VarArr[i].e;
            if (zc9Var != null) {
                zc9Var.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void r0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131753678, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.V2(ki6.a0("AreYouSureBlockContact2", null, 2131754104, by2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(ki6.M0(2131753679, null), new l92((Object) this, (Object) user, (byte) 23));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                izb.X(textView, gyb.k7, null);
            }
        }
    }

    public final void s0(boolean z) {
        wi3[] wi3VarArr = this.f;
        for (int i = 0; i < wi3VarArr.length; i++) {
            wi3VarArr[i].d.H0();
            zc9 zc9Var = wi3VarArr[i].e;
            if (zc9Var != null) {
                zc9Var.H0();
            }
        }
        int i2 = 0;
        while (i2 < 2) {
            gg9 gg9Var = i2 == 0 ? wi3VarArr[z ? 1 : 0].d : wi3VarArr[z ? 1 : 0].e;
            if (gg9Var != null) {
                gg9Var.getAdapter();
                gg9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((qb6) gg9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
            i2++;
        }
    }
}
