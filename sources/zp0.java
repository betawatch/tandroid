// default package

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zp0 extends e65 implements ss7 {
    public final long V;
    public final int W;
    public osd X;
    public vh1 Y;
    public ScrollSlidingTextTabStrip Z;
    public final ArrayList a0;
    public final ArrayList b0;
    public boolean c0;
    public int d0;
    public boolean e0;
    public int f0;
    public final ArrayList g0;
    public int h0;
    public LimitPreviewView i0;
    public final i93 j0;
    public boolean k0;
    public LinearLayout l0;
    public final iqb m0;
    public String n0;
    public String o0;
    public byte p0;
    public byte q0;
    public int r0;
    public int s0;

    public zp0(long j) {
        int i = zhf.w0;
        this.W = i;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = 0;
        this.j0 = new i93(this, (byte) 2);
        this.n0 = "";
        this.o0 = "";
        this.p0 = (byte) 5;
        this.q0 = (byte) 5;
        this.V = j;
        this.m0 = gg7.w1(i).O0(Long.valueOf(-j));
    }

    public final void M0(Context context, View view, int i) {
        if (view instanceof e25) {
            e25 e25Var = (e25) view;
            glb boost = e25Var.getBoost();
            boolean z = boost.giveaway;
            if (!z || boost.stars <= 0) {
                boolean z2 = boost.gift;
                if (((z2 || z) && boost.user_id >= 0) || boost.unclaimed) {
                    bqd bqdVar = new bqd();
                    bqdVar.giveaway_msg_id = boost.giveaway_msg_id;
                    bqdVar.to_id = boost.user_id;
                    bqdVar.from_id = gg7.w1(zhf.w0).C1(-this.m0.id);
                    int i2 = boost.date;
                    bqdVar.date = i2;
                    bqdVar.via_giveaway = boost.giveaway;
                    int i3 = boost.expires - i2;
                    bqdVar.days = i3 / 86400;
                    bqdVar.months = (i3 / 30) / 86400;
                    if (boost.unclaimed) {
                        bqdVar.to_id = -1L;
                        bqdVar.flags = -1;
                    } else {
                        bqdVar.boost = boost;
                    }
                    new az4(this, bqdVar, boost.used_gift_slug).show();
                } else if (z && boost.user_id == -1) {
                    j31 j31Var = new j31(getParentActivity(), getResourceProvider());
                    j31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                    j31Var.b.setText(rf6.M0(2131753258, null));
                    j31Var.b.setSingleLine(false);
                    j31Var.b.setMaxLines(2);
                    c41.g(this, j31Var, 2750).j();
                } else if (!z2 && !z) {
                    presentFragment(ProfileActivity.m3(e25Var.getDialogId()));
                }
            } else {
                n2b.q1(context, this.W, this.V, boost, getResourceProvider());
            }
        }
        boolean z3 = view instanceof rre;
        long j = this.V;
        if (z3) {
            uo0.y0(this, this.resourceProvider, j, null);
        }
        if (view instanceof g25) {
            uo0.y0(this, this.resourceProvider, j, ((g25) view).getPrepaidGiveaway());
        }
        if (((yp0) this.g0.get(i)).a == 9) {
            P0(Boolean.valueOf(this.h0 == 1));
        }
    }

    public final void N0(CountDownLatch countDownLatch, sp0 sp0Var) {
        ele eleVar = new ele();
        eleVar.limit = this.q0;
        eleVar.offset = this.n0;
        int i = this.W;
        eleVar.peer = gg7.w1(i).n1(this.V);
        ConnectionsManager.getInstance(i).sendRequest(eleVar, new wo0((Object) this, (Object) countDownLatch, (Object) sp0Var, (byte) 4), 2);
    }

    public final void O0(CountDownLatch countDownLatch, sp0 sp0Var) {
        ele eleVar = new ele();
        eleVar.limit = this.p0;
        eleVar.gifts = true;
        eleVar.offset = this.o0;
        int i = this.W;
        eleVar.peer = gg7.w1(i).n1(this.V);
        ConnectionsManager.getInstance(i).sendRequest(eleVar, new wo0((Object) this, (Object) countDownLatch, (Object) sp0Var, (byte) 5), 2);
    }

    public final void P0(Boolean bool) {
        if (this.k0) {
            return;
        }
        byte b = 1;
        this.k0 = true;
        if (bool == null) {
            Utilities.e.b(new sp0(this, b));
        } else if (bool.booleanValue()) {
            O0(null, new sp0(this, (byte) 2));
        } else {
            N0(null, new sp0(this, (byte) 3));
        }
    }

    public final void Q0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        if (this.i0 == null) {
            LimitPreviewView limitPreviewView = new LimitPreviewView(getParentActivity(), R.drawable.filled_limit_boost, 0, 0, this.resourceProvider);
            this.i0 = limitPreviewView;
            limitPreviewView.g0 = true;
            limitPreviewView.setDarkGradientProvider(new uf0(this, (byte) 10));
        }
        if (this.i0.getParent() != null) {
            ((ViewGroup) this.i0.getParent()).removeView(this.i0);
        }
        osd osdVar = this.X;
        if (osdVar != null) {
            this.i0.h(osdVar, false);
            if (z) {
                this.i0.setAlpha(0.0f);
                this.i0.animate().alpha(1.0f).start();
            }
        }
        iqb iqbVar = this.m0;
        String M0 = rf6.M0(gd2.V(iqbVar) ? 2131753544 : 2131753542, null);
        SpannableStringBuilder X2 = pm.X2(rf6.M0(gd2.V(iqbVar) ? 2131753543 : 2131753541, null));
        c6 c6Var = new c6(getParentActivity(), (byte) 3);
        c6Var.addView(this.X != null ? this.i0 : new View(c6Var.getContext()), g2i.d(-1, this.X != null ? -2.0f : 110.0f, 0, 8.0f, 46.0f, 8.0f, 33.0f));
        q0(M0, X2, c6Var, new ke(this, getParentActivity()));
    }

    public final void R0(boolean z) {
        ArrayList arrayList = new ArrayList(this.g0);
        this.g0.clear();
        this.g0.add(new yp0(14, false));
        if (this.X != null) {
            this.g0.add(new yp0(16, rf6.M0(2131744313, null)));
            this.g0.add(new yp0(0, false));
            this.g0.add(new yp0(2, false));
            if (this.X.prepaid_giveaways.size() > 0) {
                this.g0.add(new yp0(12, rf6.M0(2131753279, null)));
                int i = 0;
                while (i < this.X.prepaid_giveaways.size()) {
                    upc upcVar = this.X.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.g0;
                    boolean z2 = i == this.X.prepaid_giveaways.size() - 1;
                    yp0 yp0Var = new yp0(11, true);
                    yp0Var.e = upcVar;
                    yp0Var.f = z2;
                    arrayList2.add(yp0Var);
                    i++;
                }
                this.g0.add(new yp0(6, rf6.M0(2131753241, null)));
            }
            this.g0.add(new yp0(13, rf6.M0(2131753561, null)));
            if (this.h0 == 0) {
                if (this.a0.isEmpty()) {
                    this.g0.add(new yp0(8, false));
                    this.g0.add(new yp0(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.a0.size()) {
                        this.g0.add(new yp0((glb) this.a0.get(i2), i2 == this.a0.size() - 1 && !this.c0, this.h0));
                        i2++;
                    }
                    boolean z3 = this.c0;
                    ArrayList arrayList3 = this.g0;
                    if (z3) {
                        arrayList3.add(new yp0(9, true));
                    } else {
                        arrayList3.add(new yp0(7, false));
                    }
                    this.g0.add(new yp0(6, rf6.M0(gd2.V(this.m0) ? 2131753560 : 2131753559, null)));
                }
            } else if (this.b0.isEmpty()) {
                this.g0.add(new yp0(8, false));
                this.g0.add(new yp0(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.b0.size()) {
                    this.g0.add(new yp0((glb) this.b0.get(i3), i3 == this.b0.size() - 1 && !this.e0, this.h0));
                    i3++;
                }
                boolean z4 = this.e0;
                ArrayList arrayList4 = this.g0;
                if (z4) {
                    arrayList4.add(new yp0(9, true));
                } else {
                    arrayList4.add(new yp0(7, false));
                }
                this.g0.add(new yp0(6, rf6.M0(gd2.V(this.m0) ? 2131753560 : 2131753559, null)));
            }
            this.g0.add(new yp0(1, rf6.M0(2131748550, null)));
            this.g0.add(new yp0(3, this.X.boost_url));
            if (gg7.w1(this.W).r4.g2.f && gd2.N(this.m0)) {
                this.g0.add(new yp0(6, rf6.M0(gd2.V(this.m0) ? 2131753224 : 2131753223, null)));
                this.g0.add(new yp0(10, true));
                this.g0.add(new yp0(6, rf6.M0(gd2.V(this.m0) ? 2131753458 : 2131753457, null)));
            } else {
                this.g0.add(new yp0(6, ""));
            }
            this.g0.add(new yp0(15, false));
        }
        i93 i93Var = this.j0;
        if (z) {
            i93Var.E(arrayList, this.g0);
        } else {
            i93Var.f();
        }
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        Q0(false);
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        this.c.setItemAnimator(ad3Var);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 2));
        Activity parentActivity = getParentActivity();
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.l0 = linearLayout;
        byte b = 1;
        linearLayout.setOrientation(1);
        this.l0.addView(new vp0(parentActivity), g2i.t(100, 100, 17, 0, ws7.E1, 0, 0));
        ((ViewGroup) this.fragmentView).addView(this.l0, g2i.e(-1, -2, 17));
        this.l0.setAlpha(0.0f);
        osd osdVar = this.X;
        LinearLayout linearLayout2 = this.l0;
        if (osdVar == null) {
            linearLayout2.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
            getMessagesController().I0().j(this.V, new tp0(this, b));
        } else {
            linearLayout2.setVisibility(8);
            P0(null);
        }
        R0(false);
        return createView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.Y2) {
            if (i == ws7.v3) {
                if (this.V == ((Long) objArr[2]).longValue()) {
                    this.X = (osd) objArr[0];
                    this.Y = (vh1) objArr[1];
                    return;
                }
                return;
            }
            return;
        }
        iqb iqbVar = (iqb) objArr[0];
        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
        List fragmentStack = getParentLayout().getFragmentStack();
        e eVar = fragmentStack.size() >= 2 ? (e) vp1.n(2, fragmentStack) : null;
        if (eVar instanceof u92) {
            ((ActionBarLayout) getParentLayout()).c0(eVar, false);
        }
        List fragmentStack2 = getParentLayout().getFragmentStack();
        e eVar2 = fragmentStack2.size() >= 2 ? (e) vp1.n(2, fragmentStack2) : null;
        if (!booleanValue) {
            finishFragment();
            if ((eVar2 instanceof ProfileActivity) || (eVar2 instanceof wu1)) {
                x3h.f(eVar2, iqbVar, false);
                return;
            }
            return;
        }
        e eVar3 = fragmentStack2.size() >= 3 ? (e) vp1.n(3, fragmentStack2) : null;
        if (eVar2 instanceof ProfileActivity) {
            ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
        }
        finishFragment();
        if (eVar3 instanceof wu1) {
            x3h.f(eVar3, iqbVar, true);
        }
        if (eVar2 instanceof wu1) {
            x3h.f(eVar2, iqbVar, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.Y2);
        getNotificationCenter().b(this, ws7.v3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.Y2);
        getNotificationCenter().n(this, ws7.v3);
        super.onFragmentDestroy();
    }

    @Override // e65
    public final vb9 r0() {
        return this.j0;
    }
}
