// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wn7 implements w6a {
    public final long a;
    public final xn7[] b;
    public final int c;

    public wn7(long j, xn7[] xn7VarArr, int i) {
        this.a = j;
        this.b = xn7VarArr;
        this.c = i;
    }

    @Override // w6a
    public final boolean c() {
        return true;
    }

    @Override // w6a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // w6a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v6a f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        xn7[] xn7VarArr = this.b;
        int length = xn7VarArr.length;
        y6a y6aVar = y6a.c;
        if (length == 0) {
            return new v6a(y6aVar, y6aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            kac kacVar = xn7VarArr[i2].b;
            int a = kacVar.a(j);
            if (a == -1) {
                a = kacVar.b(j);
            }
            long[] jArr = kacVar.c;
            long[] jArr2 = kacVar.f;
            if (a == -1) {
                return new v6a(y6aVar, y6aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < kacVar.b - 1 && (b = kacVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < xn7VarArr.length; i++) {
                    if (i != i2) {
                        kac kacVar2 = xn7VarArr[i].b;
                        long[] jArr3 = kacVar2.c;
                        int a2 = kacVar2.a(j3);
                        if (a2 == -1) {
                            a2 = kacVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = kacVar2.a(j5);
                            if (a3 == -1) {
                                a3 = kacVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                y6a y6aVar2 = new y6a(j3, j6);
                return j5 != -9223372036854775807L ? new v6a(y6aVar2, y6aVar2) : new v6a(y6aVar2, new y6a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < xn7VarArr.length) {
        }
        y6a y6aVar22 = new y6a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // w6a
    public final long h() {
        return this.a;
    }
}
