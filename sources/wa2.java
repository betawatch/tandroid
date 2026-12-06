// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wa2 extends qj8 {
    public final /* synthetic */ za2 a;

    public wa2(za2 za2Var) {
        this.a = za2Var;
    }

    @Override // qj8, wj8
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
    @Override // qj8, wj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        za2 za2Var = this.a;
        long j = za2Var.C0;
        if (fileLocation != null) {
            if (za2Var.D0 != null) {
                TLRPC.User X1 = j == 0 ? null : za2Var.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    za2Var.e.getLocationInWindow(iArr);
                    xj8 xj8Var = new xj8();
                    xj8Var.b = iArr[0];
                    xj8Var.c = iArr[1];
                    pc0 pc0Var = za2Var.e;
                    xj8Var.d = pc0Var;
                    ImageReceiver imageReceiver = pc0Var.getImageReceiver();
                    xj8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -za2Var.w0;
                    }
                    xj8Var.f = j;
                    xj8Var.e = imageReceiver.p();
                    xj8Var.g = -1L;
                    xj8Var.h = za2Var.e.getImageReceiver().z();
                    xj8Var.k = za2Var.d.getScaleX();
                    xj8Var.p = true;
                    return xj8Var;
                }
            } else {
                TLRPC.Chat M0 = za2Var.getMessagesController().M0(Long.valueOf(za2Var.w0));
                if (M0 != null) {
                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    za2Var.e.getLocationInWindow(iArr2);
                    xj8 xj8Var2 = new xj8();
                    xj8Var2.b = iArr2[0];
                    xj8Var2.c = iArr2[1];
                    pc0 pc0Var2 = za2Var.e;
                    xj8Var2.d = pc0Var2;
                    ImageReceiver imageReceiver2 = pc0Var2.getImageReceiver();
                    xj8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    xj8Var2.f = j;
                    xj8Var2.e = imageReceiver2.p();
                    xj8Var2.g = -1L;
                    xj8Var2.h = za2Var.e.getImageReceiver().z();
                    xj8Var2.k = za2Var.d.getScaleX();
                    xj8Var2.p = true;
                    return xj8Var2;
                }
            }
        }
        return null;
    }

    @Override // qj8, wj8
    public final boolean N() {
        za2 za2Var = this.a;
        long j = za2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = za2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        za2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new nf(this, (byte) 12));
        return false;
    }

    @Override // qj8, wj8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // qj8, wj8
    public final int x() {
        return 1;
    }
}
