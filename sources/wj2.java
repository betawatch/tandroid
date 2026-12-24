// default package

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wj2(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if (r6 <= 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x010d, code lost:
    
        if (r9 <= 0) goto L75;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int i;
        TLRPC.UserStatus userStatus;
        TLRPC.UserStatus userStatus2;
        TLRPC.UserStatus userStatus3;
        TLRPC.UserStatus userStatus4;
        byte b = this.a;
        int i2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                qk2 qk2Var = (qk2) obj3;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) ((TLObject) obj);
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) ((TLObject) obj2);
                long F1 = fi7.F1(channelParticipant.peer);
                long F12 = fi7.F1(channelParticipant2.peer);
                int i3 = -100;
                if (F1 > 0) {
                    TLRPC.User a2 = qk2Var.getMessagesController().a2(Long.valueOf(fi7.F1(channelParticipant.peer)));
                    i = (a2 == null || (userStatus2 = a2.status) == null) ? 0 : a2.self ? i2 + 50000 : userStatus2.expires;
                } else {
                    i = -100;
                }
                if (F12 > 0) {
                    TLRPC.User a22 = qk2Var.getMessagesController().a2(Long.valueOf(fi7.F1(channelParticipant2.peer)));
                    i3 = (a22 == null || (userStatus = a22.status) == null) ? 0 : a22.self ? i2 + 50000 : userStatus.expires;
                }
                if (i <= 0 || i3 <= 0) {
                    if (i < 0) {
                        if (i3 < 0) {
                            if (i <= i3) {
                                if (i >= i3) {
                                }
                            }
                            break;
                        }
                        break;
                    }
                    if (i != 0 || i3 == 0) {
                        if ((i3 >= 0 || i <= 0) && (i3 != 0 || i == 0)) {
                        }
                    }
                } else if (i <= i3) {
                    if (i >= i3) {
                    }
                }
                break;
            default:
                dq5 dq5Var = (dq5) obj3;
                TLRPC.User a23 = pq7.v1(dq5Var.a).a2(Long.valueOf(fi7.F1(((TLRPC.ChannelParticipant) ((TLObject) obj)).peer)));
                TLRPC.User a24 = pq7.v1(dq5Var.a).a2(Long.valueOf(fi7.F1(((TLRPC.ChannelParticipant) ((TLObject) obj2)).peer)));
                int i4 = (a23 == null || (userStatus4 = a23.status) == null) ? 0 : a23.self ? i2 + 50000 : userStatus4.expires;
                int i5 = (a24 == null || (userStatus3 = a24.status) == null) ? 0 : a24.self ? i2 + 50000 : userStatus3.expires;
                if (i4 <= 0 || i5 <= 0) {
                    if (i4 < 0) {
                        if (i5 < 0) {
                            if (i4 <= i5) {
                                if (i4 >= i5) {
                                }
                            }
                            break;
                        }
                        break;
                    }
                    if (i4 != 0 || i5 == 0) {
                        if ((i5 >= 0 || i4 <= 0) && (i5 != 0 || i4 == 0)) {
                        }
                    }
                } else if (i4 <= i5) {
                    if (i4 >= i5) {
                    }
                }
                break;
        }
        return 1;
    }
}
