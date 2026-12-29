// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ vk6(zk6 zk6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zk6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = zk6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    yk6 yk6Var = (yk6) arrayList2.get(i);
                    zk6Var.a.k(yk6Var.a, yk6Var);
                }
                nm.h3(new vk6(zk6Var, arrayList, (byte) 1));
                break;
            default:
                zk6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    yk6 yk6Var2 = (yk6) arrayList.get(i2);
                    zk6Var.N.k(yk6Var2.a, yk6Var2);
                }
                zk6.q();
                ex7.e().k(ex7.M4, new Object[0]);
                break;
        }
    }
}
