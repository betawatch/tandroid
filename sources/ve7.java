// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class ve7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ve7(pk7 pk7Var, long j, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    pk7Var.V3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    pk7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    pk7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pk7Var.Z3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    pk7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    pk7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pk7Var.Z3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    pk7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    bm.g3(new jg7(pk7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    pk7Var.getClass();
                    break;
                } else {
                    pk7Var.getMessagesStorage().u1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    pk7Var.getClass();
                    break;
                } else {
                    pk7Var.getMessagesStorage().u1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    pk7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 10:
                pk7Var.getMessagesStorage().u1(j);
                break;
            case 11:
                if (tL_error == null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    pk7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    pk7 pk7Var2 = this.b;
                    en7 messagesStorage = pk7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    wr3 wr3Var = messagesStorage.a;
                    long j2 = this.c;
                    wr3Var.b(new gl7(messagesStorage, i, j2, (byte) 7));
                    bm.g3(new kx6((Object) pk7Var2, j2, (Object) tL_chatOnlines, (byte) 7));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    pk7Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    bm.h3(new mf7(pk7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    pk7Var.getClass();
                    break;
                } else {
                    pk7Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    bm.h3(new mf7(pk7Var, j, (byte) 19), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    pk7Var.getMessagesStorage().u1(j);
                }
                if (tLObject != null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        pk7Var.g3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (pk7Var.N0(j3) == null) {
                        pk7Var.g3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                bm.g3(new jg7(pk7Var, j, tLObject));
                break;
        }
    }
}
