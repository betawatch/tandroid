// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class v5a implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ v5a(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x016d, code lost:
    
        if (r9 > r3) goto L83;
     */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v56, types: [boolean] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return nm.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 1:
                int i = ((x5a) obj).b.out_seq_no;
                int i2 = ((x5a) obj2).b.out_seq_no;
                if (i > i2) {
                    return 1;
                }
                return i < i2 ? -1 : 0;
            case 2:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 3:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair4.first).floatValue() > ((Float) pair3.first).floatValue() ? -1 : 0;
            case 4:
                return ((ja0) ((y03) obj)).a.compareTo(((ja0) ((y03) obj2)).a);
            case 5:
                long j = b6f.h(((Integer) obj).intValue()).c0;
                long j2 = b6f.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 6:
                int i3 = ((gma) obj).c;
                int i4 = ((gma) obj2).c;
                if (i3 < i4) {
                    return 1;
                }
                return i3 > i4 ? -1 : 0;
            case 7:
                ena enaVar = (ena) obj;
                ena enaVar2 = (ena) obj2;
                ena enaVar3 = fna.x1;
                long j3 = enaVar3 == enaVar ? -200000L : 0L;
                if (!enaVar.d) {
                    j3 += 100000;
                }
                long j4 = enaVar3 == enaVar2 ? -200000L : 0L;
                if (!enaVar2.d) {
                    j4 += 100000;
                }
                return Long.compare(enaVar.b + j3, enaVar2.b + j4);
            case 8:
                return ((wpa) obj2).c - ((wpa) obj).c;
            case 9:
                return ((iva) obj).a - ((iva) obj2).a;
            case 10:
                return Float.compare(((iva) obj).c, ((iva) obj2).c);
            case 11:
                ova ovaVar = (ova) obj;
                ova ovaVar2 = (ova) obj2;
                return lr2.a.b(ovaVar.a, ovaVar2.a).b(ovaVar.b, ovaVar2.b).a(ovaVar.c, ovaVar2.c).f();
            case 12:
                return ((dmc) obj2).date - ((dmc) obj).date;
            case 13:
                return ((dmc) obj2).date - ((dmc) obj).date;
            case 14:
                return (int) (((e8b) obj2).d - ((e8b) obj).d);
            case 15:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 16:
                yie yieVar = (yie) obj;
                yie yieVar2 = (yie) obj2;
                if (!aje.k1(yieVar)) {
                    if (!aje.k1(yieVar2)) {
                        ?? r9 = yieVar.z;
                        ?? r3 = yieVar2.z;
                        if (r9 == r3) {
                            int i5 = yieVar.a;
                            int i6 = yieVar2.a;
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
            case 17:
                zie zieVar = (zie) obj;
                zie zieVar2 = (zie) obj2;
                if (zieVar.b == null && zieVar.d == null) {
                    return -1;
                }
                if (zieVar2.b == null && zieVar2.d == null) {
                    return 1;
                }
                return zieVar.a.compareTo(zieVar2.a);
            case 18:
                return Integer.compare(((zie) obj).Z, ((zie) obj2).Z);
            case 19:
                return String.valueOf(g0i.c(((Integer) obj).intValue())).compareTo(String.valueOf(g0i.c(((Integer) obj2).intValue())));
            case 20:
                return (int) (((kne) obj2).e - ((kne) obj).e);
            case 21:
                return Long.compare(((TLRPC.PollAnswer) obj).shuffle_hash ^ Long.MIN_VALUE, ((TLRPC.PollAnswer) obj2).shuffle_hash ^ Long.MIN_VALUE);
            case 22:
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
            case 23:
                long j5 = b6f.h(((Integer) obj).intValue()).c0;
                long j6 = b6f.h(((Integer) obj2).intValue()).c0;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 24:
                Pair pair5 = (Pair) obj;
                Pair pair6 = (Pair) obj2;
                if (((Float) pair5.first).floatValue() > ((Float) pair6.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair6.first).floatValue() > ((Float) pair5.first).floatValue() ? -1 : 0;
            case 25:
                long j7 = b6f.h(((Integer) obj).intValue()).c0;
                long j8 = b6f.h(((Integer) obj2).intValue()).c0;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            case 26:
                return Integer.compare(((gxf) obj).a.b, ((gxf) obj2).a.b);
            case 27:
                return Long.compare(((fxf) obj).b, ((fxf) obj2).b);
            default:
                return Long.compare(((cyf) obj2).A, ((cyf) obj).A);
        }
    }
}
