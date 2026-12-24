// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class wk7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ wk7(pq7 pq7Var, long j, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    pq7Var.X3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    pq7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    pq7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pq7Var.b4(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    pq7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    pq7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pq7Var.b4(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    pq7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    cn.g3(new jm7(pq7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    pq7Var.getClass();
                    break;
                } else {
                    pq7Var.getMessagesStorage().u1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    pq7Var.getClass();
                    break;
                } else {
                    pq7Var.getMessagesStorage().u1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    pq7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 10:
                pq7Var.getMessagesStorage().u1(j);
                break;
            case 11:
                if (tL_error == null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    pq7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    pq7 pq7Var2 = this.b;
                    et7 messagesStorage = pq7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    pv3 pv3Var = messagesStorage.a;
                    long j2 = this.c;
                    pv3Var.b(new hr7(messagesStorage, i, j2, (byte) 7));
                    cn.g3(new gp6((Object) pq7Var2, j2, (Object) tL_chatOnlines, (byte) 9));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    pq7Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    cn.h3(new nl7(pq7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    pq7Var.getClass();
                    break;
                } else {
                    pq7Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    cn.h3(new nl7(pq7Var, j, (byte) 19), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    pq7Var.getMessagesStorage().u1(j);
                }
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        pq7Var.i3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (pq7Var.O0(j3) == null) {
                        pq7Var.i3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                cn.g3(new jm7(pq7Var, j, tLObject));
                break;
        }
    }
}
