// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zk8 extends View implements e8c {
    public final h8c a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public yk8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public kyc w;
    public yk8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public zk8(int i, int i2, h8c h8cVar, Context context) {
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
        this.a = h8cVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            yk8[] yk8VarArr = this.f;
            if (i2 >= yk8VarArr.length) {
                return;
            }
            yk8 yk8Var = yk8VarArr[i2];
            boolean z2 = yk8Var.o == i;
            yk8Var.m = z2;
            if (!z) {
                yk8Var.n.g(z2, true);
            }
            yk8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                yk8[] yk8VarArr = this.f;
                if (i >= yk8VarArr.length) {
                    break;
                }
                yk8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = l8c.u0(l8c.X6, this.a);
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
        yk8 yk8Var;
        yk8 yk8Var2;
        kyc kycVar;
        kyc kycVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                yk8[] yk8VarArr = this.f;
                if (i >= yk8VarArr.length) {
                    break;
                }
                if (yk8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    yk8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = yk8Var;
                if (yk8Var != null) {
                    yk8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                yk8 yk8Var3 = this.x;
                if (yk8Var3 != yk8Var) {
                    if (yk8Var3 != null) {
                        yk8Var3.l.c(false);
                    }
                    if (yk8Var != null) {
                        yk8Var.l.c(true);
                    }
                    if (this.x != null && yk8Var != null && (kycVar2 = this.w) != null) {
                        kycVar2.a(Integer.valueOf(yk8Var.o));
                    }
                    this.x = yk8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (yk8Var2 = this.x) != null && (kycVar = this.w) != null) {
                    kycVar.a(Integer.valueOf(yk8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        yk8[] yk8VarArr2 = this.f;
                        if (i2 >= yk8VarArr2.length) {
                            break;
                        }
                        yk8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        yk8Var = null;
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
        pq7 v1 = pq7.v1(this.d);
        byte b = this.c;
        gq7 gq7Var = b == 1 ? v1.K3 : v1.L3;
        int size2 = gq7Var == null ? 0 : gq7Var.c.size();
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
        yk8[] yk8VarArr = this.f;
        if (yk8VarArr == null || yk8VarArr.length != size2) {
            this.f = new yk8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new yk8(this);
                if (b == b2) {
                    yk8 yk8Var = this.f[i5];
                    int i6 = this.h[i5];
                    yk8Var.o = i6;
                    yk8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = l8c.W7;
                    } else {
                        int[] iArr = l8c.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = l8c.u0(i3, this.a);
                    yk8Var.g = false;
                    yk8Var.f = false;
                    yk8Var.a.setColor(u0);
                } else if (gq7Var != null) {
                    ArrayList arrayList = gq7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((fq7) arrayList.get(i5)).c;
                        this.f[i5].b((fq7) arrayList.get(i5));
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
                yk8 yk8Var2 = this.f[i7];
                boolean z2 = yk8Var2.o == this.s ? z : false;
                yk8Var2.m = z2;
                boolean z3 = z;
                yk8Var2.n.g(z2, z3);
                yk8Var2.r.invalidate();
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

    public void setOnColorClick(kyc kycVar) {
        this.w = kycVar;
    }

    @Override // e8c
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        pq7 v1 = pq7.v1(this.d);
        byte b = this.c;
        gq7 gq7Var = b == 1 ? v1.K3 : v1.L3;
        int i2 = 0;
        while (true) {
            yk8[] yk8VarArr = this.f;
            if (i2 >= yk8VarArr.length) {
                invalidate();
                return;
            }
            h8c h8cVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                yk8 yk8Var = yk8VarArr[i2];
                int i3 = iArr[i2];
                yk8Var.o = i3;
                yk8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = l8c.W7;
                } else {
                    int[] iArr2 = l8c.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = l8c.u0(i, h8cVar);
                yk8Var.g = false;
                yk8Var.f = false;
                yk8Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                yk8 yk8Var2 = yk8VarArr[i2];
                int i4 = iArr[i2];
                yk8Var2.o = i4;
                int u02 = l8c.u0(l8c.l8[i4], h8cVar);
                yk8Var2.g = false;
                yk8Var2.f = false;
                yk8Var2.a.setColor(u02);
            } else if (gq7Var != null) {
                ArrayList arrayList = gq7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((fq7) arrayList.get(i2)).c;
                    this.f[i2].b((fq7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
