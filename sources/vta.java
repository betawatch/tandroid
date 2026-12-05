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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vta extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bua b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vta(bua buaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = buaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                this.b.T();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01af  */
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
        zo5 zo5Var;
        uta utaVar;
        int i;
        int i2;
        Drawable drawable;
        xta xtaVar;
        xta xtaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        bua buaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = buaVar.b;
                zo5 zo5Var2 = buaVar.H;
                uta utaVar2 = buaVar.h0;
                if (drawable2 != null && !buaVar.K) {
                    Drawable newDrawable = buaVar.getNewDrawable();
                    boolean newDrawableMotion = buaVar.getNewDrawableMotion();
                    if (newDrawable != buaVar.b && newDrawable != null) {
                        if (lvb.f1()) {
                            buaVar.d = buaVar.b;
                            buaVar.e = buaVar.c;
                        }
                        Drawable drawable3 = buaVar.b;
                        if (drawable3 instanceof yl7) {
                            ((yl7) drawable3).q(null);
                        }
                        if (newDrawable instanceof yl7) {
                            yl7 yl7Var = (yl7) newDrawable;
                            yl7Var.s(buaVar.M);
                            yl7Var.r(utaVar2);
                            yl7Var.q(buaVar.O);
                        }
                        Drawable drawable4 = buaVar.b;
                        if ((drawable4 instanceof yl7) && buaVar.d != drawable4) {
                            ((yl7) drawable4).r(null);
                        }
                        buaVar.b = newDrawable;
                        if (buaVar.P && (newDrawable instanceof u92)) {
                            ((u92) newDrawable).f(this);
                        }
                        if (buaVar.P) {
                            Drawable drawable5 = buaVar.b;
                            if (drawable5 instanceof yl7) {
                                ((yl7) drawable5).l();
                            }
                        }
                        buaVar.c = newDrawableMotion;
                        buaVar.f0 = 0.0f;
                        buaVar.U(buaVar.b);
                        buaVar.G();
                    } else if (buaVar.c != newDrawableMotion) {
                        buaVar.c = newDrawableMotion;
                        buaVar.G();
                    }
                    float f8 = 1.0f;
                    buaVar.f0 = Utilities.i((pl.t / 200.0f) + buaVar.f0, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? buaVar.d : buaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            zo5Var = zo5Var2;
                            utaVar = utaVar2;
                        } else {
                            if (i5 != 1 || buaVar.d == null || zo5Var2 == null) {
                                drawable6.setAlpha(rt7.d4);
                            } else {
                                drawable6.setAlpha((int) (buaVar.f0 * 255.0f));
                            }
                            if (i5 == 0 ? buaVar.e : buaVar.c) {
                                f = buaVar.E;
                                f3 = buaVar.x;
                                f4 = buaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof yl7;
                            f5 = f7;
                            if (z2) {
                                yl7 yl7Var2 = (yl7) drawable6;
                                if (yl7Var2.t != null) {
                                    int currentActionBarHeight = buaVar.P() ? a.getCurrentActionBarHeight() : 0;
                                    if (buaVar.Q()) {
                                        f6 = 2.0f;
                                        if (buaVar.s) {
                                            i3 = pl.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !buaVar.Y() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            zo5Var = zo5Var2;
                                            utaVar = utaVar2;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i7 = (int) f3;
                                            int i8 = ((measuredHeight - ceil2) / 2) + buaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - buaVar.h);
                                            drawable6.setBounds(i7, i8, ceil + i7, ceil2 + i8);
                                            drawable6.draw(canvas);
                                            buaVar.H(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                xl7 xl7Var = buaVar.g0;
                                                if (buaVar.N != null) {
                                                    Matrix matrix = yl7Var2.g0;
                                                    Bitmap bitmap = yl7Var2.t;
                                                    if (bitmap == null || yl7Var2.L == null || (list = yl7Var2.J) == null || (i4 = yl7Var2.K) < 0 || i4 >= list.size()) {
                                                        xta xtaVar3 = buaVar.N;
                                                        xtaVar3.d = false;
                                                        xtaVar3.b();
                                                    } else {
                                                        Rect bounds = yl7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (yl7Var2.s < 0 && yl7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((l3d) yl7Var2.J.get(yl7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((l3d) yl7Var2.J.get(yl7Var2.K)).a;
                                                        float[] fArr = yl7Var2.h0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        xl7Var.a = fArr[0];
                                                        xl7Var.b = fArr[1];
                                                        xl7Var.c = rectF.width() * hypot;
                                                        xl7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        xl7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        xl7Var.f = f11 < f5;
                                                        xta xtaVar4 = buaVar.N;
                                                        xtaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(xl7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(xl7Var.d));
                                                        double radians = Math.toRadians(xl7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        bua.V(xtaVar4, ((int) Math.ceil((xl7Var.d * abs2) + (xl7Var.c * abs))) + 2, ((int) Math.ceil((xl7Var.d * abs) + (xl7Var.c * abs2))) + 2);
                                                        vta vtaVar = xtaVar4.a;
                                                        bua.V(vtaVar, max3, max4);
                                                        vtaVar.setScaleX(xl7Var.c / max3);
                                                        vtaVar.setScaleY(((xl7Var.f ? -1 : 1) * xl7Var.d) / max4);
                                                        vtaVar.setRotation(xl7Var.e);
                                                        vtaVar.setTranslationX((r10 - max3) / f6);
                                                        vtaVar.setTranslationY((r6 - max4) / f6);
                                                        xtaVar4.b = xl7Var.a;
                                                        xtaVar4.c = xl7Var.b;
                                                        xtaVar4.a();
                                                        xtaVar4.d = true;
                                                        xtaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!buaVar.Y()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    zo5Var = zo5Var2;
                                    utaVar = utaVar2;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i72 = (int) f3;
                                    int i82 = ((measuredHeight - ceil22) / 2) + buaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - buaVar.h);
                                    drawable6.setBounds(i72, i82, ceil3 + i72, ceil22 + i82);
                                    drawable6.draw(canvas);
                                    buaVar.H(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    utaVar = utaVar2;
                                    zo5Var = zo5Var2;
                                    if (i5 == 1 && (xtaVar2 = buaVar.N) != null) {
                                        xtaVar2.d = false;
                                        xtaVar2.b();
                                    }
                                    if (buaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - buaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, buaVar.F, getMeasuredWidth(), buaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (buaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                zo5Var = zo5Var2;
                                utaVar = utaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (buaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - buaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    buaVar.H(canvas);
                                    if (buaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (buaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - buaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, buaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + buaVar.F);
                                    drawable6.draw(canvas);
                                    buaVar.H(canvas);
                                    if (buaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (buaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - buaVar.h);
                                    }
                                    if (drawable6 instanceof u92) {
                                        u92 u92Var = (u92) drawable6;
                                        u92Var.b = this;
                                        yl7 yl7Var3 = u92Var.f;
                                        if (yl7Var3 != null) {
                                            yl7Var3.s(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float d = wx6.d(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float d2 = wx6.d(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) d, (int) (buaVar.F + d2), (int) ((getMeasuredWidth() * f) + d), (int) zt2.h(getRootView().getMeasuredHeight(), f, buaVar.F, d2));
                                    drawable6.draw(canvas);
                                    buaVar.H(canvas);
                                    if (buaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / pl.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    buaVar.H(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (buaVar.P() ? a.getCurrentActionBarHeight() : 0) + ((buaVar.Q() && buaVar.s) ? pl.m : 0);
                                    int measuredHeight3 = buaVar.Y() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i9 = ((measuredHeight3 - ceil5) / 2) + buaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - buaVar.h);
                                    drawable6.setBounds(measuredWidth, i9, ceil4 + measuredWidth, ceil5 + i9);
                                    drawable6.draw(canvas);
                                    buaVar.H(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (xtaVar = buaVar.N) != null) {
                                if (!z) {
                                    xtaVar.d = false;
                                    xtaVar.b();
                                }
                                buaVar.N.setAlpha((buaVar.d == null || zo5Var == null) ? f2 : buaVar.f0);
                            }
                            if (i5 == 0 && (drawable = buaVar.d) != null && buaVar.f0 >= f2) {
                                if (buaVar.P && (drawable instanceof u92)) {
                                    ((u92) drawable).g(buaVar.M);
                                }
                                if (buaVar.P) {
                                    Drawable drawable7 = buaVar.d;
                                    if (drawable7 instanceof yl7) {
                                        ((yl7) drawable7).m();
                                    }
                                }
                                buaVar.d = null;
                                buaVar.e = false;
                                buaVar.G();
                                buaVar.M.invalidate();
                                pl.e3(utaVar);
                            }
                        }
                        i5++;
                        zo5Var2 = zo5Var;
                        f8 = f2;
                        f7 = f5;
                        utaVar2 = utaVar;
                    }
                    if (buaVar.f0 != f8) {
                        buaVar.M.invalidate();
                        break;
                    }
                } else {
                    xta xtaVar5 = buaVar.N;
                    if (xtaVar5 != null) {
                        xtaVar5.d = false;
                        xtaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = buaVar.b;
                if ((drawable8 instanceof yl7) && buaVar.M != null) {
                    yl7 yl7Var4 = (yl7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = yl7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.i0(0.0f, 0.0f, width3, height3);
                        yl7Var4.L.h(canvas, null);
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
                xta xtaVar = this.b.N;
                if (xtaVar != null) {
                    xtaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
