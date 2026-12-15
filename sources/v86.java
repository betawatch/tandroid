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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v86 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v86(kua kuaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = kuaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = bm.a;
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
        yd2 yd2Var;
        xt5 xt5Var;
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
                String str = LaunchActivity.D1;
                View view = launchActivity.F0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr = launchActivity.z1;
                    if (iArr == null) {
                        iArr = new int[2];
                        launchActivity.z1 = iArr;
                    }
                    launchActivity.F0.getLocationInWindow(iArr);
                    int[] iArr2 = launchActivity.z1;
                    int i = iArr2[0];
                    int i2 = iArr2[1];
                    getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.z1;
                    int i3 = i - iArr3[0];
                    int i4 = i2 - iArr3[1];
                    canvas3.save();
                    canvas3.translate(i3, i4);
                    launchActivity.F0.getBackground().draw(canvas3);
                    canvas3.restore();
                    break;
                }
                break;
            case 2:
                bq6 bq6Var = (bq6) obj;
                int i5 = gyb.U6;
                int themedColor = bq6Var.getThemedColor(i5);
                int i6 = gyb.X5;
                int themedColor2 = bq6Var.getThemedColor(i6);
                tsc tscVar = bq6Var.c;
                int f3 = hp2.f(tscVar != null ? tscVar.o(bq6Var.w ? 1 : 0) : 1.0f, themedColor, themedColor2);
                int i7 = bq6Var.Q;
                if (i7 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i7, getHeight(), gyb.j0(f3));
                }
                if (bq6Var.R != 0) {
                    canvas.drawRect(getWidth() - bq6Var.R, 0.0f, getWidth(), getHeight(), gyb.j0(f3));
                }
                super.dispatchDraw(canvas);
                bq6Var.e0();
                l55 l55Var = bq6Var.W;
                int themedColor3 = bq6Var.getThemedColor(i5);
                int themedColor4 = bq6Var.getThemedColor(i6);
                tsc tscVar2 = bq6Var.c;
                l55Var.a(hp2.f(tscVar2 != null ? tscVar2.o(bq6Var.w ? 1 : 0) : 1.0f, themedColor3, themedColor4));
                yp6 yp6Var = bq6Var.L;
                if (yp6Var != null) {
                    yp6Var.invalidate();
                    break;
                }
                break;
            case 18:
                m3a m3aVar = (m3a) obj;
                if (m3aVar.r <= 0.0f || m3aVar.e == null) {
                    canvas2 = canvas;
                } else {
                    m3aVar.f.reset();
                    float width = getWidth() / m3aVar.c.getWidth();
                    m3aVar.f.postScale(width, width);
                    m3aVar.d.setLocalMatrix(m3aVar.f);
                    m3aVar.e.setAlpha((int) (m3aVar.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), m3aVar.e);
                }
                super.dispatchDraw(canvas);
                Drawable drawable = m3aVar.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (m3aVar.r * 255.0f));
                    canvas2.save();
                    float f4 = m3aVar.I;
                    float f5 = m3aVar.H;
                    float f6 = m3aVar.r;
                    canvas2.translate((f5 * f6) + f4, (0.0f * f6) + m3aVar.J);
                    float U1 = bm.U1(bm.U1(Math.min(m3aVar.K, m3aVar.L), Math.max(m3aVar.K, m3aVar.L), 0.75f), 1.0f, m3aVar.r);
                    canvas2.scale(U1, U1, ((m3aVar.F.getBounds().width() / 2.0f) * m3aVar.K) + (-m3aVar.I) + m3aVar.F.getBounds().left, ((m3aVar.F.getBounds().height() / 2.0f) * m3aVar.L) + (-m3aVar.J) + m3aVar.F.getBounds().top);
                    rm0 rm0Var = m3aVar.G;
                    if (rm0Var != null) {
                        rm0Var.setAlpha((int) (m3aVar.r * 255.0f));
                        m3aVar.G.draw(canvas2);
                    }
                    m3aVar.F.draw(canvas2);
                    canvas2.restore();
                    break;
                }
                break;
            case 20:
                j7a j7aVar = (j7a) obj;
                if (j7aVar.s > 0.0f && j7aVar.n != null) {
                    j7aVar.r.reset();
                    float width2 = getWidth() / j7aVar.f.getWidth();
                    j7aVar.r.postScale(width2, width2);
                    j7aVar.h.setLocalMatrix(j7aVar.r);
                    j7aVar.n.setAlpha((int) (j7aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), j7aVar.n);
                }
                if (j7aVar.X && (yd2Var = j7aVar.P) != null) {
                    yd2Var.setVisibility(4);
                    j7aVar.X = false;
                }
                super.dispatchDraw(canvas);
                break;
            case 21:
                d9a d9aVar = (d9a) obj;
                ImageReceiver imageReceiver2 = d9aVar.b;
                Rect rect = d9aVar.e;
                paa paaVar = d9aVar.Q;
                x9a x9aVar = d9aVar.a;
                if (d9aVar.n != null && d9aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    d9aVar.r.setAlpha((int) (d9aVar.J * 255.0f));
                    canvas3.drawBitmap(d9aVar.n, 0.0f, 0.0f, d9aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (x9aVar != null) {
                    Drawable drawable2 = x9aVar.F;
                    if (drawable2 != null) {
                        if (d9aVar.y) {
                            f2 = 2.0f;
                            f = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(hp2.f(d9aVar.J, paaVar.o1, paaVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f = 255.0f;
                            f2 = 2.0f;
                            drawable2.setColorFilter(paaVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - d9aVar.J) * f));
                        RectF rectF = bm.P;
                        rectF.set(rect);
                        float f7 = x9aVar.O;
                        float max = (f7 != 0.0f || x9aVar.T > 0.0f) ? (((1.0f - Math.max(x9aVar.T * 0.8f, f7)) * 0.2f) + 0.8f) * 1.0f : 1.0f;
                        Rect rect2 = bm.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f2) * max)), (int) (rectF.centerY() - ((rectF.height() / f2) * max)), (int) (((rectF.width() / f2) * max) + rectF.centerX()), (int) (((rectF.height() / f2) * max) + rectF.centerY()));
                        float f8 = 1.0f - ((1.0f - d9aVar.J) * (1.0f - x9aVar.P));
                        canvas3.save();
                        if (f8 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f8, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f8) * (1.0f - ((x9aVar.Q * f2) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (d9aVar.J * bm.M(45.0f)) + d9aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i8 = x9aVar.Q;
                        if (i8 == 0) {
                            rect2.offset(bm.M(f8 * 8.0f), 0);
                        } else if (i8 == 1) {
                            rect2.offset(bm.M(f8 * 4.0f), 0);
                        } else if (i8 == 6) {
                            rect2.offset(-bm.M(f8 * (-4.0f)), 0);
                        } else if (i8 == 7) {
                            rect2.offset(bm.M(f8 * (-8.0f)), 0);
                        }
                        xt5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - d9aVar.J) * f), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (paaVar.b0.getX() + paaVar.p0.getX() + d9aVar.E), paaVar.b0.getY() + ((int) paaVar.p0.getY()) + d9aVar.F);
                        paaVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        xt5Var = null;
                        if (x9aVar.s && (imageReceiver = x9aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - d9aVar.J);
                            x9aVar.h.j0(rect);
                            x9aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    xt5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(d9aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, xt5Var);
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
                    for (de4 de4Var : ((pt7) this.b).Z) {
                        de4Var.a.e();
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
                for (de4 de4Var : ((pt7) obj).Z) {
                    de4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                qy1 qy1Var = (qy1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && qy1Var.isShowing()) {
                    qy1Var.dismiss();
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
                ((m3a) obj).onBackPressed();
                return true;
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((j7a) obj).dismiss();
                return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        nra[] nraVarArr;
        nra nraVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                zs6 zs6Var = (zs6) obj;
                ys6 ys6Var = zs6Var.S;
                if (ys6Var != null && (nraVar = (nraVarArr = ys6Var.n0)[0]) != null && nraVar.h.getFastScroll() != null && nraVarArr[0].h.getFastScroll().n) {
                    return zs6Var.S.K(motionEvent);
                }
                ys6 ys6Var2 = zs6Var.S;
                if (ys6Var2 == null || !ys6Var2.B(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return true;
            case 5:
                pt7 pt7Var = (pt7) obj;
                for (de4 de4Var : pt7Var.Z) {
                    de4Var.a.e();
                }
                pt7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                kua kuaVar = (kua) obj;
                if (motionEvent.getActionMasked() != 0 || (!kuaVar.e0 && motionEvent.getY() < kuaVar.b0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 27:
                if (((m9b) obj).u0) {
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
                wg8 wg8Var = (wg8) obj;
                sg8 sg8Var = wg8Var.a;
                if (wg8Var.Q == null || view != sg8Var) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if (!wg8Var.R) {
                    return drawChild;
                }
                wg8Var.Q.c(canvas, wg8Var.b, sg8Var.getMeasuredWidth(), sg8Var.getMeasuredHeight(), 1.0f, false);
                wu6 wu6Var = wg8Var.K;
                if (wu6Var == null || wu6Var.N <= 0) {
                    return drawChild;
                }
                sg8Var.e(canvas);
                return drawChild;
            case 25:
                kua kuaVar = (kua) obj;
                if (kuaVar.e0) {
                    zn7 zn7Var = kuaVar.E;
                    f = kuaVar.M.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -kuaVar.T, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + kuaVar.U, kuaVar.b0));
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
                bm.g3(((yq6) obj).r0, 500L);
                break;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((d9a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.I();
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
                bm.r(((yq6) obj).r0);
                break;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((d9a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.K();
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
                oi8 oi8Var = (oi8) obj;
                Rect rect = oi8Var.G0;
                Rect rect2 = oi8Var.F0;
                Paint paint = oi8Var.H0;
                kwa kwaVar = oi8Var.x0;
                Bitmap bitmap = oi8Var.C0;
                if (oi8Var.B0 != null) {
                    canvas.save();
                    float d = oi8Var.w0.d(oi8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, kwaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, jo4.y(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = oi8Var.A0.d(oi8Var.z0);
                    if (!oi8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(r13.getWidth() / 2.0f, r13.getHeight() / 2.0f);
                            canvas.rotate(oi8Var.y0);
                            float max = Math.max(kwaVar.a / bitmap.getWidth(), kwaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (oi8Var.J0 != null) {
                                canvas.rotate(-oi8Var.getOrientation());
                                int contentWidth = oi8Var.getContentWidth();
                                int contentHeight = oi8Var.getContentHeight();
                                if (((oi8Var.getOrientation() + oi8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = oi8Var.getContentHeight();
                                    contentHeight = oi8Var.getContentWidth();
                                }
                                nu6 nu6Var = oi8Var.J0;
                                float f = nu6Var.e;
                                float f2 = nu6Var.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = oi8Var.J0.c;
                                canvas.scale(f5, f5);
                                nu6 nu6Var2 = oi8Var.J0;
                                canvas.translate(nu6Var2.a * f3, nu6Var2.b * f4);
                                canvas.rotate(oi8Var.J0.d + r4.k);
                                if (oi8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(oi8Var.getOrientation());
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
                qta qtaVar = (qta) obj;
                Drawable drawable = qtaVar.j1;
                drawable.setBounds(0, qtaVar.l1 - qtaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            case 28:
                wdb wdbVar = (wdb) obj;
                ImageReceiver imageReceiver = wdbVar.z0;
                kwa kwaVar2 = wdbVar.x0;
                if (wdbVar.y0 != null) {
                    canvas.save();
                    float d3 = wdbVar.w0.d(wdbVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, kwaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, jo4.y(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) kwaVar2.a, (int) kwaVar2.b);
                    imageReceiver.h(canvas, null);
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
                accessibilityNodeInfo.setText(ki6.G(((pg8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                accessibilityNodeInfo.setText(ki6.G(((ci8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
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
                qta qtaVar = (qta) obj;
                if (motionEvent.getAction() != 0 || qtaVar.l1 == 0 || motionEvent.getY() >= qtaVar.l1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                qtaVar.dismiss();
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
                no6 no6Var = (no6) obj;
                for (vwa vwaVar : no6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vwaVar.getLayoutParams();
                    int M = bm.M(16.0f) + getHeight();
                    if (!vwaVar.a() && no6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    vwaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M);
                }
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                bq6 bq6Var = (bq6) obj;
                bq6Var.m0();
                bq6Var.k0();
                bq6Var.g0();
                break;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                m3a m3aVar = (m3a) obj;
                v86 v86Var = m3aVar.s;
                pwa pwaVar = m3aVar.w;
                Drawable drawable = m3aVar.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (m3aVar.y != null) {
                        float f2 = bounds.left;
                        float f3 = m3aVar.I;
                        float f4 = f2 + f3;
                        float f5 = bounds.right + f3;
                        float f6 = bounds.top;
                        float f7 = m3aVar.J;
                        float f8 = f6 + f7;
                        float f9 = bounds.bottom + f7;
                        if (m3aVar.M) {
                            f = 16.0f;
                            z2 = false;
                        } else {
                            float measuredWidth = f5 - r6.getMeasuredWidth();
                            float M2 = bm.M(8.0f);
                            ViewGroup viewGroup = m3aVar.E;
                            if (measuredWidth < M2) {
                                viewGroup.setPivotX(bm.M(6.0f));
                                m3aVar.y.setX(Math.min(pwaVar.getWidth() - m3aVar.y.getWidth(), f4 - bm.M(10.0f)) - pwaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - bm.M(6.0f));
                                f = 16.0f;
                                m3aVar.y.setX(Math.max(bm.M(8.0f), (bm.M(4.0f) + f5) - m3aVar.y.getMeasuredWidth()) - pwaVar.getX());
                                z2 = true;
                            }
                            float x = m3aVar.y.getX();
                            m3aVar.H = z2 ? ((x + m3aVar.y.getWidth()) - bm.M(6.0f)) - f5 : (x + bm.M(10.0f)) - f4;
                        }
                        float M3 = f9 + (m3aVar.G != null ? bm.M(21.0f) : 0);
                        float measuredHeight = m3aVar.y.getMeasuredHeight() + M3;
                        float measuredHeight2 = v86Var.getMeasuredHeight() - bm.M(f);
                        ViewGroup viewGroup2 = m3aVar.E;
                        if (measuredHeight > measuredHeight2) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - bm.M(6.0f));
                            m3aVar.y.setY(((f8 - bm.M(4.0f)) - m3aVar.y.getMeasuredHeight()) - pwaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(bm.M(6.0f));
                            m3aVar.y.setY(Math.min((v86Var.getHeight() - m3aVar.y.getMeasuredHeight()) - bm.M(f), M3) - pwaVar.getY());
                        }
                        v06 v06Var = m3aVar.x;
                        v06Var.O = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v06Var.K;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        break;
                    }
                }
                break;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                int systemWindowInsetLeft = windowInsets != null ? windowInsets.getSystemWindowInsetLeft() : 0;
                p7a p7aVar = secretMediaViewer.e;
                p7aVar.layout(systemWindowInsetLeft, 0, p7aVar.getMeasuredWidth() + systemWindowInsetLeft, secretMediaViewer.e.getMeasuredHeight());
                if (z) {
                    if (secretMediaViewer.J0 == null) {
                        secretMediaViewer.x0 = 1.0f;
                        secretMediaViewer.v0 = 0.0f;
                        secretMediaViewer.w0 = 0.0f;
                    }
                    secretMediaViewer.o(secretMediaViewer.x0);
                    break;
                }
                break;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                ((j7a) obj).d();
                break;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                d9a d9aVar = (d9a) obj;
                Context context = d9aVar.getContext();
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
                    Bitmap bitmap = d9aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || d9aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        d9aVar.f();
                        break;
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((qta) obj).z0();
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
                no6 no6Var = (no6) obj;
                for (vwa vwaVar : no6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vwaVar.getLayoutParams();
                    int M = bm.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!vwaVar.a() && no6Var.c.getVisibility() == 0) {
                        M += bm.M(230.0f);
                    }
                    vwaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
                }
                break;
            case 5:
                pt7 pt7Var = (pt7) obj;
                int N0 = pt7Var.N0();
                int i4 = 0;
                while (true) {
                    lt7[] lt7VarArr = pt7Var.b;
                    if (i4 >= lt7VarArr.length) {
                        pt7Var.f2();
                        ft7 ft7Var = pt7Var.L;
                        if (ft7Var != null && ft7Var.getLayoutParams().height != bm.M(8.0f) + N0) {
                            pt7Var.L.getLayoutParams().height = bm.M(8.0f) + N0;
                            pt7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        break;
                    } else {
                        lt7 lt7Var = lt7VarArr[i4];
                        int M2 = bm.M(48.0f) + (i4 == 2 ? pt7Var.Q0() : pt7Var.N0() - bm.M(9.0f));
                        kt7 kt7Var = lt7Var.g;
                        if (kt7Var != null && kt7Var.getPaddingTop() != M2) {
                            kt7 kt7Var2 = lt7Var.g;
                            kt7Var2.setPadding(0, M2, 0, kt7Var2.getPaddingBottom());
                        }
                        et7 et7Var = lt7Var.i;
                        if (et7Var != null) {
                            et7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    }
                }
                break;
            case 6:
                ad8 ad8Var = (ad8) obj;
                FrameLayout frameLayout = ad8Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) ad8Var.M.getLayoutParams()).topMargin = bm.m;
                }
                super.onMeasure(i, i2);
                break;
            case 13:
                ut8 ut8Var = (ut8) obj;
                if (ut8Var.I0) {
                    ut8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    ut8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                break;
            case 14:
                super.onMeasure(i, i2);
                hu8 hu8Var = (hu8) ((wy0) obj).d;
                gc4 gc4Var = hu8Var.i2;
                if (gc4Var == null) {
                    View view = hu8Var.s2;
                    if (view == null) {
                        f = 0.0f;
                        hu8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
                        break;
                    } else {
                        top = view.getTop();
                        measuredHeight = hu8Var.s2.getMeasuredHeight();
                    }
                } else {
                    top = gc4Var.getTop();
                    measuredHeight = hu8Var.i2.getMeasuredHeight();
                }
                f = (measuredHeight / 2.0f) + top;
                hu8Var.h2.setTranslationY(f - (r9.getMeasuredHeight() / 2.0f));
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).c4();
                break;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (bm.y) {
                        int i5 = bm.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += bm.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = bm.q.y;
                    if (size2 > i6) {
                        size2 = i6;
                    }
                }
                setMeasuredDimension(size, size2);
                WindowInsets windowInsets2 = secretMediaViewer.f0;
                if (windowInsets2 != null) {
                    size -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                break;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 24:
                qta qtaVar = (qta) obj;
                zc9 zc9Var = qtaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - bm.m;
                getMeasuredWidth();
                int x = ss9.x(54.0f, ek6.g(), ss9.v(56.0f, bm.M(56.0f), 1));
                int i7 = size3 / 5;
                if (x < i7 * 3) {
                    i3 = bm.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (x < size3) {
                        i3 -= size3 - x;
                    }
                }
                if (zc9Var.getPaddingTop() != i3) {
                    qtaVar.m1 = true;
                    zc9Var.setPadding(0, i3, 0, bm.M(8.0f));
                    qtaVar.m1 = false;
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
                m3a m3aVar = (m3a) this.b;
                em0.d(m3aVar.h, m3aVar.s);
                ViewGroup viewGroup = m3aVar.E;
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
                ((uuc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                return !((qta) obj).I && super.onTouchEvent(motionEvent);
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
                gg9 gg9Var = (gg9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(gg9Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gg9Var.getMeasuredHeight(), TLObject.FLAG_30));
                    layout(0, 0, gg9Var.c1.getMeasuredWidth(), gg9Var.c1.getMeasuredHeight());
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((qta) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 29:
                if (!((seb) obj).W1) {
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
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).c4();
                break;
            case 23:
                super.setScaleX(f);
                ((cla) obj).q0();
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
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).H0();
                break;
            case 26:
                super.setTranslationY(f);
                e3b e3bVar = ((v4b) obj).V1;
                if (e3bVar != null && e3bVar.getVisibility() == 0) {
                    e3bVar.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v86(wdb wdbVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = wdbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v86(oi8 oi8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = oi8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v86(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
