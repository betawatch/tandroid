// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xua implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xua(zxa zxaVar, long j, long j2, yjf yjfVar, long j3) {
        this.b = zxaVar;
        this.c = j;
        this.d = j2;
        this.f = yjfVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                zxa zxaVar = this.b;
                zxaVar.getClass();
                pm.h3(new qva(zxaVar, (bf) obj, tLObject, this.c, this.d, this.e, jxbVar));
                break;
            default:
                pm.h3(new qva(this.b, tLObject, this.c, this.d, (yjf) obj, jxbVar, this.e));
                break;
        }
    }

    public /* synthetic */ xua(zxa zxaVar, bf bfVar, long j, long j2, long j3) {
        this.b = zxaVar;
        this.f = bfVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
