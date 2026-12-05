// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wc0 {
    public final lr5 a;
    public final lr5 b;
    public final lr5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final cd0[] i;
    public final yc0 j;

    public wc0(lr5 lr5Var, lr5 lr5Var2, lr5 lr5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, cd0[] cd0VarArr, yc0 yc0Var) {
        this.a = lr5Var;
        this.b = lr5Var2;
        this.c = lr5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = cd0VarArr;
        this.j = yc0Var;
    }

    public static wc0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, cd0... cd0VarArr) {
        lr5 lr5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        lr5 m = lr5.m(nic.t0, 0, chat);
        lr5 m2 = lr5.m(nic.t0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            lr5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = ze4.y(1000, chatFull.chat_photo.video_sizes);
            lr5Var = lr5.j(y, chatFull.chat_photo);
            str = ze4.s(null, y);
        }
        if (lr5Var != null && lr5Var.p == 2) {
            str2 = "g";
        }
        return new wc0(m, m2, lr5Var, str3, str2, str, bitmapDrawable, chat, cd0VarArr, null);
    }

    public static wc0 b(TLRPC.User user, int i, cd0... cd0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        lr5 m = lr5.m(nic.t0, 0, user);
        lr5 m2 = lr5.m(nic.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new wc0(m, m2, null, str, null, null, bitmapDrawable, user, cd0VarArr, new dd0(i, rt7.G0, user));
    }

    public static wc0 c(TLRPC.User user, TLRPC.UserFull userFull, cd0... cd0VarArr) {
        lr5 lr5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        lr5 m = lr5.m(nic.t0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = lr5.i(ze4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        lr5 lr5Var2 = m;
        lr5 m2 = lr5.m(nic.t0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            lr5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = ze4.y(1000, userFull.profile_photo.video_sizes);
            lr5 j = lr5.j(y, userFull.profile_photo);
            str = ze4.s(null, y);
            lr5Var = j;
        }
        if (lr5Var != null && lr5Var.p == 2) {
            str2 = "g";
        }
        return new wc0(lr5Var2, m2, lr5Var, str3, str2, str, bitmapDrawable, userFull.user, cd0VarArr, null);
    }
}
