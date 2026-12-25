// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tlgen.TLMethod_messages_getEmojiKeywords;
import org.telegram.tlgen.TLMethod_messages_getEmojiKeywordsDifference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class x27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i57 b;
    public final /* synthetic */ String c;

    public /* synthetic */ x27(i57 i57Var, String str, byte b) {
        this.a = b;
        this.b = i57Var;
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
        TLMethod_messages_getEmojiKeywordsDifference tLMethod_messages_getEmojiKeywordsDifference;
        byte b = this.a;
        String str = this.c;
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                i57 i57Var2 = this.b;
                String str2 = this.c;
                String str3 = null;
                try {
                    SQLiteCursor queryFinalized = i57Var2.getMessagesStorage().b.queryFinalized("SELECT alias, version, date FROM emoji_keywords_info_v2 WHERE lang = ?", str2);
                    if (queryFinalized.next()) {
                        str3 = queryFinalized.stringValue(0);
                        i = queryFinalized.intValue(1);
                        try {
                            queryFinalized.longValue(2);
                        } catch (Exception e) {
                            e = e;
                            rk4.g(e, true);
                            String str4 = str3;
                            i2 = i;
                            boolean z = e41.a;
                            if (i2 != -1) {
                            }
                            i57Var2.getConnectionsManager().sendRequest(tLMethod_messages_getEmojiKeywordsDifference, new gj((Object) i57Var2, i2, (Object) str4, (Object) str2, (byte) 5));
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
                boolean z2 = e41.a;
                if (i2 != -1) {
                    TLMethod_messages_getEmojiKeywords tLMethod_messages_getEmojiKeywords = new TLMethod_messages_getEmojiKeywords();
                    tLMethod_messages_getEmojiKeywords.lang_code = str2;
                    tLMethod_messages_getEmojiKeywordsDifference = tLMethod_messages_getEmojiKeywords;
                } else {
                    TLMethod_messages_getEmojiKeywordsDifference tLMethod_messages_getEmojiKeywordsDifference2 = new TLMethod_messages_getEmojiKeywordsDifference();
                    tLMethod_messages_getEmojiKeywordsDifference2.lang_code = str2;
                    tLMethod_messages_getEmojiKeywordsDifference2.from_version = i2;
                    tLMethod_messages_getEmojiKeywordsDifference = tLMethod_messages_getEmojiKeywordsDifference2;
                }
                i57Var2.getConnectionsManager().sendRequest(tLMethod_messages_getEmojiKeywordsDifference, new gj((Object) i57Var2, i2, (Object) str42, (Object) str2, (byte) 5));
            case 1:
                try {
                    SQLitePreparedStatement executeFast = i57Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_info_v2 WHERE lang = ?");
                    executeFast.bindString(1, str);
                    executeFast.step();
                    executeFast.dispose();
                    cn.g3(new x27(i57Var, str, (byte) 3));
                    break;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
            case 2:
                i57Var.F1.remove(str);
                i57Var.G1.add(str);
                i57Var.getNotificationCenter().k(v28.r3, new Object[0]);
                break;
            case 3:
                i57Var.F1.remove(str);
                i57Var.G1.add(str);
                i57Var.P(new String[]{str}, false);
                i57Var.getNotificationCenter().k(v28.r3, new Object[0]);
                break;
            case 4:
                i57Var.F1.remove(str);
                i57Var.getNotificationCenter().k(v28.M2, str);
                break;
            default:
                i57Var.W.remove(str);
                break;
        }
    }
}
