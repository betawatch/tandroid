// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.view.PixelCopy;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yve extends FrameLayout implements xue {
    public ValueAnimator H;
    public final Paint I;
    public final Paint J;
    public int K;
    public final /* synthetic */ ThemeActivity L;
    public final txe a;
    public final ly9 b;
    public final byte c;
    public final byte d;
    public final TextPaint e;
    public int f;
    public ValueAnimator h;
    public Bitmap n;
    public final Rect r;
    public float s;
    public int w;
    public float x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yve(ThemeActivity themeActivity, Context context) {
        super(context);
        hm5 hm5Var;
        this.L = themeActivity;
        this.c = (byte) 12;
        this.d = (byte) 30;
        this.r = new Rect();
        this.w = -1;
        this.I = new Paint(2);
        this.J = new Paint();
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(pm.M(16.0f));
        ly9 ly9Var = new ly9(context);
        this.b = ly9Var;
        ly9Var.setReportChanges(true);
        ly9Var.setSeparatorsCount(19);
        ly9Var.setDelegate(new cla(this, (byte) 6));
        ly9Var.setImportantForAccessibility(2);
        addView(ly9Var, f2i.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        hm5Var = ((e) themeActivity).parentLayout;
        txe txeVar = new txe(context, hm5Var, 0);
        this.a = txeVar;
        txeVar.setImportantForAccessibility(4);
        addView(txeVar, f2i.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    public final void a(float f, hx0 hx0Var) {
        final yve yveVar;
        final hx0 hx0Var2;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            this.H = null;
            valueAnimator.cancel();
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            bitmap.recycle();
            this.n = null;
        }
        if (this.w >= 0) {
            this.w = -1;
            requestLayout();
        }
        invalidate();
        ValueAnimator valueAnimator2 = this.h;
        txe txeVar = this.a;
        if (valueAnimator2 != null) {
            this.h = null;
            valueAnimator2.cancel();
            if (txeVar.J != null) {
                txeVar.J = null;
                of0 of0Var = txeVar.b;
                if (of0Var != null) {
                    of0Var.dispose();
                    txeVar.b = null;
                }
                txeVar.d = null;
                txeVar.h = false;
                txeVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        Activity parentActivity = this.L.getParentActivity();
        int width = txeVar.getWidth();
        final int height = txeVar.getHeight();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && isHardwareAccelerated() && width > 0 && height > 0 && yda.o() != 0 && rd7.g1().getBoolean("view_animations", true)) {
            txeVar.getLocationInWindow(new int[2]);
            float f2 = f - r10[0];
            if (txeVar.J != null) {
                txeVar.J = null;
                of0 of0Var2 = txeVar.b;
                if (of0Var2 != null) {
                    of0Var2.dispose();
                    txeVar.b = null;
                }
                txeVar.d = null;
                txeVar.h = false;
                txeVar.invalidate();
            }
            if (i >= 29 && txeVar.isHardwareAccelerated() && txeVar.getWidth() > 0) {
                sxe sxeVar = new sxe(txeVar);
                sxeVar.c = f2;
                int i2 = 0;
                boolean z = false;
                while (true) {
                    nb2[] nb2VarArr = sxeVar.q.r;
                    if (i2 >= nb2VarArr.length) {
                        break;
                    }
                    nb2 nb2Var = nb2VarArr[i2];
                    if (nb2Var != null && nb2Var.Q6 != null && nb2Var.getMessageObject() != null && nb2Var.getWidth() > 0 && nb2Var.U1(false) != null) {
                        rxe rxeVar = new rxe(sxeVar);
                        sxeVar.d[i2] = rxeVar;
                        rxeVar.a(nb2Var);
                        sxeVar.e[i2] = new rxe(sxeVar);
                        z = true;
                    }
                    i2++;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 33) {
                    sxeVar.j = gd.f();
                    Paint paint = new Paint();
                    sxeVar.k = paint;
                    paint.setShader(sxeVar.j);
                    sxeVar.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    Paint paint2 = new Paint();
                    sxeVar.l = paint2;
                    paint2.setShader(sxeVar.j);
                }
                if (z) {
                    txeVar.J = sxeVar;
                    this.w = height;
                    this.x = 0.0f;
                    hx0Var.run();
                    b();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.h = ofFloat;
                    ofFloat.setDuration(500L);
                    this.h.setInterpolator(q77.O);
                    this.h.addUpdateListener(new wve(this, (byte) 0));
                    this.h.addListener(new xve(this, (byte) 1));
                    this.h.start();
                    return;
                }
                i = i3;
            }
        }
        if (i < 26 || parentActivity == null || parentActivity.getWindow() == null || !isAttachedToWindow() || width <= 0 || height <= 0 || !rd7.g1().getBoolean("view_animations", true)) {
            hx0Var.run();
            b();
            return;
        }
        int[] iArr = new int[2];
        txeVar.getLocationInWindow(iArr);
        View decorView = parentActivity.getWindow().getDecorView();
        int i4 = iArr[0];
        int i5 = iArr[1];
        Rect rect = new Rect(i4, i5, width + i4, i5 + height);
        if (!rect.intersect(0, 0, decorView.getWidth(), decorView.getHeight())) {
            hx0Var.run();
            b();
            return;
        }
        int i6 = rect.left;
        int i7 = iArr[0];
        int i8 = rect.top;
        int i9 = iArr[1];
        final Rect rect2 = new Rect(i6 - i7, i8 - i9, rect.right - i7, rect.bottom - i9);
        final Bitmap createBitmap = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
        try {
            yveVar = this;
            hx0Var2 = hx0Var;
        } catch (Exception e) {
            e = e;
            yveVar = this;
            hx0Var2 = hx0Var;
        }
        try {
            PixelCopy.request(parentActivity.getWindow(), rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: vve
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i10) {
                    yve yveVar2 = yve.this;
                    Bitmap bitmap2 = createBitmap;
                    Rect rect3 = rect2;
                    int i11 = height;
                    hx0 hx0Var3 = hx0Var2;
                    if (i10 == 0 && yveVar2.isAttachedToWindow()) {
                        yveVar2.n = bitmap2;
                        yveVar2.r.set(rect3);
                        yveVar2.y = eve.v0(null, eve.oa, false);
                        yveVar2.w = i11;
                        yveVar2.x = 0.0f;
                        yveVar2.a.n = true;
                        yveVar2.s = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yveVar2.H = ofFloat2;
                        ofFloat2.setDuration(420L);
                        yveVar2.H.setInterpolator(q77.O);
                        yveVar2.H.addUpdateListener(new wve(yveVar2, (byte) 1));
                        yveVar2.H.addListener(new xve(yveVar2, (byte) 0));
                        yveVar2.H.start();
                    } else {
                        bitmap2.recycle();
                    }
                    hx0Var3.run();
                    yveVar2.b();
                }
            }, new Handler(Looper.getMainLooper()));
        } catch (Exception e2) {
            e = e2;
            xc4.g(e, true);
            createBitmap.recycle();
            hx0Var2.run();
            yveVar.b();
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.Ej));
    }

    public final void b() {
        txe txeVar = this.a;
        for (nb2 nb2Var : txeVar.getCells()) {
            nb2Var.getMessageObject().S1 = false;
            nb2Var.P1();
            nb2Var.requestLayout();
        }
        txeVar.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        super.dispatchDraw(canvas);
        if (this.n != null) {
            txe txeVar = this.a;
            float height = txeVar.getHeight();
            int i = (int) ((1.0f - this.s) * 255.0f);
            if (i <= 0) {
                return;
            }
            canvas.save();
            canvas.clipRect(txeVar.getLeft(), txeVar.getTop(), txeVar.getRight(), txeVar.getTop() + height);
            int left = txeVar.getLeft();
            Rect rect = this.r;
            canvas.translate(left + rect.left, txeVar.getTop() + rect.top);
            Paint paint = this.I;
            paint.setAlpha(i);
            canvas.drawBitmap(this.n, 0.0f, 0.0f, paint);
            int height2 = this.n.getHeight();
            if (rect.top + height2 < height) {
                int i2 = this.y;
                Paint paint2 = this.J;
                paint2.setColor(i2);
                paint2.setAlpha((int) ((1.0f - this.s) * Color.alpha(this.y)));
                canvas2 = canvas;
                canvas2.drawRect(0.0f, height2, this.n.getWidth(), height - rect.top, paint2);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            this.h = null;
            valueAnimator.cancel();
            txe txeVar = this.a;
            if (txeVar.J != null) {
                txeVar.J = null;
                of0 of0Var = txeVar.b;
                if (of0Var != null) {
                    of0Var.dispose();
                    txeVar.b = null;
                }
                txeVar.d = null;
                txeVar.h = false;
                txeVar.invalidate();
            }
            if (this.w >= 0) {
                this.w = -1;
                requestLayout();
            }
        }
        ValueAnimator valueAnimator2 = this.H;
        if (valueAnimator2 != null) {
            this.H = null;
            valueAnimator2.cancel();
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            bitmap.recycle();
            this.n = null;
        }
        if (this.w >= 0) {
            this.w = -1;
            requestLayout();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = eve.v0(null, eve.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(yda.S0), getMeasuredWidth() - pm.M(39.0f), pm.M(28.0f), textPaint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.b.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.f != size) {
            int i3 = yda.S0;
            byte b = this.c;
            this.b.setProgress((i3 - b) / (this.d - b));
            this.f = size;
        }
        if (this.w >= 0) {
            txe txeVar = this.a;
            int measuredHeight = txeVar.getMeasuredHeight();
            int round = Math.round(pm.Y1(this.x, this.w, measuredHeight));
            if (round != measuredHeight) {
                txeVar.measure(View.MeasureSpec.makeMeasureSpec(txeVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
                setMeasuredDimension(getMeasuredWidth(), (getMeasuredHeight() - measuredHeight) + round);
            }
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.b.getSeekBarAccessibilityDelegate().g(this, i, bundle);
    }

    @Override // xue
    public final void updateColors() {
        ly9 ly9Var = this.b;
        if (ly9Var == null) {
            return;
        }
        try {
            int v0 = eve.v0(null, eve.Ej, false);
            if (v0 != this.K) {
                this.K = v0;
                ly9Var.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
