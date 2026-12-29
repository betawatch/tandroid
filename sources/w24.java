// default package

import android.os.SystemClock;
import android.util.Pair;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class w24 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w24(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // ubf
    public final void a(Object obj) {
        int i;
        long j;
        byte b = this.a;
        long j2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ResultCallback resultCallback = (ResultCallback) obj2;
                kwf kwfVar = (kwf) obj;
                if (resultCallback != null) {
                    resultCallback.onComplete(new Pair(Long.valueOf(j2), kwfVar));
                    break;
                }
                break;
            case 1:
                mcb mcbVar = (mcb) obj2;
                ied iedVar = (ied) obj;
                if (iedVar != null) {
                    ex7.f(t9f.w0).d(new l3a((Object) mcbVar, (Object) iedVar, this.b, (byte) 5));
                    break;
                }
                break;
            case 2:
                sjb sjbVar = (sjb) obj2;
                g9d g9dVar = (g9d) obj;
                ze zeVar = sjbVar.K;
                if (zeVar != null) {
                    zeVar.b(350L);
                    sjbVar.K = null;
                }
                if (g9dVar != null && !g9dVar.participants.isEmpty()) {
                    uyb uybVar = new uyb();
                    while (i < g9dVar.participants.size()) {
                        TLRPC.ChannelParticipant channelParticipant = g9dVar.participants.get(i);
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        ukc ukcVar = channelParticipant.peer;
                        if (ukcVar != null) {
                            j = gj3.n(ukcVar);
                            i = j < 0 ? i + 1 : 0;
                        } else {
                            j = channelParticipant.user_id;
                        }
                        tL_chatParticipant.user_id = j;
                        uybVar.participants.add(tL_chatParticipant);
                    }
                    sjbVar.e(j2, uybVar);
                    break;
                }
                break;
            default:
                nm.i3(new lkf((sof) obj2, (String) obj, (byte) 6), Math.max(0L, (j2 + 1200) - SystemClock.uptimeMillis()));
                break;
        }
    }
}
