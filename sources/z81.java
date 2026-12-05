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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z81 extends View implements sa4 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(Activity activity) {
        super(activity);
        this.a = (byte) 16;
        Paint paint = new Paint(1);
        this.b = paint;
        zl8 zl8Var = new zl8(10);
        this.c = zl8Var;
        paint.setColor(-1);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, 419430400);
        paint.setStyle(Paint.Style.STROKE);
        zl8Var.setCallback(this);
        zl8Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        setVisibility(f > 0.0f ? 0 : 8);
        setAlpha(f);
    }

    public final boolean a() {
        ul0 ul0Var = (ul0) this.b;
        if (ul0Var.t) {
            return (ul0Var.m == 1.0f || !ul0Var.p) && ul0Var.n && ul0Var.d.getAlpha() == 1.0f && getVisibility() == 0;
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
                    lvb.q(x, l7, measuredWidth, backgroundSizeY);
                }
                canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), bw1Var.getThemedPaint("paintChatActionBackground"));
                zv1 zv1Var2 = bw1Var.Da;
                if (zv1Var2 == null ? lvb.b1() : zv1Var2.h()) {
                    canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), bw1Var.getThemedPaint("paintChatActionBackgroundDarken"));
                }
                super.dispatchDraw(canvas);
                break;
            case 9:
                ib5 ib5Var = (ib5) this.c;
                float measuredWidth2 = ib5Var.e0.getMeasuredWidth();
                b63 b63Var = ib5Var.d0;
                float measuredWidth3 = (ib5Var.f0.getMeasuredWidth() * b63Var.g) + ((1.0f - b63Var.g) * measuredWidth2);
                canvas.save();
                fg0 fg0Var = (fg0) this.b;
                fg0Var.setBounds(0, 0, pl.M(50.0f) + ((int) measuredWidth3), getMeasuredHeight());
                fg0Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 11:
                super.dispatchDraw(canvas);
                ((ActionBarLayout) ((zo5) this.b)).o(canvas, 0);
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
                ((fg0) this.b).setState(getDrawableState());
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
                ((fg0) this.b).jumpToCurrentState();
                break;
            default:
                super.jumpDrawablesToCurrentState();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        z81 z81Var;
        Bitmap[] bitmapArr;
        boolean z;
        View view;
        zo5 zo5Var;
        Canvas canvas2 = canvas;
        int i = 0;
        switch (this.a) {
            case 0:
                super.onDraw(canvas);
                int paddingLeft = getPaddingLeft();
                float width = ((getWidth() - paddingLeft) - getPaddingRight()) / 7.0f;
                while (i < 7) {
                    canvas2.drawText(((String[]) this.b)[i], (width / 2.0f) + (i * width) + paddingLeft, ((getMeasuredHeight() - pl.M(2.0f)) / 2.0f) + pl.M(5.0f), ((k91) this.c).f);
                    i++;
                }
                break;
            case 1:
                Paint paint = (Paint) this.b;
                hj1 hj1Var = (hj1) this.c;
                kc0 kc0Var = hj1Var.f;
                if (kc0Var != null && kc0Var.getImageReceiver().E()) {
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
                ul0 ul0Var = (ul0) this.b;
                Paint paint2 = ul0Var.x;
                hvb hvbVar = ul0Var.y;
                Paint paint3 = ul0Var.w;
                boolean z2 = ul0Var.b;
                View view2 = ul0Var.c;
                z81 z81Var2 = ul0Var.d;
                if (z81Var2 != null) {
                    if (z81Var2.getMeasuredHeight() != 0 || z81Var2.getMeasuredWidth() != 0) {
                        if (z2 && !ul0Var.t && !ul0Var.p) {
                            ul0Var.a();
                            ul0Var.l = false;
                        }
                        Bitmap[] bitmapArr2 = ul0Var.g;
                        if ((bitmapArr2 != null || ul0Var.o) && ul0Var.p) {
                            boolean z3 = ul0Var.n;
                            float f = ul0Var.m;
                            if (z3) {
                                if (f != 1.0f) {
                                    float f2 = f + 0.09f;
                                    ul0Var.m = f2;
                                    if (f2 > 1.0f) {
                                        ul0Var.m = 1.0f;
                                    }
                                    z81Var2.invalidate();
                                }
                            } else if (f != 0.0f) {
                                float f3 = f - 0.09f;
                                ul0Var.m = f3;
                                if (f3 < 0.0f) {
                                    ul0Var.m = 0.0f;
                                }
                                z81Var2.invalidate();
                            }
                        }
                        float f4 = ul0Var.p ? ul0Var.m : 1.0f;
                        if (bitmapArr2 != null || !ul0Var.o) {
                            if (f4 == 1.0f) {
                                canvas2.save();
                                z = z2;
                                view = view2;
                                z81Var = z81Var2;
                                bitmapArr = bitmapArr2;
                            } else {
                                z81Var = z81Var2;
                                bitmapArr = bitmapArr2;
                                z = z2;
                                view = view2;
                                canvas.saveLayerAlpha(0.0f, 0.0f, z81Var2.getMeasuredWidth(), z81Var2.getMeasuredHeight(), (int) (f4 * 255.0f), 31);
                                canvas2 = canvas;
                            }
                            if (bitmapArr != null) {
                                paint3.setAlpha((int) (f4 * 255.0f));
                                if (z) {
                                    canvas2.translate(0.0f, ul0Var.u);
                                }
                                canvas2.save();
                                canvas2.scale(z81Var.getMeasuredWidth() / bitmapArr[1].getWidth(), z81Var.getMeasuredHeight() / bitmapArr[1].getHeight());
                                canvas2.drawBitmap(bitmapArr[1], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                canvas2.save();
                                if (!z) {
                                    canvas2.translate(0.0f, ul0Var.u);
                                }
                                canvas2.scale(z81Var.getMeasuredWidth() / bitmapArr[0].getWidth(), ul0Var.s / bitmapArr[0].getHeight());
                                canvas2.drawBitmap(bitmapArr[0], 0.0f, 0.0f, paint3);
                                canvas2.restore();
                                ul0Var.t = true;
                                canvas2.drawColor(436207616);
                            }
                            canvas2.restore();
                            if (ul0Var.n && !ul0Var.k) {
                                if (ul0Var.g == null || ul0Var.l) {
                                    ul0Var.k = true;
                                    ul0Var.l = false;
                                    if (ul0Var.e == null) {
                                        ul0Var.e = new Bitmap[2];
                                        ul0Var.j = new Canvas[2];
                                    }
                                    int i2 = 0;
                                    while (i2 < 2) {
                                        if (ul0Var.e[i2] != null && z81Var.getMeasuredWidth() == ul0Var.r && z81Var.getMeasuredHeight() == ul0Var.q) {
                                            ul0Var.e[i2].eraseColor(0);
                                        } else {
                                            int measuredHeight = z81Var.getMeasuredHeight();
                                            int measuredWidth = z81Var.getMeasuredWidth();
                                            int M = pl.M(200.0f) + pl.m;
                                            ul0Var.s = M;
                                            if (i2 == 0) {
                                                measuredHeight = M;
                                            }
                                            try {
                                                ul0Var.e[i2] = Bitmap.createBitmap((int) (measuredWidth / 15.0f), (int) (measuredHeight / 15.0f), Bitmap.Config.ARGB_8888);
                                                ul0Var.j[i2] = new Canvas(ul0Var.e[i2]);
                                            } catch (Exception e) {
                                                ef4.g(e, true);
                                                pl.e3(new f00(ul0Var, (byte) 11));
                                                return;
                                            }
                                        }
                                        if (i2 == 1) {
                                            ul0Var.e[i2].eraseColor(lvb.v0(lvb.d6, hvbVar));
                                        }
                                        ul0Var.j[i2].save();
                                        ul0Var.j[i2].scale(0.06666667f, 0.06666667f, 0.0f, 0.0f);
                                        Drawable background = view.getBackground();
                                        if (background == null) {
                                            background = hvbVar instanceof zv1 ? ((zv1) hvbVar).l() : lvb.s0();
                                        }
                                        View view3 = view;
                                        view3.setTag(67108867, Integer.valueOf(i2));
                                        if (i2 == 0) {
                                            ul0Var.j[i2].translate(0.0f, -ul0Var.u);
                                            view3.draw(ul0Var.j[i2]);
                                        }
                                        if (background != null && i2 == 1) {
                                            Rect bounds = background.getBounds();
                                            background.setBounds(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
                                            background.draw(ul0Var.j[i2]);
                                            background.setBounds(bounds);
                                            view3.draw(ul0Var.j[i2]);
                                        }
                                        view3.setTag(67108867, null);
                                        ul0Var.j[i2].restore();
                                        i2++;
                                        view = view3;
                                    }
                                    ul0Var.q = z81Var.getMeasuredHeight();
                                    ul0Var.r = z81Var.getMeasuredWidth();
                                    ul0Var.v.b = z81Var.getMeasuredWidth();
                                    ul0Var.v.c = z81Var.getMeasuredHeight();
                                    tl0 tl0Var = ul0Var.v;
                                    if (tl0Var.b != 0 && tl0Var.c != 0) {
                                        wq3 wq3Var = ul0Var.a;
                                        if (wq3Var == null) {
                                            wq3Var = new wq3("blur_thread_" + ul0Var, true);
                                            ul0Var.a = wq3Var;
                                        }
                                        wq3Var.postRunnable(ul0Var.v);
                                        break;
                                    } else {
                                        ul0Var.k = false;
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
                kc0 kc0Var2 = ua2Var.e;
                if (kc0Var2 != null && kc0Var2.getImageReceiver().E()) {
                    paint4.setAlpha((int) (ua2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint4);
                    break;
                }
                break;
            case 5:
                Paint paint5 = (Paint) this.b;
                op2 op2Var = (op2) this.c;
                bf0 bf0Var = op2Var.x;
                if (bf0Var != null && bf0Var.getImageReceiver().E()) {
                    paint5.setColor(1426063360);
                    paint5.setAlpha((int) (op2Var.x.getImageReceiver().i1 * 85.0f));
                    canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), pl.M(20.0f), pl.M(20.0f), paint5);
                    break;
                }
                break;
            case 6:
                Paint paint6 = (Paint) this.b;
                yv2 yv2Var = (yv2) this.c;
                bf0 bf0Var2 = yv2Var.e;
                if (bf0Var2 != null && bf0Var2.getImageReceiver().E()) {
                    paint6.setAlpha((int) (yv2Var.e.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint6);
                    break;
                }
                break;
            case 7:
                canvas2.drawColor(855638016);
                lh4 lh4Var = (lh4) this.c;
                FrameLayout frameLayout = lh4Var.a;
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                float[] fArr = lh4Var.E;
                fh4.a(frameLayout, frameLayout2, fArr);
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
                ue5 ue5Var = (ue5) this.c;
                boolean z4 = ue5Var.F;
                float f5 = ue5Var.G;
                if (z4) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.064f;
                        ue5Var.G = f6;
                        if (f6 > 1.0f) {
                            ue5Var.G = 1.0f;
                        }
                        invalidate();
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.064f;
                    ue5Var.G = f7;
                    if (f7 < 0.0f) {
                        ue5Var.G = 0.0f;
                    }
                    invalidate();
                }
                paint7.setColor(mo2.f(ue5Var.G, 1711607061, 1714752530));
                canvas2.drawCircle(getMeasuredWidth() / 2.0f, (getMeasuredHeight() / 2.0f) - pl.M(25.0f), (pl.M(5.0f) * ue5Var.G) + pl.M(35.0f), paint7);
                break;
            case 10:
                Paint paint8 = (Paint) this.b;
                ah5 ah5Var = (ah5) this.c;
                if (ah5Var.d != null && ah5Var.n.getVisibility() == 0 && ah5Var.d.getImageReceiver().E()) {
                    paint8.setAlpha((int) (ah5Var.n.getAlpha() * ah5Var.d.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint8);
                    break;
                }
                break;
            case 12:
                canvas2.drawColor(855638016);
                r96 r96Var = (r96) this.c;
                FrameLayout frameLayout3 = r96Var.n;
                FrameLayout frameLayout4 = (FrameLayout) this.b;
                float[] fArr2 = r96Var.J;
                r96.a(frameLayout3, frameLayout4, fArr2);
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
                    canvas2.translate(a10.c(((Bitmap) this.c).getWidth(), max, width2, 2.0f), a10.c(((Bitmap) this.c).getHeight(), max, height, 2.0f));
                    canvas2.scale(max, max);
                    canvas2.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas2.restore();
                    break;
                }
                break;
            case 14:
                Paint paint9 = (Paint) this.b;
                pk6 pk6Var = (pk6) this.c;
                fj1 fj1Var = pk6Var.r;
                kc0 kc0Var3 = pk6Var.e;
                if (kc0Var3 != null && fj1Var.getVisibility() == 0) {
                    paint9.setAlpha((int) (fj1Var.getAlpha() * kc0Var3.getImageReceiver().i1 * 85.0f));
                    canvas2.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint9);
                    break;
                }
                break;
            case 15:
                gf6 gf6Var = (gf6) this.b;
                super.onDraw(canvas);
                um umVar = (um) this.c;
                umVar.a = this;
                umVar.e(false, 0.0f);
                float f8 = umVar.c;
                if (f8 != 0.0f) {
                    if (f8 != 1.0f) {
                        canvas2.saveLayerAlpha(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight(), (int) (umVar.c * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    RectF rectF = pl.P;
                    rectF.set(0.0f, 0.0f, getLayoutParams().width, getMeasuredHeight());
                    gf6Var.e(rectF);
                    gf6Var.j(24.0f);
                    gf6Var.g(mo2.o(-1, 20), mo2.o(-1, 50), mo2.o(-1, 50), mo2.o(-1, 70));
                    gf6Var.draw(canvas2);
                    invalidate();
                    canvas2.restore();
                    break;
                }
                break;
            case 16:
                Paint paint10 = (Paint) this.b;
                paint10.setStrokeWidth(pl.O(1.66f));
                canvas2.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, pl.M(10.0f), paint10);
                zl8 zl8Var = (zl8) this.c;
                zl8Var.setBounds(0, 0, pl.M(10.0f), pl.M(10.0f));
                canvas2.save();
                canvas2.translate((getWidth() - pl.M(10.0f)) / 2.0f, (getHeight() - pl.M(10.0f)) / 2.0f);
                zl8Var.draw(canvas2);
                canvas2.restore();
                break;
            case 17:
                if (!((g8a) this.c).R0) {
                    dispatchDraw(canvas);
                    break;
                } else {
                    canvas2.drawColor(lvb.v0(lvb.G8, (hvb) this.b));
                    break;
                }
            case 18:
                cyb cybVar = (cyb) this.c;
                int currentItem = cybVar.l0.getCurrentItem();
                Paint paint11 = (Paint) this.b;
                int i3 = lvb.sf;
                paint11.setColor(cybVar.d ? lvb.D0(i3) : cybVar.getThemedColor(i3));
                while (i < 2) {
                    paint11.setAlpha(i == currentItem ? rt7.d4 : rt7.K1);
                    canvas2.drawCircle(pl.M((i * 15) + 3), pl.M(4.0f), pl.M(3.0f), paint11);
                    i++;
                }
                break;
            case 19:
                Paint paint12 = (Paint) this.b;
                paint12.setColor(lvb.w0(null, lvb.d6, false));
                int measuredHeight2 = getMeasuredHeight() - pl.M(3.0f);
                canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight2, paint12);
                zo5Var = ((e) ((efc) this.c)).parentLayout;
                ((ActionBarLayout) zo5Var).o(canvas2, measuredHeight2);
                break;
            case 20:
                super.onDraw(canvas);
                int save = canvas2.save();
                canvas2.scale(getWidth() / 336.0f, getHeight() / 205.0f);
                ryc rycVar = ((wyc) this.c).b;
                float[] fArr3 = (float[]) this.b;
                if (rycVar != null) {
                    rycVar.h(canvas2, fArr3);
                } else {
                    canvas2.drawColor(i0d.a(-16216082, fArr3));
                }
                canvas2.restoreToCount(save);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), TLObject.FLAG_30));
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
                ul0 ul0Var = (ul0) this.b;
                z81 z81Var = ul0Var.d;
                if (ul0Var.g != null && z81Var.getMeasuredHeight() != 0 && z81Var.getMeasuredWidth() != 0) {
                    ul0Var.a();
                    ul0Var.q = z81Var.getMeasuredHeight();
                    ul0Var.r = z81Var.getMeasuredWidth();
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
                ((ue5) this.c).d.setAlpha(f);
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
                ((ue5) this.c).d.setScaleX(f);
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
                ((ue5) this.c).d.setScaleY(f);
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
                ((ue5) this.c).d.setTranslationY(f);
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
                return ((fg0) this.b) == drawable || super.verifyDrawable(drawable);
            case 16:
                return drawable == ((zl8) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    @Override // sa4
    public final void J(float f, int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(Context context, zo5 zo5Var) {
        super(context);
        this.a = (byte) 11;
        this.c = new dn0(0, this, j63.h, 380L, true);
        this.b = zo5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z81(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(op2 op2Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = op2Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(ue5 ue5Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = ue5Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(Context context) {
        super(context);
        this.a = (byte) 13;
        this.b = new Paint(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(wyc wycVar, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = wycVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(efc efcVar, Context context) {
        super(context);
        this.a = (byte) 19;
        this.c = efcVar;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(cyb cybVar, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = cybVar;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(wc8 wc8Var, Context context) {
        super(context);
        this.a = (byte) 15;
        this.b = new gf6();
        this.c = new um(250L, j63.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(bw1 bw1Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = bw1Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z81(bw1 bw1Var, Context context, View view, hvb hvbVar) {
        super(context);
        this.a = (byte) 3;
        this.c = bw1Var;
        ul0 ul0Var = new ul0(view, this, hvbVar);
        this.b = ul0Var;
        ul0Var.p = false;
        ul0Var.n = true;
    }
}
