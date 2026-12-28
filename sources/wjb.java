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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class wjb extends zua {
    public final yd3 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final /* synthetic */ xjb i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjb(xjb xjbVar, Activity activity) {
        super(activity, null);
        this.i0 = xjbVar;
        this.e0 = false;
        this.a0 = new yd3(activity, new ujb(this));
        this.b0 = new ScaleGestureDetector(activity, new vjb(this));
    }

    public final void Q(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        xjb xjbVar = this.i0;
        float width2 = width / xjbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = xjbVar.b1.getTextureView();
        if (textureView == null) {
            textureView = xjbVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(xjbVar.l0.getX() + xjbVar.r.getX(), xjbVar.l0.getY() + xjbVar.r.getY());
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
        canvas.translate(xjbVar.r.getX(), xjbVar.r.getY());
        for (int i = 0; i < xjbVar.r.getChildCount(); i++) {
            View childAt = xjbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == xjbVar.l0) {
                    for (int i2 = 0; i2 < xjbVar.l0.getChildCount(); i2++) {
                        View childAt2 = xjbVar.l0.getChildAt(i2);
                        if (childAt2 != xjbVar.b1 && childAt2 != xjbVar.F0 && childAt2.getVisibility() == 0) {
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
        bjb bjbVar;
        float f;
        float f2;
        hc9 hc9Var;
        Path path;
        Path path2;
        Path path3;
        xjb xjbVar = this.i0;
        RectF rectF = xjbVar.L;
        RectF rectF2 = xjbVar.h0;
        RectF rectF3 = xjbVar.g0;
        Float f3 = xjbVar.P;
        float floatValue = f3 != null ? f3.floatValue() : xjbVar.O;
        if (!xjbVar.N) {
            canvas.drawColor(ro2.p(-16777216, (int) ((1.0f - floatValue) * xjbVar.M * 255.0f)));
        }
        float V1 = nm.V1(xjbVar.K, 0.0f, xjbVar.M);
        if (xjbVar.M != 1.0f) {
            boolean z3 = xjbVar.N;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    xjbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(xjbVar.r.getTranslationX(), xjbVar.r.getTranslationY());
                nm.Z1(xjbVar.M, rectF, rectF2, rectF3);
                canvas.save();
                path = xjbVar.i0;
                path.rewind();
                path2 = xjbVar.i0;
                path2.addRoundRect(rectF3, V1, V1, Path.Direction.CW);
                path3 = xjbVar.i0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(xjbVar.M * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (xjbVar.r.getTranslationY() * xjbVar.M));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                bjbVar = xjbVar.z1;
                if (bjbVar != null) {
                    wjb wjbVar = bjbVar.s1;
                    float[] fArr = bjbVar.T1;
                    if (bjbVar.J1) {
                        bjbVar.J1 = r11;
                        if (bjbVar.F1 != null && (hc9Var = bjbVar.G1) != null) {
                            fArr[r11] = hc9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = bjbVar.G1.getMeasuredHeight() / 2.0f;
                            bjbVar.G1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (bjbVar.G1.getScaleX() * (bjbVar.G1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (bjbVar.G1.getScaleX() * (bjbVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= nm.M(120.0f) || scaleX2 <= wjbVar.getMeasuredHeight() - nm.M(200.0f)) {
                                float M = nm.M(120.0f);
                                vc9 vc9Var = bjbVar.F1;
                                if (scaleX < M) {
                                    vc9Var.setTop(true);
                                    bjbVar.F1.setTranslationY((bjbVar.G1.getScaleX() * (bjbVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    vc9Var.setTop((boolean) r11);
                                    bjbVar.F1.setTranslationY((scaleX - r7.getMeasuredHeight()) + nm.M(16.0f));
                                }
                            } else {
                                bjbVar.F1.setTop((boolean) r11);
                                bjbVar.F1.setTranslationY(nm.M(16.0f) + (nm.M(120.0f) - bjbVar.F1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < bjbVar.getMeasuredWidth() / 2.0f) {
                                bjbVar.F1.setMirrorX(true);
                                float measuredWidth = ((bjbVar.F1.getMeasuredWidth() / 2.0f) + bjbVar.F1.getX()) - (fArr[r11] - (bjbVar.G1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    bjbVar.F1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((bjbVar.F1.getMeasuredWidth() / 2.0f) + bjbVar.F1.getX()) - ((bjbVar.G1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    bjbVar.F1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                bjbVar.F1.setMirrorX(r11);
                            }
                            bjbVar.F1.setTranslationX((wjbVar.getMeasuredWidth() - bjbVar.F1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (xjbVar.J != null) {
                                    float i = Utilities.i(f - (xjbVar.M * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    sjb sjbVar = xjbVar.J;
                                    ImageReceiver imageReceiver = sjbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.i0(rectF3);
                                        ImageReceiver imageReceiver2 = xjbVar.J.e;
                                        int i2 = imageReceiver2.a1[r11];
                                        imageReceiver2.o0((int) V1);
                                        xjbVar.J.e.setAlpha(i);
                                        xjbVar.J.e.g(canvas);
                                        xjbVar.J.e.o0(i2);
                                    } else {
                                        tma tmaVar = sjbVar.d;
                                        if (tmaVar != null) {
                                            tmaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            tma tmaVar2 = xjbVar.J.d;
                                            tmaVar2.g = (int) emb.C(i, 255.0f, i, i);
                                            tmaVar2.draw(canvas);
                                        }
                                    }
                                    xjbVar.J.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    xjbVar.J.a(canvas, i);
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
        bjbVar = xjbVar.z1;
        if (bjbVar != null) {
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
        this.i0.L();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.c0 = false;
        xjb xjbVar = this.i0;
        ym2 ym2Var = xjbVar.M0;
        if (ym2Var != null && ym2Var.e) {
            float y = xjbVar.M0.getY() + xjbVar.m0.getY() + xjbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + xjbVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            xjbVar.M0.a(false, true);
            xjbVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.x0(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (xjbVar.r.getTranslationY() <= 0.0f) {
                jz4 jz4Var = xjbVar.Q0;
                if (jz4Var != null && jz4Var.getTranslationY() > 0.0f && !xjbVar.P0) {
                    xjbVar.d(!xjbVar.U1 && xjbVar.Q0.getTranslationY() < ((float) xjbVar.Q0.getPadding()));
                }
            } else if (xjbVar.O > 0.4f) {
                xjbVar.p(true);
            } else {
                xjbVar.c();
            }
            xjbVar.P0 = false;
            xjbVar.a0 = false;
            xjbVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // zua
    public int getBottomPadding() {
        int height = getHeight();
        xjb xjbVar = this.i0;
        return (height - xjbVar.r.getBottom()) + xjbVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        xjb xjbVar = this.i0;
        return (height - xjbVar.f0) - xjbVar.r.getBottom();
    }

    @Override // zua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        t54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xjb xjbVar = this.i0;
        int i6 = xjbVar.d0;
        int measuredHeight2 = xjbVar.q0.getMeasuredHeight();
        if (xjbVar.Z) {
            i6 = 0;
        }
        int i7 = xjbVar.W;
        int b = trh.b((measuredWidth - i7) / 2, xjbVar.c0, (measuredWidth - xjbVar.e0) - i7);
        int i8 = xjbVar.W + b;
        if (xjbVar.Z) {
            i5 = xjbVar.X;
        } else {
            int i9 = xjbVar.f0;
            int i10 = xjbVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (xjbVar.N) {
                float f = xjbVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = xjbVar.X;
                }
            }
            if (i11 - i6 >= nm.M(40.0f)) {
                i6 = i11;
            }
            i5 = xjbVar.X;
        }
        xjbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        xjbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        hjb hjbVar = xjbVar.H2;
        if (hjbVar != null) {
            hjbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        jz4 jz4Var = xjbVar.Q0;
        if (jz4Var != null) {
            jz4Var.layout((measuredWidth - jz4Var.getMeasuredWidth()) / 2, 0, (xjbVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        njb njbVar = xjbVar.g1;
        if (njbVar != null && (emojiView = njbVar.f.getEmojiView()) != null) {
            emojiView.layout(xjbVar.c0, (measuredHeight - xjbVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - xjbVar.e0, measuredHeight - xjbVar.f0);
        }
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            t54 t54Var = bjbVar.Z1;
            if (t54Var != null) {
                t54Var.layout(xjbVar.c0, (measuredHeight - xjbVar.f0) - t54Var.getMeasuredHeight(), measuredWidth - xjbVar.e0, measuredHeight - xjbVar.f0);
            }
            vc9 vc9Var = xjbVar.z1.F1;
            if (vc9Var != null) {
                int i12 = xjbVar.c0;
                vc9Var.layout(i12, xjbVar.d0, vc9Var.getMeasuredWidth() + i12, xjbVar.z1.F1.getMeasuredHeight() + xjbVar.d0);
                u6a u6aVar = xjbVar.z1.F1.getReactionsWindow() != null ? xjbVar.z1.F1.getReactionsWindow().c : null;
                if (u6aVar != null) {
                    int i13 = xjbVar.c0;
                    u6aVar.layout(i13, xjbVar.d0, u6aVar.getMeasuredWidth() + i13, u6aVar.getMeasuredHeight() + xjbVar.d0);
                }
            }
        }
        ijb ijbVar = xjbVar.v1;
        if (ijbVar != null) {
            ijbVar.e.setPadding(0, xjbVar.d0, 0, xjbVar.f0);
            xjbVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            xjbVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        jjb jjbVar = xjbVar.w1;
        if (jjbVar != null) {
            jjbVar.f.setPadding(0, xjbVar.d0, 0, xjbVar.f0);
            xjbVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            xjbVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof tt3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof e31) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xjb xjbVar = this.i0;
        int i3 = (size - xjbVar.c0) - xjbVar.e0;
        int i4 = xjbVar.d0;
        int i5 = xjbVar.f0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = nm.M(48.0f);
        xjbVar.Y = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            xjbVar.W = i3;
            xjbVar.X = ceil;
            xjbVar.Z = i6 > i7 - i4;
        } else {
            xjbVar.Z = false;
            xjbVar.X = ((size2 - M) - i5) - i4;
            xjbVar.W = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        xjbVar.Y = Utilities.j((size2 - xjbVar.X) - (xjbVar.Z ? 0 : i4), nm.M(68.0f), nm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(xjbVar.Z ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        xjbVar.r.measure(View.MeasureSpec.makeMeasureSpec(xjbVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(xjbVar.X + xjbVar.Y, TLObject.FLAG_30));
        xjbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        hjb hjbVar = xjbVar.H2;
        if (hjbVar != null) {
            hjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        jz4 jz4Var = xjbVar.Q0;
        if (jz4Var != null) {
            jz4Var.measure(View.MeasureSpec.makeMeasureSpec(xjbVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        njb njbVar = xjbVar.g1;
        if (njbVar != null) {
            t54 emojiView = njbVar.f.getEmojiView();
            J();
            nm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            t54 t54Var = bjbVar.Z1;
            if (t54Var != null) {
                t54Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(xjbVar.z1.Z1.getLayoutParams().height, TLObject.FLAG_30));
            }
            vc9 vc9Var = xjbVar.z1.F1;
            if (vc9Var != null) {
                measureChild(vc9Var, i, i2);
                if (xjbVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(xjbVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof tt3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof e31) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(340.0f), size2 - (xjbVar.Z ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        ijb ijbVar = xjbVar.v1;
        if (ijbVar != null) {
            ijbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            xjbVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        jjb jjbVar = xjbVar.w1;
        if (jjbVar != null) {
            jjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            xjbVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
