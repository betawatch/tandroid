// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class xq3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((br3) obj).handleMessage(message);
                return true;
            case 1:
                sc6 sc6Var = (sc6) obj;
                qc6 qc6Var = sc6Var.c;
                qc6Var.getClass();
                Iterator it = sc6Var.d.iterator();
                while (it.hasNext()) {
                    rc6 rc6Var = (rc6) it.next();
                    if (!rc6Var.d && rc6Var.c) {
                        on4 g = rc6Var.b.g();
                        rc6Var.b = new r41();
                        rc6Var.c = false;
                        qc6Var.f(rc6Var.a, g);
                    }
                    oob oobVar = sc6Var.b;
                    oobVar.getClass();
                    if (oobVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                ta0 ta0Var = (ta0) obj;
                int i = message.what;
                if (i == 1) {
                    ((mlb) ta0Var.g).a();
                } else if (i == 2) {
                    ((nlb) ta0Var.h).a();
                } else if (i == 3) {
                    ((olb) ta0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((plb) ta0Var.j).a();
                }
                return true;
        }
    }
}
