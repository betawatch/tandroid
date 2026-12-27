// default package

import android.graphics.RectF;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.PhotoSize b;
    public final /* synthetic */ TLRPC.InputFile c;
    public final /* synthetic */ TLRPC.InputFile d;
    public final /* synthetic */ TLRPC.VideoSize e;
    public final /* synthetic */ TLRPC.PhotoSize f;
    public final /* synthetic */ double h;
    public final /* synthetic */ String n;
    public final /* synthetic */ b06 r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zk1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (b06) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.n = str;
        this.h = d;
        this.b = photoSize;
        this.f = photoSize2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        double d = this.h;
        String str = this.n;
        TLRPC.VideoSize videoSize = this.e;
        TLRPC.InputFile inputFile = this.d;
        TLRPC.InputFile inputFile2 = this.c;
        TLRPC.PhotoSize photoSize = this.f;
        TLRPC.PhotoSize photoSize2 = this.b;
        byte b2 = 1;
        b06 b06Var = this.r;
        switch (b) {
            case 0:
                el1 el1Var = (el1) b06Var;
                if (inputFile2 != null || inputFile != null) {
                    el1Var.p0 = inputFile2;
                    el1Var.q0 = inputFile;
                    el1Var.r0 = videoSize;
                    el1Var.s0 = str;
                    el1Var.t0 = d;
                    if (el1Var.u0) {
                        df dfVar = el1Var.y0;
                        if (dfVar != null) {
                            try {
                                dfVar.dismiss();
                                el1Var.y0 = null;
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                        }
                        el1Var.t0(false);
                        el1Var.v0 = false;
                        el1Var.p0();
                    }
                    el1Var.q0(false, true);
                    el1Var.h.setImageDrawable(null);
                    break;
                } else {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    el1Var.y = fileLocation;
                    el1Var.H = photoSize.location;
                    el1Var.e.m(mz5.e(fileLocation), "50_50", el1Var.s, null);
                    el1Var.q0(true, false);
                    break;
                }
            case 1:
                bd2 bd2Var = (bd2) b06Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                bd2Var.z0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 != null || inputFile4 != null || videoSize2 != null) {
                    long j = bd2Var.G0;
                    double d2 = this.h;
                    if (j != 0) {
                        TLRPC.User user = bd2Var.H0;
                        if (user != null) {
                            user.photo = new TLRPC.TL_userProfilePhoto();
                            TLRPC.UserProfilePhoto userProfilePhoto = bd2Var.H0.photo;
                            userProfilePhoto.photo_id = inputFile3 != null ? inputFile3.id : inputFile4 != null ? inputFile4.id : 0L;
                            userProfilePhoto.photo_big = photoSize.location;
                            userProfilePhoto.photo_small = photoSize2.location;
                            bd2Var.getMessagesController().p4(bd2Var.H0, true, false);
                        }
                        wfd wfdVar = new wfd();
                        if (inputFile3 != null) {
                            wfdVar.file = inputFile3;
                            wfdVar.flags |= 1;
                        }
                        if (inputFile4 != null) {
                            wfdVar.video = inputFile4;
                            int i = wfdVar.flags;
                            wfdVar.video_start_ts = d2;
                            wfdVar.flags = i | 6;
                        }
                        if (videoSize2 != null) {
                            wfdVar.video_emoji_markup = videoSize2;
                            wfdVar.flags |= 16;
                        }
                        wfdVar.bot = bd2Var.getMessagesController().u1(bd2Var.H0);
                        wfdVar.flags |= 32;
                        bd2Var.getConnectionsManager().sendRequest(wfdVar, new sc2(bd2Var, b2));
                    } else {
                        bd2Var.getMessagesController().z(bd2Var.A0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                    }
                    if (bd2Var.R0) {
                        try {
                            df dfVar2 = bd2Var.b;
                            if (dfVar2 != null && dfVar2.isShowing()) {
                                bd2Var.b.dismiss();
                                bd2Var.b = null;
                            }
                        } catch (Exception e2) {
                            lk4.g(e2, true);
                        }
                        bd2Var.S0 = false;
                        bd2Var.a.performClick();
                    }
                    bd2Var.A0(false, true);
                    break;
                } else {
                    ee0 ee0Var = bd2Var.e;
                    mz5 e3 = mz5.e(fileLocation2);
                    je0 je0Var = bd2Var.r;
                    Object obj = bd2Var.H0;
                    if (obj == null) {
                        obj = bd2Var.B0;
                    }
                    ee0Var.m(e3, "50_50", je0Var, obj);
                    bd2Var.g0.o(R.drawable.msg_addphoto, oo6.M0(2131752137, "ChatSetNewPhoto"), true);
                    if (bd2Var.W0 == null) {
                        bd2Var.W0 = new qi9(R.raw.camera_outline, an.M(50.0f), an.M(50.0f), false, null);
                    }
                    bd2Var.g0.e.setTranslationX(-an.M(8.0f));
                    bd2Var.g0.e.setAnimation(bd2Var.W0);
                    bd2Var.A0(true, false);
                    break;
                }
                break;
            case 2:
                hs2 hs2Var = (hs2) b06Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                hs2Var.K = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    hs2Var.x.m(mz5.e(fileLocation3), "50_50", hs2Var.I, hs2Var.M);
                    hs2Var.n0(true, false);
                } else {
                    hs2Var.getMessagesController().z(hs2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    hs2Var.n0(false, true);
                }
                hs2Var.e.j3.O(true);
                break;
            case 3:
                yk5 yk5Var = (yk5) b06Var;
                long j2 = yk5Var.e;
                nl5 nl5Var = yk5Var.f;
                k5 k5Var = nl5Var.m1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 != null || inputFile8 != null || videoSize4 != null) {
                    double d3 = this.h;
                    String str2 = this.n;
                    if (j2 <= 0) {
                        wp7.w1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new kb5(yk5Var, (byte) 9));
                        break;
                    } else {
                        wfd wfdVar2 = new wfd();
                        if (inputFile7 != null) {
                            wfdVar2.file = inputFile7;
                            wfdVar2.flags |= 1;
                        }
                        if (inputFile8 != null) {
                            wfdVar2.video = inputFile8;
                            int i2 = wfdVar2.flags;
                            wfdVar2.video_start_ts = d3;
                            wfdVar2.flags = i2 | 6;
                        }
                        if (videoSize4 != null) {
                            wfdVar2.video_emoji_markup = videoSize4;
                            wfdVar2.flags |= 16;
                        }
                        ConnectionsManager.getInstance(k5Var.a).sendRequest(wfdVar2, new k34(yk5Var, str2, (byte) 10));
                        break;
                    }
                } else {
                    yk5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    yk5Var.b = fileLocation4;
                    mz5 e4 = mz5.e(fileLocation4);
                    yk5Var.d = e4;
                    nl5Var.k1.A(e4, mz5.e(yk5Var.c));
                    an.a4(nl5Var.I1);
                    break;
                }
            case 4:
                yo5 yo5Var = (yo5) b06Var;
                if (inputFile2 != null || inputFile != null || videoSize != null) {
                    yo5Var.H = inputFile2;
                    yo5Var.I = inputFile;
                    yo5Var.J = videoSize;
                    yo5Var.K = str;
                    yo5Var.L = d;
                    if (yo5Var.N) {
                        yo5Var.getMessagesController().S(yo5Var.c.getText().toString(), yo5Var.M, null, yo5Var.R, yo5Var.U, yo5Var.W, yo5Var.V, yo5Var.Y, yo5Var);
                    }
                    yo5Var.m0(false, true);
                    yo5Var.f.setImageDrawable(null);
                    break;
                } else {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    yo5Var.x = fileLocation5;
                    yo5Var.y = photoSize.location;
                    yo5Var.d.m(mz5.e(fileLocation5), "50_50", yo5Var.r, null);
                    yo5Var.m0(true, false);
                    break;
                }
            case 5:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) b06Var).Y2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                break;
            default:
                ((jta) b06Var).n0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                break;
        }
    }

    public /* synthetic */ zk1(hs2 hs2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = hs2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public /* synthetic */ zk1(yk5 yk5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = yk5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public /* synthetic */ zk1(bd2 bd2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = bd2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zk1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (b06) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
