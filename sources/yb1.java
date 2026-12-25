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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yb1 extends j5b {
    public final /* synthetic */ byte a0;
    public Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb1(byte b, Context context, Object obj) {
        super(context, null);
        this.a0 = b;
        this.b0 = obj;
    }

    @Override // j5b
    public final boolean H() {
        switch (this.a0) {
            case 3:
            case 9:
                return false;
            default:
                return super.H();
        }
    }

    @Override // j5b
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
                if (view instanceof n94) {
                    ViewGroup.LayoutParams layoutParams = ((n94) view).getLayoutParams();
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
        ia5 ia5Var;
        switch (this.a0) {
            case 4:
                super.dispatchDraw(canvas);
                break;
            case 8:
                rta rtaVar = (rta) this.b0;
                rtaVar.x0();
                super.dispatchDraw(canvas);
                ia5Var = ((e) rtaVar).glassEngine;
                ia5Var.g();
                if (!rtaVar.R) {
                    cn.P(canvas, this, rtaVar.getThemedColor(d7c.X5), rtaVar.g0, 1.0f);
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
                if (motionEvent.getY() < ((mi7) this.b0).a0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // j5b
    public final Drawable getNewDrawable() {
        switch (this.a0) {
            case 3:
                if (!xwa.B0) {
                    break;
                } else {
                    int v0 = d7c.v0(null, d7c.oa, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.b0;
                    if (colorDrawable == null || colorDrawable.getColor() != v0) {
                        this.b0 = new ColorDrawable(v0);
                    }
                    break;
                }
            case 6:
                Drawable m = ((ux1) ((mi7) this.b0).g0.J).m();
                if (m == null) {
                    break;
                }
                break;
        }
        return super.getNewDrawable();
    }

    @Override // j5b
    public final boolean getNewDrawableMotion() {
        switch (this.a0) {
            case 3:
                return !xwa.B0 && super.getNewDrawableMotion();
            default:
                return super.getNewDrawableMotion();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0235  */
    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        zn4 zn4Var;
        int i13;
        int i14;
        int i15;
        int i16;
        x26 x26Var;
        int i17 = 80;
        int i18 = 5;
        int i19 = -1;
        int i20 = 8;
        int i21 = 1;
        int i22 = 0;
        switch (this.a0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((kc1) this.b0).i0();
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ContactsActivity contactsActivity = (ContactsActivity) this.b0;
                contactsActivity.j0();
                c4b c4bVar = contactsActivity.n;
                if (c4bVar != null) {
                    fz2 fz2Var = contactsActivity.b;
                    c4bVar.Y((fz2Var == null || fz2Var.M) ? false : true, true);
                }
                contactsActivity.k0();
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
                        int i26 = i25 & v28.w1;
                        int i27 = absoluteGravity & 7;
                        if (i27 == i21) {
                            i6 = (((paddingRight - paddingLeft) - measuredWidth) / 2) + paddingLeft + layoutParams.leftMargin;
                            i7 = layoutParams.rightMargin;
                        } else if (i27 != 5) {
                            i8 = layoutParams.leftMargin + paddingLeft;
                            if (i26 == 16) {
                                if (i26 == 48) {
                                    i13 = layoutParams.topMargin;
                                } else if (i26 != i17) {
                                    i13 = layoutParams.topMargin;
                                } else {
                                    i9 = paddingBottom - measuredHeight;
                                    i10 = layoutParams.bottomMargin;
                                }
                                i11 = i13 + paddingTop;
                                if (childAt instanceof n94) {
                                    WeakHashMap weakHashMap = b3d.a;
                                    ipd a = u2d.a(this);
                                    if (a != null) {
                                        i5 = 8;
                                        i12 = a.a.f(8).d;
                                    } else {
                                        i5 = 8;
                                        i12 = 0;
                                    }
                                    i11 = (i12 <= 0 || (zn4Var = ((eo4) this.b0).O) == null || !zn4Var.b.y) ? cn.S1() ? i23 - measuredHeight : (i23 + J) - measuredHeight : (i23 - i12) - cn.M(200.0f);
                                } else {
                                    i5 = 8;
                                }
                                childAt.layout(i8, i11, i8 + measuredWidth, i11 + measuredHeight);
                            } else {
                                i9 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                                i10 = layoutParams.bottomMargin;
                            }
                            i11 = i9 - i10;
                            if (childAt instanceof n94) {
                            }
                            childAt.layout(i8, i11, i8 + measuredWidth, i11 + measuredHeight);
                        } else {
                            i6 = paddingRight - measuredWidth;
                            i7 = layoutParams.rightMargin;
                        }
                        i8 = i6 - i7;
                        if (i26 == 16) {
                        }
                        i11 = i9 - i10;
                        if (childAt instanceof n94) {
                        }
                        childAt.layout(i8, i11, i8 + measuredWidth, i11 + measuredHeight);
                    } else {
                        i5 = i20;
                    }
                    i24++;
                    i20 = i5;
                    i17 = 80;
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
                aj6 aj6Var = (aj6) this.b0;
                int scrollY = aj6Var.N.getScrollY();
                super.onLayout(z, i, i2, i3, i4);
                if (scrollY != aj6Var.N.getScrollY()) {
                    aj6Var.N.setTranslationY(r0.getScrollY() - scrollY);
                    aj6Var.N.animate().cancel();
                    aj6Var.N.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
                    break;
                }
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b0;
                int childCount2 = getChildCount();
                int emojiPadding = J() <= cn.M(20.0f) ? popupNotificationActivity.b.getEmojiPadding() : 0;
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
                        int i29 = i28 & v28.w1;
                        int i30 = i28 & 7;
                        int i31 = i30 != 1 ? i30 != i18 ? layoutParams2.leftMargin : (i3 - measuredWidth2) - layoutParams2.rightMargin : ((((i3 - i) - measuredWidth2) / 2) + layoutParams2.leftMargin) - layoutParams2.rightMargin;
                        if (i29 == 16) {
                            i14 = ((((i4 - emojiPadding) - i2) - measuredHeight2) / 2) + layoutParams2.topMargin;
                            i15 = layoutParams2.bottomMargin;
                        } else if (i29 != 80) {
                            i16 = layoutParams2.topMargin;
                            if (!popupNotificationActivity.b.a1(childAt2)) {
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
                        if (!popupNotificationActivity.b.a1(childAt2)) {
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
                lrc lrcVar = (lrc) this.b0;
                if (lrcVar.e0.getVisibility() == 8 || J() >= cn.M(20.0f)) {
                    lrcVar.w.layout(0, 0, getMeasuredWidth(), measuredHeight3);
                    lrcVar.e0.layout(0, measuredHeight3, getMeasuredWidth(), lrcVar.e0.getMeasuredHeight() + measuredHeight3);
                } else {
                    x26Var = ((e) lrcVar).mSystemInsets;
                    int M = (measuredHeight3 - x26Var.d) - cn.M(230.0f);
                    lrcVar.w.layout(0, 0, getMeasuredWidth(), M);
                    lrcVar.e0.layout(0, M, getMeasuredWidth(), lrcVar.e0.getMeasuredHeight() + M);
                }
                for (int i32 = 0; i32 < getChildCount(); i32++) {
                    View childAt3 = getChildAt(i32);
                    if (childAt3 != lrcVar.w && childAt3 != lrcVar.e0 && childAt3.getVisibility() != 8) {
                        childAt3.layout(0, 0, childAt3.getMeasuredWidth(), childAt3.getMeasuredHeight());
                    }
                }
                K();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        v3b v3bVar;
        int i3;
        x26 x26Var;
        switch (this.a0) {
            case 0:
                ((kc1) this.b0).j0();
                super.onMeasure(i, i2);
                break;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.b0;
                v3bVar = ((e) contactsActivity).simpleActionBar;
                measureChildWithMargins(v3bVar, i, 0, i2, 0);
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
                aj6 aj6Var = (aj6) this.b0;
                super.onMeasure(i, i2);
                J();
                int i4 = this.f;
                if (i4 != 0 && i4 < cn.M(20.0f)) {
                    aj6Var.J.clearFocus();
                    aj6Var.O.clearFocus();
                }
                aj6Var.L.setVisibility(this.f > cn.M(20.0f) ? 8 : 0);
                break;
            case 5:
                bv6 bv6Var = (bv6) this.b0;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bv6Var.R.getLayoutParams();
                int M = bv6Var.H1() ? cn.M(226.0f) : 0;
                if (bv6Var.H1() && J() > cn.M(20.0f)) {
                    M -= J();
                }
                u51 u51Var = u51.x;
                if (u51Var == null || !u51Var.m) {
                    marginLayoutParams.bottomMargin = cn.M(14.0f) + M;
                } else {
                    super.onMeasure(i, i2);
                    marginLayoutParams.bottomMargin = bs1.h(10.0f, u51.x.e.getMeasuredHeight() + cn.M(14.0f), M);
                }
                r2 = cn.S1() ? 0 : cn.m;
                ((ViewGroup.MarginLayoutParams) bv6Var.Y.getLayoutParams()).topMargin = cn.M(16.0f) + r2;
                ((ViewGroup.MarginLayoutParams) bv6Var.a0.getLayoutParams()).topMargin = cn.M(16.0f) + r2;
                ((ViewGroup.MarginLayoutParams) bv6Var.Z.getLayoutParams()).topMargin = cn.M(16.0f) + r2;
                TextView textView = bv6Var.l0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = cn.M(16.0f) + r2;
                }
                if (bv6Var.s0.getMinimumHeight() != r2) {
                    bv6Var.s0.setMinimumHeight(r2);
                }
                if (J() > cn.M(20.0f) && bv6Var.c.getVisibility() != 8 && !cn.E1() && !bv6Var.e0) {
                    ValueAnimator valueAnimator = bv6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    bv6Var.c.setVisibility(8);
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
                if (J() <= cn.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i5 = size2;
                int childCount = getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.a1(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (childAt == popupNotificationActivity.b.F2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), cn.M(2.0f) + i5), TLObject.FLAG_30));
                        }
                    }
                }
                break;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((v2c) this.b0).c.getMeasuredHeight() + cn.M(24.0f));
                break;
            case 10:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                lrc lrcVar = (lrc) this.b0;
                if (lrcVar.e0.getVisibility() == 8 || J() >= cn.M(20.0f)) {
                    i3 = size4;
                } else {
                    int M2 = cn.M(230.0f);
                    x26Var = ((e) lrcVar).mSystemInsets;
                    i3 = size4 - (M2 + x26Var.d);
                }
                lrcVar.w.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
                lrcVar.e0.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(230.0f), TLObject.FLAG_30));
                while (r2 < getChildCount()) {
                    View childAt2 = getChildAt(r2);
                    if (childAt2 != lrcVar.w && childAt2 != lrcVar.e0 && childAt2.getVisibility() != 8) {
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30));
                    }
                    r2++;
                }
                break;
        }
    }

    @Override // j5b, w6c
    public final void updateColors() {
        switch (this.a0) {
            case 8:
                try {
                    ((rta) this.b0).y0();
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb1(Context context, dx5 dx5Var) {
        super(context, dx5Var);
        this.a0 = (byte) 3;
    }
}
