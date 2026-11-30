// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zc extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(dg4 dg4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = dg4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = hl.M(22.0f);
        int i = xrb.Fi;
        byte b = 0;
        ShapeDrawable b0 = xrb.b0(M, xrb.w0(null, i, false));
        rsb M2 = vsb.M(i);
        imageView.setBackground(b0);
        vsb.j(imageView, b0, M2, null, null);
        addView(imageView, rwe.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        nta ntaVar = new nta(context);
        ntaVar.setTypeface(hl.o());
        ntaVar.setTextSize(1, 20.0f);
        int i2 = xrb.j5;
        vsb.X(ntaVar, i2, null);
        ntaVar.setGravity(1);
        ntaVar.setText(dg4Var.a1(ntaVar));
        ke7 ke7Var = dg4Var.T1;
        if (ke7Var != null && ke7Var.n) {
            b = 26;
        }
        ntaVar.s = b;
        addView(ntaVar, rwe.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(dg4Var.U1.isEmpty() ? xd6.M0(2131750596, null) : xd6.M0(2131750597, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        vsb.X(textView, i2, null);
        addView(textView, rwe.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        vsb.s(imageView2, xrb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new yh3(this, (byte) 12));
        addView(imageView2, rwe.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final pd2 a() {
        return ((pd2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((ha2) this.b).e();
                break;
            default:
                super.addView(view, i, i2);
                break;
        }
    }

    public final void b(ll0 ll0Var, ol0 ol0Var) {
        mz1 mz1Var = (mz1) this.b;
        mz1Var.c(ll0Var, ol0Var);
        mz1Var.setIgnoreFastWay(true);
        mz1Var.setFadeHeightTop(hl.M(48.0f));
        mz1Var.setFadeHeightBottom(hl.M(48.0f));
    }

    public final void c() {
        pd2[] pd2VarArr = (pd2[]) this.b;
        pd2 pd2Var = pd2VarArr[0];
        pd2 pd2Var2 = pd2VarArr[1];
        pd2VarArr[0] = pd2Var2;
        pd2VarArr[1] = pd2Var;
        pd2Var2.n = true;
        pd2Var2.setVisibility(0);
        pd2VarArr[0].setScaleX(0.8f);
        pd2VarArr[0].setScaleY(0.8f);
        pd2VarArr[0].setAlpha(0.0f);
        pd2VarArr[0].setTranslationY(hl.M(20.0f));
        ViewPropertyAnimator translationY = pd2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        v43 v43Var = v43.h;
        tn8.t(translationY, v43Var, 320L);
        pd2 pd2Var3 = pd2VarArr[1];
        pd2Var3.n = false;
        pd2Var3.setVisibility(0);
        pd2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-hl.M(20.0f)).setInterpolator(v43Var).setDuration(320L).withEndAction(new io1(pd2Var3, (byte) 29)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - hl.M(8.0f);
                p61 p61Var = (p61) this.b;
                hn hnVar = p61Var.c;
                int c = measuredWidth - ((int) hnVar.c());
                hn hnVar2 = p61Var.b;
                int c2 = (c + ((int) hnVar2.c())) / 2;
                if (!xd6.a0) {
                    hnVar2.setBounds(0, 0, c2, getHeight());
                    hnVar2.draw(canvas);
                    hnVar.setBounds(hl.M(8.0f) + c2, 0, getWidth(), getHeight());
                    hnVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 25:
                te5 te5Var = (te5) this.b;
                gr3 gr3Var = te5Var.q0;
                j15 j15Var = te5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && gr3Var != null) {
                    te5Var.f0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (j15Var != null && !j15Var.r && j15Var.k(measuredWidth2, measuredHeight)) {
                        gr3Var.b(j15Var.i(measuredWidth2, measuredHeight), -3);
                        j15Var.j();
                    }
                }
                super.dispatchDraw(canvas);
                hl.P(canvas, this, te5Var.getThemedColor(xrb.d6), te5Var.n0, 1.0f);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 16:
                if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                cx2 cx2Var = (cx2) this.b;
                if (cx2Var.n || cx2Var.K) {
                    cx2Var.c();
                    return true;
                }
                cx2Var.b();
                return true;
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                gj1 gj1Var = (gj1) this.b;
                if (motionEvent.getActionMasked() == 0) {
                    gj1Var.x.X0.F0();
                    for (View view : gj1Var.b.getViewPages()) {
                        if (view instanceof ej1) {
                            ((ej1) view).a.F0();
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 9:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 10:
                x42 x42Var = (x42) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= x42Var.x0 && motionEvent.getY() <= x42Var.y0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 10:
                canvas.save();
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                x42 x42Var = (x42) this.b;
                canvas.clipRect(0, 0, measuredWidth, measuredHeight - x42Var.z0);
                boolean drawChild = x42Var.y ? false : super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 5:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 17:
                uv3 uv3Var = (uv3) this.b;
                w2d w2dVar = uv3Var.m1;
                qv3 qv3Var = uv3Var.l1;
                super.onDetachedFromWindow();
                try {
                    if ((!uv3Var.I0() || qv3Var.getVisibility() != 0) && qv3Var.getParent() != null) {
                        removeView(qv3Var);
                        qv3Var.stopLoading();
                        qv3Var.loadUrl("about:blank");
                        qv3Var.destroy();
                    }
                    if (!w2dVar.f() && !uv3Var.I0()) {
                        if (uv3.R1 == uv3Var) {
                            uv3.R1 = null;
                        }
                        w2dVar.b();
                        break;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.onDraw(canvas);
                he1 he1Var = (he1) this.b;
                if (he1Var == null) {
                    he1Var = new he1();
                    this.b = he1Var;
                    he1Var.k = false;
                    he1Var.m = 2.0f;
                }
                he1Var.f = getMeasuredWidth();
                RectF rectF = hl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((he1) this.b).a(hl.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((sk0) this.b).e.a(canvas);
                break;
            case 10:
                x42 x42Var = (x42) this.b;
                Paint paint = x42Var.a0;
                paint.setColor(xrb.v0(xrb.h5, x42Var.a));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - x42Var.z0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                a92 a92Var = (a92) this.b;
                if (a92Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - a92Var.y, getWidth(), getHeight(), a92Var.E);
                    break;
                }
                break;
            case 29:
                super.onDraw(canvas);
                pf8 pf8Var = (pf8) this.b;
                Paint paint2 = pf8Var.r1;
                qy7 qy7Var = pf8Var.k1;
                paint2.setAlpha((int) ((1.0f - pf8Var.t1) * qy7Var.getAlpha() * 102.0f));
                RectF rectF2 = hl.P;
                qy7Var.b(rectF2);
                float translationY = qy7Var.getTranslationY() + pf8Var.S0.getTranslationY() + qy7Var.getTop() + r3.getTop();
                float f = rectF2.left;
                bz7 bz7Var = pf8Var.l1;
                rectF2.set(hl.S1(f, bz7Var.getLeft(), pf8Var.t1), hl.S1(rectF2.top + translationY, bz7Var.getTop() - bz7Var.getTranslationY(), pf8Var.t1), hl.S1(rectF2.right, bz7Var.getRight(), pf8Var.t1), hl.S1(translationY + rectF2.bottom, bz7Var.getBottom() - bz7Var.getTranslationY(), pf8Var.t1));
                float M = hl.M(hl.V1(pf8Var.t1, 32, 16));
                Paint paint3 = pf8Var.s1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * pf8Var.t1));
                canvas.drawRoundRect(rectF2, M, M, paint3);
                paint3.setAlpha(alpha);
                canvas.drawRoundRect(rectF2, M, M, paint2);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((RadioButton) this.b).f);
                accessibilityNodeInfo.setCheckable(true);
                break;
            case 6:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 6:
                super.onInterceptTouchEvent(motionEvent);
                return true;
            case 10:
                x42 x42Var = (x42) this.b;
                if (motionEvent.getActionMasked() != 0 || (motionEvent.getY() >= x42Var.x0 && motionEvent.getY() <= x42Var.y0)) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        char c;
        int i5;
        int i6;
        int left;
        int measuredWidth;
        int measuredWidth2;
        int measuredHeight;
        int M;
        int measuredHeight2;
        int i7;
        int i8;
        char c2 = 2;
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                int i9 = i3 - i;
                if (((id) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i9 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - hl.M(8.0f)) / 2);
                    int i10 = paddingRight - max;
                    if (!xd6.a0) {
                        paddingLeft = i10;
                        i10 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = hl.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i10, paddingTop, i10 + max, hl.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, hl.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i10, M2, i10 + max, hl.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, hl.M(40.0f) + M2);
                        break;
                    }
                } else {
                    View view = null;
                    int i11 = 0;
                    while (i11 < childCount) {
                        View childAt = getChildAt(i11);
                        Integer num = (Integer) childAt.getTag();
                        if (num == null) {
                            c = c2;
                            int measuredWidth3 = childAt.getMeasuredWidth();
                            int measuredHeight3 = childAt.getMeasuredHeight();
                            if (view != null) {
                                i6 = ((view.getMeasuredWidth() - measuredWidth3) / 2) + view.getLeft();
                                i5 = ((view.getMeasuredHeight() - measuredHeight3) / 2) + view.getTop();
                            } else {
                                i5 = 0;
                                i6 = 0;
                            }
                            childAt.layout(i6, i5, measuredWidth3 + i6, measuredHeight3 + i5);
                        } else if (num.intValue() == -1) {
                            if (xd6.a0) {
                                childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                            } else {
                                childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                            }
                            c = c2;
                            view = childAt;
                        } else if (num.intValue() != -2) {
                            c = c2;
                            if (num.intValue() == -4) {
                                View findViewWithTag5 = findViewWithTag(-3);
                                if (xd6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i9 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - hl.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i12 = left - measuredWidth;
                                    childAt.layout(i12, getPaddingTop(), childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft2 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + hl.M(8.0f);
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (xd6.a0) {
                                    childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        } else if (xd6.a0) {
                            int paddingLeft3 = getPaddingLeft();
                            if (view != null) {
                                paddingLeft3 = jl9.v(8.0f, view.getMeasuredWidth(), paddingLeft3);
                            }
                            c = c2;
                            childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                        } else {
                            c = c2;
                            int paddingRight2 = (i9 - getPaddingRight()) - childAt.getMeasuredWidth();
                            if (view != null) {
                                paddingRight2 = tn8.B(8.0f, view.getMeasuredWidth(), paddingRight2);
                            }
                            childAt.layout(paddingRight2, getPaddingTop(), childAt.getMeasuredWidth() + paddingRight2, childAt.getMeasuredHeight() + getPaddingTop());
                        }
                        i11++;
                        c2 = c;
                    }
                    break;
                }
                break;
            case 2:
                int paddingLeft4 = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
                int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
                int min = Math.min(paddingLeft4, paddingTop2) - hl.M(24.0f);
                int min2 = Math.min(hl.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - hl.M(48.0f);
                dc0 dc0Var = (dc0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dc0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = xxe.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - hl.M(48.0f), min2, min);
                vb0 vb0Var = dc0Var.c;
                vb0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int D = tn8.D(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vb0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = hl.M(8.0f) + D;
                layoutParams2.topMargin = hl.M(4.0f) + jl9.v(8.0f, D, b);
                layoutParams2.leftMargin = hl.M(4.0f);
                layoutParams2.rightMargin = hl.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = hl.M(36.0f);
                int i13 = ((i3 - i) - M4) / 2;
                int i14 = ((i4 - i2) - M4) / 2;
                ((sk0) this.b).e.f(i13, i14, i13 + M4, M4 + i14);
                break;
            case 11:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.T;
                ImageView imageView = chatAttachAlertPhotoLayout.s0;
                ShutterButton shutterButton = chatAttachAlertPhotoLayout.l0;
                TextView textView = chatAttachAlertPhotoLayout.r0;
                if (getMeasuredWidth() == hl.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i15 = measuredHeight / 2;
                    measuredHeight2 = hl.M(17.0f) + measuredHeight + i15;
                    i8 = i15 - hl.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - hl.M(13.0f);
                    int i16 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i16 + hl.M(17.0f);
                    M = i16 - hl.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - hl.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - hl.M(12.0f);
                if (getMeasuredWidth() == hl.M(126.0f)) {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), getMeasuredHeight(), (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + getMeasuredHeight());
                } else {
                    textView.layout(measuredWidth2 - (textView.getMeasuredWidth() / 2), measuredHeight4, (textView.getMeasuredWidth() / 2) + measuredWidth2, textView.getMeasuredHeight() + measuredHeight4);
                }
                shutterButton.layout(measuredWidth2 - (shutterButton.getMeasuredWidth() / 2), measuredHeight - (shutterButton.getMeasuredHeight() / 2), (shutterButton.getMeasuredWidth() / 2) + measuredWidth2, (shutterButton.getMeasuredHeight() / 2) + measuredHeight);
                imageView.layout(i7 - (imageView.getMeasuredWidth() / 2), measuredHeight2 - (imageView.getMeasuredHeight() / 2), (imageView.getMeasuredWidth() / 2) + i7, (imageView.getMeasuredHeight() / 2) + measuredHeight2);
                for (int i17 = 0; i17 < 2; i17++) {
                    ImageView imageView2 = imageViewArr[i17];
                    imageView2.layout(M - (imageView2.getMeasuredWidth() / 2), i8 - (imageViewArr[i17].getMeasuredHeight() / 2), (imageViewArr[i17].getMeasuredWidth() / 2) + M, (imageViewArr[i17].getMeasuredHeight() / 2) + i8);
                }
                break;
            case 12:
                super.onLayout(z, i, i2, i3, i4);
                a92 a92Var = (a92) this.b;
                if (a92Var.P && z) {
                    a92Var.i0(a92Var.R.e);
                    break;
                }
                break;
            case 20:
                ra4 ra4Var = (ra4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int h = ra4.h() + ra4Var.e0[intValue];
                        boolean z2 = childAt2 instanceof de0;
                        int[] iArr = ra4Var.f0;
                        if (z2) {
                            childAt2.layout(h, 0, iArr[intValue] + h, ra4Var.d0);
                        } else {
                            int M6 = (h + iArr[intValue]) - hl.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), ra4Var.d0 - hl.M(22.0f), M6, ra4Var.d0 - hl.M(6.0f));
                        }
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                tc5 tc5Var = (tc5) this.b;
                zc zcVar = tc5Var.b;
                int[] iArr2 = tc5Var.I;
                zcVar.getLocationOnScreen(iArr2);
                tc5Var.P = iArr2[0];
                tc5Var.O = iArr2[1] - hl.M(25.0f);
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                te5 te5Var = (te5) this.b;
                te5Var.h0();
                te5Var.i0();
                tr4 tr4Var = te5Var.f;
                e94 e94Var = te5Var.b;
                tr4Var.setTranslationY(e94Var.f);
                te5Var.j0();
                te5Var.e.setTranslationY(hl.M(48.0f) + e94Var.f);
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                do5 do5Var = (do5) this.b;
                TextView textView2 = do5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((do5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (do5Var.c.getMeasuredWidth() / 2);
                    int top = (do5Var.e.getTop() + ((do5Var.b.getMeasuredHeight() - do5Var.c.getMeasuredHeight()) / 2)) - hl.M(16.0f);
                    TextView textView3 = do5Var.c;
                    textView3.layout(measuredWidth4, top, textView3.getMeasuredWidth() + measuredWidth4, do5Var.c.getMeasuredHeight() + top);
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
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int childCount = getChildCount();
                if (!((id) this.b).L0) {
                    int i3 = 0;
                    while (r4 < childCount) {
                        View childAt = getChildAt(r4);
                        if ((childAt instanceof TextView) && childAt.getTag() != null) {
                            i3 = childAt.getMeasuredWidth() + i3;
                        }
                        r4++;
                    }
                    if (i3 > measuredWidth) {
                        View findViewWithTag = findViewWithTag(-2);
                        View findViewWithTag2 = findViewWithTag(-4);
                        View findViewWithTag3 = findViewWithTag(-3);
                        if (findViewWithTag != null && findViewWithTag3 != null) {
                            if (findViewWithTag.getMeasuredWidth() >= findViewWithTag3.getMeasuredWidth()) {
                                findViewWithTag.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredWidth() - (i3 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            } else {
                                findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i3 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            }
                        } else if (findViewWithTag2 != null && findViewWithTag3 != null) {
                            if (findViewWithTag2.getMeasuredWidth() >= findViewWithTag3.getMeasuredWidth()) {
                                findViewWithTag2.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredWidth() - (i3 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag2.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            } else {
                                findViewWithTag3.measure(View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredWidth() - (i3 - measuredWidth), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(findViewWithTag3.getMeasuredHeight(), TLObject.FLAG_30));
                                break;
                            }
                        }
                    }
                } else {
                    int max = Math.max(0, (measuredWidth - hl.M(8.0f)) / 2);
                    while (r4 < childCount) {
                        View childAt2 = getChildAt(r4);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(40.0f), TLObject.FLAG_30));
                        }
                        r4++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= hl.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M((((uv3) this.b).D1 ? 22 : 0) + 84) + ((int) Math.min(r11.B1 / (r11.A1 / size), hl.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                a34 a34Var = ((a24) this.b).G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) a34Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - a34Var.getY()) : hl.M(120.0f)) - a34Var.c1, TLObject.FLAG_30));
                break;
            case 19:
                a34 a34Var2 = ((v24) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (tn8.D(8.0f, a34Var2.E0.getMeasuredHeight() - a34Var2.c1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                ra4 ra4Var = (ra4) this.b;
                int h = ra4.h() + hl.M(xd6.a0 ? 60.0f : 14.0f);
                int i4 = 0;
                while (true) {
                    int[] iArr = ra4Var.f0;
                    if (i4 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof de0;
                                int[] iArr2 = ra4Var.f0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ra4Var.d0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(h, ra4Var.d0);
                        break;
                    } else {
                        h += iArr[i4] + (i4 > 0 ? hl.M(4.0f) : 0);
                        i4++;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(171.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(156.0f), TLObject.FLAG_30));
                break;
            case 23:
                super.onMeasure(i, i2);
                ((kz4) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 25:
                te5 te5Var = (te5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (hl.P1() || size3 > size2) {
                    te5Var.d0 = hl.M(144.0f);
                } else {
                    te5Var.d0 = hl.M(56.0f);
                }
                aVar = ((e) te5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) te5Var.s.getLayoutParams();
                aVar2 = ((e) te5Var).actionBar;
                marginLayoutParams.topMargin = hl.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) te5Var.e.getLayoutParams();
                aVar3 = ((e) te5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) te5Var.f.getLayoutParams();
                aVar4 = ((e) te5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) te5Var.h.getLayoutParams();
                aVar5 = ((e) te5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                te5Var.h.getLayoutParams().height = te5Var.d0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) te5Var.d.getLayoutParams();
                aVar6 = ((e) te5Var).actionBar;
                marginLayoutParams5.height = hl.M(53.0f) + aVar6.getMeasuredHeight() + te5Var.d0;
                te5Var.k0();
                super.onMeasure(i, i2);
                break;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                ((ku5) this.b).x = (hl.P1() || View.MeasureSpec.getSize(i2) > size4) ? hl.M(144.0f) : hl.M(78.0f);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 16:
                super.onSizeChanged(i, i2, i3, i4);
                cx2 cx2Var = (cx2) this.b;
                uk0.c(cx2Var.s, cx2Var.y);
                cx2Var.t.d();
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 29:
                if (motionEvent.getActionMasked() == 0) {
                    pf8 pf8Var = (pf8) this.b;
                    if (pf8Var.u1) {
                        pf8Var.B0(false);
                        return true;
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 9:
                super.onViewAdded(view);
                bringChildToFront((mz1) this.b);
                break;
            default:
                super.onViewAdded(view);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 5:
                super.setTranslationY(f);
                nx0 nx0Var = (nx0) this.b;
                FrameLayout frameLayout = nx0Var.F;
                if (frameLayout != null) {
                    frameLayout.setTranslationY((-(nx0Var.c.getHeight() - nx0Var.b.getY())) + nx0Var.t0);
                }
                nx0Var.e0(f);
                break;
            case 6:
            default:
                super.setTranslationY(f);
                break;
            case 7:
                super.setTranslationY(f);
                ((yf1) this.b).Y.invalidate();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 24:
                super.setVisibility(i);
                ((tc5) this.b).d.setVisibility(i);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 6:
                p61 p61Var = (p61) this.b;
                return drawable == p61Var.c || drawable == p61Var.b || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zc(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(Context context) {
        super(context);
        this.a = (byte) 9;
        mz1 mz1Var = new mz1(context);
        this.b = mz1Var;
        addView(mz1Var, rwe.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(Context context, trb trbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new pd2[2];
        int i = 0;
        while (true) {
            pd2[] pd2VarArr = (pd2[]) this.b;
            if (i < pd2VarArr.length) {
                pd2VarArr[i] = new pd2(context, trbVar);
                addView(((pd2[]) this.b)[i], rwe.e(-1, -1, lq7.D1));
                i++;
            } else {
                pd2VarArr[0].setVisibility(0);
                ((pd2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(Context context, String str, j63 j63Var) {
        super(context);
        this.a = (byte) 26;
        int M = hl.M(12.0f);
        int i = xrb.j5;
        Drawable b0 = xrb.b0(M, xrb.p1(0.06f, xrb.v0(i, j63Var)));
        rsb K = vsb.K(0.06f, i);
        setBackground(b0);
        vsb.j(this, b0, K, null, j63Var);
        LinearLayout i2 = jl9.i(context, 1);
        addView(i2, rwe.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        in inVar = new in(context, false, true, true);
        this.b = inVar;
        inVar.b(0.6f, 450L, v43.h);
        inVar.setTextSize(hl.M(17.0f));
        vsb.U(inVar, i, j63Var);
        inVar.setScaleProperty(0.7f);
        inVar.setGravity(17);
        inVar.setTypeface(hl.o());
        inVar.setAllowCancel(true);
        i2.addView(inVar, rwe.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        vsb.X(textView, i, j63Var);
        textView.setGravity(17);
        i2.addView(textView, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(a92 a92Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = a92Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(pf8 pf8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = pf8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zc(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
