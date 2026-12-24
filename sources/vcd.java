// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vcd implements RequestTimeDelegate {
    public final /* synthetic */ xcd a;
    public final /* synthetic */ wcd b;

    public /* synthetic */ vcd(xcd xcdVar, wcd wcdVar) {
        this.a = xcdVar;
        this.b = wcdVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        bm.g3(new fhb((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
