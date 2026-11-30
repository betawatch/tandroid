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
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vg1 extends FrameLayout {
    public int E;
    public final tg1 F;
    public final l99 G;
    public boolean H;
    public final LinearLayout I;
    public final TLRPC.Chat J;
    public String K;
    public String L;
    public byte M;
    public byte N;
    public int O;
    public int P;
    public final long a;
    public final int b;
    public final k4b c;
    public TL_stories.TL_premium_boostsStatus d;
    public final kqb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public vg1(k4b k4bVar, long j, kqb kqbVar) {
        super(k4bVar.getParentActivity());
        int i = pdc.t0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.E = 0;
        tg1 tg1Var = new tg1(this);
        this.F = tg1Var;
        this.K = "";
        this.L = "";
        this.M = (byte) 5;
        this.N = (byte) 5;
        this.c = k4bVar;
        Activity parentActivity = k4bVar.getParentActivity();
        this.e = kqbVar;
        this.a = j;
        this.J = ce7.s1(i).M0(Long.valueOf(-j));
        l99 l99Var = new l99(parentActivity, null);
        this.G = l99Var;
        l99Var.setSections(true);
        l99Var.setCaptureSectionsDecoratorAllowed(true);
        l99Var.setLayoutManager(new a66());
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        l99Var.setItemAnimator(ic3Var);
        l99Var.setClipToPadding(false);
        l99Var.setOnItemClickListener(new rg1(this, parentActivity, j, kqbVar, k4bVar));
        addView(l99Var);
        ce7.s1(i).G0().a(j, new cf2(this, (byte) 14));
        l99Var.setAdapter(tg1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        m49 m49Var = new m49(context);
        m49Var.setAutoRepeat(true);
        m49Var.f(R.raw.statistic_preload, ep7.E1, ep7.E1, null);
        m49Var.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i2 = pqb.Fj;
        nrb.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(sc6.M0(2131748523, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = pqb.Gj;
        nrb.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(sc6.M0(2131748522, null));
        textView2.setGravity(1);
        this.I.addView(m49Var, que.t(ep7.E1, ep7.E1, 1, 0, 0, 0, 20));
        this.I.addView(textView, que.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, que.r(-2, -2, 1));
        addView(this.I, que.d(ep7.O3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        wza.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, sg1 sg1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = ce7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new fn0((Object) this, (Object) countDownLatch, (Object) sg1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, sg1 sg1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = ce7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new fn0((Object) this, (Object) countDownLatch, (Object) sg1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        byte b = 1;
        this.H = true;
        if (bool == null) {
            Utilities.e.c(new sg1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new sg1(this, b));
        } else {
            a(null, new sg1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new ug1(4, false));
            this.y.add(new ug1(1, sc6.M0(2131744544, null)));
            this.y.add(new ug1(0, false));
            this.y.add(new ug1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new ug1(12, sc6.M0(2131753309, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    ug1 ug1Var = new ug1(11, true);
                    ug1Var.e = prepaidGiveaway;
                    ug1Var.f = z2;
                    arrayList2.add(ug1Var);
                    i++;
                }
                this.y.add(new ug1(6, sc6.M0(2131753271, null)));
            }
            this.y.add(new ug1(13, sc6.M0(2131753591, null)));
            if (this.E == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new ug1(8, false));
                    this.y.add(new ug1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new ug1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.E));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new ug1(9, true));
                    } else {
                        arrayList3.add(new ug1(7, false));
                    }
                    this.y.add(new ug1(6, sc6.M0(fd2.V(this.J) ? 2131753590 : 2131753589, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new ug1(8, false));
                this.y.add(new ug1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new ug1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.E));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new ug1(9, true));
                } else {
                    arrayList4.add(new ug1(7, false));
                }
                this.y.add(new ug1(6, sc6.M0(fd2.V(this.J) ? 2131753590 : 2131753589, null)));
            }
            this.y.add(new ug1(1, sc6.M0(2131748660, null)));
            this.y.add(new ug1(3, this.d.boost_url));
            if (ce7.s1(this.b).l4.W1.f && fd2.N(this.J)) {
                this.y.add(new ug1(6, sc6.M0(fd2.V(this.J) ? 2131753254 : 2131753253, null)));
                this.y.add(new ug1(10, true));
                this.y.add(new ug1(6, sc6.M0(fd2.V(this.J) ? 2131753488 : 2131753487, null)));
            }
        }
        tg1 tg1Var = this.F;
        if (z) {
            tg1Var.E(arrayList, this.y);
        } else {
            tg1Var.f();
        }
    }
}
