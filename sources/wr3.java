// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wr3 extends ng0 {
    @Override // ng0
    public final void K() {
        if (ng0.C1) {
            ArrayList arrayList = this.d;
            int i = 0;
            if (((x86) arrayList.get(0)).n) {
                super.K();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x86 x86Var = (x86) obj;
                if (x86Var.n) {
                    long j2 = x86Var.a.e;
                    if (j2 > j) {
                        j = j2;
                    }
                }
            }
            if (arrayList.size() > 1) {
                j = (long) (j * ((vr3) this.i0).l[1]);
            }
            if (j > 0) {
                float f = j;
                if (f != this.m0) {
                    this.m0 = f;
                    Animator animator = this.e0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator e = ng0.e(this.k0, this.m0, new af0(this, (byte) 5));
                    this.e0 = e;
                    e.start();
                }
            }
        }
    }

    @Override // ng0
    public final sl1 f(long j, int i, long j2) {
        float[] fArr = ((vr3) this.i0).l;
        float f = 1.0f;
        if (fArr.length >= 2) {
            f = fArr[fArr[0] == 1.0f ? (char) 1 : (char) 0];
        }
        return new sl1(j, j2, this.Q0, f, i, this.O, this.P);
    }

    @Override // ng0
    public final x86 h(ol1 ol1Var) {
        return new x86(ol1Var, false, this.X0);
    }

    @Override // ng0
    public final void n(Canvas canvas) {
        boolean z;
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        ArrayList arrayList2;
        int i4;
        float f;
        int measuredHeight = getMeasuredHeight();
        int i5 = ng0.r1;
        int i6 = measuredHeight - i5;
        int measuredHeight2 = (getMeasuredHeight() - this.C0) - i5;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.i0 != null) {
            int i7 = 0;
            while (i7 < size) {
                x86 x86Var = (x86) arrayList3.get(i7);
                boolean z2 = x86Var.n;
                float[] fArr = x86Var.l;
                Paint paint = x86Var.b;
                float f2 = 0.0f;
                if (z2 || x86Var.o != 0.0f) {
                    x86Var.e.reset();
                    int length = ((vr3) this.i0).b.length;
                    long[] jArr = x86Var.a.a;
                    x86Var.f.reset();
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        z = ng0.B1;
                        if (i8 >= length) {
                            break;
                        }
                        float f3 = f2;
                        long[] jArr2 = jArr;
                        long j = jArr2[i8];
                        if (j < 0) {
                            i3 = i6;
                            arrayList2 = arrayList3;
                            i4 = measuredHeight2;
                        } else {
                            vr3 vr3Var = (vr3) this.i0;
                            i3 = i6;
                            float f4 = this.D0 * vr3Var.b[i8];
                            if (ng0.C1) {
                                arrayList2 = arrayList3;
                                f = this.k0;
                                i4 = measuredHeight2;
                            } else {
                                arrayList2 = arrayList3;
                                i4 = measuredHeight2;
                                f = vr3Var.e;
                            }
                            float f5 = (1.0f - ((j * vr3Var.l[i7]) / f)) * (i3 - i4);
                            if (z) {
                                int i10 = i9 + 1;
                                if (i9 == 0) {
                                    fArr[i9] = f4;
                                    i9 += 2;
                                    fArr[i10] = f5;
                                } else {
                                    fArr[i9] = f4;
                                    fArr[i10] = f5;
                                    int i11 = i9 + 3;
                                    fArr[i9 + 2] = f4;
                                    i9 += 4;
                                    fArr[i11] = f5;
                                }
                            } else {
                                Path path = x86Var.e;
                                if (i8 == 0) {
                                    path.moveTo(f4, f5);
                                } else {
                                    path.lineTo(f4, f5);
                                }
                            }
                        }
                        i8++;
                        f2 = f3;
                        jArr = jArr2;
                        i6 = i3;
                        arrayList3 = arrayList2;
                        measuredHeight2 = i4;
                    }
                    i = i6;
                    arrayList = arrayList3;
                    i2 = measuredHeight2;
                    float f6 = f2;
                    x86Var.j = i9;
                    if (x86Var.n || x86Var.o != f6) {
                        paint.setAlpha((int) (x86Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, x86Var.j, paint);
                        } else {
                            canvas.drawPath(x86Var.e, paint);
                        }
                    }
                } else {
                    i = i6;
                    arrayList = arrayList3;
                    i2 = measuredHeight2;
                }
                i7++;
                i6 = i;
                arrayList3 = arrayList;
                measuredHeight2 = i2;
            }
        }
    }

    @Override // ng0
    public final void o(Canvas canvas) {
        int i = this.t0;
        if (i < 0 || !this.v0) {
            return;
        }
        int i2 = (int) (this.r * this.w0);
        float f = this.G0;
        vl1 vl1Var = this.h0;
        float f2 = vl1Var.l;
        float f3 = vl1Var.k;
        float f4 = f / (f2 - f3);
        float f5 = (((vr3) this.i0).b[i] * f4) - ((f3 * f4) - ng0.l1);
        Paint paint = this.N;
        paint.setAlpha(i2);
        canvas.drawLine(f5, 0.0f, f5, this.I0.bottom, paint);
        ArrayList arrayList = this.d;
        this.n0 = arrayList.size();
        int i3 = 0;
        while (true) {
            this.o0 = i3;
            int i4 = this.o0;
            if (i4 >= this.n0) {
                return;
            }
            x86 x86Var = (x86) arrayList.get(i4);
            boolean z = x86Var.n;
            Paint paint2 = x86Var.d;
            if (z || x86Var.o != 0.0f) {
                float f6 = x86Var.a.a[this.t0] * ((vr3) this.i0).l[this.o0];
                float f7 = this.x;
                float measuredHeight = (getMeasuredHeight() - this.s) - (((f6 - f7) / (this.w - f7)) * ((getMeasuredHeight() - this.s) - ng0.o1));
                paint2.setAlpha((int) (x86Var.o * 255.0f * this.w0));
                int i5 = (int) (x86Var.o * 255.0f * this.w0);
                Paint paint3 = this.T;
                paint3.setAlpha(i5);
                canvas.drawPoint(f5, measuredHeight, paint2);
                canvas.drawPoint(f5, measuredHeight, paint3);
            }
            i3 = this.o0 + 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(Canvas canvas, sl1 sl1Var) {
        float f;
        byte b;
        int i;
        int i2;
        TextPaint textPaint;
        int i3;
        int i4;
        sl1 sl1Var2 = sl1Var;
        long[] jArr = sl1Var2.a;
        CharSequence[] charSequenceArr = sl1Var2.c;
        int length = jArr.length;
        int i5 = 0;
        float f2 = 1.0f;
        int i6 = ((vr3) this.i0).l[0] == 1.0f ? 1 : 0;
        int i7 = (i6 + 1) % 2;
        if (length > 2) {
            float f3 = (jArr[1] - jArr[0]) / (this.w - this.x);
            if (f3 < 0.1d) {
                f = f3 / 0.1f;
                b = this.z0;
                if (b != 2) {
                    f2 = 1.0f - this.A0.f;
                } else if (b == 1) {
                    f2 = this.A0.f;
                } else if (b == 3) {
                    f2 = this.A0.f;
                }
                float f4 = f2;
                this.M.setAlpha((int) (sl1Var2.f * 0.1f * f4));
                int measuredHeight = getMeasuredHeight() - this.s;
                int i8 = ng0.o1;
                int i9 = measuredHeight - i8;
                TextPaint textPaint2 = this.O;
                int textSize = (int) (i8 - textPaint2.getTextSize());
                while (i5 < length) {
                    float measuredHeight2 = getMeasuredHeight() - this.s;
                    int i10 = i7;
                    float f5 = sl1Var2.a[i5];
                    float f6 = this.x;
                    int i11 = (int) (measuredHeight2 - (((f5 - f6) / (this.w - f6)) * i9));
                    CharSequence[] charSequenceArr2 = sl1Var2.b;
                    ArrayList arrayList = this.d;
                    if (charSequenceArr2 == null || arrayList.size() <= 0) {
                        i = i9;
                        i2 = textSize;
                        textPaint = textPaint2;
                        i3 = i10;
                    } else {
                        if (charSequenceArr == null || arrayList.size() < 2) {
                            i4 = i10;
                            textPaint2.setColor(lvb.v0(lvb.Pj, this.X0));
                            textPaint2.setAlpha((int) wub.C(sl1Var2.f, this.f, f4, f));
                        } else {
                            i4 = i10;
                            textPaint2.setColor(((x86) arrayList.get(i4)).m);
                            textPaint2.setAlpha((int) wub.C(sl1Var2.f, ((x86) arrayList.get(i4)).o, f4, f));
                        }
                        i3 = i4;
                        i2 = textSize;
                        i = i9;
                        sl1Var2.a(canvas, 0, i5, ng0.l1, i11 - textSize, textPaint2);
                        textPaint = textPaint2;
                    }
                    if (charSequenceArr != null && arrayList.size() > 1) {
                        int i12 = ((x86) arrayList.get(i6)).m;
                        TextPaint textPaint3 = this.P;
                        textPaint3.setColor(i12);
                        textPaint3.setAlpha((int) wub.C(sl1Var2.f, ((x86) arrayList.get(i6)).o, f4, f));
                        sl1Var2.a(canvas, 1, i5, getMeasuredWidth() - ng0.l1, i11 - i2, textPaint3);
                    }
                    i5++;
                    sl1Var2 = sl1Var;
                    i9 = i;
                    i7 = i3;
                    textSize = i2;
                    textPaint2 = textPaint;
                }
            }
        }
        f = 1.0f;
        b = this.z0;
        if (b != 2) {
        }
        float f42 = f2;
        this.M.setAlpha((int) (sl1Var2.f * 0.1f * f42));
        int measuredHeight3 = getMeasuredHeight() - this.s;
        int i82 = ng0.o1;
        int i92 = measuredHeight3 - i82;
        TextPaint textPaint22 = this.O;
        int textSize2 = (int) (i82 - textPaint22.getTextSize());
        while (i5 < length) {
        }
    }

    @Override // ng0
    public final long r(int i, int i2) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        int size = arrayList.size();
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long u = ((x86) arrayList.get(i3)).n ? (long) (((ol1) ((vr3) this.i0).d.get(i3)).b.u(i, i2) * ((vr3) this.i0).l[i3]) : 0L;
            if (u > j) {
                j = u;
            }
        }
        return j;
    }

    @Override // ng0
    public final long s(int i, int i2) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            long w = ((x86) arrayList.get(i3)).n ? (int) (((ol1) ((vr3) this.i0).d.get(i3)).b.w(i, i2) * ((vr3) this.i0).l[i3]) : 2147483647L;
            if (w < j) {
                j = w;
            }
        }
        return j;
    }

    @Override // ng0
    public final void t() {
        this.Q0 = true;
        super.t();
    }
}
