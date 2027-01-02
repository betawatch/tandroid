// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class we6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df6 b;

    public /* synthetic */ we6(df6 df6Var, byte b) {
        this.a = b;
        this.b = df6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                if (bvbVar == null) {
                    df6Var.getMessagesController().d4((k8d) tLObject, false);
                    break;
                }
                break;
            case 1:
                if (bvbVar == null) {
                    df6Var.getMessagesController().d4((k8d) tLObject, false);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof bld)) {
                    df6Var.getClass();
                    break;
                } else {
                    bld bldVar = (bld) tLObject;
                    df6Var.getMessagesController().b4(bldVar.pts, -1, bldVar.pts_count);
                    break;
                }
        }
    }
}
