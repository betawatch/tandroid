// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class xm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xm6(ym6 ym6Var, int i, byte b) {
        this.a = b;
        this.b = ym6Var;
        this.c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd A[LOOP:3: B:35:0x00cb->B:36:0x00cd, LOOP_END] */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int size;
        int i;
        TLRPC.GroupCall groupCall;
        switch (this.a) {
            case 0:
                ym6 ym6Var = this.b;
                int i2 = this.c;
                ym6Var.getClass();
                an.h3(new wg6((Object) ym6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                ym6 ym6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                ym6Var2.I = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            ym6Var2.w(tL_error);
                            break;
                        } else {
                            an.h3(new wm6(ym6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kq7.w1(ym6Var2.e).q4(updates.users, false);
                    kq7.w1(ym6Var2.e).j4(updates.chats, false);
                    ArrayList z0 = kq7.z0(updates, fcc.class);
                    int size2 = z0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = z0.get(i4);
                        i4++;
                        ym6Var2.s = ((fcc) obj).call;
                    }
                    an.h3(new hc6(ym6Var2, kq7.A0(updates, jcc.class), (byte) 22));
                    kq7.w1(ym6Var2.e).f4(updates, false);
                    boolean z = ym6Var2.q() || ((groupCall = ym6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList z02 = kq7.z0(updates, kcc.class);
                    int size3 = z02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = z02.get(i5);
                        i5++;
                        kcc kccVar = (kcc) obj2;
                        if (kccVar.call.id == ym6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < kccVar.participants.size()) {
                                    if (dm3.n(kccVar.participants.get(i6).peer) == ym6Var2.b) {
                                        ym6Var2.y = kccVar.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (ym6Var2.y != null) {
                                ArrayList z03 = kq7.z0(updates, hcc.class);
                                size = z03.size();
                                l2c l2cVar = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = z03.get(i);
                                    i++;
                                    l2cVar = ((hcc) obj3).params;
                                }
                                g19.r(ym6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                ym6Var2.x = true;
                                if (!ym6Var2.w || !ym6Var2.c()) {
                                    lgd lgdVar = new lgd();
                                    lgdVar.call = ym6Var2.f;
                                    lgdVar.source = i3;
                                    ConnectionsManager.getInstance(ym6Var2.e).sendRequest(lgdVar, new vm6(ym6Var2, b));
                                    break;
                                } else {
                                    ym6Var2.y(l2cVar, z);
                                    an.h3(new wm6(ym6Var2, b));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList z032 = kq7.z0(updates, hcc.class);
                    size = z032.size();
                    l2c l2cVar2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    g19.r(ym6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    ym6Var2.x = true;
                    if (!ym6Var2.w) {
                    }
                    lgd lgdVar2 = new lgd();
                    lgdVar2.call = ym6Var2.f;
                    lgdVar2.source = i3;
                    ConnectionsManager.getInstance(ym6Var2.e).sendRequest(lgdVar2, new vm6(ym6Var2, b));
                }
                break;
        }
    }
}
