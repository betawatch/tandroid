// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class vw2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vw2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ix2 ix2Var = (ix2) obj;
                ArrayList arrayList = ix2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    int i = 0;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        ix2Var.h = true;
                        if (!arrayList.isEmpty() && ix2Var.r) {
                            ix2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        ix2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        ix2Var.getUserConfig().u(false);
                        pl.e3(new mw2(ix2Var, (byte) 7));
                        if (e21.a) {
                            ef4.b("load contacts don't change");
                            break;
                        }
                    } else {
                        ix2Var.getUserConfig().h = contacts_contacts.saved_count;
                        ix2Var.getUserConfig().u(false);
                        pl.e3(new xw2(ix2Var, contacts_contacts.users, i, contacts_contacts.contacts, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                gh6 gh6Var = (gh6) obj;
                if (tLObject != null) {
                    pl.e3(new kg2(gh6Var, tLObject, this.b, (byte) 28));
                    break;
                }
                break;
            case 2:
                uh6 uh6Var = (uh6) obj;
                if (tL_error == null) {
                    pl.e3(new kg2(uh6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                pl.e3(new ku6(obj, (Object) tLObject, this.b, (byte) 24));
                break;
            case 4:
                p4a p4aVar = (p4a) obj;
                if (j != 0) {
                    p4aVar.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 5:
                kea keaVar = (kea) obj;
                if (tL_error == null) {
                    keaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    keaVar.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 6:
                pl.e3(new tcb((mdb) obj, this.b, tLObject, (byte) 0));
                break;
            default:
                e6c e6cVar = (e6c) obj;
                e6cVar.getClass();
                pl.e3(new tcb(e6cVar, this.b, tLObject, (byte) 7));
                break;
        }
    }
}
