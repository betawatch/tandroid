// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y56 extends gh0 {
    @Override // gh0
    public final x56 h(dl1 dl1Var) {
        return new x56(dl1Var, true, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d7  */
    @Override // gh0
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
        if (this.l0 == null) {
            return;
        }
        float f8 = this.J0;
        kl1 kl1Var = this.k0;
        float f9 = kl1Var.l;
        float f10 = kl1Var.k;
        float f11 = f8 / (f9 - f10);
        float f12 = gh0.o1;
        float f13 = (f10 * f11) - f12;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i3 >= arrayList.size()) {
                return;
            }
            x56 x56Var = (x56) arrayList.get(i3);
            boolean z2 = x56Var.n;
            float[] fArr = x56Var.k;
            Paint paint = x56Var.c;
            if (z2 || x56Var.o != 0.0f) {
                float[] fArr2 = this.l0.b;
                float f14 = fArr2.length < 2 ? 0.0f : fArr2[1] * f11;
                long[] jArr = x56Var.a.a;
                int i4 = ((int) (f12 / f14)) + 1;
                x56Var.f.reset();
                int max = Math.max(i2, this.J - i4);
                int min = Math.min(this.l0.b.length - 1, this.K + i4);
                boolean z3 = true;
                int i5 = 0;
                while (true) {
                    z = gh0.E1;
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
                        float f15 = (this.l0.b[max] * f5) - f13;
                        float f16 = this.x;
                        float f17 = (j - f16) / (this.w - f16);
                        float strokeWidth = paint.getStrokeWidth() / 2.0f;
                        f6 = f13;
                        f7 = f12;
                        float t = s98.t((getMeasuredHeight() - this.s) - gh0.r1, strokeWidth, f17, (getMeasuredHeight() - this.s) - strokeWidth);
                        if (!z) {
                            Path path = x56Var.f;
                            float f18 = f15 - (f14 / 2.0f);
                            if (z4) {
                                path.moveTo(f18, t);
                                z3 = false;
                            } else {
                                path.lineTo(f18, t);
                                z3 = z4;
                            }
                            x56Var.f.lineTo((f14 / 2.0f) + f15, t);
                            max++;
                            f11 = f5;
                            f13 = f6;
                            f12 = f7;
                        } else if (i5 == 0) {
                            float f19 = f14 / 2.0f;
                            fArr[i5] = f15 - f19;
                            fArr[i5 + 1] = t;
                            float f20 = f15 + f19;
                            fArr[i5 + 2] = f20;
                            fArr[i5 + 3] = t;
                            int i6 = i5 + 5;
                            fArr[i5 + 4] = f20;
                            i5 += 6;
                            fArr[i6] = t;
                        } else if (max == min) {
                            float f21 = f14 / 2.0f;
                            float f22 = f15 - f21;
                            fArr[i5] = f22;
                            fArr[i5 + 1] = t;
                            fArr[i5 + 2] = f22;
                            fArr[i5 + 3] = t;
                            float f23 = f15 + f21;
                            fArr[i5 + 4] = f23;
                            fArr[i5 + 5] = t;
                            fArr[i5 + 6] = f23;
                            fArr[i5 + 7] = t;
                            int i7 = i5 + 9;
                            fArr[i5 + 8] = f23;
                            i5 += 10;
                            fArr[i7] = (getMeasuredHeight() - this.s) - strokeWidth;
                        } else {
                            float f24 = f14 / 2.0f;
                            float f25 = f15 - f24;
                            fArr[i5] = f25;
                            fArr[i5 + 1] = t;
                            fArr[i5 + 2] = f25;
                            fArr[i5 + 3] = t;
                            float f26 = f15 + f24;
                            fArr[i5 + 4] = f26;
                            fArr[i5 + 5] = t;
                            int i8 = i5 + 7;
                            fArr[i5 + 6] = f26;
                            i5 += 8;
                            fArr[i8] = t;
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
                byte b = this.C0;
                float f27 = 1.0f;
                if (b == 2) {
                    y9f y9fVar = this.D0;
                    float f28 = y9fVar.f;
                    f4 = f28 > 0.5f ? 0.0f : 1.0f - (f28 * 2.0f);
                    canvas.scale((f28 * 2.0f) + 1.0f, 1.0f, y9fVar.d, y9fVar.e);
                } else if (b == 1) {
                    float f29 = this.D0.f;
                    f4 = f29 < 0.3f ? 0.0f : f29;
                    canvas.save();
                    y9f y9fVar2 = this.D0;
                    float f30 = y9fVar2.f;
                    canvas.scale(f30, f30, y9fVar2.d, y9fVar2.e);
                } else {
                    if (b == 3) {
                        f27 = this.D0.f;
                    }
                    paint.setAlpha((int) (x56Var.o * 255.0f * f27));
                    if (this.K - this.J <= 100) {
                        paint.setStrokeCap(Paint.Cap.SQUARE);
                    } else {
                        paint.setStrokeCap(Paint.Cap.ROUND);
                    }
                    if (z) {
                        canvas.drawPath(x56Var.f, paint);
                        i = 0;
                    } else {
                        i = 0;
                        canvas.drawLines(fArr, 0, i5, paint);
                    }
                    canvas.restore();
                }
                f27 = f4;
                paint.setAlpha((int) (x56Var.o * 255.0f * f27));
                if (this.K - this.J <= 100) {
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

    @Override // gh0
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
        el1 el1Var = this.l0;
        if (el1Var != null) {
            float[] fArr = el1Var.b;
            float f4 = fArr.length < 2 ? 1.0f : fArr[1] * this.G0;
            int i4 = 0;
            while (i4 < size) {
                x56 x56Var = (x56) arrayList3.get(i4);
                boolean z2 = x56Var.n;
                Paint paint = x56Var.b;
                float[] fArr2 = x56Var.l;
                float f5 = 0.0f;
                if (z2 || x56Var.o != 0.0f) {
                    x56Var.e.reset();
                    int length = this.l0.b.length;
                    long[] jArr = x56Var.a.a;
                    x56Var.f.reset();
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        z = gh0.E1;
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
                            el1 el1Var2 = this.l0;
                            arrayList2 = arrayList3;
                            float f6 = el1Var2.b[i5] * this.G0;
                            if (gh0.F1) {
                                f3 = this.n0;
                                f2 = this.o0;
                                i3 = size;
                            } else {
                                i3 = size;
                                float f7 = el1Var2.e;
                                f2 = el1Var2.f;
                                f3 = f7;
                            }
                            float f8 = (1.0f - ((j - f2) / (f3 - f2))) * this.F0;
                            if (!z) {
                                Path path = x56Var.e;
                                float f9 = f6 - (f4 / 2.0f);
                                if (i5 == 0) {
                                    path.moveTo(f9, f8);
                                } else {
                                    path.lineTo(f9, f8);
                                }
                                x56Var.e.lineTo((f4 / 2.0f) + f6, f8);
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
                    x56Var.j = i6;
                    if (x56Var.n || x56Var.o != f18) {
                        paint.setAlpha((int) (x56Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr2, 0, x56Var.j, paint);
                        } else {
                            canvas.drawPath(x56Var.e, paint);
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

    @Override // gh0
    public final void t() {
        this.T0 = true;
        super.t();
    }
}
