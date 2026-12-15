// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class vob extends pc3 implements oob {
    public oob a;
    public long b;

    @Override // oob
    public final int b(long j) {
        oob oobVar = this.a;
        oobVar.getClass();
        return oobVar.b(j - this.b);
    }

    @Override // pc3, f21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // oob
    public final long d(int i) {
        oob oobVar = this.a;
        oobVar.getClass();
        return oobVar.d(i) + this.b;
    }

    @Override // oob
    public final List g(long j) {
        oob oobVar = this.a;
        oobVar.getClass();
        return oobVar.g(j - this.b);
    }

    @Override // oob
    public final int h() {
        oob oobVar = this.a;
        oobVar.getClass();
        return oobVar.h();
    }
}
