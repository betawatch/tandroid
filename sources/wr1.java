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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wr1 extends ru1 {
    public final bm4 A3;
    public final qsa B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final /* synthetic */ zv1 G3;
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
    public final bm4 w3;
    public final qsa x3;
    public final bm4 y3;
    public final qsa z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr1(zv1 zv1Var, Context context, xv1 xv1Var) {
        super(zv1Var, context, xv1Var);
        this.G3 = zv1Var;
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
        bm4 bm4Var = new bm4(0.0f);
        this.w3 = bm4Var;
        qsa qsaVar = new qsa(bm4Var);
        qsaVar.h = 0.0f;
        qsaVar.g = 2000.0f;
        qsaVar.m = bq1.j(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        qsaVar.b(new zt3(this) { // from class: vr1
            public final /* synthetic */ wr1 b;

            {
                this.b = this;
            }

            @Override // zt3
            public final void a(qsa qsaVar2, float f, float f2) {
                byte b3 = b2;
                wr1 wr1Var = this.b;
                switch (b3) {
                    case 0:
                        wr1Var.invalidate();
                        break;
                    case 1:
                        wr1Var.invalidate();
                        break;
                    default:
                        wr1Var.invalidate();
                        break;
                }
            }
        });
        this.x3 = qsaVar;
        bm4 bm4Var2 = new bm4(0.0f);
        this.y3 = bm4Var2;
        qsa qsaVar2 = new qsa(bm4Var2);
        qsaVar2.h = 0.0f;
        qsaVar2.m = bq1.j(0.0f, 400.0f, 0.5f);
        qsaVar2.b(new zt3(this) { // from class: vr1
            public final /* synthetic */ wr1 b;

            {
                this.b = this;
            }

            @Override // zt3
            public final void a(qsa qsaVar22, float f, float f2) {
                byte b3 = b;
                wr1 wr1Var = this.b;
                switch (b3) {
                    case 0:
                        wr1Var.invalidate();
                        break;
                    case 1:
                        wr1Var.invalidate();
                        break;
                    default:
                        wr1Var.invalidate();
                        break;
                }
            }
        });
        this.z3 = qsaVar2;
        bm4 bm4Var3 = new bm4(0.0f);
        this.A3 = bm4Var3;
        qsa qsaVar3 = new qsa(bm4Var3);
        qsaVar3.h = 0.0f;
        qsaVar3.m = bq1.j(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        qsaVar3.b(new zt3(this) { // from class: vr1
            public final /* synthetic */ wr1 b;

            {
                this.b = this;
            }

            @Override // zt3
            public final void a(qsa qsaVar22, float f, float f2) {
                byte b32 = b3;
                wr1 wr1Var = this.b;
                switch (b32) {
                    case 0:
                        wr1Var.invalidate();
                        break;
                    case 1:
                        wr1Var.invalidate();
                        break;
                    default:
                        wr1Var.invalidate();
                        break;
                }
            }
        });
        this.B3 = qsaVar3;
        this.D3 = new Path();
        this.F3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(hm.L(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(hm.L(2.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0459  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B1(Canvas canvas, RectF rectF) {
        int i;
        int i2;
        float f;
        zv1 zv1Var;
        float f2;
        int i3;
        float f3;
        int i4;
        n67 n67Var;
        int i5;
        ArrayList arrayList;
        m67 m67Var;
        boolean z;
        int i6;
        n67 currentMessagesGroup;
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
        wr1 wr1Var = this;
        Canvas canvas2 = canvas;
        int childCount = wr1Var.getChildCount();
        n67 n67Var2 = null;
        int i17 = 0;
        while (true) {
            i = 8;
            i2 = 2;
            f = 0.0f;
            zv1Var = wr1Var.G3;
            if (i17 >= childCount) {
                f2 = 1.0f;
                break;
            }
            View childAt = wr1Var.getChildAt(i17);
            f2 = 1.0f;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !zv1Var.Ya(childAt, rectF)) {
                if (childAt instanceof jd2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((jd2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (zv1Var.D0.n && (childAt instanceof er0)) {
                    float measuredHeight3 = ((((wr1Var.getMeasuredHeight() - zv1Var.Q9) - zv1Var.Za) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + zv1Var.Q9;
                    if (!((er0) childAt).J && !zv1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight3) {
                            childAt.setTranslationY(measuredHeight3 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof iec) {
                    float measuredHeight4 = ((((wr1Var.getMeasuredHeight() - zv1Var.Q9) - zv1Var.Za) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + zv1Var.Q9;
                    if (!((iec) childAt).P && !zv1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight4) {
                            childAt.setTranslationY(measuredHeight4 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else {
                    if (childAt instanceof bd2) {
                        bd2 bd2Var = (bd2) childAt;
                        n67 currentMessagesGroup2 = bd2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup2 == null || currentMessagesGroup2 != n67Var2) {
                            k67 currentPosition = bd2Var.getCurrentPosition();
                            k57 backgroundDrawable = bd2Var.getBackgroundDrawable();
                            if ((backgroundDrawable.f || bd2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                                boolean z3 = bd2Var.x6;
                                wqb wqbVar = wr1Var.o2;
                                z2 = true;
                                if (z3 || bd2Var.y6) {
                                    i14 = i17;
                                    if (currentPosition == null) {
                                        Paint Z0 = wr1Var.Z0("paintChatMessageBackgroundSelected");
                                        xv1 xv1Var = zv1Var.Ca;
                                        if ((xv1Var == null || !xv1Var.q) && Z0 != null) {
                                            if (zv1Var.Y7()) {
                                                measuredHeight = zv1Var.A0.getTop();
                                            } else {
                                                aVar = ((e) zv1Var).actionBar;
                                                measuredHeight = aVar.getMeasuredHeight();
                                            }
                                            float backgroundTranslationY = measuredHeight - zv1Var.m1.getBackgroundTranslationY();
                                            int backgroundSizeY = zv1Var.m1.getBackgroundSizeY();
                                            xv1 xv1Var2 = zv1Var.Ca;
                                            if (xv1Var2 != null) {
                                                xv1Var2.b(bd2Var.getX(), backgroundTranslationY, wr1Var.getMeasuredWidth(), backgroundSizeY);
                                            } else {
                                                brb.q(bd2Var.getX(), backgroundTranslationY, wr1Var.getMeasuredWidth(), backgroundSizeY);
                                            }
                                        } else {
                                            Z0 = brb.a2;
                                            Z0.setColor(brb.v0(brb.yd, wqbVar));
                                        }
                                        Paint paint = Z0;
                                        canvas2.save();
                                        canvas2.translate(0.0f, bd2Var.getTranslationY());
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (bd2Var.getAlpha() * bd2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, bd2Var.getTop(), wr1Var.getMeasuredWidth(), bd2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                        canvas2.restore();
                                    }
                                } else {
                                    int y = (int) bd2Var.getY();
                                    canvas2.save();
                                    if (currentPosition == null) {
                                        i15 = bd2Var.getMeasuredHeight();
                                        i14 = i17;
                                    } else {
                                        int measuredHeight5 = bd2Var.getMeasuredHeight() + y;
                                        long j = 0;
                                        float f4 = 0.0f;
                                        int i18 = 0;
                                        while (i18 < childCount) {
                                            View childAt2 = wr1Var.getChildAt(i18);
                                            int i19 = i17;
                                            if (childAt2 instanceof bd2) {
                                                bd2 bd2Var2 = (bd2) childAt2;
                                                if (bd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                    k57 backgroundDrawable2 = bd2Var2.getBackgroundDrawable();
                                                    i16 = i18;
                                                    y = Math.min(y, (int) bd2Var2.getY());
                                                    measuredHeight5 = Math.max(measuredHeight5, bd2Var2.getMeasuredHeight() + ((int) bd2Var2.getY()));
                                                    long j2 = backgroundDrawable2.l;
                                                    if (j2 > j) {
                                                        j = j2;
                                                        f = bd2Var2.getX() + backgroundDrawable2.h;
                                                        f4 = bd2Var2.getY() + backgroundDrawable2.i;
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
                                    canvas2.clipRect(0, y, wr1Var.getMeasuredWidth(), i20);
                                    Paint Z02 = wr1Var.Z0("paintChatMessageBackgroundSelected");
                                    xv1 xv1Var3 = zv1Var.Ca;
                                    if (xv1Var3 == null || xv1Var3.q || Z02 == null) {
                                        backgroundDrawable.b = null;
                                        backgroundDrawable.a.setColor(brb.v0(brb.yd, wqbVar));
                                    } else {
                                        backgroundDrawable.b = Z02;
                                        if (zv1Var.Y7()) {
                                            measuredHeight2 = zv1Var.A0.getTop();
                                        } else {
                                            aVar2 = ((e) zv1Var).actionBar;
                                            measuredHeight2 = aVar2.getMeasuredHeight();
                                        }
                                        float backgroundTranslationY2 = measuredHeight2 - zv1Var.m1.getBackgroundTranslationY();
                                        int backgroundSizeY2 = zv1Var.m1.getBackgroundSizeY();
                                        xv1 xv1Var4 = zv1Var.Ca;
                                        if (xv1Var4 != null) {
                                            xv1Var4.b(bd2Var.getX(), backgroundTranslationY2, wr1Var.getMeasuredWidth(), backgroundSizeY2);
                                        } else {
                                            brb.q(bd2Var.getX(), backgroundTranslationY2, wr1Var.getMeasuredWidth(), backgroundSizeY2);
                                        }
                                    }
                                    backgroundDrawable.setBounds(0, y, wr1Var.getMeasuredWidth(), i20);
                                    backgroundDrawable.draw(canvas2);
                                    canvas2.restore();
                                }
                            } else {
                                i14 = i17;
                                z2 = true;
                            }
                            n67Var2 = currentMessagesGroup2;
                        } else {
                            i14 = i17;
                            z2 = true;
                        }
                        if (zv1Var.a9 != bd2Var && currentMessagesGroup2 == null && bd2Var.L0()) {
                            canvas2.save();
                            canvas2.translate(bd2Var.getX(), bd2Var.getY() + bd2Var.getPaddingTop());
                            if (bd2Var.getScaleX() != 1.0f) {
                                canvas2.scale(bd2Var.getScaleX(), bd2Var.getScaleY(), bd2Var.getPivotX(), bd2Var.getHeight() >> 1);
                            }
                            bd2Var.M0(canvas2, z2, false);
                            canvas2.restore();
                        }
                    } else {
                        i14 = i17;
                        if (childAt instanceof dm1) {
                            dm1 dm1Var = (dm1) childAt;
                            if (dm1Var.S()) {
                                canvas2.save();
                                canvas2.translate(dm1Var.getX(), dm1Var.getY() + dm1Var.getPaddingTop());
                                canvas2.scale(dm1Var.getScaleX(), dm1Var.getScaleY(), dm1Var.getMeasuredWidth() / 2.0f, dm1Var.getMeasuredHeight() / 2.0f);
                                canvas2.translate(zv1Var.o7() / 2.0f, 0.0f);
                                dm1Var.I(canvas2, true);
                                dm1Var.L(canvas2, true);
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
        View view = zv1Var.a9;
        n67 currentMessagesGroup3 = view instanceof bd2 ? ((bd2) view).getCurrentMessagesGroup() : null;
        int i21 = 0;
        while (i21 < 3) {
            ArrayList arrayList2 = wr1Var.l3;
            arrayList2.clear();
            if (i21 != i2 || zv1Var.A0.W1) {
                int i22 = 0;
                while (i22 < childCount) {
                    View childAt3 = zv1Var.A0.getChildAt(i22);
                    if (childAt3 instanceof bd2) {
                        bd2 bd2Var3 = (bd2) childAt3;
                        if (childAt3.getY() <= zv1Var.A0.getHeight() && childAt3.getY() + childAt3.getHeight() >= f && bd2Var3.getVisibility() != i && (currentMessagesGroup = bd2Var3.getCurrentMessagesGroup()) != null) {
                            m67 m67Var2 = currentMessagesGroup.m;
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
                            if ((i21 != i7 || m67Var2.i) && ((i21 != 0 || !bd2Var3.getMessageObject().Z) && (i21 != 1 || bd2Var3.getMessageObject().Z))) {
                                boolean z4 = bd2Var3.Ma;
                                if (i21 == i2) {
                                    if (!z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        m67Var2.a = 0;
                                        m67Var2.b = 0;
                                        m67Var2.c = 0;
                                        m67Var2.d = 0;
                                        m67Var2.l = false;
                                        m67Var2.k = false;
                                        m67Var2.m = bd2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    m67Var2.k = bd2Var3.L2();
                                    m67Var2.l = bd2Var3.K2();
                                    backgroundDrawableLeft = bd2Var3.getBackgroundDrawableLeft() + bd2Var3.getLeft();
                                    backgroundDrawableRight = bd2Var3.getBackgroundDrawableRight() + bd2Var3.getLeft();
                                    int backgroundDrawableTop = bd2Var3.getBackgroundDrawableTop() + bd2Var3.getPaddingTop() + bd2Var3.getTop();
                                    int backgroundDrawableBottom = bd2Var3.getBackgroundDrawableBottom() + bd2Var3.getPaddingTop() + bd2Var3.getTop();
                                    if ((bd2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= hm.L(10.0f);
                                    }
                                    i8 = backgroundDrawableTop;
                                    if ((bd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = hm.L(10.0f) + backgroundDrawableBottom;
                                    }
                                    i9 = backgroundDrawableBottom;
                                    if (bd2Var3.Ma) {
                                        m67Var2.m = bd2Var3;
                                    }
                                    i10 = m67Var2.b;
                                    if (i10 != 0 || i8 < i10) {
                                        m67Var2.b = i8;
                                    }
                                    i11 = m67Var2.d;
                                    if (i11 != 0 || i9 > i11) {
                                        m67Var2.d = i9;
                                    }
                                    i12 = m67Var2.a;
                                    if (i12 != 0 || backgroundDrawableLeft < i12) {
                                        m67Var2.a = backgroundDrawableLeft;
                                    }
                                    i13 = m67Var2.c;
                                    if (i13 != 0 || backgroundDrawableRight > i13) {
                                        m67Var2.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    m67Var2.k = bd2Var3.L2();
                                    m67Var2.l = bd2Var3.K2();
                                    backgroundDrawableLeft = bd2Var3.getBackgroundDrawableLeft() + bd2Var3.getLeft();
                                    backgroundDrawableRight = bd2Var3.getBackgroundDrawableRight() + bd2Var3.getLeft();
                                    int backgroundDrawableTop2 = bd2Var3.getBackgroundDrawableTop() + bd2Var3.getPaddingTop() + bd2Var3.getTop();
                                    int backgroundDrawableBottom2 = bd2Var3.getBackgroundDrawableBottom() + bd2Var3.getPaddingTop() + bd2Var3.getTop();
                                    if ((bd2Var3.getCurrentPosition().l & 4) == 0) {
                                    }
                                    i8 = backgroundDrawableTop2;
                                    if ((bd2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i9 = backgroundDrawableBottom2;
                                    if (bd2Var3.Ma) {
                                    }
                                    i10 = m67Var2.b;
                                    if (i10 != 0) {
                                    }
                                    m67Var2.b = i8;
                                    i11 = m67Var2.d;
                                    if (i11 != 0) {
                                    }
                                    m67Var2.d = i9;
                                    i12 = m67Var2.a;
                                    if (i12 != 0) {
                                    }
                                    m67Var2.a = backgroundDrawableLeft;
                                    i13 = m67Var2.c;
                                    if (i13 != 0) {
                                    }
                                    m67Var2.c = backgroundDrawableRight;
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
                    n67 n67Var3 = (n67) arrayList2.get(i23);
                    m67 m67Var3 = n67Var3.m;
                    ArrayList arrayList3 = n67Var3.d;
                    float U1 = m67Var3.m.U1(true);
                    float f5 = m67Var3.a + U1 + m67Var3.e;
                    float f6 = m67Var3.b + m67Var3.f;
                    float f7 = m67Var3.g + m67Var3.c + U1;
                    float f8 = m67Var3.d + m67Var3.h;
                    if (!m67Var3.j) {
                        f6 += m67Var3.m.getTranslationY();
                        f8 += m67Var3.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > hm.L(20.0f) + zv1Var.A0.getMeasuredHeight()) {
                        f8 = hm.L(20.0f) + zv1Var.A0.getMeasuredHeight();
                    }
                    boolean z5 = (m67Var3.m.getScaleX() == f2 && m67Var3.m.getScaleY() == f2) ? false : true;
                    if (z5) {
                        canvas2.save();
                        n67Var = n67Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                        canvas2.scale(m67Var3.m.getScaleX(), m67Var3.m.getScaleY(), bq1.z(f7, f5, 2.0f, f5), bq1.z(f8, f9, 2.0f, f9));
                    } else {
                        n67Var = n67Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                    }
                    int size = arrayList3.size();
                    int i24 = 0;
                    while (true) {
                        if (i24 >= size) {
                            m67Var = m67Var3;
                            z = true;
                            break;
                        }
                        s67 s67Var = (s67) arrayList3.get(i24);
                        m67Var = m67Var3;
                        if (zv1Var.o6[s67.B0(s67Var.k) == zv1Var.l6 ? (char) 0 : (char) 1].indexOfKey(s67Var.e1()) < 0) {
                            z = false;
                            break;
                        } else {
                            i24++;
                            m67Var3 = m67Var;
                        }
                    }
                    float f10 = f8;
                    zv1 zv1Var2 = zv1Var;
                    boolean z6 = z;
                    n67 n67Var4 = n67Var;
                    m67Var.m.K0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, m67Var.k, m67Var.l, z6, 0);
                    if (n67Var4 != currentMessagesGroup3) {
                        m67Var.m = null;
                    }
                    m67Var.o = n67Var4.c;
                    if (z5) {
                        canvas.restore();
                        for (int i25 = 0; i25 < childCount; i25++) {
                            View childAt4 = zv1Var2.A0.getChildAt(i25);
                            if (childAt4 instanceof bd2) {
                                bd2 bd2Var4 = (bd2) childAt4;
                                if (bd2Var4.getCurrentMessagesGroup() == n67Var4) {
                                    int left = bd2Var4.getLeft();
                                    int top = bd2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f10 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    i23++;
                    canvas2 = canvas;
                    zv1Var = zv1Var2;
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
            zv1Var = zv1Var;
            i = i3;
            f = f3;
            i2 = i4;
            i21++;
            wr1Var = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C1(Canvas canvas, RectF rectF) {
        float f;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.h3;
        int size = arrayList3.size();
        zv1 zv1Var = this.G3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                bd2 bd2Var = (bd2) arrayList3.get(i);
                if (!zv1Var.Ya(bd2Var, rectF)) {
                    canvas.save();
                    canvas.translate(bd2Var.U1(false) + bd2Var.getLeft(), bd2Var.getY() + bd2Var.getPaddingTop());
                    bd2Var.A1(bd2Var.a() ? bd2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.i3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                bd2 bd2Var2 = (bd2) arrayList4.get(i2);
                if (!zv1Var.Ya(bd2Var2, rectF)) {
                    float U1 = bd2Var2.U1(false) + bd2Var2.getLeft();
                    float y = bd2Var2.getY() + bd2Var2.getPaddingTop();
                    float alpha = bd2Var2.a() ? bd2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(U1, y);
                    bd2Var2.setInvalidatesParent(true);
                    bd2Var2.h1(canvas, alpha);
                    bd2Var2.setInvalidatesParent(false);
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
                bd2 bd2Var3 = (bd2) arrayList5.get(i3);
                if (zv1Var.Ya(bd2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (bd2Var3.getCurrentPosition() == null || (bd2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = bd2Var3.a() ? bd2Var3.getAlpha() : 1.0f;
                    float U12 = bd2Var3.U1(z2) + bd2Var3.getLeft();
                    float y2 = bd2Var3.getY() + bd2Var3.getPaddingTop();
                    canvas.save();
                    n67 currentMessagesGroup = bd2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        m67 m67Var = currentMessagesGroup.m;
                        if (m67Var.j) {
                            float U13 = bd2Var3.U1(z);
                            float f2 = m67Var.a + U13 + m67Var.e;
                            arrayList2 = arrayList5;
                            float f3 = m67Var.b + m67Var.f;
                            float f4 = m67Var.c + U13 + m67Var.g;
                            float f5 = m67Var.d + m67Var.h;
                            if (!m67Var.j) {
                                f3 += bd2Var3.getTranslationY();
                                f5 += bd2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + hm.L(8.0f), f3 + hm.L(8.0f), f4 - hm.L(8.0f), f5 - hm.L(8.0f));
                            if (bd2Var3.getTransitionParams().w0) {
                                canvas.translate(U12, y2);
                                bd2Var3.setInvalidatesParent(true);
                                bd2Var3.Q0(alpha2, canvas, z3);
                                bd2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (bd2Var3.getTransitionParams().w0) {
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
                bd2 bd2Var4 = (bd2) arrayList6.get(i4);
                if (zv1Var.Ya(bd2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = bd2Var4.getCurrentPosition() != null && (bd2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = bd2Var4.a() ? bd2Var4.getAlpha() : 1.0f;
                    float U14 = bd2Var4.U1(false) + bd2Var4.getLeft();
                    float y3 = bd2Var4.getY() + bd2Var4.getPaddingTop();
                    canvas.save();
                    n67 currentMessagesGroup2 = bd2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        m67 m67Var2 = currentMessagesGroup2.m;
                        if (m67Var2.j) {
                            float U15 = bd2Var4.U1(true);
                            float f6 = m67Var2.a + U15 + m67Var2.e;
                            float f7 = m67Var2.b + m67Var2.f;
                            float f8 = m67Var2.c + U15 + m67Var2.g;
                            arrayList = arrayList6;
                            float f9 = m67Var2.d + m67Var2.h;
                            if (!m67Var2.j) {
                                f7 += bd2Var4.getTranslationY();
                                f9 += bd2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + hm.L(f), f7 + hm.L(f), f8 - hm.L(f), f9 - hm.L(f));
                            if (!z4 && bd2Var4.getTransitionParams().w0) {
                                canvas.translate(U14, y3);
                                bd2Var4.setInvalidatesParent(true);
                                bd2Var4.q1(canvas, alpha3, null);
                                bd2Var4.V0(canvas, alpha3);
                                bd2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(U14, y3);
                        bd2Var4.setInvalidatesParent(true);
                        bd2Var4.q1(canvas, alpha3, null);
                        bd2Var4.V0(canvas, alpha3);
                        bd2Var4.setInvalidatesParent(false);
                    }
                    canvas.restore();
                }
                i4++;
                arrayList6 = arrayList;
            }
            arrayList6.clear();
        }
    }

    public final void D1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        zv1 zv1Var = this.G3;
        if (!z || (velocityTracker = zv1Var.C9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = zv1Var.C9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = zv1Var.C9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            zv1Var.C9 = null;
        }
        zv1Var.z9 = false;
        zv1Var.C0.R = true;
        o3c o3cVar = zv1Var.n0;
        if (o3cVar != null) {
            o3cVar.settle(f);
        }
    }

    public final void E1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        n67 T6;
        s67 s67Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        zv1 zv1Var = this.G3;
        if (motionEvent != null) {
            zv1Var.R4 = true;
        }
        if (zv1Var.l8() && zv1Var.w9 == null) {
            if (motionEvent == null) {
                if (zv1Var.z9) {
                    D1(false);
                }
                zv1Var.y9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) zv1Var).inPreviewMode;
                    boolean z3 = (z2 || zv1Var.B7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    zv1Var.y9 = z3;
                    if (z3) {
                        zv1Var.z9 = false;
                        zv1Var.A9 = motionEvent.getX();
                        zv1Var.B9 = motionEvent.getY();
                        VelocityTracker velocityTracker = zv1Var.C9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        zv1Var.C9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    zv1Var.z9 = false;
                } else if (zv1Var.y9 || zv1Var.z9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (zv1Var.z9) {
                                VelocityTracker velocityTracker2 = zv1Var.C9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                D1(actionMasked == 1);
                            }
                            zv1Var.y9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = zv1Var.C9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - zv1Var.A9;
                    float abs = Math.abs(motionEvent.getY() - zv1Var.B9);
                    if (!zv1Var.y9 || zv1Var.z9 || getScrollState() != 0 || x > (-hm.Z0(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || zv1Var.C6() == null) {
                        if (zv1Var.z9) {
                            zv1Var.n0.setProgress((-(motionEvent.getX() - zv1Var.A9)) / zv1Var.n0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    zv1Var.C0.R = false;
                    zv1Var.y9 = false;
                    zv1Var.z9 = true;
                    zv1Var.A9 = motionEvent.getX();
                    o3c o3cVar = zv1Var.n0;
                    ValueAnimator valueAnimator = o3cVar.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        o3cVar.K = null;
                    }
                    hm.t1(zv1Var.m1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !zv1Var.D9 && !zv1Var.x9 && zv1Var.w9 == null) {
            z = ((e) zv1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof bd2)) {
                    if (!(pressedChildView instanceof dm1)) {
                        return;
                    }
                    dm1 dm1Var = (dm1) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!dm1Var.U()) {
                        return;
                    }
                    dsc dscVar = dm1Var.J0;
                    float f = (x2 - dm1Var.L0) - (dm1Var.k0 / 2.0f);
                    float paddingTop = (y - dm1Var.M0) - dm1Var.getPaddingTop();
                    csc cscVar = dscVar.m;
                    if (cscVar != null && cscVar.n && dscVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (zv1Var.w9 != null) {
                    zv1Var.Cc(0.0f);
                }
                zv1Var.w9 = pressedChildView;
                s67 q7 = zv1Var.q7();
                boolean O4 = zv1Var.O4(q7);
                int i = zv1Var.g4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || zv1Var.s4 != zv1Var.getUserConfig().e())) || (((arrayList = zv1Var.p4) != null && arrayList.contains(q7)) || ((zv1Var.Z6(q7) == 1 && (s67.B0(q7.k) == zv1Var.d7 || q7.l5())) || ((zv1Var.h == null && q7.e1() < 0) || (((chat2 = zv1Var.e) != null && de2.c0(chat2) && !O4) || zv1Var.B7() || (s67.c3(q7.k) && q7.N3())))))) {
                    zv1Var.Cc(0.0f);
                    zv1Var.w9 = null;
                    return;
                } else {
                    this.o3 = motionEvent.getPointerId(0);
                    zv1Var.x9 = true;
                    this.m3 = (int) motionEvent.getX();
                    this.n3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (zv1Var.w9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.o3) {
            int max = Math.max(hm.L(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.m3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.n3);
            if (getScrollState() == 0 && zv1Var.x9 && !zv1Var.D9 && max <= (-hm.Z0(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                zv1Var.w9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                zv1Var.C0.R = false;
                zv1Var.x9 = false;
                zv1Var.D9 = true;
                this.m3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (zv1Var.D9) {
                if (Math.abs(max) < hm.L(50.0f)) {
                    this.s3 = false;
                } else if (!this.s3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.s3 = true;
                }
                float f2 = max;
                zv1Var.Cc(f2);
                s67 q72 = zv1Var.q7();
                if (q72 != null && (q72.g4() || s67.K4(q72.k))) {
                    zv1Var.wd(false, false);
                }
                View view = zv1Var.w9;
                if (view instanceof bd2) {
                    F1((bd2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (zv1Var.w9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.o3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = zv1Var.w9;
                if (Math.abs(view2 instanceof bd2 ? ((bd2) view2).U1(false) : view2 instanceof dm1 ? ((dm1) view2).getWalletSlidingOffset() : 0.0f) >= hm.L(50.0f)) {
                    s67 q73 = zv1Var.q7();
                    boolean O42 = zv1Var.O4(q73);
                    rs1 rs1Var = zv1Var.d1;
                    if ((rs1Var == null || rs1Var.getVisibility() != 0 || ((zv1Var.X0 && O42) || q73.X1)) && ((chat = zv1Var.e) == null || ((!de2.r0(chat) || zv1Var.k8()) && ((!de2.T(zv1Var.e) || de2.w(5, zv1Var.e) || zv1Var.e.megagroup) && de2.n(zv1Var.e))))) {
                        zv1Var.ec(zv1Var.q7());
                    } else {
                        if (q73.c1() != 0 && (T6 = zv1Var.T6(q73.c1())) != null && (s67Var = T6.h) != null) {
                            q73 = s67Var;
                        }
                        zv1Var.F5 = q73;
                        Bundle j = te4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        zv1Var.Xa(j, q73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        bl3 bl3Var = new bl3(j);
                        bl3Var.E2 = zv1Var;
                        zv1Var.presentFragment(bl3Var);
                    }
                }
            }
            View view3 = zv1Var.w9;
            float slidingOffsetX = view3 instanceof bd2 ? ((bd2) view3).getSlidingOffsetX() : view3 instanceof dm1 ? ((dm1) view3).getWalletSlidingOffset() : 0.0f;
            this.r3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                zv1Var.w9 = null;
            }
            this.p3 = System.currentTimeMillis();
            this.q3 = 0.0f;
            invalidate();
            zv1Var.x9 = false;
            zv1Var.D9 = false;
            zv1Var.C0.R = true;
        }
    }

    public final void F1(bd2 bd2Var, float f) {
        n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != bd2Var && (childAt instanceof bd2)) {
                bd2 bd2Var2 = (bd2) childAt;
                if (bd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    bd2Var2.setSlidingOffset(f);
                    bd2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // u99
    public final boolean H0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.G3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // u99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zv1 zv1Var = this.G3;
        zv1Var.K8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (zv1Var.la != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-zv1Var.la) - (zv1Var.sa != 0.0f ? (zv1Var.A0.getMeasuredHeight() - zv1Var.la) * zv1Var.sa : 0.0f);
            zv1Var.Xa = measuredHeight;
            canvas.translate(0.0f, measuredHeight);
            B1(canvas, null);
            super.dispatchDraw(canvas);
            C1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            B1(canvas, null);
            super.dispatchDraw(canvas);
            C1(canvas, null);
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
        throw new UnsupportedOperationException("Method not decompiled: wr1.draw(android.graphics.Canvas):void");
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
    /* JADX WARN: Type inference failed for: r0v45, types: [jm5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [jm5] */
    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bd2 bd2Var;
        boolean z;
        bd2 bd2Var2;
        dm1 dm1Var;
        int i;
        n67 n67Var;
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
        bd2 bd2Var3;
        float f4;
        float checkBoxTranslation;
        int layoutHeight;
        float f5;
        int b;
        n67 n67Var2;
        int top;
        ?? r0;
        float checkBoxTranslation2;
        int b2;
        int i3;
        float x;
        float y;
        byte b3;
        s67 s67Var;
        zv1 zv1Var = this.G3;
        if (zv1Var.h8()) {
            invalidate();
        }
        boolean z7 = view == zv1Var.a9;
        boolean z8 = view instanceof bd2;
        if (z8) {
            bd2Var = (bd2) view;
            z = bd2Var.vb.x0;
        } else {
            bd2Var = null;
            z = false;
        }
        if ((!rpa.l0 && ((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z)) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z7 = true;
        }
        if (z8) {
            bd2Var2 = (bd2) view;
            if (zv1Var.F6.contains(bd2Var2)) {
                z7 = true;
            }
            k67 currentPosition = bd2Var2.getCurrentPosition();
            n67Var = bd2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i4 = currentPosition.e;
                int i5 = currentPosition.i;
                if (i4 != i5 && i5 == 1000 && currentPosition.m == null && n67Var.b) {
                    i = bd2Var2.getBackgroundDrawableLeft();
                    i2 = 0;
                    b3 = bd2Var2.M1;
                    if (b3 != 7) {
                    }
                    zv1Var.K8 = bd2Var2;
                    if (!z7) {
                    }
                    if (z7) {
                    }
                    dm1Var = null;
                } else if (currentPosition.m != null) {
                    i2 = view.getBottom() - hm.L((bd2Var2.K2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = bd2Var2.M1;
                    if ((b3 != 7 || b3 == 4) && (s67Var = bd2Var2.Q5) != null && s67Var.D != 5 && MediaController.z().H(bd2Var2.Q5)) {
                        zv1Var.K8 = bd2Var2;
                    }
                    if (!z7) {
                        View view2 = zv1Var.a9;
                        if (view2 instanceof bd2) {
                            bd2 bd2Var4 = (bd2) view2;
                            if (bd2Var4.getCurrentMessagesGroup() != null && bd2Var4.getCurrentMessagesGroup() == n67Var) {
                                z7 = true;
                            }
                        }
                    }
                    if (z7) {
                        bd2Var2.getPhotoImage().getClass();
                    }
                    dm1Var = null;
                }
            }
            i = 0;
            i2 = 0;
            b3 = bd2Var2.M1;
            if (b3 != 7) {
            }
            zv1Var.K8 = bd2Var2;
            if (!z7) {
            }
            if (z7) {
            }
            dm1Var = null;
        } else {
            if (view instanceof dm1) {
                dm1Var = (dm1) view;
                bd2Var2 = null;
            } else {
                bd2Var2 = null;
                dm1Var = null;
            }
            i = 0;
            n67Var = null;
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
            boolean z9 = (bd2Var2 == null || bd2Var2.vb.w1 || n67Var == null || !n67Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float U1 = bd2Var2.U1(true);
                m67 m67Var = n67Var.m;
                z2 = true;
                float f6 = m67Var.c + U1;
                f = 0.0f;
                canvas.clipRect(m67Var.a + U1 + m67Var.e + hm.L(4.0f), m67Var.b + m67Var.f + hm.L(4.0f), (f6 + m67Var.g) - hm.L(4.0f), (m67Var.d + m67Var.h) - hm.L(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (bd2Var2 != null) {
                id2 id2Var = bd2Var2.vb;
                if (id2Var.w1) {
                    canvas.save();
                    canvas.translate(bd2Var2.getX(), bd2Var2.getY());
                    bd2Var2.d1(canvas);
                    canvas.restore();
                    z3 = id2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (bd2Var2 == null && bd2Var2.l2()) {
                    canvas.save();
                    canvas.translate(bd2Var2.getX(), bd2Var2.getPaddingTopAnimated() + bd2Var2.getY());
                    bd2Var2.i1(canvas);
                    canvas.restore();
                } else if (dm1Var != null) {
                    canvas.save();
                    canvas.translate(dm1Var.getX(), dm1Var.getY());
                    dm1Var.K(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (bd2Var2 == null) {
            }
            if (dm1Var != null) {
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
        if (bd2Var2 != null) {
            bd2Var2.S0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (bd2Var2 != null) {
            s67 messageObject = bd2Var2.getMessageObject();
            k67 currentPosition2 = bd2Var2.getCurrentPosition();
            if (!z7) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || bd2Var2.getTransitionParams().D0 || bd2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & bd2Var2.F()) != 0) {
                                this.j3.add(bd2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i6 = currentPosition2.l;
                                if ((i6 & 8) != 0) {
                                }
                            }
                            this.k3.add(bd2Var2);
                        }
                        if (zv1Var.J8 != null && ((messageObject.g4() || s67.K4(messageObject.k)) && !messageObject.S4() && MediaController.z().H(messageObject))) {
                            ImageReceiver photoImage = bd2Var2.getPhotoImage();
                            x = bd2Var2.getX() + photoImage.L0;
                            y = (zv1Var.A0.getY() + ((bd2Var2.getY() + bd2Var2.getPaddingTop()) + photoImage.M0)) - zv1Var.J8.getTop();
                            if (zv1Var.J8.getTranslationX() == x || zv1Var.J8.getTranslationY() != y) {
                                zv1Var.J8.setTranslationX(x);
                                zv1Var.J8.setTranslationY(y);
                                zv1Var.fragmentView.invalidate();
                                zv1Var.J8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.h3.add(bd2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && bd2Var2.k2()) {
                    this.i3.add(bd2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.j3.add(bd2Var2);
                if (currentPosition2 != null) {
                }
                this.k3.add(bd2Var2);
                if (zv1Var.J8 != null) {
                    ImageReceiver photoImage2 = bd2Var2.getPhotoImage();
                    x = bd2Var2.getX() + photoImage2.L0;
                    y = (zv1Var.A0.getY() + ((bd2Var2.getY() + bd2Var2.getPaddingTop()) + photoImage2.M0)) - zv1Var.J8.getTop();
                    if (zv1Var.J8.getTranslationX() == x) {
                    }
                    zv1Var.J8.setTranslationX(x);
                    zv1Var.J8.setTranslationY(y);
                    zv1Var.fragmentView.invalidate();
                    zv1Var.J8.invalidate();
                }
            }
        }
        if (bd2Var != null) {
            s67 messageObject2 = bd2Var.getMessageObject();
            k67 currentPosition3 = bd2Var.getCurrentPosition();
            ImageReceiver avatarImage = bd2Var.getAvatarImage();
            if (avatarImage != null && zv1Var.n7() < 1.0f) {
                n67 v7 = zv1Var.v7(messageObject2);
                if (!bd2Var.getMessageObject().Z) {
                    zv1Var.A0.getClass();
                    if (RecyclerView.S(view) != -1) {
                        z5 = z2;
                        z6 = (!zv1Var.A0.W1 || (v7 != null && v7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (bd2Var.n()) {
                            if (bd2Var.Ma) {
                                b2 = ((SparseArray) zv1Var.p9.s).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) zv1Var.p9.s).keyAt(b2);
                                }
                            } else {
                                b2 = zv1Var.A0.U(view).b();
                            }
                            if (b2 >= 0) {
                                if (v7 != null) {
                                    ArrayList arrayList = v7.e;
                                    if (currentPosition3 != null) {
                                        int indexOf = arrayList.indexOf(currentPosition3);
                                        f4 = 1.0f;
                                        int size = arrayList.size();
                                        z4 = z3;
                                        if ((currentPosition3.l & 8) == 0) {
                                            i3 = b2 - 1;
                                            int i7 = indexOf + 1;
                                            while (i7 < size) {
                                                bd2Var3 = bd2Var2;
                                                if (((k67) arrayList.get(i7)).c > currentPosition3.d) {
                                                    break;
                                                }
                                                i3--;
                                                i7++;
                                                bd2Var2 = bd2Var3;
                                            }
                                        } else {
                                            i3 = (b2 - size) + indexOf;
                                        }
                                        bd2Var3 = bd2Var2;
                                        if (bd2Var.Ma) {
                                            if (zv1Var.A0.L(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.v0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) zv1Var.p9.s).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.v0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = bd2Var.getCheckBoxTranslation() + bd2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (bd2Var3.getLayoutHeight() + bd2Var3.getTransitionParams().j0 + ((int) (bd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = zv1Var.A0.getMeasuredHeight() - zv1Var.A0.getPaddingBottom();
                                        boolean z10 = ((!bd2Var.n1 || bd2Var.o1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!bd2Var.M2() || bd2Var.getTransitionParams().l2) {
                                            if (bd2Var.getTransitionParams().l2) {
                                                float f7 = bd2Var.getTransitionParams().L1;
                                                if (!bd2Var.M2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) te4.A(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (bd2Var.j()) {
                                            if (bd2Var.Ma) {
                                                b = ((SparseArray) zv1Var.p9.s).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) zv1Var.p9.s).keyAt(b);
                                                }
                                            } else {
                                                b = zv1Var.A0.U(view).b();
                                            }
                                            if (b >= 0) {
                                                int i8 = paddingTop;
                                                int i9 = b;
                                                bd2 bd2Var5 = bd2Var;
                                                float f8 = checkBoxTranslation;
                                                int i10 = 0;
                                                while (i10 < 20) {
                                                    i10++;
                                                    if (v7 != null) {
                                                        ArrayList arrayList2 = v7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            n67Var2 = v7;
                                                            if ((currentPosition3.l & 4) == 0) {
                                                                i9++;
                                                                int i11 = indexOf2 - 1;
                                                                while (i11 >= 0) {
                                                                    int i12 = i11;
                                                                    if (((k67) arrayList2.get(i11)).d < currentPosition3.c) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    i11 = i12 - 1;
                                                                }
                                                            } else {
                                                                i9 = i9 + indexOf2 + 1;
                                                            }
                                                            if (!bd2Var5.m()) {
                                                                ?? r02 = (View) ((SparseArray) zv1Var.p9.s).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                top = r02.getTop() + r02.getPaddingTop();
                                                                if (!(r02 instanceof jm5)) {
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = f8;
                                                                    bd2Var = bd2Var5;
                                                                    break;
                                                                }
                                                                r0 = (jm5) r02;
                                                                checkBoxTranslation2 = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation2 <= 0.0f) {
                                                                    checkBoxTranslation2 = f8;
                                                                }
                                                                if (!r0.j()) {
                                                                    bd2Var = r0;
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = checkBoxTranslation2;
                                                                    break;
                                                                }
                                                                bd2Var5 = r0;
                                                                f8 = checkBoxTranslation2;
                                                                i8 = top;
                                                                v7 = n67Var2;
                                                            } else {
                                                                xa9 L = zv1Var.A0.L(i9);
                                                                if (L == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = L.a;
                                                                top = r03.getTop() + r03.getPaddingTop();
                                                                if (!(r03 instanceof bd2)) {
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = f8;
                                                                    bd2Var = bd2Var5;
                                                                    break;
                                                                }
                                                                r0 = (jm5) r03;
                                                                checkBoxTranslation2 = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation2 <= 0.0f) {
                                                                    checkBoxTranslation2 = f8;
                                                                }
                                                                if (!r0.j()) {
                                                                    bd2Var = r0;
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = checkBoxTranslation2;
                                                                    break;
                                                                }
                                                                bd2Var5 = r0;
                                                                f8 = checkBoxTranslation2;
                                                                i8 = top;
                                                                v7 = n67Var2;
                                                            }
                                                        }
                                                    }
                                                    n67Var2 = v7;
                                                    i9++;
                                                    if (!bd2Var5.m()) {
                                                    }
                                                }
                                                checkBoxTranslation = f8;
                                                bd2Var = bd2Var5;
                                                paddingTop = i8;
                                            }
                                        }
                                        if (layoutHeight - hm.L(48.0f) < paddingTop) {
                                            layoutHeight = hm.L(48.0f) + paddingTop;
                                        }
                                        if (!bd2Var.n()) {
                                            int bottom = z6 ? view.getBottom() : (int) (bd2Var.getDeltaBottom() + bd2Var.getY() + bd2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (bd2Var instanceof bd2) {
                                            bd2 bd2Var6 = bd2Var;
                                            if (bd2Var6.getCurrentMessagesGroup() != null && bd2Var6.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - bd2Var6.getTranslationY());
                                            }
                                        }
                                        if (z5) {
                                            avatarImage.M0 = layoutHeight - hm.L(44.0f);
                                        }
                                        if (bd2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - zv1Var.n7());
                                        } else {
                                            avatarImage.setAlpha(bd2Var.getAlpha() * (1.0f - zv1Var.n7()));
                                            canvas.scale(bd2Var.getScaleX(), bd2Var.getScaleY(), bd2Var.getPivotX() + bd2Var.getX(), bd2Var.getY() + (bd2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z5) {
                                            avatarImage.v0(z2, false);
                                        }
                                        if (zv1Var.n7() <= 0.0f) {
                                            canvas.scale(f5 - zv1Var.n7(), f5 - zv1Var.n7(), avatarImage.w(), avatarImage.x());
                                            f3 = 0.0f;
                                            canvas.translate(zv1Var.n7() * hm.L(24.0f), 0.0f);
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
                                bd2Var3 = bd2Var2;
                                f4 = 1.0f;
                                i3 = b2 - 1;
                                if (bd2Var.Ma) {
                                }
                                checkBoxTranslation = bd2Var.getCheckBoxTranslation() + bd2Var.getSlidingOffsetX();
                                layoutHeight = (int) (bd2Var3.getLayoutHeight() + bd2Var3.getTransitionParams().j0 + ((int) (bd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = zv1Var.A0.getMeasuredHeight() - zv1Var.A0.getPaddingBottom();
                                if (bd2Var.n1) {
                                }
                                if (bd2Var.M2()) {
                                }
                                if (bd2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (bd2Var.j()) {
                                }
                                if (layoutHeight - hm.L(48.0f) < paddingTop) {
                                }
                                if (!bd2Var.n()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (bd2Var instanceof bd2) {
                                }
                                if (z5) {
                                }
                                if (bd2Var.a()) {
                                }
                                if (z5) {
                                }
                                if (zv1Var.n7() <= 0.0f) {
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
                        bd2Var3 = bd2Var2;
                        f4 = 1.0f;
                        checkBoxTranslation = bd2Var.getCheckBoxTranslation() + bd2Var.getSlidingOffsetX();
                        layoutHeight = (int) (bd2Var3.getLayoutHeight() + bd2Var3.getTransitionParams().j0 + ((int) (bd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = zv1Var.A0.getMeasuredHeight() - zv1Var.A0.getPaddingBottom();
                        if (bd2Var.n1) {
                        }
                        if (bd2Var.M2()) {
                        }
                        if (bd2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (bd2Var.j()) {
                        }
                        if (layoutHeight - hm.L(48.0f) < paddingTop) {
                        }
                        if (!bd2Var.n()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (bd2Var instanceof bd2) {
                        }
                        if (z5) {
                        }
                        if (bd2Var.a()) {
                        }
                        if (z5) {
                        }
                        if (zv1Var.n7() <= 0.0f) {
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
                if (zv1Var.A0.W1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (bd2Var.n()) {
                }
                z4 = z3;
                bd2Var3 = bd2Var2;
                f4 = 1.0f;
                checkBoxTranslation = bd2Var.getCheckBoxTranslation() + bd2Var.getSlidingOffsetX();
                layoutHeight = (int) (bd2Var3.getLayoutHeight() + bd2Var3.getTransitionParams().j0 + ((int) (bd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = zv1Var.A0.getMeasuredHeight() - zv1Var.A0.getPaddingBottom();
                if (bd2Var.n1) {
                }
                if (bd2Var.M2()) {
                }
                if (bd2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (bd2Var.j()) {
                }
                if (layoutHeight - hm.L(48.0f) < paddingTop) {
                }
                if (!bd2Var.n()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (bd2Var instanceof bd2) {
                }
                if (z5) {
                }
                if (bd2Var.a()) {
                }
                if (z5) {
                }
                if (zv1Var.n7() <= 0.0f) {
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

    @Override // u99
    public final void m1(View view, float f, float f2, boolean z) {
        n67 currentMessagesGroup;
        super.m1(view, f, f2, z);
        if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            s67 messageObject = bd2Var.getMessageObject();
            if (messageObject.I3() || messageObject.U2() || (currentMessagesGroup = bd2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof bd2)) {
                    bd2 bd2Var2 = (bd2) childAt;
                    if (bd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        bd2Var2.setPressed(z);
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
        ge2 ge2Var;
        int i2;
        float f3;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i5;
        wr1 wr1Var;
        Paint paint;
        Paint paint2;
        float f4;
        float f5;
        float f6;
        bm4 bm4Var;
        float f7;
        float f8;
        Paint paint3;
        float f9;
        Paint paint4;
        Paint paint5;
        float f10;
        float f11;
        Paint paint6;
        wqb wqbVar;
        float f12;
        bm4 bm4Var2;
        float f13;
        int i6;
        Paint paint7;
        super.onDraw(canvas);
        zv1 zv1Var = this.G3;
        View view = zv1Var.w9;
        if (view != null) {
            float slidingOffsetX = view instanceof bd2 ? ((bd2) view).getSlidingOffsetX() : view instanceof dm1 ? ((dm1) view).getWalletSlidingOffset() : 0.0f;
            if (!zv1Var.x9 && !zv1Var.D9 && this.r3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.p3) / 180.0f) + this.q3;
                this.q3 = f14;
                if (f14 > 1.0f) {
                    this.q3 = 1.0f;
                    f14 = 1.0f;
                }
                this.p3 = currentTimeMillis;
                float interpolation = (1.0f - hm.F.getInterpolation(f14)) * this.r3;
                if (interpolation == 0.0f) {
                    this.r3 = 0.0f;
                }
                View view2 = zv1Var.w9;
                if (view2 instanceof bd2) {
                    F1((bd2) view2, interpolation);
                }
                zv1Var.Cc(interpolation);
                s67 q7 = zv1Var.q7();
                if (q7 != null && (q7.g4() || s67.K4(q7.k))) {
                    zv1Var.wd(false, false);
                }
                float f15 = this.q3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    zv1Var.Cc(0.0f);
                    zv1Var.w9 = null;
                }
                invalidate();
            }
            if (zv1Var.w9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                Paint Z0 = Z0("paintChatActionBackground");
                Paint paint8 = brb.h2;
                Paint paint9 = this.u3;
                if (paint9.getColor() != Z0.getColor()) {
                    paint9.setColor(Z0.getColor());
                }
                Paint paint10 = this.v3;
                if (paint10.getColor() != paint8.getColor()) {
                    paint10.setColor(paint8.getColor());
                }
                if (paint9.getShader() != Z0.getShader()) {
                    paint9.setShader(Z0.getShader());
                }
                if (paint10.getShader() != paint8.getShader()) {
                    paint10.setShader(paint8.getShader());
                }
                bm4 bm4Var3 = this.y3;
                float f16 = bm4Var3.a;
                f = 255.0f;
                float f17 = this.t3;
                float f18 = f16 / f17;
                f2 = 2.0f;
                int color = paint10.getColor();
                if (f18 > 1.0f) {
                    this.C3 = true;
                }
                View view3 = zv1Var.w9;
                i = 2;
                float U1 = view3 instanceof bd2 ? ((bd2) view3).U1(false) : view3 instanceof dm1 ? ((dm1) view3).getWalletSlidingOffset() : 0.0f;
                bm4 bm4Var4 = this.w3;
                float f19 = bm4Var4.a;
                bm4 bm4Var5 = this.A3;
                qsa qsaVar = this.B3;
                qsa qsaVar2 = this.z3;
                if (f19 == 0.0f) {
                    qsaVar2.d();
                    paint = Z0;
                    paint2 = paint8;
                    qsaVar2.m.i = 0.0d;
                    bm4Var3.a = 0.0f;
                    qsaVar.d();
                    qsaVar.m.i = 0.0d;
                    bm4Var5.a = 0.0f;
                    this.C3 = false;
                } else {
                    paint = Z0;
                    paint2 = paint8;
                }
                if (((float) qsaVar2.m.i) != f17) {
                    f4 = 1.0f;
                    f5 = owe.a(((-U1) - hm.L(20.0f)) / hm.L(30.0f), 0.0f, 1.0f);
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                if (f5 == f4) {
                    rsa rsaVar = qsaVar2.m;
                    f6 = 20.0f;
                    bm4Var = bm4Var5;
                    if (((float) rsaVar.i) != f17) {
                        double d = f17;
                        rsaVar.i = d;
                        qsaVar2.h();
                        qsaVar.m.i = d;
                        qsaVar.h();
                    }
                } else {
                    f6 = 20.0f;
                    bm4Var = bm4Var5;
                }
                float f20 = U1 <= ((float) (-hm.L(f6))) ? f17 : 0.0f;
                qsa qsaVar3 = this.x3;
                rsa rsaVar2 = qsaVar3.m;
                if (f20 != ((float) rsaVar2.i)) {
                    rsaVar2.i = f20;
                    if (!qsaVar3.f) {
                        qsaVar3.h();
                    }
                }
                float f21 = bm4Var4.a / f17;
                s67 q72 = zv1Var.q7();
                float measuredWidth = (U1 * ((q72 == null || !q72.N3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (zv1Var.w9.getMeasuredHeight() / 2.0f) + zv1Var.w9.getTop();
                if (this.C3) {
                    f8 = f18;
                    f7 = 0.0f;
                } else {
                    f7 = 1.0f - f18;
                    f8 = f21;
                }
                int i7 = brb.d6;
                wqb wqbVar2 = this.o2;
                boolean z = co2.h(brb.v0(i7, wqbVar2)) <= 0.5d;
                if (f21 != 0.0f) {
                    RectF rectF = hm.P;
                    bm4 bm4Var6 = bm4Var;
                    rectF.set((int) ((paint9.getStrokeWidth() / 2.0f) + (measuredWidth - (hm.L(16.0f) * f8))), (int) ((paint9.getStrokeWidth() / 2.0f) + (measuredHeight - (hm.L(16.0f) * f8))), (int) (((hm.L(16.0f) * f8) + measuredWidth) - (paint9.getStrokeWidth() / 2.0f)), (int) (((hm.L(16.0f) * f8) + measuredHeight) - (paint9.getStrokeWidth() / 2.0f)));
                    brb.q(0.0f, getY() + rectF.top, getMeasuredWidth(), hm.q.y);
                    if (f18 == 0.0f) {
                        int alpha = paint9.getAlpha();
                        paint9.setAlpha((int) (alpha * f21));
                        float f22 = f5 * 360.0f;
                        f9 = f21;
                        paint5 = paint;
                        f11 = f17;
                        wqbVar = wqbVar2;
                        f10 = measuredWidth;
                        paint6 = paint2;
                        f12 = f5;
                        bm4Var2 = bm4Var6;
                        canvas.drawArc(rectF, -90.0f, f22, false, paint9);
                        paint9.setAlpha(alpha);
                        if (zv1Var.Ca.g()) {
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
                        wqbVar = wqbVar2;
                        f12 = f5;
                        bm4Var2 = bm4Var6;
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
                    wqbVar = wqbVar2;
                    f12 = f5;
                    bm4Var2 = bm4Var;
                }
                RectF rectF2 = hm.P;
                rectF2.set((int) (f10 - (hm.L(16.0f) * f8)), (int) (measuredHeight - (hm.L(16.0f) * f8)), (int) ((hm.L(16.0f) * f8) + f10), (int) ((hm.L(16.0f) * f8) + measuredHeight));
                int measuredWidth2 = getMeasuredWidth();
                Point point = hm.q;
                brb.q(0.0f, getY() + rectF2.top, measuredWidth2, point.y);
                this.D3.rewind();
                Path.Direction direction = Path.Direction.CW;
                this.D3.addRoundRect(rectF2, hm.L(16.0f) * f8, hm.L(16.0f) * f8, direction);
                int alpha3 = paint5.getAlpha();
                float f23 = f9 * 0.6f * f12;
                int i8 = (int) (alpha3 * f23);
                Paint paint11 = paint5;
                paint11.setAlpha(i8);
                canvas2.drawPath(this.D3, paint11);
                paint11.setAlpha(alpha3);
                if (zv1Var.Ca.g()) {
                    int alpha4 = brb.h2.getAlpha();
                    if (z) {
                        f13 = f7;
                        brb.h2.setColor(-1);
                    } else {
                        f13 = f7;
                    }
                    brb.h2.setAlpha((int) (alpha4 * f23));
                    canvas2.drawPath(this.D3, brb.h2);
                    brb.h2.setAlpha(alpha4);
                } else {
                    f13 = f7;
                }
                int i9 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
                if (i9 != 0) {
                    i6 = i9;
                    paint7 = paint6;
                    rectF2.set((int) (f10 - (hm.L(16.0f) * f13)), (int) (measuredHeight - (hm.L(16.0f) * f13)), (int) ((hm.L(16.0f) * f13) + f10), (int) ((hm.L(16.0f) * f13) + measuredHeight));
                    this.D3.rewind();
                    this.D3.addRoundRect(rectF2, hm.L(16.0f), hm.L(16.0f), direction);
                    canvas2.save();
                    canvas2.clipPath(this.D3, Region.Op.DIFFERENCE);
                } else {
                    i6 = i9;
                    paint7 = paint6;
                }
                rectF2.set((int) (f10 - (hm.L(16.0f) * f8)), (int) (measuredHeight - (hm.L(16.0f) * f8)), (int) ((hm.L(16.0f) * f8) + f10), (int) ((hm.L(16.0f) * f8) + measuredHeight));
                brb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                this.D3.rewind();
                this.D3.addRoundRect(rectF2, hm.L(16.0f) * f8, hm.L(16.0f) * f8, direction);
                int alpha5 = paint11.getAlpha();
                float f24 = 0.4f * f9;
                paint11.setAlpha((int) (alpha5 * f24));
                canvas2.drawPath(this.D3, paint11);
                paint11.setAlpha(alpha5);
                if (zv1Var.Ca.g()) {
                    int alpha6 = brb.h2.getAlpha();
                    if (z) {
                        brb.h2.setColor(-1);
                    }
                    brb.h2.setAlpha((int) (f24 * alpha6));
                    canvas2.drawPath(this.D3, brb.h2);
                    brb.h2.setAlpha(alpha6);
                }
                if (i6 != 0) {
                    canvas2.restore();
                }
                float f25 = bm4Var2.a / f11;
                if (f25 != 0.0f && f25 != 1.0f) {
                    float f26 = f25 + 1.0f;
                    float strokeWidth = paint3.getStrokeWidth();
                    float f27 = (1.0f - f25) * strokeWidth;
                    if (f27 != 0.0f) {
                        rectF2.set((int) ((f10 - (hm.L(16.0f) * f26)) + f27), (int) ((measuredHeight - (hm.L(16.0f) * f26)) + f27), (int) (((hm.L(16.0f) * f26) + f10) - f27), (int) (((hm.L(16.0f) * f26) + measuredHeight) - f27));
                        brb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                        int alpha7 = paint3.getAlpha();
                        paint3.setAlpha((int) (alpha7 * f9));
                        paint3.setStrokeWidth(f27);
                        canvas2.drawRoundRect(rectF2, hm.L(16.0f) * f26, hm.L(16.0f) * f26, paint3);
                        paint3.setStrokeWidth(strokeWidth);
                        paint3.setAlpha(alpha7);
                        if (zv1Var.Ca.g()) {
                            int alpha8 = paint4.getAlpha();
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha8 * f9));
                            paint4.setStrokeWidth(f27);
                            canvas2.drawRoundRect(rectF2, hm.L(16.0f) * f26, hm.L(16.0f) * f26, paint4);
                            paint4.setStrokeWidth(strokeWidth);
                        }
                    }
                }
                int i10 = (int) (f9 * 255.0f);
                Drawable drawable = wqbVar != null ? wqbVar.getDrawable("drawableReplyIcon") : null;
                if (drawable == null) {
                    drawable = brb.P0("drawableReplyIcon");
                }
                drawable.setAlpha(i10);
                drawable.setBounds((int) (f10 - ((drawable.getIntrinsicWidth() / 2) * f8)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f8)), (int) (((drawable.getIntrinsicWidth() / 2) * f8) + f10), (int) (((drawable.getIntrinsicHeight() / 2) * f8) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(op7.d4);
                paint4.setColor(color);
                paint7.setColor(color);
                if (zv1Var.la != 0.0f || zv1Var.isInPreviewMode() || zv1Var.nb || (i2 = zv1Var.g4) == 3 || i2 == 1) {
                    ge2Var = zv1Var.na;
                    if (ge2Var == null) {
                        ge2Var.P = 0.0f;
                        ge2Var.O = false;
                        return;
                    }
                    return;
                }
                canvas2.save();
                if (zv1Var.sa != 0.0f) {
                    float measuredHeight2 = zv1Var.A0.getMeasuredHeight() - zv1Var.la;
                    zv1 zv1Var2 = zv1Var.ra;
                    f3 = (measuredHeight2 + (zv1Var2 == null ? 0.0f : zv1Var2.ma)) * zv1Var.sa;
                } else {
                    f3 = 0.0f;
                }
                canvas2.translate(0.0f, (getMeasuredHeight() - zv1Var.Za) - f3);
                if (zv1Var.na == null) {
                    i5 = ((e) zv1Var).currentAccount;
                    ge2 ge2Var2 = new ge2(i5, zv1Var.fragmentView, zv1Var.l6, zv1Var.Sa, zv1Var.Ta, zv1Var.c(), zv1Var.Ca);
                    zv1Var.na = ge2Var2;
                    ge2Var2.T = zv1Var.td.e;
                    ArrayList arrayList = zv1Var.Rb;
                    if (arrayList == null || arrayList.isEmpty()) {
                        boolean z2 = zv1Var.x4;
                        ge2 ge2Var3 = zv1Var.na;
                        if (z2) {
                            ge2Var3.h();
                        } else {
                            ge2Var3.f();
                        }
                    } else {
                        zv1Var.na.g((TLRPC.Chat) zv1Var.Rb.get(0));
                    }
                    ge2 ge2Var4 = zv1Var.na;
                    ge2Var4.G.I();
                    wm wmVar = ge2Var4.l0;
                    if (wmVar != null && (wr1Var = ge2Var4.b0) != null) {
                        wmVar.b(wr1Var);
                    }
                    op7.f(ge2Var4.f0).b(ge2Var4, i);
                }
                ge2 ge2Var5 = zv1Var.na;
                int measuredWidth3 = getMeasuredWidth() - (zv1Var.f8() ? hm.L(71.0f) : 0);
                ImageReceiver imageReceiver = ge2Var5.G;
                TextPaint textPaint = ge2Var5.f;
                TextPaint textPaint2 = ge2Var5.h;
                boolean z3 = ge2Var5.Y;
                if (measuredWidth3 != ge2Var5.c || (z3 && (tL_forumTopic = ge2Var5.I) != null && ge2Var5.J != tL_forumTopic.id)) {
                    ge2Var5.d = hm.L(56.0f) / f2;
                    ge2Var5.c = measuredWidth3;
                    TLRPC.Chat chat = ge2Var5.H;
                    if (chat != null) {
                        M0 = chat.title;
                    } else {
                        TLRPC.TL_forumTopic tL_forumTopic2 = ge2Var5.I;
                        if (tL_forumTopic2 != null) {
                            M0 = tL_forumTopic2.title;
                        } else {
                            if (z3) {
                                i3 = 0;
                                M0 = nd6.a0(null, null, 2131743929, ye7.t1(ge2Var5.f0).N0(Long.valueOf(-ge2Var5.j0)).title);
                            } else {
                                i3 = 0;
                                M0 = nd6.M0(2131743932, null);
                            }
                            int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                            ge2Var5.y = measureText;
                            int y = b10.y(60.0f, ge2Var5.c, measureText);
                            ge2Var5.y = y;
                            ge2Var5.s = i3b.c(M0, textPaint, y, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y, 1, true);
                            if (!ge2Var5.W) {
                                M02 = nd6.M0(2131743930, null);
                                M03 = nd6.M0(2131746022, null);
                            } else if (z3) {
                                M02 = nd6.M0(2131743928, null);
                                M03 = nd6.M0(2131746021, null);
                            } else {
                                boolean z4 = ge2Var5.X;
                                if (z4 && (i4 = ge2Var5.a) != ge2Var5.g0 && i4 != 0) {
                                    M02 = nd6.M0(2131743934, null);
                                    M03 = nd6.M0(2131746025, null);
                                } else if (z4) {
                                    M02 = nd6.M0(2131743931, null);
                                    M03 = nd6.M0(2131746023, null);
                                } else {
                                    M02 = nd6.M0(2131743933, null);
                                    M03 = nd6.M0(2131746024, null);
                                }
                            }
                            int measureText2 = (int) textPaint2.measureText(M02);
                            ge2Var5.E = measureText2;
                            ge2Var5.E = b10.y(60.0f, ge2Var5.c, measureText2);
                            int i11 = ge2Var5.E;
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            ge2Var5.w = new StaticLayout(M02, textPaint2, i11, alignment, 1.0f, 0.0f, false);
                            int measureText3 = (int) textPaint2.measureText(M03);
                            ge2Var5.F = measureText3;
                            ge2Var5.F = b10.y(60.0f, ge2Var5.c, measureText3);
                            ge2Var5.x = new StaticLayout(M03, textPaint2, ge2Var5.F, alignment, 1.0f, 0.0f, false);
                            imageReceiver.i0((ge2Var5.c / f2) - (hm.L(40.0f) / f2), (hm.L(12.0f) + ge2Var5.d) - (hm.L(40.0f) / f2), hm.L(40.0f), hm.L(40.0f));
                            imageReceiver.q0((int) (hm.L(40.0f) / f2));
                            ge2Var5.d0.d(hm.L(28.0f), hm.L(100.0f));
                            if (z3) {
                                ge2Var5.J = ge2Var5.I == null ? 0L : r3.id;
                            }
                        }
                    }
                    i3 = 0;
                    int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                    ge2Var5.y = measureText4;
                    int y2 = b10.y(60.0f, ge2Var5.c, measureText4);
                    ge2Var5.y = y2;
                    ge2Var5.s = i3b.c(M0, textPaint, y2, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y2, 1, true);
                    if (!ge2Var5.W) {
                    }
                    int measureText22 = (int) textPaint2.measureText(M02);
                    ge2Var5.E = measureText22;
                    ge2Var5.E = b10.y(60.0f, ge2Var5.c, measureText22);
                    int i112 = ge2Var5.E;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    ge2Var5.w = new StaticLayout(M02, textPaint2, i112, alignment2, 1.0f, 0.0f, false);
                    int measureText32 = (int) textPaint2.measureText(M03);
                    ge2Var5.F = measureText32;
                    ge2Var5.F = b10.y(60.0f, ge2Var5.c, measureText32);
                    ge2Var5.x = new StaticLayout(M03, textPaint2, ge2Var5.F, alignment2, 1.0f, 0.0f, false);
                    imageReceiver.i0((ge2Var5.c / f2) - (hm.L(40.0f) / f2), (hm.L(12.0f) + ge2Var5.d) - (hm.L(40.0f) / f2), hm.L(40.0f), hm.L(40.0f));
                    imageReceiver.q0((int) (hm.L(40.0f) / f2));
                    ge2Var5.d0.d(hm.L(28.0f), hm.L(100.0f));
                    if (z3) {
                    }
                }
                float min = Math.min(1.0f, zv1Var.la / hm.L(110.0f));
                canvas2.translate(zv1Var.f8() ? hm.U1(zv1Var.n7(), hm.L(32.0f), hm.L(71.0f)) : 0.0f, -(zv1Var.u7(i4c.c) + zv1Var.U.getInputBubbleHeight() + zv1Var.w.d() + hm.L(10.0f)));
                zv1Var.na.a(canvas2, zv1Var.A0, min, 1.0f - zv1Var.sa);
                canvas2.restore();
                if (zv1Var.ra != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, r2.A0.getMeasuredWidth(), zv1Var.ra.A0.getMeasuredHeight(), (int) (zv1Var.sa * f), 31);
                    canvas2.translate(0.0f, (getMeasuredHeight() - zv1Var.la) - f3);
                    zv1Var.ra.A0.draw(canvas2);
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
        if (zv1Var.la != 0.0f) {
        }
        ge2Var = zv1Var.na;
        if (ge2Var == null) {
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

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        y39 y39Var;
        a aVar;
        zv1 zv1Var = this.G3;
        ou1 ou1Var = zv1Var.v9;
        ou1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hm.r(ou1Var.f0);
            ou1Var.z = false;
        }
        if (!this.W1 && ((y39Var = zv1Var.va) == null || !y39Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) zv1Var).actionBar;
            if (aVar.z() || zv1Var.c8()) {
                return onInterceptTouchEvent;
            }
            E1(motionEvent);
            if (onInterceptTouchEvent || zv1Var.z9) {
                return true;
            }
        }
        return false;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wr1 wr1Var;
        iu1 iu1Var;
        View view;
        s67 messageObject;
        zv1 zv1Var = this.G3;
        if (zv1Var.wb && zv1Var.vb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && zv1Var.D0 != null) {
            zv1Var.wb = false;
            zv1Var.C0.G = false;
            s67 s67Var = (s67) zv1Var.G6[0].get(zv1Var.xb);
            int indexOf = s67Var != null ? zv1Var.M6.indexOf(s67Var) : -1;
            if (indexOf >= 0) {
                zv1Var.C0.h1(zv1Var.D0.K + indexOf, Math.max(hm.L(50.0f) + zv1Var.h7(s67Var), hm.L(102.0f)), false);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (zv1Var.xb != 0 && (wr1Var = zv1Var.A0) != null && (iu1Var = zv1Var.D0) != null && !iu1Var.O && !wr1Var.W1) {
            int childCount = wr1Var.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    view = null;
                    break;
                }
                view = zv1Var.A0.getChildAt(i5);
                if ((view instanceof bd2) && (messageObject = ((bd2) view).getMessageObject()) != null && messageObject.e1() == zv1Var.xb && s67.B0(messageObject.k) == zv1Var.l6) {
                    break;
                } else {
                    i5++;
                }
            }
            int i6 = zv1Var.yb;
            if (view == null) {
                if (i6 != Integer.MIN_VALUE) {
                    zv1Var.xb = 0;
                    zv1Var.yb = TLObject.FLAG_31;
                }
            } else if (i6 != Integer.MIN_VALUE) {
                int top = view.getTop() - i6;
                if (top != 0) {
                    zv1Var.A0.scrollBy(0, top);
                }
            } else if (zv1Var.A0.getPaddingTop() > 0 && !zv1Var.wb) {
                zv1Var.yb = view.getTop();
            }
        }
        int i7 = this.g3;
        int i8 = i3 - i;
        if (i7 != i8) {
            if (i7 != 0) {
                zv1Var.H7(false);
            }
            this.g3 = i8;
        }
        int measuredHeight = getMeasuredHeight();
        if (this.F3 != measuredHeight) {
            this.E3 = true;
            yr1 yr1Var = zv1Var.B0;
            if (yr1Var != null) {
                yr1Var.g();
            }
            zv1Var.p9.f();
            this.E3 = false;
            this.F3 = measuredHeight;
        }
        zv1Var.j6 = false;
        ou1 ou1Var = zv1Var.v9;
        if (ou1Var != null && ou1Var.w()) {
            zv1Var.v9.v();
        }
        zv1Var.P7();
        zv1Var.h8();
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ge2 ge2Var;
        zv1 zv1Var = this.G3;
        fn0 fn0Var = zv1Var.td;
        ou1 ou1Var = zv1Var.v9;
        ou1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hm.r(ou1Var.f0);
            ou1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            zv1Var.Qa = true;
        }
        if (zv1Var.la != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, zv1Var.la / hm.L(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (ge2Var = zv1Var.na) == null || ge2Var.S) {
                ge2 ge2Var2 = zv1Var.na;
                if (ge2Var2 != null && ge2Var2.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ge2 ge2Var3 = zv1Var.na;
                    if (currentTimeMillis - ge2Var3.V < 500 && ge2Var3.N) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        zv1Var.oa = animatorSet;
                        if (zv1Var.na != null) {
                            fn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(zv1Var.la, hm.L(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ur1
                            public final /* synthetic */ wr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                wr1 wr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        zv1 zv1Var2 = wr1Var.G3;
                                        zv1Var2.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        zv1 zv1Var3 = wr1Var.G3;
                                        zv1Var3.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        zv1 zv1Var4 = wr1Var.G3;
                                        zv1Var4.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var4.A0.invalidate();
                                        break;
                                    default:
                                        zv1 zv1Var5 = wr1Var.G3;
                                        zv1Var5.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(r53.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(hm.L(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ur1
                            public final /* synthetic */ wr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                wr1 wr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        zv1 zv1Var2 = wr1Var.G3;
                                        zv1Var2.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        zv1 zv1Var3 = wr1Var.G3;
                                        zv1Var3.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        zv1 zv1Var4 = wr1Var.G3;
                                        zv1Var4.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var4.A0.invalidate();
                                        break;
                                    default:
                                        zv1 zv1Var5 = wr1Var.G3;
                                        zv1Var5.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(fc2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(zv1Var.la, 0.0f);
                zv1Var.oa = ofFloat3;
                if (zv1Var.na != null) {
                    fn0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ur1
                    public final /* synthetic */ wr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        wr1 wr1Var = this.b;
                        switch (b5) {
                            case 0:
                                zv1 zv1Var2 = wr1Var.G3;
                                zv1Var2.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var2.A0.invalidate();
                                break;
                            case 1:
                                zv1 zv1Var3 = wr1Var.G3;
                                zv1Var3.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var3.A0.invalidate();
                                break;
                            case 2:
                                zv1 zv1Var4 = wr1Var.G3;
                                zv1Var4.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var4.A0.invalidate();
                                break;
                            default:
                                zv1 zv1Var5 = wr1Var.G3;
                                zv1Var5.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(fc2.V);
                ofFloat3.start();
            } else if (ge2Var.L != 1.0f) {
                float f = zv1Var.la;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, hm.L(8.0f) + f);
                zv1Var.oa = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ur1
                    public final /* synthetic */ wr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        wr1 wr1Var = this.b;
                        switch (b5) {
                            case 0:
                                zv1 zv1Var2 = wr1Var.G3;
                                zv1Var2.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var2.A0.invalidate();
                                break;
                            case 1:
                                zv1 zv1Var3 = wr1Var.G3;
                                zv1Var3.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var3.A0.invalidate();
                                break;
                            case 2:
                                zv1 zv1Var4 = wr1Var.G3;
                                zv1Var4.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var4.A0.invalidate();
                                break;
                            default:
                                zv1 zv1Var5 = wr1Var.G3;
                                zv1Var5.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                r53 r53Var = r53.f;
                ofFloat4.setInterpolator(r53Var);
                ofFloat4.start();
                final ge2 ge2Var4 = zv1Var.na;
                zo1 zo1Var = new zo1(this, (byte) 6);
                AnimatorSet animatorSet2 = ge2Var4.K;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    ge2Var4.K.cancel();
                }
                ge2Var4.Z = zo1Var;
                ge2Var4.K = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(ge2Var4.L, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ee2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        ge2 ge2Var5 = ge2Var4;
                        ge2Var5.getClass();
                        switch (b5) {
                            case 0:
                                ge2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ge2Var5.U.invalidate();
                                wr1 wr1Var = ge2Var5.b0;
                                if (wr1Var != null) {
                                    wr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                ge2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wr1 wr1Var2 = ge2Var5.b0;
                                if (wr1Var2 != null) {
                                    wr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(ge2Var4.M, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ee2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        ge2 ge2Var5 = ge2Var4;
                        ge2Var5.getClass();
                        switch (b5) {
                            case 0:
                                ge2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ge2Var5.U.invalidate();
                                wr1 wr1Var = ge2Var5.b0;
                                if (wr1Var != null) {
                                    wr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                ge2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wr1 wr1Var2 = ge2Var5.b0;
                                if (wr1Var2 != null) {
                                    wr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ge2Var4.K.addListener(new c91((Object) ge2Var4, (byte) 24));
                ge2Var4.K.playTogether(ofFloat5, ofFloat6);
                ge2Var4.K.setDuration(120L);
                ge2Var4.K.setInterpolator(r53Var);
                ge2Var4.K.start();
            } else {
                zv1Var.G4();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) zv1Var).actionBar;
            if (aVar.z() || zv1Var.c8()) {
                return onTouchEvent;
            }
            E1(motionEvent);
            if (zv1Var.D9 || zv1Var.z9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.G3.h9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        fp9 f4;
        d4d d4dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.G3.w9;
        if (view != null) {
            if ((view instanceof bd2) && (f4 = ((bd2) view).f4()) != null && (d4dVar = f4.e0) != null && f4.f0 && d4dVar.w && !d4dVar.E) {
                if (!d4dVar.x) {
                    return;
                }
                if (!d4dVar.y && (d4dVar.L & 3) != 1) {
                    return;
                }
            }
            E1(null);
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.E3) {
            return;
        }
        iw1 iw1Var = this.G3.Ic;
        if (iw1Var.b != 0) {
            int childCount = iw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                iw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(fa9 fa9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(fa9Var);
    }

    @Override // u99, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            zv1 zv1Var = this.G3;
            zv1Var.O7();
            zv1Var.Q7();
        }
    }
}
