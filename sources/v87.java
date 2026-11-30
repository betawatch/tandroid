// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v87 extends ra9 {
    public final ArrayList f3;
    public final mm g3;
    public final mm h3;
    public final cn3 i3;
    public final /* synthetic */ z87 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v87(z87 z87Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.j3 = z87Var;
        this.f3 = new ArrayList(10);
        v43 v43Var = v43.h;
        this.g3 = new mm(this, 0L, 360L, v43Var);
        this.h3 = new mm(this, 0L, 360L, v43Var);
        this.i3 = new cn3((byte) 8);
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
    @Override // ra9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        v67 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        v67 v67Var;
        v87 v87Var;
        v87 v87Var2;
        ArrayList arrayList5;
        z87 z87Var;
        int i3;
        v67 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        v67 currentMessagesGroup3;
        z87 z87Var2 = this.j3;
        u87 u87Var = z87Var2.G;
        int measuredHeight = u87Var.getMeasuredHeight();
        v87 v87Var3 = z87Var2.K;
        int childCount = v87Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = v87Var3.getChildAt(i8);
            if (childAt instanceof fc2) {
                fc2 fc2Var = (fc2) childAt;
                RectF rectF = xmc.h;
                xmc.c(fc2Var, u87Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                fc2Var.D3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, u87Var.getMeasuredWidth(), u87Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, lq7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        v67 v67Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof fc2) && ((currentMessagesGroup3 = ((fc2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != v67Var2)) {
                v67Var2 = currentMessagesGroup3;
            }
        }
        int i12 = 0;
        while (true) {
            arrayList = this.f3;
            int i13 = 2;
            i = 3;
            if (i12 >= 3) {
                break;
            }
            arrayList.clear();
            if (i12 != 2 || v87Var3.W1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = v87Var3.getChildAt(i14);
                    if (childAt3 instanceof fc2) {
                        fc2 fc2Var2 = (fc2) childAt3;
                        if (childAt3.getY() <= v87Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = fc2Var2.getCurrentMessagesGroup()) != null) {
                            u67 u67Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || u67Var.i) && ((i12 != 0 || !fc2Var2.getMessageObject().Z) && (i12 != z2 || fc2Var2.getMessageObject().Z)))) {
                                boolean z3 = fc2Var2.Ma;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        u67Var.a = r9;
                                        u67Var.b = r9;
                                        u67Var.c = r9;
                                        u67Var.d = r9;
                                        u67Var.l = r9;
                                        u67Var.k = r9;
                                        u67Var.m = fc2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    u67Var.k = fc2Var2.L2();
                                    u67Var.l = fc2Var2.K2();
                                    x = (int) (fc2Var2.getX() + fc2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (fc2Var2.getX() + fc2Var2.getBackgroundDrawableRight());
                                    y = (int) (fc2Var2.getY() + fc2Var2.getPaddingTop() + fc2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (fc2Var2.getY() + fc2Var2.getPaddingTop() + fc2Var2.getBackgroundDrawableBottom());
                                    if ((fc2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= hl.M(10.0f);
                                    }
                                    if ((fc2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += hl.M(10.0f);
                                    }
                                    if (fc2Var2.Ma) {
                                        u67Var.m = fc2Var2;
                                    }
                                    i4 = u67Var.b;
                                    if (i4 != 0 || y < i4) {
                                        u67Var.b = y;
                                    }
                                    i5 = u67Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        u67Var.d = y2;
                                    }
                                    i6 = u67Var.a;
                                    if (i6 != 0 || x < i6) {
                                        u67Var.a = x;
                                    }
                                    i7 = u67Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        u67Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    u67Var.k = fc2Var2.L2();
                                    u67Var.l = fc2Var2.K2();
                                    x = (int) (fc2Var2.getX() + fc2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (fc2Var2.getX() + fc2Var2.getBackgroundDrawableRight());
                                    y = (int) (fc2Var2.getY() + fc2Var2.getPaddingTop() + fc2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (fc2Var2.getY() + fc2Var2.getPaddingTop() + fc2Var2.getBackgroundDrawableBottom());
                                    if ((fc2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((fc2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (fc2Var2.Ma) {
                                    }
                                    i4 = u67Var.b;
                                    if (i4 != 0) {
                                    }
                                    u67Var.b = y;
                                    i5 = u67Var.d;
                                    if (i5 != 0) {
                                    }
                                    u67Var.d = y2;
                                    i6 = u67Var.a;
                                    if (i6 != 0) {
                                    }
                                    u67Var.a = x;
                                    i7 = u67Var.c;
                                    if (i7 != 0) {
                                    }
                                    u67Var.c = x2;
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
                    v67 v67Var3 = (v67) arrayList6.get(i15);
                    if (v67Var3 == null) {
                        arrayList5 = arrayList6;
                        v87Var2 = v87Var3;
                        z87Var = z87Var2;
                        i3 = i15;
                    } else {
                        u67 u67Var2 = v67Var3.m;
                        float U1 = u67Var2.m.U1(z2);
                        float f3 = u67Var2.a + U1 + u67Var2.e;
                        float f4 = u67Var2.b + u67Var2.f;
                        float f5 = u67Var2.g + u67Var2.c + U1;
                        float f6 = u67Var2.d + u67Var2.h;
                        if (f4 < (-hl.M(20.0f))) {
                            f4 = -hl.M(20.0f);
                        }
                        if (f6 > hl.M(20.0f) + v87Var3.getMeasuredHeight()) {
                            f6 = hl.M(20.0f) + v87Var3.getMeasuredHeight();
                        }
                        boolean z4 = (u67Var2.m.getScaleX() == 1.0f && u67Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            v67Var = v67Var3;
                            v87Var = v87Var3;
                            canvas2.scale(u67Var2.m.getScaleX(), u67Var2.m.getScaleY(), dp1.z(f5, f3, 2.0f, f3), dp1.z(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            v67Var = v67Var3;
                            v87Var = v87Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        v87Var2 = v87Var;
                        arrayList5 = arrayList4;
                        z87Var = z87Var2;
                        v67 v67Var4 = v67Var;
                        i3 = i15;
                        u67Var2.m.K0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, u67Var2.k, u67Var2.l, false, 0);
                        u67Var2.m = null;
                        u67Var2.o = v67Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = v87Var2.getChildAt(i16);
                                if (childAt4 instanceof fc2) {
                                    fc2 fc2Var3 = (fc2) childAt4;
                                    if (fc2Var3.getCurrentMessagesGroup() == v67Var4) {
                                        int left = fc2Var3.getLeft();
                                        int top = fc2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    v87Var3 = v87Var2;
                    z87Var2 = z87Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            v87Var3 = v87Var3;
            z87Var2 = z87Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        v87 v87Var4 = v87Var3;
        z87 z87Var3 = z87Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        v67 v67Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof fc2) {
                fc2 fc2Var4 = (fc2) childAt5;
                v67 currentMessagesGroup4 = fc2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    z87Var3.h(fc2Var4.getBoundsLeft(), fc2Var4.getY(), fc2Var4.getBoundsRight(), fc2Var4.getY() + fc2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != v67Var5) {
                    i2 = i;
                    f = f9;
                }
                v67Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || v87Var4.W1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = v87Var4.getChildAt(i20);
                    if (childAt6 instanceof fc2) {
                        fc2 fc2Var5 = (fc2) childAt6;
                        if (childAt6.getY() <= v87Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = fc2Var5.getCurrentMessagesGroup()) != null) {
                            u67 u67Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || u67Var3.i) && ((i19 != 0 || !fc2Var5.getMessageObject().Z) && (i19 != 1 || fc2Var5.getMessageObject().Z))) {
                                boolean z5 = fc2Var5.Ma;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        u67Var3.a = 0;
                                        u67Var3.b = 0;
                                        u67Var3.c = 0;
                                        u67Var3.d = 0;
                                        u67Var3.l = false;
                                        u67Var3.k = false;
                                        u67Var3.m = fc2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    u67Var3.k = fc2Var5.L2();
                                    u67Var3.l = fc2Var5.K2();
                                    int x3 = (int) (fc2Var5.getX() + fc2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (fc2Var5.getX() + fc2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (fc2Var5.getY() + fc2Var5.getPaddingTop() + fc2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (fc2Var5.getY() + fc2Var5.getPaddingTop() + fc2Var5.getBackgroundDrawableBottom());
                                    if ((fc2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= hl.M(10.0f);
                                    }
                                    if ((fc2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += hl.M(10.0f);
                                    }
                                    if (fc2Var5.Ma) {
                                        u67Var3.m = fc2Var5;
                                    }
                                    int i22 = u67Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        u67Var3.b = y3;
                                    }
                                    int i23 = u67Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        u67Var3.d = y4;
                                    }
                                    int i24 = u67Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        u67Var3.a = x3;
                                    }
                                    int i25 = u67Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        u67Var3.c = x4;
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
                    u67 u67Var4 = ((v67) arrayList2.get(i26)).m;
                    float U12 = u67Var4.m.U1(true);
                    float f11 = u67Var4.a + U12 + u67Var4.e;
                    float f12 = u67Var4.b + u67Var4.f;
                    float f13 = u67Var4.c + U12 + u67Var4.g;
                    float f14 = u67Var4.d + u67Var4.h;
                    if (f12 < (-hl.M(20.0f))) {
                        f12 = -hl.M(20.0f);
                    }
                    if (f14 > hl.M(20.0f) + v87Var4.getMeasuredHeight()) {
                        f14 = hl.M(20.0f) + v87Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    z87 z87Var4 = z87Var3;
                    z87Var4.h(f11, f12, f13, f15, canvas);
                    z87Var3 = z87Var4;
                    u67Var4.m = null;
                }
            } else {
                arrayList2 = arrayList7;
            }
            i19++;
            arrayList7 = arrayList2;
        }
        canvas.save();
        float d = this.g3.d(canScrollVertically(-1));
        float d2 = this.h3.d(canScrollVertically(1));
        RectF rectF2 = hl.P;
        rectF2.set(f10, getScrollY(), getWidth(), hl.M(14.0f) + getScrollY());
        cn3 cn3Var = this.i3;
        cn3Var.r(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - hl.M(14.0f), getWidth(), getHeight() + getScrollY());
        cn3Var.r(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fc2 fc2Var;
        z87 z87Var = this.j3;
        if (z87Var.w && ((view == (fc2Var = z87Var.Q) && fc2Var != null && fc2Var.getCurrentPosition() == null) || view == z87Var.X)) {
            return false;
        }
        if (!(view instanceof fc2)) {
            return true;
        }
        fc2 fc2Var2 = (fc2) view;
        fc2Var2.setInvalidatesParent(true);
        fc2Var2.S0(canvas);
        canvas.save();
        canvas.translate(fc2Var2.getX(), fc2Var2.getY());
        canvas.scale(fc2Var2.getScaleX(), fc2Var2.getScaleY(), fc2Var2.getPivotX(), fc2Var2.getPivotY());
        if (fc2Var2.L0() && fc2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, fc2Var2.getPaddingTop());
            fc2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(fc2Var2.getX(), fc2Var2.getY() + fc2Var2.getPaddingTop());
        canvas.scale(fc2Var2.getScaleX(), fc2Var2.getScaleY(), fc2Var2.getPivotX(), fc2Var2.getPivotY());
        if (fc2Var2.getCurrentPosition() != null && (((fc2Var2.getCurrentPosition().l & fc2Var2.F()) != 0 && (fc2Var2.getCurrentPosition().l & 1) != 0) || (fc2Var2.getCurrentMessagesGroup() != null && fc2Var2.getCurrentMessagesGroup().i))) {
            fc2Var2.Q0(fc2Var2.getAlpha(), canvas, false);
        }
        if (fc2Var2.getCurrentPosition() != null && (((fc2Var2.getCurrentPosition().l & 8) != 0 && (fc2Var2.getCurrentPosition().l & 1) != 0) || (fc2Var2.getCurrentMessagesGroup() != null && fc2Var2.getCurrentMessagesGroup().i))) {
            fc2Var2.q1(canvas, fc2Var2.getAlpha(), null);
            fc2Var2.V0(canvas, fc2Var2.getAlpha());
        }
        if (fc2Var2.getCurrentPosition() != null) {
            fc2Var2.h1(canvas, fc2Var2.getAlpha());
        }
        if (fc2Var2.getCurrentPosition() == null || fc2Var2.getCurrentPosition().h) {
            fc2Var2.A1(fc2Var2.getAlpha(), canvas, true);
        }
        fc2Var2.i1(canvas);
        fc2Var2.getTransitionParams().d();
        canvas.restore();
        fc2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof y87)) {
                y87 y87Var = (y87) childAt;
                y87Var.Md = childAt.getTop();
                y87Var.Nd = childAt.getBottom();
                y87Var.Od = y87Var.getMessageObject().e1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        z87 z87Var = this.j3;
        int M = hl.M(z87Var.N.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = z87Var.Z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((hl.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - hl.M(8.0f)) - z87Var.d.b), TLObject.FLAG_31));
        int max = Math.max(hl.M(12.0f) + (z87Var.p0 ? z87Var.Y : z87Var.W.l()), -((hl.M(7.0f) + z87Var.r0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - hl.M(8.0f)) + Math.max(0, z87Var.O - ((getMeasuredWidth() - max) - hl.M((z87Var.P.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
