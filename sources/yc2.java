// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yc2 extends st8 {
    public final /* synthetic */ cd2 a;

    public yc2(cd2 cd2Var) {
        this.a = cd2Var;
    }

    @Override // st8, yt8
    public final void F() {
        this.a.e.getImageReceiver().u0(true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0040, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    @Override // st8, yt8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        cd2 cd2Var = this.a;
        long j = cd2Var.G0;
        if (fileLocation != null) {
            if (cd2Var.H0 != null) {
                TLRPC.User b2 = j == 0 ? null : cd2Var.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    cd2Var.e.getLocationInWindow(iArr);
                    zt8 zt8Var = new zt8();
                    zt8Var.b = iArr[0];
                    zt8Var.c = iArr[1];
                    ee0 ee0Var = cd2Var.e;
                    zt8Var.d = ee0Var;
                    ImageReceiver imageReceiver = ee0Var.getImageReceiver();
                    zt8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -cd2Var.A0;
                    }
                    zt8Var.f = j;
                    zt8Var.e = imageReceiver.o();
                    zt8Var.g = -1L;
                    zt8Var.h = cd2Var.e.getImageReceiver().y();
                    zt8Var.k = cd2Var.d.getScaleX();
                    zt8Var.p = true;
                    return zt8Var;
                }
            } else {
                TLRPC.Chat O0 = cd2Var.getMessagesController().O0(Long.valueOf(cd2Var.A0));
                if (O0 != null) {
                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    cd2Var.e.getLocationInWindow(iArr2);
                    zt8 zt8Var2 = new zt8();
                    zt8Var2.b = iArr2[0];
                    zt8Var2.c = iArr2[1];
                    ee0 ee0Var2 = cd2Var.e;
                    zt8Var2.d = ee0Var2;
                    ImageReceiver imageReceiver2 = ee0Var2.getImageReceiver();
                    zt8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    zt8Var2.f = j;
                    zt8Var2.e = imageReceiver2.o();
                    zt8Var2.g = -1L;
                    zt8Var2.h = cd2Var.e.getImageReceiver().y();
                    zt8Var2.k = cd2Var.d.getScaleX();
                    zt8Var2.p = true;
                    return zt8Var2;
                }
            }
        }
        return null;
    }

    @Override // st8, yt8
    public final boolean N() {
        cd2 cd2Var = this.a;
        long j = cd2Var.G0;
        if (j == 0) {
            return true;
        }
        ehd ehdVar = new ehd();
        ehdVar.bot = cd2Var.getMessagesController().s1(j);
        ehdVar.id = new TLRPC.TL_inputPhotoEmpty();
        cd2Var.getConnectionsManager().sendRequest(ehdVar, new sg(this, (byte) 12));
        return false;
    }

    @Override // st8, yt8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // st8, yt8
    public final int x() {
        return 1;
    }
}
