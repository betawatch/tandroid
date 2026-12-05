// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class w57 implements Runnable {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ lm6 e;
    public final /* synthetic */ kh7 f;
    public final /* synthetic */ a67 h;

    public w57(a67 a67Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, lm6 lm6Var, kh7 kh7Var) {
        this.h = a67Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = lm6Var;
        this.f = kh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a67 a67Var = this.h;
        if (a67Var.F != this) {
            return;
        }
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = kh7.i1(this.a);
        tL_channels_getParticipants.limit = 20;
        tL_channels_getParticipants.offset = 0;
        TLRPC.TL_channelParticipantsMentions tL_channelParticipantsMentions = new TLRPC.TL_channelParticipantsMentions();
        int i = tL_channelParticipantsMentions.flags;
        tL_channelParticipantsMentions.flags = i | 1;
        tL_channelParticipantsMentions.q = this.b;
        long j = this.c;
        if (j != 0) {
            tL_channelParticipantsMentions.flags = i | 3;
            tL_channelParticipantsMentions.top_msg_id = (int) j;
        }
        tL_channels_getParticipants.filter = tL_channelParticipantsMentions;
        int i2 = a67Var.j0 + 1;
        a67Var.j0 = i2;
        a67Var.k0 = ConnectionsManager.getInstance(a67Var.f).sendRequest(tL_channels_getParticipants, new dv0((Object) this, i2, (Object) this.d, (Object) this.e, (Object) this.f, (byte) 8));
    }
}
