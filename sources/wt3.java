// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au3 b;

    public /* synthetic */ wt3(au3 au3Var, byte b) {
        this.a = b;
        this.b = au3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        au3 au3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    au3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = au3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, b6f.h(au3Var.currentAccount).n);
                                xa7 xa7Var = new xa7(au3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(xa7Var);
                                if (intValue == 0) {
                                    arrayList.add(xa7Var);
                                } else {
                                    arrayList2.add(xa7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                au3Var.getFileLoader().m(arrayList);
                au3Var.getFileLoader().m(arrayList2);
                nm.h3(new u03(au3Var, arrayList, arrayList2, (byte) 12));
                break;
            case 1:
                au3Var.getNotificationCenter().a(au3Var, yv7.b2);
                au3Var.getNotificationCenter().a(au3Var, yv7.a2);
                au3Var.getNotificationCenter().a(au3Var, yv7.Z1);
                au3Var.getNotificationCenter().a(au3Var, yv7.Y1);
                au3Var.getNotificationCenter().a(au3Var, yv7.T1);
                au3Var.getNotificationCenter().a(au3Var, yv7.U1);
                au3Var.s(false);
                break;
            default:
                try {
                    au3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
