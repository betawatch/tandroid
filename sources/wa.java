// default package

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                mm mmVar = (mm) obj;
                mm mmVar2 = (mm) obj2;
                int i5 = mmVar.b;
                int i6 = mmVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = mmVar.c) < (i2 = mmVar2.c)) {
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
                long j = ((o80) obj2).e;
                long j2 = ((o80) obj).e;
                if (j > j2) {
                    return -1;
                }
                return j < j2 ? 1 : 0;
            case 5:
                return ((xe0) obj2).b - ((xe0) obj).b;
            case 6:
                return ((xe0) obj2).b - ((xe0) obj).b;
            case 7:
                return Integer.compare(((wo4) obj2).k, ((wo4) obj).k);
            case 8:
                pi0 pi0Var = (pi0) obj;
                pi0 pi0Var2 = (pi0) obj2;
                int compare = Integer.compare(pi0Var.c, pi0Var2.c);
                return compare == 0 ? pi0Var.b.compareTo(pi0Var2.b) : compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((w01) obj2).b, ((w01) obj).b);
            case 11:
                return Long.compare(((a71) obj).c, ((a71) obj2).c);
            case 12:
                long j3 = ((u71) obj2).c;
                long j4 = ((u71) obj).c;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 13:
                return Long.compare(((w71) obj2).g, ((w71) obj).g);
            case 14:
                long j5 = ((e81) obj2).c;
                long j6 = ((e81) obj).c;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 15:
                return Integer.compare(((ga1) obj2).b, ((ga1) obj).b);
            case 16:
                return Integer.compare(((ga1) obj).c, ((ga1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((se1) obj2).b, ((se1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((n57) obj).j1() - ((n57) obj2).j1();
            case 21:
                return ((n57) obj2).j1() - ((n57) obj).j1();
            case 22:
                return ((n57) obj2).j1() - ((n57) obj).j1();
            case 23:
                return ((z89) obj2).a.getTop() - ((z89) obj).a.getTop();
            case 24:
                lb2 lb2Var = (lb2) obj;
                lb2 lb2Var2 = (lb2) obj2;
                float f = lb2Var.e;
                float f2 = lb2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = lb2Var.d) > (i4 = lb2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return pm.A(((r4d) obj).version, ((r4d) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int s0 = nf2.s0(tLObject);
                int s02 = nf2.s0(tLObject2);
                if (s0 > s02) {
                    return 1;
                }
                if (s0 < s02) {
                    return -1;
                }
                if ((tLObject instanceof TLRPC.ChannelParticipant) && (tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return (int) (n57.G1(((TLRPC.ChannelParticipant) tLObject).peer) - n57.G1(((TLRPC.ChannelParticipant) tLObject2).peer));
                }
                return 0;
            case 27:
                int s03 = nf2.s0((TLObject) obj);
                int s04 = nf2.s0((TLObject) obj2);
                if (s03 > s04) {
                    return 1;
                }
                return s03 < s04 ? -1 : 0;
            case 28:
                long j7 = ((ppb) obj).user_id;
                long j8 = ((ppb) obj2).user_id;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            default:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    }
}
