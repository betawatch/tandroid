// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zs2 implements cfa {
    public final cfa a;
    public final rs5 b;

    public zs2(cfa cfaVar, List list) {
        this.a = cfaVar;
        this.b = rs5.q(list);
    }

    @Override // cfa
    public final long e() {
        return this.a.e();
    }

    @Override // cfa
    public final boolean f() {
        return this.a.f();
    }

    @Override // cfa
    public final boolean r(if6 if6Var) {
        return this.a.r(if6Var);
    }

    @Override // cfa
    public final long s() {
        return this.a.s();
    }

    @Override // cfa
    public final void t(long j) {
        this.a.t(j);
    }
}
