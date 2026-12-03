// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class vc7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;

    public /* synthetic */ vc7(ah7 ah7Var, long j, TLObject tLObject) {
        this.b = ah7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.m0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    ah7Var.k4(tL_messages_peerSettings.users, false);
                    ah7Var.d4(tL_messages_peerSettings.chats, false);
                    ah7Var.G4(j, peerSettings);
                    break;
                }
                break;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User X1 = ah7Var.X1(Long.valueOf(ah7Var.getUserConfig().e()));
                if (X1 == null) {
                    X1 = ah7Var.getUserConfig().f();
                    ah7Var.j4(X1, false, false);
                } else {
                    ah7Var.getUserConfig().v(X1);
                }
                if (X1 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(X1);
                    ah7Var.getMessagesStorage().o1(arrayList, null, false, true);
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
                    TLRPC.UserFull Y1 = ah7Var.Y1(j);
                    if (Y1 != null) {
                        Y1.profile_photo = tL_photos_photo.photo;
                        ah7Var.getMessagesStorage().m2(Y1, false);
                    }
                    ah7Var.getUserConfig().f().photo = X1.photo;
                    ah7Var.j4(X1, false, false);
                    ah7Var.getNotificationCenter().k(47, new Object[0]);
                    es7 notificationCenter = ah7Var.getNotificationCenter();
                    int i = ah7.u5;
                    notificationCenter.k(2, Integer.valueOf(ah7.u5));
                    ah7Var.getNotificationCenter().k(2, 2);
                    ah7Var.getUserConfig().u(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vc7(ah7 ah7Var, TLObject tLObject, long j) {
        this.b = ah7Var;
        this.c = tLObject;
        this.d = j;
    }
}
