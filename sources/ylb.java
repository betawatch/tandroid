// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ylb extends tb3 implements rlb {
    public rlb a;
    public long b;

    @Override // tb3, v11
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // rlb
    public final int h(long j) {
        rlb rlbVar = this.a;
        rlbVar.getClass();
        return rlbVar.h(j - this.b);
    }

    @Override // rlb
    public final long k(int i) {
        rlb rlbVar = this.a;
        rlbVar.getClass();
        return rlbVar.k(i) + this.b;
    }

    @Override // rlb
    public final List p(long j) {
        rlb rlbVar = this.a;
        rlbVar.getClass();
        return rlbVar.p(j - this.b);
    }

    @Override // rlb
    public final int y() {
        rlb rlbVar = this.a;
        rlbVar.getClass();
        return rlbVar.y();
    }
}
