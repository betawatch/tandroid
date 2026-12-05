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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x6a extends FrameLayout implements evb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ g8a G;
    public final /* synthetic */ g8a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final dl3 d;
    public final View e;
    public final u2a f;
    public final pz h;
    public u7a n;
    public float r;
    public ValueAnimator s;
    public ax9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6a(g8a g8aVar, Context context, boolean z) {
        super(context);
        hvb hvbVar = g8aVar.a1;
        this.H = g8aVar;
        this.G = g8aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            jwb.h(lvb.G8, hvbVar, this);
        }
        int M = pl.M(18.0f);
        int i = lvb.zf;
        Drawable b0 = lvb.b0(M, lvb.v0(i, hvbVar));
        fwb M2 = jwb.M(i);
        frameLayout.setBackground(b0);
        jwb.j(frameLayout, b0, M2, null, hvbVar);
        frameLayout.setClipToOutline(true);
        float M3 = pl.M(18.0f);
        gj gjVar = ppc.a;
        frameLayout.setOutlineProvider(new npc(0, M3));
        addView(frameLayout, j0f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        u2a u2aVar = new u2a();
        this.f = u2aVar;
        u2aVar.c(0, false, false);
        int i2 = lvb.Bf;
        u2aVar.a(lvb.v0(i2, hvbVar));
        imageView.setImageDrawable(u2aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: r7a
            public final /* synthetic */ x6a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                x6a x6aVar = this.b;
                switch (b3) {
                    case 0:
                        pz pzVar = x6aVar.h;
                        if (x6aVar.f.k == 1) {
                            pzVar.setText("");
                            x6aVar.G.v(null, true, false);
                            u7a u7aVar = x6aVar.n;
                            if (u7aVar != null) {
                                u7aVar.O1(null);
                                x6aVar.n.P1(true, true);
                                x6aVar.n.M1();
                            }
                            pzVar.clearAnimation();
                            pzVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            x6aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        g8a g8aVar2 = x6aVar.G;
                        if (!g8aVar2.t()) {
                            g8aVar2.p();
                            x6aVar.h.requestFocus();
                            g8aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        pz pzVar2 = x6aVar.h;
                        pzVar2.setText("");
                        x6aVar.G.v(null, true, false);
                        u7a u7aVar2 = x6aVar.n;
                        if (u7aVar2 != null) {
                            u7aVar2.O1(null);
                            x6aVar.n.P1(true, true);
                        }
                        pzVar2.clearAnimation();
                        pzVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        x6aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, j0f.e(36, 36, 51));
        dl3 dl3Var = new dl3(this, context, z);
        this.d = dl3Var;
        frameLayout.addView(dl3Var, j0f.d(-1, -1.0f, rt7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        pz pzVar = new pz(this, context, hvbVar, (byte) 3);
        this.h = pzVar;
        pzVar.addTextChangedListener(new am6(this, (byte) 10));
        pzVar.setBackground(null);
        pzVar.setPadding(0, 0, pl.M(4.0f), 0);
        pzVar.setTextSize(1, 16.0f);
        pzVar.setHint(ag6.M0(2131745508, null));
        jwb.D(pzVar, i2, hvbVar);
        jwb.X(pzVar, lvb.G6, hvbVar);
        pzVar.setImeOptions(268435459);
        jwb.l(pzVar, 30, lvb.Di, hvbVar);
        pzVar.setCursorSize(pl.M(20.0f));
        pzVar.setGravity(19);
        pzVar.setCursorWidth(1.5f);
        pzVar.setMaxLines(1);
        pzVar.setSingleLine(true);
        pzVar.setLines(1);
        pzVar.setTranslationY(pl.M(-1.0f));
        dl3Var.addView(pzVar, j0f.d(-1, -1.0f, rt7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = a10.e(context, R.drawable.gradient_right);
            jwb.x(this, e, i, hvbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            dl3Var.addView(view, j0f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: r7a
            public final /* synthetic */ x6a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                x6a x6aVar = this.b;
                switch (b3) {
                    case 0:
                        pz pzVar2 = x6aVar.h;
                        if (x6aVar.f.k == 1) {
                            pzVar2.setText("");
                            x6aVar.G.v(null, true, false);
                            u7a u7aVar = x6aVar.n;
                            if (u7aVar != null) {
                                u7aVar.O1(null);
                                x6aVar.n.P1(true, true);
                                x6aVar.n.M1();
                            }
                            pzVar2.clearAnimation();
                            pzVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            x6aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        g8a g8aVar2 = x6aVar.G;
                        if (!g8aVar2.t()) {
                            g8aVar2.p();
                            x6aVar.h.requestFocus();
                            g8aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        pz pzVar22 = x6aVar.h;
                        pzVar22.setText("");
                        x6aVar.G.v(null, true, false);
                        u7a u7aVar2 = x6aVar.n;
                        if (u7aVar2 != null) {
                            u7aVar2.O1(null);
                            x6aVar.n.P1(true, true);
                        }
                        pzVar22.clearAnimation();
                        pzVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        x6aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new e7(this));
        int i3 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i3, hvbVar), 1, pl.M(15.0f));
        fwb M4 = jwb.M(i3);
        imageView2.setBackground(f0);
        jwb.j(imageView2, f0, null, M4, hvbVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: r7a
            public final /* synthetic */ x6a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                x6a x6aVar = this.b;
                switch (b32) {
                    case 0:
                        pz pzVar2 = x6aVar.h;
                        if (x6aVar.f.k == 1) {
                            pzVar2.setText("");
                            x6aVar.G.v(null, true, false);
                            u7a u7aVar = x6aVar.n;
                            if (u7aVar != null) {
                                u7aVar.O1(null);
                                x6aVar.n.P1(true, true);
                                x6aVar.n.M1();
                            }
                            pzVar2.clearAnimation();
                            pzVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            x6aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        g8a g8aVar2 = x6aVar.G;
                        if (!g8aVar2.t()) {
                            g8aVar2.p();
                            x6aVar.h.requestFocus();
                            g8aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        pz pzVar22 = x6aVar.h;
                        pzVar22.setText("");
                        x6aVar.G.v(null, true, false);
                        u7a u7aVar2 = x6aVar.n;
                        if (u7aVar2 != null) {
                            u7aVar2.O1(null);
                            x6aVar.n.P1(true, true);
                        }
                        pzVar22.clearAnimation();
                        pzVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        x6aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, j0f.e(36, 36, 53));
        if (um5.d) {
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
        g8a g8aVar = this.G;
        int i = g8aVar.a0;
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
                u7a u7aVar = new u7a(this, getContext(), i2, g8aVar.a1);
                this.n = u7aVar;
                u7aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                u7a u7aVar2 = this.n;
                pz pzVar = this.h;
                u7aVar2.setDontOccupyWidth((int) pzVar.getPaint().measureText(((Object) pzVar.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new fkc(this) { // from class: s7a
                    public final /* synthetic */ x6a b;

                    {
                        this.b = this;
                    }

                    @Override // fkc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        x6a x6aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                x6aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                x6aVar.b(num.intValue() > 0);
                                x6aVar.d(false);
                                break;
                            default:
                                x9b x9bVar = (x9b) obj;
                                x9b selectedCategory = x6aVar.n.getSelectedCategory();
                                g8a g8aVar2 = x6aVar.G;
                                if (selectedCategory != x9bVar) {
                                    g8aVar2.v(x9bVar.a, false, false);
                                    x6aVar.n.O1(x9bVar);
                                    break;
                                } else {
                                    g8aVar2.v(null, false, false);
                                    x6aVar.n.O1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new fkc(this) { // from class: s7a
                    public final /* synthetic */ x6a b;

                    {
                        this.b = this;
                    }

                    @Override // fkc
                    public final void a(Object obj) {
                        byte b3 = b;
                        x6a x6aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                x6aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                x6aVar.b(num.intValue() > 0);
                                x6aVar.d(false);
                                break;
                            default:
                                x9b x9bVar = (x9b) obj;
                                x9b selectedCategory = x6aVar.n.getSelectedCategory();
                                g8a g8aVar2 = x6aVar.G;
                                if (selectedCategory != x9bVar) {
                                    g8aVar2.v(x9bVar.a, false, false);
                                    x6aVar.n.O1(x9bVar);
                                    break;
                                } else {
                                    g8aVar2.v(null, false, false);
                                    x6aVar.n.O1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, j0f.d(-1, -1.0f, rt7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            u7a u7aVar3 = new u7a(this, getContext(), i2, g8aVar.a1);
            this.n = u7aVar3;
            u7aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            u7a u7aVar22 = this.n;
            pz pzVar2 = this.h;
            u7aVar22.setDontOccupyWidth((int) pzVar2.getPaint().measureText(((Object) pzVar2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new fkc(this) { // from class: s7a
                public final /* synthetic */ x6a b;

                {
                    this.b = this;
                }

                @Override // fkc
                public final void a(Object obj) {
                    byte b3 = b2;
                    x6a x6aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            x6aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            x6aVar.b(num.intValue() > 0);
                            x6aVar.d(false);
                            break;
                        default:
                            x9b x9bVar = (x9b) obj;
                            x9b selectedCategory = x6aVar.n.getSelectedCategory();
                            g8a g8aVar2 = x6aVar.G;
                            if (selectedCategory != x9bVar) {
                                g8aVar2.v(x9bVar.a, false, false);
                                x6aVar.n.O1(x9bVar);
                                break;
                            } else {
                                g8aVar2.v(null, false, false);
                                x6aVar.n.O1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new fkc(this) { // from class: s7a
                public final /* synthetic */ x6a b;

                {
                    this.b = this;
                }

                @Override // fkc
                public final void a(Object obj) {
                    byte b3 = b;
                    x6a x6aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            x6aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            x6aVar.b(num.intValue() > 0);
                            x6aVar.d(false);
                            break;
                        default:
                            x9b x9bVar = (x9b) obj;
                            x9b selectedCategory = x6aVar.n.getSelectedCategory();
                            g8a g8aVar2 = x6aVar.G;
                            if (selectedCategory != x9bVar) {
                                g8aVar2.v(x9bVar.a, false, false);
                                x6aVar.n.O1(x9bVar);
                                break;
                            } else {
                                g8aVar2.v(null, false, false);
                                x6aVar.n.O1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, j0f.d(-1, -1.0f, rt7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.E8));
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
        ofFloat.addUpdateListener(new e49(this, (byte) 26));
        this.s.setDuration(120L);
        this.s.setInterpolator(j63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        ax9 ax9Var = this.w;
        if (!z) {
            if (ax9Var != null) {
                pl.r(ax9Var);
                this.w = null;
            }
            pl.R3(this.c, false, true);
            return;
        }
        if (ax9Var == null) {
            ax9 ax9Var2 = new ax9(this, (byte) 15);
            this.w = ax9Var2;
            pl.f3(ax9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        u7a u7aVar;
        u7a u7aVar2;
        u2a u2aVar = this.f;
        byte b = u2aVar.k;
        pz pzVar = this.h;
        if (b != 2 || ((pzVar.length() == 0 && ((u7aVar2 = this.n) == null || u7aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (pzVar.length() > 0 || ((u7aVar = this.n) != null && u7aVar.w3 > 0.5f && (u7aVar.r3 || u7aVar.getSelectedCategory() != null))) ? 1 : 0;
            u2aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? ag6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        g8a g8aVar = this.H;
        yx8 yx8Var = g8aVar.h0;
        x6a x6aVar = g8aVar.g0;
        g7a g7aVar = g8aVar.V;
        if (g7aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = yx8Var.getX() + x6aVar.getX();
            float y = yx8Var.getY() + x6aVar.getY();
            e92 e92Var = (e92) g7aVar;
            d73 d73Var = (d73) e92Var.b;
            c73 c73Var = d73Var.a;
            za9 za9Var = (za9) e92Var.c;
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            za9Var.getDelegate().q(canvas, rectF, 0.0f, c73Var.getX() + x, (d73Var.z == 1 ? c73Var.getY() - pl.m : c73Var.getY() + d73Var.c.getY()) + y, rt7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (um5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(52.0f), TLObject.FLAG_30));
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

    @Override // evb
    public final void updateColors() {
        FrameLayout frameLayout;
        hvb hvbVar = this.G.a1;
        try {
            u2a u2aVar = this.f;
            if (u2aVar != null) {
                u2aVar.a(lvb.v0(lvb.Bf, hvbVar));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = lvb.p1(0.06f, lvb.v0(lvb.E8, hvbVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (p1 != this.F) {
                    lvb.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = p1;
            }
        }
        ShapeDrawable b0 = lvb.b0(pl.M(18.0f), p1);
        this.E = b0;
        frameLayout.setBackground(b0);
        this.F = p1;
    }
}
