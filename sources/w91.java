// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w91 extends gla {
    public final /* synthetic */ byte a0;
    public Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w91(byte b, Context context, Object obj) {
        super(context, null);
        this.a0 = b;
        this.b0 = obj;
    }

    @Override // gla
    public final boolean H() {
        switch (this.a0) {
            case 3:
            case 9:
                return false;
            default:
                return super.H();
        }
    }

    @Override // gla
    public final boolean I() {
        switch (this.a0) {
            case 9:
                return false;
            default:
                return super.I();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        switch (this.a0) {
            case 2:
                if (view instanceof d24) {
                    ViewGroup.LayoutParams layoutParams = ((d24) view).getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    }
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 87;
                    }
                    view.setLayoutParams(layoutParams);
                }
                super.addView(view);
                break;
            default:
                super.addView(view);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        n15 n15Var;
        switch (this.a0) {
            case 4:
                super.dispatchDraw(canvas);
                break;
            case 8:
                xaa xaaVar = (xaa) this.b0;
                xaaVar.x0();
                super.dispatchDraw(canvas);
                n15Var = ((e) xaaVar).glassEngine;
                n15Var.g();
                if (!xaaVar.R) {
                    pm.P(canvas, this, xaaVar.getThemedColor(eve.X5), xaaVar.g0, 1.0f);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a0) {
            case 6:
                if (motionEvent.getY() < ((f67) this.b0).a0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // gla
    public final Drawable getNewDrawable() {
        switch (this.a0) {
            case 3:
                if (!yda.B0) {
                    break;
                } else {
                    int v0 = eve.v0(null, eve.oa, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.b0;
                    if (colorDrawable == null || colorDrawable.getColor() != v0) {
                        this.b0 = new ColorDrawable(v0);
                    }
                    break;
                }
            case 6:
                Drawable m = ((f67) this.b0).g0.J.m();
                if (m == null) {
                    break;
                }
                break;
        }
        return super.getNewDrawable();
    }

    @Override // gla
    public final boolean getNewDrawableMotion() {
        switch (this.a0) {
            case 3:
                return !yda.B0 && super.getNewDrawableMotion();
            default:
                return super.getNewDrawableMotion();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024b  */
    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        cg4 cg4Var;
        int i13;
        int i14;
        int i15;
        int i16;
        wr5 wr5Var;
        int i17 = 16;
        int i18 = 5;
        int i19 = -1;
        int i20 = 8;
        int i21 = 1;
        int i22 = 0;
        switch (this.a0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((fa1) this.b0).h0();
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ContactsActivity contactsActivity = (ContactsActivity) this.b0;
                contactsActivity.i0();
                zja zjaVar = contactsActivity.n;
                if (zjaVar != null) {
                    vt2 vt2Var = contactsActivity.b;
                    zjaVar.Z((vt2Var == null || vt2Var.M) ? false : true, true);
                }
                contactsActivity.j0();
                break;
            case 2:
                int childCount = getChildCount();
                int J = J();
                int paddingLeft = getPaddingLeft();
                int paddingRight = (i3 - i) - getPaddingRight();
                int paddingTop = getPaddingTop();
                int i23 = i4 - i2;
                int paddingBottom = i23 - getPaddingBottom();
                int i24 = 0;
                while (i24 < childCount) {
                    View childAt = getChildAt(i24);
                    if (childAt.getVisibility() != i20) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i25 = layoutParams.gravity;
                        if (i25 == -1) {
                            i25 = 51;
                        }
                        int absoluteGravity = Gravity.getAbsoluteGravity(i25, getLayoutDirection());
                        int i26 = i25 & jq7.w1;
                        int i27 = absoluteGravity & 7;
                        if (i27 == i21) {
                            i6 = (((paddingRight - paddingLeft) - measuredWidth) / 2) + paddingLeft + layoutParams.leftMargin;
                            i7 = layoutParams.rightMargin;
                        } else if (i27 != 5) {
                            i8 = layoutParams.leftMargin + paddingLeft;
                            if (i26 == i17) {
                                if (i26 == 48) {
                                    i13 = layoutParams.topMargin;
                                } else if (i26 != 80) {
                                    i13 = layoutParams.topMargin;
                                } else {
                                    i9 = paddingBottom - measuredHeight;
                                    i10 = layoutParams.bottomMargin;
                                }
                                i11 = i13 + paddingTop;
                                if (childAt instanceof d24) {
                                    WeakHashMap weakHashMap = eqf.a;
                                    mbg a = xpf.a(this);
                                    if (a != null) {
                                        i5 = 8;
                                        i12 = a.a.f(8).d;
                                    } else {
                                        i5 = 8;
                                        i12 = 0;
                                    }
                                    i11 = (i12 <= 0 || (cg4Var = ((fg4) this.b0).O) == null || !cg4Var.b.y) ? pm.S1() ? i23 - measuredHeight : (i23 + J) - measuredHeight : (i23 - i12) - pm.M(200.0f);
                                } else {
                                    i5 = 8;
                                }
                                childAt.layout(i8, i11, i8 + measuredWidth, i11 + measuredHeight);
                            } else {
                                i9 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                                i10 = layoutParams.bottomMargin;
                            }
                            i11 = i9 - i10;
                            if (childAt instanceof d24) {
                            }
                            childAt.layout(i8, i11, i8 + measuredWidth, i11 + measuredHeight);
                        } else {
                            i6 = paddingRight - measuredWidth;
                            i7 = layoutParams.rightMargin;
                        }
                        i8 = i6 - i7;
                        if (i26 == i17) {
                        }
                        i11 = i9 - i10;
                        if (childAt instanceof d24) {
                        }
                        childAt.layout(i8, i11, i8 + measuredWidth, i11 + measuredHeight);
                    } else {
                        i5 = i20;
                    }
                    i24++;
                    i20 = i5;
                    i17 = 16;
                    i21 = 1;
                }
                K();
                break;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                f76 f76Var = (f76) this.b0;
                int scrollY = f76Var.N.getScrollY();
                super.onLayout(z, i, i2, i3, i4);
                if (scrollY != f76Var.N.getScrollY()) {
                    f76Var.N.setTranslationY(r0.getScrollY() - scrollY);
                    f76Var.N.animate().cancel();
                    f76Var.N.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
                    break;
                }
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b0;
                int childCount2 = getChildCount();
                int emojiPadding = J() <= pm.M(20.0f) ? popupNotificationActivity.b.getEmojiPadding() : 0;
                while (i22 < childCount2) {
                    View childAt2 = getChildAt(i22);
                    if (childAt2.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                        int measuredWidth2 = childAt2.getMeasuredWidth();
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        int i28 = layoutParams2.gravity;
                        if (i28 == i19) {
                            i28 = 51;
                        }
                        int i29 = i28 & jq7.w1;
                        int i30 = i28 & 7;
                        int i31 = i30 != 1 ? i30 != i18 ? layoutParams2.leftMargin : (i3 - measuredWidth2) - layoutParams2.rightMargin : ((((i3 - i) - measuredWidth2) / 2) + layoutParams2.leftMargin) - layoutParams2.rightMargin;
                        if (i29 == 16) {
                            i14 = ((((i4 - emojiPadding) - i2) - measuredHeight2) / 2) + layoutParams2.topMargin;
                            i15 = layoutParams2.bottomMargin;
                        } else if (i29 != 80) {
                            i16 = layoutParams2.topMargin;
                            if (!popupNotificationActivity.b.b1(childAt2)) {
                                i16 = getMeasuredHeight();
                                if (emojiPadding != 0) {
                                    i16 -= emojiPadding;
                                }
                            } else if (childAt2 == popupNotificationActivity.b.F2) {
                                i16 = ((popupNotificationActivity.I.getMeasuredHeight() + popupNotificationActivity.I.getTop()) - childAt2.getMeasuredHeight()) - layoutParams2.bottomMargin;
                                i31 = ((popupNotificationActivity.I.getMeasuredWidth() + popupNotificationActivity.I.getLeft()) - childAt2.getMeasuredWidth()) - layoutParams2.rightMargin;
                            }
                            childAt2.layout(i31, i16, measuredWidth2 + i31, measuredHeight2 + i16);
                        } else {
                            i14 = ((i4 - emojiPadding) - i2) - measuredHeight2;
                            i15 = layoutParams2.bottomMargin;
                        }
                        i16 = i14 - i15;
                        if (!popupNotificationActivity.b.b1(childAt2)) {
                        }
                        childAt2.layout(i31, i16, measuredWidth2 + i31, measuredHeight2 + i16);
                    }
                    i22++;
                    i18 = 5;
                    i19 = -1;
                }
                K();
                break;
            case 10:
                int measuredHeight3 = getMeasuredHeight();
                mef mefVar = (mef) this.b0;
                if (mefVar.e0.getVisibility() == 8 || J() >= pm.M(20.0f)) {
                    mefVar.w.layout(0, 0, getMeasuredWidth(), measuredHeight3);
                    mefVar.e0.layout(0, measuredHeight3, getMeasuredWidth(), mefVar.e0.getMeasuredHeight() + measuredHeight3);
                } else {
                    wr5Var = ((e) mefVar).mSystemInsets;
                    int M = (measuredHeight3 - wr5Var.d) - pm.M(230.0f);
                    mefVar.w.layout(0, 0, getMeasuredWidth(), M);
                    mefVar.e0.layout(0, M, getMeasuredWidth(), mefVar.e0.getMeasuredHeight() + M);
                }
                for (int i32 = 0; i32 < getChildCount(); i32++) {
                    View childAt3 = getChildAt(i32);
                    if (childAt3 != mefVar.w && childAt3 != mefVar.e0 && childAt3.getVisibility() != 8) {
                        int measuredHeight4 = (((FrameLayout.LayoutParams) childAt3.getLayoutParams()).gravity & jq7.w1) == 80 ? measuredHeight3 - childAt3.getMeasuredHeight() : 0;
                        childAt3.layout(0, measuredHeight4, childAt3.getMeasuredWidth(), childAt3.getMeasuredHeight() + measuredHeight4);
                    }
                }
                K();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        sja sjaVar;
        wr5 wr5Var;
        switch (this.a0) {
            case 0:
                ((fa1) this.b0).i0();
                super.onMeasure(i, i2);
                break;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.b0;
                sjaVar = ((e) contactsActivity).simpleActionBar;
                measureChildWithMargins(sjaVar, i, 0, i2, 0);
                ((ViewGroup.MarginLayoutParams) contactsActivity.c.getLayoutParams()).topMargin = contactsActivity.d.getPaddingTop() + ((ViewGroup.MarginLayoutParams) contactsActivity.d.getLayoutParams()).topMargin;
                super.onMeasure(i, i2);
                break;
            case 2:
            case 3:
            case 6:
            case 8:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                f76 f76Var = (f76) this.b0;
                super.onMeasure(i, i2);
                J();
                int i3 = this.f;
                if (i3 != 0 && i3 < pm.M(20.0f)) {
                    f76Var.J.clearFocus();
                    f76Var.O.clearFocus();
                }
                f76Var.L.setVisibility(this.f > pm.M(20.0f) ? 8 : 0);
                break;
            case 5:
                pj6 pj6Var = (pj6) this.b0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pj6Var.R.getLayoutParams();
                int M = pj6Var.H1() ? pm.M(226.0f) : 0;
                if (pj6Var.H1() && J() > pm.M(20.0f)) {
                    M -= J();
                }
                w31 w31Var = w31.x;
                if (w31Var == null || !w31Var.m) {
                    marginLayoutParams.bottomMargin = pm.M(14.0f) + M;
                } else {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = op1.h(10.0f, w31.x.e.getMeasuredHeight() + pm.M(14.0f), M);
                }
                int i4 = pm.S1() ? 0 : pm.m;
                ((ViewGroup.MarginLayoutParams) pj6Var.Y.getLayoutParams()).topMargin = pm.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) pj6Var.a0.getLayoutParams()).topMargin = pm.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) pj6Var.Z.getLayoutParams()).topMargin = pm.M(16.0f) + i4;
                TextView textView = pj6Var.l0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = pm.M(16.0f) + i4;
                }
                if (pj6Var.s0.getMinimumHeight() != i4) {
                    pj6Var.s0.setMinimumHeight(i4);
                }
                if (J() > pm.M(20.0f) && pj6Var.c.getVisibility() != 8 && !pm.E1() && !pj6Var.e0) {
                    ValueAnimator valueAnimator = pj6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    pj6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b0;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (J() <= pm.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i5 = size2;
                int childCount = getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.b1(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (childAt == popupNotificationActivity.b.F2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), pm.M(2.0f) + i5), TLObject.FLAG_30));
                        }
                    }
                }
                break;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((xqe) this.b0).c.getMeasuredHeight() + pm.M(24.0f));
                break;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                mef mefVar = (mef) this.b0;
                if (mefVar.e0.getVisibility() != 8 && J() < pm.M(20.0f)) {
                    int M2 = pm.M(230.0f);
                    wr5Var = ((e) mefVar).mSystemInsets;
                    size4 -= M2 + wr5Var.d;
                }
                mefVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30));
                mefVar.e0.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(230.0f), TLObject.FLAG_30));
                for (int i7 = 0; i7 < getChildCount(); i7++) {
                    View childAt2 = getChildAt(i7);
                    if (childAt2 != mefVar.w && childAt2 != mefVar.e0 && childAt2.getVisibility() != 8) {
                        measureChildWithMargins(childAt2, i, 0, i2, 0);
                    }
                }
                break;
        }
    }

    @Override // gla, xue
    public final void updateColors() {
        switch (this.a0) {
            case 8:
                try {
                    ((xaa) this.b0).y0();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w91(Context context, hm5 hm5Var) {
        super(context, hm5Var);
        this.a0 = (byte) 3;
    }
}
