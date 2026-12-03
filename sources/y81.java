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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y81 extends View implements sa4 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        rk8 rk8Var = new rk8(10);
        this.c = rk8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        rk8Var.setCallback(this);
        rk8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    public final boolean a() {
        tl0 tl0Var = (tl0) this.b;
        if (tl0Var.t) {
            return (tl0Var.m == 1.0f || !tl0Var.p) && tl0Var.n && tl0Var.d.getAlpha() == 1.0f && getVisibility() == 0;
        }
        return false;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                int measuredWidth = getMeasuredWidth();
                bw1 bw1Var = (bw1) this.c;
                int backgroundSizeY = bw1Var.m1.getBackgroundSizeY();
                float x = getX();
                float l7 = bw1Var.l7(this);
                zv1 zv1Var = bw1Var.Da;
                if (zv1Var != null) {
                    zv1Var.c(x, l7, measuredWidth, backgroundSizeY);
                } else {
                    wtb.q(x, l7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), bw1Var.getThemedPaint("paintChatActionBackground"));
                zv1 zv1Var2 = bw1Var.Da;
                if (zv1Var2 == null ? wtb.b1() : zv1Var2.h()) {
                    canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), bw1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                break;
            case 9:
                ya5 ya5Var = (ya5) this.c;
                float measuredWidth2 = ya5Var.e0.getMeasuredWidth();
                b63 b63Var = ya5Var.d0;
                float measuredWidth3 = (ya5Var.f0.getMeasuredWidth() * b63Var.g) + ((1.0f - b63Var.g) * measuredWidth2);
                canvas.save();
                eg0 eg0Var = (eg0) this.b;
                eg0Var.setBounds(0, 0, ol.M(50.0f) + ((int) measuredWidth3), getMeasuredHeight());
                eg0Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((qo5) this.b)).o(canvas, 0);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        switch (this.a) {
            case 9:
                super.drawableStateChanged();
                ((eg0) this.b).setState(getDrawableState());
                break;
            default:
                super.drawableStateChanged();
                break;
        }
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        switch (this.a) {
            case 9:
                super.jumpDrawablesToCurrentState();
                ((eg0) this.b).jumpToCurrentState();
                break;
            default:
                super.jumpDrawablesToCurrentState();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        y81 y81Var;
        Bitmap[] bitmapArr;
        boolean z;
        View view;
        qo5 qo5Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - ol.M(2.0f)) / 2.0f) + ol.M(5.0f), ((j91) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                hj1 hj1Var = (hj1) this.c;
                jc0 jc0Var = hj1Var.f;
                if (jc0Var != null && jc0Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (hj1Var.s.getAlpha() * hj1Var.f.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                    break;
                }
                break;
            case 2:
            case 9:
            case 11:
            default:
                super.onDraw(canvas);
                break;
            case 3:
                tl0 tl0Var = (tl0) this.b;
                Paint paint2 = tl0Var.x;
                rtb rtbVar = tl0Var.y;
                Paint paint3 = tl0Var.w;
                boolean z2 = tl0Var.b;
                View view2 = tl0Var.c;
                y81 y81Var2 = tl0Var.d;
                if (y81Var2 != null) {
                    if (y81Var2.getMeasuredHeight() != 0 || y81Var2.getMeasuredWidth() != 0) {
                        if (z2 && !tl0Var.t && !tl0Var.p) {
                            tl0Var.a();
                            tl0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = tl0Var.g;
                        if ((bitmapArr2 != null || tl0Var.o) && tl0Var.p) {
                            boolean z3 = tl0Var.n;
                            float f = tl0Var.m;
                            if (z3) {
                                if (f != 1.0f) {
                                    float f2 = f + 0.09f;
                                    tl0Var.m = f2;
                                    if (f2 > 1.0f) {
                                        tl0Var.m = 1.0f;
                                    }
                                    y81Var2.invalidate();
                                }
                            } else if (f != 0.0f) {
                                float f3 = f - 0.09f;
                                tl0Var.m = f3;
                                if (f3 < 0.0f) {
                                    tl0Var.m = 0.0f;
                                }
                                y81Var2.invalidate();
                            }
                        }
                        float f4 = tl0Var.p ? tl0Var.m : 1.0f;
                        if (bitmapArr2 != null || !tl0Var.o) {
                            if (f4 == 1.0f) {
                                canvas2.save();
                                z = z2;
                                view = view2;
                                y81Var = y81Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                y81Var = y81Var2;
                                bitmapArr = bitmapArr2;
                                z = z2;
                                view = view2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, y81Var2.getMeasuredWidth(), y81Var2.getMeasuredHeight(), (int) (f4 * 255.0f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f4 * 255.0f));
                                if (z) {
                                    canvas2.translate(0.0f, tl0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(y81Var.getMeasuredWidth() / bitmapArr[1].getWidth(), y81Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, tl0Var.u);
                                }
                                canvas2.scale(y81Var.getMeasuredWidth() / bitmapArr[0].getWidth(), tl0Var.s / bitmapArr[0].getHeight());
                                canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                tl0Var.t = true;
                                canvas2.drawColor(436207616);
                            }
                            canvas2.restore();
                            if (tl0Var.n && !tl0Var.k) {
                                if (tl0Var.g == null || tl0Var.l) {
                                    tl0Var.k = true;
                                    tl0Var.l = false;
                                    if (tl0Var.e == null) {
                                        tl0Var.e = new Bitmap[2];
                                        tl0Var.j = new Canvas[2];
                                    }
                                    int i2 = 0;
                                    while (i2 < 2) {
                                        if (tl0Var.e[i2] != null && y81Var.getMeasuredWidth() == tl0Var.r && y81Var.getMeasuredHeight() == tl0Var.q) {
                                            tl0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = y81Var.getMeasuredHeight();
                                            int measuredWidth = y81Var.getMeasuredWidth();
                                            int M = ol.M(200.0f) + ol.m;
                                            tl0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                tl0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                tl0Var.j[i2] = new Canvas(tl0Var.e[i2]);
                                            } catch (Exception e) {
                                                ue4.g(e, true);
                                                ol.d3(new e00(tl0Var, (byte) 11));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            tl0Var.e[i2].eraseColor(wtb.v0(wtb.d6, rtbVar));
                                        }
                                        tl0Var.j[i2].save();
                                        tl0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = rtbVar instanceof zv1 ? ((zv1) rtbVar).l() : wtb.s0();
                                        }
                                        View view3 = view;
                                        view3.setTag(67108867, Integer.valueOf(i2));
                                        if (i2 == 0) {
                                            tl0Var.j[i2].translate(0.0f, -tl0Var.u);
                                            view3.draw(tl0Var.j[i2]);
                                        }
                                        if (background != null && i2 == 1) {
                                            Rect bounds = background.getBounds();
                                            background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                            background.draw(tl0Var.j[i2]);
                                            background.setBounds(bounds);
                                            view3.draw(tl0Var.j[i2]);
                                        }
                                        view3.setTag(67108867, null);
                                        tl0Var.j[i2].restore();
                                        i2++;
                                        view = view3;
                                    }
                                    tl0Var.q = y81Var.getMeasuredHeight();
                                    tl0Var.r = y81Var.getMeasuredWidth();
                                    tl0Var.v.b = y81Var.getMeasuredWidth();
                                    tl0Var.v.c = y81Var.getMeasuredHeight();
                                    sl0 sl0Var = tl0Var.v;
                                    if (sl0Var.b != 0 && sl0Var.c != 0) {
                                        vq3 vq3Var = tl0Var.a;
                                        if (vq3Var == null) {
                                            vq3Var = new vq3("blur_thread_" + tl0Var, true);
                                            tl0Var.a = vq3Var;
                                        }
                                        vq3Var.postRunnable(tl0Var.v);
                                        break;
                                    } else {
                                        tl0Var.k = false;
                                        break;
                                    }
                                }
                            }
                        } else {
                            paint2.setAlpha((int) (f4 * 50.0f));
                            canvas2.drawPaint(paint2);
                            break;
                        }
                    }
                }
                break;
            case 4:
                Paint paint4 = (Paint) this.b;
                ua2 ua2Var = (ua2) this.c;
                jc0 jc0Var2 = ua2Var.e;
                if (jc0Var2 != null && jc0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (ua2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 5:
                Paint paint5 = (Paint) this.b;
                np2 np2Var = (np2) this.c;
                af0 af0Var = np2Var.x;
                if (af0Var != null && af0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (np2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), ol.M(20.0f), ol.M(20.0f), paint5);
                    break;
                }
                break;
            case 6:
                Paint paint6 = (Paint) this.b;
                yv2 yv2Var = (yv2) this.c;
                af0 af0Var2 = yv2Var.e;
                if (af0Var2 != null && af0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (yv2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 7:
                canvas2.drawColor(855638016);
                ah4 ah4Var = (ah4) this.c;
                FrameLayout frameLayout = ah4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = ah4Var.E;
                ug4.a(frameLayout, frameLayout2, fArr);
                canvas2.save();
                float y = frameLayout.getY() + ((View) frameLayout.getParent()).getY();
                if (y < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr[1] - y) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr[0], fArr[1]);
                frameLayout.draw(canvas2);
                canvas2.restore();
                break;
            case 8:
                Paint paint7 = (Paint) this.b;
                le5 le5Var = (le5) this.c;
                boolean z4 = le5Var.F;
                float f5 = le5Var.G;
                if (z4) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.064f;
                        le5Var.G = f6;
                        if (f6 > 1.0f) {
                            le5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.064f;
                    le5Var.G = f7;
                    if (f7 < 0.0f) {
                        le5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(lo2.f(le5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - ol.M(25.0f), (ol.M(5.0f) * le5Var.G) + ol.M(35.0f), paint7);
                break;
            case 10:
                Paint paint8 = (Paint) this.b;
                rg5 rg5Var = (rg5) this.c;
                if (rg5Var.d != null && rg5Var.n.getVisibility() == 0 && rg5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (rg5Var.n.getAlpha() * rg5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 12:
                canvas2.drawColor(855638016);
                f96 f96Var = (f96) this.c;
                FrameLayout frameLayout3 = f96Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = f96Var.J;
                f96.a(frameLayout3, frameLayout4, fArr2);
                canvas2.save();
                float y2 = frameLayout3.getY() + ((View) frameLayout3.getParent()).getY();
                if (y2 < 1.0f) {
                    canvas2.clipRect(0.0f, (fArr2[1] - y2) + 1.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                canvas2.translate(fArr2[0], fArr2[1]);
                frameLayout3.draw(canvas2);
                canvas2.restore();
                break;
            case 13:
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width2 = getWidth();
                    float height = getHeight();
                    float max = Math.max(width2 / ((Bitmap) this.c).getWidth(), height / ((Bitmap) this.c).getHeight());
                    canvas2.save();
                    canvas2.translate(z00.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), z00.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 14:
                Paint paint9 = (Paint) this.b;
                dk6 dk6Var = (dk6) this.c;
                fj1 fj1Var = dk6Var.r;
                jc0 jc0Var3 = dk6Var.e;
                if (jc0Var3 != null && fj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (fj1Var.getAlpha() * jc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 15:
                ue6 ue6Var = (ue6) this.b;
                super.onDraw(canvas);
                tm tmVar = (tm) this.c;
                tmVar.a = this;
                tmVar.e(false, 0.0f);
                float f8 = tmVar.c;
                if (f8 != 0.0f) {
                    if (f8 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (tmVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = ol.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    ue6Var.e(rectF);
                    ue6Var.j(24.0f);
                    ue6Var.g(lo2.o(-1, 20), lo2.o(-1, 50), lo2.o(-1, 50), lo2.o(-1, 70));
                    ue6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(ol.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ol.M(10.0f), paint10);
                rk8 rk8Var = (rk8) this.c;
                rk8Var.setBounds(0, 0, ol.M(10.0f), ol.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - ol.M(10.0f)) / 2.0f, (getHeight() - ol.M(10.0f)) / 2.0f);
                rk8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 17:
                if (!((x6a) this.c).R0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(wtb.v0(wtb.G8, (rtb) this.b));
                    break;
                }
            case 18:
                mwb mwbVar = (mwb) this.c;
                int currentItem = mwbVar.l0.getCurrentItem();
                Paint paint11 = (Paint) this.b;
                int i3 = wtb.sf;
                paint11.setColor(mwbVar.d ? wtb.D0(i3) : mwbVar.getThemedColor(i3));
                while (i < 2) {
                    paint11.setAlpha(i == currentItem ? ds7.d4 : ds7.K1);
                    canvas2.drawCircle(ol.M((i * 15) + 3), ol.M(4.0f), ol.M(3.0f), paint11);
                    i++;
                }
                break;
            case 19:
                Paint paint12 = (Paint) this.b;
                paint12.setColor(wtb.w0(null, wtb.d6, false));
                int measuredHeight2 = getMeasuredHeight() - ol.M(3.0f);
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight2, paint12);
                qo5Var = ((e) ((odc) this.c)).parentLayout;
                ((ActionBarLayout) qo5Var).o(canvas2, measuredHeight2);
                break;
            case 20:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                axc axcVar = ((exc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (axcVar != null) {
                    axcVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(syc.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                tl0 tl0Var = (tl0) this.b;
                y81 y81Var = tl0Var.d;
                if (tl0Var.g != null && y81Var.getMeasuredHeight() != 0 && y81Var.getMeasuredWidth() != 0) {
                    tl0Var.a();
                    tl0Var.q = y81Var.getMeasuredHeight();
                    tl0Var.r = y81Var.getMeasuredWidth();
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
            case 3:
                super.setAlpha(f);
                View view = ((bw1) this.c).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 8:
                super.setAlpha(f);
                ((le5) this.c).d.setAlpha(f);
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleX(float f) {
        switch (this.a) {
            case 8:
                super.setScaleX(f);
                ((le5) this.c).d.setScaleX(f);
                break;
            default:
                super.setScaleX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleY(float f) {
        switch (this.a) {
            case 8:
                super.setScaleY(f);
                ((le5) this.c).d.setScaleY(f);
                break;
            default:
                super.setScaleY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 8:
                super.setTranslationY(f);
                ((le5) this.c).d.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                View view = ((bw1) this.c).fragmentView;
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
            case 9:
                return ((eg0) this.b) == drawable || super.verifyDrawable(drawable);
            case 16:
                return drawable == ((rk8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // sa4
    public final void G(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(Context context, qo5 qo5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new cn0(0, this, j63.h, 380L, true);
        this.b = qo5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y81(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(np2 np2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = np2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(le5 le5Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = le5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(exc excVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = excVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(odc odcVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = odcVar;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(mwb mwbVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = mwbVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(nb8 nb8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new ue6();
        this.c = new tm(250L, j63.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(bw1 bw1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = bw1Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(bw1 bw1Var, Context context, View view, rtb rtbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = bw1Var;
        tl0 tl0Var = new tl0(view, this, rtbVar);
        this.b = tl0Var;
        tl0Var.p = false;
        tl0Var.n = true;
    }
}
