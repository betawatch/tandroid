// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ymb extends bc3 implements rmb {
    public rmb a;
    public long b;

    @Override // bc3, f21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // rmb
    public final int g(long j) {
        rmb rmbVar = this.a;
        rmbVar.getClass();
        return rmbVar.g(j - this.b);
    }

    @Override // rmb
    public final long i(int i) {
        rmb rmbVar = this.a;
        rmbVar.getClass();
        return rmbVar.i(i) + this.b;
    }

    @Override // rmb
    public final List n(long j) {
        rmb rmbVar = this.a;
        rmbVar.getClass();
        return rmbVar.n(j - this.b);
    }

    @Override // rmb
    public final int s() {
        rmb rmbVar = this.a;
        rmbVar.getClass();
        return rmbVar.s();
    }
}
