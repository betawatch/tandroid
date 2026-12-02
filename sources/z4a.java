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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class z4a extends FrameLayout implements xsb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ i6a G;
    public final /* synthetic */ i6a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final kk3 d;
    public final View e;
    public final y0a f;
    public final bz h;
    public w5a n;
    public float r;
    public ValueAnimator s;
    public n0a w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4a(i6a i6aVar, Context context, boolean z) {
        super(context);
        atb atbVar = i6aVar.a1;
        this.H = i6aVar;
        this.G = i6aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            cub.h(etb.G8, atbVar, this);
        }
        int M = gl.M(18.0f);
        int i = etb.zf;
        Drawable b0 = etb.b0(M, etb.v0(i, atbVar));
        ytb M2 = cub.M(i);
        frameLayout.setBackground(b0);
        cub.j(frameLayout, b0, M2, null, atbVar);
        frameLayout.setClipToOutline(true);
        float M3 = gl.M(18.0f);
        xi xiVar = fnc.a;
        frameLayout.setOutlineProvider(new dnc(0, M3));
        addView(frameLayout, vxe.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        y0a y0aVar = new y0a();
        this.f = y0aVar;
        y0aVar.c(0, false, false);
        int i2 = etb.Bf;
        y0aVar.a(etb.v0(i2, atbVar));
        imageView.setImageDrawable(y0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: t5a
            public final /* synthetic */ z4a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                z4a z4aVar = this.b;
                switch (b3) {
                    case 0:
                        bz bzVar = z4aVar.h;
                        if (z4aVar.f.k == 1) {
                            bzVar.setText("");
                            z4aVar.G.v(null, true, false);
                            w5a w5aVar = z4aVar.n;
                            if (w5aVar != null) {
                                w5aVar.O1(null);
                                z4aVar.n.P1(true, true);
                                z4aVar.n.M1();
                            }
                            bzVar.clearAnimation();
                            bzVar.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            z4aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        i6a i6aVar2 = z4aVar.G;
                        if (!i6aVar2.t()) {
                            i6aVar2.p();
                            z4aVar.h.requestFocus();
                            i6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        bz bzVar2 = z4aVar.h;
                        bzVar2.setText("");
                        z4aVar.G.v(null, true, false);
                        w5a w5aVar2 = z4aVar.n;
                        if (w5aVar2 != null) {
                            w5aVar2.O1(null);
                            z4aVar.n.P1(true, true);
                        }
                        bzVar2.clearAnimation();
                        bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        z4aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, vxe.e(36, 36, 51));
        kk3 kk3Var = new kk3(this, context, z);
        this.d = kk3Var;
        frameLayout.addView(kk3Var, vxe.d(-1, -1.0f, or7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        bz bzVar = new bz(this, context, atbVar, (byte) 3);
        this.h = bzVar;
        bzVar.addTextChangedListener(new uk6(this, (byte) 10));
        bzVar.setBackground(null);
        bzVar.setPadding(0, 0, gl.M(4.0f), 0);
        bzVar.setTextSize(1, 16.0f);
        bzVar.setHint(ue6.M0(2131745551, null));
        cub.D(bzVar, i2, atbVar);
        cub.X(bzVar, etb.G6, atbVar);
        bzVar.setImeOptions(268435459);
        cub.l(bzVar, 30, etb.Di, atbVar);
        bzVar.setCursorSize(gl.M(20.0f));
        bzVar.setGravity(19);
        bzVar.setCursorWidth(1.5f);
        bzVar.setMaxLines(1);
        bzVar.setSingleLine(true);
        bzVar.setLines(1);
        bzVar.setTranslationY(gl.M(-1.0f));
        kk3Var.addView(bzVar, vxe.d(-1, -1.0f, or7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = m00.e(context, R.drawable.gradient_right);
            cub.x(this, e, i, atbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            kk3Var.addView(view, vxe.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: t5a
            public final /* synthetic */ z4a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                z4a z4aVar = this.b;
                switch (b3) {
                    case 0:
                        bz bzVar2 = z4aVar.h;
                        if (z4aVar.f.k == 1) {
                            bzVar2.setText("");
                            z4aVar.G.v(null, true, false);
                            w5a w5aVar = z4aVar.n;
                            if (w5aVar != null) {
                                w5aVar.O1(null);
                                z4aVar.n.P1(true, true);
                                z4aVar.n.M1();
                            }
                            bzVar2.clearAnimation();
                            bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            z4aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        i6a i6aVar2 = z4aVar.G;
                        if (!i6aVar2.t()) {
                            i6aVar2.p();
                            z4aVar.h.requestFocus();
                            i6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        bz bzVar22 = z4aVar.h;
                        bzVar22.setText("");
                        z4aVar.G.v(null, true, false);
                        w5a w5aVar2 = z4aVar.n;
                        if (w5aVar2 != null) {
                            w5aVar2.O1(null);
                            z4aVar.n.P1(true, true);
                        }
                        bzVar22.clearAnimation();
                        bzVar22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        z4aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i3, atbVar), 1, gl.M(15.0f));
        ytb M4 = cub.M(i3);
        imageView2.setBackground(f0);
        cub.j(imageView2, f0, null, M4, atbVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: t5a
            public final /* synthetic */ z4a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                z4a z4aVar = this.b;
                switch (b32) {
                    case 0:
                        bz bzVar2 = z4aVar.h;
                        if (z4aVar.f.k == 1) {
                            bzVar2.setText("");
                            z4aVar.G.v(null, true, false);
                            w5a w5aVar = z4aVar.n;
                            if (w5aVar != null) {
                                w5aVar.O1(null);
                                z4aVar.n.P1(true, true);
                                z4aVar.n.M1();
                            }
                            bzVar2.clearAnimation();
                            bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            z4aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        i6a i6aVar2 = z4aVar.G;
                        if (!i6aVar2.t()) {
                            i6aVar2.p();
                            z4aVar.h.requestFocus();
                            i6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        bz bzVar22 = z4aVar.h;
                        bzVar22.setText("");
                        z4aVar.G.v(null, true, false);
                        w5a w5aVar2 = z4aVar.n;
                        if (w5aVar2 != null) {
                            w5aVar2.O1(null);
                            z4aVar.n.P1(true, true);
                        }
                        bzVar22.clearAnimation();
                        bzVar22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        z4aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, vxe.e(36, 36, 53));
        if (rl5.d) {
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
        i6a i6aVar = this.G;
        int i = i6aVar.a0;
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
                w5a w5aVar = new w5a(this, getContext(), i2, i6aVar.a1);
                this.n = w5aVar;
                w5aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                w5a w5aVar2 = this.n;
                bz bzVar = this.h;
                w5aVar2.setDontOccupyWidth((int) bzVar.getPaint().measureText(((Object) bzVar.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new vhc(this) { // from class: u5a
                    public final /* synthetic */ z4a b;

                    {
                        this.b = this;
                    }

                    @Override // vhc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        z4a z4aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                z4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                z4aVar.b(num.intValue() > 0);
                                z4aVar.d(false);
                                break;
                            default:
                                r7b r7bVar = (r7b) obj;
                                r7b selectedCategory = z4aVar.n.getSelectedCategory();
                                i6a i6aVar2 = z4aVar.G;
                                if (selectedCategory != r7bVar) {
                                    i6aVar2.v(r7bVar.a, false, false);
                                    z4aVar.n.O1(r7bVar);
                                    break;
                                } else {
                                    i6aVar2.v(null, false, false);
                                    z4aVar.n.O1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new vhc(this) { // from class: u5a
                    public final /* synthetic */ z4a b;

                    {
                        this.b = this;
                    }

                    @Override // vhc
                    public final void a(Object obj) {
                        byte b3 = b;
                        z4a z4aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                z4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                z4aVar.b(num.intValue() > 0);
                                z4aVar.d(false);
                                break;
                            default:
                                r7b r7bVar = (r7b) obj;
                                r7b selectedCategory = z4aVar.n.getSelectedCategory();
                                i6a i6aVar2 = z4aVar.G;
                                if (selectedCategory != r7bVar) {
                                    i6aVar2.v(r7bVar.a, false, false);
                                    z4aVar.n.O1(r7bVar);
                                    break;
                                } else {
                                    i6aVar2.v(null, false, false);
                                    z4aVar.n.O1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, vxe.d(-1, -1.0f, or7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            w5a w5aVar3 = new w5a(this, getContext(), i2, i6aVar.a1);
            this.n = w5aVar3;
            w5aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            w5a w5aVar22 = this.n;
            bz bzVar2 = this.h;
            w5aVar22.setDontOccupyWidth((int) bzVar2.getPaint().measureText(((Object) bzVar2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new vhc(this) { // from class: u5a
                public final /* synthetic */ z4a b;

                {
                    this.b = this;
                }

                @Override // vhc
                public final void a(Object obj) {
                    byte b3 = b2;
                    z4a z4aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            z4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            z4aVar.b(num.intValue() > 0);
                            z4aVar.d(false);
                            break;
                        default:
                            r7b r7bVar = (r7b) obj;
                            r7b selectedCategory = z4aVar.n.getSelectedCategory();
                            i6a i6aVar2 = z4aVar.G;
                            if (selectedCategory != r7bVar) {
                                i6aVar2.v(r7bVar.a, false, false);
                                z4aVar.n.O1(r7bVar);
                                break;
                            } else {
                                i6aVar2.v(null, false, false);
                                z4aVar.n.O1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new vhc(this) { // from class: u5a
                public final /* synthetic */ z4a b;

                {
                    this.b = this;
                }

                @Override // vhc
                public final void a(Object obj) {
                    byte b3 = b;
                    z4a z4aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            z4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            z4aVar.b(num.intValue() > 0);
                            z4aVar.d(false);
                            break;
                        default:
                            r7b r7bVar = (r7b) obj;
                            r7b selectedCategory = z4aVar.n.getSelectedCategory();
                            i6a i6aVar2 = z4aVar.G;
                            if (selectedCategory != r7bVar) {
                                i6aVar2.v(r7bVar.a, false, false);
                                z4aVar.n.O1(r7bVar);
                                break;
                            } else {
                                i6aVar2.v(null, false, false);
                                z4aVar.n.O1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, vxe.d(-1, -1.0f, or7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.E8));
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
        ofFloat.addUpdateListener(new x79(this, (byte) 22));
        this.s.setDuration(120L);
        this.s.setInterpolator(q53.h);
        this.s.start();
    }

    public final void c(boolean z) {
        n0a n0aVar = this.w;
        if (!z) {
            if (n0aVar != null) {
                gl.r(n0aVar);
                this.w = null;
            }
            gl.Q3(this.c, false, true);
            return;
        }
        if (n0aVar == null) {
            n0a n0aVar2 = new n0a(this, (byte) 11);
            this.w = n0aVar2;
            gl.e3(n0aVar2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        w5a w5aVar;
        w5a w5aVar2;
        y0a y0aVar = this.f;
        byte b = y0aVar.k;
        bz bzVar = this.h;
        if (b != 2 || ((bzVar.length() == 0 && ((w5aVar2 = this.n) == null || w5aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (bzVar.length() > 0 || ((w5aVar = this.n) != null && w5aVar.w3 > 0.5f && (w5aVar.r3 || w5aVar.getSelectedCategory() != null))) ? 1 : 0;
            y0aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? ue6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        i6a i6aVar = this.H;
        bw8 bw8Var = i6aVar.h0;
        z4a z4aVar = i6aVar.g0;
        i5a i5aVar = i6aVar.V;
        if (i5aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = bw8Var.getX() + z4aVar.getX();
            float y = bw8Var.getY() + z4aVar.getY();
            r82 r82Var = (r82) i5aVar;
            k63 k63Var = (k63) r82Var.b;
            j63 j63Var = k63Var.a;
            a99 a99Var = (a99) r82Var.c;
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            a99Var.getDelegate().q(canvas, rectF, 0.0f, j63Var.getX() + x, (k63Var.z == 1 ? j63Var.getY() - gl.m : j63Var.getY() + k63Var.c.getY()) + y, or7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (rl5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(52.0f), TLObject.FLAG_30));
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

    @Override // xsb
    public final void updateColors() {
        FrameLayout frameLayout;
        atb atbVar = this.G.a1;
        try {
            y0a y0aVar = this.f;
            if (y0aVar != null) {
                y0aVar.a(etb.v0(etb.Bf, atbVar));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = etb.p1(0.06f, etb.v0(etb.E8, atbVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (p1 != this.F) {
                    etb.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = p1;
            }
        }
        ShapeDrawable b0 = etb.b0(gl.M(18.0f), p1);
        this.E = b0;
        frameLayout.setBackground(b0);
        this.F = p1;
    }
}
