// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wa2 extends hl8 {
    public final /* synthetic */ ab2 a;

    public wa2(ab2 ab2Var) {
        this.a = ab2Var;
    }

    @Override // hl8, nl8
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
    @Override // hl8, nl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        ab2 ab2Var = this.a;
        long j = ab2Var.G0;
        if (fileLocation != null) {
            if (ab2Var.H0 != null) {
                qzc b2 = j == 0 ? null : ab2Var.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    ab2Var.e.getLocationInWindow(iArr);
                    ol8 ol8Var = new ol8();
                    ol8Var.b = iArr[0];
                    ol8Var.c = iArr[1];
                    od0 od0Var = ab2Var.e;
                    ol8Var.d = od0Var;
                    ImageReceiver imageReceiver = od0Var.getImageReceiver();
                    ol8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -ab2Var.A0;
                    }
                    ol8Var.f = j;
                    ol8Var.e = imageReceiver.o();
                    ol8Var.g = -1L;
                    ol8Var.h = ab2Var.e.getImageReceiver().y();
                    ol8Var.k = ab2Var.d.getScaleX();
                    ol8Var.p = true;
                    return ol8Var;
                }
            } else {
                tub O0 = ab2Var.getMessagesController().O0(Long.valueOf(ab2Var.A0));
                if (O0 != null) {
                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    ab2Var.e.getLocationInWindow(iArr2);
                    ol8 ol8Var2 = new ol8();
                    ol8Var2.b = iArr2[0];
                    ol8Var2.c = iArr2[1];
                    od0 od0Var2 = ab2Var.e;
                    ol8Var2.d = od0Var2;
                    ImageReceiver imageReceiver2 = od0Var2.getImageReceiver();
                    ol8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    ol8Var2.f = j;
                    ol8Var2.e = imageReceiver2.o();
                    ol8Var2.g = -1L;
                    ol8Var2.h = ab2Var.e.getImageReceiver().y();
                    ol8Var2.k = ab2Var.d.getScaleX();
                    ol8Var2.p = true;
                    return ol8Var2;
                }
            }
        }
        return null;
    }

    @Override // hl8, nl8
    public final boolean N() {
        ab2 ab2Var = this.a;
        long j = ab2Var.G0;
        if (j == 0) {
            return true;
        }
        c9e c9eVar = new c9e();
        c9eVar.bot = ab2Var.getMessagesController().s1(j);
        c9eVar.id = new f6c((byte) 1);
        ab2Var.getConnectionsManager().sendRequest(c9eVar, new fg(this, (byte) 12));
        return false;
    }

    @Override // hl8, nl8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // hl8, nl8
    public final int x() {
        return 1;
    }
}
