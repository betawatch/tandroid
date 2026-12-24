// default package

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zqb implements et3 {
    public final /* synthetic */ qrb a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long[] c;
    public final /* synthetic */ hrb d;
    public final /* synthetic */ long[] e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ int h;

    public /* synthetic */ zqb(qrb qrbVar, int i, long[] jArr, hrb hrbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = qrbVar;
        this.b = i;
        this.c = jArr;
        this.d = hrbVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override // et3
    public final void a(String str, int[] iArr, boolean z) {
        int i;
        int i2;
        int[] iArr2 = iArr;
        qrb qrbVar = this.a;
        HashMap hashMap = qrbVar.u;
        if (qrbVar.i) {
            return;
        }
        if (this.b == qrbVar.h) {
            qrbVar.v();
            long j = this.c[0];
            if (j != Long.MAX_VALUE) {
                qrbVar.v = Math.min(qrbVar.v, Math.max(j, 1L));
            }
            hrb hrbVar = this.d;
            if (str == null) {
                qrbVar.I = null;
                qrbVar.o = null;
                qrbVar.A = false;
                if (qrbVar.B) {
                    hrbVar.c = true;
                    qrbVar.o();
                    return;
                }
                qrbVar.z = false;
                lrb lrbVar = qrbVar.E;
                if (lrbVar != null) {
                    lrbVar.B();
                    return;
                }
                return;
            }
            qrbVar.B = true;
            long[] jArr = this.e;
            long j2 = jArr[0];
            if (j2 >= qrbVar.v) {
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
            hrbVar.a = sb.toString();
            hrbVar.b = Arrays.copyOf(iArr3, i3);
            if (z) {
                long j6 = jArr[0];
                long j7 = qrbVar.v;
                int i9 = this.h;
                if (j6 < j7) {
                    hashMap.put(Integer.valueOf(i9 + 1), Long.valueOf(jArr[0]));
                }
                hrbVar.c = true;
                qrbVar.I = null;
                qrbVar.o = null;
                qrbVar.A = false;
                qrbVar.m = -1;
                if (qrbVar.q != null) {
                    krb krbVar = new krb();
                    krbVar.a = i9;
                    krbVar.b = qrbVar.n();
                    Long l = (Long) hashMap.get(Integer.valueOf(i9));
                    Long l2 = (Long) hashMap.get(Integer.valueOf(i9 + 1));
                    krbVar.c = l != null ? l.longValue() : -1L;
                    krbVar.d = l2 != null ? l2.longValue() : -1L;
                    long j8 = qrbVar.v;
                    krbVar.e = j8 != Long.MAX_VALUE ? j8 : -1L;
                    krbVar.f = hrbVar.a;
                    krbVar.g = hrbVar.b;
                    n2d n2dVar = qrbVar.q;
                    et7 et7Var = n2dVar.a;
                    et7Var.a.b(new tg2(et7Var, n2dVar.b, n2dVar.c, krbVar, n2dVar.d));
                }
            }
            qrbVar.q();
            if (z) {
                qrbVar.o();
            }
        }
    }
}
