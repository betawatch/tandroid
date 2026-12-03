// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class zg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ zg6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                ih6 ih6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = ih6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        hh6 hh6Var = new hh6();
                        hh6Var.a = queryFinalized.longValue(0);
                        hh6Var.b = queryFinalized.intValue(1);
                        hh6Var.c = queryFinalized.intValue(2);
                        hh6Var.d = queryFinalized.intValue(3);
                        hh6Var.f = queryFinalized.intValue(5);
                        hh6Var.e = ih6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            s87 s87Var = new s87(ih6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            hh6Var.h = s87Var;
                            oj7.d(s87Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(hh6Var);
                        boolean y = uh3.y(hh6Var.a);
                        long j = hh6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-hh6Var.a));
                            }
                        } else if (uh3.D(j) && !arrayList4.contains(Long.valueOf(hh6Var.a))) {
                            arrayList4.add(Long.valueOf(hh6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        ih6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    ih6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    ol.d3(new y95(ih6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    break;
                }
                break;
            case 1:
                ih6Var.J.clear();
                ih6Var.K.b();
                ih6.s();
                ds7.e().k(ds7.G4, new Object[0]);
                break;
            case 2:
                ih6Var.I = 0L;
                ih6Var.G.clear();
                ih6Var.a.b();
                ih6Var.b.clear();
                ih6Var.s = null;
                ih6Var.r(true);
                break;
            case 3:
                ih6Var.L = Boolean.FALSE;
                try {
                    ((ucd) ((fj4) ih6Var.N).b).d();
                    ih6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                ih6 f = ih6.f(ih6Var.getAccountInstance().a);
                ih6Var.getNotificationCenter().a(f, 1);
                ih6Var.getNotificationCenter().a(f, 7);
                ih6Var.getNotificationCenter().a(f, 50);
                break;
            case 5:
                ArrayList arrayList6 = ih6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    hh6 hh6Var2 = (hh6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = ih6Var.getMessagesController().j1(hh6Var2.a);
                    tL_messages_editMessage.id = hh6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    ih6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ah6(ih6Var, b2));
                }
                arrayList6.clear();
                ih6Var.a.b();
                ih6Var.l(null, 2);
                ih6Var.r(true);
                ol.d3(new zg6(ih6Var, b3));
                break;
            default:
                ih6Var.a(true);
                break;
        }
    }
}
