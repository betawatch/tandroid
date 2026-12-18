// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xf7 extends bn9 {
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final /* synthetic */ zb8 o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf7(zb8 zb8Var, Context context, bg7 bg7Var) {
        super(context, bg7Var);
        this.o3 = zb8Var;
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ac  */
    @Override // bn9, android.view.ViewGroup, android.view.View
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
        pg7 currentMessagesGroup;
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
        this.I1.setEmpty();
        int childCount = getChildCount();
        int i11 = 0;
        pg7 pg7Var = null;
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
                if (childAt instanceof bf2) {
                    bf2 bf2Var = (bf2) childAt;
                    pg7 currentMessagesGroup2 = bf2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != pg7Var) {
                        mg7 currentPosition = bf2Var.getCurrentPosition();
                        kf7 backgroundDrawable = bf2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || bf2Var.C2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) bf2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = bf2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = bf2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof bf2) {
                                        bf2 bf2Var2 = (bf2) childAt2;
                                        if (bf2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            kf7 backgroundDrawable2 = bf2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) bf2Var2.getY());
                                            int max = Math.max(measuredHeight, bf2Var2.getMeasuredHeight() + ((int) bf2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = bf2Var2.getX() + backgroundDrawable2.h;
                                                f4 = bf2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(j6c.u0(j6c.sd, this.r2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        pg7Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof hn1) {
                    hn1 hn1Var = (hn1) childAt;
                    if (hn1Var.V()) {
                        canvas.save();
                        canvas.translate(hn1Var.getX(), hn1Var.getY() + hn1Var.getPaddingTop());
                        canvas.scale(hn1Var.getScaleX(), hn1Var.getScaleY(), hn1Var.getMeasuredWidth() / 2.0f, hn1Var.getMeasuredHeight() / 2.0f);
                        hn1Var.D(canvas, true);
                        hn1Var.K(canvas, true);
                        canvas.restore();
                    }
                }
            }
            i11++;
        }
        int i14 = 0;
        while (i14 < 3) {
            ArrayList arrayList2 = this.n3;
            arrayList2.clear();
            if (i14 != i2 || this.Z1) {
                int i15 = 0;
                while (i15 < childCount) {
                    View childAt3 = getChildAt(i15);
                    if (childAt3 instanceof bf2) {
                        bf2 bf2Var3 = (bf2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && bf2Var3.getVisibility() != i && bf2Var3.getVisibility() != 8 && (currentMessagesGroup = bf2Var3.getCurrentMessagesGroup()) != null) {
                            og7 og7Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || og7Var.i) && ((i14 != 0 || !bf2Var3.getMessageObject().Z) && (i14 != z || bf2Var3.getMessageObject().Z)))) {
                                boolean z2 = bf2Var3.Ya;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        og7Var.a = 0;
                                        og7Var.b = 0;
                                        og7Var.c = 0;
                                        og7Var.d = 0;
                                        og7Var.l = false;
                                        og7Var.k = false;
                                        og7Var.m = bf2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    og7Var.k = bf2Var3.N2();
                                    og7Var.l = bf2Var3.M2();
                                    backgroundDrawableLeft = bf2Var3.getBackgroundDrawableLeft() + bf2Var3.getLeft();
                                    backgroundDrawableRight = bf2Var3.getBackgroundDrawableRight() + bf2Var3.getLeft();
                                    int backgroundDrawableTop = bf2Var3.getBackgroundDrawableTop() + bf2Var3.getPaddingTop() + bf2Var3.getTop();
                                    int backgroundDrawableBottom = bf2Var3.getBackgroundDrawableBottom() + bf2Var3.getPaddingTop() + bf2Var3.getTop();
                                    if ((bf2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= cm.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((bf2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = cm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (bf2Var3.Ya) {
                                        og7Var.m = bf2Var3;
                                    }
                                    i6 = og7Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        og7Var.b = i4;
                                    }
                                    i7 = og7Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        og7Var.d = i5;
                                    }
                                    i8 = og7Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        og7Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = og7Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        og7Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    og7Var.k = bf2Var3.N2();
                                    og7Var.l = bf2Var3.M2();
                                    backgroundDrawableLeft = bf2Var3.getBackgroundDrawableLeft() + bf2Var3.getLeft();
                                    backgroundDrawableRight = bf2Var3.getBackgroundDrawableRight() + bf2Var3.getLeft();
                                    int backgroundDrawableTop2 = bf2Var3.getBackgroundDrawableTop() + bf2Var3.getPaddingTop() + bf2Var3.getTop();
                                    int backgroundDrawableBottom2 = bf2Var3.getBackgroundDrawableBottom() + bf2Var3.getPaddingTop() + bf2Var3.getTop();
                                    if ((bf2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((bf2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (bf2Var3.Ya) {
                                    }
                                    i6 = og7Var.b;
                                    if (i6 != 0) {
                                    }
                                    og7Var.b = i4;
                                    i7 = og7Var.d;
                                    if (i7 != 0) {
                                    }
                                    og7Var.d = i5;
                                    i8 = og7Var.a;
                                    if (i8 != 0) {
                                    }
                                    og7Var.a = backgroundDrawableLeft;
                                    i9 = og7Var.c;
                                    if (i9 != 0) {
                                    }
                                    og7Var.c = backgroundDrawableRight;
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
                    pg7 pg7Var2 = (pg7) arrayList2.get(i16);
                    og7 og7Var2 = pg7Var2.m;
                    float U1 = og7Var2.m.U1(z);
                    float f5 = og7Var2.a + U1 + og7Var2.e;
                    float f6 = og7Var2.b + og7Var2.f;
                    float f7 = og7Var2.g + og7Var2.c + U1;
                    float f8 = og7Var2.d + og7Var2.h;
                    if (!og7Var2.j) {
                        f6 += og7Var2.m.getTranslationY();
                        f8 += og7Var2.m.getTranslationY();
                    }
                    boolean z3 = (og7Var2.m.getScaleX() == 1.0f && og7Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(og7Var2.m.getScaleX(), og7Var2.m.getScaleY(), fr1.x(f7, f5, f2, f5), fr1.x(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    og7Var2.m.J0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, og7Var2.k, og7Var2.l, false, 0);
                    og7Var2.m = null;
                    og7Var2.o = pg7Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof bf2) {
                                bf2 bf2Var4 = (bf2) childAt4;
                                if (bf2Var4.getCurrentMessagesGroup() == pg7Var2) {
                                    int left = bf2Var4.getLeft();
                                    int top = bf2Var4.getTop();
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
        ArrayList arrayList3 = this.j3;
        int size = arrayList3.size();
        if (size > 0) {
            for (int i18 = 0; i18 < size; i18++) {
                bf2 bf2Var5 = (bf2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(bf2Var5.U1(false) + bf2Var5.getLeft(), bf2Var5.getY());
                bf2Var5.z1(bf2Var5.a() ? bf2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.k3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                bf2 bf2Var6 = (bf2) arrayList4.get(i19);
                float U12 = bf2Var6.U1(false) + bf2Var6.getLeft();
                float y2 = bf2Var6.getY();
                float alpha = bf2Var6.a() ? bf2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(U12, y2);
                bf2Var6.setInvalidatesParent(true);
                bf2Var6.g1(canvas, alpha);
                bf2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.l3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                bf2 bf2Var7 = (bf2) arrayList5.get(i20);
                boolean z4 = bf2Var7.getCurrentPosition() != null && (bf2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = bf2Var7.a() ? bf2Var7.getAlpha() : 1.0f;
                float U13 = bf2Var7.U1(false) + bf2Var7.getLeft();
                float y3 = bf2Var7.getY();
                canvas.save();
                pg7 currentMessagesGroup3 = bf2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    og7 og7Var3 = currentMessagesGroup3.m;
                    if (og7Var3.j) {
                        float U14 = bf2Var7.U1(true);
                        float f12 = og7Var3.a + U14 + og7Var3.e;
                        float f13 = og7Var3.b + og7Var3.f;
                        float f14 = og7Var3.c + U14 + og7Var3.g;
                        float f15 = og7Var3.d + og7Var3.h;
                        if (!og7Var3.j) {
                            f13 += bf2Var7.getTranslationY();
                            f15 += bf2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + cm.M(8.0f), f13 + cm.M(8.0f), f14 - cm.M(8.0f), f15 - cm.M(8.0f));
                    }
                }
                if (bf2Var7.getTransitionParams().w0) {
                    canvas.translate(U13, y3);
                    bf2Var7.setInvalidatesParent(true);
                    bf2Var7.P0(alpha2, canvas, z4);
                    bf2Var7.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            f3 = 8.0f;
            arrayList5.clear();
        } else {
            f3 = 8.0f;
        }
        ArrayList arrayList6 = this.m3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            for (int i21 = 0; i21 < size4; i21++) {
                bf2 bf2Var8 = (bf2) arrayList6.get(i21);
                if (bf2Var8.getCurrentPosition() == null || (bf2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = bf2Var8.a() ? bf2Var8.getAlpha() : 1.0f;
                    float U15 = bf2Var8.U1(false) + bf2Var8.getLeft();
                    float y4 = bf2Var8.getY();
                    canvas.save();
                    pg7 currentMessagesGroup4 = bf2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        og7 og7Var4 = currentMessagesGroup4.m;
                        if (og7Var4.j) {
                            float U16 = bf2Var8.U1(true);
                            float f16 = og7Var4.a + U16 + og7Var4.e;
                            float f17 = og7Var4.b + og7Var4.f;
                            float f18 = og7Var4.c + U16 + og7Var4.g;
                            float f19 = og7Var4.d + og7Var4.h;
                            if (!og7Var4.j) {
                                f17 += bf2Var8.getTranslationY();
                                f19 += bf2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + cm.M(f3), f17 + cm.M(f3), f18 - cm.M(f3), f19 - cm.M(f3));
                        }
                    }
                    if (bf2Var8.getTransitionParams().w0) {
                        canvas.translate(U15, y4);
                        bf2Var8.setInvalidatesParent(true);
                        bf2Var8.p1(canvas, alpha3, null);
                        bf2Var8.U0(canvas, alpha3);
                        bf2Var8.setInvalidatesParent(false);
                        canvas.restore();
                    }
                }
            }
            arrayList6.clear();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:188:0x00ff, code lost:
    
        if ((r10 & 1) != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x00b2, code lost:
    
        if (r5.c != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r6.getTransitionParams().x0 != false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010c  */
    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hn1 hn1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        zb8 zb8Var = this.o3;
        pg7 pg7Var = zb8Var.y0;
        bf2 bf2Var = null;
        if (view instanceof bf2) {
            bf2Var = (bf2) view;
            hn1Var = null;
        } else {
            hn1Var = view instanceof hn1 ? (hn1) view : null;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (bf2Var != null && bf2Var.n2()) {
            canvas.save();
            canvas.translate(bf2Var.getX(), bf2Var.getY() + bf2Var.getPaddingTop());
            bf2Var.h1(canvas);
            canvas.restore();
        } else if (hn1Var != null) {
            canvas.save();
            canvas.translate(hn1Var.getX(), hn1Var.getY());
            hn1Var.J(canvas);
            canvas.restore();
        }
        float f3 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (bf2Var != null) {
            bf2Var.R0(canvas);
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.restore();
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (bf2Var != null) {
            bf2Var.getMessageObject();
            mg7 currentPosition = bf2Var.getCurrentPosition();
            if (currentPosition != null) {
                if (!currentPosition.h) {
                    if (currentPosition.a == 0) {
                    }
                    if (currentPosition == null || bf2Var.getTransitionParams().D0 || bf2Var.getTransitionParams().x0) {
                        if (currentPosition != null || (currentPosition.l & bf2Var.z()) != 0) {
                            this.l3.add(bf2Var);
                        }
                        if (currentPosition != null) {
                            int i3 = currentPosition.l;
                            if ((i3 & 8) != 0) {
                            }
                        }
                        this.m3.add(bf2Var);
                    }
                    avatarImage = bf2Var.getAvatarImage();
                    if (avatarImage != null) {
                        boolean z2 = this.Z1 || (pg7Var != null && pg7Var.m.j);
                        int top = z2 ? view.getTop() : (int) view.getY();
                        if (!bf2Var.m() || (b2 = zb8Var.w0.W(view).b()) < 0) {
                            f2 = 0.0f;
                            z = true;
                        } else {
                            if (pg7Var == null || currentPosition == null) {
                                f2 = 0.0f;
                                z = true;
                                i2 = b2 - 1;
                            } else {
                                int indexOf = pg7Var.e.indexOf(currentPosition);
                                int size = pg7Var.e.size();
                                z = true;
                                if ((currentPosition.l & 8) == 0) {
                                    i2 = b2 - 1;
                                    int i4 = indexOf + 1;
                                    while (i4 < size) {
                                        f2 = f3;
                                        if (((mg7) pg7Var.e.get(i4)).c > currentPosition.d) {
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
                            if (N(i2) != null) {
                                if (view.getTranslationY() != f2) {
                                    canvas.restore();
                                }
                                avatarImage.u0(false, false);
                                return drawChild;
                            }
                        }
                        float checkBoxTranslation = bf2Var.getCheckBoxTranslation() + bf2Var.getSlidingOffsetX();
                        int top2 = (int) ((z2 ? view.getTop() : view.getY()) + bf2Var.getLayoutHeight() + bf2Var.getTransitionParams().j0);
                        int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        boolean z3 = ((bf2Var.q1 || bf2Var.r1) && checkBoxTranslation == f2) ? z : false;
                        if (bf2Var.O2() || bf2Var.getTransitionParams().l2) {
                            if (bf2Var.getTransitionParams().l2) {
                                float f4 = bf2Var.getTransitionParams().L1;
                                if (!bf2Var.O2()) {
                                    f4 = 1.0f - f4;
                                }
                                top2 = (int) nk4.z(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                            }
                        } else if (top2 > measuredHeight) {
                            top2 = measuredHeight;
                        }
                        if (!z2 && view.getTranslationY() != f2) {
                            canvas.restore();
                        }
                        if (bf2Var.h() && (b = W(view).b()) >= 0) {
                            int i5 = 0;
                            while (i5 < 20) {
                                i5++;
                                if (pg7Var != null && currentPosition != null) {
                                    int indexOf2 = pg7Var.e.indexOf(currentPosition);
                                    if (indexOf2 < 0) {
                                        break;
                                    }
                                    pg7Var.e.size();
                                    if ((currentPosition.l & 4) == 0) {
                                        b++;
                                        int i6 = indexOf2 - 1;
                                        while (i6 >= 0) {
                                            i = top2;
                                            if (((mg7) pg7Var.e.get(i6)).d < currentPosition.c) {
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
                                co9 N = N(b);
                                if (N == null) {
                                    break;
                                }
                                View view2 = N.a;
                                top = view2.getTop();
                                if (!(view2 instanceof bf2)) {
                                    break;
                                }
                                bf2Var = (bf2) view2;
                                float checkBoxTranslation2 = bf2Var.getCheckBoxTranslation() + bf2Var.getSlidingOffsetX();
                                if (z3 && checkBoxTranslation2 > f2) {
                                    checkBoxTranslation = checkBoxTranslation2;
                                }
                                if (!bf2Var.h()) {
                                    break;
                                }
                                top2 = i;
                            }
                        }
                        i = top2;
                        int M = i - cm.M(42.0f) < top ? cm.M(42.0f) + top : i;
                        if (!bf2Var.m()) {
                            int bottom = z2 ? bf2Var.getBottom() : (int) (bf2Var.getY() + bf2Var.getMeasuredHeight() + bf2Var.getTransitionParams().j0);
                            if (M > bottom) {
                                M = bottom;
                            }
                        }
                        canvas.save();
                        if (checkBoxTranslation != f2) {
                            canvas.translate(checkBoxTranslation, f2);
                        }
                        if (bf2Var.getCurrentMessagesGroup() != null && bf2Var.getCurrentMessagesGroup().m.j) {
                            M = (int) (M - bf2Var.getTranslationY());
                        }
                        avatarImage.P0 = M - cm.M(40.0f);
                        if (bf2Var.a()) {
                            avatarImage.setAlpha(bf2Var.getAlpha());
                            canvas.scale(bf2Var.getScaleX(), bf2Var.getScaleY(), bf2Var.getPivotX() + bf2Var.getX(), bf2Var.getY() + (bf2Var.getHeight() >> 1));
                        } else {
                            avatarImage.setAlpha(1.0f);
                        }
                        avatarImage.u0(z, false);
                        avatarImage.g(canvas);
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
                this.j3.add(bf2Var);
            }
            if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && bf2Var.m2()) {
                this.k3.add(bf2Var);
            }
            if (currentPosition == null) {
            }
            if (currentPosition != null) {
            }
            this.l3.add(bf2Var);
            if (currentPosition != null) {
            }
            this.m3.add(bf2Var);
            avatarImage = bf2Var.getAvatarImage();
            if (avatarImage != null) {
            }
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild;
    }
}
