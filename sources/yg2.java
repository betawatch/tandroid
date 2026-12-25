// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class yg2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh2 b;

    public /* synthetic */ yg2(dh2 dh2Var, byte b) {
        this.a = b;
        this.b = dh2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final dh2 dh2Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() { // from class: zg2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                dh2 dh2Var2 = dh2Var;
                                dh2Var2.N = elapsedRealtime;
                                dh2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    cq7.w1(dh2Var2.C.a).p4(groupparticipants.users, false);
                                    cq7.w1(dh2Var2.C.a).i4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = dh2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (e41.a) {
                                            y50.q(dh2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        v28.f(dh2Var2.C.a).k(v28.x2, Long.valueOf(dh2Var2.c), Long.valueOf(dh2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                dh2 dh2Var3 = dh2Var;
                                if (!z) {
                                    dh2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    dh2Var3.b = groupcall.call;
                                    cq7.w1(dh2Var3.C.a).p4(groupcall.users, false);
                                    cq7.w1(dh2Var3.C.a).i4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    dh2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                dh2Var.getClass();
                if (tLObject != null) {
                    cq7.w1(dh2Var.C.a).e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 2:
                dh2Var.getClass();
                if (tLObject != null) {
                    cq7.w1(dh2Var.C.a).e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                dh2Var.getClass();
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: zg2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                dh2 dh2Var2 = dh2Var;
                                dh2Var2.N = elapsedRealtime;
                                dh2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    cq7.w1(dh2Var2.C.a).p4(groupparticipants.users, false);
                                    cq7.w1(dh2Var2.C.a).i4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = dh2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (e41.a) {
                                            y50.q(dh2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        v28.f(dh2Var2.C.a).k(v28.x2, Long.valueOf(dh2Var2.c), Long.valueOf(dh2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                dh2 dh2Var3 = dh2Var;
                                if (!z) {
                                    dh2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    dh2Var3.b = groupcall.call;
                                    cq7.w1(dh2Var3.C.a).p4(groupcall.users, false);
                                    cq7.w1(dh2Var3.C.a).i4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    dh2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
