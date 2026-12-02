// default package

import android.content.Context;
import android.media.MediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class w62 {
    public float a;
    public int b;
    public int c;
    public int d;
    public final Object e;
    public final Object f;
    public Object g;
    public final Object h;

    public w62(Context context, eo3 eo3Var) {
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.h = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 0};
        this.e = context;
        this.f = eo3Var;
    }

    public static float b(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return 1000.0f / f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:309:0x066e, code lost:
    
        if (r12[2] > r12[r15]) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a9, code lost:
    
        if (r7 != 8) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0682  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int columnWidth;
        int columnWidth2;
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int columnWidth3;
        float groupHeightUnit;
        int i4;
        int i5;
        boolean z;
        c72 c72Var;
        c72 c72Var2 = (c72) this.h;
        ArrayList arrayList = (ArrayList) this.f;
        int size = arrayList.size();
        ArrayList arrayList2 = (ArrayList) this.e;
        arrayList2.clear();
        HashMap hashMap = (HashMap) this.g;
        hashMap.clear();
        boolean z2 = false;
        if (size == 0) {
            this.b = 0;
            this.a = 0.0f;
            this.c = 0;
            this.d = 0;
            return;
        }
        arrayList2.ensureCapacity(size);
        char[] cArr = new char[size];
        int i6 = 0;
        boolean z3 = false;
        float f5 = 1.0f;
        while (i6 < size) {
            rr6 rr6Var = (rr6) arrayList.get(i6);
            r77 r77Var = new r77();
            r77Var.h = i6 == size + (-1) ? true : z2;
            jr6 jr6Var = rr6Var.A;
            if (jr6Var != null) {
                i4 = jr6Var.s;
                i5 = jr6Var.t;
            } else {
                i4 = rr6Var.F;
                i5 = rr6Var.G;
            }
            HashMap hashMap2 = c72.k0;
            if (hashMap2.containsKey(rr6Var)) {
                z = ((Boolean) hashMap2.get(rr6Var)).booleanValue();
                c72Var = c72Var2;
            } else {
                if (rr6Var.b) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(rr6Var.I);
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(24);
                    if (extractMetadata != null) {
                        if (!extractMetadata.equals("90")) {
                            if (extractMetadata.equals("270")) {
                            }
                        }
                    }
                    z = false;
                    c72Var = c72Var2;
                    c72.k0.put(rr6Var, Boolean.valueOf(z));
                } else {
                    int c = new e74(rr6Var.I).c();
                    if (c != 6) {
                    }
                }
                z = true;
                c72Var = c72Var2;
                c72.k0.put(rr6Var, Boolean.valueOf(z));
            }
            if (z) {
                int i7 = i5;
                i5 = i4;
                i4 = i7;
            }
            float f6 = i4 / i5;
            r77Var.g = f6;
            cArr[i6] = f6 > 1.2f ? 'w' : f6 < 0.8f ? 'n' : 'q';
            f5 += f6;
            if (f6 > 2.0f) {
                z3 = true;
            }
            hashMap.put(rr6Var, r77Var);
            arrayList2.add(r77Var);
            i6++;
            c72Var2 = c72Var;
            z2 = false;
        }
        c72 c72Var3 = c72Var2;
        float f7 = 1.0f;
        String str = new String(cArr);
        int M = gl.M(120.0f);
        float M2 = gl.M(120.0f);
        columnWidth = c72Var3.getColumnWidth();
        int i8 = (int) (M2 / (columnWidth / 1000.0f));
        float M3 = gl.M(40.0f);
        columnWidth2 = c72Var3.getColumnWidth();
        int i9 = (int) (M3 / (columnWidth2 / 1000.0f));
        float f8 = f5 / size;
        float M4 = gl.M(100.0f) / 814.0f;
        if (size == 1) {
            r77 r77Var2 = (r77) arrayList2.get(0);
            columnWidth3 = c72Var3.getColumnWidth();
            groupHeightUnit = c72Var3.getGroupHeightUnit();
            r77Var2.a(((columnWidth3 * 0.8f) / r77Var2.g) / groupHeightUnit, 0, 0, 0, 0, 800, 15);
        } else {
            int i10 = 3;
            if (z3 || !(size == 2 || size == 3 || size == 4)) {
                int i11 = 2;
                int size2 = arrayList2.size();
                float[] fArr = new float[size2];
                int i12 = 0;
                while (i12 < size) {
                    if (f8 > 1.1f) {
                        f3 = f7;
                        fArr[i12] = Math.max(f3, ((r77) arrayList2.get(i12)).g);
                    } else {
                        f3 = f7;
                        fArr[i12] = Math.min(f3, ((r77) arrayList2.get(i12)).g);
                    }
                    fArr[i12] = Math.max(0.66667f, Math.min(1.7f, fArr[i12]));
                    i12++;
                    f7 = f3;
                }
                ArrayList arrayList3 = new ArrayList();
                int i13 = 1;
                while (i13 < size2) {
                    int i14 = size2 - i13;
                    if (i13 <= 3 && i14 <= 3) {
                        float b = b(0, i13, fArr);
                        float b2 = b(i13, size2, fArr);
                        v62 v62Var = new v62();
                        v62Var.a = new int[]{i13, i14};
                        float[] fArr2 = new float[i11];
                        fArr2[0] = b;
                        fArr2[1] = b2;
                        v62Var.b = fArr2;
                        arrayList3.add(v62Var);
                    }
                    i13++;
                    i11 = 2;
                }
                for (int i15 = 1; i15 < size2 - 1; i15++) {
                    int i16 = 1;
                    while (true) {
                        int i17 = size2 - i15;
                        if (i16 < i17) {
                            int i18 = i17 - i16;
                            if (i15 <= 3) {
                                if (i16 <= (f8 < 0.85f ? 4 : 3) && i18 <= 3) {
                                    float b3 = b(0, i15, fArr);
                                    int i19 = i15 + i16;
                                    float b4 = b(i15, i19, fArr);
                                    float b5 = b(i19, size2, fArr);
                                    v62 v62Var2 = new v62();
                                    v62Var2.a = new int[]{i15, i16, i18};
                                    v62Var2.b = new float[]{b3, b4, b5};
                                    arrayList3.add(v62Var2);
                                }
                            }
                            i16++;
                        }
                    }
                }
                for (int i20 = 1; i20 < size2 - 2; i20++) {
                    int i21 = 1;
                    while (true) {
                        int i22 = size2 - i20;
                        if (i21 < i22) {
                            int i23 = 1;
                            while (true) {
                                int i24 = i22 - i21;
                                if (i23 < i24) {
                                    int i25 = i24 - i23;
                                    if (i20 > i10 || i21 > i10 || i23 > i10 || i25 > i10) {
                                        i2 = size2;
                                        i3 = i10;
                                    } else {
                                        i3 = i10;
                                        float b6 = b(0, i20, fArr);
                                        int i26 = i20 + i21;
                                        float b7 = b(i20, i26, fArr);
                                        int i27 = i26 + i23;
                                        float b8 = b(i26, i27, fArr);
                                        float b9 = b(i27, size2, fArr);
                                        v62 v62Var3 = new v62();
                                        v62Var3.a = new int[]{i20, i21, i23, i25};
                                        i2 = size2;
                                        float[] fArr3 = new float[4];
                                        fArr3[0] = b6;
                                        fArr3[1] = b7;
                                        fArr3[2] = b8;
                                        fArr3[i3] = b9;
                                        v62Var3.b = fArr3;
                                        arrayList3.add(v62Var3);
                                    }
                                    i23++;
                                    i10 = i3;
                                    size2 = i2;
                                }
                            }
                            i21++;
                        }
                    }
                }
                int i28 = i10;
                float f9 = 0.0f;
                int i29 = 0;
                v62 v62Var4 = null;
                while (i29 < arrayList3.size()) {
                    v62 v62Var5 = (v62) arrayList3.get(i29);
                    float f10 = Float.MAX_VALUE;
                    float f11 = 0.0f;
                    int i30 = 0;
                    while (true) {
                        float[] fArr4 = v62Var5.b;
                        if (i30 >= fArr4.length) {
                            break;
                        }
                        float f12 = fArr4[i30];
                        f11 += f12;
                        if (f12 < f10) {
                            f10 = f12;
                        }
                        i30++;
                    }
                    float abs = Math.abs(f11 - 1332.0f);
                    int[] iArr = v62Var5.a;
                    if (iArr.length > 1) {
                        int i31 = iArr[0];
                        int i32 = iArr[1];
                        if (i31 <= i32) {
                            f = abs;
                            if (iArr.length <= 2 || i32 <= iArr[2]) {
                                i = i28;
                                if (iArr.length > i) {
                                }
                            }
                        } else {
                            f = abs;
                        }
                        i = i28;
                        f2 = f * 1.2f;
                        if (f10 < i8) {
                            f2 *= 1.5f;
                        }
                        if (v62Var4 != null || f2 < f9) {
                            f9 = f2;
                            v62Var4 = v62Var5;
                        }
                        i29++;
                        i28 = i;
                    } else {
                        f = abs;
                        i = i28;
                    }
                    f2 = f;
                    if (f10 < i8) {
                    }
                    if (v62Var4 != null) {
                    }
                    f9 = f2;
                    v62Var4 = v62Var5;
                    i29++;
                    i28 = i;
                }
                if (v62Var4 == null) {
                    return;
                }
                int[] iArr2 = v62Var4.a;
                int i33 = 0;
                int i34 = 0;
                while (i33 < iArr2.length) {
                    int i35 = iArr2[i33];
                    float f13 = v62Var4.b[i33];
                    int i36 = i34;
                    int i37 = 1000;
                    int i38 = 0;
                    r77 r77Var3 = null;
                    while (i38 < i35) {
                        int i39 = (int) (fArr[i36] * f13);
                        int i40 = i37 - i39;
                        r77 r77Var4 = (r77) arrayList2.get(i36);
                        int i41 = i33 == 0 ? 4 : 0;
                        if (i33 == iArr2.length - 1) {
                            i41 |= 8;
                        }
                        if (i38 == 0) {
                            i41 |= 1;
                            r77Var3 = r77Var4;
                        }
                        if (i38 == i35 - 1) {
                            i41 |= 2;
                            r77Var3 = r77Var4;
                        }
                        int i42 = i38;
                        r77Var4.a(Math.max(M4, f13 / 814.0f), i42, i38, i33, i33, i39, i41);
                        i36++;
                        i38 = i42 + 1;
                        i37 = i40;
                    }
                    int i43 = i33;
                    if (r77Var3 != null) {
                        r77Var3.e += i37;
                        r77Var3.i += i37;
                    }
                    i33 = i43 + 1;
                    i34 = i36;
                }
            } else if (size == 2) {
                r77 r77Var5 = (r77) arrayList2.get(0);
                r77 r77Var6 = (r77) arrayList2.get(1);
                if (!str.equals("ww") || f8 <= 1.71990168094635d) {
                    f4 = 500.0f;
                } else {
                    float f14 = r77Var5.g;
                    float f15 = r77Var6.g;
                    f4 = 500.0f;
                    if (f14 - f15 < 0.2d) {
                        float round = Math.round(Math.min(1000.0f / f14, Math.min(1000.0f / f15, 407.0f))) / 814.0f;
                        r77Var5.a(round, 0, 0, 0, 0, 1000, 7);
                        r77Var6.a(round, 0, 0, 1, 1, 1000, 11);
                    } else {
                        r77Var6 = r77Var6;
                    }
                }
                if (str.equals("ww") || str.equals("qq")) {
                    float round2 = Math.round(Math.min(f4 / r77Var5.g, Math.min(f4 / r77Var6.g, 814.0f))) / 814.0f;
                    r77Var5.a(round2, 0, 0, 0, 0, 500, 13);
                    r77Var6.a(round2, 1, 1, 0, 0, 500, 14);
                } else {
                    float f16 = r77Var5.g;
                    int max = (int) Math.max(400.0f, Math.round((1000.0f / f16) / ((1.0f / r77Var6.g) + (1.0f / f16))));
                    int i44 = 1000 - max;
                    if (i44 < i8) {
                        max -= i8 - i44;
                    } else {
                        i8 = i44;
                    }
                    float min = Math.min(814.0f, Math.round(Math.min(i8 / r77Var5.g, max / r77Var6.g))) / 814.0f;
                    r77Var5.a(min, 0, 0, 0, 0, i8, 13);
                    r77Var6.a(min, 1, 1, 0, 0, max, 14);
                }
            } else if (size == 3) {
                r77 r77Var7 = (r77) arrayList2.get(0);
                r77 r77Var8 = (r77) arrayList2.get(1);
                r77 r77Var9 = (r77) arrayList2.get(2);
                if (str.charAt(0) == 'n') {
                    float f17 = r77Var8.g;
                    float min2 = Math.min(407.0f, Math.round((f17 * 1000.0f) / (r77Var9.g + f17)));
                    int max2 = (int) Math.max(i8, Math.min(500.0f, Math.round(Math.min(r77Var9.g * min2, r77Var8.g * r7))));
                    float f18 = (r77Var7.g * 814.0f) + i9;
                    int i45 = 1000 - max2;
                    r77Var7.a(1.0f, 0, 0, 0, 1, Math.round(Math.min(f18, i45)), 13);
                    float f19 = (814.0f - min2) / 814.0f;
                    r77Var8.a(f19, 1, 1, 0, 0, max2, 6);
                    float f20 = min2 / 814.0f;
                    r77Var9.a(f20, 1, 1, 1, 1, max2, 10);
                    r77Var9.i = 1000;
                    r77Var7.m = new float[]{f20, f19};
                    r77Var7.i = i45;
                } else {
                    float round3 = Math.round(Math.min(1000.0f / r77Var7.g, 537.24005f)) / 814.0f;
                    r77Var7.a(round3, 0, 1, 0, 0, 1000, 7);
                    float min3 = Math.min(814.0f - round3, Math.round(Math.min(500.0f / r77Var8.g, 500.0f / r77Var9.g))) / 814.0f;
                    float f21 = min3 < M4 ? M4 : min3;
                    r77Var8.a(f21, 0, 0, 1, 1, 500, 9);
                    r77Var9.a(f21, 1, 1, 1, 1, 500, 10);
                }
            } else {
                r77 r77Var10 = (r77) arrayList2.get(0);
                r77 r77Var11 = (r77) arrayList2.get(1);
                r77 r77Var12 = (r77) arrayList2.get(2);
                r77 r77Var13 = (r77) arrayList2.get(3);
                if (str.charAt(0) == 'w') {
                    float round4 = Math.round(Math.min(1000.0f / r77Var10.g, 537.24005f)) / 814.0f;
                    r77Var10.a(round4, 0, 2, 0, 0, 1000, 7);
                    float round5 = Math.round(1000.0f / ((r77Var11.g + r77Var12.g) + r77Var13.g));
                    float f22 = i8;
                    int max3 = (int) Math.max(f22, Math.min(400.0f, r77Var11.g * round5));
                    int max4 = (int) Math.max(Math.max(f22, 330.0f), r77Var13.g * round5);
                    int i46 = (1000 - max3) - max4;
                    if (i46 < gl.M(58.0f)) {
                        int M5 = gl.M(58.0f) - i46;
                        i46 = gl.M(58.0f);
                        int i47 = M5 / 2;
                        max3 -= i47;
                        max4 -= M5 - i47;
                    }
                    int i48 = max3;
                    float min4 = Math.min(814.0f - round4, round5) / 814.0f;
                    float f23 = min4 < M4 ? M4 : min4;
                    r77Var11.a(f23, 0, 0, 1, 1, i48, 9);
                    r77Var12.a(f23, 1, 1, 1, 1, i46, 8);
                    r77Var13.a(f23, 2, 2, 1, 1, max4, 10);
                } else {
                    int max5 = Math.max(i8, Math.round(814.0f / ((1.0f / r77Var13.g) + ((1.0f / r77Var12.g) + (1.0f / r77Var11.g)))));
                    float f24 = M;
                    float f25 = max5;
                    float min5 = Math.min(0.33f, Math.max(f24, f25 / r77Var11.g) / 814.0f);
                    float min6 = Math.min(0.33f, Math.max(f24, f25 / r77Var12.g) / 814.0f);
                    float f26 = (1.0f - min5) - min6;
                    float f27 = (r77Var10.g * 814.0f) + i9;
                    int i49 = 1000 - max5;
                    r77Var10.a(min5 + min6 + f26, 0, 0, 0, 2, Math.round(Math.min(f27, i49)), 13);
                    r77Var11.a(min5, 1, 1, 0, 0, max5, 6);
                    r77Var12.a(min6, 1, 1, 1, 1, max5, 2);
                    r77Var12.i = 1000;
                    r77Var13.a(f26, 1, 1, 2, 2, max5, 10);
                    r77Var13.i = 1000;
                    r77Var10.i = i49;
                    r77Var10.m = new float[]{min5, min6, f26};
                }
            }
        }
        int i50 = 0;
        while (i50 < size) {
            r77 r77Var14 = (r77) arrayList2.get(i50);
            if (r77Var14.a == 0) {
                r77Var14.i += or7.d3;
            }
            if ((r77Var14.l & 2) != 0) {
                r77Var14.k = true;
            }
            this.c = Math.max(this.c, (int) r77Var14.b);
            this.d = Math.max(this.d, (int) r77Var14.d);
            byte b10 = r77Var14.c;
            byte b11 = r77Var14.d;
            byte b12 = r77Var14.a;
            int i51 = (b11 - b10) + 1;
            float[] fArr5 = new float[i51];
            Arrays.fill(fArr5, 0.0f);
            int size3 = arrayList2.size();
            int i52 = 0;
            while (i52 < size3) {
                r77 r77Var15 = (r77) arrayList2.get(i52);
                if (r77Var15 != r77Var14 && r77Var15.b < b12) {
                    int min7 = Math.min((int) r77Var15.d, (int) b11) - b10;
                    int max6 = Math.max(r77Var15.c - b10, 0);
                    while (max6 <= min7) {
                        fArr5[max6] = fArr5[max6] + r77Var15.e;
                        max6++;
                        i50 = i50;
                    }
                }
                i52++;
                i50 = i50;
            }
            int i53 = i50;
            float f28 = 0.0f;
            for (int i54 = 0; i54 < i51; i54++) {
                float f29 = fArr5[i54];
                if (f28 < f29) {
                    f28 = f29;
                }
            }
            r77Var14.o = f28;
            i50 = i53 + 1;
        }
        for (int i55 = 0; i55 < size; i55++) {
            r77 r77Var16 = (r77) arrayList2.get(i55);
            byte b13 = r77Var16.c;
            int i56 = this.c + 1;
            float[] fArr6 = new float[i56];
            Arrays.fill(fArr6, 0.0f);
            int size4 = arrayList2.size();
            for (int i57 = 0; i57 < size4; i57++) {
                r77 r77Var17 = (r77) arrayList2.get(i57);
                if (r77Var17 != r77Var16 && r77Var17.d < b13) {
                    for (int i58 = r77Var17.a; i58 <= r77Var17.b; i58++) {
                        fArr6[i58] = fArr6[i58] + r77Var17.f;
                    }
                }
            }
            float f30 = 0.0f;
            for (int i59 = 0; i59 < i56; i59++) {
                float f31 = fArr6[i59];
                if (f30 < f31) {
                    f30 = f31;
                }
            }
            r77Var16.n = f30;
        }
        int[] iArr3 = new int[10];
        Arrays.fill(iArr3, 0);
        int size5 = arrayList2.size();
        for (int i60 = 0; i60 < size5; i60++) {
            r77 r77Var18 = (r77) arrayList2.get(i60);
            int i61 = r77Var18.e;
            for (int i62 = r77Var18.c; i62 <= r77Var18.d; i62++) {
                iArr3[i62] = iArr3[i62] + i61;
            }
        }
        int i63 = iArr3[0];
        for (int i64 = 1; i64 < 10; i64++) {
            int i65 = iArr3[i64];
            if (i63 < i65) {
                i63 = i65;
            }
        }
        this.b = i63;
        float[] fArr7 = new float[10];
        Arrays.fill(fArr7, 0.0f);
        int size6 = arrayList2.size();
        for (int i66 = 0; i66 < size6; i66++) {
            r77 r77Var19 = (r77) arrayList2.get(i66);
            float f32 = r77Var19.f;
            for (int i67 = r77Var19.a; i67 <= r77Var19.b; i67++) {
                fArr7[i67] = fArr7[i67] + f32;
            }
        }
        float f33 = fArr7[0];
        for (int i68 = 1; i68 < 10; i68++) {
            float f34 = fArr7[i68];
            if (f33 < f34) {
                f33 = f34;
            }
        }
        this.a = f33;
    }

    public w62(c72 c72Var, ArrayList arrayList) {
        this.h = c72Var;
        this.e = new ArrayList();
        this.g = new HashMap();
        this.f = arrayList;
        a();
    }
}
