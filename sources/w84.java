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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class w84 extends FrameLayout implements ypd, zf4 {
    public ValueAnimator H;
    public f24 I;
    public boolean J;
    public final /* synthetic */ i94 K;
    public final bp0 a;
    public final byte b;
    public final cda c;
    public final u84 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final v84 r;
    public final qfa s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w84(i94 i94Var, Context context, int i) {
        super(context);
        u84 u84Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.K = i94Var;
        this.a = new bp0(0, this, c93.g, 200L, false);
        final byte b = 0;
        this.y = false;
        grd grdVar = hrd.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = fqd.wf;
        bqd bqdVar = i94Var.d2;
        boolean z = i94Var.l2;
        hrd.h(i3, bqdVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, an.i1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (i94Var.y0) {
            hrd.h(fqd.tf, bqdVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, i94Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(fqd.Z(an.M(18.0f), z ? i94Var.t(0.06f) : i94Var.x(fqd.uf)));
        frameLayout.setClipToOutline(true);
        float M = an.M(18.0f);
        sk skVar = ume.a;
        frameLayout.setOutlineProvider(new sme(0, M));
        if (i == 2) {
            addView(frameLayout, hyg.d(-1, 36.0f, q28.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, hyg.d(-1, 36.0f, q28.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        qfa qfaVar = new qfa((byte) 14, context, (Object) this);
        this.s = qfaVar;
        frameLayout.addView(qfaVar, hyg.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        cda cdaVar = new cda();
        this.c = cdaVar;
        cdaVar.c(0, false, false);
        cdaVar.a(z ? i94Var.t(0.4f) : i94Var.x(fqd.vf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(cdaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: s84
            public final /* synthetic */ w84 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                w84 w84Var = this.b;
                switch (b2) {
                    case 0:
                        v84 v84Var = w84Var.r;
                        u84 u84Var2 = w84Var.d;
                        if (w84Var.c.k == 1) {
                            u84Var2.setText("");
                            w84Var.b(null, false);
                            if (v84Var != null) {
                                v84Var.P1();
                                v84Var.R1(null);
                                v84Var.S1(true, true);
                            }
                            w84Var.f(false);
                            u84Var2.clearAnimation();
                            u84Var2.animate().translationX(0.0f).setInterpolator(c93.h).start();
                            w84Var.c(false);
                            break;
                        }
                        break;
                    default:
                        u84 u84Var3 = w84Var.d;
                        u84Var3.setText("");
                        w84Var.b(null, false);
                        v84 v84Var2 = w84Var.r;
                        if (v84Var2 != null) {
                            v84Var2.P1();
                            v84Var2.R1(null);
                            v84Var2.S1(true, true);
                        }
                        w84Var.f(false);
                        u84Var3.clearAnimation();
                        u84Var3.animate().translationX(0.0f).setInterpolator(c93.h).start();
                        w84Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, hyg.e(36, 36, 51));
        u84 u84Var2 = new u84(this, context, i);
        this.d = u84Var2;
        u84Var2.setTextSize(1, 16.0f);
        u84Var2.setHintTextColor(z ? i94Var.t(0.45f) : i94Var.x(fqd.vf));
        u84Var2.setTextColor(z ? i94Var.t(0.8f) : i94Var.x(fqd.A6));
        u84Var2.setBackgroundDrawable(null);
        u84Var2.setPadding(0, 0, 0, 0);
        u84Var2.setMaxLines(1);
        u84Var2.setLines(1);
        u84Var2.setSingleLine(true);
        u84Var2.setImeOptions(268435459);
        u84Var2.setHint(oo6.M0(2131745398, null));
        hrd.l(u84Var2, 30, fqd.vi, bqdVar);
        u84Var2.setCursorSize(an.M(20.0f));
        u84Var2.setCursorWidth(1.5f);
        u84Var2.setTranslationY(an.M(-2.0f));
        qfaVar.addView(u84Var2, hyg.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        u84Var2.addTextChangedListener(new d7(this, (byte) 21));
        if (i94Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = w50.e(context, R.drawable.gradient_right);
            drd p = hrd.p(fqd.tf, fqd.uf);
            u84Var = u84Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            hrd.k(this, e, p.a, p.b, 4, 0.0f, bqdVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            qfaVar.addView(view3, hyg.e(18, -1, 3));
        } else {
            u84Var = u84Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i4 = fqd.c6;
        final byte b2 = 1;
        f3a d0 = fqd.d0(fqd.u0(i4, bqdVar), 1, an.M(15.0f));
        drd M2 = hrd.M(i4);
        imageView2.setBackground(d0);
        hrd.j(imageView2, d0, null, M2, bqdVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: s84
            public final /* synthetic */ w84 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                w84 w84Var = this.b;
                switch (b22) {
                    case 0:
                        v84 v84Var = w84Var.r;
                        u84 u84Var22 = w84Var.d;
                        if (w84Var.c.k == 1) {
                            u84Var22.setText("");
                            w84Var.b(null, false);
                            if (v84Var != null) {
                                v84Var.P1();
                                v84Var.R1(null);
                                v84Var.S1(true, true);
                            }
                            w84Var.f(false);
                            u84Var22.clearAnimation();
                            u84Var22.animate().translationX(0.0f).setInterpolator(c93.h).start();
                            w84Var.c(false);
                            break;
                        }
                        break;
                    default:
                        u84 u84Var3 = w84Var.d;
                        u84Var3.setText("");
                        w84Var.b(null, false);
                        v84 v84Var2 = w84Var.r;
                        if (v84Var2 != null) {
                            v84Var2.P1();
                            v84Var2.R1(null);
                            v84Var2.S1(true, true);
                        }
                        w84Var.f(false);
                        u84Var3.clearAnimation();
                        u84Var3.animate().translationX(0.0f).setInterpolator(c93.h).start();
                        w84Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, hyg.e(36, 36, 53));
        if (i != 1 || (i94Var.g2 && aee.h(aee.w0).p())) {
            v84 v84Var = new v84(this, context, i == 0 ? i2 : 0, i94Var.d2, i);
            this.r = v84Var;
            v84Var.H3 = z;
            v84Var.setDontOccupyWidth(an.M(f) + ((int) u84Var.getPaint().measureText(((Object) u84Var.getHint()) + "")));
            if (i94Var.y0) {
                hrd.i(v84Var, hrd.p(fqd.tf, fqd.uf), bqdVar);
            }
            final byte b3 = 0;
            v84Var.setOnScrollIntoOccupiedWidth(new ege(this) { // from class: t84
                public final /* synthetic */ w84 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b4 = b3;
                    w84 w84Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            w84Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            w84Var.c(num.intValue() > 0);
                            w84Var.g(false);
                            break;
                        default:
                            zkb zkbVar = (zkb) obj;
                            i94 i94Var2 = w84Var.K;
                            v84 v84Var2 = w84Var.r;
                            if (zkbVar != null) {
                                if (v84Var2.getSelectedCategory() != zkbVar) {
                                    w84Var.b(zkbVar.a, false);
                                    v84Var2.R1(zkbVar);
                                    break;
                                } else {
                                    w84Var.b(null, false);
                                    v84Var2.R1(null);
                                    break;
                                }
                            } else {
                                w84Var.c(false);
                                v84Var2.R1(null);
                                i94Var2.s0.d.setText("");
                                i94Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            v84Var.setOnTouchListener(new e84(this, b4));
            v84Var.setOnCategoryClick(new ege(this) { // from class: t84
                public final /* synthetic */ w84 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b42 = b4;
                    w84 w84Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            w84Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            w84Var.c(num.intValue() > 0);
                            w84Var.g(false);
                            break;
                        default:
                            zkb zkbVar = (zkb) obj;
                            i94 i94Var2 = w84Var.K;
                            v84 v84Var2 = w84Var.r;
                            if (zkbVar != null) {
                                if (v84Var2.getSelectedCategory() != zkbVar) {
                                    w84Var.b(zkbVar.a, false);
                                    v84Var2.R1(zkbVar);
                                    break;
                                } else {
                                    w84Var.b(null, false);
                                    v84Var2.R1(null);
                                    break;
                                }
                            } else {
                                w84Var.c(false);
                                v84Var2.R1(null);
                                i94Var2.s0.d.setText("");
                                i94Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(v84Var, hyg.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    public final void a() {
        an.x1(this.d);
    }

    public final void b(String str, boolean z) {
        i94 i94Var = this.K;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                i94Var.W.E(str, z);
                return;
            } else {
                if (b == 2) {
                    i94Var.n0.G(str, z);
                    return;
                }
                return;
            }
        }
        d94 d94Var = i94Var.D0;
        c94 c94Var = d94Var.S;
        i94 i94Var2 = d94Var.U;
        v64 v64Var = i94Var2.K0;
        s64 s64Var = i94Var2.H0;
        if (d94Var.P != 0) {
            ConnectionsManager.getInstance(i94Var2.g1).cancelRequest(d94Var.P, true);
            d94Var.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            d94Var.R = null;
            d94Var.I.clear();
            d94Var.L.clear();
            d94Var.O = new ArrayList();
            un9 adapter = s64Var.getAdapter();
            a94 a94Var = i94Var2.C0;
            if (adapter != a94Var) {
                s64Var.setAdapter(a94Var);
            }
            d94Var.d = 0L;
            i94Var2.a.a(false, true);
            d94Var.f();
            v64Var.d(false);
        } else {
            d94Var.R = str.toLowerCase();
            v64Var.d(true);
        }
        an.r(c94Var);
        an.i3(c94Var, 300L);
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
        ofFloat.addUpdateListener(new uu1(this, (byte) 29));
        this.H.setDuration(120L);
        this.H.setInterpolator(c93.h);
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
        f24 f24Var = this.I;
        if (!z) {
            if (f24Var != null) {
                an.r(f24Var);
                this.I = null;
            }
            an.U3(this.h, false, true);
            return;
        }
        if (f24Var == null) {
            f24 f24Var2 = new f24((Object) this, (byte) 11);
            this.I = f24Var2;
            an.i3(f24Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.J;
        u84 u84Var = this.d;
        v84 v84Var = this.r;
        if (!z2 || ((u84Var.length() == 0 && (v84Var == null || v84Var.getSelectedCategory() == null)) || z)) {
            this.c.b((u84Var.length() > 0 || (v84Var != null && v84Var.z3 > 0.5f && (v84Var.u3 || v84Var.getSelectedCategory() != null))) ? 1 : 0);
            this.J = false;
        }
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.x(fqd.vi));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
