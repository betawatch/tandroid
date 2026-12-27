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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w85 extends e11 implements m28 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public ma5 D2;
    public boolean E2;
    public final int R1;
    public kce S1;
    public List T1;
    public h1c U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final b6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final ve4 b2;
    public final i85 c2;
    public final v41 d2;
    public final v41 e2;
    public final ArrayList f2;
    public final kfb g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public dhb p2;
    public final nj6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final o3b u2;
    public final bp0 v2;
    public final View w2;
    public final View x2;
    public final qfa y2;
    public final pne z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x044c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w85(final Context context, final int i, final long j, List list, final ege egeVar) {
        super(context, (e) null, false, false, (bqd) null);
        c93 c93Var;
        String str;
        int i2;
        byte b;
        float f;
        this.f2 = new ArrayList();
        this.h2 = -1;
        this.i2 = -1;
        this.j2 = -1;
        b85 b85Var = new b85(this);
        c93 c93Var2 = c93.h;
        this.v2 = new bp0(0, b85Var, c93Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.R1 = i;
        this.V1 = j;
        boolean z = aee.h(i).e() == j;
        this.W1 = z;
        this.T1 = list;
        int i3 = fqd.V5;
        q0(i3);
        G(i3);
        this.g2 = tfb.v(i, false).D(aee.h(i).e(), true);
        tfb.v(i, false).U();
        vg0 vg0Var = new vg0(context);
        vg0Var.setImportantForAccessibility(2);
        je0 je0Var = new je0((bqd) null);
        if (j > 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
            String l = nee.l(b2);
            this.X1 = l;
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
            TLRPC.UserFull c2 = wp7.w1(i).c2(j);
            this.U1 = (j == aee.h(i).e() || c2 == null) ? null : c2.disallowed_stargifts;
            if (c2 == null) {
                wp7.w1(i).k3(b2, 0, true, null);
            }
            c93Var = c93Var2;
            str = l;
        } else {
            c93Var = c93Var2;
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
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
        dhb dhbVar = new dhb(context, 70, 0);
        this.p2 = dhbVar;
        b6Var.addView(dhbVar, hyg.c(-1.0f, -1));
        vg0Var.setRoundRadius(an.M(42.0f));
        b6Var.addView(vg0Var, hyg.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        y4h.a(vg0Var);
        vg0Var.setOnClickListener(new a10(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, hyg.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        rw2.t(textView, 1, 20.0f);
        int i4 = fqd.d5;
        hrd.X(textView, i4, this.K0);
        textView.setGravity(17);
        linearLayout.addView(textView, hyg.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(ls5.a(textView.getText(), textView.getPaint()));
        nj6 nj6Var = new nj6(context, this.K0);
        int i5 = fqd.Rc;
        hrd.G(nj6Var, i5, this.K0);
        nj6Var.setTextSize(1, 14.0f);
        hrd.X(nj6Var, i4, this.K0);
        nj6Var.setGravity(17);
        nj6Var.setLineSpacing(an.M(2.33f), 1.0f);
        linearLayout.addView(nj6Var, hyg.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(oo6.M0(2131749952, null));
        nj6Var.setText(TextUtils.concat(an.X2(oo6.a0(null, null, 2131749951, str)), " ", an.I2(an.m2(oo6.M0(2131749950, null), new wt3((byte) 7)), true)));
        nj6Var.setMaxWidth(ls5.a(nj6Var.getText(), nj6Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        rw2.t(textView2, 1, 20.0f);
        hrd.X(textView2, i4, this.K0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, hyg.t(-1, -2, 1, 4, 0, 4, 0));
        v41 v41Var = new v41(context, this.K0, (byte) 3);
        this.d2 = v41Var;
        hrd.G(v41Var, i5, this.K0);
        v41Var.setTextSize(1, 14.0f);
        hrd.X(v41Var, i4, this.K0);
        v41Var.setGravity(17);
        boolean z2 = z;
        v41 v41Var2 = new v41(context, this.K0, (byte) 4);
        this.e2 = v41Var2;
        hrd.G(v41Var2, i5, this.K0);
        v41Var2.setTextSize(1, 14.0f);
        hrd.X(v41Var2, i4, this.K0);
        v41Var2.setGravity(17);
        v41Var2.setAlpha(0.0f);
        v41Var2.setScaleX(0.85f);
        v41Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(v41Var, hyg.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(v41Var2, hyg.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(oo6.M0(j < 0 ? 2131749831 : z2 ? 2131749822 : 2131749832, null));
        int i6 = q28.M3;
        if (z2) {
            linearLayout2.addView(frameLayout2, hyg.t(-2, -2, 1, 0, 9, 0, 4));
            nj6 nj6Var2 = new nj6(context, this.K0);
            hrd.G(nj6Var2, i5, this.K0);
            nj6Var2.setTextSize(1, 14.0f);
            hrd.X(nj6Var2, i4, this.K0);
            nj6Var2.setGravity(17);
            linearLayout2.addView(nj6Var2, hyg.t(-2, -2, 1, 26, 4, 26, 6));
            v41Var.setText(oo6.M0(2131749821, null));
            nj6Var2.setText(oo6.M0(2131749820, null));
            this.q2 = nj6Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, hyg.t(-1, -2, 1, 0, 9, 0, 6));
                kfb D = tfb.v(i, false).D(j, true);
                i2 = i6;
                b = 9;
                f = 0.0f;
                fn7 fn7Var = new fn7((Object) this, (Object) D, j, (Object) egeVar, (Object) context, (byte) 7);
                fn7Var.run();
                v41Var.addOnAttachStateChangeListener(new ke(fn7Var, b));
                if (D.l.size() < 3) {
                    D.a();
                }
                q28.f(i).h(v41Var, i2, new ow1(D, fn7Var, (byte) 27));
                ve4 ve4Var = new ve4(3, false);
                this.b2 = ve4Var;
                ve4Var.O = new rt0(this, (byte) 8);
                this.m1.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                this.m1.setClipToPadding(false);
                this.m1.setClipChildren(false);
                this.m1.setLayoutManager(ve4Var);
                this.m1.setSelectorType(b);
                this.m1.setSelectorDrawableColor(0);
                i85 i85Var = new i85();
                this.c2 = i85Var;
                i85Var.C = false;
                i85Var.m = false;
                i85Var.n(350L);
                i85Var.o(c93Var);
                i85Var.D = (byte) 40;
                this.m1.setItemAnimator(i85Var);
                this.m1.setOnItemClickListener(new dn9() { // from class: g85
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // dn9
                    public final void e(int i7, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        w85 w85Var = w85.this;
                        uz0 uz0Var = w85Var.c;
                        byte b3 = 1;
                        zae G = w85Var.S1.G(i7 - 1);
                        if (G == null || !G.J(p85.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof o75;
                        Context context2 = context;
                        int i8 = i;
                        ege egeVar2 = egeVar;
                        int i9 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new j85(w85Var, context2, i8, (o75) obj, w85Var.V1, new c85(w85Var, egeVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            kfb kfbVar = w85Var.g2;
                            long j2 = j;
                            if (kfbVar != null && w85Var.k2 == w85Var.i2) {
                                ArrayList arrayList = kfbVar.l;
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
                                if (savedStarGift == null || w88.p(savedStarGift.gift)) {
                                    return;
                                }
                                k85 k85Var = new k85(w85Var, w85Var.getContext(), i8, aee.h(i8).e(), w85Var.K0);
                                k85Var.n2(savedStarGift, null);
                                k85Var.c2(j2, new p7e((Object) w85Var, (Object) k85Var, j2, (Object) egeVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    ti0 ti0Var = new ti0();
                                    ti0Var.a = true;
                                    ti0Var.e = true;
                                    l85 l85Var = new l85(j2, starGift.title, starGift.id, w85Var.K0, uz0Var.getViewTreeObserver(), new d85());
                                    l85Var.f = new ow1(w85Var, egeVar2, (byte) 26);
                                    T.showAsSheet(l85Var, ti0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                t10.V0(context2, w85Var.K0, i8, j2, starGift.id, new c85(w85Var, egeVar2, b3));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new w51(uz0Var, w85Var.K0).R(starGift.getDocument(), an.X2(oo6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                ek7 ek7Var = new ek7((Object) w85Var, (Object) context2, i8, (Object) starGift, (Object) egeVar2, (byte) 16);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i8).getCurrentTime()) {
                                    df dfVar = new df(3, null, w85Var.getContext());
                                    dfVar.r(500L);
                                    nbd nbdVar = new nbd();
                                    nbdVar.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i8).sendRequest(nbdVar, new rw0((Object) w85Var, (Object) dfVar, (Object) ek7Var, (Object) egeVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || aee.h(i8).p()) {
                                    ek7Var.run();
                                    return;
                                }
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    j19 j19Var = new j19(T2, i8, null, null, starGift, w85Var.K0);
                                    vg0 vg0Var2 = new vg0(w85Var.getContext());
                                    nn nnVar = new nn(an.M(160.0f), 4, vg0Var2, false);
                                    vg0Var2.setImageDrawable(nnVar);
                                    vg0Var2.addOnAttachStateChangeListener(new cs1(nnVar, (byte) 1));
                                    nnVar.i(starGift.getDocument(), false);
                                    j19Var.v2 = vg0Var2;
                                    j19Var.show();
                                    nnVar.f();
                                    return;
                                }
                                return;
                            }
                            bqd bqdVar = w85Var.K0;
                            if (context2 != null) {
                                d01 h = dd9.h(1, bqdVar, context2, false);
                                LinearLayout j3 = dd9.j(context2, 1);
                                j3.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                vg0 vg0Var3 = new vg0(context2);
                                xhb.n1(vg0Var3.getImageReceiver(), starGift, q28.p2);
                                j3.addView(vg0Var3, hyg.t(q28.p2, q28.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                jl4.w(textView3, fqd.d5, bqdVar, 1, 20.0f);
                                dd9.p(textView3, 17, null, 2131749835);
                                TextView l2 = dd9.l(j3, textView3, hyg.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                l2.setTextSize(1, 14.0f);
                                l2.setTypeface(an.o());
                                l2.setGravity(17);
                                g09.y(l2, fqd.k7, bqdVar, null, 2131749836);
                                j3.addView(l2, hyg.t(-1, -2, 17, 20, 0, 20, 4));
                                nld nldVar = new nld(context2, bqdVar);
                                if (starGift.first_sale_date != 0) {
                                    nldVar.h(starGift.first_sale_date, oo6.M0(2131749838, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    nldVar.h(starGift.last_sale_date, oo6.M0(2131749837, null));
                                }
                                nldVar.g(oo6.M0(2131749834, null), xhb.j1(false, "⭐️ ".concat(oo6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    xhb.K0(nldVar, i8, starGift, bqdVar);
                                }
                                j3.addView(nldVar, hyg.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                y71 y71Var = new y71(bqdVar, context2, true);
                                y71Var.i(oo6.M0(2131747396, null), false, true);
                                j3.addView(y71Var, hyg.o(-1, 48));
                                h.Q = j3;
                                d01[] d01VarArr = {h};
                                d01VarArr[0].U0 = false;
                                y71Var.setOnClickListener(new g5(d01VarArr, (byte) 6));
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
                q28.f(i).b(this, q28.s5);
                q28.f(i).b(this, q28.L3);
                q28.f(i).b(this, q28.G0);
                q28.f(i).b(this, q28.O3);
                q28.f(i).b(this, i2);
                this.n1.setTitle(F0());
                q28.i(this.n1.getTitleTextView());
                an.F2(this.n1);
                this.u1 = false;
                da5 da5Var = this.Y0;
                wi0 wi0Var = new wi0(da5Var, new b85(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, hyg.e(-1, 0, 48));
                View view2 = this.w2;
                int i7 = this.v0;
                an.A3(view2, i7, 0, i7, 0);
                View view3 = this.w2;
                view3.setBackground(wi0Var.b(view3));
                this.x2 = new View(context);
                pne pneVar = new pne(-2, this.K0, context, true);
                this.z2 = pneVar;
                pneVar.r = 12;
                int i8 = fqd.t6;
                pneVar.i(i8, fqd.A6, i8, fqd.c6, fqd.X5);
                pne pneVar2 = this.z2;
                go0 go0Var = wi0Var.c;
                eo0 c = go0Var.c(pneVar2, null, false);
                c.q(d0g.m(this.K0));
                c.s(an.M(20.0f));
                c.r(an.M(6.0f));
                pneVar2.setBlurredBackground(c);
                this.z2.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
                this.z2.setDelegate(new gk3((Object) this, (byte) 11));
                qfa qfaVar = new qfa(this, context, new TextPaint(1), (byte) 17);
                this.y2 = qfaVar;
                qfaVar.addView(this.z2, hyg.e(-2, 52, 51));
                this.y2.setVisibility(8);
                frameLayout3.addView(this.y2, hyg.e(-1, 52, 48));
                qfa qfaVar2 = this.y2;
                int i9 = this.v0;
                an.A3(qfaVar2, i9, 0, i9, 0);
                o3b o3bVar = new o3b(context, this.K0);
                this.u2 = o3bVar;
                o3bVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(F0());
                this.u2.setTitlesAlpha(f);
                this.u2.setActionBarMenuOnItemClick(new rk2(this, (byte) 21));
                wi0Var.j(frameLayout3, this.m1, this.u2, this.K0);
                o3b o3bVar2 = this.u2;
                int i10 = this.v0;
                an.A3(o3bVar2, i10, 0, i10, 0);
                this.u2.setBackground(null);
                xs9 xs9Var = new xs9(i, this.K0, context);
                eo0 c3 = go0Var.c(xs9Var, null, false);
                c3.q(d0g.m(this.K0));
                c3.s(an.M(23.0f));
                c3.r(an.M(6.0f));
                xs9Var.setBackground(c3);
                y4h.a(xs9Var);
                xs9Var.setOnClickListener(new k75(this, frameLayout3, xs9Var, (byte) 1));
                this.u2.addView(xs9Var, hyg.e(-2, 58, 5));
                da5Var.i(this.b);
                this.S1.O(false);
            }
            linearLayout2.addView(frameLayout2, hyg.t(-2, -2, 1, 0, 9, 0, 4));
            q28.i(v41Var);
            v41Var.setText(o24.m(an.X2(oo6.a0(null, null, 2131749830, str)), v41Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        b = 9;
        i2 = i6;
        f = 0.0f;
        ve4 ve4Var2 = new ve4(3, false);
        this.b2 = ve4Var2;
        ve4Var2.O = new rt0(this, (byte) 8);
        this.m1.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        this.m1.setClipToPadding(false);
        this.m1.setClipChildren(false);
        this.m1.setLayoutManager(ve4Var2);
        this.m1.setSelectorType(b);
        this.m1.setSelectorDrawableColor(0);
        i85 i85Var2 = new i85();
        this.c2 = i85Var2;
        i85Var2.C = false;
        i85Var2.m = false;
        i85Var2.n(350L);
        i85Var2.o(c93Var);
        i85Var2.D = (byte) 40;
        this.m1.setItemAnimator(i85Var2);
        this.m1.setOnItemClickListener(new dn9() { // from class: g85
            /* JADX WARN: Multi-variable type inference failed */
            @Override // dn9
            public final void e(int i72, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                w85 w85Var = w85.this;
                uz0 uz0Var = w85Var.c;
                byte b3 = 1;
                zae G = w85Var.S1.G(i72 - 1);
                if (G == null || !G.J(p85.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof o75;
                Context context2 = context;
                int i82 = i;
                ege egeVar2 = egeVar;
                int i92 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new j85(w85Var, context2, i82, (o75) obj, w85Var.V1, new c85(w85Var, egeVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    kfb kfbVar = w85Var.g2;
                    long j2 = j;
                    if (kfbVar != null && w85Var.k2 == w85Var.i2) {
                        ArrayList arrayList = kfbVar.l;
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
                        if (savedStarGift == null || w88.p(savedStarGift.gift)) {
                            return;
                        }
                        k85 k85Var = new k85(w85Var, w85Var.getContext(), i82, aee.h(i82).e(), w85Var.K0);
                        k85Var.n2(savedStarGift, null);
                        k85Var.c2(j2, new p7e((Object) w85Var, (Object) k85Var, j2, (Object) egeVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ti0 ti0Var = new ti0();
                            ti0Var.a = true;
                            ti0Var.e = true;
                            l85 l85Var = new l85(j2, starGift.title, starGift.id, w85Var.K0, uz0Var.getViewTreeObserver(), new d85());
                            l85Var.f = new ow1(w85Var, egeVar2, (byte) 26);
                            T.showAsSheet(l85Var, ti0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        t10.V0(context2, w85Var.K0, i82, j2, starGift.id, new c85(w85Var, egeVar2, b3));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new w51(uz0Var, w85Var.K0).R(starGift.getDocument(), an.X2(oo6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        ek7 ek7Var = new ek7((Object) w85Var, (Object) context2, i82, (Object) starGift, (Object) egeVar2, (byte) 16);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i82).getCurrentTime()) {
                            df dfVar = new df(3, null, w85Var.getContext());
                            dfVar.r(500L);
                            nbd nbdVar = new nbd();
                            nbdVar.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i82).sendRequest(nbdVar, new rw0((Object) w85Var, (Object) dfVar, (Object) ek7Var, (Object) egeVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || aee.h(i82).p()) {
                            ek7Var.run();
                            return;
                        }
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            j19 j19Var = new j19(T2, i82, null, null, starGift, w85Var.K0);
                            vg0 vg0Var2 = new vg0(w85Var.getContext());
                            nn nnVar = new nn(an.M(160.0f), 4, vg0Var2, false);
                            vg0Var2.setImageDrawable(nnVar);
                            vg0Var2.addOnAttachStateChangeListener(new cs1(nnVar, (byte) 1));
                            nnVar.i(starGift.getDocument(), false);
                            j19Var.v2 = vg0Var2;
                            j19Var.show();
                            nnVar.f();
                            return;
                        }
                        return;
                    }
                    bqd bqdVar = w85Var.K0;
                    if (context2 != null) {
                        d01 h = dd9.h(1, bqdVar, context2, false);
                        LinearLayout j3 = dd9.j(context2, 1);
                        j3.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        vg0 vg0Var3 = new vg0(context2);
                        xhb.n1(vg0Var3.getImageReceiver(), starGift, q28.p2);
                        j3.addView(vg0Var3, hyg.t(q28.p2, q28.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        jl4.w(textView3, fqd.d5, bqdVar, 1, 20.0f);
                        dd9.p(textView3, 17, null, 2131749835);
                        TextView l2 = dd9.l(j3, textView3, hyg.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        l2.setTextSize(1, 14.0f);
                        l2.setTypeface(an.o());
                        l2.setGravity(17);
                        g09.y(l2, fqd.k7, bqdVar, null, 2131749836);
                        j3.addView(l2, hyg.t(-1, -2, 17, 20, 0, 20, 4));
                        nld nldVar = new nld(context2, bqdVar);
                        if (starGift.first_sale_date != 0) {
                            nldVar.h(starGift.first_sale_date, oo6.M0(2131749838, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            nldVar.h(starGift.last_sale_date, oo6.M0(2131749837, null));
                        }
                        nldVar.g(oo6.M0(2131749834, null), xhb.j1(false, "⭐️ ".concat(oo6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            xhb.K0(nldVar, i82, starGift, bqdVar);
                        }
                        j3.addView(nldVar, hyg.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        y71 y71Var = new y71(bqdVar, context2, true);
                        y71Var.i(oo6.M0(2131747396, null), false, true);
                        j3.addView(y71Var, hyg.o(-1, 48));
                        h.Q = j3;
                        d01[] d01VarArr = {h};
                        d01VarArr[0].U0 = false;
                        y71Var.setOnClickListener(new g5(d01VarArr, (byte) 6));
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
        q28.f(i).b(this, q28.s5);
        q28.f(i).b(this, q28.L3);
        q28.f(i).b(this, q28.G0);
        q28.f(i).b(this, q28.O3);
        q28.f(i).b(this, i2);
        this.n1.setTitle(F0());
        q28.i(this.n1.getTitleTextView());
        an.F2(this.n1);
        this.u1 = false;
        da5 da5Var2 = this.Y0;
        wi0 wi0Var2 = new wi0(da5Var2, new b85(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, hyg.e(-1, 0, 48));
        View view22 = this.w2;
        int i72 = this.v0;
        an.A3(view22, i72, 0, i72, 0);
        View view32 = this.w2;
        view32.setBackground(wi0Var2.b(view32));
        this.x2 = new View(context);
        pne pneVar3 = new pne(-2, this.K0, context, true);
        this.z2 = pneVar3;
        pneVar3.r = 12;
        int i82 = fqd.t6;
        pneVar3.i(i82, fqd.A6, i82, fqd.c6, fqd.X5);
        pne pneVar22 = this.z2;
        go0 go0Var2 = wi0Var2.c;
        eo0 c4 = go0Var2.c(pneVar22, null, false);
        c4.q(d0g.m(this.K0));
        c4.s(an.M(20.0f));
        c4.r(an.M(6.0f));
        pneVar22.setBlurredBackground(c4);
        this.z2.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
        this.z2.setDelegate(new gk3((Object) this, (byte) 11));
        qfa qfaVar3 = new qfa(this, context, new TextPaint(1), (byte) 17);
        this.y2 = qfaVar3;
        qfaVar3.addView(this.z2, hyg.e(-2, 52, 51));
        this.y2.setVisibility(8);
        frameLayout32.addView(this.y2, hyg.e(-1, 52, 48));
        qfa qfaVar22 = this.y2;
        int i92 = this.v0;
        an.A3(qfaVar22, i92, 0, i92, 0);
        o3b o3bVar3 = new o3b(context, this.K0);
        this.u2 = o3bVar3;
        o3bVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(F0());
        this.u2.setTitlesAlpha(f);
        this.u2.setActionBarMenuOnItemClick(new rk2(this, (byte) 21));
        wi0Var2.j(frameLayout32, this.m1, this.u2, this.K0);
        o3b o3bVar22 = this.u2;
        int i102 = this.v0;
        an.A3(o3bVar22, i102, 0, i102, 0);
        this.u2.setBackground(null);
        xs9 xs9Var2 = new xs9(i, this.K0, context);
        eo0 c32 = go0Var2.c(xs9Var2, null, false);
        c32.q(d0g.m(this.K0));
        c32.s(an.M(23.0f));
        c32.r(an.M(6.0f));
        xs9Var2.setBackground(c32);
        y4h.a(xs9Var2);
        xs9Var2.setOnClickListener(new k75(this, frameLayout32, xs9Var2, (byte) 1));
        this.u2.addView(xs9Var2, hyg.e(-2, 58, 5));
        da5Var2.i(this.b);
        this.S1.O(false);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.R1, 0, true, new i35((Object) this, (byte) 3), this.K0);
        this.S1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return this.W1 ? oo6.M0(2131749805, null) : o24.m(oo6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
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
        o3b o3bVar = this.u2;
        if (o3bVar == null) {
            return;
        }
        int i2 = an.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, V0() - f2);
        o3bVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / an.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        pn9 pn9Var = this.m1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != pn9Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == pn9Var) {
                f = pn9Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : V0() == -3.4028235E38f, !this.L);
                M = an.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                qfa qfaVar = this.y2;
                if (z) {
                    qfaVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == pn9Var) {
                        pn9Var.getClass();
                        this.C2 = RecyclerView.U(view4);
                        f4 = pn9Var.getY() + view4.getY() + an.M(6.0f);
                    }
                    float h = wi0.h(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = pn9Var.getChildCount() > 0 ? pn9Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.U(childAt) <= this.C2) ? this.b.getHeight() : h;
                    }
                    float max2 = Math.max(h, f4);
                    qfaVar.setTranslationY(max2 - an.M(6.0f));
                    qfaVar.setVisibility(0);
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
        qfa qfaVar2 = this.y2;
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
        o3b o3bVar = this.u2;
        if (o3bVar != null) {
            o3bVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, kce kceVar) {
        boolean z;
        boolean z2;
        long j;
        kfb kfbVar;
        TL_stars.StarGift starGift;
        h1c h1cVar;
        h1c h1cVar2;
        pne pneVar;
        h1c h1cVar3;
        kfb kfbVar2;
        kfb kfbVar3;
        h1c h1cVar4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.W1 || this.V1 < 0 || ((h1cVar4 = this.U1) != null && h1cVar4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(zae.k(this.Y1));
            this.t2 = true;
            arrayList.add(zae.k(this.Z1));
            ArrayList arrayList2 = this.f2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                zae q = zae.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                zae q2 = zae.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                zae q3 = zae.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.f2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = p85.b;
                    zae M = zae.M(p85.class);
                    M.v = 1;
                    M.H = (o75) obj;
                    arrayList.add(M);
                }
            }
            z = true;
        }
        tfb v = tfb.v(this.R1, false);
        ArrayList arrayList4 = this.l2 ? v.J : v.I;
        if (this.U1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new to1(this, b)).collect(Collectors.toCollection(new uo1((byte) 0)));
        }
        byte b2 = 5;
        if (this.V1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new yi(b2)).collect(Collectors.toCollection(new uo1((byte) 0)));
        }
        if (this.V1 != aee.h(this.R1).e() && (kfbVar3 = this.g2) != null) {
            ArrayList arrayList5 = kfbVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !w88.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (wp7.w1(this.R1).r4.N2.f || (arrayList4.isEmpty() && ((h1cVar3 = this.U1) == null || h1cVar3.disallow_unique_stargifts || (kfbVar2 = this.g2) == null || kfbVar2.l.isEmpty()))) {
            h1c h1cVar5 = this.U1;
            if (h1cVar5 == null || h1cVar5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(zae.F(an.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(zae.F(an.M(16.0f)));
        } else {
            arrayList.add(zae.k(this.Y1));
        }
        arrayList.add(zae.k(this.a2));
        TreeSet treeSet = new TreeSet();
        h1c h1cVar6 = this.U1;
        if (h1cVar6 == null || !h1cVar6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.i2 = -1;
        this.h2 = -1;
        if (!arrayList4.isEmpty()) {
            this.h2 = arrayList6.size();
            arrayList6.add(oo6.M0(2131749816, null));
        }
        h1c h1cVar7 = this.U1;
        if ((h1cVar7 == null || !h1cVar7.disallow_unique_stargifts) && z2) {
            this.i2 = arrayList6.size();
            arrayList6.add(oo6.M0(2131749812, null));
        }
        this.j2 = arrayList6.size();
        arrayList6.add(oo6.M0(2131749815, null));
        if ((this.m2 || this.o2) && !this.n2) {
            this.k2 = this.j2;
        }
        arrayList.add(zae.n(this.x2, 52));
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
                    pneVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    pneVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                pneVar.b();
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
            c93 c93Var = c93.h;
            duration.setInterpolator(c93Var).start();
            this.e2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(c93Var).start();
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
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !w88.p(starGift3)) {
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
                    zae i11 = p85.i(i10, starGift4, i10 == this.i2, starGift4.limited && (h1cVar2 = this.U1) != null && h1cVar2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.k2;
                arrayList.add(p85.i(i12, starGift, i12 == this.i2, starGift.limited && (h1cVar = this.U1) != null && h1cVar.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.k2;
        int i14 = this.i2;
        if (i13 == i14 && (kfbVar = this.g2) != null && !kfbVar.j) {
            kfbVar.a();
            zae q4 = zae.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            zae q5 = zae.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            zae q6 = zae.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            zae q7 = zae.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            zae q8 = zae.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            zae q9 = zae.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(zae.F(an.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            pn9 pn9Var = this.m1;
            if (i >= pn9Var.getChildCount()) {
                return f == Float.MAX_VALUE ? pn9Var.getHeight() : f;
            }
            View childAt = pn9Var.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (U == 1) {
                return pn9Var.getY() + childAt.getY();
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
                    o75 o75Var = new o75(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(o75Var);
                    if (z31.b()) {
                        if (o75Var.f() > j) {
                            j = o75Var.f();
                        }
                    } else if (o75Var.h() != null && vk0.h().j()) {
                        q53 q53Var = new q53();
                        q53Var.c = "inapp";
                        q53Var.b = o75Var.h();
                        arrayList2.add(q53Var.a());
                    }
                }
            }
            if (z31.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((o75) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                vk0.h().o(arrayList2, new b85(this));
            }
        }
        if (arrayList.isEmpty()) {
            jq0.l(this.R1, null, new dq3(this, (byte) 12));
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kce kceVar;
        if (i == q28.s5) {
            X0();
            return;
        }
        if (i == q28.L3) {
            kce kceVar2 = this.S1;
            if (kceVar2 != null) {
                kceVar2.O(true);
                return;
            }
            return;
        }
        if (i != q28.G0) {
            if (i != q28.O3) {
                if (i == q28.M3 && objArr[1] == this.g2 && (kceVar = this.S1) != null) {
                    kceVar.O(true);
                    return;
                }
                return;
            }
            if (this.L) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new w51(this.c, this.K0).s(starGift.sticker, oo6.M0(2131749833, null), an.X2(oo6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            kce kceVar3 = this.S1;
            if (kceVar3 != null) {
                kceVar3.O(true);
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
            TLRPC.UserFull c2 = wp7.w1(i3).c2(j);
            h1c h1cVar = (j == aee.h(i3).e() || c2 == null) ? null : c2.disallowed_stargifts;
            this.U1 = h1cVar;
            if (h1cVar != null && h1cVar.disallow_premium_gifts && h1cVar.disallow_unique_stargifts && h1cVar.disallow_limited_stargifts && h1cVar.disallow_unlimited_stargifts) {
                dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    w50.w(oo6.a0(null, null, 2131743191, cm3.s(j)), w51.b0(T), R.raw.error, 36);
                    return;
                }
                return;
            }
            kce kceVar4 = this.S1;
            if (kceVar4 != null) {
                kceVar4.O(true);
            }
        }
        ArrayList arrayList = this.f2;
        if (arrayList == null || arrayList.isEmpty()) {
            X0();
            kce kceVar5 = this.S1;
            if (kceVar5 != null) {
                kceVar5.O(true);
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        q28.f(i).n(this, q28.s5);
        q28.f(i).n(this, q28.L3);
        q28.f(i).n(this, q28.G0);
        q28.f(i).n(this, q28.O3);
        q28.f(i).n(this, q28.M3);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        int i = this.R1;
        if (wp7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        h1c h1cVar = this.U1;
        if (h1cVar == null || !h1cVar.disallow_premium_gifts || !h1cVar.disallow_unique_stargifts || !h1cVar.disallow_limited_stargifts || !h1cVar.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            w50.w(oo6.a0(null, null, 2131743191, cm3.s(this.V1)), w51.b0(T), R.raw.error, 36);
        }
    }

    public w85(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
