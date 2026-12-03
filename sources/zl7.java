// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zl7 implements k4a {
    public final long a;
    public final am7[] b;
    public final int c;

    public zl7(long j, am7[] am7VarArr, int i) {
        this.a = j;
        this.b = am7VarArr;
        this.c = i;
    }

    @Override // k4a
    public final boolean c() {
        return true;
    }

    @Override // k4a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // k4a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j4a e(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        am7[] am7VarArr = this.b;
        int length = am7VarArr.length;
        m4a m4aVar = m4a.c;
        if (length == 0) {
            return new j4a(m4aVar, m4aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            w7c w7cVar = am7VarArr[i2].b;
            int a = w7cVar.a(j);
            if (a == -1) {
                a = w7cVar.b(j);
            }
            long[] jArr = w7cVar.c;
            long[] jArr2 = w7cVar.f;
            if (a == -1) {
                return new j4a(m4aVar, m4aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < w7cVar.b - 1 && (b = w7cVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < am7VarArr.length; i++) {
                    if (i != i2) {
                        w7c w7cVar2 = am7VarArr[i].b;
                        long[] jArr3 = w7cVar2.c;
                        int a2 = w7cVar2.a(j3);
                        if (a2 == -1) {
                            a2 = w7cVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = w7cVar2.a(j5);
                            if (a3 == -1) {
                                a3 = w7cVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                m4a m4aVar2 = new m4a(j3, j6);
                return j5 != -9223372036854775807L ? new j4a(m4aVar2, m4aVar2) : new j4a(m4aVar2, new m4a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < am7VarArr.length) {
        }
        m4a m4aVar22 = new m4a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // k4a
    public final long h() {
        return this.a;
    }
}
