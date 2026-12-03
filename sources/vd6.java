// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vd6(wd6 wd6Var, int i, byte b) {
        this.a = b;
        this.b = wd6Var;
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
                wd6 wd6Var = this.b;
                int i2 = this.c;
                wd6Var.getClass();
                ol.d3(new u76((Object) wd6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                wd6 wd6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                wd6Var2.F = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            wd6Var2.w(tL_error);
                            break;
                        } else {
                            ol.d3(new ud6(wd6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    yg7.s1(wd6Var2.e).i4(updates.users, false);
                    yg7.s1(wd6Var2.e).b4(updates.chats, false);
                    ArrayList y0 = yg7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = y0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = y0.get(i4);
                        i4++;
                        wd6Var2.s = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    ol.d3(new w96(wd6Var2, yg7.z0(updates, TL_update.TL_updateGroupCallMessage.class), (byte) 8));
                    yg7.s1(wd6Var2.e).X3(updates, false);
                    boolean z = wd6Var2.q() || ((groupCall = wd6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList y02 = yg7.y0(updates, TL_update.TL_updateGroupCallParticipants.class);
                    int size3 = y02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = y02.get(i5);
                        i5++;
                        TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) obj2;
                        if (tL_updateGroupCallParticipants.call.id == wd6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < tL_updateGroupCallParticipants.participants.size()) {
                                    if (uh3.n(tL_updateGroupCallParticipants.participants.get(i6).peer) == wd6Var2.b) {
                                        wd6Var2.y = tL_updateGroupCallParticipants.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (wd6Var2.y != null) {
                                ArrayList y03 = yg7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                                size = y03.size();
                                TLRPC.TL_dataJSON tL_dataJSON = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = y03.get(i);
                                    i++;
                                    tL_dataJSON = ((TL_update.TL_updateGroupCallConnection) obj3).params;
                                }
                                np8.q(wd6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                wd6Var2.x = true;
                                if (!wd6Var2.w || !wd6Var2.c()) {
                                    TL_phone.leaveGroupCall leavegroupcall = new TL_phone.leaveGroupCall();
                                    leavegroupcall.call = wd6Var2.f;
                                    leavegroupcall.source = i3;
                                    ConnectionsManager.getInstance(wd6Var2.e).sendRequest(leavegroupcall, new td6(wd6Var2, b));
                                    break;
                                } else {
                                    wd6Var2.y(tL_dataJSON, z);
                                    ol.d3(new ud6(wd6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList y032 = yg7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                    size = y032.size();
                    TLRPC.TL_dataJSON tL_dataJSON2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    np8.q(wd6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    wd6Var2.x = true;
                    if (!wd6Var2.w) {
                    }
                    TL_phone.leaveGroupCall leavegroupcall2 = new TL_phone.leaveGroupCall();
                    leavegroupcall2.call = wd6Var2.f;
                    leavegroupcall2.source = i3;
                    ConnectionsManager.getInstance(wd6Var2.e).sendRequest(leavegroupcall2, new td6(wd6Var2, b));
                }
                break;
        }
    }
}
