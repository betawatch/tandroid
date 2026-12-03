// default package

import android.util.Log;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y6d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r1.l != false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        z6d z6dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c7d.s((z6d) obj);
                return;
            case 1:
                b7d b7dVar = (b7d) obj;
                int i = b7dVar.a;
                long j = b7dVar.c;
                for (z6d z6dVar2 : c7d.a.values()) {
                    if (z6dVar2.b == i && !z6dVar2.k && z6dVar2.z != 0) {
                        if (j != 0) {
                            z6dVar = (z6dVar2.o && z6dVar2.n == j) ? z6dVar2 : null;
                        } else if (z6dVar2.l == b7dVar.b && z6dVar2.d > 0) {
                        }
                        if (z6dVar != null) {
                            c7d.F();
                            return;
                        }
                        int i2 = z6dVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = ah7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = b7dVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = ah7.s1(i2).j1(z6dVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = z6dVar.d;
                            tL_messages_getWidgetPublicData2.hash = b7dVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        b7dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new iv9(b7dVar, (byte) 28));
                        return;
                    }
                }
                if (z6dVar != null) {
                }
                break;
            case 2:
                f7d f7dVar = (f7d) obj;
                synchronized (f7dVar.E.a) {
                    if (!f7dVar.n && f7dVar.e <= 0) {
                        if (f7dVar.E.s() <= 1) {
                            x xVar = f7dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        f7dVar.E.p(f7dVar);
                        f7dVar.E.w();
                        return;
                    }
                    return;
                }
            case 3:
                v9d v9dVar = (v9d) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + v9dVar.a.getAction() + " finishing.");
                v9dVar.b.trySetResult(null);
                return;
            default:
                hea heaVar = (hea) obj;
                ((nx9) heaVar.d).f(new dzb(heaVar, (byte) 27));
                return;
        }
    }
}
