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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y81 extends jpa {
    public final /* synthetic */ byte g0;
    public Object h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y81(byte b, Context context, Object obj) {
        super(context, null);
        this.g0 = b;
        this.h0 = obj;
    }

    @Override // jpa
    public final boolean O() {
        switch (this.g0) {
            case 3:
            case 9:
                return false;
            default:
                return super.O();
        }
    }

    @Override // jpa
    public final boolean P() {
        switch (this.g0) {
            case 9:
                return false;
            default:
                return super.P();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        switch (this.g0) {
            case 2:
                if (view instanceof x24) {
                    ViewGroup.LayoutParams layoutParams = ((x24) view).getLayoutParams();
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

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sz4 sz4Var;
        switch (this.g0) {
            case 8:
                gea geaVar = (gea) this.h0;
                geaVar.n0();
                super.dispatchDraw(canvas);
                sz4Var = ((e) geaVar).glassEngine;
                sz4Var.g();
                if (!geaVar.O) {
                    gl.P(canvas, this, geaVar.getThemedColor(pqb.d6), geaVar.d0, 1.0f);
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
        switch (this.g0) {
            case 6:
                if (motionEvent.getY() < ((t67) this.h0).U) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // jpa
    public final Drawable getNewDrawable() {
        switch (this.g0) {
            case 3:
                if (!kha.D0) {
                    break;
                } else {
                    int w0 = pqb.w0(null, pqb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.h0;
                    if (colorDrawable == null || colorDrawable.getColor() != w0) {
                        this.h0 = new ColorDrawable(w0);
                    }
                    break;
                }
            case 6:
                Drawable l = ((av1) ((t67) this.h0).d0.G).l();
                if (l == null) {
                    break;
                }
                break;
        }
        return super.getNewDrawable();
    }

    @Override // jpa
    public final boolean getNewDrawableMotion() {
        switch (this.g0) {
            case 3:
                return !kha.D0 && super.getNewDrawableMotion();
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override // jpa
    public final kqb getResourceProvider() {
        switch (this.g0) {
            case 9:
                return ((hmb) this.h0).c;
            default:
                return super.getResourceProvider();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a6  */
    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        fg4 fg4Var;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = 16;
        int i14 = 5;
        int i15 = -1;
        int i16 = 8;
        int i17 = 1;
        switch (this.g0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((k91) this.h0).Z();
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ContactsActivity contactsActivity = (ContactsActivity) this.h0;
                contactsActivity.b0();
                doa doaVar = contactsActivity.n;
                if (doaVar != null) {
                    ru2 ru2Var = contactsActivity.b;
                    doaVar.Y((ru2Var == null || ru2Var.J) ? false : true, true);
                }
                contactsActivity.c0();
                break;
            case 2:
                int childCount = getChildCount();
                int Q = Q();
                int paddingLeft = getPaddingLeft();
                int paddingRight = (i3 - i) - getPaddingRight();
                int paddingTop = getPaddingTop();
                int i18 = i4 - i2;
                int paddingBottom = i18 - getPaddingBottom();
                int i19 = 0;
                while (i19 < childCount) {
                    View childAt = getChildAt(i19);
                    if (childAt.getVisibility() != 8) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i20 = layoutParams.gravity;
                        if (i20 == -1) {
                            i20 = 51;
                        }
                        int absoluteGravity = Gravity.getAbsoluteGravity(i20, getLayoutDirection());
                        int i21 = i20 & ep7.w1;
                        int i22 = absoluteGravity & 7;
                        if (i22 == i17) {
                            i5 = (((paddingRight - paddingLeft) - measuredWidth) / 2) + paddingLeft + layoutParams.leftMargin;
                            i6 = layoutParams.rightMargin;
                        } else if (i22 != 5) {
                            i7 = layoutParams.leftMargin + paddingLeft;
                            if (i21 == i13) {
                                if (i21 == 48) {
                                    i9 = layoutParams.topMargin;
                                } else if (i21 != 80) {
                                    i9 = layoutParams.topMargin;
                                } else {
                                    i8 = (paddingBottom - measuredHeight) - layoutParams.bottomMargin;
                                }
                                i8 = i9 + paddingTop;
                            } else {
                                i8 = (((((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop) + layoutParams.topMargin) - layoutParams.bottomMargin;
                            }
                            if (childAt instanceof x24) {
                                WeakHashMap weakHashMap = zjc.a;
                                i5d a = sjc.a(this);
                                int i23 = a != null ? a.a.f(8).d : 0;
                                i8 = (i23 <= 0 || (fg4Var = ((kg4) this.h0).L) == null || !fg4Var.b.y) ? gl.P1() ? i18 - measuredHeight : (i18 + Q) - measuredHeight : (i18 - i23) - gl.M(200.0f);
                            }
                            childAt.layout(i7, i8, measuredWidth + i7, i8 + measuredHeight);
                        } else {
                            i5 = paddingRight - measuredWidth;
                            i6 = layoutParams.rightMargin;
                        }
                        i7 = i5 - i6;
                        if (i21 == i13) {
                        }
                        if (childAt instanceof x24) {
                        }
                        childAt.layout(i7, i8, measuredWidth + i7, i8 + measuredHeight);
                    }
                    i19++;
                    i13 = 16;
                    i17 = 1;
                }
                R();
                break;
            case 3:
            case 5:
            case 6:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                y66 y66Var = (y66) this.h0;
                int scrollY = y66Var.K.getScrollY();
                super.onLayout(z, i, i2, i3, i4);
                if (scrollY != y66Var.K.getScrollY()) {
                    y66Var.K.setTranslationY(r0.getScrollY() - scrollY);
                    y66Var.K.animate().cancel();
                    y66Var.K.animate().translationY(0.0f).setDuration(250L).setInterpolator(gb.w).start();
                    break;
                }
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.h0;
                int childCount2 = getChildCount();
                int emojiPadding = Q() <= gl.M(20.0f) ? popupNotificationActivity.b.getEmojiPadding() : 0;
                int i24 = 0;
                while (i24 < childCount2) {
                    View childAt2 = getChildAt(i24);
                    if (childAt2.getVisibility() != i16) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) childAt2.getLayoutParams();
                        int measuredWidth2 = childAt2.getMeasuredWidth();
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        int i25 = layoutParams2.gravity;
                        if (i25 == i15) {
                            i25 = 51;
                        }
                        int i26 = i25 & ep7.w1;
                        int i27 = i25 & 7;
                        int i28 = i27 != 1 ? i27 != i14 ? layoutParams2.leftMargin : (i3 - measuredWidth2) - layoutParams2.rightMargin : ((((i3 - i) - measuredWidth2) / 2) + layoutParams2.leftMargin) - layoutParams2.rightMargin;
                        if (i26 == 16) {
                            i10 = ((((i4 - emojiPadding) - i2) - measuredHeight2) / 2) + layoutParams2.topMargin;
                            i11 = layoutParams2.bottomMargin;
                        } else if (i26 != 80) {
                            i12 = layoutParams2.topMargin;
                            if (!popupNotificationActivity.b.V0(childAt2)) {
                                i12 = getMeasuredHeight();
                                if (emojiPadding != 0) {
                                    i12 -= emojiPadding;
                                }
                            } else if (childAt2 == popupNotificationActivity.b.C2) {
                                i12 = ((popupNotificationActivity.F.getMeasuredHeight() + popupNotificationActivity.F.getTop()) - childAt2.getMeasuredHeight()) - layoutParams2.bottomMargin;
                                i28 = ((popupNotificationActivity.F.getMeasuredWidth() + popupNotificationActivity.F.getLeft()) - childAt2.getMeasuredWidth()) - layoutParams2.rightMargin;
                            }
                            childAt2.layout(i28, i12, i28 + measuredWidth2, measuredHeight2 + i12);
                        } else {
                            i10 = me4.f(i4, emojiPadding, i2, measuredHeight2);
                            i11 = layoutParams2.bottomMargin;
                        }
                        i12 = i10 - i11;
                        if (!popupNotificationActivity.b.V0(childAt2)) {
                        }
                        childAt2.layout(i28, i12, i28 + measuredWidth2, measuredHeight2 + i12);
                    }
                    i24++;
                    i14 = 5;
                    i15 = -1;
                    i16 = 8;
                }
                R();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        vna vnaVar;
        vna vnaVar2;
        switch (this.g0) {
            case 0:
                ((k91) this.h0).a0();
                super.onMeasure(i, i2);
                break;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.h0;
                vnaVar = ((e) contactsActivity).simpleActionBar;
                measureChildWithMargins(vnaVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) contactsActivity.c.getLayoutParams();
                vnaVar2 = ((e) contactsActivity).simpleActionBar;
                marginLayoutParams.topMargin = vnaVar2.getMeasuredHeight();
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
                y66 y66Var = (y66) this.h0;
                super.onMeasure(i, i2);
                Q();
                int i3 = this.f;
                if (i3 != 0 && i3 < gl.M(20.0f)) {
                    y66Var.G.clearFocus();
                    y66Var.L.clearFocus();
                }
                y66Var.I.setVisibility(this.f <= gl.M(20.0f) ? 0 : 8);
                break;
            case 5:
                vi6 vi6Var = (vi6) this.h0;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) vi6Var.O.getLayoutParams();
                int M = vi6Var.r1() ? gl.M(226.0f) : 0;
                if (vi6Var.r1() && Q() > gl.M(20.0f)) {
                    M -= Q();
                }
                w21 w21Var = w21.x;
                if (w21Var == null || !w21Var.m) {
                    marginLayoutParams2.bottomMargin = gl.M(14.0f) + M;
                } else {
                    super.onMeasure(i, i2);
                    marginLayoutParams2.bottomMargin = b00.A(10.0f, w21.x.e.getMeasuredHeight() + gl.M(14.0f), M);
                }
                int i4 = gl.P1() ? 0 : gl.m;
                ((ViewGroup.MarginLayoutParams) vi6Var.V.getLayoutParams()).topMargin = gl.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) vi6Var.X.getLayoutParams()).topMargin = gl.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) vi6Var.W.getLayoutParams()).topMargin = gl.M(16.0f) + i4;
                TextView textView = vi6Var.g0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = gl.M(16.0f) + i4;
                }
                if (vi6Var.n0.getMinimumHeight() != i4) {
                    vi6Var.n0.setMinimumHeight(i4);
                }
                if (Q() > gl.M(20.0f) && vi6Var.c.getVisibility() != 8 && !gl.B1() && !vi6Var.b0) {
                    ValueAnimator valueAnimator = vi6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    vi6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.h0;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (Q() <= gl.M(20.0f)) {
                    size2 -= popupNotificationActivity.b.getEmojiPadding();
                }
                int i5 = size2;
                int childCount = getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt.getVisibility() != 8) {
                        if (popupNotificationActivity.b.V0(childAt)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                        } else if (childAt == popupNotificationActivity.b.C2) {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        } else {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), gl.M(2.0f) + i5), TLObject.FLAG_30));
                        }
                    }
                }
                break;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((hmb) this.h0).d.getMeasuredHeight() + gl.M(24.0f));
                break;
        }
    }

    @Override // jpa, hqb
    public final void updateColors() {
        switch (this.g0) {
            case 8:
                try {
                    ((gea) this.h0).o0();
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y81(Context context, vl5 vl5Var) {
        super(context, vl5Var);
        this.g0 = (byte) 3;
    }
}
