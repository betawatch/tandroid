// default package

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                yl ylVar = (yl) obj;
                yl ylVar2 = (yl) obj2;
                int i5 = ylVar.b;
                int i6 = ylVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = ylVar.c) < (i2 = ylVar2.c)) {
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
                long j = ((b80) obj2).e;
                long j2 = ((b80) obj).e;
                if (j > j2) {
                    return -1;
                }
                return j < j2 ? 1 : 0;
            case 5:
                return ((ne0) obj2).b - ((ne0) obj).b;
            case 6:
                return ((ne0) obj2).b - ((ne0) obj).b;
            case 7:
                return Integer.compare(((is4) obj2).k, ((is4) obj).k);
            case 8:
                gi0 gi0Var = (gi0) obj;
                gi0 gi0Var2 = (gi0) obj2;
                int compare = Integer.compare(gi0Var.c, gi0Var2.c);
                return compare == 0 ? gi0Var.b.compareTo(gi0Var2.b) : compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((d11) obj2).b, ((d11) obj).b);
            case 11:
                return Long.compare(((k71) obj).c, ((k71) obj2).c);
            case 12:
                long j3 = ((f81) obj2).c;
                long j4 = ((f81) obj).c;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 13:
                return Long.compare(((h81) obj2).g, ((h81) obj).g);
            case 14:
                long j5 = ((o81) obj2).c;
                long j6 = ((o81) obj).c;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 15:
                return Integer.compare(((xa1) obj2).b, ((xa1) obj).b);
            case 16:
                return Integer.compare(((xa1) obj).c, ((xa1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((lf1) obj2).b, ((lf1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((db7) obj).f1() - ((db7) obj2).f1();
            case 21:
                return ((db7) obj2).f1() - ((db7) obj).f1();
            case 22:
                return ((db7) obj2).f1() - ((db7) obj).f1();
            case 23:
                return ((hh9) obj2).a.getTop() - ((hh9) obj).a.getTop();
            case 24:
                xd2 xd2Var = (xd2) obj;
                xd2 xd2Var2 = (xd2) obj2;
                float f = xd2Var.e;
                float f2 = xd2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = xd2Var.d) > (i4 = xd2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return bm.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int l0 = ji2.l0(tLObject);
                int l02 = ji2.l0(tLObject2);
                if (l0 > l02) {
                    return 1;
                }
                if (l0 < l02) {
                    return -1;
                }
                if ((tLObject instanceof TLRPC.ChannelParticipant) && (tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return (int) (db7.C1(((TLRPC.ChannelParticipant) tLObject).peer) - db7.C1(((TLRPC.ChannelParticipant) tLObject2).peer));
                }
                return 0;
            case 27:
                int l03 = ji2.l0((TLObject) obj);
                int l04 = ji2.l0((TLObject) obj2);
                if (l03 > l04) {
                    return 1;
                }
                return l03 < l04 ? -1 : 0;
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
