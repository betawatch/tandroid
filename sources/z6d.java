// default package

import android.util.Log;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z6d(Object obj, byte b) {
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
        x6d x6dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a7d a7dVar = (a7d) obj;
                int i = a7dVar.a;
                long j = a7dVar.c;
                for (x6d x6dVar2 : b7d.a.values()) {
                    if (x6dVar2.b == i && !x6dVar2.k && x6dVar2.z != 0) {
                        if (j != 0) {
                            x6dVar = (x6dVar2.o && x6dVar2.n == j) ? x6dVar2 : null;
                        } else if (x6dVar2.l == a7dVar.b && x6dVar2.d > 0) {
                        }
                        if (x6dVar != null) {
                            b7d.F();
                            return;
                        }
                        int i2 = x6dVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = yg7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = a7dVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = yg7.s1(i2).j1(x6dVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = x6dVar.d;
                            tL_messages_getWidgetPublicData2.hash = a7dVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        a7dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new hv9(a7dVar, (byte) 28));
                        return;
                    }
                }
                if (x6dVar != null) {
                }
                break;
            case 1:
                e7d e7dVar = (e7d) obj;
                synchronized (e7dVar.E.a) {
                    if (!e7dVar.n && e7dVar.e <= 0) {
                        if (e7dVar.E.r() <= 1) {
                            x xVar = e7dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        e7dVar.E.o(e7dVar);
                        e7dVar.E.u();
                        return;
                    }
                    return;
                }
            case 2:
                v9d v9dVar = (v9d) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + v9dVar.a.getAction() + " finishing.");
                v9dVar.b.trySetResult(null);
                return;
            default:
                gea geaVar = (gea) obj;
                ((mx9) geaVar.d).f(new dzb(geaVar, (byte) 27));
                return;
        }
    }
}
