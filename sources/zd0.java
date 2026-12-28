// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zd0 {
    public final yt5 a;
    public final yt5 b;
    public final yt5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final ee0[] i;
    public final yd0 j;

    public zd0(yt5 yt5Var, yt5 yt5Var2, yt5 yt5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, ee0[] ee0VarArr, yd0 yd0Var) {
        this.a = yt5Var;
        this.b = yt5Var2;
        this.c = yt5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = ee0VarArr;
        this.j = yd0Var;
    }

    public static zd0 a(tub tubVar, vub vubVar, ee0... ee0VarArr) {
        yt5 yt5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        yt5 m = yt5.m(b6f.w0, 0, tubVar);
        yt5 m2 = yt5.m(b6f.w0, 1, tubVar);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (tubVar == null || (chatPhoto = tubVar.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = vubVar.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            yt5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = og4.z(1000, vubVar.chat_photo.video_sizes);
            yt5Var = yt5.j(z, vubVar.chat_photo);
            str = og4.t(null, z);
        }
        if (yt5Var != null && yt5Var.p == 2) {
            str2 = "g";
        }
        return new zd0(m, m2, yt5Var, str3, str2, str, bitmapDrawable, tubVar, ee0VarArr, null);
    }

    public static zd0 b(qzc qzcVar, int i, ee0... ee0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        yt5 m = yt5.m(b6f.w0, 0, qzcVar);
        yt5 m2 = yt5.m(b6f.w0, 1, qzcVar);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (qzcVar != null && (userProfilePhoto = qzcVar.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new zd0(m, m2, null, str, null, null, bitmapDrawable, qzcVar, ee0VarArr, new yd0(qzcVar, i, yv7.G0, (byte) 1));
    }

    public static zd0 c(qzc qzcVar, rzc rzcVar, ee0... ee0VarArr) {
        yt5 yt5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        yt5 m = yt5.m(b6f.w0, 0, rzcVar.user);
        String str2 = null;
        if (m == null && (photo = rzcVar.profile_photo) != null) {
            m = yt5.i(og4.y(photo.sizes, 500, false, null, false), rzcVar.profile_photo);
        }
        yt5 yt5Var2 = m;
        yt5 m2 = yt5.m(b6f.w0, 1, rzcVar.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (qzcVar == null || (userProfilePhoto = qzcVar.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = rzcVar.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            yt5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = og4.z(1000, rzcVar.profile_photo.video_sizes);
            yt5 j = yt5.j(z, rzcVar.profile_photo);
            str = og4.t(null, z);
            yt5Var = j;
        }
        if (yt5Var != null && yt5Var.p == 2) {
            str2 = "g";
        }
        return new zd0(yt5Var2, m2, yt5Var, str3, str2, str, bitmapDrawable, rzcVar.user, ee0VarArr, null);
    }
}
