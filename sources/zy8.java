// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zy8 extends xk8 {
    public final /* synthetic */ ProfileActivity a;

    public zy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // xk8, dl8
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
    /* JADX WARN: Type inference failed for: r12v8, types: [lf0] */
    @Override // xk8, dl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        ny8 ny8Var;
        int i2;
        boolean z4;
        long j;
        ny8 ny8Var2;
        ny8 ny8Var3;
        o19 o19Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.Y.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.e1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    ny8Var = profileActivity.o0;
                    if (ny8Var != null) {
                        int realCount = ny8Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            ws5 G = profileActivity.o0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        my8 my8Var = profileActivity.f0;
                        if (i2 >= 0 && (ny8Var2 = profileActivity.o0) != null && ny8Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.o0.getRealPosition() && (o19Var = (ny8Var3 = profileActivity.o0).E0) != null) {
                                ny8Var3.x(o19Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.o0.getCurrentItemView();
                            if (currentItemView != 0) {
                                my8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                my8Var.getLocationInWindow(iArr);
                                el8 el8Var = new el8();
                                el8Var.b = iArr[0];
                                el8Var.c = iArr[1];
                                el8Var.d = my8Var;
                                ImageReceiver imageReceiver = my8Var.getImageReceiver();
                                el8Var.a = imageReceiver;
                                j = profileActivity.e1;
                                if (j == 0) {
                                    el8Var.f = j;
                                } else {
                                    long j2 = profileActivity.f1;
                                    if (j2 != 0) {
                                        el8Var.f = -j2;
                                    }
                                }
                                el8Var.e = imageReceiver.p();
                                el8Var.g = -1L;
                                el8Var.h = my8Var.getImageReceiver().z();
                                el8Var.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                                el8Var.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.Y.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                el8Var.r = z5;
                                el8Var.s = z4;
                                return el8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        my8Var.getLocationInWindow(iArr2);
                        el8 el8Var2 = new el8();
                        el8Var2.b = iArr2[0];
                        el8Var2.c = iArr2[1];
                        el8Var2.d = my8Var;
                        ImageReceiver imageReceiver2 = my8Var.getImageReceiver();
                        el8Var2.a = imageReceiver2;
                        j = profileActivity.e1;
                        if (j == 0) {
                        }
                        el8Var2.e = imageReceiver2.p();
                        el8Var2.g = -1L;
                        el8Var2.h = my8Var.getImageReceiver().z();
                        el8Var2.k = !z4 ? 1.0f : profileActivity.Y.getScaleX();
                        el8Var2.p = profileActivity.e1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        el8Var2.r = z5;
                        el8Var2.s = z4;
                        return el8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    ny8Var = profileActivity.o0;
                    if (ny8Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // xk8, dl8
    public final void g(String str, String str2, boolean z) {
        this.a.r0.p(str, str2, z);
    }
}
