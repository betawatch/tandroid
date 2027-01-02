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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wp0 extends i45 implements fq7 {
    public final long V;
    public final int W;
    public usd X;
    public ph1 Y;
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
    public final d83 j0;
    public boolean k0;
    public LinearLayout l0;
    public final jlb m0;
    public String n0;
    public String o0;
    public byte p0;
    public byte q0;
    public int r0;
    public int s0;

    public wp0(long j) {
        int i = yhf.w0;
        this.W = i;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = 0;
        this.j0 = new d83(this, (byte) 2);
        this.n0 = "";
        this.o0 = "";
        this.p0 = (byte) 5;
        this.q0 = (byte) 5;
        this.V = j;
        this.m0 = rd7.w1(i).O0(Long.valueOf(-j));
    }

    public final void M0(Context context, View view, int i) {
        if (view instanceof i05) {
            i05 i05Var = (i05) view;
            yfb boost = i05Var.getBoost();
            boolean z = boost.giveaway;
            if (!z || boost.stars <= 0) {
                boolean z2 = boost.gift;
                if (((z2 || z) && boost.user_id >= 0) || boost.unclaimed) {
                    gqd gqdVar = new gqd();
                    gqdVar.giveaway_msg_id = boost.giveaway_msg_id;
                    gqdVar.to_id = boost.user_id;
                    gqdVar.from_id = rd7.w1(yhf.w0).C1(-this.m0.id);
                    int i2 = boost.date;
                    gqdVar.date = i2;
                    gqdVar.via_giveaway = boost.giveaway;
                    int i3 = boost.expires - i2;
                    gqdVar.days = i3 / 86400;
                    gqdVar.months = (i3 / 30) / 86400;
                    if (boost.unclaimed) {
                        gqdVar.to_id = -1L;
                        gqdVar.flags = -1;
                    } else {
                        gqdVar.boost = boost;
                    }
                    new fx4(this, gqdVar, boost.used_gift_slug).show();
                } else if (z && boost.user_id == -1) {
                    e31 e31Var = new e31(getParentActivity(), getResourceProvider());
                    e31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                    e31Var.b.setText(md6.M0(2131753258, null));
                    e31Var.b.setSingleLine(false);
                    e31Var.b.setMaxLines(2);
                    w31.g(this, e31Var, 2750).j();
                } else if (!z2 && !z) {
                    presentFragment(ProfileActivity.m3(i05Var.getDialogId()));
                }
            } else {
                oxa.q1(context, this.W, this.V, boost, getResourceProvider());
            }
        }
        boolean z3 = view instanceof wre;
        long j = this.V;
        if (z3) {
            ro0.z0(this, this.resourceProvider, j, null);
        }
        if (view instanceof k05) {
            ro0.z0(this, this.resourceProvider, j, ((k05) view).getPrepaidGiveaway());
        }
        if (((vp0) this.g0.get(i)).a == 9) {
            P0(Boolean.valueOf(this.h0 == 1));
        }
    }

    public final void N0(CountDownLatch countDownLatch, pp0 pp0Var) {
        mle mleVar = new mle();
        mleVar.limit = this.q0;
        mleVar.offset = this.n0;
        int i = this.W;
        mleVar.peer = rd7.w1(i).n1(this.V);
        ConnectionsManager.getInstance(i).sendRequest(mleVar, new to0((Object) this, (Object) countDownLatch, (Object) pp0Var, (byte) 4), 2);
    }

    public final void O0(CountDownLatch countDownLatch, pp0 pp0Var) {
        mle mleVar = new mle();
        mleVar.limit = this.p0;
        mleVar.gifts = true;
        mleVar.offset = this.o0;
        int i = this.W;
        mleVar.peer = rd7.w1(i).n1(this.V);
        ConnectionsManager.getInstance(i).sendRequest(mleVar, new to0((Object) this, (Object) countDownLatch, (Object) pp0Var, (byte) 5), 2);
    }

    public final void P0(Boolean bool) {
        if (this.k0) {
            return;
        }
        byte b = 1;
        this.k0 = true;
        if (bool == null) {
            Utilities.e.b(new pp0(this, b));
        } else if (bool.booleanValue()) {
            O0(null, new pp0(this, (byte) 2));
        } else {
            N0(null, new pp0(this, (byte) 3));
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
            limitPreviewView.setDarkGradientProvider(new tf0(this, (byte) 10));
        }
        if (this.i0.getParent() != null) {
            ((ViewGroup) this.i0.getParent()).removeView(this.i0);
        }
        usd usdVar = this.X;
        if (usdVar != null) {
            this.i0.h(usdVar, false);
            if (z) {
                this.i0.setAlpha(0.0f);
                this.i0.animate().alpha(1.0f).start();
            }
        }
        jlb jlbVar = this.m0;
        String M0 = md6.M0(lc2.V(jlbVar) ? 2131753544 : 2131753542, null);
        SpannableStringBuilder X2 = pm.X2(md6.M0(lc2.V(jlbVar) ? 2131753543 : 2131753541, null));
        c6 c6Var = new c6(getParentActivity(), (byte) 3);
        c6Var.addView(this.X != null ? this.i0 : new View(c6Var.getContext()), f2i.d(-1, this.X != null ? -2.0f : 110.0f, 0, 8.0f, 46.0f, 8.0f, 33.0f));
        r0(M0, X2, c6Var, new ke(this, getParentActivity()));
    }

    public final void R0(boolean z) {
        ArrayList arrayList = new ArrayList(this.g0);
        this.g0.clear();
        this.g0.add(new vp0(14, false));
        if (this.X != null) {
            this.g0.add(new vp0(16, md6.M0(2131744303, null)));
            this.g0.add(new vp0(0, false));
            this.g0.add(new vp0(2, false));
            if (this.X.prepaid_giveaways.size() > 0) {
                this.g0.add(new vp0(12, md6.M0(2131753279, null)));
                int i = 0;
                while (i < this.X.prepaid_giveaways.size()) {
                    dpc dpcVar = this.X.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.g0;
                    boolean z2 = i == this.X.prepaid_giveaways.size() - 1;
                    vp0 vp0Var = new vp0(11, true);
                    vp0Var.e = dpcVar;
                    vp0Var.f = z2;
                    arrayList2.add(vp0Var);
                    i++;
                }
                this.g0.add(new vp0(6, md6.M0(2131753241, null)));
            }
            this.g0.add(new vp0(13, md6.M0(2131753561, null)));
            if (this.h0 == 0) {
                if (this.a0.isEmpty()) {
                    this.g0.add(new vp0(8, false));
                    this.g0.add(new vp0(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.a0.size()) {
                        this.g0.add(new vp0((yfb) this.a0.get(i2), i2 == this.a0.size() - 1 && !this.c0, this.h0));
                        i2++;
                    }
                    boolean z3 = this.c0;
                    ArrayList arrayList3 = this.g0;
                    if (z3) {
                        arrayList3.add(new vp0(9, true));
                    } else {
                        arrayList3.add(new vp0(7, false));
                    }
                    this.g0.add(new vp0(6, md6.M0(lc2.V(this.m0) ? 2131753560 : 2131753559, null)));
                }
            } else if (this.b0.isEmpty()) {
                this.g0.add(new vp0(8, false));
                this.g0.add(new vp0(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.b0.size()) {
                    this.g0.add(new vp0((yfb) this.b0.get(i3), i3 == this.b0.size() - 1 && !this.e0, this.h0));
                    i3++;
                }
                boolean z4 = this.e0;
                ArrayList arrayList4 = this.g0;
                if (z4) {
                    arrayList4.add(new vp0(9, true));
                } else {
                    arrayList4.add(new vp0(7, false));
                }
                this.g0.add(new vp0(6, md6.M0(lc2.V(this.m0) ? 2131753560 : 2131753559, null)));
            }
            this.g0.add(new vp0(1, md6.M0(2131748550, null)));
            this.g0.add(new vp0(3, this.X.boost_url));
            if (rd7.w1(this.W).r4.g2.f && lc2.N(this.m0)) {
                this.g0.add(new vp0(6, md6.M0(lc2.V(this.m0) ? 2131753224 : 2131753223, null)));
                this.g0.add(new vp0(10, true));
                this.g0.add(new vp0(6, md6.M0(lc2.V(this.m0) ? 2131753458 : 2131753457, null)));
            } else {
                this.g0.add(new vp0(6, ""));
            }
            this.g0.add(new vp0(15, false));
        }
        d83 d83Var = this.j0;
        if (z) {
            d83Var.E(arrayList, this.g0);
        } else {
            d83Var.f();
        }
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        Q0(false);
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        this.c.setItemAnimator(wb3Var);
        this.c.setOnItemClickListener(new k0(this, context, (byte) 2));
        Activity parentActivity = getParentActivity();
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.l0 = linearLayout;
        byte b = 1;
        linearLayout.setOrientation(1);
        this.l0.addView(new sp0(parentActivity), f2i.t(100, 100, 17, 0, jq7.E1, 0, 0));
        ((ViewGroup) this.fragmentView).addView(this.l0, f2i.e(-1, -2, 17));
        this.l0.setAlpha(0.0f);
        usd usdVar = this.X;
        LinearLayout linearLayout2 = this.l0;
        if (usdVar == null) {
            linearLayout2.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
            getMessagesController().I0().B(this.V, new qp0(this, b));
        } else {
            linearLayout2.setVisibility(8);
            P0(null);
        }
        R0(false);
        return createView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.Y2) {
            if (i == jq7.v3) {
                if (this.V == ((Long) objArr[2]).longValue()) {
                    this.X = (usd) objArr[0];
                    this.Y = (ph1) objArr[1];
                    return;
                }
                return;
            }
            return;
        }
        jlb jlbVar = (jlb) objArr[0];
        boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
        List fragmentStack = getParentLayout().getFragmentStack();
        e eVar = fragmentStack.size() >= 2 ? (e) op1.n(2, fragmentStack) : null;
        if (eVar instanceof b92) {
            ((ActionBarLayout) getParentLayout()).c0(eVar, false);
        }
        List fragmentStack2 = getParentLayout().getFragmentStack();
        e eVar2 = fragmentStack2.size() >= 2 ? (e) op1.n(2, fragmentStack2) : null;
        if (!booleanValue) {
            finishFragment();
            if ((eVar2 instanceof ProfileActivity) || (eVar2 instanceof ku1)) {
                q3h.f(eVar2, jlbVar, false);
                return;
            }
            return;
        }
        e eVar3 = fragmentStack2.size() >= 3 ? (e) op1.n(3, fragmentStack2) : null;
        if (eVar2 instanceof ProfileActivity) {
            ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
        }
        finishFragment();
        if (eVar3 instanceof ku1) {
            q3h.f(eVar3, jlbVar, true);
        }
        if (eVar2 instanceof ku1) {
            q3h.f(eVar2, jlbVar, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.Y2);
        getNotificationCenter().b(this, jq7.v3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.Y2);
        getNotificationCenter().n(this, jq7.v3);
        super.onFragmentDestroy();
    }

    @Override // i45
    public final d89 s0() {
        return this.j0;
    }
}
