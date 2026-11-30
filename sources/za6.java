// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class za6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ za6(ab6 ab6Var, int i, byte b) {
        this.a = b;
        this.b = ab6Var;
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
                ab6 ab6Var = this.b;
                int i2 = this.c;
                ab6Var.getClass();
                gl.d3(new a56((Object) ab6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                ab6 ab6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                ab6Var2.F = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            ab6Var2.w(tL_error);
                            break;
                        } else {
                            gl.d3(new ya6(ab6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ce7.s1(ab6Var2.e).j4(updates.users, false);
                    ce7.s1(ab6Var2.e).c4(updates.chats, false);
                    ArrayList y0 = ce7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = y0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = y0.get(i4);
                        i4++;
                        ab6Var2.s = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    gl.d3(new c76(ab6Var2, ce7.z0(updates, TL_update.TL_updateGroupCallMessage.class), (byte) 8));
                    ce7.s1(ab6Var2.e).Y3(updates, false);
                    boolean z = ab6Var2.q() || ((groupCall = ab6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList y02 = ce7.y0(updates, TL_update.TL_updateGroupCallParticipants.class);
                    int size3 = y02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = y02.get(i5);
                        i5++;
                        TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) obj2;
                        if (tL_updateGroupCallParticipants.call.id == ab6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < tL_updateGroupCallParticipants.participants.size()) {
                                    if (fg3.n(tL_updateGroupCallParticipants.participants.get(i6).peer) == ab6Var2.b) {
                                        ab6Var2.y = tL_updateGroupCallParticipants.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (ab6Var2.y != null) {
                                ArrayList y03 = ce7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                                size = y03.size();
                                TLRPC.TL_dataJSON tL_dataJSON = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = y03.get(i);
                                    i++;
                                    tL_dataJSON = ((TL_update.TL_updateGroupCallConnection) obj3).params;
                                }
                                km8.q(ab6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                ab6Var2.x = true;
                                if (!ab6Var2.w || !ab6Var2.c()) {
                                    TL_phone.leaveGroupCall leavegroupcall = new TL_phone.leaveGroupCall();
                                    leavegroupcall.call = ab6Var2.f;
                                    leavegroupcall.source = i3;
                                    ConnectionsManager.getInstance(ab6Var2.e).sendRequest(leavegroupcall, new xa6(ab6Var2, b));
                                    break;
                                } else {
                                    ab6Var2.y(tL_dataJSON, z);
                                    gl.d3(new ya6(ab6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList y032 = ce7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                    size = y032.size();
                    TLRPC.TL_dataJSON tL_dataJSON2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    km8.q(ab6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    ab6Var2.x = true;
                    if (!ab6Var2.w) {
                    }
                    TL_phone.leaveGroupCall leavegroupcall2 = new TL_phone.leaveGroupCall();
                    leavegroupcall2.call = ab6Var2.f;
                    leavegroupcall2.source = i3;
                    ConnectionsManager.getInstance(ab6Var2.e).sendRequest(leavegroupcall2, new xa6(ab6Var2, b));
                }
                break;
        }
    }
}
