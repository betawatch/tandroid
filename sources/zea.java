// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class zea implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ zea(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x016d, code lost:
    
        if (r9 > r3) goto L83;
     */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v54, types: [boolean] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int i = ((afa) obj).b.out_seq_no;
                int i2 = ((afa) obj2).b.out_seq_no;
                if (i > i2) {
                    return 1;
                }
                return i < i2 ? -1 : 0;
            case 1:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 2:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair4.first).floatValue() > ((Float) pair3.first).floatValue() ? -1 : 0;
            case 3:
                return ((bb0) ((z33) obj)).a.compareTo(((bb0) ((z33) obj2)).a);
            case 4:
                long j = yuc.h(((Integer) obj).intValue()).c0;
                long j2 = yuc.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 5:
                int i3 = ((yva) obj).c;
                int i4 = ((yva) obj2).c;
                if (i3 < i4) {
                    return 1;
                }
                return i3 > i4 ? -1 : 0;
            case 6:
                wwa wwaVar = (wwa) obj;
                wwa wwaVar2 = (wwa) obj2;
                wwa wwaVar3 = xwa.x1;
                long j3 = wwaVar3 == wwaVar ? -200000L : 0L;
                if (!wwaVar.d) {
                    j3 += 100000;
                }
                long j4 = wwaVar3 == wwaVar2 ? -200000L : 0L;
                if (!wwaVar2.d) {
                    j4 += 100000;
                }
                return Long.compare(wwaVar.b + j3, wwaVar2.b + j4);
            case 7:
                return ((a0b) obj2).c - ((a0b) obj).c;
            case 8:
                return ((s5b) obj).a - ((s5b) obj2).a;
            case 9:
                return Float.compare(((s5b) obj).c, ((s5b) obj2).c);
            case 10:
                y5b y5bVar = (y5b) obj;
                y5b y5bVar2 = (y5b) obj2;
                return gu2.a.b(y5bVar.a, y5bVar2.a).b(y5bVar.b, y5bVar2.b).a(y5bVar.c, y5bVar2.c).f();
            case 11:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 12:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 13:
                return (int) (((qib) obj2).d - ((qib) obj).d);
            case 14:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 15:
                b7c b7cVar = (b7c) obj;
                b7c b7cVar2 = (b7c) obj2;
                if (!d7c.k1(b7cVar)) {
                    if (!d7c.k1(b7cVar2)) {
                        ?? r9 = b7cVar.z;
                        ?? r3 = b7cVar2.z;
                        if (r9 == r3) {
                            int i5 = b7cVar.a;
                            int i6 = b7cVar2.a;
                            if (r9 != 0) {
                                if (i5 <= i6) {
                                    if (i5 >= i6) {
                                        return 0;
                                    }
                                }
                            } else if (i5 <= i6) {
                                if (i5 >= i6) {
                                    return 0;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            case 16:
                c7c c7cVar = (c7c) obj;
                c7c c7cVar2 = (c7c) obj2;
                if (c7cVar.b == null && c7cVar.d == null) {
                    return -1;
                }
                if (c7cVar2.b == null && c7cVar2.d == null) {
                    return 1;
                }
                return c7cVar.a.compareTo(c7cVar2.a);
            case 17:
                return Integer.compare(((c7c) obj).Z, ((c7c) obj2).Z);
            case 18:
                return String.valueOf(nof.c(((Integer) obj).intValue())).compareTo(String.valueOf(nof.c(((Integer) obj2).intValue())));
            case 19:
                return (int) (((tbc) obj2).e - ((tbc) obj).e);
            case 20:
                return Long.compare(((TLRPC.PollAnswer) obj).shuffle_hash ^ Long.MIN_VALUE, ((TLRPC.PollAnswer) obj2).shuffle_hash ^ Long.MIN_VALUE);
            case 21:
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
                        int i7 = message != null ? message.date : 0;
                        TLRPC.Message message2 = tL_forumTopic.topMessage;
                        return i7 - (message2 != null ? message2.date : 0);
                    }
                    if (z2) {
                        return -1;
                    }
                } else if (z) {
                    return -1;
                }
                return 1;
            case 22:
                long j5 = yuc.h(((Integer) obj).intValue()).c0;
                long j6 = yuc.h(((Integer) obj2).intValue()).c0;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 23:
                Pair pair5 = (Pair) obj;
                Pair pair6 = (Pair) obj2;
                if (((Float) pair5.first).floatValue() > ((Float) pair6.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair6.first).floatValue() > ((Float) pair5.first).floatValue() ? -1 : 0;
            case 24:
                long j7 = yuc.h(((Integer) obj).intValue()).c0;
                long j8 = yuc.h(((Integer) obj2).intValue()).c0;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            case 25:
                return Integer.compare(((hmd) obj).a.b, ((hmd) obj2).a.b);
            case 26:
                return Long.compare(((gmd) obj).b, ((gmd) obj2).b);
            default:
                return Long.compare(((dnd) obj2).A, ((dnd) obj).A);
        }
    }
}
