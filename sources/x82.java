// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x82 extends kf8 {
    public final /* synthetic */ b92 a;

    public x82(b92 b92Var) {
        this.a = b92Var;
    }

    @Override // kf8, qf8
    public final void F() {
        this.a.e.getImageReceiver().t0(true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0040, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    @Override // kf8, qf8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        b92 b92Var = this.a;
        long j = b92Var.G0;
        if (fileLocation != null) {
            if (b92Var.H0 != null) {
                w8d b2 = j == 0 ? null : b92Var.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                    u9d u9dVar = b2.photo;
                    if (u9dVar != null) {
                        fileLocation2 = u9dVar.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    b92Var.e.getLocationInWindow(iArr);
                    rf8 rf8Var = new rf8();
                    rf8Var.b = iArr[0];
                    rf8Var.c = iArr[1];
                    id0 id0Var = b92Var.e;
                    rf8Var.d = id0Var;
                    ImageReceiver imageReceiver = id0Var.getImageReceiver();
                    rf8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -b92Var.A0;
                    }
                    rf8Var.f = j;
                    rf8Var.e = imageReceiver.o();
                    rf8Var.g = -1L;
                    rf8Var.h = b92Var.e.getImageReceiver().y();
                    rf8Var.k = b92Var.d.getScaleX();
                    rf8Var.p = true;
                    return rf8Var;
                }
            } else {
                jlb O0 = b92Var.getMessagesController().O0(Long.valueOf(b92Var.A0));
                if (O0 != null) {
                    cob cobVar = O0.photo;
                    if (cobVar != null) {
                        fileLocation2 = cobVar.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    b92Var.e.getLocationInWindow(iArr2);
                    rf8 rf8Var2 = new rf8();
                    rf8Var2.b = iArr2[0];
                    rf8Var2.c = iArr2[1];
                    id0 id0Var2 = b92Var.e;
                    rf8Var2.d = id0Var2;
                    ImageReceiver imageReceiver2 = id0Var2.getImageReceiver();
                    rf8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    rf8Var2.f = j;
                    rf8Var2.e = imageReceiver2.o();
                    rf8Var2.g = -1L;
                    rf8Var2.h = b92Var.e.getImageReceiver().y();
                    rf8Var2.k = b92Var.d.getScaleX();
                    rf8Var2.p = true;
                    return rf8Var2;
                }
            }
        }
        return null;
    }

    @Override // kf8, qf8
    public final boolean N() {
        b92 b92Var = this.a;
        long j = b92Var.G0;
        if (j == 0) {
            return true;
        }
        ile ileVar = new ile();
        ileVar.bot = b92Var.getMessagesController().s1(j);
        ileVar.id = new h3c((byte) 1);
        b92Var.getConnectionsManager().sendRequest(ileVar, new jg(this, (byte) 12));
        return false;
    }

    @Override // kf8, qf8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // kf8, qf8
    public final int x() {
        return 1;
    }
}
