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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xs1 extends rv1 {
    public final ns4 A3;
    public final j7b B3;
    public final ns4 C3;
    public final j7b D3;
    public final ns4 E3;
    public final j7b F3;
    public boolean G3;
    private Path H3;
    public boolean I3;
    public int J3;
    public final /* synthetic */ zw1 K3;
    public final xpa k3;
    public int l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public final ArrayList q3;
    public int r3;
    public int s3;
    public int t3;
    public long u3;
    public float v3;
    public float w3;
    public boolean x3;
    public final float y3;
    public final Paint z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(zw1 zw1Var, Context context, xw1 xw1Var) {
        super(zw1Var, context, xw1Var);
        this.K3 = zw1Var;
        this.k3 = new xpa(zw1Var.Ka);
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList();
        this.q3 = new ArrayList(10);
        this.y3 = 2000.0f;
        final byte b = 1;
        Paint paint = new Paint(1);
        this.z3 = paint;
        ns4 ns4Var = new ns4(0.0f);
        this.A3 = ns4Var;
        j7b j7bVar = new j7b(ns4Var);
        j7bVar.h = 0.0f;
        j7bVar.g = 2000.0f;
        j7bVar.m = fr1.k(0.0f, 1500.0f, 1.0f);
        final byte b2 = 0;
        j7bVar.b(new ey3(this) { // from class: ws1
            public final /* synthetic */ xs1 b;

            {
                this.b = this;
            }

            @Override // ey3
            public final void a(j7b j7bVar2, float f, float f2) {
                byte b3 = b2;
                xs1 xs1Var = this.b;
                switch (b3) {
                    case 0:
                        xs1Var.invalidate();
                        break;
                    case 1:
                        xs1Var.invalidate();
                        break;
                    default:
                        xs1Var.invalidate();
                        break;
                }
            }
        });
        this.B3 = j7bVar;
        ns4 ns4Var2 = new ns4(0.0f);
        this.C3 = ns4Var2;
        j7b j7bVar2 = new j7b(ns4Var2);
        j7bVar2.h = 0.0f;
        j7bVar2.m = fr1.k(0.0f, 400.0f, 0.5f);
        j7bVar2.b(new ey3(this) { // from class: ws1
            public final /* synthetic */ xs1 b;

            {
                this.b = this;
            }

            @Override // ey3
            public final void a(j7b j7bVar22, float f, float f2) {
                byte b3 = b;
                xs1 xs1Var = this.b;
                switch (b3) {
                    case 0:
                        xs1Var.invalidate();
                        break;
                    case 1:
                        xs1Var.invalidate();
                        break;
                    default:
                        xs1Var.invalidate();
                        break;
                }
            }
        });
        this.D3 = j7bVar2;
        ns4 ns4Var3 = new ns4(0.0f);
        this.E3 = ns4Var3;
        j7b j7bVar3 = new j7b(ns4Var3);
        j7bVar3.h = 0.0f;
        j7bVar3.m = fr1.k(0.0f, 200.0f, 1.0f);
        final byte b3 = 2;
        j7bVar3.b(new ey3(this) { // from class: ws1
            public final /* synthetic */ xs1 b;

            {
                this.b = this;
            }

            @Override // ey3
            public final void a(j7b j7bVar22, float f, float f2) {
                byte b32 = b3;
                xs1 xs1Var = this.b;
                switch (b32) {
                    case 0:
                        xs1Var.invalidate();
                        break;
                    case 1:
                        xs1Var.invalidate();
                        break;
                    default:
                        xs1Var.invalidate();
                        break;
                }
            }
        });
        this.F3 = j7bVar3;
        this.H3 = new Path();
        this.J3 = 0;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cm.M(2.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x03b8, code lost:
    
        if (r2.d.size() != 1) goto L155;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G1(Canvas canvas, RectF rectF) {
        int i;
        zw1 zw1Var;
        float f;
        int i2;
        int i3;
        int i4;
        pg7 pg7Var;
        int i5;
        boolean z;
        int i6;
        pg7 currentMessagesGroup;
        boolean z2;
        pg7 pg7Var2;
        float f2;
        int i7;
        pg7 pg7Var3;
        xs1 xs1Var = this;
        Canvas canvas2 = canvas;
        int childCount = xs1Var.getChildCount();
        pg7 pg7Var4 = null;
        int i8 = 0;
        while (true) {
            i = 8;
            zw1Var = xs1Var.K3;
            if (i8 >= childCount) {
                f = 2.0f;
                i2 = 2;
                break;
            }
            f = 2.0f;
            View childAt = xs1Var.getChildAt(i8);
            i2 = 2;
            if (childAt.getVisibility() != 4 && childAt.getVisibility() != 8 && !zw1Var.bb(childAt, rectF)) {
                if (childAt instanceof jf2) {
                    canvas2.save();
                    canvas2.translate(childAt.getX(), childAt.getY());
                    ((jf2) childAt).a(canvas2);
                    canvas2.restore();
                } else if (zw1Var.G0.n && (childAt instanceof ds0)) {
                    float measuredHeight = ((((xs1Var.getMeasuredHeight() - zw1Var.V9) - zw1Var.hb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + zw1Var.V9;
                    if (!((ds0) childAt).M && !zw1Var.D0.Z1) {
                        if (childAt.getTop() > measuredHeight) {
                            childAt.setTranslationY(measuredHeight - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof huc) {
                    float measuredHeight2 = ((((xs1Var.getMeasuredHeight() - zw1Var.V9) - zw1Var.hb) / 2.0f) - (childAt.getMeasuredHeight() / 2)) + zw1Var.V9;
                    if (!((huc) childAt).T && !zw1Var.D0.Z1) {
                        if (childAt.getTop() > measuredHeight2) {
                            childAt.setTranslationY(measuredHeight2 - childAt.getTop());
                        } else {
                            childAt.setTranslationY(0.0f);
                        }
                    }
                } else if (childAt instanceof bf2) {
                    bf2 bf2Var = (bf2) childAt;
                    pg7 currentMessagesGroup2 = bf2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 == null || currentMessagesGroup2 != pg7Var4) {
                        mg7 currentPosition = bf2Var.getCurrentPosition();
                        kf7 backgroundDrawable = bf2Var.getBackgroundDrawable();
                        z2 = true;
                        if ((backgroundDrawable.f || bf2Var.C2()) && (currentPosition == null || (currentPosition.l & 2) != 0)) {
                            boolean z3 = bf2Var.D6;
                            f6c f6cVar = xs1Var.r2;
                            xpa xpaVar = xs1Var.k3;
                            if (z3 || bf2Var.E6) {
                                pg7Var2 = currentMessagesGroup2;
                                if (currentPosition == null) {
                                    Paint c = f6cVar != null ? f6cVar.c("paintChatMessageBackgroundSelected") : null;
                                    if (c == null) {
                                        c = j6c.U0("paintChatMessageBackgroundSelected");
                                    }
                                    xw1 xw1Var = zw1Var.Ka;
                                    boolean z4 = (xw1Var == null || !xw1Var.j) && c != null;
                                    if (z4) {
                                        f2 = 0.0f;
                                        xpaVar.c(xs1Var.getMeasuredWidth(), zw1Var.p1.getBackgroundSizeY(), 0.0f, zw1Var.q7(bf2Var.getTranslationY()));
                                    } else {
                                        c = j6c.Y1;
                                        c.setColor(j6c.u0(j6c.sd, f6cVar));
                                        f2 = 0.0f;
                                    }
                                    Paint paint = c;
                                    canvas2.save();
                                    canvas2.translate(f2, bf2Var.getTranslationY());
                                    if (z4) {
                                        RectF rectF2 = cm.P;
                                        rectF2.set(f2, bf2Var.getTop(), xs1Var.getMeasuredWidth(), bf2Var.getBottom());
                                        canvas2.drawRect(rectF2, xpaVar.b(bf2Var.getAlpha() * bf2Var.getHighlightAlpha(), 3));
                                    } else {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (bf2Var.getAlpha() * bf2Var.getHighlightAlpha() * alpha));
                                        canvas2.drawRect(0.0f, bf2Var.getTop(), xs1Var.getMeasuredWidth(), bf2Var.getBottom(), paint);
                                        paint.setAlpha(alpha);
                                    }
                                    canvas2.restore();
                                }
                            } else {
                                int y = (int) bf2Var.getY();
                                canvas2.save();
                                if (currentPosition == null) {
                                    i7 = bf2Var.getMeasuredHeight();
                                    pg7Var2 = currentMessagesGroup2;
                                } else {
                                    int measuredHeight3 = bf2Var.getMeasuredHeight() + y;
                                    long j = 0;
                                    float f3 = 0.0f;
                                    float f4 = 0.0f;
                                    int i9 = 0;
                                    while (i9 < childCount) {
                                        View childAt2 = xs1Var.getChildAt(i9);
                                        int i10 = i9;
                                        if (childAt2 instanceof bf2) {
                                            bf2 bf2Var2 = (bf2) childAt2;
                                            if (bf2Var2.getCurrentMessagesGroup() == currentMessagesGroup2) {
                                                kf7 backgroundDrawable2 = bf2Var2.getBackgroundDrawable();
                                                pg7Var3 = currentMessagesGroup2;
                                                int min = Math.min(y, (int) bf2Var2.getY());
                                                int max = Math.max(measuredHeight3, bf2Var2.getMeasuredHeight() + ((int) bf2Var2.getY()));
                                                y = min;
                                                long j2 = backgroundDrawable2.l;
                                                if (j2 > j) {
                                                    float x = bf2Var2.getX() + backgroundDrawable2.h;
                                                    f4 = bf2Var2.getY() + backgroundDrawable2.i;
                                                    f3 = x;
                                                    j = j2;
                                                }
                                                measuredHeight3 = max;
                                                i9 = i10 + 1;
                                                currentMessagesGroup2 = pg7Var3;
                                            }
                                        }
                                        pg7Var3 = currentMessagesGroup2;
                                        i9 = i10 + 1;
                                        currentMessagesGroup2 = pg7Var3;
                                    }
                                    pg7Var2 = currentMessagesGroup2;
                                    backgroundDrawable.j = f3;
                                    backgroundDrawable.k = f4 - y;
                                    i7 = measuredHeight3 - y;
                                }
                                int i11 = i7 + y;
                                canvas2.clipRect(0, y, xs1Var.getMeasuredWidth(), i11);
                                Paint c2 = f6cVar != null ? f6cVar.c("paintChatMessageBackgroundSelected") : null;
                                if (c2 == null) {
                                    c2 = j6c.U0("paintChatMessageBackgroundSelected");
                                }
                                xw1 xw1Var2 = zw1Var.Ka;
                                if (xw1Var2 == null || xw1Var2.j || c2 == null) {
                                    backgroundDrawable.b = null;
                                    backgroundDrawable.a.setColor(j6c.u0(j6c.sd, f6cVar));
                                } else {
                                    xpaVar.c(xs1Var.getMeasuredWidth(), zw1Var.p1.getBackgroundSizeY(), 0.0f, zw1Var.q7(0.0f));
                                    backgroundDrawable.b = xpaVar.b(1.0f, 3);
                                }
                                backgroundDrawable.setBounds(0, y, xs1Var.getMeasuredWidth(), i11);
                                backgroundDrawable.draw(canvas2);
                                canvas2.restore();
                            }
                        } else {
                            pg7Var2 = currentMessagesGroup2;
                        }
                        pg7Var4 = pg7Var2;
                    } else {
                        pg7Var2 = currentMessagesGroup2;
                        z2 = true;
                    }
                    if (zw1Var.f9 != bf2Var && pg7Var2 == null && bf2Var.K0()) {
                        canvas2.save();
                        canvas2.translate(bf2Var.getX(), bf2Var.getY() + bf2Var.getPaddingTop());
                        if (bf2Var.getScaleX() != 1.0f) {
                            canvas2.scale(bf2Var.getScaleX(), bf2Var.getScaleY(), bf2Var.getPivotX(), bf2Var.getHeight() >> 1);
                        }
                        bf2Var.L0(canvas2, z2, false);
                        canvas2.restore();
                    }
                } else if (childAt instanceof hn1) {
                    hn1 hn1Var = (hn1) childAt;
                    if (hn1Var.V()) {
                        canvas2.save();
                        canvas2.translate(hn1Var.getX(), hn1Var.getY() + hn1Var.getPaddingTop());
                        canvas2.scale(hn1Var.getScaleX(), hn1Var.getScaleY(), hn1Var.getMeasuredWidth() / 2.0f, hn1Var.getMeasuredHeight() / 2.0f);
                        canvas2.translate(zw1Var.s7() / 2.0f, 0.0f);
                        hn1Var.D(canvas2, true);
                        hn1Var.K(canvas2, true);
                        canvas2.restore();
                    }
                }
            }
            i8++;
        }
        View view = zw1Var.f9;
        pg7 currentMessagesGroup3 = view instanceof bf2 ? ((bf2) view).getCurrentMessagesGroup() : null;
        int i12 = 0;
        while (i12 < 3) {
            ArrayList arrayList = xs1Var.q3;
            arrayList.clear();
            if (i12 != i2 || zw1Var.D0.Z1) {
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt3 = zw1Var.D0.getChildAt(i13);
                    if (childAt3 instanceof bf2) {
                        bf2 bf2Var3 = (bf2) childAt3;
                        if (childAt3.getY() <= zw1Var.D0.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && bf2Var3.getVisibility() != i && (currentMessagesGroup = bf2Var3.getCurrentMessagesGroup()) != null) {
                            og7 og7Var = currentMessagesGroup.m;
                            int i14 = i12 == 0 ? 1 : 1;
                            if ((i12 != i14 || og7Var.i) && ((i12 != 0 || !bf2Var3.getMessageObject().Z) && (i12 != 1 || bf2Var3.getMessageObject().Z))) {
                                boolean z5 = bf2Var3.Ya;
                                if (i12 != 2 ? !z5 : z5) {
                                    if (!arrayList.contains(currentMessagesGroup)) {
                                        og7Var.a = 0;
                                        og7Var.b = 0;
                                        og7Var.c = 0;
                                        og7Var.d = 0;
                                        og7Var.l = false;
                                        og7Var.k = false;
                                        og7Var.m = bf2Var3;
                                        arrayList.add(currentMessagesGroup);
                                    }
                                    og7Var.k = bf2Var3.N2();
                                    og7Var.l = bf2Var3.M2();
                                    int backgroundDrawableLeft = bf2Var3.getBackgroundDrawableLeft() + bf2Var3.getLeft();
                                    int backgroundDrawableRight = bf2Var3.getBackgroundDrawableRight() + bf2Var3.getLeft();
                                    int backgroundDrawableTop = bf2Var3.getBackgroundDrawableTop() + bf2Var3.getPaddingTop() + bf2Var3.getTop();
                                    int backgroundDrawableBottom = bf2Var3.getBackgroundDrawableBottom() + bf2Var3.getPaddingTop() + bf2Var3.getTop();
                                    i6 = i;
                                    if ((bf2Var3.getCurrentPosition().l & 4) == 0) {
                                        backgroundDrawableTop -= cm.M(10.0f);
                                    }
                                    int i15 = backgroundDrawableTop;
                                    if ((bf2Var3.getCurrentPosition().l & 8) == 0) {
                                        backgroundDrawableBottom = cm.M(10.0f) + backgroundDrawableBottom;
                                    }
                                    int i16 = backgroundDrawableBottom;
                                    if (bf2Var3.Ya) {
                                        og7Var.m = bf2Var3;
                                    }
                                    int i17 = og7Var.b;
                                    if (i17 == 0 || i15 < i17) {
                                        og7Var.b = i15;
                                    }
                                    int i18 = og7Var.d;
                                    if (i18 == 0 || i16 > i18) {
                                        og7Var.d = i16;
                                    }
                                    int i19 = og7Var.a;
                                    if (i19 == 0 || backgroundDrawableLeft < i19) {
                                        og7Var.a = backgroundDrawableLeft;
                                    }
                                    int i20 = og7Var.c;
                                    if (i20 == 0 || backgroundDrawableRight > i20) {
                                        og7Var.c = backgroundDrawableRight;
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
                    pg7 pg7Var5 = (pg7) arrayList.get(i21);
                    og7 og7Var2 = pg7Var5.m;
                    ArrayList arrayList2 = pg7Var5.d;
                    float U1 = og7Var2.m.U1(true);
                    float f5 = og7Var2.a + U1 + og7Var2.e;
                    float f6 = og7Var2.b + og7Var2.f;
                    float f7 = og7Var2.g + og7Var2.c + U1;
                    float f8 = og7Var2.d + og7Var2.h;
                    if (!og7Var2.j) {
                        f6 += og7Var2.m.getTranslationY();
                        f8 += og7Var2.m.getTranslationY();
                    }
                    float f9 = f6;
                    if (f8 > cm.M(20.0f) + zw1Var.D0.getMeasuredHeight()) {
                        f8 = cm.M(20.0f) + zw1Var.D0.getMeasuredHeight();
                    }
                    boolean z6 = (og7Var2.m.getScaleX() == 1.0f && og7Var2.m.getScaleY() == 1.0f) ? false : true;
                    if (z6) {
                        canvas2.save();
                        i4 = i21;
                        pg7Var = pg7Var5;
                        float f10 = f;
                        i5 = i12;
                        canvas2.scale(og7Var2.m.getScaleX(), og7Var2.m.getScaleY(), fr1.x(f7, f5, f10, f5), fr1.x(f8, f9, f10, f9));
                    } else {
                        i4 = i21;
                        pg7Var = pg7Var5;
                        i5 = i12;
                    }
                    int size = arrayList2.size();
                    int i22 = 0;
                    while (true) {
                        if (i22 >= size) {
                            z = true;
                            break;
                        }
                        ug7 ug7Var = (ug7) arrayList2.get(i22);
                        int i23 = i22;
                        if (zw1Var.r6[ug7.B0(ug7Var.k) == zw1Var.o6 ? (char) 0 : (char) 1].indexOfKey(ug7Var.f1()) < 0) {
                            z = false;
                            break;
                        }
                        i22 = i23 + 1;
                    }
                    float f11 = f8;
                    zw1 zw1Var2 = zw1Var;
                    pg7 pg7Var6 = pg7Var;
                    og7Var2.m.J0(canvas, (int) f5, (int) f9, (int) f7, (int) f8, og7Var2.k, og7Var2.l, z, 0);
                    if (pg7Var6 != currentMessagesGroup3) {
                        og7Var2.m = null;
                    }
                    og7Var2.o = pg7Var6.c;
                    if (z6) {
                        canvas.restore();
                        for (int i24 = 0; i24 < childCount; i24++) {
                            View childAt4 = zw1Var2.D0.getChildAt(i24);
                            if (childAt4 instanceof bf2) {
                                bf2 bf2Var4 = (bf2) childAt4;
                                if (bf2Var4.getCurrentMessagesGroup() == pg7Var6) {
                                    int left = bf2Var4.getLeft();
                                    int top = bf2Var4.getTop();
                                    childAt4.setPivotX(((f7 - f5) / 2.0f) + (f5 - left));
                                    childAt4.setPivotY(((f11 - f9) / 2.0f) + (f9 - top));
                                }
                            }
                        }
                    }
                    i21 = i4 + 1;
                    canvas2 = canvas;
                    zw1Var = zw1Var2;
                    i12 = i5;
                    f = 2.0f;
                }
            } else {
                i3 = i;
            }
            i12++;
            xs1Var = this;
            canvas2 = canvas;
            zw1Var = zw1Var;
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
    public final void H1(Canvas canvas, RectF rectF) {
        float f;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.m3;
        int size = arrayList3.size();
        zw1 zw1Var = this.K3;
        boolean z = 1;
        boolean z2 = false;
        if (size > 0) {
            for (int i = 0; i < size; i++) {
                bf2 bf2Var = (bf2) arrayList3.get(i);
                if (!zw1Var.bb(bf2Var, rectF)) {
                    canvas.save();
                    canvas.translate(bf2Var.U1(false) + bf2Var.getLeft(), bf2Var.getY() + bf2Var.getPaddingTop());
                    bf2Var.z1(bf2Var.a() ? bf2Var.getAlpha() : 1.0f, canvas, true);
                    canvas.restore();
                }
            }
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.n3;
        int size2 = arrayList4.size();
        if (size2 > 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                bf2 bf2Var2 = (bf2) arrayList4.get(i2);
                if (!zw1Var.bb(bf2Var2, rectF)) {
                    float U1 = bf2Var2.U1(false) + bf2Var2.getLeft();
                    float y = bf2Var2.getY() + bf2Var2.getPaddingTop();
                    float alpha = bf2Var2.a() ? bf2Var2.getAlpha() : 1.0f;
                    canvas.save();
                    canvas.translate(U1, y);
                    bf2Var2.setInvalidatesParent(true);
                    bf2Var2.g1(canvas, alpha);
                    bf2Var2.setInvalidatesParent(false);
                    canvas.restore();
                }
            }
            arrayList4.clear();
        }
        ArrayList arrayList5 = this.o3;
        int size3 = arrayList5.size();
        if (size3 > 0) {
            int i3 = 0;
            while (i3 < size3) {
                bf2 bf2Var3 = (bf2) arrayList5.get(i3);
                if (zw1Var.bb(bf2Var3, rectF)) {
                    arrayList2 = arrayList5;
                } else {
                    boolean z3 = (bf2Var3.getCurrentPosition() == null || (bf2Var3.getCurrentPosition().l & z) != 0) ? z2 : z;
                    float alpha2 = bf2Var3.a() ? bf2Var3.getAlpha() : 1.0f;
                    float U12 = bf2Var3.U1(z2) + bf2Var3.getLeft();
                    float y2 = bf2Var3.getY() + bf2Var3.getPaddingTop();
                    canvas.save();
                    pg7 currentMessagesGroup = bf2Var3.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        og7 og7Var = currentMessagesGroup.m;
                        if (og7Var.j) {
                            float U13 = bf2Var3.U1(z);
                            float f2 = og7Var.a + U13 + og7Var.e;
                            arrayList2 = arrayList5;
                            float f3 = og7Var.b + og7Var.f;
                            float f4 = og7Var.c + U13 + og7Var.g;
                            float f5 = og7Var.d + og7Var.h;
                            if (!og7Var.j) {
                                f3 += bf2Var3.getTranslationY();
                                f5 += bf2Var3.getTranslationY();
                            }
                            canvas.clipRect(f2 + cm.M(8.0f), f3 + cm.M(8.0f), f4 - cm.M(8.0f), f5 - cm.M(8.0f));
                            if (bf2Var3.getTransitionParams().w0) {
                                canvas.translate(U12, y2);
                                bf2Var3.setInvalidatesParent(true);
                                bf2Var3.P0(alpha2, canvas, z3);
                                bf2Var3.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList2 = arrayList5;
                    if (bf2Var3.getTransitionParams().w0) {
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
        ArrayList arrayList6 = this.p3;
        int size4 = arrayList6.size();
        if (size4 > 0) {
            int i4 = 0;
            while (i4 < size4) {
                bf2 bf2Var4 = (bf2) arrayList6.get(i4);
                if (zw1Var.bb(bf2Var4, rectF)) {
                    arrayList = arrayList6;
                } else {
                    boolean z4 = bf2Var4.getCurrentPosition() != null && (bf2Var4.getCurrentPosition().l & 1) == 0;
                    float alpha3 = bf2Var4.a() ? bf2Var4.getAlpha() : 1.0f;
                    float U14 = bf2Var4.U1(false) + bf2Var4.getLeft();
                    float y3 = bf2Var4.getY() + bf2Var4.getPaddingTop();
                    canvas.save();
                    pg7 currentMessagesGroup2 = bf2Var4.getCurrentMessagesGroup();
                    if (currentMessagesGroup2 != null) {
                        og7 og7Var2 = currentMessagesGroup2.m;
                        if (og7Var2.j) {
                            float U15 = bf2Var4.U1(true);
                            float f6 = og7Var2.a + U15 + og7Var2.e;
                            float f7 = og7Var2.b + og7Var2.f;
                            float f8 = og7Var2.c + U15 + og7Var2.g;
                            arrayList = arrayList6;
                            float f9 = og7Var2.d + og7Var2.h;
                            if (!og7Var2.j) {
                                f7 += bf2Var4.getTranslationY();
                                f9 += bf2Var4.getTranslationY();
                            }
                            canvas.clipRect(f6 + cm.M(f), f7 + cm.M(f), f8 - cm.M(f), f9 - cm.M(f));
                            if (!z4 && bf2Var4.getTransitionParams().w0) {
                                canvas.translate(U14, y3);
                                bf2Var4.setInvalidatesParent(true);
                                bf2Var4.p1(canvas, alpha3, null);
                                bf2Var4.U0(canvas, alpha3);
                                bf2Var4.setInvalidatesParent(false);
                            }
                            canvas.restore();
                        }
                    }
                    arrayList = arrayList6;
                    if (!z4) {
                        canvas.translate(U14, y3);
                        bf2Var4.setInvalidatesParent(true);
                        bf2Var4.p1(canvas, alpha3, null);
                        bf2Var4.U0(canvas, alpha3);
                        bf2Var4.setInvalidatesParent(false);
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
        zw1 zw1Var = this.K3;
        if (!z || (velocityTracker = zw1Var.H9) == null) {
            f = 0.0f;
        } else {
            velocityTracker.computeCurrentVelocity(1000);
            f = zw1Var.H9.getXVelocity();
        }
        VelocityTracker velocityTracker2 = zw1Var.H9;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
            zw1Var.H9 = null;
        }
        zw1Var.E9 = false;
        zw1Var.F0.R = true;
        fjc fjcVar = zw1Var.q0;
        if (fjcVar != null) {
            fjcVar.settle(f);
        }
    }

    public final void J1(MotionEvent motionEvent) {
        TLRPC.Chat chat;
        pg7 Z6;
        ug7 ug7Var;
        boolean z;
        ArrayList arrayList;
        TLRPC.Chat chat2;
        boolean z2;
        zw1 zw1Var = this.K3;
        if (motionEvent != null) {
            zw1Var.U4 = true;
        }
        if (zw1Var.o8() && zw1Var.B9 == null) {
            if (motionEvent == null) {
                if (zw1Var.E9) {
                    I1(false);
                }
                zw1Var.D9 = false;
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    z2 = ((e) zw1Var).inPreviewMode;
                    boolean z3 = (z2 || zw1Var.E7() || motionEvent.getX() < ((float) getMeasuredWidth()) * 0.55f) ? false : true;
                    zw1Var.D9 = z3;
                    if (z3) {
                        zw1Var.E9 = false;
                        zw1Var.F9 = motionEvent.getX();
                        zw1Var.G9 = motionEvent.getY();
                        VelocityTracker velocityTracker = zw1Var.H9;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                        }
                        VelocityTracker obtain = VelocityTracker.obtain();
                        zw1Var.H9 = obtain;
                        obtain.addMovement(motionEvent);
                        return;
                    }
                    zw1Var.E9 = false;
                } else if (zw1Var.D9 || zw1Var.E9) {
                    if (actionMasked != 2) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            if (zw1Var.E9) {
                                VelocityTracker velocityTracker2 = zw1Var.H9;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                I1(actionMasked == 1);
                            }
                            zw1Var.D9 = false;
                            return;
                        }
                        return;
                    }
                    VelocityTracker velocityTracker3 = zw1Var.H9;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - zw1Var.F9;
                    float abs = Math.abs(motionEvent.getY() - zw1Var.G9);
                    if (!zw1Var.D9 || zw1Var.E9 || getScrollState() != 0 || x > (-cm.c1(true, 0.4f)) || Math.abs(x) / 3.0f <= abs || zw1Var.I6() == null) {
                        if (zw1Var.E9) {
                            zw1Var.q0.setProgress((-(motionEvent.getX() - zw1Var.F9)) / zw1Var.q0.getContentWidth());
                            return;
                        }
                        return;
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.onInterceptTouchEvent(obtain2);
                    obtain2.recycle();
                    zw1Var.F0.R = false;
                    zw1Var.D9 = false;
                    zw1Var.E9 = true;
                    zw1Var.F9 = motionEvent.getX();
                    fjc fjcVar = zw1Var.q0;
                    ValueAnimator valueAnimator = fjcVar.N;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        fjcVar.N = null;
                    }
                    cm.w1(zw1Var.p1);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        return;
                    }
                    return;
                }
            }
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !zw1Var.I9 && !zw1Var.C9 && zw1Var.B9 == null) {
            z = ((e) zw1Var).inPreviewMode;
            if (!z) {
                View pressedChildView = getPressedChildView();
                if (!(pressedChildView instanceof bf2)) {
                    if (!(pressedChildView instanceof oj2)) {
                        return;
                    }
                    oj2 oj2Var = (oj2) pressedChildView;
                    float x2 = motionEvent.getX() - pressedChildView.getX();
                    float y = motionEvent.getY() - pressedChildView.getY();
                    if (!oj2Var.l0()) {
                        return;
                    }
                    aad aadVar = oj2Var.H0;
                    float f = (x2 - oj2Var.C0) - (oj2Var.M / 2.0f);
                    float paddingTop = (y - oj2Var.D0) - oj2Var.getPaddingTop();
                    z9d z9dVar = aadVar.m;
                    if (z9dVar != null && z9dVar.n && aadVar.w.contains((int) f, (int) paddingTop)) {
                        return;
                    }
                }
                if (zw1Var.B9 != null) {
                    zw1Var.Hc(0.0f);
                }
                zw1Var.B9 = pressedChildView;
                ug7 a = bie.a(pressedChildView);
                boolean U4 = zw1Var.U4(a);
                int i = zw1Var.j4;
                if ((i != 0 && i != 5 && i != 8 && (i != 3 || zw1Var.v4 != zw1Var.getUserConfig().e())) || (((arrayList = zw1Var.s4) != null && arrayList.contains(a)) || ((zw1Var.f7(a) == 1 && (ug7.B0(a.k) == zw1Var.g7 || a.t5())) || ((zw1Var.h == null && a.f1() < 0) || (((chat2 = zw1Var.e) != null && dg2.c0(chat2) && !U4) || zw1Var.E7() || (ug7.h3(a.k) && a.S3())))))) {
                    zw1Var.Hc(0.0f);
                    zw1Var.B9 = null;
                    return;
                } else {
                    this.t3 = motionEvent.getPointerId(0);
                    zw1Var.C9 = true;
                    this.r3 = (int) motionEvent.getX();
                    this.s3 = (int) motionEvent.getY();
                    return;
                }
            }
        }
        if (zw1Var.B9 != null && motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.t3) {
            int max = Math.max(cm.M(-80.0f), Math.min(0, (int) (motionEvent.getX() - this.r3)));
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.s3);
            if (getScrollState() == 0 && zw1Var.C9 && !zw1Var.I9 && max <= (-cm.c1(true, 0.4f)) && Math.abs(max) / 3 > abs2) {
                MotionEvent obtain3 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                zw1Var.B9.onTouchEvent(obtain3);
                super.onInterceptTouchEvent(obtain3);
                obtain3.recycle();
                zw1Var.F0.R = false;
                zw1Var.C9 = false;
                zw1Var.I9 = true;
                this.r3 = (int) motionEvent.getX();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
            if (zw1Var.I9) {
                if (Math.abs(max) < cm.M(50.0f)) {
                    this.x3 = false;
                } else if (!this.x3) {
                    try {
                        performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.x3 = true;
                }
                float f2 = max;
                zw1Var.Hc(f2);
                ug7 a2 = bie.a(zw1Var.B9);
                if (a2 != null && (a2.l4() || ug7.Q4(a2.k))) {
                    zw1Var.Dd(false, false);
                }
                View view = zw1Var.B9;
                if (view instanceof bf2) {
                    K1((bf2) view, f2);
                }
                invalidate();
                return;
            }
            return;
        }
        if (zw1Var.B9 != null) {
            if (motionEvent != null) {
                if (motionEvent.getPointerId(0) != this.t3) {
                    return;
                }
                if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getAction() != 6) {
                    return;
                }
            }
            if (motionEvent != null && motionEvent.getAction() != 3) {
                View view2 = zw1Var.B9;
                if (Math.abs(view2 instanceof bf2 ? ((bf2) view2).U1(false) : view2 instanceof oj2 ? ((oj2) view2).getWalletSlidingOffset() : 0.0f) >= cm.M(50.0f)) {
                    ug7 a3 = bie.a(zw1Var.B9);
                    boolean U42 = zw1Var.U4(a3);
                    st1 st1Var = zw1Var.g1;
                    if ((st1Var == null || st1Var.getVisibility() != 0 || ((zw1Var.a1 && U42) || a3.X1)) && ((chat = zw1Var.e) == null || ((!dg2.r0(chat) || zw1Var.n8()) && ((!dg2.T(zw1Var.e) || dg2.w(5, zw1Var.e) || zw1Var.e.megagroup) && dg2.n(zw1Var.e))))) {
                        zw1Var.jc(bie.a(zw1Var.B9));
                    } else {
                        if (a3.d1() != 0 && (Z6 = zw1Var.Z6(a3.d1())) != null && (ug7Var = Z6.h) != null) {
                            a3 = ug7Var;
                        }
                        zw1Var.I5 = a3;
                        Bundle k = nk4.k(3, "onlySelect", "dialogsType", true);
                        k.putBoolean("quote", true);
                        k.putBoolean("reply_to", true);
                        zw1Var.ab(k, a3);
                        k.putInt("messagesCount", 1);
                        k.putBoolean("canSelectTopics", true);
                        bp3 bp3Var = new bp3(k);
                        bp3Var.H2 = zw1Var;
                        zw1Var.presentFragment(bp3Var);
                    }
                }
            }
            View view3 = zw1Var.B9;
            float slidingOffsetX = view3 instanceof bf2 ? ((bf2) view3).getSlidingOffsetX() : view3 instanceof oj2 ? ((oj2) view3).getWalletSlidingOffset() : 0.0f;
            this.w3 = slidingOffsetX;
            if (slidingOffsetX == 0.0f) {
                zw1Var.B9 = null;
            }
            this.u3 = System.currentTimeMillis();
            this.v3 = 0.0f;
            invalidate();
            zw1Var.C9 = false;
            zw1Var.I9 = false;
            zw1Var.F0.R = true;
        }
    }

    public final void K1(bf2 bf2Var, float f) {
        pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != bf2Var && (childAt instanceof bf2)) {
                bf2 bf2Var2 = (bf2) childAt;
                if (bf2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                    bf2Var2.setSlidingOffset(f);
                    bf2Var2.invalidate();
                }
            }
        }
        invalidate();
    }

    @Override // bn9
    public final boolean L0(View view) {
        return (view.getVisibility() == 4 || view.getVisibility() == 8) ? false : true;
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        if (this.K3.h != null) {
            return null;
        }
        return super.createAccessibilityNodeInfo();
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zw1 zw1Var = this.K3;
        zw1Var.O8 = null;
        canvas.save();
        this.I1.setEmpty();
        if (zw1Var.ta != 0.0f) {
            int save = canvas.save();
            float measuredHeight = (-zw1Var.ta) - (zw1Var.Aa != 0.0f ? (zw1Var.D0.getMeasuredHeight() - zw1Var.ta) * zw1Var.Aa : 0.0f);
            zw1Var.fb = measuredHeight;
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
    
        if ((java.lang.System.currentTimeMillis() - r2.i7) <= 200) goto L8;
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
        throw new UnsupportedOperationException("Method not decompiled: xs1.draw(android.graphics.Canvas):void");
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
    /* JADX WARN: Type inference failed for: r0v45, types: [tv5] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v54, types: [tv5] */
    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bf2 bf2Var;
        boolean z;
        int i;
        bf2 bf2Var2;
        hn1 hn1Var;
        int i2;
        pg7 pg7Var;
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
        pg7 pg7Var2;
        ?? r0;
        int b2;
        int i3;
        float x;
        float y;
        int i4;
        byte b3;
        ug7 ug7Var;
        zw1 zw1Var = this.K3;
        if (zw1Var.k8()) {
            invalidate();
        }
        boolean z8 = view == zw1Var.f9;
        if (view instanceof bf2) {
            bf2Var = (bf2) view;
            z = bf2Var.Hb.x0;
        } else {
            bf2Var = null;
            z = false;
        }
        if (((view.getY() > getMeasuredHeight() || view.getY() + view.getMeasuredHeight() < 0.0f) && !z) || view.getVisibility() == 4 || view.getVisibility() == 8) {
            z8 = true;
        }
        if (view instanceof bf2) {
            bf2Var2 = (bf2) view;
            if (zw1Var.I6.contains(bf2Var2)) {
                z8 = true;
            }
            mg7 currentPosition = bf2Var2.getCurrentPosition();
            pg7Var = bf2Var2.getCurrentMessagesGroup();
            if (currentPosition != null) {
                int i5 = currentPosition.e;
                int i6 = currentPosition.i;
                if (i5 != i6 && i6 == 1000 && currentPosition.m == null && pg7Var.b) {
                    i = bf2Var2.getBackgroundDrawableLeft();
                    i4 = 0;
                    b3 = bf2Var2.P1;
                    if (b3 != 7) {
                    }
                    zw1Var.O8 = bf2Var2;
                    if (!z8) {
                    }
                    if (z8) {
                    }
                    i2 = i4;
                    hn1Var = null;
                } else if (currentPosition.m != null) {
                    i4 = view.getBottom() - cm.M((bf2Var2.M2() ? 1 : 0) + 1);
                    i = 0;
                    b3 = bf2Var2.P1;
                    if ((b3 != 7 || b3 == 4) && (ug7Var = bf2Var2.W5) != null && ug7Var.D != 5 && MediaController.x().H(bf2Var2.W5)) {
                        zw1Var.O8 = bf2Var2;
                    }
                    if (!z8) {
                        View view2 = zw1Var.f9;
                        if (view2 instanceof bf2) {
                            bf2 bf2Var3 = (bf2) view2;
                            if (bf2Var3.getCurrentMessagesGroup() != null && bf2Var3.getCurrentMessagesGroup() == pg7Var) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        bf2Var2.getPhotoImage().getClass();
                    }
                    i2 = i4;
                    hn1Var = null;
                }
            }
            i = 0;
            i4 = 0;
            b3 = bf2Var2.P1;
            if (b3 != 7) {
            }
            zw1Var.O8 = bf2Var2;
            if (!z8) {
            }
            if (z8) {
            }
            i2 = i4;
            hn1Var = null;
        } else {
            if (view instanceof hn1) {
                hn1Var = (hn1) view;
                i = 0;
                bf2Var2 = null;
            } else {
                i = 0;
                bf2Var2 = null;
                hn1Var = null;
            }
            i2 = 0;
            pg7Var = null;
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
            boolean z9 = (bf2Var2 == null || bf2Var2.Hb.w1 || pg7Var == null || !pg7Var.m.j) ? false : true;
            if (z9) {
                canvas.save();
                float U1 = bf2Var2.U1(true);
                og7 og7Var = pg7Var.m;
                z2 = true;
                float f6 = og7Var.c + U1;
                f = 0.0f;
                canvas.clipRect(og7Var.a + U1 + og7Var.e + cm.M(4.0f), og7Var.b + og7Var.f + cm.M(4.0f), (f6 + og7Var.g) - cm.M(4.0f), (og7Var.d + og7Var.h) - cm.M(4.0f));
            } else {
                z2 = true;
                f = 0.0f;
            }
            if (bf2Var2 != null) {
                if2 if2Var = bf2Var2.Hb;
                if (if2Var.w1) {
                    canvas.save();
                    canvas.translate(bf2Var2.getX(), bf2Var2.getY());
                    bf2Var2.c1(canvas);
                    canvas.restore();
                    z3 = if2Var.h;
                } else if (z9) {
                    z3 = super.drawChild(canvas, view, j);
                }
                if (z9) {
                    canvas.restore();
                }
                if (bf2Var2 == null && bf2Var2.n2()) {
                    canvas.save();
                    canvas.translate(bf2Var2.getX(), bf2Var2.getPaddingTopAnimated() + bf2Var2.getY());
                    bf2Var2.h1(canvas);
                    canvas.restore();
                } else if (hn1Var != null) {
                    canvas.save();
                    canvas.translate(hn1Var.getX(), hn1Var.getY());
                    hn1Var.J(canvas);
                    canvas.restore();
                }
            }
            z3 = super.drawChild(canvas, view, j);
            if (z9) {
            }
            if (bf2Var2 == null) {
            }
            if (hn1Var != null) {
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
        if (bf2Var2 != null) {
            bf2Var2.R0(canvas);
        }
        if (view.getTranslationY() != f2) {
            canvas.restore();
        }
        if (view.getTranslationY() != f2) {
            canvas.save();
            canvas.translate(f2, view.getTranslationY());
        }
        if (bf2Var2 != null) {
            ug7 messageObject = bf2Var2.getMessageObject();
            mg7 currentPosition2 = bf2Var2.getCurrentPosition();
            if (!z8) {
                if (currentPosition2 != null) {
                    if (!currentPosition2.h) {
                        if (currentPosition2.a == 0) {
                        }
                        if (currentPosition2 == null || bf2Var2.getTransitionParams().D0 || bf2Var2.getTransitionParams().x0) {
                            if (currentPosition2 != null || (currentPosition2.l & bf2Var2.z()) != 0) {
                                this.o3.add(bf2Var2);
                            }
                            if (currentPosition2 != null) {
                                int i7 = currentPosition2.l;
                                if ((i7 & 8) != 0) {
                                }
                            }
                            this.p3.add(bf2Var2);
                        }
                        if (zw1Var.N8 != null && ((messageObject.l4() || ug7.Q4(messageObject.k)) && !messageObject.Y4() && MediaController.x().H(messageObject))) {
                            ImageReceiver photoImage = bf2Var2.getPhotoImage();
                            x = bf2Var2.getX() + photoImage.O0;
                            y = (zw1Var.D0.getY() + ((bf2Var2.getY() + bf2Var2.getPaddingTop()) + photoImage.P0)) - zw1Var.N8.getTop();
                            if (zw1Var.N8.getTranslationX() == x || zw1Var.N8.getTranslationY() != y) {
                                zw1Var.N8.setTranslationX(x);
                                zw1Var.N8.setTranslationY(y);
                                zw1Var.fragmentView.invalidate();
                                zw1Var.N8.invalidate();
                            }
                        }
                    }
                }
                if (currentPosition2 == null || currentPosition2.h) {
                    this.m3.add(bf2Var2);
                }
                if ((currentPosition2 == null || (currentPosition2.a == 0 && currentPosition2.c == 0)) && bf2Var2.m2()) {
                    this.n3.add(bf2Var2);
                }
                if (currentPosition2 == null) {
                }
                if (currentPosition2 != null) {
                }
                this.o3.add(bf2Var2);
                if (currentPosition2 != null) {
                }
                this.p3.add(bf2Var2);
                if (zw1Var.N8 != null) {
                    ImageReceiver photoImage2 = bf2Var2.getPhotoImage();
                    x = bf2Var2.getX() + photoImage2.O0;
                    y = (zw1Var.D0.getY() + ((bf2Var2.getY() + bf2Var2.getPaddingTop()) + photoImage2.P0)) - zw1Var.N8.getTop();
                    if (zw1Var.N8.getTranslationX() == x) {
                    }
                    zw1Var.N8.setTranslationX(x);
                    zw1Var.N8.setTranslationY(y);
                    zw1Var.fragmentView.invalidate();
                    zw1Var.N8.invalidate();
                }
            }
        }
        if (bf2Var != null) {
            ug7 messageObject2 = bf2Var.getMessageObject();
            mg7 currentPosition3 = bf2Var.getCurrentPosition();
            ImageReceiver avatarImage = bf2Var.getAvatarImage();
            if (avatarImage != null && zw1Var.r7() < 1.0f) {
                pg7 y7 = zw1Var.y7(messageObject2);
                if (!bf2Var.getMessageObject().Z) {
                    zw1Var.D0.getClass();
                    if (RecyclerView.U(view) != -1) {
                        z5 = z2;
                        z6 = (!zw1Var.D0.Z1 || (y7 != null && y7.m.j)) ? z2 : false;
                        paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                        if (bf2Var.m()) {
                            if (bf2Var.Ya) {
                                b2 = ((SparseArray) zw1Var.u9.j).indexOfValue(view);
                                if (b2 >= 0) {
                                    b2 = ((SparseArray) zw1Var.u9.j).keyAt(b2);
                                }
                            } else {
                                b2 = zw1Var.D0.W(view).b();
                            }
                            if (b2 >= 0) {
                                if (y7 != null) {
                                    ArrayList arrayList = y7.e;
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
                                                if (((mg7) arrayList.get(i8)).c > currentPosition3.d) {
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
                                        if (bf2Var.Ya) {
                                            if (zw1Var.D0.N(i3) != null) {
                                                if (view.getTranslationY() != 0.0f) {
                                                    canvas.restore();
                                                }
                                                avatarImage.u0(false, false);
                                                return z4;
                                            }
                                        } else if (((View) ((SparseArray) zw1Var.u9.j).get(i3)) != null) {
                                            if (view.getTranslationY() != 0.0f) {
                                                canvas.restore();
                                            }
                                            avatarImage.u0(false, false);
                                            return z4;
                                        }
                                        checkBoxTranslation = bf2Var.getCheckBoxTranslation() + bf2Var.getSlidingOffsetX();
                                        layoutHeight = (int) (bf2Var2.getLayoutHeight() + bf2Var2.getTransitionParams().j0 + ((int) (bf2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                        int measuredHeight = zw1Var.D0.getMeasuredHeight() - zw1Var.D0.getPaddingBottom();
                                        boolean z10 = ((!bf2Var.q1 || bf2Var.r1) && checkBoxTranslation == 0.0f) ? z2 : false;
                                        if (!bf2Var.O2() || bf2Var.getTransitionParams().l2) {
                                            if (bf2Var.getTransitionParams().l2) {
                                                float f7 = bf2Var.getTransitionParams().L1;
                                                if (!bf2Var.O2()) {
                                                    f7 = f4 - f7;
                                                }
                                                layoutHeight = (int) nk4.z(f4, f7, Math.min(layoutHeight, measuredHeight), layoutHeight * f7);
                                            }
                                        } else if (layoutHeight > measuredHeight) {
                                            layoutHeight = measuredHeight;
                                        }
                                        if (!z6 && view.getTranslationY() != 0.0f) {
                                            canvas.restore();
                                        }
                                        if (bf2Var.h()) {
                                            if (bf2Var.Ya) {
                                                b = ((SparseArray) zw1Var.u9.j).indexOfValue(view);
                                                if (b >= 0) {
                                                    b = ((SparseArray) zw1Var.u9.j).keyAt(b);
                                                }
                                            } else {
                                                b = zw1Var.D0.W(view).b();
                                            }
                                            if (b >= 0) {
                                                int i9 = b;
                                                float f8 = checkBoxTranslation;
                                                bf2 bf2Var4 = bf2Var;
                                                int i10 = 0;
                                                while (i10 < 20) {
                                                    i10++;
                                                    if (y7 != null) {
                                                        ArrayList arrayList2 = y7.e;
                                                        if (currentPosition3 != null) {
                                                            int indexOf2 = arrayList2.indexOf(currentPosition3);
                                                            if (indexOf2 < 0) {
                                                                break;
                                                            }
                                                            arrayList2.size();
                                                            pg7Var2 = y7;
                                                            if ((currentPosition3.l & 4) != 0) {
                                                                i9 = i9 + indexOf2 + 1;
                                                            } else {
                                                                i9++;
                                                                for (int i11 = indexOf2 - 1; i11 >= 0 && ((mg7) arrayList2.get(i11)).d >= currentPosition3.c; i11--) {
                                                                    i9++;
                                                                }
                                                            }
                                                            if (!bf2Var4.k()) {
                                                                ?? r02 = (View) ((SparseArray) zw1Var.u9.j).get(i9);
                                                                if (r02 == 0) {
                                                                    break;
                                                                }
                                                                paddingTop = r02.getPaddingTop() + r02.getTop();
                                                                if (!(r02 instanceof tv5)) {
                                                                    break;
                                                                }
                                                                r0 = (tv5) r02;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.h()) {
                                                                    bf2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                bf2Var4 = r0;
                                                                y7 = pg7Var2;
                                                            } else {
                                                                co9 N = zw1Var.D0.N(i9);
                                                                if (N == null) {
                                                                    break;
                                                                }
                                                                ?? r03 = N.a;
                                                                paddingTop = r03.getPaddingTop() + r03.getTop();
                                                                if (!(r03 instanceof bf2)) {
                                                                    break;
                                                                }
                                                                r0 = (tv5) r03;
                                                                checkBoxTranslation = r0.getCheckBoxTranslation() + r0.getSlidingOffsetX();
                                                                if (!z10 || checkBoxTranslation <= 0.0f) {
                                                                    checkBoxTranslation = f8;
                                                                }
                                                                if (!r0.h()) {
                                                                    bf2Var = r0;
                                                                    break;
                                                                }
                                                                f8 = checkBoxTranslation;
                                                                bf2Var4 = r0;
                                                                y7 = pg7Var2;
                                                            }
                                                        }
                                                    }
                                                    pg7Var2 = y7;
                                                    i9++;
                                                    if (!bf2Var4.k()) {
                                                    }
                                                }
                                                bf2Var = bf2Var4;
                                                checkBoxTranslation = f8;
                                            }
                                        }
                                        if (layoutHeight - cm.M(48.0f) < paddingTop) {
                                            layoutHeight = cm.M(48.0f) + paddingTop;
                                        }
                                        if (!bf2Var.m()) {
                                            int bottom = z6 ? view.getBottom() : (int) (bf2Var.getDeltaBottom() + bf2Var.getY() + bf2Var.getMeasuredHeight());
                                            if (layoutHeight > bottom) {
                                                layoutHeight = bottom;
                                            }
                                        }
                                        canvas.save();
                                        if (checkBoxTranslation != 0.0f) {
                                            canvas.translate(checkBoxTranslation, 0.0f);
                                        }
                                        if (bf2Var instanceof bf2) {
                                            bf2 bf2Var5 = bf2Var;
                                            if (bf2Var5.getCurrentMessagesGroup() != null && bf2Var5.getCurrentMessagesGroup().m.j) {
                                                layoutHeight = (int) (layoutHeight - bf2Var5.getTranslationY());
                                            }
                                        }
                                        if (z7) {
                                            avatarImage.P0 = layoutHeight - cm.M(44.0f);
                                        }
                                        if (bf2Var.a()) {
                                            f5 = 1.0f;
                                            avatarImage.setAlpha(1.0f - zw1Var.r7());
                                        } else {
                                            avatarImage.setAlpha(bf2Var.getAlpha() * (1.0f - zw1Var.r7()));
                                            canvas.scale(bf2Var.getScaleX(), bf2Var.getScaleY(), bf2Var.getPivotX() + bf2Var.getX(), bf2Var.getY() + (bf2Var.getHeight() >> 1));
                                            f5 = 1.0f;
                                        }
                                        if (z7) {
                                            avatarImage.u0(z2, false);
                                        }
                                        if (zw1Var.r7() <= 0.0f) {
                                            canvas.scale(f5 - zw1Var.r7(), f5 - zw1Var.r7(), avatarImage.v(), avatarImage.w());
                                            f3 = 0.0f;
                                            canvas.translate(zw1Var.r7() * cm.M(24.0f), 0.0f);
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
                                if (bf2Var.Ya) {
                                }
                                checkBoxTranslation = bf2Var.getCheckBoxTranslation() + bf2Var.getSlidingOffsetX();
                                layoutHeight = (int) (bf2Var2.getLayoutHeight() + bf2Var2.getTransitionParams().j0 + ((int) (bf2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                                int measuredHeight2 = zw1Var.D0.getMeasuredHeight() - zw1Var.D0.getPaddingBottom();
                                if (bf2Var.q1) {
                                }
                                if (bf2Var.O2()) {
                                }
                                if (bf2Var.getTransitionParams().l2) {
                                }
                                if (!z6) {
                                    canvas.restore();
                                }
                                if (bf2Var.h()) {
                                }
                                if (layoutHeight - cm.M(48.0f) < paddingTop) {
                                }
                                if (!bf2Var.m()) {
                                }
                                canvas.save();
                                if (checkBoxTranslation != 0.0f) {
                                }
                                if (bf2Var instanceof bf2) {
                                }
                                if (z7) {
                                }
                                if (bf2Var.a()) {
                                }
                                if (z7) {
                                }
                                if (zw1Var.r7() <= 0.0f) {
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
                        checkBoxTranslation = bf2Var.getCheckBoxTranslation() + bf2Var.getSlidingOffsetX();
                        layoutHeight = (int) (bf2Var2.getLayoutHeight() + bf2Var2.getTransitionParams().j0 + ((int) (bf2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                        int measuredHeight22 = zw1Var.D0.getMeasuredHeight() - zw1Var.D0.getPaddingBottom();
                        if (bf2Var.q1) {
                        }
                        if (bf2Var.O2()) {
                        }
                        if (bf2Var.getTransitionParams().l2) {
                        }
                        if (!z6) {
                        }
                        if (bf2Var.h()) {
                        }
                        if (layoutHeight - cm.M(48.0f) < paddingTop) {
                        }
                        if (!bf2Var.m()) {
                        }
                        canvas.save();
                        if (checkBoxTranslation != 0.0f) {
                        }
                        if (bf2Var instanceof bf2) {
                        }
                        if (z7) {
                        }
                        if (bf2Var.a()) {
                        }
                        if (z7) {
                        }
                        if (zw1Var.r7() <= 0.0f) {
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
                if (zw1Var.D0.Z1) {
                }
                paddingTop = view.getPaddingTop() + (!z6 ? view.getTop() : (int) view.getY());
                if (bf2Var.m()) {
                }
                z4 = z3;
                z7 = z5;
                f4 = 1.0f;
                checkBoxTranslation = bf2Var.getCheckBoxTranslation() + bf2Var.getSlidingOffsetX();
                layoutHeight = (int) (bf2Var2.getLayoutHeight() + bf2Var2.getTransitionParams().j0 + ((int) (bf2Var.getPaddingTopAnimated() + ((int) (0.0f + (!z6 ? view.getTop() : view.getY()))))));
                int measuredHeight222 = zw1Var.D0.getMeasuredHeight() - zw1Var.D0.getPaddingBottom();
                if (bf2Var.q1) {
                }
                if (bf2Var.O2()) {
                }
                if (bf2Var.getTransitionParams().l2) {
                }
                if (!z6) {
                }
                if (bf2Var.h()) {
                }
                if (layoutHeight - cm.M(48.0f) < paddingTop) {
                }
                if (!bf2Var.m()) {
                }
                canvas.save();
                if (checkBoxTranslation != 0.0f) {
                }
                if (bf2Var instanceof bf2) {
                }
                if (z7) {
                }
                if (bf2Var.a()) {
                }
                if (z7) {
                }
                if (zw1Var.r7() <= 0.0f) {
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
        jg2 jg2Var;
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
        xs1 xs1Var;
        zw1 zw1Var;
        float f7;
        float f8;
        float f9;
        float f10;
        xpa xpaVar;
        float f11;
        Paint paint;
        int i6;
        int i7;
        float f12;
        Drawable drawable;
        float f13;
        super.onDraw(canvas);
        zw1 zw1Var2 = this.K3;
        View view = zw1Var2.B9;
        if (view != null) {
            float slidingOffsetX = view instanceof bf2 ? ((bf2) view).getSlidingOffsetX() : view instanceof oj2 ? ((oj2) view).getWalletSlidingOffset() : 0.0f;
            if (!zw1Var2.C9 && !zw1Var2.I9 && this.w3 != 0.0f && slidingOffsetX != 0.0f) {
                long currentTimeMillis = System.currentTimeMillis();
                float f14 = ((currentTimeMillis - this.u3) / 180.0f) + this.v3;
                this.v3 = f14;
                if (f14 > 1.0f) {
                    this.v3 = 1.0f;
                    f14 = 1.0f;
                }
                this.u3 = currentTimeMillis;
                float interpolation = (1.0f - cm.F.getInterpolation(f14)) * this.w3;
                if (interpolation == 0.0f) {
                    this.w3 = 0.0f;
                }
                View view2 = zw1Var2.B9;
                if (view2 instanceof bf2) {
                    K1((bf2) view2, interpolation);
                }
                zw1Var2.Hc(interpolation);
                ug7 a = bie.a(zw1Var2.B9);
                if (a != null && (a.l4() || ug7.Q4(a.k))) {
                    zw1Var2.Dd(false, false);
                }
                float f15 = this.v3;
                if (f15 == 1.0f || f15 == 0.0f) {
                    zw1Var2.Hc(0.0f);
                    zw1Var2.B9 = null;
                }
                invalidate();
            }
            if (zw1Var2.B9 != null && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                ns4 ns4Var = this.C3;
                float f16 = ns4Var.a;
                float f17 = this.y3;
                float f18 = f16 / f17;
                if (f18 > 1.0f) {
                    this.G3 = true;
                }
                View view3 = zw1Var2.B9;
                float U1 = view3 instanceof bf2 ? ((bf2) view3).U1(false) : view3 instanceof oj2 ? ((oj2) view3).getWalletSlidingOffset() : 0.0f;
                ns4 ns4Var2 = this.A3;
                float f19 = ns4Var2.a;
                f3 = 255.0f;
                ns4 ns4Var3 = this.E3;
                f4 = 2.0f;
                j7b j7bVar = this.F3;
                j7b j7bVar2 = this.D3;
                if (f19 == 0.0f) {
                    j7bVar2.d();
                    zw1Var = zw1Var2;
                    i = 2;
                    j7bVar2.m.i = 0.0d;
                    ns4Var.a = 0.0f;
                    j7bVar.d();
                    j7bVar.m.i = 0.0d;
                    ns4Var3.a = 0.0f;
                    this.G3 = false;
                } else {
                    zw1Var = zw1Var2;
                    i = 2;
                }
                float a2 = ((float) j7bVar2.m.i) != f17 ? dff.a(((-U1) - cm.M(20.0f)) / cm.M(30.0f), 0.0f, 1.0f) : 1.0f;
                if (a2 == 1.0f) {
                    k7b k7bVar = j7bVar2.m;
                    f7 = 20.0f;
                    f8 = a2;
                    if (((float) k7bVar.i) != f17) {
                        double d = f17;
                        k7bVar.i = d;
                        j7bVar2.h();
                        j7bVar.m.i = d;
                        j7bVar.h();
                    }
                } else {
                    f7 = 20.0f;
                    f8 = a2;
                }
                float f20 = U1 <= ((float) (-cm.M(f7))) ? f17 : 0.0f;
                j7b j7bVar3 = this.B3;
                k7b k7bVar2 = j7bVar3.m;
                if (f20 != ((float) k7bVar2.i)) {
                    k7bVar2.i = f20;
                    if (!j7bVar3.f) {
                        j7bVar3.h();
                    }
                }
                float f21 = ns4Var2.a / f17;
                zw1Var2 = zw1Var;
                ug7 a3 = bie.a(zw1Var2.B9);
                float measuredWidth = (U1 * ((a3 == null || !a3.S3()) ? 1.0f : 0.5f)) + getMeasuredWidth();
                float measuredHeight = (zw1Var2.B9.getMeasuredHeight() / 2.0f) + zw1Var2.B9.getTop();
                if (this.G3) {
                    f10 = f18;
                    f9 = 0.0f;
                } else {
                    f9 = 1.0f - f18;
                    f10 = f21;
                }
                float measuredWidth2 = getMeasuredWidth();
                float backgroundSizeY = zw1Var2.p1.getBackgroundSizeY();
                float q7 = zw1Var2.q7(0.0f);
                xpa xpaVar2 = this.k3;
                xpaVar2.c(measuredWidth2, backgroundSizeY, 0.0f, q7);
                Paint paint2 = this.z3;
                if (f21 != 0.0f) {
                    RectF rectF = cm.P;
                    f = 1.0f;
                    f2 = 0.0f;
                    rectF.set((int) ((paint2.getStrokeWidth() / 2.0f) + (measuredWidth - (cm.M(16.0f) * f10))), (int) ((paint2.getStrokeWidth() / 2.0f) + (measuredHeight - (cm.M(16.0f) * f10))), (int) (((cm.M(16.0f) * f10) + measuredWidth) - (paint2.getStrokeWidth() / 2.0f)), (int) (((cm.M(16.0f) * f10) + measuredHeight) - (paint2.getStrokeWidth() / 2.0f)));
                    if (f18 == 0.0f) {
                        xpaVar2.a(paint2, f21);
                        f11 = f17;
                        xpaVar = xpaVar2;
                        paint = paint2;
                        canvas2 = canvas;
                        canvas2.drawArc(rectF, -90.0f, 360.0f * f8, false, paint);
                        RectF rectF2 = cm.P;
                        rectF2.set((int) (measuredWidth - (cm.M(16.0f) * f10)), (int) (measuredHeight - (cm.M(16.0f) * f10)), (int) ((cm.M(16.0f) * f10) + measuredWidth), (int) ((cm.M(16.0f) * f10) + measuredHeight));
                        this.H3.rewind();
                        Path.Direction direction = Path.Direction.CW;
                        this.H3.addRoundRect(rectF2, cm.M(16.0f) * f10, cm.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.H3, xpaVar.b(0.6f * f21 * f8, 1));
                        i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                        if (i6 == 0) {
                            i7 = i6;
                            rectF2.set((int) (measuredWidth - (cm.M(16.0f) * f9)), (int) (measuredHeight - (cm.M(16.0f) * f9)), (int) ((cm.M(16.0f) * f9) + measuredWidth), (int) ((cm.M(16.0f) * f9) + measuredHeight));
                            this.H3.rewind();
                            this.H3.addRoundRect(rectF2, cm.M(16.0f), cm.M(16.0f), direction);
                            canvas2.save();
                            canvas2.clipPath(this.H3, Region.Op.DIFFERENCE);
                        } else {
                            i7 = i6;
                        }
                        rectF2.set((int) (measuredWidth - (cm.M(16.0f) * f10)), (int) (measuredHeight - (cm.M(16.0f) * f10)), (int) ((cm.M(16.0f) * f10) + measuredWidth), (int) ((cm.M(16.0f) * f10) + measuredHeight));
                        this.H3.rewind();
                        this.H3.addRoundRect(rectF2, cm.M(16.0f) * f10, cm.M(16.0f) * f10, direction);
                        canvas2.drawPath(this.H3, xpaVar.b(0.4f * f21, 1));
                        if (i7 != 0) {
                            canvas2.restore();
                        }
                        f12 = ns4Var3.a / f11;
                        if (f12 != f2 && f12 != f) {
                            float f22 = f12 + f;
                            float strokeWidth = paint.getStrokeWidth();
                            f13 = (f - f12) * strokeWidth;
                            if (f13 != f2) {
                                rectF2.set((int) ((measuredWidth - (cm.M(16.0f) * f22)) + f13), (int) ((measuredHeight - (cm.M(16.0f) * f22)) + f13), (int) (((cm.M(16.0f) * f22) + measuredWidth) - f13), (int) (((cm.M(16.0f) * f22) + measuredHeight) - f13));
                                xpaVar.a(paint, f21);
                                paint.setStrokeWidth(f13);
                                canvas2.drawRoundRect(rectF2, cm.M(16.0f) * f22, cm.M(16.0f) * f22, paint);
                                paint.setStrokeWidth(strokeWidth);
                            }
                        }
                        int i8 = (int) (f21 * 255.0f);
                        f6c f6cVar = this.r2;
                        drawable = f6cVar == null ? f6cVar.getDrawable("drawableReplyIcon") : null;
                        if (drawable == null) {
                            drawable = j6c.P0("drawableReplyIcon");
                        }
                        drawable.setAlpha(i8);
                        drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                        drawable.draw(canvas2);
                        drawable.setAlpha(v18.d4);
                        if (zw1Var2.ta != f2 || zw1Var2.isInPreviewMode() || zw1Var2.vb || (i2 = zw1Var2.j4) == 3 || i2 == 1) {
                            jg2Var = zw1Var2.va;
                            if (jg2Var != null) {
                                jg2Var.S = 0.0f;
                                jg2Var.R = false;
                                return;
                            }
                            return;
                        }
                        canvas2.save();
                        if (zw1Var2.Aa != f2) {
                            float measuredHeight2 = zw1Var2.D0.getMeasuredHeight() - zw1Var2.ta;
                            zw1 zw1Var3 = zw1Var2.za;
                            f5 = (measuredHeight2 + (zw1Var3 == null ? f2 : zw1Var3.ua)) * zw1Var2.Aa;
                        } else {
                            f5 = f2;
                        }
                        float measuredHeight3 = (getMeasuredHeight() - zw1Var2.hb) - f5;
                        canvas2.translate(f2, measuredHeight3);
                        if (zw1Var2.va == null) {
                            i5 = ((e) zw1Var2).currentAccount;
                            jg2 jg2Var2 = new jg2(i5, zw1Var2.fragmentView, zw1Var2.o6, zw1Var2.ab, zw1Var2.bb, zw1Var2.c(), zw1Var2.Ka);
                            zw1Var2.va = jg2Var2;
                            jg2Var2.W = zw1Var2.Gd.e;
                            ArrayList arrayList = zw1Var2.gc;
                            if (arrayList == null || arrayList.isEmpty()) {
                                boolean z = zw1Var2.A4;
                                jg2 jg2Var3 = zw1Var2.va;
                                if (z) {
                                    jg2Var3.g();
                                } else {
                                    jg2Var3.e();
                                }
                            } else {
                                zw1Var2.va.f((TLRPC.Chat) zw1Var2.gc.get(0));
                            }
                            jg2 jg2Var4 = zw1Var2.va;
                            jg2Var4.J.H();
                            rm rmVar = jg2Var4.p0;
                            if (rmVar != null && (xs1Var = jg2Var4.e0) != null) {
                                rmVar.b(xs1Var);
                            }
                            v18.f(jg2Var4.i0).b(jg2Var4, i);
                        }
                        jg2 jg2Var5 = zw1Var2.va;
                        int measuredWidth3 = getMeasuredWidth() - (zw1Var2.i8() ? cm.M(71.0f) : 0);
                        ImageReceiver imageReceiver = jg2Var5.J;
                        TextPaint textPaint2 = jg2Var5.f;
                        TextPaint textPaint3 = jg2Var5.h;
                        boolean z2 = jg2Var5.b0;
                        if (measuredWidth3 == jg2Var5.c) {
                            if (!z2 || (r12 = jg2Var5.L) == null) {
                                f6 = 71.0f;
                            } else {
                                f6 = 71.0f;
                                textPaint = textPaint2;
                            }
                            float min = Math.min(f, zw1Var2.ta / cm.M(110.0f));
                            float X1 = zw1Var2.i8() ? cm.X1(zw1Var2.r7(), cm.M(32.0f), cm.M(f6)) : 0.0f;
                            float f23 = -(zw1Var2.x7(akc.c) + zw1Var2.X.getInputBubbleHeight() + zw1Var2.w.d() + cm.M(10.0f));
                            canvas2.translate(X1, f23);
                            zw1Var2.va.o0.c(getMeasuredWidth(), zw1Var2.p1.getBackgroundSizeY(), X1, zw1Var2.q7(measuredHeight3 + f23));
                            zw1Var2.va.a(canvas2, zw1Var2.D0, min, 1.0f - zw1Var2.Aa);
                            canvas2.restore();
                            if (zw1Var2.za != null) {
                                canvas2.saveLayerAlpha(0.0f, 0.0f, r2.D0.getMeasuredWidth(), zw1Var2.za.D0.getMeasuredHeight(), (int) (zw1Var2.Aa * f3), 31);
                                canvas2.translate(0.0f, (getMeasuredHeight() - zw1Var2.ta) - f5);
                                zw1Var2.za.D0.draw(canvas2);
                                canvas2.restore();
                                return;
                            }
                            return;
                        }
                        f6 = 71.0f;
                        textPaint = textPaint2;
                        jg2Var5.d = cm.M(56.0f) / f4;
                        jg2Var5.c = measuredWidth3;
                        TLRPC.Chat chat = jg2Var5.K;
                        if (chat != null) {
                            M0 = chat.title;
                        } else {
                            TLRPC.TL_forumTopic tL_forumTopic = jg2Var5.L;
                            if (tL_forumTopic != null) {
                                M0 = tL_forumTopic.title;
                            } else {
                                if (z2) {
                                    i3 = 0;
                                    M0 = on6.a0(null, null, 2131743828, ep7.s1(jg2Var5.i0).M0(Long.valueOf(-jg2Var5.m0)).title);
                                } else {
                                    i3 = 0;
                                    M0 = on6.M0(2131743831, null);
                                }
                                int measureText = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                                jg2Var5.y = measureText;
                                int z3 = y40.z(60.0f, jg2Var5.c, measureText);
                                jg2Var5.y = z3;
                                jg2Var5.s = gib.c(M0, textPaint, z3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z3, 1, true);
                                if (!jg2Var5.Z) {
                                    M02 = on6.M0(2131743829, null);
                                    M03 = on6.M0(2131745933, null);
                                } else if (z2) {
                                    M02 = on6.M0(2131743827, null);
                                    M03 = on6.M0(2131745932, null);
                                } else {
                                    boolean z4 = jg2Var5.a0;
                                    if (z4 && (i4 = jg2Var5.a) != jg2Var5.j0 && i4 != 0) {
                                        M02 = on6.M0(2131743833, null);
                                        M03 = on6.M0(2131745936, null);
                                    } else if (z4) {
                                        M02 = on6.M0(2131743830, null);
                                        M03 = on6.M0(2131745934, null);
                                    } else {
                                        M02 = on6.M0(2131743832, null);
                                        M03 = on6.M0(2131745935, null);
                                    }
                                }
                                int measureText2 = (int) textPaint3.measureText(M02);
                                jg2Var5.H = measureText2;
                                jg2Var5.H = y40.z(60.0f, jg2Var5.c, measureText2);
                                int i9 = jg2Var5.H;
                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                jg2Var5.w = new StaticLayout(M02, textPaint3, i9, alignment, 1.0f, 0.0f, false);
                                int measureText3 = (int) textPaint3.measureText(M03);
                                jg2Var5.I = measureText3;
                                jg2Var5.I = y40.z(60.0f, jg2Var5.c, measureText3);
                                jg2Var5.x = new StaticLayout(M03, textPaint3, jg2Var5.I, alignment, 1.0f, 0.0f, false);
                                imageReceiver.h0((jg2Var5.c / f4) - (cm.M(40.0f) / f4), (cm.M(12.0f) + jg2Var5.d) - (cm.M(40.0f) / f4), cm.M(40.0f), cm.M(40.0f));
                                imageReceiver.p0((int) (cm.M(40.0f) / f4));
                                jg2Var5.g0.d(cm.M(28.0f), cm.M(100.0f));
                                if (z2) {
                                    jg2Var5.M = jg2Var5.L == null ? 0L : r4.id;
                                }
                                float min2 = Math.min(f, zw1Var2.ta / cm.M(110.0f));
                                if (zw1Var2.i8()) {
                                }
                                float f232 = -(zw1Var2.x7(akc.c) + zw1Var2.X.getInputBubbleHeight() + zw1Var2.w.d() + cm.M(10.0f));
                                canvas2.translate(X1, f232);
                                zw1Var2.va.o0.c(getMeasuredWidth(), zw1Var2.p1.getBackgroundSizeY(), X1, zw1Var2.q7(measuredHeight3 + f232));
                                zw1Var2.va.a(canvas2, zw1Var2.D0, min2, 1.0f - zw1Var2.Aa);
                                canvas2.restore();
                                if (zw1Var2.za != null) {
                                }
                            }
                        }
                        i3 = 0;
                        int measureText4 = (int) textPaint.measureText((CharSequence) M0, i3, M0.length());
                        jg2Var5.y = measureText4;
                        int z32 = y40.z(60.0f, jg2Var5.c, measureText4);
                        jg2Var5.y = z32;
                        jg2Var5.s = gib.c(M0, textPaint, z32, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, z32, 1, true);
                        if (!jg2Var5.Z) {
                        }
                        int measureText22 = (int) textPaint3.measureText(M02);
                        jg2Var5.H = measureText22;
                        jg2Var5.H = y40.z(60.0f, jg2Var5.c, measureText22);
                        int i92 = jg2Var5.H;
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                        jg2Var5.w = new StaticLayout(M02, textPaint3, i92, alignment2, 1.0f, 0.0f, false);
                        int measureText32 = (int) textPaint3.measureText(M03);
                        jg2Var5.I = measureText32;
                        jg2Var5.I = y40.z(60.0f, jg2Var5.c, measureText32);
                        jg2Var5.x = new StaticLayout(M03, textPaint3, jg2Var5.I, alignment2, 1.0f, 0.0f, false);
                        imageReceiver.h0((jg2Var5.c / f4) - (cm.M(40.0f) / f4), (cm.M(12.0f) + jg2Var5.d) - (cm.M(40.0f) / f4), cm.M(40.0f), cm.M(40.0f));
                        imageReceiver.p0((int) (cm.M(40.0f) / f4));
                        jg2Var5.g0.d(cm.M(28.0f), cm.M(100.0f));
                        if (z2) {
                        }
                        float min22 = Math.min(f, zw1Var2.ta / cm.M(110.0f));
                        if (zw1Var2.i8()) {
                        }
                        float f2322 = -(zw1Var2.x7(akc.c) + zw1Var2.X.getInputBubbleHeight() + zw1Var2.w.d() + cm.M(10.0f));
                        canvas2.translate(X1, f2322);
                        zw1Var2.va.o0.c(getMeasuredWidth(), zw1Var2.p1.getBackgroundSizeY(), X1, zw1Var2.q7(measuredHeight3 + f2322));
                        zw1Var2.va.a(canvas2, zw1Var2.D0, min22, 1.0f - zw1Var2.Aa);
                        canvas2.restore();
                        if (zw1Var2.za != null) {
                        }
                    } else {
                        canvas2 = canvas;
                        f11 = f17;
                        xpaVar = xpaVar2;
                    }
                } else {
                    canvas2 = canvas;
                    xpaVar = xpaVar2;
                    f = 1.0f;
                    f2 = 0.0f;
                    f11 = f17;
                }
                paint = paint2;
                RectF rectF22 = cm.P;
                rectF22.set((int) (measuredWidth - (cm.M(16.0f) * f10)), (int) (measuredHeight - (cm.M(16.0f) * f10)), (int) ((cm.M(16.0f) * f10) + measuredWidth), (int) ((cm.M(16.0f) * f10) + measuredHeight));
                this.H3.rewind();
                Path.Direction direction2 = Path.Direction.CW;
                this.H3.addRoundRect(rectF22, cm.M(16.0f) * f10, cm.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.H3, xpaVar.b(0.6f * f21 * f8, 1));
                i6 = (f9 > f2 ? 1 : (f9 == f2 ? 0 : -1));
                if (i6 == 0) {
                }
                rectF22.set((int) (measuredWidth - (cm.M(16.0f) * f10)), (int) (measuredHeight - (cm.M(16.0f) * f10)), (int) ((cm.M(16.0f) * f10) + measuredWidth), (int) ((cm.M(16.0f) * f10) + measuredHeight));
                this.H3.rewind();
                this.H3.addRoundRect(rectF22, cm.M(16.0f) * f10, cm.M(16.0f) * f10, direction2);
                canvas2.drawPath(this.H3, xpaVar.b(0.4f * f21, 1));
                if (i7 != 0) {
                }
                f12 = ns4Var3.a / f11;
                if (f12 != f2) {
                    float f222 = f12 + f;
                    float strokeWidth2 = paint.getStrokeWidth();
                    f13 = (f - f12) * strokeWidth2;
                    if (f13 != f2) {
                    }
                }
                int i82 = (int) (f21 * 255.0f);
                f6c f6cVar2 = this.r2;
                if (f6cVar2 == null) {
                }
                if (drawable == null) {
                }
                drawable.setAlpha(i82);
                drawable.setBounds((int) (measuredWidth - ((drawable.getIntrinsicWidth() / 2) * f10)), (int) (measuredHeight - ((drawable.getIntrinsicHeight() / 2) * f10)), (int) (((drawable.getIntrinsicWidth() / 2) * f10) + measuredWidth), (int) (((drawable.getIntrinsicHeight() / 2) * f10) + measuredHeight));
                drawable.draw(canvas2);
                drawable.setAlpha(v18.d4);
                if (zw1Var2.ta != f2) {
                }
                jg2Var = zw1Var2.va;
                if (jg2Var != null) {
                }
            }
        }
        canvas2 = canvas;
        f = 1.0f;
        f2 = 0.0f;
        f3 = 255.0f;
        f4 = 2.0f;
        i = 2;
        if (zw1Var2.ta != f2) {
        }
        jg2Var = zw1Var2.va;
        if (jg2Var != null) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.K3.h == null) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
            if (collectionInfo != null) {
                accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.getRowCount(), 1, false));
            }
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        jh9 jh9Var;
        a aVar;
        zw1 zw1Var = this.K3;
        ov1 ov1Var = zw1Var.A9;
        ov1Var.getClass();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cm.r(ov1Var.f0);
            ov1Var.z = false;
        }
        if (!this.Z1 && ((jh9Var = zw1Var.Da) == null || !jh9Var.a())) {
            boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            aVar = ((e) zw1Var).actionBar;
            if (aVar.B() || zw1Var.f8()) {
                return onInterceptTouchEvent;
            }
            J1(motionEvent);
            if (onInterceptTouchEvent || zw1Var.E9) {
                return true;
            }
        }
        return false;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xs1 xs1Var;
        iv1 iv1Var;
        View view;
        ug7 messageObject;
        zw1 zw1Var = this.K3;
        if (zw1Var.Jb && zw1Var.Ib && getMeasuredHeight() > 0 && getPaddingTop() <= 0) {
            zw1Var.ja = true;
            zw1Var.Xc();
        }
        if (zw1Var.Jb && zw1Var.Ib && getMeasuredHeight() > 0 && getPaddingTop() > 0 && zw1Var.G0 != null) {
            zw1Var.Jb = false;
            zw1Var.F0.G = false;
            ug7 ug7Var = (ug7) zw1Var.J6[0].get(zw1Var.Kb);
            int indexOf = ug7Var != null ? zw1Var.P6.indexOf(ug7Var) : -1;
            if (indexOf >= 0) {
                int i5 = zw1Var.G0.N + indexOf;
                int M = cm.M(zw1Var.Nb ? 47.0f : 102.0f);
                int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - ((int) zw1Var.V9)) - M;
                int b7 = zw1Var.b7(ug7Var, false);
                at1 at1Var = zw1Var.F0;
                if (b7 <= measuredHeight) {
                    at1Var.h1(i5, 0, true);
                } else {
                    at1Var.h1(i5, Math.max(cm.M(50.0f) + zw1Var.m7(ug7Var), M), false);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (zw1Var.Kb != 0 && (xs1Var = zw1Var.D0) != null && (iv1Var = zw1Var.G0) != null && !iv1Var.R && !xs1Var.Z1) {
            int childCount = xs1Var.getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    view = null;
                    break;
                }
                view = zw1Var.D0.getChildAt(i6);
                if ((view instanceof bf2) && (messageObject = ((bf2) view).getMessageObject()) != null && messageObject.f1() == zw1Var.Kb && ug7.B0(messageObject.k) == zw1Var.o6) {
                    break;
                } else {
                    i6++;
                }
            }
            int i7 = zw1Var.Lb;
            if (view == null) {
                if (i7 != Integer.MIN_VALUE) {
                    zw1Var.cb();
                }
            } else if (i7 != Integer.MIN_VALUE) {
                int top = view.getTop() - i7;
                if (top != 0) {
                    zw1Var.D0.scrollBy(0, top);
                }
            } else if (zw1Var.D0.getPaddingTop() > 0 && !zw1Var.Jb) {
                zw1Var.Lb = view.getTop();
            }
        }
        int i8 = this.l3;
        int i9 = i3 - i;
        if (i8 != i9) {
            if (i8 != 0) {
                zw1Var.K7(false);
            }
            this.l3 = i9;
        }
        int measuredHeight2 = getMeasuredHeight();
        if (this.J3 != measuredHeight2) {
            this.I3 = true;
            zs1 zs1Var = zw1Var.E0;
            if (zs1Var != null) {
                zs1Var.g();
            }
            zw1Var.u9.a();
            this.I3 = false;
            this.J3 = measuredHeight2;
        }
        zw1Var.m6 = false;
        ov1 ov1Var = zw1Var.A9;
        if (ov1Var != null && ov1Var.w()) {
            zw1Var.A9.v();
        }
        zw1Var.S7();
        zw1Var.k8();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        jg2 jg2Var;
        zw1 zw1Var = this.K3;
        fo0 fo0Var = zw1Var.Gd;
        ov1 ov1Var = zw1Var.A9;
        ov1Var.getClass();
        final byte b = 3;
        final byte b2 = 0;
        final byte b3 = 1;
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            cm.r(ov1Var.f0);
            ov1Var.z = false;
        }
        if (motionEvent.getAction() == 0) {
            zw1Var.Ya = true;
        }
        if (zw1Var.ta != 0.0f && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            float min = Math.min(1.0f, zw1Var.ta / cm.M(110.0f));
            final byte b4 = 2;
            if (motionEvent.getAction() != 1 || min != 1.0f || (jg2Var = zw1Var.va) == null || jg2Var.V) {
                jg2 jg2Var2 = zw1Var.va;
                if (jg2Var2 != null && jg2Var2.V) {
                    long currentTimeMillis = System.currentTimeMillis();
                    jg2 jg2Var3 = zw1Var.va;
                    if (currentTimeMillis - jg2Var3.Y < 500 && jg2Var3.Q) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        zw1Var.wa = animatorSet;
                        if (zw1Var.va != null) {
                            fo0Var.a(false, true);
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(zw1Var.ta, cm.M(111.0f));
                        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vs1
                            public final /* synthetic */ xs1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b3;
                                xs1 xs1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        zw1 zw1Var2 = xs1Var.K3;
                                        zw1Var2.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var2.D0.invalidate();
                                        break;
                                    case 1:
                                        zw1 zw1Var3 = xs1Var.K3;
                                        zw1Var3.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var3.D0.invalidate();
                                        break;
                                    case 2:
                                        zw1 zw1Var4 = xs1Var.K3;
                                        zw1Var4.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var4.D0.invalidate();
                                        break;
                                    default:
                                        zw1 zw1Var5 = xs1Var.K3;
                                        zw1Var5.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var5.D0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat.setDuration(400L);
                        ofFloat.setInterpolator(i83.f);
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(cm.M(111.0f), 0.0f);
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vs1
                            public final /* synthetic */ xs1 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b5 = b4;
                                xs1 xs1Var = this.b;
                                switch (b5) {
                                    case 0:
                                        zw1 zw1Var2 = xs1Var.K3;
                                        zw1Var2.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var2.D0.invalidate();
                                        break;
                                    case 1:
                                        zw1 zw1Var3 = xs1Var.K3;
                                        zw1Var3.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var3.D0.invalidate();
                                        break;
                                    case 2:
                                        zw1 zw1Var4 = xs1Var.K3;
                                        zw1Var4.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var4.D0.invalidate();
                                        break;
                                    default:
                                        zw1 zw1Var5 = xs1Var.K3;
                                        zw1Var5.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        zw1Var5.D0.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat2.setStartDelay(600L);
                        ofFloat2.setDuration(250L);
                        ofFloat2.setInterpolator(fe2.V);
                        animatorSet.playSequentially(ofFloat, ofFloat2);
                        animatorSet.start();
                    }
                }
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(zw1Var.ta, 0.0f);
                zw1Var.wa = ofFloat3;
                if (zw1Var.va != null) {
                    fo0Var.a(false, true);
                }
                ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vs1
                    public final /* synthetic */ xs1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b;
                        xs1 xs1Var = this.b;
                        switch (b5) {
                            case 0:
                                zw1 zw1Var2 = xs1Var.K3;
                                zw1Var2.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var2.D0.invalidate();
                                break;
                            case 1:
                                zw1 zw1Var3 = xs1Var.K3;
                                zw1Var3.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var3.D0.invalidate();
                                break;
                            case 2:
                                zw1 zw1Var4 = xs1Var.K3;
                                zw1Var4.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var4.D0.invalidate();
                                break;
                            default:
                                zw1 zw1Var5 = xs1Var.K3;
                                zw1Var5.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var5.D0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat3.setDuration(250L);
                ofFloat3.setInterpolator(fe2.V);
                ofFloat3.start();
            } else if (jg2Var.O != 1.0f) {
                float f = zw1Var.ta;
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, cm.M(8.0f) + f);
                zw1Var.wa = ofFloat4;
                ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vs1
                    public final /* synthetic */ xs1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        xs1 xs1Var = this.b;
                        switch (b5) {
                            case 0:
                                zw1 zw1Var2 = xs1Var.K3;
                                zw1Var2.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var2.D0.invalidate();
                                break;
                            case 1:
                                zw1 zw1Var3 = xs1Var.K3;
                                zw1Var3.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var3.D0.invalidate();
                                break;
                            case 2:
                                zw1 zw1Var4 = xs1Var.K3;
                                zw1Var4.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var4.D0.invalidate();
                                break;
                            default:
                                zw1 zw1Var5 = xs1Var.K3;
                                zw1Var5.ta = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                zw1Var5.D0.invalidate();
                                break;
                        }
                    }
                });
                ofFloat4.setDuration(200L);
                i83 i83Var = i83.f;
                ofFloat4.setInterpolator(i83Var);
                ofFloat4.start();
                final jg2 jg2Var4 = zw1Var.va;
                fq1 fq1Var = new fq1(this, (byte) 5);
                AnimatorSet animatorSet2 = jg2Var4.N;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    jg2Var4.N.cancel();
                }
                jg2Var4.c0 = fq1Var;
                jg2Var4.N = new AnimatorSet();
                ValueAnimator ofFloat5 = ValueAnimator.ofFloat(jg2Var4.O, 1.0f);
                ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hg2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b2;
                        jg2 jg2Var5 = jg2Var4;
                        jg2Var5.getClass();
                        switch (b5) {
                            case 0:
                                jg2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                jg2Var5.X.invalidate();
                                xs1 xs1Var = jg2Var5.e0;
                                if (xs1Var != null) {
                                    xs1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                jg2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xs1 xs1Var2 = jg2Var5.e0;
                                if (xs1Var2 != null) {
                                    xs1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(jg2Var4.P, 0.0f);
                ofFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hg2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b5 = b3;
                        jg2 jg2Var5 = jg2Var4;
                        jg2Var5.getClass();
                        switch (b5) {
                            case 0:
                                jg2Var5.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                jg2Var5.X.invalidate();
                                xs1 xs1Var = jg2Var5.e0;
                                if (xs1Var != null) {
                                    xs1Var.invalidate();
                                    break;
                                }
                                break;
                            default:
                                jg2Var5.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xs1 xs1Var2 = jg2Var5.e0;
                                if (xs1Var2 != null) {
                                    xs1Var2.invalidate();
                                    break;
                                }
                                break;
                        }
                    }
                });
                jg2Var4.N.addListener(new fa1((Object) jg2Var4, (byte) 25));
                jg2Var4.N.playTogether(ofFloat5, ofFloat6);
                jg2Var4.N.setDuration(120L);
                jg2Var4.N.setInterpolator(i83Var);
                jg2Var4.N.start();
            } else {
                zw1Var.M4();
            }
        }
        if (!this.Z1) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            aVar = ((e) zw1Var).actionBar;
            if (aVar.B() || zw1Var.f8()) {
                return onTouchEvent;
            }
            J1(motionEvent);
            if (zw1Var.I9 || zw1Var.E9 || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // bn9
    public final void r1(View view, float f, float f2, boolean z) {
        pg7 currentMessagesGroup;
        super.r1(view, f, f2, z);
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            ug7 messageObject = bf2Var.getMessageObject();
            if (messageObject.N3() || messageObject.Z2() || (currentMessagesGroup = bf2Var.getCurrentMessagesGroup()) == null) {
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != view && (childAt instanceof bf2)) {
                    bf2 bf2Var2 = (bf2) childAt;
                    if (bf2Var2.getCurrentMessagesGroup() == currentMessagesGroup) {
                        bf2Var2.setPressed(z);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.K3.m9 != null) {
            return false;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        j2a n4;
        mmd mmdVar;
        super.requestDisallowInterceptTouchEvent(z);
        View view = this.K3.B9;
        if (view != null) {
            if ((view instanceof bf2) && (n4 = ((bf2) view).n4()) != null && (mmdVar = n4.j0) != null && n4.k0 && mmdVar.w && !mmdVar.E) {
                if (!mmdVar.x) {
                    return;
                }
                if (!mmdVar.y && (mmdVar.L & 3) != 1) {
                    return;
                }
            }
            J1(null);
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I3) {
            return;
        }
        jx1 jx1Var = this.K3.Vc;
        if (jx1Var.b != 0) {
            int childCount = jx1Var.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                jx1Var.a.getChildAt(i).forceLayout();
            }
        }
        super.requestLayout();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView
    public final void setItemAnimator(ln9 ln9Var) {
        if (this.Z1) {
            return;
        }
        super.setItemAnimator(ln9Var);
    }

    @Override // bn9, android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            zw1 zw1Var = this.K3;
            zw1Var.R7();
            zw1Var.T7();
        }
    }
}
