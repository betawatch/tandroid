// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;

    public /* synthetic */ vi6(ej6 ej6Var, byte b) {
        this.a = b;
        this.b = ej6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ej6 ej6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = ej6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        dj6 dj6Var = new dj6();
                        dj6Var.a = queryFinalized.longValue(0);
                        dj6Var.b = queryFinalized.intValue(1);
                        dj6Var.c = queryFinalized.intValue(2);
                        dj6Var.d = queryFinalized.intValue(3);
                        dj6Var.f = queryFinalized.intValue(5);
                        dj6Var.e = ej6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            pa7 pa7Var = new pa7(ej6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            dj6Var.h = pa7Var;
                            ml7.d(pa7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(dj6Var);
                        boolean y = gi3.y(dj6Var.a);
                        long j = dj6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-dj6Var.a));
                            }
                        } else if (gi3.D(j) && !arrayList4.contains(Long.valueOf(dj6Var.a))) {
                            arrayList4.add(Long.valueOf(dj6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        ej6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    ej6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    bm.f3(new tb5(ej6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    break;
                }
                break;
            case 1:
                ej6Var.J.clear();
                ej6Var.K.b();
                ej6.s();
                dv7.e().k(dv7.I4, new Object[0]);
                break;
            case 2:
                ej6Var.I = 0L;
                ej6Var.G.clear();
                ej6Var.a.b();
                ej6Var.b.clear();
                ej6Var.s = null;
                ej6Var.r(true);
                break;
            case 3:
                ej6Var.L = Boolean.FALSE;
                try {
                    ((ifd) ((so4) ej6Var.N).b).d();
                    ej6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                ej6 f = ej6.f(ej6Var.getAccountInstance().a);
                ej6Var.getNotificationCenter().a(f, 1);
                ej6Var.getNotificationCenter().a(f, 7);
                ej6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = ej6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    dj6 dj6Var2 = (dj6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = ej6Var.getMessagesController().j1(dj6Var2.a);
                    tL_messages_editMessage.id = dj6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    ej6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new wi6(ej6Var, b2));
                }
                arrayList6.clear();
                ej6Var.a.b();
                ej6Var.l(null, 2);
                ej6Var.r(true);
                bm.f3(new vi6(ej6Var, b3));
                break;
            default:
                ej6Var.a(true);
                break;
        }
    }
}
