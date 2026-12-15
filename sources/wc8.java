// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wc8 extends View implements zxb {
    public final cyb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public vc8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public cnc w;
    public vc8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public wc8(int i, int i2, cyb cybVar, Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.h = new int[]{5, 3, 1, 0, 2, 4, 6, -1};
        this.n = new Paint(1);
        this.r = true;
        this.s = 0;
        this.c = i;
        this.d = i2;
        this.a = cybVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            vc8[] vc8VarArr = this.f;
            if (i2 >= vc8VarArr.length) {
                return;
            }
            vc8 vc8Var = vc8VarArr[i2];
            boolean z2 = vc8Var.o == i;
            vc8Var.m = z2;
            if (!z) {
                vc8Var.n.f(z2, true);
            }
            vc8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                vc8[] vc8VarArr = this.f;
                if (i >= vc8VarArr.length) {
                    break;
                }
                vc8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = gyb.u0(gyb.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(bm.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vc8 vc8Var;
        vc8 vc8Var2;
        cnc cncVar;
        cnc cncVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                vc8[] vc8VarArr = this.f;
                if (i >= vc8VarArr.length) {
                    break;
                }
                if (vc8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    vc8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = vc8Var;
                if (vc8Var != null) {
                    vc8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                vc8 vc8Var3 = this.x;
                if (vc8Var3 != vc8Var) {
                    if (vc8Var3 != null) {
                        vc8Var3.l.c(false);
                    }
                    if (vc8Var != null) {
                        vc8Var.l.c(true);
                    }
                    if (this.x != null && vc8Var != null && (cncVar2 = this.w) != null) {
                        cncVar2.a(Integer.valueOf(vc8Var.o));
                    }
                    this.x = vc8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (vc8Var2 = this.x) != null && (cncVar = this.w) != null) {
                    cncVar.a(Integer.valueOf(vc8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        vc8[] vc8VarArr2 = this.f;
                        if (i2 >= vc8VarArr2.length) {
                            break;
                        }
                        vc8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        vc8Var = null;
        if (motionEvent.getAction() != 0) {
        }
        return true;
    }

    public int getColorId() {
        return this.s;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        oj7 s1 = oj7.s1(this.d);
        byte b = this.c;
        ej7 ej7Var = b == 1 ? s1.H3 : s1.I3;
        int size2 = ej7Var == null ? 0 : ej7Var.c.size();
        int i4 = 8;
        byte b2 = 2;
        if (b == 2) {
            size2 = 8;
        }
        if (b != 2 && b == 1) {
            i4 = 7;
        }
        float f = size;
        float f2 = i4;
        float f3 = i4 + 1;
        float min = Math.min(bm.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, bm.M(8.0f));
        float min3 = Math.min(0.31578946f * min, bm.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        vc8[] vc8VarArr = this.f;
        if (vc8VarArr == null || vc8VarArr.length != size2) {
            this.f = new vc8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new vc8(this);
                if (b == b2) {
                    vc8 vc8Var = this.f[i5];
                    int i6 = this.h[i5];
                    vc8Var.o = i6;
                    vc8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = gyb.W7;
                    } else {
                        int[] iArr = gyb.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = gyb.u0(i3, this.a);
                    vc8Var.g = false;
                    vc8Var.f = false;
                    vc8Var.a.setColor(u0);
                } else if (ej7Var != null) {
                    ArrayList arrayList = ej7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((dj7) arrayList.get(i5)).c;
                        this.f[i5].b((dj7) arrayList.get(i5));
                    }
                }
                i5++;
                b2 = 2;
            }
        }
        float f4 = ((f - ((f3 * min2) + (f2 * min))) / 2.0f) + min2;
        if (this.f != null) {
            int i7 = 0;
            float f5 = f4;
            float f6 = min3;
            while (i7 < this.f.length) {
                RectF rectF = bm.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                vc8 vc8Var2 = this.f[i7];
                boolean z2 = vc8Var2.o == this.s ? z : false;
                vc8Var2.m = z2;
                boolean z3 = z;
                vc8Var2.n.f(z2, z3);
                vc8Var2.r.invalidate();
                if (i7 % i4 == i4 - 1) {
                    f6 += min + min3;
                    f5 = f4;
                } else {
                    f5 = min + min2 + f5;
                }
                i7++;
                z = z3;
            }
        }
    }

    public void setCloseAsLock(boolean z) {
        this.e = z;
    }

    public void setDivider(boolean z) {
        this.r = z;
        invalidate();
    }

    public void setOnColorClick(cnc cncVar) {
        this.w = cncVar;
    }

    @Override // zxb
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        oj7 s1 = oj7.s1(this.d);
        byte b = this.c;
        ej7 ej7Var = b == 1 ? s1.H3 : s1.I3;
        int i2 = 0;
        while (true) {
            vc8[] vc8VarArr = this.f;
            if (i2 >= vc8VarArr.length) {
                invalidate();
                return;
            }
            cyb cybVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                vc8 vc8Var = vc8VarArr[i2];
                int i3 = iArr[i2];
                vc8Var.o = i3;
                vc8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = gyb.W7;
                } else {
                    int[] iArr2 = gyb.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = gyb.u0(i, cybVar);
                vc8Var.g = false;
                vc8Var.f = false;
                vc8Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                vc8 vc8Var2 = vc8VarArr[i2];
                int i4 = iArr[i2];
                vc8Var2.o = i4;
                int u02 = gyb.u0(gyb.l8[i4], cybVar);
                vc8Var2.g = false;
                vc8Var2.f = false;
                vc8Var2.a.setColor(u02);
            } else if (ej7Var != null) {
                ArrayList arrayList = ej7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((dj7) arrayList.get(i2)).c;
                    this.f[i2].b((dj7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
