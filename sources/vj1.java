// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_premium_getBoostsList;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vj1 extends FrameLayout {
    public int H;
    public final tj1 I;
    public final un9 J;
    public boolean K;
    public final LinearLayout L;
    public final TLRPC.Chat M;
    public String N;
    public String O;
    public byte P;
    public byte Q;
    public int R;
    public int S;
    public final long a;
    public final int b;
    public final mkb c;
    public TL_stories.TL_premium_boostsStatus d;
    public final z6c e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public vj1(mkb mkbVar, long j, z6c z6cVar) {
        super(mkbVar.getParentActivity());
        int i = yuc.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        tj1 tj1Var = new tj1(this);
        this.I = tj1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = mkbVar;
        Activity parentActivity = mkbVar.getParentActivity();
        this.e = z6cVar;
        this.a = j;
        this.M = cq7.w1(i).O0(Long.valueOf(-j));
        un9 un9Var = new un9(parentActivity, null);
        this.J = un9Var;
        un9Var.setSections(true);
        un9Var.setCaptureSectionsDecoratorAllowed(true);
        un9Var.setLayoutManager(new bi6());
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        un9Var.setItemAnimator(rh3Var);
        un9Var.setClipToPadding(false);
        un9Var.setOnItemClickListener(new rj1(this, parentActivity, j, z6cVar, mkbVar));
        addView(un9Var);
        cq7.w1(i).I0().a(j, new fj2(this, (byte) 13));
        un9Var.setAdapter(tj1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        yi9 yi9Var = new yi9(context);
        yi9Var.setAutoRepeat(true);
        yi9Var.f(R.raw.statistic_preload, v28.E1, v28.E1, null);
        yi9Var.d();
        TextView k = hd9.k(context, 1, 20.0f);
        k.setTypeface(cn.o());
        int i2 = d7c.xj;
        f8c.X(k, i2, null);
        k.setTag(Integer.valueOf(i2));
        k.setText(uo6.M0(2131748416, null));
        k.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        int i3 = d7c.yj;
        f8c.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(uo6.M0(2131748415, null));
        textView.setGravity(1);
        this.L.addView(yi9Var, eff.t(v28.E1, v28.E1, 1, 0, 0, 0, 20));
        this.L.addView(k, eff.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView, eff.r(-2, -2, 1));
        addView(this.L, eff.d(v28.P3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        zfb.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, sj1 sj1Var) {
        TLMethod_premium_getBoostsList tLMethod_premium_getBoostsList = new TLMethod_premium_getBoostsList();
        tLMethod_premium_getBoostsList.limit = this.Q;
        tLMethod_premium_getBoostsList.offset = this.N;
        int i = this.b;
        tLMethod_premium_getBoostsList.peer = cq7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_premium_getBoostsList, new dq0((Object) this, (Object) countDownLatch, (Object) sj1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, sj1 sj1Var) {
        TLMethod_premium_getBoostsList tLMethod_premium_getBoostsList = new TLMethod_premium_getBoostsList();
        tLMethod_premium_getBoostsList.limit = this.P;
        tLMethod_premium_getBoostsList.gifts = true;
        tLMethod_premium_getBoostsList.offset = this.O;
        int i = this.b;
        tLMethod_premium_getBoostsList.peer = cq7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_premium_getBoostsList, new dq0((Object) this, (Object) countDownLatch, (Object) sj1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        byte b = 1;
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new sj1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new sj1(this, b));
        } else {
            a(null, new sj1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new uj1(4, false));
            this.y.add(new uj1(1, uo6.M0(2131744348, null)));
            this.y.add(new uj1(0, false));
            this.y.add(new uj1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new uj1(12, uo6.M0(2131753279, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    uj1 uj1Var = new uj1(11, true);
                    uj1Var.e = prepaidGiveaway;
                    uj1Var.f = z2;
                    arrayList2.add(uj1Var);
                    i++;
                }
                this.y.add(new uj1(6, uo6.M0(2131753241, null)));
            }
            this.y.add(new uj1(13, uo6.M0(2131753561, null)));
            if (this.H == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new uj1(8, false));
                    this.y.add(new uj1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new uj1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.H));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new uj1(9, true));
                    } else {
                        arrayList3.add(new uj1(7, false));
                    }
                    this.y.add(new uj1(6, uo6.M0(fh2.V(this.M) ? 2131753560 : 2131753559, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new uj1(8, false));
                this.y.add(new uj1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new uj1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.H));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new uj1(9, true));
                } else {
                    arrayList4.add(new uj1(7, false));
                }
                this.y.add(new uj1(6, uo6.M0(fh2.V(this.M) ? 2131753560 : 2131753559, null)));
            }
            this.y.add(new uj1(1, uo6.M0(2131748553, null)));
            this.y.add(new uj1(3, this.d.boost_url));
            if (cq7.w1(this.b).r4.d2.f && fh2.N(this.M)) {
                this.y.add(new uj1(6, uo6.M0(fh2.V(this.M) ? 2131753224 : 2131753223, null)));
                this.y.add(new uj1(10, true));
                this.y.add(new uj1(6, uo6.M0(fh2.V(this.M) ? 2131753458 : 2131753457, null)));
            }
        }
        tj1 tj1Var = this.I;
        if (z) {
            tj1Var.E(arrayList, this.y);
        } else {
            tj1Var.f();
        }
    }
}
