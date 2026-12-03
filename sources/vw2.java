// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class vw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ vw2(jx2 jx2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = jx2Var;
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
        jx2 jx2Var = this.b;
        switch (b) {
            case 0:
                jx2Var.E(hashMap2, arrayList, hashMap, true);
                jx2Var.N();
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                jx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 1:
                jx2Var.E(hashMap2, arrayList, hashMap, true);
                jx2Var.N();
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                jx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            case 2:
                jx2Var.E(hashMap2, arrayList, hashMap, true);
                break;
            case 3:
                jx2Var.E(hashMap2, arrayList, hashMap, true);
                jx2Var.getNotificationCenter().k(26, new Object[0]);
                break;
            default:
                jx2Var.d0 = arrayList;
                jx2Var.e0 = hashMap2;
                jx2Var.c0 = hashMap;
                break;
        }
    }

    public /* synthetic */ vw2(jx2 jx2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = jx2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
