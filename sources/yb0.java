// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yb0 {
    public final io5 a;
    public final io5 b;
    public final io5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final ec0[] i;
    public final ac0 j;

    public yb0(io5 io5Var, io5 io5Var2, io5 io5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, ec0[] ec0VarArr, ac0 ac0Var) {
        this.a = io5Var;
        this.b = io5Var2;
        this.c = io5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = ec0VarArr;
        this.j = ac0Var;
    }

    public static yb0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, ec0... ec0VarArr) {
        io5 io5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        io5 m = io5.m(pdc.t0, 0, chat);
        io5 m2 = io5.m(pdc.t0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            io5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = tc4.y(1000, chatFull.chat_photo.video_sizes);
            io5Var = io5.j(y, chatFull.chat_photo);
            str = tc4.s(null, y);
        }
        if (io5Var != null && io5Var.p == 2) {
            str2 = "g";
        }
        return new yb0(m, m2, io5Var, str3, str2, str, bitmapDrawable, chat, ec0VarArr, null);
    }

    public static yb0 b(TLRPC.User user, int i, ec0... ec0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        io5 m = io5.m(pdc.t0, 0, user);
        io5 m2 = io5.m(pdc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new yb0(m, m2, null, str, null, null, bitmapDrawable, user, ec0VarArr, new fc0(i, ep7.E0, user));
    }

    public static yb0 c(TLRPC.User user, TLRPC.UserFull userFull, ec0... ec0VarArr) {
        io5 io5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        io5 m = io5.m(pdc.t0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = io5.i(tc4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        io5 io5Var2 = m;
        io5 m2 = io5.m(pdc.t0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            io5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = tc4.y(1000, userFull.profile_photo.video_sizes);
            io5 j = io5.j(y, userFull.profile_photo);
            str = tc4.s(null, y);
            io5Var = j;
        }
        if (io5Var != null && io5Var.p == 2) {
            str2 = "g";
        }
        return new yb0(io5Var2, m2, io5Var, str3, str2, str, bitmapDrawable, userFull.user, ec0VarArr, null);
    }
}
