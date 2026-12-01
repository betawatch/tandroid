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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w87 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final a8 E;
    public final b97 F;
    public final FrameLayout G;
    public final b97 H;
    public final b97 I;
    public final int J;
    public final v07 K;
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
    public final k91 b;
    public int b0;
    public final j87 c;
    public boolean c0;
    public final prb d;
    public final /* synthetic */ c97 d0;
    public final q87 e;
    public final eu f;
    public final s87 h;
    public final ir n;
    public c87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final p87 w;
    public final p87 x;
    public final a8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06db  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, wtb] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w87(c97 c97Var, Context context, int i) {
        super(r5);
        e87 e87Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        w87 w87Var;
        boolean z;
        b97 b97Var;
        b97 b97Var2;
        w87 w87Var2;
        int i2;
        prb m;
        boolean z2;
        ?? r11;
        int i3;
        e87 e87Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = c97Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new v07((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new a7(this, (byte) 11));
        byte b3 = 6;
        k91 k91Var = new k91(b3, context3, this);
        this.b = k91Var;
        y87 y87Var = c97Var.G;
        boolean z4 = c97Var.b;
        e87 e87Var3 = c97Var.d;
        Drawable l = ((mv1) y87Var).l();
        if (((mv1) y87Var).f == null) {
            int i4 = ctb.a;
        }
        k91Var.U(l);
        k91Var.setOccupyStatusBar(false);
        k91Var.setOutlineProvider(new ol0(this, b3));
        k91Var.setClipToOutline(true);
        k91Var.setElevation(gl.M(4.0f));
        j87 j87Var = new j87(context3, y87Var);
        this.c = j87Var;
        aub.h(ctb.s8, y87Var, j87Var);
        q87 q87Var = new q87(this);
        this.e = q87Var;
        q87Var.D = new hs1(this, b);
        byte b4 = 26;
        eu euVar = new eu(this, context3, y87Var, b4);
        this.f = euVar;
        s87 s87Var = new s87(this, euVar, y87Var);
        this.h = s87Var;
        euVar.setItemAnimator(s87Var);
        euVar.setOnScrollListener(new tp2(this, b4));
        euVar.setOnItemClickListener(new t87(this));
        ir irVar = new ir(this, (byte) 5);
        this.n = irVar;
        euVar.setAdapter(irVar);
        euVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        h77 h77Var = new h77(this, b);
        byte b5 = 9;
        h77Var.O = new nr1(this, b5);
        euVar.setClipToPadding(false);
        euVar.setLayoutManager(h77Var);
        euVar.i(new or1(b5));
        k91Var.addView(euVar);
        addView(k91Var, uxe.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        k91Var.addView(j87Var, uxe.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, y87Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new n87(this, (byte) 1));
        ul0 c = c97Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(hzd.k(y87Var));
        c.r(gl.M(8.0f));
        c.S.e = true;
        c.s(gl.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, uxe.c(-2.0f, -2));
        if (i == 0) {
            c87 c87Var = e87Var3.a;
            boolean z5 = e87Var3.s;
            if (c87Var != null) {
                boolean z6 = c87Var.j;
                float f = 48.0f;
                if (!z6 || e87Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    e87Var = e87Var3;
                } else {
                    LinearLayout i5 = mm9.i(context3, 1);
                    if (z4) {
                        i3 = 2131746149;
                        e87Var2 = e87Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        e87Var2 = e87Var3;
                        obj = null;
                        a8 a8Var = new a8(0, c97Var.G, context3, true, false);
                        a8Var.j(ve6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: k87
                            public final /* synthetic */ w87 b;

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
                                byte b6 = b2;
                                w87 w87Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        w87Var3.d0.d.d = null;
                                        w87Var3.e.e(false);
                                        w87Var3.g(false, false);
                                        w87Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        q87 q87Var2 = w87Var3.e;
                                        c97 c97Var2 = w87Var3.d0;
                                        if (w87Var3.a(null) != null) {
                                            if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                                lrb lrbVar = q87Var2.W;
                                                a87 a = w87Var3.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                                e87 e87Var4 = c97Var2.d;
                                                int i7 = q87Var2.u;
                                                e87Var4.e = i7;
                                                int i8 = q87Var2.v;
                                                e87Var4.f = i8;
                                                e87Var4.d = dv1.b(i7, i8, a);
                                                c97Var2.b();
                                                c97Var2.a(true);
                                                break;
                                            } else {
                                                w87Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        q87 q87Var3 = w87Var3.e;
                                        c97 c97Var3 = w87Var3.d0;
                                        e87 e87Var5 = c97Var3.d;
                                        int i9 = c97Var3.x;
                                        boolean z7 = c97Var3.b;
                                        if (e87Var5.d != null && !z7) {
                                            e87Var5.d = null;
                                            q87Var3.e(false);
                                            w87Var3.g(false, true);
                                            w87Var3.l(true);
                                            break;
                                        } else if (q87Var3.v - q87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                            a87 a2 = w87Var3.a(null);
                                            if (a2 != null) {
                                                if (!q87Var3.w()) {
                                                    e87Var5.e = 0;
                                                    int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                                    e87Var5.f = min;
                                                    e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                                    View b7 = w87Var3.b();
                                                    if (b7 instanceof yc2) {
                                                        q87Var3.Z((yc2) b7, e87Var5.e, e87Var5.f);
                                                    }
                                                    if (!z7) {
                                                        w87Var3.s.getSwipeBack().e(w87Var3.J);
                                                    }
                                                    w87Var3.g(true, true);
                                                    break;
                                                } else {
                                                    e87Var5.e = q87Var3.u;
                                                    e87Var5.f = q87Var3.v;
                                                    lrb lrbVar2 = q87Var3.W;
                                                    e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var3.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                                    c97Var3.b();
                                                    c97Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            w87Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        w87Var3.d0.c(false);
                                        break;
                                    case 4:
                                        w87Var3.d0.c(false);
                                        break;
                                    case 5:
                                        w87Var3.d0.a(true);
                                        break;
                                    case 6:
                                        c97 c97Var4 = w87Var3.d0;
                                        if (!c97Var4.b) {
                                            ys1 ys1Var = (ys1) c97Var4;
                                            ys1Var.a(true);
                                            ov1 ov1Var = ys1Var.I;
                                            ov1Var.F5 = null;
                                            ov1Var.D5 = null;
                                            ov1Var.x5.f(null, null, ov1Var.l6, null);
                                            ov1Var.C6();
                                            break;
                                        } else {
                                            ys1 ys1Var2 = (ys1) c97Var4;
                                            ys1Var2.a(true);
                                            ov1 ov1Var2 = ys1Var2.I;
                                            ov1Var2.D5 = null;
                                            ov1Var2.bc(ov1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        w87Var3.d0.c(true);
                                        break;
                                    case 8:
                                        w87Var3.d0.a(true);
                                        break;
                                    case 9:
                                        ys1 ys1Var3 = (ys1) w87Var3.d0;
                                        ys1Var3.a(true);
                                        ov1 ov1Var3 = ys1Var3.I;
                                        ov1Var3.x5.d(null, ov1Var3.l6);
                                        ov1Var3.C6();
                                        break;
                                    case 10:
                                        w87Var3.d0.a(true);
                                        break;
                                    case 11:
                                        ys1 ys1Var4 = (ys1) w87Var3.d0;
                                        ys1Var4.a(true);
                                        ov1 ov1Var4 = ys1Var4.I;
                                        ov1Var4.Y5 = null;
                                        as1 as1Var = ov1Var4.a0;
                                        if (as1Var != null) {
                                            as1Var.M3 = null;
                                            as1Var.N3 = false;
                                        }
                                        e87 e87Var6 = ov1Var4.x5;
                                        if (e87Var6 != null) {
                                            i6 = ((e) ov1Var4).currentAccount;
                                            a87 a87Var = ov1Var4.F5;
                                            e87Var6.e(i6, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                        }
                                        ov1Var4.C6();
                                        break;
                                    case 12:
                                        e87 e87Var7 = w87Var3.d0.d;
                                        if (e87Var7.o) {
                                            boolean z8 = !e87Var7.q;
                                            e87Var7.q = z8;
                                            w87Var3.H.a(z8, true);
                                            w87Var3.I.a(e87Var7.q, true);
                                            if (w87Var3.r.e.size() > 0 && (message2 = ((a87) w87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = e87Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (w87Var3.r.f.size() > 0 && (message = ((a87) w87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = e87Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            w87Var3.i();
                                            w87Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        e87 e87Var8 = w87Var3.d0.d;
                                        boolean z11 = e87Var8.r;
                                        e87Var8.r = !z11;
                                        w87Var3.F.a(z11, true);
                                        if (w87Var3.r.e.size() > 0 && (message4 = ((a87) w87Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = e87Var8.r;
                                        }
                                        if (w87Var3.r.f.size() > 0 && (message3 = ((a87) w87Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = e87Var8.r;
                                        }
                                        w87Var3.i();
                                        w87Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(a8Var, uxe.o(-1, 48));
                        j8 j8Var = new j8(context3, y87Var);
                        aub.i(j8Var, aub.K(0.06f, ctb.E8), y87Var);
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        i5.addView(j8Var, uxe.o(-1, 8));
                        a8 a8Var2 = new a8(0, c97Var.G, context3, false, true);
                        i3 = 2131746149;
                        a8Var2.j(ve6.M0(2131746149, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: k87
                            public final /* synthetic */ w87 b;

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
                                byte b6 = z7;
                                w87 w87Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        w87Var3.d0.d.d = null;
                                        w87Var3.e.e(false);
                                        w87Var3.g(false, false);
                                        w87Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        q87 q87Var2 = w87Var3.e;
                                        c97 c97Var2 = w87Var3.d0;
                                        if (w87Var3.a(null) != null) {
                                            if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                                lrb lrbVar = q87Var2.W;
                                                a87 a = w87Var3.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                                e87 e87Var4 = c97Var2.d;
                                                int i7 = q87Var2.u;
                                                e87Var4.e = i7;
                                                int i8 = q87Var2.v;
                                                e87Var4.f = i8;
                                                e87Var4.d = dv1.b(i7, i8, a);
                                                c97Var2.b();
                                                c97Var2.a(true);
                                                break;
                                            } else {
                                                w87Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        q87 q87Var3 = w87Var3.e;
                                        c97 c97Var3 = w87Var3.d0;
                                        e87 e87Var5 = c97Var3.d;
                                        int i9 = c97Var3.x;
                                        boolean z72 = c97Var3.b;
                                        if (e87Var5.d != null && !z72) {
                                            e87Var5.d = null;
                                            q87Var3.e(false);
                                            w87Var3.g(false, true);
                                            w87Var3.l(true);
                                            break;
                                        } else if (q87Var3.v - q87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                            a87 a2 = w87Var3.a(null);
                                            if (a2 != null) {
                                                if (!q87Var3.w()) {
                                                    e87Var5.e = 0;
                                                    int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                                    e87Var5.f = min;
                                                    e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                                    View b7 = w87Var3.b();
                                                    if (b7 instanceof yc2) {
                                                        q87Var3.Z((yc2) b7, e87Var5.e, e87Var5.f);
                                                    }
                                                    if (!z72) {
                                                        w87Var3.s.getSwipeBack().e(w87Var3.J);
                                                    }
                                                    w87Var3.g(true, true);
                                                    break;
                                                } else {
                                                    e87Var5.e = q87Var3.u;
                                                    e87Var5.f = q87Var3.v;
                                                    lrb lrbVar2 = q87Var3.W;
                                                    e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var3.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                                    c97Var3.b();
                                                    c97Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            w87Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        w87Var3.d0.c(false);
                                        break;
                                    case 4:
                                        w87Var3.d0.c(false);
                                        break;
                                    case 5:
                                        w87Var3.d0.a(true);
                                        break;
                                    case 6:
                                        c97 c97Var4 = w87Var3.d0;
                                        if (!c97Var4.b) {
                                            ys1 ys1Var = (ys1) c97Var4;
                                            ys1Var.a(true);
                                            ov1 ov1Var = ys1Var.I;
                                            ov1Var.F5 = null;
                                            ov1Var.D5 = null;
                                            ov1Var.x5.f(null, null, ov1Var.l6, null);
                                            ov1Var.C6();
                                            break;
                                        } else {
                                            ys1 ys1Var2 = (ys1) c97Var4;
                                            ys1Var2.a(true);
                                            ov1 ov1Var2 = ys1Var2.I;
                                            ov1Var2.D5 = null;
                                            ov1Var2.bc(ov1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        w87Var3.d0.c(true);
                                        break;
                                    case 8:
                                        w87Var3.d0.a(true);
                                        break;
                                    case 9:
                                        ys1 ys1Var3 = (ys1) w87Var3.d0;
                                        ys1Var3.a(true);
                                        ov1 ov1Var3 = ys1Var3.I;
                                        ov1Var3.x5.d(null, ov1Var3.l6);
                                        ov1Var3.C6();
                                        break;
                                    case 10:
                                        w87Var3.d0.a(true);
                                        break;
                                    case 11:
                                        ys1 ys1Var4 = (ys1) w87Var3.d0;
                                        ys1Var4.a(true);
                                        ov1 ov1Var4 = ys1Var4.I;
                                        ov1Var4.Y5 = null;
                                        as1 as1Var = ov1Var4.a0;
                                        if (as1Var != null) {
                                            as1Var.M3 = null;
                                            as1Var.N3 = false;
                                        }
                                        e87 e87Var6 = ov1Var4.x5;
                                        if (e87Var6 != null) {
                                            i6 = ((e) ov1Var4).currentAccount;
                                            a87 a87Var = ov1Var4.F5;
                                            e87Var6.e(i6, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                        }
                                        ov1Var4.C6();
                                        break;
                                    case 12:
                                        e87 e87Var7 = w87Var3.d0.d;
                                        if (e87Var7.o) {
                                            boolean z8 = !e87Var7.q;
                                            e87Var7.q = z8;
                                            w87Var3.H.a(z8, true);
                                            w87Var3.I.a(e87Var7.q, true);
                                            if (w87Var3.r.e.size() > 0 && (message2 = ((a87) w87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = e87Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (w87Var3.r.f.size() > 0 && (message = ((a87) w87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = e87Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            w87Var3.i();
                                            w87Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        e87 e87Var8 = w87Var3.d0.d;
                                        boolean z11 = e87Var8.r;
                                        e87Var8.r = !z11;
                                        w87Var3.F.a(z11, true);
                                        if (w87Var3.r.e.size() > 0 && (message4 = ((a87) w87Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = e87Var8.r;
                                        }
                                        if (w87Var3.r.f.size() > 0 && (message3 = ((a87) w87Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = e87Var8.r;
                                        }
                                        w87Var3.i();
                                        w87Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(a8Var2, uxe.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(i5);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i6 = i3;
                    ?? r112 = obj;
                    p87 p87Var = new p87(context, 1, true, false, c97Var.G, (byte) 0);
                    this.w = p87Var;
                    p87Var.j(ve6.M0(z4 ? i6 : 2131745373, r112), R.drawable.menu_select_quote, r112);
                    p87 p87Var2 = new p87(context, 1, true, false, c97Var.G, (byte) 1);
                    context3 = context;
                    this.x = p87Var2;
                    p87Var2.j(ve6.M0(2131752029, r112), R.drawable.menu_quote_delete, r112);
                    int i7 = ctb.I5;
                    Drawable Y = ctb.Y(ctb.v0(i7, y87Var), 6, 0);
                    wtb M = aub.M(i7);
                    frameLayout.setBackground(Y);
                    aub.j(frameLayout, Y, r112, M, y87Var);
                    final byte b6 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: k87
                        public final /* synthetic */ w87 b;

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
                            byte b62 = b6;
                            w87 w87Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    w87Var3.d0.d.d = null;
                                    w87Var3.e.e(false);
                                    w87Var3.g(false, false);
                                    w87Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    q87 q87Var2 = w87Var3.e;
                                    c97 c97Var2 = w87Var3.d0;
                                    if (w87Var3.a(null) != null) {
                                        if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                            lrb lrbVar = q87Var2.W;
                                            a87 a = w87Var3.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                            e87 e87Var4 = c97Var2.d;
                                            int i72 = q87Var2.u;
                                            e87Var4.e = i72;
                                            int i8 = q87Var2.v;
                                            e87Var4.f = i8;
                                            e87Var4.d = dv1.b(i72, i8, a);
                                            c97Var2.b();
                                            c97Var2.a(true);
                                            break;
                                        } else {
                                            w87Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    q87 q87Var3 = w87Var3.e;
                                    c97 c97Var3 = w87Var3.d0;
                                    e87 e87Var5 = c97Var3.d;
                                    int i9 = c97Var3.x;
                                    boolean z72 = c97Var3.b;
                                    if (e87Var5.d != null && !z72) {
                                        e87Var5.d = null;
                                        q87Var3.e(false);
                                        w87Var3.g(false, true);
                                        w87Var3.l(true);
                                        break;
                                    } else if (q87Var3.v - q87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                        a87 a2 = w87Var3.a(null);
                                        if (a2 != null) {
                                            if (!q87Var3.w()) {
                                                e87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                                e87Var5.f = min;
                                                e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                                View b7 = w87Var3.b();
                                                if (b7 instanceof yc2) {
                                                    q87Var3.Z((yc2) b7, e87Var5.e, e87Var5.f);
                                                }
                                                if (!z72) {
                                                    w87Var3.s.getSwipeBack().e(w87Var3.J);
                                                }
                                                w87Var3.g(true, true);
                                                break;
                                            } else {
                                                e87Var5.e = q87Var3.u;
                                                e87Var5.f = q87Var3.v;
                                                lrb lrbVar2 = q87Var3.W;
                                                e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var3.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                                c97Var3.b();
                                                c97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        w87Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    w87Var3.d0.c(false);
                                    break;
                                case 4:
                                    w87Var3.d0.c(false);
                                    break;
                                case 5:
                                    w87Var3.d0.a(true);
                                    break;
                                case 6:
                                    c97 c97Var4 = w87Var3.d0;
                                    if (!c97Var4.b) {
                                        ys1 ys1Var = (ys1) c97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.C6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) c97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.bc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    w87Var3.d0.c(true);
                                    break;
                                case 8:
                                    w87Var3.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) w87Var3.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.C6();
                                    break;
                                case 10:
                                    w87Var3.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) w87Var3.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    e87 e87Var6 = ov1Var4.x5;
                                    if (e87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        a87 a87Var = ov1Var4.F5;
                                        e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.C6();
                                    break;
                                case 12:
                                    e87 e87Var7 = w87Var3.d0.d;
                                    if (e87Var7.o) {
                                        boolean z8 = !e87Var7.q;
                                        e87Var7.q = z8;
                                        w87Var3.H.a(z8, true);
                                        w87Var3.I.a(e87Var7.q, true);
                                        if (w87Var3.r.e.size() > 0 && (message2 = ((a87) w87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (w87Var3.r.f.size() > 0 && (message = ((a87) w87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        w87Var3.i();
                                        w87Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e87 e87Var8 = w87Var3.d0.d;
                                    boolean z11 = e87Var8.r;
                                    e87Var8.r = !z11;
                                    w87Var3.F.a(z11, true);
                                    if (w87Var3.r.e.size() > 0 && (message4 = ((a87) w87Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = e87Var8.r;
                                    }
                                    if (w87Var3.r.f.size() > 0 && (message3 = ((a87) w87Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = e87Var8.r;
                                    }
                                    w87Var3.i();
                                    w87Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(p87Var, uxe.c(48.0f, -1));
                    frameLayout.addView(p87Var2, uxe.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, uxe.o(-1, 48));
                    e87Var = e87Var2;
                    r11 = r112;
                }
                if (!e87Var.t && !z2 && !e87Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    a8 a8Var3 = new a8(1, c97Var.G, context3, false, false);
                    this.y = a8Var3;
                    a8Var3.j(ve6.M0(2131745972, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 3;
                    a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: k87
                        public final /* synthetic */ w87 b;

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
                            byte b62 = b7;
                            w87 w87Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    w87Var3.d0.d.d = null;
                                    w87Var3.e.e(false);
                                    w87Var3.g(false, false);
                                    w87Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    q87 q87Var2 = w87Var3.e;
                                    c97 c97Var2 = w87Var3.d0;
                                    if (w87Var3.a(null) != null) {
                                        if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                            lrb lrbVar = q87Var2.W;
                                            a87 a = w87Var3.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                            e87 e87Var4 = c97Var2.d;
                                            int i72 = q87Var2.u;
                                            e87Var4.e = i72;
                                            int i8 = q87Var2.v;
                                            e87Var4.f = i8;
                                            e87Var4.d = dv1.b(i72, i8, a);
                                            c97Var2.b();
                                            c97Var2.a(true);
                                            break;
                                        } else {
                                            w87Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    q87 q87Var3 = w87Var3.e;
                                    c97 c97Var3 = w87Var3.d0;
                                    e87 e87Var5 = c97Var3.d;
                                    int i9 = c97Var3.x;
                                    boolean z72 = c97Var3.b;
                                    if (e87Var5.d != null && !z72) {
                                        e87Var5.d = null;
                                        q87Var3.e(false);
                                        w87Var3.g(false, true);
                                        w87Var3.l(true);
                                        break;
                                    } else if (q87Var3.v - q87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                        a87 a2 = w87Var3.a(null);
                                        if (a2 != null) {
                                            if (!q87Var3.w()) {
                                                e87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                                e87Var5.f = min;
                                                e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                                View b72 = w87Var3.b();
                                                if (b72 instanceof yc2) {
                                                    q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                                }
                                                if (!z72) {
                                                    w87Var3.s.getSwipeBack().e(w87Var3.J);
                                                }
                                                w87Var3.g(true, true);
                                                break;
                                            } else {
                                                e87Var5.e = q87Var3.u;
                                                e87Var5.f = q87Var3.v;
                                                lrb lrbVar2 = q87Var3.W;
                                                e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var3.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                                c97Var3.b();
                                                c97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        w87Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    w87Var3.d0.c(false);
                                    break;
                                case 4:
                                    w87Var3.d0.c(false);
                                    break;
                                case 5:
                                    w87Var3.d0.a(true);
                                    break;
                                case 6:
                                    c97 c97Var4 = w87Var3.d0;
                                    if (!c97Var4.b) {
                                        ys1 ys1Var = (ys1) c97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.C6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) c97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.bc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    w87Var3.d0.c(true);
                                    break;
                                case 8:
                                    w87Var3.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) w87Var3.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.C6();
                                    break;
                                case 10:
                                    w87Var3.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) w87Var3.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    e87 e87Var6 = ov1Var4.x5;
                                    if (e87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        a87 a87Var = ov1Var4.F5;
                                        e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.C6();
                                    break;
                                case 12:
                                    e87 e87Var7 = w87Var3.d0.d;
                                    if (e87Var7.o) {
                                        boolean z8 = !e87Var7.q;
                                        e87Var7.q = z8;
                                        w87Var3.H.a(z8, true);
                                        w87Var3.I.a(e87Var7.q, true);
                                        if (w87Var3.r.e.size() > 0 && (message2 = ((a87) w87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (w87Var3.r.f.size() > 0 && (message = ((a87) w87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        w87Var3.i();
                                        w87Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e87 e87Var8 = w87Var3.d0.d;
                                    boolean z11 = e87Var8.r;
                                    e87Var8.r = !z11;
                                    w87Var3.F.a(z11, true);
                                    if (w87Var3.r.e.size() > 0 && (message4 = ((a87) w87Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = e87Var8.r;
                                    }
                                    if (w87Var3.r.f.size() > 0 && (message3 = ((a87) w87Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = e87Var8.r;
                                    }
                                    w87Var3.i();
                                    w87Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    a8 a8Var4 = new a8(1, c97Var.G, context3, false, false);
                    this.E = a8Var4;
                    a8Var4.j(ve6.M0(2131746147, r11), R.drawable.msg_forward_replace, r11);
                    final byte b8 = 4;
                    a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: k87
                        public final /* synthetic */ w87 b;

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
                            byte b62 = b8;
                            w87 w87Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    w87Var3.d0.d.d = null;
                                    w87Var3.e.e(false);
                                    w87Var3.g(false, false);
                                    w87Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    q87 q87Var2 = w87Var3.e;
                                    c97 c97Var2 = w87Var3.d0;
                                    if (w87Var3.a(null) != null) {
                                        if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                            lrb lrbVar = q87Var2.W;
                                            a87 a = w87Var3.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                            e87 e87Var4 = c97Var2.d;
                                            int i72 = q87Var2.u;
                                            e87Var4.e = i72;
                                            int i8 = q87Var2.v;
                                            e87Var4.f = i8;
                                            e87Var4.d = dv1.b(i72, i8, a);
                                            c97Var2.b();
                                            c97Var2.a(true);
                                            break;
                                        } else {
                                            w87Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    q87 q87Var3 = w87Var3.e;
                                    c97 c97Var3 = w87Var3.d0;
                                    e87 e87Var5 = c97Var3.d;
                                    int i9 = c97Var3.x;
                                    boolean z72 = c97Var3.b;
                                    if (e87Var5.d != null && !z72) {
                                        e87Var5.d = null;
                                        q87Var3.e(false);
                                        w87Var3.g(false, true);
                                        w87Var3.l(true);
                                        break;
                                    } else if (q87Var3.v - q87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                        a87 a2 = w87Var3.a(null);
                                        if (a2 != null) {
                                            if (!q87Var3.w()) {
                                                e87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                                e87Var5.f = min;
                                                e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                                View b72 = w87Var3.b();
                                                if (b72 instanceof yc2) {
                                                    q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                                }
                                                if (!z72) {
                                                    w87Var3.s.getSwipeBack().e(w87Var3.J);
                                                }
                                                w87Var3.g(true, true);
                                                break;
                                            } else {
                                                e87Var5.e = q87Var3.u;
                                                e87Var5.f = q87Var3.v;
                                                lrb lrbVar2 = q87Var3.W;
                                                e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var3.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                                c97Var3.b();
                                                c97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        w87Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    w87Var3.d0.c(false);
                                    break;
                                case 4:
                                    w87Var3.d0.c(false);
                                    break;
                                case 5:
                                    w87Var3.d0.a(true);
                                    break;
                                case 6:
                                    c97 c97Var4 = w87Var3.d0;
                                    if (!c97Var4.b) {
                                        ys1 ys1Var = (ys1) c97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.C6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) c97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.bc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    w87Var3.d0.c(true);
                                    break;
                                case 8:
                                    w87Var3.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) w87Var3.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.C6();
                                    break;
                                case 10:
                                    w87Var3.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) w87Var3.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    e87 e87Var6 = ov1Var4.x5;
                                    if (e87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        a87 a87Var = ov1Var4.F5;
                                        e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.C6();
                                    break;
                                case 12:
                                    e87 e87Var7 = w87Var3.d0.d;
                                    if (e87Var7.o) {
                                        boolean z8 = !e87Var7.q;
                                        e87Var7.q = z8;
                                        w87Var3.H.a(z8, true);
                                        w87Var3.I.a(e87Var7.q, true);
                                        if (w87Var3.r.e.size() > 0 && (message2 = ((a87) w87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (w87Var3.r.f.size() > 0 && (message = ((a87) w87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        w87Var3.i();
                                        w87Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e87 e87Var8 = w87Var3.d0.d;
                                    boolean z11 = e87Var8.r;
                                    e87Var8.r = !z11;
                                    w87Var3.F.a(z11, true);
                                    if (w87Var3.r.e.size() > 0 && (message4 = ((a87) w87Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = e87Var8.r;
                                    }
                                    if (w87Var3.r.f.size() > 0 && (message3 = ((a87) w87Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = e87Var8.r;
                                    }
                                    w87Var3.i();
                                    w87Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(a8Var4, uxe.c(f2, -1));
                    frameLayout2.addView(a8Var3, uxe.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, uxe.o(-1, 48));
                }
                if (!z2 && !e87Var.u) {
                    View j8Var2 = new j8(context3, y87Var);
                    aub.i(j8Var2, aub.K(0.06f, ctb.E8), y87Var);
                    j8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var2, uxe.o(-1, 8));
                }
                g(e87Var.d != null, false);
                a8 a8Var5 = new a8(1, c97Var.G, context3, false, false);
                a8Var5.j(ve6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b9 = 5;
                a8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: k87
                    public final /* synthetic */ w87 b;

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
                        byte b62 = b9;
                        w87 w87Var3 = this.b;
                        switch (b62) {
                            case 0:
                                w87Var3.d0.d.d = null;
                                w87Var3.e.e(false);
                                w87Var3.g(false, false);
                                w87Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                q87 q87Var2 = w87Var3.e;
                                c97 c97Var2 = w87Var3.d0;
                                if (w87Var3.a(null) != null) {
                                    if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                        lrb lrbVar = q87Var2.W;
                                        a87 a = w87Var3.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                        e87 e87Var4 = c97Var2.d;
                                        int i72 = q87Var2.u;
                                        e87Var4.e = i72;
                                        int i8 = q87Var2.v;
                                        e87Var4.f = i8;
                                        e87Var4.d = dv1.b(i72, i8, a);
                                        c97Var2.b();
                                        c97Var2.a(true);
                                        break;
                                    } else {
                                        w87Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                q87 q87Var3 = w87Var3.e;
                                c97 c97Var3 = w87Var3.d0;
                                e87 e87Var5 = c97Var3.d;
                                int i9 = c97Var3.x;
                                boolean z72 = c97Var3.b;
                                if (e87Var5.d != null && !z72) {
                                    e87Var5.d = null;
                                    q87Var3.e(false);
                                    w87Var3.g(false, true);
                                    w87Var3.l(true);
                                    break;
                                } else if (q87Var3.v - q87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                    a87 a2 = w87Var3.a(null);
                                    if (a2 != null) {
                                        if (!q87Var3.w()) {
                                            e87Var5.e = 0;
                                            int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                            e87Var5.f = min;
                                            e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                            View b72 = w87Var3.b();
                                            if (b72 instanceof yc2) {
                                                q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                            }
                                            if (!z72) {
                                                w87Var3.s.getSwipeBack().e(w87Var3.J);
                                            }
                                            w87Var3.g(true, true);
                                            break;
                                        } else {
                                            e87Var5.e = q87Var3.u;
                                            e87Var5.f = q87Var3.v;
                                            lrb lrbVar2 = q87Var3.W;
                                            e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var3.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                            c97Var3.b();
                                            c97Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    w87Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                w87Var3.d0.c(false);
                                break;
                            case 4:
                                w87Var3.d0.c(false);
                                break;
                            case 5:
                                w87Var3.d0.a(true);
                                break;
                            case 6:
                                c97 c97Var4 = w87Var3.d0;
                                if (!c97Var4.b) {
                                    ys1 ys1Var = (ys1) c97Var4;
                                    ys1Var.a(true);
                                    ov1 ov1Var = ys1Var.I;
                                    ov1Var.F5 = null;
                                    ov1Var.D5 = null;
                                    ov1Var.x5.f(null, null, ov1Var.l6, null);
                                    ov1Var.C6();
                                    break;
                                } else {
                                    ys1 ys1Var2 = (ys1) c97Var4;
                                    ys1Var2.a(true);
                                    ov1 ov1Var2 = ys1Var2.I;
                                    ov1Var2.D5 = null;
                                    ov1Var2.bc(ov1Var2.F5);
                                    break;
                                }
                            case 7:
                                w87Var3.d0.c(true);
                                break;
                            case 8:
                                w87Var3.d0.a(true);
                                break;
                            case 9:
                                ys1 ys1Var3 = (ys1) w87Var3.d0;
                                ys1Var3.a(true);
                                ov1 ov1Var3 = ys1Var3.I;
                                ov1Var3.x5.d(null, ov1Var3.l6);
                                ov1Var3.C6();
                                break;
                            case 10:
                                w87Var3.d0.a(true);
                                break;
                            case 11:
                                ys1 ys1Var4 = (ys1) w87Var3.d0;
                                ys1Var4.a(true);
                                ov1 ov1Var4 = ys1Var4.I;
                                ov1Var4.Y5 = null;
                                as1 as1Var = ov1Var4.a0;
                                if (as1Var != null) {
                                    as1Var.M3 = null;
                                    as1Var.N3 = false;
                                }
                                e87 e87Var6 = ov1Var4.x5;
                                if (e87Var6 != null) {
                                    i62 = ((e) ov1Var4).currentAccount;
                                    a87 a87Var = ov1Var4.F5;
                                    e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                }
                                ov1Var4.C6();
                                break;
                            case 12:
                                e87 e87Var7 = w87Var3.d0.d;
                                if (e87Var7.o) {
                                    boolean z8 = !e87Var7.q;
                                    e87Var7.q = z8;
                                    w87Var3.H.a(z8, true);
                                    w87Var3.I.a(e87Var7.q, true);
                                    if (w87Var3.r.e.size() > 0 && (message2 = ((a87) w87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = e87Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (w87Var3.r.f.size() > 0 && (message = ((a87) w87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = e87Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    w87Var3.i();
                                    w87Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                e87 e87Var8 = w87Var3.d0.d;
                                boolean z11 = e87Var8.r;
                                e87Var8.r = !z11;
                                w87Var3.F.a(z11, true);
                                if (w87Var3.r.e.size() > 0 && (message4 = ((a87) w87Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = e87Var8.r;
                                }
                                if (w87Var3.r.f.size() > 0 && (message3 = ((a87) w87Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = e87Var8.r;
                                }
                                w87Var3.i();
                                w87Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var5, uxe.o(-1, 48));
                a8 a8Var6 = new a8(1, c97Var.G, context, false, true);
                a8Var6.j(ve6.M0(z4 ? 2131751317 : 2131751316, r11), R.drawable.msg_delete, r11);
                int i8 = ctb.q7;
                int i9 = ctb.p7;
                a8Var6.c(i8, i9);
                a8Var6.h(0.12f, i9);
                final byte b10 = 6;
                a8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: k87
                    public final /* synthetic */ w87 b;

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
                        byte b62 = b10;
                        w87 w87Var3 = this.b;
                        switch (b62) {
                            case 0:
                                w87Var3.d0.d.d = null;
                                w87Var3.e.e(false);
                                w87Var3.g(false, false);
                                w87Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                q87 q87Var2 = w87Var3.e;
                                c97 c97Var2 = w87Var3.d0;
                                if (w87Var3.a(null) != null) {
                                    if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                        lrb lrbVar = q87Var2.W;
                                        a87 a = w87Var3.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                        e87 e87Var4 = c97Var2.d;
                                        int i72 = q87Var2.u;
                                        e87Var4.e = i72;
                                        int i82 = q87Var2.v;
                                        e87Var4.f = i82;
                                        e87Var4.d = dv1.b(i72, i82, a);
                                        c97Var2.b();
                                        c97Var2.a(true);
                                        break;
                                    } else {
                                        w87Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                q87 q87Var3 = w87Var3.e;
                                c97 c97Var3 = w87Var3.d0;
                                e87 e87Var5 = c97Var3.d;
                                int i92 = c97Var3.x;
                                boolean z72 = c97Var3.b;
                                if (e87Var5.d != null && !z72) {
                                    e87Var5.d = null;
                                    q87Var3.e(false);
                                    w87Var3.g(false, true);
                                    w87Var3.l(true);
                                    break;
                                } else if (q87Var3.v - q87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                    a87 a2 = w87Var3.a(null);
                                    if (a2 != null) {
                                        if (!q87Var3.w()) {
                                            e87Var5.e = 0;
                                            int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                            e87Var5.f = min;
                                            e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                            View b72 = w87Var3.b();
                                            if (b72 instanceof yc2) {
                                                q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                            }
                                            if (!z72) {
                                                w87Var3.s.getSwipeBack().e(w87Var3.J);
                                            }
                                            w87Var3.g(true, true);
                                            break;
                                        } else {
                                            e87Var5.e = q87Var3.u;
                                            e87Var5.f = q87Var3.v;
                                            lrb lrbVar2 = q87Var3.W;
                                            e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var3.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                            c97Var3.b();
                                            c97Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    w87Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                w87Var3.d0.c(false);
                                break;
                            case 4:
                                w87Var3.d0.c(false);
                                break;
                            case 5:
                                w87Var3.d0.a(true);
                                break;
                            case 6:
                                c97 c97Var4 = w87Var3.d0;
                                if (!c97Var4.b) {
                                    ys1 ys1Var = (ys1) c97Var4;
                                    ys1Var.a(true);
                                    ov1 ov1Var = ys1Var.I;
                                    ov1Var.F5 = null;
                                    ov1Var.D5 = null;
                                    ov1Var.x5.f(null, null, ov1Var.l6, null);
                                    ov1Var.C6();
                                    break;
                                } else {
                                    ys1 ys1Var2 = (ys1) c97Var4;
                                    ys1Var2.a(true);
                                    ov1 ov1Var2 = ys1Var2.I;
                                    ov1Var2.D5 = null;
                                    ov1Var2.bc(ov1Var2.F5);
                                    break;
                                }
                            case 7:
                                w87Var3.d0.c(true);
                                break;
                            case 8:
                                w87Var3.d0.a(true);
                                break;
                            case 9:
                                ys1 ys1Var3 = (ys1) w87Var3.d0;
                                ys1Var3.a(true);
                                ov1 ov1Var3 = ys1Var3.I;
                                ov1Var3.x5.d(null, ov1Var3.l6);
                                ov1Var3.C6();
                                break;
                            case 10:
                                w87Var3.d0.a(true);
                                break;
                            case 11:
                                ys1 ys1Var4 = (ys1) w87Var3.d0;
                                ys1Var4.a(true);
                                ov1 ov1Var4 = ys1Var4.I;
                                ov1Var4.Y5 = null;
                                as1 as1Var = ov1Var4.a0;
                                if (as1Var != null) {
                                    as1Var.M3 = null;
                                    as1Var.N3 = false;
                                }
                                e87 e87Var6 = ov1Var4.x5;
                                if (e87Var6 != null) {
                                    i62 = ((e) ov1Var4).currentAccount;
                                    a87 a87Var = ov1Var4.F5;
                                    e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                }
                                ov1Var4.C6();
                                break;
                            case 12:
                                e87 e87Var7 = w87Var3.d0.d;
                                if (e87Var7.o) {
                                    boolean z8 = !e87Var7.q;
                                    e87Var7.q = z8;
                                    w87Var3.H.a(z8, true);
                                    w87Var3.I.a(e87Var7.q, true);
                                    if (w87Var3.r.e.size() > 0 && (message2 = ((a87) w87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = e87Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (w87Var3.r.f.size() > 0 && (message = ((a87) w87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = e87Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    w87Var3.i();
                                    w87Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                e87 e87Var8 = w87Var3.d0.d;
                                boolean z11 = e87Var8.r;
                                e87Var8.r = !z11;
                                w87Var3.F.a(z11, true);
                                if (w87Var3.r.e.size() > 0 && (message4 = ((a87) w87Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = e87Var8.r;
                                }
                                if (w87Var3.r.f.size() > 0 && (message3 = ((a87) w87Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = e87Var8.r;
                                }
                                w87Var3.i();
                                w87Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var6, uxe.o(-1, 48));
                context2 = context;
                w87Var2 = this;
                viewOutlineProvider = r11;
                i2 = w87Var2.a;
                if (i2 == 1) {
                    w87Var2.r = e87Var.b;
                } else if (i2 == 0) {
                    w87Var2.r = e87Var.a;
                } else if (i2 == 2) {
                    w87Var2.r = e87Var.c;
                }
                m = w87Var2.e.m(context2);
                w87Var2.d = m;
                m.setElevation(gl.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                w87Var2.addView(m, uxe.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / gl.p, 0.0f, 0.0f));
                w87Var2.e.Q(w87Var2.f);
            }
        }
        e87Var = e87Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || e87Var.b == null) {
            final w87 w87Var3 = this;
            w87Var = w87Var3;
            if (i == 2) {
                w87Var = w87Var3;
                if (e87Var.c != null) {
                    b97 b97Var3 = new b97(context, R.raw.position_below, ve6.M0(2131748673, null), R.raw.position_above, ve6.M0(2131748669, null), c97Var.G);
                    w87Var3.F = b97Var3;
                    b97Var3.a(!e87Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(b97Var3, uxe.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    w87Var3.G = frameLayout3;
                    int i10 = ctb.I5;
                    rf0 Y2 = ctb.Y(ctb.v0(i10, y87Var), 0, 0);
                    wtb M2 = aub.M(i10);
                    frameLayout3.setBackground(Y2);
                    aub.j(frameLayout3, Y2, null, M2, y87Var);
                    b97 b97Var4 = new b97(context, R.raw.media_shrink, ve6.M0(2131748645, null), R.raw.media_enlarge, ve6.M0(2131748644, null), c97Var.G);
                    w87Var3.H = b97Var4;
                    b97Var4.setBackground(null);
                    b97Var4.setVisibility(e87Var.p ? 4 : 0);
                    frameLayout3.addView(b97Var4, uxe.o(-1, 48));
                    b97 b97Var5 = new b97(context, R.raw.media_shrink, ve6.M0(2131748631, null), R.raw.media_enlarge, ve6.M0(2131748630, null), c97Var.G);
                    w87Var3.I = b97Var5;
                    b97Var5.setBackground(null);
                    b97Var5.setVisibility(!e87Var.p ? 4 : 0);
                    frameLayout3.setAlpha(e87Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(b97Var5, uxe.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, uxe.o(-1, 48));
                    frameLayout3.setVisibility((!e87Var.n || e87Var.o) ? 0 : 8);
                    b97Var4.a(e87Var.q, false);
                    b97Var5.a(e87Var.q, false);
                    View j8Var3 = new j8(context, y87Var);
                    aub.i(j8Var3, aub.K(0.06f, ctb.E8), y87Var);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var3, uxe.o(-1, 8));
                    a8 a8Var7 = new a8(1, c97Var.G, context, false, false);
                    a8Var7.j(ve6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b11 = 10;
                    a8Var7.setOnClickListener(new View.OnClickListener(w87Var3) { // from class: k87
                        public final /* synthetic */ w87 b;

                        {
                            this.b = w87Var3;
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
                            byte b62 = b11;
                            w87 w87Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    w87Var32.d0.d.d = null;
                                    w87Var32.e.e(false);
                                    w87Var32.g(false, false);
                                    w87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    q87 q87Var2 = w87Var32.e;
                                    c97 c97Var2 = w87Var32.d0;
                                    if (w87Var32.a(null) != null) {
                                        if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                            lrb lrbVar = q87Var2.W;
                                            a87 a = w87Var32.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                            e87 e87Var4 = c97Var2.d;
                                            int i72 = q87Var2.u;
                                            e87Var4.e = i72;
                                            int i82 = q87Var2.v;
                                            e87Var4.f = i82;
                                            e87Var4.d = dv1.b(i72, i82, a);
                                            c97Var2.b();
                                            c97Var2.a(true);
                                            break;
                                        } else {
                                            w87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    q87 q87Var3 = w87Var32.e;
                                    c97 c97Var3 = w87Var32.d0;
                                    e87 e87Var5 = c97Var3.d;
                                    int i92 = c97Var3.x;
                                    boolean z72 = c97Var3.b;
                                    if (e87Var5.d != null && !z72) {
                                        e87Var5.d = null;
                                        q87Var3.e(false);
                                        w87Var32.g(false, true);
                                        w87Var32.l(true);
                                        break;
                                    } else if (q87Var3.v - q87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                        a87 a2 = w87Var32.a(null);
                                        if (a2 != null) {
                                            if (!q87Var3.w()) {
                                                e87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                                e87Var5.f = min;
                                                e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                                View b72 = w87Var32.b();
                                                if (b72 instanceof yc2) {
                                                    q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                                }
                                                if (!z72) {
                                                    w87Var32.s.getSwipeBack().e(w87Var32.J);
                                                }
                                                w87Var32.g(true, true);
                                                break;
                                            } else {
                                                e87Var5.e = q87Var3.u;
                                                e87Var5.f = q87Var3.v;
                                                lrb lrbVar2 = q87Var3.W;
                                                e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var32.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                                c97Var3.b();
                                                c97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        w87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    w87Var32.d0.c(false);
                                    break;
                                case 4:
                                    w87Var32.d0.c(false);
                                    break;
                                case 5:
                                    w87Var32.d0.a(true);
                                    break;
                                case 6:
                                    c97 c97Var4 = w87Var32.d0;
                                    if (!c97Var4.b) {
                                        ys1 ys1Var = (ys1) c97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.C6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) c97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.bc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    w87Var32.d0.c(true);
                                    break;
                                case 8:
                                    w87Var32.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) w87Var32.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.C6();
                                    break;
                                case 10:
                                    w87Var32.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) w87Var32.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    e87 e87Var6 = ov1Var4.x5;
                                    if (e87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        a87 a87Var = ov1Var4.F5;
                                        e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.C6();
                                    break;
                                case 12:
                                    e87 e87Var7 = w87Var32.d0.d;
                                    if (e87Var7.o) {
                                        boolean z8 = !e87Var7.q;
                                        e87Var7.q = z8;
                                        w87Var32.H.a(z8, true);
                                        w87Var32.I.a(e87Var7.q, true);
                                        if (w87Var32.r.e.size() > 0 && (message2 = ((a87) w87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (w87Var32.r.f.size() > 0 && (message = ((a87) w87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        w87Var32.i();
                                        w87Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e87 e87Var8 = w87Var32.d0.d;
                                    boolean z11 = e87Var8.r;
                                    e87Var8.r = !z11;
                                    w87Var32.F.a(z11, true);
                                    if (w87Var32.r.e.size() > 0 && (message4 = ((a87) w87Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = e87Var8.r;
                                    }
                                    if (w87Var32.r.f.size() > 0 && (message3 = ((a87) w87Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = e87Var8.r;
                                    }
                                    w87Var32.i();
                                    w87Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var7, uxe.o(-1, 48));
                    a8 a8Var8 = new a8(1, c97Var.G, context, false, true);
                    context2 = context;
                    a8Var8.j(ve6.M0(2131751318, null), R.drawable.msg_delete, null);
                    int i11 = ctb.q7;
                    int i12 = ctb.p7;
                    a8Var8.c(i11, i12);
                    final byte b12 = 11;
                    a8Var8.setOnClickListener(new View.OnClickListener(w87Var3) { // from class: k87
                        public final /* synthetic */ w87 b;

                        {
                            this.b = w87Var3;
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
                            byte b62 = b12;
                            w87 w87Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    w87Var32.d0.d.d = null;
                                    w87Var32.e.e(false);
                                    w87Var32.g(false, false);
                                    w87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    q87 q87Var2 = w87Var32.e;
                                    c97 c97Var2 = w87Var32.d0;
                                    if (w87Var32.a(null) != null) {
                                        if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                            lrb lrbVar = q87Var2.W;
                                            a87 a = w87Var32.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                            e87 e87Var4 = c97Var2.d;
                                            int i72 = q87Var2.u;
                                            e87Var4.e = i72;
                                            int i82 = q87Var2.v;
                                            e87Var4.f = i82;
                                            e87Var4.d = dv1.b(i72, i82, a);
                                            c97Var2.b();
                                            c97Var2.a(true);
                                            break;
                                        } else {
                                            w87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    q87 q87Var3 = w87Var32.e;
                                    c97 c97Var3 = w87Var32.d0;
                                    e87 e87Var5 = c97Var3.d;
                                    int i92 = c97Var3.x;
                                    boolean z72 = c97Var3.b;
                                    if (e87Var5.d != null && !z72) {
                                        e87Var5.d = null;
                                        q87Var3.e(false);
                                        w87Var32.g(false, true);
                                        w87Var32.l(true);
                                        break;
                                    } else if (q87Var3.v - q87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                        a87 a2 = w87Var32.a(null);
                                        if (a2 != null) {
                                            if (!q87Var3.w()) {
                                                e87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                                e87Var5.f = min;
                                                e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                                View b72 = w87Var32.b();
                                                if (b72 instanceof yc2) {
                                                    q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                                }
                                                if (!z72) {
                                                    w87Var32.s.getSwipeBack().e(w87Var32.J);
                                                }
                                                w87Var32.g(true, true);
                                                break;
                                            } else {
                                                e87Var5.e = q87Var3.u;
                                                e87Var5.f = q87Var3.v;
                                                lrb lrbVar2 = q87Var3.W;
                                                e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var32.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                                c97Var3.b();
                                                c97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        w87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    w87Var32.d0.c(false);
                                    break;
                                case 4:
                                    w87Var32.d0.c(false);
                                    break;
                                case 5:
                                    w87Var32.d0.a(true);
                                    break;
                                case 6:
                                    c97 c97Var4 = w87Var32.d0;
                                    if (!c97Var4.b) {
                                        ys1 ys1Var = (ys1) c97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.C6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) c97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.bc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    w87Var32.d0.c(true);
                                    break;
                                case 8:
                                    w87Var32.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) w87Var32.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.C6();
                                    break;
                                case 10:
                                    w87Var32.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) w87Var32.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    e87 e87Var6 = ov1Var4.x5;
                                    if (e87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        a87 a87Var = ov1Var4.F5;
                                        e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.C6();
                                    break;
                                case 12:
                                    e87 e87Var7 = w87Var32.d0.d;
                                    if (e87Var7.o) {
                                        boolean z8 = !e87Var7.q;
                                        e87Var7.q = z8;
                                        w87Var32.H.a(z8, true);
                                        w87Var32.I.a(e87Var7.q, true);
                                        if (w87Var32.r.e.size() > 0 && (message2 = ((a87) w87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (w87Var32.r.f.size() > 0 && (message = ((a87) w87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        w87Var32.i();
                                        w87Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e87 e87Var8 = w87Var32.d0.d;
                                    boolean z11 = e87Var8.r;
                                    e87Var8.r = !z11;
                                    w87Var32.F.a(z11, true);
                                    if (w87Var32.r.e.size() > 0 && (message4 = ((a87) w87Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = e87Var8.r;
                                    }
                                    if (w87Var32.r.f.size() > 0 && (message3 = ((a87) w87Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = e87Var8.r;
                                    }
                                    w87Var32.i();
                                    w87Var32.V = true;
                                    break;
                            }
                        }
                    });
                    a8Var8.h(0.12f, i12);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var8, uxe.o(-1, 48));
                    final byte b13 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(w87Var3) { // from class: k87
                        public final /* synthetic */ w87 b;

                        {
                            this.b = w87Var3;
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
                            byte b62 = b13;
                            w87 w87Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    w87Var32.d0.d.d = null;
                                    w87Var32.e.e(false);
                                    w87Var32.g(false, false);
                                    w87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    q87 q87Var2 = w87Var32.e;
                                    c97 c97Var2 = w87Var32.d0;
                                    if (w87Var32.a(null) != null) {
                                        if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                            lrb lrbVar = q87Var2.W;
                                            a87 a = w87Var32.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                            e87 e87Var4 = c97Var2.d;
                                            int i72 = q87Var2.u;
                                            e87Var4.e = i72;
                                            int i82 = q87Var2.v;
                                            e87Var4.f = i82;
                                            e87Var4.d = dv1.b(i72, i82, a);
                                            c97Var2.b();
                                            c97Var2.a(true);
                                            break;
                                        } else {
                                            w87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    q87 q87Var3 = w87Var32.e;
                                    c97 c97Var3 = w87Var32.d0;
                                    e87 e87Var5 = c97Var3.d;
                                    int i92 = c97Var3.x;
                                    boolean z72 = c97Var3.b;
                                    if (e87Var5.d != null && !z72) {
                                        e87Var5.d = null;
                                        q87Var3.e(false);
                                        w87Var32.g(false, true);
                                        w87Var32.l(true);
                                        break;
                                    } else if (q87Var3.v - q87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                        a87 a2 = w87Var32.a(null);
                                        if (a2 != null) {
                                            if (!q87Var3.w()) {
                                                e87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                                e87Var5.f = min;
                                                e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                                View b72 = w87Var32.b();
                                                if (b72 instanceof yc2) {
                                                    q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                                }
                                                if (!z72) {
                                                    w87Var32.s.getSwipeBack().e(w87Var32.J);
                                                }
                                                w87Var32.g(true, true);
                                                break;
                                            } else {
                                                e87Var5.e = q87Var3.u;
                                                e87Var5.f = q87Var3.v;
                                                lrb lrbVar2 = q87Var3.W;
                                                e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var32.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                                c97Var3.b();
                                                c97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        w87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    w87Var32.d0.c(false);
                                    break;
                                case 4:
                                    w87Var32.d0.c(false);
                                    break;
                                case 5:
                                    w87Var32.d0.a(true);
                                    break;
                                case 6:
                                    c97 c97Var4 = w87Var32.d0;
                                    if (!c97Var4.b) {
                                        ys1 ys1Var = (ys1) c97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.C6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) c97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.bc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    w87Var32.d0.c(true);
                                    break;
                                case 8:
                                    w87Var32.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) w87Var32.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.C6();
                                    break;
                                case 10:
                                    w87Var32.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) w87Var32.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    e87 e87Var6 = ov1Var4.x5;
                                    if (e87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        a87 a87Var = ov1Var4.F5;
                                        e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.C6();
                                    break;
                                case 12:
                                    e87 e87Var7 = w87Var32.d0.d;
                                    if (e87Var7.o) {
                                        boolean z8 = !e87Var7.q;
                                        e87Var7.q = z8;
                                        w87Var32.H.a(z8, true);
                                        w87Var32.I.a(e87Var7.q, true);
                                        if (w87Var32.r.e.size() > 0 && (message2 = ((a87) w87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (w87Var32.r.f.size() > 0 && (message = ((a87) w87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        w87Var32.i();
                                        w87Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e87 e87Var8 = w87Var32.d0.d;
                                    boolean z11 = e87Var8.r;
                                    e87Var8.r = !z11;
                                    w87Var32.F.a(z11, true);
                                    if (w87Var32.r.e.size() > 0 && (message4 = ((a87) w87Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = e87Var8.r;
                                    }
                                    if (w87Var32.r.f.size() > 0 && (message3 = ((a87) w87Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = e87Var8.r;
                                    }
                                    w87Var32.i();
                                    w87Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b14 = 13;
                    b97Var3.setOnClickListener(new View.OnClickListener(w87Var3) { // from class: k87
                        public final /* synthetic */ w87 b;

                        {
                            this.b = w87Var3;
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
                            byte b62 = b14;
                            w87 w87Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    w87Var32.d0.d.d = null;
                                    w87Var32.e.e(false);
                                    w87Var32.g(false, false);
                                    w87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    q87 q87Var2 = w87Var32.e;
                                    c97 c97Var2 = w87Var32.d0;
                                    if (w87Var32.a(null) != null) {
                                        if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                            lrb lrbVar = q87Var2.W;
                                            a87 a = w87Var32.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                            e87 e87Var4 = c97Var2.d;
                                            int i72 = q87Var2.u;
                                            e87Var4.e = i72;
                                            int i82 = q87Var2.v;
                                            e87Var4.f = i82;
                                            e87Var4.d = dv1.b(i72, i82, a);
                                            c97Var2.b();
                                            c97Var2.a(true);
                                            break;
                                        } else {
                                            w87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    q87 q87Var3 = w87Var32.e;
                                    c97 c97Var3 = w87Var32.d0;
                                    e87 e87Var5 = c97Var3.d;
                                    int i92 = c97Var3.x;
                                    boolean z72 = c97Var3.b;
                                    if (e87Var5.d != null && !z72) {
                                        e87Var5.d = null;
                                        q87Var3.e(false);
                                        w87Var32.g(false, true);
                                        w87Var32.l(true);
                                        break;
                                    } else if (q87Var3.v - q87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                        a87 a2 = w87Var32.a(null);
                                        if (a2 != null) {
                                            if (!q87Var3.w()) {
                                                e87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                                e87Var5.f = min;
                                                e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                                View b72 = w87Var32.b();
                                                if (b72 instanceof yc2) {
                                                    q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                                }
                                                if (!z72) {
                                                    w87Var32.s.getSwipeBack().e(w87Var32.J);
                                                }
                                                w87Var32.g(true, true);
                                                break;
                                            } else {
                                                e87Var5.e = q87Var3.u;
                                                e87Var5.f = q87Var3.v;
                                                lrb lrbVar2 = q87Var3.W;
                                                e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var32.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                                c97Var3.b();
                                                c97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        w87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    w87Var32.d0.c(false);
                                    break;
                                case 4:
                                    w87Var32.d0.c(false);
                                    break;
                                case 5:
                                    w87Var32.d0.a(true);
                                    break;
                                case 6:
                                    c97 c97Var4 = w87Var32.d0;
                                    if (!c97Var4.b) {
                                        ys1 ys1Var = (ys1) c97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.C6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) c97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.bc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    w87Var32.d0.c(true);
                                    break;
                                case 8:
                                    w87Var32.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) w87Var32.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.C6();
                                    break;
                                case 10:
                                    w87Var32.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) w87Var32.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    e87 e87Var6 = ov1Var4.x5;
                                    if (e87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        a87 a87Var = ov1Var4.F5;
                                        e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.C6();
                                    break;
                                case 12:
                                    e87 e87Var7 = w87Var32.d0.d;
                                    if (e87Var7.o) {
                                        boolean z8 = !e87Var7.q;
                                        e87Var7.q = z8;
                                        w87Var32.H.a(z8, true);
                                        w87Var32.I.a(e87Var7.q, true);
                                        if (w87Var32.r.e.size() > 0 && (message2 = ((a87) w87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = e87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (w87Var32.r.f.size() > 0 && (message = ((a87) w87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = e87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        w87Var32.i();
                                        w87Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    e87 e87Var8 = w87Var32.d0.d;
                                    boolean z11 = e87Var8.r;
                                    e87Var8.r = !z11;
                                    w87Var32.F.a(z11, true);
                                    if (w87Var32.r.e.size() > 0 && (message4 = ((a87) w87Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = e87Var8.r;
                                    }
                                    if (w87Var32.r.f.size() > 0 && (message3 = ((a87) w87Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = e87Var8.r;
                                    }
                                    w87Var32.i();
                                    w87Var32.V = true;
                                    break;
                            }
                        }
                    });
                    w87Var2 = w87Var3;
                    i2 = w87Var2.a;
                    if (i2 == 1) {
                    }
                    m = w87Var2.e.m(context2);
                    w87Var2.d = m;
                    m.setElevation(gl.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    w87Var2.addView(m, uxe.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / gl.p, 0.0f, 0.0f));
                    w87Var2.e.Q(w87Var2.f);
                }
            }
        } else {
            if (!bgc.h(c97Var.x).p()) {
                for (int i13 = 0; i13 < e87Var.b.e.size(); i13++) {
                    if (((a87) e87Var.b.e.get(i13)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            b97 b97Var6 = new b97(context, R.raw.name_hide, ve6.M0(e87Var.j ? 2131745052 : 2131745051, null), R.raw.name_show, ve6.M0(e87Var.j ? 2131749055 : 2131749054, null), c97Var.G);
            this.s.a(b97Var6, uxe.o(-1, 48));
            if (e87Var.g) {
                b97Var = b97Var6;
                b97 b97Var7 = new b97(context, R.raw.caption_hide, ve6.M0(2131745064, null), R.raw.caption_show, ve6.M0(2131749067, null), c97Var.G);
                b97Var7.a(e87Var.l, false);
                this.s.a(b97Var7, uxe.o(-1, 48));
                b97Var2 = b97Var7;
            } else {
                b97Var = b97Var6;
                b97Var2 = null;
            }
            a8 a8Var9 = new a8(0, c97Var.G, context, true, false);
            final byte b15 = 7;
            a8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: k87
                public final /* synthetic */ w87 b;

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
                    byte b62 = b15;
                    w87 w87Var32 = this.b;
                    switch (b62) {
                        case 0:
                            w87Var32.d0.d.d = null;
                            w87Var32.e.e(false);
                            w87Var32.g(false, false);
                            w87Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            q87 q87Var2 = w87Var32.e;
                            c97 c97Var2 = w87Var32.d0;
                            if (w87Var32.a(null) != null) {
                                if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                    lrb lrbVar = q87Var2.W;
                                    a87 a = w87Var32.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                    e87 e87Var4 = c97Var2.d;
                                    int i72 = q87Var2.u;
                                    e87Var4.e = i72;
                                    int i82 = q87Var2.v;
                                    e87Var4.f = i82;
                                    e87Var4.d = dv1.b(i72, i82, a);
                                    c97Var2.b();
                                    c97Var2.a(true);
                                    break;
                                } else {
                                    w87Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            q87 q87Var3 = w87Var32.e;
                            c97 c97Var3 = w87Var32.d0;
                            e87 e87Var5 = c97Var3.d;
                            int i92 = c97Var3.x;
                            boolean z72 = c97Var3.b;
                            if (e87Var5.d != null && !z72) {
                                e87Var5.d = null;
                                q87Var3.e(false);
                                w87Var32.g(false, true);
                                w87Var32.l(true);
                                break;
                            } else if (q87Var3.v - q87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                a87 a2 = w87Var32.a(null);
                                if (a2 != null) {
                                    if (!q87Var3.w()) {
                                        e87Var5.e = 0;
                                        int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                        e87Var5.f = min;
                                        e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                        View b72 = w87Var32.b();
                                        if (b72 instanceof yc2) {
                                            q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                        }
                                        if (!z72) {
                                            w87Var32.s.getSwipeBack().e(w87Var32.J);
                                        }
                                        w87Var32.g(true, true);
                                        break;
                                    } else {
                                        e87Var5.e = q87Var3.u;
                                        e87Var5.f = q87Var3.v;
                                        lrb lrbVar2 = q87Var3.W;
                                        e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var32.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                        c97Var3.b();
                                        c97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                w87Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            w87Var32.d0.c(false);
                            break;
                        case 4:
                            w87Var32.d0.c(false);
                            break;
                        case 5:
                            w87Var32.d0.a(true);
                            break;
                        case 6:
                            c97 c97Var4 = w87Var32.d0;
                            if (!c97Var4.b) {
                                ys1 ys1Var = (ys1) c97Var4;
                                ys1Var.a(true);
                                ov1 ov1Var = ys1Var.I;
                                ov1Var.F5 = null;
                                ov1Var.D5 = null;
                                ov1Var.x5.f(null, null, ov1Var.l6, null);
                                ov1Var.C6();
                                break;
                            } else {
                                ys1 ys1Var2 = (ys1) c97Var4;
                                ys1Var2.a(true);
                                ov1 ov1Var2 = ys1Var2.I;
                                ov1Var2.D5 = null;
                                ov1Var2.bc(ov1Var2.F5);
                                break;
                            }
                        case 7:
                            w87Var32.d0.c(true);
                            break;
                        case 8:
                            w87Var32.d0.a(true);
                            break;
                        case 9:
                            ys1 ys1Var3 = (ys1) w87Var32.d0;
                            ys1Var3.a(true);
                            ov1 ov1Var3 = ys1Var3.I;
                            ov1Var3.x5.d(null, ov1Var3.l6);
                            ov1Var3.C6();
                            break;
                        case 10:
                            w87Var32.d0.a(true);
                            break;
                        case 11:
                            ys1 ys1Var4 = (ys1) w87Var32.d0;
                            ys1Var4.a(true);
                            ov1 ov1Var4 = ys1Var4.I;
                            ov1Var4.Y5 = null;
                            as1 as1Var = ov1Var4.a0;
                            if (as1Var != null) {
                                as1Var.M3 = null;
                                as1Var.N3 = false;
                            }
                            e87 e87Var6 = ov1Var4.x5;
                            if (e87Var6 != null) {
                                i62 = ((e) ov1Var4).currentAccount;
                                a87 a87Var = ov1Var4.F5;
                                e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                            }
                            ov1Var4.C6();
                            break;
                        case 12:
                            e87 e87Var7 = w87Var32.d0.d;
                            if (e87Var7.o) {
                                boolean z8 = !e87Var7.q;
                                e87Var7.q = z8;
                                w87Var32.H.a(z8, true);
                                w87Var32.I.a(e87Var7.q, true);
                                if (w87Var32.r.e.size() > 0 && (message2 = ((a87) w87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = e87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (w87Var32.r.f.size() > 0 && (message = ((a87) w87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = e87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                w87Var32.i();
                                w87Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            e87 e87Var8 = w87Var32.d0.d;
                            boolean z11 = e87Var8.r;
                            e87Var8.r = !z11;
                            w87Var32.F.a(z11, true);
                            if (w87Var32.r.e.size() > 0 && (message4 = ((a87) w87Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = e87Var8.r;
                            }
                            if (w87Var32.r.f.size() > 0 && (message3 = ((a87) w87Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = e87Var8.r;
                            }
                            w87Var32.i();
                            w87Var32.V = true;
                            break;
                    }
                }
            });
            a8Var9.j(ve6.M0(2131752505, null), R.drawable.msg_forward_replace, null);
            this.s.a(a8Var9, uxe.o(-1, 48));
            j8 j8Var4 = new j8(context, y87Var);
            aub.i(j8Var4, aub.K(0.06f, ctb.E8), y87Var);
            j8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b16 = 8;
            this.s.a(j8Var4, uxe.o(-1, 8));
            a8 a8Var10 = new a8(1, c97Var.G, context, false, false);
            a8Var10.j(ve6.M0(2131754203, null), R.drawable.msg_select, null);
            a8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: k87
                public final /* synthetic */ w87 b;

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
                    byte b62 = b16;
                    w87 w87Var32 = this.b;
                    switch (b62) {
                        case 0:
                            w87Var32.d0.d.d = null;
                            w87Var32.e.e(false);
                            w87Var32.g(false, false);
                            w87Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            q87 q87Var2 = w87Var32.e;
                            c97 c97Var2 = w87Var32.d0;
                            if (w87Var32.a(null) != null) {
                                if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                    lrb lrbVar = q87Var2.W;
                                    a87 a = w87Var32.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                    e87 e87Var4 = c97Var2.d;
                                    int i72 = q87Var2.u;
                                    e87Var4.e = i72;
                                    int i82 = q87Var2.v;
                                    e87Var4.f = i82;
                                    e87Var4.d = dv1.b(i72, i82, a);
                                    c97Var2.b();
                                    c97Var2.a(true);
                                    break;
                                } else {
                                    w87Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            q87 q87Var3 = w87Var32.e;
                            c97 c97Var3 = w87Var32.d0;
                            e87 e87Var5 = c97Var3.d;
                            int i92 = c97Var3.x;
                            boolean z72 = c97Var3.b;
                            if (e87Var5.d != null && !z72) {
                                e87Var5.d = null;
                                q87Var3.e(false);
                                w87Var32.g(false, true);
                                w87Var32.l(true);
                                break;
                            } else if (q87Var3.v - q87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                a87 a2 = w87Var32.a(null);
                                if (a2 != null) {
                                    if (!q87Var3.w()) {
                                        e87Var5.e = 0;
                                        int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                        e87Var5.f = min;
                                        e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                        View b72 = w87Var32.b();
                                        if (b72 instanceof yc2) {
                                            q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                        }
                                        if (!z72) {
                                            w87Var32.s.getSwipeBack().e(w87Var32.J);
                                        }
                                        w87Var32.g(true, true);
                                        break;
                                    } else {
                                        e87Var5.e = q87Var3.u;
                                        e87Var5.f = q87Var3.v;
                                        lrb lrbVar2 = q87Var3.W;
                                        e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var32.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                        c97Var3.b();
                                        c97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                w87Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            w87Var32.d0.c(false);
                            break;
                        case 4:
                            w87Var32.d0.c(false);
                            break;
                        case 5:
                            w87Var32.d0.a(true);
                            break;
                        case 6:
                            c97 c97Var4 = w87Var32.d0;
                            if (!c97Var4.b) {
                                ys1 ys1Var = (ys1) c97Var4;
                                ys1Var.a(true);
                                ov1 ov1Var = ys1Var.I;
                                ov1Var.F5 = null;
                                ov1Var.D5 = null;
                                ov1Var.x5.f(null, null, ov1Var.l6, null);
                                ov1Var.C6();
                                break;
                            } else {
                                ys1 ys1Var2 = (ys1) c97Var4;
                                ys1Var2.a(true);
                                ov1 ov1Var2 = ys1Var2.I;
                                ov1Var2.D5 = null;
                                ov1Var2.bc(ov1Var2.F5);
                                break;
                            }
                        case 7:
                            w87Var32.d0.c(true);
                            break;
                        case 8:
                            w87Var32.d0.a(true);
                            break;
                        case 9:
                            ys1 ys1Var3 = (ys1) w87Var32.d0;
                            ys1Var3.a(true);
                            ov1 ov1Var3 = ys1Var3.I;
                            ov1Var3.x5.d(null, ov1Var3.l6);
                            ov1Var3.C6();
                            break;
                        case 10:
                            w87Var32.d0.a(true);
                            break;
                        case 11:
                            ys1 ys1Var4 = (ys1) w87Var32.d0;
                            ys1Var4.a(true);
                            ov1 ov1Var4 = ys1Var4.I;
                            ov1Var4.Y5 = null;
                            as1 as1Var = ov1Var4.a0;
                            if (as1Var != null) {
                                as1Var.M3 = null;
                                as1Var.N3 = false;
                            }
                            e87 e87Var6 = ov1Var4.x5;
                            if (e87Var6 != null) {
                                i62 = ((e) ov1Var4).currentAccount;
                                a87 a87Var = ov1Var4.F5;
                                e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                            }
                            ov1Var4.C6();
                            break;
                        case 12:
                            e87 e87Var7 = w87Var32.d0.d;
                            if (e87Var7.o) {
                                boolean z8 = !e87Var7.q;
                                e87Var7.q = z8;
                                w87Var32.H.a(z8, true);
                                w87Var32.I.a(e87Var7.q, true);
                                if (w87Var32.r.e.size() > 0 && (message2 = ((a87) w87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = e87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (w87Var32.r.f.size() > 0 && (message = ((a87) w87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = e87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                w87Var32.i();
                                w87Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            e87 e87Var8 = w87Var32.d0.d;
                            boolean z11 = e87Var8.r;
                            e87Var8.r = !z11;
                            w87Var32.F.a(z11, true);
                            if (w87Var32.r.e.size() > 0 && (message4 = ((a87) w87Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = e87Var8.r;
                            }
                            if (w87Var32.r.f.size() > 0 && (message3 = ((a87) w87Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = e87Var8.r;
                            }
                            w87Var32.i();
                            w87Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(a8Var10, uxe.o(-1, 48));
            a8 a8Var11 = new a8(1, c97Var.G, context, false, true);
            a8Var11.j(ve6.M0(2131751319, null), R.drawable.msg_delete, null);
            int i14 = ctb.q7;
            int i15 = ctb.p7;
            a8Var11.c(i14, i15);
            final byte b17 = 9;
            a8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: k87
                public final /* synthetic */ w87 b;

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
                    byte b62 = b17;
                    w87 w87Var32 = this.b;
                    switch (b62) {
                        case 0:
                            w87Var32.d0.d.d = null;
                            w87Var32.e.e(false);
                            w87Var32.g(false, false);
                            w87Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            q87 q87Var2 = w87Var32.e;
                            c97 c97Var2 = w87Var32.d0;
                            if (w87Var32.a(null) != null) {
                                if (q87Var2.v - q87Var2.u <= fg7.s1(c97Var2.x).l4.W1.f()) {
                                    lrb lrbVar = q87Var2.W;
                                    a87 a = w87Var32.a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                                    e87 e87Var4 = c97Var2.d;
                                    int i72 = q87Var2.u;
                                    e87Var4.e = i72;
                                    int i82 = q87Var2.v;
                                    e87Var4.f = i82;
                                    e87Var4.d = dv1.b(i72, i82, a);
                                    c97Var2.b();
                                    c97Var2.a(true);
                                    break;
                                } else {
                                    w87Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            q87 q87Var3 = w87Var32.e;
                            c97 c97Var3 = w87Var32.d0;
                            e87 e87Var5 = c97Var3.d;
                            int i92 = c97Var3.x;
                            boolean z72 = c97Var3.b;
                            if (e87Var5.d != null && !z72) {
                                e87Var5.d = null;
                                q87Var3.e(false);
                                w87Var32.g(false, true);
                                w87Var32.l(true);
                                break;
                            } else if (q87Var3.v - q87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                a87 a2 = w87Var32.a(null);
                                if (a2 != null) {
                                    if (!q87Var3.w()) {
                                        e87Var5.e = 0;
                                        int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                        e87Var5.f = min;
                                        e87Var5.d = dv1.b(e87Var5.e, min, a2);
                                        View b72 = w87Var32.b();
                                        if (b72 instanceof yc2) {
                                            q87Var3.Z((yc2) b72, e87Var5.e, e87Var5.f);
                                        }
                                        if (!z72) {
                                            w87Var32.s.getSwipeBack().e(w87Var32.J);
                                        }
                                        w87Var32.g(true, true);
                                        break;
                                    } else {
                                        e87Var5.e = q87Var3.u;
                                        e87Var5.f = q87Var3.v;
                                        lrb lrbVar2 = q87Var3.W;
                                        e87Var5.d = dv1.b(e87Var5.e, e87Var5.f, w87Var32.a(lrbVar2 != null ? ((yc2) lrbVar2).getMessageObject() : null));
                                        c97Var3.b();
                                        c97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                w87Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            w87Var32.d0.c(false);
                            break;
                        case 4:
                            w87Var32.d0.c(false);
                            break;
                        case 5:
                            w87Var32.d0.a(true);
                            break;
                        case 6:
                            c97 c97Var4 = w87Var32.d0;
                            if (!c97Var4.b) {
                                ys1 ys1Var = (ys1) c97Var4;
                                ys1Var.a(true);
                                ov1 ov1Var = ys1Var.I;
                                ov1Var.F5 = null;
                                ov1Var.D5 = null;
                                ov1Var.x5.f(null, null, ov1Var.l6, null);
                                ov1Var.C6();
                                break;
                            } else {
                                ys1 ys1Var2 = (ys1) c97Var4;
                                ys1Var2.a(true);
                                ov1 ov1Var2 = ys1Var2.I;
                                ov1Var2.D5 = null;
                                ov1Var2.bc(ov1Var2.F5);
                                break;
                            }
                        case 7:
                            w87Var32.d0.c(true);
                            break;
                        case 8:
                            w87Var32.d0.a(true);
                            break;
                        case 9:
                            ys1 ys1Var3 = (ys1) w87Var32.d0;
                            ys1Var3.a(true);
                            ov1 ov1Var3 = ys1Var3.I;
                            ov1Var3.x5.d(null, ov1Var3.l6);
                            ov1Var3.C6();
                            break;
                        case 10:
                            w87Var32.d0.a(true);
                            break;
                        case 11:
                            ys1 ys1Var4 = (ys1) w87Var32.d0;
                            ys1Var4.a(true);
                            ov1 ov1Var4 = ys1Var4.I;
                            ov1Var4.Y5 = null;
                            as1 as1Var = ov1Var4.a0;
                            if (as1Var != null) {
                                as1Var.M3 = null;
                                as1Var.N3 = false;
                            }
                            e87 e87Var6 = ov1Var4.x5;
                            if (e87Var6 != null) {
                                i62 = ((e) ov1Var4).currentAccount;
                                a87 a87Var = ov1Var4.F5;
                                e87Var6.e(i62, null, null, a87Var == ov1Var4.m4 ? null : a87Var, ov1Var4.D5, ov1Var4.H5);
                            }
                            ov1Var4.C6();
                            break;
                        case 12:
                            e87 e87Var7 = w87Var32.d0.d;
                            if (e87Var7.o) {
                                boolean z8 = !e87Var7.q;
                                e87Var7.q = z8;
                                w87Var32.H.a(z8, true);
                                w87Var32.I.a(e87Var7.q, true);
                                if (w87Var32.r.e.size() > 0 && (message2 = ((a87) w87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = e87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (w87Var32.r.f.size() > 0 && (message = ((a87) w87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = e87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                w87Var32.i();
                                w87Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            e87 e87Var8 = w87Var32.d0.d;
                            boolean z11 = e87Var8.r;
                            e87Var8.r = !z11;
                            w87Var32.F.a(z11, true);
                            if (w87Var32.r.e.size() > 0 && (message4 = ((a87) w87Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = e87Var8.r;
                            }
                            if (w87Var32.r.f.size() > 0 && (message3 = ((a87) w87Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = e87Var8.r;
                            }
                            w87Var32.i();
                            w87Var32.V = true;
                            break;
                    }
                }
            });
            a8Var11.h(0.12f, i15);
            this.s.a(a8Var11, uxe.o(-1, 48));
            b97 b97Var8 = b97Var;
            b97Var8.a(e87Var.k, false);
            b97 b97Var9 = b97Var2;
            w87 w87Var4 = this;
            b97Var8.setOnClickListener(new o87(this, z, context, b97Var9, b97Var8, (byte) 0));
            w87Var = w87Var4;
            if (b97Var9 != null) {
                b97Var9.setOnClickListener(new az4(w87Var4, b97Var9, b97Var8, (byte) 8));
                w87Var = w87Var4;
            }
        }
        context2 = context;
        w87Var2 = w87Var;
        i2 = w87Var2.a;
        if (i2 == 1) {
        }
        m = w87Var2.e.m(context2);
        w87Var2.d = m;
        m.setElevation(gl.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        w87Var2.addView(m, uxe.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / gl.p, 0.0f, 0.0f));
        w87Var2.e.Q(w87Var2.f);
    }

    public final a87 a(a87 a87Var) {
        v77 v77Var;
        e87 e87Var = this.d0.d;
        c87 c87Var = e87Var.a;
        if (c87Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = c87Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (v77Var = (v77) e87Var.a.d.valueAt(0)) == null) {
            return (a87) e87Var.a.e.get(0);
        }
        if (v77Var.i) {
            if (a87Var != null) {
                return a87Var;
            }
            dv1 dv1Var = e87Var.d;
            if (dv1Var != null) {
                return dv1Var.a;
            }
        }
        return v77Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        a87 a = a(null);
        if (a != null) {
            while (true) {
                eu euVar = this.f;
                if (i >= euVar.getChildCount()) {
                    break;
                }
                childAt = euVar.getChildAt(i);
                qn5 qn5Var = (qn5) childAt;
                i = (qn5Var.getMessageObject() == null || !(qn5Var.getMessageObject() == a || qn5Var.getMessageObject().e1() == a.e1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final v77 c(a87 a87Var) {
        if (a87Var.c1() == 0) {
            return null;
        }
        v77 v77Var = (v77) this.r.d.get(a87Var.c1());
        if (v77Var == null || (v77Var.d.size() > 1 && v77Var.d(a87Var) != null)) {
            return v77Var;
        }
        return null;
    }

    public final boolean d(yc2 yc2Var) {
        a87 a;
        if (yc2Var == null || yc2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return yc2Var.getMessageObject() == a || yc2Var.getMessageObject().e1() == a.e1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        k91 k91Var = this.b;
        j87 j87Var = this.c;
        if (z) {
            j87Var.setTranslationY(0.0f);
            k91Var.invalidateOutline();
            k91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            j87Var.setTranslationY(i);
            k91Var.invalidateOutline();
            k91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + k91Var.getMeasuredHeight()) - gl.M(2.0f));
        }
        float x = k91Var.getX();
        prb prbVar = this.d;
        prbVar.setTranslationX(x);
        prbVar.setTranslationY(k91Var.getY());
    }

    public final void f() {
        c97 c97Var = this.d0;
        new p31(c97Var, c97Var.G).I(R.raw.error, ve6.M0(2131746156, null), ve6.M0(2131746155, null)).j();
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
        p87 p87Var = this.x;
        p87 p87Var2 = this.w;
        if (!z2) {
            if (p87Var2 != null) {
                p87Var2.setAlpha(!z ? 1.0f : 0.0f);
                p87Var2.setVisibility(!z ? 0 : 4);
            }
            if (p87Var != null) {
                p87Var.setAlpha(z ? 1.0f : 0.0f);
                p87Var.setVisibility(z ? 0 : 4);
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
        if (p87Var2 != null) {
            p87Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(p87Var2, (Property<p87, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (p87Var != null) {
            p87Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(p87Var, (Property<p87, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.setInterpolator(q53.h);
        this.Q.addListener(new fh4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(yc2 yc2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            e87 e87Var = this.d0.d;
            if (!e87Var.n && (uRLSpan = e87Var.w) != null && (webPage = e87Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                yc2Var.t3(uRLSpan);
                return;
            }
        }
        yc2Var.t3(null);
    }

    public final void i() {
        int i;
        c97 c97Var = this.d0;
        e87 e87Var = c97Var.d;
        s87 s87Var = this.h;
        if (s87Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            a87 a87Var = (a87) this.r.f.get(i2);
            a87Var.M1 = true;
            a87Var.h2 = c97Var.a;
            boolean z = e87Var.k;
            TLRPC.Message message = a87Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                a87Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                a87Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = e87Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = a87Var.k.media;
                        messageMedia2.webpage = e87Var.v;
                        boolean z2 = e87Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        a87Var.y = null;
                        a87Var.o0();
                        a87Var.p0 = null;
                        a87Var.q0 = null;
                        a87Var.n0 = null;
                        a87Var.o0 = null;
                        a87Var.r0(true);
                        a87Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (e87Var.l) {
                a87Var.z = null;
            } else {
                a87Var.k0();
            }
            if (a87Var.S3()) {
                d87 d87Var = (d87) a87Var.k.media;
                d87Var.results.total_voters = e87Var.l ? 0 : d87Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !e87Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            s87Var.U((v77) this.r.d.valueAt(i4));
        }
        this.n.l(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        c97 c97Var = this.d0;
        boolean z = c97Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        eu euVar = this.f;
        if (z) {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(gl.M(8.0f) + euVar.getMeasuredWidth());
        } else {
            int measuredHeight = euVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < euVar.getChildCount(); i3++) {
                View childAt = euVar.getChildAt(i3);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            c87 c87Var = this.r;
            if (c87Var == null || i2 == 0 || i2 > c87Var.f.size()) {
                this.S = 0;
            } else {
                int d = m00.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((euVar.getMeasuredHeight() - this.S) + d) - ((int) ((((gl.q.y - (Build.VERSION.SDK_INT >= 35 ? gl.n : 0)) * 0.8f) - this.a0) - gl.M(8.0f))), this.S);
            }
            float z2 = pp1.z(getMeasuredHeight() - gl.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - gl.M(8.0f)), 2.0f, gl.M(8.0f)) - this.S;
            this.T = z2;
            if (z2 > gl.M(8.0f)) {
                this.T = gl.M(8.0f);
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
        ValueAnimator valueAnimator = c97Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        c97Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: l87
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                w87 w87Var = w87.this;
                int i5 = (int) ((w87Var.S * floatValue) + (i * f3));
                w87Var.U = i5;
                w87Var.e((w87Var.T * floatValue) + (f * f3), i5);
            }
        });
        c97Var.h.setDuration(250L);
        c97Var.h.setInterpolator(cc2.V);
        c97Var.h.addListener(new gd5((Object) this, (byte) 18));
        gl.e3(c97Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        a87 a87Var;
        c97 c97Var = this.d0;
        e87 e87Var = c97Var.d;
        if (this.a == 0) {
            q87 q87Var = this.e;
            if (q87Var.v - q87Var.u <= fg7.s1(c97Var.x).l4.W1.f()) {
                lrb lrbVar = q87Var.W;
                a87 a = a(lrbVar != null ? ((yc2) lrbVar).getMessageObject() : null);
                if (e87Var.d != null && q87Var.w()) {
                    e87Var.e = q87Var.u;
                    e87Var.f = q87Var.v;
                    if (a != null) {
                        dv1 dv1Var = e87Var.d;
                        if (dv1Var.m || (a87Var = dv1Var.a) == null || a87Var.e1() != a.e1()) {
                            e87Var.d = dv1.b(e87Var.e, e87Var.f, a);
                            c97Var.b();
                        }
                    }
                }
                q87Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        c97 c97Var = this.d0;
        TLRPC.User user = c97Var.n;
        e87 e87Var = c97Var.d;
        TLRPC.Chat chat = c97Var.r;
        j87 j87Var = this.c;
        int i = this.a;
        if (i == 1) {
            c87 c87Var = e87Var.b;
            j87Var.b(ve6.G(c87Var == null ? 0 : c87Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            j87Var.a(!e87Var.h ? e87Var.m ? user != null ? ve6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, pw2.m(0, user.first_name, user.last_name)) : (!ae2.T(chat) || chat.megagroup) ? ve6.M0(2131750529, null) : ve6.M0(2131750530, null) : user != null ? ve6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, pw2.m(0, user.first_name, user.last_name)) : (!ae2.T(chat) || chat.megagroup) ? ve6.M0(2131750532, null) : ve6.M0(2131750533, null) : !e87Var.k ? user != null ? ve6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, pw2.m(0, user.first_name, user.last_name)) : (!ae2.T(chat) || chat.megagroup) ? ve6.M0(2131750529, null) : ve6.M0(2131750530, null) : user != null ? ve6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, pw2.m(0, user.first_name, user.last_name)) : (!ae2.T(chat) || chat.megagroup) ? ve6.M0(2131750532, null) : ve6.M0(2131750533, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    j87Var.b(ve6.M0(2131748294, null), z);
                    j87Var.a(ve6.M0(2131748295, null), z);
                    return;
                }
                return;
            }
            if (e87Var.d == null || !e87Var.a.j) {
                j87Var.b(ve6.M0(2131748291, null), z);
                j87Var.a(e87Var.a.j ? ve6.M0(2131748292, null) : "", z);
            } else {
                j87Var.b(ve6.M0(2131746601, null), z);
                j87Var.a(ve6.M0(2131746600, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            gl.e0(this.f, new dl3(this, (byte) 28));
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
        c97 c97Var = this.d0;
        c97Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = c97Var.w;
        k91 k91Var = this.b;
        if (z2) {
            k91Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) k91Var.getLayoutParams()).topMargin = gl.M(8.0f);
            ((ViewGroup.MarginLayoutParams) k91Var.getLayoutParams()).bottomMargin = gl.M(8.0f);
            k91Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(gl.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) k91Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) k91Var.getLayoutParams()).bottomMargin = 0;
            k91Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - gl.M(6.0f)) - this.a0;
            if (k91Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                k91Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            k91Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - k91Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                a87 a87Var = (a87) this.r.f.get(i4);
                a87Var.d2 = c97Var.w ? k91Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - gl.M(16.0f);
                a87Var.S1 = false;
                a87Var.M1 = true;
                ir irVar = this.n;
                if (irVar != null) {
                    irVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size;
        super.onMeasure(i, i2);
    }
}
