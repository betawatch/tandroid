// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class xzf implements RequestTimeDelegate {
    public final /* synthetic */ zzf a;
    public final /* synthetic */ yzf b;

    public /* synthetic */ xzf(zzf zzfVar, yzf yzfVar) {
        this.a = zzfVar;
        this.b = yzfVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        nm.h3(new l3a((Object) this.a, (Object) this.b, j, (byte) 21));
    }
}
