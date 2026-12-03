// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ww2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ww2(Object obj, long j, byte b) {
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
                jx2 jx2Var = (jx2) obj;
                ArrayList arrayList = jx2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    int i = 0;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        jx2Var.h = true;
                        if (!arrayList.isEmpty() && jx2Var.r) {
                            jx2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        jx2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        jx2Var.getUserConfig().u(false);
                        pl.e3(new nw2(jx2Var, (byte) 7));
                        if (e21.a) {
                            ve4.b("load contacts don't change");
                            break;
                        }
                    } else {
                        jx2Var.getUserConfig().h = contacts_contacts.saved_count;
                        jx2Var.getUserConfig().u(false);
                        pl.e3(new yw2(jx2Var, contacts_contacts.users, i, contacts_contacts.contacts, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                wg6 wg6Var = (wg6) obj;
                if (tLObject != null) {
                    pl.e3(new lg2(wg6Var, tLObject, this.b, (byte) 28));
                    break;
                }
                break;
            case 2:
                kh6 kh6Var = (kh6) obj;
                if (tL_error == null) {
                    pl.e3(new lg2(kh6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                pl.e3(new au6(obj, (Object) tLObject, this.b, (byte) 24));
                break;
            case 4:
                h3a h3aVar = (h3a) obj;
                if (j != 0) {
                    h3aVar.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 5:
                dda ddaVar = (dda) obj;
                if (tL_error == null) {
                    ddaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ddaVar.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 6:
                pl.e3(new ebb((xbb) obj, this.b, tLObject, (byte) 0));
                break;
            default:
                q4c q4cVar = (q4c) obj;
                q4cVar.getClass();
                pl.e3(new ebb(q4cVar, this.b, tLObject, (byte) 7));
                break;
        }
    }
}
