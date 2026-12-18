// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_videomessage;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class z5a {
    public final int a;
    public final int b;
    public final int c;
    public final hh0[] d;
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
    public z5a(int i, int i2, int i3, ArrayList arrayList) {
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
        hh0[] hh0VarArr = new hh0[7];
        this.d = hh0VarArr;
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
        hh0VarArr[0] = new hh0(false, fArr2);
        int i7 = 2;
        int i8 = 3;
        hh0VarArr[1] = new hh0(false, new float[]{f4, f3, f, f2});
        hh0VarArr[2] = new hh0(false, new float[4]);
        hh0VarArr[3] = new hh0(false, new float[1]);
        hh0VarArr[4] = new hh0(true, new float[1]);
        char c2 = 5;
        hh0VarArr[5] = new hh0(false, new float[1]);
        char c3 = 6;
        hh0VarArr[6] = new hh0(false, new float[]{bkf.b(0.44f, 0), bkf.c(0.44f, 0)});
        TL_videomessage.TL_videoMessageTrackEvent[] tL_videoMessageTrackEventArr = new TL_videomessage.TL_videoMessageTrackEvent[arrayList.size()];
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
            TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent = (TL_videomessage.TL_videoMessageTrackEvent) obj;
            int i11 = i8;
            if (tL_videoMessageTrackEvent != null && tL_videoMessageTrackEvent.data != null) {
                tL_videoMessageTrackEventArr[i9] = tL_videoMessageTrackEvent;
                i9++;
            }
            c3 = c;
            i8 = i11;
        }
        int i12 = i8;
        Arrays.sort(tL_videoMessageTrackEventArr, 0, i9, new ku7((byte) 22));
        float[] fArr3 = new float[4];
        int i13 = 0;
        float f8 = 1.0f;
        long j4 = 0;
        int i14 = 0;
        long j5 = 0;
        while (i14 < i9) {
            TL_videomessage.TL_videoMessageTrackEvent tL_videoMessageTrackEvent2 = tL_videoMessageTrackEventArr[i14];
            char c4 = c2;
            int i15 = i13;
            long j6 = j4;
            long min3 = (Math.min(Math.max(j4, tL_videoMessageTrackEvent2.pts), 9223372036854775L) * 1000) / this.c;
            long j7 = tL_videoMessageTrackEvent2.instant ? j6 : 300L;
            TL_videomessage.VideoMessageTrackEventData videoMessageTrackEventData = tL_videoMessageTrackEvent2.data;
            float[] fArr4 = this.h;
            hh0[] hh0VarArr2 = this.d;
            float f9 = f8;
            int i16 = i7;
            if (videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataTrackMap) {
                TL_videomessage.TL_videoMessageTrackEventDataTrackMap tL_videoMessageTrackEventDataTrackMap = (TL_videomessage.TL_videoMessageTrackEventDataTrackMap) videoMessageTrackEventData;
                if (h(tL_videoMessageTrackEventDataTrackMap.primary, fArr3)) {
                    g(fArr3);
                    hh0VarArr2[1].a(min3, j7, fArr3);
                    i4 = i16;
                    i5 = i9;
                    f5 = f9;
                    long j8 = j7;
                    hh0VarArr2[i12].e(min3, fArr4);
                    int i17 = fArr4[i15] > 0.0f ? 1 : i15;
                    if (h(tL_videoMessageTrackEventDataTrackMap.secondary, fArr3)) {
                        g(fArr3);
                        fArr = fArr3;
                        min3 = min3;
                        hh0VarArr2[i4].a(min3, i17 != 0 ? j8 : j6, fArr);
                        fArr[i15] = f5;
                    } else {
                        fArr = fArr3;
                        min3 = min3;
                        fArr[i15] = 0.0f;
                    }
                    hh0VarArr2[i12].a(min3, j8, fArr);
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
                if (videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataLayout) {
                    TL_videomessage.TL_videoMessageTrackEventDataLayout tL_videoMessageTrackEventDataLayout = (TL_videomessage.TL_videoMessageTrackEventDataLayout) videoMessageTrackEventData;
                    fArr5[i15] = tL_videoMessageTrackEventDataLayout.swapped ? f5 : 0.0f;
                    hh0VarArr2[4].a(min3, j9 > j6 ? 460L : j6, fArr5);
                    fArr5[i15] = tL_videoMessageTrackEventDataLayout.pip ? f5 : 0.0f;
                    j = j9;
                    hh0VarArr2[c4].a(min3, j, fArr5);
                    fArr3 = fArr5;
                } else {
                    fArr3 = fArr5;
                    j = j9;
                    if (videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataShape) {
                        TL_videomessage.VideoMessageShape videoMessageShape = ((TL_videomessage.TL_videoMessageTrackEventDataShape) videoMessageTrackEventData).shape;
                        int i18 = videoMessageShape instanceof TL_videomessage.TL_videoMessageShapeCircle ? i15 : videoMessageShape instanceof TL_videomessage.TL_videoMessageShapeHeart ? 1 : videoMessageShape instanceof TL_videomessage.TL_videoMessageShapeHexagon ? i4 : videoMessageShape instanceof TL_videomessage.TL_videoMessageShapeSquircle ? i12 : -1;
                        if (i18 >= 0) {
                            float[] fArr6 = new float[4];
                            fArr6[i18] = f5;
                            hh0VarArr2[i15].a(min3, j, fArr6);
                        }
                    } else {
                        if (videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataPipMove) {
                            TL_videomessage.TL_videoMessageTrackEventDataPipMove tL_videoMessageTrackEventDataPipMove = (TL_videomessage.TL_videoMessageTrackEventDataPipMove) videoMessageTrackEventData;
                            hh0VarArr2[4].d(fArr4);
                            if (fArr4[i15] > 0.5f) {
                                hh0VarArr2[i12].d(fArr4);
                                if (fArr4[i15] > 0.0f) {
                                    i6 = i4;
                                    hh0VarArr2[i6].d(fArr3);
                                    min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                                    if (min > 0.0f) {
                                        float f10 = (tL_videoMessageTrackEventDataPipMove.x / 10.0f) / min;
                                        float f11 = (tL_videoMessageTrackEventDataPipMove.y / 10.0f) / min;
                                        float[] fArr7 = new float[i4];
                                        fArr7[i15] = f10;
                                        fArr7[1] = f11;
                                        hh0VarArr2[c].a(min3, j, fArr7);
                                        j3 = j;
                                        i16 = 2;
                                    }
                                }
                            }
                            i6 = 1;
                            hh0VarArr2[i6].d(fArr3);
                            min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                            if (min > 0.0f) {
                            }
                        } else if (videoMessageTrackEventData instanceof TL_videomessage.TL_videoMessageTrackEventDataPipCorner) {
                            TL_videomessage.TL_videoMessageTrackEventDataPipCorner tL_videoMessageTrackEventDataPipCorner = (TL_videomessage.TL_videoMessageTrackEventDataPipCorner) videoMessageTrackEventData;
                            hh0 hh0Var = hh0VarArr2[c];
                            boolean z = tL_videoMessageTrackEventDataPipCorner.left;
                            boolean z2 = tL_videoMessageTrackEventDataPipCorner.bottom;
                            int i19 = z ? z2 ? 2 : i12 : z2 ? 1 : i15;
                            float b = bkf.b(0.44f, i19);
                            float c5 = bkf.c(0.44f, i19);
                            i16 = 2;
                            float[] fArr8 = new float[2];
                            fArr8[i15] = b;
                            fArr8[1] = c5;
                            hh0Var.a(min3, j, fArr8);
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
        return y40.y(f, f, f, (f5 * f * f * f3) + cyb.C(f5, f4, f, f2));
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

    public static z5a c(TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata, int i, int i2, int i3) {
        ArrayList<TL_videomessage.TL_videoMessageTrackEvent> arrayList;
        if (tL_videoMessageDisplayMetadata == null || (arrayList = tL_videoMessageDisplayMetadata.events) == null || arrayList.isEmpty() || tL_videoMessageDisplayMetadata.events.size() > 1024) {
            return null;
        }
        return new z5a(i, i2, i3, tL_videoMessageDisplayMetadata.events);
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
            float z = nk4.z(1.0f, f4, f7, nk4.z(f4, f2, f6 * 6.0f * f5, cyb.C(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || z == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / z)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(v5a v5aVar, float[] fArr) {
        v5aVar.f = 0.5f;
        v5aVar.e = 0.5f;
        v5aVar.g = 1.0f;
        v5aVar.d(1.0f, fArr);
        v5aVar.i = 0.0f;
    }

    public static void i(v5a v5aVar, float[] fArr, float[] fArr2, float f) {
        v5aVar.e = fArr[0];
        v5aVar.f = fArr[1];
        v5aVar.g = fArr[2] * 2.0f;
        v5aVar.d(f, fArr2);
        v5aVar.i = 1.0f - f;
    }

    public final void e(long j, w5a w5aVar) {
        float[] fArr = w5aVar.a;
        float[] fArr2 = w5aVar.f;
        float[] fArr3 = w5aVar.g;
        float[] fArr4 = w5aVar.h;
        float[] fArr5 = w5aVar.i;
        float[] fArr6 = w5aVar.j;
        hh0[] hh0VarArr = this.d;
        hh0VarArr[0].e(j, fArr);
        hh0VarArr[1].e(j, fArr2);
        hh0VarArr[2].e(j, fArr3);
        hh0VarArr[3].e(j, fArr4);
        float f = fArr4[0];
        hh0VarArr[4].e(j, fArr4);
        float f2 = fArr4[0];
        hh0VarArr[5].e(j, fArr4);
        float f3 = fArr4[0];
        hh0VarArr[6].e(j, fArr5);
        v5a[] v5aVarArr = w5aVar.b;
        v5a v5aVar = v5aVarArr[0];
        v5a v5aVar2 = v5aVarArr[1];
        v5aVar.a = fArr2[0];
        v5aVar.b = fArr2[1];
        v5aVar.c = fArr2[2];
        v5aVar.d = fArr2[3];
        v5aVar2.a = fArr3[0];
        v5aVar2.b = fArr3[1];
        v5aVar2.c = fArr3[2];
        v5aVar2.d = fArr3[3];
        w5aVar.e = 0;
        if (f <= 0.0f) {
            f(v5aVar, fArr);
            v5aVar2.g = 0.0f;
            w5aVar.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float z = nk4.z(f4, 0.5f, 0.6818182f, 0.5f);
        float z2 = nk4.z(f5, 0.5f, 0.6818182f, 0.5f);
        float z3 = nk4.z(f4, z, f3, z);
        fArr6[0] = z3;
        float z4 = nk4.z(f5, z2, f3, z2);
        fArr6[1] = z4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(v5aVar, fArr);
            i(v5aVar2, fArr6, fArr, 0.0f);
            w5aVar.a(1.0f, 0);
            if (f3 > 0.001f) {
                w5aVar.a(f, 1);
                return;
            }
            return;
        }
        if (f2 >= 0.999f) {
            f(v5aVar2, fArr);
            i(v5aVar, fArr6, fArr, 0.0f);
            w5aVar.a(1.0f, 1);
            if (f3 > 0.001f) {
                w5aVar.a(1.0f, 0);
                return;
            }
            return;
        }
        float[] fArr7 = w5aVar.k;
        float[] fArr8 = w5aVar.l;
        bkf.e(f2, z3, z4, f6, fArr7, fArr8);
        i(v5aVar2, fArr7, fArr, f2);
        i(v5aVar, fArr8, fArr, 1.0f - f2);
        float f7 = bkf.f(f2);
        if (f7 > 0.0f) {
            w5aVar.a(1.0f, 1);
        }
        w5aVar.a(1.0f, 0);
        if (f7 < 1.0f) {
            w5aVar.a(1.0f - f7, 1);
        }
    }

    public final void g(float[] fArr) {
        this.g = Math.max(this.g, Math.min((fArr[2] - fArr[0]) * this.a, (fArr[3] - fArr[1]) * this.b));
    }

    public final boolean h(TL_videomessage.TL_videoMessageMappedTrack tL_videoMessageMappedTrack, float[] fArr) {
        TL_videomessage.TL_rect tL_rect;
        int i;
        int i2;
        if (tL_videoMessageMappedTrack != null && (tL_rect = tL_videoMessageMappedTrack.rect) != null && tL_rect.w > 0 && tL_rect.h > 0 && (i = this.a) > 0 && (i2 = this.b) > 0) {
            float f = i * 10.0f;
            float f2 = i2 * 10.0f;
            fArr[0] = b(tL_rect.x / f);
            fArr[1] = b(tL_videoMessageMappedTrack.rect.y / f2);
            TL_videomessage.TL_rect tL_rect2 = tL_videoMessageMappedTrack.rect;
            fArr[2] = b((tL_rect2.x + tL_rect2.w) / f);
            TL_videomessage.TL_rect tL_rect3 = tL_videoMessageMappedTrack.rect;
            float b = b((tL_rect3.y + tL_rect3.h) / f2);
            fArr[3] = b;
            if (fArr[2] > fArr[0] && b > fArr[1]) {
                return true;
            }
        }
        return false;
    }
}
