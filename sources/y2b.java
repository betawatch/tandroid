// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ o3b c;
    public final /* synthetic */ xjf d;

    public /* synthetic */ y2b(o3b o3bVar, long j, xjf xjfVar, byte b) {
        this.a = b;
        this.c = o3bVar;
        this.b = j;
        this.d = xjfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new n29((Object) this, (Object) tLObject, this.b, this.d, (byte) 11));
                break;
            default:
                pm.h3(new n29((Object) this, (Object) tLObject, this.b, (Object) this.d, (byte) 12));
                break;
        }
    }
}
