// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class yr7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ yr7(et7 et7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = et7Var;
        this.b = j;
        this.d = z;
        this.f = inputPeer;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.PeerSettings peerSettings;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((et7) obj).getMessagesController().P3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                ygb ygbVar = (ygb) obj;
                int i = ygbVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull b2 = pq7.v1(i).b2(j2);
                        if (b2 != null && (peerSettings = b2.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        pq7.v1(i).c4.edit().putLong(yz6.l(j2, "dialog_bar_paying_"), 0L).apply();
                        pq7.v1(i).m3(pq7.v1(i).a2(Long.valueOf(j2)), pq7.v1(i).N0(Long.valueOf(-j2)), true);
                        j03.r(i).D(true);
                        j38.f(i).k(j38.U3, Long.valueOf(j2));
                        break;
                    } else {
                        ygbVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yr7(ygb ygbVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = ygbVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
