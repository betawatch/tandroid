// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ya2 extends nk8 {
    public final /* synthetic */ cb2 a;

    public ya2(cb2 cb2Var) {
        this.a = cb2Var;
    }

    @Override // nk8, uk8
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0040, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    @Override // nk8, uk8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        cb2 cb2Var = this.a;
        long j = cb2Var.C0;
        if (fileLocation != null) {
            if (cb2Var.D0 != null) {
                TLRPC.User X1 = j == 0 ? null : cb2Var.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    cb2Var.e.getLocationInWindow(iArr);
                    vk8 vk8Var = new vk8();
                    vk8Var.b = iArr[0];
                    vk8Var.c = iArr[1];
                    uc0 uc0Var = cb2Var.e;
                    vk8Var.d = uc0Var;
                    ImageReceiver imageReceiver = uc0Var.getImageReceiver();
                    vk8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -cb2Var.w0;
                    }
                    vk8Var.f = j;
                    vk8Var.e = imageReceiver.p();
                    vk8Var.g = -1L;
                    vk8Var.h = cb2Var.e.getImageReceiver().z();
                    vk8Var.k = cb2Var.d.getScaleX();
                    vk8Var.p = true;
                    return vk8Var;
                }
            } else {
                TLRPC.Chat M0 = cb2Var.getMessagesController().M0(Long.valueOf(cb2Var.w0));
                if (M0 != null) {
                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    cb2Var.e.getLocationInWindow(iArr2);
                    vk8 vk8Var2 = new vk8();
                    vk8Var2.b = iArr2[0];
                    vk8Var2.c = iArr2[1];
                    uc0 uc0Var2 = cb2Var.e;
                    vk8Var2.d = uc0Var2;
                    ImageReceiver imageReceiver2 = uc0Var2.getImageReceiver();
                    vk8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    vk8Var2.f = j;
                    vk8Var2.e = imageReceiver2.p();
                    vk8Var2.g = -1L;
                    vk8Var2.h = cb2Var.e.getImageReceiver().z();
                    vk8Var2.k = cb2Var.d.getScaleX();
                    vk8Var2.p = true;
                    return vk8Var2;
                }
            }
        }
        return null;
    }

    @Override // nk8, uk8
    public final boolean N() {
        cb2 cb2Var = this.a;
        long j = cb2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = cb2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        cb2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new sf(this, (byte) 12));
        return false;
    }

    @Override // nk8, uk8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // nk8, uk8
    public final int x() {
        return 1;
    }
}
