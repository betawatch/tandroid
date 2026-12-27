// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class yw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx3 b;

    public /* synthetic */ yw3(cx3 cx3Var, byte b) {
        this.a = b;
        this.b = cx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    cx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = cx3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, mfe.h(cx3Var.currentAccount).n);
                                vh7 vh7Var = new vh7(cx3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(vh7Var);
                                if (intValue == 0) {
                                    arrayList.add(vh7Var);
                                } else {
                                    arrayList2.add(vh7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                cx3Var.getFileLoader().m(arrayList);
                cx3Var.getFileLoader().m(arrayList2);
                an.h3(new p33(cx3Var, arrayList, arrayList2, (byte) 12));
                break;
            case 1:
                cx3Var.getNotificationCenter().a(cx3Var, e38.b2);
                cx3Var.getNotificationCenter().a(cx3Var, e38.a2);
                cx3Var.getNotificationCenter().a(cx3Var, e38.Z1);
                cx3Var.getNotificationCenter().a(cx3Var, e38.Y1);
                cx3Var.getNotificationCenter().a(cx3Var, e38.T1);
                cx3Var.getNotificationCenter().a(cx3Var, e38.U1);
                cx3Var.s(false);
                break;
            default:
                try {
                    cx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }
}
