// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vt1 extends pw1 {
    public final g9b A3;
    public final tt4 B3;
    public final g9b C3;
    public final tt4 D3;
    public final g9b E3;
    public boolean F3;
    private Path G3;
    public boolean H3;
    public int I3;
    public final /* synthetic */ yx1 J3;
    public final ora j3;
    public int k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public int q3;
    public int r3;
    public int s3;
    public long t3;
    public float u3;
    public float v3;
    public boolean w3;
    public final float x3;
    public final Paint y3;
    public final tt4 z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt1(yx1 yx1Var, Context context, wx1 wx1Var) {
        super(yx1Var, context, wx1Var);
        this.J3 = yx1Var;
        this.j3 = new ora(yx1Var.Ma);
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList(10);
        this.x3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.y3 = paint;
        tt4 tt4Var = new tt4(0.0f);
        this.z3 = tt4Var;
        g9b g9bVar = new g9b(tt4Var);
        g9bVar.h = 0.0f;
        g9bVar.g = 2000.0f;
        g9bVar.m = ds1.k(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        g9bVar.b(new mz3(this) { // from class: tt1
            public final /* synthetic */ vt1 b;

            {
                this.b = this;
            }

            @Override // mz3
            public final void a(g9b g9bVar2, float f, float f2) {
                byte b3 = b2;
                vt1 vt1Var = this.b;
                switch (b3) {
                    case 0:
                        vt1Var.invalidate();
                        break;
                    case 1:
                        vt1Var.invalidate();
                        break;
                    default:
                        vt1Var.invalidate();
                        break;
                }
            }
        });
        this.A3 = g9bVar;
        tt4 tt4Var2 = new tt4(0.0f);
        this.B3 = tt4Var2;
        g9b g9bVar2 = new g9b(tt4Var2);
        g9bVar2.h = 0.0f;
        g9bVar2.m = ds1.k(0.0f, 400.0f, 0.5f);
        g9bVar2.b(new mz3(this) { // from class: tt1
            public final /* synthetic */ vt1 b;

            {
                this.b = this;
            }

            @Override // mz3
            public final void a(g9b g9bVar22, float f, float f2) {
                byte b3 = b;
                vt1 vt1Var = this.b;
                switch (b3) {
                    case 0:
                        vt1Var.invalidate();
                        break;
                    case 1:
                        vt1Var.invalidate();
                        break;
                    default:
                        vt1Var.invalidate();
                        break;
                }
            }
        });
        this.C3 = g9bVar2;
        tt4 tt4Var3 = new tt4(0.0f);
        this.D3 = tt4Var3;
        g9b g9bVar3 = new g9b(tt4Var3);
        g9bVar3.h = 0.0f;
        g9bVar3.m = ds1.k(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        g9bVar3.b(new mz3(this) { // from class: tt1
            public final /* synthetic */ vt1 b;

            {
                this.b = this;
            }

            @Override // mz3
            public final void a(g9b g9bVar22, float f, float f2) {
                byte b32 = b3;
                vt1 vt1Var = this.b;
                switch (b32) {
                    case 0:
                        vt1Var.invalidate();
                        break;
                    case 1:
                        vt1Var.invalidate();
                        break;
                    default:
                        vt1Var.invalidate();
                        break;
                }
            }
        });
        this.E3 = g9bVar3;
        this.G3 = new Path();
        this.I3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cn.M(2.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x03f6, code lost:
    
        if (r2.d.size() != 1) goto L167;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H1(Canvas canvas, RectF rectF) {
        int i;
        yx1 yx1Var;
        float f;
        int i2;
        int i3;
        int i4;
        ai7 ai7Var;
        int i5;
        boolean z;
        int i6;
        ai7 currentMessagesGroup;
        boolean z2;
        ai7 ai7Var2;
        float f2;
        int i7;
        ai7 ai7Var3;
        vt1 vt1Var = this;
        Canvas canvas2 = canvas;
        int childCount = vt1Var.getChildCount();
        ai7 ai7Var4 = null;
        int i8 = 0;
        while (true) {
            i = 8;
            yx1Var = vt1Var.J3;
            if (i8 >= childCount) {
                f = 2.0f;
                i2 = 2;
                break;
            }
            f = 2.0f;
            View childAt = vt1Var.getChildAt(i8);
            i2 = 2;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !yx1Var.eb(childAt, rectF)) {
                if (childAt instanceof ng2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((ng2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (yx1Var.H0.n && (childAt instanceof dt0)) {
                    float measuredHeight = ((((vt1Var.getMeasuredHeight() - yx1Var.X9) - yx1Var.jb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + yx1Var.X9;
                    if (!((dt0) childAt).M && !yx1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight) {
                            childAt.setTranslationY(measuredHeight - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof pwc) {
                    float measuredHeight2 = ((((vt1Var.getMeasuredHeight() - yx1Var.X9) - yx1Var.jb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + yx1Var.X9;
                    if (!((pwc) childAt).T && !yx1Var.E0.Z1) {
                        if (childAt.getTop() > measuredHeight2) {
                            childAt.setTranslationY(measuredHeight2 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof eg2) {
                    eg2 eg2Var = (eg2) childAt;
                    ai7 currentMessagesGroup2 = eg2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != ai7Var4) {
                        xh7 currentPosition = eg2Var.getCurrentPosition();
                        xg7 backgroundDrawable = eg2Var.getBackgroundDrawable();
                        z2 = true;
                        if ((backgroundDrawable.f || eg2Var.K2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            boolean z3 = eg2Var.D6;
                            h8c h8cVar = vt1Var.r2;
                            ora oraVar = vt1Var.j3;
                            if (z3 || eg2Var.E6) {
                                ai7Var2 = currentMessagesGroup2;
                                if (currentPosition == null) {
                                    Paint c = h8cVar != null ? h8cVar.c("paintChatMessageBackgroundSelected") : null;
                                    if (c == null) {
                                        c = l8c.W0("paintChatMessageBackgroundSelected");
                                    }
                                    wx1 wx1Var = yx1Var.Ma;
                                    boolean z4 = ((wx1Var != null && wx1Var.j) || c == null || yxa.B0) ? false : true;
                                    if (z4) {
                                        f2 = 0.0f;
                                        oraVar.c(vt1Var.getMeasuredWidth(), yx1Var.q1.getBackgroundSizeY(), 0.0f, yx1Var.r7(eg2Var.getTranslationY()));
                                    } else {
                                        c = l8c.Y1;
                                        c.setColor(yxa.B0 ? l8c.q1(0.83f, l8c.u0(l8c.sd, wx1Var)) : l8c.u0(l8c.sd, h8cVar));
                                        f2 = 0.0f;
                                    }
                                    Paint paint = c;
                                    canvas2.save();
                                    canvas2.translate(f2, eg2Var.getTranslationY());
                                    if (z4) {
                                        RectF rectF2 = cn.P;
                                        rectF2.set(f2, eg2Var.getTop(), vt1Var.getMeasuredWidth(), eg2Var.getBottom());
                                        canvas2.drawRect(rectF2, oraVar.b(eg2Var.getAlpha() * eg2Var.getHighlightAlpha(), 3));
                                    } else {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (eg2Var.getAlpha() * eg2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, eg2Var.getTop() - eg2Var.getCompactMessageSpacing(), vt1Var.getMeasuredWidth(), eg2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                    }
                                    canvas2.restore();
                                }
                            } else {
                                int y = (int) eg2Var.getY();
                                canvas2.save();
                                if (currentPosition == null) {
                                    y -= eg2Var.getCompactMessageSpacing();
                                    i7 = eg2Var.getCompactMessageSpacing() + eg2Var.getMeasuredHeight();
                                    ai7Var2 = currentMessagesGroup2;
                                } else {
                                    int measuredHeight3 = eg2Var.getMeasuredHeight() + y;
                                    long j = 0;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    int i9 = 0;
                                    while (i9 < childCount) {
                                        View childAt2 = vt1Var.getChildAt(i9);
                                        int i10 = i9;
                                        if (childAt2 instanceof eg2) {
                                            eg2 eg2Var2 = (eg2) childAt2;
                                            if (eg2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                xg7 backgroundDrawable2 = eg2Var2.getBackgroundDrawable();
                                                ai7Var3 = currentMessagesGroup2;
                                                int min = Math.min(y, (int) eg2Var2.getY());
                                                int max = Math.max(measuredHeight3, eg2Var2.getMeasuredHeight() + ((int) eg2Var2.getY()));
                                                y = min;
                                                long j2 = backgroundDrawable2.l;
                                                if (j2 > j) {
                                                    float x = eg2Var2.getX() + backgroundDrawable2.h;
                                                    f4 = eg2Var2.getY() + backgroundDrawable2.i;
                                                    f3 = x;
                                                    j = j2;
                                                }
                                                measuredHeight3 = max;
                                                i9 = i10 + 1;
                                                currentMessagesGroup2 = ai7Var3;
                                            }
                                        }
                                        ai7Var3 = currentMessagesGroup2;
                                        i9 = i10 + 1;
                                        currentMessagesGroup2 = ai7Var3;
                                    }
                                    ai7Var2 = currentMessagesGroup2;
                                    backgroundDrawable.j = f3;
                                    backgroundDrawable.k = f4 - y;
                                    i7 = measuredHeight3 - y;
                                }
                                int i11 = y + i7;
                                canvas2.clipRect(0, y, vt1Var.getMeasuredWidth(), i11);
                                Paint c2 = h8cVar != null ? h8cVar.c("paintChatMessageBackgroundSelected") : null;
                                if (c2 == null) {
                                    c2 = l8c.W0("paintChatMessageBackgroundSelected");
                                }
                                wx1 wx1Var2 = yx1Var.Ma;
                                if (wx1Var2 == null || wx1Var2.j || c2 == null || yxa.B0) {
                                    backgroundDrawable.b = null;
                                    backgroundDrawable.a.setColor(yxa.B0 ? l8c.q1(0.83f, l8c.u0(l8c.sd, wx1Var2)) : l8c.u0(l8c.sd, h8cVar));
                                } else {
                                    oraVar.c(vt1Var.getMeasuredWidth(), yx1Var.q1.getBackgroundSizeY(), 0.0f, yx1Var.r7(0.0f));
                                    backgroundDrawable.b = oraVar.b(1.0f, 3);
                                }
                                backgroundDrawable.setBounds(0, y, vt1Var.getMeasuredWidth(), i11);
                                backgroundDrawable.draw(canvas2);
                                canvas2.restore();
                            }
                        } else {
                            ai7Var2 = currentMessagesGroup2;
                        }
                        ai7Var4 = ai7Var2;
                    } else {
                        ai7Var2 = currentMessagesGroup2;
                        z2 = true;
                    }
                    if (yx1Var.h9 != eg2Var && ai7Var2 == null && eg2Var.M0()) {
                        canvas2.save();
                        canvas2.translate(eg2Var.getX(), eg2Var.getY() + eg2Var.getPaddingTop());
                        if (eg2Var.getScaleX() != 1.0f) {
                            canvas2.scale(eg2Var.getScaleX(), eg2Var.getScaleY(), eg2Var.getPivotX(), eg2Var.getHeight() >> 1);
                        }
                        eg2Var.N0(canvas2, z2, false);
                        canvas2.restore();
                    }
                } else if (childAt instanceof fo1) {
                    fo1 fo1Var = (fo1) childAt;
                    if (fo1Var.T()) {
                        canvas2.save();
                        canvas2.translate(fo1Var.getX(), fo1Var.getY() + fo1Var.getPaddingTop());
                        canvas2.scale(fo1Var.getScaleX(), fo1Var.getScaleY(), fo1Var.getMeasuredWidth() / 2.0f, fo1Var.getMeasuredHeight() / 2.0f);
                        canvas2.translate(yx1Var.u7() / 2.0f, 0.0f);
                        fo1Var.D(canvas2, true);
                        fo1Var.J(canvas2, true);
                        canvas2.restore();
                    }
                }
            }
            i8++;
        }
        View view = yx1Var.h9;
        ai7 currentMessagesGroup3 = view instanceof eg2 ? ((eg2) view).getCurrentMessagesGroup() : null;
        int i12 = 0;
        while (i12 < 3) {
            ArrayList arrayList = vt1Var.p3;
            arrayList.clear();
            if (i12 != i2 || yx1Var.E0.Z1) {
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt3 = yx1Var.E0.getChildAt(i13);
                    if (childAt3 instanceof eg2) {
                        eg2 eg2Var3 = (eg2) childAt3;
                        if (childAt3.getY() <= yx1Var.E0.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && eg2Var3.getVisibility() != i && (currentMessagesGroup = eg2Var3.getCurrentMessagesGroup()) != null) {
                            zh7 zh7Var = currentMessagesGroup.m;
                            int i14 = i12 == 0 ? 1 : 1;
                            if ((i12 != i14 || zh7Var.i) && ((i12 != 0 || !eg2Var3.getMessageObject().Z) && (i12 != 1 || eg2Var3.getMessageObject().Z))) {
                                boolean z5 = eg2Var3.Ya;
                                if (i12 != 2 ? !z5 : z5) {
                                    if (!arrayList.contains(currentMessagesGroup)) {
                                        zh7Var.a = 0;
                                        zh7Var.b = 0;
                                        zh7Var.c = 0;
                                        zh7Var.d = 0;
                                        zh7Var.l = false;
                                        zh7Var.k = false;
                                        zh7Var.m = eg2Var3;
                                        arrayList.add(currentMessagesGroup);
                                    }
                                    zh7Var.k = eg2Var3.V2();
                                    zh7Var.l = eg2Var3.U2();
                                    int backgroundDrawableLeft = eg2Var3.getBackgroundDrawableLeft() + eg2Var3.getLeft();
                                    int backgroundDrawableRight = eg2Var3.getBackgroundDrawableRight() + eg2Var3.getLeft();
                                    int backgroundDrawableTop = eg2Var3.getBackgroundDrawableTop() + eg2Var3.getPaddingTop() + eg2Var3.getTop();
                                    int backgroundDrawableBottom = eg2Var3.getBackgroundDrawableBottom() + eg2Var3.getPaddingTop() + eg2Var3.getTop();
                                    i6 = i;
                                    if ((eg2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= cn.M(10.0f);
                                    }
                                    int i15 = backgroundDrawableTop;
                                    if ((eg2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = cn.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    int i16 = backgroundDrawableBottom;
                                    if (eg2Var3.Ya) {
                                        zh7Var.m = eg2Var3;
                                    }
                                    int i17 = zh7Var.b;
                                    if (i17 == 0 || i15 < i17) {
                                        zh7Var.b = i15;
                                    }
                                    int i18 = zh7Var.d;
                                    if (i18 == 0 || i16 > i18) {
                                        zh7Var.d = i16;
                                    }
                                    int i19 = zh7Var.a;
                                    if (i19 == 0 || backgroundDrawableLeft < i19) {
                                        zh7Var.a = backgroundDrawableLeft;
                                    }
                                    int i20 = zh7Var.c;
                                    if (i20 == 0 || backgroundDrawableRight > i20) {
                                        zh7Var.c = backgroundDrawableRight;
                                    }
                                    i13++;
                                    i = i6;
                                }
                            }
                        }
                    }
                    i6 = i;
                    i13++;
                    i = i6;
                }
                i3 = i;
                int i21 = 0;
                while (i21 < arrayList.size()) {
                    ai7 ai7Var5 = (ai7) arrayList.get(i21);
                    zh7 zh7Var2 = ai7Var5.m;
                    ArrayList arrayList2 = ai7Var5.d;
                    float X1 = zh7Var2.m.X1(true);
                    float f5 = zh7Var2.a + X1 + zh7Var2.e;
                    float f6 = zh7Var2.b + zh7Var2.f;
                    float f7 = zh7Var2.g + zh7Var2.c + X1;
                    float f8 = zh7Var2.d + zh7Var2.h;
                    if (!zh7Var2.j) {
                        f6 += zh7Var2.m.getTranslationY();
                        f8 += zh7Var2.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > cn.M(20.0f) + yx1Var.E0.getMeasuredHeight()) {
                        f8 = cn.M(20.0f) + yx1Var.E0.getMeasuredHeight();
                    }
                    boolean z6 = (zh7Var2.m.getScaleX() == 1.0f && zh7Var2.m.getScaleY() == 1.0f) ? false : true;
                    if (z6) {
                        canvas2.save();
                        i4 = i21;
                        ai7Var = ai7Var5;
                        float f10 = f;
                        i5 = i12;
                        canvas2.scale(zh7Var2.m.getScaleX(), zh7Var2.m.getScaleY(), ds1.x(f7, f5, f10, f5), ds1.x(f8, f9, f10, f9));
                    } else {
                        i4 = i21;
                        ai7Var = ai7Var5;
                        i5 = i12;
                    }
                    int size = arrayList2.size();
                    int i22 = 0;
                    while (true) {
                        if (i22 >= size) {
                            z = true;
                            break;
                        }
                        fi7 fi7Var = (fi7) arrayList2.get(i22);
                        int i23 = i22;
                        if (yx1Var.s6[fi7.E0(fi7Var.k) == yx1Var.p6 ? (char) 0 : (char) 1].indexOfKey(fi7Var.i1()) < 0) {
                            z = false;
                            break;
                        }
                        i22 = i23 + 1;
                    }
                    float f11 = f8;
                    yx1 yx1Var2 = yx1Var;
                    ai7 ai7Var6 = ai7Var;
                    zh7Var2.m.L0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, zh7Var2.k, zh7Var2.l, z, 0);
                    if (ai7Var6 != currentMessagesGroup3) {
                        zh7Var2.m = null;
                    }
                    zh7Var2.o = ai7Var6.c;
                    if (z6) {
                        canvas.restore();
                        for (int i24 = 0; i24 < childCount; i24++) {
                            View childAt4 = yx1Var2.E0.getChildAt(i24);
                            if (childAt4 instanceof eg2) {
                                eg2 eg2Var4 = (eg2) childAt4;
                                if (eg2Var4.getCurrentMessagesGroup() == ai7Var6) {
                                    int left = eg2Var4.getLeft();
                                    int top = eg2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    canvas2 = canvas;
                    i21 = i4 + 1;
                    yx1Var = yx1Var2;
                    i12 = i5;
                    f = 2.0f;
                }
            } else {
                i3 = i;
            }
            i12++;
            vt1Var = this;
            canvas2 = canvas;
            yx1Var = yx1Var;
            f = f;
            i2 = 2;
            i = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(Canvas canvas, RectF rectF) {
        float f;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.l3;
        int size = arrayList3.size();
        yx1 yx1Var = this.J3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                eg2 eg2Var = (eg2) arrayList3.get(i);
                if (!yx1Var.eb(eg2Var, rectF)) {
                    canvas.save();
                    canvas.translate(eg2Var.X1(false) + eg2Var.getLeft(), eg2Var.getY() + eg2Var.getPaddingTop());
                    eg2Var.B1(eg2Var.a() ? eg2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.m3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                eg2 eg2Var2 = (eg2) arrayList4.get(i2);
                if (!yx1Var.eb(eg2Var2, rectF)) {
                    float X1 = eg2Var2.X1(false) + eg2Var2.getLeft();
                    float y = eg2Var2.getY() + eg2Var2.getPaddingTop();
                    float alpha = eg2Var2.a() ? eg2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(X1, y);
                    eg2Var2.setInvalidatesParent(true);
                    eg2Var2.i1(canvas, alpha);
                    eg2Var2.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.n3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            int i3 = 0;
            while (i3 < size3) {
                eg2 eg2Var3 = (eg2) arrayList5.get(i3);
                if (yx1Var.eb(eg2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (eg2Var3.getCurrentPosition() == null || (eg2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = eg2Var3.a() ? eg2Var3.getAlpha() : 1.0f;
                    float X12 = eg2Var3.X1(z2) + eg2Var3.getLeft();
                    float y2 = eg2Var3.getY() + eg2Var3.getPaddingTop();
                    canvas.save();
                    ai7 currentMessagesGroup = eg2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        zh7 zh7Var = currentMessagesGroup.m;
                        if (zh7Var.j) {
                            float X13 = eg2Var3.X1(z);
                            float f2 = zh7Var.a + X13 + zh7Var.e;
                            arrayList2 = arrayList5;
                            float f3 = zh7Var.b + zh7Var.f;
                            float f4 = zh7Var.c + X13 + zh7Var.g;
                            float f5 = zh7Var.d + zh7Var.h;
                            if (!zh7Var.j) {
                                f3 += eg2Var3.getTranslationY();
                                f5 += eg2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + cn.M(8.0f), f3 + cn.M(8.0f), f4 - cn.M(8.0f), f5 - cn.M(8.0f));
                            if (eg2Var3.getTransitionParams().w0) {
                                canvas.translate(X12, y2);
                                eg2Var3.setInvalidatesParent(true);
                                eg2Var3.R0(alpha2, canvas, z3);
                                eg2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (eg2Var3.getTransitionParams().w0) {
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
        ArrayList arrayList6 = this.o3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            int i4 = 0;
            while (i4 < size4) {
                eg2 eg2Var4 = (eg2) arrayList6.get(i4);
                if (yx1Var.eb(eg2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = eg2Var4.getCurrentPosition() != null && (eg2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = eg2Var4.a() ? eg2Var4.getAlpha() : 1.0f;
                    float X14 = eg2Var4.X1(false) + eg2Var4.getLeft();
                    float y3 = eg2Var4.getY() + eg2Var4.getPaddingTop();
                    canvas.save();
                    ai7 currentMessagesGroup2 = eg2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        zh7 zh7Var2 = currentMessagesGroup2.m;
                        if (zh7Var2.j) {
                            float X15 = eg2Var4.X1(true);
                            float f6 = zh7Var2.a + X15 + zh7Var2.e;
                            float f7 = zh7Var2.b + zh7Var2.f;
                            float f8 = zh7Var2.c + X15 + zh7Var2.g;
                            arrayList = arrayList6;
                            float f9 = zh7Var2.d + zh7Var2.h;
                            if (!zh7Var2.j) {
                                f7 += eg2Var4.getTranslationY();
                                f9 += eg2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + cn.M(f), f7 + cn.M(f), f8 - cn.M(f), f9 - cn.M(f));
                            if (!z4 && eg2Var4.getTransitionParams().w0) {
                                canvas.translate(X14, y3);
                                eg2Var4.setInvalidatesParent(true);
                                eg2Var4.r1(canvas, alpha3, null);
                                eg2Var4.W0(canvas, alpha3);
                                eg2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(X14, y3);
                        eg2Var4.setInvalidatesParent(true);
                        eg2Var4.r1(canvas, alpha3, null);
                        eg2Var4.W0(canvas, alpha3);
                        eg2Var4.setInvalidatesParent(false);
                    }
                    canvas.restore();
                }
                i4++;
                arrayList6 = arrayList;
            }
            arrayList6.clear();
        }
    }

    public final void J1(boolean z) {
        float f;
        VelocityTracker velocityTracker;
        yx1 yx1Var = this.J3;
        if (!z || (velocityTracker = yx1Var.J9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = yx1Var.J9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = yx1Var.J9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            yx1Var.J9 = null;
        }
        yx1Var.G9 = false;
        yx1Var.G0.R = true;
        jlc jlcVar = yx1Var.r0;
        if (jlcVar != null) {
            jlcVar.settle(f);
        }
    }

    public final void K1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        ai7 a7;
        fi7 fi7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        yx1 yx1Var = this.J3;
        if (motionEvent != null) {
            yx1Var.V4 = true;
        }
        if (yx1Var.r8() && yx1Var.D9 == null) {
            if (motionEvent == null) {
                if (yx1Var.G9) {
                    J1(false);
                }
                yx1Var.F9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) yx1Var).inPreviewMode;
                    boolean z3 = (z2 || yx1Var.G7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    yx1Var.F9 = z3;
                    if (z3) {
                        yx1Var.G9 = false;
                        yx1Var.H9 = motionEvent.getX();
                        yx1Var.I9 = motionEvent.getY();
                        VelocityTracker velocityTracker = yx1Var.J9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        yx1Var.J9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    yx1Var.G9 = false;
                } else if (yx1Var.F9 || yx1Var.G9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (yx1Var.G9) {
                                VelocityTracker velocityTracker2 = yx1Var.J9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                J1(actionMasked == 1);
                            }
                            yx1Var.F9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = yx1Var.J9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - yx1Var.H9;
                    float abs = Math.abs(motionEvent.getY() - yx1Var.I9);
                    if (!yx1Var.F9 || yx1Var.G9 || getScrollState() != 0 || x > (-cn.d1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || yx1Var.J6() == null) {
                        if (yx1Var.G9) {
                            yx1Var.r0.setProgress((-(motionEvent.getX() - yx1Var.H9)) / yx1Var.r0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    yx1Var.G0.R = false;
                    yx1Var.F9 = false;
                    yx1Var.G9 = true;
                    yx1Var.H9 = motionEvent.getX();
                    jlc jlcVar = yx1Var.r0;
                    ValueAnimator valueAnimator = jlcVar.N;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        jlcVar.N = null;
                    }
                    cn.x1(yx1Var.q1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !yx1Var.K9 && !yx1Var.E9 && yx1Var.D9 == null) {
            z = ((e) yx1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof eg2)) {
                    if (!(pressedChildView instanceof sk2)) {
                        return;
                    }
                    sk2 sk2Var = (sk2) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!sk2Var.k0()) {
                        return;
                    }
                    mcd mcdVar = sk2Var.H0;
                    float f = (x2 - sk2Var.C0) - (sk2Var.M / 2.0f);
                    float paddingTop = (y - sk2Var.D0) - sk2Var.getPaddingTop();
                    lcd lcdVar = mcdVar.m;
                    if (lcdVar != null && lcdVar.n && mcdVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (yx1Var.D9 != null) {
                    yx1Var.Mc(0.0f);
                }
                yx1Var.D9 = pressedChildView;
                fi7 a = rke.a(pressedChildView);
                boolean U4 = yx1Var.U4(a);
                int i = yx1Var.k4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || yx1Var.w4 != yx1Var.getUserConfig().e())) || (((arrayList = yx1Var.t4) != null && arrayList.contains(a)) || ((yx1Var.g7(a) == 1 && (fi7.E0(a.k) == yx1Var.h7 || a.A5())) || ((yx1Var.h == null && a.i1() < 0) || (((chat2 = yx1Var.e) != null && hh2.c0(chat2) && !U4) || yx1Var.G7() || (fi7.o3(a.k) && a.Z3())))))) {
                    yx1Var.Mc(0.0f);
                    yx1Var.D9 = null;
                    return;
                } else {
                    this.s3 = motionEvent.getPointerId(0);
                    yx1Var.E9 = true;
                    this.q3 = (int) motionEvent.getX();
                    this.r3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (yx1Var.D9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.s3) {
            int max = Math.max(cn.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.q3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.r3);
            if (getScrollState() == 0 && yx1Var.E9 && !yx1Var.K9 && max <= (-cn.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                yx1Var.D9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                yx1Var.G0.R = false;
                yx1Var.E9 = false;
                yx1Var.K9 = true;
                this.q3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (yx1Var.K9) {
                if (Math.abs(max) < cn.M(50.0f)) {
                    this.w3 = false;
                } else if (!this.w3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.w3 = true;
                }
                float f2 = max;
                yx1Var.Mc(f2);
                fi7 a2 = rke.a(yx1Var.D9);
                if (a2 != null && (a2.s4() || fi7.X4(a2.k))) {
                    yx1Var.Jd(false, false);
                }
                View view = yx1Var.D9;
                if (view instanceof eg2) {
                    L1((eg2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (yx1Var.D9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.s3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = yx1Var.D9;
                if (Math.abs(view2 instanceof eg2 ? ((eg2) view2).X1(false) : view2 instanceof sk2 ? ((sk2) view2).getWalletSlidingOffset() : 0.0f) >= cn.M(50.0f)) {
                    fi7 a3 = rke.a(yx1Var.D9);
                    boolean U42 = yx1Var.U4(a3);
                    pu1 pu1Var = yx1Var.h1;
                    if ((pu1Var == null || pu1Var.getVisibility() != 0 || ((yx1Var.b1 && U42) || a3.Y1)) && ((chat = yx1Var.e) == null || ((!hh2.r0(chat) || yx1Var.q8()) && ((!hh2.T(yx1Var.e) || hh2.w(5, yx1Var.e) || yx1Var.e.megagroup) && hh2.n(yx1Var.e))))) {
                        yx1Var.oc(rke.a(yx1Var.D9));
                    } else {
                        if (a3.g1() != 0 && (a7 = yx1Var.a7(a3.g1())) != null && (fi7Var = a7.h) != null) {
                            a3 = fi7Var;
                        }
                        yx1Var.J5 = a3;
                        Bundle k = rl4.k(3, "onlySelect", "dialogsType", true);
                        k.putBoolean("quote", true);
                        k.putBoolean("reply_to", true);
                        yx1Var.db(k, a3);
                        k.putInt("messagesCount", 1);
                        k.putBoolean("canSelectTopics", true);
                        gq3 gq3Var = new gq3(k);
                        gq3Var.H2 = yx1Var;
                        yx1Var.presentFragment(gq3Var);
                    }
                }
            }
            View view3 = yx1Var.D9;
            float slidingOffsetX = view3 instanceof eg2 ? ((eg2) view3).getSlidingOffsetX() : view3 instanceof sk2 ? ((sk2) view3).getWalletSlidingOffset() : 0.0f;
            this.v3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                yx1Var.D9 = null;
            }
            this.t3 = System.currentTimeMillis();
            this.u3 = 0.0f;
            invalidate();
            yx1Var.E9 = false;
            yx1Var.K9 = false;
            yx1Var.G0.R = true;
        }
    }

    public final void L1(eg2 eg2Var, float f) {
        ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != eg2Var && (childAt instanceof eg2)) {
                eg2 eg2Var2 = (eg2) childAt;
                if (eg2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    eg2Var2.setSlidingOffset(f);
                    eg2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // uo9
    public final boolean M0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.J3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yx1 yx1Var = this.J3;
        yx1Var.Q8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (yx1Var.va != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-yx1Var.va) - (yx1Var.Ca != 0.0f ? (yx1Var.E0.getMeasuredHeight() - yx1Var.va) * yx1Var.Ca : 0.0f);
            yx1Var.hb = measuredHeight;
            canvas.translate(0.0f, measuredHeight);
            H1(canvas, null);
            super.dispatchDraw(canvas);
            I1(canvas, null);
            canvas.restoreToCount(save);
        } else {
            H1(canvas, null);
            super.dispatchDraw(canvas);
            I1(canvas, null);
        }
        canvas.restore();
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002b, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r1.j7) <= 200) goto L8;
     */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(android.graphics.Canvas r43) {
        /*
            Method dump skipped, instructions count: 1674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vt1.draw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0287, code lost:
    
        if ((r4 & 1) != 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0239, code lost:
    
        if (r8.c != 0) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x022c, code lost:
    
        if (r9.getTransitionParams().x0 != false) goto L132;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0195  */
    /* JADX WARN: Type inference failed for: r0v44, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v45, types: [ax5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [ax5] */
    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eg2 eg2Var;
        boolean z;
        int i;
        eg2 eg2Var2;
        fo1 fo1Var;
        int i2;
        ai7 ai7Var;
        boolean z2;
        float f;
        boolean z3;
        float f2;
        boolean z4;
        float f3;
        boolean z5;
        boolean z6;
        int paddingTop;
        boolean z7;
        float f4;
        float checkBoxTranslation;
        int layoutHeight;
        float f5;
        int b;
        ai7 ai7Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        int i4;
        byte b3;
        fi7 fi7Var;
        yx1 yx1Var = this.J3;
        if (yx1Var.n8()) {
            invalidate();
        }
        boolean z8 = view == yx1Var.h9;
        if (view instanceof eg2) {
            eg2Var = (eg2) view;
            z = eg2Var.Hb.x0;
        } else {
            eg2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof eg2) {
            eg2Var2 = (eg2) view;
            if (yx1Var.J6.contains(eg2Var2)) {
                z8 = true;
            }
            xh7 currentPosition = eg2Var2.getCurrentPosition();
            ai7Var = eg2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i5 = currentPosition.e;
                int i6 = currentPosition.i;
                if (i5 != i6 && i6 == 1000 && currentPosition.m == null && ai7Var.b) {
                    i = eg2Var2.getBackgroundDrawableLeft();
                    i4 = 0;
                    b3 = eg2Var2.P1;
                    if (b3 != 7) {
                    }
                    yx1Var.Q8 = eg2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    i2 = i4;
                    fo1Var = null;
                } else if (currentPosition.m != null) {
                    i4 = view.getBottom() - cn.M((eg2Var2.U2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = eg2Var2.P1;
                    if ((b3 != 7 || b3 == 4) && (fi7Var = eg2Var2.W5) != null && fi7Var.D != 5 && MediaController.x().H(eg2Var2.W5)) {
                        yx1Var.Q8 = eg2Var2;
                    }
                    if (!z8) {
                        View view2 = yx1Var.h9;
                        if (view2 instanceof eg2) {
                            eg2 eg2Var3 = (eg2) view2;
                            if (eg2Var3.getCurrentMessagesGroup() != null && eg2Var3.getCurrentMessagesGroup() == ai7Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        eg2Var2.getPhotoImage().getClass();
                    }
                    i2 = i4;
                    fo1Var = null;
                }
            }
            i = 0;
            i4 = 0;
            b3 = eg2Var2.P1;
            if (b3 != 7) {
            }
            yx1Var.Q8 = eg2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            i2 = i4;
            fo1Var = null;
        } else {
            if (view instanceof fo1) {
                fo1Var = (fo1) view;
                i = 0;
                eg2Var2 = null;
            } else {
                i = 0;
                eg2Var2 = null;
                fo1Var = null;
            }
            i2 = 0;
            ai7Var = null;
        }
        if (i != 0) {
            canvas.save();
        } else if (i2 != 0) {
            canvas.save();
        }
        if (z8) {
            z8 = false;
        }
        if (z8) {
            z2 = true;
            f = 0.0f;
            z3 = false;
        } else {
            boolean z9 = (eg2Var2 == null || eg2Var2.Hb.y1 || ai7Var == null || !ai7Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float X1 = eg2Var2.X1(true);
                zh7 zh7Var = ai7Var.m;
                z2 = true;
                float f6 = zh7Var.c + X1;
                f = 0.0f;
                canvas.clipRect(zh7Var.a + X1 + zh7Var.e + cn.M(4.0f), zh7Var.b + zh7Var.f + cn.M(4.0f), (f6 + zh7Var.g) - cn.M(4.0f), (zh7Var.d + zh7Var.h) - cn.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (eg2Var2 != null) {
                lg2 lg2Var = eg2Var2.Hb;
                if (lg2Var.y1) {
                    canvas.save();
                    canvas.translate(eg2Var2.getX(), eg2Var2.getY());
                    eg2Var2.e1(canvas);
                    canvas.restore();
                    z3 = lg2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (eg2Var2 == null && eg2Var2.s2()) {
                    canvas.save();
                    canvas.translate(eg2Var2.getX(), eg2Var2.getPaddingTopAnimated() + eg2Var2.getY());
                    eg2Var2.j1(canvas);
                    canvas.restore();
                } else if (fo1Var != null) {
                    canvas.save();
                    canvas.translate(fo1Var.getX(), fo1Var.getY());
                    fo1Var.I(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (eg2Var2 == null) {
            }
            if (fo1Var != null) {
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
        if (eg2Var2 != null) {
            eg2Var2.T0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (eg2Var2 != null) {
            fi7 messageObject = eg2Var2.getMessageObject();
            xh7 currentPosition2 = eg2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || eg2Var2.getTransitionParams().D0 || eg2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & eg2Var2.z()) != 0) {
                                this.n3.add(eg2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i7 = currentPosition2.l;
                                if ((i7 & 8) != 0) {
                                }
                            }
                            this.o3.add(eg2Var2);
                        }
                        if (yx1Var.P8 != null && ((messageObject.s4() || fi7.X4(messageObject.k)) && !messageObject.f5() && MediaController.x().H(messageObject))) {
                            ImageReceiver photoImage = eg2Var2.getPhotoImage();
                            x = eg2Var2.getX() + photoImage.O0;
                            y = (yx1Var.E0.getY() + ((eg2Var2.getY() + eg2Var2.getPaddingTop()) + photoImage.P0)) - yx1Var.P8.getTop();
                            if (yx1Var.P8.getTranslationX() == x || yx1Var.P8.getTranslationY() != y) {
                                yx1Var.P8.setTranslationX(x);
                                yx1Var.P8.setTranslationY(y);
                                yx1Var.fragmentView.invalidate();
                                yx1Var.P8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.l3.add(eg2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && eg2Var2.r2()) {
                    this.m3.add(eg2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.n3.add(eg2Var2);
                if (currentPosition2 != null) {
                }
                this.o3.add(eg2Var2);
                if (yx1Var.P8 != null) {
                    ImageReceiver photoImage2 = eg2Var2.getPhotoImage();
                    x = eg2Var2.getX() + photoImage2.O0;
                    y = (yx1Var.E0.getY() + ((eg2Var2.getY() + eg2Var2.getPaddingTop()) + photoImage2.P0)) - yx1Var.P8.getTop();
                    if (yx1Var.P8.getTranslationX() == x) {
                    }
                    yx1Var.P8.setTranslationX(x);
                    yx1Var.P8.setTranslationY(y);
                    yx1Var.fragmentView.invalidate();
                    yx1Var.P8.invalidate();
                }
            }
        }
        if (eg2Var != null) {
            fi7 messageObject2 = eg2Var.getMessageObject();
            xh7 currentPosition3 = eg2Var.getCurrentPosition();
            ImageReceiver avatarImage = eg2Var.getAvatarImage();
            if (avatarImage != null && yx1Var.t7() < 1.0f) {
                ai7 A7 = yx1Var.A7(messageObject2);
                if (!eg2Var.getMessageObject().Z) {
                    yx1Var.E0.getClass();
                    if (RecyclerView.U(view) != -1) {
                        z5 = z2;
                        z6 = (!yx1Var.E0.Z1 || (A7 != null && A7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (eg2Var.j()) {
                            if (eg2Var.Ya) {
                                b2 = ((SparseArray) yx1Var.w9.j).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) yx1Var.w9.j).keyAt(b2);
                                }
                            } else {
                                b2 = yx1Var.E0.W(view).b();
                            }
                            if (b2 >= 0) {
                                if (A7 != null) {
                                    ArrayList arrayList = A7.e;
                                    if (currentPosition3 != null) {
                                        int indexOf = arrayList.indexOf(currentPosition3);
                                        f4 = 1.0f;
                                        int size = arrayList.size();
                                        z4 = z3;
                                        if ((currentPosition3.l & 8) == 0) {
                                            i3 = b2 - 1;
                                            int i8 = indexOf + 1;
                                            while (i8 < size) {
                                                z7 = z5;
                                                if (((xh7) arrayList.get(i8)).c > currentPosition3.d) {
                                                    break;
                                                }
                                                i3--;
                                                i8++;
                                                z5 = z7;
                                            }
                                        } else {
                                            i3 = (b2 - size) + indexOf;
                                        }
                                        z7 = z5;
                                        if (eg2Var.Ya) {
                                            if (yx1Var.E0.N(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.u0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) yx1Var.w9.j).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.u0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = eg2Var.getCheckBoxTranslation() + eg2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (eg2Var2.getLayoutHeight() + eg2Var2.getTransitionParams().j0 + ((int) (eg2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = yx1Var.E0.getMeasuredHeight() - yx1Var.E0.getPaddingBottom();
                                        boolean z10 = ((!eg2Var.q1 || eg2Var.r1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!eg2Var.W2() || eg2Var.getTransitionParams().n2) {
                                            if (eg2Var.getTransitionParams().n2) {
                                                float f7 = eg2Var.getTransitionParams().N1;
                                                if (!eg2Var.W2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) rl4.z(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (eg2Var.f()) {
                                            if (eg2Var.Ya) {
                                                b = ((SparseArray) yx1Var.w9.j).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) yx1Var.w9.j).keyAt(b);
                                                }
                                            } else {
                                                b = yx1Var.E0.W(view).b();
                                            }
                                            if (b >= 0) {
                                                int i9 = b;
                                                float f8 = checkBoxTranslation;
                                                eg2 eg2Var4 = eg2Var;
                                                int i10 = 0;
                                                while (i10 < 20) {
                                                    i10++;
                                                    if (A7 != null) {
                                                        ArrayList arrayList2 = A7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            ai7Var2 = A7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i9 = i9 + indexOf2 + 1;
                                                            } else {
                                                                i9++;
                                                                for (int i11 = indexOf2 - 1; i11 >= 0 && ((xh7) arrayList2.get(i11)).d >= currentPosition3.c; i11--) {
                                                                    i9++;
                                                                }
                                                            }
                                                            if (!eg2Var4.h()) {
                                                                ?? r02 = (View) ((SparseArray) yx1Var.w9.j).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof ax5)) {
                                                                    break;
                                                                }
                                                                r0 = (ax5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.f()) {
                                                                    eg2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                eg2Var4 = r0;
                                                                A7 = ai7Var2;
                                                            } else {
                                                                vp9 N = yx1Var.E0.N(i9);
                                                                if (N == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = N.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof eg2)) {
                                                                    break;
                                                                }
                                                                r0 = (ax5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.f()) {
                                                                    eg2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                eg2Var4 = r0;
                                                                A7 = ai7Var2;
                                                            }
                                                        }
                                                    }
                                                    ai7Var2 = A7;
                                                    i9++;
                                                    if (!eg2Var4.h()) {
                                                    }
                                                }
                                                eg2Var = eg2Var4;
                                                checkBoxTranslation = f8;
                                            }
                                        }
                                        if (layoutHeight - cn.M(48.0f) < paddingTop) {
                                            layoutHeight = cn.M(48.0f) + paddingTop;
                                        }
                                        if (!eg2Var.j()) {
                                            int bottom = z6 ? view.getBottom() : (int) (eg2Var.getDeltaBottom() + eg2Var.getY() + eg2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (eg2Var instanceof eg2) {
                                            eg2 eg2Var5 = eg2Var;
                                            if (eg2Var5.getCurrentMessagesGroup() != null && eg2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - eg2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.P0 = layoutHeight - cn.M(44.0f);
                                        }
                                        if (eg2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - yx1Var.t7());
                                        } else {
                                            avatarImage.setAlpha(eg2Var.getAlpha() * (1.0f - yx1Var.t7()));
                                            canvas.scale(eg2Var.getScaleX(), eg2Var.getScaleY(), eg2Var.getPivotX() + eg2Var.getX(), eg2Var.getY() + (eg2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.u0(z2, false);
                                        }
                                        if (yx1Var.t7() <= 0.0f) {
                                            canvas.scale(f5 - yx1Var.t7(), f5 - yx1Var.t7(), avatarImage.v(), avatarImage.w());
                                            f3 = 0.0f;
                                            canvas.translate(yx1Var.t7() * cn.M(24.0f), 0.0f);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        avatarImage.g(canvas);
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
                                z7 = z5;
                                f4 = 1.0f;
                                i3 = b2 - 1;
                                if (eg2Var.Ya) {
                                }
                                checkBoxTranslation = eg2Var.getCheckBoxTranslation() + eg2Var.getSlidingOffsetX();
                                layoutHeight = (int) (eg2Var2.getLayoutHeight() + eg2Var2.getTransitionParams().j0 + ((int) (eg2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = yx1Var.E0.getMeasuredHeight() - yx1Var.E0.getPaddingBottom();
                                if (eg2Var.q1) {
                                }
                                if (eg2Var.W2()) {
                                }
                                if (eg2Var.getTransitionParams().n2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (eg2Var.f()) {
                                }
                                if (layoutHeight - cn.M(48.0f) < paddingTop) {
                                }
                                if (!eg2Var.j()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (eg2Var instanceof eg2) {
                                }
                                if (z7) {
                                }
                                if (eg2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (yx1Var.t7() <= 0.0f) {
                                }
                                avatarImage.g(canvas);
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
                        z7 = z5;
                        f4 = 1.0f;
                        checkBoxTranslation = eg2Var.getCheckBoxTranslation() + eg2Var.getSlidingOffsetX();
                        layoutHeight = (int) (eg2Var2.getLayoutHeight() + eg2Var2.getTransitionParams().j0 + ((int) (eg2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = yx1Var.E0.getMeasuredHeight() - yx1Var.E0.getPaddingBottom();
                        if (eg2Var.q1) {
                        }
                        if (eg2Var.W2()) {
                        }
                        if (eg2Var.getTransitionParams().n2) {
                        }
                        if (!z6) {
                        }
                        if (eg2Var.f()) {
                        }
                        if (layoutHeight - cn.M(48.0f) < paddingTop) {
                        }
                        if (!eg2Var.j()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (eg2Var instanceof eg2) {
                        }
                        if (z7) {
                        }
                        if (eg2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (yx1Var.t7() <= 0.0f) {
                        }
                        avatarImage.g(canvas);
                        canvas.restore();
                        if (!z6) {
                        }
                        if (view.getTranslationY() != f3) {
                        }
                        return z4;
                    }
                }
                z5 = false;
                if (yx1Var.E0.Z1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (eg2Var.j()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = eg2Var.getCheckBoxTranslation() + eg2Var.getSlidingOffsetX();
                layoutHeight = (int) (eg2Var2.getLayoutHeight() + eg2Var2.getTransitionParams().j0 + ((int) (eg2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = yx1Var.E0.getMeasuredHeight() - yx1Var.E0.getPaddingBottom();
                if (eg2Var.q1) {
                }
                if (eg2Var.W2()) {
                }
                if (eg2Var.getTransitionParams().n2) {
                }
                if (!z6) {
                }
                if (eg2Var.f()) {
                }
                if (layoutHeight - cn.M(48.0f) < paddingTop) {
                }
                if (!eg2Var.j()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (eg2Var instanceof eg2) {
                }
                if (z7) {
                }
                if (eg2Var.a()) {
                }
                if (z7) {
                }
                if (yx1Var.t7() <= 0.0f) {
                }
                avatarImage.g(canvas);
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

    /* JADX WARN: Code restructure failed: missing block: B:139:0x04f1, code lost:
    
        if (r3.M != r12.id) goto L167;
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x040a  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        nh2 nh2Var;
        int i2;
        float f5;
        float f6;
        TextPaint textPaint;
        int i3;
        String M0;
        String M02;
        String M03;
        int i4;
        int i5;
        vt1 vt1Var;
        yx1 yx1Var;
        float f7;
        float f8;
        float f9;
        float f10;
        ora oraVar;
        float f11;
        Paint paint;
        int i6;
        int i7;
        float f12;
        Drawable drawable;
        float f13;
        super.onDraw(canvas);
        yx1 yx1Var2 = this.J3;
        View view = yx1Var2.D9;
        if (view != null) {
            float slidingOffsetX = view instanceof eg2 ? ((eg2) view).getSlidingOffsetX() : view instanceof sk2 ? ((sk2) view).getWalletSlidingOffset() : 0.0f;
            if (!yx1Var2.E9 && !yx1Var2.K9 && this.v3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.t3) / 180.0f) + this.u3;
                this.u3 = f14;
                if (f14 > 1.0f) {
                    this.u3 = 1.0f;
                    f14 = 1.0f;
                }
                this.t3 = currentTimeMillis;
                float interpolation = (1.0f - cn.F.getInterpolation(f14)) * this.v3;
                if (interpolation == 0.0f) {
                    this.v3 = 0.0f;
                }
                View view2 = yx1Var2.D9;
                if (view2 instanceof eg2) {
                    L1((eg2) view2, interpolation);
                }
                yx1Var2.Mc(interpolation);
                fi7 a = rke.a(yx1Var2.D9);
                if (a != null && (a.s4() || fi7.X4(a.k))) {
                    yx1Var2.Jd(false, false);
                }
                float f15 = this.u3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    yx1Var2.Mc(0.0f);
                    yx1Var2.D9 = null;
                }
                invalidate();
            }
            if (yx1Var2.D9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                tt4 tt4Var = this.B3;
                float f16 = tt4Var.a;
                float f17 = this.x3;
                float f18 = f16 / f17;
                if (f18 > 1.0f) {
                    this.F3 = true;
                }
                View view3 = yx1Var2.D9;
                float X1 = view3 instanceof eg2 ? ((eg2) view3).X1(false) : view3 instanceof sk2 ? ((sk2) view3).getWalletSlidingOffset() : 0.0f;
                tt4 tt4Var2 = this.z3;
                float f19 = tt4Var2.a;
                f3 = 255.0f;
                tt4 tt4Var3 = this.D3;
                f4 = 2.0f;
                g9b g9bVar = this.E3;
                g9b g9bVar2 = this.C3;
                if (f19 == 0.0f) {
                    g9bVar2.d();
                    yx1Var = yx1Var2;
                    i = 2;
                    g9bVar2.m.i = 0.0d;
                    tt4Var.a = 0.0f;
                    g9bVar.d();
                    g9bVar.m.i = 0.0d;
                    tt4Var3.a = 0.0f;
                    this.F3 = false;
                } else {
                    yx1Var = yx1Var2;
                    i = 2;
                }
                float a2 = ((float) g9bVar2.m.i) != f17 ? qhf.a(((-X1) - cn.M(20.0f)) / cn.M(30.0f), 0.0f, 1.0f) : 1.0f;
                if (a2 == 1.0f) {
                    h9b h9bVar = g9bVar2.m;
                    f7 = 20.0f;
                    f8 = a2;
                    if (((float) h9bVar.i) != f17) {
                        double d = f17;
                        h9bVar.i = d;
                        g9bVar2.h();
                        g9bVar.m.i = d;
                        g9bVar.h();
                    }
                } else {
                    f7 = 20.0f;
                    f8 = a2;
                }
                float f20 = X1 <= ((float) (-cn.M(f7))) ? f17 : 0.0f;
                g9b g9bVar3 = this.A3;
                h9b h9bVar2 = g9bVar3.m;
                if (f20 != ((float) h9bVar2.i)) {
                    h9bVar2.i = f20;
                    if (!g9bVar3.f) {
                        g9bVar3.h();
                    }
                }
                float f21 = tt4Var2.a / f17;
                yx1Var2 = yx1Var;
                fi7 a3 = rke.a(yx1Var2.D9);
                float measuredWidth = (X1 * ((a3 == null || !a3.Z3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (yx1Var2.D9.getMeasuredHeight() / 2.0f) + yx1Var2.D9.getTop();
                if (this.F3) {
                    f10 = f18;
                    f9 = 0.0f;
                } else {
                    f9 = 1.0f - f18;
                    f10 = f21;
                }
                float measuredWidth2 = getMeasuredWidth();
                float backgroundSizeY = yx1Var2.q1.getBackgroundSizeY();
                float r7 = yx1Var2.r7(0.0f);
                ora oraVar2 = this.j3;
                oraVar2.c(measuredWidth2, backgroundSizeY, 0.0f, r7);
                Paint paint2 = this.y3;
                if (f21 != 0.0f) {
                    RectF rectF = cn.P;
                    f = 1.0f;
                    f2 = 0.0f;
                    rectF.set((int) ((paint2.getStrokeWidth() / 2.0f) + (measuredWidth - (cn.M(16.0f) * f10))), (int) ((paint2.getStrokeWidth() / 2.0f) + (measuredHeight - (cn.M(16.0f) * f10))), (int) (((cn.M(16.0f) * f10) + measuredWidth) - (paint2.getStrokeWidth() / 2.0f)), (int) (((cn.M(16.0f) * f10) + measuredHeight) - (paint2.getStrokeWidth() / 2.0f)));
                    if (f18 == 0.0f) {
                        oraVar2.a(paint2, f21);
                        f11 = f17;
                        oraVar = oraVar2;
                        paint = paint2;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF, -90.0f, 360.0f * f8, false, paint);
                        RectF rectF2 = cn.P;
                        rectF2.set((int) (measuredWidth - (cn.M(16.0f) * f10)), (int) (measuredHeight - (cn.M(16.0f) * f10)), (int) ((cn.M(16.0f) * f10) + measuredWidth), (int) ((cn.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        Path.Direction direction = Path.Direction.CW;
                        this.G3.addRoundRect(rectF2, cn.M(16.0f) * f10, cn.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, oraVar.b(0.6f * f21 * f8, 1));
                        i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                        if (i6 == 0) {
                            i7 = i6;
                            rectF2.set((int) (measuredWidth - (cn.M(16.0f) * f9)), (int) (measuredHeight - (cn.M(16.0f) * f9)), (int) ((cn.M(16.0f) * f9) + measuredWidth), (int) ((cn.M(16.0f) * f9) + measuredHeight));
                            this.G3.rewind();
                            this.G3.addRoundRect(rectF2, cn.M(16.0f), cn.M(16.0f), direction);
                            canvas2.save();
                            canvas2.clipPath(this.G3, Region.Op.DIFFERENCE);
                        } else {
                            i7 = i6;
                        }
                        rectF2.set((int) (measuredWidth - (cn.M(16.0f) * f10)), (int) (measuredHeight - (cn.M(16.0f) * f10)), (int) ((cn.M(16.0f) * f10) + measuredWidth), (int) ((cn.M(16.0f) * f10) + measuredHeight));
                        this.G3.rewind();
                        this.G3.addRoundRect(rectF2, cn.M(16.0f) * f10, cn.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.G3, oraVar.b(0.4f * f21, 1));
                        if (i7 != 0) {
                            canvas2.restore();
                        }
                        f12 = tt4Var3.a / f11;
                        if (f12 != f2 && f12 != f) {
                            float f22 = f12 + f;
                            float strokeWidth = paint.getStrokeWidth();
                            f13 = (f - f12) * strokeWidth;
                            if (f13 != f2) {
                                rectF2.set((int) ((measuredWidth - (cn.M(16.0f) * f22)) + f13), (int) ((measuredHeight - (cn.M(16.0f) * f22)) + f13), (int) (((cn.M(16.0f) * f22) + measuredWidth) - f13), (int) (((cn.M(16.0f) * f22) + measuredHeight) - f13));
                                oraVar.a(paint, f21);
                                paint.setStrokeWidth(f13);
                                canvas2.drawRoundRect(rectF2, cn.M(16.0f) * f22, cn.M(16.0f) * f22, paint);
                                paint.setStrokeWidth(strokeWidth);
                            }
                        }
                        int i8 = (int) (f21 * 255.0f);
                        h8c h8cVar = this.r2;
                        drawable = h8cVar == null ? h8cVar.getDrawable("drawableReplyIcon") : null;
                        if (drawable == null) {
                            drawable = l8c.R0("drawableReplyIcon");
                        }
                        drawable.setAlpha(i8);
                        drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                        drawable.draw(canvas2);
                        drawable.setAlpha(j38.d4);
                        if (yx1Var2.va != f2 || yx1Var2.isInPreviewMode() || yx1Var2.xb || (i2 = yx1Var2.k4) == 3 || i2 == 1) {
                            nh2Var = yx1Var2.xa;
                            if (nh2Var != null) {
                                nh2Var.S = 0.0f;
                                nh2Var.R = false;
                                return;
                            }
                            return;
                        }
                        canvas2.save();
                        if (yx1Var2.Ca != f2) {
                            float measuredHeight2 = yx1Var2.E0.getMeasuredHeight() - yx1Var2.va;
                            yx1 yx1Var3 = yx1Var2.Ba;
                            f5 = (measuredHeight2 + (yx1Var3 == null ? f2 : yx1Var3.wa)) * yx1Var2.Ca;
                        } else {
                            f5 = f2;
                        }
                        float measuredHeight3 = (getMeasuredHeight() - yx1Var2.jb) - f5;
                        canvas2.translate(f2, measuredHeight3);
                        if (yx1Var2.xa == null) {
                            i5 = ((e) yx1Var2).currentAccount;
                            nh2 nh2Var2 = new nh2(i5, yx1Var2.fragmentView, yx1Var2.p6, yx1Var2.cb, yx1Var2.db, yx1Var2.c(), yx1Var2.Ma);
                            yx1Var2.xa = nh2Var2;
                            nh2Var2.W = yx1Var2.Kd.e;
                            ArrayList arrayList = yx1Var2.ic;
                            if (arrayList == null || arrayList.isEmpty()) {
                                boolean z = yx1Var2.B4;
                                nh2 nh2Var3 = yx1Var2.xa;
                                if (z) {
                                    nh2Var3.h();
                                } else {
                                    nh2Var3.f();
                                }
                            } else {
                                yx1Var2.xa.g((TLRPC.Chat) yx1Var2.ic.get(0));
                            }
                            nh2 nh2Var4 = yx1Var2.xa;
                            nh2Var4.J.H();
                            rn rnVar = nh2Var4.p0;
                            if (rnVar != null && (vt1Var = nh2Var4.e0) != null) {
                                rnVar.b(vt1Var);
                            }
                            j38.f(nh2Var4.i0).b(nh2Var4, i);
                        }
                        nh2 nh2Var5 = yx1Var2.xa;
                        int measuredWidth3 = getMeasuredWidth() - (yx1Var2.l8() ? cn.M(71.0f) : 0);
                        ImageReceiver imageReceiver = nh2Var5.J;
                        TextPaint textPaint2 = nh2Var5.f;
                        TextPaint textPaint3 = nh2Var5.h;
                        boolean z2 = nh2Var5.b0;
                        if (measuredWidth3 == nh2Var5.c) {
                            if (!z2 || (r12 = nh2Var5.L) == null) {
                                f6 = 71.0f;
                            } else {
                                f6 = 71.0f;
                                textPaint = textPaint2;
                            }
                            float min = Math.min(f, yx1Var2.va / cn.M(110.0f));
                            float Y1 = yx1Var2.l8() ? cn.Y1(yx1Var2.t7(), cn.M(32.0f), cn.M(f6)) : 0.0f;
                            float f23 = -(yx1Var2.z7(emc.c) + yx1Var2.Y.getInputBubbleHeight() + yx1Var2.w.d() + cn.M(10.0f));
                            canvas2.translate(Y1, f23);
                            yx1Var2.xa.o0.c(getMeasuredWidth(), yx1Var2.q1.getBackgroundSizeY(), Y1, yx1Var2.r7(measuredHeight3 + f23));
                            yx1Var2.xa.a(canvas2, yx1Var2.E0, min, 1.0f - yx1Var2.Ca);
                            canvas2.restore();
                            if (yx1Var2.Ba != null) {
                                canvas2.saveLayerAlpha(0.0f, 0.0f, r2.E0.getMeasuredWidth(), yx1Var2.Ba.E0.getMeasuredHeight(), (int) (yx1Var2.Ca * f3), 31);
                                canvas2.translate(0.0f, (getMeasuredHeight() - yx1Var2.va) - f5);
                                yx1Var2.Ba.E0.draw(canvas2);
                                canvas2.restore();
                                return;
                            }
                            return;
                        }
                        f6 = 71.0f;
                        textPaint = textPaint2;
                        nh2Var5.d = cn.M(56.0f) / f4;
                        nh2Var5.c = measuredWidth3;
                        TLRPC.Chat chat = nh2Var5.K;
                        if (chat != null) {
                            M0 = chat.title;
                        } else {
                            TLRPC.TL_forumTopic tL_forumTopic = nh2Var5.L;
                            if (tL_forumTopic != null) {
                                M0 = tL_forumTopic.title;
                            } else {
                                if (z2) {
                                    i3 = 0;
                                    M0 = xo6.a0(null, null, 2131743754, pq7.v1(nh2Var5.i0).N0(Long.valueOf(-nh2Var5.m0)).title);
                                } else {
                                    i3 = 0;
                                    M0 = xo6.M0(2131743757, null);
                                }
                                int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                                nh2Var5.y = measureText;
                                int z3 = y50.z(60.0f, nh2Var5.c, measureText);
                                nh2Var5.y = z3;
                                nh2Var5.s = ekb.c(M0, textPaint, z3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z3, 1, true);
                                if (!nh2Var5.Z) {
                                    M02 = xo6.M0(2131743755, null);
                                    M03 = xo6.M0(2131745888, null);
                                } else if (z2) {
                                    M02 = xo6.M0(2131743753, null);
                                    M03 = xo6.M0(2131745887, null);
                                } else {
                                    boolean z4 = nh2Var5.a0;
                                    if (z4 && (i4 = nh2Var5.a) != nh2Var5.j0 && i4 != 0) {
                                        M02 = xo6.M0(2131743759, null);
                                        M03 = xo6.M0(2131745891, null);
                                    } else if (z4) {
                                        M02 = xo6.M0(2131743756, null);
                                        M03 = xo6.M0(2131745889, null);
                                    } else {
                                        M02 = xo6.M0(2131743758, null);
                                        M03 = xo6.M0(2131745890, null);
                                    }
                                }
                                int measureText2 = (int) textPaint3.measureText(M02);
                                nh2Var5.H = measureText2;
                                nh2Var5.H = y50.z(60.0f, nh2Var5.c, measureText2);
                                int i9 = nh2Var5.H;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                nh2Var5.w = new StaticLayout(M02, textPaint3, i9, alignment, 1.0f, 0.0f, false);
                                int measureText3 = (int) textPaint3.measureText(M03);
                                nh2Var5.I = measureText3;
                                nh2Var5.I = y50.z(60.0f, nh2Var5.c, measureText3);
                                nh2Var5.x = new StaticLayout(M03, textPaint3, nh2Var5.I, alignment, 1.0f, 0.0f, false);
                                imageReceiver.h0((nh2Var5.c / f4) - (cn.M(40.0f) / f4), (cn.M(12.0f) + nh2Var5.d) - (cn.M(40.0f) / f4), cn.M(40.0f), cn.M(40.0f));
                                imageReceiver.p0((int) (cn.M(40.0f) / f4));
                                nh2Var5.g0.d(cn.M(28.0f), cn.M(100.0f));
                                if (z2) {
                                    nh2Var5.M = nh2Var5.L == null ? 0L : r4.id;
                                }
                                float min2 = Math.min(f, yx1Var2.va / cn.M(110.0f));
                                if (yx1Var2.l8()) {
                                }
                                float f232 = -(yx1Var2.z7(emc.c) + yx1Var2.Y.getInputBubbleHeight() + yx1Var2.w.d() + cn.M(10.0f));
                                canvas2.translate(Y1, f232);
                                yx1Var2.xa.o0.c(getMeasuredWidth(), yx1Var2.q1.getBackgroundSizeY(), Y1, yx1Var2.r7(measuredHeight3 + f232));
                                yx1Var2.xa.a(canvas2, yx1Var2.E0, min2, 1.0f - yx1Var2.Ca);
                                canvas2.restore();
                                if (yx1Var2.Ba != null) {
                                }
                            }
                        }
                        i3 = 0;
                        int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                        nh2Var5.y = measureText4;
                        int z32 = y50.z(60.0f, nh2Var5.c, measureText4);
                        nh2Var5.y = z32;
                        nh2Var5.s = ekb.c(M0, textPaint, z32, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z32, 1, true);
                        if (!nh2Var5.Z) {
                        }
                        int measureText22 = (int) textPaint3.measureText(M02);
                        nh2Var5.H = measureText22;
                        nh2Var5.H = y50.z(60.0f, nh2Var5.c, measureText22);
                        int i92 = nh2Var5.H;
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                        nh2Var5.w = new StaticLayout(M02, textPaint3, i92, alignment2, 1.0f, 0.0f, false);
                        int measureText32 = (int) textPaint3.measureText(M03);
                        nh2Var5.I = measureText32;
                        nh2Var5.I = y50.z(60.0f, nh2Var5.c, measureText32);
                        nh2Var5.x = new StaticLayout(M03, textPaint3, nh2Var5.I, alignment2, 1.0f, 0.0f, false);
                        imageReceiver.h0((nh2Var5.c / f4) - (cn.M(40.0f) / f4), (cn.M(12.0f) + nh2Var5.d) - (cn.M(40.0f) / f4), cn.M(40.0f), cn.M(40.0f));
                        imageReceiver.p0((int) (cn.M(40.0f) / f4));
                        nh2Var5.g0.d(cn.M(28.0f), cn.M(100.0f));
                        if (z2) {
                        }
                        float min22 = Math.min(f, yx1Var2.va / cn.M(110.0f));
                        if (yx1Var2.l8()) {
                        }
                        float f2322 = -(yx1Var2.z7(emc.c) + yx1Var2.Y.getInputBubbleHeight() + yx1Var2.w.d() + cn.M(10.0f));
                        canvas2.translate(Y1, f2322);
                        yx1Var2.xa.o0.c(getMeasuredWidth(), yx1Var2.q1.getBackgroundSizeY(), Y1, yx1Var2.r7(measuredHeight3 + f2322));
                        yx1Var2.xa.a(canvas2, yx1Var2.E0, min22, 1.0f - yx1Var2.Ca);
                        canvas2.restore();
                        if (yx1Var2.Ba != null) {
                        }
                    } else {
                        canvas2 = canvas;
                        f11 = f17;
                        oraVar = oraVar2;
                    }
                } else {
                    canvas2 = canvas;
                    oraVar = oraVar2;
                    f = 1.0f;
                    f2 = 0.0f;
                    f11 = f17;
                }
                paint = paint2;
                RectF rectF22 = cn.P;
                rectF22.set((int) (measuredWidth - (cn.M(16.0f) * f10)), (int) (measuredHeight - (cn.M(16.0f) * f10)), (int) ((cn.M(16.0f) * f10) + measuredWidth), (int) ((cn.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                Path.Direction direction2 = Path.Direction.CW;
                this.G3.addRoundRect(rectF22, cn.M(16.0f) * f10, cn.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, oraVar.b(0.6f * f21 * f8, 1));
                i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                if (i6 == 0) {
                }
                rectF22.set((int) (measuredWidth - (cn.M(16.0f) * f10)), (int) (measuredHeight - (cn.M(16.0f) * f10)), (int) ((cn.M(16.0f) * f10) + measuredWidth), (int) ((cn.M(16.0f) * f10) + measuredHeight));
                this.G3.rewind();
                this.G3.addRoundRect(rectF22, cn.M(16.0f) * f10, cn.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.G3, oraVar.b(0.4f * f21, 1));
                if (i7 != 0) {
                }
                f12 = tt4Var3.a / f11;
                if (f12 != f2) {
                    float f222 = f12 + f;
                    float strokeWidth2 = paint.getStrokeWidth();
                    f13 = (f - f12) * strokeWidth2;
                    if (f13 != f2) {
                    }
                }
                int i82 = (int) (f21 * 255.0f);
                h8c h8cVar2 = this.r2;
                if (h8cVar2 == null) {
                }
                if (drawable == null) {
                }
                drawable.setAlpha(i82);
                drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(j38.d4);
                if (yx1Var2.va != f2) {
                }
                nh2Var = yx1Var2.xa;
                if (nh2Var != null) {
                }
            }
        }
        canvas2 = canvas;
        f = 1.0f;
        f2 = 0.0f;
        f3 = 255.0f;
        f4 = 2.0f;
        i = 2;
        if (yx1Var2.va != f2) {
        }
        nh2Var = yx1Var2.xa;
        if (nh2Var != null) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.J3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        dj9 dj9Var;
        a aVar;
        yx1 yx1Var = this.J3;
        mw1 mw1Var = yx1Var.C9;
        mw1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cn.r(mw1Var.f0);
            mw1Var.z = false;
        }
        if (!this.Z1 && ((dj9Var = yx1Var.Fa) == null || !dj9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) yx1Var).actionBar;
            if (aVar.D() || yx1Var.i8()) {
                return onInterceptTouchEvent;
            }
            K1(motionEvent);
            if (onInterceptTouchEvent || yx1Var.G9) {
                return true;
            }
        }
        return false;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vt1 vt1Var;
        gw1 gw1Var;
        View view;
        fi7 messageObject;
        yx1 yx1Var = this.J3;
        if (yx1Var.Lb && yx1Var.Kb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            yx1Var.la = true;
            yx1Var.dd();
        }
        if (yx1Var.Lb && yx1Var.Kb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && yx1Var.H0 != null) {
            yx1Var.Lb = false;
            yx1Var.G0.G = false;
            fi7 fi7Var = (fi7) yx1Var.K6[0].get(yx1Var.Mb);
            int indexOf = fi7Var != null ? yx1Var.Q6.indexOf(fi7Var) : -1;
            if (indexOf >= 0) {
                int i5 = yx1Var.H0.N + indexOf;
                int M = cn.M(yx1Var.Pb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) yx1Var.X9)) - M;
                int c7 = yx1Var.c7(fi7Var, false);
                yt1 yt1Var = yx1Var.G0;
                if (c7 <= measuredHeight) {
                    yt1Var.h1(i5, 0, true);
                } else {
                    yt1Var.h1(i5, Math.max(cn.M(50.0f) + yx1Var.n7(fi7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (yx1Var.Mb != 0 && (vt1Var = yx1Var.E0) != null && (gw1Var = yx1Var.H0) != null && !gw1Var.R && !vt1Var.Z1) {
            int childCount = vt1Var.getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    view = null;
                    break;
                }
                view = yx1Var.E0.getChildAt(i6);
                if ((view instanceof eg2) && (messageObject = ((eg2) view).getMessageObject()) != null && messageObject.i1() == yx1Var.Mb && fi7.E0(messageObject.k) == yx1Var.p6) {
                    break;
                } else {
                    i6++;
                }
            }
            int i7 = yx1Var.Nb;
            if (view == null) {
                if (i7 != Integer.MIN_VALUE) {
                    yx1Var.fb();
                }
            } else if (i7 != Integer.MIN_VALUE) {
                int top = view.getTop() - i7;
                if (top != 0) {
                    yx1Var.E0.scrollBy(0, top);
                }
            } else if (yx1Var.E0.getPaddingTop() > 0 && !yx1Var.Lb) {
                yx1Var.Nb = view.getTop();
            }
        }
        int i8 = this.k3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                yx1Var.M7(false);
            }
            this.k3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.I3 != measuredHeight2) {
            this.H3 = true;
            xt1 xt1Var = yx1Var.F0;
            if (xt1Var != null) {
                xt1Var.g();
            }
            yx1Var.w9.a();
            this.H3 = false;
            this.I3 = measuredHeight2;
        }
        yx1Var.n6 = false;
        mw1 mw1Var = yx1Var.C9;
        if (mw1Var != null && mw1Var.w()) {
            yx1Var.C9.v();
        }
        yx1Var.U7();
        yx1Var.n8();
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        nh2 nh2Var;
        yx1 yx1Var = this.J3;
        fp0 fp0Var = yx1Var.Kd;
        mw1 mw1Var = yx1Var.C9;
        mw1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cn.r(mw1Var.f0);
            mw1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            yx1Var.ab = true;
        }
        if (yx1Var.va != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, yx1Var.va / cn.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (nh2Var = yx1Var.xa) == null || nh2Var.V) {
                nh2 nh2Var2 = yx1Var.xa;
                if (nh2Var2 != null && nh2Var2.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    nh2 nh2Var3 = yx1Var.xa;
                    if (currentTimeMillis - nh2Var3.Y < 500 && nh2Var3.Q) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        yx1Var.ya = animatorSet;
                        if (yx1Var.xa != null) {
                            fp0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(yx1Var.va, cn.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ut1
                            public final /* synthetic */ vt1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                vt1 vt1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        yx1 yx1Var2 = vt1Var.J3;
                                        yx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        yx1 yx1Var3 = vt1Var.J3;
                                        yx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        yx1 yx1Var4 = vt1Var.J3;
                                        yx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var4.E0.invalidate();
                                        break;
                                    default:
                                        yx1 yx1Var5 = vt1Var.J3;
                                        yx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(m93.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(cn.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ut1
                            public final /* synthetic */ vt1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                vt1 vt1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        yx1 yx1Var2 = vt1Var.J3;
                                        yx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var2.E0.invalidate();
                                        break;
                                    case 1:
                                        yx1 yx1Var3 = vt1Var.J3;
                                        yx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var3.E0.invalidate();
                                        break;
                                    case 2:
                                        yx1 yx1Var4 = vt1Var.J3;
                                        yx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var4.E0.invalidate();
                                        break;
                                    default:
                                        yx1 yx1Var5 = vt1Var.J3;
                                        yx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yx1Var5.E0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(gf2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(yx1Var.va, 0.0f);
                yx1Var.ya = ofFloat3;
                if (yx1Var.xa != null) {
                    fp0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ut1
                    public final /* synthetic */ vt1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        vt1 vt1Var = this.b;
                        switch (b5) {
                            case 0:
                                yx1 yx1Var2 = vt1Var.J3;
                                yx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var2.E0.invalidate();
                                break;
                            case 1:
                                yx1 yx1Var3 = vt1Var.J3;
                                yx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var3.E0.invalidate();
                                break;
                            case 2:
                                yx1 yx1Var4 = vt1Var.J3;
                                yx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var4.E0.invalidate();
                                break;
                            default:
                                yx1 yx1Var5 = vt1Var.J3;
                                yx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(gf2.V);
                ofFloat3.start();
            } else if (nh2Var.O != 1.0f) {
                float f = yx1Var.va;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, cn.M(8.0f) + f);
                yx1Var.ya = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ut1
                    public final /* synthetic */ vt1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        vt1 vt1Var = this.b;
                        switch (b5) {
                            case 0:
                                yx1 yx1Var2 = vt1Var.J3;
                                yx1Var2.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var2.E0.invalidate();
                                break;
                            case 1:
                                yx1 yx1Var3 = vt1Var.J3;
                                yx1Var3.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var3.E0.invalidate();
                                break;
                            case 2:
                                yx1 yx1Var4 = vt1Var.J3;
                                yx1Var4.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var4.E0.invalidate();
                                break;
                            default:
                                yx1 yx1Var5 = vt1Var.J3;
                                yx1Var5.va = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yx1Var5.E0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                m93 m93Var = m93.f;
                ofFloat4.setInterpolator(m93Var);
                ofFloat4.start();
                final nh2 nh2Var4 = yx1Var.xa;
                zq1 zq1Var = new zq1(this, (byte) 7);
                AnimatorSet animatorSet2 = nh2Var4.N;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    nh2Var4.N.cancel();
                }
                nh2Var4.c0 = zq1Var;
                nh2Var4.N = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(nh2Var4.O, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: lh2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        nh2 nh2Var5 = nh2Var4;
                        nh2Var5.getClass();
                        switch (b5) {
                            case 0:
                                nh2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                nh2Var5.X.invalidate();
                                vt1 vt1Var = nh2Var5.e0;
                                if (vt1Var != null) {
                                    vt1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                nh2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                vt1 vt1Var2 = nh2Var5.e0;
                                if (vt1Var2 != null) {
                                    vt1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(nh2Var4.P, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: lh2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        nh2 nh2Var5 = nh2Var4;
                        nh2Var5.getClass();
                        switch (b5) {
                            case 0:
                                nh2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                nh2Var5.X.invalidate();
                                vt1 vt1Var = nh2Var5.e0;
                                if (vt1Var != null) {
                                    vt1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                nh2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                vt1 vt1Var2 = nh2Var5.e0;
                                if (vt1Var2 != null) {
                                    vt1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                nh2Var4.N.addListener(new q01(nh2Var4, (byte) 27));
                nh2Var4.N.playTogether(ofFloat5, ofFloat6);
                nh2Var4.N.setDuration(120L);
                nh2Var4.N.setInterpolator(m93Var);
                nh2Var4.N.start();
            } else {
                yx1Var.M4();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) yx1Var).actionBar;
            if (aVar.D() || yx1Var.i8()) {
                return onTouchEvent;
            }
            K1(motionEvent);
            if (yx1Var.K9 || yx1Var.G9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.J3.o9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        z3a x4;
        bpd bpdVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.J3.D9;
        if (view != null) {
            if ((view instanceof eg2) && (x4 = ((eg2) view).x4()) != null && (bpdVar = x4.j0) != null && x4.k0 && bpdVar.w && !bpdVar.E) {
                if (!bpdVar.x) {
                    return;
                }
                if (!bpdVar.y && (bpdVar.L & 3) != 1) {
                    return;
                }
            }
            K1(null);
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.H3) {
            return;
        }
        iy1 iy1Var = this.J3.Zc;
        if (iy1Var.b != 0) {
            int childCount = iy1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                iy1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // uo9
    public final void s1(View view, float f, float f2, boolean z) {
        ai7 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            fi7 messageObject = eg2Var.getMessageObject();
            if (messageObject.U3() || messageObject.g3() || (currentMessagesGroup = eg2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof eg2)) {
                    eg2 eg2Var2 = (eg2) childAt;
                    if (eg2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        eg2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(ep9 ep9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(ep9Var);
    }

    @Override // uo9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            yx1 yx1Var = this.J3;
            yx1Var.T7();
            yx1Var.V7();
        }
    }
}
