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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w91 extends osa {
    public final /* synthetic */ byte q0;
    public Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w91(byte b, Context context, Object obj) {
        super(context, null);
        this.q0 = b;
        this.r0 = obj;
    }

    @Override // osa
    public final boolean P() {
        switch (this.q0) {
            case 3:
            case 9:
                return false;
            default:
                return super.P();
        }
    }

    @Override // osa
    public final boolean Q() {
        switch (this.q0) {
            case 9:
                return false;
            default:
                return super.Q();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        switch (this.q0) {
            case 2:
                if (view instanceof r44) {
                    ViewGroup.LayoutParams layoutParams = ((r44) view).getLayoutParams();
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

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        d25 d25Var;
        switch (this.q0) {
            case 8:
                fha fhaVar = (fha) this.r0;
                fhaVar.p0();
                super.dispatchDraw(canvas);
                d25Var = ((e) fhaVar).glassEngine;
                d25Var.g();
                if (!fhaVar.O) {
                    ol.P(canvas, this, fhaVar.getThemedColor(wtb.d6), fhaVar.d0, 1.0f);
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
        switch (this.q0) {
            case 6:
                if (motionEvent.getY() < ((o97) this.r0).U) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // osa
    public final Drawable getNewDrawable() {
        switch (this.q0) {
            case 3:
                if (!lka.C0) {
                    break;
                } else {
                    int w0 = wtb.w0(null, wtb.ua, false);
                    ColorDrawable colorDrawable = (ColorDrawable) this.r0;
                    if (colorDrawable == null || colorDrawable.getColor() != w0) {
                        this.r0 = new ColorDrawable(w0);
                    }
                    break;
                }
            case 6:
                Drawable l = ((zv1) ((o97) this.r0).d0.G).l();
                if (l == null) {
                    break;
                }
                break;
        }
        return super.getNewDrawable();
    }

    @Override // osa
    public final boolean getNewDrawableMotion() {
        switch (this.q0) {
            case 3:
                return !lka.C0 && super.getNewDrawableMotion();
            default:
                return super.getNewDrawableMotion();
        }
    }

    @Override // osa
    public final rtb getResourceProvider() {
        switch (this.q0) {
            case 9:
                return ((opb) this.r0).c;
            default:
                return super.getResourceProvider();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a6  */
    @Override // osa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        bi4 bi4Var;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = 16;
        int i14 = 5;
        int i15 = -1;
        int i16 = 8;
        int i17 = 1;
        switch (this.q0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((ia1) this.r0).b0();
                break;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ContactsActivity contactsActivity = (ContactsActivity) this.r0;
                contactsActivity.d0();
                hra hraVar = contactsActivity.n;
                if (hraVar != null) {
                    fw2 fw2Var = contactsActivity.b;
                    hraVar.Y((fw2Var == null || fw2Var.J) ? false : true, true);
                }
                contactsActivity.e0();
                break;
            case 2:
                int childCount = getChildCount();
                int R = R();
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
                        int i21 = i20 & ds7.w1;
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
                            if (childAt instanceof r44) {
                                WeakHashMap weakHashMap = jnc.a;
                                d9d a = cnc.a(this);
                                int i23 = a != null ? a.a.f(8).d : 0;
                                i8 = (i23 <= 0 || (bi4Var = ((gi4) this.r0).L) == null || !bi4Var.b.y) ? ol.P1() ? i18 - measuredHeight : (i18 + R) - measuredHeight : (i18 - i23) - ol.M(200.0f);
                            }
                            childAt.layout(i7, i8, measuredWidth + i7, i8 + measuredHeight);
                        } else {
                            i5 = paddingRight - measuredWidth;
                            i6 = layoutParams.rightMargin;
                        }
                        i7 = i5 - i6;
                        if (i21 == i13) {
                        }
                        if (childAt instanceof r44) {
                        }
                        childAt.layout(i7, i8, measuredWidth + i7, i8 + measuredHeight);
                    }
                    i19++;
                    i13 = 16;
                    i17 = 1;
                }
                S();
                break;
            case 3:
            case 5:
            case 6:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                s96 s96Var = (s96) this.r0;
                int scrollY = s96Var.K.getScrollY();
                super.onLayout(z, i, i2, i3, i4);
                if (scrollY != s96Var.K.getScrollY()) {
                    s96Var.K.setTranslationY(r0.getScrollY() - scrollY);
                    s96Var.K.animate().cancel();
                    s96Var.K.animate().translationY(0.0f).setDuration(250L).setInterpolator(hb.w).start();
                    break;
                }
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.r0;
                int childCount2 = getChildCount();
                int emojiPadding = R() <= ol.M(20.0f) ? popupNotificationActivity.b.getEmojiPadding() : 0;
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
                        int i26 = i25 & ds7.w1;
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
                            i10 = ig4.f(i4, emojiPadding, i2, measuredHeight2);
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
                S();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ara araVar;
        ara araVar2;
        switch (this.q0) {
            case 0:
                ((ia1) this.r0).c0();
                super.onMeasure(i, i2);
                break;
            case 1:
                ContactsActivity contactsActivity = (ContactsActivity) this.r0;
                araVar = ((e) contactsActivity).simpleActionBar;
                measureChildWithMargins(araVar, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) contactsActivity.c.getLayoutParams();
                araVar2 = ((e) contactsActivity).simpleActionBar;
                marginLayoutParams.topMargin = araVar2.getMeasuredHeight();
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
                s96 s96Var = (s96) this.r0;
                super.onMeasure(i, i2);
                R();
                int i3 = this.f;
                if (i3 != 0 && i3 < ol.M(20.0f)) {
                    s96Var.G.clearFocus();
                    s96Var.L.clearFocus();
                }
                s96Var.I.setVisibility(this.f <= ol.M(20.0f) ? 0 : 8);
                break;
            case 5:
                rl6 rl6Var = (rl6) this.r0;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) rl6Var.O.getLayoutParams();
                int M = rl6Var.s1() ? ol.M(226.0f) : 0;
                if (rl6Var.s1() && R() > ol.M(20.0f)) {
                    M -= R();
                }
                t31 t31Var = t31.x;
                if (t31Var == null || !t31Var.m) {
                    marginLayoutParams2.bottomMargin = ol.M(14.0f) + M;
                } else {
                    super.onMeasure(i, i2);
                    marginLayoutParams2.bottomMargin = z00.A(10.0f, t31.x.e.getMeasuredHeight() + ol.M(14.0f), M);
                }
                int i4 = ol.P1() ? 0 : ol.m;
                ((ViewGroup.MarginLayoutParams) rl6Var.V.getLayoutParams()).topMargin = ol.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) rl6Var.X.getLayoutParams()).topMargin = ol.M(16.0f) + i4;
                ((ViewGroup.MarginLayoutParams) rl6Var.W.getLayoutParams()).topMargin = ol.M(16.0f) + i4;
                TextView textView = rl6Var.g0;
                if (textView != null) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = ol.M(16.0f) + i4;
                }
                if (rl6Var.n0.getMinimumHeight() != i4) {
                    rl6Var.n0.setMinimumHeight(i4);
                }
                if (R() > ol.M(20.0f) && rl6Var.c.getVisibility() != 8 && !ol.B1() && !rl6Var.b0) {
                    ValueAnimator valueAnimator = rl6Var.d;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    rl6Var.c.setVisibility(8);
                }
                super.onMeasure(i, i2);
                break;
            case 7:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.r0;
                View.MeasureSpec.getMode(i);
                View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                if (R() <= ol.M(20.0f)) {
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
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(ol.M(10.0f), ol.M(2.0f) + i5), TLObject.FLAG_30));
                        }
                    }
                }
                break;
            case 9:
                super.onMeasure(i, i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((opb) this.r0).d.getMeasuredHeight() + ol.M(24.0f));
                break;
        }
    }

    @Override // osa, otb
    public final void updateColors() {
        switch (this.q0) {
            case 8:
                try {
                    ((fha) this.r0).q0();
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w91(Context context, qo5 qo5Var) {
        super(context, qo5Var);
        this.q0 = (byte) 3;
    }
}
