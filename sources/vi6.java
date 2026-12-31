// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ vi6(ej6 ej6Var, String str, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        String str = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new wi6(ej6Var, jxbVar, str, tLObject));
                break;
            default:
                pm.h3(new wi6(ej6Var, jxbVar, tLObject, str));
                break;
        }
    }
}
