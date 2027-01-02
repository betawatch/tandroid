// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class yeb {
    public static void a(qnb qnbVar, long j, String str) {
        TLRPC.ChannelParticipant channelParticipant;
        if (qnbVar.user_id == j) {
            qnbVar.rank = TextUtils.isEmpty(str) ? null : str;
            if (!(qnbVar instanceof TLRPC.TL_chatChannelParticipant) || (channelParticipant = ((TLRPC.TL_chatChannelParticipant) qnbVar).channelParticipant) == null) {
                return;
            }
            channelParticipant.rank = str;
        }
    }
}
