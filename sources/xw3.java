// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class xw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx3 b;

    public /* synthetic */ xw3(bx3 bx3Var, byte b) {
        this.a = b;
        this.b = bx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bx3 bx3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    bx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = bx3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, aee.h(bx3Var.currentAccount).n);
                                hh7 hh7Var = new hh7(bx3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(hh7Var);
                                if (intValue == 0) {
                                    arrayList.add(hh7Var);
                                } else {
                                    arrayList2.add(hh7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                bx3Var.getFileLoader().m(arrayList);
                bx3Var.getFileLoader().m(arrayList2);
                an.h3(new o33(bx3Var, arrayList, arrayList2, (byte) 12));
                break;
            case 1:
                bx3Var.getNotificationCenter().a(bx3Var, q28.b2);
                bx3Var.getNotificationCenter().a(bx3Var, q28.a2);
                bx3Var.getNotificationCenter().a(bx3Var, q28.Z1);
                bx3Var.getNotificationCenter().a(bx3Var, q28.Y1);
                bx3Var.getNotificationCenter().a(bx3Var, q28.T1);
                bx3Var.getNotificationCenter().a(bx3Var, q28.U1);
                bx3Var.s(false);
                break;
            default:
                try {
                    bx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
        }
    }
}
