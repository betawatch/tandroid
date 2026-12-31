// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yv8 extends ei8 {
    public final /* synthetic */ ProfileActivity a;

    public yv8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // ei8, ki8
    public final void F() {
        this.a.i0.getImageReceiver().t0(true, true);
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
    /* JADX WARN: Type inference failed for: r12v8, types: [wf0] */
    @Override // ei8, ki8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        boolean z3;
        fc5 fc5Var;
        int i2;
        boolean z4;
        long j;
        fc5 fc5Var2;
        fc5 fc5Var3;
        dy8 dy8Var;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (fileLocation != null) {
            ProfileActivity profileActivity = this.a;
            if (profileActivity.b0.getScaleX() <= 0.96f || !z2) {
                if (profileActivity.h1 != 0) {
                    TLRPC.FileLocation fileLocation2 = null;
                    boolean z5 = false;
                    z3 = fileLocation2 == null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id;
                    fc5Var = profileActivity.r0;
                    if (fc5Var != null) {
                        int realCount = fc5Var.getRealCount();
                        i2 = 0;
                        while (i2 < realCount) {
                            tq5 G = profileActivity.r0.G(i2);
                            if (G != null && (tL_fileLocationToBeDeprecated = G.f) != null && tL_fileLocationToBeDeprecated.local_id == fileLocation.local_id && tL_fileLocationToBeDeprecated.volume_id == fileLocation.volume_id && G.a == fileLocation.dc_id) {
                                z3 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    i2 = -1;
                    if (z3) {
                        ov8 ov8Var = profileActivity.i0;
                        if (i2 >= 0 && (fc5Var2 = profileActivity.r0) != null && fc5Var2.getVisibility() == 0) {
                            if (i2 != profileActivity.r0.getRealPosition() && (dy8Var = (fc5Var3 = profileActivity.r0).H0) != null) {
                                fc5Var3.x(dy8Var.j() + i2, false);
                            }
                            ?? currentItemView = profileActivity.r0.getCurrentItemView();
                            if (currentItemView != 0) {
                                ov8Var = currentItemView;
                                z4 = true;
                                int[] iArr = new int[2];
                                ov8Var.getLocationInWindow(iArr);
                                li8 li8Var = new li8();
                                li8Var.b = iArr[0];
                                li8Var.c = iArr[1];
                                li8Var.d = ov8Var;
                                ImageReceiver imageReceiver = ov8Var.getImageReceiver();
                                li8Var.a = imageReceiver;
                                j = profileActivity.h1;
                                if (j == 0) {
                                    li8Var.f = j;
                                } else {
                                    long j2 = profileActivity.i1;
                                    if (j2 != 0) {
                                        li8Var.f = -j2;
                                    }
                                }
                                li8Var.e = imageReceiver.o();
                                li8Var.g = -1L;
                                li8Var.h = ov8Var.getImageReceiver().y();
                                li8Var.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                                li8Var.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                                if (!z4 && profileActivity.b0.getScaleX() > 0.96f) {
                                    z5 = true;
                                }
                                li8Var.r = z5;
                                li8Var.s = z4;
                                return li8Var;
                            }
                        }
                        z4 = false;
                        int[] iArr2 = new int[2];
                        ov8Var.getLocationInWindow(iArr2);
                        li8 li8Var2 = new li8();
                        li8Var2.b = iArr2[0];
                        li8Var2.c = iArr2[1];
                        li8Var2.d = ov8Var;
                        ImageReceiver imageReceiver2 = ov8Var.getImageReceiver();
                        li8Var2.a = imageReceiver2;
                        j = profileActivity.h1;
                        if (j == 0) {
                        }
                        li8Var2.e = imageReceiver2.o();
                        li8Var2.g = -1L;
                        li8Var2.h = ov8Var.getImageReceiver().y();
                        li8Var2.k = !z4 ? 1.0f : profileActivity.b0.getScaleX();
                        li8Var2.p = profileActivity.h1 != profileActivity.getUserConfig().n;
                        if (!z4) {
                            z5 = true;
                        }
                        li8Var2.r = z5;
                        li8Var2.s = z4;
                        return li8Var2;
                    }
                } else {
                    TLRPC.FileLocation fileLocation22 = null;
                    boolean z52 = false;
                    if (fileLocation22 == null) {
                    }
                    fc5Var = profileActivity.r0;
                    if (fc5Var != null) {
                    }
                    i2 = -1;
                    if (z3) {
                    }
                }
            }
        }
        return null;
    }

    @Override // ei8, ki8
    public final void g(String str, String str2, boolean z) {
        this.a.u0.p(str, str2, z);
    }
}
