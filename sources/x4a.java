// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class x4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih0 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ TLObject n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ int s;

    public /* synthetic */ x4a(rd7 rd7Var, w8d w8dVar, int i, boolean z, x8d x8dVar, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = rd7Var;
        this.f = w8dVar;
        this.e = i;
        this.d = z;
        this.n = x8dVar;
        this.c = arrayList;
        this.r = hashMap;
        this.s = i2;
        this.h = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        TLObject tLObject = this.n;
        TLObject tLObject2 = this.f;
        ih0 ih0Var = this.b;
        switch (b) {
            case 0:
                u6a u6aVar = (u6a) ih0Var;
                u6aVar.getMessagesStorage().a.b(new x4a(u6aVar, this.c, this.d ? 1 : 0, this.e, (a9c) tLObject2, this.h ? 1 : 0, (a9c) tLObject, (n57) obj, this.s, (byte) 1));
                break;
            case 1:
                u6a u6aVar2 = (u6a) ih0Var;
                hg7 messagesStorage = u6aVar2.getMessagesStorage();
                ArrayList arrayList = this.c;
                boolean z = this.d;
                messagesStorage.p1(arrayList, true, false, false, 0, false, z ? 1 : 0, 0L);
                pm.h3(new h5a(u6aVar2, this.e, (a9c) tLObject2, this.h ? 1 : 0, z ? 1 : 0, (a9c) tLObject, (n57) obj, this.s));
                break;
            default:
                rd7 rd7Var = (rd7) ih0Var;
                w8d w8dVar = (w8d) tLObject2;
                x8d x8dVar = (x8d) tLObject;
                HashMap hashMap = (HashMap) obj;
                xj6 xj6Var = rd7Var.g1;
                LongSparseIntArray longSparseIntArray = rd7Var.C0;
                if (System.currentTimeMillis() - rd7Var.n1.get(w8dVar.id, 0L) > (w8dVar.bot ? 5000 : 60000)) {
                    rd7Var.i3(w8dVar, this.e, this.d, null);
                }
                if (x8dVar != null) {
                    if (xj6Var.f(w8dVar.id) == null) {
                        xj6Var.k(w8dVar.id, x8dVar);
                        rd7Var.o4.X(w8dVar.id);
                        nva.v(rd7Var.currentAccount, false).N(x8dVar);
                        int indexOfKey = longSparseIntArray.indexOfKey(w8dVar.id);
                        if (x8dVar.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(w8dVar.id, 1);
                                rd7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            rd7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    rd7Var.getNotificationCenter().k(70, Long.valueOf(w8dVar.id), x8dVar);
                }
                rd7Var.getNotificationCenter().k(71, Long.valueOf(w8dVar.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x4a(u6a u6aVar, ArrayList arrayList, int i, int i2, a9c a9cVar, int i3, a9c a9cVar2, n57 n57Var, int i4, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = a9cVar;
        this.h = i3;
        this.n = a9cVar2;
        this.r = n57Var;
        this.s = i4;
    }
}
