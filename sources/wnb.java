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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class wnb extends oya {
    public final gm3 U;
    public final ScaleGestureDetector V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public float c0;
    public float d0;
    public float e0;
    public final /* synthetic */ xnb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnb(xnb xnbVar, Activity activity) {
        super(activity, null);
        this.f0 = xnbVar;
        this.b0 = false;
        this.U = new gm3(activity, new vnb(this));
        this.V = new ScaleGestureDetector(activity, new c18(this, (byte) 1));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        xnb xnbVar = this.f0;
        float width2 = width / xnbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = xnbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = xnbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(xnbVar.i0.getX() + xnbVar.r.getX(), xnbVar.i0.getY() + xnbVar.r.getY());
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
        canvas.translate(xnbVar.r.getX(), xnbVar.r.getY());
        for (int i = 0; i < xnbVar.r.getChildCount(); i++) {
            View childAt = xnbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == xnbVar.i0) {
                    for (int i2 = 0; i2 < xnbVar.i0.getChildCount(); i2++) {
                        View childAt2 = xnbVar.i0.getChildAt(i2);
                        if (childAt2 != xnbVar.Y0 && childAt2 != xnbVar.C0 && childAt2.getVisibility() == 0) {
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
        bnb bnbVar;
        float f;
        float f2;
        te9 te9Var;
        Path path;
        Path path2;
        Path path3;
        xnb xnbVar = this.f0;
        RectF rectF = xnbVar.I;
        RectF rectF2 = xnbVar.e0;
        RectF rectF3 = xnbVar.d0;
        Float f3 = xnbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : xnbVar.L;
        if (!xnbVar.K) {
            canvas.drawColor(fp2.p(-16777216, (int) ((1.0f - floatValue) * xnbVar.J * 255.0f)));
        }
        float V1 = bm.V1(xnbVar.H, 0.0f, xnbVar.J);
        if (xnbVar.J != 1.0f) {
            boolean z3 = xnbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    xnbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(xnbVar.r.getTranslationX(), xnbVar.r.getTranslationY());
                bm.Z1(xnbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = xnbVar.f0;
                path.rewind();
                path2 = xnbVar.f0;
                path2.addRoundRect(rectF3, V1, V1, Path.Direction.CW);
                path3 = xnbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(xnbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (xnbVar.r.getTranslationY() * xnbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                bnbVar = xnbVar.w1;
                if (bnbVar != null) {
                    wnb wnbVar = bnbVar.p1;
                    float[] fArr = bnbVar.Q1;
                    if (bnbVar.G1) {
                        bnbVar.G1 = r11;
                        if (bnbVar.C1 != null && (te9Var = bnbVar.D1) != null) {
                            fArr[r11] = te9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = bnbVar.D1.getMeasuredHeight() / 2.0f;
                            bnbVar.D1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (bnbVar.D1.getScaleX() * (bnbVar.D1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (bnbVar.D1.getScaleX() * (bnbVar.D1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= bm.M(120.0f) || scaleX2 <= wnbVar.getMeasuredHeight() - bm.M(200.0f)) {
                                float M = bm.M(120.0f);
                                hf9 hf9Var = bnbVar.C1;
                                if (scaleX < M) {
                                    hf9Var.setTop(true);
                                    bnbVar.C1.setTranslationY((bnbVar.D1.getScaleX() * (bnbVar.D1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    hf9Var.setTop((boolean) r11);
                                    bnbVar.C1.setTranslationY((scaleX - r7.getMeasuredHeight()) + bm.M(16.0f));
                                }
                            } else {
                                bnbVar.C1.setTop((boolean) r11);
                                bnbVar.C1.setTranslationY(bm.M(16.0f) + (bm.M(120.0f) - bnbVar.C1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < bnbVar.getMeasuredWidth() / 2.0f) {
                                bnbVar.C1.setMirrorX(true);
                                float measuredWidth = ((bnbVar.C1.getMeasuredWidth() / 2.0f) + bnbVar.C1.getX()) - (fArr[r11] - (bnbVar.D1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    bnbVar.C1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((bnbVar.C1.getMeasuredWidth() / 2.0f) + bnbVar.C1.getX()) - ((bnbVar.D1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    bnbVar.C1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                bnbVar.C1.setMirrorX(r11);
                            }
                            bnbVar.C1.setTranslationX((wnbVar.getMeasuredWidth() - bnbVar.C1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (xnbVar.G != null) {
                                    float i = Utilities.i(f - (xnbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    tnb tnbVar = xnbVar.G;
                                    ImageReceiver imageReceiver = tnbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.i0(rectF3);
                                        ImageReceiver imageReceiver2 = xnbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.o0((int) V1);
                                        xnbVar.G.e.setAlpha(i);
                                        xnbVar.G.e.g(canvas);
                                        xnbVar.G.e.o0(i2);
                                    } else {
                                        vpa vpaVar = tnbVar.d;
                                        if (vpaVar != null) {
                                            vpaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            vpa vpaVar2 = xnbVar.G.d;
                                            vpaVar2.g = (int) m0c.C(i, 255.0f, i, i);
                                            vpaVar2.draw(canvas);
                                        }
                                    }
                                    xnbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    xnbVar.G.a(canvas, i);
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
        bnbVar = xnbVar.w1;
        if (bnbVar != null) {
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
        xnb xnbVar = this.f0;
        on2 on2Var = xnbVar.J0;
        if (on2Var != null && on2Var.e) {
            float y = xnbVar.J0.getY() + xnbVar.j0.getY() + xnbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + xnbVar.J0.getHeight()) || this.a0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.a0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            xnbVar.J0.a(false, true);
            xnbVar.m0(true);
        }
        if (this.a0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.a0 = false;
        }
        this.V.onTouchEvent(motionEvent);
        this.U.P(motionEvent);
        if (motionEvent.getAction() == 1 && !this.W) {
            if (xnbVar.r.getTranslationY() <= 0.0f) {
                oy4 oy4Var = xnbVar.N0;
                if (oy4Var != null && oy4Var.getTranslationY() > 0.0f && !xnbVar.M0) {
                    xnbVar.d(!xnbVar.R1 && xnbVar.N0.getTranslationY() < ((float) xnbVar.N0.getPadding()));
                }
            } else if (xnbVar.L > 0.4f) {
                xnbVar.p(true);
            } else {
                xnbVar.c();
            }
            xnbVar.M0 = false;
            xnbVar.X = false;
            xnbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // oya
    public int getBottomPadding() {
        int height = getHeight();
        xnb xnbVar = this.f0;
        return (height - xnbVar.r.getBottom()) + xnbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.f0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        xnb xnbVar = this.f0;
        return (height - xnbVar.c0) - xnbVar.r.getBottom();
    }

    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        n54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xnb xnbVar = this.f0;
        int i6 = xnbVar.a0;
        int measuredHeight2 = xnbVar.n0.getMeasuredHeight();
        if (xnbVar.W) {
            i6 = 0;
        }
        int i7 = xnbVar.T;
        int b = t7f.b((measuredWidth - i7) / 2, xnbVar.Z, (measuredWidth - xnbVar.b0) - i7);
        int i8 = xnbVar.T + b;
        if (xnbVar.W) {
            i5 = xnbVar.U;
        } else {
            int i9 = xnbVar.c0;
            int i10 = xnbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (xnbVar.K) {
                float f = xnbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = xnbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = xnbVar.U;
        }
        xnbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        xnbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        hnb hnbVar = xnbVar.E2;
        if (hnbVar != null) {
            hnbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        oy4 oy4Var = xnbVar.N0;
        if (oy4Var != null) {
            oy4Var.layout((measuredWidth - oy4Var.getMeasuredWidth()) / 2, 0, (xnbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        onb onbVar = xnbVar.d1;
        if (onbVar != null && (emojiView = onbVar.f.getEmojiView()) != null) {
            emojiView.layout(xnbVar.Z, (measuredHeight - xnbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - xnbVar.b0, measuredHeight - xnbVar.c0);
        }
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            n54 n54Var = bnbVar.W1;
            if (n54Var != null) {
                n54Var.layout(xnbVar.Z, (measuredHeight - xnbVar.c0) - n54Var.getMeasuredHeight(), measuredWidth - xnbVar.b0, measuredHeight - xnbVar.c0);
            }
            hf9 hf9Var = xnbVar.w1.C1;
            if (hf9Var != null) {
                int i12 = xnbVar.Z;
                hf9Var.layout(i12, xnbVar.a0, hf9Var.getMeasuredWidth() + i12, xnbVar.w1.C1.getMeasuredHeight() + xnbVar.a0);
                k9a k9aVar = xnbVar.w1.C1.getReactionsWindow() != null ? xnbVar.w1.C1.getReactionsWindow().c : null;
                if (k9aVar != null) {
                    int i13 = xnbVar.Z;
                    k9aVar.layout(i13, xnbVar.a0, k9aVar.getMeasuredWidth() + i13, k9aVar.getMeasuredHeight() + xnbVar.a0);
                }
            }
        }
        inb inbVar = xnbVar.s1;
        if (inbVar != null) {
            inbVar.e.setPadding(0, xnbVar.a0, 0, xnbVar.c0);
            xnbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            xnbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        jnb jnbVar = xnbVar.t1;
        if (jnbVar != null) {
            jnbVar.f.setPadding(0, xnbVar.a0, 0, xnbVar.c0);
            xnbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            xnbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ht3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof r21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xnb xnbVar = this.f0;
        int i3 = (size - xnbVar.Z) - xnbVar.b0;
        int i4 = xnbVar.a0;
        int i5 = xnbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        xnbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            xnbVar.T = i3;
            xnbVar.U = ceil;
            xnbVar.W = i6 > i7 - i4;
        } else {
            xnbVar.W = false;
            xnbVar.U = ((size2 - M) - i5) - i4;
            xnbVar.T = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        xnbVar.V = Utilities.j((size2 - xnbVar.U) - (xnbVar.W ? 0 : i4), bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(xnbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        xnbVar.r.measure(View.MeasureSpec.makeMeasureSpec(xnbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(xnbVar.U + xnbVar.V, TLObject.FLAG_30));
        xnbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        hnb hnbVar = xnbVar.E2;
        if (hnbVar != null) {
            hnbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        oy4 oy4Var = xnbVar.N0;
        if (oy4Var != null) {
            oy4Var.measure(View.MeasureSpec.makeMeasureSpec(xnbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        onb onbVar = xnbVar.d1;
        if (onbVar != null) {
            n54 emojiView = onbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            n54 n54Var = bnbVar.W1;
            if (n54Var != null) {
                n54Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(xnbVar.w1.W1.getLayoutParams().height, TLObject.FLAG_30));
            }
            hf9 hf9Var = xnbVar.w1.C1;
            if (hf9Var != null) {
                measureChild(hf9Var, i, i2);
                if (xnbVar.w1.C1.getReactionsWindow() != null) {
                    measureChild(xnbVar.w1.C1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof ht3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof r21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(340.0f), size2 - (xnbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        inb inbVar = xnbVar.s1;
        if (inbVar != null) {
            inbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            xnbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        jnb jnbVar = xnbVar.t1;
        if (jnbVar != null) {
            jnbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            xnbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
