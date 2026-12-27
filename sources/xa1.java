// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xa1 extends View implements zf4 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(Context context, int i) {
        super(context);
        this.a = (byte) 17;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint.setColor(fqd.q1(0.13f, i));
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(an.M(1.33f));
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    public final boolean a() {
        tn0 tn0Var = (tn0) this.b;
        if (tn0Var.t) {
            return (tn0Var.m == 1.0f || !tn0Var.p) && tn0Var.n && tn0Var.d.getAlpha() == 1.0f && getVisibility() == 0;
        }
        return false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                ij5 ij5Var = (ij5) this.c;
                float measuredWidth = ij5Var.h0.getMeasuredWidth();
                u83 u83Var = ij5Var.g0;
                float measuredWidth2 = (ij5Var.i0.getMeasuredWidth() * u83Var.g) + ((1.0f - u83Var.g) * measuredWidth);
                canvas.save();
                f3a f3aVar = (f3a) this.b;
                f3aVar.setBounds(0, 0, an.M(50.0f) + ((int) measuredWidth2), getMeasuredHeight());
                f3aVar.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 9:
            default:
                super.dispatchDraw(canvas);
                break;
            case 10:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((ww5) this.b)).o(canvas, q28.d4, 0);
                break;
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        switch (this.a) {
            case 8:
                super.drawableStateChanged();
                ((f3a) this.b).setState(getDrawableState());
                break;
            default:
                super.drawableStateChanged();
                break;
        }
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        switch (this.a) {
            case 8:
                super.jumpDrawablesToCurrentState();
                ((f3a) this.b).jumpToCurrentState();
                break;
            default:
                super.jumpDrawablesToCurrentState();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        View view;
        Bitmap[] bitmapArr;
        xa1 xa1Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - an.M(2.0f)) / 2.0f) + an.M(5.0f), ((hb1) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                el1 el1Var = (el1) this.c;
                ee0 ee0Var = el1Var.e;
                if (ee0Var != null && ee0Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (el1Var.r.getAlpha() * el1Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    break;
                }
                break;
            case 2:
                tn0 tn0Var = (tn0) this.b;
                Paint paint2 = tn0Var.x;
                bqd bqdVar = tn0Var.y;
                Paint paint3 = tn0Var.w;
                boolean z = tn0Var.b;
                View view2 = tn0Var.c;
                xa1 xa1Var2 = tn0Var.d;
                if (xa1Var2 != null) {
                    if (xa1Var2.getMeasuredHeight() != 0 || xa1Var2.getMeasuredWidth() != 0) {
                        if (z && !tn0Var.t && !tn0Var.p) {
                            tn0Var.a();
                            tn0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = tn0Var.g;
                        if ((bitmapArr2 != null || tn0Var.o) && tn0Var.p) {
                            boolean z2 = tn0Var.n;
                            f = 255.0f;
                            float f2 = tn0Var.m;
                            if (z2) {
                                if (f2 != 1.0f) {
                                    float f3 = f2 + 0.09f;
                                    tn0Var.m = f3;
                                    if (f3 > 1.0f) {
                                        tn0Var.m = 1.0f;
                                    }
                                    xa1Var2.invalidate();
                                }
                            } else if (f2 != 0.0f) {
                                float f4 = f2 - 0.09f;
                                tn0Var.m = f4;
                                if (f4 < 0.0f) {
                                    tn0Var.m = 0.0f;
                                }
                                xa1Var2.invalidate();
                            }
                        } else {
                            f = 255.0f;
                        }
                        float f5 = tn0Var.p ? tn0Var.m : 1.0f;
                        if (bitmapArr2 != null || !tn0Var.o) {
                            if (f5 == 1.0f) {
                                canvas2.save();
                                view = view2;
                                xa1Var = xa1Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                view = view2;
                                bitmapArr = bitmapArr2;
                                xa1Var = xa1Var2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, xa1Var2.getMeasuredWidth(), xa1Var2.getMeasuredHeight(), (int) (f5 * f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f5 * f));
                                if (z) {
                                    canvas2.translate(0.0f, tn0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(xa1Var.getMeasuredWidth() / bitmapArr[1].getWidth(), xa1Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, tn0Var.u);
                                }
                                canvas2.scale(xa1Var.getMeasuredWidth() / bitmapArr[0].getWidth(), tn0Var.s / bitmapArr[0].getHeight());
                                canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                tn0Var.t = true;
                                canvas2.drawColor(436207616);
                            }
                            canvas2.restore();
                            if (tn0Var.n && !tn0Var.k) {
                                if (tn0Var.g == null || tn0Var.l) {
                                    tn0Var.k = true;
                                    tn0Var.l = false;
                                    if (tn0Var.e == null) {
                                        tn0Var.e = new Bitmap[2];
                                        tn0Var.j = new Canvas[2];
                                    }
                                    int i2 = 0;
                                    while (i2 < 2) {
                                        if (tn0Var.e[i2] != null && xa1Var.getMeasuredWidth() == tn0Var.r && xa1Var.getMeasuredHeight() == tn0Var.q) {
                                            tn0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = xa1Var.getMeasuredHeight();
                                            int measuredWidth = xa1Var.getMeasuredWidth();
                                            int M = an.M(200.0f) + an.m;
                                            tn0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                tn0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                tn0Var.j[i2] = new Canvas(tn0Var.e[i2]);
                                            } catch (Exception e) {
                                                lk4.g(e, true);
                                                an.h3(new f00(tn0Var, (byte) 13));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            tn0Var.e[i2].eraseColor(fqd.u0(fqd.X5, bqdVar));
                                        }
                                        tn0Var.j[i2].save();
                                        tn0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = bqdVar instanceof ox1 ? ((ox1) bqdVar).m() : fqd.r0();
                                        }
                                        View view3 = view;
                                        view3.setTag(67108867, Integer.valueOf(i2));
                                        if (i2 == 0) {
                                            tn0Var.j[i2].translate(0.0f, -tn0Var.u);
                                            view3.draw(tn0Var.j[i2]);
                                        }
                                        if (background != null && i2 == 1) {
                                            Rect bounds = background.getBounds();
                                            background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                            background.draw(tn0Var.j[i2]);
                                            background.setBounds(bounds);
                                            view3.draw(tn0Var.j[i2]);
                                        }
                                        view3.setTag(67108867, null);
                                        tn0Var.j[i2].restore();
                                        i2++;
                                        view = view3;
                                    }
                                    tn0Var.q = xa1Var.getMeasuredHeight();
                                    tn0Var.r = xa1Var.getMeasuredWidth();
                                    tn0Var.v.b = xa1Var.getMeasuredWidth();
                                    tn0Var.v.c = xa1Var.getMeasuredHeight();
                                    sn0 sn0Var = tn0Var.v;
                                    if (sn0Var.b != 0 && sn0Var.c != 0) {
                                        jv3 jv3Var = tn0Var.a;
                                        if (jv3Var == null) {
                                            jv3Var = new jv3("blur_thread_" + tn0Var, true);
                                            tn0Var.a = jv3Var;
                                        }
                                        jv3Var.postRunnable(tn0Var.v);
                                        break;
                                    } else {
                                        tn0Var.k = false;
                                        break;
                                    }
                                }
                            }
                        } else {
                            paint2.setAlpha((int) (f5 * 50.0f));
                            canvas2.drawPaint(paint2);
                            break;
                        }
                    }
                }
                break;
            case 3:
                Paint paint4 = (Paint) this.b;
                bd2 bd2Var = (bd2) this.c;
                ee0 ee0Var2 = bd2Var.e;
                if (ee0Var2 != null && ee0Var2.getImageReceiver().D()) {
                    paint4.setAlpha((int) (bd2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 4:
                Paint paint5 = (Paint) this.b;
                hs2 hs2Var = (hs2) this.c;
                vg0 vg0Var = hs2Var.x;
                if (vg0Var != null && vg0Var.getImageReceiver().D()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (hs2Var.x.getImageReceiver().l1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), an.M(20.0f), an.M(20.0f), paint5);
                    break;
                }
                break;
            case 5:
                Paint paint6 = (Paint) this.b;
                sy2 sy2Var = (sy2) this.c;
                vg0 vg0Var2 = sy2Var.e;
                if (vg0Var2 != null && vg0Var2.getImageReceiver().D()) {
                    paint6.setAlpha((int) (sy2Var.e.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 6:
                canvas2.drawColor(855638016);
                tm4 tm4Var = (tm4) this.c;
                FrameLayout frameLayout = tm4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = tm4Var.H;
                nm4.a(frameLayout, frameLayout2, fArr);
                canvas2.save();
                float y = frameLayout.getY() + ((View) frameLayout.getParent()).getY();
                if (y < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr[1] - y) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr[0], fArr[1]);
                frameLayout.draw(canvas2);
                canvas2.restore();
                break;
            case 7:
                Paint paint7 = (Paint) this.b;
                um5 um5Var = (um5) this.c;
                boolean z3 = um5Var.I;
                float f6 = um5Var.J;
                if (z3) {
                    if (f6 != 1.0f) {
                        float f7 = f6 + 0.064f;
                        um5Var.J = f7;
                        if (f7 > 1.0f) {
                            um5Var.J = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f6 != 0.0f) {
                    float f8 = f6 - 0.064f;
                    um5Var.J = f8;
                    if (f8 < 0.0f) {
                        um5Var.J = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(fr2.f(um5Var.J, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - an.M(25.0f), (an.M(5.0f) * um5Var.J) + an.M(35.0f), paint7);
                break;
            case 8:
            case 10:
            default:
                super.onDraw(canvas);
                break;
            case 9:
                Paint paint8 = (Paint) this.b;
                yo5 yo5Var = (yo5) this.c;
                if (yo5Var.d != null && yo5Var.n.getVisibility() == 0 && yo5Var.d.getImageReceiver().D()) {
                    paint8.setAlpha((int) (yo5Var.n.getAlpha() * yo5Var.d.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 11:
                canvas2.drawColor(855638016);
                hi6 hi6Var = (hi6) this.c;
                FrameLayout frameLayout3 = hi6Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = hi6Var.M;
                hi6.a(frameLayout3, frameLayout4, fArr2);
                canvas2.save();
                float y2 = frameLayout3.getY() + ((View) frameLayout3.getParent()).getY();
                if (y2 < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr2[1] - y2) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr2[0], fArr2[1]);
                frameLayout3.draw(canvas2);
                canvas2.restore();
                break;
            case 12:
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width2 = getWidth();
                    float height = getHeight();
                    float max = Math.max(width2 / ((Bitmap) this.c).getWidth(), height / ((Bitmap) this.c).getHeight());
                    canvas2.save();
                    canvas2.translate(w50.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), w50.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 13:
                Paint paint9 = (Paint) this.b;
                ht6 ht6Var = (ht6) this.c;
                bl1 bl1Var = ht6Var.r;
                ee0 ee0Var3 = ht6Var.e;
                if (ee0Var3 != null && bl1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (bl1Var.getAlpha() * ee0Var3.getImageReceiver().l1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 14:
                un6 un6Var = (un6) this.b;
                super.onDraw(canvas);
                go goVar = (go) this.c;
                goVar.a = this;
                goVar.f(false, 0.0f);
                float f9 = goVar.c;
                if (f9 != 0.0f) {
                    if (f9 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (goVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = an.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    un6Var.f(rectF);
                    un6Var.k(24.0f);
                    un6Var.h(fr2.p(-1, 20), fr2.p(-1, 50), fr2.p(-1, 50), fr2.p(-1, 70));
                    un6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 15:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(an.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, an.M(10.0f), paint10);
                hv8 hv8Var = (hv8) this.c;
                hv8Var.setBounds(0, 0, an.M(10.0f), an.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - an.M(10.0f)) / 2.0f, (getHeight() - an.M(10.0f)) / 2.0f);
                hv8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 16:
                if (!((pia) this.c).U0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(fqd.u0(fqd.A8, (bqd) this.b));
                    break;
                }
            case 17:
                float width3 = getWidth() / 2.0f;
                float height2 = getHeight() / 2.0f;
                canvas2.drawCircle(width3, height2, an.M(10.5f), (Paint) this.b);
                float M2 = width3 - an.M(0.9f);
                float M3 = height2 - an.M(0.9f);
                float M4 = an.M(3.1f);
                Paint paint11 = (Paint) this.c;
                canvas2.drawCircle(M2, M3, M4, paint11);
                float f10 = M4 * 0.70710677f;
                canvas2.drawLine(M2 + f10 + an.M(0.5f), M3 + f10 + an.M(0.5f), width3 + an.M(3.6f), height2 + an.M(3.6f), paint11);
                break;
            case 18:
                atd atdVar = (atd) this.c;
                int currentItem = atdVar.o0.getCurrentItem();
                Paint paint12 = (Paint) this.b;
                int i3 = fqd.mf;
                paint12.setColor(atdVar.d ? fqd.D0(i3) : atdVar.getThemedColor(i3));
                while (i < 2) {
                    paint12.setAlpha(i == currentItem ? q28.d4 : q28.K1);
                    canvas2.drawCircle(an.M((i * 15) + 3), an.M(4.0f), an.M(3.0f), paint12);
                    i++;
                }
                break;
            case 19:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                dwe dweVar = ((hwe) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (dweVar != null) {
                    dweVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(uxe.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 15:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
                super.onSizeChanged(i, i2, i3, i4);
                tn0 tn0Var = (tn0) this.b;
                xa1 xa1Var = tn0Var.d;
                if (tn0Var.g != null && xa1Var.getMeasuredHeight() != 0 && xa1Var.getMeasuredWidth() != 0) {
                    tn0Var.a();
                    tn0Var.q = xa1Var.getMeasuredHeight();
                    tn0Var.r = xa1Var.getMeasuredWidth();
                    break;
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 2:
                super.setAlpha(f);
                View view = ((qx1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                super.setAlpha(f);
                ((um5) this.c).d.setAlpha(f);
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleX(float f) {
        switch (this.a) {
            case 7:
                super.setScaleX(f);
                ((um5) this.c).d.setScaleX(f);
                break;
            default:
                super.setScaleX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleY(float f) {
        switch (this.a) {
            case 7:
                super.setScaleY(f);
                ((um5) this.c).d.setScaleY(f);
                break;
            default:
                super.setScaleY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 7:
                super.setTranslationY(f);
                ((um5) this.c).d.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                super.setVisibility(i);
                View view = ((qx1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 8:
                return ((f3a) this.b) == drawable || super.verifyDrawable(drawable);
            case 15:
                return drawable == ((hv8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(Context context, ww5 ww5Var) {
        super(context);
        this.a = (byte) 10;
        this.c = new bp0(0, this, c93.h, 380L, true);
        this.b = ww5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(Activity activity) {
        super(activity);
        this.a = (byte) 15;
        Paint paint = new Paint(1);
        this.b = paint;
        hv8 hv8Var = new hv8(10);
        this.c = hv8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        hv8Var.setCallback(this);
        hv8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(hs2 hs2Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = hs2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xa1(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(um5 um5Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = um5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(hwe hweVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = hweVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(atd atdVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = atdVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(fm8 fm8Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.b = new un6();
        this.c = new go(250L, c93.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa1(qx1 qx1Var, Context context, View view, bqd bqdVar) {
        super(context);
        this.a = (byte) 2;
        this.c = qx1Var;
        tn0 tn0Var = new tn0(view, this, bqdVar);
        this.b = tn0Var;
        tn0Var.p = false;
        tn0Var.n = true;
    }
}
