// default package

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class xk7 implements iz2, Continuation, w8c, ead, yl0, SuccessContinuation, ewa, m40, a43, hq6 {
    public final /* synthetic */ byte a;
    public static final xk7 b = new xk7(1);
    public static final xk7 c = new xk7(2);
    public static final xk7 d = new xk7(3);
    public static final /* synthetic */ xk7 e = new xk7(4);
    public static final xk7 f = new xk7(5);
    public static final xk7 h = new xk7(6);
    public static final xk7 n = new xk7(7);
    public static final xk7 r = new xk7(8);
    public static final xk7 s = new xk7(9);
    public static final xk7 w = new xk7(10);
    public static final /* synthetic */ xk7 x = new xk7(11);
    public static final xk7 y = new xk7(12);
    public static final /* synthetic */ xk7 E = new xk7(13);

    public /* synthetic */ xk7(byte b2) {
        this.a = b2;
    }

    public static MediaCodec b(qp qpVar) {
        String str = ((mq6) qpVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override // yl0
    public final float B0() {
        return -1.0f;
    }

    @Override // yl0
    public final int Q1() {
        return 0;
    }

    @Override // yl0
    public final int V() {
        return 0;
    }

    @Override // hq6
    public final iq6 a(qp qpVar) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = b(qpVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) qpVar.d;
            mediaCodec.configure((MediaFormat) qpVar.b, surface, (MediaCrypto) qpVar.e, (surface == null && ((mq6) qpVar.a).h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new qmb(mediaCodec, (gm6) qpVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    @Override // w8c
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    public boolean c(CharSequence charSequence) {
        return false;
    }

    @Override // yl0
    public final int m0() {
        return 0;
    }

    @Override // yl0
    public final float m1() {
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v23, types: [z5b] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v5, types: [ok0] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // ead
    public final pk0 n(String str, yf0 yf0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        ok0 ok0Var;
        int i5;
        int i6;
        int i7;
        int i8;
        ok0 b2;
        int i9;
        int i10;
        int i11;
        int length;
        vra vraVar;
        l54 l54Var = l54.b;
        pk0 pk0Var = null;
        Charset forName = enumMap.containsKey(l54Var) ? Charset.forName(enumMap.get(l54Var).toString()) : null;
        l54 l54Var2 = l54.a;
        int parseInt = enumMap.containsKey(l54Var2) ? Integer.parseInt(enumMap.get(l54Var2).toString()) : 33;
        l54 l54Var3 = l54.n;
        byte b3 = 0;
        int parseInt2 = enumMap.containsKey(l54Var3) ? Integer.parseInt(enumMap.get(l54Var3).toString()) : 0;
        if (yf0Var != yf0.a) {
            of6.h(yf0Var, "Can only encode AZTEC, but got ");
            return null;
        }
        byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
        z5b z5bVar = z5b.f;
        int i12 = 4;
        int i13 = 2;
        byte b4 = 46;
        int i14 = 3;
        if (forName != null) {
            kl1 a = kl1.a(forName);
            if (a == null) {
                of6.h(forName, "No ECI code for character set ");
                return null;
            }
            int i15 = a.a[0];
            wzb wzbVar = z5bVar.e(4, 0).b;
            if (i15 < 0) {
                wzbVar.getClass();
                vraVar = new vra(wzbVar, 0, 3);
                length = 3;
            } else {
                if (i15 > 999999) {
                    of6.i("ECI code must be between 0 and 999999");
                    return null;
                }
                byte[] bytes2 = Integer.toString(i15).getBytes(StandardCharsets.ISO_8859_1);
                int length2 = bytes2.length;
                wzbVar.getClass();
                vra vraVar2 = new vra(wzbVar, length2, 3);
                int length3 = bytes2.length;
                int i16 = 0;
                while (i16 < length3) {
                    vra vraVar3 = new vra(vraVar2, bytes2[i16] - 46, 4);
                    i16++;
                    vraVar2 = vraVar3;
                }
                length = (bytes2.length << 2) + 3;
                vraVar = vraVar2;
            }
            z5bVar = new z5b(vraVar, z5bVar.a, 0, z5bVar.d + length);
        }
        List<z5b> singletonList = Collections.singletonList(z5bVar);
        int i17 = 0;
        while (true) {
            boolean z = true;
            if (i17 >= bytes.length) {
                break;
            }
            int i18 = i17 + 1;
            pk0 pk0Var2 = pk0Var;
            byte b5 = i18 < bytes.length ? bytes[i18] : b3;
            byte b6 = bytes[i17];
            if (b6 == 13) {
                if (b5 == 10) {
                    i11 = i13;
                }
                i11 = 0;
            } else if (b6 == 44) {
                if (b5 == 32) {
                    i11 = i12;
                }
                i11 = 0;
            } else if (b6 != b4) {
                if (b6 == 58 && b5 == 32) {
                    i11 = 5;
                }
                i11 = 0;
            } else {
                if (b5 == 32) {
                    i11 = 3;
                }
                i11 = 0;
            }
            if (i11 > 0) {
                LinkedList linkedList = new LinkedList();
                for (z5b z5bVar2 : singletonList) {
                    z5b b7 = z5bVar2.b(i17);
                    linkedList.add(b7.d(i12, i11));
                    if (z5bVar2.a != i12) {
                        linkedList.add(b7.e(i12, i11));
                    }
                    if (i11 == 3 || i11 == i12) {
                        linkedList.add(b7.d(i13, 16 - i11).d(i13, 1));
                    }
                    if (z5bVar2.c > 0) {
                        linkedList.add(z5bVar2.a(i17).a(i18));
                    }
                }
                singletonList = vj5.a(linkedList);
                i17 = i18;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (z5b z5bVar3 : singletonList) {
                    char c2 = (char) (bytes[i17] & 255);
                    int[][] iArr = vj5.c;
                    int i19 = z5bVar3.a;
                    boolean z2 = iArr[i19][c2] > 0 ? z : false;
                    Object obj = pk0Var2;
                    int i20 = 0;
                    while (i20 <= i12) {
                        boolean z3 = z;
                        int i21 = iArr[i20][c2];
                        Object obj2 = obj;
                        if (i21 > 0) {
                            if (obj == null) {
                                obj2 = z5bVar3.b(i17);
                            }
                            ?? r6 = obj2;
                            if (!z2 || i20 == i19 || i20 == i13) {
                                linkedList2.add(r6.d(i20, i21));
                            }
                            if (!z2 && vj5.d[i19][i20] >= 0) {
                                linkedList2.add(r6.e(i20, i21));
                            }
                            obj = r6;
                        }
                        i20++;
                        z = z3;
                        i12 = 4;
                        i13 = 2;
                        obj = obj;
                    }
                    boolean z4 = z;
                    if (z5bVar3.c > 0 || iArr[i19][c2] == 0) {
                        linkedList2.add(z5bVar3.a(i17));
                    }
                    z = z4;
                    i12 = 4;
                    i13 = 2;
                }
                singletonList = vj5.a(linkedList2);
            }
            i17++;
            i12 = 4;
            b3 = 0;
            i13 = 2;
            b4 = 46;
            pk0Var = pk0Var2;
        }
        pk0 pk0Var3 = pk0Var;
        int i22 = 1;
        z5b z5bVar4 = (z5b) Collections.min(singletonList, new ky6((byte) 8));
        z5bVar4.getClass();
        ArrayList arrayList = new ArrayList();
        for (wzb wzbVar2 = z5bVar4.b(bytes.length).b; wzbVar2 != null; wzbVar2 = wzbVar2.a) {
            arrayList.add(wzbVar2);
        }
        ok0 ok0Var2 = new ok0();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((wzb) arrayList.get(size)).a(ok0Var2, bytes);
        }
        int i23 = ok0Var2.b;
        int i24 = 11;
        int y2 = ny6.y(i23, parseInt, 100, 11);
        int i25 = i23 + y2;
        int[] iArr2 = ikd.a;
        if (parseInt2 == 0) {
            ?? r8 = pk0Var3;
            int i26 = 0;
            int i27 = 0;
            while (i26 <= 32) {
                int i28 = i26 <= i14 ? i22 : 0;
                if (i28 != 0) {
                    i = i26 + 1;
                    i2 = 88;
                } else {
                    i = i26;
                    i2 = es7.w1;
                }
                int i29 = (i2 + (i << 4)) * i;
                if (i25 > i29) {
                    i8 = i22;
                    i3 = i27;
                } else {
                    if (r8 == 0 || i27 != iArr2[i]) {
                        i3 = iArr2[i];
                        r8 = ikd.c(ok0Var2, i3);
                    } else {
                        i3 = i27;
                        r8 = r8;
                    }
                    int i30 = i29 - (i29 % i3);
                    if ((i28 == 0 || r8.b <= (i3 << 6)) && r8.b + y2 <= i30) {
                        i4 = i3;
                        ok0Var = r8;
                        i5 = i28;
                        i6 = i;
                        i7 = i29;
                    } else {
                        i8 = i22;
                    }
                }
                i26++;
                i22 = i8;
                i14 = 3;
                i27 = i3;
                r8 = r8;
            }
            of6.i("Data too large for an Aztec code");
            return pk0Var3;
        }
        i5 = parseInt2 < 0 ? 1 : 0;
        i6 = Math.abs(parseInt2);
        if (i6 > (i5 != 0 ? 4 : 32)) {
            of6.i(jg4.n(parseInt2, "Illegal value ", " for layers"));
            return pk0Var3;
        }
        i7 = ((i5 != 0 ? 88 : es7.w1) + (i6 << 4)) * i6;
        i4 = iArr2[i6];
        int i31 = i7 - (i7 % i4);
        ok0Var = ikd.c(ok0Var2, i4);
        int i32 = ok0Var.b;
        if (y2 + i32 > i31) {
            of6.i("Data to large for user specified layer");
            return pk0Var3;
        }
        if (i5 != 0 && i32 > (i4 << 6)) {
            of6.i("Data to large for user specified layer");
            return pk0Var3;
        }
        ok0 b8 = ikd.b(ok0Var, i7, i4);
        int i33 = ok0Var.b / i4;
        ok0 ok0Var3 = new ok0();
        if (i5 != 0) {
            ok0Var3.b(i6 - 1, 2);
            ok0Var3.b(i33 - 1, 6);
            b2 = ikd.b(ok0Var3, 28, 4);
        } else {
            ok0Var3.b(i6 - 1, 5);
            ok0Var3.b(i33 - 1, 11);
            b2 = ikd.b(ok0Var3, 40, 4);
            i24 = 14;
        }
        int i34 = i24 + (i6 << 2);
        int[] iArr3 = new int[i34];
        if (i5 != 0) {
            for (int i35 = 0; i35 < i34; i35++) {
                iArr3[i35] = i35;
            }
            i9 = i34;
        } else {
            int i36 = i34 / 2;
            i9 = i34 + 1 + (((i36 - 1) / 15) << 1);
            int i37 = i9 / 2;
            for (int i38 = 0; i38 < i36; i38++) {
                iArr3[(i36 - i38) - 1] = (i37 - r10) - 1;
                iArr3[i36 + i38] = (i38 / 15) + i38 + i37 + 1;
            }
        }
        pk0 pk0Var4 = new pk0(i9, i9);
        int i39 = 0;
        int i40 = 0;
        while (i39 < i6) {
            int i41 = ((i6 - i39) << 2) + (i5 != 0 ? 9 : 12);
            int i42 = 0;
            while (i42 < i41) {
                int i43 = i42 << 1;
                int i44 = 0;
                while (i44 < 2) {
                    if (b8.d(i40 + i43 + i44)) {
                        int i45 = i39 << 1;
                        pk0Var4.c(iArr3[i45 + i44], iArr3[i45 + i42]);
                    }
                    if (b8.d((i41 << 1) + i40 + i43 + i44)) {
                        int i46 = i39 << 1;
                        i10 = i5;
                        pk0Var4.c(iArr3[i46 + i42], iArr3[jg4.f(i34, i22, i46, i44)]);
                    } else {
                        i10 = i5;
                    }
                    if (b8.d((i41 << 2) + i40 + i43 + i44)) {
                        int i47 = (i34 - 1) - (i39 << 1);
                        pk0Var4.c(iArr3[i47 - i44], iArr3[i47 - i42]);
                    }
                    if (b8.d((i41 * 6) + i40 + i43 + i44)) {
                        int i48 = i39 << 1;
                        pk0Var4.c(iArr3[((i34 - 1) - i48) - i42], iArr3[i48 + i44]);
                    }
                    i44++;
                    i5 = i10;
                    i22 = 1;
                }
                i42++;
                i22 = 1;
            }
            i40 += i41 << 3;
            i39++;
            i22 = 1;
        }
        int i49 = i5;
        int i50 = i9 / 2;
        int i51 = 0;
        if (i49 != 0) {
            while (i51 < 7) {
                int i52 = (i50 - 3) + i51;
                if (b2.d(i51)) {
                    pk0Var4.c(i52, i50 - 5);
                }
                if (b2.d(i51 + 7)) {
                    pk0Var4.c(i50 + 5, i52);
                }
                if (b2.d(20 - i51)) {
                    pk0Var4.c(i52, i50 + 5);
                }
                if (b2.d(27 - i51)) {
                    pk0Var4.c(i50 - 5, i52);
                }
                i51++;
            }
        } else {
            while (i51 < 10) {
                int i53 = (i51 / 5) + (i50 - 5) + i51;
                if (b2.d(i51)) {
                    pk0Var4.c(i53, i50 - 7);
                }
                if (b2.d(i51 + 10)) {
                    pk0Var4.c(i50 + 7, i53);
                }
                if (b2.d(29 - i51)) {
                    pk0Var4.c(i53, i50 + 7);
                }
                if (b2.d(39 - i51)) {
                    pk0Var4.c(i50 - 7, i53);
                }
                i51++;
            }
        }
        if (i49 != 0) {
            ikd.a(pk0Var4, i50, 5);
        } else {
            ikd.a(pk0Var4, i50, 7);
            int i54 = 0;
            int i55 = 0;
            while (i54 < (i34 / 2) - 1) {
                for (int i56 = i50 & 1; i56 < i9; i56 += 2) {
                    int i57 = i50 - i55;
                    pk0Var4.c(i57, i56);
                    int i58 = i50 + i55;
                    pk0Var4.c(i58, i56);
                    pk0Var4.c(i56, i57);
                    pk0Var4.c(i56, i58);
                }
                i54 += 15;
                i55 += 16;
            }
        }
        int i59 = pk0Var4.a;
        int i60 = pk0Var4.b;
        int max = Math.max(0, i59);
        int max2 = Math.max(0, i60);
        int min = Math.min(max / i59, max2 / i60);
        int i61 = (max - (i59 * min)) / 2;
        int i62 = (max2 - (i60 * min)) / 2;
        pk0 pk0Var5 = new pk0(max, max2);
        int i63 = 0;
        while (i63 < i60) {
            int i64 = i61;
            int i65 = 0;
            while (i65 < i59) {
                if (pk0Var4.b(i65, i63)) {
                    pk0Var5.d(i64, i62, min, min);
                }
                i65++;
                i64 += min;
            }
            i63++;
            i62 += min;
        }
        return pk0Var5;
    }

    @Override // ewa
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override // yl0
    public final int p1() {
        return 0;
    }

    @Override // m40
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            of6.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override // yl0
    public final int v0() {
        return 0;
    }

    @Override // yl0
    public final float x0() {
        return -1.0f;
    }

    @Override // yl0
    public final int x1() {
        return 0;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        mo moVar = jd4.r;
        return null;
    }
}
