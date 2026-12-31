// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class yt6 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ tze b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ uze e;
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Cloneable h;
    public final /* synthetic */ Serializable i;

    public /* synthetic */ yt6(cw6 cw6Var, tze tzeVar, long j, bm6 bm6Var, boolean z, uze uzeVar, AtomicInteger atomicInteger, Runnable runnable) {
        this.g = cw6Var;
        this.b = tzeVar;
        this.c = j;
        this.h = bm6Var;
        this.d = z;
        this.e = uzeVar;
        this.i = atomicInteger;
        this.f = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        char c;
        byte b = this.a;
        Runnable runnable = this.f;
        Object obj = this.i;
        uze uzeVar = this.e;
        boolean z = this.d;
        Cloneable cloneable = this.h;
        tze tzeVar = this.b;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                cw6 cw6Var = (cw6) obj2;
                bm6 bm6Var = (bm6) cloneable;
                AtomicInteger atomicInteger = (AtomicInteger) obj;
                uze.a(tzeVar);
                if (jxbVar == null) {
                    pnd pndVar = (pnd) tLObject;
                    int i = 0;
                    while (true) {
                        int size = pndVar.messages.size();
                        ArrayList<fac> arrayList = pndVar.messages;
                        long j = this.c;
                        if (i < size) {
                            fac facVar = arrayList.get(i);
                            if (facVar.dialog_id == 0) {
                                facVar.dialog_id = j;
                            }
                            i++;
                        } else {
                            sq5.T(arrayList);
                            cw6Var.o(pndVar.messages, bm6Var, pndVar.users, pndVar.chats, j, false);
                            cw6Var.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                            cw6Var.Y1(bm6Var, pndVar.messages, z);
                        }
                    }
                } else {
                    uze.c(uzeVar, "messages.getMessages error: " + jxbVar.code + " " + jxbVar.text);
                }
                if (atomicInteger.decrementAndGet() == 0 && runnable != null) {
                    pm.h3(runnable);
                    break;
                }
                break;
            default:
                e9b e9bVar = (e9b) obj2;
                ArrayList arrayList2 = (ArrayList) cloneable;
                int[] iArr = (int[]) obj;
                int i2 = e9bVar.a;
                uze.a(tzeVar);
                if (tLObject != null) {
                    itd itdVar = (itd) tLObject;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        z77 z77Var = (z77) arrayList2.get(i3);
                        int i4 = 0;
                        while (true) {
                            int size2 = itdVar.stories.size();
                            long j2 = this.c;
                            if (i4 >= size2) {
                                g0d g0dVar = new g0d();
                                g0dVar.id = e9b.d(z77Var);
                                e9b.a(i2, j2, z77Var, g0dVar);
                            } else if (itdVar.stories.get(i4).id == e9b.d(z77Var)) {
                                e9b.a(i2, j2, z77Var, itdVar.stories.get(i4));
                            } else {
                                i4++;
                            }
                        }
                        if (z) {
                            e9bVar.b.a.b(new q8b(e9bVar, arrayList2, (byte) 3));
                        }
                    }
                    c = 0;
                } else {
                    c = 0;
                    if (jxbVar != null) {
                        uze.c(uzeVar, "fillMessagesWithStories: getStoriesByID error " + jxbVar.code + " " + jxbVar.text);
                    }
                }
                int i5 = iArr[c] - 1;
                iArr[c] = i5;
                if (i5 == 0) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yt6(e9b e9bVar, tze tzeVar, ArrayList arrayList, long j, boolean z, uze uzeVar, int[] iArr, Runnable runnable) {
        this.g = e9bVar;
        this.b = tzeVar;
        this.h = arrayList;
        this.c = j;
        this.d = z;
        this.e = uzeVar;
        this.i = iArr;
        this.f = runnable;
    }
}
