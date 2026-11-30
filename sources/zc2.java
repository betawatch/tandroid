// default package

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zc2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed2 b;

    public /* synthetic */ zc2(ed2 ed2Var, byte b) {
        this.a = b;
        this.b = ed2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final ed2 ed2Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() { // from class: ad2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                ed2 ed2Var2 = ed2Var;
                                ed2Var2.N = elapsedRealtime;
                                ed2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ef7.s1(ed2Var2.C.a).j4(groupparticipants.users, false);
                                    ef7.s1(ed2Var2.C.a).c4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = ed2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (g11.a) {
                                            b00.q(ed2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        lq7.f(ed2Var2.C.a).k(lq7.v2, Long.valueOf(ed2Var2.c), Long.valueOf(ed2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                ed2 ed2Var3 = ed2Var;
                                if (!z) {
                                    ed2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    ed2Var3.b = groupcall.call;
                                    ef7.s1(ed2Var3.C.a).j4(groupcall.users, false);
                                    ef7.s1(ed2Var3.C.a).c4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    ed2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                ed2Var.getClass();
                if (tLObject != null) {
                    ef7.s1(ed2Var.C.a).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 2:
                ed2Var.getClass();
                if (tLObject != null) {
                    ef7.s1(ed2Var.C.a).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                ed2Var.getClass();
                final byte b3 = 1;
                hl.d3(new Runnable() { // from class: ad2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                ed2 ed2Var2 = ed2Var;
                                ed2Var2.N = elapsedRealtime;
                                ed2Var2.O = false;
                                if (tLObject2 != null) {
                                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                                    ef7.s1(ed2Var2.C.a).j4(groupparticipants.users, false);
                                    ef7.s1(ed2Var2.C.a).c4(groupparticipants.chats, false);
                                    TLRPC.GroupCall groupCall = ed2Var2.b;
                                    int i = groupCall.participants_count;
                                    int i2 = groupparticipants.count;
                                    if (i != i2) {
                                        groupCall.participants_count = i2;
                                        if (g11.a) {
                                            b00.q(ed2Var2.b.participants_count, new StringBuilder("new participants reload count "));
                                        }
                                        lq7.f(ed2Var2.C.a).k(lq7.v2, Long.valueOf(ed2Var2.c), Long.valueOf(ed2Var2.b.id), Boolean.FALSE);
                                        break;
                                    }
                                }
                                break;
                            default:
                                boolean z = tLObject2 instanceof TL_phone.groupCall;
                                ed2 ed2Var3 = ed2Var;
                                if (!z) {
                                    ed2Var3.getClass();
                                    break;
                                } else {
                                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                                    ed2Var3.b = groupcall.call;
                                    ef7.s1(ed2Var3.C.a).j4(groupcall.users, false);
                                    ef7.s1(ed2Var3.C.a).c4(groupcall.chats, false);
                                    ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
                                    String str = groupcall.participants_next_offset;
                                    TLRPC.GroupCall groupCall2 = groupcall.call;
                                    ed2Var3.n(arrayList, true, "", str, groupCall2.version, groupCall2.participants_count);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
