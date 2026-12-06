// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class zw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ zw2(nx2 nx2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = nx2Var;
        this.d = arrayList;
        this.c = hashMap;
        this.e = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.e;
        HashMap hashMap2 = this.c;
        ArrayList arrayList = this.d;
        nx2 nx2Var = this.b;
        switch (b) {
            case 0:
                nx2Var.E(hashMap2, arrayList, hashMap, true);
                nx2Var.N();
                nx2Var.getNotificationCenter().k(25, new Object[0]);
                nx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                nx2Var.E(hashMap2, arrayList, hashMap, true);
                nx2Var.N();
                nx2Var.getNotificationCenter().k(25, new Object[0]);
                nx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                nx2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                nx2Var.E(hashMap2, arrayList, hashMap, true);
                nx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                nx2Var.d0 = arrayList;
                nx2Var.e0 = hashMap2;
                nx2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ zw2(nx2 nx2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = nx2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
