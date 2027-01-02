// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class yq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr3 b;
    public final /* synthetic */ dsb c;
    public final /* synthetic */ n57 d;

    public /* synthetic */ yq3(cr3 cr3Var, dsb dsbVar, n57 n57Var, byte b) {
        this.a = b;
        this.b = cr3Var;
        this.c = dsbVar;
        this.d = n57Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        dsb I0;
        dsb I02;
        byte b2 = this.a;
        n57 n57Var = this.d;
        dsb dsbVar = this.c;
        cr3 cr3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = cr3Var.L;
                ArrayList arrayList2 = cr3Var.K;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        n57 n57Var2 = (n57) arrayList.get(i);
                        if (n57Var2 == null || (I02 = n57Var2.I0()) == null || I02.id != dsbVar.id) {
                            i++;
                        } else {
                            b = 1;
                        }
                    } else {
                        b = 0;
                    }
                }
                if (b == 0) {
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        n57 n57Var3 = (n57) arrayList2.get(i2);
                        if (n57Var3 != null && (I0 = n57Var3.I0()) != null && I0.id == dsbVar.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, n57Var);
                                cr3Var.getMessagesStorage().a.b(new wq3(cr3Var, n57Var, (byte) 2));
                            }
                            cr3Var.getNotificationCenter().k(jq7.k5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                cr3Var.getNotificationCenter().k(jq7.k5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = cr3Var.L;
                ArrayList arrayList4 = cr3Var.K;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((n57) arrayList4.get(i3)).I0() != null && ((n57) arrayList4.get(i3)).I0().id == dsbVar.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, n57Var);
                                cr3Var.M.put(n57Var.j1(), n57Var);
                                zq3 zq3Var = cr3Var.W;
                                pm.r(zq3Var);
                                pm.i3(zq3Var, 60000L);
                            } else if (((n57) arrayList3.get(i4)).I0() == null || ((n57) arrayList3.get(i4)).I0().id != dsbVar.id) {
                                i4++;
                            }
                        }
                        cr3Var.getNotificationCenter().k(jq7.k5, new Object[0]);
                        cr3Var.getMessagesStorage().a.b(new wq3(cr3Var, n57Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
