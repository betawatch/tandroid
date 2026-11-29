// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class yr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ yr6(iu6 iu6Var, String str, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        TLRPC.TL_messages_getEmojiKeywordsDifference tL_messages_getEmojiKeywordsDifference;
        byte b = this.a;
        String str = this.c;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                iu6 iu6Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = iu6Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            fd4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = f21.a;
                            if (i2 != -1) {
                            }
                            iu6Var2.getConnectionsManager().sendRequest(tL_messages_getEmojiKeywordsDifference, new li((Object) iu6Var2, i2, (Object) str4, (Object) str2, (byte) 5));
                            return;
                        }
                    } else {
                        i = -1;
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    i = -1;
                }
                String str42 = str3;
                i2 = i;
                boolean z2 = f21.a;
                if (i2 != -1) {
                    TLRPC.TL_messages_getEmojiKeywords tL_messages_getEmojiKeywords = new TLRPC.TL_messages_getEmojiKeywords();
                    tL_messages_getEmojiKeywords.lang_code = str2;
                    tL_messages_getEmojiKeywordsDifference = tL_messages_getEmojiKeywords;
                } else {
                    TLRPC.TL_messages_getEmojiKeywordsDifference tL_messages_getEmojiKeywordsDifference2 = new TLRPC.TL_messages_getEmojiKeywordsDifference();
                    tL_messages_getEmojiKeywordsDifference2.lang_code = str2;
                    tL_messages_getEmojiKeywordsDifference2.from_version = i2;
                    tL_messages_getEmojiKeywordsDifference = tL_messages_getEmojiKeywordsDifference2;
                }
                iu6Var2.getConnectionsManager().sendRequest(tL_messages_getEmojiKeywordsDifference, new li((Object) iu6Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = iu6Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    hm.c3(new yr6(iu6Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            case 2:
                iu6Var.C1.remove(str);
                iu6Var.D1.add(str);
                iu6Var.getNotificationCenter().k(op7.m3, new Object[0]);
                break;
            case 3:
                iu6Var.C1.remove(str);
                iu6Var.D1.add(str);
                iu6Var.O(new String[]{str}, false);
                iu6Var.getNotificationCenter().k(op7.m3, new Object[0]);
                break;
            case 4:
                iu6Var.C1.remove(str);
                iu6Var.getNotificationCenter().k(op7.K2, str);
                break;
            default:
                iu6Var.T.remove(str);
                break;
        }
    }
}
