// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xu extends ce9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ Object h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu(w44 w44Var, Context context, u44 u44Var) {
        super(context, null);
        this.g3 = (byte) 16;
        this.h3 = w44Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(ul.M(4.0f));
        qwb.l(this, 20, svb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        rs rsVar = new rs((byte) 6);
        rsVar.i1(0);
        setLayoutManager(rsVar);
        setAdapter(u44Var);
    }

    @Override // ce9
    public final boolean B1(View view) {
        switch (this.g3) {
            case 21:
                return !(view instanceof lk4) || ((lk4) view).getDraggingProgress() <= 0.0f;
            default:
                return super.B1(view);
        }
    }

    @Override // ce9
    public final boolean J0(float f) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 8:
                b32 b32Var = ((o42) obj).d;
                return f >= ((float) ((ul.M(30.0f) + b32Var.f3.b[0]) + (!b32Var.l1 ? b32Var.T.c : 0)));
            case 11:
                b32 b32Var2 = ((y82) obj).d;
                return f >= ((float) ((ul.M(30.0f) + b32Var2.f3.b[0]) + (!b32Var2.l1 ? b32Var2.T.c : 0)));
            default:
                return super.J0(f);
        }
    }

    @Override // ce9
    public final boolean K0(View view) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 3:
                return view != ((d81) obj).X;
            case 18:
                nj4 nj4Var = (nj4) obj;
                return nj4Var.isEnabled() && nj4Var.K.b();
            default:
                return super.K0(view);
        }
    }

    @Override // ce9
    public final boolean M0(View view, float f, float f2) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 2:
                return ((rz0) obj).z0(view, f, f2);
            case 18:
                if (((nj4) obj).n) {
                    int M = ul.M(6.0f);
                    RectF rectF = ((lj4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.M0(view, f, f2);
        }
    }

    @Override // ce9
    public final Integer b1(int i) {
        int i2;
        byte b = this.g3;
        Object obj = this.h3;
        nvb nvbVar = this.o2;
        switch (b) {
            case 14:
                i2 = ((DataSettingsActivity) obj).resetDownloadRow;
                return i == i2 ? Integer.valueOf(svb.r1(0.1f, svb.w0(svb.p7, nvbVar))) : Integer.valueOf(svb.w0(svb.i6, nvbVar));
            case 17:
                ArrayList arrayList = ((vi4) obj).Q;
                mi4 mi4Var = (i < 0 || i >= arrayList.size()) ? null : (mi4) arrayList.get(i);
                return (mi4Var == null || !mi4Var.l) ? Integer.valueOf(svb.w0(svb.i6, nvbVar)) : Integer.valueOf(svb.r1(0.12f, svb.w0(svb.p7, nvbVar)));
            case 24:
                return 0;
            default:
                return super.b1(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean, int] */
    @Override // ce9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        de6 de6Var;
        ga7 ga7Var;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        float f;
        int i4;
        xu xuVar;
        f97 currentMessagesGroup;
        int i5;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int backgroundDrawableTop;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        f97 currentMessagesGroup2;
        View view;
        byte b = this.g3;
        float f2 = 0.0f;
        float f3 = 2.0f;
        boolean z = false;
        Object obj = this.h3;
        switch (b) {
            case 1:
                xy1 xy1Var = (xy1) obj;
                xu xuVar2 = xy1Var.c;
                if (xuVar2.getLayoutManager() != null && xuVar2.getAdapter() != null && xuVar2.getAdapter().b() != 0) {
                    float M = xy1Var.h - ul.M(8.0f);
                    xy1Var.e = M - ul.M(16.0f);
                    lm0 lm0Var = xy1Var.r;
                    if (lm0Var != null) {
                        lm0Var.draw(canvas);
                    }
                    RectF rectF = ul.P;
                    rectF.set((getMeasuredWidth() / 2.0f) - ul.M(12.0f), M - ul.M(4.0f), (getMeasuredWidth() / 2.0f) + ul.M(12.0f), M);
                    canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), xy1Var.d);
                    super.dispatchDraw(canvas);
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            case 4:
                super.dispatchDraw(canvas);
                ((p91) obj).G = false;
                break;
            case 19:
                if (getAdapter() == ((gk4) obj).V) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        if (U(getChildAt(i11)).f == 1) {
                            canvas.save();
                            canvas.translate(getChildAt(i11).getX(), (getChildAt(i11).getY() - getChildAt(i11).getMeasuredHeight()) + ul.M(2.0f));
                            getChildAt(i11).draw(canvas);
                            canvas.restore();
                            invalidate();
                        }
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 23:
                super.dispatchDraw(canvas);
                mg5 mg5Var = (mg5) obj;
                if (mg5Var.A0 != null && mg5Var.B0 >= 1.0f) {
                    canvas.save();
                    int measuredHeight = mg5Var.A0.getMeasuredHeight();
                    aVar = ((e) mg5Var).actionBar;
                    canvas.translate(0.0f, -(measuredHeight - aVar.getMeasuredHeight()));
                    mg5Var.A0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 24:
                rb8 rb8Var = (rb8) obj;
                int i12 = -1;
                if (!rb8Var.g0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 < getChildCount()) {
                            View childAt = getChildAt(i13);
                            if (!(childAt instanceof yd6) || (de6Var = ((yd6) childAt).L) == null) {
                                i13++;
                            } else {
                                i12 = de6Var.a;
                            }
                        }
                    }
                }
                if (i12 > rb8Var.G) {
                    rb8Var.G = i12;
                    xo2 xo2Var = rb8Var.j0.x1;
                    if (xo2Var != null) {
                        xo2Var.setCount(rb8Var.getUnreadMessagesCount());
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 25:
                lh6 lh6Var = (lh6) obj;
                RectF rectF2 = lh6Var.a0;
                if (lh6Var.Z != null) {
                    int M2 = ul.M(12.0f);
                    lh6Var.Z.setBounds(-M2, lh6Var.b0 - M2, getWidth() + M2, getHeight() + M2);
                    lh6Var.Z.draw(canvas);
                    byte b2 = lh6Var.N0;
                    if (b2 == 0 || b2 == 1) {
                        int M3 = ul.M(36.0f);
                        rectF2.set((getWidth() - M3) / 2.0f, ul.M(10.0f) + lh6Var.b0, (getWidth() + M3) / 2.0f, ul.M(4.0f) + r7);
                        svb.s0.setColor(lh6Var.getThemedColor(svb.xj));
                        canvas.drawRoundRect(rectF2, ul.M(2.0f), ul.M(2.0f), svb.s0);
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 26:
                int i14 = 1;
                ga7 ga7Var2 = (ga7) obj;
                ca1 ca1Var = ga7Var2.b;
                for (int i15 = 0; i15 < getChildCount(); i15++) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 instanceof qd2) {
                        ((qd2) childAt2).y3(ca1Var.getMeasuredWidth(), ca1Var.getBackgroundSizeY());
                    }
                }
                int childCount = getChildCount();
                f97 f97Var = null;
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt3 = getChildAt(i16);
                    if ((childAt3 instanceof qd2) && ((currentMessagesGroup2 = ((qd2) childAt3).getCurrentMessagesGroup()) == null || currentMessagesGroup2 != f97Var)) {
                        f97Var = currentMessagesGroup2;
                    }
                }
                int i17 = 0;
                while (i17 < 3) {
                    ma7 ma7Var = ga7Var2.d0;
                    ArrayList arrayList2 = ma7Var.F;
                    xu xuVar3 = ga7Var2.f;
                    ma7Var.F.clear();
                    int i18 = 2;
                    if (i17 != 2 || xuVar3.W1) {
                        int i19 = z ? 1 : 0;
                        ?? r15 = z;
                        while (i19 < childCount) {
                            View childAt4 = xuVar3.getChildAt(i19);
                            if (childAt4 instanceof qd2) {
                                qd2 qd2Var = (qd2) childAt4;
                                if (childAt4.getY() <= xuVar3.getHeight() && childAt4.getY() + childAt4.getHeight() >= f2 && (currentMessagesGroup = qd2Var.getCurrentMessagesGroup()) != null) {
                                    e97 e97Var = currentMessagesGroup.m;
                                    if (i17 == 0) {
                                        i5 = i14;
                                        if (currentMessagesGroup.d.size() == i5) {
                                        }
                                    } else {
                                        i5 = i14;
                                    }
                                    if ((i17 != i5 || e97Var.i) && ((i17 != 0 || !qd2Var.getMessageObject().Z) && (i17 != 1 || qd2Var.getMessageObject().Z))) {
                                        boolean z2 = qd2Var.Oa;
                                        if (i17 == i18) {
                                            if (!z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                                e97Var.a = r15;
                                                e97Var.b = r15;
                                                e97Var.c = r15;
                                                e97Var.d = r15;
                                                e97Var.l = r15;
                                                e97Var.k = r15;
                                                e97Var.m = qd2Var;
                                                arrayList2.add(currentMessagesGroup);
                                            }
                                            e97Var.k = qd2Var.J2();
                                            e97Var.l = qd2Var.I2();
                                            backgroundDrawableLeft = qd2Var.getBackgroundDrawableLeft() + qd2Var.getLeft();
                                            backgroundDrawableRight = qd2Var.getBackgroundDrawableRight() + qd2Var.getLeft();
                                            backgroundDrawableTop = qd2Var.getBackgroundDrawableTop() + qd2Var.getPaddingTop() + qd2Var.getTop();
                                            int backgroundDrawableBottom = qd2Var.getBackgroundDrawableBottom() + qd2Var.getPaddingTop() + qd2Var.getTop();
                                            if ((qd2Var.getCurrentPosition().l & 4) == 0) {
                                                backgroundDrawableTop -= ul.M(10.0f);
                                            }
                                            if ((qd2Var.getCurrentPosition().l & 8) == 0) {
                                                backgroundDrawableBottom = ul.M(10.0f) + backgroundDrawableBottom;
                                            }
                                            i6 = backgroundDrawableBottom;
                                            if (qd2Var.Oa) {
                                                e97Var.m = qd2Var;
                                            }
                                            i7 = e97Var.b;
                                            if (i7 != 0 || backgroundDrawableTop < i7) {
                                                e97Var.b = backgroundDrawableTop;
                                            }
                                            i8 = e97Var.d;
                                            if (i8 != 0 || i6 > i8) {
                                                e97Var.d = i6;
                                            }
                                            i9 = e97Var.a;
                                            if (i9 != 0 || backgroundDrawableLeft < i9) {
                                                e97Var.a = backgroundDrawableLeft;
                                            }
                                            i10 = e97Var.c;
                                            if (i10 != 0 || backgroundDrawableRight > i10) {
                                                e97Var.c = backgroundDrawableRight;
                                            }
                                        } else {
                                            if (z2) {
                                            }
                                            if (!arrayList2.contains(currentMessagesGroup)) {
                                            }
                                            e97Var.k = qd2Var.J2();
                                            e97Var.l = qd2Var.I2();
                                            backgroundDrawableLeft = qd2Var.getBackgroundDrawableLeft() + qd2Var.getLeft();
                                            backgroundDrawableRight = qd2Var.getBackgroundDrawableRight() + qd2Var.getLeft();
                                            backgroundDrawableTop = qd2Var.getBackgroundDrawableTop() + qd2Var.getPaddingTop() + qd2Var.getTop();
                                            int backgroundDrawableBottom2 = qd2Var.getBackgroundDrawableBottom() + qd2Var.getPaddingTop() + qd2Var.getTop();
                                            if ((qd2Var.getCurrentPosition().l & 4) == 0) {
                                            }
                                            if ((qd2Var.getCurrentPosition().l & 8) == 0) {
                                            }
                                            i6 = backgroundDrawableBottom2;
                                            if (qd2Var.Oa) {
                                            }
                                            i7 = e97Var.b;
                                            if (i7 != 0) {
                                            }
                                            e97Var.b = backgroundDrawableTop;
                                            i8 = e97Var.d;
                                            if (i8 != 0) {
                                            }
                                            e97Var.d = i6;
                                            i9 = e97Var.a;
                                            if (i9 != 0) {
                                            }
                                            e97Var.a = backgroundDrawableLeft;
                                            i10 = e97Var.c;
                                            if (i10 != 0) {
                                            }
                                            e97Var.c = backgroundDrawableRight;
                                        }
                                    }
                                }
                            }
                            i19++;
                            i18 = 2;
                            f2 = 0.0f;
                            r15 = 0;
                            i14 = 1;
                        }
                        int i20 = 0;
                        ArrayList arrayList3 = arrayList2;
                        while (i20 < arrayList3.size()) {
                            f97 f97Var2 = (f97) arrayList3.get(i20);
                            if (f97Var2 == null) {
                                ga7Var = ga7Var2;
                                i2 = i17;
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = childCount;
                                xuVar = xuVar3;
                            } else {
                                e97 e97Var2 = f97Var2.m;
                                float T1 = e97Var2.m.T1(true);
                                float f4 = e97Var2.a + T1 + e97Var2.e;
                                float f5 = e97Var2.b + e97Var2.f;
                                float f6 = e97Var2.g + e97Var2.c + T1;
                                float f7 = e97Var2.d + e97Var2.h;
                                if (!e97Var2.j) {
                                    f5 += e97Var2.m.getTranslationY();
                                    f7 += e97Var2.m.getTranslationY();
                                }
                                if (f5 < (-ul.M(20.0f))) {
                                    f5 = -ul.M(20.0f);
                                }
                                float f8 = f5;
                                if (f7 > ul.M(20.0f) + xuVar3.getMeasuredHeight()) {
                                    f7 = ul.M(20.0f) + xuVar3.getMeasuredHeight();
                                }
                                float f9 = f7;
                                boolean z3 = (e97Var2.m.getScaleX() == 1.0f && e97Var2.m.getScaleY() == 1.0f) ? false : true;
                                if (z3) {
                                    canvas.save();
                                    ga7Var = ga7Var2;
                                    i = childCount;
                                    i2 = i17;
                                    canvas.scale(e97Var2.m.getScaleX(), e97Var2.m.getScaleY(), iq1.y(f6, f4, f3, f4), iq1.y(f9, f8, f3, f8));
                                } else {
                                    ga7Var = ga7Var2;
                                    i = childCount;
                                    i2 = i17;
                                }
                                arrayList = arrayList3;
                                i3 = i20;
                                f = f3;
                                i4 = i;
                                xuVar = xuVar3;
                                e97Var2.m.J0(canvas, (int) f4, (int) f8, (int) f6, (int) f9, e97Var2.k, e97Var2.l, false, 0);
                                e97Var2.m = null;
                                e97Var2.o = f97Var2.c;
                                if (z3) {
                                    canvas.restore();
                                    for (int i21 = 0; i21 < i4; i21++) {
                                        View childAt5 = xuVar.getChildAt(i21);
                                        if (childAt5 instanceof qd2) {
                                            qd2 qd2Var2 = (qd2) childAt5;
                                            if (qd2Var2.getCurrentMessagesGroup() == f97Var2) {
                                                int left = qd2Var2.getLeft();
                                                int top = qd2Var2.getTop();
                                                childAt5.setPivotX(((f6 - f4) / f) + (f4 - left));
                                                childAt5.setPivotY(((f9 - f8) / f) + (f8 - top));
                                            }
                                        }
                                    }
                                }
                            }
                            xuVar3 = xuVar;
                            childCount = i4;
                            f3 = f;
                            i17 = i2;
                            arrayList3 = arrayList;
                            i20 = i3 + 1;
                            ga7Var2 = ga7Var;
                        }
                    }
                    i17++;
                    childCount = childCount;
                    f3 = f3;
                    ga7Var2 = ga7Var2;
                    f2 = 0.0f;
                    z = false;
                    i14 = 1;
                }
                super.dispatchDraw(canvas);
                break;
            case 27:
                va8 va8Var = (va8) obj;
                Paint paint = va8Var.x;
                RectF rectF3 = va8Var.s;
                RectF rectF4 = va8Var.r;
                RectF rectF5 = va8Var.n;
                l96 l96Var = va8Var.b;
                if (!va8Var.f.isEmpty()) {
                    float e = va8Var.e.e(false, va8Var.d);
                    double d = e;
                    int j = Utilities.j((int) Math.floor(d), r9.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r9.size() - 1, 0);
                    View m = l96Var.m(j);
                    View m2 = l96Var.m(j2);
                    if (m != null) {
                        view = m;
                    } else if (m2 != null) {
                        view = m2;
                    }
                    rectF5.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    if (m2 != null) {
                        m = m2;
                    }
                    rectF4.set(m.getLeft(), m.getTop(), m.getRight(), m.getBottom());
                    ul.X1(e - j, rectF5, rectF4, rectF3);
                    paint.setColor(va8Var.y);
                    float height = rectF3.height() / 2.0f;
                    canvas.drawRoundRect(rectF3, height, height, paint);
                    super.dispatchDraw(canvas);
                    break;
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ld ldVar;
        ef9 L;
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    h62 h62Var = (h62) obj;
                    if (motionEvent.getY() < h62Var.K0 && (ldVar = h62Var.e0) != null && ldVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= ul.M(32.0f) + Math.max(0, L.a.getTop())) {
                    }
                }
                break;
            case 22:
                if (!((hx4) obj).L) {
                    break;
                }
                break;
            case 24:
                if (!((rb8) obj).g0) {
                    break;
                }
                break;
            case 25:
                if (motionEvent.getActionMasked() != 0 || motionEvent.getY() >= ((lh6) obj).b0) {
                    break;
                }
                break;
            case 28:
                ib9 ib9Var = (ib9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && ib9Var.getPullingLeftProgress() > 0.95f) {
                        ib9Var.o();
                    } else if (ib9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = ib9Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(ib9Var.C0, 0.0f);
                        ib9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new n49(ib9Var, (byte) 5));
                        ib9Var.z0.setDuration(150L);
                        ib9Var.z0.start();
                    }
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qd2 qd2Var;
        ImageReceiver avatarImage;
        boolean z;
        int y;
        int b;
        byte b2 = this.g3;
        Object obj = this.h3;
        switch (b2) {
            case 5:
                dh1 dh1Var = (dh1) obj;
                if (view instanceof yd2) {
                    canvas.save();
                    canvas.translate(view.getX(), view.getY());
                    ((yd2) view).a(canvas);
                    canvas.restore();
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                if ((view instanceof qd2) && (avatarImage = (qd2Var = (qd2) view).getAvatarImage()) != null) {
                    if (!qd2Var.getMessageObject().Z) {
                        dh1Var.w.getClass();
                        if (RecyclerView.S(qd2Var) != -1) {
                            z = true;
                            if (!qd2Var.getMessageObject().Z) {
                                avatarImage.v0(false, false);
                                break;
                            } else {
                                int y2 = (int) view.getY();
                                if (qd2Var.l() && (b = dh1Var.w.U(view).b()) >= 0) {
                                    if (dh1Var.w.L(b + 1) != null) {
                                        avatarImage.v0(false, false);
                                        break;
                                    }
                                }
                                float checkBoxTranslation = qd2Var.getCheckBoxTranslation() + qd2Var.getSlidingOffsetX();
                                int layoutHeight = qd2Var.getLayoutHeight() + ((int) view.getY());
                                int measuredHeight = dh1Var.w.getMeasuredHeight() - dh1Var.w.getPaddingBottom();
                                if (layoutHeight > measuredHeight) {
                                    layoutHeight = measuredHeight;
                                }
                                if (qd2Var.i() && (r13 = dh1Var.w.U(view).b()) >= 0) {
                                    int i = 0;
                                    while (i < 20) {
                                        i++;
                                        int b3 = b3 - 1;
                                        ef9 L = dh1Var.w.L(b3);
                                        if (L != null) {
                                            View view2 = L.a;
                                            int top = view2.getTop();
                                            if (view2 instanceof qd2) {
                                                qd2Var = (qd2) view2;
                                                if (qd2Var.i()) {
                                                    y2 = top;
                                                }
                                            }
                                            y2 = top;
                                        }
                                    }
                                }
                                if (layoutHeight - ul.M(48.0f) < y2) {
                                    layoutHeight = ul.M(48.0f) + y2;
                                }
                                if (!qd2Var.l() && layoutHeight > (y = (int) (qd2Var.getY() + qd2Var.getMeasuredHeight()))) {
                                    layoutHeight = y;
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                    canvas.translate(checkBoxTranslation, 0.0f);
                                }
                                if (qd2Var.getCurrentMessagesGroup() != null && qd2Var.getCurrentMessagesGroup().m.j) {
                                    layoutHeight = (int) (layoutHeight - qd2Var.getTranslationY());
                                }
                                if (z) {
                                    avatarImage.M0 = layoutHeight - ul.M(44.0f);
                                }
                                if (qd2Var.a()) {
                                    avatarImage.setAlpha(qd2Var.getAlpha());
                                    canvas.scale(qd2Var.getScaleX(), qd2Var.getScaleY(), qd2Var.getPivotX() + qd2Var.getX(), qd2Var.getY() + (qd2Var.getHeight() >> 1));
                                } else {
                                    avatarImage.setAlpha(1.0f);
                                }
                                if (z) {
                                    avatarImage.v0(true, false);
                                }
                                avatarImage.h(canvas, null);
                                canvas.restore();
                                break;
                            }
                        }
                    }
                    z = false;
                    if (!qd2Var.getMessageObject().Z) {
                    }
                }
                break;
            case 19:
                if (getAdapter() != ((gk4) obj).V || U(view).f != 1) {
                    break;
                }
                break;
            case 26:
                if (!(view instanceof qd2)) {
                    break;
                } else {
                    qd2 qd2Var2 = (qd2) view;
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    qd2Var2.R0(canvas);
                    canvas.save();
                    canvas.translate(qd2Var2.getX(), qd2Var2.getY());
                    canvas.save();
                    canvas.scale(qd2Var2.getScaleX(), qd2Var2.getScaleY(), qd2Var2.getPivotX(), qd2Var2.getPivotY());
                    qd2Var2.b1(canvas, true);
                    qd2Var2.T2(true);
                    qd2Var2.f1(canvas);
                    if (qd2Var2.getCurrentMessagesGroup() == null || ((qd2Var2.getCurrentPosition() != null && (((qd2Var2.getCurrentPosition().l & qd2Var2.F()) != 0 && (qd2Var2.getCurrentPosition().l & 1) != 0) || (qd2Var2.getCurrentMessagesGroup() != null && qd2Var2.getCurrentMessagesGroup().i))) || qd2Var2.getTransitionParams().x0)) {
                        qd2Var2.P0(qd2Var2.getAlpha(), canvas, false);
                        qd2Var2.p1(canvas, qd2Var2.getAlpha(), null);
                        qd2Var2.U0(canvas, qd2Var2.getAlpha());
                    }
                    if (qd2Var2.getCurrentMessagesGroup() != null || qd2Var2.getTransitionParams().x0) {
                        qd2Var2.g1(canvas, qd2Var2.getAlpha());
                    }
                    if ((qd2Var2.getCurrentPosition() != null && qd2Var2.getCurrentPosition().h) || qd2Var2.getTransitionParams().x0) {
                        qd2Var2.z1(qd2Var2.getAlpha(), canvas, true);
                    }
                    qd2Var2.i1(canvas);
                    canvas.restore();
                    qd2Var2.getTransitionParams().d();
                    canvas.restore();
                    break;
                }
                break;
            case 28:
                wb9 wb9Var = ((ib9) obj).m0;
                if (wb9Var == null || !(view instanceof gb9) || !((gb9) view).e.equals(wb9Var)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((wh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 24:
                super.invalidate();
                ((rb8) obj).invalidate();
                break;
            case 27:
                super.invalidate();
                ea8 ea8Var = ((va8) obj).G;
                if (ea8Var != null) {
                    ea8Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        switch (this.g3) {
            case 26:
                if (i == 0) {
                    ((ga7) this.h3).e.U();
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 10:
                u72 u72Var = (u72) obj;
                u72Var.invalidate();
                u72Var.d.q1(u72Var, i);
                t72 t72Var = u72Var.M;
                boolean z = true;
                int i2 = 0;
                boolean z2 = t72Var.y == null;
                if (z2) {
                    t72Var.y = t72Var.d();
                } else {
                    boolean[] d = t72Var.d();
                    if (d.length == t72Var.y.length) {
                        while (true) {
                            if (i2 >= d.length) {
                                z = z2;
                            } else if (d[i2] == t72Var.y[i2]) {
                                i2++;
                            }
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    t72Var.invalidate();
                    break;
                }
                break;
            case 11:
                break;
            case 26:
                ((ga7) obj).e.F();
                break;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.g3) {
            case 6:
                super.onAttachedToWindow();
                uh7 uh7Var = ((gw1) this.h3).b4;
                if (uh7Var != null) {
                    yt7.f(uh7Var.r).b(uh7Var, yt7.C5);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.g3) {
            case 6:
                super.onDetachedFromWindow();
                uh7 uh7Var = ((gw1) this.h3).b4;
                if (uh7Var != null) {
                    ul.r(uh7Var.F);
                    yt7.f(uh7Var.r).n(uh7Var, yt7.C5);
                    break;
                }
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((z32) obj).d.f3.b[0] - ul.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((u72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((lf2) obj).I) {
                    break;
                }
                break;
            case 15:
                ry3 ry3Var = (ry3) obj;
                boolean h = ty2.e().h(motionEvent, ry3Var.b, ry3Var.f, this.o2);
                if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                    break;
                }
                break;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1) || canScrollHorizontally(1));
                    ((w44) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                break;
            case 22:
                if (!((hx4) obj).L) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        k97 k97Var;
        byte b = this.g3;
        int i6 = 0;
        Object[] objArr = 0;
        Object obj = this.h3;
        switch (b) {
            case 2:
                ((rz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 5:
                dh1 dh1Var = (dh1) obj;
                if (dh1Var.w != null && dh1Var.y != null && (i5 = dh1Var.O0) >= 0) {
                    if (dh1Var.N0 != 0) {
                        while (true) {
                            ah1 ah1Var = dh1Var.F;
                            if (i6 < ah1Var.d) {
                                if (i6 < ah1Var.f || i6 >= ah1Var.h) {
                                    k97Var = null;
                                } else {
                                    ArrayList arrayList = ah1Var.n.q0;
                                    k97Var = (k97) arrayList.get((arrayList.size() - (i6 - ah1Var.f)) - 1);
                                }
                                if (k97Var == null || k97Var.T != dh1Var.N0) {
                                    i6++;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    dh1Var.y.h1(i5, dh1Var.P0, true);
                    dh1Var.O0 = -1;
                    dh1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().s();
                break;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                h62 h62Var = (h62) obj;
                h62Var.z0();
                h62Var.w0();
                break;
            case 26:
                ga7 ga7Var = (ga7) obj;
                int i7 = ga7Var.a;
                if (ga7Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    ga7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                ga7Var.j();
                xu xuVar = ga7Var.f;
                if (ga7Var.V) {
                    if (xuVar.computeVerticalScrollRange() > xuVar.computeVerticalScrollExtent()) {
                        ga7Var.postDelayed(new x97(ga7Var, objArr == true ? 1 : 0), 0L);
                    }
                    ga7Var.V = false;
                }
                if (ga7Var.O && i7 == 0) {
                    int i8 = ga7Var.M;
                    int i9 = ga7Var.N;
                    ga7Var.O = false;
                    post(new tt((Object) this, i8, i9, (byte) 12));
                    break;
                }
                break;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((c3a) obj).a();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.g3) {
            case 24:
                int size = View.MeasureSpec.getSize(i);
                View.MeasureSpec.getSize(i2);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= ((z32) obj).d.f3.b[0] - ul.M(80.0f)) {
                    break;
                }
                break;
            case 10:
                if (((u72) obj).V == null) {
                    break;
                }
                break;
            case 12:
                if (!((lf2) obj).I) {
                    break;
                }
                break;
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    ul.f3(new dy3((Object) this, (byte) 28), 250L);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.g3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                if (!((ev) obj).r) {
                    super.requestLayout();
                    break;
                }
                break;
            case 20:
                if (!((ik4) obj).o1) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.g3) {
            case 18:
                super.setAlpha(f);
                ((nj4) this.h3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    private final void G1(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu(Object obj, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.g3 = b;
        this.h3 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }
}
