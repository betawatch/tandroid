// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class yfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bga b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ yfa(bga bgaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        bga bgaVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    fi7 fi7Var = new fi7(bgaVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    fi7Var.C0 = true;
                    bgaVar.getSendMessagesHelper().j0(0L, fi7Var, true);
                }
                break;
            default:
                bgaVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    fi7 fi7Var2 = (fi7) bgaVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (fi7Var2 != null) {
                        fi7Var2.Z = true;
                    }
                }
                break;
        }
    }
}
