// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class zfa implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ zfa(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0192, code lost:
    
        if (r9 > r3) goto L90;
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
                int i = ((aga) obj).b.out_seq_no;
                int i2 = ((aga) obj2).b.out_seq_no;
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
                return ((bb0) ((b43) obj)).a.compareTo(((bb0) ((b43) obj2)).a);
            case 4:
                long j = hwc.h(((Integer) obj).intValue()).c0;
                long j2 = hwc.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 5:
                int i3 = ((ywa) obj).c;
                int i4 = ((ywa) obj2).c;
                if (i3 < i4) {
                    return 1;
                }
                return i3 > i4 ? -1 : 0;
            case 6:
                xxa xxaVar = (xxa) obj;
                xxa xxaVar2 = (xxa) obj2;
                xxa xxaVar3 = yxa.x1;
                long j3 = xxaVar3 == xxaVar ? -200000L : 0L;
                if (!xxaVar.d) {
                    j3 += 100000;
                }
                long j4 = xxaVar3 == xxaVar2 ? -200000L : 0L;
                if (!xxaVar2.d) {
                    j4 += 100000;
                }
                return Long.compare(xxaVar.b + j3, xxaVar2.b + j4);
            case 7:
                return ((a1b) obj2).c - ((a1b) obj).c;
            case 8:
                return ((r6b) obj).a - ((r6b) obj2).a;
            case 9:
                return Float.compare(((r6b) obj).c, ((r6b) obj2).c);
            case 10:
                x6b x6bVar = (x6b) obj;
                x6b x6bVar2 = (x6b) obj2;
                return iu2.a.b(x6bVar.a, x6bVar2.a).b(x6bVar.b, x6bVar2.b).a(x6bVar.c, x6bVar2.c).f();
            case 11:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 12:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 13:
                return (int) (((pjb) obj2).d - ((pjb) obj).d);
            case 14:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 15:
                j8c j8cVar = (j8c) obj;
                j8c j8cVar2 = (j8c) obj2;
                if (!l8c.k1(j8cVar)) {
                    if (!l8c.k1(j8cVar2)) {
                        ?? r9 = j8cVar.z;
                        ?? r3 = j8cVar2.z;
                        if (r9 == r3) {
                            int i5 = j8cVar.a;
                            int i6 = j8cVar2.a;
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
                k8c k8cVar = (k8c) obj;
                k8c k8cVar2 = (k8c) obj2;
                if (k8cVar.b == null && k8cVar.d == null) {
                    return -1;
                }
                if (k8cVar2.b == null && k8cVar2.d == null) {
                    return 1;
                }
                return k8cVar.a.compareTo(k8cVar2.a);
            case 17:
                return Integer.compare(((k8c) obj).Z, ((k8c) obj2).Z);
            case 18:
                return String.valueOf(tpf.c(((Integer) obj).intValue())).compareTo(String.valueOf(tpf.c(((Integer) obj2).intValue())));
            case 19:
                fcc fccVar = (fcc) obj;
                fcc fccVar2 = (fcc) obj2;
                int i7 = fccVar.a;
                int i8 = fccVar2.a;
                return i7 != i8 ? Integer.compare(i7, i8) : Float.compare(fccVar.b, fccVar2.b);
            case 20:
                return Integer.compare(((fcc) obj2).a, ((fcc) obj).a);
            case 21:
                return (int) (((edc) obj2).e - ((edc) obj).e);
            case 22:
                return Long.compare(((TLRPC.PollAnswer) obj).shuffle_hash ^ Long.MIN_VALUE, ((TLRPC.PollAnswer) obj2).shuffle_hash ^ Long.MIN_VALUE);
            case 23:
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
                        int i9 = message != null ? message.date : 0;
                        TLRPC.Message message2 = tL_forumTopic.topMessage;
                        return i9 - (message2 != null ? message2.date : 0);
                    }
                    if (z2) {
                        return -1;
                    }
                } else if (z) {
                    return -1;
                }
                return 1;
            case 24:
                long j5 = hwc.h(((Integer) obj).intValue()).c0;
                long j6 = hwc.h(((Integer) obj2).intValue()).c0;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 25:
                Pair pair5 = (Pair) obj;
                Pair pair6 = (Pair) obj2;
                if (((Float) pair5.first).floatValue() > ((Float) pair6.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair6.first).floatValue() > ((Float) pair5.first).floatValue() ? -1 : 0;
            case 26:
                long j7 = hwc.h(((Integer) obj).intValue()).c0;
                long j8 = hwc.h(((Integer) obj2).intValue()).c0;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            case 27:
                return Integer.compare(((pnd) obj).a.b, ((pnd) obj2).a.b);
            case 28:
                return Long.compare(((ond) obj).b, ((ond) obj2).b);
            default:
                return Long.compare(((lod) obj2).A, ((lod) obj).A);
        }
    }
}
