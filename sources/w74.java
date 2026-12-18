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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class w74 extends FrameLayout implements c6c, df4 {
    public ValueAnimator H;
    public b24 I;
    public boolean J;
    public final /* synthetic */ i84 K;
    public final fo0 a;
    public final byte b;
    public final uca c;
    public final u74 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final v74 r;
    public final gfa s;
    public final View w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w74(i84 i84Var, Context context, int i) {
        super(context);
        u74 u74Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        this.K = i84Var;
        this.a = new fo0(0, this, i83.g, 200L, false);
        final byte b = 0;
        this.y = false;
        l7c l7cVar = m7c.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i3 = j6c.wf;
        f6c f6cVar = i84Var.d2;
        boolean z = i84Var.l2;
        m7c.h(i3, f6cVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, cm.h1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (i84Var.y0) {
            m7c.h(j6c.tf, f6cVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, i84Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setBackground(j6c.Y(cm.M(18.0f), z ? i84Var.t(0.06f) : i84Var.x(j6c.uf)));
        frameLayout.setClipToOutline(true);
        float M = cm.M(18.0f);
        tj tjVar = t2d.a;
        frameLayout.setOutlineProvider(new r2d(0, M));
        if (i == 2) {
            addView(frameLayout, zdf.d(-1, 36.0f, v18.D1, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, zdf.d(-1, 36.0f, v18.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        gfa gfaVar = new gfa((byte) 14, context, (Object) this);
        this.s = gfaVar;
        frameLayout.addView(gfaVar, zdf.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        uca ucaVar = new uca();
        this.c = ucaVar;
        ucaVar.c(0, false, false);
        ucaVar.a(z ? i84Var.t(0.4f) : i84Var.x(j6c.vf));
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(ucaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: s74
            public final /* synthetic */ w74 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                w74 w74Var = this.b;
                switch (b2) {
                    case 0:
                        v74 v74Var = w74Var.r;
                        u74 u74Var2 = w74Var.d;
                        if (w74Var.c.k == 1) {
                            u74Var2.setText("");
                            w74Var.b(null, false);
                            if (v74Var != null) {
                                v74Var.N1();
                                v74Var.P1(null);
                                v74Var.Q1(true, true);
                            }
                            w74Var.f(false);
                            u74Var2.clearAnimation();
                            u74Var2.animate().translationX(0.0f).setInterpolator(i83.h).start();
                            w74Var.c(false);
                            break;
                        }
                        break;
                    default:
                        u74 u74Var3 = w74Var.d;
                        u74Var3.setText("");
                        w74Var.b(null, false);
                        v74 v74Var2 = w74Var.r;
                        if (v74Var2 != null) {
                            v74Var2.N1();
                            v74Var2.P1(null);
                            v74Var2.Q1(true, true);
                        }
                        w74Var.f(false);
                        u74Var3.clearAnimation();
                        u74Var3.animate().translationX(0.0f).setInterpolator(i83.h).start();
                        w74Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView, zdf.e(36, 36, 51));
        u74 u74Var2 = new u74(this, context, i);
        this.d = u74Var2;
        u74Var2.setTextSize(1, 16.0f);
        u74Var2.setHintTextColor(z ? i84Var.t(0.45f) : i84Var.x(j6c.vf));
        u74Var2.setTextColor(z ? i84Var.t(0.8f) : i84Var.x(j6c.A6));
        u74Var2.setBackgroundDrawable(null);
        u74Var2.setPadding(0, 0, 0, 0);
        u74Var2.setMaxLines(1);
        u74Var2.setLines(1);
        u74Var2.setSingleLine(true);
        u74Var2.setImeOptions(268435459);
        u74Var2.setHint(on6.M0(2131745440, null));
        m7c.l(u74Var2, 30, j6c.vi, f6cVar);
        u74Var2.setCursorSize(cm.M(20.0f));
        u74Var2.setCursorWidth(1.5f);
        u74Var2.setTranslationY(cm.M(-2.0f));
        gfaVar.addView(u74Var2, zdf.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        u74Var2.addTextChangedListener(new d7(this, (byte) 20));
        if (i84Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = y40.e(context, R.drawable.gradient_right);
            i7c p = m7c.p(j6c.tf, j6c.uf);
            u74Var = u74Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            m7c.k(this, e, p.a, p.b, 4, 0.0f, f6cVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            gfaVar.addView(view3, zdf.e(18, -1, 3));
        } else {
            u74Var = u74Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i4 = j6c.c6;
        final byte b2 = 1;
        w2a c0 = j6c.c0(j6c.u0(i4, f6cVar), 1, cm.M(15.0f));
        i7c M2 = m7c.M(i4);
        imageView2.setBackground(c0);
        m7c.j(imageView2, c0, null, M2, f6cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: s74
            public final /* synthetic */ w74 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view32) {
                byte b22 = b2;
                w74 w74Var = this.b;
                switch (b22) {
                    case 0:
                        v74 v74Var = w74Var.r;
                        u74 u74Var22 = w74Var.d;
                        if (w74Var.c.k == 1) {
                            u74Var22.setText("");
                            w74Var.b(null, false);
                            if (v74Var != null) {
                                v74Var.N1();
                                v74Var.P1(null);
                                v74Var.Q1(true, true);
                            }
                            w74Var.f(false);
                            u74Var22.clearAnimation();
                            u74Var22.animate().translationX(0.0f).setInterpolator(i83.h).start();
                            w74Var.c(false);
                            break;
                        }
                        break;
                    default:
                        u74 u74Var3 = w74Var.d;
                        u74Var3.setText("");
                        w74Var.b(null, false);
                        v74 v74Var2 = w74Var.r;
                        if (v74Var2 != null) {
                            v74Var2.N1();
                            v74Var2.P1(null);
                            v74Var2.Q1(true, true);
                        }
                        w74Var.f(false);
                        u74Var3.clearAnimation();
                        u74Var3.animate().translationX(0.0f).setInterpolator(i83.h).start();
                        w74Var.c(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, zdf.e(36, 36, 53));
        if (i != 1 || (i84Var.g2 && ztc.h(ztc.w0).p())) {
            v74 v74Var = new v74(this, context, i == 0 ? i2 : 0, i84Var.d2, i);
            this.r = v74Var;
            v74Var.I3 = z;
            v74Var.setDontOccupyWidth(cm.M(f) + ((int) u74Var.getPaint().measureText(((Object) u74Var.getHint()) + "")));
            if (i84Var.y0) {
                m7c.i(v74Var, m7c.p(j6c.tf, j6c.uf), f6cVar);
            }
            final byte b3 = 0;
            v74Var.setOnScrollIntoOccupiedWidth(new yvc(this) { // from class: t74
                public final /* synthetic */ w74 b;

                {
                    this.b = this;
                }

                @Override // yvc
                public final void a(Object obj) {
                    byte b4 = b3;
                    w74 w74Var = this.b;
                    switch (b4) {
                        case 0:
                            Integer num = (Integer) obj;
                            w74Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            w74Var.c(num.intValue() > 0);
                            w74Var.g(false);
                            break;
                        default:
                            ikb ikbVar = (ikb) obj;
                            i84 i84Var2 = w74Var.K;
                            v74 v74Var2 = w74Var.r;
                            if (ikbVar != null) {
                                if (v74Var2.getSelectedCategory() != ikbVar) {
                                    w74Var.b(ikbVar.a, false);
                                    v74Var2.P1(ikbVar);
                                    break;
                                } else {
                                    w74Var.b(null, false);
                                    v74Var2.P1(null);
                                    break;
                                }
                            } else {
                                w74Var.c(false);
                                v74Var2.P1(null);
                                i84Var2.s0.d.setText("");
                                i84Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            final byte b4 = 1;
            v74Var.setOnTouchListener(new e74(this, b4));
            v74Var.setOnCategoryClick(new yvc(this) { // from class: t74
                public final /* synthetic */ w74 b;

                {
                    this.b = this;
                }

                @Override // yvc
                public final void a(Object obj) {
                    byte b42 = b4;
                    w74 w74Var = this.b;
                    switch (b42) {
                        case 0:
                            Integer num = (Integer) obj;
                            w74Var.d.setTranslationX(-Math.max(0, num.intValue()));
                            w74Var.c(num.intValue() > 0);
                            w74Var.g(false);
                            break;
                        default:
                            ikb ikbVar = (ikb) obj;
                            i84 i84Var2 = w74Var.K;
                            v74 v74Var2 = w74Var.r;
                            if (ikbVar != null) {
                                if (v74Var2.getSelectedCategory() != ikbVar) {
                                    w74Var.b(ikbVar.a, false);
                                    v74Var2.P1(ikbVar);
                                    break;
                                } else {
                                    w74Var.b(null, false);
                                    v74Var2.P1(null);
                                    break;
                                }
                            } else {
                                w74Var.c(false);
                                v74Var2.P1(null);
                                i84Var2.s0.d.setText("");
                                i84Var2.m0.g1(0, 0);
                                break;
                            }
                    }
                }
            });
            frameLayout.addView(v74Var, zdf.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            view.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    public final void a() {
        cm.w1(this.d);
    }

    public final void b(String str, boolean z) {
        i84 i84Var = this.K;
        byte b = this.b;
        if (b != 0) {
            if (b == 1) {
                i84Var.W.E(str, z);
                return;
            } else {
                if (b == 2) {
                    i84Var.n0.G(str, z);
                    return;
                }
                return;
            }
        }
        d84 d84Var = i84Var.D0;
        c84 c84Var = d84Var.S;
        i84 i84Var2 = d84Var.U;
        v54 v54Var = i84Var2.K0;
        s54 s54Var = i84Var2.H0;
        if (d84Var.P != 0) {
            ConnectionsManager.getInstance(i84Var2.g1).cancelRequest(d84Var.P, true);
            d84Var.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            d84Var.R = null;
            d84Var.I.clear();
            d84Var.L.clear();
            d84Var.O = new ArrayList();
            gn9 adapter = s54Var.getAdapter();
            a84 a84Var = i84Var2.C0;
            if (adapter != a84Var) {
                s54Var.setAdapter(a84Var);
            }
            d84Var.d = 0L;
            i84Var2.a.a(false, true);
            d84Var.f();
            v54Var.d(false);
        } else {
            d84Var.R = str.toLowerCase();
            v54Var.d(true);
        }
        cm.r(c84Var);
        cm.g3(c84Var, 300L);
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
        ofFloat.addUpdateListener(new h12(this, (byte) 28));
        this.H.setDuration(120L);
        this.H.setInterpolator(i83.h);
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
        b24 b24Var = this.I;
        if (!z) {
            if (b24Var != null) {
                cm.r(b24Var);
                this.I = null;
            }
            cm.S3(this.h, false, true);
            return;
        }
        if (b24Var == null) {
            b24 b24Var2 = new b24((Object) this, (byte) 8);
            this.I = b24Var2;
            cm.g3(b24Var2, 340L);
        }
    }

    public final void g(boolean z) {
        boolean z2 = this.J;
        u74 u74Var = this.d;
        v74 v74Var = this.r;
        if (!z2 || ((u74Var.length() == 0 && (v74Var == null || v74Var.getSelectedCategory() == null)) || z)) {
            this.c.b((u74Var.length() > 0 || (v74Var != null && v74Var.A3 > 0.5f && (v74Var.v3 || v74Var.getSelectedCategory() != null))) ? 1 : 0);
            this.J = false;
        }
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.x(j6c.vi));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
