// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class w5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ w5a(y5a y5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    xa7 xa7Var = new xa7(y5aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    xa7Var.C0 = true;
                    y5aVar.getSendMessagesHelper().j0(0L, xa7Var, true);
                }
                break;
            default:
                y5aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    xa7 xa7Var2 = (xa7) y5aVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (xa7Var2 != null) {
                        xa7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
