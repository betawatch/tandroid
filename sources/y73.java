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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y73 extends FrameLayout implements xxb {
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
    public final /* synthetic */ z73 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y73(z73 z73Var, Context context) {
        super(context);
        this.x = z73Var;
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
        int M = bm.M(7.0f);
        rect.bottom = M;
        rect.right = M;
        rect.top = M;
        rect.left = M;
        int i = eyb.Ee;
        ayb aybVar = z73Var.t;
        gzb.x(this, mutate, i, aybVar, PorterDuff.Mode.MULTIPLY);
        if (z73Var.z == 2) {
            paint.setColor(hp2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(eyb.u0(eyb.A8, aybVar));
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
        kd9 kd9Var;
        byte b3;
        kd9 kd9Var2;
        byte b4;
        float f4;
        hm hmVar;
        int i;
        byte b5;
        int i2;
        int i3;
        HashMap hashMap2;
        RectF rectF3;
        RectF rectF4;
        kd9 kd9Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        kd9 kd9Var4;
        RectF rectF7;
        hm hmVar2;
        int[] iArr;
        hm hmVar3;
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
        yd9 yd9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        z73 z73Var = this.x;
        RectF rectF8 = z73Var.f;
        byte b8 = z73Var.z;
        RectF rectF9 = z73Var.i;
        v73 v73Var = z73Var.m;
        kd9 kd9Var5 = z73Var.n;
        if (z73Var.l) {
            float i4 = Utilities.i(z73Var.j, 1.0f, 0.0f);
            RectF rectF10 = bm.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(kd9Var5.x);
                rectF8.offset(z73Var.g, z73Var.h);
            }
            bm.Y1(z73Var.j, rectF8, rectF10, rectF9);
            float U1 = bm.U1(z73Var.e, bm.M(b8 == 5 ? 20.0f : 8.0f), z73Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (kd9Var5.getDelegate() != null && kd9Var5.getDelegate().y())) {
                f = 1.0f;
                jd9 delegate = kd9Var5.getDelegate();
                float x = getX();
                y73 y73Var = z73Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.t(canvas, rectF9, U1, x, b8 == 1 ? y73Var.getY() - bm.m : y73Var.getY() + z73Var.c.getY(), sv7.d4, true);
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
                rm0 rm0Var = z73Var.A;
                Paint paint = this.c;
                if (rm0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = bm.Q;
                    rectF10.round(rect2);
                    rect2.inset(-bm.M(8.0f), -bm.M(8.0f));
                    z73Var.A.setBounds(rect2);
                    z73Var.A.setAlpha(paint.getAlpha());
                    z73Var.A.s(U1);
                    z73Var.A.draw(canvas2);
                } else {
                    drawable.draw(canvas2);
                    canvas2.drawRoundRect(rectF9, U1, U1, paint);
                }
                rectF = rectF9;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                z = true;
            }
            if (kd9Var5.S0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = kd9Var5.S0.getY() + rectF.top;
                if (b8 == 3 || b8 == b) {
                    b7 = 5;
                } else {
                    b7 = 5;
                    if (b8 != 5) {
                        f20 = 0.0f;
                        canvas2.translate(f21, y - f20);
                        rectF2 = rectF8;
                        f3 = U1;
                        b2 = b7;
                        canvas2.saveLayerAlpha(0.0f, 0.0f, kd9Var5.S0.getMeasuredWidth(), kd9Var5.S0.getMeasuredHeight(), (int) ((f - z73Var.j) * kd9Var5.S0.getAlpha() * f2), 31);
                        kd9Var5.S0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = kd9Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = U1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, kd9Var5.S0.getMeasuredWidth(), kd9Var5.S0.getMeasuredHeight(), (int) ((f - z73Var.j) * kd9Var5.S0.getAlpha() * f2), 31);
                kd9Var5.S0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = U1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - kd9Var5.x.width()) + (rectF.left - kd9Var5.x.left);
            if (z73Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - kd9Var5.x.height()) + (rectF.top - kd9Var5.x.top));
                float max = (Math.max(0.25f, Math.min(kd9Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                kd9Var5.c(kd9Var5.F * max, max, kd9Var5.G * max, kd9Var5.N0 == b2 ? sv7.d4 : (int) jo4.y(1.0f, kd9Var5.x0, Utilities.i(kd9Var5.x0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                kd9Var = kd9Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                kd9Var = kd9Var5;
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
            if (kd9Var != null) {
                for (int childCount = v73Var.i0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (v73Var.i0.getChildAt(childCount) instanceof v9a) {
                        v9a v9aVar = (v9a) v73Var.i0.getChildAt(childCount);
                        if (v9aVar.E && (yd9Var = v9aVar.y) != null) {
                            hashMap.put(yd9Var, v9aVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, jo4.z(1.0f, z73Var.j, kd9Var.d() + kd9Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (v73Var.j0.getVisibility() == 0 ? v73Var.j0.getAlpha() : 0.0f), 1.0f - z73Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (v73Var.i0.getX() + v73Var.getX());
                int y2 = (int) (v73Var.i0.getY() + v73Var.getY());
                boolean z2 = v73Var.e0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (bm.M(36.0f) * z73Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, v73Var.i0.getMeasuredWidth() + y2, v73Var.i0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < kd9Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? kd9Var.A0 : kd9Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        kd9Var3 = kd9Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof id9) {
                            id9 id9Var = (id9) childAt;
                            hd9 hd9Var = id9Var.a;
                            hd9 hd9Var2 = id9Var.b;
                            xt8 xt8Var = id9Var.f;
                            if (xt8Var != null) {
                                xt8Var.setAlpha(1.0f - z73Var.j);
                            }
                            v9a v9aVar2 = (v9a) hashMap.get(id9Var.e);
                            if (v9aVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= kd9Var.b.getX();
                                    f10 = y3 - kd9Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((v73Var.i0.getX() + (v73Var.getX() + v9aVar2.getX())) - hd9Var2.getX()) - bm.M(1.0f);
                                float y4 = (v73Var.i0.getY() + (v73Var.h0.getY() + (v73Var.getY() + v9aVar2.getY()))) - hd9Var2.getY();
                                float measuredWidth = v9aVar2.getMeasuredWidth();
                                if (v9aVar2.M) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float U12 = bm.U1(x3, f13, z73Var.j);
                                        float f24 = x3;
                                        float U13 = bm.U1(f10, f23, z73Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / hd9Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = bm.U1(1.0f, measuredWidth2, z73Var.j);
                                        if (id9Var.E != 0) {
                                            f14 = bm.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (id9Var.x) {
                                            f14 = bm.M(6.0f);
                                            f15 = f14;
                                            f16 = f15;
                                            f17 = f16;
                                            canvas2.translate(U12, U13);
                                            canvas2.scale(f9, f9);
                                            if (this.f == 0.0f || this.h != 0.0f) {
                                                f18 = f14;
                                                rectF6 = rectF2;
                                            } else {
                                                rectF6 = rectF2;
                                                f18 = f14;
                                                this.f = bm.U1((rectF6.left + f24) - f13, 0.0f, z73Var.j);
                                                this.h = bm.U1((rectF6.top + f25) - f23, 0.0f, z73Var.j);
                                                this.n = bm.U1(1.0f / measuredWidth2, 1.0f, z73Var.j);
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
                                        canvas2.translate(U12, U13);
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
                                    f11 = x4 - bm.M(0.33f);
                                    y4 -= bm.M(1.33f);
                                    f12 = 0.87f * measuredWidth;
                                } else {
                                    f11 = x4;
                                    f12 = measuredWidth;
                                }
                                float f26 = v9aVar2.M ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float U122 = bm.U1(x3, f13, z73Var.j);
                                float f242 = x3;
                                float U132 = bm.U1(f10, f232, z73Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / hd9Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = bm.U1(1.0f, measuredWidth22, z73Var.j);
                                if (id9Var.E != 0) {
                                }
                                f17 = 0.0f;
                                canvas2.translate(U122, U132);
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
                                canvas2.translate(hd9Var2.getX() + childAt.getX(), hd9Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (v9aVar2 != null) {
                                if (v9aVar2.M) {
                                    float measuredWidth3 = id9Var.getMeasuredWidth() / f4;
                                    float measuredHeight = id9Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = id9Var.getMeasuredWidth() - bm.M(f4);
                                    float U14 = bm.U1(measuredWidth4, (v9aVar2.getMeasuredWidth() - bm.M(f4)) / f9, z73Var.j);
                                    RectF rectF11 = bm.P;
                                    float f28 = U14 / f4;
                                    rectF7 = rectF6;
                                    kd9Var4 = kd9Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float U15 = bm.U1(measuredWidth4 / f4, bm.M(4.0f), z73Var.j);
                                    canvas2.drawRoundRect(rectF11, U15, U15, v73Var.M);
                                } else {
                                    kd9Var4 = kd9Var;
                                    rectF7 = rectF6;
                                }
                                id9Var.y = false;
                                if (f5 == 0.0f) {
                                    id9Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = hd9Var2.getImageReceiver();
                                    id9Var.a();
                                    qm qmVar = hd9Var2.e;
                                    if (qmVar != null && (hmVar3 = qmVar.k) != null) {
                                        imageReceiver = hmVar3;
                                    }
                                    int[] iArr2 = imageReceiver.X0;
                                    int i9 = 0;
                                    while (true) {
                                        iArr = this.d;
                                        if (i9 >= 4) {
                                            break;
                                        }
                                        iArr[i9] = iArr2[i9];
                                        i9++;
                                    }
                                    imageReceiver.r0((int) bm.U1(f6, 0.0f, z73Var.j), (int) bm.U1(f7, 0.0f, z73Var.j), (int) bm.U1(f8, 0.0f, z73Var.j), (int) bm.U1(f5, 0.0f, z73Var.j));
                                    id9Var.draw(canvas2);
                                    imageReceiver.s0(iArr);
                                }
                                boolean z3 = z;
                                id9Var.y = z3;
                                if (!v9aVar2.b) {
                                    v9aVar2.b = z3;
                                    v9aVar2.invalidate();
                                }
                            } else {
                                kd9Var4 = kd9Var;
                                rectF7 = rectF6;
                                if (id9Var.r && hd9Var2.getImageReceiver().y() == null) {
                                    float alpha = hd9Var.getImageReceiver().getAlpha();
                                    hd9Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    hd9Var.draw(canvas2);
                                    hd9Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    id9Var.a();
                                    ImageReceiver imageReceiver2 = hd9Var2.getImageReceiver();
                                    qm qmVar2 = hd9Var2.e;
                                    if (qmVar2 != null && (hmVar2 = qmVar2.k) != null) {
                                        imageReceiver2 = hmVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    hd9Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (hd9Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            kd9Var3 = kd9Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            kd9Var3 = kd9Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - kd9Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - z73Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    kd9Var = kd9Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                kd9Var2 = kd9Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                kd9Var2 = kd9Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = z73Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    kd9Var2.setSkipDraw(true);
                }
                z73Var.G++;
            }
            Paint paint2 = v73Var.Z1;
            j9a j9aVar = v73Var.i0;
            ImageReceiver imageReceiver3 = v73Var.W0;
            if (v73Var.T0 != null) {
                imageReceiver3.p0(this);
                v9a v9aVar3 = v73Var.T0;
                if (v9aVar3 != null) {
                    float f30 = v73Var.V0;
                    if (f30 != 1.0f && !v73Var.U0 && v73Var.i1) {
                        float f31 = f30 + 0.010666667f;
                        v73Var.V0 = f31;
                        if (f31 >= 1.0f) {
                            v73Var.V0 = 1.0f;
                            laa laaVar = v73Var.I;
                            if (laaVar != null) {
                                boolean z4 = v9aVar3.s;
                                kd9 kd9Var6 = (kd9) ((pv2) laaVar).a;
                                if (z4) {
                                    kd9Var6.i(v9aVar3, v9aVar3.y, true);
                                } else {
                                    long j = v9aVar3.e.documentId;
                                    yd9 yd9Var2 = new yd9();
                                    yd9Var2.g = j;
                                    yd9Var2.h = j;
                                    kd9Var6.i(v9aVar3, yd9Var2, true);
                                }
                            }
                        }
                        v9a v9aVar4 = v73Var.T0;
                        f30 = v73Var.V0;
                        v9aVar4.H = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(v73Var.T0.getX() + j9aVar.getX(), v73Var.T0.getY() + j9aVar.getY() + v73Var.h0.getY());
                    paint2.setColor(eyb.u0(eyb.A8, v73Var.a1));
                    canvas2.drawRect(0.0f, 0.0f, v73Var.T0.getMeasuredWidth(), v73Var.T0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, v73Var.T0.getMeasuredWidth() / f4, v73Var.T0.getMeasuredHeight());
                    v9a v9aVar5 = v73Var.T0;
                    if (!v9aVar5.s) {
                        imageReceiver3 = v9aVar5.r;
                    }
                    qm qmVar3 = v73Var.X0;
                    if (qmVar3 != null && (hmVar = qmVar3.k) != null && hmVar.B()) {
                        imageReceiver3 = v73Var.X0.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.i0(0.0f, 0.0f, v73Var.T0.getMeasuredWidth(), v73Var.T0.getMeasuredHeight());
                        imageReceiver3.h(canvas2, null);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (z73Var.y != null) {
                invalidate();
            }
            Runnable runnable = bp5.c;
            if (runnable != null) {
                runnable.run();
                bp5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        z73 z73Var = this.x;
        kd9 kd9Var = z73Var.n;
        if (z73Var.z == 1 || !(kd9Var == null || kd9Var.getDelegate() == null || !kd9Var.getDelegate().y())) {
            z73Var.m.g0.invalidate();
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
        z73 z73Var = this.x;
        kd9 kd9Var = z73Var.n;
        byte b = z73Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = kd9Var.getMeasuredWidth();
        } else if (b == 5) {
            measuredWidth = bm.M(12.0f) + (bm.M(36.0f) << 3);
        } else {
            measuredWidth = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            int M3 = (bm.M(36.0f) << 3) + bm.M(12.0f);
            if (M3 < measuredWidth) {
                measuredWidth = M3;
            }
        }
        if (b != 4) {
            if (kd9Var.G0) {
                int ceil = (int) Math.ceil(z73Var.p.size() / 8.0f);
                if (ceil <= 8) {
                    i3 = bm.M(8.0f) + (bm.M(36.0f) * ceil);
                } else {
                    M = bm.M(36.0f) << 3;
                    M2 = bm.M(8.0f);
                }
            } else {
                i3 = measuredWidth;
            }
            if (b == 5) {
                i3 = Math.min(bm.M(254.0f), i3);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
        }
        M = bm.M(36.0f) << 3;
        M2 = bm.M(8.0f);
        i3 = M - M2;
        if (b == 5) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30));
    }

    @Override // xxb
    public final void updateColors() {
        Paint paint;
        try {
            z73 z73Var = this.x;
            if (z73Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(eyb.u0(eyb.A8, z73Var.t));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
