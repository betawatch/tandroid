// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.style.URLSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ya7 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final c8 E;
    public final db7 F;
    public final FrameLayout G;
    public final db7 H;
    public final db7 I;
    public final int J;
    public final x27 K;
    public boolean L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public final Rect R;
    public int S;
    public float T;
    public int U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final ha1 b;
    public int b0;
    public final ka7 c;
    public boolean c0;
    public final wub d;
    public final /* synthetic */ eb7 d0;
    public final sa7 e;
    public final bv f;
    public final ua7 h;
    public final is n;
    public ea7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final ra7 w;
    public final ra7 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06db  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, dxb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ya7(eb7 eb7Var, Context context, int i) {
        super(r5);
        ga7 ga7Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        ya7 ya7Var;
        boolean z;
        db7 db7Var;
        db7 db7Var2;
        ya7 ya7Var2;
        int i2;
        wub m;
        boolean z2;
        ?? r11;
        int i3;
        ga7 ga7Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = eb7Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new x27((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new c7(this, (byte) 11));
        byte b3 = 6;
        ha1 ha1Var = new ha1(b3, context3, this);
        this.b = ha1Var;
        ab7 ab7Var = eb7Var.G;
        boolean z4 = eb7Var.b;
        ga7 ga7Var3 = eb7Var.d;
        Drawable m2 = ((fw1) ab7Var).m();
        if (((fw1) ab7Var).f == null) {
            int i4 = jwb.a;
        }
        ha1Var.P(m2);
        ha1Var.setOccupyStatusBar(false);
        ha1Var.setOutlineProvider(new lm0(this, b3));
        ha1Var.setClipToOutline(true);
        ha1Var.setElevation(am.M(4.0f));
        ka7 ka7Var = new ka7(context3, ab7Var);
        this.c = ka7Var;
        hxb.h(jwb.s8, ab7Var, ka7Var);
        sa7 sa7Var = new sa7(this);
        this.e = sa7Var;
        sa7Var.D = new dt1(this, b);
        byte b4 = 27;
        bv bvVar = new bv(this, context3, ab7Var, b4);
        this.f = bvVar;
        ua7 ua7Var = new ua7(this, bvVar, ab7Var);
        this.h = ua7Var;
        bvVar.setItemAnimator(ua7Var);
        bvVar.setOnScrollListener(new pq2(this, b4));
        bvVar.setOnItemClickListener(new va7(this));
        is isVar = new is(this, (byte) 5);
        this.n = isVar;
        bvVar.setAdapter(isVar);
        bvVar.setPadding(0, am.M(4.0f), 0, am.M(4.0f));
        j97 j97Var = new j97(this, b);
        byte b5 = 9;
        j97Var.O = new js1(this, b5);
        bvVar.setClipToPadding(false);
        bvVar.setLayoutManager(j97Var);
        bvVar.i(new ks1(b5));
        ha1Var.addView(bvVar);
        addView(ha1Var, b1f.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        ha1Var.addView(ka7Var, b1f.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, ab7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new oa7(this, (byte) 1));
        rm0 c = eb7Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(o2e.k(ab7Var));
        c.r(am.M(8.0f));
        c.T.e = true;
        c.s(am.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, b1f.c(-2.0f, -2));
        if (i == 0) {
            ea7 ea7Var = ga7Var3.a;
            boolean z5 = ga7Var3.s;
            if (ea7Var != null) {
                boolean z6 = ea7Var.j;
                float f = 48.0f;
                if (!z6 || ga7Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    ga7Var = ga7Var3;
                } else {
                    LinearLayout j = gp9.j(context3, 1);
                    if (z4) {
                        i3 = 2131746088;
                        ga7Var2 = ga7Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        ga7Var2 = ga7Var3;
                        obj = null;
                        c8 c8Var = new c8(0, eb7Var.G, context3, true, false);
                        c8Var.k(jh6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: la7
                            public final /* synthetic */ ya7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i5;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b6 = b2;
                                ya7 ya7Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        ya7Var3.d0.d.d = null;
                                        ya7Var3.e.e(false);
                                        ya7Var3.g(false, false);
                                        ya7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        sa7 sa7Var2 = ya7Var3.e;
                                        eb7 eb7Var2 = ya7Var3.d0;
                                        if (ya7Var3.a(null) != null) {
                                            if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                                sub subVar = sa7Var2.W;
                                                ca7 a = ya7Var3.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                                ga7 ga7Var4 = eb7Var2.d;
                                                int i6 = sa7Var2.u;
                                                ga7Var4.e = i6;
                                                int i7 = sa7Var2.v;
                                                ga7Var4.f = i7;
                                                ga7Var4.d = wv1.b(i6, i7, a);
                                                eb7Var2.b();
                                                eb7Var2.a(true);
                                                break;
                                            } else {
                                                ya7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        sa7 sa7Var3 = ya7Var3.e;
                                        eb7 eb7Var3 = ya7Var3.d0;
                                        ga7 ga7Var5 = eb7Var3.d;
                                        int i8 = eb7Var3.x;
                                        boolean z7 = eb7Var3.b;
                                        if (ga7Var5.d != null && !z7) {
                                            ga7Var5.d = null;
                                            sa7Var3.e(false);
                                            ya7Var3.g(false, true);
                                            ya7Var3.l(true);
                                            break;
                                        } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i8).n4.X1.f()) {
                                            ca7 a2 = ya7Var3.a(null);
                                            if (a2 != null) {
                                                if (!sa7Var3.w()) {
                                                    ga7Var5.e = 0;
                                                    int min = Math.min(li7.s1(i8).n4.X1.f(), wv1.d(a2));
                                                    ga7Var5.f = min;
                                                    ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                                    View b7 = ya7Var3.b();
                                                    if (b7 instanceof td2) {
                                                        sa7Var3.Z((td2) b7, ga7Var5.e, ga7Var5.f);
                                                    }
                                                    if (!z7) {
                                                        ya7Var3.s.getSwipeBack().e(ya7Var3.J);
                                                    }
                                                    ya7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    ga7Var5.e = sa7Var3.u;
                                                    ga7Var5.f = sa7Var3.v;
                                                    sub subVar2 = sa7Var3.W;
                                                    ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var3.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                                    eb7Var3.b();
                                                    eb7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ya7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        ya7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        ya7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        ya7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        eb7 eb7Var4 = ya7Var3.d0;
                                        if (!eb7Var4.b) {
                                            rt1 rt1Var = (rt1) eb7Var4;
                                            rt1Var.a(true);
                                            hw1 hw1Var = rt1Var.I;
                                            hw1Var.F5 = null;
                                            hw1Var.D5 = null;
                                            hw1Var.x5.f(null, null, hw1Var.l6, null);
                                            hw1Var.E6();
                                            break;
                                        } else {
                                            rt1 rt1Var2 = (rt1) eb7Var4;
                                            rt1Var2.a(true);
                                            hw1 hw1Var2 = rt1Var2.I;
                                            hw1Var2.D5 = null;
                                            hw1Var2.fc(hw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        ya7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        ya7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        rt1 rt1Var3 = (rt1) ya7Var3.d0;
                                        rt1Var3.a(true);
                                        hw1 hw1Var3 = rt1Var3.I;
                                        hw1Var3.x5.d(null, hw1Var3.l6);
                                        hw1Var3.E6();
                                        break;
                                    case 10:
                                        ya7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        rt1 rt1Var4 = (rt1) ya7Var3.d0;
                                        rt1Var4.a(true);
                                        hw1 hw1Var4 = rt1Var4.I;
                                        hw1Var4.Y5 = null;
                                        ws1 ws1Var = hw1Var4.a0;
                                        if (ws1Var != null) {
                                            ws1Var.M3 = null;
                                            ws1Var.N3 = false;
                                        }
                                        ga7 ga7Var6 = hw1Var4.x5;
                                        if (ga7Var6 != null) {
                                            i5 = ((e) hw1Var4).currentAccount;
                                            ca7 ca7Var = hw1Var4.F5;
                                            ga7Var6.e(i5, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                        }
                                        hw1Var4.E6();
                                        break;
                                    case 12:
                                        ga7 ga7Var7 = ya7Var3.d0.d;
                                        if (ga7Var7.o) {
                                            boolean z8 = !ga7Var7.q;
                                            ga7Var7.q = z8;
                                            ya7Var3.H.a(z8, true);
                                            ya7Var3.I.a(ga7Var7.q, true);
                                            if (ya7Var3.r.e.size() > 0 && (message2 = ((ca7) ya7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = ga7Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (ya7Var3.r.f.size() > 0 && (message = ((ca7) ya7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = ga7Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            ya7Var3.i();
                                            ya7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        ga7 ga7Var8 = ya7Var3.d0.d;
                                        boolean z11 = ga7Var8.r;
                                        ga7Var8.r = !z11;
                                        ya7Var3.F.a(z11, true);
                                        if (ya7Var3.r.e.size() > 0 && (message4 = ((ca7) ya7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = ga7Var8.r;
                                        }
                                        if (ya7Var3.r.f.size() > 0 && (message3 = ((ca7) ya7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = ga7Var8.r;
                                        }
                                        ya7Var3.i();
                                        ya7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(c8Var, b1f.o(-1, 48));
                        l8 l8Var = new l8(context3, ab7Var);
                        hxb.i(l8Var, hxb.K(0.06f, jwb.E8), ab7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(l8Var, b1f.o(-1, 8));
                        c8 c8Var2 = new c8(0, eb7Var.G, context3, false, true);
                        i3 = 2131746088;
                        c8Var2.k(jh6.M0(2131746088, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: la7
                            public final /* synthetic */ ya7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i5;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b6 = z7;
                                ya7 ya7Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        ya7Var3.d0.d.d = null;
                                        ya7Var3.e.e(false);
                                        ya7Var3.g(false, false);
                                        ya7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        sa7 sa7Var2 = ya7Var3.e;
                                        eb7 eb7Var2 = ya7Var3.d0;
                                        if (ya7Var3.a(null) != null) {
                                            if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                                sub subVar = sa7Var2.W;
                                                ca7 a = ya7Var3.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                                ga7 ga7Var4 = eb7Var2.d;
                                                int i6 = sa7Var2.u;
                                                ga7Var4.e = i6;
                                                int i7 = sa7Var2.v;
                                                ga7Var4.f = i7;
                                                ga7Var4.d = wv1.b(i6, i7, a);
                                                eb7Var2.b();
                                                eb7Var2.a(true);
                                                break;
                                            } else {
                                                ya7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        sa7 sa7Var3 = ya7Var3.e;
                                        eb7 eb7Var3 = ya7Var3.d0;
                                        ga7 ga7Var5 = eb7Var3.d;
                                        int i8 = eb7Var3.x;
                                        boolean z72 = eb7Var3.b;
                                        if (ga7Var5.d != null && !z72) {
                                            ga7Var5.d = null;
                                            sa7Var3.e(false);
                                            ya7Var3.g(false, true);
                                            ya7Var3.l(true);
                                            break;
                                        } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i8).n4.X1.f()) {
                                            ca7 a2 = ya7Var3.a(null);
                                            if (a2 != null) {
                                                if (!sa7Var3.w()) {
                                                    ga7Var5.e = 0;
                                                    int min = Math.min(li7.s1(i8).n4.X1.f(), wv1.d(a2));
                                                    ga7Var5.f = min;
                                                    ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                                    View b7 = ya7Var3.b();
                                                    if (b7 instanceof td2) {
                                                        sa7Var3.Z((td2) b7, ga7Var5.e, ga7Var5.f);
                                                    }
                                                    if (!z72) {
                                                        ya7Var3.s.getSwipeBack().e(ya7Var3.J);
                                                    }
                                                    ya7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    ga7Var5.e = sa7Var3.u;
                                                    ga7Var5.f = sa7Var3.v;
                                                    sub subVar2 = sa7Var3.W;
                                                    ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var3.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                                    eb7Var3.b();
                                                    eb7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ya7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        ya7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        ya7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        ya7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        eb7 eb7Var4 = ya7Var3.d0;
                                        if (!eb7Var4.b) {
                                            rt1 rt1Var = (rt1) eb7Var4;
                                            rt1Var.a(true);
                                            hw1 hw1Var = rt1Var.I;
                                            hw1Var.F5 = null;
                                            hw1Var.D5 = null;
                                            hw1Var.x5.f(null, null, hw1Var.l6, null);
                                            hw1Var.E6();
                                            break;
                                        } else {
                                            rt1 rt1Var2 = (rt1) eb7Var4;
                                            rt1Var2.a(true);
                                            hw1 hw1Var2 = rt1Var2.I;
                                            hw1Var2.D5 = null;
                                            hw1Var2.fc(hw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        ya7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        ya7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        rt1 rt1Var3 = (rt1) ya7Var3.d0;
                                        rt1Var3.a(true);
                                        hw1 hw1Var3 = rt1Var3.I;
                                        hw1Var3.x5.d(null, hw1Var3.l6);
                                        hw1Var3.E6();
                                        break;
                                    case 10:
                                        ya7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        rt1 rt1Var4 = (rt1) ya7Var3.d0;
                                        rt1Var4.a(true);
                                        hw1 hw1Var4 = rt1Var4.I;
                                        hw1Var4.Y5 = null;
                                        ws1 ws1Var = hw1Var4.a0;
                                        if (ws1Var != null) {
                                            ws1Var.M3 = null;
                                            ws1Var.N3 = false;
                                        }
                                        ga7 ga7Var6 = hw1Var4.x5;
                                        if (ga7Var6 != null) {
                                            i5 = ((e) hw1Var4).currentAccount;
                                            ca7 ca7Var = hw1Var4.F5;
                                            ga7Var6.e(i5, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                        }
                                        hw1Var4.E6();
                                        break;
                                    case 12:
                                        ga7 ga7Var7 = ya7Var3.d0.d;
                                        if (ga7Var7.o) {
                                            boolean z8 = !ga7Var7.q;
                                            ga7Var7.q = z8;
                                            ya7Var3.H.a(z8, true);
                                            ya7Var3.I.a(ga7Var7.q, true);
                                            if (ya7Var3.r.e.size() > 0 && (message2 = ((ca7) ya7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = ga7Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (ya7Var3.r.f.size() > 0 && (message = ((ca7) ya7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = ga7Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            ya7Var3.i();
                                            ya7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        ga7 ga7Var8 = ya7Var3.d0.d;
                                        boolean z11 = ga7Var8.r;
                                        ga7Var8.r = !z11;
                                        ya7Var3.F.a(z11, true);
                                        if (ya7Var3.r.e.size() > 0 && (message4 = ((ca7) ya7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = ga7Var8.r;
                                        }
                                        if (ya7Var3.r.f.size() > 0 && (message3 = ((ca7) ya7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = ga7Var8.r;
                                        }
                                        ya7Var3.i();
                                        ya7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(c8Var2, b1f.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i5 = i3;
                    ?? r112 = obj;
                    ra7 ra7Var = new ra7(context, 1, true, false, eb7Var.G, (byte) 0);
                    this.w = ra7Var;
                    ra7Var.k(jh6.M0(z4 ? i5 : 2131745303, r112), R.drawable.menu_select_quote, r112);
                    ra7 ra7Var2 = new ra7(context, 1, true, false, eb7Var.G, (byte) 1);
                    context3 = context;
                    this.x = ra7Var2;
                    ra7Var2.k(jh6.M0(2131752031, r112), R.drawable.menu_quote_delete, r112);
                    int i6 = jwb.I5;
                    Drawable Y = jwb.Y(jwb.w0(i6, ab7Var), 6, 0);
                    dxb M = hxb.M(i6);
                    frameLayout.setBackground(Y);
                    hxb.j(frameLayout, Y, r112, M, ab7Var);
                    final byte b6 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: la7
                        public final /* synthetic */ ya7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b6;
                            ya7 ya7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    ya7Var3.d0.d.d = null;
                                    ya7Var3.e.e(false);
                                    ya7Var3.g(false, false);
                                    ya7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    sa7 sa7Var2 = ya7Var3.e;
                                    eb7 eb7Var2 = ya7Var3.d0;
                                    if (ya7Var3.a(null) != null) {
                                        if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                            sub subVar = sa7Var2.W;
                                            ca7 a = ya7Var3.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                            ga7 ga7Var4 = eb7Var2.d;
                                            int i62 = sa7Var2.u;
                                            ga7Var4.e = i62;
                                            int i7 = sa7Var2.v;
                                            ga7Var4.f = i7;
                                            ga7Var4.d = wv1.b(i62, i7, a);
                                            eb7Var2.b();
                                            eb7Var2.a(true);
                                            break;
                                        } else {
                                            ya7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    sa7 sa7Var3 = ya7Var3.e;
                                    eb7 eb7Var3 = ya7Var3.d0;
                                    ga7 ga7Var5 = eb7Var3.d;
                                    int i8 = eb7Var3.x;
                                    boolean z72 = eb7Var3.b;
                                    if (ga7Var5.d != null && !z72) {
                                        ga7Var5.d = null;
                                        sa7Var3.e(false);
                                        ya7Var3.g(false, true);
                                        ya7Var3.l(true);
                                        break;
                                    } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i8).n4.X1.f()) {
                                        ca7 a2 = ya7Var3.a(null);
                                        if (a2 != null) {
                                            if (!sa7Var3.w()) {
                                                ga7Var5.e = 0;
                                                int min = Math.min(li7.s1(i8).n4.X1.f(), wv1.d(a2));
                                                ga7Var5.f = min;
                                                ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                                View b7 = ya7Var3.b();
                                                if (b7 instanceof td2) {
                                                    sa7Var3.Z((td2) b7, ga7Var5.e, ga7Var5.f);
                                                }
                                                if (!z72) {
                                                    ya7Var3.s.getSwipeBack().e(ya7Var3.J);
                                                }
                                                ya7Var3.g(true, true);
                                                break;
                                            } else {
                                                ga7Var5.e = sa7Var3.u;
                                                ga7Var5.f = sa7Var3.v;
                                                sub subVar2 = sa7Var3.W;
                                                ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var3.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                                eb7Var3.b();
                                                eb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ya7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ya7Var3.d0.c(false);
                                    break;
                                case 4:
                                    ya7Var3.d0.c(false);
                                    break;
                                case 5:
                                    ya7Var3.d0.a(true);
                                    break;
                                case 6:
                                    eb7 eb7Var4 = ya7Var3.d0;
                                    if (!eb7Var4.b) {
                                        rt1 rt1Var = (rt1) eb7Var4;
                                        rt1Var.a(true);
                                        hw1 hw1Var = rt1Var.I;
                                        hw1Var.F5 = null;
                                        hw1Var.D5 = null;
                                        hw1Var.x5.f(null, null, hw1Var.l6, null);
                                        hw1Var.E6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) eb7Var4;
                                        rt1Var2.a(true);
                                        hw1 hw1Var2 = rt1Var2.I;
                                        hw1Var2.D5 = null;
                                        hw1Var2.fc(hw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ya7Var3.d0.c(true);
                                    break;
                                case 8:
                                    ya7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) ya7Var3.d0;
                                    rt1Var3.a(true);
                                    hw1 hw1Var3 = rt1Var3.I;
                                    hw1Var3.x5.d(null, hw1Var3.l6);
                                    hw1Var3.E6();
                                    break;
                                case 10:
                                    ya7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) ya7Var3.d0;
                                    rt1Var4.a(true);
                                    hw1 hw1Var4 = rt1Var4.I;
                                    hw1Var4.Y5 = null;
                                    ws1 ws1Var = hw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    ga7 ga7Var6 = hw1Var4.x5;
                                    if (ga7Var6 != null) {
                                        i52 = ((e) hw1Var4).currentAccount;
                                        ca7 ca7Var = hw1Var4.F5;
                                        ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                    }
                                    hw1Var4.E6();
                                    break;
                                case 12:
                                    ga7 ga7Var7 = ya7Var3.d0.d;
                                    if (ga7Var7.o) {
                                        boolean z8 = !ga7Var7.q;
                                        ga7Var7.q = z8;
                                        ya7Var3.H.a(z8, true);
                                        ya7Var3.I.a(ga7Var7.q, true);
                                        if (ya7Var3.r.e.size() > 0 && (message2 = ((ca7) ya7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ga7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ya7Var3.r.f.size() > 0 && (message = ((ca7) ya7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ga7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ya7Var3.i();
                                        ya7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ga7 ga7Var8 = ya7Var3.d0.d;
                                    boolean z11 = ga7Var8.r;
                                    ga7Var8.r = !z11;
                                    ya7Var3.F.a(z11, true);
                                    if (ya7Var3.r.e.size() > 0 && (message4 = ((ca7) ya7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = ga7Var8.r;
                                    }
                                    if (ya7Var3.r.f.size() > 0 && (message3 = ((ca7) ya7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = ga7Var8.r;
                                    }
                                    ya7Var3.i();
                                    ya7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(ra7Var, b1f.c(48.0f, -1));
                    frameLayout.addView(ra7Var2, b1f.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, b1f.o(-1, 48));
                    ga7Var = ga7Var2;
                    r11 = r112;
                }
                if (!ga7Var.t && !z2 && !ga7Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    c8 c8Var3 = new c8(1, eb7Var.G, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(jh6.M0(2131745909, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: la7
                        public final /* synthetic */ ya7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b7;
                            ya7 ya7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    ya7Var3.d0.d.d = null;
                                    ya7Var3.e.e(false);
                                    ya7Var3.g(false, false);
                                    ya7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    sa7 sa7Var2 = ya7Var3.e;
                                    eb7 eb7Var2 = ya7Var3.d0;
                                    if (ya7Var3.a(null) != null) {
                                        if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                            sub subVar = sa7Var2.W;
                                            ca7 a = ya7Var3.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                            ga7 ga7Var4 = eb7Var2.d;
                                            int i62 = sa7Var2.u;
                                            ga7Var4.e = i62;
                                            int i7 = sa7Var2.v;
                                            ga7Var4.f = i7;
                                            ga7Var4.d = wv1.b(i62, i7, a);
                                            eb7Var2.b();
                                            eb7Var2.a(true);
                                            break;
                                        } else {
                                            ya7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    sa7 sa7Var3 = ya7Var3.e;
                                    eb7 eb7Var3 = ya7Var3.d0;
                                    ga7 ga7Var5 = eb7Var3.d;
                                    int i8 = eb7Var3.x;
                                    boolean z72 = eb7Var3.b;
                                    if (ga7Var5.d != null && !z72) {
                                        ga7Var5.d = null;
                                        sa7Var3.e(false);
                                        ya7Var3.g(false, true);
                                        ya7Var3.l(true);
                                        break;
                                    } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i8).n4.X1.f()) {
                                        ca7 a2 = ya7Var3.a(null);
                                        if (a2 != null) {
                                            if (!sa7Var3.w()) {
                                                ga7Var5.e = 0;
                                                int min = Math.min(li7.s1(i8).n4.X1.f(), wv1.d(a2));
                                                ga7Var5.f = min;
                                                ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                                View b72 = ya7Var3.b();
                                                if (b72 instanceof td2) {
                                                    sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                                }
                                                if (!z72) {
                                                    ya7Var3.s.getSwipeBack().e(ya7Var3.J);
                                                }
                                                ya7Var3.g(true, true);
                                                break;
                                            } else {
                                                ga7Var5.e = sa7Var3.u;
                                                ga7Var5.f = sa7Var3.v;
                                                sub subVar2 = sa7Var3.W;
                                                ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var3.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                                eb7Var3.b();
                                                eb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ya7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ya7Var3.d0.c(false);
                                    break;
                                case 4:
                                    ya7Var3.d0.c(false);
                                    break;
                                case 5:
                                    ya7Var3.d0.a(true);
                                    break;
                                case 6:
                                    eb7 eb7Var4 = ya7Var3.d0;
                                    if (!eb7Var4.b) {
                                        rt1 rt1Var = (rt1) eb7Var4;
                                        rt1Var.a(true);
                                        hw1 hw1Var = rt1Var.I;
                                        hw1Var.F5 = null;
                                        hw1Var.D5 = null;
                                        hw1Var.x5.f(null, null, hw1Var.l6, null);
                                        hw1Var.E6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) eb7Var4;
                                        rt1Var2.a(true);
                                        hw1 hw1Var2 = rt1Var2.I;
                                        hw1Var2.D5 = null;
                                        hw1Var2.fc(hw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ya7Var3.d0.c(true);
                                    break;
                                case 8:
                                    ya7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) ya7Var3.d0;
                                    rt1Var3.a(true);
                                    hw1 hw1Var3 = rt1Var3.I;
                                    hw1Var3.x5.d(null, hw1Var3.l6);
                                    hw1Var3.E6();
                                    break;
                                case 10:
                                    ya7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) ya7Var3.d0;
                                    rt1Var4.a(true);
                                    hw1 hw1Var4 = rt1Var4.I;
                                    hw1Var4.Y5 = null;
                                    ws1 ws1Var = hw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    ga7 ga7Var6 = hw1Var4.x5;
                                    if (ga7Var6 != null) {
                                        i52 = ((e) hw1Var4).currentAccount;
                                        ca7 ca7Var = hw1Var4.F5;
                                        ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                    }
                                    hw1Var4.E6();
                                    break;
                                case 12:
                                    ga7 ga7Var7 = ya7Var3.d0.d;
                                    if (ga7Var7.o) {
                                        boolean z8 = !ga7Var7.q;
                                        ga7Var7.q = z8;
                                        ya7Var3.H.a(z8, true);
                                        ya7Var3.I.a(ga7Var7.q, true);
                                        if (ya7Var3.r.e.size() > 0 && (message2 = ((ca7) ya7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ga7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ya7Var3.r.f.size() > 0 && (message = ((ca7) ya7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ga7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ya7Var3.i();
                                        ya7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ga7 ga7Var8 = ya7Var3.d0.d;
                                    boolean z11 = ga7Var8.r;
                                    ga7Var8.r = !z11;
                                    ya7Var3.F.a(z11, true);
                                    if (ya7Var3.r.e.size() > 0 && (message4 = ((ca7) ya7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = ga7Var8.r;
                                    }
                                    if (ya7Var3.r.f.size() > 0 && (message3 = ((ca7) ya7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = ga7Var8.r;
                                    }
                                    ya7Var3.i();
                                    ya7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    c8 c8Var4 = new c8(1, eb7Var.G, context3, false, false);
                    this.E = c8Var4;
                    c8Var4.k(jh6.M0(2131746086, r11), R.drawable.msg_forward_replace, r11);
                    final byte b8 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: la7
                        public final /* synthetic */ ya7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b8;
                            ya7 ya7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    ya7Var3.d0.d.d = null;
                                    ya7Var3.e.e(false);
                                    ya7Var3.g(false, false);
                                    ya7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    sa7 sa7Var2 = ya7Var3.e;
                                    eb7 eb7Var2 = ya7Var3.d0;
                                    if (ya7Var3.a(null) != null) {
                                        if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                            sub subVar = sa7Var2.W;
                                            ca7 a = ya7Var3.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                            ga7 ga7Var4 = eb7Var2.d;
                                            int i62 = sa7Var2.u;
                                            ga7Var4.e = i62;
                                            int i7 = sa7Var2.v;
                                            ga7Var4.f = i7;
                                            ga7Var4.d = wv1.b(i62, i7, a);
                                            eb7Var2.b();
                                            eb7Var2.a(true);
                                            break;
                                        } else {
                                            ya7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    sa7 sa7Var3 = ya7Var3.e;
                                    eb7 eb7Var3 = ya7Var3.d0;
                                    ga7 ga7Var5 = eb7Var3.d;
                                    int i8 = eb7Var3.x;
                                    boolean z72 = eb7Var3.b;
                                    if (ga7Var5.d != null && !z72) {
                                        ga7Var5.d = null;
                                        sa7Var3.e(false);
                                        ya7Var3.g(false, true);
                                        ya7Var3.l(true);
                                        break;
                                    } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i8).n4.X1.f()) {
                                        ca7 a2 = ya7Var3.a(null);
                                        if (a2 != null) {
                                            if (!sa7Var3.w()) {
                                                ga7Var5.e = 0;
                                                int min = Math.min(li7.s1(i8).n4.X1.f(), wv1.d(a2));
                                                ga7Var5.f = min;
                                                ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                                View b72 = ya7Var3.b();
                                                if (b72 instanceof td2) {
                                                    sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                                }
                                                if (!z72) {
                                                    ya7Var3.s.getSwipeBack().e(ya7Var3.J);
                                                }
                                                ya7Var3.g(true, true);
                                                break;
                                            } else {
                                                ga7Var5.e = sa7Var3.u;
                                                ga7Var5.f = sa7Var3.v;
                                                sub subVar2 = sa7Var3.W;
                                                ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var3.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                                eb7Var3.b();
                                                eb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ya7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ya7Var3.d0.c(false);
                                    break;
                                case 4:
                                    ya7Var3.d0.c(false);
                                    break;
                                case 5:
                                    ya7Var3.d0.a(true);
                                    break;
                                case 6:
                                    eb7 eb7Var4 = ya7Var3.d0;
                                    if (!eb7Var4.b) {
                                        rt1 rt1Var = (rt1) eb7Var4;
                                        rt1Var.a(true);
                                        hw1 hw1Var = rt1Var.I;
                                        hw1Var.F5 = null;
                                        hw1Var.D5 = null;
                                        hw1Var.x5.f(null, null, hw1Var.l6, null);
                                        hw1Var.E6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) eb7Var4;
                                        rt1Var2.a(true);
                                        hw1 hw1Var2 = rt1Var2.I;
                                        hw1Var2.D5 = null;
                                        hw1Var2.fc(hw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ya7Var3.d0.c(true);
                                    break;
                                case 8:
                                    ya7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) ya7Var3.d0;
                                    rt1Var3.a(true);
                                    hw1 hw1Var3 = rt1Var3.I;
                                    hw1Var3.x5.d(null, hw1Var3.l6);
                                    hw1Var3.E6();
                                    break;
                                case 10:
                                    ya7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) ya7Var3.d0;
                                    rt1Var4.a(true);
                                    hw1 hw1Var4 = rt1Var4.I;
                                    hw1Var4.Y5 = null;
                                    ws1 ws1Var = hw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    ga7 ga7Var6 = hw1Var4.x5;
                                    if (ga7Var6 != null) {
                                        i52 = ((e) hw1Var4).currentAccount;
                                        ca7 ca7Var = hw1Var4.F5;
                                        ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                    }
                                    hw1Var4.E6();
                                    break;
                                case 12:
                                    ga7 ga7Var7 = ya7Var3.d0.d;
                                    if (ga7Var7.o) {
                                        boolean z8 = !ga7Var7.q;
                                        ga7Var7.q = z8;
                                        ya7Var3.H.a(z8, true);
                                        ya7Var3.I.a(ga7Var7.q, true);
                                        if (ya7Var3.r.e.size() > 0 && (message2 = ((ca7) ya7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ga7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ya7Var3.r.f.size() > 0 && (message = ((ca7) ya7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ga7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ya7Var3.i();
                                        ya7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ga7 ga7Var8 = ya7Var3.d0.d;
                                    boolean z11 = ga7Var8.r;
                                    ga7Var8.r = !z11;
                                    ya7Var3.F.a(z11, true);
                                    if (ya7Var3.r.e.size() > 0 && (message4 = ((ca7) ya7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = ga7Var8.r;
                                    }
                                    if (ya7Var3.r.f.size() > 0 && (message3 = ((ca7) ya7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = ga7Var8.r;
                                    }
                                    ya7Var3.i();
                                    ya7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, b1f.c(f2, -1));
                    frameLayout2.addView(c8Var3, b1f.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, b1f.o(-1, 48));
                }
                if (!z2 && !ga7Var.u) {
                    View l8Var2 = new l8(context3, ab7Var);
                    hxb.i(l8Var2, hxb.K(0.06f, jwb.E8), ab7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, b1f.o(-1, 8));
                }
                g(ga7Var.d != null, false);
                c8 c8Var5 = new c8(1, eb7Var.G, context3, false, false);
                c8Var5.k(jh6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b9 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: la7
                    public final /* synthetic */ ya7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i52;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b62 = b9;
                        ya7 ya7Var3 = this.b;
                        switch (b62) {
                            case 0:
                                ya7Var3.d0.d.d = null;
                                ya7Var3.e.e(false);
                                ya7Var3.g(false, false);
                                ya7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                sa7 sa7Var2 = ya7Var3.e;
                                eb7 eb7Var2 = ya7Var3.d0;
                                if (ya7Var3.a(null) != null) {
                                    if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                        sub subVar = sa7Var2.W;
                                        ca7 a = ya7Var3.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                        ga7 ga7Var4 = eb7Var2.d;
                                        int i62 = sa7Var2.u;
                                        ga7Var4.e = i62;
                                        int i7 = sa7Var2.v;
                                        ga7Var4.f = i7;
                                        ga7Var4.d = wv1.b(i62, i7, a);
                                        eb7Var2.b();
                                        eb7Var2.a(true);
                                        break;
                                    } else {
                                        ya7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                sa7 sa7Var3 = ya7Var3.e;
                                eb7 eb7Var3 = ya7Var3.d0;
                                ga7 ga7Var5 = eb7Var3.d;
                                int i8 = eb7Var3.x;
                                boolean z72 = eb7Var3.b;
                                if (ga7Var5.d != null && !z72) {
                                    ga7Var5.d = null;
                                    sa7Var3.e(false);
                                    ya7Var3.g(false, true);
                                    ya7Var3.l(true);
                                    break;
                                } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i8).n4.X1.f()) {
                                    ca7 a2 = ya7Var3.a(null);
                                    if (a2 != null) {
                                        if (!sa7Var3.w()) {
                                            ga7Var5.e = 0;
                                            int min = Math.min(li7.s1(i8).n4.X1.f(), wv1.d(a2));
                                            ga7Var5.f = min;
                                            ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                            View b72 = ya7Var3.b();
                                            if (b72 instanceof td2) {
                                                sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                            }
                                            if (!z72) {
                                                ya7Var3.s.getSwipeBack().e(ya7Var3.J);
                                            }
                                            ya7Var3.g(true, true);
                                            break;
                                        } else {
                                            ga7Var5.e = sa7Var3.u;
                                            ga7Var5.f = sa7Var3.v;
                                            sub subVar2 = sa7Var3.W;
                                            ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var3.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                            eb7Var3.b();
                                            eb7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    ya7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                ya7Var3.d0.c(false);
                                break;
                            case 4:
                                ya7Var3.d0.c(false);
                                break;
                            case 5:
                                ya7Var3.d0.a(true);
                                break;
                            case 6:
                                eb7 eb7Var4 = ya7Var3.d0;
                                if (!eb7Var4.b) {
                                    rt1 rt1Var = (rt1) eb7Var4;
                                    rt1Var.a(true);
                                    hw1 hw1Var = rt1Var.I;
                                    hw1Var.F5 = null;
                                    hw1Var.D5 = null;
                                    hw1Var.x5.f(null, null, hw1Var.l6, null);
                                    hw1Var.E6();
                                    break;
                                } else {
                                    rt1 rt1Var2 = (rt1) eb7Var4;
                                    rt1Var2.a(true);
                                    hw1 hw1Var2 = rt1Var2.I;
                                    hw1Var2.D5 = null;
                                    hw1Var2.fc(hw1Var2.F5);
                                    break;
                                }
                            case 7:
                                ya7Var3.d0.c(true);
                                break;
                            case 8:
                                ya7Var3.d0.a(true);
                                break;
                            case 9:
                                rt1 rt1Var3 = (rt1) ya7Var3.d0;
                                rt1Var3.a(true);
                                hw1 hw1Var3 = rt1Var3.I;
                                hw1Var3.x5.d(null, hw1Var3.l6);
                                hw1Var3.E6();
                                break;
                            case 10:
                                ya7Var3.d0.a(true);
                                break;
                            case 11:
                                rt1 rt1Var4 = (rt1) ya7Var3.d0;
                                rt1Var4.a(true);
                                hw1 hw1Var4 = rt1Var4.I;
                                hw1Var4.Y5 = null;
                                ws1 ws1Var = hw1Var4.a0;
                                if (ws1Var != null) {
                                    ws1Var.M3 = null;
                                    ws1Var.N3 = false;
                                }
                                ga7 ga7Var6 = hw1Var4.x5;
                                if (ga7Var6 != null) {
                                    i52 = ((e) hw1Var4).currentAccount;
                                    ca7 ca7Var = hw1Var4.F5;
                                    ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                }
                                hw1Var4.E6();
                                break;
                            case 12:
                                ga7 ga7Var7 = ya7Var3.d0.d;
                                if (ga7Var7.o) {
                                    boolean z8 = !ga7Var7.q;
                                    ga7Var7.q = z8;
                                    ya7Var3.H.a(z8, true);
                                    ya7Var3.I.a(ga7Var7.q, true);
                                    if (ya7Var3.r.e.size() > 0 && (message2 = ((ca7) ya7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = ga7Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (ya7Var3.r.f.size() > 0 && (message = ((ca7) ya7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = ga7Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    ya7Var3.i();
                                    ya7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                ga7 ga7Var8 = ya7Var3.d0.d;
                                boolean z11 = ga7Var8.r;
                                ga7Var8.r = !z11;
                                ya7Var3.F.a(z11, true);
                                if (ya7Var3.r.e.size() > 0 && (message4 = ((ca7) ya7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = ga7Var8.r;
                                }
                                if (ya7Var3.r.f.size() > 0 && (message3 = ((ca7) ya7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = ga7Var8.r;
                                }
                                ya7Var3.i();
                                ya7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, b1f.o(-1, 48));
                c8 c8Var6 = new c8(1, eb7Var.G, context, false, true);
                c8Var6.k(jh6.M0(z4 ? 2131751319 : 2131751318, r11), R.drawable.msg_delete, r11);
                int i7 = jwb.q7;
                int i8 = jwb.p7;
                c8Var6.c(i7, i8);
                c8Var6.i(0.12f, i8);
                final byte b10 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: la7
                    public final /* synthetic */ ya7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i52;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b62 = b10;
                        ya7 ya7Var3 = this.b;
                        switch (b62) {
                            case 0:
                                ya7Var3.d0.d.d = null;
                                ya7Var3.e.e(false);
                                ya7Var3.g(false, false);
                                ya7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                sa7 sa7Var2 = ya7Var3.e;
                                eb7 eb7Var2 = ya7Var3.d0;
                                if (ya7Var3.a(null) != null) {
                                    if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                        sub subVar = sa7Var2.W;
                                        ca7 a = ya7Var3.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                        ga7 ga7Var4 = eb7Var2.d;
                                        int i62 = sa7Var2.u;
                                        ga7Var4.e = i62;
                                        int i72 = sa7Var2.v;
                                        ga7Var4.f = i72;
                                        ga7Var4.d = wv1.b(i62, i72, a);
                                        eb7Var2.b();
                                        eb7Var2.a(true);
                                        break;
                                    } else {
                                        ya7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                sa7 sa7Var3 = ya7Var3.e;
                                eb7 eb7Var3 = ya7Var3.d0;
                                ga7 ga7Var5 = eb7Var3.d;
                                int i82 = eb7Var3.x;
                                boolean z72 = eb7Var3.b;
                                if (ga7Var5.d != null && !z72) {
                                    ga7Var5.d = null;
                                    sa7Var3.e(false);
                                    ya7Var3.g(false, true);
                                    ya7Var3.l(true);
                                    break;
                                } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i82).n4.X1.f()) {
                                    ca7 a2 = ya7Var3.a(null);
                                    if (a2 != null) {
                                        if (!sa7Var3.w()) {
                                            ga7Var5.e = 0;
                                            int min = Math.min(li7.s1(i82).n4.X1.f(), wv1.d(a2));
                                            ga7Var5.f = min;
                                            ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                            View b72 = ya7Var3.b();
                                            if (b72 instanceof td2) {
                                                sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                            }
                                            if (!z72) {
                                                ya7Var3.s.getSwipeBack().e(ya7Var3.J);
                                            }
                                            ya7Var3.g(true, true);
                                            break;
                                        } else {
                                            ga7Var5.e = sa7Var3.u;
                                            ga7Var5.f = sa7Var3.v;
                                            sub subVar2 = sa7Var3.W;
                                            ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var3.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                            eb7Var3.b();
                                            eb7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    ya7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                ya7Var3.d0.c(false);
                                break;
                            case 4:
                                ya7Var3.d0.c(false);
                                break;
                            case 5:
                                ya7Var3.d0.a(true);
                                break;
                            case 6:
                                eb7 eb7Var4 = ya7Var3.d0;
                                if (!eb7Var4.b) {
                                    rt1 rt1Var = (rt1) eb7Var4;
                                    rt1Var.a(true);
                                    hw1 hw1Var = rt1Var.I;
                                    hw1Var.F5 = null;
                                    hw1Var.D5 = null;
                                    hw1Var.x5.f(null, null, hw1Var.l6, null);
                                    hw1Var.E6();
                                    break;
                                } else {
                                    rt1 rt1Var2 = (rt1) eb7Var4;
                                    rt1Var2.a(true);
                                    hw1 hw1Var2 = rt1Var2.I;
                                    hw1Var2.D5 = null;
                                    hw1Var2.fc(hw1Var2.F5);
                                    break;
                                }
                            case 7:
                                ya7Var3.d0.c(true);
                                break;
                            case 8:
                                ya7Var3.d0.a(true);
                                break;
                            case 9:
                                rt1 rt1Var3 = (rt1) ya7Var3.d0;
                                rt1Var3.a(true);
                                hw1 hw1Var3 = rt1Var3.I;
                                hw1Var3.x5.d(null, hw1Var3.l6);
                                hw1Var3.E6();
                                break;
                            case 10:
                                ya7Var3.d0.a(true);
                                break;
                            case 11:
                                rt1 rt1Var4 = (rt1) ya7Var3.d0;
                                rt1Var4.a(true);
                                hw1 hw1Var4 = rt1Var4.I;
                                hw1Var4.Y5 = null;
                                ws1 ws1Var = hw1Var4.a0;
                                if (ws1Var != null) {
                                    ws1Var.M3 = null;
                                    ws1Var.N3 = false;
                                }
                                ga7 ga7Var6 = hw1Var4.x5;
                                if (ga7Var6 != null) {
                                    i52 = ((e) hw1Var4).currentAccount;
                                    ca7 ca7Var = hw1Var4.F5;
                                    ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                }
                                hw1Var4.E6();
                                break;
                            case 12:
                                ga7 ga7Var7 = ya7Var3.d0.d;
                                if (ga7Var7.o) {
                                    boolean z8 = !ga7Var7.q;
                                    ga7Var7.q = z8;
                                    ya7Var3.H.a(z8, true);
                                    ya7Var3.I.a(ga7Var7.q, true);
                                    if (ya7Var3.r.e.size() > 0 && (message2 = ((ca7) ya7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = ga7Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (ya7Var3.r.f.size() > 0 && (message = ((ca7) ya7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = ga7Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    ya7Var3.i();
                                    ya7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                ga7 ga7Var8 = ya7Var3.d0.d;
                                boolean z11 = ga7Var8.r;
                                ga7Var8.r = !z11;
                                ya7Var3.F.a(z11, true);
                                if (ya7Var3.r.e.size() > 0 && (message4 = ((ca7) ya7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = ga7Var8.r;
                                }
                                if (ya7Var3.r.f.size() > 0 && (message3 = ((ca7) ya7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = ga7Var8.r;
                                }
                                ya7Var3.i();
                                ya7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, b1f.o(-1, 48));
                context2 = context;
                ya7Var2 = this;
                viewOutlineProvider = r11;
                i2 = ya7Var2.a;
                if (i2 == 1) {
                    ya7Var2.r = ga7Var.b;
                } else if (i2 == 0) {
                    ya7Var2.r = ga7Var.a;
                } else if (i2 == 2) {
                    ya7Var2.r = ga7Var.c;
                }
                m = ya7Var2.e.m(context2);
                ya7Var2.d = m;
                m.setElevation(am.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                ya7Var2.addView(m, b1f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / am.p, 0.0f, 0.0f));
                ya7Var2.e.Q(ya7Var2.f);
            }
        }
        ga7Var = ga7Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || ga7Var.b == null) {
            final ya7 ya7Var3 = this;
            ya7Var = ya7Var3;
            if (i == 2) {
                ya7Var = ya7Var3;
                if (ga7Var.c != null) {
                    db7 db7Var3 = new db7(context, R.raw.position_below, jh6.M0(2131748654, null), R.raw.position_above, jh6.M0(2131748650, null), eb7Var.G);
                    ya7Var3.F = db7Var3;
                    db7Var3.a(!ga7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(db7Var3, b1f.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    ya7Var3.G = frameLayout3;
                    int i9 = jwb.I5;
                    pg0 Y2 = jwb.Y(jwb.w0(i9, ab7Var), 0, 0);
                    dxb M2 = hxb.M(i9);
                    frameLayout3.setBackground(Y2);
                    hxb.j(frameLayout3, Y2, null, M2, ab7Var);
                    db7 db7Var4 = new db7(context, R.raw.media_shrink, jh6.M0(2131748626, null), R.raw.media_enlarge, jh6.M0(2131748625, null), eb7Var.G);
                    ya7Var3.H = db7Var4;
                    db7Var4.setBackground(null);
                    db7Var4.setVisibility(ga7Var.p ? 4 : 0);
                    frameLayout3.addView(db7Var4, b1f.o(-1, 48));
                    db7 db7Var5 = new db7(context, R.raw.media_shrink, jh6.M0(2131748612, null), R.raw.media_enlarge, jh6.M0(2131748611, null), eb7Var.G);
                    ya7Var3.I = db7Var5;
                    db7Var5.setBackground(null);
                    db7Var5.setVisibility(!ga7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(ga7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(db7Var5, b1f.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, b1f.o(-1, 48));
                    frameLayout3.setVisibility((!ga7Var.n || ga7Var.o) ? 0 : 8);
                    db7Var4.a(ga7Var.q, false);
                    db7Var5.a(ga7Var.q, false);
                    View l8Var3 = new l8(context, ab7Var);
                    hxb.i(l8Var3, hxb.K(0.06f, jwb.E8), ab7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, b1f.o(-1, 8));
                    c8 c8Var7 = new c8(1, eb7Var.G, context, false, false);
                    c8Var7.k(jh6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b11 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(ya7Var3) { // from class: la7
                        public final /* synthetic */ ya7 b;

                        {
                            this.b = ya7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b11;
                            ya7 ya7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    ya7Var32.d0.d.d = null;
                                    ya7Var32.e.e(false);
                                    ya7Var32.g(false, false);
                                    ya7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    sa7 sa7Var2 = ya7Var32.e;
                                    eb7 eb7Var2 = ya7Var32.d0;
                                    if (ya7Var32.a(null) != null) {
                                        if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                            sub subVar = sa7Var2.W;
                                            ca7 a = ya7Var32.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                            ga7 ga7Var4 = eb7Var2.d;
                                            int i62 = sa7Var2.u;
                                            ga7Var4.e = i62;
                                            int i72 = sa7Var2.v;
                                            ga7Var4.f = i72;
                                            ga7Var4.d = wv1.b(i62, i72, a);
                                            eb7Var2.b();
                                            eb7Var2.a(true);
                                            break;
                                        } else {
                                            ya7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    sa7 sa7Var3 = ya7Var32.e;
                                    eb7 eb7Var3 = ya7Var32.d0;
                                    ga7 ga7Var5 = eb7Var3.d;
                                    int i82 = eb7Var3.x;
                                    boolean z72 = eb7Var3.b;
                                    if (ga7Var5.d != null && !z72) {
                                        ga7Var5.d = null;
                                        sa7Var3.e(false);
                                        ya7Var32.g(false, true);
                                        ya7Var32.l(true);
                                        break;
                                    } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i82).n4.X1.f()) {
                                        ca7 a2 = ya7Var32.a(null);
                                        if (a2 != null) {
                                            if (!sa7Var3.w()) {
                                                ga7Var5.e = 0;
                                                int min = Math.min(li7.s1(i82).n4.X1.f(), wv1.d(a2));
                                                ga7Var5.f = min;
                                                ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                                View b72 = ya7Var32.b();
                                                if (b72 instanceof td2) {
                                                    sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                                }
                                                if (!z72) {
                                                    ya7Var32.s.getSwipeBack().e(ya7Var32.J);
                                                }
                                                ya7Var32.g(true, true);
                                                break;
                                            } else {
                                                ga7Var5.e = sa7Var3.u;
                                                ga7Var5.f = sa7Var3.v;
                                                sub subVar2 = sa7Var3.W;
                                                ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var32.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                                eb7Var3.b();
                                                eb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ya7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ya7Var32.d0.c(false);
                                    break;
                                case 4:
                                    ya7Var32.d0.c(false);
                                    break;
                                case 5:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 6:
                                    eb7 eb7Var4 = ya7Var32.d0;
                                    if (!eb7Var4.b) {
                                        rt1 rt1Var = (rt1) eb7Var4;
                                        rt1Var.a(true);
                                        hw1 hw1Var = rt1Var.I;
                                        hw1Var.F5 = null;
                                        hw1Var.D5 = null;
                                        hw1Var.x5.f(null, null, hw1Var.l6, null);
                                        hw1Var.E6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) eb7Var4;
                                        rt1Var2.a(true);
                                        hw1 hw1Var2 = rt1Var2.I;
                                        hw1Var2.D5 = null;
                                        hw1Var2.fc(hw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ya7Var32.d0.c(true);
                                    break;
                                case 8:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) ya7Var32.d0;
                                    rt1Var3.a(true);
                                    hw1 hw1Var3 = rt1Var3.I;
                                    hw1Var3.x5.d(null, hw1Var3.l6);
                                    hw1Var3.E6();
                                    break;
                                case 10:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) ya7Var32.d0;
                                    rt1Var4.a(true);
                                    hw1 hw1Var4 = rt1Var4.I;
                                    hw1Var4.Y5 = null;
                                    ws1 ws1Var = hw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    ga7 ga7Var6 = hw1Var4.x5;
                                    if (ga7Var6 != null) {
                                        i52 = ((e) hw1Var4).currentAccount;
                                        ca7 ca7Var = hw1Var4.F5;
                                        ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                    }
                                    hw1Var4.E6();
                                    break;
                                case 12:
                                    ga7 ga7Var7 = ya7Var32.d0.d;
                                    if (ga7Var7.o) {
                                        boolean z8 = !ga7Var7.q;
                                        ga7Var7.q = z8;
                                        ya7Var32.H.a(z8, true);
                                        ya7Var32.I.a(ga7Var7.q, true);
                                        if (ya7Var32.r.e.size() > 0 && (message2 = ((ca7) ya7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ga7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ya7Var32.r.f.size() > 0 && (message = ((ca7) ya7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ga7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ya7Var32.i();
                                        ya7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ga7 ga7Var8 = ya7Var32.d0.d;
                                    boolean z11 = ga7Var8.r;
                                    ga7Var8.r = !z11;
                                    ya7Var32.F.a(z11, true);
                                    if (ya7Var32.r.e.size() > 0 && (message4 = ((ca7) ya7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ga7Var8.r;
                                    }
                                    if (ya7Var32.r.f.size() > 0 && (message3 = ((ca7) ya7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ga7Var8.r;
                                    }
                                    ya7Var32.i();
                                    ya7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, b1f.o(-1, 48));
                    c8 c8Var8 = new c8(1, eb7Var.G, context, false, true);
                    context2 = context;
                    c8Var8.k(jh6.M0(2131751320, null), R.drawable.msg_delete, null);
                    int i10 = jwb.q7;
                    int i11 = jwb.p7;
                    c8Var8.c(i10, i11);
                    final byte b12 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(ya7Var3) { // from class: la7
                        public final /* synthetic */ ya7 b;

                        {
                            this.b = ya7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b12;
                            ya7 ya7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    ya7Var32.d0.d.d = null;
                                    ya7Var32.e.e(false);
                                    ya7Var32.g(false, false);
                                    ya7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    sa7 sa7Var2 = ya7Var32.e;
                                    eb7 eb7Var2 = ya7Var32.d0;
                                    if (ya7Var32.a(null) != null) {
                                        if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                            sub subVar = sa7Var2.W;
                                            ca7 a = ya7Var32.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                            ga7 ga7Var4 = eb7Var2.d;
                                            int i62 = sa7Var2.u;
                                            ga7Var4.e = i62;
                                            int i72 = sa7Var2.v;
                                            ga7Var4.f = i72;
                                            ga7Var4.d = wv1.b(i62, i72, a);
                                            eb7Var2.b();
                                            eb7Var2.a(true);
                                            break;
                                        } else {
                                            ya7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    sa7 sa7Var3 = ya7Var32.e;
                                    eb7 eb7Var3 = ya7Var32.d0;
                                    ga7 ga7Var5 = eb7Var3.d;
                                    int i82 = eb7Var3.x;
                                    boolean z72 = eb7Var3.b;
                                    if (ga7Var5.d != null && !z72) {
                                        ga7Var5.d = null;
                                        sa7Var3.e(false);
                                        ya7Var32.g(false, true);
                                        ya7Var32.l(true);
                                        break;
                                    } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i82).n4.X1.f()) {
                                        ca7 a2 = ya7Var32.a(null);
                                        if (a2 != null) {
                                            if (!sa7Var3.w()) {
                                                ga7Var5.e = 0;
                                                int min = Math.min(li7.s1(i82).n4.X1.f(), wv1.d(a2));
                                                ga7Var5.f = min;
                                                ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                                View b72 = ya7Var32.b();
                                                if (b72 instanceof td2) {
                                                    sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                                }
                                                if (!z72) {
                                                    ya7Var32.s.getSwipeBack().e(ya7Var32.J);
                                                }
                                                ya7Var32.g(true, true);
                                                break;
                                            } else {
                                                ga7Var5.e = sa7Var3.u;
                                                ga7Var5.f = sa7Var3.v;
                                                sub subVar2 = sa7Var3.W;
                                                ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var32.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                                eb7Var3.b();
                                                eb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ya7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ya7Var32.d0.c(false);
                                    break;
                                case 4:
                                    ya7Var32.d0.c(false);
                                    break;
                                case 5:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 6:
                                    eb7 eb7Var4 = ya7Var32.d0;
                                    if (!eb7Var4.b) {
                                        rt1 rt1Var = (rt1) eb7Var4;
                                        rt1Var.a(true);
                                        hw1 hw1Var = rt1Var.I;
                                        hw1Var.F5 = null;
                                        hw1Var.D5 = null;
                                        hw1Var.x5.f(null, null, hw1Var.l6, null);
                                        hw1Var.E6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) eb7Var4;
                                        rt1Var2.a(true);
                                        hw1 hw1Var2 = rt1Var2.I;
                                        hw1Var2.D5 = null;
                                        hw1Var2.fc(hw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ya7Var32.d0.c(true);
                                    break;
                                case 8:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) ya7Var32.d0;
                                    rt1Var3.a(true);
                                    hw1 hw1Var3 = rt1Var3.I;
                                    hw1Var3.x5.d(null, hw1Var3.l6);
                                    hw1Var3.E6();
                                    break;
                                case 10:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) ya7Var32.d0;
                                    rt1Var4.a(true);
                                    hw1 hw1Var4 = rt1Var4.I;
                                    hw1Var4.Y5 = null;
                                    ws1 ws1Var = hw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    ga7 ga7Var6 = hw1Var4.x5;
                                    if (ga7Var6 != null) {
                                        i52 = ((e) hw1Var4).currentAccount;
                                        ca7 ca7Var = hw1Var4.F5;
                                        ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                    }
                                    hw1Var4.E6();
                                    break;
                                case 12:
                                    ga7 ga7Var7 = ya7Var32.d0.d;
                                    if (ga7Var7.o) {
                                        boolean z8 = !ga7Var7.q;
                                        ga7Var7.q = z8;
                                        ya7Var32.H.a(z8, true);
                                        ya7Var32.I.a(ga7Var7.q, true);
                                        if (ya7Var32.r.e.size() > 0 && (message2 = ((ca7) ya7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ga7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ya7Var32.r.f.size() > 0 && (message = ((ca7) ya7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ga7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ya7Var32.i();
                                        ya7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ga7 ga7Var8 = ya7Var32.d0.d;
                                    boolean z11 = ga7Var8.r;
                                    ga7Var8.r = !z11;
                                    ya7Var32.F.a(z11, true);
                                    if (ya7Var32.r.e.size() > 0 && (message4 = ((ca7) ya7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ga7Var8.r;
                                    }
                                    if (ya7Var32.r.f.size() > 0 && (message3 = ((ca7) ya7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ga7Var8.r;
                                    }
                                    ya7Var32.i();
                                    ya7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i11);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, b1f.o(-1, 48));
                    final byte b13 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(ya7Var3) { // from class: la7
                        public final /* synthetic */ ya7 b;

                        {
                            this.b = ya7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b13;
                            ya7 ya7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    ya7Var32.d0.d.d = null;
                                    ya7Var32.e.e(false);
                                    ya7Var32.g(false, false);
                                    ya7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    sa7 sa7Var2 = ya7Var32.e;
                                    eb7 eb7Var2 = ya7Var32.d0;
                                    if (ya7Var32.a(null) != null) {
                                        if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                            sub subVar = sa7Var2.W;
                                            ca7 a = ya7Var32.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                            ga7 ga7Var4 = eb7Var2.d;
                                            int i62 = sa7Var2.u;
                                            ga7Var4.e = i62;
                                            int i72 = sa7Var2.v;
                                            ga7Var4.f = i72;
                                            ga7Var4.d = wv1.b(i62, i72, a);
                                            eb7Var2.b();
                                            eb7Var2.a(true);
                                            break;
                                        } else {
                                            ya7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    sa7 sa7Var3 = ya7Var32.e;
                                    eb7 eb7Var3 = ya7Var32.d0;
                                    ga7 ga7Var5 = eb7Var3.d;
                                    int i82 = eb7Var3.x;
                                    boolean z72 = eb7Var3.b;
                                    if (ga7Var5.d != null && !z72) {
                                        ga7Var5.d = null;
                                        sa7Var3.e(false);
                                        ya7Var32.g(false, true);
                                        ya7Var32.l(true);
                                        break;
                                    } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i82).n4.X1.f()) {
                                        ca7 a2 = ya7Var32.a(null);
                                        if (a2 != null) {
                                            if (!sa7Var3.w()) {
                                                ga7Var5.e = 0;
                                                int min = Math.min(li7.s1(i82).n4.X1.f(), wv1.d(a2));
                                                ga7Var5.f = min;
                                                ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                                View b72 = ya7Var32.b();
                                                if (b72 instanceof td2) {
                                                    sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                                }
                                                if (!z72) {
                                                    ya7Var32.s.getSwipeBack().e(ya7Var32.J);
                                                }
                                                ya7Var32.g(true, true);
                                                break;
                                            } else {
                                                ga7Var5.e = sa7Var3.u;
                                                ga7Var5.f = sa7Var3.v;
                                                sub subVar2 = sa7Var3.W;
                                                ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var32.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                                eb7Var3.b();
                                                eb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ya7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ya7Var32.d0.c(false);
                                    break;
                                case 4:
                                    ya7Var32.d0.c(false);
                                    break;
                                case 5:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 6:
                                    eb7 eb7Var4 = ya7Var32.d0;
                                    if (!eb7Var4.b) {
                                        rt1 rt1Var = (rt1) eb7Var4;
                                        rt1Var.a(true);
                                        hw1 hw1Var = rt1Var.I;
                                        hw1Var.F5 = null;
                                        hw1Var.D5 = null;
                                        hw1Var.x5.f(null, null, hw1Var.l6, null);
                                        hw1Var.E6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) eb7Var4;
                                        rt1Var2.a(true);
                                        hw1 hw1Var2 = rt1Var2.I;
                                        hw1Var2.D5 = null;
                                        hw1Var2.fc(hw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ya7Var32.d0.c(true);
                                    break;
                                case 8:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) ya7Var32.d0;
                                    rt1Var3.a(true);
                                    hw1 hw1Var3 = rt1Var3.I;
                                    hw1Var3.x5.d(null, hw1Var3.l6);
                                    hw1Var3.E6();
                                    break;
                                case 10:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) ya7Var32.d0;
                                    rt1Var4.a(true);
                                    hw1 hw1Var4 = rt1Var4.I;
                                    hw1Var4.Y5 = null;
                                    ws1 ws1Var = hw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    ga7 ga7Var6 = hw1Var4.x5;
                                    if (ga7Var6 != null) {
                                        i52 = ((e) hw1Var4).currentAccount;
                                        ca7 ca7Var = hw1Var4.F5;
                                        ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                    }
                                    hw1Var4.E6();
                                    break;
                                case 12:
                                    ga7 ga7Var7 = ya7Var32.d0.d;
                                    if (ga7Var7.o) {
                                        boolean z8 = !ga7Var7.q;
                                        ga7Var7.q = z8;
                                        ya7Var32.H.a(z8, true);
                                        ya7Var32.I.a(ga7Var7.q, true);
                                        if (ya7Var32.r.e.size() > 0 && (message2 = ((ca7) ya7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ga7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ya7Var32.r.f.size() > 0 && (message = ((ca7) ya7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ga7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ya7Var32.i();
                                        ya7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ga7 ga7Var8 = ya7Var32.d0.d;
                                    boolean z11 = ga7Var8.r;
                                    ga7Var8.r = !z11;
                                    ya7Var32.F.a(z11, true);
                                    if (ya7Var32.r.e.size() > 0 && (message4 = ((ca7) ya7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ga7Var8.r;
                                    }
                                    if (ya7Var32.r.f.size() > 0 && (message3 = ((ca7) ya7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ga7Var8.r;
                                    }
                                    ya7Var32.i();
                                    ya7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b14 = 13;
                    db7Var3.setOnClickListener(new View.OnClickListener(ya7Var3) { // from class: la7
                        public final /* synthetic */ ya7 b;

                        {
                            this.b = ya7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b14;
                            ya7 ya7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    ya7Var32.d0.d.d = null;
                                    ya7Var32.e.e(false);
                                    ya7Var32.g(false, false);
                                    ya7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    sa7 sa7Var2 = ya7Var32.e;
                                    eb7 eb7Var2 = ya7Var32.d0;
                                    if (ya7Var32.a(null) != null) {
                                        if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                            sub subVar = sa7Var2.W;
                                            ca7 a = ya7Var32.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                            ga7 ga7Var4 = eb7Var2.d;
                                            int i62 = sa7Var2.u;
                                            ga7Var4.e = i62;
                                            int i72 = sa7Var2.v;
                                            ga7Var4.f = i72;
                                            ga7Var4.d = wv1.b(i62, i72, a);
                                            eb7Var2.b();
                                            eb7Var2.a(true);
                                            break;
                                        } else {
                                            ya7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    sa7 sa7Var3 = ya7Var32.e;
                                    eb7 eb7Var3 = ya7Var32.d0;
                                    ga7 ga7Var5 = eb7Var3.d;
                                    int i82 = eb7Var3.x;
                                    boolean z72 = eb7Var3.b;
                                    if (ga7Var5.d != null && !z72) {
                                        ga7Var5.d = null;
                                        sa7Var3.e(false);
                                        ya7Var32.g(false, true);
                                        ya7Var32.l(true);
                                        break;
                                    } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i82).n4.X1.f()) {
                                        ca7 a2 = ya7Var32.a(null);
                                        if (a2 != null) {
                                            if (!sa7Var3.w()) {
                                                ga7Var5.e = 0;
                                                int min = Math.min(li7.s1(i82).n4.X1.f(), wv1.d(a2));
                                                ga7Var5.f = min;
                                                ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                                View b72 = ya7Var32.b();
                                                if (b72 instanceof td2) {
                                                    sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                                }
                                                if (!z72) {
                                                    ya7Var32.s.getSwipeBack().e(ya7Var32.J);
                                                }
                                                ya7Var32.g(true, true);
                                                break;
                                            } else {
                                                ga7Var5.e = sa7Var3.u;
                                                ga7Var5.f = sa7Var3.v;
                                                sub subVar2 = sa7Var3.W;
                                                ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var32.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                                eb7Var3.b();
                                                eb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ya7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ya7Var32.d0.c(false);
                                    break;
                                case 4:
                                    ya7Var32.d0.c(false);
                                    break;
                                case 5:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 6:
                                    eb7 eb7Var4 = ya7Var32.d0;
                                    if (!eb7Var4.b) {
                                        rt1 rt1Var = (rt1) eb7Var4;
                                        rt1Var.a(true);
                                        hw1 hw1Var = rt1Var.I;
                                        hw1Var.F5 = null;
                                        hw1Var.D5 = null;
                                        hw1Var.x5.f(null, null, hw1Var.l6, null);
                                        hw1Var.E6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) eb7Var4;
                                        rt1Var2.a(true);
                                        hw1 hw1Var2 = rt1Var2.I;
                                        hw1Var2.D5 = null;
                                        hw1Var2.fc(hw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ya7Var32.d0.c(true);
                                    break;
                                case 8:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) ya7Var32.d0;
                                    rt1Var3.a(true);
                                    hw1 hw1Var3 = rt1Var3.I;
                                    hw1Var3.x5.d(null, hw1Var3.l6);
                                    hw1Var3.E6();
                                    break;
                                case 10:
                                    ya7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) ya7Var32.d0;
                                    rt1Var4.a(true);
                                    hw1 hw1Var4 = rt1Var4.I;
                                    hw1Var4.Y5 = null;
                                    ws1 ws1Var = hw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    ga7 ga7Var6 = hw1Var4.x5;
                                    if (ga7Var6 != null) {
                                        i52 = ((e) hw1Var4).currentAccount;
                                        ca7 ca7Var = hw1Var4.F5;
                                        ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                                    }
                                    hw1Var4.E6();
                                    break;
                                case 12:
                                    ga7 ga7Var7 = ya7Var32.d0.d;
                                    if (ga7Var7.o) {
                                        boolean z8 = !ga7Var7.q;
                                        ga7Var7.q = z8;
                                        ya7Var32.H.a(z8, true);
                                        ya7Var32.I.a(ga7Var7.q, true);
                                        if (ya7Var32.r.e.size() > 0 && (message2 = ((ca7) ya7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ga7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ya7Var32.r.f.size() > 0 && (message = ((ca7) ya7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ga7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ya7Var32.i();
                                        ya7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ga7 ga7Var8 = ya7Var32.d0.d;
                                    boolean z11 = ga7Var8.r;
                                    ga7Var8.r = !z11;
                                    ya7Var32.F.a(z11, true);
                                    if (ya7Var32.r.e.size() > 0 && (message4 = ((ca7) ya7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ga7Var8.r;
                                    }
                                    if (ya7Var32.r.f.size() > 0 && (message3 = ((ca7) ya7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ga7Var8.r;
                                    }
                                    ya7Var32.i();
                                    ya7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    ya7Var2 = ya7Var3;
                    i2 = ya7Var2.a;
                    if (i2 == 1) {
                    }
                    m = ya7Var2.e.m(context2);
                    ya7Var2.d = m;
                    m.setElevation(am.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    ya7Var2.addView(m, b1f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / am.p, 0.0f, 0.0f));
                    ya7Var2.e.Q(ya7Var2.f);
                }
            }
        } else {
            if (!djc.h(eb7Var.x).p()) {
                for (int i12 = 0; i12 < ga7Var.b.e.size(); i12++) {
                    if (((ca7) ga7Var.b.e.get(i12)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            db7 db7Var6 = new db7(context, R.raw.name_hide, jh6.M0(ga7Var.j ? 2131744982 : 2131744981, null), R.raw.name_show, jh6.M0(ga7Var.j ? 2131749039 : 2131749038, null), eb7Var.G);
            this.s.a(db7Var6, b1f.o(-1, 48));
            if (ga7Var.g) {
                db7Var = db7Var6;
                db7 db7Var7 = new db7(context, R.raw.caption_hide, jh6.M0(2131744994, null), R.raw.caption_show, jh6.M0(2131749051, null), eb7Var.G);
                db7Var7.a(ga7Var.l, false);
                this.s.a(db7Var7, b1f.o(-1, 48));
                db7Var2 = db7Var7;
            } else {
                db7Var = db7Var6;
                db7Var2 = null;
            }
            c8 c8Var9 = new c8(0, eb7Var.G, context, true, false);
            final byte b15 = 7;
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: la7
                public final /* synthetic */ ya7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i52;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b62 = b15;
                    ya7 ya7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            ya7Var32.d0.d.d = null;
                            ya7Var32.e.e(false);
                            ya7Var32.g(false, false);
                            ya7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            sa7 sa7Var2 = ya7Var32.e;
                            eb7 eb7Var2 = ya7Var32.d0;
                            if (ya7Var32.a(null) != null) {
                                if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                    sub subVar = sa7Var2.W;
                                    ca7 a = ya7Var32.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                    ga7 ga7Var4 = eb7Var2.d;
                                    int i62 = sa7Var2.u;
                                    ga7Var4.e = i62;
                                    int i72 = sa7Var2.v;
                                    ga7Var4.f = i72;
                                    ga7Var4.d = wv1.b(i62, i72, a);
                                    eb7Var2.b();
                                    eb7Var2.a(true);
                                    break;
                                } else {
                                    ya7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            sa7 sa7Var3 = ya7Var32.e;
                            eb7 eb7Var3 = ya7Var32.d0;
                            ga7 ga7Var5 = eb7Var3.d;
                            int i82 = eb7Var3.x;
                            boolean z72 = eb7Var3.b;
                            if (ga7Var5.d != null && !z72) {
                                ga7Var5.d = null;
                                sa7Var3.e(false);
                                ya7Var32.g(false, true);
                                ya7Var32.l(true);
                                break;
                            } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i82).n4.X1.f()) {
                                ca7 a2 = ya7Var32.a(null);
                                if (a2 != null) {
                                    if (!sa7Var3.w()) {
                                        ga7Var5.e = 0;
                                        int min = Math.min(li7.s1(i82).n4.X1.f(), wv1.d(a2));
                                        ga7Var5.f = min;
                                        ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                        View b72 = ya7Var32.b();
                                        if (b72 instanceof td2) {
                                            sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                        }
                                        if (!z72) {
                                            ya7Var32.s.getSwipeBack().e(ya7Var32.J);
                                        }
                                        ya7Var32.g(true, true);
                                        break;
                                    } else {
                                        ga7Var5.e = sa7Var3.u;
                                        ga7Var5.f = sa7Var3.v;
                                        sub subVar2 = sa7Var3.W;
                                        ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var32.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                        eb7Var3.b();
                                        eb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ya7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ya7Var32.d0.c(false);
                            break;
                        case 4:
                            ya7Var32.d0.c(false);
                            break;
                        case 5:
                            ya7Var32.d0.a(true);
                            break;
                        case 6:
                            eb7 eb7Var4 = ya7Var32.d0;
                            if (!eb7Var4.b) {
                                rt1 rt1Var = (rt1) eb7Var4;
                                rt1Var.a(true);
                                hw1 hw1Var = rt1Var.I;
                                hw1Var.F5 = null;
                                hw1Var.D5 = null;
                                hw1Var.x5.f(null, null, hw1Var.l6, null);
                                hw1Var.E6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) eb7Var4;
                                rt1Var2.a(true);
                                hw1 hw1Var2 = rt1Var2.I;
                                hw1Var2.D5 = null;
                                hw1Var2.fc(hw1Var2.F5);
                                break;
                            }
                        case 7:
                            ya7Var32.d0.c(true);
                            break;
                        case 8:
                            ya7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) ya7Var32.d0;
                            rt1Var3.a(true);
                            hw1 hw1Var3 = rt1Var3.I;
                            hw1Var3.x5.d(null, hw1Var3.l6);
                            hw1Var3.E6();
                            break;
                        case 10:
                            ya7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) ya7Var32.d0;
                            rt1Var4.a(true);
                            hw1 hw1Var4 = rt1Var4.I;
                            hw1Var4.Y5 = null;
                            ws1 ws1Var = hw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            ga7 ga7Var6 = hw1Var4.x5;
                            if (ga7Var6 != null) {
                                i52 = ((e) hw1Var4).currentAccount;
                                ca7 ca7Var = hw1Var4.F5;
                                ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                            }
                            hw1Var4.E6();
                            break;
                        case 12:
                            ga7 ga7Var7 = ya7Var32.d0.d;
                            if (ga7Var7.o) {
                                boolean z8 = !ga7Var7.q;
                                ga7Var7.q = z8;
                                ya7Var32.H.a(z8, true);
                                ya7Var32.I.a(ga7Var7.q, true);
                                if (ya7Var32.r.e.size() > 0 && (message2 = ((ca7) ya7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = ga7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (ya7Var32.r.f.size() > 0 && (message = ((ca7) ya7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = ga7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                ya7Var32.i();
                                ya7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            ga7 ga7Var8 = ya7Var32.d0.d;
                            boolean z11 = ga7Var8.r;
                            ga7Var8.r = !z11;
                            ya7Var32.F.a(z11, true);
                            if (ya7Var32.r.e.size() > 0 && (message4 = ((ca7) ya7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = ga7Var8.r;
                            }
                            if (ya7Var32.r.f.size() > 0 && (message3 = ((ca7) ya7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = ga7Var8.r;
                            }
                            ya7Var32.i();
                            ya7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var9.k(jh6.M0(2131752507, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, b1f.o(-1, 48));
            l8 l8Var4 = new l8(context, ab7Var);
            hxb.i(l8Var4, hxb.K(0.06f, jwb.E8), ab7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b16 = 8;
            this.s.a(l8Var4, b1f.o(-1, 8));
            c8 c8Var10 = new c8(1, eb7Var.G, context, false, false);
            c8Var10.k(jh6.M0(2131754203, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: la7
                public final /* synthetic */ ya7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i52;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b62 = b16;
                    ya7 ya7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            ya7Var32.d0.d.d = null;
                            ya7Var32.e.e(false);
                            ya7Var32.g(false, false);
                            ya7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            sa7 sa7Var2 = ya7Var32.e;
                            eb7 eb7Var2 = ya7Var32.d0;
                            if (ya7Var32.a(null) != null) {
                                if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                    sub subVar = sa7Var2.W;
                                    ca7 a = ya7Var32.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                    ga7 ga7Var4 = eb7Var2.d;
                                    int i62 = sa7Var2.u;
                                    ga7Var4.e = i62;
                                    int i72 = sa7Var2.v;
                                    ga7Var4.f = i72;
                                    ga7Var4.d = wv1.b(i62, i72, a);
                                    eb7Var2.b();
                                    eb7Var2.a(true);
                                    break;
                                } else {
                                    ya7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            sa7 sa7Var3 = ya7Var32.e;
                            eb7 eb7Var3 = ya7Var32.d0;
                            ga7 ga7Var5 = eb7Var3.d;
                            int i82 = eb7Var3.x;
                            boolean z72 = eb7Var3.b;
                            if (ga7Var5.d != null && !z72) {
                                ga7Var5.d = null;
                                sa7Var3.e(false);
                                ya7Var32.g(false, true);
                                ya7Var32.l(true);
                                break;
                            } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i82).n4.X1.f()) {
                                ca7 a2 = ya7Var32.a(null);
                                if (a2 != null) {
                                    if (!sa7Var3.w()) {
                                        ga7Var5.e = 0;
                                        int min = Math.min(li7.s1(i82).n4.X1.f(), wv1.d(a2));
                                        ga7Var5.f = min;
                                        ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                        View b72 = ya7Var32.b();
                                        if (b72 instanceof td2) {
                                            sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                        }
                                        if (!z72) {
                                            ya7Var32.s.getSwipeBack().e(ya7Var32.J);
                                        }
                                        ya7Var32.g(true, true);
                                        break;
                                    } else {
                                        ga7Var5.e = sa7Var3.u;
                                        ga7Var5.f = sa7Var3.v;
                                        sub subVar2 = sa7Var3.W;
                                        ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var32.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                        eb7Var3.b();
                                        eb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ya7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ya7Var32.d0.c(false);
                            break;
                        case 4:
                            ya7Var32.d0.c(false);
                            break;
                        case 5:
                            ya7Var32.d0.a(true);
                            break;
                        case 6:
                            eb7 eb7Var4 = ya7Var32.d0;
                            if (!eb7Var4.b) {
                                rt1 rt1Var = (rt1) eb7Var4;
                                rt1Var.a(true);
                                hw1 hw1Var = rt1Var.I;
                                hw1Var.F5 = null;
                                hw1Var.D5 = null;
                                hw1Var.x5.f(null, null, hw1Var.l6, null);
                                hw1Var.E6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) eb7Var4;
                                rt1Var2.a(true);
                                hw1 hw1Var2 = rt1Var2.I;
                                hw1Var2.D5 = null;
                                hw1Var2.fc(hw1Var2.F5);
                                break;
                            }
                        case 7:
                            ya7Var32.d0.c(true);
                            break;
                        case 8:
                            ya7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) ya7Var32.d0;
                            rt1Var3.a(true);
                            hw1 hw1Var3 = rt1Var3.I;
                            hw1Var3.x5.d(null, hw1Var3.l6);
                            hw1Var3.E6();
                            break;
                        case 10:
                            ya7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) ya7Var32.d0;
                            rt1Var4.a(true);
                            hw1 hw1Var4 = rt1Var4.I;
                            hw1Var4.Y5 = null;
                            ws1 ws1Var = hw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            ga7 ga7Var6 = hw1Var4.x5;
                            if (ga7Var6 != null) {
                                i52 = ((e) hw1Var4).currentAccount;
                                ca7 ca7Var = hw1Var4.F5;
                                ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                            }
                            hw1Var4.E6();
                            break;
                        case 12:
                            ga7 ga7Var7 = ya7Var32.d0.d;
                            if (ga7Var7.o) {
                                boolean z8 = !ga7Var7.q;
                                ga7Var7.q = z8;
                                ya7Var32.H.a(z8, true);
                                ya7Var32.I.a(ga7Var7.q, true);
                                if (ya7Var32.r.e.size() > 0 && (message2 = ((ca7) ya7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = ga7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (ya7Var32.r.f.size() > 0 && (message = ((ca7) ya7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = ga7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                ya7Var32.i();
                                ya7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            ga7 ga7Var8 = ya7Var32.d0.d;
                            boolean z11 = ga7Var8.r;
                            ga7Var8.r = !z11;
                            ya7Var32.F.a(z11, true);
                            if (ya7Var32.r.e.size() > 0 && (message4 = ((ca7) ya7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = ga7Var8.r;
                            }
                            if (ya7Var32.r.f.size() > 0 && (message3 = ((ca7) ya7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = ga7Var8.r;
                            }
                            ya7Var32.i();
                            ya7Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, b1f.o(-1, 48));
            c8 c8Var11 = new c8(1, eb7Var.G, context, false, true);
            c8Var11.k(jh6.M0(2131751321, null), R.drawable.msg_delete, null);
            int i13 = jwb.q7;
            int i14 = jwb.p7;
            c8Var11.c(i13, i14);
            final byte b17 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: la7
                public final /* synthetic */ ya7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i52;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b62 = b17;
                    ya7 ya7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            ya7Var32.d0.d.d = null;
                            ya7Var32.e.e(false);
                            ya7Var32.g(false, false);
                            ya7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            sa7 sa7Var2 = ya7Var32.e;
                            eb7 eb7Var2 = ya7Var32.d0;
                            if (ya7Var32.a(null) != null) {
                                if (sa7Var2.v - sa7Var2.u <= li7.s1(eb7Var2.x).n4.X1.f()) {
                                    sub subVar = sa7Var2.W;
                                    ca7 a = ya7Var32.a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                                    ga7 ga7Var4 = eb7Var2.d;
                                    int i62 = sa7Var2.u;
                                    ga7Var4.e = i62;
                                    int i72 = sa7Var2.v;
                                    ga7Var4.f = i72;
                                    ga7Var4.d = wv1.b(i62, i72, a);
                                    eb7Var2.b();
                                    eb7Var2.a(true);
                                    break;
                                } else {
                                    ya7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            sa7 sa7Var3 = ya7Var32.e;
                            eb7 eb7Var3 = ya7Var32.d0;
                            ga7 ga7Var5 = eb7Var3.d;
                            int i82 = eb7Var3.x;
                            boolean z72 = eb7Var3.b;
                            if (ga7Var5.d != null && !z72) {
                                ga7Var5.d = null;
                                sa7Var3.e(false);
                                ya7Var32.g(false, true);
                                ya7Var32.l(true);
                                break;
                            } else if (sa7Var3.v - sa7Var3.u <= li7.s1(i82).n4.X1.f()) {
                                ca7 a2 = ya7Var32.a(null);
                                if (a2 != null) {
                                    if (!sa7Var3.w()) {
                                        ga7Var5.e = 0;
                                        int min = Math.min(li7.s1(i82).n4.X1.f(), wv1.d(a2));
                                        ga7Var5.f = min;
                                        ga7Var5.d = wv1.b(ga7Var5.e, min, a2);
                                        View b72 = ya7Var32.b();
                                        if (b72 instanceof td2) {
                                            sa7Var3.Z((td2) b72, ga7Var5.e, ga7Var5.f);
                                        }
                                        if (!z72) {
                                            ya7Var32.s.getSwipeBack().e(ya7Var32.J);
                                        }
                                        ya7Var32.g(true, true);
                                        break;
                                    } else {
                                        ga7Var5.e = sa7Var3.u;
                                        ga7Var5.f = sa7Var3.v;
                                        sub subVar2 = sa7Var3.W;
                                        ga7Var5.d = wv1.b(ga7Var5.e, ga7Var5.f, ya7Var32.a(subVar2 != null ? ((td2) subVar2).getMessageObject() : null));
                                        eb7Var3.b();
                                        eb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ya7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ya7Var32.d0.c(false);
                            break;
                        case 4:
                            ya7Var32.d0.c(false);
                            break;
                        case 5:
                            ya7Var32.d0.a(true);
                            break;
                        case 6:
                            eb7 eb7Var4 = ya7Var32.d0;
                            if (!eb7Var4.b) {
                                rt1 rt1Var = (rt1) eb7Var4;
                                rt1Var.a(true);
                                hw1 hw1Var = rt1Var.I;
                                hw1Var.F5 = null;
                                hw1Var.D5 = null;
                                hw1Var.x5.f(null, null, hw1Var.l6, null);
                                hw1Var.E6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) eb7Var4;
                                rt1Var2.a(true);
                                hw1 hw1Var2 = rt1Var2.I;
                                hw1Var2.D5 = null;
                                hw1Var2.fc(hw1Var2.F5);
                                break;
                            }
                        case 7:
                            ya7Var32.d0.c(true);
                            break;
                        case 8:
                            ya7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) ya7Var32.d0;
                            rt1Var3.a(true);
                            hw1 hw1Var3 = rt1Var3.I;
                            hw1Var3.x5.d(null, hw1Var3.l6);
                            hw1Var3.E6();
                            break;
                        case 10:
                            ya7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) ya7Var32.d0;
                            rt1Var4.a(true);
                            hw1 hw1Var4 = rt1Var4.I;
                            hw1Var4.Y5 = null;
                            ws1 ws1Var = hw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            ga7 ga7Var6 = hw1Var4.x5;
                            if (ga7Var6 != null) {
                                i52 = ((e) hw1Var4).currentAccount;
                                ca7 ca7Var = hw1Var4.F5;
                                ga7Var6.e(i52, null, null, ca7Var == hw1Var4.m4 ? null : ca7Var, hw1Var4.D5, hw1Var4.H5);
                            }
                            hw1Var4.E6();
                            break;
                        case 12:
                            ga7 ga7Var7 = ya7Var32.d0.d;
                            if (ga7Var7.o) {
                                boolean z8 = !ga7Var7.q;
                                ga7Var7.q = z8;
                                ya7Var32.H.a(z8, true);
                                ya7Var32.I.a(ga7Var7.q, true);
                                if (ya7Var32.r.e.size() > 0 && (message2 = ((ca7) ya7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = ga7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (ya7Var32.r.f.size() > 0 && (message = ((ca7) ya7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = ga7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                ya7Var32.i();
                                ya7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            ga7 ga7Var8 = ya7Var32.d0.d;
                            boolean z11 = ga7Var8.r;
                            ga7Var8.r = !z11;
                            ya7Var32.F.a(z11, true);
                            if (ya7Var32.r.e.size() > 0 && (message4 = ((ca7) ya7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = ga7Var8.r;
                            }
                            if (ya7Var32.r.f.size() > 0 && (message3 = ((ca7) ya7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = ga7Var8.r;
                            }
                            ya7Var32.i();
                            ya7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i14);
            this.s.a(c8Var11, b1f.o(-1, 48));
            db7 db7Var8 = db7Var;
            db7Var8.a(ga7Var.k, false);
            db7 db7Var9 = db7Var2;
            ya7 ya7Var4 = this;
            db7Var8.setOnClickListener(new pa7(this, z, context, db7Var9, db7Var8, (byte) 0));
            ya7Var = ya7Var4;
            if (db7Var9 != null) {
                db7Var9.setOnClickListener(new n15(ya7Var4, db7Var9, db7Var8, (byte) 8));
                ya7Var = ya7Var4;
            }
        }
        context2 = context;
        ya7Var2 = ya7Var;
        i2 = ya7Var2.a;
        if (i2 == 1) {
        }
        m = ya7Var2.e.m(context2);
        ya7Var2.d = m;
        m.setElevation(am.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        ya7Var2.addView(m, b1f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / am.p, 0.0f, 0.0f));
        ya7Var2.e.Q(ya7Var2.f);
    }

    public final ca7 a(ca7 ca7Var) {
        x97 x97Var;
        ga7 ga7Var = this.d0.d;
        ea7 ea7Var = ga7Var.a;
        if (ea7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = ea7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (x97Var = (x97) ga7Var.a.d.valueAt(0)) == null) {
            return (ca7) ga7Var.a.e.get(0);
        }
        if (x97Var.i) {
            if (ca7Var != null) {
                return ca7Var;
            }
            wv1 wv1Var = ga7Var.d;
            if (wv1Var != null) {
                return wv1Var.a;
            }
        }
        return x97Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        ca7 a = a(null);
        if (a != null) {
            while (true) {
                bv bvVar = this.f;
                if (i >= bvVar.getChildCount()) {
                    break;
                }
                childAt = bvVar.getChildAt(i);
                bq5 bq5Var = (bq5) childAt;
                i = (bq5Var.getMessageObject() == null || !(bq5Var.getMessageObject() == a || bq5Var.getMessageObject().f1() == a.f1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final x97 c(ca7 ca7Var) {
        if (ca7Var.d1() == 0) {
            return null;
        }
        x97 x97Var = (x97) this.r.d.get(ca7Var.d1());
        if (x97Var == null || (x97Var.d.size() > 1 && x97Var.d(ca7Var) != null)) {
            return x97Var;
        }
        return null;
    }

    public final boolean d(td2 td2Var) {
        ca7 a;
        if (td2Var == null || td2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return td2Var.getMessageObject() == a || td2Var.getMessageObject().f1() == a.f1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ha1 ha1Var = this.b;
        ka7 ka7Var = this.c;
        if (z) {
            ka7Var.setTranslationY(0.0f);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            ka7Var.setTranslationY(i);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ha1Var.getMeasuredHeight()) - am.M(2.0f));
        }
        float x = ha1Var.getX();
        wub wubVar = this.d;
        wubVar.setTranslationX(x);
        wubVar.setTranslationY(ha1Var.getY());
    }

    public final void f() {
        eb7 eb7Var = this.d0;
        new m41(eb7Var, eb7Var.G).I(R.raw.error, jh6.M0(2131746095, null), jh6.M0(2131746094, null)).j();
    }

    public final void g(boolean z, boolean z2) {
        if (this.d0.b) {
            z = false;
        }
        if (z2 && this.P == z) {
            return;
        }
        this.P = z;
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q = null;
        }
        c8 c8Var = this.E;
        c8 c8Var2 = this.y;
        ra7 ra7Var = this.x;
        ra7 ra7Var2 = this.w;
        if (!z2) {
            if (ra7Var2 != null) {
                ra7Var2.setAlpha(!z ? 1.0f : 0.0f);
                ra7Var2.setVisibility(!z ? 0 : 4);
            }
            if (ra7Var != null) {
                ra7Var.setAlpha(z ? 1.0f : 0.0f);
                ra7Var.setVisibility(z ? 0 : 4);
            }
            if (c8Var2 != null) {
                c8Var2.setAlpha(!z ? 1.0f : 0.0f);
                c8Var2.setVisibility(!z ? 0 : 4);
            }
            if (c8Var != null) {
                c8Var.setAlpha(z ? 1.0f : 0.0f);
                c8Var.setVisibility(z ? 0 : 4);
                return;
            }
            return;
        }
        this.Q = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        if (ra7Var2 != null) {
            ra7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(ra7Var2, (Property<ra7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (ra7Var != null) {
            ra7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(ra7Var, (Property<ra7, Float>) property, z ? 1.0f : 0.0f));
        }
        if (c8Var2 != null) {
            c8Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(c8Var2, (Property<c8, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (c8Var != null) {
            c8Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(c8Var, (Property<c8, Float>) property, z ? 1.0f : 0.0f));
        }
        this.Q.playTogether(arrayList);
        this.Q.setDuration(360L);
        this.Q.setInterpolator(r63.h);
        this.Q.addListener(new ri4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(td2 td2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            ga7 ga7Var = this.d0.d;
            if (!ga7Var.n && (uRLSpan = ga7Var.w) != null && (webPage = ga7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                td2Var.u3(uRLSpan);
                return;
            }
        }
        td2Var.u3(null);
    }

    public final void i() {
        int i;
        eb7 eb7Var = this.d0;
        ga7 ga7Var = eb7Var.d;
        ua7 ua7Var = this.h;
        if (ua7Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            ca7 ca7Var = (ca7) this.r.f.get(i2);
            ca7Var.M1 = true;
            ca7Var.h2 = eb7Var.a;
            boolean z = ga7Var.k;
            TLRPC.Message message = ca7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                ca7Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                ca7Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = ga7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = ca7Var.k.media;
                        messageMedia2.webpage = ga7Var.v;
                        boolean z2 = ga7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        ca7Var.y = null;
                        ca7Var.o0();
                        ca7Var.p0 = null;
                        ca7Var.q0 = null;
                        ca7Var.n0 = null;
                        ca7Var.o0 = null;
                        ca7Var.r0(true);
                        ca7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (ga7Var.l) {
                ca7Var.z = null;
            } else {
                ca7Var.k0();
            }
            if (ca7Var.T3()) {
                fa7 fa7Var = (fa7) ca7Var.k.media;
                fa7Var.results.total_voters = ga7Var.l ? 0 : fa7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !ga7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            ua7Var.U((x97) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        eb7 eb7Var = this.d0;
        boolean z = eb7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        bv bvVar = this.f;
        if (z) {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(am.M(8.0f) + bvVar.getMeasuredWidth());
        } else {
            int measuredHeight = bvVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < bvVar.getChildCount(); i3++) {
                View childAt = bvVar.getChildAt(i3);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            ea7 ea7Var = this.r;
            if (ea7Var == null || i2 == 0 || i2 > ea7Var.f.size()) {
                this.S = 0;
            } else {
                int d = j10.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((bvVar.getMeasuredHeight() - this.S) + d) - ((int) ((((am.q.y - (Build.VERSION.SDK_INT >= 35 ? am.n : 0)) * 0.8f) - this.a0) - am.M(8.0f))), this.S);
            }
            float y = kq1.y(getMeasuredHeight() - am.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - am.M(8.0f)), 2.0f, am.M(8.0f)) - this.S;
            this.T = y;
            if (y > am.M(8.0f)) {
                this.T = am.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        }
        if (this.L) {
            float f2 = this.T;
            int i4 = this.S;
            this.U = i4;
            e(f2, i4);
            return;
        }
        if (this.S == i && this.T == f) {
            return;
        }
        ValueAnimator valueAnimator = eb7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        eb7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ma7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                ya7 ya7Var = ya7.this;
                int i5 = (int) ((ya7Var.S * floatValue) + (i * f3));
                ya7Var.U = i5;
                ya7Var.e((ya7Var.T * floatValue) + (f * f3), i5);
            }
        });
        eb7Var.h.setDuration(250L);
        eb7Var.h.setInterpolator(xc2.V);
        eb7Var.h.addListener(new ax4((Object) this, (byte) 24));
        am.g3(eb7Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        ca7 ca7Var;
        eb7 eb7Var = this.d0;
        ga7 ga7Var = eb7Var.d;
        if (this.a == 0) {
            sa7 sa7Var = this.e;
            if (sa7Var.v - sa7Var.u <= li7.s1(eb7Var.x).n4.X1.f()) {
                sub subVar = sa7Var.W;
                ca7 a = a(subVar != null ? ((td2) subVar).getMessageObject() : null);
                if (ga7Var.d != null && sa7Var.w()) {
                    ga7Var.e = sa7Var.u;
                    ga7Var.f = sa7Var.v;
                    if (a != null) {
                        wv1 wv1Var = ga7Var.d;
                        if (wv1Var.m || (ca7Var = wv1Var.a) == null || ca7Var.f1() != a.f1()) {
                            ga7Var.d = wv1.b(ga7Var.e, ga7Var.f, a);
                            eb7Var.b();
                        }
                    }
                }
                sa7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        eb7 eb7Var = this.d0;
        TLRPC.User user = eb7Var.n;
        ga7 ga7Var = eb7Var.d;
        TLRPC.Chat chat = eb7Var.r;
        ka7 ka7Var = this.c;
        int i = this.a;
        if (i == 1) {
            ea7 ea7Var = ga7Var.b;
            ka7Var.b(jh6.G(ea7Var == null ? 0 : ea7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            ka7Var.a(!ga7Var.h ? ga7Var.m ? user != null ? jh6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, px2.m(0, user.first_name, user.last_name)) : (!ve2.T(chat) || chat.megagroup) ? jh6.M0(2131750531, null) : jh6.M0(2131750532, null) : user != null ? jh6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, px2.m(0, user.first_name, user.last_name)) : (!ve2.T(chat) || chat.megagroup) ? jh6.M0(2131750534, null) : jh6.M0(2131750535, null) : !ga7Var.k ? user != null ? jh6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, px2.m(0, user.first_name, user.last_name)) : (!ve2.T(chat) || chat.megagroup) ? jh6.M0(2131750531, null) : jh6.M0(2131750532, null) : user != null ? jh6.a0("ForwardPreviewSendersNameHidden", null, 2131750536, px2.m(0, user.first_name, user.last_name)) : (!ve2.T(chat) || chat.megagroup) ? jh6.M0(2131750534, null) : jh6.M0(2131750535, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    ka7Var.b(jh6.M0(2131748275, null), z);
                    ka7Var.a(jh6.M0(2131748276, null), z);
                    return;
                }
                return;
            }
            if (ga7Var.d == null || !ga7Var.a.j) {
                ka7Var.b(jh6.M0(2131748272, null), z);
                ka7Var.a(ga7Var.a.j ? jh6.M0(2131748273, null) : "", z);
            } else {
                ka7Var.b(jh6.M0(2131746540, null), z);
                ka7Var.a(jh6.M0(2131746539, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            am.e0(this.f, new fm3(this, (byte) 28));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.c0 = true;
        this.L = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.L = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        eb7 eb7Var = this.d0;
        eb7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = eb7Var.w;
        ha1 ha1Var = this.b;
        if (z2) {
            ha1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).topMargin = am.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).bottomMargin = am.M(8.0f);
            ha1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(am.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).bottomMargin = 0;
            ha1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - am.M(6.0f)) - this.a0;
            if (ha1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ha1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ha1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ha1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                ca7 ca7Var = (ca7) this.r.f.get(i4);
                ca7Var.d2 = eb7Var.w ? ha1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - am.M(16.0f);
                ca7Var.S1 = false;
                ca7Var.M1 = true;
                is isVar = this.n;
                if (isVar != null) {
                    isVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size;
        super.onMeasure(i, i2);
    }
}
