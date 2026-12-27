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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v93 extends FrameLayout implements ypd {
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
    public final /* synthetic */ w93 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v93(w93 w93Var, Context context) {
        super(context);
        this.x = w93Var;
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
        int i = fqd.Ee;
        bqd bqdVar = w93Var.t;
        hrd.x(this, mutate, i, bqdVar, PorterDuff.Mode.MULTIPLY);
        if (w93Var.z == 2) {
            paint.setColor(fr2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(fqd.u0(fqd.A8, bqdVar));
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
        wk9 wk9Var;
        byte b3;
        wk9 wk9Var2;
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
        wk9 wk9Var3;
        RectF rectF5;
        RectF rectF6;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        wk9 wk9Var4;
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
        kl9 kl9Var;
        byte b7;
        float f20;
        Canvas canvas2 = canvas;
        w93 w93Var = this.x;
        RectF rectF8 = w93Var.f;
        byte b8 = w93Var.z;
        RectF rectF9 = w93Var.i;
        s93 s93Var = w93Var.m;
        wk9 wk9Var5 = w93Var.n;
        if (w93Var.l) {
            float i4 = Utilities.i(w93Var.j, 1.0f, 0.0f);
            RectF rectF10 = an.P;
            rectF10.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            if (b8 == 4) {
                rectF8.set(wk9Var5.x);
                rectF8.offset(w93Var.g, w93Var.h);
            }
            an.Z1(w93Var.j, rectF8, rectF10, rectF9);
            float V1 = an.V1(w93Var.e, an.M(b8 == 5 ? 20.0f : 8.0f), w93Var.j);
            HashMap hashMap3 = this.e;
            hashMap3.clear();
            if (b8 == 1 || (wk9Var5.getDelegate() != null && wk9Var5.getDelegate().E0())) {
                f = 1.0f;
                vk9 delegate = wk9Var5.getDelegate();
                float x = getX();
                v93 v93Var = w93Var.a;
                z = true;
                hashMap = hashMap3;
                b = 4;
                f2 = 255.0f;
                delegate.r0(canvas, rectF9, V1, x, b8 == 1 ? v93Var.getY() - an.m : v93Var.getY() + w93Var.c.getY(), q28.d4, true);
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
                eo0 eo0Var = w93Var.A;
                Paint paint = this.c;
                if (eo0Var != null) {
                    rectF10.set(rectF9);
                    Rect rect2 = an.Q;
                    rectF10.round(rect2);
                    rect2.inset(-an.M(8.0f), -an.M(8.0f));
                    w93Var.A.setBounds(rect2);
                    w93Var.A.setAlpha(paint.getAlpha());
                    w93Var.A.s(V1);
                    w93Var.A.draw(canvas2);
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
            if (wk9Var5.V0 != null) {
                canvas2.save();
                float f21 = rectF.left;
                float y = wk9Var5.V0.getY() + rectF.top;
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
                        canvas2.saveLayerAlpha(0.0f, 0.0f, wk9Var5.V0.getMeasuredWidth(), wk9Var5.V0.getMeasuredHeight(), (int) ((f - w93Var.j) * wk9Var5.V0.getAlpha() * f2), 31);
                        wk9Var5.V0.draw(canvas2);
                        canvas2.restore();
                        canvas2.restore();
                    }
                }
                f20 = wk9Var5.x.top;
                canvas2.translate(f21, y - f20);
                rectF2 = rectF8;
                f3 = V1;
                b2 = b7;
                canvas2.saveLayerAlpha(0.0f, 0.0f, wk9Var5.V0.getMeasuredWidth(), wk9Var5.V0.getMeasuredHeight(), (int) ((f - w93Var.j) * wk9Var5.V0.getAlpha() * f2), 31);
                wk9Var5.V0.draw(canvas2);
                canvas2.restore();
                canvas2.restore();
            } else {
                f3 = V1;
                rectF2 = rectF8;
                b2 = 5;
            }
            float width = (rectF.width() - wk9Var5.x.width()) + (rectF.left - wk9Var5.x.left);
            if (w93Var.j > 0.05f || b8 == b2) {
                canvas2.save();
                canvas2.translate(width, (rectF.height() - wk9Var5.x.height()) + (rectF.top - wk9Var5.x.top));
                float max = (Math.max(0.25f, Math.min(wk9Var5.w, f)) - 0.25f) / 0.75f;
                Canvas canvas3 = canvas2;
                wk9Var5.c(wk9Var5.I * max, max, wk9Var5.J * max, wk9Var5.Q0 == b2 ? q28.d4 : (int) jl4.h(1.0f, wk9Var5.A0, Utilities.i(wk9Var5.A0 / 0.2f, 1.0f, 0.0f), f2), canvas3);
                wk9Var = wk9Var5;
                canvas2 = canvas3;
                canvas2.restore();
                b3 = 5;
            } else {
                b3 = b2;
                wk9Var = wk9Var5;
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
            if (wk9Var != null) {
                for (int childCount = s93Var.l0.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (s93Var.l0.getChildAt(childCount) instanceof zha) {
                        zha zhaVar = (zha) s93Var.l0.getChildAt(childCount);
                        if (zhaVar.y && (kl9Var = zhaVar.x) != null) {
                            hashMap.put(kl9Var, zhaVar);
                        }
                    }
                }
                int save = canvas2.save();
                canvas2.translate(rectF.left, jl4.z(1.0f, w93Var.j, wk9Var.d() + wk9Var.getTopOffset(), rectF.top));
                float max2 = Math.max(1.0f - (s93Var.m0.getVisibility() == 0 ? s93Var.m0.getAlpha() : 0.0f), 1.0f - w93Var.j);
                if (max2 != 1.0f) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, rectF.width(), rectF.height(), (int) (max2 * 255.0f), 31);
                }
                int x2 = (int) (s93Var.l0.getX() + s93Var.getX());
                int y2 = (int) (s93Var.l0.getY() + s93Var.getY());
                boolean z2 = s93Var.h0.getParent() != null ? z : false;
                if (b8 != 5) {
                    float f22 = y2;
                    if (z2) {
                        f4 = 2.0f;
                        f19 = x2 + (an.M(36.0f) * w93Var.j);
                    } else {
                        f4 = 2.0f;
                        f19 = 0.0f;
                    }
                    canvas2.clipRect(f22, f19, s93Var.l0.getMeasuredWidth() + y2, s93Var.l0.getMeasuredHeight() + x2);
                } else {
                    f4 = 2.0f;
                }
                int i7 = -1;
                int i8 = -1;
                while (i8 < wk9Var.b.getChildCount()) {
                    View childAt = i8 == i7 ? wk9Var.D0 : wk9Var.b.getChildAt(i8);
                    if (childAt.getLeft() < 0 || childAt.getVisibility() == 8) {
                        i = i8;
                        b5 = b8;
                        i2 = i7;
                        i3 = save;
                        hashMap2 = hashMap;
                        rectF3 = rectF2;
                        rectF4 = rectF;
                        wk9Var3 = wk9Var;
                    } else {
                        canvas2.save();
                        if (childAt instanceof uk9) {
                            uk9 uk9Var = (uk9) childAt;
                            tk9 tk9Var = uk9Var.a;
                            tk9 tk9Var2 = uk9Var.b;
                            b19 b19Var = uk9Var.f;
                            if (b19Var != null) {
                                b19Var.setAlpha(1.0f - w93Var.j);
                            }
                            zha zhaVar2 = (zha) hashMap.get(uk9Var.e);
                            if (zhaVar2 != null) {
                                float x3 = childAt.getX();
                                float y3 = childAt.getY();
                                if (i8 == -1) {
                                    x3 -= wk9Var.b.getX();
                                    f10 = y3 - wk9Var.b.getY();
                                } else {
                                    f10 = y3;
                                }
                                i = i8;
                                float x4 = ((s93Var.l0.getX() + (s93Var.getX() + zhaVar2.getX())) - tk9Var2.getX()) - an.M(1.0f);
                                float y4 = (s93Var.l0.getY() + (s93Var.k0.getY() + (s93Var.getY() + zhaVar2.getY()))) - tk9Var2.getY();
                                float measuredWidth = zhaVar2.getMeasuredWidth();
                                if (zhaVar2.N) {
                                    b6 = 4;
                                } else {
                                    b6 = 4;
                                    if (b8 != 4) {
                                        f13 = x4;
                                        hashMap2 = hashMap;
                                        float f23 = y4;
                                        b5 = b8;
                                        float V12 = an.V1(x3, f13, w93Var.j);
                                        float f24 = x3;
                                        float V13 = an.V1(f10, f23, w93Var.j);
                                        float f25 = f10;
                                        float measuredWidth2 = measuredWidth / tk9Var2.getMeasuredWidth();
                                        i3 = save;
                                        rectF5 = rectF;
                                        f9 = an.V1(1.0f, measuredWidth2, w93Var.j);
                                        if (uk9Var.H != 0) {
                                            f14 = an.M(6.0f);
                                            f16 = f14;
                                            f15 = 0.0f;
                                        } else if (uk9Var.x) {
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
                                                this.f = an.V1((rectF6.left + f24) - f13, 0.0f, w93Var.j);
                                                this.h = an.V1((rectF6.top + f25) - f23, 0.0f, w93Var.j);
                                                this.n = an.V1(1.0f / measuredWidth2, 1.0f, w93Var.j);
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
                                float f26 = zhaVar2.N ? 0.95f * f12 : f12;
                                float f27 = (measuredWidth - f26) / f4;
                                measuredWidth = f26;
                                f13 = f11 + f27;
                                y4 += f27;
                                hashMap2 = hashMap;
                                float f232 = y4;
                                b5 = b8;
                                float V122 = an.V1(x3, f13, w93Var.j);
                                float f242 = x3;
                                float V132 = an.V1(f10, f232, w93Var.j);
                                float f252 = f10;
                                float measuredWidth22 = measuredWidth / tk9Var2.getMeasuredWidth();
                                i3 = save;
                                rectF5 = rectF;
                                f9 = an.V1(1.0f, measuredWidth22, w93Var.j);
                                if (uk9Var.H != 0) {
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
                                canvas2.translate(tk9Var2.getX() + childAt.getX(), tk9Var2.getY() + childAt.getY());
                                f5 = 0.0f;
                                f6 = 0.0f;
                                f7 = 0.0f;
                                f8 = 0.0f;
                                f9 = 1.0f;
                            }
                            if (zhaVar2 != null) {
                                if (zhaVar2.N) {
                                    float measuredWidth3 = uk9Var.getMeasuredWidth() / f4;
                                    float measuredHeight = uk9Var.getMeasuredHeight() / f4;
                                    float measuredWidth4 = uk9Var.getMeasuredWidth() - an.M(f4);
                                    float V14 = an.V1(measuredWidth4, (zhaVar2.getMeasuredWidth() - an.M(f4)) / f9, w93Var.j);
                                    RectF rectF11 = an.P;
                                    float f28 = V14 / f4;
                                    rectF7 = rectF6;
                                    wk9Var4 = wk9Var;
                                    rectF11.set(measuredWidth3 - f28, measuredHeight - f28, measuredWidth3 + f28, measuredHeight + f28);
                                    float V15 = an.V1(measuredWidth4 / f4, an.M(4.0f), w93Var.j);
                                    canvas2.drawRoundRect(rectF11, V15, V15, s93Var.P);
                                } else {
                                    wk9Var4 = wk9Var;
                                    rectF7 = rectF6;
                                }
                                uk9Var.y = false;
                                if (f5 == 0.0f) {
                                    uk9Var.draw(canvas2);
                                } else {
                                    ImageReceiver imageReceiver = tk9Var2.getImageReceiver();
                                    uk9Var.a();
                                    pn pnVar = tk9Var2.e;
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
                                    imageReceiver.q0((int) an.V1(f6, 0.0f, w93Var.j), (int) an.V1(f7, 0.0f, w93Var.j), (int) an.V1(f8, 0.0f, w93Var.j), (int) an.V1(f5, 0.0f, w93Var.j));
                                    uk9Var.draw(canvas2);
                                    imageReceiver.r0(iArr);
                                }
                                boolean z3 = z;
                                uk9Var.y = z3;
                                if (!zhaVar2.b) {
                                    zhaVar2.b = z3;
                                    zhaVar2.invalidate();
                                }
                            } else {
                                wk9Var4 = wk9Var;
                                rectF7 = rectF6;
                                if (uk9Var.r && tk9Var2.getImageReceiver().x() == null) {
                                    float alpha = tk9Var.getImageReceiver().getAlpha();
                                    tk9Var.getImageReceiver().setAlpha((1.0f - i4) * alpha);
                                    tk9Var.draw(canvas2);
                                    tk9Var.getImageReceiver().setAlpha(alpha);
                                } else {
                                    uk9Var.a();
                                    ImageReceiver imageReceiver2 = tk9Var2.getImageReceiver();
                                    pn pnVar2 = tk9Var2.e;
                                    if (pnVar2 != null && (gnVar2 = pnVar2.k) != null) {
                                        imageReceiver2 = gnVar2;
                                    }
                                    float alpha2 = imageReceiver2.getAlpha();
                                    imageReceiver2.setAlpha((1.0f - i4) * alpha2);
                                    tk9Var2.draw(canvas2);
                                    imageReceiver2.setAlpha(alpha2);
                                }
                            }
                            if (tk9Var2.getVisibility() != 0) {
                                invalidate();
                            }
                            wk9Var3 = wk9Var4;
                            rectF4 = rectF5;
                            rectF3 = rectF7;
                            i2 = -1;
                        } else {
                            i = i8;
                            RectF rectF12 = rectF;
                            b5 = b8;
                            i3 = save;
                            hashMap2 = hashMap;
                            wk9Var3 = wk9Var;
                            rectF3 = rectF2;
                            rectF4 = rectF12;
                            canvas2.translate((rectF12.width() + childAt.getX()) - wk9Var3.x.width(), (childAt.getY() + rectF3.top) - rectF4.top);
                            i2 = -1;
                            canvas2.saveLayerAlpha(0.0f, 0.0f, childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), (int) ((1.0f - i4) * 255.0f), 31);
                            float f29 = 1.0f - w93Var.j;
                            canvas2.scale(f29, f29, r14.getMeasuredWidth() >> 1, r14.getMeasuredHeight() >> 1);
                            childAt.draw(canvas2);
                            canvas2.restore();
                        }
                        canvas2.restore();
                    }
                    i8 = i + 1;
                    wk9Var = wk9Var3;
                    rectF2 = rectF3;
                    rectF = rectF4;
                    i7 = i2;
                    hashMap = hashMap2;
                    b8 = b5;
                    save = i3;
                    z = true;
                }
                wk9Var2 = wk9Var;
                b4 = b8;
                canvas2.restoreToCount(save);
            } else {
                wk9Var2 = wk9Var;
                b4 = b8;
                f4 = 2.0f;
            }
            super.dispatchDraw(canvas);
            int i10 = w93Var.G;
            if (i10 < 5) {
                if (i10 == 3) {
                    wk9Var2.setSkipDraw(true);
                }
                w93Var.G++;
            }
            Paint paint2 = s93Var.c2;
            nha nhaVar = s93Var.l0;
            ImageReceiver imageReceiver3 = s93Var.Z0;
            if (s93Var.W0 != null) {
                imageReceiver3.o0(this);
                zha zhaVar3 = s93Var.W0;
                if (zhaVar3 != null) {
                    float f30 = s93Var.Y0;
                    if (f30 != 1.0f && !s93Var.X0 && s93Var.l1) {
                        float f31 = f30 + 0.010666667f;
                        s93Var.Y0 = f31;
                        if (f31 >= 1.0f) {
                            s93Var.Y0 = 1.0f;
                            nia niaVar = s93Var.L;
                            if (niaVar != null) {
                                boolean z4 = zhaVar3.r;
                                wk9 wk9Var6 = (wk9) ((xef) niaVar).b;
                                if (z4) {
                                    wk9Var6.i(zhaVar3, zhaVar3.x, true);
                                } else {
                                    long j = zhaVar3.e.documentId;
                                    kl9 kl9Var2 = new kl9();
                                    kl9Var2.g = j;
                                    kl9Var2.h = j;
                                    wk9Var6.i(zhaVar3, kl9Var2, true);
                                }
                            }
                        }
                        zha zhaVar4 = s93Var.W0;
                        f30 = s93Var.Y0;
                        zhaVar4.I = f30;
                    }
                    float f32 = (f30 * f4) + 1.0f;
                    canvas2.save();
                    canvas2.translate(s93Var.W0.getX() + nhaVar.getX(), s93Var.W0.getY() + nhaVar.getY() + s93Var.k0.getY());
                    paint2.setColor(fqd.u0(fqd.A8, s93Var.d1));
                    canvas2.drawRect(0.0f, 0.0f, s93Var.W0.getMeasuredWidth(), s93Var.W0.getMeasuredHeight(), paint2);
                    canvas2.scale(f32, f32, s93Var.W0.getMeasuredWidth() / f4, s93Var.W0.getMeasuredHeight());
                    zha zhaVar5 = s93Var.W0;
                    if (!zhaVar5.r) {
                        imageReceiver3 = zhaVar5.n;
                    }
                    pn pnVar3 = s93Var.a1;
                    if (pnVar3 != null && (gnVar = pnVar3.k) != null && gnVar.A()) {
                        imageReceiver3 = s93Var.a1.k;
                    }
                    if (imageReceiver3 != null) {
                        imageReceiver3.h0(0.0f, 0.0f, s93Var.W0.getMeasuredWidth(), s93Var.W0.getMeasuredHeight());
                        imageReceiver3.g(canvas2);
                    }
                    canvas2.restore();
                    invalidate();
                }
            }
            if (b4 == 5) {
                canvas2.restore();
            }
            if (w93Var.y != null) {
                invalidate();
            }
            Runnable runnable = ru5.c;
            if (runnable != null) {
                runnable.run();
                ru5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        w93 w93Var = this.x;
        wk9 wk9Var = w93Var.n;
        if (w93Var.z == 1 || !(wk9Var == null || wk9Var.getDelegate() == null || !wk9Var.getDelegate().E0())) {
            w93Var.m.j0.invalidate();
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
        w93 w93Var = this.x;
        wk9 wk9Var = w93Var.n;
        byte b = w93Var.z;
        if (b == 1 || b == 2 || b == 4) {
            measuredWidth = wk9Var.getMeasuredWidth();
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
            if (wk9Var.J0) {
                int ceil = (int) Math.ceil(w93Var.p.size() / 8.0f);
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

    @Override // ypd
    public final void updateColors() {
        Paint paint;
        try {
            w93 w93Var = this.x;
            if (w93Var.z == 2 || (paint = this.c) == null) {
                return;
            }
            paint.setColor(fqd.u0(fqd.A8, w93Var.t));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
