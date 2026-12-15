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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wb7 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final c8 E;
    public final bc7 F;
    public final FrameLayout G;
    public final bc7 H;
    public final bc7 I;
    public final int J;
    public final v37 K;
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
    public final ka1 b;
    public int b0;
    public final ib7 c;
    public boolean c0;
    public final qwb d;
    public final /* synthetic */ cc7 d0;
    public final qb7 e;
    public final cv f;
    public final sb7 h;
    public final js n;
    public cb7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final pb7 w;
    public final pb7 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06dd  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, azb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wb7(cc7 cc7Var, Context context, int i) {
        super(r5);
        eb7 eb7Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        wb7 wb7Var;
        boolean z;
        bc7 bc7Var;
        bc7 bc7Var2;
        wb7 wb7Var2;
        int i2;
        qwb m;
        boolean z2;
        ?? r11;
        int i3;
        eb7 eb7Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = cc7Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new v37((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new c7(this, (byte) 11));
        byte b3 = 6;
        ka1 ka1Var = new ka1(b3, context3, this);
        this.b = ka1Var;
        yb7 yb7Var = cc7Var.G;
        boolean z4 = cc7Var.b;
        eb7 eb7Var3 = cc7Var.d;
        Drawable m2 = ((ew1) yb7Var).m();
        if (((ew1) yb7Var).f == null) {
            int i4 = cyb.a;
        }
        ka1Var.P(m2);
        ka1Var.setOccupyStatusBar(false);
        ka1Var.setOutlineProvider(new lm0(this, b3));
        ka1Var.setClipToOutline(true);
        ka1Var.setElevation(bm.M(4.0f));
        ib7 ib7Var = new ib7(context3, yb7Var);
        this.c = ib7Var;
        ezb.h(cyb.m8, yb7Var, ib7Var);
        qb7 qb7Var = new qb7(this);
        this.e = qb7Var;
        qb7Var.D = new dt1(this, b);
        cv cvVar = new cv(this, context3, yb7Var, (byte) 28);
        this.f = cvVar;
        sb7 sb7Var = new sb7(this, cvVar, yb7Var);
        this.h = sb7Var;
        cvVar.setItemAnimator(sb7Var);
        cvVar.setOnScrollListener(new br2(this, (byte) 27));
        cvVar.setOnItemClickListener(new tb7(this));
        js jsVar = new js(this, (byte) 5);
        this.n = jsVar;
        cvVar.setAdapter(jsVar);
        cvVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        ha7 ha7Var = new ha7(this, b);
        byte b4 = 9;
        ha7Var.O = new is1(this, b4);
        cvVar.setClipToPadding(false);
        cvVar.setLayoutManager(ha7Var);
        cvVar.i(new js1(b4));
        ka1Var.addView(cvVar);
        addView(ka1Var, h3f.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        ka1Var.addView(ib7Var, h3f.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, yb7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new nb7(this, (byte) 1));
        rm0 c = cc7Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(q4e.k(yb7Var));
        c.r(bm.M(8.0f));
        c.T.e = true;
        c.s(bm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, h3f.c(-2.0f, -2));
        if (i == 0) {
            cb7 cb7Var = eb7Var3.a;
            boolean z5 = eb7Var3.s;
            if (cb7Var != null) {
                boolean z6 = cb7Var.j;
                float f = 48.0f;
                if (!z6 || eb7Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    eb7Var = eb7Var3;
                } else {
                    LinearLayout i5 = ps9.i(context3, 1);
                    if (z4) {
                        i3 = 2131746072;
                        eb7Var2 = eb7Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        eb7Var2 = eb7Var3;
                        obj = null;
                        c8 c8Var = new c8(0, cc7Var.G, context3, true, false);
                        c8Var.k(hi6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: jb7
                            public final /* synthetic */ wb7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b5 = b2;
                                wb7 wb7Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        wb7Var3.d0.d.d = null;
                                        wb7Var3.e.e(false);
                                        wb7Var3.g(false, false);
                                        wb7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        qb7 qb7Var2 = wb7Var3.e;
                                        cc7 cc7Var2 = wb7Var3.d0;
                                        if (wb7Var3.a(null) != null) {
                                            if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                                mwb mwbVar = qb7Var2.W;
                                                ab7 a = wb7Var3.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                                eb7 eb7Var4 = cc7Var2.d;
                                                int i7 = qb7Var2.u;
                                                eb7Var4.e = i7;
                                                int i8 = qb7Var2.v;
                                                eb7Var4.f = i8;
                                                eb7Var4.d = vv1.b(i7, i8, a);
                                                cc7Var2.b();
                                                cc7Var2.a(true);
                                                break;
                                            } else {
                                                wb7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        qb7 qb7Var3 = wb7Var3.e;
                                        cc7 cc7Var3 = wb7Var3.d0;
                                        eb7 eb7Var5 = cc7Var3.d;
                                        int i9 = cc7Var3.x;
                                        boolean z7 = cc7Var3.b;
                                        if (eb7Var5.d != null && !z7) {
                                            eb7Var5.d = null;
                                            qb7Var3.e(false);
                                            wb7Var3.g(false, true);
                                            wb7Var3.l(true);
                                            break;
                                        } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i9).n4.W1.f()) {
                                            ab7 a2 = wb7Var3.a(null);
                                            if (a2 != null) {
                                                if (!qb7Var3.w()) {
                                                    eb7Var5.e = 0;
                                                    int min = Math.min(lj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                    eb7Var5.f = min;
                                                    eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                                    View b6 = wb7Var3.b();
                                                    if (b6 instanceof yd2) {
                                                        qb7Var3.Z((yd2) b6, eb7Var5.e, eb7Var5.f);
                                                    }
                                                    if (!z7) {
                                                        wb7Var3.s.getSwipeBack().e(wb7Var3.J);
                                                    }
                                                    wb7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    eb7Var5.e = qb7Var3.u;
                                                    eb7Var5.f = qb7Var3.v;
                                                    mwb mwbVar2 = qb7Var3.W;
                                                    eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var3.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                                    cc7Var3.b();
                                                    cc7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            wb7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        wb7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        wb7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        wb7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        cc7 cc7Var4 = wb7Var3.d0;
                                        if (!cc7Var4.b) {
                                            rt1 rt1Var = (rt1) cc7Var4;
                                            rt1Var.a(true);
                                            gw1 gw1Var = rt1Var.I;
                                            gw1Var.F5 = null;
                                            gw1Var.D5 = null;
                                            gw1Var.x5.f(null, null, gw1Var.l6, null);
                                            gw1Var.C6();
                                            break;
                                        } else {
                                            rt1 rt1Var2 = (rt1) cc7Var4;
                                            rt1Var2.a(true);
                                            gw1 gw1Var2 = rt1Var2.I;
                                            gw1Var2.D5 = null;
                                            gw1Var2.cc(gw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        wb7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        wb7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        rt1 rt1Var3 = (rt1) wb7Var3.d0;
                                        rt1Var3.a(true);
                                        gw1 gw1Var3 = rt1Var3.I;
                                        gw1Var3.x5.d(null, gw1Var3.l6);
                                        gw1Var3.C6();
                                        break;
                                    case 10:
                                        wb7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        rt1 rt1Var4 = (rt1) wb7Var3.d0;
                                        rt1Var4.a(true);
                                        gw1 gw1Var4 = rt1Var4.I;
                                        gw1Var4.Y5 = null;
                                        ws1 ws1Var = gw1Var4.a0;
                                        if (ws1Var != null) {
                                            ws1Var.M3 = null;
                                            ws1Var.N3 = false;
                                        }
                                        eb7 eb7Var6 = gw1Var4.x5;
                                        if (eb7Var6 != null) {
                                            i6 = ((e) gw1Var4).currentAccount;
                                            ab7 ab7Var = gw1Var4.F5;
                                            eb7Var6.e(i6, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                        }
                                        gw1Var4.C6();
                                        break;
                                    case 12:
                                        eb7 eb7Var7 = wb7Var3.d0.d;
                                        if (eb7Var7.o) {
                                            boolean z8 = !eb7Var7.q;
                                            eb7Var7.q = z8;
                                            wb7Var3.H.a(z8, true);
                                            wb7Var3.I.a(eb7Var7.q, true);
                                            if (wb7Var3.r.e.size() > 0 && (message2 = ((ab7) wb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = eb7Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (wb7Var3.r.f.size() > 0 && (message = ((ab7) wb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = eb7Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            wb7Var3.i();
                                            wb7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        eb7 eb7Var8 = wb7Var3.d0.d;
                                        boolean z11 = eb7Var8.r;
                                        eb7Var8.r = !z11;
                                        wb7Var3.F.a(z11, true);
                                        if (wb7Var3.r.e.size() > 0 && (message4 = ((ab7) wb7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = eb7Var8.r;
                                        }
                                        if (wb7Var3.r.f.size() > 0 && (message3 = ((ab7) wb7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = eb7Var8.r;
                                        }
                                        wb7Var3.i();
                                        wb7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(c8Var, h3f.o(-1, 48));
                        l8 l8Var = new l8(context3, yb7Var);
                        ezb.i(l8Var, ezb.K(0.06f, cyb.y8), yb7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        i5.addView(l8Var, h3f.o(-1, 8));
                        c8 c8Var2 = new c8(0, cc7Var.G, context3, false, true);
                        i3 = 2131746072;
                        c8Var2.k(hi6.M0(2131746072, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: jb7
                            public final /* synthetic */ wb7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b5 = z7;
                                wb7 wb7Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        wb7Var3.d0.d.d = null;
                                        wb7Var3.e.e(false);
                                        wb7Var3.g(false, false);
                                        wb7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        qb7 qb7Var2 = wb7Var3.e;
                                        cc7 cc7Var2 = wb7Var3.d0;
                                        if (wb7Var3.a(null) != null) {
                                            if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                                mwb mwbVar = qb7Var2.W;
                                                ab7 a = wb7Var3.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                                eb7 eb7Var4 = cc7Var2.d;
                                                int i7 = qb7Var2.u;
                                                eb7Var4.e = i7;
                                                int i8 = qb7Var2.v;
                                                eb7Var4.f = i8;
                                                eb7Var4.d = vv1.b(i7, i8, a);
                                                cc7Var2.b();
                                                cc7Var2.a(true);
                                                break;
                                            } else {
                                                wb7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        qb7 qb7Var3 = wb7Var3.e;
                                        cc7 cc7Var3 = wb7Var3.d0;
                                        eb7 eb7Var5 = cc7Var3.d;
                                        int i9 = cc7Var3.x;
                                        boolean z72 = cc7Var3.b;
                                        if (eb7Var5.d != null && !z72) {
                                            eb7Var5.d = null;
                                            qb7Var3.e(false);
                                            wb7Var3.g(false, true);
                                            wb7Var3.l(true);
                                            break;
                                        } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i9).n4.W1.f()) {
                                            ab7 a2 = wb7Var3.a(null);
                                            if (a2 != null) {
                                                if (!qb7Var3.w()) {
                                                    eb7Var5.e = 0;
                                                    int min = Math.min(lj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                    eb7Var5.f = min;
                                                    eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                                    View b6 = wb7Var3.b();
                                                    if (b6 instanceof yd2) {
                                                        qb7Var3.Z((yd2) b6, eb7Var5.e, eb7Var5.f);
                                                    }
                                                    if (!z72) {
                                                        wb7Var3.s.getSwipeBack().e(wb7Var3.J);
                                                    }
                                                    wb7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    eb7Var5.e = qb7Var3.u;
                                                    eb7Var5.f = qb7Var3.v;
                                                    mwb mwbVar2 = qb7Var3.W;
                                                    eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var3.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                                    cc7Var3.b();
                                                    cc7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            wb7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        wb7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        wb7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        wb7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        cc7 cc7Var4 = wb7Var3.d0;
                                        if (!cc7Var4.b) {
                                            rt1 rt1Var = (rt1) cc7Var4;
                                            rt1Var.a(true);
                                            gw1 gw1Var = rt1Var.I;
                                            gw1Var.F5 = null;
                                            gw1Var.D5 = null;
                                            gw1Var.x5.f(null, null, gw1Var.l6, null);
                                            gw1Var.C6();
                                            break;
                                        } else {
                                            rt1 rt1Var2 = (rt1) cc7Var4;
                                            rt1Var2.a(true);
                                            gw1 gw1Var2 = rt1Var2.I;
                                            gw1Var2.D5 = null;
                                            gw1Var2.cc(gw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        wb7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        wb7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        rt1 rt1Var3 = (rt1) wb7Var3.d0;
                                        rt1Var3.a(true);
                                        gw1 gw1Var3 = rt1Var3.I;
                                        gw1Var3.x5.d(null, gw1Var3.l6);
                                        gw1Var3.C6();
                                        break;
                                    case 10:
                                        wb7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        rt1 rt1Var4 = (rt1) wb7Var3.d0;
                                        rt1Var4.a(true);
                                        gw1 gw1Var4 = rt1Var4.I;
                                        gw1Var4.Y5 = null;
                                        ws1 ws1Var = gw1Var4.a0;
                                        if (ws1Var != null) {
                                            ws1Var.M3 = null;
                                            ws1Var.N3 = false;
                                        }
                                        eb7 eb7Var6 = gw1Var4.x5;
                                        if (eb7Var6 != null) {
                                            i6 = ((e) gw1Var4).currentAccount;
                                            ab7 ab7Var = gw1Var4.F5;
                                            eb7Var6.e(i6, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                        }
                                        gw1Var4.C6();
                                        break;
                                    case 12:
                                        eb7 eb7Var7 = wb7Var3.d0.d;
                                        if (eb7Var7.o) {
                                            boolean z8 = !eb7Var7.q;
                                            eb7Var7.q = z8;
                                            wb7Var3.H.a(z8, true);
                                            wb7Var3.I.a(eb7Var7.q, true);
                                            if (wb7Var3.r.e.size() > 0 && (message2 = ((ab7) wb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = eb7Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (wb7Var3.r.f.size() > 0 && (message = ((ab7) wb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = eb7Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            wb7Var3.i();
                                            wb7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        eb7 eb7Var8 = wb7Var3.d0.d;
                                        boolean z11 = eb7Var8.r;
                                        eb7Var8.r = !z11;
                                        wb7Var3.F.a(z11, true);
                                        if (wb7Var3.r.e.size() > 0 && (message4 = ((ab7) wb7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = eb7Var8.r;
                                        }
                                        if (wb7Var3.r.f.size() > 0 && (message3 = ((ab7) wb7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = eb7Var8.r;
                                        }
                                        wb7Var3.i();
                                        wb7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(c8Var2, h3f.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(i5);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i6 = i3;
                    ?? r112 = obj;
                    pb7 pb7Var = new pb7(context, 1, true, false, cc7Var.G, (byte) 0);
                    this.w = pb7Var;
                    pb7Var.k(hi6.M0(z4 ? i6 : 2131745287, r112), R.drawable.menu_select_quote, r112);
                    pb7 pb7Var2 = new pb7(context, 1, true, false, cc7Var.G, (byte) 1);
                    context3 = context;
                    this.x = pb7Var2;
                    pb7Var2.k(hi6.M0(2131752031, r112), R.drawable.menu_quote_delete, r112);
                    int i7 = cyb.C5;
                    Drawable V = cyb.V(cyb.u0(i7, yb7Var), 6, 0);
                    azb M = ezb.M(i7);
                    frameLayout.setBackground(V);
                    ezb.j(frameLayout, V, r112, M, yb7Var);
                    final byte b5 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: jb7
                        public final /* synthetic */ wb7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b5;
                            wb7 wb7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    wb7Var3.d0.d.d = null;
                                    wb7Var3.e.e(false);
                                    wb7Var3.g(false, false);
                                    wb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    qb7 qb7Var2 = wb7Var3.e;
                                    cc7 cc7Var2 = wb7Var3.d0;
                                    if (wb7Var3.a(null) != null) {
                                        if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                            mwb mwbVar = qb7Var2.W;
                                            ab7 a = wb7Var3.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                            eb7 eb7Var4 = cc7Var2.d;
                                            int i72 = qb7Var2.u;
                                            eb7Var4.e = i72;
                                            int i8 = qb7Var2.v;
                                            eb7Var4.f = i8;
                                            eb7Var4.d = vv1.b(i72, i8, a);
                                            cc7Var2.b();
                                            cc7Var2.a(true);
                                            break;
                                        } else {
                                            wb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    qb7 qb7Var3 = wb7Var3.e;
                                    cc7 cc7Var3 = wb7Var3.d0;
                                    eb7 eb7Var5 = cc7Var3.d;
                                    int i9 = cc7Var3.x;
                                    boolean z72 = cc7Var3.b;
                                    if (eb7Var5.d != null && !z72) {
                                        eb7Var5.d = null;
                                        qb7Var3.e(false);
                                        wb7Var3.g(false, true);
                                        wb7Var3.l(true);
                                        break;
                                    } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i9).n4.W1.f()) {
                                        ab7 a2 = wb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!qb7Var3.w()) {
                                                eb7Var5.e = 0;
                                                int min = Math.min(lj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                eb7Var5.f = min;
                                                eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                                View b6 = wb7Var3.b();
                                                if (b6 instanceof yd2) {
                                                    qb7Var3.Z((yd2) b6, eb7Var5.e, eb7Var5.f);
                                                }
                                                if (!z72) {
                                                    wb7Var3.s.getSwipeBack().e(wb7Var3.J);
                                                }
                                                wb7Var3.g(true, true);
                                                break;
                                            } else {
                                                eb7Var5.e = qb7Var3.u;
                                                eb7Var5.f = qb7Var3.v;
                                                mwb mwbVar2 = qb7Var3.W;
                                                eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var3.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                                cc7Var3.b();
                                                cc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    wb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    wb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    cc7 cc7Var4 = wb7Var3.d0;
                                    if (!cc7Var4.b) {
                                        rt1 rt1Var = (rt1) cc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) cc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    wb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    wb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) wb7Var3.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    wb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) wb7Var3.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    eb7 eb7Var6 = gw1Var4.x5;
                                    if (eb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        ab7 ab7Var = gw1Var4.F5;
                                        eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    eb7 eb7Var7 = wb7Var3.d0.d;
                                    if (eb7Var7.o) {
                                        boolean z8 = !eb7Var7.q;
                                        eb7Var7.q = z8;
                                        wb7Var3.H.a(z8, true);
                                        wb7Var3.I.a(eb7Var7.q, true);
                                        if (wb7Var3.r.e.size() > 0 && (message2 = ((ab7) wb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = eb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (wb7Var3.r.f.size() > 0 && (message = ((ab7) wb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = eb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        wb7Var3.i();
                                        wb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    eb7 eb7Var8 = wb7Var3.d0.d;
                                    boolean z11 = eb7Var8.r;
                                    eb7Var8.r = !z11;
                                    wb7Var3.F.a(z11, true);
                                    if (wb7Var3.r.e.size() > 0 && (message4 = ((ab7) wb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = eb7Var8.r;
                                    }
                                    if (wb7Var3.r.f.size() > 0 && (message3 = ((ab7) wb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = eb7Var8.r;
                                    }
                                    wb7Var3.i();
                                    wb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(pb7Var, h3f.c(48.0f, -1));
                    frameLayout.addView(pb7Var2, h3f.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, h3f.o(-1, 48));
                    eb7Var = eb7Var2;
                    r11 = r112;
                }
                if (!eb7Var.t && !z2 && !eb7Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    c8 c8Var3 = new c8(1, cc7Var.G, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(hi6.M0(2131745893, r11), R.drawable.msg_forward_replace, r11);
                    final byte b6 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: jb7
                        public final /* synthetic */ wb7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b6;
                            wb7 wb7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    wb7Var3.d0.d.d = null;
                                    wb7Var3.e.e(false);
                                    wb7Var3.g(false, false);
                                    wb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    qb7 qb7Var2 = wb7Var3.e;
                                    cc7 cc7Var2 = wb7Var3.d0;
                                    if (wb7Var3.a(null) != null) {
                                        if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                            mwb mwbVar = qb7Var2.W;
                                            ab7 a = wb7Var3.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                            eb7 eb7Var4 = cc7Var2.d;
                                            int i72 = qb7Var2.u;
                                            eb7Var4.e = i72;
                                            int i8 = qb7Var2.v;
                                            eb7Var4.f = i8;
                                            eb7Var4.d = vv1.b(i72, i8, a);
                                            cc7Var2.b();
                                            cc7Var2.a(true);
                                            break;
                                        } else {
                                            wb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    qb7 qb7Var3 = wb7Var3.e;
                                    cc7 cc7Var3 = wb7Var3.d0;
                                    eb7 eb7Var5 = cc7Var3.d;
                                    int i9 = cc7Var3.x;
                                    boolean z72 = cc7Var3.b;
                                    if (eb7Var5.d != null && !z72) {
                                        eb7Var5.d = null;
                                        qb7Var3.e(false);
                                        wb7Var3.g(false, true);
                                        wb7Var3.l(true);
                                        break;
                                    } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i9).n4.W1.f()) {
                                        ab7 a2 = wb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!qb7Var3.w()) {
                                                eb7Var5.e = 0;
                                                int min = Math.min(lj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                eb7Var5.f = min;
                                                eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                                View b62 = wb7Var3.b();
                                                if (b62 instanceof yd2) {
                                                    qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                                }
                                                if (!z72) {
                                                    wb7Var3.s.getSwipeBack().e(wb7Var3.J);
                                                }
                                                wb7Var3.g(true, true);
                                                break;
                                            } else {
                                                eb7Var5.e = qb7Var3.u;
                                                eb7Var5.f = qb7Var3.v;
                                                mwb mwbVar2 = qb7Var3.W;
                                                eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var3.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                                cc7Var3.b();
                                                cc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    wb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    wb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    cc7 cc7Var4 = wb7Var3.d0;
                                    if (!cc7Var4.b) {
                                        rt1 rt1Var = (rt1) cc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) cc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    wb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    wb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) wb7Var3.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    wb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) wb7Var3.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    eb7 eb7Var6 = gw1Var4.x5;
                                    if (eb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        ab7 ab7Var = gw1Var4.F5;
                                        eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    eb7 eb7Var7 = wb7Var3.d0.d;
                                    if (eb7Var7.o) {
                                        boolean z8 = !eb7Var7.q;
                                        eb7Var7.q = z8;
                                        wb7Var3.H.a(z8, true);
                                        wb7Var3.I.a(eb7Var7.q, true);
                                        if (wb7Var3.r.e.size() > 0 && (message2 = ((ab7) wb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = eb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (wb7Var3.r.f.size() > 0 && (message = ((ab7) wb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = eb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        wb7Var3.i();
                                        wb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    eb7 eb7Var8 = wb7Var3.d0.d;
                                    boolean z11 = eb7Var8.r;
                                    eb7Var8.r = !z11;
                                    wb7Var3.F.a(z11, true);
                                    if (wb7Var3.r.e.size() > 0 && (message4 = ((ab7) wb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = eb7Var8.r;
                                    }
                                    if (wb7Var3.r.f.size() > 0 && (message3 = ((ab7) wb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = eb7Var8.r;
                                    }
                                    wb7Var3.i();
                                    wb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    c8 c8Var4 = new c8(1, cc7Var.G, context3, false, false);
                    this.E = c8Var4;
                    c8Var4.k(hi6.M0(2131746070, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: jb7
                        public final /* synthetic */ wb7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b7;
                            wb7 wb7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    wb7Var3.d0.d.d = null;
                                    wb7Var3.e.e(false);
                                    wb7Var3.g(false, false);
                                    wb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    qb7 qb7Var2 = wb7Var3.e;
                                    cc7 cc7Var2 = wb7Var3.d0;
                                    if (wb7Var3.a(null) != null) {
                                        if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                            mwb mwbVar = qb7Var2.W;
                                            ab7 a = wb7Var3.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                            eb7 eb7Var4 = cc7Var2.d;
                                            int i72 = qb7Var2.u;
                                            eb7Var4.e = i72;
                                            int i8 = qb7Var2.v;
                                            eb7Var4.f = i8;
                                            eb7Var4.d = vv1.b(i72, i8, a);
                                            cc7Var2.b();
                                            cc7Var2.a(true);
                                            break;
                                        } else {
                                            wb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    qb7 qb7Var3 = wb7Var3.e;
                                    cc7 cc7Var3 = wb7Var3.d0;
                                    eb7 eb7Var5 = cc7Var3.d;
                                    int i9 = cc7Var3.x;
                                    boolean z72 = cc7Var3.b;
                                    if (eb7Var5.d != null && !z72) {
                                        eb7Var5.d = null;
                                        qb7Var3.e(false);
                                        wb7Var3.g(false, true);
                                        wb7Var3.l(true);
                                        break;
                                    } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i9).n4.W1.f()) {
                                        ab7 a2 = wb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!qb7Var3.w()) {
                                                eb7Var5.e = 0;
                                                int min = Math.min(lj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                eb7Var5.f = min;
                                                eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                                View b62 = wb7Var3.b();
                                                if (b62 instanceof yd2) {
                                                    qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                                }
                                                if (!z72) {
                                                    wb7Var3.s.getSwipeBack().e(wb7Var3.J);
                                                }
                                                wb7Var3.g(true, true);
                                                break;
                                            } else {
                                                eb7Var5.e = qb7Var3.u;
                                                eb7Var5.f = qb7Var3.v;
                                                mwb mwbVar2 = qb7Var3.W;
                                                eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var3.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                                cc7Var3.b();
                                                cc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    wb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    wb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    cc7 cc7Var4 = wb7Var3.d0;
                                    if (!cc7Var4.b) {
                                        rt1 rt1Var = (rt1) cc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) cc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    wb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    wb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) wb7Var3.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    wb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) wb7Var3.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    eb7 eb7Var6 = gw1Var4.x5;
                                    if (eb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        ab7 ab7Var = gw1Var4.F5;
                                        eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    eb7 eb7Var7 = wb7Var3.d0.d;
                                    if (eb7Var7.o) {
                                        boolean z8 = !eb7Var7.q;
                                        eb7Var7.q = z8;
                                        wb7Var3.H.a(z8, true);
                                        wb7Var3.I.a(eb7Var7.q, true);
                                        if (wb7Var3.r.e.size() > 0 && (message2 = ((ab7) wb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = eb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (wb7Var3.r.f.size() > 0 && (message = ((ab7) wb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = eb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        wb7Var3.i();
                                        wb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    eb7 eb7Var8 = wb7Var3.d0.d;
                                    boolean z11 = eb7Var8.r;
                                    eb7Var8.r = !z11;
                                    wb7Var3.F.a(z11, true);
                                    if (wb7Var3.r.e.size() > 0 && (message4 = ((ab7) wb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = eb7Var8.r;
                                    }
                                    if (wb7Var3.r.f.size() > 0 && (message3 = ((ab7) wb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = eb7Var8.r;
                                    }
                                    wb7Var3.i();
                                    wb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, h3f.c(f2, -1));
                    frameLayout2.addView(c8Var3, h3f.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, h3f.o(-1, 48));
                }
                if (!z2 && !eb7Var.u) {
                    View l8Var2 = new l8(context3, yb7Var);
                    ezb.i(l8Var2, ezb.K(0.06f, cyb.y8), yb7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, h3f.o(-1, 8));
                }
                g(eb7Var.d != null, false);
                c8 c8Var5 = new c8(1, cc7Var.G, context3, false, false);
                c8Var5.k(hi6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b8 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: jb7
                    public final /* synthetic */ wb7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i62;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b52 = b8;
                        wb7 wb7Var3 = this.b;
                        switch (b52) {
                            case 0:
                                wb7Var3.d0.d.d = null;
                                wb7Var3.e.e(false);
                                wb7Var3.g(false, false);
                                wb7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                qb7 qb7Var2 = wb7Var3.e;
                                cc7 cc7Var2 = wb7Var3.d0;
                                if (wb7Var3.a(null) != null) {
                                    if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                        mwb mwbVar = qb7Var2.W;
                                        ab7 a = wb7Var3.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                        eb7 eb7Var4 = cc7Var2.d;
                                        int i72 = qb7Var2.u;
                                        eb7Var4.e = i72;
                                        int i8 = qb7Var2.v;
                                        eb7Var4.f = i8;
                                        eb7Var4.d = vv1.b(i72, i8, a);
                                        cc7Var2.b();
                                        cc7Var2.a(true);
                                        break;
                                    } else {
                                        wb7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                qb7 qb7Var3 = wb7Var3.e;
                                cc7 cc7Var3 = wb7Var3.d0;
                                eb7 eb7Var5 = cc7Var3.d;
                                int i9 = cc7Var3.x;
                                boolean z72 = cc7Var3.b;
                                if (eb7Var5.d != null && !z72) {
                                    eb7Var5.d = null;
                                    qb7Var3.e(false);
                                    wb7Var3.g(false, true);
                                    wb7Var3.l(true);
                                    break;
                                } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i9).n4.W1.f()) {
                                    ab7 a2 = wb7Var3.a(null);
                                    if (a2 != null) {
                                        if (!qb7Var3.w()) {
                                            eb7Var5.e = 0;
                                            int min = Math.min(lj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                            eb7Var5.f = min;
                                            eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                            View b62 = wb7Var3.b();
                                            if (b62 instanceof yd2) {
                                                qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                            }
                                            if (!z72) {
                                                wb7Var3.s.getSwipeBack().e(wb7Var3.J);
                                            }
                                            wb7Var3.g(true, true);
                                            break;
                                        } else {
                                            eb7Var5.e = qb7Var3.u;
                                            eb7Var5.f = qb7Var3.v;
                                            mwb mwbVar2 = qb7Var3.W;
                                            eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var3.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                            cc7Var3.b();
                                            cc7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    wb7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                wb7Var3.d0.c(false);
                                break;
                            case 4:
                                wb7Var3.d0.c(false);
                                break;
                            case 5:
                                wb7Var3.d0.a(true);
                                break;
                            case 6:
                                cc7 cc7Var4 = wb7Var3.d0;
                                if (!cc7Var4.b) {
                                    rt1 rt1Var = (rt1) cc7Var4;
                                    rt1Var.a(true);
                                    gw1 gw1Var = rt1Var.I;
                                    gw1Var.F5 = null;
                                    gw1Var.D5 = null;
                                    gw1Var.x5.f(null, null, gw1Var.l6, null);
                                    gw1Var.C6();
                                    break;
                                } else {
                                    rt1 rt1Var2 = (rt1) cc7Var4;
                                    rt1Var2.a(true);
                                    gw1 gw1Var2 = rt1Var2.I;
                                    gw1Var2.D5 = null;
                                    gw1Var2.cc(gw1Var2.F5);
                                    break;
                                }
                            case 7:
                                wb7Var3.d0.c(true);
                                break;
                            case 8:
                                wb7Var3.d0.a(true);
                                break;
                            case 9:
                                rt1 rt1Var3 = (rt1) wb7Var3.d0;
                                rt1Var3.a(true);
                                gw1 gw1Var3 = rt1Var3.I;
                                gw1Var3.x5.d(null, gw1Var3.l6);
                                gw1Var3.C6();
                                break;
                            case 10:
                                wb7Var3.d0.a(true);
                                break;
                            case 11:
                                rt1 rt1Var4 = (rt1) wb7Var3.d0;
                                rt1Var4.a(true);
                                gw1 gw1Var4 = rt1Var4.I;
                                gw1Var4.Y5 = null;
                                ws1 ws1Var = gw1Var4.a0;
                                if (ws1Var != null) {
                                    ws1Var.M3 = null;
                                    ws1Var.N3 = false;
                                }
                                eb7 eb7Var6 = gw1Var4.x5;
                                if (eb7Var6 != null) {
                                    i62 = ((e) gw1Var4).currentAccount;
                                    ab7 ab7Var = gw1Var4.F5;
                                    eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                }
                                gw1Var4.C6();
                                break;
                            case 12:
                                eb7 eb7Var7 = wb7Var3.d0.d;
                                if (eb7Var7.o) {
                                    boolean z8 = !eb7Var7.q;
                                    eb7Var7.q = z8;
                                    wb7Var3.H.a(z8, true);
                                    wb7Var3.I.a(eb7Var7.q, true);
                                    if (wb7Var3.r.e.size() > 0 && (message2 = ((ab7) wb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = eb7Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (wb7Var3.r.f.size() > 0 && (message = ((ab7) wb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = eb7Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    wb7Var3.i();
                                    wb7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                eb7 eb7Var8 = wb7Var3.d0.d;
                                boolean z11 = eb7Var8.r;
                                eb7Var8.r = !z11;
                                wb7Var3.F.a(z11, true);
                                if (wb7Var3.r.e.size() > 0 && (message4 = ((ab7) wb7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = eb7Var8.r;
                                }
                                if (wb7Var3.r.f.size() > 0 && (message3 = ((ab7) wb7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = eb7Var8.r;
                                }
                                wb7Var3.i();
                                wb7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, h3f.o(-1, 48));
                c8 c8Var6 = new c8(1, cc7Var.G, context, false, true);
                c8Var6.k(hi6.M0(z4 ? 2131751319 : 2131751318, r11), R.drawable.msg_delete, r11);
                int i8 = cyb.k7;
                int i9 = cyb.j7;
                c8Var6.c(i8, i9);
                c8Var6.i(0.12f, i9);
                final byte b9 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: jb7
                    public final /* synthetic */ wb7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i62;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b52 = b9;
                        wb7 wb7Var3 = this.b;
                        switch (b52) {
                            case 0:
                                wb7Var3.d0.d.d = null;
                                wb7Var3.e.e(false);
                                wb7Var3.g(false, false);
                                wb7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                qb7 qb7Var2 = wb7Var3.e;
                                cc7 cc7Var2 = wb7Var3.d0;
                                if (wb7Var3.a(null) != null) {
                                    if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                        mwb mwbVar = qb7Var2.W;
                                        ab7 a = wb7Var3.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                        eb7 eb7Var4 = cc7Var2.d;
                                        int i72 = qb7Var2.u;
                                        eb7Var4.e = i72;
                                        int i82 = qb7Var2.v;
                                        eb7Var4.f = i82;
                                        eb7Var4.d = vv1.b(i72, i82, a);
                                        cc7Var2.b();
                                        cc7Var2.a(true);
                                        break;
                                    } else {
                                        wb7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                qb7 qb7Var3 = wb7Var3.e;
                                cc7 cc7Var3 = wb7Var3.d0;
                                eb7 eb7Var5 = cc7Var3.d;
                                int i92 = cc7Var3.x;
                                boolean z72 = cc7Var3.b;
                                if (eb7Var5.d != null && !z72) {
                                    eb7Var5.d = null;
                                    qb7Var3.e(false);
                                    wb7Var3.g(false, true);
                                    wb7Var3.l(true);
                                    break;
                                } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i92).n4.W1.f()) {
                                    ab7 a2 = wb7Var3.a(null);
                                    if (a2 != null) {
                                        if (!qb7Var3.w()) {
                                            eb7Var5.e = 0;
                                            int min = Math.min(lj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                            eb7Var5.f = min;
                                            eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                            View b62 = wb7Var3.b();
                                            if (b62 instanceof yd2) {
                                                qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                            }
                                            if (!z72) {
                                                wb7Var3.s.getSwipeBack().e(wb7Var3.J);
                                            }
                                            wb7Var3.g(true, true);
                                            break;
                                        } else {
                                            eb7Var5.e = qb7Var3.u;
                                            eb7Var5.f = qb7Var3.v;
                                            mwb mwbVar2 = qb7Var3.W;
                                            eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var3.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                            cc7Var3.b();
                                            cc7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    wb7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                wb7Var3.d0.c(false);
                                break;
                            case 4:
                                wb7Var3.d0.c(false);
                                break;
                            case 5:
                                wb7Var3.d0.a(true);
                                break;
                            case 6:
                                cc7 cc7Var4 = wb7Var3.d0;
                                if (!cc7Var4.b) {
                                    rt1 rt1Var = (rt1) cc7Var4;
                                    rt1Var.a(true);
                                    gw1 gw1Var = rt1Var.I;
                                    gw1Var.F5 = null;
                                    gw1Var.D5 = null;
                                    gw1Var.x5.f(null, null, gw1Var.l6, null);
                                    gw1Var.C6();
                                    break;
                                } else {
                                    rt1 rt1Var2 = (rt1) cc7Var4;
                                    rt1Var2.a(true);
                                    gw1 gw1Var2 = rt1Var2.I;
                                    gw1Var2.D5 = null;
                                    gw1Var2.cc(gw1Var2.F5);
                                    break;
                                }
                            case 7:
                                wb7Var3.d0.c(true);
                                break;
                            case 8:
                                wb7Var3.d0.a(true);
                                break;
                            case 9:
                                rt1 rt1Var3 = (rt1) wb7Var3.d0;
                                rt1Var3.a(true);
                                gw1 gw1Var3 = rt1Var3.I;
                                gw1Var3.x5.d(null, gw1Var3.l6);
                                gw1Var3.C6();
                                break;
                            case 10:
                                wb7Var3.d0.a(true);
                                break;
                            case 11:
                                rt1 rt1Var4 = (rt1) wb7Var3.d0;
                                rt1Var4.a(true);
                                gw1 gw1Var4 = rt1Var4.I;
                                gw1Var4.Y5 = null;
                                ws1 ws1Var = gw1Var4.a0;
                                if (ws1Var != null) {
                                    ws1Var.M3 = null;
                                    ws1Var.N3 = false;
                                }
                                eb7 eb7Var6 = gw1Var4.x5;
                                if (eb7Var6 != null) {
                                    i62 = ((e) gw1Var4).currentAccount;
                                    ab7 ab7Var = gw1Var4.F5;
                                    eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                }
                                gw1Var4.C6();
                                break;
                            case 12:
                                eb7 eb7Var7 = wb7Var3.d0.d;
                                if (eb7Var7.o) {
                                    boolean z8 = !eb7Var7.q;
                                    eb7Var7.q = z8;
                                    wb7Var3.H.a(z8, true);
                                    wb7Var3.I.a(eb7Var7.q, true);
                                    if (wb7Var3.r.e.size() > 0 && (message2 = ((ab7) wb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = eb7Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (wb7Var3.r.f.size() > 0 && (message = ((ab7) wb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = eb7Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    wb7Var3.i();
                                    wb7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                eb7 eb7Var8 = wb7Var3.d0.d;
                                boolean z11 = eb7Var8.r;
                                eb7Var8.r = !z11;
                                wb7Var3.F.a(z11, true);
                                if (wb7Var3.r.e.size() > 0 && (message4 = ((ab7) wb7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = eb7Var8.r;
                                }
                                if (wb7Var3.r.f.size() > 0 && (message3 = ((ab7) wb7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = eb7Var8.r;
                                }
                                wb7Var3.i();
                                wb7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, h3f.o(-1, 48));
                context2 = context;
                wb7Var2 = this;
                viewOutlineProvider = r11;
                i2 = wb7Var2.a;
                if (i2 == 1) {
                    wb7Var2.r = eb7Var.b;
                } else if (i2 == 0) {
                    wb7Var2.r = eb7Var.a;
                } else if (i2 == 2) {
                    wb7Var2.r = eb7Var.c;
                }
                m = wb7Var2.e.m(context2);
                wb7Var2.d = m;
                m.setElevation(bm.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                wb7Var2.addView(m, h3f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
                wb7Var2.e.Q(wb7Var2.f);
            }
        }
        eb7Var = eb7Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || eb7Var.b == null) {
            final wb7 wb7Var3 = this;
            wb7Var = wb7Var3;
            if (i == 2) {
                wb7Var = wb7Var3;
                if (eb7Var.c != null) {
                    bc7 bc7Var3 = new bc7(context, R.raw.position_below, hi6.M0(2131748645, null), R.raw.position_above, hi6.M0(2131748641, null), cc7Var.G);
                    wb7Var3.F = bc7Var3;
                    bc7Var3.a(!eb7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(bc7Var3, h3f.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    wb7Var3.G = frameLayout3;
                    int i10 = cyb.C5;
                    wv9 V2 = cyb.V(cyb.u0(i10, yb7Var), 0, 0);
                    azb M2 = ezb.M(i10);
                    frameLayout3.setBackground(V2);
                    ezb.j(frameLayout3, V2, null, M2, yb7Var);
                    bc7 bc7Var4 = new bc7(context, R.raw.media_shrink, hi6.M0(2131748617, null), R.raw.media_enlarge, hi6.M0(2131748616, null), cc7Var.G);
                    wb7Var3.H = bc7Var4;
                    bc7Var4.setBackground(null);
                    bc7Var4.setVisibility(eb7Var.p ? 4 : 0);
                    frameLayout3.addView(bc7Var4, h3f.o(-1, 48));
                    bc7 bc7Var5 = new bc7(context, R.raw.media_shrink, hi6.M0(2131748603, null), R.raw.media_enlarge, hi6.M0(2131748602, null), cc7Var.G);
                    wb7Var3.I = bc7Var5;
                    bc7Var5.setBackground(null);
                    bc7Var5.setVisibility(!eb7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(eb7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(bc7Var5, h3f.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, h3f.o(-1, 48));
                    frameLayout3.setVisibility((!eb7Var.n || eb7Var.o) ? 0 : 8);
                    bc7Var4.a(eb7Var.q, false);
                    bc7Var5.a(eb7Var.q, false);
                    View l8Var3 = new l8(context, yb7Var);
                    ezb.i(l8Var3, ezb.K(0.06f, cyb.y8), yb7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, h3f.o(-1, 8));
                    c8 c8Var7 = new c8(1, cc7Var.G, context, false, false);
                    c8Var7.k(hi6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b10 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(wb7Var3) { // from class: jb7
                        public final /* synthetic */ wb7 b;

                        {
                            this.b = wb7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b10;
                            wb7 wb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    wb7Var32.d0.d.d = null;
                                    wb7Var32.e.e(false);
                                    wb7Var32.g(false, false);
                                    wb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    qb7 qb7Var2 = wb7Var32.e;
                                    cc7 cc7Var2 = wb7Var32.d0;
                                    if (wb7Var32.a(null) != null) {
                                        if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                            mwb mwbVar = qb7Var2.W;
                                            ab7 a = wb7Var32.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                            eb7 eb7Var4 = cc7Var2.d;
                                            int i72 = qb7Var2.u;
                                            eb7Var4.e = i72;
                                            int i82 = qb7Var2.v;
                                            eb7Var4.f = i82;
                                            eb7Var4.d = vv1.b(i72, i82, a);
                                            cc7Var2.b();
                                            cc7Var2.a(true);
                                            break;
                                        } else {
                                            wb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    qb7 qb7Var3 = wb7Var32.e;
                                    cc7 cc7Var3 = wb7Var32.d0;
                                    eb7 eb7Var5 = cc7Var3.d;
                                    int i92 = cc7Var3.x;
                                    boolean z72 = cc7Var3.b;
                                    if (eb7Var5.d != null && !z72) {
                                        eb7Var5.d = null;
                                        qb7Var3.e(false);
                                        wb7Var32.g(false, true);
                                        wb7Var32.l(true);
                                        break;
                                    } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i92).n4.W1.f()) {
                                        ab7 a2 = wb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!qb7Var3.w()) {
                                                eb7Var5.e = 0;
                                                int min = Math.min(lj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                eb7Var5.f = min;
                                                eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                                View b62 = wb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                                }
                                                if (!z72) {
                                                    wb7Var32.s.getSwipeBack().e(wb7Var32.J);
                                                }
                                                wb7Var32.g(true, true);
                                                break;
                                            } else {
                                                eb7Var5.e = qb7Var3.u;
                                                eb7Var5.f = qb7Var3.v;
                                                mwb mwbVar2 = qb7Var3.W;
                                                eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var32.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                                cc7Var3.b();
                                                cc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    wb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    cc7 cc7Var4 = wb7Var32.d0;
                                    if (!cc7Var4.b) {
                                        rt1 rt1Var = (rt1) cc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) cc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    wb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) wb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) wb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    eb7 eb7Var6 = gw1Var4.x5;
                                    if (eb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        ab7 ab7Var = gw1Var4.F5;
                                        eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    eb7 eb7Var7 = wb7Var32.d0.d;
                                    if (eb7Var7.o) {
                                        boolean z8 = !eb7Var7.q;
                                        eb7Var7.q = z8;
                                        wb7Var32.H.a(z8, true);
                                        wb7Var32.I.a(eb7Var7.q, true);
                                        if (wb7Var32.r.e.size() > 0 && (message2 = ((ab7) wb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = eb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (wb7Var32.r.f.size() > 0 && (message = ((ab7) wb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = eb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        wb7Var32.i();
                                        wb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    eb7 eb7Var8 = wb7Var32.d0.d;
                                    boolean z11 = eb7Var8.r;
                                    eb7Var8.r = !z11;
                                    wb7Var32.F.a(z11, true);
                                    if (wb7Var32.r.e.size() > 0 && (message4 = ((ab7) wb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = eb7Var8.r;
                                    }
                                    if (wb7Var32.r.f.size() > 0 && (message3 = ((ab7) wb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = eb7Var8.r;
                                    }
                                    wb7Var32.i();
                                    wb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, h3f.o(-1, 48));
                    c8 c8Var8 = new c8(1, cc7Var.G, context, false, true);
                    context2 = context;
                    c8Var8.k(hi6.M0(2131751320, null), R.drawable.msg_delete, null);
                    int i11 = cyb.k7;
                    int i12 = cyb.j7;
                    c8Var8.c(i11, i12);
                    final byte b11 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(wb7Var3) { // from class: jb7
                        public final /* synthetic */ wb7 b;

                        {
                            this.b = wb7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b11;
                            wb7 wb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    wb7Var32.d0.d.d = null;
                                    wb7Var32.e.e(false);
                                    wb7Var32.g(false, false);
                                    wb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    qb7 qb7Var2 = wb7Var32.e;
                                    cc7 cc7Var2 = wb7Var32.d0;
                                    if (wb7Var32.a(null) != null) {
                                        if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                            mwb mwbVar = qb7Var2.W;
                                            ab7 a = wb7Var32.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                            eb7 eb7Var4 = cc7Var2.d;
                                            int i72 = qb7Var2.u;
                                            eb7Var4.e = i72;
                                            int i82 = qb7Var2.v;
                                            eb7Var4.f = i82;
                                            eb7Var4.d = vv1.b(i72, i82, a);
                                            cc7Var2.b();
                                            cc7Var2.a(true);
                                            break;
                                        } else {
                                            wb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    qb7 qb7Var3 = wb7Var32.e;
                                    cc7 cc7Var3 = wb7Var32.d0;
                                    eb7 eb7Var5 = cc7Var3.d;
                                    int i92 = cc7Var3.x;
                                    boolean z72 = cc7Var3.b;
                                    if (eb7Var5.d != null && !z72) {
                                        eb7Var5.d = null;
                                        qb7Var3.e(false);
                                        wb7Var32.g(false, true);
                                        wb7Var32.l(true);
                                        break;
                                    } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i92).n4.W1.f()) {
                                        ab7 a2 = wb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!qb7Var3.w()) {
                                                eb7Var5.e = 0;
                                                int min = Math.min(lj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                eb7Var5.f = min;
                                                eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                                View b62 = wb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                                }
                                                if (!z72) {
                                                    wb7Var32.s.getSwipeBack().e(wb7Var32.J);
                                                }
                                                wb7Var32.g(true, true);
                                                break;
                                            } else {
                                                eb7Var5.e = qb7Var3.u;
                                                eb7Var5.f = qb7Var3.v;
                                                mwb mwbVar2 = qb7Var3.W;
                                                eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var32.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                                cc7Var3.b();
                                                cc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    wb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    cc7 cc7Var4 = wb7Var32.d0;
                                    if (!cc7Var4.b) {
                                        rt1 rt1Var = (rt1) cc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) cc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    wb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) wb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) wb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    eb7 eb7Var6 = gw1Var4.x5;
                                    if (eb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        ab7 ab7Var = gw1Var4.F5;
                                        eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    eb7 eb7Var7 = wb7Var32.d0.d;
                                    if (eb7Var7.o) {
                                        boolean z8 = !eb7Var7.q;
                                        eb7Var7.q = z8;
                                        wb7Var32.H.a(z8, true);
                                        wb7Var32.I.a(eb7Var7.q, true);
                                        if (wb7Var32.r.e.size() > 0 && (message2 = ((ab7) wb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = eb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (wb7Var32.r.f.size() > 0 && (message = ((ab7) wb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = eb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        wb7Var32.i();
                                        wb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    eb7 eb7Var8 = wb7Var32.d0.d;
                                    boolean z11 = eb7Var8.r;
                                    eb7Var8.r = !z11;
                                    wb7Var32.F.a(z11, true);
                                    if (wb7Var32.r.e.size() > 0 && (message4 = ((ab7) wb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = eb7Var8.r;
                                    }
                                    if (wb7Var32.r.f.size() > 0 && (message3 = ((ab7) wb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = eb7Var8.r;
                                    }
                                    wb7Var32.i();
                                    wb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i12);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, h3f.o(-1, 48));
                    final byte b12 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(wb7Var3) { // from class: jb7
                        public final /* synthetic */ wb7 b;

                        {
                            this.b = wb7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b12;
                            wb7 wb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    wb7Var32.d0.d.d = null;
                                    wb7Var32.e.e(false);
                                    wb7Var32.g(false, false);
                                    wb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    qb7 qb7Var2 = wb7Var32.e;
                                    cc7 cc7Var2 = wb7Var32.d0;
                                    if (wb7Var32.a(null) != null) {
                                        if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                            mwb mwbVar = qb7Var2.W;
                                            ab7 a = wb7Var32.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                            eb7 eb7Var4 = cc7Var2.d;
                                            int i72 = qb7Var2.u;
                                            eb7Var4.e = i72;
                                            int i82 = qb7Var2.v;
                                            eb7Var4.f = i82;
                                            eb7Var4.d = vv1.b(i72, i82, a);
                                            cc7Var2.b();
                                            cc7Var2.a(true);
                                            break;
                                        } else {
                                            wb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    qb7 qb7Var3 = wb7Var32.e;
                                    cc7 cc7Var3 = wb7Var32.d0;
                                    eb7 eb7Var5 = cc7Var3.d;
                                    int i92 = cc7Var3.x;
                                    boolean z72 = cc7Var3.b;
                                    if (eb7Var5.d != null && !z72) {
                                        eb7Var5.d = null;
                                        qb7Var3.e(false);
                                        wb7Var32.g(false, true);
                                        wb7Var32.l(true);
                                        break;
                                    } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i92).n4.W1.f()) {
                                        ab7 a2 = wb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!qb7Var3.w()) {
                                                eb7Var5.e = 0;
                                                int min = Math.min(lj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                eb7Var5.f = min;
                                                eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                                View b62 = wb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                                }
                                                if (!z72) {
                                                    wb7Var32.s.getSwipeBack().e(wb7Var32.J);
                                                }
                                                wb7Var32.g(true, true);
                                                break;
                                            } else {
                                                eb7Var5.e = qb7Var3.u;
                                                eb7Var5.f = qb7Var3.v;
                                                mwb mwbVar2 = qb7Var3.W;
                                                eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var32.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                                cc7Var3.b();
                                                cc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    wb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    cc7 cc7Var4 = wb7Var32.d0;
                                    if (!cc7Var4.b) {
                                        rt1 rt1Var = (rt1) cc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) cc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    wb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) wb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) wb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    eb7 eb7Var6 = gw1Var4.x5;
                                    if (eb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        ab7 ab7Var = gw1Var4.F5;
                                        eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    eb7 eb7Var7 = wb7Var32.d0.d;
                                    if (eb7Var7.o) {
                                        boolean z8 = !eb7Var7.q;
                                        eb7Var7.q = z8;
                                        wb7Var32.H.a(z8, true);
                                        wb7Var32.I.a(eb7Var7.q, true);
                                        if (wb7Var32.r.e.size() > 0 && (message2 = ((ab7) wb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = eb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (wb7Var32.r.f.size() > 0 && (message = ((ab7) wb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = eb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        wb7Var32.i();
                                        wb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    eb7 eb7Var8 = wb7Var32.d0.d;
                                    boolean z11 = eb7Var8.r;
                                    eb7Var8.r = !z11;
                                    wb7Var32.F.a(z11, true);
                                    if (wb7Var32.r.e.size() > 0 && (message4 = ((ab7) wb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = eb7Var8.r;
                                    }
                                    if (wb7Var32.r.f.size() > 0 && (message3 = ((ab7) wb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = eb7Var8.r;
                                    }
                                    wb7Var32.i();
                                    wb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b13 = 13;
                    bc7Var3.setOnClickListener(new View.OnClickListener(wb7Var3) { // from class: jb7
                        public final /* synthetic */ wb7 b;

                        {
                            this.b = wb7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b13;
                            wb7 wb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    wb7Var32.d0.d.d = null;
                                    wb7Var32.e.e(false);
                                    wb7Var32.g(false, false);
                                    wb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    qb7 qb7Var2 = wb7Var32.e;
                                    cc7 cc7Var2 = wb7Var32.d0;
                                    if (wb7Var32.a(null) != null) {
                                        if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                            mwb mwbVar = qb7Var2.W;
                                            ab7 a = wb7Var32.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                            eb7 eb7Var4 = cc7Var2.d;
                                            int i72 = qb7Var2.u;
                                            eb7Var4.e = i72;
                                            int i82 = qb7Var2.v;
                                            eb7Var4.f = i82;
                                            eb7Var4.d = vv1.b(i72, i82, a);
                                            cc7Var2.b();
                                            cc7Var2.a(true);
                                            break;
                                        } else {
                                            wb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    qb7 qb7Var3 = wb7Var32.e;
                                    cc7 cc7Var3 = wb7Var32.d0;
                                    eb7 eb7Var5 = cc7Var3.d;
                                    int i92 = cc7Var3.x;
                                    boolean z72 = cc7Var3.b;
                                    if (eb7Var5.d != null && !z72) {
                                        eb7Var5.d = null;
                                        qb7Var3.e(false);
                                        wb7Var32.g(false, true);
                                        wb7Var32.l(true);
                                        break;
                                    } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i92).n4.W1.f()) {
                                        ab7 a2 = wb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!qb7Var3.w()) {
                                                eb7Var5.e = 0;
                                                int min = Math.min(lj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                eb7Var5.f = min;
                                                eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                                View b62 = wb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                                }
                                                if (!z72) {
                                                    wb7Var32.s.getSwipeBack().e(wb7Var32.J);
                                                }
                                                wb7Var32.g(true, true);
                                                break;
                                            } else {
                                                eb7Var5.e = qb7Var3.u;
                                                eb7Var5.f = qb7Var3.v;
                                                mwb mwbVar2 = qb7Var3.W;
                                                eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var32.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                                cc7Var3.b();
                                                cc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    wb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    cc7 cc7Var4 = wb7Var32.d0;
                                    if (!cc7Var4.b) {
                                        rt1 rt1Var = (rt1) cc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) cc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    wb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) wb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    wb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) wb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    eb7 eb7Var6 = gw1Var4.x5;
                                    if (eb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        ab7 ab7Var = gw1Var4.F5;
                                        eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    eb7 eb7Var7 = wb7Var32.d0.d;
                                    if (eb7Var7.o) {
                                        boolean z8 = !eb7Var7.q;
                                        eb7Var7.q = z8;
                                        wb7Var32.H.a(z8, true);
                                        wb7Var32.I.a(eb7Var7.q, true);
                                        if (wb7Var32.r.e.size() > 0 && (message2 = ((ab7) wb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = eb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (wb7Var32.r.f.size() > 0 && (message = ((ab7) wb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = eb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        wb7Var32.i();
                                        wb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    eb7 eb7Var8 = wb7Var32.d0.d;
                                    boolean z11 = eb7Var8.r;
                                    eb7Var8.r = !z11;
                                    wb7Var32.F.a(z11, true);
                                    if (wb7Var32.r.e.size() > 0 && (message4 = ((ab7) wb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = eb7Var8.r;
                                    }
                                    if (wb7Var32.r.f.size() > 0 && (message3 = ((ab7) wb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = eb7Var8.r;
                                    }
                                    wb7Var32.i();
                                    wb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    wb7Var2 = wb7Var3;
                    i2 = wb7Var2.a;
                    if (i2 == 1) {
                    }
                    m = wb7Var2.e.m(context2);
                    wb7Var2.d = m;
                    m.setElevation(bm.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    wb7Var2.addView(m, h3f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
                    wb7Var2.e.Q(wb7Var2.f);
                }
            }
        } else {
            if (!dlc.h(cc7Var.x).p()) {
                for (int i13 = 0; i13 < eb7Var.b.e.size(); i13++) {
                    if (((ab7) eb7Var.b.e.get(i13)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            bc7 bc7Var6 = new bc7(context, R.raw.name_hide, hi6.M0(eb7Var.j ? 2131744966 : 2131744965, null), R.raw.name_show, hi6.M0(eb7Var.j ? 2131749030 : 2131749029, null), cc7Var.G);
            this.s.a(bc7Var6, h3f.o(-1, 48));
            if (eb7Var.g) {
                bc7Var = bc7Var6;
                bc7 bc7Var7 = new bc7(context, R.raw.caption_hide, hi6.M0(2131744978, null), R.raw.caption_show, hi6.M0(2131749042, null), cc7Var.G);
                bc7Var7.a(eb7Var.l, false);
                this.s.a(bc7Var7, h3f.o(-1, 48));
                bc7Var2 = bc7Var7;
            } else {
                bc7Var = bc7Var6;
                bc7Var2 = null;
            }
            c8 c8Var9 = new c8(0, cc7Var.G, context, true, false);
            final byte b14 = 7;
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: jb7
                public final /* synthetic */ wb7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i62;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b52 = b14;
                    wb7 wb7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            wb7Var32.d0.d.d = null;
                            wb7Var32.e.e(false);
                            wb7Var32.g(false, false);
                            wb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            qb7 qb7Var2 = wb7Var32.e;
                            cc7 cc7Var2 = wb7Var32.d0;
                            if (wb7Var32.a(null) != null) {
                                if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                    mwb mwbVar = qb7Var2.W;
                                    ab7 a = wb7Var32.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                    eb7 eb7Var4 = cc7Var2.d;
                                    int i72 = qb7Var2.u;
                                    eb7Var4.e = i72;
                                    int i82 = qb7Var2.v;
                                    eb7Var4.f = i82;
                                    eb7Var4.d = vv1.b(i72, i82, a);
                                    cc7Var2.b();
                                    cc7Var2.a(true);
                                    break;
                                } else {
                                    wb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            qb7 qb7Var3 = wb7Var32.e;
                            cc7 cc7Var3 = wb7Var32.d0;
                            eb7 eb7Var5 = cc7Var3.d;
                            int i92 = cc7Var3.x;
                            boolean z72 = cc7Var3.b;
                            if (eb7Var5.d != null && !z72) {
                                eb7Var5.d = null;
                                qb7Var3.e(false);
                                wb7Var32.g(false, true);
                                wb7Var32.l(true);
                                break;
                            } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i92).n4.W1.f()) {
                                ab7 a2 = wb7Var32.a(null);
                                if (a2 != null) {
                                    if (!qb7Var3.w()) {
                                        eb7Var5.e = 0;
                                        int min = Math.min(lj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                        eb7Var5.f = min;
                                        eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                        View b62 = wb7Var32.b();
                                        if (b62 instanceof yd2) {
                                            qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                        }
                                        if (!z72) {
                                            wb7Var32.s.getSwipeBack().e(wb7Var32.J);
                                        }
                                        wb7Var32.g(true, true);
                                        break;
                                    } else {
                                        eb7Var5.e = qb7Var3.u;
                                        eb7Var5.f = qb7Var3.v;
                                        mwb mwbVar2 = qb7Var3.W;
                                        eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var32.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                        cc7Var3.b();
                                        cc7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                wb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            wb7Var32.d0.c(false);
                            break;
                        case 4:
                            wb7Var32.d0.c(false);
                            break;
                        case 5:
                            wb7Var32.d0.a(true);
                            break;
                        case 6:
                            cc7 cc7Var4 = wb7Var32.d0;
                            if (!cc7Var4.b) {
                                rt1 rt1Var = (rt1) cc7Var4;
                                rt1Var.a(true);
                                gw1 gw1Var = rt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.C6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) cc7Var4;
                                rt1Var2.a(true);
                                gw1 gw1Var2 = rt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.cc(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            wb7Var32.d0.c(true);
                            break;
                        case 8:
                            wb7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) wb7Var32.d0;
                            rt1Var3.a(true);
                            gw1 gw1Var3 = rt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.C6();
                            break;
                        case 10:
                            wb7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) wb7Var32.d0;
                            rt1Var4.a(true);
                            gw1 gw1Var4 = rt1Var4.I;
                            gw1Var4.Y5 = null;
                            ws1 ws1Var = gw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            eb7 eb7Var6 = gw1Var4.x5;
                            if (eb7Var6 != null) {
                                i62 = ((e) gw1Var4).currentAccount;
                                ab7 ab7Var = gw1Var4.F5;
                                eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.C6();
                            break;
                        case 12:
                            eb7 eb7Var7 = wb7Var32.d0.d;
                            if (eb7Var7.o) {
                                boolean z8 = !eb7Var7.q;
                                eb7Var7.q = z8;
                                wb7Var32.H.a(z8, true);
                                wb7Var32.I.a(eb7Var7.q, true);
                                if (wb7Var32.r.e.size() > 0 && (message2 = ((ab7) wb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = eb7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (wb7Var32.r.f.size() > 0 && (message = ((ab7) wb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = eb7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                wb7Var32.i();
                                wb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            eb7 eb7Var8 = wb7Var32.d0.d;
                            boolean z11 = eb7Var8.r;
                            eb7Var8.r = !z11;
                            wb7Var32.F.a(z11, true);
                            if (wb7Var32.r.e.size() > 0 && (message4 = ((ab7) wb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = eb7Var8.r;
                            }
                            if (wb7Var32.r.f.size() > 0 && (message3 = ((ab7) wb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = eb7Var8.r;
                            }
                            wb7Var32.i();
                            wb7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var9.k(hi6.M0(2131752507, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, h3f.o(-1, 48));
            l8 l8Var4 = new l8(context, yb7Var);
            ezb.i(l8Var4, ezb.K(0.06f, cyb.y8), yb7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b15 = 8;
            this.s.a(l8Var4, h3f.o(-1, 8));
            c8 c8Var10 = new c8(1, cc7Var.G, context, false, false);
            c8Var10.k(hi6.M0(2131754203, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: jb7
                public final /* synthetic */ wb7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i62;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b52 = b15;
                    wb7 wb7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            wb7Var32.d0.d.d = null;
                            wb7Var32.e.e(false);
                            wb7Var32.g(false, false);
                            wb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            qb7 qb7Var2 = wb7Var32.e;
                            cc7 cc7Var2 = wb7Var32.d0;
                            if (wb7Var32.a(null) != null) {
                                if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                    mwb mwbVar = qb7Var2.W;
                                    ab7 a = wb7Var32.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                    eb7 eb7Var4 = cc7Var2.d;
                                    int i72 = qb7Var2.u;
                                    eb7Var4.e = i72;
                                    int i82 = qb7Var2.v;
                                    eb7Var4.f = i82;
                                    eb7Var4.d = vv1.b(i72, i82, a);
                                    cc7Var2.b();
                                    cc7Var2.a(true);
                                    break;
                                } else {
                                    wb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            qb7 qb7Var3 = wb7Var32.e;
                            cc7 cc7Var3 = wb7Var32.d0;
                            eb7 eb7Var5 = cc7Var3.d;
                            int i92 = cc7Var3.x;
                            boolean z72 = cc7Var3.b;
                            if (eb7Var5.d != null && !z72) {
                                eb7Var5.d = null;
                                qb7Var3.e(false);
                                wb7Var32.g(false, true);
                                wb7Var32.l(true);
                                break;
                            } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i92).n4.W1.f()) {
                                ab7 a2 = wb7Var32.a(null);
                                if (a2 != null) {
                                    if (!qb7Var3.w()) {
                                        eb7Var5.e = 0;
                                        int min = Math.min(lj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                        eb7Var5.f = min;
                                        eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                        View b62 = wb7Var32.b();
                                        if (b62 instanceof yd2) {
                                            qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                        }
                                        if (!z72) {
                                            wb7Var32.s.getSwipeBack().e(wb7Var32.J);
                                        }
                                        wb7Var32.g(true, true);
                                        break;
                                    } else {
                                        eb7Var5.e = qb7Var3.u;
                                        eb7Var5.f = qb7Var3.v;
                                        mwb mwbVar2 = qb7Var3.W;
                                        eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var32.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                        cc7Var3.b();
                                        cc7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                wb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            wb7Var32.d0.c(false);
                            break;
                        case 4:
                            wb7Var32.d0.c(false);
                            break;
                        case 5:
                            wb7Var32.d0.a(true);
                            break;
                        case 6:
                            cc7 cc7Var4 = wb7Var32.d0;
                            if (!cc7Var4.b) {
                                rt1 rt1Var = (rt1) cc7Var4;
                                rt1Var.a(true);
                                gw1 gw1Var = rt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.C6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) cc7Var4;
                                rt1Var2.a(true);
                                gw1 gw1Var2 = rt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.cc(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            wb7Var32.d0.c(true);
                            break;
                        case 8:
                            wb7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) wb7Var32.d0;
                            rt1Var3.a(true);
                            gw1 gw1Var3 = rt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.C6();
                            break;
                        case 10:
                            wb7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) wb7Var32.d0;
                            rt1Var4.a(true);
                            gw1 gw1Var4 = rt1Var4.I;
                            gw1Var4.Y5 = null;
                            ws1 ws1Var = gw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            eb7 eb7Var6 = gw1Var4.x5;
                            if (eb7Var6 != null) {
                                i62 = ((e) gw1Var4).currentAccount;
                                ab7 ab7Var = gw1Var4.F5;
                                eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.C6();
                            break;
                        case 12:
                            eb7 eb7Var7 = wb7Var32.d0.d;
                            if (eb7Var7.o) {
                                boolean z8 = !eb7Var7.q;
                                eb7Var7.q = z8;
                                wb7Var32.H.a(z8, true);
                                wb7Var32.I.a(eb7Var7.q, true);
                                if (wb7Var32.r.e.size() > 0 && (message2 = ((ab7) wb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = eb7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (wb7Var32.r.f.size() > 0 && (message = ((ab7) wb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = eb7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                wb7Var32.i();
                                wb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            eb7 eb7Var8 = wb7Var32.d0.d;
                            boolean z11 = eb7Var8.r;
                            eb7Var8.r = !z11;
                            wb7Var32.F.a(z11, true);
                            if (wb7Var32.r.e.size() > 0 && (message4 = ((ab7) wb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = eb7Var8.r;
                            }
                            if (wb7Var32.r.f.size() > 0 && (message3 = ((ab7) wb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = eb7Var8.r;
                            }
                            wb7Var32.i();
                            wb7Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, h3f.o(-1, 48));
            c8 c8Var11 = new c8(1, cc7Var.G, context, false, true);
            c8Var11.k(hi6.M0(2131751321, null), R.drawable.msg_delete, null);
            int i14 = cyb.k7;
            int i15 = cyb.j7;
            c8Var11.c(i14, i15);
            final byte b16 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: jb7
                public final /* synthetic */ wb7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i62;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b52 = b16;
                    wb7 wb7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            wb7Var32.d0.d.d = null;
                            wb7Var32.e.e(false);
                            wb7Var32.g(false, false);
                            wb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            qb7 qb7Var2 = wb7Var32.e;
                            cc7 cc7Var2 = wb7Var32.d0;
                            if (wb7Var32.a(null) != null) {
                                if (qb7Var2.v - qb7Var2.u <= lj7.s1(cc7Var2.x).n4.W1.f()) {
                                    mwb mwbVar = qb7Var2.W;
                                    ab7 a = wb7Var32.a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                                    eb7 eb7Var4 = cc7Var2.d;
                                    int i72 = qb7Var2.u;
                                    eb7Var4.e = i72;
                                    int i82 = qb7Var2.v;
                                    eb7Var4.f = i82;
                                    eb7Var4.d = vv1.b(i72, i82, a);
                                    cc7Var2.b();
                                    cc7Var2.a(true);
                                    break;
                                } else {
                                    wb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            qb7 qb7Var3 = wb7Var32.e;
                            cc7 cc7Var3 = wb7Var32.d0;
                            eb7 eb7Var5 = cc7Var3.d;
                            int i92 = cc7Var3.x;
                            boolean z72 = cc7Var3.b;
                            if (eb7Var5.d != null && !z72) {
                                eb7Var5.d = null;
                                qb7Var3.e(false);
                                wb7Var32.g(false, true);
                                wb7Var32.l(true);
                                break;
                            } else if (qb7Var3.v - qb7Var3.u <= lj7.s1(i92).n4.W1.f()) {
                                ab7 a2 = wb7Var32.a(null);
                                if (a2 != null) {
                                    if (!qb7Var3.w()) {
                                        eb7Var5.e = 0;
                                        int min = Math.min(lj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                        eb7Var5.f = min;
                                        eb7Var5.d = vv1.b(eb7Var5.e, min, a2);
                                        View b62 = wb7Var32.b();
                                        if (b62 instanceof yd2) {
                                            qb7Var3.Z((yd2) b62, eb7Var5.e, eb7Var5.f);
                                        }
                                        if (!z72) {
                                            wb7Var32.s.getSwipeBack().e(wb7Var32.J);
                                        }
                                        wb7Var32.g(true, true);
                                        break;
                                    } else {
                                        eb7Var5.e = qb7Var3.u;
                                        eb7Var5.f = qb7Var3.v;
                                        mwb mwbVar2 = qb7Var3.W;
                                        eb7Var5.d = vv1.b(eb7Var5.e, eb7Var5.f, wb7Var32.a(mwbVar2 != null ? ((yd2) mwbVar2).getMessageObject() : null));
                                        cc7Var3.b();
                                        cc7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                wb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            wb7Var32.d0.c(false);
                            break;
                        case 4:
                            wb7Var32.d0.c(false);
                            break;
                        case 5:
                            wb7Var32.d0.a(true);
                            break;
                        case 6:
                            cc7 cc7Var4 = wb7Var32.d0;
                            if (!cc7Var4.b) {
                                rt1 rt1Var = (rt1) cc7Var4;
                                rt1Var.a(true);
                                gw1 gw1Var = rt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.C6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) cc7Var4;
                                rt1Var2.a(true);
                                gw1 gw1Var2 = rt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.cc(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            wb7Var32.d0.c(true);
                            break;
                        case 8:
                            wb7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) wb7Var32.d0;
                            rt1Var3.a(true);
                            gw1 gw1Var3 = rt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.C6();
                            break;
                        case 10:
                            wb7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) wb7Var32.d0;
                            rt1Var4.a(true);
                            gw1 gw1Var4 = rt1Var4.I;
                            gw1Var4.Y5 = null;
                            ws1 ws1Var = gw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            eb7 eb7Var6 = gw1Var4.x5;
                            if (eb7Var6 != null) {
                                i62 = ((e) gw1Var4).currentAccount;
                                ab7 ab7Var = gw1Var4.F5;
                                eb7Var6.e(i62, null, null, ab7Var == gw1Var4.m4 ? null : ab7Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.C6();
                            break;
                        case 12:
                            eb7 eb7Var7 = wb7Var32.d0.d;
                            if (eb7Var7.o) {
                                boolean z8 = !eb7Var7.q;
                                eb7Var7.q = z8;
                                wb7Var32.H.a(z8, true);
                                wb7Var32.I.a(eb7Var7.q, true);
                                if (wb7Var32.r.e.size() > 0 && (message2 = ((ab7) wb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = eb7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (wb7Var32.r.f.size() > 0 && (message = ((ab7) wb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = eb7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                wb7Var32.i();
                                wb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            eb7 eb7Var8 = wb7Var32.d0.d;
                            boolean z11 = eb7Var8.r;
                            eb7Var8.r = !z11;
                            wb7Var32.F.a(z11, true);
                            if (wb7Var32.r.e.size() > 0 && (message4 = ((ab7) wb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = eb7Var8.r;
                            }
                            if (wb7Var32.r.f.size() > 0 && (message3 = ((ab7) wb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = eb7Var8.r;
                            }
                            wb7Var32.i();
                            wb7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i15);
            this.s.a(c8Var11, h3f.o(-1, 48));
            bc7 bc7Var8 = bc7Var;
            bc7Var8.a(eb7Var.k, false);
            bc7 bc7Var9 = bc7Var2;
            wb7 wb7Var4 = this;
            bc7Var8.setOnClickListener(new ob7(this, z, context, bc7Var9, bc7Var8, (byte) 0));
            wb7Var = wb7Var4;
            if (bc7Var9 != null) {
                bc7Var9.setOnClickListener(new tx4(wb7Var4, bc7Var9, bc7Var8, (byte) 9));
                wb7Var = wb7Var4;
            }
        }
        context2 = context;
        wb7Var2 = wb7Var;
        i2 = wb7Var2.a;
        if (i2 == 1) {
        }
        m = wb7Var2.e.m(context2);
        wb7Var2.d = m;
        m.setElevation(bm.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        wb7Var2.addView(m, h3f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
        wb7Var2.e.Q(wb7Var2.f);
    }

    public final ab7 a(ab7 ab7Var) {
        va7 va7Var;
        eb7 eb7Var = this.d0.d;
        cb7 cb7Var = eb7Var.a;
        if (cb7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = cb7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (va7Var = (va7) eb7Var.a.d.valueAt(0)) == null) {
            return (ab7) eb7Var.a.e.get(0);
        }
        if (va7Var.i) {
            if (ab7Var != null) {
                return ab7Var;
            }
            vv1 vv1Var = eb7Var.d;
            if (vv1Var != null) {
                return vv1Var.a;
            }
        }
        return va7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        ab7 a = a(null);
        if (a != null) {
            while (true) {
                cv cvVar = this.f;
                if (i >= cvVar.getChildCount()) {
                    break;
                }
                childAt = cvVar.getChildAt(i);
                yq5 yq5Var = (yq5) childAt;
                i = (yq5Var.getMessageObject() == null || !(yq5Var.getMessageObject() == a || yq5Var.getMessageObject().f1() == a.f1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final va7 c(ab7 ab7Var) {
        if (ab7Var.d1() == 0) {
            return null;
        }
        va7 va7Var = (va7) this.r.d.get(ab7Var.d1());
        if (va7Var == null || (va7Var.d.size() > 1 && va7Var.d(ab7Var) != null)) {
            return va7Var;
        }
        return null;
    }

    public final boolean d(yd2 yd2Var) {
        ab7 a;
        if (yd2Var == null || yd2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return yd2Var.getMessageObject() == a || yd2Var.getMessageObject().f1() == a.f1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ka1 ka1Var = this.b;
        ib7 ib7Var = this.c;
        if (z) {
            ib7Var.setTranslationY(0.0f);
            ka1Var.invalidateOutline();
            ka1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            ib7Var.setTranslationY(i);
            ka1Var.invalidateOutline();
            ka1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ka1Var.getMeasuredHeight()) - bm.M(2.0f));
        }
        float x = ka1Var.getX();
        qwb qwbVar = this.d;
        qwbVar.setTranslationX(x);
        qwbVar.setTranslationY(ka1Var.getY());
    }

    public final void f() {
        cc7 cc7Var = this.d0;
        new m41(cc7Var, cc7Var.G).I(R.raw.error, hi6.M0(2131746079, null), hi6.M0(2131746078, null)).j();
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
        pb7 pb7Var = this.x;
        pb7 pb7Var2 = this.w;
        if (!z2) {
            if (pb7Var2 != null) {
                pb7Var2.setAlpha(!z ? 1.0f : 0.0f);
                pb7Var2.setVisibility(!z ? 0 : 4);
            }
            if (pb7Var != null) {
                pb7Var.setAlpha(z ? 1.0f : 0.0f);
                pb7Var.setVisibility(z ? 0 : 4);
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
        if (pb7Var2 != null) {
            pb7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(pb7Var2, (Property<pb7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (pb7Var != null) {
            pb7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(pb7Var, (Property<pb7, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.setInterpolator(f73.h);
        this.Q.addListener(new fj4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(yd2 yd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            eb7 eb7Var = this.d0.d;
            if (!eb7Var.n && (uRLSpan = eb7Var.w) != null && (webPage = eb7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                yd2Var.v3(uRLSpan);
                return;
            }
        }
        yd2Var.v3(null);
    }

    public final void i() {
        int i;
        cc7 cc7Var = this.d0;
        eb7 eb7Var = cc7Var.d;
        sb7 sb7Var = this.h;
        if (sb7Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            ab7 ab7Var = (ab7) this.r.f.get(i2);
            ab7Var.M1 = true;
            ab7Var.h2 = cc7Var.a;
            boolean z = eb7Var.k;
            TLRPC.Message message = ab7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                ab7Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                ab7Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = eb7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = ab7Var.k.media;
                        messageMedia2.webpage = eb7Var.v;
                        boolean z2 = eb7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        ab7Var.y = null;
                        ab7Var.o0();
                        ab7Var.p0 = null;
                        ab7Var.q0 = null;
                        ab7Var.n0 = null;
                        ab7Var.o0 = null;
                        ab7Var.r0(true);
                        ab7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (eb7Var.l) {
                ab7Var.z = null;
            } else {
                ab7Var.k0();
            }
            if (ab7Var.U3()) {
                db7 db7Var = (db7) ab7Var.k.media;
                db7Var.results.total_voters = eb7Var.l ? 0 : db7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !eb7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            sb7Var.U((va7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        cc7 cc7Var = this.d0;
        boolean z = cc7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        cv cvVar = this.f;
        if (z) {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(bm.M(8.0f) + cvVar.getMeasuredWidth());
        } else {
            int measuredHeight = cvVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < cvVar.getChildCount(); i3++) {
                View childAt = cvVar.getChildAt(i3);
                if (RecyclerView.T(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            cb7 cb7Var = this.r;
            if (cb7Var == null || i2 == 0 || i2 > cb7Var.f.size()) {
                this.S = 0;
            } else {
                int d = o40.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((cvVar.getMeasuredHeight() - this.S) + d) - ((int) ((((bm.q.y - (Build.VERSION.SDK_INT >= 35 ? bm.n : 0)) * 0.8f) - this.a0) - bm.M(8.0f))), this.S);
            }
            float y = ds1.y(getMeasuredHeight() - bm.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - bm.M(8.0f)), 2.0f, bm.M(8.0f)) - this.S;
            this.T = y;
            if (y > bm.M(8.0f)) {
                this.T = bm.M(8.0f);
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
        ValueAnimator valueAnimator = cc7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        cc7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kb7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                wb7 wb7Var = wb7.this;
                int i5 = (int) ((wb7Var.S * floatValue) + (i * f3));
                wb7Var.U = i5;
                wb7Var.e((wb7Var.T * floatValue) + (f * f3), i5);
            }
        });
        cc7Var.h.setDuration(250L);
        cc7Var.h.setInterpolator(cd2.V);
        cc7Var.h.addListener(new px4((Object) this, (byte) 25));
        bm.g3(cc7Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        ab7 ab7Var;
        cc7 cc7Var = this.d0;
        eb7 eb7Var = cc7Var.d;
        if (this.a == 0) {
            qb7 qb7Var = this.e;
            if (qb7Var.v - qb7Var.u <= lj7.s1(cc7Var.x).n4.W1.f()) {
                mwb mwbVar = qb7Var.W;
                ab7 a = a(mwbVar != null ? ((yd2) mwbVar).getMessageObject() : null);
                if (eb7Var.d != null && qb7Var.w()) {
                    eb7Var.e = qb7Var.u;
                    eb7Var.f = qb7Var.v;
                    if (a != null) {
                        vv1 vv1Var = eb7Var.d;
                        if (vv1Var.m || (ab7Var = vv1Var.a) == null || ab7Var.f1() != a.f1()) {
                            eb7Var.d = vv1.b(eb7Var.e, eb7Var.f, a);
                            cc7Var.b();
                        }
                    }
                }
                qb7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        cc7 cc7Var = this.d0;
        TLRPC.User user = cc7Var.n;
        eb7 eb7Var = cc7Var.d;
        TLRPC.Chat chat = cc7Var.r;
        ib7 ib7Var = this.c;
        int i = this.a;
        if (i == 1) {
            cb7 cb7Var = eb7Var.b;
            ib7Var.b(hi6.G(cb7Var == null ? 0 : cb7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            ib7Var.a(!eb7Var.h ? eb7Var.m ? user != null ? hi6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? hi6.M0(2131750531, null) : hi6.M0(2131750532, null) : user != null ? hi6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? hi6.M0(2131750534, null) : hi6.M0(2131750535, null) : !eb7Var.k ? user != null ? hi6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? hi6.M0(2131750531, null) : hi6.M0(2131750532, null) : user != null ? hi6.a0("ForwardPreviewSendersNameHidden", null, 2131750536, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? hi6.M0(2131750534, null) : hi6.M0(2131750535, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    ib7Var.b(hi6.M0(2131748266, null), z);
                    ib7Var.a(hi6.M0(2131748267, null), z);
                    return;
                }
                return;
            }
            if (eb7Var.d == null || !eb7Var.a.j) {
                ib7Var.b(hi6.M0(2131748263, null), z);
                ib7Var.a(eb7Var.a.j ? hi6.M0(2131748264, null) : "", z);
            } else {
                ib7Var.b(hi6.M0(2131746524, null), z);
                ib7Var.a(hi6.M0(2131746523, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            bm.e0(this.f, new lb7(this, (byte) 0));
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
        cc7 cc7Var = this.d0;
        cc7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = cc7Var.w;
        ka1 ka1Var = this.b;
        if (z2) {
            ka1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).topMargin = bm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).bottomMargin = bm.M(8.0f);
            ka1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(bm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).bottomMargin = 0;
            ka1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - bm.M(6.0f)) - this.a0;
            if (ka1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ka1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ka1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ka1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                ab7 ab7Var = (ab7) this.r.f.get(i4);
                ab7Var.d2 = cc7Var.w ? ka1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - bm.M(16.0f);
                ab7Var.S1 = false;
                ab7Var.M1 = true;
                js jsVar = this.n;
                if (jsVar != null) {
                    jsVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size;
        super.onMeasure(i, i2);
    }
}
