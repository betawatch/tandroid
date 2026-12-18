// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xjd implements RequestTimeDelegate {
    public final /* synthetic */ zjd a;
    public final /* synthetic */ yjd b;

    public /* synthetic */ xjd(zjd zjdVar, yjd yjdVar) {
        this.a = zjdVar;
        this.b = yjdVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        cm.f3(new exa((Object) this.a, (Object) this.b, j, (byte) 20));
    }
}
