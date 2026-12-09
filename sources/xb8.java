// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xb8 extends View implements fwb {
    public final iwb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public wb8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public glc w;
    public wb8 x;

    /* JADX WARN: Multi-variable type inference failed */
    public xb8(int i, int i2, iwb iwbVar, Context context) {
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
        this.a = iwbVar;
    }

    public final void a(int i, boolean z) {
        this.s = i;
        if (this.f == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            wb8[] wb8VarArr = this.f;
            if (i2 >= wb8VarArr.length) {
                return;
            }
            wb8 wb8Var = wb8VarArr[i2];
            boolean z2 = wb8Var.o == i;
            wb8Var.m = z2;
            if (!z) {
                wb8Var.n.f(z2, true);
            }
            wb8Var.r.invalidate();
            i2++;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                wb8[] wb8VarArr = this.f;
                if (i >= wb8VarArr.length) {
                    break;
                }
                wb8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int w0 = nwb.w0(nwb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(w0);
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
        wb8 wb8Var;
        wb8 wb8Var2;
        glc glcVar;
        glc glcVar2;
        if (this.f != null) {
            int i = 0;
            while (true) {
                wb8[] wb8VarArr = this.f;
                if (i >= wb8VarArr.length) {
                    break;
                }
                if (wb8VarArr[i].q.contains(motionEvent.getX(), motionEvent.getY())) {
                    wb8Var = this.f[i];
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() != 0) {
                this.x = wb8Var;
                if (wb8Var != null) {
                    wb8Var.l.c(true);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            } else if (motionEvent.getAction() == 2) {
                wb8 wb8Var3 = this.x;
                if (wb8Var3 != wb8Var) {
                    if (wb8Var3 != null) {
                        wb8Var3.l.c(false);
                    }
                    if (wb8Var != null) {
                        wb8Var.l.c(true);
                    }
                    if (this.x != null && wb8Var != null && (glcVar2 = this.w) != null) {
                        glcVar2.a(Integer.valueOf(wb8Var.o));
                    }
                    this.x = wb8Var;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && (wb8Var2 = this.x) != null && (glcVar = this.w) != null) {
                    glcVar.a(Integer.valueOf(wb8Var2.o));
                }
                if (this.f != null) {
                    int i2 = 0;
                    while (true) {
                        wb8[] wb8VarArr2 = this.f;
                        if (i2 >= wb8VarArr2.length) {
                            break;
                        }
                        wb8VarArr2[i2].l.c(false);
                        i2++;
                    }
                }
                this.x = null;
                return true;
            }
            return true;
        }
        wb8Var = null;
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
        xi7 s1 = xi7.s1(this.d);
        byte b = this.c;
        oi7 oi7Var = b == 1 ? s1.H3 : s1.I3;
        int size2 = oi7Var == null ? 0 : oi7Var.c.size();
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
        wb8[] wb8VarArr = this.f;
        if (wb8VarArr == null || wb8VarArr.length != size2) {
            this.f = new wb8[size2];
            int i5 = 0;
            while (i5 < size2) {
                this.f[i5] = new wb8(this);
                if (b == b2) {
                    wb8 wb8Var = this.f[i5];
                    int i6 = this.h[i5];
                    wb8Var.o = i6;
                    wb8Var.h = i6 < 0;
                    if (i6 < 0) {
                        i3 = nwb.c8;
                    } else {
                        int[] iArr = nwb.r8;
                        i3 = iArr[i6 % iArr.length];
                    }
                    int w0 = nwb.w0(i3, this.a);
                    wb8Var.g = false;
                    wb8Var.f = false;
                    wb8Var.a.setColor(w0);
                } else if (oi7Var != null) {
                    ArrayList arrayList = oi7Var.c;
                    if (i5 >= 0 && i5 < arrayList.size()) {
                        this.f[i5].o = ((ni7) arrayList.get(i5)).c;
                        this.f[i5].b((ni7) arrayList.get(i5));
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
                wb8 wb8Var2 = this.f[i7];
                boolean z2 = wb8Var2.o == this.s ? z : false;
                wb8Var2.m = z2;
                boolean z3 = z;
                wb8Var2.n.f(z2, z3);
                wb8Var2.r.invalidate();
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

    public void setOnColorClick(glc glcVar) {
        this.w = glcVar;
    }

    @Override // fwb
    public final void updateColors() {
        int i;
        if (this.f == null) {
            return;
        }
        xi7 s1 = xi7.s1(this.d);
        byte b = this.c;
        oi7 oi7Var = b == 1 ? s1.H3 : s1.I3;
        int i2 = 0;
        while (true) {
            wb8[] wb8VarArr = this.f;
            if (i2 >= wb8VarArr.length) {
                invalidate();
                return;
            }
            iwb iwbVar = this.a;
            int[] iArr = this.h;
            if (b == 2) {
                wb8 wb8Var = wb8VarArr[i2];
                int i3 = iArr[i2];
                wb8Var.o = i3;
                wb8Var.h = i3 < 0;
                if (i3 < 0) {
                    i = nwb.c8;
                } else {
                    int[] iArr2 = nwb.r8;
                    i = iArr2[i3 % iArr2.length];
                }
                int w0 = nwb.w0(i, iwbVar);
                wb8Var.g = false;
                wb8Var.f = false;
                wb8Var.a.setColor(w0);
            } else if (i2 < 7 && b == 1) {
                wb8 wb8Var2 = wb8VarArr[i2];
                int i4 = iArr[i2];
                wb8Var2.o = i4;
                int w02 = nwb.w0(nwb.r8[i4], iwbVar);
                wb8Var2.g = false;
                wb8Var2.f = false;
                wb8Var2.a.setColor(w02);
            } else if (oi7Var != null) {
                ArrayList arrayList = oi7Var.c;
                if (i2 >= 0 && i2 < arrayList.size()) {
                    this.f[i2].o = ((ni7) arrayList.get(i2)).c;
                    this.f[i2].b((ni7) arrayList.get(i2));
                }
            }
            i2++;
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
