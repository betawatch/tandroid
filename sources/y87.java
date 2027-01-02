// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class y87 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;

    public /* synthetic */ y87(rd7 rd7Var, byte b) {
        this.a = b;
        this.b = rd7Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new f97(rd7Var, (ufd) obj2, (byte) 0));
                break;
            case 1:
                tfd tfdVar = (tfd) obj;
                if (tfdVar instanceof ufd) {
                    rd7Var.j5((ufd) tfdVar);
                    break;
                }
                break;
            case 2:
                k8d k8dVar = (k8d) obj;
                if (k8dVar != null) {
                    rd7Var.d4(k8dVar, false);
                }
                pm.h3(new i87(rd7Var, (byte) 26));
                break;
            case 3:
                k8d k8dVar2 = (k8d) obj;
                if (k8dVar2 != null) {
                    rd7Var.d4(k8dVar2, false);
                }
                pm.h3(new i87(rd7Var, (byte) 25));
                break;
            case 4:
                tfd tfdVar2 = (tfd) obj;
                if (tfdVar2 instanceof ufd) {
                    rd7Var.j5((ufd) tfdVar2);
                    break;
                }
                break;
            case 5:
                pmd pmdVar = (pmd) obj;
                if (pmdVar != null) {
                    rd7Var.u5 = pmdVar;
                }
                ArrayList arrayList = rd7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((xjf) obj3).a(Boolean.valueOf(rd7Var.u5 instanceof qmd));
                }
                rd7Var.t5 = null;
                break;
            default:
                k8d k8dVar3 = (k8d) obj;
                if (k8dVar3 != null) {
                    rd7Var.d4(k8dVar3, false);
                    break;
                }
                break;
        }
    }
}
