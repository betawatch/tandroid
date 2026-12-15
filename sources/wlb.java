// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class wlb extends nwa {
    public final yl4 U;
    public final ScaleGestureDetector V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public float c0;
    public float d0;
    public float e0;
    public final /* synthetic */ xlb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wlb(xlb xlbVar, Activity activity) {
        super(activity, null);
        this.f0 = xlbVar;
        this.b0 = false;
        this.U = new yl4(activity, new ulb(this));
        this.V = new ScaleGestureDetector(activity, new vlb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        xlb xlbVar = this.f0;
        float width2 = width / xlbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = xlbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = xlbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(xlbVar.i0.getX() + xlbVar.r.getX(), xlbVar.i0.getY() + xlbVar.r.getY());
            try {
                Bitmap bitmap2 = textureView.getBitmap((int) (textureView.getWidth() / f), (int) (textureView.getHeight() / f));
                float f2 = 1.0f / width2;
                canvas.scale(f2, f2);
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, new Paint(2));
                bitmap2.recycle();
            } catch (Exception unused) {
            }
            canvas.restore();
        }
        canvas.save();
        canvas.translate(xlbVar.r.getX(), xlbVar.r.getY());
        for (int i = 0; i < xlbVar.r.getChildCount(); i++) {
            View childAt = xlbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == xlbVar.i0) {
                    for (int i2 = 0; i2 < xlbVar.i0.getChildCount(); i2++) {
                        View childAt2 = xlbVar.i0.getChildAt(i2);
                        if (childAt2 != xlbVar.Y0 && childAt2 != xlbVar.C0 && childAt2.getVisibility() == 0) {
                            canvas.save();
                            canvas.translate(childAt2.getX(), childAt2.getY());
                            childAt2.draw(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    childAt.draw(canvas);
                }
                canvas.restore();
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        ?? r11;
        blb blbVar;
        float f;
        float f2;
        vc9 vc9Var;
        Path path;
        Path path2;
        Path path3;
        xlb xlbVar = this.f0;
        RectF rectF = xlbVar.I;
        RectF rectF2 = xlbVar.e0;
        RectF rectF3 = xlbVar.d0;
        Float f3 = xlbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : xlbVar.L;
        if (!xlbVar.K) {
            canvas.drawColor(hp2.o(-16777216, (int) ((1.0f - floatValue) * xlbVar.J * 255.0f)));
        }
        float U1 = bm.U1(xlbVar.H, 0.0f, xlbVar.J);
        if (xlbVar.J != 1.0f) {
            boolean z3 = xlbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    xlbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(xlbVar.r.getTranslationX(), xlbVar.r.getTranslationY());
                bm.Y1(xlbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = xlbVar.f0;
                path.rewind();
                path2 = xlbVar.f0;
                path2.addRoundRect(rectF3, U1, U1, Path.Direction.CW);
                path3 = xlbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(xlbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (xlbVar.r.getTranslationY() * xlbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                blbVar = xlbVar.w1;
                if (blbVar != null) {
                    wlb wlbVar = blbVar.n1;
                    float[] fArr = blbVar.O1;
                    if (blbVar.E1) {
                        blbVar.E1 = r11;
                        if (blbVar.A1 != null && (vc9Var = blbVar.B1) != null) {
                            fArr[r11] = vc9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = blbVar.B1.getMeasuredHeight() / 2.0f;
                            blbVar.B1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (blbVar.B1.getScaleX() * (blbVar.B1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (blbVar.B1.getScaleX() * (blbVar.B1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= bm.M(120.0f) || scaleX2 <= wlbVar.getMeasuredHeight() - bm.M(200.0f)) {
                                float M = bm.M(120.0f);
                                kd9 kd9Var = blbVar.A1;
                                if (scaleX < M) {
                                    kd9Var.setTop(true);
                                    blbVar.A1.setTranslationY((blbVar.B1.getScaleX() * (blbVar.B1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    kd9Var.setTop((boolean) r11);
                                    blbVar.A1.setTranslationY((scaleX - r7.getMeasuredHeight()) + bm.M(16.0f));
                                }
                            } else {
                                blbVar.A1.setTop((boolean) r11);
                                blbVar.A1.setTranslationY(bm.M(16.0f) + (bm.M(120.0f) - blbVar.A1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < blbVar.getMeasuredWidth() / 2.0f) {
                                blbVar.A1.setMirrorX(true);
                                float measuredWidth = ((blbVar.A1.getMeasuredWidth() / 2.0f) + blbVar.A1.getX()) - (fArr[r11] - (blbVar.B1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    blbVar.A1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((blbVar.A1.getMeasuredWidth() / 2.0f) + blbVar.A1.getX()) - ((blbVar.B1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    blbVar.A1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                blbVar.A1.setMirrorX(r11);
                            }
                            blbVar.A1.setTranslationX((wlbVar.getMeasuredWidth() - blbVar.A1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (xlbVar.G != null) {
                                    float i = Utilities.i(f - (xlbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    slb slbVar = xlbVar.G;
                                    ImageReceiver imageReceiver = slbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = xlbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) U1);
                                        xlbVar.G.e.setAlpha(i);
                                        xlbVar.G.e.h(canvas, null);
                                        xlbVar.G.e.q0(i2);
                                    } else {
                                        wna wnaVar = slbVar.d;
                                        if (wnaVar != null) {
                                            wnaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            wna wnaVar2 = xlbVar.G.d;
                                            wnaVar2.g = (int) l4c.B(i, 255.0f, i, i);
                                            wnaVar2.draw(canvas);
                                        }
                                    }
                                    xlbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    xlbVar.G.a(canvas, i);
                                    canvas.restore();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                f = 1.0f;
                f2 = 0.0f;
                super.dispatchDraw(canvas);
                if (z2) {
                }
            }
        } else {
            z = false;
        }
        z2 = z ? 1 : 0;
        r11 = z;
        blbVar = xlbVar.w1;
        if (blbVar != null) {
        }
        f = 1.0f;
        f2 = 0.0f;
        super.dispatchDraw(canvas);
        if (z2) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        this.f0.L();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.W = false;
        xlb xlbVar = this.f0;
        qn2 qn2Var = xlbVar.J0;
        if (qn2Var != null && qn2Var.e) {
            float y = xlbVar.J0.getY() + xlbVar.j0.getY() + xlbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + xlbVar.J0.getHeight()) || this.a0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.a0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            xlbVar.J0.a(false, true);
            xlbVar.m0(true);
        }
        if (this.a0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.a0 = false;
        }
        this.V.onTouchEvent(motionEvent);
        this.U.y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.W) {
            if (xlbVar.r.getTranslationY() <= 0.0f) {
                iy4 iy4Var = xlbVar.N0;
                if (iy4Var != null && iy4Var.getTranslationY() > 0.0f && !xlbVar.M0) {
                    xlbVar.d(!xlbVar.R1 && xlbVar.N0.getTranslationY() < ((float) xlbVar.N0.getPadding()));
                }
            } else if (xlbVar.L > 0.4f) {
                xlbVar.p(true);
            } else {
                xlbVar.c();
            }
            xlbVar.M0 = false;
            xlbVar.X = false;
            xlbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // nwa
    public int getBottomPadding() {
        int height = getHeight();
        xlb xlbVar = this.f0;
        return (height - xlbVar.r.getBottom()) + xlbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.f0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        xlb xlbVar = this.f0;
        return (height - xlbVar.c0) - xlbVar.r.getBottom();
    }

    @Override // nwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        p54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xlb xlbVar = this.f0;
        int i6 = xlbVar.a0;
        int measuredHeight2 = xlbVar.n0.getMeasuredHeight();
        if (xlbVar.W) {
            i6 = 0;
        }
        int i7 = xlbVar.T;
        int b = o4f.b((measuredWidth - i7) / 2, xlbVar.Z, (measuredWidth - xlbVar.b0) - i7);
        int i8 = xlbVar.T + b;
        if (xlbVar.W) {
            i5 = xlbVar.U;
        } else {
            int i9 = xlbVar.c0;
            int i10 = xlbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (xlbVar.K) {
                float f = xlbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = xlbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = xlbVar.U;
        }
        xlbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        xlbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        hlb hlbVar = xlbVar.E2;
        if (hlbVar != null) {
            hlbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        iy4 iy4Var = xlbVar.N0;
        if (iy4Var != null) {
            iy4Var.layout((measuredWidth - iy4Var.getMeasuredWidth()) / 2, 0, (xlbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        nlb nlbVar = xlbVar.d1;
        if (nlbVar != null && (emojiView = nlbVar.f.getEmojiView()) != null) {
            emojiView.layout(xlbVar.Z, (measuredHeight - xlbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - xlbVar.b0, measuredHeight - xlbVar.c0);
        }
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            p54 p54Var = blbVar.U1;
            if (p54Var != null) {
                p54Var.layout(xlbVar.Z, (measuredHeight - xlbVar.c0) - p54Var.getMeasuredHeight(), measuredWidth - xlbVar.b0, measuredHeight - xlbVar.c0);
            }
            kd9 kd9Var = xlbVar.w1.A1;
            if (kd9Var != null) {
                int i12 = xlbVar.Z;
                kd9Var.layout(i12, xlbVar.a0, kd9Var.getMeasuredWidth() + i12, xlbVar.w1.A1.getMeasuredHeight() + xlbVar.a0);
                n7a n7aVar = xlbVar.w1.A1.getReactionsWindow() != null ? xlbVar.w1.A1.getReactionsWindow().c : null;
                if (n7aVar != null) {
                    int i13 = xlbVar.Z;
                    n7aVar.layout(i13, xlbVar.a0, n7aVar.getMeasuredWidth() + i13, n7aVar.getMeasuredHeight() + xlbVar.a0);
                }
            }
        }
        ilb ilbVar = xlbVar.s1;
        if (ilbVar != null) {
            ilbVar.e.setPadding(0, xlbVar.a0, 0, xlbVar.c0);
            xlbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            xlbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        jlb jlbVar = xlbVar.t1;
        if (jlbVar != null) {
            jlbVar.f.setPadding(0, xlbVar.a0, 0, xlbVar.c0);
            xlbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            xlbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof et3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof u21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xlb xlbVar = this.f0;
        int i3 = (size - xlbVar.Z) - xlbVar.b0;
        int i4 = xlbVar.a0;
        int i5 = xlbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        xlbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            xlbVar.T = i3;
            xlbVar.U = ceil;
            xlbVar.W = i6 > i7 - i4;
        } else {
            xlbVar.W = false;
            xlbVar.U = ((size2 - M) - i5) - i4;
            xlbVar.T = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        xlbVar.V = Utilities.j((size2 - xlbVar.U) - (xlbVar.W ? 0 : i4), bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(xlbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        xlbVar.r.measure(View.MeasureSpec.makeMeasureSpec(xlbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(xlbVar.U + xlbVar.V, TLObject.FLAG_30));
        xlbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        hlb hlbVar = xlbVar.E2;
        if (hlbVar != null) {
            hlbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        iy4 iy4Var = xlbVar.N0;
        if (iy4Var != null) {
            iy4Var.measure(View.MeasureSpec.makeMeasureSpec(xlbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        nlb nlbVar = xlbVar.d1;
        if (nlbVar != null) {
            p54 emojiView = nlbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            p54 p54Var = blbVar.U1;
            if (p54Var != null) {
                p54Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(xlbVar.w1.U1.getLayoutParams().height, TLObject.FLAG_30));
            }
            kd9 kd9Var = xlbVar.w1.A1;
            if (kd9Var != null) {
                measureChild(kd9Var, i, i2);
                if (xlbVar.w1.A1.getReactionsWindow() != null) {
                    measureChild(xlbVar.w1.A1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof et3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof u21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(340.0f), size2 - (xlbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        ilb ilbVar = xlbVar.s1;
        if (ilbVar != null) {
            ilbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            xlbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        jlb jlbVar = xlbVar.t1;
        if (jlbVar != null) {
            jlbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            xlbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
