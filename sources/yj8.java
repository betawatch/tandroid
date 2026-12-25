// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yj8 extends View implements w6c {
    public final z6c a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public xj8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public cxc w;
    public xj8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public yj8(int i, int i2, z6c z6cVar, Context context) {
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
        this.a = z6cVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            xj8[] xj8VarArr = this.f;
            if (i2 >= xj8VarArr.length) {
                return;
            }
            xj8 xj8Var = xj8VarArr[i2];
            boolean z2 = xj8Var.o == i;
            xj8Var.m = z2;
            if (!z) {
                xj8Var.n.g(z2, true);
            }
            xj8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                xj8[] xj8VarArr = this.f;
                if (i >= xj8VarArr.length) {
                    break;
                }
                xj8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = d7c.u0(d7c.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(cn.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - cn.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xj8 xj8Var;
        xj8 xj8Var2;
        cxc cxcVar;
        cxc cxcVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                xj8[] xj8VarArr = this.f;
                if (i >= xj8VarArr.length) {
                    break;
                }
                if (xj8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    xj8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = xj8Var;
                if (xj8Var != null) {
                    xj8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                xj8 xj8Var3 = this.x;
                if (xj8Var3 != xj8Var) {
                    if (xj8Var3 != null) {
                        xj8Var3.l.c(false);
                    }
                    if (xj8Var != null) {
                        xj8Var.l.c(true);
                    }
                    if (this.x != null && xj8Var != null && (cxcVar2 = this.w) != null) {
                        cxcVar2.a(Integer.valueOf(xj8Var.o));
                    }
                    this.x = xj8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (xj8Var2 = this.x) != null && (cxcVar = this.w) != null) {
                    cxcVar.a(Integer.valueOf(xj8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        xj8[] xj8VarArr2 = this.f;
                        if (i2 >= xj8VarArr2.length) {
                            break;
                        }
                        xj8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        xj8Var = null;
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
        cq7 w1 = cq7.w1(this.d);
        byte b = this.c;
        tp7 tp7Var = b == 1 ? w1.K3 : w1.L3;
        int size2 = tp7Var == null ? 0 : tp7Var.c.size();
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
        float min = Math.min(cn.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, cn.M(8.0f));
        float min3 = Math.min(0.31578946f * min, cn.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        xj8[] xj8VarArr = this.f;
        if (xj8VarArr == null || xj8VarArr.length != size2) {
            this.f = new xj8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new xj8(this);
                if (b == b2) {
                    xj8 xj8Var = this.f[i5];
                    int i6 = this.h[i5];
                    xj8Var.o = i6;
                    xj8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = d7c.W7;
                    } else {
                        int[] iArr = d7c.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = d7c.u0(i3, this.a);
                    xj8Var.g = false;
                    xj8Var.f = false;
                    xj8Var.a.setColor(u0);
                } else if (tp7Var != null) {
                    ArrayList arrayList = tp7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((sp7) arrayList.get(i5)).c;
                        this.f[i5].b((sp7) arrayList.get(i5));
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
                RectF rectF = cn.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                xj8 xj8Var2 = this.f[i7];
                boolean z2 = xj8Var2.o == this.s ? z : false;
                xj8Var2.m = z2;
                boolean z3 = z;
                xj8Var2.n.g(z2, z3);
                xj8Var2.r.invalidate();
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

    public void setOnColorClick(cxc cxcVar) {
        this.w = cxcVar;
    }

    @Override // w6c
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        cq7 w1 = cq7.w1(this.d);
        byte b = this.c;
        tp7 tp7Var = b == 1 ? w1.K3 : w1.L3;
        int i2 = 0;
        while (true) {
            xj8[] xj8VarArr = this.f;
            if (i2 >= xj8VarArr.length) {
                invalidate();
                return;
            }
            z6c z6cVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                xj8 xj8Var = xj8VarArr[i2];
                int i3 = iArr[i2];
                xj8Var.o = i3;
                xj8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = d7c.W7;
                } else {
                    int[] iArr2 = d7c.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = d7c.u0(i, z6cVar);
                xj8Var.g = false;
                xj8Var.f = false;
                xj8Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                xj8 xj8Var2 = xj8VarArr[i2];
                int i4 = iArr[i2];
                xj8Var2.o = i4;
                int u02 = d7c.u0(d7c.l8[i4], z6cVar);
                xj8Var2.g = false;
                xj8Var2.f = false;
                xj8Var2.a.setColor(u02);
            } else if (tp7Var != null) {
                ArrayList arrayList = tp7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((sp7) arrayList.get(i2)).c;
                    this.f[i2].b((sp7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
