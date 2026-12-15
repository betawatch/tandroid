// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class wtb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wtb(int i, String str, VoIPService voIPService, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.c = voIPService;
        this.d = tLObject;
        this.b = i;
        this.e = str;
        this.f = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        int i = this.b;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                aub aubVar = (aub) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ro6 ro6Var = (ro6) obj2;
                ro6 ro6Var2 = (ro6) obj;
                ArrayList arrayList2 = aubVar.o;
                ro6 ro6Var3 = aubVar.i;
                ro6 ro6Var4 = aubVar.h;
                ArrayList arrayList3 = aubVar.g;
                if (i == aubVar.c) {
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    ro6Var4.b();
                    for (int i2 = 0; i2 < ro6Var.m(); i2++) {
                        ro6Var4.k(ro6Var.j(i2), (TLRPC.User) ro6Var.n(i2));
                    }
                    ro6Var3.b();
                    for (int i3 = 0; i3 < ro6Var2.m(); i3++) {
                        ro6Var3.k(ro6Var2.j(i3), (TLRPC.Chat) ro6Var2.n(i3));
                    }
                    aubVar.e = true;
                    aubVar.f = false;
                    if (aubVar.d == 0 && !arrayList3.isEmpty()) {
                        aubVar.d = ((Long) arrayList3.get(0)).longValue();
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList2);
                    arrayList2.clear();
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        xtb xtbVar = (xtb) arrayList4.get(i4);
                        aubVar.c(xtbVar.a, xtbVar.b);
                    }
                    break;
                }
                break;
            case 1:
                ((VoIPService) obj4).lambda$startConferenceGroupCall$36((TLObject) obj3, i, (String) obj2, (TLRPC.TL_error) obj);
                break;
            default:
                ad0 ad0Var = (ad0) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ((int[]) obj4)[0] = i;
                ad0Var.q(user);
                ((mf0) obj).g(user, ad0Var);
                break;
        }
    }

    public /* synthetic */ wtb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
