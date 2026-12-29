// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class xt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bu3 b;

    public /* synthetic */ xt3(bu3 bu3Var, byte b) {
        this.a = b;
        this.b = bu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bu3 bu3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    bu3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = bu3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, t9f.h(bu3Var.currentAccount).n);
                                dc7 dc7Var = new dc7(bu3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(dc7Var);
                                if (intValue == 0) {
                                    arrayList.add(dc7Var);
                                } else {
                                    arrayList2.add(dc7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                bu3Var.getFileLoader().m(arrayList);
                bu3Var.getFileLoader().m(arrayList2);
                nm.h3(new ex2(bu3Var, arrayList, arrayList2, (byte) 13));
                break;
            case 1:
                bu3Var.getNotificationCenter().a(bu3Var, ex7.b2);
                bu3Var.getNotificationCenter().a(bu3Var, ex7.a2);
                bu3Var.getNotificationCenter().a(bu3Var, ex7.Z1);
                bu3Var.getNotificationCenter().a(bu3Var, ex7.Y1);
                bu3Var.getNotificationCenter().a(bu3Var, ex7.T1);
                bu3Var.getNotificationCenter().a(bu3Var, ex7.U1);
                bu3Var.s(false);
                break;
            default:
                try {
                    bu3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}
