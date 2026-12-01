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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class v87 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final a8 E;
    public final a97 F;
    public final FrameLayout G;
    public final a97 H;
    public final a97 I;
    public final int J;
    public final u07 K;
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
    public final i87 c;
    public boolean c0;
    public final rrb d;
    public final /* synthetic */ b97 d0;
    public final p87 e;
    public final eu f;
    public final r87 h;
    public final ir n;
    public b87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final o87 w;
    public final o87 x;
    public final a8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06db  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, ytb] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v87(b97 b97Var, Context context, int i) {
        super(r5);
        d87 d87Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        v87 v87Var;
        boolean z;
        a97 a97Var;
        a97 a97Var2;
        v87 v87Var2;
        int i2;
        rrb m;
        boolean z2;
        ?? r11;
        int i3;
        d87 d87Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = b97Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new u07((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new a7(this, (byte) 11));
        byte b3 = 6;
        k91 k91Var = new k91(b3, context3, this);
        this.b = k91Var;
        x87 x87Var = b97Var.G;
        boolean z4 = b97Var.b;
        d87 d87Var3 = b97Var.d;
        Drawable l = ((mv1) x87Var).l();
        if (((mv1) x87Var).f == null) {
            int i4 = etb.a;
        }
        k91Var.U(l);
        k91Var.setOccupyStatusBar(false);
        k91Var.setOutlineProvider(new ol0(this, b3));
        k91Var.setClipToOutline(true);
        k91Var.setElevation(gl.M(4.0f));
        i87 i87Var = new i87(context3, x87Var);
        this.c = i87Var;
        cub.h(etb.s8, x87Var, i87Var);
        p87 p87Var = new p87(this);
        this.e = p87Var;
        p87Var.D = new hs1(this, b);
        byte b4 = 26;
        eu euVar = new eu(this, context3, x87Var, b4);
        this.f = euVar;
        r87 r87Var = new r87(this, euVar, x87Var);
        this.h = r87Var;
        euVar.setItemAnimator(r87Var);
        euVar.setOnScrollListener(new tp2(this, b4));
        euVar.setOnItemClickListener(new s87(this));
        ir irVar = new ir(this, (byte) 5);
        this.n = irVar;
        euVar.setAdapter(irVar);
        euVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        g77 g77Var = new g77(this, b);
        byte b5 = 9;
        g77Var.O = new nr1(this, b5);
        euVar.setClipToPadding(false);
        euVar.setLayoutManager(g77Var);
        euVar.i(new or1(b5));
        k91Var.addView(euVar);
        addView(k91Var, vxe.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        k91Var.addView(i87Var, vxe.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, x87Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new m87(this, (byte) 1));
        ul0 c = b97Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(izd.k(x87Var));
        c.r(gl.M(8.0f));
        c.S.e = true;
        c.s(gl.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, vxe.c(-2.0f, -2));
        if (i == 0) {
            b87 b87Var = d87Var3.a;
            boolean z5 = d87Var3.s;
            if (b87Var != null) {
                boolean z6 = b87Var.j;
                float f = 48.0f;
                if (!z6 || d87Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    d87Var = d87Var3;
                } else {
                    LinearLayout i5 = nm9.i(context3, 1);
                    if (z4) {
                        i3 = 2131746147;
                        d87Var2 = d87Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        d87Var2 = d87Var3;
                        obj = null;
                        a8 a8Var = new a8(0, b97Var.G, context3, true, false);
                        a8Var.j(ue6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: j87
                            public final /* synthetic */ v87 b;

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
                                v87 v87Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        v87Var3.d0.d.d = null;
                                        v87Var3.e.e(false);
                                        v87Var3.g(false, false);
                                        v87Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        p87 p87Var2 = v87Var3.e;
                                        b97 b97Var2 = v87Var3.d0;
                                        if (v87Var3.a(null) != null) {
                                            if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                                nrb nrbVar = p87Var2.W;
                                                z77 a = v87Var3.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                                d87 d87Var4 = b97Var2.d;
                                                int i7 = p87Var2.u;
                                                d87Var4.e = i7;
                                                int i8 = p87Var2.v;
                                                d87Var4.f = i8;
                                                d87Var4.d = dv1.b(i7, i8, a);
                                                b97Var2.b();
                                                b97Var2.a(true);
                                                break;
                                            } else {
                                                v87Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        p87 p87Var3 = v87Var3.e;
                                        b97 b97Var3 = v87Var3.d0;
                                        d87 d87Var5 = b97Var3.d;
                                        int i9 = b97Var3.x;
                                        boolean z7 = b97Var3.b;
                                        if (d87Var5.d != null && !z7) {
                                            d87Var5.d = null;
                                            p87Var3.e(false);
                                            v87Var3.g(false, true);
                                            v87Var3.l(true);
                                            break;
                                        } else if (p87Var3.v - p87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                            z77 a2 = v87Var3.a(null);
                                            if (a2 != null) {
                                                if (!p87Var3.w()) {
                                                    d87Var5.e = 0;
                                                    int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                                    d87Var5.f = min;
                                                    d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                                    View b7 = v87Var3.b();
                                                    if (b7 instanceof yc2) {
                                                        p87Var3.Z((yc2) b7, d87Var5.e, d87Var5.f);
                                                    }
                                                    if (!z7) {
                                                        v87Var3.s.getSwipeBack().e(v87Var3.J);
                                                    }
                                                    v87Var3.g(true, true);
                                                    break;
                                                } else {
                                                    d87Var5.e = p87Var3.u;
                                                    d87Var5.f = p87Var3.v;
                                                    nrb nrbVar2 = p87Var3.W;
                                                    d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var3.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                                    b97Var3.b();
                                                    b97Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            v87Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        v87Var3.d0.c(false);
                                        break;
                                    case 4:
                                        v87Var3.d0.c(false);
                                        break;
                                    case 5:
                                        v87Var3.d0.a(true);
                                        break;
                                    case 6:
                                        b97 b97Var4 = v87Var3.d0;
                                        if (!b97Var4.b) {
                                            ys1 ys1Var = (ys1) b97Var4;
                                            ys1Var.a(true);
                                            ov1 ov1Var = ys1Var.I;
                                            ov1Var.F5 = null;
                                            ov1Var.D5 = null;
                                            ov1Var.x5.f(null, null, ov1Var.l6, null);
                                            ov1Var.D6();
                                            break;
                                        } else {
                                            ys1 ys1Var2 = (ys1) b97Var4;
                                            ys1Var2.a(true);
                                            ov1 ov1Var2 = ys1Var2.I;
                                            ov1Var2.D5 = null;
                                            ov1Var2.cc(ov1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        v87Var3.d0.c(true);
                                        break;
                                    case 8:
                                        v87Var3.d0.a(true);
                                        break;
                                    case 9:
                                        ys1 ys1Var3 = (ys1) v87Var3.d0;
                                        ys1Var3.a(true);
                                        ov1 ov1Var3 = ys1Var3.I;
                                        ov1Var3.x5.d(null, ov1Var3.l6);
                                        ov1Var3.D6();
                                        break;
                                    case 10:
                                        v87Var3.d0.a(true);
                                        break;
                                    case 11:
                                        ys1 ys1Var4 = (ys1) v87Var3.d0;
                                        ys1Var4.a(true);
                                        ov1 ov1Var4 = ys1Var4.I;
                                        ov1Var4.Y5 = null;
                                        as1 as1Var = ov1Var4.a0;
                                        if (as1Var != null) {
                                            as1Var.M3 = null;
                                            as1Var.N3 = false;
                                        }
                                        d87 d87Var6 = ov1Var4.x5;
                                        if (d87Var6 != null) {
                                            i6 = ((e) ov1Var4).currentAccount;
                                            z77 z77Var = ov1Var4.F5;
                                            d87Var6.e(i6, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                        }
                                        ov1Var4.D6();
                                        break;
                                    case 12:
                                        d87 d87Var7 = v87Var3.d0.d;
                                        if (d87Var7.o) {
                                            boolean z8 = !d87Var7.q;
                                            d87Var7.q = z8;
                                            v87Var3.H.a(z8, true);
                                            v87Var3.I.a(d87Var7.q, true);
                                            if (v87Var3.r.e.size() > 0 && (message2 = ((z77) v87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = d87Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (v87Var3.r.f.size() > 0 && (message = ((z77) v87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = d87Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            v87Var3.i();
                                            v87Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        d87 d87Var8 = v87Var3.d0.d;
                                        boolean z11 = d87Var8.r;
                                        d87Var8.r = !z11;
                                        v87Var3.F.a(z11, true);
                                        if (v87Var3.r.e.size() > 0 && (message4 = ((z77) v87Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = d87Var8.r;
                                        }
                                        if (v87Var3.r.f.size() > 0 && (message3 = ((z77) v87Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = d87Var8.r;
                                        }
                                        v87Var3.i();
                                        v87Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(a8Var, vxe.o(-1, 48));
                        j8 j8Var = new j8(context3, x87Var);
                        cub.i(j8Var, cub.K(0.06f, etb.E8), x87Var);
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        i5.addView(j8Var, vxe.o(-1, 8));
                        a8 a8Var2 = new a8(0, b97Var.G, context3, false, true);
                        i3 = 2131746147;
                        a8Var2.j(ue6.M0(2131746147, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: j87
                            public final /* synthetic */ v87 b;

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
                                v87 v87Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        v87Var3.d0.d.d = null;
                                        v87Var3.e.e(false);
                                        v87Var3.g(false, false);
                                        v87Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        p87 p87Var2 = v87Var3.e;
                                        b97 b97Var2 = v87Var3.d0;
                                        if (v87Var3.a(null) != null) {
                                            if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                                nrb nrbVar = p87Var2.W;
                                                z77 a = v87Var3.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                                d87 d87Var4 = b97Var2.d;
                                                int i7 = p87Var2.u;
                                                d87Var4.e = i7;
                                                int i8 = p87Var2.v;
                                                d87Var4.f = i8;
                                                d87Var4.d = dv1.b(i7, i8, a);
                                                b97Var2.b();
                                                b97Var2.a(true);
                                                break;
                                            } else {
                                                v87Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        p87 p87Var3 = v87Var3.e;
                                        b97 b97Var3 = v87Var3.d0;
                                        d87 d87Var5 = b97Var3.d;
                                        int i9 = b97Var3.x;
                                        boolean z72 = b97Var3.b;
                                        if (d87Var5.d != null && !z72) {
                                            d87Var5.d = null;
                                            p87Var3.e(false);
                                            v87Var3.g(false, true);
                                            v87Var3.l(true);
                                            break;
                                        } else if (p87Var3.v - p87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                            z77 a2 = v87Var3.a(null);
                                            if (a2 != null) {
                                                if (!p87Var3.w()) {
                                                    d87Var5.e = 0;
                                                    int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                                    d87Var5.f = min;
                                                    d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                                    View b7 = v87Var3.b();
                                                    if (b7 instanceof yc2) {
                                                        p87Var3.Z((yc2) b7, d87Var5.e, d87Var5.f);
                                                    }
                                                    if (!z72) {
                                                        v87Var3.s.getSwipeBack().e(v87Var3.J);
                                                    }
                                                    v87Var3.g(true, true);
                                                    break;
                                                } else {
                                                    d87Var5.e = p87Var3.u;
                                                    d87Var5.f = p87Var3.v;
                                                    nrb nrbVar2 = p87Var3.W;
                                                    d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var3.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                                    b97Var3.b();
                                                    b97Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            v87Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        v87Var3.d0.c(false);
                                        break;
                                    case 4:
                                        v87Var3.d0.c(false);
                                        break;
                                    case 5:
                                        v87Var3.d0.a(true);
                                        break;
                                    case 6:
                                        b97 b97Var4 = v87Var3.d0;
                                        if (!b97Var4.b) {
                                            ys1 ys1Var = (ys1) b97Var4;
                                            ys1Var.a(true);
                                            ov1 ov1Var = ys1Var.I;
                                            ov1Var.F5 = null;
                                            ov1Var.D5 = null;
                                            ov1Var.x5.f(null, null, ov1Var.l6, null);
                                            ov1Var.D6();
                                            break;
                                        } else {
                                            ys1 ys1Var2 = (ys1) b97Var4;
                                            ys1Var2.a(true);
                                            ov1 ov1Var2 = ys1Var2.I;
                                            ov1Var2.D5 = null;
                                            ov1Var2.cc(ov1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        v87Var3.d0.c(true);
                                        break;
                                    case 8:
                                        v87Var3.d0.a(true);
                                        break;
                                    case 9:
                                        ys1 ys1Var3 = (ys1) v87Var3.d0;
                                        ys1Var3.a(true);
                                        ov1 ov1Var3 = ys1Var3.I;
                                        ov1Var3.x5.d(null, ov1Var3.l6);
                                        ov1Var3.D6();
                                        break;
                                    case 10:
                                        v87Var3.d0.a(true);
                                        break;
                                    case 11:
                                        ys1 ys1Var4 = (ys1) v87Var3.d0;
                                        ys1Var4.a(true);
                                        ov1 ov1Var4 = ys1Var4.I;
                                        ov1Var4.Y5 = null;
                                        as1 as1Var = ov1Var4.a0;
                                        if (as1Var != null) {
                                            as1Var.M3 = null;
                                            as1Var.N3 = false;
                                        }
                                        d87 d87Var6 = ov1Var4.x5;
                                        if (d87Var6 != null) {
                                            i6 = ((e) ov1Var4).currentAccount;
                                            z77 z77Var = ov1Var4.F5;
                                            d87Var6.e(i6, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                        }
                                        ov1Var4.D6();
                                        break;
                                    case 12:
                                        d87 d87Var7 = v87Var3.d0.d;
                                        if (d87Var7.o) {
                                            boolean z8 = !d87Var7.q;
                                            d87Var7.q = z8;
                                            v87Var3.H.a(z8, true);
                                            v87Var3.I.a(d87Var7.q, true);
                                            if (v87Var3.r.e.size() > 0 && (message2 = ((z77) v87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = d87Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (v87Var3.r.f.size() > 0 && (message = ((z77) v87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = d87Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            v87Var3.i();
                                            v87Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        d87 d87Var8 = v87Var3.d0.d;
                                        boolean z11 = d87Var8.r;
                                        d87Var8.r = !z11;
                                        v87Var3.F.a(z11, true);
                                        if (v87Var3.r.e.size() > 0 && (message4 = ((z77) v87Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = d87Var8.r;
                                        }
                                        if (v87Var3.r.f.size() > 0 && (message3 = ((z77) v87Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = d87Var8.r;
                                        }
                                        v87Var3.i();
                                        v87Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(a8Var2, vxe.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(i5);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i6 = i3;
                    ?? r112 = obj;
                    o87 o87Var = new o87(context, 1, true, false, b97Var.G, (byte) 0);
                    this.w = o87Var;
                    o87Var.j(ue6.M0(z4 ? i6 : 2131745371, r112), R.drawable.menu_select_quote, r112);
                    o87 o87Var2 = new o87(context, 1, true, false, b97Var.G, (byte) 1);
                    context3 = context;
                    this.x = o87Var2;
                    o87Var2.j(ue6.M0(2131752029, r112), R.drawable.menu_quote_delete, r112);
                    int i7 = etb.I5;
                    Drawable Y = etb.Y(etb.v0(i7, x87Var), 6, 0);
                    ytb M = cub.M(i7);
                    frameLayout.setBackground(Y);
                    cub.j(frameLayout, Y, r112, M, x87Var);
                    final byte b6 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: j87
                        public final /* synthetic */ v87 b;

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
                            v87 v87Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    v87Var3.d0.d.d = null;
                                    v87Var3.e.e(false);
                                    v87Var3.g(false, false);
                                    v87Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p87 p87Var2 = v87Var3.e;
                                    b97 b97Var2 = v87Var3.d0;
                                    if (v87Var3.a(null) != null) {
                                        if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                            nrb nrbVar = p87Var2.W;
                                            z77 a = v87Var3.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                            d87 d87Var4 = b97Var2.d;
                                            int i72 = p87Var2.u;
                                            d87Var4.e = i72;
                                            int i8 = p87Var2.v;
                                            d87Var4.f = i8;
                                            d87Var4.d = dv1.b(i72, i8, a);
                                            b97Var2.b();
                                            b97Var2.a(true);
                                            break;
                                        } else {
                                            v87Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p87 p87Var3 = v87Var3.e;
                                    b97 b97Var3 = v87Var3.d0;
                                    d87 d87Var5 = b97Var3.d;
                                    int i9 = b97Var3.x;
                                    boolean z72 = b97Var3.b;
                                    if (d87Var5.d != null && !z72) {
                                        d87Var5.d = null;
                                        p87Var3.e(false);
                                        v87Var3.g(false, true);
                                        v87Var3.l(true);
                                        break;
                                    } else if (p87Var3.v - p87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                        z77 a2 = v87Var3.a(null);
                                        if (a2 != null) {
                                            if (!p87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                                View b7 = v87Var3.b();
                                                if (b7 instanceof yc2) {
                                                    p87Var3.Z((yc2) b7, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z72) {
                                                    v87Var3.s.getSwipeBack().e(v87Var3.J);
                                                }
                                                v87Var3.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = p87Var3.u;
                                                d87Var5.f = p87Var3.v;
                                                nrb nrbVar2 = p87Var3.W;
                                                d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var3.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                                b97Var3.b();
                                                b97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v87Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v87Var3.d0.c(false);
                                    break;
                                case 4:
                                    v87Var3.d0.c(false);
                                    break;
                                case 5:
                                    v87Var3.d0.a(true);
                                    break;
                                case 6:
                                    b97 b97Var4 = v87Var3.d0;
                                    if (!b97Var4.b) {
                                        ys1 ys1Var = (ys1) b97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.D6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) b97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.cc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v87Var3.d0.c(true);
                                    break;
                                case 8:
                                    v87Var3.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) v87Var3.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.D6();
                                    break;
                                case 10:
                                    v87Var3.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) v87Var3.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    d87 d87Var6 = ov1Var4.x5;
                                    if (d87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        z77 z77Var = ov1Var4.F5;
                                        d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.D6();
                                    break;
                                case 12:
                                    d87 d87Var7 = v87Var3.d0.d;
                                    if (d87Var7.o) {
                                        boolean z8 = !d87Var7.q;
                                        d87Var7.q = z8;
                                        v87Var3.H.a(z8, true);
                                        v87Var3.I.a(d87Var7.q, true);
                                        if (v87Var3.r.e.size() > 0 && (message2 = ((z77) v87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = d87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v87Var3.r.f.size() > 0 && (message = ((z77) v87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = d87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v87Var3.i();
                                        v87Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = v87Var3.d0.d;
                                    boolean z11 = d87Var8.r;
                                    d87Var8.r = !z11;
                                    v87Var3.F.a(z11, true);
                                    if (v87Var3.r.e.size() > 0 && (message4 = ((z77) v87Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = d87Var8.r;
                                    }
                                    if (v87Var3.r.f.size() > 0 && (message3 = ((z77) v87Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = d87Var8.r;
                                    }
                                    v87Var3.i();
                                    v87Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(o87Var, vxe.c(48.0f, -1));
                    frameLayout.addView(o87Var2, vxe.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, vxe.o(-1, 48));
                    d87Var = d87Var2;
                    r11 = r112;
                }
                if (!d87Var.t && !z2 && !d87Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    a8 a8Var3 = new a8(1, b97Var.G, context3, false, false);
                    this.y = a8Var3;
                    a8Var3.j(ue6.M0(2131745970, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 3;
                    a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: j87
                        public final /* synthetic */ v87 b;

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
                            v87 v87Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    v87Var3.d0.d.d = null;
                                    v87Var3.e.e(false);
                                    v87Var3.g(false, false);
                                    v87Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p87 p87Var2 = v87Var3.e;
                                    b97 b97Var2 = v87Var3.d0;
                                    if (v87Var3.a(null) != null) {
                                        if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                            nrb nrbVar = p87Var2.W;
                                            z77 a = v87Var3.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                            d87 d87Var4 = b97Var2.d;
                                            int i72 = p87Var2.u;
                                            d87Var4.e = i72;
                                            int i8 = p87Var2.v;
                                            d87Var4.f = i8;
                                            d87Var4.d = dv1.b(i72, i8, a);
                                            b97Var2.b();
                                            b97Var2.a(true);
                                            break;
                                        } else {
                                            v87Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p87 p87Var3 = v87Var3.e;
                                    b97 b97Var3 = v87Var3.d0;
                                    d87 d87Var5 = b97Var3.d;
                                    int i9 = b97Var3.x;
                                    boolean z72 = b97Var3.b;
                                    if (d87Var5.d != null && !z72) {
                                        d87Var5.d = null;
                                        p87Var3.e(false);
                                        v87Var3.g(false, true);
                                        v87Var3.l(true);
                                        break;
                                    } else if (p87Var3.v - p87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                        z77 a2 = v87Var3.a(null);
                                        if (a2 != null) {
                                            if (!p87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                                View b72 = v87Var3.b();
                                                if (b72 instanceof yc2) {
                                                    p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z72) {
                                                    v87Var3.s.getSwipeBack().e(v87Var3.J);
                                                }
                                                v87Var3.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = p87Var3.u;
                                                d87Var5.f = p87Var3.v;
                                                nrb nrbVar2 = p87Var3.W;
                                                d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var3.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                                b97Var3.b();
                                                b97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v87Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v87Var3.d0.c(false);
                                    break;
                                case 4:
                                    v87Var3.d0.c(false);
                                    break;
                                case 5:
                                    v87Var3.d0.a(true);
                                    break;
                                case 6:
                                    b97 b97Var4 = v87Var3.d0;
                                    if (!b97Var4.b) {
                                        ys1 ys1Var = (ys1) b97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.D6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) b97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.cc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v87Var3.d0.c(true);
                                    break;
                                case 8:
                                    v87Var3.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) v87Var3.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.D6();
                                    break;
                                case 10:
                                    v87Var3.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) v87Var3.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    d87 d87Var6 = ov1Var4.x5;
                                    if (d87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        z77 z77Var = ov1Var4.F5;
                                        d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.D6();
                                    break;
                                case 12:
                                    d87 d87Var7 = v87Var3.d0.d;
                                    if (d87Var7.o) {
                                        boolean z8 = !d87Var7.q;
                                        d87Var7.q = z8;
                                        v87Var3.H.a(z8, true);
                                        v87Var3.I.a(d87Var7.q, true);
                                        if (v87Var3.r.e.size() > 0 && (message2 = ((z77) v87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = d87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v87Var3.r.f.size() > 0 && (message = ((z77) v87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = d87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v87Var3.i();
                                        v87Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = v87Var3.d0.d;
                                    boolean z11 = d87Var8.r;
                                    d87Var8.r = !z11;
                                    v87Var3.F.a(z11, true);
                                    if (v87Var3.r.e.size() > 0 && (message4 = ((z77) v87Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = d87Var8.r;
                                    }
                                    if (v87Var3.r.f.size() > 0 && (message3 = ((z77) v87Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = d87Var8.r;
                                    }
                                    v87Var3.i();
                                    v87Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    a8 a8Var4 = new a8(1, b97Var.G, context3, false, false);
                    this.E = a8Var4;
                    a8Var4.j(ue6.M0(2131746145, r11), R.drawable.msg_forward_replace, r11);
                    final byte b8 = 4;
                    a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: j87
                        public final /* synthetic */ v87 b;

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
                            v87 v87Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    v87Var3.d0.d.d = null;
                                    v87Var3.e.e(false);
                                    v87Var3.g(false, false);
                                    v87Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p87 p87Var2 = v87Var3.e;
                                    b97 b97Var2 = v87Var3.d0;
                                    if (v87Var3.a(null) != null) {
                                        if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                            nrb nrbVar = p87Var2.W;
                                            z77 a = v87Var3.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                            d87 d87Var4 = b97Var2.d;
                                            int i72 = p87Var2.u;
                                            d87Var4.e = i72;
                                            int i8 = p87Var2.v;
                                            d87Var4.f = i8;
                                            d87Var4.d = dv1.b(i72, i8, a);
                                            b97Var2.b();
                                            b97Var2.a(true);
                                            break;
                                        } else {
                                            v87Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p87 p87Var3 = v87Var3.e;
                                    b97 b97Var3 = v87Var3.d0;
                                    d87 d87Var5 = b97Var3.d;
                                    int i9 = b97Var3.x;
                                    boolean z72 = b97Var3.b;
                                    if (d87Var5.d != null && !z72) {
                                        d87Var5.d = null;
                                        p87Var3.e(false);
                                        v87Var3.g(false, true);
                                        v87Var3.l(true);
                                        break;
                                    } else if (p87Var3.v - p87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                        z77 a2 = v87Var3.a(null);
                                        if (a2 != null) {
                                            if (!p87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                                View b72 = v87Var3.b();
                                                if (b72 instanceof yc2) {
                                                    p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z72) {
                                                    v87Var3.s.getSwipeBack().e(v87Var3.J);
                                                }
                                                v87Var3.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = p87Var3.u;
                                                d87Var5.f = p87Var3.v;
                                                nrb nrbVar2 = p87Var3.W;
                                                d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var3.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                                b97Var3.b();
                                                b97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v87Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v87Var3.d0.c(false);
                                    break;
                                case 4:
                                    v87Var3.d0.c(false);
                                    break;
                                case 5:
                                    v87Var3.d0.a(true);
                                    break;
                                case 6:
                                    b97 b97Var4 = v87Var3.d0;
                                    if (!b97Var4.b) {
                                        ys1 ys1Var = (ys1) b97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.D6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) b97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.cc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v87Var3.d0.c(true);
                                    break;
                                case 8:
                                    v87Var3.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) v87Var3.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.D6();
                                    break;
                                case 10:
                                    v87Var3.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) v87Var3.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    d87 d87Var6 = ov1Var4.x5;
                                    if (d87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        z77 z77Var = ov1Var4.F5;
                                        d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.D6();
                                    break;
                                case 12:
                                    d87 d87Var7 = v87Var3.d0.d;
                                    if (d87Var7.o) {
                                        boolean z8 = !d87Var7.q;
                                        d87Var7.q = z8;
                                        v87Var3.H.a(z8, true);
                                        v87Var3.I.a(d87Var7.q, true);
                                        if (v87Var3.r.e.size() > 0 && (message2 = ((z77) v87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = d87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v87Var3.r.f.size() > 0 && (message = ((z77) v87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = d87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v87Var3.i();
                                        v87Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = v87Var3.d0.d;
                                    boolean z11 = d87Var8.r;
                                    d87Var8.r = !z11;
                                    v87Var3.F.a(z11, true);
                                    if (v87Var3.r.e.size() > 0 && (message4 = ((z77) v87Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = d87Var8.r;
                                    }
                                    if (v87Var3.r.f.size() > 0 && (message3 = ((z77) v87Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = d87Var8.r;
                                    }
                                    v87Var3.i();
                                    v87Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(a8Var4, vxe.c(f2, -1));
                    frameLayout2.addView(a8Var3, vxe.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, vxe.o(-1, 48));
                }
                if (!z2 && !d87Var.u) {
                    View j8Var2 = new j8(context3, x87Var);
                    cub.i(j8Var2, cub.K(0.06f, etb.E8), x87Var);
                    j8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var2, vxe.o(-1, 8));
                }
                g(d87Var.d != null, false);
                a8 a8Var5 = new a8(1, b97Var.G, context3, false, false);
                a8Var5.j(ue6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b9 = 5;
                a8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: j87
                    public final /* synthetic */ v87 b;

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
                        v87 v87Var3 = this.b;
                        switch (b62) {
                            case 0:
                                v87Var3.d0.d.d = null;
                                v87Var3.e.e(false);
                                v87Var3.g(false, false);
                                v87Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                p87 p87Var2 = v87Var3.e;
                                b97 b97Var2 = v87Var3.d0;
                                if (v87Var3.a(null) != null) {
                                    if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                        nrb nrbVar = p87Var2.W;
                                        z77 a = v87Var3.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                        d87 d87Var4 = b97Var2.d;
                                        int i72 = p87Var2.u;
                                        d87Var4.e = i72;
                                        int i8 = p87Var2.v;
                                        d87Var4.f = i8;
                                        d87Var4.d = dv1.b(i72, i8, a);
                                        b97Var2.b();
                                        b97Var2.a(true);
                                        break;
                                    } else {
                                        v87Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                p87 p87Var3 = v87Var3.e;
                                b97 b97Var3 = v87Var3.d0;
                                d87 d87Var5 = b97Var3.d;
                                int i9 = b97Var3.x;
                                boolean z72 = b97Var3.b;
                                if (d87Var5.d != null && !z72) {
                                    d87Var5.d = null;
                                    p87Var3.e(false);
                                    v87Var3.g(false, true);
                                    v87Var3.l(true);
                                    break;
                                } else if (p87Var3.v - p87Var3.u <= fg7.s1(i9).l4.W1.f()) {
                                    z77 a2 = v87Var3.a(null);
                                    if (a2 != null) {
                                        if (!p87Var3.w()) {
                                            d87Var5.e = 0;
                                            int min = Math.min(fg7.s1(i9).l4.W1.f(), dv1.d(a2));
                                            d87Var5.f = min;
                                            d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                            View b72 = v87Var3.b();
                                            if (b72 instanceof yc2) {
                                                p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                            }
                                            if (!z72) {
                                                v87Var3.s.getSwipeBack().e(v87Var3.J);
                                            }
                                            v87Var3.g(true, true);
                                            break;
                                        } else {
                                            d87Var5.e = p87Var3.u;
                                            d87Var5.f = p87Var3.v;
                                            nrb nrbVar2 = p87Var3.W;
                                            d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var3.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                            b97Var3.b();
                                            b97Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    v87Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                v87Var3.d0.c(false);
                                break;
                            case 4:
                                v87Var3.d0.c(false);
                                break;
                            case 5:
                                v87Var3.d0.a(true);
                                break;
                            case 6:
                                b97 b97Var4 = v87Var3.d0;
                                if (!b97Var4.b) {
                                    ys1 ys1Var = (ys1) b97Var4;
                                    ys1Var.a(true);
                                    ov1 ov1Var = ys1Var.I;
                                    ov1Var.F5 = null;
                                    ov1Var.D5 = null;
                                    ov1Var.x5.f(null, null, ov1Var.l6, null);
                                    ov1Var.D6();
                                    break;
                                } else {
                                    ys1 ys1Var2 = (ys1) b97Var4;
                                    ys1Var2.a(true);
                                    ov1 ov1Var2 = ys1Var2.I;
                                    ov1Var2.D5 = null;
                                    ov1Var2.cc(ov1Var2.F5);
                                    break;
                                }
                            case 7:
                                v87Var3.d0.c(true);
                                break;
                            case 8:
                                v87Var3.d0.a(true);
                                break;
                            case 9:
                                ys1 ys1Var3 = (ys1) v87Var3.d0;
                                ys1Var3.a(true);
                                ov1 ov1Var3 = ys1Var3.I;
                                ov1Var3.x5.d(null, ov1Var3.l6);
                                ov1Var3.D6();
                                break;
                            case 10:
                                v87Var3.d0.a(true);
                                break;
                            case 11:
                                ys1 ys1Var4 = (ys1) v87Var3.d0;
                                ys1Var4.a(true);
                                ov1 ov1Var4 = ys1Var4.I;
                                ov1Var4.Y5 = null;
                                as1 as1Var = ov1Var4.a0;
                                if (as1Var != null) {
                                    as1Var.M3 = null;
                                    as1Var.N3 = false;
                                }
                                d87 d87Var6 = ov1Var4.x5;
                                if (d87Var6 != null) {
                                    i62 = ((e) ov1Var4).currentAccount;
                                    z77 z77Var = ov1Var4.F5;
                                    d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                }
                                ov1Var4.D6();
                                break;
                            case 12:
                                d87 d87Var7 = v87Var3.d0.d;
                                if (d87Var7.o) {
                                    boolean z8 = !d87Var7.q;
                                    d87Var7.q = z8;
                                    v87Var3.H.a(z8, true);
                                    v87Var3.I.a(d87Var7.q, true);
                                    if (v87Var3.r.e.size() > 0 && (message2 = ((z77) v87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = d87Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (v87Var3.r.f.size() > 0 && (message = ((z77) v87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = d87Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    v87Var3.i();
                                    v87Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                d87 d87Var8 = v87Var3.d0.d;
                                boolean z11 = d87Var8.r;
                                d87Var8.r = !z11;
                                v87Var3.F.a(z11, true);
                                if (v87Var3.r.e.size() > 0 && (message4 = ((z77) v87Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = d87Var8.r;
                                }
                                if (v87Var3.r.f.size() > 0 && (message3 = ((z77) v87Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = d87Var8.r;
                                }
                                v87Var3.i();
                                v87Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var5, vxe.o(-1, 48));
                a8 a8Var6 = new a8(1, b97Var.G, context, false, true);
                a8Var6.j(ue6.M0(z4 ? 2131751317 : 2131751316, r11), R.drawable.msg_delete, r11);
                int i8 = etb.q7;
                int i9 = etb.p7;
                a8Var6.c(i8, i9);
                a8Var6.h(0.12f, i9);
                final byte b10 = 6;
                a8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: j87
                    public final /* synthetic */ v87 b;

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
                        v87 v87Var3 = this.b;
                        switch (b62) {
                            case 0:
                                v87Var3.d0.d.d = null;
                                v87Var3.e.e(false);
                                v87Var3.g(false, false);
                                v87Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                p87 p87Var2 = v87Var3.e;
                                b97 b97Var2 = v87Var3.d0;
                                if (v87Var3.a(null) != null) {
                                    if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                        nrb nrbVar = p87Var2.W;
                                        z77 a = v87Var3.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                        d87 d87Var4 = b97Var2.d;
                                        int i72 = p87Var2.u;
                                        d87Var4.e = i72;
                                        int i82 = p87Var2.v;
                                        d87Var4.f = i82;
                                        d87Var4.d = dv1.b(i72, i82, a);
                                        b97Var2.b();
                                        b97Var2.a(true);
                                        break;
                                    } else {
                                        v87Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                p87 p87Var3 = v87Var3.e;
                                b97 b97Var3 = v87Var3.d0;
                                d87 d87Var5 = b97Var3.d;
                                int i92 = b97Var3.x;
                                boolean z72 = b97Var3.b;
                                if (d87Var5.d != null && !z72) {
                                    d87Var5.d = null;
                                    p87Var3.e(false);
                                    v87Var3.g(false, true);
                                    v87Var3.l(true);
                                    break;
                                } else if (p87Var3.v - p87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                    z77 a2 = v87Var3.a(null);
                                    if (a2 != null) {
                                        if (!p87Var3.w()) {
                                            d87Var5.e = 0;
                                            int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                            d87Var5.f = min;
                                            d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                            View b72 = v87Var3.b();
                                            if (b72 instanceof yc2) {
                                                p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                            }
                                            if (!z72) {
                                                v87Var3.s.getSwipeBack().e(v87Var3.J);
                                            }
                                            v87Var3.g(true, true);
                                            break;
                                        } else {
                                            d87Var5.e = p87Var3.u;
                                            d87Var5.f = p87Var3.v;
                                            nrb nrbVar2 = p87Var3.W;
                                            d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var3.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                            b97Var3.b();
                                            b97Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    v87Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                v87Var3.d0.c(false);
                                break;
                            case 4:
                                v87Var3.d0.c(false);
                                break;
                            case 5:
                                v87Var3.d0.a(true);
                                break;
                            case 6:
                                b97 b97Var4 = v87Var3.d0;
                                if (!b97Var4.b) {
                                    ys1 ys1Var = (ys1) b97Var4;
                                    ys1Var.a(true);
                                    ov1 ov1Var = ys1Var.I;
                                    ov1Var.F5 = null;
                                    ov1Var.D5 = null;
                                    ov1Var.x5.f(null, null, ov1Var.l6, null);
                                    ov1Var.D6();
                                    break;
                                } else {
                                    ys1 ys1Var2 = (ys1) b97Var4;
                                    ys1Var2.a(true);
                                    ov1 ov1Var2 = ys1Var2.I;
                                    ov1Var2.D5 = null;
                                    ov1Var2.cc(ov1Var2.F5);
                                    break;
                                }
                            case 7:
                                v87Var3.d0.c(true);
                                break;
                            case 8:
                                v87Var3.d0.a(true);
                                break;
                            case 9:
                                ys1 ys1Var3 = (ys1) v87Var3.d0;
                                ys1Var3.a(true);
                                ov1 ov1Var3 = ys1Var3.I;
                                ov1Var3.x5.d(null, ov1Var3.l6);
                                ov1Var3.D6();
                                break;
                            case 10:
                                v87Var3.d0.a(true);
                                break;
                            case 11:
                                ys1 ys1Var4 = (ys1) v87Var3.d0;
                                ys1Var4.a(true);
                                ov1 ov1Var4 = ys1Var4.I;
                                ov1Var4.Y5 = null;
                                as1 as1Var = ov1Var4.a0;
                                if (as1Var != null) {
                                    as1Var.M3 = null;
                                    as1Var.N3 = false;
                                }
                                d87 d87Var6 = ov1Var4.x5;
                                if (d87Var6 != null) {
                                    i62 = ((e) ov1Var4).currentAccount;
                                    z77 z77Var = ov1Var4.F5;
                                    d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                }
                                ov1Var4.D6();
                                break;
                            case 12:
                                d87 d87Var7 = v87Var3.d0.d;
                                if (d87Var7.o) {
                                    boolean z8 = !d87Var7.q;
                                    d87Var7.q = z8;
                                    v87Var3.H.a(z8, true);
                                    v87Var3.I.a(d87Var7.q, true);
                                    if (v87Var3.r.e.size() > 0 && (message2 = ((z77) v87Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = d87Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (v87Var3.r.f.size() > 0 && (message = ((z77) v87Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = d87Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    v87Var3.i();
                                    v87Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                d87 d87Var8 = v87Var3.d0.d;
                                boolean z11 = d87Var8.r;
                                d87Var8.r = !z11;
                                v87Var3.F.a(z11, true);
                                if (v87Var3.r.e.size() > 0 && (message4 = ((z77) v87Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = d87Var8.r;
                                }
                                if (v87Var3.r.f.size() > 0 && (message3 = ((z77) v87Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = d87Var8.r;
                                }
                                v87Var3.i();
                                v87Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var6, vxe.o(-1, 48));
                context2 = context;
                v87Var2 = this;
                viewOutlineProvider = r11;
                i2 = v87Var2.a;
                if (i2 == 1) {
                    v87Var2.r = d87Var.b;
                } else if (i2 == 0) {
                    v87Var2.r = d87Var.a;
                } else if (i2 == 2) {
                    v87Var2.r = d87Var.c;
                }
                m = v87Var2.e.m(context2);
                v87Var2.d = m;
                m.setElevation(gl.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                v87Var2.addView(m, vxe.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / gl.p, 0.0f, 0.0f));
                v87Var2.e.Q(v87Var2.f);
            }
        }
        d87Var = d87Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || d87Var.b == null) {
            final v87 v87Var3 = this;
            v87Var = v87Var3;
            if (i == 2) {
                v87Var = v87Var3;
                if (d87Var.c != null) {
                    a97 a97Var3 = new a97(context, R.raw.position_below, ue6.M0(2131748673, null), R.raw.position_above, ue6.M0(2131748669, null), b97Var.G);
                    v87Var3.F = a97Var3;
                    a97Var3.a(!d87Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a97Var3, vxe.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    v87Var3.G = frameLayout3;
                    int i10 = etb.I5;
                    rf0 Y2 = etb.Y(etb.v0(i10, x87Var), 0, 0);
                    ytb M2 = cub.M(i10);
                    frameLayout3.setBackground(Y2);
                    cub.j(frameLayout3, Y2, null, M2, x87Var);
                    a97 a97Var4 = new a97(context, R.raw.media_shrink, ue6.M0(2131748645, null), R.raw.media_enlarge, ue6.M0(2131748644, null), b97Var.G);
                    v87Var3.H = a97Var4;
                    a97Var4.setBackground(null);
                    a97Var4.setVisibility(d87Var.p ? 4 : 0);
                    frameLayout3.addView(a97Var4, vxe.o(-1, 48));
                    a97 a97Var5 = new a97(context, R.raw.media_shrink, ue6.M0(2131748631, null), R.raw.media_enlarge, ue6.M0(2131748630, null), b97Var.G);
                    v87Var3.I = a97Var5;
                    a97Var5.setBackground(null);
                    a97Var5.setVisibility(!d87Var.p ? 4 : 0);
                    frameLayout3.setAlpha(d87Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(a97Var5, vxe.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, vxe.o(-1, 48));
                    frameLayout3.setVisibility((!d87Var.n || d87Var.o) ? 0 : 8);
                    a97Var4.a(d87Var.q, false);
                    a97Var5.a(d87Var.q, false);
                    View j8Var3 = new j8(context, x87Var);
                    cub.i(j8Var3, cub.K(0.06f, etb.E8), x87Var);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var3, vxe.o(-1, 8));
                    a8 a8Var7 = new a8(1, b97Var.G, context, false, false);
                    a8Var7.j(ue6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b11 = 10;
                    a8Var7.setOnClickListener(new View.OnClickListener(v87Var3) { // from class: j87
                        public final /* synthetic */ v87 b;

                        {
                            this.b = v87Var3;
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
                            v87 v87Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    v87Var32.d0.d.d = null;
                                    v87Var32.e.e(false);
                                    v87Var32.g(false, false);
                                    v87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p87 p87Var2 = v87Var32.e;
                                    b97 b97Var2 = v87Var32.d0;
                                    if (v87Var32.a(null) != null) {
                                        if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                            nrb nrbVar = p87Var2.W;
                                            z77 a = v87Var32.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                            d87 d87Var4 = b97Var2.d;
                                            int i72 = p87Var2.u;
                                            d87Var4.e = i72;
                                            int i82 = p87Var2.v;
                                            d87Var4.f = i82;
                                            d87Var4.d = dv1.b(i72, i82, a);
                                            b97Var2.b();
                                            b97Var2.a(true);
                                            break;
                                        } else {
                                            v87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p87 p87Var3 = v87Var32.e;
                                    b97 b97Var3 = v87Var32.d0;
                                    d87 d87Var5 = b97Var3.d;
                                    int i92 = b97Var3.x;
                                    boolean z72 = b97Var3.b;
                                    if (d87Var5.d != null && !z72) {
                                        d87Var5.d = null;
                                        p87Var3.e(false);
                                        v87Var32.g(false, true);
                                        v87Var32.l(true);
                                        break;
                                    } else if (p87Var3.v - p87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                        z77 a2 = v87Var32.a(null);
                                        if (a2 != null) {
                                            if (!p87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                                View b72 = v87Var32.b();
                                                if (b72 instanceof yc2) {
                                                    p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z72) {
                                                    v87Var32.s.getSwipeBack().e(v87Var32.J);
                                                }
                                                v87Var32.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = p87Var3.u;
                                                d87Var5.f = p87Var3.v;
                                                nrb nrbVar2 = p87Var3.W;
                                                d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var32.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                                b97Var3.b();
                                                b97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v87Var32.d0.c(false);
                                    break;
                                case 4:
                                    v87Var32.d0.c(false);
                                    break;
                                case 5:
                                    v87Var32.d0.a(true);
                                    break;
                                case 6:
                                    b97 b97Var4 = v87Var32.d0;
                                    if (!b97Var4.b) {
                                        ys1 ys1Var = (ys1) b97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.D6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) b97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.cc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v87Var32.d0.c(true);
                                    break;
                                case 8:
                                    v87Var32.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) v87Var32.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.D6();
                                    break;
                                case 10:
                                    v87Var32.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) v87Var32.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    d87 d87Var6 = ov1Var4.x5;
                                    if (d87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        z77 z77Var = ov1Var4.F5;
                                        d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.D6();
                                    break;
                                case 12:
                                    d87 d87Var7 = v87Var32.d0.d;
                                    if (d87Var7.o) {
                                        boolean z8 = !d87Var7.q;
                                        d87Var7.q = z8;
                                        v87Var32.H.a(z8, true);
                                        v87Var32.I.a(d87Var7.q, true);
                                        if (v87Var32.r.e.size() > 0 && (message2 = ((z77) v87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = d87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v87Var32.r.f.size() > 0 && (message = ((z77) v87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = d87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v87Var32.i();
                                        v87Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = v87Var32.d0.d;
                                    boolean z11 = d87Var8.r;
                                    d87Var8.r = !z11;
                                    v87Var32.F.a(z11, true);
                                    if (v87Var32.r.e.size() > 0 && (message4 = ((z77) v87Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = d87Var8.r;
                                    }
                                    if (v87Var32.r.f.size() > 0 && (message3 = ((z77) v87Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = d87Var8.r;
                                    }
                                    v87Var32.i();
                                    v87Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var7, vxe.o(-1, 48));
                    a8 a8Var8 = new a8(1, b97Var.G, context, false, true);
                    context2 = context;
                    a8Var8.j(ue6.M0(2131751318, null), R.drawable.msg_delete, null);
                    int i11 = etb.q7;
                    int i12 = etb.p7;
                    a8Var8.c(i11, i12);
                    final byte b12 = 11;
                    a8Var8.setOnClickListener(new View.OnClickListener(v87Var3) { // from class: j87
                        public final /* synthetic */ v87 b;

                        {
                            this.b = v87Var3;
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
                            v87 v87Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    v87Var32.d0.d.d = null;
                                    v87Var32.e.e(false);
                                    v87Var32.g(false, false);
                                    v87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p87 p87Var2 = v87Var32.e;
                                    b97 b97Var2 = v87Var32.d0;
                                    if (v87Var32.a(null) != null) {
                                        if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                            nrb nrbVar = p87Var2.W;
                                            z77 a = v87Var32.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                            d87 d87Var4 = b97Var2.d;
                                            int i72 = p87Var2.u;
                                            d87Var4.e = i72;
                                            int i82 = p87Var2.v;
                                            d87Var4.f = i82;
                                            d87Var4.d = dv1.b(i72, i82, a);
                                            b97Var2.b();
                                            b97Var2.a(true);
                                            break;
                                        } else {
                                            v87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p87 p87Var3 = v87Var32.e;
                                    b97 b97Var3 = v87Var32.d0;
                                    d87 d87Var5 = b97Var3.d;
                                    int i92 = b97Var3.x;
                                    boolean z72 = b97Var3.b;
                                    if (d87Var5.d != null && !z72) {
                                        d87Var5.d = null;
                                        p87Var3.e(false);
                                        v87Var32.g(false, true);
                                        v87Var32.l(true);
                                        break;
                                    } else if (p87Var3.v - p87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                        z77 a2 = v87Var32.a(null);
                                        if (a2 != null) {
                                            if (!p87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                                View b72 = v87Var32.b();
                                                if (b72 instanceof yc2) {
                                                    p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z72) {
                                                    v87Var32.s.getSwipeBack().e(v87Var32.J);
                                                }
                                                v87Var32.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = p87Var3.u;
                                                d87Var5.f = p87Var3.v;
                                                nrb nrbVar2 = p87Var3.W;
                                                d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var32.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                                b97Var3.b();
                                                b97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v87Var32.d0.c(false);
                                    break;
                                case 4:
                                    v87Var32.d0.c(false);
                                    break;
                                case 5:
                                    v87Var32.d0.a(true);
                                    break;
                                case 6:
                                    b97 b97Var4 = v87Var32.d0;
                                    if (!b97Var4.b) {
                                        ys1 ys1Var = (ys1) b97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.D6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) b97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.cc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v87Var32.d0.c(true);
                                    break;
                                case 8:
                                    v87Var32.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) v87Var32.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.D6();
                                    break;
                                case 10:
                                    v87Var32.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) v87Var32.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    d87 d87Var6 = ov1Var4.x5;
                                    if (d87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        z77 z77Var = ov1Var4.F5;
                                        d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.D6();
                                    break;
                                case 12:
                                    d87 d87Var7 = v87Var32.d0.d;
                                    if (d87Var7.o) {
                                        boolean z8 = !d87Var7.q;
                                        d87Var7.q = z8;
                                        v87Var32.H.a(z8, true);
                                        v87Var32.I.a(d87Var7.q, true);
                                        if (v87Var32.r.e.size() > 0 && (message2 = ((z77) v87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = d87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v87Var32.r.f.size() > 0 && (message = ((z77) v87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = d87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v87Var32.i();
                                        v87Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = v87Var32.d0.d;
                                    boolean z11 = d87Var8.r;
                                    d87Var8.r = !z11;
                                    v87Var32.F.a(z11, true);
                                    if (v87Var32.r.e.size() > 0 && (message4 = ((z77) v87Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = d87Var8.r;
                                    }
                                    if (v87Var32.r.f.size() > 0 && (message3 = ((z77) v87Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = d87Var8.r;
                                    }
                                    v87Var32.i();
                                    v87Var32.V = true;
                                    break;
                            }
                        }
                    });
                    a8Var8.h(0.12f, i12);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var8, vxe.o(-1, 48));
                    final byte b13 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(v87Var3) { // from class: j87
                        public final /* synthetic */ v87 b;

                        {
                            this.b = v87Var3;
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
                            v87 v87Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    v87Var32.d0.d.d = null;
                                    v87Var32.e.e(false);
                                    v87Var32.g(false, false);
                                    v87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p87 p87Var2 = v87Var32.e;
                                    b97 b97Var2 = v87Var32.d0;
                                    if (v87Var32.a(null) != null) {
                                        if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                            nrb nrbVar = p87Var2.W;
                                            z77 a = v87Var32.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                            d87 d87Var4 = b97Var2.d;
                                            int i72 = p87Var2.u;
                                            d87Var4.e = i72;
                                            int i82 = p87Var2.v;
                                            d87Var4.f = i82;
                                            d87Var4.d = dv1.b(i72, i82, a);
                                            b97Var2.b();
                                            b97Var2.a(true);
                                            break;
                                        } else {
                                            v87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p87 p87Var3 = v87Var32.e;
                                    b97 b97Var3 = v87Var32.d0;
                                    d87 d87Var5 = b97Var3.d;
                                    int i92 = b97Var3.x;
                                    boolean z72 = b97Var3.b;
                                    if (d87Var5.d != null && !z72) {
                                        d87Var5.d = null;
                                        p87Var3.e(false);
                                        v87Var32.g(false, true);
                                        v87Var32.l(true);
                                        break;
                                    } else if (p87Var3.v - p87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                        z77 a2 = v87Var32.a(null);
                                        if (a2 != null) {
                                            if (!p87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                                View b72 = v87Var32.b();
                                                if (b72 instanceof yc2) {
                                                    p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z72) {
                                                    v87Var32.s.getSwipeBack().e(v87Var32.J);
                                                }
                                                v87Var32.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = p87Var3.u;
                                                d87Var5.f = p87Var3.v;
                                                nrb nrbVar2 = p87Var3.W;
                                                d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var32.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                                b97Var3.b();
                                                b97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v87Var32.d0.c(false);
                                    break;
                                case 4:
                                    v87Var32.d0.c(false);
                                    break;
                                case 5:
                                    v87Var32.d0.a(true);
                                    break;
                                case 6:
                                    b97 b97Var4 = v87Var32.d0;
                                    if (!b97Var4.b) {
                                        ys1 ys1Var = (ys1) b97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.D6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) b97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.cc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v87Var32.d0.c(true);
                                    break;
                                case 8:
                                    v87Var32.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) v87Var32.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.D6();
                                    break;
                                case 10:
                                    v87Var32.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) v87Var32.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    d87 d87Var6 = ov1Var4.x5;
                                    if (d87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        z77 z77Var = ov1Var4.F5;
                                        d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.D6();
                                    break;
                                case 12:
                                    d87 d87Var7 = v87Var32.d0.d;
                                    if (d87Var7.o) {
                                        boolean z8 = !d87Var7.q;
                                        d87Var7.q = z8;
                                        v87Var32.H.a(z8, true);
                                        v87Var32.I.a(d87Var7.q, true);
                                        if (v87Var32.r.e.size() > 0 && (message2 = ((z77) v87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = d87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v87Var32.r.f.size() > 0 && (message = ((z77) v87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = d87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v87Var32.i();
                                        v87Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = v87Var32.d0.d;
                                    boolean z11 = d87Var8.r;
                                    d87Var8.r = !z11;
                                    v87Var32.F.a(z11, true);
                                    if (v87Var32.r.e.size() > 0 && (message4 = ((z77) v87Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = d87Var8.r;
                                    }
                                    if (v87Var32.r.f.size() > 0 && (message3 = ((z77) v87Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = d87Var8.r;
                                    }
                                    v87Var32.i();
                                    v87Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b14 = 13;
                    a97Var3.setOnClickListener(new View.OnClickListener(v87Var3) { // from class: j87
                        public final /* synthetic */ v87 b;

                        {
                            this.b = v87Var3;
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
                            v87 v87Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    v87Var32.d0.d.d = null;
                                    v87Var32.e.e(false);
                                    v87Var32.g(false, false);
                                    v87Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    p87 p87Var2 = v87Var32.e;
                                    b97 b97Var2 = v87Var32.d0;
                                    if (v87Var32.a(null) != null) {
                                        if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                            nrb nrbVar = p87Var2.W;
                                            z77 a = v87Var32.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                            d87 d87Var4 = b97Var2.d;
                                            int i72 = p87Var2.u;
                                            d87Var4.e = i72;
                                            int i82 = p87Var2.v;
                                            d87Var4.f = i82;
                                            d87Var4.d = dv1.b(i72, i82, a);
                                            b97Var2.b();
                                            b97Var2.a(true);
                                            break;
                                        } else {
                                            v87Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    p87 p87Var3 = v87Var32.e;
                                    b97 b97Var3 = v87Var32.d0;
                                    d87 d87Var5 = b97Var3.d;
                                    int i92 = b97Var3.x;
                                    boolean z72 = b97Var3.b;
                                    if (d87Var5.d != null && !z72) {
                                        d87Var5.d = null;
                                        p87Var3.e(false);
                                        v87Var32.g(false, true);
                                        v87Var32.l(true);
                                        break;
                                    } else if (p87Var3.v - p87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                        z77 a2 = v87Var32.a(null);
                                        if (a2 != null) {
                                            if (!p87Var3.w()) {
                                                d87Var5.e = 0;
                                                int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                                d87Var5.f = min;
                                                d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                                View b72 = v87Var32.b();
                                                if (b72 instanceof yc2) {
                                                    p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                                }
                                                if (!z72) {
                                                    v87Var32.s.getSwipeBack().e(v87Var32.J);
                                                }
                                                v87Var32.g(true, true);
                                                break;
                                            } else {
                                                d87Var5.e = p87Var3.u;
                                                d87Var5.f = p87Var3.v;
                                                nrb nrbVar2 = p87Var3.W;
                                                d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var32.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                                b97Var3.b();
                                                b97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        v87Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    v87Var32.d0.c(false);
                                    break;
                                case 4:
                                    v87Var32.d0.c(false);
                                    break;
                                case 5:
                                    v87Var32.d0.a(true);
                                    break;
                                case 6:
                                    b97 b97Var4 = v87Var32.d0;
                                    if (!b97Var4.b) {
                                        ys1 ys1Var = (ys1) b97Var4;
                                        ys1Var.a(true);
                                        ov1 ov1Var = ys1Var.I;
                                        ov1Var.F5 = null;
                                        ov1Var.D5 = null;
                                        ov1Var.x5.f(null, null, ov1Var.l6, null);
                                        ov1Var.D6();
                                        break;
                                    } else {
                                        ys1 ys1Var2 = (ys1) b97Var4;
                                        ys1Var2.a(true);
                                        ov1 ov1Var2 = ys1Var2.I;
                                        ov1Var2.D5 = null;
                                        ov1Var2.cc(ov1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    v87Var32.d0.c(true);
                                    break;
                                case 8:
                                    v87Var32.d0.a(true);
                                    break;
                                case 9:
                                    ys1 ys1Var3 = (ys1) v87Var32.d0;
                                    ys1Var3.a(true);
                                    ov1 ov1Var3 = ys1Var3.I;
                                    ov1Var3.x5.d(null, ov1Var3.l6);
                                    ov1Var3.D6();
                                    break;
                                case 10:
                                    v87Var32.d0.a(true);
                                    break;
                                case 11:
                                    ys1 ys1Var4 = (ys1) v87Var32.d0;
                                    ys1Var4.a(true);
                                    ov1 ov1Var4 = ys1Var4.I;
                                    ov1Var4.Y5 = null;
                                    as1 as1Var = ov1Var4.a0;
                                    if (as1Var != null) {
                                        as1Var.M3 = null;
                                        as1Var.N3 = false;
                                    }
                                    d87 d87Var6 = ov1Var4.x5;
                                    if (d87Var6 != null) {
                                        i62 = ((e) ov1Var4).currentAccount;
                                        z77 z77Var = ov1Var4.F5;
                                        d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                                    }
                                    ov1Var4.D6();
                                    break;
                                case 12:
                                    d87 d87Var7 = v87Var32.d0.d;
                                    if (d87Var7.o) {
                                        boolean z8 = !d87Var7.q;
                                        d87Var7.q = z8;
                                        v87Var32.H.a(z8, true);
                                        v87Var32.I.a(d87Var7.q, true);
                                        if (v87Var32.r.e.size() > 0 && (message2 = ((z77) v87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = d87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (v87Var32.r.f.size() > 0 && (message = ((z77) v87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = d87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        v87Var32.i();
                                        v87Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    d87 d87Var8 = v87Var32.d0.d;
                                    boolean z11 = d87Var8.r;
                                    d87Var8.r = !z11;
                                    v87Var32.F.a(z11, true);
                                    if (v87Var32.r.e.size() > 0 && (message4 = ((z77) v87Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = d87Var8.r;
                                    }
                                    if (v87Var32.r.f.size() > 0 && (message3 = ((z77) v87Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = d87Var8.r;
                                    }
                                    v87Var32.i();
                                    v87Var32.V = true;
                                    break;
                            }
                        }
                    });
                    v87Var2 = v87Var3;
                    i2 = v87Var2.a;
                    if (i2 == 1) {
                    }
                    m = v87Var2.e.m(context2);
                    v87Var2.d = m;
                    m.setElevation(gl.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    v87Var2.addView(m, vxe.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / gl.p, 0.0f, 0.0f));
                    v87Var2.e.Q(v87Var2.f);
                }
            }
        } else {
            if (!dgc.h(b97Var.x).p()) {
                for (int i13 = 0; i13 < d87Var.b.e.size(); i13++) {
                    if (((z77) d87Var.b.e.get(i13)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            a97 a97Var6 = new a97(context, R.raw.name_hide, ue6.M0(d87Var.j ? 2131745050 : 2131745049, null), R.raw.name_show, ue6.M0(d87Var.j ? 2131749055 : 2131749054, null), b97Var.G);
            this.s.a(a97Var6, vxe.o(-1, 48));
            if (d87Var.g) {
                a97Var = a97Var6;
                a97 a97Var7 = new a97(context, R.raw.caption_hide, ue6.M0(2131745062, null), R.raw.caption_show, ue6.M0(2131749067, null), b97Var.G);
                a97Var7.a(d87Var.l, false);
                this.s.a(a97Var7, vxe.o(-1, 48));
                a97Var2 = a97Var7;
            } else {
                a97Var = a97Var6;
                a97Var2 = null;
            }
            a8 a8Var9 = new a8(0, b97Var.G, context, true, false);
            final byte b15 = 7;
            a8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: j87
                public final /* synthetic */ v87 b;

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
                    v87 v87Var32 = this.b;
                    switch (b62) {
                        case 0:
                            v87Var32.d0.d.d = null;
                            v87Var32.e.e(false);
                            v87Var32.g(false, false);
                            v87Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            p87 p87Var2 = v87Var32.e;
                            b97 b97Var2 = v87Var32.d0;
                            if (v87Var32.a(null) != null) {
                                if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                    nrb nrbVar = p87Var2.W;
                                    z77 a = v87Var32.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                    d87 d87Var4 = b97Var2.d;
                                    int i72 = p87Var2.u;
                                    d87Var4.e = i72;
                                    int i82 = p87Var2.v;
                                    d87Var4.f = i82;
                                    d87Var4.d = dv1.b(i72, i82, a);
                                    b97Var2.b();
                                    b97Var2.a(true);
                                    break;
                                } else {
                                    v87Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            p87 p87Var3 = v87Var32.e;
                            b97 b97Var3 = v87Var32.d0;
                            d87 d87Var5 = b97Var3.d;
                            int i92 = b97Var3.x;
                            boolean z72 = b97Var3.b;
                            if (d87Var5.d != null && !z72) {
                                d87Var5.d = null;
                                p87Var3.e(false);
                                v87Var32.g(false, true);
                                v87Var32.l(true);
                                break;
                            } else if (p87Var3.v - p87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                z77 a2 = v87Var32.a(null);
                                if (a2 != null) {
                                    if (!p87Var3.w()) {
                                        d87Var5.e = 0;
                                        int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                        d87Var5.f = min;
                                        d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                        View b72 = v87Var32.b();
                                        if (b72 instanceof yc2) {
                                            p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                        }
                                        if (!z72) {
                                            v87Var32.s.getSwipeBack().e(v87Var32.J);
                                        }
                                        v87Var32.g(true, true);
                                        break;
                                    } else {
                                        d87Var5.e = p87Var3.u;
                                        d87Var5.f = p87Var3.v;
                                        nrb nrbVar2 = p87Var3.W;
                                        d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var32.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                        b97Var3.b();
                                        b97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                v87Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            v87Var32.d0.c(false);
                            break;
                        case 4:
                            v87Var32.d0.c(false);
                            break;
                        case 5:
                            v87Var32.d0.a(true);
                            break;
                        case 6:
                            b97 b97Var4 = v87Var32.d0;
                            if (!b97Var4.b) {
                                ys1 ys1Var = (ys1) b97Var4;
                                ys1Var.a(true);
                                ov1 ov1Var = ys1Var.I;
                                ov1Var.F5 = null;
                                ov1Var.D5 = null;
                                ov1Var.x5.f(null, null, ov1Var.l6, null);
                                ov1Var.D6();
                                break;
                            } else {
                                ys1 ys1Var2 = (ys1) b97Var4;
                                ys1Var2.a(true);
                                ov1 ov1Var2 = ys1Var2.I;
                                ov1Var2.D5 = null;
                                ov1Var2.cc(ov1Var2.F5);
                                break;
                            }
                        case 7:
                            v87Var32.d0.c(true);
                            break;
                        case 8:
                            v87Var32.d0.a(true);
                            break;
                        case 9:
                            ys1 ys1Var3 = (ys1) v87Var32.d0;
                            ys1Var3.a(true);
                            ov1 ov1Var3 = ys1Var3.I;
                            ov1Var3.x5.d(null, ov1Var3.l6);
                            ov1Var3.D6();
                            break;
                        case 10:
                            v87Var32.d0.a(true);
                            break;
                        case 11:
                            ys1 ys1Var4 = (ys1) v87Var32.d0;
                            ys1Var4.a(true);
                            ov1 ov1Var4 = ys1Var4.I;
                            ov1Var4.Y5 = null;
                            as1 as1Var = ov1Var4.a0;
                            if (as1Var != null) {
                                as1Var.M3 = null;
                                as1Var.N3 = false;
                            }
                            d87 d87Var6 = ov1Var4.x5;
                            if (d87Var6 != null) {
                                i62 = ((e) ov1Var4).currentAccount;
                                z77 z77Var = ov1Var4.F5;
                                d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                            }
                            ov1Var4.D6();
                            break;
                        case 12:
                            d87 d87Var7 = v87Var32.d0.d;
                            if (d87Var7.o) {
                                boolean z8 = !d87Var7.q;
                                d87Var7.q = z8;
                                v87Var32.H.a(z8, true);
                                v87Var32.I.a(d87Var7.q, true);
                                if (v87Var32.r.e.size() > 0 && (message2 = ((z77) v87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = d87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (v87Var32.r.f.size() > 0 && (message = ((z77) v87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = d87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                v87Var32.i();
                                v87Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            d87 d87Var8 = v87Var32.d0.d;
                            boolean z11 = d87Var8.r;
                            d87Var8.r = !z11;
                            v87Var32.F.a(z11, true);
                            if (v87Var32.r.e.size() > 0 && (message4 = ((z77) v87Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = d87Var8.r;
                            }
                            if (v87Var32.r.f.size() > 0 && (message3 = ((z77) v87Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = d87Var8.r;
                            }
                            v87Var32.i();
                            v87Var32.V = true;
                            break;
                    }
                }
            });
            a8Var9.j(ue6.M0(2131752505, null), R.drawable.msg_forward_replace, null);
            this.s.a(a8Var9, vxe.o(-1, 48));
            j8 j8Var4 = new j8(context, x87Var);
            cub.i(j8Var4, cub.K(0.06f, etb.E8), x87Var);
            j8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b16 = 8;
            this.s.a(j8Var4, vxe.o(-1, 8));
            a8 a8Var10 = new a8(1, b97Var.G, context, false, false);
            a8Var10.j(ue6.M0(2131754203, null), R.drawable.msg_select, null);
            a8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: j87
                public final /* synthetic */ v87 b;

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
                    v87 v87Var32 = this.b;
                    switch (b62) {
                        case 0:
                            v87Var32.d0.d.d = null;
                            v87Var32.e.e(false);
                            v87Var32.g(false, false);
                            v87Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            p87 p87Var2 = v87Var32.e;
                            b97 b97Var2 = v87Var32.d0;
                            if (v87Var32.a(null) != null) {
                                if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                    nrb nrbVar = p87Var2.W;
                                    z77 a = v87Var32.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                    d87 d87Var4 = b97Var2.d;
                                    int i72 = p87Var2.u;
                                    d87Var4.e = i72;
                                    int i82 = p87Var2.v;
                                    d87Var4.f = i82;
                                    d87Var4.d = dv1.b(i72, i82, a);
                                    b97Var2.b();
                                    b97Var2.a(true);
                                    break;
                                } else {
                                    v87Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            p87 p87Var3 = v87Var32.e;
                            b97 b97Var3 = v87Var32.d0;
                            d87 d87Var5 = b97Var3.d;
                            int i92 = b97Var3.x;
                            boolean z72 = b97Var3.b;
                            if (d87Var5.d != null && !z72) {
                                d87Var5.d = null;
                                p87Var3.e(false);
                                v87Var32.g(false, true);
                                v87Var32.l(true);
                                break;
                            } else if (p87Var3.v - p87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                z77 a2 = v87Var32.a(null);
                                if (a2 != null) {
                                    if (!p87Var3.w()) {
                                        d87Var5.e = 0;
                                        int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                        d87Var5.f = min;
                                        d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                        View b72 = v87Var32.b();
                                        if (b72 instanceof yc2) {
                                            p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                        }
                                        if (!z72) {
                                            v87Var32.s.getSwipeBack().e(v87Var32.J);
                                        }
                                        v87Var32.g(true, true);
                                        break;
                                    } else {
                                        d87Var5.e = p87Var3.u;
                                        d87Var5.f = p87Var3.v;
                                        nrb nrbVar2 = p87Var3.W;
                                        d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var32.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                        b97Var3.b();
                                        b97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                v87Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            v87Var32.d0.c(false);
                            break;
                        case 4:
                            v87Var32.d0.c(false);
                            break;
                        case 5:
                            v87Var32.d0.a(true);
                            break;
                        case 6:
                            b97 b97Var4 = v87Var32.d0;
                            if (!b97Var4.b) {
                                ys1 ys1Var = (ys1) b97Var4;
                                ys1Var.a(true);
                                ov1 ov1Var = ys1Var.I;
                                ov1Var.F5 = null;
                                ov1Var.D5 = null;
                                ov1Var.x5.f(null, null, ov1Var.l6, null);
                                ov1Var.D6();
                                break;
                            } else {
                                ys1 ys1Var2 = (ys1) b97Var4;
                                ys1Var2.a(true);
                                ov1 ov1Var2 = ys1Var2.I;
                                ov1Var2.D5 = null;
                                ov1Var2.cc(ov1Var2.F5);
                                break;
                            }
                        case 7:
                            v87Var32.d0.c(true);
                            break;
                        case 8:
                            v87Var32.d0.a(true);
                            break;
                        case 9:
                            ys1 ys1Var3 = (ys1) v87Var32.d0;
                            ys1Var3.a(true);
                            ov1 ov1Var3 = ys1Var3.I;
                            ov1Var3.x5.d(null, ov1Var3.l6);
                            ov1Var3.D6();
                            break;
                        case 10:
                            v87Var32.d0.a(true);
                            break;
                        case 11:
                            ys1 ys1Var4 = (ys1) v87Var32.d0;
                            ys1Var4.a(true);
                            ov1 ov1Var4 = ys1Var4.I;
                            ov1Var4.Y5 = null;
                            as1 as1Var = ov1Var4.a0;
                            if (as1Var != null) {
                                as1Var.M3 = null;
                                as1Var.N3 = false;
                            }
                            d87 d87Var6 = ov1Var4.x5;
                            if (d87Var6 != null) {
                                i62 = ((e) ov1Var4).currentAccount;
                                z77 z77Var = ov1Var4.F5;
                                d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                            }
                            ov1Var4.D6();
                            break;
                        case 12:
                            d87 d87Var7 = v87Var32.d0.d;
                            if (d87Var7.o) {
                                boolean z8 = !d87Var7.q;
                                d87Var7.q = z8;
                                v87Var32.H.a(z8, true);
                                v87Var32.I.a(d87Var7.q, true);
                                if (v87Var32.r.e.size() > 0 && (message2 = ((z77) v87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = d87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (v87Var32.r.f.size() > 0 && (message = ((z77) v87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = d87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                v87Var32.i();
                                v87Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            d87 d87Var8 = v87Var32.d0.d;
                            boolean z11 = d87Var8.r;
                            d87Var8.r = !z11;
                            v87Var32.F.a(z11, true);
                            if (v87Var32.r.e.size() > 0 && (message4 = ((z77) v87Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = d87Var8.r;
                            }
                            if (v87Var32.r.f.size() > 0 && (message3 = ((z77) v87Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = d87Var8.r;
                            }
                            v87Var32.i();
                            v87Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(a8Var10, vxe.o(-1, 48));
            a8 a8Var11 = new a8(1, b97Var.G, context, false, true);
            a8Var11.j(ue6.M0(2131751319, null), R.drawable.msg_delete, null);
            int i14 = etb.q7;
            int i15 = etb.p7;
            a8Var11.c(i14, i15);
            final byte b17 = 9;
            a8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: j87
                public final /* synthetic */ v87 b;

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
                    v87 v87Var32 = this.b;
                    switch (b62) {
                        case 0:
                            v87Var32.d0.d.d = null;
                            v87Var32.e.e(false);
                            v87Var32.g(false, false);
                            v87Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            p87 p87Var2 = v87Var32.e;
                            b97 b97Var2 = v87Var32.d0;
                            if (v87Var32.a(null) != null) {
                                if (p87Var2.v - p87Var2.u <= fg7.s1(b97Var2.x).l4.W1.f()) {
                                    nrb nrbVar = p87Var2.W;
                                    z77 a = v87Var32.a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                                    d87 d87Var4 = b97Var2.d;
                                    int i72 = p87Var2.u;
                                    d87Var4.e = i72;
                                    int i82 = p87Var2.v;
                                    d87Var4.f = i82;
                                    d87Var4.d = dv1.b(i72, i82, a);
                                    b97Var2.b();
                                    b97Var2.a(true);
                                    break;
                                } else {
                                    v87Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            p87 p87Var3 = v87Var32.e;
                            b97 b97Var3 = v87Var32.d0;
                            d87 d87Var5 = b97Var3.d;
                            int i92 = b97Var3.x;
                            boolean z72 = b97Var3.b;
                            if (d87Var5.d != null && !z72) {
                                d87Var5.d = null;
                                p87Var3.e(false);
                                v87Var32.g(false, true);
                                v87Var32.l(true);
                                break;
                            } else if (p87Var3.v - p87Var3.u <= fg7.s1(i92).l4.W1.f()) {
                                z77 a2 = v87Var32.a(null);
                                if (a2 != null) {
                                    if (!p87Var3.w()) {
                                        d87Var5.e = 0;
                                        int min = Math.min(fg7.s1(i92).l4.W1.f(), dv1.d(a2));
                                        d87Var5.f = min;
                                        d87Var5.d = dv1.b(d87Var5.e, min, a2);
                                        View b72 = v87Var32.b();
                                        if (b72 instanceof yc2) {
                                            p87Var3.Z((yc2) b72, d87Var5.e, d87Var5.f);
                                        }
                                        if (!z72) {
                                            v87Var32.s.getSwipeBack().e(v87Var32.J);
                                        }
                                        v87Var32.g(true, true);
                                        break;
                                    } else {
                                        d87Var5.e = p87Var3.u;
                                        d87Var5.f = p87Var3.v;
                                        nrb nrbVar2 = p87Var3.W;
                                        d87Var5.d = dv1.b(d87Var5.e, d87Var5.f, v87Var32.a(nrbVar2 != null ? ((yc2) nrbVar2).getMessageObject() : null));
                                        b97Var3.b();
                                        b97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                v87Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            v87Var32.d0.c(false);
                            break;
                        case 4:
                            v87Var32.d0.c(false);
                            break;
                        case 5:
                            v87Var32.d0.a(true);
                            break;
                        case 6:
                            b97 b97Var4 = v87Var32.d0;
                            if (!b97Var4.b) {
                                ys1 ys1Var = (ys1) b97Var4;
                                ys1Var.a(true);
                                ov1 ov1Var = ys1Var.I;
                                ov1Var.F5 = null;
                                ov1Var.D5 = null;
                                ov1Var.x5.f(null, null, ov1Var.l6, null);
                                ov1Var.D6();
                                break;
                            } else {
                                ys1 ys1Var2 = (ys1) b97Var4;
                                ys1Var2.a(true);
                                ov1 ov1Var2 = ys1Var2.I;
                                ov1Var2.D5 = null;
                                ov1Var2.cc(ov1Var2.F5);
                                break;
                            }
                        case 7:
                            v87Var32.d0.c(true);
                            break;
                        case 8:
                            v87Var32.d0.a(true);
                            break;
                        case 9:
                            ys1 ys1Var3 = (ys1) v87Var32.d0;
                            ys1Var3.a(true);
                            ov1 ov1Var3 = ys1Var3.I;
                            ov1Var3.x5.d(null, ov1Var3.l6);
                            ov1Var3.D6();
                            break;
                        case 10:
                            v87Var32.d0.a(true);
                            break;
                        case 11:
                            ys1 ys1Var4 = (ys1) v87Var32.d0;
                            ys1Var4.a(true);
                            ov1 ov1Var4 = ys1Var4.I;
                            ov1Var4.Y5 = null;
                            as1 as1Var = ov1Var4.a0;
                            if (as1Var != null) {
                                as1Var.M3 = null;
                                as1Var.N3 = false;
                            }
                            d87 d87Var6 = ov1Var4.x5;
                            if (d87Var6 != null) {
                                i62 = ((e) ov1Var4).currentAccount;
                                z77 z77Var = ov1Var4.F5;
                                d87Var6.e(i62, null, null, z77Var == ov1Var4.m4 ? null : z77Var, ov1Var4.D5, ov1Var4.H5);
                            }
                            ov1Var4.D6();
                            break;
                        case 12:
                            d87 d87Var7 = v87Var32.d0.d;
                            if (d87Var7.o) {
                                boolean z8 = !d87Var7.q;
                                d87Var7.q = z8;
                                v87Var32.H.a(z8, true);
                                v87Var32.I.a(d87Var7.q, true);
                                if (v87Var32.r.e.size() > 0 && (message2 = ((z77) v87Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = d87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (v87Var32.r.f.size() > 0 && (message = ((z77) v87Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = d87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                v87Var32.i();
                                v87Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            d87 d87Var8 = v87Var32.d0.d;
                            boolean z11 = d87Var8.r;
                            d87Var8.r = !z11;
                            v87Var32.F.a(z11, true);
                            if (v87Var32.r.e.size() > 0 && (message4 = ((z77) v87Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = d87Var8.r;
                            }
                            if (v87Var32.r.f.size() > 0 && (message3 = ((z77) v87Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = d87Var8.r;
                            }
                            v87Var32.i();
                            v87Var32.V = true;
                            break;
                    }
                }
            });
            a8Var11.h(0.12f, i15);
            this.s.a(a8Var11, vxe.o(-1, 48));
            a97 a97Var8 = a97Var;
            a97Var8.a(d87Var.k, false);
            a97 a97Var9 = a97Var2;
            v87 v87Var4 = this;
            a97Var8.setOnClickListener(new n87(this, z, context, a97Var9, a97Var8, (byte) 0));
            v87Var = v87Var4;
            if (a97Var9 != null) {
                a97Var9.setOnClickListener(new zy4(v87Var4, a97Var9, a97Var8, (byte) 8));
                v87Var = v87Var4;
            }
        }
        context2 = context;
        v87Var2 = v87Var;
        i2 = v87Var2.a;
        if (i2 == 1) {
        }
        m = v87Var2.e.m(context2);
        v87Var2.d = m;
        m.setElevation(gl.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        v87Var2.addView(m, vxe.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / gl.p, 0.0f, 0.0f));
        v87Var2.e.Q(v87Var2.f);
    }

    public final z77 a(z77 z77Var) {
        u77 u77Var;
        d87 d87Var = this.d0.d;
        b87 b87Var = d87Var.a;
        if (b87Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = b87Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (u77Var = (u77) d87Var.a.d.valueAt(0)) == null) {
            return (z77) d87Var.a.e.get(0);
        }
        if (u77Var.i) {
            if (z77Var != null) {
                return z77Var;
            }
            dv1 dv1Var = d87Var.d;
            if (dv1Var != null) {
                return dv1Var.a;
            }
        }
        return u77Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        z77 a = a(null);
        if (a != null) {
            while (true) {
                eu euVar = this.f;
                if (i >= euVar.getChildCount()) {
                    break;
                }
                childAt = euVar.getChildAt(i);
                pn5 pn5Var = (pn5) childAt;
                i = (pn5Var.getMessageObject() == null || !(pn5Var.getMessageObject() == a || pn5Var.getMessageObject().e1() == a.e1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final u77 c(z77 z77Var) {
        if (z77Var.c1() == 0) {
            return null;
        }
        u77 u77Var = (u77) this.r.d.get(z77Var.c1());
        if (u77Var == null || (u77Var.d.size() > 1 && u77Var.d(z77Var) != null)) {
            return u77Var;
        }
        return null;
    }

    public final boolean d(yc2 yc2Var) {
        z77 a;
        if (yc2Var == null || yc2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return yc2Var.getMessageObject() == a || yc2Var.getMessageObject().e1() == a.e1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        k91 k91Var = this.b;
        i87 i87Var = this.c;
        if (z) {
            i87Var.setTranslationY(0.0f);
            k91Var.invalidateOutline();
            k91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            i87Var.setTranslationY(i);
            k91Var.invalidateOutline();
            k91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + k91Var.getMeasuredHeight()) - gl.M(2.0f));
        }
        float x = k91Var.getX();
        rrb rrbVar = this.d;
        rrbVar.setTranslationX(x);
        rrbVar.setTranslationY(k91Var.getY());
    }

    public final void f() {
        b97 b97Var = this.d0;
        new p31(b97Var, b97Var.G).I(R.raw.error, ue6.M0(2131746154, null), ue6.M0(2131746153, null)).j();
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
        o87 o87Var = this.x;
        o87 o87Var2 = this.w;
        if (!z2) {
            if (o87Var2 != null) {
                o87Var2.setAlpha(!z ? 1.0f : 0.0f);
                o87Var2.setVisibility(!z ? 0 : 4);
            }
            if (o87Var != null) {
                o87Var.setAlpha(z ? 1.0f : 0.0f);
                o87Var.setVisibility(z ? 0 : 4);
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
        if (o87Var2 != null) {
            o87Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(o87Var2, (Property<o87, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (o87Var != null) {
            o87Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(o87Var, (Property<o87, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.addListener(new eh4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(yc2 yc2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            d87 d87Var = this.d0.d;
            if (!d87Var.n && (uRLSpan = d87Var.w) != null && (webPage = d87Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                yc2Var.t3(uRLSpan);
                return;
            }
        }
        yc2Var.t3(null);
    }

    public final void i() {
        int i;
        b97 b97Var = this.d0;
        d87 d87Var = b97Var.d;
        r87 r87Var = this.h;
        if (r87Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            z77 z77Var = (z77) this.r.f.get(i2);
            z77Var.M1 = true;
            z77Var.h2 = b97Var.a;
            boolean z = d87Var.k;
            TLRPC.Message message = z77Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                z77Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                z77Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = d87Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = z77Var.k.media;
                        messageMedia2.webpage = d87Var.v;
                        boolean z2 = d87Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        z77Var.y = null;
                        z77Var.o0();
                        z77Var.p0 = null;
                        z77Var.q0 = null;
                        z77Var.n0 = null;
                        z77Var.o0 = null;
                        z77Var.r0(true);
                        z77Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (d87Var.l) {
                z77Var.z = null;
            } else {
                z77Var.k0();
            }
            if (z77Var.S3()) {
                c87 c87Var = (c87) z77Var.k.media;
                c87Var.results.total_voters = d87Var.l ? 0 : c87Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !d87Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            r87Var.U((u77) this.r.d.valueAt(i4));
        }
        this.n.l(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        b97 b97Var = this.d0;
        boolean z = b97Var.w;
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
            b87 b87Var = this.r;
            if (b87Var == null || i2 == 0 || i2 > b87Var.f.size()) {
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
        ValueAnimator valueAnimator = b97Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        b97Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: k87
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                v87 v87Var = v87.this;
                int i5 = (int) ((v87Var.S * floatValue) + (i * f3));
                v87Var.U = i5;
                v87Var.e((v87Var.T * floatValue) + (f * f3), i5);
            }
        });
        b97Var.h.setDuration(250L);
        b97Var.h.setInterpolator(cc2.V);
        b97Var.h.addListener(new fd5((Object) this, (byte) 18));
        gl.e3(b97Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        z77 z77Var;
        b97 b97Var = this.d0;
        d87 d87Var = b97Var.d;
        if (this.a == 0) {
            p87 p87Var = this.e;
            if (p87Var.v - p87Var.u <= fg7.s1(b97Var.x).l4.W1.f()) {
                nrb nrbVar = p87Var.W;
                z77 a = a(nrbVar != null ? ((yc2) nrbVar).getMessageObject() : null);
                if (d87Var.d != null && p87Var.w()) {
                    d87Var.e = p87Var.u;
                    d87Var.f = p87Var.v;
                    if (a != null) {
                        dv1 dv1Var = d87Var.d;
                        if (dv1Var.m || (z77Var = dv1Var.a) == null || z77Var.e1() != a.e1()) {
                            d87Var.d = dv1.b(d87Var.e, d87Var.f, a);
                            b97Var.b();
                        }
                    }
                }
                p87Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        b97 b97Var = this.d0;
        TLRPC.User user = b97Var.n;
        d87 d87Var = b97Var.d;
        TLRPC.Chat chat = b97Var.r;
        i87 i87Var = this.c;
        int i = this.a;
        if (i == 1) {
            b87 b87Var = d87Var.b;
            i87Var.b(ue6.G(b87Var == null ? 0 : b87Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            i87Var.a(!d87Var.h ? d87Var.m ? user != null ? ue6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, pw2.m(0, user.first_name, user.last_name)) : (!ae2.T(chat) || chat.megagroup) ? ue6.M0(2131750529, null) : ue6.M0(2131750530, null) : user != null ? ue6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, pw2.m(0, user.first_name, user.last_name)) : (!ae2.T(chat) || chat.megagroup) ? ue6.M0(2131750532, null) : ue6.M0(2131750533, null) : !d87Var.k ? user != null ? ue6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, pw2.m(0, user.first_name, user.last_name)) : (!ae2.T(chat) || chat.megagroup) ? ue6.M0(2131750529, null) : ue6.M0(2131750530, null) : user != null ? ue6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, pw2.m(0, user.first_name, user.last_name)) : (!ae2.T(chat) || chat.megagroup) ? ue6.M0(2131750532, null) : ue6.M0(2131750533, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    i87Var.b(ue6.M0(2131748294, null), z);
                    i87Var.a(ue6.M0(2131748295, null), z);
                    return;
                }
                return;
            }
            if (d87Var.d == null || !d87Var.a.j) {
                i87Var.b(ue6.M0(2131748291, null), z);
                i87Var.a(d87Var.a.j ? ue6.M0(2131748292, null) : "", z);
            } else {
                i87Var.b(ue6.M0(2131746599, null), z);
                i87Var.a(ue6.M0(2131746598, null), z);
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
        b97 b97Var = this.d0;
        b97Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = b97Var.w;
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
                z77 z77Var = (z77) this.r.f.get(i4);
                z77Var.d2 = b97Var.w ? k91Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - gl.M(16.0f);
                z77Var.S1 = false;
                z77Var.M1 = true;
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
