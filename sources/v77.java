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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v77 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final a8 E;
    public final a87 F;
    public final FrameLayout G;
    public final a87 H;
    public final a87 I;
    public final int J;
    public final wz6 K;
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
    public final y81 b;
    public int b0;
    public final i77 c;
    public boolean c0;
    public final jqb d;
    public final /* synthetic */ b87 d0;
    public final p77 e;
    public final fu f;
    public final r77 h;
    public final jr n;
    public c77 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final o77 w;
    public final o77 x;
    public final a8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06dd  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, rsb] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v77(b87 b87Var, Context context, int i) {
        super(r5);
        e77 e77Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        v77 v77Var;
        boolean z;
        a87 a87Var;
        a87 a87Var2;
        v77 v77Var2;
        int i2;
        jqb m;
        boolean z2;
        ?? r11;
        int i3;
        e77 e77Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = b87Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new wz6((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new a7(this, (byte) 11));
        byte b3 = 6;
        y81 y81Var = new y81(b3, context3, this);
        this.b = y81Var;
        x77 x77Var = b87Var.G;
        boolean z4 = b87Var.b;
        e77 e77Var3 = b87Var.d;
        Drawable l = ((av1) x77Var).l();
        if (((av1) x77Var).f == null) {
            int i4 = xrb.a;
        }
        y81Var.U(l);
        y81Var.setOccupyStatusBar(false);
        y81Var.setOutlineProvider(new dl0(this, b3));
        y81Var.setClipToOutline(true);
        y81Var.setElevation(hl.M(4.0f));
        i77 i77Var = new i77(context3, x77Var);
        this.c = i77Var;
        vsb.h(xrb.s8, x77Var, i77Var);
        p77 p77Var = new p77(this);
        this.e = p77Var;
        p77Var.D = new wr1(this, b);
        fu fuVar = new fu(this, context3, x77Var, (byte) 26);
        this.f = fuVar;
        r77 r77Var = new r77(this, fuVar, x77Var);
        this.h = r77Var;
        fuVar.setItemAnimator(r77Var);
        fuVar.setOnScrollListener(new dp2(this, (byte) 25));
        fuVar.setOnItemClickListener(new s77(this));
        jr jrVar = new jr(this, (byte) 5);
        this.n = jrVar;
        fuVar.setAdapter(jrVar);
        fuVar.setPadding(0, hl.M(4.0f), 0, hl.M(4.0f));
        h67 h67Var = new h67(this, b);
        byte b4 = 9;
        h67Var.O = new cr1(this, b4);
        fuVar.setClipToPadding(false);
        fuVar.setLayoutManager(h67Var);
        fuVar.i(new dr1(b4));
        y81Var.addView(fuVar);
        addView(y81Var, rwe.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        y81Var.addView(i77Var, rwe.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, x77Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new m77(this, (byte) 1));
        jl0 c = b87Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(cyd.k(x77Var));
        c.r(hl.M(8.0f));
        c.S.e = true;
        c.s(hl.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, rwe.c(-2.0f, -2));
        if (i == 0) {
            c77 c77Var = e77Var3.a;
            boolean z5 = e77Var3.s;
            if (c77Var != null) {
                boolean z6 = c77Var.j;
                float f = 48.0f;
                if (!z6 || e77Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    e77Var = e77Var3;
                } else {
                    LinearLayout i5 = jl9.i(context3, 1);
                    if (z4) {
                        i3 = 2131746149;
                        e77Var2 = e77Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        e77Var2 = e77Var3;
                        obj = null;
                        a8 a8Var = new a8(0, b87Var.G, context3, true, false);
                        a8Var.j(xd6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: j77
                            public final /* synthetic */ v77 b;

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
                                v77 v77Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        v77Var3.d0.d.d = null;
                                        v77Var3.e.e(false);
                                        v77Var3.g(false, false);
                                        v77Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        p77 p77Var2 = v77Var3.e;
                                        b87 b87Var2 = v77Var3.d0;
                                        if (v77Var3.a(null) != null) {
                                            if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                                fqb fqbVar = p77Var2.W;
                                                a77 a = v77Var3.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                                e77 e77Var4 = b87Var2.d;
                                                int i7 = p77Var2.u;
                                                e77Var4.e = i7;
                                                int i8 = p77Var2.v;
                                                e77Var4.f = i8;
                                                e77Var4.d = ru1.b(i7, i8, a);
                                                b87Var2.b();
                                                b87Var2.a(true);
                                                break;
                                            } else {
                                                v77Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        p77 p77Var3 = v77Var3.e;
                                        b87 b87Var3 = v77Var3.d0;
                                        e77 e77Var5 = b87Var3.d;
                                        int i9 = b87Var3.x;
                                        boolean z7 = b87Var3.b;
                                        if (e77Var5.d != null && !z7) {
                                            e77Var5.d = null;
                                            p77Var3.e(false);
                                            v77Var3.g(false, true);
                                            v77Var3.l(true);
                                            break;
                                        } else if (p77Var3.v - p77Var3.u <= ef7.s1(i9).l4.W1.f()) {
                                            a77 a2 = v77Var3.a(null);
                                            if (a2 != null) {
                                                if (!p77Var3.w()) {
                                                    e77Var5.e = 0;
                                                    int min = Math.min(ef7.s1(i9).l4.W1.f(), ru1.d(a2));
                                                    e77Var5.f = min;
                                                    e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                                    View b6 = v77Var3.b();
                                                    if (b6 instanceof fc2) {
                                                        p77Var3.Z((fc2) b6, e77Var5.e, e77Var5.f);
                                                    }
                                                    if (!z7) {
                                                        v77Var3.s.getSwipeBack().e(v77Var3.J);
                                                    }
                                                    v77Var3.g(true, true);
                                                    break;
                                                } else {
                                                    e77Var5.e = p77Var3.u;
                                                    e77Var5.f = p77Var3.v;
                                                    fqb fqbVar2 = p77Var3.W;
                                                    e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var3.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                                    b87Var3.b();
                                                    b87Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            v77Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        v77Var3.d0.c(false);
                                        break;
                                    case 4:
                                        v77Var3.d0.c(false);
                                        break;
                                    case 5:
                                        v77Var3.d0.a(true);
                                        break;
                                    case 6:
                                        b87 b87Var4 = v77Var3.d0;
                                        if (!b87Var4.b) {
                                            ms1 ms1Var = (ms1) b87Var4;
                                            ms1Var.a(true);
                                            cv1 cv1Var = ms1Var.I;
                                            cv1Var.F5 = null;
                                            cv1Var.D5 = null;
                                            cv1Var.x5.f(null, null, cv1Var.l6, null);
                                            cv1Var.C6();
                                            break;
                                        } else {
                                            ms1 ms1Var2 = (ms1) b87Var4;
                                            ms1Var2.a(true);
                                            cv1 cv1Var2 = ms1Var2.I;
                                            cv1Var2.D5 = null;
                                            cv1Var2.cc(cv1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        v77Var3.d0.c(true);
                                        break;
                                    case 8:
                                        v77Var3.d0.a(true);
                                        break;
                                    case 9:
                                        ms1 ms1Var3 = (ms1) v77Var3.d0;
                                        ms1Var3.a(true);
                                        cv1 cv1Var3 = ms1Var3.I;
                                        cv1Var3.x5.d(null, cv1Var3.l6);
                                        cv1Var3.C6();
                                        break;
                                    case 10:
                                        v77Var3.d0.a(true);
                                        break;
                                    case 11:
                                        ms1 ms1Var4 = (ms1) v77Var3.d0;
                                        ms1Var4.a(true);
                                        cv1 cv1Var4 = ms1Var4.I;
                                        cv1Var4.Y5 = null;
                                        pr1 pr1Var = cv1Var4.a0;
                                        if (pr1Var != null) {
                                            pr1Var.M3 = null;
                                            pr1Var.N3 = false;
                                        }
                                        e77 e77Var6 = cv1Var4.x5;
                                        if (e77Var6 != null) {
                                            i6 = ((e) cv1Var4).currentAccount;
                                            a77 a77Var = cv1Var4.F5;
                                            e77Var6.e(i6, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                        }
                                        cv1Var4.C6();
                                        break;
                                    case 12:
                                        e77 e77Var7 = v77Var3.d0.d;
                                        if (e77Var7.o) {
                                            boolean z8 = !e77Var7.q;
                                            e77Var7.q = z8;
                                            v77Var3.H.a(z8, true);
                                            v77Var3.I.a(e77Var7.q, true);
                                            if (v77Var3.r.e.size() > 0 && (message2 = ((a77) v77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = e77Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (v77Var3.r.f.size() > 0 && (message = ((a77) v77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = e77Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            v77Var3.i();
                                            v77Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        e77 e77Var8 = v77Var3.d0.d;
                                        boolean z11 = e77Var8.r;
                                        e77Var8.r = !z11;
                                        v77Var3.F.a(z11, true);
                                        if (v77Var3.r.e.size() > 0 && (message4 = ((a77) v77Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = e77Var8.r;
                                        }
                                        if (v77Var3.r.f.size() > 0 && (message3 = ((a77) v77Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = e77Var8.r;
                                        }
                                        v77Var3.i();
                                        v77Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(a8Var, rwe.o(-1, 48));
                        j8 j8Var = new j8(context3, x77Var);
                        vsb.i(j8Var, vsb.K(0.06f, xrb.E8), x77Var);
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        i5.addView(j8Var, rwe.o(-1, 8));
                        a8 a8Var2 = new a8(0, b87Var.G, context3, false, true);
                        i3 = 2131746149;
                        a8Var2.j(xd6.M0(2131746149, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: j77
                            public final /* synthetic */ v77 b;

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
                                v77 v77Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        v77Var3.d0.d.d = null;
                                        v77Var3.e.e(false);
                                        v77Var3.g(false, false);
                                        v77Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        p77 p77Var2 = v77Var3.e;
                                        b87 b87Var2 = v77Var3.d0;
                                        if (v77Var3.a(null) != null) {
                                            if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                                fqb fqbVar = p77Var2.W;
                                                a77 a = v77Var3.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                                e77 e77Var4 = b87Var2.d;
                                                int i7 = p77Var2.u;
                                                e77Var4.e = i7;
                                                int i8 = p77Var2.v;
                                                e77Var4.f = i8;
                                                e77Var4.d = ru1.b(i7, i8, a);
                                                b87Var2.b();
                                                b87Var2.a(true);
                                                break;
                                            } else {
                                                v77Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        p77 p77Var3 = v77Var3.e;
                                        b87 b87Var3 = v77Var3.d0;
                                        e77 e77Var5 = b87Var3.d;
                                        int i9 = b87Var3.x;
                                        boolean z72 = b87Var3.b;
                                        if (e77Var5.d != null && !z72) {
                                            e77Var5.d = null;
                                            p77Var3.e(false);
                                            v77Var3.g(false, true);
                                            v77Var3.l(true);
                                            break;
                                        } else if (p77Var3.v - p77Var3.u <= ef7.s1(i9).l4.W1.f()) {
                                            a77 a2 = v77Var3.a(null);
                                            if (a2 != null) {
                                                if (!p77Var3.w()) {
                                                    e77Var5.e = 0;
                                                    int min = Math.min(ef7.s1(i9).l4.W1.f(), ru1.d(a2));
                                                    e77Var5.f = min;
                                                    e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                                    View b6 = v77Var3.b();
                                                    if (b6 instanceof fc2) {
                                                        p77Var3.Z((fc2) b6, e77Var5.e, e77Var5.f);
                                                    }
                                                    if (!z72) {
                                                        v77Var3.s.getSwipeBack().e(v77Var3.J);
                                                    }
                                                    v77Var3.g(true, true);
                                                    break;
                                                } else {
                                                    e77Var5.e = p77Var3.u;
                                                    e77Var5.f = p77Var3.v;
                                                    fqb fqbVar2 = p77Var3.W;
                                                    e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var3.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                                    b87Var3.b();
                                                    b87Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            v77Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        v77Var3.d0.c(false);
                                        break;
                                    case 4:
                                        v77Var3.d0.c(false);
                                        break;
                                    case 5:
                                        v77Var3.d0.a(true);
                                        break;
                                    case 6:
                                        b87 b87Var4 = v77Var3.d0;
                                        if (!b87Var4.b) {
                                            ms1 ms1Var = (ms1) b87Var4;
                                            ms1Var.a(true);
                                            cv1 cv1Var = ms1Var.I;
                                            cv1Var.F5 = null;
                                            cv1Var.D5 = null;
                                            cv1Var.x5.f(null, null, cv1Var.l6, null);
                                            cv1Var.C6();
                                            break;
                                        } else {
                                            ms1 ms1Var2 = (ms1) b87Var4;
                                            ms1Var2.a(true);
                                            cv1 cv1Var2 = ms1Var2.I;
                                            cv1Var2.D5 = null;
                                            cv1Var2.cc(cv1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        v77Var3.d0.c(true);
                                        break;
                                    case 8:
                                        v77Var3.d0.a(true);
                                        break;
                                    case 9:
                                        ms1 ms1Var3 = (ms1) v77Var3.d0;
                                        ms1Var3.a(true);
                                        cv1 cv1Var3 = ms1Var3.I;
                                        cv1Var3.x5.d(null, cv1Var3.l6);
                                        cv1Var3.C6();
                                        break;
                                    case 10:
                                        v77Var3.d0.a(true);
                                        break;
                                    case 11:
                                        ms1 ms1Var4 = (ms1) v77Var3.d0;
                                        ms1Var4.a(true);
                                        cv1 cv1Var4 = ms1Var4.I;
                                        cv1Var4.Y5 = null;
                                        pr1 pr1Var = cv1Var4.a0;
                                        if (pr1Var != null) {
                                            pr1Var.M3 = null;
                                            pr1Var.N3 = false;
                                        }
                                        e77 e77Var6 = cv1Var4.x5;
                                        if (e77Var6 != null) {
                                            i6 = ((e) cv1Var4).currentAccount;
                                            a77 a77Var = cv1Var4.F5;
                                            e77Var6.e(i6, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                        }
                                        cv1Var4.C6();
                                        break;
                                    case 12:
                                        e77 e77Var7 = v77Var3.d0.d;
                                        if (e77Var7.o) {
                                            boolean z8 = !e77Var7.q;
                                            e77Var7.q = z8;
                                            v77Var3.H.a(z8, true);
                                            v77Var3.I.a(e77Var7.q, true);
                                            if (v77Var3.r.e.size() > 0 && (message2 = ((a77) v77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = e77Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (v77Var3.r.f.size() > 0 && (message = ((a77) v77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = e77Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            v77Var3.i();
                                            v77Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        e77 e77Var8 = v77Var3.d0.d;
                                        boolean z11 = e77Var8.r;
                                        e77Var8.r = !z11;
                                        v77Var3.F.a(z11, true);
                                        if (v77Var3.r.e.size() > 0 && (message4 = ((a77) v77Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = e77Var8.r;
                                        }
                                        if (v77Var3.r.f.size() > 0 && (message3 = ((a77) v77Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = e77Var8.r;
                                        }
                                        v77Var3.i();
                                        v77Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(a8Var2, rwe.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(i5);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i6 = i3;
                    ?? r112 = obj;
                    o77 o77Var = new o77(context, 1, true, false, b87Var.G, (byte) 0);
                    this.w = o77Var;
                    o77Var.j(xd6.M0(z4 ? i6 : 2131745373, r112), R.drawable.menu_select_quote, r112);
                    o77 o77Var2 = new o77(context, 1, true, false, b87Var.G, (byte) 1);
                    context3 = context;
                    this.x = o77Var2;
                    o77Var2.j(xd6.M0(2131752029, r112), R.drawable.menu_quote_delete, r112);
                    int i7 = xrb.I5;
                    Drawable Y = xrb.Y(xrb.v0(i7, x77Var), 6, 0);
                    rsb M = vsb.M(i7);
                    frameLayout.setBackground(Y);
                    vsb.j(frameLayout, Y, r112, M, x77Var);
                    final byte b5 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: j77
                        public final /* synthetic */ v77 b;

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
                            v77 v77Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    v77Var3.d0.d.d = null;
                                    v77Var3.e.e(false);
                                    v77Var3.g(false, false);
                                    v77Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p77 p77Var2 = v77Var3.e;
                                    b87 b87Var2 = v77Var3.d0;
                                    if (v77Var3.a(null) != null) {
                                        if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                            fqb fqbVar = p77Var2.W;
                                            a77 a = v77Var3.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                            e77 e77Var4 = b87Var2.d;
                                            int i72 = p77Var2.u;
                                            e77Var4.e = i72;
                                            int i8 = p77Var2.v;
                                            e77Var4.f = i8;
                                            e77Var4.d = ru1.b(i72, i8, a);
                                            b87Var2.b();
                                            b87Var2.a(true);
                                            break;
                                        } else {
                                            v77Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p77 p77Var3 = v77Var3.e;
                                    b87 b87Var3 = v77Var3.d0;
                                    e77 e77Var5 = b87Var3.d;
                                    int i9 = b87Var3.x;
                                    boolean z72 = b87Var3.b;
                                    if (e77Var5.d != null && !z72) {
                                        e77Var5.d = null;
                                        p77Var3.e(false);
                                        v77Var3.g(false, true);
                                        v77Var3.l(true);
                                        break;
                                    } else if (p77Var3.v - p77Var3.u <= ef7.s1(i9).l4.W1.f()) {
                                        a77 a2 = v77Var3.a(null);
                                        if (a2 != null) {
                                            if (!p77Var3.w()) {
                                                e77Var5.e = 0;
                                                int min = Math.min(ef7.s1(i9).l4.W1.f(), ru1.d(a2));
                                                e77Var5.f = min;
                                                e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                                View b6 = v77Var3.b();
                                                if (b6 instanceof fc2) {
                                                    p77Var3.Z((fc2) b6, e77Var5.e, e77Var5.f);
                                                }
                                                if (!z72) {
                                                    v77Var3.s.getSwipeBack().e(v77Var3.J);
                                                }
                                                v77Var3.g(true, true);
                                                break;
                                            } else {
                                                e77Var5.e = p77Var3.u;
                                                e77Var5.f = p77Var3.v;
                                                fqb fqbVar2 = p77Var3.W;
                                                e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var3.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                                b87Var3.b();
                                                b87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v77Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v77Var3.d0.c(false);
                                    break;
                                case 4:
                                    v77Var3.d0.c(false);
                                    break;
                                case 5:
                                    v77Var3.d0.a(true);
                                    break;
                                case 6:
                                    b87 b87Var4 = v77Var3.d0;
                                    if (!b87Var4.b) {
                                        ms1 ms1Var = (ms1) b87Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) b87Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v77Var3.d0.c(true);
                                    break;
                                case 8:
                                    v77Var3.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) v77Var3.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    v77Var3.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) v77Var3.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    e77 e77Var6 = cv1Var4.x5;
                                    if (e77Var6 != null) {
                                        i62 = ((e) cv1Var4).currentAccount;
                                        a77 a77Var = cv1Var4.F5;
                                        e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    e77 e77Var7 = v77Var3.d0.d;
                                    if (e77Var7.o) {
                                        boolean z8 = !e77Var7.q;
                                        e77Var7.q = z8;
                                        v77Var3.H.a(z8, true);
                                        v77Var3.I.a(e77Var7.q, true);
                                        if (v77Var3.r.e.size() > 0 && (message2 = ((a77) v77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e77Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v77Var3.r.f.size() > 0 && (message = ((a77) v77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e77Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v77Var3.i();
                                        v77Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e77 e77Var8 = v77Var3.d0.d;
                                    boolean z11 = e77Var8.r;
                                    e77Var8.r = !z11;
                                    v77Var3.F.a(z11, true);
                                    if (v77Var3.r.e.size() > 0 && (message4 = ((a77) v77Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = e77Var8.r;
                                    }
                                    if (v77Var3.r.f.size() > 0 && (message3 = ((a77) v77Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = e77Var8.r;
                                    }
                                    v77Var3.i();
                                    v77Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(o77Var, rwe.c(48.0f, -1));
                    frameLayout.addView(o77Var2, rwe.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, rwe.o(-1, 48));
                    e77Var = e77Var2;
                    r11 = r112;
                }
                if (!e77Var.t && !z2 && !e77Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    a8 a8Var3 = new a8(1, b87Var.G, context3, false, false);
                    this.y = a8Var3;
                    a8Var3.j(xd6.M0(2131745972, r11), R.drawable.msg_forward_replace, r11);
                    final byte b6 = 3;
                    a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: j77
                        public final /* synthetic */ v77 b;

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
                            v77 v77Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    v77Var3.d0.d.d = null;
                                    v77Var3.e.e(false);
                                    v77Var3.g(false, false);
                                    v77Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p77 p77Var2 = v77Var3.e;
                                    b87 b87Var2 = v77Var3.d0;
                                    if (v77Var3.a(null) != null) {
                                        if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                            fqb fqbVar = p77Var2.W;
                                            a77 a = v77Var3.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                            e77 e77Var4 = b87Var2.d;
                                            int i72 = p77Var2.u;
                                            e77Var4.e = i72;
                                            int i8 = p77Var2.v;
                                            e77Var4.f = i8;
                                            e77Var4.d = ru1.b(i72, i8, a);
                                            b87Var2.b();
                                            b87Var2.a(true);
                                            break;
                                        } else {
                                            v77Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p77 p77Var3 = v77Var3.e;
                                    b87 b87Var3 = v77Var3.d0;
                                    e77 e77Var5 = b87Var3.d;
                                    int i9 = b87Var3.x;
                                    boolean z72 = b87Var3.b;
                                    if (e77Var5.d != null && !z72) {
                                        e77Var5.d = null;
                                        p77Var3.e(false);
                                        v77Var3.g(false, true);
                                        v77Var3.l(true);
                                        break;
                                    } else if (p77Var3.v - p77Var3.u <= ef7.s1(i9).l4.W1.f()) {
                                        a77 a2 = v77Var3.a(null);
                                        if (a2 != null) {
                                            if (!p77Var3.w()) {
                                                e77Var5.e = 0;
                                                int min = Math.min(ef7.s1(i9).l4.W1.f(), ru1.d(a2));
                                                e77Var5.f = min;
                                                e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                                View b62 = v77Var3.b();
                                                if (b62 instanceof fc2) {
                                                    p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                                }
                                                if (!z72) {
                                                    v77Var3.s.getSwipeBack().e(v77Var3.J);
                                                }
                                                v77Var3.g(true, true);
                                                break;
                                            } else {
                                                e77Var5.e = p77Var3.u;
                                                e77Var5.f = p77Var3.v;
                                                fqb fqbVar2 = p77Var3.W;
                                                e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var3.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                                b87Var3.b();
                                                b87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v77Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v77Var3.d0.c(false);
                                    break;
                                case 4:
                                    v77Var3.d0.c(false);
                                    break;
                                case 5:
                                    v77Var3.d0.a(true);
                                    break;
                                case 6:
                                    b87 b87Var4 = v77Var3.d0;
                                    if (!b87Var4.b) {
                                        ms1 ms1Var = (ms1) b87Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) b87Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v77Var3.d0.c(true);
                                    break;
                                case 8:
                                    v77Var3.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) v77Var3.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    v77Var3.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) v77Var3.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    e77 e77Var6 = cv1Var4.x5;
                                    if (e77Var6 != null) {
                                        i62 = ((e) cv1Var4).currentAccount;
                                        a77 a77Var = cv1Var4.F5;
                                        e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    e77 e77Var7 = v77Var3.d0.d;
                                    if (e77Var7.o) {
                                        boolean z8 = !e77Var7.q;
                                        e77Var7.q = z8;
                                        v77Var3.H.a(z8, true);
                                        v77Var3.I.a(e77Var7.q, true);
                                        if (v77Var3.r.e.size() > 0 && (message2 = ((a77) v77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e77Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v77Var3.r.f.size() > 0 && (message = ((a77) v77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e77Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v77Var3.i();
                                        v77Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e77 e77Var8 = v77Var3.d0.d;
                                    boolean z11 = e77Var8.r;
                                    e77Var8.r = !z11;
                                    v77Var3.F.a(z11, true);
                                    if (v77Var3.r.e.size() > 0 && (message4 = ((a77) v77Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = e77Var8.r;
                                    }
                                    if (v77Var3.r.f.size() > 0 && (message3 = ((a77) v77Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = e77Var8.r;
                                    }
                                    v77Var3.i();
                                    v77Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    a8 a8Var4 = new a8(1, b87Var.G, context3, false, false);
                    this.E = a8Var4;
                    a8Var4.j(xd6.M0(2131746147, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 4;
                    a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: j77
                        public final /* synthetic */ v77 b;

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
                            v77 v77Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    v77Var3.d0.d.d = null;
                                    v77Var3.e.e(false);
                                    v77Var3.g(false, false);
                                    v77Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p77 p77Var2 = v77Var3.e;
                                    b87 b87Var2 = v77Var3.d0;
                                    if (v77Var3.a(null) != null) {
                                        if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                            fqb fqbVar = p77Var2.W;
                                            a77 a = v77Var3.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                            e77 e77Var4 = b87Var2.d;
                                            int i72 = p77Var2.u;
                                            e77Var4.e = i72;
                                            int i8 = p77Var2.v;
                                            e77Var4.f = i8;
                                            e77Var4.d = ru1.b(i72, i8, a);
                                            b87Var2.b();
                                            b87Var2.a(true);
                                            break;
                                        } else {
                                            v77Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p77 p77Var3 = v77Var3.e;
                                    b87 b87Var3 = v77Var3.d0;
                                    e77 e77Var5 = b87Var3.d;
                                    int i9 = b87Var3.x;
                                    boolean z72 = b87Var3.b;
                                    if (e77Var5.d != null && !z72) {
                                        e77Var5.d = null;
                                        p77Var3.e(false);
                                        v77Var3.g(false, true);
                                        v77Var3.l(true);
                                        break;
                                    } else if (p77Var3.v - p77Var3.u <= ef7.s1(i9).l4.W1.f()) {
                                        a77 a2 = v77Var3.a(null);
                                        if (a2 != null) {
                                            if (!p77Var3.w()) {
                                                e77Var5.e = 0;
                                                int min = Math.min(ef7.s1(i9).l4.W1.f(), ru1.d(a2));
                                                e77Var5.f = min;
                                                e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                                View b62 = v77Var3.b();
                                                if (b62 instanceof fc2) {
                                                    p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                                }
                                                if (!z72) {
                                                    v77Var3.s.getSwipeBack().e(v77Var3.J);
                                                }
                                                v77Var3.g(true, true);
                                                break;
                                            } else {
                                                e77Var5.e = p77Var3.u;
                                                e77Var5.f = p77Var3.v;
                                                fqb fqbVar2 = p77Var3.W;
                                                e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var3.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                                b87Var3.b();
                                                b87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v77Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v77Var3.d0.c(false);
                                    break;
                                case 4:
                                    v77Var3.d0.c(false);
                                    break;
                                case 5:
                                    v77Var3.d0.a(true);
                                    break;
                                case 6:
                                    b87 b87Var4 = v77Var3.d0;
                                    if (!b87Var4.b) {
                                        ms1 ms1Var = (ms1) b87Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) b87Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v77Var3.d0.c(true);
                                    break;
                                case 8:
                                    v77Var3.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) v77Var3.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    v77Var3.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) v77Var3.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    e77 e77Var6 = cv1Var4.x5;
                                    if (e77Var6 != null) {
                                        i62 = ((e) cv1Var4).currentAccount;
                                        a77 a77Var = cv1Var4.F5;
                                        e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    e77 e77Var7 = v77Var3.d0.d;
                                    if (e77Var7.o) {
                                        boolean z8 = !e77Var7.q;
                                        e77Var7.q = z8;
                                        v77Var3.H.a(z8, true);
                                        v77Var3.I.a(e77Var7.q, true);
                                        if (v77Var3.r.e.size() > 0 && (message2 = ((a77) v77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e77Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v77Var3.r.f.size() > 0 && (message = ((a77) v77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e77Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v77Var3.i();
                                        v77Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e77 e77Var8 = v77Var3.d0.d;
                                    boolean z11 = e77Var8.r;
                                    e77Var8.r = !z11;
                                    v77Var3.F.a(z11, true);
                                    if (v77Var3.r.e.size() > 0 && (message4 = ((a77) v77Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = e77Var8.r;
                                    }
                                    if (v77Var3.r.f.size() > 0 && (message3 = ((a77) v77Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = e77Var8.r;
                                    }
                                    v77Var3.i();
                                    v77Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(a8Var4, rwe.c(f2, -1));
                    frameLayout2.addView(a8Var3, rwe.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, rwe.o(-1, 48));
                }
                if (!z2 && !e77Var.u) {
                    View j8Var2 = new j8(context3, x77Var);
                    vsb.i(j8Var2, vsb.K(0.06f, xrb.E8), x77Var);
                    j8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var2, rwe.o(-1, 8));
                }
                g(e77Var.d != null, false);
                a8 a8Var5 = new a8(1, b87Var.G, context3, false, false);
                a8Var5.j(xd6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b8 = 5;
                a8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: j77
                    public final /* synthetic */ v77 b;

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
                        v77 v77Var3 = this.b;
                        switch (b52) {
                            case 0:
                                v77Var3.d0.d.d = null;
                                v77Var3.e.e(false);
                                v77Var3.g(false, false);
                                v77Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                p77 p77Var2 = v77Var3.e;
                                b87 b87Var2 = v77Var3.d0;
                                if (v77Var3.a(null) != null) {
                                    if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                        fqb fqbVar = p77Var2.W;
                                        a77 a = v77Var3.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                        e77 e77Var4 = b87Var2.d;
                                        int i72 = p77Var2.u;
                                        e77Var4.e = i72;
                                        int i8 = p77Var2.v;
                                        e77Var4.f = i8;
                                        e77Var4.d = ru1.b(i72, i8, a);
                                        b87Var2.b();
                                        b87Var2.a(true);
                                        break;
                                    } else {
                                        v77Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                p77 p77Var3 = v77Var3.e;
                                b87 b87Var3 = v77Var3.d0;
                                e77 e77Var5 = b87Var3.d;
                                int i9 = b87Var3.x;
                                boolean z72 = b87Var3.b;
                                if (e77Var5.d != null && !z72) {
                                    e77Var5.d = null;
                                    p77Var3.e(false);
                                    v77Var3.g(false, true);
                                    v77Var3.l(true);
                                    break;
                                } else if (p77Var3.v - p77Var3.u <= ef7.s1(i9).l4.W1.f()) {
                                    a77 a2 = v77Var3.a(null);
                                    if (a2 != null) {
                                        if (!p77Var3.w()) {
                                            e77Var5.e = 0;
                                            int min = Math.min(ef7.s1(i9).l4.W1.f(), ru1.d(a2));
                                            e77Var5.f = min;
                                            e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                            View b62 = v77Var3.b();
                                            if (b62 instanceof fc2) {
                                                p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                            }
                                            if (!z72) {
                                                v77Var3.s.getSwipeBack().e(v77Var3.J);
                                            }
                                            v77Var3.g(true, true);
                                            break;
                                        } else {
                                            e77Var5.e = p77Var3.u;
                                            e77Var5.f = p77Var3.v;
                                            fqb fqbVar2 = p77Var3.W;
                                            e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var3.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                            b87Var3.b();
                                            b87Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    v77Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                v77Var3.d0.c(false);
                                break;
                            case 4:
                                v77Var3.d0.c(false);
                                break;
                            case 5:
                                v77Var3.d0.a(true);
                                break;
                            case 6:
                                b87 b87Var4 = v77Var3.d0;
                                if (!b87Var4.b) {
                                    ms1 ms1Var = (ms1) b87Var4;
                                    ms1Var.a(true);
                                    cv1 cv1Var = ms1Var.I;
                                    cv1Var.F5 = null;
                                    cv1Var.D5 = null;
                                    cv1Var.x5.f(null, null, cv1Var.l6, null);
                                    cv1Var.C6();
                                    break;
                                } else {
                                    ms1 ms1Var2 = (ms1) b87Var4;
                                    ms1Var2.a(true);
                                    cv1 cv1Var2 = ms1Var2.I;
                                    cv1Var2.D5 = null;
                                    cv1Var2.cc(cv1Var2.F5);
                                    break;
                                }
                            case 7:
                                v77Var3.d0.c(true);
                                break;
                            case 8:
                                v77Var3.d0.a(true);
                                break;
                            case 9:
                                ms1 ms1Var3 = (ms1) v77Var3.d0;
                                ms1Var3.a(true);
                                cv1 cv1Var3 = ms1Var3.I;
                                cv1Var3.x5.d(null, cv1Var3.l6);
                                cv1Var3.C6();
                                break;
                            case 10:
                                v77Var3.d0.a(true);
                                break;
                            case 11:
                                ms1 ms1Var4 = (ms1) v77Var3.d0;
                                ms1Var4.a(true);
                                cv1 cv1Var4 = ms1Var4.I;
                                cv1Var4.Y5 = null;
                                pr1 pr1Var = cv1Var4.a0;
                                if (pr1Var != null) {
                                    pr1Var.M3 = null;
                                    pr1Var.N3 = false;
                                }
                                e77 e77Var6 = cv1Var4.x5;
                                if (e77Var6 != null) {
                                    i62 = ((e) cv1Var4).currentAccount;
                                    a77 a77Var = cv1Var4.F5;
                                    e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                }
                                cv1Var4.C6();
                                break;
                            case 12:
                                e77 e77Var7 = v77Var3.d0.d;
                                if (e77Var7.o) {
                                    boolean z8 = !e77Var7.q;
                                    e77Var7.q = z8;
                                    v77Var3.H.a(z8, true);
                                    v77Var3.I.a(e77Var7.q, true);
                                    if (v77Var3.r.e.size() > 0 && (message2 = ((a77) v77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = e77Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (v77Var3.r.f.size() > 0 && (message = ((a77) v77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = e77Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    v77Var3.i();
                                    v77Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                e77 e77Var8 = v77Var3.d0.d;
                                boolean z11 = e77Var8.r;
                                e77Var8.r = !z11;
                                v77Var3.F.a(z11, true);
                                if (v77Var3.r.e.size() > 0 && (message4 = ((a77) v77Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = e77Var8.r;
                                }
                                if (v77Var3.r.f.size() > 0 && (message3 = ((a77) v77Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = e77Var8.r;
                                }
                                v77Var3.i();
                                v77Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var5, rwe.o(-1, 48));
                a8 a8Var6 = new a8(1, b87Var.G, context, false, true);
                a8Var6.j(xd6.M0(z4 ? 2131751317 : 2131751316, r11), R.drawable.msg_delete, r11);
                int i8 = xrb.q7;
                int i9 = xrb.p7;
                a8Var6.c(i8, i9);
                a8Var6.h(0.12f, i9);
                final byte b9 = 6;
                a8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: j77
                    public final /* synthetic */ v77 b;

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
                        v77 v77Var3 = this.b;
                        switch (b52) {
                            case 0:
                                v77Var3.d0.d.d = null;
                                v77Var3.e.e(false);
                                v77Var3.g(false, false);
                                v77Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                p77 p77Var2 = v77Var3.e;
                                b87 b87Var2 = v77Var3.d0;
                                if (v77Var3.a(null) != null) {
                                    if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                        fqb fqbVar = p77Var2.W;
                                        a77 a = v77Var3.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                        e77 e77Var4 = b87Var2.d;
                                        int i72 = p77Var2.u;
                                        e77Var4.e = i72;
                                        int i82 = p77Var2.v;
                                        e77Var4.f = i82;
                                        e77Var4.d = ru1.b(i72, i82, a);
                                        b87Var2.b();
                                        b87Var2.a(true);
                                        break;
                                    } else {
                                        v77Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                p77 p77Var3 = v77Var3.e;
                                b87 b87Var3 = v77Var3.d0;
                                e77 e77Var5 = b87Var3.d;
                                int i92 = b87Var3.x;
                                boolean z72 = b87Var3.b;
                                if (e77Var5.d != null && !z72) {
                                    e77Var5.d = null;
                                    p77Var3.e(false);
                                    v77Var3.g(false, true);
                                    v77Var3.l(true);
                                    break;
                                } else if (p77Var3.v - p77Var3.u <= ef7.s1(i92).l4.W1.f()) {
                                    a77 a2 = v77Var3.a(null);
                                    if (a2 != null) {
                                        if (!p77Var3.w()) {
                                            e77Var5.e = 0;
                                            int min = Math.min(ef7.s1(i92).l4.W1.f(), ru1.d(a2));
                                            e77Var5.f = min;
                                            e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                            View b62 = v77Var3.b();
                                            if (b62 instanceof fc2) {
                                                p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                            }
                                            if (!z72) {
                                                v77Var3.s.getSwipeBack().e(v77Var3.J);
                                            }
                                            v77Var3.g(true, true);
                                            break;
                                        } else {
                                            e77Var5.e = p77Var3.u;
                                            e77Var5.f = p77Var3.v;
                                            fqb fqbVar2 = p77Var3.W;
                                            e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var3.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                            b87Var3.b();
                                            b87Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    v77Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                v77Var3.d0.c(false);
                                break;
                            case 4:
                                v77Var3.d0.c(false);
                                break;
                            case 5:
                                v77Var3.d0.a(true);
                                break;
                            case 6:
                                b87 b87Var4 = v77Var3.d0;
                                if (!b87Var4.b) {
                                    ms1 ms1Var = (ms1) b87Var4;
                                    ms1Var.a(true);
                                    cv1 cv1Var = ms1Var.I;
                                    cv1Var.F5 = null;
                                    cv1Var.D5 = null;
                                    cv1Var.x5.f(null, null, cv1Var.l6, null);
                                    cv1Var.C6();
                                    break;
                                } else {
                                    ms1 ms1Var2 = (ms1) b87Var4;
                                    ms1Var2.a(true);
                                    cv1 cv1Var2 = ms1Var2.I;
                                    cv1Var2.D5 = null;
                                    cv1Var2.cc(cv1Var2.F5);
                                    break;
                                }
                            case 7:
                                v77Var3.d0.c(true);
                                break;
                            case 8:
                                v77Var3.d0.a(true);
                                break;
                            case 9:
                                ms1 ms1Var3 = (ms1) v77Var3.d0;
                                ms1Var3.a(true);
                                cv1 cv1Var3 = ms1Var3.I;
                                cv1Var3.x5.d(null, cv1Var3.l6);
                                cv1Var3.C6();
                                break;
                            case 10:
                                v77Var3.d0.a(true);
                                break;
                            case 11:
                                ms1 ms1Var4 = (ms1) v77Var3.d0;
                                ms1Var4.a(true);
                                cv1 cv1Var4 = ms1Var4.I;
                                cv1Var4.Y5 = null;
                                pr1 pr1Var = cv1Var4.a0;
                                if (pr1Var != null) {
                                    pr1Var.M3 = null;
                                    pr1Var.N3 = false;
                                }
                                e77 e77Var6 = cv1Var4.x5;
                                if (e77Var6 != null) {
                                    i62 = ((e) cv1Var4).currentAccount;
                                    a77 a77Var = cv1Var4.F5;
                                    e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                }
                                cv1Var4.C6();
                                break;
                            case 12:
                                e77 e77Var7 = v77Var3.d0.d;
                                if (e77Var7.o) {
                                    boolean z8 = !e77Var7.q;
                                    e77Var7.q = z8;
                                    v77Var3.H.a(z8, true);
                                    v77Var3.I.a(e77Var7.q, true);
                                    if (v77Var3.r.e.size() > 0 && (message2 = ((a77) v77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = e77Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (v77Var3.r.f.size() > 0 && (message = ((a77) v77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = e77Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    v77Var3.i();
                                    v77Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                e77 e77Var8 = v77Var3.d0.d;
                                boolean z11 = e77Var8.r;
                                e77Var8.r = !z11;
                                v77Var3.F.a(z11, true);
                                if (v77Var3.r.e.size() > 0 && (message4 = ((a77) v77Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = e77Var8.r;
                                }
                                if (v77Var3.r.f.size() > 0 && (message3 = ((a77) v77Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = e77Var8.r;
                                }
                                v77Var3.i();
                                v77Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var6, rwe.o(-1, 48));
                context2 = context;
                v77Var2 = this;
                viewOutlineProvider = r11;
                i2 = v77Var2.a;
                if (i2 == 1) {
                    v77Var2.r = e77Var.b;
                } else if (i2 == 0) {
                    v77Var2.r = e77Var.a;
                } else if (i2 == 2) {
                    v77Var2.r = e77Var.c;
                }
                m = v77Var2.e.m(context2);
                v77Var2.d = m;
                m.setElevation(hl.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                v77Var2.addView(m, rwe.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / hl.p, 0.0f, 0.0f));
                v77Var2.e.Q(v77Var2.f);
            }
        }
        e77Var = e77Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || e77Var.b == null) {
            final v77 v77Var3 = this;
            v77Var = v77Var3;
            if (i == 2) {
                v77Var = v77Var3;
                if (e77Var.c != null) {
                    a87 a87Var3 = new a87(context, R.raw.position_below, xd6.M0(2131748673, null), R.raw.position_above, xd6.M0(2131748669, null), b87Var.G);
                    v77Var3.F = a87Var3;
                    a87Var3.a(!e77Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a87Var3, rwe.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    v77Var3.G = frameLayout3;
                    int i10 = xrb.I5;
                    hf0 Y2 = xrb.Y(xrb.v0(i10, x77Var), 0, 0);
                    rsb M2 = vsb.M(i10);
                    frameLayout3.setBackground(Y2);
                    vsb.j(frameLayout3, Y2, null, M2, x77Var);
                    a87 a87Var4 = new a87(context, R.raw.media_shrink, xd6.M0(2131748645, null), R.raw.media_enlarge, xd6.M0(2131748644, null), b87Var.G);
                    v77Var3.H = a87Var4;
                    a87Var4.setBackground(null);
                    a87Var4.setVisibility(e77Var.p ? 4 : 0);
                    frameLayout3.addView(a87Var4, rwe.o(-1, 48));
                    a87 a87Var5 = new a87(context, R.raw.media_shrink, xd6.M0(2131748631, null), R.raw.media_enlarge, xd6.M0(2131748630, null), b87Var.G);
                    v77Var3.I = a87Var5;
                    a87Var5.setBackground(null);
                    a87Var5.setVisibility(!e77Var.p ? 4 : 0);
                    frameLayout3.setAlpha(e77Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(a87Var5, rwe.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, rwe.o(-1, 48));
                    frameLayout3.setVisibility((!e77Var.n || e77Var.o) ? 0 : 8);
                    a87Var4.a(e77Var.q, false);
                    a87Var5.a(e77Var.q, false);
                    View j8Var3 = new j8(context, x77Var);
                    vsb.i(j8Var3, vsb.K(0.06f, xrb.E8), x77Var);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var3, rwe.o(-1, 8));
                    a8 a8Var7 = new a8(1, b87Var.G, context, false, false);
                    a8Var7.j(xd6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b10 = 10;
                    a8Var7.setOnClickListener(new View.OnClickListener(v77Var3) { // from class: j77
                        public final /* synthetic */ v77 b;

                        {
                            this.b = v77Var3;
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
                            v77 v77Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    v77Var32.d0.d.d = null;
                                    v77Var32.e.e(false);
                                    v77Var32.g(false, false);
                                    v77Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p77 p77Var2 = v77Var32.e;
                                    b87 b87Var2 = v77Var32.d0;
                                    if (v77Var32.a(null) != null) {
                                        if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                            fqb fqbVar = p77Var2.W;
                                            a77 a = v77Var32.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                            e77 e77Var4 = b87Var2.d;
                                            int i72 = p77Var2.u;
                                            e77Var4.e = i72;
                                            int i82 = p77Var2.v;
                                            e77Var4.f = i82;
                                            e77Var4.d = ru1.b(i72, i82, a);
                                            b87Var2.b();
                                            b87Var2.a(true);
                                            break;
                                        } else {
                                            v77Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p77 p77Var3 = v77Var32.e;
                                    b87 b87Var3 = v77Var32.d0;
                                    e77 e77Var5 = b87Var3.d;
                                    int i92 = b87Var3.x;
                                    boolean z72 = b87Var3.b;
                                    if (e77Var5.d != null && !z72) {
                                        e77Var5.d = null;
                                        p77Var3.e(false);
                                        v77Var32.g(false, true);
                                        v77Var32.l(true);
                                        break;
                                    } else if (p77Var3.v - p77Var3.u <= ef7.s1(i92).l4.W1.f()) {
                                        a77 a2 = v77Var32.a(null);
                                        if (a2 != null) {
                                            if (!p77Var3.w()) {
                                                e77Var5.e = 0;
                                                int min = Math.min(ef7.s1(i92).l4.W1.f(), ru1.d(a2));
                                                e77Var5.f = min;
                                                e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                                View b62 = v77Var32.b();
                                                if (b62 instanceof fc2) {
                                                    p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                                }
                                                if (!z72) {
                                                    v77Var32.s.getSwipeBack().e(v77Var32.J);
                                                }
                                                v77Var32.g(true, true);
                                                break;
                                            } else {
                                                e77Var5.e = p77Var3.u;
                                                e77Var5.f = p77Var3.v;
                                                fqb fqbVar2 = p77Var3.W;
                                                e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var32.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                                b87Var3.b();
                                                b87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v77Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v77Var32.d0.c(false);
                                    break;
                                case 4:
                                    v77Var32.d0.c(false);
                                    break;
                                case 5:
                                    v77Var32.d0.a(true);
                                    break;
                                case 6:
                                    b87 b87Var4 = v77Var32.d0;
                                    if (!b87Var4.b) {
                                        ms1 ms1Var = (ms1) b87Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) b87Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v77Var32.d0.c(true);
                                    break;
                                case 8:
                                    v77Var32.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) v77Var32.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    v77Var32.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) v77Var32.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    e77 e77Var6 = cv1Var4.x5;
                                    if (e77Var6 != null) {
                                        i62 = ((e) cv1Var4).currentAccount;
                                        a77 a77Var = cv1Var4.F5;
                                        e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    e77 e77Var7 = v77Var32.d0.d;
                                    if (e77Var7.o) {
                                        boolean z8 = !e77Var7.q;
                                        e77Var7.q = z8;
                                        v77Var32.H.a(z8, true);
                                        v77Var32.I.a(e77Var7.q, true);
                                        if (v77Var32.r.e.size() > 0 && (message2 = ((a77) v77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e77Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v77Var32.r.f.size() > 0 && (message = ((a77) v77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e77Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v77Var32.i();
                                        v77Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e77 e77Var8 = v77Var32.d0.d;
                                    boolean z11 = e77Var8.r;
                                    e77Var8.r = !z11;
                                    v77Var32.F.a(z11, true);
                                    if (v77Var32.r.e.size() > 0 && (message4 = ((a77) v77Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = e77Var8.r;
                                    }
                                    if (v77Var32.r.f.size() > 0 && (message3 = ((a77) v77Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = e77Var8.r;
                                    }
                                    v77Var32.i();
                                    v77Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var7, rwe.o(-1, 48));
                    a8 a8Var8 = new a8(1, b87Var.G, context, false, true);
                    context2 = context;
                    a8Var8.j(xd6.M0(2131751318, null), R.drawable.msg_delete, null);
                    int i11 = xrb.q7;
                    int i12 = xrb.p7;
                    a8Var8.c(i11, i12);
                    final byte b11 = 11;
                    a8Var8.setOnClickListener(new View.OnClickListener(v77Var3) { // from class: j77
                        public final /* synthetic */ v77 b;

                        {
                            this.b = v77Var3;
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
                            v77 v77Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    v77Var32.d0.d.d = null;
                                    v77Var32.e.e(false);
                                    v77Var32.g(false, false);
                                    v77Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p77 p77Var2 = v77Var32.e;
                                    b87 b87Var2 = v77Var32.d0;
                                    if (v77Var32.a(null) != null) {
                                        if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                            fqb fqbVar = p77Var2.W;
                                            a77 a = v77Var32.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                            e77 e77Var4 = b87Var2.d;
                                            int i72 = p77Var2.u;
                                            e77Var4.e = i72;
                                            int i82 = p77Var2.v;
                                            e77Var4.f = i82;
                                            e77Var4.d = ru1.b(i72, i82, a);
                                            b87Var2.b();
                                            b87Var2.a(true);
                                            break;
                                        } else {
                                            v77Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p77 p77Var3 = v77Var32.e;
                                    b87 b87Var3 = v77Var32.d0;
                                    e77 e77Var5 = b87Var3.d;
                                    int i92 = b87Var3.x;
                                    boolean z72 = b87Var3.b;
                                    if (e77Var5.d != null && !z72) {
                                        e77Var5.d = null;
                                        p77Var3.e(false);
                                        v77Var32.g(false, true);
                                        v77Var32.l(true);
                                        break;
                                    } else if (p77Var3.v - p77Var3.u <= ef7.s1(i92).l4.W1.f()) {
                                        a77 a2 = v77Var32.a(null);
                                        if (a2 != null) {
                                            if (!p77Var3.w()) {
                                                e77Var5.e = 0;
                                                int min = Math.min(ef7.s1(i92).l4.W1.f(), ru1.d(a2));
                                                e77Var5.f = min;
                                                e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                                View b62 = v77Var32.b();
                                                if (b62 instanceof fc2) {
                                                    p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                                }
                                                if (!z72) {
                                                    v77Var32.s.getSwipeBack().e(v77Var32.J);
                                                }
                                                v77Var32.g(true, true);
                                                break;
                                            } else {
                                                e77Var5.e = p77Var3.u;
                                                e77Var5.f = p77Var3.v;
                                                fqb fqbVar2 = p77Var3.W;
                                                e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var32.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                                b87Var3.b();
                                                b87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v77Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v77Var32.d0.c(false);
                                    break;
                                case 4:
                                    v77Var32.d0.c(false);
                                    break;
                                case 5:
                                    v77Var32.d0.a(true);
                                    break;
                                case 6:
                                    b87 b87Var4 = v77Var32.d0;
                                    if (!b87Var4.b) {
                                        ms1 ms1Var = (ms1) b87Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) b87Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v77Var32.d0.c(true);
                                    break;
                                case 8:
                                    v77Var32.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) v77Var32.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    v77Var32.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) v77Var32.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    e77 e77Var6 = cv1Var4.x5;
                                    if (e77Var6 != null) {
                                        i62 = ((e) cv1Var4).currentAccount;
                                        a77 a77Var = cv1Var4.F5;
                                        e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    e77 e77Var7 = v77Var32.d0.d;
                                    if (e77Var7.o) {
                                        boolean z8 = !e77Var7.q;
                                        e77Var7.q = z8;
                                        v77Var32.H.a(z8, true);
                                        v77Var32.I.a(e77Var7.q, true);
                                        if (v77Var32.r.e.size() > 0 && (message2 = ((a77) v77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e77Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v77Var32.r.f.size() > 0 && (message = ((a77) v77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e77Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v77Var32.i();
                                        v77Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e77 e77Var8 = v77Var32.d0.d;
                                    boolean z11 = e77Var8.r;
                                    e77Var8.r = !z11;
                                    v77Var32.F.a(z11, true);
                                    if (v77Var32.r.e.size() > 0 && (message4 = ((a77) v77Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = e77Var8.r;
                                    }
                                    if (v77Var32.r.f.size() > 0 && (message3 = ((a77) v77Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = e77Var8.r;
                                    }
                                    v77Var32.i();
                                    v77Var32.V = true;
                                    break;
                            }
                        }
                    });
                    a8Var8.h(0.12f, i12);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var8, rwe.o(-1, 48));
                    final byte b12 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(v77Var3) { // from class: j77
                        public final /* synthetic */ v77 b;

                        {
                            this.b = v77Var3;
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
                            v77 v77Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    v77Var32.d0.d.d = null;
                                    v77Var32.e.e(false);
                                    v77Var32.g(false, false);
                                    v77Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p77 p77Var2 = v77Var32.e;
                                    b87 b87Var2 = v77Var32.d0;
                                    if (v77Var32.a(null) != null) {
                                        if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                            fqb fqbVar = p77Var2.W;
                                            a77 a = v77Var32.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                            e77 e77Var4 = b87Var2.d;
                                            int i72 = p77Var2.u;
                                            e77Var4.e = i72;
                                            int i82 = p77Var2.v;
                                            e77Var4.f = i82;
                                            e77Var4.d = ru1.b(i72, i82, a);
                                            b87Var2.b();
                                            b87Var2.a(true);
                                            break;
                                        } else {
                                            v77Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p77 p77Var3 = v77Var32.e;
                                    b87 b87Var3 = v77Var32.d0;
                                    e77 e77Var5 = b87Var3.d;
                                    int i92 = b87Var3.x;
                                    boolean z72 = b87Var3.b;
                                    if (e77Var5.d != null && !z72) {
                                        e77Var5.d = null;
                                        p77Var3.e(false);
                                        v77Var32.g(false, true);
                                        v77Var32.l(true);
                                        break;
                                    } else if (p77Var3.v - p77Var3.u <= ef7.s1(i92).l4.W1.f()) {
                                        a77 a2 = v77Var32.a(null);
                                        if (a2 != null) {
                                            if (!p77Var3.w()) {
                                                e77Var5.e = 0;
                                                int min = Math.min(ef7.s1(i92).l4.W1.f(), ru1.d(a2));
                                                e77Var5.f = min;
                                                e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                                View b62 = v77Var32.b();
                                                if (b62 instanceof fc2) {
                                                    p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                                }
                                                if (!z72) {
                                                    v77Var32.s.getSwipeBack().e(v77Var32.J);
                                                }
                                                v77Var32.g(true, true);
                                                break;
                                            } else {
                                                e77Var5.e = p77Var3.u;
                                                e77Var5.f = p77Var3.v;
                                                fqb fqbVar2 = p77Var3.W;
                                                e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var32.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                                b87Var3.b();
                                                b87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v77Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v77Var32.d0.c(false);
                                    break;
                                case 4:
                                    v77Var32.d0.c(false);
                                    break;
                                case 5:
                                    v77Var32.d0.a(true);
                                    break;
                                case 6:
                                    b87 b87Var4 = v77Var32.d0;
                                    if (!b87Var4.b) {
                                        ms1 ms1Var = (ms1) b87Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) b87Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v77Var32.d0.c(true);
                                    break;
                                case 8:
                                    v77Var32.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) v77Var32.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    v77Var32.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) v77Var32.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    e77 e77Var6 = cv1Var4.x5;
                                    if (e77Var6 != null) {
                                        i62 = ((e) cv1Var4).currentAccount;
                                        a77 a77Var = cv1Var4.F5;
                                        e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    e77 e77Var7 = v77Var32.d0.d;
                                    if (e77Var7.o) {
                                        boolean z8 = !e77Var7.q;
                                        e77Var7.q = z8;
                                        v77Var32.H.a(z8, true);
                                        v77Var32.I.a(e77Var7.q, true);
                                        if (v77Var32.r.e.size() > 0 && (message2 = ((a77) v77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e77Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v77Var32.r.f.size() > 0 && (message = ((a77) v77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e77Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v77Var32.i();
                                        v77Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e77 e77Var8 = v77Var32.d0.d;
                                    boolean z11 = e77Var8.r;
                                    e77Var8.r = !z11;
                                    v77Var32.F.a(z11, true);
                                    if (v77Var32.r.e.size() > 0 && (message4 = ((a77) v77Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = e77Var8.r;
                                    }
                                    if (v77Var32.r.f.size() > 0 && (message3 = ((a77) v77Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = e77Var8.r;
                                    }
                                    v77Var32.i();
                                    v77Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b13 = 13;
                    a87Var3.setOnClickListener(new View.OnClickListener(v77Var3) { // from class: j77
                        public final /* synthetic */ v77 b;

                        {
                            this.b = v77Var3;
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
                            v77 v77Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    v77Var32.d0.d.d = null;
                                    v77Var32.e.e(false);
                                    v77Var32.g(false, false);
                                    v77Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p77 p77Var2 = v77Var32.e;
                                    b87 b87Var2 = v77Var32.d0;
                                    if (v77Var32.a(null) != null) {
                                        if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                            fqb fqbVar = p77Var2.W;
                                            a77 a = v77Var32.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                            e77 e77Var4 = b87Var2.d;
                                            int i72 = p77Var2.u;
                                            e77Var4.e = i72;
                                            int i82 = p77Var2.v;
                                            e77Var4.f = i82;
                                            e77Var4.d = ru1.b(i72, i82, a);
                                            b87Var2.b();
                                            b87Var2.a(true);
                                            break;
                                        } else {
                                            v77Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p77 p77Var3 = v77Var32.e;
                                    b87 b87Var3 = v77Var32.d0;
                                    e77 e77Var5 = b87Var3.d;
                                    int i92 = b87Var3.x;
                                    boolean z72 = b87Var3.b;
                                    if (e77Var5.d != null && !z72) {
                                        e77Var5.d = null;
                                        p77Var3.e(false);
                                        v77Var32.g(false, true);
                                        v77Var32.l(true);
                                        break;
                                    } else if (p77Var3.v - p77Var3.u <= ef7.s1(i92).l4.W1.f()) {
                                        a77 a2 = v77Var32.a(null);
                                        if (a2 != null) {
                                            if (!p77Var3.w()) {
                                                e77Var5.e = 0;
                                                int min = Math.min(ef7.s1(i92).l4.W1.f(), ru1.d(a2));
                                                e77Var5.f = min;
                                                e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                                View b62 = v77Var32.b();
                                                if (b62 instanceof fc2) {
                                                    p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                                }
                                                if (!z72) {
                                                    v77Var32.s.getSwipeBack().e(v77Var32.J);
                                                }
                                                v77Var32.g(true, true);
                                                break;
                                            } else {
                                                e77Var5.e = p77Var3.u;
                                                e77Var5.f = p77Var3.v;
                                                fqb fqbVar2 = p77Var3.W;
                                                e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var32.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                                b87Var3.b();
                                                b87Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v77Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v77Var32.d0.c(false);
                                    break;
                                case 4:
                                    v77Var32.d0.c(false);
                                    break;
                                case 5:
                                    v77Var32.d0.a(true);
                                    break;
                                case 6:
                                    b87 b87Var4 = v77Var32.d0;
                                    if (!b87Var4.b) {
                                        ms1 ms1Var = (ms1) b87Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) b87Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v77Var32.d0.c(true);
                                    break;
                                case 8:
                                    v77Var32.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) v77Var32.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    v77Var32.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) v77Var32.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    e77 e77Var6 = cv1Var4.x5;
                                    if (e77Var6 != null) {
                                        i62 = ((e) cv1Var4).currentAccount;
                                        a77 a77Var = cv1Var4.F5;
                                        e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    e77 e77Var7 = v77Var32.d0.d;
                                    if (e77Var7.o) {
                                        boolean z8 = !e77Var7.q;
                                        e77Var7.q = z8;
                                        v77Var32.H.a(z8, true);
                                        v77Var32.I.a(e77Var7.q, true);
                                        if (v77Var32.r.e.size() > 0 && (message2 = ((a77) v77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e77Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v77Var32.r.f.size() > 0 && (message = ((a77) v77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e77Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v77Var32.i();
                                        v77Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e77 e77Var8 = v77Var32.d0.d;
                                    boolean z11 = e77Var8.r;
                                    e77Var8.r = !z11;
                                    v77Var32.F.a(z11, true);
                                    if (v77Var32.r.e.size() > 0 && (message4 = ((a77) v77Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = e77Var8.r;
                                    }
                                    if (v77Var32.r.f.size() > 0 && (message3 = ((a77) v77Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = e77Var8.r;
                                    }
                                    v77Var32.i();
                                    v77Var32.V = true;
                                    break;
                            }
                        }
                    });
                    v77Var2 = v77Var3;
                    i2 = v77Var2.a;
                    if (i2 == 1) {
                    }
                    m = v77Var2.e.m(context2);
                    v77Var2.d = m;
                    m.setElevation(hl.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    v77Var2.addView(m, rwe.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / hl.p, 0.0f, 0.0f));
                    v77Var2.e.Q(v77Var2.f);
                }
            }
        } else {
            if (!wec.h(b87Var.x).p()) {
                for (int i13 = 0; i13 < e77Var.b.e.size(); i13++) {
                    if (((a77) e77Var.b.e.get(i13)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            a87 a87Var6 = new a87(context, R.raw.name_hide, xd6.M0(e77Var.j ? 2131745052 : 2131745051, null), R.raw.name_show, xd6.M0(e77Var.j ? 2131749055 : 2131749054, null), b87Var.G);
            this.s.a(a87Var6, rwe.o(-1, 48));
            if (e77Var.g) {
                a87Var = a87Var6;
                a87 a87Var7 = new a87(context, R.raw.caption_hide, xd6.M0(2131745064, null), R.raw.caption_show, xd6.M0(2131749067, null), b87Var.G);
                a87Var7.a(e77Var.l, false);
                this.s.a(a87Var7, rwe.o(-1, 48));
                a87Var2 = a87Var7;
            } else {
                a87Var = a87Var6;
                a87Var2 = null;
            }
            a8 a8Var9 = new a8(0, b87Var.G, context, true, false);
            final byte b14 = 7;
            a8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: j77
                public final /* synthetic */ v77 b;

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
                    v77 v77Var32 = this.b;
                    switch (b52) {
                        case 0:
                            v77Var32.d0.d.d = null;
                            v77Var32.e.e(false);
                            v77Var32.g(false, false);
                            v77Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            p77 p77Var2 = v77Var32.e;
                            b87 b87Var2 = v77Var32.d0;
                            if (v77Var32.a(null) != null) {
                                if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                    fqb fqbVar = p77Var2.W;
                                    a77 a = v77Var32.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                    e77 e77Var4 = b87Var2.d;
                                    int i72 = p77Var2.u;
                                    e77Var4.e = i72;
                                    int i82 = p77Var2.v;
                                    e77Var4.f = i82;
                                    e77Var4.d = ru1.b(i72, i82, a);
                                    b87Var2.b();
                                    b87Var2.a(true);
                                    break;
                                } else {
                                    v77Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            p77 p77Var3 = v77Var32.e;
                            b87 b87Var3 = v77Var32.d0;
                            e77 e77Var5 = b87Var3.d;
                            int i92 = b87Var3.x;
                            boolean z72 = b87Var3.b;
                            if (e77Var5.d != null && !z72) {
                                e77Var5.d = null;
                                p77Var3.e(false);
                                v77Var32.g(false, true);
                                v77Var32.l(true);
                                break;
                            } else if (p77Var3.v - p77Var3.u <= ef7.s1(i92).l4.W1.f()) {
                                a77 a2 = v77Var32.a(null);
                                if (a2 != null) {
                                    if (!p77Var3.w()) {
                                        e77Var5.e = 0;
                                        int min = Math.min(ef7.s1(i92).l4.W1.f(), ru1.d(a2));
                                        e77Var5.f = min;
                                        e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                        View b62 = v77Var32.b();
                                        if (b62 instanceof fc2) {
                                            p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                        }
                                        if (!z72) {
                                            v77Var32.s.getSwipeBack().e(v77Var32.J);
                                        }
                                        v77Var32.g(true, true);
                                        break;
                                    } else {
                                        e77Var5.e = p77Var3.u;
                                        e77Var5.f = p77Var3.v;
                                        fqb fqbVar2 = p77Var3.W;
                                        e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var32.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                        b87Var3.b();
                                        b87Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                v77Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            v77Var32.d0.c(false);
                            break;
                        case 4:
                            v77Var32.d0.c(false);
                            break;
                        case 5:
                            v77Var32.d0.a(true);
                            break;
                        case 6:
                            b87 b87Var4 = v77Var32.d0;
                            if (!b87Var4.b) {
                                ms1 ms1Var = (ms1) b87Var4;
                                ms1Var.a(true);
                                cv1 cv1Var = ms1Var.I;
                                cv1Var.F5 = null;
                                cv1Var.D5 = null;
                                cv1Var.x5.f(null, null, cv1Var.l6, null);
                                cv1Var.C6();
                                break;
                            } else {
                                ms1 ms1Var2 = (ms1) b87Var4;
                                ms1Var2.a(true);
                                cv1 cv1Var2 = ms1Var2.I;
                                cv1Var2.D5 = null;
                                cv1Var2.cc(cv1Var2.F5);
                                break;
                            }
                        case 7:
                            v77Var32.d0.c(true);
                            break;
                        case 8:
                            v77Var32.d0.a(true);
                            break;
                        case 9:
                            ms1 ms1Var3 = (ms1) v77Var32.d0;
                            ms1Var3.a(true);
                            cv1 cv1Var3 = ms1Var3.I;
                            cv1Var3.x5.d(null, cv1Var3.l6);
                            cv1Var3.C6();
                            break;
                        case 10:
                            v77Var32.d0.a(true);
                            break;
                        case 11:
                            ms1 ms1Var4 = (ms1) v77Var32.d0;
                            ms1Var4.a(true);
                            cv1 cv1Var4 = ms1Var4.I;
                            cv1Var4.Y5 = null;
                            pr1 pr1Var = cv1Var4.a0;
                            if (pr1Var != null) {
                                pr1Var.M3 = null;
                                pr1Var.N3 = false;
                            }
                            e77 e77Var6 = cv1Var4.x5;
                            if (e77Var6 != null) {
                                i62 = ((e) cv1Var4).currentAccount;
                                a77 a77Var = cv1Var4.F5;
                                e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                            }
                            cv1Var4.C6();
                            break;
                        case 12:
                            e77 e77Var7 = v77Var32.d0.d;
                            if (e77Var7.o) {
                                boolean z8 = !e77Var7.q;
                                e77Var7.q = z8;
                                v77Var32.H.a(z8, true);
                                v77Var32.I.a(e77Var7.q, true);
                                if (v77Var32.r.e.size() > 0 && (message2 = ((a77) v77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = e77Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (v77Var32.r.f.size() > 0 && (message = ((a77) v77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = e77Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                v77Var32.i();
                                v77Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            e77 e77Var8 = v77Var32.d0.d;
                            boolean z11 = e77Var8.r;
                            e77Var8.r = !z11;
                            v77Var32.F.a(z11, true);
                            if (v77Var32.r.e.size() > 0 && (message4 = ((a77) v77Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = e77Var8.r;
                            }
                            if (v77Var32.r.f.size() > 0 && (message3 = ((a77) v77Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = e77Var8.r;
                            }
                            v77Var32.i();
                            v77Var32.V = true;
                            break;
                    }
                }
            });
            a8Var9.j(xd6.M0(2131752505, null), R.drawable.msg_forward_replace, null);
            this.s.a(a8Var9, rwe.o(-1, 48));
            j8 j8Var4 = new j8(context, x77Var);
            vsb.i(j8Var4, vsb.K(0.06f, xrb.E8), x77Var);
            j8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b15 = 8;
            this.s.a(j8Var4, rwe.o(-1, 8));
            a8 a8Var10 = new a8(1, b87Var.G, context, false, false);
            a8Var10.j(xd6.M0(2131754203, null), R.drawable.msg_select, null);
            a8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: j77
                public final /* synthetic */ v77 b;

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
                    v77 v77Var32 = this.b;
                    switch (b52) {
                        case 0:
                            v77Var32.d0.d.d = null;
                            v77Var32.e.e(false);
                            v77Var32.g(false, false);
                            v77Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            p77 p77Var2 = v77Var32.e;
                            b87 b87Var2 = v77Var32.d0;
                            if (v77Var32.a(null) != null) {
                                if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                    fqb fqbVar = p77Var2.W;
                                    a77 a = v77Var32.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                    e77 e77Var4 = b87Var2.d;
                                    int i72 = p77Var2.u;
                                    e77Var4.e = i72;
                                    int i82 = p77Var2.v;
                                    e77Var4.f = i82;
                                    e77Var4.d = ru1.b(i72, i82, a);
                                    b87Var2.b();
                                    b87Var2.a(true);
                                    break;
                                } else {
                                    v77Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            p77 p77Var3 = v77Var32.e;
                            b87 b87Var3 = v77Var32.d0;
                            e77 e77Var5 = b87Var3.d;
                            int i92 = b87Var3.x;
                            boolean z72 = b87Var3.b;
                            if (e77Var5.d != null && !z72) {
                                e77Var5.d = null;
                                p77Var3.e(false);
                                v77Var32.g(false, true);
                                v77Var32.l(true);
                                break;
                            } else if (p77Var3.v - p77Var3.u <= ef7.s1(i92).l4.W1.f()) {
                                a77 a2 = v77Var32.a(null);
                                if (a2 != null) {
                                    if (!p77Var3.w()) {
                                        e77Var5.e = 0;
                                        int min = Math.min(ef7.s1(i92).l4.W1.f(), ru1.d(a2));
                                        e77Var5.f = min;
                                        e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                        View b62 = v77Var32.b();
                                        if (b62 instanceof fc2) {
                                            p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                        }
                                        if (!z72) {
                                            v77Var32.s.getSwipeBack().e(v77Var32.J);
                                        }
                                        v77Var32.g(true, true);
                                        break;
                                    } else {
                                        e77Var5.e = p77Var3.u;
                                        e77Var5.f = p77Var3.v;
                                        fqb fqbVar2 = p77Var3.W;
                                        e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var32.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                        b87Var3.b();
                                        b87Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                v77Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            v77Var32.d0.c(false);
                            break;
                        case 4:
                            v77Var32.d0.c(false);
                            break;
                        case 5:
                            v77Var32.d0.a(true);
                            break;
                        case 6:
                            b87 b87Var4 = v77Var32.d0;
                            if (!b87Var4.b) {
                                ms1 ms1Var = (ms1) b87Var4;
                                ms1Var.a(true);
                                cv1 cv1Var = ms1Var.I;
                                cv1Var.F5 = null;
                                cv1Var.D5 = null;
                                cv1Var.x5.f(null, null, cv1Var.l6, null);
                                cv1Var.C6();
                                break;
                            } else {
                                ms1 ms1Var2 = (ms1) b87Var4;
                                ms1Var2.a(true);
                                cv1 cv1Var2 = ms1Var2.I;
                                cv1Var2.D5 = null;
                                cv1Var2.cc(cv1Var2.F5);
                                break;
                            }
                        case 7:
                            v77Var32.d0.c(true);
                            break;
                        case 8:
                            v77Var32.d0.a(true);
                            break;
                        case 9:
                            ms1 ms1Var3 = (ms1) v77Var32.d0;
                            ms1Var3.a(true);
                            cv1 cv1Var3 = ms1Var3.I;
                            cv1Var3.x5.d(null, cv1Var3.l6);
                            cv1Var3.C6();
                            break;
                        case 10:
                            v77Var32.d0.a(true);
                            break;
                        case 11:
                            ms1 ms1Var4 = (ms1) v77Var32.d0;
                            ms1Var4.a(true);
                            cv1 cv1Var4 = ms1Var4.I;
                            cv1Var4.Y5 = null;
                            pr1 pr1Var = cv1Var4.a0;
                            if (pr1Var != null) {
                                pr1Var.M3 = null;
                                pr1Var.N3 = false;
                            }
                            e77 e77Var6 = cv1Var4.x5;
                            if (e77Var6 != null) {
                                i62 = ((e) cv1Var4).currentAccount;
                                a77 a77Var = cv1Var4.F5;
                                e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                            }
                            cv1Var4.C6();
                            break;
                        case 12:
                            e77 e77Var7 = v77Var32.d0.d;
                            if (e77Var7.o) {
                                boolean z8 = !e77Var7.q;
                                e77Var7.q = z8;
                                v77Var32.H.a(z8, true);
                                v77Var32.I.a(e77Var7.q, true);
                                if (v77Var32.r.e.size() > 0 && (message2 = ((a77) v77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = e77Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (v77Var32.r.f.size() > 0 && (message = ((a77) v77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = e77Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                v77Var32.i();
                                v77Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            e77 e77Var8 = v77Var32.d0.d;
                            boolean z11 = e77Var8.r;
                            e77Var8.r = !z11;
                            v77Var32.F.a(z11, true);
                            if (v77Var32.r.e.size() > 0 && (message4 = ((a77) v77Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = e77Var8.r;
                            }
                            if (v77Var32.r.f.size() > 0 && (message3 = ((a77) v77Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = e77Var8.r;
                            }
                            v77Var32.i();
                            v77Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(a8Var10, rwe.o(-1, 48));
            a8 a8Var11 = new a8(1, b87Var.G, context, false, true);
            a8Var11.j(xd6.M0(2131751319, null), R.drawable.msg_delete, null);
            int i14 = xrb.q7;
            int i15 = xrb.p7;
            a8Var11.c(i14, i15);
            final byte b16 = 9;
            a8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: j77
                public final /* synthetic */ v77 b;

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
                    v77 v77Var32 = this.b;
                    switch (b52) {
                        case 0:
                            v77Var32.d0.d.d = null;
                            v77Var32.e.e(false);
                            v77Var32.g(false, false);
                            v77Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            p77 p77Var2 = v77Var32.e;
                            b87 b87Var2 = v77Var32.d0;
                            if (v77Var32.a(null) != null) {
                                if (p77Var2.v - p77Var2.u <= ef7.s1(b87Var2.x).l4.W1.f()) {
                                    fqb fqbVar = p77Var2.W;
                                    a77 a = v77Var32.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                                    e77 e77Var4 = b87Var2.d;
                                    int i72 = p77Var2.u;
                                    e77Var4.e = i72;
                                    int i82 = p77Var2.v;
                                    e77Var4.f = i82;
                                    e77Var4.d = ru1.b(i72, i82, a);
                                    b87Var2.b();
                                    b87Var2.a(true);
                                    break;
                                } else {
                                    v77Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            p77 p77Var3 = v77Var32.e;
                            b87 b87Var3 = v77Var32.d0;
                            e77 e77Var5 = b87Var3.d;
                            int i92 = b87Var3.x;
                            boolean z72 = b87Var3.b;
                            if (e77Var5.d != null && !z72) {
                                e77Var5.d = null;
                                p77Var3.e(false);
                                v77Var32.g(false, true);
                                v77Var32.l(true);
                                break;
                            } else if (p77Var3.v - p77Var3.u <= ef7.s1(i92).l4.W1.f()) {
                                a77 a2 = v77Var32.a(null);
                                if (a2 != null) {
                                    if (!p77Var3.w()) {
                                        e77Var5.e = 0;
                                        int min = Math.min(ef7.s1(i92).l4.W1.f(), ru1.d(a2));
                                        e77Var5.f = min;
                                        e77Var5.d = ru1.b(e77Var5.e, min, a2);
                                        View b62 = v77Var32.b();
                                        if (b62 instanceof fc2) {
                                            p77Var3.Z((fc2) b62, e77Var5.e, e77Var5.f);
                                        }
                                        if (!z72) {
                                            v77Var32.s.getSwipeBack().e(v77Var32.J);
                                        }
                                        v77Var32.g(true, true);
                                        break;
                                    } else {
                                        e77Var5.e = p77Var3.u;
                                        e77Var5.f = p77Var3.v;
                                        fqb fqbVar2 = p77Var3.W;
                                        e77Var5.d = ru1.b(e77Var5.e, e77Var5.f, v77Var32.a(fqbVar2 != null ? ((fc2) fqbVar2).getMessageObject() : null));
                                        b87Var3.b();
                                        b87Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                v77Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            v77Var32.d0.c(false);
                            break;
                        case 4:
                            v77Var32.d0.c(false);
                            break;
                        case 5:
                            v77Var32.d0.a(true);
                            break;
                        case 6:
                            b87 b87Var4 = v77Var32.d0;
                            if (!b87Var4.b) {
                                ms1 ms1Var = (ms1) b87Var4;
                                ms1Var.a(true);
                                cv1 cv1Var = ms1Var.I;
                                cv1Var.F5 = null;
                                cv1Var.D5 = null;
                                cv1Var.x5.f(null, null, cv1Var.l6, null);
                                cv1Var.C6();
                                break;
                            } else {
                                ms1 ms1Var2 = (ms1) b87Var4;
                                ms1Var2.a(true);
                                cv1 cv1Var2 = ms1Var2.I;
                                cv1Var2.D5 = null;
                                cv1Var2.cc(cv1Var2.F5);
                                break;
                            }
                        case 7:
                            v77Var32.d0.c(true);
                            break;
                        case 8:
                            v77Var32.d0.a(true);
                            break;
                        case 9:
                            ms1 ms1Var3 = (ms1) v77Var32.d0;
                            ms1Var3.a(true);
                            cv1 cv1Var3 = ms1Var3.I;
                            cv1Var3.x5.d(null, cv1Var3.l6);
                            cv1Var3.C6();
                            break;
                        case 10:
                            v77Var32.d0.a(true);
                            break;
                        case 11:
                            ms1 ms1Var4 = (ms1) v77Var32.d0;
                            ms1Var4.a(true);
                            cv1 cv1Var4 = ms1Var4.I;
                            cv1Var4.Y5 = null;
                            pr1 pr1Var = cv1Var4.a0;
                            if (pr1Var != null) {
                                pr1Var.M3 = null;
                                pr1Var.N3 = false;
                            }
                            e77 e77Var6 = cv1Var4.x5;
                            if (e77Var6 != null) {
                                i62 = ((e) cv1Var4).currentAccount;
                                a77 a77Var = cv1Var4.F5;
                                e77Var6.e(i62, null, null, a77Var == cv1Var4.m4 ? null : a77Var, cv1Var4.D5, cv1Var4.H5);
                            }
                            cv1Var4.C6();
                            break;
                        case 12:
                            e77 e77Var7 = v77Var32.d0.d;
                            if (e77Var7.o) {
                                boolean z8 = !e77Var7.q;
                                e77Var7.q = z8;
                                v77Var32.H.a(z8, true);
                                v77Var32.I.a(e77Var7.q, true);
                                if (v77Var32.r.e.size() > 0 && (message2 = ((a77) v77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = e77Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (v77Var32.r.f.size() > 0 && (message = ((a77) v77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = e77Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                v77Var32.i();
                                v77Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            e77 e77Var8 = v77Var32.d0.d;
                            boolean z11 = e77Var8.r;
                            e77Var8.r = !z11;
                            v77Var32.F.a(z11, true);
                            if (v77Var32.r.e.size() > 0 && (message4 = ((a77) v77Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = e77Var8.r;
                            }
                            if (v77Var32.r.f.size() > 0 && (message3 = ((a77) v77Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = e77Var8.r;
                            }
                            v77Var32.i();
                            v77Var32.V = true;
                            break;
                    }
                }
            });
            a8Var11.h(0.12f, i15);
            this.s.a(a8Var11, rwe.o(-1, 48));
            a87 a87Var8 = a87Var;
            a87Var8.a(e77Var.k, false);
            a87 a87Var9 = a87Var2;
            v77 v77Var4 = this;
            a87Var8.setOnClickListener(new n77(this, z, context, a87Var9, a87Var8, (byte) 0));
            v77Var = v77Var4;
            if (a87Var9 != null) {
                a87Var9.setOnClickListener(new dy4(v77Var4, a87Var9, a87Var8, (byte) 8));
                v77Var = v77Var4;
            }
        }
        context2 = context;
        v77Var2 = v77Var;
        i2 = v77Var2.a;
        if (i2 == 1) {
        }
        m = v77Var2.e.m(context2);
        v77Var2.d = m;
        m.setElevation(hl.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        v77Var2.addView(m, rwe.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / hl.p, 0.0f, 0.0f));
        v77Var2.e.Q(v77Var2.f);
    }

    public final a77 a(a77 a77Var) {
        v67 v67Var;
        e77 e77Var = this.d0.d;
        c77 c77Var = e77Var.a;
        if (c77Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = c77Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (v67Var = (v67) e77Var.a.d.valueAt(0)) == null) {
            return (a77) e77Var.a.e.get(0);
        }
        if (v67Var.i) {
            if (a77Var != null) {
                return a77Var;
            }
            ru1 ru1Var = e77Var.d;
            if (ru1Var != null) {
                return ru1Var.a;
            }
        }
        return v67Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        a77 a = a(null);
        if (a != null) {
            while (true) {
                fu fuVar = this.f;
                if (i >= fuVar.getChildCount()) {
                    break;
                }
                childAt = fuVar.getChildAt(i);
                sm5 sm5Var = (sm5) childAt;
                i = (sm5Var.getMessageObject() == null || !(sm5Var.getMessageObject() == a || sm5Var.getMessageObject().e1() == a.e1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final v67 c(a77 a77Var) {
        if (a77Var.c1() == 0) {
            return null;
        }
        v67 v67Var = (v67) this.r.d.get(a77Var.c1());
        if (v67Var == null || (v67Var.d.size() > 1 && v67Var.d(a77Var) != null)) {
            return v67Var;
        }
        return null;
    }

    public final boolean d(fc2 fc2Var) {
        a77 a;
        if (fc2Var == null || fc2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return fc2Var.getMessageObject() == a || fc2Var.getMessageObject().e1() == a.e1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        y81 y81Var = this.b;
        i77 i77Var = this.c;
        if (z) {
            i77Var.setTranslationY(0.0f);
            y81Var.invalidateOutline();
            y81Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            i77Var.setTranslationY(i);
            y81Var.invalidateOutline();
            y81Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + y81Var.getMeasuredHeight()) - hl.M(2.0f));
        }
        float x = y81Var.getX();
        jqb jqbVar = this.d;
        jqbVar.setTranslationX(x);
        jqbVar.setTranslationY(y81Var.getY());
    }

    public final void f() {
        b87 b87Var = this.d0;
        new e31(b87Var, b87Var.G).I(R.raw.error, xd6.M0(2131746156, null), xd6.M0(2131746155, null)).j();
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
        a8 a8Var = this.E;
        a8 a8Var2 = this.y;
        o77 o77Var = this.x;
        o77 o77Var2 = this.w;
        if (!z2) {
            if (o77Var2 != null) {
                o77Var2.setAlpha(!z ? 1.0f : 0.0f);
                o77Var2.setVisibility(!z ? 0 : 4);
            }
            if (o77Var != null) {
                o77Var.setAlpha(z ? 1.0f : 0.0f);
                o77Var.setVisibility(z ? 0 : 4);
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
        this.Q = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        if (o77Var2 != null) {
            o77Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(o77Var2, (Property<o77, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (o77Var != null) {
            o77Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(o77Var, (Property<o77, Float>) property, z ? 1.0f : 0.0f));
        }
        if (a8Var2 != null) {
            a8Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(a8Var2, (Property<a8, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (a8Var != null) {
            a8Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(a8Var, (Property<a8, Float>) property, z ? 1.0f : 0.0f));
        }
        this.Q.playTogether(arrayList);
        this.Q.setDuration(360L);
        this.Q.setInterpolator(v43.h);
        this.Q.addListener(new jg4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(fc2 fc2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            e77 e77Var = this.d0.d;
            if (!e77Var.n && (uRLSpan = e77Var.w) != null && (webPage = e77Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                fc2Var.t3(uRLSpan);
                return;
            }
        }
        fc2Var.t3(null);
    }

    public final void i() {
        int i;
        b87 b87Var = this.d0;
        e77 e77Var = b87Var.d;
        r77 r77Var = this.h;
        if (r77Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            a77 a77Var = (a77) this.r.f.get(i2);
            a77Var.M1 = true;
            a77Var.h2 = b87Var.a;
            boolean z = e77Var.k;
            TLRPC.Message message = a77Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                a77Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                a77Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = e77Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = a77Var.k.media;
                        messageMedia2.webpage = e77Var.v;
                        boolean z2 = e77Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        a77Var.y = null;
                        a77Var.o0();
                        a77Var.p0 = null;
                        a77Var.q0 = null;
                        a77Var.n0 = null;
                        a77Var.o0 = null;
                        a77Var.r0(true);
                        a77Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (e77Var.l) {
                a77Var.z = null;
            } else {
                a77Var.k0();
            }
            if (a77Var.S3()) {
                d77 d77Var = (d77) a77Var.k.media;
                d77Var.results.total_voters = e77Var.l ? 0 : d77Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !e77Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            r77Var.U((v67) this.r.d.valueAt(i4));
        }
        this.n.l(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        b87 b87Var = this.d0;
        boolean z = b87Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        fu fuVar = this.f;
        if (z) {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(hl.M(8.0f) + fuVar.getMeasuredWidth());
        } else {
            int measuredHeight = fuVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < fuVar.getChildCount(); i3++) {
                View childAt = fuVar.getChildAt(i3);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            c77 c77Var = this.r;
            if (c77Var == null || i2 == 0 || i2 > c77Var.f.size()) {
                this.S = 0;
            } else {
                int d = b00.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((fuVar.getMeasuredHeight() - this.S) + d) - ((int) ((((hl.q.y - (Build.VERSION.SDK_INT >= 35 ? hl.n : 0)) * 0.8f) - this.a0) - hl.M(8.0f))), this.S);
            }
            float z2 = dp1.z(getMeasuredHeight() - hl.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - hl.M(8.0f)), 2.0f, hl.M(8.0f)) - this.S;
            this.T = z2;
            if (z2 > hl.M(8.0f)) {
                this.T = hl.M(8.0f);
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
        ValueAnimator valueAnimator = b87Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        b87Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: k77
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                v77 v77Var = v77.this;
                int i5 = (int) ((v77Var.S * floatValue) + (i * f3));
                v77Var.U = i5;
                v77Var.e((v77Var.T * floatValue) + (f * f3), i5);
            }
        });
        b87Var.h.setDuration(250L);
        b87Var.h.setInterpolator(jb2.V);
        b87Var.h.addListener(new cf5((Object) this, (byte) 16));
        hl.e3(b87Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        a77 a77Var;
        b87 b87Var = this.d0;
        e77 e77Var = b87Var.d;
        if (this.a == 0) {
            p77 p77Var = this.e;
            if (p77Var.v - p77Var.u <= ef7.s1(b87Var.x).l4.W1.f()) {
                fqb fqbVar = p77Var.W;
                a77 a = a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                if (e77Var.d != null && p77Var.w()) {
                    e77Var.e = p77Var.u;
                    e77Var.f = p77Var.v;
                    if (a != null) {
                        ru1 ru1Var = e77Var.d;
                        if (ru1Var.m || (a77Var = ru1Var.a) == null || a77Var.e1() != a.e1()) {
                            e77Var.d = ru1.b(e77Var.e, e77Var.f, a);
                            b87Var.b();
                        }
                    }
                }
                p77Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        b87 b87Var = this.d0;
        TLRPC.User user = b87Var.n;
        e77 e77Var = b87Var.d;
        TLRPC.Chat chat = b87Var.r;
        i77 i77Var = this.c;
        int i = this.a;
        if (i == 1) {
            c77 c77Var = e77Var.b;
            i77Var.b(xd6.G(c77Var == null ? 0 : c77Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            i77Var.a(!e77Var.h ? e77Var.m ? user != null ? xd6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, wv2.m(0, user.first_name, user.last_name)) : (!gd2.T(chat) || chat.megagroup) ? xd6.M0(2131750529, null) : xd6.M0(2131750530, null) : user != null ? xd6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, wv2.m(0, user.first_name, user.last_name)) : (!gd2.T(chat) || chat.megagroup) ? xd6.M0(2131750532, null) : xd6.M0(2131750533, null) : !e77Var.k ? user != null ? xd6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, wv2.m(0, user.first_name, user.last_name)) : (!gd2.T(chat) || chat.megagroup) ? xd6.M0(2131750529, null) : xd6.M0(2131750530, null) : user != null ? xd6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, wv2.m(0, user.first_name, user.last_name)) : (!gd2.T(chat) || chat.megagroup) ? xd6.M0(2131750532, null) : xd6.M0(2131750533, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    i77Var.b(xd6.M0(2131748294, null), z);
                    i77Var.a(xd6.M0(2131748295, null), z);
                    return;
                }
                return;
            }
            if (e77Var.d == null || !e77Var.a.j) {
                i77Var.b(xd6.M0(2131748291, null), z);
                i77Var.a(e77Var.a.j ? xd6.M0(2131748292, null) : "", z);
            } else {
                i77Var.b(xd6.M0(2131746601, null), z);
                i77Var.a(xd6.M0(2131746600, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            hl.e0(this.f, new lk3(this, (byte) 28));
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
        b87 b87Var = this.d0;
        b87Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = b87Var.w;
        y81 y81Var = this.b;
        if (z2) {
            y81Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).topMargin = hl.M(8.0f);
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).bottomMargin = hl.M(8.0f);
            y81Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(hl.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).bottomMargin = 0;
            y81Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - hl.M(6.0f)) - this.a0;
            if (y81Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                y81Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            y81Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - y81Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                a77 a77Var = (a77) this.r.f.get(i4);
                a77Var.d2 = b87Var.w ? y81Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - hl.M(16.0f);
                a77Var.S1 = false;
                a77Var.M1 = true;
                jr jrVar = this.n;
                if (jrVar != null) {
                    jrVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size;
        super.onMeasure(i, i2);
    }
}
