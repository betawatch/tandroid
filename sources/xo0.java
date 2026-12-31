// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;
    public final /* synthetic */ yjf c;

    public /* synthetic */ xo0(yjf yjfVar, yjf yjfVar2, byte b) {
        this.a = b;
        this.b = yjfVar;
        this.c = yjfVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new ft6(jxbVar, this.b, this.c));
                break;
            default:
                pm.h3(new ic7(jxbVar, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
