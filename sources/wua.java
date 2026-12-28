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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wua extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zua b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wua(zua zuaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zuaVar;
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
        jr5 jr5Var;
        i7a i7aVar;
        int i;
        int i2;
        Drawable drawable;
        xua xuaVar;
        xua xuaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        zua zuaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = zuaVar.b;
                jr5 jr5Var2 = zuaVar.K;
                i7a i7aVar2 = zuaVar.V;
                if (drawable2 != null && !zuaVar.N) {
                    Drawable newDrawable = zuaVar.getNewDrawable();
                    boolean newDrawableMotion = zuaVar.getNewDrawableMotion();
                    if (newDrawable != zuaVar.b && newDrawable != null) {
                        if (aje.g1()) {
                            zuaVar.d = zuaVar.b;
                            zuaVar.e = zuaVar.c;
                        }
                        Drawable drawable3 = zuaVar.b;
                        if (drawable3 instanceof wn7) {
                            ((wn7) drawable3).r(null);
                        }
                        if (newDrawable instanceof wn7) {
                            wn7 wn7Var = (wn7) newDrawable;
                            wn7Var.t(zuaVar.P);
                            wn7Var.s(i7aVar2);
                            wn7Var.r(zuaVar.R);
                        }
                        Drawable drawable4 = zuaVar.b;
                        if ((drawable4 instanceof wn7) && zuaVar.d != drawable4) {
                            ((wn7) drawable4).s(null);
                        }
                        zuaVar.b = newDrawable;
                        if (zuaVar.S && (newDrawable instanceof v92)) {
                            ((v92) newDrawable).f(this);
                        }
                        if (zuaVar.S) {
                            Drawable drawable5 = zuaVar.b;
                            if (drawable5 instanceof wn7) {
                                ((wn7) drawable5).m();
                            }
                        }
                        zuaVar.c = newDrawableMotion;
                        zuaVar.T = 0.0f;
                        zuaVar.M(zuaVar.b);
                        zuaVar.F();
                    } else if (zuaVar.c != newDrawableMotion) {
                        zuaVar.c = newDrawableMotion;
                        zuaVar.F();
                    }
                    float f8 = 1.0f;
                    zuaVar.T = Utilities.i((nm.t / 200.0f) + zuaVar.T, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? zuaVar.d : zuaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            jr5Var = jr5Var2;
                            i7aVar = i7aVar2;
                        } else {
                            if (i5 != 1 || zuaVar.d == null || jr5Var2 == null) {
                                drawable6.setAlpha(yv7.d4);
                            } else {
                                drawable6.setAlpha((int) (zuaVar.T * 255.0f));
                            }
                            if (i5 == 0 ? zuaVar.e : zuaVar.c) {
                                f = zuaVar.H;
                                f3 = zuaVar.x;
                                f4 = zuaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof wn7;
                            f5 = f7;
                            if (z2) {
                                wn7 wn7Var2 = (wn7) drawable6;
                                if (wn7Var2.t != null) {
                                    int currentActionBarHeight = zuaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (zuaVar.I()) {
                                        f6 = 2.0f;
                                        if (zuaVar.s) {
                                            i3 = nm.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !zuaVar.P() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            int i7 = measuredHeight;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            jr5Var = jr5Var2;
                                            i7aVar = i7aVar2;
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i8 = (int) f3;
                                            int i9 = ((i7 - ceil2) / 2) + zuaVar.I + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - zuaVar.h);
                                            drawable6.setBounds(i8, i9, ceil + i8, ceil2 + i9);
                                            drawable6.draw(canvas);
                                            zuaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                vn7 vn7Var = zuaVar.U;
                                                if (zuaVar.Q != null) {
                                                    Matrix matrix = wn7Var2.j0;
                                                    Bitmap bitmap = wn7Var2.t;
                                                    if (bitmap == null || wn7Var2.L == null || (list = wn7Var2.J) == null || (i4 = wn7Var2.K) < 0 || i4 >= list.size()) {
                                                        xua xuaVar3 = zuaVar.Q;
                                                        xuaVar3.d = false;
                                                        xuaVar3.b();
                                                    } else {
                                                        Rect bounds = wn7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (wn7Var2.s < 0 && wn7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((zsf) wn7Var2.J.get(wn7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((zsf) wn7Var2.J.get(wn7Var2.K)).a;
                                                        float[] fArr = wn7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        vn7Var.a = fArr[0];
                                                        vn7Var.b = fArr[1];
                                                        vn7Var.c = rectF.width() * hypot;
                                                        vn7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        vn7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        vn7Var.f = f11 < f5;
                                                        xua xuaVar4 = zuaVar.Q;
                                                        xuaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(vn7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(vn7Var.d));
                                                        double radians = Math.toRadians(vn7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        zua.N(xuaVar4, ((int) Math.ceil((vn7Var.d * abs2) + (vn7Var.c * abs))) + 2, ((int) Math.ceil((vn7Var.d * abs) + (vn7Var.c * abs2))) + 2);
                                                        wua wuaVar = xuaVar4.a;
                                                        zua.N(wuaVar, max3, max4);
                                                        wuaVar.setScaleX(vn7Var.c / max3);
                                                        wuaVar.setScaleY(((vn7Var.f ? -1 : 1) * vn7Var.d) / max4);
                                                        wuaVar.setRotation(vn7Var.e);
                                                        wuaVar.setTranslationX((r11 - max3) / f6);
                                                        wuaVar.setTranslationY((r6 - max4) / f6);
                                                        xuaVar4.b = vn7Var.a;
                                                        xuaVar4.c = vn7Var.b;
                                                        xuaVar4.a();
                                                        xuaVar4.d = true;
                                                        xuaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!zuaVar.P()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    int i72 = measuredHeight;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    jr5Var = jr5Var2;
                                    i7aVar = i7aVar2;
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i82 = (int) f3;
                                    int i92 = ((i72 - ceil22) / 2) + zuaVar.I + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - zuaVar.h);
                                    drawable6.setBounds(i82, i92, ceil3 + i82, ceil22 + i92);
                                    drawable6.draw(canvas);
                                    zuaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    jr5Var = jr5Var2;
                                    i7aVar = i7aVar2;
                                    if (i5 == 1 && (xuaVar2 = zuaVar.Q) != null) {
                                        xuaVar2.d = false;
                                        xuaVar2.b();
                                    }
                                    if (zuaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - zuaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, zuaVar.I, getMeasuredWidth(), zuaVar.I + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (zuaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                jr5Var = jr5Var2;
                                i7aVar = i7aVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (zuaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - zuaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    zuaVar.G(canvas);
                                    if (zuaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (zuaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - zuaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, zuaVar.I, getMeasuredWidth(), getRootView().getMeasuredHeight() + zuaVar.I);
                                    drawable6.draw(canvas);
                                    zuaVar.G(canvas);
                                    if (zuaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (zuaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - zuaVar.h);
                                    }
                                    if (drawable6 instanceof v92) {
                                        v92 v92Var = (v92) drawable6;
                                        v92Var.b = this;
                                        wn7 wn7Var3 = v92Var.f;
                                        if (wn7Var3 != null) {
                                            wn7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float d = ss6.d(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float d2 = ss6.d(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) d, (int) (zuaVar.I + d2), (int) ((getMeasuredWidth() * f) + d), (int) du2.i(getRootView().getMeasuredHeight(), f, zuaVar.I, d2));
                                    drawable6.draw(canvas);
                                    zuaVar.G(canvas);
                                    if (zuaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / nm.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    zuaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (zuaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((zuaVar.I() && zuaVar.s) ? nm.m : 0);
                                    int measuredHeight3 = zuaVar.P() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i10 = ((measuredHeight3 - ceil5) / 2) + zuaVar.I + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - zuaVar.h);
                                    drawable6.setBounds(measuredWidth, i10, ceil4 + measuredWidth, ceil5 + i10);
                                    drawable6.draw(canvas);
                                    zuaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (xuaVar = zuaVar.Q) != null) {
                                if (!z) {
                                    xuaVar.d = false;
                                    xuaVar.b();
                                }
                                zuaVar.Q.setAlpha((zuaVar.d == null || jr5Var == null) ? f2 : zuaVar.T);
                            }
                            if (i5 == 0 && (drawable = zuaVar.d) != null && zuaVar.T >= f2) {
                                if (zuaVar.S && (drawable instanceof v92)) {
                                    ((v92) drawable).g(zuaVar.P);
                                }
                                if (zuaVar.S) {
                                    Drawable drawable7 = zuaVar.d;
                                    if (drawable7 instanceof wn7) {
                                        ((wn7) drawable7).n();
                                    }
                                }
                                zuaVar.d = null;
                                zuaVar.e = false;
                                zuaVar.F();
                                zuaVar.P.invalidate();
                                nm.h3(i7aVar);
                            }
                        }
                        i5++;
                        jr5Var2 = jr5Var;
                        f8 = f2;
                        f7 = f5;
                        i7aVar2 = i7aVar;
                    }
                    if (zuaVar.T != f8) {
                        zuaVar.P.invalidate();
                        break;
                    }
                } else {
                    xua xuaVar5 = zuaVar.Q;
                    if (xuaVar5 != null) {
                        xuaVar5.d = false;
                        xuaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = zuaVar.b;
                if ((drawable8 instanceof wn7) && zuaVar.P != null) {
                    wn7 wn7Var4 = (wn7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = wn7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.g0(0.0f, 0.0f, width3, height3);
                        wn7Var4.L.g(canvas);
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
                xua xuaVar = this.b.Q;
                if (xuaVar != null) {
                    xuaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
