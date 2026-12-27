// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xu7 implements bga {
    public final long a;
    public final yu7[] b;
    public final int c;

    public xu7(long j, yu7[] yu7VarArr, int i) {
        this.a = j;
        this.b = yu7VarArr;
        this.c = i;
    }

    @Override // bga
    public final boolean c() {
        return true;
    }

    @Override // bga
    public final boolean d() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // bga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final aga e(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int b;
        yu7[] yu7VarArr = this.b;
        int length = yu7VarArr.length;
        dga dgaVar = dga.c;
        if (length == 0) {
            return new aga(dgaVar, dgaVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            n4e n4eVar = yu7VarArr[i2].b;
            int a = n4eVar.a(j);
            if (a == -1) {
                a = n4eVar.b(j);
            }
            long[] jArr = n4eVar.c;
            long[] jArr2 = n4eVar.f;
            if (a == -1) {
                return new aga(dgaVar, dgaVar);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < n4eVar.b - 1 && (b = n4eVar.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < yu7VarArr.length; i++) {
                    if (i != i2) {
                        n4e n4eVar2 = yu7VarArr[i].b;
                        long[] jArr3 = n4eVar2.c;
                        int a2 = n4eVar2.a(j3);
                        if (a2 == -1) {
                            a2 = n4eVar2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = n4eVar2.a(j5);
                            if (a3 == -1) {
                                a3 = n4eVar2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                dga dgaVar2 = new dga(j3, j6);
                return j5 != -9223372036854775807L ? new aga(dgaVar2, dgaVar2) : new aga(dgaVar2, new dga(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < yu7VarArr.length) {
        }
        dga dgaVar22 = new dga(j3, j62);
        return j5 != -9223372036854775807L ? new aga(dgaVar22, dgaVar22) : new aga(dgaVar22, new dga(j5, j4));
    }

    @Override // bga
    public final long h() {
        return this.a;
    }
}
