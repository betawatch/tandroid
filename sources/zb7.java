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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zb7 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final c8 E;
    public final ec7 F;
    public final FrameLayout G;
    public final ec7 H;
    public final ec7 I;
    public final int J;
    public final y37 K;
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
    public final lb7 c;
    public boolean c0;
    public final uwb d;
    public final /* synthetic */ fc7 d0;
    public final tb7 e;
    public final cv f;
    public final vb7 h;
    public final js n;
    public fb7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final sb7 w;
    public final sb7 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06dd  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, ezb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zb7(fc7 fc7Var, Context context, int i) {
        super(r5);
        hb7 hb7Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        zb7 zb7Var;
        boolean z;
        ec7 ec7Var;
        ec7 ec7Var2;
        zb7 zb7Var2;
        int i2;
        uwb m;
        boolean z2;
        ?? r11;
        int i3;
        hb7 hb7Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = fc7Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new y37((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new c7(this, (byte) 11));
        byte b3 = 6;
        ka1 ka1Var = new ka1(b3, context3, this);
        this.b = ka1Var;
        bc7 bc7Var = fc7Var.G;
        boolean z4 = fc7Var.b;
        hb7 hb7Var3 = fc7Var.d;
        Drawable m2 = ((ew1) bc7Var).m();
        if (((ew1) bc7Var).f == null) {
            int i4 = gyb.a;
        }
        ka1Var.P(m2);
        ka1Var.setOccupyStatusBar(false);
        ka1Var.setOutlineProvider(new lm0(this, b3));
        ka1Var.setClipToOutline(true);
        ka1Var.setElevation(bm.M(4.0f));
        lb7 lb7Var = new lb7(context3, bc7Var);
        this.c = lb7Var;
        izb.h(gyb.m8, bc7Var, lb7Var);
        tb7 tb7Var = new tb7(this);
        this.e = tb7Var;
        tb7Var.D = new dt1(this, b);
        cv cvVar = new cv(this, context3, bc7Var, (byte) 28);
        this.f = cvVar;
        vb7 vb7Var = new vb7(this, cvVar, bc7Var);
        this.h = vb7Var;
        cvVar.setItemAnimator(vb7Var);
        cvVar.setOnScrollListener(new br2(this, (byte) 27));
        cvVar.setOnItemClickListener(new wb7(this));
        js jsVar = new js(this, (byte) 5);
        this.n = jsVar;
        cvVar.setAdapter(jsVar);
        cvVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        ka7 ka7Var = new ka7(this, b);
        byte b4 = 9;
        ka7Var.O = new is1(this, b4);
        cvVar.setClipToPadding(false);
        cvVar.setLayoutManager(ka7Var);
        cvVar.i(new js1(b4));
        ka1Var.addView(cvVar);
        addView(ka1Var, l3f.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        ka1Var.addView(lb7Var, l3f.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, bc7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new qb7(this, (byte) 1));
        rm0 c = fc7Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(u4e.k(bc7Var));
        c.r(bm.M(8.0f));
        c.T.e = true;
        c.s(bm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, l3f.c(-2.0f, -2));
        if (i == 0) {
            fb7 fb7Var = hb7Var3.a;
            boolean z5 = hb7Var3.s;
            if (fb7Var != null) {
                boolean z6 = fb7Var.j;
                float f = 48.0f;
                if (!z6 || hb7Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    hb7Var = hb7Var3;
                } else {
                    LinearLayout i5 = ss9.i(context3, 1);
                    if (z4) {
                        i3 = 2131746072;
                        hb7Var2 = hb7Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        hb7Var2 = hb7Var3;
                        obj = null;
                        c8 c8Var = new c8(0, fc7Var.G, context3, true, false);
                        c8Var.k(ki6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: mb7
                            public final /* synthetic */ zb7 b;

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
                                zb7 zb7Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        zb7Var3.d0.d.d = null;
                                        zb7Var3.e.e(false);
                                        zb7Var3.g(false, false);
                                        zb7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        tb7 tb7Var2 = zb7Var3.e;
                                        fc7 fc7Var2 = zb7Var3.d0;
                                        if (zb7Var3.a(null) != null) {
                                            if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                                qwb qwbVar = tb7Var2.W;
                                                db7 a = zb7Var3.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                                hb7 hb7Var4 = fc7Var2.d;
                                                int i7 = tb7Var2.u;
                                                hb7Var4.e = i7;
                                                int i8 = tb7Var2.v;
                                                hb7Var4.f = i8;
                                                hb7Var4.d = vv1.b(i7, i8, a);
                                                fc7Var2.b();
                                                fc7Var2.a(true);
                                                break;
                                            } else {
                                                zb7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        tb7 tb7Var3 = zb7Var3.e;
                                        fc7 fc7Var3 = zb7Var3.d0;
                                        hb7 hb7Var5 = fc7Var3.d;
                                        int i9 = fc7Var3.x;
                                        boolean z7 = fc7Var3.b;
                                        if (hb7Var5.d != null && !z7) {
                                            hb7Var5.d = null;
                                            tb7Var3.e(false);
                                            zb7Var3.g(false, true);
                                            zb7Var3.l(true);
                                            break;
                                        } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i9).n4.W1.f()) {
                                            db7 a2 = zb7Var3.a(null);
                                            if (a2 != null) {
                                                if (!tb7Var3.w()) {
                                                    hb7Var5.e = 0;
                                                    int min = Math.min(oj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                    hb7Var5.f = min;
                                                    hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                                    View b6 = zb7Var3.b();
                                                    if (b6 instanceof yd2) {
                                                        tb7Var3.Z((yd2) b6, hb7Var5.e, hb7Var5.f);
                                                    }
                                                    if (!z7) {
                                                        zb7Var3.s.getSwipeBack().e(zb7Var3.J);
                                                    }
                                                    zb7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    hb7Var5.e = tb7Var3.u;
                                                    hb7Var5.f = tb7Var3.v;
                                                    qwb qwbVar2 = tb7Var3.W;
                                                    hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var3.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                                    fc7Var3.b();
                                                    fc7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            zb7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        zb7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        zb7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        zb7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        fc7 fc7Var4 = zb7Var3.d0;
                                        if (!fc7Var4.b) {
                                            rt1 rt1Var = (rt1) fc7Var4;
                                            rt1Var.a(true);
                                            gw1 gw1Var = rt1Var.I;
                                            gw1Var.F5 = null;
                                            gw1Var.D5 = null;
                                            gw1Var.x5.f(null, null, gw1Var.l6, null);
                                            gw1Var.C6();
                                            break;
                                        } else {
                                            rt1 rt1Var2 = (rt1) fc7Var4;
                                            rt1Var2.a(true);
                                            gw1 gw1Var2 = rt1Var2.I;
                                            gw1Var2.D5 = null;
                                            gw1Var2.cc(gw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        zb7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        zb7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        rt1 rt1Var3 = (rt1) zb7Var3.d0;
                                        rt1Var3.a(true);
                                        gw1 gw1Var3 = rt1Var3.I;
                                        gw1Var3.x5.d(null, gw1Var3.l6);
                                        gw1Var3.C6();
                                        break;
                                    case 10:
                                        zb7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        rt1 rt1Var4 = (rt1) zb7Var3.d0;
                                        rt1Var4.a(true);
                                        gw1 gw1Var4 = rt1Var4.I;
                                        gw1Var4.Y5 = null;
                                        ws1 ws1Var = gw1Var4.a0;
                                        if (ws1Var != null) {
                                            ws1Var.M3 = null;
                                            ws1Var.N3 = false;
                                        }
                                        hb7 hb7Var6 = gw1Var4.x5;
                                        if (hb7Var6 != null) {
                                            i6 = ((e) gw1Var4).currentAccount;
                                            db7 db7Var = gw1Var4.F5;
                                            hb7Var6.e(i6, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                        }
                                        gw1Var4.C6();
                                        break;
                                    case 12:
                                        hb7 hb7Var7 = zb7Var3.d0.d;
                                        if (hb7Var7.o) {
                                            boolean z8 = !hb7Var7.q;
                                            hb7Var7.q = z8;
                                            zb7Var3.H.a(z8, true);
                                            zb7Var3.I.a(hb7Var7.q, true);
                                            if (zb7Var3.r.e.size() > 0 && (message2 = ((db7) zb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = hb7Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (zb7Var3.r.f.size() > 0 && (message = ((db7) zb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = hb7Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            zb7Var3.i();
                                            zb7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        hb7 hb7Var8 = zb7Var3.d0.d;
                                        boolean z11 = hb7Var8.r;
                                        hb7Var8.r = !z11;
                                        zb7Var3.F.a(z11, true);
                                        if (zb7Var3.r.e.size() > 0 && (message4 = ((db7) zb7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = hb7Var8.r;
                                        }
                                        if (zb7Var3.r.f.size() > 0 && (message3 = ((db7) zb7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = hb7Var8.r;
                                        }
                                        zb7Var3.i();
                                        zb7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(c8Var, l3f.o(-1, 48));
                        l8 l8Var = new l8(context3, bc7Var);
                        izb.i(l8Var, izb.K(0.06f, gyb.y8), bc7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        i5.addView(l8Var, l3f.o(-1, 8));
                        c8 c8Var2 = new c8(0, fc7Var.G, context3, false, true);
                        i3 = 2131746072;
                        c8Var2.k(ki6.M0(2131746072, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: mb7
                            public final /* synthetic */ zb7 b;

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
                                zb7 zb7Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        zb7Var3.d0.d.d = null;
                                        zb7Var3.e.e(false);
                                        zb7Var3.g(false, false);
                                        zb7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        tb7 tb7Var2 = zb7Var3.e;
                                        fc7 fc7Var2 = zb7Var3.d0;
                                        if (zb7Var3.a(null) != null) {
                                            if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                                qwb qwbVar = tb7Var2.W;
                                                db7 a = zb7Var3.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                                hb7 hb7Var4 = fc7Var2.d;
                                                int i7 = tb7Var2.u;
                                                hb7Var4.e = i7;
                                                int i8 = tb7Var2.v;
                                                hb7Var4.f = i8;
                                                hb7Var4.d = vv1.b(i7, i8, a);
                                                fc7Var2.b();
                                                fc7Var2.a(true);
                                                break;
                                            } else {
                                                zb7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        tb7 tb7Var3 = zb7Var3.e;
                                        fc7 fc7Var3 = zb7Var3.d0;
                                        hb7 hb7Var5 = fc7Var3.d;
                                        int i9 = fc7Var3.x;
                                        boolean z72 = fc7Var3.b;
                                        if (hb7Var5.d != null && !z72) {
                                            hb7Var5.d = null;
                                            tb7Var3.e(false);
                                            zb7Var3.g(false, true);
                                            zb7Var3.l(true);
                                            break;
                                        } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i9).n4.W1.f()) {
                                            db7 a2 = zb7Var3.a(null);
                                            if (a2 != null) {
                                                if (!tb7Var3.w()) {
                                                    hb7Var5.e = 0;
                                                    int min = Math.min(oj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                    hb7Var5.f = min;
                                                    hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                                    View b6 = zb7Var3.b();
                                                    if (b6 instanceof yd2) {
                                                        tb7Var3.Z((yd2) b6, hb7Var5.e, hb7Var5.f);
                                                    }
                                                    if (!z72) {
                                                        zb7Var3.s.getSwipeBack().e(zb7Var3.J);
                                                    }
                                                    zb7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    hb7Var5.e = tb7Var3.u;
                                                    hb7Var5.f = tb7Var3.v;
                                                    qwb qwbVar2 = tb7Var3.W;
                                                    hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var3.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                                    fc7Var3.b();
                                                    fc7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            zb7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        zb7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        zb7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        zb7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        fc7 fc7Var4 = zb7Var3.d0;
                                        if (!fc7Var4.b) {
                                            rt1 rt1Var = (rt1) fc7Var4;
                                            rt1Var.a(true);
                                            gw1 gw1Var = rt1Var.I;
                                            gw1Var.F5 = null;
                                            gw1Var.D5 = null;
                                            gw1Var.x5.f(null, null, gw1Var.l6, null);
                                            gw1Var.C6();
                                            break;
                                        } else {
                                            rt1 rt1Var2 = (rt1) fc7Var4;
                                            rt1Var2.a(true);
                                            gw1 gw1Var2 = rt1Var2.I;
                                            gw1Var2.D5 = null;
                                            gw1Var2.cc(gw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        zb7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        zb7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        rt1 rt1Var3 = (rt1) zb7Var3.d0;
                                        rt1Var3.a(true);
                                        gw1 gw1Var3 = rt1Var3.I;
                                        gw1Var3.x5.d(null, gw1Var3.l6);
                                        gw1Var3.C6();
                                        break;
                                    case 10:
                                        zb7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        rt1 rt1Var4 = (rt1) zb7Var3.d0;
                                        rt1Var4.a(true);
                                        gw1 gw1Var4 = rt1Var4.I;
                                        gw1Var4.Y5 = null;
                                        ws1 ws1Var = gw1Var4.a0;
                                        if (ws1Var != null) {
                                            ws1Var.M3 = null;
                                            ws1Var.N3 = false;
                                        }
                                        hb7 hb7Var6 = gw1Var4.x5;
                                        if (hb7Var6 != null) {
                                            i6 = ((e) gw1Var4).currentAccount;
                                            db7 db7Var = gw1Var4.F5;
                                            hb7Var6.e(i6, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                        }
                                        gw1Var4.C6();
                                        break;
                                    case 12:
                                        hb7 hb7Var7 = zb7Var3.d0.d;
                                        if (hb7Var7.o) {
                                            boolean z8 = !hb7Var7.q;
                                            hb7Var7.q = z8;
                                            zb7Var3.H.a(z8, true);
                                            zb7Var3.I.a(hb7Var7.q, true);
                                            if (zb7Var3.r.e.size() > 0 && (message2 = ((db7) zb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = hb7Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (zb7Var3.r.f.size() > 0 && (message = ((db7) zb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = hb7Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            zb7Var3.i();
                                            zb7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        hb7 hb7Var8 = zb7Var3.d0.d;
                                        boolean z11 = hb7Var8.r;
                                        hb7Var8.r = !z11;
                                        zb7Var3.F.a(z11, true);
                                        if (zb7Var3.r.e.size() > 0 && (message4 = ((db7) zb7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = hb7Var8.r;
                                        }
                                        if (zb7Var3.r.f.size() > 0 && (message3 = ((db7) zb7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = hb7Var8.r;
                                        }
                                        zb7Var3.i();
                                        zb7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(c8Var2, l3f.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(i5);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i6 = i3;
                    ?? r112 = obj;
                    sb7 sb7Var = new sb7(context, 1, true, false, fc7Var.G, (byte) 0);
                    this.w = sb7Var;
                    sb7Var.k(ki6.M0(z4 ? i6 : 2131745287, r112), R.drawable.menu_select_quote, r112);
                    sb7 sb7Var2 = new sb7(context, 1, true, false, fc7Var.G, (byte) 1);
                    context3 = context;
                    this.x = sb7Var2;
                    sb7Var2.k(ki6.M0(2131752031, r112), R.drawable.menu_quote_delete, r112);
                    int i7 = gyb.C5;
                    Drawable V = gyb.V(gyb.u0(i7, bc7Var), 6, 0);
                    ezb M = izb.M(i7);
                    frameLayout.setBackground(V);
                    izb.j(frameLayout, V, r112, M, bc7Var);
                    final byte b5 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: mb7
                        public final /* synthetic */ zb7 b;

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
                            zb7 zb7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    zb7Var3.d0.d.d = null;
                                    zb7Var3.e.e(false);
                                    zb7Var3.g(false, false);
                                    zb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    tb7 tb7Var2 = zb7Var3.e;
                                    fc7 fc7Var2 = zb7Var3.d0;
                                    if (zb7Var3.a(null) != null) {
                                        if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                            qwb qwbVar = tb7Var2.W;
                                            db7 a = zb7Var3.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                            hb7 hb7Var4 = fc7Var2.d;
                                            int i72 = tb7Var2.u;
                                            hb7Var4.e = i72;
                                            int i8 = tb7Var2.v;
                                            hb7Var4.f = i8;
                                            hb7Var4.d = vv1.b(i72, i8, a);
                                            fc7Var2.b();
                                            fc7Var2.a(true);
                                            break;
                                        } else {
                                            zb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    tb7 tb7Var3 = zb7Var3.e;
                                    fc7 fc7Var3 = zb7Var3.d0;
                                    hb7 hb7Var5 = fc7Var3.d;
                                    int i9 = fc7Var3.x;
                                    boolean z72 = fc7Var3.b;
                                    if (hb7Var5.d != null && !z72) {
                                        hb7Var5.d = null;
                                        tb7Var3.e(false);
                                        zb7Var3.g(false, true);
                                        zb7Var3.l(true);
                                        break;
                                    } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i9).n4.W1.f()) {
                                        db7 a2 = zb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!tb7Var3.w()) {
                                                hb7Var5.e = 0;
                                                int min = Math.min(oj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                hb7Var5.f = min;
                                                hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                                View b6 = zb7Var3.b();
                                                if (b6 instanceof yd2) {
                                                    tb7Var3.Z((yd2) b6, hb7Var5.e, hb7Var5.f);
                                                }
                                                if (!z72) {
                                                    zb7Var3.s.getSwipeBack().e(zb7Var3.J);
                                                }
                                                zb7Var3.g(true, true);
                                                break;
                                            } else {
                                                hb7Var5.e = tb7Var3.u;
                                                hb7Var5.f = tb7Var3.v;
                                                qwb qwbVar2 = tb7Var3.W;
                                                hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var3.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                                fc7Var3.b();
                                                fc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        zb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    zb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    zb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    zb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    fc7 fc7Var4 = zb7Var3.d0;
                                    if (!fc7Var4.b) {
                                        rt1 rt1Var = (rt1) fc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) fc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    zb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    zb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) zb7Var3.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    zb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) zb7Var3.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    hb7 hb7Var6 = gw1Var4.x5;
                                    if (hb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        db7 db7Var = gw1Var4.F5;
                                        hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    hb7 hb7Var7 = zb7Var3.d0.d;
                                    if (hb7Var7.o) {
                                        boolean z8 = !hb7Var7.q;
                                        hb7Var7.q = z8;
                                        zb7Var3.H.a(z8, true);
                                        zb7Var3.I.a(hb7Var7.q, true);
                                        if (zb7Var3.r.e.size() > 0 && (message2 = ((db7) zb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = hb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (zb7Var3.r.f.size() > 0 && (message = ((db7) zb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = hb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        zb7Var3.i();
                                        zb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hb7 hb7Var8 = zb7Var3.d0.d;
                                    boolean z11 = hb7Var8.r;
                                    hb7Var8.r = !z11;
                                    zb7Var3.F.a(z11, true);
                                    if (zb7Var3.r.e.size() > 0 && (message4 = ((db7) zb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = hb7Var8.r;
                                    }
                                    if (zb7Var3.r.f.size() > 0 && (message3 = ((db7) zb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = hb7Var8.r;
                                    }
                                    zb7Var3.i();
                                    zb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(sb7Var, l3f.c(48.0f, -1));
                    frameLayout.addView(sb7Var2, l3f.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, l3f.o(-1, 48));
                    hb7Var = hb7Var2;
                    r11 = r112;
                }
                if (!hb7Var.t && !z2 && !hb7Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    c8 c8Var3 = new c8(1, fc7Var.G, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(ki6.M0(2131745893, r11), R.drawable.msg_forward_replace, r11);
                    final byte b6 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: mb7
                        public final /* synthetic */ zb7 b;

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
                            zb7 zb7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    zb7Var3.d0.d.d = null;
                                    zb7Var3.e.e(false);
                                    zb7Var3.g(false, false);
                                    zb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    tb7 tb7Var2 = zb7Var3.e;
                                    fc7 fc7Var2 = zb7Var3.d0;
                                    if (zb7Var3.a(null) != null) {
                                        if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                            qwb qwbVar = tb7Var2.W;
                                            db7 a = zb7Var3.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                            hb7 hb7Var4 = fc7Var2.d;
                                            int i72 = tb7Var2.u;
                                            hb7Var4.e = i72;
                                            int i8 = tb7Var2.v;
                                            hb7Var4.f = i8;
                                            hb7Var4.d = vv1.b(i72, i8, a);
                                            fc7Var2.b();
                                            fc7Var2.a(true);
                                            break;
                                        } else {
                                            zb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    tb7 tb7Var3 = zb7Var3.e;
                                    fc7 fc7Var3 = zb7Var3.d0;
                                    hb7 hb7Var5 = fc7Var3.d;
                                    int i9 = fc7Var3.x;
                                    boolean z72 = fc7Var3.b;
                                    if (hb7Var5.d != null && !z72) {
                                        hb7Var5.d = null;
                                        tb7Var3.e(false);
                                        zb7Var3.g(false, true);
                                        zb7Var3.l(true);
                                        break;
                                    } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i9).n4.W1.f()) {
                                        db7 a2 = zb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!tb7Var3.w()) {
                                                hb7Var5.e = 0;
                                                int min = Math.min(oj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                hb7Var5.f = min;
                                                hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                                View b62 = zb7Var3.b();
                                                if (b62 instanceof yd2) {
                                                    tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                                }
                                                if (!z72) {
                                                    zb7Var3.s.getSwipeBack().e(zb7Var3.J);
                                                }
                                                zb7Var3.g(true, true);
                                                break;
                                            } else {
                                                hb7Var5.e = tb7Var3.u;
                                                hb7Var5.f = tb7Var3.v;
                                                qwb qwbVar2 = tb7Var3.W;
                                                hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var3.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                                fc7Var3.b();
                                                fc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        zb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    zb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    zb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    zb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    fc7 fc7Var4 = zb7Var3.d0;
                                    if (!fc7Var4.b) {
                                        rt1 rt1Var = (rt1) fc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) fc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    zb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    zb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) zb7Var3.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    zb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) zb7Var3.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    hb7 hb7Var6 = gw1Var4.x5;
                                    if (hb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        db7 db7Var = gw1Var4.F5;
                                        hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    hb7 hb7Var7 = zb7Var3.d0.d;
                                    if (hb7Var7.o) {
                                        boolean z8 = !hb7Var7.q;
                                        hb7Var7.q = z8;
                                        zb7Var3.H.a(z8, true);
                                        zb7Var3.I.a(hb7Var7.q, true);
                                        if (zb7Var3.r.e.size() > 0 && (message2 = ((db7) zb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = hb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (zb7Var3.r.f.size() > 0 && (message = ((db7) zb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = hb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        zb7Var3.i();
                                        zb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hb7 hb7Var8 = zb7Var3.d0.d;
                                    boolean z11 = hb7Var8.r;
                                    hb7Var8.r = !z11;
                                    zb7Var3.F.a(z11, true);
                                    if (zb7Var3.r.e.size() > 0 && (message4 = ((db7) zb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = hb7Var8.r;
                                    }
                                    if (zb7Var3.r.f.size() > 0 && (message3 = ((db7) zb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = hb7Var8.r;
                                    }
                                    zb7Var3.i();
                                    zb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    c8 c8Var4 = new c8(1, fc7Var.G, context3, false, false);
                    this.E = c8Var4;
                    c8Var4.k(ki6.M0(2131746070, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: mb7
                        public final /* synthetic */ zb7 b;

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
                            zb7 zb7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    zb7Var3.d0.d.d = null;
                                    zb7Var3.e.e(false);
                                    zb7Var3.g(false, false);
                                    zb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    tb7 tb7Var2 = zb7Var3.e;
                                    fc7 fc7Var2 = zb7Var3.d0;
                                    if (zb7Var3.a(null) != null) {
                                        if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                            qwb qwbVar = tb7Var2.W;
                                            db7 a = zb7Var3.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                            hb7 hb7Var4 = fc7Var2.d;
                                            int i72 = tb7Var2.u;
                                            hb7Var4.e = i72;
                                            int i8 = tb7Var2.v;
                                            hb7Var4.f = i8;
                                            hb7Var4.d = vv1.b(i72, i8, a);
                                            fc7Var2.b();
                                            fc7Var2.a(true);
                                            break;
                                        } else {
                                            zb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    tb7 tb7Var3 = zb7Var3.e;
                                    fc7 fc7Var3 = zb7Var3.d0;
                                    hb7 hb7Var5 = fc7Var3.d;
                                    int i9 = fc7Var3.x;
                                    boolean z72 = fc7Var3.b;
                                    if (hb7Var5.d != null && !z72) {
                                        hb7Var5.d = null;
                                        tb7Var3.e(false);
                                        zb7Var3.g(false, true);
                                        zb7Var3.l(true);
                                        break;
                                    } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i9).n4.W1.f()) {
                                        db7 a2 = zb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!tb7Var3.w()) {
                                                hb7Var5.e = 0;
                                                int min = Math.min(oj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                hb7Var5.f = min;
                                                hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                                View b62 = zb7Var3.b();
                                                if (b62 instanceof yd2) {
                                                    tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                                }
                                                if (!z72) {
                                                    zb7Var3.s.getSwipeBack().e(zb7Var3.J);
                                                }
                                                zb7Var3.g(true, true);
                                                break;
                                            } else {
                                                hb7Var5.e = tb7Var3.u;
                                                hb7Var5.f = tb7Var3.v;
                                                qwb qwbVar2 = tb7Var3.W;
                                                hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var3.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                                fc7Var3.b();
                                                fc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        zb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    zb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    zb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    zb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    fc7 fc7Var4 = zb7Var3.d0;
                                    if (!fc7Var4.b) {
                                        rt1 rt1Var = (rt1) fc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) fc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    zb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    zb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) zb7Var3.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    zb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) zb7Var3.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    hb7 hb7Var6 = gw1Var4.x5;
                                    if (hb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        db7 db7Var = gw1Var4.F5;
                                        hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    hb7 hb7Var7 = zb7Var3.d0.d;
                                    if (hb7Var7.o) {
                                        boolean z8 = !hb7Var7.q;
                                        hb7Var7.q = z8;
                                        zb7Var3.H.a(z8, true);
                                        zb7Var3.I.a(hb7Var7.q, true);
                                        if (zb7Var3.r.e.size() > 0 && (message2 = ((db7) zb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = hb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (zb7Var3.r.f.size() > 0 && (message = ((db7) zb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = hb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        zb7Var3.i();
                                        zb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hb7 hb7Var8 = zb7Var3.d0.d;
                                    boolean z11 = hb7Var8.r;
                                    hb7Var8.r = !z11;
                                    zb7Var3.F.a(z11, true);
                                    if (zb7Var3.r.e.size() > 0 && (message4 = ((db7) zb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = hb7Var8.r;
                                    }
                                    if (zb7Var3.r.f.size() > 0 && (message3 = ((db7) zb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = hb7Var8.r;
                                    }
                                    zb7Var3.i();
                                    zb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, l3f.c(f2, -1));
                    frameLayout2.addView(c8Var3, l3f.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, l3f.o(-1, 48));
                }
                if (!z2 && !hb7Var.u) {
                    View l8Var2 = new l8(context3, bc7Var);
                    izb.i(l8Var2, izb.K(0.06f, gyb.y8), bc7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, l3f.o(-1, 8));
                }
                g(hb7Var.d != null, false);
                c8 c8Var5 = new c8(1, fc7Var.G, context3, false, false);
                c8Var5.k(ki6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b8 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: mb7
                    public final /* synthetic */ zb7 b;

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
                        zb7 zb7Var3 = this.b;
                        switch (b52) {
                            case 0:
                                zb7Var3.d0.d.d = null;
                                zb7Var3.e.e(false);
                                zb7Var3.g(false, false);
                                zb7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                tb7 tb7Var2 = zb7Var3.e;
                                fc7 fc7Var2 = zb7Var3.d0;
                                if (zb7Var3.a(null) != null) {
                                    if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                        qwb qwbVar = tb7Var2.W;
                                        db7 a = zb7Var3.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                        hb7 hb7Var4 = fc7Var2.d;
                                        int i72 = tb7Var2.u;
                                        hb7Var4.e = i72;
                                        int i8 = tb7Var2.v;
                                        hb7Var4.f = i8;
                                        hb7Var4.d = vv1.b(i72, i8, a);
                                        fc7Var2.b();
                                        fc7Var2.a(true);
                                        break;
                                    } else {
                                        zb7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                tb7 tb7Var3 = zb7Var3.e;
                                fc7 fc7Var3 = zb7Var3.d0;
                                hb7 hb7Var5 = fc7Var3.d;
                                int i9 = fc7Var3.x;
                                boolean z72 = fc7Var3.b;
                                if (hb7Var5.d != null && !z72) {
                                    hb7Var5.d = null;
                                    tb7Var3.e(false);
                                    zb7Var3.g(false, true);
                                    zb7Var3.l(true);
                                    break;
                                } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i9).n4.W1.f()) {
                                    db7 a2 = zb7Var3.a(null);
                                    if (a2 != null) {
                                        if (!tb7Var3.w()) {
                                            hb7Var5.e = 0;
                                            int min = Math.min(oj7.s1(i9).n4.W1.f(), vv1.d(a2));
                                            hb7Var5.f = min;
                                            hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                            View b62 = zb7Var3.b();
                                            if (b62 instanceof yd2) {
                                                tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                            }
                                            if (!z72) {
                                                zb7Var3.s.getSwipeBack().e(zb7Var3.J);
                                            }
                                            zb7Var3.g(true, true);
                                            break;
                                        } else {
                                            hb7Var5.e = tb7Var3.u;
                                            hb7Var5.f = tb7Var3.v;
                                            qwb qwbVar2 = tb7Var3.W;
                                            hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var3.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                            fc7Var3.b();
                                            fc7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    zb7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                zb7Var3.d0.c(false);
                                break;
                            case 4:
                                zb7Var3.d0.c(false);
                                break;
                            case 5:
                                zb7Var3.d0.a(true);
                                break;
                            case 6:
                                fc7 fc7Var4 = zb7Var3.d0;
                                if (!fc7Var4.b) {
                                    rt1 rt1Var = (rt1) fc7Var4;
                                    rt1Var.a(true);
                                    gw1 gw1Var = rt1Var.I;
                                    gw1Var.F5 = null;
                                    gw1Var.D5 = null;
                                    gw1Var.x5.f(null, null, gw1Var.l6, null);
                                    gw1Var.C6();
                                    break;
                                } else {
                                    rt1 rt1Var2 = (rt1) fc7Var4;
                                    rt1Var2.a(true);
                                    gw1 gw1Var2 = rt1Var2.I;
                                    gw1Var2.D5 = null;
                                    gw1Var2.cc(gw1Var2.F5);
                                    break;
                                }
                            case 7:
                                zb7Var3.d0.c(true);
                                break;
                            case 8:
                                zb7Var3.d0.a(true);
                                break;
                            case 9:
                                rt1 rt1Var3 = (rt1) zb7Var3.d0;
                                rt1Var3.a(true);
                                gw1 gw1Var3 = rt1Var3.I;
                                gw1Var3.x5.d(null, gw1Var3.l6);
                                gw1Var3.C6();
                                break;
                            case 10:
                                zb7Var3.d0.a(true);
                                break;
                            case 11:
                                rt1 rt1Var4 = (rt1) zb7Var3.d0;
                                rt1Var4.a(true);
                                gw1 gw1Var4 = rt1Var4.I;
                                gw1Var4.Y5 = null;
                                ws1 ws1Var = gw1Var4.a0;
                                if (ws1Var != null) {
                                    ws1Var.M3 = null;
                                    ws1Var.N3 = false;
                                }
                                hb7 hb7Var6 = gw1Var4.x5;
                                if (hb7Var6 != null) {
                                    i62 = ((e) gw1Var4).currentAccount;
                                    db7 db7Var = gw1Var4.F5;
                                    hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                }
                                gw1Var4.C6();
                                break;
                            case 12:
                                hb7 hb7Var7 = zb7Var3.d0.d;
                                if (hb7Var7.o) {
                                    boolean z8 = !hb7Var7.q;
                                    hb7Var7.q = z8;
                                    zb7Var3.H.a(z8, true);
                                    zb7Var3.I.a(hb7Var7.q, true);
                                    if (zb7Var3.r.e.size() > 0 && (message2 = ((db7) zb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = hb7Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (zb7Var3.r.f.size() > 0 && (message = ((db7) zb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = hb7Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    zb7Var3.i();
                                    zb7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                hb7 hb7Var8 = zb7Var3.d0.d;
                                boolean z11 = hb7Var8.r;
                                hb7Var8.r = !z11;
                                zb7Var3.F.a(z11, true);
                                if (zb7Var3.r.e.size() > 0 && (message4 = ((db7) zb7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = hb7Var8.r;
                                }
                                if (zb7Var3.r.f.size() > 0 && (message3 = ((db7) zb7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = hb7Var8.r;
                                }
                                zb7Var3.i();
                                zb7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, l3f.o(-1, 48));
                c8 c8Var6 = new c8(1, fc7Var.G, context, false, true);
                c8Var6.k(ki6.M0(z4 ? 2131751319 : 2131751318, r11), R.drawable.msg_delete, r11);
                int i8 = gyb.k7;
                int i9 = gyb.j7;
                c8Var6.c(i8, i9);
                c8Var6.i(0.12f, i9);
                final byte b9 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: mb7
                    public final /* synthetic */ zb7 b;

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
                        zb7 zb7Var3 = this.b;
                        switch (b52) {
                            case 0:
                                zb7Var3.d0.d.d = null;
                                zb7Var3.e.e(false);
                                zb7Var3.g(false, false);
                                zb7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                tb7 tb7Var2 = zb7Var3.e;
                                fc7 fc7Var2 = zb7Var3.d0;
                                if (zb7Var3.a(null) != null) {
                                    if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                        qwb qwbVar = tb7Var2.W;
                                        db7 a = zb7Var3.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                        hb7 hb7Var4 = fc7Var2.d;
                                        int i72 = tb7Var2.u;
                                        hb7Var4.e = i72;
                                        int i82 = tb7Var2.v;
                                        hb7Var4.f = i82;
                                        hb7Var4.d = vv1.b(i72, i82, a);
                                        fc7Var2.b();
                                        fc7Var2.a(true);
                                        break;
                                    } else {
                                        zb7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                tb7 tb7Var3 = zb7Var3.e;
                                fc7 fc7Var3 = zb7Var3.d0;
                                hb7 hb7Var5 = fc7Var3.d;
                                int i92 = fc7Var3.x;
                                boolean z72 = fc7Var3.b;
                                if (hb7Var5.d != null && !z72) {
                                    hb7Var5.d = null;
                                    tb7Var3.e(false);
                                    zb7Var3.g(false, true);
                                    zb7Var3.l(true);
                                    break;
                                } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i92).n4.W1.f()) {
                                    db7 a2 = zb7Var3.a(null);
                                    if (a2 != null) {
                                        if (!tb7Var3.w()) {
                                            hb7Var5.e = 0;
                                            int min = Math.min(oj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                            hb7Var5.f = min;
                                            hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                            View b62 = zb7Var3.b();
                                            if (b62 instanceof yd2) {
                                                tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                            }
                                            if (!z72) {
                                                zb7Var3.s.getSwipeBack().e(zb7Var3.J);
                                            }
                                            zb7Var3.g(true, true);
                                            break;
                                        } else {
                                            hb7Var5.e = tb7Var3.u;
                                            hb7Var5.f = tb7Var3.v;
                                            qwb qwbVar2 = tb7Var3.W;
                                            hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var3.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                            fc7Var3.b();
                                            fc7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    zb7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                zb7Var3.d0.c(false);
                                break;
                            case 4:
                                zb7Var3.d0.c(false);
                                break;
                            case 5:
                                zb7Var3.d0.a(true);
                                break;
                            case 6:
                                fc7 fc7Var4 = zb7Var3.d0;
                                if (!fc7Var4.b) {
                                    rt1 rt1Var = (rt1) fc7Var4;
                                    rt1Var.a(true);
                                    gw1 gw1Var = rt1Var.I;
                                    gw1Var.F5 = null;
                                    gw1Var.D5 = null;
                                    gw1Var.x5.f(null, null, gw1Var.l6, null);
                                    gw1Var.C6();
                                    break;
                                } else {
                                    rt1 rt1Var2 = (rt1) fc7Var4;
                                    rt1Var2.a(true);
                                    gw1 gw1Var2 = rt1Var2.I;
                                    gw1Var2.D5 = null;
                                    gw1Var2.cc(gw1Var2.F5);
                                    break;
                                }
                            case 7:
                                zb7Var3.d0.c(true);
                                break;
                            case 8:
                                zb7Var3.d0.a(true);
                                break;
                            case 9:
                                rt1 rt1Var3 = (rt1) zb7Var3.d0;
                                rt1Var3.a(true);
                                gw1 gw1Var3 = rt1Var3.I;
                                gw1Var3.x5.d(null, gw1Var3.l6);
                                gw1Var3.C6();
                                break;
                            case 10:
                                zb7Var3.d0.a(true);
                                break;
                            case 11:
                                rt1 rt1Var4 = (rt1) zb7Var3.d0;
                                rt1Var4.a(true);
                                gw1 gw1Var4 = rt1Var4.I;
                                gw1Var4.Y5 = null;
                                ws1 ws1Var = gw1Var4.a0;
                                if (ws1Var != null) {
                                    ws1Var.M3 = null;
                                    ws1Var.N3 = false;
                                }
                                hb7 hb7Var6 = gw1Var4.x5;
                                if (hb7Var6 != null) {
                                    i62 = ((e) gw1Var4).currentAccount;
                                    db7 db7Var = gw1Var4.F5;
                                    hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                }
                                gw1Var4.C6();
                                break;
                            case 12:
                                hb7 hb7Var7 = zb7Var3.d0.d;
                                if (hb7Var7.o) {
                                    boolean z8 = !hb7Var7.q;
                                    hb7Var7.q = z8;
                                    zb7Var3.H.a(z8, true);
                                    zb7Var3.I.a(hb7Var7.q, true);
                                    if (zb7Var3.r.e.size() > 0 && (message2 = ((db7) zb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = hb7Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (zb7Var3.r.f.size() > 0 && (message = ((db7) zb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = hb7Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    zb7Var3.i();
                                    zb7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                hb7 hb7Var8 = zb7Var3.d0.d;
                                boolean z11 = hb7Var8.r;
                                hb7Var8.r = !z11;
                                zb7Var3.F.a(z11, true);
                                if (zb7Var3.r.e.size() > 0 && (message4 = ((db7) zb7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = hb7Var8.r;
                                }
                                if (zb7Var3.r.f.size() > 0 && (message3 = ((db7) zb7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = hb7Var8.r;
                                }
                                zb7Var3.i();
                                zb7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, l3f.o(-1, 48));
                context2 = context;
                zb7Var2 = this;
                viewOutlineProvider = r11;
                i2 = zb7Var2.a;
                if (i2 == 1) {
                    zb7Var2.r = hb7Var.b;
                } else if (i2 == 0) {
                    zb7Var2.r = hb7Var.a;
                } else if (i2 == 2) {
                    zb7Var2.r = hb7Var.c;
                }
                m = zb7Var2.e.m(context2);
                zb7Var2.d = m;
                m.setElevation(bm.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                zb7Var2.addView(m, l3f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
                zb7Var2.e.Q(zb7Var2.f);
            }
        }
        hb7Var = hb7Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || hb7Var.b == null) {
            final zb7 zb7Var3 = this;
            zb7Var = zb7Var3;
            if (i == 2) {
                zb7Var = zb7Var3;
                if (hb7Var.c != null) {
                    ec7 ec7Var3 = new ec7(context, R.raw.position_below, ki6.M0(2131748645, null), R.raw.position_above, ki6.M0(2131748641, null), fc7Var.G);
                    zb7Var3.F = ec7Var3;
                    ec7Var3.a(!hb7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(ec7Var3, l3f.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    zb7Var3.G = frameLayout3;
                    int i10 = gyb.C5;
                    zv9 V2 = gyb.V(gyb.u0(i10, bc7Var), 0, 0);
                    ezb M2 = izb.M(i10);
                    frameLayout3.setBackground(V2);
                    izb.j(frameLayout3, V2, null, M2, bc7Var);
                    ec7 ec7Var4 = new ec7(context, R.raw.media_shrink, ki6.M0(2131748617, null), R.raw.media_enlarge, ki6.M0(2131748616, null), fc7Var.G);
                    zb7Var3.H = ec7Var4;
                    ec7Var4.setBackground(null);
                    ec7Var4.setVisibility(hb7Var.p ? 4 : 0);
                    frameLayout3.addView(ec7Var4, l3f.o(-1, 48));
                    ec7 ec7Var5 = new ec7(context, R.raw.media_shrink, ki6.M0(2131748603, null), R.raw.media_enlarge, ki6.M0(2131748602, null), fc7Var.G);
                    zb7Var3.I = ec7Var5;
                    ec7Var5.setBackground(null);
                    ec7Var5.setVisibility(!hb7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(hb7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(ec7Var5, l3f.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, l3f.o(-1, 48));
                    frameLayout3.setVisibility((!hb7Var.n || hb7Var.o) ? 0 : 8);
                    ec7Var4.a(hb7Var.q, false);
                    ec7Var5.a(hb7Var.q, false);
                    View l8Var3 = new l8(context, bc7Var);
                    izb.i(l8Var3, izb.K(0.06f, gyb.y8), bc7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, l3f.o(-1, 8));
                    c8 c8Var7 = new c8(1, fc7Var.G, context, false, false);
                    c8Var7.k(ki6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b10 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(zb7Var3) { // from class: mb7
                        public final /* synthetic */ zb7 b;

                        {
                            this.b = zb7Var3;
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
                            zb7 zb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    zb7Var32.d0.d.d = null;
                                    zb7Var32.e.e(false);
                                    zb7Var32.g(false, false);
                                    zb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    tb7 tb7Var2 = zb7Var32.e;
                                    fc7 fc7Var2 = zb7Var32.d0;
                                    if (zb7Var32.a(null) != null) {
                                        if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                            qwb qwbVar = tb7Var2.W;
                                            db7 a = zb7Var32.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                            hb7 hb7Var4 = fc7Var2.d;
                                            int i72 = tb7Var2.u;
                                            hb7Var4.e = i72;
                                            int i82 = tb7Var2.v;
                                            hb7Var4.f = i82;
                                            hb7Var4.d = vv1.b(i72, i82, a);
                                            fc7Var2.b();
                                            fc7Var2.a(true);
                                            break;
                                        } else {
                                            zb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    tb7 tb7Var3 = zb7Var32.e;
                                    fc7 fc7Var3 = zb7Var32.d0;
                                    hb7 hb7Var5 = fc7Var3.d;
                                    int i92 = fc7Var3.x;
                                    boolean z72 = fc7Var3.b;
                                    if (hb7Var5.d != null && !z72) {
                                        hb7Var5.d = null;
                                        tb7Var3.e(false);
                                        zb7Var32.g(false, true);
                                        zb7Var32.l(true);
                                        break;
                                    } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i92).n4.W1.f()) {
                                        db7 a2 = zb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!tb7Var3.w()) {
                                                hb7Var5.e = 0;
                                                int min = Math.min(oj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                hb7Var5.f = min;
                                                hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                                View b62 = zb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                                }
                                                if (!z72) {
                                                    zb7Var32.s.getSwipeBack().e(zb7Var32.J);
                                                }
                                                zb7Var32.g(true, true);
                                                break;
                                            } else {
                                                hb7Var5.e = tb7Var3.u;
                                                hb7Var5.f = tb7Var3.v;
                                                qwb qwbVar2 = tb7Var3.W;
                                                hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var32.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                                fc7Var3.b();
                                                fc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        zb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    zb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    zb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    fc7 fc7Var4 = zb7Var32.d0;
                                    if (!fc7Var4.b) {
                                        rt1 rt1Var = (rt1) fc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) fc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    zb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) zb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) zb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    hb7 hb7Var6 = gw1Var4.x5;
                                    if (hb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        db7 db7Var = gw1Var4.F5;
                                        hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    hb7 hb7Var7 = zb7Var32.d0.d;
                                    if (hb7Var7.o) {
                                        boolean z8 = !hb7Var7.q;
                                        hb7Var7.q = z8;
                                        zb7Var32.H.a(z8, true);
                                        zb7Var32.I.a(hb7Var7.q, true);
                                        if (zb7Var32.r.e.size() > 0 && (message2 = ((db7) zb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = hb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (zb7Var32.r.f.size() > 0 && (message = ((db7) zb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = hb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        zb7Var32.i();
                                        zb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hb7 hb7Var8 = zb7Var32.d0.d;
                                    boolean z11 = hb7Var8.r;
                                    hb7Var8.r = !z11;
                                    zb7Var32.F.a(z11, true);
                                    if (zb7Var32.r.e.size() > 0 && (message4 = ((db7) zb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = hb7Var8.r;
                                    }
                                    if (zb7Var32.r.f.size() > 0 && (message3 = ((db7) zb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = hb7Var8.r;
                                    }
                                    zb7Var32.i();
                                    zb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, l3f.o(-1, 48));
                    c8 c8Var8 = new c8(1, fc7Var.G, context, false, true);
                    context2 = context;
                    c8Var8.k(ki6.M0(2131751320, null), R.drawable.msg_delete, null);
                    int i11 = gyb.k7;
                    int i12 = gyb.j7;
                    c8Var8.c(i11, i12);
                    final byte b11 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(zb7Var3) { // from class: mb7
                        public final /* synthetic */ zb7 b;

                        {
                            this.b = zb7Var3;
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
                            zb7 zb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    zb7Var32.d0.d.d = null;
                                    zb7Var32.e.e(false);
                                    zb7Var32.g(false, false);
                                    zb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    tb7 tb7Var2 = zb7Var32.e;
                                    fc7 fc7Var2 = zb7Var32.d0;
                                    if (zb7Var32.a(null) != null) {
                                        if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                            qwb qwbVar = tb7Var2.W;
                                            db7 a = zb7Var32.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                            hb7 hb7Var4 = fc7Var2.d;
                                            int i72 = tb7Var2.u;
                                            hb7Var4.e = i72;
                                            int i82 = tb7Var2.v;
                                            hb7Var4.f = i82;
                                            hb7Var4.d = vv1.b(i72, i82, a);
                                            fc7Var2.b();
                                            fc7Var2.a(true);
                                            break;
                                        } else {
                                            zb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    tb7 tb7Var3 = zb7Var32.e;
                                    fc7 fc7Var3 = zb7Var32.d0;
                                    hb7 hb7Var5 = fc7Var3.d;
                                    int i92 = fc7Var3.x;
                                    boolean z72 = fc7Var3.b;
                                    if (hb7Var5.d != null && !z72) {
                                        hb7Var5.d = null;
                                        tb7Var3.e(false);
                                        zb7Var32.g(false, true);
                                        zb7Var32.l(true);
                                        break;
                                    } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i92).n4.W1.f()) {
                                        db7 a2 = zb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!tb7Var3.w()) {
                                                hb7Var5.e = 0;
                                                int min = Math.min(oj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                hb7Var5.f = min;
                                                hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                                View b62 = zb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                                }
                                                if (!z72) {
                                                    zb7Var32.s.getSwipeBack().e(zb7Var32.J);
                                                }
                                                zb7Var32.g(true, true);
                                                break;
                                            } else {
                                                hb7Var5.e = tb7Var3.u;
                                                hb7Var5.f = tb7Var3.v;
                                                qwb qwbVar2 = tb7Var3.W;
                                                hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var32.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                                fc7Var3.b();
                                                fc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        zb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    zb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    zb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    fc7 fc7Var4 = zb7Var32.d0;
                                    if (!fc7Var4.b) {
                                        rt1 rt1Var = (rt1) fc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) fc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    zb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) zb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) zb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    hb7 hb7Var6 = gw1Var4.x5;
                                    if (hb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        db7 db7Var = gw1Var4.F5;
                                        hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    hb7 hb7Var7 = zb7Var32.d0.d;
                                    if (hb7Var7.o) {
                                        boolean z8 = !hb7Var7.q;
                                        hb7Var7.q = z8;
                                        zb7Var32.H.a(z8, true);
                                        zb7Var32.I.a(hb7Var7.q, true);
                                        if (zb7Var32.r.e.size() > 0 && (message2 = ((db7) zb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = hb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (zb7Var32.r.f.size() > 0 && (message = ((db7) zb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = hb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        zb7Var32.i();
                                        zb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hb7 hb7Var8 = zb7Var32.d0.d;
                                    boolean z11 = hb7Var8.r;
                                    hb7Var8.r = !z11;
                                    zb7Var32.F.a(z11, true);
                                    if (zb7Var32.r.e.size() > 0 && (message4 = ((db7) zb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = hb7Var8.r;
                                    }
                                    if (zb7Var32.r.f.size() > 0 && (message3 = ((db7) zb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = hb7Var8.r;
                                    }
                                    zb7Var32.i();
                                    zb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i12);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, l3f.o(-1, 48));
                    final byte b12 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(zb7Var3) { // from class: mb7
                        public final /* synthetic */ zb7 b;

                        {
                            this.b = zb7Var3;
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
                            zb7 zb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    zb7Var32.d0.d.d = null;
                                    zb7Var32.e.e(false);
                                    zb7Var32.g(false, false);
                                    zb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    tb7 tb7Var2 = zb7Var32.e;
                                    fc7 fc7Var2 = zb7Var32.d0;
                                    if (zb7Var32.a(null) != null) {
                                        if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                            qwb qwbVar = tb7Var2.W;
                                            db7 a = zb7Var32.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                            hb7 hb7Var4 = fc7Var2.d;
                                            int i72 = tb7Var2.u;
                                            hb7Var4.e = i72;
                                            int i82 = tb7Var2.v;
                                            hb7Var4.f = i82;
                                            hb7Var4.d = vv1.b(i72, i82, a);
                                            fc7Var2.b();
                                            fc7Var2.a(true);
                                            break;
                                        } else {
                                            zb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    tb7 tb7Var3 = zb7Var32.e;
                                    fc7 fc7Var3 = zb7Var32.d0;
                                    hb7 hb7Var5 = fc7Var3.d;
                                    int i92 = fc7Var3.x;
                                    boolean z72 = fc7Var3.b;
                                    if (hb7Var5.d != null && !z72) {
                                        hb7Var5.d = null;
                                        tb7Var3.e(false);
                                        zb7Var32.g(false, true);
                                        zb7Var32.l(true);
                                        break;
                                    } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i92).n4.W1.f()) {
                                        db7 a2 = zb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!tb7Var3.w()) {
                                                hb7Var5.e = 0;
                                                int min = Math.min(oj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                hb7Var5.f = min;
                                                hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                                View b62 = zb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                                }
                                                if (!z72) {
                                                    zb7Var32.s.getSwipeBack().e(zb7Var32.J);
                                                }
                                                zb7Var32.g(true, true);
                                                break;
                                            } else {
                                                hb7Var5.e = tb7Var3.u;
                                                hb7Var5.f = tb7Var3.v;
                                                qwb qwbVar2 = tb7Var3.W;
                                                hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var32.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                                fc7Var3.b();
                                                fc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        zb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    zb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    zb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    fc7 fc7Var4 = zb7Var32.d0;
                                    if (!fc7Var4.b) {
                                        rt1 rt1Var = (rt1) fc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) fc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    zb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) zb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) zb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    hb7 hb7Var6 = gw1Var4.x5;
                                    if (hb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        db7 db7Var = gw1Var4.F5;
                                        hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    hb7 hb7Var7 = zb7Var32.d0.d;
                                    if (hb7Var7.o) {
                                        boolean z8 = !hb7Var7.q;
                                        hb7Var7.q = z8;
                                        zb7Var32.H.a(z8, true);
                                        zb7Var32.I.a(hb7Var7.q, true);
                                        if (zb7Var32.r.e.size() > 0 && (message2 = ((db7) zb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = hb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (zb7Var32.r.f.size() > 0 && (message = ((db7) zb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = hb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        zb7Var32.i();
                                        zb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hb7 hb7Var8 = zb7Var32.d0.d;
                                    boolean z11 = hb7Var8.r;
                                    hb7Var8.r = !z11;
                                    zb7Var32.F.a(z11, true);
                                    if (zb7Var32.r.e.size() > 0 && (message4 = ((db7) zb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = hb7Var8.r;
                                    }
                                    if (zb7Var32.r.f.size() > 0 && (message3 = ((db7) zb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = hb7Var8.r;
                                    }
                                    zb7Var32.i();
                                    zb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b13 = 13;
                    ec7Var3.setOnClickListener(new View.OnClickListener(zb7Var3) { // from class: mb7
                        public final /* synthetic */ zb7 b;

                        {
                            this.b = zb7Var3;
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
                            zb7 zb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    zb7Var32.d0.d.d = null;
                                    zb7Var32.e.e(false);
                                    zb7Var32.g(false, false);
                                    zb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    tb7 tb7Var2 = zb7Var32.e;
                                    fc7 fc7Var2 = zb7Var32.d0;
                                    if (zb7Var32.a(null) != null) {
                                        if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                            qwb qwbVar = tb7Var2.W;
                                            db7 a = zb7Var32.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                            hb7 hb7Var4 = fc7Var2.d;
                                            int i72 = tb7Var2.u;
                                            hb7Var4.e = i72;
                                            int i82 = tb7Var2.v;
                                            hb7Var4.f = i82;
                                            hb7Var4.d = vv1.b(i72, i82, a);
                                            fc7Var2.b();
                                            fc7Var2.a(true);
                                            break;
                                        } else {
                                            zb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    tb7 tb7Var3 = zb7Var32.e;
                                    fc7 fc7Var3 = zb7Var32.d0;
                                    hb7 hb7Var5 = fc7Var3.d;
                                    int i92 = fc7Var3.x;
                                    boolean z72 = fc7Var3.b;
                                    if (hb7Var5.d != null && !z72) {
                                        hb7Var5.d = null;
                                        tb7Var3.e(false);
                                        zb7Var32.g(false, true);
                                        zb7Var32.l(true);
                                        break;
                                    } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i92).n4.W1.f()) {
                                        db7 a2 = zb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!tb7Var3.w()) {
                                                hb7Var5.e = 0;
                                                int min = Math.min(oj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                hb7Var5.f = min;
                                                hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                                View b62 = zb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                                }
                                                if (!z72) {
                                                    zb7Var32.s.getSwipeBack().e(zb7Var32.J);
                                                }
                                                zb7Var32.g(true, true);
                                                break;
                                            } else {
                                                hb7Var5.e = tb7Var3.u;
                                                hb7Var5.f = tb7Var3.v;
                                                qwb qwbVar2 = tb7Var3.W;
                                                hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var32.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                                fc7Var3.b();
                                                fc7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        zb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    zb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    zb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    fc7 fc7Var4 = zb7Var32.d0;
                                    if (!fc7Var4.b) {
                                        rt1 rt1Var = (rt1) fc7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) fc7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    zb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) zb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    zb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) zb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    hb7 hb7Var6 = gw1Var4.x5;
                                    if (hb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        db7 db7Var = gw1Var4.F5;
                                        hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    hb7 hb7Var7 = zb7Var32.d0.d;
                                    if (hb7Var7.o) {
                                        boolean z8 = !hb7Var7.q;
                                        hb7Var7.q = z8;
                                        zb7Var32.H.a(z8, true);
                                        zb7Var32.I.a(hb7Var7.q, true);
                                        if (zb7Var32.r.e.size() > 0 && (message2 = ((db7) zb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = hb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (zb7Var32.r.f.size() > 0 && (message = ((db7) zb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = hb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        zb7Var32.i();
                                        zb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hb7 hb7Var8 = zb7Var32.d0.d;
                                    boolean z11 = hb7Var8.r;
                                    hb7Var8.r = !z11;
                                    zb7Var32.F.a(z11, true);
                                    if (zb7Var32.r.e.size() > 0 && (message4 = ((db7) zb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = hb7Var8.r;
                                    }
                                    if (zb7Var32.r.f.size() > 0 && (message3 = ((db7) zb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = hb7Var8.r;
                                    }
                                    zb7Var32.i();
                                    zb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    zb7Var2 = zb7Var3;
                    i2 = zb7Var2.a;
                    if (i2 == 1) {
                    }
                    m = zb7Var2.e.m(context2);
                    zb7Var2.d = m;
                    m.setElevation(bm.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    zb7Var2.addView(m, l3f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
                    zb7Var2.e.Q(zb7Var2.f);
                }
            }
        } else {
            if (!ilc.h(fc7Var.x).p()) {
                for (int i13 = 0; i13 < hb7Var.b.e.size(); i13++) {
                    if (((db7) hb7Var.b.e.get(i13)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            ec7 ec7Var6 = new ec7(context, R.raw.name_hide, ki6.M0(hb7Var.j ? 2131744966 : 2131744965, null), R.raw.name_show, ki6.M0(hb7Var.j ? 2131749030 : 2131749029, null), fc7Var.G);
            this.s.a(ec7Var6, l3f.o(-1, 48));
            if (hb7Var.g) {
                ec7Var = ec7Var6;
                ec7 ec7Var7 = new ec7(context, R.raw.caption_hide, ki6.M0(2131744978, null), R.raw.caption_show, ki6.M0(2131749042, null), fc7Var.G);
                ec7Var7.a(hb7Var.l, false);
                this.s.a(ec7Var7, l3f.o(-1, 48));
                ec7Var2 = ec7Var7;
            } else {
                ec7Var = ec7Var6;
                ec7Var2 = null;
            }
            c8 c8Var9 = new c8(0, fc7Var.G, context, true, false);
            final byte b14 = 7;
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: mb7
                public final /* synthetic */ zb7 b;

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
                    zb7 zb7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            zb7Var32.d0.d.d = null;
                            zb7Var32.e.e(false);
                            zb7Var32.g(false, false);
                            zb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            tb7 tb7Var2 = zb7Var32.e;
                            fc7 fc7Var2 = zb7Var32.d0;
                            if (zb7Var32.a(null) != null) {
                                if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                    qwb qwbVar = tb7Var2.W;
                                    db7 a = zb7Var32.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                    hb7 hb7Var4 = fc7Var2.d;
                                    int i72 = tb7Var2.u;
                                    hb7Var4.e = i72;
                                    int i82 = tb7Var2.v;
                                    hb7Var4.f = i82;
                                    hb7Var4.d = vv1.b(i72, i82, a);
                                    fc7Var2.b();
                                    fc7Var2.a(true);
                                    break;
                                } else {
                                    zb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            tb7 tb7Var3 = zb7Var32.e;
                            fc7 fc7Var3 = zb7Var32.d0;
                            hb7 hb7Var5 = fc7Var3.d;
                            int i92 = fc7Var3.x;
                            boolean z72 = fc7Var3.b;
                            if (hb7Var5.d != null && !z72) {
                                hb7Var5.d = null;
                                tb7Var3.e(false);
                                zb7Var32.g(false, true);
                                zb7Var32.l(true);
                                break;
                            } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i92).n4.W1.f()) {
                                db7 a2 = zb7Var32.a(null);
                                if (a2 != null) {
                                    if (!tb7Var3.w()) {
                                        hb7Var5.e = 0;
                                        int min = Math.min(oj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                        hb7Var5.f = min;
                                        hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                        View b62 = zb7Var32.b();
                                        if (b62 instanceof yd2) {
                                            tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                        }
                                        if (!z72) {
                                            zb7Var32.s.getSwipeBack().e(zb7Var32.J);
                                        }
                                        zb7Var32.g(true, true);
                                        break;
                                    } else {
                                        hb7Var5.e = tb7Var3.u;
                                        hb7Var5.f = tb7Var3.v;
                                        qwb qwbVar2 = tb7Var3.W;
                                        hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var32.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                        fc7Var3.b();
                                        fc7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                zb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            zb7Var32.d0.c(false);
                            break;
                        case 4:
                            zb7Var32.d0.c(false);
                            break;
                        case 5:
                            zb7Var32.d0.a(true);
                            break;
                        case 6:
                            fc7 fc7Var4 = zb7Var32.d0;
                            if (!fc7Var4.b) {
                                rt1 rt1Var = (rt1) fc7Var4;
                                rt1Var.a(true);
                                gw1 gw1Var = rt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.C6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) fc7Var4;
                                rt1Var2.a(true);
                                gw1 gw1Var2 = rt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.cc(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            zb7Var32.d0.c(true);
                            break;
                        case 8:
                            zb7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) zb7Var32.d0;
                            rt1Var3.a(true);
                            gw1 gw1Var3 = rt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.C6();
                            break;
                        case 10:
                            zb7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) zb7Var32.d0;
                            rt1Var4.a(true);
                            gw1 gw1Var4 = rt1Var4.I;
                            gw1Var4.Y5 = null;
                            ws1 ws1Var = gw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            hb7 hb7Var6 = gw1Var4.x5;
                            if (hb7Var6 != null) {
                                i62 = ((e) gw1Var4).currentAccount;
                                db7 db7Var = gw1Var4.F5;
                                hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.C6();
                            break;
                        case 12:
                            hb7 hb7Var7 = zb7Var32.d0.d;
                            if (hb7Var7.o) {
                                boolean z8 = !hb7Var7.q;
                                hb7Var7.q = z8;
                                zb7Var32.H.a(z8, true);
                                zb7Var32.I.a(hb7Var7.q, true);
                                if (zb7Var32.r.e.size() > 0 && (message2 = ((db7) zb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = hb7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (zb7Var32.r.f.size() > 0 && (message = ((db7) zb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = hb7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                zb7Var32.i();
                                zb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            hb7 hb7Var8 = zb7Var32.d0.d;
                            boolean z11 = hb7Var8.r;
                            hb7Var8.r = !z11;
                            zb7Var32.F.a(z11, true);
                            if (zb7Var32.r.e.size() > 0 && (message4 = ((db7) zb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = hb7Var8.r;
                            }
                            if (zb7Var32.r.f.size() > 0 && (message3 = ((db7) zb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = hb7Var8.r;
                            }
                            zb7Var32.i();
                            zb7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var9.k(ki6.M0(2131752507, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, l3f.o(-1, 48));
            l8 l8Var4 = new l8(context, bc7Var);
            izb.i(l8Var4, izb.K(0.06f, gyb.y8), bc7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b15 = 8;
            this.s.a(l8Var4, l3f.o(-1, 8));
            c8 c8Var10 = new c8(1, fc7Var.G, context, false, false);
            c8Var10.k(ki6.M0(2131754203, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: mb7
                public final /* synthetic */ zb7 b;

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
                    zb7 zb7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            zb7Var32.d0.d.d = null;
                            zb7Var32.e.e(false);
                            zb7Var32.g(false, false);
                            zb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            tb7 tb7Var2 = zb7Var32.e;
                            fc7 fc7Var2 = zb7Var32.d0;
                            if (zb7Var32.a(null) != null) {
                                if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                    qwb qwbVar = tb7Var2.W;
                                    db7 a = zb7Var32.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                    hb7 hb7Var4 = fc7Var2.d;
                                    int i72 = tb7Var2.u;
                                    hb7Var4.e = i72;
                                    int i82 = tb7Var2.v;
                                    hb7Var4.f = i82;
                                    hb7Var4.d = vv1.b(i72, i82, a);
                                    fc7Var2.b();
                                    fc7Var2.a(true);
                                    break;
                                } else {
                                    zb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            tb7 tb7Var3 = zb7Var32.e;
                            fc7 fc7Var3 = zb7Var32.d0;
                            hb7 hb7Var5 = fc7Var3.d;
                            int i92 = fc7Var3.x;
                            boolean z72 = fc7Var3.b;
                            if (hb7Var5.d != null && !z72) {
                                hb7Var5.d = null;
                                tb7Var3.e(false);
                                zb7Var32.g(false, true);
                                zb7Var32.l(true);
                                break;
                            } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i92).n4.W1.f()) {
                                db7 a2 = zb7Var32.a(null);
                                if (a2 != null) {
                                    if (!tb7Var3.w()) {
                                        hb7Var5.e = 0;
                                        int min = Math.min(oj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                        hb7Var5.f = min;
                                        hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                        View b62 = zb7Var32.b();
                                        if (b62 instanceof yd2) {
                                            tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                        }
                                        if (!z72) {
                                            zb7Var32.s.getSwipeBack().e(zb7Var32.J);
                                        }
                                        zb7Var32.g(true, true);
                                        break;
                                    } else {
                                        hb7Var5.e = tb7Var3.u;
                                        hb7Var5.f = tb7Var3.v;
                                        qwb qwbVar2 = tb7Var3.W;
                                        hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var32.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                        fc7Var3.b();
                                        fc7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                zb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            zb7Var32.d0.c(false);
                            break;
                        case 4:
                            zb7Var32.d0.c(false);
                            break;
                        case 5:
                            zb7Var32.d0.a(true);
                            break;
                        case 6:
                            fc7 fc7Var4 = zb7Var32.d0;
                            if (!fc7Var4.b) {
                                rt1 rt1Var = (rt1) fc7Var4;
                                rt1Var.a(true);
                                gw1 gw1Var = rt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.C6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) fc7Var4;
                                rt1Var2.a(true);
                                gw1 gw1Var2 = rt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.cc(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            zb7Var32.d0.c(true);
                            break;
                        case 8:
                            zb7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) zb7Var32.d0;
                            rt1Var3.a(true);
                            gw1 gw1Var3 = rt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.C6();
                            break;
                        case 10:
                            zb7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) zb7Var32.d0;
                            rt1Var4.a(true);
                            gw1 gw1Var4 = rt1Var4.I;
                            gw1Var4.Y5 = null;
                            ws1 ws1Var = gw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            hb7 hb7Var6 = gw1Var4.x5;
                            if (hb7Var6 != null) {
                                i62 = ((e) gw1Var4).currentAccount;
                                db7 db7Var = gw1Var4.F5;
                                hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.C6();
                            break;
                        case 12:
                            hb7 hb7Var7 = zb7Var32.d0.d;
                            if (hb7Var7.o) {
                                boolean z8 = !hb7Var7.q;
                                hb7Var7.q = z8;
                                zb7Var32.H.a(z8, true);
                                zb7Var32.I.a(hb7Var7.q, true);
                                if (zb7Var32.r.e.size() > 0 && (message2 = ((db7) zb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = hb7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (zb7Var32.r.f.size() > 0 && (message = ((db7) zb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = hb7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                zb7Var32.i();
                                zb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            hb7 hb7Var8 = zb7Var32.d0.d;
                            boolean z11 = hb7Var8.r;
                            hb7Var8.r = !z11;
                            zb7Var32.F.a(z11, true);
                            if (zb7Var32.r.e.size() > 0 && (message4 = ((db7) zb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = hb7Var8.r;
                            }
                            if (zb7Var32.r.f.size() > 0 && (message3 = ((db7) zb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = hb7Var8.r;
                            }
                            zb7Var32.i();
                            zb7Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, l3f.o(-1, 48));
            c8 c8Var11 = new c8(1, fc7Var.G, context, false, true);
            c8Var11.k(ki6.M0(2131751321, null), R.drawable.msg_delete, null);
            int i14 = gyb.k7;
            int i15 = gyb.j7;
            c8Var11.c(i14, i15);
            final byte b16 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: mb7
                public final /* synthetic */ zb7 b;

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
                    zb7 zb7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            zb7Var32.d0.d.d = null;
                            zb7Var32.e.e(false);
                            zb7Var32.g(false, false);
                            zb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            tb7 tb7Var2 = zb7Var32.e;
                            fc7 fc7Var2 = zb7Var32.d0;
                            if (zb7Var32.a(null) != null) {
                                if (tb7Var2.v - tb7Var2.u <= oj7.s1(fc7Var2.x).n4.W1.f()) {
                                    qwb qwbVar = tb7Var2.W;
                                    db7 a = zb7Var32.a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                                    hb7 hb7Var4 = fc7Var2.d;
                                    int i72 = tb7Var2.u;
                                    hb7Var4.e = i72;
                                    int i82 = tb7Var2.v;
                                    hb7Var4.f = i82;
                                    hb7Var4.d = vv1.b(i72, i82, a);
                                    fc7Var2.b();
                                    fc7Var2.a(true);
                                    break;
                                } else {
                                    zb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            tb7 tb7Var3 = zb7Var32.e;
                            fc7 fc7Var3 = zb7Var32.d0;
                            hb7 hb7Var5 = fc7Var3.d;
                            int i92 = fc7Var3.x;
                            boolean z72 = fc7Var3.b;
                            if (hb7Var5.d != null && !z72) {
                                hb7Var5.d = null;
                                tb7Var3.e(false);
                                zb7Var32.g(false, true);
                                zb7Var32.l(true);
                                break;
                            } else if (tb7Var3.v - tb7Var3.u <= oj7.s1(i92).n4.W1.f()) {
                                db7 a2 = zb7Var32.a(null);
                                if (a2 != null) {
                                    if (!tb7Var3.w()) {
                                        hb7Var5.e = 0;
                                        int min = Math.min(oj7.s1(i92).n4.W1.f(), vv1.d(a2));
                                        hb7Var5.f = min;
                                        hb7Var5.d = vv1.b(hb7Var5.e, min, a2);
                                        View b62 = zb7Var32.b();
                                        if (b62 instanceof yd2) {
                                            tb7Var3.Z((yd2) b62, hb7Var5.e, hb7Var5.f);
                                        }
                                        if (!z72) {
                                            zb7Var32.s.getSwipeBack().e(zb7Var32.J);
                                        }
                                        zb7Var32.g(true, true);
                                        break;
                                    } else {
                                        hb7Var5.e = tb7Var3.u;
                                        hb7Var5.f = tb7Var3.v;
                                        qwb qwbVar2 = tb7Var3.W;
                                        hb7Var5.d = vv1.b(hb7Var5.e, hb7Var5.f, zb7Var32.a(qwbVar2 != null ? ((yd2) qwbVar2).getMessageObject() : null));
                                        fc7Var3.b();
                                        fc7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                zb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            zb7Var32.d0.c(false);
                            break;
                        case 4:
                            zb7Var32.d0.c(false);
                            break;
                        case 5:
                            zb7Var32.d0.a(true);
                            break;
                        case 6:
                            fc7 fc7Var4 = zb7Var32.d0;
                            if (!fc7Var4.b) {
                                rt1 rt1Var = (rt1) fc7Var4;
                                rt1Var.a(true);
                                gw1 gw1Var = rt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.C6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) fc7Var4;
                                rt1Var2.a(true);
                                gw1 gw1Var2 = rt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.cc(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            zb7Var32.d0.c(true);
                            break;
                        case 8:
                            zb7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) zb7Var32.d0;
                            rt1Var3.a(true);
                            gw1 gw1Var3 = rt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.C6();
                            break;
                        case 10:
                            zb7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) zb7Var32.d0;
                            rt1Var4.a(true);
                            gw1 gw1Var4 = rt1Var4.I;
                            gw1Var4.Y5 = null;
                            ws1 ws1Var = gw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            hb7 hb7Var6 = gw1Var4.x5;
                            if (hb7Var6 != null) {
                                i62 = ((e) gw1Var4).currentAccount;
                                db7 db7Var = gw1Var4.F5;
                                hb7Var6.e(i62, null, null, db7Var == gw1Var4.m4 ? null : db7Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.C6();
                            break;
                        case 12:
                            hb7 hb7Var7 = zb7Var32.d0.d;
                            if (hb7Var7.o) {
                                boolean z8 = !hb7Var7.q;
                                hb7Var7.q = z8;
                                zb7Var32.H.a(z8, true);
                                zb7Var32.I.a(hb7Var7.q, true);
                                if (zb7Var32.r.e.size() > 0 && (message2 = ((db7) zb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = hb7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (zb7Var32.r.f.size() > 0 && (message = ((db7) zb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = hb7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                zb7Var32.i();
                                zb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            hb7 hb7Var8 = zb7Var32.d0.d;
                            boolean z11 = hb7Var8.r;
                            hb7Var8.r = !z11;
                            zb7Var32.F.a(z11, true);
                            if (zb7Var32.r.e.size() > 0 && (message4 = ((db7) zb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = hb7Var8.r;
                            }
                            if (zb7Var32.r.f.size() > 0 && (message3 = ((db7) zb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = hb7Var8.r;
                            }
                            zb7Var32.i();
                            zb7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i15);
            this.s.a(c8Var11, l3f.o(-1, 48));
            ec7 ec7Var8 = ec7Var;
            ec7Var8.a(hb7Var.k, false);
            ec7 ec7Var9 = ec7Var2;
            zb7 zb7Var4 = this;
            ec7Var8.setOnClickListener(new rb7(this, z, context, ec7Var9, ec7Var8, (byte) 0));
            zb7Var = zb7Var4;
            if (ec7Var9 != null) {
                ec7Var9.setOnClickListener(new wx4(zb7Var4, ec7Var9, ec7Var8, (byte) 9));
                zb7Var = zb7Var4;
            }
        }
        context2 = context;
        zb7Var2 = zb7Var;
        i2 = zb7Var2.a;
        if (i2 == 1) {
        }
        m = zb7Var2.e.m(context2);
        zb7Var2.d = m;
        m.setElevation(bm.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        zb7Var2.addView(m, l3f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
        zb7Var2.e.Q(zb7Var2.f);
    }

    public final db7 a(db7 db7Var) {
        ya7 ya7Var;
        hb7 hb7Var = this.d0.d;
        fb7 fb7Var = hb7Var.a;
        if (fb7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = fb7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (ya7Var = (ya7) hb7Var.a.d.valueAt(0)) == null) {
            return (db7) hb7Var.a.e.get(0);
        }
        if (ya7Var.i) {
            if (db7Var != null) {
                return db7Var;
            }
            vv1 vv1Var = hb7Var.d;
            if (vv1Var != null) {
                return vv1Var.a;
            }
        }
        return ya7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        db7 a = a(null);
        if (a != null) {
            while (true) {
                cv cvVar = this.f;
                if (i >= cvVar.getChildCount()) {
                    break;
                }
                childAt = cvVar.getChildAt(i);
                br5 br5Var = (br5) childAt;
                i = (br5Var.getMessageObject() == null || !(br5Var.getMessageObject() == a || br5Var.getMessageObject().f1() == a.f1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final ya7 c(db7 db7Var) {
        if (db7Var.d1() == 0) {
            return null;
        }
        ya7 ya7Var = (ya7) this.r.d.get(db7Var.d1());
        if (ya7Var == null || (ya7Var.d.size() > 1 && ya7Var.d(db7Var) != null)) {
            return ya7Var;
        }
        return null;
    }

    public final boolean d(yd2 yd2Var) {
        db7 a;
        if (yd2Var == null || yd2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return yd2Var.getMessageObject() == a || yd2Var.getMessageObject().f1() == a.f1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ka1 ka1Var = this.b;
        lb7 lb7Var = this.c;
        if (z) {
            lb7Var.setTranslationY(0.0f);
            ka1Var.invalidateOutline();
            ka1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            lb7Var.setTranslationY(i);
            ka1Var.invalidateOutline();
            ka1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ka1Var.getMeasuredHeight()) - bm.M(2.0f));
        }
        float x = ka1Var.getX();
        uwb uwbVar = this.d;
        uwbVar.setTranslationX(x);
        uwbVar.setTranslationY(ka1Var.getY());
    }

    public final void f() {
        fc7 fc7Var = this.d0;
        new m41(fc7Var, fc7Var.G).I(R.raw.error, ki6.M0(2131746079, null), ki6.M0(2131746078, null)).j();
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
        sb7 sb7Var = this.x;
        sb7 sb7Var2 = this.w;
        if (!z2) {
            if (sb7Var2 != null) {
                sb7Var2.setAlpha(!z ? 1.0f : 0.0f);
                sb7Var2.setVisibility(!z ? 0 : 4);
            }
            if (sb7Var != null) {
                sb7Var.setAlpha(z ? 1.0f : 0.0f);
                sb7Var.setVisibility(z ? 0 : 4);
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
        if (sb7Var2 != null) {
            sb7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(sb7Var2, (Property<sb7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (sb7Var != null) {
            sb7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(sb7Var, (Property<sb7, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.addListener(new gj4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(yd2 yd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            hb7 hb7Var = this.d0.d;
            if (!hb7Var.n && (uRLSpan = hb7Var.w) != null && (webPage = hb7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                yd2Var.v3(uRLSpan);
                return;
            }
        }
        yd2Var.v3(null);
    }

    public final void i() {
        int i;
        fc7 fc7Var = this.d0;
        hb7 hb7Var = fc7Var.d;
        vb7 vb7Var = this.h;
        if (vb7Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            db7 db7Var = (db7) this.r.f.get(i2);
            db7Var.M1 = true;
            db7Var.h2 = fc7Var.a;
            boolean z = hb7Var.k;
            TLRPC.Message message = db7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                db7Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                db7Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = hb7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = db7Var.k.media;
                        messageMedia2.webpage = hb7Var.v;
                        boolean z2 = hb7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        db7Var.y = null;
                        db7Var.o0();
                        db7Var.p0 = null;
                        db7Var.q0 = null;
                        db7Var.n0 = null;
                        db7Var.o0 = null;
                        db7Var.r0(true);
                        db7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (hb7Var.l) {
                db7Var.z = null;
            } else {
                db7Var.k0();
            }
            if (db7Var.U3()) {
                gb7 gb7Var = (gb7) db7Var.k.media;
                gb7Var.results.total_voters = hb7Var.l ? 0 : gb7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !hb7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            vb7Var.U((ya7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        fc7 fc7Var = this.d0;
        boolean z = fc7Var.w;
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
            fb7 fb7Var = this.r;
            if (fb7Var == null || i2 == 0 || i2 > fb7Var.f.size()) {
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
        ValueAnimator valueAnimator = fc7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        fc7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nb7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                zb7 zb7Var = zb7.this;
                int i5 = (int) ((zb7Var.S * floatValue) + (i * f3));
                zb7Var.U = i5;
                zb7Var.e((zb7Var.T * floatValue) + (f * f3), i5);
            }
        });
        fc7Var.h.setDuration(250L);
        fc7Var.h.setInterpolator(cd2.V);
        fc7Var.h.addListener(new sx4((Object) this, (byte) 25));
        bm.g3(fc7Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        db7 db7Var;
        fc7 fc7Var = this.d0;
        hb7 hb7Var = fc7Var.d;
        if (this.a == 0) {
            tb7 tb7Var = this.e;
            if (tb7Var.v - tb7Var.u <= oj7.s1(fc7Var.x).n4.W1.f()) {
                qwb qwbVar = tb7Var.W;
                db7 a = a(qwbVar != null ? ((yd2) qwbVar).getMessageObject() : null);
                if (hb7Var.d != null && tb7Var.w()) {
                    hb7Var.e = tb7Var.u;
                    hb7Var.f = tb7Var.v;
                    if (a != null) {
                        vv1 vv1Var = hb7Var.d;
                        if (vv1Var.m || (db7Var = vv1Var.a) == null || db7Var.f1() != a.f1()) {
                            hb7Var.d = vv1.b(hb7Var.e, hb7Var.f, a);
                            fc7Var.b();
                        }
                    }
                }
                tb7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        fc7 fc7Var = this.d0;
        TLRPC.User user = fc7Var.n;
        hb7 hb7Var = fc7Var.d;
        TLRPC.Chat chat = fc7Var.r;
        lb7 lb7Var = this.c;
        int i = this.a;
        if (i == 1) {
            fb7 fb7Var = hb7Var.b;
            lb7Var.b(ki6.G(fb7Var == null ? 0 : fb7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            lb7Var.a(!hb7Var.h ? hb7Var.m ? user != null ? ki6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? ki6.M0(2131750531, null) : ki6.M0(2131750532, null) : user != null ? ki6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? ki6.M0(2131750534, null) : ki6.M0(2131750535, null) : !hb7Var.k ? user != null ? ki6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? ki6.M0(2131750531, null) : ki6.M0(2131750532, null) : user != null ? ki6.a0("ForwardPreviewSendersNameHidden", null, 2131750536, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? ki6.M0(2131750534, null) : ki6.M0(2131750535, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    lb7Var.b(ki6.M0(2131748266, null), z);
                    lb7Var.a(ki6.M0(2131748267, null), z);
                    return;
                }
                return;
            }
            if (hb7Var.d == null || !hb7Var.a.j) {
                lb7Var.b(ki6.M0(2131748263, null), z);
                lb7Var.a(hb7Var.a.j ? ki6.M0(2131748264, null) : "", z);
            } else {
                lb7Var.b(ki6.M0(2131746524, null), z);
                lb7Var.a(ki6.M0(2131746523, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            bm.e0(this.f, new ob7(this, (byte) 0));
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
        fc7 fc7Var = this.d0;
        fc7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = fc7Var.w;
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
                db7 db7Var = (db7) this.r.f.get(i4);
                db7Var.d2 = fc7Var.w ? ka1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - bm.M(16.0f);
                db7Var.S1 = false;
                db7Var.M1 = true;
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
