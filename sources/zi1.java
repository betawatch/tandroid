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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zi1 extends FrameLayout {
    public int H;
    public final xi1 I;
    public final bn9 J;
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
    public final njb c;
    public TL_stories.TL_premium_boostsStatus d;
    public final f6c e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public zi1(njb njbVar, long j, f6c f6cVar) {
        super(njbVar.getParentActivity());
        int i = ztc.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        xi1 xi1Var = new xi1(this);
        this.I = xi1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = njbVar;
        Activity parentActivity = njbVar.getParentActivity();
        this.e = f6cVar;
        this.a = j;
        this.M = ep7.s1(i).M0(Long.valueOf(-j));
        bn9 bn9Var = new bn9(parentActivity, null);
        this.J = bn9Var;
        bn9Var.setSections(true);
        bn9Var.setCaptureSectionsDecoratorAllowed(true);
        bn9Var.setLayoutManager(new ug6());
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        bn9Var.setItemAnimator(pg3Var);
        bn9Var.setClipToPadding(false);
        bn9Var.setOnItemClickListener(new vi1(this, parentActivity, j, f6cVar, njbVar));
        addView(bn9Var);
        ep7.s1(i).G0().a(j, new di2(this, (byte) 13));
        bn9Var.setAdapter(xi1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        ei9 ei9Var = new ei9(context);
        ei9Var.setAutoRepeat(true);
        ei9Var.f(R.raw.statistic_preload, v18.E1, v18.E1, null);
        ei9Var.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        int i2 = j6c.xj;
        m7c.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(on6.M0(2131748459, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = j6c.yj;
        m7c.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(on6.M0(2131748458, null));
        textView2.setGravity(1);
        this.L.addView(ei9Var, zdf.t(v18.E1, v18.E1, 1, 0, 0, 0, 20));
        this.L.addView(textView, zdf.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView2, zdf.r(-2, -2, 1));
        addView(this.L, zdf.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        afb.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, wi1 wi1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.Q;
        tL_premium_getBoostsList.offset = this.N;
        int i = this.b;
        tL_premium_getBoostsList.peer = ep7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new ep0((Object) this, (Object) countDownLatch, (Object) wi1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, wi1 wi1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.P;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.O;
        int i = this.b;
        tL_premium_getBoostsList.peer = ep7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new ep0((Object) this, (Object) countDownLatch, (Object) wi1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        byte b = 1;
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new wi1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new wi1(this, b));
        } else {
            a(null, new wi1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new yi1(4, false));
            this.y.add(new yi1(1, on6.M0(2131744419, null)));
            this.y.add(new yi1(0, false));
            this.y.add(new yi1(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new yi1(12, on6.M0(2131753311, null)));
                int i = 0;
                while (i < this.d.prepaid_giveaways.size()) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i);
                    ArrayList arrayList2 = this.y;
                    boolean z2 = i == this.d.prepaid_giveaways.size() - 1;
                    yi1 yi1Var = new yi1(11, true);
                    yi1Var.e = prepaidGiveaway;
                    yi1Var.f = z2;
                    arrayList2.add(yi1Var);
                    i++;
                }
                this.y.add(new yi1(6, on6.M0(2131753273, null)));
            }
            this.y.add(new yi1(13, on6.M0(2131753593, null)));
            if (this.H == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new yi1(8, false));
                    this.y.add(new yi1(2, false));
                } else {
                    int i2 = 0;
                    while (i2 < this.h.size()) {
                        this.y.add(new yi1((TL_stories.Boost) this.h.get(i2), i2 == this.h.size() - 1 && !this.r, this.H));
                        i2++;
                    }
                    boolean z3 = this.r;
                    ArrayList arrayList3 = this.y;
                    if (z3) {
                        arrayList3.add(new yi1(9, true));
                    } else {
                        arrayList3.add(new yi1(7, false));
                    }
                    this.y.add(new yi1(6, on6.M0(dg2.V(this.M) ? 2131753592 : 2131753591, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new yi1(8, false));
                this.y.add(new yi1(2, false));
            } else {
                int i3 = 0;
                while (i3 < this.n.size()) {
                    this.y.add(new yi1((TL_stories.Boost) this.n.get(i3), i3 == this.n.size() - 1 && !this.w, this.H));
                    i3++;
                }
                boolean z4 = this.w;
                ArrayList arrayList4 = this.y;
                if (z4) {
                    arrayList4.add(new yi1(9, true));
                } else {
                    arrayList4.add(new yi1(7, false));
                }
                this.y.add(new yi1(6, on6.M0(dg2.V(this.M) ? 2131753592 : 2131753591, null)));
            }
            this.y.add(new yi1(1, on6.M0(2131748596, null)));
            this.y.add(new yi1(3, this.d.boost_url));
            if (ep7.s1(this.b).q4.Y1.f && dg2.N(this.M)) {
                this.y.add(new yi1(6, on6.M0(dg2.V(this.M) ? 2131753256 : 2131753255, null)));
                this.y.add(new yi1(10, true));
                this.y.add(new yi1(6, on6.M0(dg2.V(this.M) ? 2131753490 : 2131753489, null)));
            }
        }
        xi1 xi1Var = this.I;
        if (z) {
            xi1Var.E(arrayList, this.y);
        } else {
            xi1Var.f();
        }
    }
}
