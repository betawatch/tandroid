// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xx9 {
    public final int a;
    public final int b;
    public final int c;
    public final mh0[] d;
    public final long e;
    public final float f;
    public float g;
    public final float[] h = new float[1];

    /* JADX WARN: Removed duplicated region for block: B:48:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xx9(int i, int i2, int i3, ArrayList arrayList) {
        float f;
        float f2;
        float f3;
        float f4;
        char c;
        int i4;
        int i5;
        float f5;
        long j;
        long j2;
        long j3;
        int i6;
        float min;
        float[] fArr;
        mh0[] mh0VarArr = new mh0[7];
        this.d = mh0VarArr;
        this.a = i;
        this.b = i2;
        this.c = i3 > 0 ? i3 : 30;
        float[] fArr2 = new float[4];
        fArr2[0] = 1.0f;
        if (i <= 0 || i2 <= 0) {
            f = 1.0f;
            f2 = 1.0f;
            f3 = 0.0f;
            f4 = 0.0f;
        } else {
            float min2 = Math.min(i, i2);
            float f6 = i;
            f4 = ((f6 - min2) / 2.0f) / f6;
            float f7 = i2;
            f3 = ((f7 - min2) / 2.0f) / f7;
            f = 1.0f - f4;
            f2 = 1.0f - f3;
        }
        mh0VarArr[0] = new mh0(false, fArr2);
        int i7 = 2;
        int i8 = 3;
        mh0VarArr[1] = new mh0(false, new float[]{f4, f3, f, f2});
        mh0VarArr[2] = new mh0(false, new float[4]);
        mh0VarArr[3] = new mh0(false, new float[1]);
        mh0VarArr[4] = new mh0(true, new float[1]);
        char c2 = 5;
        mh0VarArr[5] = new mh0(false, new float[1]);
        char c3 = 6;
        mh0VarArr[6] = new mh0(false, new float[]{lwh.b(0.44f, 0), lwh.c(0.44f, 0)});
        k1d[] k1dVarArr = new k1d[arrayList.size()];
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            c = c3;
            if (i10 >= size) {
                break;
            }
            Object obj = arrayList.get(i10);
            i10++;
            k1d k1dVar = (k1d) obj;
            int i11 = i8;
            if (k1dVar != null && k1dVar.data != null) {
                k1dVarArr[i9] = k1dVar;
                i9++;
            }
            c3 = c;
            i8 = i11;
        }
        int i12 = i8;
        Arrays.sort(k1dVarArr, 0, i9, new yk7((byte) 25));
        float[] fArr3 = new float[4];
        int i13 = 0;
        float f8 = 1.0f;
        long j4 = 0;
        int i14 = 0;
        long j5 = 0;
        while (i14 < i9) {
            k1d k1dVar2 = k1dVarArr[i14];
            char c4 = c2;
            int i15 = i13;
            long j6 = j4;
            long min3 = (Math.min(Math.max(j4, k1dVar2.pts), 9223372036854775L) * 1000) / this.c;
            long j7 = k1dVar2.instant ? j6 : 300L;
            l1d l1dVar = k1dVar2.data;
            float[] fArr4 = this.h;
            mh0[] mh0VarArr2 = this.d;
            float f9 = f8;
            int i16 = i7;
            if (l1dVar instanceof q1d) {
                q1d q1dVar = (q1d) l1dVar;
                if (h(q1dVar.primary, fArr3)) {
                    g(fArr3);
                    mh0VarArr2[1].a(min3, j7, fArr3);
                    i4 = i16;
                    i5 = i9;
                    f5 = f9;
                    long j8 = j7;
                    mh0VarArr2[i12].e(min3, fArr4);
                    int i17 = fArr4[i15] > 0.0f ? 1 : i15;
                    if (h(q1dVar.secondary, fArr3)) {
                        g(fArr3);
                        fArr = fArr3;
                        min3 = min3;
                        mh0VarArr2[i4].a(min3, i17 != 0 ? j8 : j6, fArr);
                        fArr[i15] = f5;
                    } else {
                        fArr = fArr3;
                        min3 = min3;
                        fArr[i15] = 0.0f;
                    }
                    mh0VarArr2[i12].a(min3, j8, fArr);
                    j3 = j8;
                    fArr3 = fArr;
                    i16 = i4;
                    j5 = Math.max(j5, min3 + (j3 > j6 ? Math.max(j3, 460L) : j6));
                } else {
                    i5 = i9;
                    f5 = f9;
                    j2 = j5;
                    j5 = j2;
                }
            } else {
                float[] fArr5 = fArr3;
                i4 = i16;
                i5 = i9;
                f5 = f9;
                long j9 = j7;
                if (l1dVar instanceof m1d) {
                    m1d m1dVar = (m1d) l1dVar;
                    fArr5[i15] = m1dVar.swapped ? f5 : 0.0f;
                    mh0VarArr2[4].a(min3, j9 > j6 ? 460L : j6, fArr5);
                    fArr5[i15] = m1dVar.pip ? f5 : 0.0f;
                    j = j9;
                    mh0VarArr2[c4].a(min3, j, fArr5);
                    fArr3 = fArr5;
                } else {
                    fArr3 = fArr5;
                    j = j9;
                    if (l1dVar instanceof p1d) {
                        j1d j1dVar = ((p1d) l1dVar).shape;
                        int i18 = j1dVar == j1d.a ? i15 : j1dVar == j1d.b ? 1 : j1dVar == j1d.c ? i4 : j1dVar == j1d.d ? i12 : -1;
                        if (i18 >= 0) {
                            float[] fArr6 = new float[4];
                            fArr6[i18] = f5;
                            mh0VarArr2[i15].a(min3, j, fArr6);
                        }
                    } else {
                        if (l1dVar instanceof o1d) {
                            o1d o1dVar = (o1d) l1dVar;
                            mh0VarArr2[4].d(fArr4);
                            if (fArr4[i15] > 0.5f) {
                                mh0VarArr2[i12].d(fArr4);
                                if (fArr4[i15] > 0.0f) {
                                    i6 = i4;
                                    mh0VarArr2[i6].d(fArr3);
                                    min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                                    if (min > 0.0f) {
                                        float f10 = (o1dVar.x / 10.0f) / min;
                                        float f11 = (o1dVar.y / 10.0f) / min;
                                        float[] fArr7 = new float[i4];
                                        fArr7[i15] = f10;
                                        fArr7[1] = f11;
                                        mh0VarArr2[c].a(min3, j, fArr7);
                                        j3 = j;
                                        i16 = 2;
                                    }
                                }
                            }
                            i6 = 1;
                            mh0VarArr2[i6].d(fArr3);
                            min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                            if (min > 0.0f) {
                            }
                        } else if (l1dVar instanceof n1d) {
                            n1d n1dVar = (n1d) l1dVar;
                            mh0 mh0Var = mh0VarArr2[c];
                            boolean z = n1dVar.left;
                            boolean z2 = n1dVar.bottom;
                            int i19 = z ? z2 ? 2 : i12 : z2 ? 1 : i15;
                            float b = lwh.b(0.44f, i19);
                            float c5 = lwh.c(0.44f, i19);
                            i16 = 2;
                            float[] fArr8 = new float[2];
                            fArr8[i15] = b;
                            fArr8[1] = c5;
                            mh0Var.a(min3, j, fArr8);
                            j3 = j;
                        } else {
                            j2 = j5;
                            i16 = 2;
                            j5 = j2;
                        }
                        j5 = Math.max(j5, min3 + (j3 > j6 ? Math.max(j3, 460L) : j6));
                    }
                    j2 = j5;
                    i16 = i4;
                    j5 = j2;
                }
                j3 = j;
                i16 = i4;
                j5 = Math.max(j5, min3 + (j3 > j6 ? Math.max(j3, 460L) : j6));
            }
            i14++;
            i13 = i15;
            i9 = i5;
            i7 = i16;
            c2 = c4;
            f8 = f5;
            j4 = j6;
        }
        float f12 = f8;
        this.e = j5;
        int min4 = Math.min(i, i2);
        float f13 = this.g;
        this.f = (f13 <= 0.0f || min4 <= 0) ? f12 : Math.min(f12, f13 / min4);
    }

    public static float a(float f, float f2, float f3) {
        float f4 = 1.0f - f;
        float f5 = 3.0f * f4;
        return h50.y(f, f, f, (f5 * f * f * f3) + emb.C(f5, f4, f, f2));
    }

    public static float b(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static xx9 c(h1d h1dVar, int i, int i2, int i3) {
        ArrayList<k1d> arrayList;
        if (h1dVar == null || (arrayList = h1dVar.events) == null || arrayList.isEmpty() || h1dVar.events.size() > 1024) {
            return null;
        }
        return new xx9(i, i2, i3, h1dVar.events);
    }

    public static float d(float f, float f2, float f3, float f4) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        float f5 = f;
        for (int i = 0; i < 8; i++) {
            float a = a(f5, f2, f4) - f;
            float f6 = 1.0f - f5;
            float f7 = 3.0f * f5 * f5;
            float z = rh4.z(1.0f, f4, f7, rh4.z(f4, f2, f6 * 6.0f * f5, emb.C(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || z == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / z)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(sx9 sx9Var, float[] fArr) {
        sx9Var.f = 0.5f;
        sx9Var.e = 0.5f;
        sx9Var.g = 1.0f;
        sx9Var.d(1.0f, fArr);
        sx9Var.i = 0.0f;
    }

    public static void i(sx9 sx9Var, float[] fArr, float[] fArr2, float f) {
        sx9Var.e = fArr[0];
        sx9Var.f = fArr[1];
        sx9Var.g = fArr[2] * 2.0f;
        sx9Var.d(f, fArr2);
        sx9Var.i = 1.0f - f;
    }

    public final void e(long j, tx9 tx9Var) {
        float[] fArr = tx9Var.a;
        float[] fArr2 = tx9Var.f;
        float[] fArr3 = tx9Var.g;
        float[] fArr4 = tx9Var.h;
        float[] fArr5 = tx9Var.i;
        float[] fArr6 = tx9Var.j;
        mh0[] mh0VarArr = this.d;
        mh0VarArr[0].e(j, fArr);
        mh0VarArr[1].e(j, fArr2);
        mh0VarArr[2].e(j, fArr3);
        mh0VarArr[3].e(j, fArr4);
        float f = fArr4[0];
        mh0VarArr[4].e(j, fArr4);
        float f2 = fArr4[0];
        mh0VarArr[5].e(j, fArr4);
        float f3 = fArr4[0];
        mh0VarArr[6].e(j, fArr5);
        sx9[] sx9VarArr = tx9Var.b;
        sx9 sx9Var = sx9VarArr[0];
        sx9 sx9Var2 = sx9VarArr[1];
        sx9Var.a = fArr2[0];
        sx9Var.b = fArr2[1];
        sx9Var.c = fArr2[2];
        sx9Var.d = fArr2[3];
        sx9Var2.a = fArr3[0];
        sx9Var2.b = fArr3[1];
        sx9Var2.c = fArr3[2];
        sx9Var2.d = fArr3[3];
        tx9Var.e = 0;
        if (f <= 0.0f) {
            f(sx9Var, fArr);
            sx9Var2.g = 0.0f;
            tx9Var.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float z = rh4.z(f4, 0.5f, 0.6818182f, 0.5f);
        float z2 = rh4.z(f5, 0.5f, 0.6818182f, 0.5f);
        float z3 = rh4.z(f4, z, f3, z);
        fArr6[0] = z3;
        float z4 = rh4.z(f5, z2, f3, z2);
        fArr6[1] = z4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(sx9Var, fArr);
            i(sx9Var2, fArr6, fArr, 0.0f);
            tx9Var.a(1.0f, 0);
            if (f3 > 0.001f) {
                tx9Var.a(f, 1);
                return;
            }
            return;
        }
        if (f2 >= 0.999f) {
            f(sx9Var2, fArr);
            i(sx9Var, fArr6, fArr, 0.0f);
            tx9Var.a(1.0f, 1);
            if (f3 > 0.001f) {
                tx9Var.a(1.0f, 0);
                return;
            }
            return;
        }
        float[] fArr7 = tx9Var.k;
        float[] fArr8 = tx9Var.l;
        lwh.e(f2, z3, z4, f6, fArr7, fArr8);
        i(sx9Var2, fArr7, fArr, f2);
        i(sx9Var, fArr8, fArr, 1.0f - f2);
        float f7 = lwh.f(f2);
        if (f7 > 0.0f) {
            tx9Var.a(1.0f, 1);
        }
        tx9Var.a(1.0f, 0);
        if (f7 < 1.0f) {
            tx9Var.a(1.0f - f7, 1);
        }
    }

    public final void g(float[] fArr) {
        this.g = Math.max(this.g, Math.min((fArr[2] - fArr[0]) * this.a, (fArr[3] - fArr[1]) * this.b));
    }

    public final boolean h(i1d i1dVar, float[] fArr) {
        mlc mlcVar;
        int i;
        int i2;
        if (i1dVar != null && (mlcVar = i1dVar.rect) != null && mlcVar.w > 0 && mlcVar.h > 0 && (i = this.a) > 0 && (i2 = this.b) > 0) {
            float f = i * 10.0f;
            float f2 = i2 * 10.0f;
            fArr[0] = b(mlcVar.x / f);
            fArr[1] = b(i1dVar.rect.y / f2);
            mlc mlcVar2 = i1dVar.rect;
            fArr[2] = b((mlcVar2.x + mlcVar2.w) / f);
            mlc mlcVar3 = i1dVar.rect;
            float b = b((mlcVar3.y + mlcVar3.h) / f2);
            fArr[3] = b;
            if (fArr[2] > fArr[0] && b > fArr[1]) {
                return true;
            }
        }
        return false;
    }
}
