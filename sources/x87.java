// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipants;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x87 implements Runnable {
    public final /* synthetic */ TLRPC.Chat a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ kp6 e;
    public final /* synthetic */ pk7 f;
    public final /* synthetic */ b97 h;

    public x87(b97 b97Var, TLRPC.Chat chat, String str, long j, ArrayList arrayList, kp6 kp6Var, pk7 pk7Var) {
        this.h = b97Var;
        this.a = chat;
        this.b = str;
        this.c = j;
        this.d = arrayList;
        this.e = kp6Var;
        this.f = pk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b97 b97Var = this.h;
        if (b97Var.F != this) {
            return;
        }
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = pk7.i1(this.a);
        tLMethod_channels_getParticipants.limit = 20;
        tLMethod_channels_getParticipants.offset = 0;
        TLRPC.TL_channelParticipantsMentions tL_channelParticipantsMentions = new TLRPC.TL_channelParticipantsMentions();
        int i = tL_channelParticipantsMentions.flags;
        tL_channelParticipantsMentions.flags = i | 1;
        tL_channelParticipantsMentions.q = this.b;
        long j = this.c;
        if (j != 0) {
            tL_channelParticipantsMentions.flags = i | 3;
            tL_channelParticipantsMentions.top_msg_id = (int) j;
        }
        tLMethod_channels_getParticipants.filter = tL_channelParticipantsMentions;
        int i2 = b97Var.j0 + 1;
        b97Var.j0 = i2;
        b97Var.k0 = ConnectionsManager.getInstance(b97Var.f).sendRequest(tLMethod_channels_getParticipants, new jv0((Object) this, i2, (Object) this.d, (Object) this.e, (Object) this.f, (byte) 8));
    }
}
