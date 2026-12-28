// default package

import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yt5 {
    public int a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public long e;
    public TLRPC.TL_fileLocationToBeDeprecated f;
    public String g;
    public r6a h;
    public TLRPC.Document i;
    public long j;
    public TLRPC.PhotoSize k;
    public TLRPC.Photo l;
    public byte m;
    public p5c n;
    public x7c o;
    public byte p;
    public int q;
    public long r;
    public long s;
    public long t;
    public String u;
    public zuf v;

    public static yt5 a(int i, tub tubVar) {
        TLRPC.ChatPhoto chatPhoto;
        p5c v5cVar;
        if (tubVar == null || (chatPhoto = tubVar.photo) == null) {
            return null;
        }
        if (i == 2) {
            if (chatPhoto.stripped_thumb == null) {
                return null;
            }
            yt5 yt5Var = new yt5();
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = new TLRPC.TL_photoStrippedSize();
            yt5Var.k = tL_photoStrippedSize;
            tL_photoStrippedSize.type = "s";
            tL_photoStrippedSize.bytes = tubVar.photo.stripped_thumb;
            return yt5Var;
        }
        TLRPC.FileLocation fileLocation = i == 0 ? chatPhoto.photo_big : chatPhoto.photo_small;
        if (fileLocation == null) {
            return null;
        }
        if (!pe2.T(tubVar)) {
            v5cVar = new v5c();
            v5cVar.chat_id = tubVar.id;
        } else {
            if (tubVar.access_hash == 0) {
                return null;
            }
            v5cVar = new r5c();
            v5cVar.channel_id = tubVar.id;
            v5cVar.access_hash = tubVar.access_hash;
        }
        p5c p5cVar = v5cVar;
        int i2 = tubVar.photo.dc_id;
        if (i2 == 0) {
            i2 = fileLocation.dc_id;
        }
        yt5 h = h(fileLocation, 0, null, null, p5cVar, i, i2, null, null);
        h.s = tubVar.photo.photo_id;
        return h;
    }

    public static yt5 b(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        yt5 yt5Var = new yt5();
        yt5Var.i = document;
        yt5Var.c = document.key;
        yt5Var.d = document.iv;
        yt5Var.r = document.size;
        return yt5Var;
    }

    public static yt5 c(TLRPC.PhotoSize photoSize, TLRPC.Document document) {
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            yt5 yt5Var = new yt5();
            yt5Var.k = photoSize;
            return yt5Var;
        }
        if (photoSize == null || document == null) {
            return null;
        }
        return h(photoSize.location, photoSize.size, null, document, null, 1, document.dc_id, null, photoSize.type);
    }

    public static yt5 d(TLRPC.VideoSize videoSize, TLRPC.Document document) {
        if (videoSize == null || document == null) {
            return null;
        }
        yt5 h = h(videoSize.location, videoSize.size, null, document, null, 1, document.dc_id, null, videoSize.type);
        if ("f".equals(videoSize.type)) {
            h.p = (byte) 1;
            return h;
        }
        h.p = (byte) 2;
        return h;
    }

    public static yt5 e(TLRPC.FileLocation fileLocation) {
        if (fileLocation == null) {
            return null;
        }
        yt5 yt5Var = new yt5();
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        yt5Var.f = tL_fileLocationToBeDeprecated;
        tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
        tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
        tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
        tL_fileLocationToBeDeprecated.dc_id = fileLocation.dc_id;
        return yt5Var;
    }

    public static yt5 f(TLRPC.PhotoSize photoSize, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Photo) {
            return i(photoSize, (TLRPC.Photo) tLObject);
        }
        if (tLObject instanceof TLRPC.Document) {
            return c(photoSize, (TLRPC.Document) tLObject);
        }
        if (!(tLObject instanceof TLRPC.Message)) {
            return null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            return null;
        }
        yt5 yt5Var = new yt5();
        yt5Var.k = photoSize;
        return yt5Var;
    }

    public static yt5 g(String str) {
        if (str == null) {
            return null;
        }
        yt5 yt5Var = new yt5();
        yt5Var.g = str;
        return yt5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static yt5 h(TLRPC.FileLocation fileLocation, int i, TLRPC.Photo photo, TLRPC.Document document, p5c p5cVar, int i2, int i3, x7c x7cVar, String str) {
        if (fileLocation == null) {
            return null;
        }
        if (photo == null && p5cVar == null && x7cVar == null && document == null) {
            return null;
        }
        yt5 yt5Var = new yt5();
        yt5Var.a = i3;
        yt5Var.l = photo;
        yt5Var.r = i;
        yt5Var.n = p5cVar;
        yt5Var.m = i2;
        yt5Var.o = x7cVar;
        if (!(fileLocation instanceof TLRPC.TL_fileLocationToBeDeprecated)) {
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
            yt5Var.f = tL_fileLocationToBeDeprecated;
            tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
            tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
            tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
            yt5Var.a = fileLocation.dc_id;
            yt5Var.b = fileLocation.file_reference;
            yt5Var.c = fileLocation.key;
            yt5Var.d = fileLocation.iv;
            yt5Var.e = fileLocation.secret;
            return yt5Var;
        }
        yt5Var.f = (TLRPC.TL_fileLocationToBeDeprecated) fileLocation;
        if (photo != null) {
            yt5Var.b = photo.file_reference;
            yt5Var.e = photo.access_hash;
            yt5Var.s = photo.id;
            yt5Var.u = str;
            return yt5Var;
        }
        if (document != null) {
            yt5Var.b = document.file_reference;
            yt5Var.e = document.access_hash;
            yt5Var.t = document.id;
            yt5Var.u = str;
        }
        return yt5Var;
    }

    public static yt5 i(TLRPC.PhotoSize photoSize, TLRPC.Photo photo) {
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            yt5 yt5Var = new yt5();
            yt5Var.k = photoSize;
            return yt5Var;
        }
        if (photoSize == null || photo == null) {
            return null;
        }
        int i = photo.dc_id;
        if (i == 0) {
            i = photoSize.location.dc_id;
        }
        return h(photoSize.location, photoSize.size, photo, null, null, 1, i, null, photoSize.type);
    }

    public static yt5 j(TLRPC.VideoSize videoSize, TLRPC.Photo photo) {
        if (videoSize == null || photo == null) {
            return null;
        }
        yt5 h = h(videoSize.location, videoSize.size, photo, null, null, 1, photo.dc_id, null, videoSize.type);
        h.p = (byte) 2;
        if ((videoSize.flags & 1) != 0) {
            h.j = (int) (videoSize.video_start_ts * 1000.0d);
        }
        return h;
    }

    public static yt5 k(TLRPC.PhotoSize photoSize, TLRPC.Document document, int i) {
        x7c x7cVar;
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            yt5 yt5Var = new yt5();
            yt5Var.k = photoSize;
            return yt5Var;
        }
        if (photoSize != null && document != null) {
            Pattern pattern = sy6.X1;
            int i2 = 0;
            while (true) {
                if (i2 >= document.attributes.size()) {
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                    x7c x7cVar2 = documentAttribute.stickerset;
                    if (!(x7cVar2 instanceof e8c)) {
                        x7cVar = x7cVar2;
                    }
                } else {
                    i2++;
                }
            }
            x7cVar = null;
            if (x7cVar != null) {
                yt5 h = h(photoSize.location, photoSize.size, null, null, null, 1, document.dc_id, x7cVar, photoSize.type);
                if (photoSize.type.equalsIgnoreCase("a")) {
                    h.p = (byte) 1;
                } else if (photoSize.type.equalsIgnoreCase("v")) {
                    h.p = (byte) 2;
                }
                h.q = i;
                return h;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yt5 l(int i, int i2, qzc qzcVar) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList;
        ArrayList<TLRPC.VideoSize> arrayList2;
        ArrayList<TLRPC.VideoSize> arrayList3;
        TLRPC.Photo photo2;
        ArrayList<TLRPC.VideoSize> arrayList4;
        p5c z5cVar;
        if (qzcVar != null && (userProfilePhoto = qzcVar.photo) != null) {
            if (i2 == 4 || i2 == 3) {
                gj7.w1(i);
                if (gj7.J2(qzcVar) && qzcVar.photo.has_video) {
                    rzc c2 = gj7.w1(i).c2(qzcVar.id);
                    if (c2 != null) {
                        if (!qzcVar.photo.personal || (photo2 = c2.personal_photo) == null || (arrayList4 = photo2.video_sizes) == null || arrayList4.isEmpty()) {
                            TLRPC.Photo photo3 = c2.profile_photo;
                            if (photo3 == null || photo3.id != qzcVar.photo.photo_id || (arrayList3 = photo3.video_sizes) == null || arrayList3.isEmpty()) {
                                TLRPC.Photo photo4 = c2.fallback_photo;
                                if (photo4 == null || photo4.id != qzcVar.photo.photo_id || (arrayList2 = photo4.video_sizes) == null || arrayList2.isEmpty()) {
                                    TLRPC.Photo photo5 = c2.profile_photo;
                                    if (photo5 != null && (arrayList = photo5.video_sizes) != null && !arrayList.isEmpty()) {
                                        photo = c2.profile_photo;
                                    }
                                } else {
                                    photo = c2.fallback_photo;
                                }
                            } else {
                                photo = c2.profile_photo;
                            }
                        } else {
                            photo = c2.personal_photo;
                        }
                        if (photo != null) {
                            ArrayList<TLRPC.VideoSize> arrayList5 = photo.video_sizes;
                            if (i2 == 4) {
                                return j(og4.z(1000, arrayList5), photo);
                            }
                            TLRPC.VideoSize z = og4.z(100, arrayList5);
                            int i3 = 0;
                            while (true) {
                                if (i3 >= photo.video_sizes.size()) {
                                    break;
                                }
                                if ("p".equals(photo.video_sizes.get(i3).type)) {
                                    z = photo.video_sizes.get(i3);
                                    break;
                                }
                                i3++;
                            }
                            return j(z, photo);
                        }
                    }
                    photo = null;
                    if (photo != null) {
                    }
                }
            } else if (i2 != 2) {
                TLRPC.FileLocation fileLocation = i2 == 0 ? userProfilePhoto.photo_big : userProfilePhoto.photo_small;
                if (fileLocation != null) {
                    if (qzcVar.access_hash != 0) {
                        z5cVar = new z5c();
                        z5cVar.user_id = qzcVar.id;
                        z5cVar.access_hash = qzcVar.access_hash;
                    } else if (qzcVar.fromMessageDialogId != 0 && qzcVar.fromMessageId != 0) {
                        z5cVar = new a6c();
                        z5cVar.user_id = qzcVar.id;
                        z5cVar.peer = gj7.w1(i).n1(qzcVar.fromMessageDialogId);
                        z5cVar.msg_id = qzcVar.fromMessageId;
                    }
                    p5c p5cVar = z5cVar;
                    int i4 = qzcVar.photo.dc_id;
                    if (i4 == 0) {
                        i4 = fileLocation.dc_id;
                    }
                    yt5 h = h(fileLocation, 0, null, null, p5cVar, i2, i4, null, null);
                    h.s = qzcVar.photo.photo_id;
                    return h;
                }
            } else if (userProfilePhoto.stripped_thumb != null) {
                yt5 yt5Var = new yt5();
                TLRPC.TL_photoStrippedSize tL_photoStrippedSize = new TLRPC.TL_photoStrippedSize();
                yt5Var.k = tL_photoStrippedSize;
                tL_photoStrippedSize.type = "s";
                tL_photoStrippedSize.bytes = qzcVar.photo.stripped_thumb;
                return yt5Var;
            }
        }
        return null;
    }

    public static yt5 m(int i, int i2, TLObject tLObject) {
        if (tLObject instanceof qzc) {
            return l(i, i2, (qzc) tLObject);
        }
        if (tLObject instanceof tub) {
            return a(i2, (tub) tLObject);
        }
        return null;
    }

    public static yt5 n(qzc qzcVar) {
        return m(b6f.w0, 2, qzcVar);
    }

    public static yt5 o(String str) {
        if (str == null) {
            return null;
        }
        yt5 yt5Var = new yt5();
        yt5Var.g = str;
        yt5Var.p = (byte) 2;
        return yt5Var;
    }

    public static yt5 p(zuf zufVar) {
        if (zufVar == null) {
            return null;
        }
        yt5 yt5Var = new yt5();
        if (zufVar.f) {
            yt5Var.g = zufVar.a;
            return yt5Var;
        }
        yt5Var.v = zufVar;
        yt5Var.r = zufVar.d;
        return yt5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r0.rich_message == null) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String s(Object obj, Object obj2, Object obj3) {
        Object obj4;
        String str;
        yt5 yt5Var;
        TLRPC.Message message;
        if (!(obj instanceof j2d)) {
            if (obj instanceof xa7) {
                xa7 xa7Var = (xa7) obj;
                if (xa7Var.D != 29) {
                    TLRPC.Message message2 = xa7Var.k;
                    if (message2 != null) {
                    }
                }
            }
            str = "stripped" + qh4.o(obj);
            if (y21.a && (obj instanceof xa7) && (message = ((xa7) obj).k) != null && message.rich_message != null) {
                StringBuilder p = vs8.p("[richmedia] strippedKey=", str, " fullObject=");
                p.append(obj2 != null ? "null" : obj2.getClass().getSimpleName());
                p.append(" stripped=");
                g59.r(obj3 != null ? obj3.getClass().getSimpleName() : "null", p);
            }
            return str;
        }
        if (!(obj2 instanceof yt5) || ((obj4 = (yt5Var = (yt5) obj2).i) == null && (obj4 = yt5Var.k) == null && (obj4 = yt5Var.l) == null)) {
            obj4 = obj2;
        }
        if (obj4 == null) {
            str = "stripped" + qh4.o(obj) + "_" + obj3;
        } else if (obj4 instanceof TLRPC.Document) {
            str = "stripped" + qh4.o(obj) + "_" + ((TLRPC.Document) obj4).id;
        } else if (obj4 instanceof TLRPC.Photo) {
            str = "stripped" + qh4.o(obj) + "_" + ((TLRPC.Photo) obj4).id;
        } else if (obj4 instanceof TLRPC.PhotoSize) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
            if (photoSize.location != null) {
                str = "stripped" + qh4.o(obj) + "_" + photoSize.location.local_id + "_" + photoSize.location.volume_id;
            } else {
                str = "stripped" + qh4.o(obj);
            }
        } else {
            if (obj4 instanceof TLRPC.FileLocation) {
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj4;
                str = "stripped" + qh4.o(obj) + "_" + fileLocation.local_id + "_" + fileLocation.volume_id;
            }
            str = "stripped" + qh4.o(obj);
        }
        if (y21.a) {
            StringBuilder p2 = vs8.p("[richmedia] strippedKey=", str, " fullObject=");
            p2.append(obj2 != null ? "null" : obj2.getClass().getSimpleName());
            p2.append(" stripped=");
            g59.r(obj3 != null ? obj3.getClass().getSimpleName() : "null", p2);
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String q(Object obj, Object obj2, boolean z) {
        if (this.h != null) {
            return this.h.b.dc_id + "_" + this.h.b.id;
        }
        TLRPC.PhotoSize photoSize = this.k;
        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize.bytes.length <= 0) {
                return null;
            }
            if (obj2 != 0) {
                this = obj2;
            }
            return s(obj, this, photoSize);
        }
        if (this.f != null) {
            return this.f.volume_id + "_" + this.f.local_id;
        }
        zuf zufVar = this.v;
        if (zufVar != null) {
            return Utilities.a(zufVar.a);
        }
        TLRPC.Document document = this.i;
        if (document == null) {
            String str = this.g;
            if (str != null) {
                return Utilities.a(str);
            }
            return null;
        }
        if (z || !(document instanceof zs3)) {
            if (document.id == 0 || document.dc_id == 0) {
                return null;
            }
            return this.i.dc_id + "_" + this.i.id;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.i.dc_id);
        sb.append("_");
        sb.append(this.i.id);
        sb.append("_");
        hsc hscVar = ((zs3) document).a;
        sb.append(aje.p0(hscVar));
        sb.append("_");
        sb.append(hscVar.accent_color);
        sb.append("_");
        sb.append(hscVar.message_colors.size() > 1 ? hscVar.message_colors.get(1).intValue() : 0);
        sb.append("_");
        sb.append(hscVar.message_colors.size() > 0 ? hscVar.message_colors.get(0).intValue() : 0);
        return sb.toString();
    }

    public final long r() {
        int i;
        TLRPC.PhotoSize photoSize = this.k;
        if (photoSize == null) {
            r6a r6aVar = this.h;
            if (r6aVar != null) {
                rmc rmcVar = r6aVar.b;
                if (rmcVar != null) {
                    return rmcVar.size;
                }
            } else {
                TLRPC.Document document = this.i;
                if (document != null) {
                    return document.size;
                }
                zuf zufVar = this.v;
                if (zufVar != null) {
                    i = zufVar.d;
                }
            }
            return this.r;
        }
        i = photoSize.size;
        return i;
    }
}
