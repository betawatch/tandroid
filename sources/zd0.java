// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zd0 {
    public final au5 a;
    public final au5 b;
    public final au5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final ee0[] i;
    public final yd0 j;

    public zd0(au5 au5Var, au5 au5Var2, au5 au5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, ee0[] ee0VarArr, yd0 yd0Var) {
        this.a = au5Var;
        this.b = au5Var2;
        this.c = au5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = ee0VarArr;
        this.j = yd0Var;
    }

    public static zd0 a(bxb bxbVar, dxb dxbVar, ee0... ee0VarArr) {
        au5 au5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        au5 m = au5.m(t9f.w0, 0, bxbVar);
        au5 m2 = au5.m(t9f.w0, 1, bxbVar);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (bxbVar == null || (chatPhoto = bxbVar.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = dxbVar.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            au5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = pg4.z(1000, dxbVar.chat_photo.video_sizes);
            au5Var = au5.j(z, dxbVar.chat_photo);
            str = pg4.t(null, z);
        }
        if (au5Var != null && au5Var.p == 2) {
            str2 = "g";
        }
        return new zd0(m, m2, au5Var, str3, str2, str, bitmapDrawable, bxbVar, ee0VarArr, null);
    }

    public static zd0 b(k2d k2dVar, int i, ee0... ee0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        au5 m = au5.m(t9f.w0, 0, k2dVar);
        au5 m2 = au5.m(t9f.w0, 1, k2dVar);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (k2dVar != null && (userProfilePhoto = k2dVar.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new zd0(m, m2, null, str, null, null, bitmapDrawable, k2dVar, ee0VarArr, new yd0(k2dVar, i, ex7.G0, (byte) 1));
    }

    public static zd0 c(k2d k2dVar, l2d l2dVar, ee0... ee0VarArr) {
        au5 au5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        au5 m = au5.m(t9f.w0, 0, l2dVar.user);
        String str2 = null;
        if (m == null && (photo = l2dVar.profile_photo) != null) {
            m = au5.i(pg4.y(photo.sizes, 500, false, null, false), l2dVar.profile_photo);
        }
        au5 au5Var2 = m;
        au5 m2 = au5.m(t9f.w0, 1, l2dVar.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (k2dVar == null || (userProfilePhoto = k2dVar.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = l2dVar.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            au5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = pg4.z(1000, l2dVar.profile_photo.video_sizes);
            au5 j = au5.j(z, l2dVar.profile_photo);
            str = pg4.t(null, z);
            au5Var = j;
        }
        if (au5Var != null && au5Var.p == 2) {
            str2 = "g";
        }
        return new zd0(au5Var2, m2, au5Var, str3, str2, str, bitmapDrawable, l2dVar.user, ee0VarArr, null);
    }
}
