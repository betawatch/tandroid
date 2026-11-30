// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class vq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ vq6(ot6 ot6Var, String str, boolean z, byte b) {
        this.a = b;
        this.b = ot6Var;
        this.c = str;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        SQLiteCursor queryFinalized;
        int i = 0;
        switch (this.a) {
            case 0:
                this.b.e1(this.c, this.d, false);
                return;
            default:
                ot6 ot6Var = this.b;
                String str = this.c;
                SQLiteCursor sQLiteCursor = null;
                r5 = null;
                r5 = null;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = null;
                try {
                    queryFinalized = ot6Var.getMessagesStorage().b.queryFinalized("SELECT data, date FROM stickers_dice WHERE emoji = ?", str);
                } catch (Throwable th) {
                    th = th;
                    tL_messages_stickerSet = null;
                }
                try {
                    if (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            tL_messages_stickerSet2 = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            byteBufferValue.reuse();
                        }
                        i = queryFinalized.intValue(1);
                    }
                    queryFinalized.dispose();
                } catch (Throwable th2) {
                    th = th2;
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                    sQLiteCursor = queryFinalized;
                    try {
                        yc4.g(th, true);
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        tL_messages_stickerSet2 = tL_messages_stickerSet;
                        ot6Var.u1(str, this.d, tL_messages_stickerSet2, true, i);
                        return;
                    } finally {
                    }
                }
                ot6Var.u1(str, this.d, tL_messages_stickerSet2, true, i);
                return;
        }
    }
}
