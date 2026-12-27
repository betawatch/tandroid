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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x85 extends e11 implements a38 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public na5 D2;
    public boolean E2;
    public final int R1;
    public wde S1;
    public List T1;
    public o2c U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final b6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final we4 b2;
    public final j85 c2;
    public final w41 d2;
    public final w41 e2;
    public final ArrayList f2;
    public final jgb g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public cib p2;
    public final pj6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final n4b u2;
    public final bp0 v2;
    public final View w2;
    public final View x2;
    public final pga y2;
    public final epe z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x044c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x85(final Context context, final int i, final long j, List list, final qhe qheVar) {
        super(context, (e) null, false, false, (krd) null);
        d93 d93Var;
        String str;
        int i2;
        byte b;
        float f;
        this.f2 = new ArrayList();
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        c85 c85Var = new c85(this);
        d93 d93Var2 = d93.h;
        this.v2 = new bp0(0, c85Var, d93Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.R1 = i;
        this.V1 = j;
        boolean z = mfe.h(i).e() == j;
        this.W1 = z;
        this.T1 = list;
        int i3 = ord.V5;
        q0(i3);
        G(i3);
        this.g2 = sgb.v(i, false).D(mfe.h(i).e(), true);
        sgb.v(i, false).U();
        vg0 vg0Var = new vg0(context);
        vg0Var.setImportantForAccessibility(2);
        je0 je0Var = new je0((krd) null);
        if (j > 0) {
            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
            String l = zfe.l(b2);
            this.X1 = l;
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
            TLRPC.UserFull c2 = kq7.w1(i).c2(j);
            this.U1 = (j == mfe.h(i).e() || c2 == null) ? null : c2.disallowed_stargifts;
            if (c2 == null) {
                kq7.w1(i).k3(b2, 0, true, null);
            }
            d93Var = d93Var2;
            str = l;
        } else {
            d93Var = d93Var2;
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            this.X1 = str;
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
        }
        this.t1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z1 = frameLayout;
        b6 b6Var = new b6(context, (byte) 17);
        this.Y1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        cib cibVar = new cib(context, 70, 0);
        this.p2 = cibVar;
        b6Var.addView(cibVar, tzg.c(-1.0f, -1));
        vg0Var.setRoundRadius(an.M(42.0f));
        b6Var.addView(vg0Var, tzg.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        m6h.a(vg0Var);
        vg0Var.setOnClickListener(new a10(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, tzg.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        sw2.t(textView, 1, 20.0f);
        int i4 = ord.d5;
        qsd.X(textView, i4, this.K0);
        textView.setGravity(17);
        linearLayout.addView(textView, tzg.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(ns5.a(textView.getText(), textView.getPaint()));
        pj6 pj6Var = new pj6(context, this.K0);
        int i5 = ord.Rc;
        qsd.G(pj6Var, i5, this.K0);
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, i4, this.K0);
        pj6Var.setGravity(17);
        pj6Var.setLineSpacing(an.M(2.33f), 1.0f);
        linearLayout.addView(pj6Var, tzg.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(qo6.M0(2131749952, null));
        pj6Var.setText(TextUtils.concat(an.X2(qo6.a0(null, null, 2131749951, str)), " ", an.I2(an.m2(qo6.M0(2131749950, null), new xt3((byte) 7)), true)));
        pj6Var.setMaxWidth(ns5.a(pj6Var.getText(), pj6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        sw2.t(textView2, 1, 20.0f);
        qsd.X(textView2, i4, this.K0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, tzg.t(-1, -2, 1, 4, 0, 4, 0));
        w41 w41Var = new w41(context, this.K0, (byte) 3);
        this.d2 = w41Var;
        qsd.G(w41Var, i5, this.K0);
        w41Var.setTextSize(1, 14.0f);
        qsd.X(w41Var, i4, this.K0);
        w41Var.setGravity(17);
        boolean z2 = z;
        w41 w41Var2 = new w41(context, this.K0, (byte) 4);
        this.e2 = w41Var2;
        qsd.G(w41Var2, i5, this.K0);
        w41Var2.setTextSize(1, 14.0f);
        qsd.X(w41Var2, i4, this.K0);
        w41Var2.setGravity(17);
        w41Var2.setAlpha(0.0f);
        w41Var2.setScaleX(0.85f);
        w41Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(w41Var, tzg.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(w41Var2, tzg.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(qo6.M0(j < 0 ? 2131749831 : z2 ? 2131749822 : 2131749832, null));
        int i6 = e38.M3;
        if (z2) {
            linearLayout2.addView(frameLayout2, tzg.t(-2, -2, 1, 0, 9, 0, 4));
            pj6 pj6Var2 = new pj6(context, this.K0);
            qsd.G(pj6Var2, i5, this.K0);
            pj6Var2.setTextSize(1, 14.0f);
            qsd.X(pj6Var2, i4, this.K0);
            pj6Var2.setGravity(17);
            linearLayout2.addView(pj6Var2, tzg.t(-2, -2, 1, 26, 4, 26, 6));
            w41Var.setText(qo6.M0(2131749821, null));
            pj6Var2.setText(qo6.M0(2131749820, null));
            this.q2 = pj6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, tzg.t(-1, -2, 1, 0, 9, 0, 6));
                jgb D = sgb.v(i, false).D(j, true);
                i2 = i6;
                b = 9;
                f = 0.0f;
                un7 un7Var = new un7((Object) this, (Object) D, j, (Object) qheVar, (Object) context, (byte) 7);
                un7Var.run();
                w41Var.addOnAttachStateChangeListener(new ke(un7Var, b));
                if (D.l.size() < 3) {
                    D.a();
                }
                e38.f(i).h(w41Var, i2, new pw1(D, un7Var, (byte) 27));
                we4 we4Var = new we4(3, false);
                this.b2 = we4Var;
                we4Var.O = new rt0(this, (byte) 8);
                this.m1.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                this.m1.setClipToPadding(false);
                this.m1.setClipChildren(false);
                this.m1.setLayoutManager(we4Var);
                this.m1.setSelectorType(b);
                this.m1.setSelectorDrawableColor(0);
                j85 j85Var = new j85();
                this.c2 = j85Var;
                j85Var.C = false;
                j85Var.m = false;
                j85Var.n(350L);
                j85Var.o(d93Var);
                j85Var.D = (byte) 40;
                this.m1.setItemAnimator(j85Var);
                this.m1.setOnItemClickListener(new co9() { // from class: h85
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // co9
                    public final void e(int i7, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        x85 x85Var = x85.this;
                        uz0 uz0Var = x85Var.c;
                        byte b3 = 1;
                        lce G = x85Var.S1.G(i7 - 1);
                        if (G == null || !G.J(q85.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof p75;
                        Context context2 = context;
                        int i8 = i;
                        qhe qheVar2 = qheVar;
                        int i9 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new k85(x85Var, context2, i8, (p75) obj, x85Var.V1, new d85(x85Var, qheVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            jgb jgbVar = x85Var.g2;
                            long j2 = j;
                            if (jgbVar != null && x85Var.k2 == x85Var.i2) {
                                ArrayList arrayList = jgbVar.l;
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
                                if (savedStarGift == null || u98.p(savedStarGift.gift)) {
                                    return;
                                }
                                l85 l85Var = new l85(x85Var, x85Var.getContext(), i8, mfe.h(i8).e(), x85Var.K0);
                                l85Var.n2(savedStarGift, null);
                                l85Var.c2(j2, new b9e((Object) x85Var, (Object) l85Var, j2, (Object) qheVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    ti0 ti0Var = new ti0();
                                    ti0Var.a = true;
                                    ti0Var.e = true;
                                    m85 m85Var = new m85(j2, starGift.title, starGift.id, x85Var.K0, uz0Var.getViewTreeObserver(), new e85());
                                    m85Var.f = new pw1(x85Var, qheVar2, (byte) 26);
                                    T.showAsSheet(m85Var, ti0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                t10.V0(context2, x85Var.K0, i8, j2, starGift.id, new d85(x85Var, qheVar2, b3));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new x51(uz0Var, x85Var.K0).R(starGift.getDocument(), an.X2(qo6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                tk7 tk7Var = new tk7((Object) x85Var, (Object) context2, i8, (Object) starGift, (Object) qheVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i8).getCurrentTime()) {
                                    df dfVar = new df(3, null, x85Var.getContext());
                                    dfVar.r(500L);
                                    xcd xcdVar = new xcd();
                                    xcdVar.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i8).sendRequest(xcdVar, new rw0((Object) x85Var, (Object) dfVar, (Object) tk7Var, (Object) qheVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || mfe.h(i8).p()) {
                                    tk7Var.run();
                                    return;
                                }
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    j29 j29Var = new j29(T2, i8, null, null, starGift, x85Var.K0);
                                    vg0 vg0Var2 = new vg0(x85Var.getContext());
                                    nn nnVar = new nn(an.M(160.0f), 4, vg0Var2, false);
                                    vg0Var2.setImageDrawable(nnVar);
                                    vg0Var2.addOnAttachStateChangeListener(new ds1(nnVar, (byte) 1));
                                    nnVar.i(starGift.getDocument(), false);
                                    j29Var.v2 = vg0Var2;
                                    j29Var.show();
                                    nnVar.f();
                                    return;
                                }
                                return;
                            }
                            krd krdVar = x85Var.K0;
                            if (context2 != null) {
                                d01 h = de9.h(1, krdVar, context2, false);
                                LinearLayout j3 = de9.j(context2, 1);
                                j3.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                vg0 vg0Var3 = new vg0(context2);
                                wib.n1(vg0Var3.getImageReceiver(), starGift, e38.p2);
                                j3.addView(vg0Var3, tzg.t(e38.p2, e38.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                kl4.w(textView3, ord.d5, krdVar, 1, 20.0f);
                                de9.p(textView3, 17, null, 2131749835);
                                TextView l2 = de9.l(j3, textView3, tzg.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                l2.setTextSize(1, 14.0f);
                                l2.setTypeface(an.o());
                                l2.setGravity(17);
                                g19.y(l2, ord.k7, krdVar, null, 2131749836);
                                j3.addView(l2, tzg.t(-1, -2, 17, 20, 0, 20, 4));
                                wmd wmdVar = new wmd(context2, krdVar);
                                if (starGift.first_sale_date != 0) {
                                    wmdVar.h(starGift.first_sale_date, qo6.M0(2131749838, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    wmdVar.h(starGift.last_sale_date, qo6.M0(2131749837, null));
                                }
                                wmdVar.g(qo6.M0(2131749834, null), wib.j1(false, "⭐️ ".concat(qo6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    wib.K0(wmdVar, i8, starGift, krdVar);
                                }
                                j3.addView(wmdVar, tzg.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                z71 z71Var = new z71(krdVar, context2, true);
                                z71Var.i(qo6.M0(2131747396, null), false, true);
                                j3.addView(z71Var, tzg.o(-1, 48));
                                h.Q = j3;
                                d01[] d01VarArr = {h};
                                d01VarArr[0].U0 = false;
                                z71Var.setOnClickListener(new g5(d01VarArr, (byte) 6));
                                d01VarArr[0].D();
                                e T3 = LaunchActivity.T();
                                if (!an.S1() && !an.w1(T3)) {
                                    d01VarArr[0].U(T3);
                                }
                                d01VarArr[0].show();
                            }
                        }
                    }
                });
                X0();
                this.S1.O(false);
                S0();
                if (hm0.a(i).c(j)) {
                    W0(true);
                }
                e38.f(i).b(this, e38.s5);
                e38.f(i).b(this, e38.L3);
                e38.f(i).b(this, e38.G0);
                e38.f(i).b(this, e38.O3);
                e38.f(i).b(this, i2);
                this.n1.setTitle(F0());
                e38.i(this.n1.getTitleTextView());
                an.F2(this.n1);
                this.u1 = false;
                ea5 ea5Var = this.Y0;
                wi0 wi0Var = new wi0(ea5Var, new c85(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, tzg.e(-1, 0, 48));
                View view2 = this.w2;
                int i7 = this.v0;
                an.A3(view2, i7, 0, i7, 0);
                View view3 = this.w2;
                view3.setBackground(wi0Var.b(view3));
                this.x2 = new View(context);
                epe epeVar = new epe(-2, this.K0, context, true);
                this.z2 = epeVar;
                epeVar.r = 12;
                int i8 = ord.t6;
                epeVar.i(i8, ord.A6, i8, ord.c6, ord.X5);
                epe epeVar2 = this.z2;
                go0 go0Var = wi0Var.c;
                eo0 c = go0Var.c(epeVar2, null, false);
                c.q(r1g.m(this.K0));
                c.s(an.M(20.0f));
                c.r(an.M(6.0f));
                epeVar2.setBlurredBackground(c);
                this.z2.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
                this.z2.setDelegate(new hk3((Object) this, (byte) 11));
                pga pgaVar = new pga(this, context, new TextPaint(1), (byte) 17);
                this.y2 = pgaVar;
                pgaVar.addView(this.z2, tzg.e(-2, 52, 51));
                this.y2.setVisibility(8);
                frameLayout3.addView(this.y2, tzg.e(-1, 52, 48));
                pga pgaVar2 = this.y2;
                int i9 = this.v0;
                an.A3(pgaVar2, i9, 0, i9, 0);
                n4b n4bVar = new n4b(context, this.K0);
                this.u2 = n4bVar;
                n4bVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(F0());
                this.u2.setTitlesAlpha(f);
                this.u2.setActionBarMenuOnItemClick(new sk2(this, (byte) 21));
                wi0Var.j(frameLayout3, this.m1, this.u2, this.K0);
                n4b n4bVar2 = this.u2;
                int i10 = this.v0;
                an.A3(n4bVar2, i10, 0, i10, 0);
                this.u2.setBackground(null);
                wt9 wt9Var = new wt9(i, this.K0, context);
                eo0 c3 = go0Var.c(wt9Var, null, false);
                c3.q(r1g.m(this.K0));
                c3.s(an.M(23.0f));
                c3.r(an.M(6.0f));
                wt9Var.setBackground(c3);
                m6h.a(wt9Var);
                wt9Var.setOnClickListener(new l75(this, frameLayout3, wt9Var, (byte) 1));
                this.u2.addView(wt9Var, tzg.e(-2, 58, 5));
                ea5Var.i(this.b);
                this.S1.O(false);
            }
            linearLayout2.addView(frameLayout2, tzg.t(-2, -2, 1, 0, 9, 0, 4));
            e38.i(w41Var);
            w41Var.setText(p24.m(an.X2(qo6.a0(null, null, 2131749830, str)), w41Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        b = 9;
        i2 = i6;
        f = 0.0f;
        we4 we4Var2 = new we4(3, false);
        this.b2 = we4Var2;
        we4Var2.O = new rt0(this, (byte) 8);
        this.m1.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        this.m1.setClipToPadding(false);
        this.m1.setClipChildren(false);
        this.m1.setLayoutManager(we4Var2);
        this.m1.setSelectorType(b);
        this.m1.setSelectorDrawableColor(0);
        j85 j85Var2 = new j85();
        this.c2 = j85Var2;
        j85Var2.C = false;
        j85Var2.m = false;
        j85Var2.n(350L);
        j85Var2.o(d93Var);
        j85Var2.D = (byte) 40;
        this.m1.setItemAnimator(j85Var2);
        this.m1.setOnItemClickListener(new co9() { // from class: h85
            /* JADX WARN: Multi-variable type inference failed */
            @Override // co9
            public final void e(int i72, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                x85 x85Var = x85.this;
                uz0 uz0Var = x85Var.c;
                byte b3 = 1;
                lce G = x85Var.S1.G(i72 - 1);
                if (G == null || !G.J(q85.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof p75;
                Context context2 = context;
                int i82 = i;
                qhe qheVar2 = qheVar;
                int i92 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new k85(x85Var, context2, i82, (p75) obj, x85Var.V1, new d85(x85Var, qheVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    jgb jgbVar = x85Var.g2;
                    long j2 = j;
                    if (jgbVar != null && x85Var.k2 == x85Var.i2) {
                        ArrayList arrayList = jgbVar.l;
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
                        if (savedStarGift == null || u98.p(savedStarGift.gift)) {
                            return;
                        }
                        l85 l85Var = new l85(x85Var, x85Var.getContext(), i82, mfe.h(i82).e(), x85Var.K0);
                        l85Var.n2(savedStarGift, null);
                        l85Var.c2(j2, new b9e((Object) x85Var, (Object) l85Var, j2, (Object) qheVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ti0 ti0Var = new ti0();
                            ti0Var.a = true;
                            ti0Var.e = true;
                            m85 m85Var = new m85(j2, starGift.title, starGift.id, x85Var.K0, uz0Var.getViewTreeObserver(), new e85());
                            m85Var.f = new pw1(x85Var, qheVar2, (byte) 26);
                            T.showAsSheet(m85Var, ti0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        t10.V0(context2, x85Var.K0, i82, j2, starGift.id, new d85(x85Var, qheVar2, b3));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new x51(uz0Var, x85Var.K0).R(starGift.getDocument(), an.X2(qo6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        tk7 tk7Var = new tk7((Object) x85Var, (Object) context2, i82, (Object) starGift, (Object) qheVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i82).getCurrentTime()) {
                            df dfVar = new df(3, null, x85Var.getContext());
                            dfVar.r(500L);
                            xcd xcdVar = new xcd();
                            xcdVar.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i82).sendRequest(xcdVar, new rw0((Object) x85Var, (Object) dfVar, (Object) tk7Var, (Object) qheVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || mfe.h(i82).p()) {
                            tk7Var.run();
                            return;
                        }
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            j29 j29Var = new j29(T2, i82, null, null, starGift, x85Var.K0);
                            vg0 vg0Var2 = new vg0(x85Var.getContext());
                            nn nnVar = new nn(an.M(160.0f), 4, vg0Var2, false);
                            vg0Var2.setImageDrawable(nnVar);
                            vg0Var2.addOnAttachStateChangeListener(new ds1(nnVar, (byte) 1));
                            nnVar.i(starGift.getDocument(), false);
                            j29Var.v2 = vg0Var2;
                            j29Var.show();
                            nnVar.f();
                            return;
                        }
                        return;
                    }
                    krd krdVar = x85Var.K0;
                    if (context2 != null) {
                        d01 h = de9.h(1, krdVar, context2, false);
                        LinearLayout j3 = de9.j(context2, 1);
                        j3.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        vg0 vg0Var3 = new vg0(context2);
                        wib.n1(vg0Var3.getImageReceiver(), starGift, e38.p2);
                        j3.addView(vg0Var3, tzg.t(e38.p2, e38.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        kl4.w(textView3, ord.d5, krdVar, 1, 20.0f);
                        de9.p(textView3, 17, null, 2131749835);
                        TextView l2 = de9.l(j3, textView3, tzg.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        l2.setTextSize(1, 14.0f);
                        l2.setTypeface(an.o());
                        l2.setGravity(17);
                        g19.y(l2, ord.k7, krdVar, null, 2131749836);
                        j3.addView(l2, tzg.t(-1, -2, 17, 20, 0, 20, 4));
                        wmd wmdVar = new wmd(context2, krdVar);
                        if (starGift.first_sale_date != 0) {
                            wmdVar.h(starGift.first_sale_date, qo6.M0(2131749838, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            wmdVar.h(starGift.last_sale_date, qo6.M0(2131749837, null));
                        }
                        wmdVar.g(qo6.M0(2131749834, null), wib.j1(false, "⭐️ ".concat(qo6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            wib.K0(wmdVar, i82, starGift, krdVar);
                        }
                        j3.addView(wmdVar, tzg.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        z71 z71Var = new z71(krdVar, context2, true);
                        z71Var.i(qo6.M0(2131747396, null), false, true);
                        j3.addView(z71Var, tzg.o(-1, 48));
                        h.Q = j3;
                        d01[] d01VarArr = {h};
                        d01VarArr[0].U0 = false;
                        z71Var.setOnClickListener(new g5(d01VarArr, (byte) 6));
                        d01VarArr[0].D();
                        e T3 = LaunchActivity.T();
                        if (!an.S1() && !an.w1(T3)) {
                            d01VarArr[0].U(T3);
                        }
                        d01VarArr[0].show();
                    }
                }
            }
        });
        X0();
        this.S1.O(false);
        S0();
        if (hm0.a(i).c(j)) {
        }
        e38.f(i).b(this, e38.s5);
        e38.f(i).b(this, e38.L3);
        e38.f(i).b(this, e38.G0);
        e38.f(i).b(this, e38.O3);
        e38.f(i).b(this, i2);
        this.n1.setTitle(F0());
        e38.i(this.n1.getTitleTextView());
        an.F2(this.n1);
        this.u1 = false;
        ea5 ea5Var2 = this.Y0;
        wi0 wi0Var2 = new wi0(ea5Var2, new c85(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, tzg.e(-1, 0, 48));
        View view22 = this.w2;
        int i72 = this.v0;
        an.A3(view22, i72, 0, i72, 0);
        View view32 = this.w2;
        view32.setBackground(wi0Var2.b(view32));
        this.x2 = new View(context);
        epe epeVar3 = new epe(-2, this.K0, context, true);
        this.z2 = epeVar3;
        epeVar3.r = 12;
        int i82 = ord.t6;
        epeVar3.i(i82, ord.A6, i82, ord.c6, ord.X5);
        epe epeVar22 = this.z2;
        go0 go0Var2 = wi0Var2.c;
        eo0 c4 = go0Var2.c(epeVar22, null, false);
        c4.q(r1g.m(this.K0));
        c4.s(an.M(20.0f));
        c4.r(an.M(6.0f));
        epeVar22.setBlurredBackground(c4);
        this.z2.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
        this.z2.setDelegate(new hk3((Object) this, (byte) 11));
        pga pgaVar3 = new pga(this, context, new TextPaint(1), (byte) 17);
        this.y2 = pgaVar3;
        pgaVar3.addView(this.z2, tzg.e(-2, 52, 51));
        this.y2.setVisibility(8);
        frameLayout32.addView(this.y2, tzg.e(-1, 52, 48));
        pga pgaVar22 = this.y2;
        int i92 = this.v0;
        an.A3(pgaVar22, i92, 0, i92, 0);
        n4b n4bVar3 = new n4b(context, this.K0);
        this.u2 = n4bVar3;
        n4bVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(F0());
        this.u2.setTitlesAlpha(f);
        this.u2.setActionBarMenuOnItemClick(new sk2(this, (byte) 21));
        wi0Var2.j(frameLayout32, this.m1, this.u2, this.K0);
        n4b n4bVar22 = this.u2;
        int i102 = this.v0;
        an.A3(n4bVar22, i102, 0, i102, 0);
        this.u2.setBackground(null);
        wt9 wt9Var2 = new wt9(i, this.K0, context);
        eo0 c32 = go0Var2.c(wt9Var2, null, false);
        c32.q(r1g.m(this.K0));
        c32.s(an.M(23.0f));
        c32.r(an.M(6.0f));
        wt9Var2.setBackground(c32);
        m6h.a(wt9Var2);
        wt9Var2.setOnClickListener(new l75(this, frameLayout32, wt9Var2, (byte) 1));
        this.u2.addView(wt9Var2, tzg.e(-2, 58, 5));
        ea5Var2.i(this.b);
        this.S1.O(false);
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.R1, 0, true, new j35((Object) this, (byte) 3), this.K0);
        this.S1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return this.W1 ? qo6.M0(2131749805, null) : p24.m(qo6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0123  */
    @Override // e11
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        n4b n4bVar = this.u2;
        if (n4bVar == null) {
            return;
        }
        int i2 = an.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, V0() - f2);
        n4bVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / an.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        oo9 oo9Var = this.m1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != oo9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == oo9Var) {
                f = oo9Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.L);
                M = an.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                pga pgaVar = this.y2;
                if (z) {
                    pgaVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == oo9Var) {
                        oo9Var.getClass();
                        this.C2 = RecyclerView.U(view4);
                        f4 = oo9Var.getY() + view4.getY() + an.M(6.0f);
                    }
                    float h = wi0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = oo9Var.getChildCount() > 0 ? oo9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.U(childAt) <= this.C2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    pgaVar.setTranslationY(max2 - an.M(6.0f));
                    pgaVar.setVisibility(0);
                    M = Math.max(M, Math.round(((an.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
                }
                view = this.w2;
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
        this.v2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.L);
        M = an.M(6.0f) + currentActionBarHeight + i2;
        z = this.B2;
        pga pgaVar2 = this.y2;
        if (z) {
        }
        view = this.w2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // e11
    public final void S0() {
        super.S0();
        n4b n4bVar = this.u2;
        if (n4bVar != null) {
            n4bVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, wde wdeVar) {
        boolean z;
        boolean z2;
        long j;
        jgb jgbVar;
        TL_stars.StarGift starGift;
        o2c o2cVar;
        o2c o2cVar2;
        epe epeVar;
        o2c o2cVar3;
        jgb jgbVar2;
        jgb jgbVar3;
        o2c o2cVar4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.W1 || this.V1 < 0 || ((o2cVar4 = this.U1) != null && o2cVar4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(lce.k(this.Y1));
            this.t2 = true;
            arrayList.add(lce.k(this.Z1));
            ArrayList arrayList2 = this.f2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                lce q = lce.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                lce q2 = lce.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                lce q3 = lce.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.f2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = q85.b;
                    lce M = lce.M(q85.class);
                    M.v = 1;
                    M.H = (p75) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        sgb v = sgb.v(this.R1, false);
        ArrayList arrayList4 = this.l2 ? v.J : v.I;
        if (this.U1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new uo1(this, b)).collect(Collectors.toCollection(new vo1((byte) 0)));
        }
        byte b2 = 5;
        if (this.V1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new yi(b2)).collect(Collectors.toCollection(new vo1((byte) 0)));
        }
        if (this.V1 != mfe.h(this.R1).e() && (jgbVar3 = this.g2) != null) {
            ArrayList arrayList5 = jgbVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !u98.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (kq7.w1(this.R1).r4.O2.f || (arrayList4.isEmpty() && ((o2cVar3 = this.U1) == null || o2cVar3.disallow_unique_stargifts || (jgbVar2 = this.g2) == null || jgbVar2.l.isEmpty()))) {
            o2c o2cVar5 = this.U1;
            if (o2cVar5 == null || o2cVar5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(lce.F(an.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(lce.F(an.M(16.0f)));
        } else {
            arrayList.add(lce.k(this.Y1));
        }
        arrayList.add(lce.k(this.a2));
        TreeSet treeSet = new TreeSet();
        o2c o2cVar6 = this.U1;
        if (o2cVar6 == null || !o2cVar6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.i2 = -1;
        this.h2 = -1;
        if (!arrayList4.isEmpty()) {
            this.h2 = arrayList6.size();
            arrayList6.add(qo6.M0(2131749816, null));
        }
        o2c o2cVar7 = this.U1;
        if ((o2cVar7 == null || !o2cVar7.disallow_unique_stargifts) && z2) {
            this.i2 = arrayList6.size();
            arrayList6.add(qo6.M0(2131749812, null));
        }
        this.j2 = arrayList6.size();
        arrayList6.add(qo6.M0(2131749815, null));
        if ((this.m2 || this.o2) && !this.n2) {
            this.k2 = this.j2;
        }
        arrayList.add(lce.n(this.x2, 52));
        this.B2 = true;
        ArrayList arrayList7 = this.A2;
        if (this.z2 != null) {
            if (!arrayList7.equals(arrayList6)) {
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                this.z2.d();
                int i5 = 0;
                while (true) {
                    int size3 = arrayList6.size();
                    epeVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    epeVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                epeVar.b();
                this.y2.requestLayout();
            }
            int currentTabId = this.z2.getCurrentTabId();
            int i6 = this.k2;
            if (currentTabId != i6) {
                this.z2.h(1.0f, i6);
            }
        }
        boolean z3 = this.k2 == this.j2 && !this.W1 && this.V1 >= 0;
        if (z3 == this.E2) {
            j = 0;
        } else {
            this.E2 = z3;
            j = 0;
            ViewPropertyAnimator duration = this.d2.animate().alpha(!z3 ? 1.0f : 0.0f).scaleX(!z3 ? 1.0f : 0.85f).scaleY(!z3 ? 1.0f : 0.85f).setDuration(380L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).start();
            this.e2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(d93Var).start();
        }
        if (this.g2 != null && this.k2 == this.i2) {
            arrayList4 = new ArrayList();
            ArrayList arrayList8 = this.g2.l;
            int size4 = arrayList8.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList8.get(i7);
                i7++;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !u98.p(starGift3)) {
                    arrayList4.add(savedStarGift.gift);
                }
            }
        }
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
            TL_stars.StarGift starGift4 = (TL_stars.StarGift) arrayList4.get(i9);
            int i10 = this.k2;
            if (i10 == this.h2 || i10 == this.i2 || (i10 == this.j2 && (starGift4.availability_resale > j || starGift4.require_premium || starGift4.locked_until_date != 0))) {
                if (starGift4.sold_out || starGift4.availability_resale <= j || i10 == this.j2) {
                    starGift = starGift4;
                } else {
                    lce i11 = q85.i(i10, starGift4, i10 == this.i2, starGift4.limited && (o2cVar2 = this.U1) != null && o2cVar2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.k2;
                arrayList.add(q85.i(i12, starGift, i12 == this.i2, starGift.limited && (o2cVar = this.U1) != null && o2cVar.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.k2;
        int i14 = this.i2;
        if (i13 == i14 && (jgbVar = this.g2) != null && !jgbVar.j) {
            jgbVar.a();
            lce q4 = lce.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            lce q5 = lce.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            lce q6 = lce.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            lce q7 = lce.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            lce q8 = lce.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            lce q9 = lce.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(lce.F(an.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            oo9 oo9Var = this.m1;
            if (i >= oo9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? oo9Var.getHeight() : f;
            }
            View childAt = oo9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return oo9Var.getY() + childAt.getY();
            }
            if (U > 1) {
                f = -3.4028235E38f;
            }
            i++;
        }
    }

    public final void W0(boolean z) {
        this.l2 = z;
        this.S1.O(false);
    }

    public final void X0() {
        List list;
        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption;
        ArrayList arrayList = this.f2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.T1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.T1.size() - 1; size >= 0; size--) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) this.T1.get(size);
                if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption2.currency)) {
                    Iterator it = this.T1.iterator();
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
                    p75 p75Var = new p75(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(p75Var);
                    if (a41.b()) {
                        if (p75Var.f() > j) {
                            j = p75Var.f();
                        }
                    } else if (p75Var.h() != null && vk0.h().j()) {
                        r53 r53Var = new r53();
                        r53Var.c = "inapp";
                        r53Var.b = p75Var.h();
                        arrayList2.add(r53Var.a());
                    }
                }
            }
            if (a41.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((p75) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                vk0.h().o(arrayList2, new c85(this));
            }
        }
        if (arrayList.isEmpty()) {
            jq0.l(this.R1, null, new eq3(this, (byte) 12));
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        if (i == e38.s5) {
            X0();
            return;
        }
        if (i == e38.L3) {
            wde wdeVar2 = this.S1;
            if (wdeVar2 != null) {
                wdeVar2.O(true);
                return;
            }
            return;
        }
        if (i != e38.G0) {
            if (i != e38.O3) {
                if (i == e38.M3 && objArr[1] == this.g2 && (wdeVar = this.S1) != null) {
                    wdeVar.O(true);
                    return;
                }
                return;
            }
            if (this.L) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new x51(this.c, this.K0).s(starGift.sticker, qo6.M0(2131749833, null), an.X2(qo6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            wde wdeVar3 = this.S1;
            if (wdeVar3 != null) {
                wdeVar3.O(true);
                return;
            }
            return;
        }
        if (this.L) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        long j = this.V1;
        if (longValue == j && j > 0) {
            int i3 = this.R1;
            TLRPC.UserFull c2 = kq7.w1(i3).c2(j);
            o2c o2cVar = (j == mfe.h(i3).e() || c2 == null) ? null : c2.disallowed_stargifts;
            this.U1 = o2cVar;
            if (o2cVar != null && o2cVar.disallow_premium_gifts && o2cVar.disallow_unique_stargifts && o2cVar.disallow_limited_stargifts && o2cVar.disallow_unlimited_stargifts) {
                dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    w50.w(qo6.a0(null, null, 2131743191, dm3.s(j)), x51.b0(T), R.raw.error, 36);
                    return;
                }
                return;
            }
            wde wdeVar4 = this.S1;
            if (wdeVar4 != null) {
                wdeVar4.O(true);
            }
        }
        ArrayList arrayList = this.f2;
        if (arrayList == null || arrayList.isEmpty()) {
            X0();
            wde wdeVar5 = this.S1;
            if (wdeVar5 != null) {
                wdeVar5.O(true);
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        e38.f(i).n(this, e38.s5);
        e38.f(i).n(this, e38.L3);
        e38.f(i).n(this, e38.G0);
        e38.f(i).n(this, e38.O3);
        e38.f(i).n(this, e38.M3);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        int i = this.R1;
        if (kq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        o2c o2cVar = this.U1;
        if (o2cVar == null || !o2cVar.disallow_premium_gifts || !o2cVar.disallow_unique_stargifts || !o2cVar.disallow_limited_stargifts || !o2cVar.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            w50.w(qo6.a0(null, null, 2131743191, dm3.s(this.V1)), x51.b0(T), R.raw.error, 36);
        }
    }

    public x85(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
