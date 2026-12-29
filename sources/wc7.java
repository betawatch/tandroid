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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wc7 extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public final a8 H;
    public final bd7 I;
    public final FrameLayout J;
    public final bd7 K;
    public final bd7 L;
    public final int M;
    public final d57 N;
    public boolean O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public AnimatorSet T;
    public final Rect U;
    public int V;
    public float W;
    public final int a;
    public int a0;
    public final qa1 b;
    public boolean b0;
    public final jc7 c;
    public boolean c0;
    public final jke d;
    public int d0;
    public final rc7 e;
    public int e0;
    public final ov f;
    public boolean f0;
    public final /* synthetic */ cd7 g0;
    public final tc7 h;
    public final vs n;
    public fc7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final qc7 w;
    public final qc7 x;
    public final a8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06d8  */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, wme] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v59, types: [a8, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v60, types: [a8, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v64, types: [a8, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v65, types: [a8, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v72, types: [a8, android.view.View, qc7] */
    /* JADX WARN: Type inference failed for: r2v73, types: [a8, android.view.View, qc7] */
    /* JADX WARN: Type inference failed for: r2v75, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r33v0, types: [android.view.KeyEvent$Callback, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, wc7] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.view.ViewGroup, qa1, uwa] */
    /* JADX WARN: Type inference failed for: r3v6, types: [kn0] */
    /* JADX WARN: Type inference failed for: r4v48, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r8v18, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wc7(cd7 cd7Var, Context context, int i) {
        super(r5);
        hc7 hc7Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        wc7 wc7Var;
        boolean z;
        bd7 bd7Var;
        bd7 bd7Var2;
        wc7 wc7Var2;
        int i2;
        jke m;
        Object obj;
        ?? r11;
        ?? r8;
        hc7 hc7Var2;
        boolean z2;
        ?? r112;
        Context context3 = context;
        this.g0 = cd7Var;
        byte b = 1;
        this.O = true;
        this.P = -1;
        this.Q = -1;
        final byte b2 = 0;
        this.R = false;
        this.U = new Rect();
        this.b0 = false;
        this.f0 = true;
        this.N = new d57((Object) context3, (byte) 26);
        this.a = i;
        setOnTouchListener(new b7(this, (byte) 10));
        ?? qa1Var = new qa1((byte) 6, context3, this);
        this.b = qa1Var;
        yc7 yc7Var = cd7Var.J;
        boolean z3 = cd7Var.b;
        hc7 hc7Var3 = cd7Var.d;
        Drawable m2 = ((wv1) yc7Var).m();
        if (((wv1) yc7Var).f == null) {
            int i3 = yle.a;
        }
        qa1Var.O(m2);
        qa1Var.setOccupyStatusBar(false);
        qa1Var.setOutlineProvider(new cn0(this, (byte) 7));
        qa1Var.setClipToOutline(true);
        qa1Var.setElevation(nm.M(4.0f));
        jc7 jc7Var = new jc7(context3, yc7Var);
        this.c = jc7Var;
        ane.h(yle.m8, yc7Var, jc7Var);
        rc7 rc7Var = new rc7(this);
        this.e = rc7Var;
        rc7Var.D = new at1(this, b);
        byte b3 = 29;
        ov ovVar = new ov(this, context3, yc7Var, b3);
        this.f = ovVar;
        tc7 tc7Var = new tc7(this, ovVar, yc7Var);
        this.h = tc7Var;
        ovVar.setItemAnimator(tc7Var);
        ovVar.setOnScrollListener(new fq2(this, b3));
        ovVar.setOnItemClickListener(new uc7(this));
        vs vsVar = new vs(this, (byte) 5);
        this.n = vsVar;
        ovVar.setAdapter(vsVar);
        ovVar.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        kb7 kb7Var = new kb7(this, b);
        kb7Var.O = new ts0(this, (byte) 11);
        ovVar.setClipToPadding(false);
        ovVar.setLayoutManager(kb7Var);
        ovVar.i(new uj3((byte) 9));
        qa1Var.addView(ovVar);
        addView(qa1Var, euh.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        qa1Var.addView(jc7Var, euh.c(-2.0f, -1));
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, yc7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new oc7(this, (byte) 1));
        in0 c = cd7Var.K.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(awg.k(yc7Var));
        c.r(nm.M(8.0f));
        c.V.e = true;
        c.s(nm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, euh.c(-2.0f, -2));
        if (i == 0) {
            fc7 fc7Var = hc7Var3.a;
            boolean z4 = hc7Var3.s;
            if (fc7Var != null) {
                if (!fc7Var.j || hc7Var3.i) {
                    obj = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r11 = 0;
                    hc7Var = hc7Var3;
                } else {
                    LinearLayout j = y69.j(context3, 1);
                    if (z3) {
                        hc7Var2 = hc7Var3;
                        z2 = true;
                        r112 = 0;
                    } else {
                        hc7Var2 = hc7Var3;
                        r112 = 0;
                        a8 a8Var = new a8(0, cd7Var.J, context3, true, false);
                        a8Var.k(fj6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: kc7
                            public final /* synthetic */ wc7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b4 = b2;
                                wc7 wc7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        wc7Var3.g0.d.d = null;
                                        wc7Var3.e.e(false);
                                        wc7Var3.g(false, false);
                                        wc7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        rc7 rc7Var2 = wc7Var3.e;
                                        cd7 cd7Var2 = wc7Var3.g0;
                                        if (wc7Var3.a(null) != null) {
                                            if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                                fke fkeVar = rc7Var2.W;
                                                dc7 a = wc7Var3.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                                hc7 hc7Var4 = cd7Var2.d;
                                                int i5 = rc7Var2.u;
                                                hc7Var4.e = i5;
                                                int i6 = rc7Var2.v;
                                                hc7Var4.f = i6;
                                                hc7Var4.d = pv1.b(i5, i6, a);
                                                cd7Var2.b();
                                                cd7Var2.a(true);
                                                break;
                                            } else {
                                                wc7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        rc7 rc7Var3 = wc7Var3.e;
                                        cd7 cd7Var3 = wc7Var3.g0;
                                        hc7 hc7Var5 = cd7Var3.d;
                                        int i7 = cd7Var3.x;
                                        boolean z5 = cd7Var3.b;
                                        if (hc7Var5.d != null && !z5) {
                                            hc7Var5.d = null;
                                            rc7Var3.e(false);
                                            wc7Var3.g(false, true);
                                            wc7Var3.l(true);
                                            break;
                                        } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i7).r4.f2.f()) {
                                            dc7 a2 = wc7Var3.a(null);
                                            if (a2 != null) {
                                                if (!rc7Var3.w()) {
                                                    hc7Var5.e = 0;
                                                    int min = Math.min(mk7.w1(i7).r4.f2.f(), pv1.d(a2));
                                                    hc7Var5.f = min;
                                                    hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                                    View b5 = wc7Var3.b();
                                                    if (b5 instanceof pd2) {
                                                        rc7Var3.a0((pd2) b5, hc7Var5.e, hc7Var5.f);
                                                    }
                                                    if (!z5) {
                                                        wc7Var3.s.getSwipeBack().e(wc7Var3.M);
                                                    }
                                                    wc7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    hc7Var5.e = rc7Var3.u;
                                                    hc7Var5.f = rc7Var3.v;
                                                    fke fkeVar2 = rc7Var3.W;
                                                    hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var3.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                                    cd7Var3.b();
                                                    cd7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            wc7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        wc7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        wc7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        wc7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        cd7 cd7Var4 = wc7Var3.g0;
                                        if (!cd7Var4.b) {
                                            ot1 ot1Var = (ot1) cd7Var4;
                                            ot1Var.a(true);
                                            yv1 yv1Var = ot1Var.L;
                                            yv1Var.K5 = null;
                                            yv1Var.I5 = null;
                                            yv1Var.C5.f(null, null, yv1Var.q6, null);
                                            yv1Var.L6();
                                            break;
                                        } else {
                                            ot1 ot1Var2 = (ot1) cd7Var4;
                                            ot1Var2.a(true);
                                            yv1 yv1Var2 = ot1Var2.L;
                                            yv1Var2.I5 = null;
                                            yv1Var2.uc(yv1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        wc7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        wc7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        ot1 ot1Var3 = (ot1) wc7Var3.g0;
                                        ot1Var3.a(true);
                                        yv1 yv1Var3 = ot1Var3.L;
                                        yv1Var3.C5.d(null, yv1Var3.q6);
                                        yv1Var3.L6();
                                        break;
                                    case 10:
                                        wc7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        ot1 ot1Var4 = (ot1) wc7Var3.g0;
                                        ot1Var4.a(true);
                                        yv1 yv1Var4 = ot1Var4.L;
                                        yv1Var4.d6 = null;
                                        ts1 ts1Var = yv1Var4.e0;
                                        if (ts1Var != null) {
                                            ts1Var.P3 = null;
                                            ts1Var.Q3 = false;
                                        }
                                        hc7 hc7Var6 = yv1Var4.C5;
                                        if (hc7Var6 != null) {
                                            i4 = ((e) yv1Var4).currentAccount;
                                            dc7 dc7Var = yv1Var4.K5;
                                            hc7Var6.e(i4, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                        }
                                        yv1Var4.L6();
                                        break;
                                    case 12:
                                        hc7 hc7Var7 = wc7Var3.g0.d;
                                        if (hc7Var7.o) {
                                            boolean z6 = !hc7Var7.q;
                                            hc7Var7.q = z6;
                                            wc7Var3.K.a(z6, true);
                                            wc7Var3.L.a(hc7Var7.q, true);
                                            if (wc7Var3.r.e.size() > 0 && (message2 = ((dc7) wc7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = hc7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (wc7Var3.r.f.size() > 0 && (message = ((dc7) wc7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = hc7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            wc7Var3.i();
                                            wc7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        hc7 hc7Var8 = wc7Var3.g0.d;
                                        boolean z9 = hc7Var8.r;
                                        hc7Var8.r = !z9;
                                        wc7Var3.I.a(z9, true);
                                        if (wc7Var3.r.e.size() > 0 && (message4 = ((dc7) wc7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = hc7Var8.r;
                                        }
                                        if (wc7Var3.r.f.size() > 0 && (message3 = ((dc7) wc7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = hc7Var8.r;
                                        }
                                        wc7Var3.i();
                                        wc7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var, euh.o(-1, 48));
                        j8 j8Var = new j8(context3, yc7Var);
                        ane.i(j8Var, ane.K(0.06f, yle.y8), yc7Var);
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(j8Var, euh.o(-1, 8));
                        a8 a8Var2 = new a8(0, cd7Var.J, context3, false, true);
                        a8Var2.k(fj6.M0(2131745961, null), R.drawable.menu_quote_specific, null);
                        z2 = true;
                        final boolean z5 = true ? 1 : 0;
                        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: kc7
                            public final /* synthetic */ wc7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b4 = z5;
                                wc7 wc7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        wc7Var3.g0.d.d = null;
                                        wc7Var3.e.e(false);
                                        wc7Var3.g(false, false);
                                        wc7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        rc7 rc7Var2 = wc7Var3.e;
                                        cd7 cd7Var2 = wc7Var3.g0;
                                        if (wc7Var3.a(null) != null) {
                                            if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                                fke fkeVar = rc7Var2.W;
                                                dc7 a = wc7Var3.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                                hc7 hc7Var4 = cd7Var2.d;
                                                int i5 = rc7Var2.u;
                                                hc7Var4.e = i5;
                                                int i6 = rc7Var2.v;
                                                hc7Var4.f = i6;
                                                hc7Var4.d = pv1.b(i5, i6, a);
                                                cd7Var2.b();
                                                cd7Var2.a(true);
                                                break;
                                            } else {
                                                wc7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        rc7 rc7Var3 = wc7Var3.e;
                                        cd7 cd7Var3 = wc7Var3.g0;
                                        hc7 hc7Var5 = cd7Var3.d;
                                        int i7 = cd7Var3.x;
                                        boolean z52 = cd7Var3.b;
                                        if (hc7Var5.d != null && !z52) {
                                            hc7Var5.d = null;
                                            rc7Var3.e(false);
                                            wc7Var3.g(false, true);
                                            wc7Var3.l(true);
                                            break;
                                        } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i7).r4.f2.f()) {
                                            dc7 a2 = wc7Var3.a(null);
                                            if (a2 != null) {
                                                if (!rc7Var3.w()) {
                                                    hc7Var5.e = 0;
                                                    int min = Math.min(mk7.w1(i7).r4.f2.f(), pv1.d(a2));
                                                    hc7Var5.f = min;
                                                    hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                                    View b5 = wc7Var3.b();
                                                    if (b5 instanceof pd2) {
                                                        rc7Var3.a0((pd2) b5, hc7Var5.e, hc7Var5.f);
                                                    }
                                                    if (!z52) {
                                                        wc7Var3.s.getSwipeBack().e(wc7Var3.M);
                                                    }
                                                    wc7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    hc7Var5.e = rc7Var3.u;
                                                    hc7Var5.f = rc7Var3.v;
                                                    fke fkeVar2 = rc7Var3.W;
                                                    hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var3.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                                    cd7Var3.b();
                                                    cd7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            wc7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        wc7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        wc7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        wc7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        cd7 cd7Var4 = wc7Var3.g0;
                                        if (!cd7Var4.b) {
                                            ot1 ot1Var = (ot1) cd7Var4;
                                            ot1Var.a(true);
                                            yv1 yv1Var = ot1Var.L;
                                            yv1Var.K5 = null;
                                            yv1Var.I5 = null;
                                            yv1Var.C5.f(null, null, yv1Var.q6, null);
                                            yv1Var.L6();
                                            break;
                                        } else {
                                            ot1 ot1Var2 = (ot1) cd7Var4;
                                            ot1Var2.a(true);
                                            yv1 yv1Var2 = ot1Var2.L;
                                            yv1Var2.I5 = null;
                                            yv1Var2.uc(yv1Var2.K5);
                                            break;
                                        }
                                    case 7:
                                        wc7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        wc7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        ot1 ot1Var3 = (ot1) wc7Var3.g0;
                                        ot1Var3.a(true);
                                        yv1 yv1Var3 = ot1Var3.L;
                                        yv1Var3.C5.d(null, yv1Var3.q6);
                                        yv1Var3.L6();
                                        break;
                                    case 10:
                                        wc7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        ot1 ot1Var4 = (ot1) wc7Var3.g0;
                                        ot1Var4.a(true);
                                        yv1 yv1Var4 = ot1Var4.L;
                                        yv1Var4.d6 = null;
                                        ts1 ts1Var = yv1Var4.e0;
                                        if (ts1Var != null) {
                                            ts1Var.P3 = null;
                                            ts1Var.Q3 = false;
                                        }
                                        hc7 hc7Var6 = yv1Var4.C5;
                                        if (hc7Var6 != null) {
                                            i4 = ((e) yv1Var4).currentAccount;
                                            dc7 dc7Var = yv1Var4.K5;
                                            hc7Var6.e(i4, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                        }
                                        yv1Var4.L6();
                                        break;
                                    case 12:
                                        hc7 hc7Var7 = wc7Var3.g0.d;
                                        if (hc7Var7.o) {
                                            boolean z6 = !hc7Var7.q;
                                            hc7Var7.q = z6;
                                            wc7Var3.K.a(z6, true);
                                            wc7Var3.L.a(hc7Var7.q, true);
                                            if (wc7Var3.r.e.size() > 0 && (message2 = ((dc7) wc7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = hc7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (wc7Var3.r.f.size() > 0 && (message = ((dc7) wc7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = hc7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            wc7Var3.i();
                                            wc7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        hc7 hc7Var8 = wc7Var3.g0.d;
                                        boolean z9 = hc7Var8.r;
                                        hc7Var8.r = !z9;
                                        wc7Var3.I.a(z9, true);
                                        if (wc7Var3.r.e.size() > 0 && (message4 = ((dc7) wc7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = hc7Var8.r;
                                        }
                                        if (wc7Var3.r.f.size() > 0 && (message3 = ((dc7) wc7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = hc7Var8.r;
                                        }
                                        wc7Var3.i();
                                        wc7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var2, euh.o(-1, 48));
                    }
                    this.M = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z2);
                    ?? frameLayout = new FrameLayout(context3);
                    ?? qc7Var = new qc7(context, 1, true, false, cd7Var.J, (byte) 0);
                    this.w = qc7Var;
                    qc7Var.k(fj6.M0(z3 ? 2131745961 : 2131745176, r112), R.drawable.menu_select_quote, r112);
                    ?? qc7Var2 = new qc7(context, 1, true, false, cd7Var.J, (byte) 1);
                    context3 = context;
                    this.x = qc7Var2;
                    qc7Var2.k(fj6.M0(2131751995, r112), R.drawable.menu_quote_delete, r112);
                    int i4 = yle.C5;
                    qw9 W = yle.W(yle.u0(i4, yc7Var), 6, 0);
                    wme M = ane.M(i4);
                    frameLayout.setBackground(W);
                    ane.j(frameLayout, W, r112, M, yc7Var);
                    final byte b4 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: kc7
                        public final /* synthetic */ wc7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b4;
                            wc7 wc7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    wc7Var3.g0.d.d = null;
                                    wc7Var3.e.e(false);
                                    wc7Var3.g(false, false);
                                    wc7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    rc7 rc7Var2 = wc7Var3.e;
                                    cd7 cd7Var2 = wc7Var3.g0;
                                    if (wc7Var3.a(null) != null) {
                                        if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                            fke fkeVar = rc7Var2.W;
                                            dc7 a = wc7Var3.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                            hc7 hc7Var4 = cd7Var2.d;
                                            int i5 = rc7Var2.u;
                                            hc7Var4.e = i5;
                                            int i6 = rc7Var2.v;
                                            hc7Var4.f = i6;
                                            hc7Var4.d = pv1.b(i5, i6, a);
                                            cd7Var2.b();
                                            cd7Var2.a(true);
                                            break;
                                        } else {
                                            wc7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    rc7 rc7Var3 = wc7Var3.e;
                                    cd7 cd7Var3 = wc7Var3.g0;
                                    hc7 hc7Var5 = cd7Var3.d;
                                    int i7 = cd7Var3.x;
                                    boolean z52 = cd7Var3.b;
                                    if (hc7Var5.d != null && !z52) {
                                        hc7Var5.d = null;
                                        rc7Var3.e(false);
                                        wc7Var3.g(false, true);
                                        wc7Var3.l(true);
                                        break;
                                    } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i7).r4.f2.f()) {
                                        dc7 a2 = wc7Var3.a(null);
                                        if (a2 != null) {
                                            if (!rc7Var3.w()) {
                                                hc7Var5.e = 0;
                                                int min = Math.min(mk7.w1(i7).r4.f2.f(), pv1.d(a2));
                                                hc7Var5.f = min;
                                                hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                                View b5 = wc7Var3.b();
                                                if (b5 instanceof pd2) {
                                                    rc7Var3.a0((pd2) b5, hc7Var5.e, hc7Var5.f);
                                                }
                                                if (!z52) {
                                                    wc7Var3.s.getSwipeBack().e(wc7Var3.M);
                                                }
                                                wc7Var3.g(true, true);
                                                break;
                                            } else {
                                                hc7Var5.e = rc7Var3.u;
                                                hc7Var5.f = rc7Var3.v;
                                                fke fkeVar2 = rc7Var3.W;
                                                hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var3.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                                cd7Var3.b();
                                                cd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wc7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wc7Var3.g0.c(false);
                                    break;
                                case 4:
                                    wc7Var3.g0.c(false);
                                    break;
                                case 5:
                                    wc7Var3.g0.a(true);
                                    break;
                                case 6:
                                    cd7 cd7Var4 = wc7Var3.g0;
                                    if (!cd7Var4.b) {
                                        ot1 ot1Var = (ot1) cd7Var4;
                                        ot1Var.a(true);
                                        yv1 yv1Var = ot1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        ot1 ot1Var2 = (ot1) cd7Var4;
                                        ot1Var2.a(true);
                                        yv1 yv1Var2 = ot1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.uc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    wc7Var3.g0.c(true);
                                    break;
                                case 8:
                                    wc7Var3.g0.a(true);
                                    break;
                                case 9:
                                    ot1 ot1Var3 = (ot1) wc7Var3.g0;
                                    ot1Var3.a(true);
                                    yv1 yv1Var3 = ot1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    wc7Var3.g0.a(true);
                                    break;
                                case 11:
                                    ot1 ot1Var4 = (ot1) wc7Var3.g0;
                                    ot1Var4.a(true);
                                    yv1 yv1Var4 = ot1Var4.L;
                                    yv1Var4.d6 = null;
                                    ts1 ts1Var = yv1Var4.e0;
                                    if (ts1Var != null) {
                                        ts1Var.P3 = null;
                                        ts1Var.Q3 = false;
                                    }
                                    hc7 hc7Var6 = yv1Var4.C5;
                                    if (hc7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        dc7 dc7Var = yv1Var4.K5;
                                        hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    hc7 hc7Var7 = wc7Var3.g0.d;
                                    if (hc7Var7.o) {
                                        boolean z6 = !hc7Var7.q;
                                        hc7Var7.q = z6;
                                        wc7Var3.K.a(z6, true);
                                        wc7Var3.L.a(hc7Var7.q, true);
                                        if (wc7Var3.r.e.size() > 0 && (message2 = ((dc7) wc7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = hc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (wc7Var3.r.f.size() > 0 && (message = ((dc7) wc7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = hc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        wc7Var3.i();
                                        wc7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hc7 hc7Var8 = wc7Var3.g0.d;
                                    boolean z9 = hc7Var8.r;
                                    hc7Var8.r = !z9;
                                    wc7Var3.I.a(z9, true);
                                    if (wc7Var3.r.e.size() > 0 && (message4 = ((dc7) wc7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = hc7Var8.r;
                                    }
                                    if (wc7Var3.r.f.size() > 0 && (message3 = ((dc7) wc7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = hc7Var8.r;
                                    }
                                    wc7Var3.i();
                                    wc7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout.addView(qc7Var, euh.c(48.0f, -1));
                    frameLayout.addView(qc7Var2, euh.c(48.0f, -1));
                    ?? r2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r2.a(frameLayout, euh.o(-1, 48));
                    hc7Var = hc7Var2;
                    obj = r2;
                    r11 = r112;
                }
                if (hc7Var.t || z4 || hc7Var.u) {
                    r8 = obj;
                } else {
                    ?? frameLayout2 = new FrameLayout(context3);
                    ?? r82 = obj;
                    ?? a8Var3 = new a8(1, cd7Var.J, context3, false, false);
                    this.y = a8Var3;
                    a8Var3.k(fj6.M0(2131745782, r11), R.drawable.msg_forward_replace, r11);
                    final byte b5 = 3;
                    a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: kc7
                        public final /* synthetic */ wc7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b5;
                            wc7 wc7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    wc7Var3.g0.d.d = null;
                                    wc7Var3.e.e(false);
                                    wc7Var3.g(false, false);
                                    wc7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    rc7 rc7Var2 = wc7Var3.e;
                                    cd7 cd7Var2 = wc7Var3.g0;
                                    if (wc7Var3.a(null) != null) {
                                        if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                            fke fkeVar = rc7Var2.W;
                                            dc7 a = wc7Var3.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                            hc7 hc7Var4 = cd7Var2.d;
                                            int i5 = rc7Var2.u;
                                            hc7Var4.e = i5;
                                            int i6 = rc7Var2.v;
                                            hc7Var4.f = i6;
                                            hc7Var4.d = pv1.b(i5, i6, a);
                                            cd7Var2.b();
                                            cd7Var2.a(true);
                                            break;
                                        } else {
                                            wc7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    rc7 rc7Var3 = wc7Var3.e;
                                    cd7 cd7Var3 = wc7Var3.g0;
                                    hc7 hc7Var5 = cd7Var3.d;
                                    int i7 = cd7Var3.x;
                                    boolean z52 = cd7Var3.b;
                                    if (hc7Var5.d != null && !z52) {
                                        hc7Var5.d = null;
                                        rc7Var3.e(false);
                                        wc7Var3.g(false, true);
                                        wc7Var3.l(true);
                                        break;
                                    } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i7).r4.f2.f()) {
                                        dc7 a2 = wc7Var3.a(null);
                                        if (a2 != null) {
                                            if (!rc7Var3.w()) {
                                                hc7Var5.e = 0;
                                                int min = Math.min(mk7.w1(i7).r4.f2.f(), pv1.d(a2));
                                                hc7Var5.f = min;
                                                hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                                View b52 = wc7Var3.b();
                                                if (b52 instanceof pd2) {
                                                    rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                                }
                                                if (!z52) {
                                                    wc7Var3.s.getSwipeBack().e(wc7Var3.M);
                                                }
                                                wc7Var3.g(true, true);
                                                break;
                                            } else {
                                                hc7Var5.e = rc7Var3.u;
                                                hc7Var5.f = rc7Var3.v;
                                                fke fkeVar2 = rc7Var3.W;
                                                hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var3.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                                cd7Var3.b();
                                                cd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wc7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wc7Var3.g0.c(false);
                                    break;
                                case 4:
                                    wc7Var3.g0.c(false);
                                    break;
                                case 5:
                                    wc7Var3.g0.a(true);
                                    break;
                                case 6:
                                    cd7 cd7Var4 = wc7Var3.g0;
                                    if (!cd7Var4.b) {
                                        ot1 ot1Var = (ot1) cd7Var4;
                                        ot1Var.a(true);
                                        yv1 yv1Var = ot1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        ot1 ot1Var2 = (ot1) cd7Var4;
                                        ot1Var2.a(true);
                                        yv1 yv1Var2 = ot1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.uc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    wc7Var3.g0.c(true);
                                    break;
                                case 8:
                                    wc7Var3.g0.a(true);
                                    break;
                                case 9:
                                    ot1 ot1Var3 = (ot1) wc7Var3.g0;
                                    ot1Var3.a(true);
                                    yv1 yv1Var3 = ot1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    wc7Var3.g0.a(true);
                                    break;
                                case 11:
                                    ot1 ot1Var4 = (ot1) wc7Var3.g0;
                                    ot1Var4.a(true);
                                    yv1 yv1Var4 = ot1Var4.L;
                                    yv1Var4.d6 = null;
                                    ts1 ts1Var = yv1Var4.e0;
                                    if (ts1Var != null) {
                                        ts1Var.P3 = null;
                                        ts1Var.Q3 = false;
                                    }
                                    hc7 hc7Var6 = yv1Var4.C5;
                                    if (hc7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        dc7 dc7Var = yv1Var4.K5;
                                        hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    hc7 hc7Var7 = wc7Var3.g0.d;
                                    if (hc7Var7.o) {
                                        boolean z6 = !hc7Var7.q;
                                        hc7Var7.q = z6;
                                        wc7Var3.K.a(z6, true);
                                        wc7Var3.L.a(hc7Var7.q, true);
                                        if (wc7Var3.r.e.size() > 0 && (message2 = ((dc7) wc7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = hc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (wc7Var3.r.f.size() > 0 && (message = ((dc7) wc7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = hc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        wc7Var3.i();
                                        wc7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hc7 hc7Var8 = wc7Var3.g0.d;
                                    boolean z9 = hc7Var8.r;
                                    hc7Var8.r = !z9;
                                    wc7Var3.I.a(z9, true);
                                    if (wc7Var3.r.e.size() > 0 && (message4 = ((dc7) wc7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = hc7Var8.r;
                                    }
                                    if (wc7Var3.r.f.size() > 0 && (message3 = ((dc7) wc7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = hc7Var8.r;
                                    }
                                    wc7Var3.i();
                                    wc7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    ?? a8Var4 = new a8(1, cd7Var.J, context3, false, false);
                    this.H = a8Var4;
                    a8Var4.k(fj6.M0(2131745959, r11), R.drawable.msg_forward_replace, r11);
                    final byte b6 = 4;
                    a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: kc7
                        public final /* synthetic */ wc7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b6;
                            wc7 wc7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    wc7Var3.g0.d.d = null;
                                    wc7Var3.e.e(false);
                                    wc7Var3.g(false, false);
                                    wc7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    rc7 rc7Var2 = wc7Var3.e;
                                    cd7 cd7Var2 = wc7Var3.g0;
                                    if (wc7Var3.a(null) != null) {
                                        if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                            fke fkeVar = rc7Var2.W;
                                            dc7 a = wc7Var3.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                            hc7 hc7Var4 = cd7Var2.d;
                                            int i5 = rc7Var2.u;
                                            hc7Var4.e = i5;
                                            int i6 = rc7Var2.v;
                                            hc7Var4.f = i6;
                                            hc7Var4.d = pv1.b(i5, i6, a);
                                            cd7Var2.b();
                                            cd7Var2.a(true);
                                            break;
                                        } else {
                                            wc7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    rc7 rc7Var3 = wc7Var3.e;
                                    cd7 cd7Var3 = wc7Var3.g0;
                                    hc7 hc7Var5 = cd7Var3.d;
                                    int i7 = cd7Var3.x;
                                    boolean z52 = cd7Var3.b;
                                    if (hc7Var5.d != null && !z52) {
                                        hc7Var5.d = null;
                                        rc7Var3.e(false);
                                        wc7Var3.g(false, true);
                                        wc7Var3.l(true);
                                        break;
                                    } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i7).r4.f2.f()) {
                                        dc7 a2 = wc7Var3.a(null);
                                        if (a2 != null) {
                                            if (!rc7Var3.w()) {
                                                hc7Var5.e = 0;
                                                int min = Math.min(mk7.w1(i7).r4.f2.f(), pv1.d(a2));
                                                hc7Var5.f = min;
                                                hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                                View b52 = wc7Var3.b();
                                                if (b52 instanceof pd2) {
                                                    rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                                }
                                                if (!z52) {
                                                    wc7Var3.s.getSwipeBack().e(wc7Var3.M);
                                                }
                                                wc7Var3.g(true, true);
                                                break;
                                            } else {
                                                hc7Var5.e = rc7Var3.u;
                                                hc7Var5.f = rc7Var3.v;
                                                fke fkeVar2 = rc7Var3.W;
                                                hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var3.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                                cd7Var3.b();
                                                cd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wc7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wc7Var3.g0.c(false);
                                    break;
                                case 4:
                                    wc7Var3.g0.c(false);
                                    break;
                                case 5:
                                    wc7Var3.g0.a(true);
                                    break;
                                case 6:
                                    cd7 cd7Var4 = wc7Var3.g0;
                                    if (!cd7Var4.b) {
                                        ot1 ot1Var = (ot1) cd7Var4;
                                        ot1Var.a(true);
                                        yv1 yv1Var = ot1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        ot1 ot1Var2 = (ot1) cd7Var4;
                                        ot1Var2.a(true);
                                        yv1 yv1Var2 = ot1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.uc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    wc7Var3.g0.c(true);
                                    break;
                                case 8:
                                    wc7Var3.g0.a(true);
                                    break;
                                case 9:
                                    ot1 ot1Var3 = (ot1) wc7Var3.g0;
                                    ot1Var3.a(true);
                                    yv1 yv1Var3 = ot1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    wc7Var3.g0.a(true);
                                    break;
                                case 11:
                                    ot1 ot1Var4 = (ot1) wc7Var3.g0;
                                    ot1Var4.a(true);
                                    yv1 yv1Var4 = ot1Var4.L;
                                    yv1Var4.d6 = null;
                                    ts1 ts1Var = yv1Var4.e0;
                                    if (ts1Var != null) {
                                        ts1Var.P3 = null;
                                        ts1Var.Q3 = false;
                                    }
                                    hc7 hc7Var6 = yv1Var4.C5;
                                    if (hc7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        dc7 dc7Var = yv1Var4.K5;
                                        hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    hc7 hc7Var7 = wc7Var3.g0.d;
                                    if (hc7Var7.o) {
                                        boolean z6 = !hc7Var7.q;
                                        hc7Var7.q = z6;
                                        wc7Var3.K.a(z6, true);
                                        wc7Var3.L.a(hc7Var7.q, true);
                                        if (wc7Var3.r.e.size() > 0 && (message2 = ((dc7) wc7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = hc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (wc7Var3.r.f.size() > 0 && (message = ((dc7) wc7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = hc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        wc7Var3.i();
                                        wc7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hc7 hc7Var8 = wc7Var3.g0.d;
                                    boolean z9 = hc7Var8.r;
                                    hc7Var8.r = !z9;
                                    wc7Var3.I.a(z9, true);
                                    if (wc7Var3.r.e.size() > 0 && (message4 = ((dc7) wc7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = hc7Var8.r;
                                    }
                                    if (wc7Var3.r.f.size() > 0 && (message3 = ((dc7) wc7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = hc7Var8.r;
                                    }
                                    wc7Var3.i();
                                    wc7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(a8Var4, euh.c(48.0f, -1));
                    frameLayout2.addView(a8Var3, euh.c(48.0f, -1));
                    r82.a(frameLayout2, euh.o(-1, 48));
                    r8 = r82;
                }
                if (!z4 && !hc7Var.u) {
                    j8 j8Var2 = new j8(context3, yc7Var);
                    ane.i(j8Var2, ane.K(0.06f, yle.y8), yc7Var);
                    j8Var2.setTag(R.id.fit_width_tag, 1);
                    r8.a(j8Var2, euh.o(-1, 8));
                }
                g(hc7Var.d != null, false);
                ?? a8Var5 = new a8(1, cd7Var.J, context3, false, false);
                a8Var5.k(fj6.M0(2131754171, r11), R.drawable.msg_select, r11);
                final byte b7 = 5;
                a8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: kc7
                    public final /* synthetic */ wc7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b42 = b7;
                        wc7 wc7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                wc7Var3.g0.d.d = null;
                                wc7Var3.e.e(false);
                                wc7Var3.g(false, false);
                                wc7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                rc7 rc7Var2 = wc7Var3.e;
                                cd7 cd7Var2 = wc7Var3.g0;
                                if (wc7Var3.a(null) != null) {
                                    if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                        fke fkeVar = rc7Var2.W;
                                        dc7 a = wc7Var3.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                        hc7 hc7Var4 = cd7Var2.d;
                                        int i5 = rc7Var2.u;
                                        hc7Var4.e = i5;
                                        int i6 = rc7Var2.v;
                                        hc7Var4.f = i6;
                                        hc7Var4.d = pv1.b(i5, i6, a);
                                        cd7Var2.b();
                                        cd7Var2.a(true);
                                        break;
                                    } else {
                                        wc7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                rc7 rc7Var3 = wc7Var3.e;
                                cd7 cd7Var3 = wc7Var3.g0;
                                hc7 hc7Var5 = cd7Var3.d;
                                int i7 = cd7Var3.x;
                                boolean z52 = cd7Var3.b;
                                if (hc7Var5.d != null && !z52) {
                                    hc7Var5.d = null;
                                    rc7Var3.e(false);
                                    wc7Var3.g(false, true);
                                    wc7Var3.l(true);
                                    break;
                                } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i7).r4.f2.f()) {
                                    dc7 a2 = wc7Var3.a(null);
                                    if (a2 != null) {
                                        if (!rc7Var3.w()) {
                                            hc7Var5.e = 0;
                                            int min = Math.min(mk7.w1(i7).r4.f2.f(), pv1.d(a2));
                                            hc7Var5.f = min;
                                            hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                            View b52 = wc7Var3.b();
                                            if (b52 instanceof pd2) {
                                                rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                            }
                                            if (!z52) {
                                                wc7Var3.s.getSwipeBack().e(wc7Var3.M);
                                            }
                                            wc7Var3.g(true, true);
                                            break;
                                        } else {
                                            hc7Var5.e = rc7Var3.u;
                                            hc7Var5.f = rc7Var3.v;
                                            fke fkeVar2 = rc7Var3.W;
                                            hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var3.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                            cd7Var3.b();
                                            cd7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    wc7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                wc7Var3.g0.c(false);
                                break;
                            case 4:
                                wc7Var3.g0.c(false);
                                break;
                            case 5:
                                wc7Var3.g0.a(true);
                                break;
                            case 6:
                                cd7 cd7Var4 = wc7Var3.g0;
                                if (!cd7Var4.b) {
                                    ot1 ot1Var = (ot1) cd7Var4;
                                    ot1Var.a(true);
                                    yv1 yv1Var = ot1Var.L;
                                    yv1Var.K5 = null;
                                    yv1Var.I5 = null;
                                    yv1Var.C5.f(null, null, yv1Var.q6, null);
                                    yv1Var.L6();
                                    break;
                                } else {
                                    ot1 ot1Var2 = (ot1) cd7Var4;
                                    ot1Var2.a(true);
                                    yv1 yv1Var2 = ot1Var2.L;
                                    yv1Var2.I5 = null;
                                    yv1Var2.uc(yv1Var2.K5);
                                    break;
                                }
                            case 7:
                                wc7Var3.g0.c(true);
                                break;
                            case 8:
                                wc7Var3.g0.a(true);
                                break;
                            case 9:
                                ot1 ot1Var3 = (ot1) wc7Var3.g0;
                                ot1Var3.a(true);
                                yv1 yv1Var3 = ot1Var3.L;
                                yv1Var3.C5.d(null, yv1Var3.q6);
                                yv1Var3.L6();
                                break;
                            case 10:
                                wc7Var3.g0.a(true);
                                break;
                            case 11:
                                ot1 ot1Var4 = (ot1) wc7Var3.g0;
                                ot1Var4.a(true);
                                yv1 yv1Var4 = ot1Var4.L;
                                yv1Var4.d6 = null;
                                ts1 ts1Var = yv1Var4.e0;
                                if (ts1Var != null) {
                                    ts1Var.P3 = null;
                                    ts1Var.Q3 = false;
                                }
                                hc7 hc7Var6 = yv1Var4.C5;
                                if (hc7Var6 != null) {
                                    i42 = ((e) yv1Var4).currentAccount;
                                    dc7 dc7Var = yv1Var4.K5;
                                    hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                }
                                yv1Var4.L6();
                                break;
                            case 12:
                                hc7 hc7Var7 = wc7Var3.g0.d;
                                if (hc7Var7.o) {
                                    boolean z6 = !hc7Var7.q;
                                    hc7Var7.q = z6;
                                    wc7Var3.K.a(z6, true);
                                    wc7Var3.L.a(hc7Var7.q, true);
                                    if (wc7Var3.r.e.size() > 0 && (message2 = ((dc7) wc7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = hc7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (wc7Var3.r.f.size() > 0 && (message = ((dc7) wc7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = hc7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    wc7Var3.i();
                                    wc7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                hc7 hc7Var8 = wc7Var3.g0.d;
                                boolean z9 = hc7Var8.r;
                                hc7Var8.r = !z9;
                                wc7Var3.I.a(z9, true);
                                if (wc7Var3.r.e.size() > 0 && (message4 = ((dc7) wc7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = hc7Var8.r;
                                }
                                if (wc7Var3.r.f.size() > 0 && (message3 = ((dc7) wc7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = hc7Var8.r;
                                }
                                wc7Var3.i();
                                wc7Var3.b0 = true;
                                break;
                        }
                    }
                });
                r8.a(a8Var5, euh.o(-1, 48));
                ?? a8Var6 = new a8(1, cd7Var.J, context, false, true);
                a8Var6.k(fj6.M0(z3 ? 2131751283 : 2131751282, r11), R.drawable.msg_delete, r11);
                int i5 = yle.k7;
                int i6 = yle.j7;
                a8Var6.c(i5, i6);
                a8Var6.i(0.12f, i6);
                final byte b8 = 6;
                a8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: kc7
                    public final /* synthetic */ wc7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b42 = b8;
                        wc7 wc7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                wc7Var3.g0.d.d = null;
                                wc7Var3.e.e(false);
                                wc7Var3.g(false, false);
                                wc7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                rc7 rc7Var2 = wc7Var3.e;
                                cd7 cd7Var2 = wc7Var3.g0;
                                if (wc7Var3.a(null) != null) {
                                    if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                        fke fkeVar = rc7Var2.W;
                                        dc7 a = wc7Var3.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                        hc7 hc7Var4 = cd7Var2.d;
                                        int i52 = rc7Var2.u;
                                        hc7Var4.e = i52;
                                        int i62 = rc7Var2.v;
                                        hc7Var4.f = i62;
                                        hc7Var4.d = pv1.b(i52, i62, a);
                                        cd7Var2.b();
                                        cd7Var2.a(true);
                                        break;
                                    } else {
                                        wc7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                rc7 rc7Var3 = wc7Var3.e;
                                cd7 cd7Var3 = wc7Var3.g0;
                                hc7 hc7Var5 = cd7Var3.d;
                                int i7 = cd7Var3.x;
                                boolean z52 = cd7Var3.b;
                                if (hc7Var5.d != null && !z52) {
                                    hc7Var5.d = null;
                                    rc7Var3.e(false);
                                    wc7Var3.g(false, true);
                                    wc7Var3.l(true);
                                    break;
                                } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i7).r4.f2.f()) {
                                    dc7 a2 = wc7Var3.a(null);
                                    if (a2 != null) {
                                        if (!rc7Var3.w()) {
                                            hc7Var5.e = 0;
                                            int min = Math.min(mk7.w1(i7).r4.f2.f(), pv1.d(a2));
                                            hc7Var5.f = min;
                                            hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                            View b52 = wc7Var3.b();
                                            if (b52 instanceof pd2) {
                                                rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                            }
                                            if (!z52) {
                                                wc7Var3.s.getSwipeBack().e(wc7Var3.M);
                                            }
                                            wc7Var3.g(true, true);
                                            break;
                                        } else {
                                            hc7Var5.e = rc7Var3.u;
                                            hc7Var5.f = rc7Var3.v;
                                            fke fkeVar2 = rc7Var3.W;
                                            hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var3.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                            cd7Var3.b();
                                            cd7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    wc7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                wc7Var3.g0.c(false);
                                break;
                            case 4:
                                wc7Var3.g0.c(false);
                                break;
                            case 5:
                                wc7Var3.g0.a(true);
                                break;
                            case 6:
                                cd7 cd7Var4 = wc7Var3.g0;
                                if (!cd7Var4.b) {
                                    ot1 ot1Var = (ot1) cd7Var4;
                                    ot1Var.a(true);
                                    yv1 yv1Var = ot1Var.L;
                                    yv1Var.K5 = null;
                                    yv1Var.I5 = null;
                                    yv1Var.C5.f(null, null, yv1Var.q6, null);
                                    yv1Var.L6();
                                    break;
                                } else {
                                    ot1 ot1Var2 = (ot1) cd7Var4;
                                    ot1Var2.a(true);
                                    yv1 yv1Var2 = ot1Var2.L;
                                    yv1Var2.I5 = null;
                                    yv1Var2.uc(yv1Var2.K5);
                                    break;
                                }
                            case 7:
                                wc7Var3.g0.c(true);
                                break;
                            case 8:
                                wc7Var3.g0.a(true);
                                break;
                            case 9:
                                ot1 ot1Var3 = (ot1) wc7Var3.g0;
                                ot1Var3.a(true);
                                yv1 yv1Var3 = ot1Var3.L;
                                yv1Var3.C5.d(null, yv1Var3.q6);
                                yv1Var3.L6();
                                break;
                            case 10:
                                wc7Var3.g0.a(true);
                                break;
                            case 11:
                                ot1 ot1Var4 = (ot1) wc7Var3.g0;
                                ot1Var4.a(true);
                                yv1 yv1Var4 = ot1Var4.L;
                                yv1Var4.d6 = null;
                                ts1 ts1Var = yv1Var4.e0;
                                if (ts1Var != null) {
                                    ts1Var.P3 = null;
                                    ts1Var.Q3 = false;
                                }
                                hc7 hc7Var6 = yv1Var4.C5;
                                if (hc7Var6 != null) {
                                    i42 = ((e) yv1Var4).currentAccount;
                                    dc7 dc7Var = yv1Var4.K5;
                                    hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                }
                                yv1Var4.L6();
                                break;
                            case 12:
                                hc7 hc7Var7 = wc7Var3.g0.d;
                                if (hc7Var7.o) {
                                    boolean z6 = !hc7Var7.q;
                                    hc7Var7.q = z6;
                                    wc7Var3.K.a(z6, true);
                                    wc7Var3.L.a(hc7Var7.q, true);
                                    if (wc7Var3.r.e.size() > 0 && (message2 = ((dc7) wc7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = hc7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (wc7Var3.r.f.size() > 0 && (message = ((dc7) wc7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = hc7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    wc7Var3.i();
                                    wc7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                hc7 hc7Var8 = wc7Var3.g0.d;
                                boolean z9 = hc7Var8.r;
                                hc7Var8.r = !z9;
                                wc7Var3.I.a(z9, true);
                                if (wc7Var3.r.e.size() > 0 && (message4 = ((dc7) wc7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = hc7Var8.r;
                                }
                                if (wc7Var3.r.f.size() > 0 && (message3 = ((dc7) wc7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = hc7Var8.r;
                                }
                                wc7Var3.i();
                                wc7Var3.b0 = true;
                                break;
                        }
                    }
                });
                r8.a(a8Var6, euh.o(-1, 48));
                context2 = context;
                wc7Var2 = this;
                viewOutlineProvider = r11;
                i2 = wc7Var2.a;
                if (i2 == 1) {
                    wc7Var2.r = hc7Var.b;
                } else if (i2 == 0) {
                    wc7Var2.r = hc7Var.a;
                } else if (i2 == 2) {
                    wc7Var2.r = hc7Var.c;
                }
                m = wc7Var2.e.m(context2);
                wc7Var2.d = m;
                m.setElevation(nm.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                wc7Var2.addView(m, euh.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / nm.p, 0.0f, 0.0f));
                wc7Var2.e.Q(wc7Var2.f);
            }
        }
        hc7Var = hc7Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || hc7Var.b == null) {
            final wc7 wc7Var3 = this;
            wc7Var = wc7Var3;
            if (i == 2) {
                wc7Var = wc7Var3;
                if (hc7Var.c != null) {
                    bd7 bd7Var3 = new bd7(context, R.raw.position_below, fj6.M0(2131748563, null), R.raw.position_above, fj6.M0(2131748559, null), cd7Var.J);
                    wc7Var3.I = bd7Var3;
                    bd7Var3.a(!hc7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(bd7Var3, euh.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    wc7Var3.J = frameLayout3;
                    int i7 = yle.C5;
                    qw9 W2 = yle.W(yle.u0(i7, yc7Var), 0, 0);
                    wme M2 = ane.M(i7);
                    frameLayout3.setBackground(W2);
                    ane.j(frameLayout3, W2, null, M2, yc7Var);
                    bd7 bd7Var4 = new bd7(context, R.raw.media_shrink, fj6.M0(2131748535, null), R.raw.media_enlarge, fj6.M0(2131748534, null), cd7Var.J);
                    wc7Var3.K = bd7Var4;
                    bd7Var4.setBackground(null);
                    bd7Var4.setVisibility(hc7Var.p ? 4 : 0);
                    frameLayout3.addView(bd7Var4, euh.o(-1, 48));
                    bd7 bd7Var5 = new bd7(context, R.raw.media_shrink, fj6.M0(2131748521, null), R.raw.media_enlarge, fj6.M0(2131748520, null), cd7Var.J);
                    wc7Var3.L = bd7Var5;
                    bd7Var5.setBackground(null);
                    bd7Var5.setVisibility(!hc7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(hc7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(bd7Var5, euh.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, euh.o(-1, 48));
                    frameLayout3.setVisibility((!hc7Var.n || hc7Var.o) ? 0 : 8);
                    bd7Var4.a(hc7Var.q, false);
                    bd7Var5.a(hc7Var.q, false);
                    j8 j8Var3 = new j8(context, yc7Var);
                    ane.i(j8Var3, ane.K(0.06f, yle.y8), yc7Var);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var3, euh.o(-1, 8));
                    a8 a8Var7 = new a8(1, cd7Var.J, context, false, false);
                    a8Var7.k(fj6.M0(2131754171, null), R.drawable.msg_select, null);
                    final byte b9 = 10;
                    a8Var7.setOnClickListener(new View.OnClickListener(wc7Var3) { // from class: kc7
                        public final /* synthetic */ wc7 b;

                        {
                            this.b = wc7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b9;
                            wc7 wc7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    wc7Var32.g0.d.d = null;
                                    wc7Var32.e.e(false);
                                    wc7Var32.g(false, false);
                                    wc7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    rc7 rc7Var2 = wc7Var32.e;
                                    cd7 cd7Var2 = wc7Var32.g0;
                                    if (wc7Var32.a(null) != null) {
                                        if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                            fke fkeVar = rc7Var2.W;
                                            dc7 a = wc7Var32.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                            hc7 hc7Var4 = cd7Var2.d;
                                            int i52 = rc7Var2.u;
                                            hc7Var4.e = i52;
                                            int i62 = rc7Var2.v;
                                            hc7Var4.f = i62;
                                            hc7Var4.d = pv1.b(i52, i62, a);
                                            cd7Var2.b();
                                            cd7Var2.a(true);
                                            break;
                                        } else {
                                            wc7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    rc7 rc7Var3 = wc7Var32.e;
                                    cd7 cd7Var3 = wc7Var32.g0;
                                    hc7 hc7Var5 = cd7Var3.d;
                                    int i72 = cd7Var3.x;
                                    boolean z52 = cd7Var3.b;
                                    if (hc7Var5.d != null && !z52) {
                                        hc7Var5.d = null;
                                        rc7Var3.e(false);
                                        wc7Var32.g(false, true);
                                        wc7Var32.l(true);
                                        break;
                                    } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i72).r4.f2.f()) {
                                        dc7 a2 = wc7Var32.a(null);
                                        if (a2 != null) {
                                            if (!rc7Var3.w()) {
                                                hc7Var5.e = 0;
                                                int min = Math.min(mk7.w1(i72).r4.f2.f(), pv1.d(a2));
                                                hc7Var5.f = min;
                                                hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                                View b52 = wc7Var32.b();
                                                if (b52 instanceof pd2) {
                                                    rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                                }
                                                if (!z52) {
                                                    wc7Var32.s.getSwipeBack().e(wc7Var32.M);
                                                }
                                                wc7Var32.g(true, true);
                                                break;
                                            } else {
                                                hc7Var5.e = rc7Var3.u;
                                                hc7Var5.f = rc7Var3.v;
                                                fke fkeVar2 = rc7Var3.W;
                                                hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var32.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                                cd7Var3.b();
                                                cd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wc7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wc7Var32.g0.c(false);
                                    break;
                                case 4:
                                    wc7Var32.g0.c(false);
                                    break;
                                case 5:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 6:
                                    cd7 cd7Var4 = wc7Var32.g0;
                                    if (!cd7Var4.b) {
                                        ot1 ot1Var = (ot1) cd7Var4;
                                        ot1Var.a(true);
                                        yv1 yv1Var = ot1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        ot1 ot1Var2 = (ot1) cd7Var4;
                                        ot1Var2.a(true);
                                        yv1 yv1Var2 = ot1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.uc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    wc7Var32.g0.c(true);
                                    break;
                                case 8:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 9:
                                    ot1 ot1Var3 = (ot1) wc7Var32.g0;
                                    ot1Var3.a(true);
                                    yv1 yv1Var3 = ot1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 11:
                                    ot1 ot1Var4 = (ot1) wc7Var32.g0;
                                    ot1Var4.a(true);
                                    yv1 yv1Var4 = ot1Var4.L;
                                    yv1Var4.d6 = null;
                                    ts1 ts1Var = yv1Var4.e0;
                                    if (ts1Var != null) {
                                        ts1Var.P3 = null;
                                        ts1Var.Q3 = false;
                                    }
                                    hc7 hc7Var6 = yv1Var4.C5;
                                    if (hc7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        dc7 dc7Var = yv1Var4.K5;
                                        hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    hc7 hc7Var7 = wc7Var32.g0.d;
                                    if (hc7Var7.o) {
                                        boolean z6 = !hc7Var7.q;
                                        hc7Var7.q = z6;
                                        wc7Var32.K.a(z6, true);
                                        wc7Var32.L.a(hc7Var7.q, true);
                                        if (wc7Var32.r.e.size() > 0 && (message2 = ((dc7) wc7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = hc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (wc7Var32.r.f.size() > 0 && (message = ((dc7) wc7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = hc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        wc7Var32.i();
                                        wc7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hc7 hc7Var8 = wc7Var32.g0.d;
                                    boolean z9 = hc7Var8.r;
                                    hc7Var8.r = !z9;
                                    wc7Var32.I.a(z9, true);
                                    if (wc7Var32.r.e.size() > 0 && (message4 = ((dc7) wc7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = hc7Var8.r;
                                    }
                                    if (wc7Var32.r.f.size() > 0 && (message3 = ((dc7) wc7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = hc7Var8.r;
                                    }
                                    wc7Var32.i();
                                    wc7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var7, euh.o(-1, 48));
                    a8 a8Var8 = new a8(1, cd7Var.J, context, false, true);
                    context2 = context;
                    a8Var8.k(fj6.M0(2131751284, null), R.drawable.msg_delete, null);
                    int i8 = yle.k7;
                    int i9 = yle.j7;
                    a8Var8.c(i8, i9);
                    final byte b10 = 11;
                    a8Var8.setOnClickListener(new View.OnClickListener(wc7Var3) { // from class: kc7
                        public final /* synthetic */ wc7 b;

                        {
                            this.b = wc7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b10;
                            wc7 wc7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    wc7Var32.g0.d.d = null;
                                    wc7Var32.e.e(false);
                                    wc7Var32.g(false, false);
                                    wc7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    rc7 rc7Var2 = wc7Var32.e;
                                    cd7 cd7Var2 = wc7Var32.g0;
                                    if (wc7Var32.a(null) != null) {
                                        if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                            fke fkeVar = rc7Var2.W;
                                            dc7 a = wc7Var32.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                            hc7 hc7Var4 = cd7Var2.d;
                                            int i52 = rc7Var2.u;
                                            hc7Var4.e = i52;
                                            int i62 = rc7Var2.v;
                                            hc7Var4.f = i62;
                                            hc7Var4.d = pv1.b(i52, i62, a);
                                            cd7Var2.b();
                                            cd7Var2.a(true);
                                            break;
                                        } else {
                                            wc7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    rc7 rc7Var3 = wc7Var32.e;
                                    cd7 cd7Var3 = wc7Var32.g0;
                                    hc7 hc7Var5 = cd7Var3.d;
                                    int i72 = cd7Var3.x;
                                    boolean z52 = cd7Var3.b;
                                    if (hc7Var5.d != null && !z52) {
                                        hc7Var5.d = null;
                                        rc7Var3.e(false);
                                        wc7Var32.g(false, true);
                                        wc7Var32.l(true);
                                        break;
                                    } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i72).r4.f2.f()) {
                                        dc7 a2 = wc7Var32.a(null);
                                        if (a2 != null) {
                                            if (!rc7Var3.w()) {
                                                hc7Var5.e = 0;
                                                int min = Math.min(mk7.w1(i72).r4.f2.f(), pv1.d(a2));
                                                hc7Var5.f = min;
                                                hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                                View b52 = wc7Var32.b();
                                                if (b52 instanceof pd2) {
                                                    rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                                }
                                                if (!z52) {
                                                    wc7Var32.s.getSwipeBack().e(wc7Var32.M);
                                                }
                                                wc7Var32.g(true, true);
                                                break;
                                            } else {
                                                hc7Var5.e = rc7Var3.u;
                                                hc7Var5.f = rc7Var3.v;
                                                fke fkeVar2 = rc7Var3.W;
                                                hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var32.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                                cd7Var3.b();
                                                cd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wc7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wc7Var32.g0.c(false);
                                    break;
                                case 4:
                                    wc7Var32.g0.c(false);
                                    break;
                                case 5:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 6:
                                    cd7 cd7Var4 = wc7Var32.g0;
                                    if (!cd7Var4.b) {
                                        ot1 ot1Var = (ot1) cd7Var4;
                                        ot1Var.a(true);
                                        yv1 yv1Var = ot1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        ot1 ot1Var2 = (ot1) cd7Var4;
                                        ot1Var2.a(true);
                                        yv1 yv1Var2 = ot1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.uc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    wc7Var32.g0.c(true);
                                    break;
                                case 8:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 9:
                                    ot1 ot1Var3 = (ot1) wc7Var32.g0;
                                    ot1Var3.a(true);
                                    yv1 yv1Var3 = ot1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 11:
                                    ot1 ot1Var4 = (ot1) wc7Var32.g0;
                                    ot1Var4.a(true);
                                    yv1 yv1Var4 = ot1Var4.L;
                                    yv1Var4.d6 = null;
                                    ts1 ts1Var = yv1Var4.e0;
                                    if (ts1Var != null) {
                                        ts1Var.P3 = null;
                                        ts1Var.Q3 = false;
                                    }
                                    hc7 hc7Var6 = yv1Var4.C5;
                                    if (hc7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        dc7 dc7Var = yv1Var4.K5;
                                        hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    hc7 hc7Var7 = wc7Var32.g0.d;
                                    if (hc7Var7.o) {
                                        boolean z6 = !hc7Var7.q;
                                        hc7Var7.q = z6;
                                        wc7Var32.K.a(z6, true);
                                        wc7Var32.L.a(hc7Var7.q, true);
                                        if (wc7Var32.r.e.size() > 0 && (message2 = ((dc7) wc7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = hc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (wc7Var32.r.f.size() > 0 && (message = ((dc7) wc7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = hc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        wc7Var32.i();
                                        wc7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hc7 hc7Var8 = wc7Var32.g0.d;
                                    boolean z9 = hc7Var8.r;
                                    hc7Var8.r = !z9;
                                    wc7Var32.I.a(z9, true);
                                    if (wc7Var32.r.e.size() > 0 && (message4 = ((dc7) wc7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = hc7Var8.r;
                                    }
                                    if (wc7Var32.r.f.size() > 0 && (message3 = ((dc7) wc7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = hc7Var8.r;
                                    }
                                    wc7Var32.i();
                                    wc7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    a8Var8.i(0.12f, i9);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var8, euh.o(-1, 48));
                    final byte b11 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(wc7Var3) { // from class: kc7
                        public final /* synthetic */ wc7 b;

                        {
                            this.b = wc7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b11;
                            wc7 wc7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    wc7Var32.g0.d.d = null;
                                    wc7Var32.e.e(false);
                                    wc7Var32.g(false, false);
                                    wc7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    rc7 rc7Var2 = wc7Var32.e;
                                    cd7 cd7Var2 = wc7Var32.g0;
                                    if (wc7Var32.a(null) != null) {
                                        if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                            fke fkeVar = rc7Var2.W;
                                            dc7 a = wc7Var32.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                            hc7 hc7Var4 = cd7Var2.d;
                                            int i52 = rc7Var2.u;
                                            hc7Var4.e = i52;
                                            int i62 = rc7Var2.v;
                                            hc7Var4.f = i62;
                                            hc7Var4.d = pv1.b(i52, i62, a);
                                            cd7Var2.b();
                                            cd7Var2.a(true);
                                            break;
                                        } else {
                                            wc7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    rc7 rc7Var3 = wc7Var32.e;
                                    cd7 cd7Var3 = wc7Var32.g0;
                                    hc7 hc7Var5 = cd7Var3.d;
                                    int i72 = cd7Var3.x;
                                    boolean z52 = cd7Var3.b;
                                    if (hc7Var5.d != null && !z52) {
                                        hc7Var5.d = null;
                                        rc7Var3.e(false);
                                        wc7Var32.g(false, true);
                                        wc7Var32.l(true);
                                        break;
                                    } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i72).r4.f2.f()) {
                                        dc7 a2 = wc7Var32.a(null);
                                        if (a2 != null) {
                                            if (!rc7Var3.w()) {
                                                hc7Var5.e = 0;
                                                int min = Math.min(mk7.w1(i72).r4.f2.f(), pv1.d(a2));
                                                hc7Var5.f = min;
                                                hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                                View b52 = wc7Var32.b();
                                                if (b52 instanceof pd2) {
                                                    rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                                }
                                                if (!z52) {
                                                    wc7Var32.s.getSwipeBack().e(wc7Var32.M);
                                                }
                                                wc7Var32.g(true, true);
                                                break;
                                            } else {
                                                hc7Var5.e = rc7Var3.u;
                                                hc7Var5.f = rc7Var3.v;
                                                fke fkeVar2 = rc7Var3.W;
                                                hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var32.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                                cd7Var3.b();
                                                cd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wc7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wc7Var32.g0.c(false);
                                    break;
                                case 4:
                                    wc7Var32.g0.c(false);
                                    break;
                                case 5:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 6:
                                    cd7 cd7Var4 = wc7Var32.g0;
                                    if (!cd7Var4.b) {
                                        ot1 ot1Var = (ot1) cd7Var4;
                                        ot1Var.a(true);
                                        yv1 yv1Var = ot1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        ot1 ot1Var2 = (ot1) cd7Var4;
                                        ot1Var2.a(true);
                                        yv1 yv1Var2 = ot1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.uc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    wc7Var32.g0.c(true);
                                    break;
                                case 8:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 9:
                                    ot1 ot1Var3 = (ot1) wc7Var32.g0;
                                    ot1Var3.a(true);
                                    yv1 yv1Var3 = ot1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 11:
                                    ot1 ot1Var4 = (ot1) wc7Var32.g0;
                                    ot1Var4.a(true);
                                    yv1 yv1Var4 = ot1Var4.L;
                                    yv1Var4.d6 = null;
                                    ts1 ts1Var = yv1Var4.e0;
                                    if (ts1Var != null) {
                                        ts1Var.P3 = null;
                                        ts1Var.Q3 = false;
                                    }
                                    hc7 hc7Var6 = yv1Var4.C5;
                                    if (hc7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        dc7 dc7Var = yv1Var4.K5;
                                        hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    hc7 hc7Var7 = wc7Var32.g0.d;
                                    if (hc7Var7.o) {
                                        boolean z6 = !hc7Var7.q;
                                        hc7Var7.q = z6;
                                        wc7Var32.K.a(z6, true);
                                        wc7Var32.L.a(hc7Var7.q, true);
                                        if (wc7Var32.r.e.size() > 0 && (message2 = ((dc7) wc7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = hc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (wc7Var32.r.f.size() > 0 && (message = ((dc7) wc7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = hc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        wc7Var32.i();
                                        wc7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hc7 hc7Var8 = wc7Var32.g0.d;
                                    boolean z9 = hc7Var8.r;
                                    hc7Var8.r = !z9;
                                    wc7Var32.I.a(z9, true);
                                    if (wc7Var32.r.e.size() > 0 && (message4 = ((dc7) wc7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = hc7Var8.r;
                                    }
                                    if (wc7Var32.r.f.size() > 0 && (message3 = ((dc7) wc7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = hc7Var8.r;
                                    }
                                    wc7Var32.i();
                                    wc7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    final byte b12 = 13;
                    bd7Var3.setOnClickListener(new View.OnClickListener(wc7Var3) { // from class: kc7
                        public final /* synthetic */ wc7 b;

                        {
                            this.b = wc7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b12;
                            wc7 wc7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    wc7Var32.g0.d.d = null;
                                    wc7Var32.e.e(false);
                                    wc7Var32.g(false, false);
                                    wc7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    rc7 rc7Var2 = wc7Var32.e;
                                    cd7 cd7Var2 = wc7Var32.g0;
                                    if (wc7Var32.a(null) != null) {
                                        if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                            fke fkeVar = rc7Var2.W;
                                            dc7 a = wc7Var32.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                            hc7 hc7Var4 = cd7Var2.d;
                                            int i52 = rc7Var2.u;
                                            hc7Var4.e = i52;
                                            int i62 = rc7Var2.v;
                                            hc7Var4.f = i62;
                                            hc7Var4.d = pv1.b(i52, i62, a);
                                            cd7Var2.b();
                                            cd7Var2.a(true);
                                            break;
                                        } else {
                                            wc7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    rc7 rc7Var3 = wc7Var32.e;
                                    cd7 cd7Var3 = wc7Var32.g0;
                                    hc7 hc7Var5 = cd7Var3.d;
                                    int i72 = cd7Var3.x;
                                    boolean z52 = cd7Var3.b;
                                    if (hc7Var5.d != null && !z52) {
                                        hc7Var5.d = null;
                                        rc7Var3.e(false);
                                        wc7Var32.g(false, true);
                                        wc7Var32.l(true);
                                        break;
                                    } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i72).r4.f2.f()) {
                                        dc7 a2 = wc7Var32.a(null);
                                        if (a2 != null) {
                                            if (!rc7Var3.w()) {
                                                hc7Var5.e = 0;
                                                int min = Math.min(mk7.w1(i72).r4.f2.f(), pv1.d(a2));
                                                hc7Var5.f = min;
                                                hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                                View b52 = wc7Var32.b();
                                                if (b52 instanceof pd2) {
                                                    rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                                }
                                                if (!z52) {
                                                    wc7Var32.s.getSwipeBack().e(wc7Var32.M);
                                                }
                                                wc7Var32.g(true, true);
                                                break;
                                            } else {
                                                hc7Var5.e = rc7Var3.u;
                                                hc7Var5.f = rc7Var3.v;
                                                fke fkeVar2 = rc7Var3.W;
                                                hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var32.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                                cd7Var3.b();
                                                cd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        wc7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    wc7Var32.g0.c(false);
                                    break;
                                case 4:
                                    wc7Var32.g0.c(false);
                                    break;
                                case 5:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 6:
                                    cd7 cd7Var4 = wc7Var32.g0;
                                    if (!cd7Var4.b) {
                                        ot1 ot1Var = (ot1) cd7Var4;
                                        ot1Var.a(true);
                                        yv1 yv1Var = ot1Var.L;
                                        yv1Var.K5 = null;
                                        yv1Var.I5 = null;
                                        yv1Var.C5.f(null, null, yv1Var.q6, null);
                                        yv1Var.L6();
                                        break;
                                    } else {
                                        ot1 ot1Var2 = (ot1) cd7Var4;
                                        ot1Var2.a(true);
                                        yv1 yv1Var2 = ot1Var2.L;
                                        yv1Var2.I5 = null;
                                        yv1Var2.uc(yv1Var2.K5);
                                        break;
                                    }
                                case 7:
                                    wc7Var32.g0.c(true);
                                    break;
                                case 8:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 9:
                                    ot1 ot1Var3 = (ot1) wc7Var32.g0;
                                    ot1Var3.a(true);
                                    yv1 yv1Var3 = ot1Var3.L;
                                    yv1Var3.C5.d(null, yv1Var3.q6);
                                    yv1Var3.L6();
                                    break;
                                case 10:
                                    wc7Var32.g0.a(true);
                                    break;
                                case 11:
                                    ot1 ot1Var4 = (ot1) wc7Var32.g0;
                                    ot1Var4.a(true);
                                    yv1 yv1Var4 = ot1Var4.L;
                                    yv1Var4.d6 = null;
                                    ts1 ts1Var = yv1Var4.e0;
                                    if (ts1Var != null) {
                                        ts1Var.P3 = null;
                                        ts1Var.Q3 = false;
                                    }
                                    hc7 hc7Var6 = yv1Var4.C5;
                                    if (hc7Var6 != null) {
                                        i42 = ((e) yv1Var4).currentAccount;
                                        dc7 dc7Var = yv1Var4.K5;
                                        hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                                    }
                                    yv1Var4.L6();
                                    break;
                                case 12:
                                    hc7 hc7Var7 = wc7Var32.g0.d;
                                    if (hc7Var7.o) {
                                        boolean z6 = !hc7Var7.q;
                                        hc7Var7.q = z6;
                                        wc7Var32.K.a(z6, true);
                                        wc7Var32.L.a(hc7Var7.q, true);
                                        if (wc7Var32.r.e.size() > 0 && (message2 = ((dc7) wc7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = hc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (wc7Var32.r.f.size() > 0 && (message = ((dc7) wc7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = hc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        wc7Var32.i();
                                        wc7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    hc7 hc7Var8 = wc7Var32.g0.d;
                                    boolean z9 = hc7Var8.r;
                                    hc7Var8.r = !z9;
                                    wc7Var32.I.a(z9, true);
                                    if (wc7Var32.r.e.size() > 0 && (message4 = ((dc7) wc7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = hc7Var8.r;
                                    }
                                    if (wc7Var32.r.f.size() > 0 && (message3 = ((dc7) wc7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = hc7Var8.r;
                                    }
                                    wc7Var32.i();
                                    wc7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    wc7Var2 = wc7Var3;
                    i2 = wc7Var2.a;
                    if (i2 == 1) {
                    }
                    m = wc7Var2.e.m(context2);
                    wc7Var2.d = m;
                    m.setElevation(nm.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    wc7Var2.addView(m, euh.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / nm.p, 0.0f, 0.0f));
                    wc7Var2.e.Q(wc7Var2.f);
                }
            }
        } else {
            if (!t9f.h(cd7Var.x).p()) {
                for (int i10 = 0; i10 < hc7Var.b.e.size(); i10++) {
                    if (((dc7) hc7Var.b.e.get(i10)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            final byte b13 = 7;
            bd7 bd7Var6 = new bd7(context, R.raw.name_hide, fj6.M0(hc7Var.j ? 2131744855 : 2131744854, null), R.raw.name_show, fj6.M0(hc7Var.j ? 2131748951 : 2131748950, null), cd7Var.J);
            this.s.a(bd7Var6, euh.o(-1, 48));
            if (hc7Var.g) {
                bd7Var = bd7Var6;
                bd7 bd7Var7 = new bd7(context, R.raw.caption_hide, fj6.M0(2131744867, null), R.raw.caption_show, fj6.M0(2131748963, null), cd7Var.J);
                bd7Var7.a(hc7Var.l, false);
                this.s.a(bd7Var7, euh.o(-1, 48));
                bd7Var2 = bd7Var7;
            } else {
                bd7Var = bd7Var6;
                bd7Var2 = null;
            }
            a8 a8Var9 = new a8(0, cd7Var.J, context, true, false);
            a8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: kc7
                public final /* synthetic */ wc7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b42 = b13;
                    wc7 wc7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            wc7Var32.g0.d.d = null;
                            wc7Var32.e.e(false);
                            wc7Var32.g(false, false);
                            wc7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            rc7 rc7Var2 = wc7Var32.e;
                            cd7 cd7Var2 = wc7Var32.g0;
                            if (wc7Var32.a(null) != null) {
                                if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                    fke fkeVar = rc7Var2.W;
                                    dc7 a = wc7Var32.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                    hc7 hc7Var4 = cd7Var2.d;
                                    int i52 = rc7Var2.u;
                                    hc7Var4.e = i52;
                                    int i62 = rc7Var2.v;
                                    hc7Var4.f = i62;
                                    hc7Var4.d = pv1.b(i52, i62, a);
                                    cd7Var2.b();
                                    cd7Var2.a(true);
                                    break;
                                } else {
                                    wc7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            rc7 rc7Var3 = wc7Var32.e;
                            cd7 cd7Var3 = wc7Var32.g0;
                            hc7 hc7Var5 = cd7Var3.d;
                            int i72 = cd7Var3.x;
                            boolean z52 = cd7Var3.b;
                            if (hc7Var5.d != null && !z52) {
                                hc7Var5.d = null;
                                rc7Var3.e(false);
                                wc7Var32.g(false, true);
                                wc7Var32.l(true);
                                break;
                            } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i72).r4.f2.f()) {
                                dc7 a2 = wc7Var32.a(null);
                                if (a2 != null) {
                                    if (!rc7Var3.w()) {
                                        hc7Var5.e = 0;
                                        int min = Math.min(mk7.w1(i72).r4.f2.f(), pv1.d(a2));
                                        hc7Var5.f = min;
                                        hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                        View b52 = wc7Var32.b();
                                        if (b52 instanceof pd2) {
                                            rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                        }
                                        if (!z52) {
                                            wc7Var32.s.getSwipeBack().e(wc7Var32.M);
                                        }
                                        wc7Var32.g(true, true);
                                        break;
                                    } else {
                                        hc7Var5.e = rc7Var3.u;
                                        hc7Var5.f = rc7Var3.v;
                                        fke fkeVar2 = rc7Var3.W;
                                        hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var32.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                        cd7Var3.b();
                                        cd7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                wc7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            wc7Var32.g0.c(false);
                            break;
                        case 4:
                            wc7Var32.g0.c(false);
                            break;
                        case 5:
                            wc7Var32.g0.a(true);
                            break;
                        case 6:
                            cd7 cd7Var4 = wc7Var32.g0;
                            if (!cd7Var4.b) {
                                ot1 ot1Var = (ot1) cd7Var4;
                                ot1Var.a(true);
                                yv1 yv1Var = ot1Var.L;
                                yv1Var.K5 = null;
                                yv1Var.I5 = null;
                                yv1Var.C5.f(null, null, yv1Var.q6, null);
                                yv1Var.L6();
                                break;
                            } else {
                                ot1 ot1Var2 = (ot1) cd7Var4;
                                ot1Var2.a(true);
                                yv1 yv1Var2 = ot1Var2.L;
                                yv1Var2.I5 = null;
                                yv1Var2.uc(yv1Var2.K5);
                                break;
                            }
                        case 7:
                            wc7Var32.g0.c(true);
                            break;
                        case 8:
                            wc7Var32.g0.a(true);
                            break;
                        case 9:
                            ot1 ot1Var3 = (ot1) wc7Var32.g0;
                            ot1Var3.a(true);
                            yv1 yv1Var3 = ot1Var3.L;
                            yv1Var3.C5.d(null, yv1Var3.q6);
                            yv1Var3.L6();
                            break;
                        case 10:
                            wc7Var32.g0.a(true);
                            break;
                        case 11:
                            ot1 ot1Var4 = (ot1) wc7Var32.g0;
                            ot1Var4.a(true);
                            yv1 yv1Var4 = ot1Var4.L;
                            yv1Var4.d6 = null;
                            ts1 ts1Var = yv1Var4.e0;
                            if (ts1Var != null) {
                                ts1Var.P3 = null;
                                ts1Var.Q3 = false;
                            }
                            hc7 hc7Var6 = yv1Var4.C5;
                            if (hc7Var6 != null) {
                                i42 = ((e) yv1Var4).currentAccount;
                                dc7 dc7Var = yv1Var4.K5;
                                hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                            }
                            yv1Var4.L6();
                            break;
                        case 12:
                            hc7 hc7Var7 = wc7Var32.g0.d;
                            if (hc7Var7.o) {
                                boolean z6 = !hc7Var7.q;
                                hc7Var7.q = z6;
                                wc7Var32.K.a(z6, true);
                                wc7Var32.L.a(hc7Var7.q, true);
                                if (wc7Var32.r.e.size() > 0 && (message2 = ((dc7) wc7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = hc7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (wc7Var32.r.f.size() > 0 && (message = ((dc7) wc7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = hc7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                wc7Var32.i();
                                wc7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            hc7 hc7Var8 = wc7Var32.g0.d;
                            boolean z9 = hc7Var8.r;
                            hc7Var8.r = !z9;
                            wc7Var32.I.a(z9, true);
                            if (wc7Var32.r.e.size() > 0 && (message4 = ((dc7) wc7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = hc7Var8.r;
                            }
                            if (wc7Var32.r.f.size() > 0 && (message3 = ((dc7) wc7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = hc7Var8.r;
                            }
                            wc7Var32.i();
                            wc7Var32.b0 = true;
                            break;
                    }
                }
            });
            a8Var9.k(fj6.M0(2131752475, null), R.drawable.msg_forward_replace, null);
            this.s.a(a8Var9, euh.o(-1, 48));
            j8 j8Var4 = new j8(context, yc7Var);
            ane.i(j8Var4, ane.K(0.06f, yle.y8), yc7Var);
            j8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b14 = 8;
            this.s.a(j8Var4, euh.o(-1, 8));
            a8 a8Var10 = new a8(1, cd7Var.J, context, false, false);
            a8Var10.k(fj6.M0(2131754171, null), R.drawable.msg_select, null);
            a8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: kc7
                public final /* synthetic */ wc7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b42 = b14;
                    wc7 wc7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            wc7Var32.g0.d.d = null;
                            wc7Var32.e.e(false);
                            wc7Var32.g(false, false);
                            wc7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            rc7 rc7Var2 = wc7Var32.e;
                            cd7 cd7Var2 = wc7Var32.g0;
                            if (wc7Var32.a(null) != null) {
                                if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                    fke fkeVar = rc7Var2.W;
                                    dc7 a = wc7Var32.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                    hc7 hc7Var4 = cd7Var2.d;
                                    int i52 = rc7Var2.u;
                                    hc7Var4.e = i52;
                                    int i62 = rc7Var2.v;
                                    hc7Var4.f = i62;
                                    hc7Var4.d = pv1.b(i52, i62, a);
                                    cd7Var2.b();
                                    cd7Var2.a(true);
                                    break;
                                } else {
                                    wc7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            rc7 rc7Var3 = wc7Var32.e;
                            cd7 cd7Var3 = wc7Var32.g0;
                            hc7 hc7Var5 = cd7Var3.d;
                            int i72 = cd7Var3.x;
                            boolean z52 = cd7Var3.b;
                            if (hc7Var5.d != null && !z52) {
                                hc7Var5.d = null;
                                rc7Var3.e(false);
                                wc7Var32.g(false, true);
                                wc7Var32.l(true);
                                break;
                            } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i72).r4.f2.f()) {
                                dc7 a2 = wc7Var32.a(null);
                                if (a2 != null) {
                                    if (!rc7Var3.w()) {
                                        hc7Var5.e = 0;
                                        int min = Math.min(mk7.w1(i72).r4.f2.f(), pv1.d(a2));
                                        hc7Var5.f = min;
                                        hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                        View b52 = wc7Var32.b();
                                        if (b52 instanceof pd2) {
                                            rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                        }
                                        if (!z52) {
                                            wc7Var32.s.getSwipeBack().e(wc7Var32.M);
                                        }
                                        wc7Var32.g(true, true);
                                        break;
                                    } else {
                                        hc7Var5.e = rc7Var3.u;
                                        hc7Var5.f = rc7Var3.v;
                                        fke fkeVar2 = rc7Var3.W;
                                        hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var32.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                        cd7Var3.b();
                                        cd7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                wc7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            wc7Var32.g0.c(false);
                            break;
                        case 4:
                            wc7Var32.g0.c(false);
                            break;
                        case 5:
                            wc7Var32.g0.a(true);
                            break;
                        case 6:
                            cd7 cd7Var4 = wc7Var32.g0;
                            if (!cd7Var4.b) {
                                ot1 ot1Var = (ot1) cd7Var4;
                                ot1Var.a(true);
                                yv1 yv1Var = ot1Var.L;
                                yv1Var.K5 = null;
                                yv1Var.I5 = null;
                                yv1Var.C5.f(null, null, yv1Var.q6, null);
                                yv1Var.L6();
                                break;
                            } else {
                                ot1 ot1Var2 = (ot1) cd7Var4;
                                ot1Var2.a(true);
                                yv1 yv1Var2 = ot1Var2.L;
                                yv1Var2.I5 = null;
                                yv1Var2.uc(yv1Var2.K5);
                                break;
                            }
                        case 7:
                            wc7Var32.g0.c(true);
                            break;
                        case 8:
                            wc7Var32.g0.a(true);
                            break;
                        case 9:
                            ot1 ot1Var3 = (ot1) wc7Var32.g0;
                            ot1Var3.a(true);
                            yv1 yv1Var3 = ot1Var3.L;
                            yv1Var3.C5.d(null, yv1Var3.q6);
                            yv1Var3.L6();
                            break;
                        case 10:
                            wc7Var32.g0.a(true);
                            break;
                        case 11:
                            ot1 ot1Var4 = (ot1) wc7Var32.g0;
                            ot1Var4.a(true);
                            yv1 yv1Var4 = ot1Var4.L;
                            yv1Var4.d6 = null;
                            ts1 ts1Var = yv1Var4.e0;
                            if (ts1Var != null) {
                                ts1Var.P3 = null;
                                ts1Var.Q3 = false;
                            }
                            hc7 hc7Var6 = yv1Var4.C5;
                            if (hc7Var6 != null) {
                                i42 = ((e) yv1Var4).currentAccount;
                                dc7 dc7Var = yv1Var4.K5;
                                hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                            }
                            yv1Var4.L6();
                            break;
                        case 12:
                            hc7 hc7Var7 = wc7Var32.g0.d;
                            if (hc7Var7.o) {
                                boolean z6 = !hc7Var7.q;
                                hc7Var7.q = z6;
                                wc7Var32.K.a(z6, true);
                                wc7Var32.L.a(hc7Var7.q, true);
                                if (wc7Var32.r.e.size() > 0 && (message2 = ((dc7) wc7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = hc7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (wc7Var32.r.f.size() > 0 && (message = ((dc7) wc7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = hc7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                wc7Var32.i();
                                wc7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            hc7 hc7Var8 = wc7Var32.g0.d;
                            boolean z9 = hc7Var8.r;
                            hc7Var8.r = !z9;
                            wc7Var32.I.a(z9, true);
                            if (wc7Var32.r.e.size() > 0 && (message4 = ((dc7) wc7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = hc7Var8.r;
                            }
                            if (wc7Var32.r.f.size() > 0 && (message3 = ((dc7) wc7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = hc7Var8.r;
                            }
                            wc7Var32.i();
                            wc7Var32.b0 = true;
                            break;
                    }
                }
            });
            this.s.a(a8Var10, euh.o(-1, 48));
            a8 a8Var11 = new a8(1, cd7Var.J, context, false, true);
            a8Var11.k(fj6.M0(2131751285, null), R.drawable.msg_delete, null);
            int i11 = yle.k7;
            int i12 = yle.j7;
            a8Var11.c(i11, i12);
            final byte b15 = 9;
            a8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: kc7
                public final /* synthetic */ wc7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b42 = b15;
                    wc7 wc7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            wc7Var32.g0.d.d = null;
                            wc7Var32.e.e(false);
                            wc7Var32.g(false, false);
                            wc7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            rc7 rc7Var2 = wc7Var32.e;
                            cd7 cd7Var2 = wc7Var32.g0;
                            if (wc7Var32.a(null) != null) {
                                if (rc7Var2.v - rc7Var2.u <= mk7.w1(cd7Var2.x).r4.f2.f()) {
                                    fke fkeVar = rc7Var2.W;
                                    dc7 a = wc7Var32.a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                                    hc7 hc7Var4 = cd7Var2.d;
                                    int i52 = rc7Var2.u;
                                    hc7Var4.e = i52;
                                    int i62 = rc7Var2.v;
                                    hc7Var4.f = i62;
                                    hc7Var4.d = pv1.b(i52, i62, a);
                                    cd7Var2.b();
                                    cd7Var2.a(true);
                                    break;
                                } else {
                                    wc7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            rc7 rc7Var3 = wc7Var32.e;
                            cd7 cd7Var3 = wc7Var32.g0;
                            hc7 hc7Var5 = cd7Var3.d;
                            int i72 = cd7Var3.x;
                            boolean z52 = cd7Var3.b;
                            if (hc7Var5.d != null && !z52) {
                                hc7Var5.d = null;
                                rc7Var3.e(false);
                                wc7Var32.g(false, true);
                                wc7Var32.l(true);
                                break;
                            } else if (rc7Var3.v - rc7Var3.u <= mk7.w1(i72).r4.f2.f()) {
                                dc7 a2 = wc7Var32.a(null);
                                if (a2 != null) {
                                    if (!rc7Var3.w()) {
                                        hc7Var5.e = 0;
                                        int min = Math.min(mk7.w1(i72).r4.f2.f(), pv1.d(a2));
                                        hc7Var5.f = min;
                                        hc7Var5.d = pv1.b(hc7Var5.e, min, a2);
                                        View b52 = wc7Var32.b();
                                        if (b52 instanceof pd2) {
                                            rc7Var3.a0((pd2) b52, hc7Var5.e, hc7Var5.f);
                                        }
                                        if (!z52) {
                                            wc7Var32.s.getSwipeBack().e(wc7Var32.M);
                                        }
                                        wc7Var32.g(true, true);
                                        break;
                                    } else {
                                        hc7Var5.e = rc7Var3.u;
                                        hc7Var5.f = rc7Var3.v;
                                        fke fkeVar2 = rc7Var3.W;
                                        hc7Var5.d = pv1.b(hc7Var5.e, hc7Var5.f, wc7Var32.a(fkeVar2 != null ? ((pd2) fkeVar2).getMessageObject() : null));
                                        cd7Var3.b();
                                        cd7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                wc7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            wc7Var32.g0.c(false);
                            break;
                        case 4:
                            wc7Var32.g0.c(false);
                            break;
                        case 5:
                            wc7Var32.g0.a(true);
                            break;
                        case 6:
                            cd7 cd7Var4 = wc7Var32.g0;
                            if (!cd7Var4.b) {
                                ot1 ot1Var = (ot1) cd7Var4;
                                ot1Var.a(true);
                                yv1 yv1Var = ot1Var.L;
                                yv1Var.K5 = null;
                                yv1Var.I5 = null;
                                yv1Var.C5.f(null, null, yv1Var.q6, null);
                                yv1Var.L6();
                                break;
                            } else {
                                ot1 ot1Var2 = (ot1) cd7Var4;
                                ot1Var2.a(true);
                                yv1 yv1Var2 = ot1Var2.L;
                                yv1Var2.I5 = null;
                                yv1Var2.uc(yv1Var2.K5);
                                break;
                            }
                        case 7:
                            wc7Var32.g0.c(true);
                            break;
                        case 8:
                            wc7Var32.g0.a(true);
                            break;
                        case 9:
                            ot1 ot1Var3 = (ot1) wc7Var32.g0;
                            ot1Var3.a(true);
                            yv1 yv1Var3 = ot1Var3.L;
                            yv1Var3.C5.d(null, yv1Var3.q6);
                            yv1Var3.L6();
                            break;
                        case 10:
                            wc7Var32.g0.a(true);
                            break;
                        case 11:
                            ot1 ot1Var4 = (ot1) wc7Var32.g0;
                            ot1Var4.a(true);
                            yv1 yv1Var4 = ot1Var4.L;
                            yv1Var4.d6 = null;
                            ts1 ts1Var = yv1Var4.e0;
                            if (ts1Var != null) {
                                ts1Var.P3 = null;
                                ts1Var.Q3 = false;
                            }
                            hc7 hc7Var6 = yv1Var4.C5;
                            if (hc7Var6 != null) {
                                i42 = ((e) yv1Var4).currentAccount;
                                dc7 dc7Var = yv1Var4.K5;
                                hc7Var6.e(i42, null, null, dc7Var == yv1Var4.q4 ? null : dc7Var, yv1Var4.I5, yv1Var4.M5);
                            }
                            yv1Var4.L6();
                            break;
                        case 12:
                            hc7 hc7Var7 = wc7Var32.g0.d;
                            if (hc7Var7.o) {
                                boolean z6 = !hc7Var7.q;
                                hc7Var7.q = z6;
                                wc7Var32.K.a(z6, true);
                                wc7Var32.L.a(hc7Var7.q, true);
                                if (wc7Var32.r.e.size() > 0 && (message2 = ((dc7) wc7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = hc7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (wc7Var32.r.f.size() > 0 && (message = ((dc7) wc7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = hc7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                wc7Var32.i();
                                wc7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            hc7 hc7Var8 = wc7Var32.g0.d;
                            boolean z9 = hc7Var8.r;
                            hc7Var8.r = !z9;
                            wc7Var32.I.a(z9, true);
                            if (wc7Var32.r.e.size() > 0 && (message4 = ((dc7) wc7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = hc7Var8.r;
                            }
                            if (wc7Var32.r.f.size() > 0 && (message3 = ((dc7) wc7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = hc7Var8.r;
                            }
                            wc7Var32.i();
                            wc7Var32.b0 = true;
                            break;
                    }
                }
            });
            a8Var11.i(0.12f, i12);
            this.s.a(a8Var11, euh.o(-1, 48));
            bd7 bd7Var8 = bd7Var;
            bd7Var8.a(hc7Var.k, false);
            bd7 bd7Var9 = bd7Var2;
            wc7 wc7Var4 = this;
            bd7Var8.setOnClickListener(new pc7(this, z, context, bd7Var9, bd7Var8, (byte) 0));
            wc7Var = wc7Var4;
            if (bd7Var9 != null) {
                bd7Var9.setOnClickListener(new l35(wc7Var4, bd7Var9, bd7Var8, (byte) 8));
                wc7Var = wc7Var4;
            }
        }
        context2 = context;
        wc7Var2 = wc7Var;
        i2 = wc7Var2.a;
        if (i2 == 1) {
        }
        m = wc7Var2.e.m(context2);
        wc7Var2.d = m;
        m.setElevation(nm.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        wc7Var2.addView(m, euh.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / nm.p, 0.0f, 0.0f));
        wc7Var2.e.Q(wc7Var2.f);
    }

    public final dc7 a(dc7 dc7Var) {
        xb7 xb7Var;
        hc7 hc7Var = this.g0.d;
        fc7 fc7Var = hc7Var.a;
        if (fc7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = fc7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (xb7Var = (xb7) hc7Var.a.d.valueAt(0)) == null) {
            return (dc7) hc7Var.a.e.get(0);
        }
        if (xb7Var.i) {
            if (dc7Var != null) {
                return dc7Var;
            }
            pv1 pv1Var = hc7Var.d;
            if (pv1Var != null) {
                return pv1Var.a;
            }
        }
        return xb7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        dc7 a = a(null);
        if (a != null) {
            while (true) {
                ov ovVar = this.f;
                if (i >= ovVar.getChildCount()) {
                    break;
                }
                childAt = ovVar.getChildAt(i);
                er5 er5Var = (er5) childAt;
                i = (er5Var.getMessageObject() == null || !(er5Var.getMessageObject() == a || er5Var.getMessageObject().j1() == a.j1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final xb7 c(dc7 dc7Var) {
        if (dc7Var.h1() == 0) {
            return null;
        }
        xb7 xb7Var = (xb7) this.r.d.get(dc7Var.h1());
        if (xb7Var == null || (xb7Var.d.size() > 1 && xb7Var.e(dc7Var) != null)) {
            return xb7Var;
        }
        return null;
    }

    public final boolean d(pd2 pd2Var) {
        dc7 a;
        if (pd2Var == null || pd2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return pd2Var.getMessageObject() == a || pd2Var.getMessageObject().j1() == a.j1();
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        qa1 qa1Var = this.b;
        jc7 jc7Var = this.c;
        if (z) {
            jc7Var.setTranslationY(0.0f);
            qa1Var.invalidateOutline();
            qa1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            jc7Var.setTranslationY(i);
            qa1Var.invalidateOutline();
            qa1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + qa1Var.getMeasuredHeight()) - nm.M(2.0f));
        }
        float x = qa1Var.getX();
        jke jkeVar = this.d;
        jkeVar.setTranslationX(x);
        jkeVar.setTranslationY(qa1Var.getY());
    }

    public final void f() {
        cd7 cd7Var = this.g0;
        new v41(cd7Var, cd7Var.J).I(R.raw.error, fj6.M0(2131745968, null), fj6.M0(2131745967, null)).j();
    }

    public final void g(boolean z, boolean z2) {
        if (this.g0.b) {
            z = false;
        }
        if (z2 && this.S == z) {
            return;
        }
        this.S = z;
        AnimatorSet animatorSet = this.T;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.T = null;
        }
        a8 a8Var = this.H;
        a8 a8Var2 = this.y;
        qc7 qc7Var = this.x;
        qc7 qc7Var2 = this.w;
        if (!z2) {
            if (qc7Var2 != null) {
                qc7Var2.setAlpha(!z ? 1.0f : 0.0f);
                qc7Var2.setVisibility(!z ? 0 : 4);
            }
            if (qc7Var != null) {
                qc7Var.setAlpha(z ? 1.0f : 0.0f);
                qc7Var.setVisibility(z ? 0 : 4);
            }
            if (a8Var2 != null) {
                a8Var2.setAlpha(!z ? 1.0f : 0.0f);
                a8Var2.setVisibility(!z ? 0 : 4);
            }
            if (a8Var != null) {
                a8Var.setAlpha(z ? 1.0f : 0.0f);
                a8Var.setVisibility(z ? 0 : 4);
                return;
            }
            return;
        }
        this.T = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        if (qc7Var2 != null) {
            qc7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(qc7Var2, (Property<qc7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (qc7Var != null) {
            qc7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(qc7Var, (Property<qc7, Float>) property, z ? 1.0f : 0.0f));
        }
        if (a8Var2 != null) {
            a8Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(a8Var2, (Property<a8, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (a8Var != null) {
            a8Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(a8Var, (Property<a8, Float>) property, z ? 1.0f : 0.0f));
        }
        this.T.playTogether(arrayList);
        this.T.setDuration(360L);
        this.T.setInterpolator(i63.h);
        this.T.addListener(new wl4(this, z, (byte) 13));
        this.T.start();
    }

    public final void h(pd2 pd2Var) {
        URLSpan uRLSpan;
        d5d d5dVar;
        if (this.a == 2) {
            hc7 hc7Var = this.g0.d;
            if (!hc7Var.n && (uRLSpan = hc7Var.w) != null && (d5dVar = hc7Var.v) != null && !(d5dVar instanceof j5d)) {
                pd2Var.I3(uRLSpan);
                return;
            }
        }
        pd2Var.I3(null);
    }

    public final void i() {
        int i;
        cd7 cd7Var = this.g0;
        hc7 hc7Var = cd7Var.d;
        tc7 tc7Var = this.h;
        if (tc7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            dc7 dc7Var = (dc7) this.r.f.get(i2);
            dc7Var.M1 = true;
            dc7Var.i2 = cd7Var.a;
            boolean z = hc7Var.k;
            TLRPC.Message message = dc7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                dc7Var.h2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                dc7Var.h2 = false;
            }
            if (this.a == 2) {
                d5d d5dVar = hc7Var.v;
                if (d5dVar != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != d5dVar) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = dc7Var.k.media;
                        messageMedia2.webpage = hc7Var.v;
                        boolean z2 = hc7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        dc7Var.y = null;
                        dc7Var.p0();
                        dc7Var.p0 = null;
                        dc7Var.q0 = null;
                        dc7Var.n0 = null;
                        dc7Var.o0 = null;
                        dc7Var.s0(true);
                        dc7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (hc7Var.l) {
                dc7Var.z = null;
            } else {
                dc7Var.l0();
            }
            if (dc7Var.g4()) {
                gc7 gc7Var = (gc7) dc7Var.k.media;
                gc7Var.results.total_voters = hc7Var.l ? 0 : gc7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((hmc) this.r.h.get(i3)).chosen = !hc7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            tc7Var.U((xb7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        cd7 cd7Var = this.g0;
        boolean z = cd7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ov ovVar = this.f;
        if (z) {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(nm.M(8.0f) + ovVar.getMeasuredWidth());
        } else {
            int measuredHeight = ovVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < ovVar.getChildCount(); i3++) {
                View childAt = ovVar.getChildAt(i3);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            fc7 fc7Var = this.r;
            if (fc7Var == null || i2 == 0 || i2 > fc7Var.f.size()) {
                this.V = 0;
            } else {
                int d = h50.d(4.0f, measuredHeight, 0);
                this.V = d;
                this.V = Math.min(((ovVar.getMeasuredHeight() - this.V) + d) - ((int) ((((nm.q.y - (Build.VERSION.SDK_INT >= 35 ? nm.n : 0)) * 0.8f) - this.d0) - nm.M(8.0f))), this.V);
            }
            float x = oq1.x(getMeasuredHeight() - nm.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - nm.M(8.0f)), 2.0f, nm.M(8.0f)) - this.V;
            this.W = x;
            if (x > nm.M(8.0f)) {
                this.W = nm.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        }
        if (this.O) {
            float f2 = this.W;
            int i4 = this.V;
            this.a0 = i4;
            e(f2, i4);
            return;
        }
        if (this.V == i && this.W == f) {
            return;
        }
        ValueAnimator valueAnimator = cd7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        cd7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: lc7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                wc7 wc7Var = wc7.this;
                int i5 = (int) ((wc7Var.V * floatValue) + (i * f3));
                wc7Var.a0 = i5;
                wc7Var.e((wc7Var.W * floatValue) + (f * f3), i5);
            }
        });
        cd7Var.h.setDuration(250L);
        cd7Var.h.setInterpolator(rc2.V);
        cd7Var.h.addListener(new ui4((Object) this, (byte) 28));
        nm.i3(cd7Var.H, 50L);
        this.a0 = i;
        e(f, i);
    }

    public final void k() {
        dc7 dc7Var;
        cd7 cd7Var = this.g0;
        hc7 hc7Var = cd7Var.d;
        if (this.a == 0) {
            rc7 rc7Var = this.e;
            if (rc7Var.v - rc7Var.u <= mk7.w1(cd7Var.x).r4.f2.f()) {
                fke fkeVar = rc7Var.W;
                dc7 a = a(fkeVar != null ? ((pd2) fkeVar).getMessageObject() : null);
                if (hc7Var.d != null && rc7Var.w()) {
                    hc7Var.e = rc7Var.u;
                    hc7Var.f = rc7Var.v;
                    if (a != null) {
                        pv1 pv1Var = hc7Var.d;
                        if (pv1Var.m || (dc7Var = pv1Var.a) == null || dc7Var.j1() != a.j1()) {
                            hc7Var.d = pv1.b(hc7Var.e, hc7Var.f, a);
                            cd7Var.b();
                        }
                    }
                }
                rc7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        cd7 cd7Var = this.g0;
        k2d k2dVar = cd7Var.n;
        hc7 hc7Var = cd7Var.d;
        bxb bxbVar = cd7Var.r;
        jc7 jc7Var = this.c;
        int i = this.a;
        if (i == 1) {
            fc7 fc7Var = hc7Var.b;
            jc7Var.b(fj6.G(fc7Var == null ? 0 : fc7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            jc7Var.a(!hc7Var.h ? hc7Var.m ? k2dVar != null ? fj6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, jx2.m(0, k2dVar.first_name, k2dVar.last_name)) : (!qe2.T(bxbVar) || bxbVar.megagroup) ? fj6.M0(2131750495, null) : fj6.M0(2131750496, null) : k2dVar != null ? fj6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, jx2.m(0, k2dVar.first_name, k2dVar.last_name)) : (!qe2.T(bxbVar) || bxbVar.megagroup) ? fj6.M0(2131750498, null) : fj6.M0(2131750499, null) : !hc7Var.k ? k2dVar != null ? fj6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, jx2.m(0, k2dVar.first_name, k2dVar.last_name)) : (!qe2.T(bxbVar) || bxbVar.megagroup) ? fj6.M0(2131750495, null) : fj6.M0(2131750496, null) : k2dVar != null ? fj6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, jx2.m(0, k2dVar.first_name, k2dVar.last_name)) : (!qe2.T(bxbVar) || bxbVar.megagroup) ? fj6.M0(2131750498, null) : fj6.M0(2131750499, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    jc7Var.b(fj6.M0(2131748154, null), z);
                    jc7Var.a(fj6.M0(2131748155, null), z);
                    return;
                }
                return;
            }
            if (hc7Var.d == null || !hc7Var.a.j) {
                jc7Var.b(fj6.M0(2131748151, null), z);
                jc7Var.a(hc7Var.a.j ? fj6.M0(2131748152, null) : "", z);
            } else {
                jc7Var.b(fj6.M0(2131746413, null), z);
                jc7Var.a(fj6.M0(2131746412, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            nm.e0(this.f, new mc7(this, (byte) 0));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.f0 = true;
        this.O = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.O = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        cd7 cd7Var = this.g0;
        cd7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = cd7Var.w;
        qa1 qa1Var = this.b;
        if (z2) {
            qa1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) qa1Var.getLayoutParams()).topMargin = nm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) qa1Var.getLayoutParams()).bottomMargin = nm.M(8.0f);
            qa1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(nm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) qa1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) qa1Var.getLayoutParams()).bottomMargin = 0;
            qa1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - nm.M(6.0f)) - this.d0;
            if (qa1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                qa1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            qa1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - qa1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                dc7 dc7Var = (dc7) this.r.f.get(i4);
                dc7Var.e2 = cd7Var.w ? qa1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - nm.M(16.0f);
                dc7Var.S1 = false;
                dc7Var.M1 = true;
                vs vsVar = this.n;
                if (vsVar != null) {
                    vsVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size;
        super.onMeasure(i, i2);
    }
}
