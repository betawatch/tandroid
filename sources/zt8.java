// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_checkSearchPostsFlood;
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zt8 extends FrameLayout {
    public final u1 E;
    public final mf0 F;
    public final TextView G;
    public final TextView H;
    public final l61 I;
    public final TextView J;
    public boolean K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public gp2 S;
    public gp2 T;
    public ml U;
    public final gp2[] V;
    public final wt8 W;
    public final e a;
    public final int b;
    public final pmc c;
    public TLRPC.SearchPostsFlood d;
    public final ArrayList e;
    public int f;
    public boolean h;
    public final ArrayList n;
    public int r;
    public boolean s;
    public boolean w;
    public String x;
    public final FrameLayout y;

    public zt8(Activity activity, e eVar) {
        super(activity);
        this.e = new ArrayList();
        this.n = new ArrayList();
        this.L = -1;
        this.M = 0;
        this.P = -1;
        this.V = new gp2[1];
        this.W = new wt8(this, (byte) 1);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        pmc pmcVar = new pmc(activity, currentAccount, 0, false, new ys8(this, (byte) 3), new e78(this, (byte) 16), null, null);
        this.c = pmcVar;
        pmcVar.l(new lk1(this, eVar, (byte) 7));
        addView(pmcVar, o6f.e(-1, -1, xw7.D1));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.y = frameLayout;
        u1 u1Var = new u1((byte) 7, activity, false);
        this.E = u1Var;
        u1Var.setOrientation(1);
        frameLayout.addView(u1Var, o6f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        mf0 mf0Var = new mf0(activity);
        this.F = mf0Var;
        mf0Var.setVisibility(8);
        u1Var.addView(mf0Var, o6f.t(xw7.N1, xw7.N1, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        this.G = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setSingleLine(false);
        textView.setMaxLines(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        u1Var.addView(textView, o6f.r(-2, -2, 1));
        TextView textView2 = new TextView(activity);
        this.H = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setSingleLine(false);
        textView2.setMaxLines(4);
        textView2.setEllipsize(truncateAt);
        u1Var.addView(textView2, o6f.t(-2, -2, 1, 0, 9, 0, 0));
        l61 l61Var = new l61(null, activity, true);
        l61Var.setRoundRadius(24);
        this.I = l61Var;
        u1Var.addView(l61Var, o6f.t(-1, 44, 7, 0, 19, 0, 0));
        TextView textView3 = new TextView(activity);
        this.J = textView3;
        textView3.setTextSize(1, 12.0f);
        textView3.setGravity(17);
        u1Var.addView(textView3, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        addView(frameLayout, o6f.e(-1, -1, xw7.D1));
        pmcVar.setHideIfEmpty(false);
        pmcVar.setEmptyView(frameLayout);
        pmcVar.X1 = true;
        pmcVar.Y1 = false;
        c();
        d();
    }

    public final void a(boolean z) {
        long j;
        TLRPC.SearchPostsFlood searchPostsFlood;
        if (this.w) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        if (isEmpty) {
            if (this.h) {
                return;
            }
        } else if (this.s || this.d == null) {
            return;
        }
        this.w = true;
        int i = this.b;
        pk7 u1 = pk7.u1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
        String str = this.x;
        if (str == null) {
            str = "";
        }
        tLMethod_channels_searchPosts.query = str;
        tLMethod_channels_searchPosts.limit = 30;
        if (isEmpty) {
            ArrayList arrayList = this.e;
            if (arrayList.isEmpty()) {
                tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                fc7 fc7Var = (fc7) o40.h(1, arrayList);
                tLMethod_channels_searchPosts.offset_rate = this.f;
                tLMethod_channels_searchPosts.offset_id = fc7Var.P1();
                tLMethod_channels_searchPosts.offset_peer = u1.o1(fc7Var.k.peer_id);
            }
        } else {
            ArrayList arrayList2 = this.n;
            if (arrayList2.isEmpty()) {
                tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                fc7 fc7Var2 = (fc7) o40.h(1, arrayList2);
                tLMethod_channels_searchPosts.offset_rate = this.r;
                tLMethod_channels_searchPosts.offset_id = fc7Var2.P1();
                tLMethod_channels_searchPosts.offset_peer = u1.o1(fc7Var2.k.peer_id);
            }
        }
        if (!z || (searchPostsFlood = this.d) == null) {
            j = 0;
        } else {
            tLMethod_channels_searchPosts.flags |= 4;
            j = searchPostsFlood.stars_amount;
            tLMethod_channels_searchPosts.allow_paid_stars = j;
        }
        this.L = connectionsManager.sendRequest(tLMethod_channels_searchPosts, new m20(this, u1, isEmpty, tLMethod_channels_searchPosts, z, j, connectionsManager), 1024);
        d();
        this.c.g3.O(true);
    }

    public final void b(String str) {
        int i = this.P;
        int i2 = this.b;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.P, true);
            this.P = -1;
        }
        if (!this.N) {
            this.O = this.R && !(this.n.isEmpty() && this.s);
        }
        this.N = true;
        TLMethod_channels_checkSearchPostsFlood tLMethod_channels_checkSearchPostsFlood = new TLMethod_channels_checkSearchPostsFlood();
        if (!TextUtils.isEmpty(str)) {
            tLMethod_channels_checkSearchPostsFlood.query = str;
        }
        this.P = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_channels_checkSearchPostsFlood, new ef5(this, (byte) 17));
    }

    public final void c() {
        this.y.setBackgroundColor(p0c.v0(null, p0c.X5, false));
        this.G.setTextColor(p0c.v0(null, p0c.A6, false));
        int i = p0c.s6;
        this.J.setTextColor(p0c.v0(null, i, false));
        this.H.setTextColor(p0c.v0(null, i, false));
        pmc pmcVar = this.c;
        pmcVar.setAdapter(null);
        pmcVar.setAdapter(pmcVar.g3);
        if (this.U != null) {
            this.U = null;
            d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        TLRPC.SearchPostsFlood searchPostsFlood;
        wt8 wt8Var = this.W;
        bm.r(wt8Var);
        int i = this.b;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        boolean p = znc.h(i).p();
        TextView textView = this.H;
        TextView textView2 = this.G;
        mf0 mf0Var = this.F;
        TextView textView3 = this.J;
        final byte b = 1;
        final byte b2 = 0;
        Object[] objArr = 0;
        l61 l61Var = this.I;
        if (!p) {
            mf0Var.setVisibility(8);
            textView2.setText(wi6.M0(2131745303, null));
            textView.setText(wi6.M0(2131745304, null));
            l61Var.setVisibility(0);
            l61Var.i(wi6.M0(2131745318, null), true, true);
            l61Var.g(null, true);
            l61Var.setOnClickListener(new View.OnClickListener(this) { // from class: xt8
                public final /* synthetic */ zt8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    zt8 zt8Var = this.b;
                    switch (b3) {
                        case 0:
                            zt8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            zt8Var.I.setLoading(true);
                            zt8Var.a(true);
                            break;
                        default:
                            zt8Var.I.setLoading(true);
                            zt8Var.a(false);
                            break;
                    }
                }
            });
            textView3.setVisibility(0);
            textView3.setText(wi6.M0(2131745305, null));
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.x);
        ArrayList arrayList = this.n;
        if (!isEmpty && arrayList.isEmpty() && this.s) {
            if (mf0Var.getImageReceiver().T == null) {
                mf0Var.setImageDrawable(new cd9(R.raw.utyan_empty, bm.M(130.0f), bm.M(130.0f)));
            }
            mf0Var.setVisibility(0);
            textView2.setText(wi6.M0(2131745307, null));
            textView.setText(wi6.a0(null, null, 2131745306, TextUtils.ellipsize(this.x, textView.getPaint(), bm.M(100.0f), TextUtils.TruncateAt.END)));
            l61Var.setVisibility(8);
            textView3.setVisibility(8);
            return;
        }
        final byte b3 = 2;
        if (!TextUtils.isEmpty(this.x) && (searchPostsFlood = this.d) != null && (searchPostsFlood.flags & 2) != 0 && currentTime < searchPostsFlood.wait_till) {
            mf0Var.setVisibility(8);
            textView2.setText(wi6.M0(2131745311, null));
            textView.setText(wi6.H(',', "SearchPostsLimitReachedText", this.d.total_daily));
            int i2 = this.d.wait_till - currentTime;
            int i3 = i2 / 3600;
            int i4 = i2 - (i3 * 3600);
            int i5 = i4 / 60;
            int i6 = i4 - (i5 * 60);
            l61Var.setVisibility(0);
            l61Var.i(fbb.V0(wi6.H(',', "SearchPostsButtonPay", (int) this.d.stars_amount), 1.13f, this.V), true, true);
            StringBuilder sb = new StringBuilder(i3 > 0 ? xr1.q(i3, ":") : "");
            sb.append(i5 < 10 ? nu9.k(i5, "0") : Integer.valueOf(i5));
            sb.append(":");
            sb.append(i6 < 10 ? nu9.k(i6, "0") : Integer.valueOf(i6));
            l61Var.g(wi6.a0(null, null, 2131745317, sb.toString()), true);
            l61Var.e.r(false, true);
            l61Var.setOnClickListener(new View.OnClickListener(this) { // from class: xt8
                public final /* synthetic */ zt8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b;
                    zt8 zt8Var = this.b;
                    switch (b32) {
                        case 0:
                            zt8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                            break;
                        case 1:
                            zt8Var.I.setLoading(true);
                            zt8Var.a(true);
                            break;
                        default:
                            zt8Var.I.setLoading(true);
                            zt8Var.a(false);
                            break;
                    }
                }
            });
            bm.h3(wt8Var, 1000L);
            textView3.setVisibility(8);
            return;
        }
        if (!arrayList.isEmpty() || this.w || TextUtils.isEmpty(this.x)) {
            mf0Var.setVisibility(8);
            textView2.setText(wi6.M0(2131745303, null));
            textView.setText(wi6.M0(2131745304, null));
            l61Var.setVisibility(8);
            if (this.d == null) {
                textView3.setVisibility(8);
                return;
            }
            textView3.setVisibility(0);
            TLRPC.SearchPostsFlood searchPostsFlood2 = this.d;
            int i7 = searchPostsFlood2.remains;
            if (i7 < 1) {
                i7 = searchPostsFlood2.total_daily;
            }
            textView3.setText(wi6.H(',', "SearchPostsFreeSearches", i7));
            return;
        }
        mf0Var.setVisibility(8);
        textView2.setText(wi6.M0(2131745303, null));
        textView.setText(wi6.M0(2131745304, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("s ");
        if (this.S == null) {
            gp2 gp2Var = new gp2(R.drawable.smiles_tab_search, 0);
            this.S = gp2Var;
            gp2Var.I = 0.79f;
            gp2Var.J = 0.79f;
        }
        if (this.U == null) {
            this.U = new ml((byte) 3, p0c.s(p0c.v0(null, p0c.xi, false), p0c.p1(0.75f, p0c.v0(null, p0c.Bi, false))), objArr == true ? 1 : 0);
        }
        spannableStringBuilder.setSpan(this.S, 0, 1, 0);
        spannableStringBuilder.append(wi6.M0(2131745322, null));
        spannableStringBuilder.append(" ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(TextUtils.ellipsize(this.x, l61Var.getTextPaint(), bm.M(100.0f), TextUtils.TruncateAt.END));
        spannableStringBuilder.setSpan(this.U, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(" >");
        gp2 gp2Var2 = this.T;
        if (gp2Var2 == null) {
            gp2Var2 = new gp2(R.drawable.msg_mini_forumarrow, 0);
            this.T = gp2Var2;
            gp2Var2.I = 1.05f;
            gp2Var2.J = 1.05f;
        }
        spannableStringBuilder.setSpan(gp2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        l61Var.setVisibility(0);
        l61Var.i(spannableStringBuilder, true, true);
        l61Var.d.r(false, false);
        l61Var.g(null, true);
        l61Var.setOnClickListener(new View.OnClickListener(this) { // from class: xt8
            public final /* synthetic */ zt8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                zt8 zt8Var = this.b;
                switch (b32) {
                    case 0:
                        zt8Var.a.presentFragment(new PremiumPreviewFragment(0, "search"));
                        break;
                    case 1:
                        zt8Var.I.setLoading(true);
                        zt8Var.a(true);
                        break;
                    default:
                        zt8Var.I.setLoading(true);
                        zt8Var.a(false);
                        break;
                }
            }
        });
        if (this.d == null) {
            textView3.setVisibility(8);
            return;
        }
        textView3.setVisibility(0);
        TLRPC.SearchPostsFlood searchPostsFlood3 = this.d;
        int i8 = searchPostsFlood3.remains;
        if (i8 < 1) {
            i8 = searchPostsFlood3.total_daily;
        }
        textView3.setText(wi6.H(',', "SearchPostsFreeSearches", i8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d == null) {
            b(null);
        }
        if (this.Q) {
            return;
        }
        this.Q = true;
        pk7.e1().edit().putInt("searchpostsnew", pk7.e1().getInt("searchpostsnew", 0) + 1).apply();
        a9b.v(this.b, false).m();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setKeyboardHeight(int i) {
        this.E.animate().translationY((-i) / 2.0f).setDuration(250L).setInterpolator(kb.w).start();
    }
}
