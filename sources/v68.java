// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v68 extends FrameLayout {
    public static final /* synthetic */ int u0 = 0;
    public u68 H;
    public final c78 I;
    public View J;
    public boolean K;
    public boolean L;
    public kxc M;
    public pd9 N;
    public cwc O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final a78 a;
    public final int a0;
    public final l30 b;
    public int b0;
    public final z85 c;
    public int c0;
    public final gd2 d;
    public int d0;
    public final u38 e;
    public int e0;
    public y68 f;
    public int f0;
    public int g0;
    public int h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public final ArrayList p0;
    public final boolean q0;
    public ztb r;
    public int r0;
    public dmc s;
    public s68 s0;
    public final /* synthetic */ d78 t0;
    public final r68 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v68(d78 d78Var, Context context, final int i) {
        super(context);
        hm5 hm5Var;
        ave aveVar;
        ave aveVar2;
        ave aveVar3;
        int i2;
        ave aveVar4;
        this.t0 = d78Var;
        this.e = new u38((byte) 1);
        this.h = -1;
        this.n = 0L;
        this.r = null;
        this.s = null;
        this.O = null;
        this.P = new ArrayList();
        this.Q = new HashMap();
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        byte b = 0;
        this.j0 = 0;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.p0 = new ArrayList();
        this.q0 = i;
        c();
        Context context2 = getContext();
        ave resourceProvider = d78Var.getResourceProvider();
        bn0 bn0Var = d78Var.K;
        l30 l30Var = new l30(this, context2, resourceProvider, i);
        this.b = l30Var;
        l30Var.setClipToPadding(false);
        l30Var.setSections(true);
        ((wb3) l30Var.getItemAnimator()).m = false;
        getContext();
        z85 z85Var = new z85(3);
        this.c = z85Var;
        z85Var.O = new rv(this, (byte) 15);
        l30Var.i(new ys(this, (byte) 13));
        l30Var.setLayoutManager(z85Var);
        gd2 gd2Var = new gd2(this, context, i);
        this.d = gd2Var;
        l30Var.setAdapter(gd2Var);
        l30Var.setOnItemClickListener(new o79() { // from class: o68
            @Override // o79
            public final void f(int i3, View view) {
                a78 a78Var;
                v68 v68Var;
                int i4;
                int i5;
                v68 v68Var2 = v68.this;
                d78 d78Var2 = v68Var2.t0;
                ArrayList arrayList = v68Var2.p0;
                if (view instanceof u68) {
                    u68 u68Var = (u68) view;
                    boolean z = v68Var2.q0;
                    if (v68Var2.s0 == null) {
                        cn cnVar = u68Var.c;
                        u0a[] u0aVarArr = new u0a[1];
                        float M = pm.M(330.0f);
                        Point point = pm.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(pm.M(324.0f), point.x * 0.95f);
                        if (cnVar != null) {
                            cnVar.f();
                            u68Var.c();
                            Rect rect = pm.Q;
                            rect.set(cnVar.getBounds());
                            i5 = z ? (pm.M(12.0f) + (-rect.centerY())) - min : (-(u68Var.getHeight() - rect.centerY())) - pm.M(16.0f);
                            i4 = pm.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        wh1 wh1Var = new wh1(v68Var2, d78Var2, v68Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, d78Var2.getResourceProvider(), z ? 24 : 16, u68Var.a(), u68Var, u0aVarArr, (byte) 2);
                        wh1Var.k1 = true;
                        long j = v68Var2.n;
                        wh1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        wh1Var.setSaveState(3);
                        wh1Var.x(cnVar, u68Var);
                        s68 s68Var = new s68(v68Var2, wh1Var);
                        v68Var2.s0 = s68Var;
                        u0aVarArr[0] = s68Var;
                        s68Var.showAsDropDown(u68Var, 0, i6, (md6.a0 ? 3 : 5) | 48);
                        u0aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = v68Var2.c0;
                boolean z2 = i;
                if (i3 == i7) {
                    v68Var2.h = -1;
                    v68Var2.n = 0L;
                    v68Var2.r = null;
                    v68Var2.s = null;
                    v68Var2.M = null;
                    v68Var2.i();
                    if (!z2) {
                        d78Var2.h.i();
                    }
                    u68 u68Var2 = v68Var2.H;
                    if (u68Var2 != null) {
                        u68Var2.b(true);
                    }
                    v68Var2.j(true);
                    v68Var2.f(true);
                    v68 v68Var3 = d78Var2.n;
                    if (v68Var3 == null || (a78Var = v68Var3.a) == null || (v68Var = d78Var2.h) == null) {
                        return;
                    }
                    a78Var.a(v68Var.h);
                    return;
                }
                int i8 = v68Var2.f0;
                if (i3 < i8 || i3 >= v68Var2.g0) {
                    return;
                }
                int i9 = i3 - i8;
                if (v68Var2.O == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    kxc kxcVar = (kxc) arrayList.get(i9);
                    if (z2) {
                        amc amcVar = kxcVar.peer_color;
                        if (!(amcVar instanceof dmc)) {
                            return;
                        }
                        v68Var2.n = 0L;
                        v68Var2.h = -1;
                        v68Var2.M = null;
                        v68Var2.r = null;
                        v68Var2.s = (dmc) amcVar;
                    } else {
                        v68Var2.n = 0L;
                        v68Var2.h = -1;
                        v68Var2.M = null;
                        v68Var2.r = rd7.q0(kxcVar);
                        v68Var2.s = null;
                    }
                    v68Var2.j(true);
                    v68Var2.i();
                    v68Var2.f(true);
                    u68 u68Var3 = v68Var2.H;
                    if (u68Var3 != null) {
                        u68Var3.b(true);
                        return;
                    }
                    return;
                }
                if (v68Var2.N == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                kxc kxcVar2 = (kxc) arrayList.get(i9);
                if (z2) {
                    amc amcVar2 = kxcVar2.peer_color;
                    if (!(amcVar2 instanceof dmc)) {
                        return;
                    }
                    v68Var2.n = 0L;
                    v68Var2.h = -1;
                    v68Var2.r = null;
                    v68Var2.s = (dmc) amcVar2;
                } else {
                    v68Var2.n = 0L;
                    v68Var2.h = -1;
                    v68Var2.r = rd7.q0(kxcVar2);
                    v68Var2.s = null;
                }
                v68Var2.M = kxcVar2;
                v68Var2.j(true);
                v68Var2.i();
                v68Var2.f(true);
                u68 u68Var4 = v68Var2.H;
                if (u68Var4 != null) {
                    u68Var4.b(true);
                }
            }
        });
        l30Var.l(new x91(this, i));
        addView(l30Var, f2i.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new jm2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = md6.M0(d78Var.a ? 2131752368 : 2131743106, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = md6.M0(2131743105, null);
        f(false);
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        wb3Var.m = false;
        l30Var.setItemAnimator(wb3Var);
        View view = new View(getContext());
        this.x = view;
        in0 in0Var = new in0(bn0Var.c(view, null, false));
        in0Var.b(-pm.M(24.0f), true);
        in0Var.K = jq7.w3;
        view.setBackground(in0Var);
        addView(view, f2i.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) d78Var).currentAccount;
            aveVar4 = ((e) d78Var).resourceProvider;
            this.a = new a78(i2, 0L, aveVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            in0 in0Var2 = new in0(bn0Var.c(view2, null, false));
            in0Var2.b(-pm.M(16.0f), false);
            view2.setBackground(in0Var2);
            addView(view2, f2i.e(-1, 16, 55));
            Context context4 = getContext();
            hm5Var = ((e) d78Var).parentLayout;
            aveVar = ((e) d78Var).resourceProvider;
            r68 r68Var = new r68(context4, hm5Var, 3, 0L, aveVar);
            this.w = r68Var;
            r68Var.setImportantForAccessibility(4);
            r68Var.y = d78Var;
            r68Var.setClipToOutline(true);
            float M = pm.M(16.0f);
            jk jkVar = xqf.a;
            r68Var.setOutlineProvider(new vqf(0, M));
            addView(r68Var, f2i.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        aveVar2 = ((e) d78Var).resourceProvider;
        c78 c78Var = new c78(context5, aveVar2);
        this.I = c78Var;
        zm0 c = d78Var.I.c(c78Var, null, false);
        aveVar3 = ((e) d78Var).resourceProvider;
        en0 en0Var = new en0(aveVar3);
        en0Var.e = new ez((byte) 22);
        en0Var.f(0, 0);
        en0Var.e(0, 0);
        en0Var.d(0, 0);
        c.q(en0Var);
        c.s(pm.M(18.0f));
        c.V.e = true;
        c78Var.L = c;
        c78Var.K = c;
        c78Var.J = new p68(this, b);
        c78Var.setVisibility(4);
        addView(c78Var, f2i.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, f2i.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0107 A[RETURN] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        d78 d78Var = this.t0;
        boolean z = d78Var.a;
        boolean z2 = this.q0;
        if (!z) {
            w8d f = d78Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof dmc ? -1 : hif.f(f));
                    ?? r2 = this.n == hif.g(f);
                    amc amcVar = f.color;
                    dmc dmcVar = amcVar instanceof dmc ? (dmc) amcVar : null;
                    dmc dmcVar2 = this.s;
                    ?? r11 = dmcVar == dmcVar2 || (dmcVar != null ? !(dmcVar2 == null || dmcVar.collectible_id != dmcVar2.collectible_id) : dmcVar2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof ztb ? -1 : hif.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof ztb ? 0L : hif.m(f));
                    xtb xtbVar = f.emoji_status;
                    boolean M0 = d78.M0(xtbVar instanceof ztb ? (ztb) xtbVar : null, this.r);
                    if (r12 == false || r22 == false || !M0) {
                    }
                }
            }
            return false;
        }
        jlb O0 = d78Var.getMessagesController().O0(0L);
        if (O0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == lc2.F(O0) && this.n == lc2.G(O0)) {
                    amc amcVar2 = O0.color;
                    dmc dmcVar3 = amcVar2 instanceof dmc ? (dmc) amcVar2 : null;
                    dmc dmcVar4 = this.s;
                    if (dmcVar3 == dmcVar4 || (dmcVar3 != null ? !(dmcVar4 == null || dmcVar3.collectible_id != dmcVar4.collectible_id) : dmcVar4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (O0.emoji_status instanceof ztb ? -1 : lc2.I(O0))) {
                long j = this.n;
                xtb xtbVar2 = O0.emoji_status;
                if (!(xtbVar2 instanceof ztb)) {
                    amc amcVar3 = O0.profile_color;
                    if ((amcVar3 instanceof cmc) && (amcVar3.flags & 2) != 0) {
                        r3 = amcVar3.background_emoji_id;
                    }
                }
                if (j != r3 || !d78.M0(xtbVar2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        l30 l30Var = this.b;
        if (l30Var != null) {
            for (int i = 0; i < l30Var.getChildCount(); i++) {
                if (l30Var.getChildAt(i) instanceof fl4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c() {
        dmc dmcVar;
        ztb ztbVar;
        ztb ztbVar2 = null;
        boolean z = this.q0;
        d78 d78Var = this.t0;
        if (z) {
            w8d f = d78Var.getUserConfig().f();
            this.h = hif.f(f);
            this.n = hif.g(f);
            this.r = null;
            if (f != null) {
                amc amcVar = f.color;
                if (amcVar instanceof dmc) {
                    dmcVar = (dmc) amcVar;
                    this.s = dmcVar;
                }
            }
            dmcVar = null;
            this.s = dmcVar;
        } else {
            w8d f2 = d78Var.getUserConfig().f();
            this.h = hif.n(f2);
            this.n = hif.o(f2);
            if (f2 != null) {
                xtb xtbVar = f2.emoji_status;
                if (xtbVar instanceof ztb) {
                    ztbVar = (ztb) xtbVar;
                    this.r = ztbVar;
                    this.s = null;
                    ztb ztbVar3 = ztbVar;
                    dmcVar = null;
                    ztbVar2 = ztbVar3;
                }
            }
            ztbVar = null;
            this.r = ztbVar;
            this.s = null;
            ztb ztbVar32 = ztbVar;
            dmcVar = null;
            ztbVar2 = ztbVar32;
        }
        if (ztbVar2 == null && dmcVar == null) {
            return;
        }
        this.h = -1;
        this.n = 0L;
    }

    public final void d() {
        k();
        this.d.f();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.I || this.L) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public final void e() {
        int i;
        boolean z = this.L;
        l30 l30Var = this.b;
        if (z) {
            l30Var.I0();
        }
        d();
        if (!z || (i = this.l0) < 0) {
            return;
        }
        this.c.g1(i, this.t0.f);
        l30Var.post(new p68(this, (byte) 1));
    }

    public final void f(boolean z) {
        kxc kxcVar = this.M;
        d78 d78Var = this.t0;
        u38 u38Var = this.e;
        if (kxcVar != null) {
            wk c = vci.c(kxcVar, xk.a);
            if (kxcVar.resale_ton_only) {
                u38Var.b = oxa.B1(oxa.e1(md6.a0(null, null, 2131745674, vci.c(kxcVar, xk.b).d()), true), true);
                u38Var.c = oxa.c1(md6.H(',', "ResellGiftBuyEq", (int) c.a()));
            } else {
                u38Var.b = oxa.c1(md6.H(',', "ResellGiftBuy", (int) c.a()));
                u38Var.c = null;
            }
        } else {
            u38Var.b = (d78Var.getUserConfig().p() || d78Var.a) ? this.r != null ? this.T : this.S : this.R;
            u38Var.c = null;
        }
        if (d78Var.N0() == this) {
            d78Var.V = this;
            d78Var.U.i((CharSequence) u38Var.b, z, true);
            d78Var.U.g((SpannableStringBuilder) u38Var.c, z);
        }
    }

    public final void g() {
        e61 e61Var = this.t0.U;
        if (e61Var != null) {
            e61Var.updateColors();
        }
        r68 r68Var = this.w;
        if (r68Var != null) {
            r68Var.invalidate();
        }
        j(true);
        pm.e0(this.b, new w57(this, (byte) 11));
        c78 c78Var = this.I;
        if (c78Var != null) {
            l(c78Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.t0.f;
        View view = this.x;
        c78 c78Var = this.I;
        if (c78Var == null || (i = this.l0) < 0) {
            this.K = false;
            this.L = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (c78Var != null) {
                c78Var.setVisibility(4);
                boolean z = this.K;
                if (c78Var.M != z) {
                    c78Var.M = z;
                    c78Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        z85 z85Var = this.c;
        this.J = z85Var.m(i);
        l30 l30Var = this.b;
        int paddingTop = l30Var.getPaddingTop() + i2;
        int K0 = z85Var.K0();
        View view2 = this.J;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.L = z2;
            this.K = !z2;
            c78Var.setVisibility(0);
            c78Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + l30Var.getTop()) - c78Var.getTop());
        } else if (K0 == -1 || K0 <= this.l0) {
            this.L = false;
            this.K = false;
            c78Var.setVisibility(0);
            c78Var.setTranslationY((pm.M(1.0f) + getHeight()) - c78Var.getTop());
        } else {
            this.L = true;
            this.K = false;
            c78Var.setVisibility(0);
            c78Var.setTranslationY((l30Var.getTop() + paddingTop) - c78Var.getTop());
        }
        boolean z3 = this.K;
        if (c78Var.M != z3) {
            c78Var.M = z3;
            c78Var.invalidate();
        }
        view.setTranslationY(this.L ? pm.M(36.0f) + i2 : 0.0f);
        l30Var.invalidate();
        invalidate();
    }

    public final void i() {
        n57 messageObject;
        r68 r68Var = this.w;
        if (r68Var != null) {
            nb2[] cells = r68Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                nb2 nb2Var = cells[i];
                if (nb2Var != null && (messageObject = nb2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    y68 y68Var = this.f;
                    if (y68Var != null) {
                        messageObject.e1 = y68Var.getColorId();
                    }
                    messageObject.f1 = this.n;
                    messageObject.g1 = this.s;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
        }
    }

    public final void j(boolean z) {
        dmc dmcVar;
        dmc dmcVar2;
        d78 d78Var;
        j68 j68Var;
        int i;
        y68 y68Var = this.f;
        if (y68Var != null) {
            y68Var.a(this.h, z);
        }
        a78 a78Var = this.a;
        if (a78Var != null) {
            ztb ztbVar = this.r;
            if (ztbVar != null) {
                a78Var.e(ztbVar.document_id, true, z);
                a78Var.c(hd7.a(this.r), z);
                a78Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (pth.z()) {
                    a78Var.e(0L, false, z);
                } else {
                    w8d b2 = rd7.w1(yhf.w0).b2(0L);
                    a78Var.e(b2 != null ? pth.f(b2.emoji_status) : 0L, pth.z(), z);
                }
                a78Var.b(this.h, z);
                a78Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.q0;
        if (!z2 && (j68Var = (d78Var = this.t0).e) != null) {
            ztb ztbVar2 = this.r;
            if (ztbVar2 != null) {
                j68Var.c(hd7.a(ztbVar2), z);
            } else {
                i = ((e) d78Var).currentAccount;
                j68Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.c0;
            k();
            int i3 = this.c0;
            gd2 gd2Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    gd2Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                gd2Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            l30 l30Var = this.b;
            if (i4 >= l30Var.getChildCount()) {
                return;
            }
            View childAt = l30Var.getChildAt(i4);
            if (childAt instanceof n68) {
                n68 n68Var = (n68) childAt;
                ztb ztbVar3 = this.r;
                n68Var.b((ztbVar3 != null && ztbVar3.collectible_id == n68Var.getGiftId()) || ((dmcVar2 = this.s) != null && dmcVar2.collectible_id == n68Var.getGiftId()), true);
            } else if (childAt instanceof b05) {
                b05 b05Var = (b05) childAt;
                ztb ztbVar4 = this.r;
                b05Var.f((ztbVar4 != null && ztbVar4.collectible_id == b05Var.getGiftId()) || ((dmcVar = this.s) != null && dmcVar.collectible_id == b05Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        d78 d78Var = this.t0;
        eva evaVar = d78Var.b;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.g0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.j0 = 0;
        ArrayList arrayList = this.p0;
        arrayList.clear();
        this.U = 0;
        byte b = 1;
        this.W = 1;
        int i3 = 3;
        this.o0 = 3;
        this.V = 2;
        boolean z = this.q0;
        if (z || (this.h < 0 && this.r == null && this.s == null)) {
            i = 3;
        } else {
            this.c0 = 3;
            i = 5;
            this.o0 = 5;
            this.d0 = 4;
        }
        eva evaVar2 = z ? d78Var.c : evaVar;
        if ((!z || z) && evaVar2 != null) {
            ArrayList arrayList2 = evaVar2.l;
            this.o0 = i + 1;
            this.l0 = i;
            if (this.O == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    cwc cwcVar = ((btc) arrayList2.get(i4)).gift;
                    if (cwcVar instanceof kxc) {
                        arrayList.add((kxc) cwcVar);
                    }
                }
                int i5 = this.o0;
                this.f0 = i5;
                this.o0 = arrayList.size() + i5;
                int size = arrayList.size() + this.j0;
                this.j0 = size;
                int i6 = this.o0;
                this.g0 = i6;
                if (evaVar.i || !evaVar.j) {
                    this.h0 = i6;
                    int i7 = 3 - (size % 3);
                    if (size <= 0) {
                        i3 = 9;
                    } else if (i7 > 0) {
                        i3 = i7;
                    }
                    int i8 = i6 + i3;
                    this.o0 = i8;
                    this.j0 = size + i3;
                    this.i0 = i8;
                } else if (arrayList.isEmpty()) {
                    int i9 = this.o0;
                    this.n0 = i9;
                    this.o0 = i9 + 2;
                    this.m0 = i9 + 1;
                }
                if (b()) {
                    evaVar2.a();
                }
            } else if (this.N != null) {
                i2 = ((e) d78Var).currentAccount;
                long e = yhf.h(i2).e();
                for (int i10 = 0; i10 < this.N.e.size(); i10++) {
                    kxc kxcVar = (kxc) this.N.e.get(i10);
                    if (pth.n(kxcVar.owner_id) != e && pth.n(kxcVar.host_id) != e) {
                        arrayList.add(kxcVar);
                    }
                }
                int i11 = this.o0;
                this.f0 = i11;
                this.o0 = arrayList.size() + i11;
                int size2 = arrayList.size() + this.j0;
                this.j0 = size2;
                int i12 = this.o0;
                this.g0 = i12;
                pd9 pd9Var = this.N;
                if (pd9Var.A || !pd9Var.B) {
                    this.h0 = i12;
                    int i13 = 3 - (size2 % 3);
                    if (size2 <= 0) {
                        i3 = 9;
                    } else if (i13 > 0) {
                        i3 = i13;
                    }
                    int i14 = i12 + i3;
                    this.o0 = i14;
                    this.j0 = size2 + i3;
                    this.i0 = i14;
                }
                if (b()) {
                    this.N.r(false);
                }
            }
            int i15 = this.o0;
            i = i15 + 1;
            this.o0 = i;
            this.k0 = i15;
        }
        this.o0 = i + 1;
        this.b0 = i;
        c78 c78Var = this.I;
        if (c78Var != null) {
            c78Var.post(new p68(this, b));
        }
    }

    public final void l(c78 c78Var) {
        int i = eve.X5;
        d78 d78Var = this.t0;
        int themedColor = d78Var.getThemedColor(i);
        d78Var.getThemedColor(eve.U6);
        int themedColor2 = d78Var.getThemedColor(eve.t6);
        int themedColor3 = d78Var.getThemedColor(eve.A6);
        c78Var.w.setColor(themedColor);
        c78Var.y = eve.q1(0.06f, themedColor3);
        c78Var.H = themedColor2;
        c78Var.I = themedColor3;
        b78 b78Var = c78Var.a;
        for (int i2 = 0; i2 < b78Var.getChildCount(); i2++) {
            View childAt = b78Var.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(U == c78Var.d ? c78Var.I : c78Var.H);
                childAt.invalidate();
            }
        }
        b78Var.invalidate();
        c78Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        l30 l30Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            r68 r68Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + r68Var.getMeasuredHeight() + pm.m;
            ((ViewGroup.MarginLayoutParams) r68Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + pm.m;
            ((ViewGroup.MarginLayoutParams) l30Var.getLayoutParams()).topMargin = this.r0 - pm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - pm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - pm.M(16.0f);
            l30Var.setPadding(l30Var.getPaddingLeft(), pm.M(16.0f), l30Var.getPaddingRight(), l30Var.getPaddingBottom());
        } else {
            this.r0 = pm.M(230.0f) + pm.m;
            ((ViewGroup.MarginLayoutParams) l30Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - pm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
