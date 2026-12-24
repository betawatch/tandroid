// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class wz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j03 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ wz2(j03 j03Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = j03Var;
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
        j03 j03Var = this.b;
        switch (b) {
            case 0:
                j03Var.E(hashMap2, arrayList, hashMap, true);
                j03Var.N();
                j03Var.getNotificationCenter().k(25, new Object[0]);
                j03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                j03Var.E(hashMap2, arrayList, hashMap, true);
                j03Var.N();
                j03Var.getNotificationCenter().k(25, new Object[0]);
                j03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                j03Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                j03Var.E(hashMap2, arrayList, hashMap, true);
                j03Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                j03Var.g0 = arrayList;
                j03Var.h0 = hashMap2;
                j03Var.f0 = hashMap;
                break;
        }
    }

    public /* synthetic */ wz2(j03 j03Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = j03Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
