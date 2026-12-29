// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wd7 extends ch9 {
    public final ArrayList i3;
    public final sn j3;
    public final sn k3;
    public final cl2 l3;
    public final /* synthetic */ be7 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd7(be7 be7Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.m3 = be7Var;
        this.i3 = new ArrayList(10);
        i63 i63Var = i63.h;
        this.j3 = new sn(this, 0L, 360L, i63Var);
        this.k3 = new sn(this, 0L, 360L, i63Var);
        this.l3 = new cl2((byte) 17);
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
    @Override // ch9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        xb7 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        xb7 xb7Var;
        wd7 wd7Var;
        wd7 wd7Var2;
        ArrayList arrayList5;
        be7 be7Var;
        int i3;
        xb7 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        xb7 currentMessagesGroup3;
        be7 be7Var2 = this.m3;
        vd7 vd7Var = be7Var2.J;
        int measuredHeight = vd7Var.getMeasuredHeight();
        wd7 wd7Var3 = be7Var2.N;
        int childCount = wd7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = wd7Var3.getChildAt(i8);
            if (childAt instanceof pd2) {
                pd2 pd2Var = (pd2) childAt;
                RectF rectF = tjf.h;
                tjf.c(pd2Var, vd7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                pd2Var.X3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, vd7Var.getMeasuredWidth(), vd7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, ex7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        xb7 xb7Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof pd2) && ((currentMessagesGroup3 = ((pd2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != xb7Var2)) {
                xb7Var2 = currentMessagesGroup3;
            }
        }
        int i12 = 0;
        while (true) {
            arrayList = this.i3;
            int i13 = 2;
            i = 3;
            if (i12 >= 3) {
                break;
            }
            arrayList.clear();
            if (i12 != 2 || wd7Var3.Z1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = wd7Var3.getChildAt(i14);
                    if (childAt3 instanceof pd2) {
                        pd2 pd2Var2 = (pd2) childAt3;
                        if (childAt3.getY() <= wd7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = pd2Var2.getCurrentMessagesGroup()) != null) {
                            wb7 wb7Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || wb7Var.i) && ((i12 != 0 || !pd2Var2.getMessageObject().Z) && (i12 != z2 || pd2Var2.getMessageObject().Z)))) {
                                boolean z3 = pd2Var2.lb;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        wb7Var.a = r9;
                                        wb7Var.b = r9;
                                        wb7Var.c = r9;
                                        wb7Var.d = r9;
                                        wb7Var.l = r9;
                                        wb7Var.k = r9;
                                        wb7Var.m = pd2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    wb7Var.k = pd2Var2.Y2();
                                    wb7Var.l = pd2Var2.X2();
                                    x = (int) (pd2Var2.getX() + pd2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (pd2Var2.getX() + pd2Var2.getBackgroundDrawableRight());
                                    y = (int) (pd2Var2.getY() + pd2Var2.getPaddingTop() + pd2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (pd2Var2.getY() + pd2Var2.getPaddingTop() + pd2Var2.getBackgroundDrawableBottom());
                                    if ((pd2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= nm.M(10.0f);
                                    }
                                    if ((pd2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += nm.M(10.0f);
                                    }
                                    if (pd2Var2.lb) {
                                        wb7Var.m = pd2Var2;
                                    }
                                    i4 = wb7Var.b;
                                    if (i4 != 0 || y < i4) {
                                        wb7Var.b = y;
                                    }
                                    i5 = wb7Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        wb7Var.d = y2;
                                    }
                                    i6 = wb7Var.a;
                                    if (i6 != 0 || x < i6) {
                                        wb7Var.a = x;
                                    }
                                    i7 = wb7Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        wb7Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    wb7Var.k = pd2Var2.Y2();
                                    wb7Var.l = pd2Var2.X2();
                                    x = (int) (pd2Var2.getX() + pd2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (pd2Var2.getX() + pd2Var2.getBackgroundDrawableRight());
                                    y = (int) (pd2Var2.getY() + pd2Var2.getPaddingTop() + pd2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (pd2Var2.getY() + pd2Var2.getPaddingTop() + pd2Var2.getBackgroundDrawableBottom());
                                    if ((pd2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((pd2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (pd2Var2.lb) {
                                    }
                                    i4 = wb7Var.b;
                                    if (i4 != 0) {
                                    }
                                    wb7Var.b = y;
                                    i5 = wb7Var.d;
                                    if (i5 != 0) {
                                    }
                                    wb7Var.d = y2;
                                    i6 = wb7Var.a;
                                    if (i6 != 0) {
                                    }
                                    wb7Var.a = x;
                                    i7 = wb7Var.c;
                                    if (i7 != 0) {
                                    }
                                    wb7Var.c = x2;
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
                    xb7 xb7Var3 = (xb7) arrayList6.get(i15);
                    if (xb7Var3 == null) {
                        arrayList5 = arrayList6;
                        wd7Var2 = wd7Var3;
                        be7Var = be7Var2;
                        i3 = i15;
                    } else {
                        wb7 wb7Var2 = xb7Var3.m;
                        float a2 = wb7Var2.m.a2(z2);
                        float f3 = wb7Var2.a + a2 + wb7Var2.e;
                        float f4 = wb7Var2.b + wb7Var2.f;
                        float f5 = wb7Var2.g + wb7Var2.c + a2;
                        float f6 = wb7Var2.d + wb7Var2.h;
                        if (f4 < (-nm.M(20.0f))) {
                            f4 = -nm.M(20.0f);
                        }
                        if (f6 > nm.M(20.0f) + wd7Var3.getMeasuredHeight()) {
                            f6 = nm.M(20.0f) + wd7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (wb7Var2.m.getScaleX() == 1.0f && wb7Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            xb7Var = xb7Var3;
                            wd7Var = wd7Var3;
                            canvas2.scale(wb7Var2.m.getScaleX(), wb7Var2.m.getScaleY(), oq1.x(f5, f3, 2.0f, f3), oq1.x(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            xb7Var = xb7Var3;
                            wd7Var = wd7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        wd7Var2 = wd7Var;
                        arrayList5 = arrayList4;
                        be7Var = be7Var2;
                        xb7 xb7Var4 = xb7Var;
                        i3 = i15;
                        wb7Var2.m.L0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, wb7Var2.k, wb7Var2.l, false, 0);
                        wb7Var2.m = null;
                        wb7Var2.o = xb7Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = wd7Var2.getChildAt(i16);
                                if (childAt4 instanceof pd2) {
                                    pd2 pd2Var3 = (pd2) childAt4;
                                    if (pd2Var3.getCurrentMessagesGroup() == xb7Var4) {
                                        int left = pd2Var3.getLeft();
                                        int top = pd2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    wd7Var3 = wd7Var2;
                    be7Var2 = be7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            wd7Var3 = wd7Var3;
            be7Var2 = be7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        wd7 wd7Var4 = wd7Var3;
        be7 be7Var3 = be7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        xb7 xb7Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof pd2) {
                pd2 pd2Var4 = (pd2) childAt5;
                xb7 currentMessagesGroup4 = pd2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    be7Var3.h(pd2Var4.getBoundsLeft(), pd2Var4.getY(), pd2Var4.getBoundsRight(), pd2Var4.getY() + pd2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != xb7Var5) {
                    i2 = i;
                    f = f9;
                }
                xb7Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || wd7Var4.Z1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = wd7Var4.getChildAt(i20);
                    if (childAt6 instanceof pd2) {
                        pd2 pd2Var5 = (pd2) childAt6;
                        if (childAt6.getY() <= wd7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = pd2Var5.getCurrentMessagesGroup()) != null) {
                            wb7 wb7Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || wb7Var3.i) && ((i19 != 0 || !pd2Var5.getMessageObject().Z) && (i19 != 1 || pd2Var5.getMessageObject().Z))) {
                                boolean z5 = pd2Var5.lb;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        wb7Var3.a = 0;
                                        wb7Var3.b = 0;
                                        wb7Var3.c = 0;
                                        wb7Var3.d = 0;
                                        wb7Var3.l = false;
                                        wb7Var3.k = false;
                                        wb7Var3.m = pd2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    wb7Var3.k = pd2Var5.Y2();
                                    wb7Var3.l = pd2Var5.X2();
                                    int x3 = (int) (pd2Var5.getX() + pd2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (pd2Var5.getX() + pd2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (pd2Var5.getY() + pd2Var5.getPaddingTop() + pd2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (pd2Var5.getY() + pd2Var5.getPaddingTop() + pd2Var5.getBackgroundDrawableBottom());
                                    if ((pd2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= nm.M(10.0f);
                                    }
                                    if ((pd2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += nm.M(10.0f);
                                    }
                                    if (pd2Var5.lb) {
                                        wb7Var3.m = pd2Var5;
                                    }
                                    int i22 = wb7Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        wb7Var3.b = y3;
                                    }
                                    int i23 = wb7Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        wb7Var3.d = y4;
                                    }
                                    int i24 = wb7Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        wb7Var3.a = x3;
                                    }
                                    int i25 = wb7Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        wb7Var3.c = x4;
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
                    wb7 wb7Var4 = ((xb7) arrayList2.get(i26)).m;
                    float a22 = wb7Var4.m.a2(true);
                    float f11 = wb7Var4.a + a22 + wb7Var4.e;
                    float f12 = wb7Var4.b + wb7Var4.f;
                    float f13 = wb7Var4.c + a22 + wb7Var4.g;
                    float f14 = wb7Var4.d + wb7Var4.h;
                    if (f12 < (-nm.M(20.0f))) {
                        f12 = -nm.M(20.0f);
                    }
                    if (f14 > nm.M(20.0f) + wd7Var4.getMeasuredHeight()) {
                        f14 = nm.M(20.0f) + wd7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    be7 be7Var4 = be7Var3;
                    be7Var4.h(f11, f12, f13, f15, canvas);
                    be7Var3 = be7Var4;
                    wb7Var4.m = null;
                }
            } else {
                arrayList2 = arrayList7;
            }
            i19++;
            arrayList7 = arrayList2;
        }
        canvas.save();
        float e = this.j3.e(canScrollVertically(-1));
        float e2 = this.k3.e(canScrollVertically(1));
        RectF rectF2 = nm.P;
        rectF2.set(f10, getScrollY(), getWidth(), nm.M(14.0f) + getScrollY());
        cl2 cl2Var = this.l3;
        cl2Var.l(canvas, rectF2, 1, e);
        rectF2.set(f10, (getHeight() + getScrollY()) - nm.M(14.0f), getWidth(), getHeight() + getScrollY());
        cl2Var.l(canvas, rectF2, i18, e2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pd2 pd2Var;
        be7 be7Var = this.m3;
        if (be7Var.w && ((view == (pd2Var = be7Var.T) && pd2Var != null && pd2Var.getCurrentPosition() == null) || view == be7Var.a0)) {
            return false;
        }
        if (!(view instanceof pd2)) {
            return true;
        }
        pd2 pd2Var2 = (pd2) view;
        pd2Var2.setInvalidatesParent(true);
        pd2Var2.T0(canvas);
        canvas.save();
        canvas.translate(pd2Var2.getX(), pd2Var2.getY());
        canvas.scale(pd2Var2.getScaleX(), pd2Var2.getScaleY(), pd2Var2.getPivotX(), pd2Var2.getPivotY());
        if (pd2Var2.M0() && pd2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, pd2Var2.getPaddingTop());
            pd2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(pd2Var2.getX(), pd2Var2.getY() + pd2Var2.getPaddingTop());
        canvas.scale(pd2Var2.getScaleX(), pd2Var2.getScaleY(), pd2Var2.getPivotX(), pd2Var2.getPivotY());
        if (pd2Var2.getCurrentPosition() != null && (((pd2Var2.getCurrentPosition().l & pd2Var2.z()) != 0 && (pd2Var2.getCurrentPosition().l & 1) != 0) || (pd2Var2.getCurrentMessagesGroup() != null && pd2Var2.getCurrentMessagesGroup().i))) {
            pd2Var2.R0(pd2Var2.getAlpha(), canvas, false);
        }
        if (pd2Var2.getCurrentPosition() != null && (((pd2Var2.getCurrentPosition().l & 8) != 0 && (pd2Var2.getCurrentPosition().l & 1) != 0) || (pd2Var2.getCurrentMessagesGroup() != null && pd2Var2.getCurrentMessagesGroup().i))) {
            pd2Var2.s1(canvas, pd2Var2.getAlpha(), null);
            pd2Var2.W0(canvas, pd2Var2.getAlpha());
        }
        if (pd2Var2.getCurrentPosition() != null) {
            pd2Var2.j1(canvas, pd2Var2.getAlpha());
        }
        if (pd2Var2.getCurrentPosition() == null || pd2Var2.getCurrentPosition().h) {
            pd2Var2.D1(pd2Var2.getAlpha(), canvas, true);
        }
        pd2Var2.k1(canvas);
        pd2Var2.getTransitionParams().d();
        canvas.restore();
        pd2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof ae7)) {
                ae7 ae7Var = (ae7) childAt;
                ae7Var.Ye = childAt.getTop();
                ae7Var.Ze = childAt.getBottom();
                ae7Var.af = ae7Var.getMessageObject().j1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        be7 be7Var = this.m3;
        int M = nm.M(be7Var.Q.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = be7Var.c0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((nm.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - nm.M(8.0f)) - be7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(nm.M(12.0f) + (be7Var.s0 ? be7Var.b0 : be7Var.Z.l()), -((nm.M(7.0f) + be7Var.u0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - nm.M(8.0f)) + Math.max(0, be7Var.R - ((getMeasuredWidth() - max) - nm.M((be7Var.S.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
