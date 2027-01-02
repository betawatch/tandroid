// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yz3 extends FrameLayout implements xue, s84 {
    public ValueAnimator H;
    public mw3 I;
    public boolean J;
    public final /* synthetic */ d24 K;
    public final /* synthetic */ byte L;
    public final /* synthetic */ d24 M;
    public final wn0 a;
    public final byte b;
    public final uv9 c;
    public final r14 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final s14 r;
    public final ey9 s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public yz3(d24 d24Var, Context context, int i) {
        super(context);
        r14 r14Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.K = d24Var;
        this.a = new wn0(0, this, q33.g, 200L, false);
        final byte b = 0;
        this.y = false;
        ewe eweVar = fwe.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = eve.wf;
        ave aveVar = d24Var.d2;
        boolean z = d24Var.l2;
        fwe.h(i3, aveVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, pm.i1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (d24Var.y0) {
            fwe.h(eve.tf, aveVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, d24Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(eve.Z(pm.M(18.0f), z ? d24Var.t(0.06f) : d24Var.x(eve.uf)));
        frameLayout.setClipToOutline(true);
        float M = pm.M(18.0f);
        jk jkVar = xqf.a;
        frameLayout.setOutlineProvider(new vqf(0, M));
        if (i == 2) {
            addView(frameLayout, f2i.d(-1, 36.0f, jq7.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, f2i.d(-1, 36.0f, jq7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        ey9 ey9Var = new ey9((byte) 15, context, (Object) this);
        this.s = ey9Var;
        frameLayout.addView(ey9Var, f2i.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        uv9 uv9Var = new uv9();
        this.c = uv9Var;
        uv9Var.c(0, false, false);
        uv9Var.a(z ? d24Var.t(0.4f) : d24Var.x(eve.vf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(uv9Var);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: p14
            public final /* synthetic */ yz3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                yz3 yz3Var = this.b;
                switch (b2) {
                    case 0:
                        s14 s14Var = yz3Var.r;
                        r14 r14Var2 = yz3Var.d;
                        if (yz3Var.c.k == 1) {
                            r14Var2.setText("");
                            yz3Var.b(null, false);
                            if (s14Var != null) {
                                s14Var.P1();
                                s14Var.R1(null);
                                s14Var.S1(true, true);
                            }
                            yz3Var.f(false);
                            r14Var2.clearAnimation();
                            r14Var2.animate().translationX(0.0f).setInterpolator(q33.h).start();
                            yz3Var.c(false);
                            break;
                        }
                        break;
                    default:
                        r14 r14Var3 = yz3Var.d;
                        r14Var3.setText("");
                        yz3Var.b(null, false);
                        s14 s14Var2 = yz3Var.r;
                        if (s14Var2 != null) {
                            s14Var2.P1();
                            s14Var2.R1(null);
                            s14Var2.S1(true, true);
                        }
                        yz3Var.f(false);
                        r14Var3.clearAnimation();
                        r14Var3.animate().translationX(0.0f).setInterpolator(q33.h).start();
                        yz3Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, f2i.e(36, 36, 51));
        r14 r14Var2 = new r14(this, context, i);
        this.d = r14Var2;
        r14Var2.setTextSize(1, 16.0f);
        r14Var2.setHintTextColor(z ? d24Var.t(0.45f) : d24Var.x(eve.vf));
        r14Var2.setTextColor(z ? d24Var.t(0.8f) : d24Var.x(eve.A6));
        r14Var2.setBackgroundDrawable(null);
        r14Var2.setPadding(0, 0, 0, 0);
        r14Var2.setMaxLines(1);
        r14Var2.setLines(1);
        r14Var2.setSingleLine(true);
        r14Var2.setImeOptions(268435459);
        r14Var2.setHint(md6.M0(2131745365, null));
        fwe.l(r14Var2, 30, eve.vi, aveVar);
        r14Var2.setCursorSize(pm.M(20.0f));
        r14Var2.setCursorWidth(1.5f);
        r14Var2.setTranslationY(pm.M(-2.0f));
        ey9Var.addView(r14Var2, f2i.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        r14Var2.addTextChangedListener(new u(this, (byte) 26));
        if (d24Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = b50.e(context, R.drawable.gradient_right);
            bwe p = fwe.p(eve.tf, eve.uf);
            r14Var = r14Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            fwe.k(this, e, p.a, p.b, 4, 0.0f, aveVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            ey9Var.addView(view3, f2i.e(18, -1, 3));
        } else {
            r14Var = r14Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i4 = eve.c6;
        final byte b2 = 1;
        km9 d0 = eve.d0(eve.u0(i4, aveVar), 1, pm.M(15.0f));
        bwe M2 = fwe.M(i4);
        imageView2.setBackground(d0);
        fwe.j(imageView2, d0, null, M2, aveVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: p14
            public final /* synthetic */ yz3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                yz3 yz3Var = this.b;
                switch (b22) {
                    case 0:
                        s14 s14Var = yz3Var.r;
                        r14 r14Var22 = yz3Var.d;
                        if (yz3Var.c.k == 1) {
                            r14Var22.setText("");
                            yz3Var.b(null, false);
                            if (s14Var != null) {
                                s14Var.P1();
                                s14Var.R1(null);
                                s14Var.S1(true, true);
                            }
                            yz3Var.f(false);
                            r14Var22.clearAnimation();
                            r14Var22.animate().translationX(0.0f).setInterpolator(q33.h).start();
                            yz3Var.c(false);
                            break;
                        }
                        break;
                    default:
                        r14 r14Var3 = yz3Var.d;
                        r14Var3.setText("");
                        yz3Var.b(null, false);
                        s14 s14Var2 = yz3Var.r;
                        if (s14Var2 != null) {
                            s14Var2.P1();
                            s14Var2.R1(null);
                            s14Var2.S1(true, true);
                        }
                        yz3Var.f(false);
                        r14Var3.clearAnimation();
                        r14Var3.animate().translationX(0.0f).setInterpolator(q33.h).start();
                        yz3Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, f2i.e(36, 36, 53));
        if (i != 1 || (d24Var.g2 && yhf.h(yhf.w0).p())) {
            s14 s14Var = new s14(this, context, i == 0 ? i2 : 0, d24Var.d2, i);
            this.r = s14Var;
            s14Var.H3 = z;
            s14Var.setDontOccupyWidth(pm.M(f) + ((int) r14Var.getPaint().measureText(((Object) r14Var.getHint()) + "")));
            if (d24Var.y0) {
                fwe.i(s14Var, fwe.p(eve.tf, eve.uf), aveVar);
            }
            final byte b3 = 0;
            s14Var.setOnScrollIntoOccupiedWidth(new xjf(this) { // from class: q14
                public final /* synthetic */ yz3 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b4 = b3;
                    yz3 yz3Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            yz3Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            yz3Var.c(num.intValue() > 0);
                            yz3Var.g(false);
                            break;
                        default:
                            j0b j0bVar = (j0b) obj;
                            d24 d24Var2 = yz3Var.K;
                            s14 s14Var2 = yz3Var.r;
                            if (j0bVar != null) {
                                if (s14Var2.getSelectedCategory() != j0bVar) {
                                    yz3Var.b(j0bVar.a, false);
                                    s14Var2.R1(j0bVar);
                                    break;
                                } else {
                                    yz3Var.b(null, false);
                                    s14Var2.R1(null);
                                    break;
                                }
                            } else {
                                yz3Var.c(false);
                                s14Var2.R1(null);
                                d24Var2.s0.d.setText("");
                                d24Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            s14Var.setOnTouchListener(new f14(this, b4));
            s14Var.setOnCategoryClick(new xjf(this) { // from class: q14
                public final /* synthetic */ yz3 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b42 = b4;
                    yz3 yz3Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            yz3Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            yz3Var.c(num.intValue() > 0);
                            yz3Var.g(false);
                            break;
                        default:
                            j0b j0bVar = (j0b) obj;
                            d24 d24Var2 = yz3Var.K;
                            s14 s14Var2 = yz3Var.r;
                            if (j0bVar != null) {
                                if (s14Var2.getSelectedCategory() != j0bVar) {
                                    yz3Var.b(j0bVar.a, false);
                                    s14Var2.R1(j0bVar);
                                    break;
                                } else {
                                    yz3Var.b(null, false);
                                    s14Var2.R1(null);
                                    break;
                                }
                            } else {
                                yz3Var.c(false);
                                s14Var2.R1(null);
                                d24Var2.s0.d.setText("");
                                d24Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(s14Var, f2i.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    public final void a() {
        pm.x1(this.d);
    }

    public final void b(String str, boolean z) {
        d24 d24Var = this.K;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                d24Var.W.E(str, z);
                return;
            } else {
                if (b == 2) {
                    d24Var.n0.G(str, z);
                    return;
                }
                return;
            }
        }
        z14 z14Var = d24Var.D0;
        y14 y14Var = z14Var.S;
        d24 d24Var2 = z14Var.U;
        yz3 yz3Var = d24Var2.K0;
        a04 a04Var = d24Var2.H0;
        if (z14Var.P != 0) {
            ConnectionsManager.getInstance(d24Var2.g1).cancelRequest(z14Var.P, true);
            z14Var.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            z14Var.R = null;
            z14Var.I.clear();
            z14Var.L.clear();
            z14Var.O = new ArrayList();
            d89 adapter = a04Var.getAdapter();
            w14 w14Var = d24Var2.C0;
            if (adapter != w14Var) {
                a04Var.setAdapter(w14Var);
            }
            z14Var.d = 0L;
            d24Var2.a.a(false, true);
            z14Var.f();
            yz3Var.d(false);
        } else {
            z14Var.R = str.toLowerCase();
            yz3Var.d(true);
        }
        pm.r(y14Var);
        pm.i3(y14Var, 300L);
    }

    public final void c(boolean z) {
        if (z == this.y) {
            return;
        }
        this.y = z;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new ds1(this, (byte) 29));
        this.H.setDuration(120L);
        this.H.setInterpolator(q33.h);
        this.H.start();
    }

    public final void d(boolean z) {
        this.J = z;
        if (z) {
            this.c.b(2);
        } else {
            g(true);
        }
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void f(boolean z) {
        mw3 mw3Var = this.I;
        if (!z) {
            if (mw3Var != null) {
                pm.r(mw3Var);
                this.I = null;
            }
            pm.U3(this.h, false, true);
            return;
        }
        if (mw3Var == null) {
            mw3 mw3Var2 = new mw3((Object) this, (byte) 10);
            this.I = mw3Var2;
            pm.i3(mw3Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.J;
        r14 r14Var = this.d;
        s14 s14Var = this.r;
        if (!z2 || ((r14Var.length() == 0 && (s14Var == null || s14Var.getSelectedCategory() == null)) || z)) {
            this.c.b((r14Var.length() > 0 || (s14Var != null && s14Var.z3 > 0.5f && (s14Var.u3 || s14Var.getSelectedCategory() != null))) ? 1 : 0);
            this.J = false;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        byte b = this.L;
        d24 d24Var = this.M;
        switch (b) {
            case 0:
                if (f != getTranslationY()) {
                    super.setTranslationY(f);
                    d24Var.N.invalidate();
                    break;
                }
                break;
            case 1:
                if (getTranslationY() != f) {
                    super.setTranslationY(f);
                    d24Var.k0.invalidate();
                    break;
                }
                break;
            default:
                if (f != getTranslationY()) {
                    super.setTranslationY(f);
                    d24Var.B0.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.x(eve.vi));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yz3(d24 d24Var, Context context, byte b) {
        this(d24Var, context, 1);
        this.L = b;
        switch (b) {
            case 1:
                this.M = d24Var;
                this(d24Var, context, 2);
                break;
            case 2:
                this.M = d24Var;
                this(d24Var, context, 0);
                break;
            default:
                this.M = d24Var;
                break;
        }
    }
}
