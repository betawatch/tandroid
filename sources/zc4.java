// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zc4 extends rf0 {
    public static Pattern J;
    public static volatile gp3 K = new gp3("fileUploadQueue");
    public static SparseArray L = null;
    public static final zc4[] M = new zc4[4];
    public static final rc4 N = new rc4();
    public final HashMap E;
    public vo5 F;
    public int G;
    public final ConcurrentHashMap H;
    public final sc4 I;
    public int a;
    public final bd4[] b;
    public final bd4[] c;
    public final kd4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public zc4(int i) {
        super(i);
        this.b = new bd4[5];
        this.c = new bd4[5];
        this.e = new LinkedList();
        this.f = new LinkedList();
        this.h = new ConcurrentHashMap();
        this.n = new ConcurrentHashMap();
        this.r = 0;
        this.s = 0;
        this.w = new ConcurrentHashMap();
        this.x = new ConcurrentHashMap(10, 1.0f, 2);
        this.y = new HashMap();
        this.E = new HashMap();
        this.F = null;
        this.H = new ConcurrentHashMap();
        this.I = new sc4(this, (byte) 0);
        this.d = new kd4(i);
        int i2 = 0;
        while (true) {
            bd4[] bd4VarArr = this.b;
            if (i2 >= bd4VarArr.length) {
                break;
            }
            bd4VarArr[i2] = new bd4(i, 0, K);
            this.c[i2] = new bd4(i, 1, K);
            i2++;
        }
        if (g11.a) {
            K.a(this.I);
            K.d(this.I, 10000L);
        }
    }

    public static File A(int i) {
        File file = (File) L.get(i);
        if (file == null && i != 4) {
            file = (File) L.get(4);
        }
        if (g11.b && file != null) {
            try {
                if (!file.isDirectory()) {
                    file.mkdirs();
                }
            } catch (Exception unused) {
            }
        }
        return file;
    }

    public static String B(TLRPC.Document document) {
        String C = C(document);
        int lastIndexOf = C.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? C.substring(lastIndexOf + 1) : null;
        if (substring == null || substring.length() == 0) {
            substring = document.mime_type;
        }
        if (substring == null) {
            substring = "";
        }
        return substring.toUpperCase();
    }

    public static String C(TLRPC.Document document) {
        String str = null;
        if (document == null) {
            return null;
        }
        String str2 = document.file_name_fixed;
        if (str2 != null) {
            return str2;
        }
        String str3 = document.file_name;
        if (str3 == null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeFilename) {
                    str = documentAttribute.file_name;
                }
            }
            str3 = str;
        }
        String r = r(str3);
        return r != null ? r : "";
    }

    public static String D(String str) {
        if (str == null) {
            return "";
        }
        switch (str) {
            case "audio/ogg":
                return ".ogg";
            case "video/mp4":
                return ".mp4";
            case "video/x-matroska":
                return ".mkv";
            default:
                return "";
        }
    }

    public static String E(File file) {
        String name = file.getName();
        try {
            return name.substring(name.lastIndexOf(46) + 1);
        } catch (Exception unused) {
            return "";
        }
    }

    public static jd4 F(Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof a77)) {
                if (!(obj instanceof TL_stories.StoryItem)) {
                    return null;
                }
                jd4 jd4Var = new jd4();
                jd4Var.a = ((TL_stories.StoryItem) obj).dialogId;
                jd4Var.c = 23;
                return jd4Var;
            }
            a77 a77Var = (a77) obj;
            jd4 jd4Var2 = new jd4();
            jd4Var2.b = a77Var.e1();
            jd4Var2.a = a77.B0(a77Var.k);
            jd4Var2.c = a77Var.D;
            jd4Var2.d = a77Var.S1();
            return jd4Var2;
        }
        String str = (String) obj;
        if (!str.startsWith("sent_")) {
            return null;
        }
        Pattern pattern = J;
        if (pattern == null) {
            pattern = Pattern.compile("sent_.*_([0-9]+)_([0-9]+)_([0-9]+)_([0-9]+)");
            J = pattern;
        }
        try {
            Matcher matcher = pattern.matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            jd4 jd4Var3 = new jd4();
            jd4Var3.b = Integer.parseInt(matcher.group(1));
            jd4Var3.a = Long.parseLong(matcher.group(2));
            jd4Var3.c = Integer.parseInt(matcher.group(3));
            jd4Var3.d = Long.parseLong(matcher.group(4));
            return jd4Var3;
        } catch (Exception e) {
            ed4.g(e, true);
            return null;
        }
    }

    public static zc4 H(int i) {
        zc4 zc4Var;
        zc4[] zc4VarArr = M;
        zc4 zc4Var2 = zc4VarArr[i];
        if (zc4Var2 != null) {
            return zc4Var2;
        }
        synchronized (zc4.class) {
            zc4Var = zc4VarArr[i];
            if (zc4Var == null) {
                zc4Var = new zc4(i);
                zc4VarArr[i] = zc4Var;
            }
        }
        return zc4Var;
    }

    public static String I(String str) {
        int lastIndexOf = str.lastIndexOf(47);
        return lastIndexOf != -1 ? str.substring(lastIndexOf + 1) : "";
    }

    public static File J(TLObject tLObject) {
        return K(tLObject, null, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File K(TLObject tLObject, String str, boolean z, boolean z2) {
        File A;
        int i;
        int i2;
        long j;
        long j2;
        int i3;
        File A2;
        long j3;
        int i4;
        int i5;
        String f;
        int i6 = 0;
        if (!z) {
            if (tLObject instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) tLObject;
                if (!TextUtils.isEmpty(document.localPath)) {
                    return new File(document.localPath);
                }
                int i7 = document.key == null ? a77.P4(document) ? 1 : a77.J4(document) ? 2 : 3 : 4;
                j = document.id;
                i = document.dc_id;
                A = A(i7);
                i2 = i7;
            } else {
                if (tLObject instanceof TLRPC.Photo) {
                    return K(x(((TLRPC.Photo) tLObject).sizes, hl.Z0(true), false, null, false), str, false, z2);
                }
                if (tLObject instanceof TLRPC.PhotoSize) {
                    TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
                    if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
                        A2 = null;
                    } else {
                        TLRPC.FileLocation fileLocation = photoSize.location;
                        if (fileLocation == null || fileLocation.key != null || ((fileLocation.volume_id == -2147483648L && fileLocation.local_id < 0) || photoSize.size < 0)) {
                            i6 = 4;
                            A2 = A(4);
                        } else {
                            A2 = A(0);
                        }
                    }
                    TLRPC.FileLocation fileLocation2 = photoSize.location;
                    j3 = fileLocation2.volume_id;
                    i4 = fileLocation2.dc_id;
                    i5 = fileLocation2.local_id;
                } else if (tLObject instanceof TLRPC.TL_videoSize) {
                    TLRPC.TL_videoSize tL_videoSize = (TLRPC.TL_videoSize) tLObject;
                    TLRPC.FileLocation fileLocation3 = tL_videoSize.location;
                    if (fileLocation3 == null || fileLocation3.key != null || ((fileLocation3.volume_id == -2147483648L && fileLocation3.local_id < 0) || tL_videoSize.size < 0)) {
                        i6 = 4;
                        A2 = A(4);
                    } else {
                        A2 = A(0);
                    }
                    TLRPC.FileLocation fileLocation4 = tL_videoSize.location;
                    j3 = fileLocation4.volume_id;
                    i4 = fileLocation4.dc_id;
                    i5 = fileLocation4.local_id;
                } else if (tLObject instanceof TLRPC.FileLocation) {
                    TLRPC.FileLocation fileLocation5 = (TLRPC.FileLocation) tLObject;
                    if (fileLocation5.key == null) {
                        j2 = fileLocation5.volume_id;
                        if (j2 != -2147483648L || fileLocation5.local_id >= 0) {
                            i3 = fileLocation5.dc_id + (fileLocation5.local_id << 16);
                            A = A(0);
                            j = j2;
                            i = i3;
                            i2 = i6;
                        }
                    }
                    A = A(4);
                    j2 = 0;
                    i3 = 0;
                    j = j2;
                    i = i3;
                    i2 = i6;
                } else if ((tLObject instanceof TLRPC.UserProfilePhoto) || (tLObject instanceof TLRPC.ChatPhoto)) {
                    A = "s".equals("s") ? A(4) : A(0);
                } else if (tLObject instanceof y1d) {
                    y1d y1dVar = (y1d) tLObject;
                    A = y1dVar.e.startsWith("image/") ? A(0) : y1dVar.e.startsWith("audio/") ? A(1) : y1dVar.e.startsWith("video/") ? A(2) : A(3);
                } else if ((tLObject instanceof TLRPC.TL_secureFile) || (tLObject instanceof g2a)) {
                    A = A(4);
                } else {
                    i = 0;
                    i2 = 0;
                    A = null;
                    j = 0;
                }
                int i8 = (i5 << 16) + i4;
                j = j3;
                i = i8;
                A = A2;
                i2 = i6;
            }
            return A != null ? new File("") : (j == 0 || (f = H(wec.t0).d.f(i, i2, j, z2)) == null) ? new File(A, s(str, tLObject)) : new File(f);
        }
        A = A(4);
        j = 0;
        i = 0;
        i2 = 0;
        if (A != null) {
        }
    }

    public static File L(TLObject tLObject, boolean z) {
        return K(tLObject, null, z, true);
    }

    public static File M(TLRPC.Message message) {
        return N(message, false, true);
    }

    public static File N(TLRPC.Message message, boolean z, boolean z2) {
        TLRPC.PhotoSize x;
        TLRPC.PhotoSize x2;
        TLRPC.PhotoSize x3;
        if (message == null) {
            return new File("");
        }
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.Photo photo = message.action.photo;
            if (photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
                if (arrayList.size() > 0 && (x3 = x(arrayList, hl.Z0(false), false, null, false)) != null) {
                    return K(x3, null, z, z2);
                }
            }
        } else {
            if (a77.n1(message) instanceof TLRPC.TL_messageMediaDocument) {
                return K(a77.n1(message).document, null, z || a77.n1(message).ttl_seconds != 0, z2);
            }
            if (a77.n1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                ArrayList<TLRPC.PhotoSize> arrayList2 = a77.n1(message).photo.sizes;
                if (arrayList2.size() > 0 && (x2 = x(arrayList2, hl.Z0(true), false, null, true)) != null) {
                    return K(x2, null, z || a77.n1(message).ttl_seconds != 0, z2);
                }
            } else if (a77.n1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                if (a77.n1(message).webpage.document != null) {
                    return K(a77.n1(message).webpage.document, null, z, z2);
                }
                if (a77.n1(message).webpage.photo != null) {
                    ArrayList<TLRPC.PhotoSize> arrayList3 = a77.n1(message).webpage.photo.sizes;
                    if (arrayList3.size() > 0 && (x = x(arrayList3, hl.Z0(false), false, null, false)) != null) {
                        return K(x, null, z, z2);
                    }
                }
            } else if (a77.n1(message) instanceof TLRPC.TL_messageMediaInvoice) {
                return K(((TLRPC.TL_messageMediaInvoice) a77.n1(message)).photo, null, true, z2);
            }
        }
        return new File("");
    }

    public static File O(TLRPC.Message message) {
        return N(message, false, true);
    }

    public static TLRPC.TL_photoStrippedSize R(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                return (TLRPC.TL_photoStrippedSize) photoSize;
            }
        }
        return null;
    }

    public static TLRPC.VideoSize S(TLRPC.Photo photo) {
        if (photo != null && photo.video_sizes != null) {
            for (int i = 0; i < photo.video_sizes.size(); i++) {
                TLRPC.VideoSize videoSize = photo.video_sizes.get(i);
                if ((videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) || (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                    return videoSize;
                }
            }
        }
        return null;
    }

    public static boolean V(TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, TLRPC.Photo photo) {
        if (tL_fileLocationToBeDeprecated != null && (photo instanceof TLRPC.TL_photo)) {
            int size = photo.sizes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.FileLocation fileLocation = photo.sizes.get(i).location;
                if (fileLocation != null && fileLocation.local_id == tL_fileLocationToBeDeprecated.local_id && fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                    return true;
                }
            }
            if ((-tL_fileLocationToBeDeprecated.volume_id) == photo.id) {
                return true;
            }
        }
        return false;
    }

    public static void a(CountDownLatch countDownLatch, boolean z) {
        try {
            countDownLatch.await();
        } catch (Exception e) {
            ed4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) L.get(i);
    }

    public static boolean n(int i, long j) {
        boolean p = wec.h(k5.a(i).a).p();
        if (j >= 2097152000) {
            return j < 4194304000L && p;
        }
        return true;
    }

    public static void p(GZIPInputStream gZIPInputStream, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] bArr = new byte[TLObject.FLAG_12];
        int i = 0;
        do {
            int read = gZIPInputStream.read(bArr);
            if (read <= 0) {
                break;
            }
            Thread.yield();
            fileOutputStream.write(bArr, 0, read);
            i += read;
        } while (i < 2097152);
        fileOutputStream.getFD().sync();
        fileOutputStream.close();
    }

    public static void q(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        K.c(new oc4(arrayList, i));
    }

    public static String r(String str) {
        return str != null ? str.replaceAll("[\u0001-\u001f<>\u202e:\"/\\\\|?*\u007f]+", "").trim() : str;
    }

    public static String s(String str, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            String C = C(document);
            int lastIndexOf = C.lastIndexOf(46);
            String substring = lastIndexOf != -1 ? C.substring(lastIndexOf) : "";
            if (substring.length() <= 1) {
                substring = D(document.mime_type);
            }
            int length = substring.length();
            int i = document.dc_id;
            if (length > 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("_");
                return uv6.q(sb, document.id, substring);
            }
            return i + "_" + document.id;
        }
        if (tLObject instanceof g2a) {
            TLRPC.TL_secureFile tL_secureFile = ((g2a) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_secureFile.dc_id);
            sb2.append("_");
            return uv6.q(sb2, tL_secureFile.id, ".jpg");
        }
        if (tLObject instanceof TLRPC.TL_secureFile) {
            TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(tL_secureFile2.dc_id);
            sb3.append("_");
            return uv6.q(sb3, tL_secureFile2.id, ".jpg");
        }
        if (tLObject instanceof y1d) {
            y1d y1dVar = (y1d) tLObject;
            return Utilities.a(y1dVar.a) + "." + lp5.x(y1dVar.a, I(y1dVar.e));
        }
        if (tLObject instanceof TLRPC.PhotoSize) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
            TLRPC.FileLocation fileLocation = photoSize.location;
            if (fileLocation != null && !(fileLocation instanceof TLRPC.TL_fileLocationUnavailable)) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(photoSize.location.volume_id);
                sb4.append("_");
                sb4.append(photoSize.location.local_id);
                sb4.append(".");
                if (str == null) {
                    str = "jpg";
                }
                sb4.append(str);
                return sb4.toString();
            }
        } else if (tLObject instanceof TLRPC.TL_videoSize) {
            TLRPC.TL_videoSize tL_videoSize = (TLRPC.TL_videoSize) tLObject;
            TLRPC.FileLocation fileLocation2 = tL_videoSize.location;
            if (fileLocation2 != null && !(fileLocation2 instanceof TLRPC.TL_fileLocationUnavailable)) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(tL_videoSize.location.volume_id);
                sb5.append("_");
                sb5.append(tL_videoSize.location.local_id);
                sb5.append(".");
                if (str == null) {
                    str = "mp4";
                }
                sb5.append(str);
                return sb5.toString();
            }
        } else if (tLObject instanceof TLRPC.FileLocation) {
            if (!(tLObject instanceof TLRPC.TL_fileLocationUnavailable)) {
                TLRPC.FileLocation fileLocation3 = (TLRPC.FileLocation) tLObject;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(fileLocation3.volume_id);
                sb6.append("_");
                sb6.append(fileLocation3.local_id);
                sb6.append(".");
                if (str == null) {
                    str = "jpg";
                }
                sb6.append(str);
                return sb6.toString();
            }
        } else {
            if (tLObject instanceof TLRPC.UserProfilePhoto) {
                TLRPC.UserProfilePhoto userProfilePhoto = (TLRPC.UserProfilePhoto) tLObject;
                if (userProfilePhoto.photo_small != null) {
                    return "s".equals("s") ? s(str, userProfilePhoto.photo_small) : s(str, userProfilePhoto.photo_big);
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append(userProfilePhoto.photo_id);
                sb7.append("_s.");
                if (str == null) {
                    str = "jpg";
                }
                sb7.append(str);
                return sb7.toString();
            }
            if (tLObject instanceof TLRPC.ChatPhoto) {
                TLRPC.ChatPhoto chatPhoto = (TLRPC.ChatPhoto) tLObject;
                if (chatPhoto.photo_small != null) {
                    return "s".equals(null) ? s(str, chatPhoto.photo_small) : s(str, chatPhoto.photo_big);
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append(chatPhoto.photo_id);
                sb8.append("_null.");
                if (str == null) {
                    str = "jpg";
                }
                sb8.append(str);
                return sb8.toString();
            }
        }
        return "";
    }

    public static String t(TLObject tLObject) {
        return s(null, tLObject);
    }

    public static TLRPC.PhotoSize v(int i, ArrayList arrayList) {
        return x(arrayList, i, false, null, false);
    }

    public static TLRPC.PhotoSize w(int i, ArrayList arrayList, boolean z) {
        return x(arrayList, i, z, null, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0041, code lost:
    
        if (r5.dc_id != Integer.MIN_VALUE) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x005e, code lost:
    
        if (r5.dc_id != Integer.MIN_VALUE) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TLRPC.PhotoSize x(ArrayList arrayList, int i, boolean z, TLRPC.PhotoSize photoSize, boolean z2) {
        int max;
        TLRPC.PhotoSize photoSize2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) arrayList.get(i3);
                if (photoSize3 != null && photoSize3 != photoSize && !(photoSize3 instanceof TLRPC.TL_photoSizeEmpty) && !(photoSize3 instanceof TLRPC.TL_photoPathSize) && (!z2 || !(photoSize3 instanceof TLRPC.TL_photoStrippedSize))) {
                    if (z) {
                        max = Math.min(photoSize3.h, photoSize3.w);
                        if (photoSize2 != null) {
                            if (i > 100) {
                                TLRPC.FileLocation fileLocation = photoSize2.location;
                                if (fileLocation != null) {
                                }
                            }
                            if (!(photoSize3 instanceof TLRPC.TL_photoCachedSize)) {
                                if (i > i2) {
                                    if (i2 >= max) {
                                    }
                                }
                            }
                        }
                        photoSize2 = photoSize3;
                        i2 = max;
                    } else {
                        max = Math.max(photoSize3.w, photoSize3.h);
                        if (photoSize2 != null) {
                            if (i > 100) {
                                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                                if (fileLocation2 != null) {
                                }
                            }
                            if (!(photoSize3 instanceof TLRPC.TL_photoCachedSize)) {
                                if (max <= i) {
                                    if (i2 >= max) {
                                    }
                                }
                            }
                        }
                        photoSize2 = photoSize3;
                        i2 = max;
                    }
                }
            }
        }
        return photoSize2;
    }

    public static TLRPC.VideoSize y(int i, ArrayList arrayList) {
        TLRPC.FileLocation fileLocation;
        TLRPC.VideoSize videoSize = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.VideoSize videoSize2 = (TLRPC.VideoSize) arrayList.get(i3);
                if (videoSize2 != null && !(videoSize2 instanceof TLRPC.TL_videoSizeEmojiMarkup) && !(videoSize2 instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                    int max = Math.max(videoSize2.w, videoSize2.h);
                    if (videoSize == null || ((i > 100 && (fileLocation = videoSize.location) != null && fileLocation.dc_id == Integer.MIN_VALUE) || (max <= i && i2 < max))) {
                        videoSize = videoSize2;
                        i2 = max;
                    }
                }
            }
        }
        return videoSize;
    }

    public final int G(Object obj) {
        int i = this.G;
        this.G = i + 1;
        this.H.put(Integer.valueOf(i), obj);
        return i;
    }

    public final int P(int i) {
        int i2;
        int i3;
        if (i == 4) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i == 3) {
            i2 = this.a;
            this.a = i2 + 1;
            i3 = 1048577;
        } else {
            if (i != 2) {
                return i == 1 ? 65536 : 0;
            }
            i2 = this.a;
            this.a = i2 + 1;
            i3 = 65537;
        }
        return i2 + i3;
    }

    public final void Q(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().I);
        for (int i = 0; i < arrayList.size(); i++) {
            ((a77) arrayList.get(i)).Q = true;
        }
    }

    public final boolean T(String str) {
        return str != null && this.x.containsKey(str);
    }

    public final boolean U(TLRPC.Document document, boolean z) {
        if (document == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(s(null, document));
        sb.append(z ? "p" : "");
        return this.E.containsKey(sb.toString());
    }

    public final void W(mp5 mp5Var, Object obj, String str, int i, int i2) {
        if (mp5Var == null) {
            return;
        }
        X(mp5Var.i, mp5Var.h, mp5Var.v, mp5Var.f, mp5Var, obj, str, mp5Var.r(), i, (i2 != 0 || (mp5Var.c == null && (mp5Var.k == null || mp5Var.r() != 0))) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Runnable, qc4] */
    public final void X(final TLRPC.Document document, final g2a g2aVar, final y1d y1dVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final mp5 mp5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = s(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = s(null, document);
            } else if (y1dVar != null) {
                str2 = s(null, y1dVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() { // from class: qc4
            @Override // java.lang.Runnable
            public final void run() {
                zc4.this.Z(document, g2aVar, y1dVar, tL_fileLocationToBeDeprecated, mp5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            yc4 yc4Var = new yc4();
            yc4Var.a = r0;
            this.x.put(str3, yc4Var);
        }
        K.c(r0);
    }

    public final void Y(TLRPC.Document document, Object obj, int i, int i2) {
        if (document == null) {
            return;
        }
        X(document, null, null, null, null, obj, null, 0L, i, (i2 != 0 || document.key == null) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jc4 Z(TLRPC.Document document, g2a g2aVar, y1d y1dVar, TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, mp5 mp5Var, Object obj, String str, long j, int i, kc4 kc4Var, long j2, boolean z, int i2) {
        int i3;
        Object obj2;
        int i4;
        int i5;
        String str2;
        File file;
        jc4 jc4Var;
        int i6;
        jc4 jc4Var2;
        long j3;
        int i7;
        long j4;
        int i8;
        long j5;
        File A;
        String str3;
        File file2;
        boolean z2;
        jd4 F;
        File file3;
        a77 a77Var;
        String str4;
        boolean z3;
        a77 a77Var2;
        File A2;
        boolean z4;
        ConcurrentHashMap concurrentHashMap = this.w;
        String s = tL_fileLocationToBeDeprecated != null ? s(str, tL_fileLocationToBeDeprecated) : g2aVar != null ? s(null, g2aVar) : document != null ? s(null, document) : y1dVar != null ? s(null, y1dVar) : null;
        if (s == null || s.contains("-2147483648")) {
            return null;
        }
        if (s.startsWith("0_0")) {
            ed4.g(new RuntimeException("cant get hash from " + document), true);
            return null;
        }
        if (i2 == 10 || TextUtils.isEmpty(s) || s.contains("-2147483648")) {
            i3 = 1;
        } else {
            i3 = 1;
            this.x.put(s, new yc4());
        }
        if (document != null && (obj instanceof a77)) {
            a77 a77Var3 = (a77) obj;
            if (a77Var3.P && !a77Var3.M2()) {
                yq3 downloadController = getDownloadController();
                downloadController.getClass();
                TLRPC.Document F0 = a77Var3.F0();
                if (F0 != null) {
                    hl.d3(new vq3(downloadController, F0, a77Var3, (byte) 0));
                }
            }
        }
        jc4 jc4Var3 = (jc4) concurrentHashMap.get(s);
        int P = P(i);
        if (jc4Var3 != null) {
            if (i2 != 10 && jc4Var3.y) {
                jc4Var3.o(false);
            }
            jc4Var3.V0 = P > 0 ? i3 : 0;
            jc4Var3.b = kc4Var;
            jc4Var3.d = j2;
            jc4Var3.c = z;
            Utilities.d.c(new ac4(jc4Var3, kc4Var, (byte) 0));
            if (jc4Var3.W0 != P) {
                jc4Var3.W0 = P;
            } else {
                i3 = 0;
            }
            jc4Var3.e1.a(jc4Var3);
            xc4 xc4Var = jc4Var3.g0;
            if (xc4Var != null) {
                long j6 = jc4Var3.a0;
                long j7 = jc4Var3.b0;
                if (j6 != j7 && j7 > 0) {
                    xc4Var.a(jc4Var3, j6, j7);
                }
            }
            if (i3 != 0) {
                jc4Var3.e1.b(false);
            }
            return jc4Var3;
        }
        File A3 = A(4);
        int i9 = 3;
        if (g2aVar != null) {
            obj2 = obj;
            i4 = P;
            i5 = 4;
            str2 = s;
            file = A3;
            i6 = 3;
            j3 = 0;
            i7 = 0;
            jc4Var = new jc4(g2aVar);
        } else if (tL_fileLocationToBeDeprecated != null) {
            long j8 = tL_fileLocationToBeDeprecated.volume_id;
            obj2 = obj;
            i4 = P;
            i5 = 4;
            str2 = s;
            file = A3;
            i7 = tL_fileLocationToBeDeprecated.dc_id + (tL_fileLocationToBeDeprecated.local_id << 16);
            j3 = j8;
            jc4Var = new jc4(mp5Var, obj2, str, j);
            i6 = 0;
        } else {
            obj2 = obj;
            i4 = P;
            i5 = 4;
            str2 = s;
            file = A3;
            if (document != null) {
                jc4Var2 = new jc4(obj2, document);
                if (a77.P4(document)) {
                    i9 = i3;
                    j4 = 0;
                    i8 = 0;
                } else {
                    boolean J4 = a77.J4(document);
                    j4 = document.id;
                    i8 = document.dc_id;
                    if (J4) {
                        i9 = 2;
                    }
                }
                if (!a77.h4(document)) {
                    i7 = i8;
                    j3 = j4;
                    i6 = i9;
                    jc4Var = jc4Var2;
                }
            } else {
                if (y1dVar != null) {
                    jc4Var2 = new jc4(this.currentAccount, y1dVar);
                    if (y1dVar.b != null) {
                        i6 = 4;
                        jc4Var = jc4Var2;
                    } else if (y1dVar.e.equals("audio/ogg")) {
                        jc4Var = jc4Var2;
                        i6 = i3;
                    } else {
                        if (y1dVar.e.startsWith("video/")) {
                            jc4Var = jc4Var2;
                            j3 = 0;
                            i6 = 2;
                        } else if (!a77.r3(y1dVar) && y1dVar.e.startsWith("image/")) {
                            jc4Var = jc4Var2;
                            j3 = 0;
                            i6 = 0;
                        }
                        i7 = 0;
                    }
                } else {
                    jc4Var = jc4Var3;
                    i6 = 4;
                }
                j3 = 0;
                i7 = 0;
            }
            jc4Var = jc4Var2;
            i6 = i9;
            j3 = 0;
            i7 = 0;
        }
        int j9 = Utilities.j(jc4Var.U - 1, i5, 0);
        boolean z5 = obj2 instanceof TL_stories.StoryItem;
        bd4 bd4Var = (jc4Var.b0 > 20971520 || z5) ? this.c[j9] : this.b[j9];
        if (i2 != 0 && i2 != 10 && !z5) {
            if (i2 == 2) {
                jc4Var.n0 = i3;
                jc4Var.o0 = false;
            }
            str3 = str2;
            A = file;
            j5 = j3;
        } else if (j3 != 0) {
            String f = this.d.f(i7, i6, j3, true);
            int i10 = i7;
            j5 = j3;
            if (f != null) {
                File file4 = new File(f);
                if (file4.exists()) {
                    String name = file4.getName();
                    file2 = file4.getParentFile();
                    str3 = name;
                    z2 = true;
                    if (z2) {
                        A = A(i6);
                        if (z5) {
                            File A4 = A(6);
                            if (A4 != null) {
                                A = A4;
                                z3 = true;
                            }
                            z3 = false;
                        } else {
                            if ((i6 == 0 || i6 == 2) && !g11.b && (F = F(obj2)) != null) {
                                long j10 = F.a;
                                if (!getMessagesController().E2(j10) && !ig3.B(j10)) {
                                    if (obj2 instanceof a77) {
                                        a77 a77Var4 = (a77) obj2;
                                        if (!a77Var4.g4()) {
                                            file3 = A;
                                            if (!a77.Q4(a77Var4.k) && !a77Var4.M2() && !a77Var4.k.noforwards) {
                                                a77Var = a77Var4;
                                                if (y2f.d(j10 < 0 ? 1 : gd2.V(getMessagesController().M0(Long.valueOf(-j10))) ? 4 : 2, F, a77Var, this.currentAccount)) {
                                                    A = i6 == 0 ? A(100) : A(101);
                                                    if (A == null) {
                                                        A = file3;
                                                        z3 = false;
                                                    }
                                                    z3 = true;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(C(document)) && (obj2 instanceof a77)) {
                                                a77Var2 = (a77) obj2;
                                                if (a77Var2.U2() && !a77Var2.g4() && !a77.Q4(a77Var2.k)) {
                                                    String C = C(document);
                                                    A2 = A(5);
                                                    str4 = C;
                                                    if (A2 == null) {
                                                        A = A2;
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                        A = file3;
                                                    }
                                                    if (z3) {
                                                        jc4Var.c1 = new wx(j5, i10, i6);
                                                    }
                                                    str3 = str4;
                                                }
                                            }
                                            A = file3;
                                            str4 = str2;
                                            z3 = false;
                                            if (z3) {
                                            }
                                            str3 = str4;
                                        }
                                    } else {
                                        file3 = A;
                                        int i11 = F.c;
                                        if (i11 != 5 && i11 != 13 && i11 != 2) {
                                            a77Var = null;
                                            if (y2f.d(j10 < 0 ? 1 : gd2.V(getMessagesController().M0(Long.valueOf(-j10))) ? 4 : 2, F, a77Var, this.currentAccount)) {
                                            }
                                        }
                                        if (!TextUtils.isEmpty(C(document))) {
                                            a77Var2 = (a77) obj2;
                                            if (a77Var2.U2()) {
                                                String C2 = C(document);
                                                A2 = A(5);
                                                str4 = C2;
                                                if (A2 == null) {
                                                }
                                                if (z3) {
                                                }
                                                str3 = str4;
                                            }
                                        }
                                        A = file3;
                                        str4 = str2;
                                        z3 = false;
                                        if (z3) {
                                        }
                                        str3 = str4;
                                    }
                                }
                            }
                            file3 = A;
                            if (!TextUtils.isEmpty(C(document))) {
                            }
                            A = file3;
                            str4 = str2;
                            z3 = false;
                            if (z3) {
                            }
                            str3 = str4;
                        }
                        str4 = str2;
                        if (z3) {
                        }
                        str3 = str4;
                    } else {
                        A = file2;
                    }
                }
            }
            str3 = str2;
            file2 = file;
            z2 = false;
            if (z2) {
            }
        } else {
            j5 = j3;
            A = A(i6);
            str3 = str2;
        }
        int i12 = this.currentAccount;
        jc4Var.T0 = A;
        jc4Var.U0 = file;
        jc4Var.R = i12;
        String str5 = str2;
        jc4Var.r = str5;
        jc4Var.s = str3;
        jc4Var.e1 = bd4Var;
        if (i2 == 10) {
            jc4Var.o(true);
            z4 = true;
        } else {
            z4 = true;
        }
        Object obj3 = obj2;
        byte b = 0;
        jc4Var.g0 = new xc4(this, obj3, document, str5, i6);
        concurrentHashMap.put(str5, jc4Var);
        int i13 = i4;
        jc4Var.W0 = i13;
        kc4 kc4Var2 = kc4Var == null ? (kc4) je4.I.get(Long.valueOf(j5)) : kc4Var;
        if (kc4Var2 != null) {
            jc4Var.b = kc4Var2;
            jc4Var.d = j2;
            jc4Var.c = z;
            Utilities.d.c(new ac4(jc4Var, kc4Var2, b));
        }
        bd4Var.a(jc4Var);
        bd4Var.b((!jc4Var.j || i13 < 1048576) ? false : z4);
        if (g11.a) {
            StringBuilder p = tn8.p("create load operation fileName=", str5, " documentName=");
            p.append(C(document));
            p.append(" size=");
            p.append(hl.j0(jc4Var.b0, false, false));
            p.append(" position in queue ");
            p.append(((ArrayList) jc4Var.e1.d).indexOf(jc4Var));
            p.append(" account=");
            ls2.v(p, this.currentAccount, " cacheType=", i2, " priority=");
            p.append(jc4Var.W0);
            p.append(" stream=");
            p.append(kc4Var2);
            ed4.b(p.toString());
        }
        return jc4Var;
    }

    public final void a0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            hl.d3(new tc4(this, document, z, (byte) 1));
        } else {
            b0(document, z);
        }
    }

    public final void b(String str, boolean z) {
        if (str == null) {
            return;
        }
        K.c(new jc7((Object) this, z, (Object) str, (byte) 18));
    }

    public final void b0(TLRPC.Document document, boolean z) {
        String s = s(null, document);
        StringBuilder s2 = se4.s(s);
        s2.append(z ? "p" : "");
        if (this.E.remove(s2.toString()) != null) {
            getNotificationCenter().k(lq7.h1, s);
        }
    }

    public final void c() {
        for (String str : this.x.keySet()) {
            yc4 yc4Var = (yc4) this.x.get(str);
            qc4 qc4Var = yc4Var != null ? yc4Var.a : null;
            if (qc4Var != null) {
                K.a(qc4Var);
            }
            K.c(new pc4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            hl.d3(new tc4(this, document, z, (byte) 0));
        } else {
            e0(document, z);
        }
    }

    public final void d(TLRPC.Document document) {
        g(document);
    }

    public final void d0(TLRPC.Document document, boolean z) {
        if (document != null) {
            String s = s(null, document);
            StringBuilder s2 = se4.s(s);
            s2.append(z ? "" : "p");
            String sb = s2.toString();
            HashMap hashMap = this.E;
            if (hashMap.containsKey(sb)) {
                StringBuilder s3 = se4.s(s);
                s3.append(z ? "p" : "");
                hashMap.put(s3.toString(), Boolean.TRUE);
                getNotificationCenter().k(lq7.h1, s);
            }
        }
    }

    public final void e(TLRPC.Document document, g2a g2aVar, y1d y1dVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation == null && document == null && y1dVar == null && g2aVar == null && TextUtils.isEmpty(str2)) {
            return;
        }
        qc4 qc4Var = null;
        if (fileLocation != null) {
            str2 = s(str, fileLocation);
        } else if (document != null) {
            str2 = s(null, document);
        } else if (g2aVar != null) {
            str2 = s(null, g2aVar);
        } else if (y1dVar != null) {
            str2 = s(null, y1dVar);
        }
        yc4 yc4Var = (yc4) this.x.remove(str2);
        byte b = 1;
        if (yc4Var != null) {
            qc4Var = yc4Var.a;
            z = true;
        } else {
            z = false;
        }
        if (qc4Var != null) {
            K.a(qc4Var);
        }
        K.c(new pc4(this, str2, b));
        if (!z || document == null) {
            return;
        }
        hl.d3(new sc4(this, b));
    }

    public final void e0(TLRPC.Document document, boolean z) {
        String s = s(null, document);
        StringBuilder s2 = se4.s(s);
        s2.append(z ? "p" : "");
        this.E.put(s2.toString(), Boolean.TRUE);
        getNotificationCenter().k(lq7.h1, s);
    }

    public final void f(TLRPC.PhotoSize photoSize) {
        e(null, null, null, photoSize.location, null, null);
    }

    public final void f0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        kd4 kd4Var = this.d;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            int i = document.key == null ? a77.P4(document) ? 1 : a77.J4(document) ? 2 : 3 : 4;
            long j = document.id;
            int i2 = document.dc_id;
            kd4Var.getClass();
            kd4Var.h(new id4(kd4Var, j, i2, i, str, 1));
            return;
        }
        if (tLObject instanceof TLRPC.PhotoSize) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
            if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
                return;
            }
            TLRPC.FileLocation fileLocation = photoSize.location;
            if (fileLocation != null && fileLocation.key == null && ((fileLocation.volume_id != -2147483648L || fileLocation.local_id >= 0) && photoSize.size >= 0)) {
                r9 = 0;
            }
            long j2 = fileLocation.volume_id;
            int i3 = fileLocation.dc_id + (fileLocation.local_id << 16);
            kd4Var.getClass();
            kd4Var.h(new id4(kd4Var, j2, i3, r9, str, 1));
        }
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(final ngc ngcVar, final String str) {
        final hy3 hy3Var = new hy3(this, r0, (byte) 17);
        hq7[] hq7VarArr = {new hq7() { // from class: nc4
            @Override // hq7
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = lq7.U1;
                String str2 = str;
                ngc ngcVar2 = ngcVar;
                hy3 hy3Var2 = hy3Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        ngcVar2.a((TLRPC.InputFile) objArr[1]);
                        hy3Var2.run();
                        return;
                    }
                    return;
                }
                if (i == lq7.V1 && objArr[0] == str2) {
                    ngcVar2.a(null);
                    hy3Var2.run();
                }
            }
        }};
        getNotificationCenter().a(hq7VarArr[0], lq7.U1);
        getNotificationCenter().a(hq7VarArr[0], lq7.V1);
        i0(false, 67108864, str, false);
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        K.c(new Runnable() { // from class: vc4
            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                zc4 zc4Var = zc4.this;
                HashMap hashMap = zc4Var.y;
                ConcurrentHashMap concurrentHashMap = zc4Var.h;
                ConcurrentHashMap concurrentHashMap2 = zc4Var.n;
                boolean z4 = z;
                String str2 = str;
                if (z4) {
                    if (concurrentHashMap2.containsKey(str2)) {
                        return;
                    }
                } else if (concurrentHashMap.containsKey(str2)) {
                    return;
                }
                long j3 = j;
                if (j3 == 0 || ((Long) hashMap.get(str2)) == null) {
                    j2 = j3;
                } else {
                    hashMap.remove(str2);
                    j2 = 0;
                }
                String str3 = str2;
                pe4 pe4Var = new pe4(zc4Var.currentAccount, i, j2, str3, z4);
                vo5 vo5Var = zc4Var.F;
                if (vo5Var != null && j3 != 0) {
                    vo5Var.a(pe4Var, str3, 0L, j3, z4);
                    pe4Var = pe4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, pe4Var);
                } else {
                    concurrentHashMap.put(str3, pe4Var);
                }
                if (z3) {
                    pe4Var.E = true;
                }
                boolean z5 = z2;
                pe4Var.o = new wc4(zc4Var, z4, str3, z5);
                if (z5) {
                    int i2 = zc4Var.s;
                    if (i2 >= 1) {
                        zc4Var.f.add(pe4Var);
                        return;
                    } else {
                        zc4Var.s = i2 + 1;
                        pe4Var.c();
                        return;
                    }
                }
                int i3 = zc4Var.r;
                if (i3 >= 1) {
                    zc4Var.e.add(pe4Var);
                } else {
                    zc4Var.r = i3 + 1;
                    pe4Var.c();
                }
            }
        });
    }

    public final void i(int i, TLRPC.Document document, g2a g2aVar, y1d y1dVar, TLRPC.FileLocation fileLocation, String str) {
        if (fileLocation == null && document == null && y1dVar == null && g2aVar == null) {
            return;
        }
        K.c(new uc4((Object) this, (Object) (fileLocation != null ? s(str, fileLocation) : document != null ? s(null, document) : g2aVar != null ? s(null, g2aVar) : y1dVar != null ? s(null, y1dVar) : null), i, (byte) 0));
    }

    public final void i0(boolean z, int i, String str, boolean z2) {
        h0(str, z, z2, 0L, i, false);
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().I);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((a77) arrayList2.get(i)).K(true);
            if (((a77) arrayList2.get(i)).z0) {
                arrayList.add((a77) arrayList2.get(i));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        hl.d3(new hy3(this, arrayList, (byte) 19));
    }

    public final boolean l(String str) {
        jc4 jc4Var;
        if (str == null || (jc4Var = (jc4) this.w.get(str)) == null || !jc4Var.l) {
            return false;
        }
        jc4Var.l = false;
        return true;
    }

    public final void m(ArrayList arrayList) {
        kd4 kd4Var = this.d;
        kd4Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[1];
        co1 co1Var = new co1(kd4Var, arrayList2, jArr, countDownLatch, (byte) 17);
        kd4Var.d();
        gp3 gp3Var = kd4Var.a;
        Handler handler = gp3Var.a;
        if (handler != null) {
            handler.postAtFrontOfQueue(co1Var);
        } else {
            synchronized (gp3Var.b) {
                ArrayList arrayList3 = gp3Var.c;
                if (arrayList3 != null) {
                    arrayList3.add(new fp3(1, 0L, co1Var));
                } else {
                    gp3Var.a.postAtFrontOfQueue(co1Var);
                }
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            ed4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("checkMediaExistance size=");
        sb.append(arrayList.size());
        sb.append(" time=");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" thread_time=");
        tn8.q(jArr[0], sb);
        boolean z = g11.a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            ed4.g(new Exception("warning, not allowed in main thread"), true);
        }
    }

    public final void o(String str, boolean z, long j, long j2, Float f) {
        K.c(new mc4(this, z, str, j, j2, f));
    }

    public final float u(String str, float f) {
        jc4 jc4Var;
        if (!TextUtils.isEmpty(str) && (jc4Var = (jc4) this.w.get(str)) != null) {
            ArrayList arrayList = jc4Var.N;
            if (jc4Var.b0 != 0 && arrayList != null) {
                return (jc4Var.f((int) (r5 * f), r5, arrayList) / jc4Var.b0) + f;
            }
        }
        return 0.0f;
    }

    public final void z(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().H);
        for (int i = 0; i < arrayList.size(); i++) {
            ((a77) arrayList.get(i)).Q = true;
        }
    }
}
