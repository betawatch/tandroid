// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class vm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vm6(wm6 wm6Var, int i, byte b) {
        this.a = b;
        this.b = wm6Var;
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
                wm6 wm6Var = this.b;
                int i2 = this.c;
                wm6Var.getClass();
                an.h3(new ug6((Object) wm6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                wm6 wm6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                wm6Var2.I = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            wm6Var2.w(tL_error);
                            break;
                        } else {
                            an.h3(new um6(wm6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    wp7.w1(wm6Var2.e).q4(updates.users, false);
                    wp7.w1(wm6Var2.e).j4(updates.chats, false);
                    ArrayList z0 = wp7.z0(updates, xac.class);
                    int size2 = z0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = z0.get(i4);
                        i4++;
                        wm6Var2.s = ((xac) obj).call;
                    }
                    an.h3(new fc6(wm6Var2, wp7.A0(updates, bbc.class), (byte) 22));
                    wp7.w1(wm6Var2.e).f4(updates, false);
                    boolean z = wm6Var2.q() || ((groupCall = wm6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList z02 = wp7.z0(updates, cbc.class);
                    int size3 = z02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = z02.get(i5);
                        i5++;
                        cbc cbcVar = (cbc) obj2;
                        if (cbcVar.call.id == wm6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < cbcVar.participants.size()) {
                                    if (cm3.n(cbcVar.participants.get(i6).peer) == wm6Var2.b) {
                                        wm6Var2.y = cbcVar.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (wm6Var2.y != null) {
                                ArrayList z03 = wp7.z0(updates, zac.class);
                                size = z03.size();
                                e1c e1cVar = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = z03.get(i);
                                    i++;
                                    e1cVar = ((zac) obj3).params;
                                }
                                g09.r(wm6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                wm6Var2.x = true;
                                if (!wm6Var2.w || !wm6Var2.c()) {
                                    bfd bfdVar = new bfd();
                                    bfdVar.call = wm6Var2.f;
                                    bfdVar.source = i3;
                                    ConnectionsManager.getInstance(wm6Var2.e).sendRequest(bfdVar, new tm6(wm6Var2, b));
                                    break;
                                } else {
                                    wm6Var2.y(e1cVar, z);
                                    an.h3(new um6(wm6Var2, b));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList z032 = wp7.z0(updates, zac.class);
                    size = z032.size();
                    e1c e1cVar2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    g09.r(wm6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    wm6Var2.x = true;
                    if (!wm6Var2.w) {
                    }
                    bfd bfdVar2 = new bfd();
                    bfdVar2.call = wm6Var2.f;
                    bfdVar2.source = i3;
                    ConnectionsManager.getInstance(wm6Var2.e).sendRequest(bfdVar2, new tm6(wm6Var2, b));
                }
                break;
        }
    }
}
