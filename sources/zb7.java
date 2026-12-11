// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zb7 extends ye9 {
    public final ArrayList g3;
    public final fn h3;
    public final fn i3;
    public final wo3 j3;
    public final /* synthetic */ dc7 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb7(dc7 dc7Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.k3 = dc7Var;
        this.g3 = new ArrayList(10);
        r63 r63Var = r63.h;
        this.h3 = new fn(this, 0L, 360L, r63Var);
        this.i3 = new fn(this, 0L, 360L, r63Var);
        this.j3 = new wo3((byte) 8);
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
    @Override // ye9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        x97 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        x97 x97Var;
        zb7 zb7Var;
        zb7 zb7Var2;
        ArrayList arrayList5;
        dc7 dc7Var;
        int i3;
        x97 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        x97 currentMessagesGroup3;
        dc7 dc7Var2 = this.k3;
        yb7 yb7Var = dc7Var2.G;
        int measuredHeight = yb7Var.getMeasuredHeight();
        zb7 zb7Var3 = dc7Var2.K;
        int childCount = zb7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = zb7Var3.getChildAt(i8);
            if (childAt instanceof td2) {
                td2 td2Var = (td2) childAt;
                RectF rectF = frc.h;
                frc.c(td2Var, yb7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                td2Var.F3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, yb7Var.getMeasuredWidth(), yb7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, ru7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        x97 x97Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof td2) && ((currentMessagesGroup3 = ((td2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != x97Var2)) {
                x97Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || zb7Var3.W1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = zb7Var3.getChildAt(i14);
                    if (childAt3 instanceof td2) {
                        td2 td2Var2 = (td2) childAt3;
                        if (childAt3.getY() <= zb7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = td2Var2.getCurrentMessagesGroup()) != null) {
                            w97 w97Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || w97Var.i) && ((i12 != 0 || !td2Var2.getMessageObject().Z) && (i12 != z2 || td2Var2.getMessageObject().Z)))) {
                                boolean z3 = td2Var2.Oa;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        w97Var.a = r9;
                                        w97Var.b = r9;
                                        w97Var.c = r9;
                                        w97Var.d = r9;
                                        w97Var.l = r9;
                                        w97Var.k = r9;
                                        w97Var.m = td2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    w97Var.k = td2Var2.N2();
                                    w97Var.l = td2Var2.M2();
                                    x = (int) (td2Var2.getX() + td2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (td2Var2.getX() + td2Var2.getBackgroundDrawableRight());
                                    y = (int) (td2Var2.getY() + td2Var2.getPaddingTop() + td2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (td2Var2.getY() + td2Var2.getPaddingTop() + td2Var2.getBackgroundDrawableBottom());
                                    if ((td2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= am.M(10.0f);
                                    }
                                    if ((td2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += am.M(10.0f);
                                    }
                                    if (td2Var2.Oa) {
                                        w97Var.m = td2Var2;
                                    }
                                    i4 = w97Var.b;
                                    if (i4 != 0 || y < i4) {
                                        w97Var.b = y;
                                    }
                                    i5 = w97Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        w97Var.d = y2;
                                    }
                                    i6 = w97Var.a;
                                    if (i6 != 0 || x < i6) {
                                        w97Var.a = x;
                                    }
                                    i7 = w97Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        w97Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    w97Var.k = td2Var2.N2();
                                    w97Var.l = td2Var2.M2();
                                    x = (int) (td2Var2.getX() + td2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (td2Var2.getX() + td2Var2.getBackgroundDrawableRight());
                                    y = (int) (td2Var2.getY() + td2Var2.getPaddingTop() + td2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (td2Var2.getY() + td2Var2.getPaddingTop() + td2Var2.getBackgroundDrawableBottom());
                                    if ((td2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((td2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (td2Var2.Oa) {
                                    }
                                    i4 = w97Var.b;
                                    if (i4 != 0) {
                                    }
                                    w97Var.b = y;
                                    i5 = w97Var.d;
                                    if (i5 != 0) {
                                    }
                                    w97Var.d = y2;
                                    i6 = w97Var.a;
                                    if (i6 != 0) {
                                    }
                                    w97Var.a = x;
                                    i7 = w97Var.c;
                                    if (i7 != 0) {
                                    }
                                    w97Var.c = x2;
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
                    x97 x97Var3 = (x97) arrayList6.get(i15);
                    if (x97Var3 == null) {
                        arrayList5 = arrayList6;
                        zb7Var2 = zb7Var3;
                        dc7Var = dc7Var2;
                        i3 = i15;
                    } else {
                        w97 w97Var2 = x97Var3.m;
                        float W1 = w97Var2.m.W1(z2);
                        float f3 = w97Var2.a + W1 + w97Var2.e;
                        float f4 = w97Var2.b + w97Var2.f;
                        float f5 = w97Var2.g + w97Var2.c + W1;
                        float f6 = w97Var2.d + w97Var2.h;
                        if (f4 < (-am.M(20.0f))) {
                            f4 = -am.M(20.0f);
                        }
                        if (f6 > am.M(20.0f) + zb7Var3.getMeasuredHeight()) {
                            f6 = am.M(20.0f) + zb7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (w97Var2.m.getScaleX() == 1.0f && w97Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            x97Var = x97Var3;
                            zb7Var = zb7Var3;
                            canvas2.scale(w97Var2.m.getScaleX(), w97Var2.m.getScaleY(), kq1.y(f5, f3, 2.0f, f3), kq1.y(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            x97Var = x97Var3;
                            zb7Var = zb7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        zb7Var2 = zb7Var;
                        arrayList5 = arrayList4;
                        dc7Var = dc7Var2;
                        x97 x97Var4 = x97Var;
                        i3 = i15;
                        w97Var2.m.L0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, w97Var2.k, w97Var2.l, false, 0);
                        w97Var2.m = null;
                        w97Var2.o = x97Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = zb7Var2.getChildAt(i16);
                                if (childAt4 instanceof td2) {
                                    td2 td2Var3 = (td2) childAt4;
                                    if (td2Var3.getCurrentMessagesGroup() == x97Var4) {
                                        int left = td2Var3.getLeft();
                                        int top = td2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    zb7Var3 = zb7Var2;
                    dc7Var2 = dc7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            zb7Var3 = zb7Var3;
            dc7Var2 = dc7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        zb7 zb7Var4 = zb7Var3;
        dc7 dc7Var3 = dc7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        x97 x97Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof td2) {
                td2 td2Var4 = (td2) childAt5;
                x97 currentMessagesGroup4 = td2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    dc7Var3.h(td2Var4.getBoundsLeft(), td2Var4.getY(), td2Var4.getBoundsRight(), td2Var4.getY() + td2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != x97Var5) {
                    i2 = i;
                    f = f9;
                }
                x97Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || zb7Var4.W1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = zb7Var4.getChildAt(i20);
                    if (childAt6 instanceof td2) {
                        td2 td2Var5 = (td2) childAt6;
                        if (childAt6.getY() <= zb7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = td2Var5.getCurrentMessagesGroup()) != null) {
                            w97 w97Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || w97Var3.i) && ((i19 != 0 || !td2Var5.getMessageObject().Z) && (i19 != 1 || td2Var5.getMessageObject().Z))) {
                                boolean z5 = td2Var5.Oa;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        w97Var3.a = 0;
                                        w97Var3.b = 0;
                                        w97Var3.c = 0;
                                        w97Var3.d = 0;
                                        w97Var3.l = false;
                                        w97Var3.k = false;
                                        w97Var3.m = td2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    w97Var3.k = td2Var5.N2();
                                    w97Var3.l = td2Var5.M2();
                                    int x3 = (int) (td2Var5.getX() + td2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (td2Var5.getX() + td2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (td2Var5.getY() + td2Var5.getPaddingTop() + td2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (td2Var5.getY() + td2Var5.getPaddingTop() + td2Var5.getBackgroundDrawableBottom());
                                    if ((td2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= am.M(10.0f);
                                    }
                                    if ((td2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += am.M(10.0f);
                                    }
                                    if (td2Var5.Oa) {
                                        w97Var3.m = td2Var5;
                                    }
                                    int i22 = w97Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        w97Var3.b = y3;
                                    }
                                    int i23 = w97Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        w97Var3.d = y4;
                                    }
                                    int i24 = w97Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        w97Var3.a = x3;
                                    }
                                    int i25 = w97Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        w97Var3.c = x4;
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
                    w97 w97Var4 = ((x97) arrayList2.get(i26)).m;
                    float W12 = w97Var4.m.W1(true);
                    float f11 = w97Var4.a + W12 + w97Var4.e;
                    float f12 = w97Var4.b + w97Var4.f;
                    float f13 = w97Var4.c + W12 + w97Var4.g;
                    float f14 = w97Var4.d + w97Var4.h;
                    if (f12 < (-am.M(20.0f))) {
                        f12 = -am.M(20.0f);
                    }
                    if (f14 > am.M(20.0f) + zb7Var4.getMeasuredHeight()) {
                        f14 = am.M(20.0f) + zb7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    dc7 dc7Var4 = dc7Var3;
                    dc7Var4.h(f11, f12, f13, f15, canvas);
                    dc7Var3 = dc7Var4;
                    w97Var4.m = null;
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
        RectF rectF2 = am.P;
        rectF2.set(f10, getScrollY(), getWidth(), am.M(14.0f) + getScrollY());
        wo3 wo3Var = this.j3;
        wo3Var.r(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - am.M(14.0f), getWidth(), getHeight() + getScrollY());
        wo3Var.r(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        td2 td2Var;
        dc7 dc7Var = this.k3;
        if (dc7Var.w && ((view == (td2Var = dc7Var.Q) && td2Var != null && td2Var.getCurrentPosition() == null) || view == dc7Var.X)) {
            return false;
        }
        if (!(view instanceof td2)) {
            return true;
        }
        td2 td2Var2 = (td2) view;
        td2Var2.setInvalidatesParent(true);
        td2Var2.T0(canvas);
        canvas.save();
        canvas.translate(td2Var2.getX(), td2Var2.getY());
        canvas.scale(td2Var2.getScaleX(), td2Var2.getScaleY(), td2Var2.getPivotX(), td2Var2.getPivotY());
        if (td2Var2.M0() && td2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, td2Var2.getPaddingTop());
            td2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(td2Var2.getX(), td2Var2.getY() + td2Var2.getPaddingTop());
        canvas.scale(td2Var2.getScaleX(), td2Var2.getScaleY(), td2Var2.getPivotX(), td2Var2.getPivotY());
        if (td2Var2.getCurrentPosition() != null && (((td2Var2.getCurrentPosition().l & td2Var2.B()) != 0 && (td2Var2.getCurrentPosition().l & 1) != 0) || (td2Var2.getCurrentMessagesGroup() != null && td2Var2.getCurrentMessagesGroup().i))) {
            td2Var2.R0(td2Var2.getAlpha(), canvas, false);
        }
        if (td2Var2.getCurrentPosition() != null && (((td2Var2.getCurrentPosition().l & 8) != 0 && (td2Var2.getCurrentPosition().l & 1) != 0) || (td2Var2.getCurrentMessagesGroup() != null && td2Var2.getCurrentMessagesGroup().i))) {
            td2Var2.r1(canvas, td2Var2.getAlpha(), null);
            td2Var2.W0(canvas, td2Var2.getAlpha());
        }
        if (td2Var2.getCurrentPosition() != null) {
            td2Var2.i1(canvas, td2Var2.getAlpha());
        }
        if (td2Var2.getCurrentPosition() == null || td2Var2.getCurrentPosition().h) {
            td2Var2.B1(td2Var2.getAlpha(), canvas, true);
        }
        td2Var2.j1(canvas);
        td2Var2.getTransitionParams().d();
        canvas.restore();
        td2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof cc7)) {
                cc7 cc7Var = (cc7) childAt;
                cc7Var.Yd = childAt.getTop();
                cc7Var.Zd = childAt.getBottom();
                cc7Var.ae = cc7Var.getMessageObject().f1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        dc7 dc7Var = this.k3;
        int M = am.M(dc7Var.N.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = dc7Var.Z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((am.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - am.M(8.0f)) - dc7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(am.M(12.0f) + (dc7Var.p0 ? dc7Var.Y : dc7Var.W.l()), -((am.M(7.0f) + dc7Var.r0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - am.M(8.0f)) + Math.max(0, dc7Var.O - ((getMeasuredWidth() - max) - am.M((dc7Var.P.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
