// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y68 extends View implements xue {
    public final ave a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public x68[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public xjf w;
    public x68 x;

    /* JADX WARN: Multi-variable type inference failed */
    public y68(int i, int i2, ave aveVar, Context context) {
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
        this.a = aveVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            x68[] x68VarArr = this.f;
            if (i2 >= x68VarArr.length) {
                return;
            }
            x68 x68Var = x68VarArr[i2];
            boolean z2 = x68Var.o == i;
            x68Var.m = z2;
            if (!z) {
                x68Var.n.g(z2, true);
            }
            x68Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                x68[] x68VarArr = this.f;
                if (i >= x68VarArr.length) {
                    break;
                }
                x68VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = eve.u0(eve.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(pm.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - pm.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        x68 x68Var;
        x68 x68Var2;
        xjf xjfVar;
        xjf xjfVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                x68[] x68VarArr = this.f;
                if (i >= x68VarArr.length) {
                    break;
                }
                if (x68VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    x68Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = x68Var;
                if (x68Var != null) {
                    x68Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                x68 x68Var3 = this.x;
                if (x68Var3 != x68Var) {
                    if (x68Var3 != null) {
                        x68Var3.l.c(false);
                    }
                    if (x68Var != null) {
                        x68Var.l.c(true);
                    }
                    if (this.x != null && x68Var != null && (xjfVar2 = this.w) != null) {
                        xjfVar2.a(Integer.valueOf(x68Var.o));
                    }
                    this.x = x68Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (x68Var2 = this.x) != null && (xjfVar = this.w) != null) {
                    xjfVar.a(Integer.valueOf(x68Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        x68[] x68VarArr2 = this.f;
                        if (i2 >= x68VarArr2.length) {
                            break;
                        }
                        x68VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        x68Var = null;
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
        rd7 w1 = rd7.w1(this.d);
        byte b = this.c;
        vz0 vz0Var = b == 1 ? w1.K3 : w1.L3;
        int size2 = vz0Var == null ? 0 : ((ArrayList) vz0Var.d).size();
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
        float min = Math.min(pm.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, pm.M(8.0f));
        float min3 = Math.min(0.31578946f * min, pm.M(11.33f));
        boolean z = true;
        setMeasuredDimension(size, (int) (((r15 + 1) * min3) + ((size2 / i4) * min)));
        x68[] x68VarArr = this.f;
        if (x68VarArr == null || x68VarArr.length != size2) {
            this.f = new x68[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new x68(this);
                if (b == b2) {
                    x68 x68Var = this.f[i5];
                    int i6 = this.h[i5];
                    x68Var.o = i6;
                    x68Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = eve.W7;
                    } else {
                        int[] iArr = eve.l8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int u0 = eve.u0(i3, this.a);
                    x68Var.g = false;
                    x68Var.f = false;
                    x68Var.a.setColor(u0);
                } else if (vz0Var != null) {
                    ArrayList arrayList = (ArrayList) vz0Var.d;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((hd7) arrayList.get(i5)).c;
                        this.f[i5].b((hd7) arrayList.get(i5));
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
                RectF rectF = pm.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i7].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i7].q.set(rectF);
                x68 x68Var2 = this.f[i7];
                boolean z2 = x68Var2.o == this.s ? z : false;
                x68Var2.m = z2;
                boolean z3 = z;
                x68Var2.n.g(z2, z3);
                x68Var2.r.invalidate();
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

    public void setOnColorClick(xjf xjfVar) {
        this.w = xjfVar;
    }

    @Override // xue
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        rd7 w1 = rd7.w1(this.d);
        byte b = this.c;
        vz0 vz0Var = b == 1 ? w1.K3 : w1.L3;
        int i2 = 0;
        while (true) {
            x68[] x68VarArr = this.f;
            if (i2 >= x68VarArr.length) {
                invalidate();
                return;
            }
            ave aveVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                x68 x68Var = x68VarArr[i2];
                int i3 = iArr[i2];
                x68Var.o = i3;
                x68Var.h = i3 < 0;
                if (i3 < 0) {
                    i = eve.W7;
                } else {
                    int[] iArr2 = eve.l8;
                    i = iArr2[i3 % iArr2.length];
                }
                int u0 = eve.u0(i, aveVar);
                x68Var.g = false;
                x68Var.f = false;
                x68Var.a.setColor(u0);
            } else if (i2 < 7 && b == 1) {
                x68 x68Var2 = x68VarArr[i2];
                int i4 = iArr[i2];
                x68Var2.o = i4;
                int u02 = eve.u0(eve.l8[i4], aveVar);
                x68Var2.g = false;
                x68Var2.f = false;
                x68Var2.a.setColor(u02);
            } else if (vz0Var != null) {
                ArrayList arrayList = (ArrayList) vz0Var.d;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((hd7) arrayList.get(i2)).c;
                    this.f[i2].b((hd7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
