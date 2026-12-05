// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wpb extends aqb {
    public int d;

    @Override // aqb
    public final int a(jqb jqbVar, cqb cqbVar, vpb vpbVar, int i, boolean z) {
        return Math.max(0, this.a - vpbVar.a(cqbVar, i));
    }

    @Override // aqb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // aqb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // aqb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
