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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x45 extends d01 implements ax7 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public m65 D2;
    public boolean E2;
    public final int R1;
    public f8f S1;
    public List T1;
    public t0c U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final a6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final ib4 b2;
    public final i45 c2;
    public final ik d2;
    public final ik e2;
    public final ArrayList f2;
    public final y6b g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public r8b p2;
    public final od6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final gva u2;
    public final fo0 v2;
    public final View w2;
    public final View x2;
    public final p8a y2;
    public final pjf z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0441  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x45(final Context context, final int i, final long j, List list, final ubf ubfVar) {
        super(context, (e) null, false, false, (ule) null);
        i63 i63Var;
        String str;
        int i2;
        int i3;
        this.f2 = new ArrayList();
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        b45 b45Var = new b45(this);
        i63 i63Var2 = i63.h;
        this.v2 = new fo0(0, b45Var, i63Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.R1 = i;
        this.V1 = j;
        boolean z = t9f.h(i).e() == j;
        this.W1 = z;
        this.T1 = list;
        int i4 = yle.V5;
        q0(i4);
        F(i4);
        this.g2 = h7b.v(i, false).D(t9f.h(i).e(), true);
        h7b.v(i, false).U();
        cg0 cg0Var = new cg0(context);
        cg0Var.setImportantForAccessibility(2);
        sd0 sd0Var = new sd0((ule) null);
        if (j > 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            String l = faf.l(b2);
            this.X1 = l;
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
            l2d c2 = mk7.w1(i).c2(j);
            this.U1 = (j == t9f.h(i).e() || c2 == null) ? null : c2.disallowed_stargifts;
            if (c2 == null) {
                mk7.w1(i).i3(b2, 0, true, null);
            }
            i63Var = i63Var2;
            str = l;
        } else {
            i63Var = i63Var2;
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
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
        r8b r8bVar = new r8b(context, 70, 0);
        this.p2 = r8bVar;
        a6Var.addView(r8bVar, euh.c(-1.0f, -1));
        cg0Var.setRoundRadius(nm.M(42.0f));
        a6Var.addView(cg0Var, euh.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        u0i.a(cg0Var);
        cg0Var.setOnClickListener(new l00(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, euh.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        eu2.t(textView, 1, 20.0f);
        int i5 = yle.d5;
        ane.X(textView, i5, this.K0);
        textView.setGravity(17);
        linearLayout.addView(textView, euh.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(an5.a(textView.getText(), textView.getPaint()));
        od6 od6Var = new od6(context, this.K0);
        int i6 = yle.Rc;
        ane.G(od6Var, i6, this.K0);
        od6Var.setTextSize(1, 14.0f);
        ane.X(od6Var, i5, this.K0);
        od6Var.setGravity(17);
        od6Var.setLineSpacing(nm.M(2.33f), 1.0f);
        linearLayout.addView(od6Var, euh.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(fj6.M0(2131749952, null));
        od6Var.setText(TextUtils.concat(nm.X2(fj6.a0(null, null, 2131749951, str)), " ", nm.I2(nm.m2(fj6.M0(2131749950, null), new xq3((byte) 7)), true)));
        od6Var.setMaxWidth(an5.a(od6Var.getText(), od6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        eu2.t(textView2, 1, 20.0f);
        ane.X(textView2, i5, this.K0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, euh.t(-1, -2, 1, 4, 0, 4, 0));
        ik ikVar = new ik(context, this.K0, (byte) 5);
        this.d2 = ikVar;
        ane.G(ikVar, i6, this.K0);
        ikVar.setTextSize(1, 14.0f);
        ane.X(ikVar, i5, this.K0);
        ikVar.setGravity(17);
        boolean z2 = z;
        ik ikVar2 = new ik(context, this.K0, (byte) 6);
        this.e2 = ikVar2;
        ane.G(ikVar2, i6, this.K0);
        ikVar2.setTextSize(1, 14.0f);
        ane.X(ikVar2, i5, this.K0);
        ikVar2.setGravity(17);
        ikVar2.setAlpha(0.0f);
        ikVar2.setScaleX(0.85f);
        ikVar2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(ikVar, euh.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(ikVar2, euh.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(fj6.M0(j < 0 ? 2131749831 : z2 ? 2131749822 : 2131749832, null));
        byte b = 9;
        int i7 = ex7.M3;
        if (z2) {
            linearLayout2.addView(frameLayout2, euh.t(-2, -2, 1, 0, 9, 0, 4));
            od6 od6Var2 = new od6(context, this.K0);
            ane.G(od6Var2, i6, this.K0);
            od6Var2.setTextSize(1, 14.0f);
            ane.X(od6Var2, i5, this.K0);
            od6Var2.setGravity(17);
            linearLayout2.addView(od6Var2, euh.t(-2, -2, 1, 26, 4, 26, 6));
            ikVar.setText(fj6.M0(2131749821, null));
            i2 = 3;
            od6Var2.setText(fj6.M0(2131749820, null));
            this.q2 = od6Var2;
        } else {
            i2 = 3;
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, euh.t(-1, -2, 1, 0, 9, 0, 6));
                y6b D = h7b.v(i, false).D(j, true);
                i3 = i7;
                sh7 sh7Var = new sh7((Object) this, (Object) D, j, (Object) ubfVar, (Object) context, (byte) 7);
                sh7Var.run();
                ikVar.addOnAttachStateChangeListener(new ge(sh7Var, b));
                if (D.l.size() < 3) {
                    D.a();
                }
                ex7.f(i).h(ikVar, i3, new ox1(D, sh7Var, (byte) 26));
                ib4 ib4Var = new ib4(i2, false);
                this.b2 = ib4Var;
                ib4Var.O = new ts0(this, b);
                this.m1.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                this.m1.setClipToPadding(false);
                this.m1.setClipChildren(false);
                this.m1.setLayoutManager(ib4Var);
                this.m1.setSelectorType(9);
                this.m1.setSelectorDrawableColor(0);
                i45 i45Var = new i45();
                this.c2 = i45Var;
                i45Var.C = false;
                i45Var.m = false;
                i45Var.n(350L);
                i45Var.o(i63Var);
                i45Var.D = (byte) 40;
                this.m1.setItemAnimator(i45Var);
                this.m1.setOnItemClickListener(new qg9() { // from class: g45
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // qg9
                    public final void f(int i8, View view) {
                        voc vocVar;
                        x45 x45Var = x45.this;
                        uy0 uy0Var = x45Var.c;
                        byte b3 = 1;
                        v6f G = x45Var.S1.G(i8 - 1);
                        if (G == null || !G.J(p45.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof p35;
                        Context context2 = context;
                        int i9 = i;
                        ubf ubfVar2 = ubfVar;
                        int i10 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new j45(x45Var, context2, i9, (p35) obj, x45Var.V1, new c45(x45Var, ubfVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            y6b y6bVar = x45Var.g2;
                            long j2 = j;
                            if (y6bVar != null && x45Var.k2 == x45Var.i2) {
                                ArrayList arrayList = y6bVar.l;
                                int size = arrayList.size();
                                while (true) {
                                    if (i10 >= size) {
                                        vocVar = null;
                                        break;
                                    }
                                    Object obj2 = arrayList.get(i10);
                                    i10++;
                                    voc vocVar2 = (voc) obj2;
                                    if (vocVar2.gift.id == starGift.id) {
                                        vocVar = vocVar2;
                                        break;
                                    }
                                }
                                if (vocVar == null || v38.p(vocVar.gift)) {
                                    return;
                                }
                                k45 k45Var = new k45(x45Var, x45Var.getContext(), i9, t9f.h(i9).e(), x45Var.K0);
                                k45Var.m2(vocVar, null);
                                k45Var.c2(j2, new k3f((Object) x45Var, (Object) k45Var, j2, (Object) ubfVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    ai0 ai0Var = new ai0();
                                    ai0Var.a = true;
                                    ai0Var.e = true;
                                    l45 l45Var = new l45(j2, starGift.title, starGift.id, x45Var.K0, uy0Var.getViewTreeObserver(), new d45());
                                    l45Var.f = new ox1(x45Var, ubfVar2, (byte) 25);
                                    T.showAsSheet(l45Var, ai0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                e10.V0(context2, x45Var.K0, i9, j2, starGift.id, new c45(x45Var, ubfVar2, b3));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new v41(uy0Var, x45Var.K0).R(starGift.getDocument(), nm.X2(fj6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                xe7 xe7Var = new xe7((Object) x45Var, (Object) context2, i9, (Object) starGift, (Object) ubfVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i9).getCurrentTime()) {
                                    ze zeVar = new ze(3, null, x45Var.getContext());
                                    zeVar.r(500L);
                                    s7e s7eVar = new s7e();
                                    s7eVar.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i9).sendRequest(s7eVar, new rv0((Object) x45Var, (Object) zeVar, (Object) xe7Var, (Object) ubfVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || t9f.h(i9).p()) {
                                    xe7Var.run();
                                    return;
                                }
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    pv8 pv8Var = new pv8(T2, i9, null, null, starGift, x45Var.K0);
                                    cg0 cg0Var2 = new cg0(x45Var.getContext());
                                    an anVar = new an(nm.M(160.0f), 4, cg0Var2, false);
                                    cg0Var2.setImageDrawable(anVar);
                                    cg0Var2.addOnAttachStateChangeListener(new uq1(anVar, (byte) 1));
                                    anVar.i(starGift.getDocument(), false);
                                    pv8Var.v2 = cg0Var2;
                                    pv8Var.show();
                                    anVar.f();
                                    return;
                                }
                                return;
                            }
                            ule uleVar = x45Var.K0;
                            if (context2 != null) {
                                dz0 h = y69.h(1, uleVar, context2, false);
                                LinearLayout j3 = y69.j(context2, 1);
                                j3.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                cg0 cg0Var3 = new cg0(context2);
                                l9b.n1(cg0Var3.getImageReceiver(), starGift, ex7.p2);
                                j3.addView(cg0Var3, euh.t(ex7.p2, ex7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                sh4.w(textView3, yle.d5, uleVar, 1, 20.0f);
                                y69.p(textView3, 17, null, 2131749835);
                                TextView l2 = y69.l(j3, textView3, euh.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                l2.setTextSize(1, 14.0f);
                                l2.setTypeface(nm.o());
                                l2.setGravity(17);
                                nu8.y(l2, yle.k7, uleVar, null, 2131749836);
                                j3.addView(l2, euh.t(-1, -2, 17, 20, 0, 20, 4));
                                jhe jheVar = new jhe(context2, uleVar);
                                if (starGift.first_sale_date != 0) {
                                    jheVar.h(starGift.first_sale_date, fj6.M0(2131749838, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    jheVar.h(starGift.last_sale_date, fj6.M0(2131749837, null));
                                }
                                jheVar.g(fj6.M0(2131749834, null), l9b.j1(false, "⭐️ ".concat(fj6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    l9b.K0(jheVar, i9, starGift, uleVar);
                                }
                                j3.addView(jheVar, euh.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                w61 w61Var = new w61(uleVar, context2, true);
                                w61Var.i(fj6.M0(2131747363, null), false, true);
                                j3.addView(w61Var, euh.o(-1, 48));
                                h.Q = j3;
                                dz0[] dz0VarArr = {h};
                                dz0VarArr[0].U0 = false;
                                w61Var.setOnClickListener(new g5(dz0VarArr, (byte) 6));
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
                ex7.f(i).b(this, ex7.s5);
                ex7.f(i).b(this, ex7.L3);
                ex7.f(i).b(this, ex7.G0);
                ex7.f(i).b(this, ex7.O3);
                ex7.f(i).b(this, i3);
                this.n1.setTitle(F0());
                ex7.i(this.n1.getTitleTextView());
                nm.F2(this.n1);
                this.u1 = false;
                d65 d65Var = this.Y0;
                di0 di0Var = new di0(d65Var, new b45(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, euh.e(-1, 0, 48));
                View view2 = this.w2;
                int i8 = this.v0;
                nm.A3(view2, i8, 0, i8, 0);
                View view3 = this.w2;
                view3.setBackground(di0Var.b(view3));
                this.x2 = new View(context);
                pjf pjfVar = new pjf(-2, this.K0, context, true);
                this.z2 = pjfVar;
                pjfVar.r = 12;
                int i9 = yle.t6;
                pjfVar.i(i9, yle.A6, i9, yle.c6, yle.X5);
                pjf pjfVar2 = this.z2;
                kn0 kn0Var = di0Var.c;
                in0 c = kn0Var.c(pjfVar2, null, false);
                c.q(awg.m(this.K0));
                c.s(nm.M(20.0f));
                c.r(nm.M(6.0f));
                pjfVar2.setBlurredBackground(c);
                this.z2.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
                this.z2.setDelegate(new cf3(this, b));
                p8a p8aVar = new p8a(this, context, new TextPaint(1), (byte) 19);
                this.y2 = p8aVar;
                p8aVar.addView(this.z2, euh.e(-2, 52, 51));
                this.y2.setVisibility(8);
                frameLayout3.addView(this.y2, euh.e(-1, 52, 48));
                p8a p8aVar2 = this.y2;
                int i10 = this.v0;
                nm.A3(p8aVar2, i10, 0, i10, 0);
                gva gvaVar = new gva(context, this.K0);
                this.u2 = gvaVar;
                gvaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(F0());
                this.u2.setTitlesAlpha(0.0f);
                this.u2.setActionBarMenuOnItemClick(new gi2(this, (byte) 21));
                di0Var.j(frameLayout3, this.m1, this.u2, this.K0);
                gva gvaVar2 = this.u2;
                int i11 = this.v0;
                nm.A3(gvaVar2, i11, 0, i11, 0);
                this.u2.setBackground(null);
                jm9 jm9Var = new jm9(i, this.K0, context);
                in0 c3 = kn0Var.c(jm9Var, null, false);
                c3.q(awg.m(this.K0));
                c3.s(nm.M(23.0f));
                c3.r(nm.M(6.0f));
                jm9Var.setBackground(c3);
                u0i.a(jm9Var);
                jm9Var.setOnClickListener(new l35(this, frameLayout3, jm9Var, (byte) 1));
                this.u2.addView(jm9Var, euh.e(-2, 58, 5));
                d65Var.i(this.b);
                this.S1.O(false);
            }
            linearLayout2.addView(frameLayout2, euh.t(-2, -2, 1, 0, 9, 0, 4));
            ex7.i(ikVar);
            ikVar.setText(oz3.m(nm.X2(fj6.a0(null, null, 2131749830, str)), ikVar.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i3 = i7;
        ib4 ib4Var2 = new ib4(i2, false);
        this.b2 = ib4Var2;
        ib4Var2.O = new ts0(this, b);
        this.m1.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        this.m1.setClipToPadding(false);
        this.m1.setClipChildren(false);
        this.m1.setLayoutManager(ib4Var2);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        i45 i45Var2 = new i45();
        this.c2 = i45Var2;
        i45Var2.C = false;
        i45Var2.m = false;
        i45Var2.n(350L);
        i45Var2.o(i63Var);
        i45Var2.D = (byte) 40;
        this.m1.setItemAnimator(i45Var2);
        this.m1.setOnItemClickListener(new qg9() { // from class: g45
            /* JADX WARN: Multi-variable type inference failed */
            @Override // qg9
            public final void f(int i82, View view4) {
                voc vocVar;
                x45 x45Var = x45.this;
                uy0 uy0Var = x45Var.c;
                byte b3 = 1;
                v6f G = x45Var.S1.G(i82 - 1);
                if (G == null || !G.J(p45.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof p35;
                Context context2 = context;
                int i92 = i;
                ubf ubfVar2 = ubfVar;
                int i102 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new j45(x45Var, context2, i92, (p35) obj, x45Var.V1, new c45(x45Var, ubfVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    y6b y6bVar = x45Var.g2;
                    long j2 = j;
                    if (y6bVar != null && x45Var.k2 == x45Var.i2) {
                        ArrayList arrayList = y6bVar.l;
                        int size = arrayList.size();
                        while (true) {
                            if (i102 >= size) {
                                vocVar = null;
                                break;
                            }
                            Object obj2 = arrayList.get(i102);
                            i102++;
                            voc vocVar2 = (voc) obj2;
                            if (vocVar2.gift.id == starGift.id) {
                                vocVar = vocVar2;
                                break;
                            }
                        }
                        if (vocVar == null || v38.p(vocVar.gift)) {
                            return;
                        }
                        k45 k45Var = new k45(x45Var, x45Var.getContext(), i92, t9f.h(i92).e(), x45Var.K0);
                        k45Var.m2(vocVar, null);
                        k45Var.c2(j2, new k3f((Object) x45Var, (Object) k45Var, j2, (Object) ubfVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ai0 ai0Var = new ai0();
                            ai0Var.a = true;
                            ai0Var.e = true;
                            l45 l45Var = new l45(j2, starGift.title, starGift.id, x45Var.K0, uy0Var.getViewTreeObserver(), new d45());
                            l45Var.f = new ox1(x45Var, ubfVar2, (byte) 25);
                            T.showAsSheet(l45Var, ai0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        e10.V0(context2, x45Var.K0, i92, j2, starGift.id, new c45(x45Var, ubfVar2, b3));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new v41(uy0Var, x45Var.K0).R(starGift.getDocument(), nm.X2(fj6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        xe7 xe7Var = new xe7((Object) x45Var, (Object) context2, i92, (Object) starGift, (Object) ubfVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i92).getCurrentTime()) {
                            ze zeVar = new ze(3, null, x45Var.getContext());
                            zeVar.r(500L);
                            s7e s7eVar = new s7e();
                            s7eVar.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i92).sendRequest(s7eVar, new rv0((Object) x45Var, (Object) zeVar, (Object) xe7Var, (Object) ubfVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || t9f.h(i92).p()) {
                            xe7Var.run();
                            return;
                        }
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            pv8 pv8Var = new pv8(T2, i92, null, null, starGift, x45Var.K0);
                            cg0 cg0Var2 = new cg0(x45Var.getContext());
                            an anVar = new an(nm.M(160.0f), 4, cg0Var2, false);
                            cg0Var2.setImageDrawable(anVar);
                            cg0Var2.addOnAttachStateChangeListener(new uq1(anVar, (byte) 1));
                            anVar.i(starGift.getDocument(), false);
                            pv8Var.v2 = cg0Var2;
                            pv8Var.show();
                            anVar.f();
                            return;
                        }
                        return;
                    }
                    ule uleVar = x45Var.K0;
                    if (context2 != null) {
                        dz0 h = y69.h(1, uleVar, context2, false);
                        LinearLayout j3 = y69.j(context2, 1);
                        j3.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        cg0 cg0Var3 = new cg0(context2);
                        l9b.n1(cg0Var3.getImageReceiver(), starGift, ex7.p2);
                        j3.addView(cg0Var3, euh.t(ex7.p2, ex7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        sh4.w(textView3, yle.d5, uleVar, 1, 20.0f);
                        y69.p(textView3, 17, null, 2131749835);
                        TextView l2 = y69.l(j3, textView3, euh.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        l2.setTextSize(1, 14.0f);
                        l2.setTypeface(nm.o());
                        l2.setGravity(17);
                        nu8.y(l2, yle.k7, uleVar, null, 2131749836);
                        j3.addView(l2, euh.t(-1, -2, 17, 20, 0, 20, 4));
                        jhe jheVar = new jhe(context2, uleVar);
                        if (starGift.first_sale_date != 0) {
                            jheVar.h(starGift.first_sale_date, fj6.M0(2131749838, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            jheVar.h(starGift.last_sale_date, fj6.M0(2131749837, null));
                        }
                        jheVar.g(fj6.M0(2131749834, null), l9b.j1(false, "⭐️ ".concat(fj6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            l9b.K0(jheVar, i92, starGift, uleVar);
                        }
                        j3.addView(jheVar, euh.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        w61 w61Var = new w61(uleVar, context2, true);
                        w61Var.i(fj6.M0(2131747363, null), false, true);
                        j3.addView(w61Var, euh.o(-1, 48));
                        h.Q = j3;
                        dz0[] dz0VarArr = {h};
                        dz0VarArr[0].U0 = false;
                        w61Var.setOnClickListener(new g5(dz0VarArr, (byte) 6));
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
        ex7.f(i).b(this, ex7.s5);
        ex7.f(i).b(this, ex7.L3);
        ex7.f(i).b(this, ex7.G0);
        ex7.f(i).b(this, ex7.O3);
        ex7.f(i).b(this, i3);
        this.n1.setTitle(F0());
        ex7.i(this.n1.getTitleTextView());
        nm.F2(this.n1);
        this.u1 = false;
        d65 d65Var2 = this.Y0;
        di0 di0Var2 = new di0(d65Var2, new b45(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, euh.e(-1, 0, 48));
        View view22 = this.w2;
        int i82 = this.v0;
        nm.A3(view22, i82, 0, i82, 0);
        View view32 = this.w2;
        view32.setBackground(di0Var2.b(view32));
        this.x2 = new View(context);
        pjf pjfVar3 = new pjf(-2, this.K0, context, true);
        this.z2 = pjfVar3;
        pjfVar3.r = 12;
        int i92 = yle.t6;
        pjfVar3.i(i92, yle.A6, i92, yle.c6, yle.X5);
        pjf pjfVar22 = this.z2;
        kn0 kn0Var2 = di0Var2.c;
        in0 c4 = kn0Var2.c(pjfVar22, null, false);
        c4.q(awg.m(this.K0));
        c4.s(nm.M(20.0f));
        c4.r(nm.M(6.0f));
        pjfVar22.setBlurredBackground(c4);
        this.z2.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        this.z2.setDelegate(new cf3(this, b));
        p8a p8aVar3 = new p8a(this, context, new TextPaint(1), (byte) 19);
        this.y2 = p8aVar3;
        p8aVar3.addView(this.z2, euh.e(-2, 52, 51));
        this.y2.setVisibility(8);
        frameLayout32.addView(this.y2, euh.e(-1, 52, 48));
        p8a p8aVar22 = this.y2;
        int i102 = this.v0;
        nm.A3(p8aVar22, i102, 0, i102, 0);
        gva gvaVar3 = new gva(context, this.K0);
        this.u2 = gvaVar3;
        gvaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(F0());
        this.u2.setTitlesAlpha(0.0f);
        this.u2.setActionBarMenuOnItemClick(new gi2(this, (byte) 21));
        di0Var2.j(frameLayout32, this.m1, this.u2, this.K0);
        gva gvaVar22 = this.u2;
        int i112 = this.v0;
        nm.A3(gvaVar22, i112, 0, i112, 0);
        this.u2.setBackground(null);
        jm9 jm9Var2 = new jm9(i, this.K0, context);
        in0 c32 = kn0Var2.c(jm9Var2, null, false);
        c32.q(awg.m(this.K0));
        c32.s(nm.M(23.0f));
        c32.r(nm.M(6.0f));
        jm9Var2.setBackground(c32);
        u0i.a(jm9Var2);
        jm9Var2.setOnClickListener(new l35(this, frameLayout32, jm9Var2, (byte) 1));
        this.u2.addView(jm9Var2, euh.e(-2, 58, 5));
        d65Var2.i(this.b);
        this.S1.O(false);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.R1, 0, true, new jz4((Object) this, (byte) 3), this.K0);
        this.S1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return this.W1 ? fj6.M0(2131749805, null) : oz3.m(fj6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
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
        gva gvaVar = this.u2;
        if (gvaVar == null) {
            return;
        }
        int i2 = nm.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, V0() - f2);
        gvaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / nm.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        ch9 ch9Var = this.m1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != ch9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == ch9Var) {
                f = ch9Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.L);
                M = nm.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                p8a p8aVar = this.y2;
                if (z) {
                    p8aVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == ch9Var) {
                        ch9Var.getClass();
                        this.C2 = RecyclerView.U(view4);
                        f4 = ch9Var.getY() + view4.getY() + nm.M(6.0f);
                    }
                    float h = di0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = ch9Var.getChildCount() > 0 ? ch9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.U(childAt) <= this.C2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    p8aVar.setTranslationY(max2 - nm.M(6.0f));
                    p8aVar.setVisibility(0);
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
        p8a p8aVar2 = this.y2;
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
        gva gvaVar = this.u2;
        if (gvaVar != null) {
            gvaVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, f8f f8fVar) {
        boolean z;
        boolean z2;
        long j;
        y6b y6bVar;
        TL_stars.StarGift starGift;
        t0c t0cVar;
        t0c t0cVar2;
        pjf pjfVar;
        t0c t0cVar3;
        y6b y6bVar2;
        y6b y6bVar3;
        t0c t0cVar4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.W1 || this.V1 < 0 || ((t0cVar4 = this.U1) != null && t0cVar4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(v6f.k(this.Y1));
            this.t2 = true;
            arrayList.add(v6f.k(this.Z1));
            ArrayList arrayList2 = this.f2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                v6f q = v6f.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                v6f q2 = v6f.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                v6f q3 = v6f.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.f2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = p45.b;
                    v6f M = v6f.M(p45.class);
                    M.v = 1;
                    M.H = (p35) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        h7b v = h7b.v(this.R1, false);
        ArrayList arrayList4 = this.l2 ? v.J : v.I;
        if (this.U1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new kn1(this, b)).collect(Collectors.toCollection(new ln1((byte) 0)));
        }
        byte b2 = 5;
        if (this.V1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new nf(b2)).collect(Collectors.toCollection(new ln1((byte) 0)));
        }
        if (this.V1 != t9f.h(this.R1).e() && (y6bVar3 = this.g2) != null) {
            ArrayList arrayList5 = y6bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((voc) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !v38.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (mk7.w1(this.R1).r4.P2.f || (arrayList4.isEmpty() && ((t0cVar3 = this.U1) == null || t0cVar3.disallow_unique_stargifts || (y6bVar2 = this.g2) == null || y6bVar2.l.isEmpty()))) {
            t0c t0cVar5 = this.U1;
            if (t0cVar5 == null || t0cVar5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(v6f.F(nm.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(v6f.F(nm.M(16.0f)));
        } else {
            arrayList.add(v6f.k(this.Y1));
        }
        arrayList.add(v6f.k(this.a2));
        TreeSet treeSet = new TreeSet();
        t0c t0cVar6 = this.U1;
        if (t0cVar6 == null || !t0cVar6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.i2 = -1;
        this.h2 = -1;
        if (!arrayList4.isEmpty()) {
            this.h2 = arrayList6.size();
            arrayList6.add(fj6.M0(2131749816, null));
        }
        t0c t0cVar7 = this.U1;
        if ((t0cVar7 == null || !t0cVar7.disallow_unique_stargifts) && z2) {
            this.i2 = arrayList6.size();
            arrayList6.add(fj6.M0(2131749812, null));
        }
        this.j2 = arrayList6.size();
        arrayList6.add(fj6.M0(2131749815, null));
        if ((this.m2 || this.o2) && !this.n2) {
            this.k2 = this.j2;
        }
        arrayList.add(v6f.n(this.x2, 52));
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
                    pjfVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    pjfVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                pjfVar.b();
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
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).start();
            this.e2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(i63Var).start();
        }
        if (this.g2 != null && this.k2 == this.i2) {
            arrayList4 = new ArrayList();
            ArrayList arrayList8 = this.g2.l;
            int size4 = arrayList8.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList8.get(i7);
                i7++;
                voc vocVar = (voc) obj3;
                TL_stars.StarGift starGift3 = vocVar.gift;
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !v38.p(starGift3)) {
                    arrayList4.add(vocVar.gift);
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
                    v6f i11 = p45.i(i10, starGift4, i10 == this.i2, starGift4.limited && (t0cVar2 = this.U1) != null && t0cVar2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.k2;
                arrayList.add(p45.i(i12, starGift, i12 == this.i2, starGift.limited && (t0cVar = this.U1) != null && t0cVar.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.k2;
        int i14 = this.i2;
        if (i13 == i14 && (y6bVar = this.g2) != null && !y6bVar.j) {
            y6bVar.a();
            v6f q4 = v6f.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            v6f q5 = v6f.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            v6f q6 = v6f.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            v6f q7 = v6f.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            v6f q8 = v6f.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            v6f q9 = v6f.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(v6f.F(nm.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i >= ch9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? ch9Var.getHeight() : f;
            }
            View childAt = ch9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return ch9Var.getY() + childAt.getY();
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
        umc umcVar;
        ArrayList arrayList = this.f2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.T1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.T1.size() - 1; size >= 0; size--) {
                umc umcVar2 = (umc) this.T1.get(size);
                if (!"XTR".equalsIgnoreCase(umcVar2.currency)) {
                    Iterator it = this.T1.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            umcVar = null;
                            break;
                        }
                        umcVar = (umc) it.next();
                        if (umcVar != umcVar2 && "XTR".equalsIgnoreCase(umcVar.currency) && umcVar.months == umcVar2.months) {
                            break;
                        }
                    }
                    p35 p35Var = new p35(umcVar2, umcVar);
                    arrayList.add(p35Var);
                    if (z21.b()) {
                        if (p35Var.f() > j) {
                            j = p35Var.f();
                        }
                    } else if (p35Var.h() != null && ck0.h().j()) {
                        r75 r75Var = new r75();
                        r75Var.b = "inapp";
                        r75Var.a = p35Var.h();
                        arrayList2.add(r75Var.a());
                    }
                }
            }
            if (z21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((p35) obj).f = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                ck0.h().o(arrayList2, new b45(this));
            }
        }
        if (arrayList.isEmpty()) {
            mp0.l(this.R1, null, new fn3(this, (byte) 12));
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f8f f8fVar;
        if (i == ex7.s5) {
            X0();
            return;
        }
        if (i == ex7.L3) {
            f8f f8fVar2 = this.S1;
            if (f8fVar2 != null) {
                f8fVar2.O(true);
                return;
            }
            return;
        }
        if (i != ex7.G0) {
            if (i != ex7.O3) {
                if (i == ex7.M3 && objArr[1] == this.g2 && (f8fVar = this.S1) != null) {
                    f8fVar.O(true);
                    return;
                }
                return;
            }
            if (this.L) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new v41(this.c, this.K0).s(starGift.sticker, fj6.M0(2131749833, null), nm.X2(fj6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            f8f f8fVar3 = this.S1;
            if (f8fVar3 != null) {
                f8fVar3.O(true);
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
            l2d c2 = mk7.w1(i3).c2(j);
            t0c t0cVar = (j == t9f.h(i3).e() || c2 == null) ? null : c2.disallowed_stargifts;
            this.U1 = t0cVar;
            if (t0cVar != null && t0cVar.disallow_premium_gifts && t0cVar.disallow_unique_stargifts && t0cVar.disallow_limited_stargifts && t0cVar.disallow_unlimited_stargifts) {
                dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    h50.w(fj6.a0(null, null, 2131743157, gj3.s(j)), v41.b0(T), R.raw.error, 36);
                    return;
                }
                return;
            }
            f8f f8fVar4 = this.S1;
            if (f8fVar4 != null) {
                f8fVar4.O(true);
            }
        }
        ArrayList arrayList = this.f2;
        if (arrayList == null || arrayList.isEmpty()) {
            X0();
            f8f f8fVar5 = this.S1;
            if (f8fVar5 != null) {
                f8fVar5.O(true);
            }
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        ex7.f(i).n(this, ex7.s5);
        ex7.f(i).n(this, ex7.L3);
        ex7.f(i).n(this, ex7.G0);
        ex7.f(i).n(this, ex7.O3);
        ex7.f(i).n(this, ex7.M3);
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        int i = this.R1;
        if (mk7.w1(i).B2()) {
            csg.b(i);
            return;
        }
        t0c t0cVar = this.U1;
        if (t0cVar == null || !t0cVar.disallow_premium_gifts || !t0cVar.disallow_unique_stargifts || !t0cVar.disallow_limited_stargifts || !t0cVar.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            h50.w(fj6.a0(null, null, 2131743157, gj3.s(this.V1)), v41.b0(T), R.raw.error, 36);
        }
    }

    public x45(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
