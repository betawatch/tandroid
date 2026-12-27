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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y5b extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b6b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y5b(b6b b6bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = b6bVar;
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
        yw5 yw5Var;
        yja yjaVar;
        int i;
        int i2;
        Drawable drawable;
        z5b z5bVar;
        z5b z5bVar2;
        float f6;
        int i3;
        List list;
        int i4;
        byte b = this.a;
        float f7 = 0.0f;
        b6b b6bVar = this.b;
        switch (b) {
            case 0:
                Drawable drawable2 = b6bVar.b;
                yw5 yw5Var2 = b6bVar.K;
                yja yjaVar2 = b6bVar.V;
                if (drawable2 != null && !b6bVar.N) {
                    Drawable newDrawable = b6bVar.getNewDrawable();
                    boolean newDrawableMotion = b6bVar.getNewDrawableMotion();
                    if (newDrawable != b6bVar.b && newDrawable != null) {
                        if (ord.g1()) {
                            b6bVar.d = b6bVar.b;
                            b6bVar.e = b6bVar.c;
                        }
                        Drawable drawable3 = b6bVar.b;
                        if (drawable3 instanceof zu7) {
                            ((zu7) drawable3).r(null);
                        }
                        if (newDrawable instanceof zu7) {
                            zu7 zu7Var = (zu7) newDrawable;
                            zu7Var.t(b6bVar.P);
                            zu7Var.s(yjaVar2);
                            zu7Var.r(b6bVar.R);
                        }
                        Drawable drawable4 = b6bVar.b;
                        if ((drawable4 instanceof zu7) && b6bVar.d != drawable4) {
                            ((zu7) drawable4).s(null);
                        }
                        b6bVar.b = newDrawable;
                        if (b6bVar.S && (newDrawable instanceof xb2)) {
                            ((xb2) newDrawable).f(this);
                        }
                        if (b6bVar.S) {
                            Drawable drawable5 = b6bVar.b;
                            if (drawable5 instanceof zu7) {
                                ((zu7) drawable5).m();
                            }
                        }
                        b6bVar.c = newDrawableMotion;
                        b6bVar.T = 0.0f;
                        b6bVar.M(b6bVar.b);
                        b6bVar.F();
                    } else if (b6bVar.c != newDrawableMotion) {
                        b6bVar.c = newDrawableMotion;
                        b6bVar.F();
                    }
                    float f8 = 1.0f;
                    b6bVar.T = Utilities.i((an.t / 200.0f) + b6bVar.T, 1.0f, 0.0f);
                    int i5 = 0;
                    while (i5 < 2) {
                        Drawable drawable6 = i5 == 0 ? b6bVar.d : b6bVar.b;
                        if (drawable6 == null) {
                            f2 = f8;
                            f5 = f7;
                            yw5Var = yw5Var2;
                            yjaVar = yjaVar2;
                        } else {
                            if (i5 != 1 || b6bVar.d == null || yw5Var2 == null) {
                                drawable6.setAlpha(e38.d4);
                            } else {
                                drawable6.setAlpha((int) (b6bVar.T * 255.0f));
                            }
                            if (i5 == 0 ? b6bVar.e : b6bVar.c) {
                                f = b6bVar.H;
                                f3 = b6bVar.x;
                                f4 = b6bVar.y;
                                f2 = f8;
                            } else {
                                f = f8;
                                f2 = f;
                                f3 = f7;
                                f4 = f3;
                            }
                            boolean z2 = drawable6 instanceof zu7;
                            f5 = f7;
                            if (z2) {
                                zu7 zu7Var2 = (zu7) drawable6;
                                if (zu7Var2.t != null) {
                                    int currentActionBarHeight = b6bVar.H() ? a.getCurrentActionBarHeight() : 0;
                                    if (b6bVar.I()) {
                                        f6 = 2.0f;
                                        if (b6bVar.s) {
                                            i3 = an.m;
                                            int i6 = currentActionBarHeight + i3;
                                            int measuredHeight = !b6bVar.P() ? getRootView().getMeasuredHeight() - i6 : getHeight();
                                            z = z2;
                                            float max = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                            int i7 = measuredHeight;
                                            int ceil = (int) Math.ceil(drawable6.getIntrinsicWidth() * max * f);
                                            yw5Var = yw5Var2;
                                            yjaVar = yjaVar2;
                                            int ceil2 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max * f);
                                            int i8 = (int) f3;
                                            int i9 = ((i7 - ceil2) / 2) + b6bVar.I + i6 + ((int) f4);
                                            canvas.save();
                                            canvas.clipRect(0, i6, ceil, getMeasuredHeight() - b6bVar.h);
                                            drawable6.setBounds(i8, i9, ceil + i8, ceil2 + i9);
                                            drawable6.draw(canvas);
                                            b6bVar.G(canvas);
                                            canvas.restore();
                                            if (i5 == 1) {
                                                yu7 yu7Var = b6bVar.U;
                                                if (b6bVar.Q != null) {
                                                    Matrix matrix = zu7Var2.j0;
                                                    Bitmap bitmap = zu7Var2.t;
                                                    if (bitmap == null || zu7Var2.L == null || (list = zu7Var2.J) == null || (i4 = zu7Var2.K) < 0 || i4 >= list.size()) {
                                                        z5b z5bVar3 = b6bVar.Q;
                                                        z5bVar3.d = false;
                                                        z5bVar3.b();
                                                    } else {
                                                        Rect bounds = zu7Var2.getBounds();
                                                        float width = bounds.width();
                                                        float height = bounds.height();
                                                        float width2 = bitmap.getWidth();
                                                        float height2 = bitmap.getHeight();
                                                        float max2 = Math.max(width / width2, height / height2);
                                                        float f9 = ((width - (width2 * max2)) / f6) + bounds.left;
                                                        float f10 = ((height - (height2 * max2)) / f6) + bounds.top;
                                                        if (zu7Var2.s < 0 && zu7Var2.u && max2 <= 1.4f && max2 >= 0.8f) {
                                                            max2 = f2;
                                                        }
                                                        matrix.set(((o2f) zu7Var2.J.get(zu7Var2.K)).b);
                                                        matrix.postScale(max2, max2);
                                                        matrix.postTranslate(f9, f10);
                                                        RectF rectF = ((o2f) zu7Var2.J.get(zu7Var2.K)).a;
                                                        float[] fArr = zu7Var2.k0;
                                                        matrix.getValues(fArr);
                                                        float hypot = (float) Math.hypot(fArr[0], fArr[3]);
                                                        float hypot2 = (float) Math.hypot(fArr[1], fArr[4]);
                                                        float f11 = (fArr[0] * fArr[4]) - (fArr[1] * fArr[3]);
                                                        fArr[0] = rectF.centerX();
                                                        fArr[1] = rectF.centerY();
                                                        matrix.mapPoints(fArr, 0, fArr, 0, 1);
                                                        yu7Var.a = fArr[0];
                                                        yu7Var.b = fArr[1];
                                                        yu7Var.c = rectF.width() * hypot;
                                                        yu7Var.d = rectF.height() * hypot2;
                                                        matrix.getValues(fArr);
                                                        yu7Var.e = (float) Math.toDegrees(Math.atan2(fArr[3], fArr[0]));
                                                        yu7Var.f = f11 < f5;
                                                        z5b z5bVar4 = b6bVar.Q;
                                                        z5bVar4.getClass();
                                                        int max3 = Math.max(1, (int) Math.ceil(yu7Var.c));
                                                        int max4 = Math.max(1, (int) Math.ceil(yu7Var.d));
                                                        double radians = Math.toRadians(yu7Var.e);
                                                        float abs = (float) Math.abs(Math.cos(radians));
                                                        float abs2 = (float) Math.abs(Math.sin(radians));
                                                        b6b.N(z5bVar4, ((int) Math.ceil((yu7Var.d * abs2) + (yu7Var.c * abs))) + 2, ((int) Math.ceil((yu7Var.d * abs) + (yu7Var.c * abs2))) + 2);
                                                        y5b y5bVar = z5bVar4.a;
                                                        b6b.N(y5bVar, max3, max4);
                                                        y5bVar.setScaleX(yu7Var.c / max3);
                                                        y5bVar.setScaleY(((yu7Var.f ? -1 : 1) * yu7Var.d) / max4);
                                                        y5bVar.setRotation(yu7Var.e);
                                                        y5bVar.setTranslationX((r11 - max3) / f6);
                                                        y5bVar.setTranslationY((r6 - max4) / f6);
                                                        z5bVar4.b = yu7Var.a;
                                                        z5bVar4.c = yu7Var.b;
                                                        z5bVar4.a();
                                                        z5bVar4.d = true;
                                                        z5bVar4.b();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        f6 = 2.0f;
                                    }
                                    i3 = 0;
                                    int i62 = currentActionBarHeight + i3;
                                    if (!b6bVar.P()) {
                                    }
                                    z = z2;
                                    float max5 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight / drawable6.getIntrinsicHeight());
                                    int i72 = measuredHeight;
                                    int ceil3 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max5 * f);
                                    yw5Var = yw5Var2;
                                    yjaVar = yjaVar2;
                                    int ceil22 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max5 * f);
                                    int i82 = (int) f3;
                                    int i92 = ((i72 - ceil22) / 2) + b6bVar.I + i62 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, i62, ceil3, getMeasuredHeight() - b6bVar.h);
                                    drawable6.setBounds(i82, i92, ceil3 + i82, ceil22 + i92);
                                    drawable6.draw(canvas);
                                    b6bVar.G(canvas);
                                    canvas.restore();
                                    if (i5 == 1) {
                                    }
                                } else {
                                    z = z2;
                                    yw5Var = yw5Var2;
                                    yjaVar = yjaVar2;
                                    if (i5 == 1 && (z5bVar2 = b6bVar.Q) != null) {
                                        z5bVar2.d = false;
                                        z5bVar2.b();
                                    }
                                    if (b6bVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - b6bVar.h);
                                    }
                                    int measuredHeight2 = getRootView().getMeasuredHeight();
                                    drawable6.setBounds(0, b6bVar.I, getMeasuredWidth(), b6bVar.I + ((int) ((measuredHeight2 - r3) + f4)));
                                    drawable6.draw(canvas);
                                    if (b6bVar.h != 0) {
                                        canvas.restore();
                                    }
                                }
                            } else {
                                z = z2;
                                yw5Var = yw5Var2;
                                yjaVar = yjaVar2;
                                if (drawable6 instanceof ColorDrawable) {
                                    if (b6bVar.h != 0) {
                                        canvas.save();
                                        i2 = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - b6bVar.h);
                                    } else {
                                        i2 = 0;
                                    }
                                    drawable6.setBounds(i2, i2, getMeasuredWidth(), getRootView().getMeasuredHeight());
                                    drawable6.draw(canvas);
                                    b6bVar.G(canvas);
                                    if (b6bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (drawable6 instanceof GradientDrawable) {
                                    if (b6bVar.h != 0) {
                                        canvas.save();
                                        i = 0;
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - b6bVar.h);
                                    } else {
                                        i = 0;
                                    }
                                    drawable6.setBounds(i, b6bVar.I, getMeasuredWidth(), getRootView().getMeasuredHeight() + b6bVar.I);
                                    drawable6.draw(canvas);
                                    b6bVar.G(canvas);
                                    if (b6bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (!(drawable6 instanceof BitmapDrawable)) {
                                    if (b6bVar.h != 0) {
                                        canvas.save();
                                        canvas.clipRect(0, 0, getMeasuredWidth(), getRootView().getMeasuredHeight() - b6bVar.h);
                                    }
                                    if (drawable6 instanceof xb2) {
                                        xb2 xb2Var = (xb2) drawable6;
                                        xb2Var.b = this;
                                        zu7 zu7Var3 = xb2Var.f;
                                        if (zu7Var3 != null) {
                                            zu7Var3.t(this);
                                        }
                                    }
                                    float f12 = f - f2;
                                    float c = qz6.c(-getMeasuredWidth(), f12, 2.0f, f3);
                                    float c2 = qz6.c(-getRootView().getMeasuredHeight(), f12, 2.0f, f4);
                                    drawable6.setBounds((int) c, (int) (b6bVar.I + c2), (int) ((getMeasuredWidth() * f) + c), (int) sw2.i(getRootView().getMeasuredHeight(), f, b6bVar.I, c2));
                                    drawable6.draw(canvas);
                                    b6bVar.G(canvas);
                                    if (b6bVar.h != 0) {
                                        canvas.restore();
                                    }
                                } else if (((BitmapDrawable) drawable6).getTileModeX() == Shader.TileMode.REPEAT) {
                                    canvas.save();
                                    float f13 = 2.0f / an.p;
                                    canvas.scale(f13, f13);
                                    drawable6.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f13), (int) Math.ceil(getRootView().getMeasuredHeight() / f13));
                                    drawable6.draw(canvas);
                                    b6bVar.G(canvas);
                                    canvas.restore();
                                } else {
                                    int currentActionBarHeight2 = (b6bVar.H() ? a.getCurrentActionBarHeight() : 0) + ((b6bVar.I() && b6bVar.s) ? an.m : 0);
                                    int measuredHeight3 = b6bVar.P() ? getRootView().getMeasuredHeight() - currentActionBarHeight2 : getHeight();
                                    float max6 = Math.max(getMeasuredWidth() / drawable6.getIntrinsicWidth(), measuredHeight3 / drawable6.getIntrinsicHeight());
                                    int ceil4 = (int) Math.ceil(drawable6.getIntrinsicWidth() * max6 * f);
                                    int ceil5 = (int) Math.ceil(drawable6.getIntrinsicHeight() * max6 * f);
                                    int measuredWidth = ((getMeasuredWidth() - ceil4) / 2) + ((int) f3);
                                    int i10 = ((measuredHeight3 - ceil5) / 2) + b6bVar.I + currentActionBarHeight2 + ((int) f4);
                                    canvas.save();
                                    canvas.clipRect(0, currentActionBarHeight2, ceil4, getMeasuredHeight() - b6bVar.h);
                                    drawable6.setBounds(measuredWidth, i10, ceil4 + measuredWidth, ceil5 + i10);
                                    drawable6.draw(canvas);
                                    b6bVar.G(canvas);
                                    canvas.restore();
                                }
                            }
                            if (i5 == 1 && (z5bVar = b6bVar.Q) != null) {
                                if (!z) {
                                    z5bVar.d = false;
                                    z5bVar.b();
                                }
                                b6bVar.Q.setAlpha((b6bVar.d == null || yw5Var == null) ? f2 : b6bVar.T);
                            }
                            if (i5 == 0 && (drawable = b6bVar.d) != null && b6bVar.T >= f2) {
                                if (b6bVar.S && (drawable instanceof xb2)) {
                                    ((xb2) drawable).g(b6bVar.P);
                                }
                                if (b6bVar.S) {
                                    Drawable drawable7 = b6bVar.d;
                                    if (drawable7 instanceof zu7) {
                                        ((zu7) drawable7).n();
                                    }
                                }
                                b6bVar.d = null;
                                b6bVar.e = false;
                                b6bVar.F();
                                b6bVar.P.invalidate();
                                an.h3(yjaVar);
                            }
                        }
                        i5++;
                        yw5Var2 = yw5Var;
                        f8 = f2;
                        f7 = f5;
                        yjaVar2 = yjaVar;
                    }
                    if (b6bVar.T != f8) {
                        b6bVar.P.invalidate();
                        break;
                    }
                } else {
                    z5b z5bVar5 = b6bVar.Q;
                    if (z5bVar5 != null) {
                        z5bVar5.d = false;
                        z5bVar5.b();
                        break;
                    }
                }
                break;
            default:
                Drawable drawable8 = b6bVar.b;
                if ((drawable8 instanceof zu7) && b6bVar.P != null) {
                    zu7 zu7Var4 = (zu7) drawable8;
                    float width3 = getWidth();
                    float height3 = getHeight();
                    ImageReceiver imageReceiver = zu7Var4.L;
                    if (imageReceiver != null) {
                        imageReceiver.h0(0.0f, 0.0f, width3, height3);
                        zu7Var4.L.g(canvas);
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
                z5b z5bVar = this.b.Q;
                if (z5bVar != null) {
                    z5bVar.b();
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
