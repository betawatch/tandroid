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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zga extends FrameLayout implements c6c {
    public ShapeDrawable H;
    public int I;
    public final /* synthetic */ iia J;
    public final /* synthetic */ iia K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final no3 d;
    public final View e;
    public final uca f;
    public final g00 h;
    public xha n;
    public float r;
    public ValueAnimator s;
    public w0a w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zga(iia iiaVar, Context context, boolean z) {
        super(context);
        f6c f6cVar = iiaVar.d1;
        this.K = iiaVar;
        this.J = iiaVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            m7c.h(j6c.A8, f6cVar, this);
        }
        int M = cm.M(18.0f);
        int i = j6c.tf;
        Drawable Y = j6c.Y(M, j6c.u0(i, f6cVar));
        i7c M2 = m7c.M(i);
        frameLayout.setBackground(Y);
        m7c.j(frameLayout, Y, M2, null, f6cVar);
        frameLayout.setClipToOutline(true);
        float M3 = cm.M(18.0f);
        tj tjVar = t2d.a;
        frameLayout.setOutlineProvider(new r2d(0, M3));
        addView(frameLayout, zdf.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        uca ucaVar = new uca();
        this.f = ucaVar;
        ucaVar.c(0, false, false);
        int i2 = j6c.vf;
        ucaVar.a(j6c.u0(i2, f6cVar));
        imageView.setImageDrawable(ucaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: tha
            public final /* synthetic */ zga b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                zga zgaVar = this.b;
                switch (b3) {
                    case 0:
                        g00 g00Var = zgaVar.h;
                        if (zgaVar.f.k == 1) {
                            g00Var.setText("");
                            zgaVar.J.u(null, true, false);
                            xha xhaVar = zgaVar.n;
                            if (xhaVar != null) {
                                xhaVar.P1(null);
                                zgaVar.n.Q1(true, true);
                                zgaVar.n.N1();
                            }
                            g00Var.clearAnimation();
                            g00Var.animate().translationX(0.0f).setInterpolator(i83.h).start();
                            zgaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        iia iiaVar2 = zgaVar.J;
                        if (!iiaVar2.s()) {
                            iiaVar2.o();
                            zgaVar.h.requestFocus();
                            iiaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        g00 g00Var2 = zgaVar.h;
                        g00Var2.setText("");
                        zgaVar.J.u(null, true, false);
                        xha xhaVar2 = zgaVar.n;
                        if (xhaVar2 != null) {
                            xhaVar2.P1(null);
                            zgaVar.n.Q1(true, true);
                        }
                        g00Var2.clearAnimation();
                        g00Var2.animate().translationX(0.0f).setInterpolator(i83.h).start();
                        zgaVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, zdf.e(36, 36, 51));
        no3 no3Var = new no3(this, context, z);
        this.d = no3Var;
        frameLayout.addView(no3Var, zdf.d(-1, -1.0f, v18.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        g00 g00Var = new g00(this, context, f6cVar, (byte) 3);
        this.h = g00Var;
        g00Var.addTextChangedListener(new xr6(this, (byte) 12));
        g00Var.setBackground(null);
        g00Var.setPadding(0, 0, cm.M(4.0f), 0);
        g00Var.setTextSize(1, 16.0f);
        g00Var.setHint(on6.M0(2131745440, null));
        m7c.D(g00Var, i2, f6cVar);
        m7c.X(g00Var, j6c.A6, f6cVar);
        g00Var.setImeOptions(268435459);
        m7c.l(g00Var, 30, j6c.vi, f6cVar);
        g00Var.setCursorSize(cm.M(20.0f));
        g00Var.setGravity(19);
        g00Var.setCursorWidth(1.5f);
        g00Var.setMaxLines(1);
        g00Var.setSingleLine(true);
        g00Var.setLines(1);
        g00Var.setTranslationY(cm.M(-1.0f));
        no3Var.addView(g00Var, zdf.d(-1, -1.0f, v18.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = y40.e(context, R.drawable.gradient_right);
            m7c.x(this, e, i, f6cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            no3Var.addView(view, zdf.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: tha
            public final /* synthetic */ zga b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                zga zgaVar = this.b;
                switch (b3) {
                    case 0:
                        g00 g00Var2 = zgaVar.h;
                        if (zgaVar.f.k == 1) {
                            g00Var2.setText("");
                            zgaVar.J.u(null, true, false);
                            xha xhaVar = zgaVar.n;
                            if (xhaVar != null) {
                                xhaVar.P1(null);
                                zgaVar.n.Q1(true, true);
                                zgaVar.n.N1();
                            }
                            g00Var2.clearAnimation();
                            g00Var2.animate().translationX(0.0f).setInterpolator(i83.h).start();
                            zgaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        iia iiaVar2 = zgaVar.J;
                        if (!iiaVar2.s()) {
                            iiaVar2.o();
                            zgaVar.h.requestFocus();
                            iiaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        g00 g00Var22 = zgaVar.h;
                        g00Var22.setText("");
                        zgaVar.J.u(null, true, false);
                        xha xhaVar2 = zgaVar.n;
                        if (xhaVar2 != null) {
                            xhaVar2.P1(null);
                            zgaVar.n.Q1(true, true);
                        }
                        g00Var22.clearAnimation();
                        g00Var22.animate().translationX(0.0f).setInterpolator(i83.h).start();
                        zgaVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i3, f6cVar), 1, cm.M(15.0f));
        i7c M4 = m7c.M(i3);
        imageView2.setBackground(c0);
        m7c.j(imageView2, c0, null, M4, f6cVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: tha
            public final /* synthetic */ zga b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                zga zgaVar = this.b;
                switch (b32) {
                    case 0:
                        g00 g00Var2 = zgaVar.h;
                        if (zgaVar.f.k == 1) {
                            g00Var2.setText("");
                            zgaVar.J.u(null, true, false);
                            xha xhaVar = zgaVar.n;
                            if (xhaVar != null) {
                                xhaVar.P1(null);
                                zgaVar.n.Q1(true, true);
                                zgaVar.n.N1();
                            }
                            g00Var2.clearAnimation();
                            g00Var2.animate().translationX(0.0f).setInterpolator(i83.h).start();
                            zgaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        iia iiaVar2 = zgaVar.J;
                        if (!iiaVar2.s()) {
                            iiaVar2.o();
                            zgaVar.h.requestFocus();
                            iiaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        g00 g00Var22 = zgaVar.h;
                        g00Var22.setText("");
                        zgaVar.J.u(null, true, false);
                        xha xhaVar2 = zgaVar.n;
                        if (xhaVar2 != null) {
                            xhaVar2.P1(null);
                            zgaVar.n.Q1(true, true);
                        }
                        g00Var22.clearAnimation();
                        g00Var22.animate().translationX(0.0f).setInterpolator(i83.h).start();
                        zgaVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, zdf.e(36, 36, 53));
        if (vt5.d) {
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
        iia iiaVar = this.J;
        int i = iiaVar.d0;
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
                xha xhaVar = new xha(this, getContext(), i2, iiaVar.d1);
                this.n = xhaVar;
                xhaVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                xha xhaVar2 = this.n;
                g00 g00Var = this.h;
                xhaVar2.setDontOccupyWidth((int) g00Var.getPaint().measureText(((Object) g00Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new yvc(this) { // from class: uha
                    public final /* synthetic */ zga b;

                    {
                        this.b = this;
                    }

                    @Override // yvc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        zga zgaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                zgaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                zgaVar.b(num.intValue() > 0);
                                zgaVar.d(false);
                                break;
                            default:
                                ikb ikbVar = (ikb) obj;
                                ikb selectedCategory = zgaVar.n.getSelectedCategory();
                                iia iiaVar2 = zgaVar.J;
                                if (selectedCategory != ikbVar) {
                                    iiaVar2.u(ikbVar.a, false, false);
                                    zgaVar.n.P1(ikbVar);
                                    break;
                                } else {
                                    iiaVar2.u(null, false, false);
                                    zgaVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new yvc(this) { // from class: uha
                    public final /* synthetic */ zga b;

                    {
                        this.b = this;
                    }

                    @Override // yvc
                    public final void a(Object obj) {
                        byte b3 = b;
                        zga zgaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                zgaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                zgaVar.b(num.intValue() > 0);
                                zgaVar.d(false);
                                break;
                            default:
                                ikb ikbVar = (ikb) obj;
                                ikb selectedCategory = zgaVar.n.getSelectedCategory();
                                iia iiaVar2 = zgaVar.J;
                                if (selectedCategory != ikbVar) {
                                    iiaVar2.u(ikbVar.a, false, false);
                                    zgaVar.n.P1(ikbVar);
                                    break;
                                } else {
                                    iiaVar2.u(null, false, false);
                                    zgaVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, zdf.d(-1, -1.0f, v18.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            xha xhaVar3 = new xha(this, getContext(), i2, iiaVar.d1);
            this.n = xhaVar3;
            xhaVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            xha xhaVar22 = this.n;
            g00 g00Var2 = this.h;
            xhaVar22.setDontOccupyWidth((int) g00Var2.getPaint().measureText(((Object) g00Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new yvc(this) { // from class: uha
                public final /* synthetic */ zga b;

                {
                    this.b = this;
                }

                @Override // yvc
                public final void a(Object obj) {
                    byte b3 = b2;
                    zga zgaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            zgaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            zgaVar.b(num.intValue() > 0);
                            zgaVar.d(false);
                            break;
                        default:
                            ikb ikbVar = (ikb) obj;
                            ikb selectedCategory = zgaVar.n.getSelectedCategory();
                            iia iiaVar2 = zgaVar.J;
                            if (selectedCategory != ikbVar) {
                                iiaVar2.u(ikbVar.a, false, false);
                                zgaVar.n.P1(ikbVar);
                                break;
                            } else {
                                iiaVar2.u(null, false, false);
                                zgaVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new yvc(this) { // from class: uha
                public final /* synthetic */ zga b;

                {
                    this.b = this;
                }

                @Override // yvc
                public final void a(Object obj) {
                    byte b3 = b;
                    zga zgaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            zgaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            zgaVar.b(num.intValue() > 0);
                            zgaVar.d(false);
                            break;
                        default:
                            ikb ikbVar = (ikb) obj;
                            ikb selectedCategory = zgaVar.n.getSelectedCategory();
                            iia iiaVar2 = zgaVar.J;
                            if (selectedCategory != ikbVar) {
                                iiaVar2.u(ikbVar.a, false, false);
                                zgaVar.n.P1(ikbVar);
                                break;
                            } else {
                                iiaVar2.u(null, false, false);
                                zgaVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, zdf.d(-1, -1.0f, v18.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.y8));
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
        ofFloat.addUpdateListener(new vha(this, (byte) 0));
        this.s.setDuration(120L);
        this.s.setInterpolator(i83.h);
        this.s.start();
    }

    public final void c(boolean z) {
        w0a w0aVar = this.w;
        if (!z) {
            if (w0aVar != null) {
                cm.r(w0aVar);
                this.w = null;
            }
            cm.S3(this.c, false, true);
            return;
        }
        if (w0aVar == null) {
            w0a w0aVar2 = new w0a(this, (byte) 24);
            this.w = w0aVar2;
            cm.g3(w0aVar2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        xha xhaVar;
        xha xhaVar2;
        uca ucaVar = this.f;
        byte b = ucaVar.k;
        g00 g00Var = this.h;
        if (b != 2 || ((g00Var.length() == 0 && ((xhaVar2 = this.n) == null || xhaVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (g00Var.length() > 0 || ((xhaVar = this.n) != null && xhaVar.A3 > 0.5f && (xhaVar.v3 || xhaVar.getSelectedCategory() != null))) ? 1 : 0;
            ucaVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? on6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        iia iiaVar = this.K;
        d79 d79Var = iiaVar.k0;
        zga zgaVar = iiaVar.j0;
        iha ihaVar = iiaVar.b0;
        if (ihaVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = d79Var.getX() + zgaVar.getX();
            float y = d79Var.getY() + zgaVar.getY();
            oa2 oa2Var = (oa2) ihaVar;
            c93 c93Var = (c93) oa2Var.b;
            b93 b93Var = c93Var.a;
            hk9 hk9Var = (hk9) oa2Var.c;
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            hk9Var.getDelegate().K(canvas, rectF, 0.0f, b93Var.getX() + x, (c93Var.z == 1 ? b93Var.getY() - cm.m : b93Var.getY() + c93Var.c.getY()) + y, v18.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (vt5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(52.0f), TLObject.FLAG_30));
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

    @Override // c6c
    public final void updateColors() {
        FrameLayout frameLayout;
        f6c f6cVar = this.J.d1;
        try {
            uca ucaVar = this.f;
            if (ucaVar != null) {
                ucaVar.a(j6c.u0(j6c.vf, f6cVar));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = j6c.p1(0.06f, j6c.u0(j6c.y8, f6cVar));
        if (this.H != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.H;
            if (background == shapeDrawable) {
                if (p1 != this.I) {
                    j6c.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.I = p1;
            }
        }
        ShapeDrawable Y = j6c.Y(cm.M(18.0f), p1);
        this.H = Y;
        frameLayout.setBackground(Y);
        this.I = p1;
    }
}
