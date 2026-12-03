// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class zi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj7 b;

    public /* synthetic */ zi7(pj7 pj7Var, byte b) {
        this.a = b;
        this.b = pj7Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00de A[Catch: Exception -> 0x039e, TryCatch #0 {Exception -> 0x039e, blocks: (B:10:0x0024, B:11:0x002e, B:13:0x0034, B:16:0x003e, B:17:0x0042, B:18:0x0045, B:20:0x0395, B:23:0x004a, B:25:0x005c, B:27:0x0062, B:28:0x0067, B:29:0x0072, B:30:0x008a, B:31:0x009c, B:32:0x00ba, B:34:0x00c8, B:36:0x00ce, B:37:0x00d3, B:38:0x00de, B:40:0x00f2, B:42:0x00f8, B:44:0x00fe, B:45:0x0109, B:47:0x0113, B:48:0x0128, B:49:0x0171, B:51:0x0182, B:52:0x0187, B:53:0x0193, B:55:0x01a3, B:57:0x01b1, B:58:0x01bc, B:60:0x01cc, B:62:0x01da, B:63:0x01e5, B:64:0x01fc, B:65:0x0225, B:66:0x022a, B:68:0x023f, B:69:0x024a, B:71:0x0254, B:72:0x026e, B:74:0x027d, B:76:0x0283, B:77:0x0288, B:78:0x0293, B:79:0x02b2, B:80:0x02d0, B:81:0x02f3, B:83:0x032b, B:86:0x033b, B:89:0x0345, B:92:0x034f, B:93:0x0355, B:94:0x0368, B:95:0x037d, B:97:0x0387, B:100:0x039a), top: B:9:0x0024 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor = null;
        switch (this.a) {
            case 0:
                pj7 pj7Var = this.b;
                try {
                    try {
                        sQLiteCursor = pj7Var.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.WallPaper TLdeserialize = TLRPC.WallPaper.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                                if (TLdeserialize != null) {
                                    arrayList.add(TLdeserialize);
                                }
                            }
                        }
                        pl.e3(new af(arrayList, (byte) 7));
                    } catch (Exception e) {
                        pj7Var.p(e, true);
                        if (sQLiteCursor == null) {
                            return;
                        }
                    }
                    sQLiteCursor.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
            case 1:
                final pj7 pj7Var2 = this.b;
                try {
                    SQLiteCursor queryFinalized = pj7Var2.b.queryFinalized("SELECT id, data FROM pending_tasks WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        final long longValue = queryFinalized.longValue(0);
                        NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                        if (byteBufferValue2 != null) {
                            final int readInt32 = byteBufferValue2.readInt32(false);
                            switch (readInt32) {
                                case 0:
                                    TLRPC.Chat TLdeserialize2 = TLRPC.Chat.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    if (TLdeserialize2 != null) {
                                        Utilities.d.b(new au6((Object) pj7Var2, (Object) TLdeserialize2, longValue, (byte) 11));
                                        break;
                                    }
                                    break;
                                case 1:
                                    Utilities.d.b(new ki7(pj7Var2, byteBufferValue2.readInt32(false), byteBufferValue2.readInt32(false), longValue));
                                    break;
                                case 2:
                                case 5:
                                case 8:
                                case 10:
                                case 14:
                                    TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                    tL_dialog.id = byteBufferValue2.readInt64(false);
                                    tL_dialog.top_message = byteBufferValue2.readInt32(false);
                                    tL_dialog.read_inbox_max_id = byteBufferValue2.readInt32(false);
                                    tL_dialog.read_outbox_max_id = byteBufferValue2.readInt32(false);
                                    tL_dialog.unread_count = byteBufferValue2.readInt32(false);
                                    tL_dialog.last_message_date = byteBufferValue2.readInt32(false);
                                    tL_dialog.pts = byteBufferValue2.readInt32(false);
                                    tL_dialog.flags = byteBufferValue2.readInt32(false);
                                    if (readInt32 >= 5) {
                                        tL_dialog.pinned = byteBufferValue2.readBool(false);
                                        tL_dialog.pinnedNum = byteBufferValue2.readInt32(false);
                                    }
                                    if (readInt32 >= 8) {
                                        tL_dialog.unread_mentions_count = byteBufferValue2.readInt32(false);
                                    }
                                    if (readInt32 >= 10) {
                                        tL_dialog.unread_mark = byteBufferValue2.readBool(false);
                                    }
                                    if (readInt32 >= 14) {
                                        tL_dialog.folder_id = byteBufferValue2.readInt32(false);
                                    }
                                    pl.e3(new ae7((Object) pj7Var2, (Object) tL_dialog, (Object) TLRPC.InputPeer.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false), longValue, (byte) 19));
                                    break;
                                case 3:
                                    pj7Var2.getSendMessagesHelper().o0(TLRPC.InputPeer.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false), (TLRPC.TL_inputMediaGame) TLRPC.InputMedia.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false), byteBufferValue2.readInt64(false), longValue);
                                    break;
                                case 4:
                                    pl.e3(new ei7(pj7Var2, byteBufferValue2.readInt64(false), byteBufferValue2.readBool(false), TLRPC.InputPeer.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false), longValue));
                                    break;
                                case 6:
                                    final long readInt322 = byteBufferValue2.readInt32(false);
                                    final int readInt323 = byteBufferValue2.readInt32(false);
                                    final TLRPC.InputChannel TLdeserialize3 = TLRPC.InputChannel.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    final byte b = 0;
                                    Utilities.d.b(new Runnable() { // from class: fi7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            pj7 pj7Var3 = pj7Var2;
                                            switch (b2) {
                                                case 0:
                                                    pj7Var3.getMessagesController().J0(readInt322, readInt323, longValue, TLdeserialize3);
                                                    break;
                                                default:
                                                    pj7Var3.getMessagesController().J0(readInt322, readInt323, longValue, TLdeserialize3);
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 7:
                                    final long readInt324 = byteBufferValue2.readInt32(false);
                                    int readInt325 = byteBufferValue2.readInt32(false);
                                    final TLMethod TLdeserialize4 = TLRPC.TL_messages_deleteMessages.TLdeserialize(byteBufferValue2, readInt325, false);
                                    if (TLdeserialize4 == null) {
                                        TLdeserialize4 = TLRPC.TL_channels_deleteMessages.TLdeserialize(byteBufferValue2, readInt325, false);
                                    }
                                    if (TLdeserialize4 == null) {
                                        pj7Var2.s1(longValue);
                                        break;
                                    } else {
                                        final byte b2 = 0;
                                        pl.e3(new Runnable() { // from class: gi7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                pj7 pj7Var3 = pj7Var2;
                                                switch (b3) {
                                                    case 0:
                                                        pj7Var3.getMessagesController().Y(null, null, null, -readInt324, true, 0, false, longValue, TLdeserialize4, 0);
                                                        break;
                                                    default:
                                                        pj7Var3.getMessagesController().Y(null, null, null, readInt324, true, 0, false, longValue, TLdeserialize4, 0);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                case 9:
                                    pl.e3(new l40((Object) pj7Var2, byteBufferValue2.readInt64(false), (TLObject) TLRPC.InputPeer.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false), longValue, (byte) 10));
                                    break;
                                case 11:
                                    int readInt326 = byteBufferValue2.readInt32(false);
                                    long readInt327 = byteBufferValue2.readInt32(false);
                                    pl.e3(new xh7(pj7Var2, readInt327, readInt326, readInt327 != 0 ? TLRPC.InputChannel.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false) : null, byteBufferValue2.readInt32(false), longValue));
                                    break;
                                case 12:
                                case 19:
                                case 20:
                                    pj7Var2.s1(longValue);
                                    break;
                                case 13:
                                    final long readInt64 = byteBufferValue2.readInt64(false);
                                    final boolean readBool = byteBufferValue2.readBool(false);
                                    final int readInt328 = byteBufferValue2.readInt32(false);
                                    final int readInt329 = byteBufferValue2.readInt32(false);
                                    final boolean readBool2 = byteBufferValue2.readBool(false);
                                    final TLRPC.InputPeer TLdeserialize5 = TLRPC.InputPeer.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    pl.e3(new Runnable() { // from class: ai7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            long j = longValue;
                                            ah7 messagesController = pj7.this.getMessagesController();
                                            long j2 = readInt64;
                                            boolean z = readBool;
                                            messagesController.W(j2, z ? 1 : 0, readInt328, readInt329, readBool2, TLdeserialize5, j);
                                        }
                                    });
                                    break;
                                case 15:
                                    final TLRPC.InputPeer TLdeserialize6 = TLRPC.InputPeer.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    final byte b3 = 0;
                                    Utilities.d.b(new Runnable() { // from class: bi7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            long j = longValue;
                                            TLRPC.InputPeer inputPeer = TLdeserialize6;
                                            pj7 pj7Var3 = pj7Var2;
                                            switch (b4) {
                                                case 0:
                                                    pj7Var3.getMessagesController().n3(inputPeer, j);
                                                    break;
                                                default:
                                                    pj7Var3.getMessagesController().o4(inputPeer, j);
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 16:
                                    int readInt3210 = byteBufferValue2.readInt32(false);
                                    int readInt3211 = byteBufferValue2.readInt32(false);
                                    ArrayList arrayList2 = new ArrayList();
                                    for (int i = 0; i < readInt3211; i++) {
                                        arrayList2.add(TLRPC.InputDialogPeer.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false));
                                    }
                                    pl.e3(new ci7(pj7Var2, readInt3210, arrayList2, longValue, (byte) 0));
                                    break;
                                case 17:
                                    int readInt3212 = byteBufferValue2.readInt32(false);
                                    int readInt3213 = byteBufferValue2.readInt32(false);
                                    ArrayList arrayList3 = new ArrayList();
                                    for (int i2 = 0; i2 < readInt3213; i2++) {
                                        arrayList3.add(TLRPC.TL_inputFolderPeer.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false));
                                    }
                                    pl.e3(new ci7(pj7Var2, readInt3212, arrayList3, longValue, (byte) 1));
                                    break;
                                case 18:
                                    long readInt642 = byteBufferValue2.readInt64(false);
                                    byteBufferValue2.readInt32(false);
                                    TLRPC.TL_messages_deleteScheduledMessages TLdeserialize7 = TLRPC.TL_messages_deleteScheduledMessages.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    if (TLdeserialize7 == null) {
                                        pj7Var2.s1(longValue);
                                        break;
                                    } else {
                                        pl.e3(new l40((Object) pj7Var2, readInt642, longValue, (Object) TLdeserialize7, (byte) 9));
                                        break;
                                    }
                                case 21:
                                    rtb rtbVar = new rtb();
                                    byteBufferValue2.readInt64(false);
                                    rtbVar.i = byteBufferValue2.readBool(false);
                                    rtbVar.j = byteBufferValue2.readBool(false);
                                    rtbVar.d = byteBufferValue2.readInt32(false);
                                    rtbVar.e = byteBufferValue2.readInt32(false);
                                    rtbVar.h = byteBufferValue2.readInt32(false);
                                    rtbVar.k = (float) byteBufferValue2.readDouble(false);
                                    boolean readBool3 = byteBufferValue2.readBool(false);
                                    rtbVar.c = byteBufferValue2.readString(false);
                                    rtbVar.b = byteBufferValue2.readString(false);
                                    pl.e3(new i71((pg0) pj7Var2, (Object) rtbVar, readBool3, longValue, (byte) 8));
                                    break;
                                case 22:
                                    final TLRPC.InputPeer TLdeserialize8 = TLRPC.InputPeer.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    final byte b4 = 1;
                                    pl.e3(new Runnable() { // from class: bi7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            long j = longValue;
                                            TLRPC.InputPeer inputPeer = TLdeserialize8;
                                            pj7 pj7Var3 = pj7Var2;
                                            switch (b42) {
                                                case 0:
                                                    pj7Var3.getMessagesController().n3(inputPeer, j);
                                                    break;
                                                default:
                                                    pj7Var3.getMessagesController().o4(inputPeer, j);
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 23:
                                    final long readInt643 = byteBufferValue2.readInt64(false);
                                    final int readInt3214 = byteBufferValue2.readInt32(false);
                                    final int readInt3215 = byteBufferValue2.readInt32(false);
                                    final TLRPC.InputChannel TLdeserialize9 = (!vh3.B(readInt643) && vh3.y(readInt643) && byteBufferValue2.hasRemaining()) ? TLRPC.InputChannel.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false) : null;
                                    pl.e3(new Runnable() { // from class: yh7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            pj7.this.getMessagesController().y3(readInt643, readInt3214, TLdeserialize9, readInt3215, longValue, readInt32 == 23);
                                        }
                                    });
                                    break;
                                case 24:
                                    final long readInt644 = byteBufferValue2.readInt64(false);
                                    int readInt3216 = byteBufferValue2.readInt32(false);
                                    final TLMethod TLdeserialize10 = TLRPC.TL_messages_deleteMessages.TLdeserialize(byteBufferValue2, readInt3216, false);
                                    if (TLdeserialize10 == null) {
                                        TLdeserialize10 = TLRPC.TL_channels_deleteMessages.TLdeserialize(byteBufferValue2, readInt3216, false);
                                    }
                                    if (TLdeserialize10 == null) {
                                        pj7Var2.s1(longValue);
                                        break;
                                    } else {
                                        final byte b5 = 1;
                                        pl.e3(new Runnable() { // from class: gi7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b5;
                                                pj7 pj7Var3 = pj7Var2;
                                                switch (b32) {
                                                    case 0:
                                                        pj7Var3.getMessagesController().Y(null, null, null, -readInt644, true, 0, false, longValue, TLdeserialize10, 0);
                                                        break;
                                                    default:
                                                        pj7Var3.getMessagesController().Y(null, null, null, readInt644, true, 0, false, longValue, TLdeserialize10, 0);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                case 25:
                                    final long readInt645 = byteBufferValue2.readInt64(false);
                                    final int readInt3217 = byteBufferValue2.readInt32(false);
                                    final TLRPC.InputChannel TLdeserialize11 = TLRPC.InputChannel.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    final byte b6 = 1;
                                    Utilities.d.b(new Runnable() { // from class: fi7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b22 = b6;
                                            pj7 pj7Var3 = pj7Var2;
                                            switch (b22) {
                                                case 0:
                                                    pj7Var3.getMessagesController().J0(readInt645, readInt3217, longValue, TLdeserialize11);
                                                    break;
                                                default:
                                                    pj7Var3.getMessagesController().J0(readInt645, readInt3217, longValue, TLdeserialize11);
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    switch (readInt32) {
                                        case es7.k1 /* 100 */:
                                            final int readInt3218 = byteBufferValue2.readInt32(false);
                                            final boolean readBool4 = byteBufferValue2.readBool(false);
                                            pl.e3(new Runnable() { // from class: di7
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    pj7.this.getSecretChatHelper().e(readInt3218, longValue, readBool4);
                                                }
                                            });
                                            break;
                                        case es7.m1 /* 102 */:
                                            pl.e3(new ki7(pj7Var2, longValue, byteBufferValue2.readInt64(false), byteBufferValue2.readInt32(false), (byte) 3));
                                            break;
                                        case es7.n1 /* 103 */:
                                            long readInt646 = byteBufferValue2.readInt64(false);
                                            int readInt3219 = byteBufferValue2.readInt32(false);
                                            int readInt3220 = byteBufferValue2.readInt32(false);
                                            Object TLdeserialize12 = TLRPC.TL_messages_deleteMessages.TLdeserialize(byteBufferValue2, readInt3220, false);
                                            if (TLdeserialize12 == null) {
                                                TLdeserialize12 = TLRPC.TL_channels_deleteMessages.TLdeserialize(byteBufferValue2, readInt3220, false);
                                            }
                                            if (TLdeserialize12 == null) {
                                                pj7Var2.s1(longValue);
                                                break;
                                            } else {
                                                pl.e3(new zd2(pj7Var2, readInt646, longValue, TLdeserialize12, readInt3219, (byte) 3));
                                                break;
                                            }
                                    }
                            }
                            byteBufferValue2.reuse();
                        }
                    }
                    queryFinalized.dispose();
                    return;
                } catch (Exception e2) {
                    pj7Var2.p(e2, true);
                    return;
                }
            case 2:
                this.b.getNotificationCenter().k(79, new Object[0]);
                return;
            default:
                this.b.getMessagesController().X0();
                return;
        }
    }
}
