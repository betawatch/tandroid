// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w93 extends FrameLayout implements hrd {
    public final Drawable a;
    public final Rect b;
    public final Paint c;
    public final int[] d;
    public final HashMap e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    private final Path w;
    public final /* synthetic */ x93 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w93(x93 x93Var, Context context) {
        super(context);
        this.x = x93Var;
        Rect rect = new Rect();
        this.b = rect;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new int[4];
        this.e = new HashMap();
        this.f = 0.0f;
        this.h = 0.0f;
        this.n = 1.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.w = new Path();
        Drawable mutate = context.getDrawable(R.drawable.reactions_bubble_shadow).mutate();
        this.a = mutate;
        int M = an.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = ord.Ee;
        krd krdVar = x93Var.t;
        qsd.x(this, mutate, i, krdVar, PorterDuff.Mode.MULTIPLY);
        if (x93Var.z == 2) {
            paint.setColor(gr2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(ord.u0(ord.A8, krdVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0451  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        HashMap hashMap;
        byte b;
        float f2;
        RectF rectF;
        float f3;
        RectF rectF2;
        byte b2;
        vl9 vl9Var;
        byte b3;
        vl9 vl9Var2;
        byte b4;
        float f4;
        gn gnVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        vl9 vl9Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        vl9 vl9Var4;
        RectF rectF7;
        gn gnVar2;
        int[] iArr;
        gn gnVar3;
        float f10;
        byte b6;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        jm9 jm9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        x93 x93Var = this.x;
        RectF rectF8 = x93Var.f;
        byte b8 = x93Var.z;
        RectF rectF9 = x93Var.i;
        t93 t93Var = x93Var.m;
        vl9 vl9Var5 = x93Var.n;
        if (x93Var.l) {
            float i4 = Utilities.i(x93Var.j, 1.0f, 0.0f);
            RectF rectF10 = an.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(vl9Var5.x);
                rectF8.offset(x93Var.g, x93Var.h);
            }
            an.Z1(x93Var.j, rectF8, rectF10, rectF9);
            float V1 = an.V1(x93Var.e, an.M(b8 == 5 ? 20.0f : 8.0f), x93Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (vl9Var5.getDelegate() != null && vl9Var5.getDelegate().F0())) {
                f = 1.0f;
                ul9 delegate = vl9Var5.getDelegate();
                float x = getX();
                w93 w93Var = x93Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.s0(canvas, rectF9, V1, x, b8 == 1 ? w93Var.getY() - an.m : w93Var.getY() + x93Var.c.getY(), e38.d4, true);
                canvas2 = canvas;
                rectF = rectF9;
            } else {
                int i5 = (int) (Utilities.i(i4 / 0.05f, 1.0f, 0.0f) * 255.0f);
                Drawable drawable = this.a;
                drawable.setAlpha(i5);
                int i6 = (int) rectF9.left;
                Rect rect = this.b;
                f = 1.0f;
                drawable.setBounds(i6 - rect.left, ((int) rectF9.top) - rect.top, ((int) rectF9.right) + rect.right, ((int) rectF9.bottom) + rect.bottom);
                eo0 eo0Var = x93Var.A;
                Paint paint = this.c;
                if (eo0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = an.Q;
                    rectF10.round(rect2);
                    rect2.inset(-an.M(8.0f), -an.M(8.0f));
                    x93Var.A.setBounds(rect2);
                    x93Var.A.setAlpha(paint.getAlpha());
                    x93Var.A.s(V1);
                    x93Var.A.draw(canvas2);
                } else {
                    drawable.draw(canvas2);
                    canvas2.drawRoundRect(rectF9, V1, V1, paint);
                }
                rectF = rectF9;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                z = true;
            }
            if (vl9Var5.V0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = vl9Var5.V0.getY() + rectF.top;
                if (b8 == 3 || b8 == b) {
                    b7 = 5;
                } else {
                    b7 = 5;
                    if (b8 != 5) {
                        f20 = 0.0f;
                        canvas2.translate(f21, y - f20);
                        rectF2 = rectF8;
                        f3 = V1;
                        b2 = b7;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, vl9Var5.V0.getMeasuredWidth(), vl9Var5.V0.getMeasuredHeight(), (int) ((f - x93Var.j) * vl9Var5.V0.getAlpha() * f2), 31);
                        vl9Var5.V0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = vl9Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = V1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, vl9Var5.V0.getMeasuredWidth(), vl9Var5.V0.getMeasuredHeight(), (int) ((f - x93Var.j) * vl9Var5.V0.getAlpha() * f2), 31);
                vl9Var5.V0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = V1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - vl9Var5.x.width()) + (rectF.left - vl9Var5.x.left);
            if (x93Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - vl9Var5.x.height()) + (rectF.top - vl9Var5.x.top));
                float max = (Math.max(0.25f, Math.min(vl9Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                vl9Var5.c(vl9Var5.I * max, max, vl9Var5.J * max, vl9Var5.Q0 == b2 ? e38.d4 : (int) kl4.h(1.0f, vl9Var5.A0, Utilities.i(vl9Var5.A0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                vl9Var = vl9Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                vl9Var = vl9Var5;
            }
            if (b8 == b3) {
                this.w.rewind();
                this.w.addRoundRect(rectF, f3, f3, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.w);
            }
            this.f = 0.0f;
            this.h = 0.0f;
            this.n = 1.0f;
            this.r = 0.0f;
            this.s = 0.0f;
            if (vl9Var != null) {
                for (int childCount = t93Var.l0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (t93Var.l0.getChildAt(childCount) instanceof zia) {
                        zia ziaVar = (zia) t93Var.l0.getChildAt(childCount);
                        if (ziaVar.y && (jm9Var = ziaVar.x) != null) {
                            hashMap.put(jm9Var, ziaVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, kl4.z(1.0f, x93Var.j, vl9Var.d() + vl9Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (t93Var.m0.getVisibility() == 0 ? t93Var.m0.getAlpha() : 0.0f), 1.0f - x93Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (t93Var.l0.getX() + t93Var.getX());
                int y2 = (int) (t93Var.l0.getY() + t93Var.getY());
                boolean z2 = t93Var.h0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (an.M(36.0f) * x93Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, t93Var.l0.getMeasuredWidth() + y2, t93Var.l0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < vl9Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? vl9Var.D0 : vl9Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        vl9Var3 = vl9Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof tl9) {
                            tl9 tl9Var = (tl9) childAt;
                            sl9 sl9Var = tl9Var.a;
                            sl9 sl9Var2 = tl9Var.b;
                            b29 b29Var = tl9Var.f;
                            if (b29Var != null) {
                                b29Var.setAlpha(1.0f - x93Var.j);
                            }
                            zia ziaVar2 = (zia) hashMap.get(tl9Var.e);
                            if (ziaVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= vl9Var.b.getX();
                                    f10 = y3 - vl9Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((t93Var.l0.getX() + (t93Var.getX() + ziaVar2.getX())) - sl9Var2.getX()) - an.M(1.0f);
                                float y4 = (t93Var.l0.getY() + (t93Var.k0.getY() + (t93Var.getY() + ziaVar2.getY()))) - sl9Var2.getY();
                                float measuredWidth = ziaVar2.getMeasuredWidth();
                                if (ziaVar2.N) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float V12 = an.V1(x3, f13, x93Var.j);
                                        float f24 = x3;
                                        float V13 = an.V1(f10, f23, x93Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / sl9Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = an.V1(1.0f, measuredWidth2, x93Var.j);
                                        if (tl9Var.H != 0) {
                                            f14 = an.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (tl9Var.x) {
                                            f14 = an.M(6.0f);
                                            f15 = f14;
                                            f16 = f15;
                                            f17 = f16;
                                            canvas2.translate(V12, V13);
                                            canvas2.scale(f9, f9);
                                            if (this.f == 0.0f || this.h != 0.0f) {
                                                f18 = f14;
                                                rectF6 = rectF2;
                                            } else {
                                                rectF6 = rectF2;
                                                f18 = f14;
                                                this.f = an.V1((rectF6.left + f24) - f13, 0.0f, x93Var.j);
                                                this.h = an.V1((rectF6.top + f25) - f23, 0.0f, x93Var.j);
                                                this.n = an.V1(1.0f / measuredWidth2, 1.0f, x93Var.j);
                                                this.r = f13;
                                                this.s = f23;
                                            }
                                            f6 = f18;
                                            f7 = f15;
                                            f5 = f16;
                                            f8 = f17;
                                        } else {
                                            f14 = 0.0f;
                                            f15 = 0.0f;
                                            f16 = 0.0f;
                                        }
                                        f17 = 0.0f;
                                        canvas2.translate(V12, V13);
                                        canvas2.scale(f9, f9);
                                        if (this.f == 0.0f) {
                                        }
                                        f18 = f14;
                                        rectF6 = rectF2;
                                        f6 = f18;
                                        f7 = f15;
                                        f5 = f16;
                                        f8 = f17;
                                    }
                                }
                                if (b8 == b6) {
                                    f11 = x4 - an.M(0.33f);
                                    y4 -= an.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = ziaVar2.N ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float V122 = an.V1(x3, f13, x93Var.j);
                                float f242 = x3;
                                float V132 = an.V1(f10, f232, x93Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / sl9Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = an.V1(1.0f, measuredWidth22, x93Var.j);
                                if (tl9Var.H != 0) {
                                }
                                f17 = 0.0f;
                                canvas2.translate(V122, V132);
                                canvas2.scale(f9, f9);
                                if (this.f == 0.0f) {
                                }
                                f18 = f14;
                                rectF6 = rectF2;
                                f6 = f18;
                                f7 = f15;
                                f5 = f16;
                                f8 = f17;
                            } else {
                                i = i8;
                                rectF5 = rectF;
                                b5 = b8;
                                i3 = save;
                                hashMap2 = hashMap;
                                rectF6 = rectF2;
                                canvas2.translate(sl9Var2.getX() + childAt.getX(), sl9Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (ziaVar2 != null) {
                                if (ziaVar2.N) {
                                    float measuredWidth3 = tl9Var.getMeasuredWidth() / f4;
                                    float measuredHeight = tl9Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = tl9Var.getMeasuredWidth() - an.M(f4);
                                    float V14 = an.V1(measuredWidth4, (ziaVar2.getMeasuredWidth() - an.M(f4)) / f9, x93Var.j);
                                    RectF rectF11 = an.P;
                                    float f28 = V14 / f4;
                                    rectF7 = rectF6;
                                    vl9Var4 = vl9Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float V15 = an.V1(measuredWidth4 / f4, an.M(4.0f), x93Var.j);
                                    canvas2.drawRoundRect(rectF11, V15, V15, t93Var.P);
                                } else {
                                    vl9Var4 = vl9Var;
                                    rectF7 = rectF6;
                                }
                                tl9Var.y = false;
                                if (f5 == 0.0f) {
                                    tl9Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = sl9Var2.getImageReceiver();
                                    tl9Var.a();
                                    pn pnVar = sl9Var2.e;
                                    if (pnVar != null && (gnVar3 = pnVar.k) != null) {
                                        imageReceiver = gnVar3;
                                    }
                                    int[] iArr2 = imageReceiver.a1;
                                    int i9 = 0;
                                    while (true) {
                                        iArr = this.d;
                                        if (i9 >= 4) {
                                            break;
                                        }
                                        iArr[i9] = iArr2[i9];
                                        i9++;
                                    }
                                    imageReceiver.q0((int) an.V1(f6, 0.0f, x93Var.j), (int) an.V1(f7, 0.0f, x93Var.j), (int) an.V1(f8, 0.0f, x93Var.j), (int) an.V1(f5, 0.0f, x93Var.j));
                                    tl9Var.draw(canvas2);
                                    imageReceiver.r0(iArr);
                                }
                                boolean z3 = z;
                                tl9Var.y = z3;
                                if (!ziaVar2.b) {
                                    ziaVar2.b = z3;
                                    ziaVar2.invalidate();
                                }
                            } else {
                                vl9Var4 = vl9Var;
                                rectF7 = rectF6;
                                if (tl9Var.r && sl9Var2.getImageReceiver().x() == null) {
                                    float alpha = sl9Var.getImageReceiver().getAlpha();
                                    sl9Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    sl9Var.draw(canvas2);
                                    sl9Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    tl9Var.a();
                                    ImageReceiver imageReceiver2 = sl9Var2.getImageReceiver();
                                    pn pnVar2 = sl9Var2.e;
                                    if (pnVar2 != null && (gnVar2 = pnVar2.k) != null) {
                                        imageReceiver2 = gnVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    sl9Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (sl9Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            vl9Var3 = vl9Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            vl9Var3 = vl9Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - vl9Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - x93Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    vl9Var = vl9Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                vl9Var2 = vl9Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                vl9Var2 = vl9Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = x93Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    vl9Var2.setSkipDraw(true);
                }
                x93Var.G++;
            }
            Paint paint2 = t93Var.c2;
            nia niaVar = t93Var.l0;
            ImageReceiver imageReceiver3 = t93Var.Z0;
            if (t93Var.W0 != null) {
                imageReceiver3.o0(this);
                zia ziaVar3 = t93Var.W0;
                if (ziaVar3 != null) {
                    float f30 = t93Var.Y0;
                    if (f30 != 1.0f && !t93Var.X0 && t93Var.l1) {
                        float f31 = f30 + 0.010666667f;
                        t93Var.Y0 = f31;
                        if (f31 >= 1.0f) {
                            t93Var.Y0 = 1.0f;
                            nja njaVar = t93Var.L;
                            if (njaVar != null) {
                                boolean z4 = ziaVar3.r;
                                vl9 vl9Var6 = (vl9) ((mgf) njaVar).b;
                                if (z4) {
                                    vl9Var6.i(ziaVar3, ziaVar3.x, true);
                                } else {
                                    long j = ziaVar3.e.documentId;
                                    jm9 jm9Var2 = new jm9();
                                    jm9Var2.g = j;
                                    jm9Var2.h = j;
                                    vl9Var6.i(ziaVar3, jm9Var2, true);
                                }
                            }
                        }
                        zia ziaVar4 = t93Var.W0;
                        f30 = t93Var.Y0;
                        ziaVar4.I = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(t93Var.W0.getX() + niaVar.getX(), t93Var.W0.getY() + niaVar.getY() + t93Var.k0.getY());
                    paint2.setColor(ord.u0(ord.A8, t93Var.d1));
                    canvas2.drawRect(0.0f, 0.0f, t93Var.W0.getMeasuredWidth(), t93Var.W0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, t93Var.W0.getMeasuredWidth() / f4, t93Var.W0.getMeasuredHeight());
                    zia ziaVar5 = t93Var.W0;
                    if (!ziaVar5.r) {
                        imageReceiver3 = ziaVar5.n;
                    }
                    pn pnVar3 = t93Var.a1;
                    if (pnVar3 != null && (gnVar = pnVar3.k) != null && gnVar.A()) {
                        imageReceiver3 = t93Var.a1.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.h0(0.0f, 0.0f, t93Var.W0.getMeasuredWidth(), t93Var.W0.getMeasuredHeight());
                        imageReceiver3.g(canvas2);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (x93Var.y != null) {
                invalidate();
            }
            Runnable runnable = tu5.c;
            if (runnable != null) {
                runnable.run();
                tu5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        x93 x93Var = this.x;
        vl9 vl9Var = x93Var.n;
        if (x93Var.z == 1 || !(vl9Var == null || vl9Var.getDelegate() == null || !vl9Var.getDelegate().F0())) {
            x93Var.m.j0.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0081  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        int i3;
        int M;
        int M2;
        x93 x93Var = this.x;
        vl9 vl9Var = x93Var.n;
        byte b = x93Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = vl9Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = an.M(12.0f) + (an.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (an.M(36.0f) << 3) + an.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (vl9Var.J0) {
                int ceil = (int) Math.ceil(x93Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = an.M(8.0f) + (an.M(36.0f) * ceil);
                } else {
                    M = an.M(36.0f) << 3;
                    M2 = an.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(an.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = an.M(36.0f) << 3;
        M2 = an.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        Paint paint;
        try {
            x93 x93Var = this.x;
            if (x93Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(ord.u0(ord.A8, x93Var.t));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
