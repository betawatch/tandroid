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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z4b extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c5b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z4b(c5b c5bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = c5bVar;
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
        ww5 ww5Var;
        xia xiaVar;
        int i;
        int i2;
        Drawable drawable;
        a5b a5bVar;
        a5b a5bVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        c5b c5bVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = c5bVar.b;
                ww5 ww5Var2 = c5bVar.K;
                xia xiaVar2 = c5bVar.V;
                if (drawable2 != null && !c5bVar.N) {
                    Drawable newDrawable = c5bVar.getNewDrawable();
                    boolean newDrawableMotion = c5bVar.getNewDrawableMotion();
                    if (newDrawable != c5bVar.b && newDrawable != null) {
                        if (fqd.g1()) {
                            c5bVar.d = c5bVar.b;
                            c5bVar.e = c5bVar.c;
                        }
                        Drawable drawable3 = c5bVar.b;
                        if (drawable3 instanceof lu7) {
                            ((lu7) drawable3).r(null);
                        }
                        if (newDrawable instanceof lu7) {
                            lu7 lu7Var = (lu7) newDrawable;
                            lu7Var.t(c5bVar.P);
                            lu7Var.s(xiaVar2);
                            lu7Var.r(c5bVar.R);
                        }
                        Drawable drawable4 = c5bVar.b;
                        if ((drawable4 instanceof lu7) && c5bVar.d != drawable4) {
                            ((lu7) drawable4).s(null);
                        }
                        c5bVar.b = newDrawable;
                        if (c5bVar.S && (newDrawable instanceof wb2)) {
                            ((wb2) newDrawable).f(this);
                        }
                        if (c5bVar.S) {
                            Drawable drawable5 = c5bVar.b;
                            if (drawable5 instanceof lu7) {
                                ((lu7) drawable5).m();
                            }
                        }
                        c5bVar.c = newDrawableMotion;
                        c5bVar.T = 0.0f;
                        c5bVar.M(c5bVar.b);
                        c5bVar.F();
                    } else if (c5bVar.c != newDrawableMotion) {
                        c5bVar.c = newDrawableMotion;
                        c5bVar.F();
                    }
                    float f8 = 1.0f;
                    c5bVar.T = Utilities.i((an.t / 200.0f) + c5bVar.T, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? c5bVar.d : c5bVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            ww5Var = ww5Var2;
                            xiaVar = xiaVar2;
                        } else {
                            if (i5 != 1 || c5bVar.d == null || ww5Var2 == null) {
                                drawable6.setAlpha(q28.d4);
                            } else {
                                drawable6.setAlpha((int) (c5bVar.T * 255.0f));
                            }
                            if (i5 == 0 ? c5bVar.e : c5bVar.c) {
                                f = c5bVar.H;
                                f3 = c5bVar.x;
                                f4 = c5bVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof lu7;
                            f5 = f7;
                            if (z2) {
                                lu7 lu7Var2 = (lu7) drawable6;
                                if (lu7Var2.t != null) {
                                    int currentActionBarHeight = c5bVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (c5bVar.I()) {
                                        f6 = 2.0f;
                                        if (c5bVar.s) {
                                            i3 = an.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !c5bVar.P() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            int i7 = measuredHeight;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            ww5Var = ww5Var2;
                                            xiaVar = xiaVar2;
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i8 = (int) f3;
                                            int i9 = ((i7 - ceil2) / 2) + c5bVar.I + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - c5bVar.h);
                                            drawable6.setBounds(i8, i9, ceil + i8, ceil2 + i9);
                                            drawable6.draw(canvas);
                                            c5bVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                ku7 ku7Var = c5bVar.U;
                                                if (c5bVar.Q != null) {
                                                    Matrix matrix = lu7Var2.j0;
                                                    Bitmap bitmap = lu7Var2.t;
                                                    if (bitmap == null || lu7Var2.L == null || (list = lu7Var2.J) == null || (i4 = lu7Var2.K) < 0 || i4 >= list.size()) {
                                                        a5b a5bVar3 = c5bVar.Q;
                                                        a5bVar3.d = false;
                                                        a5bVar3.b();
                                                    } else {
                                                        Rect bounds = lu7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (lu7Var2.s < 0 && lu7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((z0f) lu7Var2.J.get(lu7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((z0f) lu7Var2.J.get(lu7Var2.K)).a;
                                                        float[] fArr = lu7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        ku7Var.a = fArr[0];
                                                        ku7Var.b = fArr[1];
                                                        ku7Var.c = rectF.width() * hypot;
                                                        ku7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        ku7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        ku7Var.f = f11 < f5;
                                                        a5b a5bVar4 = c5bVar.Q;
                                                        a5bVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(ku7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(ku7Var.d));
                                                        double radians = Math.toRadians(ku7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        c5b.N(a5bVar4, ((int) Math.ceil((ku7Var.d * abs2) + (ku7Var.c * abs))) + 2, ((int) Math.ceil((ku7Var.d * abs) + (ku7Var.c * abs2))) + 2);
                                                        z4b z4bVar = a5bVar4.a;
                                                        c5b.N(z4bVar, max3, max4);
                                                        z4bVar.setScaleX(ku7Var.c / max3);
                                                        z4bVar.setScaleY(((ku7Var.f ? -1 : 1) * ku7Var.d) / max4);
                                                        z4bVar.setRotation(ku7Var.e);
                                                        z4bVar.setTranslationX((r11 - max3) / f6);
                                                        z4bVar.setTranslationY((r6 - max4) / f6);
                                                        a5bVar4.b = ku7Var.a;
                                                        a5bVar4.c = ku7Var.b;
                                                        a5bVar4.a();
                                                        a5bVar4.d = true;
                                                        a5bVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!c5bVar.P()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    int i72 = measuredHeight;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    ww5Var = ww5Var2;
                                    xiaVar = xiaVar2;
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i82 = (int) f3;
                                    int i92 = ((i72 - ceil22) / 2) + c5bVar.I + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - c5bVar.h);
                                    drawable6.setBounds(i82, i92, ceil3 + i82, ceil22 + i92);
                                    drawable6.draw(canvas);
                                    c5bVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    ww5Var = ww5Var2;
                                    xiaVar = xiaVar2;
                                    if (i5 == 1 && (a5bVar2 = c5bVar.Q) != null) {
                                        a5bVar2.d = false;
                                        a5bVar2.b();
                                    }
                                    if (c5bVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - c5bVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, c5bVar.I, getMeasuredWidth(), c5bVar.I + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (c5bVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                ww5Var = ww5Var2;
                                xiaVar = xiaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (c5bVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - c5bVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    c5bVar.G(canvas);
                                    if (c5bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (c5bVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - c5bVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, c5bVar.I, getMeasuredWidth(), getRootView().getMeasuredHeight() + c5bVar.I);
                                    drawable6.draw(canvas);
                                    c5bVar.G(canvas);
                                    if (c5bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (c5bVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - c5bVar.h);
                                    }
                                    if (drawable6 instanceof wb2) {
                                        wb2 wb2Var = (wb2) drawable6;
                                        wb2Var.b = this;
                                        lu7 lu7Var3 = wb2Var.f;
                                        if (lu7Var3 != null) {
                                            lu7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float c = cz6.c(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float c2 = cz6.c(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) c, (int) (c5bVar.I + c2), (int) ((getMeasuredWidth() * f) + c), (int) rw2.i(getRootView().getMeasuredHeight(), f, c5bVar.I, c2));
                                    drawable6.draw(canvas);
                                    c5bVar.G(canvas);
                                    if (c5bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / an.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    c5bVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (c5bVar.H() ? a.getCurrentActionBarHeight() : 0) + ((c5bVar.I() && c5bVar.s) ? an.m : 0);
                                    int measuredHeight3 = c5bVar.P() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i10 = ((measuredHeight3 - ceil5) / 2) + c5bVar.I + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - c5bVar.h);
                                    drawable6.setBounds(measuredWidth, i10, ceil4 + measuredWidth, ceil5 + i10);
                                    drawable6.draw(canvas);
                                    c5bVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (a5bVar = c5bVar.Q) != null) {
                                if (!z) {
                                    a5bVar.d = false;
                                    a5bVar.b();
                                }
                                c5bVar.Q.setAlpha((c5bVar.d == null || ww5Var == null) ? f2 : c5bVar.T);
                            }
                            if (i5 == 0 && (drawable = c5bVar.d) != null && c5bVar.T >= f2) {
                                if (c5bVar.S && (drawable instanceof wb2)) {
                                    ((wb2) drawable).g(c5bVar.P);
                                }
                                if (c5bVar.S) {
                                    Drawable drawable7 = c5bVar.d;
                                    if (drawable7 instanceof lu7) {
                                        ((lu7) drawable7).n();
                                    }
                                }
                                c5bVar.d = null;
                                c5bVar.e = false;
                                c5bVar.F();
                                c5bVar.P.invalidate();
                                an.h3(xiaVar);
                            }
                        }
                        i5++;
                        ww5Var2 = ww5Var;
                        f8 = f2;
                        f7 = f5;
                        xiaVar2 = xiaVar;
                    }
                    if (c5bVar.T != f8) {
                        c5bVar.P.invalidate();
                        break;
                    }
                } else {
                    a5b a5bVar5 = c5bVar.Q;
                    if (a5bVar5 != null) {
                        a5bVar5.d = false;
                        a5bVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = c5bVar.b;
                if ((drawable8 instanceof lu7) && c5bVar.P != null) {
                    lu7 lu7Var4 = (lu7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = lu7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.h0(0.0f, 0.0f, width3, height3);
                        lu7Var4.L.g(canvas);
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
                a5b a5bVar = this.b.Q;
                if (a5bVar != null) {
                    a5bVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
