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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vy4 extends oy0 implements ap7 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public b05 D2;
    public boolean E2;
    public final int S1;
    public ccc T1;
    public List U1;
    public TLRPC.DisallowedGiftsSettings V1;
    public final long W1;
    public final boolean X1;
    public final String Y1;
    public final b6 Z1;
    public final FrameLayout a2;
    public final LinearLayout b2;
    public final z74 c2;
    public final hy4 d2;
    public final c21 e2;
    public final c21 f2;
    public final ArrayList g2;
    public final nza h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public i1b p2;
    public final s76 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final vna u2;
    public final fm0 v2;
    public final View w2;
    public final View x2;
    public final st y2;
    public final llc z2;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0443  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vy4(final Context context, final int i, final long j, List list, final gfc gfcVar) {
        super(context, null, false, false, null);
        t43 t43Var;
        String str;
        int i2;
        int i3;
        int i4;
        this.g2 = new ArrayList();
        this.i2 = -1;
        this.j2 = -1;
        this.k2 = -1;
        zx4 zx4Var = new zx4(this);
        t43 t43Var2 = t43.h;
        this.v2 = new fm0(0, zx4Var, t43Var2, 320L, false);
        this.A2 = new ArrayList();
        this.C2 = -1;
        this.S1 = i;
        this.W1 = j;
        boolean z = pdc.h(i).e() == j;
        this.X1 = z;
        this.U1 = list;
        int i5 = pqb.b6;
        t0(i5);
        L(i5);
        this.h2 = wza.v(i, false).D(pdc.h(i).e(), true);
        wza.v(i, false).U();
        de0 de0Var = new de0(context);
        de0Var.setImportantForAccessibility(2);
        rb0 rb0Var = new rb0((kqb) null);
        if (j > 0) {
            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
            String l = cec.l(X1);
            this.Y1 = l;
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
            TLRPC.UserFull Y1 = ce7.s1(i).Y1(j);
            this.V1 = (j == pdc.h(i).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            if (Y1 == null) {
                ce7.s1(i).f3(X1, 0, true, null);
            }
            t43Var = t43Var2;
            str = l;
        } else {
            t43Var = t43Var2;
            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            this.Y1 = str;
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
        }
        this.u1 = 0.1f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.a2 = frameLayout;
        b6 b6Var = new b6(context, (byte) 16);
        this.Z1 = b6Var;
        b6Var.setClipChildren(false);
        b6Var.setClipToPadding(false);
        i1b i1bVar = new i1b(context, 70, 0);
        this.p2 = i1bVar;
        b6Var.addView(i1bVar, que.c(-1.0f, -1));
        de0Var.setRoundRadius(gl.M(42.0f));
        b6Var.addView(de0Var, que.d(84, 84.0f, 17, 0.0f, 15.0f, 0.0f, 17.0f));
        g1f.a(de0Var);
        de0Var.setOnClickListener(new ly(this, j, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, que.e(-1, -2, 55));
        TextView textView = new TextView(context);
        this.r2 = textView;
        ks2.t(textView, 1, 20.0f);
        int i6 = pqb.j5;
        nrb.X(textView, i6, this.J0);
        textView.setGravity(17);
        linearLayout.addView(textView, que.t(-1, -2, 1, 4, 0, 4, 0));
        textView.setMaxWidth(jh5.a(textView.getText(), textView.getPaint()));
        s76 s76Var = new s76(context, this.J0);
        int i7 = pqb.Xc;
        nrb.G(s76Var, i7, this.J0);
        s76Var.setTextSize(1, 14.0f);
        nrb.X(s76Var, i6, this.J0);
        s76Var.setGravity(17);
        s76Var.setLineSpacing(gl.M(2.33f), 1.0f);
        linearLayout.addView(s76Var, que.t(-1, -2, 1, 4, 4, 4, 12));
        textView.setText(sc6.M0(2131750025, null));
        s76Var.setText(TextUtils.concat(gl.T2(sc6.a0(null, null, 2131750024, str)), " ", gl.E2(gl.j2(sc6.M0(2131750023, null), new tm3((byte) 9)), true)));
        s76Var.setMaxWidth(jh5.a(s76Var.getText(), s76Var.getPaint()));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.b2 = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView2 = new TextView(context);
        this.s2 = textView2;
        ks2.t(textView2, 1, 20.0f);
        nrb.X(textView2, i6, this.J0);
        textView2.setGravity(17);
        linearLayout2.addView(textView2, que.t(-1, -2, 1, 4, 0, 4, 0));
        c21 c21Var = new c21(context, this.J0, (byte) 3);
        this.e2 = c21Var;
        nrb.G(c21Var, i7, this.J0);
        c21Var.setTextSize(1, 14.0f);
        nrb.X(c21Var, i6, this.J0);
        c21Var.setGravity(17);
        boolean z2 = z;
        c21 c21Var2 = new c21(context, this.J0, (byte) 4);
        this.f2 = c21Var2;
        nrb.G(c21Var2, i7, this.J0);
        c21Var2.setTextSize(1, 14.0f);
        nrb.X(c21Var2, i6, this.J0);
        c21Var2.setGravity(17);
        c21Var2.setAlpha(0.0f);
        c21Var2.setScaleX(0.85f);
        c21Var2.setScaleY(0.85f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(c21Var, que.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        frameLayout2.addView(c21Var2, que.d(-1, -2.0f, 49, 26.0f, 0.0f, 26.0f, 0.0f));
        textView2.setText(sc6.M0(j < 0 ? 2131749903 : z2 ? 2131749894 : 2131749904, null));
        byte b = 8;
        int i8 = ep7.I3;
        if (z2) {
            linearLayout2.addView(frameLayout2, que.t(-2, -2, 1, 0, 9, 0, 4));
            s76 s76Var2 = new s76(context, this.J0);
            nrb.G(s76Var2, i7, this.J0);
            s76Var2.setTextSize(1, 14.0f);
            nrb.X(s76Var2, i6, this.J0);
            s76Var2.setGravity(17);
            linearLayout2.addView(s76Var2, que.t(-2, -2, 1, 26, 4, 26, 6));
            c21Var.setText(sc6.M0(2131749893, null));
            s76Var2.setText(sc6.M0(2131749892, null));
            this.q2 = s76Var2;
        } else {
            if (j >= 0) {
                linearLayout2.addView(frameLayout2, que.t(-1, -2, 1, 0, 9, 0, 6));
                nza D = wza.v(i, false).D(j, true);
                i2 = i8;
                i3 = 9;
                lb7 lb7Var = new lb7((Object) this, (Object) D, j, (Object) gfcVar, (Object) context, (byte) 7);
                lb7Var.run();
                c21Var.addOnAttachStateChangeListener(new wc(lb7Var, b));
                i4 = 3;
                if (D.l.size() < 3) {
                    D.a();
                }
                ep7.f(i).h(c21Var, i2, new ux1((Object) D, (Object) lb7Var, (byte) 24));
                z74 z74Var = new z74(i4, false);
                this.c2 = z74Var;
                z74Var.O = new cr1(this, (byte) 7);
                this.n1.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                this.n1.setClipToPadding(false);
                this.n1.setClipChildren(false);
                this.n1.setLayoutManager(z74Var);
                this.n1.setSelectorType(i3);
                this.n1.setSelectorDrawableColor(0);
                hy4 hy4Var = new hy4();
                this.d2 = hy4Var;
                hy4Var.C = false;
                hy4Var.m = false;
                hy4Var.n(350L);
                hy4Var.o(t43Var);
                hy4Var.D = (byte) 40;
                this.n1.setItemAnimator(hy4Var);
                this.n1.setOnItemClickListener(new z89() { // from class: fy4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // z89
                    public final void e(int i9, View view) {
                        TL_stars.SavedStarGift savedStarGift;
                        vy4 vy4Var = vy4.this;
                        ex0 ex0Var = vy4Var.c;
                        byte b2 = 1;
                        tac G = vy4Var.T1.G(i9 - 1);
                        if (G == null || !G.H(oy4.class)) {
                            return;
                        }
                        Object obj = G.H;
                        boolean z3 = obj instanceof mx4;
                        Context context2 = context;
                        int i10 = i;
                        gfc gfcVar2 = gfcVar;
                        int i11 = 0;
                        Object[] objArr = 0;
                        if (z3) {
                            new iy4(vy4Var, context2, i10, (mx4) obj, vy4Var.W1, new by4(vy4Var, gfcVar2, objArr == true ? 1 : 0)).show();
                            return;
                        }
                        if (obj instanceof TL_stars.StarGift) {
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                            nza nzaVar = vy4Var.h2;
                            long j2 = j;
                            if (nzaVar != null && vy4Var.l2 == vy4Var.j2) {
                                ArrayList arrayList = nzaVar.l;
                                int size = arrayList.size();
                                while (true) {
                                    if (i11 >= size) {
                                        savedStarGift = null;
                                        break;
                                    }
                                    Object obj2 = arrayList.get(i11);
                                    i11++;
                                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj2;
                                    if (savedStarGift2.gift.id == starGift.id) {
                                        savedStarGift = savedStarGift2;
                                        break;
                                    }
                                }
                                if (savedStarGift == null || ev7.n(savedStarGift.gift)) {
                                    return;
                                }
                                jy4 jy4Var = new jy4(vy4Var, vy4Var.getContext(), i10, pdc.h(i10).e(), vy4Var.J0);
                                jy4Var.o2(savedStarGift, null);
                                jy4Var.d2(j2, new i7c((Object) vy4Var, (Object) jy4Var, j2, (Object) gfcVar2, (byte) 5));
                                return;
                            }
                            if (G.r && starGift.availability_resale > 0) {
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    bg0 bg0Var = new bg0();
                                    bg0Var.a = true;
                                    bg0Var.e = true;
                                    ky4 ky4Var = new ky4(j2, starGift.title, starGift.id, vy4Var.J0, ex0Var.getViewTreeObserver(), new cy4());
                                    ky4Var.f = new ux1((Object) vy4Var, (Object) gfcVar2, (byte) 23);
                                    S.showAsSheet(ky4Var, bg0Var);
                                    return;
                                }
                                return;
                            }
                            if (starGift.auction) {
                                ez.a1(context2, vy4Var.J0, i10, j2, starGift.id, new by4(vy4Var, gfcVar2, b2));
                                return;
                            }
                            if (!starGift.sold_out) {
                                if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                                    new e31(ex0Var, vy4Var.J0).R(starGift.getDocument(), gl.T2(sc6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                                    return;
                                }
                                s87 s87Var = new s87((Object) vy4Var, (Object) context2, i10, (Object) starGift, (Object) gfcVar2, (byte) 15);
                                if (starGift.locked_until_date > ConnectionsManager.getInstance(i10).getCurrentTime()) {
                                    hd hdVar = new hd(3, null, vy4Var.getContext());
                                    hdVar.q(500L);
                                    TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                                    checkcansendgift.gift_id = starGift.id;
                                    ConnectionsManager.getInstance(i10).sendRequest(checkcansendgift, new au0((Object) vy4Var, (Object) hdVar, (Object) s87Var, (Object) gfcVar2, (byte) 6));
                                    return;
                                }
                                if (!starGift.require_premium || pdc.h(i10).p()) {
                                    s87Var.run();
                                    return;
                                }
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    on8 on8Var = new on8(S2, i10, null, null, starGift, vy4Var.J0);
                                    de0 de0Var2 = new de0(vy4Var.getContext());
                                    tl tlVar = new tl(gl.M(160.0f), 4, de0Var2, false);
                                    de0Var2.setImageDrawable(tlVar);
                                    de0Var2.addOnAttachStateChangeListener(new hp1(tlVar, (byte) 1));
                                    tlVar.i(starGift.getDocument(), false);
                                    on8Var.w2 = de0Var2;
                                    on8Var.show();
                                    tlVar.f();
                                    return;
                                }
                                return;
                            }
                            kqb kqbVar = vy4Var.J0;
                            if (context2 != null) {
                                nx0 h = ck9.h(1, kqbVar, context2, false);
                                LinearLayout j3 = ck9.j(context2, 1);
                                j3.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
                                j3.setClipChildren(false);
                                j3.setClipToPadding(false);
                                de0 de0Var3 = new de0(context2);
                                b2b.e1(de0Var3.getImageReceiver(), starGift, ep7.p2);
                                j3.addView(de0Var3, que.t(ep7.p2, ep7.p2, 17, 0, -8, 0, 10));
                                TextView textView3 = new TextView(context2);
                                me4.w(textView3, pqb.j5, kqbVar, 1, 20.0f);
                                ck9.q(textView3, 17, null, 2131749907);
                                TextView m = km8.m(j3, textView3, que.t(-1, -2, 17, 20, 0, 20, 4), context2);
                                m.setTextSize(1, 14.0f);
                                m.setTypeface(gl.o());
                                m.setGravity(17);
                                km8.x(m, pqb.q7, kqbVar, null, 2131749908);
                                j3.addView(m, que.t(-1, -2, 17, 20, 0, 20, 4));
                                xlb xlbVar = new xlb(context2, kqbVar);
                                if (starGift.first_sale_date != 0) {
                                    xlbVar.h(starGift.first_sale_date, sc6.M0(2131749910, null));
                                }
                                if (starGift.last_sale_date != 0) {
                                    xlbVar.h(starGift.last_sale_date, sc6.M0(2131749909, null));
                                }
                                xlbVar.g(sc6.M0(2131749906, null), b2b.a1(false, "⭐️ ".concat(sc6.E(starGift.stars, ',')), 0.8f, null), null, null);
                                if (starGift.limited) {
                                    b2b.B0(xlbVar, i10, starGift, kqbVar);
                                }
                                j3.addView(xlbVar, que.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                                d51 d51Var = new d51(kqbVar, context2, true);
                                d51Var.i(sc6.M0(2131747550, null), false, true);
                                j3.addView(d51Var, que.o(-1, 48));
                                h.O = j3;
                                nx0[] nx0VarArr = {h};
                                nx0VarArr[0].T0 = false;
                                d51Var.setOnClickListener(new g5(nx0VarArr, (byte) 6));
                                nx0VarArr[0].J();
                                e S3 = LaunchActivity.S();
                                if (!gl.P1() && !gl.t1(S3)) {
                                    nx0VarArr[0].X(S3);
                                }
                                nx0VarArr[0].show();
                            }
                        }
                    }
                });
                c1();
                this.T1.O(false);
                X0();
                if (pj0.a(i).c(j)) {
                    b1(true);
                }
                ep7.f(i).b(this, ep7.m5);
                ep7.f(i).b(this, ep7.H3);
                ep7.f(i).b(this, ep7.E0);
                ep7.f(i).b(this, ep7.K3);
                ep7.f(i).b(this, i2);
                this.o1.setTitle(K0());
                ep7.i(this.o1.getTitleTextView());
                gl.C2(this.o1);
                this.v1 = false;
                sz4 sz4Var = this.X0;
                eg0 eg0Var = new eg0(sz4Var, new zx4(this));
                FrameLayout frameLayout3 = (FrameLayout) this.b;
                View view = new View(context);
                this.w2 = view;
                frameLayout3.addView(view, que.e(-1, 0, 48));
                View view2 = this.w2;
                int i9 = this.u0;
                gl.w3(view2, i9, 0, i9, 0);
                View view3 = this.w2;
                view3.setBackground(eg0Var.a(view3));
                this.x2 = new View(context);
                llc llcVar = new llc(-2, this.J0, context, true);
                this.z2 = llcVar;
                llcVar.r = 12;
                int i10 = pqb.z6;
                llcVar.h(i10, pqb.G6, i10, pqb.i6, pqb.d6);
                llc llcVar2 = this.z2;
                ll0 ll0Var = eg0Var.c;
                jl0 c = ll0Var.c(llcVar2, null, false);
                c.q(awd.l(this.J0));
                c.s(gl.M(20.0f));
                llcVar2.setBlurredBackground(c);
                this.z2.setDelegate(new jj3(this, b));
                st stVar = new st(this, context, new TextPaint(1), (byte) 16);
                this.y2 = stVar;
                stVar.addView(this.z2, que.e(-2, 40, 51));
                this.y2.setVisibility(8);
                frameLayout3.addView(this.y2, que.e(-1, 40, 48));
                st stVar2 = this.y2;
                int i11 = this.u0;
                gl.w3(stVar2, i11, 0, i11, 0);
                vna vnaVar = new vna(context, this.J0);
                this.u2 = vnaVar;
                vnaVar.setBackButtonImage(R.drawable.ic_ab_back);
                this.u2.setTitle(K0());
                this.u2.setTitlesAlpha(0.0f);
                this.u2.setActionBarMenuOnItemClick(new tg2(this, (byte) 21));
                eg0Var.h(frameLayout3, this.n1, this.u2, this.J0);
                vna vnaVar2 = this.u2;
                int i12 = this.u0;
                gl.w3(vnaVar2, i12, 0, i12, 0);
                this.u2.setBackground(null);
                af9 af9Var = new af9(i, this.J0, context);
                jl0 c2 = ll0Var.c(af9Var, null, false);
                c2.q(awd.l(this.J0));
                c2.s(gl.M(23.0f));
                c2.r(gl.M(6.0f));
                af9Var.setBackground(c2);
                g1f.a(af9Var);
                af9Var.setOnClickListener(new ix4(this, frameLayout3, af9Var, (byte) 1));
                af9Var.setOnWidthChanged(new ay4(this, (byte) 0));
                this.u2.addView(af9Var, que.e(-2, 58, 5));
                sz4Var.i(this.b);
                this.T1.O(false);
            }
            linearLayout2.addView(frameLayout2, que.t(-2, -2, 1, 0, 9, 0, 4));
            ep7.i(c21Var);
            c21Var.setText(yv3.m(gl.T2(sc6.a0(null, null, 2131749902, str)), c21Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
        i2 = i8;
        i4 = 3;
        i3 = 9;
        z74 z74Var2 = new z74(i4, false);
        this.c2 = z74Var2;
        z74Var2.O = new cr1(this, (byte) 7);
        this.n1.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        this.n1.setClipToPadding(false);
        this.n1.setClipChildren(false);
        this.n1.setLayoutManager(z74Var2);
        this.n1.setSelectorType(i3);
        this.n1.setSelectorDrawableColor(0);
        hy4 hy4Var2 = new hy4();
        this.d2 = hy4Var2;
        hy4Var2.C = false;
        hy4Var2.m = false;
        hy4Var2.n(350L);
        hy4Var2.o(t43Var);
        hy4Var2.D = (byte) 40;
        this.n1.setItemAnimator(hy4Var2);
        this.n1.setOnItemClickListener(new z89() { // from class: fy4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // z89
            public final void e(int i92, View view4) {
                TL_stars.SavedStarGift savedStarGift;
                vy4 vy4Var = vy4.this;
                ex0 ex0Var = vy4Var.c;
                byte b2 = 1;
                tac G = vy4Var.T1.G(i92 - 1);
                if (G == null || !G.H(oy4.class)) {
                    return;
                }
                Object obj = G.H;
                boolean z3 = obj instanceof mx4;
                Context context2 = context;
                int i102 = i;
                gfc gfcVar2 = gfcVar;
                int i112 = 0;
                Object[] objArr = 0;
                if (z3) {
                    new iy4(vy4Var, context2, i102, (mx4) obj, vy4Var.W1, new by4(vy4Var, gfcVar2, objArr == true ? 1 : 0)).show();
                    return;
                }
                if (obj instanceof TL_stars.StarGift) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    nza nzaVar = vy4Var.h2;
                    long j2 = j;
                    if (nzaVar != null && vy4Var.l2 == vy4Var.j2) {
                        ArrayList arrayList = nzaVar.l;
                        int size = arrayList.size();
                        while (true) {
                            if (i112 >= size) {
                                savedStarGift = null;
                                break;
                            }
                            Object obj2 = arrayList.get(i112);
                            i112++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj2;
                            if (savedStarGift2.gift.id == starGift.id) {
                                savedStarGift = savedStarGift2;
                                break;
                            }
                        }
                        if (savedStarGift == null || ev7.n(savedStarGift.gift)) {
                            return;
                        }
                        jy4 jy4Var = new jy4(vy4Var, vy4Var.getContext(), i102, pdc.h(i102).e(), vy4Var.J0);
                        jy4Var.o2(savedStarGift, null);
                        jy4Var.d2(j2, new i7c((Object) vy4Var, (Object) jy4Var, j2, (Object) gfcVar2, (byte) 5));
                        return;
                    }
                    if (G.r && starGift.availability_resale > 0) {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            bg0 bg0Var = new bg0();
                            bg0Var.a = true;
                            bg0Var.e = true;
                            ky4 ky4Var = new ky4(j2, starGift.title, starGift.id, vy4Var.J0, ex0Var.getViewTreeObserver(), new cy4());
                            ky4Var.f = new ux1((Object) vy4Var, (Object) gfcVar2, (byte) 23);
                            S.showAsSheet(ky4Var, bg0Var);
                            return;
                        }
                        return;
                    }
                    if (starGift.auction) {
                        ez.a1(context2, vy4Var.J0, i102, j2, starGift.id, new by4(vy4Var, gfcVar2, b2));
                        return;
                    }
                    if (!starGift.sold_out) {
                        if (starGift.limited_per_user && starGift.per_user_remains <= 0) {
                            new e31(ex0Var, vy4Var.J0).R(starGift.getDocument(), gl.T2(sc6.H(',', "Gift2PerUserLimit", starGift.per_user_total))).j();
                            return;
                        }
                        s87 s87Var = new s87((Object) vy4Var, (Object) context2, i102, (Object) starGift, (Object) gfcVar2, (byte) 15);
                        if (starGift.locked_until_date > ConnectionsManager.getInstance(i102).getCurrentTime()) {
                            hd hdVar = new hd(3, null, vy4Var.getContext());
                            hdVar.q(500L);
                            TL_stars.checkCanSendGift checkcansendgift = new TL_stars.checkCanSendGift();
                            checkcansendgift.gift_id = starGift.id;
                            ConnectionsManager.getInstance(i102).sendRequest(checkcansendgift, new au0((Object) vy4Var, (Object) hdVar, (Object) s87Var, (Object) gfcVar2, (byte) 6));
                            return;
                        }
                        if (!starGift.require_premium || pdc.h(i102).p()) {
                            s87Var.run();
                            return;
                        }
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            on8 on8Var = new on8(S2, i102, null, null, starGift, vy4Var.J0);
                            de0 de0Var2 = new de0(vy4Var.getContext());
                            tl tlVar = new tl(gl.M(160.0f), 4, de0Var2, false);
                            de0Var2.setImageDrawable(tlVar);
                            de0Var2.addOnAttachStateChangeListener(new hp1(tlVar, (byte) 1));
                            tlVar.i(starGift.getDocument(), false);
                            on8Var.w2 = de0Var2;
                            on8Var.show();
                            tlVar.f();
                            return;
                        }
                        return;
                    }
                    kqb kqbVar = vy4Var.J0;
                    if (context2 != null) {
                        nx0 h = ck9.h(1, kqbVar, context2, false);
                        LinearLayout j3 = ck9.j(context2, 1);
                        j3.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
                        j3.setClipChildren(false);
                        j3.setClipToPadding(false);
                        de0 de0Var3 = new de0(context2);
                        b2b.e1(de0Var3.getImageReceiver(), starGift, ep7.p2);
                        j3.addView(de0Var3, que.t(ep7.p2, ep7.p2, 17, 0, -8, 0, 10));
                        TextView textView3 = new TextView(context2);
                        me4.w(textView3, pqb.j5, kqbVar, 1, 20.0f);
                        ck9.q(textView3, 17, null, 2131749907);
                        TextView m = km8.m(j3, textView3, que.t(-1, -2, 17, 20, 0, 20, 4), context2);
                        m.setTextSize(1, 14.0f);
                        m.setTypeface(gl.o());
                        m.setGravity(17);
                        km8.x(m, pqb.q7, kqbVar, null, 2131749908);
                        j3.addView(m, que.t(-1, -2, 17, 20, 0, 20, 4));
                        xlb xlbVar = new xlb(context2, kqbVar);
                        if (starGift.first_sale_date != 0) {
                            xlbVar.h(starGift.first_sale_date, sc6.M0(2131749910, null));
                        }
                        if (starGift.last_sale_date != 0) {
                            xlbVar.h(starGift.last_sale_date, sc6.M0(2131749909, null));
                        }
                        xlbVar.g(sc6.M0(2131749906, null), b2b.a1(false, "⭐️ ".concat(sc6.E(starGift.stars, ',')), 0.8f, null), null, null);
                        if (starGift.limited) {
                            b2b.B0(xlbVar, i102, starGift, kqbVar);
                        }
                        j3.addView(xlbVar, que.k(0.0f, 17.0f, 0.0f, 12.0f, -1, -2));
                        d51 d51Var = new d51(kqbVar, context2, true);
                        d51Var.i(sc6.M0(2131747550, null), false, true);
                        j3.addView(d51Var, que.o(-1, 48));
                        h.O = j3;
                        nx0[] nx0VarArr = {h};
                        nx0VarArr[0].T0 = false;
                        d51Var.setOnClickListener(new g5(nx0VarArr, (byte) 6));
                        nx0VarArr[0].J();
                        e S3 = LaunchActivity.S();
                        if (!gl.P1() && !gl.t1(S3)) {
                            nx0VarArr[0].X(S3);
                        }
                        nx0VarArr[0].show();
                    }
                }
            }
        });
        c1();
        this.T1.O(false);
        X0();
        if (pj0.a(i).c(j)) {
        }
        ep7.f(i).b(this, ep7.m5);
        ep7.f(i).b(this, ep7.H3);
        ep7.f(i).b(this, ep7.E0);
        ep7.f(i).b(this, ep7.K3);
        ep7.f(i).b(this, i2);
        this.o1.setTitle(K0());
        ep7.i(this.o1.getTitleTextView());
        gl.C2(this.o1);
        this.v1 = false;
        sz4 sz4Var2 = this.X0;
        eg0 eg0Var2 = new eg0(sz4Var2, new zx4(this));
        FrameLayout frameLayout32 = (FrameLayout) this.b;
        View view4 = new View(context);
        this.w2 = view4;
        frameLayout32.addView(view4, que.e(-1, 0, 48));
        View view22 = this.w2;
        int i92 = this.u0;
        gl.w3(view22, i92, 0, i92, 0);
        View view32 = this.w2;
        view32.setBackground(eg0Var2.a(view32));
        this.x2 = new View(context);
        llc llcVar3 = new llc(-2, this.J0, context, true);
        this.z2 = llcVar3;
        llcVar3.r = 12;
        int i102 = pqb.z6;
        llcVar3.h(i102, pqb.G6, i102, pqb.i6, pqb.d6);
        llc llcVar22 = this.z2;
        ll0 ll0Var2 = eg0Var2.c;
        jl0 c3 = ll0Var2.c(llcVar22, null, false);
        c3.q(awd.l(this.J0));
        c3.s(gl.M(20.0f));
        llcVar22.setBlurredBackground(c3);
        this.z2.setDelegate(new jj3(this, b));
        st stVar3 = new st(this, context, new TextPaint(1), (byte) 16);
        this.y2 = stVar3;
        stVar3.addView(this.z2, que.e(-2, 40, 51));
        this.y2.setVisibility(8);
        frameLayout32.addView(this.y2, que.e(-1, 40, 48));
        st stVar22 = this.y2;
        int i112 = this.u0;
        gl.w3(stVar22, i112, 0, i112, 0);
        vna vnaVar3 = new vna(context, this.J0);
        this.u2 = vnaVar3;
        vnaVar3.setBackButtonImage(R.drawable.ic_ab_back);
        this.u2.setTitle(K0());
        this.u2.setTitlesAlpha(0.0f);
        this.u2.setActionBarMenuOnItemClick(new tg2(this, (byte) 21));
        eg0Var2.h(frameLayout32, this.n1, this.u2, this.J0);
        vna vnaVar22 = this.u2;
        int i122 = this.u0;
        gl.w3(vnaVar22, i122, 0, i122, 0);
        this.u2.setBackground(null);
        af9 af9Var2 = new af9(i, this.J0, context);
        jl0 c22 = ll0Var2.c(af9Var2, null, false);
        c22.q(awd.l(this.J0));
        c22.s(gl.M(23.0f));
        c22.r(gl.M(6.0f));
        af9Var2.setBackground(c22);
        g1f.a(af9Var2);
        af9Var2.setOnClickListener(new ix4(this, frameLayout32, af9Var2, (byte) 1));
        af9Var2.setOnWidthChanged(new ay4(this, (byte) 0));
        this.u2.addView(af9Var2, que.e(-2, 58, 5));
        sz4Var2.i(this.b);
        this.T1.O(false);
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.S1, 0, true, new vu4((Object) this, (byte) 3), this.J0);
        this.T1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return this.X1 ? sc6.M0(2131749877, null) : yv3.m(sc6.a0(null, null, 2131749786, this.Y1), null, false, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    @Override // oy0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0(Canvas canvas, int i) {
        float f;
        int M;
        boolean z;
        View view;
        vna vnaVar = this.u2;
        if (vnaVar == null) {
            return;
        }
        int i2 = gl.m;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        float f2 = i2;
        float max = Math.max(0.0f, a1() - f2);
        vnaVar.setTranslationY(max);
        float l = Utilities.l(1.0f - (max / gl.M(24.0f)));
        float f3 = f2 + max + currentActionBarHeight;
        View view2 = this.t2 ? this.r2 : this.s2;
        float f4 = Float.NaN;
        l99 l99Var = this.n1;
        if (view2 != null && view2.isAttachedToWindow()) {
            float height = view2.getHeight();
            while (view2 != null && view2 != l99Var) {
                height += view2.getY();
                view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
            }
            if (view2 == l99Var) {
                f = l99Var.getY() + height;
                this.v2.a(Float.isNaN(f) ? f < f3 : a1() == -3.4028235E38f, !this.J);
                M = gl.M(6.0f) + currentActionBarHeight + i2;
                z = this.B2;
                st stVar = this.y2;
                if (z) {
                    stVar.setVisibility(8);
                } else {
                    View view3 = this.x2;
                    View view4 = view3.getParent() instanceof View ? (View) view3.getParent() : null;
                    if (view4 != null && view4.getParent() == l99Var) {
                        l99Var.getClass();
                        this.C2 = RecyclerView.S(view4);
                        f4 = l99Var.getY() + view4.getY() + gl.M(6.0f);
                    }
                    float f5 = eg0.f(i2) + max;
                    if (Float.isNaN(f4)) {
                        View childAt = l99Var.getChildCount() > 0 ? l99Var.getChildAt(0) : null;
                        f4 = (childAt == null || this.C2 < 0 || RecyclerView.S(childAt) <= this.C2) ? this.b.getHeight() : f5;
                    }
                    float max2 = Math.max(f5, f4);
                    stVar.setTranslationY(max2);
                    stVar.setVisibility(0);
                    M = Math.max(M, Math.round(((gl.M(46.0f) + f5) - max) - Math.max(0.0f, max2 - f5)));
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
        this.v2.a(Float.isNaN(f) ? f < f3 : a1() == -3.4028235E38f, !this.J);
        M = gl.M(6.0f) + currentActionBarHeight + i2;
        z = this.B2;
        st stVar2 = this.y2;
        if (z) {
        }
        view = this.w2;
        view.setTranslationY(max);
        view.setAlpha(l);
        if (view.getLayoutParams().height == M) {
        }
    }

    @Override // oy0
    public final void X0() {
        super.X0();
        vna vnaVar = this.u2;
        if (vnaVar != null) {
            vnaVar.setTitle(K0());
        }
    }

    public final void Z0(ArrayList arrayList, ccc cccVar) {
        boolean z;
        boolean z2;
        long j;
        nza nzaVar;
        TL_stars.StarGift starGift;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        llc llcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        nza nzaVar2;
        nza nzaVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.B2 = false;
        this.t2 = false;
        byte b = 3;
        if (this.X1 || this.W1 < 0 || ((disallowedGiftsSettings4 = this.V1) != null && disallowedGiftsSettings4.disallow_premium_gifts)) {
            z = false;
        } else {
            arrayList.add(tac.k(this.Z1));
            this.t2 = true;
            arrayList.add(tac.k(this.a2));
            ArrayList arrayList2 = this.g2;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                tac q = tac.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                tac q2 = tac.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                tac q3 = tac.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            } else {
                ArrayList arrayList3 = this.g2;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    int i2 = oy4.b;
                    tac K = tac.K(oy4.class);
                    K.v = 1;
                    K.H = (mx4) obj;
                    arrayList.add(K);
                }
            }
            z = true;
        }
        wza v = wza.v(this.S1, false);
        ArrayList arrayList4 = this.m2 ? v.J : v.I;
        if (this.V1 != null) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new am1(this, b)).collect(Collectors.toCollection(new bm1((byte) 0)));
        }
        byte b2 = 5;
        if (this.W1 < 0) {
            arrayList4 = (ArrayList) Collection.-EL.stream(arrayList4).filter(new dh(b2)).collect(Collectors.toCollection(new bm1((byte) 0)));
        }
        if (this.W1 != pdc.h(this.S1).e() && (nzaVar3 = this.h2) != null) {
            ArrayList arrayList5 = nzaVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !ev7.n(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (ce7.s1(this.S1).l4.F2.f || (arrayList4.isEmpty() && ((disallowedGiftsSettings3 = this.V1) == null || disallowedGiftsSettings3.disallow_unique_stargifts || (nzaVar2 = this.h2) == null || nzaVar2.l.isEmpty()))) {
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.V1;
            if (disallowedGiftsSettings5 == null || disallowedGiftsSettings5.disallow_unique_stargifts || !arrayList4.isEmpty()) {
                return;
            }
            arrayList.add(tac.D(gl.M(300.0f)));
            return;
        }
        if (z) {
            arrayList.add(tac.D(gl.M(16.0f)));
        } else {
            arrayList.add(tac.k(this.Z1));
        }
        arrayList.add(tac.k(this.b2));
        TreeSet treeSet = new TreeSet();
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings6 = this.V1;
        if (disallowedGiftsSettings6 == null || !disallowedGiftsSettings6.disallow_unique_stargifts) {
            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList4.get(i4)).stars));
            }
        }
        ArrayList arrayList6 = new ArrayList();
        this.j2 = -1;
        this.i2 = -1;
        if (!arrayList4.isEmpty()) {
            this.i2 = arrayList6.size();
            arrayList6.add(sc6.M0(2131749888, null));
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.V1;
        if ((disallowedGiftsSettings7 == null || !disallowedGiftsSettings7.disallow_unique_stargifts) && z2) {
            this.j2 = arrayList6.size();
            arrayList6.add(sc6.M0(2131749884, null));
        }
        this.k2 = arrayList6.size();
        arrayList6.add(sc6.M0(2131749887, null));
        if (this.n2 && !this.o2) {
            this.o2 = true;
            this.l2 = this.k2;
        }
        arrayList.add(tac.n(this.x2, 52));
        this.B2 = true;
        ArrayList arrayList7 = this.A2;
        if (this.z2 != null) {
            if (!arrayList7.equals(arrayList6)) {
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                this.z2.c();
                int i5 = 0;
                while (true) {
                    int size3 = arrayList6.size();
                    llcVar = this.z2;
                    if (i5 >= size3) {
                        break;
                    }
                    llcVar.a(i5, (CharSequence) arrayList6.get(i5));
                    i5++;
                }
                llcVar.y.f();
                this.y2.requestLayout();
            }
            int currentTabId = this.z2.getCurrentTabId();
            int i6 = this.l2;
            if (currentTabId != i6) {
                this.z2.g(1.0f, i6);
            }
        }
        boolean z3 = this.l2 == this.k2 && !this.X1 && this.W1 >= 0;
        if (z3 == this.E2) {
            j = 0;
        } else {
            this.E2 = z3;
            j = 0;
            ViewPropertyAnimator duration = this.e2.animate().alpha(!z3 ? 1.0f : 0.0f).scaleX(!z3 ? 1.0f : 0.85f).scaleY(!z3 ? 1.0f : 0.85f).setDuration(380L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            this.f2.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.85f).scaleY(z3 ? 1.0f : 0.85f).setDuration(380L).setInterpolator(t43Var).start();
        }
        if (this.h2 != null && this.l2 == this.j2) {
            arrayList4 = new ArrayList();
            ArrayList arrayList8 = this.h2.l;
            int size4 = arrayList8.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList8.get(i7);
                i7++;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                TL_stars.StarGift starGift3 = savedStarGift.gift;
                if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !ev7.n(starGift3)) {
                    arrayList4.add(savedStarGift.gift);
                }
            }
        }
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
            TL_stars.StarGift starGift4 = (TL_stars.StarGift) arrayList4.get(i9);
            int i10 = this.l2;
            if (i10 == this.i2 || i10 == this.j2 || (i10 == this.k2 && (starGift4.availability_resale > j || starGift4.require_premium || starGift4.locked_until_date != 0))) {
                if (starGift4.sold_out || starGift4.availability_resale <= j || i10 == this.k2) {
                    starGift = starGift4;
                } else {
                    tac i11 = oy4.i(i10, starGift4, i10 == this.j2, starGift4.limited && (disallowedGiftsSettings2 = this.V1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, false, false, false);
                    starGift = starGift4;
                    arrayList.add(i11);
                    i8++;
                }
                int i12 = this.l2;
                arrayList.add(oy4.i(i12, starGift, i12 == this.j2, starGift.limited && (disallowedGiftsSettings = this.V1) != null && disallowedGiftsSettings.disallow_limited_stargifts, true, false, false));
                i8++;
            }
        }
        int i13 = this.l2;
        int i14 = this.j2;
        if (i13 == i14 && (nzaVar = this.h2) != null && !nzaVar.j) {
            nzaVar.a();
            tac q4 = tac.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            tac q5 = tac.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            tac q6 = tac.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
        } else if (i13 != i14 && v.C) {
            tac q7 = tac.q(4, 34);
            q7.v = 1;
            arrayList.add(q7);
            tac q8 = tac.q(5, 34);
            q8.v = 1;
            arrayList.add(q8);
            tac q9 = tac.q(6, 34);
            q9.v = 1;
            arrayList.add(q9);
        }
        arrayList.add(tac.D(gl.M(i8 >= 9 ? 40.0f : 300.0f)));
    }

    public final float a1() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            l99 l99Var = this.n1;
            if (i >= l99Var.getChildCount()) {
                return f == Float.MAX_VALUE ? l99Var.getHeight() : f;
            }
            View childAt = l99Var.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (S == 1) {
                return l99Var.getY() + childAt.getY();
            }
            if (S > 1) {
                f = -3.4028235E38f;
            }
            i++;
        }
    }

    public final void b1(boolean z) {
        this.m2 = z;
        this.T1.O(false);
    }

    public final void c1() {
        List list;
        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption;
        ArrayList arrayList = this.g2;
        arrayList.clear();
        byte b = 1;
        if (arrayList.isEmpty() && (list = this.U1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.U1.size() - 1; size >= 0; size--) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) this.U1.get(size);
                if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption2.currency)) {
                    Iterator it = this.U1.iterator();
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
                    mx4 mx4Var = new mx4(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(mx4Var);
                    if (g11.b()) {
                        if (mx4Var.f() > j) {
                            j = mx4Var.f();
                        }
                    } else if (mx4Var.h() != null && di0.h().j()) {
                        ff3 ff3Var = new ff3();
                        ff3Var.b = "inapp";
                        ff3Var.a = mx4Var.h();
                        arrayList2.add(ff3Var.a());
                    }
                }
            }
            if (g11.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((mx4) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                di0.h().o(arrayList2, new zx4(this));
            }
        }
        if (arrayList.isEmpty()) {
            on0.l(this.S1, null, new ay4(this, b));
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ccc cccVar;
        if (i == ep7.m5) {
            c1();
            return;
        }
        if (i == ep7.H3) {
            ccc cccVar2 = this.T1;
            if (cccVar2 != null) {
                cccVar2.O(true);
                return;
            }
            return;
        }
        if (i != ep7.E0) {
            if (i != ep7.K3) {
                if (i == ep7.I3 && objArr[1] == this.h2 && (cccVar = this.T1) != null) {
                    cccVar.O(true);
                    return;
                }
                return;
            }
            if (this.J) {
                return;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
            new e31(this.c, this.J0).s(starGift.sticker, sc6.M0(2131749905, null), gl.T2(sc6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
            ccc cccVar3 = this.T1;
            if (cccVar3 != null) {
                cccVar3.O(true);
                return;
            }
            return;
        }
        if (this.J) {
            return;
        }
        long longValue = ((Long) objArr[0]).longValue();
        long j = this.W1;
        if (longValue == j && j > 0) {
            int i3 = this.S1;
            TLRPC.UserFull Y1 = ce7.s1(i3).Y1(j);
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = (j == pdc.h(i3).e() || Y1 == null) ? null : Y1.disallowed_stargifts;
            this.V1 = disallowedGiftsSettings;
            if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    b00.v(sc6.a0(null, null, 2131743389, fg3.s(j)), e31.b0(S), R.raw.error, 36);
                    return;
                }
                return;
            }
            ccc cccVar4 = this.T1;
            if (cccVar4 != null) {
                cccVar4.O(true);
            }
        }
        ArrayList arrayList = this.g2;
        if (arrayList == null || arrayList.isEmpty()) {
            c1();
            ccc cccVar5 = this.T1;
            if (cccVar5 != null) {
                cccVar5.O(true);
            }
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        int i = this.S1;
        ep7.f(i).n(this, ep7.m5);
        ep7.f(i).n(this, ep7.H3);
        ep7.f(i).n(this, ep7.E0);
        ep7.f(i).n(this, ep7.K3);
        ep7.f(i).n(this, ep7.I3);
    }

    @Override // nx0
    public final void p0() {
        try {
            super.p0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        int i = this.S1;
        if (ce7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.V1;
        if (disallowedGiftsSettings == null || !disallowedGiftsSettings.disallow_premium_gifts || !disallowedGiftsSettings.disallow_unique_stargifts || !disallowedGiftsSettings.disallow_limited_stargifts || !disallowedGiftsSettings.disallow_unlimited_stargifts) {
            super.show();
            return;
        }
        e S = LaunchActivity.S();
        if (S != null) {
            b00.v(sc6.a0(null, null, 2131743389, fg3.s(this.W1)), e31.b0(S), R.raw.error, 36);
        }
    }

    public vy4(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
