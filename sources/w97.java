// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w97 extends tb9 {
    public final ArrayList f3;
    public final lm g3;
    public final lm h3;
    public final vn3 i3;
    public final /* synthetic */ aa7 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w97(aa7 aa7Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.j3 = aa7Var;
        this.f3 = new ArrayList(10);
        q53 q53Var = q53.h;
        this.g3 = new lm(this, 0L, 360L, q53Var);
        this.h3 = new lm(this, 0L, 360L, q53Var);
        this.i3 = new vn3((byte) 8);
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
    @Override // tb9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        v77 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        v77 v77Var;
        w97 w97Var;
        w97 w97Var2;
        ArrayList arrayList5;
        aa7 aa7Var;
        int i3;
        v77 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        v77 currentMessagesGroup3;
        aa7 aa7Var2 = this.j3;
        v97 v97Var = aa7Var2.G;
        int measuredHeight = v97Var.getMeasuredHeight();
        w97 w97Var3 = aa7Var2.K;
        int childCount = w97Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = w97Var3.getChildAt(i8);
            if (childAt instanceof yc2) {
                yc2 yc2Var = (yc2) childAt;
                RectF rectF = aoc.h;
                aoc.c(yc2Var, v97Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                yc2Var.D3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, v97Var.getMeasuredWidth(), v97Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, nr7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        v77 v77Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof yc2) && ((currentMessagesGroup3 = ((yc2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != v77Var2)) {
                v77Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || w97Var3.W1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = w97Var3.getChildAt(i14);
                    if (childAt3 instanceof yc2) {
                        yc2 yc2Var2 = (yc2) childAt3;
                        if (childAt3.getY() <= w97Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = yc2Var2.getCurrentMessagesGroup()) != null) {
                            u77 u77Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || u77Var.i) && ((i12 != 0 || !yc2Var2.getMessageObject().Z) && (i12 != z2 || yc2Var2.getMessageObject().Z)))) {
                                boolean z3 = yc2Var2.Ma;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        u77Var.a = r9;
                                        u77Var.b = r9;
                                        u77Var.c = r9;
                                        u77Var.d = r9;
                                        u77Var.l = r9;
                                        u77Var.k = r9;
                                        u77Var.m = yc2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    u77Var.k = yc2Var2.L2();
                                    u77Var.l = yc2Var2.K2();
                                    x = (int) (yc2Var2.getX() + yc2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (yc2Var2.getX() + yc2Var2.getBackgroundDrawableRight());
                                    y = (int) (yc2Var2.getY() + yc2Var2.getPaddingTop() + yc2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (yc2Var2.getY() + yc2Var2.getPaddingTop() + yc2Var2.getBackgroundDrawableBottom());
                                    if ((yc2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= gl.M(10.0f);
                                    }
                                    if ((yc2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += gl.M(10.0f);
                                    }
                                    if (yc2Var2.Ma) {
                                        u77Var.m = yc2Var2;
                                    }
                                    i4 = u77Var.b;
                                    if (i4 != 0 || y < i4) {
                                        u77Var.b = y;
                                    }
                                    i5 = u77Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        u77Var.d = y2;
                                    }
                                    i6 = u77Var.a;
                                    if (i6 != 0 || x < i6) {
                                        u77Var.a = x;
                                    }
                                    i7 = u77Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        u77Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    u77Var.k = yc2Var2.L2();
                                    u77Var.l = yc2Var2.K2();
                                    x = (int) (yc2Var2.getX() + yc2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (yc2Var2.getX() + yc2Var2.getBackgroundDrawableRight());
                                    y = (int) (yc2Var2.getY() + yc2Var2.getPaddingTop() + yc2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (yc2Var2.getY() + yc2Var2.getPaddingTop() + yc2Var2.getBackgroundDrawableBottom());
                                    if ((yc2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((yc2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (yc2Var2.Ma) {
                                    }
                                    i4 = u77Var.b;
                                    if (i4 != 0) {
                                    }
                                    u77Var.b = y;
                                    i5 = u77Var.d;
                                    if (i5 != 0) {
                                    }
                                    u77Var.d = y2;
                                    i6 = u77Var.a;
                                    if (i6 != 0) {
                                    }
                                    u77Var.a = x;
                                    i7 = u77Var.c;
                                    if (i7 != 0) {
                                    }
                                    u77Var.c = x2;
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
                    v77 v77Var3 = (v77) arrayList6.get(i15);
                    if (v77Var3 == null) {
                        arrayList5 = arrayList6;
                        w97Var2 = w97Var3;
                        aa7Var = aa7Var2;
                        i3 = i15;
                    } else {
                        u77 u77Var2 = v77Var3.m;
                        float U1 = u77Var2.m.U1(z2);
                        float f3 = u77Var2.a + U1 + u77Var2.e;
                        float f4 = u77Var2.b + u77Var2.f;
                        float f5 = u77Var2.g + u77Var2.c + U1;
                        float f6 = u77Var2.d + u77Var2.h;
                        if (f4 < (-gl.M(20.0f))) {
                            f4 = -gl.M(20.0f);
                        }
                        if (f6 > gl.M(20.0f) + w97Var3.getMeasuredHeight()) {
                            f6 = gl.M(20.0f) + w97Var3.getMeasuredHeight();
                        }
                        boolean z4 = (u77Var2.m.getScaleX() == 1.0f && u77Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            v77Var = v77Var3;
                            w97Var = w97Var3;
                            canvas2.scale(u77Var2.m.getScaleX(), u77Var2.m.getScaleY(), pp1.z(f5, f3, 2.0f, f3), pp1.z(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            v77Var = v77Var3;
                            w97Var = w97Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        w97Var2 = w97Var;
                        arrayList5 = arrayList4;
                        aa7Var = aa7Var2;
                        v77 v77Var4 = v77Var;
                        i3 = i15;
                        u77Var2.m.K0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, u77Var2.k, u77Var2.l, false, 0);
                        u77Var2.m = null;
                        u77Var2.o = v77Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = w97Var2.getChildAt(i16);
                                if (childAt4 instanceof yc2) {
                                    yc2 yc2Var3 = (yc2) childAt4;
                                    if (yc2Var3.getCurrentMessagesGroup() == v77Var4) {
                                        int left = yc2Var3.getLeft();
                                        int top = yc2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    w97Var3 = w97Var2;
                    aa7Var2 = aa7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            w97Var3 = w97Var3;
            aa7Var2 = aa7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        w97 w97Var4 = w97Var3;
        aa7 aa7Var3 = aa7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        v77 v77Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof yc2) {
                yc2 yc2Var4 = (yc2) childAt5;
                v77 currentMessagesGroup4 = yc2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    aa7Var3.h(yc2Var4.getBoundsLeft(), yc2Var4.getY(), yc2Var4.getBoundsRight(), yc2Var4.getY() + yc2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != v77Var5) {
                    i2 = i;
                    f = f9;
                }
                v77Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || w97Var4.W1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = w97Var4.getChildAt(i20);
                    if (childAt6 instanceof yc2) {
                        yc2 yc2Var5 = (yc2) childAt6;
                        if (childAt6.getY() <= w97Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = yc2Var5.getCurrentMessagesGroup()) != null) {
                            u77 u77Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || u77Var3.i) && ((i19 != 0 || !yc2Var5.getMessageObject().Z) && (i19 != 1 || yc2Var5.getMessageObject().Z))) {
                                boolean z5 = yc2Var5.Ma;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        u77Var3.a = 0;
                                        u77Var3.b = 0;
                                        u77Var3.c = 0;
                                        u77Var3.d = 0;
                                        u77Var3.l = false;
                                        u77Var3.k = false;
                                        u77Var3.m = yc2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    u77Var3.k = yc2Var5.L2();
                                    u77Var3.l = yc2Var5.K2();
                                    int x3 = (int) (yc2Var5.getX() + yc2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (yc2Var5.getX() + yc2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (yc2Var5.getY() + yc2Var5.getPaddingTop() + yc2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (yc2Var5.getY() + yc2Var5.getPaddingTop() + yc2Var5.getBackgroundDrawableBottom());
                                    if ((yc2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= gl.M(10.0f);
                                    }
                                    if ((yc2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += gl.M(10.0f);
                                    }
                                    if (yc2Var5.Ma) {
                                        u77Var3.m = yc2Var5;
                                    }
                                    int i22 = u77Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        u77Var3.b = y3;
                                    }
                                    int i23 = u77Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        u77Var3.d = y4;
                                    }
                                    int i24 = u77Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        u77Var3.a = x3;
                                    }
                                    int i25 = u77Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        u77Var3.c = x4;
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
                    u77 u77Var4 = ((v77) arrayList2.get(i26)).m;
                    float U12 = u77Var4.m.U1(true);
                    float f11 = u77Var4.a + U12 + u77Var4.e;
                    float f12 = u77Var4.b + u77Var4.f;
                    float f13 = u77Var4.c + U12 + u77Var4.g;
                    float f14 = u77Var4.d + u77Var4.h;
                    if (f12 < (-gl.M(20.0f))) {
                        f12 = -gl.M(20.0f);
                    }
                    if (f14 > gl.M(20.0f) + w97Var4.getMeasuredHeight()) {
                        f14 = gl.M(20.0f) + w97Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    aa7 aa7Var4 = aa7Var3;
                    aa7Var4.h(f11, f12, f13, f15, canvas);
                    aa7Var3 = aa7Var4;
                    u77Var4.m = null;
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
        RectF rectF2 = gl.P;
        rectF2.set(f10, getScrollY(), getWidth(), gl.M(14.0f) + getScrollY());
        vn3 vn3Var = this.i3;
        vn3Var.s(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - gl.M(14.0f), getWidth(), getHeight() + getScrollY());
        vn3Var.s(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yc2 yc2Var;
        aa7 aa7Var = this.j3;
        if (aa7Var.w && ((view == (yc2Var = aa7Var.Q) && yc2Var != null && yc2Var.getCurrentPosition() == null) || view == aa7Var.X)) {
            return false;
        }
        if (!(view instanceof yc2)) {
            return true;
        }
        yc2 yc2Var2 = (yc2) view;
        yc2Var2.setInvalidatesParent(true);
        yc2Var2.S0(canvas);
        canvas.save();
        canvas.translate(yc2Var2.getX(), yc2Var2.getY());
        canvas.scale(yc2Var2.getScaleX(), yc2Var2.getScaleY(), yc2Var2.getPivotX(), yc2Var2.getPivotY());
        if (yc2Var2.L0() && yc2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, yc2Var2.getPaddingTop());
            yc2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(yc2Var2.getX(), yc2Var2.getY() + yc2Var2.getPaddingTop());
        canvas.scale(yc2Var2.getScaleX(), yc2Var2.getScaleY(), yc2Var2.getPivotX(), yc2Var2.getPivotY());
        if (yc2Var2.getCurrentPosition() != null && (((yc2Var2.getCurrentPosition().l & yc2Var2.E()) != 0 && (yc2Var2.getCurrentPosition().l & 1) != 0) || (yc2Var2.getCurrentMessagesGroup() != null && yc2Var2.getCurrentMessagesGroup().i))) {
            yc2Var2.Q0(yc2Var2.getAlpha(), canvas, false);
        }
        if (yc2Var2.getCurrentPosition() != null && (((yc2Var2.getCurrentPosition().l & 8) != 0 && (yc2Var2.getCurrentPosition().l & 1) != 0) || (yc2Var2.getCurrentMessagesGroup() != null && yc2Var2.getCurrentMessagesGroup().i))) {
            yc2Var2.q1(canvas, yc2Var2.getAlpha(), null);
            yc2Var2.V0(canvas, yc2Var2.getAlpha());
        }
        if (yc2Var2.getCurrentPosition() != null) {
            yc2Var2.h1(canvas, yc2Var2.getAlpha());
        }
        if (yc2Var2.getCurrentPosition() == null || yc2Var2.getCurrentPosition().h) {
            yc2Var2.A1(yc2Var2.getAlpha(), canvas, true);
        }
        yc2Var2.i1(canvas);
        yc2Var2.getTransitionParams().d();
        canvas.restore();
        yc2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof z97)) {
                z97 z97Var = (z97) childAt;
                z97Var.Md = childAt.getTop();
                z97Var.Nd = childAt.getBottom();
                z97Var.Od = z97Var.getMessageObject().e1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        aa7 aa7Var = this.j3;
        int M = gl.M(aa7Var.N.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = aa7Var.Z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((gl.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - gl.M(8.0f)) - aa7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(gl.M(12.0f) + (aa7Var.p0 ? aa7Var.Y : aa7Var.W.l()), -((gl.M(7.0f) + aa7Var.r0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - gl.M(8.0f)) + Math.max(0, aa7Var.O - ((getMeasuredWidth() - max) - gl.M((aa7Var.P.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
