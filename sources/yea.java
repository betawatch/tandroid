// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class yea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bfa b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ yea(bfa bfaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = bfaVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        bfa bfaVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    qh7 qh7Var = new qh7(bfaVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    qh7Var.C0 = true;
                    bfaVar.getSendMessagesHelper().j0(0L, qh7Var, true);
                }
                break;
            default:
                bfaVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qh7 qh7Var2 = (qh7) bfaVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (qh7Var2 != null) {
                        qh7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
