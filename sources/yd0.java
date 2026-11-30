// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yd0 extends GradientDrawable {
    public final int[] a;
    public final ps b;
    public final ps c;
    public final ps d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public yd0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new ps(0);
        this.c = new ps(0);
        this.d = new ps(0);
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.g = false;
        setDither(true);
        this.a = iArr;
        paint.setDither(true);
    }

    public static GradientDrawable.Orientation c(int i) {
        return i != 0 ? i != 90 ? i != 135 ? i != 180 ? i != 225 ? i != 270 ? i != 315 ? GradientDrawable.Orientation.BL_TR : GradientDrawable.Orientation.BR_TL : GradientDrawable.Orientation.RIGHT_LEFT : GradientDrawable.Orientation.TR_BL : GradientDrawable.Orientation.TOP_BOTTOM : GradientDrawable.Orientation.TL_BR : GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.BOTTOM_TOP;
    }

    public static Rect d(GradientDrawable.Orientation orientation, int i, int i2) {
        Rect rect = new Rect();
        switch (wd0.a[orientation.ordinal()]) {
            case 1:
                int i3 = i / 2;
                rect.left = i3;
                rect.top = 0;
                rect.right = i3;
                rect.bottom = i2;
                break;
            case 2:
                rect.left = i;
                rect.top = 0;
                rect.right = 0;
                rect.bottom = i2;
                break;
            case 3:
                rect.left = i;
                int i4 = i2 / 2;
                rect.top = i4;
                rect.right = 0;
                rect.bottom = i4;
                break;
            case 4:
                rect.left = i;
                rect.top = i2;
                rect.right = 0;
                rect.bottom = 0;
                break;
            case 5:
                int i5 = i / 2;
                rect.left = i5;
                rect.top = i2;
                rect.right = i5;
                rect.bottom = 0;
                break;
            case 6:
                rect.left = 0;
                rect.top = i2;
                rect.right = i;
                rect.bottom = 0;
                break;
            case 7:
                rect.left = 0;
                int i6 = i2 / 2;
                rect.top = i6;
                rect.right = i;
                rect.bottom = i6;
                break;
            default:
                rect.left = 0;
                rect.top = 0;
                rect.right = i;
                rect.bottom = i2;
                break;
        }
        return rect;
    }

    public final void a() {
        if (this.g) {
            return;
        }
        for (int size = this.e.size() - 1; size >= 0; size--) {
            dp3 dp3Var = Utilities.e;
            Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
            dp3Var.getClass();
            for (Runnable runnable : runnableArr) {
                dp3Var.a(runnable);
            }
        }
        for (int i = this.b.c - 1; i >= 0; i--) {
            Bitmap bitmap = (Bitmap) this.b.g(i);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.c.clear();
        this.d.clear();
        this.g = true;
    }

    public final xd0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        ps psVar = this.b;
        int i = psVar.c;
        int i2 = 0;
        while (true) {
            ps psVar2 = this.d;
            if (i2 >= i) {
                xd0 xd0Var = (xd0) psVar2.remove(viewGroup);
                if (xd0Var != null) {
                    xd0Var.dispose();
                }
                ls5 ls5Var = new ls5(width, height);
                psVar.put(ls5Var, null);
                this.c.put(ls5Var, Boolean.TRUE);
                final ud0 g = g(new ls5[]{ls5Var}, new vd0(this, viewGroup), 0L);
                xd0 xd0Var2 = (xd0) psVar2.put(viewGroup, new xd0() { // from class: sd0
                    @Override // xd0
                    public final void dispose() {
                        yd0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return xd0Var2;
            }
            ls5 ls5Var2 = (ls5) psVar.f(i2);
            if (ls5Var2.a == width && ls5Var2.b == height) {
                Bitmap bitmap = (Bitmap) psVar.i(i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                } else {
                    super.draw(canvas);
                }
                return (xd0) psVar2.get(viewGroup);
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        Boolean bool;
        if (this.g) {
            super.draw(canvas);
            return;
        }
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        ps psVar = this.b;
        int i = psVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            ls5 ls5Var = (ls5) psVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - ls5Var.b, 2.0d) + Math.pow(width - ls5Var.a, 2.0d));
            if (sqrt >= f2 || (bitmap = (Bitmap) psVar.i(i2)) == null || ((bool = (Boolean) this.c.get(ls5Var)) != null && bool.booleanValue())) {
                f = f2;
            } else {
                bitmap2 = bitmap;
                f = sqrt;
            }
        }
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, (Rect) null, bounds, this.f);
        } else {
            super.draw(canvas);
        }
    }

    public final /* synthetic */ void e(Runnable[] runnableArr, Bitmap bitmap, ls5 ls5Var, int i, hvd[] hvdVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        ps psVar = this.b;
        if (bitmap != null) {
            psVar.put(ls5Var, bitmap);
        } else {
            psVar.remove(ls5Var);
            this.c.remove(ls5Var);
        }
        runnableArr[i] = null;
        boolean z = true;
        if (runnableArr.length > 1) {
            for (Runnable runnable : runnableArr) {
                if (runnable != null) {
                    break;
                }
            }
        }
        z = false;
        if (!z) {
            arrayList.remove(runnableArr);
        }
        hvd hvdVar = hvdVarArr[0];
        if (hvdVar != null) {
            hvdVar.b(ls5Var.a, ls5Var.b);
            if (z) {
                return;
            }
            hvdVarArr[0].a();
            hvdVarArr[0] = null;
        }
    }

    public final ud0 f(wj6 wj6Var, hvd hvdVar, long j) {
        ls5[] ls5VarArr = (ls5[]) wj6Var.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(ls5VarArr.length);
            for (ls5 ls5Var : ls5VarArr) {
                ps psVar = this.b;
                if (!psVar.containsKey(ls5Var)) {
                    psVar.put(ls5Var, null);
                    arrayList.add(ls5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((ls5[]) arrayList.toArray(new ls5[0]), hvdVar, j);
            }
        }
        return null;
    }

    public final void finalize() {
        try {
            a();
        } finally {
            super.finalize();
        }
    }

    public final ud0 g(ls5[] ls5VarArr, hvd hvdVar, long j) {
        yd0 yd0Var;
        if (ls5VarArr.length == 0) {
            return null;
        }
        hvd[] hvdVarArr = {hvdVar};
        Runnable[] runnableArr = new Runnable[ls5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < ls5VarArr.length) {
            ls5 ls5Var = ls5VarArr[i];
            if (ls5Var.a == 0 || ls5Var.b == 0) {
                yd0Var = this;
            } else {
                dp3 dp3Var = Utilities.e;
                yd0Var = this;
                td0 td0Var = new td0(yd0Var, ls5Var, runnableArr, i, hvdVarArr);
                runnableArr[i] = td0Var;
                dp3Var.d(td0Var, j);
            }
            i++;
            this = yd0Var;
        }
        return new ud0(this, hvdVarArr, runnableArr, ls5VarArr);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        super.setAlpha(i);
        this.f.setAlpha(i);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f.setColorFilter(colorFilter);
    }
}
