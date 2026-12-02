// default package

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class wp3 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wp3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((aq3) obj).handleMessage(message);
                return true;
            case 1:
                ib6 ib6Var = (ib6) obj;
                gb6 gb6Var = ib6Var.c;
                gb6Var.getClass();
                Iterator it = ib6Var.d.iterator();
                while (it.hasNext()) {
                    hb6 hb6Var = (hb6) it.next();
                    if (!hb6Var.d && hb6Var.c) {
                        jm4 f = hb6Var.b.f();
                        hb6Var.b = new z31();
                        hb6Var.c = false;
                        gb6Var.b(hb6Var.a, f);
                    }
                    amb ambVar = ib6Var.b;
                    ambVar.getClass();
                    if (ambVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                aa0 aa0Var = (aa0) obj;
                int i = message.what;
                if (i == 1) {
                    ((yib) aa0Var.g).a();
                } else if (i == 2) {
                    ((zib) aa0Var.h).a();
                } else if (i == 3) {
                    ((ajb) aa0Var.i).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((bjb) aa0Var.j).a();
                }
                return true;
        }
    }
}
