// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.StateSet;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wga extends FrameLayout {
    public static final int[] d = {j38.E1, 76, j38.x2, 96, j38.V1, 76, j38.T2, j38.u1};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(Context context, h8c h8cVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 16:
                super(context);
                this.c = new id5(8);
                this.b = h8cVar;
                break;
            default:
                LinearLayout j = dg9.j(context, 1);
                kp kpVar = new kp(context, false, false, false);
                this.b = kpVar;
                int i = l8c.A6;
                n9c.U(kpVar, i, h8cVar);
                kpVar.setTextSize(cn.M(17.0f));
                kpVar.setTypeface(cn.o());
                j.addView(kpVar, mgf.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                n9c.X(textView, i, h8cVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, mgf.r(-2, -2, 1));
                addView(j, mgf.e(-2, -2, 17));
                break;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int e2 = dg9.e(f, 15.0f, 1);
        float f2 = i2;
        int e3 = dg9.e(f2, 15.0f, 1);
        Bitmap createBitmap = Bitmap.createBitmap(e2, e3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(e2 / f, e3 / f2);
        canvas.drawColor(l8c.v0(null, l8c.ye, false));
        Drawable r0 = l8c.r0();
        if (r0 != null) {
            try {
                if (!(r0 instanceof BitmapDrawable) || ((BitmapDrawable) r0).getTileModeX() == Shader.TileMode.REPEAT || r0.getIntrinsicWidth() <= 0 || r0.getIntrinsicHeight() <= 0) {
                    r0.setBounds(0, 0, i, i2);
                } else {
                    float max = Math.max(f / r0.getIntrinsicWidth(), f2 / r0.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(r0.getIntrinsicWidth() * max);
                    int ceil2 = (int) Math.ceil(r0.getIntrinsicHeight() * max);
                    int i3 = (i - ceil) / 2;
                    int i4 = (i2 - ceil2) / 2;
                    r0.setBounds(i3, i4, ceil + i3, ceil2 + i4);
                }
                r0.draw(canvas);
            } catch (Exception e4) {
                tk4.g(e4, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(l8c.v0(null, l8c.la, false));
        RectF rectF = new RectF();
        float M = cn.M(16.0f);
        float M2 = (i2 - cn.n) - cn.M(64.0f);
        float M3 = cn.M(56.0f) + cn.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = cn.M(d[i5]);
            rectF.set(cn.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + cn.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + cn.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        ag8 ag8Var = (ag8) this.c;
        Drawable drawable = ag8Var.a;
        if (drawable == null) {
            super.onDraw(canvas);
        } else if ((drawable instanceof dv7) || (drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable)) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            ag8Var.a.draw(canvas);
        } else {
            int max = Math.max(0, ag8Var.K);
            float max2 = Math.max(getMeasuredWidth() / ag8Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / ag8Var.a.getIntrinsicHeight());
            int ceil = (int) Math.ceil(ag8Var.a.getIntrinsicWidth() * max2);
            int ceil2 = (int) Math.ceil(ag8Var.a.getIntrinsicHeight() * max2);
            int measuredWidth = (getMeasuredWidth() - ceil) / 2;
            int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
            ag8Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
            ag8Var.a.draw(canvas);
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (Paint) this.b);
    }

    public final /* synthetic */ Boolean c(MotionEvent motionEvent) {
        return Boolean.valueOf(super.dispatchTouchEvent(motionEvent));
    }

    public final /* synthetic */ Boolean d(MotionEvent motionEvent) {
        return Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v7 */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        h8c h8cVar;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        ?? r12;
        l4a l4aVar;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = l8c.U6;
                h8cVar = ((e) ((dr0) this.c).d).resourceProvider;
                paint.setColor(l8c.u0(i, h8cVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                break;
            case 4:
                nu0 nu0Var = (nu0) this.c;
                if (nu0Var.s != null && nu0Var.w) {
                    canvas.drawColor(Color.argb((int) (nu0Var.x * 56.0f), 0, 0, 0));
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
            case 7:
            case 10:
            case 11:
            case 12:
            case 15:
            case 17:
            case 18:
            case 20:
            case 21:
            case 22:
            default:
                super.dispatchDraw(canvas);
                break;
            case 6:
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(l8c.u0(l8c.U6, ((vj1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                break;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                hf2 hf2Var = (hf2) this.c;
                int measuredWidth = hf2Var.getMeasuredWidth();
                int i2 = hf2Var.f;
                float x = hf2Var.getX();
                float f5 = hf2Var.e;
                ora oraVar = hf2Var.d;
                oraVar.c(measuredWidth, i2, x, f5);
                canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), oraVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                break;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(l8c.u0(l8c.X6, ((cj2) this.c).K0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                break;
            case 13:
                super.dispatchDraw(canvas);
                float M = cn.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M, height, cn.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(ds1.e(4.0f, i3, M), height, cn.O(1.35f), (Paint) this.c);
                }
                break;
            case 14:
                d94 d94Var = (d94) this.c;
                if (d94Var.K.y0 || d94Var.x <= 0.0f) {
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, cn.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), j38.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (d94Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, cn.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                }
                break;
            case 16:
                id5 id5Var = (id5) this.c;
                id5Var.b(l8c.q1(0.65f, l8c.u0(l8c.X5, (h8c) this.b)));
                id5Var.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 19:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                tj5 tj5Var = (tj5) this.c;
                df0 df0Var = tj5Var.N;
                TextView textView = tj5Var.O;
                float f6 = tj5Var.S;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    df0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - m93.f.getInterpolation(f6);
                    float left = (tj5Var.T - getLeft()) * interpolation;
                    float left2 = (tj5Var.U - textView.getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((tj5Var.V - getRight()) * interpolation)), getMeasuredHeight());
                    df0Var.setTranslationX(left);
                    textView.setTranslationX(-left2);
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 23:
                c29 c29Var = (c29) this.b;
                c29Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = cn.P;
                rectF2.set(0.0f, cn.M(2.0f), getMeasuredWidth(), cn.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = c29Var.f;
                paint5.setAlpha(((z19) this.c).D1);
                canvas.drawRoundRect(rectF2, cn.M(24.0f) - 1, cn.M(24.0f) - 1, paint5);
                canvas.restore();
                super.dispatchDraw(canvas);
                break;
            case 24:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                if (profileActivity.i5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity.r.getX() + profileActivity.j5, (ProfileActivity.D2(profileActivity.r) + profileActivity.r.getY()) - (profileActivity.i5 instanceof p5b ? ((p5b) r3).getTextOffsetY() : 0));
                    f3 = 28.0f;
                    r12 = 0;
                    f2 = 255.0f;
                    f = 0.0f;
                    z = true;
                    f4 = 24.0f;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.i5.getMeasuredWidth(), profileActivity.i5.getMeasuredHeight(), (int) ((1.0f - profileActivity.W1) * 255.0f), 31);
                    profileActivity.i5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                } else {
                    f = 0.0f;
                    f2 = 255.0f;
                    f3 = 28.0f;
                    f4 = 24.0f;
                    z = true;
                    r12 = 0;
                }
                p5b p5bVar = profileActivity.k5;
                if (p5bVar != null && p5bVar.getPaint().getTextSize() > f) {
                    float textSize = (profileActivity.f.getPaint().getTextSize() * profileActivity.f.getScaleX()) / profileActivity.k5.getPaint().getTextSize();
                    canvas.save();
                    canvas.translate(((profileActivity.f.getScaleX() * profileActivity.f.getPaddingLeft()) + profileActivity.f.getX()) - (profileActivity.k5.getPaddingLeft() * textSize), ((profileActivity.f.getScaleY() * profileActivity.f.getTextOffsetY()) + profileActivity.f.getY()) - (profileActivity.k5.getTextOffsetY() * textSize));
                    canvas.scale(textSize, textSize);
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.k5.getMeasuredWidth(), profileActivity.k5.getMeasuredHeight(), (int) ((1.0f - profileActivity.W1) * f2), 31);
                    profileActivity.k5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                }
                if (profileActivity.E5 && profileActivity.M6 != f && profileActivity.C5 != 1.0f) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M2 = cn.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (cn.M(f3) - profileActivity.D5)) - M2) - profileActivity.B2();
                    profileActivity.G5.h0(x2, measuredHeight - (M2 / 2.0f), M2, M2);
                    profileActivity.G5.setAlpha(profileActivity.M6);
                    canvas.save();
                    float f7 = profileActivity.M6;
                    canvas.scale(f7, f7, profileActivity.G5.q(), profileActivity.G5.r());
                    profileActivity.G5.g(canvas);
                    canvas.restore();
                    float f8 = profileActivity.C5;
                    de1 de1Var = (de1) this.b;
                    if (f8 == f) {
                        if (de1Var == null) {
                            de1 de1Var2 = new de1(this);
                            this.b = de1Var2;
                            de1Var2.h = new aq8(this, (byte) 28);
                        }
                        float M3 = (1.0f - profileActivity.C5) * cn.M(f3);
                        float textWidth = profileActivity.r.getTextWidth();
                        float max = Math.max(textWidth, profileActivity.W != null ? profileActivity.W.getVisibilityFactor() * (cn.M(f4) + textWidth + cn.M(4.0f)) : f) + M3;
                        RectF rectF3 = cn.P;
                        rectF3.set(x2 - cn.M(4.0f), measuredHeight - cn.M(14.0f), x2 + max + cn.M(4.0f), measuredHeight + cn.M(14.0f));
                        de1 de1Var3 = (de1) this.b;
                        de1Var3.i = r12;
                        de1Var3.c = r12;
                        de1Var3.a(rectF3);
                        de1 de1Var4 = (de1) this.b;
                        de1Var4.n = z;
                        int p = or2.p(-1, 50);
                        de1Var4.g.setColor((int) r12);
                        l4a l4aVar2 = de1Var4.e;
                        if (l4aVar2 != null) {
                            l8c.G1(l4aVar2, p, z);
                        }
                        de1 de1Var5 = (de1) this.b;
                        de1Var5.c(canvas, de1Var5.g);
                        l4a l4aVar3 = de1Var5.e;
                        if (l4aVar3 != null) {
                            l4aVar3.draw(canvas);
                            break;
                        }
                    } else if (de1Var != null && (l4aVar = de1Var.e) != null) {
                        l4aVar.setState(StateSet.NOTHING);
                        l4aVar.jumpToCurrentState();
                        break;
                    }
                }
                break;
            case 25:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                o6d o6dVar = (o6d) this.b;
                o6dVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, cn.M(28.0f), cn.M(28.0f), o6dVar.b());
                super.dispatchDraw(canvas);
                break;
            case 26:
                Paint paint6 = (Paint) this.b;
                bm9 bm9Var = (bm9) this.c;
                h8c h8cVar2 = bm9Var.o0;
                byte b = bm9Var.Q0;
                paint6.setColor((b == 1 || b == 2 || b == 4) ? or2.p(-1, 30) : or2.f(0.7f, l8c.u0(l8c.z8, h8cVar2), l8c.u0(l8c.b5, h8cVar2)));
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - cn.O(6.0f)) / 2.0f;
                float d2 = bm9Var.d();
                RectF rectF5 = cn.P;
                rectF5.set(measuredWidth2 - measuredWidth3, (measuredHeight2 - measuredWidth3) - d2, measuredWidth2 + measuredWidth3, measuredHeight2 + measuredWidth3 + d2);
                canvas.save();
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), measuredWidth2, measuredHeight2);
                canvas.drawRoundRect(rectF5, measuredWidth3, measuredWidth3, paint6);
                canvas.restore();
                canvas.save();
                canvas.translate(0.0f, d2);
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 12:
                if (keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 4) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                ga3 ga3Var = (ga3) this.c;
                if (!ga3Var.k) {
                    return true;
                }
                ga3Var.d();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
        switch (this.a) {
            case 12:
                break;
            default:
                super.dispatchSetPressed(z);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                o oVar = (o) this.c;
                x6c m = oVar.U0.m(getContext());
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                LinearLayout linearLayout = (LinearLayout) this.b;
                obtain.offsetLocation(-linearLayout.getX(), -linearLayout.getY());
                if (oVar.U0.w() && oVar.U0.m(getContext()).onTouchEvent(obtain)) {
                    return true;
                }
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                if (motionEvent.getAction() != 0 || !oVar.U0.w() || (motionEvent.getY() >= linearLayout.getTop() && motionEvent.getY() <= linearLayout.getBottom())) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                if (oVar.U0.m(getContext()).onTouchEvent(obtain)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 16:
                super.dispatchTouchEvent(motionEvent);
                return true;
            case 18:
                kw5 kw5Var = (kw5) ((rq2) this.c).c;
                return kw5Var != null ? kw5Var.a(motionEvent, new vc5(this, (byte) 0)) : super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 11:
                if (view instanceof ke8) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 24:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                float f = profileActivity.U1;
                if (f >= 1.0f || view == profileActivity.d0 || view == profileActivity.f0 || view == profileActivity.g0) {
                    return super.drawChild(canvas, view, j);
                }
                if (f <= 0.0f) {
                    return false;
                }
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (profileActivity.U1 * 255.0f), 31);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            case 27:
                return view != ((SecretMediaViewer) this.b).x && super.drawChild(canvas, view, j);
            case 28:
                if (view != ((xja) this.c).l0 || !cv5.b || !cv5.f) {
                    return super.drawChild(canvas, view, j);
                }
                for (int i = 0; i < ((xja) this.c).l0.getChildCount(); i++) {
                    View childAt = ((xja) this.c).l0.getChildAt(i);
                    if (childAt instanceof hja) {
                        hja hjaVar = (hja) childAt;
                        if (hjaVar.getAnimatedScale() == 1.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        } else if (hjaVar.getAnimatedScale() > 0.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            ((Rect) this.b).set((int) (r5.centerX() - (hjaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (hjaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((hjaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((hjaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            canvas.scale(hjaVar.getAnimatedScale(), hjaVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    } else if ((childAt instanceof TextView) || (childAt instanceof cja) || (childAt instanceof bja) || (childAt instanceof dja)) {
                        ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                        canvas.save();
                        canvas.clipRect((Rect) this.b);
                        super.drawChild(canvas, view, j);
                        canvas.restore();
                    }
                }
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void f(float f) {
        kp kpVar = (kp) this.b;
        kpVar.a();
        kpVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(qhf.a(f, 0.0f, 1.0f) * 100.0f))), !xo6.a0, true);
        v91 v91Var = (v91) this.c;
        v91Var.c = f;
        v91Var.invalidate();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                ga3 ga3Var = (ga3) this.c;
                float f = ga3Var.v;
                float f2 = rect.bottom;
                if (f != f2 && ga3Var.w) {
                    ga3Var.v = f2;
                    wga wgaVar = ga3Var.c;
                    fa3 fa3Var = ga3Var.a;
                    if (!ga3Var.r) {
                        float f3 = ga3Var.u;
                        int M = cn.M(32.0f);
                        byte b = ga3Var.z;
                        byte b2 = 1;
                        if (b == 1 || b == 2) {
                            M = cn.M(24.0f);
                        }
                        float f4 = M;
                        if (fa3Var.getMeasuredHeight() + f3 > (wgaVar.getMeasuredHeight() - ga3Var.v) - f4) {
                            f3 = ((wgaVar.getMeasuredHeight() - ga3Var.v) - fa3Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        fa3Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new ba3(ga3Var, b2)).setInterpolator(m93.f).start();
                    }
                }
                return super.fitSystemWindows(rect);
            default:
                return super.fitSystemWindows(rect);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 15:
                super.invalidate();
                ((hu4) this.c).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 0:
                super.onAttachedToWindow();
                if (((Bitmap) this.c) == null && getWidth() > 0 && getHeight() > 0) {
                    this.c = e(getWidth(), getHeight());
                    break;
                }
                break;
            case 7:
                super.onAttachedToWindow();
                ((rc2) this.b).c();
                break;
            case 11:
                super.onAttachedToWindow();
                p13 p13Var = (p13) this.c;
                p13Var.A.H();
                p13Var.B.H();
                break;
            case 12:
                super.onAttachedToWindow();
                setTag(R.id.bulletin_delegate_tag, (k00) this.b);
                break;
            case 24:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).G5.H();
                break;
            case 27:
                super.onAttachedToWindow();
                ((SecretMediaViewer) this.b).h.H();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.c = null;
                    break;
                }
                break;
            case 7:
                super.onDetachedFromWindow();
                ((rc2) this.b).d();
                break;
            case 11:
                super.onDetachedFromWindow();
                p13 p13Var = (p13) this.c;
                p13Var.A.J();
                p13Var.B.J();
                break;
            case 12:
                super.onDetachedFromWindow();
                setTag(R.id.bulletin_delegate_tag, null);
                break;
            case 24:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).G5.J();
                break;
            case 27:
                super.onDetachedFromWindow();
                ((SecretMediaViewer) this.b).h.J();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                if (((Bitmap) this.c) != null) {
                    canvas.save();
                    canvas.scale(getWidth() / ((Bitmap) this.c).getWidth(), getHeight() / ((Bitmap) this.c).getHeight());
                    canvas.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                    canvas.restore();
                    break;
                } else {
                    canvas.drawColor(l8c.v0(null, l8c.X5, false));
                    break;
                }
            case 11:
                ((p13) this.b).g(canvas);
                break;
            case 22:
                b(canvas);
                ag8 ag8Var = (ag8) this.c;
                if (ag8Var.N != null && ag8Var.O != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    ag8Var.N.eraseColor(0);
                    ag8Var.O.save();
                    ag8Var.O.scale(ag8Var.N.getWidth() / getMeasuredWidth(), ag8Var.N.getHeight() / getMeasuredHeight());
                    b(ag8Var.O);
                    ag8Var.O.restore();
                    ag8Var.M.d();
                    break;
                }
                break;
            case 27:
                ((SecretMediaViewer) this.b).g(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        de1 de1Var;
        switch (this.a) {
            case 18:
                kw5 kw5Var = (kw5) ((rq2) this.c).d;
                return kw5Var != null ? kw5Var.a(motionEvent, new vc5(this, (byte) 1)) : super.onInterceptTouchEvent(motionEvent);
            case 24:
                return (((ProfileActivity) this.c).C5 == 0.0f && (de1Var = (de1) this.b) != null && de1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        v4b v4bVar;
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                nu0 nu0Var = (nu0) this.c;
                ou0 ou0Var = nu0Var.d;
                if (ou0Var != null) {
                    v4bVar = ((e) nu0Var).simpleActionBar;
                    ou0Var.setChromeTop(Math.max(0, v4bVar.getBottom() - nu0Var.d.x.top));
                }
                mu0 mu0Var = nu0Var.e;
                if (mu0Var != null) {
                    mu0Var.b();
                    break;
                }
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                np6 np6Var = (np6) ((rq2) this.c).e;
                if (np6Var != null) {
                    np6Var.run();
                    break;
                }
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int i6 = i5 * 3;
                int E = j19.E(275.0f, i6, 2);
                w46 w46Var = (w46) this.c;
                FrameLayout frameLayout = w46Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), w46Var.r.getMeasuredHeight() + E);
                int M = cn.M(139.0f) + cn.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - w46Var.e.getMeasuredWidth()) / 2;
                uz0 uz0Var = w46Var.e;
                uz0Var.layout(measuredWidth, M, uz0Var.getMeasuredWidth() + measuredWidth, w46Var.e.getMeasuredHeight() + M);
                j5d j5dVar = w46Var.d;
                j5dVar.layout(0, 0, j5dVar.getMeasuredWidth(), w46Var.d.getMeasuredHeight());
                int measuredHeight = ((i5 - w46Var.n.getMeasuredHeight()) / 2) + i6;
                int measuredWidth2 = (getMeasuredWidth() - w46Var.n.getMeasuredWidth()) / 2;
                w8 w8Var = w46Var.n;
                w8Var.layout(measuredWidth2, measuredHeight, w8Var.getMeasuredWidth() + measuredWidth2, w46Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - cn.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - w46Var.f.getMeasuredWidth()) / 2;
                TextView textView = w46Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), w46Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = cn.M(4.0f) + (cn.S1() ? 0 : cn.m);
                if (marginLayoutParams.topMargin != M3) {
                    marginLayoutParams.topMargin = M3;
                    frameLayout2.requestLayout();
                    break;
                }
                break;
            case 21:
                int M4 = cn.M(25.0f) + cn.M(150.0f) + j19.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = cn.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = cn.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = cn.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).h4();
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + cn.m;
                    iga igaVar = secretMediaViewer.n;
                    igaVar.layout(igaVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + cn.m)) - cn.M(10.0f);
                    ws5 ws5Var = secretMediaViewer.r;
                    ws5Var.layout(ws5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.c0 != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + cn.m;
                    gt8 gt8Var = secretMediaViewer.c0;
                    gt8Var.layout(gt8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.c0.getRight(), secretMediaViewer.c0.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i7 = i4 - i2;
                    view.layout(0, i7, i3 - i, cn.n + i7);
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(8.0f) + ((LinearLayout) this.b).getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(350.0f), TLObject.FLAG_30));
                break;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
                break;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                mz2 mz2Var = (mz2) this.c;
                if (!mz2Var.O || !mz2Var.N) {
                    int size = View.MeasureSpec.getSize(i2);
                    if (size == 0) {
                        size = viewGroup.getMeasuredHeight();
                    }
                    if (size == 0) {
                        size = (cn.q.y - a.getCurrentActionBarHeight()) - cn.m;
                    }
                    int M = cn.M(50.0f);
                    int M2 = mz2Var.w != 0 ? 0 : cn.M(30.0f) + M;
                    if (!mz2Var.I && !mz2Var.x) {
                        M2 += M;
                    }
                    int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M2 < paddingTop ? paddingTop - M2 : 0, TLObject.FLAG_30));
                    break;
                } else {
                    super.onMeasure(i, i2);
                    break;
                }
                break;
            case 17:
                c95 c95Var = (c95) this.c;
                ArrayList arrayList = c95Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(cn.M(14.0f));
                textPaint.setTypeface(cn.o());
                int M3 = cn.M(14.0f);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    M3 = dg9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i3)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - cn.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c95Var.z2.getLayoutParams();
                layoutParams.width = cn.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - cn.M(6.0f);
                super.onMeasure(i, i2);
                break;
            case 23:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(2.0f) + ((z19) this.c).s1, TLObject.FLAG_30));
                break;
            case 27:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                gt8 gt8Var = secretMediaViewer.c0;
                if (gt8Var != null) {
                    gt8Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((measuredHeight - a.getCurrentActionBarHeight()) - cn.m) - (secretMediaViewer.W.getVisibility() == 0 ? secretMediaViewer.W.getMeasuredHeight() : 0), TLObject.FLAG_30));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.n, TLObject.FLAG_30));
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.c = null;
                }
                if (i > 0 && i2 > 0) {
                    this.c = e(i, i2);
                    break;
                }
                break;
            case 16:
                super.onSizeChanged(i, i2, i3, i4);
                id5 id5Var = (id5) this.c;
                id5Var.setBounds(0, 0, i, i2);
                id5Var.c(0, cn.M(24.0f) + getPaddingBottom());
                break;
            case 22:
                ag8 ag8Var = (ag8) this.c;
                gb5 gb5Var = ag8Var.L;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    ag8Var.N = Bitmap.createBitmap(54, dg9.e(i2 * 54, i, 1), Bitmap.Config.ARGB_8888);
                    ag8Var.O = new Canvas(ag8Var.N);
                    gb5Var.b(ag8Var.N);
                    gb5Var.h = i;
                    gb5Var.n = i2;
                    break;
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x027c, code lost:
    
        if (r12 > r1) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0289, code lost:
    
        if (r0 > r1) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02dc, code lost:
    
        if (r1 > r2) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02eb, code lost:
    
        if (r1 > r2) goto L141;
     */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ed  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        DisplayMetrics displayMetrics;
        float f;
        de1 de1Var;
        float f2 = 0.0f;
        switch (this.a) {
            case 15:
                hu4 hu4Var = (hu4) this.c;
                cu4 cu4Var = hu4Var.r;
                boolean onTouchEvent = ((GestureDetector) ((lo4) this.b).b).onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    cn.h3(cu4Var, 200L);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    cn.r(cu4Var);
                    if (!hu4Var.h) {
                        h9b h9bVar = hu4Var.c.m;
                        if (((float) h9bVar.i) >= getWidth() / 2.0f) {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = 2.1474836E9f;
                        } else {
                            displayMetrics = getResources().getDisplayMetrics();
                            f = -2.1474836E9f;
                        }
                        h9bVar.i = hu4.a(displayMetrics, f);
                        hu4Var.d.m.i = hu4.b(getResources().getDisplayMetrics(), (float) hu4Var.d.m.i);
                        hu4Var.c.h();
                        hu4Var.d.h();
                    }
                    hu4Var.n = false;
                    hu4Var.f = false;
                    hu4Var.h = false;
                }
                return onTouchEvent;
            case 24:
                return (((ProfileActivity) this.c).C5 == 0.0f && (de1Var = (de1) this.b) != null && de1Var.b(motionEvent)) || super.onTouchEvent(motionEvent);
            case 27:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                if (secretMediaViewer.o0 == 0 && secretMediaViewer.L0 == 0) {
                    if (motionEvent.getPointerCount() == 1 && secretMediaViewer.N0.onTouchEvent(motionEvent) && secretMediaViewer.d1) {
                        secretMediaViewer.d1 = false;
                        secretMediaViewer.c1 = false;
                        secretMediaViewer.b1 = false;
                        secretMediaViewer.b(false);
                    } else if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                        secretMediaViewer.h1 = false;
                        hda hdaVar = secretMediaViewer.i1;
                        if (!hdaVar.q) {
                            hdaVar.a();
                        }
                        if (!secretMediaViewer.r0) {
                            if (motionEvent.getPointerCount() == 2) {
                                secretMediaViewer.P0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                secretMediaViewer.Q0 = secretMediaViewer.A0;
                                secretMediaViewer.R0 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                                secretMediaViewer.S0 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                                secretMediaViewer.T0 = secretMediaViewer.y0;
                                secretMediaViewer.U0 = secretMediaViewer.z0;
                                secretMediaViewer.b1 = true;
                                secretMediaViewer.c1 = false;
                            } else if (motionEvent.getPointerCount() == 1) {
                                secretMediaViewer.V0 = motionEvent.getX();
                                float y = motionEvent.getY();
                                secretMediaViewer.W0 = y;
                                secretMediaViewer.s0 = y;
                                secretMediaViewer.r0 = false;
                                secretMediaViewer.f1 = true;
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 2) {
                        if (motionEvent.getPointerCount() == 2 && !secretMediaViewer.r0 && secretMediaViewer.b1) {
                            secretMediaViewer.h1 = true;
                            secretMediaViewer.A0 = (((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / secretMediaViewer.P0) * secretMediaViewer.Q0;
                            secretMediaViewer.y0 = xyb.x(secretMediaViewer.A0, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                            float height = secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2);
                            float height2 = (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0;
                            float f3 = secretMediaViewer.A0;
                            secretMediaViewer.z0 = xyb.x(f3, secretMediaViewer.Q0, height2, height);
                            secretMediaViewer.o(f3);
                            secretMediaViewer.e.invalidate();
                        } else if (motionEvent.getPointerCount() == 1) {
                            float abs = Math.abs(motionEvent.getX() - secretMediaViewer.V0);
                            float abs2 = Math.abs(motionEvent.getY() - secretMediaViewer.s0);
                            if (abs > cn.M(3.0f) || abs2 > cn.M(3.0f)) {
                                secretMediaViewer.h1 = true;
                            }
                            if (secretMediaViewer.f1 && !secretMediaViewer.r0 && secretMediaViewer.A0 == 1.0f && abs2 >= cn.M(30.0f) && abs2 / 2.0f > abs) {
                                secretMediaViewer.r0 = true;
                                secretMediaViewer.c1 = false;
                                secretMediaViewer.s0 = motionEvent.getY();
                                if (secretMediaViewer.m0) {
                                    secretMediaViewer.n(false, true);
                                }
                            } else if (secretMediaViewer.r0) {
                                secretMediaViewer.z0 = motionEvent.getY() - secretMediaViewer.s0;
                                secretMediaViewer.e.invalidate();
                            } else if (secretMediaViewer.e1 || secretMediaViewer.L0 != 0) {
                                secretMediaViewer.e1 = false;
                                secretMediaViewer.V0 = motionEvent.getX();
                                secretMediaViewer.W0 = motionEvent.getY();
                            } else {
                                float x = secretMediaViewer.V0 - motionEvent.getX();
                                float y2 = secretMediaViewer.W0 - motionEvent.getY();
                                if (secretMediaViewer.c1 || ((secretMediaViewer.A0 == 1.0f && Math.abs(y2) + cn.M(12.0f) < Math.abs(x)) || secretMediaViewer.A0 != 1.0f)) {
                                    if (!secretMediaViewer.c1) {
                                        secretMediaViewer.c1 = true;
                                        secretMediaViewer.f1 = false;
                                        x = 0.0f;
                                        y2 = 0.0f;
                                    }
                                    secretMediaViewer.V0 = motionEvent.getX();
                                    secretMediaViewer.W0 = motionEvent.getY();
                                    secretMediaViewer.o(secretMediaViewer.A0);
                                    float f4 = secretMediaViewer.y0;
                                    if (f4 < secretMediaViewer.X0 || f4 > secretMediaViewer.Y0) {
                                        x /= 3.0f;
                                    }
                                    float f5 = secretMediaViewer.a1;
                                    if (f5 == 0.0f) {
                                        float f6 = secretMediaViewer.Z0;
                                        if (f6 == 0.0f) {
                                            float f7 = secretMediaViewer.z0;
                                            float f8 = f7 - y2;
                                            if (f8 < f6) {
                                                secretMediaViewer.z0 = f6;
                                                f5 = f6;
                                            } else if (f8 > f5) {
                                                secretMediaViewer.z0 = f5;
                                            } else {
                                                f5 = f7;
                                                f2 = y2;
                                            }
                                            secretMediaViewer.y0 = f4 - x;
                                            if (secretMediaViewer.A0 != 1.0f) {
                                                secretMediaViewer.z0 = f5 - f2;
                                            }
                                            secretMediaViewer.e.invalidate();
                                        }
                                    }
                                    float f9 = secretMediaViewer.z0;
                                    if (f9 < secretMediaViewer.Z0 || f9 > f5) {
                                        y2 /= 3.0f;
                                    }
                                    f5 = f9;
                                    f2 = y2;
                                    secretMediaViewer.y0 = f4 - x;
                                    if (secretMediaViewer.A0 != 1.0f) {
                                    }
                                    secretMediaViewer.e.invalidate();
                                }
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                        if (secretMediaViewer.b1) {
                            secretMediaViewer.e1 = true;
                            float f10 = secretMediaViewer.A0;
                            if (f10 < 1.0f) {
                                secretMediaViewer.o(1.0f);
                                secretMediaViewer.a(1.0f, 0.0f, 0.0f, true);
                            } else if (f10 > 3.0f) {
                                float x2 = xyb.x(3.0f, secretMediaViewer.Q0, (secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2)) - secretMediaViewer.T0, secretMediaViewer.R0 - (secretMediaViewer.e.getWidth() / 2));
                                float x3 = xyb.x(3.0f, secretMediaViewer.Q0, (secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2)) - secretMediaViewer.U0, secretMediaViewer.S0 - (secretMediaViewer.e.getHeight() / 2));
                                secretMediaViewer.o(3.0f);
                                float f11 = secretMediaViewer.X0;
                                if (x2 >= f11) {
                                    f11 = secretMediaViewer.Y0;
                                    break;
                                }
                                x2 = f11;
                                float f12 = secretMediaViewer.Z0;
                                if (x3 >= f12) {
                                    f12 = secretMediaViewer.a1;
                                    break;
                                }
                                x3 = f12;
                                secretMediaViewer.a(3.0f, x2, x3, true);
                            } else {
                                secretMediaViewer.b(true);
                            }
                            secretMediaViewer.b1 = false;
                        } else if (secretMediaViewer.r0) {
                            if (Math.abs(secretMediaViewer.s0 - motionEvent.getY()) > secretMediaViewer.e.getHeight() / 6.0f) {
                                secretMediaViewer.c(true, false);
                            } else {
                                secretMediaViewer.a(1.0f, 0.0f, 0.0f, false);
                            }
                            secretMediaViewer.r0 = false;
                        } else if (secretMediaViewer.c1) {
                            float f13 = secretMediaViewer.y0;
                            float f14 = secretMediaViewer.z0;
                            secretMediaViewer.o(secretMediaViewer.A0);
                            secretMediaViewer.c1 = false;
                            secretMediaViewer.f1 = true;
                            float f15 = secretMediaViewer.y0;
                            float f16 = secretMediaViewer.X0;
                            if (f15 >= f16) {
                                f16 = secretMediaViewer.Y0;
                                break;
                            }
                            f13 = f16;
                            float f17 = secretMediaViewer.z0;
                            float f18 = secretMediaViewer.Z0;
                            if (f17 >= f18) {
                                f18 = secretMediaViewer.a1;
                                break;
                            }
                            f14 = f18;
                            secretMediaViewer.a(secretMediaViewer.A0, f13, f14, false);
                        }
                    }
                }
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 4:
                super.onViewAdded(view);
                if (view instanceof ou0) {
                    view.setOutlineProvider(new co0(this, (byte) 1));
                    view.setClipToOutline(true);
                    break;
                }
                break;
            default:
                super.onViewAdded(view);
                break;
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        switch (this.a) {
            case 22:
                ((Paint) this.b).setColor(i);
                break;
            default:
                super.setBackgroundColor(i);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 15:
                super.setTranslationX(f);
                ((hu4) this.c).invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 15:
                super.setTranslationY(f);
                ((hu4) this.c).invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    private final void a(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wga(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wga(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(hf2 hf2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = hf2Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(ga3 ga3Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = ga3Var;
        this.b = new k00(this, (byte) 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(vj1 vj1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = vj1Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(dr0 dr0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = dr0Var;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(vc2 vc2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = vc2Var;
        this.b = new rc2(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(Context context) {
        super(context);
        this.a = (byte) 0;
        Paint paint = new Paint(2);
        this.b = paint;
        setWillNotDraw(false);
        boolean o = l8c.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        cn.i(colorMatrix, o ? 0.04f : 0.25f);
        cn.h(colorMatrix, o ? -0.04f : -0.07f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(Activity activity, o6d o6dVar) {
        super(activity);
        this.a = (byte) 25;
        this.c = new RectF();
        this.b = o6dVar;
        o6dVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        rl4.u(15.0f, 2131742696, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(cn.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(xo6.M0(2131742697, null));
        addView(textView, mgf.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, mgf.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(rq2 rq2Var, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = rq2Var;
        this.b = new qv2(this, context);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(ag8 ag8Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.c = ag8Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 21;
        this.b = textView;
        this.c = textView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(nu0 nu0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = nu0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 27;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(xja xjaVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = xjaVar;
        this.b = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wga(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(cj2 cj2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = cj2Var;
        this.b = new Paint();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(p13 p13Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = p13Var;
        this.b = p13Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        rl4.u(16.0f, 2131744788, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, mgf.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wga(bm9 bm9Var, Context context) {
        super(context);
        this.a = (byte) 26;
        this.c = bm9Var;
        this.b = new Paint(1);
    }
}
