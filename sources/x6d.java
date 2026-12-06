// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class x6d implements RequestTimeDelegate {
    public final /* synthetic */ z6d a;
    public final /* synthetic */ y6d b;

    public /* synthetic */ x6d(z6d z6dVar, y6d y6dVar) {
        this.a = z6dVar;
        this.b = y6dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        ul.e3(new cdb((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
