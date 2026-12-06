// default package

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ va(byte b) {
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
                return (int) (((gb) obj2).c - ((gb) obj).c);
            case 1:
                return (int) (((gb) obj2).c - ((gb) obj).c);
            case 2:
                rl rlVar = (rl) obj;
                rl rlVar2 = (rl) obj2;
                int i5 = rlVar.b;
                int i6 = rlVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = rlVar.c) < (i2 = rlVar2.c)) {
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
                long j = ((v70) obj2).e;
                long j2 = ((v70) obj).e;
                if (j > j2) {
                    return -1;
                }
                return j < j2 ? 1 : 0;
            case 5:
                return ((he0) obj2).b - ((he0) obj).b;
            case 6:
                return ((he0) obj2).b - ((he0) obj).b;
            case 7:
                return Integer.compare(((or4) obj2).k, ((or4) obj).k);
            case 8:
                ai0 ai0Var = (ai0) obj;
                ai0 ai0Var2 = (ai0) obj2;
                int compare = Integer.compare(ai0Var.c, ai0Var2.c);
                return compare == 0 ? ai0Var.b.compareTo(ai0Var2.b) : compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((y01) obj2).b, ((y01) obj).b);
            case 11:
                return Long.compare(((c71) obj).c, ((c71) obj2).c);
            case 12:
                long j3 = ((x71) obj2).c;
                long j4 = ((x71) obj).c;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 13:
                return Long.compare(((z71) obj2).g, ((z71) obj).g);
            case 14:
                long j5 = ((g81) obj2).c;
                long j6 = ((g81) obj).c;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 15:
                return Integer.compare(((pa1) obj2).b, ((pa1) obj).b);
            case 16:
                return Integer.compare(((pa1) obj).c, ((pa1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((cf1) obj2).b, ((cf1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((k97) obj).f1() - ((k97) obj2).f1();
            case 21:
                return ((k97) obj2).f1() - ((k97) obj).f1();
            case 22:
                return ((k97) obj2).f1() - ((k97) obj).f1();
            case 23:
                return ((ef9) obj2).a.getTop() - ((ef9) obj).a.getTop();
            case 24:
                pd2 pd2Var = (pd2) obj;
                pd2 pd2Var2 = (pd2) obj2;
                float f = pd2Var.e;
                float f2 = pd2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = pd2Var.d) > (i4 = pd2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return ul.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int k0 = wh2.k0(tLObject);
                int k02 = wh2.k0(tLObject2);
                if (k0 > k02) {
                    return 1;
                }
                if (k0 < k02) {
                    return -1;
                }
                if ((tLObject instanceof TLRPC.ChannelParticipant) && (tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return (int) (k97.C1(((TLRPC.ChannelParticipant) tLObject).peer) - k97.C1(((TLRPC.ChannelParticipant) tLObject2).peer));
                }
                return 0;
            case 27:
                int k03 = wh2.k0((TLObject) obj);
                int k04 = wh2.k0((TLObject) obj2);
                if (k03 > k04) {
                    return 1;
                }
                return k03 < k04 ? -1 : 0;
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
