// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ze6(df6 df6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = df6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = df6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    cf6 cf6Var = (cf6) arrayList2.get(i);
                    df6Var.a.k(cf6Var.a, cf6Var);
                }
                pm.h3(new ze6(df6Var, arrayList, (byte) 1));
                break;
            default:
                df6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    cf6 cf6Var2 = (cf6) arrayList.get(i2);
                    df6Var.N.k(cf6Var2.a, cf6Var2);
                }
                df6.q();
                jq7.e().k(jq7.M4, new Object[0]);
                break;
        }
    }
}
