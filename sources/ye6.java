// default package

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ye6 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye6(l2b l2bVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = l2bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = an.a;
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).dispatchApplyWindowInsets(windowInsets);
                }
                return windowInsets;
            default:
                return super.dispatchApplyWindowInsets(windowInsets);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        vf2 vf2Var;
        ImageReceiver imageReceiver;
        float f;
        float f2;
        Canvas canvas3 = canvas;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                View view = launchActivity.I0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr = launchActivity.E1;
                    if (iArr == null) {
                        iArr = new int[2];
                        launchActivity.E1 = iArr;
                    }
                    launchActivity.I0.getLocationInWindow(iArr);
                    int[] iArr2 = launchActivity.E1;
                    int i = iArr2[0];
                    int i2 = iArr2[1];
                    getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.E1;
                    int i3 = i - iArr3[0];
                    int i4 = i2 - iArr3[1];
                    canvas3.save();
                    canvas3.translate(i3, i4);
                    launchActivity.I0.getBackground().draw(canvas3);
                    canvas3.restore();
                    break;
                }
                break;
            case 2:
                jw6 jw6Var = (jw6) obj;
                int i5 = fqd.U6;
                int themedColor = jw6Var.getThemedColor(i5);
                int i6 = fqd.X5;
                int themedColor2 = jw6Var.getThemedColor(i6);
                cne cneVar = jw6Var.c;
                int f3 = fr2.f(cneVar != null ? cneVar.o(jw6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = jw6Var.T;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), fqd.k0(f3));
                }
                if (jw6Var.U != 0) {
                    canvas.drawRect(getWidth() - jw6Var.U, 0.0f, getWidth(), getHeight(), fqd.k0(f3));
                }
                super.dispatchDraw(canvas);
                jw6Var.l0();
                ab5 ab5Var = jw6Var.Z;
                int themedColor3 = jw6Var.getThemedColor(i5);
                int themedColor4 = jw6Var.getThemedColor(i6);
                cne cneVar2 = jw6Var.c;
                ab5Var.a(fr2.f(cneVar2 != null ? cneVar2.o(jw6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                gw6 gw6Var = jw6Var.O;
                if (gw6Var != null) {
                    gw6Var.invalidate();
                    break;
                }
                break;
            case 18:
                jba jbaVar = (jba) obj;
                if (jbaVar.r <= 0.0f || jbaVar.e == null) {
                    canvas2 = canvas;
                } else {
                    jbaVar.f.reset();
                    float width = getWidth() / jbaVar.c.getWidth();
                    jbaVar.f.postScale(width, width);
                    jbaVar.d.setLocalMatrix(jbaVar.f);
                    jbaVar.e.setAlpha((int) (jbaVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), jbaVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = jbaVar.I;
                if (drawable != null) {
                    drawable.setAlpha((int) (jbaVar.r * 255.0f));
                    canvas2.save();
                    float f4 = jbaVar.L;
                    float f5 = jbaVar.K;
                    float f6 = jbaVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + jbaVar.M);
                    float V1 = an.V1(an.V1(Math.min(jbaVar.N, jbaVar.O), Math.max(jbaVar.N, jbaVar.O), 0.75f), 1.0f, jbaVar.r);
                    canvas2.scale(V1, V1, ((jbaVar.I.getBounds().width() / 2.0f) * jbaVar.N) + (-jbaVar.L) + jbaVar.I.getBounds().left, ((jbaVar.I.getBounds().height() / 2.0f) * jbaVar.O) + (-jbaVar.M) + jbaVar.I.getBounds().top);
                    eo0 eo0Var = jbaVar.J;
                    if (eo0Var != null) {
                        eo0Var.setAlpha((int) (jbaVar.r * 255.0f));
                        jbaVar.J.draw(canvas2);
                    }
                    jbaVar.I.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                jfa jfaVar = (jfa) obj;
                if (jfaVar.s > 0.0f && jfaVar.n != null) {
                    jfaVar.r.reset();
                    float width2 = getWidth() / jfaVar.f.getWidth();
                    jfaVar.r.postScale(width2, width2);
                    jfaVar.h.setLocalMatrix(jfaVar.r);
                    jfaVar.n.setAlpha((int) (jfaVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), jfaVar.n);
                }
                if (jfaVar.b0 && (vf2Var = jfaVar.S) != null) {
                    vf2Var.setVisibility(4);
                    jfaVar.b0 = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                fha fhaVar = (fha) obj;
                ImageReceiver imageReceiver2 = fhaVar.b;
                Rect rect = fhaVar.e;
                pia piaVar = fhaVar.T;
                zha zhaVar = fhaVar.a;
                if (fhaVar.n != null && fhaVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    fhaVar.r.setAlpha((int) (fhaVar.M * 255.0f));
                    canvas3.drawBitmap(fhaVar.n, 0.0f, 0.0f, fhaVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (zhaVar != null) {
                    Drawable drawable2 = zhaVar.H;
                    if (drawable2 != null) {
                        if (fhaVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(fr2.f(fhaVar.M, piaVar.r1, piaVar.j1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(piaVar.o1);
                        }
                        drawable2.setAlpha((int) ((1.0f - fhaVar.M) * f));
                        RectF rectF = an.P;
                        rectF.set(rect);
                        float f7 = zhaVar.P;
                        float max = (f7 != 0.0f || zhaVar.U > 0.0f) ? (((1.0f - Math.max(zhaVar.U * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = an.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - fhaVar.M) * (1.0f - zhaVar.Q));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((zhaVar.R * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (fhaVar.M * an.M(45.0f)) + fhaVar.J);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = zhaVar.R;
                        if (i8 == 0) {
                            rect2.offset(an.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(an.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-an.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(an.M(f8 * (-8.0f)), 0);
                        }
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - fhaVar.M) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (piaVar.e0.getX() + piaVar.s0.getX() + fhaVar.H), piaVar.e0.getY() + ((int) piaVar.s0.getY()) + fhaVar.I);
                        piaVar.s0.draw(canvas3);
                        canvas3.restore();
                    } else if (zhaVar.r && (imageReceiver = zhaVar.f) != null) {
                        imageReceiver.setAlpha(1.0f - fhaVar.M);
                        zhaVar.f.i0(rect);
                        zhaVar.f.g(canvas3);
                    }
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(fhaVar.M);
                    imageReceiver2.i0(rect);
                    imageReceiver2.g(canvas3);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 5:
                if (motionEvent.getActionMasked() == 8) {
                    for (li4 li4Var : ((k08) this.b).c0) {
                        li4Var.a.e();
                    }
                }
                return super.dispatchGenericMotionEvent(motionEvent);
            default:
                return super.dispatchGenericMotionEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                for (li4 li4Var : ((k08) obj).c0) {
                    li4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                e02 e02Var = (e02) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && e02Var.isShowing()) {
                    e02Var.dismiss();
                }
                return super.dispatchKeyEvent(keyEvent);
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((jba) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((jfa) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                jz6 jz6Var = (jz6) obj;
                iz6 iz6Var = jz6Var.V;
                return (iz6Var == null || !iz6Var.t0()) ? super.dispatchTouchEvent(motionEvent) : jz6Var.V.K(motionEvent);
            case 5:
                k08 k08Var = (k08) obj;
                for (li4 li4Var : k08Var.c0) {
                    li4Var.a.e();
                }
                k08Var.e0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                l2b l2bVar = (l2b) obj;
                if (motionEvent.getActionMasked() != 0 || (!l2bVar.h0 && motionEvent.getY() < l2bVar.e0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((xhb) obj).x0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r0.f == false) goto L10;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                un8 un8Var = (un8) obj;
                qn8 qn8Var = un8Var.a;
                if (un8Var.T == null || view != qn8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!un8Var.U) {
                    return drawChild;
                }
                un8Var.T.c(canvas, un8Var.b, qn8Var.getMeasuredWidth(), qn8Var.getMeasuredHeight(), 1.0f, false);
                f17 f17Var = un8Var.N;
                if (f17Var == null || f17Var.N <= 0) {
                    return drawChild;
                }
                qn8Var.e(canvas);
                return drawChild;
            case 25:
                l2b l2bVar = (l2b) obj;
                if (l2bVar.h0) {
                    ku7 ku7Var = l2bVar.H;
                    f = l2bVar.P.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -l2bVar.W, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + l2bVar.a0, l2bVar.e0));
                canvas.translate(f, 0.0f);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restoreToCount(save);
                return drawChild2;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                an.i3(((hx6) obj).u0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((fha) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.H();
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        switch (this.a) {
            case 21:
                break;
            default:
                super.onConfigurationChanged(configuration);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onDetachedFromWindow();
                an.r(((hx6) obj).u0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((fha) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.J();
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                np8 np8Var = (np8) obj;
                Rect rect = np8Var.J0;
                Rect rect2 = np8Var.I0;
                Paint paint = np8Var.K0;
                w4b w4bVar = np8Var.A0;
                Bitmap bitmap = np8Var.F0;
                if (np8Var.E0 != null) {
                    canvas.save();
                    float e = np8Var.z0.e(np8Var.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, w4bVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, jl4.h(1.0f, e, e * 4.0f, 0.25f));
                    float e2 = np8Var.D0.e(np8Var.C0);
                    if (!np8Var.C0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - e2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(np8Var.B0);
                            float max = Math.max(w4bVar.a / bitmap.getWidth(), w4bVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (np8Var.M0 != null) {
                                canvas.rotate(-np8Var.getOrientation());
                                int contentWidth = np8Var.getContentWidth();
                                int contentHeight = np8Var.getContentHeight();
                                if (((np8Var.getOrientation() + np8Var.M0.k) / 90) % 2 == 1) {
                                    contentWidth = np8Var.getContentHeight();
                                    contentHeight = np8Var.getContentWidth();
                                }
                                x07 x07Var = np8Var.M0;
                                float f = x07Var.e;
                                float f2 = x07Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = np8Var.M0.c;
                                canvas.scale(f5, f5);
                                x07 x07Var2 = np8Var.M0;
                                canvas.translate(x07Var2.a * f3, x07Var2.b * f4);
                                canvas.rotate(np8Var.M0.d + r4.k);
                                if (np8Var.M0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(np8Var.getOrientation());
                            }
                            canvas.translate((-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f);
                            rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            canvas.drawBitmap(bitmap, rect2, rect, paint);
                        }
                        canvas.restore();
                    }
                    canvas.restore();
                    break;
                }
                break;
            case 24:
                q1b q1bVar = (q1b) obj;
                Drawable drawable = q1bVar.m1;
                drawable.setBounds(0, q1bVar.o1 - q1bVar.u0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                gmb gmbVar = (gmb) obj;
                ImageReceiver imageReceiver = gmbVar.C0;
                w4b w4bVar2 = gmbVar.A0;
                if (gmbVar.B0 != null) {
                    canvas.save();
                    float e3 = gmbVar.z0.e(gmbVar.y0);
                    canvas.scale(1.0f - (e3 * 2.0f), 1.0f, w4bVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, jl4.h(1.0f, e3, 4.0f * e3, 0.25f));
                    imageReceiver.h0(0.0f, 0.0f, (int) w4bVar2.a, (int) w4bVar2.b);
                    imageReceiver.g(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(oo6.G(((nn8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            case 8:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
            case 9:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(oo6.G(((bp8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 24:
                q1b q1bVar = (q1b) obj;
                if (motionEvent.getAction() != 0 || q1bVar.o1 == 0 || motionEvent.getY() >= q1bVar.o1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                q1bVar.dismiss();
                return true;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        boolean z2;
        Activity activity;
        byte b = this.a;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                vu6 vu6Var = (vu6) obj;
                for (i5b i5bVar : vu6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) i5bVar.getLayoutParams();
                    int M = an.M(16.0f) + getHeight();
                    if (!i5bVar.a() && vu6Var.c.getVisibility() == 0) {
                        M += an.M(230.0f);
                    }
                    i5bVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                jw6 jw6Var = (jw6) obj;
                jw6Var.t0();
                jw6Var.r0();
                jw6Var.n0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                jba jbaVar = (jba) obj;
                ye6 ye6Var = jbaVar.s;
                c5b c5bVar = jbaVar.w;
                Drawable drawable = jbaVar.I;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (jbaVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = jbaVar.L;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = jbaVar.M;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (jbaVar.P) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = an.M(8.0f);
                            ViewGroup viewGroup = jbaVar.H;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(an.M(6.0f));
                                jbaVar.y.setX(Math.min(c5bVar.getWidth() - jbaVar.y.getWidth(), f4 - an.M(10.0f)) - c5bVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - an.M(6.0f));
                                f = 16.0f;
                                jbaVar.y.setX(Math.max(an.M(8.0f), (an.M(4.0f) + f5) - jbaVar.y.getMeasuredWidth()) - c5bVar.getX());
                                z2 = true;
                            }
                            float x = jbaVar.y.getX();
                            jbaVar.K = z2 ? ((x + jbaVar.y.getWidth()) - an.M(6.0f)) - f5 : (x + an.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (jbaVar.J != null ? an.M(21.0f) : 0);
                        float measuredHeight = jbaVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = ye6Var.getMeasuredHeight() - an.M(f);
                        ViewGroup viewGroup2 = jbaVar.H;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - an.M(6.0f));
                            jbaVar.y.setY(((f8 - an.M(4.0f)) - jbaVar.y.getMeasuredHeight()) - c5bVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(an.M(6.0f));
                            jbaVar.y.setY(Math.min((ye6Var.getHeight() - jbaVar.y.getMeasuredHeight()) - an.M(f), M3) - c5bVar.getY());
                        }
                        w66 w66Var = jbaVar.x;
                        w66Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = w66Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        break;
                    }
                }
                break;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                int systemWindowInsetLeft = windowInsets != null ? windowInsets.getSystemWindowInsetLeft() : 0;
                qfa qfaVar = secretMediaViewer.e;
                qfaVar.layout(systemWindowInsetLeft, 0, qfaVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
                if (z) {
                    if (secretMediaViewer.M0 == null) {
                        secretMediaViewer.A0 = 1.0f;
                        secretMediaViewer.y0 = 0.0f;
                        secretMediaViewer.z0 = 0.0f;
                    }
                    secretMediaViewer.o(secretMediaViewer.A0);
                    break;
                }
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                ((jfa) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                fha fhaVar = (fha) obj;
                Context context = fhaVar.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity != null) {
                    View decorView = activity.getWindow().getDecorView();
                    Bitmap bitmap = fhaVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || fhaVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        fhaVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((q1b) obj).A0();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        float top;
        int measuredHeight;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                vu6 vu6Var = (vu6) obj;
                for (i5b i5bVar : vu6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) i5bVar.getLayoutParams();
                    int M = an.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!i5bVar.a() && vu6Var.c.getVisibility() == 0) {
                        M += an.M(230.0f);
                    }
                    i5bVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                k08 k08Var = (k08) obj;
                int R0 = k08Var.R0();
                int i4 = 0;
                while (true) {
                    g08[] g08VarArr = k08Var.b;
                    if (i4 >= g08VarArr.length) {
                        k08Var.m2();
                        a08 a08Var = k08Var.O;
                        if (a08Var != null && a08Var.getLayoutParams().height != an.M(8.0f) + R0) {
                            k08Var.O.getLayoutParams().height = an.M(8.0f) + R0;
                            k08Var.O.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        g08 g08Var = g08VarArr[i4];
                        int M2 = an.M(48.0f) + (i4 == 2 ? k08Var.U0() : k08Var.R0() - an.M(9.0f));
                        f08 f08Var = g08Var.h;
                        if (f08Var != null && f08Var.getPaddingTop() != M2) {
                            f08 f08Var2 = g08Var.h;
                            f08Var2.setPadding(0, M2, 0, f08Var2.getPaddingBottom());
                        }
                        zz7 zz7Var = g08Var.j;
                        if (zz7Var != null) {
                            zz7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                xj8 xj8Var = (xj8) obj;
                FrameLayout frameLayout = xj8Var.P;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) xj8Var.P.getLayoutParams()).topMargin = an.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                w09 w09Var = (w09) obj;
                if (w09Var.L0) {
                    w09Var.s1 = View.MeasureSpec.getSize(i);
                } else {
                    w09Var.s1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                j19 j19Var = (j19) ((zc) obj).d;
                pg4 pg4Var = j19Var.l2;
                if (pg4Var == null) {
                    View view = j19Var.v2;
                    if (view == null) {
                        f = 0.0f;
                        j19Var.k2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = j19Var.v2.getMeasuredHeight();
                    }
                } else {
                    top = pg4Var.getTop();
                    measuredHeight = j19Var.l2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                j19Var.k2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                break;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.i0;
                if (windowInsets != null) {
                    if (an.y) {
                        int i5 = an.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += an.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = an.q.y;
                    if (size2 > i6) {
                        size2 = i6;
                    }
                }
                setMeasuredDimension(size, size2);
                WindowInsets windowInsets2 = secretMediaViewer.i0;
                if (windowInsets2 != null) {
                    size -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                break;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 24:
                q1b q1bVar = (q1b) obj;
                uca ucaVar = q1bVar.k1;
                int size3 = View.MeasureSpec.getSize(i2) - an.m;
                getMeasuredWidth();
                int x = dd9.x(54.0f, jq6.g(), dd9.v(56.0f, an.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = an.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (ucaVar.getPaddingTop() != i3) {
                    q1bVar.p1 = true;
                    ucaVar.setPadding(0, i3, 0, an.M(8.0f));
                    q1bVar.p1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(x, size3), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 18:
                super.onSizeChanged(i, i2, i3, i4);
                jba jbaVar = (jba) this.b;
                rn0.d(jbaVar.h, jbaVar.s);
                ViewGroup viewGroup = jbaVar.H;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                return ((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent);
            case 15:
                ((dpe) obj).a0.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((q1b) obj).L && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        switch (this.a) {
            case 12:
                ((PopupNotificationActivity) getContext()).j(null);
                super.requestDisallowInterceptTouchEvent(z);
                break;
            default:
                super.requestDisallowInterceptTouchEvent(z);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                pn9 pn9Var = (pn9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(pn9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pn9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, pn9Var.f1.getMeasuredWidth(), pn9Var.f1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((q1b) obj).p1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((cnb) obj).Z1) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // android.view.View
    public final void setScaleX(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).o4();
                break;
            case 23:
                super.setScaleX(f);
                ((jta) obj).x0();
                break;
            default:
                super.setScaleX(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.i9;
                ((PhotoViewer) obj).I0();
                break;
            case 26:
                super.setTranslationY(f);
                pbb pbbVar = ((hdb) obj).Y1;
                if (pbbVar != null && pbbVar.getVisibility() == 0) {
                    pbbVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye6(gmb gmbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = gmbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye6(np8 np8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = np8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ye6(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
