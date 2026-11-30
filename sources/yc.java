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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yc extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(xf4 xf4Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.b = xf4Var;
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(22.0f);
        int i = pqb.Fi;
        byte b = 0;
        ShapeDrawable b0 = pqb.b0(M, pqb.w0(null, i, false));
        jrb M2 = nrb.M(i);
        imageView.setBackground(b0);
        nrb.j(imageView, b0, M2, null, null);
        addView(imageView, que.d(54, 44.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        fsa fsaVar = new fsa(context);
        fsaVar.setTypeface(gl.o());
        fsaVar.setTextSize(1, 20.0f);
        int i2 = pqb.j5;
        nrb.X(fsaVar, i2, null);
        fsaVar.setGravity(1);
        fsaVar.setText(xf4Var.a1(fsaVar));
        id7 id7Var = xf4Var.T1;
        if (id7Var != null && id7Var.n) {
            b = 26;
        }
        fsaVar.s = b;
        addView(fsaVar, que.d(-2, -2.0f, 49, 20.0f, 84.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setText(xf4Var.U1.isEmpty() ? sc6.M0(2131750596, null) : sc6.M0(2131750597, null));
        textView.setLines(2);
        textView.setGravity(1);
        textView.setTextSize(1, 14.0f);
        nrb.X(textView, i2, null);
        addView(textView, que.d(-2, -2.0f, 49, 30.0f, 117.0f, 30.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_close);
        nrb.s(imageView2, pqb.C6, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setOnClickListener(new vh3(this, (byte) 12));
        addView(imageView2, que.d(48, 48.0f, 53, 0.0f, -4.0f, 2.0f, 0.0f));
    }

    public final od2 a() {
        return ((od2[]) this.b)[0];
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        switch (this.a) {
            case 13:
                super.addView(view, i, i2);
                ((ga2) this.b).e();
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
        mz1Var.setFadeHeightTop(gl.M(48.0f));
        mz1Var.setFadeHeightBottom(gl.M(48.0f));
    }

    public final void c() {
        od2[] od2VarArr = (od2[]) this.b;
        od2 od2Var = od2VarArr[0];
        od2 od2Var2 = od2VarArr[1];
        od2VarArr[0] = od2Var2;
        od2VarArr[1] = od2Var;
        od2Var2.n = true;
        od2Var2.setVisibility(0);
        od2VarArr[0].setScaleX(0.8f);
        od2VarArr[0].setScaleY(0.8f);
        od2VarArr[0].setAlpha(0.0f);
        od2VarArr[0].setTranslationY(gl.M(20.0f));
        ViewPropertyAnimator translationY = od2VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        t43 t43Var = t43.h;
        km8.t(translationY, t43Var, 320L);
        od2 od2Var3 = od2VarArr[1];
        od2Var3.n = false;
        od2Var3.setVisibility(0);
        od2VarArr[1].animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-gl.M(20.0f)).setInterpolator(t43Var).setDuration(320L).withEndAction(new io1(od2Var3, (byte) 29)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                int measuredWidth = getMeasuredWidth() - gl.M(8.0f);
                p61 p61Var = (p61) this.b;
                gn gnVar = p61Var.c;
                int c = measuredWidth - ((int) gnVar.c());
                gn gnVar2 = p61Var.b;
                int c2 = (c + ((int) gnVar2.c())) / 2;
                if (!sc6.a0) {
                    gnVar2.setBounds(0, 0, c2, getHeight());
                    gnVar2.draw(canvas);
                    gnVar.setBounds(gl.M(8.0f) + c2, 0, getWidth(), getHeight());
                    gnVar.draw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
            case 25:
                pd5 pd5Var = (pd5) this.b;
                dr3 dr3Var = pd5Var.q0;
                o05 o05Var = pd5Var.r0;
                if (Build.VERSION.SDK_INT >= 31 && dr3Var != null) {
                    pd5Var.e0();
                    int measuredWidth2 = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    if (o05Var != null && !o05Var.r && o05Var.k(measuredWidth2, measuredHeight)) {
                        dr3Var.b(o05Var.i(measuredWidth2, measuredHeight), -3);
                        o05Var.j();
                    }
                }
                super.dispatchDraw(canvas);
                gl.P(canvas, this, pd5Var.getThemedColor(pqb.d6), pd5Var.n0, 1.0f);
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
                ax2 ax2Var = (ax2) this.b;
                if (ax2Var.n || ax2Var.K) {
                    ax2Var.c();
                    return true;
                }
                ax2Var.b();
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
                rv3 rv3Var = (rv3) this.b;
                e1d e1dVar = rv3Var.m1;
                nv3 nv3Var = rv3Var.l1;
                super.onDetachedFromWindow();
                try {
                    if ((!rv3Var.I0() || nv3Var.getVisibility() != 0) && nv3Var.getParent() != null) {
                        removeView(nv3Var);
                        nv3Var.stopLoading();
                        nv3Var.loadUrl("about:blank");
                        nv3Var.destroy();
                    }
                    if (!e1dVar.f() && !rv3Var.I0()) {
                        if (rv3.R1 == rv3Var) {
                            rv3.R1 = null;
                        }
                        e1dVar.b();
                        break;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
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
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((he1) this.b).a(gl.M(4.0f), canvas, rectF, null);
                invalidate();
                break;
            case 4:
                ((sk0) this.b).e.a(canvas);
                break;
            case 10:
                x42 x42Var = (x42) this.b;
                Paint paint = x42Var.a0;
                paint.setColor(pqb.v0(pqb.h5, x42Var.a));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - x42Var.z0, paint);
                break;
            case 12:
                super.onDraw(canvas);
                z82 z82Var = (z82) this.b;
                if (z82Var.y > 0) {
                    canvas.drawRect(0.0f, getHeight() - z82Var.y, getWidth(), getHeight(), z82Var.E);
                    break;
                }
                break;
            case 29:
                super.onDraw(canvas);
                he8 he8Var = (he8) this.b;
                Paint paint2 = he8Var.l1;
                jx7 jx7Var = he8Var.e1;
                paint2.setAlpha((int) ((1.0f - he8Var.n1) * jx7Var.getAlpha() * 102.0f));
                RectF rectF2 = gl.P;
                jx7Var.b(rectF2);
                float translationY = jx7Var.getTranslationY() + he8Var.M0.getTranslationY() + jx7Var.getTop() + r3.getTop();
                float f = rectF2.left;
                ux7 ux7Var = he8Var.f1;
                rectF2.set(gl.S1(f, ux7Var.getLeft(), he8Var.n1), gl.S1(rectF2.top + translationY, ux7Var.getTop() - ux7Var.getTranslationY(), he8Var.n1), gl.S1(rectF2.right, ux7Var.getRight(), he8Var.n1), gl.S1(translationY + rectF2.bottom, ux7Var.getBottom() - ux7Var.getTranslationY(), he8Var.n1));
                float M = gl.M(gl.V1(he8Var.n1, 32, 16));
                Paint paint3 = he8Var.m1;
                int alpha = paint3.getAlpha();
                paint3.setAlpha((int) (alpha * he8Var.n1));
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
                if (((hd) this.b).L0) {
                    View findViewWithTag = findViewWithTag(-3);
                    View findViewWithTag2 = findViewWithTag(-4);
                    View findViewWithTag3 = findViewWithTag(-2);
                    View findViewWithTag4 = findViewWithTag(-1);
                    int paddingLeft = getPaddingLeft();
                    int paddingRight = i9 - getPaddingRight();
                    int max = Math.max(0, ((paddingRight - paddingLeft) - gl.M(8.0f)) / 2);
                    int i10 = paddingRight - max;
                    if (!sc6.a0) {
                        paddingLeft = i10;
                        i10 = paddingLeft;
                    }
                    int paddingTop = getPaddingTop();
                    int M2 = gl.M(44.0f) + paddingTop;
                    if (findViewWithTag != null) {
                        findViewWithTag.layout(i10, paddingTop, i10 + max, gl.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag2 != null) {
                        findViewWithTag2.layout(paddingLeft, paddingTop, paddingLeft + max, gl.M(40.0f) + paddingTop);
                    }
                    if (findViewWithTag3 != null) {
                        findViewWithTag3.layout(i10, M2, i10 + max, gl.M(40.0f) + M2);
                    }
                    if (findViewWithTag4 != null) {
                        findViewWithTag4.layout(paddingLeft, M2, max + paddingLeft, gl.M(40.0f) + M2);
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
                            if (sc6.a0) {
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
                                if (sc6.a0) {
                                    if (findViewWithTag5 == null) {
                                        left = i9 - getPaddingRight();
                                        measuredWidth = childAt.getMeasuredWidth();
                                    } else {
                                        left = findViewWithTag5.getLeft() - gl.M(8.0f);
                                        measuredWidth = childAt.getMeasuredWidth();
                                    }
                                    int i12 = left - measuredWidth;
                                    childAt.layout(i12, getPaddingTop(), childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    int paddingLeft2 = findViewWithTag5 == null ? getPaddingLeft() : findViewWithTag5.getRight() + gl.M(8.0f);
                                    childAt.layout(paddingLeft2, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft2, childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            } else if (num.intValue() == -3) {
                                if (sc6.a0) {
                                    childAt.layout((i9 - getPaddingRight()) - childAt.getMeasuredWidth(), getPaddingTop(), i9 - getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop());
                                } else {
                                    childAt.layout(getPaddingLeft(), getPaddingTop(), childAt.getMeasuredWidth() + getPaddingLeft(), childAt.getMeasuredHeight() + getPaddingTop());
                                }
                            }
                        } else if (sc6.a0) {
                            int paddingLeft3 = getPaddingLeft();
                            if (view != null) {
                                paddingLeft3 = ck9.w(8.0f, view.getMeasuredWidth(), paddingLeft3);
                            }
                            c = c2;
                            childAt.layout(paddingLeft3, getPaddingTop(), childAt.getMeasuredWidth() + paddingLeft3, childAt.getMeasuredHeight() + getPaddingTop());
                        } else {
                            c = c2;
                            int paddingRight2 = (i9 - getPaddingRight()) - childAt.getMeasuredWidth();
                            if (view != null) {
                                paddingRight2 = km8.B(8.0f, view.getMeasuredWidth(), paddingRight2);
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
                int min = Math.min(paddingLeft4, paddingTop2) - gl.M(24.0f);
                int min2 = Math.min(gl.M(60.0f), min);
                int M3 = (paddingTop2 - min2) - gl.M(48.0f);
                dc0 dc0Var = (dc0) this.b;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dc0Var.d;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft4, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_31));
                int b = bwe.b((paddingTop2 - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight()) - gl.M(48.0f), min2, min);
                vb0 vb0Var = dc0Var.c;
                vb0Var.measure(View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(b, TLObject.FLAG_30));
                int D = km8.D(48.0f, (paddingTop2 - b) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight(), 2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vb0Var.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
                layoutParams.topMargin = gl.M(8.0f) + D;
                layoutParams2.topMargin = gl.M(4.0f) + ck9.w(8.0f, D, b);
                layoutParams2.leftMargin = gl.M(4.0f);
                layoutParams2.rightMargin = gl.M(4.0f);
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                int M4 = gl.M(36.0f);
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
                if (getMeasuredWidth() == gl.M(126.0f)) {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = getMeasuredHeight() / 2;
                    i7 = getMeasuredWidth() / 2;
                    int i15 = measuredHeight / 2;
                    measuredHeight2 = gl.M(17.0f) + measuredHeight + i15;
                    i8 = i15 - gl.M(17.0f);
                    M = i7;
                } else {
                    measuredWidth2 = getMeasuredWidth() / 2;
                    measuredHeight = (getMeasuredHeight() / 2) - gl.M(13.0f);
                    int i16 = measuredWidth2 / 2;
                    int M5 = measuredWidth2 + i16 + gl.M(17.0f);
                    M = i16 - gl.M(17.0f);
                    measuredHeight2 = (getMeasuredHeight() / 2) - gl.M(13.0f);
                    i7 = M5;
                    i8 = measuredHeight2;
                }
                int measuredHeight4 = (getMeasuredHeight() - textView.getMeasuredHeight()) - gl.M(12.0f);
                if (getMeasuredWidth() == gl.M(126.0f)) {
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
                z82 z82Var = (z82) this.b;
                if (z82Var.P && z) {
                    z82Var.h0(z82Var.R.e);
                    break;
                }
                break;
            case 20:
                la4 la4Var = (la4) this.b;
                for (int i18 = 0; i18 < getChildCount(); i18++) {
                    View childAt2 = getChildAt(i18);
                    if (childAt2.getVisibility() != 8) {
                        int intValue = ((Integer) childAt2.getTag()).intValue();
                        int h = la4.h() + la4Var.e0[intValue];
                        boolean z2 = childAt2 instanceof de0;
                        int[] iArr = la4Var.f0;
                        if (z2) {
                            childAt2.layout(h, 0, iArr[intValue] + h, la4Var.d0);
                        } else {
                            int M6 = (h + iArr[intValue]) - gl.M(6.0f);
                            childAt2.layout(M6 - childAt2.getMeasuredWidth(), la4Var.d0 - gl.M(22.0f), M6, la4Var.d0 - gl.M(6.0f));
                        }
                    }
                }
                break;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                pb5 pb5Var = (pb5) this.b;
                yc ycVar = pb5Var.b;
                int[] iArr2 = pb5Var.I;
                ycVar.getLocationOnScreen(iArr2);
                pb5Var.P = iArr2[0];
                pb5Var.O = iArr2[1] - gl.M(25.0f);
                break;
            case 25:
                super.onLayout(z, i, i2, i3, i4);
                pd5 pd5Var = (pd5) this.b;
                pd5Var.g0();
                pd5Var.h0();
                or4 or4Var = pd5Var.f;
                c94 c94Var = pd5Var.b;
                or4Var.setTranslationY(c94Var.f);
                pd5Var.i0();
                pd5Var.e.setTranslationY(gl.M(48.0f) + c94Var.f);
                break;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                zm5 zm5Var = (zm5) this.b;
                TextView textView2 = zm5Var.b;
                if (textView2 != null) {
                    int measuredWidth4 = ((zm5Var.b.getMeasuredWidth() / 2) + textView2.getLeft()) - (zm5Var.c.getMeasuredWidth() / 2);
                    int top = (zm5Var.e.getTop() + ((zm5Var.b.getMeasuredHeight() - zm5Var.c.getMeasuredHeight()) / 2)) - gl.M(16.0f);
                    TextView textView3 = zm5Var.c;
                    textView3.layout(measuredWidth4, top, textView3.getMeasuredWidth() + measuredWidth4, zm5Var.c.getMeasuredHeight() + top);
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
                if (!((hd) this.b).L0) {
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
                    int max = Math.max(0, (measuredWidth - gl.M(8.0f)) / 2);
                    while (r4 < childCount) {
                        View childAt2 = getChildAt(r4);
                        if (childAt2.getTag() != null) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), TLObject.FLAG_30));
                        }
                        r4++;
                    }
                    break;
                }
                break;
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 3:
                if (View.MeasureSpec.getSize(i) <= gl.M(260.0f)) {
                    super.onMeasure(i, i2);
                    break;
                } else {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(320.0f), TLObject.FLAG_30), i2);
                    break;
                }
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M((((rv3) this.b).D1 ? 22 : 0) + 84) + ((int) Math.min(r11.B1 / (r11.A1 / size), gl.q.y / 2)) + 1, TLObject.FLAG_30));
                break;
            case 18:
                x24 x24Var = ((x14) this.b).G;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((View) x24Var.getParent()) != null ? (int) (r11.getMeasuredHeight() - x24Var.getY()) : gl.M(120.0f)) - x24Var.c1, TLObject.FLAG_30));
                break;
            case 19:
                x24 x24Var2 = ((s24) this.b).R;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (km8.D(8.0f, x24Var2.E0.getMeasuredHeight() - x24Var2.c1, 3) * 1.7f), TLObject.FLAG_30));
                break;
            case 20:
                la4 la4Var = (la4) this.b;
                int h = la4.h() + gl.M(sc6.a0 ? 60.0f : 14.0f);
                int i4 = 0;
                while (true) {
                    int[] iArr = la4Var.f0;
                    if (i4 >= iArr.length) {
                        while (r4 < getChildCount()) {
                            View childAt3 = getChildAt(r4);
                            if (childAt3.getVisibility() != 8) {
                                int intValue = ((Integer) childAt3.getTag()).intValue();
                                boolean z = childAt3 instanceof de0;
                                int[] iArr2 = la4Var.f0;
                                if (z) {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(la4Var.d0, TLObject.FLAG_30));
                                } else {
                                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iArr2[intValue], TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), TLObject.FLAG_30));
                                }
                            }
                            r4++;
                        }
                        setMeasuredDimension(h, la4Var.d0);
                        break;
                    } else {
                        h += iArr[i4] + (i4 > 0 ? gl.M(4.0f) : 0);
                        i4++;
                    }
                }
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(171.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(156.0f), TLObject.FLAG_30));
                break;
            case 23:
                super.onMeasure(i, i2);
                ((py4) this.b).L.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                break;
            case 25:
                pd5 pd5Var = (pd5) this.b;
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                if (gl.P1() || size3 > size2) {
                    pd5Var.d0 = gl.M(144.0f);
                } else {
                    pd5Var.d0 = gl.M(56.0f);
                }
                aVar = ((e) pd5Var).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pd5Var.s.getLayoutParams();
                aVar2 = ((e) pd5Var).actionBar;
                marginLayoutParams.topMargin = gl.M(48.0f) + aVar2.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) pd5Var.e.getLayoutParams();
                aVar3 = ((e) pd5Var).actionBar;
                marginLayoutParams2.topMargin = aVar3.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) pd5Var.f.getLayoutParams();
                aVar4 = ((e) pd5Var).actionBar;
                marginLayoutParams3.topMargin = aVar4.getMeasuredHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) pd5Var.h.getLayoutParams();
                aVar5 = ((e) pd5Var).actionBar;
                marginLayoutParams4.topMargin = aVar5.getMeasuredHeight();
                pd5Var.h.getLayoutParams().height = pd5Var.d0;
                ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) pd5Var.d.getLayoutParams();
                aVar6 = ((e) pd5Var).actionBar;
                marginLayoutParams5.height = gl.M(53.0f) + aVar6.getMeasuredHeight() + pd5Var.d0;
                pd5Var.j0();
                super.onMeasure(i, i2);
                break;
            case 28:
                int size4 = View.MeasureSpec.getSize(i);
                ((ht5) this.b).x = (gl.P1() || View.MeasureSpec.getSize(i2) > size4) ? gl.M(144.0f) : gl.M(78.0f);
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
                ax2 ax2Var = (ax2) this.b;
                uk0.c(ax2Var.s, ax2Var.y);
                ax2Var.t.d();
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
                    he8 he8Var = (he8) this.b;
                    if (he8Var.o1) {
                        he8Var.B0(false);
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
                nx0Var.d0(f);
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
                ((pb5) this.b).d.setVisibility(i);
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
    public /* synthetic */ yc(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(Context context) {
        super(context);
        this.a = (byte) 9;
        mz1 mz1Var = new mz1(context);
        this.b = mz1Var;
        addView(mz1Var, que.g());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(Context context, kqb kqbVar) {
        super(context);
        this.a = (byte) 14;
        this.b = new od2[2];
        int i = 0;
        while (true) {
            od2[] od2VarArr = (od2[]) this.b;
            if (i < od2VarArr.length) {
                od2VarArr[i] = new od2(context, kqbVar);
                addView(((od2[]) this.b)[i], que.e(-1, -1, ep7.D1));
                i++;
            } else {
                od2VarArr[0].setVisibility(0);
                ((od2[]) this.b)[1].setVisibility(8);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(Context context, String str, g63 g63Var) {
        super(context);
        this.a = (byte) 26;
        int M = gl.M(12.0f);
        int i = pqb.j5;
        Drawable b0 = pqb.b0(M, pqb.p1(0.06f, pqb.v0(i, g63Var)));
        jrb K = nrb.K(0.06f, i);
        setBackground(b0);
        nrb.j(this, b0, K, null, g63Var);
        LinearLayout j = ck9.j(context, 1);
        addView(j, que.d(-1, -2.0f, 17, 6.0f, 0.0f, 6.0f, 0.0f));
        hn hnVar = new hn(context, false, true, true);
        this.b = hnVar;
        hnVar.b(0.6f, 450L, t43.h);
        hnVar.setTextSize(gl.M(17.0f));
        nrb.U(hnVar, i, g63Var);
        hnVar.setScaleProperty(0.7f);
        hnVar.setGravity(17);
        hnVar.setTypeface(gl.o());
        hnVar.setAllowCancel(true);
        j.addView(hnVar, que.k(0.0f, 0.0f, 0.0f, 1.66f, -1, 20));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        nrb.X(textView, i, g63Var);
        textView.setGravity(17);
        j.addView(textView, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(z82 z82Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.b = z82Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(he8 he8Var, Context context) {
        super(context);
        this.a = (byte) 29;
        this.b = he8Var;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yc(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
