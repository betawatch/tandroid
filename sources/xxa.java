// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class xxa extends sg0 {
    public final Matrix E1;
    public final float[] F1;
    Path G1;
    public boolean[] H1;
    public float[] I1;

    public xxa(Context context) {
        super(context, null);
        this.E1 = new Matrix();
        this.F1 = new float[2];
        this.G1 = new Path();
        this.x0 = true;
        this.y0 = true;
        this.e = false;
    }

    @Override // sg0
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public yxa h(ul1 ul1Var) {
        return new yxa(ul1Var);
    }

    public final int M(float f, float f2) {
        RectF rectF = this.I0;
        float centerX = rectF.centerX();
        float centerY = rectF.centerY() + ul.M(16.0f);
        if (f >= centerX) {
            if (f2 <= centerY) {
                return 0;
            }
            if (f2 >= centerY) {
                return 1;
            }
        }
        return (f >= centerX || f2 < centerY) ? 3 : 2;
    }

    @Override // sg0
    public float getMinDistance() {
        return 0.1f;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03ec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0590 A[EDGE_INSN: B:202:0x0590->B:203:0x0590 BREAK  A[LOOP:1: B:29:0x013a->B:201:0x057e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05c2 A[LOOP:5: B:207:0x05c0->B:208:0x05c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0200 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03e5  */
    @Override // sg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k(Canvas canvas) {
        ArrayList arrayList;
        float f;
        float f2;
        float f3;
        int i;
        int min;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int size;
        float f4;
        ArrayList arrayList2;
        float f5;
        float f6;
        int i4;
        float measuredHeight;
        float measuredHeight2;
        byte b;
        ArrayList arrayList3;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float[] fArr;
        int i5;
        int i6;
        char c;
        int i7;
        float f15;
        float[] fArr2;
        double degrees;
        int M;
        int M2;
        float f16;
        boolean z3;
        float f17;
        float f18;
        float f19;
        double degrees2;
        float f20;
        int i8;
        float f21;
        if (this.i0 != null) {
            float f22 = this.G0;
            bm1 bm1Var = this.h0;
            float f23 = bm1Var.l;
            float f24 = bm1Var.k;
            float f25 = f22 / (f23 - f24);
            float f26 = sg0.l1;
            float f27 = (f24 * f25) - f26;
            RectF rectF = this.I0;
            float centerX = rectF.centerX();
            float centerY = rectF.centerY() + ul.M(16.0f);
            int i9 = 0;
            while (true) {
                arrayList = this.d;
                if (i9 >= arrayList.size()) {
                    break;
                }
                ((yxa) arrayList.get(i9)).f.reset();
                ((yxa) arrayList.get(i9)).g.reset();
                i9++;
            }
            canvas.save();
            boolean[] zArr = this.H1;
            if (zArr == null || zArr.length < ((wxa) this.i0).d.size()) {
                this.H1 = new boolean[((wxa) this.i0).d.size()];
                this.I1 = new float[((wxa) this.i0).d.size()];
            }
            byte b2 = this.z0;
            if (b2 == 2) {
                f3 = this.A0.f / 0.6f;
                if (f3 > 1.0f) {
                    f3 = 1.0f;
                }
                this.G1.reset();
                float width = rectF.width() > rectF.height() ? rectF.width() : rectF.height();
                float height = (rectF.width() > rectF.height() ? rectF.height() : rectF.width()) * 0.45f;
                f2 = 0.0f;
                float A = xg4.A(1.0f, this.A0.f, (width - height) / 2.0f, height);
                RectF rectF2 = new RectF();
                f = 1.0f;
                rectF2.set(centerX - A, centerY - A, centerX + A, centerY + A);
                this.G1.addRoundRect(rectF2, A, A, Path.Direction.CW);
                canvas.clipPath(this.G1);
            } else {
                f = 1.0f;
                f2 = 0.0f;
                if (b2 == 3) {
                    i = (int) (this.A0.f * 255.0f);
                    f3 = 0.0f;
                    float[] fArr3 = ((wxa) this.i0).b;
                    int i10 = ((int) (f26 / (fArr3.length >= 2 ? f : fArr3[1] * f25))) + 1;
                    int max = Math.max(0, (this.G - i10) - 1);
                    min = Math.min(((wxa) this.i0).b.length - 1, this.H + i10 + 1);
                    i2 = max;
                    float f28 = f2;
                    float f29 = f28;
                    z = false;
                    while (true) {
                        i3 = sg0.o1;
                        if (i2 <= min) {
                            break;
                        }
                        float f30 = f25;
                        float f31 = f27;
                        float f32 = f3;
                        boolean z4 = z;
                        float f33 = f2;
                        int i11 = 0;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < arrayList.size()) {
                            c96 c96Var = (c96) arrayList.get(i13);
                            int i14 = i13;
                            if (c96Var.n || c96Var.o != f2) {
                                i8 = i;
                                f21 = centerX;
                                long j = c96Var.a.a[i2];
                                if (j > 0) {
                                    f33 = (j * c96Var.o) + f33;
                                    i11++;
                                }
                                i12 = i14;
                            } else {
                                i8 = i;
                                f21 = centerX;
                            }
                            centerX = f21;
                            i13 = i14 + 1;
                            i = i8;
                        }
                        int i15 = i;
                        float f34 = centerX;
                        float f35 = f2;
                        int i16 = 0;
                        while (i16 < arrayList.size()) {
                            c96 c96Var2 = (c96) arrayList.get(i16);
                            float f36 = f35;
                            if (c96Var2.n || c96Var2.o != f2) {
                                long[] jArr = c96Var2.a.a;
                                if (i11 == 1) {
                                    if (jArr[i2] != 0) {
                                        f4 = f34;
                                        f5 = c96Var2.o;
                                        arrayList2 = arrayList;
                                        float[] fArr4 = ((wxa) this.i0).b;
                                        f6 = (fArr4[i2] * f30) - f31;
                                        float measuredWidth = i2 != min ? getMeasuredWidth() : (fArr4[i2 + 1] * f30) - f31;
                                        if (f5 == f2 && i16 == i12) {
                                            z4 = true;
                                        }
                                        i4 = i11;
                                        float measuredHeight3 = f5 * ((getMeasuredHeight() - this.s) - i3);
                                        measuredHeight = ((getMeasuredHeight() - this.s) - measuredHeight3) - f36;
                                        this.I1[i16] = measuredHeight;
                                        measuredHeight2 = getMeasuredHeight() - this.s;
                                        if (i2 != min) {
                                            f28 = f6;
                                        } else if (i2 == max) {
                                            f29 = f6;
                                        }
                                        b = this.z0;
                                        arrayList3 = arrayList2;
                                        float[] fArr5 = this.F1;
                                        Matrix matrix = this.E1;
                                        float f37 = measuredWidth;
                                        if (b == 2 || i16 == i12) {
                                            f7 = f28;
                                            f8 = f4;
                                            f9 = f29;
                                            f10 = f2;
                                            f11 = f6;
                                            f12 = f11;
                                            f13 = measuredHeight;
                                            f14 = measuredHeight2;
                                        } else {
                                            rac racVar = this.A0;
                                            if (f6 < f4) {
                                                f18 = racVar.g[i16];
                                                f19 = racVar.h[i16];
                                            } else {
                                                f18 = racVar.i[i16];
                                                f19 = racVar.j[i16];
                                            }
                                            float f38 = f4 - f18;
                                            float f39 = centerY - f19;
                                            float f40 = (((f6 - f18) * f39) / f38) + f19;
                                            float f41 = f - f32;
                                            float f42 = measuredHeight * f41;
                                            float f43 = f40 * f32;
                                            float f44 = f42 + f43;
                                            float f45 = (measuredHeight2 * f41) + f43;
                                            float f46 = f39 / f38;
                                            if (f46 > f2) {
                                                f7 = f28;
                                                degrees2 = Math.toDegrees(-Math.atan(f46));
                                            } else {
                                                f7 = f28;
                                                degrees2 = Math.toDegrees(Math.atan(Math.abs(f46)));
                                            }
                                            float f47 = ((float) degrees2) - 90.0f;
                                            if (f6 >= f4) {
                                                fArr5[0] = f6;
                                                fArr5[1] = f44;
                                                matrix.reset();
                                                f8 = f4;
                                                matrix.postRotate(this.A0.f * f47, f8, centerY);
                                                matrix.mapPoints(fArr5);
                                                float f48 = fArr5[0];
                                                f13 = fArr5[1];
                                                if (f48 < f8) {
                                                    f48 = f8;
                                                }
                                                fArr5[0] = f6;
                                                fArr5[1] = f45;
                                                matrix.reset();
                                                f10 = f47;
                                                matrix.postRotate(this.A0.f * f10, f8, centerY);
                                                matrix.mapPoints(fArr5);
                                                f14 = fArr5[1];
                                                f11 = f48;
                                                f9 = f29;
                                                f12 = f6 < f4 ? f8 : f6;
                                            } else {
                                                f10 = f47;
                                                f8 = f4;
                                                if (f37 >= f8) {
                                                    float f49 = (f8 * f32) + (f6 * f41);
                                                    f14 = (centerY * f32) + (f44 * f41);
                                                    f13 = f14;
                                                    f11 = f49;
                                                    f9 = f29;
                                                    f12 = f11;
                                                } else {
                                                    fArr5[0] = f6;
                                                    fArr5[1] = f44;
                                                    matrix.reset();
                                                    rac racVar2 = this.A0;
                                                    float f50 = racVar2.f;
                                                    matrix.postRotate((f50 * racVar2.k[i16]) + (f50 * f10), f8, centerY);
                                                    matrix.mapPoints(fArr5);
                                                    float f51 = fArr5[0];
                                                    float f52 = fArr5[1];
                                                    if (f37 >= f8) {
                                                        f20 = f51;
                                                        float f53 = this.A0.f;
                                                        fArr5[0] = (f53 * f8) + ((f - f53) * f6);
                                                    } else {
                                                        f20 = f51;
                                                        fArr5[0] = f6;
                                                    }
                                                    fArr5[1] = f45;
                                                    matrix.reset();
                                                    rac racVar3 = this.A0;
                                                    float f54 = racVar3.f;
                                                    matrix.postRotate((f54 * racVar3.k[i16]) + (f54 * f10), f8, centerY);
                                                    matrix.mapPoints(fArr5);
                                                    f11 = f20;
                                                    f9 = f29;
                                                    f12 = fArr5[0];
                                                    f14 = fArr5[1];
                                                    f13 = f52;
                                                }
                                            }
                                        }
                                        if (i2 != max) {
                                            i5 = max;
                                            float measuredHeight4 = getMeasuredHeight();
                                            i6 = i3;
                                            if (this.z0 != 2 || i16 == i12) {
                                                z3 = false;
                                                f17 = f2;
                                            } else {
                                                fArr5[0] = f2 - f8;
                                                fArr5[1] = measuredHeight4;
                                                matrix.reset();
                                                rac racVar4 = this.A0;
                                                float f55 = racVar4.f;
                                                matrix.postRotate((f55 * racVar4.k[i16]) + (f10 * f55), f8, centerY);
                                                matrix.mapPoints(fArr5);
                                                z3 = false;
                                                float f56 = fArr5[0];
                                                measuredHeight4 = fArr5[1];
                                                f17 = f56;
                                            }
                                            float f57 = measuredHeight4;
                                            fArr = fArr5;
                                            c96Var2.f.moveTo(f17, f57);
                                            this.H1[i16] = z3;
                                        } else {
                                            fArr = fArr5;
                                            i5 = max;
                                            i6 = i3;
                                        }
                                        rac racVar5 = this.A0;
                                        float f58 = racVar5 != null ? f2 : racVar5.f;
                                        if (f5 == f2 || i2 <= 0 || jArr[i2 - 1] != 0 || i2 >= min || jArr[i2 + 1] != 0 || this.z0 == 2) {
                                            if (this.H1[i16]) {
                                                Path path = c96Var2.f;
                                                if (i16 == i12) {
                                                    path.lineTo(f12, (f - f58) * f14);
                                                } else {
                                                    path.lineTo(f12, f14);
                                                }
                                            }
                                            Path path2 = c96Var2.f;
                                            if (i16 != i12) {
                                                path2.lineTo(f11, (f - f58) * f13);
                                            } else {
                                                path2.lineTo(f11, f13);
                                            }
                                            c = 0;
                                            this.H1[i16] = false;
                                        } else {
                                            if (!this.H1[i16]) {
                                                Path path3 = c96Var2.f;
                                                if (i16 == i12) {
                                                    path3.lineTo(f12, (f - f58) * f14);
                                                } else {
                                                    path3.lineTo(f12, f14);
                                                }
                                            }
                                            this.H1[i16] = true;
                                            c = 0;
                                        }
                                        if (i2 == min) {
                                            float measuredWidth2 = getMeasuredWidth();
                                            float measuredHeight5 = getMeasuredHeight();
                                            if (this.z0 != 2 || i16 == i12) {
                                                fArr2 = fArr;
                                                c96Var2.f.lineTo(measuredWidth2, measuredHeight5);
                                            } else {
                                                fArr[c] = measuredWidth2 + f8;
                                                fArr[1] = measuredHeight5;
                                                matrix.reset();
                                                rac racVar6 = this.A0;
                                                matrix.postRotate(racVar6.f * racVar6.k[i16], f8, centerY);
                                                fArr2 = fArr;
                                                matrix.mapPoints(fArr2);
                                                float f59 = fArr2[c];
                                                float f60 = fArr2[1];
                                            }
                                            if (this.z0 == 2 && i16 != i12) {
                                                rac racVar7 = this.A0;
                                                float f61 = (centerY - racVar7.h[i16]) / (f8 - racVar7.g[i16]);
                                                if (f61 > f2) {
                                                    i7 = i12;
                                                    degrees = Math.toDegrees(-Math.atan(f61));
                                                } else {
                                                    i7 = i12;
                                                    degrees = Math.toDegrees(Math.atan(Math.abs(f61)));
                                                }
                                                rac racVar8 = this.A0;
                                                float f62 = racVar8.g[i16];
                                                float f63 = racVar8.h[i16];
                                                fArr2[0] = f62;
                                                fArr2[1] = f63;
                                                matrix.reset();
                                                rac racVar9 = this.A0;
                                                float f64 = racVar9.f;
                                                matrix.postRotate((f64 * racVar9.k[i16]) + ((((float) degrees) - 90.0f) * f64), f8, centerY);
                                                matrix.mapPoints(fArr2);
                                                float f65 = fArr2[0];
                                                float f66 = fArr2[1];
                                                if (Math.abs(f11 - f65) >= 0.001d || ((f66 >= centerY || f13 >= centerY) && (f66 <= centerY || f13 <= centerY))) {
                                                    M = M(f11, f13);
                                                    M2 = M(f65, f66);
                                                } else if (this.A0.k[i16] == -180.0f) {
                                                    M = 0;
                                                    M2 = 0;
                                                } else {
                                                    M = 0;
                                                    M2 = 3;
                                                }
                                                while (M <= M2) {
                                                    if (M == 0) {
                                                        f16 = f2;
                                                        c96Var2.f.lineTo(getMeasuredWidth(), f16);
                                                    } else {
                                                        Path path4 = c96Var2.f;
                                                        if (M == 1) {
                                                            path4.lineTo(getMeasuredWidth(), getMeasuredHeight());
                                                            f16 = 0.0f;
                                                        } else if (M == 2) {
                                                            f16 = 0.0f;
                                                            path4.lineTo(0.0f, getMeasuredHeight());
                                                        } else {
                                                            f16 = 0.0f;
                                                            path4.lineTo(0.0f, 0.0f);
                                                        }
                                                    }
                                                    M++;
                                                    f2 = f16;
                                                }
                                                f15 = f2;
                                                f36 += measuredHeight3;
                                                f29 = f9;
                                            }
                                        }
                                        i7 = i12;
                                        f15 = f2;
                                        f36 += measuredHeight3;
                                        f29 = f9;
                                    }
                                    f4 = f34;
                                    arrayList2 = arrayList;
                                    f5 = f2;
                                    float[] fArr42 = ((wxa) this.i0).b;
                                    f6 = (fArr42[i2] * f30) - f31;
                                    if (i2 != min) {
                                    }
                                    if (f5 == f2) {
                                        z4 = true;
                                    }
                                    i4 = i11;
                                    float measuredHeight32 = f5 * ((getMeasuredHeight() - this.s) - i3);
                                    measuredHeight = ((getMeasuredHeight() - this.s) - measuredHeight32) - f36;
                                    this.I1[i16] = measuredHeight;
                                    measuredHeight2 = getMeasuredHeight() - this.s;
                                    if (i2 != min) {
                                    }
                                    b = this.z0;
                                    arrayList3 = arrayList2;
                                    float[] fArr52 = this.F1;
                                    Matrix matrix2 = this.E1;
                                    float f372 = measuredWidth;
                                    if (b == 2) {
                                    }
                                    f7 = f28;
                                    f8 = f4;
                                    f9 = f29;
                                    f10 = f2;
                                    f11 = f6;
                                    f12 = f11;
                                    f13 = measuredHeight;
                                    f14 = measuredHeight2;
                                    if (i2 != max) {
                                    }
                                    rac racVar52 = this.A0;
                                    if (racVar52 != null) {
                                    }
                                    if (f5 == f2) {
                                    }
                                    if (this.H1[i16]) {
                                    }
                                    Path path22 = c96Var2.f;
                                    if (i16 != i12) {
                                    }
                                    c = 0;
                                    this.H1[i16] = false;
                                    if (i2 == min) {
                                    }
                                    i7 = i12;
                                    f15 = f2;
                                    f36 += measuredHeight32;
                                    f29 = f9;
                                } else {
                                    if (f33 != f2) {
                                        f4 = f34;
                                        arrayList2 = arrayList;
                                        f5 = (jArr[i2] * c96Var2.o) / f33;
                                        float[] fArr422 = ((wxa) this.i0).b;
                                        f6 = (fArr422[i2] * f30) - f31;
                                        if (i2 != min) {
                                        }
                                        if (f5 == f2) {
                                        }
                                        i4 = i11;
                                        float measuredHeight322 = f5 * ((getMeasuredHeight() - this.s) - i3);
                                        measuredHeight = ((getMeasuredHeight() - this.s) - measuredHeight322) - f36;
                                        this.I1[i16] = measuredHeight;
                                        measuredHeight2 = getMeasuredHeight() - this.s;
                                        if (i2 != min) {
                                        }
                                        b = this.z0;
                                        arrayList3 = arrayList2;
                                        float[] fArr522 = this.F1;
                                        Matrix matrix22 = this.E1;
                                        float f3722 = measuredWidth;
                                        if (b == 2) {
                                        }
                                        f7 = f28;
                                        f8 = f4;
                                        f9 = f29;
                                        f10 = f2;
                                        f11 = f6;
                                        f12 = f11;
                                        f13 = measuredHeight;
                                        f14 = measuredHeight2;
                                        if (i2 != max) {
                                        }
                                        rac racVar522 = this.A0;
                                        if (racVar522 != null) {
                                        }
                                        if (f5 == f2) {
                                        }
                                        if (this.H1[i16]) {
                                        }
                                        Path path222 = c96Var2.f;
                                        if (i16 != i12) {
                                        }
                                        c = 0;
                                        this.H1[i16] = false;
                                        if (i2 == min) {
                                        }
                                        i7 = i12;
                                        f15 = f2;
                                        f36 += measuredHeight322;
                                        f29 = f9;
                                    }
                                    f4 = f34;
                                    arrayList2 = arrayList;
                                    f5 = f2;
                                    float[] fArr4222 = ((wxa) this.i0).b;
                                    f6 = (fArr4222[i2] * f30) - f31;
                                    if (i2 != min) {
                                    }
                                    if (f5 == f2) {
                                    }
                                    i4 = i11;
                                    float measuredHeight3222 = f5 * ((getMeasuredHeight() - this.s) - i3);
                                    measuredHeight = ((getMeasuredHeight() - this.s) - measuredHeight3222) - f36;
                                    this.I1[i16] = measuredHeight;
                                    measuredHeight2 = getMeasuredHeight() - this.s;
                                    if (i2 != min) {
                                    }
                                    b = this.z0;
                                    arrayList3 = arrayList2;
                                    float[] fArr5222 = this.F1;
                                    Matrix matrix222 = this.E1;
                                    float f37222 = measuredWidth;
                                    if (b == 2) {
                                    }
                                    f7 = f28;
                                    f8 = f4;
                                    f9 = f29;
                                    f10 = f2;
                                    f11 = f6;
                                    f12 = f11;
                                    f13 = measuredHeight;
                                    f14 = measuredHeight2;
                                    if (i2 != max) {
                                    }
                                    rac racVar5222 = this.A0;
                                    if (racVar5222 != null) {
                                    }
                                    if (f5 == f2) {
                                    }
                                    if (this.H1[i16]) {
                                    }
                                    Path path2222 = c96Var2.f;
                                    if (i16 != i12) {
                                    }
                                    c = 0;
                                    this.H1[i16] = false;
                                    if (i2 == min) {
                                    }
                                    i7 = i12;
                                    f15 = f2;
                                    f36 += measuredHeight3222;
                                    f29 = f9;
                                }
                            } else {
                                i4 = i11;
                                i7 = i12;
                                i5 = max;
                                arrayList3 = arrayList;
                                f7 = f28;
                                i6 = i3;
                                f8 = f34;
                                f15 = f2;
                            }
                            i16++;
                            i12 = i7;
                            f2 = f15;
                            f34 = f8;
                            f35 = f36;
                            max = i5;
                            i11 = i4;
                            i3 = i6;
                            arrayList = arrayList3;
                            f28 = f7;
                        }
                        float f67 = f34;
                        i2++;
                        f25 = f30;
                        f27 = f31;
                        f3 = f32;
                        z = z4;
                        i = i15;
                        centerX = f67;
                    }
                    int i17 = i;
                    ArrayList arrayList4 = arrayList;
                    z2 = z;
                    canvas.save();
                    canvas.clipRect(f29, i3, f28, getMeasuredHeight() - this.s);
                    if (z2) {
                        canvas.drawColor(svb.x0(null, svb.gk, false));
                    }
                    for (size = arrayList4.size() - 1; size >= 0; size--) {
                        c96 c96Var3 = (c96) arrayList4.get(size);
                        Paint paint = c96Var3.c;
                        paint.setAlpha(i17);
                        canvas.drawPath(c96Var3.f, paint);
                        paint.setAlpha(yt7.d4);
                    }
                    canvas.restore();
                    canvas.restore();
                }
                f3 = 0.0f;
            }
            i = yt7.d4;
            float[] fArr32 = ((wxa) this.i0).b;
            int i102 = ((int) (f26 / (fArr32.length >= 2 ? f : fArr32[1] * f25))) + 1;
            int max2 = Math.max(0, (this.G - i102) - 1);
            min = Math.min(((wxa) this.i0).b.length - 1, this.H + i102 + 1);
            i2 = max2;
            float f282 = f2;
            float f292 = f282;
            z = false;
            while (true) {
                i3 = sg0.o1;
                if (i2 <= min) {
                }
                float f672 = f34;
                i2++;
                f25 = f30;
                f27 = f31;
                f3 = f32;
                z = z4;
                i = i15;
                centerX = f672;
            }
            int i172 = i;
            ArrayList arrayList42 = arrayList;
            z2 = z;
            canvas.save();
            canvas.clipRect(f292, i3, f282, getMeasuredHeight() - this.s);
            if (z2) {
            }
            while (size >= 0) {
            }
            canvas.restore();
            canvas.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010d  */
    @Override // sg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n(Canvas canvas) {
        boolean z;
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        vl1 vl1Var;
        if (this.i0 != null) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((yxa) arrayList.get(i2)).g.reset();
            }
            vl1 vl1Var2 = this.i0;
            int i3 = ((wxa) vl1Var2).n;
            boolean[] zArr = this.H1;
            if (zArr == null || zArr.length < ((wxa) vl1Var2).d.size()) {
                this.H1 = new boolean[((wxa) this.i0).d.size()];
            }
            int i4 = 0;
            boolean z2 = false;
            while (true) {
                boolean z3 = true;
                if (i4 >= i3) {
                    break;
                }
                float f5 = 0.0f;
                float f6 = 0.0f;
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    c96 c96Var = (c96) arrayList.get(i7);
                    if (c96Var.n || c96Var.o != 0.0f) {
                        if (((wxa) this.i0).m[i7][i4] > 0) {
                            f6 += ((wxa) r12).m[i7][i4] * c96Var.o;
                            i5++;
                        }
                        i6 = i7;
                    }
                }
                int i8 = i3 - 1;
                float f7 = (i4 / i8) * this.D0;
                float f8 = 0.0f;
                int i9 = 0;
                while (i9 < arrayList.size()) {
                    c96 c96Var2 = (c96) arrayList.get(i9);
                    float f9 = f5;
                    if (!c96Var2.n && c96Var2.o == f9) {
                        i = i3;
                        z = z3;
                        f3 = f6;
                        f4 = f9;
                    } else if (i5 == z3) {
                        if (((wxa) this.i0).m[i9][i4] != 0) {
                            f = c96Var2.o;
                            z = z3;
                            if (f == f9 && i9 == i6) {
                                z2 = z;
                            }
                            int i10 = this.C0;
                            i = i3;
                            float f10 = f * i10;
                            float f11 = (i10 - f10) - f8;
                            boolean z4 = z2;
                            if (i4 != 0) {
                                f2 = f10;
                                f3 = f6;
                                f4 = f9;
                                c96Var2.g.moveTo(f4, i10);
                                this.H1[i9] = false;
                            } else {
                                f2 = f10;
                                f3 = f6;
                                f4 = f9;
                            }
                            vl1Var = this.i0;
                            if (((wxa) vl1Var).m[i9][i4] == 0 || i4 <= 0 || ((wxa) vl1Var).m[i9][i4 - 1] != 0 || i4 >= i8 || ((wxa) vl1Var).m[i9][i4 + 1] != 0) {
                                if (this.H1[i9]) {
                                    c96Var2.g.lineTo(f7, i10);
                                }
                                c96Var2.g.lineTo(f7, f11);
                                this.H1[i9] = false;
                            } else {
                                if (!this.H1[i9]) {
                                    c96Var2.g.lineTo(f7, i10);
                                }
                                this.H1[i9] = z;
                            }
                            if (i4 == i8) {
                                c96Var2.g.lineTo(this.D0, i10);
                            }
                            f8 += f2;
                            z2 = z4;
                        }
                        z = z3;
                        f = f9;
                        if (f == f9) {
                            z2 = z;
                        }
                        int i102 = this.C0;
                        i = i3;
                        float f102 = f * i102;
                        float f112 = (i102 - f102) - f8;
                        boolean z42 = z2;
                        if (i4 != 0) {
                        }
                        vl1Var = this.i0;
                        if (((wxa) vl1Var).m[i9][i4] == 0) {
                        }
                        if (this.H1[i9]) {
                        }
                        c96Var2.g.lineTo(f7, f112);
                        this.H1[i9] = false;
                        if (i4 == i8) {
                        }
                        f8 += f2;
                        z2 = z42;
                    } else {
                        if (f6 != f9) {
                            z = z3;
                            f = (((wxa) this.i0).m[i9][i4] * c96Var2.o) / f6;
                            if (f == f9) {
                            }
                            int i1022 = this.C0;
                            i = i3;
                            float f1022 = f * i1022;
                            float f1122 = (i1022 - f1022) - f8;
                            boolean z422 = z2;
                            if (i4 != 0) {
                            }
                            vl1Var = this.i0;
                            if (((wxa) vl1Var).m[i9][i4] == 0) {
                            }
                            if (this.H1[i9]) {
                            }
                            c96Var2.g.lineTo(f7, f1122);
                            this.H1[i9] = false;
                            if (i4 == i8) {
                            }
                            f8 += f2;
                            z2 = z422;
                        }
                        z = z3;
                        f = f9;
                        if (f == f9) {
                        }
                        int i10222 = this.C0;
                        i = i3;
                        float f10222 = f * i10222;
                        float f11222 = (i10222 - f10222) - f8;
                        boolean z4222 = z2;
                        if (i4 != 0) {
                        }
                        vl1Var = this.i0;
                        if (((wxa) vl1Var).m[i9][i4] == 0) {
                        }
                        if (this.H1[i9]) {
                        }
                        c96Var2.g.lineTo(f7, f11222);
                        this.H1[i9] = false;
                        if (i4 == i8) {
                        }
                        f8 += f2;
                        z2 = z4222;
                    }
                    i9++;
                    f5 = f4;
                    z3 = z;
                    i3 = i;
                    f6 = f3;
                }
                i4++;
            }
            if (z2) {
                canvas.drawColor(svb.x0(null, svb.gk, false));
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                c96 c96Var3 = (c96) arrayList.get(size2);
                canvas.drawPath(c96Var3.g, c96Var3.c);
            }
        }
    }

    @Override // sg0, android.view.View
    public void onDraw(Canvas canvas) {
        F();
        k(canvas);
        i(canvas);
        ArrayList arrayList = this.b;
        this.n0 = arrayList.size();
        int i = 0;
        while (true) {
            this.o0 = i;
            int i2 = this.o0;
            if (i2 >= this.n0) {
                j(canvas);
                m(canvas);
                o(canvas);
                super.onDraw(canvas);
                return;
            }
            l(canvas, (yl1) arrayList.get(i2));
            p(canvas, (yl1) arrayList.get(this.o0));
            i = this.o0 + 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013c  */
    @Override // sg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(rac racVar) {
        ArrayList arrayList;
        int i;
        float f;
        vl1 vl1Var = this.i0;
        if (vl1Var != null) {
            float f2 = this.G0;
            bm1 bm1Var = this.h0;
            float f3 = bm1Var.l;
            float f4 = bm1Var.k;
            float f5 = f2 / (f3 - f4);
            float f6 = sg0.l1;
            float f7 = (f4 * f5) - f6;
            int i2 = 2;
            int i3 = 1;
            int i4 = ((int) (f6 / (((wxa) vl1Var).b.length < 2 ? 1.0f : ((wxa) vl1Var).b[1] * f5))) + 1;
            int i5 = 0;
            int max = Math.max(0, (this.G - i4) - 1);
            int min = Math.min(((wxa) this.i0).b.length - 1, this.H + i4 + 1);
            this.A0.g = new float[((wxa) this.i0).d.size()];
            this.A0.h = new float[((wxa) this.i0).d.size()];
            this.A0.i = new float[((wxa) this.i0).d.size()];
            this.A0.j = new float[((wxa) this.i0).d.size()];
            this.A0.k = new float[((wxa) this.i0).d.size()];
            int i6 = 0;
            while (i6 < i2) {
                int i7 = i6 == i3 ? min : max;
                int i8 = i5;
                int i9 = i8;
                float f8 = 0.0f;
                while (true) {
                    arrayList = this.d;
                    if (i8 >= arrayList.size()) {
                        break;
                    }
                    c96 c96Var = (c96) arrayList.get(i8);
                    if (c96Var.n || c96Var.o != 0.0f) {
                        long j = c96Var.a.a[i7];
                        if (j > 0) {
                            f8 += j * c96Var.o;
                            i9++;
                        }
                    }
                    i8++;
                }
                int i10 = 0;
                int i11 = 0;
                while (i10 < arrayList.size()) {
                    c96 c96Var2 = (c96) arrayList.get(i10);
                    if (c96Var2.n || c96Var2.o != 0.0f) {
                        long[] jArr = c96Var2.a.a;
                        if (i9 == i3) {
                            if (jArr[i7] != 0) {
                                f = c96Var2.o;
                                i = i6;
                                float f9 = (((wxa) this.i0).b[i7] * f5) - f7;
                                float measuredHeight = f * ((getMeasuredHeight() - this.s) - sg0.o1);
                                float f10 = i11;
                                float measuredHeight2 = ((getMeasuredHeight() - this.s) - measuredHeight) - f10;
                                i11 = (int) (f10 + measuredHeight);
                                rac racVar2 = this.A0;
                                if (i != 0) {
                                    racVar2.g[i10] = f9;
                                    racVar2.h[i10] = measuredHeight2;
                                } else {
                                    racVar2.i[i10] = f9;
                                    racVar2.j[i10] = measuredHeight2;
                                }
                            }
                            i = i6;
                            f = 0.0f;
                            float f92 = (((wxa) this.i0).b[i7] * f5) - f7;
                            float measuredHeight3 = f * ((getMeasuredHeight() - this.s) - sg0.o1);
                            float f102 = i11;
                            float measuredHeight22 = ((getMeasuredHeight() - this.s) - measuredHeight3) - f102;
                            i11 = (int) (f102 + measuredHeight3);
                            rac racVar22 = this.A0;
                            if (i != 0) {
                            }
                        } else {
                            if (f8 != 0.0f) {
                                i = i6;
                                f = (jArr[i7] * c96Var2.o) / f8;
                                float f922 = (((wxa) this.i0).b[i7] * f5) - f7;
                                float measuredHeight32 = f * ((getMeasuredHeight() - this.s) - sg0.o1);
                                float f1022 = i11;
                                float measuredHeight222 = ((getMeasuredHeight() - this.s) - measuredHeight32) - f1022;
                                i11 = (int) (f1022 + measuredHeight32);
                                rac racVar222 = this.A0;
                                if (i != 0) {
                                }
                            }
                            i = i6;
                            f = 0.0f;
                            float f9222 = (((wxa) this.i0).b[i7] * f5) - f7;
                            float measuredHeight322 = f * ((getMeasuredHeight() - this.s) - sg0.o1);
                            float f10222 = i11;
                            float measuredHeight2222 = ((getMeasuredHeight() - this.s) - measuredHeight322) - f10222;
                            i11 = (int) (f10222 + measuredHeight322);
                            rac racVar2222 = this.A0;
                            if (i != 0) {
                            }
                        }
                    } else {
                        i = i6;
                    }
                    i10++;
                    i6 = i;
                    i3 = 1;
                }
                i6++;
                i5 = 0;
                i2 = 2;
                i3 = 1;
            }
        }
    }

    @Override // sg0
    public final long r(int i, int i2) {
        return 100L;
    }
}
