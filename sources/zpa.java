// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zpa extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zpa(cqa cqaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = cqaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                this.b.L();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        fo5 fo5Var;
        d5a d5aVar;
        int i;
        int i2;
        Drawable drawable;
        aqa aqaVar;
        aqa aqaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        cqa cqaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = cqaVar.b;
                fo5 fo5Var2 = cqaVar.K;
                d5a d5aVar2 = cqaVar.V;
                if (drawable2 != null && !cqaVar.N) {
                    Drawable newDrawable = cqaVar.getNewDrawable();
                    boolean newDrawableMotion = cqaVar.getNewDrawableMotion();
                    if (newDrawable != cqaVar.b && newDrawable != null) {
                        if (ave.g1()) {
                            cqaVar.d = cqaVar.b;
                            cqaVar.e = cqaVar.c;
                        }
                        Drawable drawable3 = cqaVar.b;
                        if (drawable3 instanceof vk7) {
                            ((vk7) drawable3).r(null);
                        }
                        if (newDrawable instanceof vk7) {
                            vk7 vk7Var = (vk7) newDrawable;
                            vk7Var.t(cqaVar.P);
                            vk7Var.s(d5aVar2);
                            vk7Var.r(cqaVar.R);
                        }
                        Drawable drawable4 = cqaVar.b;
                        if ((drawable4 instanceof vk7) && cqaVar.d != drawable4) {
                            ((vk7) drawable4).s(null);
                        }
                        cqaVar.b = newDrawable;
                        if (cqaVar.S && (newDrawable instanceof p82)) {
                            ((p82) newDrawable).f(this);
                        }
                        if (cqaVar.S) {
                            Drawable drawable5 = cqaVar.b;
                            if (drawable5 instanceof vk7) {
                                ((vk7) drawable5).m();
                            }
                        }
                        cqaVar.c = newDrawableMotion;
                        cqaVar.T = 0.0f;
                        cqaVar.M(cqaVar.b);
                        cqaVar.F();
                    } else if (cqaVar.c != newDrawableMotion) {
                        cqaVar.c = newDrawableMotion;
                        cqaVar.F();
                    }
                    float f8 = 1.0f;
                    cqaVar.T = Utilities.i((pm.t / 200.0f) + cqaVar.T, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? cqaVar.d : cqaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            fo5Var = fo5Var2;
                            d5aVar = d5aVar2;
                        } else {
                            if (i5 != 1 || cqaVar.d == null || fo5Var2 == null) {
                                drawable6.setAlpha(ws7.d4);
                            } else {
                                drawable6.setAlpha((int) (cqaVar.T * 255.0f));
                            }
                            if (i5 == 0 ? cqaVar.e : cqaVar.c) {
                                f = cqaVar.H;
                                f3 = cqaVar.x;
                                f4 = cqaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof vk7;
                            f5 = f7;
                            if (z2) {
                                vk7 vk7Var2 = (vk7) drawable6;
                                if (vk7Var2.t != null) {
                                    int currentActionBarHeight = cqaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (cqaVar.I()) {
                                        f6 = 2.0f;
                                        if (cqaVar.s) {
                                            i3 = pm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !cqaVar.Q() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            int i7 = measuredHeight;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            fo5Var = fo5Var2;
                                            d5aVar = d5aVar2;
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i8 = (int) f3;
                                            int i9 = ((i7 - ceil2) / 2) + cqaVar.I + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - cqaVar.h);
                                            drawable6.setBounds(i8, i9, ceil + i8, ceil2 + i9);
                                            drawable6.draw(canvas);
                                            cqaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                uk7 uk7Var = cqaVar.U;
                                                if (cqaVar.Q != null) {
                                                    Matrix matrix = vk7Var2.j0;
                                                    Bitmap bitmap = vk7Var2.t;
                                                    if (bitmap == null || vk7Var2.L == null || (list = vk7Var2.J) == null || (i4 = vk7Var2.K) < 0 || i4 >= list.size()) {
                                                        aqa aqaVar3 = cqaVar.Q;
                                                        aqaVar3.d = false;
                                                        aqaVar3.b();
                                                    } else {
                                                        Rect bounds = vk7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (vk7Var2.s < 0 && vk7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((n4g) vk7Var2.J.get(vk7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((n4g) vk7Var2.J.get(vk7Var2.K)).a;
                                                        float[] fArr = vk7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        uk7Var.a = fArr[0];
                                                        uk7Var.b = fArr[1];
                                                        uk7Var.c = rectF.width() * hypot;
                                                        uk7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        uk7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        uk7Var.f = f11 < f5;
                                                        aqa aqaVar4 = cqaVar.Q;
                                                        aqaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(uk7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(uk7Var.d));
                                                        double radians = Math.toRadians(uk7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        cqa.N(aqaVar4, ((int) Math.ceil((uk7Var.d * abs2) + (uk7Var.c * abs))) + 2, ((int) Math.ceil((uk7Var.d * abs) + (uk7Var.c * abs2))) + 2);
                                                        zpa zpaVar = aqaVar4.a;
                                                        cqa.N(zpaVar, max3, max4);
                                                        zpaVar.setScaleX(uk7Var.c / max3);
                                                        zpaVar.setScaleY(((uk7Var.f ? -1 : 1) * uk7Var.d) / max4);
                                                        zpaVar.setRotation(uk7Var.e);
                                                        zpaVar.setTranslationX((r11 - max3) / f6);
                                                        zpaVar.setTranslationY((r6 - max4) / f6);
                                                        aqaVar4.b = uk7Var.a;
                                                        aqaVar4.c = uk7Var.b;
                                                        aqaVar4.a();
                                                        aqaVar4.d = true;
                                                        aqaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!cqaVar.Q()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    int i72 = measuredHeight;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    fo5Var = fo5Var2;
                                    d5aVar = d5aVar2;
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i82 = (int) f3;
                                    int i92 = ((i72 - ceil22) / 2) + cqaVar.I + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - cqaVar.h);
                                    drawable6.setBounds(i82, i92, ceil3 + i82, ceil22 + i92);
                                    drawable6.draw(canvas);
                                    cqaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    fo5Var = fo5Var2;
                                    d5aVar = d5aVar2;
                                    if (i5 == 1 && (aqaVar2 = cqaVar.Q) != null) {
                                        aqaVar2.d = false;
                                        aqaVar2.b();
                                    }
                                    if (cqaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - cqaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, cqaVar.I, getMeasuredWidth(), cqaVar.I + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (cqaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                fo5Var = fo5Var2;
                                d5aVar = d5aVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (cqaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - cqaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    cqaVar.G(canvas);
                                    if (cqaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (cqaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - cqaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, cqaVar.I, getMeasuredWidth(), getRootView().getMeasuredHeight() + cqaVar.I);
                                    drawable6.draw(canvas);
                                    cqaVar.G(canvas);
                                    if (cqaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (cqaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - cqaVar.h);
                                    }
                                    if (drawable6 instanceof p82) {
                                        p82 p82Var = (p82) drawable6;
                                        p82Var.b = this;
                                        vk7 vk7Var3 = p82Var.f;
                                        if (vk7Var3 != null) {
                                            vk7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float e = zo6.e(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float e2 = zo6.e(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) e, (int) (cqaVar.I + e2), (int) ((getMeasuredWidth() * f) + e), (int) os2.i(getRootView().getMeasuredHeight(), f, cqaVar.I, e2));
                                    drawable6.draw(canvas);
                                    cqaVar.G(canvas);
                                    if (cqaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / pm.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    cqaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (cqaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((cqaVar.I() && cqaVar.s) ? pm.m : 0);
                                    int measuredHeight3 = cqaVar.Q() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i10 = ((measuredHeight3 - ceil5) / 2) + cqaVar.I + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - cqaVar.h);
                                    drawable6.setBounds(measuredWidth, i10, ceil4 + measuredWidth, ceil5 + i10);
                                    drawable6.draw(canvas);
                                    cqaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (aqaVar = cqaVar.Q) != null) {
                                if (!z) {
                                    aqaVar.d = false;
                                    aqaVar.b();
                                }
                                cqaVar.Q.setAlpha((cqaVar.d == null || fo5Var == null) ? f2 : cqaVar.T);
                            }
                            if (i5 == 0 && (drawable = cqaVar.d) != null && cqaVar.T >= f2) {
                                if (cqaVar.S && (drawable instanceof p82)) {
                                    ((p82) drawable).g(cqaVar.P);
                                }
                                if (cqaVar.S) {
                                    Drawable drawable7 = cqaVar.d;
                                    if (drawable7 instanceof vk7) {
                                        ((vk7) drawable7).n();
                                    }
                                }
                                cqaVar.d = null;
                                cqaVar.e = false;
                                cqaVar.F();
                                cqaVar.P.invalidate();
                                pm.h3(d5aVar);
                            }
                        }
                        i5++;
                        fo5Var2 = fo5Var;
                        f8 = f2;
                        f7 = f5;
                        d5aVar2 = d5aVar;
                    }
                    if (cqaVar.T != f8) {
                        cqaVar.P.invalidate();
                        break;
                    }
                } else {
                    aqa aqaVar5 = cqaVar.Q;
                    if (aqaVar5 != null) {
                        aqaVar5.d = false;
                        aqaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = cqaVar.b;
                if ((drawable8 instanceof vk7) && cqaVar.P != null) {
                    vk7 vk7Var4 = (vk7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = vk7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.g0(0.0f, 0.0f, width3, height3);
                        vk7Var4.L.g(canvas);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                aqa aqaVar = this.b.Q;
                if (aqaVar != null) {
                    aqaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
