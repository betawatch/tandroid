// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class xc7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;

    public /* synthetic */ xc7(yg7 yg7Var, long j, TLObject tLObject) {
        this.b = yg7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.k0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    yg7Var.i4(tL_messages_peerSettings.users, false);
                    yg7Var.b4(tL_messages_peerSettings.chats, false);
                    yg7Var.E4(j, peerSettings);
                    break;
                }
                break;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User X1 = yg7Var.X1(Long.valueOf(yg7Var.getUserConfig().e()));
                if (X1 == null) {
                    X1 = yg7Var.getUserConfig().f();
                    yg7Var.h4(X1, false, false);
                } else {
                    yg7Var.getUserConfig().v(X1);
                }
                if (X1 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(X1);
                    yg7Var.getMessagesStorage().n1(arrayList, null, false, true);
                    if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !tL_photos_photo.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                        TLRPC.Photo photo = tL_photos_photo.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = pe4.x(photo.sizes, ds7.f2, false, null, false).location;
                        X1.photo.photo_big = pe4.x(tL_photos_photo.photo.sizes, 800, false, null, false).location;
                        X1.photo.dc_id = tL_photos_photo.photo.dc_id;
                    } else {
                        X1.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull Y1 = yg7Var.Y1(j);
                    if (Y1 != null) {
                        Y1.profile_photo = tL_photos_photo.photo;
                        yg7Var.getMessagesStorage().l2(Y1, false);
                    }
                    yg7Var.getUserConfig().f().photo = X1.photo;
                    yg7Var.h4(X1, false, false);
                    yg7Var.getNotificationCenter().k(47, new Object[0]);
                    ds7 notificationCenter = yg7Var.getNotificationCenter();
                    int i = yg7.s5;
                    notificationCenter.k(2, Integer.valueOf(yg7.s5));
                    yg7Var.getNotificationCenter().k(2, 2);
                    yg7Var.getUserConfig().u(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xc7(yg7 yg7Var, TLObject tLObject, long j) {
        this.b = yg7Var;
        this.c = tLObject;
        this.d = j;
    }
}
