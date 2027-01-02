// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xu implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ fq7 d;

    public /* synthetic */ xu(rd7 rd7Var, long j, int i) {
        this.d = rd7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        fq7 fq7Var = this.d;
        switch (b) {
            case 0:
                pm.h3(new o87(fq7Var, (Object) tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                rd7 rd7Var = (rd7) fq7Var;
                rd7Var.q5.remove(this.b + "_" + this.c);
                if (bvbVar == null && tLObject != null) {
                    rd7Var.d4((k8d) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xu(l lVar, int i, long j) {
        this.d = lVar;
        this.c = i;
        this.b = j;
    }
}
