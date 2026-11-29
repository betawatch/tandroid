// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class zf7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ zf7(nh7 nh7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = nh7Var;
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
                ((nh7) obj).getMessagesController().L3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                e0b e0bVar = (e0b) obj;
                int i = e0bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull Z1 = ye7.t1(i).Z1(j2);
                        if (Z1 != null && (peerSettings = Z1.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        ye7.t1(i).X3.edit().putLong(ow6.n(j2, "dialog_bar_paying_"), 0L).apply();
                        ye7.t1(i).j3(ye7.t1(i).Y1(Long.valueOf(j2)), ye7.t1(i).N0(Long.valueOf(-j2)), true);
                        rw2.r(i).D(true);
                        op7.f(i).k(op7.P3, Long.valueOf(j2));
                        break;
                    } else {
                        e0bVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ zf7(e0b e0bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = e0bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
