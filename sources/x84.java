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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class x84 extends FrameLayout implements hrd, ag4 {
    public ValueAnimator H;
    public g24 I;
    public boolean J;
    public final /* synthetic */ j94 K;
    public final bp0 a;
    public final byte b;
    public final bea c;
    public final v84 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final w84 r;
    public final pga s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public x84(j94 j94Var, Context context, int i) {
        super(context);
        v84 v84Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.K = j94Var;
        this.a = new bp0(0, this, d93.g, 200L, false);
        final byte b = 0;
        this.y = false;
        psd psdVar = qsd.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = ord.wf;
        krd krdVar = j94Var.d2;
        boolean z = j94Var.l2;
        qsd.h(i3, krdVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, an.i1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (j94Var.y0) {
            qsd.h(ord.tf, krdVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, j94Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(ord.Z(an.M(18.0f), z ? j94Var.t(0.06f) : j94Var.x(ord.uf)));
        frameLayout.setClipToOutline(true);
        float M = an.M(18.0f);
        sk skVar = joe.a;
        frameLayout.setOutlineProvider(new hoe(0, M));
        if (i == 2) {
            addView(frameLayout, tzg.d(-1, 36.0f, e38.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, tzg.d(-1, 36.0f, e38.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        pga pgaVar = new pga((byte) 14, context, (Object) this);
        this.s = pgaVar;
        frameLayout.addView(pgaVar, tzg.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        bea beaVar = new bea();
        this.c = beaVar;
        beaVar.c(0, false, false);
        beaVar.a(z ? j94Var.t(0.4f) : j94Var.x(ord.vf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(beaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: t84
            public final /* synthetic */ x84 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                x84 x84Var = this.b;
                switch (b2) {
                    case 0:
                        w84 w84Var = x84Var.r;
                        v84 v84Var2 = x84Var.d;
                        if (x84Var.c.k == 1) {
                            v84Var2.setText("");
                            x84Var.b(null, false);
                            if (w84Var != null) {
                                w84Var.P1();
                                w84Var.R1(null);
                                w84Var.S1(true, true);
                            }
                            x84Var.f(false);
                            v84Var2.clearAnimation();
                            v84Var2.animate().translationX(0.0f).setInterpolator(d93.h).start();
                            x84Var.c(false);
                            break;
                        }
                        break;
                    default:
                        v84 v84Var3 = x84Var.d;
                        v84Var3.setText("");
                        x84Var.b(null, false);
                        w84 w84Var2 = x84Var.r;
                        if (w84Var2 != null) {
                            w84Var2.P1();
                            w84Var2.R1(null);
                            w84Var2.S1(true, true);
                        }
                        x84Var.f(false);
                        v84Var3.clearAnimation();
                        v84Var3.animate().translationX(0.0f).setInterpolator(d93.h).start();
                        x84Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, tzg.e(36, 36, 51));
        v84 v84Var2 = new v84(this, context, i);
        this.d = v84Var2;
        v84Var2.setTextSize(1, 16.0f);
        v84Var2.setHintTextColor(z ? j94Var.t(0.45f) : j94Var.x(ord.vf));
        v84Var2.setTextColor(z ? j94Var.t(0.8f) : j94Var.x(ord.A6));
        v84Var2.setBackgroundDrawable(null);
        v84Var2.setPadding(0, 0, 0, 0);
        v84Var2.setMaxLines(1);
        v84Var2.setLines(1);
        v84Var2.setSingleLine(true);
        v84Var2.setImeOptions(268435459);
        v84Var2.setHint(qo6.M0(2131745398, null));
        qsd.l(v84Var2, 30, ord.vi, krdVar);
        v84Var2.setCursorSize(an.M(20.0f));
        v84Var2.setCursorWidth(1.5f);
        v84Var2.setTranslationY(an.M(-2.0f));
        pgaVar.addView(v84Var2, tzg.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        v84Var2.addTextChangedListener(new d7(this, (byte) 21));
        if (j94Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = w50.e(context, R.drawable.gradient_right);
            msd p = qsd.p(ord.tf, ord.uf);
            v84Var = v84Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            qsd.k(this, e, p.a, p.b, 4, 0.0f, krdVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            pgaVar.addView(view3, tzg.e(18, -1, 3));
        } else {
            v84Var = v84Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i4 = ord.c6;
        final byte b2 = 1;
        e4a d0 = ord.d0(ord.u0(i4, krdVar), 1, an.M(15.0f));
        msd M2 = qsd.M(i4);
        imageView2.setBackground(d0);
        qsd.j(imageView2, d0, null, M2, krdVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: t84
            public final /* synthetic */ x84 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                x84 x84Var = this.b;
                switch (b22) {
                    case 0:
                        w84 w84Var = x84Var.r;
                        v84 v84Var22 = x84Var.d;
                        if (x84Var.c.k == 1) {
                            v84Var22.setText("");
                            x84Var.b(null, false);
                            if (w84Var != null) {
                                w84Var.P1();
                                w84Var.R1(null);
                                w84Var.S1(true, true);
                            }
                            x84Var.f(false);
                            v84Var22.clearAnimation();
                            v84Var22.animate().translationX(0.0f).setInterpolator(d93.h).start();
                            x84Var.c(false);
                            break;
                        }
                        break;
                    default:
                        v84 v84Var3 = x84Var.d;
                        v84Var3.setText("");
                        x84Var.b(null, false);
                        w84 w84Var2 = x84Var.r;
                        if (w84Var2 != null) {
                            w84Var2.P1();
                            w84Var2.R1(null);
                            w84Var2.S1(true, true);
                        }
                        x84Var.f(false);
                        v84Var3.clearAnimation();
                        v84Var3.animate().translationX(0.0f).setInterpolator(d93.h).start();
                        x84Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, tzg.e(36, 36, 53));
        if (i != 1 || (j94Var.g2 && mfe.h(mfe.w0).p())) {
            w84 w84Var = new w84(this, context, i == 0 ? i2 : 0, j94Var.d2, i);
            this.r = w84Var;
            w84Var.H3 = z;
            w84Var.setDontOccupyWidth(an.M(f) + ((int) v84Var.getPaint().measureText(((Object) v84Var.getHint()) + "")));
            if (j94Var.y0) {
                qsd.i(w84Var, qsd.p(ord.tf, ord.uf), krdVar);
            }
            final byte b3 = 0;
            w84Var.setOnScrollIntoOccupiedWidth(new qhe(this) { // from class: u84
                public final /* synthetic */ x84 b;

                {
                    this.b = this;
                }

                @Override // qhe
                public final void a(Object obj) {
                    byte b4 = b3;
                    x84 x84Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            x84Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            x84Var.c(num.intValue() > 0);
                            x84Var.g(false);
                            break;
                        default:
                            ylb ylbVar = (ylb) obj;
                            j94 j94Var2 = x84Var.K;
                            w84 w84Var2 = x84Var.r;
                            if (ylbVar != null) {
                                if (w84Var2.getSelectedCategory() != ylbVar) {
                                    x84Var.b(ylbVar.a, false);
                                    w84Var2.R1(ylbVar);
                                    break;
                                } else {
                                    x84Var.b(null, false);
                                    w84Var2.R1(null);
                                    break;
                                }
                            } else {
                                x84Var.c(false);
                                w84Var2.R1(null);
                                j94Var2.s0.d.setText("");
                                j94Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            w84Var.setOnTouchListener(new f84(this, b4));
            w84Var.setOnCategoryClick(new qhe(this) { // from class: u84
                public final /* synthetic */ x84 b;

                {
                    this.b = this;
                }

                @Override // qhe
                public final void a(Object obj) {
                    byte b42 = b4;
                    x84 x84Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            x84Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            x84Var.c(num.intValue() > 0);
                            x84Var.g(false);
                            break;
                        default:
                            ylb ylbVar = (ylb) obj;
                            j94 j94Var2 = x84Var.K;
                            w84 w84Var2 = x84Var.r;
                            if (ylbVar != null) {
                                if (w84Var2.getSelectedCategory() != ylbVar) {
                                    x84Var.b(ylbVar.a, false);
                                    w84Var2.R1(ylbVar);
                                    break;
                                } else {
                                    x84Var.b(null, false);
                                    w84Var2.R1(null);
                                    break;
                                }
                            } else {
                                x84Var.c(false);
                                w84Var2.R1(null);
                                j94Var2.s0.d.setText("");
                                j94Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(w84Var, tzg.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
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
        j94 j94Var = this.K;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                j94Var.W.E(str, z);
                return;
            } else {
                if (b == 2) {
                    j94Var.n0.G(str, z);
                    return;
                }
                return;
            }
        }
        e94 e94Var = j94Var.D0;
        d94 d94Var = e94Var.S;
        j94 j94Var2 = e94Var.U;
        w64 w64Var = j94Var2.K0;
        t64 t64Var = j94Var2.H0;
        if (e94Var.P != 0) {
            ConnectionsManager.getInstance(j94Var2.g1).cancelRequest(e94Var.P, true);
            e94Var.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            e94Var.R = null;
            e94Var.I.clear();
            e94Var.L.clear();
            e94Var.O = new ArrayList();
            to9 adapter = t64Var.getAdapter();
            b94 b94Var = j94Var2.C0;
            if (adapter != b94Var) {
                t64Var.setAdapter(b94Var);
            }
            e94Var.d = 0L;
            j94Var2.a.a(false, true);
            e94Var.f();
            w64Var.d(false);
        } else {
            e94Var.R = str.toLowerCase();
            w64Var.d(true);
        }
        an.r(d94Var);
        an.i3(d94Var, 300L);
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
        ofFloat.addUpdateListener(new vu1(this, (byte) 29));
        this.H.setDuration(120L);
        this.H.setInterpolator(d93.h);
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
        g24 g24Var = this.I;
        if (!z) {
            if (g24Var != null) {
                an.r(g24Var);
                this.I = null;
            }
            an.U3(this.h, false, true);
            return;
        }
        if (g24Var == null) {
            g24 g24Var2 = new g24((Object) this, (byte) 11);
            this.I = g24Var2;
            an.i3(g24Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.J;
        v84 v84Var = this.d;
        w84 w84Var = this.r;
        if (!z2 || ((v84Var.length() == 0 && (w84Var == null || w84Var.getSelectedCategory() == null)) || z)) {
            this.c.b((v84Var.length() > 0 || (w84Var != null && w84Var.z3 > 0.5f && (w84Var.u3 || w84Var.getSelectedCategory() != null))) ? 1 : 0);
            this.J = false;
        }
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.x(ord.vi));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
