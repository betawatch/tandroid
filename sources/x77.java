// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class x77 extends mc9 {
    public final ArrayList f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final /* synthetic */ t18 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x77(t18 t18Var, Context context, c87 c87Var) {
        super(context, c87Var);
        this.k3 = t18Var;
        this.f3 = new ArrayList();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ac  */
    @Override // mc9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        float f2;
        boolean z;
        float f3;
        int i3;
        ArrayList arrayList;
        p87 currentMessagesGroup;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        canvas.save();
        this.F1.setEmpty();
        int childCount = getChildCount();
        int i11 = 0;
        p87 p87Var = null;
        while (true) {
            f = 0.0f;
            i = 4;
            i2 = 2;
            f2 = 2.0f;
            z = true;
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 4) {
                if (childAt instanceof md2) {
                    md2 md2Var = (md2) childAt;
                    p87 currentMessagesGroup2 = md2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != p87Var) {
                        m87 currentPosition = md2Var.getCurrentPosition();
                        l77 backgroundDrawable = md2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || md2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) md2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = md2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = md2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof md2) {
                                        md2 md2Var2 = (md2) childAt2;
                                        if (md2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            l77 backgroundDrawable2 = md2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) md2Var2.getY());
                                            int max = Math.max(measuredHeight, md2Var2.getMeasuredHeight() + ((int) md2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = md2Var2.getX() + backgroundDrawable2.h;
                                                f4 = md2Var2.getY() + backgroundDrawable2.i;
                                                f = x;
                                                j = j2;
                                            }
                                            y = min;
                                            measuredHeight = max;
                                        }
                                    }
                                }
                                backgroundDrawable.j = f;
                                backgroundDrawable.k = f4 - y;
                                i10 = measuredHeight - y;
                            }
                            int i13 = i10 + y;
                            canvas.clipRect(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.b = null;
                            backgroundDrawable.a.setColor(wtb.v0(wtb.yd, this.o2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        p87Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof fm1) {
                    fm1 fm1Var = (fm1) childAt;
                    if (fm1Var.T()) {
                        canvas.save();
                        canvas.translate(fm1Var.getX(), fm1Var.getY() + fm1Var.getPaddingTop());
                        canvas.scale(fm1Var.getScaleX(), fm1Var.getScaleY(), fm1Var.getMeasuredWidth() / 2.0f, fm1Var.getMeasuredHeight() / 2.0f);
                        fm1Var.J(canvas, true);
                        fm1Var.M(canvas, true);
                        canvas.restore();
                    }
                }
            }
            i11++;
        }
        int i14 = 0;
        while (i14 < 3) {
            ArrayList arrayList2 = this.j3;
            arrayList2.clear();
            if (i14 != i2 || this.W1) {
                int i15 = 0;
                while (i15 < childCount) {
                    View childAt3 = getChildAt(i15);
                    if (childAt3 instanceof md2) {
                        md2 md2Var3 = (md2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && md2Var3.getVisibility() != i && md2Var3.getVisibility() != 8 && (currentMessagesGroup = md2Var3.getCurrentMessagesGroup()) != null) {
                            o87 o87Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || o87Var.i) && ((i14 != 0 || !md2Var3.getMessageObject().Z) && (i14 != z || md2Var3.getMessageObject().Z)))) {
                                boolean z2 = md2Var3.Pa;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        o87Var.a = 0;
                                        o87Var.b = 0;
                                        o87Var.c = 0;
                                        o87Var.d = 0;
                                        o87Var.l = false;
                                        o87Var.k = false;
                                        o87Var.m = md2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    o87Var.k = md2Var3.L2();
                                    o87Var.l = md2Var3.K2();
                                    backgroundDrawableLeft = md2Var3.getBackgroundDrawableLeft() + md2Var3.getLeft();
                                    backgroundDrawableRight = md2Var3.getBackgroundDrawableRight() + md2Var3.getLeft();
                                    int backgroundDrawableTop = md2Var3.getBackgroundDrawableTop() + md2Var3.getPaddingTop() + md2Var3.getTop();
                                    int backgroundDrawableBottom = md2Var3.getBackgroundDrawableBottom() + md2Var3.getPaddingTop() + md2Var3.getTop();
                                    if ((md2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= pl.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((md2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = pl.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (md2Var3.Pa) {
                                        o87Var.m = md2Var3;
                                    }
                                    i6 = o87Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        o87Var.b = i4;
                                    }
                                    i7 = o87Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        o87Var.d = i5;
                                    }
                                    i8 = o87Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        o87Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = o87Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        o87Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    o87Var.k = md2Var3.L2();
                                    o87Var.l = md2Var3.K2();
                                    backgroundDrawableLeft = md2Var3.getBackgroundDrawableLeft() + md2Var3.getLeft();
                                    backgroundDrawableRight = md2Var3.getBackgroundDrawableRight() + md2Var3.getLeft();
                                    int backgroundDrawableTop2 = md2Var3.getBackgroundDrawableTop() + md2Var3.getPaddingTop() + md2Var3.getTop();
                                    int backgroundDrawableBottom2 = md2Var3.getBackgroundDrawableBottom() + md2Var3.getPaddingTop() + md2Var3.getTop();
                                    if ((md2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((md2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (md2Var3.Pa) {
                                    }
                                    i6 = o87Var.b;
                                    if (i6 != 0) {
                                    }
                                    o87Var.b = i4;
                                    i7 = o87Var.d;
                                    if (i7 != 0) {
                                    }
                                    o87Var.d = i5;
                                    i8 = o87Var.a;
                                    if (i8 != 0) {
                                    }
                                    o87Var.a = backgroundDrawableLeft;
                                    i9 = o87Var.c;
                                    if (i9 != 0) {
                                    }
                                    o87Var.c = backgroundDrawableRight;
                                }
                            }
                        }
                    }
                    i15++;
                    i2 = 2;
                    f = 0.0f;
                }
                int i16 = 0;
                while (i16 < arrayList2.size()) {
                    p87 p87Var2 = (p87) arrayList2.get(i16);
                    o87 o87Var2 = p87Var2.m;
                    float U1 = o87Var2.m.U1(z);
                    float f5 = o87Var2.a + U1 + o87Var2.e;
                    float f6 = o87Var2.b + o87Var2.f;
                    float f7 = o87Var2.g + o87Var2.c + U1;
                    float f8 = o87Var2.d + o87Var2.h;
                    if (!o87Var2.j) {
                        f6 += o87Var2.m.getTranslationY();
                        f8 += o87Var2.m.getTranslationY();
                    }
                    boolean z3 = (o87Var2.m.getScaleX() == 1.0f && o87Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(o87Var2.m.getScaleX(), o87Var2.m.getScaleY(), dq1.z(f7, f5, f2, f5), dq1.z(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    o87Var2.m.K0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, o87Var2.k, o87Var2.l, false, 0);
                    o87Var2.m = null;
                    o87Var2.o = p87Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof md2) {
                                md2 md2Var4 = (md2) childAt4;
                                if (md2Var4.getCurrentMessagesGroup() == p87Var2) {
                                    int left = md2Var4.getLeft();
                                    int top = md2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / f9) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f10) / f9) + (f10 - top));
                                }
                            }
                        }
                    }
                    i16++;
                    arrayList2 = arrayList;
                    f2 = f9;
                    z = true;
                }
                i3 = 2;
            } else {
                i3 = i2;
            }
            i14++;
            i2 = i3;
            f2 = f2;
            z = true;
            f = 0.0f;
            i = 4;
        }
        super.dispatchDraw(canvas);
        ArrayList arrayList3 = this.f3;
        int size = arrayList3.size();
        if (size > 0) {
            for (int i18 = 0; i18 < size; i18++) {
                md2 md2Var5 = (md2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(md2Var5.U1(false) + md2Var5.getLeft(), md2Var5.getY());
                md2Var5.A1(md2Var5.a() ? md2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.g3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                md2 md2Var6 = (md2) arrayList4.get(i19);
                float U12 = md2Var6.U1(false) + md2Var6.getLeft();
                float y2 = md2Var6.getY();
                float alpha = md2Var6.a() ? md2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(U12, y2);
                md2Var6.setInvalidatesParent(true);
                md2Var6.h1(canvas, alpha);
                md2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.h3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                md2 md2Var7 = (md2) arrayList5.get(i20);
                boolean z4 = md2Var7.getCurrentPosition() != null && (md2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = md2Var7.a() ? md2Var7.getAlpha() : 1.0f;
                float U13 = md2Var7.U1(false) + md2Var7.getLeft();
                float y3 = md2Var7.getY();
                canvas.save();
                p87 currentMessagesGroup3 = md2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    o87 o87Var3 = currentMessagesGroup3.m;
                    if (o87Var3.j) {
                        float U14 = md2Var7.U1(true);
                        float f12 = o87Var3.a + U14 + o87Var3.e;
                        float f13 = o87Var3.b + o87Var3.f;
                        float f14 = o87Var3.c + U14 + o87Var3.g;
                        float f15 = o87Var3.d + o87Var3.h;
                        if (!o87Var3.j) {
                            f13 += md2Var7.getTranslationY();
                            f15 += md2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + pl.M(8.0f), f13 + pl.M(8.0f), f14 - pl.M(8.0f), f15 - pl.M(8.0f));
                    }
                }
                if (md2Var7.getTransitionParams().w0) {
                    canvas.translate(U13, y3);
                    md2Var7.setInvalidatesParent(true);
                    md2Var7.Q0(alpha2, canvas, z4);
                    md2Var7.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            f3 = 8.0f;
            arrayList5.clear();
        } else {
            f3 = 8.0f;
        }
        ArrayList arrayList6 = this.i3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            for (int i21 = 0; i21 < size4; i21++) {
                md2 md2Var8 = (md2) arrayList6.get(i21);
                if (md2Var8.getCurrentPosition() == null || (md2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = md2Var8.a() ? md2Var8.getAlpha() : 1.0f;
                    float U15 = md2Var8.U1(false) + md2Var8.getLeft();
                    float y4 = md2Var8.getY();
                    canvas.save();
                    p87 currentMessagesGroup4 = md2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        o87 o87Var4 = currentMessagesGroup4.m;
                        if (o87Var4.j) {
                            float U16 = md2Var8.U1(true);
                            float f16 = o87Var4.a + U16 + o87Var4.e;
                            float f17 = o87Var4.b + o87Var4.f;
                            float f18 = o87Var4.c + U16 + o87Var4.g;
                            float f19 = o87Var4.d + o87Var4.h;
                            if (!o87Var4.j) {
                                f17 += md2Var8.getTranslationY();
                                f19 += md2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + pl.M(f3), f17 + pl.M(f3), f18 - pl.M(f3), f19 - pl.M(f3));
                        }
                    }
                    if (md2Var8.getTransitionParams().w0) {
                        canvas.translate(U15, y4);
                        md2Var8.setInvalidatesParent(true);
                        md2Var8.q1(canvas, alpha3, null);
                        md2Var8.V0(canvas, alpha3);
                        md2Var8.setInvalidatesParent(false);
                        canvas.restore();
                    }
                }
            }
            arrayList6.clear();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x00fd, code lost:
    
        if ((r11 & 1) != 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x00b0, code lost:
    
        if (r7.c != 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a3, code lost:
    
        if (r5.getTransitionParams().x0 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010a  */
    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        md2 md2Var;
        fm1 fm1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        t18 t18Var = this.k3;
        p87 p87Var = t18Var.v0;
        if (view instanceof md2) {
            md2Var = (md2) view;
        } else {
            if (view instanceof fm1) {
                fm1Var = (fm1) view;
                md2Var = null;
                boolean drawChild = super.drawChild(canvas, view, j);
                if (md2Var == null && md2Var.l2()) {
                    canvas.save();
                    canvas.translate(md2Var.getX(), md2Var.getY() + md2Var.getPaddingTop());
                    md2Var.i1(canvas);
                    canvas.restore();
                } else if (fm1Var != null) {
                    canvas.save();
                    canvas.translate(fm1Var.getX(), fm1Var.getY());
                    fm1Var.L(canvas);
                    canvas.restore();
                }
                float f3 = 0.0f;
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (md2Var != null) {
                    md2Var.S0(canvas);
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.restore();
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (md2Var != null) {
                    md2Var.getMessageObject();
                    m87 currentPosition = md2Var.getCurrentPosition();
                    if (currentPosition != null) {
                        if (!currentPosition.h) {
                            if (currentPosition.a == 0) {
                            }
                            if (currentPosition == null || md2Var.getTransitionParams().D0 || md2Var.getTransitionParams().x0) {
                                if (currentPosition != null || (currentPosition.l & md2Var.F()) != 0) {
                                    this.h3.add(md2Var);
                                }
                                if (currentPosition != null) {
                                    int i3 = currentPosition.l;
                                    if ((i3 & 8) != 0) {
                                    }
                                }
                                this.i3.add(md2Var);
                            }
                            avatarImage = md2Var.getAvatarImage();
                            if (avatarImage != null) {
                                boolean z2 = this.W1 || (p87Var != null && p87Var.m.j);
                                int top = z2 ? view.getTop() : (int) view.getY();
                                if (!md2Var.n() || (b2 = t18Var.t0.U(view).b()) < 0) {
                                    f2 = 0.0f;
                                    z = true;
                                } else {
                                    if (p87Var == null || currentPosition == null) {
                                        f2 = 0.0f;
                                        z = true;
                                        i2 = b2 - 1;
                                    } else {
                                        int indexOf = p87Var.e.indexOf(currentPosition);
                                        int size = p87Var.e.size();
                                        z = true;
                                        if ((currentPosition.l & 8) == 0) {
                                            i2 = b2 - 1;
                                            int i4 = indexOf + 1;
                                            while (i4 < size) {
                                                f2 = f3;
                                                if (((m87) p87Var.e.get(i4)).c > currentPosition.d) {
                                                    break;
                                                }
                                                i2--;
                                                i4++;
                                                f3 = f2;
                                            }
                                        } else {
                                            i2 = (b2 - size) + indexOf;
                                        }
                                        f2 = f3;
                                    }
                                    if (L(i2) != null) {
                                        if (view.getTranslationY() != f2) {
                                            canvas.restore();
                                        }
                                        avatarImage.v0(false, false);
                                        return drawChild;
                                    }
                                }
                                float checkBoxTranslation = md2Var.getCheckBoxTranslation() + md2Var.getSlidingOffsetX();
                                int top2 = (int) ((z2 ? view.getTop() : view.getY()) + md2Var.getLayoutHeight() + md2Var.getTransitionParams().j0);
                                int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                                boolean z3 = ((md2Var.n1 || md2Var.o1) && checkBoxTranslation == f2) ? z : false;
                                if (md2Var.M2() || md2Var.getTransitionParams().l2) {
                                    if (md2Var.getTransitionParams().l2) {
                                        float f4 = md2Var.getTransitionParams().L1;
                                        if (!md2Var.M2()) {
                                            f4 = 1.0f - f4;
                                        }
                                        top2 = (int) en4.z(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                                    }
                                } else if (top2 > measuredHeight) {
                                    top2 = measuredHeight;
                                }
                                if (!z2 && view.getTranslationY() != f2) {
                                    canvas.restore();
                                }
                                if (md2Var.j() && (b = U(view).b()) >= 0) {
                                    int i5 = 0;
                                    while (i5 < 20) {
                                        i5++;
                                        if (p87Var != null && currentPosition != null) {
                                            int indexOf2 = p87Var.e.indexOf(currentPosition);
                                            if (indexOf2 < 0) {
                                                break;
                                            }
                                            p87Var.e.size();
                                            if ((currentPosition.l & 4) == 0) {
                                                b++;
                                                int i6 = indexOf2 - 1;
                                                while (i6 >= 0) {
                                                    i = top2;
                                                    if (((m87) p87Var.e.get(i6)).d < currentPosition.c) {
                                                        break;
                                                    }
                                                    b++;
                                                    i6--;
                                                    top2 = i;
                                                }
                                            } else {
                                                b = b + indexOf2 + 1;
                                            }
                                            i = top2;
                                        } else {
                                            i = top2;
                                            b++;
                                        }
                                        pd9 L = L(b);
                                        if (L == null) {
                                            break;
                                        }
                                        View view2 = L.a;
                                        top = view2.getTop();
                                        if (!(view2 instanceof md2)) {
                                            break;
                                        }
                                        md2Var = (md2) view2;
                                        float checkBoxTranslation2 = md2Var.getCheckBoxTranslation() + md2Var.getSlidingOffsetX();
                                        if (z3 && checkBoxTranslation2 > f2) {
                                            checkBoxTranslation = checkBoxTranslation2;
                                        }
                                        if (!md2Var.j()) {
                                            break;
                                        }
                                        top2 = i;
                                    }
                                }
                                i = top2;
                                int M = i - pl.M(42.0f) < top ? pl.M(42.0f) + top : i;
                                if (!md2Var.n()) {
                                    int bottom = z2 ? md2Var.getBottom() : (int) (md2Var.getY() + md2Var.getMeasuredHeight() + md2Var.getTransitionParams().j0);
                                    if (M > bottom) {
                                        M = bottom;
                                    }
                                }
                                canvas.save();
                                if (checkBoxTranslation != f2) {
                                    canvas.translate(checkBoxTranslation, f2);
                                }
                                if (md2Var.getCurrentMessagesGroup() != null && md2Var.getCurrentMessagesGroup().m.j) {
                                    M = (int) (M - md2Var.getTranslationY());
                                }
                                avatarImage.M0 = M - pl.M(40.0f);
                                if (md2Var.a()) {
                                    avatarImage.setAlpha(md2Var.getAlpha());
                                    canvas.scale(md2Var.getScaleX(), md2Var.getScaleY(), md2Var.getPivotX() + md2Var.getX(), md2Var.getY() + (md2Var.getHeight() >> 1));
                                } else {
                                    avatarImage.setAlpha(1.0f);
                                }
                                avatarImage.v0(z, false);
                                avatarImage.h(canvas, null);
                                canvas.restore();
                                if (z2) {
                                    f = 0.0f;
                                } else {
                                    f = 0.0f;
                                    if (view.getTranslationY() != 0.0f) {
                                        canvas.save();
                                    }
                                }
                                if (view.getTranslationY() != f) {
                                    canvas.restore();
                                }
                                return drawChild;
                            }
                        }
                    }
                    if (currentPosition == null || currentPosition.h) {
                        this.f3.add(md2Var);
                    }
                    if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && md2Var.k2()) {
                        this.g3.add(md2Var);
                    }
                    if (currentPosition == null) {
                    }
                    if (currentPosition != null) {
                    }
                    this.h3.add(md2Var);
                    if (currentPosition != null) {
                    }
                    this.i3.add(md2Var);
                    avatarImage = md2Var.getAvatarImage();
                    if (avatarImage != null) {
                    }
                }
                f = 0.0f;
                if (view.getTranslationY() != f) {
                }
                return drawChild;
            }
            md2Var = null;
        }
        fm1Var = null;
        boolean drawChild2 = super.drawChild(canvas, view, j);
        if (md2Var == null) {
        }
        if (fm1Var != null) {
        }
        float f32 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
        }
        if (md2Var != null) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (md2Var != null) {
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild2;
    }
}
