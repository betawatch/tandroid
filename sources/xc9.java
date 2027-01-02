// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd9 b;
    public final /* synthetic */ sx4 c;

    public /* synthetic */ xc9(zd9 zd9Var, sx4 sx4Var, byte b) {
        this.a = b;
        this.b = zd9Var;
        this.c = sx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sx4 sx4Var = this.c;
        zd9 zd9Var = this.b;
        switch (b) {
            case 0:
                zd9Var.getClass();
                ArrayList arrayList = new ArrayList();
                pd9 pd9Var = zd9Var.d;
                ArrayList arrayList2 = pd9Var.h;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    swc swcVar = (swc) obj;
                    dsb dsbVar = swcVar.document;
                    if (dsbVar != null) {
                        px4 px4Var = new px4();
                        long j = dsbVar.id;
                        px4Var.a = j;
                        px4Var.b = swcVar.name;
                        px4Var.e = dsbVar;
                        Integer num = (Integer) pd9Var.p.get(Long.valueOf(j));
                        px4Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        px4Var.g = bta.z1(swcVar.rarity, numArr);
                        px4Var.h = numArr[0];
                        arrayList.add(px4Var);
                    }
                }
                sx4Var.D0(arrayList);
                break;
            default:
                sx4Var.D0(zd9Var.h0());
                break;
        }
    }
}
