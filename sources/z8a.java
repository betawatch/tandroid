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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z8a extends FrameLayout implements oxb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ jaa G;
    public final /* synthetic */ jaa H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final zl3 d;
    public final View e;
    public final x4a f;
    public final a00 h;
    public w9a n;
    public float r;
    public ValueAnimator s;
    public fv9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8a(jaa jaaVar, Context context, boolean z) {
        super(context);
        rxb rxbVar = jaaVar.a1;
        this.H = jaaVar;
        this.G = jaaVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            xyb.h(vxb.A8, rxbVar, this);
        }
        int M = bm.M(18.0f);
        int i = vxb.tf;
        Drawable Y = vxb.Y(M, vxb.u0(i, rxbVar));
        tyb M2 = xyb.M(i);
        frameLayout.setBackground(Y);
        xyb.j(frameLayout, Y, M2, null, rxbVar);
        frameLayout.setClipToOutline(true);
        float M3 = bm.M(18.0f);
        sj sjVar = zrc.a;
        frameLayout.setOutlineProvider(new xrc(0, M3));
        addView(frameLayout, x2f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        x4a x4aVar = new x4a();
        this.f = x4aVar;
        x4aVar.c(0, false, false);
        int i2 = vxb.vf;
        x4aVar.a(vxb.u0(i2, rxbVar));
        imageView.setImageDrawable(x4aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: t9a
            public final /* synthetic */ z8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                z8a z8aVar = this.b;
                switch (b3) {
                    case 0:
                        a00 a00Var = z8aVar.h;
                        if (z8aVar.f.k == 1) {
                            a00Var.setText("");
                            z8aVar.G.v(null, true, false);
                            w9a w9aVar = z8aVar.n;
                            if (w9aVar != null) {
                                w9aVar.P1(null);
                                z8aVar.n.Q1(true, true);
                                z8aVar.n.N1();
                            }
                            a00Var.clearAnimation();
                            a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            z8aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        jaa jaaVar2 = z8aVar.G;
                        if (!jaaVar2.t()) {
                            jaaVar2.p();
                            z8aVar.h.requestFocus();
                            jaaVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var2 = z8aVar.h;
                        a00Var2.setText("");
                        z8aVar.G.v(null, true, false);
                        w9a w9aVar2 = z8aVar.n;
                        if (w9aVar2 != null) {
                            w9aVar2.P1(null);
                            z8aVar.n.Q1(true, true);
                        }
                        a00Var2.clearAnimation();
                        a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        z8aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, x2f.e(36, 36, 51));
        zl3 zl3Var = new zl3(this, context, z);
        this.d = zl3Var;
        frameLayout.addView(zl3Var, x2f.d(-1, -1.0f, ov7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        a00 a00Var = new a00(this, context, rxbVar, (byte) 3);
        this.h = a00Var;
        a00Var.addTextChangedListener(new nm6(this, (byte) 12));
        a00Var.setBackground(null);
        a00Var.setPadding(0, 0, bm.M(4.0f), 0);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setHint(fi6.M0(2131745476, null));
        xyb.D(a00Var, i2, rxbVar);
        xyb.X(a00Var, vxb.A6, rxbVar);
        a00Var.setImeOptions(268435459);
        xyb.l(a00Var, 30, vxb.vi, rxbVar);
        a00Var.setCursorSize(bm.M(20.0f));
        a00Var.setGravity(19);
        a00Var.setCursorWidth(1.5f);
        a00Var.setMaxLines(1);
        a00Var.setSingleLine(true);
        a00Var.setLines(1);
        a00Var.setTranslationY(bm.M(-1.0f));
        zl3Var.addView(a00Var, x2f.d(-1, -1.0f, ov7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = o40.e(context, R.drawable.gradient_right);
            xyb.x(this, e, i, rxbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            zl3Var.addView(view, x2f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: t9a
            public final /* synthetic */ z8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                z8a z8aVar = this.b;
                switch (b3) {
                    case 0:
                        a00 a00Var2 = z8aVar.h;
                        if (z8aVar.f.k == 1) {
                            a00Var2.setText("");
                            z8aVar.G.v(null, true, false);
                            w9a w9aVar = z8aVar.n;
                            if (w9aVar != null) {
                                w9aVar.P1(null);
                                z8aVar.n.Q1(true, true);
                                z8aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            z8aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        jaa jaaVar2 = z8aVar.G;
                        if (!jaaVar2.t()) {
                            jaaVar2.p();
                            z8aVar.h.requestFocus();
                            jaaVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var22 = z8aVar.h;
                        a00Var22.setText("");
                        z8aVar.G.v(null, true, false);
                        w9a w9aVar2 = z8aVar.n;
                        if (w9aVar2 != null) {
                            w9aVar2.P1(null);
                            z8aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        z8aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i3, rxbVar), 1, bm.M(15.0f));
        tyb M4 = xyb.M(i3);
        imageView2.setBackground(c0);
        xyb.j(imageView2, c0, null, M4, rxbVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: t9a
            public final /* synthetic */ z8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                z8a z8aVar = this.b;
                switch (b32) {
                    case 0:
                        a00 a00Var2 = z8aVar.h;
                        if (z8aVar.f.k == 1) {
                            a00Var2.setText("");
                            z8aVar.G.v(null, true, false);
                            w9a w9aVar = z8aVar.n;
                            if (w9aVar != null) {
                                w9aVar.P1(null);
                                z8aVar.n.Q1(true, true);
                                z8aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            z8aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        jaa jaaVar2 = z8aVar.G;
                        if (!jaaVar2.t()) {
                            jaaVar2.p();
                            z8aVar.h.requestFocus();
                            jaaVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var22 = z8aVar.h;
                        a00Var22.setText("");
                        z8aVar.G.v(null, true, false);
                        w9a w9aVar2 = z8aVar.n;
                        if (w9aVar2 != null) {
                            w9aVar2.P1(null);
                            z8aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        z8aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, x2f.e(36, 36, 53));
        if (yo5.d) {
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
        jaa jaaVar = this.G;
        int i = jaaVar.a0;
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
                w9a w9aVar = new w9a(this, getContext(), i2, jaaVar.a1);
                this.n = w9aVar;
                w9aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                w9a w9aVar2 = this.n;
                a00 a00Var = this.h;
                w9aVar2.setDontOccupyWidth((int) a00Var.getPaint().measureText(((Object) a00Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new qmc(this) { // from class: u9a
                    public final /* synthetic */ z8a b;

                    {
                        this.b = this;
                    }

                    @Override // qmc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        z8a z8aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                z8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                z8aVar.b(num.intValue() > 0);
                                z8aVar.d(false);
                                break;
                            default:
                                kcb kcbVar = (kcb) obj;
                                kcb selectedCategory = z8aVar.n.getSelectedCategory();
                                jaa jaaVar2 = z8aVar.G;
                                if (selectedCategory != kcbVar) {
                                    jaaVar2.v(kcbVar.a, false, false);
                                    z8aVar.n.P1(kcbVar);
                                    break;
                                } else {
                                    jaaVar2.v(null, false, false);
                                    z8aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new qmc(this) { // from class: u9a
                    public final /* synthetic */ z8a b;

                    {
                        this.b = this;
                    }

                    @Override // qmc
                    public final void a(Object obj) {
                        byte b3 = b;
                        z8a z8aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                z8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                z8aVar.b(num.intValue() > 0);
                                z8aVar.d(false);
                                break;
                            default:
                                kcb kcbVar = (kcb) obj;
                                kcb selectedCategory = z8aVar.n.getSelectedCategory();
                                jaa jaaVar2 = z8aVar.G;
                                if (selectedCategory != kcbVar) {
                                    jaaVar2.v(kcbVar.a, false, false);
                                    z8aVar.n.P1(kcbVar);
                                    break;
                                } else {
                                    jaaVar2.v(null, false, false);
                                    z8aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, x2f.d(-1, -1.0f, ov7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            w9a w9aVar3 = new w9a(this, getContext(), i2, jaaVar.a1);
            this.n = w9aVar3;
            w9aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            w9a w9aVar22 = this.n;
            a00 a00Var2 = this.h;
            w9aVar22.setDontOccupyWidth((int) a00Var2.getPaint().measureText(((Object) a00Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new qmc(this) { // from class: u9a
                public final /* synthetic */ z8a b;

                {
                    this.b = this;
                }

                @Override // qmc
                public final void a(Object obj) {
                    byte b3 = b2;
                    z8a z8aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            z8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            z8aVar.b(num.intValue() > 0);
                            z8aVar.d(false);
                            break;
                        default:
                            kcb kcbVar = (kcb) obj;
                            kcb selectedCategory = z8aVar.n.getSelectedCategory();
                            jaa jaaVar2 = z8aVar.G;
                            if (selectedCategory != kcbVar) {
                                jaaVar2.v(kcbVar.a, false, false);
                                z8aVar.n.P1(kcbVar);
                                break;
                            } else {
                                jaaVar2.v(null, false, false);
                                z8aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new qmc(this) { // from class: u9a
                public final /* synthetic */ z8a b;

                {
                    this.b = this;
                }

                @Override // qmc
                public final void a(Object obj) {
                    byte b3 = b;
                    z8a z8aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            z8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            z8aVar.b(num.intValue() > 0);
                            z8aVar.d(false);
                            break;
                        default:
                            kcb kcbVar = (kcb) obj;
                            kcb selectedCategory = z8aVar.n.getSelectedCategory();
                            jaa jaaVar2 = z8aVar.G;
                            if (selectedCategory != kcbVar) {
                                jaaVar2.v(kcbVar.a, false, false);
                                z8aVar.n.P1(kcbVar);
                                break;
                            } else {
                                jaaVar2.v(null, false, false);
                                z8aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, x2f.d(-1, -1.0f, ov7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.y8));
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
        ofFloat.addUpdateListener(new b29(this, (byte) 29));
        this.s.setDuration(120L);
        this.s.setInterpolator(f73.h);
        this.s.start();
    }

    public final void c(boolean z) {
        fv9 fv9Var = this.w;
        if (!z) {
            if (fv9Var != null) {
                bm.r(fv9Var);
                this.w = null;
            }
            bm.S3(this.c, false, true);
            return;
        }
        if (fv9Var == null) {
            fv9 fv9Var2 = new fv9(this, (byte) 22);
            this.w = fv9Var2;
            bm.g3(fv9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        w9a w9aVar;
        w9a w9aVar2;
        x4a x4aVar = this.f;
        byte b = x4aVar.k;
        a00 a00Var = this.h;
        if (b != 2 || ((a00Var.length() == 0 && ((w9aVar2 = this.n) == null || w9aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (a00Var.length() > 0 || ((w9aVar = this.n) != null && w9aVar.x3 > 0.5f && (w9aVar.s3 || w9aVar.getSelectedCategory() != null))) ? 1 : 0;
            x4aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? fi6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jaa jaaVar = this.H;
        e09 e09Var = jaaVar.h0;
        z8a z8aVar = jaaVar.g0;
        i9a i9aVar = jaaVar.V;
        if (i9aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = e09Var.getX() + z8aVar.getX();
            float y = e09Var.getY() + z8aVar.getY();
            l92 l92Var = (l92) i9aVar;
            z73 z73Var = (z73) l92Var.b;
            y73 y73Var = z73Var.a;
            gd9 gd9Var = (gd9) l92Var.c;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            gd9Var.getDelegate().t(canvas, rectF, 0.0f, y73Var.getX() + x, (z73Var.z == 1 ? y73Var.getY() - bm.m : y73Var.getY() + z73Var.c.getY()) + y, ov7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (yo5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(52.0f), TLObject.FLAG_30));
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

    @Override // oxb
    public final void updateColors() {
        FrameLayout frameLayout;
        rxb rxbVar = this.G.a1;
        try {
            x4a x4aVar = this.f;
            if (x4aVar != null) {
                x4aVar.a(vxb.u0(vxb.vf, rxbVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = vxb.p1(0.06f, vxb.u0(vxb.y8, rxbVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (p1 != this.F) {
                    vxb.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = p1;
            }
        }
        ShapeDrawable Y = vxb.Y(bm.M(18.0f), p1);
        this.E = Y;
        frameLayout.setBackground(Y);
        this.F = p1;
    }
}
