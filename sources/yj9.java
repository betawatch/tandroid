// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yj9 extends ak9 implements s83 {
    public final f7a f;

    public yj9(ur4 ur4Var, cu5 cu5Var, f7a f7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ur4Var, cu5Var, f7aVar, arrayList, arrayList2, arrayList3);
        this.f = f7aVar;
    }

    @Override // s83
    public final long I(long j, long j2) {
        return this.f.g(j, j2);
    }

    @Override // s83
    public final boolean R() {
        return this.f.j();
    }

    @Override // s83
    public final long U() {
        return this.f.d;
    }

    @Override // s83
    public final long X(long j) {
        return this.f.e(j);
    }

    @Override // s83
    public final long Z(long j, long j2) {
        return this.f.c(j, j2);
    }

    @Override // s83
    public final long e(long j) {
        return this.f.h(j);
    }

    @Override // s83
    public final long j(long j, long j2) {
        return this.f.f(j, j2);
    }

    @Override // s83
    public final long r(long j, long j2) {
        return this.f.d(j, j2);
    }

    @Override // s83
    public final long u(long j, long j2) {
        f7a f7aVar = this.f;
        if (f7aVar.f != null) {
            return -9223372036854775807L;
        }
        long c = f7aVar.c(j, j2) + f7aVar.d(j, j2);
        return (f7aVar.f(c, j) + f7aVar.h(c)) - f7aVar.i;
    }

    @Override // s83
    public final ua9 v(long j) {
        return this.f.i(this, j);
    }

    @Override // ak9
    public final s83 b() {
        return this;
    }
}
