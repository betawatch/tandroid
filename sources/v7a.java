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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v7a extends FrameLayout implements bwb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ e9a G;
    public final /* synthetic */ e9a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ml3 d;
    public final View e;
    public final s3a f;
    public final zz h;
    public s8a n;
    public float r;
    public ValueAnimator s;
    public mw9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7a(e9a e9aVar, Context context, boolean z) {
        super(context);
        ewb ewbVar = e9aVar.a1;
        this.H = e9aVar;
        this.G = e9aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            hxb.h(jwb.G8, ewbVar, this);
        }
        int M = am.M(18.0f);
        int i = jwb.zf;
        Drawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        frameLayout.setBackground(b0);
        hxb.j(frameLayout, b0, M2, null, ewbVar);
        frameLayout.setClipToOutline(true);
        float M3 = am.M(18.0f);
        rj rjVar = gqc.a;
        frameLayout.setOutlineProvider(new eqc(0, M3));
        addView(frameLayout, b1f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        s3a s3aVar = new s3a();
        this.f = s3aVar;
        s3aVar.c(0, false, false);
        int i2 = jwb.Bf;
        s3aVar.a(jwb.w0(i2, ewbVar));
        imageView.setImageDrawable(s3aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: p8a
            public final /* synthetic */ v7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                v7a v7aVar = this.b;
                switch (b3) {
                    case 0:
                        zz zzVar = v7aVar.h;
                        if (v7aVar.f.k == 1) {
                            zzVar.setText("");
                            v7aVar.G.v(null, true, false);
                            s8a s8aVar = v7aVar.n;
                            if (s8aVar != null) {
                                s8aVar.P1(null);
                                v7aVar.n.Q1(true, true);
                                v7aVar.n.N1();
                            }
                            zzVar.clearAnimation();
                            zzVar.animate().translationX(0.0f).setInterpolator(r63.h).start();
                            v7aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        e9a e9aVar2 = v7aVar.G;
                        if (!e9aVar2.t()) {
                            e9aVar2.p();
                            v7aVar.h.requestFocus();
                            e9aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        zz zzVar2 = v7aVar.h;
                        zzVar2.setText("");
                        v7aVar.G.v(null, true, false);
                        s8a s8aVar2 = v7aVar.n;
                        if (s8aVar2 != null) {
                            s8aVar2.P1(null);
                            v7aVar.n.Q1(true, true);
                        }
                        zzVar2.clearAnimation();
                        zzVar2.animate().translationX(0.0f).setInterpolator(r63.h).start();
                        v7aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, b1f.e(36, 36, 51));
        ml3 ml3Var = new ml3(this, context, z);
        this.d = ml3Var;
        frameLayout.addView(ml3Var, b1f.d(-1, -1.0f, ru7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        zz zzVar = new zz(this, context, ewbVar, (byte) 3);
        this.h = zzVar;
        zzVar.addTextChangedListener(new rl6(this, (byte) 12));
        zzVar.setBackground(null);
        zzVar.setPadding(0, 0, am.M(4.0f), 0);
        zzVar.setTextSize(1, 16.0f);
        zzVar.setHint(jh6.M0(2131745492, null));
        hxb.D(zzVar, i2, ewbVar);
        hxb.X(zzVar, jwb.G6, ewbVar);
        zzVar.setImeOptions(268435459);
        hxb.l(zzVar, 30, jwb.Bi, ewbVar);
        zzVar.setCursorSize(am.M(20.0f));
        zzVar.setGravity(19);
        zzVar.setCursorWidth(1.5f);
        zzVar.setMaxLines(1);
        zzVar.setSingleLine(true);
        zzVar.setLines(1);
        zzVar.setTranslationY(am.M(-1.0f));
        ml3Var.addView(zzVar, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = j10.e(context, R.drawable.gradient_right);
            hxb.x(this, e, i, ewbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            ml3Var.addView(view, b1f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: p8a
            public final /* synthetic */ v7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                v7a v7aVar = this.b;
                switch (b3) {
                    case 0:
                        zz zzVar2 = v7aVar.h;
                        if (v7aVar.f.k == 1) {
                            zzVar2.setText("");
                            v7aVar.G.v(null, true, false);
                            s8a s8aVar = v7aVar.n;
                            if (s8aVar != null) {
                                s8aVar.P1(null);
                                v7aVar.n.Q1(true, true);
                                v7aVar.n.N1();
                            }
                            zzVar2.clearAnimation();
                            zzVar2.animate().translationX(0.0f).setInterpolator(r63.h).start();
                            v7aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        e9a e9aVar2 = v7aVar.G;
                        if (!e9aVar2.t()) {
                            e9aVar2.p();
                            v7aVar.h.requestFocus();
                            e9aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        zz zzVar22 = v7aVar.h;
                        zzVar22.setText("");
                        v7aVar.G.v(null, true, false);
                        s8a s8aVar2 = v7aVar.n;
                        if (s8aVar2 != null) {
                            s8aVar2.P1(null);
                            v7aVar.n.Q1(true, true);
                        }
                        zzVar22.clearAnimation();
                        zzVar22.animate().translationX(0.0f).setInterpolator(r63.h).start();
                        v7aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i3, ewbVar), 1, am.M(15.0f));
        dxb M4 = hxb.M(i3);
        imageView2.setBackground(f0);
        hxb.j(imageView2, f0, null, M4, ewbVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: p8a
            public final /* synthetic */ v7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                v7a v7aVar = this.b;
                switch (b32) {
                    case 0:
                        zz zzVar2 = v7aVar.h;
                        if (v7aVar.f.k == 1) {
                            zzVar2.setText("");
                            v7aVar.G.v(null, true, false);
                            s8a s8aVar = v7aVar.n;
                            if (s8aVar != null) {
                                s8aVar.P1(null);
                                v7aVar.n.Q1(true, true);
                                v7aVar.n.N1();
                            }
                            zzVar2.clearAnimation();
                            zzVar2.animate().translationX(0.0f).setInterpolator(r63.h).start();
                            v7aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        e9a e9aVar2 = v7aVar.G;
                        if (!e9aVar2.t()) {
                            e9aVar2.p();
                            v7aVar.h.requestFocus();
                            e9aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        zz zzVar22 = v7aVar.h;
                        zzVar22.setText("");
                        v7aVar.G.v(null, true, false);
                        s8a s8aVar2 = v7aVar.n;
                        if (s8aVar2 != null) {
                            s8aVar2.P1(null);
                            v7aVar.n.Q1(true, true);
                        }
                        zzVar22.clearAnimation();
                        zzVar22.animate().translationX(0.0f).setInterpolator(r63.h).start();
                        v7aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, b1f.e(36, 36, 53));
        if (do5.d) {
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
        e9a e9aVar = this.G;
        int i = e9aVar.a0;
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
                s8a s8aVar = new s8a(this, getContext(), i2, e9aVar.a1);
                this.n = s8aVar;
                s8aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                s8a s8aVar2 = this.n;
                zz zzVar = this.h;
                s8aVar2.setDontOccupyWidth((int) zzVar.getPaint().measureText(((Object) zzVar.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new xkc(this) { // from class: q8a
                    public final /* synthetic */ v7a b;

                    {
                        this.b = this;
                    }

                    @Override // xkc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        v7a v7aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                v7aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                v7aVar.b(num.intValue() > 0);
                                v7aVar.d(false);
                                break;
                            default:
                                xab xabVar = (xab) obj;
                                xab selectedCategory = v7aVar.n.getSelectedCategory();
                                e9a e9aVar2 = v7aVar.G;
                                if (selectedCategory != xabVar) {
                                    e9aVar2.v(xabVar.a, false, false);
                                    v7aVar.n.P1(xabVar);
                                    break;
                                } else {
                                    e9aVar2.v(null, false, false);
                                    v7aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new xkc(this) { // from class: q8a
                    public final /* synthetic */ v7a b;

                    {
                        this.b = this;
                    }

                    @Override // xkc
                    public final void a(Object obj) {
                        byte b3 = b;
                        v7a v7aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                v7aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                v7aVar.b(num.intValue() > 0);
                                v7aVar.d(false);
                                break;
                            default:
                                xab xabVar = (xab) obj;
                                xab selectedCategory = v7aVar.n.getSelectedCategory();
                                e9a e9aVar2 = v7aVar.G;
                                if (selectedCategory != xabVar) {
                                    e9aVar2.v(xabVar.a, false, false);
                                    v7aVar.n.P1(xabVar);
                                    break;
                                } else {
                                    e9aVar2.v(null, false, false);
                                    v7aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, b1f.d(-1, -1.0f, ru7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            s8a s8aVar3 = new s8a(this, getContext(), i2, e9aVar.a1);
            this.n = s8aVar3;
            s8aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            s8a s8aVar22 = this.n;
            zz zzVar2 = this.h;
            s8aVar22.setDontOccupyWidth((int) zzVar2.getPaint().measureText(((Object) zzVar2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new xkc(this) { // from class: q8a
                public final /* synthetic */ v7a b;

                {
                    this.b = this;
                }

                @Override // xkc
                public final void a(Object obj) {
                    byte b3 = b2;
                    v7a v7aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            v7aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            v7aVar.b(num.intValue() > 0);
                            v7aVar.d(false);
                            break;
                        default:
                            xab xabVar = (xab) obj;
                            xab selectedCategory = v7aVar.n.getSelectedCategory();
                            e9a e9aVar2 = v7aVar.G;
                            if (selectedCategory != xabVar) {
                                e9aVar2.v(xabVar.a, false, false);
                                v7aVar.n.P1(xabVar);
                                break;
                            } else {
                                e9aVar2.v(null, false, false);
                                v7aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new xkc(this) { // from class: q8a
                public final /* synthetic */ v7a b;

                {
                    this.b = this;
                }

                @Override // xkc
                public final void a(Object obj) {
                    byte b3 = b;
                    v7a v7aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            v7aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            v7aVar.b(num.intValue() > 0);
                            v7aVar.d(false);
                            break;
                        default:
                            xab xabVar = (xab) obj;
                            xab selectedCategory = v7aVar.n.getSelectedCategory();
                            e9a e9aVar2 = v7aVar.G;
                            if (selectedCategory != xabVar) {
                                e9aVar2.v(xabVar.a, false, false);
                                v7aVar.n.P1(xabVar);
                                break;
                            } else {
                                e9aVar2.v(null, false, false);
                                v7aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, b1f.d(-1, -1.0f, ru7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.E8));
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
        ofFloat.addUpdateListener(new e39(this, (byte) 28));
        this.s.setDuration(120L);
        this.s.setInterpolator(r63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        mw9 mw9Var = this.w;
        if (!z) {
            if (mw9Var != null) {
                am.r(mw9Var);
                this.w = null;
            }
            am.S3(this.c, false, true);
            return;
        }
        if (mw9Var == null) {
            mw9 mw9Var2 = new mw9(this, (byte) 19);
            this.w = mw9Var2;
            am.g3(mw9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        s8a s8aVar;
        s8a s8aVar2;
        s3a s3aVar = this.f;
        byte b = s3aVar.k;
        zz zzVar = this.h;
        if (b != 2 || ((zzVar.length() == 0 && ((s8aVar2 = this.n) == null || s8aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (zzVar.length() > 0 || ((s8aVar = this.n) != null && s8aVar.x3 > 0.5f && (s8aVar.s3 || s8aVar.getSelectedCategory() != null))) ? 1 : 0;
            s3aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? jh6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        e9a e9aVar = this.H;
        dz8 dz8Var = e9aVar.h0;
        v7a v7aVar = e9aVar.g0;
        e8a e8aVar = e9aVar.V;
        if (e8aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = dz8Var.getX() + v7aVar.getX();
            float y = dz8Var.getY() + v7aVar.getY();
            l92 l92Var = (l92) e8aVar;
            l73 l73Var = (l73) l92Var.b;
            k73 k73Var = l73Var.a;
            ec9 ec9Var = (ec9) l92Var.c;
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            ec9Var.getDelegate().r(canvas, rectF, 0.0f, k73Var.getX() + x, (l73Var.z == 1 ? k73Var.getY() - am.m : k73Var.getY() + l73Var.c.getY()) + y, ru7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (do5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(52.0f), TLObject.FLAG_30));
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

    @Override // bwb
    public final void updateColors() {
        FrameLayout frameLayout;
        ewb ewbVar = this.G.a1;
        try {
            s3a s3aVar = this.f;
            if (s3aVar != null) {
                s3aVar.a(jwb.w0(jwb.Bf, ewbVar));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int r1 = jwb.r1(0.06f, jwb.w0(jwb.E8, ewbVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (r1 != this.F) {
                    jwb.C1(r1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = r1;
            }
        }
        ShapeDrawable b0 = jwb.b0(am.M(18.0f), r1);
        this.E = b0;
        frameLayout.setBackground(b0);
        this.F = r1;
    }
}
