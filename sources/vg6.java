// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class vg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vg6(wg6 wg6Var, int i, byte b) {
        this.a = b;
        this.b = wg6Var;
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
        r3c r3cVar;
        switch (this.a) {
            case 0:
                wg6 wg6Var = this.b;
                int i2 = this.c;
                wg6Var.getClass();
                nm.h3(new ya6((Object) wg6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                wg6 wg6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                wg6Var2.I = false;
                if (!(tLObject instanceof y1d)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            wg6Var2.w(tL_error);
                            break;
                        } else {
                            nm.h3(new ug6(wg6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    y1d y1dVar = (y1d) tLObject;
                    mk7.w1(wg6Var2.e).o4(y1dVar.users, false);
                    mk7.w1(wg6Var2.e).h4(y1dVar.chats, false);
                    ArrayList z0 = mk7.z0(y1dVar, ayc.class);
                    int size2 = z0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = z0.get(i4);
                        i4++;
                        wg6Var2.s = ((ayc) obj).call;
                    }
                    nm.h3(new m66(wg6Var2, mk7.A0(y1dVar, eyc.class), (byte) 22));
                    mk7.w1(wg6Var2.e).d4(y1dVar, false);
                    boolean z = wg6Var2.q() || ((r3cVar = wg6Var2.s) != null && r3cVar.rtmp_stream);
                    ArrayList z02 = mk7.z0(y1dVar, fyc.class);
                    int size3 = z02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = z02.get(i5);
                        i5++;
                        fyc fycVar = (fyc) obj2;
                        if (fycVar.call.id == wg6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < fycVar.participants.size()) {
                                    if (gj3.n(fycVar.participants.get(i6).peer) == wg6Var2.b) {
                                        wg6Var2.y = fycVar.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (wg6Var2.y != null) {
                                ArrayList z03 = mk7.z0(y1dVar, cyc.class);
                                size = z03.size();
                                d0c d0cVar = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = z03.get(i);
                                    i++;
                                    d0cVar = ((cyc) obj3).params;
                                }
                                nu8.r(wg6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                wg6Var2.x = true;
                                if (!wg6Var2.w || !wg6Var2.c()) {
                                    gbe gbeVar = new gbe();
                                    gbeVar.call = wg6Var2.f;
                                    gbeVar.source = i3;
                                    ConnectionsManager.getInstance(wg6Var2.e).sendRequest(gbeVar, new tg6(wg6Var2, b));
                                    break;
                                } else {
                                    wg6Var2.y(d0cVar, z);
                                    nm.h3(new ug6(wg6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList z032 = mk7.z0(y1dVar, cyc.class);
                    size = z032.size();
                    d0c d0cVar2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    nu8.r(wg6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    wg6Var2.x = true;
                    if (!wg6Var2.w) {
                    }
                    gbe gbeVar2 = new gbe();
                    gbeVar2.call = wg6Var2.f;
                    gbeVar2.source = i3;
                    ConnectionsManager.getInstance(wg6Var2.e).sendRequest(gbeVar2, new tg6(wg6Var2, b));
                }
                break;
        }
    }
}
