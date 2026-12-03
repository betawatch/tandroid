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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xr1 extends uu1 {
    public final qn4 A3;
    public final nva B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final /* synthetic */ cw1 G3;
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
    public final qn4 w3;
    public final nva x3;
    public final qn4 y3;
    public final nva z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr1(cw1 cw1Var, Context context, aw1 aw1Var) {
        super(cw1Var, context, aw1Var);
        this.G3 = cw1Var;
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
        qn4 qn4Var = new qn4(0.0f);
        this.w3 = qn4Var;
        nva nvaVar = new nva(qn4Var);
        nvaVar.h = 0.0f;
        nvaVar.g = 2000.0f;
        nvaVar.m = dq1.k(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        nvaVar.b(new tu3(this) { // from class: wr1
            public final /* synthetic */ xr1 b;

            {
                this.b = this;
            }

            @Override // tu3
            public final void a(nva nvaVar2, float f, float f2) {
                byte b3 = b2;
                xr1 xr1Var = this.b;
                switch (b3) {
                    case 0:
                        xr1Var.invalidate();
                        break;
                    case 1:
                        xr1Var.invalidate();
                        break;
                    default:
                        xr1Var.invalidate();
                        break;
                }
            }
        });
        this.x3 = nvaVar;
        qn4 qn4Var2 = new qn4(0.0f);
        this.y3 = qn4Var2;
        nva nvaVar2 = new nva(qn4Var2);
        nvaVar2.h = 0.0f;
        nvaVar2.m = dq1.k(0.0f, 400.0f, 0.5f);
        nvaVar2.b(new tu3(this) { // from class: wr1
            public final /* synthetic */ xr1 b;

            {
                this.b = this;
            }

            @Override // tu3
            public final void a(nva nvaVar22, float f, float f2) {
                byte b3 = b;
                xr1 xr1Var = this.b;
                switch (b3) {
                    case 0:
                        xr1Var.invalidate();
                        break;
                    case 1:
                        xr1Var.invalidate();
                        break;
                    default:
                        xr1Var.invalidate();
                        break;
                }
            }
        });
        this.z3 = nvaVar2;
        qn4 qn4Var3 = new qn4(0.0f);
        this.A3 = qn4Var3;
        nva nvaVar3 = new nva(qn4Var3);
        nvaVar3.h = 0.0f;
        nvaVar3.m = dq1.k(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        nvaVar3.b(new tu3(this) { // from class: wr1
            public final /* synthetic */ xr1 b;

            {
                this.b = this;
            }

            @Override // tu3
            public final void a(nva nvaVar22, float f, float f2) {
                byte b32 = b3;
                xr1 xr1Var = this.b;
                switch (b32) {
                    case 0:
                        xr1Var.invalidate();
                        break;
                    case 1:
                        xr1Var.invalidate();
                        break;
                    default:
                        xr1Var.invalidate();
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
        paint.setStrokeWidth(pl.M(2.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(pl.M(2.0f));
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
        cw1 cw1Var;
        float f2;
        int i3;
        float f3;
        int i4;
        p87 p87Var;
        int i5;
        ArrayList arrayList;
        o87 o87Var;
        boolean z;
        int i6;
        p87 currentMessagesGroup;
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
        xr1 xr1Var = this;
        Canvas canvas2 = canvas;
        int childCount = xr1Var.getChildCount();
        p87 p87Var2 = null;
        int i17 = 0;
        while (true) {
            i = 8;
            i2 = 2;
            f = 0.0f;
            cw1Var = xr1Var.G3;
            if (i17 >= childCount) {
                f2 = 1.0f;
                break;
            }
            View childAt = xr1Var.getChildAt(i17);
            f2 = 1.0f;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !cw1Var.Xa(childAt, rectF)) {
                if (childAt instanceof ud2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((ud2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (cw1Var.D0.n && (childAt instanceof cr0)) {
                    float measuredHeight3 = ((((xr1Var.getMeasuredHeight() - cw1Var.R9) - cw1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + cw1Var.R9;
                    if (!((cr0) childAt).J && !cw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight3) {
                            childAt.setTranslationY(measuredHeight3 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof ghc) {
                    float measuredHeight4 = ((((xr1Var.getMeasuredHeight() - cw1Var.R9) - cw1Var.ab) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + cw1Var.R9;
                    if (!((ghc) childAt).P && !cw1Var.A0.W1) {
                        if (childAt.getTop() > measuredHeight4) {
                            childAt.setTranslationY(measuredHeight4 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else {
                    if (childAt instanceof md2) {
                        md2 md2Var = (md2) childAt;
                        p87 currentMessagesGroup2 = md2Var.getCurrentMessagesGroup();
                        if (currentMessagesGroup2 == null || currentMessagesGroup2 != p87Var2) {
                            m87 currentPosition = md2Var.getCurrentPosition();
                            l77 backgroundDrawable = md2Var.getBackgroundDrawable();
                            if ((backgroundDrawable.f || md2Var.B2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                                boolean z3 = md2Var.A6;
                                stb stbVar = xr1Var.o2;
                                z2 = true;
                                if (z3 || md2Var.B6) {
                                    i14 = i17;
                                    if (currentPosition == null) {
                                        Paint b1 = xr1Var.b1("paintChatMessageBackgroundSelected");
                                        aw1 aw1Var = cw1Var.Da;
                                        if ((aw1Var == null || !aw1Var.q) && b1 != null) {
                                            if (cw1Var.X7()) {
                                                measuredHeight = cw1Var.A0.getTop();
                                            } else {
                                                aVar = ((e) cw1Var).actionBar;
                                                measuredHeight = aVar.getMeasuredHeight();
                                            }
                                            float backgroundTranslationY = measuredHeight - cw1Var.m1.getBackgroundTranslationY();
                                            int backgroundSizeY = cw1Var.m1.getBackgroundSizeY();
                                            aw1 aw1Var2 = cw1Var.Da;
                                            if (aw1Var2 != null) {
                                                aw1Var2.c(md2Var.getX(), backgroundTranslationY, xr1Var.getMeasuredWidth(), backgroundSizeY);
                                            } else {
                                                wtb.q(md2Var.getX(), backgroundTranslationY, xr1Var.getMeasuredWidth(), backgroundSizeY);
                                            }
                                        } else {
                                            b1 = wtb.a2;
                                            b1.setColor(wtb.v0(wtb.yd, stbVar));
                                        }
                                        Paint paint = b1;
                                        canvas2.save();
                                        canvas2.translate(0.0f, md2Var.getTranslationY());
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (md2Var.getAlpha() * md2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, md2Var.getTop(), xr1Var.getMeasuredWidth(), md2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                        canvas2.restore();
                                    }
                                } else {
                                    int y = (int) md2Var.getY();
                                    canvas2.save();
                                    if (currentPosition == null) {
                                        i15 = md2Var.getMeasuredHeight();
                                        i14 = i17;
                                    } else {
                                        int measuredHeight5 = md2Var.getMeasuredHeight() + y;
                                        long j = 0;
                                        float f4 = 0.0f;
                                        int i18 = 0;
                                        while (i18 < childCount) {
                                            View childAt2 = xr1Var.getChildAt(i18);
                                            int i19 = i17;
                                            if (childAt2 instanceof md2) {
                                                md2 md2Var2 = (md2) childAt2;
                                                if (md2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                    l77 backgroundDrawable2 = md2Var2.getBackgroundDrawable();
                                                    i16 = i18;
                                                    y = Math.min(y, (int) md2Var2.getY());
                                                    measuredHeight5 = Math.max(measuredHeight5, md2Var2.getMeasuredHeight() + ((int) md2Var2.getY()));
                                                    long j2 = backgroundDrawable2.l;
                                                    if (j2 > j) {
                                                        j = j2;
                                                        f = md2Var2.getX() + backgroundDrawable2.h;
                                                        f4 = md2Var2.getY() + backgroundDrawable2.i;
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
                                    canvas2.clipRect(0, y, xr1Var.getMeasuredWidth(), i20);
                                    Paint b12 = xr1Var.b1("paintChatMessageBackgroundSelected");
                                    aw1 aw1Var3 = cw1Var.Da;
                                    if (aw1Var3 == null || aw1Var3.q || b12 == null) {
                                        backgroundDrawable.b = null;
                                        backgroundDrawable.a.setColor(wtb.v0(wtb.yd, stbVar));
                                    } else {
                                        backgroundDrawable.b = b12;
                                        if (cw1Var.X7()) {
                                            measuredHeight2 = cw1Var.A0.getTop();
                                        } else {
                                            aVar2 = ((e) cw1Var).actionBar;
                                            measuredHeight2 = aVar2.getMeasuredHeight();
                                        }
                                        float backgroundTranslationY2 = measuredHeight2 - cw1Var.m1.getBackgroundTranslationY();
                                        int backgroundSizeY2 = cw1Var.m1.getBackgroundSizeY();
                                        aw1 aw1Var4 = cw1Var.Da;
                                        if (aw1Var4 != null) {
                                            aw1Var4.c(md2Var.getX(), backgroundTranslationY2, xr1Var.getMeasuredWidth(), backgroundSizeY2);
                                        } else {
                                            wtb.q(md2Var.getX(), backgroundTranslationY2, xr1Var.getMeasuredWidth(), backgroundSizeY2);
                                        }
                                    }
                                    backgroundDrawable.setBounds(0, y, xr1Var.getMeasuredWidth(), i20);
                                    backgroundDrawable.draw(canvas2);
                                    canvas2.restore();
                                }
                            } else {
                                i14 = i17;
                                z2 = true;
                            }
                            p87Var2 = currentMessagesGroup2;
                        } else {
                            i14 = i17;
                            z2 = true;
                        }
                        if (cw1Var.b9 != md2Var && currentMessagesGroup2 == null && md2Var.L0()) {
                            canvas2.save();
                            canvas2.translate(md2Var.getX(), md2Var.getY() + md2Var.getPaddingTop());
                            if (md2Var.getScaleX() != 1.0f) {
                                canvas2.scale(md2Var.getScaleX(), md2Var.getScaleY(), md2Var.getPivotX(), md2Var.getHeight() >> 1);
                            }
                            md2Var.M0(canvas2, z2, false);
                            canvas2.restore();
                        }
                    } else {
                        i14 = i17;
                        if (childAt instanceof fm1) {
                            fm1 fm1Var = (fm1) childAt;
                            if (fm1Var.T()) {
                                canvas2.save();
                                canvas2.translate(fm1Var.getX(), fm1Var.getY() + fm1Var.getPaddingTop());
                                canvas2.scale(fm1Var.getScaleX(), fm1Var.getScaleY(), fm1Var.getMeasuredWidth() / 2.0f, fm1Var.getMeasuredHeight() / 2.0f);
                                canvas2.translate(cw1Var.n7() / 2.0f, 0.0f);
                                fm1Var.J(canvas2, true);
                                fm1Var.M(canvas2, true);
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
        View view = cw1Var.b9;
        p87 currentMessagesGroup3 = view instanceof md2 ? ((md2) view).getCurrentMessagesGroup() : null;
        int i21 = 0;
        while (i21 < 3) {
            ArrayList arrayList2 = xr1Var.l3;
            arrayList2.clear();
            if (i21 != i2 || cw1Var.A0.W1) {
                int i22 = 0;
                while (i22 < childCount) {
                    View childAt3 = cw1Var.A0.getChildAt(i22);
                    if (childAt3 instanceof md2) {
                        md2 md2Var3 = (md2) childAt3;
                        if (childAt3.getY() <= cw1Var.A0.getHeight() && childAt3.getY() + childAt3.getHeight() >= f && md2Var3.getVisibility() != i && (currentMessagesGroup = md2Var3.getCurrentMessagesGroup()) != null) {
                            o87 o87Var2 = currentMessagesGroup.m;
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
                            if ((i21 != i7 || o87Var2.i) && ((i21 != 0 || !md2Var3.getMessageObject().Z) && (i21 != 1 || md2Var3.getMessageObject().Z))) {
                                boolean z4 = md2Var3.Pa;
                                if (i21 == i2) {
                                    if (!z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                        o87Var2.a = 0;
                                        o87Var2.b = 0;
                                        o87Var2.c = 0;
                                        o87Var2.d = 0;
                                        o87Var2.l = false;
                                        o87Var2.k = false;
                                        o87Var2.m = md2Var3;
                                        arrayList2.add(currentMessagesGroup);
                                    }
                                    o87Var2.k = md2Var3.L2();
                                    o87Var2.l = md2Var3.K2();
                                    backgroundDrawableLeft = md2Var3.getBackgroundDrawableLeft() + md2Var3.getLeft();
                                    backgroundDrawableRight = md2Var3.getBackgroundDrawableRight() + md2Var3.getLeft();
                                    int backgroundDrawableTop = md2Var3.getBackgroundDrawableTop() + md2Var3.getPaddingTop() + md2Var3.getTop();
                                    int backgroundDrawableBottom = md2Var3.getBackgroundDrawableBottom() + md2Var3.getPaddingTop() + md2Var3.getTop();
                                    if ((md2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= pl.M(10.0f);
                                    }
                                    i8 = backgroundDrawableTop;
                                    if ((md2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = pl.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    i9 = backgroundDrawableBottom;
                                    if (md2Var3.Pa) {
                                        o87Var2.m = md2Var3;
                                    }
                                    i10 = o87Var2.b;
                                    if (i10 != 0 || i8 < i10) {
                                        o87Var2.b = i8;
                                    }
                                    i11 = o87Var2.d;
                                    if (i11 != 0 || i9 > i11) {
                                        o87Var2.d = i9;
                                    }
                                    i12 = o87Var2.a;
                                    if (i12 != 0 || backgroundDrawableLeft < i12) {
                                        o87Var2.a = backgroundDrawableLeft;
                                    }
                                    i13 = o87Var2.c;
                                    if (i13 != 0 || backgroundDrawableRight > i13) {
                                        o87Var2.c = backgroundDrawableRight;
                                    }
                                } else {
                                    if (z4) {
                                    }
                                    if (!arrayList2.contains(currentMessagesGroup)) {
                                    }
                                    o87Var2.k = md2Var3.L2();
                                    o87Var2.l = md2Var3.K2();
                                    backgroundDrawableLeft = md2Var3.getBackgroundDrawableLeft() + md2Var3.getLeft();
                                    backgroundDrawableRight = md2Var3.getBackgroundDrawableRight() + md2Var3.getLeft();
                                    int backgroundDrawableTop2 = md2Var3.getBackgroundDrawableTop() + md2Var3.getPaddingTop() + md2Var3.getTop();
                                    int backgroundDrawableBottom2 = md2Var3.getBackgroundDrawableBottom() + md2Var3.getPaddingTop() + md2Var3.getTop();
                                    if ((md2Var3.getCurrentPosition().l & 4) == 0) {
                                    }
                                    i8 = backgroundDrawableTop2;
                                    if ((md2Var3.getCurrentPosition().l & 8) == 0) {
                                    }
                                    i9 = backgroundDrawableBottom2;
                                    if (md2Var3.Pa) {
                                    }
                                    i10 = o87Var2.b;
                                    if (i10 != 0) {
                                    }
                                    o87Var2.b = i8;
                                    i11 = o87Var2.d;
                                    if (i11 != 0) {
                                    }
                                    o87Var2.d = i9;
                                    i12 = o87Var2.a;
                                    if (i12 != 0) {
                                    }
                                    o87Var2.a = backgroundDrawableLeft;
                                    i13 = o87Var2.c;
                                    if (i13 != 0) {
                                    }
                                    o87Var2.c = backgroundDrawableRight;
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
                    p87 p87Var3 = (p87) arrayList2.get(i23);
                    o87 o87Var3 = p87Var3.m;
                    ArrayList arrayList3 = p87Var3.d;
                    float U1 = o87Var3.m.U1(true);
                    float f5 = o87Var3.a + U1 + o87Var3.e;
                    float f6 = o87Var3.b + o87Var3.f;
                    float f7 = o87Var3.g + o87Var3.c + U1;
                    float f8 = o87Var3.d + o87Var3.h;
                    if (!o87Var3.j) {
                        f6 += o87Var3.m.getTranslationY();
                        f8 += o87Var3.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > pl.M(20.0f) + cw1Var.A0.getMeasuredHeight()) {
                        f8 = pl.M(20.0f) + cw1Var.A0.getMeasuredHeight();
                    }
                    boolean z5 = (o87Var3.m.getScaleX() == f2 && o87Var3.m.getScaleY() == f2) ? false : true;
                    if (z5) {
                        canvas2.save();
                        p87Var = p87Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                        canvas2.scale(o87Var3.m.getScaleX(), o87Var3.m.getScaleY(), dq1.z(f7, f5, 2.0f, f5), dq1.z(f8, f9, 2.0f, f9));
                    } else {
                        p87Var = p87Var3;
                        i5 = i21;
                        arrayList = arrayList2;
                    }
                    int size = arrayList3.size();
                    int i24 = 0;
                    while (true) {
                        if (i24 >= size) {
                            o87Var = o87Var3;
                            z = true;
                            break;
                        }
                        u87 u87Var = (u87) arrayList3.get(i24);
                        o87Var = o87Var3;
                        if (cw1Var.o6[u87.B0(u87Var.k) == cw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(u87Var.f1()) < 0) {
                            z = false;
                            break;
                        } else {
                            i24++;
                            o87Var3 = o87Var;
                        }
                    }
                    float f10 = f8;
                    cw1 cw1Var2 = cw1Var;
                    boolean z6 = z;
                    p87 p87Var4 = p87Var;
                    o87Var.m.K0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, o87Var.k, o87Var.l, z6, 0);
                    if (p87Var4 != currentMessagesGroup3) {
                        o87Var.m = null;
                    }
                    o87Var.o = p87Var4.c;
                    if (z5) {
                        canvas.restore();
                        for (int i25 = 0; i25 < childCount; i25++) {
                            View childAt4 = cw1Var2.A0.getChildAt(i25);
                            if (childAt4 instanceof md2) {
                                md2 md2Var4 = (md2) childAt4;
                                if (md2Var4.getCurrentMessagesGroup() == p87Var4) {
                                    int left = md2Var4.getLeft();
                                    int top = md2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f10 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    i23++;
                    canvas2 = canvas;
                    cw1Var = cw1Var2;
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
            cw1Var = cw1Var;
            i = i3;
            f = f3;
            i2 = i4;
            i21++;
            xr1Var = this;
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
        cw1 cw1Var = this.G3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                md2 md2Var = (md2) arrayList3.get(i);
                if (!cw1Var.Xa(md2Var, rectF)) {
                    canvas.save();
                    canvas.translate(md2Var.U1(false) + md2Var.getLeft(), md2Var.getY() + md2Var.getPaddingTop());
                    md2Var.A1(md2Var.a() ? md2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.i3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                md2 md2Var2 = (md2) arrayList4.get(i2);
                if (!cw1Var.Xa(md2Var2, rectF)) {
                    float U1 = md2Var2.U1(false) + md2Var2.getLeft();
                    float y = md2Var2.getY() + md2Var2.getPaddingTop();
                    float alpha = md2Var2.a() ? md2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(U1, y);
                    md2Var2.setInvalidatesParent(true);
                    md2Var2.h1(canvas, alpha);
                    md2Var2.setInvalidatesParent(false);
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
                md2 md2Var3 = (md2) arrayList5.get(i3);
                if (cw1Var.Xa(md2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (md2Var3.getCurrentPosition() == null || (md2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = md2Var3.a() ? md2Var3.getAlpha() : 1.0f;
                    float U12 = md2Var3.U1(z2) + md2Var3.getLeft();
                    float y2 = md2Var3.getY() + md2Var3.getPaddingTop();
                    canvas.save();
                    p87 currentMessagesGroup = md2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        o87 o87Var = currentMessagesGroup.m;
                        if (o87Var.j) {
                            float U13 = md2Var3.U1(z);
                            float f2 = o87Var.a + U13 + o87Var.e;
                            arrayList2 = arrayList5;
                            float f3 = o87Var.b + o87Var.f;
                            float f4 = o87Var.c + U13 + o87Var.g;
                            float f5 = o87Var.d + o87Var.h;
                            if (!o87Var.j) {
                                f3 += md2Var3.getTranslationY();
                                f5 += md2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + pl.M(8.0f), f3 + pl.M(8.0f), f4 - pl.M(8.0f), f5 - pl.M(8.0f));
                            if (md2Var3.getTransitionParams().w0) {
                                canvas.translate(U12, y2);
                                md2Var3.setInvalidatesParent(true);
                                md2Var3.Q0(alpha2, canvas, z3);
                                md2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (md2Var3.getTransitionParams().w0) {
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
                md2 md2Var4 = (md2) arrayList6.get(i4);
                if (cw1Var.Xa(md2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = md2Var4.getCurrentPosition() != null && (md2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = md2Var4.a() ? md2Var4.getAlpha() : 1.0f;
                    float U14 = md2Var4.U1(false) + md2Var4.getLeft();
                    float y3 = md2Var4.getY() + md2Var4.getPaddingTop();
                    canvas.save();
                    p87 currentMessagesGroup2 = md2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        o87 o87Var2 = currentMessagesGroup2.m;
                        if (o87Var2.j) {
                            float U15 = md2Var4.U1(true);
                            float f6 = o87Var2.a + U15 + o87Var2.e;
                            float f7 = o87Var2.b + o87Var2.f;
                            float f8 = o87Var2.c + U15 + o87Var2.g;
                            arrayList = arrayList6;
                            float f9 = o87Var2.d + o87Var2.h;
                            if (!o87Var2.j) {
                                f7 += md2Var4.getTranslationY();
                                f9 += md2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + pl.M(f), f7 + pl.M(f), f8 - pl.M(f), f9 - pl.M(f));
                            if (!z4 && md2Var4.getTransitionParams().w0) {
                                canvas.translate(U14, y3);
                                md2Var4.setInvalidatesParent(true);
                                md2Var4.q1(canvas, alpha3, null);
                                md2Var4.V0(canvas, alpha3);
                                md2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(U14, y3);
                        md2Var4.setInvalidatesParent(true);
                        md2Var4.q1(canvas, alpha3, null);
                        md2Var4.V0(canvas, alpha3);
                        md2Var4.setInvalidatesParent(false);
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
        cw1 cw1Var = this.G3;
        if (!z || (velocityTracker = cw1Var.D9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = cw1Var.D9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = cw1Var.D9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            cw1Var.D9 = null;
        }
        cw1Var.A9 = false;
        cw1Var.C0.R = true;
        l6c l6cVar = cw1Var.n0;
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
        p87 T6;
        u87 u87Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        cw1 cw1Var = this.G3;
        if (motionEvent != null) {
            cw1Var.R4 = true;
        }
        if (cw1Var.k8() && cw1Var.x9 == null) {
            if (motionEvent == null) {
                if (cw1Var.A9) {
                    I1(false);
                }
                cw1Var.z9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) cw1Var).inPreviewMode;
                    boolean z3 = (z2 || cw1Var.A7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    cw1Var.z9 = z3;
                    if (z3) {
                        cw1Var.A9 = false;
                        cw1Var.B9 = motionEvent.getX();
                        cw1Var.C9 = motionEvent.getY();
                        VelocityTracker velocityTracker = cw1Var.D9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        cw1Var.D9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    cw1Var.A9 = false;
                } else if (cw1Var.z9 || cw1Var.A9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (cw1Var.A9) {
                                VelocityTracker velocityTracker2 = cw1Var.D9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                I1(actionMasked == 1);
                            }
                            cw1Var.z9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = cw1Var.D9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - cw1Var.B9;
                    float abs = Math.abs(motionEvent.getY() - cw1Var.C9);
                    if (!cw1Var.z9 || cw1Var.A9 || getScrollState() != 0 || x > (-pl.b1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || cw1Var.C6() == null) {
                        if (cw1Var.A9) {
                            cw1Var.n0.setProgress((-(motionEvent.getX() - cw1Var.B9)) / cw1Var.n0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    cw1Var.C0.R = false;
                    cw1Var.z9 = false;
                    cw1Var.A9 = true;
                    cw1Var.B9 = motionEvent.getX();
                    l6c l6cVar = cw1Var.n0;
                    ValueAnimator valueAnimator = l6cVar.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        l6cVar.K = null;
                    }
                    pl.v1(cw1Var.m1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !cw1Var.E9 && !cw1Var.y9 && cw1Var.x9 == null) {
            z = ((e) cw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof md2)) {
                    if (!(pressedChildView instanceof fm1)) {
                        return;
                    }
                    fm1 fm1Var = (fm1) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!fm1Var.V()) {
                        return;
                    }
                    dvc dvcVar = fm1Var.J0;
                    float f = (x2 - fm1Var.L0) - (fm1Var.k0 / 2.0f);
                    float paddingTop = (y - fm1Var.M0) - fm1Var.getPaddingTop();
                    cvc cvcVar = dvcVar.m;
                    if (cvcVar != null && cvcVar.n && dvcVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (cw1Var.x9 != null) {
                    cw1Var.Ac(0.0f);
                }
                cw1Var.x9 = pressedChildView;
                u87 p7 = cw1Var.p7();
                boolean O4 = cw1Var.O4(p7);
                int i = cw1Var.g4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || cw1Var.s4 != cw1Var.getUserConfig().e())) || (((arrayList = cw1Var.p4) != null && arrayList.contains(p7)) || ((cw1Var.Z6(p7) == 1 && (u87.B0(p7.k) == cw1Var.d7 || p7.n5())) || ((cw1Var.h == null && p7.f1() < 0) || (((chat2 = cw1Var.e) != null && oe2.c0(chat2) && !O4) || cw1Var.A7() || (u87.d3(p7.k) && p7.O3())))))) {
                    cw1Var.Ac(0.0f);
                    cw1Var.x9 = null;
                    return;
                } else {
                    this.o3 = motionEvent.getPointerId(0);
                    cw1Var.y9 = true;
                    this.m3 = (int) motionEvent.getX();
                    this.n3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (cw1Var.x9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.o3) {
            int max = Math.max(pl.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.m3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.n3);
            if (getScrollState() == 0 && cw1Var.y9 && !cw1Var.E9 && max <= (-pl.b1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                cw1Var.x9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                cw1Var.C0.R = false;
                cw1Var.y9 = false;
                cw1Var.E9 = true;
                this.m3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (cw1Var.E9) {
                if (Math.abs(max) < pl.M(50.0f)) {
                    this.s3 = false;
                } else if (!this.s3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.s3 = true;
                }
                float f2 = max;
                cw1Var.Ac(f2);
                u87 p72 = cw1Var.p7();
                if (p72 != null && (p72.h4() || u87.L4(p72.k))) {
                    cw1Var.vd(false, false);
                }
                View view = cw1Var.x9;
                if (view instanceof md2) {
                    K1((md2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (cw1Var.x9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.o3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = cw1Var.x9;
                if (Math.abs(view2 instanceof md2 ? ((md2) view2).U1(false) : view2 instanceof fm1 ? ((fm1) view2).getWalletSlidingOffset() : 0.0f) >= pl.M(50.0f)) {
                    u87 p73 = cw1Var.p7();
                    boolean O42 = cw1Var.O4(p73);
                    ss1 ss1Var = cw1Var.d1;
                    if ((ss1Var == null || ss1Var.getVisibility() != 0 || ((cw1Var.X0 && O42) || p73.X1)) && ((chat = cw1Var.e) == null || ((!oe2.r0(chat) || cw1Var.j8()) && ((!oe2.T(cw1Var.e) || oe2.w(5, cw1Var.e) || cw1Var.e.megagroup) && oe2.n(cw1Var.e))))) {
                        cw1Var.cc(cw1Var.p7());
                    } else {
                        if (p73.d1() != 0 && (T6 = cw1Var.T6(p73.d1())) != null && (u87Var = T6.h) != null) {
                            p73 = u87Var;
                        }
                        cw1Var.F5 = p73;
                        Bundle j = en4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        cw1Var.Wa(j, p73);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        sl3 sl3Var = new sl3(j);
                        sl3Var.E2 = cw1Var;
                        cw1Var.presentFragment(sl3Var);
                    }
                }
            }
            View view3 = cw1Var.x9;
            float slidingOffsetX = view3 instanceof md2 ? ((md2) view3).getSlidingOffsetX() : view3 instanceof fm1 ? ((fm1) view3).getWalletSlidingOffset() : 0.0f;
            this.r3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                cw1Var.x9 = null;
            }
            this.p3 = System.currentTimeMillis();
            this.q3 = 0.0f;
            invalidate();
            cw1Var.y9 = false;
            cw1Var.E9 = false;
            cw1Var.C0.R = true;
        }
    }

    public final void K1(md2 md2Var, float f) {
        p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != md2Var && (childAt instanceof md2)) {
                md2 md2Var2 = (md2) childAt;
                if (md2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    md2Var2.setSlidingOffset(f);
                    md2Var2.invalidate();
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
        cw1 cw1Var = this.G3;
        cw1Var.L8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (cw1Var.ma != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-cw1Var.ma) - (cw1Var.ta != 0.0f ? (cw1Var.A0.getMeasuredHeight() - cw1Var.ma) * cw1Var.ta : 0.0f);
            cw1Var.Ya = measuredHeight;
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
        throw new UnsupportedOperationException("Method not decompiled: xr1.draw(android.graphics.Canvas):void");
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
    /* JADX WARN: Type inference failed for: r0v45, types: [lo5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [lo5] */
    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        md2 md2Var;
        boolean z;
        md2 md2Var2;
        fm1 fm1Var;
        int i;
        p87 p87Var;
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
        md2 md2Var3;
        float f4;
        float checkBoxTranslation;
        int layoutHeight;
        float f5;
        int b;
        p87 p87Var2;
        int top;
        ?? r0;
        float checkBoxTranslation2;
        int b2;
        int i3;
        float x;
        float y;
        byte b3;
        u87 u87Var;
        cw1 cw1Var = this.G3;
        if (cw1Var.g8()) {
            invalidate();
        }
        boolean z7 = view == cw1Var.b9;
        boolean z8 = view instanceof md2;
        if (z8) {
            md2Var = (md2) view;
            z = md2Var.yb.x0;
        } else {
            md2Var = null;
            z = false;
        }
        if ((!psa.p0 && ((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z)) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z7 = true;
        }
        if (z8) {
            md2Var2 = (md2) view;
            if (cw1Var.F6.contains(md2Var2)) {
                z7 = true;
            }
            m87 currentPosition = md2Var2.getCurrentPosition();
            p87Var = md2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i4 = currentPosition.e;
                int i5 = currentPosition.i;
                if (i4 != i5 && i5 == 1000 && currentPosition.m == null && p87Var.b) {
                    i = md2Var2.getBackgroundDrawableLeft();
                    i2 = 0;
                    b3 = md2Var2.M1;
                    if (b3 != 7) {
                    }
                    cw1Var.L8 = md2Var2;
                    if (!z7) {
                    }
                    if (z7) {
                    }
                    fm1Var = null;
                } else if (currentPosition.m != null) {
                    i2 = view.getBottom() - pl.M((md2Var2.K2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = md2Var2.M1;
                    if ((b3 != 7 || b3 == 4) && (u87Var = md2Var2.T5) != null && u87Var.D != 5 && MediaController.z().H(md2Var2.T5)) {
                        cw1Var.L8 = md2Var2;
                    }
                    if (!z7) {
                        View view2 = cw1Var.b9;
                        if (view2 instanceof md2) {
                            md2 md2Var4 = (md2) view2;
                            if (md2Var4.getCurrentMessagesGroup() != null && md2Var4.getCurrentMessagesGroup() == p87Var) {
                                z7 = true;
                            }
                        }
                    }
                    if (z7) {
                        md2Var2.getPhotoImage().getClass();
                    }
                    fm1Var = null;
                }
            }
            i = 0;
            i2 = 0;
            b3 = md2Var2.M1;
            if (b3 != 7) {
            }
            cw1Var.L8 = md2Var2;
            if (!z7) {
            }
            if (z7) {
            }
            fm1Var = null;
        } else {
            if (view instanceof fm1) {
                fm1Var = (fm1) view;
                md2Var2 = null;
            } else {
                md2Var2 = null;
                fm1Var = null;
            }
            i = 0;
            p87Var = null;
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
            boolean z9 = (md2Var2 == null || md2Var2.yb.w1 || p87Var == null || !p87Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float U1 = md2Var2.U1(true);
                o87 o87Var = p87Var.m;
                z2 = true;
                float f6 = o87Var.c + U1;
                f = 0.0f;
                canvas.clipRect(o87Var.a + U1 + o87Var.e + pl.M(4.0f), o87Var.b + o87Var.f + pl.M(4.0f), (f6 + o87Var.g) - pl.M(4.0f), (o87Var.d + o87Var.h) - pl.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (md2Var2 != null) {
                td2 td2Var = md2Var2.yb;
                if (td2Var.w1) {
                    canvas.save();
                    canvas.translate(md2Var2.getX(), md2Var2.getY());
                    md2Var2.d1(canvas);
                    canvas.restore();
                    z3 = td2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (md2Var2 == null && md2Var2.l2()) {
                    canvas.save();
                    canvas.translate(md2Var2.getX(), md2Var2.getPaddingTopAnimated() + md2Var2.getY());
                    md2Var2.i1(canvas);
                    canvas.restore();
                } else if (fm1Var != null) {
                    canvas.save();
                    canvas.translate(fm1Var.getX(), fm1Var.getY());
                    fm1Var.L(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (md2Var2 == null) {
            }
            if (fm1Var != null) {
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
        if (md2Var2 != null) {
            md2Var2.S0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (md2Var2 != null) {
            u87 messageObject = md2Var2.getMessageObject();
            m87 currentPosition2 = md2Var2.getCurrentPosition();
            if (!z7) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || md2Var2.getTransitionParams().D0 || md2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & md2Var2.F()) != 0) {
                                this.j3.add(md2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i6 = currentPosition2.l;
                                if ((i6 & 8) != 0) {
                                }
                            }
                            this.k3.add(md2Var2);
                        }
                        if (cw1Var.K8 != null && ((messageObject.h4() || u87.L4(messageObject.k)) && !messageObject.T4() && MediaController.z().H(messageObject))) {
                            ImageReceiver photoImage = md2Var2.getPhotoImage();
                            x = md2Var2.getX() + photoImage.L0;
                            y = (cw1Var.A0.getY() + ((md2Var2.getY() + md2Var2.getPaddingTop()) + photoImage.M0)) - cw1Var.K8.getTop();
                            if (cw1Var.K8.getTranslationX() == x || cw1Var.K8.getTranslationY() != y) {
                                cw1Var.K8.setTranslationX(x);
                                cw1Var.K8.setTranslationY(y);
                                cw1Var.fragmentView.invalidate();
                                cw1Var.K8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.h3.add(md2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && md2Var2.k2()) {
                    this.i3.add(md2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.j3.add(md2Var2);
                if (currentPosition2 != null) {
                }
                this.k3.add(md2Var2);
                if (cw1Var.K8 != null) {
                    ImageReceiver photoImage2 = md2Var2.getPhotoImage();
                    x = md2Var2.getX() + photoImage2.L0;
                    y = (cw1Var.A0.getY() + ((md2Var2.getY() + md2Var2.getPaddingTop()) + photoImage2.M0)) - cw1Var.K8.getTop();
                    if (cw1Var.K8.getTranslationX() == x) {
                    }
                    cw1Var.K8.setTranslationX(x);
                    cw1Var.K8.setTranslationY(y);
                    cw1Var.fragmentView.invalidate();
                    cw1Var.K8.invalidate();
                }
            }
        }
        if (md2Var != null) {
            u87 messageObject2 = md2Var.getMessageObject();
            m87 currentPosition3 = md2Var.getCurrentPosition();
            ImageReceiver avatarImage = md2Var.getAvatarImage();
            if (avatarImage != null && cw1Var.m7() < 1.0f) {
                p87 u7 = cw1Var.u7(messageObject2);
                if (!md2Var.getMessageObject().Z) {
                    cw1Var.A0.getClass();
                    if (RecyclerView.S(view) != -1) {
                        z5 = z2;
                        z6 = (!cw1Var.A0.W1 || (u7 != null && u7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (md2Var.n()) {
                            if (md2Var.Pa) {
                                b2 = ((SparseArray) cw1Var.q9.s).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) cw1Var.q9.s).keyAt(b2);
                                }
                            } else {
                                b2 = cw1Var.A0.U(view).b();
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
                                                md2Var3 = md2Var2;
                                                if (((m87) arrayList.get(i7)).c > currentPosition3.d) {
                                                    break;
                                                }
                                                i3--;
                                                i7++;
                                                md2Var2 = md2Var3;
                                            }
                                        } else {
                                            i3 = (b2 - size) + indexOf;
                                        }
                                        md2Var3 = md2Var2;
                                        if (md2Var.Pa) {
                                            if (cw1Var.A0.L(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.v0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) cw1Var.q9.s).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.v0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = md2Var.getCheckBoxTranslation() + md2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (md2Var3.getLayoutHeight() + md2Var3.getTransitionParams().j0 + ((int) (md2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = cw1Var.A0.getMeasuredHeight() - cw1Var.A0.getPaddingBottom();
                                        boolean z10 = ((!md2Var.n1 || md2Var.o1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!md2Var.M2() || md2Var.getTransitionParams().l2) {
                                            if (md2Var.getTransitionParams().l2) {
                                                float f7 = md2Var.getTransitionParams().L1;
                                                if (!md2Var.M2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) en4.z(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (md2Var.j()) {
                                            if (md2Var.Pa) {
                                                b = ((SparseArray) cw1Var.q9.s).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) cw1Var.q9.s).keyAt(b);
                                                }
                                            } else {
                                                b = cw1Var.A0.U(view).b();
                                            }
                                            if (b >= 0) {
                                                int i8 = paddingTop;
                                                int i9 = b;
                                                md2 md2Var5 = md2Var;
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
                                                            p87Var2 = u7;
                                                            if ((currentPosition3.l & 4) == 0) {
                                                                i9++;
                                                                int i11 = indexOf2 - 1;
                                                                while (i11 >= 0) {
                                                                    int i12 = i11;
                                                                    if (((m87) arrayList2.get(i11)).d < currentPosition3.c) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    i11 = i12 - 1;
                                                                }
                                                            } else {
                                                                i9 = i9 + indexOf2 + 1;
                                                            }
                                                            if (!md2Var5.l()) {
                                                                ?? r02 = (View) ((SparseArray) cw1Var.q9.s).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                top = r02.getTop() + r02.getPaddingTop();
                                                                if (!(r02 instanceof lo5)) {
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = f8;
                                                                    md2Var = md2Var5;
                                                                    break;
                                                                }
                                                                r0 = (lo5) r02;
                                                                checkBoxTranslation2 = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation2 <= 0.0f) {
                                                                    checkBoxTranslation2 = f8;
                                                                }
                                                                if (!r0.j()) {
                                                                    md2Var = r0;
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = checkBoxTranslation2;
                                                                    break;
                                                                }
                                                                md2Var5 = r0;
                                                                f8 = checkBoxTranslation2;
                                                                i8 = top;
                                                                u7 = p87Var2;
                                                            } else {
                                                                pd9 L = cw1Var.A0.L(i9);
                                                                if (L == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = L.a;
                                                                top = r03.getTop() + r03.getPaddingTop();
                                                                if (!(r03 instanceof md2)) {
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = f8;
                                                                    md2Var = md2Var5;
                                                                    break;
                                                                }
                                                                r0 = (lo5) r03;
                                                                checkBoxTranslation2 = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation2 <= 0.0f) {
                                                                    checkBoxTranslation2 = f8;
                                                                }
                                                                if (!r0.j()) {
                                                                    md2Var = r0;
                                                                    paddingTop = top;
                                                                    checkBoxTranslation = checkBoxTranslation2;
                                                                    break;
                                                                }
                                                                md2Var5 = r0;
                                                                f8 = checkBoxTranslation2;
                                                                i8 = top;
                                                                u7 = p87Var2;
                                                            }
                                                        }
                                                    }
                                                    p87Var2 = u7;
                                                    i9++;
                                                    if (!md2Var5.l()) {
                                                    }
                                                }
                                                checkBoxTranslation = f8;
                                                md2Var = md2Var5;
                                                paddingTop = i8;
                                            }
                                        }
                                        if (layoutHeight - pl.M(48.0f) < paddingTop) {
                                            layoutHeight = pl.M(48.0f) + paddingTop;
                                        }
                                        if (!md2Var.n()) {
                                            int bottom = z6 ? view.getBottom() : (int) (md2Var.getDeltaBottom() + md2Var.getY() + md2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (md2Var instanceof md2) {
                                            md2 md2Var6 = md2Var;
                                            if (md2Var6.getCurrentMessagesGroup() != null && md2Var6.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - md2Var6.getTranslationY());
                                            }
                                        }
                                        if (z5) {
                                            avatarImage.M0 = layoutHeight - pl.M(44.0f);
                                        }
                                        if (md2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - cw1Var.m7());
                                        } else {
                                            avatarImage.setAlpha(md2Var.getAlpha() * (1.0f - cw1Var.m7()));
                                            canvas.scale(md2Var.getScaleX(), md2Var.getScaleY(), md2Var.getPivotX() + md2Var.getX(), md2Var.getY() + (md2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z5) {
                                            avatarImage.v0(z2, false);
                                        }
                                        if (cw1Var.m7() <= 0.0f) {
                                            canvas.scale(f5 - cw1Var.m7(), f5 - cw1Var.m7(), avatarImage.w(), avatarImage.x());
                                            f3 = 0.0f;
                                            canvas.translate(cw1Var.m7() * pl.M(24.0f), 0.0f);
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
                                md2Var3 = md2Var2;
                                f4 = 1.0f;
                                i3 = b2 - 1;
                                if (md2Var.Pa) {
                                }
                                checkBoxTranslation = md2Var.getCheckBoxTranslation() + md2Var.getSlidingOffsetX();
                                layoutHeight = (int) (md2Var3.getLayoutHeight() + md2Var3.getTransitionParams().j0 + ((int) (md2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = cw1Var.A0.getMeasuredHeight() - cw1Var.A0.getPaddingBottom();
                                if (md2Var.n1) {
                                }
                                if (md2Var.M2()) {
                                }
                                if (md2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (md2Var.j()) {
                                }
                                if (layoutHeight - pl.M(48.0f) < paddingTop) {
                                }
                                if (!md2Var.n()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (md2Var instanceof md2) {
                                }
                                if (z5) {
                                }
                                if (md2Var.a()) {
                                }
                                if (z5) {
                                }
                                if (cw1Var.m7() <= 0.0f) {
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
                        md2Var3 = md2Var2;
                        f4 = 1.0f;
                        checkBoxTranslation = md2Var.getCheckBoxTranslation() + md2Var.getSlidingOffsetX();
                        layoutHeight = (int) (md2Var3.getLayoutHeight() + md2Var3.getTransitionParams().j0 + ((int) (md2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = cw1Var.A0.getMeasuredHeight() - cw1Var.A0.getPaddingBottom();
                        if (md2Var.n1) {
                        }
                        if (md2Var.M2()) {
                        }
                        if (md2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (md2Var.j()) {
                        }
                        if (layoutHeight - pl.M(48.0f) < paddingTop) {
                        }
                        if (!md2Var.n()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (md2Var instanceof md2) {
                        }
                        if (z5) {
                        }
                        if (md2Var.a()) {
                        }
                        if (z5) {
                        }
                        if (cw1Var.m7() <= 0.0f) {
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
                if (cw1Var.A0.W1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (md2Var.n()) {
                }
                z4 = z3;
                md2Var3 = md2Var2;
                f4 = 1.0f;
                checkBoxTranslation = md2Var.getCheckBoxTranslation() + md2Var.getSlidingOffsetX();
                layoutHeight = (int) (md2Var3.getLayoutHeight() + md2Var3.getTransitionParams().j0 + ((int) (md2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = cw1Var.A0.getMeasuredHeight() - cw1Var.A0.getPaddingBottom();
                if (md2Var.n1) {
                }
                if (md2Var.M2()) {
                }
                if (md2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (md2Var.j()) {
                }
                if (layoutHeight - pl.M(48.0f) < paddingTop) {
                }
                if (!md2Var.n()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (md2Var instanceof md2) {
                }
                if (z5) {
                }
                if (md2Var.a()) {
                }
                if (z5) {
                }
                if (cw1Var.m7() <= 0.0f) {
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
        re2 re2Var;
        int i2;
        float f3;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i5;
        xr1 xr1Var;
        Paint paint;
        Paint paint2;
        float f4;
        float f5;
        float f6;
        qn4 qn4Var;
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
        qn4 qn4Var2;
        float f13;
        int i6;
        Paint paint7;
        super.onDraw(canvas);
        cw1 cw1Var = this.G3;
        View view = cw1Var.x9;
        if (view != null) {
            float slidingOffsetX = view instanceof md2 ? ((md2) view).getSlidingOffsetX() : view instanceof fm1 ? ((fm1) view).getWalletSlidingOffset() : 0.0f;
            if (!cw1Var.y9 && !cw1Var.E9 && this.r3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.p3) / 180.0f) + this.q3;
                this.q3 = f14;
                if (f14 > 1.0f) {
                    this.q3 = 1.0f;
                    f14 = 1.0f;
                }
                this.p3 = currentTimeMillis;
                float interpolation = (1.0f - pl.F.getInterpolation(f14)) * this.r3;
                if (interpolation == 0.0f) {
                    this.r3 = 0.0f;
                }
                View view2 = cw1Var.x9;
                if (view2 instanceof md2) {
                    K1((md2) view2, interpolation);
                }
                cw1Var.Ac(interpolation);
                u87 p7 = cw1Var.p7();
                if (p7 != null && (p7.h4() || u87.L4(p7.k))) {
                    cw1Var.vd(false, false);
                }
                float f15 = this.q3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    cw1Var.Ac(0.0f);
                    cw1Var.x9 = null;
                }
                invalidate();
            }
            if (cw1Var.x9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                Paint b1 = b1("paintChatActionBackground");
                Paint paint8 = wtb.h2;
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
                qn4 qn4Var3 = this.y3;
                float f16 = qn4Var3.a;
                f = 255.0f;
                float f17 = this.t3;
                float f18 = f16 / f17;
                f2 = 2.0f;
                int color = paint10.getColor();
                if (f18 > 1.0f) {
                    this.C3 = true;
                }
                View view3 = cw1Var.x9;
                i = 2;
                float U1 = view3 instanceof md2 ? ((md2) view3).U1(false) : view3 instanceof fm1 ? ((fm1) view3).getWalletSlidingOffset() : 0.0f;
                qn4 qn4Var4 = this.w3;
                float f19 = qn4Var4.a;
                qn4 qn4Var5 = this.A3;
                nva nvaVar = this.B3;
                nva nvaVar2 = this.z3;
                if (f19 == 0.0f) {
                    nvaVar2.d();
                    paint = b1;
                    paint2 = paint8;
                    nvaVar2.m.i = 0.0d;
                    qn4Var3.a = 0.0f;
                    nvaVar.d();
                    nvaVar.m.i = 0.0d;
                    qn4Var5.a = 0.0f;
                    this.C3 = false;
                } else {
                    paint = b1;
                    paint2 = paint8;
                }
                if (((float) nvaVar2.m.i) != f17) {
                    f4 = 1.0f;
                    f5 = yze.a(((-U1) - pl.M(20.0f)) / pl.M(30.0f), 0.0f, 1.0f);
                } else {
                    f4 = 1.0f;
                    f5 = 1.0f;
                }
                if (f5 == f4) {
                    ova ovaVar = nvaVar2.m;
                    f6 = 20.0f;
                    qn4Var = qn4Var5;
                    if (((float) ovaVar.i) != f17) {
                        double d = f17;
                        ovaVar.i = d;
                        nvaVar2.h();
                        nvaVar.m.i = d;
                        nvaVar.h();
                    }
                } else {
                    f6 = 20.0f;
                    qn4Var = qn4Var5;
                }
                float f20 = U1 <= ((float) (-pl.M(f6))) ? f17 : 0.0f;
                nva nvaVar3 = this.x3;
                ova ovaVar2 = nvaVar3.m;
                if (f20 != ((float) ovaVar2.i)) {
                    ovaVar2.i = f20;
                    if (!nvaVar3.f) {
                        nvaVar3.h();
                    }
                }
                float f21 = qn4Var4.a / f17;
                u87 p72 = cw1Var.p7();
                float measuredWidth = (U1 * ((p72 == null || !p72.O3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (cw1Var.x9.getMeasuredHeight() / 2.0f) + cw1Var.x9.getTop();
                if (this.C3) {
                    f8 = f18;
                    f7 = 0.0f;
                } else {
                    f7 = 1.0f - f18;
                    f8 = f21;
                }
                int i7 = wtb.d6;
                stb stbVar2 = this.o2;
                boolean z = mo2.h(wtb.v0(i7, stbVar2)) <= 0.5d;
                if (f21 != 0.0f) {
                    RectF rectF = pl.P;
                    qn4 qn4Var6 = qn4Var;
                    rectF.set((int) ((paint9.getStrokeWidth() / 2.0f) + (measuredWidth - (pl.M(16.0f) * f8))), (int) ((paint9.getStrokeWidth() / 2.0f) + (measuredHeight - (pl.M(16.0f) * f8))), (int) (((pl.M(16.0f) * f8) + measuredWidth) - (paint9.getStrokeWidth() / 2.0f)), (int) (((pl.M(16.0f) * f8) + measuredHeight) - (paint9.getStrokeWidth() / 2.0f)));
                    wtb.q(0.0f, getY() + rectF.top, getMeasuredWidth(), pl.q.y);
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
                        qn4Var2 = qn4Var6;
                        canvas.drawArc(rectF, -90.0f, f22, false, paint9);
                        paint9.setAlpha(alpha);
                        if (cw1Var.Da.h()) {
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
                        qn4Var2 = qn4Var6;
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
                    qn4Var2 = qn4Var;
                }
                RectF rectF2 = pl.P;
                rectF2.set((int) (f10 - (pl.M(16.0f) * f8)), (int) (measuredHeight - (pl.M(16.0f) * f8)), (int) ((pl.M(16.0f) * f8) + f10), (int) ((pl.M(16.0f) * f8) + measuredHeight));
                int measuredWidth2 = getMeasuredWidth();
                Point point = pl.q;
                wtb.q(0.0f, getY() + rectF2.top, measuredWidth2, point.y);
                this.D3.rewind();
                Path.Direction direction = Path.Direction.CW;
                this.D3.addRoundRect(rectF2, pl.M(16.0f) * f8, pl.M(16.0f) * f8, direction);
                int alpha3 = paint5.getAlpha();
                float f23 = f9 * 0.6f * f12;
                int i8 = (int) (alpha3 * f23);
                Paint paint11 = paint5;
                paint11.setAlpha(i8);
                canvas2.drawPath(this.D3, paint11);
                paint11.setAlpha(alpha3);
                if (cw1Var.Da.h()) {
                    int alpha4 = wtb.h2.getAlpha();
                    if (z) {
                        f13 = f7;
                        wtb.h2.setColor(-1);
                    } else {
                        f13 = f7;
                    }
                    wtb.h2.setAlpha((int) (alpha4 * f23));
                    canvas2.drawPath(this.D3, wtb.h2);
                    wtb.h2.setAlpha(alpha4);
                } else {
                    f13 = f7;
                }
                int i9 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
                if (i9 != 0) {
                    i6 = i9;
                    paint7 = paint6;
                    rectF2.set((int) (f10 - (pl.M(16.0f) * f13)), (int) (measuredHeight - (pl.M(16.0f) * f13)), (int) ((pl.M(16.0f) * f13) + f10), (int) ((pl.M(16.0f) * f13) + measuredHeight));
                    this.D3.rewind();
                    this.D3.addRoundRect(rectF2, pl.M(16.0f), pl.M(16.0f), direction);
                    canvas2.save();
                    canvas2.clipPath(this.D3, Region.Op.DIFFERENCE);
                } else {
                    i6 = i9;
                    paint7 = paint6;
                }
                rectF2.set((int) (f10 - (pl.M(16.0f) * f8)), (int) (measuredHeight - (pl.M(16.0f) * f8)), (int) ((pl.M(16.0f) * f8) + f10), (int) ((pl.M(16.0f) * f8) + measuredHeight));
                wtb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                this.D3.rewind();
                this.D3.addRoundRect(rectF2, pl.M(16.0f) * f8, pl.M(16.0f) * f8, direction);
                int alpha5 = paint11.getAlpha();
                float f24 = 0.4f * f9;
                paint11.setAlpha((int) (alpha5 * f24));
                canvas2.drawPath(this.D3, paint11);
                paint11.setAlpha(alpha5);
                if (cw1Var.Da.h()) {
                    int alpha6 = wtb.h2.getAlpha();
                    if (z) {
                        wtb.h2.setColor(-1);
                    }
                    wtb.h2.setAlpha((int) (f24 * alpha6));
                    canvas2.drawPath(this.D3, wtb.h2);
                    wtb.h2.setAlpha(alpha6);
                }
                if (i6 != 0) {
                    canvas2.restore();
                }
                float f25 = qn4Var2.a / f11;
                if (f25 != 0.0f && f25 != 1.0f) {
                    float f26 = f25 + 1.0f;
                    float strokeWidth = paint3.getStrokeWidth();
                    float f27 = (1.0f - f25) * strokeWidth;
                    if (f27 != 0.0f) {
                        rectF2.set((int) ((f10 - (pl.M(16.0f) * f26)) + f27), (int) ((measuredHeight - (pl.M(16.0f) * f26)) + f27), (int) (((pl.M(16.0f) * f26) + f10) - f27), (int) (((pl.M(16.0f) * f26) + measuredHeight) - f27));
                        wtb.q(0.0f, getY() + rectF2.top, getMeasuredWidth(), point.y);
                        int alpha7 = paint3.getAlpha();
                        paint3.setAlpha((int) (alpha7 * f9));
                        paint3.setStrokeWidth(f27);
                        canvas2.drawRoundRect(rectF2, pl.M(16.0f) * f26, pl.M(16.0f) * f26, paint3);
                        paint3.setStrokeWidth(strokeWidth);
                        paint3.setAlpha(alpha7);
                        if (cw1Var.Da.h()) {
                            int alpha8 = paint4.getAlpha();
                            if (z) {
                                paint4.setColor(-1);
                            }
                            paint4.setAlpha((int) (alpha8 * f9));
                            paint4.setStrokeWidth(f27);
                            canvas2.drawRoundRect(rectF2, pl.M(16.0f) * f26, pl.M(16.0f) * f26, paint4);
                            paint4.setStrokeWidth(strokeWidth);
                        }
                    }
                }
                int i10 = (int) (f9 * 255.0f);
                Drawable drawable = stbVar != null ? stbVar.getDrawable("drawableReplyIcon") : null;
                if (drawable == null) {
                    drawable = wtb.P0("drawableReplyIcon");
                }
                drawable.setAlpha(i10);
                drawable.setBounds((int) (f10 - ((drawable.getIntrinsicWidth() / 2) * f8)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f8)), (int) (((drawable.getIntrinsicWidth() / 2) * f8) + f10), (int) (((drawable.getIntrinsicHeight() / 2) * f8) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(es7.d4);
                paint4.setColor(color);
                paint7.setColor(color);
                if (cw1Var.ma != 0.0f || cw1Var.isInPreviewMode() || cw1Var.ob || (i2 = cw1Var.g4) == 3 || i2 == 1) {
                    re2Var = cw1Var.oa;
                    if (re2Var == null) {
                        re2Var.P = 0.0f;
                        re2Var.O = false;
                        return;
                    }
                    return;
                }
                canvas2.save();
                if (cw1Var.ta != 0.0f) {
                    float measuredHeight2 = cw1Var.A0.getMeasuredHeight() - cw1Var.ma;
                    cw1 cw1Var2 = cw1Var.sa;
                    f3 = (measuredHeight2 + (cw1Var2 == null ? 0.0f : cw1Var2.na)) * cw1Var.ta;
                } else {
                    f3 = 0.0f;
                }
                canvas2.translate(0.0f, (getMeasuredHeight() - cw1Var.ab) - f3);
                if (cw1Var.oa == null) {
                    i5 = ((e) cw1Var).currentAccount;
                    re2 re2Var2 = new re2(i5, cw1Var.fragmentView, cw1Var.l6, cw1Var.Ta, cw1Var.Ua, cw1Var.c(), cw1Var.Da);
                    cw1Var.oa = re2Var2;
                    re2Var2.T = cw1Var.ud.e;
                    ArrayList arrayList = cw1Var.Ub;
                    if (arrayList == null || arrayList.isEmpty()) {
                        boolean z2 = cw1Var.x4;
                        re2 re2Var3 = cw1Var.oa;
                        if (z2) {
                            re2Var3.h();
                        } else {
                            re2Var3.f();
                        }
                    } else {
                        cw1Var.oa.g((TLRPC.Chat) cw1Var.Ub.get(0));
                    }
                    re2 re2Var4 = cw1Var.oa;
                    re2Var4.G.I();
                    em emVar = re2Var4.l0;
                    if (emVar != null && (xr1Var = re2Var4.b0) != null) {
                        emVar.b(xr1Var);
                    }
                    es7.f(re2Var4.f0).b(re2Var4, i);
                }
                re2 re2Var5 = cw1Var.oa;
                int measuredWidth3 = getMeasuredWidth() - (cw1Var.e8() ? pl.M(71.0f) : 0);
                ImageReceiver imageReceiver = re2Var5.G;
                TextPaint textPaint = re2Var5.f;
                TextPaint textPaint2 = re2Var5.h;
                boolean z3 = re2Var5.Y;
                if (measuredWidth3 != re2Var5.c || (z3 && (tL_forumTopic = re2Var5.I) != null && re2Var5.J != tL_forumTopic.id)) {
                    re2Var5.d = pl.M(56.0f) / f2;
                    re2Var5.c = measuredWidth3;
                    TLRPC.Chat chat = re2Var5.H;
                    if (chat != null) {
                        M0 = chat.title;
                    } else {
                        TLRPC.TL_forumTopic tL_forumTopic2 = re2Var5.I;
                        if (tL_forumTopic2 != null) {
                            M0 = tL_forumTopic2.title;
                        } else {
                            if (z3) {
                                i3 = 0;
                                M0 = qf6.a0(null, null, 2131743945, ah7.s1(re2Var5.f0).M0(Long.valueOf(-re2Var5.j0)).title);
                            } else {
                                i3 = 0;
                                M0 = qf6.M0(2131743948, null);
                            }
                            int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                            re2Var5.y = measureText;
                            int y = a10.y(60.0f, re2Var5.c, measureText);
                            re2Var5.y = y;
                            re2Var5.s = g6b.c(M0, textPaint, y, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y, 1, true);
                            if (!re2Var5.W) {
                                M02 = qf6.M0(2131743946, null);
                                M03 = qf6.M0(2131746041, null);
                            } else if (z3) {
                                M02 = qf6.M0(2131743944, null);
                                M03 = qf6.M0(2131746040, null);
                            } else {
                                boolean z4 = re2Var5.X;
                                if (z4 && (i4 = re2Var5.a) != re2Var5.g0 && i4 != 0) {
                                    M02 = qf6.M0(2131743950, null);
                                    M03 = qf6.M0(2131746044, null);
                                } else if (z4) {
                                    M02 = qf6.M0(2131743947, null);
                                    M03 = qf6.M0(2131746042, null);
                                } else {
                                    M02 = qf6.M0(2131743949, null);
                                    M03 = qf6.M0(2131746043, null);
                                }
                            }
                            int measureText2 = (int) textPaint2.measureText(M02);
                            re2Var5.E = measureText2;
                            re2Var5.E = a10.y(60.0f, re2Var5.c, measureText2);
                            int i11 = re2Var5.E;
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                            re2Var5.w = new StaticLayout(M02, textPaint2, i11, alignment, 1.0f, 0.0f, false);
                            int measureText3 = (int) textPaint2.measureText(M03);
                            re2Var5.F = measureText3;
                            re2Var5.F = a10.y(60.0f, re2Var5.c, measureText3);
                            re2Var5.x = new StaticLayout(M03, textPaint2, re2Var5.F, alignment, 1.0f, 0.0f, false);
                            imageReceiver.i0((re2Var5.c / f2) - (pl.M(40.0f) / f2), (pl.M(12.0f) + re2Var5.d) - (pl.M(40.0f) / f2), pl.M(40.0f), pl.M(40.0f));
                            imageReceiver.q0((int) (pl.M(40.0f) / f2));
                            re2Var5.d0.d(pl.M(28.0f), pl.M(100.0f));
                            if (z3) {
                                re2Var5.J = re2Var5.I == null ? 0L : r3.id;
                            }
                        }
                    }
                    i3 = 0;
                    int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                    re2Var5.y = measureText4;
                    int y2 = a10.y(60.0f, re2Var5.c, measureText4);
                    re2Var5.y = y2;
                    re2Var5.s = g6b.c(M0, textPaint, y2, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, y2, 1, true);
                    if (!re2Var5.W) {
                    }
                    int measureText22 = (int) textPaint2.measureText(M02);
                    re2Var5.E = measureText22;
                    re2Var5.E = a10.y(60.0f, re2Var5.c, measureText22);
                    int i112 = re2Var5.E;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    re2Var5.w = new StaticLayout(M02, textPaint2, i112, alignment2, 1.0f, 0.0f, false);
                    int measureText32 = (int) textPaint2.measureText(M03);
                    re2Var5.F = measureText32;
                    re2Var5.F = a10.y(60.0f, re2Var5.c, measureText32);
                    re2Var5.x = new StaticLayout(M03, textPaint2, re2Var5.F, alignment2, 1.0f, 0.0f, false);
                    imageReceiver.i0((re2Var5.c / f2) - (pl.M(40.0f) / f2), (pl.M(12.0f) + re2Var5.d) - (pl.M(40.0f) / f2), pl.M(40.0f), pl.M(40.0f));
                    imageReceiver.q0((int) (pl.M(40.0f) / f2));
                    re2Var5.d0.d(pl.M(28.0f), pl.M(100.0f));
                    if (z3) {
                    }
                }
                float min = Math.min(1.0f, cw1Var.ma / pl.M(110.0f));
                canvas2.translate(cw1Var.e8() ? pl.W1(cw1Var.m7(), pl.M(32.0f), pl.M(71.0f)) : 0.0f, -(cw1Var.t7(f7c.c) + cw1Var.U.getInputBubbleHeight() + cw1Var.w.d() + pl.M(10.0f)));
                cw1Var.oa.a(canvas2, cw1Var.A0, min, 1.0f - cw1Var.ta);
                canvas2.restore();
                if (cw1Var.sa != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, r2.A0.getMeasuredWidth(), cw1Var.sa.A0.getMeasuredHeight(), (int) (cw1Var.ta * f), 31);
                    canvas2.translate(0.0f, (getMeasuredHeight() - cw1Var.ma) - f3);
                    cw1Var.sa.A0.draw(canvas2);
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
        if (cw1Var.ma != 0.0f) {
        }
        re2Var = cw1Var.oa;
        if (re2Var == null) {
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
        cw1 cw1Var = this.G3;
        ru1 ru1Var = cw1Var.w9;
        ru1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pl.r(ru1Var.f0);
            ru1Var.z = false;
        }
        if (!this.W1 && ((t69Var = cw1Var.wa) == null || !t69Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) cw1Var).actionBar;
            if (aVar.B() || cw1Var.b8()) {
                return onInterceptTouchEvent;
            }
            J1(motionEvent);
            if (onInterceptTouchEvent || cw1Var.A9) {
                return true;
            }
        }
        return false;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xr1 xr1Var;
        lu1 lu1Var;
        View view;
        u87 messageObject;
        cw1 cw1Var = this.G3;
        if (cw1Var.xb && cw1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            cw1Var.ca = true;
            cw1Var.Qc();
        }
        if (cw1Var.xb && cw1Var.wb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && cw1Var.D0 != null) {
            cw1Var.xb = false;
            cw1Var.C0.G = false;
            u87 u87Var = (u87) cw1Var.G6[0].get(cw1Var.yb);
            int indexOf = u87Var != null ? cw1Var.M6.indexOf(u87Var) : -1;
            if (indexOf >= 0) {
                cw1Var.C0.h1(cw1Var.D0.K + indexOf, Math.max(pl.M(50.0f) + cw1Var.g7(u87Var), pl.M(cw1Var.Bb ? 47.0f : 102.0f)), false);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (cw1Var.yb != 0 && (xr1Var = cw1Var.A0) != null && (lu1Var = cw1Var.D0) != null && !lu1Var.O && !xr1Var.W1) {
            int childCount = xr1Var.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    view = null;
                    break;
                }
                view = cw1Var.A0.getChildAt(i5);
                if ((view instanceof md2) && (messageObject = ((md2) view).getMessageObject()) != null && messageObject.f1() == cw1Var.yb && u87.B0(messageObject.k) == cw1Var.l6) {
                    break;
                } else {
                    i5++;
                }
            }
            int i6 = cw1Var.zb;
            if (view == null) {
                if (i6 != Integer.MIN_VALUE) {
                    cw1Var.Ya();
                }
            } else if (i6 != Integer.MIN_VALUE) {
                int top = view.getTop() - i6;
                if (top != 0) {
                    cw1Var.A0.scrollBy(0, top);
                }
            } else if (cw1Var.A0.getPaddingTop() > 0 && !cw1Var.xb) {
                cw1Var.zb = view.getTop();
            }
        }
        int i7 = this.g3;
        int i8 = i3 - i;
        if (i7 != i8) {
            if (i7 != 0) {
                cw1Var.G7(false);
            }
            this.g3 = i8;
        }
        int measuredHeight = getMeasuredHeight();
        if (this.F3 != measuredHeight) {
            this.E3 = true;
            zr1 zr1Var = cw1Var.B0;
            if (zr1Var != null) {
                zr1Var.g();
            }
            cw1Var.q9.f();
            this.E3 = false;
            this.F3 = measuredHeight;
        }
        cw1Var.j6 = false;
        ru1 ru1Var = cw1Var.w9;
        if (ru1Var != null && ru1Var.w()) {
            cw1Var.w9.v();
        }
        cw1Var.O7();
        cw1Var.g8();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        re2 re2Var;
        cw1 cw1Var = this.G3;
        dn0 dn0Var = cw1Var.ud;
        ru1 ru1Var = cw1Var.w9;
        ru1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pl.r(ru1Var.f0);
            ru1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            cw1Var.Ra = true;
        }
        if (cw1Var.ma != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, cw1Var.ma / pl.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (re2Var = cw1Var.oa) == null || re2Var.S) {
                re2 re2Var2 = cw1Var.oa;
                if (re2Var2 != null && re2Var2.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    re2 re2Var3 = cw1Var.oa;
                    if (currentTimeMillis - re2Var3.V < 500 && re2Var3.N) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        cw1Var.pa = animatorSet;
                        if (cw1Var.oa != null) {
                            dn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(cw1Var.ma, pl.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vr1
                            public final /* synthetic */ xr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                xr1 xr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        cw1 cw1Var2 = xr1Var.G3;
                                        cw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        cw1 cw1Var3 = xr1Var.G3;
                                        cw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        cw1 cw1Var4 = xr1Var.G3;
                                        cw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        cw1 cw1Var5 = xr1Var.G3;
                                        cw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(k63.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(pl.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vr1
                            public final /* synthetic */ xr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                xr1 xr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        cw1 cw1Var2 = xr1Var.G3;
                                        cw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var2.A0.invalidate();
                                        break;
                                    case 1:
                                        cw1 cw1Var3 = xr1Var.G3;
                                        cw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var3.A0.invalidate();
                                        break;
                                    case 2:
                                        cw1 cw1Var4 = xr1Var.G3;
                                        cw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var4.A0.invalidate();
                                        break;
                                    default:
                                        cw1 cw1Var5 = xr1Var.G3;
                                        cw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        cw1Var5.A0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(qc2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(cw1Var.ma, 0.0f);
                cw1Var.pa = ofFloat3;
                if (cw1Var.oa != null) {
                    dn0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vr1
                    public final /* synthetic */ xr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        xr1 xr1Var = this.b;
                        switch (b5) {
                            case 0:
                                cw1 cw1Var2 = xr1Var.G3;
                                cw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var2.A0.invalidate();
                                break;
                            case 1:
                                cw1 cw1Var3 = xr1Var.G3;
                                cw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var3.A0.invalidate();
                                break;
                            case 2:
                                cw1 cw1Var4 = xr1Var.G3;
                                cw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var4.A0.invalidate();
                                break;
                            default:
                                cw1 cw1Var5 = xr1Var.G3;
                                cw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(qc2.V);
                ofFloat3.start();
            } else if (re2Var.L != 1.0f) {
                float f = cw1Var.ma;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, pl.M(8.0f) + f);
                cw1Var.pa = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vr1
                    public final /* synthetic */ xr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        xr1 xr1Var = this.b;
                        switch (b5) {
                            case 0:
                                cw1 cw1Var2 = xr1Var.G3;
                                cw1Var2.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var2.A0.invalidate();
                                break;
                            case 1:
                                cw1 cw1Var3 = xr1Var.G3;
                                cw1Var3.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var3.A0.invalidate();
                                break;
                            case 2:
                                cw1 cw1Var4 = xr1Var.G3;
                                cw1Var4.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var4.A0.invalidate();
                                break;
                            default:
                                cw1 cw1Var5 = xr1Var.G3;
                                cw1Var5.ma = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cw1Var5.A0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                k63 k63Var = k63.f;
                ofFloat4.setInterpolator(k63Var);
                ofFloat4.start();
                final re2 re2Var4 = cw1Var.oa;
                cp1 cp1Var = new cp1(this, (byte) 6);
                AnimatorSet animatorSet2 = re2Var4.K;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    re2Var4.K.cancel();
                }
                re2Var4.Z = cp1Var;
                re2Var4.K = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(re2Var4.L, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        re2 re2Var5 = re2Var4;
                        re2Var5.getClass();
                        switch (b5) {
                            case 0:
                                re2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                re2Var5.U.invalidate();
                                xr1 xr1Var = re2Var5.b0;
                                if (xr1Var != null) {
                                    xr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                re2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xr1 xr1Var2 = re2Var5.b0;
                                if (xr1Var2 != null) {
                                    xr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(re2Var4.M, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pe2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        re2 re2Var5 = re2Var4;
                        re2Var5.getClass();
                        switch (b5) {
                            case 0:
                                re2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                re2Var5.U.invalidate();
                                xr1 xr1Var = re2Var5.b0;
                                if (xr1Var != null) {
                                    xr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                re2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xr1 xr1Var2 = re2Var5.b0;
                                if (xr1Var2 != null) {
                                    xr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                re2Var4.K.addListener(new a91((Object) re2Var4, (byte) 24));
                re2Var4.K.playTogether(ofFloat5, ofFloat6);
                re2Var4.K.setDuration(120L);
                re2Var4.K.setInterpolator(k63Var);
                re2Var4.K.start();
            } else {
                cw1Var.G4();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) cw1Var).actionBar;
            if (aVar.B() || cw1Var.b8()) {
                return onTouchEvent;
            }
            J1(motionEvent);
            if (cw1Var.E9 || cw1Var.A9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // mc9
    public final void r1(View view, float f, float f2, boolean z) {
        p87 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof md2) {
            md2 md2Var = (md2) view;
            u87 messageObject = md2Var.getMessageObject();
            if (messageObject.J3() || messageObject.V2() || (currentMessagesGroup = md2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof md2)) {
                    md2 md2Var2 = (md2) childAt;
                    if (md2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        md2Var2.setPressed(z);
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
            if ((view instanceof md2) && (g4 = ((md2) view).g4()) != null && (o7dVar = g4.g0) != null && g4.h0 && o7dVar.w && !o7dVar.E) {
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
        lw1 lw1Var = this.G3.Jc;
        if (lw1Var.b != 0) {
            int childCount = lw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                lw1Var.a.getChildAt(i).forceLayout();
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
            cw1 cw1Var = this.G3;
            cw1Var.N7();
            cw1Var.P7();
        }
    }
}
