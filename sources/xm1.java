// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm1 implements e89, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ a87 c;

    public /* synthetic */ xm1(ov1 ov1Var, a87 a87Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = a87Var;
    }

    @Override // e89
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        a87 a87Var = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", a87Var.e1());
                    bundle.putLong("report_reaction_from_dialog_id", ov1Var.l6);
                }
                ov1Var.presentFragment(new ProfileActivity(bundle, null));
                ov1Var.L5(true);
                break;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", a87Var.e1());
                    bundle2.putLong("report_reaction_from_dialog_id", ov1Var.l6);
                }
                ov1Var.presentFragment(new ProfileActivity(bundle2, null));
                ov1Var.L5(true);
                break;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        ov1 ov1Var = this.b;
        hd[] hdVarArr = {new hd(3, ov1Var.Da, ov1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        a87 a87Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) a87Var.k.media;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = ov1Var.getMessagesController().j1(ov1Var.l6);
        tL_messages_editMessage.id = a87Var.e1();
        tL_messages_editMessage.flags |= TLObject.FLAG_14;
        gl.e3(new nn1(ov1Var, hdVarArr, ov1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new qn0((Object) ov1Var, (Object) hdVarArr, (Object) tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}
