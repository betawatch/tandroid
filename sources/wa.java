// default package

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ wa(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int lambda$initCamera$0;
        int i3;
        int i4;
        switch (this.a) {
            case 0:
                return (int) (((hb) obj2).c - ((hb) obj).c);
            case 1:
                return (int) (((hb) obj2).c - ((hb) obj).c);
            case 2:
                xm xmVar = (xm) obj;
                xm xmVar2 = (xm) obj2;
                int i5 = xmVar.b;
                int i6 = xmVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = xmVar.c) < (i2 = xmVar2.c)) {
                        return 1;
                    }
                    if (i <= i2) {
                        return 0;
                    }
                }
                return -1;
            case 3:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
            case 4:
                long j = ((k90) obj2).e;
                long j2 = ((k90) obj).e;
                if (j > j2) {
                    return -1;
                }
                return j < j2 ? 1 : 0;
            case 5:
                return ((wf0) obj2).b - ((wf0) obj).b;
            case 6:
                return ((wf0) obj2).b - ((wf0) obj).b;
            case 7:
                return Integer.compare(((bx4) obj2).k, ((bx4) obj).k);
            case 8:
                pj0 pj0Var = (pj0) obj;
                pj0 pj0Var2 = (pj0) obj2;
                int compare = Integer.compare(pj0Var.c, pj0Var2.c);
                return compare == 0 ? pj0Var.b.compareTo(pj0Var2.b) : compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((m21) obj2).b, ((m21) obj).b);
            case 11:
                return Long.compare(((u81) obj).c, ((u81) obj2).c);
            case 12:
                long j3 = ((p91) obj2).c;
                long j4 = ((p91) obj).c;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 13:
                return Long.compare(((r91) obj2).g, ((r91) obj).g);
            case 14:
                long j5 = ((z91) obj2).c;
                long j6 = ((z91) obj).c;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 15:
                return Integer.compare(((gc1) obj2).b, ((gc1) obj).b);
            case 16:
                return Integer.compare(((gc1) obj).c, ((gc1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((ug1) obj2).b, ((ug1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((hh7) obj).i1() - ((hh7) obj2).i1();
            case 21:
                return ((hh7) obj2).i1() - ((hh7) obj).i1();
            case 22:
                return ((hh7) obj2).i1() - ((hh7) obj).i1();
            case 23:
                return ((qo9) obj2).a.getTop() - ((qo9) obj).a.getTop();
            case 24:
                tf2 tf2Var = (tf2) obj;
                tf2 tf2Var2 = (tf2) obj2;
                float f = tf2Var.e;
                float f2 = tf2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = tf2Var.d) > (i4 = tf2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return an.A(((cbc) obj).version, ((cbc) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int s0 = gk2.s0(tLObject);
                int s02 = gk2.s0(tLObject2);
                if (s0 > s02) {
                    return 1;
                }
                if (s0 < s02) {
                    return -1;
                }
                if ((tLObject instanceof TLRPC.ChannelParticipant) && (tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return (int) (hh7.F1(((TLRPC.ChannelParticipant) tLObject).peer) - hh7.F1(((TLRPC.ChannelParticipant) tLObject2).peer));
                }
                return 0;
            case 27:
                int s03 = gk2.s0((TLObject) obj);
                int s04 = gk2.s0((TLObject) obj2);
                if (s03 > s04) {
                    return 1;
                }
                return s03 < s04 ? -1 : 0;
            case 28:
                long j7 = ((TLRPC.TL_contact) obj).user_id;
                long j8 = ((TLRPC.TL_contact) obj2).user_id;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            default:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    }
}
