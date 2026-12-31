// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xp0 extends FrameLayout {
    public final /* synthetic */ byte a = 7;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public xp0(la1 la1Var, Context context, zm4 zm4Var) {
        super(context);
        addView(zm4Var, g2i.c(-1.0f, -1));
        this.d = zm4Var;
        d79 d79Var = new d79(context);
        this.e = d79Var;
        d79Var.f(R.raw.utyan_call, ws7.u1, ws7.u1, null);
        d79Var.setAutoRepeat(false);
        addView(d79Var, g2i.d(ws7.u1, 110.0f, 17, 52.0f, 17.0f, 52.0f, 60.0f));
        d79Var.setOnClickListener(new d81(this, (byte) 3));
        TextView textView = new TextView(context);
        this.b = textView;
        qp8.y(textView, ave.A6, null, null, 2131748305);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        addView(textView, g2i.d(-1, -2.0f, 17, 17.0f, 40.0f, 17.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        String a0 = rf6.a0(null, null, 2131748304, Integer.valueOf(la1Var.getMessagesController().r4.O3.f()));
        if (pm.S1() && !pm.R1()) {
            a0 = a0.replace('\n', ' ');
        }
        textView2.setText(a0);
        bwe.X(textView2, ave.W6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView2, g2i.d(-1, -2.0f, 17, 17.0f, 80.0f, 17.0f, 0.0f));
        zm4Var.setAlpha(0.0f);
        d79Var.setAlpha(0.0f);
        textView.setAlpha(0.0f);
        textView2.setAlpha(0.0f);
        setOnTouchListener(new s8((byte) 19));
    }

    public final void a(boolean z) {
        ((ImageView) this.c).setVisibility(z ? 0 : 8);
        TextView textView = (TextView) this.b;
        boolean z2 = rf6.a0;
        textView.setLayoutParams(g2i.d(-1, -2.0f, 55, (z2 || !z) ? 22.0f : 53.0f, 14.0f, (z2 && z) ? 53.0f : 22.0f, 12.0f));
    }

    public final void b(int i, String str) {
        ((TextView) this.b).setText(str);
        ((ImageView) this.c).setImageDrawable(getContext().getDrawable(i));
    }

    public final void c() {
        ((d79) this.e).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(0.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(0.0f).setDuration(150L).start();
        ((zm4) this.d).animate().alpha(1.0f).setDuration(150L).start();
    }

    public final void d() {
        d79 d79Var = (d79) this.e;
        d79Var.animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.b).animate().alpha(1.0f).setDuration(150L).start();
        ((TextView) this.c).animate().alpha(1.0f).setDuration(150L).start();
        ((zm4) this.d).animate().alpha(0.0f).setDuration(150L).start();
        d79Var.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float globalXOffset;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        float globalXOffset2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                wue wueVar = (wue) obj2;
                Paint paint = (Paint) obj3;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                if (!limitPreviewView.T) {
                    paint.setColor(ave.u0(ave.U6, wueVar));
                } else if (limitPreviewView.g0 || limitPreviewView.V) {
                    paint.setColor(ave.u0(ave.c6, wueVar));
                } else {
                    paint.setColor(ave.u0(ave.Y6, wueVar));
                }
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                if (limitPreviewView.e()) {
                    canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), ((zp0) ((uf0) limitPreviewView.i0).b).C0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                } else {
                    canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
                }
                canvas.save();
                if (!limitPreviewView.T) {
                    canvas.clipRect(limitPreviewView.n, 0, getMeasuredWidth(), getMeasuredHeight());
                }
                Paint e = limitPreviewView.V ? limitPreviewView.O : limitPreviewView.e() ? (Paint) obj : kq8.d().e();
                ViewGroup viewGroup = limitPreviewView.H;
                if (viewGroup != null) {
                    jq8 jq8Var = limitPreviewView.I;
                    if (jq8Var != null) {
                        e = jq8Var.f;
                        float f = limitPreviewView.c;
                        float f2 = -limitPreviewView.J;
                        jq8Var.a();
                        Matrix matrix = jq8Var.e;
                        matrix.reset();
                        matrix.postScale(1.0f, f / 100.0f, 0.0f, 0.0f);
                        matrix.postTranslate(0.0f, f2);
                        jq8Var.d.setLocalMatrix(matrix);
                    } else {
                        float f3 = 0.0f;
                        for (View view = this; view != viewGroup; view = (View) view.getParent()) {
                            f3 += view.getY();
                        }
                        kq8 d = kq8.d();
                        int measuredWidth = viewGroup.getMeasuredWidth();
                        int measuredHeight = viewGroup.getMeasuredHeight();
                        globalXOffset2 = limitPreviewView.getGlobalXOffset();
                        d.f(globalXOffset2 - getLeft(), -f3, measuredWidth, measuredHeight);
                    }
                } else {
                    kq8 d2 = kq8.d();
                    int measuredWidth2 = limitPreviewView.getMeasuredWidth();
                    int measuredHeight2 = limitPreviewView.getMeasuredHeight();
                    globalXOffset = limitPreviewView.getGlobalXOffset();
                    d2.f(globalXOffset - getLeft(), -getTop(), measuredWidth2, measuredHeight2);
                }
                int alpha = e.getAlpha();
                if (limitPreviewView.c0 && (valueAnimator2 = limitPreviewView.m0) != null) {
                    e.setAlpha((int) ((1.0f - ((Float) valueAnimator2.getAnimatedValue()).floatValue()) * alpha));
                } else if (limitPreviewView.b0 && (valueAnimator = limitPreviewView.m0) != null) {
                    e.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * alpha));
                }
                if (limitPreviewView.T) {
                    if (limitPreviewView.P || limitPreviewView.Q) {
                        pm.P.set(limitPreviewView.n, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    } else {
                        pm.P.set(0.0f, 0.0f, limitPreviewView.n, getMeasuredHeight());
                    }
                }
                canvas.drawRoundRect(pm.P, pm.M(6.0f), pm.M(6.0f), e);
                e.setAlpha(alpha);
                canvas.restore();
                if (limitPreviewView.I == null && limitPreviewView.h0) {
                    invalidate();
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                Paint paint2 = (Paint) obj;
                paint2.setColor(ave.u0(ave.rj, (wue) obj2));
                kpa kpaVar = ((u76) this.e).d;
                canvas.drawLine(pm.M(18.0f), getHeight() / 2.0f, kpaVar.getLeft() - pm.M(20.0f), getHeight() / 2.0f, paint2);
                canvas.drawLine(pm.M(20.0f) + kpaVar.getRight(), getHeight() / 2.0f, getWidth() - pm.M(18.0f), getHeight() / 2.0f, paint2);
                RectF rectF2 = pm.P;
                rectF2.set(kpaVar.getLeft() - pm.M(15.0f), ((kpaVar.getBottom() + kpaVar.getTop()) - pm.M(30.0f)) / 2.0f, pm.M(15.0f) + kpaVar.getRight(), (pm.M(30.0f) + (kpaVar.getBottom() + kpaVar.getTop())) / 2.0f);
                canvas.save();
                canvas.translate(rectF2.left, rectF2.top);
                rectF2.set(0.0f, 0.0f, rectF2.width(), rectF2.height());
                jq8 jq8Var2 = (jq8) obj3;
                jq8Var2.e(rectF2);
                canvas.drawRoundRect(rectF2, pm.M(15.0f), pm.M(15.0f), jq8Var2.f);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 6:
                LinearGradient linearGradient = (LinearGradient) obj;
                Matrix matrix2 = (Matrix) obj2;
                Paint paint3 = (Paint) obj3;
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (!photoViewer.U4) {
                    int measuredHeight3 = photoViewer.r0.getVisibility() == 0 ? getMeasuredHeight() - pm.M(48.0f) : 0;
                    int i = photoViewer.g2;
                    if (i == 0 || i == 2 || i == -1) {
                        matrix2.reset();
                        float min = Math.min(pm.M(40.0f), getMeasuredHeight() - measuredHeight3);
                        matrix2.postTranslate(0.0f, measuredHeight3);
                        matrix2.postScale(1.0f, min / 16.0f);
                        linearGradient.setLocalMatrix(matrix2);
                        paint3.setShader(linearGradient);
                    } else {
                        paint3.setShader(null);
                        paint3.setColor(2130706432);
                    }
                    canvas.drawRect(0.0f, measuredHeight3, getMeasuredWidth(), getMeasuredHeight(), paint3);
                }
                super.dispatchDraw(canvas);
                break;
            case 7:
            case 8:
            default:
                super.dispatchDraw(canvas);
                break;
            case 9:
                Paint paint4 = (Paint) obj3;
                paint4.setColor(ave.u0(ave.b5, (wue) obj2));
                zbb zbbVar = (zbb) this.e;
                float max = Math.max(0.0f, zbbVar.y0());
                un unVar = (un) obj;
                float V1 = pm.V1(max, 0.0f, unVar.e(max < ((float) pm.m)));
                RectF rectF3 = pm.P;
                rectF3.set(zbbVar.v0, V1, getWidth() - zbbVar.v0, pm.M(14.0f) + getHeight());
                float M = (1.0f - unVar.c) * pm.M(14.0f);
                canvas.drawRoundRect(rectF3, M, M, paint4);
                zbbVar.p1.setTranslationY(Math.max(pm.M(8.0f) + pm.m, pm.M(14.0f) + V1));
                canvas.save();
                canvas.clipRect(zbbVar.v0, pm.M(14.0f) + pm.m, getWidth() - zbbVar.v0, getHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 9:
                float y = motionEvent.getY();
                zbb zbbVar = (zbb) this.e;
                if (y >= zbbVar.y0()) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                zbbVar.dismiss();
                return true;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                RectF rectF = (RectF) this.d;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), ((zp0) this.e).C0(getX() + ((ViewGroup) getParent()).getX(), ((ViewGroup) getParent().getParent().getParent()).getY()));
                invalidate();
                super.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 2:
                wue wueVar = (wue) this.d;
                f65 f65Var = (f65) this.b;
                f65 f65Var2 = (f65) this.c;
                boolean drawChild = super.drawChild(canvas, view, j);
                zy2 zy2Var = (zy2) this.e;
                int i = (int) zy2Var.R1.f;
                if (view == zy2Var.b2 && i > 0) {
                    f65Var2.setBounds(0, pm.M(40.0f), getWidth(), pm.M(48.0f));
                    int i2 = ave.b5;
                    f65Var2.b(ave.u0(i2, wueVar));
                    f65Var2.draw(canvas);
                    int M = pm.M(48.0f) + i;
                    f65Var.setBounds(0, M - pm.M(8.0f), getWidth(), M);
                    f65Var.b(ave.u0(i2, wueVar));
                    f65Var.draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void e() {
        int i = ave.A6;
        qi4 qi4Var = (qi4) this.e;
        int u0 = ave.u0(i, qi4Var.a);
        ((ImageView) this.c).setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ((TextView) this.b).setTextColor(u0);
        TextView textView = (TextView) this.d;
        int i2 = ave.s6;
        wue wueVar = qi4Var.a;
        textView.setTextColor(ave.u0(i2, wueVar));
        setBackground(ave.d0(ave.u0(ave.c6, wueVar), 2, -1));
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 1:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                if (getChildCount() != 2) {
                    super.onLayout(z, i, i2, i3, i4);
                    break;
                } else {
                    View childAt = getChildAt(0);
                    View childAt2 = getChildAt(1);
                    int measuredWidth = childAt.getMeasuredWidth();
                    int i5 = i4 - i2;
                    childAt.layout(0, 0, measuredWidth, i5);
                    childAt2.layout(measuredWidth, 0, i3 - i, i5);
                    break;
                }
            case 5:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                if (photoViewer.L0.getVisibility() != 8) {
                    int M = (((i3 - i) - (photoViewer.W0.getVisibility() == 0 ? pm.M(63.0f) : 0)) - photoViewer.L0.getMeasuredWidth()) / 2;
                    nve nveVar = photoViewer.L0;
                    nveVar.layout(M, nveVar.getTop(), photoViewer.L0.getMeasuredWidth() + M, photoViewer.L0.getMeasuredHeight() + photoViewer.L0.getTop());
                    break;
                }
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 4:
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.e;
                xo xoVar = limitPreviewView.w;
                TextView textView = limitPreviewView.x;
                wk3 wk3Var = limitPreviewView.k0;
                wk3 wk3Var2 = limitPreviewView.j0;
                if (getChildCount() != 2) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    wk3Var2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    int max = Math.max(wk3Var2.getMeasuredWidth(), limitPreviewView.R.getMeasuredWidth() + pm.M(24.0f) + (textView.getVisibility() == 0 ? textView.getMeasuredWidth() + pm.M(24.0f) : 0));
                    wk3Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    if (limitPreviewView.T) {
                        float f = limitPreviewView.a;
                        if (f == 0.0f) {
                            limitPreviewView.n = 0;
                            if (!limitPreviewView.b0 && !limitPreviewView.c0) {
                                limitPreviewView.setPremiumCountColor(limitPreviewView.P || limitPreviewView.e());
                                if (limitPreviewView.e()) {
                                    limitPreviewView.setDefaultTextColor(true);
                                } else {
                                    limitPreviewView.setDefaultTextColor(false);
                                }
                            }
                        } else if (f < 1.0f) {
                            float measuredWidth = limitPreviewView.P ? 0.0f : wk3Var2.getMeasuredWidth() - pm.M(8.0f);
                            limitPreviewView.n = (int) ((((size - measuredWidth) - (limitPreviewView.P ? 0.0f : wk3Var.getMeasuredWidth() - pm.M(8.0f))) * limitPreviewView.a) + measuredWidth);
                            if (!limitPreviewView.b0 && !limitPreviewView.c0) {
                                limitPreviewView.setPremiumCountColor(limitPreviewView.P || limitPreviewView.e());
                                limitPreviewView.setDefaultTextColor(true);
                            }
                        } else {
                            limitPreviewView.n = size;
                            if (!limitPreviewView.b0 && !limitPreviewView.c0) {
                                limitPreviewView.setPremiumCountColor(true);
                                limitPreviewView.setDefaultTextColor(true);
                            }
                        }
                    } else {
                        int i3 = (int) Utilities.i(size * limitPreviewView.a, size - Math.max(wk3Var.getMeasuredWidth(), (limitPreviewView.S.getMeasuredWidth() + pm.M(24.0f)) + (xoVar.getVisibility() == 0 ? pm.M(24.0f) + xoVar.getMeasuredWidth() : 0)), max);
                        limitPreviewView.n = i3;
                        wk3Var2.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        wk3Var.measure(View.MeasureSpec.makeMeasureSpec(size - limitPreviewView.n, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    setMeasuredDimension(size, size2);
                    break;
                }
                break;
            case 5:
            case 7:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                ((FrameLayout.LayoutParams) photoViewer.L0.getLayoutParams()).rightMargin = photoViewer.W0.getVisibility() == 0 ? pm.M(63.0f) : 0;
                super.onMeasure(i, i2);
                break;
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 6:
                super.setAlpha(f);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.f8.setAlpha(f);
                }
                vg8 vg8Var = photoViewer.Y1;
                if (vg8Var != null && vg8Var.getVisibility() != 8) {
                    photoViewer.Y1.setAlpha(photoViewer.M7[0] * f);
                }
                wg8 wg8Var = photoViewer.Z1;
                if (wg8Var != null && wg8Var.getVisibility() != 8) {
                    photoViewer.Z1.setAlpha(f * photoViewer.N7[0]);
                    break;
                }
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 6:
                super.setTranslationY(f);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.f8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * c50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                ju5 ju5Var = photoViewer.b2;
                if (ju5Var != null) {
                    ju5Var.setTranslationY(f);
                }
                TextView textView = photoViewer.h8;
                if (textView != null && textView.getVisibility() != 8) {
                    photoViewer.h8.setTranslationY(f);
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 6:
                super.setVisibility(i);
                PhotoViewer photoViewer = (PhotoViewer) this.e;
                FrameLayout frameLayout = photoViewer.f8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.f8.setVisibility(i == 0 ? 0 : 4);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    public xp0(Activity activity, ksf ksfVar) {
        super(activity);
        byte b = 5;
        this.d = new q79[5];
        setWillNotDraw(false);
        o2a o2aVar = new o2a(activity, ksfVar);
        this.c = o2aVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        o2aVar.setVisibility(8);
        frameLayout.setVisibility(8);
        for (int i = 0; i < 5; i++) {
            ((q79[]) this.d)[i] = new q79(activity);
            ((q79[]) this.d)[i].setAllStarsProvider(new s09(this, b));
            q79 q79Var = ((q79[]) this.d)[i];
            q79Var.d = new ga8((Object) this, (Object) activity, (byte) 23);
            q79Var.f = i;
            ((FrameLayout) this.b).addView(q79Var, g2i.d(-2, -2.0f, 51, i * 41, 0.0f, 0.0f, 0.0f));
        }
        addView((o2a) this.c, g2i.d(ws7.W4, 152.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        addView((FrameLayout) this.b, g2i.d(ws7.e3, 100.0f, 49, 0.0f, 90.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp0(LimitPreviewView limitPreviewView, Context context, wue wueVar) {
        super(context);
        this.e = limitPreviewView;
        this.d = wueVar;
        this.c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp0(zy2 zy2Var, wue wueVar, Context context) {
        super(context);
        this.e = zy2Var;
        this.d = wueVar;
        this.c = new f65(2);
        this.b = new f65(8);
    }

    public xp0(Context context, wue wueVar) {
        super(context);
        TextView textView = new TextView(context);
        this.b = textView;
        qp8.w(textView, 1, 20.0f);
        textView.setGravity(rf6.a0 ? 5 : 3);
        bwe.X(textView, ave.d5, wueVar);
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ze0 ze0Var = new ze0(false);
        this.d = ze0Var;
        imageView.setImageDrawable(ze0Var);
        ze0Var.a(-1);
        addView(imageView, g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 48, 16.0f, 16.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new bo8(this, (byte) 14));
        a(true);
        setMinimumHeight(pm.M(56.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp0(zp0 zp0Var, Context context) {
        super(context);
        this.e = zp0Var;
        this.d = new RectF();
        setWillNotDraw(false);
        View imageView = new ImageView(context);
        this.c = imageView;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 12.0f);
        addView(imageView, g2i.e(-2, -2, 1));
        addView(textView, g2i.d(-2, -2.0f, 1, 0.0f, 25.0f, 0.0f, 0.0f));
        setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        setMinimumWidth(pm.M(100.0f));
        int M = pm.M(10.0f);
        int p = en2.p(-16777216, 80);
        setBackground(ave.h0(M, M, M, M, 0, p, p));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp0(qi4 qi4Var, Context context) {
        super(context);
        this.e = qi4Var;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_markunread);
        addView(imageView, g2i.d(48, 48.0f, 19, 6.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setText(rf6.M0(2131750624, null));
        linearLayout.addView(textView, g2i.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        textView2.setText(rf6.M0(2131750617, null));
        linearLayout.addView(textView2, g2i.t(-2, -2, 1, 0, 1, 0, 0));
        addView(linearLayout, g2i.d(-1, -2.0f, 17, 56.0f, 0.0f, 56.0f, 0.0f));
        setContentDescription(rf6.M0(2131750624, null) + ", " + rf6.M0(2131750617, null));
        setOnClickListener(new dg3(this, (byte) 17));
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp0(u76 u76Var, Context context, wue wueVar) {
        super(context);
        this.e = u76Var;
        this.d = wueVar;
        this.c = new jq8(ave.uk, ave.vk, -1, -1, wueVar);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp0(zbb zbbVar, Context context, wue wueVar) {
        super(context);
        this.e = zbbVar;
        this.d = wueVar;
        this.c = new Paint(1);
        this.b = new un(this, 0L, 350L, t43.h);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp0(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        this.e = photoViewer;
        this.c = new Paint(3);
        this.b = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{0, 2130706432}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d = new Matrix();
    }
}
