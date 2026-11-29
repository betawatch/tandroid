// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class xp3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xp3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bq3) obj).handleMessage(message);
                return true;
            case 1:
                ca6 ca6Var = (ca6) obj;
                aa6 aa6Var = ca6Var.c;
                aa6Var.getClass();
                Iterator it = ca6Var.d.iterator();
                while (it.hasNext()) {
                    ba6 ba6Var = (ba6) it.next();
                    if (!ba6Var.d && ba6Var.c) {
                        pl4 g = ba6Var.b.g();
                        ba6Var.b = new n41();
                        ba6Var.c = false;
                        aa6Var.e(ba6Var.a, g);
                    }
                    xjb xjbVar = ca6Var.b;
                    xjbVar.getClass();
                    if (xjbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                qa0 qa0Var = (qa0) obj;
                int i = message.what;
                if (i == 1) {
                    ((vgb) qa0Var.g).a();
                } else if (i == 2) {
                    ((wgb) qa0Var.h).a();
                } else if (i == 3) {
                    ((xgb) qa0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((ygb) qa0Var.j).a();
                }
                return true;
        }
    }
}
