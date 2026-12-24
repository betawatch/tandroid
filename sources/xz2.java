// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class xz2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xz2(Object obj, long j, byte b) {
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
                j03 j03Var = (j03) obj;
                ArrayList arrayList = j03Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    int i = 0;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        j03Var.h = true;
                        if (!arrayList.isEmpty() && j03Var.r) {
                            j03Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        j03Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        j03Var.getUserConfig().u(false);
                        cn.g3(new oz2(j03Var, (byte) 7));
                        if (g41.a) {
                            tk4.b("load contacts don't change");
                            break;
                        }
                    } else {
                        j03Var.getUserConfig().h = contacts_contacts.saved_count;
                        j03Var.getUserConfig().u(false);
                        cn.g3(new zz2(j03Var, contacts_contacts.users, i, contacts_contacts.contacts, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                eq6 eq6Var = (eq6) obj;
                if (tLObject != null) {
                    cn.g3(new gp6((Object) eq6Var, (Object) tLObject, this.b, (byte) 0));
                    break;
                }
                break;
            case 2:
                sq6 sq6Var = (sq6) obj;
                if (tL_error == null) {
                    cn.g3(new ij2(sq6Var, this.b, tLObject, (byte) 1));
                    break;
                }
                break;
            case 3:
                cn.g3(new gp6(obj, (Object) tLObject, this.b, (byte) 29));
                break;
            case 4:
                bga bgaVar = (bga) obj;
                if (j != 0) {
                    bgaVar.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 5:
                eqa eqaVar = (eqa) obj;
                if (tL_error == null) {
                    eqaVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    eqaVar.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 6:
                cn.g3(new wya((upb) obj, this.b, tLObject, (byte) 5));
                break;
            default:
                qjc qjcVar = (qjc) obj;
                qjcVar.getClass();
                cn.g3(new wya(qjcVar, this.b, tLObject, (byte) 12));
                break;
        }
    }
}
