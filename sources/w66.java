// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w66 extends pf0 {
    @Override // pf0
    public final v66 h(pk1 pk1Var) {
        return new v66(pk1Var, true, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d7  */
    @Override // pf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        if (this.i0 == null) {
            return;
        }
        float f8 = this.G0;
        wk1 wk1Var = this.h0;
        float f9 = wk1Var.l;
        float f10 = wk1Var.k;
        float f11 = f8 / (f9 - f10);
        float f12 = pf0.l1;
        float f13 = (f10 * f11) - f12;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i3 >= arrayList.size()) {
                return;
            }
            v66 v66Var = (v66) arrayList.get(i3);
            boolean z2 = v66Var.n;
            float[] fArr = v66Var.k;
            Paint paint = v66Var.c;
            if (z2 || v66Var.o != 0.0f) {
                float[] fArr2 = this.i0.b;
                float f14 = fArr2.length < 2 ? 0.0f : fArr2[1] * f11;
                long[] jArr = v66Var.a.a;
                int i4 = ((int) (f12 / f14)) + 1;
                v66Var.f.reset();
                int max = Math.max(i2, this.G - i4);
                int min = Math.min(this.i0.b.length - 1, this.H + i4);
                boolean z3 = true;
                int i5 = 0;
                while (true) {
                    z = pf0.B1;
                    if (max > min) {
                        break;
                    }
                    boolean z4 = z3;
                    long j = jArr[max];
                    if (j < 0) {
                        f5 = f11;
                        f6 = f13;
                        f7 = f12;
                    } else {
                        f5 = f11;
                        float f15 = (this.i0.b[max] * f5) - f13;
                        float f16 = this.x;
                        float f17 = (j - f16) / (this.w - f16);
                        float strokeWidth = paint.getStrokeWidth() / 2.0f;
                        f6 = f13;
                        f7 = f12;
                        float B = uv6.B((getMeasuredHeight() - this.s) - pf0.o1, strokeWidth, f17, (getMeasuredHeight() - this.s) - strokeWidth);
                        if (!z) {
                            Path path = v66Var.f;
                            float f18 = f15 - (f14 / 2.0f);
                            if (z4) {
                                path.moveTo(f18, B);
                                z3 = false;
                            } else {
                                path.lineTo(f18, B);
                                z3 = z4;
                            }
                            v66Var.f.lineTo((f14 / 2.0f) + f15, B);
                            max++;
                            f11 = f5;
                            f13 = f6;
                            f12 = f7;
                        } else if (i5 == 0) {
                            float f19 = f14 / 2.0f;
                            fArr[i5] = f15 - f19;
                            fArr[i5 + 1] = B;
                            float f20 = f15 + f19;
                            fArr[i5 + 2] = f20;
                            fArr[i5 + 3] = B;
                            int i6 = i5 + 5;
                            fArr[i5 + 4] = f20;
                            i5 += 6;
                            fArr[i6] = B;
                        } else if (max == min) {
                            float f21 = f14 / 2.0f;
                            float f22 = f15 - f21;
                            fArr[i5] = f22;
                            fArr[i5 + 1] = B;
                            fArr[i5 + 2] = f22;
                            fArr[i5 + 3] = B;
                            float f23 = f15 + f21;
                            fArr[i5 + 4] = f23;
                            fArr[i5 + 5] = B;
                            fArr[i5 + 6] = f23;
                            fArr[i5 + 7] = B;
                            int i7 = i5 + 9;
                            fArr[i5 + 8] = f23;
                            i5 += 10;
                            fArr[i7] = (getMeasuredHeight() - this.s) - strokeWidth;
                        } else {
                            float f24 = f14 / 2.0f;
                            float f25 = f15 - f24;
                            fArr[i5] = f25;
                            fArr[i5 + 1] = B;
                            fArr[i5 + 2] = f25;
                            fArr[i5 + 3] = B;
                            float f26 = f15 + f24;
                            fArr[i5 + 4] = f26;
                            fArr[i5 + 5] = B;
                            int i8 = i5 + 7;
                            fArr[i5 + 6] = f26;
                            i5 += 8;
                            fArr[i8] = B;
                        }
                    }
                    z3 = z4;
                    max++;
                    f11 = f5;
                    f13 = f6;
                    f12 = f7;
                }
                f = f11;
                f2 = f13;
                f3 = f12;
                canvas.save();
                byte b = this.z0;
                float f27 = 1.0f;
                if (b == 2) {
                    x6c x6cVar = this.A0;
                    float f28 = x6cVar.f;
                    f4 = f28 > 0.5f ? 0.0f : 1.0f - (f28 * 2.0f);
                    canvas.scale((f28 * 2.0f) + 1.0f, 1.0f, x6cVar.d, x6cVar.e);
                } else if (b == 1) {
                    float f29 = this.A0.f;
                    f4 = f29 < 0.3f ? 0.0f : f29;
                    canvas.save();
                    x6c x6cVar2 = this.A0;
                    float f30 = x6cVar2.f;
                    canvas.scale(f30, f30, x6cVar2.d, x6cVar2.e);
                } else {
                    if (b == 3) {
                        f27 = this.A0.f;
                    }
                    paint.setAlpha((int) (v66Var.o * 255.0f * f27));
                    if (this.H - this.G <= 100) {
                        paint.setStrokeCap(Paint.Cap.SQUARE);
                    } else {
                        paint.setStrokeCap(Paint.Cap.ROUND);
                    }
                    if (z) {
                        canvas.drawPath(v66Var.f, paint);
                        i = 0;
                    } else {
                        i = 0;
                        canvas.drawLines(fArr, 0, i5, paint);
                    }
                    canvas.restore();
                }
                f27 = f4;
                paint.setAlpha((int) (v66Var.o * 255.0f * f27));
                if (this.H - this.G <= 100) {
                }
                if (z) {
                }
                canvas.restore();
            } else {
                f = f11;
                f2 = f13;
                f3 = f12;
                i = i2;
            }
            i3++;
            i2 = i;
            f11 = f;
            f13 = f2;
            f12 = f3;
        }
    }

    @Override // pf0
    public final void n(Canvas canvas) {
        boolean z;
        ArrayList arrayList;
        int i;
        int i2;
        float f;
        ArrayList arrayList2;
        int i3;
        float f2;
        float f3;
        getMeasuredHeight();
        getMeasuredHeight();
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        qk1 qk1Var = this.i0;
        if (qk1Var != null) {
            float[] fArr = qk1Var.b;
            float f4 = fArr.length < 2 ? 1.0f : fArr[1] * this.D0;
            int i4 = 0;
            while (i4 < size) {
                v66 v66Var = (v66) arrayList3.get(i4);
                boolean z2 = v66Var.n;
                Paint paint = v66Var.b;
                float[] fArr2 = v66Var.l;
                float f5 = 0.0f;
                if (z2 || v66Var.o != 0.0f) {
                    v66Var.e.reset();
                    int length = this.i0.b.length;
                    long[] jArr = v66Var.a.a;
                    v66Var.f.reset();
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        z = pf0.B1;
                        if (i5 >= length) {
                            break;
                        }
                        int i7 = i4;
                        long j = jArr[i5];
                        if (j < 0) {
                            arrayList2 = arrayList3;
                            i3 = size;
                            f = f5;
                        } else {
                            f = f5;
                            qk1 qk1Var2 = this.i0;
                            arrayList2 = arrayList3;
                            float f6 = qk1Var2.b[i5] * this.D0;
                            if (pf0.C1) {
                                f3 = this.k0;
                                f2 = this.l0;
                                i3 = size;
                            } else {
                                i3 = size;
                                float f7 = qk1Var2.e;
                                f2 = qk1Var2.f;
                                f3 = f7;
                            }
                            float f8 = (1.0f - ((j - f2) / (f3 - f2))) * this.C0;
                            if (!z) {
                                Path path = v66Var.e;
                                float f9 = f6 - (f4 / 2.0f);
                                if (i5 == 0) {
                                    path.moveTo(f9, f8);
                                } else {
                                    path.lineTo(f9, f8);
                                }
                                v66Var.e.lineTo((f4 / 2.0f) + f6, f8);
                            } else if (i6 == 0) {
                                float f10 = f4 / 2.0f;
                                fArr2[i6] = f6 - f10;
                                fArr2[i6 + 1] = f8;
                                float f11 = f6 + f10;
                                fArr2[i6 + 2] = f11;
                                fArr2[i6 + 3] = f8;
                                int i8 = i6 + 5;
                                fArr2[i6 + 4] = f11;
                                i6 += 6;
                                fArr2[i8] = f8;
                            } else if (i5 == length - 1) {
                                float f12 = f4 / 2.0f;
                                float f13 = f6 - f12;
                                fArr2[i6] = f13;
                                fArr2[i6 + 1] = f8;
                                fArr2[i6 + 2] = f13;
                                fArr2[i6 + 3] = f8;
                                float f14 = f6 + f12;
                                fArr2[i6 + 4] = f14;
                                fArr2[i6 + 5] = f8;
                                fArr2[i6 + 6] = f14;
                                fArr2[i6 + 7] = f8;
                                int i9 = i6 + 9;
                                fArr2[i6 + 8] = f14;
                                i6 += 10;
                                fArr2[i9] = f;
                            } else {
                                float f15 = f4 / 2.0f;
                                float f16 = f6 - f15;
                                fArr2[i6] = f16;
                                fArr2[i6 + 1] = f8;
                                fArr2[i6 + 2] = f16;
                                fArr2[i6 + 3] = f8;
                                float f17 = f6 + f15;
                                fArr2[i6 + 4] = f17;
                                fArr2[i6 + 5] = f8;
                                int i10 = i6 + 7;
                                fArr2[i6 + 6] = f17;
                                i6 += 8;
                                fArr2[i10] = f8;
                            }
                        }
                        i5++;
                        i4 = i7;
                        f5 = f;
                        arrayList3 = arrayList2;
                        size = i3;
                    }
                    arrayList = arrayList3;
                    i = size;
                    i2 = i4;
                    float f18 = f5;
                    v66Var.j = i6;
                    if (v66Var.n || v66Var.o != f18) {
                        paint.setAlpha((int) (v66Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr2, 0, v66Var.j, paint);
                        } else {
                            canvas.drawPath(v66Var.e, paint);
                        }
                    }
                } else {
                    arrayList = arrayList3;
                    i = size;
                    i2 = i4;
                }
                i4 = i2 + 1;
                arrayList3 = arrayList;
                size = i;
            }
        }
    }

    @Override // pf0
    public final void t() {
        this.Q0 = true;
        super.t();
    }
}
