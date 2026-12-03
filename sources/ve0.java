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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ve0 extends GradientDrawable {
    public final int[] a;
    public final bt b;
    public final bt c;
    public final bt d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public ve0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new bt(0);
        this.c = new bt(0);
        this.d = new bt(0);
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
        switch (te0.a[orientation.ordinal()]) {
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
            uq3 uq3Var = Utilities.e;
            Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
            uq3Var.getClass();
            for (Runnable runnable : runnableArr) {
                uq3Var.a(runnable);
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

    public final ue0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        bt btVar = this.b;
        int i = btVar.c;
        int i2 = 0;
        while (true) {
            bt btVar2 = this.d;
            if (i2 >= i) {
                ue0 ue0Var = (ue0) btVar2.remove(viewGroup);
                if (ue0Var != null) {
                    ue0Var.dispose();
                }
                fv5 fv5Var = new fv5(width, height);
                btVar.put(fv5Var, null);
                this.c.put(fv5Var, Boolean.TRUE);
                final re0 g = g(new fv5[]{fv5Var}, new se0(this, viewGroup), 0L);
                ue0 ue0Var2 = (ue0) btVar2.put(viewGroup, new ue0() { // from class: pe0
                    @Override // ue0
                    public final void dispose() {
                        ve0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return ue0Var2;
            }
            fv5 fv5Var2 = (fv5) btVar.f(i2);
            if (fv5Var2.a == width && fv5Var2.b == height) {
                Bitmap bitmap = (Bitmap) btVar.i(i2);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                } else {
                    super.draw(canvas);
                }
                return (ue0) btVar2.get(viewGroup);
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
        bt btVar = this.b;
        int i = btVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            fv5 fv5Var = (fv5) btVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - fv5Var.b, 2.0d) + Math.pow(width - fv5Var.a, 2.0d));
            if (sqrt >= f2 || (bitmap = (Bitmap) btVar.i(i2)) == null || ((bool = (Boolean) this.c.get(fv5Var)) != null && bool.booleanValue())) {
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

    public final /* synthetic */ void e(Runnable[] runnableArr, Bitmap bitmap, fv5 fv5Var, int i, jzd[] jzdVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        bt btVar = this.b;
        if (bitmap != null) {
            btVar.put(fv5Var, bitmap);
        } else {
            btVar.remove(fv5Var);
            this.c.remove(fv5Var);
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
        jzd jzdVar = jzdVarArr[0];
        if (jzdVar != null) {
            jzdVar.b(fv5Var.a, fv5Var.b);
            if (z) {
                return;
            }
            jzdVarArr[0].a();
            jzdVarArr[0] = null;
        }
    }

    public final re0 f(hf9 hf9Var, jzd jzdVar, long j) {
        fv5[] fv5VarArr = (fv5[]) hf9Var.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(fv5VarArr.length);
            for (fv5 fv5Var : fv5VarArr) {
                bt btVar = this.b;
                if (!btVar.containsKey(fv5Var)) {
                    btVar.put(fv5Var, null);
                    arrayList.add(fv5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((fv5[]) arrayList.toArray(new fv5[0]), jzdVar, j);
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

    public final re0 g(fv5[] fv5VarArr, jzd jzdVar, long j) {
        ve0 ve0Var;
        if (fv5VarArr.length == 0) {
            return null;
        }
        jzd[] jzdVarArr = {jzdVar};
        Runnable[] runnableArr = new Runnable[fv5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < fv5VarArr.length) {
            fv5 fv5Var = fv5VarArr[i];
            if (fv5Var.a == 0 || fv5Var.b == 0) {
                ve0Var = this;
            } else {
                uq3 uq3Var = Utilities.e;
                ve0Var = this;
                qe0 qe0Var = new qe0(ve0Var, fv5Var, runnableArr, i, jzdVarArr);
                runnableArr[i] = qe0Var;
                uq3Var.d(qe0Var, j);
            }
            i++;
            this = ve0Var;
        }
        return new re0(this, jzdVarArr, runnableArr, fv5VarArr);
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
