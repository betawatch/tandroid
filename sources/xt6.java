// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class xt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xt6(hw6 hw6Var, String str, byte b) {
        this.a = b;
        this.b = hw6Var;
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
        hw6 hw6Var = this.b;
        switch (b) {
            case 0:
                hw6 hw6Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = hw6Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            ve4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = d21.a;
                            if (i2 != -1) {
                            }
                            hw6Var2.getConnectionsManager().sendRequest(tL_messages_getEmojiKeywordsDifference, new sh((Object) hw6Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = d21.a;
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
                hw6Var2.getConnectionsManager().sendRequest(tL_messages_getEmojiKeywordsDifference, new sh((Object) hw6Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = hw6Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    ol.d3(new xt6(hw6Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            case 2:
                hw6Var.C1.remove(str);
                hw6Var.D1.add(str);
                hw6Var.getNotificationCenter().k(es7.m3, new Object[0]);
                break;
            case 3:
                hw6Var.C1.remove(str);
                hw6Var.D1.add(str);
                hw6Var.O(new String[]{str}, false);
                hw6Var.getNotificationCenter().k(es7.m3, new Object[0]);
                break;
            case 4:
                hw6Var.C1.remove(str);
                hw6Var.getNotificationCenter().k(es7.K2, str);
                break;
            default:
                hw6Var.T.remove(str);
                break;
        }
    }
}
