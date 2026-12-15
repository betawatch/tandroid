// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xc7 extends dg9 {
    public final ArrayList g3;
    public final gn h3;
    public final gn i3;
    public final lp3 j3;
    public final /* synthetic */ bd7 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc7(bd7 bd7Var, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.k3 = bd7Var;
        this.g3 = new ArrayList(10);
        f73 f73Var = f73.h;
        this.h3 = new gn(this, 0L, 360L, f73Var);
        this.i3 = new gn(this, 0L, 360L, f73Var);
        this.j3 = new lp3((byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x038a, code lost:
    
        if (r2.d.size() != 1) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0186  */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v31 */
    @Override // dg9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        va7 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        va7 va7Var;
        xc7 xc7Var;
        xc7 xc7Var2;
        ArrayList arrayList5;
        bd7 bd7Var;
        int i3;
        va7 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        va7 currentMessagesGroup3;
        bd7 bd7Var2 = this.k3;
        wc7 wc7Var = bd7Var2.G;
        int measuredHeight = wc7Var.getMeasuredHeight();
        xc7 xc7Var3 = bd7Var2.K;
        int childCount = xc7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = xc7Var3.getChildAt(i8);
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                RectF rectF = gtc.h;
                gtc.c(yd2Var, wc7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                yd2Var.I3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, wc7Var.getMeasuredWidth(), wc7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, rv7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        va7 va7Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof yd2) && ((currentMessagesGroup3 = ((yd2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != va7Var2)) {
                va7Var2 = currentMessagesGroup3;
            }
        }
        int i12 = 0;
        while (true) {
            arrayList = this.g3;
            int i13 = 2;
            i = 3;
            if (i12 >= 3) {
                break;
            }
            arrayList.clear();
            if (i12 != 2 || xc7Var3.W1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = xc7Var3.getChildAt(i14);
                    if (childAt3 instanceof yd2) {
                        yd2 yd2Var2 = (yd2) childAt3;
                        if (childAt3.getY() <= xc7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = yd2Var2.getCurrentMessagesGroup()) != null) {
                            ua7 ua7Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || ua7Var.i) && ((i12 != 0 || !yd2Var2.getMessageObject().Z) && (i12 != z2 || yd2Var2.getMessageObject().Z)))) {
                                boolean z3 = yd2Var2.Ra;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        ua7Var.a = r9;
                                        ua7Var.b = r9;
                                        ua7Var.c = r9;
                                        ua7Var.d = r9;
                                        ua7Var.l = r9;
                                        ua7Var.k = r9;
                                        ua7Var.m = yd2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    ua7Var.k = yd2Var2.M2();
                                    ua7Var.l = yd2Var2.L2();
                                    x = (int) (yd2Var2.getX() + yd2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (yd2Var2.getX() + yd2Var2.getBackgroundDrawableRight());
                                    y = (int) (yd2Var2.getY() + yd2Var2.getPaddingTop() + yd2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (yd2Var2.getY() + yd2Var2.getPaddingTop() + yd2Var2.getBackgroundDrawableBottom());
                                    if ((yd2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= bm.M(10.0f);
                                    }
                                    if ((yd2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += bm.M(10.0f);
                                    }
                                    if (yd2Var2.Ra) {
                                        ua7Var.m = yd2Var2;
                                    }
                                    i4 = ua7Var.b;
                                    if (i4 != 0 || y < i4) {
                                        ua7Var.b = y;
                                    }
                                    i5 = ua7Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        ua7Var.d = y2;
                                    }
                                    i6 = ua7Var.a;
                                    if (i6 != 0 || x < i6) {
                                        ua7Var.a = x;
                                    }
                                    i7 = ua7Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        ua7Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    ua7Var.k = yd2Var2.M2();
                                    ua7Var.l = yd2Var2.L2();
                                    x = (int) (yd2Var2.getX() + yd2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (yd2Var2.getX() + yd2Var2.getBackgroundDrawableRight());
                                    y = (int) (yd2Var2.getY() + yd2Var2.getPaddingTop() + yd2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (yd2Var2.getY() + yd2Var2.getPaddingTop() + yd2Var2.getBackgroundDrawableBottom());
                                    if ((yd2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((yd2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (yd2Var2.Ra) {
                                    }
                                    i4 = ua7Var.b;
                                    if (i4 != 0) {
                                    }
                                    ua7Var.b = y;
                                    i5 = ua7Var.d;
                                    if (i5 != 0) {
                                    }
                                    ua7Var.d = y2;
                                    i6 = ua7Var.a;
                                    if (i6 != 0) {
                                    }
                                    ua7Var.a = x;
                                    i7 = ua7Var.c;
                                    if (i7 != 0) {
                                    }
                                    ua7Var.c = x2;
                                }
                            }
                        }
                    }
                    i14++;
                    i13 = 2;
                    r9 = 0;
                }
                int i15 = 0;
                ArrayList arrayList6 = arrayList;
                while (i15 < arrayList6.size()) {
                    va7 va7Var3 = (va7) arrayList6.get(i15);
                    if (va7Var3 == null) {
                        arrayList5 = arrayList6;
                        xc7Var2 = xc7Var3;
                        bd7Var = bd7Var2;
                        i3 = i15;
                    } else {
                        ua7 ua7Var2 = va7Var3.m;
                        float T1 = ua7Var2.m.T1(z2);
                        float f3 = ua7Var2.a + T1 + ua7Var2.e;
                        float f4 = ua7Var2.b + ua7Var2.f;
                        float f5 = ua7Var2.g + ua7Var2.c + T1;
                        float f6 = ua7Var2.d + ua7Var2.h;
                        if (f4 < (-bm.M(20.0f))) {
                            f4 = -bm.M(20.0f);
                        }
                        if (f6 > bm.M(20.0f) + xc7Var3.getMeasuredHeight()) {
                            f6 = bm.M(20.0f) + xc7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (ua7Var2.m.getScaleX() == 1.0f && ua7Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            va7Var = va7Var3;
                            xc7Var = xc7Var3;
                            canvas2.scale(ua7Var2.m.getScaleX(), ua7Var2.m.getScaleY(), ds1.y(f5, f3, 2.0f, f3), ds1.y(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            va7Var = va7Var3;
                            xc7Var = xc7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        xc7Var2 = xc7Var;
                        arrayList5 = arrayList4;
                        bd7Var = bd7Var2;
                        va7 va7Var4 = va7Var;
                        i3 = i15;
                        ua7Var2.m.J0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, ua7Var2.k, ua7Var2.l, false, 0);
                        ua7Var2.m = null;
                        ua7Var2.o = va7Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = xc7Var2.getChildAt(i16);
                                if (childAt4 instanceof yd2) {
                                    yd2 yd2Var3 = (yd2) childAt4;
                                    if (yd2Var3.getCurrentMessagesGroup() == va7Var4) {
                                        int left = yd2Var3.getLeft();
                                        int top = yd2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    xc7Var3 = xc7Var2;
                    bd7Var2 = bd7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            xc7Var3 = xc7Var3;
            bd7Var2 = bd7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        xc7 xc7Var4 = xc7Var3;
        bd7 bd7Var3 = bd7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        va7 va7Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof yd2) {
                yd2 yd2Var4 = (yd2) childAt5;
                va7 currentMessagesGroup4 = yd2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    bd7Var3.h(yd2Var4.getBoundsLeft(), yd2Var4.getY(), yd2Var4.getBoundsRight(), yd2Var4.getY() + yd2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != va7Var5) {
                    i2 = i;
                    f = f9;
                }
                va7Var5 = currentMessagesGroup4;
                i17++;
                i = i2;
                f9 = f;
            }
            i2 = i;
            f = f9;
            i17++;
            i = i2;
            f9 = f;
        }
        int i18 = i;
        float f10 = f9;
        int i19 = 0;
        while (i19 < i18) {
            arrayList7.clear();
            if (i19 != 2 || xc7Var4.W1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = xc7Var4.getChildAt(i20);
                    if (childAt6 instanceof yd2) {
                        yd2 yd2Var5 = (yd2) childAt6;
                        if (childAt6.getY() <= xc7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = yd2Var5.getCurrentMessagesGroup()) != null) {
                            ua7 ua7Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || ua7Var3.i) && ((i19 != 0 || !yd2Var5.getMessageObject().Z) && (i19 != 1 || yd2Var5.getMessageObject().Z))) {
                                boolean z5 = yd2Var5.Ra;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        ua7Var3.a = 0;
                                        ua7Var3.b = 0;
                                        ua7Var3.c = 0;
                                        ua7Var3.d = 0;
                                        ua7Var3.l = false;
                                        ua7Var3.k = false;
                                        ua7Var3.m = yd2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    ua7Var3.k = yd2Var5.M2();
                                    ua7Var3.l = yd2Var5.L2();
                                    int x3 = (int) (yd2Var5.getX() + yd2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (yd2Var5.getX() + yd2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (yd2Var5.getY() + yd2Var5.getPaddingTop() + yd2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (yd2Var5.getY() + yd2Var5.getPaddingTop() + yd2Var5.getBackgroundDrawableBottom());
                                    if ((yd2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= bm.M(10.0f);
                                    }
                                    if ((yd2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += bm.M(10.0f);
                                    }
                                    if (yd2Var5.Ra) {
                                        ua7Var3.m = yd2Var5;
                                    }
                                    int i22 = ua7Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        ua7Var3.b = y3;
                                    }
                                    int i23 = ua7Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        ua7Var3.d = y4;
                                    }
                                    int i24 = ua7Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        ua7Var3.a = x3;
                                    }
                                    int i25 = ua7Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        ua7Var3.c = x4;
                                    }
                                    i20++;
                                    arrayList7 = arrayList3;
                                }
                            }
                        }
                    }
                    arrayList3 = arrayList7;
                    i20++;
                    arrayList7 = arrayList3;
                }
                arrayList2 = arrayList7;
                for (int i26 = 0; i26 < arrayList2.size(); i26++) {
                    ua7 ua7Var4 = ((va7) arrayList2.get(i26)).m;
                    float T12 = ua7Var4.m.T1(true);
                    float f11 = ua7Var4.a + T12 + ua7Var4.e;
                    float f12 = ua7Var4.b + ua7Var4.f;
                    float f13 = ua7Var4.c + T12 + ua7Var4.g;
                    float f14 = ua7Var4.d + ua7Var4.h;
                    if (f12 < (-bm.M(20.0f))) {
                        f12 = -bm.M(20.0f);
                    }
                    if (f14 > bm.M(20.0f) + xc7Var4.getMeasuredHeight()) {
                        f14 = bm.M(20.0f) + xc7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    bd7 bd7Var4 = bd7Var3;
                    bd7Var4.h(f11, f12, f13, f15, canvas);
                    bd7Var3 = bd7Var4;
                    ua7Var4.m = null;
                }
            } else {
                arrayList2 = arrayList7;
            }
            i19++;
            arrayList7 = arrayList2;
        }
        canvas.save();
        float d = this.h3.d(canScrollVertically(-1));
        float d2 = this.i3.d(canScrollVertically(1));
        RectF rectF2 = bm.P;
        rectF2.set(f10, getScrollY(), getWidth(), bm.M(14.0f) + getScrollY());
        lp3 lp3Var = this.j3;
        lp3Var.q(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - bm.M(14.0f), getWidth(), getHeight() + getScrollY());
        lp3Var.q(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 yd2Var;
        bd7 bd7Var = this.k3;
        if (bd7Var.w && ((view == (yd2Var = bd7Var.Q) && yd2Var != null && yd2Var.getCurrentPosition() == null) || view == bd7Var.X)) {
            return false;
        }
        if (!(view instanceof yd2)) {
            return true;
        }
        yd2 yd2Var2 = (yd2) view;
        yd2Var2.setInvalidatesParent(true);
        yd2Var2.R0(canvas);
        canvas.save();
        canvas.translate(yd2Var2.getX(), yd2Var2.getY());
        canvas.scale(yd2Var2.getScaleX(), yd2Var2.getScaleY(), yd2Var2.getPivotX(), yd2Var2.getPivotY());
        if (yd2Var2.K0() && yd2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, yd2Var2.getPaddingTop());
            yd2Var2.L0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(yd2Var2.getX(), yd2Var2.getY() + yd2Var2.getPaddingTop());
        canvas.scale(yd2Var2.getScaleX(), yd2Var2.getScaleY(), yd2Var2.getPivotX(), yd2Var2.getPivotY());
        if (yd2Var2.getCurrentPosition() != null && (((yd2Var2.getCurrentPosition().l & yd2Var2.B()) != 0 && (yd2Var2.getCurrentPosition().l & 1) != 0) || (yd2Var2.getCurrentMessagesGroup() != null && yd2Var2.getCurrentMessagesGroup().i))) {
            yd2Var2.P0(yd2Var2.getAlpha(), canvas, false);
        }
        if (yd2Var2.getCurrentPosition() != null && (((yd2Var2.getCurrentPosition().l & 8) != 0 && (yd2Var2.getCurrentPosition().l & 1) != 0) || (yd2Var2.getCurrentMessagesGroup() != null && yd2Var2.getCurrentMessagesGroup().i))) {
            yd2Var2.p1(canvas, yd2Var2.getAlpha(), null);
            yd2Var2.U0(canvas, yd2Var2.getAlpha());
        }
        if (yd2Var2.getCurrentPosition() != null) {
            yd2Var2.g1(canvas, yd2Var2.getAlpha());
        }
        if (yd2Var2.getCurrentPosition() == null || yd2Var2.getCurrentPosition().h) {
            yd2Var2.y1(yd2Var2.getAlpha(), canvas, true);
        }
        yd2Var2.h1(canvas);
        yd2Var2.getTransitionParams().d();
        canvas.restore();
        yd2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof ad7)) {
                ad7 ad7Var = (ad7) childAt;
                ad7Var.je = childAt.getTop();
                ad7Var.ke = childAt.getBottom();
                ad7Var.le = ad7Var.getMessageObject().f1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        bd7 bd7Var = this.k3;
        int M = bm.M(bd7Var.N.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = bd7Var.Z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((bm.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - bm.M(8.0f)) - bd7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(bm.M(12.0f) + (bd7Var.p0 ? bd7Var.Y : bd7Var.W.l()), -((bm.M(7.0f) + bd7Var.r0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - bm.M(8.0f)) + Math.max(0, bd7Var.O - ((getMeasuredWidth() - max) - bm.M((bd7Var.P.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
