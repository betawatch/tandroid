// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ye6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df6 b;
    public final /* synthetic */ cf6 c;

    public /* synthetic */ ye6(df6 df6Var, cf6 cf6Var, byte b) {
        this.a = b;
        this.b = df6Var;
        this.c = cf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cf6 cf6Var = this.c;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = df6Var.M;
                arrayList.remove(cf6Var);
                df6Var.N.l(cf6Var.a);
                if (arrayList.isEmpty()) {
                    df6.s();
                }
                jq7.e().k(jq7.M4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = df6Var.M;
                arrayList2.remove(cf6Var);
                df6Var.N.l(cf6Var.a);
                if (arrayList2.isEmpty()) {
                    df6.s();
                }
                jq7.e().k(jq7.M4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = df6Var.M;
                arrayList3.remove(cf6Var);
                df6Var.N.l(cf6Var.a);
                if (arrayList3.isEmpty()) {
                    df6.s();
                }
                jq7.e().k(jq7.M4, new Object[0]);
                break;
        }
    }
}
