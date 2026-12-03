// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yl7 implements j4a {
    public final long a;
    public final zl7[] b;
    public final int c;

    public yl7(long j, zl7[] zl7VarArr, int i) {
        this.a = j;
        this.b = zl7VarArr;
        this.c = i;
    }

    @Override // j4a
    public final boolean c() {
        return true;
    }

    @Override // j4a
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // j4a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i4a e(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        zl7[] zl7VarArr = this.b;
        int length = zl7VarArr.length;
        l4a l4aVar = l4a.c;
        if (length == 0) {
            return new i4a(l4aVar, l4aVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            v7c v7cVar = zl7VarArr[i2].b;
            int a = v7cVar.a(j);
            if (a == -1) {
                a = v7cVar.b(j);
            }
            long[] jArr = v7cVar.c;
            long[] jArr2 = v7cVar.f;
            if (a == -1) {
                return new i4a(l4aVar, l4aVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < v7cVar.b - 1 && (b = v7cVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < zl7VarArr.length; i++) {
                    if (i != i2) {
                        v7c v7cVar2 = zl7VarArr[i].b;
                        long[] jArr3 = v7cVar2.c;
                        int a2 = v7cVar2.a(j3);
                        if (a2 == -1) {
                            a2 = v7cVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = v7cVar2.a(j5);
                            if (a3 == -1) {
                                a3 = v7cVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                l4a l4aVar2 = new l4a(j3, j6);
                return j5 != -9223372036854775807L ? new i4a(l4aVar2, l4aVar2) : new i4a(l4aVar2, new l4a(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < zl7VarArr.length) {
        }
        l4a l4aVar22 = new l4a(j3, j62);
        if (j5 != -9223372036854775807L) {
        }
    }

    @Override // j4a
    public final long h() {
        return this.a;
    }
}
