// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wd6(xd6 xd6Var, int i, byte b) {
        this.a = b;
        this.b = xd6Var;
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
                xd6 xd6Var = this.b;
                int i2 = this.c;
                xd6Var.getClass();
                ol.d3(new v76((Object) xd6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                xd6 xd6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                xd6Var2.F = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            xd6Var2.w(tL_error);
                            break;
                        } else {
                            ol.d3(new vd6(xd6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    zg7.s1(xd6Var2.e).i4(updates.users, false);
                    zg7.s1(xd6Var2.e).b4(updates.chats, false);
                    ArrayList y0 = zg7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = y0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = y0.get(i4);
                        i4++;
                        xd6Var2.s = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    ol.d3(new x96(xd6Var2, zg7.z0(updates, TL_update.TL_updateGroupCallMessage.class), (byte) 8));
                    zg7.s1(xd6Var2.e).X3(updates, false);
                    boolean z = xd6Var2.q() || ((groupCall = xd6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList y02 = zg7.y0(updates, TL_update.TL_updateGroupCallParticipants.class);
                    int size3 = y02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = y02.get(i5);
                        i5++;
                        TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) obj2;
                        if (tL_updateGroupCallParticipants.call.id == xd6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < tL_updateGroupCallParticipants.participants.size()) {
                                    if (uh3.n(tL_updateGroupCallParticipants.participants.get(i6).peer) == xd6Var2.b) {
                                        xd6Var2.y = tL_updateGroupCallParticipants.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (xd6Var2.y != null) {
                                ArrayList y03 = zg7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                                size = y03.size();
                                TLRPC.TL_dataJSON tL_dataJSON = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = y03.get(i);
                                    i++;
                                    tL_dataJSON = ((TL_update.TL_updateGroupCallConnection) obj3).params;
                                }
                                op8.q(xd6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                xd6Var2.x = true;
                                if (!xd6Var2.w || !xd6Var2.c()) {
                                    TL_phone.leaveGroupCall leavegroupcall = new TL_phone.leaveGroupCall();
                                    leavegroupcall.call = xd6Var2.f;
                                    leavegroupcall.source = i3;
                                    ConnectionsManager.getInstance(xd6Var2.e).sendRequest(leavegroupcall, new ud6(xd6Var2, b));
                                    break;
                                } else {
                                    xd6Var2.y(tL_dataJSON, z);
                                    ol.d3(new vd6(xd6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList y032 = zg7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                    size = y032.size();
                    TLRPC.TL_dataJSON tL_dataJSON2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    op8.q(xd6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    xd6Var2.x = true;
                    if (!xd6Var2.w) {
                    }
                    TL_phone.leaveGroupCall leavegroupcall2 = new TL_phone.leaveGroupCall();
                    leavegroupcall2.call = xd6Var2.f;
                    leavegroupcall2.source = i3;
                    ConnectionsManager.getInstance(xd6Var2.e).sendRequest(leavegroupcall2, new ud6(xd6Var2, b));
                }
                break;
        }
    }
}
