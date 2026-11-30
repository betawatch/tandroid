// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vs8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs8(Context context, kqb kqbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, kqbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(pqb.Yl, pqb.z5, pqb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(gl.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                jeb jebVar = (jeb) this.b;
                canvas.translate(jebVar.d1.getX() + jebVar.m0.getX(), jebVar.d1.getY() + jebVar.m0.getY());
                zdb zdbVar = jebVar.d1;
                zdbVar.k(canvas, zdbVar.getBounds(), jebVar.d1.getOver2Alpha());
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                super.draw(canvas);
                xga xgaVar = (xga) this.b;
                rl0 rl0Var = xgaVar.Q2;
                rl0Var.setBounds(0, (getMeasuredHeight() - xgaVar.B2.d) - gl.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                rl0Var.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 9:
                super.invalidate();
                ((jpa) this.b).S();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 2:
                super.onAttachedToWindow();
                ((CheckBoxBase) this.b).l = true;
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 2:
                super.onDetachedFromWindow();
                ((CheckBoxBase) this.b).l = false;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0164  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        Drawable drawable;
        Paint paint;
        byte b = this.a;
        int i2 = 2;
        int i3 = ep7.d4;
        int i4 = 1;
        float f5 = 0.0f;
        float f6 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 1:
                canvas.save();
                canvas.translate(gl.O(22.6f), gl.O(21.66f));
                ((ai9) obj).c.draw(canvas);
                canvas.restore();
                break;
            case 2:
                int M = gl.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas);
                break;
            case 3:
                ((SecretMediaViewer) obj).P.a(canvas, this);
                break;
            case 7:
                super.onDraw(canvas);
                int S0 = gl.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int S02 = gl.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                lga lgaVar = (lga) obj;
                RectF rectF = lgaVar.n;
                Paint paint2 = lgaVar.h;
                if (S0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{S0, S02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), paint2);
                break;
            case 9:
                jpa jpaVar = (jpa) obj;
                if (jpaVar.b != null && !jpaVar.K) {
                    Drawable newDrawable = jpaVar.getNewDrawable();
                    boolean newDrawableMotion = jpaVar.getNewDrawableMotion();
                    if (newDrawable != jpaVar.b && newDrawable != null) {
                        if (pqb.f1()) {
                            jpaVar.d = jpaVar.b;
                            jpaVar.e = jpaVar.c;
                        }
                        if (newDrawable instanceof pi7) {
                            ((pi7) newDrawable).p(jpaVar.M);
                        }
                        jpaVar.b = newDrawable;
                        if (jpaVar.N && (newDrawable instanceof m82)) {
                            ((m82) newDrawable).f(this);
                        }
                        if (jpaVar.N) {
                            Drawable drawable2 = jpaVar.b;
                            if (drawable2 instanceof pi7) {
                                ((pi7) drawable2).k();
                            }
                        }
                        jpaVar.c = newDrawableMotion;
                        jpaVar.U = 0.0f;
                        jpaVar.T(jpaVar.b);
                        jpaVar.F();
                    } else if (jpaVar.c != newDrawableMotion) {
                        jpaVar.c = newDrawableMotion;
                        jpaVar.F();
                    }
                    jpaVar.U = Utilities.i((gl.t / 200.0f) + jpaVar.U, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < i2) {
                        Drawable drawable3 = i5 == 0 ? jpaVar.d : jpaVar.b;
                        if (drawable3 == null) {
                            i = i2;
                            f4 = f6;
                        } else {
                            if (i5 != i4 || jpaVar.d == null || jpaVar.H == null) {
                                drawable3.setAlpha(i3);
                            } else {
                                drawable3.setAlpha((int) (jpaVar.U * 255.0f));
                            }
                            if (i5 == 0 ? jpaVar.e : jpaVar.c) {
                                f3 = jpaVar.E;
                                f = jpaVar.x;
                                f2 = jpaVar.y;
                            } else {
                                f = f5;
                                f2 = f;
                                f3 = f6;
                            }
                            if (drawable3 instanceof pi7) {
                                pi7 pi7Var = (pi7) drawable3;
                                if (pi7Var.u != null) {
                                    int currentActionBarHeight = (jpaVar.O() ? a.getCurrentActionBarHeight() : 0) + ((jpaVar.P() && jpaVar.s) ? gl.m : 0);
                                    int measuredHeight = jpaVar.W() ? getRootView().getMeasuredHeight() - currentActionBarHeight : getHeight();
                                    i = i2;
                                    float max = Math.max(getMeasuredWidth() / drawable3.getIntrinsicWidth(), measuredHeight / drawable3.getIntrinsicHeight());
                                    f4 = f6;
                                    int ceil = (int) Math.ceil(drawable3.getIntrinsicWidth() * max * f3);
                                    int ceil2 = (int) Math.ceil(drawable3.getIntrinsicHeight() * max * f3);
                                    int measuredWidth = ((getMeasuredWidth() - ceil) / 2) + ((int) f);
                                    int i6 = ((measuredHeight - ceil2) / 2) + jpaVar.F + currentActionBarHeight + ((int) f2);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight, ceil, getMeasuredHeight() - jpaVar.h);
                                    drawable3.setBounds(measuredWidth, i6, ceil + measuredWidth, ceil2 + i6);
                                    drawable3.draw(canvas);
                                    jpaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    i = i2;
                                    f4 = f6;
                                    if (jpaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - jpaVar.h);
                                    }
                                    pi7Var.f = jpaVar.F;
                                    drawable3.setBounds(0, 0, getMeasuredWidth(), (int) ((getRootView().getMeasuredHeight() - jpaVar.F) + f2));
                                    drawable3.draw(canvas);
                                    if (jpaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                i = i2;
                                f4 = f6;
                                if (drawable3 instanceof ColorDrawable) {
                                    if (jpaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - jpaVar.h);
                                    }
                                    drawable3.setBounds(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable3.draw(canvas);
                                    jpaVar.G(canvas);
                                    if (jpaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable3 instanceof GradientDrawable) {
                                    if (jpaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - jpaVar.h);
                                    }
                                    drawable3.setBounds(0, jpaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + jpaVar.F);
                                    drawable3.draw(canvas);
                                    jpaVar.G(canvas);
                                    if (jpaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable3 instanceof BitmapDrawable)) {
                                    if (jpaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - jpaVar.h);
                                    }
                                    if (drawable3 instanceof m82) {
                                        m82 m82Var = (m82) drawable3;
                                        m82Var.b = this;
                                        pi7 pi7Var2 = m82Var.f;
                                        if (pi7Var2 != null) {
                                            pi7Var2.p(this);
                                        }
                                    }
                                    float f7 = f3 - f4;
                                    float d = uv6.d(-getMeasuredWidth(), f7, 2.0f, f);
                                    float d2 = uv6.d(-getRootView().getMeasuredHeight(), f7, 2.0f, f2);
                                    drawable3.setBounds((int) d, (int) (jpaVar.F + d2), (int) ((getMeasuredWidth() * f3) + d), (int) ks2.i(getRootView().getMeasuredHeight(), f3, jpaVar.F, d2));
                                    drawable3.draw(canvas);
                                    jpaVar.G(canvas);
                                    if (jpaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable3).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f8 = 2.0f / gl.p;
                                    canvas.scale(f8, f8);
                                    drawable3.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f8), (int) Math.ceil(getRootView().getMeasuredHeight() / f8));
                                    drawable3.draw(canvas);
                                    jpaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (jpaVar.O() ? a.getCurrentActionBarHeight() : 0) + ((jpaVar.P() && jpaVar.s) ? gl.m : 0);
                                    int measuredHeight2 = jpaVar.W() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max2 = Math.max(getMeasuredWidth() / drawable3.getIntrinsicWidth(), measuredHeight2 / drawable3.getIntrinsicHeight());
                                    int ceil3 = (int) Math.ceil(drawable3.getIntrinsicWidth() * max2 * f3);
                                    int ceil4 = (int) Math.ceil(drawable3.getIntrinsicHeight() * max2 * f3);
                                    int measuredWidth2 = ((getMeasuredWidth() - ceil3) / 2) + ((int) f);
                                    int i7 = ((measuredHeight2 - ceil4) / 2) + jpaVar.F + currentActionBarHeight2 + ((int) f2);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil3, getMeasuredHeight() - jpaVar.h);
                                    drawable3.setBounds(measuredWidth2, i7, ceil3 + measuredWidth2, ceil4 + i7);
                                    drawable3.draw(canvas);
                                    jpaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 0 && (drawable = jpaVar.d) != null && jpaVar.U >= f4) {
                                if (jpaVar.N && (drawable instanceof m82)) {
                                    ((m82) drawable).g(jpaVar.M);
                                }
                                if (jpaVar.N) {
                                    Drawable drawable4 = jpaVar.d;
                                    if (drawable4 instanceof pi7) {
                                        ((pi7) drawable4).l();
                                    }
                                }
                                jpaVar.d = null;
                                jpaVar.e = false;
                                jpaVar.F();
                                jpaVar.M.invalidate();
                            }
                        }
                        i5++;
                        i2 = i;
                        f6 = f4;
                        i3 = ep7.d4;
                        i4 = 1;
                        f5 = 0.0f;
                    }
                    if (jpaVar.U != f6) {
                        jpaVar.M.invalidate();
                        break;
                    }
                }
                break;
            case 12:
                super.onDraw(canvas);
                int w0 = pqb.w0(null, pqb.Mj, false);
                u7b u7bVar = (u7b) obj;
                he1 he1Var = u7bVar.M;
                Paint paint3 = u7bVar.a;
                paint3.setColor(w0);
                Paint paint4 = u7bVar.b;
                paint4.setColor(w0);
                Paint paint5 = u7bVar.c;
                paint5.setColor(w0);
                paint4.setAlpha(ep7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = u7bVar.d;
                paint6.setColor(pqb.w0(null, pqb.d6, false));
                canvas.drawLine(gl.M(24.0f), gl.M(20.0f), getMeasuredWidth() - gl.M(24.0f), gl.M(20.0f), paint3);
                if (!u7bVar.e) {
                    float f9 = u7bVar.K;
                    if (f9 != 0.0f) {
                        float f10 = f9 - 0.10666667f;
                        u7bVar.K = f10;
                        if (f10 < 0.0f) {
                            u7bVar.K = 0.0f;
                        }
                    }
                    int M2 = gl.M(24.0f);
                    if (u7bVar.e) {
                        int M3 = gl.M(24.0f) + ((int) ((getMeasuredWidth() - (gl.M(24.0f) << 1)) * u7bVar.G));
                        canvas.drawLine(M2, gl.M(20.0f), gl.M(24.0f) + r2, gl.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, gl.M(20.0f) - gl.M(3.0f), gl.M(3.0f) + M3, gl.M(3.0f) + gl.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (u7bVar.e) {
                        int measuredWidth3 = (int) ((getMeasuredWidth() - (gl.M(24.0f) << 1)) * u7bVar.F);
                        if (measuredWidth3 < gl.M(1.0f)) {
                            measuredWidth3 = gl.M(1.0f);
                        }
                        int M4 = gl.M(24.0f) + measuredWidth3;
                        canvas.drawLine(M2, gl.M(20.0f), gl.M(24.0f) + measuredWidth3, gl.M(20.0f), paint4);
                        canvas.drawRect(M4, gl.M(20.0f) - gl.M(3.0f), gl.M(3.0f) + M4, gl.M(3.0f) + gl.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = u7bVar.L;
                    float f11 = u7bVar.K;
                    if (z) {
                        float f12 = f11 + 0.024615385f;
                        u7bVar.K = f12;
                        if (f12 > 1.0f) {
                            u7bVar.K = 1.0f;
                            u7bVar.L = false;
                        }
                    } else {
                        float f13 = f11 - 0.024615385f;
                        u7bVar.K = f13;
                        if (f13 < 0.0f) {
                            u7bVar.K = 0.0f;
                            u7bVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = gl.P;
                rectF2.set(gl.M(24.0f), gl.M(17.0f), getMeasuredWidth() - gl.M(24.0f), gl.M(23.0f));
                he1Var.f = getMeasuredWidth();
                he1Var.a(gl.M(3.0f), canvas, rectF2, null);
                int M22 = gl.M(24.0f);
                if (u7bVar.e) {
                }
                if (u7bVar.e) {
                }
                break;
            case 16:
                canvas.drawColor(pqb.v0(pqb.e7, ((jec) obj).J0));
                break;
            case 17:
                auc aucVar = (auc) obj;
                float e = aucVar.L.e(false, aucVar.K);
                if (aucVar.R != null && getWidth() > 0) {
                    aucVar.b(canvas, e);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                n2a n2aVar = (n2a) this.b;
                int[] iArr = n2aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = n2aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                gl.X1(n2aVar.c, rect, n2aVar.J, n2aVar.e);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(24.0f));
                break;
            case 3:
            case 4:
            case 5:
            case 7:
            case 9:
            case 13:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((uga) obj).L.E1.R, TLObject.FLAG_30));
                break;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((ina) obj).getMeasuredHeight());
                break;
            case 10:
                b2b b2bVar = (b2b) obj;
                if (b2bVar.I) {
                    M = (b2bVar.n0().getMeasuredHeight() + b2bVar.J) - gl.M(16.0f);
                } else {
                    int M3 = gl.M(140.0f) + b2bVar.J;
                    M = gl.M(24.0f) + b2bVar.E.getMeasuredHeight() > M3 ? gl.M(24.0f) + b2bVar.E.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                i5b i5bVar = ((a5b) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - gl.M(4.0f);
                int i3 = i5bVar.o3;
                int max = Math.max(i3 > 0 ? gl.M(4.0f) + i3 : 0, (int) (size - Math.min(gl.M(4.0f) + ((r6.b() - 1) * size2), i5bVar.f3 * size2)));
                i5bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                ikb ikbVar = (ikb) obj;
                if (ikbVar.I) {
                    M2 = (ikbVar.n0().getMeasuredHeight() + ikbVar.J) - gl.M(16.0f);
                } else {
                    int M4 = gl.M(140.0f) + ikbVar.J;
                    M2 = gl.M(24.0f) + ikbVar.E.getMeasuredHeight() > M4 ? gl.M(24.0f) + ikbVar.E.getMeasuredHeight() : M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M2 - 0.0f), TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 15:
                super.setAlpha(f);
                View view2 = ((k2c) obj).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 7:
                super.setTranslationX(f);
                invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vs8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
