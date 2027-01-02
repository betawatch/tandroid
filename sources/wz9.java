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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wz9 extends FrameLayout implements xue {
    public ShapeDrawable H;
    public int I;
    public final /* synthetic */ d1a J;
    public final /* synthetic */ d1a K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final qj3 d;
    public final View e;
    public final uv9 f;
    public final k00 h;
    public s0a n;
    public float r;
    public ValueAnimator s;
    public vf9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz9(d1a d1aVar, Context context, boolean z) {
        super(context);
        ave aveVar = d1aVar.d1;
        this.K = d1aVar;
        this.J = d1aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            fwe.h(eve.A8, aveVar, this);
        }
        int M = pm.M(18.0f);
        int i = eve.tf;
        Drawable Z = eve.Z(M, eve.u0(i, aveVar));
        bwe M2 = fwe.M(i);
        frameLayout.setBackground(Z);
        fwe.j(frameLayout, Z, M2, null, aveVar);
        frameLayout.setClipToOutline(true);
        float M3 = pm.M(18.0f);
        jk jkVar = xqf.a;
        frameLayout.setOutlineProvider(new vqf(0, M3));
        addView(frameLayout, f2i.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        uv9 uv9Var = new uv9();
        this.f = uv9Var;
        uv9Var.c(0, false, false);
        int i2 = eve.vf;
        uv9Var.a(eve.u0(i2, aveVar));
        imageView.setImageDrawable(uv9Var);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: p0a
            public final /* synthetic */ wz9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                wz9 wz9Var = this.b;
                switch (b3) {
                    case 0:
                        k00 k00Var = wz9Var.h;
                        if (wz9Var.f.k == 1) {
                            k00Var.setText("");
                            wz9Var.J.u(null, true, false);
                            s0a s0aVar = wz9Var.n;
                            if (s0aVar != null) {
                                s0aVar.R1(null);
                                wz9Var.n.S1(true, true);
                                wz9Var.n.P1();
                            }
                            k00Var.clearAnimation();
                            k00Var.animate().translationX(0.0f).setInterpolator(q33.h).start();
                            wz9Var.b(false);
                            break;
                        }
                        break;
                    case 1:
                        d1a d1aVar2 = wz9Var.J;
                        if (!d1aVar2.s()) {
                            d1aVar2.o();
                            wz9Var.h.requestFocus();
                            d1aVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        k00 k00Var2 = wz9Var.h;
                        k00Var2.setText("");
                        wz9Var.J.u(null, true, false);
                        s0a s0aVar2 = wz9Var.n;
                        if (s0aVar2 != null) {
                            s0aVar2.R1(null);
                            wz9Var.n.S1(true, true);
                        }
                        k00Var2.clearAnimation();
                        k00Var2.animate().translationX(0.0f).setInterpolator(q33.h).start();
                        wz9Var.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, f2i.e(36, 36, 51));
        qj3 qj3Var = new qj3(this, context, z);
        this.d = qj3Var;
        frameLayout.addView(qj3Var, f2i.d(-1, -1.0f, jq7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        k00 k00Var = new k00(this, context, aveVar, (byte) 3);
        this.h = k00Var;
        k00Var.addTextChangedListener(new jx4(this, (byte) 24));
        k00Var.setBackground(null);
        k00Var.setPadding(0, 0, pm.M(4.0f), 0);
        k00Var.setTextSize(1, 16.0f);
        k00Var.setHint(md6.M0(2131745365, null));
        fwe.D(k00Var, i2, aveVar);
        fwe.X(k00Var, eve.A6, aveVar);
        k00Var.setImeOptions(268435459);
        fwe.l(k00Var, 30, eve.vi, aveVar);
        k00Var.setCursorSize(pm.M(20.0f));
        k00Var.setGravity(19);
        k00Var.setCursorWidth(1.5f);
        k00Var.setMaxLines(1);
        k00Var.setSingleLine(true);
        k00Var.setLines(1);
        k00Var.setTranslationY(pm.M(-1.0f));
        qj3Var.addView(k00Var, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = b50.e(context, R.drawable.gradient_right);
            fwe.x(this, e, i, aveVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            qj3Var.addView(view, f2i.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: p0a
            public final /* synthetic */ wz9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                wz9 wz9Var = this.b;
                switch (b3) {
                    case 0:
                        k00 k00Var2 = wz9Var.h;
                        if (wz9Var.f.k == 1) {
                            k00Var2.setText("");
                            wz9Var.J.u(null, true, false);
                            s0a s0aVar = wz9Var.n;
                            if (s0aVar != null) {
                                s0aVar.R1(null);
                                wz9Var.n.S1(true, true);
                                wz9Var.n.P1();
                            }
                            k00Var2.clearAnimation();
                            k00Var2.animate().translationX(0.0f).setInterpolator(q33.h).start();
                            wz9Var.b(false);
                            break;
                        }
                        break;
                    case 1:
                        d1a d1aVar2 = wz9Var.J;
                        if (!d1aVar2.s()) {
                            d1aVar2.o();
                            wz9Var.h.requestFocus();
                            d1aVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        k00 k00Var22 = wz9Var.h;
                        k00Var22.setText("");
                        wz9Var.J.u(null, true, false);
                        s0a s0aVar2 = wz9Var.n;
                        if (s0aVar2 != null) {
                            s0aVar2.R1(null);
                            wz9Var.n.S1(true, true);
                        }
                        k00Var22.clearAnimation();
                        k00Var22.animate().translationX(0.0f).setInterpolator(q33.h).start();
                        wz9Var.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i3, aveVar), 1, pm.M(15.0f));
        bwe M4 = fwe.M(i3);
        imageView2.setBackground(d0);
        fwe.j(imageView2, d0, null, M4, aveVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: p0a
            public final /* synthetic */ wz9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                wz9 wz9Var = this.b;
                switch (b32) {
                    case 0:
                        k00 k00Var2 = wz9Var.h;
                        if (wz9Var.f.k == 1) {
                            k00Var2.setText("");
                            wz9Var.J.u(null, true, false);
                            s0a s0aVar = wz9Var.n;
                            if (s0aVar != null) {
                                s0aVar.R1(null);
                                wz9Var.n.S1(true, true);
                                wz9Var.n.P1();
                            }
                            k00Var2.clearAnimation();
                            k00Var2.animate().translationX(0.0f).setInterpolator(q33.h).start();
                            wz9Var.b(false);
                            break;
                        }
                        break;
                    case 1:
                        d1a d1aVar2 = wz9Var.J;
                        if (!d1aVar2.s()) {
                            d1aVar2.o();
                            wz9Var.h.requestFocus();
                            d1aVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        k00 k00Var22 = wz9Var.h;
                        k00Var22.setText("");
                        wz9Var.J.u(null, true, false);
                        s0a s0aVar2 = wz9Var.n;
                        if (s0aVar2 != null) {
                            s0aVar2.R1(null);
                            wz9Var.n.S1(true, true);
                        }
                        k00Var22.clearAnimation();
                        k00Var22.animate().translationX(0.0f).setInterpolator(q33.h).start();
                        wz9Var.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, f2i.e(36, 36, 53));
        if (ek5.d) {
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
        d1a d1aVar = this.J;
        int i = d1aVar.d0;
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
                s0a s0aVar = new s0a(this, getContext(), i2, d1aVar.d1);
                this.n = s0aVar;
                s0aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                s0a s0aVar2 = this.n;
                k00 k00Var = this.h;
                s0aVar2.setDontOccupyWidth((int) k00Var.getPaint().measureText(((Object) k00Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new xjf(this) { // from class: q0a
                    public final /* synthetic */ wz9 b;

                    {
                        this.b = this;
                    }

                    @Override // xjf
                    public final void a(Object obj) {
                        byte b3 = b2;
                        wz9 wz9Var = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                wz9Var.h.setTranslationX(-Math.max(0, num.intValue()));
                                wz9Var.b(num.intValue() > 0);
                                wz9Var.d(false);
                                break;
                            default:
                                j0b j0bVar = (j0b) obj;
                                j0b selectedCategory = wz9Var.n.getSelectedCategory();
                                d1a d1aVar2 = wz9Var.J;
                                if (selectedCategory != j0bVar) {
                                    d1aVar2.u(j0bVar.a, false, false);
                                    wz9Var.n.R1(j0bVar);
                                    break;
                                } else {
                                    d1aVar2.u(null, false, false);
                                    wz9Var.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new xjf(this) { // from class: q0a
                    public final /* synthetic */ wz9 b;

                    {
                        this.b = this;
                    }

                    @Override // xjf
                    public final void a(Object obj) {
                        byte b3 = b;
                        wz9 wz9Var = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                wz9Var.h.setTranslationX(-Math.max(0, num.intValue()));
                                wz9Var.b(num.intValue() > 0);
                                wz9Var.d(false);
                                break;
                            default:
                                j0b j0bVar = (j0b) obj;
                                j0b selectedCategory = wz9Var.n.getSelectedCategory();
                                d1a d1aVar2 = wz9Var.J;
                                if (selectedCategory != j0bVar) {
                                    d1aVar2.u(j0bVar.a, false, false);
                                    wz9Var.n.R1(j0bVar);
                                    break;
                                } else {
                                    d1aVar2.u(null, false, false);
                                    wz9Var.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, f2i.d(-1, -1.0f, jq7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            s0a s0aVar3 = new s0a(this, getContext(), i2, d1aVar.d1);
            this.n = s0aVar3;
            s0aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            s0a s0aVar22 = this.n;
            k00 k00Var2 = this.h;
            s0aVar22.setDontOccupyWidth((int) k00Var2.getPaint().measureText(((Object) k00Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new xjf(this) { // from class: q0a
                public final /* synthetic */ wz9 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b3 = b2;
                    wz9 wz9Var = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            wz9Var.h.setTranslationX(-Math.max(0, num.intValue()));
                            wz9Var.b(num.intValue() > 0);
                            wz9Var.d(false);
                            break;
                        default:
                            j0b j0bVar = (j0b) obj;
                            j0b selectedCategory = wz9Var.n.getSelectedCategory();
                            d1a d1aVar2 = wz9Var.J;
                            if (selectedCategory != j0bVar) {
                                d1aVar2.u(j0bVar.a, false, false);
                                wz9Var.n.R1(j0bVar);
                                break;
                            } else {
                                d1aVar2.u(null, false, false);
                                wz9Var.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new xjf(this) { // from class: q0a
                public final /* synthetic */ wz9 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b3 = b;
                    wz9 wz9Var = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            wz9Var.h.setTranslationX(-Math.max(0, num.intValue()));
                            wz9Var.b(num.intValue() > 0);
                            wz9Var.d(false);
                            break;
                        default:
                            j0b j0bVar = (j0b) obj;
                            j0b selectedCategory = wz9Var.n.getSelectedCategory();
                            d1a d1aVar2 = wz9Var.J;
                            if (selectedCategory != j0bVar) {
                                d1aVar2.u(j0bVar.a, false, false);
                                wz9Var.n.R1(j0bVar);
                                break;
                            } else {
                                d1aVar2.u(null, false, false);
                                wz9Var.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, f2i.d(-1, -1.0f, jq7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.y8));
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
        ofFloat.addUpdateListener(new vx9(this, (byte) 2));
        this.s.setDuration(120L);
        this.s.setInterpolator(q33.h);
        this.s.start();
    }

    public final void c(boolean z) {
        vf9 vf9Var = this.w;
        if (!z) {
            if (vf9Var != null) {
                pm.r(vf9Var);
                this.w = null;
            }
            pm.U3(this.c, false, true);
            return;
        }
        if (vf9Var == null) {
            vf9 vf9Var2 = new vf9(this, (byte) 29);
            this.w = vf9Var2;
            pm.i3(vf9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        s0a s0aVar;
        s0a s0aVar2;
        uv9 uv9Var = this.f;
        byte b = uv9Var.k;
        k00 k00Var = this.h;
        if (b != 2 || ((k00Var.length() == 0 && ((s0aVar2 = this.n) == null || s0aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (k00Var.length() > 0 || ((s0aVar = this.n) != null && s0aVar.z3 > 0.5f && (s0aVar.u3 || s0aVar.getSelectedCategory() != null))) ? 1 : 0;
            uv9Var.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? md6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        d1a d1aVar = this.K;
        eg8 eg8Var = d1aVar.k0;
        wz9 wz9Var = d1aVar.j0;
        e0a e0aVar = d1aVar.b0;
        if (e0aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = eg8Var.getX() + wz9Var.getX();
            float y = eg8Var.getY() + wz9Var.getY();
            i72 i72Var = (i72) e0aVar;
            j43 j43Var = (j43) i72Var.b;
            i43 i43Var = j43Var.a;
            o59 o59Var = (o59) i72Var.c;
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            o59Var.getDelegate().z0(canvas, rectF, 0.0f, i43Var.getX() + x, (j43Var.z == 1 ? i43Var.getY() - pm.m : i43Var.getY() + j43Var.c.getY()) + y, jq7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ek5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(52.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            if (this.K.b0 != null) {
                invalidate();
            }
        }
    }

    @Override // xue
    public final void updateColors() {
        FrameLayout frameLayout;
        ave aveVar = this.J.d1;
        try {
            uv9 uv9Var = this.f;
            if (uv9Var != null) {
                uv9Var.a(eve.u0(eve.vf, aveVar));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int q1 = eve.q1(0.06f, eve.u0(eve.y8, aveVar));
        if (this.H != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.H;
            if (background == shapeDrawable) {
                if (q1 != this.I) {
                    eve.B1(q1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.I = q1;
            }
        }
        ShapeDrawable Z = eve.Z(pm.M(18.0f), q1);
        this.H = Z;
        frameLayout.setBackground(Z);
        this.I = q1;
    }
}
