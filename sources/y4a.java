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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y4a extends FrameLayout implements vsb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ h6a G;
    public final /* synthetic */ h6a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final kk3 d;
    public final View e;
    public final x0a f;
    public final bz h;
    public v5a n;
    public float r;
    public ValueAnimator s;
    public w0a w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4a(h6a h6aVar, Context context, boolean z) {
        super(context);
        ysb ysbVar = h6aVar.a1;
        this.H = h6aVar;
        this.G = h6aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            aub.h(ctb.G8, ysbVar, this);
        }
        int M = gl.M(18.0f);
        int i = ctb.zf;
        Drawable b0 = ctb.b0(M, ctb.v0(i, ysbVar));
        wtb M2 = aub.M(i);
        frameLayout.setBackground(b0);
        aub.j(frameLayout, b0, M2, null, ysbVar);
        frameLayout.setClipToOutline(true);
        float M3 = gl.M(18.0f);
        xi xiVar = bnc.a;
        frameLayout.setOutlineProvider(new zmc(0, M3));
        addView(frameLayout, uxe.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        x0a x0aVar = new x0a();
        this.f = x0aVar;
        x0aVar.c(0, false, false);
        int i2 = ctb.Bf;
        x0aVar.a(ctb.v0(i2, ysbVar));
        imageView.setImageDrawable(x0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: s5a
            public final /* synthetic */ y4a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                y4a y4aVar = this.b;
                switch (b3) {
                    case 0:
                        bz bzVar = y4aVar.h;
                        if (y4aVar.f.k == 1) {
                            bzVar.setText("");
                            y4aVar.G.v(null, true, false);
                            v5a v5aVar = y4aVar.n;
                            if (v5aVar != null) {
                                v5aVar.O1(null);
                                y4aVar.n.P1(true, true);
                                y4aVar.n.M1();
                            }
                            bzVar.clearAnimation();
                            bzVar.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            y4aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        h6a h6aVar2 = y4aVar.G;
                        if (!h6aVar2.t()) {
                            h6aVar2.p();
                            y4aVar.h.requestFocus();
                            h6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        bz bzVar2 = y4aVar.h;
                        bzVar2.setText("");
                        y4aVar.G.v(null, true, false);
                        v5a v5aVar2 = y4aVar.n;
                        if (v5aVar2 != null) {
                            v5aVar2.O1(null);
                            y4aVar.n.P1(true, true);
                        }
                        bzVar2.clearAnimation();
                        bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        y4aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, uxe.e(36, 36, 51));
        kk3 kk3Var = new kk3(this, context, z);
        this.d = kk3Var;
        frameLayout.addView(kk3Var, uxe.d(-1, -1.0f, nr7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        bz bzVar = new bz(this, context, ysbVar, (byte) 3);
        this.h = bzVar;
        bzVar.addTextChangedListener(new vk6(this, (byte) 10));
        bzVar.setBackground(null);
        bzVar.setPadding(0, 0, gl.M(4.0f), 0);
        bzVar.setTextSize(1, 16.0f);
        bzVar.setHint(ve6.M0(2131745556, null));
        aub.D(bzVar, i2, ysbVar);
        aub.X(bzVar, ctb.G6, ysbVar);
        bzVar.setImeOptions(268435459);
        aub.l(bzVar, 30, ctb.Di, ysbVar);
        bzVar.setCursorSize(gl.M(20.0f));
        bzVar.setGravity(19);
        bzVar.setCursorWidth(1.5f);
        bzVar.setMaxLines(1);
        bzVar.setSingleLine(true);
        bzVar.setLines(1);
        bzVar.setTranslationY(gl.M(-1.0f));
        kk3Var.addView(bzVar, uxe.d(-1, -1.0f, nr7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = m00.e(context, R.drawable.gradient_right);
            aub.x(this, e, i, ysbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            kk3Var.addView(view, uxe.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: s5a
            public final /* synthetic */ y4a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                y4a y4aVar = this.b;
                switch (b3) {
                    case 0:
                        bz bzVar2 = y4aVar.h;
                        if (y4aVar.f.k == 1) {
                            bzVar2.setText("");
                            y4aVar.G.v(null, true, false);
                            v5a v5aVar = y4aVar.n;
                            if (v5aVar != null) {
                                v5aVar.O1(null);
                                y4aVar.n.P1(true, true);
                                y4aVar.n.M1();
                            }
                            bzVar2.clearAnimation();
                            bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            y4aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        h6a h6aVar2 = y4aVar.G;
                        if (!h6aVar2.t()) {
                            h6aVar2.p();
                            y4aVar.h.requestFocus();
                            h6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        bz bzVar22 = y4aVar.h;
                        bzVar22.setText("");
                        y4aVar.G.v(null, true, false);
                        v5a v5aVar2 = y4aVar.n;
                        if (v5aVar2 != null) {
                            v5aVar2.O1(null);
                            y4aVar.n.P1(true, true);
                        }
                        bzVar22.clearAnimation();
                        bzVar22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        y4aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i3, ysbVar), 1, gl.M(15.0f));
        wtb M4 = aub.M(i3);
        imageView2.setBackground(f0);
        aub.j(imageView2, f0, null, M4, ysbVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: s5a
            public final /* synthetic */ y4a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                y4a y4aVar = this.b;
                switch (b32) {
                    case 0:
                        bz bzVar2 = y4aVar.h;
                        if (y4aVar.f.k == 1) {
                            bzVar2.setText("");
                            y4aVar.G.v(null, true, false);
                            v5a v5aVar = y4aVar.n;
                            if (v5aVar != null) {
                                v5aVar.O1(null);
                                y4aVar.n.P1(true, true);
                                y4aVar.n.M1();
                            }
                            bzVar2.clearAnimation();
                            bzVar2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            y4aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        h6a h6aVar2 = y4aVar.G;
                        if (!h6aVar2.t()) {
                            h6aVar2.p();
                            y4aVar.h.requestFocus();
                            h6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        bz bzVar22 = y4aVar.h;
                        bzVar22.setText("");
                        y4aVar.G.v(null, true, false);
                        v5a v5aVar2 = y4aVar.n;
                        if (v5aVar2 != null) {
                            v5aVar2.O1(null);
                            y4aVar.n.P1(true, true);
                        }
                        bzVar22.clearAnimation();
                        bzVar22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        y4aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, uxe.e(36, 36, 53));
        if (sl5.d) {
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
        h6a h6aVar = this.G;
        int i = h6aVar.a0;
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
                v5a v5aVar = new v5a(this, getContext(), i2, h6aVar.a1);
                this.n = v5aVar;
                v5aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                v5a v5aVar2 = this.n;
                bz bzVar = this.h;
                v5aVar2.setDontOccupyWidth((int) bzVar.getPaint().measureText(((Object) bzVar.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new shc(this) { // from class: t5a
                    public final /* synthetic */ y4a b;

                    {
                        this.b = this;
                    }

                    @Override // shc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        y4a y4aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                y4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                y4aVar.b(num.intValue() > 0);
                                y4aVar.d(false);
                                break;
                            default:
                                q7b q7bVar = (q7b) obj;
                                q7b selectedCategory = y4aVar.n.getSelectedCategory();
                                h6a h6aVar2 = y4aVar.G;
                                if (selectedCategory != q7bVar) {
                                    h6aVar2.v(q7bVar.a, false, false);
                                    y4aVar.n.O1(q7bVar);
                                    break;
                                } else {
                                    h6aVar2.v(null, false, false);
                                    y4aVar.n.O1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new shc(this) { // from class: t5a
                    public final /* synthetic */ y4a b;

                    {
                        this.b = this;
                    }

                    @Override // shc
                    public final void a(Object obj) {
                        byte b3 = b;
                        y4a y4aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                y4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                y4aVar.b(num.intValue() > 0);
                                y4aVar.d(false);
                                break;
                            default:
                                q7b q7bVar = (q7b) obj;
                                q7b selectedCategory = y4aVar.n.getSelectedCategory();
                                h6a h6aVar2 = y4aVar.G;
                                if (selectedCategory != q7bVar) {
                                    h6aVar2.v(q7bVar.a, false, false);
                                    y4aVar.n.O1(q7bVar);
                                    break;
                                } else {
                                    h6aVar2.v(null, false, false);
                                    y4aVar.n.O1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, uxe.d(-1, -1.0f, nr7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            v5a v5aVar3 = new v5a(this, getContext(), i2, h6aVar.a1);
            this.n = v5aVar3;
            v5aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            v5a v5aVar22 = this.n;
            bz bzVar2 = this.h;
            v5aVar22.setDontOccupyWidth((int) bzVar2.getPaint().measureText(((Object) bzVar2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new shc(this) { // from class: t5a
                public final /* synthetic */ y4a b;

                {
                    this.b = this;
                }

                @Override // shc
                public final void a(Object obj) {
                    byte b3 = b2;
                    y4a y4aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            y4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            y4aVar.b(num.intValue() > 0);
                            y4aVar.d(false);
                            break;
                        default:
                            q7b q7bVar = (q7b) obj;
                            q7b selectedCategory = y4aVar.n.getSelectedCategory();
                            h6a h6aVar2 = y4aVar.G;
                            if (selectedCategory != q7bVar) {
                                h6aVar2.v(q7bVar.a, false, false);
                                y4aVar.n.O1(q7bVar);
                                break;
                            } else {
                                h6aVar2.v(null, false, false);
                                y4aVar.n.O1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new shc(this) { // from class: t5a
                public final /* synthetic */ y4a b;

                {
                    this.b = this;
                }

                @Override // shc
                public final void a(Object obj) {
                    byte b3 = b;
                    y4a y4aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            y4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            y4aVar.b(num.intValue() > 0);
                            y4aVar.d(false);
                            break;
                        default:
                            q7b q7bVar = (q7b) obj;
                            q7b selectedCategory = y4aVar.n.getSelectedCategory();
                            h6a h6aVar2 = y4aVar.G;
                            if (selectedCategory != q7bVar) {
                                h6aVar2.v(q7bVar.a, false, false);
                                y4aVar.n.O1(q7bVar);
                                break;
                            } else {
                                h6aVar2.v(null, false, false);
                                y4aVar.n.O1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, uxe.d(-1, -1.0f, nr7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.E8));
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
        ofFloat.addUpdateListener(new w79(this, (byte) 22));
        this.s.setDuration(120L);
        this.s.setInterpolator(q53.h);
        this.s.start();
    }

    public final void c(boolean z) {
        w0a w0aVar = this.w;
        if (!z) {
            if (w0aVar != null) {
                gl.r(w0aVar);
                this.w = null;
            }
            gl.Q3(this.c, false, true);
            return;
        }
        if (w0aVar == null) {
            w0a w0aVar2 = new w0a(this, (byte) 9);
            this.w = w0aVar2;
            gl.e3(w0aVar2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        v5a v5aVar;
        v5a v5aVar2;
        x0a x0aVar = this.f;
        byte b = x0aVar.k;
        bz bzVar = this.h;
        if (b != 2 || ((bzVar.length() == 0 && ((v5aVar2 = this.n) == null || v5aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (bzVar.length() > 0 || ((v5aVar = this.n) != null && v5aVar.w3 > 0.5f && (v5aVar.r3 || v5aVar.getSelectedCategory() != null))) ? 1 : 0;
            x0aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? ve6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        h6a h6aVar = this.H;
        aw8 aw8Var = h6aVar.h0;
        y4a y4aVar = h6aVar.g0;
        h5a h5aVar = h6aVar.V;
        if (h5aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = aw8Var.getX() + y4aVar.getX();
            float y = aw8Var.getY() + y4aVar.getY();
            r82 r82Var = (r82) h5aVar;
            k63 k63Var = (k63) r82Var.b;
            j63 j63Var = k63Var.a;
            y89 y89Var = (y89) r82Var.c;
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            y89Var.getDelegate().q(canvas, rectF, 0.0f, j63Var.getX() + x, (k63Var.z == 1 ? j63Var.getY() - gl.m : j63Var.getY() + k63Var.c.getY()) + y, nr7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (sl5.b(this)) {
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

    @Override // vsb
    public final void updateColors() {
        FrameLayout frameLayout;
        ysb ysbVar = this.G.a1;
        try {
            x0a x0aVar = this.f;
            if (x0aVar != null) {
                x0aVar.a(ctb.v0(ctb.Bf, ysbVar));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = ctb.p1(0.06f, ctb.v0(ctb.E8, ysbVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (p1 != this.F) {
                    ctb.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = p1;
            }
        }
        ShapeDrawable b0 = ctb.b0(gl.M(18.0f), p1);
        this.E = b0;
        frameLayout.setBackground(b0);
        this.F = p1;
    }
}
