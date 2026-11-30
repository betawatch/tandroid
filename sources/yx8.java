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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class yx8 extends Dialog {
    public final RectF E;
    public final k05 F;
    public final ll0 G;
    public Bitmap H;
    public lr5 I;
    public float J;
    public float K;
    public boolean L;
    public final zm3 M;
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
    public final pu8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final wx8 h;
    public final xx8 n;
    public final auc r;
    public final tvc s;
    public final ot8 w;
    public final TextView x;
    public final Paint y;

    public yx8(final e eVar, pu8 pu8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), R.style.TransparentDialog);
        RectF rectF = new RectF();
        this.f = rectF;
        byte b = 3;
        this.y = new Paint(3);
        this.E = new RectF();
        k05 k05Var = new k05();
        this.F = k05Var;
        this.I = lr5.e;
        this.M = new zm3((byte) 7);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = pu8Var;
        final byte b2 = 1;
        boolean z = user != null && user.id == pdc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !ce7.s1(eVar.getCurrentAccount()).l4.v0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        pu8Var.getLocationOnScreen(new int[2]);
        rectF.set(pu8Var.w);
        rectF.offset(r13[0], r13[1]);
        gl.T(getWindow());
        wx8 wx8Var = new wx8(this, getContext());
        this.h = wx8Var;
        xx8 xx8Var = new xx8(this, getContext());
        this.n = xx8Var;
        xx8Var.setAlpha(0.0f);
        wx8Var.addView(xx8Var, que.c(-1.0f, -1));
        wx8Var.setClipChildren(false);
        wx8Var.setClipToPadding(false);
        wx8Var.setOnClickListener(new up8(this, b));
        t08 t08Var = new t08((Object) this, (byte) 21);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(wx8Var, t08Var);
        auc aucVar = new auc(getContext());
        this.r = aucVar;
        aucVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = cec.r(user);
        Locale locale = Locale.ROOT;
        aucVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            aucVar.setCardNumber(auc.d(cardVar.address.toUpperCase(locale)));
        }
        aucVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.C(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            aucVar.P.c(q, false, true);
        }
        aucVar.setCardOnClickListener(new View.OnClickListener(this) { // from class: vx8
            public final /* synthetic */ yx8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                yx8 yx8Var = this.b;
                switch (b3) {
                    case 0:
                        if (!yx8Var.S) {
                            if (!yx8Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    otc.L0(yx8Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !yx8Var.c ? null : new a88((Object) yx8Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                otc.K0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), yx8Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!yx8Var.S) {
                            if (yx8Var.e) {
                                yx8Var.V = new ju8(eVar2, (byte) 22);
                            } else if (yx8Var.d) {
                                yx8Var.V = new ju8(eVar2, (byte) 23);
                            } else if (yx8Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                yx8Var.V = new sx8(eVar2, cardVar2, (byte) 1);
                            }
                            yx8Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        aucVar.setOnClickListener(new x00(b2));
        aucVar.setAlpha(0.0f);
        wx8Var.addView(aucVar, que.c(-2.0f, -2));
        tvc tvcVar = new tvc(eVar, aucVar, null, cardVar);
        this.s = tvcVar;
        wx8Var.addView(tvcVar, que.c(-1.0f, -1));
        ll0 ll0Var = new ll0(k05Var, k05Var, k05Var);
        this.G = ll0Var;
        ll0Var.h = new plc(wx8Var);
        ll0Var.i = wx8Var;
        ot8 ot8Var = new ot8(getContext());
        this.w = ot8Var;
        jl0 c = ll0Var.c(ot8Var, new cl0(pqb.d6, eVar.getResourceProvider()), false);
        c.r(gl.M(8.0f));
        c.s(gl.M(22.0f));
        ot8Var.setBackground(c);
        g1f.b(ot8Var, 0.02f, 1.2f);
        d51 d51Var = new d51(eVar.getResourceProvider(), getContext(), true);
        d51Var.setUseWrapContent(true);
        d51Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        d51Var.setRoundRadius(19);
        CharSequence M0 = sc6.M0(z ? 2131742684 : z2 ? 2131742640 : 2131749022, null);
        if (z2) {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            fn2 fn2Var = new fn2(R.drawable.mini_gram_24, 0);
            fn2Var.c(gl.M(20.0f));
            fn2Var.y = -1;
            append.setSpan(fn2Var, 0, 1, 33);
            d51Var.i(append, false, true);
        } else {
            d51Var.i(M0, false, true);
        }
        d51Var.setStateListAnimator(null);
        ot8Var.addView(d51Var, que.e(-2, -1, 17));
        ot8Var.setContentDescription(M0);
        ot8Var.setOnClickListener(new View.OnClickListener(this) { // from class: vx8
            public final /* synthetic */ yx8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                yx8 yx8Var = this.b;
                switch (b3) {
                    case 0:
                        if (!yx8Var.S) {
                            if (!yx8Var.e) {
                                if (!TextUtils.isEmpty(cardVar2.address)) {
                                    otc.L0(yx8Var.getContext(), eVar2.getCurrentAccount(), cardVar2.address, false, !yx8Var.c ? null : new a88((Object) yx8Var, (Object) eVar2, (Object) cardVar2, (byte) 18), eVar2.getResourceProvider());
                                    break;
                                }
                            } else {
                                otc.K0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), yx8Var.getContext());
                                break;
                            }
                        }
                        break;
                    default:
                        if (!yx8Var.S) {
                            if (yx8Var.e) {
                                yx8Var.V = new ju8(eVar2, (byte) 22);
                            } else if (yx8Var.d) {
                                yx8Var.V = new ju8(eVar2, (byte) 23);
                            } else if (yx8Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                yx8Var.V = new sx8(eVar2, cardVar2, (byte) 1);
                            }
                            yx8Var.dismiss();
                            break;
                        }
                        break;
                }
            }
        });
        ot8Var.setAlpha(0.0f);
        ot8Var.setVisibility(c() ? 0 : 8);
        wx8Var.addView(ot8Var, que.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(sc6.M0(2131742666, null));
        } else if (user != null) {
            String k = cec.k(user, true);
            textView.setText(jh5.b(new BigDecimal(c.t(cardVar.balance, false)).signum() == 0 ? sc6.a0(null, null, 2131742668, k) : sc6.a0(null, null, 2131742669, k, c.p("Grams", auc.e(cardVar.balance).toString(), 2131749253).toString().replace(' ', (char) 160)), textView.getPaint()));
        }
        textView.setVisibility(user == null ? (byte) 8 : (byte) 0);
        wx8Var.addView(textView, que.e(-2, -2, 49));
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
        auc aucVar = this.r;
        aucVar.getClass();
        aucVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        ofFloat.setDuration(f == 1.0f ? 650L : 380L);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new tx8(this, (byte) 1));
        this.P.addListener(new t7(this, f, (byte) 5));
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
        this.F.a(null);
        this.H = null;
        if (this.V == null || this.a.getParentActivity() == null) {
            return;
        }
        Runnable runnable = this.V;
        this.V = null;
        gl.d3(runnable);
    }

    public final boolean c() {
        return this.c || this.d || this.e;
    }

    public final void d() {
        boolean o = pqb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            wx8 wx8Var = this.h;
            if (wx8Var.getWidth() > 0 && wx8Var.getHeight() > 0) {
                o = gl.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) wx8Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) wx8Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        textView.setTextColor(pqb.p1(0.41f, o ? -1 : -16777216));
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
        float interpolation = t43.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = t43.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        auc aucVar = this.r;
        float width = aucVar.getWidth();
        float height = aucVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float S1 = gl.S1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f2 = centerY - iArr[1];
        float f3 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f4 = width / 2.0f;
        float f5 = height / 2.0f;
        float S12 = gl.S1(centerX, aucVar.getLeft() + f4, f);
        float S13 = gl.S1((f3 * interpolation) + (f2 - (f3 / 2.0f)), aucVar.getTop() + f5, f);
        float f6 = 1.0f - f;
        float f7 = (-90.0f) * f6;
        double d2 = f7;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f8 = centerX - S12;
        float f9 = f2 - S13;
        float f10 = (((sin * f9) + (cos * f8)) / S1) + f4;
        float f11 = (((cos * f9) + ((-sin) * f8)) / S1) + f5;
        float S14 = gl.S1(f10, f4, interpolation2);
        float S15 = gl.S1(f11, f5, interpolation2);
        float f12 = S14 - f4;
        float f13 = S15 - f5;
        aucVar.setPivotX(S14);
        aucVar.setPivotY(S15);
        aucVar.setScaleX(S1);
        aucVar.setScaleY(S1);
        aucVar.setRotation(f7);
        aucVar.setRotationX(35.0f * f6);
        aucVar.setTranslationX((((cos * f12) - (sin * f13)) * S1) + ((S12 - aucVar.getLeft()) - S14));
        aucVar.setTranslationY(dp1.g(cos, f13, sin * f12, S1, (S13 - aucVar.getTop()) - S15));
        aucVar.setAlpha(this.J > 0.0f ? 1.0f : 0.0f);
        aucVar.setUseGyroscope(this.R * interpolation2);
        float f14 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f2 * f14);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        ot8 ot8Var = this.w;
        ot8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-gl.M(8.0f)) * f14);
        ot8Var.setTranslationY(gl.M(16.0f) * f14);
        ot8Var.setScaleX(gl.S1(0.8f, 1.0f, interpolation2));
        ot8Var.setScaleY(gl.S1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        wx8 wx8Var = this.h;
        setContentView(wx8Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = ep7.D1;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        wx8Var.setSystemUiVisibility(1792);
        gl.k3(wx8Var, !pqb.I.o());
        gl.o3(window, !pqb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (gl.L1(getContext())) {
            ww9.d(new jl8(this, (byte) 5));
            super.show();
            WeakHashMap weakHashMap = zjc.a;
            pjc.c(this.h);
        }
    }
}
