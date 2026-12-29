// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xa2 extends zm8 {
    public final /* synthetic */ bb2 a;

    public xa2(bb2 bb2Var) {
        this.a = bb2Var;
    }

    @Override // zm8, fn8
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
    @Override // zm8, fn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        bb2 bb2Var = this.a;
        long j = bb2Var.G0;
        if (fileLocation != null) {
            if (bb2Var.H0 != null) {
                k2d b2 = j == 0 ? null : bb2Var.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    bb2Var.e.getLocationInWindow(iArr);
                    gn8 gn8Var = new gn8();
                    gn8Var.b = iArr[0];
                    gn8Var.c = iArr[1];
                    od0 od0Var = bb2Var.e;
                    gn8Var.d = od0Var;
                    ImageReceiver imageReceiver = od0Var.getImageReceiver();
                    gn8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -bb2Var.A0;
                    }
                    gn8Var.f = j;
                    gn8Var.e = imageReceiver.o();
                    gn8Var.g = -1L;
                    gn8Var.h = bb2Var.e.getImageReceiver().y();
                    gn8Var.k = bb2Var.d.getScaleX();
                    gn8Var.p = true;
                    return gn8Var;
                }
            } else {
                bxb O0 = bb2Var.getMessagesController().O0(Long.valueOf(bb2Var.A0));
                if (O0 != null) {
                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    bb2Var.e.getLocationInWindow(iArr2);
                    gn8 gn8Var2 = new gn8();
                    gn8Var2.b = iArr2[0];
                    gn8Var2.c = iArr2[1];
                    od0 od0Var2 = bb2Var.e;
                    gn8Var2.d = od0Var2;
                    ImageReceiver imageReceiver2 = od0Var2.getImageReceiver();
                    gn8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    gn8Var2.f = j;
                    gn8Var2.e = imageReceiver2.o();
                    gn8Var2.g = -1L;
                    gn8Var2.h = bb2Var.e.getImageReceiver().y();
                    gn8Var2.k = bb2Var.d.getScaleX();
                    gn8Var2.p = true;
                    return gn8Var2;
                }
            }
        }
        return null;
    }

    @Override // zm8, fn8
    public final boolean N() {
        bb2 bb2Var = this.a;
        long j = bb2Var.G0;
        if (j == 0) {
            return true;
        }
        zbe zbeVar = new zbe();
        zbeVar.bot = bb2Var.getMessagesController().s1(j);
        zbeVar.id = new w8c((byte) 1);
        bb2Var.getConnectionsManager().sendRequest(zbeVar, new fg(this, (byte) 12));
        return false;
    }

    @Override // zm8, fn8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // zm8, fn8
    public final int x() {
        return 1;
    }
}
