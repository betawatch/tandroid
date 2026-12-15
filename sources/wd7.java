// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class wd7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ wd7(oj7 oj7Var, long j, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    oj7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    oj7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    oj7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    bm.f3(new ef7(oj7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    oj7Var.getClass();
                    break;
                } else {
                    oj7Var.getMessagesStorage().u1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    oj7Var.getClass();
                    break;
                } else {
                    oj7Var.getMessagesStorage().u1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 10:
                oj7Var.getMessagesStorage().u1(j);
                break;
            case 11:
                if (tL_error == null) {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    oj7 oj7Var2 = this.b;
                    cm7 messagesStorage = oj7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    tr3 tr3Var = messagesStorage.a;
                    long j2 = this.c;
                    tr3Var.b(new fk7(messagesStorage, i, j2, (byte) 7));
                    bm.f3(new kw6((Object) oj7Var2, j2, (Object) tL_chatOnlines, (byte) 7));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    oj7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new le7(oj7Var, j, (byte) 19), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    oj7Var.getClass();
                    break;
                } else {
                    oj7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new le7(oj7Var, j, (byte) 21), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                }
                if (tLObject != null) {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        oj7Var.e3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (oj7Var.N0(j3) == null) {
                        oj7Var.e3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                bm.f3(new ef7(oj7Var, j, tLObject));
                break;
        }
    }
}
