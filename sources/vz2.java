// default package

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class vz2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vz2(Object obj, Collator collator, byte b) {
        this.a = b;
        this.c = obj;
        this.b = collator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Collator collator = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                j03 j03Var = (j03) obj3;
                return collator.compare(uwc.k(j03Var.getMessagesController().a2(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), uwc.k(j03Var.getMessagesController().a2(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                mv6 mv6Var = (mv6) obj3;
                return collator.compare(uwc.k((TLRPC.User) mv6Var.f(((TLRPC.TL_contact) obj).user_id), true), uwc.k((TLRPC.User) mv6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
