// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x2a extends FrameLayout implements tqb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ g4a G;
    public final /* synthetic */ g4a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final mk3 d;
    public final View e;
    public final vy9 f;
    public final pz h;
    public u3a n;
    public float r;
    public ValueAnimator s;
    public xy9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2a(g4a g4aVar, Context context, boolean z) {
        super(context);
        wqb wqbVar = g4aVar.a1;
        this.H = g4aVar;
        this.G = g4aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            asb.h(brb.G8, wqbVar, this);
        }
        int L = hm.L(18.0f);
        int i = brb.zf;
        Drawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        frameLayout.setBackground(b0);
        asb.j(frameLayout, b0, M, null, wqbVar);
        frameLayout.setClipToOutline(true);
        float L2 = hm.L(18.0f);
        yj yjVar = blc.a;
        frameLayout.setOutlineProvider(new zkc(0, L2));
        addView(frameLayout, dve.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        vy9 vy9Var = new vy9();
        this.f = vy9Var;
        vy9Var.c(0, false, false);
        int i2 = brb.Bf;
        vy9Var.a(brb.v0(i2, wqbVar));
        imageView.setImageDrawable(vy9Var);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: r3a
            public final /* synthetic */ x2a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                x2a x2aVar = this.b;
                switch (b3) {
                    case 0:
                        pz pzVar = x2aVar.h;
                        if (x2aVar.f.k == 1) {
                            pzVar.setText("");
                            x2aVar.G.v(null, true, false);
                            u3a u3aVar = x2aVar.n;
                            if (u3aVar != null) {
                                u3aVar.K1(null);
                                x2aVar.n.L1(true, true);
                                x2aVar.n.I1();
                            }
                            pzVar.clearAnimation();
                            pzVar.animate().translationX(0.0f).setInterpolator(r53.h).start();
                            x2aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        g4a g4aVar2 = x2aVar.G;
                        if (!g4aVar2.t()) {
                            g4aVar2.p();
                            x2aVar.h.requestFocus();
                            g4aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        pz pzVar2 = x2aVar.h;
                        pzVar2.setText("");
                        x2aVar.G.v(null, true, false);
                        u3a u3aVar2 = x2aVar.n;
                        if (u3aVar2 != null) {
                            u3aVar2.K1(null);
                            x2aVar.n.L1(true, true);
                        }
                        pzVar2.clearAnimation();
                        pzVar2.animate().translationX(0.0f).setInterpolator(r53.h).start();
                        x2aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, dve.e(36, 36, 51));
        mk3 mk3Var = new mk3(this, context, z);
        this.d = mk3Var;
        frameLayout.addView(mk3Var, dve.d(-1, -1.0f, op7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        pz pzVar = new pz(this, context, wqbVar, (byte) 3);
        this.h = pzVar;
        pzVar.addTextChangedListener(new ti6(this, (byte) 11));
        pzVar.setBackground(null);
        pzVar.setPadding(0, 0, hm.L(4.0f), 0);
        pzVar.setTextSize(1, 16.0f);
        pzVar.setHint(nd6.M0(2131745532, null));
        asb.D(pzVar, i2, wqbVar);
        asb.X(pzVar, brb.G6, wqbVar);
        pzVar.setImeOptions(268435459);
        asb.l(pzVar, 30, brb.Di, wqbVar);
        pzVar.setCursorSize(hm.L(20.0f));
        pzVar.setGravity(19);
        pzVar.setCursorWidth(1.5f);
        pzVar.setMaxLines(1);
        pzVar.setSingleLine(true);
        pzVar.setLines(1);
        pzVar.setTranslationY(hm.L(-1.0f));
        mk3Var.addView(pzVar, dve.d(-1, -1.0f, op7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = b10.e(context, R.drawable.gradient_right);
            asb.x(this, e, i, wqbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            mk3Var.addView(view, dve.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: r3a
            public final /* synthetic */ x2a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                x2a x2aVar = this.b;
                switch (b3) {
                    case 0:
                        pz pzVar2 = x2aVar.h;
                        if (x2aVar.f.k == 1) {
                            pzVar2.setText("");
                            x2aVar.G.v(null, true, false);
                            u3a u3aVar = x2aVar.n;
                            if (u3aVar != null) {
                                u3aVar.K1(null);
                                x2aVar.n.L1(true, true);
                                x2aVar.n.I1();
                            }
                            pzVar2.clearAnimation();
                            pzVar2.animate().translationX(0.0f).setInterpolator(r53.h).start();
                            x2aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        g4a g4aVar2 = x2aVar.G;
                        if (!g4aVar2.t()) {
                            g4aVar2.p();
                            x2aVar.h.requestFocus();
                            g4aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        pz pzVar22 = x2aVar.h;
                        pzVar22.setText("");
                        x2aVar.G.v(null, true, false);
                        u3a u3aVar2 = x2aVar.n;
                        if (u3aVar2 != null) {
                            u3aVar2.K1(null);
                            x2aVar.n.L1(true, true);
                        }
                        pzVar22.clearAnimation();
                        pzVar22.animate().translationX(0.0f).setInterpolator(r53.h).start();
                        x2aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i3, wqbVar), 1, hm.L(15.0f));
        wrb M2 = asb.M(i3);
        imageView2.setBackground(f0);
        asb.j(imageView2, f0, null, M2, wqbVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: r3a
            public final /* synthetic */ x2a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                x2a x2aVar = this.b;
                switch (b32) {
                    case 0:
                        pz pzVar2 = x2aVar.h;
                        if (x2aVar.f.k == 1) {
                            pzVar2.setText("");
                            x2aVar.G.v(null, true, false);
                            u3a u3aVar = x2aVar.n;
                            if (u3aVar != null) {
                                u3aVar.K1(null);
                                x2aVar.n.L1(true, true);
                                x2aVar.n.I1();
                            }
                            pzVar2.clearAnimation();
                            pzVar2.animate().translationX(0.0f).setInterpolator(r53.h).start();
                            x2aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        g4a g4aVar2 = x2aVar.G;
                        if (!g4aVar2.t()) {
                            g4aVar2.p();
                            x2aVar.h.requestFocus();
                            g4aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        pz pzVar22 = x2aVar.h;
                        pzVar22.setText("");
                        x2aVar.G.v(null, true, false);
                        u3a u3aVar2 = x2aVar.n;
                        if (u3aVar2 != null) {
                            u3aVar2.K1(null);
                            x2aVar.n.L1(true, true);
                        }
                        pzVar22.clearAnimation();
                        pzVar22.animate().translationX(0.0f).setInterpolator(r53.h).start();
                        x2aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, dve.e(36, 36, 53));
        if (lk5.d) {
            return;
        }
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        g4a g4aVar = this.G;
        int i = g4aVar.a0;
        if (this.n != null || getContext() == null) {
            return;
        }
        int i2 = 2;
        final byte b = 1;
        if (i == 1 || i == 11 || i == 2 || i == 0 || i == 12 || i == 4 || i == 10 || i == 9 || i == 14) {
            final byte b2 = 0;
            if (i != 0) {
                if (i != 4) {
                    if (i != 12) {
                        i2 = 0;
                    }
                }
                u3a u3aVar = new u3a(this, getContext(), i2, g4aVar.a1);
                this.n = u3aVar;
                u3aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                u3a u3aVar2 = this.n;
                pz pzVar = this.h;
                u3aVar2.setDontOccupyWidth((int) pzVar.getPaint().measureText(((Object) pzVar.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new rfc(this) { // from class: s3a
                    public final /* synthetic */ x2a b;

                    {
                        this.b = this;
                    }

                    @Override // rfc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        x2a x2aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                x2aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                x2aVar.b(num.intValue() > 0);
                                x2aVar.d(false);
                                break;
                            default:
                                m5b m5bVar = (m5b) obj;
                                m5b selectedCategory = x2aVar.n.getSelectedCategory();
                                g4a g4aVar2 = x2aVar.G;
                                if (selectedCategory != m5bVar) {
                                    g4aVar2.v(m5bVar.a, false, false);
                                    x2aVar.n.K1(m5bVar);
                                    break;
                                } else {
                                    g4aVar2.v(null, false, false);
                                    x2aVar.n.K1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new rfc(this) { // from class: s3a
                    public final /* synthetic */ x2a b;

                    {
                        this.b = this;
                    }

                    @Override // rfc
                    public final void a(Object obj) {
                        byte b3 = b;
                        x2a x2aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                x2aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                x2aVar.b(num.intValue() > 0);
                                x2aVar.d(false);
                                break;
                            default:
                                m5b m5bVar = (m5b) obj;
                                m5b selectedCategory = x2aVar.n.getSelectedCategory();
                                g4a g4aVar2 = x2aVar.G;
                                if (selectedCategory != m5bVar) {
                                    g4aVar2.v(m5bVar.a, false, false);
                                    x2aVar.n.K1(m5bVar);
                                    break;
                                } else {
                                    g4aVar2.v(null, false, false);
                                    x2aVar.n.K1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, dve.d(-1, -1.0f, op7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            u3a u3aVar3 = new u3a(this, getContext(), i2, g4aVar.a1);
            this.n = u3aVar3;
            u3aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            u3a u3aVar22 = this.n;
            pz pzVar2 = this.h;
            u3aVar22.setDontOccupyWidth((int) pzVar2.getPaint().measureText(((Object) pzVar2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new rfc(this) { // from class: s3a
                public final /* synthetic */ x2a b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b3 = b2;
                    x2a x2aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            x2aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            x2aVar.b(num.intValue() > 0);
                            x2aVar.d(false);
                            break;
                        default:
                            m5b m5bVar = (m5b) obj;
                            m5b selectedCategory = x2aVar.n.getSelectedCategory();
                            g4a g4aVar2 = x2aVar.G;
                            if (selectedCategory != m5bVar) {
                                g4aVar2.v(m5bVar.a, false, false);
                                x2aVar.n.K1(m5bVar);
                                break;
                            } else {
                                g4aVar2.v(null, false, false);
                                x2aVar.n.K1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new rfc(this) { // from class: s3a
                public final /* synthetic */ x2a b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b3 = b;
                    x2a x2aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            x2aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            x2aVar.b(num.intValue() > 0);
                            x2aVar.d(false);
                            break;
                        default:
                            m5b m5bVar = (m5b) obj;
                            m5b selectedCategory = x2aVar.n.getSelectedCategory();
                            g4a g4aVar2 = x2aVar.G;
                            if (selectedCategory != m5bVar) {
                                g4aVar2.v(m5bVar.a, false, false);
                                x2aVar.n.K1(m5bVar);
                                break;
                            } else {
                                g4aVar2.v(null, false, false);
                                x2aVar.n.K1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, dve.d(-1, -1.0f, op7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.E8));
    }

    public final void b(boolean z) {
        if (z == this.x) {
            return;
        }
        this.x = z;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, z ? 1.0f : 0.0f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new o69(this, (byte) 20));
        this.s.setDuration(120L);
        this.s.setInterpolator(r53.h);
        this.s.start();
    }

    public final void c(boolean z) {
        xy9 xy9Var = this.w;
        if (!z) {
            if (xy9Var != null) {
                hm.r(xy9Var);
                this.w = null;
            }
            hm.P3(this.c, false, true);
            return;
        }
        if (xy9Var == null) {
            xy9 xy9Var2 = new xy9(this, (byte) 8);
            this.w = xy9Var2;
            hm.d3(xy9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        u3a u3aVar;
        u3a u3aVar2;
        vy9 vy9Var = this.f;
        byte b = vy9Var.k;
        pz pzVar = this.h;
        if (b != 2 || ((pzVar.length() == 0 && ((u3aVar2 = this.n) == null || u3aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (pzVar.length() > 0 || ((u3aVar = this.n) != null && u3aVar.w3 > 0.5f && (u3aVar.r3 || u3aVar.getSelectedCategory() != null))) ? 1 : 0;
            vy9Var.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? nd6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        g4a g4aVar = this.H;
        xt8 xt8Var = g4aVar.h0;
        x2a x2aVar = g4aVar.g0;
        g3a g3aVar = g4aVar.V;
        if (g3aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = xt8Var.getX() + x2aVar.getX();
            float y = xt8Var.getY() + x2aVar.getY();
            t82 t82Var = (t82) g3aVar;
            l63 l63Var = (l63) t82Var.b;
            k63 k63Var = l63Var.a;
            x69 x69Var = (x69) t82Var.c;
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            x69Var.getDelegate().j(canvas, rectF, 0.0f, k63Var.getX() + x, (l63Var.z == 1 ? k63Var.getY() - hm.m : k63Var.getY() + l63Var.c.getY()) + y, op7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (lk5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            if (this.H.V != null) {
                invalidate();
            }
        }
    }

    @Override // tqb
    public final void updateColors() {
        FrameLayout frameLayout;
        wqb wqbVar = this.G.a1;
        try {
            vy9 vy9Var = this.f;
            if (vy9Var != null) {
                vy9Var.a(brb.v0(brb.Bf, wqbVar));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = brb.p1(0.06f, brb.v0(brb.E8, wqbVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (p1 != this.F) {
                    brb.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = p1;
            }
        }
        ShapeDrawable b0 = brb.b0(hm.L(18.0f), p1);
        this.E = b0;
        frameLayout.setBackground(b0);
        this.F = p1;
    }
}
