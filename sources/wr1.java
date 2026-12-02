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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wr1 extends tu1 {
    public final pn4 A3;
    public final nva B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final /* synthetic */ bw1 G3;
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
    public final pn4 w3;
    public final nva x3;
    public final pn4 y3;
    public final nva z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr1(bw1 bw1Var, Context context, zv1 zv1Var) {
        super(bw1Var, context, zv1Var);
        this.G3 = bw1Var;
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
        pn4 pn4Var = new pn4(0.0f);
        this.w3 = pn4Var;
        nva nvaVar = new nva(pn4Var);
        nvaVar.h = 0.0f;
        nvaVar.g = 2000.0f;
        nvaVar.m = cq1.j(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        nvaVar.b(new su3(this) { // from class: vr1
            public final /* synthetic */ wr1 b;

            {
                this.b = this;
            }

            @Override // su3
            public final void a(nva nvaVar2, float f, float f2) {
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
        this.x3 = nvaVar;
        pn4 pn4Var2 = new pn4(0.0f);
        this.y3 = pn4Var2;
        nva nvaVar2 = new nva(pn4Var2);
        nvaVar2.h = 0.0f;
        nvaVar2.m = cq1.j(0.0f, 400.0f, 0.5f);
        nvaVar2.b(new su3(this) { // from class: vr1
            public final /* synthetic */ wr1 b;

            {
                this.b = this;
            }

            @Override // su3
            public final void a(nva nvaVar22, float f, float f2) {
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
        this.z3 = nvaVar2;
        pn4 pn4Var3 = new pn4(0.0f);
        this.A3 = pn4Var3;
        nva nvaVar3 = new nva(pn4Var3);
        nvaVar3.h = 0.0f;
        nvaVar3.m = cq1.j(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        nvaVar3.b(new su3(this) { // from class: vr1
            public final /* synthetic */ wr1 b;

            {
                this.b = this;
            }

            @Override // su3
            public final void a(nva nvaVar22, float f, float f2) {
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
        this.B3 = nvaVar3;
        this.D3 = new Path();
        this.F3 = 0;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(ol.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(ol.M(2.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0459  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G1(Canvas canvas, RectF rectF) {
        int i;
        int i2;
        float f;
        bw1 bw1Var;
        float f2;
        int i3;
        float f3;
        int i4;
        o87 o87Var;
        int i5;
        ArrayList arrayList;
        n87 n87Var;
        boolean z;
        int i6;
        o87 currentMessagesGroup;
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
        o87 o87Var2 = null;
        int i17 = 0;
        while (true) {
            i = 8;
            i2 = 2;
            f = 0.0f;
            bw1Var = wr1Var.G3;
            if (i17 >= childCount) {
                f2 = 1.0f;
                break;
            }
            View childAt = wr1Var.getChildAt(i17);
            f2 = 1.0f;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !bw1Var.Xa(childAt, rectF)) {
                if (childAt instanceof td2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((td2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (bw1Var.D0.n && (childAt instanceof br0)) {
                    float measuredHeight3 = ((((wr1Var.getMeasuredHeight() - bw1Var.R9) - bw1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + bw1Var.R9;
                    if (!((br0) childAt).J && !bw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight3) {
                            childAt.setTranslationY(measuredHeight3 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof ghc) {
                    float measuredHeight4 = ((((wr1Var.getMeasuredHeight() - bw1Var.R9) - bw1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + bw1Var.R9;
                    if (!((ghc) childAt).P && !bw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight4) {
                            childAt.setTranslationY(measuredHeight4 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else {
                    if (childAt instanceof ld2) {
                        ld2 ld2Var = (ld2) childAt;
                        o87 currentMessagesGroup2 = ld2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup2 == null || currentMessagesGroup2 != o87Var2) {
                            l87 currentPosition = ld2Var.getCurrentPosition();
                            k77 backgroundDrawable = ld2Var.getBackgroundDrawable();
                            if ((backgroundDrawable.f || ld2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                                boolean z3 = ld2Var.A6;
                                stb stbVar = wr1Var.o2;
                                z2 = true;
                                if (z3 || ld2Var.B6) {
                                    i14 = i17;
                                    if (currentPosition == null) {
                                        Paint b1 = wr1Var.b1("paintChatMessageBackgroundSelected");
                                        zv1 zv1Var = bw1Var.Da;
                                        if ((zv1Var == null || !zv1Var.q) && b1 != null) {
                                            if (bw1Var.X7()) {
                                                measuredHeight = bw1Var.A0.getTop();
                                            } else {
                                                aVar = ((e) bw1Var).actionBar;
                                                measuredHeight = aVar.getMeasuredHeight();
                                            }
                                            float backgroundTranslationY = measuredHeight - bw1Var.m1.getBackgroundTranslationY();
                                            int backgroundSizeY = bw1Var.m1.getBackgroundSizeY();
                                            zv1 zv1Var2 = bw1Var.Da;
                                            if (zv1Var2 != null) {
                                                zv1Var2.c(ld2Var.getX(), backgroundTranslationY, wr1Var.getMeasuredWidth(), backgroundSizeY);
                                            } else {
                                                xtb.q(ld2Var.getX(), backgroundTranslationY, wr1Var.getMeasuredWidth(), backgroundSizeY);
                                            }
                                        } else {
                                            b1 = xtb.a2;
                                            b1.setColor(xtb.v0(xtb.yd, stbVar));
                                        }
                                        Paint paint = b1;
                                        canvas2.save();
                                        canvas2.translate(0.0f, ld2Var.getTranslationY());
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (ld2Var.getAlpha() * ld2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, ld2Var.getTop(), wr1Var.getMeasuredWidth(), ld2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                        canvas2.restore();
                                    }
                                } else {
                                    int y = (int) ld2Var.getY();
                                    canvas2.save();
                                    if (currentPosition == null) {
                                        i15 = ld2Var.getMeasuredHeight();
                                        i14 = i17;
                                    } else {
                                        int measuredHeight5 = ld2Var.getMeasuredHeight() + y;
                                        long j = 0;
                                        float f4 = 0.0f;
                                        int i18 = 0;
                                        while (i18 < childCount) {
                                            View childAt2 = wr1Var.getChildAt(i18);
                                            int i19 = i17;
                                            if (childAt2 instanceof ld2) {
                                                ld2 ld2Var2 = (ld2) childAt2;
                                                if (ld2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                    k77 backgroundDrawable2 = ld2Var2.getBackgroundDrawable();
                                                    i16 = i18;
                                                    y = Math.min(y, (int) ld2Var2.getY());
                                                    measuredHeight5 = Math.max(measuredHeight5, ld2Var2.getMeasuredHeight() + ((int) ld2Var2.getY()));
                                                    long j2 = backgroundDrawable2.l;
                                                    if (j2 > j) {
                                                        j = j2;
                                                        f = ld2Var2.getX() + backgroundDrawable2.h;
                                                        f4 = ld2Var2.getY() + backgroundDrawable2.i;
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
                                    Paint b12 = wr1Var.b1("paintChatMessageBackgroundSelected");
                                    zv1 zv1Var3 = bw1Var.Da;
                                    if (zv1Var3 == null || zv1Var3.q || b12 == null) {
                                        backgroundDrawable.b = null;
                                        backgroundDrawable.a.setColor(xtb.v0(xtb.yd, stbVar));
                                    } else {
                                        backgroundDrawable.b = b12;
                                        if (bw1Var.X7()) {
                                            measuredHeight2 = bw1Var.A0.getTop();
                                        } else {
                                            aVar2 = ((e) bw1Var).actionBar;
                                            measuredHeight2 = aVar2.getMeasuredHeight();
                                        }
                                        float backgroundTranslationY2 = measuredHeight2 - bw1Var.m1.getBackgroundTranslationY();
                                        int backgroundSizeY2 = bw1Var.m1.getBackgroundSizeY();
                                        zv1 zv1Var4 = bw1Var.Da;
                                        if (zv1Var4 != null) {
                                            zv1Var4.c(ld2Var.getX(), backgroundTranslationY2, wr1Var.getMeasuredWidth(), backgroundSizeY2);
                                        } else {
                                            xtb.q(ld2Var.getX(), backgroundTranslationY2, wr1Var.getMeasuredWidth(), backgroundSizeY2);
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
                            o87Var2 = currentMessagesGroup2;
                        } else {
                            i14 = i17;
                            z2 = true;
                        }
                        if (bw1Var.b9 != ld2Var && currentMessagesGroup2 == null && ld2Var.L0()) {
                            canvas2.save();
                            canvas2.translate(ld2Var.getX(), ld2Var.getY() + ld2Var.getPaddingTop());
                            if (ld2Var.getScaleX() != 1.0f) {
                                canvas2.scale(ld2Var.getScaleX(), ld2Var.getScaleY(), ld2Var.getPivotX(), ld2Var.getHeight() >> 1);
                            }
                            ld2Var.M0(canvas2, z2, false);
                            canvas2.restore();
                        }
                    } else {
                        i14 = i17;
                        if (childAt instanceof em1) {
                            em1 em1Var = (em1) childAt;
                            if (em1Var.T()) {
                                canvas2.save();
                                canvas2.translate(em1Var.getX(), em1Var.getY() + em1Var.getPaddingTop());
                                canvas2.scale(em1Var.getScaleX(), em1Var.getScaleY(), em1Var.getMeasuredWidth() / 2.0f, em1Var.getMeasuredHeight() / 2.0f);
                                canvas2.translate(bw1Var.n7() / 2.0f, 0.0f);
                                em1Var.J(canvas2, true);
                                em1Var.M(canvas2, true);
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
        View view = bw1Var.b9;
        o87 currentMessagesGroup3 = view instanceof ld2 ? ((ld2) view).getCurrentMessagesGroup() : null;
        int i21 = 0;
        while (i21 < 3) {
            ArrayList arrayList2 = wr1Var.l3;
            arrayList2.clear();
            if (i21 != i2 || bw1Var.A0.W1) {
                int i22 = 0;
                while (i22 < childCount) {
                    View childAt3 = bw1Var.A0.getChildAt(i22);
                    if (childAt3 instanceof ld2) {
                        ld2 ld2Var3 = (ld2) childAt3;
                        if (childAt3.getY() <= bw1Var.A0.getHeight() && childAt3.getY() + childAt3.getHeight() >= f && ld2Var3.getVisibility() != i && (currentMessagesGroup = ld2Var3.getCurrentMessagesGroup()) != null) {
                            n87 n87Var2 = currentMessagesGroup.m;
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
                            if ((i21 != i7 || n87Var2.i) && ((i21 != 0 || !ld2Var3.getMessageObject().Z) && (i21 != 1 || ld2Var3.getMessageObject().Z))) {
                                boolean z4 = ld2Var3.Pa;
                                if (i21 == i2) {
                                    if (!z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        n87Var2.a = 0;
                                        n87Var2.b = 0;
                                        n87Var2.c = 0;
                                        n87Var2.d = 0;
                                        n87Var2.l = false;
                                        n87Var2.k = false;
                                        n87Var2.m = ld2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    n87Var2.k = ld2Var3.L2();
                                    n87Var2.l = ld2Var3.K2();
                                    backgroundDrawableLeft = ld2Var3.getBackgroundDrawableLeft() + ld2Var3.getLeft();
                                    backgroundDrawableRight = ld2Var3.getBackgroundDrawableRight() + ld2Var3.getLeft();
                                    int backgroundDrawableTop = ld2Var3.getBackgroundDrawableTop() + ld2Var3.getPaddingTop() + ld2Var3.getTop();
                                    int backgroundDrawableBottom = ld2Var3.getBackgroundDrawableBottom() + ld2Var3.getPaddingTop() + ld2Var3.getTop();
                                    if ((ld2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= ol.M(10.0f);
                                    }
                                    i8 = backgroundDrawableTop;
                                    if ((ld2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = ol.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i9 = backgroundDrawableBottom;
                                    if (ld2Var3.Pa) {
                                        n87Var2.m = ld2Var3;
                                    }
                                    i10 = n87Var2.b;
                                    if (i10 != 0 || i8 < i10) {
                                        n87Var2.b = i8;
                                    }
                                    i11 = n87Var2.d;
                                    if (i11 != 0 || i9 > i11) {
                                        n87Var2.d = i9;
                                    }
                                    i12 = n87Var2.a;
                                    if (i12 != 0 || backgroundDrawableLeft < i12) {
                                        n87Var2.a = backgroundDrawableLeft;
                                    }
                                    i13 = n87Var2.c;
                                    if (i13 != 0 || backgroundDrawableRight > i13) {
                                        n87Var2.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    n87Var2.k = ld2Var3.L2();
                                    n87Var2.l = ld2Var3.K2();
                                    backgroundDrawableLeft = ld2Var3.getBackgroundDrawableLeft() + ld2Var3.getLeft();
                                    backgroundDrawableRight = ld2Var3.getBackgroundDrawableRight() + ld2Var3.getLeft();
                                    int backgroundDrawableTop2 = ld2Var3.getBackgroundDrawableTop() + ld2Var3.getPaddingTop() + ld2Var3.getTop();
                                    int backgroundDrawableBottom2 = ld2Var3.getBackgroundDrawableBottom() + ld2Var3.getPaddingTop() + ld2Var3.getTop();
                                    if ((ld2Var3.getCurrentPosition().l & 4) == 0) {
                                    }
                                    i8 = backgroundDrawableTop2;
                                    if ((ld2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i9 = backgroundDrawableBottom2;
                                    if (ld2Var3.Pa) {
                                    }
                                    i10 = n87Var2.b;
                                    if (i10 != 0) {
                                    }
                                    n87Var2.b = i8;
                                    i11 = n87Var2.d;
                                    if (i11 != 0) {
                                    }
                                    n87Var2.d = i9;
                                    i12 = n87Var2.a;
                                    if (i12 != 0) {
                                    }
                                    n87Var2.a = backgroundDrawableLeft;
                                    i13 = n87Var2.c;
                                    if (i13 != 0) {
                                    }
                                    n87Var2.c = backgroundDrawableRight;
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
                    o87 o87Var3 = (o87) arrayList2.get(i23);
                    n87 n87Var3 = o87Var3.m;
                    ArrayList arrayList3 = o87Var3.d;
                    float U1 = n87Var3.m.U1(true);
                    float f5 = n87Var3.a + U1 + n87Var3.e;
                    float f6 = n87Var3.b + n87Var3.f;
                    float f7 = n87Var3.g + n87Var3.c + U1;
                    float f8 = n87Var3.d + n87Var3.h;
                    if (!n87Var3.j) {
                        f6 += n87Var3.m.getTranslationY();
                        f8 += n87Var3.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > ol.M(20.0f) + bw1Var.A0.getMeasuredHeight()) {
                        f8 = ol.M(20.0f) + bw1Var.A0.getMeasuredHeight();
                    }
                    boolean z5 = (n87Var3.m.getScaleX() == f2 && n87Var3.m.getScaleY() == f2) ? false : true;
                    if (z5) {
                        canvas2.save();
                        o87Var = o87Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                        canvas2.scale(n87Var3.m.getScaleX(), n87Var3.m.getScaleY(), cq1.z(f7, f5, 2.0f, f5), cq1.z(f8, f9, 2.0f, f9));
                    } else {
                        o87Var = o87Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                    }
                    int size = arrayList3.size();
                    int i24 = 0;
                    while (true) {
                        if (i24 >= size) {
                            n87Var = n87Var3;
                            z = true;
                            break;
                        }
                        t87 t87Var = (t87) arrayList3.get(i24);
                        n87Var = n87Var3;
                        if (bw1Var.o6[t87.B0(t87Var.k) == bw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(t87Var.e1()) < 0) {
                            z = false;
                            break;
                        } else {
                            i24++;
                            n87Var3 = n87Var;
                        }
                    }
                    float f10 = f8;
                    bw1 bw1Var2 = bw1Var;
                    boolean z6 = z;
                    o87 o87Var4 = o87Var;
                    n87Var.m.K0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, n87Var.k, n87Var.l, z6, 0);
                    if (o87Var4 != currentMessagesGroup3) {
                        n87Var.m = null;
                    }
                    n87Var.o = o87Var4.c;
                    if (z5) {
                        canvas.restore();
                        for (int i25 = 0; i25 < childCount; i25++) {
                            View childAt4 = bw1Var2.A0.getChildAt(i25);
                            if (childAt4 instanceof ld2) {
                                ld2 ld2Var4 = (ld2) childAt4;
                                if (ld2Var4.getCurrentMessagesGroup() == o87Var4) {
                                    int left = ld2Var4.getLeft();
                                    int top = ld2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f10 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    i23++;
                    canvas2 = canvas;
                    bw1Var = bw1Var2;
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
            bw1Var = bw1Var;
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
    public final void H1(Canvas canvas, RectF rectF) {
        float f;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.h3;
        int size = arrayList3.size();
        bw1 bw1Var = this.G3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                ld2 ld2Var = (ld2) arrayList3.get(i);
                if (!bw1Var.Xa(ld2Var, rectF)) {
                    canvas.save();
                    canvas.translate(ld2Var.U1(false) + ld2Var.getLeft(), ld2Var.getY() + ld2Var.getPaddingTop());
                    ld2Var.A1(ld2Var.a() ? ld2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.i3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                ld2 ld2Var2 = (ld2) arrayList4.get(i2);
                if (!bw1Var.Xa(ld2Var2, rectF)) {
                    float U1 = ld2Var2.U1(false) + ld2Var2.getLeft();
                    float y = ld2Var2.getY() + ld2Var2.getPaddingTop();
                    float alpha = ld2Var2.a() ? ld2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(U1, y);
                    ld2Var2.setInvalidatesParent(true);
                    ld2Var2.h1(canvas, alpha);
                    ld2Var2.setInvalidatesParent(false);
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
                ld2 ld2Var3 = (ld2) arrayList5.get(i3);
                if (bw1Var.Xa(ld2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (ld2Var3.getCurrentPosition() == null || (ld2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = ld2Var3.a() ? ld2Var3.getAlpha() : 1.0f;
                    float U12 = ld2Var3.U1(z2) + ld2Var3.getLeft();
                    float y2 = ld2Var3.getY() + ld2Var3.getPaddingTop();
                    canvas.save();
                    o87 currentMessagesGroup = ld2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        n87 n87Var = currentMessagesGroup.m;
                        if (n87Var.j) {
                            float U13 = ld2Var3.U1(z);
                            float f2 = n87Var.a + U13 + n87Var.e;
                            arrayList2 = arrayList5;
                            float f3 = n87Var.b + n87Var.f;
                            float f4 = n87Var.c + U13 + n87Var.g;
                            float f5 = n87Var.d + n87Var.h;
                            if (!n87Var.j) {
                                f3 += ld2Var3.getTranslationY();
                                f5 += ld2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + ol.M(8.0f), f3 + ol.M(8.0f), f4 - ol.M(8.0f), f5 - ol.M(8.0f));
                            if (ld2Var3.getTransitionParams().w0) {
                                canvas.translate(U12, y2);
                                ld2Var3.setInvalidatesParent(true);
                                ld2Var3.Q0(alpha2, canvas, z3);
                                ld2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (ld2Var3.getTransitionParams().w0) {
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
                ld2 ld2Var4 = (ld2) arrayList6.get(i4);
                if (bw1Var.Xa(ld2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = ld2Var4.getCurrentPosition() != null && (ld2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = ld2Var4.a() ? ld2Var4.getAlpha() : 1.0f;
                    float U14 = ld2Var4.U1(false) + ld2Var4.getLeft();
                    float y3 = ld2Var4.getY() + ld2Var4.getPaddingTop();
                    canvas.save();
                    o87 currentMessagesGroup2 = ld2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        n87 n87Var2 = currentMessagesGroup2.m;
                        if (n87Var2.j) {
                            float U15 = ld2Var4.U1(true);
                            float f6 = n87Var2.a + U15 + n87Var2.e;
                            float f7 = n87Var2.b + n87Var2.f;
                            float f8 = n87Var2.c + U15 + n87Var2.g;
                            arrayList = arrayList6;
                            float f9 = n87Var2.d + n87Var2.h;
                            if (!n87Var2.j) {
                                f7 += ld2Var4.getTranslationY();
                                f9 += ld2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + ol.M(f), f7 + ol.M(f), f8 - ol.M(f), f9 - ol.M(f));
                            if (!z4 && ld2Var4.getTransitionParams().w0) {
                                canvas.translate(U14, y3);
                                ld2Var4.setInvalidatesParent(true);
                                ld2Var4.q1(canvas, alpha3, null);
                                ld2Var4.V0(canvas, alpha3);
                                ld2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(U14, y3);
                        ld2Var4.setInvalidatesParent(true);
                        ld2Var4.q1(canvas, alpha3, null);
                        ld2Var4.V0(canvas, alpha3);
                        ld2Var4.setInvalidatesParent(false);
                    }
                    canvas.restore();
                }
                i4++;
                arrayList6 = arrayList;
            }
            arrayList6.clear();
        }
    }

    public final void I1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        bw1 bw1Var = this.G3;
        if (!z || (velocityTracker = bw1Var.D9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = bw1Var.D9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = bw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            bw1Var.D9 = null;
        }
        bw1Var.A9 = false;
        bw1Var.C0.R = true;
        l6c l6cVar = bw1Var.n0;
        if (l6cVar != null) {
            l6cVar.settle(f);
        }
    }

    @Override // mc9
    public final boolean J0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    public final void J1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        o87 T6;
        t87 t87Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        bw1 bw1Var = this.G3;
        if (motionEvent != null) {
            bw1Var.R4 = true;
        }
        if (bw1Var.k8() && bw1Var.x9 == null) {
            if (motionEvent == null) {
                if (bw1Var.A9) {
                    I1(false);
                }
                bw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) bw1Var).inPreviewMode;
                    boolean z3 = (z2 || bw1Var.A7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    bw1Var.z9 = z3;
                    if (z3) {
                        bw1Var.A9 = false;
                        bw1Var.B9 = motionEvent.getX();
                        bw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = bw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        bw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    bw1Var.A9 = false;
                } else if (bw1Var.z9 || bw1Var.A9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (bw1Var.A9) {
                                VelocityTracker velocityTracker2 = bw1Var.D9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                I1(actionMasked == 1);
                            }
                            bw1Var.z9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = bw1Var.D9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - bw1Var.B9;
                    float abs = Math.abs(motionEvent.getY() - bw1Var.C9);
                    if (!bw1Var.z9 || bw1Var.A9 || getScrollState() != 0 || x > (-ol.a1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || bw1Var.C6() == null) {
                        if (bw1Var.A9) {
                            bw1Var.n0.setProgress((-(motionEvent.getX() - bw1Var.B9)) / bw1Var.n0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    bw1Var.C0.R = false;
                    bw1Var.z9 = false;
                    bw1Var.A9 = true;
                    bw1Var.B9 = motionEvent.getX();
                    l6c l6cVar = bw1Var.n0;
                    ValueAnimator valueAnimator = l6cVar.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        l6cVar.K = null;
                    }
                    ol.u1(bw1Var.m1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !bw1Var.E9 && !bw1Var.y9 && bw1Var.x9 == null) {
            z = ((e) bw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof ld2)) {
                    if (!(pressedChildView instanceof em1)) {
                        return;
                    }
                    em1 em1Var = (em1) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!em1Var.V()) {
                        return;
                    }
                    dvc dvcVar = em1Var.J0;
                    float f = (x2 - em1Var.L0) - (em1Var.k0 / 2.0f);
                    float paddingTop = (y - em1Var.M0) - em1Var.getPaddingTop();
                    cvc cvcVar = dvcVar.m;
                    if (cvcVar != null && cvcVar.n && dvcVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (bw1Var.x9 != null) {
                    bw1Var.Bc(0.0f);
                }
                bw1Var.x9 = pressedChildView;
                t87 p7 = bw1Var.p7();
                boolean O4 = bw1Var.O4(p7);
                int i = bw1Var.g4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || bw1Var.s4 != bw1Var.getUserConfig().e())) || (((arrayList = bw1Var.p4) != null && arrayList.contains(p7)) || ((bw1Var.Z6(p7) == 1 && (t87.B0(p7.k) == bw1Var.d7 || p7.m5())) || ((bw1Var.h == null && p7.e1() < 0) || (((chat2 = bw1Var.e) != null && ne2.c0(chat2) && !O4) || bw1Var.A7() || (t87.c3(p7.k) && p7.N3())))))) {
                    bw1Var.Bc(0.0f);
                    bw1Var.x9 = null;
                    return;
                } else {
                    this.o3 = motionEvent.getPointerId(0);
                    bw1Var.y9 = true;
                    this.m3 = (int) motionEvent.getX();
                    this.n3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (bw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.o3) {
            int max = Math.max(ol.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.m3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.n3);
            if (getScrollState() == 0 && bw1Var.y9 && !bw1Var.E9 && max <= (-ol.a1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                bw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                bw1Var.C0.R = false;
                bw1Var.y9 = false;
                bw1Var.E9 = true;
                this.m3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (bw1Var.E9) {
                if (Math.abs(max) < ol.M(50.0f)) {
                    this.s3 = false;
                } else if (!this.s3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.s3 = true;
                }
                float f2 = max;
                bw1Var.Bc(f2);
                t87 p72 = bw1Var.p7();
                if (p72 != null && (p72.g4() || t87.K4(p72.k))) {
                    bw1Var.vd(false, false);
                }
                View view = bw1Var.x9;
                if (view instanceof ld2) {
                    K1((ld2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (bw1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.o3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = bw1Var.x9;
                if (Math.abs(view2 instanceof ld2 ? ((ld2) view2).U1(false) : view2 instanceof em1 ? ((em1) view2).getWalletSlidingOffset() : 0.0f) >= ol.M(50.0f)) {
                    t87 p73 = bw1Var.p7();
                    boolean O42 = bw1Var.O4(p73);
                    rs1 rs1Var = bw1Var.d1;
                    if ((rs1Var == null || rs1Var.getVisibility() != 0 || ((bw1Var.X0 && O42) || p73.X1)) && ((chat = bw1Var.e) == null || ((!ne2.r0(chat) || bw1Var.j8()) && ((!ne2.T(bw1Var.e) || ne2.w(5, bw1Var.e) || bw1Var.e.megagroup) && ne2.n(bw1Var.e))))) {
                        bw1Var.dc(bw1Var.p7());
                    } else {
                        if (p73.c1() != 0 && (T6 = bw1Var.T6(p73.c1())) != null && (t87Var = T6.h) != null) {
                            p73 = t87Var;
                        }
                        bw1Var.F5 = p73;
                        Bundle j = jg4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        bw1Var.Wa(j, p73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        rl3 rl3Var = new rl3(j);
                        rl3Var.E2 = bw1Var;
                        bw1Var.presentFragment(rl3Var);
                    }
                }
            }
            View view3 = bw1Var.x9;
            float slidingOffsetX = view3 instanceof ld2 ? ((ld2) view3).getSlidingOffsetX() : view3 instanceof em1 ? ((em1) view3).getWalletSlidingOffset() : 0.0f;
            this.r3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                bw1Var.x9 = null;
            }
            this.p3 = System.currentTimeMillis();
            this.q3 = 0.0f;
            invalidate();
            bw1Var.y9 = false;
            bw1Var.E9 = false;
            bw1Var.C0.R = true;
        }
    }

    public final void K1(ld2 ld2Var, float f) {
        o87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != ld2Var && (childAt instanceof ld2)) {
                ld2 ld2Var2 = (ld2) childAt;
                if (ld2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    ld2Var2.setSlidingOffset(f);
                    ld2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.G3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // mc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bw1 bw1Var = this.G3;
        bw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (bw1Var.ma != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-bw1Var.ma) - (bw1Var.ta != 0.0f ? (bw1Var.A0.getMeasuredHeight() - bw1Var.ma) * bw1Var.ta : 0.0f);
            bw1Var.Ya = measuredHeight;
            canvas.translate(0.0f, measuredHeight);
            G1(canvas, null);
            super.dispatchDraw(canvas);
            H1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            G1(canvas, null);
            super.dispatchDraw(canvas);
            H1(canvas, null);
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
    /* JADX WARN: Type inference failed for: r0v45, types: [ko5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [ko5] */
    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ld2 ld2Var;
        boolean z;
        ld2 ld2Var2;
        em1 em1Var;
        int i;
        o87 o87Var;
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
        ld2 ld2Var3;
        float f4;
        float checkBoxTranslation;
        int layoutHeight;
        float f5;
        int b;
        o87 o87Var2;
        int top;
        ?? r0;
        float checkBoxTranslation2;
        int b2;
        int i3;
        float x;
        float y;
        byte b3;
        t87 t87Var;
        bw1 bw1Var = this.G3;
        if (bw1Var.g8()) {
            invalidate();
        }
        boolean z7 = view == bw1Var.b9;
        boolean z8 = view instanceof ld2;
        if (z8) {
            ld2Var = (ld2) view;
            z = ld2Var.yb.x0;
        } else {
            ld2Var = null;
            z = false;
        }
        if ((!psa.p0 && ((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z)) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z7 = true;
        }
        if (z8) {
            ld2Var2 = (ld2) view;
            if (bw1Var.F6.contains(ld2Var2)) {
                z7 = true;
            }
            l87 currentPosition = ld2Var2.getCurrentPosition();
            o87Var = ld2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i4 = currentPosition.e;
                int i5 = currentPosition.i;
                if (i4 != i5 && i5 == 1000 && currentPosition.m == null && o87Var.b) {
                    i = ld2Var2.getBackgroundDrawableLeft();
                    i2 = 0;
                    b3 = ld2Var2.M1;
                    if (b3 != 7) {
                    }
                    bw1Var.L8 = ld2Var2;
                    if (!z7) {
                    }
                    if (z7) {
                    }
                    em1Var = null;
                } else if (currentPosition.m != null) {
                    i2 = view.getBottom() - ol.M((ld2Var2.K2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = ld2Var2.M1;
                    if ((b3 != 7 || b3 == 4) && (t87Var = ld2Var2.T5) != null && t87Var.D != 5 && MediaController.y().G(ld2Var2.T5)) {
                        bw1Var.L8 = ld2Var2;
                    }
                    if (!z7) {
                        View view2 = bw1Var.b9;
                        if (view2 instanceof ld2) {
                            ld2 ld2Var4 = (ld2) view2;
                            if (ld2Var4.getCurrentMessagesGroup() != null && ld2Var4.getCurrentMessagesGroup() == o87Var) {
                                z7 = true;
                            }
                        }
                    }
                    if (z7) {
                        ld2Var2.getPhotoImage().getClass();
                    }
                    em1Var = null;
                }
            }
            i = 0;
            i2 = 0;
            b3 = ld2Var2.M1;
            if (b3 != 7) {
            }
            bw1Var.L8 = ld2Var2;
            if (!z7) {
            }
            if (z7) {
            }
            em1Var = null;
        } else {
            if (view instanceof em1) {
                em1Var = (em1) view;
                ld2Var2 = null;
            } else {
                ld2Var2 = null;
                em1Var = null;
            }
            i = 0;
            o87Var = null;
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
            boolean z9 = (ld2Var2 == null || ld2Var2.yb.w1 || o87Var == null || !o87Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float U1 = ld2Var2.U1(true);
                n87 n87Var = o87Var.m;
                z2 = true;
                float f6 = n87Var.c + U1;
                f = 0.0f;
                canvas.clipRect(n87Var.a + U1 + n87Var.e + ol.M(4.0f), n87Var.b + n87Var.f + ol.M(4.0f), (f6 + n87Var.g) - ol.M(4.0f), (n87Var.d + n87Var.h) - ol.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (ld2Var2 != null) {
                sd2 sd2Var = ld2Var2.yb;
                if (sd2Var.w1) {
                    canvas.save();
                    canvas.translate(ld2Var2.getX(), ld2Var2.getY());
                    ld2Var2.d1(canvas);
                    canvas.restore();
                    z3 = sd2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (ld2Var2 == null && ld2Var2.l2()) {
                    canvas.save();
                    canvas.translate(ld2Var2.getX(), ld2Var2.getPaddingTopAnimated() + ld2Var2.getY());
                    ld2Var2.i1(canvas);
                    canvas.restore();
                } else if (em1Var != null) {
                    canvas.save();
                    canvas.translate(em1Var.getX(), em1Var.getY());
                    em1Var.L(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (ld2Var2 == null) {
            }
            if (em1Var != null) {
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
        if (ld2Var2 != null) {
            ld2Var2.S0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (ld2Var2 != null) {
            t87 messageObject = ld2Var2.getMessageObject();
            l87 currentPosition2 = ld2Var2.getCurrentPosition();
            if (!z7) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || ld2Var2.getTransitionParams().D0 || ld2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & ld2Var2.F()) != 0) {
                                this.j3.add(ld2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i6 = currentPosition2.l;
                                if ((i6 & 8) != 0) {
                                }
                            }
                            this.k3.add(ld2Var2);
                        }
                        if (bw1Var.K8 != null && ((messageObject.g4() || t87.K4(messageObject.k)) && !messageObject.S4() && MediaController.y().G(messageObject))) {
                            ImageReceiver photoImage = ld2Var2.getPhotoImage();
                            x = ld2Var2.getX() + photoImage.L0;
                            y = (bw1Var.A0.getY() + ((ld2Var2.getY() + ld2Var2.getPaddingTop()) + photoImage.M0)) - bw1Var.K8.getTop();
                            if (bw1Var.K8.getTranslationX() == x || bw1Var.K8.getTranslationY() != y) {
                                bw1Var.K8.setTranslationX(x);
                                bw1Var.K8.setTranslationY(y);
                                bw1Var.fragmentView.invalidate();
                                bw1Var.K8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.h3.add(ld2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && ld2Var2.k2()) {
                    this.i3.add(ld2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.j3.add(ld2Var2);
                if (currentPosition2 != null) {
                }
                this.k3.add(ld2Var2);
                if (bw1Var.K8 != null) {
                    ImageReceiver photoImage2 = ld2Var2.getPhotoImage();
                    x = ld2Var2.getX() + photoImage2.L0;
                    y = (bw1Var.A0.getY() + ((ld2Var2.getY() + ld2Var2.getPaddingTop()) + photoImage2.M0)) - bw1Var.K8.getTop();
                    if (bw1Var.K8.getTranslationX() == x) {
                    }
                    bw1Var.K8.setTranslationX(x);
                    bw1Var.K8.setTranslationY(y);
                    bw1Var.fragmentView.invalidate();
                    bw1Var.K8.invalidate();
                }
            }
        }
        if (ld2Var != null) {
            t87 messageObject2 = ld2Var.getMessageObject();
            l87 currentPosition3 = ld2Var.getCurrentPosition();
            ImageReceiver avatarImage = ld2Var.getAvatarImage();
            if (avatarImage != null && bw1Var.m7() < 1.0f) {
                o87 u7 = bw1Var.u7(messageObject2);
                if (!ld2Var.getMessageObject().Z) {
                    bw1Var.A0.getClass();
                    if (RecyclerView.S(view) != -1) {
                        z5 = z2;
                        z6 = (!bw1Var.A0.W1 || (u7 != null && u7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (ld2Var.n()) {
                            if (ld2Var.Pa) {
                                b2 = ((SparseArray) bw1Var.q9.s).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) bw1Var.q9.s).keyAt(b2);
                                }
                            } else {
                                b2 = bw1Var.A0.U(view).b();
                            }
                            if (b2 >= 0) {
                                if (u7 != null) {
                                    ArrayList arrayList = u7.e;
                                    if (currentPosition3 != null) {
                                        int indexOf = arrayList.indexOf(currentPosition3);
                                        f4 = 1.0f;
                                        int size = arrayList.size();
                                        z4 = z3;
                                        if ((currentPosition3.l & 8) == 0) {
                                            i3 = b2 - 1;
                                            int i7 = indexOf + 1;
                                            while (i7 < size) {
                                                ld2Var3 = ld2Var2;
                                                if (((l87) arrayList.get(i7)).c > currentPosition3.d) {
                                                    break;
                                                }
                                                i3--;
                                                i7++;
                                                ld2Var2 = ld2Var3;
                                            }
                                        } else {
                                            i3 = (b2 - size) + indexOf;
                                        }
                                        ld2Var3 = ld2Var2;
                                        if (ld2Var.Pa) {
                                            if (bw1Var.A0.L(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.v0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) bw1Var.q9.s).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.v0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = ld2Var.getCheckBoxTranslation() + ld2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (ld2Var3.getLayoutHeight() + ld2Var3.getTransitionParams().j0 + ((int) (ld2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = bw1Var.A0.getMeasuredHeight() - bw1Var.A0.getPaddingBottom();
                                        boolean z10 = ((!ld2Var.n1 || ld2Var.o1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!ld2Var.M2() || ld2Var.getTransitionParams().l2) {
                                            if (ld2Var.getTransitionParams().l2) {
                                                float f7 = ld2Var.getTransitionParams().L1;
                                                if (!ld2Var.M2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) jg4.A(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (ld2Var.j()) {
                                            if (ld2Var.Pa) {
                                                b = ((SparseArray) bw1Var.q9.s).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) bw1Var.q9.s).keyAt(b);
                                                }
                                            } else {
                                                b = bw1Var.A0.U(view).b();
                                            }
                                            if (b >= 0) {
                                                int i8 = paddingTop;
                                                int i9 = b;
                                                ld2 ld2Var5 = ld2Var;
                                                float f8 = checkBoxTranslation;
                                                int i10 = 0;
                                                while (i10 < 20) {
                                                    i10++;
                                                    if (u7 != null) {
                                                        ArrayList arrayList2 = u7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            o87Var2 = u7;
                                                            if ((currentPosition3.l & 4) == 0) {
                                                                i9++;
                                                                int i11 = indexOf2 - 1;
                                                                while (i11 >= 0) {
                                                                    int i12 = i11;
                                                                    if (((l87) arrayList2.get(i11)).d < currentPosition3.c) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    i11 = i12 - 1;
                                                                }
                                                            } else {
                                                                i9 = i9 + indexOf2 + 1;
                                                            }
                                                            if (!ld2Var5.l()) {
                                                                ?? r02 = (View) ((SparseArray) bw1Var.q9.s).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                top = r02.getTop() + r02.getPaddingTop();
                                                                if (!(r02 instanceof ko5)) {
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = f8;
                                                                    ld2Var = ld2Var5;
                                                                    break;
                                                                }
                                                                r0 = (ko5) r02;
                                                                checkBoxTranslation2 = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation2 <= 0.0f) {
                                                                    checkBoxTranslation2 = f8;
                                                                }
                                                                if (!r0.j()) {
                                                                    ld2Var = r0;
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = checkBoxTranslation2;
                                                                    break;
                                                                }
                                                                ld2Var5 = r0;
                                                                f8 = checkBoxTranslation2;
                                                                i8 = top;
                                                                u7 = o87Var2;
                                                            } else {
                                                                pd9 L = bw1Var.A0.L(i9);
                                                                if (L == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = L.a;
                                                                top = r03.getTop() + r03.getPaddingTop();
                                                                if (!(r03 instanceof ld2)) {
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = f8;
                                                                    ld2Var = ld2Var5;
                                                                    break;
                                                                }
                                                                r0 = (ko5) r03;
                                                                checkBoxTranslation2 = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation2 <= 0.0f) {
                                                                    checkBoxTranslation2 = f8;
                                                                }
                                                                if (!r0.j()) {
                                                                    ld2Var = r0;
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = checkBoxTranslation2;
                                                                    break;
                                                                }
                                                                ld2Var5 = r0;
                                                                f8 = checkBoxTranslation2;
                                                                i8 = top;
                                                                u7 = o87Var2;
                                                            }
                                                        }
                                                    }
                                                    o87Var2 = u7;
                                                    i9++;
                                                    if (!ld2Var5.l()) {
                                                    }
                                                }
                                                checkBoxTranslation = f8;
                                                ld2Var = ld2Var5;
                                                paddingTop = i8;
                                            }
                                        }
                                        if (layoutHeight - ol.M(48.0f) < paddingTop) {
                                            layoutHeight = ol.M(48.0f) + paddingTop;
                                        }
                                        if (!ld2Var.n()) {
                                            int bottom = z6 ? view.getBottom() : (int) (ld2Var.getDeltaBottom() + ld2Var.getY() + ld2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (ld2Var instanceof ld2) {
                                            ld2 ld2Var6 = ld2Var;
                                            if (ld2Var6.getCurrentMessagesGroup() != null && ld2Var6.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - ld2Var6.getTranslationY());
                                            }
                                        }
                                        if (z5) {
                                            avatarImage.M0 = layoutHeight - ol.M(44.0f);
                                        }
                                        if (ld2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - bw1Var.m7());
                                        } else {
                                            avatarImage.setAlpha(ld2Var.getAlpha() * (1.0f - bw1Var.m7()));
                                            canvas.scale(ld2Var.getScaleX(), ld2Var.getScaleY(), ld2Var.getPivotX() + ld2Var.getX(), ld2Var.getY() + (ld2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z5) {
                                            avatarImage.v0(z2, false);
                                        }
                                        if (bw1Var.m7() <= 0.0f) {
                                            canvas.scale(f5 - bw1Var.m7(), f5 - bw1Var.m7(), avatarImage.w(), avatarImage.x());
                                            f3 = 0.0f;
                                            canvas.translate(bw1Var.m7() * ol.M(24.0f), 0.0f);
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
                                ld2Var3 = ld2Var2;
                                f4 = 1.0f;
                                i3 = b2 - 1;
                                if (ld2Var.Pa) {
                                }
                                checkBoxTranslation = ld2Var.getCheckBoxTranslation() + ld2Var.getSlidingOffsetX();
                                layoutHeight = (int) (ld2Var3.getLayoutHeight() + ld2Var3.getTransitionParams().j0 + ((int) (ld2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = bw1Var.A0.getMeasuredHeight() - bw1Var.A0.getPaddingBottom();
                                if (ld2Var.n1) {
                                }
                                if (ld2Var.M2()) {
                                }
                                if (ld2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (ld2Var.j()) {
                                }
                                if (layoutHeight - ol.M(48.0f) < paddingTop) {
                                }
                                if (!ld2Var.n()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (ld2Var instanceof ld2) {
                                }
                                if (z5) {
                                }
                                if (ld2Var.a()) {
                                }
                                if (z5) {
                                }
                                if (bw1Var.m7() <= 0.0f) {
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
                        ld2Var3 = ld2Var2;
                        f4 = 1.0f;
                        checkBoxTranslation = ld2Var.getCheckBoxTranslation() + ld2Var.getSlidingOffsetX();
                        layoutHeight = (int) (ld2Var3.getLayoutHeight() + ld2Var3.getTransitionParams().j0 + ((int) (ld2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = bw1Var.A0.getMeasuredHeight() - bw1Var.A0.getPaddingBottom();
                        if (ld2Var.n1) {
                        }
                        if (ld2Var.M2()) {
                        }
                        if (ld2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (ld2Var.j()) {
                        }
                        if (layoutHeight - ol.M(48.0f) < paddingTop) {
                        }
                        if (!ld2Var.n()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (ld2Var instanceof ld2) {
                        }
                        if (z5) {
                        }
                        if (ld2Var.a()) {
                        }
                        if (z5) {
                        }
                        if (bw1Var.m7() <= 0.0f) {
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
                if (bw1Var.A0.W1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (ld2Var.n()) {
                }
                z4 = z3;
                ld2Var3 = ld2Var2;
                f4 = 1.0f;
                checkBoxTranslation = ld2Var.getCheckBoxTranslation() + ld2Var.getSlidingOffsetX();
                layoutHeight = (int) (ld2Var3.getLayoutHeight() + ld2Var3.getTransitionParams().j0 + ((int) (ld2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = bw1Var.A0.getMeasuredHeight() - bw1Var.A0.getPaddingBottom();
                if (ld2Var.n1) {
                }
                if (ld2Var.M2()) {
                }
                if (ld2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (ld2Var.j()) {
                }
                if (layoutHeight - ol.M(48.0f) < paddingTop) {
                }
                if (!ld2Var.n()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (ld2Var instanceof ld2) {
                }
                if (z5) {
                }
                if (ld2Var.a()) {
                }
                if (z5) {
                }
                if (bw1Var.m7() <= 0.0f) {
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
        qe2 qe2Var;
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
        pn4 pn4Var;
        float f7;
        float f8;
        Paint paint3;
        float f9;
        Paint paint4;
        Paint paint5;
        float f10;
        float f11;
        Paint paint6;
        stb stbVar;
        float f12;
        pn4 pn4Var2;
        float f13;
        int i6;
        Paint paint7;
        super.onDraw(canvas);
        bw1 bw1Var = this.G3;
        View view = bw1Var.x9;
        if (view != null) {
            float slidingOffsetX = view instanceof ld2 ? ((ld2) view).getSlidingOffsetX() : view instanceof em1 ? ((em1) view).getWalletSlidingOffset() : 0.0f;
            if (!bw1Var.y9 && !bw1Var.E9 && this.r3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.p3) / 180.0f) + this.q3;
                this.q3 = f14;
                if (f14 > 1.0f) {
                    this.q3 = 1.0f;
                    f14 = 1.0f;
                }
                this.p3 = currentTimeMillis;
                float interpolation = (1.0f - ol.F.getInterpolation(f14)) * this.r3;
                if (interpolation == 0.0f) {
                    this.r3 = 0.0f;
                }
                View view2 = bw1Var.x9;
                if (view2 instanceof ld2) {
                    K1((ld2) view2, interpolation);
                }
                bw1Var.Bc(interpolation);
                t87 p7 = bw1Var.p7();
                if (p7 != null && (p7.g4() || t87.K4(p7.k))) {
                    bw1Var.vd(false, false);
                }
                float f15 = this.q3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    bw1Var.Bc(0.0f);
                    bw1Var.x9 = null;
                }
                invalidate();
            }
            if (bw1Var.x9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                Paint b1 = b1("paintChatActionBackground");
                Paint paint8 = xtb.h2;
                Paint paint9 = this.u3;
                if (paint9.getColor() != b1.getColor()) {
                    paint9.setColor(b1.getColor());
                }
                Paint paint10 = this.v3;
                if (paint10.getColor() != paint8.getColor()) {
                    paint10.setColor(paint8.getColor());
                }
                if (paint9.getShader() != b1.getShader()) {
                    paint9.setShader(b1.getShader());
                }
                if (paint10.getShader() != paint8.getShader()) {
                    paint10.setShader(paint8.getShader());
                }
                pn4 pn4Var3 = this.y3;
                float f16 = pn4Var3.a;
                f = 255.0f;
                float f17 = this.t3;
                float f18 = f16 / f17;
                f2 = 2.0f;
                int color = paint10.getColor();
                if (f18 > 1.0f) {
                    this.C3 = true;
                }
                View view3 = bw1Var.x9;
                i = 2;
                float U1 = view3 instanceof ld2 ? ((ld2) view3).U1(false) : view3 instanceof em1 ? ((em1) view3).getWalletSlidingOffset() : 0.0f;
                pn4 pn4Var4 = this.w3;
                float f19 = pn4Var4.a;
                pn4 pn4Var5 = this.A3;
                nva nvaVar = this.B3;
                nva nvaVar2 = this.z3;
                if (f19 == 0.0f) {
                    nvaVar2.d();
                    paint = b1;
                    paint2 = paint8;
                    nvaVar2.m.i = 0.0d;
                    pn4Var3.a = 0.0f;
                    nvaVar.d();
                    nvaVar.m.i = 0.0d;
                    pn4Var5.a = 0.0f;
                    this.C3 = false;
                } else {
                    paint = b1;
                    paint2 = paint8;
                }
                if (((float) nvaVar2.m.i) != f17) {
                    f4 = 1.0f;
                    f5 = zze.a(((-U1) - ol.M(20.0f)) / ol.M(30.0f), 0.0f, 1.0f);
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                if (f5 == f4) {
                    ova ovaVar = nvaVar2.m;
                    f6 = 20.0f;
                    pn4Var = pn4Var5;
                    if (((float) ovaVar.i) != f17) {
                        double d = f17;
                        ovaVar.i = d;
                        nvaVar2.h();
                        nvaVar.m.i = d;
                        nvaVar.h();
                    }
                } else {
                    f6 = 20.0f;
                    pn4Var = pn4Var5;
                }
                float f20 = U1 <= ((float) (-ol.M(f6))) ? f17 : 0.0f;
                nva nvaVar3 = this.x3;
                ova ovaVar2 = nvaVar3.m;
                if (f20 != ((float) ovaVar2.i)) {
                    ovaVar2.i = f20;
                    if (!nvaVar3.f) {
                        nvaVar3.h();
                    }
                }
                float f21 = pn4Var4.a / f17;
                t87 p72 = bw1Var.p7();
                float measuredWidth = (U1 * ((p72 == null || !p72.N3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (bw1Var.x9.getMeasuredHeight() / 2.0f) + bw1Var.x9.getTop();
                if (this.C3) {
                    f8 = f18;
                    f7 = 0.0f;
                } else {
                    f7 = 1.0f - f18;
                    f8 = f21;
                }
                int i7 = xtb.d6;
                stb stbVar2 = this.o2;
                boolean z = lo2.h(xtb.v0(i7, stbVar2)) <= 0.5d;
                if (f21 != 0.0f) {
                    RectF rectF = ol.P;
                    pn4 pn4Var6 = pn4Var;
                    rectF.set((int) ((paint9.getStrokeWidth() / 2.0f) + (measuredWidth - (ol.M(16.0f) * f8))), (int) ((paint9.getStrokeWidth() / 2.0f) + (measuredHeight - (ol.M(16.0f) * f8))), (int) (((ol.M(16.0f) * f8) + measuredWidth) - (paint9.getStrokeWidth() / 2.0f)), (int) (((ol.M(16.0f) * f8) + measuredHeight) - (paint9.getStrokeWidth() / 2.0f)));
                    xtb.q(0.0f, getY() + rectF.top, getMeasuredWidth(), ol.q.y);
                    if (f18 == 0.0f) {
                        int alpha = paint9.getAlpha();
                        paint9.setAlpha((int) (alpha * f21));
                        float f22 = f5 * 360.0f;
                        f9 = f21;
                        paint5 = paint;
                        f11 = f17;
                        stbVar = stbVar2;
                        f10 = measuredWidth;
                        paint6 = paint2;
                        f12 = f5;
                        pn4Var2 = pn4Var6;
                        canvas.drawArc(rectF, -90.0f, f22, false, paint9);
                        paint9.setAlpha(alpha);
                        if (bw1Var.Da.h()) {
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
                        stbVar = stbVar2;
                        f12 = f5;
                        pn4Var2 = pn4Var6;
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
                    stbVar = stbVar2;
                    f12 = f5;
                    pn4Var2 = pn4Var;
                }
                RectF rectF2 = ol.P;
                rectF2.set((int) (f10 - (ol.M(16.0f) * f8)), (int) (measuredHeight - (ol.M(16.0f) * f8)), (int) ((ol.M(16.0f) * f8) + f10), (int) ((ol.M(16.0f) * f8) + measuredHeight));
                int measuredWidth2 = getMeasuredWidth();
                Point point = ol.q;
                xtb.q(0.0f, getY() + rectF2.top, measuredWidth2, point.y);
                this.D3.rewind();
                Path.Direction direction = Path.Direction.CW;
                this.D3.addRoundRect(rectF2, ol.M(16.0f) * f8, ol.M(16.0f) * f8, direction);
                int alpha3 = paint5.getAlpha();
                float f23 = f9 * 0.6f * f12;
                int i8 = (int) (alpha3 * f23);
                Paint paint11 = paint5;
                paint11.setAlpha(i8);
                canvas2.drawPath(this.D3, paint11);
                paint11.setAlpha(alpha3);
                if (bw1Var.Da.h()) {
                    int alpha4 = xtb.h2.getAlpha();
                    if (z) {
                        f13 = f7;
                        xtb.h2.setColor(-1);
                    } else {
                        f13 = f7;
                    }
                    xtb.h2.setAlpha((int) (alpha4 * f23));
                    canvas2.drawPath(this.D3, xtb.h2);
                    xtb.h2.setAlpha(alpha4);
                } else {
                    f13 = f7;
                }
                int i9 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
                if (i9 != 0) {
                    i6 = i9;
                    paint7 = paint6;
                    rectF2.set((int) (f10 - (ol.M(16.0f) * f13)), (int) (measuredHeight - (ol.M(16.0f) * f13)), (int) ((ol.M(16.0f) * f13) + f10), (int) ((ol.M(16.0f) * f13) + measuredHeight));
                    this.D3.rewind();
                    this.D3.addRoundRect(rectF2, ol.M(16.0f), ol.M(16.0f), direction);
                    canvas2.save();
                    canvas2.clipPath(this.D3, Region.Op.DIFFERENCE);
                } else {
                    i6 = i9;
                    paint7 = paint6;
                }
                rectF2.set((int) (f10 - (ol.M(16.0f) * f8)), (int) (measuredHeight - (ol.M(16.0f) * f8)), (int) ((ol.M(16.0f) * f8) + f10), (int) ((ol.M(16.0f) * f8) + measuredHeight));
                xtb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                this.D3.rewind();
                this.D3.addRoundRect(rectF2, ol.M(16.0f) * f8, ol.M(16.0f) * f8, direction);
                int alpha5 = paint11.getAlpha();
                float f24 = 0.4f * f9;
                paint11.setAlpha((int) (alpha5 * f24));
                canvas2.drawPath(this.D3, paint11);
                paint11.setAlpha(alpha5);
                if (bw1Var.Da.h()) {
                    int alpha6 = xtb.h2.getAlpha();
                    if (z) {
                        xtb.h2.setColor(-1);
                    }
                    xtb.h2.setAlpha((int) (f24 * alpha6));
                    canvas2.drawPath(this.D3, xtb.h2);
                    xtb.h2.setAlpha(alpha6);
                }
                if (i6 != 0) {
                    canvas2.restore();
                }
                float f25 = pn4Var2.a / f11;
                if (f25 != 0.0f && f25 != 1.0f) {
                    float f26 = f25 + 1.0f;
                    float strokeWidth = paint3.getStrokeWidth();
                    float f27 = (1.0f - f25) * strokeWidth;
                    if (f27 != 0.0f) {
                        rectF2.set((int) ((f10 - (ol.M(16.0f) * f26)) + f27), (int) ((measuredHeight - (ol.M(16.0f) * f26)) + f27), (int) (((ol.M(16.0f) * f26) + f10) - f27), (int) (((ol.M(16.0f) * f26) + measuredHeight) - f27));
                        xtb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                        int alpha7 = paint3.getAlpha();
                        paint3.setAlpha((int) (alpha7 * f9));
                        paint3.setStrokeWidth(f27);
                        canvas2.drawRoundRect(rectF2, ol.M(16.0f) * f26, ol.M(16.0f) * f26, paint3);
                        paint3.setStrokeWidth(strokeWidth);
                        paint3.setAlpha(alpha7);
                        if (bw1Var.Da.h()) {
                            int alpha8 = paint4.getAlpha();
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha8 * f9));
                            paint4.setStrokeWidth(f27);
                            canvas2.drawRoundRect(rectF2, ol.M(16.0f) * f26, ol.M(16.0f) * f26, paint4);
                            paint4.setStrokeWidth(strokeWidth);
                        }
                    }
                }
                int i10 = (int) (f9 * 255.0f);
                Drawable drawable = stbVar != null ? stbVar.getDrawable("drawableReplyIcon") : null;
                if (drawable == null) {
                    drawable = xtb.P0("drawableReplyIcon");
                }
                drawable.setAlpha(i10);
                drawable.setBounds((int) (f10 - ((drawable.getIntrinsicWidth() / 2) * f8)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f8)), (int) (((drawable.getIntrinsicWidth() / 2) * f8) + f10), (int) (((drawable.getIntrinsicHeight() / 2) * f8) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(es7.d4);
                paint4.setColor(color);
                paint7.setColor(color);
                if (bw1Var.ma != 0.0f || bw1Var.isInPreviewMode() || bw1Var.ob || (i2 = bw1Var.g4) == 3 || i2 == 1) {
                    qe2Var = bw1Var.oa;
                    if (qe2Var == null) {
                        qe2Var.P = 0.0f;
                        qe2Var.O = false;
                        return;
                    }
                    return;
                }
                canvas2.save();
                if (bw1Var.ta != 0.0f) {
                    float measuredHeight2 = bw1Var.A0.getMeasuredHeight() - bw1Var.ma;
                    bw1 bw1Var2 = bw1Var.sa;
                    f3 = (measuredHeight2 + (bw1Var2 == null ? 0.0f : bw1Var2.na)) * bw1Var.ta;
                } else {
                    f3 = 0.0f;
                }
                canvas2.translate(0.0f, (getMeasuredHeight() - bw1Var.ab) - f3);
                if (bw1Var.oa == null) {
                    i5 = ((e) bw1Var).currentAccount;
                    qe2 qe2Var2 = new qe2(i5, bw1Var.fragmentView, bw1Var.l6, bw1Var.Ta, bw1Var.Ua, bw1Var.c(), bw1Var.Da);
                    bw1Var.oa = qe2Var2;
                    qe2Var2.T = bw1Var.ud.e;
                    ArrayList arrayList = bw1Var.Ub;
                    if (arrayList == null || arrayList.isEmpty()) {
                        boolean z2 = bw1Var.x4;
                        qe2 qe2Var3 = bw1Var.oa;
                        if (z2) {
                            qe2Var3.h();
                        } else {
                            qe2Var3.f();
                        }
                    } else {
                        bw1Var.oa.g((TLRPC.Chat) bw1Var.Ub.get(0));
                    }
                    qe2 qe2Var4 = bw1Var.oa;
                    qe2Var4.G.I();
                    dm dmVar = qe2Var4.l0;
                    if (dmVar != null && (wr1Var = qe2Var4.b0) != null) {
                        dmVar.b(wr1Var);
                    }
                    es7.f(qe2Var4.f0).b(qe2Var4, i);
                }
                qe2 qe2Var5 = bw1Var.oa;
                int measuredWidth3 = getMeasuredWidth() - (bw1Var.e8() ? ol.M(71.0f) : 0);
                ImageReceiver imageReceiver = qe2Var5.G;
                TextPaint textPaint = qe2Var5.f;
                TextPaint textPaint2 = qe2Var5.h;
                boolean z3 = qe2Var5.Y;
                if (measuredWidth3 != qe2Var5.c || (z3 && (tL_forumTopic = qe2Var5.I) != null && qe2Var5.J != tL_forumTopic.id)) {
                    qe2Var5.d = ol.M(56.0f) / f2;
                    qe2Var5.c = measuredWidth3;
                    TLRPC.Chat chat = qe2Var5.H;
                    if (chat != null) {
                        M0 = chat.title;
                    } else {
                        TLRPC.TL_forumTopic tL_forumTopic2 = qe2Var5.I;
                        if (tL_forumTopic2 != null) {
                            M0 = tL_forumTopic2.title;
                        } else {
                            if (z3) {
                                i3 = 0;
                                M0 = pf6.a0(null, null, 2131743947, zg7.s1(qe2Var5.f0).M0(Long.valueOf(-qe2Var5.j0)).title);
                            } else {
                                i3 = 0;
                                M0 = pf6.M0(2131743950, null);
                            }
                            int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                            qe2Var5.y = measureText;
                            int y = z00.y(60.0f, qe2Var5.c, measureText);
                            qe2Var5.y = y;
                            qe2Var5.s = g6b.c(M0, textPaint, y, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y, 1, true);
                            if (!qe2Var5.W) {
                                M02 = pf6.M0(2131743948, null);
                                M03 = pf6.M0(2131746041, null);
                            } else if (z3) {
                                M02 = pf6.M0(2131743946, null);
                                M03 = pf6.M0(2131746040, null);
                            } else {
                                boolean z4 = qe2Var5.X;
                                if (z4 && (i4 = qe2Var5.a) != qe2Var5.g0 && i4 != 0) {
                                    M02 = pf6.M0(2131743952, null);
                                    M03 = pf6.M0(2131746044, null);
                                } else if (z4) {
                                    M02 = pf6.M0(2131743949, null);
                                    M03 = pf6.M0(2131746042, null);
                                } else {
                                    M02 = pf6.M0(2131743951, null);
                                    M03 = pf6.M0(2131746043, null);
                                }
                            }
                            int measureText2 = (int) textPaint2.measureText(M02);
                            qe2Var5.E = measureText2;
                            qe2Var5.E = z00.y(60.0f, qe2Var5.c, measureText2);
                            int i11 = qe2Var5.E;
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            qe2Var5.w = new StaticLayout(M02, textPaint2, i11, alignment, 1.0f, 0.0f, false);
                            int measureText3 = (int) textPaint2.measureText(M03);
                            qe2Var5.F = measureText3;
                            qe2Var5.F = z00.y(60.0f, qe2Var5.c, measureText3);
                            qe2Var5.x = new StaticLayout(M03, textPaint2, qe2Var5.F, alignment, 1.0f, 0.0f, false);
                            imageReceiver.i0((qe2Var5.c / f2) - (ol.M(40.0f) / f2), (ol.M(12.0f) + qe2Var5.d) - (ol.M(40.0f) / f2), ol.M(40.0f), ol.M(40.0f));
                            imageReceiver.q0((int) (ol.M(40.0f) / f2));
                            qe2Var5.d0.d(ol.M(28.0f), ol.M(100.0f));
                            if (z3) {
                                qe2Var5.J = qe2Var5.I == null ? 0L : r3.id;
                            }
                        }
                    }
                    i3 = 0;
                    int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                    qe2Var5.y = measureText4;
                    int y2 = z00.y(60.0f, qe2Var5.c, measureText4);
                    qe2Var5.y = y2;
                    qe2Var5.s = g6b.c(M0, textPaint, y2, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y2, 1, true);
                    if (!qe2Var5.W) {
                    }
                    int measureText22 = (int) textPaint2.measureText(M02);
                    qe2Var5.E = measureText22;
                    qe2Var5.E = z00.y(60.0f, qe2Var5.c, measureText22);
                    int i112 = qe2Var5.E;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    qe2Var5.w = new StaticLayout(M02, textPaint2, i112, alignment2, 1.0f, 0.0f, false);
                    int measureText32 = (int) textPaint2.measureText(M03);
                    qe2Var5.F = measureText32;
                    qe2Var5.F = z00.y(60.0f, qe2Var5.c, measureText32);
                    qe2Var5.x = new StaticLayout(M03, textPaint2, qe2Var5.F, alignment2, 1.0f, 0.0f, false);
                    imageReceiver.i0((qe2Var5.c / f2) - (ol.M(40.0f) / f2), (ol.M(12.0f) + qe2Var5.d) - (ol.M(40.0f) / f2), ol.M(40.0f), ol.M(40.0f));
                    imageReceiver.q0((int) (ol.M(40.0f) / f2));
                    qe2Var5.d0.d(ol.M(28.0f), ol.M(100.0f));
                    if (z3) {
                    }
                }
                float min = Math.min(1.0f, bw1Var.ma / ol.M(110.0f));
                canvas2.translate(bw1Var.e8() ? ol.V1(bw1Var.m7(), ol.M(32.0f), ol.M(71.0f)) : 0.0f, -(bw1Var.t7(f7c.c) + bw1Var.U.getInputBubbleHeight() + bw1Var.w.d() + ol.M(10.0f)));
                bw1Var.oa.a(canvas2, bw1Var.A0, min, 1.0f - bw1Var.ta);
                canvas2.restore();
                if (bw1Var.sa != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, r2.A0.getMeasuredWidth(), bw1Var.sa.A0.getMeasuredHeight(), (int) (bw1Var.ta * f), 31);
                    canvas2.translate(0.0f, (getMeasuredHeight() - bw1Var.ma) - f3);
                    bw1Var.sa.A0.draw(canvas2);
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
        if (bw1Var.ma != 0.0f) {
        }
        qe2Var = bw1Var.oa;
        if (qe2Var == null) {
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

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t69 t69Var;
        a aVar;
        bw1 bw1Var = this.G3;
        qu1 qu1Var = bw1Var.w9;
        qu1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ol.r(qu1Var.f0);
            qu1Var.z = false;
        }
        if (!this.W1 && ((t69Var = bw1Var.wa) == null || !t69Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) bw1Var).actionBar;
            if (aVar.B() || bw1Var.b8()) {
                return onInterceptTouchEvent;
            }
            J1(motionEvent);
            if (onInterceptTouchEvent || bw1Var.A9) {
                return true;
            }
        }
        return false;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wr1 wr1Var;
        ku1 ku1Var;
        View view;
        t87 messageObject;
        bw1 bw1Var = this.G3;
        if (bw1Var.xb && bw1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            bw1Var.ca = true;
            bw1Var.Rc();
        }
        if (bw1Var.xb && bw1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && bw1Var.D0 != null) {
            bw1Var.xb = false;
            bw1Var.C0.G = false;
            t87 t87Var = (t87) bw1Var.G6[0].get(bw1Var.yb);
            int indexOf = t87Var != null ? bw1Var.M6.indexOf(t87Var) : -1;
            if (indexOf >= 0) {
                bw1Var.C0.h1(bw1Var.D0.K + indexOf, Math.max(ol.M(50.0f) + bw1Var.g7(t87Var), ol.M(bw1Var.Bb ? 47.0f : 102.0f)), false);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (bw1Var.yb != 0 && (wr1Var = bw1Var.A0) != null && (ku1Var = bw1Var.D0) != null && !ku1Var.O && !wr1Var.W1) {
            int childCount = wr1Var.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    view = null;
                    break;
                }
                view = bw1Var.A0.getChildAt(i5);
                if ((view instanceof ld2) && (messageObject = ((ld2) view).getMessageObject()) != null && messageObject.e1() == bw1Var.yb && t87.B0(messageObject.k) == bw1Var.l6) {
                    break;
                } else {
                    i5++;
                }
            }
            int i6 = bw1Var.zb;
            if (view == null) {
                if (i6 != Integer.MIN_VALUE) {
                    bw1Var.Ya();
                }
            } else if (i6 != Integer.MIN_VALUE) {
                int top = view.getTop() - i6;
                if (top != 0) {
                    bw1Var.A0.scrollBy(0, top);
                }
            } else if (bw1Var.A0.getPaddingTop() > 0 && !bw1Var.xb) {
                bw1Var.zb = view.getTop();
            }
        }
        int i7 = this.g3;
        int i8 = i3 - i;
        if (i7 != i8) {
            if (i7 != 0) {
                bw1Var.G7(false);
            }
            this.g3 = i8;
        }
        int measuredHeight = getMeasuredHeight();
        if (this.F3 != measuredHeight) {
            this.E3 = true;
            yr1 yr1Var = bw1Var.B0;
            if (yr1Var != null) {
                yr1Var.g();
            }
            bw1Var.q9.f();
            this.E3 = false;
            this.F3 = measuredHeight;
        }
        bw1Var.j6 = false;
        qu1 qu1Var = bw1Var.w9;
        if (qu1Var != null && qu1Var.w()) {
            bw1Var.w9.v();
        }
        bw1Var.O7();
        bw1Var.g8();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        qe2 qe2Var;
        bw1 bw1Var = this.G3;
        cn0 cn0Var = bw1Var.ud;
        qu1 qu1Var = bw1Var.w9;
        qu1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ol.r(qu1Var.f0);
            qu1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            bw1Var.Ra = true;
        }
        if (bw1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, bw1Var.ma / ol.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (qe2Var = bw1Var.oa) == null || qe2Var.S) {
                qe2 qe2Var2 = bw1Var.oa;
                if (qe2Var2 != null && qe2Var2.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    qe2 qe2Var3 = bw1Var.oa;
                    if (currentTimeMillis - qe2Var3.V < 500 && qe2Var3.N) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        bw1Var.pa = animatorSet;
                        if (bw1Var.oa != null) {
                            cn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(bw1Var.ma, ol.M(111.0f));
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
                                        bw1 bw1Var2 = wr1Var.G3;
                                        bw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        bw1 bw1Var3 = wr1Var.G3;
                                        bw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        bw1 bw1Var4 = wr1Var.G3;
                                        bw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        bw1 bw1Var5 = wr1Var.G3;
                                        bw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(j63.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ol.M(111.0f), 0.0f);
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
                                        bw1 bw1Var2 = wr1Var.G3;
                                        bw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        bw1 bw1Var3 = wr1Var.G3;
                                        bw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        bw1 bw1Var4 = wr1Var.G3;
                                        bw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        bw1 bw1Var5 = wr1Var.G3;
                                        bw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        bw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(pc2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(bw1Var.ma, 0.0f);
                bw1Var.pa = ofFloat3;
                if (bw1Var.oa != null) {
                    cn0Var.a(false, true);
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
                                bw1 bw1Var2 = wr1Var.G3;
                                bw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var2.A0.invalidate();
                                break;
                            case 1:
                                bw1 bw1Var3 = wr1Var.G3;
                                bw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var3.A0.invalidate();
                                break;
                            case 2:
                                bw1 bw1Var4 = wr1Var.G3;
                                bw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var4.A0.invalidate();
                                break;
                            default:
                                bw1 bw1Var5 = wr1Var.G3;
                                bw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(pc2.V);
                ofFloat3.start();
            } else if (qe2Var.L != 1.0f) {
                float f = bw1Var.ma;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, ol.M(8.0f) + f);
                bw1Var.pa = ofFloat4;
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
                                bw1 bw1Var2 = wr1Var.G3;
                                bw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var2.A0.invalidate();
                                break;
                            case 1:
                                bw1 bw1Var3 = wr1Var.G3;
                                bw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var3.A0.invalidate();
                                break;
                            case 2:
                                bw1 bw1Var4 = wr1Var.G3;
                                bw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var4.A0.invalidate();
                                break;
                            default:
                                bw1 bw1Var5 = wr1Var.G3;
                                bw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                j63 j63Var = j63.f;
                ofFloat4.setInterpolator(j63Var);
                ofFloat4.start();
                final qe2 qe2Var4 = bw1Var.oa;
                ap1 ap1Var = new ap1(this, (byte) 6);
                AnimatorSet animatorSet2 = qe2Var4.K;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    qe2Var4.K.cancel();
                }
                qe2Var4.Z = ap1Var;
                qe2Var4.K = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(qe2Var4.L, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: oe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        qe2 qe2Var5 = qe2Var4;
                        qe2Var5.getClass();
                        switch (b5) {
                            case 0:
                                qe2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                qe2Var5.U.invalidate();
                                wr1 wr1Var = qe2Var5.b0;
                                if (wr1Var != null) {
                                    wr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                qe2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wr1 wr1Var2 = qe2Var5.b0;
                                if (wr1Var2 != null) {
                                    wr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(qe2Var4.M, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: oe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        qe2 qe2Var5 = qe2Var4;
                        qe2Var5.getClass();
                        switch (b5) {
                            case 0:
                                qe2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                qe2Var5.U.invalidate();
                                wr1 wr1Var = qe2Var5.b0;
                                if (wr1Var != null) {
                                    wr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                qe2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                wr1 wr1Var2 = qe2Var5.b0;
                                if (wr1Var2 != null) {
                                    wr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                qe2Var4.K.addListener(new z81((Object) qe2Var4, (byte) 24));
                qe2Var4.K.playTogether(ofFloat5, ofFloat6);
                qe2Var4.K.setDuration(120L);
                qe2Var4.K.setInterpolator(j63Var);
                qe2Var4.K.start();
            } else {
                bw1Var.G4();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) bw1Var).actionBar;
            if (aVar.B() || bw1Var.b8()) {
                return onTouchEvent;
            }
            J1(motionEvent);
            if (bw1Var.E9 || bw1Var.A9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // mc9
    public final void r1(View view, float f, float f2, boolean z) {
        o87 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            t87 messageObject = ld2Var.getMessageObject();
            if (messageObject.I3() || messageObject.U2() || (currentMessagesGroup = ld2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof ld2)) {
                    ld2 ld2Var2 = (ld2) childAt;
                    if (ld2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        ld2Var2.setPressed(z);
                    }
                }
            }
        }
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
        xr9 g4;
        o7d o7dVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.G3.x9;
        if (view != null) {
            if ((view instanceof ld2) && (g4 = ((ld2) view).g4()) != null && (o7dVar = g4.g0) != null && g4.h0 && o7dVar.w && !o7dVar.E) {
                if (!o7dVar.x) {
                    return;
                }
                if (!o7dVar.y && (o7dVar.L & 3) != 1) {
                    return;
                }
            }
            J1(null);
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.E3) {
            return;
        }
        kw1 kw1Var = this.G3.Jc;
        if (kw1Var.b != 0) {
            int childCount = kw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                kw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(xc9 xc9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(xc9Var);
    }

    @Override // mc9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            bw1 bw1Var = this.G3;
            bw1Var.N7();
            bw1Var.P7();
        }
    }
}
