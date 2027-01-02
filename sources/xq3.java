// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr3 b;

    public /* synthetic */ xq3(cr3 cr3Var, byte b) {
        this.a = b;
        this.b = cr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cr3 cr3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    cr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = cr3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                pvd.b(TLdeserialize, byteBufferValue, yhf.h(cr3Var.currentAccount).n);
                                n57 n57Var = new n57(cr3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(n57Var);
                                if (intValue == 0) {
                                    arrayList.add(n57Var);
                                } else {
                                    arrayList2.add(n57Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                cr3Var.getFileLoader().m(arrayList);
                cr3Var.getFileLoader().m(arrayList2);
                pm.h3(new qu2(cr3Var, arrayList, arrayList2, (byte) 13));
                break;
            case 1:
                cr3Var.getNotificationCenter().a(cr3Var, jq7.b2);
                cr3Var.getNotificationCenter().a(cr3Var, jq7.a2);
                cr3Var.getNotificationCenter().a(cr3Var, jq7.Z1);
                cr3Var.getNotificationCenter().a(cr3Var, jq7.Y1);
                cr3Var.getNotificationCenter().a(cr3Var, jq7.T1);
                cr3Var.getNotificationCenter().a(cr3Var, jq7.U1);
                cr3Var.s(false);
                break;
            default:
                try {
                    cr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
        }
    }
}
