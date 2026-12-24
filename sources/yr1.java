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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yr1 extends ru1 {
    public final to4 A3;
    public final l1b B3;
    public boolean C3;
    private Path D3;
    public boolean E3;
    public int F3;
    public final /* synthetic */ zv1 G3;
    public final wja g3;
    public int h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public int n3;
    public int o3;
    public int p3;
    public long q3;
    public float r3;
    public float s3;
    public boolean t3;
    public final float u3;
    public final Paint v3;
    public final to4 w3;
    public final l1b x3;
    public final to4 y3;
    public final l1b z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr1(zv1 zv1Var, Context context, xv1 xv1Var) {
        super(zv1Var, context, xv1Var);
        this.G3 = zv1Var;
        this.g3 = new wja(zv1Var.Ia);
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList(10);
        this.u3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.v3 = paint;
        to4 to4Var = new to4(0.0f);
        this.w3 = to4Var;
        l1b l1bVar = new l1b(to4Var);
        l1bVar.h = 0.0f;
        l1bVar.g = 2000.0f;
        l1bVar.m = xr1.n(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        l1bVar.b(new sv3(this) { // from class: vr1
            public final /* synthetic */ yr1 b;

            {
                this.b = this;
            }

            @Override // sv3
            public final void a(l1b l1bVar2, float f, float f2) {
                byte b3 = b2;
                yr1 yr1Var = this.b;
                switch (b3) {
                    case 0:
                        yr1Var.invalidate();
                        break;
                    case 1:
                        yr1Var.invalidate();
                        break;
                    default:
                        yr1Var.invalidate();
                        break;
                }
            }
        });
        this.x3 = l1bVar;
        to4 to4Var2 = new to4(0.0f);
        this.y3 = to4Var2;
        l1b l1bVar2 = new l1b(to4Var2);
        l1bVar2.h = 0.0f;
        l1bVar2.m = xr1.n(0.0f, 400.0f, 0.5f);
        l1bVar2.b(new sv3(this) { // from class: vr1
            public final /* synthetic */ yr1 b;

            {
                this.b = this;
            }

            @Override // sv3
            public final void a(l1b l1bVar22, float f, float f2) {
                byte b3 = b;
                yr1 yr1Var = this.b;
                switch (b3) {
                    case 0:
                        yr1Var.invalidate();
                        break;
                    case 1:
                        yr1Var.invalidate();
                        break;
                    default:
                        yr1Var.invalidate();
                        break;
                }
            }
        });
        this.z3 = l1bVar2;
        to4 to4Var3 = new to4(0.0f);
        this.A3 = to4Var3;
        l1b l1bVar3 = new l1b(to4Var3);
        l1bVar3.h = 0.0f;
        l1bVar3.m = xr1.n(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        l1bVar3.b(new sv3(this) { // from class: vr1
            public final /* synthetic */ yr1 b;

            {
                this.b = this;
            }

            @Override // sv3
            public final void a(l1b l1bVar22, float f, float f2) {
                byte b32 = b3;
                yr1 yr1Var = this.b;
                switch (b32) {
                    case 0:
                        yr1Var.invalidate();
                        break;
                    case 1:
                        yr1Var.invalidate();
                        break;
                    default:
                        yr1Var.invalidate();
                        break;
                }
            }
        });
        this.B3 = l1bVar3;
        this.D3 = new Path();
        this.F3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(bm.M(2.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0402, code lost:
    
        if (r2.d.size() != 1) goto L167;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H1(Canvas canvas, RectF rectF) {
        int i;
        zv1 zv1Var;
        float f;
        int i2;
        int i3;
        int i4;
        ac7 ac7Var;
        int i5;
        boolean z;
        int i6;
        ac7 currentMessagesGroup;
        boolean z2;
        ac7 ac7Var2;
        float f2;
        int i7;
        ac7 ac7Var3;
        yr1 yr1Var = this;
        Canvas canvas2 = canvas;
        int childCount = yr1Var.getChildCount();
        ac7 ac7Var4 = null;
        int i8 = 0;
        while (true) {
            i = 8;
            zv1Var = yr1Var.G3;
            if (i8 >= childCount) {
                f = 2.0f;
                i2 = 2;
                break;
            }
            f = 2.0f;
            View childAt = yr1Var.getChildAt(i8);
            i2 = 2;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !zv1Var.Wa(childAt, rectF)) {
                if (childAt instanceof ge2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((ge2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (zv1Var.E0.n && (childAt instanceof lr0)) {
                    float measuredHeight = ((((yr1Var.getMeasuredHeight() - zv1Var.T9) - zv1Var.fb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + zv1Var.T9;
                    if (!((lr0) childAt).J && !zv1Var.B0.W1) {
                        if (childAt.getTop() > measuredHeight) {
                            childAt.setTranslationY(measuredHeight - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof hoc) {
                    float measuredHeight2 = ((((yr1Var.getMeasuredHeight() - zv1Var.T9) - zv1Var.fb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + zv1Var.T9;
                    if (!((hoc) childAt).Q && !zv1Var.B0.W1) {
                        if (childAt.getTop() > measuredHeight2) {
                            childAt.setTranslationY(measuredHeight2 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    ac7 currentMessagesGroup2 = yd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != ac7Var4) {
                        xb7 currentPosition = yd2Var.getCurrentPosition();
                        wa7 backgroundDrawable = yd2Var.getBackgroundDrawable();
                        z2 = true;
                        if ((backgroundDrawable.f || yd2Var.K2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            boolean z3 = yd2Var.A6;
                            k0c k0cVar = yr1Var.o2;
                            wja wjaVar = yr1Var.g3;
                            if (z3 || yd2Var.B6) {
                                ac7Var2 = currentMessagesGroup2;
                                if (currentPosition == null) {
                                    Paint c = k0cVar != null ? k0cVar.c("paintChatMessageBackgroundSelected") : null;
                                    if (c == null) {
                                        c = p0c.V0("paintChatMessageBackgroundSelected");
                                    }
                                    xv1 xv1Var = zv1Var.Ia;
                                    boolean z4 = ((xv1Var != null && xv1Var.j) || c == null || zv1Var.R7()) ? false : true;
                                    if (z4) {
                                        f2 = 0.0f;
                                        wjaVar.c(yr1Var.getMeasuredWidth(), zv1Var.n1.getBackgroundSizeY(), 0.0f, zv1Var.j7(yd2Var.getTranslationY()));
                                    } else {
                                        c = p0c.Y1;
                                        c.setColor(zv1Var.R7() ? p0c.p1(0.83f, p0c.u0(p0c.sd, zv1Var.Ia)) : p0c.u0(p0c.sd, k0cVar));
                                        f2 = 0.0f;
                                    }
                                    Paint paint = c;
                                    canvas2.save();
                                    canvas2.translate(f2, yd2Var.getTranslationY());
                                    if (z4) {
                                        RectF rectF2 = bm.P;
                                        rectF2.set(f2, yd2Var.getTop(), yr1Var.getMeasuredWidth(), yd2Var.getBottom());
                                        canvas2.drawRect(rectF2, wjaVar.b(yd2Var.getAlpha() * yd2Var.getHighlightAlpha(), 3));
                                    } else {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (yd2Var.getAlpha() * yd2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, yd2Var.getTop() - yd2Var.getCompactMessageSpacing(), yr1Var.getMeasuredWidth(), yd2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                    }
                                    canvas2.restore();
                                }
                            } else {
                                int y = (int) yd2Var.getY();
                                canvas2.save();
                                if (currentPosition == null) {
                                    y -= yd2Var.getCompactMessageSpacing();
                                    i7 = yd2Var.getCompactMessageSpacing() + yd2Var.getMeasuredHeight();
                                    ac7Var2 = currentMessagesGroup2;
                                } else {
                                    int measuredHeight3 = yd2Var.getMeasuredHeight() + y;
                                    long j = 0;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    int i9 = 0;
                                    while (i9 < childCount) {
                                        View childAt2 = yr1Var.getChildAt(i9);
                                        int i10 = i9;
                                        if (childAt2 instanceof yd2) {
                                            yd2 yd2Var2 = (yd2) childAt2;
                                            if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                wa7 backgroundDrawable2 = yd2Var2.getBackgroundDrawable();
                                                ac7Var3 = currentMessagesGroup2;
                                                int min = Math.min(y, (int) yd2Var2.getY());
                                                int max = Math.max(measuredHeight3, yd2Var2.getMeasuredHeight() + ((int) yd2Var2.getY()));
                                                y = min;
                                                long j2 = backgroundDrawable2.l;
                                                if (j2 > j) {
                                                    float x = yd2Var2.getX() + backgroundDrawable2.h;
                                                    f4 = yd2Var2.getY() + backgroundDrawable2.i;
                                                    f3 = x;
                                                    j = j2;
                                                }
                                                measuredHeight3 = max;
                                                i9 = i10 + 1;
                                                currentMessagesGroup2 = ac7Var3;
                                            }
                                        }
                                        ac7Var3 = currentMessagesGroup2;
                                        i9 = i10 + 1;
                                        currentMessagesGroup2 = ac7Var3;
                                    }
                                    ac7Var2 = currentMessagesGroup2;
                                    backgroundDrawable.j = f3;
                                    backgroundDrawable.k = f4 - y;
                                    i7 = measuredHeight3 - y;
                                }
                                int i11 = y + i7;
                                canvas2.clipRect(0, y, yr1Var.getMeasuredWidth(), i11);
                                Paint c2 = k0cVar != null ? k0cVar.c("paintChatMessageBackgroundSelected") : null;
                                if (c2 == null) {
                                    c2 = p0c.V0("paintChatMessageBackgroundSelected");
                                }
                                xv1 xv1Var2 = zv1Var.Ia;
                                if (xv1Var2 == null || xv1Var2.j || c2 == null || zv1Var.R7()) {
                                    backgroundDrawable.b = null;
                                    backgroundDrawable.a.setColor(zv1Var.R7() ? p0c.p1(0.83f, p0c.u0(p0c.sd, zv1Var.Ia)) : p0c.u0(p0c.sd, k0cVar));
                                } else {
                                    wjaVar.c(yr1Var.getMeasuredWidth(), zv1Var.n1.getBackgroundSizeY(), 0.0f, zv1Var.j7(0.0f));
                                    backgroundDrawable.b = wjaVar.b(1.0f, 3);
                                }
                                backgroundDrawable.setBounds(0, y, yr1Var.getMeasuredWidth(), i11);
                                backgroundDrawable.draw(canvas2);
                                canvas2.restore();
                            }
                        } else {
                            ac7Var2 = currentMessagesGroup2;
                        }
                        ac7Var4 = ac7Var2;
                    } else {
                        ac7Var2 = currentMessagesGroup2;
                        z2 = true;
                    }
                    if (zv1Var.d9 != yd2Var && ac7Var2 == null && yd2Var.L0()) {
                        canvas2.save();
                        canvas2.translate(yd2Var.getX(), yd2Var.getY() + yd2Var.getPaddingTop());
                        if (yd2Var.getScaleX() != 1.0f) {
                            canvas2.scale(yd2Var.getScaleX(), yd2Var.getScaleY(), yd2Var.getPivotX(), yd2Var.getHeight() >> 1);
                        }
                        yd2Var.M0(canvas2, z2, false);
                        canvas2.restore();
                    }
                } else if (childAt instanceof im1) {
                    im1 im1Var = (im1) childAt;
                    if (im1Var.V()) {
                        canvas2.save();
                        canvas2.translate(im1Var.getX(), im1Var.getY() + im1Var.getPaddingTop());
                        canvas2.scale(im1Var.getScaleX(), im1Var.getScaleY(), im1Var.getMeasuredWidth() / 2.0f, im1Var.getMeasuredHeight() / 2.0f);
                        canvas2.translate(zv1Var.m7() / 2.0f, 0.0f);
                        im1Var.F(canvas2, true);
                        im1Var.L(canvas2, true);
                        canvas2.restore();
                    }
                }
            }
            i8++;
        }
        View view = zv1Var.d9;
        ac7 currentMessagesGroup3 = view instanceof yd2 ? ((yd2) view).getCurrentMessagesGroup() : null;
        int i12 = 0;
        while (i12 < 3) {
            ArrayList arrayList = yr1Var.m3;
            arrayList.clear();
            if (i12 != i2 || zv1Var.B0.W1) {
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt3 = zv1Var.B0.getChildAt(i13);
                    if (childAt3 instanceof yd2) {
                        yd2 yd2Var3 = (yd2) childAt3;
                        if (childAt3.getY() <= zv1Var.B0.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && yd2Var3.getVisibility() != i && (currentMessagesGroup = yd2Var3.getCurrentMessagesGroup()) != null) {
                            zb7 zb7Var = currentMessagesGroup.m;
                            int i14 = i12 == 0 ? 1 : 1;
                            if ((i12 != i14 || zb7Var.i) && ((i12 != 0 || !yd2Var3.getMessageObject().Z) && (i12 != 1 || yd2Var3.getMessageObject().Z))) {
                                boolean z5 = yd2Var3.Ra;
                                if (i12 != 2 ? !z5 : z5) {
                                    if (!arrayList.contains(currentMessagesGroup)) {
                                        zb7Var.a = 0;
                                        zb7Var.b = 0;
                                        zb7Var.c = 0;
                                        zb7Var.d = 0;
                                        zb7Var.l = false;
                                        zb7Var.k = false;
                                        zb7Var.m = yd2Var3;
                                        arrayList.add(currentMessagesGroup);
                                    }
                                    zb7Var.k = yd2Var3.V2();
                                    zb7Var.l = yd2Var3.U2();
                                    int backgroundDrawableLeft = yd2Var3.getBackgroundDrawableLeft() + yd2Var3.getLeft();
                                    int backgroundDrawableRight = yd2Var3.getBackgroundDrawableRight() + yd2Var3.getLeft();
                                    int backgroundDrawableTop = yd2Var3.getBackgroundDrawableTop() + yd2Var3.getPaddingTop() + yd2Var3.getTop();
                                    int backgroundDrawableBottom = yd2Var3.getBackgroundDrawableBottom() + yd2Var3.getPaddingTop() + yd2Var3.getTop();
                                    i6 = i;
                                    if ((yd2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= bm.M(10.0f);
                                    }
                                    int i15 = backgroundDrawableTop;
                                    if ((yd2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = bm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    int i16 = backgroundDrawableBottom;
                                    if (yd2Var3.Ra) {
                                        zb7Var.m = yd2Var3;
                                    }
                                    int i17 = zb7Var.b;
                                    if (i17 == 0 || i15 < i17) {
                                        zb7Var.b = i15;
                                    }
                                    int i18 = zb7Var.d;
                                    if (i18 == 0 || i16 > i18) {
                                        zb7Var.d = i16;
                                    }
                                    int i19 = zb7Var.a;
                                    if (i19 == 0 || backgroundDrawableLeft < i19) {
                                        zb7Var.a = backgroundDrawableLeft;
                                    }
                                    int i20 = zb7Var.c;
                                    if (i20 == 0 || backgroundDrawableRight > i20) {
                                        zb7Var.c = backgroundDrawableRight;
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
                    ac7 ac7Var5 = (ac7) arrayList.get(i21);
                    zb7 zb7Var2 = ac7Var5.m;
                    ArrayList arrayList2 = ac7Var5.d;
                    float W1 = zb7Var2.m.W1(true);
                    float f5 = zb7Var2.a + W1 + zb7Var2.e;
                    float f6 = zb7Var2.b + zb7Var2.f;
                    float f7 = zb7Var2.g + zb7Var2.c + W1;
                    float f8 = zb7Var2.d + zb7Var2.h;
                    if (!zb7Var2.j) {
                        f6 += zb7Var2.m.getTranslationY();
                        f8 += zb7Var2.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > bm.M(20.0f) + zv1Var.B0.getMeasuredHeight()) {
                        f8 = bm.M(20.0f) + zv1Var.B0.getMeasuredHeight();
                    }
                    boolean z6 = (zb7Var2.m.getScaleX() == 1.0f && zb7Var2.m.getScaleY() == 1.0f) ? false : true;
                    if (z6) {
                        canvas2.save();
                        i4 = i21;
                        ac7Var = ac7Var5;
                        float f10 = f;
                        i5 = i12;
                        canvas2.scale(zb7Var2.m.getScaleX(), zb7Var2.m.getScaleY(), xr1.y(f7, f5, f10, f5), xr1.y(f8, f9, f10, f9));
                    } else {
                        i4 = i21;
                        ac7Var = ac7Var5;
                        i5 = i12;
                    }
                    int size = arrayList2.size();
                    int i22 = 0;
                    while (true) {
                        if (i22 >= size) {
                            z = true;
                            break;
                        }
                        fc7 fc7Var = (fc7) arrayList2.get(i22);
                        int i23 = i22;
                        if (zv1Var.p6[fc7.E0(fc7Var.k) == zv1Var.m6 ? (char) 0 : (char) 1].indexOfKey(fc7Var.i1()) < 0) {
                            z = false;
                            break;
                        }
                        i22 = i23 + 1;
                    }
                    float f11 = f8;
                    zv1 zv1Var2 = zv1Var;
                    ac7 ac7Var6 = ac7Var;
                    zb7Var2.m.K0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, zb7Var2.k, zb7Var2.l, z, 0);
                    if (ac7Var6 != currentMessagesGroup3) {
                        zb7Var2.m = null;
                    }
                    zb7Var2.o = ac7Var6.c;
                    if (z6) {
                        canvas.restore();
                        for (int i24 = 0; i24 < childCount; i24++) {
                            View childAt4 = zv1Var2.B0.getChildAt(i24);
                            if (childAt4 instanceof yd2) {
                                yd2 yd2Var4 = (yd2) childAt4;
                                if (yd2Var4.getCurrentMessagesGroup() == ac7Var6) {
                                    int left = yd2Var4.getLeft();
                                    int top = yd2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    canvas2 = canvas;
                    i21 = i4 + 1;
                    zv1Var = zv1Var2;
                    i12 = i5;
                    f = 2.0f;
                }
            } else {
                i3 = i;
            }
            i12++;
            yr1Var = this;
            canvas2 = canvas;
            zv1Var = zv1Var;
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
        ArrayList arrayList3 = this.i3;
        int size = arrayList3.size();
        zv1 zv1Var = this.G3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                yd2 yd2Var = (yd2) arrayList3.get(i);
                if (!zv1Var.Wa(yd2Var, rectF)) {
                    canvas.save();
                    canvas.translate(yd2Var.W1(false) + yd2Var.getLeft(), yd2Var.getY() + yd2Var.getPaddingTop());
                    yd2Var.z1(yd2Var.a() ? yd2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.j3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                yd2 yd2Var2 = (yd2) arrayList4.get(i2);
                if (!zv1Var.Wa(yd2Var2, rectF)) {
                    float W1 = yd2Var2.W1(false) + yd2Var2.getLeft();
                    float y = yd2Var2.getY() + yd2Var2.getPaddingTop();
                    float alpha = yd2Var2.a() ? yd2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(W1, y);
                    yd2Var2.setInvalidatesParent(true);
                    yd2Var2.h1(canvas, alpha);
                    yd2Var2.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.k3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            int i3 = 0;
            while (i3 < size3) {
                yd2 yd2Var3 = (yd2) arrayList5.get(i3);
                if (zv1Var.Wa(yd2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (yd2Var3.getCurrentPosition() == null || (yd2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = yd2Var3.a() ? yd2Var3.getAlpha() : 1.0f;
                    float W12 = yd2Var3.W1(z2) + yd2Var3.getLeft();
                    float y2 = yd2Var3.getY() + yd2Var3.getPaddingTop();
                    canvas.save();
                    ac7 currentMessagesGroup = yd2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        zb7 zb7Var = currentMessagesGroup.m;
                        if (zb7Var.j) {
                            float W13 = yd2Var3.W1(z);
                            float f2 = zb7Var.a + W13 + zb7Var.e;
                            arrayList2 = arrayList5;
                            float f3 = zb7Var.b + zb7Var.f;
                            float f4 = zb7Var.c + W13 + zb7Var.g;
                            float f5 = zb7Var.d + zb7Var.h;
                            if (!zb7Var.j) {
                                f3 += yd2Var3.getTranslationY();
                                f5 += yd2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + bm.M(8.0f), f3 + bm.M(8.0f), f4 - bm.M(8.0f), f5 - bm.M(8.0f));
                            if (yd2Var3.getTransitionParams().w0) {
                                canvas.translate(W12, y2);
                                yd2Var3.setInvalidatesParent(true);
                                yd2Var3.Q0(alpha2, canvas, z3);
                                yd2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (yd2Var3.getTransitionParams().w0) {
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
        ArrayList arrayList6 = this.l3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            int i4 = 0;
            while (i4 < size4) {
                yd2 yd2Var4 = (yd2) arrayList6.get(i4);
                if (zv1Var.Wa(yd2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = yd2Var4.getCurrentPosition() != null && (yd2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = yd2Var4.a() ? yd2Var4.getAlpha() : 1.0f;
                    float W14 = yd2Var4.W1(false) + yd2Var4.getLeft();
                    float y3 = yd2Var4.getY() + yd2Var4.getPaddingTop();
                    canvas.save();
                    ac7 currentMessagesGroup2 = yd2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        zb7 zb7Var2 = currentMessagesGroup2.m;
                        if (zb7Var2.j) {
                            float W15 = yd2Var4.W1(true);
                            float f6 = zb7Var2.a + W15 + zb7Var2.e;
                            float f7 = zb7Var2.b + zb7Var2.f;
                            float f8 = zb7Var2.c + W15 + zb7Var2.g;
                            arrayList = arrayList6;
                            float f9 = zb7Var2.d + zb7Var2.h;
                            if (!zb7Var2.j) {
                                f7 += yd2Var4.getTranslationY();
                                f9 += yd2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + bm.M(f), f7 + bm.M(f), f8 - bm.M(f), f9 - bm.M(f));
                            if (!z4 && yd2Var4.getTransitionParams().w0) {
                                canvas.translate(W14, y3);
                                yd2Var4.setInvalidatesParent(true);
                                yd2Var4.q1(canvas, alpha3, null);
                                yd2Var4.V0(canvas, alpha3);
                                yd2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(W14, y3);
                        yd2Var4.setInvalidatesParent(true);
                        yd2Var4.q1(canvas, alpha3, null);
                        yd2Var4.V0(canvas, alpha3);
                        yd2Var4.setInvalidatesParent(false);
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
        zv1 zv1Var = this.G3;
        if (!z || (velocityTracker = zv1Var.F9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = zv1Var.F9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = zv1Var.F9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            zv1Var.F9 = null;
        }
        zv1Var.C9 = false;
        zv1Var.D0.R = true;
        ldc ldcVar = zv1Var.o0;
        if (ldcVar != null) {
            ldcVar.settle(f);
        }
    }

    public final void K1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        ac7 S6;
        fc7 fc7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        zv1 zv1Var = this.G3;
        if (motionEvent != null) {
            zv1Var.S4 = true;
        }
        if (zv1Var.j8() && zv1Var.z9 == null) {
            if (motionEvent == null) {
                if (zv1Var.C9) {
                    J1(false);
                }
                zv1Var.B9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) zv1Var).inPreviewMode;
                    boolean z3 = (z2 || zv1Var.y7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    zv1Var.B9 = z3;
                    if (z3) {
                        zv1Var.C9 = false;
                        zv1Var.D9 = motionEvent.getX();
                        zv1Var.E9 = motionEvent.getY();
                        VelocityTracker velocityTracker = zv1Var.F9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        zv1Var.F9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    zv1Var.C9 = false;
                } else if (zv1Var.B9 || zv1Var.C9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (zv1Var.C9) {
                                VelocityTracker velocityTracker2 = zv1Var.F9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                J1(actionMasked == 1);
                            }
                            zv1Var.B9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = zv1Var.F9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - zv1Var.D9;
                    float abs = Math.abs(motionEvent.getY() - zv1Var.E9);
                    if (!zv1Var.B9 || zv1Var.C9 || getScrollState() != 0 || x > (-bm.d1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || zv1Var.B6() == null) {
                        if (zv1Var.C9) {
                            zv1Var.o0.setProgress((-(motionEvent.getX() - zv1Var.D9)) / zv1Var.o0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    zv1Var.D0.R = false;
                    zv1Var.B9 = false;
                    zv1Var.C9 = true;
                    zv1Var.D9 = motionEvent.getX();
                    ldc ldcVar = zv1Var.o0;
                    ValueAnimator valueAnimator = ldcVar.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ldcVar.K = null;
                    }
                    bm.x1(zv1Var.n1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !zv1Var.G9 && !zv1Var.A9 && zv1Var.z9 == null) {
            z = ((e) zv1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof yd2)) {
                    if (!(pressedChildView instanceof li2)) {
                        return;
                    }
                    li2 li2Var = (li2) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!li2Var.l0()) {
                        return;
                    }
                    x2d x2dVar = li2Var.E0;
                    float f = (x2 - li2Var.z0) - (li2Var.J / 2.0f);
                    float paddingTop = (y - li2Var.A0) - li2Var.getPaddingTop();
                    w2d w2dVar = x2dVar.m;
                    if (w2dVar != null && w2dVar.n && x2dVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (zv1Var.z9 != null) {
                    zv1Var.Dc(0.0f);
                }
                zv1Var.z9 = pressedChildView;
                fc7 a = hae.a(pressedChildView);
                boolean N4 = zv1Var.N4(a);
                int i = zv1Var.h4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || zv1Var.t4 != zv1Var.getUserConfig().e())) || (((arrayList = zv1Var.q4) != null && arrayList.contains(a)) || ((zv1Var.Y6(a) == 1 && (fc7.E0(a.k) == zv1Var.e7 || a.y5())) || ((zv1Var.h == null && a.i1() < 0) || (((chat2 = zv1Var.e) != null && bf2.c0(chat2) && !N4) || zv1Var.y7() || (fc7.m3(a.k) && a.X3())))))) {
                    zv1Var.Dc(0.0f);
                    zv1Var.z9 = null;
                    return;
                } else {
                    this.p3 = motionEvent.getPointerId(0);
                    zv1Var.A9 = true;
                    this.n3 = (int) motionEvent.getX();
                    this.o3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (zv1Var.z9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.p3) {
            int max = Math.max(bm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.n3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.o3);
            if (getScrollState() == 0 && zv1Var.A9 && !zv1Var.G9 && max <= (-bm.d1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                zv1Var.z9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                zv1Var.D0.R = false;
                zv1Var.A9 = false;
                zv1Var.G9 = true;
                this.n3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (zv1Var.G9) {
                if (Math.abs(max) < bm.M(50.0f)) {
                    this.t3 = false;
                } else if (!this.t3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.t3 = true;
                }
                float f2 = max;
                zv1Var.Dc(f2);
                fc7 a2 = hae.a(zv1Var.z9);
                if (a2 != null && (a2.q4() || fc7.V4(a2.k))) {
                    zv1Var.Ad(false, false);
                }
                View view = zv1Var.z9;
                if (view instanceof yd2) {
                    L1((yd2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (zv1Var.z9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.p3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = zv1Var.z9;
                if (Math.abs(view2 instanceof yd2 ? ((yd2) view2).W1(false) : view2 instanceof li2 ? ((li2) view2).getWalletSlidingOffset() : 0.0f) >= bm.M(50.0f)) {
                    fc7 a3 = hae.a(zv1Var.z9);
                    boolean N42 = zv1Var.N4(a3);
                    ts1 ts1Var = zv1Var.e1;
                    if ((ts1Var == null || ts1Var.getVisibility() != 0 || ((zv1Var.Y0 && N42) || a3.Y1)) && ((chat = zv1Var.e) == null || ((!bf2.r0(chat) || zv1Var.i8()) && ((!bf2.T(zv1Var.e) || bf2.w(5, zv1Var.e) || zv1Var.e.megagroup) && bf2.n(zv1Var.e))))) {
                        zv1Var.fc(hae.a(zv1Var.z9));
                    } else {
                        if (a3.g1() != 0 && (S6 = zv1Var.S6(a3.g1())) != null && (fc7Var = S6.h) != null) {
                            a3 = fc7Var;
                        }
                        zv1Var.G5 = a3;
                        Bundle j = ho4.j(3, "onlySelect", "dialogsType", true);
                        j.putBoolean("quote", true);
                        j.putBoolean("reply_to", true);
                        zv1Var.Va(j, a3);
                        j.putInt("messagesCount", 1);
                        j.putBoolean("canSelectTopics", true);
                        om3 om3Var = new om3(j);
                        om3Var.E2 = zv1Var;
                        zv1Var.presentFragment(om3Var);
                    }
                }
            }
            View view3 = zv1Var.z9;
            float slidingOffsetX = view3 instanceof yd2 ? ((yd2) view3).getSlidingOffsetX() : view3 instanceof li2 ? ((li2) view3).getWalletSlidingOffset() : 0.0f;
            this.s3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                zv1Var.z9 = null;
            }
            this.q3 = System.currentTimeMillis();
            this.r3 = 0.0f;
            invalidate();
            zv1Var.A9 = false;
            zv1Var.G9 = false;
            zv1Var.D0.R = true;
        }
    }

    public final void L1(yd2 yd2Var, float f) {
        ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != yd2Var && (childAt instanceof yd2)) {
                yd2 yd2Var2 = (yd2) childAt;
                if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    yd2Var2.setSlidingOffset(f);
                    yd2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // bi9
    public final boolean M0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.G3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zv1 zv1Var = this.G3;
        zv1Var.N8 = null;
        canvas.save();
        this.F1.setEmpty();
        if (zv1Var.ra != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-zv1Var.ra) - (zv1Var.ya != 0.0f ? (zv1Var.B0.getMeasuredHeight() - zv1Var.ra) * zv1Var.ya : 0.0f);
            zv1Var.db = measuredHeight;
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
    
        if ((java.lang.System.currentTimeMillis() - r2.g7) <= 200) goto L8;
     */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(android.graphics.Canvas r42) {
        /*
            Method dump skipped, instructions count: 1240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yr1.draw(android.graphics.Canvas):void");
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
    /* JADX WARN: Type inference failed for: r0v45, types: [mr5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [mr5] */
    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 yd2Var;
        boolean z;
        int i;
        yd2 yd2Var2;
        im1 im1Var;
        int i2;
        ac7 ac7Var;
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
        ac7 ac7Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        int i4;
        byte b3;
        fc7 fc7Var;
        zv1 zv1Var = this.G3;
        if (zv1Var.f8()) {
            invalidate();
        }
        boolean z8 = view == zv1Var.d9;
        if (view instanceof yd2) {
            yd2Var = (yd2) view;
            z = yd2Var.Ab.x0;
        } else {
            yd2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof yd2) {
            yd2Var2 = (yd2) view;
            if (zv1Var.G6.contains(yd2Var2)) {
                z8 = true;
            }
            xb7 currentPosition = yd2Var2.getCurrentPosition();
            ac7Var = yd2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i5 = currentPosition.e;
                int i6 = currentPosition.i;
                if (i5 != i6 && i6 == 1000 && currentPosition.m == null && ac7Var.b) {
                    i = yd2Var2.getBackgroundDrawableLeft();
                    i4 = 0;
                    b3 = yd2Var2.M1;
                    if (b3 != 7) {
                    }
                    zv1Var.N8 = yd2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    i2 = i4;
                    im1Var = null;
                } else if (currentPosition.m != null) {
                    i4 = view.getBottom() - bm.M((yd2Var2.U2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = yd2Var2.M1;
                    if ((b3 != 7 || b3 == 4) && (fc7Var = yd2Var2.T5) != null && fc7Var.D != 5 && MediaController.y().H(yd2Var2.T5)) {
                        zv1Var.N8 = yd2Var2;
                    }
                    if (!z8) {
                        View view2 = zv1Var.d9;
                        if (view2 instanceof yd2) {
                            yd2 yd2Var3 = (yd2) view2;
                            if (yd2Var3.getCurrentMessagesGroup() != null && yd2Var3.getCurrentMessagesGroup() == ac7Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        yd2Var2.getPhotoImage().getClass();
                    }
                    i2 = i4;
                    im1Var = null;
                }
            }
            i = 0;
            i4 = 0;
            b3 = yd2Var2.M1;
            if (b3 != 7) {
            }
            zv1Var.N8 = yd2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            i2 = i4;
            im1Var = null;
        } else {
            if (view instanceof im1) {
                im1Var = (im1) view;
                i = 0;
                yd2Var2 = null;
            } else {
                i = 0;
                yd2Var2 = null;
                im1Var = null;
            }
            i2 = 0;
            ac7Var = null;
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
            boolean z9 = (yd2Var2 == null || yd2Var2.Ab.w1 || ac7Var == null || !ac7Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float W1 = yd2Var2.W1(true);
                zb7 zb7Var = ac7Var.m;
                z2 = true;
                float f6 = zb7Var.c + W1;
                f = 0.0f;
                canvas.clipRect(zb7Var.a + W1 + zb7Var.e + bm.M(4.0f), zb7Var.b + zb7Var.f + bm.M(4.0f), (f6 + zb7Var.g) - bm.M(4.0f), (zb7Var.d + zb7Var.h) - bm.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (yd2Var2 != null) {
                fe2 fe2Var = yd2Var2.Ab;
                if (fe2Var.w1) {
                    canvas.save();
                    canvas.translate(yd2Var2.getX(), yd2Var2.getY());
                    yd2Var2.d1(canvas);
                    canvas.restore();
                    z3 = fe2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (yd2Var2 == null && yd2Var2.s2()) {
                    canvas.save();
                    canvas.translate(yd2Var2.getX(), yd2Var2.getPaddingTopAnimated() + yd2Var2.getY());
                    yd2Var2.i1(canvas);
                    canvas.restore();
                } else if (im1Var != null) {
                    canvas.save();
                    canvas.translate(im1Var.getX(), im1Var.getY());
                    im1Var.K(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (yd2Var2 == null) {
            }
            if (im1Var != null) {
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
        if (yd2Var2 != null) {
            yd2Var2.S0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (yd2Var2 != null) {
            fc7 messageObject = yd2Var2.getMessageObject();
            xb7 currentPosition2 = yd2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || yd2Var2.getTransitionParams().D0 || yd2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & yd2Var2.B()) != 0) {
                                this.k3.add(yd2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i7 = currentPosition2.l;
                                if ((i7 & 8) != 0) {
                                }
                            }
                            this.l3.add(yd2Var2);
                        }
                        if (zv1Var.M8 != null && ((messageObject.q4() || fc7.V4(messageObject.k)) && !messageObject.d5() && MediaController.y().H(messageObject))) {
                            ImageReceiver photoImage = yd2Var2.getPhotoImage();
                            x = yd2Var2.getX() + photoImage.L0;
                            y = (zv1Var.B0.getY() + ((yd2Var2.getY() + yd2Var2.getPaddingTop()) + photoImage.M0)) - zv1Var.M8.getTop();
                            if (zv1Var.M8.getTranslationX() == x || zv1Var.M8.getTranslationY() != y) {
                                zv1Var.M8.setTranslationX(x);
                                zv1Var.M8.setTranslationY(y);
                                zv1Var.fragmentView.invalidate();
                                zv1Var.M8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.i3.add(yd2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && yd2Var2.r2()) {
                    this.j3.add(yd2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.k3.add(yd2Var2);
                if (currentPosition2 != null) {
                }
                this.l3.add(yd2Var2);
                if (zv1Var.M8 != null) {
                    ImageReceiver photoImage2 = yd2Var2.getPhotoImage();
                    x = yd2Var2.getX() + photoImage2.L0;
                    y = (zv1Var.B0.getY() + ((yd2Var2.getY() + yd2Var2.getPaddingTop()) + photoImage2.M0)) - zv1Var.M8.getTop();
                    if (zv1Var.M8.getTranslationX() == x) {
                    }
                    zv1Var.M8.setTranslationX(x);
                    zv1Var.M8.setTranslationY(y);
                    zv1Var.fragmentView.invalidate();
                    zv1Var.M8.invalidate();
                }
            }
        }
        if (yd2Var != null) {
            fc7 messageObject2 = yd2Var.getMessageObject();
            xb7 currentPosition3 = yd2Var.getCurrentPosition();
            ImageReceiver avatarImage = yd2Var.getAvatarImage();
            if (avatarImage != null && zv1Var.l7() < 1.0f) {
                ac7 s7 = zv1Var.s7(messageObject2);
                if (!yd2Var.getMessageObject().Z) {
                    zv1Var.B0.getClass();
                    if (RecyclerView.U(view) != -1) {
                        z5 = z2;
                        z6 = (!zv1Var.B0.W1 || (s7 != null && s7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (yd2Var.l()) {
                            if (yd2Var.Ra) {
                                b2 = ((SparseArray) zv1Var.s9.j).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) zv1Var.s9.j).keyAt(b2);
                                }
                            } else {
                                b2 = zv1Var.B0.W(view).b();
                            }
                            if (b2 >= 0) {
                                if (s7 != null) {
                                    ArrayList arrayList = s7.e;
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
                                                if (((xb7) arrayList.get(i8)).c > currentPosition3.d) {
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
                                        if (yd2Var.Ra) {
                                            if (zv1Var.B0.N(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.t0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) zv1Var.s9.j).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.t0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (yd2Var2.getLayoutHeight() + yd2Var2.getTransitionParams().j0 + ((int) (yd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = zv1Var.B0.getMeasuredHeight() - zv1Var.B0.getPaddingBottom();
                                        boolean z10 = ((!yd2Var.n1 || yd2Var.o1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!yd2Var.W2() || yd2Var.getTransitionParams().l2) {
                                            if (yd2Var.getTransitionParams().l2) {
                                                float f7 = yd2Var.getTransitionParams().L1;
                                                if (!yd2Var.W2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) ho4.z(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (yd2Var.i()) {
                                            if (yd2Var.Ra) {
                                                b = ((SparseArray) zv1Var.s9.j).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) zv1Var.s9.j).keyAt(b);
                                                }
                                            } else {
                                                b = zv1Var.B0.W(view).b();
                                            }
                                            if (b >= 0) {
                                                int i9 = b;
                                                float f8 = checkBoxTranslation;
                                                yd2 yd2Var4 = yd2Var;
                                                int i10 = 0;
                                                while (i10 < 20) {
                                                    i10++;
                                                    if (s7 != null) {
                                                        ArrayList arrayList2 = s7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            ac7Var2 = s7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i9 = i9 + indexOf2 + 1;
                                                            } else {
                                                                i9++;
                                                                for (int i11 = indexOf2 - 1; i11 >= 0 && ((xb7) arrayList2.get(i11)).d >= currentPosition3.c; i11--) {
                                                                    i9++;
                                                                }
                                                            }
                                                            if (!yd2Var4.k()) {
                                                                ?? r02 = (View) ((SparseArray) zv1Var.s9.j).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof mr5)) {
                                                                    break;
                                                                }
                                                                r0 = (mr5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.i()) {
                                                                    yd2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                yd2Var4 = r0;
                                                                s7 = ac7Var2;
                                                            } else {
                                                                cj9 N = zv1Var.B0.N(i9);
                                                                if (N == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = N.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof yd2)) {
                                                                    break;
                                                                }
                                                                r0 = (mr5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.i()) {
                                                                    yd2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                yd2Var4 = r0;
                                                                s7 = ac7Var2;
                                                            }
                                                        }
                                                    }
                                                    ac7Var2 = s7;
                                                    i9++;
                                                    if (!yd2Var4.k()) {
                                                    }
                                                }
                                                yd2Var = yd2Var4;
                                                checkBoxTranslation = f8;
                                            }
                                        }
                                        if (layoutHeight - bm.M(48.0f) < paddingTop) {
                                            layoutHeight = bm.M(48.0f) + paddingTop;
                                        }
                                        if (!yd2Var.l()) {
                                            int bottom = z6 ? view.getBottom() : (int) (yd2Var.getDeltaBottom() + yd2Var.getY() + yd2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (yd2Var instanceof yd2) {
                                            yd2 yd2Var5 = yd2Var;
                                            if (yd2Var5.getCurrentMessagesGroup() != null && yd2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - yd2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.M0 = layoutHeight - bm.M(44.0f);
                                        }
                                        if (yd2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - zv1Var.l7());
                                        } else {
                                            avatarImage.setAlpha(yd2Var.getAlpha() * (1.0f - zv1Var.l7()));
                                            canvas.scale(yd2Var.getScaleX(), yd2Var.getScaleY(), yd2Var.getPivotX() + yd2Var.getX(), yd2Var.getY() + (yd2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.t0(z2, false);
                                        }
                                        if (zv1Var.l7() <= 0.0f) {
                                            canvas.scale(f5 - zv1Var.l7(), f5 - zv1Var.l7(), avatarImage.v(), avatarImage.w());
                                            f3 = 0.0f;
                                            canvas.translate(zv1Var.l7() * bm.M(24.0f), 0.0f);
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
                                if (yd2Var.Ra) {
                                }
                                checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                                layoutHeight = (int) (yd2Var2.getLayoutHeight() + yd2Var2.getTransitionParams().j0 + ((int) (yd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = zv1Var.B0.getMeasuredHeight() - zv1Var.B0.getPaddingBottom();
                                if (yd2Var.n1) {
                                }
                                if (yd2Var.W2()) {
                                }
                                if (yd2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (yd2Var.i()) {
                                }
                                if (layoutHeight - bm.M(48.0f) < paddingTop) {
                                }
                                if (!yd2Var.l()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (yd2Var instanceof yd2) {
                                }
                                if (z7) {
                                }
                                if (yd2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (zv1Var.l7() <= 0.0f) {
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
                        checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                        layoutHeight = (int) (yd2Var2.getLayoutHeight() + yd2Var2.getTransitionParams().j0 + ((int) (yd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = zv1Var.B0.getMeasuredHeight() - zv1Var.B0.getPaddingBottom();
                        if (yd2Var.n1) {
                        }
                        if (yd2Var.W2()) {
                        }
                        if (yd2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (yd2Var.i()) {
                        }
                        if (layoutHeight - bm.M(48.0f) < paddingTop) {
                        }
                        if (!yd2Var.l()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (yd2Var instanceof yd2) {
                        }
                        if (z7) {
                        }
                        if (yd2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (zv1Var.l7() <= 0.0f) {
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
                if (zv1Var.B0.W1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (yd2Var.l()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = yd2Var.getCheckBoxTranslation() + yd2Var.getSlidingOffsetX();
                layoutHeight = (int) (yd2Var2.getLayoutHeight() + yd2Var2.getTransitionParams().j0 + ((int) (yd2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = zv1Var.B0.getMeasuredHeight() - zv1Var.B0.getPaddingBottom();
                if (yd2Var.n1) {
                }
                if (yd2Var.W2()) {
                }
                if (yd2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (yd2Var.i()) {
                }
                if (layoutHeight - bm.M(48.0f) < paddingTop) {
                }
                if (!yd2Var.l()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (yd2Var instanceof yd2) {
                }
                if (z7) {
                }
                if (yd2Var.a()) {
                }
                if (z7) {
                }
                if (zv1Var.l7() <= 0.0f) {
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
    
        if (r3.J != r12.id) goto L167;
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
        hf2 hf2Var;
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
        yr1 yr1Var;
        zv1 zv1Var;
        float f7;
        float f8;
        float f9;
        float f10;
        wja wjaVar;
        float f11;
        Paint paint;
        int i6;
        int i7;
        float f12;
        Drawable drawable;
        float f13;
        super.onDraw(canvas);
        zv1 zv1Var2 = this.G3;
        View view = zv1Var2.z9;
        if (view != null) {
            float slidingOffsetX = view instanceof yd2 ? ((yd2) view).getSlidingOffsetX() : view instanceof li2 ? ((li2) view).getWalletSlidingOffset() : 0.0f;
            if (!zv1Var2.A9 && !zv1Var2.G9 && this.s3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.q3) / 180.0f) + this.r3;
                this.r3 = f14;
                if (f14 > 1.0f) {
                    this.r3 = 1.0f;
                    f14 = 1.0f;
                }
                this.q3 = currentTimeMillis;
                float interpolation = (1.0f - bm.F.getInterpolation(f14)) * this.s3;
                if (interpolation == 0.0f) {
                    this.s3 = 0.0f;
                }
                View view2 = zv1Var2.z9;
                if (view2 instanceof yd2) {
                    L1((yd2) view2, interpolation);
                }
                zv1Var2.Dc(interpolation);
                fc7 a = hae.a(zv1Var2.z9);
                if (a != null && (a.q4() || fc7.V4(a.k))) {
                    zv1Var2.Ad(false, false);
                }
                float f15 = this.r3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    zv1Var2.Dc(0.0f);
                    zv1Var2.z9 = null;
                }
                invalidate();
            }
            if (zv1Var2.z9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                to4 to4Var = this.y3;
                float f16 = to4Var.a;
                float f17 = this.u3;
                float f18 = f16 / f17;
                if (f18 > 1.0f) {
                    this.C3 = true;
                }
                View view3 = zv1Var2.z9;
                float W1 = view3 instanceof yd2 ? ((yd2) view3).W1(false) : view3 instanceof li2 ? ((li2) view3).getWalletSlidingOffset() : 0.0f;
                to4 to4Var2 = this.w3;
                float f19 = to4Var2.a;
                f3 = 255.0f;
                to4 to4Var3 = this.A3;
                f4 = 2.0f;
                l1b l1bVar = this.B3;
                l1b l1bVar2 = this.z3;
                if (f19 == 0.0f) {
                    l1bVar2.d();
                    zv1Var = zv1Var2;
                    i = 2;
                    l1bVar2.m.i = 0.0d;
                    to4Var.a = 0.0f;
                    l1bVar.d();
                    l1bVar.m.i = 0.0d;
                    to4Var3.a = 0.0f;
                    this.C3 = false;
                } else {
                    zv1Var = zv1Var2;
                    i = 2;
                }
                float a2 = ((float) l1bVar2.m.i) != f17 ? t7f.a(((-W1) - bm.M(20.0f)) / bm.M(30.0f), 0.0f, 1.0f) : 1.0f;
                if (a2 == 1.0f) {
                    m1b m1bVar = l1bVar2.m;
                    f7 = 20.0f;
                    f8 = a2;
                    if (((float) m1bVar.i) != f17) {
                        double d = f17;
                        m1bVar.i = d;
                        l1bVar2.h();
                        l1bVar.m.i = d;
                        l1bVar.h();
                    }
                } else {
                    f7 = 20.0f;
                    f8 = a2;
                }
                float f20 = W1 <= ((float) (-bm.M(f7))) ? f17 : 0.0f;
                l1b l1bVar3 = this.x3;
                m1b m1bVar2 = l1bVar3.m;
                if (f20 != ((float) m1bVar2.i)) {
                    m1bVar2.i = f20;
                    if (!l1bVar3.f) {
                        l1bVar3.h();
                    }
                }
                float f21 = to4Var2.a / f17;
                zv1Var2 = zv1Var;
                fc7 a3 = hae.a(zv1Var2.z9);
                float measuredWidth = (W1 * ((a3 == null || !a3.X3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (zv1Var2.z9.getMeasuredHeight() / 2.0f) + zv1Var2.z9.getTop();
                if (this.C3) {
                    f10 = f18;
                    f9 = 0.0f;
                } else {
                    f9 = 1.0f - f18;
                    f10 = f21;
                }
                float measuredWidth2 = getMeasuredWidth();
                float backgroundSizeY = zv1Var2.n1.getBackgroundSizeY();
                float j7 = zv1Var2.j7(0.0f);
                wja wjaVar2 = this.g3;
                wjaVar2.c(measuredWidth2, backgroundSizeY, 0.0f, j7);
                Paint paint2 = this.v3;
                if (f21 != 0.0f) {
                    RectF rectF = bm.P;
                    f = 1.0f;
                    f2 = 0.0f;
                    rectF.set((int) ((paint2.getStrokeWidth() / 2.0f) + (measuredWidth - (bm.M(16.0f) * f10))), (int) ((paint2.getStrokeWidth() / 2.0f) + (measuredHeight - (bm.M(16.0f) * f10))), (int) (((bm.M(16.0f) * f10) + measuredWidth) - (paint2.getStrokeWidth() / 2.0f)), (int) (((bm.M(16.0f) * f10) + measuredHeight) - (paint2.getStrokeWidth() / 2.0f)));
                    if (f18 == 0.0f) {
                        wjaVar2.a(paint2, f21);
                        f11 = f17;
                        wjaVar = wjaVar2;
                        paint = paint2;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF, -90.0f, 360.0f * f8, false, paint);
                        RectF rectF2 = bm.P;
                        rectF2.set((int) (measuredWidth - (bm.M(16.0f) * f10)), (int) (measuredHeight - (bm.M(16.0f) * f10)), (int) ((bm.M(16.0f) * f10) + measuredWidth), (int) ((bm.M(16.0f) * f10) + measuredHeight));
                        this.D3.rewind();
                        Path.Direction direction = Path.Direction.CW;
                        this.D3.addRoundRect(rectF2, bm.M(16.0f) * f10, bm.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.D3, wjaVar.b(0.6f * f21 * f8, 1));
                        i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                        if (i6 == 0) {
                            i7 = i6;
                            rectF2.set((int) (measuredWidth - (bm.M(16.0f) * f9)), (int) (measuredHeight - (bm.M(16.0f) * f9)), (int) ((bm.M(16.0f) * f9) + measuredWidth), (int) ((bm.M(16.0f) * f9) + measuredHeight));
                            this.D3.rewind();
                            this.D3.addRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), direction);
                            canvas2.save();
                            canvas2.clipPath(this.D3, Region.Op.DIFFERENCE);
                        } else {
                            i7 = i6;
                        }
                        rectF2.set((int) (measuredWidth - (bm.M(16.0f) * f10)), (int) (measuredHeight - (bm.M(16.0f) * f10)), (int) ((bm.M(16.0f) * f10) + measuredWidth), (int) ((bm.M(16.0f) * f10) + measuredHeight));
                        this.D3.rewind();
                        this.D3.addRoundRect(rectF2, bm.M(16.0f) * f10, bm.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.D3, wjaVar.b(0.4f * f21, 1));
                        if (i7 != 0) {
                            canvas2.restore();
                        }
                        f12 = to4Var3.a / f11;
                        if (f12 != f2 && f12 != f) {
                            float f22 = f12 + f;
                            float strokeWidth = paint.getStrokeWidth();
                            f13 = (f - f12) * strokeWidth;
                            if (f13 != f2) {
                                rectF2.set((int) ((measuredWidth - (bm.M(16.0f) * f22)) + f13), (int) ((measuredHeight - (bm.M(16.0f) * f22)) + f13), (int) (((bm.M(16.0f) * f22) + measuredWidth) - f13), (int) (((bm.M(16.0f) * f22) + measuredHeight) - f13));
                                wjaVar.a(paint, f21);
                                paint.setStrokeWidth(f13);
                                canvas2.drawRoundRect(rectF2, bm.M(16.0f) * f22, bm.M(16.0f) * f22, paint);
                                paint.setStrokeWidth(strokeWidth);
                            }
                        }
                        int i8 = (int) (f21 * 255.0f);
                        k0c k0cVar = this.o2;
                        drawable = k0cVar == null ? k0cVar.getDrawable("drawableReplyIcon") : null;
                        if (drawable == null) {
                            drawable = p0c.Q0("drawableReplyIcon");
                        }
                        drawable.setAlpha(i8);
                        drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                        drawable.draw(canvas2);
                        drawable.setAlpha(xw7.d4);
                        if (zv1Var2.ra != f2 || zv1Var2.isInPreviewMode() || zv1Var2.tb || (i2 = zv1Var2.h4) == 3 || i2 == 1) {
                            hf2Var = zv1Var2.ta;
                            if (hf2Var != null) {
                                hf2Var.P = 0.0f;
                                hf2Var.O = false;
                                return;
                            }
                            return;
                        }
                        canvas2.save();
                        if (zv1Var2.ya != f2) {
                            float measuredHeight2 = zv1Var2.B0.getMeasuredHeight() - zv1Var2.ra;
                            zv1 zv1Var3 = zv1Var2.xa;
                            f5 = (measuredHeight2 + (zv1Var3 == null ? f2 : zv1Var3.sa)) * zv1Var2.ya;
                        } else {
                            f5 = f2;
                        }
                        float measuredHeight3 = (getMeasuredHeight() - zv1Var2.fb) - f5;
                        canvas2.translate(f2, measuredHeight3);
                        if (zv1Var2.ta == null) {
                            i5 = ((e) zv1Var2).currentAccount;
                            hf2 hf2Var2 = new hf2(i5, zv1Var2.fragmentView, zv1Var2.m6, zv1Var2.Ya, zv1Var2.Za, zv1Var2.c(), zv1Var2.Ia);
                            zv1Var2.ta = hf2Var2;
                            hf2Var2.T = zv1Var2.Fd.e;
                            ArrayList arrayList = zv1Var2.fc;
                            if (arrayList == null || arrayList.isEmpty()) {
                                boolean z = zv1Var2.y4;
                                hf2 hf2Var3 = zv1Var2.ta;
                                if (z) {
                                    hf2Var3.h();
                                } else {
                                    hf2Var3.f();
                                }
                            } else {
                                zv1Var2.ta.g((TLRPC.Chat) zv1Var2.fc.get(0));
                            }
                            hf2 hf2Var4 = zv1Var2.ta;
                            hf2Var4.G.H();
                            qm qmVar = hf2Var4.m0;
                            if (qmVar != null && (yr1Var = hf2Var4.b0) != null) {
                                qmVar.b(yr1Var);
                            }
                            xw7.f(hf2Var4.f0).b(hf2Var4, i);
                        }
                        hf2 hf2Var5 = zv1Var2.ta;
                        int measuredWidth3 = getMeasuredWidth() - (zv1Var2.d8() ? bm.M(71.0f) : 0);
                        ImageReceiver imageReceiver = hf2Var5.G;
                        TextPaint textPaint2 = hf2Var5.f;
                        TextPaint textPaint3 = hf2Var5.h;
                        boolean z2 = hf2Var5.Y;
                        if (measuredWidth3 == hf2Var5.c) {
                            if (!z2 || (r12 = hf2Var5.I) == null) {
                                f6 = 71.0f;
                            } else {
                                f6 = 71.0f;
                                textPaint = textPaint2;
                            }
                            float min = Math.min(f, zv1Var2.ra / bm.M(110.0f));
                            float Y1 = zv1Var2.d8() ? bm.Y1(zv1Var2.l7(), bm.M(32.0f), bm.M(f6)) : 0.0f;
                            float f23 = -(zv1Var2.r7(gec.c) + zv1Var2.V.getInputBubbleHeight() + zv1Var2.w.d() + bm.M(10.0f));
                            canvas2.translate(Y1, f23);
                            zv1Var2.ta.l0.c(getMeasuredWidth(), zv1Var2.n1.getBackgroundSizeY(), Y1, zv1Var2.j7(measuredHeight3 + f23));
                            zv1Var2.ta.a(canvas2, zv1Var2.B0, min, 1.0f - zv1Var2.ya);
                            canvas2.restore();
                            if (zv1Var2.xa != null) {
                                canvas2.saveLayerAlpha(0.0f, 0.0f, r2.B0.getMeasuredWidth(), zv1Var2.xa.B0.getMeasuredHeight(), (int) (zv1Var2.ya * f3), 31);
                                canvas2.translate(0.0f, (getMeasuredHeight() - zv1Var2.ra) - f5);
                                zv1Var2.xa.B0.draw(canvas2);
                                canvas2.restore();
                                return;
                            }
                            return;
                        }
                        f6 = 71.0f;
                        textPaint = textPaint2;
                        hf2Var5.d = bm.M(56.0f) / f4;
                        hf2Var5.c = measuredWidth3;
                        TLRPC.Chat chat = hf2Var5.H;
                        if (chat != null) {
                            M0 = chat.title;
                        } else {
                            TLRPC.TL_forumTopic tL_forumTopic = hf2Var5.I;
                            if (tL_forumTopic != null) {
                                M0 = tL_forumTopic.title;
                            } else {
                                if (z2) {
                                    i3 = 0;
                                    M0 = wi6.a0(null, null, 2131743785, pk7.u1(hf2Var5.f0).M0(Long.valueOf(-hf2Var5.j0)).title);
                                } else {
                                    i3 = 0;
                                    M0 = wi6.M0(2131743788, null);
                                }
                                int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                                hf2Var5.y = measureText;
                                int z3 = o40.z(60.0f, hf2Var5.c, measureText);
                                hf2Var5.y = z3;
                                hf2Var5.s = gcb.c(M0, textPaint, z3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z3, 1, true);
                                if (!hf2Var5.W) {
                                    M02 = wi6.M0(2131743786, null);
                                    M03 = wi6.M0(2131745919, null);
                                } else if (z2) {
                                    M02 = wi6.M0(2131743784, null);
                                    M03 = wi6.M0(2131745918, null);
                                } else {
                                    boolean z4 = hf2Var5.X;
                                    if (z4 && (i4 = hf2Var5.a) != hf2Var5.g0 && i4 != 0) {
                                        M02 = wi6.M0(2131743790, null);
                                        M03 = wi6.M0(2131745922, null);
                                    } else if (z4) {
                                        M02 = wi6.M0(2131743787, null);
                                        M03 = wi6.M0(2131745920, null);
                                    } else {
                                        M02 = wi6.M0(2131743789, null);
                                        M03 = wi6.M0(2131745921, null);
                                    }
                                }
                                int measureText2 = (int) textPaint3.measureText(M02);
                                hf2Var5.E = measureText2;
                                hf2Var5.E = o40.z(60.0f, hf2Var5.c, measureText2);
                                int i9 = hf2Var5.E;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                hf2Var5.w = new StaticLayout(M02, textPaint3, i9, alignment, 1.0f, 0.0f, false);
                                int measureText3 = (int) textPaint3.measureText(M03);
                                hf2Var5.F = measureText3;
                                hf2Var5.F = o40.z(60.0f, hf2Var5.c, measureText3);
                                hf2Var5.x = new StaticLayout(M03, textPaint3, hf2Var5.F, alignment, 1.0f, 0.0f, false);
                                imageReceiver.g0((hf2Var5.c / f4) - (bm.M(40.0f) / f4), (bm.M(12.0f) + hf2Var5.d) - (bm.M(40.0f) / f4), bm.M(40.0f), bm.M(40.0f));
                                imageReceiver.o0((int) (bm.M(40.0f) / f4));
                                hf2Var5.d0.d(bm.M(28.0f), bm.M(100.0f));
                                if (z2) {
                                    hf2Var5.J = hf2Var5.I == null ? 0L : r4.id;
                                }
                                float min2 = Math.min(f, zv1Var2.ra / bm.M(110.0f));
                                if (zv1Var2.d8()) {
                                }
                                float f232 = -(zv1Var2.r7(gec.c) + zv1Var2.V.getInputBubbleHeight() + zv1Var2.w.d() + bm.M(10.0f));
                                canvas2.translate(Y1, f232);
                                zv1Var2.ta.l0.c(getMeasuredWidth(), zv1Var2.n1.getBackgroundSizeY(), Y1, zv1Var2.j7(measuredHeight3 + f232));
                                zv1Var2.ta.a(canvas2, zv1Var2.B0, min2, 1.0f - zv1Var2.ya);
                                canvas2.restore();
                                if (zv1Var2.xa != null) {
                                }
                            }
                        }
                        i3 = 0;
                        int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                        hf2Var5.y = measureText4;
                        int z32 = o40.z(60.0f, hf2Var5.c, measureText4);
                        hf2Var5.y = z32;
                        hf2Var5.s = gcb.c(M0, textPaint, z32, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z32, 1, true);
                        if (!hf2Var5.W) {
                        }
                        int measureText22 = (int) textPaint3.measureText(M02);
                        hf2Var5.E = measureText22;
                        hf2Var5.E = o40.z(60.0f, hf2Var5.c, measureText22);
                        int i92 = hf2Var5.E;
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                        hf2Var5.w = new StaticLayout(M02, textPaint3, i92, alignment2, 1.0f, 0.0f, false);
                        int measureText32 = (int) textPaint3.measureText(M03);
                        hf2Var5.F = measureText32;
                        hf2Var5.F = o40.z(60.0f, hf2Var5.c, measureText32);
                        hf2Var5.x = new StaticLayout(M03, textPaint3, hf2Var5.F, alignment2, 1.0f, 0.0f, false);
                        imageReceiver.g0((hf2Var5.c / f4) - (bm.M(40.0f) / f4), (bm.M(12.0f) + hf2Var5.d) - (bm.M(40.0f) / f4), bm.M(40.0f), bm.M(40.0f));
                        imageReceiver.o0((int) (bm.M(40.0f) / f4));
                        hf2Var5.d0.d(bm.M(28.0f), bm.M(100.0f));
                        if (z2) {
                        }
                        float min22 = Math.min(f, zv1Var2.ra / bm.M(110.0f));
                        if (zv1Var2.d8()) {
                        }
                        float f2322 = -(zv1Var2.r7(gec.c) + zv1Var2.V.getInputBubbleHeight() + zv1Var2.w.d() + bm.M(10.0f));
                        canvas2.translate(Y1, f2322);
                        zv1Var2.ta.l0.c(getMeasuredWidth(), zv1Var2.n1.getBackgroundSizeY(), Y1, zv1Var2.j7(measuredHeight3 + f2322));
                        zv1Var2.ta.a(canvas2, zv1Var2.B0, min22, 1.0f - zv1Var2.ya);
                        canvas2.restore();
                        if (zv1Var2.xa != null) {
                        }
                    } else {
                        canvas2 = canvas;
                        f11 = f17;
                        wjaVar = wjaVar2;
                    }
                } else {
                    canvas2 = canvas;
                    wjaVar = wjaVar2;
                    f = 1.0f;
                    f2 = 0.0f;
                    f11 = f17;
                }
                paint = paint2;
                RectF rectF22 = bm.P;
                rectF22.set((int) (measuredWidth - (bm.M(16.0f) * f10)), (int) (measuredHeight - (bm.M(16.0f) * f10)), (int) ((bm.M(16.0f) * f10) + measuredWidth), (int) ((bm.M(16.0f) * f10) + measuredHeight));
                this.D3.rewind();
                Path.Direction direction2 = Path.Direction.CW;
                this.D3.addRoundRect(rectF22, bm.M(16.0f) * f10, bm.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.D3, wjaVar.b(0.6f * f21 * f8, 1));
                i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                if (i6 == 0) {
                }
                rectF22.set((int) (measuredWidth - (bm.M(16.0f) * f10)), (int) (measuredHeight - (bm.M(16.0f) * f10)), (int) ((bm.M(16.0f) * f10) + measuredWidth), (int) ((bm.M(16.0f) * f10) + measuredHeight));
                this.D3.rewind();
                this.D3.addRoundRect(rectF22, bm.M(16.0f) * f10, bm.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.D3, wjaVar.b(0.4f * f21, 1));
                if (i7 != 0) {
                }
                f12 = to4Var3.a / f11;
                if (f12 != f2) {
                    float f222 = f12 + f;
                    float strokeWidth2 = paint.getStrokeWidth();
                    f13 = (f - f12) * strokeWidth2;
                    if (f13 != f2) {
                    }
                }
                int i82 = (int) (f21 * 255.0f);
                k0c k0cVar2 = this.o2;
                if (k0cVar2 == null) {
                }
                if (drawable == null) {
                }
                drawable.setAlpha(i82);
                drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(xw7.d4);
                if (zv1Var2.ra != f2) {
                }
                hf2Var = zv1Var2.ta;
                if (hf2Var != null) {
                }
            }
        }
        canvas2 = canvas;
        f = 1.0f;
        f2 = 0.0f;
        f3 = 255.0f;
        f4 = 2.0f;
        i = 2;
        if (zv1Var2.ra != f2) {
        }
        hf2Var = zv1Var2.ta;
        if (hf2Var != null) {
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

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        jc9 jc9Var;
        a aVar;
        zv1 zv1Var = this.G3;
        ou1 ou1Var = zv1Var.y9;
        ou1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(ou1Var.f0);
            ou1Var.z = false;
        }
        if (!this.W1 && ((jc9Var = zv1Var.Ba) == null || !jc9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) zv1Var).actionBar;
            if (aVar.C() || zv1Var.a8()) {
                return onInterceptTouchEvent;
            }
            K1(motionEvent);
            if (onInterceptTouchEvent || zv1Var.C9) {
                return true;
            }
        }
        return false;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yr1 yr1Var;
        iu1 iu1Var;
        View view;
        fc7 messageObject;
        zv1 zv1Var = this.G3;
        if (zv1Var.Hb && zv1Var.Gb && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            zv1Var.ha = true;
            zv1Var.Uc();
        }
        if (zv1Var.Hb && zv1Var.Gb && getMeasuredHeight() > 0 && getPaddingTop() > 0 && zv1Var.E0 != null) {
            zv1Var.Hb = false;
            zv1Var.D0.G = false;
            fc7 fc7Var = (fc7) zv1Var.H6[0].get(zv1Var.Ib);
            int indexOf = fc7Var != null ? zv1Var.N6.indexOf(fc7Var) : -1;
            if (indexOf >= 0) {
                int i5 = zv1Var.E0.K + indexOf;
                int M = bm.M(zv1Var.Lb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) zv1Var.T9)) - M;
                int U6 = zv1Var.U6(fc7Var, false);
                bs1 bs1Var = zv1Var.D0;
                if (U6 <= measuredHeight) {
                    bs1Var.h1(i5, 0, true);
                } else {
                    bs1Var.h1(i5, Math.max(bm.M(50.0f) + zv1Var.f7(fc7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (zv1Var.Ib != 0 && (yr1Var = zv1Var.B0) != null && (iu1Var = zv1Var.E0) != null && !iu1Var.O && !yr1Var.W1) {
            int childCount = yr1Var.getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    view = null;
                    break;
                }
                view = zv1Var.B0.getChildAt(i6);
                if ((view instanceof yd2) && (messageObject = ((yd2) view).getMessageObject()) != null && messageObject.i1() == zv1Var.Ib && fc7.E0(messageObject.k) == zv1Var.m6) {
                    break;
                } else {
                    i6++;
                }
            }
            int i7 = zv1Var.Jb;
            if (view == null) {
                if (i7 != Integer.MIN_VALUE) {
                    zv1Var.Xa();
                }
            } else if (i7 != Integer.MIN_VALUE) {
                int top = view.getTop() - i7;
                if (top != 0) {
                    zv1Var.B0.scrollBy(0, top);
                }
            } else if (zv1Var.B0.getPaddingTop() > 0 && !zv1Var.Hb) {
                zv1Var.Jb = view.getTop();
            }
        }
        int i8 = this.h3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                zv1Var.E7(false);
            }
            this.h3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.F3 != measuredHeight2) {
            this.E3 = true;
            as1 as1Var = zv1Var.C0;
            if (as1Var != null) {
                as1Var.g();
            }
            zv1Var.s9.a();
            this.E3 = false;
            this.F3 = measuredHeight2;
        }
        zv1Var.k6 = false;
        ou1 ou1Var = zv1Var.y9;
        if (ou1Var != null && ou1Var.w()) {
            zv1Var.y9.v();
        }
        zv1Var.M7();
        zv1Var.f8();
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        hf2 hf2Var;
        zv1 zv1Var = this.G3;
        mn0 mn0Var = zv1Var.Fd;
        ou1 ou1Var = zv1Var.y9;
        ou1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(ou1Var.f0);
            ou1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            zv1Var.Wa = true;
        }
        if (zv1Var.ra != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, zv1Var.ra / bm.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (hf2Var = zv1Var.ta) == null || hf2Var.S) {
                hf2 hf2Var2 = zv1Var.ta;
                if (hf2Var2 != null && hf2Var2.S) {
                    long currentTimeMillis = System.currentTimeMillis();
                    hf2 hf2Var3 = zv1Var.ta;
                    if (currentTimeMillis - hf2Var3.V < 500 && hf2Var3.N) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        zv1Var.ua = animatorSet;
                        if (zv1Var.ta != null) {
                            mn0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(zv1Var.ra, bm.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wr1
                            public final /* synthetic */ yr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                yr1 yr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        zv1 zv1Var2 = yr1Var.G3;
                                        zv1Var2.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var2.B0.invalidate();
                                        break;
                                    case 1:
                                        zv1 zv1Var3 = yr1Var.G3;
                                        zv1Var3.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var3.B0.invalidate();
                                        break;
                                    case 2:
                                        zv1 zv1Var4 = yr1Var.G3;
                                        zv1Var4.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var4.B0.invalidate();
                                        break;
                                    default:
                                        zv1 zv1Var5 = yr1Var.G3;
                                        zv1Var5.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var5.B0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(a73.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(bm.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wr1
                            public final /* synthetic */ yr1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                yr1 yr1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        zv1 zv1Var2 = yr1Var.G3;
                                        zv1Var2.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var2.B0.invalidate();
                                        break;
                                    case 1:
                                        zv1 zv1Var3 = yr1Var.G3;
                                        zv1Var3.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var3.B0.invalidate();
                                        break;
                                    case 2:
                                        zv1 zv1Var4 = yr1Var.G3;
                                        zv1Var4.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var4.B0.invalidate();
                                        break;
                                    default:
                                        zv1 zv1Var5 = yr1Var.G3;
                                        zv1Var5.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zv1Var5.B0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(bd2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(zv1Var.ra, 0.0f);
                zv1Var.ua = ofFloat3;
                if (zv1Var.ta != null) {
                    mn0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wr1
                    public final /* synthetic */ yr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        yr1 yr1Var = this.b;
                        switch (b5) {
                            case 0:
                                zv1 zv1Var2 = yr1Var.G3;
                                zv1Var2.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var2.B0.invalidate();
                                break;
                            case 1:
                                zv1 zv1Var3 = yr1Var.G3;
                                zv1Var3.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var3.B0.invalidate();
                                break;
                            case 2:
                                zv1 zv1Var4 = yr1Var.G3;
                                zv1Var4.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var4.B0.invalidate();
                                break;
                            default:
                                zv1 zv1Var5 = yr1Var.G3;
                                zv1Var5.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var5.B0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(bd2.V);
                ofFloat3.start();
            } else if (hf2Var.L != 1.0f) {
                float f = zv1Var.ra;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, bm.M(8.0f) + f);
                zv1Var.ua = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wr1
                    public final /* synthetic */ yr1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        yr1 yr1Var = this.b;
                        switch (b5) {
                            case 0:
                                zv1 zv1Var2 = yr1Var.G3;
                                zv1Var2.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var2.B0.invalidate();
                                break;
                            case 1:
                                zv1 zv1Var3 = yr1Var.G3;
                                zv1Var3.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var3.B0.invalidate();
                                break;
                            case 2:
                                zv1 zv1Var4 = yr1Var.G3;
                                zv1Var4.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var4.B0.invalidate();
                                break;
                            default:
                                zv1 zv1Var5 = yr1Var.G3;
                                zv1Var5.ra = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zv1Var5.B0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                a73 a73Var = a73.f;
                ofFloat4.setInterpolator(a73Var);
                ofFloat4.start();
                final hf2 hf2Var4 = zv1Var.ta;
                ep1 ep1Var = new ep1(this, (byte) 6);
                AnimatorSet animatorSet2 = hf2Var4.K;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    hf2Var4.K.cancel();
                }
                hf2Var4.Z = ep1Var;
                hf2Var4.K = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(hf2Var4.L, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ff2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        hf2 hf2Var5 = hf2Var4;
                        hf2Var5.getClass();
                        switch (b5) {
                            case 0:
                                hf2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hf2Var5.U.invalidate();
                                yr1 yr1Var = hf2Var5.b0;
                                if (yr1Var != null) {
                                    yr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                hf2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yr1 yr1Var2 = hf2Var5.b0;
                                if (yr1Var2 != null) {
                                    yr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(hf2Var4.M, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ff2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        hf2 hf2Var5 = hf2Var4;
                        hf2Var5.getClass();
                        switch (b5) {
                            case 0:
                                hf2Var5.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                hf2Var5.U.invalidate();
                                yr1 yr1Var = hf2Var5.b0;
                                if (yr1Var != null) {
                                    yr1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                hf2Var5.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yr1 yr1Var2 = hf2Var5.b0;
                                if (yr1Var2 != null) {
                                    yr1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                hf2Var4.K.addListener(new l91((Object) hf2Var4, (byte) 24));
                hf2Var4.K.playTogether(ofFloat5, ofFloat6);
                hf2Var4.K.setDuration(120L);
                hf2Var4.K.setInterpolator(a73Var);
                hf2Var4.K.start();
            } else {
                zv1Var.F4();
            }
        }
        if (!this.W1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) zv1Var).actionBar;
            if (aVar.C() || zv1Var.a8()) {
                return onTouchEvent;
            }
            K1(motionEvent);
            if (zv1Var.G9 || zv1Var.C9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.G3.k9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        hx9 u4;
        kfd kfdVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.G3.z9;
        if (view != null) {
            if ((view instanceof yd2) && (u4 = ((yd2) view).u4()) != null && (kfdVar = u4.g0) != null && u4.h0 && kfdVar.w && !kfdVar.E) {
                if (!kfdVar.x) {
                    return;
                }
                if (!kfdVar.y && (kfdVar.L & 3) != 1) {
                    return;
                }
            }
            K1(null);
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.E3) {
            return;
        }
        jw1 jw1Var = this.G3.Uc;
        if (jw1Var.b != 0) {
            int childCount = jw1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                jw1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // bi9
    public final void s1(View view, float f, float f2, boolean z) {
        ac7 currentMessagesGroup;
        super.s1(view, f, f2, z);
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            fc7 messageObject = yd2Var.getMessageObject();
            if (messageObject.S3() || messageObject.e3() || (currentMessagesGroup = yd2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof yd2)) {
                    yd2 yd2Var2 = (yd2) childAt;
                    if (yd2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        yd2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(li9 li9Var) {
        if (this.W1) {
            return;
        }
        super.setItemAnimator(li9Var);
    }

    @Override // bi9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            zv1 zv1Var = this.G3;
            zv1Var.L7();
            zv1Var.N7();
        }
    }
}
