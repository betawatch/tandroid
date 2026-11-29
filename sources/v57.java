// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v57 extends u99 {
    public final ArrayList f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final /* synthetic */ cz7 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v57(cz7 cz7Var, Context context, a67 a67Var) {
        super(context, a67Var);
        this.k3 = cz7Var;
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
    @Override // u99, android.view.ViewGroup, android.view.View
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
        n67 currentMessagesGroup;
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
        n67 n67Var = null;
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
                if (childAt instanceof bd2) {
                    bd2 bd2Var = (bd2) childAt;
                    n67 currentMessagesGroup2 = bd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != n67Var) {
                        k67 currentPosition = bd2Var.getCurrentPosition();
                        k57 backgroundDrawable = bd2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || bd2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) bd2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = bd2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = bd2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof bd2) {
                                        bd2 bd2Var2 = (bd2) childAt2;
                                        if (bd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            k57 backgroundDrawable2 = bd2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) bd2Var2.getY());
                                            int max = Math.max(measuredHeight, bd2Var2.getMeasuredHeight() + ((int) bd2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = bd2Var2.getX() + backgroundDrawable2.h;
                                                f4 = bd2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(brb.v0(brb.yd, this.o2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        n67Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof dm1) {
                    dm1 dm1Var = (dm1) childAt;
                    if (dm1Var.S()) {
                        canvas.save();
                        canvas.translate(dm1Var.getX(), dm1Var.getY() + dm1Var.getPaddingTop());
                        canvas.scale(dm1Var.getScaleX(), dm1Var.getScaleY(), dm1Var.getMeasuredWidth() / 2.0f, dm1Var.getMeasuredHeight() / 2.0f);
                        dm1Var.I(canvas, true);
                        dm1Var.L(canvas, true);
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
                    if (childAt3 instanceof bd2) {
                        bd2 bd2Var3 = (bd2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && bd2Var3.getVisibility() != i && bd2Var3.getVisibility() != 8 && (currentMessagesGroup = bd2Var3.getCurrentMessagesGroup()) != null) {
                            m67 m67Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || m67Var.i) && ((i14 != 0 || !bd2Var3.getMessageObject().Z) && (i14 != z || bd2Var3.getMessageObject().Z)))) {
                                boolean z2 = bd2Var3.Ma;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        m67Var.a = 0;
                                        m67Var.b = 0;
                                        m67Var.c = 0;
                                        m67Var.d = 0;
                                        m67Var.l = false;
                                        m67Var.k = false;
                                        m67Var.m = bd2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    m67Var.k = bd2Var3.L2();
                                    m67Var.l = bd2Var3.K2();
                                    backgroundDrawableLeft = bd2Var3.getBackgroundDrawableLeft() + bd2Var3.getLeft();
                                    backgroundDrawableRight = bd2Var3.getBackgroundDrawableRight() + bd2Var3.getLeft();
                                    int backgroundDrawableTop = bd2Var3.getBackgroundDrawableTop() + bd2Var3.getPaddingTop() + bd2Var3.getTop();
                                    int backgroundDrawableBottom = bd2Var3.getBackgroundDrawableBottom() + bd2Var3.getPaddingTop() + bd2Var3.getTop();
                                    if ((bd2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= hm.L(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((bd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = hm.L(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (bd2Var3.Ma) {
                                        m67Var.m = bd2Var3;
                                    }
                                    i6 = m67Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        m67Var.b = i4;
                                    }
                                    i7 = m67Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        m67Var.d = i5;
                                    }
                                    i8 = m67Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        m67Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = m67Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        m67Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    m67Var.k = bd2Var3.L2();
                                    m67Var.l = bd2Var3.K2();
                                    backgroundDrawableLeft = bd2Var3.getBackgroundDrawableLeft() + bd2Var3.getLeft();
                                    backgroundDrawableRight = bd2Var3.getBackgroundDrawableRight() + bd2Var3.getLeft();
                                    int backgroundDrawableTop2 = bd2Var3.getBackgroundDrawableTop() + bd2Var3.getPaddingTop() + bd2Var3.getTop();
                                    int backgroundDrawableBottom2 = bd2Var3.getBackgroundDrawableBottom() + bd2Var3.getPaddingTop() + bd2Var3.getTop();
                                    if ((bd2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((bd2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (bd2Var3.Ma) {
                                    }
                                    i6 = m67Var.b;
                                    if (i6 != 0) {
                                    }
                                    m67Var.b = i4;
                                    i7 = m67Var.d;
                                    if (i7 != 0) {
                                    }
                                    m67Var.d = i5;
                                    i8 = m67Var.a;
                                    if (i8 != 0) {
                                    }
                                    m67Var.a = backgroundDrawableLeft;
                                    i9 = m67Var.c;
                                    if (i9 != 0) {
                                    }
                                    m67Var.c = backgroundDrawableRight;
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
                    n67 n67Var2 = (n67) arrayList2.get(i16);
                    m67 m67Var2 = n67Var2.m;
                    float U1 = m67Var2.m.U1(z);
                    float f5 = m67Var2.a + U1 + m67Var2.e;
                    float f6 = m67Var2.b + m67Var2.f;
                    float f7 = m67Var2.g + m67Var2.c + U1;
                    float f8 = m67Var2.d + m67Var2.h;
                    if (!m67Var2.j) {
                        f6 += m67Var2.m.getTranslationY();
                        f8 += m67Var2.m.getTranslationY();
                    }
                    boolean z3 = (m67Var2.m.getScaleX() == 1.0f && m67Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(m67Var2.m.getScaleX(), m67Var2.m.getScaleY(), bq1.z(f7, f5, f2, f5), bq1.z(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    m67Var2.m.K0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, m67Var2.k, m67Var2.l, false, 0);
                    m67Var2.m = null;
                    m67Var2.o = n67Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof bd2) {
                                bd2 bd2Var4 = (bd2) childAt4;
                                if (bd2Var4.getCurrentMessagesGroup() == n67Var2) {
                                    int left = bd2Var4.getLeft();
                                    int top = bd2Var4.getTop();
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
                bd2 bd2Var5 = (bd2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(bd2Var5.U1(false) + bd2Var5.getLeft(), bd2Var5.getY());
                bd2Var5.A1(bd2Var5.a() ? bd2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.g3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                bd2 bd2Var6 = (bd2) arrayList4.get(i19);
                float U12 = bd2Var6.U1(false) + bd2Var6.getLeft();
                float y2 = bd2Var6.getY();
                float alpha = bd2Var6.a() ? bd2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(U12, y2);
                bd2Var6.setInvalidatesParent(true);
                bd2Var6.h1(canvas, alpha);
                bd2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.h3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                bd2 bd2Var7 = (bd2) arrayList5.get(i20);
                boolean z4 = bd2Var7.getCurrentPosition() != null && (bd2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = bd2Var7.a() ? bd2Var7.getAlpha() : 1.0f;
                float U13 = bd2Var7.U1(false) + bd2Var7.getLeft();
                float y3 = bd2Var7.getY();
                canvas.save();
                n67 currentMessagesGroup3 = bd2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    m67 m67Var3 = currentMessagesGroup3.m;
                    if (m67Var3.j) {
                        float U14 = bd2Var7.U1(true);
                        float f12 = m67Var3.a + U14 + m67Var3.e;
                        float f13 = m67Var3.b + m67Var3.f;
                        float f14 = m67Var3.c + U14 + m67Var3.g;
                        float f15 = m67Var3.d + m67Var3.h;
                        if (!m67Var3.j) {
                            f13 += bd2Var7.getTranslationY();
                            f15 += bd2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + hm.L(8.0f), f13 + hm.L(8.0f), f14 - hm.L(8.0f), f15 - hm.L(8.0f));
                    }
                }
                if (bd2Var7.getTransitionParams().w0) {
                    canvas.translate(U13, y3);
                    bd2Var7.setInvalidatesParent(true);
                    bd2Var7.Q0(alpha2, canvas, z4);
                    bd2Var7.setInvalidatesParent(false);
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
                bd2 bd2Var8 = (bd2) arrayList6.get(i21);
                if (bd2Var8.getCurrentPosition() == null || (bd2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = bd2Var8.a() ? bd2Var8.getAlpha() : 1.0f;
                    float U15 = bd2Var8.U1(false) + bd2Var8.getLeft();
                    float y4 = bd2Var8.getY();
                    canvas.save();
                    n67 currentMessagesGroup4 = bd2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        m67 m67Var4 = currentMessagesGroup4.m;
                        if (m67Var4.j) {
                            float U16 = bd2Var8.U1(true);
                            float f16 = m67Var4.a + U16 + m67Var4.e;
                            float f17 = m67Var4.b + m67Var4.f;
                            float f18 = m67Var4.c + U16 + m67Var4.g;
                            float f19 = m67Var4.d + m67Var4.h;
                            if (!m67Var4.j) {
                                f17 += bd2Var8.getTranslationY();
                                f19 += bd2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + hm.L(f3), f17 + hm.L(f3), f18 - hm.L(f3), f19 - hm.L(f3));
                        }
                    }
                    if (bd2Var8.getTransitionParams().w0) {
                        canvas.translate(U15, y4);
                        bd2Var8.setInvalidatesParent(true);
                        bd2Var8.q1(canvas, alpha3, null);
                        bd2Var8.V0(canvas, alpha3);
                        bd2Var8.setInvalidatesParent(false);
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
    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bd2 bd2Var;
        dm1 dm1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        cz7 cz7Var = this.k3;
        n67 n67Var = cz7Var.v0;
        if (view instanceof bd2) {
            bd2Var = (bd2) view;
        } else {
            if (view instanceof dm1) {
                dm1Var = (dm1) view;
                bd2Var = null;
                boolean drawChild = super.drawChild(canvas, view, j);
                if (bd2Var == null && bd2Var.l2()) {
                    canvas.save();
                    canvas.translate(bd2Var.getX(), bd2Var.getY() + bd2Var.getPaddingTop());
                    bd2Var.i1(canvas);
                    canvas.restore();
                } else if (dm1Var != null) {
                    canvas.save();
                    canvas.translate(dm1Var.getX(), dm1Var.getY());
                    dm1Var.K(canvas);
                    canvas.restore();
                }
                float f3 = 0.0f;
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (bd2Var != null) {
                    bd2Var.S0(canvas);
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.restore();
                }
                if (view.getTranslationY() != 0.0f) {
                    canvas.save();
                    canvas.translate(0.0f, view.getTranslationY());
                }
                if (bd2Var != null) {
                    bd2Var.getMessageObject();
                    k67 currentPosition = bd2Var.getCurrentPosition();
                    if (currentPosition != null) {
                        if (!currentPosition.h) {
                            if (currentPosition.a == 0) {
                            }
                            if (currentPosition == null || bd2Var.getTransitionParams().D0 || bd2Var.getTransitionParams().x0) {
                                if (currentPosition != null || (currentPosition.l & bd2Var.F()) != 0) {
                                    this.h3.add(bd2Var);
                                }
                                if (currentPosition != null) {
                                    int i3 = currentPosition.l;
                                    if ((i3 & 8) != 0) {
                                    }
                                }
                                this.i3.add(bd2Var);
                            }
                            avatarImage = bd2Var.getAvatarImage();
                            if (avatarImage != null) {
                                boolean z2 = this.W1 || (n67Var != null && n67Var.m.j);
                                int top = z2 ? view.getTop() : (int) view.getY();
                                if (!bd2Var.n() || (b2 = cz7Var.t0.U(view).b()) < 0) {
                                    f2 = 0.0f;
                                    z = true;
                                } else {
                                    if (n67Var == null || currentPosition == null) {
                                        f2 = 0.0f;
                                        z = true;
                                        i2 = b2 - 1;
                                    } else {
                                        int indexOf = n67Var.e.indexOf(currentPosition);
                                        int size = n67Var.e.size();
                                        z = true;
                                        if ((currentPosition.l & 8) == 0) {
                                            i2 = b2 - 1;
                                            int i4 = indexOf + 1;
                                            while (i4 < size) {
                                                f2 = f3;
                                                if (((k67) n67Var.e.get(i4)).c > currentPosition.d) {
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
                                float checkBoxTranslation = bd2Var.getCheckBoxTranslation() + bd2Var.getSlidingOffsetX();
                                int top2 = (int) ((z2 ? view.getTop() : view.getY()) + bd2Var.getLayoutHeight() + bd2Var.getTransitionParams().j0);
                                int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                                boolean z3 = ((bd2Var.n1 || bd2Var.o1) && checkBoxTranslation == f2) ? z : false;
                                if (bd2Var.M2() || bd2Var.getTransitionParams().l2) {
                                    if (bd2Var.getTransitionParams().l2) {
                                        float f4 = bd2Var.getTransitionParams().L1;
                                        if (!bd2Var.M2()) {
                                            f4 = 1.0f - f4;
                                        }
                                        top2 = (int) te4.A(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                                    }
                                } else if (top2 > measuredHeight) {
                                    top2 = measuredHeight;
                                }
                                if (!z2 && view.getTranslationY() != f2) {
                                    canvas.restore();
                                }
                                if (bd2Var.j() && (b = U(view).b()) >= 0) {
                                    int i5 = 0;
                                    while (i5 < 20) {
                                        i5++;
                                        if (n67Var != null && currentPosition != null) {
                                            int indexOf2 = n67Var.e.indexOf(currentPosition);
                                            if (indexOf2 < 0) {
                                                break;
                                            }
                                            n67Var.e.size();
                                            if ((currentPosition.l & 4) == 0) {
                                                b++;
                                                int i6 = indexOf2 - 1;
                                                while (i6 >= 0) {
                                                    i = top2;
                                                    if (((k67) n67Var.e.get(i6)).d < currentPosition.c) {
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
                                        xa9 L = L(b);
                                        if (L == null) {
                                            break;
                                        }
                                        View view2 = L.a;
                                        top = view2.getTop();
                                        if (!(view2 instanceof bd2)) {
                                            break;
                                        }
                                        bd2Var = (bd2) view2;
                                        float checkBoxTranslation2 = bd2Var.getCheckBoxTranslation() + bd2Var.getSlidingOffsetX();
                                        if (z3 && checkBoxTranslation2 > f2) {
                                            checkBoxTranslation = checkBoxTranslation2;
                                        }
                                        if (!bd2Var.j()) {
                                            break;
                                        }
                                        top2 = i;
                                    }
                                }
                                i = top2;
                                int L2 = i - hm.L(42.0f) < top ? hm.L(42.0f) + top : i;
                                if (!bd2Var.n()) {
                                    int bottom = z2 ? bd2Var.getBottom() : (int) (bd2Var.getY() + bd2Var.getMeasuredHeight() + bd2Var.getTransitionParams().j0);
                                    if (L2 > bottom) {
                                        L2 = bottom;
                                    }
                                }
                                canvas.save();
                                if (checkBoxTranslation != f2) {
                                    canvas.translate(checkBoxTranslation, f2);
                                }
                                if (bd2Var.getCurrentMessagesGroup() != null && bd2Var.getCurrentMessagesGroup().m.j) {
                                    L2 = (int) (L2 - bd2Var.getTranslationY());
                                }
                                avatarImage.M0 = L2 - hm.L(40.0f);
                                if (bd2Var.a()) {
                                    avatarImage.setAlpha(bd2Var.getAlpha());
                                    canvas.scale(bd2Var.getScaleX(), bd2Var.getScaleY(), bd2Var.getPivotX() + bd2Var.getX(), bd2Var.getY() + (bd2Var.getHeight() >> 1));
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
                        this.f3.add(bd2Var);
                    }
                    if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && bd2Var.k2()) {
                        this.g3.add(bd2Var);
                    }
                    if (currentPosition == null) {
                    }
                    if (currentPosition != null) {
                    }
                    this.h3.add(bd2Var);
                    if (currentPosition != null) {
                    }
                    this.i3.add(bd2Var);
                    avatarImage = bd2Var.getAvatarImage();
                    if (avatarImage != null) {
                    }
                }
                f = 0.0f;
                if (view.getTranslationY() != f) {
                }
                return drawChild;
            }
            bd2Var = null;
        }
        dm1Var = null;
        boolean drawChild2 = super.drawChild(canvas, view, j);
        if (bd2Var == null) {
        }
        if (dm1Var != null) {
        }
        float f32 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
        }
        if (bd2Var != null) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (view.getTranslationY() != 0.0f) {
        }
        if (bd2Var != null) {
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild2;
    }
}
