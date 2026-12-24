// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class xl7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ xl7(en7 en7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = en7Var;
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
                ((en7) obj).getMessagesController().N3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                a9b a9bVar = (a9b) obj;
                int i = a9bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull a2 = pk7.u1(i).a2(j2);
                        if (a2 != null && (peerSettings = a2.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        pk7.u1(i).Z3.edit().putLong(j47.n(j2, "dialog_bar_paying_"), 0L).apply();
                        pk7.u1(i).k3(pk7.u1(i).Z1(Long.valueOf(j2)), pk7.u1(i).M0(Long.valueOf(-j2)), true);
                        yx2.r(i).D(true);
                        xw7.f(i).k(xw7.U3, Long.valueOf(j2));
                        break;
                    } else {
                        a9bVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ xl7(a9b a9bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = a9bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
