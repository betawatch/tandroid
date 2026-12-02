// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class yc7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zg7 b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;

    public /* synthetic */ yc7(zg7 zg7Var, long j, TLObject tLObject) {
        this.b = zg7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.k0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    zg7Var.i4(tL_messages_peerSettings.users, false);
                    zg7Var.b4(tL_messages_peerSettings.chats, false);
                    zg7Var.E4(j, peerSettings);
                    break;
                }
                break;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User X1 = zg7Var.X1(Long.valueOf(zg7Var.getUserConfig().e()));
                if (X1 == null) {
                    X1 = zg7Var.getUserConfig().f();
                    zg7Var.h4(X1, false, false);
                } else {
                    zg7Var.getUserConfig().v(X1);
                }
                if (X1 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(X1);
                    zg7Var.getMessagesStorage().n1(arrayList, null, false, true);
                    if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !tL_photos_photo.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                        TLRPC.Photo photo = tL_photos_photo.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = qe4.x(photo.sizes, es7.f2, false, null, false).location;
                        X1.photo.photo_big = qe4.x(tL_photos_photo.photo.sizes, 800, false, null, false).location;
                        X1.photo.dc_id = tL_photos_photo.photo.dc_id;
                    } else {
                        X1.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull Y1 = zg7Var.Y1(j);
                    if (Y1 != null) {
                        Y1.profile_photo = tL_photos_photo.photo;
                        zg7Var.getMessagesStorage().l2(Y1, false);
                    }
                    zg7Var.getUserConfig().f().photo = X1.photo;
                    zg7Var.h4(X1, false, false);
                    zg7Var.getNotificationCenter().k(47, new Object[0]);
                    es7 notificationCenter = zg7Var.getNotificationCenter();
                    int i = zg7.s5;
                    notificationCenter.k(2, Integer.valueOf(zg7.s5));
                    zg7Var.getNotificationCenter().k(2, 2);
                    zg7Var.getUserConfig().u(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yc7(zg7 zg7Var, TLObject tLObject, long j) {
        this.b = zg7Var;
        this.c = tLObject;
        this.d = j;
    }
}
