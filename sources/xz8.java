// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xz8 extends ul8 {
    public final /* synthetic */ ProfileActivity a;

    public xz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // ul8, am8
    public final void F() {
        this.a.f0.getImageReceiver().v0(true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f6  */
    /* JADX WARN: Type inference failed for: r12v8, types: [mf0] */
    @Override // ul8, am8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        lz8 lz8Var;
        int i2;
        boolean z4;
        long j;
        lz8 lz8Var2;
        lz8 lz8Var3;
        m29 m29Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.Y.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.e1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    lz8Var = profileActivity.o0;
                    if (lz8Var != null) {
                        int realCount = lz8Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            vt5 G = profileActivity.o0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        kz8 kz8Var = profileActivity.f0;
                        if (i2 >= 0 && (lz8Var2 = profileActivity.o0) != null && lz8Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.o0.getRealPosition() && (m29Var = (lz8Var3 = profileActivity.o0).E0) != null) {
                                lz8Var3.x(m29Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.o0.getCurrentItemView();
                            if (currentItemView != 0) {
                                kz8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                kz8Var.getLocationInWindow(iArr);
                                bm8 bm8Var = new bm8();
                                bm8Var.b = iArr[0];
                                bm8Var.c = iArr[1];
                                bm8Var.d = kz8Var;
                                ImageReceiver imageReceiver = kz8Var.getImageReceiver();
                                bm8Var.a = imageReceiver;
                                j = profileActivity.e1;
                                if (j == 0) {
                                    bm8Var.f = j;
                                } else {
                                    long j2 = profileActivity.f1;
                                    if (j2 != 0) {
                                        bm8Var.f = -j2;
                                    }
                                }
                                bm8Var.e = imageReceiver.p();
                                bm8Var.g = -1L;
                                bm8Var.h = kz8Var.getImageReceiver().z();
                                bm8Var.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                                bm8Var.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.Y.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                bm8Var.r = z5;
                                bm8Var.s = z4;
                                return bm8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        kz8Var.getLocationInWindow(iArr2);
                        bm8 bm8Var2 = new bm8();
                        bm8Var2.b = iArr2[0];
                        bm8Var2.c = iArr2[1];
                        bm8Var2.d = kz8Var;
                        ImageReceiver imageReceiver2 = kz8Var.getImageReceiver();
                        bm8Var2.a = imageReceiver2;
                        j = profileActivity.e1;
                        if (j == 0) {
                        }
                        bm8Var2.e = imageReceiver2.p();
                        bm8Var2.g = -1L;
                        bm8Var2.h = kz8Var.getImageReceiver().z();
                        bm8Var2.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                        bm8Var2.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        bm8Var2.r = z5;
                        bm8Var2.s = z4;
                        return bm8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    lz8Var = profileActivity.o0;
                    if (lz8Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // ul8, am8
    public final void g(String str, String str2, boolean z) {
        this.a.r0.p(str, str2, z);
    }
}
