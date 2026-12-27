// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xc2 extends ss8 {
    public final /* synthetic */ bd2 a;

    public xc2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    @Override // ss8, ys8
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
    @Override // ss8, ys8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        bd2 bd2Var = this.a;
        long j = bd2Var.G0;
        if (fileLocation != null) {
            if (bd2Var.H0 != null) {
                TLRPC.User b2 = j == 0 ? null : bd2Var.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    bd2Var.e.getLocationInWindow(iArr);
                    zs8 zs8Var = new zs8();
                    zs8Var.b = iArr[0];
                    zs8Var.c = iArr[1];
                    ee0 ee0Var = bd2Var.e;
                    zs8Var.d = ee0Var;
                    ImageReceiver imageReceiver = ee0Var.getImageReceiver();
                    zs8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -bd2Var.A0;
                    }
                    zs8Var.f = j;
                    zs8Var.e = imageReceiver.o();
                    zs8Var.g = -1L;
                    zs8Var.h = bd2Var.e.getImageReceiver().y();
                    zs8Var.k = bd2Var.d.getScaleX();
                    zs8Var.p = true;
                    return zs8Var;
                }
            } else {
                TLRPC.Chat O0 = bd2Var.getMessagesController().O0(Long.valueOf(bd2Var.A0));
                if (O0 != null) {
                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    bd2Var.e.getLocationInWindow(iArr2);
                    zs8 zs8Var2 = new zs8();
                    zs8Var2.b = iArr2[0];
                    zs8Var2.c = iArr2[1];
                    ee0 ee0Var2 = bd2Var.e;
                    zs8Var2.d = ee0Var2;
                    ImageReceiver imageReceiver2 = ee0Var2.getImageReceiver();
                    zs8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    zs8Var2.f = j;
                    zs8Var2.e = imageReceiver2.o();
                    zs8Var2.g = -1L;
                    zs8Var2.h = bd2Var.e.getImageReceiver().y();
                    zs8Var2.k = bd2Var.d.getScaleX();
                    zs8Var2.p = true;
                    return zs8Var2;
                }
            }
        }
        return null;
    }

    @Override // ss8, ys8
    public final boolean N() {
        bd2 bd2Var = this.a;
        long j = bd2Var.G0;
        if (j == 0) {
            return true;
        }
        ufd ufdVar = new ufd();
        ufdVar.bot = bd2Var.getMessagesController().s1(j);
        ufdVar.id = new TLRPC.TL_inputPhotoEmpty();
        bd2Var.getConnectionsManager().sendRequest(ufdVar, new sg(this, (byte) 12));
        return false;
    }

    @Override // ss8, ys8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // ss8, ys8
    public final int x() {
        return 1;
    }
}
