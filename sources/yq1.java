// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yq1 extends ut1 {
    public final yl4 A3;
    public final pta B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final /* synthetic */ cv1 G3;
    public int g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public int m3;
    public int n3;
    public int o3;
    public long p3;
    public float q3;
    public float r3;
    public boolean s3;
    public final float t3;
    public final Paint u3;
    public final Paint v3;
    public final yl4 w3;
    public final pta x3;
    public final yl4 y3;
    public final pta z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq1(cv1 cv1Var, Context context, av1 av1Var) {
        super(cv1Var, context, av1Var);
        this.G3 = cv1Var;
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList(10);
        this.t3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.u3 = paint;
        Paint paint2 = new Paint(1);
        this.v3 = paint2;
        yl4 yl4Var = new yl4(0.0f);
        this.w3 = yl4Var;
        pta ptaVar = new pta(yl4Var);
        ptaVar.h = 0.0f;
        ptaVar.g = 2000.0f;
        ptaVar.m = dp1.j(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        ptaVar.b(new et3(this) { // from class: xq1
            public final /* synthetic */ yq1 b;

            {
                this.b = this;
            }

            @Override // et3
            public final void a(pta ptaVar2, float f, float f2) {
                byte b3 = b2;
                yq1 yq1Var = this.b;
                switch (b3) {
                    case 0:
                        yq1Var.invalidate();
                        break;
                    case 1:
                        yq1Var.invalidate();
                        break;
                    default:
                        yq1Var.invalidate();
                        break;
                }
            }
        });
        this.x3 = ptaVar;
        yl4 yl4Var2 = new yl4(0.0f);
        this.y3 = yl4Var2;
        pta ptaVar2 = new pta(yl4Var2);
        ptaVar2.h = 0.0f;
        ptaVar2.m = dp1.j(0.0f, 400.0f, 0.5f);
        ptaVar2.b(new et3(this) { // from class: xq1
            public final /* synthetic */ yq1 b;

            {
                this.b = this;
            }

            @Override // et3
            public final void a(pta ptaVar22, float f, float f2) {
                byte b3 = b;
                yq1 yq1Var = this.b;
                switch (b3) {
                    case 0:
                        yq1Var.invalidate();
                        break;
                    case 1:
                        yq1Var.invalidate();
                        break;
                    default:
                        yq1Var.invalidate();
                        break;
                }
            }
        });
        this.z3 = ptaVar2;
        yl4 yl4Var3 = new yl4(0.0f);
        this.A3 = yl4Var3;
        pta ptaVar3 = new pta(yl4Var3);
        ptaVar3.h = 0.0f;
        ptaVar3.m = dp1.j(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        ptaVar3.b(new et3(this) { // from class: xq1
            public final /* synthetic */ yq1 b;

            {
                this.b = this;
            }

            @Override // et3
            public final void a(pta ptaVar22, float f, float f2) {
                byte b32 = b3;
                yq1 yq1Var = this.b;
                switch (b32) {
                    case 0:
                        yq1Var.invalidate();
                        break;
                    case 1:
                        yq1Var.invalidate();
                        break;
                    default:
                        yq1Var.invalidate();
                        break;
                }
            }
        });
        this.B3 = ptaVar3;
        this.D3 = new Path();
        this.F3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(hl.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(hl.M(2.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0459  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C1(Canvas canvas, RectF rectF) {
        int i;
        int i2;
        float f;
        cv1 cv1Var;
        float f2;
        int i3;
        float f3;
        int i4;
        v67 v67Var;
        int i5;
        ArrayList arrayList;
        u67 u67Var;
        boolean z;
        int i6;
        v67 currentMessagesGroup;
        int i7;
        int backgroundDrawableLeft;
        int backgroundDrawableRight;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        a aVar;
        int measuredHeight;
        int i15;
        int i16;
        a aVar2;
        int measuredHeight2;
        yq1 yq1Var = this;
        Canvas canvas2 = canvas;
        int childCount = yq1Var.getChildCount();
        v67 v67Var2 = null;
        int i17 = 0;
        while (true) {
            i = 8;
            i2 = 2;
            f = 0.0f;
            cv1Var = yq1Var.G3;
            if (i17 >= childCount) {
                f2 = 1.0f;
                break;
            }
            View childAt = yq1Var.getChildAt(i17);
            f2 = 1.0f;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !cv1Var.Wa(childAt, rectF)) {
                if (childAt instanceof nc2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((nc2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (cv1Var.D0.n && (childAt instanceof eq0)) {
                    float measuredHeight3 = ((((yq1Var.getMeasuredHeight() - cv1Var.R9) - cv1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + cv1Var.R9;
                    if (!((eq0) childAt).J && !cv1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight3) {
                            childAt.setTranslationY(measuredHeight3 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof efc) {
                    float measuredHeight4 = ((((yq1Var.getMeasuredHeight() - cv1Var.R9) - cv1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + cv1Var.R9;
                    if (!((efc) childAt).P && !cv1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight4) {
                            childAt.setTranslationY(measuredHeight4 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else {
                    if (childAt instanceof fc2) {
                        fc2 fc2Var = (fc2) childAt;
                        v67 currentMessagesGroup2 = fc2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup2 == null || currentMessagesGroup2 != v67Var2) {
                            s67 currentPosition = fc2Var.getCurrentPosition();
                            s57 backgroundDrawable = fc2Var.getBackgroundDrawable();
                            if ((backgroundDrawable.f || fc2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                                boolean z3 = fc2Var.x6;
                                trb trbVar = yq1Var.o2;
                                z2 = true;
                                if (z3 || fc2Var.y6) {
                                    i14 = i17;
                                    if (currentPosition == null) {
                                        Paint a1 = yq1Var.a1("paintChatMessageBackgroundSelected");
                                        av1 av1Var = cv1Var.Da;
                                        if ((av1Var == null || !av1Var.q) && a1 != null) {
                                            if (cv1Var.W7()) {
                                                measuredHeight = cv1Var.A0.getTop();
                                            } else {
                                                aVar = ((e) cv1Var).actionBar;
                                                measuredHeight = aVar.getMeasuredHeight();
                                            }
                                            float backgroundTranslationY = measuredHeight - cv1Var.m1.getBackgroundTranslationY();
                                            int backgroundSizeY = cv1Var.m1.getBackgroundSizeY();
                                            av1 av1Var2 = cv1Var.Da;
                                            if (av1Var2 != null) {
                                                av1Var2.b(fc2Var.getX(), backgroundTranslationY, yq1Var.getMeasuredWidth(), backgroundSizeY);
                                            } else {
                                                xrb.q(fc2Var.getX(), backgroundTranslationY, yq1Var.getMeasuredWidth(), backgroundSizeY);
                                            }
                                        } else {
                                            a1 = xrb.a2;
                                            a1.setColor(xrb.v0(xrb.yd, trbVar));
                                        }
                                        Paint paint = a1;
                                        canvas2.save();
                                        canvas2.translate(0.0f, fc2Var.getTranslationY());
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (fc2Var.getAlpha() * fc2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, fc2Var.getTop(), yq1Var.getMeasuredWidth(), fc2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                        canvas2.restore();
                                    }
                                } else {
                                    int y = (int) fc2Var.getY();
                                    canvas2.save();
                                    if (currentPosition == null) {
                                        i15 = fc2Var.getMeasuredHeight();
                                        i14 = i17;
                                    } else {
                                        int measuredHeight5 = fc2Var.getMeasuredHeight() + y;
                                        long j = 0;
                                        float f4 = 0.0f;
                                        int i18 = 0;
                                        while (i18 < childCount) {
                                            View childAt2 = yq1Var.getChildAt(i18);
                                            int i19 = i17;
                                            if (childAt2 instanceof fc2) {
                                                fc2 fc2Var2 = (fc2) childAt2;
                                                if (fc2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                    s57 backgroundDrawable2 = fc2Var2.getBackgroundDrawable();
                                                    i16 = i18;
                                                    y = Math.min(y, (int) fc2Var2.getY());
                                                    measuredHeight5 = Math.max(measuredHeight5, fc2Var2.getMeasuredHeight() + ((int) fc2Var2.getY()));
                                                    long j2 = backgroundDrawable2.l;
                                                    if (j2 > j) {
                                                        j = j2;
                                                        f = fc2Var2.getX() + backgroundDrawable2.h;
                                                        f4 = fc2Var2.getY() + backgroundDrawable2.i;
                                                    }
                                                    i18 = i16 + 1;
                                                    i17 = i19;
                                                }
                                            }
                                            i16 = i18;
                                            i18 = i16 + 1;
                                            i17 = i19;
                                        }
                                        i14 = i17;
                                        backgroundDrawable.j = f;
                                        backgroundDrawable.k = f4 - y;
                                        i15 = measuredHeight5 - y;
                                    }
                                    int i20 = i15 + y;
                                    canvas2.clipRect(0, y, yq1Var.getMeasuredWidth(), i20);
                                    Paint a12 = yq1Var.a1("paintChatMessageBackgroundSelected");
                                    av1 av1Var3 = cv1Var.Da;
                                    if (av1Var3 == null || av1Var3.q || a12 == null) {
                                        backgroundDrawable.b = null;
                                        backgroundDrawable.a.setColor(xrb.v0(xrb.yd, trbVar));
                                    } else {
                                        backgroundDrawable.b = a12;
                                        if (cv1Var.W7()) {
                                            measuredHeight2 = cv1Var.A0.getTop();
                                        } else {
                                            aVar2 = ((e) cv1Var).actionBar;
                                            measuredHeight2 = aVar2.getMeasuredHeight();
                                        }
                                        float backgroundTranslationY2 = measuredHeight2 - cv1Var.m1.getBackgroundTranslationY();
                                        int backgroundSizeY2 = cv1Var.m1.getBackgroundSizeY();
                                        av1 av1Var4 = cv1Var.Da;
                                        if (av1Var4 != null) {
                                            av1Var4.b(fc2Var.getX(), backgroundTranslationY2, yq1Var.getMeasuredWidth(), backgroundSizeY2);
                                        } else {
                                            xrb.q(fc2Var.getX(), backgroundTranslationY2, yq1Var.getMeasuredWidth(), backgroundSizeY2);
                                        }
                                    }
                                    backgroundDrawable.setBounds(0, y, yq1Var.getMeasuredWidth(), i20);
                                    backgroundDrawable.draw(canvas2);
                                    canvas2.restore();
                                }
                            } else {
                                i14 = i17;
                                z2 = true;
                            }
                            v67Var2 = currentMessagesGroup2;
                        } else {
                            i14 = i17;
                            z2 = true;
                        }
                        if (cv1Var.b9 != fc2Var && currentMessagesGroup2 == null && fc2Var.L0()) {
                            canvas2.save();
                            canvas2.translate(fc2Var.getX(), fc2Var.getY() + fc2Var.getPaddingTop());
                            if (fc2Var.getScaleX() != 1.0f) {
                                canvas2.scale(fc2Var.getScaleX(), fc2Var.getScaleY(), fc2Var.getPivotX(), fc2Var.getHeight() >> 1);
                            }
                            fc2Var.M0(canvas2, z2, false);
                            canvas2.restore();
                        }
                    } else {
                        i14 = i17;
                        if (childAt instanceof fl1) {
                            fl1 fl1Var = (fl1) childAt;
                            if (fl1Var.S()) {
                                canvas2.save();
                                canvas2.translate(fl1Var.getX(), fl1Var.getY() + fl1Var.getPaddingTop());
                                canvas2.scale(fl1Var.getScaleX(), fl1Var.getScaleY(), fl1Var.getMeasuredWidth() / 2.0f, fl1Var.getMeasuredHeight() / 2.0f);
                                canvas2.translate(cv1Var.m7() / 2.0f, 0.0f);
                                fl1Var.I(canvas2, true);
                                fl1Var.L(canvas2, true);
                                canvas2.restore();
                            }
                        }
                    }
                    i17 = i14 + 1;
                }
            }
            i14 = i17;
            i17 = i14 + 1;
        }
        View view = cv1Var.b9;
        v67 currentMessagesGroup3 = view instanceof fc2 ? ((fc2) view).getCurrentMessagesGroup() : null;
        int i21 = 0;
        while (i21 < 3) {
            ArrayList arrayList2 = yq1Var.l3;
            arrayList2.clear();
            if (i21 != i2 || cv1Var.A0.W1) {
                int i22 = 0;
                while (i22 < childCount) {
                    View childAt3 = cv1Var.A0.getChildAt(i22);
                    if (childAt3 instanceof fc2) {
                        fc2 fc2Var3 = (fc2) childAt3;
                        if (childAt3.getY() <= cv1Var.A0.getHeight() && childAt3.getY() + childAt3.getHeight() >= f && fc2Var3.getVisibility() != i && (currentMessagesGroup = fc2Var3.getCurrentMessagesGroup()) != null) {
                            u67 u67Var2 = currentMessagesGroup.m;
                            if (i21 == 0) {
                                i6 = i;
                                i7 = 1;
                                if (currentMessagesGroup.d.size() == 1) {
                                    i22++;
                                    i = i6;
                                    i2 = 2;
                                    f = 0.0f;
                                }
                            } else {
                                i6 = i;
                                i7 = 1;
                            }
                            if ((i21 != i7 || u67Var2.i) && ((i21 != 0 || !fc2Var3.getMessageObject().Z) && (i21 != 1 || fc2Var3.getMessageObject().Z))) {
                                boolean z4 = fc2Var3.Ma;
                                if (i21 == i2) {
                                    if (!z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        u67Var2.a = 0;
                                        u67Var2.b = 0;
                                        u67Var2.c = 0;
                                        u67Var2.d = 0;
                                        u67Var2.l = false;
                                        u67Var2.k = false;
                                        u67Var2.m = fc2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    u67Var2.k = fc2Var3.L2();
                                    u67Var2.l = fc2Var3.K2();
                                    backgroundDrawableLeft = fc2Var3.getBackgroundDrawableLeft() + fc2Var3.getLeft();
                                    backgroundDrawableRight = fc2Var3.getBackgroundDrawableRight() + fc2Var3.getLeft();
                                    int backgroundDrawableTop = fc2Var3.getBackgroundDrawableTop() + fc2Var3.getPaddingTop() + fc2Var3.getTop();
                                    int backgroundDrawableBottom = fc2Var3.getBackgroundDrawableBottom() + fc2Var3.getPaddingTop() + fc2Var3.getTop();
                                    if ((fc2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= hl.M(10.0f);
                                    }
                                    i8 = backgroundDrawableTop;
                                    if ((fc2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = hl.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i9 = backgroundDrawableBottom;
                                    if (fc2Var3.Ma) {
                                        u67Var2.m = fc2Var3;
                                    }
                                    i10 = u67Var2.b;
                                    if (i10 != 0 || i8 < i10) {
                                        u67Var2.b = i8;
                                    }
                                    i11 = u67Var2.d;
                                    if (i11 != 0 || i9 > i11) {
                                        u67Var2.d = i9;
                                    }
                                    i12 = u67Var2.a;
                                    if (i12 != 0 || backgroundDrawableLeft < i12) {
                                        u67Var2.a = backgroundDrawableLeft;
                                    }
                                    i13 = u67Var2.c;
                                    if (i13 != 0 || backgroundDrawableRight > i13) {
                                        u67Var2.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    u67Var2.k = fc2Var3.L2();
                                    u67Var2.l = fc2Var3.K2();
                                    backgroundDrawableLeft = fc2Var3.getBackgroundDrawableLeft() + fc2Var3.getLeft();
                                    backgroundDrawableRight = fc2Var3.getBackgroundDrawableRight() + fc2Var3.getLeft();
                                    int backgroundDrawableTop2 = fc2Var3.getBackgroundDrawableTop() + fc2Var3.getPaddingTop() + fc2Var3.getTop();
                                    int backgroundDrawableBottom2 = fc2Var3.getBackgroundDrawableBottom() + fc2Var3.getPaddingTop() + fc2Var3.getTop();
                                    if ((fc2Var3.getCurrentPosition().l & 4) == 0) {
                                    }
                                    i8 = backgroundDrawableTop2;
                                    if ((fc2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i9 = backgroundDrawableBottom2;
                                    if (fc2Var3.Ma) {
                                    }
                                    i10 = u67Var2.b;
                                    if (i10 != 0) {
                                    }
                                    u67Var2.b = i8;
                                    i11 = u67Var2.d;
                                    if (i11 != 0) {
                                    }
                                    u67Var2.d = i9;
                                    i12 = u67Var2.a;
                                    if (i12 != 0) {
                                    }
                                    u67Var2.a = backgroundDrawableLeft;
                                    i13 = u67Var2.c;
                                    if (i13 != 0) {
                                    }
                                    u67Var2.c = backgroundDrawableRight;
                                }
                            }
                            i22++;
                            i = i6;
                            i2 = 2;
                            f = 0.0f;
                        }
                    }
                    i6 = i;
                    i22++;
                    i = i6;
                    i2 = 2;
                    f = 0.0f;
                }
                i3 = i;
                int i23 = 0;
                while (i23 < arrayList2.size()) {
                    v67 v67Var3 = (v67) arrayList2.get(i23);
                    u67 u67Var3 = v67Var3.m;
                    ArrayList arrayList3 = v67Var3.d;
                    float U1 = u67Var3.m.U1(true);
                    float f5 = u67Var3.a + U1 + u67Var3.e;
                    float f6 = u67Var3.b + u67Var3.f;
                    float f7 = u67Var3.g + u67Var3.c + U1;
                    float f8 = u67Var3.d + u67Var3.h;
                    if (!u67Var3.j) {
                        f6 += u67Var3.m.getTranslationY();
                        f8 += u67Var3.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > hl.M(20.0f) + cv1Var.A0.getMeasuredHeight()) {
                        f8 = hl.M(20.0f) + cv1Var.A0.getMeasuredHeight();
                    }
                    boolean z5 = (u67Var3.m.getScaleX() == f2 && u67Var3.m.getScaleY() == f2) ? false : true;
                    if (z5) {
                        canvas2.save();
                        v67Var = v67Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                        canvas2.scale(u67Var3.m.getScaleX(), u67Var3.m.getScaleY(), dp1.z(f7, f5, 2.0f, f5), dp1.z(f8, f9, 2.0f, f9));
                    } else {
                        v67Var = v67Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                    }
                    int size = arrayList3.size();
                    int i24 = 0;
                    while (true) {
                        if (i24 >= size) {
                            u67Var = u67Var3;
                            z = true;
                            break;
                        }
                        a77 a77Var = (a77) arrayList3.get(i24);
                        u67Var = u67Var3;
                        if (cv1Var.o6[a77.B0(a77Var.k) == cv1Var.l6 ? (char) 0 : (char) 1].indexOfKey(a77Var.e1()) < 0) {
                            z = false;
                            break;
                        } else {
                            i24++;
                            u67Var3 = u67Var;
                        }
                    }
                    float f10 = f8;
                    cv1 cv1Var2 = cv1Var;
                    boolean z6 = z;
                    v67 v67Var4 = v67Var;
                    u67Var.m.K0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, u67Var.k, u67Var.l, z6, 0);
                    if (v67Var4 != currentMessagesGroup3) {
                        u67Var.m = null;
                    }
                    u67Var.o = v67Var4.c;
                    if (z5) {
                        canvas.restore();
                        for (int i25 = 0; i25 < childCount; i25++) {
                            View childAt4 = cv1Var2.A0.getChildAt(i25);
                            if (childAt4 instanceof fc2) {
                                fc2 fc2Var4 = (fc2) childAt4;
                                if (fc2Var4.getCurrentMessagesGroup() == v67Var4) {
                                    int left = fc2Var4.getLeft();
                                    int top = fc2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f10 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    i23++;
                    canvas2 = canvas;
                    cv1Var = cv1Var2;
                    i21 = i5;
                    arrayList2 = arrayList;
                }
                f3 = 0.0f;
                i4 = 2;
            } else {
                i3 = i;
                i4 = i2;
                f3 = f;
            }
            canvas2 = canvas;
            cv1Var = cv1Var;
            i = i3;
            f = f3;
            i2 = i4;
            i21++;
            yq1Var = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D1(Canvas canvas, RectF rectF) {
        float f;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.h3;
        int size = arrayList3.size();
        cv1 cv1Var = this.G3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                fc2 fc2Var = (fc2) arrayList3.get(i);
                if (!cv1Var.Wa(fc2Var, rectF)) {
                    canvas.save();
                    canvas.translate(fc2Var.U1(false) + fc2Var.getLeft(), fc2Var.getY() + fc2Var.getPaddingTop());
                    fc2Var.A1(fc2Var.a() ? fc2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.i3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                fc2 fc2Var2 = (fc2) arrayList4.get(i2);
                if (!cv1Var.Wa(fc2Var2, rectF)) {
                    float U1 = fc2Var2.U1(false) + fc2Var2.getLeft();
                    float y = fc2Var2.getY() + fc2Var2.getPaddingTop();
                    float alpha = fc2Var2.a() ? fc2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(U1, y);
                    fc2Var2.setInvalidatesParent(true);
                    fc2Var2.h1(canvas, alpha);
                    fc2Var2.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.j3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            int i3 = 0;
            while (i3 < size3) {
                fc2 fc2Var3 = (fc2) arrayList5.get(i3);
                if (cv1Var.Wa(fc2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (fc2Var3.getCurrentPosition() == null || (fc2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = fc2Var3.a() ? fc2Var3.getAlpha() : 1.0f;
                    float U12 = fc2Var3.U1(z2) + fc2Var3.getLeft();
                    float y2 = fc2Var3.getY() + fc2Var3.getPaddingTop();
                    canvas.save();
                    v67 currentMessagesGroup = fc2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        u67 u67Var = currentMessagesGroup.m;
                        if (u67Var.j) {
                            float U13 = fc2Var3.U1(z);
                            float f2 = u67Var.a + U13 + u67Var.e;
                            arrayList2 = arrayList5;
                            float f3 = u67Var.b + u67Var.f;
                            float f4 = u67Var.c + U13 + u67Var.g;
                            float f5 = u67Var.d + u67Var.h;
                            if (!u67Var.j) {
                                f3 += fc2Var3.getTranslationY();
                                f5 += fc2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + hl.M(8.0f), f3 + hl.M(8.0f), f4 - hl.M(8.0f), f5 - hl.M(8.0f));
                            if (fc2Var3.getTransitionParams().w0) {
                                canvas.translate(U12, y2);
                                fc2Var3.setInvalidatesParent(true);
                                fc2Var3.Q0(alpha2, canvas, z3);
                                fc2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (fc2Var3.getTransitionParams().w0) {
                    }
                    canvas.restore();
                }
                i3++;
                arrayList5 = arrayList2;
                z = 1;
                z2 = false;
            }
            f = 8.0f;
            arrayList5.clear();
        } else {
            f = 8.0f;
        }
        ArrayList arrayList6 = this.k3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            int i4 = 0;
            while (i4 < size4) {
                fc2 fc2Var4 = (fc2) arrayList6.get(i4);
                if (cv1Var.Wa(fc2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = fc2Var4.getCurrentPosition() != null && (fc2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = fc2Var4.a() ? fc2Var4.getAlpha() : 1.0f;
                    float U14 = fc2Var4.U1(false) + fc2Var4.getLeft();
                    float y3 = fc2Var4.getY() + fc2Var4.getPaddingTop();
                    canvas.save();
                    v67 currentMessagesGroup2 = fc2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        u67 u67Var2 = currentMessagesGroup2.m;
                        if (u67Var2.j) {
                            float U15 = fc2Var4.U1(true);
                            float f6 = u67Var2.a + U15 + u67Var2.e;
                            float f7 = u67Var2.b + u67Var2.f;
                            float f8 = u67Var2.c + U15 + u67Var2.g;
                            arrayList = arrayList6;
                            float f9 = u67Var2.d + u67Var2.h;
                            if (!u67Var2.j) {
                                f7 += fc2Var4.getTranslationY();
                                f9 += fc2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + hl.M(f), f7 + hl.M(f), f8 - hl.M(f), f9 - hl.M(f));
                            if (!z4 && fc2Var4.getTransitionParams().w0) {
                                canvas.translate(U14, y3);
                                fc2Var4.setInvalidatesParent(true);
                                fc2Var4.q1(canvas, alpha3, null);
                                fc2Var4.V0(canvas, alpha3);
                                fc2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(U14, y3);
                        fc2Var4.setInvalidatesParent(true);
                        fc2Var4.q1(canvas, alpha3, null);
                        fc2Var4.V0(canvas, alpha3);
                        fc2Var4.setInvalidatesParent(false);
                    }
                    canvas.restore();
                }
                i4++;
                arrayList6 = arrayList;
            }
            arrayList6.clear();
        }
    }

    public final void E1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        cv1 cv1Var = this.G3;
        if (!z || (velocityTracker = cv1Var.D9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = cv1Var.D9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = cv1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            cv1Var.D9 = null;
        }
        cv1Var.A9 = false;
        cv1Var.C0.R = true;
        l4c l4cVar = cv1Var.n0;
        if (l4cVar != null) {
            l4cVar.settle(f);
        }
    }

    public final void F1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        v67 S6;
        a77 a77Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        cv1 cv1Var = this.G3;
        if (motionEvent != null) {
            cv1Var.R4 = true;
        }
        if (cv1Var.j8() && cv1Var.x9 == null) {
            if (motionEvent == null) {
                if (cv1Var.A9) {
                    E1(false);
                }
                cv1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) cv1Var).inPreviewMode;
                    boolean z3 = (z2 || cv1Var.z7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    cv1Var.z9 = z3;
                    if (z3) {
                        cv1Var.A9 = false;
                        cv1Var.B9 = motionEvent.getX();
                        cv1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = cv1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        cv1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    cv1Var.A9 = false;
                } else if (cv1Var.z9 || cv1Var.A9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (cv1Var.A9) {
                                VelocityTracker velocityTracker2 = cv1Var.D9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                E1(actionMasked == 1);
                            }
                            cv1Var.z9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = cv1Var.D9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - cv1Var.B9;
                    float abs = Math.abs(motionEvent.getY() - cv1Var.C9);
                    if (!cv1Var.z9 || cv1Var.A9 || getScrollState() != 0 || x > (-hl.a1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || cv1Var.B6() == null) {
                        if (cv1Var.A9) {
                            cv1Var.n0.setProgress((-(motionEvent.getX() - cv1Var.B9)) / cv1Var.n0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    cv1Var.C0.R = false;
                    cv1Var.z9 = false;
                    cv1Var.A9 = true;
                    cv1Var.B9 = motionEvent.getX();
                    l4c l4cVar = cv1Var.n0;
                    ValueAnimator valueAnimator = l4cVar.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        l4cVar.K = null;
                    }
                    hl.u1(cv1Var.m1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !cv1Var.E9 && !cv1Var.y9 && cv1Var.x9 == null) {
            z = ((e) cv1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof fc2)) {
                    if (!(pressedChildView instanceof fl1)) {
                        return;
                    }
                    fl1 fl1Var = (fl1) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!fl1Var.U()) {
                        return;
                    }
                    dtc dtcVar = fl1Var.J0;
                    float f = (x2 - fl1Var.L0) - (fl1Var.k0 / 2.0f);
                    float paddingTop = (y - fl1Var.M0) - fl1Var.getPaddingTop();
                    ctc ctcVar = dtcVar.m;
                    if (ctcVar != null && ctcVar.n && dtcVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (cv1Var.x9 != null) {
                    cv1Var.Ac(0.0f);
                }
                cv1Var.x9 = pressedChildView;
                a77 o7 = cv1Var.o7();
                boolean N4 = cv1Var.N4(o7);
                int i = cv1Var.g4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || cv1Var.s4 != cv1Var.getUserConfig().e())) || (((arrayList = cv1Var.p4) != null && arrayList.contains(o7)) || ((cv1Var.Y6(o7) == 1 && (a77.B0(o7.k) == cv1Var.d7 || o7.l5())) || ((cv1Var.h == null && o7.e1() < 0) || (((chat2 = cv1Var.e) != null && gd2.c0(chat2) && !N4) || cv1Var.z7() || (a77.c3(o7.k) && o7.N3())))))) {
                    cv1Var.Ac(0.0f);
                    cv1Var.x9 = null;
                    return;
                } else {
                    this.o3 = motionEvent.getPointerId(0);
                    cv1Var.y9 = true;
                    this.m3 = (int) motionEvent.getX();
                    this.n3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (cv1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.o3) {
            int max = Math.max(hl.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.m3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.n3);
            if (getScrollState() == 0 && cv1Var.y9 && !cv1Var.E9 && max <= (-hl.a1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                cv1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                cv1Var.C0.R = false;
                cv1Var.y9 = false;
                cv1Var.E9 = true;
                this.m3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (cv1Var.E9) {
                if (Math.abs(max) < hl.M(50.0f)) {
                    this.s3 = false;
                } else if (!this.s3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.s3 = true;
                }
                float f2 = max;
                cv1Var.Ac(f2);
                a77 o72 = cv1Var.o7();
                if (o72 != null && (o72.g4() || a77.K4(o72.k))) {
                    cv1Var.ud(false, false);
                }
                View view = cv1Var.x9;
                if (view instanceof fc2) {
                    G1((fc2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (cv1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.o3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = cv1Var.x9;
                if (Math.abs(view2 instanceof fc2 ? ((fc2) view2).U1(false) : view2 instanceof fl1 ? ((fl1) view2).getWalletSlidingOffset() : 0.0f) >= hl.M(50.0f)) {
                    a77 o73 = cv1Var.o7();
                    boolean N42 = cv1Var.N4(o73);
                    tr1 tr1Var = cv1Var.d1;
                    if ((tr1Var == null || tr1Var.getVisibility() != 0 || ((cv1Var.X0 && N42) || o73.X1)) && ((chat = cv1Var.e) == null || ((!gd2.r0(chat) || cv1Var.i8()) && ((!gd2.T(cv1Var.e) || gd2.w(5, cv1Var.e) || cv1Var.e.megagroup) && gd2.n(cv1Var.e))))) {
                        cv1Var.cc(cv1Var.o7());
                    } else {
                        if (o73.c1() != 0 && (S6 = cv1Var.S6(o73.c1())) != null && (a77Var = S6.h) != null) {
                            o73 = a77Var;
                        }
                        cv1Var.F5 = o73;
                        Bundle j = se4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        cv1Var.Va(j, o73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        gk3 gk3Var = new gk3(j);
                        gk3Var.E2 = cv1Var;
                        cv1Var.presentFragment(gk3Var);
                    }
                }
            }
            View view3 = cv1Var.x9;
            float slidingOffsetX = view3 instanceof fc2 ? ((fc2) view3).getSlidingOffsetX() : view3 instanceof fl1 ? ((fl1) view3).getWalletSlidingOffset() : 0.0f;
            this.r3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                cv1Var.x9 = null;
            }
            this.p3 = System.currentTimeMillis();
            this.q3 = 0.0f;
            invalidate();
            cv1Var.y9 = false;
            cv1Var.E9 = false;
            cv1Var.C0.R = true;
        }
    }

    public final void G1(fc2 fc2Var, float f) {
        v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != fc2Var && (childAt instanceof fc2)) {
                fc2 fc2Var2 = (fc2) childAt;
                if (fc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    fc2Var2.setSlidingOffset(f);
                    fc2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // ra9
    public final boolean I0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.G3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        cv1 cv1Var = this.G3;
        cv1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (cv1Var.ma != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-cv1Var.ma) - (cv1Var.ta != 0.0f ? (cv1Var.A0.getMeasuredHeight() - cv1Var.ma) * cv1Var.ta : 0.0f);
            cv1Var.Ya = measuredHeight;
            canvas.translate(0.0f, measuredHeight);
            C1(canvas, null);
            super.dispatchDraw(canvas);
            D1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            C1(canvas, null);
            super.dispatchDraw(canvas);
            D1(canvas, null);
        }
        canvas.restore();
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002b, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r2.f7) <= 200) goto L8;
     */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(android.graphics.Canvas r44) {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yq1.draw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0289, code lost:
    
        if ((r4 & 1) != 0) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x023b, code lost:
    
        if (r8.c != 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x022e, code lost:
    
        if (r7.getTransitionParams().x0 != false) goto L134;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0197  */
    /* JADX WARN: Type inference failed for: r0v44, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v45, types: [sm5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [sm5] */
    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fc2 fc2Var;
        boolean z;
        fc2 fc2Var2;
        fl1 fl1Var;
        int i;
        v67 v67Var;
        int i2;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        boolean z4;
        float f3;
        boolean z5;
        boolean z6;
        int paddingTop;
        fc2 fc2Var3;
        float f4;
        float checkBoxTranslation;
        int layoutHeight;
        float f5;
        int b;
        v67 v67Var2;
        int top;
        ?? r0;
        float checkBoxTranslation2;
        int b2;
        int i3;
        float x;
        float y;
        byte b3;
        a77 a77Var;
        cv1 cv1Var = this.G3;
        if (cv1Var.f8()) {
            invalidate();
        }
        boolean z7 = view == cv1Var.b9;
        boolean z8 = view instanceof fc2;
        if (z8) {
            fc2Var = (fc2) view;
            z = fc2Var.vb.x0;
        } else {
            fc2Var = null;
            z = false;
        }
        if ((!rqa.l0 && ((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z)) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z7 = true;
        }
        if (z8) {
            fc2Var2 = (fc2) view;
            if (cv1Var.F6.contains(fc2Var2)) {
                z7 = true;
            }
            s67 currentPosition = fc2Var2.getCurrentPosition();
            v67Var = fc2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i4 = currentPosition.e;
                int i5 = currentPosition.i;
                if (i4 != i5 && i5 == 1000 && currentPosition.m == null && v67Var.b) {
                    i = fc2Var2.getBackgroundDrawableLeft();
                    i2 = 0;
                    b3 = fc2Var2.M1;
                    if (b3 != 7) {
                    }
                    cv1Var.L8 = fc2Var2;
                    if (!z7) {
                    }
                    if (z7) {
                    }
                    fl1Var = null;
                } else if (currentPosition.m != null) {
                    i2 = view.getBottom() - hl.M((fc2Var2.K2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = fc2Var2.M1;
                    if ((b3 != 7 || b3 == 4) && (a77Var = fc2Var2.Q5) != null && a77Var.D != 5 && MediaController.z().H(fc2Var2.Q5)) {
                        cv1Var.L8 = fc2Var2;
                    }
                    if (!z7) {
                        View view2 = cv1Var.b9;
                        if (view2 instanceof fc2) {
                            fc2 fc2Var4 = (fc2) view2;
                            if (fc2Var4.getCurrentMessagesGroup() != null && fc2Var4.getCurrentMessagesGroup() == v67Var) {
                                z7 = true;
                            }
                        }
                    }
                    if (z7) {
                        fc2Var2.getPhotoImage().getClass();
                    }
                    fl1Var = null;
                }
            }
            i = 0;
            i2 = 0;
            b3 = fc2Var2.M1;
            if (b3 != 7) {
            }
            cv1Var.L8 = fc2Var2;
            if (!z7) {
            }
            if (z7) {
            }
            fl1Var = null;
        } else {
            if (view instanceof fl1) {
                fl1Var = (fl1) view;
                fc2Var2 = null;
            } else {
                fc2Var2 = null;
                fl1Var = null;
            }
            i = 0;
            v67Var = null;
            i2 = 0;
        }
        if (i != 0) {
            canvas.save();
        } else if (i2 != 0) {
            canvas.save();
        }
        if (z7) {
            z7 = false;
        }
        if (z7) {
            z2 = true;
            f = 0.0f;
            z3 = false;
        } else {
            boolean z9 = (fc2Var2 == null || fc2Var2.vb.w1 || v67Var == null || !v67Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float U1 = fc2Var2.U1(true);
                u67 u67Var = v67Var.m;
                z2 = true;
                float f6 = u67Var.c + U1;
                f = 0.0f;
                canvas.clipRect(u67Var.a + U1 + u67Var.e + hl.M(4.0f), u67Var.b + u67Var.f + hl.M(4.0f), (f6 + u67Var.g) - hl.M(4.0f), (u67Var.d + u67Var.h) - hl.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (fc2Var2 != null) {
                mc2 mc2Var = fc2Var2.vb;
                if (mc2Var.w1) {
                    canvas.save();
                    canvas.translate(fc2Var2.getX(), fc2Var2.getY());
                    fc2Var2.d1(canvas);
                    canvas.restore();
                    z3 = mc2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (fc2Var2 == null && fc2Var2.l2()) {
                    canvas.save();
                    canvas.translate(fc2Var2.getX(), fc2Var2.getPaddingTopAnimated() + fc2Var2.getY());
                    fc2Var2.i1(canvas);
                    canvas.restore();
                } else if (fl1Var != null) {
                    canvas.save();
                    canvas.translate(fl1Var.getX(), fl1Var.getY());
                    fl1Var.K(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (fc2Var2 == null) {
            }
            if (fl1Var != null) {
            }
        }
        if (i != 0 || i2 != 0) {
            canvas.restore();
        }
        if (view.getTranslationY() != f) {
            canvas.save();
            f2 = f;
            canvas.translate(f2, view.getTranslationY());
        } else {
            f2 = f;
        }
        if (fc2Var2 != null) {
            fc2Var2.S0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (fc2Var2 != null) {
            a77 messageObject = fc2Var2.getMessageObject();
            s67 currentPosition2 = fc2Var2.getCurrentPosition();
            if (!z7) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || fc2Var2.getTransitionParams().D0 || fc2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & fc2Var2.F()) != 0) {
                                this.j3.add(fc2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i6 = currentPosition2.l;
                                if ((i6 & 8) != 0) {
                                }
                            }
                            this.k3.add(fc2Var2);
                        }
                        if (cv1Var.K8 != null && ((messageObject.g4() || a77.K4(messageObject.k)) && !messageObject.S4() && MediaController.z().H(messageObject))) {
                            ImageReceiver photoImage = fc2Var2.getPhotoImage();
                            x = fc2Var2.getX() + photoImage.L0;
                            y = (cv1Var.A0.getY() + ((fc2Var2.getY() + fc2Var2.getPaddingTop()) + photoImage.M0)) - cv1Var.K8.getTop();
                            if (cv1Var.K8.getTranslationX() == x || cv1Var.K8.getTranslationY() != y) {
                                cv1Var.K8.setTranslationX(x);
                                cv1Var.K8.setTranslationY(y);
                                cv1Var.fragmentView.invalidate();
                                cv1Var.K8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.h3.add(fc2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && fc2Var2.k2()) {
                    this.i3.add(fc2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.j3.add(fc2Var2);
                if (currentPosition2 != null) {
                }
                this.k3.add(fc2Var2);
                if (cv1Var.K8 != null) {
                    ImageReceiver photoImage2 = fc2Var2.getPhotoImage();
                    x = fc2Var2.getX() + photoImage2.L0;
                    y = (cv1Var.A0.getY() + ((fc2Var2.getY() + fc2Var2.getPaddingTop()) + photoImage2.M0)) - cv1Var.K8.getTop();
                    if (cv1Var.K8.getTranslationX() == x) {
                    }
                    cv1Var.K8.setTranslationX(x);
                    cv1Var.K8.setTranslationY(y);
                    cv1Var.fragmentView.invalidate();
                    cv1Var.K8.invalidate();
                }
            }
        }
        if (fc2Var != null) {
            a77 messageObject2 = fc2Var.getMessageObject();
            s67 currentPosition3 = fc2Var.getCurrentPosition();
            ImageReceiver avatarImage = fc2Var.getAvatarImage();
            if (avatarImage != null && cv1Var.l7() < 1.0f) {
                v67 t7 = cv1Var.t7(messageObject2);
                if (!fc2Var.getMessageObject().Z) {
                    cv1Var.A0.getClass();
                    if (RecyclerView.S(view) != -1) {
                        z5 = z2;
                        z6 = (!cv1Var.A0.W1 || (t7 != null && t7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (fc2Var.n()) {
                            if (fc2Var.Ma) {
                                b2 = ((SparseArray) cv1Var.q9.s).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) cv1Var.q9.s).keyAt(b2);
                                }
                            } else {
                                b2 = cv1Var.A0.U(view).b();
                            }
                            if (b2 >= 0) {
                                if (t7 != null) {
                                    ArrayList arrayList = t7.e;
                                    if (currentPosition3 != null) {
                                        int indexOf = arrayList.indexOf(currentPosition3);
                                        f4 = 1.0f;
                                        int size = arrayList.size();
                                        z4 = z3;
                                        if ((currentPosition3.l & 8) == 0) {
                                            i3 = b2 - 1;
                                            int i7 = indexOf + 1;
                                            while (i7 < size) {
                                                fc2Var3 = fc2Var2;
                                                if (((s67) arrayList.get(i7)).c > currentPosition3.d) {
                                                    break;
                                                }
                                                i3--;
                                                i7++;
                                                fc2Var2 = fc2Var3;
                                            }
                                        } else {
                                            i3 = (b2 - size) + indexOf;
                                        }
                                        fc2Var3 = fc2Var2;
                                        if (fc2Var.Ma) {
                                            if (cv1Var.A0.L(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.v0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) cv1Var.q9.s).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.v0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = fc2Var.getCheckBoxTranslation() + fc2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (fc2Var3.getLayoutHeight() + fc2Var3.getTransitionParams().j0 + ((int) (fc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = cv1Var.A0.getMeasuredHeight() - cv1Var.A0.getPaddingBottom();
                                        boolean z10 = ((!fc2Var.n1 || fc2Var.o1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!fc2Var.M2() || fc2Var.getTransitionParams().l2) {
                                            if (fc2Var.getTransitionParams().l2) {
                                                float f7 = fc2Var.getTransitionParams().L1;
                                                if (!fc2Var.M2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) se4.A(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (fc2Var.j()) {
                                            if (fc2Var.Ma) {
                                                b = ((SparseArray) cv1Var.q9.s).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) cv1Var.q9.s).keyAt(b);
                                                }
                                            } else {
                                                b = cv1Var.A0.U(view).b();
                                            }
                                            if (b >= 0) {
                                                int i8 = paddingTop;
                                                int i9 = b;
                                                fc2 fc2Var5 = fc2Var;
                                                float f8 = checkBoxTranslation;
                                                int i10 = 0;
                                                while (i10 < 20) {
                                                    i10++;
                                                    if (t7 != null) {
                                                        ArrayList arrayList2 = t7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            v67Var2 = t7;
                                                            if ((currentPosition3.l & 4) == 0) {
                                                                i9++;
                                                                int i11 = indexOf2 - 1;
                                                                while (i11 >= 0) {
                                                                    int i12 = i11;
                                                                    if (((s67) arrayList2.get(i11)).d < currentPosition3.c) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    i11 = i12 - 1;
                                                                }
                                                            } else {
                                                                i9 = i9 + indexOf2 + 1;
                                                            }
                                                            if (!fc2Var5.m()) {
                                                                ?? r02 = (View) ((SparseArray) cv1Var.q9.s).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                top = r02.getTop() + r02.getPaddingTop();
                                                                if (!(r02 instanceof sm5)) {
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = f8;
                                                                    fc2Var = fc2Var5;
                                                                    break;
                                                                }
                                                                r0 = (sm5) r02;
                                                                checkBoxTranslation2 = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation2 <= 0.0f) {
                                                                    checkBoxTranslation2 = f8;
                                                                }
                                                                if (!r0.j()) {
                                                                    fc2Var = r0;
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = checkBoxTranslation2;
                                                                    break;
                                                                }
                                                                fc2Var5 = r0;
                                                                f8 = checkBoxTranslation2;
                                                                i8 = top;
                                                                t7 = v67Var2;
                                                            } else {
                                                                ub9 L = cv1Var.A0.L(i9);
                                                                if (L == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = L.a;
                                                                top = r03.getTop() + r03.getPaddingTop();
                                                                if (!(r03 instanceof fc2)) {
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = f8;
                                                                    fc2Var = fc2Var5;
                                                                    break;
                                                                }
                                                                r0 = (sm5) r03;
                                                                checkBoxTranslation2 = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation2 <= 0.0f) {
                                                                    checkBoxTranslation2 = f8;
                                                                }
                                                                if (!r0.j()) {
                                                                    fc2Var = r0;
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = checkBoxTranslation2;
                                                                    break;
                                                                }
                                                                fc2Var5 = r0;
                                                                f8 = checkBoxTranslation2;
                                                                i8 = top;
                                                                t7 = v67Var2;
                                                            }
                                                        }
                                                    }
                                                    v67Var2 = t7;
                                                    i9++;
                                                    if (!fc2Var5.m()) {
                                                    }
                                                }
                                                checkBoxTranslation = f8;
                                                fc2Var = fc2Var5;
                                                paddingTop = i8;
                                            }
                                        }
                                        if (layoutHeight - hl.M(48.0f) < paddingTop) {
                                            layoutHeight = hl.M(48.0f) + paddingTop;
                                        }
                                        if (!fc2Var.n()) {
                                            int bottom = z6 ? view.getBottom() : (int) (fc2Var.getDeltaBottom() + fc2Var.getY() + fc2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (fc2Var instanceof fc2) {
                                            fc2 fc2Var6 = fc2Var;
                                            if (fc2Var6.getCurrentMessagesGroup() != null && fc2Var6.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - fc2Var6.getTranslationY());
                                            }
                                        }
                                        if (z5) {
                                            avatarImage.M0 = layoutHeight - hl.M(44.0f);
                                        }
                                        if (fc2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - cv1Var.l7());
                                        } else {
                                            avatarImage.setAlpha(fc2Var.getAlpha() * (1.0f - cv1Var.l7()));
                                            canvas.scale(fc2Var.getScaleX(), fc2Var.getScaleY(), fc2Var.getPivotX() + fc2Var.getX(), fc2Var.getY() + (fc2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z5) {
                                            avatarImage.v0(z2, false);
                                        }
                                        if (cv1Var.l7() <= 0.0f) {
                                            canvas.scale(f5 - cv1Var.l7(), f5 - cv1Var.l7(), avatarImage.w(), avatarImage.x());
                                            f3 = 0.0f;
                                            canvas.translate(cv1Var.l7() * hl.M(24.0f), 0.0f);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        avatarImage.h(canvas, null);
                                        canvas.restore();
                                        if (!z6 && view.getTranslationY() != f3) {
                                            canvas.save();
                                        }
                                        if (view.getTranslationY() != f3) {
                                            canvas.restore();
                                        }
                                        return z4;
                                    }
                                }
                                z4 = z3;
                                fc2Var3 = fc2Var2;
                                f4 = 1.0f;
                                i3 = b2 - 1;
                                if (fc2Var.Ma) {
                                }
                                checkBoxTranslation = fc2Var.getCheckBoxTranslation() + fc2Var.getSlidingOffsetX();
                                layoutHeight = (int) (fc2Var3.getLayoutHeight() + fc2Var3.getTransitionParams().j0 + ((int) (fc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = cv1Var.A0.getMeasuredHeight() - cv1Var.A0.getPaddingBottom();
                                if (fc2Var.n1) {
                                }
                                if (fc2Var.M2()) {
                                }
                                if (fc2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (fc2Var.j()) {
                                }
                                if (layoutHeight - hl.M(48.0f) < paddingTop) {
                                }
                                if (!fc2Var.n()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (fc2Var instanceof fc2) {
                                }
                                if (z5) {
                                }
                                if (fc2Var.a()) {
                                }
                                if (z5) {
                                }
                                if (cv1Var.l7() <= 0.0f) {
                                }
                                avatarImage.h(canvas, null);
                                canvas.restore();
                                if (!z6) {
                                    canvas.save();
                                }
                                if (view.getTranslationY() != f3) {
                                }
                                return z4;
                            }
                        }
                        z4 = z3;
                        fc2Var3 = fc2Var2;
                        f4 = 1.0f;
                        checkBoxTranslation = fc2Var.getCheckBoxTranslation() + fc2Var.getSlidingOffsetX();
                        layoutHeight = (int) (fc2Var3.getLayoutHeight() + fc2Var3.getTransitionParams().j0 + ((int) (fc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = cv1Var.A0.getMeasuredHeight() - cv1Var.A0.getPaddingBottom();
                        if (fc2Var.n1) {
                        }
                        if (fc2Var.M2()) {
                        }
                        if (fc2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (fc2Var.j()) {
                        }
                        if (layoutHeight - hl.M(48.0f) < paddingTop) {
                        }
                        if (!fc2Var.n()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (fc2Var instanceof fc2) {
                        }
                        if (z5) {
                        }
                        if (fc2Var.a()) {
                        }
                        if (z5) {
                        }
                        if (cv1Var.l7() <= 0.0f) {
                        }
                        avatarImage.h(canvas, null);
                        canvas.restore();
                        if (!z6) {
                        }
                        if (view.getTranslationY() != f3) {
                        }
                        return z4;
                    }
                }
                z5 = false;
                if (cv1Var.A0.W1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (fc2Var.n()) {
                }
                z4 = z3;
                fc2Var3 = fc2Var2;
                f4 = 1.0f;
                checkBoxTranslation = fc2Var.getCheckBoxTranslation() + fc2Var.getSlidingOffsetX();
                layoutHeight = (int) (fc2Var3.getLayoutHeight() + fc2Var3.getTransitionParams().j0 + ((int) (fc2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = cv1Var.A0.getMeasuredHeight() - cv1Var.A0.getPaddingBottom();
                if (fc2Var.n1) {
                }
                if (fc2Var.M2()) {
                }
                if (fc2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (fc2Var.j()) {
                }
                if (layoutHeight - hl.M(48.0f) < paddingTop) {
                }
                if (!fc2Var.n()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (fc2Var instanceof fc2) {
                }
                if (z5) {
                }
                if (fc2Var.a()) {
                }
                if (z5) {
                }
                if (cv1Var.l7() <= 0.0f) {
                }
                avatarImage.h(canvas, null);
                canvas.restore();
                if (!z6) {
                }
                if (view.getTranslationY() != f3) {
                }
                return z4;
            }
        }
        z4 = z3;
        f3 = 0.0f;
        if (view.getTranslationY() != f3) {
        }
        return z4;
    }

    @Override // ra9
    public final void n1(View view, float f, float f2, boolean z) {
        v67 currentMessagesGroup;
        super.n1(view, f, f2, z);
        if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            a77 messageObject = fc2Var.getMessageObject();
            if (messageObject.I3() || messageObject.U2() || (currentMessagesGroup = fc2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof fc2)) {
                    fc2 fc2Var2 = (fc2) childAt;
                    if (fc2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        fc2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        int i;
        jd2 jd2Var;
        int i2;
        float f3;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i5;
        yq1 yq1Var;
        Paint paint;
        Paint paint2;
        float f4;
        float f5;
        float f6;
        yl4 yl4Var;
        float f7;
        float f8;
        Paint paint3;
        float f9;
        Paint paint4;
        Paint paint5;
        float f10;
        float f11;
        Paint paint6;
        trb trbVar;
        float f12;
        yl4 yl4Var2;
        float f13;
        int i6;
        Paint paint7;
        super.onDraw(canvas);
        cv1 cv1Var = this.G3;
        View view = cv1Var.x9;
        if (view != null) {
            float slidingOffsetX = view instanceof fc2 ? ((fc2) view).getSlidingOffsetX() : view instanceof fl1 ? ((fl1) view).getWalletSlidingOffset() : 0.0f;
            if (!cv1Var.y9 && !cv1Var.E9 && this.r3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.p3) / 180.0f) + this.q3;
                this.q3 = f14;
                if (f14 > 1.0f) {
                    this.q3 = 1.0f;
                    f14 = 1.0f;
                }
                this.p3 = currentTimeMillis;
                float interpolation = (1.0f - hl.F.getInterpolation(f14)) * this.r3;
                if (interpolation == 0.0f) {
                    this.r3 = 0.0f;
                }
                View view2 = cv1Var.x9;
                if (view2 instanceof fc2) {
                    G1((fc2) view2, interpolation);
                }
                cv1Var.Ac(interpolation);
                a77 o7 = cv1Var.o7();
                if (o7 != null && (o7.g4() || a77.K4(o7.k))) {
                    cv1Var.ud(false, false);
                }
                float f15 = this.q3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    cv1Var.Ac(0.0f);
                    cv1Var.x9 = null;
                }
                invalidate();
            }
            if (cv1Var.x9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                Paint a1 = a1("paintChatActionBackground");
                Paint paint8 = xrb.h2;
                Paint paint9 = this.u3;
                if (paint9.getColor() != a1.getColor()) {
                    paint9.setColor(a1.getColor());
                }
                Paint paint10 = this.v3;
                if (paint10.getColor() != paint8.getColor()) {
                    paint10.setColor(paint8.getColor());
                }
                if (paint9.getShader() != a1.getShader()) {
                    paint9.setShader(a1.getShader());
                }
                if (paint10.getShader() != paint8.getShader()) {
                    paint10.setShader(paint8.getShader());
                }
                yl4 yl4Var3 = this.y3;
                float f16 = yl4Var3.a;
                f = 255.0f;
                float f17 = this.t3;
                float f18 = f16 / f17;
                f2 = 2.0f;
                int color = paint10.getColor();
                if (f18 > 1.0f) {
                    this.C3 = true;
                }
                View view3 = cv1Var.x9;
                i = 2;
                float U1 = view3 instanceof fc2 ? ((fc2) view3).U1(false) : view3 instanceof fl1 ? ((fl1) view3).getWalletSlidingOffset() : 0.0f;
                yl4 yl4Var4 = this.w3;
                float f19 = yl4Var4.a;
                yl4 yl4Var5 = this.A3;
                pta ptaVar = this.B3;
                pta ptaVar2 = this.z3;
                if (f19 == 0.0f) {
                    ptaVar2.d();
                    paint = a1;
                    paint2 = paint8;
                    ptaVar2.m.i = 0.0d;
                    yl4Var3.a = 0.0f;
                    ptaVar.d();
                    ptaVar.m.i = 0.0d;
                    yl4Var5.a = 0.0f;
                    this.C3 = false;
                } else {
                    paint = a1;
                    paint2 = paint8;
                }
                if (((float) ptaVar2.m.i) != f17) {
                    f4 = 1.0f;
                    f5 = xxe.a(((-U1) - hl.M(20.0f)) / hl.M(30.0f), 0.0f, 1.0f);
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                if (f5 == f4) {
                    qta qtaVar = ptaVar2.m;
                    f6 = 20.0f;
                    yl4Var = yl4Var5;
                    if (((float) qtaVar.i) != f17) {
                        double d = f17;
                        qtaVar.i = d;
                        ptaVar2.h();
                        ptaVar.m.i = d;
                        ptaVar.h();
                    }
                } else {
                    f6 = 20.0f;
                    yl4Var = yl4Var5;
                }
                float f20 = U1 <= ((float) (-hl.M(f6))) ? f17 : 0.0f;
                pta ptaVar3 = this.x3;
                qta qtaVar2 = ptaVar3.m;
                if (f20 != ((float) qtaVar2.i)) {
                    qtaVar2.i = f20;
                    if (!ptaVar3.f) {
                        ptaVar3.h();
                    }
                }
                float f21 = yl4Var4.a / f17;
                a77 o72 = cv1Var.o7();
                float measuredWidth = (U1 * ((o72 == null || !o72.N3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (cv1Var.x9.getMeasuredHeight() / 2.0f) + cv1Var.x9.getTop();
                if (this.C3) {
                    f8 = f18;
                    f7 = 0.0f;
                } else {
                    f7 = 1.0f - f18;
                    f8 = f21;
                }
                int i7 = xrb.d6;
                trb trbVar2 = this.o2;
                boolean z = fn2.h(xrb.v0(i7, trbVar2)) <= 0.5d;
                if (f21 != 0.0f) {
                    RectF rectF = hl.P;
                    yl4 yl4Var6 = yl4Var;
                    rectF.set((int) ((paint9.getStrokeWidth() / 2.0f) + (measuredWidth - (hl.M(16.0f) * f8))), (int) ((paint9.getStrokeWidth() / 2.0f) + (measuredHeight - (hl.M(16.0f) * f8))), (int) (((hl.M(16.0f) * f8) + measuredWidth) - (paint9.getStrokeWidth() / 2.0f)), (int) (((hl.M(16.0f) * f8) + measuredHeight) - (paint9.getStrokeWidth() / 2.0f)));
                    xrb.q(0.0f, getY() + rectF.top, getMeasuredWidth(), hl.q.y);
                    if (f18 == 0.0f) {
                        int alpha = paint9.getAlpha();
                        paint9.setAlpha((int) (alpha * f21));
                        float f22 = f5 * 360.0f;
                        f9 = f21;
                        paint5 = paint;
                        f11 = f17;
                        trbVar = trbVar2;
                        f10 = measuredWidth;
                        paint6 = paint2;
                        f12 = f5;
                        yl4Var2 = yl4Var6;
                        canvas.drawArc(rectF, -90.0f, f22, false, paint9);
                        paint9.setAlpha(alpha);
                        if (cv1Var.Da.g()) {
                            int alpha2 = paint10.getAlpha();
                            paint4 = paint10;
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha2 * f9));
                            paint3 = paint9;
                            canvas2 = canvas;
                            canvas2.drawArc(rectF, -90.0f, f22, false, paint4);
                        } else {
                            paint3 = paint9;
                            paint4 = paint10;
                            canvas2 = canvas;
                        }
                    } else {
                        canvas2 = canvas;
                        paint3 = paint9;
                        f9 = f21;
                        paint4 = paint10;
                        paint5 = paint;
                        f10 = measuredWidth;
                        f11 = f17;
                        paint6 = paint2;
                        trbVar = trbVar2;
                        f12 = f5;
                        yl4Var2 = yl4Var6;
                    }
                } else {
                    canvas2 = canvas;
                    paint3 = paint9;
                    f9 = f21;
                    paint4 = paint10;
                    paint5 = paint;
                    f10 = measuredWidth;
                    f11 = f17;
                    paint6 = paint2;
                    trbVar = trbVar2;
                    f12 = f5;
                    yl4Var2 = yl4Var;
                }
                RectF rectF2 = hl.P;
                rectF2.set((int) (f10 - (hl.M(16.0f) * f8)), (int) (measuredHeight - (hl.M(16.0f) * f8)), (int) ((hl.M(16.0f) * f8) + f10), (int) ((hl.M(16.0f) * f8) + measuredHeight));
                int measuredWidth2 = getMeasuredWidth();
                Point point = hl.q;
                xrb.q(0.0f, getY() + rectF2.top, measuredWidth2, point.y);
                this.D3.rewind();
                Path.Direction direction = Path.Direction.CW;
                this.D3.addRoundRect(rectF2, hl.M(16.0f) * f8, hl.M(16.0f) * f8, direction);
                int alpha3 = paint5.getAlpha();
                float f23 = f9 * 0.6f * f12;
                int i8 = (int) (alpha3 * f23);
                Paint paint11 = paint5;
                paint11.setAlpha(i8);
                canvas2.drawPath(this.D3, paint11);
                paint11.setAlpha(alpha3);
                if (cv1Var.Da.g()) {
                    int alpha4 = xrb.h2.getAlpha();
                    if (z) {
                        f13 = f7;
                        xrb.h2.setColor(-1);
                    } else {
                        f13 = f7;
                    }
                    xrb.h2.setAlpha((int) (alpha4 * f23));
                    canvas2.drawPath(this.D3, xrb.h2);
                    xrb.h2.setAlpha(alpha4);
                } else {
                    f13 = f7;
                }
                int i9 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
                if (i9 != 0) {
                    i6 = i9;
                    paint7 = paint6;
                    rectF2.set((int) (f10 - (hl.M(16.0f) * f13)), (int) (measuredHeight - (hl.M(16.0f) * f13)), (int) ((hl.M(16.0f) * f13) + f10), (int) ((hl.M(16.0f) * f13) + measuredHeight));
                    this.D3.rewind();
                    this.D3.addRoundRect(rectF2, hl.M(16.0f), hl.M(16.0f), direction);
                    canvas2.save();
                    canvas2.clipPath(this.D3, Region.Op.DIFFERENCE);
                } else {
                    i6 = i9;
                    paint7 = paint6;
                }
                rectF2.set((int) (f10 - (hl.M(16.0f) * f8)), (int) (measuredHeight - (hl.M(16.0f) * f8)), (int) ((hl.M(16.0f) * f8) + f10), (int) ((hl.M(16.0f) * f8) + measuredHeight));
                xrb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                this.D3.rewind();
                this.D3.addRoundRect(rectF2, hl.M(16.0f) * f8, hl.M(16.0f) * f8, direction);
                int alpha5 = paint11.getAlpha();
                float f24 = 0.4f * f9;
                paint11.setAlpha((int) (alpha5 * f24));
                canvas2.drawPath(this.D3, paint11);
                paint11.setAlpha(alpha5);
                if (cv1Var.Da.g()) {
                    int alpha6 = xrb.h2.getAlpha();
                    if (z) {
                        xrb.h2.setColor(-1);
                    }
                    xrb.h2.setAlpha((int) (f24 * alpha6));
                    canvas2.drawPath(this.D3, xrb.h2);
                    xrb.h2.setAlpha(alpha6);
                }
                if (i6 != 0) {
                    canvas2.restore();
                }
                float f25 = yl4Var2.a / f11;
                if (f25 != 0.0f && f25 != 1.0f) {
                    float f26 = f25 + 1.0f;
                    float strokeWidth = paint3.getStrokeWidth();
                    float f27 = (1.0f - f25) * strokeWidth;
                    if (f27 != 0.0f) {
                        rectF2.set((int) ((f10 - (hl.M(16.0f) * f26)) + f27), (int) ((measuredHeight - (hl.M(16.0f) * f26)) + f27), (int) (((hl.M(16.0f) * f26) + f10) - f27), (int) (((hl.M(16.0f) * f26) + measuredHeight) - f27));
                        xrb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                        int alpha7 = paint3.getAlpha();
                        paint3.setAlpha((int) (alpha7 * f9));
                        paint3.setStrokeWidth(f27);
                        canvas2.drawRoundRect(rectF2, hl.M(16.0f) * f26, hl.M(16.0f) * f26, paint3);
                        paint3.setStrokeWidth(strokeWidth);
                        paint3.setAlpha(alpha7);
                        if (cv1Var.Da.g()) {
                            int alpha8 = paint4.getAlpha();
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha8 * f9));
                            paint4.setStrokeWidth(f27);
                            canvas2.drawRoundRect(rectF2, hl.M(16.0f) * f26, hl.M(16.0f) * f26, paint4);
                            paint4.setStrokeWidth(strokeWidth);
                        }
                    }
                }
                int i10 = (int) (f9 * 255.0f);
                Drawable drawable = trbVar != null ? trbVar.getDrawable("drawableReplyIcon") : null;
                if (drawable == null) {
                    drawable = xrb.P0("drawableReplyIcon");
                }
                drawable.setAlpha(i10);
                drawable.setBounds((int) (f10 - ((drawable.getIntrinsicWidth() / 2) * f8)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f8)), (int) (((drawable.getIntrinsicWidth() / 2) * f8) + f10), (int) (((drawable.getIntrinsicHeight() / 2) * f8) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(lq7.d4);
                paint4.setColor(color);
                paint7.setColor(color);
                if (cv1Var.ma != 0.0f || cv1Var.isInPreviewMode() || cv1Var.ob || (i2 = cv1Var.g4) == 3 || i2 == 1) {
                    jd2Var = cv1Var.oa;
                    if (jd2Var == null) {
                        jd2Var.P = 0.0f;
                        jd2Var.O = false;
                        return;
                    }
                    return;
                }
                canvas2.save();
                if (cv1Var.ta != 0.0f) {
                    float measuredHeight2 = cv1Var.A0.getMeasuredHeight() - cv1Var.ma;
                    cv1 cv1Var2 = cv1Var.sa;
                    f3 = (measuredHeight2 + (cv1Var2 == null ? 0.0f : cv1Var2.na)) * cv1Var.ta;
                } else {
                    f3 = 0.0f;
                }
                canvas2.translate(0.0f, (getMeasuredHeight() - cv1Var.ab) - f3);
                if (cv1Var.oa == null) {
                    i5 = ((e) cv1Var).currentAccount;
                    jd2 jd2Var2 = new jd2(i5, cv1Var.fragmentView, cv1Var.l6, cv1Var.Ta, cv1Var.Ua, cv1Var.c(), cv1Var.Da);
                    cv1Var.oa = jd2Var2;
                    jd2Var2.T = cv1Var.ud.e;
                    ArrayList arrayList = cv1Var.Ub;
                    if (arrayList == null || arrayList.isEmpty()) {
                        boolean z2 = cv1Var.x4;
                        jd2 jd2Var3 = cv1Var.oa;
                        if (z2) {
                            jd2Var3.h();
                        } else {
                            jd2Var3.f();
                        }
                    } else {
                        cv1Var.oa.g((TLRPC.Chat) cv1Var.Ub.get(0));
                    }
                    jd2 jd2Var4 = cv1Var.oa;
                    jd2Var4.G.I();
                    wl wlVar = jd2Var4.l0;
                    if (wlVar != null && (yq1Var = jd2Var4.b0) != null) {
                        wlVar.b(yq1Var);
                    }
                    lq7.f(jd2Var4.f0).b(jd2Var4, i);
                }
                jd2 jd2Var5 = cv1Var.oa;
                int measuredWidth3 = getMeasuredWidth() - (cv1Var.d8() ? hl.M(71.0f) : 0);
                ImageReceiver imageReceiver = jd2Var5.G;
                TextPaint textPaint = jd2Var5.f;
                TextPaint textPaint2 = jd2Var5.h;
                boolean z3 = jd2Var5.Y;
                if (measuredWidth3 != jd2Var5.c || (z3 && (tL_forumTopic = jd2Var5.I) != null && jd2Var5.J != tL_forumTopic.id)) {
                    jd2Var5.d = hl.M(56.0f) / f2;
                    jd2Var5.c = measuredWidth3;
                    TLRPC.Chat chat = jd2Var5.H;
                    if (chat != null) {
                        M0 = chat.title;
                    } else {
                        TLRPC.TL_forumTopic tL_forumTopic2 = jd2Var5.I;
                        if (tL_forumTopic2 != null) {
                            M0 = tL_forumTopic2.title;
                        } else {
                            if (z3) {
                                i3 = 0;
                                M0 = xd6.a0(null, null, 2131743953, ef7.s1(jd2Var5.f0).M0(Long.valueOf(-jd2Var5.j0)).title);
                            } else {
                                i3 = 0;
                                M0 = xd6.M0(2131743956, null);
                            }
                            int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                            jd2Var5.y = measureText;
                            int y = b00.y(60.0f, jd2Var5.c, measureText);
                            jd2Var5.y = y;
                            jd2Var5.s = i4b.c(M0, textPaint, y, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y, 1, true);
                            if (!jd2Var5.W) {
                                M02 = xd6.M0(2131743954, null);
                                M03 = xd6.M0(2131746046, null);
                            } else if (z3) {
                                M02 = xd6.M0(2131743952, null);
                                M03 = xd6.M0(2131746045, null);
                            } else {
                                boolean z4 = jd2Var5.X;
                                if (z4 && (i4 = jd2Var5.a) != jd2Var5.g0 && i4 != 0) {
                                    M02 = xd6.M0(2131743958, null);
                                    M03 = xd6.M0(2131746049, null);
                                } else if (z4) {
                                    M02 = xd6.M0(2131743955, null);
                                    M03 = xd6.M0(2131746047, null);
                                } else {
                                    M02 = xd6.M0(2131743957, null);
                                    M03 = xd6.M0(2131746048, null);
                                }
                            }
                            int measureText2 = (int) textPaint2.measureText(M02);
                            jd2Var5.E = measureText2;
                            jd2Var5.E = b00.y(60.0f, jd2Var5.c, measureText2);
                            int i11 = jd2Var5.E;
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            jd2Var5.w = new StaticLayout(M02, textPaint2, i11, alignment, 1.0f, 0.0f, false);
                            int measureText3 = (int) textPaint2.measureText(M03);
                            jd2Var5.F = measureText3;
                            jd2Var5.F = b00.y(60.0f, jd2Var5.c, measureText3);
                            jd2Var5.x = new StaticLayout(M03, textPaint2, jd2Var5.F, alignment, 1.0f, 0.0f, false);
                            imageReceiver.i0((jd2Var5.c / f2) - (hl.M(40.0f) / f2), (hl.M(12.0f) + jd2Var5.d) - (hl.M(40.0f) / f2), hl.M(40.0f), hl.M(40.0f));
                            imageReceiver.q0((int) (hl.M(40.0f) / f2));
                            jd2Var5.d0.d(hl.M(28.0f), hl.M(100.0f));
                            if (z3) {
                                jd2Var5.J = jd2Var5.I == null ? 0L : r3.id;
                            }
                        }
                    }
                    i3 = 0;
                    int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                    jd2Var5.y = measureText4;
                    int y2 = b00.y(60.0f, jd2Var5.c, measureText4);
                    jd2Var5.y = y2;
                    jd2Var5.s = i4b.c(M0, textPaint, y2, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y2, 1, true);
                    if (!jd2Var5.W) {
                    }
                    int measureText22 = (int) textPaint2.measureText(M02);
                    jd2Var5.E = measureText22;
                    jd2Var5.E = b00.y(60.0f, jd2Var5.c, measureText22);
                    int i112 = jd2Var5.E;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    jd2Var5.w = new StaticLayout(M02, textPaint2, i112, alignment2, 1.0f, 0.0f, false);
                    int measureText32 = (int) textPaint2.measureText(M03);
                    jd2Var5.F = measureText32;
                    jd2Var5.F = b00.y(60.0f, jd2Var5.c, measureText32);
                    jd2Var5.x = new StaticLayout(M03, textPaint2, jd2Var5.F, alignment2, 1.0f, 0.0f, false);
                    imageReceiver.i0((jd2Var5.c / f2) - (hl.M(40.0f) / f2), (hl.M(12.0f) + jd2Var5.d) - (hl.M(40.0f) / f2), hl.M(40.0f), hl.M(40.0f));
                    imageReceiver.q0((int) (hl.M(40.0f) / f2));
                    jd2Var5.d0.d(hl.M(28.0f), hl.M(100.0f));
                    if (z3) {
                    }
                }
                float min = Math.min(1.0f, cv1Var.ma / hl.M(110.0f));
                canvas2.translate(cv1Var.d8() ? hl.V1(cv1Var.l7(), hl.M(32.0f), hl.M(71.0f)) : 0.0f, -(cv1Var.s7(f5c.c) + cv1Var.U.getInputBubbleHeight() + cv1Var.w.d() + hl.M(10.0f)));
                cv1Var.oa.a(canvas2, cv1Var.A0, min, 1.0f - cv1Var.ta);
                canvas2.restore();
                if (cv1Var.sa != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, r2.A0.getMeasuredWidth(), cv1Var.sa.A0.getMeasuredHeight(), (int) (cv1Var.ta * f), 31);
                    canvas2.translate(0.0f, (getMeasuredHeight() - cv1Var.ma) - f3);
                    cv1Var.sa.A0.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        f = 255.0f;
        f2 = 2.0f;
        i = 2;
        if (cv1Var.ma != 0.0f) {
        }
        jd2Var = cv1Var.oa;
        if (jd2Var == null) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.G3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x49 x49Var;
        a aVar;
        cv1 cv1Var = this.G3;
        rt1 rt1Var = cv1Var.w9;
        rt1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hl.r(rt1Var.f0);
            rt1Var.z = false;
        }
        if (!this.W1 && ((x49Var = cv1Var.wa) == null || !x49Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) cv1Var).actionBar;
            if (aVar.y() || cv1Var.a8()) {
                return onInterceptTouchEvent;
            }
            F1(motionEvent);
            if (onInterceptTouchEvent || cv1Var.A9) {
                return true;
            }
        }
        return false;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yq1 yq1Var;
        lt1 lt1Var;
        View view;
        a77 messageObject;
        cv1 cv1Var = this.G3;
        if (cv1Var.xb && cv1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            cv1Var.ca = true;
            cv1Var.Qc();
        }
        if (cv1Var.xb && cv1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && cv1Var.D0 != null) {
            cv1Var.xb = false;
            cv1Var.C0.G = false;
            a77 a77Var = (a77) cv1Var.G6[0].get(cv1Var.yb);
            int indexOf = a77Var != null ? cv1Var.M6.indexOf(a77Var) : -1;
            if (indexOf >= 0) {
                cv1Var.C0.h1(cv1Var.D0.K + indexOf, Math.max(hl.M(50.0f) + cv1Var.f7(a77Var), hl.M(cv1Var.Bb ? 47.0f : 102.0f)), false);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (cv1Var.yb != 0 && (yq1Var = cv1Var.A0) != null && (lt1Var = cv1Var.D0) != null && !lt1Var.O && !yq1Var.W1) {
            int childCount = yq1Var.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    view = null;
                    break;
                }
                view = cv1Var.A0.getChildAt(i5);
                if ((view instanceof fc2) && (messageObject = ((fc2) view).getMessageObject()) != null && messageObject.e1() == cv1Var.yb && a77.B0(messageObject.k) == cv1Var.l6) {
                    break;
                } else {
                    i5++;
                }
            }
            int i6 = cv1Var.zb;
            if (view == null) {
                if (i6 != Integer.MIN_VALUE) {
                    cv1Var.Xa();
                }
            } else if (i6 != Integer.MIN_VALUE) {
                int top = view.getTop() - i6;
                if (top != 0) {
                    cv1Var.A0.scrollBy(0, top);
                }
            } else if (cv1Var.A0.getPaddingTop() > 0 && !cv1Var.xb) {
                cv1Var.zb = view.getTop();
            }
        }
        int i7 = this.g3;
        int i8 = i3 - i;
        if (i7 != i8) {
            if (i7 != 0) {
                cv1Var.F7(false);
            }
            this.g3 = i8;
        }
        int measuredHeight = getMeasuredHeight();
        if (this.F3 != measuredHeight) {
            this.E3 = true;
            ar1 ar1Var = cv1Var.B0;
            if (ar1Var != null) {
                ar1Var.g();
            }
            cv1Var.q9.e();
            this.E3 = false;
            this.F3 = measuredHeight;
        }
        cv1Var.j6 = false;
        rt1 rt1Var = cv1Var.w9;
        if (rt1Var != null && rt1Var.w()) {
            cv1Var.w9.v();
        }
        cv1Var.N7();
        cv1Var.f8();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        jd2 jd2Var;
        cv1 cv1Var = this.G3;
        fm0 fm0Var = cv1Var.ud;
        rt1 rt1Var = cv1Var.w9;
        rt1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hl.r(rt1Var.f0);
            rt1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            cv1Var.Ra = true;
        }
        if (cv1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, cv1Var.ma / hl.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (jd2Var = cv1Var.oa) == null || jd2Var.S) {
                jd2 jd2Var2 = cv1Var.oa;
                if (jd2Var2 != null && jd2Var2.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    jd2 jd2Var3 = cv1Var.oa;
                    if (currentTimeMillis - jd2Var3.V < 500 && jd2Var3.N) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        cv1Var.pa = animatorSet;
                        if (cv1Var.oa != null) {
                            fm0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(cv1Var.ma, hl.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wq1
                            public final /* synthetic */ yq1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                yq1 yq1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        cv1 cv1Var2 = yq1Var.G3;
                                        cv1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        cv1 cv1Var3 = yq1Var.G3;
                                        cv1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        cv1 cv1Var4 = yq1Var.G3;
                                        cv1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var4.A0.invalidate();
                                        break;
                                    default:
                                        cv1 cv1Var5 = yq1Var.G3;
                                        cv1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(v43.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(hl.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wq1
                            public final /* synthetic */ yq1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                yq1 yq1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        cv1 cv1Var2 = yq1Var.G3;
                                        cv1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        cv1 cv1Var3 = yq1Var.G3;
                                        cv1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        cv1 cv1Var4 = yq1Var.G3;
                                        cv1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var4.A0.invalidate();
                                        break;
                                    default:
                                        cv1 cv1Var5 = yq1Var.G3;
                                        cv1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cv1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(jb2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(cv1Var.ma, 0.0f);
                cv1Var.pa = ofFloat3;
                if (cv1Var.oa != null) {
                    fm0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wq1
                    public final /* synthetic */ yq1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        yq1 yq1Var = this.b;
                        switch (b5) {
                            case 0:
                                cv1 cv1Var2 = yq1Var.G3;
                                cv1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var2.A0.invalidate();
                                break;
                            case 1:
                                cv1 cv1Var3 = yq1Var.G3;
                                cv1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var3.A0.invalidate();
                                break;
                            case 2:
                                cv1 cv1Var4 = yq1Var.G3;
                                cv1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var4.A0.invalidate();
                                break;
                            default:
                                cv1 cv1Var5 = yq1Var.G3;
                                cv1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(jb2.V);
                ofFloat3.start();
            } else if (jd2Var.L != 1.0f) {
                float f = cv1Var.ma;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, hl.M(8.0f) + f);
                cv1Var.pa = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wq1
                    public final /* synthetic */ yq1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        yq1 yq1Var = this.b;
                        switch (b5) {
                            case 0:
                                cv1 cv1Var2 = yq1Var.G3;
                                cv1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var2.A0.invalidate();
                                break;
                            case 1:
                                cv1 cv1Var3 = yq1Var.G3;
                                cv1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var3.A0.invalidate();
                                break;
                            case 2:
                                cv1 cv1Var4 = yq1Var.G3;
                                cv1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var4.A0.invalidate();
                                break;
                            default:
                                cv1 cv1Var5 = yq1Var.G3;
                                cv1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cv1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                v43 v43Var = v43.f;
                ofFloat4.setInterpolator(v43Var);
                ofFloat4.start();
                final jd2 jd2Var4 = cv1Var.oa;
                io1 io1Var = new io1(this, (byte) 4);
                AnimatorSet animatorSet2 = jd2Var4.K;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    jd2Var4.K.cancel();
                }
                jd2Var4.Z = io1Var;
                jd2Var4.K = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(jd2Var4.L, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hd2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        jd2 jd2Var5 = jd2Var4;
                        jd2Var5.getClass();
                        switch (b5) {
                            case 0:
                                jd2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                jd2Var5.U.invalidate();
                                yq1 yq1Var = jd2Var5.b0;
                                if (yq1Var != null) {
                                    yq1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                jd2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yq1 yq1Var2 = jd2Var5.b0;
                                if (yq1Var2 != null) {
                                    yq1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(jd2Var4.M, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hd2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        jd2 jd2Var5 = jd2Var4;
                        jd2Var5.getClass();
                        switch (b5) {
                            case 0:
                                jd2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                jd2Var5.U.invalidate();
                                yq1 yq1Var = jd2Var5.b0;
                                if (yq1Var != null) {
                                    yq1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                jd2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yq1 yq1Var2 = jd2Var5.b0;
                                if (yq1Var2 != null) {
                                    yq1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                jd2Var4.K.addListener(new lb1((Object) jd2Var4, (byte) 22));
                jd2Var4.K.playTogether(ofFloat5, ofFloat6);
                jd2Var4.K.setDuration(120L);
                jd2Var4.K.setInterpolator(v43Var);
                jd2Var4.K.start();
            } else {
                cv1Var.F4();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) cv1Var).actionBar;
            if (aVar.y() || cv1Var.a8()) {
                return onTouchEvent;
            }
            F1(motionEvent);
            if (cv1Var.E9 || cv1Var.A9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.G3.i9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        dq9 f4;
        k5d k5dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.G3.x9;
        if (view != null) {
            if ((view instanceof fc2) && (f4 = ((fc2) view).f4()) != null && (k5dVar = f4.g0) != null && f4.h0 && k5dVar.w && !k5dVar.E) {
                if (!k5dVar.x) {
                    return;
                }
                if (!k5dVar.y && (k5dVar.L & 3) != 1) {
                    return;
                }
            }
            F1(null);
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.E3) {
            return;
        }
        lv1 lv1Var = this.G3.Jc;
        if (lv1Var.b != 0) {
            int childCount = lv1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                lv1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(cb9 cb9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(cb9Var);
    }

    @Override // ra9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            cv1 cv1Var = this.G3;
            cv1Var.M7();
            cv1Var.O7();
        }
    }
}
