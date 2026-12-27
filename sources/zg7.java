// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zg7 extends oo9 {
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final /* synthetic */ kd8 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg7(kd8 kd8Var, Context context, dh7 dh7Var) {
        super(context, dh7Var);
        this.n3 = kd8Var;
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ac  */
    @Override // oo9, android.view.ViewGroup, android.view.View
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
        qh7 currentMessagesGroup;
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
        qh7 qh7Var = null;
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
                if (childAt instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt;
                    qh7 currentMessagesGroup2 = wf2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != qh7Var) {
                        nh7 currentPosition = wf2Var.getCurrentPosition();
                        og7 backgroundDrawable = wf2Var.getBackgroundDrawable();
                        if ((backgroundDrawable.f || wf2Var.L2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            int y = (int) wf2Var.getY();
                            canvas.save();
                            if (currentPosition == null) {
                                i10 = wf2Var.getMeasuredHeight();
                            } else {
                                int measuredHeight = wf2Var.getMeasuredHeight() + y;
                                long j = 0;
                                float f4 = 0.0f;
                                for (int i12 = 0; i12 < childCount; i12++) {
                                    View childAt2 = getChildAt(i12);
                                    if (childAt2 instanceof wf2) {
                                        wf2 wf2Var2 = (wf2) childAt2;
                                        if (wf2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                            og7 backgroundDrawable2 = wf2Var2.getBackgroundDrawable();
                                            int min = Math.min(y, (int) wf2Var2.getY());
                                            int max = Math.max(measuredHeight, wf2Var2.getMeasuredHeight() + ((int) wf2Var2.getY()));
                                            long j2 = backgroundDrawable2.l;
                                            if (j2 > j) {
                                                float x = wf2Var2.getX() + backgroundDrawable2.h;
                                                f4 = wf2Var2.getY() + backgroundDrawable2.i;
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
                            backgroundDrawable.a.setColor(ord.u0(ord.sd, this.r2));
                            backgroundDrawable.setBounds(0, y, getMeasuredWidth(), i13);
                            backgroundDrawable.draw(canvas);
                            canvas.restore();
                        }
                        qh7Var = currentMessagesGroup2;
                    }
                } else if (childAt instanceof zn1) {
                    zn1 zn1Var = (zn1) childAt;
                    if (zn1Var.T()) {
                        canvas.save();
                        canvas.translate(zn1Var.getX(), zn1Var.getY() + zn1Var.getPaddingTop());
                        canvas.scale(zn1Var.getScaleX(), zn1Var.getScaleY(), zn1Var.getMeasuredWidth() / 2.0f, zn1Var.getMeasuredHeight() / 2.0f);
                        zn1Var.B(canvas, true);
                        zn1Var.H(canvas, true);
                        canvas.restore();
                    }
                }
            }
            i11++;
        }
        int i14 = 0;
        while (i14 < 3) {
            ArrayList arrayList2 = this.m3;
            arrayList2.clear();
            if (i14 != i2 || this.Z1) {
                int i15 = 0;
                while (i15 < childCount) {
                    View childAt3 = getChildAt(i15);
                    if (childAt3 instanceof wf2) {
                        wf2 wf2Var3 = (wf2) childAt3;
                        if (childAt3.getY() <= getHeight() && childAt3.getY() + childAt3.getHeight() >= f && wf2Var3.getVisibility() != i && wf2Var3.getVisibility() != 8 && (currentMessagesGroup = wf2Var3.getCurrentMessagesGroup()) != null) {
                            ph7 ph7Var = currentMessagesGroup.m;
                            if ((i14 != 0 || currentMessagesGroup.d.size() != z) && ((i14 != z || ph7Var.i) && ((i14 != 0 || !wf2Var3.getMessageObject().Z) && (i14 != z || wf2Var3.getMessageObject().Z)))) {
                                boolean z2 = wf2Var3.Ya;
                                if (i14 == i2) {
                                    if (!z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        ph7Var.a = 0;
                                        ph7Var.b = 0;
                                        ph7Var.c = 0;
                                        ph7Var.d = 0;
                                        ph7Var.l = false;
                                        ph7Var.k = false;
                                        ph7Var.m = wf2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    ph7Var.k = wf2Var3.W2();
                                    ph7Var.l = wf2Var3.V2();
                                    backgroundDrawableLeft = wf2Var3.getBackgroundDrawableLeft() + wf2Var3.getLeft();
                                    backgroundDrawableRight = wf2Var3.getBackgroundDrawableRight() + wf2Var3.getLeft();
                                    int backgroundDrawableTop = wf2Var3.getBackgroundDrawableTop() + wf2Var3.getPaddingTop() + wf2Var3.getTop();
                                    int backgroundDrawableBottom = wf2Var3.getBackgroundDrawableBottom() + wf2Var3.getPaddingTop() + wf2Var3.getTop();
                                    if ((wf2Var3.getCurrentPosition().l & i) == 0) {
                                        backgroundDrawableTop -= an.M(10.0f);
                                    }
                                    i4 = backgroundDrawableTop;
                                    if ((wf2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = an.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i5 = backgroundDrawableBottom;
                                    if (wf2Var3.Ya) {
                                        ph7Var.m = wf2Var3;
                                    }
                                    i6 = ph7Var.b;
                                    if (i6 != 0 || i4 < i6) {
                                        ph7Var.b = i4;
                                    }
                                    i7 = ph7Var.d;
                                    if (i7 != 0 || i5 > i7) {
                                        ph7Var.d = i5;
                                    }
                                    i8 = ph7Var.a;
                                    if (i8 != 0 || backgroundDrawableLeft < i8) {
                                        ph7Var.a = backgroundDrawableLeft;
                                    }
                                    i9 = ph7Var.c;
                                    if (i9 != 0 || backgroundDrawableRight > i9) {
                                        ph7Var.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z2) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    ph7Var.k = wf2Var3.W2();
                                    ph7Var.l = wf2Var3.V2();
                                    backgroundDrawableLeft = wf2Var3.getBackgroundDrawableLeft() + wf2Var3.getLeft();
                                    backgroundDrawableRight = wf2Var3.getBackgroundDrawableRight() + wf2Var3.getLeft();
                                    int backgroundDrawableTop2 = wf2Var3.getBackgroundDrawableTop() + wf2Var3.getPaddingTop() + wf2Var3.getTop();
                                    int backgroundDrawableBottom2 = wf2Var3.getBackgroundDrawableBottom() + wf2Var3.getPaddingTop() + wf2Var3.getTop();
                                    if ((wf2Var3.getCurrentPosition().l & i) == 0) {
                                    }
                                    i4 = backgroundDrawableTop2;
                                    if ((wf2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i5 = backgroundDrawableBottom2;
                                    if (wf2Var3.Ya) {
                                    }
                                    i6 = ph7Var.b;
                                    if (i6 != 0) {
                                    }
                                    ph7Var.b = i4;
                                    i7 = ph7Var.d;
                                    if (i7 != 0) {
                                    }
                                    ph7Var.d = i5;
                                    i8 = ph7Var.a;
                                    if (i8 != 0) {
                                    }
                                    ph7Var.a = backgroundDrawableLeft;
                                    i9 = ph7Var.c;
                                    if (i9 != 0) {
                                    }
                                    ph7Var.c = backgroundDrawableRight;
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
                    qh7 qh7Var2 = (qh7) arrayList2.get(i16);
                    ph7 ph7Var2 = qh7Var2.m;
                    float Y1 = ph7Var2.m.Y1(z);
                    float f5 = ph7Var2.a + Y1 + ph7Var2.e;
                    float f6 = ph7Var2.b + ph7Var2.f;
                    float f7 = ph7Var2.g + ph7Var2.c + Y1;
                    float f8 = ph7Var2.d + ph7Var2.h;
                    if (!ph7Var2.j) {
                        f6 += ph7Var2.m.getTranslationY();
                        f8 += ph7Var2.m.getTranslationY();
                    }
                    boolean z3 = (ph7Var2.m.getScaleX() == 1.0f && ph7Var2.m.getScaleY() == 1.0f) ? false : z;
                    if (z3) {
                        canvas.save();
                        arrayList = arrayList2;
                        canvas.scale(ph7Var2.m.getScaleX(), ph7Var2.m.getScaleY(), xr1.x(f7, f5, f2, f5), xr1.x(f8, f6, f2, f6));
                    } else {
                        arrayList = arrayList2;
                    }
                    float f9 = f2;
                    float f10 = f6;
                    float f11 = f8;
                    ph7Var2.m.L0(canvas, (int) f5, (int) f6, (int) f7, (int) f8, ph7Var2.k, ph7Var2.l, false, 0);
                    ph7Var2.m = null;
                    ph7Var2.o = qh7Var2.c;
                    if (z3) {
                        canvas.restore();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt4 = getChildAt(i17);
                            if (childAt4 instanceof wf2) {
                                wf2 wf2Var4 = (wf2) childAt4;
                                if (wf2Var4.getCurrentMessagesGroup() == qh7Var2) {
                                    int left = wf2Var4.getLeft();
                                    int top = wf2Var4.getTop();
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
        ArrayList arrayList3 = this.i3;
        int size = arrayList3.size();
        if (size > 0) {
            for (int i18 = 0; i18 < size; i18++) {
                wf2 wf2Var5 = (wf2) arrayList3.get(i18);
                canvas.save();
                canvas.translate(wf2Var5.Y1(false) + wf2Var5.getLeft(), wf2Var5.getY());
                wf2Var5.C1(wf2Var5.a() ? wf2Var5.getAlpha() : 1.0f, canvas, true);
                canvas.restore();
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.j3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i19 = 0; i19 < size2; i19++) {
                wf2 wf2Var6 = (wf2) arrayList4.get(i19);
                float Y12 = wf2Var6.Y1(false) + wf2Var6.getLeft();
                float y2 = wf2Var6.getY();
                float alpha = wf2Var6.a() ? wf2Var6.getAlpha() : 1.0f;
                canvas.save();
                canvas.translate(Y12, y2);
                wf2Var6.setInvalidatesParent(true);
                wf2Var6.j1(canvas, alpha);
                wf2Var6.setInvalidatesParent(false);
                canvas.restore();
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.k3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i20 = 0; i20 < size3; i20++) {
                wf2 wf2Var7 = (wf2) arrayList5.get(i20);
                boolean z4 = wf2Var7.getCurrentPosition() != null && (wf2Var7.getCurrentPosition().l & 1) == 0;
                float alpha2 = wf2Var7.a() ? wf2Var7.getAlpha() : 1.0f;
                float Y13 = wf2Var7.Y1(false) + wf2Var7.getLeft();
                float y3 = wf2Var7.getY();
                canvas.save();
                qh7 currentMessagesGroup3 = wf2Var7.getCurrentMessagesGroup();
                if (currentMessagesGroup3 != null) {
                    ph7 ph7Var3 = currentMessagesGroup3.m;
                    if (ph7Var3.j) {
                        float Y14 = wf2Var7.Y1(true);
                        float f12 = ph7Var3.a + Y14 + ph7Var3.e;
                        float f13 = ph7Var3.b + ph7Var3.f;
                        float f14 = ph7Var3.c + Y14 + ph7Var3.g;
                        float f15 = ph7Var3.d + ph7Var3.h;
                        if (!ph7Var3.j) {
                            f13 += wf2Var7.getTranslationY();
                            f15 += wf2Var7.getTranslationY();
                        }
                        canvas.clipRect(f12 + an.M(8.0f), f13 + an.M(8.0f), f14 - an.M(8.0f), f15 - an.M(8.0f));
                    }
                }
                if (wf2Var7.getTransitionParams().w0) {
                    canvas.translate(Y13, y3);
                    wf2Var7.setInvalidatesParent(true);
                    wf2Var7.R0(alpha2, canvas, z4);
                    wf2Var7.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            f3 = 8.0f;
            arrayList5.clear();
        } else {
            f3 = 8.0f;
        }
        ArrayList arrayList6 = this.l3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            for (int i21 = 0; i21 < size4; i21++) {
                wf2 wf2Var8 = (wf2) arrayList6.get(i21);
                if (wf2Var8.getCurrentPosition() == null || (wf2Var8.getCurrentPosition().l & 1) != 0) {
                    float alpha3 = wf2Var8.a() ? wf2Var8.getAlpha() : 1.0f;
                    float Y15 = wf2Var8.Y1(false) + wf2Var8.getLeft();
                    float y4 = wf2Var8.getY();
                    canvas.save();
                    qh7 currentMessagesGroup4 = wf2Var8.getCurrentMessagesGroup();
                    if (currentMessagesGroup4 != null) {
                        ph7 ph7Var4 = currentMessagesGroup4.m;
                        if (ph7Var4.j) {
                            float Y16 = wf2Var8.Y1(true);
                            float f16 = ph7Var4.a + Y16 + ph7Var4.e;
                            float f17 = ph7Var4.b + ph7Var4.f;
                            float f18 = ph7Var4.c + Y16 + ph7Var4.g;
                            float f19 = ph7Var4.d + ph7Var4.h;
                            if (!ph7Var4.j) {
                                f17 += wf2Var8.getTranslationY();
                                f19 += wf2Var8.getTranslationY();
                            }
                            canvas.clipRect(f16 + an.M(f3), f17 + an.M(f3), f18 - an.M(f3), f19 - an.M(f3));
                        }
                    }
                    if (wf2Var8.getTransitionParams().w0) {
                        canvas.translate(Y15, y4);
                        wf2Var8.setInvalidatesParent(true);
                        wf2Var8.s1(canvas, alpha3, null);
                        wf2Var8.W0(canvas, alpha3);
                        wf2Var8.setInvalidatesParent(false);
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
    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zn1 zn1Var;
        float f;
        ImageReceiver avatarImage;
        float f2;
        boolean z;
        int i;
        int b;
        int b2;
        int i2;
        kd8 kd8Var = this.n3;
        qh7 qh7Var = kd8Var.y0;
        wf2 wf2Var = null;
        if (view instanceof wf2) {
            wf2Var = (wf2) view;
            zn1Var = null;
        } else {
            zn1Var = view instanceof zn1 ? (zn1) view : null;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (wf2Var != null && wf2Var.t2()) {
            canvas.save();
            canvas.translate(wf2Var.getX(), wf2Var.getY() + wf2Var.getPaddingTop());
            wf2Var.k1(canvas);
            canvas.restore();
        } else if (zn1Var != null) {
            canvas.save();
            canvas.translate(zn1Var.getX(), zn1Var.getY());
            zn1Var.G(canvas);
            canvas.restore();
        }
        float f3 = 0.0f;
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (wf2Var != null) {
            wf2Var.T0(canvas);
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.restore();
        }
        if (view.getTranslationY() != 0.0f) {
            canvas.save();
            canvas.translate(0.0f, view.getTranslationY());
        }
        if (wf2Var != null) {
            wf2Var.getMessageObject();
            nh7 currentPosition = wf2Var.getCurrentPosition();
            if (currentPosition != null) {
                if (!currentPosition.h) {
                    if (currentPosition.a == 0) {
                    }
                    if (currentPosition == null || wf2Var.getTransitionParams().D0 || wf2Var.getTransitionParams().x0) {
                        if (currentPosition != null || (currentPosition.l & wf2Var.x()) != 0) {
                            this.k3.add(wf2Var);
                        }
                        if (currentPosition != null) {
                            int i3 = currentPosition.l;
                            if ((i3 & 8) != 0) {
                            }
                        }
                        this.l3.add(wf2Var);
                    }
                    avatarImage = wf2Var.getAvatarImage();
                    if (avatarImage != null) {
                        boolean z2 = this.Z1 || (qh7Var != null && qh7Var.m.j);
                        int top = z2 ? view.getTop() : (int) view.getY();
                        if (!wf2Var.j() || (b2 = kd8Var.w0.W(view).b()) < 0) {
                            f2 = 0.0f;
                            z = true;
                        } else {
                            if (qh7Var == null || currentPosition == null) {
                                f2 = 0.0f;
                                z = true;
                                i2 = b2 - 1;
                            } else {
                                int indexOf = qh7Var.e.indexOf(currentPosition);
                                int size = qh7Var.e.size();
                                z = true;
                                if ((currentPosition.l & 8) == 0) {
                                    i2 = b2 - 1;
                                    int i4 = indexOf + 1;
                                    while (i4 < size) {
                                        f2 = f3;
                                        if (((nh7) qh7Var.e.get(i4)).c > currentPosition.d) {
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
                        float checkBoxTranslation = wf2Var.getCheckBoxTranslation() + wf2Var.getSlidingOffsetX();
                        int top2 = (int) ((z2 ? view.getTop() : view.getY()) + wf2Var.getLayoutHeight() + wf2Var.getTransitionParams().j0);
                        int measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        boolean z3 = ((wf2Var.q1 || wf2Var.r1) && checkBoxTranslation == f2) ? z : false;
                        if (wf2Var.X2() || wf2Var.getTransitionParams().n2) {
                            if (wf2Var.getTransitionParams().n2) {
                                float f4 = wf2Var.getTransitionParams().N1;
                                if (!wf2Var.X2()) {
                                    f4 = 1.0f - f4;
                                }
                                top2 = (int) kl4.z(1.0f, f4, Math.min(top2, measuredHeight), top2 * f4);
                            }
                        } else if (top2 > measuredHeight) {
                            top2 = measuredHeight;
                        }
                        if (!z2 && view.getTranslationY() != f2) {
                            canvas.restore();
                        }
                        if (wf2Var.f() && (b = W(view).b()) >= 0) {
                            int i5 = 0;
                            while (i5 < 20) {
                                i5++;
                                if (qh7Var != null && currentPosition != null) {
                                    int indexOf2 = qh7Var.e.indexOf(currentPosition);
                                    if (indexOf2 < 0) {
                                        break;
                                    }
                                    qh7Var.e.size();
                                    if ((currentPosition.l & 4) == 0) {
                                        b++;
                                        int i6 = indexOf2 - 1;
                                        while (i6 >= 0) {
                                            i = top2;
                                            if (((nh7) qh7Var.e.get(i6)).d < currentPosition.c) {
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
                                pp9 N = N(b);
                                if (N == null) {
                                    break;
                                }
                                View view2 = N.a;
                                top = view2.getTop();
                                if (!(view2 instanceof wf2)) {
                                    break;
                                }
                                wf2Var = (wf2) view2;
                                float checkBoxTranslation2 = wf2Var.getCheckBoxTranslation() + wf2Var.getSlidingOffsetX();
                                if (z3 && checkBoxTranslation2 > f2) {
                                    checkBoxTranslation = checkBoxTranslation2;
                                }
                                if (!wf2Var.f()) {
                                    break;
                                }
                                top2 = i;
                            }
                        }
                        i = top2;
                        int M = i - an.M(42.0f) < top ? an.M(42.0f) + top : i;
                        if (!wf2Var.j()) {
                            int bottom = z2 ? wf2Var.getBottom() : (int) (wf2Var.getY() + wf2Var.getMeasuredHeight() + wf2Var.getTransitionParams().j0);
                            if (M > bottom) {
                                M = bottom;
                            }
                        }
                        canvas.save();
                        if (checkBoxTranslation != f2) {
                            canvas.translate(checkBoxTranslation, f2);
                        }
                        if (wf2Var.getCurrentMessagesGroup() != null && wf2Var.getCurrentMessagesGroup().m.j) {
                            M = (int) (M - wf2Var.getTranslationY());
                        }
                        avatarImage.P0 = M - an.M(40.0f);
                        if (wf2Var.a()) {
                            avatarImage.setAlpha(wf2Var.getAlpha());
                            canvas.scale(wf2Var.getScaleX(), wf2Var.getScaleY(), wf2Var.getPivotX() + wf2Var.getX(), wf2Var.getY() + (wf2Var.getHeight() >> 1));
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
                this.i3.add(wf2Var);
            }
            if ((currentPosition == null || (currentPosition.a == 0 && currentPosition.c == 0)) && wf2Var.s2()) {
                this.j3.add(wf2Var);
            }
            if (currentPosition == null) {
            }
            if (currentPosition != null) {
            }
            this.k3.add(wf2Var);
            if (currentPosition != null) {
            }
            this.l3.add(wf2Var);
            avatarImage = wf2Var.getAvatarImage();
            if (avatarImage != null) {
            }
        }
        f = 0.0f;
        if (view.getTranslationY() != f) {
        }
        return drawChild;
    }
}
