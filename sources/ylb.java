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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ylb extends pwa {
    public final yl4 U;
    public final ScaleGestureDetector V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public float c0;
    public float d0;
    public float e0;
    public final /* synthetic */ zlb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylb(zlb zlbVar, Activity activity) {
        super(activity, null);
        this.f0 = zlbVar;
        this.b0 = false;
        this.U = new yl4(activity, new wlb(this));
        this.V = new ScaleGestureDetector(activity, new xlb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        zlb zlbVar = this.f0;
        float width2 = width / zlbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = zlbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = zlbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(zlbVar.i0.getX() + zlbVar.r.getX(), zlbVar.i0.getY() + zlbVar.r.getY());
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
        canvas.translate(zlbVar.r.getX(), zlbVar.r.getY());
        for (int i = 0; i < zlbVar.r.getChildCount(); i++) {
            View childAt = zlbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == zlbVar.i0) {
                    for (int i2 = 0; i2 < zlbVar.i0.getChildCount(); i2++) {
                        View childAt2 = zlbVar.i0.getChildAt(i2);
                        if (childAt2 != zlbVar.Y0 && childAt2 != zlbVar.C0 && childAt2.getVisibility() == 0) {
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
        dlb dlbVar;
        float f;
        float f2;
        xc9 xc9Var;
        Path path;
        Path path2;
        Path path3;
        zlb zlbVar = this.f0;
        RectF rectF = zlbVar.I;
        RectF rectF2 = zlbVar.e0;
        RectF rectF3 = zlbVar.d0;
        Float f3 = zlbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : zlbVar.L;
        if (!zlbVar.K) {
            canvas.drawColor(hp2.o(-16777216, (int) ((1.0f - floatValue) * zlbVar.J * 255.0f)));
        }
        float U1 = bm.U1(zlbVar.H, 0.0f, zlbVar.J);
        if (zlbVar.J != 1.0f) {
            boolean z3 = zlbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    zlbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(zlbVar.r.getTranslationX(), zlbVar.r.getTranslationY());
                bm.Y1(zlbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = zlbVar.f0;
                path.rewind();
                path2 = zlbVar.f0;
                path2.addRoundRect(rectF3, U1, U1, Path.Direction.CW);
                path3 = zlbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(zlbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (zlbVar.r.getTranslationY() * zlbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                dlbVar = zlbVar.w1;
                if (dlbVar != null) {
                    ylb ylbVar = dlbVar.n1;
                    float[] fArr = dlbVar.O1;
                    if (dlbVar.E1) {
                        dlbVar.E1 = r11;
                        if (dlbVar.A1 != null && (xc9Var = dlbVar.B1) != null) {
                            fArr[r11] = xc9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = dlbVar.B1.getMeasuredHeight() / 2.0f;
                            dlbVar.B1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (dlbVar.B1.getScaleX() * (dlbVar.B1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (dlbVar.B1.getScaleX() * (dlbVar.B1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= bm.M(120.0f) || scaleX2 <= ylbVar.getMeasuredHeight() - bm.M(200.0f)) {
                                float M = bm.M(120.0f);
                                md9 md9Var = dlbVar.A1;
                                if (scaleX < M) {
                                    md9Var.setTop(true);
                                    dlbVar.A1.setTranslationY((dlbVar.B1.getScaleX() * (dlbVar.B1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    md9Var.setTop((boolean) r11);
                                    dlbVar.A1.setTranslationY((scaleX - r7.getMeasuredHeight()) + bm.M(16.0f));
                                }
                            } else {
                                dlbVar.A1.setTop((boolean) r11);
                                dlbVar.A1.setTranslationY(bm.M(16.0f) + (bm.M(120.0f) - dlbVar.A1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < dlbVar.getMeasuredWidth() / 2.0f) {
                                dlbVar.A1.setMirrorX(true);
                                float measuredWidth = ((dlbVar.A1.getMeasuredWidth() / 2.0f) + dlbVar.A1.getX()) - (fArr[r11] - (dlbVar.B1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    dlbVar.A1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((dlbVar.A1.getMeasuredWidth() / 2.0f) + dlbVar.A1.getX()) - ((dlbVar.B1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    dlbVar.A1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                dlbVar.A1.setMirrorX(r11);
                            }
                            dlbVar.A1.setTranslationX((ylbVar.getMeasuredWidth() - dlbVar.A1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (zlbVar.G != null) {
                                    float i = Utilities.i(f - (zlbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    ulb ulbVar = zlbVar.G;
                                    ImageReceiver imageReceiver = ulbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = zlbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) U1);
                                        zlbVar.G.e.setAlpha(i);
                                        zlbVar.G.e.h(canvas, null);
                                        zlbVar.G.e.q0(i2);
                                    } else {
                                        yna ynaVar = ulbVar.d;
                                        if (ynaVar != null) {
                                            ynaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            yna ynaVar2 = zlbVar.G.d;
                                            ynaVar2.g = (int) n4c.B(i, 255.0f, i, i);
                                            ynaVar2.draw(canvas);
                                        }
                                    }
                                    zlbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    zlbVar.G.a(canvas, i);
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
        dlbVar = zlbVar.w1;
        if (dlbVar != null) {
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
        zlb zlbVar = this.f0;
        qn2 qn2Var = zlbVar.J0;
        if (qn2Var != null && qn2Var.e) {
            float y = zlbVar.J0.getY() + zlbVar.j0.getY() + zlbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + zlbVar.J0.getHeight()) || this.a0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.a0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            zlbVar.J0.a(false, true);
            zlbVar.m0(true);
        }
        if (this.a0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.a0 = false;
        }
        this.V.onTouchEvent(motionEvent);
        this.U.y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.W) {
            if (zlbVar.r.getTranslationY() <= 0.0f) {
                ky4 ky4Var = zlbVar.N0;
                if (ky4Var != null && ky4Var.getTranslationY() > 0.0f && !zlbVar.M0) {
                    zlbVar.d(!zlbVar.R1 && zlbVar.N0.getTranslationY() < ((float) zlbVar.N0.getPadding()));
                }
            } else if (zlbVar.L > 0.4f) {
                zlbVar.p(true);
            } else {
                zlbVar.c();
            }
            zlbVar.M0 = false;
            zlbVar.X = false;
            zlbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // pwa
    public int getBottomPadding() {
        int height = getHeight();
        zlb zlbVar = this.f0;
        return (height - zlbVar.r.getBottom()) + zlbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.f0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        zlb zlbVar = this.f0;
        return (height - zlbVar.c0) - zlbVar.r.getBottom();
    }

    @Override // pwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        p54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        zlb zlbVar = this.f0;
        int i6 = zlbVar.a0;
        int measuredHeight2 = zlbVar.n0.getMeasuredHeight();
        if (zlbVar.W) {
            i6 = 0;
        }
        int i7 = zlbVar.T;
        int b = q4f.b((measuredWidth - i7) / 2, zlbVar.Z, (measuredWidth - zlbVar.b0) - i7);
        int i8 = zlbVar.T + b;
        if (zlbVar.W) {
            i5 = zlbVar.U;
        } else {
            int i9 = zlbVar.c0;
            int i10 = zlbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (zlbVar.K) {
                float f = zlbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = zlbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = zlbVar.U;
        }
        zlbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        zlbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        jlb jlbVar = zlbVar.E2;
        if (jlbVar != null) {
            jlbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        ky4 ky4Var = zlbVar.N0;
        if (ky4Var != null) {
            ky4Var.layout((measuredWidth - ky4Var.getMeasuredWidth()) / 2, 0, (zlbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        plb plbVar = zlbVar.d1;
        if (plbVar != null && (emojiView = plbVar.f.getEmojiView()) != null) {
            emojiView.layout(zlbVar.Z, (measuredHeight - zlbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - zlbVar.b0, measuredHeight - zlbVar.c0);
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            p54 p54Var = dlbVar.U1;
            if (p54Var != null) {
                p54Var.layout(zlbVar.Z, (measuredHeight - zlbVar.c0) - p54Var.getMeasuredHeight(), measuredWidth - zlbVar.b0, measuredHeight - zlbVar.c0);
            }
            md9 md9Var = zlbVar.w1.A1;
            if (md9Var != null) {
                int i12 = zlbVar.Z;
                md9Var.layout(i12, zlbVar.a0, md9Var.getMeasuredWidth() + i12, zlbVar.w1.A1.getMeasuredHeight() + zlbVar.a0);
                p7a p7aVar = zlbVar.w1.A1.getReactionsWindow() != null ? zlbVar.w1.A1.getReactionsWindow().c : null;
                if (p7aVar != null) {
                    int i13 = zlbVar.Z;
                    p7aVar.layout(i13, zlbVar.a0, p7aVar.getMeasuredWidth() + i13, p7aVar.getMeasuredHeight() + zlbVar.a0);
                }
            }
        }
        klb klbVar = zlbVar.s1;
        if (klbVar != null) {
            klbVar.e.setPadding(0, zlbVar.a0, 0, zlbVar.c0);
            zlbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            zlbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        llb llbVar = zlbVar.t1;
        if (llbVar != null) {
            llbVar.f.setPadding(0, zlbVar.a0, 0, zlbVar.c0);
            zlbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            zlbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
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
        zlb zlbVar = this.f0;
        int i3 = (size - zlbVar.Z) - zlbVar.b0;
        int i4 = zlbVar.a0;
        int i5 = zlbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        zlbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            zlbVar.T = i3;
            zlbVar.U = ceil;
            zlbVar.W = i6 > i7 - i4;
        } else {
            zlbVar.W = false;
            zlbVar.U = ((size2 - M) - i5) - i4;
            zlbVar.T = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        zlbVar.V = Utilities.j((size2 - zlbVar.U) - (zlbVar.W ? 0 : i4), bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(zlbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        zlbVar.r.measure(View.MeasureSpec.makeMeasureSpec(zlbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zlbVar.U + zlbVar.V, TLObject.FLAG_30));
        zlbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        jlb jlbVar = zlbVar.E2;
        if (jlbVar != null) {
            jlbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        ky4 ky4Var = zlbVar.N0;
        if (ky4Var != null) {
            ky4Var.measure(View.MeasureSpec.makeMeasureSpec(zlbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        plb plbVar = zlbVar.d1;
        if (plbVar != null) {
            p54 emojiView = plbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            p54 p54Var = dlbVar.U1;
            if (p54Var != null) {
                p54Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zlbVar.w1.U1.getLayoutParams().height, TLObject.FLAG_30));
            }
            md9 md9Var = zlbVar.w1.A1;
            if (md9Var != null) {
                measureChild(md9Var, i, i2);
                if (zlbVar.w1.A1.getReactionsWindow() != null) {
                    measureChild(zlbVar.w1.A1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof et3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof u21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(340.0f), size2 - (zlbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        klb klbVar = zlbVar.s1;
        if (klbVar != null) {
            klbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            zlbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        llb llbVar = zlbVar.t1;
        if (llbVar != null) {
            llbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            zlbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
