// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w15 extends rz0 implements ut7 {
    public boolean A2;
    public final int O1;
    public hhc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final v94 Y1;
    public final i15 Z1;
    public final f31 a2;
    public final f31 b2;
    public final ArrayList c2;
    public final o4b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public h6b l2;
    public final db6 m2;
    public final TextView n2;
    public final TextView o2;
    public boolean p2;
    public final ata q2;
    public final in0 r2;
    public final View s2;
    public final View t2;
    public final ku u2;
    public final sqc v2;
    public final ArrayList w2;
    public boolean x2;
    public int y2;
    public c35 z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0440  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w15(final Context context, final int i, final long j, List list, final mkc mkcVar) {
        super(context, null, false, false, null);
        n63 n63Var;
        String str;
        byte b;
        int i2;
        this.c2 = new ArrayList();
        this.e2 = -1;
        this.f2 = -1;
        this.g2 = -1;
        a15 a15Var = new a15(this);
        n63 n63Var2 = n63.h;
        this.r2 = new in0(0, a15Var, n63Var2, 320L, false);
        this.w2 = new ArrayList();
        this.y2 = -1;
        this.O1 = i;
        this.S1 = j;
        boolean z = uic.h(i).e() == j;
        this.T1 = z;
        this.Q1 = list;
        int i3 = svb.b6;
        p0(i3);
        H(i3);
        this.d2 = x4b.v(i, false).D(uic.h(i).e(), true);
        x4b.v(i, false).U();
        gf0 gf0Var = new gf0(context);
        gf0Var.setImportantForAccessibility(2);
        uc0 uc0Var = new uc0((nvb) null);
        if (j > 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
            String l = ijc.l(X1);
            this.U1 = l;
            uc0Var.q(X1);
            gf0Var.g(X1, uc0Var);
            TLRPC.UserFull Y1 = qh7.s1(i).Y1(j);
            this.R1 = (j == uic.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                qh7.s1(i).f3(X1, 0, true, null);
            }
            n63Var = n63Var2;
            str = l;
        } else {
            n63Var = n63Var2;
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            this.U1 = str;
            uc0Var.p(M0);
            gf0Var.g(M0, uc0Var);
        }
        this.q1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.W1 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.V1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        h6b h6bVar = new h6b(context, 70, 0);
        this.l2 = h6bVar;
        b6Var.addView(h6bVar, n0f.c(-1.0f, -1));
        gf0Var.setRoundRadius(ul.M(42.0f));
        b6Var.addView(gf0Var, n0f.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        b7f.a(gf0Var);
        gf0Var.setOnClickListener(new qz(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, n0f.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.n2 = textView;
        gu2.s(textView, 1, 20.0f);
        int i4 = svb.j5;
        qwb.X(textView, i4, this.H0);
        textView.setGravity(17);
        linearLayout.addView(textView, n0f.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(uk5.a(textView.getText(), textView.getPaint()));
        db6 db6Var = new db6(context, this.H0);
        int i5 = svb.Xc;
        qwb.G(db6Var, i5, this.H0);
        db6Var.setTextSize(1, 14.0f);
        qwb.X(db6Var, i4, this.H0);
        db6Var.setGravity(17);
        db6Var.setLineSpacing(ul.M(2.33f), 1.0f);
        linearLayout.addView(db6Var, n0f.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(fg6.M0(2131750026, null));
        db6Var.setText(TextUtils.concat(ul.U2(fg6.a0(null, null, 2131750025, str)), " ", ul.F2(ul.k2(fg6.M0(2131750024, null), new no3((byte) 9)), true)));
        db6Var.setMaxWidth(uk5.a(db6Var.getText(), db6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.X1 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.o2 = textView2;
        gu2.s(textView2, 1, 20.0f);
        qwb.X(textView2, i4, this.H0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, n0f.t(-1, -2, 1, 4, 0, 4, 0));
        f31 f31Var = new f31(context, this.H0, (byte) 3);
        this.a2 = f31Var;
        qwb.G(f31Var, i5, this.H0);
        f31Var.setTextSize(1, 14.0f);
        qwb.X(f31Var, i4, this.H0);
        f31Var.setGravity(17);
        boolean z2 = z;
        f31 f31Var2 = new f31(context, this.H0, (byte) 4);
        this.b2 = f31Var2;
        qwb.G(f31Var2, i5, this.H0);
        f31Var2.setTextSize(1, 14.0f);
        qwb.X(f31Var2, i4, this.H0);
        f31Var2.setGravity(17);
        f31Var2.setAlpha(0.0f);
        f31Var2.setScaleX(0.85f);
        f31Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(f31Var, n0f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(f31Var2, n0f.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(fg6.M0(j < 0 ? 2131749904 : z2 ? 2131749895 : 2131749905, null));
        int i6 = yt7.J3;
        if (z2) {
            linearLayout2.addView(frameLayout2, n0f.t(-2, -2, 1, 0, 9, 0, 4));
            db6 db6Var2 = new db6(context, this.H0);
            qwb.G(db6Var2, i5, this.H0);
            db6Var2.setTextSize(1, 14.0f);
            qwb.X(db6Var2, i4, this.H0);
            db6Var2.setGravity(17);
            linearLayout2.addView(db6Var2, n0f.t(-2, -2, 1, 26, 4, 26, 6));
            f31Var.setText(fg6.M0(2131749894, null));
            db6Var2.setText(fg6.M0(2131749893, null));
            this.m2 = db6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, n0f.t(-1, -2, 1, 0, 9, 0, 6));
                o4b D = x4b.v(i, false).D(j, true);
                b = 9;
                af7 af7Var = new af7((Object) this, (Object) D, j, (Object) mkcVar, (Object) context, (byte) 7);
                af7Var.run();
                f31Var.addOnAttachStateChangeListener(new jd(af7Var, b));
                i2 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                yt7.f(i).h(f31Var, i6, new yy1((Object) D, (Object) af7Var, (byte) 24));
                v94 v94Var = new v94(i2, false);
                this.Y1 = v94Var;
                v94Var.O = new gs1(this, (byte) 7);
                this.j1.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
                this.j1.setClipToPadding(false);
                this.j1.setClipChildren(false);
                this.j1.setLayoutManager(v94Var);
                this.j1.setSelectorType(b);
                this.j1.setSelectorDrawableColor(0);
                i15 i15Var = new i15();
                this.Z1 = i15Var;
                i15Var.C = false;
                i15Var.m = false;
                i15Var.n(350L);
                i15Var.o(n63Var);
                i15Var.D = (byte) 40;
                this.j1.setItemAnimator(i15Var);
                this.j1.setOnItemClickListener(new qd9() { // from class: g15
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // qd9
                    public final void d(int i7, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        w15 w15Var = w15.this;
                        hy0 hy0Var = w15Var.c;
                        byte b2 = 1;
                        yfc G = w15Var.P1.G(i7 - 1);
                        if (G == null || !G.I(p15.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof n05;
                        Context context2 = context;
                        int i8 = i;
                        mkc mkcVar2 = mkcVar;
                        int i9 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new j15(w15Var, context2, i8, (n05) obj, w15Var.S1, new c15(w15Var, mkcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            o4b o4bVar = w15Var.d2;
                            long j2 = j;
                            if (o4bVar != null && w15Var.h2 == w15Var.f2) {
                                ArrayList arrayList = o4bVar.l;
                                int size = arrayList.size();
                                while (true) {
                                    if (i9 >= size) {
                                        savedStarGift = null;
                                        break;
                                    }
                                    Object obj2 = arrayList.get(i9);
                                    i9++;
                                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj2;
                                    if (savedStarGift2.gift.id == starGift.id) {
                                        savedStarGift = savedStarGift2;
                                        break;
                                    }
                                }
                                if (savedStarGift == null || wz7.o(savedStarGift.gift)) {
                                    return;
                                }
                                k15 k15Var = new k15(w15Var, w15Var.getContext(), i8, uic.h(i8).e(), w15Var.H0);
                                k15Var.i2(savedStarGift, null);
                                k15Var.X1(j2, new jcc((Object) w15Var, (Object) k15Var, j2, (Object) mkcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    eh0 eh0Var = new eh0();
                                    eh0Var.a = true;
                                    eh0Var.e = true;
                                    l15 l15Var = new l15(j2, starGift.title, starGift.id, w15Var.H0, hy0Var.getViewTreeObserver(), new d15());
                                    l15Var.f = new yy1((Object) w15Var, (Object) mkcVar2, (byte) 23);
                                    S.showAsSheet(l15Var, eh0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                j00.U0(context2, w15Var.H0, i8, j2, starGift.id, new c15(w15Var, mkcVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new h41(hy0Var, w15Var.H0).R(starGift.getDocument(), ul.U2(fg6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                hc7 hc7Var = new hc7((Object) w15Var, (Object) context2, i8, (Object) starGift, (Object) mkcVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i8).getCurrentTime()) {
                                    wd wdVar = new wd(3, null, w15Var.getContext());
                                    wdVar.t(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i8).sendRequest(checkcansendgift, new ev0((Object) w15Var, (Object) wdVar, (Object) hc7Var, (Object) mkcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || uic.h(i8).p()) {
                                    hc7Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    gs8 gs8Var = new gs8(S2, i8, null, null, starGift, w15Var.H0);
                                    gf0 gf0Var2 = new gf0(w15Var.getContext());
                                    hm hmVar = new hm(ul.M(160.0f), 4, gf0Var2, false);
                                    gf0Var2.setImageDrawable(hmVar);
                                    gf0Var2.addOnAttachStateChangeListener(new mq1(hmVar, (byte) 1));
                                    hmVar.i(starGift.getDocument(), false);
                                    gs8Var.s2 = gf0Var2;
                                    gs8Var.show();
                                    hmVar.f();
                                    return;
                                }
                                return;
                            }
                            nvb nvbVar = w15Var.H0;
                            if (context2 != null) {
                                qy0 h = to9.h(1, nvbVar, context2, false);
                                LinearLayout j3 = to9.j(context2, 1);
                                j3.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                gf0 gf0Var3 = new gf0(context2);
                                c7b.f1(gf0Var3.getImageReceiver(), starGift, yt7.p2);
                                j3.addView(gf0Var3, n0f.t(yt7.p2, yt7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                xg4.w(textView3, svb.j5, nvbVar, 1, 20.0f);
                                to9.q(textView3, 17, null, 2131749908);
                                TextView m = er8.m(j3, textView3, n0f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(ul.o());
                                m.setGravity(17);
                                er8.x(m, svb.q7, nvbVar, null, 2131749909);
                                j3.addView(m, n0f.t(-1, -2, 17, 20, 0, 20, 4));
                                zqb zqbVar = new zqb(context2, nvbVar);
                                if (starGift.first_sale_date != 0) {
                                    zqbVar.h(starGift.first_sale_date, fg6.M0(2131749911, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    zqbVar.h(starGift.last_sale_date, fg6.M0(2131749910, null));
                                }
                                zqbVar.g(fg6.M0(2131749907, null), c7b.b1(false, "⭐️ ".concat(fg6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    c7b.C0(zqbVar, i8, starGift, nvbVar);
                                }
                                j3.addView(zqbVar, n0f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                g61 g61Var = new g61(nvbVar, context2, true);
                                g61Var.i(fg6.M0(2131747506, null), false, true);
                                j3.addView(g61Var, n0f.o(-1, 48));
                                h.N = j3;
                                qy0[] qy0VarArr = {h};
                                qy0VarArr[0].R0 = false;
                                g61Var.setOnClickListener(new g5(qy0VarArr, (byte) 6));
                                qy0VarArr[0].F();
                                e S3 = LaunchActivity.S();
                                if (!ul.Q1() && !ul.u1(S3)) {
                                    qy0VarArr[0].U(S3);
                                }
                                qy0VarArr[0].show();
                            }
                        }
                    }
                });
                W0();
                this.P1.O(false);
                R0();
                if (tk0.a(i).c(j)) {
                    V0(true);
                }
                yt7.f(i).b(this, yt7.o5);
                yt7.f(i).b(this, yt7.I3);
                yt7.f(i).b(this, yt7.G0);
                yt7.f(i).b(this, yt7.L3);
                yt7.f(i).b(this, i6);
                this.k1.setTitle(E0());
                yt7.i(this.k1.getTitleTextView());
                ul.D2(this.k1);
                this.r1 = false;
                t25 t25Var = this.V0;
                hh0 hh0Var = new hh0(t25Var, new a15(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.s2 = view;
                frameLayout3.addView(view, n0f.e(-1, 0, 48));
                View view2 = this.s2;
                int i7 = this.s0;
                ul.x3(view2, i7, 0, i7, 0);
                View view3 = this.s2;
                view3.setBackground(hh0Var.b(view3));
                this.t2 = new View(context);
                sqc sqcVar = new sqc(-2, this.H0, context, true);
                this.v2 = sqcVar;
                sqcVar.r = 12;
                int i8 = svb.z6;
                sqcVar.h(i8, svb.G6, i8, svb.i6, svb.d6);
                sqc sqcVar2 = this.v2;
                nm0 nm0Var = hh0Var.c;
                lm0 c = nm0Var.c(sqcVar2, null, false);
                c.q(c2e.l(this.H0));
                c.s(ul.M(20.0f));
                sqcVar2.setBlurredBackground(c);
                this.v2.setDelegate(new xu4((Object) this, (byte) 1));
                ku kuVar = new ku(this, context, new TextPaint(1), (byte) 16);
                this.u2 = kuVar;
                kuVar.addView(this.v2, n0f.e(-2, 40, 51));
                this.u2.setVisibility(8);
                frameLayout3.addView(this.u2, n0f.e(-1, 40, 48));
                ku kuVar2 = this.u2;
                int i9 = this.s0;
                ul.x3(kuVar2, i9, 0, i9, 0);
                ata ataVar = new ata(context, this.H0);
                this.q2 = ataVar;
                ataVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.q2.setTitle(E0());
                this.q2.setTitlesAlpha(0.0f);
                this.q2.setActionBarMenuOnItemClick(new jp2(this, (byte) 20));
                hh0Var.j(frameLayout3, this.j1, this.q2, this.H0);
                ata ataVar2 = this.q2;
                int i10 = this.s0;
                ul.x3(ataVar2, i10, 0, i10, 0);
                this.q2.setBackground(null);
                sj9 sj9Var = new sj9(i, this.H0, context);
                lm0 c2 = nm0Var.c(sj9Var, null, false);
                c2.q(c2e.l(this.H0));
                c2.s(ul.M(23.0f));
                c2.r(ul.M(6.0f));
                sj9Var.setBackground(c2);
                b7f.a(sj9Var);
                sj9Var.setOnClickListener(new j05(this, frameLayout3, sj9Var, (byte) 1));
                sj9Var.setOnWidthChanged(new b15(this, (byte) 0));
                this.q2.addView(sj9Var, n0f.e(-2, 58, 5));
                t25Var.i(this.b);
                this.P1.O(false);
            }
            linearLayout2.addView(frameLayout2, n0f.t(-2, -2, 1, 0, 9, 0, 4));
            yt7.i(f31Var);
            f31Var.setText(yx3.m(ul.U2(fg6.a0(null, null, 2131749903, str)), f31Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = 3;
        b = 9;
        v94 v94Var2 = new v94(i2, false);
        this.Y1 = v94Var2;
        v94Var2.O = new gs1(this, (byte) 7);
        this.j1.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        this.j1.setClipToPadding(false);
        this.j1.setClipChildren(false);
        this.j1.setLayoutManager(v94Var2);
        this.j1.setSelectorType(b);
        this.j1.setSelectorDrawableColor(0);
        i15 i15Var2 = new i15();
        this.Z1 = i15Var2;
        i15Var2.C = false;
        i15Var2.m = false;
        i15Var2.n(350L);
        i15Var2.o(n63Var);
        i15Var2.D = (byte) 40;
        this.j1.setItemAnimator(i15Var2);
        this.j1.setOnItemClickListener(new qd9() { // from class: g15
            /* JADX WARN: Multi-variable type inference failed */
            @Override // qd9
            public final void d(int i72, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                w15 w15Var = w15.this;
                hy0 hy0Var = w15Var.c;
                byte b2 = 1;
                yfc G = w15Var.P1.G(i72 - 1);
                if (G == null || !G.I(p15.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof n05;
                Context context2 = context;
                int i82 = i;
                mkc mkcVar2 = mkcVar;
                int i92 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new j15(w15Var, context2, i82, (n05) obj, w15Var.S1, new c15(w15Var, mkcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    o4b o4bVar = w15Var.d2;
                    long j2 = j;
                    if (o4bVar != null && w15Var.h2 == w15Var.f2) {
                        ArrayList arrayList = o4bVar.l;
                        int size = arrayList.size();
                        while (true) {
                            if (i92 >= size) {
                                savedStarGift = null;
                                break;
                            }
                            Object obj2 = arrayList.get(i92);
                            i92++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj2;
                            if (savedStarGift2.gift.id == starGift.id) {
                                savedStarGift = savedStarGift2;
                                break;
                            }
                        }
                        if (savedStarGift == null || wz7.o(savedStarGift.gift)) {
                            return;
                        }
                        k15 k15Var = new k15(w15Var, w15Var.getContext(), i82, uic.h(i82).e(), w15Var.H0);
                        k15Var.i2(savedStarGift, null);
                        k15Var.X1(j2, new jcc((Object) w15Var, (Object) k15Var, j2, (Object) mkcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            eh0 eh0Var = new eh0();
                            eh0Var.a = true;
                            eh0Var.e = true;
                            l15 l15Var = new l15(j2, starGift.title, starGift.id, w15Var.H0, hy0Var.getViewTreeObserver(), new d15());
                            l15Var.f = new yy1((Object) w15Var, (Object) mkcVar2, (byte) 23);
                            S.showAsSheet(l15Var, eh0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        j00.U0(context2, w15Var.H0, i82, j2, starGift.id, new c15(w15Var, mkcVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new h41(hy0Var, w15Var.H0).R(starGift.getDocument(), ul.U2(fg6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        hc7 hc7Var = new hc7((Object) w15Var, (Object) context2, i82, (Object) starGift, (Object) mkcVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i82).getCurrentTime()) {
                            wd wdVar = new wd(3, null, w15Var.getContext());
                            wdVar.t(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i82).sendRequest(checkcansendgift, new ev0((Object) w15Var, (Object) wdVar, (Object) hc7Var, (Object) mkcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || uic.h(i82).p()) {
                            hc7Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            gs8 gs8Var = new gs8(S2, i82, null, null, starGift, w15Var.H0);
                            gf0 gf0Var2 = new gf0(w15Var.getContext());
                            hm hmVar = new hm(ul.M(160.0f), 4, gf0Var2, false);
                            gf0Var2.setImageDrawable(hmVar);
                            gf0Var2.addOnAttachStateChangeListener(new mq1(hmVar, (byte) 1));
                            hmVar.i(starGift.getDocument(), false);
                            gs8Var.s2 = gf0Var2;
                            gs8Var.show();
                            hmVar.f();
                            return;
                        }
                        return;
                    }
                    nvb nvbVar = w15Var.H0;
                    if (context2 != null) {
                        qy0 h = to9.h(1, nvbVar, context2, false);
                        LinearLayout j3 = to9.j(context2, 1);
                        j3.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        gf0 gf0Var3 = new gf0(context2);
                        c7b.f1(gf0Var3.getImageReceiver(), starGift, yt7.p2);
                        j3.addView(gf0Var3, n0f.t(yt7.p2, yt7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        xg4.w(textView3, svb.j5, nvbVar, 1, 20.0f);
                        to9.q(textView3, 17, null, 2131749908);
                        TextView m = er8.m(j3, textView3, n0f.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(ul.o());
                        m.setGravity(17);
                        er8.x(m, svb.q7, nvbVar, null, 2131749909);
                        j3.addView(m, n0f.t(-1, -2, 17, 20, 0, 20, 4));
                        zqb zqbVar = new zqb(context2, nvbVar);
                        if (starGift.first_sale_date != 0) {
                            zqbVar.h(starGift.first_sale_date, fg6.M0(2131749911, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            zqbVar.h(starGift.last_sale_date, fg6.M0(2131749910, null));
                        }
                        zqbVar.g(fg6.M0(2131749907, null), c7b.b1(false, "⭐️ ".concat(fg6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            c7b.C0(zqbVar, i82, starGift, nvbVar);
                        }
                        j3.addView(zqbVar, n0f.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        g61 g61Var = new g61(nvbVar, context2, true);
                        g61Var.i(fg6.M0(2131747506, null), false, true);
                        j3.addView(g61Var, n0f.o(-1, 48));
                        h.N = j3;
                        qy0[] qy0VarArr = {h};
                        qy0VarArr[0].R0 = false;
                        g61Var.setOnClickListener(new g5(qy0VarArr, (byte) 6));
                        qy0VarArr[0].F();
                        e S3 = LaunchActivity.S();
                        if (!ul.Q1() && !ul.u1(S3)) {
                            qy0VarArr[0].U(S3);
                        }
                        qy0VarArr[0].show();
                    }
                }
            }
        });
        W0();
        this.P1.O(false);
        R0();
        if (tk0.a(i).c(j)) {
        }
        yt7.f(i).b(this, yt7.o5);
        yt7.f(i).b(this, yt7.I3);
        yt7.f(i).b(this, yt7.G0);
        yt7.f(i).b(this, yt7.L3);
        yt7.f(i).b(this, i6);
        this.k1.setTitle(E0());
        yt7.i(this.k1.getTitleTextView());
        ul.D2(this.k1);
        this.r1 = false;
        t25 t25Var2 = this.V0;
        hh0 hh0Var2 = new hh0(t25Var2, new a15(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.s2 = view4;
        frameLayout32.addView(view4, n0f.e(-1, 0, 48));
        View view22 = this.s2;
        int i72 = this.s0;
        ul.x3(view22, i72, 0, i72, 0);
        View view32 = this.s2;
        view32.setBackground(hh0Var2.b(view32));
        this.t2 = new View(context);
        sqc sqcVar3 = new sqc(-2, this.H0, context, true);
        this.v2 = sqcVar3;
        sqcVar3.r = 12;
        int i82 = svb.z6;
        sqcVar3.h(i82, svb.G6, i82, svb.i6, svb.d6);
        sqc sqcVar22 = this.v2;
        nm0 nm0Var2 = hh0Var2.c;
        lm0 c3 = nm0Var2.c(sqcVar22, null, false);
        c3.q(c2e.l(this.H0));
        c3.s(ul.M(20.0f));
        sqcVar22.setBlurredBackground(c3);
        this.v2.setDelegate(new xu4((Object) this, (byte) 1));
        ku kuVar3 = new ku(this, context, new TextPaint(1), (byte) 16);
        this.u2 = kuVar3;
        kuVar3.addView(this.v2, n0f.e(-2, 40, 51));
        this.u2.setVisibility(8);
        frameLayout32.addView(this.u2, n0f.e(-1, 40, 48));
        ku kuVar22 = this.u2;
        int i92 = this.s0;
        ul.x3(kuVar22, i92, 0, i92, 0);
        ata ataVar3 = new ata(context, this.H0);
        this.q2 = ataVar3;
        ataVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.q2.setTitle(E0());
        this.q2.setTitlesAlpha(0.0f);
        this.q2.setActionBarMenuOnItemClick(new jp2(this, (byte) 20));
        hh0Var2.j(frameLayout32, this.j1, this.q2, this.H0);
        ata ataVar22 = this.q2;
        int i102 = this.s0;
        ul.x3(ataVar22, i102, 0, i102, 0);
        this.q2.setBackground(null);
        sj9 sj9Var2 = new sj9(i, this.H0, context);
        lm0 c22 = nm0Var2.c(sj9Var2, null, false);
        c22.q(c2e.l(this.H0));
        c22.s(ul.M(23.0f));
        c22.r(ul.M(6.0f));
        sj9Var2.setBackground(c22);
        b7f.a(sj9Var2);
        sj9Var2.setOnClickListener(new j05(this, frameLayout32, sj9Var2, (byte) 1));
        sj9Var2.setOnWidthChanged(new b15(this, (byte) 0));
        this.q2.addView(sj9Var2, n0f.e(-2, 58, 5));
        t25Var2.i(this.b);
        this.P1.O(false);
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.O1, 0, true, new ox4((Object) this, (byte) 3), this.H0);
        this.P1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override // rz0
    public final CharSequence E0() {
        return this.T1 ? fg6.M0(2131749878, null) : yx3.m(fg6.a0(null, null, 2131749787, this.U1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    @Override // rz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        ata ataVar = this.q2;
        if (ataVar == null) {
            return;
        }
        int i2 = ul.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, U0() - f2);
        ataVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / ul.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.p2 ? this.n2 : this.o2;
        float f4 = Float.NaN;
        ce9 ce9Var = this.j1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != ce9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == ce9Var) {
                f = ce9Var.getY() + height;
                this.r2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
                M = ul.M(6.0f) + currentActionBarHeight + i2;
                z = this.x2;
                ku kuVar = this.u2;
                if (z) {
                    kuVar.setVisibility(8);
                } else {
                    View view3 = this.t2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == ce9Var) {
                        ce9Var.getClass();
                        this.y2 = RecyclerView.S(view4);
                        f4 = ce9Var.getY() + view4.getY() + ul.M(6.0f);
                    }
                    float h = hh0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = ce9Var.getChildCount() > 0 ? ce9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.y2 < 0 || RecyclerView.S(childAt) <= this.y2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    kuVar.setTranslationY(max2);
                    kuVar.setVisibility(0);
                    M = Math.max(M, Math.round(((ul.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
                }
                view = this.s2;
                view.setTranslationY(max);
                view.setAlpha(l);
                if (view.getLayoutParams().height == M) {
                    view.getLayoutParams().height = M;
                    view.requestLayout();
                    return;
                }
                return;
            }
        }
        f = Float.NaN;
        this.r2.a(Float.isNaN(f) ? f < f3 : U0() == -3.4028235E38f, !this.I);
        M = ul.M(6.0f) + currentActionBarHeight + i2;
        z = this.x2;
        ku kuVar2 = this.u2;
        if (z) {
        }
        view = this.s2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // rz0
    public final void R0() {
        super.R0();
        ata ataVar = this.q2;
        if (ataVar != null) {
            ataVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, hhc hhcVar) {
        boolean z;
        boolean z2;
        long j;
        o4b o4bVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        sqc sqcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        o4b o4bVar2;
        o4b o4bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.x2 = false;
        this.p2 = false;
        byte b = 3;
        if (this.T1 || this.S1 < 0 || ((disallowedGiftsSettings4 = this.R1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(yfc.k(this.V1));
            this.p2 = true;
            arrayList.add(yfc.k(this.W1));
            ArrayList arrayList2 = this.c2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                yfc q = yfc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                yfc q2 = yfc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                yfc q3 = yfc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.c2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = p15.b;
                    yfc L = yfc.L(p15.class);
                    L.v = 1;
                    L.H = (n05) obj;
                    arrayList.add(L);
                }
            }
            z = true;
        }
        x4b v = x4b.v(this.O1, false);
        ArrayList arrayList4 = this.i2 ? v.J : v.I;
        if (this.R1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new fn1(this, b)).collect(Collectors.toCollection(new gn1((byte) 0)));
        }
        byte b2 = 5;
        if (this.S1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new sh(b2)).collect(Collectors.toCollection(new gn1((byte) 0)));
        }
        if (this.S1 != uic.h(this.O1).e() && (o4bVar3 = this.d2) != null) {
            ArrayList arrayList5 = o4bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !wz7.o(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (qh7.s1(this.O1).n4.I2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.R1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (o4bVar2 = this.d2) == null || o4bVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(yfc.E(ul.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(yfc.E(ul.M(16.0f)));
        } else {
            arrayList.add(yfc.k(this.V1));
        }
        arrayList.add(yfc.k(this.X1));
        TreeSet treeSet = new TreeSet();
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings6 = this.R1;
        if (disallowedGiftsSettings6 == null || !disallowedGiftsSettings6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.f2 = -1;
        this.e2 = -1;
        if (!arrayList4.isEmpty()) {
            this.e2 = arrayList6.size();
            arrayList6.add(fg6.M0(2131749889, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.f2 = arrayList6.size();
            arrayList6.add(fg6.M0(2131749885, null));
        }
        this.g2 = arrayList6.size();
        arrayList6.add(fg6.M0(2131749888, null));
        if (this.j2 && !this.k2) {
            this.k2 = true;
            this.h2 = this.g2;
        }
        arrayList.add(yfc.n(this.t2, 52));
        this.x2 = true;
        ArrayList arrayList7 = this.w2;
        if (this.v2 != null) {
            if (!arrayList7.equals(arrayList6)) {
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                this.v2.c();
                int i5 = 0;
                while (true) {
                    int size3 = arrayList6.size();
                    sqcVar = this.v2;
                    if (i5 >= size3) {
                        break;
                    }
                    sqcVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                sqcVar.y.f();
                this.u2.requestLayout();
            }
            int currentTabId = this.v2.getCurrentTabId();
            int i6 = this.h2;
            if (currentTabId != i6) {
                this.v2.g(1.0f, i6);
            }
        }
        boolean z3 = this.h2 == this.g2 && !this.T1 && this.S1 >= 0;
        if (z3 == this.A2) {
            j = 0;
        } else {
            this.A2 = z3;
            j = 0;
            ViewPropertyAnimator duration = this.a2.animate().alpha(!z3 ? 1.0f : 0.0f).scaleX(!z3 ? 1.0f : 0.85f).scaleY(!z3 ? 1.0f : 0.85f).setDuration(380L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).start();
            this.b2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(n63Var).start();
        }
        if (this.d2 != null && this.h2 == this.f2) {
            arrayList4 = new ArrayList();
            ArrayList arrayList8 = this.d2.l;
            int size4 = arrayList8.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList8.get(i7);
                i7++;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !wz7.o(starGift3)) {
                    arrayList4.add(savedStarGift.gift);
                }
            }
        }
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
            TL_stars.StarGift starGift4 = (TL_stars.StarGift) arrayList4.get(i9);
            int i10 = this.h2;
            if (i10 == this.e2 || i10 == this.f2 || (i10 == this.g2 && (starGift4.availability_resale > j || starGift4.require_premium || starGift4.locked_until_date != 0))) {
                if (starGift4.sold_out || starGift4.availability_resale <= j || i10 == this.g2) {
                    starGift = starGift4;
                } else {
                    yfc i11 = p15.i(i10, starGift4, i10 == this.f2, starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.h2;
                arrayList.add(p15.i(i12, starGift, i12 == this.f2, starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.h2;
        int i14 = this.f2;
        if (i13 == i14 && (o4bVar = this.d2) != null && !o4bVar.j) {
            o4bVar.a();
            yfc q4 = yfc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            yfc q5 = yfc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            yfc q6 = yfc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            yfc q7 = yfc.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            yfc q8 = yfc.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            yfc q9 = yfc.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(yfc.E(ul.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            ce9 ce9Var = this.j1;
            if (i >= ce9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? ce9Var.getHeight() : f;
            }
            View childAt = ce9Var.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (S == 1) {
                return ce9Var.getY() + childAt.getY();
            }
            if (S > 1) {
                f = -3.4028235E38f;
            }
            i++;
        }
    }

    public final void V0(boolean z) {
        this.i2 = z;
        this.P1.O(false);
    }

    public final void W0() {
        List list;
        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption;
        ArrayList arrayList = this.c2;
        arrayList.clear();
        byte b = 1;
        if (arrayList.isEmpty() && (list = this.Q1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.Q1.size() - 1; size >= 0; size--) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) this.Q1.get(size);
                if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption2.currency)) {
                    Iterator it = this.Q1.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            tL_premiumGiftCodeOption = null;
                            break;
                        }
                        tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) it.next();
                        if (tL_premiumGiftCodeOption != tL_premiumGiftCodeOption2 && "XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency) && tL_premiumGiftCodeOption.months == tL_premiumGiftCodeOption2.months) {
                            break;
                        }
                    }
                    n05 n05Var = new n05(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(n05Var);
                    if (j21.b()) {
                        if (n05Var.f() > j) {
                            j = n05Var.f();
                        }
                    } else if (n05Var.h() != null && gj0.h().j()) {
                        b33 b33Var = new b33();
                        b33Var.b = "inapp";
                        b33Var.a = n05Var.h();
                        arrayList2.add(b33Var.a());
                    }
                }
            }
            if (j21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((n05) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                gj0.h().o(arrayList2, new a15(this));
            }
        }
        if (arrayList.isEmpty()) {
            ro0.l(this.O1, null, new b15(this, b));
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hhc hhcVar;
        if (i == yt7.o5) {
            W0();
            return;
        }
        if (i == yt7.I3) {
            hhc hhcVar2 = this.P1;
            if (hhcVar2 != null) {
                hhcVar2.O(true);
                return;
            }
            return;
        }
        if (i != yt7.G0) {
            if (i != yt7.L3) {
                if (i == yt7.J3 && objArr[1] == this.d2 && (hhcVar = this.P1) != null) {
                    hhcVar.O(true);
                    return;
                }
                return;
            }
            if (this.I) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new h41(this.c, this.H0).s(starGift.sticker, fg6.M0(2131749906, null), ul.U2(fg6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            hhc hhcVar3 = this.P1;
            if (hhcVar3 != null) {
                hhcVar3.O(true);
                return;
            }
            return;
        }
        if (this.I) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        long j = this.S1;
        if (longValue == j && j > 0) {
            int i3 = this.O1;
            TLRPC.UserFull Y1 = qh7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == uic.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.R1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    f10.v(fg6.a0(null, null, 2131743339, ai3.s(j)), h41.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            hhc hhcVar4 = this.P1;
            if (hhcVar4 != null) {
                hhcVar4.O(true);
            }
        }
        ArrayList arrayList = this.c2;
        if (arrayList == null || arrayList.isEmpty()) {
            W0();
            hhc hhcVar5 = this.P1;
            if (hhcVar5 != null) {
                hhcVar5.O(true);
            }
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        yt7.f(i).n(this, yt7.o5);
        yt7.f(i).n(this, yt7.I3);
        yt7.f(i).n(this, yt7.G0);
        yt7.f(i).n(this, yt7.L3);
        yt7.f(i).n(this, yt7.J3);
    }

    @Override // qy0
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        int i = this.O1;
        if (qh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.R1;
        if (disallowedGiftsSettings == null || !disallowedGiftsSettings.disallow_premium_gifts || !disallowedGiftsSettings.disallow_unique_stargifts || !disallowedGiftsSettings.disallow_limited_stargifts || !disallowedGiftsSettings.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            f10.v(fg6.a0(null, null, 2131743339, ai3.s(this.S1)), h41.b0(S), R.raw.error, 36);
        }
    }

    public w15(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
