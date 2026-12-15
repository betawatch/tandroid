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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xf4 extends zg0 {
    public static Pattern J;
    public static volatile tr3 K = new tr3("fileUploadQueue");
    public static SparseArray L = null;
    public static final xf4[] M = new xf4[4];
    public static final pf4 N = new pf4();
    public final HashMap E;
    public ct5 F;
    public int G;
    public final ConcurrentHashMap H;
    public final qf4 I;
    public int a;
    public final zf4[] b;
    public final zf4[] c;
    public final jg4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public xf4(int i) {
        super(i);
        this.b = new zf4[5];
        this.c = new zf4[5];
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
        this.I = new qf4(this, (byte) 0);
        this.d = new jg4(i);
        int i2 = 0;
        while (true) {
            zf4[] zf4VarArr = this.b;
            if (i2 >= zf4VarArr.length) {
                break;
            }
            zf4VarArr[i2] = new zf4(i, 0, K);
            this.c[i2] = new zf4(i, 1, K);
            i2++;
        }
        if (o21.a) {
            K.a(this.I);
            K.c(this.I, 10000L);
        }
    }

    public static File A(int i) {
        File file = (File) L.get(i);
        if (file == null && i != 4) {
            file = (File) L.get(4);
        }
        if (o21.b && file != null) {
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

    public static ig4 F(Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof bb7)) {
                if (!(obj instanceof TL_stories.StoryItem)) {
                    return null;
                }
                ig4 ig4Var = new ig4();
                ig4Var.a = ((TL_stories.StoryItem) obj).dialogId;
                ig4Var.c = 23;
                return ig4Var;
            }
            bb7 bb7Var = (bb7) obj;
            ig4 ig4Var2 = new ig4();
            ig4Var2.b = bb7Var.f1();
            ig4Var2.a = bb7.B0(bb7Var.k);
            ig4Var2.c = bb7Var.D;
            ig4Var2.d = bb7Var.T1();
            return ig4Var2;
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
            ig4 ig4Var3 = new ig4();
            ig4Var3.b = Integer.parseInt(matcher.group(1));
            ig4Var3.a = Long.parseLong(matcher.group(2));
            ig4Var3.c = Integer.parseInt(matcher.group(3));
            ig4Var3.d = Long.parseLong(matcher.group(4));
            return ig4Var3;
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }

    public static xf4 H(int i) {
        xf4 xf4Var;
        xf4[] xf4VarArr = M;
        xf4 xf4Var2 = xf4VarArr[i];
        if (xf4Var2 != null) {
            return xf4Var2;
        }
        synchronized (xf4.class) {
            xf4Var = xf4VarArr[i];
            if (xf4Var == null) {
                xf4Var = new xf4(i);
                xf4VarArr[i] = xf4Var;
            }
        }
        return xf4Var;
    }

    public static String I(String str) {
        int lastIndexOf = str.lastIndexOf(47);
        return lastIndexOf != -1 ? str.substring(lastIndexOf + 1) : "";
    }

    public static File J(String str, TLObject tLObject, boolean z) {
        return L(tLObject, str, false, z);
    }

    public static File K(TLObject tLObject) {
        return L(tLObject, null, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File L(TLObject tLObject, String str, boolean z, boolean z2) {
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
        String g;
        int i6 = 0;
        if (!z) {
            if (tLObject instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) tLObject;
                if (!TextUtils.isEmpty(document.localPath)) {
                    return new File(document.localPath);
                }
                int i7 = document.key == null ? bb7.S4(document) ? 1 : bb7.M4(document) ? 2 : 3 : 4;
                j = document.id;
                i = document.dc_id;
                A = A(i7);
                i2 = i7;
            } else {
                if (tLObject instanceof TLRPC.Photo) {
                    return L(x(((TLRPC.Photo) tLObject).sizes, bm.a1(true), false, null, false), str, false, z2);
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
                } else if (tLObject instanceof n8d) {
                    n8d n8dVar = (n8d) tLObject;
                    A = n8dVar.e.startsWith("image/") ? A(0) : n8dVar.e.startsWith("audio/") ? A(1) : n8dVar.e.startsWith("video/") ? A(2) : A(3);
                } else if ((tLObject instanceof TLRPC.TL_secureFile) || (tLObject instanceof l7a)) {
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
            return A != null ? new File("") : (j == 0 || (g = H(glc.t0).d.g(i, i2, j, z2)) == null) ? new File(A, s(str, tLObject)) : new File(g);
        }
        A = A(4);
        j = 0;
        i = 0;
        i2 = 0;
        if (A != null) {
        }
    }

    public static File M(TLObject tLObject, boolean z) {
        return L(tLObject, null, z, true);
    }

    public static File N(TLRPC.Message message) {
        return O(message, false, true);
    }

    public static File O(TLRPC.Message message, boolean z, boolean z2) {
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
                if (arrayList.size() > 0 && (x3 = x(arrayList, bm.a1(false), false, null, false)) != null) {
                    return L(x3, null, z, z2);
                }
            }
        } else {
            if (bb7.o1(message) instanceof TLRPC.TL_messageMediaDocument) {
                return L(bb7.o1(message).document, null, z || bb7.o1(message).ttl_seconds != 0, z2);
            }
            if (bb7.o1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                ArrayList<TLRPC.PhotoSize> arrayList2 = bb7.o1(message).photo.sizes;
                if (arrayList2.size() > 0 && (x2 = x(arrayList2, bm.a1(true), false, null, true)) != null) {
                    return L(x2, null, z || bb7.o1(message).ttl_seconds != 0, z2);
                }
            } else if (bb7.o1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                if (bb7.o1(message).webpage.document != null) {
                    return L(bb7.o1(message).webpage.document, null, z, z2);
                }
                if (bb7.o1(message).webpage.photo != null) {
                    ArrayList<TLRPC.PhotoSize> arrayList3 = bb7.o1(message).webpage.photo.sizes;
                    if (arrayList3.size() > 0 && (x = x(arrayList3, bm.a1(false), false, null, false)) != null) {
                        return L(x, null, z, z2);
                    }
                }
            } else if (bb7.o1(message) instanceof TLRPC.TL_messageMediaInvoice) {
                return L(((TLRPC.TL_messageMediaInvoice) bb7.o1(message)).photo, null, true, z2);
            }
        }
        return new File("");
    }

    public static File P(TLRPC.Message message) {
        return O(message, false, true);
    }

    public static TLRPC.TL_photoStrippedSize S(ArrayList arrayList) {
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

    public static TLRPC.VideoSize T(TLRPC.Photo photo) {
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

    public static boolean W(TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, TLRPC.Photo photo) {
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
            cg4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) L.get(i);
    }

    public static boolean n(int i, long j) {
        boolean p = glc.h(k5.a(i).a).p();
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
        K.b(new mf4(arrayList, i));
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
                return e37.p(sb, document.id, substring);
            }
            return i + "_" + document.id;
        }
        if (tLObject instanceof l7a) {
            TLRPC.TL_secureFile tL_secureFile = ((l7a) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_secureFile.dc_id);
            sb2.append("_");
            return e37.p(sb2, tL_secureFile.id, ".jpg");
        }
        if (tLObject instanceof TLRPC.TL_secureFile) {
            TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(tL_secureFile2.dc_id);
            sb3.append("_");
            return e37.p(sb3, tL_secureFile2.id, ".jpg");
        }
        if (tLObject instanceof n8d) {
            n8d n8dVar = (n8d) tLObject;
            return Utilities.a(n8dVar.a) + "." + st5.x(n8dVar.a, I(n8dVar.e));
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

    public final int Q(int i) {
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

    public final void R(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().I);
        for (int i = 0; i < arrayList.size(); i++) {
            ((bb7) arrayList.get(i)).Q = true;
        }
    }

    public final boolean U(String str) {
        return str != null && this.x.containsKey(str);
    }

    public final boolean V(TLRPC.Document document, boolean z) {
        if (document == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(s(null, document));
        sb.append(z ? "p" : "");
        return this.E.containsKey(sb.toString());
    }

    public final void X(tt5 tt5Var, Object obj, String str, int i, int i2) {
        if (tt5Var == null) {
            return;
        }
        Y(tt5Var.i, tt5Var.h, tt5Var.v, tt5Var.f, tt5Var, obj, str, tt5Var.r(), i, (i2 != 0 || (tt5Var.c == null && (tt5Var.k == null || tt5Var.r() != 0))) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Runnable, of4] */
    public final void Y(final TLRPC.Document document, final l7a l7aVar, final n8d n8dVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final tt5 tt5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = s(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = s(null, document);
            } else if (n8dVar != null) {
                str2 = s(null, n8dVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() { // from class: of4
            @Override // java.lang.Runnable
            public final void run() {
                xf4.this.a0(document, l7aVar, n8dVar, tL_fileLocationToBeDeprecated, tt5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            wf4 wf4Var = new wf4();
            wf4Var.a = r0;
            this.x.put(str3, wf4Var);
        }
        K.b(r0);
    }

    public final void Z(TLRPC.Document document, Object obj, int i, int i2) {
        if (document == null) {
            return;
        }
        Y(document, null, null, null, null, obj, null, 0L, i, (i2 != 0 || document.key == null) ? i2 : 1);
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
    public final hf4 a0(TLRPC.Document document, l7a l7aVar, n8d n8dVar, TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, tt5 tt5Var, Object obj, String str, long j, int i, if4 if4Var, long j2, boolean z, int i2) {
        int i3;
        Object obj2;
        int i4;
        int i5;
        String str2;
        File file;
        hf4 hf4Var;
        int i6;
        hf4 hf4Var2;
        long j3;
        int i7;
        long j4;
        int i8;
        long j5;
        File A;
        String str3;
        File file2;
        boolean z2;
        ig4 F;
        File file3;
        bb7 bb7Var;
        String str4;
        boolean z3;
        bb7 bb7Var2;
        File A2;
        boolean z4;
        ConcurrentHashMap concurrentHashMap = this.w;
        String s = tL_fileLocationToBeDeprecated != null ? s(str, tL_fileLocationToBeDeprecated) : l7aVar != null ? s(null, l7aVar) : document != null ? s(null, document) : n8dVar != null ? s(null, n8dVar) : null;
        if (s == null || s.contains("-2147483648")) {
            return null;
        }
        if (s.startsWith("0_0")) {
            cg4.g(new RuntimeException("cant get hash from " + document), true);
            return null;
        }
        if (i2 == 10 || TextUtils.isEmpty(s) || s.contains("-2147483648")) {
            i3 = 1;
        } else {
            i3 = 1;
            this.x.put(s, new wf4());
        }
        if (document != null && (obj instanceof bb7)) {
            bb7 bb7Var3 = (bb7) obj;
            if (bb7Var3.P && !bb7Var3.O2()) {
                lt3 downloadController = getDownloadController();
                downloadController.getClass();
                TLRPC.Document F0 = bb7Var3.F0();
                if (F0 != null) {
                    bm.f3(new it3(downloadController, F0, bb7Var3, (byte) 0));
                }
            }
        }
        hf4 hf4Var3 = (hf4) concurrentHashMap.get(s);
        int Q = Q(i);
        if (hf4Var3 != null) {
            if (i2 != 10 && hf4Var3.y) {
                hf4Var3.o(false);
            }
            hf4Var3.V0 = Q > 0 ? i3 : 0;
            hf4Var3.b = if4Var;
            hf4Var3.d = j2;
            hf4Var3.c = z;
            Utilities.d.b(new ye4(hf4Var3, if4Var, (byte) 0));
            if (hf4Var3.W0 != Q) {
                hf4Var3.W0 = Q;
            } else {
                i3 = 0;
            }
            hf4Var3.e1.a(hf4Var3);
            vf4 vf4Var = hf4Var3.g0;
            if (vf4Var != null) {
                long j6 = hf4Var3.a0;
                long j7 = hf4Var3.b0;
                if (j6 != j7 && j7 > 0) {
                    vf4Var.a(hf4Var3, j6, j7);
                }
            }
            if (i3 != 0) {
                hf4Var3.e1.b(false);
            }
            return hf4Var3;
        }
        File A3 = A(4);
        int i9 = 3;
        if (l7aVar != null) {
            obj2 = obj;
            i4 = Q;
            i5 = 4;
            str2 = s;
            file = A3;
            i6 = 3;
            j3 = 0;
            i7 = 0;
            hf4Var = new hf4(l7aVar);
        } else if (tL_fileLocationToBeDeprecated != null) {
            long j8 = tL_fileLocationToBeDeprecated.volume_id;
            obj2 = obj;
            i4 = Q;
            i5 = 4;
            str2 = s;
            file = A3;
            i7 = tL_fileLocationToBeDeprecated.dc_id + (tL_fileLocationToBeDeprecated.local_id << 16);
            j3 = j8;
            hf4Var = new hf4(tt5Var, obj2, str, j);
            i6 = 0;
        } else {
            obj2 = obj;
            i4 = Q;
            i5 = 4;
            str2 = s;
            file = A3;
            if (document != null) {
                hf4Var2 = new hf4(obj2, document);
                if (bb7.S4(document)) {
                    i9 = i3;
                    j4 = 0;
                    i8 = 0;
                } else {
                    boolean M4 = bb7.M4(document);
                    j4 = document.id;
                    i8 = document.dc_id;
                    if (M4) {
                        i9 = 2;
                    }
                }
                if (!bb7.j4(document)) {
                    i7 = i8;
                    j3 = j4;
                    i6 = i9;
                    hf4Var = hf4Var2;
                }
            } else {
                if (n8dVar != null) {
                    hf4Var2 = new hf4(this.currentAccount, n8dVar);
                    if (n8dVar.b != null) {
                        i6 = 4;
                        hf4Var = hf4Var2;
                    } else if (n8dVar.e.equals("audio/ogg")) {
                        hf4Var = hf4Var2;
                        i6 = i3;
                    } else {
                        if (n8dVar.e.startsWith("video/")) {
                            hf4Var = hf4Var2;
                            j3 = 0;
                            i6 = 2;
                        } else if (!bb7.t3(n8dVar) && n8dVar.e.startsWith("image/")) {
                            hf4Var = hf4Var2;
                            j3 = 0;
                            i6 = 0;
                        }
                        i7 = 0;
                    }
                } else {
                    hf4Var = hf4Var3;
                    i6 = 4;
                }
                j3 = 0;
                i7 = 0;
            }
            hf4Var = hf4Var2;
            i6 = i9;
            j3 = 0;
            i7 = 0;
        }
        int j9 = Utilities.j(hf4Var.U - 1, i5, 0);
        boolean z5 = obj2 instanceof TL_stories.StoryItem;
        zf4 zf4Var = (hf4Var.b0 > 20971520 || z5) ? this.c[j9] : this.b[j9];
        if (i2 != 0 && i2 != 10 && !z5) {
            if (i2 == 2) {
                hf4Var.n0 = i3;
                hf4Var.o0 = false;
            }
            str3 = str2;
            A = file;
            j5 = j3;
        } else if (j3 != 0) {
            String g = this.d.g(i7, i6, j3, true);
            int i10 = i7;
            j5 = j3;
            if (g != null) {
                File file4 = new File(g);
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
                            if ((i6 == 0 || i6 == 2) && !o21.b && (F = F(obj2)) != null) {
                                long j10 = F.a;
                                if (!getMessagesController().E2(j10) && !si3.B(j10)) {
                                    if (obj2 instanceof bb7) {
                                        bb7 bb7Var4 = (bb7) obj2;
                                        if (!bb7Var4.i4()) {
                                            file3 = A;
                                            if (!bb7.T4(bb7Var4.k) && !bb7Var4.O2() && !bb7Var4.k.noforwards) {
                                                bb7Var = bb7Var4;
                                                if (r9f.d(j10 < 0 ? 1 : bf2.V(getMessagesController().M0(Long.valueOf(-j10))) ? 4 : 2, F, bb7Var, this.currentAccount)) {
                                                    A = i6 == 0 ? A(100) : A(101);
                                                    if (A == null) {
                                                        A = file3;
                                                        z3 = false;
                                                    }
                                                    z3 = true;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(C(document)) && (obj2 instanceof bb7)) {
                                                bb7Var2 = (bb7) obj2;
                                                if (bb7Var2.W2() && !bb7Var2.i4() && !bb7.T4(bb7Var2.k)) {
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
                                                        hf4Var.c1 = new uy(j5, i10, i6);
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
                                            bb7Var = null;
                                            if (r9f.d(j10 < 0 ? 1 : bf2.V(getMessagesController().M0(Long.valueOf(-j10))) ? 4 : 2, F, bb7Var, this.currentAccount)) {
                                            }
                                        }
                                        if (!TextUtils.isEmpty(C(document))) {
                                            bb7Var2 = (bb7) obj2;
                                            if (bb7Var2.W2()) {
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
        hf4Var.T0 = A;
        hf4Var.U0 = file;
        hf4Var.R = i12;
        String str5 = str2;
        hf4Var.r = str5;
        hf4Var.s = str3;
        hf4Var.e1 = zf4Var;
        if (i2 == 10) {
            hf4Var.o(true);
            z4 = true;
        } else {
            z4 = true;
        }
        Object obj3 = obj2;
        byte b = 0;
        hf4Var.g0 = new vf4(this, obj3, document, str5, i6);
        concurrentHashMap.put(str5, hf4Var);
        int i13 = i4;
        hf4Var.W0 = i13;
        if4 if4Var2 = if4Var == null ? (if4) ih4.I.get(Long.valueOf(j5)) : if4Var;
        if (if4Var2 != null) {
            hf4Var.b = if4Var2;
            hf4Var.d = j2;
            hf4Var.c = z;
            Utilities.d.b(new ye4(hf4Var, if4Var2, b));
        }
        zf4Var.a(hf4Var);
        zf4Var.b((!hf4Var.j || i13 < 1048576) ? false : z4);
        if (o21.a) {
            StringBuilder p = dt8.p("create load operation fileName=", str5, " documentName=");
            p.append(C(document));
            p.append(" size=");
            p.append(bm.j0(hf4Var.b0, false, false));
            p.append(" position in queue ");
            p.append(((ArrayList) hf4Var.e1.d).indexOf(hf4Var));
            p.append(" account=");
            zu2.v(p, this.currentAccount, " cacheType=", i2, " priority=");
            p.append(hf4Var.W0);
            p.append(" stream=");
            p.append(if4Var2);
            cg4.b(p.toString());
        }
        return hf4Var;
    }

    public final void b(String str, boolean z) {
        if (str == null) {
            return;
        }
        K.b(new qg7((Object) this, z, (Object) str, (byte) 18));
    }

    public final void b0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            bm.f3(new rf4(this, document, z, (byte) 1));
        } else {
            c0(document, z);
        }
    }

    public final void c() {
        for (String str : this.x.keySet()) {
            wf4 wf4Var = (wf4) this.x.get(str);
            of4 of4Var = wf4Var != null ? wf4Var.a : null;
            if (of4Var != null) {
                K.a(of4Var);
            }
            K.b(new nf4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z) {
        String s = s(null, document);
        StringBuilder r = jo4.r(s);
        r.append(z ? "p" : "");
        if (this.E.remove(r.toString()) != null) {
            getNotificationCenter().k(sv7.j1, s);
        }
    }

    public final void d(TLRPC.Document document) {
        g(document);
    }

    public final void d0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            bm.f3(new rf4(this, document, z, (byte) 0));
        } else {
            f0(document, z);
        }
    }

    public final void e(TLRPC.Document document, l7a l7aVar, n8d n8dVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation == null && document == null && n8dVar == null && l7aVar == null && TextUtils.isEmpty(str2)) {
            return;
        }
        of4 of4Var = null;
        if (fileLocation != null) {
            str2 = s(str, fileLocation);
        } else if (document != null) {
            str2 = s(null, document);
        } else if (l7aVar != null) {
            str2 = s(null, l7aVar);
        } else if (n8dVar != null) {
            str2 = s(null, n8dVar);
        }
        wf4 wf4Var = (wf4) this.x.remove(str2);
        byte b = 1;
        if (wf4Var != null) {
            of4Var = wf4Var.a;
            z = true;
        } else {
            z = false;
        }
        if (of4Var != null) {
            K.a(of4Var);
        }
        K.b(new nf4(this, str2, b));
        if (!z || document == null) {
            return;
        }
        bm.f3(new qf4(this, b));
    }

    public final void e0(TLRPC.Document document, boolean z) {
        if (document != null) {
            String s = s(null, document);
            StringBuilder r = jo4.r(s);
            r.append(z ? "" : "p");
            String sb = r.toString();
            HashMap hashMap = this.E;
            if (hashMap.containsKey(sb)) {
                StringBuilder r2 = jo4.r(s);
                r2.append(z ? "p" : "");
                hashMap.put(r2.toString(), Boolean.TRUE);
                getNotificationCenter().k(sv7.j1, s);
            }
        }
    }

    public final void f(TLRPC.PhotoSize photoSize) {
        e(null, null, null, photoSize.location, null, null);
    }

    public final void f0(TLRPC.Document document, boolean z) {
        String s = s(null, document);
        StringBuilder r = jo4.r(s);
        r.append(z ? "p" : "");
        this.E.put(r.toString(), Boolean.TRUE);
        getNotificationCenter().k(sv7.j1, s);
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        jg4 jg4Var = this.d;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            int i = document.key == null ? bb7.S4(document) ? 1 : bb7.M4(document) ? 2 : 3 : 4;
            long j = document.id;
            int i2 = document.dc_id;
            jg4Var.getClass();
            jg4Var.i(new gg4(jg4Var, j, i2, i, str, 1));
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
            jg4Var.getClass();
            jg4Var.i(new gg4(jg4Var, j2, i3, r9, str, 1));
        }
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(final zmc zmcVar, final String str) {
        final a34 a34Var = new a34(this, r0, (byte) 17);
        ov7[] ov7VarArr = {new ov7() { // from class: lf4
            @Override // ov7
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = sv7.W1;
                String str2 = str;
                zmc zmcVar2 = zmcVar;
                a34 a34Var2 = a34Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        zmcVar2.a((TLRPC.InputFile) objArr[1]);
                        a34Var2.run();
                        return;
                    }
                    return;
                }
                if (i == sv7.X1 && objArr[0] == str2) {
                    zmcVar2.a(null);
                    a34Var2.run();
                }
            }
        }};
        getNotificationCenter().a(ov7VarArr[0], sv7.W1);
        getNotificationCenter().a(ov7VarArr[0], sv7.X1);
        j0(false, 67108864, str, false);
    }

    public final void i(int i, TLRPC.Document document, l7a l7aVar, n8d n8dVar, TLRPC.FileLocation fileLocation, String str) {
        if (fileLocation == null && document == null && n8dVar == null && l7aVar == null) {
            return;
        }
        K.b(new sf4((Object) this, (Object) (fileLocation != null ? s(str, fileLocation) : document != null ? s(null, document) : l7aVar != null ? s(null, l7aVar) : n8dVar != null ? s(null, n8dVar) : null), i, (byte) 0));
    }

    public final void i0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        K.b(new Runnable() { // from class: tf4
            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                xf4 xf4Var = xf4.this;
                HashMap hashMap = xf4Var.y;
                ConcurrentHashMap concurrentHashMap = xf4Var.h;
                ConcurrentHashMap concurrentHashMap2 = xf4Var.n;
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
                oh4 oh4Var = new oh4(xf4Var.currentAccount, i, j2, str3, z4);
                ct5 ct5Var = xf4Var.F;
                if (ct5Var != null && j3 != 0) {
                    ct5Var.a(oh4Var, str3, 0L, j3, z4);
                    oh4Var = oh4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, oh4Var);
                } else {
                    concurrentHashMap.put(str3, oh4Var);
                }
                if (z3) {
                    oh4Var.E = true;
                }
                boolean z5 = z2;
                oh4Var.o = new uf4(xf4Var, z4, str3, z5);
                if (z5) {
                    int i2 = xf4Var.s;
                    if (i2 >= 1) {
                        xf4Var.f.add(oh4Var);
                        return;
                    } else {
                        xf4Var.s = i2 + 1;
                        oh4Var.c();
                        return;
                    }
                }
                int i3 = xf4Var.r;
                if (i3 >= 1) {
                    xf4Var.e.add(oh4Var);
                } else {
                    xf4Var.r = i3 + 1;
                    oh4Var.c();
                }
            }
        });
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().I);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((bb7) arrayList2.get(i)).K(true);
            if (((bb7) arrayList2.get(i)).z0) {
                arrayList.add((bb7) arrayList2.get(i));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        bm.f3(new a34(this, arrayList, (byte) 19));
    }

    public final void j0(boolean z, int i, String str, boolean z2) {
        i0(str, z, z2, 0L, i, false);
    }

    public final boolean l(String str) {
        hf4 hf4Var;
        if (str == null || (hf4Var = (hf4) this.w.get(str)) == null || !hf4Var.l) {
            return false;
        }
        hf4Var.l = false;
        return true;
    }

    public final void m(ArrayList arrayList) {
        jg4 jg4Var = this.d;
        jg4Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[1];
        kp1 kp1Var = new kp1(jg4Var, arrayList2, jArr, countDownLatch, (byte) 17);
        jg4Var.d();
        tr3 tr3Var = jg4Var.a;
        Handler handler = tr3Var.a;
        if (handler != null) {
            handler.postAtFrontOfQueue(kp1Var);
        } else {
            synchronized (tr3Var.b) {
                ArrayList arrayList3 = tr3Var.c;
                if (arrayList3 != null) {
                    arrayList3.add(new sr3(1, 0L, kp1Var));
                } else {
                    tr3Var.a.postAtFrontOfQueue(kp1Var);
                }
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            cg4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("checkMediaExistance size=");
        sb.append(arrayList.size());
        sb.append(" time=");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" thread_time=");
        dt8.r(jArr[0], sb);
        boolean z = o21.a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            cg4.g(new Exception("warning, not allowed in main thread"), true);
        }
    }

    public final void o(String str, boolean z, long j, long j2, Float f) {
        K.b(new kf4(this, z, str, j, j2, f));
    }

    public final float u(String str, float f) {
        hf4 hf4Var;
        if (!TextUtils.isEmpty(str) && (hf4Var = (hf4) this.w.get(str)) != null) {
            ArrayList arrayList = hf4Var.N;
            if (hf4Var.b0 != 0 && arrayList != null) {
                return (hf4Var.f((int) (r5 * f), r5, arrayList) / hf4Var.b0) + f;
            }
        }
        return 0.0f;
    }

    public final void z(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().H);
        for (int i = 0; i < arrayList.size(); i++) {
            ((bb7) arrayList.get(i)).Q = true;
        }
    }
}
