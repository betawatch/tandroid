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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yua extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bva b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yua(bva bvaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bvaVar;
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
        iq5 iq5Var;
        jia jiaVar;
        int i;
        int i2;
        Drawable drawable;
        zua zuaVar;
        zua zuaVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        bva bvaVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = bvaVar.b;
                iq5 iq5Var2 = bvaVar.H;
                jia jiaVar2 = bvaVar.S;
                if (drawable2 != null && !bvaVar.K) {
                    Drawable newDrawable = bvaVar.getNewDrawable();
                    boolean newDrawableMotion = bvaVar.getNewDrawableMotion();
                    if (newDrawable != bvaVar.b && newDrawable != null) {
                        if (jwb.h1()) {
                            bvaVar.d = bvaVar.b;
                            bvaVar.e = bvaVar.c;
                        }
                        Drawable drawable3 = bvaVar.b;
                        if (drawable3 instanceof xm7) {
                            ((xm7) drawable3).q(null);
                        }
                        if (newDrawable instanceof xm7) {
                            xm7 xm7Var = (xm7) newDrawable;
                            xm7Var.s(bvaVar.M);
                            xm7Var.r(jiaVar2);
                            xm7Var.q(bvaVar.O);
                        }
                        Drawable drawable4 = bvaVar.b;
                        if ((drawable4 instanceof xm7) && bvaVar.d != drawable4) {
                            ((xm7) drawable4).r(null);
                        }
                        bvaVar.b = newDrawable;
                        if (bvaVar.P && (newDrawable instanceof ba2)) {
                            ((ba2) newDrawable).f(this);
                        }
                        if (bvaVar.P) {
                            Drawable drawable5 = bvaVar.b;
                            if (drawable5 instanceof xm7) {
                                ((xm7) drawable5).l();
                            }
                        }
                        bvaVar.c = newDrawableMotion;
                        bvaVar.Q = 0.0f;
                        bvaVar.N(bvaVar.b);
                        bvaVar.F();
                    } else if (bvaVar.c != newDrawableMotion) {
                        bvaVar.c = newDrawableMotion;
                        bvaVar.F();
                    }
                    float f8 = 1.0f;
                    bvaVar.Q = Utilities.i((am.t / 200.0f) + bvaVar.Q, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? bvaVar.d : bvaVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            iq5Var = iq5Var2;
                            jiaVar = jiaVar2;
                        } else {
                            if (i5 != 1 || bvaVar.d == null || iq5Var2 == null) {
                                drawable6.setAlpha(ru7.d4);
                            } else {
                                drawable6.setAlpha((int) (bvaVar.Q * 255.0f));
                            }
                            if (i5 == 0 ? bvaVar.e : bvaVar.c) {
                                f = bvaVar.E;
                                f3 = bvaVar.x;
                                f4 = bvaVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof xm7;
                            f5 = f7;
                            if (z2) {
                                xm7 xm7Var2 = (xm7) drawable6;
                                if (xm7Var2.t != null) {
                                    int currentActionBarHeight = bvaVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (bvaVar.I()) {
                                        f6 = 2.0f;
                                        if (bvaVar.s) {
                                            i3 = am.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !bvaVar.Q() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            iq5Var = iq5Var2;
                                            jiaVar = jiaVar2;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i7 = (int) f3;
                                            int i8 = ((measuredHeight - ceil2) / 2) + bvaVar.F + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - bvaVar.h);
                                            drawable6.setBounds(i7, i8, ceil + i7, ceil2 + i8);
                                            drawable6.draw(canvas);
                                            bvaVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                wm7 wm7Var = bvaVar.R;
                                                if (bvaVar.N != null) {
                                                    Matrix matrix = xm7Var2.g0;
                                                    Bitmap bitmap = xm7Var2.t;
                                                    if (bitmap == null || xm7Var2.L == null || (list = xm7Var2.J) == null || (i4 = xm7Var2.K) < 0 || i4 >= list.size()) {
                                                        zua zuaVar3 = bvaVar.N;
                                                        zuaVar3.d = false;
                                                        zuaVar3.b();
                                                    } else {
                                                        Rect bounds = xm7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (xm7Var2.s < 0 && xm7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((d4d) xm7Var2.J.get(xm7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((d4d) xm7Var2.J.get(xm7Var2.K)).a;
                                                        float[] fArr = xm7Var2.h0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        wm7Var.a = fArr[0];
                                                        wm7Var.b = fArr[1];
                                                        wm7Var.c = rectF.width() * hypot;
                                                        wm7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        wm7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        wm7Var.f = f11 < f5;
                                                        zua zuaVar4 = bvaVar.N;
                                                        zuaVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(wm7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(wm7Var.d));
                                                        double radians = Math.toRadians(wm7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        bva.O(zuaVar4, ((int) Math.ceil((wm7Var.d * abs2) + (wm7Var.c * abs))) + 2, ((int) Math.ceil((wm7Var.d * abs) + (wm7Var.c * abs2))) + 2);
                                                        yua yuaVar = zuaVar4.a;
                                                        bva.O(yuaVar, max3, max4);
                                                        yuaVar.setScaleX(wm7Var.c / max3);
                                                        yuaVar.setScaleY(((wm7Var.f ? -1 : 1) * wm7Var.d) / max4);
                                                        yuaVar.setRotation(wm7Var.e);
                                                        yuaVar.setTranslationX((r10 - max3) / f6);
                                                        yuaVar.setTranslationY((r6 - max4) / f6);
                                                        zuaVar4.b = wm7Var.a;
                                                        zuaVar4.c = wm7Var.b;
                                                        zuaVar4.a();
                                                        zuaVar4.d = true;
                                                        zuaVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!bvaVar.Q()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    iq5Var = iq5Var2;
                                    jiaVar = jiaVar2;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i72 = (int) f3;
                                    int i82 = ((measuredHeight - ceil22) / 2) + bvaVar.F + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - bvaVar.h);
                                    drawable6.setBounds(i72, i82, ceil3 + i72, ceil22 + i82);
                                    drawable6.draw(canvas);
                                    bvaVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    jiaVar = jiaVar2;
                                    iq5Var = iq5Var2;
                                    if (i5 == 1 && (zuaVar2 = bvaVar.N) != null) {
                                        zuaVar2.d = false;
                                        zuaVar2.b();
                                    }
                                    if (bvaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - bvaVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, bvaVar.F, getMeasuredWidth(), bvaVar.F + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (bvaVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                iq5Var = iq5Var2;
                                jiaVar = jiaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (bvaVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - bvaVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    bvaVar.G(canvas);
                                    if (bvaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (bvaVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - bvaVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, bvaVar.F, getMeasuredWidth(), getRootView().getMeasuredHeight() + bvaVar.F);
                                    drawable6.draw(canvas);
                                    bvaVar.G(canvas);
                                    if (bvaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (bvaVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - bvaVar.h);
                                    }
                                    if (drawable6 instanceof ba2) {
                                        ba2 ba2Var = (ba2) drawable6;
                                        ba2Var.b = this;
                                        xm7 xm7Var3 = ba2Var.f;
                                        if (xm7Var3 != null) {
                                            xm7Var3.s(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float d = xz6.d(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float d2 = xz6.d(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) d, (int) (bvaVar.F + d2), (int) ((getMeasuredWidth() * f) + d), (int) ku2.g(getRootView().getMeasuredHeight(), f, bvaVar.F, d2));
                                    drawable6.draw(canvas);
                                    bvaVar.G(canvas);
                                    if (bvaVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / am.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    bvaVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (bvaVar.H() ? a.getCurrentActionBarHeight() : 0) + ((bvaVar.I() && bvaVar.s) ? am.m : 0);
                                    int measuredHeight3 = bvaVar.Q() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i9 = ((measuredHeight3 - ceil5) / 2) + bvaVar.F + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - bvaVar.h);
                                    drawable6.setBounds(measuredWidth, i9, ceil4 + measuredWidth, ceil5 + i9);
                                    drawable6.draw(canvas);
                                    bvaVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (zuaVar = bvaVar.N) != null) {
                                if (!z) {
                                    zuaVar.d = false;
                                    zuaVar.b();
                                }
                                bvaVar.N.setAlpha((bvaVar.d == null || iq5Var == null) ? f2 : bvaVar.Q);
                            }
                            if (i5 == 0 && (drawable = bvaVar.d) != null && bvaVar.Q >= f2) {
                                if (bvaVar.P && (drawable instanceof ba2)) {
                                    ((ba2) drawable).g(bvaVar.M);
                                }
                                if (bvaVar.P) {
                                    Drawable drawable7 = bvaVar.d;
                                    if (drawable7 instanceof xm7) {
                                        ((xm7) drawable7).m();
                                    }
                                }
                                bvaVar.d = null;
                                bvaVar.e = false;
                                bvaVar.F();
                                bvaVar.M.invalidate();
                                am.f3(jiaVar);
                            }
                        }
                        i5++;
                        iq5Var2 = iq5Var;
                        f8 = f2;
                        f7 = f5;
                        jiaVar2 = jiaVar;
                    }
                    if (bvaVar.Q != f8) {
                        bvaVar.M.invalidate();
                        break;
                    }
                } else {
                    zua zuaVar5 = bvaVar.N;
                    if (zuaVar5 != null) {
                        zuaVar5.d = false;
                        zuaVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = bvaVar.b;
                if ((drawable8 instanceof xm7) && bvaVar.M != null) {
                    xm7 xm7Var4 = (xm7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = xm7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.i0(0.0f, 0.0f, width3, height3);
                        xm7Var4.L.h(canvas, null);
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
                zua zuaVar = this.b.N;
                if (zuaVar != null) {
                    zuaVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
