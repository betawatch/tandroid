// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class vj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek6 b;

    public /* synthetic */ vj6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ek6 ek6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = ek6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        dk6 dk6Var = new dk6();
                        dk6Var.a = queryFinalized.longValue(0);
                        dk6Var.b = queryFinalized.intValue(1);
                        dk6Var.c = queryFinalized.intValue(2);
                        dk6Var.d = queryFinalized.intValue(3);
                        dk6Var.f = queryFinalized.intValue(5);
                        dk6Var.e = ek6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            db7 db7Var = new db7(ek6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            dk6Var.h = db7Var;
                            cm7.d(db7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(dk6Var);
                        boolean y = si3.y(dk6Var.a);
                        long j = dk6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-dk6Var.a));
                            }
                        } else if (si3.D(j) && !arrayList4.contains(Long.valueOf(dk6Var.a))) {
                            arrayList4.add(Long.valueOf(dk6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        ek6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    ek6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    bm.f3(new kb5(ek6Var2, arrayList2, arrayList3, arrayList, (byte) 15));
                    break;
                }
                break;
            case 1:
                ek6Var.J.clear();
                ek6Var.K.b();
                ek6.s();
                uv7.e().k(uv7.I4, new Object[0]);
                break;
            case 2:
                ek6Var.I = 0L;
                ek6Var.G.clear();
                ek6Var.a.b();
                ek6Var.b.clear();
                ek6Var.s = null;
                ek6Var.r(true);
                break;
            case 3:
                ek6Var.L = Boolean.FALSE;
                try {
                    ((ghd) ((yl4) ek6Var.N).b).g();
                    ek6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                ek6 f = ek6.f(ek6Var.getAccountInstance().a);
                ek6Var.getNotificationCenter().a(f, 1);
                ek6Var.getNotificationCenter().a(f, 7);
                ek6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = ek6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    dk6 dk6Var2 = (dk6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = ek6Var.getMessagesController().j1(dk6Var2.a);
                    tL_messages_editMessage.id = dk6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    ek6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new wj6(ek6Var, b2));
                }
                arrayList6.clear();
                ek6Var.a.b();
                ek6Var.l(null, 2);
                ek6Var.r(true);
                bm.f3(new vj6(ek6Var, b3));
                break;
            default:
                ek6Var.a(true);
                break;
        }
    }
}
