// default package

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z54 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z54(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // qhe
    public final void a(Object obj) {
        int i;
        long j;
        byte b = this.a;
        long j2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ResultCallback resultCallback = (ResultCallback) obj2;
                f2f f2fVar = (f2f) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), f2fVar));
                    break;
                }
                break;
            case 1:
                bmb bmbVar = (bmb) obj2;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) obj;
                if (tL_messages_emojiGroups != null) {
                    e38.f(mfe.w0).d(new nya((Object) bmbVar, (Object) tL_messages_emojiGroups, this.b, (byte) 4));
                    break;
                }
                break;
            case 2:
                ktb ktbVar = (ktb) obj2;
                pic picVar = (pic) obj;
                df dfVar = ktbVar.K;
                if (dfVar != null) {
                    dfVar.b(350L);
                    ktbVar.K = null;
                }
                if (picVar != null && !picVar.participants.isEmpty()) {
                    TLRPC.TL_chatParticipants tL_chatParticipants = new TLRPC.TL_chatParticipants();
                    while (i < picVar.participants.size()) {
                        TLRPC.ChannelParticipant channelParticipant = picVar.participants.get(i);
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        TLRPC.Peer peer = channelParticipant.peer;
                        if (peer != null) {
                            j = dm3.n(peer);
                            i = j < 0 ? i + 1 : 0;
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tL_chatParticipant.user_id = j;
                        tL_chatParticipants.participants.add(tL_chatParticipant);
                    }
                    ktbVar.e(j2, tL_chatParticipants);
                    break;
                }
                break;
            default:
                an.i3(new lse((lue) obj2, (String) obj, (byte) 2), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                break;
        }
    }
}
