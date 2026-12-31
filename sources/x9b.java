// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class x9b implements ho3 {
    public final /* synthetic */ qab a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long[] c;
    public final /* synthetic */ gab d;
    public final /* synthetic */ long[] e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;

    public /* synthetic */ x9b(qab qabVar, int i, long[] jArr, gab gabVar, long[] jArr2, long j, long j2, int i2) {
        this.a = qabVar;
        this.b = i;
        this.c = jArr;
        this.d = gabVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override // ho3
    public final void a(String str, int[] iArr, boolean z) {
        String str2;
        int i;
        int i2;
        int[] iArr2 = iArr;
        qab qabVar = this.a;
        HashMap hashMap = qabVar.u;
        if (qabVar.i) {
            return;
        }
        if (this.b == qabVar.h) {
            qabVar.B();
            long j = this.c[0];
            if (j != Long.MAX_VALUE) {
                qabVar.v = Math.min(qabVar.v, Math.max(j, 1L));
            }
            gab gabVar = this.d;
            if (str == null) {
                qabVar.I = null;
                qabVar.o = null;
                qabVar.A = false;
                if (qabVar.B) {
                    gabVar.c = true;
                    qabVar.q();
                    return;
                }
                qabVar.z = false;
                kab kabVar = qabVar.E;
                if (kabVar != null) {
                    kabVar.q();
                    return;
                }
                return;
            }
            qabVar.B = true;
            long[] jArr = this.e;
            long j2 = jArr[0];
            if (j2 >= qabVar.v) {
                j2 = Long.MAX_VALUE;
            }
            StringBuilder sb = new StringBuilder();
            int[] iArr3 = new int[iArr2 == null ? 0 : iArr2.length];
            int i3 = 0;
            int i4 = 0;
            int i5 = -1;
            while (iArr2 != null) {
                int i6 = i4 + 3;
                if (i6 >= iArr2.length) {
                    break;
                }
                long j3 = (iArr2[i4 + 2] + iArr2[i6]) / 2;
                long j4 = this.f;
                long j5 = j4 + j3;
                if (j5 >= this.g && j5 < j2 && iArr[i4] >= 0) {
                    int i7 = i4 + 1;
                    if (iArr[i7] <= str.length() && iArr[i4] < iArr[i7]) {
                        if (sb.length() > 0) {
                            sb.append((i5 != i4 + (-4) || (i = iArr[i4 + (-3)]) > (i2 = iArr[i4])) ? " " : str.substring(i, i2));
                        }
                        iArr3[i3] = sb.length();
                        sb.append((CharSequence) str, iArr[i4], iArr[i7]);
                        iArr3[i3 + 1] = sb.length();
                        int i8 = i3 + 3;
                        iArr3[i3 + 2] = (int) (j4 + iArr[r8]);
                        i3 += 4;
                        iArr3[i8] = (int) (j4 + iArr[i6]);
                        i5 = i4;
                    }
                }
                i4 += 4;
                iArr2 = iArr;
            }
            gabVar.a = sb.toString();
            gabVar.b = Arrays.copyOf(iArr3, i3);
            int i9 = this.h;
            if (z) {
                if (jArr[0] < qabVar.v) {
                    hashMap.put(Integer.valueOf(i9 + 1), Long.valueOf(jArr[0]));
                }
                gabVar.c = true;
                qabVar.I = null;
                qabVar.o = null;
                qabVar.A = false;
                qabVar.m = -1;
                if (qabVar.q != null) {
                    jab jabVar = new jab();
                    jabVar.a = i9;
                    jabVar.b = qabVar.p();
                    Long l = (Long) hashMap.get(Integer.valueOf(i9));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i9 + 1));
                    jabVar.c = l != null ? l.longValue() : -1L;
                    jabVar.d = l2 != null ? l2.longValue() : -1L;
                    long j6 = qabVar.v;
                    jabVar.e = j6 != Long.MAX_VALUE ? j6 : -1L;
                    jabVar.f = gabVar.a;
                    jabVar.g = gabVar.b;
                    jabVar.h = true;
                    jabVar.i = qabVar.f.o();
                    cof cofVar = qabVar.q;
                    wi7 wi7Var = cofVar.a;
                    wi7Var.a.b(new tc2(wi7Var, cofVar.b, cofVar.c, jabVar, cofVar.d));
                }
            }
            if (z && (str2 = qabVar.L) != null) {
                pab pabVar = (pab) qabVar.D(str2).get(Integer.valueOf(i9));
                gab gabVar2 = (gab) qabVar.t.get(Integer.valueOf(i9));
                if (pabVar != null && gabVar2 != null) {
                    qabVar.b(i9, gabVar2, pabVar);
                }
                qabVar.r();
            }
            qabVar.t();
            if (z) {
                qabVar.q();
            }
        }
    }
}
