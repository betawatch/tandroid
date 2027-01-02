// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ efb c;
    public final /* synthetic */ w8d d;

    public /* synthetic */ zo1(ku1 ku1Var, efb efbVar, w8d w8dVar, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = efbVar;
        this.d = w8dVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        w8d w8dVar = this.d;
        efb efbVar = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new ep1(ku1Var, efbVar, bvbVar, w8dVar));
                break;
            default:
                pm.h3(new ep1(ku1Var, bvbVar, efbVar, w8dVar));
                break;
        }
    }
}
