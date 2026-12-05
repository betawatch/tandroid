// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zz4 extends ly0 {
    public yz4 A1;
    public boolean B1;
    public final g2b h1;
    public final d3d i1;
    public final l35 j1;
    public final jm0 k1;
    public final ob2 l1;
    public final cbd m1;
    public final vz4 n1;
    public final FrameLayout o1;
    public final di2 p1;
    public final TextView q1;
    public final vn r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final xz4 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz4(Context context, hvb hvbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((hvb) null, context, true, true);
        bw1 bw1Var;
        final byte b = 1;
        this.i1 = new d3d();
        final byte b2 = 0;
        cbd cbdVar = new cbd(new sz4(this, b2));
        this.m1 = cbdVar;
        pl.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = kh7.s1(this.a).n4.P1.f();
        l35 l35Var = new l35();
        this.j1 = l35Var;
        jm0 jm0Var = new jm0(l35Var, l35Var, l35Var);
        this.k1 = jm0Var;
        uz4 uz4Var = new uz4(this, context);
        this.b = uz4Var;
        int i = this.s0;
        uz4Var.setPadding(i, 0, i, 0);
        pqc pqcVar = new pqc(this.b);
        ViewGroup viewGroup = this.b;
        jm0Var.h = pqcVar;
        jm0Var.i = viewGroup;
        r9d r9dVar = new r9d(this.c);
        ViewGroup viewGroup2 = this.b;
        cbdVar.E = r9dVar;
        cbdVar.F = viewGroup2;
        r9dVar.d.add(cbdVar);
        Drawable d = dt8.d(null, this.a, j, lvb.I.o());
        this.t1 = d;
        uz4Var.W(d);
        g2b g2bVar = new g2b(this.a, hvbVar, context);
        this.h1 = g2bVar;
        g2bVar.a(tL_starGiftUnique, nic.h(this.a).e(), null, ag6.M0(2131749682, null), false);
        g2bVar.setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
        g2bVar.setLayoutBackground(new b1a(g2bVar, this.b, pl.M(18.0f), z0("paintChatActionBackground")));
        uz4Var.addView(g2bVar, j0f.e(-2, -2, 48));
        ob2 ob2Var = new ob2(context);
        this.l1 = ob2Var;
        ob2Var.setClipChildren(false);
        ob2Var.setWindowInsetsProvider(cbdVar);
        ob2Var.setInputIslandBubbleDrawable(jm0Var.c(ob2Var, x1e.b(hvbVar), false));
        ob2Var.setUnderKeyboardBackgroundDrawable(jm0Var.c(ob2Var, x1e.b(hvbVar), false));
        FrameLayout inputIslandBubbleContainer = ob2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ob2Var.getInAppKeyboardBubbleContainer();
        vz4 vz4Var = new vz4(this, pl.v0(), uz4Var);
        this.n1 = vz4Var;
        vz4Var.setInAppInsetsController(cbdVar);
        vz4Var.setOverrideHint(ag6.M0(2131749687, null));
        vz4Var.j6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        vz4Var.i6 = false;
        vz4Var.X2 = !pl.E && ((bw1Var = vz4Var.E3) == null || !bw1Var.isInBubbleMode());
        vz4Var.F1(false, false, false);
        vz4Var.Q1(true, false);
        vz4Var.o2.setPadding(0, pl.M(1.0f), pl.M(20.0f), 0);
        vz4Var.getSendButton().setAlpha(0.0f);
        vz4Var.getEditField().setMaxLines(3);
        vz4Var.setCustomWindowView(this.c);
        vz4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(vz4Var, j0f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ob2Var.getFadeView(), j0f.c(-1.0f, -1));
        this.b.addView(ob2Var, j0f.c(-1.0f, -1));
        vz4Var.setDelegate(new wz4(this, tL_starGiftUnique));
        vy1 vy1Var = vz4Var.F0;
        bx1 bx1Var = new bx1(b2);
        InputFilter[] filters = vy1Var.getFilters();
        if (filters == null) {
            vy1Var.setFilters(new InputFilter[]{bx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = bx1Var;
            vy1Var.setFilters(inputFilterArr);
        }
        vn vnVar = new vn(context, false, false, false);
        this.r1 = vnVar;
        vnVar.setAllowCancel(true);
        vnVar.setScaleProperty(0.6f);
        vnVar.setVisibility(8);
        vnVar.setTextSize(pl.M(15.0f));
        jwb.U(vnVar, lvb.y6, hvbVar);
        vnVar.setTypeface(pl.o());
        vnVar.setGravity(17);
        this.b.addView(vnVar, j0f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        xz4 xz4Var = new xz4(R.drawable.send_plane_24, hvbVar, context, false);
        this.x1 = xz4Var;
        int M = pl.M(38.0f);
        int M2 = pl.M(38.0f);
        xz4Var.L = M;
        xz4Var.M = M2;
        float M3 = pl.M(6.0f);
        float M4 = pl.M(8.0f);
        xz4Var.P = M3;
        xz4Var.Q = M4;
        xz4Var.t0 = true;
        this.b.addView(xz4Var, j0f.e(rt7.u1, 50, 85));
        xz4Var.setScrimViewBackgroundColor(lvb.v0(lvb.d6, this.H0));
        xz4Var.setOnClickListener(new View.OnClickListener(this) { // from class: tz4
            public final /* synthetic */ zz4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                zz4 zz4Var = this.b;
                switch (b3) {
                    case 0:
                        if (zz4Var.u1 - zz4Var.v1 >= 0) {
                            yz4 yz4Var = zz4Var.A1;
                            if (yz4Var != null) {
                                yz4Var.b(zz4Var.n1.getTextWithEntities(), zz4Var.w1);
                                break;
                            }
                        } else {
                            pl.B3(zz4Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = zz4Var.w1;
                        zz4Var.w1 = !z;
                        zz4Var.p1.a(z, true);
                        break;
                    default:
                        zz4Var.dismiss();
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = lvb.Zc;
        tg4.x(textView, i2, hvbVar, 1, 14.0f);
        textView.setText(ag6.M0(2131749683, null));
        textView.setGravity(17);
        textView.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        final byte b3 = 2;
        textView.setBackground(new b1a(textView, this.b, pl.M(23.0f) / 2, z0("paintChatActionBackground")));
        this.b.addView(textView, j0f.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        jwb.X(textView2, i2, hvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setText(ag6.M0(2131749684, null));
        frameLayout.addView(textView2, j0f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        di2 di2Var = new di2(18, hvbVar, context);
        this.p1 = di2Var;
        di2Var.getCheckBoxBase().j(true);
        di2Var.getCheckBoxBase().e = 0.9f;
        di2Var.b(i2, i2, lvb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(!this.w1, false);
        g2bVar.getLayout().V = new sz4(this, b);
        g2bVar.getLayout().U = new sz4(this, b3);
        di2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(di2Var, j0f.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new b1a(frameLayout, this.b, pl.M(16.0f), z0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: tz4
            public final /* synthetic */ zz4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                zz4 zz4Var = this.b;
                switch (b32) {
                    case 0:
                        if (zz4Var.u1 - zz4Var.v1 >= 0) {
                            yz4 yz4Var = zz4Var.A1;
                            if (yz4Var != null) {
                                yz4Var.b(zz4Var.n1.getTextWithEntities(), zz4Var.w1);
                                break;
                            }
                        } else {
                            pl.B3(zz4Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = zz4Var.w1;
                        zz4Var.w1 = !z;
                        zz4Var.p1.a(z, true);
                        break;
                    default:
                        zz4Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(frameLayout, j0f.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        b1a b1aVar = new b1a(imageView, this.b, pl.M(16.0f), z0("paintChatActionBackground"));
        int M5 = pl.M(32.0f);
        int M6 = pl.M(32.0f);
        Matrix matrix = sl0.a;
        imageView.setBackground(new rl0(M5, M6, b1aVar));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: tz4
            public final /* synthetic */ zz4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                zz4 zz4Var = this.b;
                switch (b32) {
                    case 0:
                        if (zz4Var.u1 - zz4Var.v1 >= 0) {
                            yz4 yz4Var = zz4Var.A1;
                            if (yz4Var != null) {
                                yz4Var.b(zz4Var.n1.getTextWithEntities(), zz4Var.w1);
                                break;
                            }
                        } else {
                            pl.B3(zz4Var.r1);
                            break;
                        }
                        break;
                    case 1:
                        boolean z = zz4Var.w1;
                        zz4Var.w1 = !z;
                        zz4Var.p1.a(z, true);
                        break;
                    default:
                        zz4Var.dismiss();
                        break;
                }
            }
        });
        this.b.addView(imageView, j0f.e(56, 56, 53));
        x6f.b(frameLayout, 0.05f, 1.2f);
        x6f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        kw3 kw3Var = new kw3(this, (byte) 27);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(viewGroup3, kw3Var);
    }

    public final void A0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }

    @Override // ly0
    public final void E() {
        super.E();
        this.n1.f1();
    }

    @Override // ly0
    public final void i0() {
        n0(false);
        ty tyVar = new ty(this, (byte) 10);
        cy0 cy0Var = this.c;
        u31.a(cy0Var, tyVar);
        qk5 qk5Var = qk5.s;
        if (qk5Var.c()) {
            qk5Var.b();
            TLObject b2 = kh7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            sb.append(this.y1.title);
            sb.append(" #");
            new c41(cy0Var, this.H0).V(Arrays.asList(b2), ag6.M0(2131749686, null), pl.U2(ag6.a0(null, null, 2131749688, uh3.t(b2), wx6.m(r4.num, ',', sb))), null).k(true);
        }
    }

    @Override // ly0
    public final void l0() {
        super.l0();
        try {
            xz4 xz4Var = this.x1;
            if (xz4Var != null) {
                xz4Var.setScrimViewBackgroundColor(lvb.v0(lvb.d6, this.H0));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        vz4 vz4Var = this.n1;
        if (vz4Var == null || !vz4Var.T0()) {
            super.onBackPressed();
        } else {
            vz4Var.M0(true);
        }
    }

    public final void y0() {
        cbd cbdVar = this.m1;
        int i = cbdVar.f(647).b;
        float M = pl.M(36.0f) + i;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + cbdVar.d() + pl.M(9.0f);
        int height = this.b.getHeight();
        g2b g2bVar = this.h1;
        FrameLayout frameLayout = this.o1;
        g2bVar.setTranslationY(Math.min(((M - (pl.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - g2bVar.getHeight()) / 2.0f), ((((this.b.getHeight() - inputBubbleHeight) - pl.M(14.0f)) - frameLayout.getHeight()) - pl.M(10.0f)) - g2bVar.getHeight()));
        g2bVar.invalidate();
        float y = g2bVar.getY() - pl.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + pl.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }

    public final Paint z0(String str) {
        hvb hvbVar = this.H0;
        Paint e = hvbVar != null ? hvbVar.e("paintChatActionBackground") : null;
        return e != null ? e : lvb.T0("paintChatActionBackground");
    }
}
