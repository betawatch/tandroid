// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class y49 extends Dialog {
    public final RectF E;
    public final i55 F;
    public final tm0 G;
    public Bitmap H;
    public vw5 I;
    public float J;
    public float K;
    public boolean L;
    public final lp3 M;
    public final RectF N;
    public final RectF O;
    public ValueAnimator P;
    public ValueAnimator Q;
    public float R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Runnable V;
    public final int[] W;
    public final e a;
    public final p19 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final w49 h;
    public final x49 n;
    public final w1d r;
    public final p3d s;
    public final k09 w;
    public final TextView x;
    public final Paint y;

    public y49(final e eVar, p19 p19Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        i55 i55Var = new i55();
        this.F = i55Var;
        this.I = vw5.e;
        this.M = new lp3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = p19Var;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = user != null && user.id == glc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !mj7.s1(eVar.getCurrentAccount()).n4.w0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        p19Var.getLocationOnScreen(new int[2]);
        rectF.set(p19Var.w);
        rectF.offset(r13[0], r13[1]);
        bm.T(getWindow());
        w49 w49Var = new w49(this, getContext());
        this.h = w49Var;
        x49 x49Var = new x49(this, getContext());
        this.n = x49Var;
        x49Var.setAlpha(0.0f);
        w49Var.addView(x49Var, j3f.c(-1.0f, -1));
        w49Var.setClipChildren(false);
        w49Var.setClipToPadding(false);
        w49Var.setOnClickListener(new qu8(this, (byte) 7));
        y78 y78Var = new y78((Object) this, (byte) 20);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(w49Var, y78Var);
        w1d w1dVar = new w1d(getContext());
        this.r = w1dVar;
        w1dVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = tlc.r(user);
        Locale locale = Locale.ROOT;
        w1dVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            w1dVar.setCardNumber(w1d.d(cardVar.address.toUpperCase(locale)));
        }
        w1dVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            w1dVar.P.c(q, false, true);
        }
        w1dVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: v49
            public final /* synthetic */ y49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                y49 y49Var = this.b;
                switch (b3) {
                    case 0:
                        if (!y49Var.S) {
                            if (!y49Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    k1d.Q0(y49Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !y49Var.c ? null : new va8((Object) y49Var, (Object) eVar2, (Object) cardVar2, (byte) 22), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                k1d.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), y49Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!y49Var.S) {
                            if (y49Var.e) {
                                y49Var.V = new i19(eVar2, (byte) 3);
                            } else if (y49Var.d) {
                                y49Var.V = new i19(eVar2, (byte) 4);
                            } else if (y49Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                y49Var.V = new s49(eVar2, cardVar2, (byte) 1);
                            }
                            y49Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        w1dVar.setOnClickListener(new f20(b));
        w1dVar.setAlpha(0.0f);
        w49Var.addView(w1dVar, j3f.c(-2.0f, -2));
        p3d p3dVar = new p3d(eVar, w1dVar, null, cardVar);
        this.s = p3dVar;
        w49Var.addView(p3dVar, j3f.c(-1.0f, -1));
        tm0 tm0Var = new tm0(i55Var, i55Var, i55Var);
        this.G = tm0Var;
        tm0Var.h = new itc(w49Var);
        tm0Var.i = w49Var;
        k09 k09Var = new k09(getContext());
        this.w = k09Var;
        rm0 c = tm0Var.c(k09Var, new km0(eyb.X5, eVar.getResourceProvider()), false);
        c.r(bm.M(8.0f));
        c.s(bm.M(22.0f));
        k09Var.setBackground(c);
        t9f.b(k09Var, 0.02f, 1.2f);
        o61 o61Var = new o61(eVar.getResourceProvider(), getContext(), true);
        o61Var.setUseWrapContent(true);
        o61Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        o61Var.setRoundRadius(19);
        CharSequence M0 = ii6.M0(z ? 2131742594 : z2 ? 2131742550 : 2131748997, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            ip2 ip2Var = new ip2(R.drawable.mini_gram_24, 0);
            ip2Var.c(bm.M(20.0f));
            ip2Var.y = -1;
            append.setSpan(ip2Var, 0, 1, 33);
            o61Var.i(append, false, true);
        } else {
            o61Var.i(M0, false, true);
        }
        o61Var.setStateListAnimator(null);
        k09Var.addView(o61Var, j3f.e(-2, -1, 17));
        k09Var.setContentDescription(M0);
        k09Var.setOnClickListener(new View.OnClickListener(this) { // from class: v49
            public final /* synthetic */ y49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                y49 y49Var = this.b;
                switch (b3) {
                    case 0:
                        if (!y49Var.S) {
                            if (!y49Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    k1d.Q0(y49Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !y49Var.c ? null : new va8((Object) y49Var, (Object) eVar2, (Object) cardVar2, (byte) 22), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                k1d.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), y49Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!y49Var.S) {
                            if (y49Var.e) {
                                y49Var.V = new i19(eVar2, (byte) 3);
                            } else if (y49Var.d) {
                                y49Var.V = new i19(eVar2, (byte) 4);
                            } else if (y49Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                y49Var.V = new s49(eVar2, cardVar2, (byte) 1);
                            }
                            y49Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        k09Var.setAlpha(0.0f);
        k09Var.setVisibility(c() ? 0 : 8);
        w49Var.addView(k09Var, j3f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(ii6.M0(2131742576, null));
        } else if (user != null) {
            String k = tlc.k(user, true);
            textView.setText(vm5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? ii6.a0(null, null, 2131742578, k) : ii6.a0(null, null, 2131742579, k, c.x(w1d.e(cardVar.balance).toString()).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        w49Var.addView(textView, j3f.e(-2, -2, 49));
    }

    public final void a(float f) {
        boolean z;
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (f != 1.0f) {
            z = false;
        } else {
            if (this.U) {
                return;
            }
            this.U = true;
            z = true;
        }
        this.L = z;
        w1d w1dVar = this.r;
        w1dVar.getClass();
        w1dVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new t49(this, (byte) 1));
        this.P.addListener(new v7(this, f, (byte) 5));
        this.P.start();
    }

    public final void b() {
        if (this.T) {
            return;
        }
        this.T = true;
        this.r.setLayerType(0, null);
        this.b.setEjectProgress(0.0f);
        super.dismiss();
        this.s.p();
        this.F.c(null);
        this.H = null;
        if (this.V == null || this.a.getParentActivity() == null) {
            return;
        }
        Runnable runnable = this.V;
        this.V = null;
        bm.f3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = eyb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            w49 w49Var = this.h;
            if (w49Var.getWidth() > 0 && w49Var.getHeight() > 0) {
                o = bm.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) w49Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) w49Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(eyb.p1(0.41f, o ? -1 : -16777216));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.T || this.S) {
            return;
        }
        this.S = true;
        ValueAnimator valueAnimator = this.Q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.w.setEnabled(false);
        if (!this.h.isAttachedToWindow() || this.J == 0.0f) {
            b();
        } else {
            a(0.0f);
        }
    }

    public final void e() {
        float f;
        float interpolation = f73.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float g = zu2.g(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = f73.h.getInterpolation(g);
        if (this.L) {
            double d = 6.614378f * g;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * g)));
        } else {
            f = interpolation2;
        }
        w1d w1dVar = this.r;
        float width = w1dVar.getWidth();
        float height = w1dVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float U1 = bm.U1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f2 = centerY - iArr[1];
        float f3 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float U12 = bm.U1(centerX, w1dVar.getLeft() + f4, f);
        float U13 = bm.U1((f3 * interpolation) + (f2 - (f3 / 2.0f)), w1dVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - U12;
        float f9 = f2 - U13;
        float f10 = (((sin * f9) + (cos * f8)) / U1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / U1) + f5;
        float U14 = bm.U1(f10, f4, interpolation2);
        float U15 = bm.U1(f11, f5, interpolation2);
        float f12 = U14 - f4;
        float f13 = U15 - f5;
        w1dVar.setPivotX(U14);
        w1dVar.setPivotY(U15);
        w1dVar.setScaleX(U1);
        w1dVar.setScaleY(U1);
        w1dVar.setRotation(f7);
        w1dVar.setRotationX(35.0f * f6);
        w1dVar.setTranslationX((((cos * f12) - (sin * f13)) * U1) + ((U12 - w1dVar.getLeft()) - U14));
        w1dVar.setTranslationY(ds1.j(cos, f13, sin * f12, U1, (U13 - w1dVar.getTop()) - U15));
        w1dVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        w1dVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        k09 k09Var = this.w;
        k09Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-bm.M(8.0f)) * f14);
        k09Var.setTranslationY(bm.M(16.0f) * f14);
        k09Var.setScaleX(bm.U1(0.8f, 1.0f, interpolation2));
        k09Var.setScaleY(bm.U1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        w49 w49Var = this.h;
        setContentView(w49Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = sv7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        w49Var.setSystemUiVisibility(1792);
        bm.m3(w49Var, !eyb.I.o());
        bm.q3(window, !eyb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            k3a.d(new gr8(this, (byte) 7));
            super.show();
            WeakHashMap weakHashMap = trc.a;
            jrc.c(this.h);
        }
    }
}
