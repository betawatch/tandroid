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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w45 extends d01 implements uv7 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public l65 D2;
    public boolean E2;
    public final int R1;
    public o4f S1;
    public List T1;
    public lyb U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final a6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final hb4 b2;
    public final h45 c2;
    public final ik d2;
    public final ik e2;
    public final ArrayList f2;
    public final f5b g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public y6b p2;
    public final kd6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final mta u2;
    public final fo0 v2;
    public final View w2;
    public final View x2;
    public final u6a y2;
    public final sff z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0441  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w45(final Context context, final int i, final long j, List list, final d8f d8fVar) {
        super(context, (e) null, false, false, (wie) null);
        h63 h63Var;
        String str;
        int i2;
        int i3;
        this.f2 = new ArrayList();
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        a45 a45Var = new a45(this);
        h63 h63Var2 = h63.h;
        this.v2 = new fo0(0, a45Var, h63Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.R1 = i;
        this.V1 = j;
        boolean z = b6f.h(i).e() == j;
        this.W1 = z;
        this.T1 = list;
        int i4 = aje.V5;
        q0(i4);
        F(i4);
        this.g2 = o5b.v(i, false).D(b6f.h(i).e(), true);
        o5b.v(i, false).U();
        cg0 cg0Var = new cg0(context);
        cg0Var.setImportantForAccessibility(2);
        sd0 sd0Var = new sd0((wie) null);
        if (j > 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            String l = n6f.l(b2);
            this.X1 = l;
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
            rzc c2 = gj7.w1(i).c2(j);
            this.U1 = (j == b6f.h(i).e() || c2 == null) ? null : c2.disallowed_stargifts;
            if (c2 == null) {
                gj7.w1(i).k3(b2, 0, true, null);
            }
            h63Var = h63Var2;
            str = l;
        } else {
            h63Var = h63Var2;
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
            str = O0 == null ? "" : O0.title;
            this.X1 = str;
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
        }
        this.t1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z1 = frameLayout;
        a6 a6Var = new a6(context, (byte) 18);
        this.Y1 = a6Var;
        a6Var.setClipChildren(false);
        a6Var.setClipToPadding(false);
        y6b y6bVar = new y6b(context, 70, 0);
        this.p2 = y6bVar;
        a6Var.addView(y6bVar, nqh.c(-1.0f, -1));
        cg0Var.setRoundRadius(nm.M(42.0f));
        a6Var.addView(cg0Var, nqh.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        cxh.a(cg0Var);
        cg0Var.setOnClickListener(new l00(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, nqh.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        du2.t(textView, 1, 20.0f);
        int i5 = aje.d5;
        cke.X(textView, i5, this.K0);
        textView.setGravity(17);
        linearLayout.addView(textView, nqh.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(ym5.a(textView.getText(), textView.getPaint()));
        kd6 kd6Var = new kd6(context, this.K0);
        int i6 = aje.Rc;
        cke.G(kd6Var, i6, this.K0);
        kd6Var.setTextSize(1, 14.0f);
        cke.X(kd6Var, i5, this.K0);
        kd6Var.setGravity(17);
        kd6Var.setLineSpacing(nm.M(2.33f), 1.0f);
        linearLayout.addView(kd6Var, nqh.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(ki6.M0(2131749952, null));
        kd6Var.setText(TextUtils.concat(nm.X2(ki6.a0(null, null, 2131749951, str)), " ", nm.I2(nm.m2(ki6.M0(2131749950, null), new wq3((byte) 7)), true)));
        kd6Var.setMaxWidth(ym5.a(kd6Var.getText(), kd6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        du2.t(textView2, 1, 20.0f);
        cke.X(textView2, i5, this.K0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, nqh.t(-1, -2, 1, 4, 0, 4, 0));
        ik ikVar = new ik(context, this.K0, (byte) 5);
        this.d2 = ikVar;
        cke.G(ikVar, i6, this.K0);
        ikVar.setTextSize(1, 14.0f);
        cke.X(ikVar, i5, this.K0);
        ikVar.setGravity(17);
        boolean z2 = z;
        ik ikVar2 = new ik(context, this.K0, (byte) 6);
        this.e2 = ikVar2;
        cke.G(ikVar2, i6, this.K0);
        ikVar2.setTextSize(1, 14.0f);
        cke.X(ikVar2, i5, this.K0);
        ikVar2.setGravity(17);
        ikVar2.setAlpha(0.0f);
        ikVar2.setScaleX(0.85f);
        ikVar2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(ikVar, nqh.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(ikVar2, nqh.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(ki6.M0(j < 0 ? 2131749831 : z2 ? 2131749822 : 2131749832, null));
        byte b = 9;
        int i7 = yv7.M3;
        if (z2) {
            linearLayout2.addView(frameLayout2, nqh.t(-2, -2, 1, 0, 9, 0, 4));
            kd6 kd6Var2 = new kd6(context, this.K0);
            cke.G(kd6Var2, i6, this.K0);
            kd6Var2.setTextSize(1, 14.0f);
            cke.X(kd6Var2, i5, this.K0);
            kd6Var2.setGravity(17);
            linearLayout2.addView(kd6Var2, nqh.t(-2, -2, 1, 26, 4, 26, 6));
            ikVar.setText(ki6.M0(2131749821, null));
            i2 = 3;
            kd6Var2.setText(ki6.M0(2131749820, null));
            this.q2 = kd6Var2;
        } else {
            i2 = 3;
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, nqh.t(-1, -2, 1, 0, 9, 0, 6));
                f5b D = o5b.v(i, false).D(j, true);
                i3 = i7;
                mg7 mg7Var = new mg7((Object) this, (Object) D, j, (Object) d8fVar, (Object) context, (byte) 7);
                mg7Var.run();
                ikVar.addOnAttachStateChangeListener(new ge(mg7Var, b));
                if (D.l.size() < 3) {
                    D.a();
                }
                yv7.f(i).h(ikVar, i3, new av1(D, mg7Var, (byte) 27));
                hb4 hb4Var = new hb4(i2, false);
                this.b2 = hb4Var;
                hb4Var.O = new ts0(this, b);
                this.m1.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                this.m1.setClipToPadding(false);
                this.m1.setClipChildren(false);
                this.m1.setLayoutManager(hb4Var);
                this.m1.setSelectorType(9);
                this.m1.setSelectorDrawableColor(0);
                h45 h45Var = new h45();
                this.c2 = h45Var;
                h45Var.C = false;
                h45Var.m = false;
                h45Var.n(350L);
                h45Var.o(h63Var);
                h45Var.D = (byte) 40;
                this.m1.setItemAnimator(h45Var);
                this.m1.setOnItemClickListener(new ye9() { // from class: f45
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // ye9
                    public final void f(int i8, View view) {
                        dmc dmcVar;
                        w45 w45Var = w45.this;
                        uy0 uy0Var = w45Var.c;
                        byte b3 = 1;
                        d3f G = w45Var.S1.G(i8 - 1);
                        if (G == null || !G.J(o45.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof o35;
                        Context context2 = context;
                        int i9 = i;
                        d8f d8fVar2 = d8fVar;
                        int i10 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new i45(w45Var, context2, i9, (o35) obj, w45Var.V1, new b45(w45Var, d8fVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            f5b f5bVar = w45Var.g2;
                            long j2 = j;
                            if (f5bVar != null && w45Var.k2 == w45Var.i2) {
                                ArrayList arrayList = f5bVar.l;
                                int size = arrayList.size();
                                while (true) {
                                    if (i10 >= size) {
                                        dmcVar = null;
                                        break;
                                    }
                                    Object obj2 = arrayList.get(i10);
                                    i10++;
                                    dmc dmcVar2 = (dmc) obj2;
                                    if (dmcVar2.gift.id == starGift.id) {
                                        dmcVar = dmcVar2;
                                        break;
                                    }
                                }
                                if (dmcVar == null || d28.p(dmcVar.gift)) {
                                    return;
                                }
                                j45 j45Var = new j45(w45Var, w45Var.getContext(), i9, b6f.h(i9).e(), w45Var.K0);
                                j45Var.m2(dmcVar, null);
                                j45Var.c2(j2, new yze((Object) w45Var, (Object) j45Var, j2, (Object) d8fVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    ai0 ai0Var = new ai0();
                                    ai0Var.a = true;
                                    ai0Var.e = true;
                                    k45 k45Var = new k45(j2, starGift.title, starGift.id, w45Var.K0, uy0Var.getViewTreeObserver(), new c45());
                                    k45Var.f = new av1(w45Var, d8fVar2, (byte) 26);
                                    T.showAsSheet(k45Var, ai0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                e10.V0(context2, w45Var.K0, i9, j2, starGift.id, new b45(w45Var, d8fVar2, b3));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new u41(uy0Var, w45Var.K0).R(starGift.getDocument(), nm.X2(ki6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                qd7 qd7Var = new qd7((Object) w45Var, (Object) context2, i9, (Object) starGift, (Object) d8fVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i9).getCurrentTime()) {
                                    ze zeVar = new ze(3, null, w45Var.getContext());
                                    zeVar.r(500L);
                                    v4e v4eVar = new v4e();
                                    v4eVar.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i9).sendRequest(v4eVar, new rv0((Object) w45Var, (Object) zeVar, (Object) qd7Var, (Object) d8fVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || b6f.h(i9).p()) {
                                    qd7Var.run();
                                    return;
                                }
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    xt8 xt8Var = new xt8(T2, i9, null, null, starGift, w45Var.K0);
                                    cg0 cg0Var2 = new cg0(w45Var.getContext());
                                    an anVar = new an(nm.M(160.0f), 4, cg0Var2, false);
                                    cg0Var2.setImageDrawable(anVar);
                                    cg0Var2.addOnAttachStateChangeListener(new sq1(anVar, (byte) 1));
                                    anVar.i(starGift.getDocument(), false);
                                    xt8Var.v2 = cg0Var2;
                                    xt8Var.show();
                                    anVar.f();
                                    return;
                                }
                                return;
                            }
                            wie wieVar = w45Var.K0;
                            if (context2 != null) {
                                dz0 h = g59.h(1, wieVar, context2, false);
                                LinearLayout j3 = g59.j(context2, 1);
                                j3.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                cg0 cg0Var3 = new cg0(context2);
                                s7b.n1(cg0Var3.getImageReceiver(), starGift, yv7.p2);
                                j3.addView(cg0Var3, nqh.t(yv7.p2, yv7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                rh4.w(textView3, aje.d5, wieVar, 1, 20.0f);
                                g59.p(textView3, 17, null, 2131749835);
                                TextView l2 = g59.l(j3, textView3, nqh.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                l2.setTextSize(1, 14.0f);
                                l2.setTypeface(nm.o());
                                l2.setGravity(17);
                                vs8.y(l2, aje.k7, wieVar, null, 2131749836);
                                j3.addView(l2, nqh.t(-1, -2, 17, 20, 0, 20, 4));
                                nee neeVar = new nee(context2, wieVar);
                                if (starGift.first_sale_date != 0) {
                                    neeVar.h(starGift.first_sale_date, ki6.M0(2131749838, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    neeVar.h(starGift.last_sale_date, ki6.M0(2131749837, null));
                                }
                                neeVar.g(ki6.M0(2131749834, null), s7b.j1(false, "⭐️ ".concat(ki6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    s7b.K0(neeVar, i9, starGift, wieVar);
                                }
                                j3.addView(neeVar, nqh.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                v61 v61Var = new v61(wieVar, context2, true);
                                v61Var.i(ki6.M0(2131747396, null), false, true);
                                j3.addView(v61Var, nqh.o(-1, 48));
                                h.Q = j3;
                                dz0[] dz0VarArr = {h};
                                dz0VarArr[0].U0 = false;
                                v61Var.setOnClickListener(new g5(dz0VarArr, (byte) 6));
                                dz0VarArr[0].D();
                                e T3 = LaunchActivity.T();
                                if (!nm.S1() && !nm.w1(T3)) {
                                    dz0VarArr[0].U(T3);
                                }
                                dz0VarArr[0].show();
                            }
                        }
                    }
                });
                X0();
                this.S1.O(false);
                S0();
                if (ml0.a(i).c(j)) {
                    W0(true);
                }
                yv7.f(i).b(this, yv7.s5);
                yv7.f(i).b(this, yv7.L3);
                yv7.f(i).b(this, yv7.G0);
                yv7.f(i).b(this, yv7.O3);
                yv7.f(i).b(this, i3);
                this.n1.setTitle(F0());
                yv7.i(this.n1.getTitleTextView());
                nm.F2(this.n1);
                this.u1 = false;
                c65 c65Var = this.Y0;
                di0 di0Var = new di0(c65Var, new a45(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, nqh.e(-1, 0, 48));
                View view2 = this.w2;
                int i8 = this.v0;
                nm.A3(view2, i8, 0, i8, 0);
                View view3 = this.w2;
                view3.setBackground(di0Var.b(view3));
                this.x2 = new View(context);
                sff sffVar = new sff(-2, this.K0, context, true);
                this.z2 = sffVar;
                sffVar.r = 12;
                int i9 = aje.t6;
                sffVar.i(i9, aje.A6, i9, aje.c6, aje.X5);
                sff sffVar2 = this.z2;
                kn0 kn0Var = di0Var.c;
                in0 c = kn0Var.c(sffVar2, null, false);
                c.q(ksg.m(this.K0));
                c.s(nm.M(20.0f));
                c.r(nm.M(6.0f));
                sffVar2.setBlurredBackground(c);
                this.z2.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
                this.z2.setDelegate(new bf3(this, b));
                u6a u6aVar = new u6a(this, context, new TextPaint(1), (byte) 19);
                this.y2 = u6aVar;
                u6aVar.addView(this.z2, nqh.e(-2, 52, 51));
                this.y2.setVisibility(8);
                frameLayout3.addView(this.y2, nqh.e(-1, 52, 48));
                u6a u6aVar2 = this.y2;
                int i10 = this.v0;
                nm.A3(u6aVar2, i10, 0, i10, 0);
                mta mtaVar = new mta(context, this.K0);
                this.u2 = mtaVar;
                mtaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(F0());
                this.u2.setTitlesAlpha(0.0f);
                this.u2.setActionBarMenuOnItemClick(new fi2(this, (byte) 21));
                di0Var.j(frameLayout3, this.m1, this.u2, this.K0);
                mta mtaVar2 = this.u2;
                int i11 = this.v0;
                nm.A3(mtaVar2, i11, 0, i11, 0);
                this.u2.setBackground(null);
                rk9 rk9Var = new rk9(i, this.K0, context);
                in0 c3 = kn0Var.c(rk9Var, null, false);
                c3.q(ksg.m(this.K0));
                c3.s(nm.M(23.0f));
                c3.r(nm.M(6.0f));
                rk9Var.setBackground(c3);
                cxh.a(rk9Var);
                rk9Var.setOnClickListener(new k35(this, frameLayout3, rk9Var, (byte) 1));
                this.u2.addView(rk9Var, nqh.e(-2, 58, 5));
                c65Var.i(this.b);
                this.S1.O(false);
            }
            linearLayout2.addView(frameLayout2, nqh.t(-2, -2, 1, 0, 9, 0, 4));
            yv7.i(ikVar);
            ikVar.setText(nz3.m(nm.X2(ki6.a0(null, null, 2131749830, str)), ikVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i3 = i7;
        hb4 hb4Var2 = new hb4(i2, false);
        this.b2 = hb4Var2;
        hb4Var2.O = new ts0(this, b);
        this.m1.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        this.m1.setClipToPadding(false);
        this.m1.setClipChildren(false);
        this.m1.setLayoutManager(hb4Var2);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        h45 h45Var2 = new h45();
        this.c2 = h45Var2;
        h45Var2.C = false;
        h45Var2.m = false;
        h45Var2.n(350L);
        h45Var2.o(h63Var);
        h45Var2.D = (byte) 40;
        this.m1.setItemAnimator(h45Var2);
        this.m1.setOnItemClickListener(new ye9() { // from class: f45
            /* JADX WARN: Multi-variable type inference failed */
            @Override // ye9
            public final void f(int i82, View view4) {
                dmc dmcVar;
                w45 w45Var = w45.this;
                uy0 uy0Var = w45Var.c;
                byte b3 = 1;
                d3f G = w45Var.S1.G(i82 - 1);
                if (G == null || !G.J(o45.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof o35;
                Context context2 = context;
                int i92 = i;
                d8f d8fVar2 = d8fVar;
                int i102 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new i45(w45Var, context2, i92, (o35) obj, w45Var.V1, new b45(w45Var, d8fVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    f5b f5bVar = w45Var.g2;
                    long j2 = j;
                    if (f5bVar != null && w45Var.k2 == w45Var.i2) {
                        ArrayList arrayList = f5bVar.l;
                        int size = arrayList.size();
                        while (true) {
                            if (i102 >= size) {
                                dmcVar = null;
                                break;
                            }
                            Object obj2 = arrayList.get(i102);
                            i102++;
                            dmc dmcVar2 = (dmc) obj2;
                            if (dmcVar2.gift.id == starGift.id) {
                                dmcVar = dmcVar2;
                                break;
                            }
                        }
                        if (dmcVar == null || d28.p(dmcVar.gift)) {
                            return;
                        }
                        j45 j45Var = new j45(w45Var, w45Var.getContext(), i92, b6f.h(i92).e(), w45Var.K0);
                        j45Var.m2(dmcVar, null);
                        j45Var.c2(j2, new yze((Object) w45Var, (Object) j45Var, j2, (Object) d8fVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ai0 ai0Var = new ai0();
                            ai0Var.a = true;
                            ai0Var.e = true;
                            k45 k45Var = new k45(j2, starGift.title, starGift.id, w45Var.K0, uy0Var.getViewTreeObserver(), new c45());
                            k45Var.f = new av1(w45Var, d8fVar2, (byte) 26);
                            T.showAsSheet(k45Var, ai0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        e10.V0(context2, w45Var.K0, i92, j2, starGift.id, new b45(w45Var, d8fVar2, b3));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new u41(uy0Var, w45Var.K0).R(starGift.getDocument(), nm.X2(ki6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        qd7 qd7Var = new qd7((Object) w45Var, (Object) context2, i92, (Object) starGift, (Object) d8fVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i92).getCurrentTime()) {
                            ze zeVar = new ze(3, null, w45Var.getContext());
                            zeVar.r(500L);
                            v4e v4eVar = new v4e();
                            v4eVar.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i92).sendRequest(v4eVar, new rv0((Object) w45Var, (Object) zeVar, (Object) qd7Var, (Object) d8fVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || b6f.h(i92).p()) {
                            qd7Var.run();
                            return;
                        }
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            xt8 xt8Var = new xt8(T2, i92, null, null, starGift, w45Var.K0);
                            cg0 cg0Var2 = new cg0(w45Var.getContext());
                            an anVar = new an(nm.M(160.0f), 4, cg0Var2, false);
                            cg0Var2.setImageDrawable(anVar);
                            cg0Var2.addOnAttachStateChangeListener(new sq1(anVar, (byte) 1));
                            anVar.i(starGift.getDocument(), false);
                            xt8Var.v2 = cg0Var2;
                            xt8Var.show();
                            anVar.f();
                            return;
                        }
                        return;
                    }
                    wie wieVar = w45Var.K0;
                    if (context2 != null) {
                        dz0 h = g59.h(1, wieVar, context2, false);
                        LinearLayout j3 = g59.j(context2, 1);
                        j3.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        cg0 cg0Var3 = new cg0(context2);
                        s7b.n1(cg0Var3.getImageReceiver(), starGift, yv7.p2);
                        j3.addView(cg0Var3, nqh.t(yv7.p2, yv7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        rh4.w(textView3, aje.d5, wieVar, 1, 20.0f);
                        g59.p(textView3, 17, null, 2131749835);
                        TextView l2 = g59.l(j3, textView3, nqh.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        l2.setTextSize(1, 14.0f);
                        l2.setTypeface(nm.o());
                        l2.setGravity(17);
                        vs8.y(l2, aje.k7, wieVar, null, 2131749836);
                        j3.addView(l2, nqh.t(-1, -2, 17, 20, 0, 20, 4));
                        nee neeVar = new nee(context2, wieVar);
                        if (starGift.first_sale_date != 0) {
                            neeVar.h(starGift.first_sale_date, ki6.M0(2131749838, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            neeVar.h(starGift.last_sale_date, ki6.M0(2131749837, null));
                        }
                        neeVar.g(ki6.M0(2131749834, null), s7b.j1(false, "⭐️ ".concat(ki6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            s7b.K0(neeVar, i92, starGift, wieVar);
                        }
                        j3.addView(neeVar, nqh.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        v61 v61Var = new v61(wieVar, context2, true);
                        v61Var.i(ki6.M0(2131747396, null), false, true);
                        j3.addView(v61Var, nqh.o(-1, 48));
                        h.Q = j3;
                        dz0[] dz0VarArr = {h};
                        dz0VarArr[0].U0 = false;
                        v61Var.setOnClickListener(new g5(dz0VarArr, (byte) 6));
                        dz0VarArr[0].D();
                        e T3 = LaunchActivity.T();
                        if (!nm.S1() && !nm.w1(T3)) {
                            dz0VarArr[0].U(T3);
                        }
                        dz0VarArr[0].show();
                    }
                }
            }
        });
        X0();
        this.S1.O(false);
        S0();
        if (ml0.a(i).c(j)) {
        }
        yv7.f(i).b(this, yv7.s5);
        yv7.f(i).b(this, yv7.L3);
        yv7.f(i).b(this, yv7.G0);
        yv7.f(i).b(this, yv7.O3);
        yv7.f(i).b(this, i3);
        this.n1.setTitle(F0());
        yv7.i(this.n1.getTitleTextView());
        nm.F2(this.n1);
        this.u1 = false;
        c65 c65Var2 = this.Y0;
        di0 di0Var2 = new di0(c65Var2, new a45(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, nqh.e(-1, 0, 48));
        View view22 = this.w2;
        int i82 = this.v0;
        nm.A3(view22, i82, 0, i82, 0);
        View view32 = this.w2;
        view32.setBackground(di0Var2.b(view32));
        this.x2 = new View(context);
        sff sffVar3 = new sff(-2, this.K0, context, true);
        this.z2 = sffVar3;
        sffVar3.r = 12;
        int i92 = aje.t6;
        sffVar3.i(i92, aje.A6, i92, aje.c6, aje.X5);
        sff sffVar22 = this.z2;
        kn0 kn0Var2 = di0Var2.c;
        in0 c4 = kn0Var2.c(sffVar22, null, false);
        c4.q(ksg.m(this.K0));
        c4.s(nm.M(20.0f));
        c4.r(nm.M(6.0f));
        sffVar22.setBlurredBackground(c4);
        this.z2.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        this.z2.setDelegate(new bf3(this, b));
        u6a u6aVar3 = new u6a(this, context, new TextPaint(1), (byte) 19);
        this.y2 = u6aVar3;
        u6aVar3.addView(this.z2, nqh.e(-2, 52, 51));
        this.y2.setVisibility(8);
        frameLayout32.addView(this.y2, nqh.e(-1, 52, 48));
        u6a u6aVar22 = this.y2;
        int i102 = this.v0;
        nm.A3(u6aVar22, i102, 0, i102, 0);
        mta mtaVar3 = new mta(context, this.K0);
        this.u2 = mtaVar3;
        mtaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(F0());
        this.u2.setTitlesAlpha(0.0f);
        this.u2.setActionBarMenuOnItemClick(new fi2(this, (byte) 21));
        di0Var2.j(frameLayout32, this.m1, this.u2, this.K0);
        mta mtaVar22 = this.u2;
        int i112 = this.v0;
        nm.A3(mtaVar22, i112, 0, i112, 0);
        this.u2.setBackground(null);
        rk9 rk9Var2 = new rk9(i, this.K0, context);
        in0 c32 = kn0Var2.c(rk9Var2, null, false);
        c32.q(ksg.m(this.K0));
        c32.s(nm.M(23.0f));
        c32.r(nm.M(6.0f));
        rk9Var2.setBackground(c32);
        cxh.a(rk9Var2);
        rk9Var2.setOnClickListener(new k35(this, frameLayout32, rk9Var2, (byte) 1));
        this.u2.addView(rk9Var2, nqh.e(-2, 58, 5));
        c65Var2.i(this.b);
        this.S1.O(false);
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.R1, 0, true, new iz4((Object) this, (byte) 3), this.K0);
        this.S1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return this.W1 ? ki6.M0(2131749805, null) : nz3.m(ki6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0123  */
    @Override // d01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        mta mtaVar = this.u2;
        if (mtaVar == null) {
            return;
        }
        int i2 = nm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, V0() - f2);
        mtaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / nm.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        kf9 kf9Var = this.m1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != kf9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == kf9Var) {
                f = kf9Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.L);
                M = nm.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                u6a u6aVar = this.y2;
                if (z) {
                    u6aVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == kf9Var) {
                        kf9Var.getClass();
                        this.C2 = RecyclerView.U(view4);
                        f4 = kf9Var.getY() + view4.getY() + nm.M(6.0f);
                    }
                    float h = di0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = kf9Var.getChildCount() > 0 ? kf9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.U(childAt) <= this.C2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    u6aVar.setTranslationY(max2 - nm.M(6.0f));
                    u6aVar.setVisibility(0);
                    M = Math.max(M, Math.round(((nm.M(46.0f) + h) - max) - Math.max(0.0f, max2 - h)));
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
        M = nm.M(6.0f) + currentActionBarHeight + i2;
        z = this.B2;
        u6a u6aVar2 = this.y2;
        if (z) {
        }
        view = this.w2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // d01
    public final void S0() {
        super.S0();
        mta mtaVar = this.u2;
        if (mtaVar != null) {
            mtaVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, o4f o4fVar) {
        boolean z;
        boolean z2;
        long j;
        f5b f5bVar;
        TL_stars.StarGift starGift;
        lyb lybVar;
        lyb lybVar2;
        sff sffVar;
        lyb lybVar3;
        f5b f5bVar2;
        f5b f5bVar3;
        lyb lybVar4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.W1 || this.V1 < 0 || ((lybVar4 = this.U1) != null && lybVar4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(d3f.k(this.Y1));
            this.t2 = true;
            arrayList.add(d3f.k(this.Z1));
            ArrayList arrayList2 = this.f2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                d3f q = d3f.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                d3f q2 = d3f.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                d3f q3 = d3f.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.f2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = o45.b;
                    d3f M = d3f.M(o45.class);
                    M.v = 1;
                    M.H = (o35) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        o5b v = o5b.v(this.R1, false);
        ArrayList arrayList4 = this.l2 ? v.J : v.I;
        if (this.U1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new jn1(this, b)).collect(Collectors.toCollection(new kn1((byte) 0)));
        }
        byte b2 = 5;
        if (this.V1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new nf(b2)).collect(Collectors.toCollection(new kn1((byte) 0)));
        }
        if (this.V1 != b6f.h(this.R1).e() && (f5bVar3 = this.g2) != null) {
            ArrayList arrayList5 = f5bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((dmc) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !d28.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (gj7.w1(this.R1).r4.N2.f || (arrayList4.isEmpty() && ((lybVar3 = this.U1) == null || lybVar3.disallow_unique_stargifts || (f5bVar2 = this.g2) == null || f5bVar2.l.isEmpty()))) {
            lyb lybVar5 = this.U1;
            if (lybVar5 == null || lybVar5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(d3f.F(nm.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(d3f.F(nm.M(16.0f)));
        } else {
            arrayList.add(d3f.k(this.Y1));
        }
        arrayList.add(d3f.k(this.a2));
        TreeSet treeSet = new TreeSet();
        lyb lybVar6 = this.U1;
        if (lybVar6 == null || !lybVar6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.i2 = -1;
        this.h2 = -1;
        if (!arrayList4.isEmpty()) {
            this.h2 = arrayList6.size();
            arrayList6.add(ki6.M0(2131749816, null));
        }
        lyb lybVar7 = this.U1;
        if ((lybVar7 == null || !lybVar7.disallow_unique_stargifts) && z2) {
            this.i2 = arrayList6.size();
            arrayList6.add(ki6.M0(2131749812, null));
        }
        this.j2 = arrayList6.size();
        arrayList6.add(ki6.M0(2131749815, null));
        if ((this.m2 || this.o2) && !this.n2) {
            this.k2 = this.j2;
        }
        arrayList.add(d3f.n(this.x2, 52));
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
                    sffVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    sffVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                sffVar.b();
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
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).start();
            this.e2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(h63Var).start();
        }
        if (this.g2 != null && this.k2 == this.i2) {
            arrayList4 = new ArrayList();
            ArrayList arrayList8 = this.g2.l;
            int size4 = arrayList8.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList8.get(i7);
                i7++;
                dmc dmcVar = (dmc) obj3;
                TL_stars.StarGift starGift3 = dmcVar.gift;
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !d28.p(starGift3)) {
                    arrayList4.add(dmcVar.gift);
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
                    d3f i11 = o45.i(i10, starGift4, i10 == this.i2, starGift4.limited && (lybVar2 = this.U1) != null && lybVar2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.k2;
                arrayList.add(o45.i(i12, starGift, i12 == this.i2, starGift.limited && (lybVar = this.U1) != null && lybVar.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.k2;
        int i14 = this.i2;
        if (i13 == i14 && (f5bVar = this.g2) != null && !f5bVar.j) {
            f5bVar.a();
            d3f q4 = d3f.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            d3f q5 = d3f.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            d3f q6 = d3f.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            d3f q7 = d3f.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            d3f q8 = d3f.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            d3f q9 = d3f.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(d3f.F(nm.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            kf9 kf9Var = this.m1;
            if (i >= kf9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? kf9Var.getHeight() : f;
            }
            View childAt = kf9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return kf9Var.getY() + childAt.getY();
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
        ckc ckcVar;
        ArrayList arrayList = this.f2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.T1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.T1.size() - 1; size >= 0; size--) {
                ckc ckcVar2 = (ckc) this.T1.get(size);
                if (!"XTR".equalsIgnoreCase(ckcVar2.currency)) {
                    Iterator it = this.T1.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            ckcVar = null;
                            break;
                        }
                        ckcVar = (ckc) it.next();
                        if (ckcVar != ckcVar2 && "XTR".equalsIgnoreCase(ckcVar.currency) && ckcVar.months == ckcVar2.months) {
                            break;
                        }
                    }
                    o35 o35Var = new o35(ckcVar2, ckcVar);
                    arrayList.add(o35Var);
                    if (y21.b()) {
                        if (o35Var.f() > j) {
                            j = o35Var.f();
                        }
                    } else if (o35Var.h() != null && ck0.h().j()) {
                        q75 q75Var = new q75();
                        q75Var.b = "inapp";
                        q75Var.a = o35Var.h();
                        arrayList2.add(q75Var.a());
                    }
                }
            }
            if (y21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((o35) obj).f = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                ck0.h().o(arrayList2, new a45(this));
            }
        }
        if (arrayList.isEmpty()) {
            mp0.l(this.R1, null, new en3(this, (byte) 12));
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        if (i == yv7.s5) {
            X0();
            return;
        }
        if (i == yv7.L3) {
            o4f o4fVar2 = this.S1;
            if (o4fVar2 != null) {
                o4fVar2.O(true);
                return;
            }
            return;
        }
        if (i != yv7.G0) {
            if (i != yv7.O3) {
                if (i == yv7.M3 && objArr[1] == this.g2 && (o4fVar = this.S1) != null) {
                    o4fVar.O(true);
                    return;
                }
                return;
            }
            if (this.L) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new u41(this.c, this.K0).s(starGift.sticker, ki6.M0(2131749833, null), nm.X2(ki6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            o4f o4fVar3 = this.S1;
            if (o4fVar3 != null) {
                o4fVar3.O(true);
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
            rzc c2 = gj7.w1(i3).c2(j);
            lyb lybVar = (j == b6f.h(i3).e() || c2 == null) ? null : c2.disallowed_stargifts;
            this.U1 = lybVar;
            if (lybVar != null && lybVar.disallow_premium_gifts && lybVar.disallow_unique_stargifts && lybVar.disallow_limited_stargifts && lybVar.disallow_unlimited_stargifts) {
                dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    h50.w(ki6.a0(null, null, 2131743191, fj3.s(j)), u41.b0(T), R.raw.error, 36);
                    return;
                }
                return;
            }
            o4f o4fVar4 = this.S1;
            if (o4fVar4 != null) {
                o4fVar4.O(true);
            }
        }
        ArrayList arrayList = this.f2;
        if (arrayList == null || arrayList.isEmpty()) {
            X0();
            o4f o4fVar5 = this.S1;
            if (o4fVar5 != null) {
                o4fVar5.O(true);
            }
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        yv7.f(i).n(this, yv7.s5);
        yv7.f(i).n(this, yv7.L3);
        yv7.f(i).n(this, yv7.G0);
        yv7.f(i).n(this, yv7.O3);
        yv7.f(i).n(this, yv7.M3);
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        int i = this.R1;
        if (gj7.w1(i).B2()) {
            jog.b(i);
            return;
        }
        lyb lybVar = this.U1;
        if (lybVar == null || !lybVar.disallow_premium_gifts || !lybVar.disallow_unique_stargifts || !lybVar.disallow_limited_stargifts || !lybVar.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            h50.w(ki6.a0(null, null, 2131743191, fj3.s(this.V1)), u41.b0(T), R.raw.error, 36);
        }
    }

    public w45(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
