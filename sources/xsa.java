// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class xsa implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ xsa(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x016d, code lost:
    
        if (r5 > r3) goto L83;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v16, types: [boolean] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((ysa) obj).a - ((ysa) obj2).a;
            case 1:
                return Float.compare(((ysa) obj).c, ((ysa) obj2).c);
            case 2:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 3:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 4:
                return (int) (((q5b) obj2).d - ((q5b) obj).d);
            case 5:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 6:
                utb utbVar = (utb) obj;
                utb utbVar2 = (utb) obj2;
                if (!wtb.j1(utbVar)) {
                    if (!wtb.j1(utbVar2)) {
                        ?? r5 = utbVar.z;
                        ?? r3 = utbVar2.z;
                        if (r5 == r3) {
                            int i = utbVar.a;
                            int i2 = utbVar2.a;
                            if (r5 != 0) {
                                if (i <= i2) {
                                    if (i >= i2) {
                                        return 0;
                                    }
                                }
                            } else if (i <= i2) {
                                if (i >= i2) {
                                    return 0;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            case 7:
                vtb vtbVar = (vtb) obj;
                vtb vtbVar2 = (vtb) obj2;
                if (vtbVar.b == null && vtbVar.d == null) {
                    return -1;
                }
                if (vtbVar2.b == null && vtbVar2.d == null) {
                    return 1;
                }
                return vtbVar.a.compareTo(vtbVar2.a);
            case 8:
                return Integer.compare(((vtb) obj).W, ((vtb) obj2).W);
            case 9:
                return String.valueOf(y6f.c(((Integer) obj).intValue())).compareTo(String.valueOf(y6f.c(((Integer) obj2).intValue())));
            case 10:
                return (int) (((byb) obj2).e - ((byb) obj).e);
            case 11:
                return Long.compare(((TLRPC.PollAnswer) obj).shuffle_hash ^ Long.MIN_VALUE, ((TLRPC.PollAnswer) obj2).shuffle_hash ^ Long.MIN_VALUE);
            case 12:
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj2;
                boolean z = tL_forumTopic.hidden;
                if (z == tL_forumTopic2.hidden) {
                    boolean z2 = tL_forumTopic.pinned;
                    boolean z3 = tL_forumTopic2.pinned;
                    if (z2 == z3) {
                        if (z2 && z3) {
                            return tL_forumTopic.pinnedOrder - tL_forumTopic2.pinnedOrder;
                        }
                        TLRPC.Message message = tL_forumTopic2.topMessage;
                        int i3 = message != null ? message.date : 0;
                        TLRPC.Message message2 = tL_forumTopic.topMessage;
                        return i3 - (message2 != null ? message2.date : 0);
                    }
                    if (z2) {
                        return -1;
                    }
                } else if (z) {
                    return -1;
                }
                return 1;
            case 13:
                long j = xgc.h(((Integer) obj).intValue()).Z;
                long j2 = xgc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 14:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 15:
                long j3 = xgc.h(((Integer) obj).intValue()).Z;
                long j4 = xgc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 16:
                return Integer.compare(((d6d) obj).a.b, ((d6d) obj2).a.b);
            case 17:
                return Long.compare(((c6d) obj).b, ((c6d) obj2).b);
            default:
                return Long.compare(((x6d) obj2).A, ((x6d) obj).A);
        }
    }
}
