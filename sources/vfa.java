// default package

import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.SparseArray;
import android.webkit.MimeTypeMap;
import j$.util.Map;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vfa extends ph0 implements uv7 {
    public static final is3 M = new is3("mediaSendQueue");
    public static final ThreadPoolExecutor N;
    public static volatile vfa[] O;
    public final xo6 H;
    public final HashMap I;
    public final HashMap J;
    public final qq K;
    public final HashMap L;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final xo6 f;
    public final xo6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final xo6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        N = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        O = new vfa[4];
    }

    public vfa(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new xo6();
        this.h = new xo6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new xo6();
        this.y = new HashMap();
        this.H = new xo6();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new qq(new p77((Object) this, (byte) 24));
        this.L = new HashMap();
        nm.h3(new i7a(this, (byte) 10));
    }

    public static void A0(TLRPC.Message message, SerializedData serializedData) {
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia == null) {
            new TLRPC.TL_messageMediaEmpty().serializeToStream(serializedData);
        } else {
            messageMedia.serializeToStream(serializedData);
        }
        String str = message.message;
        if (str == null) {
            str = "";
        }
        serializedData.writeString(str);
        String str2 = message.attachPath;
        serializedData.writeString(str2 != null ? str2 : "");
        int size = message.entities.size();
        serializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            message.entities.get(i).serializeToStream(serializedData);
        }
    }

    public static vfa B(int i) {
        vfa vfaVar;
        vfa vfaVar2 = O[i];
        if (vfaVar2 != null) {
            return vfaVar2;
        }
        synchronized (vfa.class) {
            vfaVar = O[i];
            if (vfaVar == null) {
                vfa[] vfaVarArr = O;
                vfa vfaVar3 = new vfa(i);
                vfaVarArr[i] = vfaVar3;
                vfaVar = vfaVar3;
            }
        }
        return vfaVar;
    }

    public static String C(j5 j5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF W1 = od2.W1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                og4.I(j5Var.a);
                File M2 = og4.M(photoSize, null, z2, true);
                FileInputStream fileInputStream = new FileInputStream(M2);
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                float max = Math.max(options.outWidth / W1.x, options.outHeight / W1.y);
                if (max < 1.0f) {
                    max = 1.0f;
                }
                options.inJustDecodeBounds = false;
                options.inSampleSize = (int) max;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                FileInputStream fileInputStream2 = new FileInputStream(M2);
                bitmapArr[0] = BitmapFactory.decodeStream(fileInputStream2, null, options);
                fileInputStream2.close();
            } catch (Throwable unused) {
            }
        }
        return String.format(Locale.US, z ? "%d_%d@%d_%d_b" : "%d_%d@%d_%d", Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (W1.x / nm.p)), Integer.valueOf((int) (W1.y / nm.p)));
    }

    public static long D() {
        long j = 0;
        while (j == 0) {
            j = Utilities.b.nextLong();
        }
        return j;
    }

    public static TLRPC.PhotoSize F(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
            if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoPathSize) && !(photoSize instanceof TLRPC.TL_photoSizeEmpty) && photoSize.location != null) {
                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                    return photoSize;
                }
                TLRPC.TL_photoSize_layer127 tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
                tL_photoSize_layer127.type = photoSize.type;
                tL_photoSize_layer127.w = photoSize.w;
                tL_photoSize_layer127.h = photoSize.h;
                tL_photoSize_layer127.size = photoSize.size;
                byte[] bArr = photoSize.bytes;
                tL_photoSize_layer127.bytes = bArr;
                if (bArr == null) {
                    tL_photoSize_layer127.bytes = new byte[0];
                }
                TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                tL_photoSize_layer127.location = tL_fileLocation_layer82;
                TLRPC.FileLocation fileLocation = photoSize.location;
                tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                tL_fileLocation_layer82.local_id = fileLocation.local_id;
                tL_fileLocation_layer82.secret = fileLocation.secret;
                return tL_photoSize_layer127;
            }
        }
        return null;
    }

    public static CharSequence G(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        CharSequence q1 = nm.q1(charSequence);
        if (q1.length() == 0) {
            return q1;
        }
        while (charSequence.length() > 0 && charSequence.charAt(0) == '\n') {
            charSequence = charSequence.subSequence(1, charSequence.length());
        }
        while (charSequence.length() > 0 && charSequence.charAt(charSequence.length() - 1) == '\n') {
            charSequence = charSequence.subSequence(0, charSequence.length() - 1);
        }
        return charSequence;
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x01d5, code lost:
    
        if (w0(r9.a, null) != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01eb, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01df, code lost:
    
        if (android.text.TextUtils.isEmpty(r9.d) != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0662, code lost:
    
        if (r8 == (r51 - 1)) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0a95, code lost:
    
        if (r1 == (r60 - 1)) goto L462;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0a57, code lost:
    
        if (r86.size() == r15) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x07bb, code lost:
    
        if (r3 == null) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0183, code lost:
    
        if (r4 != false) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x046a A[Catch: Exception -> 0x04a2, TryCatch #20 {Exception -> 0x04a2, blocks: (B:205:0x0457, B:191:0x0460, B:193:0x046a, B:195:0x0481, B:198:0x048b, B:200:0x0491, B:201:0x049e, B:203:0x0474), top: B:204:0x0457 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0481 A[Catch: Exception -> 0x04a2, TryCatch #20 {Exception -> 0x04a2, blocks: (B:205:0x0457, B:191:0x0460, B:193:0x046a, B:195:0x0481, B:198:0x048b, B:200:0x0491, B:201:0x049e, B:203:0x0474), top: B:204:0x0457 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0474 A[Catch: Exception -> 0x04a2, TryCatch #20 {Exception -> 0x04a2, blocks: (B:205:0x0457, B:191:0x0460, B:193:0x046a, B:195:0x0481, B:198:0x048b, B:200:0x0491, B:201:0x049e, B:203:0x0474), top: B:204:0x0457 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x07b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0b63  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0cd1  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0e2a  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0e32  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0e45  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0ecc  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0edd  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0ef4  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0f3d  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0f52  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x1065  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x1072  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x1081  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x108c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:663:0x1096  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x10a4  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x10a7  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x10e1  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x10f4  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x10fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:689:0x112a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:699:0x1167 A[LOOP:5: B:697:0x115f->B:699:0x1167, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0fa5  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0f43  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x0ea9  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0e2f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x0fba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:803:0x11de  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x11fb  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x0b65  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0286  */
    /* JADX WARN: Type inference failed for: r0v154 */
    /* JADX WARN: Type inference failed for: r0v155, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v167 */
    /* JADX WARN: Type inference failed for: r3v116 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v95, types: [org.telegram.tgnet.TLRPC$TL_photo] */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v70, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v71 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void J(ArrayList arrayList, final long j, boolean z, boolean z2, boolean z3, final j5 j5Var, long j2, final xa7 xa7Var, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final xa7 xa7Var2, final xa7 xa7Var3, final boolean z4, final int i, final int i2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final fda fdaVar, final long j3, final boolean z5, final long j4, final long j5, final hd7 hd7Var, final wq8 wq8Var, boolean z6, mk4 mk4Var, final boolean z7) {
        String str;
        String str2;
        ?? r5;
        String str3;
        String str4;
        HashMap hashMap;
        byte b;
        boolean z8;
        int i3;
        long j6;
        long j7;
        yu6 yu6Var;
        int i4;
        ArrayList arrayList2;
        HashMap hashMap2;
        int i5;
        String str5;
        String str6;
        String str7;
        HashMap hashMap3;
        long j8;
        boolean z9;
        String str8;
        int i6;
        daf dafVar;
        int i7;
        String str9;
        String str10;
        ArrayList arrayList3;
        long j9;
        boolean z10;
        j5 j5Var2;
        String str11;
        String str12;
        String str13;
        File file;
        String str14;
        Object obj;
        String str15;
        Object obj2;
        daf dafVar2;
        long j10;
        String str16;
        boolean z11;
        TLRPC.TL_document tL_document;
        String str17;
        String str18;
        ufa ufaVar;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        String str19;
        int i8;
        String str20;
        String str21;
        final daf dafVar3;
        String str22;
        Bitmap bitmap;
        int i9;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize m;
        final HashMap hashMap4;
        int i10;
        long j11;
        ArrayList arrayList4;
        int i11;
        int size;
        int i12;
        Object obj9;
        Object obj10;
        String str23;
        Bitmap decodeFile;
        ufa ufaVar2;
        int i13;
        int i14;
        TLRPC.PhotoSize photoSize2;
        String str24;
        TLRPC.TL_document tL_document2;
        daf dafVar4;
        daf dafVar5;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo;
        int i15;
        int i16;
        TLRPC.FileLocation fileLocation;
        Bitmap decodeFile2;
        yu6 yu6Var2;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        boolean z12;
        String str34;
        String str35;
        String str36;
        Object obj11;
        Object obj12;
        Object obj13;
        String str37;
        int i17;
        String str38;
        Object obj14;
        String str39;
        TLRPC.TL_photo tL_photo;
        String str40;
        final TLRPC.TL_photo tL_photo2;
        int i18;
        String str41;
        Object[] h0;
        Object obj15;
        String str42;
        ArrayList arrayList5;
        int i19;
        int i20;
        long j12;
        TLRPC.TL_photo tL_photo3;
        ArrayList arrayList6;
        Uri uri;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        Uri uri2;
        Uri uri3;
        boolean z13;
        int i21;
        File file2;
        TLRPC.TL_document tL_document3;
        String str43;
        File file3;
        TLRPC.TL_document tL_document4;
        File file4;
        int i22;
        Bitmap H;
        String str44;
        String str45;
        int i23;
        String str46;
        boolean z14;
        boolean z15;
        String str47;
        String str48;
        ufa ufaVar3;
        boolean z16;
        TLRPC.TL_photo tL_photo4;
        String str49;
        int i24;
        Object[] h02;
        String str50;
        ?? r3;
        Object[] h03;
        Object obj16;
        Uri uri4;
        Uri uri5;
        Bitmap decodeFile3;
        ArrayList arrayList7 = arrayList;
        j5 j5Var3 = j5Var;
        long currentTimeMillis = System.currentTimeMillis();
        int size2 = arrayList7.size();
        int i25 = 0;
        while (true) {
            str = ".jpeg";
            str2 = "-2147483648_";
            r5 = 1;
            if (i25 >= size2) {
                break;
            }
            ufa ufaVar4 = (ufa) arrayList7.get(i25);
            if (ufaVar4.c != null && ufaVar4.p && ufaVar4.q) {
                File file5 = new File(ufaVar4.c);
                File file6 = new File(og4.B(4), "-2147483648_" + fna.p() + ".jpeg");
                long j13 = ufaVar4.z;
                try {
                    if (TextUtils.isEmpty(ufaVar4.b)) {
                        m(0L, j13, file5, file6);
                        ufaVar4.c = file6.getAbsolutePath();
                        Pair N0 = nm.N0(file6);
                        if (((Integer) N0.first).intValue() != 0 && (decodeFile3 = BitmapFactory.decodeFile(file6.getAbsolutePath())) != null) {
                            int intValue = ((Integer) N0.second).intValue();
                            Matrix matrix = new Matrix();
                            matrix.postScale(intValue == 1 ? -1.0f : 1.0f, intValue == 2 ? -1.0f : 1.0f, decodeFile3.getWidth() / 2.0f, decodeFile3.getHeight() / 2.0f);
                            matrix.postRotate(((Integer) N0.first).intValue());
                            Bitmap createBitmap = Bitmap.createBitmap(decodeFile3, 0, 0, decodeFile3.getWidth(), decodeFile3.getHeight(), matrix, true);
                            File file7 = new File(og4.B(4), "-2147483648_" + fna.p() + ".jpeg");
                            createBitmap.compress(Bitmap.CompressFormat.JPEG, 97, new FileOutputStream(file7));
                            ufaVar4.c = file7.getAbsolutePath();
                            file6.delete();
                        }
                    } else {
                        ufaVar4.c = ufaVar4.b;
                    }
                    ufaVar4.k = null;
                    ufaVar4.o = false;
                    ufaVar4.p = false;
                } catch (Exception e) {
                    tg4.f(e);
                }
            }
            i25++;
        }
        boolean B = fj3.B(j);
        String str51 = ".gif";
        String str52 = "_";
        if (z || !z2) {
            str3 = ".gif";
            str4 = "_";
            hashMap = null;
        } else {
            HashMap hashMap5 = new HashMap();
            int i26 = 0;
            while (i26 < size2) {
                ufa ufaVar5 = (ufa) arrayList7.get(i26);
                if (ufaVar5.l == null && !ufaVar5.o && ufaVar5.k == null) {
                    uu6 uu6Var = ufaVar5.y;
                    if (uu6Var != null && ufaVar5.x) {
                        uu6Var.l();
                        String str53 = ufaVar5.y.h;
                        if (str53 != null) {
                            ufaVar5.c = str53;
                        }
                    }
                    String str54 = ufaVar5.c;
                    if (str54 != null || (uri5 = ufaVar5.a) == null) {
                        str46 = str54;
                    } else {
                        str54 = nm.V0(uri5);
                        str46 = ufaVar5.a.toString();
                    }
                    if (str54 == null || ufaVar5.h > 0) {
                        z14 = B;
                        z15 = false;
                    } else {
                        if (str54.endsWith(str51)) {
                            z15 = false;
                            z14 = B;
                        } else {
                            z15 = str54.endsWith(".webp");
                            z14 = B;
                        }
                        if (arrayList7.size() > r5 || ((z15 && !w0(null, str54)) || !TextUtils.isEmpty(ufaVar5.d))) {
                            ufaVar5.s = r5;
                            str47 = null;
                            if (str54 != null) {
                                File file8 = new File(str54);
                                StringBuilder s = rh4.s(str46);
                                s.append(file8.length());
                                s.append(str52);
                                s.append(file8.lastModified());
                                str48 = s.toString();
                            } else {
                                str48 = str47;
                            }
                            if (z14 && ufaVar5.h == 0 && !z3) {
                                boolean z17 = ufaVar5.x;
                                int i27 = z17 ? !z14 ? 6 : 7 : !z14 ? 0 : 3;
                                if (ufaVar5.q) {
                                    i24 = z17 ? 6 : 0;
                                } else {
                                    if (ufaVar5.p) {
                                        if (z17) {
                                            i24 = 8;
                                        } else {
                                            i27 = 2;
                                        }
                                    }
                                    h02 = xl7.b0(j5Var3.a).h0(i27, str48);
                                    if (h02 != null) {
                                        Object obj17 = h02[0];
                                        if (obj17 instanceof TLRPC.TL_photo) {
                                            TLRPC.TL_photo tL_photo5 = (TLRPC.TL_photo) obj17;
                                            str50 = (String) h02[1];
                                            r3 = tL_photo5;
                                            if (r3 == 0 && ufaVar5.a != null && (h03 = xl7.b0(j5Var3.a).h0(i27, nm.V0(ufaVar5.a))) != null) {
                                                obj16 = h03[0];
                                                if (obj16 instanceof TLRPC.TL_photo) {
                                                    r3 = (TLRPC.TL_photo) obj16;
                                                    str50 = (String) h03[1];
                                                }
                                            }
                                            tL_photo4 = r3;
                                            str49 = str50;
                                            str44 = str51;
                                            z16 = z14;
                                            str45 = str52;
                                            i23 = i26;
                                            ufaVar3 = ufaVar5;
                                            v(j5Var3, z16, tL_photo4, ufaVar5.c, ufaVar5.a, 0L, ufaVar5.x);
                                        }
                                    }
                                    String str55 = str47;
                                    str50 = str55;
                                    r3 = str55;
                                    if (r3 == 0) {
                                        obj16 = h03[0];
                                        if (obj16 instanceof TLRPC.TL_photo) {
                                        }
                                    }
                                    tL_photo4 = r3;
                                    str49 = str50;
                                    str44 = str51;
                                    z16 = z14;
                                    str45 = str52;
                                    i23 = i26;
                                    ufaVar3 = ufaVar5;
                                    v(j5Var3, z16, tL_photo4, ufaVar5.c, ufaVar5.a, 0L, ufaVar5.x);
                                }
                                i27 = i24;
                                h02 = xl7.b0(j5Var3.a).h0(i27, str48);
                                if (h02 != null) {
                                }
                                String str552 = str47;
                                str50 = str552;
                                r3 = str552;
                                if (r3 == 0) {
                                }
                                tL_photo4 = r3;
                                str49 = str50;
                                str44 = str51;
                                z16 = z14;
                                str45 = str52;
                                i23 = i26;
                                ufaVar3 = ufaVar5;
                                v(j5Var3, z16, tL_photo4, ufaVar5.c, ufaVar5.a, 0L, ufaVar5.x);
                            } else {
                                str44 = str51;
                                str45 = str52;
                                ufaVar3 = ufaVar5;
                                z16 = z14;
                                i23 = i26;
                                tL_photo4 = null;
                                str49 = null;
                            }
                            boolean z18 = z16;
                            sfa sfaVar = new sfa();
                            hashMap5.put(ufaVar3, sfaVar);
                            if (tL_photo4 != null) {
                                sfaVar.b = str49;
                                sfaVar.a = tL_photo4;
                                j5Var3 = j5Var;
                                B = z18;
                            } else {
                                sfaVar.c = new CountDownLatch(1);
                                ThreadPoolExecutor threadPoolExecutor = N;
                                ki7 ki7Var = new ki7((Object) sfaVar, (Object) j5Var, (Object) ufaVar3, z18, (byte) 14);
                                j5Var3 = j5Var;
                                B = z18;
                                threadPoolExecutor.execute(ki7Var);
                            }
                            i26 = i23 + 1;
                            str51 = str44;
                            str52 = str45;
                            r5 = 1;
                        }
                        str44 = str51;
                        str45 = str52;
                        B = z14;
                    }
                    if (!xt5.Z(ufaVar5.a, ufaVar5.c)) {
                        if (str54 == null && (uri4 = ufaVar5.a) != null && (MediaController.F(uri4) || (z15 = MediaController.L(ufaVar5.a)))) {
                            boolean z19 = true;
                            if (arrayList7.size() > 1) {
                                str47 = null;
                            } else if (z15) {
                                str47 = null;
                            } else {
                                str47 = null;
                            }
                            ufaVar5.s = z19;
                            if (str54 != null) {
                            }
                            if (z14) {
                            }
                            str44 = str51;
                            str45 = str52;
                            ufaVar3 = ufaVar5;
                            z16 = z14;
                            i23 = i26;
                            tL_photo4 = null;
                            str49 = null;
                            boolean z182 = z16;
                            sfa sfaVar2 = new sfa();
                            hashMap5.put(ufaVar3, sfaVar2);
                            if (tL_photo4 != null) {
                            }
                            i26 = i23 + 1;
                            str51 = str44;
                            str52 = str45;
                            r5 = 1;
                        }
                        str47 = null;
                        if (str54 != null) {
                        }
                        if (z14) {
                        }
                        str44 = str51;
                        str45 = str52;
                        ufaVar3 = ufaVar5;
                        z16 = z14;
                        i23 = i26;
                        tL_photo4 = null;
                        str49 = null;
                        boolean z1822 = z16;
                        sfa sfaVar22 = new sfa();
                        hashMap5.put(ufaVar3, sfaVar22);
                        if (tL_photo4 != null) {
                        }
                        i26 = i23 + 1;
                        str51 = str44;
                        str52 = str45;
                        r5 = 1;
                    }
                    str44 = str51;
                    str45 = str52;
                    B = z14;
                } else {
                    str44 = str51;
                    str45 = str52;
                }
                i23 = i26;
                i26 = i23 + 1;
                str51 = str44;
                str52 = str45;
                r5 = 1;
            }
            str3 = str51;
            str4 = str52;
            hashMap = hashMap5;
        }
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        String str56 = ".webp";
        int i28 = 0;
        int i29 = 0;
        ArrayList arrayList8 = null;
        ArrayList arrayList9 = null;
        ArrayList arrayList10 = null;
        ArrayList arrayList11 = null;
        ArrayList arrayList12 = null;
        String str57 = null;
        while (true) {
            b = 20;
            if (i29 >= size2) {
                break;
            }
            final ufa ufaVar6 = (ufa) arrayList7.get(i29);
            boolean z20 = i28 == 0;
            if (j2 != j14) {
                j6 = j2;
                j7 = j6;
            } else if (z2 && size2 > 1 && i28 % 10 == 0) {
                j7 = Utilities.b.nextLong();
                j6 = j7;
            } else {
                i3 = i28;
                j6 = j16;
                j7 = j15;
                yu6Var = ufaVar6.l;
                i4 = i29;
                arrayList2 = arrayList8;
                ArrayList arrayList13 = arrayList9;
                hashMap2 = hashMap;
                i5 = size2;
                ArrayList arrayList14 = arrayList10;
                if (yu6Var == null && ufaVar6.k == null) {
                    ArrayList arrayList15 = arrayList11;
                    String str58 = str;
                    if (yu6Var.H) {
                        HashMap hashMap6 = new HashMap();
                        TLRPC.Document document = ufaVar6.l.J;
                        if (document instanceof TLRPC.TL_document) {
                            tL_document3 = (TLRPC.TL_document) document;
                            og4.I(j5Var3.a);
                            file2 = og4.N(tL_document3, true);
                        } else {
                            file2 = new File(og4.B(4), Utilities.a(ufaVar6.l.C) + "." + xt5.x(ufaVar6.l.C, "jpg"));
                            tL_document3 = null;
                        }
                        if (tL_document3 == null) {
                            TLRPC.TL_document tL_document5 = new TLRPC.TL_document();
                            str43 = str2;
                            tL_document5.id = 0L;
                            tL_document5.file_reference = new byte[0];
                            tL_document5.date = ConnectionsManager.getInstance(j5Var3.a).getCurrentTime();
                            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                            tL_documentAttributeFilename.file_name = "animation.gif";
                            tL_document5.attributes.add(tL_documentAttributeFilename);
                            tL_document5.size = ufaVar6.l.G;
                            tL_document5.dc_id = 0;
                            if (z || !file2.toString().endsWith("mp4")) {
                                tL_document5.mime_type = "image/gif";
                            } else {
                                tL_document5.mime_type = "video/mp4";
                                tL_document5.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                            }
                            if (file2.exists()) {
                                file3 = file2;
                            } else {
                                file3 = null;
                                file2 = null;
                            }
                            if (file2 == null) {
                                file4 = new File(og4.B(4), Utilities.a(ufaVar6.l.D) + "." + xt5.x(ufaVar6.l.D, "jpg"));
                                if (!file4.exists()) {
                                    file4 = null;
                                }
                            } else {
                                file4 = file2;
                            }
                            if (file4 != null) {
                                if (!B) {
                                    try {
                                        if (ufaVar6.h == 0) {
                                            i22 = yv7.q5;
                                            if (file4.getAbsolutePath().endsWith("mp4")) {
                                                String absolutePath = file4.getAbsolutePath();
                                                float f = i22;
                                                H = xt5.H(absolutePath, null, f, f, true);
                                            } else {
                                                H = q(1, file4.getAbsolutePath());
                                            }
                                            if (H != null) {
                                                float f2 = i22;
                                                TLRPC.PhotoSize V = xt5.V(H, f2, f2, i22 > 90 ? 80 : 55, B);
                                                if (V != null) {
                                                    tL_document5.thumbs.add(V);
                                                    tL_document5.flags |= 1;
                                                }
                                                H.recycle();
                                            }
                                        }
                                    } catch (Exception e2) {
                                        tg4.f(e2);
                                    }
                                }
                                i22 = 90;
                                if (file4.getAbsolutePath().endsWith("mp4")) {
                                }
                                if (H != null) {
                                }
                            }
                            if (tL_document5.thumbs.isEmpty()) {
                                TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                                yu6 yu6Var3 = ufaVar6.l;
                                tL_photoSize.w = yu6Var3.E;
                                tL_photoSize.h = yu6Var3.F;
                                tL_photoSize.size = 0;
                                tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
                                tL_photoSize.type = "x";
                                tL_document5.thumbs.add(tL_photoSize);
                                tL_document5.flags |= 1;
                            }
                            tL_document4 = tL_document5;
                        } else {
                            str43 = str2;
                            file3 = file2;
                            tL_document4 = tL_document3;
                        }
                        String str59 = ufaVar6.l.C;
                        if (file3 != null) {
                            str59 = file3.toString();
                        }
                        String str60 = str59;
                        String str61 = ufaVar6.l.C;
                        if (str61 != null) {
                            hashMap6.put("originalPath", str61);
                        }
                        str9 = str43;
                        str7 = str56;
                        i6 = i4;
                        hashMap3 = hashMap2;
                        str5 = str58;
                        j8 = 0;
                        z9 = B;
                        j5Var3 = j5Var;
                        nm.h3(new kea(xa7Var, tL_inputPollAnswer, j5Var, tL_document4, str60, hashMap6, ufaVar6, j, xa7Var2, xa7Var3, z4, i, i2, storyItem, pv1Var, fdaVar, z20, j3, z5, j4, j5, hd7Var, wq8Var));
                        i28 = i3;
                        arrayList8 = arrayList2;
                        arrayList9 = arrayList13;
                        arrayList10 = arrayList14;
                        arrayList11 = arrayList15;
                        i7 = i5;
                        str10 = str4;
                    } else {
                        str9 = str2;
                        str7 = str56;
                        hashMap3 = hashMap2;
                        str5 = str58;
                        j8 = 0;
                        z9 = B;
                        TLRPC.Photo photo = yu6Var.K;
                        TLRPC.TL_photo tL_photo6 = photo instanceof TLRPC.TL_photo ? (TLRPC.TL_photo) photo : null;
                        if (tL_photo6 == null) {
                            File file9 = new File(og4.B(4), Utilities.a(ufaVar6.l.C) + "." + xt5.x(ufaVar6.l.C, "jpg"));
                            if (!file9.exists() || file9.length() == 0) {
                                uri3 = null;
                            } else {
                                vfa B2 = B(j5Var3.a);
                                String file10 = file9.toString();
                                uri3 = null;
                                tL_photo6 = B2.z(file10, null, false);
                                if (tL_photo6 != null) {
                                    z13 = false;
                                    if (tL_photo6 == null) {
                                        File file11 = new File(og4.B(4), Utilities.a(ufaVar6.l.D) + "." + xt5.x(ufaVar6.l.D, "jpg"));
                                        if (file11.exists()) {
                                            tL_photo6 = B(j5Var3.a).z(file11.toString(), uri3, false);
                                        }
                                        if (tL_photo6 == null) {
                                            tL_photo6 = new TLRPC.TL_photo();
                                            tL_photo6.date = ConnectionsManager.getInstance(j5Var3.a).getCurrentTime();
                                            tL_photo6.file_reference = new byte[0];
                                            TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                                            yu6 yu6Var4 = ufaVar6.l;
                                            tL_photoSize2.w = yu6Var4.E;
                                            tL_photoSize2.h = yu6Var4.F;
                                            tL_photoSize2.size = 0;
                                            tL_photoSize2.location = new TLRPC.TL_fileLocationUnavailable();
                                            tL_photoSize2.type = "x";
                                            tL_photo6.sizes.add(tL_photoSize2);
                                        }
                                    }
                                }
                            }
                            z13 = true;
                            if (tL_photo6 == null) {
                            }
                        } else {
                            uri3 = null;
                            z13 = true;
                        }
                        final HashMap hashMap7 = new HashMap();
                        String str62 = ufaVar6.l.C;
                        if (str62 != null) {
                            hashMap7.put("originalPath", str62);
                        }
                        if (z2) {
                            int i30 = i3 + 1;
                            hashMap7.put("groupId", String.valueOf(j7));
                            if (z6) {
                                i21 = i4;
                            } else {
                                if (wq8Var == null && i30 == 10) {
                                    i21 = i4;
                                } else {
                                    i21 = i4;
                                }
                                hashMap7.put("final", "1");
                                i3 = i30;
                                j6 = 0;
                            }
                            i3 = i30;
                        } else {
                            i21 = i4;
                        }
                        final TLRPC.TL_photo tL_photo7 = tL_photo6;
                        int i31 = i21;
                        final boolean z21 = z13;
                        j5Var3 = j5Var;
                        nm.h3(new Runnable() { // from class: lea
                            @Override // java.lang.Runnable
                            public final void run() {
                                xa7 xa7Var4 = xa7.this;
                                TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                j5 j5Var4 = j5Var;
                                TLRPC.TL_photo tL_photo8 = tL_photo7;
                                boolean z22 = z21;
                                ufa ufaVar7 = ufaVar6;
                                HashMap hashMap8 = hashMap7;
                                if (xa7Var4 != null || tL_inputPollAnswer2 != null) {
                                    vfa.B(j5Var4.a).s(xa7Var4, tL_inputPollAnswer2, tL_photo8, null, null, z22 ? ufaVar7.l.C : null, null, hashMap8, false, ufaVar7.u, null);
                                    return;
                                }
                                tfa d = tfa.d(null, ufaVar7.d, null, tL_photo8, null, null, null, null, null, null, j, z22 ? ufaVar7.l.C : null, xa7Var2, xa7Var3, null, true, null, ufaVar7.i, null, hashMap8, z4, i, i2, ufaVar7.h, null, null, false, ufaVar7.u);
                                d.H = storyItem;
                                d.J = pv1Var;
                                d.K = fdaVar;
                                d.Q = j3;
                                d.L = z5;
                                d.S = j4;
                                d.T = j5;
                                d.V = hd7Var;
                                d.k = ufaVar7.B;
                                d.j = wq8Var;
                                vfa.B(j5Var4.a).q0(d);
                            }
                        });
                        i28 = i3;
                        arrayList8 = arrayList2;
                        str10 = str4;
                        arrayList9 = arrayList13;
                        arrayList10 = arrayList14;
                        arrayList11 = arrayList15;
                        i7 = i5;
                        i6 = i31;
                    }
                } else {
                    ArrayList arrayList16 = arrayList11;
                    str5 = str;
                    str6 = str2;
                    str7 = str56;
                    hashMap3 = hashMap2;
                    j8 = 0;
                    z9 = B;
                    if ((ufaVar6.o && ufaVar6.k == null) || (ufaVar6.p && ufaVar6.q)) {
                        String str63 = ufaVar6.c;
                        if (str63 != null || (uri2 = ufaVar6.a) == null) {
                            str25 = str63;
                            str26 = str25;
                        } else {
                            str26 = (Build.VERSION.SDK_INT < 30 || !"content".equals(uri2.getScheme())) ? nm.V0(ufaVar6.a) : null;
                            str25 = ufaVar6.a.toString();
                        }
                        if (mk4Var == null || ufaVar6.a == null || !mk4Var.K1().hasMimeType("image/png")) {
                            str27 = "";
                            str28 = str25;
                            str29 = str7;
                            str30 = str6;
                        } else {
                            try {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                InputStream openInputStream = a.b.getContentResolver().openInputStream(ufaVar6.a);
                                try {
                                    Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                                    StringBuilder sb = new StringBuilder();
                                    str30 = str6;
                                    try {
                                        sb.append(str30);
                                        sb.append(fna.p());
                                        str29 = str7;
                                        try {
                                            sb.append(str29);
                                            str27 = "";
                                            try {
                                                str28 = str25;
                                                try {
                                                    File file12 = new File(og4.B(4), sb.toString());
                                                    fileOutputStream = new FileOutputStream(file12);
                                                    try {
                                                        decodeStream.compress(Bitmap.CompressFormat.WEBP, 100, fileOutputStream);
                                                        fna.z();
                                                        ufaVar6.a = Uri.fromFile(file12);
                                                        if (openInputStream != null) {
                                                            try {
                                                                openInputStream.close();
                                                            } catch (Exception unused) {
                                                            }
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        inputStream = openInputStream;
                                                        try {
                                                            tg4.f(th);
                                                            if (inputStream != null) {
                                                                try {
                                                                    inputStream.close();
                                                                } catch (Exception unused2) {
                                                                }
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    inputStream = openInputStream;
                                                    fileOutputStream = null;
                                                    tg4.f(th);
                                                    if (inputStream != null) {
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str28 = str25;
                                                inputStream = openInputStream;
                                                fileOutputStream = null;
                                                tg4.f(th);
                                                if (inputStream != null) {
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            str27 = "";
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        str27 = "";
                                        str28 = str25;
                                        str29 = str7;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    str27 = "";
                                    str28 = str25;
                                    str29 = str7;
                                    str30 = str6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                str27 = "";
                                str28 = str25;
                                str29 = str7;
                                str30 = str6;
                                fileOutputStream = null;
                                inputStream = null;
                            }
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        if (!z) {
                            if (!xt5.Z(ufaVar6.a, ufaVar6.c)) {
                                if (ufaVar6.s || str26 == null) {
                                    str31 = str3;
                                } else {
                                    str31 = str3;
                                    if ((str26.endsWith(str31) || str26.endsWith(str29)) && ufaVar6.h <= 0) {
                                        str57 = str26.endsWith(str31) ? "gif" : "webp";
                                        str7 = str29;
                                        str32 = str26;
                                        str33 = str28;
                                        z12 = true;
                                        if (z12) {
                                            if (arrayList2 == null) {
                                                arrayList8 = new ArrayList();
                                                arrayList9 = new ArrayList();
                                                arrayList11 = new ArrayList();
                                                arrayList12 = new ArrayList();
                                                arrayList6 = new ArrayList();
                                            } else {
                                                arrayList8 = arrayList2;
                                                arrayList9 = arrayList13;
                                                arrayList6 = arrayList14;
                                                arrayList11 = arrayList16;
                                            }
                                            ArrayList arrayList17 = arrayList12;
                                            arrayList8.add(str32);
                                            arrayList9.add(str33);
                                            arrayList6.add(ufaVar6.a);
                                            arrayList11.add(ufaVar6.d);
                                            arrayList17.add(ufaVar6.i);
                                            arrayList10 = arrayList6;
                                            arrayList12 = arrayList17;
                                            str3 = str31;
                                            str9 = str30;
                                            i28 = i3;
                                            str10 = str4;
                                            i7 = i5;
                                            i6 = i4;
                                        } else {
                                            if (str32 != null) {
                                                File file13 = new File(str32);
                                                StringBuilder s2 = rh4.s(str33);
                                                s2.append(file13.length());
                                                str34 = str4;
                                                s2.append(str34);
                                                s2.append(file13.lastModified());
                                                str35 = s2.toString();
                                            } else {
                                                str34 = str4;
                                                str35 = null;
                                            }
                                            if (hashMap3 != null) {
                                                sfa sfaVar3 = (sfa) hashMap3.get(ufaVar6);
                                                TLRPC.TL_photo tL_photo8 = sfaVar3.a;
                                                String str64 = sfaVar3.b;
                                                if (tL_photo8 == null) {
                                                    try {
                                                        sfaVar3.c.await();
                                                    } catch (Exception e3) {
                                                        tg4.f(e3);
                                                    }
                                                    tL_photo3 = sfaVar3.a;
                                                    str40 = sfaVar3.b;
                                                } else {
                                                    str40 = str64;
                                                    tL_photo3 = tL_photo8;
                                                }
                                                str36 = str32;
                                                hashMap3 = hashMap3;
                                                obj11 = "1";
                                                obj12 = "final";
                                                obj13 = "groupId";
                                                str3 = str31;
                                                str37 = str34;
                                                str9 = str30;
                                                i17 = 1;
                                                tL_photo2 = tL_photo3;
                                                str38 = str35;
                                                obj14 = "originalPath";
                                            } else {
                                                if (z9 || ufaVar6.h != 0 || z3) {
                                                    str36 = str32;
                                                    hashMap3 = hashMap3;
                                                    obj11 = "1";
                                                    obj12 = "final";
                                                    obj13 = "groupId";
                                                    str3 = str31;
                                                    str37 = str34;
                                                    str9 = str30;
                                                    i17 = 1;
                                                    str38 = str35;
                                                    obj14 = "originalPath";
                                                    str39 = null;
                                                    tL_photo = null;
                                                } else {
                                                    int i32 = ufaVar6.x ? !z9 ? 6 : 7 : !z9 ? 0 : 3;
                                                    Object[] h04 = xl7.b0(j5Var3.a).h0(i32, str35);
                                                    String str65 = str35;
                                                    if (h04 != null) {
                                                        Object obj18 = h04[0];
                                                        hashMap3 = hashMap3;
                                                        if (obj18 instanceof TLRPC.TL_photo) {
                                                            tL_photo = (TLRPC.TL_photo) obj18;
                                                            i18 = 1;
                                                            str41 = (String) h04[1];
                                                            if (tL_photo == null && ufaVar6.a != null && (h0 = xl7.b0(j5Var3.a).h0(i32, nm.V0(ufaVar6.a))) != null) {
                                                                obj15 = h0[0];
                                                                if (obj15 instanceof TLRPC.TL_photo) {
                                                                    tL_photo = (TLRPC.TL_photo) obj15;
                                                                    str39 = (String) h0[i18];
                                                                    String str66 = ufaVar6.c;
                                                                    Uri uri6 = ufaVar6.a;
                                                                    str3 = str31;
                                                                    str37 = str34;
                                                                    str9 = str30;
                                                                    str38 = str65;
                                                                    obj14 = "originalPath";
                                                                    i17 = i18;
                                                                    str36 = str32;
                                                                    obj11 = "1";
                                                                    obj13 = "groupId";
                                                                    j5Var3 = j5Var;
                                                                    obj12 = "final";
                                                                    v(j5Var3, z9, tL_photo, str66, uri6, 0L, false);
                                                                }
                                                            }
                                                            str39 = str41;
                                                            String str662 = ufaVar6.c;
                                                            Uri uri62 = ufaVar6.a;
                                                            str3 = str31;
                                                            str37 = str34;
                                                            str9 = str30;
                                                            str38 = str65;
                                                            obj14 = "originalPath";
                                                            i17 = i18;
                                                            str36 = str32;
                                                            obj11 = "1";
                                                            obj13 = "groupId";
                                                            j5Var3 = j5Var;
                                                            obj12 = "final";
                                                            v(j5Var3, z9, tL_photo, str662, uri62, 0L, false);
                                                        }
                                                    } else {
                                                        hashMap3 = hashMap3;
                                                    }
                                                    i18 = 1;
                                                    str41 = null;
                                                    tL_photo = null;
                                                    if (tL_photo == null) {
                                                        obj15 = h0[0];
                                                        if (obj15 instanceof TLRPC.TL_photo) {
                                                        }
                                                    }
                                                    str39 = str41;
                                                    String str6622 = ufaVar6.c;
                                                    Uri uri622 = ufaVar6.a;
                                                    str3 = str31;
                                                    str37 = str34;
                                                    str9 = str30;
                                                    str38 = str65;
                                                    obj14 = "originalPath";
                                                    i17 = i18;
                                                    str36 = str32;
                                                    obj11 = "1";
                                                    obj13 = "groupId";
                                                    j5Var3 = j5Var;
                                                    obj12 = "final";
                                                    v(j5Var3, z9, tL_photo, str6622, uri622, 0L, false);
                                                }
                                                if (tL_photo == null) {
                                                    TLRPC.TL_photo z22 = B(j5Var3.a).z(ufaVar6.c, ufaVar6.a, false);
                                                    if (z9 && ufaVar6.r) {
                                                        new File(ufaVar6.c).delete();
                                                    }
                                                    str40 = str39;
                                                    tL_photo2 = z22;
                                                } else {
                                                    str40 = str39;
                                                    tL_photo2 = tL_photo;
                                                }
                                            }
                                            if (tL_photo2 != null) {
                                                final HashMap hashMap8 = new HashMap();
                                                final Bitmap[] bitmapArr = new Bitmap[i17];
                                                final String[] strArr = new String[i17];
                                                ArrayList arrayList18 = ufaVar6.j;
                                                ?? r0 = (arrayList18 == null || arrayList18.isEmpty()) ? 0 : i17;
                                                tL_photo2.has_stickers = r0;
                                                if (r0 != 0) {
                                                    SerializedData serializedData = new SerializedData((ufaVar6.j.size() * 20) + 4);
                                                    serializedData.writeInt32(ufaVar6.j.size());
                                                    for (int i33 = 0; i33 < ufaVar6.j.size(); i33++) {
                                                        ((h3c) ufaVar6.j.get(i33)).serializeToStream(serializedData);
                                                    }
                                                    hashMap8.put("masks", Utilities.f(serializedData.toByteArray()));
                                                    serializedData.cleanup();
                                                }
                                                if (str38 != null) {
                                                    hashMap8.put(obj14, str38);
                                                }
                                                if (str40 != null) {
                                                    hashMap8.put("parentObject", str40);
                                                }
                                                if (z2) {
                                                    try {
                                                    } catch (Exception e4) {
                                                        tg4.f(e4);
                                                    }
                                                }
                                                TLRPC.PhotoSize w = og4.w(nm.b1(ufaVar6.x), tL_photo2.sizes);
                                                if (w != null) {
                                                    strArr[0] = C(j5Var3, w, bitmapArr, false, false);
                                                }
                                                if (z2) {
                                                    i28 = i3 + 1;
                                                    hashMap8.put(obj13, String.valueOf(j7));
                                                    if (z6) {
                                                        i19 = i5;
                                                        i20 = i4;
                                                    } else {
                                                        if (wq8Var == null && i28 == 10) {
                                                            i19 = i5;
                                                            i20 = i4;
                                                        } else {
                                                            i19 = i5;
                                                            i20 = i4;
                                                        }
                                                        hashMap8.put(obj12, obj11);
                                                        j12 = 0;
                                                        final boolean z23 = ufaVar6.x;
                                                        i6 = i20;
                                                        final String str67 = str40;
                                                        str42 = str37;
                                                        j5Var3 = j5Var;
                                                        nm.h3(new Runnable() { // from class: nea
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                Bitmap[] bitmapArr2 = bitmapArr;
                                                                if (bitmapArr2[0] != null) {
                                                                    String[] strArr2 = strArr;
                                                                    if (strArr2[0] != null) {
                                                                        xt5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                                                    }
                                                                }
                                                                xa7 xa7Var4 = xa7Var;
                                                                TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                                j5 j5Var4 = j5Var;
                                                                TLRPC.TL_photo tL_photo9 = tL_photo2;
                                                                HashMap hashMap9 = hashMap8;
                                                                ufa ufaVar7 = ufaVar6;
                                                                String str68 = str67;
                                                                if (xa7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                    vfa.B(j5Var4.a).s(xa7Var4, tL_inputPollAnswer2, tL_photo9, null, null, null, null, hashMap9, false, ufaVar7.u, str68);
                                                                    return;
                                                                }
                                                                tfa d = tfa.d(null, ufaVar7.d, null, tL_photo9, null, null, null, null, null, null, j, null, xa7Var2, xa7Var3, null, true, null, ufaVar7.i, null, hashMap9, z4, i, i2, ufaVar7.h, str68, null, z7, ufaVar7.u);
                                                                d.H = storyItem;
                                                                d.J = pv1Var;
                                                                d.K = fdaVar;
                                                                d.Q = j3;
                                                                d.L = z5;
                                                                d.R = ufaVar7.w;
                                                                d.k = ufaVar7.B;
                                                                d.S = j4;
                                                                d.T = j5;
                                                                d.V = hd7Var;
                                                                d.U = z23;
                                                                d.j = wq8Var;
                                                                vfa.B(j5Var4.a).q0(d);
                                                            }
                                                        });
                                                        arrayList8 = arrayList2;
                                                        j6 = j12;
                                                        arrayList9 = arrayList13;
                                                        arrayList10 = arrayList14;
                                                        arrayList11 = arrayList16;
                                                        i7 = i19;
                                                    }
                                                } else {
                                                    i19 = i5;
                                                    i20 = i4;
                                                    i28 = i3;
                                                }
                                                j12 = j6;
                                                final boolean z232 = ufaVar6.x;
                                                i6 = i20;
                                                final String str672 = str40;
                                                str42 = str37;
                                                j5Var3 = j5Var;
                                                nm.h3(new Runnable() { // from class: nea
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Bitmap[] bitmapArr2 = bitmapArr;
                                                        if (bitmapArr2[0] != null) {
                                                            String[] strArr2 = strArr;
                                                            if (strArr2[0] != null) {
                                                                xt5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                                            }
                                                        }
                                                        xa7 xa7Var4 = xa7Var;
                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                        j5 j5Var4 = j5Var;
                                                        TLRPC.TL_photo tL_photo9 = tL_photo2;
                                                        HashMap hashMap9 = hashMap8;
                                                        ufa ufaVar7 = ufaVar6;
                                                        String str68 = str672;
                                                        if (xa7Var4 != null || tL_inputPollAnswer2 != null) {
                                                            vfa.B(j5Var4.a).s(xa7Var4, tL_inputPollAnswer2, tL_photo9, null, null, null, null, hashMap9, false, ufaVar7.u, str68);
                                                            return;
                                                        }
                                                        tfa d = tfa.d(null, ufaVar7.d, null, tL_photo9, null, null, null, null, null, null, j, null, xa7Var2, xa7Var3, null, true, null, ufaVar7.i, null, hashMap9, z4, i, i2, ufaVar7.h, str68, null, z7, ufaVar7.u);
                                                        d.H = storyItem;
                                                        d.J = pv1Var;
                                                        d.K = fdaVar;
                                                        d.Q = j3;
                                                        d.L = z5;
                                                        d.R = ufaVar7.w;
                                                        d.k = ufaVar7.B;
                                                        d.S = j4;
                                                        d.T = j5;
                                                        d.V = hd7Var;
                                                        d.U = z232;
                                                        d.j = wq8Var;
                                                        vfa.B(j5Var4.a).q0(d);
                                                    }
                                                });
                                                arrayList8 = arrayList2;
                                                j6 = j12;
                                                arrayList9 = arrayList13;
                                                arrayList10 = arrayList14;
                                                arrayList11 = arrayList16;
                                                i7 = i19;
                                            } else {
                                                str42 = str37;
                                                String str68 = str9;
                                                i6 = i4;
                                                if (arrayList2 == null) {
                                                    arrayList8 = new ArrayList();
                                                    arrayList9 = new ArrayList();
                                                    arrayList11 = new ArrayList();
                                                    arrayList12 = new ArrayList();
                                                    arrayList5 = new ArrayList();
                                                } else {
                                                    arrayList8 = arrayList2;
                                                    arrayList9 = arrayList13;
                                                    arrayList5 = arrayList14;
                                                    arrayList11 = arrayList16;
                                                }
                                                ArrayList arrayList19 = arrayList12;
                                                arrayList8.add(str36);
                                                arrayList9.add(str38);
                                                arrayList5.add(ufaVar6.a);
                                                arrayList11.add(ufaVar6.d);
                                                arrayList19.add(ufaVar6.i);
                                                arrayList10 = arrayList5;
                                                arrayList12 = arrayList19;
                                                i28 = i3;
                                                i7 = i5;
                                                str9 = str68;
                                            }
                                            str10 = str42;
                                        }
                                    }
                                }
                                if (ufaVar6.s || str26 != null || (uri = ufaVar6.a) == null) {
                                    str7 = str29;
                                } else {
                                    boolean F = MediaController.F(uri);
                                    Uri uri7 = ufaVar6.a;
                                    str7 = str29;
                                    if (F) {
                                        String uri8 = uri7.toString();
                                        str57 = "gif";
                                        str32 = MediaController.o(-1L, ufaVar6.a, "gif");
                                        z12 = true;
                                        str33 = uri8;
                                        if (z12) {
                                        }
                                    } else if (MediaController.L(uri7)) {
                                        str33 = ufaVar6.a.toString();
                                        str57 = "webp";
                                        str32 = MediaController.o(-1L, ufaVar6.a, "webp");
                                        z12 = true;
                                        if (z12) {
                                        }
                                    }
                                }
                                str32 = str26;
                                str33 = str28;
                                z12 = false;
                                if (z12) {
                                }
                            }
                        }
                        str7 = str29;
                        str31 = str3;
                        str57 = str26 != null ? og4.F(new File(str26)) : str27;
                        str32 = str26;
                        str33 = str28;
                        z12 = true;
                        if (z12) {
                        }
                    } else {
                        str8 = str4;
                        i6 = i4;
                        if (z) {
                            daf dafVar6 = ufaVar6.k;
                            if (dafVar6 == null) {
                                dafVar6 = n(ufaVar6.z, ufaVar6.c);
                            }
                            dafVar = dafVar6;
                        } else {
                            dafVar = null;
                        }
                        if ((!z || (dafVar == null && !ufaVar6.c.endsWith("mp4"))) && !ufaVar6.p) {
                            i7 = i5;
                            str9 = str6;
                            str10 = str8;
                            if (arrayList2 != null) {
                                ArrayList arrayList20 = new ArrayList();
                                arrayList9 = new ArrayList();
                                arrayList11 = new ArrayList();
                                arrayList12 = new ArrayList();
                                arrayList3 = new ArrayList();
                                arrayList8 = arrayList20;
                            } else {
                                arrayList8 = arrayList2;
                                arrayList9 = arrayList13;
                                arrayList3 = arrayList14;
                                arrayList11 = arrayList16;
                            }
                            ArrayList arrayList21 = arrayList12;
                            arrayList8.add(ufaVar6.c);
                            arrayList9.add(ufaVar6.c);
                            arrayList3.add(ufaVar6.a);
                            arrayList11.add(ufaVar6.d);
                            arrayList21.add(ufaVar6.i);
                            arrayList12 = arrayList21;
                            arrayList10 = arrayList3;
                        } else {
                            String str69 = ufaVar6.c;
                            if (str69 == null && (yu6Var2 = ufaVar6.l) != null) {
                                if (yu6Var2.K instanceof TLRPC.TL_photo) {
                                    og4.I(j5Var3.a);
                                    str69 = og4.N(ufaVar6.l.K, true).getAbsolutePath();
                                    ufaVar6.c = str69;
                                } else {
                                    str69 = new File(og4.B(4), Utilities.a(ufaVar6.l.C) + "." + xt5.x(ufaVar6.l.C, "jpg")).getAbsolutePath();
                                    ufaVar6.c = str69;
                                }
                            }
                            String str70 = str69;
                            File file14 = new File(str70);
                            StringBuilder s3 = rh4.s(str70);
                            s3.append(file14.length());
                            s3.append(str8);
                            s3.append(file14.lastModified());
                            String sb2 = s3.toString();
                            if (dafVar != null) {
                                boolean z24 = dafVar.u;
                                StringBuilder sb3 = new StringBuilder(sb2);
                                sb3.append(dafVar.r);
                                sb3.append(str8);
                                sb3.append(dafVar.a);
                                sb3.append(str8);
                                sb3.append(dafVar.b);
                                sb3.append(dafVar.u ? "_m" : "");
                                sb2 = sb3.toString();
                                if (dafVar.k != dafVar.h) {
                                    StringBuilder l = h50.l(sb2, str8);
                                    l.append(dafVar.k);
                                    sb2 = l.toString();
                                }
                                long j17 = dafVar.a;
                                if (j17 < 0) {
                                    j17 = 0;
                                }
                                j9 = j17;
                                z10 = z24;
                            } else {
                                j9 = 0;
                                z10 = false;
                            }
                            String str71 = sb2;
                            if (z9 || ufaVar6.h != 0 || z3 || !(dafVar == null || (dafVar.B == null && dafVar.C == null && dafVar.H == null && dafVar.I == null))) {
                                j5Var2 = j5Var;
                            } else {
                                j5Var2 = j5Var;
                                Object[] h05 = xl7.b0(j5Var2.a).h0(!z9 ? 2 : 5, str71);
                                if (h05 != null) {
                                    Object obj19 = h05[0];
                                    if (obj19 instanceof TLRPC.TL_document) {
                                        String str72 = (String) h05[1];
                                        String str73 = ufaVar6.c;
                                        str11 = str71;
                                        str14 = ".";
                                        str13 = "video/mp4";
                                        obj = "1";
                                        file = file14;
                                        str15 = str8;
                                        str12 = str70;
                                        tL_document = (TLRPC.TL_document) obj19;
                                        obj2 = "originalPath";
                                        dafVar2 = dafVar;
                                        j10 = j9;
                                        str16 = "mp4";
                                        z11 = z9;
                                        v(j5Var2, z11, tL_document, str73, null, j10, false);
                                        str17 = str72;
                                        if (tL_document != null) {
                                            if (ufaVar6.c == null || !ufaVar6.p) {
                                                z9 = z11;
                                                str18 = str17;
                                                obj9 = "parentObject";
                                                obj10 = "masks";
                                                str20 = str5;
                                                str21 = str6;
                                            } else {
                                                File file15 = new File(ufaVar6.c);
                                                File B3 = og4.B(4);
                                                z9 = z11;
                                                str21 = str6;
                                                StringBuilder sb4 = new StringBuilder(str21);
                                                sb4.append(fna.p());
                                                str18 = str17;
                                                str20 = str5;
                                                sb4.append(str20);
                                                File file16 = new File(B3, sb4.toString());
                                                File file17 = new File(og4.B(4), str21 + fna.p() + ".mp4");
                                                long j18 = ufaVar6.z;
                                                try {
                                                    m(j18, file15.length(), file15, file17);
                                                    str23 = file17.getAbsolutePath();
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    obj9 = "parentObject";
                                                }
                                                try {
                                                    ufaVar6.c = str23;
                                                    if (TextUtils.isEmpty(ufaVar6.b)) {
                                                        m(0L, j18, file15, file16);
                                                        ufaVar6.f = file16.getAbsolutePath();
                                                        Pair N02 = nm.N0(file16);
                                                        if (((Integer) N02.first).intValue() != 0 && (decodeFile2 = BitmapFactory.decodeFile(file16.getAbsolutePath())) != null) {
                                                            int intValue2 = ((Integer) N02.second).intValue();
                                                            Matrix matrix2 = new Matrix();
                                                            str12 = str23;
                                                            obj9 = "parentObject";
                                                            try {
                                                                obj10 = "masks";
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                obj10 = "masks";
                                                                str23 = str12;
                                                                tg4.f(e);
                                                                String str74 = ufaVar6.e;
                                                                if (str74 == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                str24 = null;
                                                                tL_document2 = new TLRPC.TL_document();
                                                                tL_document2.file_reference = new byte[i14];
                                                                if (photoSize2 != null) {
                                                                }
                                                                dafVar4 = ufaVar2.k;
                                                                if (dafVar4 == null) {
                                                                }
                                                                tL_document2.mime_type = str13;
                                                                j5Var2.e().u(false);
                                                                dafVar5 = ufaVar2.k;
                                                                if (dafVar5 != null) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                tL_document2.attributes.add(tL_documentAttributeVideo);
                                                                if (dafVar3 != null) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                w(ufaVar2.c, tL_documentAttributeVideo, null);
                                                                str12 = str23;
                                                                ufaVar = ufaVar2;
                                                                tL_document = tL_document2;
                                                                str22 = str24;
                                                                m = xt5.m(ufaVar.f);
                                                                if (m == null) {
                                                                }
                                                                if (dafVar3 != null) {
                                                                }
                                                                if (dafVar3 != null) {
                                                                }
                                                                hashMap4 = new HashMap();
                                                                hashMap4.put(obj8, str11);
                                                                if (ufaVar.p) {
                                                                }
                                                                final String str75 = str18;
                                                                if (str18 != null) {
                                                                }
                                                                if (z10) {
                                                                }
                                                                i10 = i3;
                                                                j11 = j6;
                                                                if (!z9) {
                                                                }
                                                                final TLRPC.PhotoSize photoSize3 = m;
                                                                str9 = str21;
                                                                str5 = str20;
                                                                i6 = i8;
                                                                final Bitmap bitmap2 = bitmap;
                                                                final ufa ufaVar7 = ufaVar;
                                                                final TLRPC.TL_document tL_document6 = tL_document;
                                                                final String str76 = str22;
                                                                i7 = i5;
                                                                str10 = str15;
                                                                final String str77 = str12;
                                                                j5Var3 = j5Var;
                                                                nm.h3(new Runnable() { // from class: mea
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String str78;
                                                                        Bitmap bitmap3 = bitmap2;
                                                                        if (bitmap3 != null && (str78 = str76) != null) {
                                                                            xt5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                                        }
                                                                        xa7 xa7Var4 = xa7Var;
                                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                                        j5 j5Var4 = j5Var;
                                                                        daf dafVar7 = dafVar3;
                                                                        TLRPC.TL_document tL_document7 = tL_document6;
                                                                        String str79 = str77;
                                                                        HashMap hashMap9 = hashMap4;
                                                                        ufa ufaVar8 = ufaVar7;
                                                                        String str80 = str75;
                                                                        if (xa7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                            vfa.B(j5Var4.a).s(xa7Var4, tL_inputPollAnswer2, null, dafVar7, tL_document7, str79, null, hashMap9, false, ufaVar8.u, str80);
                                                                            return;
                                                                        }
                                                                        tfa f3 = tfa.f(tL_document7, dafVar7, str79, j, xa7Var2, xa7Var3, ufaVar8.d, ufaVar8.i, hashMap9, z4, i, i2, ufaVar8.h, str80, ufaVar8.u);
                                                                        f3.H = storyItem;
                                                                        f3.J = pv1Var;
                                                                        f3.K = fdaVar;
                                                                        f3.Q = j3;
                                                                        f3.L = z5;
                                                                        f3.R = ufaVar8.w;
                                                                        f3.k = ufaVar8.B;
                                                                        f3.o = photoSize3;
                                                                        f3.S = j4;
                                                                        f3.T = j5;
                                                                        f3.V = hd7Var;
                                                                        f3.W = ufaVar8.p;
                                                                        f3.X = ufaVar8.A / 1000;
                                                                        f3.j = wq8Var;
                                                                        vfa.B(j5Var4.a).q0(f3);
                                                                    }
                                                                });
                                                                arrayList8 = arrayList2;
                                                                j6 = j11;
                                                                i3 = i10;
                                                                arrayList9 = arrayList13;
                                                                arrayList10 = arrayList14;
                                                                arrayList11 = arrayList16;
                                                                i28 = i3;
                                                                i29 = i6 + 1;
                                                                size2 = i7;
                                                                j15 = j7;
                                                                j14 = j8;
                                                                B = z9;
                                                                str4 = str10;
                                                                hashMap = hashMap3;
                                                                str56 = str7;
                                                                str = str5;
                                                                str2 = str9;
                                                                arrayList7 = arrayList;
                                                                j16 = j6;
                                                            }
                                                            try {
                                                                matrix2.postScale(intValue2 == 1 ? -1.0f : 1.0f, intValue2 == 2 ? -1.0f : 1.0f, decodeFile2.getWidth() / 2.0f, decodeFile2.getHeight() / 2.0f);
                                                                matrix2.postRotate(((Integer) N02.first).intValue());
                                                                Bitmap createBitmap2 = Bitmap.createBitmap(decodeFile2, 0, 0, decodeFile2.getWidth(), decodeFile2.getHeight(), matrix2, true);
                                                                File file18 = new File(og4.B(4), str21 + fna.p() + str20);
                                                                createBitmap2.compress(Bitmap.CompressFormat.JPEG, 97, new FileOutputStream(file18));
                                                                ufaVar6.f = file18.getAbsolutePath();
                                                                file16.delete();
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                str23 = str12;
                                                                tg4.f(e);
                                                                String str742 = ufaVar6.e;
                                                                if (str742 == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                if (decodeFile == null) {
                                                                }
                                                                str24 = null;
                                                                tL_document2 = new TLRPC.TL_document();
                                                                tL_document2.file_reference = new byte[i14];
                                                                if (photoSize2 != null) {
                                                                }
                                                                dafVar4 = ufaVar2.k;
                                                                if (dafVar4 == null) {
                                                                }
                                                                tL_document2.mime_type = str13;
                                                                j5Var2.e().u(false);
                                                                dafVar5 = ufaVar2.k;
                                                                if (dafVar5 != null) {
                                                                }
                                                                if (z9) {
                                                                }
                                                                tL_document2.attributes.add(tL_documentAttributeVideo);
                                                                if (dafVar3 != null) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                w(ufaVar2.c, tL_documentAttributeVideo, null);
                                                                str12 = str23;
                                                                ufaVar = ufaVar2;
                                                                tL_document = tL_document2;
                                                                str22 = str24;
                                                                m = xt5.m(ufaVar.f);
                                                                if (m == null) {
                                                                }
                                                                if (dafVar3 != null) {
                                                                }
                                                                if (dafVar3 != null) {
                                                                }
                                                                hashMap4 = new HashMap();
                                                                hashMap4.put(obj8, str11);
                                                                if (ufaVar.p) {
                                                                }
                                                                final String str752 = str18;
                                                                if (str18 != null) {
                                                                }
                                                                if (z10) {
                                                                }
                                                                i10 = i3;
                                                                j11 = j6;
                                                                if (!z9) {
                                                                }
                                                                final TLRPC.PhotoSize photoSize32 = m;
                                                                str9 = str21;
                                                                str5 = str20;
                                                                i6 = i8;
                                                                final Bitmap bitmap22 = bitmap;
                                                                final ufa ufaVar72 = ufaVar;
                                                                final TLRPC.TL_document tL_document62 = tL_document;
                                                                final String str762 = str22;
                                                                i7 = i5;
                                                                str10 = str15;
                                                                final String str772 = str12;
                                                                j5Var3 = j5Var;
                                                                nm.h3(new Runnable() { // from class: mea
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        String str78;
                                                                        Bitmap bitmap3 = bitmap22;
                                                                        if (bitmap3 != null && (str78 = str762) != null) {
                                                                            xt5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                                        }
                                                                        xa7 xa7Var4 = xa7Var;
                                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                                        j5 j5Var4 = j5Var;
                                                                        daf dafVar7 = dafVar3;
                                                                        TLRPC.TL_document tL_document7 = tL_document62;
                                                                        String str79 = str772;
                                                                        HashMap hashMap9 = hashMap4;
                                                                        ufa ufaVar8 = ufaVar72;
                                                                        String str80 = str752;
                                                                        if (xa7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                            vfa.B(j5Var4.a).s(xa7Var4, tL_inputPollAnswer2, null, dafVar7, tL_document7, str79, null, hashMap9, false, ufaVar8.u, str80);
                                                                            return;
                                                                        }
                                                                        tfa f3 = tfa.f(tL_document7, dafVar7, str79, j, xa7Var2, xa7Var3, ufaVar8.d, ufaVar8.i, hashMap9, z4, i, i2, ufaVar8.h, str80, ufaVar8.u);
                                                                        f3.H = storyItem;
                                                                        f3.J = pv1Var;
                                                                        f3.K = fdaVar;
                                                                        f3.Q = j3;
                                                                        f3.L = z5;
                                                                        f3.R = ufaVar8.w;
                                                                        f3.k = ufaVar8.B;
                                                                        f3.o = photoSize32;
                                                                        f3.S = j4;
                                                                        f3.T = j5;
                                                                        f3.V = hd7Var;
                                                                        f3.W = ufaVar8.p;
                                                                        f3.X = ufaVar8.A / 1000;
                                                                        f3.j = wq8Var;
                                                                        vfa.B(j5Var4.a).q0(f3);
                                                                    }
                                                                });
                                                                arrayList8 = arrayList2;
                                                                j6 = j11;
                                                                i3 = i10;
                                                                arrayList9 = arrayList13;
                                                                arrayList10 = arrayList14;
                                                                arrayList11 = arrayList16;
                                                                i28 = i3;
                                                                i29 = i6 + 1;
                                                                size2 = i7;
                                                                j15 = j7;
                                                                j14 = j8;
                                                                B = z9;
                                                                str4 = str10;
                                                                hashMap = hashMap3;
                                                                str56 = str7;
                                                                str = str5;
                                                                str2 = str9;
                                                                arrayList7 = arrayList;
                                                                j16 = j6;
                                                            }
                                                        }
                                                    } else {
                                                        ufaVar6.f = ufaVar6.b;
                                                    }
                                                    str12 = str23;
                                                    obj9 = "parentObject";
                                                    obj10 = "masks";
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    obj9 = "parentObject";
                                                    obj10 = "masks";
                                                    tg4.f(e);
                                                    String str7422 = ufaVar6.e;
                                                    if (str7422 == null) {
                                                    }
                                                    if (decodeFile == null) {
                                                        decodeFile = q(1, ufaVar6.c);
                                                    }
                                                    if (decodeFile == null) {
                                                    }
                                                    str24 = null;
                                                    tL_document2 = new TLRPC.TL_document();
                                                    tL_document2.file_reference = new byte[i14];
                                                    if (photoSize2 != null) {
                                                    }
                                                    dafVar4 = ufaVar2.k;
                                                    if (dafVar4 == null) {
                                                    }
                                                    tL_document2.mime_type = str13;
                                                    j5Var2.e().u(false);
                                                    dafVar5 = ufaVar2.k;
                                                    if (dafVar5 != null) {
                                                    }
                                                    if (z9) {
                                                    }
                                                    tL_document2.attributes.add(tL_documentAttributeVideo);
                                                    if (dafVar3 != null) {
                                                    }
                                                    if (file.exists()) {
                                                    }
                                                    w(ufaVar2.c, tL_documentAttributeVideo, null);
                                                    str12 = str23;
                                                    ufaVar = ufaVar2;
                                                    tL_document = tL_document2;
                                                    str22 = str24;
                                                    m = xt5.m(ufaVar.f);
                                                    if (m == null) {
                                                    }
                                                    if (dafVar3 != null) {
                                                    }
                                                    if (dafVar3 != null) {
                                                    }
                                                    hashMap4 = new HashMap();
                                                    hashMap4.put(obj8, str11);
                                                    if (ufaVar.p) {
                                                    }
                                                    final String str7522 = str18;
                                                    if (str18 != null) {
                                                    }
                                                    if (z10) {
                                                    }
                                                    i10 = i3;
                                                    j11 = j6;
                                                    if (!z9) {
                                                    }
                                                    final TLRPC.PhotoSize photoSize322 = m;
                                                    str9 = str21;
                                                    str5 = str20;
                                                    i6 = i8;
                                                    final Bitmap bitmap222 = bitmap;
                                                    final ufa ufaVar722 = ufaVar;
                                                    final TLRPC.TL_document tL_document622 = tL_document;
                                                    final String str7622 = str22;
                                                    i7 = i5;
                                                    str10 = str15;
                                                    final String str7722 = str12;
                                                    j5Var3 = j5Var;
                                                    nm.h3(new Runnable() { // from class: mea
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            String str78;
                                                            Bitmap bitmap3 = bitmap222;
                                                            if (bitmap3 != null && (str78 = str7622) != null) {
                                                                xt5.z().L(new BitmapDrawable(bitmap3), str78, false);
                                                            }
                                                            xa7 xa7Var4 = xa7Var;
                                                            TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                            j5 j5Var4 = j5Var;
                                                            daf dafVar7 = dafVar3;
                                                            TLRPC.TL_document tL_document7 = tL_document622;
                                                            String str79 = str7722;
                                                            HashMap hashMap9 = hashMap4;
                                                            ufa ufaVar8 = ufaVar722;
                                                            String str80 = str7522;
                                                            if (xa7Var4 != null || tL_inputPollAnswer2 != null) {
                                                                vfa.B(j5Var4.a).s(xa7Var4, tL_inputPollAnswer2, null, dafVar7, tL_document7, str79, null, hashMap9, false, ufaVar8.u, str80);
                                                                return;
                                                            }
                                                            tfa f3 = tfa.f(tL_document7, dafVar7, str79, j, xa7Var2, xa7Var3, ufaVar8.d, ufaVar8.i, hashMap9, z4, i, i2, ufaVar8.h, str80, ufaVar8.u);
                                                            f3.H = storyItem;
                                                            f3.J = pv1Var;
                                                            f3.K = fdaVar;
                                                            f3.Q = j3;
                                                            f3.L = z5;
                                                            f3.R = ufaVar8.w;
                                                            f3.k = ufaVar8.B;
                                                            f3.o = photoSize322;
                                                            f3.S = j4;
                                                            f3.T = j5;
                                                            f3.V = hd7Var;
                                                            f3.W = ufaVar8.p;
                                                            f3.X = ufaVar8.A / 1000;
                                                            f3.j = wq8Var;
                                                            vfa.B(j5Var4.a).q0(f3);
                                                        }
                                                    });
                                                    arrayList8 = arrayList2;
                                                    j6 = j11;
                                                    i3 = i10;
                                                    arrayList9 = arrayList13;
                                                    arrayList10 = arrayList14;
                                                    arrayList11 = arrayList16;
                                                    i28 = i3;
                                                    i29 = i6 + 1;
                                                    size2 = i7;
                                                    j15 = j7;
                                                    j14 = j8;
                                                    B = z9;
                                                    str4 = str10;
                                                    hashMap = hashMap3;
                                                    str56 = str7;
                                                    str = str5;
                                                    str2 = str9;
                                                    arrayList7 = arrayList;
                                                    j16 = j6;
                                                }
                                            }
                                            str23 = str12;
                                            String str74222 = ufaVar6.e;
                                            decodeFile = str74222 == null ? BitmapFactory.decodeFile(str74222) : null;
                                            if (decodeFile == null && (decodeFile = r(ufaVar6.c, j10, null, false)) == null) {
                                                decodeFile = q(1, ufaVar6.c);
                                            }
                                            if (decodeFile == null) {
                                                int max = (z9 || ufaVar6.h != 0) ? 90 : Math.max(decodeFile.getWidth(), decodeFile.getHeight());
                                                Bitmap.CompressFormat compressFormat = (dafVar2 == null || !dafVar2.O) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP;
                                                float f3 = max;
                                                int i34 = max > 90 ? 80 : 55;
                                                str19 = str16;
                                                i13 = 90;
                                                dafVar3 = dafVar2;
                                                obj6 = obj;
                                                obj7 = "final";
                                                obj8 = obj2;
                                                obj5 = "groupId";
                                                obj3 = obj9;
                                                obj4 = obj10;
                                                i8 = i6;
                                                Bitmap.CompressFormat compressFormat2 = compressFormat;
                                                ufaVar2 = ufaVar6;
                                                bitmap = decodeFile;
                                                photoSize2 = xt5.X(null, bitmap, compressFormat2, f3, f3, i34, z9, 0, 0, false);
                                                if (photoSize2 == null || photoSize2.location == null) {
                                                    i14 = 0;
                                                } else {
                                                    i14 = 0;
                                                    str24 = C(j5Var2, photoSize2, null, true, false);
                                                    tL_document2 = new TLRPC.TL_document();
                                                    tL_document2.file_reference = new byte[i14];
                                                    if (photoSize2 != null) {
                                                        tL_document2.thumbs.add(photoSize2);
                                                        tL_document2.flags |= 1;
                                                    }
                                                    dafVar4 = ufaVar2.k;
                                                    if (dafVar4 == null && dafVar4.O) {
                                                        tL_document2.mime_type = "video/webm";
                                                    } else {
                                                        tL_document2.mime_type = str13;
                                                    }
                                                    j5Var2.e().u(false);
                                                    dafVar5 = ufaVar2.k;
                                                    if (dafVar5 != null && dafVar5.O) {
                                                        tL_document2.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                        TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                                                        tL_documentAttributeSticker.alt = "👍";
                                                        tL_documentAttributeSticker.stickerset = new e8c();
                                                        tL_document2.attributes.add(tL_documentAttributeSticker);
                                                        if (photoSize2 != null && (fileLocation = photoSize2.location) != null) {
                                                            Locale locale = Locale.US;
                                                            str24 = fileLocation.volume_id + str15 + fileLocation.local_id + "@b1";
                                                        }
                                                    }
                                                    if (z9) {
                                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo_layer159();
                                                    } else {
                                                        tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                                                        tL_documentAttributeVideo.supports_streaming = true;
                                                    }
                                                    tL_document2.attributes.add(tL_documentAttributeVideo);
                                                    if (dafVar3 != null || (!dafVar3.b() && ufaVar2.o)) {
                                                        if (file.exists()) {
                                                            tL_document2.size = (int) file.length();
                                                        }
                                                        w(ufaVar2.c, tL_documentAttributeVideo, null);
                                                    } else {
                                                        if (ufaVar2.o && dafVar3.u) {
                                                            w(ufaVar2.c, tL_documentAttributeVideo, dafVar3);
                                                            dafVar3.h = tL_documentAttributeVideo.w;
                                                            dafVar3.i = tL_documentAttributeVideo.h;
                                                        } else {
                                                            tL_documentAttributeVideo.duration = (int) (dafVar3.r / 1000);
                                                        }
                                                        int i35 = dafVar3.g;
                                                        nu6 nu6Var = dafVar3.I;
                                                        if (nu6Var != null) {
                                                            i15 = nu6Var.i;
                                                            i16 = nu6Var.j;
                                                        } else {
                                                            i15 = dafVar3.k;
                                                            i16 = dafVar3.l;
                                                        }
                                                        if (i35 == i13 || i35 == 270) {
                                                            tL_documentAttributeVideo.w = i16;
                                                            tL_documentAttributeVideo.h = i15;
                                                        } else {
                                                            tL_documentAttributeVideo.w = i15;
                                                            tL_documentAttributeVideo.h = i16;
                                                        }
                                                        tL_document2.size = dafVar3.q;
                                                    }
                                                    str12 = str23;
                                                    ufaVar = ufaVar2;
                                                    tL_document = tL_document2;
                                                    str22 = str24;
                                                }
                                            } else {
                                                dafVar3 = dafVar2;
                                                ufaVar2 = ufaVar6;
                                                obj5 = "groupId";
                                                obj6 = obj;
                                                obj7 = "final";
                                                obj8 = obj2;
                                                str19 = str16;
                                                obj3 = obj9;
                                                obj4 = obj10;
                                                i8 = i6;
                                                i13 = 90;
                                                i14 = 0;
                                                bitmap = decodeFile;
                                                photoSize2 = null;
                                            }
                                            str24 = null;
                                            tL_document2 = new TLRPC.TL_document();
                                            tL_document2.file_reference = new byte[i14];
                                            if (photoSize2 != null) {
                                            }
                                            dafVar4 = ufaVar2.k;
                                            if (dafVar4 == null) {
                                            }
                                            tL_document2.mime_type = str13;
                                            j5Var2.e().u(false);
                                            dafVar5 = ufaVar2.k;
                                            if (dafVar5 != null) {
                                                tL_document2.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker2 = new TLRPC.TL_documentAttributeSticker();
                                                tL_documentAttributeSticker2.alt = "👍";
                                                tL_documentAttributeSticker2.stickerset = new e8c();
                                                tL_document2.attributes.add(tL_documentAttributeSticker2);
                                                if (photoSize2 != null) {
                                                    Locale locale2 = Locale.US;
                                                    str24 = fileLocation.volume_id + str15 + fileLocation.local_id + "@b1";
                                                }
                                            }
                                            if (z9) {
                                            }
                                            tL_document2.attributes.add(tL_documentAttributeVideo);
                                            if (dafVar3 != null) {
                                            }
                                            if (file.exists()) {
                                            }
                                            w(ufaVar2.c, tL_documentAttributeVideo, null);
                                            str12 = str23;
                                            ufaVar = ufaVar2;
                                            tL_document = tL_document2;
                                            str22 = str24;
                                        } else {
                                            z9 = z11;
                                            str18 = str17;
                                            ufaVar = ufaVar6;
                                            obj3 = "parentObject";
                                            obj4 = "masks";
                                            obj5 = "groupId";
                                            obj6 = obj;
                                            obj7 = "final";
                                            obj8 = obj2;
                                            str19 = str16;
                                            i8 = i6;
                                            str20 = str5;
                                            str21 = str6;
                                            if (tL_document.thumbs.isEmpty()) {
                                                dafVar3 = dafVar2;
                                                str22 = null;
                                                bitmap = null;
                                            } else {
                                                String str78 = ufaVar.e;
                                                Bitmap decodeFile4 = str78 != null ? BitmapFactory.decodeFile(str78) : null;
                                                if (decodeFile4 == null && (decodeFile4 = r(ufaVar.c, j10, null, false)) == null) {
                                                    decodeFile4 = q(1, ufaVar.c);
                                                }
                                                bitmap = decodeFile4;
                                                if (bitmap != null) {
                                                    int max2 = (z9 || ufaVar.h != 0) ? 90 : Math.max(bitmap.getWidth(), bitmap.getHeight());
                                                    float f4 = max2;
                                                    dafVar3 = dafVar2;
                                                    photoSize = xt5.X(null, bitmap, (dafVar2 == null || !dafVar2.O) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP, f4, f4, max2 > 90 ? 80 : 55, z9, 0, 0, false);
                                                    if (photoSize == null || photoSize.location == null) {
                                                        i9 = 1;
                                                        str22 = null;
                                                    } else {
                                                        i9 = 1;
                                                        str22 = C(j5Var2, photoSize, null, true, false);
                                                    }
                                                } else {
                                                    dafVar3 = dafVar2;
                                                    i9 = 1;
                                                    photoSize = null;
                                                    str22 = null;
                                                }
                                                if (photoSize != null) {
                                                    tL_document.thumbs.add(photoSize);
                                                    tL_document.flags |= i9;
                                                }
                                            }
                                        }
                                        m = xt5.m(ufaVar.f);
                                        if (m == null && ufaVar.g != null) {
                                            m = new ut5(ufaVar.g);
                                        }
                                        if (dafVar3 != null && dafVar3.u) {
                                            size = tL_document.attributes.size();
                                            i12 = 0;
                                            while (true) {
                                                ArrayList<TLRPC.DocumentAttribute> arrayList22 = tL_document.attributes;
                                                if (i12 < size) {
                                                    arrayList22.add(new TLRPC.TL_documentAttributeAnimated());
                                                    break;
                                                } else if (arrayList22.get(i12) instanceof TLRPC.TL_documentAttributeAnimated) {
                                                    break;
                                                } else {
                                                    i12++;
                                                }
                                            }
                                        }
                                        if (dafVar3 != null && (dafVar3.b() || !ufaVar.o)) {
                                            File file19 = new File(og4.B(4), str21 + fna.p() + str14 + (!dafVar3.O ? "webm" : str19));
                                            fna.z();
                                            str12 = file19.getAbsolutePath();
                                        }
                                        hashMap4 = new HashMap();
                                        hashMap4.put(obj8, str11);
                                        if (ufaVar.p && !TextUtils.isEmpty(ufaVar.f)) {
                                            hashMap4.put("imagePath", ufaVar.f);
                                        }
                                        final String str75222 = str18;
                                        if (str18 != null) {
                                            hashMap4.put(obj3, str75222);
                                        }
                                        if (z10 && z2) {
                                            int i36 = i3 + 1;
                                            hashMap4.put(obj5, String.valueOf(j7));
                                            if (z6 || !((wq8Var == null && i36 == 10) || i8 == i5 - 1)) {
                                                i10 = i36;
                                            } else {
                                                hashMap4.put(obj7, obj6);
                                                i10 = i36;
                                                j11 = 0;
                                                if (!z9 && ((dafVar3 == null || !dafVar3.O) && (arrayList4 = ufaVar.j) != null && !arrayList4.isEmpty())) {
                                                    tL_document.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                                                    SerializedData serializedData2 = new SerializedData((ufaVar.j.size() * 20) + 4);
                                                    serializedData2.writeInt32(ufaVar.j.size());
                                                    for (i11 = 0; i11 < ufaVar.j.size(); i11++) {
                                                        ((h3c) ufaVar.j.get(i11)).serializeToStream(serializedData2);
                                                    }
                                                    hashMap4.put(obj4, Utilities.f(serializedData2.toByteArray()));
                                                    serializedData2.cleanup();
                                                }
                                                final TLRPC.PhotoSize photoSize3222 = m;
                                                str9 = str21;
                                                str5 = str20;
                                                i6 = i8;
                                                final Bitmap bitmap2222 = bitmap;
                                                final ufa ufaVar7222 = ufaVar;
                                                final TLRPC.TL_document tL_document6222 = tL_document;
                                                final String str76222 = str22;
                                                i7 = i5;
                                                str10 = str15;
                                                final String str77222 = str12;
                                                j5Var3 = j5Var;
                                                nm.h3(new Runnable() { // from class: mea
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        String str782;
                                                        Bitmap bitmap3 = bitmap2222;
                                                        if (bitmap3 != null && (str782 = str76222) != null) {
                                                            xt5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                                        }
                                                        xa7 xa7Var4 = xa7Var;
                                                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                        j5 j5Var4 = j5Var;
                                                        daf dafVar7 = dafVar3;
                                                        TLRPC.TL_document tL_document7 = tL_document6222;
                                                        String str79 = str77222;
                                                        HashMap hashMap9 = hashMap4;
                                                        ufa ufaVar8 = ufaVar7222;
                                                        String str80 = str75222;
                                                        if (xa7Var4 != null || tL_inputPollAnswer2 != null) {
                                                            vfa.B(j5Var4.a).s(xa7Var4, tL_inputPollAnswer2, null, dafVar7, tL_document7, str79, null, hashMap9, false, ufaVar8.u, str80);
                                                            return;
                                                        }
                                                        tfa f32 = tfa.f(tL_document7, dafVar7, str79, j, xa7Var2, xa7Var3, ufaVar8.d, ufaVar8.i, hashMap9, z4, i, i2, ufaVar8.h, str80, ufaVar8.u);
                                                        f32.H = storyItem;
                                                        f32.J = pv1Var;
                                                        f32.K = fdaVar;
                                                        f32.Q = j3;
                                                        f32.L = z5;
                                                        f32.R = ufaVar8.w;
                                                        f32.k = ufaVar8.B;
                                                        f32.o = photoSize3222;
                                                        f32.S = j4;
                                                        f32.T = j5;
                                                        f32.V = hd7Var;
                                                        f32.W = ufaVar8.p;
                                                        f32.X = ufaVar8.A / 1000;
                                                        f32.j = wq8Var;
                                                        vfa.B(j5Var4.a).q0(f32);
                                                    }
                                                });
                                                arrayList8 = arrayList2;
                                                j6 = j11;
                                                i3 = i10;
                                                arrayList9 = arrayList13;
                                                arrayList10 = arrayList14;
                                                arrayList11 = arrayList16;
                                            }
                                        } else {
                                            i10 = i3;
                                        }
                                        j11 = j6;
                                        if (!z9) {
                                            tL_document.attributes.add(new TLRPC.TL_documentAttributeHasStickers());
                                            SerializedData serializedData22 = new SerializedData((ufaVar.j.size() * 20) + 4);
                                            serializedData22.writeInt32(ufaVar.j.size());
                                            while (i11 < ufaVar.j.size()) {
                                            }
                                            hashMap4.put(obj4, Utilities.f(serializedData22.toByteArray()));
                                            serializedData22.cleanup();
                                        }
                                        final TLRPC.PhotoSize photoSize32222 = m;
                                        str9 = str21;
                                        str5 = str20;
                                        i6 = i8;
                                        final Bitmap bitmap22222 = bitmap;
                                        final ufa ufaVar72222 = ufaVar;
                                        final TLRPC.TL_document tL_document62222 = tL_document;
                                        final String str762222 = str22;
                                        i7 = i5;
                                        str10 = str15;
                                        final String str772222 = str12;
                                        j5Var3 = j5Var;
                                        nm.h3(new Runnable() { // from class: mea
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                String str782;
                                                Bitmap bitmap3 = bitmap22222;
                                                if (bitmap3 != null && (str782 = str762222) != null) {
                                                    xt5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                                }
                                                xa7 xa7Var4 = xa7Var;
                                                TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                                j5 j5Var4 = j5Var;
                                                daf dafVar7 = dafVar3;
                                                TLRPC.TL_document tL_document7 = tL_document62222;
                                                String str79 = str772222;
                                                HashMap hashMap9 = hashMap4;
                                                ufa ufaVar8 = ufaVar72222;
                                                String str80 = str75222;
                                                if (xa7Var4 != null || tL_inputPollAnswer2 != null) {
                                                    vfa.B(j5Var4.a).s(xa7Var4, tL_inputPollAnswer2, null, dafVar7, tL_document7, str79, null, hashMap9, false, ufaVar8.u, str80);
                                                    return;
                                                }
                                                tfa f32 = tfa.f(tL_document7, dafVar7, str79, j, xa7Var2, xa7Var3, ufaVar8.d, ufaVar8.i, hashMap9, z4, i, i2, ufaVar8.h, str80, ufaVar8.u);
                                                f32.H = storyItem;
                                                f32.J = pv1Var;
                                                f32.K = fdaVar;
                                                f32.Q = j3;
                                                f32.L = z5;
                                                f32.R = ufaVar8.w;
                                                f32.k = ufaVar8.B;
                                                f32.o = photoSize32222;
                                                f32.S = j4;
                                                f32.T = j5;
                                                f32.V = hd7Var;
                                                f32.W = ufaVar8.p;
                                                f32.X = ufaVar8.A / 1000;
                                                f32.j = wq8Var;
                                                vfa.B(j5Var4.a).q0(f32);
                                            }
                                        });
                                        arrayList8 = arrayList2;
                                        j6 = j11;
                                        i3 = i10;
                                        arrayList9 = arrayList13;
                                        arrayList10 = arrayList14;
                                        arrayList11 = arrayList16;
                                    }
                                }
                            }
                            str11 = str71;
                            str12 = str70;
                            str13 = "video/mp4";
                            file = file14;
                            str14 = ".";
                            obj = "1";
                            str15 = str8;
                            obj2 = "originalPath";
                            dafVar2 = dafVar;
                            j10 = j9;
                            str16 = "mp4";
                            z11 = z9;
                            tL_document = null;
                            str17 = null;
                            if (tL_document != null) {
                            }
                            m = xt5.m(ufaVar.f);
                            if (m == null) {
                                m = new ut5(ufaVar.g);
                            }
                            if (dafVar3 != null) {
                                size = tL_document.attributes.size();
                                i12 = 0;
                                while (true) {
                                    ArrayList<TLRPC.DocumentAttribute> arrayList222 = tL_document.attributes;
                                    if (i12 < size) {
                                    }
                                    i12++;
                                }
                            }
                            if (dafVar3 != null) {
                                if (!dafVar3.O) {
                                }
                                File file192 = new File(og4.B(4), str21 + fna.p() + str14 + (!dafVar3.O ? "webm" : str19));
                                fna.z();
                                str12 = file192.getAbsolutePath();
                            }
                            hashMap4 = new HashMap();
                            hashMap4.put(obj8, str11);
                            if (ufaVar.p) {
                                hashMap4.put("imagePath", ufaVar.f);
                            }
                            final String str752222 = str18;
                            if (str18 != null) {
                            }
                            if (z10) {
                            }
                            i10 = i3;
                            j11 = j6;
                            if (!z9) {
                            }
                            final TLRPC.PhotoSize photoSize322222 = m;
                            str9 = str21;
                            str5 = str20;
                            i6 = i8;
                            final Bitmap bitmap222222 = bitmap;
                            final ufa ufaVar722222 = ufaVar;
                            final TLRPC.TL_document tL_document622222 = tL_document;
                            final String str7622222 = str22;
                            i7 = i5;
                            str10 = str15;
                            final String str7722222 = str12;
                            j5Var3 = j5Var;
                            nm.h3(new Runnable() { // from class: mea
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str782;
                                    Bitmap bitmap3 = bitmap222222;
                                    if (bitmap3 != null && (str782 = str7622222) != null) {
                                        xt5.z().L(new BitmapDrawable(bitmap3), str782, false);
                                    }
                                    xa7 xa7Var4 = xa7Var;
                                    TLRPC.TL_inputPollAnswer tL_inputPollAnswer2 = tL_inputPollAnswer;
                                    j5 j5Var4 = j5Var;
                                    daf dafVar7 = dafVar3;
                                    TLRPC.TL_document tL_document7 = tL_document622222;
                                    String str79 = str7722222;
                                    HashMap hashMap9 = hashMap4;
                                    ufa ufaVar8 = ufaVar722222;
                                    String str80 = str752222;
                                    if (xa7Var4 != null || tL_inputPollAnswer2 != null) {
                                        vfa.B(j5Var4.a).s(xa7Var4, tL_inputPollAnswer2, null, dafVar7, tL_document7, str79, null, hashMap9, false, ufaVar8.u, str80);
                                        return;
                                    }
                                    tfa f32 = tfa.f(tL_document7, dafVar7, str79, j, xa7Var2, xa7Var3, ufaVar8.d, ufaVar8.i, hashMap9, z4, i, i2, ufaVar8.h, str80, ufaVar8.u);
                                    f32.H = storyItem;
                                    f32.J = pv1Var;
                                    f32.K = fdaVar;
                                    f32.Q = j3;
                                    f32.L = z5;
                                    f32.R = ufaVar8.w;
                                    f32.k = ufaVar8.B;
                                    f32.o = photoSize322222;
                                    f32.S = j4;
                                    f32.T = j5;
                                    f32.V = hd7Var;
                                    f32.W = ufaVar8.p;
                                    f32.X = ufaVar8.A / 1000;
                                    f32.j = wq8Var;
                                    vfa.B(j5Var4.a).q0(f32);
                                }
                            });
                            arrayList8 = arrayList2;
                            j6 = j11;
                            i3 = i10;
                            arrayList9 = arrayList13;
                            arrayList10 = arrayList14;
                            arrayList11 = arrayList16;
                        }
                        i28 = i3;
                    }
                }
                i29 = i6 + 1;
                size2 = i7;
                j15 = j7;
                j14 = j8;
                B = z9;
                str4 = str10;
                hashMap = hashMap3;
                str56 = str7;
                str = str5;
                str2 = str9;
                arrayList7 = arrayList;
                j16 = j6;
            }
            i3 = 0;
            yu6Var = ufaVar6.l;
            i4 = i29;
            arrayList2 = arrayList8;
            ArrayList arrayList132 = arrayList9;
            hashMap2 = hashMap;
            i5 = size2;
            ArrayList arrayList142 = arrayList10;
            if (yu6Var == null) {
            }
            ArrayList arrayList162 = arrayList11;
            str5 = str;
            str6 = str2;
            str7 = str56;
            hashMap3 = hashMap2;
            j8 = 0;
            z9 = B;
            if (ufaVar6.o) {
            }
            str8 = str4;
            i6 = i4;
            if (z) {
            }
            if (z) {
            }
            i7 = i5;
            str9 = str6;
            str10 = str8;
            if (arrayList2 != null) {
            }
            ArrayList arrayList212 = arrayList12;
            arrayList8.add(ufaVar6.c);
            arrayList9.add(ufaVar6.c);
            arrayList3.add(ufaVar6.a);
            arrayList11.add(ufaVar6.d);
            arrayList212.add(ufaVar6.i);
            arrayList12 = arrayList212;
            arrayList10 = arrayList3;
            i28 = i3;
            i29 = i6 + 1;
            size2 = i7;
            j15 = j7;
            j14 = j8;
            B = z9;
            str4 = str10;
            hashMap = hashMap3;
            str56 = str7;
            str = str5;
            str2 = str9;
            arrayList7 = arrayList;
            j16 = j6;
        }
        boolean z25 = B;
        ArrayList arrayList23 = arrayList8;
        ArrayList arrayList24 = arrayList9;
        int i37 = size2;
        ArrayList arrayList25 = arrayList10;
        ArrayList arrayList26 = arrayList11;
        long j19 = j16;
        int i38 = 10;
        if (j19 != j14 && !z6) {
            y(j5Var3, j19, i);
        }
        if (mk4Var != null) {
            ((yw5) mk4Var.a).e();
        }
        if (arrayList23 != null && !arrayList23.isEmpty()) {
            int i39 = 1;
            long[] jArr = new long[1];
            int size3 = arrayList23.size();
            int i40 = i28;
            int i41 = 0;
            while (i41 < size3) {
                if (!z || z25 || i37 <= i39 || i40 % 10 != 0) {
                    z8 = false;
                } else {
                    z8 = false;
                    jArr[0] = Utilities.b.nextLong();
                    i40 = 0;
                }
                int i42 = i40 + 1;
                ArrayList arrayList27 = arrayList23;
                String str79 = (String) arrayList27.get(i41);
                ArrayList arrayList28 = arrayList24;
                String str80 = (String) arrayList28.get(i41);
                ArrayList arrayList29 = arrayList25;
                Uri uri9 = (Uri) arrayList29.get(i41);
                ArrayList arrayList30 = arrayList12;
                ArrayList arrayList31 = (ArrayList) arrayList30.get(i41);
                boolean z26 = (i42 == i38 || i41 == size3 + (-1)) ? true : z8;
                ArrayList arrayList32 = arrayList26;
                int i43 = i37;
                int i44 = size3;
                int i45 = i38;
                arrayList25 = arrayList29;
                arrayList12 = arrayList30;
                byte b2 = b;
                String str81 = str57;
                int T = T(j5Var3, str79, str80, uri9, str81, j, xa7Var2, xa7Var3, storyItem, pv1Var, arrayList31, xa7Var, jArr, z26, (CharSequence) arrayList32.get(i41), z4, i, null, z, fdaVar, j3, z5, j4, j5, hd7Var, null, -1);
                if (T != 0) {
                    nm.h3(new sk7(T, j5Var3, b2));
                }
                i41++;
                b = b2;
                str57 = str81;
                arrayList23 = arrayList27;
                size3 = i44;
                i40 = i42;
                arrayList24 = arrayList28;
                arrayList26 = arrayList32;
                i37 = i43;
                i39 = 1;
                i38 = i45;
            }
        }
        if (y21.a) {
            tg4.b("total send time = " + (System.currentTimeMillis() - currentTimeMillis));
        }
    }

    public static void Q(j5 j5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, xa7 xa7Var, xa7 xa7Var2, pv1 pv1Var, boolean z, int i, int i2, fda fdaVar, long j2, long j3, long j4) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ylc ylcVar = new ylc();
        int i3 = 0;
        ylcVar.rtl = false;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
            if (pageBlock != null) {
                ylcVar.blocks.add(pageBlock);
            }
        }
        if (ylcVar.blocks.isEmpty()) {
            return;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            ylcVar.photos.addAll(arrayList2);
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            ylcVar.documents.addAll(arrayList3);
        }
        IdentityHashMap identityHashMap = new IdentityHashMap();
        ArrayList<TL_iv.PageBlock> arrayList5 = ylcVar.blocks;
        int size2 = arrayList5.size();
        while (i3 < size2) {
            TL_iv.PageBlock pageBlock2 = arrayList5.get(i3);
            i3++;
            j(pageBlock2, identityHashMap);
        }
        tfa d = tfa.d(null, null, null, null, null, null, null, null, null, null, j, null, xa7Var, xa7Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
        d.a0 = ylcVar;
        d.b0 = arrayList4;
        d.J = pv1Var;
        d.K = fdaVar;
        d.Q = j2;
        d.T = j3;
        d.S = j4;
        B(j5Var.a).q0(d);
    }

    public static void R(final int i, final long j, final long j2, final long j3, final j5 j5Var, final pv1 pv1Var, final xa7 xa7Var, final xa7 xa7Var2, final fda fdaVar, final frb frbVar, final HashMap hashMap, final TL_stories.StoryItem storyItem, final e eVar, final boolean z) {
        tfa e;
        p2d p2dVar;
        if (frbVar != null) {
            tqb tqbVar = frbVar.send_message;
            if (tqbVar instanceof uqb) {
                new Thread(new Runnable() { // from class: zea
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code restructure failed: missing block: B:207:0x021c, code lost:
                    
                        if (r0.equals("file") == false) goto L100;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x04f0  */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x052e  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x0581  */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x058e  */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x0574  */
                    /* JADX WARN: Type inference failed for: r1v1 */
                    /* JADX WARN: Type inference failed for: r1v43 */
                    /* JADX WARN: Type inference failed for: r1v44 */
                    /* JADX WARN: Type inference failed for: r1v45 */
                    /* JADX WARN: Type inference failed for: r1v46, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$Document] */
                    /* JADX WARN: Type inference failed for: r1v57 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        final String absolutePath;
                        char c;
                        boolean z2;
                        long j4;
                        TLRPC.TL_photo tL_photo;
                        s0c s0cVar;
                        zea zeaVar;
                        ?? r1;
                        Bitmap H;
                        int i2;
                        final HashMap hashMap2;
                        Bitmap[] bitmapArr;
                        TLRPC.TL_document tL_document;
                        String[] strArr;
                        long j5;
                        p5c p5cVar;
                        long j6;
                        p5c p5cVar2;
                        Bitmap[] bitmapArr2;
                        boolean z3;
                        int i3;
                        f2d f2dVar;
                        long j7 = j;
                        boolean B = fj3.B(j7);
                        final frb frbVar2 = frbVar;
                        boolean equals = "game".equals(frbVar2.type);
                        final j5 j5Var2 = j5Var;
                        if (!equals) {
                            if (frbVar2 instanceof grb) {
                                TLRPC.Document document = frbVar2.document;
                                if (document == null) {
                                    TLRPC.Photo photo = frbVar2.photo;
                                    if (photo != null && (photo instanceof TLRPC.TL_photo)) {
                                        tL_photo = (TLRPC.TL_photo) photo;
                                        j4 = j7;
                                        z2 = B;
                                        s0cVar = null;
                                        absolutePath = null;
                                    }
                                } else if (document instanceof TLRPC.TL_document) {
                                    j4 = j7;
                                    z2 = B;
                                    s0cVar = null;
                                    absolutePath = null;
                                    zeaVar = this;
                                    r1 = (TLRPC.TL_document) document;
                                    tL_photo = null;
                                }
                                j4 = j7;
                                z2 = B;
                                tL_photo = null;
                                r1 = 0;
                                s0cVar = null;
                                absolutePath = null;
                                zeaVar = this;
                            } else {
                                f2d f2dVar2 = frbVar2.content;
                                if (f2dVar2 != null) {
                                    String str = f2dVar2.url;
                                    ThreadLocal threadLocal = xt5.I;
                                    if (TextUtils.isEmpty(str)) {
                                        return;
                                    }
                                    try {
                                        URL url = new URL(str);
                                        String protocol = url.getProtocol();
                                        if ("http".equalsIgnoreCase(protocol) || "https".equalsIgnoreCase(protocol)) {
                                            if (!TextUtils.isEmpty(url.getHost())) {
                                                String x = xt5.x(frbVar2.content.url, null);
                                                File file = new File(og4.B(4), Utilities.a(frbVar2.content.url) + (TextUtils.isEmpty(x) ? og4.E(frbVar2.content.mime_type) : h50.i(".", x)));
                                                absolutePath = file.exists() ? file.getAbsolutePath() : frbVar2.content.url;
                                                String str2 = frbVar2.type;
                                                str2.getClass();
                                                char c2 = 2;
                                                switch (str2.hashCode()) {
                                                    case -1890252483:
                                                        if (str2.equals("sticker")) {
                                                            c = 0;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 102340:
                                                        if (str2.equals("gif")) {
                                                            c = 1;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 3143036:
                                                        if (str2.equals("file")) {
                                                            c = 2;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 93166550:
                                                        if (str2.equals(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                            c = 3;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 106642994:
                                                        if (str2.equals("photo")) {
                                                            c = 4;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 112202875:
                                                        if (str2.equals(MediaStreamTrack.VIDEO_TRACK_KIND)) {
                                                            c = 5;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    case 112386354:
                                                        if (str2.equals("voice")) {
                                                            c = 6;
                                                            break;
                                                        }
                                                        c = 65535;
                                                        break;
                                                    default:
                                                        c = 65535;
                                                        break;
                                                }
                                                switch (c) {
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                    case 5:
                                                    case 6:
                                                        z2 = B;
                                                        TLRPC.TL_document tL_document2 = new TLRPC.TL_document();
                                                        j4 = j7;
                                                        tL_document2.id = 0L;
                                                        tL_document2.size = 0L;
                                                        tL_document2.dc_id = 0;
                                                        tL_document2.mime_type = frbVar2.content.mime_type;
                                                        tL_document2.file_reference = new byte[0];
                                                        tL_document2.date = ConnectionsManager.getInstance(j5Var2.a).getCurrentTime();
                                                        TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                                        tL_document2.attributes.add(tL_documentAttributeFilename);
                                                        String str3 = frbVar2.type;
                                                        str3.getClass();
                                                        switch (str3.hashCode()) {
                                                            case -1890252483:
                                                                if (str3.equals("sticker")) {
                                                                    c2 = 0;
                                                                    break;
                                                                }
                                                                c2 = 65535;
                                                                break;
                                                            case 102340:
                                                                if (str3.equals("gif")) {
                                                                    c2 = 1;
                                                                    break;
                                                                }
                                                                c2 = 65535;
                                                                break;
                                                            case 3143036:
                                                                break;
                                                            case 93166550:
                                                                if (str3.equals(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    c2 = 3;
                                                                    break;
                                                                }
                                                                c2 = 65535;
                                                                break;
                                                            case 112202875:
                                                                if (str3.equals(MediaStreamTrack.VIDEO_TRACK_KIND)) {
                                                                    c2 = 4;
                                                                    break;
                                                                }
                                                                c2 = 65535;
                                                                break;
                                                            case 112386354:
                                                                if (str3.equals("voice")) {
                                                                    c2 = 5;
                                                                    break;
                                                                }
                                                                c2 = 65535;
                                                                break;
                                                            default:
                                                                c2 = 65535;
                                                                break;
                                                        }
                                                        switch (c2) {
                                                            case 0:
                                                                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                                                                tL_documentAttributeSticker.alt = "";
                                                                tL_documentAttributeSticker.stickerset = new e8c();
                                                                tL_document2.attributes.add(tL_documentAttributeSticker);
                                                                TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                                                                int[] l1 = xa7.l1(frbVar2);
                                                                tL_documentAttributeImageSize.w = l1[0];
                                                                tL_documentAttributeImageSize.h = l1[1];
                                                                tL_document2.attributes.add(tL_documentAttributeImageSize);
                                                                tL_documentAttributeFilename.file_name = "sticker.webp";
                                                                try {
                                                                    if (frbVar2.thumb != null) {
                                                                        Bitmap H2 = xt5.H(new File(og4.B(4), Utilities.a(frbVar2.thumb.url) + "." + xt5.x(frbVar2.thumb.url, "webp")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                        if (H2 != null) {
                                                                            TLRPC.PhotoSize V = xt5.V(H2, 90.0f, 90.0f, 55, false);
                                                                            if (V != null) {
                                                                                tL_document2.thumbs.add(V);
                                                                                tL_document2.flags |= 1;
                                                                            }
                                                                            H2.recycle();
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (Throwable th) {
                                                                    tg4.g(th, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 1:
                                                                tL_documentAttributeFilename.file_name = "animation.gif";
                                                                if (absolutePath.endsWith("mp4")) {
                                                                    tL_document2.mime_type = "video/mp4";
                                                                    tL_document2.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                                } else {
                                                                    tL_document2.mime_type = "image/gif";
                                                                }
                                                                int i4 = z2 ? 90 : yv7.q5;
                                                                try {
                                                                    if (absolutePath.endsWith("mp4")) {
                                                                        H = vfa.q(1, absolutePath);
                                                                        if (H == null) {
                                                                            f2d f2dVar3 = frbVar2.thumb;
                                                                            if ((f2dVar3 instanceof g2d) && "video/mp4".equals(f2dVar3.mime_type)) {
                                                                                String x2 = xt5.x(frbVar2.thumb.url, null);
                                                                                H = vfa.q(1, new File(og4.B(4), Utilities.a(frbVar2.thumb.url) + (TextUtils.isEmpty(x2) ? og4.E(frbVar2.thumb.mime_type) : "." + x2)).getAbsolutePath());
                                                                            }
                                                                        }
                                                                    } else {
                                                                        float f = i4;
                                                                        H = xt5.H(absolutePath, null, f, f, true);
                                                                    }
                                                                    if (H != null) {
                                                                        float f2 = i4;
                                                                        TLRPC.PhotoSize V2 = xt5.V(H, f2, f2, i4 > 90 ? 80 : 55, false);
                                                                        if (V2 != null) {
                                                                            tL_document2.thumbs.add(V2);
                                                                            tL_document2.flags |= 1;
                                                                        }
                                                                        H.recycle();
                                                                        break;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    tg4.g(th2, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 2:
                                                                int lastIndexOf = frbVar2.content.mime_type.lastIndexOf(47);
                                                                if (lastIndexOf != -1) {
                                                                    tL_documentAttributeFilename.file_name = "file.".concat(frbVar2.content.mime_type.substring(lastIndexOf + 1));
                                                                    break;
                                                                } else {
                                                                    tL_documentAttributeFilename.file_name = "file";
                                                                    break;
                                                                }
                                                            case 3:
                                                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                                                tL_documentAttributeAudio.duration = xa7.k1(frbVar2);
                                                                tL_documentAttributeAudio.title = frbVar2.title;
                                                                int i5 = tL_documentAttributeAudio.flags;
                                                                tL_documentAttributeAudio.flags = i5 | 1;
                                                                String str4 = frbVar2.description;
                                                                if (str4 != null) {
                                                                    tL_documentAttributeAudio.performer = str4;
                                                                    tL_documentAttributeAudio.flags = i5 | 3;
                                                                }
                                                                tL_documentAttributeFilename.file_name = "audio.mp3";
                                                                tL_document2.attributes.add(tL_documentAttributeAudio);
                                                                break;
                                                            case 4:
                                                                tL_documentAttributeFilename.file_name = "video.mp4";
                                                                TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = new TLRPC.TL_documentAttributeVideo();
                                                                int[] l12 = xa7.l1(frbVar2);
                                                                tL_documentAttributeVideo.w = l12[0];
                                                                tL_documentAttributeVideo.h = l12[1];
                                                                tL_documentAttributeVideo.duration = xa7.k1(frbVar2);
                                                                tL_documentAttributeVideo.supports_streaming = true;
                                                                tL_document2.attributes.add(tL_documentAttributeVideo);
                                                                try {
                                                                    if (frbVar2.thumb != null) {
                                                                        Bitmap H3 = xt5.H(new File(og4.B(4), Utilities.a(frbVar2.thumb.url) + "." + xt5.x(frbVar2.thumb.url, "jpg")).getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                        if (H3 != null) {
                                                                            TLRPC.PhotoSize V3 = xt5.V(H3, 90.0f, 90.0f, 55, false);
                                                                            if (V3 != null) {
                                                                                tL_document2.thumbs.add(V3);
                                                                                tL_document2.flags |= 1;
                                                                            }
                                                                            H3.recycle();
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    tg4.g(th3, true);
                                                                    break;
                                                                }
                                                                break;
                                                            case 5:
                                                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                                                                tL_documentAttributeAudio2.duration = xa7.k1(frbVar2);
                                                                tL_documentAttributeAudio2.voice = true;
                                                                tL_documentAttributeFilename.file_name = "audio.ogg";
                                                                tL_document2.attributes.add(tL_documentAttributeAudio2);
                                                                break;
                                                        }
                                                        if (tL_documentAttributeFilename.file_name == null) {
                                                            tL_documentAttributeFilename.file_name = "file";
                                                        }
                                                        if (tL_document2.mime_type == null) {
                                                            tL_document2.mime_type = "application/octet-stream";
                                                        }
                                                        if (tL_document2.thumbs.isEmpty()) {
                                                            TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
                                                            int[] l13 = xa7.l1(frbVar2);
                                                            tL_photoSize.w = l13[0];
                                                            tL_photoSize.h = l13[1];
                                                            tL_photoSize.size = 0;
                                                            tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
                                                            tL_photoSize.type = "x";
                                                            tL_document2.thumbs.add(tL_photoSize);
                                                            tL_document2.flags |= 1;
                                                        }
                                                        tL_photo = null;
                                                        s0cVar = null;
                                                        zeaVar = this;
                                                        r1 = tL_document2;
                                                        break;
                                                    case 4:
                                                        if (file.exists()) {
                                                            i2 = 0;
                                                            tL_photo = vfa.B(j5Var2.a).z(absolutePath, null, false);
                                                        } else {
                                                            i2 = 0;
                                                            tL_photo = null;
                                                        }
                                                        if (tL_photo == null) {
                                                            tL_photo = new TLRPC.TL_photo();
                                                            tL_photo.date = ConnectionsManager.getInstance(j5Var2.a).getCurrentTime();
                                                            tL_photo.file_reference = new byte[i2];
                                                            TLRPC.TL_photoSize tL_photoSize2 = new TLRPC.TL_photoSize();
                                                            int[] l14 = xa7.l1(frbVar2);
                                                            tL_photoSize2.w = l14[i2];
                                                            tL_photoSize2.h = l14[1];
                                                            tL_photoSize2.size = 1;
                                                            tL_photoSize2.location = new TLRPC.TL_fileLocationUnavailable();
                                                            tL_photoSize2.type = "x";
                                                            tL_photo.sizes.add(tL_photoSize2);
                                                        }
                                                        j4 = j7;
                                                        z2 = B;
                                                        s0cVar = null;
                                                        zeaVar = this;
                                                        r1 = 0;
                                                        break;
                                                    default:
                                                        j4 = j7;
                                                        z2 = B;
                                                        tL_photo = null;
                                                        s0cVar = null;
                                                        zeaVar = this;
                                                        r1 = 0;
                                                        break;
                                                }
                                            } else {
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable unused) {
                                        return;
                                    }
                                }
                                j4 = j7;
                                z2 = B;
                                tL_photo = null;
                                r1 = 0;
                                s0cVar = null;
                                absolutePath = null;
                                zeaVar = this;
                            }
                            hashMap2 = hashMap;
                            if (hashMap2 != null && (f2dVar = frbVar2.content) != null) {
                                hashMap2.put("originalPath", f2dVar.url);
                            }
                            bitmapArr = new Bitmap[1];
                            final s0c s0cVar2 = s0cVar;
                            String[] strArr2 = new String[1];
                            if (z2 && r1 != 0) {
                                for (i3 = 0; i3 < r1.attributes.size(); i3++) {
                                    if (r1.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                                        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo2 = (TLRPC.TL_documentAttributeVideo) r1.attributes.get(i3);
                                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                                        tL_documentAttributeVideo_layer159.flags = tL_documentAttributeVideo2.flags;
                                        tL_documentAttributeVideo_layer159.round_message = tL_documentAttributeVideo2.round_message;
                                        tL_documentAttributeVideo_layer159.supports_streaming = tL_documentAttributeVideo2.supports_streaming;
                                        tL_documentAttributeVideo_layer159.duration = tL_documentAttributeVideo2.duration;
                                        tL_documentAttributeVideo_layer159.w = tL_documentAttributeVideo2.w;
                                        tL_documentAttributeVideo_layer159.h = tL_documentAttributeVideo2.h;
                                        r1.attributes.set(i3, tL_documentAttributeVideo_layer159);
                                    }
                                }
                            }
                            if (xa7.F3(r1, false)) {
                                tL_document = r1;
                                strArr = strArr2;
                                j5 = 0;
                                p5cVar = null;
                            } else {
                                TLRPC.PhotoSize y = og4.y(r1.thumbs, yv7.q5, false, null, false);
                                og4.I(j5Var2.a);
                                File L = og4.L(r1);
                                if (L.exists()) {
                                    z3 = true;
                                } else {
                                    og4.I(j5Var2.a);
                                    z3 = true;
                                    L = og4.M(r1, null, true, true);
                                }
                                String absolutePath2 = L.getAbsolutePath();
                                boolean z4 = z3;
                                p5cVar = null;
                                tL_document = r1;
                                strArr = strArr2;
                                j5 = 0;
                                vfa.v(j5Var2, z2, tL_document, absolutePath2, null, 0L, false);
                                strArr[0] = vfa.C(j5Var2, y, bitmapArr, z4, z4);
                            }
                            if (fj3.B(j4)) {
                                j6 = j4;
                                p5cVar2 = gj7.w1(j5Var2.a).n1(j6);
                            } else {
                                j6 = j4;
                                p5cVar2 = p5cVar;
                            }
                            final TLRPC.TL_photo tL_photo2 = tL_photo;
                            if (p5cVar2 != null || p5cVar2.user_id == j5) {
                                bitmapArr2 = bitmapArr;
                            } else {
                                bitmapArr2 = bitmapArr;
                                if (gj7.w1(j5Var2.a).c2(p5cVar2.user_id) != null && gj7.w1(j5Var2.a).c2(p5cVar2.user_id).voice_messages_forbidden && tL_document != null) {
                                    boolean d5 = xa7.d5(tL_document);
                                    e eVar2 = eVar;
                                    if (d5) {
                                        nm.h3(new q09(eVar2, (byte) 5));
                                        return;
                                    } else if (xa7.u4(tL_document)) {
                                        nm.h3(new q09(eVar2, (byte) 6));
                                        return;
                                    }
                                }
                            }
                            final xa7 xa7Var3 = xa7Var;
                            final Bitmap[] bitmapArr3 = bitmapArr2;
                            final xa7 xa7Var4 = xa7Var2;
                            final long j8 = j6;
                            final boolean z5 = z;
                            final int i6 = i;
                            final TLRPC.TL_document tL_document3 = tL_document;
                            final fda fdaVar2 = fdaVar;
                            final TL_stories.StoryItem storyItem2 = storyItem;
                            final pv1 pv1Var2 = pv1Var;
                            final long j9 = j2;
                            final long j10 = j3;
                            final String[] strArr3 = strArr;
                            nm.h3(new Runnable() { // from class: cfa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    tfa tfaVar;
                                    TLRPC.TL_document tL_document4 = TLRPC.TL_document.this;
                                    long j11 = j8;
                                    xa7 xa7Var5 = xa7Var3;
                                    xa7 xa7Var6 = xa7Var4;
                                    frb frbVar3 = frbVar2;
                                    HashMap hashMap3 = hashMap2;
                                    boolean z6 = z5;
                                    int i7 = i6;
                                    if (tL_document4 != null) {
                                        Bitmap[] bitmapArr4 = bitmapArr3;
                                        if (bitmapArr4[0] != null) {
                                            String[] strArr4 = strArr3;
                                            if (strArr4[0] != null) {
                                                xt5.z().L(new BitmapDrawable(bitmapArr4[0]), strArr4[0], false);
                                            }
                                        }
                                        tqb tqbVar2 = frbVar3.send_message;
                                        tfaVar = tfa.g(tL_document4, null, absolutePath, j11, xa7Var5, xa7Var6, tqbVar2.message, tqbVar2.entities, tqbVar2.reply_markup, hashMap3, z6, i7, 0, 0, frbVar3, null, false);
                                        if (frbVar3.transcribed && (xa7.d5(tL_document4) || xa7.u4(tL_document4))) {
                                            tfaVar.M = true;
                                            tfaVar.N = frbVar3.transcription_timestamps;
                                        }
                                    } else {
                                        TLRPC.TL_photo tL_photo3 = tL_photo2;
                                        tfaVar = null;
                                        if (tL_photo3 != null) {
                                            f2d f2dVar4 = frbVar3.content;
                                            String str5 = f2dVar4 != null ? f2dVar4.url : null;
                                            tqb tqbVar3 = frbVar3.send_message;
                                            tfaVar = tfa.d(null, tqbVar3.message, null, tL_photo3, null, null, null, null, null, null, j11, str5, xa7Var5, xa7Var6, null, true, null, tqbVar3.entities, tqbVar3.reply_markup, hashMap3, z6, i7, 0, 0, frbVar3, null, false, false);
                                        } else {
                                            s0c s0cVar3 = s0cVar2;
                                            if (s0cVar3 != null) {
                                                tfaVar = tfa.d(null, null, null, null, null, null, null, s0cVar3, null, null, j11, null, xa7Var5, xa7Var6, null, true, null, null, frbVar3.send_message.reply_markup, hashMap3, z6, i7, 0, 0, null, null, false, false);
                                            }
                                        }
                                    }
                                    if (tfaVar != null) {
                                        tfaVar.K = fdaVar2;
                                        tfaVar.H = storyItem2;
                                        tfaVar.J = pv1Var2;
                                        tfaVar.S = j9;
                                        tfaVar.T = j10;
                                        vfa.B(j5Var2.a).q0(tfaVar);
                                    }
                                }
                            });
                        }
                        if (B) {
                            return;
                        }
                        s0c s0cVar3 = new s0c();
                        s0cVar3.title = frbVar2.title;
                        s0cVar3.description = frbVar2.description;
                        s0cVar3.short_name = frbVar2.id;
                        TLRPC.Photo photo2 = frbVar2.photo;
                        s0cVar3.photo = photo2;
                        if (photo2 == null) {
                            s0cVar3.photo = new TLRPC.TL_photoEmpty();
                        }
                        TLRPC.Document document2 = frbVar2.document;
                        if (document2 instanceof TLRPC.TL_document) {
                            s0cVar3.document = document2;
                            s0cVar3.flags |= 1;
                        }
                        s0cVar = s0cVar3;
                        j4 = j7;
                        z2 = B;
                        tL_photo = null;
                        absolutePath = null;
                        zeaVar = this;
                        r1 = absolutePath;
                        hashMap2 = hashMap;
                        if (hashMap2 != null) {
                            hashMap2.put("originalPath", f2dVar.url);
                        }
                        bitmapArr = new Bitmap[1];
                        final s0c s0cVar22 = s0cVar;
                        String[] strArr22 = new String[1];
                        if (z2) {
                            while (i3 < r1.attributes.size()) {
                            }
                        }
                        if (xa7.F3(r1, false)) {
                        }
                        if (fj3.B(j4)) {
                        }
                        final TLRPC.TL_photo tL_photo22 = tL_photo;
                        if (p5cVar2 != null) {
                        }
                        bitmapArr2 = bitmapArr;
                        final xa7 xa7Var32 = xa7Var;
                        final Bitmap[] bitmapArr32 = bitmapArr2;
                        final xa7 xa7Var42 = xa7Var2;
                        final long j82 = j6;
                        final boolean z52 = z;
                        final int i62 = i;
                        final TLRPC.TL_document tL_document32 = tL_document;
                        final fda fdaVar22 = fdaVar;
                        final TL_stories.StoryItem storyItem22 = storyItem;
                        final pv1 pv1Var22 = pv1Var;
                        final long j92 = j2;
                        final long j102 = j3;
                        final String[] strArr32 = strArr;
                        nm.h3(new Runnable() { // from class: cfa
                            @Override // java.lang.Runnable
                            public final void run() {
                                tfa tfaVar;
                                TLRPC.TL_document tL_document4 = TLRPC.TL_document.this;
                                long j11 = j82;
                                xa7 xa7Var5 = xa7Var32;
                                xa7 xa7Var6 = xa7Var42;
                                frb frbVar3 = frbVar2;
                                HashMap hashMap3 = hashMap2;
                                boolean z6 = z52;
                                int i7 = i62;
                                if (tL_document4 != null) {
                                    Bitmap[] bitmapArr4 = bitmapArr32;
                                    if (bitmapArr4[0] != null) {
                                        String[] strArr4 = strArr32;
                                        if (strArr4[0] != null) {
                                            xt5.z().L(new BitmapDrawable(bitmapArr4[0]), strArr4[0], false);
                                        }
                                    }
                                    tqb tqbVar2 = frbVar3.send_message;
                                    tfaVar = tfa.g(tL_document4, null, absolutePath, j11, xa7Var5, xa7Var6, tqbVar2.message, tqbVar2.entities, tqbVar2.reply_markup, hashMap3, z6, i7, 0, 0, frbVar3, null, false);
                                    if (frbVar3.transcribed && (xa7.d5(tL_document4) || xa7.u4(tL_document4))) {
                                        tfaVar.M = true;
                                        tfaVar.N = frbVar3.transcription_timestamps;
                                    }
                                } else {
                                    TLRPC.TL_photo tL_photo3 = tL_photo22;
                                    tfaVar = null;
                                    if (tL_photo3 != null) {
                                        f2d f2dVar4 = frbVar3.content;
                                        String str5 = f2dVar4 != null ? f2dVar4.url : null;
                                        tqb tqbVar3 = frbVar3.send_message;
                                        tfaVar = tfa.d(null, tqbVar3.message, null, tL_photo3, null, null, null, null, null, null, j11, str5, xa7Var5, xa7Var6, null, true, null, tqbVar3.entities, tqbVar3.reply_markup, hashMap3, z6, i7, 0, 0, frbVar3, null, false, false);
                                    } else {
                                        s0c s0cVar32 = s0cVar22;
                                        if (s0cVar32 != null) {
                                            tfaVar = tfa.d(null, null, null, null, null, null, null, s0cVar32, null, null, j11, null, xa7Var5, xa7Var6, null, true, null, null, frbVar3.send_message.reply_markup, hashMap3, z6, i7, 0, 0, null, null, false, false);
                                        }
                                    }
                                }
                                if (tfaVar != null) {
                                    tfaVar.K = fdaVar22;
                                    tfaVar.H = storyItem22;
                                    tfaVar.J = pv1Var22;
                                    tfaVar.S = j92;
                                    tfaVar.T = j102;
                                    vfa.B(j5Var2.a).q0(tfaVar);
                                }
                            }
                        });
                    }
                }).run();
                return;
            }
            if (tqbVar instanceof drb) {
                if (fj3.B(j)) {
                    for (int i2 = 0; i2 < frbVar.send_message.entities.size(); i2++) {
                        TLRPC.MessageEntity messageEntity = frbVar.send_message.entities.get(i2);
                        if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                            p2dVar = new p2d();
                            String str = frbVar.send_message.message;
                            int i3 = messageEntity.offset;
                            p2dVar.url = str.substring(i3, messageEntity.length + i3);
                            break;
                        }
                    }
                }
                p2dVar = null;
                p2d p2dVar2 = p2dVar;
                tqb tqbVar2 = frbVar.send_message;
                tfa c = tfa.c(tqbVar2.message, j, xa7Var, xa7Var2, p2dVar2, !tqbVar2.no_webpage, tqbVar2.entities, tqbVar2.reply_markup, hashMap, z, i, 0, null, false);
                c.K = fdaVar;
                c.J = pv1Var;
                c.S = j2;
                c.T = j3;
                B(j5Var.a).q0(c);
                return;
            }
            if (tqbVar instanceof crb) {
                ylc ylcVar = tqbVar.rich_message;
                tfa d = tfa.d(null, null, null, null, null, null, null, null, null, null, j, null, xa7Var, xa7Var2, null, true, null, null, tqbVar.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                d.a0 = ylcVar;
                d.K = fdaVar;
                d.J = pv1Var;
                d.S = j2;
                d.T = j3;
                B(j5Var.a).q0(d);
                return;
            }
            if (tqbVar instanceof erb) {
                erb erbVar = (erb) tqbVar;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
                tL_messageMediaWidget.width = erbVar.width;
                tL_messageMediaWidget.height = erbVar.height;
                tL_messageMediaWidget.payload = erbVar.payload;
                tL_messageMediaWidget.public_data = erbVar.public_data;
                tL_messageMediaWidget.public_data_hash = erbVar.public_data_hash;
                tL_messageMediaWidget.chat_data = erbVar.chat_data;
                tL_messageMediaWidget.widget_id = erbVar.widget_id;
                tfa e2 = tfa.e(tL_messageMediaWidget, j, xa7Var, xa7Var2, frbVar.send_message.reply_markup, hashMap, z, i);
                e2.b = erbVar.message;
                e2.w = erbVar.entities;
                e2.L = erbVar.invert_media;
                e2.K = fdaVar;
                e2.J = pv1Var;
                e2.S = j2;
                e2.T = j3;
                B(j5Var.a).q0(e2);
                return;
            }
            if (tqbVar instanceof arb) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                tqb tqbVar3 = frbVar.send_message;
                tL_messageMediaVenue.geo = tqbVar3.geo;
                tL_messageMediaVenue.address = tqbVar3.address;
                tL_messageMediaVenue.title = tqbVar3.title;
                tL_messageMediaVenue.provider = tqbVar3.provider;
                String str2 = tqbVar3.venue_type;
                tL_messageMediaVenue.venue_id = str2;
                tL_messageMediaVenue.venue_type = str2;
                if (str2 == null) {
                    tL_messageMediaVenue.venue_type = "";
                }
                tfa e3 = tfa.e(tL_messageMediaVenue, j, xa7Var, xa7Var2, tqbVar3.reply_markup, hashMap, z, i);
                e3.K = fdaVar;
                e3.J = pv1Var;
                e3.S = j2;
                e3.T = j3;
                B(j5Var.a).q0(e3);
                return;
            }
            if (tqbVar instanceof wqb) {
                if (tqbVar.period == 0 && tqbVar.proximity_notification_radius == 0) {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tqb tqbVar4 = frbVar.send_message;
                    tL_messageMediaGeo.geo = tqbVar4.geo;
                    tL_messageMediaGeo.heading = tqbVar4.heading;
                    e = tfa.e(tL_messageMediaGeo, j, xa7Var, xa7Var2, tqbVar4.reply_markup, hashMap, z, i);
                } else {
                    TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                    tqb tqbVar5 = frbVar.send_message;
                    int i4 = tqbVar5.period;
                    if (i4 == 0) {
                        i4 = 900;
                    }
                    tL_messageMediaGeoLive.period = i4;
                    tL_messageMediaGeoLive.geo = tqbVar5.geo;
                    tL_messageMediaGeoLive.heading = tqbVar5.heading;
                    tL_messageMediaGeoLive.proximity_notification_radius = tqbVar5.proximity_notification_radius;
                    e = tfa.e(tL_messageMediaGeoLive, j, xa7Var, xa7Var2, tqbVar5.reply_markup, hashMap, z, i);
                }
                e.K = fdaVar;
                e.J = pv1Var;
                e.S = j2;
                e.T = j3;
                B(j5Var.a).q0(e);
                return;
            }
            if (tqbVar instanceof vqb) {
                y0d y0dVar = new y0d();
                tqb tqbVar6 = frbVar.send_message;
                y0dVar.phone = tqbVar6.phone_number;
                y0dVar.first_name = tqbVar6.first_name;
                y0dVar.last_name = tqbVar6.last_name;
                wlc wlcVar = new wlc();
                wlcVar.text = frbVar.send_message.vcard;
                wlcVar.platform = "";
                wlcVar.reason = "";
                y0dVar.restriction_reason.add(wlcVar);
                tfa b = tfa.b(y0dVar, j, xa7Var, xa7Var2, frbVar.send_message.reply_markup, hashMap, z, i, 0);
                b.K = fdaVar;
                b.J = pv1Var;
                b.S = j2;
                b.T = j3;
                B(j5Var.a).q0(b);
                return;
            }
            if (!(tqbVar instanceof zqb)) {
                if (tqbVar instanceof brb) {
                    p2d p2dVar3 = new p2d();
                    p2dVar3.url = ((brb) tqbVar).url;
                    tqb tqbVar7 = frbVar.send_message;
                    tfa c2 = tfa.c(tqbVar7.message, j, xa7Var, xa7Var2, p2dVar3, !tqbVar7.no_webpage, tqbVar7.entities, tqbVar7.reply_markup, hashMap, z, i, 0, null, false);
                    c2.K = fdaVar;
                    c2.J = pv1Var;
                    c2.S = j2;
                    c2.T = j3;
                    c2.L = frbVar.send_message.invert_media;
                    B(j5Var.a).q0(c2);
                    return;
                }
                return;
            }
            if (fj3.B(j)) {
                return;
            }
            zqb zqbVar = (zqb) frbVar.send_message;
            TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
            tL_messageMediaInvoice.shipping_address_requested = zqbVar.shipping_address_requested;
            tL_messageMediaInvoice.test = zqbVar.test;
            tL_messageMediaInvoice.title = zqbVar.title;
            tL_messageMediaInvoice.description = zqbVar.description;
            f2d f2dVar = zqbVar.photo;
            if (f2dVar != null) {
                tL_messageMediaInvoice.webPhoto = f2dVar;
                tL_messageMediaInvoice.flags |= 1;
            }
            tL_messageMediaInvoice.currency = zqbVar.currency;
            tL_messageMediaInvoice.total_amount = zqbVar.total_amount;
            tL_messageMediaInvoice.start_param = "";
            tfa d2 = tfa.d(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, xa7Var, xa7Var2, null, true, null, null, frbVar.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
            d2.K = fdaVar;
            d2.J = pv1Var;
            d2.S = j2;
            d2.T = j3;
            B(j5Var.a).q0(d2);
        }
    }

    public static void S(j5 j5Var, String str, String str2, Uri uri, String str3, String str4, long j, xa7 xa7Var, xa7 xa7Var2, TL_stories.StoryItem storyItem, pv1 pv1Var, boolean z, mk4 mk4Var, fda fdaVar) {
        ArrayList arrayList;
        if ((str == null || str2 == null) && uri == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (uri != null) {
            arrayList = new ArrayList();
            arrayList.add(uri);
        } else {
            arrayList = null;
        }
        ArrayList arrayList4 = arrayList;
        if (str != null) {
            arrayList2.add(str);
            arrayList3.add(str2);
        }
        U(0, j, 0L, 0L, 0L, j5Var, pv1Var, mk4Var, xa7Var, xa7Var2, null, null, null, fdaVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, storyItem, z, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:284|285|(7:287|288|289|290|291|292|293)(1:340)|(3:303|304|(3:306|307|(5:309|296|297|298|299)))|295|296|297|298|299) */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x01f5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x01f6, code lost:
    
        r29 = r3;
        tg4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x056c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x022d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x023f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:339:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02e0 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int T(j5 j5Var, String str, String str2, Uri uri, String str3, final long j, final xa7 xa7Var, final xa7 xa7Var2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final ArrayList arrayList, final xa7 xa7Var3, long[] jArr, boolean z, CharSequence charSequence, final boolean z2, int i, Integer[] numArr, boolean z3, final fda fdaVar, final long j2, final boolean z4, final long j3, final long j4, final hd7 hd7Var, final wq8 wq8Var, final int i2) {
        MimeTypeMap mimeTypeMap;
        int i3;
        int i4;
        long j5;
        int i5;
        final String str4;
        String str5;
        int i6;
        File file;
        String str6;
        String lowerCase;
        String str7;
        Object obj;
        Object obj2;
        File file2;
        h20 a;
        Bitmap bitmap;
        String str8;
        String str9;
        int i7;
        Bitmap bitmap2;
        String str10;
        boolean z5;
        String str11;
        int i8;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        boolean z6;
        String str12;
        Integer num;
        long j6;
        Object obj3;
        Object obj4;
        Bitmap bitmap3;
        boolean z7;
        int i9;
        String str13;
        String str14;
        MimeTypeMap mimeTypeMap2;
        Object obj5;
        String str15;
        TLRPC.TL_document tL_document;
        boolean z8;
        String str16;
        String str17;
        final HashMap hashMap;
        String str18;
        final String str19;
        int i10;
        Integer num2;
        final j5 j5Var2;
        final int i11;
        boolean z9;
        int i12;
        BitmapFactory.Options options;
        int i13;
        int i14;
        TLRPC.PhotoSize X;
        Bitmap H;
        String str20;
        int i15;
        String str21;
        TLRPC.TL_document tL_document2;
        String str22;
        String str23;
        String sb;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        Bitmap bitmap4;
        boolean z10;
        MediaMetadataRetriever mediaMetadataRetriever2;
        String str24;
        Throwable th2;
        String str25;
        boolean z11;
        long j7;
        int i16;
        boolean z12;
        j5 j5Var3 = j5Var;
        String str26 = str;
        String str27 = str2;
        long j8 = wq8Var != null ? wq8Var.c : 0L;
        if (((str26 == null || str26.length() == 0) && uri == null) || ((uri != null && nm.K1(uri, 0)) || (str26 != null && nm.K1(Uri.fromFile(new File(str26)), 0)))) {
            return 1;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        if (uri != null && str26 == null) {
            try {
                AssetFileDescriptor openAssetFileDescriptor = a.b.getContentResolver().openAssetFileDescriptor(uri, "r", null);
                if (openAssetFileDescriptor != null) {
                    try {
                        j7 = openAssetFileDescriptor.getLength();
                    } catch (Exception e) {
                        e = e;
                        mimeTypeMap = singleton;
                        i3 = 2;
                        z11 = 1;
                        j7 = 0;
                        j5 = 0;
                        tg4.g(e, z11);
                        i16 = z11;
                        if (og4.o(j5Var3.a, j7)) {
                        }
                        return i3;
                    }
                } else {
                    j7 = 0;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    mimeTypeMap = singleton;
                    i3 = 2;
                }
                try {
                    mimeTypeMap = singleton;
                    i3 = 2;
                    z11 = 1;
                    i16 = 1;
                    j5 = 0;
                    try {
                        Cursor query = a.b.getContentResolver().query(uri, new String[]{"_size"}, null, null, null);
                        int columnIndex = query.getColumnIndex("_size");
                        query.moveToFirst();
                        j7 = query.getLong(columnIndex);
                        query.close();
                    } catch (Exception e3) {
                        e = e3;
                        tg4.g(e, z11);
                        i16 = z11;
                        if (og4.o(j5Var3.a, j7)) {
                        }
                        return i3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    i3 = 2;
                    mimeTypeMap = singleton;
                    z11 = 1;
                    j5 = 0;
                    tg4.g(e, z11);
                    i16 = z11;
                    if (og4.o(j5Var3.a, j7)) {
                    }
                    return i3;
                }
            } catch (Exception e5) {
                e = e5;
                mimeTypeMap = singleton;
                i3 = 2;
                z11 = 1;
                j5 = 0;
                j7 = 0;
            }
            if (og4.o(j5Var3.a, j7)) {
                str5 = str3 != null ? mimeTypeMap.getExtensionFromMimeType(str3) : null;
                if (str5 == null) {
                    str5 = "txt";
                    z12 = false;
                } else {
                    z12 = i16 == true ? 1 : 0;
                }
                str26 = MediaController.o(-1L, uri, str5);
                i4 = i16;
                i5 = i16;
                if (str26 != null) {
                    if (z12) {
                        str4 = str26;
                        i6 = i16;
                        file = new File(str4);
                        i5 = i6;
                        if (file.exists()) {
                            i5 = i6;
                            if (file.length() != j5) {
                                if (og4.o(j5Var3.a, file.length())) {
                                    boolean B = fj3.B(j);
                                    String name = file.getName();
                                    if (str5 == null) {
                                        int lastIndexOf = str4.lastIndexOf(46);
                                        if (lastIndexOf == -1) {
                                            str6 = "";
                                            lowerCase = str6.toLowerCase();
                                            if (lowerCase.equals("mp3") && !lowerCase.equals("m4a")) {
                                                if (lowerCase.equals("opus") || lowerCase.equals("ogg") || lowerCase.equals("flac")) {
                                                    str7 = name;
                                                    try {
                                                        MediaMetadataRetriever mediaMetadataRetriever3 = new MediaMetadataRetriever();
                                                        try {
                                                            try {
                                                                mediaMetadataRetriever3.setDataSource(file.getAbsolutePath());
                                                                if (mediaMetadataRetriever3.extractMetadata(9) != null) {
                                                                    obj2 = "opus";
                                                                    file2 = file;
                                                                    try {
                                                                        try {
                                                                            i7 = (int) Math.ceil(Long.parseLong(r0) / 1000.0f);
                                                                            try {
                                                                                str10 = mediaMetadataRetriever3.extractMetadata(7);
                                                                                obj = "flac";
                                                                                try {
                                                                                    str25 = mediaMetadataRetriever3.extractMetadata(2);
                                                                                } catch (Exception e6) {
                                                                                    e = e6;
                                                                                    mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                                    bitmap4 = null;
                                                                                    z10 = true;
                                                                                    str24 = null;
                                                                                    tg4.g(e, z10);
                                                                                    if (mediaMetadataRetriever2 != null) {
                                                                                    }
                                                                                    bitmap2 = bitmap4;
                                                                                    str8 = str24;
                                                                                    z5 = false;
                                                                                    if (i7 != 0) {
                                                                                    }
                                                                                    if (str27 != null) {
                                                                                    }
                                                                                    z6 = false;
                                                                                    if (wq8Var == null) {
                                                                                    }
                                                                                    if (z6) {
                                                                                    }
                                                                                    str12 = str27;
                                                                                    num = 0;
                                                                                    j6 = j8;
                                                                                    obj3 = obj2;
                                                                                    obj4 = obj;
                                                                                    bitmap3 = bitmap2;
                                                                                    z7 = B;
                                                                                    i9 = -1;
                                                                                    str13 = str7;
                                                                                    str14 = "";
                                                                                    mimeTypeMap2 = mimeTypeMap;
                                                                                    obj5 = "mp3";
                                                                                    str15 = null;
                                                                                    tL_document = null;
                                                                                    if (tL_document != null) {
                                                                                    }
                                                                                    str17 = str14;
                                                                                    if (charSequence != null) {
                                                                                    }
                                                                                    hashMap = new HashMap();
                                                                                    str18 = str12;
                                                                                    if (str18 != null) {
                                                                                    }
                                                                                    if (z3) {
                                                                                    }
                                                                                    if (str16 != null) {
                                                                                    }
                                                                                    int i17 = 0;
                                                                                    if (numArr != null) {
                                                                                    }
                                                                                    if (z8) {
                                                                                    }
                                                                                    j5Var2 = j5Var;
                                                                                    i11 = i;
                                                                                    if (j6 != 0) {
                                                                                    }
                                                                                    final TLRPC.TL_document tL_document3 = tL_document;
                                                                                    int i18 = i17;
                                                                                    nm.h3(new Runnable() { // from class: jea
                                                                                        @Override // java.lang.Runnable
                                                                                        public final void run() {
                                                                                            xa7 xa7Var4 = xa7.this;
                                                                                            j5 j5Var4 = j5Var2;
                                                                                            TLRPC.TL_document tL_document4 = tL_document3;
                                                                                            String str28 = str4;
                                                                                            HashMap hashMap2 = hashMap;
                                                                                            String str29 = str19;
                                                                                            if (xa7Var4 != null) {
                                                                                                vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                                return;
                                                                                            }
                                                                                            tfa g = tfa.g(tL_document4, null, str28, j, xa7Var, xa7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                            g.H = storyItem;
                                                                                            g.J = pv1Var;
                                                                                            g.K = fdaVar;
                                                                                            g.Q = j2;
                                                                                            g.L = z4;
                                                                                            g.S = j3;
                                                                                            g.T = j4;
                                                                                            g.V = hd7Var;
                                                                                            g.k = i2;
                                                                                            g.j = wq8Var;
                                                                                            vfa.B(j5Var4.a).q0(g);
                                                                                        }
                                                                                    });
                                                                                    return i18;
                                                                                }
                                                                            } catch (Exception e7) {
                                                                                e = e7;
                                                                                obj = "flac";
                                                                                mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                                bitmap4 = null;
                                                                                z10 = true;
                                                                                str10 = null;
                                                                                str24 = null;
                                                                                tg4.g(e, z10);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                }
                                                                                bitmap2 = bitmap4;
                                                                                str8 = str24;
                                                                                z5 = false;
                                                                                if (i7 != 0) {
                                                                                }
                                                                                if (str27 != null) {
                                                                                }
                                                                                z6 = false;
                                                                                if (wq8Var == null) {
                                                                                }
                                                                                if (z6) {
                                                                                }
                                                                                str12 = str27;
                                                                                num = 0;
                                                                                j6 = j8;
                                                                                obj3 = obj2;
                                                                                obj4 = obj;
                                                                                bitmap3 = bitmap2;
                                                                                z7 = B;
                                                                                i9 = -1;
                                                                                str13 = str7;
                                                                                str14 = "";
                                                                                mimeTypeMap2 = mimeTypeMap;
                                                                                obj5 = "mp3";
                                                                                str15 = null;
                                                                                tL_document = null;
                                                                                if (tL_document != null) {
                                                                                }
                                                                                str17 = str14;
                                                                                if (charSequence != null) {
                                                                                }
                                                                                hashMap = new HashMap();
                                                                                str18 = str12;
                                                                                if (str18 != null) {
                                                                                }
                                                                                if (z3) {
                                                                                }
                                                                                if (str16 != null) {
                                                                                }
                                                                                int i172 = 0;
                                                                                if (numArr != null) {
                                                                                }
                                                                                if (z8) {
                                                                                }
                                                                                j5Var2 = j5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document32 = tL_document;
                                                                                int i182 = i172;
                                                                                nm.h3(new Runnable() { // from class: jea
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        xa7 xa7Var4 = xa7.this;
                                                                                        j5 j5Var4 = j5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document32;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (xa7Var4 != null) {
                                                                                            vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        tfa g = tfa.g(tL_document4, null, str28, j, xa7Var, xa7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        g.H = storyItem;
                                                                                        g.J = pv1Var;
                                                                                        g.K = fdaVar;
                                                                                        g.Q = j2;
                                                                                        g.L = z4;
                                                                                        g.S = j3;
                                                                                        g.T = j4;
                                                                                        g.V = hd7Var;
                                                                                        g.k = i2;
                                                                                        g.j = wq8Var;
                                                                                        vfa.B(j5Var4.a).q0(g);
                                                                                    }
                                                                                });
                                                                                return i182;
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            mediaMetadataRetriever = mediaMetadataRetriever3;
                                                                            if (mediaMetadataRetriever == null) {
                                                                                throw th;
                                                                            }
                                                                            try {
                                                                                mediaMetadataRetriever.release();
                                                                                throw th;
                                                                            } catch (Exception e8) {
                                                                                tg4.g(e8, true);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } catch (Exception e9) {
                                                                        e = e9;
                                                                        obj = "flac";
                                                                        mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                        bitmap4 = null;
                                                                        z10 = true;
                                                                        i7 = 0;
                                                                        str10 = null;
                                                                        str24 = null;
                                                                        tg4.g(e, z10);
                                                                        if (mediaMetadataRetriever2 != null) {
                                                                        }
                                                                        bitmap2 = bitmap4;
                                                                        str8 = str24;
                                                                        z5 = false;
                                                                        if (i7 != 0) {
                                                                        }
                                                                        if (str27 != null) {
                                                                        }
                                                                        z6 = false;
                                                                        if (wq8Var == null) {
                                                                        }
                                                                        if (z6) {
                                                                        }
                                                                        str12 = str27;
                                                                        num = 0;
                                                                        j6 = j8;
                                                                        obj3 = obj2;
                                                                        obj4 = obj;
                                                                        bitmap3 = bitmap2;
                                                                        z7 = B;
                                                                        i9 = -1;
                                                                        str13 = str7;
                                                                        str14 = "";
                                                                        mimeTypeMap2 = mimeTypeMap;
                                                                        obj5 = "mp3";
                                                                        str15 = null;
                                                                        tL_document = null;
                                                                        if (tL_document != null) {
                                                                        }
                                                                        str17 = str14;
                                                                        if (charSequence != null) {
                                                                        }
                                                                        hashMap = new HashMap();
                                                                        str18 = str12;
                                                                        if (str18 != null) {
                                                                        }
                                                                        if (z3) {
                                                                        }
                                                                        if (str16 != null) {
                                                                        }
                                                                        int i1722 = 0;
                                                                        if (numArr != null) {
                                                                        }
                                                                        if (z8) {
                                                                        }
                                                                        j5Var2 = j5Var;
                                                                        i11 = i;
                                                                        if (j6 != 0) {
                                                                        }
                                                                        final TLRPC.TL_document tL_document322 = tL_document;
                                                                        int i1822 = i1722;
                                                                        nm.h3(new Runnable() { // from class: jea
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                xa7 xa7Var4 = xa7.this;
                                                                                j5 j5Var4 = j5Var2;
                                                                                TLRPC.TL_document tL_document4 = tL_document322;
                                                                                String str28 = str4;
                                                                                HashMap hashMap2 = hashMap;
                                                                                String str29 = str19;
                                                                                if (xa7Var4 != null) {
                                                                                    vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                    return;
                                                                                }
                                                                                tfa g = tfa.g(tL_document4, null, str28, j, xa7Var, xa7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                g.H = storyItem;
                                                                                g.J = pv1Var;
                                                                                g.K = fdaVar;
                                                                                g.Q = j2;
                                                                                g.L = z4;
                                                                                g.S = j3;
                                                                                g.T = j4;
                                                                                g.V = hd7Var;
                                                                                g.k = i2;
                                                                                g.j = wq8Var;
                                                                                vfa.B(j5Var4.a).q0(g);
                                                                            }
                                                                        });
                                                                        return i1822;
                                                                    }
                                                                } else {
                                                                    obj = "flac";
                                                                    obj2 = "opus";
                                                                    file2 = file;
                                                                    str25 = null;
                                                                    i7 = 0;
                                                                    str10 = null;
                                                                }
                                                                try {
                                                                    byte[] embeddedPicture = mediaMetadataRetriever3.getEmbeddedPicture();
                                                                    if (embeddedPicture != null) {
                                                                        mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                        try {
                                                                            try {
                                                                                str24 = str25;
                                                                            } catch (Exception e10) {
                                                                                e = e10;
                                                                                str24 = str25;
                                                                                bitmap4 = null;
                                                                                z10 = true;
                                                                                tg4.g(e, z10);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                    try {
                                                                                        mediaMetadataRetriever2.release();
                                                                                    } catch (Exception e11) {
                                                                                        tg4.g(e11, z10);
                                                                                    }
                                                                                }
                                                                                bitmap2 = bitmap4;
                                                                                str8 = str24;
                                                                                z5 = false;
                                                                                if (i7 != 0) {
                                                                                }
                                                                                if (str27 != null) {
                                                                                }
                                                                                z6 = false;
                                                                                if (wq8Var == null) {
                                                                                }
                                                                                if (z6) {
                                                                                }
                                                                                str12 = str27;
                                                                                num = 0;
                                                                                j6 = j8;
                                                                                obj3 = obj2;
                                                                                obj4 = obj;
                                                                                bitmap3 = bitmap2;
                                                                                z7 = B;
                                                                                i9 = -1;
                                                                                str13 = str7;
                                                                                str14 = "";
                                                                                mimeTypeMap2 = mimeTypeMap;
                                                                                obj5 = "mp3";
                                                                                str15 = null;
                                                                                tL_document = null;
                                                                                if (tL_document != null) {
                                                                                }
                                                                                str17 = str14;
                                                                                if (charSequence != null) {
                                                                                }
                                                                                hashMap = new HashMap();
                                                                                str18 = str12;
                                                                                if (str18 != null) {
                                                                                }
                                                                                if (z3) {
                                                                                }
                                                                                if (str16 != null) {
                                                                                }
                                                                                int i17222 = 0;
                                                                                if (numArr != null) {
                                                                                }
                                                                                if (z8) {
                                                                                }
                                                                                j5Var2 = j5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document3222 = tL_document;
                                                                                int i18222 = i17222;
                                                                                nm.h3(new Runnable() { // from class: jea
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        xa7 xa7Var4 = xa7.this;
                                                                                        j5 j5Var4 = j5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document3222;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (xa7Var4 != null) {
                                                                                            vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        tfa g = tfa.g(tL_document4, null, str28, j, xa7Var, xa7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        g.H = storyItem;
                                                                                        g.J = pv1Var;
                                                                                        g.K = fdaVar;
                                                                                        g.Q = j2;
                                                                                        g.L = z4;
                                                                                        g.S = j3;
                                                                                        g.T = j4;
                                                                                        g.V = hd7Var;
                                                                                        g.k = i2;
                                                                                        g.j = wq8Var;
                                                                                        vfa.B(j5Var4.a).q0(g);
                                                                                    }
                                                                                });
                                                                                return i18222;
                                                                            }
                                                                            try {
                                                                                bitmap4 = BitmapFactory.decodeByteArray(embeddedPicture, 0, embeddedPicture.length);
                                                                            } catch (Exception e12) {
                                                                                e = e12;
                                                                                bitmap4 = null;
                                                                                z10 = true;
                                                                                tg4.g(e, z10);
                                                                                if (mediaMetadataRetriever2 != null) {
                                                                                }
                                                                                bitmap2 = bitmap4;
                                                                                str8 = str24;
                                                                                z5 = false;
                                                                                if (i7 != 0) {
                                                                                }
                                                                                if (str27 != null) {
                                                                                }
                                                                                z6 = false;
                                                                                if (wq8Var == null) {
                                                                                }
                                                                                if (z6) {
                                                                                }
                                                                                str12 = str27;
                                                                                num = 0;
                                                                                j6 = j8;
                                                                                obj3 = obj2;
                                                                                obj4 = obj;
                                                                                bitmap3 = bitmap2;
                                                                                z7 = B;
                                                                                i9 = -1;
                                                                                str13 = str7;
                                                                                str14 = "";
                                                                                mimeTypeMap2 = mimeTypeMap;
                                                                                obj5 = "mp3";
                                                                                str15 = null;
                                                                                tL_document = null;
                                                                                if (tL_document != null) {
                                                                                }
                                                                                str17 = str14;
                                                                                if (charSequence != null) {
                                                                                }
                                                                                hashMap = new HashMap();
                                                                                str18 = str12;
                                                                                if (str18 != null) {
                                                                                }
                                                                                if (z3) {
                                                                                }
                                                                                if (str16 != null) {
                                                                                }
                                                                                int i172222 = 0;
                                                                                if (numArr != null) {
                                                                                }
                                                                                if (z8) {
                                                                                }
                                                                                j5Var2 = j5Var;
                                                                                i11 = i;
                                                                                if (j6 != 0) {
                                                                                }
                                                                                final TLRPC.TL_document tL_document32222 = tL_document;
                                                                                int i182222 = i172222;
                                                                                nm.h3(new Runnable() { // from class: jea
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        xa7 xa7Var4 = xa7.this;
                                                                                        j5 j5Var4 = j5Var2;
                                                                                        TLRPC.TL_document tL_document4 = tL_document32222;
                                                                                        String str28 = str4;
                                                                                        HashMap hashMap2 = hashMap;
                                                                                        String str29 = str19;
                                                                                        if (xa7Var4 != null) {
                                                                                            vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                            return;
                                                                                        }
                                                                                        tfa g = tfa.g(tL_document4, null, str28, j, xa7Var, xa7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                        g.H = storyItem;
                                                                                        g.J = pv1Var;
                                                                                        g.K = fdaVar;
                                                                                        g.Q = j2;
                                                                                        g.L = z4;
                                                                                        g.S = j3;
                                                                                        g.T = j4;
                                                                                        g.V = hd7Var;
                                                                                        g.k = i2;
                                                                                        g.j = wq8Var;
                                                                                        vfa.B(j5Var4.a).q0(g);
                                                                                    }
                                                                                });
                                                                                return i182222;
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th2 = th4;
                                                                            th = th2;
                                                                            mediaMetadataRetriever = mediaMetadataRetriever2;
                                                                            if (mediaMetadataRetriever == null) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                        str24 = str25;
                                                                        bitmap4 = null;
                                                                    }
                                                                    if (xa7Var3 == null) {
                                                                        try {
                                                                            if (lowerCase.equals("ogg")) {
                                                                                if (MediaController.isOpusFile(file2.getAbsolutePath()) == 1) {
                                                                                    z5 = true;
                                                                                    mediaMetadataRetriever2.release();
                                                                                    bitmap2 = bitmap4;
                                                                                    str8 = str24;
                                                                                }
                                                                            }
                                                                        } catch (Exception e13) {
                                                                            e = e13;
                                                                            z10 = true;
                                                                            tg4.g(e, z10);
                                                                            if (mediaMetadataRetriever2 != null) {
                                                                            }
                                                                            bitmap2 = bitmap4;
                                                                            str8 = str24;
                                                                            z5 = false;
                                                                            if (i7 != 0) {
                                                                            }
                                                                            if (str27 != null) {
                                                                            }
                                                                            z6 = false;
                                                                            if (wq8Var == null) {
                                                                            }
                                                                            if (z6) {
                                                                            }
                                                                            str12 = str27;
                                                                            num = 0;
                                                                            j6 = j8;
                                                                            obj3 = obj2;
                                                                            obj4 = obj;
                                                                            bitmap3 = bitmap2;
                                                                            z7 = B;
                                                                            i9 = -1;
                                                                            str13 = str7;
                                                                            str14 = "";
                                                                            mimeTypeMap2 = mimeTypeMap;
                                                                            obj5 = "mp3";
                                                                            str15 = null;
                                                                            tL_document = null;
                                                                            if (tL_document != null) {
                                                                            }
                                                                            str17 = str14;
                                                                            if (charSequence != null) {
                                                                            }
                                                                            hashMap = new HashMap();
                                                                            str18 = str12;
                                                                            if (str18 != null) {
                                                                            }
                                                                            if (z3) {
                                                                            }
                                                                            if (str16 != null) {
                                                                            }
                                                                            int i1722222 = 0;
                                                                            if (numArr != null) {
                                                                            }
                                                                            if (z8) {
                                                                            }
                                                                            j5Var2 = j5Var;
                                                                            i11 = i;
                                                                            if (j6 != 0) {
                                                                            }
                                                                            final TLRPC.TL_document tL_document322222 = tL_document;
                                                                            int i1822222 = i1722222;
                                                                            nm.h3(new Runnable() { // from class: jea
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    xa7 xa7Var4 = xa7.this;
                                                                                    j5 j5Var4 = j5Var2;
                                                                                    TLRPC.TL_document tL_document4 = tL_document322222;
                                                                                    String str28 = str4;
                                                                                    HashMap hashMap2 = hashMap;
                                                                                    String str29 = str19;
                                                                                    if (xa7Var4 != null) {
                                                                                        vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document4, str28, null, hashMap2, false, false, str29);
                                                                                        return;
                                                                                    }
                                                                                    tfa g = tfa.g(tL_document4, null, str28, j, xa7Var, xa7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                    g.H = storyItem;
                                                                                    g.J = pv1Var;
                                                                                    g.K = fdaVar;
                                                                                    g.Q = j2;
                                                                                    g.L = z4;
                                                                                    g.S = j3;
                                                                                    g.T = j4;
                                                                                    g.V = hd7Var;
                                                                                    g.k = i2;
                                                                                    g.j = wq8Var;
                                                                                    vfa.B(j5Var4.a).q0(g);
                                                                                }
                                                                            });
                                                                            return i1822222;
                                                                        }
                                                                    }
                                                                    z5 = false;
                                                                    mediaMetadataRetriever2.release();
                                                                    bitmap2 = bitmap4;
                                                                    str8 = str24;
                                                                } catch (Exception e14) {
                                                                    e = e14;
                                                                    mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th2 = th5;
                                                                mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                                th = th2;
                                                                mediaMetadataRetriever = mediaMetadataRetriever2;
                                                                if (mediaMetadataRetriever == null) {
                                                                }
                                                            }
                                                        } catch (Exception e15) {
                                                            e = e15;
                                                            mediaMetadataRetriever2 = mediaMetadataRetriever3;
                                                            obj = "flac";
                                                            obj2 = "opus";
                                                            file2 = file;
                                                        }
                                                    } catch (Exception e16) {
                                                        e = e16;
                                                        obj = "flac";
                                                        obj2 = "opus";
                                                        file2 = file;
                                                        bitmap4 = null;
                                                        z10 = true;
                                                        i7 = 0;
                                                        str10 = null;
                                                        mediaMetadataRetriever2 = null;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        mediaMetadataRetriever = null;
                                                    }
                                                } else {
                                                    str7 = name;
                                                    obj = "flac";
                                                    obj2 = "opus";
                                                    file2 = file;
                                                    str8 = null;
                                                    z5 = false;
                                                    i7 = 0;
                                                    str10 = null;
                                                    bitmap2 = null;
                                                }
                                                if (i7 != 0) {
                                                    i8 = 3;
                                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
                                                    str11 = lowerCase;
                                                    tL_documentAttributeAudio2.duration = i7;
                                                    tL_documentAttributeAudio2.title = str10;
                                                    tL_documentAttributeAudio2.performer = str8;
                                                    if (str10 == null) {
                                                        tL_documentAttributeAudio2.title = "";
                                                    }
                                                    int i19 = tL_documentAttributeAudio2.flags;
                                                    tL_documentAttributeAudio2.flags = i19 | 1;
                                                    if (str8 == null) {
                                                        tL_documentAttributeAudio2.performer = "";
                                                    }
                                                    tL_documentAttributeAudio2.flags = i19 | 3;
                                                    if (z5) {
                                                        tL_documentAttributeAudio2.voice = true;
                                                    }
                                                    tL_documentAttributeAudio = tL_documentAttributeAudio2;
                                                } else {
                                                    str11 = lowerCase;
                                                    i8 = 3;
                                                    tL_documentAttributeAudio = null;
                                                }
                                                if (str27 != null) {
                                                    if (str27.endsWith("attheme")) {
                                                        z6 = true;
                                                        boolean z13 = wq8Var == null;
                                                        if (!z6 || B || z13) {
                                                            str12 = str27;
                                                            num = 0;
                                                            j6 = j8;
                                                            obj3 = obj2;
                                                            obj4 = obj;
                                                            bitmap3 = bitmap2;
                                                            z7 = B;
                                                            i9 = -1;
                                                            str13 = str7;
                                                            str14 = "";
                                                            mimeTypeMap2 = mimeTypeMap;
                                                            obj5 = "mp3";
                                                            str15 = null;
                                                            tL_document = null;
                                                        } else {
                                                            Object[] h0 = xl7.b0(j5Var3.a).h0(!B ? 1 : 4, str27);
                                                            if (h0 != null) {
                                                                Object obj6 = h0[0];
                                                                if (obj6 instanceof TLRPC.TL_document) {
                                                                    tL_document2 = (TLRPC.TL_document) obj6;
                                                                    str21 = (String) h0[1];
                                                                    if (tL_document2 == null || str4.equals(str27) || B) {
                                                                        str22 = str21;
                                                                    } else {
                                                                        xl7 b0 = xl7.b0(j5Var3.a);
                                                                        StringBuilder sb2 = new StringBuilder(str4);
                                                                        str22 = str21;
                                                                        sb2.append(file2.length());
                                                                        Object[] h02 = b0.h0(!B ? 1 : 4, sb2.toString());
                                                                        if (h02 != null) {
                                                                            Object obj7 = h02[0];
                                                                            if (obj7 instanceof TLRPC.TL_document) {
                                                                                tL_document2 = (TLRPC.TL_document) obj7;
                                                                                str23 = (String) h02[1];
                                                                                TLRPC.TL_document tL_document4 = tL_document2;
                                                                                str12 = str27;
                                                                                num = 0;
                                                                                j6 = j8;
                                                                                obj3 = obj2;
                                                                                obj4 = obj;
                                                                                bitmap3 = bitmap2;
                                                                                z7 = B;
                                                                                i9 = -1;
                                                                                str13 = str7;
                                                                                str14 = "";
                                                                                mimeTypeMap2 = mimeTypeMap;
                                                                                j5Var3 = j5Var;
                                                                                obj5 = "mp3";
                                                                                v(j5Var3, z7, tL_document4, str4, null, 0L, false);
                                                                                str15 = str23;
                                                                                tL_document = tL_document4;
                                                                            }
                                                                        }
                                                                    }
                                                                    str23 = str22;
                                                                    TLRPC.TL_document tL_document42 = tL_document2;
                                                                    str12 = str27;
                                                                    num = 0;
                                                                    j6 = j8;
                                                                    obj3 = obj2;
                                                                    obj4 = obj;
                                                                    bitmap3 = bitmap2;
                                                                    z7 = B;
                                                                    i9 = -1;
                                                                    str13 = str7;
                                                                    str14 = "";
                                                                    mimeTypeMap2 = mimeTypeMap;
                                                                    j5Var3 = j5Var;
                                                                    obj5 = "mp3";
                                                                    v(j5Var3, z7, tL_document42, str4, null, 0L, false);
                                                                    str15 = str23;
                                                                    tL_document = tL_document42;
                                                                }
                                                            }
                                                            str21 = null;
                                                            tL_document2 = null;
                                                            if (tL_document2 == null) {
                                                            }
                                                            str22 = str21;
                                                            str23 = str22;
                                                            TLRPC.TL_document tL_document422 = tL_document2;
                                                            str12 = str27;
                                                            num = 0;
                                                            j6 = j8;
                                                            obj3 = obj2;
                                                            obj4 = obj;
                                                            bitmap3 = bitmap2;
                                                            z7 = B;
                                                            i9 = -1;
                                                            str13 = str7;
                                                            str14 = "";
                                                            mimeTypeMap2 = mimeTypeMap;
                                                            j5Var3 = j5Var;
                                                            obj5 = "mp3";
                                                            v(j5Var3, z7, tL_document422, str4, null, 0L, false);
                                                            str15 = str23;
                                                            tL_document = tL_document422;
                                                        }
                                                        if (tL_document != null) {
                                                            tL_document = new TLRPC.TL_document();
                                                            str16 = str15;
                                                            tL_document.id = j5;
                                                            tL_document.date = ConnectionsManager.getInstance(j5Var3.a).getCurrentTime();
                                                            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                                            tL_documentAttributeFilename.file_name = str13;
                                                            tL_document.file_reference = new byte[0];
                                                            tL_document.attributes.add(tL_documentAttributeFilename);
                                                            boolean z14 = z7;
                                                            tL_document.size = file2.length();
                                                            tL_document.dc_id = 0;
                                                            if (tL_documentAttributeAudio != null) {
                                                                tL_document.attributes.add(tL_documentAttributeAudio);
                                                            }
                                                            String str28 = "application/octet-stream";
                                                            if (str6.length() != 0) {
                                                                switch (str11.hashCode()) {
                                                                    case 106458:
                                                                        str20 = str11;
                                                                        if (str20.equals("m4a")) {
                                                                            i15 = 0;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    case 108272:
                                                                        str20 = str11;
                                                                        if (str20.equals(obj5)) {
                                                                            i15 = 1;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    case 109967:
                                                                        str20 = str11;
                                                                        if (str20.equals("ogg")) {
                                                                            i15 = 2;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    case 3145576:
                                                                        str20 = str11;
                                                                        if (str20.equals(obj4)) {
                                                                            i15 = i8;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    case 3418175:
                                                                        str20 = str11;
                                                                        if (str20.equals(obj3)) {
                                                                            i15 = 4;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    case 3645340:
                                                                        str20 = str11;
                                                                        if (str20.equals("webp")) {
                                                                            i15 = 5;
                                                                            break;
                                                                        }
                                                                        i15 = i9;
                                                                        break;
                                                                    default:
                                                                        str20 = str11;
                                                                        i15 = i9;
                                                                        break;
                                                                }
                                                                switch (i15) {
                                                                    case 0:
                                                                        str28 = "audio/m4a";
                                                                        tL_document.mime_type = "audio/m4a";
                                                                        break;
                                                                    case 1:
                                                                        str28 = "audio/mpeg";
                                                                        tL_document.mime_type = "audio/mpeg";
                                                                        break;
                                                                    case 2:
                                                                        str28 = "audio/ogg";
                                                                        tL_document.mime_type = "audio/ogg";
                                                                        break;
                                                                    case 3:
                                                                        str28 = "audio/flac";
                                                                        tL_document.mime_type = "audio/flac";
                                                                        break;
                                                                    case 4:
                                                                        str28 = "audio/opus";
                                                                        tL_document.mime_type = "audio/opus";
                                                                        break;
                                                                    case 5:
                                                                        tL_document.mime_type = "image/webp";
                                                                        str28 = "image/webp";
                                                                        break;
                                                                    default:
                                                                        String mimeTypeFromExtension = mimeTypeMap2.getMimeTypeFromExtension(str20);
                                                                        if (mimeTypeFromExtension == null) {
                                                                            tL_document.mime_type = "application/octet-stream";
                                                                            break;
                                                                        } else {
                                                                            tL_document.mime_type = mimeTypeFromExtension;
                                                                            str28 = mimeTypeFromExtension;
                                                                            break;
                                                                        }
                                                                }
                                                            } else {
                                                                tL_document.mime_type = "application/octet-stream";
                                                            }
                                                            if (!z3 && str28.equals("image/gif") && (xa7Var3 == null || xa7Var3.i1() == 0)) {
                                                                try {
                                                                    H = xt5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                                                                } catch (Exception e17) {
                                                                    e = e17;
                                                                    z9 = z14;
                                                                }
                                                                if (H != null) {
                                                                    tL_documentAttributeFilename.file_name = "animation.gif";
                                                                    tL_document.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                                                                    z9 = z14;
                                                                    try {
                                                                        TLRPC.PhotoSize V = xt5.V(H, 90.0f, 90.0f, 55, z9);
                                                                        if (V != null) {
                                                                            tL_document.thumbs.add(V);
                                                                            tL_document.flags |= 1;
                                                                        }
                                                                        H.recycle();
                                                                        i12 = 1;
                                                                    } catch (Exception e18) {
                                                                        e = e18;
                                                                        i12 = 1;
                                                                        tg4.g(e, true);
                                                                        if (bitmap3 != null) {
                                                                        }
                                                                        if (tL_document.mime_type.equals("image/webp")) {
                                                                        }
                                                                        z8 = z9;
                                                                        str17 = str14;
                                                                        if (charSequence != null) {
                                                                        }
                                                                        hashMap = new HashMap();
                                                                        str18 = str12;
                                                                        if (str18 != null) {
                                                                        }
                                                                        if (z3) {
                                                                        }
                                                                        if (str16 != null) {
                                                                        }
                                                                        int i17222222 = 0;
                                                                        if (numArr != null) {
                                                                        }
                                                                        if (z8) {
                                                                        }
                                                                        j5Var2 = j5Var;
                                                                        i11 = i;
                                                                        if (j6 != 0) {
                                                                        }
                                                                        final TLRPC.TL_document tL_document3222222 = tL_document;
                                                                        int i18222222 = i17222222;
                                                                        nm.h3(new Runnable() { // from class: jea
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                xa7 xa7Var4 = xa7.this;
                                                                                j5 j5Var4 = j5Var2;
                                                                                TLRPC.TL_document tL_document43 = tL_document3222222;
                                                                                String str282 = str4;
                                                                                HashMap hashMap2 = hashMap;
                                                                                String str29 = str19;
                                                                                if (xa7Var4 != null) {
                                                                                    vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str29);
                                                                                    return;
                                                                                }
                                                                                tfa g = tfa.g(tL_document43, null, str282, j, xa7Var, xa7Var2, r11, arrayList, null, hashMap2, z2, i11, 0, 0, str29, null, false);
                                                                                g.H = storyItem;
                                                                                g.J = pv1Var;
                                                                                g.K = fdaVar;
                                                                                g.Q = j2;
                                                                                g.L = z4;
                                                                                g.S = j3;
                                                                                g.T = j4;
                                                                                g.V = hd7Var;
                                                                                g.k = i2;
                                                                                g.j = wq8Var;
                                                                                vfa.B(j5Var4.a).q0(g);
                                                                            }
                                                                        });
                                                                        return i18222222;
                                                                    }
                                                                    if (bitmap3 != null) {
                                                                        Bitmap bitmap5 = bitmap3;
                                                                        TLRPC.PhotoSize V2 = xt5.V(bitmap5, 132.0f, 132.0f, 55, z9);
                                                                        if (V2 != null) {
                                                                            tL_document.thumbs.add(V2);
                                                                            tL_document.flags |= i12;
                                                                        }
                                                                        bitmap5.recycle();
                                                                    }
                                                                    if (tL_document.mime_type.equals("image/webp") && xa7Var3 == null) {
                                                                        options = new BitmapFactory.Options();
                                                                        try {
                                                                            options.inJustDecodeBounds = true;
                                                                            BitmapFactory.decodeFile(str4, options);
                                                                        } catch (Exception e19) {
                                                                            tg4.g(e19, true);
                                                                        }
                                                                        i13 = options.outWidth;
                                                                        if (i13 != 0 && (i14 = options.outHeight) != 0 && i13 <= 800 && i14 <= 800) {
                                                                            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                                                                            str17 = str14;
                                                                            tL_documentAttributeSticker.alt = str17;
                                                                            tL_documentAttributeSticker.stickerset = new e8c();
                                                                            tL_document.attributes.add(tL_documentAttributeSticker);
                                                                            TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                                                                            tL_documentAttributeImageSize.w = options.outWidth;
                                                                            tL_documentAttributeImageSize.h = options.outHeight;
                                                                            tL_document.attributes.add(tL_documentAttributeImageSize);
                                                                            z8 = z9;
                                                                            X = xt5.X(null, xt5.H(file2.getAbsolutePath(), null, 400.0f, 400.0f, true), Bitmap.CompressFormat.PNG, 400.0f, 400.0f, 100, z8, 0, 0, false);
                                                                            if (X != null) {
                                                                                tL_document.thumbs.add(X);
                                                                                tL_document.flags |= 1;
                                                                            }
                                                                            final String charSequence2 = charSequence != null ? charSequence.toString() : str17;
                                                                            hashMap = new HashMap();
                                                                            str18 = str12;
                                                                            if (str18 != null) {
                                                                                hashMap.put("originalPath", str18);
                                                                            }
                                                                            if (z3 && tL_documentAttributeAudio == null) {
                                                                                hashMap.put("forceDocument", "1");
                                                                            }
                                                                            if (str16 != null) {
                                                                                str19 = str16;
                                                                                hashMap.put("parentObject", str19);
                                                                            } else {
                                                                                str19 = str16;
                                                                            }
                                                                            int i172222222 = 0;
                                                                            if (numArr != null) {
                                                                                Integer num3 = numArr[0];
                                                                                String str29 = tL_document.mime_type;
                                                                                if (str29 == null || !str29.toLowerCase().startsWith("image/webp")) {
                                                                                    String str30 = tL_document.mime_type;
                                                                                    if ((str30 == null || !(str30.toLowerCase().startsWith("image/") || tL_document.mime_type.toLowerCase().startsWith("video/mp4"))) && !xa7.y(tL_document)) {
                                                                                        i172222222 = 0;
                                                                                        if (tL_documentAttributeAudio != null) {
                                                                                            numArr[0] = 2;
                                                                                        } else {
                                                                                            numArr[0] = num;
                                                                                        }
                                                                                    } else {
                                                                                        i172222222 = 0;
                                                                                        numArr[0] = 1;
                                                                                    }
                                                                                    num2 = num3;
                                                                                    i10 = i172222222;
                                                                                } else {
                                                                                    numArr[0] = Integer.valueOf(i9);
                                                                                    num2 = num3;
                                                                                    i10 = 1;
                                                                                    i172222222 = 0;
                                                                                }
                                                                            } else {
                                                                                i10 = 0;
                                                                                num2 = num;
                                                                            }
                                                                            if (!z8 || jArr == null) {
                                                                                j5Var2 = j5Var;
                                                                                i11 = i;
                                                                            } else {
                                                                                if (numArr == null || num2 == null || num2 == numArr[i172222222] || wq8Var != null) {
                                                                                    j5Var2 = j5Var;
                                                                                    i11 = i;
                                                                                } else {
                                                                                    j5Var2 = j5Var;
                                                                                    i11 = i;
                                                                                    y(j5Var2, jArr[i172222222], i11);
                                                                                    jArr[i172222222] = Utilities.b.nextLong();
                                                                                }
                                                                                if (i10 == 0) {
                                                                                    hashMap.put("groupId", String.valueOf(jArr[i172222222]));
                                                                                    if (z) {
                                                                                        hashMap.put("final", "1");
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (j6 != 0) {
                                                                                hashMap.put("groupId", String.valueOf(j6));
                                                                            }
                                                                            final TLRPC.TL_document tL_document32222222 = tL_document;
                                                                            int i182222222 = i172222222;
                                                                            nm.h3(new Runnable() { // from class: jea
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    xa7 xa7Var4 = xa7.this;
                                                                                    j5 j5Var4 = j5Var2;
                                                                                    TLRPC.TL_document tL_document43 = tL_document32222222;
                                                                                    String str282 = str4;
                                                                                    HashMap hashMap2 = hashMap;
                                                                                    String str292 = str19;
                                                                                    if (xa7Var4 != null) {
                                                                                        vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                                        return;
                                                                                    }
                                                                                    tfa g = tfa.g(tL_document43, null, str282, j, xa7Var, xa7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                                    g.H = storyItem;
                                                                                    g.J = pv1Var;
                                                                                    g.K = fdaVar;
                                                                                    g.Q = j2;
                                                                                    g.L = z4;
                                                                                    g.S = j3;
                                                                                    g.T = j4;
                                                                                    g.V = hd7Var;
                                                                                    g.k = i2;
                                                                                    g.j = wq8Var;
                                                                                    vfa.B(j5Var4.a).q0(g);
                                                                                }
                                                                            });
                                                                            return i182222222;
                                                                        }
                                                                    }
                                                                    z8 = z9;
                                                                }
                                                            }
                                                            z9 = z14;
                                                            i12 = 1;
                                                            if (bitmap3 != null) {
                                                            }
                                                            if (tL_document.mime_type.equals("image/webp")) {
                                                                options = new BitmapFactory.Options();
                                                                options.inJustDecodeBounds = true;
                                                                BitmapFactory.decodeFile(str4, options);
                                                                i13 = options.outWidth;
                                                                if (i13 != 0) {
                                                                    TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker2 = new TLRPC.TL_documentAttributeSticker();
                                                                    str17 = str14;
                                                                    tL_documentAttributeSticker2.alt = str17;
                                                                    tL_documentAttributeSticker2.stickerset = new e8c();
                                                                    tL_document.attributes.add(tL_documentAttributeSticker2);
                                                                    TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize2 = new TLRPC.TL_documentAttributeImageSize();
                                                                    tL_documentAttributeImageSize2.w = options.outWidth;
                                                                    tL_documentAttributeImageSize2.h = options.outHeight;
                                                                    tL_document.attributes.add(tL_documentAttributeImageSize2);
                                                                    z8 = z9;
                                                                    X = xt5.X(null, xt5.H(file2.getAbsolutePath(), null, 400.0f, 400.0f, true), Bitmap.CompressFormat.PNG, 400.0f, 400.0f, 100, z8, 0, 0, false);
                                                                    if (X != null) {
                                                                    }
                                                                    if (charSequence != null) {
                                                                    }
                                                                    hashMap = new HashMap();
                                                                    str18 = str12;
                                                                    if (str18 != null) {
                                                                    }
                                                                    if (z3) {
                                                                        hashMap.put("forceDocument", "1");
                                                                    }
                                                                    if (str16 != null) {
                                                                    }
                                                                    int i1722222222 = 0;
                                                                    if (numArr != null) {
                                                                    }
                                                                    if (z8) {
                                                                    }
                                                                    j5Var2 = j5Var;
                                                                    i11 = i;
                                                                    if (j6 != 0) {
                                                                    }
                                                                    final TLRPC.TL_document tL_document322222222 = tL_document;
                                                                    int i1822222222 = i1722222222;
                                                                    nm.h3(new Runnable() { // from class: jea
                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            xa7 xa7Var4 = xa7.this;
                                                                            j5 j5Var4 = j5Var2;
                                                                            TLRPC.TL_document tL_document43 = tL_document322222222;
                                                                            String str282 = str4;
                                                                            HashMap hashMap2 = hashMap;
                                                                            String str292 = str19;
                                                                            if (xa7Var4 != null) {
                                                                                vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                                return;
                                                                            }
                                                                            tfa g = tfa.g(tL_document43, null, str282, j, xa7Var, xa7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                            g.H = storyItem;
                                                                            g.J = pv1Var;
                                                                            g.K = fdaVar;
                                                                            g.Q = j2;
                                                                            g.L = z4;
                                                                            g.S = j3;
                                                                            g.T = j4;
                                                                            g.V = hd7Var;
                                                                            g.k = i2;
                                                                            g.j = wq8Var;
                                                                            vfa.B(j5Var4.a).q0(g);
                                                                        }
                                                                    });
                                                                    return i1822222222;
                                                                }
                                                            }
                                                            z8 = z9;
                                                        } else {
                                                            z8 = z7;
                                                            str16 = str15;
                                                        }
                                                        str17 = str14;
                                                        if (charSequence != null) {
                                                        }
                                                        hashMap = new HashMap();
                                                        str18 = str12;
                                                        if (str18 != null) {
                                                        }
                                                        if (z3) {
                                                        }
                                                        if (str16 != null) {
                                                        }
                                                        int i17222222222 = 0;
                                                        if (numArr != null) {
                                                        }
                                                        if (z8) {
                                                        }
                                                        j5Var2 = j5Var;
                                                        i11 = i;
                                                        if (j6 != 0) {
                                                        }
                                                        final TLRPC.TL_document tL_document3222222222 = tL_document;
                                                        int i18222222222 = i17222222222;
                                                        nm.h3(new Runnable() { // from class: jea
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                xa7 xa7Var4 = xa7.this;
                                                                j5 j5Var4 = j5Var2;
                                                                TLRPC.TL_document tL_document43 = tL_document3222222222;
                                                                String str282 = str4;
                                                                HashMap hashMap2 = hashMap;
                                                                String str292 = str19;
                                                                if (xa7Var4 != null) {
                                                                    vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                                    return;
                                                                }
                                                                tfa g = tfa.g(tL_document43, null, str282, j, xa7Var, xa7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                                g.H = storyItem;
                                                                g.J = pv1Var;
                                                                g.K = fdaVar;
                                                                g.Q = j2;
                                                                g.L = z4;
                                                                g.S = j3;
                                                                g.T = j4;
                                                                g.V = hd7Var;
                                                                g.k = i2;
                                                                g.j = wq8Var;
                                                                vfa.B(j5Var4.a).q0(g);
                                                            }
                                                        });
                                                        return i18222222222;
                                                    }
                                                    if (tL_documentAttributeAudio != null) {
                                                        StringBuilder l = h50.l(str27, MediaStreamTrack.AUDIO_TRACK_KIND);
                                                        l.append(file2.length());
                                                        sb = l.toString();
                                                    } else {
                                                        StringBuilder l2 = h50.l(str27, "");
                                                        l2.append(file2.length());
                                                        sb = l2.toString();
                                                    }
                                                    str27 = sb;
                                                }
                                                z6 = false;
                                                if (wq8Var == null) {
                                                }
                                                if (z6) {
                                                }
                                                str12 = str27;
                                                num = 0;
                                                j6 = j8;
                                                obj3 = obj2;
                                                obj4 = obj;
                                                bitmap3 = bitmap2;
                                                z7 = B;
                                                i9 = -1;
                                                str13 = str7;
                                                str14 = "";
                                                mimeTypeMap2 = mimeTypeMap;
                                                obj5 = "mp3";
                                                str15 = null;
                                                tL_document = null;
                                                if (tL_document != null) {
                                                }
                                                str17 = str14;
                                                if (charSequence != null) {
                                                }
                                                hashMap = new HashMap();
                                                str18 = str12;
                                                if (str18 != null) {
                                                }
                                                if (z3) {
                                                }
                                                if (str16 != null) {
                                                }
                                                int i172222222222 = 0;
                                                if (numArr != null) {
                                                }
                                                if (z8) {
                                                }
                                                j5Var2 = j5Var;
                                                i11 = i;
                                                if (j6 != 0) {
                                                }
                                                final TLRPC.TL_document tL_document32222222222 = tL_document;
                                                int i182222222222 = i172222222222;
                                                nm.h3(new Runnable() { // from class: jea
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        xa7 xa7Var4 = xa7.this;
                                                        j5 j5Var4 = j5Var2;
                                                        TLRPC.TL_document tL_document43 = tL_document32222222222;
                                                        String str282 = str4;
                                                        HashMap hashMap2 = hashMap;
                                                        String str292 = str19;
                                                        if (xa7Var4 != null) {
                                                            vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                            return;
                                                        }
                                                        tfa g = tfa.g(tL_document43, null, str282, j, xa7Var, xa7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                        g.H = storyItem;
                                                        g.J = pv1Var;
                                                        g.K = fdaVar;
                                                        g.Q = j2;
                                                        g.L = z4;
                                                        g.S = j3;
                                                        g.T = j4;
                                                        g.V = hd7Var;
                                                        g.k = i2;
                                                        g.j = wq8Var;
                                                        vfa.B(j5Var4.a).q0(g);
                                                    }
                                                });
                                                return i182222222222;
                                            }
                                            str7 = name;
                                            obj = "flac";
                                            obj2 = "opus";
                                            file2 = file;
                                            a = h20.a(file2);
                                            if (a == null) {
                                                long j9 = a.b;
                                                if (j9 != j5) {
                                                    str8 = a.d;
                                                    str9 = a.c;
                                                    i7 = (int) (j9 / 1000);
                                                } else {
                                                    str8 = null;
                                                    str9 = null;
                                                    i7 = 0;
                                                }
                                                bitmap = a.o;
                                            } else {
                                                bitmap = null;
                                                str8 = null;
                                                str9 = null;
                                                i7 = 0;
                                            }
                                            bitmap2 = bitmap;
                                            str10 = str9;
                                            z5 = false;
                                            if (i7 != 0) {
                                            }
                                            if (str27 != null) {
                                            }
                                            z6 = false;
                                            if (wq8Var == null) {
                                            }
                                            if (z6) {
                                            }
                                            str12 = str27;
                                            num = 0;
                                            j6 = j8;
                                            obj3 = obj2;
                                            obj4 = obj;
                                            bitmap3 = bitmap2;
                                            z7 = B;
                                            i9 = -1;
                                            str13 = str7;
                                            str14 = "";
                                            mimeTypeMap2 = mimeTypeMap;
                                            obj5 = "mp3";
                                            str15 = null;
                                            tL_document = null;
                                            if (tL_document != null) {
                                            }
                                            str17 = str14;
                                            if (charSequence != null) {
                                            }
                                            hashMap = new HashMap();
                                            str18 = str12;
                                            if (str18 != null) {
                                            }
                                            if (z3) {
                                            }
                                            if (str16 != null) {
                                            }
                                            int i1722222222222 = 0;
                                            if (numArr != null) {
                                            }
                                            if (z8) {
                                            }
                                            j5Var2 = j5Var;
                                            i11 = i;
                                            if (j6 != 0) {
                                            }
                                            final TLRPC.TL_document tL_document322222222222 = tL_document;
                                            int i1822222222222 = i1722222222222;
                                            nm.h3(new Runnable() { // from class: jea
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    xa7 xa7Var4 = xa7.this;
                                                    j5 j5Var4 = j5Var2;
                                                    TLRPC.TL_document tL_document43 = tL_document322222222222;
                                                    String str282 = str4;
                                                    HashMap hashMap2 = hashMap;
                                                    String str292 = str19;
                                                    if (xa7Var4 != null) {
                                                        vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                        return;
                                                    }
                                                    tfa g = tfa.g(tL_document43, null, str282, j, xa7Var, xa7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                                    g.H = storyItem;
                                                    g.J = pv1Var;
                                                    g.K = fdaVar;
                                                    g.Q = j2;
                                                    g.L = z4;
                                                    g.S = j3;
                                                    g.T = j4;
                                                    g.V = hd7Var;
                                                    g.k = i2;
                                                    g.j = wq8Var;
                                                    vfa.B(j5Var4.a).q0(g);
                                                }
                                            });
                                            return i1822222222222;
                                        }
                                        str5 = str4.substring(lastIndexOf + i6);
                                    }
                                    str6 = str5;
                                    lowerCase = str6.toLowerCase();
                                    if (lowerCase.equals("mp3")) {
                                    }
                                    str7 = name;
                                    obj = "flac";
                                    obj2 = "opus";
                                    file2 = file;
                                    a = h20.a(file2);
                                    if (a == null) {
                                    }
                                    bitmap2 = bitmap;
                                    str10 = str9;
                                    z5 = false;
                                    if (i7 != 0) {
                                    }
                                    if (str27 != null) {
                                    }
                                    z6 = false;
                                    if (wq8Var == null) {
                                    }
                                    if (z6) {
                                    }
                                    str12 = str27;
                                    num = 0;
                                    j6 = j8;
                                    obj3 = obj2;
                                    obj4 = obj;
                                    bitmap3 = bitmap2;
                                    z7 = B;
                                    i9 = -1;
                                    str13 = str7;
                                    str14 = "";
                                    mimeTypeMap2 = mimeTypeMap;
                                    obj5 = "mp3";
                                    str15 = null;
                                    tL_document = null;
                                    if (tL_document != null) {
                                    }
                                    str17 = str14;
                                    if (charSequence != null) {
                                    }
                                    hashMap = new HashMap();
                                    str18 = str12;
                                    if (str18 != null) {
                                    }
                                    if (z3) {
                                    }
                                    if (str16 != null) {
                                    }
                                    int i17222222222222 = 0;
                                    if (numArr != null) {
                                    }
                                    if (z8) {
                                    }
                                    j5Var2 = j5Var;
                                    i11 = i;
                                    if (j6 != 0) {
                                    }
                                    final TLRPC.TL_document tL_document3222222222222 = tL_document;
                                    int i18222222222222 = i17222222222222;
                                    nm.h3(new Runnable() { // from class: jea
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            xa7 xa7Var4 = xa7.this;
                                            j5 j5Var4 = j5Var2;
                                            TLRPC.TL_document tL_document43 = tL_document3222222222222;
                                            String str282 = str4;
                                            HashMap hashMap2 = hashMap;
                                            String str292 = str19;
                                            if (xa7Var4 != null) {
                                                vfa.B(j5Var4.a).s(xa7Var4, null, null, null, tL_document43, str282, null, hashMap2, false, false, str292);
                                                return;
                                            }
                                            tfa g = tfa.g(tL_document43, null, str282, j, xa7Var, xa7Var2, charSequence2, arrayList, null, hashMap2, z2, i11, 0, 0, str292, null, false);
                                            g.H = storyItem;
                                            g.J = pv1Var;
                                            g.K = fdaVar;
                                            g.Q = j2;
                                            g.L = z4;
                                            g.S = j3;
                                            g.T = j4;
                                            g.V = hd7Var;
                                            g.k = i2;
                                            g.j = wq8Var;
                                            vfa.B(j5Var4.a).q0(g);
                                        }
                                    });
                                    return i18222222222222;
                                }
                            }
                        }
                    }
                }
                return i5;
            }
            return i3;
        }
        mimeTypeMap = singleton;
        i3 = 2;
        i4 = 1;
        j5 = 0;
        str4 = str26;
        str5 = null;
        i6 = i4;
        file = new File(str4);
        i5 = i6;
        if (file.exists()) {
        }
        return i5;
    }

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final j5 j5Var, final pv1 pv1Var, final mk4 mk4Var, final xa7 xa7Var, final xa7 xa7Var2, final xa7 xa7Var3, final hd7 hd7Var, final wq8 wq8Var, final fda fdaVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final TL_stories.StoryItem storyItem, final boolean z, final boolean z2) {
        if (arrayList == null && arrayList2 == null && arrayList3 == null) {
            return;
        }
        if (arrayList == null || arrayList2 == null || arrayList.size() == arrayList2.size()) {
            Utilities.e.b(new Runnable() { // from class: wda
                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    boolean z3;
                    String str3;
                    long j5;
                    int i3;
                    j5 j5Var2;
                    Uri uri;
                    long j6;
                    hd7 hd7Var2;
                    long j7;
                    int i4;
                    ArrayList arrayList7;
                    boolean z4;
                    long[] jArr = new long[1];
                    Integer[] numArr = new Integer[1];
                    long j8 = j;
                    boolean B = fj3.B(j8);
                    ArrayList arrayList8 = arrayList;
                    String str4 = str;
                    wq8 wq8Var2 = wq8Var;
                    j5 j5Var3 = j5Var;
                    int i5 = i;
                    String str5 = str2;
                    xa7 xa7Var4 = xa7Var;
                    xa7 xa7Var5 = xa7Var2;
                    TL_stories.StoryItem storyItem2 = storyItem;
                    String str6 = str5;
                    pv1 pv1Var2 = pv1Var;
                    ArrayList arrayList9 = arrayList4;
                    xa7 xa7Var6 = xa7Var3;
                    boolean z5 = z;
                    mk4 mk4Var2 = mk4Var;
                    fda fdaVar2 = fdaVar;
                    mk4 mk4Var3 = mk4Var2;
                    int i6 = i5;
                    long j9 = j2;
                    boolean z6 = z2;
                    String str7 = str4;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    hd7 hd7Var3 = hd7Var;
                    if (arrayList8 != null) {
                        int size = arrayList8.size();
                        int i7 = 0;
                        i2 = 0;
                        int i8 = 0;
                        z3 = true;
                        while (i7 < size) {
                            mk4 mk4Var4 = mk4Var3;
                            String str8 = i7 == 0 ? str7 : null;
                            boolean z7 = z6;
                            if (B || size <= 1 || i8 % 10 != 0 || wq8Var2 != null) {
                                hd7Var2 = hd7Var3;
                                j7 = j8;
                                i4 = i6;
                            } else {
                                hd7Var2 = hd7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i4 = i6;
                                    vfa.y(j5Var3, j13, i4);
                                } else {
                                    i4 = i6;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i8 = 0;
                            }
                            int i9 = i8 + 1;
                            long j14 = jArr[0];
                            if ((wq8Var2 == null && i9 == 10) || i7 == size - 1) {
                                arrayList7 = arrayList9;
                                z4 = true;
                            } else {
                                arrayList7 = arrayList9;
                                z4 = false;
                            }
                            String str9 = (String) arrayList8.get(i7);
                            hd7 hd7Var4 = hd7Var2;
                            String str10 = (String) arrayList2.get(i7);
                            int i10 = i9;
                            String str11 = str6;
                            ArrayList arrayList10 = i7 == 0 ? arrayList7 : null;
                            String str12 = str7;
                            boolean z8 = mk4Var4 == null;
                            long j15 = j10;
                            if (!z3) {
                                j10 = 0;
                            }
                            ArrayList arrayList11 = arrayList5;
                            int i11 = i7;
                            int i12 = size;
                            long j16 = j7;
                            ArrayList arrayList12 = arrayList8;
                            ArrayList arrayList13 = arrayList7;
                            int i13 = i4;
                            j8 = j16;
                            i2 = vfa.T(j5Var3, str9, str10, null, str11, j8, xa7Var4, xa7Var5, storyItem2, pv1Var2, arrayList10, xa7Var6, jArr, z4, str8, z5, i13, numArr, z8, fdaVar2, j10, z7, j11, j12, hd7Var4, wq8Var2, arrayList11 != null ? ((Integer) arrayList11.get(i7)).intValue() : -1);
                            j5 j5Var4 = j5Var3;
                            long j17 = jArr[0];
                            if (j14 != j17 || j17 == -1) {
                                i10 = 1;
                            }
                            if (i2 != 0 && z4 && wq8Var2 == null && j17 != 0) {
                                vfa.y(j5Var4, j17, i13);
                                jArr[0] = 0;
                                i10 = 0;
                            }
                            int i14 = i11 + 1;
                            i6 = i13;
                            j5Var3 = j5Var4;
                            str6 = str11;
                            hd7Var3 = hd7Var4;
                            z3 = false;
                            arrayList8 = arrayList12;
                            arrayList9 = arrayList13;
                            str7 = str12;
                            j10 = j15;
                            mk4Var3 = mk4Var4;
                            i7 = i14;
                            z6 = z7;
                            size = i12;
                            i8 = i10;
                        }
                    } else {
                        i2 = 0;
                        z3 = true;
                    }
                    boolean z9 = z6;
                    j5 j5Var5 = j5Var3;
                    ArrayList arrayList14 = arrayList8;
                    hd7 hd7Var5 = hd7Var3;
                    String str13 = str6;
                    ArrayList arrayList15 = arrayList9;
                    mk4 mk4Var5 = mk4Var3;
                    int i15 = i6;
                    String str14 = str7;
                    long j18 = j10;
                    ArrayList arrayList16 = arrayList3;
                    if (arrayList16 != null) {
                        jArr[0] = 0;
                        int size2 = arrayList16.size();
                        boolean z10 = z9;
                        int i16 = 0;
                        int i17 = 0;
                        while (i16 < arrayList16.size()) {
                            String str15 = (i16 == 0 && (arrayList14 == null || arrayList14.size() == 0)) ? str14 : null;
                            ArrayList arrayList17 = (i16 == 0 && (arrayList14 == null || arrayList14.size() == 0)) ? arrayList15 : null;
                            if (B || size2 <= 1 || i17 % 10 != 0 || wq8Var2 != null) {
                                str3 = str13;
                                j5 = j8;
                            } else {
                                str3 = str13;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    vfa.y(j5Var5, j19, i15);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i17 = 0;
                            }
                            int i18 = i17 + 1;
                            long j20 = jArr[0];
                            boolean z11 = (wq8Var2 == null && i18 == 10) || i16 == size2 + (-1);
                            Uri uri2 = (Uri) arrayList16.get(i16);
                            boolean z12 = mk4Var5 == null;
                            if (z3) {
                                i3 = size2;
                                j5Var2 = j5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = j18;
                            } else {
                                i3 = size2;
                                j5Var2 = j5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = 0;
                            }
                            ArrayList arrayList18 = arrayList16;
                            ArrayList arrayList19 = arrayList6;
                            int intValue = arrayList19 != null ? ((Integer) arrayList19.get(i16)).intValue() : -1;
                            int i19 = i16;
                            int i20 = i15;
                            int i21 = i18;
                            str13 = str3;
                            boolean z13 = z10;
                            int i22 = i3;
                            i2 = vfa.T(j5Var2, null, null, uri, str13, j8, xa7Var4, xa7Var5, storyItem2, pv1Var2, arrayList17, xa7Var6, jArr, z11, str15, z5, i20, numArr, z12, fdaVar2, j6, z13, j11, j12, hd7Var5, wq8Var2, intValue);
                            i15 = i20;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i21 = 1;
                            }
                            if (i2 == 0 || !z11 || wq8Var2 != null || j21 == 0) {
                                i17 = i21;
                            } else {
                                vfa.y(j5Var2, j21, i15);
                                jArr[0] = 0;
                                i17 = 0;
                            }
                            i16 = i19 + 1;
                            j5Var5 = j5Var2;
                            z10 = z13;
                            z3 = false;
                            size2 = i22;
                            arrayList16 = arrayList18;
                        }
                    }
                    j5 j5Var6 = j5Var5;
                    int i23 = i2;
                    if (mk4Var5 != null) {
                        ((yw5) mk4Var5.a).e();
                    }
                    if (i23 != 0) {
                        nm.h3(new sk7(i23, j5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(j5 j5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, xa7 xa7Var, xa7 xa7Var2, boolean z, int i) {
        j5 j5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            j5Var2 = j5Var;
            ArrayList Z = sy6.e0(j5Var2.a).Z(charSequenceArr, true, true);
            charSequence2 = charSequenceArr[0];
            arrayList4 = Z;
        } else {
            j5Var2 = j5Var;
            charSequence2 = charSequence;
            arrayList4 = null;
        }
        U(i, j, 0L, 0L, 0L, j5Var2, null, null, xa7Var, xa7Var2, null, null, null, null, charSequence2 != null ? charSequence2.toString() : null, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    public static void W(final j5 j5Var, final ArrayList arrayList, final long j, final xa7 xa7Var, final xa7 xa7Var2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final boolean z, boolean z2, final xa7 xa7Var3, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final boolean z3, final int i, final int i2, final boolean z4, final mk4 mk4Var, final fda fdaVar, final long j2, final boolean z5, final long j3, final long j4, final hd7 hd7Var, final wq8 wq8Var, final boolean z6) {
        final boolean z7;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z7 = z2;
                break;
            } else {
                if (((ufa) arrayList.get(i3)).h > 0) {
                    z7 = false;
                    break;
                }
                i3++;
            }
        }
        final long j5 = wq8Var != null ? wq8Var.c : 0L;
        final boolean z8 = j5 != 0;
        M.b(new Runnable() { // from class: bfa
            @Override // java.lang.Runnable
            public final void run() {
                vfa.J(arrayList, j, z, z7, z8, j5Var, j5, xa7Var3, tL_inputPollAnswer, xa7Var, xa7Var2, z3, i, i2, storyItem, pv1Var, fdaVar, j2, z5, j3, j4, hd7Var, wq8Var, z6, mk4Var, z4);
            }
        });
    }

    public static void X(j5 j5Var, Uri uri, long j, xa7 xa7Var, xa7 xa7Var2, mk4 mk4Var, xa7 xa7Var3, boolean z, int i, fda fdaVar) {
        Y(j5Var, null, null, uri, j, xa7Var, xa7Var2, null, null, null, mk4Var, 0, xa7Var3, null, z, i, false, null, fdaVar, 0L, 0L, 0L, null);
    }

    public static void Y(j5 j5Var, String str, String str2, Uri uri, long j, xa7 xa7Var, xa7 xa7Var2, pv1 pv1Var, ArrayList arrayList, ArrayList arrayList2, mk4 mk4Var, int i, xa7 xa7Var3, daf dafVar, boolean z, int i2, boolean z2, CharSequence charSequence, fda fdaVar, long j2, long j3, long j4, hd7 hd7Var) {
        ufa ufaVar = new ufa();
        ufaVar.c = str;
        ufaVar.e = str2;
        ufaVar.a = uri;
        if (charSequence != null) {
            ufaVar.d = charSequence.toString();
        }
        ufaVar.i = arrayList;
        ufaVar.h = i;
        if (arrayList2 != null) {
            ufaVar.j = new ArrayList(arrayList2);
        }
        ufaVar.k = dafVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(ufaVar);
        W(j5Var, arrayList3, j, xa7Var, xa7Var2, null, pv1Var, z2, false, xa7Var3, null, z, i2, 0, false, mk4Var, fdaVar, j2, false, j3, j4, hd7Var, null, false);
    }

    public static void Z(j5 j5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        xl7.b0(j5Var.a).a.b(new kda(charSequence, j5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, j5 j5Var, pv1 pv1Var, xa7 xa7Var, xa7 xa7Var2, xa7 xa7Var3, hd7 hd7Var, fda fdaVar, daf dafVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        if (str == null || str.length() == 0) {
            return;
        }
        new Thread(new kea(i, i2, j, j2, j3, j4, j5Var, pv1Var, xa7Var3, xa7Var, xa7Var2, hd7Var, fdaVar, dafVar, charSequence, str, str2, arrayList, photo, storyItem, z3, z, z2)).start();
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            for (nn nnVar : (nn[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), nn.class)) {
                if (nnVar.fromEmojiKeyboard) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void i(TL_iv.RichText richText) {
        if (richText != null) {
            richText.parentRichText = null;
            TL_iv.RichText richText2 = richText.text;
            if (richText2 != null) {
                i(richText2);
            }
            ArrayList<TL_iv.RichText> arrayList = richText.texts;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    TL_iv.RichText richText3 = arrayList.get(i);
                    i++;
                    i(richText3);
                }
            }
        }
    }

    public static void j(TL_iv.PageBlock pageBlock, IdentityHashMap identityHashMap) {
        if (pageBlock == null || identityHashMap.put(pageBlock, Boolean.TRUE) != null) {
            return;
        }
        for (Field field : pageBlock.getClass().getFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                try {
                    Object obj = field.get(pageBlock);
                    if (obj instanceof TL_iv.RichText) {
                        i((TL_iv.RichText) obj);
                    } else if (obj instanceof TL_iv.PageBlock) {
                        j((TL_iv.PageBlock) obj, identityHashMap);
                    } else if (obj instanceof ghc) {
                        i(((ghc) obj).text);
                        i(((ghc) obj).credit);
                    } else if (obj instanceof List) {
                        for (Object obj2 : (List) obj) {
                            if (obj2 instanceof TL_iv.PageBlock) {
                                j((TL_iv.PageBlock) obj2, identityHashMap);
                            } else if (obj2 instanceof TL_iv.RichText) {
                                i((TL_iv.RichText) obj2);
                            } else if ((obj2 instanceof hhc) || (obj2 instanceof mhc)) {
                                for (Field field2 : obj2.getClass().getFields()) {
                                    if (!Modifier.isStatic(field2.getModifiers())) {
                                        try {
                                            Object obj3 = field2.get(obj2);
                                            if (obj3 instanceof TL_iv.RichText) {
                                                i((TL_iv.RichText) obj3);
                                            } else if (obj3 instanceof List) {
                                                for (Object obj4 : (List) obj3) {
                                                    if (obj4 instanceof TL_iv.PageBlock) {
                                                        j((TL_iv.PageBlock) obj4, identityHashMap);
                                                    }
                                                }
                                            }
                                        } catch (IllegalAccessException unused) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (IllegalAccessException unused2) {
                }
            }
        }
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) arrayList.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                    tL_documentAttributeVideo_layer159.flags = documentAttribute.flags;
                    tL_documentAttributeVideo_layer159.round_message = documentAttribute.round_message;
                    tL_documentAttributeVideo_layer159.supports_streaming = documentAttribute.supports_streaming;
                    tL_documentAttributeVideo_layer159.duration = documentAttribute.duration;
                    tL_documentAttributeVideo_layer159.w = documentAttribute.w;
                    tL_documentAttributeVideo_layer159.h = documentAttribute.h;
                    arrayList2.add(tL_documentAttributeVideo_layer159);
                } else {
                    arrayList2.add(documentAttribute);
                }
            }
        }
        return arrayList2;
    }

    public static e7c l0(ylc ylcVar, ArrayList arrayList) {
        e7c e7cVar = new e7c();
        if (ylcVar != null) {
            e7cVar.rtl = ylcVar.rtl;
            e7cVar.blocks = new ArrayList<>(ylcVar.blocks.size());
            byte b = 0;
            for (int i = 0; i < ylcVar.blocks.size(); i++) {
                e7cVar.blocks.add(x0(ylcVar.blocks.get(i)));
            }
            ArrayList<TLRPC.Photo> arrayList2 = ylcVar.photos;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                e7cVar.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList3 = ylcVar.photos;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Photo photo = arrayList3.get(i2);
                    i2++;
                    TLRPC.Photo photo2 = photo;
                    f6c f6cVar = new f6c(b);
                    f6cVar.id = photo2.id;
                    f6cVar.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    f6cVar.file_reference = bArr;
                    e7cVar.photos.add(f6cVar);
                }
            }
            ArrayList<TLRPC.Document> arrayList4 = ylcVar.documents;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                e7cVar.flags |= 8;
                ArrayList<TLRPC.Document> arrayList5 = ylcVar.documents;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document = arrayList5.get(i3);
                    i3++;
                    TLRPC.Document document2 = document;
                    i3c i3cVar = new i3c(b);
                    i3cVar.id = document2.id;
                    i3cVar.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    i3cVar.file_reference = bArr2;
                    e7cVar.documents.add(i3cVar);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                e7cVar.flags |= 16;
                e7cVar.users.addAll(arrayList);
            }
        }
        return e7cVar;
    }

    public static void m(long j, long j2, File file, File file2) {
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            FileChannel channel2 = new FileOutputStream(file2).getChannel();
            try {
                channel.position(j);
                ByteBuffer allocate = ByteBuffer.allocate(262144);
                while (j2 > 0) {
                    allocate.clear();
                    allocate.limit((int) Math.min(allocate.capacity(), j2));
                    int read = channel.read(allocate);
                    if (read <= 0) {
                        break;
                    }
                    allocate.flip();
                    channel2.write(allocate);
                    j2 -= read;
                }
                channel2.force(true);
                channel2.close();
                channel.close();
            } finally {
            }
        } catch (Throwable th) {
            if (channel != null) {
                try {
                    channel.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static daf n(long j, String str) {
        long d;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (!y21.a) {
                return null;
            }
            tg4.b("video hasn't avc1 atom");
            return null;
        }
        long length = new File(str).length();
        int B = MediaController.B(str);
        if (B == -1) {
            B = iArr[3];
        }
        float f = iArr[4];
        long j2 = iArr[5];
        int i = iArr[7];
        daf dafVar = new daf();
        dafVar.a = -1L;
        dafVar.b = -1L;
        dafVar.m = B;
        dafVar.o = str;
        dafVar.p = j;
        dafVar.n = i;
        dafVar.r = (long) Math.ceil(f);
        boolean z = true;
        int i2 = iArr[1];
        dafVar.h = i2;
        dafVar.k = i2;
        int i3 = iArr[2];
        dafVar.i = i3;
        dafVar.l = i3;
        dafVar.g = iArr[8];
        dafVar.w = (long) (f * 1000.0f);
        float max = Math.max(i2, i3);
        float f2 = 1280.0f;
        int i4 = max > 1280.0f ? 4 : max > 854.0f ? 3 : max > 640.0f ? 2 : 1;
        au3 q = au3.q(b6f.w0);
        int e = a.e();
        int round = Math.round((e == 1 ? q.p().h : e == 2 ? q.o().h : q.n().h) / (100.0f / i4));
        if (round > i4) {
            round = i4;
        }
        if (new File(str).length() < 1048576000) {
            if (round != i4 || Math.max(dafVar.h, dafVar.i) > 1280) {
                if (round == 1) {
                    f2 = 432.0f;
                } else if (round == 2) {
                    f2 = 640.0f;
                } else if (round == 3) {
                    f2 = 848.0f;
                }
                int i5 = dafVar.h;
                int i6 = dafVar.i;
                float f3 = f2 / (i5 > i6 ? i5 : i6);
                dafVar.k = Math.round((i5 * f3) / 2.0f) << 1;
                dafVar.l = Math.round((dafVar.i * f3) / 2.0f) << 1;
            } else {
                z = false;
            }
            B = MediaController.O(dafVar.i, dafVar.h, B, dafVar.l, dafVar.k);
        } else {
            z = false;
        }
        if (z) {
            dafVar.m = B;
            d = (long) ss6.d(f / 1000.0f, MediaController.q(dafVar.k, dafVar.l, B, false), 8.0f, j2);
            dafVar.q = d;
        } else {
            dafVar.k = dafVar.h;
            dafVar.l = dafVar.i;
            dafVar.m = B;
            dafVar.q = length;
            d = length;
        }
        if (d == 0) {
            dafVar.q = 1L;
        }
        return dafVar;
    }

    public static Bitmap q(int i, String str) {
        float f = i == 2 ? 1920.0f : i == 3 ? 96.0f : 512.0f;
        Bitmap r = r(str, 0L, null, false);
        if (r != null) {
            int width = r.getWidth();
            int height = r.getHeight();
            float f2 = width;
            if (f2 > f || height > f) {
                float max = Math.max(width, height) / f;
                return Bitmap.createScaledBitmap(r, (int) (f2 / max), (int) (height / max), true);
            }
        }
        return r;
    }

    public static Bitmap r(String str, long j, int[] iArr, boolean z) {
        if (z) {
            rn rnVar = new rn(new File(str), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
            Bitmap q = rnVar.q(j, z);
            if (iArr != null) {
                iArr[0] = rnVar.d[2];
            }
            rnVar.u();
            return q == null ? r(str, j, iArr, false) : q;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        Bitmap bitmap = null;
        try {
            mediaMetadataRetriever.setDataSource(str);
            bitmap = mediaMetadataRetriever.getFrameAtTime(j, 1);
            if (bitmap == null) {
                bitmap = mediaMetadataRetriever.getFrameAtTime(j, 3);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable unused2) {
            }
            throw th;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable unused3) {
        }
        return bitmap;
    }

    public static void v(j5 j5Var, boolean z, TLObject tLObject, String str, Uri uri, long j, boolean z2) {
        boolean z3;
        TLRPC.PhotoSize X;
        TLRPC.PhotoSize X2;
        if (tLObject instanceof TLRPC.TL_photo) {
            TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) tLObject;
            TLRPC.PhotoSize y = og4.y(tL_photo.sizes, 90, false, null, false);
            if ((y instanceof TLRPC.TL_photoStrippedSize) || (y instanceof TLRPC.TL_photoPathSize)) {
                z3 = true;
            } else {
                og4.I(j5Var.a);
                z3 = og4.M(y, null, true, true).exists();
            }
            TLRPC.PhotoSize y2 = og4.y(tL_photo.sizes, nm.b1(z2), false, null, false);
            og4.I(j5Var.a);
            boolean exists = og4.M(y2, null, false, true).exists();
            if (z3 && exists) {
                return;
            }
            Bitmap H = xt5.H(str, uri, nm.b1(false), nm.b1(false), true);
            if (H == null) {
                H = xt5.H(str, uri, 800.0f, 800.0f, true);
            }
            Bitmap bitmap = H;
            if (!exists && (X2 = xt5.X(y2, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(false), nm.b1(false), 80, false, 101, 101, false)) != y2) {
                tL_photo.sizes.add(0, X2);
            }
            if (!z3 && (X = xt5.X(y, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != y) {
                tL_photo.sizes.add(0, X);
            }
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        if (tLObject instanceof TLRPC.TL_document) {
            TLRPC.TL_document tL_document = (TLRPC.TL_document) tLObject;
            if ((xa7.X4(tL_document) || xa7.Z3(tL_document)) && xa7.j3(tL_document)) {
                ArrayList<TLRPC.PhotoSize> arrayList = tL_document.thumbs;
                int i = yv7.q5;
                TLRPC.PhotoSize y3 = og4.y(arrayList, yv7.q5, false, null, false);
                if ((y3 instanceof TLRPC.TL_photoStrippedSize) || (y3 instanceof TLRPC.TL_photoPathSize)) {
                    return;
                }
                og4.I(j5Var.a);
                if (og4.M(y3, null, true, true).exists()) {
                    return;
                }
                Bitmap r = r(str, j, null, false);
                if (r == null) {
                    r = q(1, str);
                }
                Bitmap bitmap2 = r;
                if (z) {
                    i = 90;
                }
                ArrayList<TLRPC.PhotoSize> arrayList2 = tL_document.thumbs;
                float f = i;
                int i2 = i > 90 ? 80 : 55;
                ThreadLocal threadLocal = xt5.I;
                arrayList2.set(0, xt5.X(y3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i2, false, 0, 0, true));
            }
        }
    }

    public static void w(String str, TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo, daf dafVar) {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            mediaMetadataRetriever.setDataSource(str);
            String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
            if (extractMetadata != null) {
                tL_documentAttributeVideo.w = Integer.parseInt(extractMetadata);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (extractMetadata2 != null) {
                tL_documentAttributeVideo.h = Integer.parseInt(extractMetadata2);
            }
            if (mediaMetadataRetriever.extractMetadata(9) != null) {
                tL_documentAttributeVideo.duration = Long.parseLong(r3) / 1000.0d;
            }
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            if (extractMetadata3 != null) {
                int intValue = Utilities.A(extractMetadata3).intValue();
                if (dafVar == null && (intValue == 90 || intValue == 270)) {
                    int i = tL_documentAttributeVideo.w;
                    tL_documentAttributeVideo.w = tL_documentAttributeVideo.h;
                    tL_documentAttributeVideo.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            tg4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    tg4.g(e4, true);
                }
            }
            try {
                MediaPlayer create = MediaPlayer.create(a.b, Uri.fromFile(new File(str)));
                if (create != null) {
                    tL_documentAttributeVideo.duration = create.getDuration() / 1000.0d;
                    tL_documentAttributeVideo.w = create.getVideoWidth();
                    tL_documentAttributeVideo.h = create.getVideoHeight();
                    create.release();
                }
            } catch (Exception e5) {
                tg4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    tg4.g(e6, true);
                }
            }
            throw th;
        }
    }

    public static boolean w0(Uri uri, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (str != null) {
            try {
                BitmapFactory.decodeFile(str, options);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } else {
            try {
                InputStream openInputStream = a.b.getContentResolver().openInputStream(uri);
                try {
                    BitmapFactory.decodeStream(openInputStream, null, options);
                    if (openInputStream != null) {
                        openInputStream.close();
                    }
                } finally {
                }
            } catch (Exception unused) {
            }
        }
        return options.outWidth < 800 && options.outHeight < 800;
    }

    public static TL_iv.PageBlock x0(TL_iv.PageBlock pageBlock) {
        g4c g4cVar;
        if (!(pageBlock instanceof TL_iv.pageBlockMap)) {
            return pageBlock;
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
        TL_iv.inputPageBlockMap inputpageblockmap = new TL_iv.inputPageBlockMap();
        t0c t0cVar = pageblockmap.geo;
        byte b = 1;
        if (t0cVar instanceof u0c) {
            g4c g4cVar2 = new g4c((byte) 0);
            g4cVar2.lat = t0cVar.lat;
            g4cVar2._long = t0cVar._long;
            int i = t0cVar.accuracy_radius;
            if (i != 0) {
                g4cVar2.flags |= 1;
                g4cVar2.accuracy_radius = i;
            }
            g4cVar = g4cVar2;
        } else {
            g4cVar = new g4c(b);
        }
        inputpageblockmap.geo = g4cVar;
        inputpageblockmap.zoom = pageblockmap.zoom;
        inputpageblockmap.w = pageblockmap.w;
        inputpageblockmap.h = pageblockmap.h;
        inputpageblockmap.caption = pageblockmap.caption;
        return inputpageblockmap;
    }

    public static void y(j5 j5Var, long j, int i) {
        nm.h3(new gz1((Object) j5Var, j, i, (byte) 5));
    }

    public final mfa A(long j) {
        return (mfa) this.H.f(j);
    }

    public final Boolean E(xa7 xa7Var, nsc nscVar) {
        return (Boolean) this.L.get(Integer.valueOf(Objects.hash(Long.valueOf(xa7.E0(xa7Var.k)), Integer.valueOf(xa7Var.j1()), Integer.valueOf(nscVar.id))));
    }

    public final long H(long j) {
        return ((Long) this.x.g(j, 0L)).longValue();
    }

    public final boolean I(int i) {
        return this.c.indexOfKey(i) >= 0 || this.d.indexOfKey(i) >= 0;
    }

    public final void K(hfa hfaVar) {
        L(hfaVar, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [org.telegram.tgnet.TLRPC$InputMedia] */
    /* JADX WARN: Type inference failed for: r0v13, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v17, types: [org.telegram.tgnet.TLRPC$InputMedia] */
    /* JADX WARN: Type inference failed for: r0v19, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v25, types: [org.telegram.tgnet.TLRPC$InputMedia] */
    public final void L(hfa hfaVar, int i) {
        k3c k3cVar;
        p3c p3cVar;
        String str;
        TLRPC.InputMedia inputMedia;
        p5c p5cVar;
        TLRPC.InputMedia inputMedia2;
        xa7 xa7Var;
        TLRPC.PhotoSize photoSize;
        ArrayList arrayList;
        TLRPC.PhotoSize photoSize2;
        int i2;
        TLRPC.InputMedia inputMedia3;
        p5c p5cVar2;
        daf dafVar;
        TLRPC.InputMedia d;
        TLRPC.PhotoSize photoSize3;
        vfa vfaVar = this;
        hfa hfaVar2 = hfaVar;
        byte b = hfaVar2.e;
        if (b == 0) {
            String str2 = hfaVar2.l;
            if (str2 != null) {
                vfaVar.d0(str2, hfaVar2);
                xt5.z().I(vfaVar.currentAccount, hfaVar2.l, "file");
                return;
            }
            TLMethod tLMethod = hfaVar2.c;
            int i3 = vfaVar.currentAccount;
            if (tLMethod != null) {
                og4.I(i3);
                String file = og4.L(hfaVar2.g).toString();
                vfaVar.d0(file, hfaVar2);
                vfaVar.getFileLoader().k0(false, 16777216, file, true);
                vfaVar.g0(hfaVar2.m);
                return;
            }
            og4.I(i3);
            String file2 = og4.L(hfaVar2.g).toString();
            if (hfaVar2.d != null && (photoSize3 = hfaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    og4.I(vfaVar.currentAccount);
                    file2 = og4.M(hfaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    vfaVar.d0(og4.t(null, hfaVar2.g), hfaVar2);
                    vfaVar.getFileLoader().Y(yt5.f(hfaVar2.g, hfaVar2.h), hfaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            vfaVar.d0(file2, hfaVar2);
            vfaVar.getFileLoader().k0(true, 16777216, file2, true);
            vfaVar.g0(hfaVar2.m);
            return;
        }
        if (b == 1) {
            daf dafVar2 = hfaVar2.o;
            if (dafVar2 != null && dafVar2.b() && hfaVar2.p) {
                xa7 xa7Var2 = hfaVar2.m;
                String str3 = xa7Var2.k.attachPath;
                TLRPC.Document I0 = xa7Var2.I0();
                if (str3 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(og4.B(4));
                    sb.append("/");
                    sb.append(I0.id);
                    sb.append(".");
                    sb.append(hfaVar2.o.O ? "webm" : "mp4");
                    str3 = sb.toString();
                }
                vfaVar.d0(str3, hfaVar2);
                hfaVar2.o.getClass();
                MediaController.x().e0(hfaVar2.m, false, true, false);
                vfaVar.g0(hfaVar2.m);
                return;
            }
            daf dafVar3 = hfaVar2.o;
            if (dafVar3 != null) {
                p3c p3cVar2 = dafVar3.x;
                i2 = 4;
                if (p3cVar2 != null) {
                    TLMethod tLMethod2 = hfaVar2.c;
                    (tLMethod2 instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod2).media : tLMethod2 instanceof bud ? ((bud) tLMethod2).media : tLMethod2 instanceof ovd ? ((ovd) tLMethod2).answer.input_media : ((cxd) tLMethod2).media).file = p3cVar2;
                    dafVar3.x = null;
                } else if (dafVar3.y != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) hfaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = dafVar3.q;
                    decryptedMessageMedia.key = dafVar3.z;
                    decryptedMessageMedia.iv = dafVar3.A;
                    y5a secretChatHelper = vfaVar.getSecretChatHelper();
                    xa7 xa7Var3 = hfaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, xa7Var3.k, hfaVar2.n, hfaVar2.o.y, hfaVar2.f, xa7Var3);
                    hfaVar2.o.y = null;
                    return;
                }
            } else {
                i2 = 4;
            }
            TLMethod tLMethod3 = hfaVar2.c;
            if (tLMethod3 == null) {
                xa7 xa7Var4 = hfaVar2.m;
                String str4 = xa7Var4.k.attachPath;
                TLRPC.Document I02 = xa7Var4.I0();
                if (str4 == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(og4.B(i2));
                    sb2.append("/");
                    str4 = ss6.r(sb2, I02.id, ".mp4");
                }
                if (hfaVar2.d != null && I02.dc_id != 0) {
                    File file4 = new File(str4);
                    if (!file4.exists()) {
                        og4 fileLoader = vfaVar.getFileLoader();
                        TLRPC.Message message = hfaVar2.m.k;
                        fileLoader.getClass();
                        file4 = og4.P(message, false, true);
                        if (file4 != null && file4.exists()) {
                            TLRPC.Message message2 = hfaVar2.m.k;
                            String absolutePath = file4.getAbsolutePath();
                            message2.attachPath = absolutePath;
                            hfaVar2.m.y0 = true;
                            str4 = absolutePath;
                        }
                    }
                    if (file4 == null || (!file4.exists() && hfaVar2.m.I0() != null)) {
                        og4 fileLoader2 = vfaVar.getFileLoader();
                        TLRPC.Document I03 = hfaVar2.m.I0();
                        fileLoader2.getClass();
                        file4 = og4.M(I03, null, false, true);
                        if (file4 != null && file4.exists()) {
                            TLRPC.Message message3 = hfaVar2.m.k;
                            String absolutePath2 = file4.getAbsolutePath();
                            message3.attachPath = absolutePath2;
                            hfaVar2.m.y0 = true;
                            str4 = absolutePath2;
                        }
                    }
                    if (file4 == null || (!file4.exists() && hfaVar2.m.I0() != null)) {
                        og4 fileLoader3 = vfaVar.getFileLoader();
                        TLRPC.Document I04 = hfaVar2.m.I0();
                        fileLoader3.getClass();
                        file4 = og4.M(I04, null, true, true);
                        if (file4 != null && file4.exists()) {
                            TLRPC.Message message4 = hfaVar2.m.k;
                            String absolutePath3 = file4.getAbsolutePath();
                            message4.attachPath = absolutePath3;
                            hfaVar2.m.y0 = true;
                            str4 = absolutePath3;
                        }
                    }
                    if (file4 == null || !file4.exists()) {
                        vfaVar.d0(og4.t(null, I02), hfaVar2);
                        vfaVar.getFileLoader().a0(I02, hfaVar2.K, 3, 0);
                        return;
                    }
                }
                String str5 = str4;
                vfaVar.d0(str5, hfaVar2);
                daf dafVar4 = hfaVar2.m.r0;
                if (dafVar4 != null) {
                    if (!dafVar4.P) {
                        if (dafVar4.b()) {
                            vfaVar.getFileLoader().j0(str5, true, false, I02.size, 33554432, false);
                        }
                    }
                    vfaVar.g0(hfaVar2.m);
                    return;
                }
                vfaVar.getFileLoader().k0(true, 33554432, str5, false);
                vfaVar.g0(hfaVar2.m);
                return;
            }
            if (tLMethod3 instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod3;
                inputMedia3 = tL_messages_sendMedia.media;
                p5cVar2 = tL_messages_sendMedia.peer;
            } else if (tLMethod3 instanceof bud) {
                bud budVar = (bud) tLMethod3;
                inputMedia3 = budVar.media;
                p5cVar2 = budVar.peer;
            } else if (tLMethod3 instanceof ovd) {
                ovd ovdVar = (ovd) tLMethod3;
                inputMedia3 = ovdVar.answer.input_media;
                p5cVar2 = ovdVar.peer;
            } else {
                cxd cxdVar = (cxd) tLMethod3;
                inputMedia3 = cxdVar.media;
                p5cVar2 = cxdVar.peer;
            }
            if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia3;
                if (!tL_inputMediaPaidMedia.extended_media.isEmpty()) {
                    inputMedia3 = tL_inputMediaPaidMedia.extended_media.get(0);
                }
            }
            if ((inputMedia3 instanceof TLRPC.TL_inputMediaPoll) && (d = up8.d((TLRPC.TL_inputMediaPoll) inputMedia3)) != null) {
                inputMedia3 = d;
            }
            p3c p3cVar3 = inputMedia3.file;
            if (p3cVar3 == null && !(inputMedia3 instanceof TLRPC.TL_inputMediaDocument) && hfaVar2.p) {
                xa7 xa7Var5 = hfaVar2.m;
                String str6 = xa7Var5.k.attachPath;
                TLRPC.Document I05 = xa7Var5.I0();
                TLRPC.TL_document tL_document = hfaVar2.m.E1;
                if (tL_document != null) {
                    I05 = tL_document;
                }
                if (str6 == null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(og4.B(i2));
                    sb3.append("/");
                    str6 = ss6.r(sb3, I05.id, ".mp4");
                }
                String str7 = str6;
                vfaVar.d0(str7, hfaVar2);
                daf dafVar5 = hfaVar2.m.r0;
                if (dafVar5 != null) {
                    if (!dafVar5.P) {
                        if (dafVar5.b()) {
                            vfaVar.getFileLoader().j0(str7, false, false, I05.size, 33554432, false);
                        }
                    }
                    vfaVar.g0(hfaVar2.m);
                    return;
                }
                vfaVar.getFileLoader().k0(false, 33554432, str7, false);
                vfaVar.g0(hfaVar2.m);
                return;
            }
            e6c e6cVar = inputMedia3.video_cover;
            if (e6cVar == null && hfaVar2.j == null && hfaVar2.i != null && hfaVar2.q) {
                String str8 = og4.B(i2) + "/" + hfaVar2.i.location.volume_id + "_" + hfaVar2.i.location.local_id + ".jpg";
                vfaVar.d0(str8, hfaVar2);
                vfaVar.getFileLoader().k0(false, 16777216, str8, true);
                vfaVar.g0(hfaVar2.m);
                return;
            }
            if (hfaVar2.k && (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) && p3cVar3 != null && hfaVar2.j != null) {
                l4e l4eVar = new l4e();
                l4eVar.peer = p5cVar2;
                inputMedia3.flags &= -65;
                inputMedia3.video_cover = null;
                l4eVar.media = inputMedia3;
                vfaVar.getConnectionsManager().sendRequest(l4eVar, new ln3(vfaVar, hfaVar2, inputMedia3.spoiler, inputMedia3.ttl_seconds));
                return;
            }
            if (e6cVar == null && hfaVar2.j != null && hfaVar2.q) {
                l4e l4eVar2 = new l4e();
                l4eVar2.peer = p5cVar2;
                TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                tL_inputMediaUploadedPhoto.file = hfaVar2.j;
                l4eVar2.media = tL_inputMediaUploadedPhoto;
                vfaVar.getConnectionsManager().sendRequest(l4eVar2, new pea(vfaVar, inputMedia3, hfaVar2, r8 ? (byte) 1 : (byte) 0));
                return;
            }
            xa7 xa7Var6 = hfaVar2.m;
            String str9 = og4.B(i2) + "/" + hfaVar2.g.location.volume_id + "_" + hfaVar2.g.location.local_id + "." + ((xa7Var6 == null || (dafVar = xa7Var6.r0) == null || !dafVar.O) ? "jpg" : "webp");
            vfaVar.d0(str9, hfaVar2);
            vfaVar.getFileLoader().k0(false, 16777216, str9, true);
            vfaVar.g0(hfaVar2.m);
            return;
        }
        if (b == 2) {
            String str10 = hfaVar2.l;
            if (str10 != null) {
                vfaVar.d0(str10, hfaVar2);
                xt5.z().I(vfaVar.currentAccount, hfaVar2.l, "gif");
                return;
            }
            TLMethod tLMethod4 = hfaVar2.c;
            if (tLMethod4 != null) {
                TLRPC.InputMedia inputMedia4 = tLMethod4 instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod4).media : tLMethod4 instanceof bud ? ((bud) tLMethod4).media : tLMethod4 instanceof ovd ? ((ovd) tLMethod4).answer.input_media : ((cxd) tLMethod4).media;
                if (inputMedia4.file == null) {
                    String str11 = hfaVar2.m.k.attachPath;
                    vfaVar.d0(str11, hfaVar2);
                    vfaVar.getFileLoader().k0(hfaVar2.c == null, 67108864, str11, false);
                    vfaVar.g0(hfaVar2.m);
                    return;
                }
                if (inputMedia4.thumb != null || (photoSize2 = hfaVar2.g) == null || (photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    return;
                }
                String str12 = og4.B(4) + "/" + hfaVar2.g.location.volume_id + "_" + hfaVar2.g.location.local_id + ".jpg";
                vfaVar.d0(str12, hfaVar2);
                vfaVar.getFileLoader().k0(false, 16777216, str12, true);
                vfaVar.g0(hfaVar2.m);
                return;
            }
            xa7 xa7Var7 = hfaVar2.m;
            String str13 = xa7Var7.k.attachPath;
            TLRPC.Document I06 = xa7Var7.I0();
            if (hfaVar2.d != null && I06.dc_id != 0) {
                File file5 = new File(str13);
                if (!file5.exists()) {
                    og4 fileLoader4 = vfaVar.getFileLoader();
                    TLRPC.Message message5 = hfaVar2.m.k;
                    fileLoader4.getClass();
                    file5 = og4.P(message5, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message6 = hfaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        message6.attachPath = absolutePath4;
                        hfaVar2.m.y0 = true;
                        str13 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && hfaVar2.m.I0() != null)) {
                    og4 fileLoader5 = vfaVar.getFileLoader();
                    TLRPC.Document I07 = hfaVar2.m.I0();
                    fileLoader5.getClass();
                    file5 = og4.M(I07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message7 = hfaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        message7.attachPath = absolutePath5;
                        hfaVar2.m.y0 = true;
                        str13 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && hfaVar2.m.I0() != null)) {
                    og4 fileLoader6 = vfaVar.getFileLoader();
                    TLRPC.Document I08 = hfaVar2.m.I0();
                    fileLoader6.getClass();
                    file5 = og4.M(I08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message8 = hfaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        message8.attachPath = absolutePath6;
                        hfaVar2.m.y0 = true;
                        str13 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    vfaVar.d0(og4.t(null, I06), hfaVar2);
                    vfaVar.getFileLoader().a0(I06, hfaVar2.K, 3, 0);
                    return;
                }
            }
            vfaVar.d0(str13, hfaVar2);
            vfaVar.getFileLoader().k0(true, 67108864, str13, false);
            vfaVar.g0(hfaVar2.m);
            return;
        }
        if (b == 3) {
            String str14 = hfaVar2.m.k.attachPath;
            vfaVar.d0(str14, hfaVar2);
            vfaVar.getFileLoader().k0(hfaVar2.c == null, ConnectionsManager.FileTypeAudio, str14, true);
            vfaVar.g0(hfaVar2.m);
            return;
        }
        if (b != 4) {
            if (b == 5) {
                String str15 = "stickerset_" + hfaVar2.m.j1();
                h0e h0eVar = new h0e();
                h0eVar.stickerset = (x7c) hfaVar2.K;
                vfaVar.getConnectionsManager().sendRequest(h0eVar, new zv8(vfaVar, hfaVar2, str15, (byte) 9));
                vfaVar.d0(str15, hfaVar2);
                return;
            }
            return;
        }
        boolean z = i < 0;
        if (hfaVar2.p || hfaVar2.q) {
            int size = i < 0 ? hfaVar2.x.size() - 1 : i;
            xa7 xa7Var8 = (xa7) hfaVar2.x.get(size);
            TLRPC.Document I09 = xa7Var8.I0();
            if (I09 == null && (xa7.r1(xa7Var8) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) xa7.r1(xa7Var8);
                efc efcVar = size >= tL_messageMediaPaidMedia.extended_media.size() ? null : tL_messageMediaPaidMedia.extended_media.get(size);
                TLRPC.MessageMedia messageMedia = efcVar instanceof ffc ? ((ffc) efcVar).media : null;
                I09 = messageMedia == null ? null : messageMedia.document;
            }
            if (I09 == null && (xa7.r1(xa7Var8) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.MessageMedia f = up8.f((TLRPC.TL_messageMediaPoll) xa7.r1(xa7Var8), ((Integer) hfaVar2.C.get(size)).intValue());
                I09 = f == null ? null : f.document;
            }
            if (I09 != null) {
                daf dafVar6 = hfaVar2.o;
                if (dafVar6 != null && dafVar6.b() && hfaVar2.p) {
                    String str16 = xa7Var8.k.attachPath;
                    if (str16 == null) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(og4.B(4));
                        sb4.append("/");
                        str16 = ss6.r(sb4, I09.id, ".mp4");
                    }
                    vfaVar.d0(str16, hfaVar2);
                    hfaVar2.E.put(xa7Var8, str16);
                    hfaVar2.E.put(str16.concat("_i"), xa7Var8);
                    TLRPC.PhotoSize photoSize4 = hfaVar2.g;
                    if (photoSize4 != null && photoSize4.location != null) {
                        hfaVar2.E.put(str16.concat("_t"), hfaVar2.g);
                    }
                    TLRPC.PhotoSize photoSize5 = hfaVar2.i;
                    if (photoSize5 != null && photoSize5.location != null) {
                        hfaVar2.E.put(str16.concat("_ct"), hfaVar2.i);
                    }
                    hfaVar2.o.getClass();
                    MediaController.x().e0(xa7Var8, false, true, false);
                    hfaVar2.m = xa7Var8;
                    vfaVar.g0(xa7Var8);
                } else {
                    String str17 = xa7Var8.k.attachPath;
                    if (str17 == null) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(og4.B(4));
                        sb5.append("/");
                        str = "_i";
                        str17 = ss6.r(sb5, I09.id, ".mp4");
                    } else {
                        str = "_i";
                    }
                    TLMethod tLMethod5 = hfaVar2.c;
                    if (tLMethod5 != null) {
                        if (tLMethod5 instanceof y2e) {
                            y2e y2eVar = (y2e) tLMethod5;
                            p5cVar = y2eVar.peer;
                            inputMedia = y2eVar.multi_media.get(size).media;
                        } else if (tLMethod5 instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod5;
                            p5cVar = tL_messages_sendMedia2.peer;
                            TLRPC.InputMedia inputMedia5 = tL_messages_sendMedia2.media;
                            if (inputMedia5 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia5).extended_media.get(size);
                            } else {
                                if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                                    inputMedia = up8.e((TLRPC.TL_inputMediaPoll) inputMedia5, ((Integer) hfaVar2.C.get(size)).intValue());
                                }
                                inputMedia = null;
                            }
                        } else if (tLMethod5 instanceof bud) {
                            bud budVar2 = (bud) tLMethod5;
                            p5cVar = budVar2.peer;
                            TLRPC.InputMedia inputMedia6 = budVar2.media;
                            if (inputMedia6 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia6).extended_media.get(size);
                            } else {
                                if (inputMedia6 instanceof TLRPC.TL_inputMediaPoll) {
                                    inputMedia = up8.e((TLRPC.TL_inputMediaPoll) inputMedia6, ((Integer) hfaVar2.C.get(size)).intValue());
                                }
                                inputMedia = null;
                            }
                        } else {
                            inputMedia = null;
                            p5cVar = null;
                        }
                        if (inputMedia == null || inputMedia.file != null || (inputMedia instanceof TLRPC.TL_inputMediaDocument) || !hfaVar2.p) {
                            String str18 = str;
                            String str19 = str17;
                            TLRPC.PhotoSize photoSize6 = hfaVar2.i;
                            if (photoSize6 != null) {
                                photoSize = photoSize6;
                                if (hfaVar2.j == null && inputMedia != null && inputMedia.video_cover == null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(og4.B(4));
                                    sb6.append("/");
                                    TLRPC.InputMedia inputMedia7 = inputMedia;
                                    sb6.append(hfaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    sb6.append(hfaVar2.i.location.local_id);
                                    sb6.append(".jpg");
                                    String sb7 = sb6.toString();
                                    vfaVar.d0(sb7, hfaVar2);
                                    TLRPC.PhotoSize photoSize7 = hfaVar2.i;
                                    if (photoSize7 != null && photoSize7.location != null) {
                                        StringBuilder sb8 = new StringBuilder();
                                        sb8.append(og4.B(4));
                                        sb8.append("/");
                                        sb8.append(hfaVar2.i.location.volume_id);
                                        sb8.append("_");
                                        String k = emb.k(sb8, hfaVar2.i.location.local_id, ".jpg");
                                        hfaVar2.E.put(str19.concat("_ct"), hfaVar2.i);
                                        hfaVar2.E.put(k.concat("_doc"), str19);
                                    }
                                    hfaVar2.E.put(sb7.concat("_o"), str19);
                                    hfaVar2.E.put(str19.concat(str18), xa7Var8);
                                    hfaVar2.E.put(xa7Var8, sb7);
                                    hfaVar2.E.put(sb7, inputMedia7);
                                    vfaVar.getFileLoader().k0(false, 16777216, sb7, true);
                                    vfaVar.g0(xa7Var8);
                                } else {
                                    inputMedia2 = inputMedia;
                                    xa7Var = xa7Var8;
                                }
                            } else {
                                inputMedia2 = inputMedia;
                                xa7Var = xa7Var8;
                                photoSize = photoSize6;
                            }
                            if (photoSize != null && hfaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null && (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputMedia2.file != null && (hfaVar2.c instanceof y2e) && (arrayList = hfaVar2.D) != null && size >= 0 && size < arrayList.size() && Boolean.TRUE.equals(hfaVar2.D.get(size))) {
                                p3c p3cVar4 = hfaVar2.j;
                                inputMedia2.flags &= -65;
                                inputMedia2.video_cover = null;
                                l4e l4eVar3 = new l4e();
                                l4eVar3.peer = p5cVar;
                                l4eVar3.media = inputMedia2;
                                hfaVar2 = hfaVar;
                                vfaVar.getConnectionsManager().sendRequest(l4eVar3, new av(vfaVar, p3cVar4, (TLRPC.TL_inputMediaUploadedDocument) inputMedia2, hfaVar, size, str19));
                                vfaVar = this;
                            } else if (hfaVar2.i == null || hfaVar2.j == null || inputMedia2 == null || inputMedia2.video_cover != null) {
                                vfaVar = this;
                                TLRPC.InputMedia inputMedia8 = inputMedia2;
                                if (hfaVar2.g != null) {
                                    String str20 = og4.B(4) + "/" + hfaVar2.g.location.volume_id + "_" + hfaVar2.g.location.local_id + ".jpg";
                                    vfaVar.d0(str20, hfaVar2);
                                    hfaVar2.E.put(str20.concat("_o"), str19);
                                    hfaVar2.E.put(xa7Var, str20);
                                    hfaVar2.E.put(str20, inputMedia8);
                                    vfaVar.getFileLoader().k0(false, 16777216, str20, true);
                                    vfaVar.g0(xa7Var);
                                }
                            } else {
                                l4e l4eVar4 = new l4e();
                                l4eVar4.peer = p5cVar;
                                TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto2 = new TLRPC.TL_inputMediaUploadedPhoto();
                                tL_inputMediaUploadedPhoto2.file = hfaVar2.j;
                                l4eVar4.media = tL_inputMediaUploadedPhoto2;
                                vfaVar = this;
                                getConnectionsManager().sendRequest(l4eVar4, new hp0((Object) vfaVar, (Object) inputMedia2, (Object) hfaVar2, (Object) str19, (Object) xa7Var, (byte) 16));
                            }
                        } else {
                            vfaVar.d0(str17, hfaVar2);
                            hfaVar2.E.put(xa7Var8, str17);
                            hfaVar2.E.put(str17, inputMedia);
                            hfaVar2.E.put(str17.concat(str), xa7Var8);
                            TLRPC.PhotoSize photoSize8 = hfaVar2.g;
                            if (photoSize8 != null && photoSize8.location != null) {
                                hfaVar2.E.put(str17.concat("_t"), hfaVar2.g);
                            }
                            TLRPC.PhotoSize photoSize9 = hfaVar2.i;
                            if (photoSize9 != null && photoSize9.location != null) {
                                StringBuilder sb9 = new StringBuilder();
                                sb9.append(og4.B(4));
                                sb9.append("/");
                                sb9.append(hfaVar2.i.location.volume_id);
                                sb9.append("_");
                                String k2 = emb.k(sb9, hfaVar2.i.location.local_id, ".jpg");
                                hfaVar2.E.put(str17.concat("_ct"), hfaVar2.i);
                                hfaVar2.E.put(k2.concat("_doc"), str17);
                            }
                            daf dafVar7 = xa7Var8.r0;
                            if (dafVar7 == null || !dafVar7.b()) {
                                vfaVar.getFileLoader().k0(false, 33554432, str17, false);
                            } else {
                                vfaVar.getFileLoader().j0(str17, false, false, I09.size, 33554432, false);
                            }
                            vfaVar.g0(xa7Var8);
                        }
                    } else {
                        String str21 = str17;
                        TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) hfaVar2.d;
                        vfaVar.d0(str21, hfaVar2);
                        hfaVar2.E.put(xa7Var8, str21);
                        hfaVar2.E.put(str21, tL_messages_sendEncryptedMultiMedia.files.get(size));
                        hfaVar2.E.put(str21.concat(str), xa7Var8);
                        TLRPC.PhotoSize photoSize10 = hfaVar2.g;
                        if (photoSize10 != null && photoSize10.location != null) {
                            hfaVar2.E.put(str21.concat("_t"), hfaVar2.g);
                        }
                        daf dafVar8 = xa7Var8.r0;
                        if (dafVar8 == null || !dafVar8.b()) {
                            vfaVar.getFileLoader().k0(true, 33554432, str21, false);
                        } else {
                            vfaVar.getFileLoader().j0(str21, true, false, I09.size, 33554432, false);
                        }
                        vfaVar.g0(xa7Var8);
                    }
                }
                p3cVar = null;
                hfaVar2.o = null;
                hfaVar2.g = null;
                hfaVar2.i = null;
            } else {
                String str22 = hfaVar2.l;
                if (str22 != null) {
                    vfaVar.d0(str22, hfaVar2);
                    hfaVar2.E.put(xa7Var8, hfaVar2.l);
                    hfaVar2.E.put(hfaVar2.l, xa7Var8);
                    xt5.z().I(vfaVar.currentAccount, hfaVar2.l, "file");
                    p3cVar = null;
                    hfaVar2.l = null;
                } else {
                    TLMethod tLMethod6 = hfaVar2.c;
                    if (tLMethod6 instanceof y2e) {
                        k3cVar = ((y2e) tLMethod6).multi_media.get(size).media;
                    } else {
                        if (tLMethod6 instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.InputMedia inputMedia9 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                            if (inputMedia9 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                k3cVar = ((TLRPC.TL_inputMediaPaidMedia) inputMedia9).extended_media.get(size);
                            } else {
                                TLRPC.InputMedia inputMedia10 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                                if (inputMedia10 instanceof TLRPC.TL_inputMediaPoll) {
                                    k3cVar = up8.e((TLRPC.TL_inputMediaPoll) inputMedia10, ((Integer) hfaVar2.C.get(size)).intValue());
                                }
                            }
                        }
                        if (tLMethod6 instanceof bud) {
                            TLRPC.InputMedia inputMedia11 = ((bud) tLMethod6).media;
                            if (inputMedia11 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                k3cVar = ((TLRPC.TL_inputMediaPaidMedia) inputMedia11).extended_media.get(size);
                            } else {
                                TLRPC.InputMedia inputMedia12 = ((bud) tLMethod6).media;
                                if (inputMedia12 instanceof TLRPC.TL_inputMediaPoll) {
                                    k3cVar = up8.e((TLRPC.TL_inputMediaPoll) inputMedia12, ((Integer) hfaVar2.C.get(size)).intValue());
                                }
                            }
                        }
                        k3cVar = ((TLRPC.TL_messages_sendEncryptedMultiMedia) hfaVar2.d).files.get(size);
                    }
                    og4.I(vfaVar.currentAccount);
                    String file6 = og4.L(hfaVar2.g).toString();
                    vfaVar.d0(file6, hfaVar2);
                    hfaVar2.E.put(file6, k3cVar);
                    hfaVar2.E.put(xa7Var8, file6);
                    vfaVar.getFileLoader().k0(hfaVar2.d != null, 16777216, file6, true);
                    vfaVar.g0(xa7Var8);
                    p3cVar = null;
                    hfaVar2.g = null;
                }
            }
            hfaVar2.j = p3cVar;
            hfaVar2.p = false;
            hfaVar2.q = false;
        } else if (!hfaVar2.x.isEmpty()) {
            vfaVar.e0(((xa7) h50.g(1, hfaVar2.x)).k, hfaVar2.G != 0);
        }
        vfaVar.s0(hfaVar2, z);
    }

    public final void M(TLMethod tLMethod, xa7 xa7Var, String str, hfa hfaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLMethod, xa7Var, str, null, false, hfaVar, obj, hashMap, z);
    }

    public final void N(TLMethod tLMethod, final xa7 xa7Var, final String str, final hfa hfaVar, final boolean z, final hfa hfaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        hfa x;
        ArrayList arrayList;
        TLMethod tLMethod2 = tLMethod;
        if (tLMethod2 instanceof ovd) {
            ovd ovdVar = (ovd) tLMethod;
            TLRPC.InputMedia inputMedia = ovdVar.answer.input_media;
            if ((inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) || (inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto)) {
                l4e l4eVar = new l4e();
                l4eVar.peer = ovdVar.peer;
                l4eVar.media = ovdVar.answer.input_media;
                getConnectionsManager().sendRequest(l4eVar, new hea(this, ovdVar, tLMethod, xa7Var, str, hfaVar, z, hfaVar2, obj, hashMap, z2));
                return;
            }
            tLMethod2 = tLMethod;
        }
        if (!(tLMethod2 instanceof cxd) && z && (x = x(xa7Var.j1(), xa7.E0(xa7Var.k))) != null) {
            boolean z3 = hfaVar != null ? hfaVar.H : false;
            ifa ifaVar = new ifa();
            ifaVar.a = tLMethod2;
            ifaVar.b = xa7Var;
            ifaVar.d = str;
            ifaVar.g = hfaVar2;
            ifaVar.h = obj;
            ifaVar.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(ifaVar);
            if (hfaVar == null || (arrayList = hfaVar.b) == null) {
                return;
            }
            x.b.addAll(arrayList);
            return;
        }
        TLRPC.Message message = xa7Var.k;
        e0(message, z2);
        o5b v = o5b.v(this.currentAccount, false);
        lda ldaVar = new lda(this, tLMethod2, xa7Var, str, hfaVar, z, hfaVar2, obj, hashMap, z2, (byte) 1);
        if (xa7Var.k != null) {
            int j1 = xa7Var.j1();
            if (o5b.l(tLMethod) > 0 && v.Q.remove(Integer.valueOf(j1))) {
                v.R.put(Integer.valueOf(j1), ldaVar);
                return;
            }
        }
        if (sr0.b(this.currentAccount).a(tLMethod, Collections.singletonList(xa7Var), new lda(this, tLMethod, xa7Var, str, hfaVar, z, hfaVar2, obj, hashMap, z2, (byte) 2))) {
            if (u74.g(this.currentAccount).a(tLMethod, Collections.singletonList(xa7Var), new d8f() { // from class: iea
                @Override // d8f
                public final void a(Object obj2) {
                    boolean z4 = z2;
                    vfa.this.N((TLMethod) obj2, xa7Var, str, hfaVar, z, hfaVar2, obj, hashMap, z4);
                }
            })) {
                message.reqId = getConnectionsManager().sendRequest((TLMethod<?>) tLMethod, new hea(this, tLMethod, xa7Var, str, hfaVar, z, hfaVar2, obj, hashMap, z2, message), new dx9((Object) this, (Object) message, (byte) 8), (tLMethod instanceof TLRPC.TL_messages_sendMessage ? 128 : 0) | 68);
                if (hfaVar != null) {
                    hfaVar.d();
                }
            }
        }
    }

    public final void O(final TLMethod tLMethod, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final hfa hfaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((xa7) arrayList.get(i)).k, z);
        }
        final byte b = 0;
        if (o5b.v(this.currentAccount, false).a(tLMethod, arrayList, new Runnable(this) { // from class: bea
            public final /* synthetic */ vfa b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, hfaVar, z);
                        break;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, hfaVar, z);
                        break;
                }
            }
        })) {
            final byte b2 = 1;
            if (sr0.b(this.currentAccount).a(tLMethod, arrayList, new Runnable(this) { // from class: bea
                public final /* synthetic */ vfa b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.O(tLMethod, arrayList, arrayList2, arrayList3, hfaVar, z);
                            break;
                        default:
                            this.b.O(tLMethod, arrayList, arrayList2, arrayList3, hfaVar, z);
                            break;
                    }
                }
            }) && u74.g(this.currentAccount).a(tLMethod, arrayList, new ly8(this, arrayList, arrayList2, arrayList3, hfaVar, z))) {
                getConnectionsManager().sendRequest((TLMethod<?>) tLMethod, new jn6(this, arrayList3, tLMethod, arrayList, arrayList2, hfaVar, z), (QuickAckDelegate) null, 68);
            }
        }
    }

    public final void P(long j, Uri uri, ArrayList arrayList, b86 b86Var) {
        if (this.H.f(j) != null) {
            b86Var.run(0L);
            return;
        }
        if (fj3.y(j)) {
            long j2 = -j;
            tub O0 = getMessagesController().O0(Long.valueOf(j2));
            if (O0 != null && !O0.megagroup) {
                getMessagesController().R(null, j2, null, new yu((Object) this, (Object) uri, (Object) arrayList, (Object) b86Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new mg7((Object) this, (Object) arrayList, j, (Object) uri, (Object) b86Var, (byte) 14)).start();
    }

    public final void a(gxd gxdVar, long j) {
        if (j != 0) {
            p5c n1 = getMessagesController().n1(j);
            t6c t6cVar = gxdVar.reply_to;
            if (t6cVar == null) {
                b7c b7cVar = new b7c();
                gxdVar.reply_to = b7cVar;
                b7cVar.monoforum_peer_id = n1;
            } else if (t6cVar instanceof v6c) {
                t6cVar.monoforum_peer_id = n1;
                t6cVar.flags |= 32;
            }
        }
    }

    public final void b(x2e x2eVar, long j) {
        if (j != 0) {
            p5c n1 = getMessagesController().n1(j);
            t6c t6cVar = x2eVar.reply_to;
            if (t6cVar == null) {
                b7c b7cVar = new b7c();
                x2eVar.reply_to = b7cVar;
                b7cVar.monoforum_peer_id = n1;
            } else if (t6cVar instanceof v6c) {
                t6cVar.monoforum_peer_id = n1;
                t6cVar.flags |= 32;
            }
        }
    }

    public final void b0(xa7 xa7Var, long j, long j2, long j3, hd7 hd7Var) {
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            TLRPC.MessageMedia messageMedia = message.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaEmpty) || (messageMedia instanceof TLRPC.TL_messageMediaWebPage) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                if (message.message == null) {
                    if (fj3.B(j)) {
                        p0(ss6.t(xa7Var), j, true, false, true, 0, 0, null, -1, j2, j3, hd7Var);
                        return;
                    }
                    return;
                }
                j2d j2dVar = messageMedia instanceof TLRPC.TL_messageMediaWebPage ? messageMedia.webpage : null;
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < xa7Var.k.entities.size(); i++) {
                        TLRPC.MessageEntity messageEntity = xa7Var.k.entities.get(i);
                        if ((messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            arrayList.add(messageEntity);
                        }
                    }
                }
                tfa c = tfa.c(xa7Var.k.message, j, xa7Var.C, null, j2dVar, true, arrayList, null, null, true, 0, 0, null, false);
                c.S = j2;
                c.T = j3;
                c.V = hd7Var;
                q0(c);
                return;
            }
            if (fj3.B(j)) {
                TLRPC.Message message2 = xa7Var.k;
                if (message2.peer_id != null) {
                    TLRPC.MessageMedia messageMedia2 = message2.media;
                    if ((messageMedia2.photo instanceof TLRPC.TL_photo) || (messageMedia2.document instanceof TLRPC.TL_document)) {
                        hashMap = new HashMap();
                        hashMap.put("parentObject", "sent_" + xa7Var.k.peer_id.channel_id + "_" + xa7Var.j1() + "_" + xa7.E0(xa7Var.k) + "_" + xa7Var.D + "_" + xa7Var.a2());
                    }
                }
            }
            HashMap hashMap2 = hashMap;
            TLRPC.Message message3 = xa7Var.k;
            TLRPC.MessageMedia messageMedia3 = message3.media;
            TLRPC.Photo photo = messageMedia3.photo;
            if (photo instanceof TLRPC.TL_photo) {
                tfa d = tfa.d(null, message3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, xa7Var.C, null, null, true, null, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, xa7Var, null, false, false);
                d.S = j2;
                d.T = j3;
                d.V = hd7Var;
                q0(d);
                return;
            }
            TLRPC.Document document = messageMedia3.document;
            if (document instanceof TLRPC.TL_document) {
                tfa g = tfa.g((TLRPC.TL_document) document, null, message3.attachPath, j, xa7Var.C, null, message3.message, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, xa7Var, null, false);
                g.S = j2;
                g.T = j3;
                g.V = hd7Var;
                q0(g);
                return;
            }
            if ((messageMedia3 instanceof TLRPC.TL_messageMediaVenue) || (messageMedia3 instanceof TLRPC.TL_messageMediaGeo)) {
                tfa e = tfa.e(messageMedia3, j, xa7Var.C, null, null, null, true, 0);
                e.S = j2;
                e.T = j3;
                e.V = hd7Var;
                q0(e);
                return;
            }
            if (messageMedia3.phone_number == null) {
                if (fj3.B(j)) {
                    return;
                }
                p0(ss6.t(xa7Var), j, true, false, true, 0, 0, null, -1, j2, j3, hd7Var);
                return;
            }
            TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
            TLRPC.MessageMedia messageMedia4 = xa7Var.k.media;
            tL_userContact_old2.phone = messageMedia4.phone_number;
            tL_userContact_old2.first_name = messageMedia4.first_name;
            tL_userContact_old2.last_name = messageMedia4.last_name;
            tL_userContact_old2.id = messageMedia4.user_id;
            tfa b = tfa.b(tL_userContact_old2, j, xa7Var.C, null, null, null, true, 0, 0);
            b.T = j3;
            b.V = hd7Var;
            b.S = j2;
            q0(b);
        }
    }

    public final void c(y2e y2eVar, long j) {
        if (j != 0) {
            p5c n1 = getMessagesController().n1(j);
            t6c t6cVar = y2eVar.reply_to;
            if (t6cVar != null) {
                if (t6cVar instanceof v6c) {
                    t6cVar.monoforum_peer_id = n1;
                    t6cVar.flags |= 32;
                    return;
                }
                return;
            }
            b7c b7cVar = new b7c();
            y2eVar.reply_to = b7cVar;
            b7cVar.monoforum_peer_id = n1;
            y2eVar.flags |= 1;
        }
    }

    public final void c0(int i) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        sparseArray.remove(i);
        if (size == 0 || sparseArray.size() != 0) {
            return;
        }
        xl7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new lj7(messagesStorage, (byte) 27));
    }

    public final void d(TLRPC.TL_messages_sendMedia tL_messages_sendMedia, long j) {
        if (j != 0) {
            p5c n1 = getMessagesController().n1(j);
            t6c t6cVar = tL_messages_sendMedia.reply_to;
            if (t6cVar != null) {
                if (t6cVar instanceof v6c) {
                    t6cVar.monoforum_peer_id = n1;
                    t6cVar.flags |= 32;
                    return;
                }
                return;
            }
            b7c b7cVar = new b7c();
            tL_messages_sendMedia.reply_to = b7cVar;
            b7cVar.monoforum_peer_id = n1;
            tL_messages_sendMedia.flags |= 1;
        }
    }

    public final void d0(String str, hfa hfaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(hfaVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:452:0x0a20, code lost:
    
        if (r4.I0() != null) goto L403;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0176  */
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa7 xa7Var;
        char c;
        String str;
        ArrayList arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ofa ofaVar;
        char c2;
        String str2;
        qfa qfaVar;
        ArrayList arrayList2;
        TLRPC.InputMedia inputMedia;
        p3c p3cVar;
        String str3;
        int i8;
        String str4;
        String str5;
        k3c k3cVar;
        TLObject tLObject;
        int i9;
        TLRPC.TL_decryptedMessage tL_decryptedMessage;
        String str6;
        int i10;
        HashMap hashMap;
        HashMap hashMap2;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize photoSize2;
        TLRPC.PhotoSize photoSize3;
        TLRPC.PhotoSize photoSize4;
        TLRPC.PhotoSize photoSize5;
        xa7 xa7Var2;
        daf dafVar;
        vfa vfaVar = this;
        int i11 = 0;
        boolean z = 1;
        if (i == yv7.Y1) {
            String str7 = (String) objArr[0];
            mfa mfaVar = (mfa) vfaVar.y.get(str7);
            if (mfaVar != null) {
                mfaVar.a(str7, ((Long) objArr[1]).longValue(), r3.longValue() / ((Long) objArr[2]).longValue());
            }
            qfa qfaVar2 = (qfa) vfaVar.I.get(str7);
            if (qfaVar2 != null) {
                qfaVar2.a(str7, ((Long) objArr[1]).longValue(), r2.longValue() / ((Long) objArr[2]).longValue());
                return;
            }
            return;
        }
        byte b = 3;
        String str8 = "_t";
        int i12 = -1;
        if (i != yv7.W1) {
            boolean z2 = true;
            if (i == yv7.X1) {
                String str9 = (String) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                mfa mfaVar2 = (mfa) vfaVar.y.get(str9);
                if (mfaVar2 != null) {
                    vfa vfaVar2 = mfaVar2.q;
                    if (str9.equals(mfaVar2.a)) {
                        vfaVar2.H.l(mfaVar2.j);
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.code = 400;
                        tL_error.text = "IMPORT_UPLOAD_FAILED";
                        vfaVar2.getNotificationCenter().k(yv7.x1, Long.valueOf(mfaVar2.j), new w0e(), tL_error);
                    } else {
                        mfaVar2.c.remove(str9);
                    }
                }
                qfa qfaVar3 = (qfa) vfaVar.I.get(str9);
                if (qfaVar3 != null && (ofaVar = (ofa) qfaVar3.a.remove(str9)) != null) {
                    qfaVar3.d.remove(ofaVar);
                }
                ArrayList arrayList3 = (ArrayList) vfaVar.a.get(str9);
                if (arrayList3 != null) {
                    while (i7 < arrayList3.size()) {
                        hfa hfaVar = (hfa) arrayList3.get(i7);
                        if (booleanValue) {
                            i7 = hfaVar.d == null ? i7 + 1 : 0;
                            hfaVar.c();
                            arrayList3.remove(i7);
                            i7--;
                        } else {
                            if (hfaVar.c == null) {
                            }
                            hfaVar.c();
                            arrayList3.remove(i7);
                            i7--;
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        vfaVar.a.remove(str9);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == yv7.c2) {
                xa7 xa7Var3 = (xa7) objArr[0];
                if (xa7Var3.j1() != 0) {
                    ArrayList arrayList4 = (ArrayList) vfaVar.a.get(xa7Var3.k.attachPath);
                    if (arrayList4 != null) {
                        int i13 = 0;
                        while (true) {
                            if (i13 >= arrayList4.size()) {
                                break;
                            }
                            hfa hfaVar2 = (hfa) arrayList4.get(i13);
                            if (hfaVar2.e == 4) {
                                int indexOf = hfaVar2.x.indexOf(xa7Var3);
                                hfaVar2.g = (TLRPC.PhotoSize) hfaVar2.E.get(xa7Var3.k.attachPath + "_t");
                                if (hfaVar2.E.containsKey(xa7Var3.k.attachPath + "_ct")) {
                                    hfaVar2.i = (TLRPC.PhotoSize) hfaVar2.E.get(xa7Var3.k.attachPath + "_ct");
                                }
                                hfaVar2.p = z2;
                                vfaVar.L(hfaVar2, indexOf);
                                arrayList4.remove(i13);
                            } else {
                                if (hfaVar2.m == xa7Var3) {
                                    hfaVar2.o = null;
                                    vfaVar.L(hfaVar2, -1);
                                    arrayList4.remove(i13);
                                    break;
                                }
                                i13++;
                                z2 = true;
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            vfaVar.a.remove(xa7Var3.k.attachPath);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == yv7.d2) {
                xa7 xa7Var4 = (xa7) objArr[0];
                if (xa7Var4.j1() != 0) {
                    String str10 = (String) objArr[1];
                    long longValue = ((Long) objArr[2]).longValue();
                    long longValue2 = ((Long) objArr[3]).longValue();
                    vfaVar.getFileLoader().p(str10, fj3.B(xa7.E0(xa7Var4.k)), longValue, longValue2, (Float) objArr[4]);
                    if (longValue2 == 0 || (arrayList = (ArrayList) vfaVar.a.get(xa7Var4.k.attachPath)) == null) {
                        return;
                    }
                    for (int i14 = 0; i14 < arrayList.size(); i14++) {
                        hfa hfaVar3 = (hfa) arrayList.get(i14);
                        if (hfaVar3.e == 4) {
                            int i15 = 0;
                            while (true) {
                                if (i15 >= hfaVar3.x.size()) {
                                    break;
                                }
                                xa7 xa7Var5 = (xa7) hfaVar3.x.get(i15);
                                if (xa7Var5 == xa7Var4) {
                                    hfaVar3.m.t0 = true;
                                    xa7Var5.k.params.remove("ve");
                                    TLRPC.Document I0 = hfaVar3.m.I0();
                                    if (I0 != null) {
                                        I0.size = longValue2;
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.add(xa7Var5.k);
                                    if (xa7.q5(xa7Var5.k)) {
                                        i6 = 9;
                                        i5 = 0;
                                    } else if (xa7.n4(xa7Var5.k)) {
                                        i5 = xa7.N1(xa7Var5.k);
                                        i6 = 5;
                                    } else if (xa7Var5.r1) {
                                        i5 = 0;
                                        i6 = 1;
                                    } else {
                                        i5 = 0;
                                        i6 = 0;
                                    }
                                    if ((!hfaVar3.I && !hfaVar3.J) || i15 == 0) {
                                        vfaVar.getMessagesStorage().o1(arrayList5, false, true, false, 0, false, i6, i5);
                                    }
                                } else {
                                    i15++;
                                }
                            }
                        } else {
                            xa7 xa7Var6 = hfaVar3.m;
                            if (xa7Var6 == xa7Var4) {
                                xa7Var6.t0 = true;
                                xa7Var6.k.params.remove("ve");
                                TLRPC.Document I02 = hfaVar3.m.I0();
                                if (I02 != null) {
                                    I02.size = longValue2;
                                }
                                ArrayList arrayList6 = new ArrayList();
                                arrayList6.add(hfaVar3.m.k);
                                if (xa7.q5(hfaVar3.m.k)) {
                                    i4 = 9;
                                    i3 = 0;
                                } else {
                                    boolean n4 = xa7.n4(hfaVar3.m.k);
                                    xa7 xa7Var7 = hfaVar3.m;
                                    if (n4) {
                                        i3 = xa7.N1(xa7Var7.k);
                                        i4 = 5;
                                    } else {
                                        i3 = 0;
                                        i4 = xa7Var7.r1 ? 1 : 0;
                                    }
                                }
                                vfaVar.getMessagesStorage().o1(arrayList6, false, true, false, 0, false, i4, i3);
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i == yv7.e2) {
                xa7 xa7Var8 = (xa7) objArr[0];
                if (xa7Var8.j1() != 0) {
                    String str11 = (String) objArr[1];
                    ArrayList arrayList7 = (ArrayList) vfaVar.a.get(str11);
                    if (arrayList7 != null) {
                        int i16 = 0;
                        while (i16 < arrayList7.size()) {
                            hfa hfaVar4 = (hfa) arrayList7.get(i16);
                            if (hfaVar4.e == 4) {
                                for (int i17 = 0; i17 < hfaVar4.z.size(); i17++) {
                                    if (hfaVar4.x.get(i17) == xa7Var8) {
                                        hfaVar4.c();
                                        arrayList7.remove(i16);
                                        i16--;
                                        break;
                                    }
                                }
                                i16++;
                            } else if (hfaVar4.m == xa7Var8) {
                                hfaVar4.c();
                                arrayList7.remove(i16);
                                i16--;
                                break;
                                i16++;
                            } else {
                                i16++;
                            }
                        }
                        if (arrayList7.isEmpty()) {
                            vfaVar.a.remove(str11);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != yv7.T1) {
                if (i == yv7.a2) {
                    ArrayList arrayList8 = (ArrayList) vfaVar.a.remove((String) objArr[0]);
                    if (arrayList8 != null) {
                        for (int i18 = 0; i18 < arrayList8.size(); i18++) {
                            vfaVar.L((hfa) arrayList8.get(i18), -1);
                        }
                        return;
                    }
                    return;
                }
                if (i == yv7.U1 || i == yv7.b2) {
                    String str12 = (String) objArr[0];
                    ArrayList arrayList9 = (ArrayList) vfaVar.a.get(str12);
                    if (arrayList9 != null) {
                        for (int i19 = 0; i19 < arrayList9.size(); i19++) {
                            ((hfa) arrayList9.get(i19)).c();
                        }
                        vfaVar.a.remove(str12);
                        return;
                    }
                    return;
                }
                return;
            }
            String str13 = (String) objArr[0];
            ArrayList arrayList10 = (ArrayList) vfaVar.a.get(str13);
            if (arrayList10 != null) {
                int i20 = 0;
                while (i20 < arrayList10.size()) {
                    hfa hfaVar5 = (hfa) arrayList10.get(i20);
                    byte b2 = hfaVar5.e;
                    if (b2 == 0) {
                        xa7Var = hfaVar5.m;
                    } else {
                        if (b2 == 2) {
                            xa7Var = hfaVar5.m;
                        } else if (b2 == 4) {
                            xa7 xa7Var9 = (xa7) hfaVar5.E.get(str13);
                            xa7Var = xa7Var9;
                        } else {
                            xa7Var = null;
                            c = 65535;
                            if (c == 0) {
                                str = str13;
                                Utilities.e.b(new ml7(this, new File(og4.B(4), Utilities.a(str13) + "." + xt5.x(str13, "file")), xa7Var, hfaVar5, str13, (byte) 26));
                            } else {
                                str = str13;
                                if (c == 1) {
                                    vfaVar = this;
                                    Utilities.e.b(new xx8((Object) this, (Object) hfaVar5, (Object) new File(og4.B(4), Utilities.a(str) + ".gif"), (Object) xa7Var, (byte) 15));
                                    i20++;
                                    str13 = str;
                                }
                            }
                            vfaVar = this;
                            i20++;
                            str13 = str;
                        }
                        c = 1;
                        if (c == 0) {
                        }
                        vfaVar = this;
                        i20++;
                        str13 = str;
                    }
                    c = 0;
                    if (c == 0) {
                    }
                    vfaVar = this;
                    i20++;
                    str13 = str;
                }
                vfaVar.a.remove(str13);
                return;
            }
            return;
        }
        String str14 = (String) objArr[0];
        p3c p3cVar2 = (p3c) objArr[1];
        k3c k3cVar2 = (k3c) objArr[2];
        mfa mfaVar3 = (mfa) vfaVar.y.get(str14);
        if (mfaVar3 != null) {
            if (!str14.equals(mfaVar3.a)) {
                c2 = 5;
                str2 = "_ct";
                mfaVar3.a(str14, ((Long) objArr[5]).longValue(), 1.0f);
                k4e k4eVar = new k4e();
                k4eVar.peer = mfaVar3.g;
                k4eVar.import_id = mfaVar3.k;
                k4eVar.file_name = new File(str14).getName();
                MimeTypeMap singleton = MimeTypeMap.getSingleton();
                int lastIndexOf = k4eVar.file_name.lastIndexOf(46);
                String lowerCase = lastIndexOf != -1 ? k4eVar.file_name.substring(lastIndexOf + 1).toLowerCase() : "txt";
                String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                if (mimeTypeFromExtension == null) {
                    mimeTypeFromExtension = "opus".equals(lowerCase) ? "audio/opus" : "webp".equals(lowerCase) ? "image/webp" : "text/plain";
                }
                if (mimeTypeFromExtension.equals("image/jpg") || mimeTypeFromExtension.equals("image/jpeg")) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = p3cVar2;
                    k4eVar.media = tL_inputMediaUploadedPhoto;
                } else {
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_inputMediaUploadedDocument.file = p3cVar2;
                    tL_inputMediaUploadedDocument.mime_type = mimeTypeFromExtension;
                    k4eVar.media = tL_inputMediaUploadedDocument;
                }
                mfaVar3.q.getConnectionsManager().sendRequest(k4eVar, new kfa(mfaVar3, str14), 2);
                qfaVar = (qfa) vfaVar.I.get(str14);
                if (qfaVar != null) {
                    qfaVar.a(str14, ((Long) objArr[c2]).longValue(), 1.0f);
                    ofa ofaVar2 = (ofa) qfaVar.a.get(str14);
                    if (ofaVar2 != null) {
                        ofaVar2.a(qfaVar.o.currentAccount, p3cVar2, new mda(qfaVar, str14, b));
                    }
                }
                arrayList2 = (ArrayList) vfaVar.a.get(str14);
                if (arrayList2 == null) {
                    int i21 = 0;
                    while (i21 < arrayList2.size()) {
                        hfa hfaVar6 = (hfa) arrayList2.get(i21);
                        TLMethod tLMethod = hfaVar6.c;
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                            if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                HashMap hashMap3 = hfaVar6.E;
                                inputMedia = hashMap3 == null ? ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.get(i11) : (TLRPC.InputMedia) hashMap3.get(str14);
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaPoll) {
                                HashMap hashMap4 = hfaVar6.E;
                                inputMedia = hashMap4 == null ? up8.d((TLRPC.TL_inputMediaPoll) inputMedia) : (TLRPC.InputMedia) hashMap4.get(str14);
                            }
                        } else if (tLMethod instanceof bud) {
                            inputMedia = ((bud) tLMethod).media;
                            if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                HashMap hashMap5 = hfaVar6.E;
                                inputMedia = hashMap5 == null ? ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.get(i11) : (TLRPC.InputMedia) hashMap5.get(str14);
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaPoll) {
                                HashMap hashMap6 = hfaVar6.E;
                                inputMedia = hashMap6 == null ? up8.d((TLRPC.TL_inputMediaPoll) inputMedia) : (TLRPC.InputMedia) hashMap6.get(str14);
                            }
                        } else {
                            inputMedia = tLMethod instanceof cxd ? ((cxd) tLMethod).media : tLMethod instanceof y2e ? (TLRPC.InputMedia) hfaVar6.E.get(str14) : tLMethod instanceof ovd ? ((ovd) tLMethod).answer.input_media : null;
                        }
                        if (p3cVar2 == null || inputMedia == null) {
                            p3cVar = p3cVar2;
                            str3 = str8;
                            i8 = i11;
                            str4 = str2;
                            str5 = str14;
                            k3c k3cVar3 = k3cVar2;
                            if (k3cVar3 == null || (tLObject = hfaVar6.d) == null) {
                                k3cVar = k3cVar3;
                            } else {
                                if (hfaVar6.e == 4) {
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) tLObject;
                                    k3c k3cVar4 = (k3c) hfaVar6.E.get(str5);
                                    int indexOf2 = tL_messages_sendEncryptedMultiMedia.files.indexOf(k3cVar4);
                                    if (indexOf2 >= 0) {
                                        tL_messages_sendEncryptedMultiMedia.files.set(indexOf2, k3cVar3);
                                        i9 = z;
                                        if (k3cVar4.id == 1) {
                                            hfaVar6.g = (TLRPC.PhotoSize) hfaVar6.E.get(str5 + str3);
                                        }
                                        tL_decryptedMessage = tL_messages_sendEncryptedMultiMedia.messages.get(indexOf2);
                                    } else {
                                        i9 = z;
                                        tL_decryptedMessage = null;
                                    }
                                } else {
                                    i9 = z;
                                    tL_decryptedMessage = (TLRPC.TL_decryptedMessage) tLObject;
                                }
                                if (tL_decryptedMessage != null) {
                                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                                    if ((decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaVideo) || (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaPhoto) || (decryptedMessageMedia instanceof TLRPC.TL_decryptedMessageMediaDocument)) {
                                        long longValue3 = ((Long) objArr[c2]).longValue();
                                        decryptedMessageMedia = tL_decryptedMessage.media;
                                        decryptedMessageMedia.size = longValue3;
                                    }
                                    decryptedMessageMedia.key = (byte[]) objArr[3];
                                    decryptedMessageMedia.iv = (byte[]) objArr[4];
                                    if (hfaVar6.e == 4) {
                                        vfaVar.z0(hfaVar6, null, k3cVar3, str5);
                                    } else {
                                        y5a secretChatHelper = vfaVar.getSecretChatHelper();
                                        xa7 xa7Var10 = hfaVar6.m;
                                        secretChatHelper.j(tL_decryptedMessage, xa7Var10.k, hfaVar6.n, k3cVar3, hfaVar6.f, xa7Var10);
                                        k3cVar = k3cVar3;
                                        arrayList2.remove(i21);
                                        i21--;
                                        i21 += i9;
                                        str8 = str3;
                                        z = i9;
                                        str2 = str4;
                                        p3cVar2 = p3cVar;
                                        str14 = str5;
                                        i11 = i8;
                                        k3cVar2 = k3cVar;
                                        i12 = -1;
                                    }
                                }
                                k3cVar = k3cVar3;
                                arrayList2.remove(i21);
                                i21--;
                                i21 += i9;
                                str8 = str3;
                                z = i9;
                                str2 = str4;
                                p3cVar2 = p3cVar;
                                str14 = str5;
                                i11 = i8;
                                k3cVar2 = k3cVar;
                                i12 = -1;
                            }
                        } else {
                            byte b3 = hfaVar6.e;
                            if (b3 == 0) {
                                inputMedia.file = p3cVar2;
                                i8 = i11;
                                str6 = str8;
                                p3cVar = p3cVar2;
                                k3cVar = k3cVar2;
                                str5 = str14;
                                vfaVar.N(hfaVar6.c, hfaVar6.m, hfaVar6.f, hfaVar6, true, null, hfaVar6.K, null, hfaVar6.H);
                            } else {
                                p3cVar = p3cVar2;
                                str6 = str8;
                                int i22 = i12;
                                i8 = i11;
                                k3cVar = k3cVar2;
                                str5 = str14;
                                if (b3 == z) {
                                    if (inputMedia.file == null && ((photoSize4 = hfaVar6.i) == null || hfaVar6.p)) {
                                        inputMedia.file = p3cVar;
                                        if (hfaVar6.j == null && photoSize4 != null) {
                                            vfaVar.L(hfaVar6, i22);
                                        } else if (inputMedia.thumb != null || (photoSize5 = hfaVar6.g) == null || photoSize5.location == null || !((xa7Var2 = hfaVar6.m) == null || (dafVar = xa7Var2.r0) == null || !dafVar.O)) {
                                            vfaVar.M(hfaVar6.c, hfaVar6.m, hfaVar6.f, null, hfaVar6.K, null, hfaVar6.H);
                                        } else {
                                            vfaVar.L(hfaVar6, i22);
                                        }
                                    } else if (hfaVar6.j != null || hfaVar6.i == null) {
                                        inputMedia.thumb = p3cVar;
                                        inputMedia.flags |= 4;
                                        vfaVar.M(hfaVar6.c, hfaVar6.m, hfaVar6.f, null, hfaVar6.K, null, hfaVar6.H);
                                    } else {
                                        hfaVar6.j = p3cVar;
                                        hfaVar6.q = z;
                                        vfaVar.L(hfaVar6, i22);
                                    }
                                } else if (b3 == 2) {
                                    if (inputMedia.file == null) {
                                        inputMedia.file = p3cVar;
                                        if (inputMedia.thumb != null || (photoSize3 = hfaVar6.g) == null || photoSize3.location == null) {
                                            vfaVar.M(hfaVar6.c, hfaVar6.m, hfaVar6.f, null, hfaVar6.K, null, hfaVar6.H);
                                            vfaVar = this;
                                        } else {
                                            vfaVar.L(hfaVar6, i22);
                                        }
                                    } else {
                                        inputMedia.thumb = p3cVar;
                                        inputMedia.flags |= 4;
                                        vfaVar = this;
                                        vfaVar.M(hfaVar6.c, hfaVar6.m, hfaVar6.f, null, hfaVar6.K, null, hfaVar6.H);
                                    }
                                } else if (b3 == 3) {
                                    inputMedia.file = p3cVar;
                                    vfaVar = this;
                                    vfaVar.M(hfaVar6.c, hfaVar6.m, hfaVar6.f, null, hfaVar6.K, null, hfaVar6.H);
                                } else {
                                    vfaVar = this;
                                    if (b3 == 4) {
                                        if (!(inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                                            str4 = str2;
                                            str3 = str6;
                                            if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                                HashMap hashMap7 = hfaVar6.E;
                                                if (hashMap7 != null) {
                                                    if (hashMap7.containsKey(str5 + "_doc")) {
                                                        i10 = z;
                                                        String str15 = i10 == 0 ? (String) hfaVar6.E.get(str5 + "_doc") : str5;
                                                        xa7 xa7Var11 = (xa7) hfaVar6.E.get(str15 + "_i");
                                                        hashMap = hfaVar6.E;
                                                        if (hashMap != null) {
                                                            if (hashMap.containsKey(str15 + str3)) {
                                                                hfaVar6.g = (TLRPC.PhotoSize) hfaVar6.E.get(str15 + str3);
                                                            }
                                                        }
                                                        hashMap2 = hfaVar6.E;
                                                        if (hashMap2 != null) {
                                                            if (hashMap2.containsKey(str15 + str4)) {
                                                                hfaVar6.i = (TLRPC.PhotoSize) hfaVar6.E.get(str15 + str4);
                                                            }
                                                        }
                                                        int indexOf3 = hfaVar6.x.indexOf(xa7Var11);
                                                        if (i10 == 0 && hfaVar6.j == null && hfaVar6.i != null) {
                                                            hfaVar6.j = p3cVar;
                                                            hfaVar6.q = z;
                                                            vfaVar.L(hfaVar6, indexOf3);
                                                        } else if (hfaVar6.g == null && inputMedia.thumb == null) {
                                                            inputMedia.thumb = p3cVar;
                                                            inputMedia.flags |= 4;
                                                            vfaVar.z0(hfaVar6, inputMedia, null, (String) hfaVar6.E.get(str5 + "_o"));
                                                        } else {
                                                            inputMedia.file = p3cVar;
                                                            vfaVar.z0(hfaVar6, inputMedia, null, str5);
                                                        }
                                                    }
                                                }
                                                i10 = i8;
                                                if (i10 == 0) {
                                                }
                                                xa7 xa7Var112 = (xa7) hfaVar6.E.get(str15 + "_i");
                                                hashMap = hfaVar6.E;
                                                if (hashMap != null) {
                                                }
                                                hashMap2 = hfaVar6.E;
                                                if (hashMap2 != null) {
                                                }
                                                int indexOf32 = hfaVar6.x.indexOf(xa7Var112);
                                                if (i10 == 0) {
                                                }
                                                if (hfaVar6.g == null) {
                                                }
                                                inputMedia.file = p3cVar;
                                                vfaVar.z0(hfaVar6, inputMedia, null, str5);
                                            } else {
                                                inputMedia.file = p3cVar;
                                                vfaVar.z0(hfaVar6, inputMedia, null, str5);
                                            }
                                        } else if (inputMedia.file == null) {
                                            inputMedia.file = p3cVar;
                                            int indexOf4 = hfaVar6.x.indexOf((xa7) hfaVar6.E.get(str5 + "_i"));
                                            HashMap hashMap8 = hfaVar6.E;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(str5);
                                            str3 = str6;
                                            sb.append(str3);
                                            if (hashMap8.containsKey(sb.toString())) {
                                                hfaVar6.g = (TLRPC.PhotoSize) hfaVar6.E.get(str5 + str3);
                                            }
                                            HashMap hashMap9 = hfaVar6.E;
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(str5);
                                            str4 = str2;
                                            sb2.append(str4);
                                            if (hashMap9.containsKey(sb2.toString())) {
                                                hfaVar6.i = (TLRPC.PhotoSize) hfaVar6.E.get(str5 + str4);
                                            }
                                            if (inputMedia.video_cover == null && (photoSize2 = hfaVar6.i) != null && photoSize2.location != null) {
                                                hfaVar6.q = z;
                                                vfaVar.L(hfaVar6, indexOf4);
                                            } else if (inputMedia.thumb != null || (photoSize = hfaVar6.g) == null || photoSize.location == null) {
                                                vfaVar.z0(hfaVar6, inputMedia, null, str5);
                                            } else {
                                                hfaVar6.p = z;
                                                vfaVar.L(hfaVar6, indexOf4);
                                            }
                                        } else {
                                            str4 = str2;
                                            str3 = str6;
                                            String str16 = (String) hfaVar6.E.get(str5 + "_doc");
                                            xa7 xa7Var12 = (xa7) hfaVar6.E.get(str16 + "_i");
                                            if (hfaVar6.E.containsKey(str16 + str3)) {
                                                hfaVar6.g = (TLRPC.PhotoSize) hfaVar6.E.get(str16 + str3);
                                            }
                                            if (hfaVar6.E.containsKey(str16 + str4)) {
                                                hfaVar6.i = (TLRPC.PhotoSize) hfaVar6.E.get(str16 + str4);
                                            }
                                            int indexOf5 = hfaVar6.x.indexOf(xa7Var12);
                                            if (hfaVar6.j != null || hfaVar6.i == null) {
                                                inputMedia.thumb = p3cVar;
                                                inputMedia.flags |= 4;
                                                vfaVar.z0(hfaVar6, inputMedia, null, (String) hfaVar6.E.get(str5 + "_o"));
                                            } else {
                                                hfaVar6.j = p3cVar;
                                                hfaVar6.q = z;
                                                vfaVar.L(hfaVar6, indexOf5);
                                            }
                                        }
                                        arrayList2.remove(i21);
                                        i21--;
                                    }
                                }
                            }
                            str4 = str2;
                            str3 = str6;
                            arrayList2.remove(i21);
                            i21--;
                        }
                        i9 = z;
                        i21 += i9;
                        str8 = str3;
                        z = i9;
                        str2 = str4;
                        p3cVar2 = p3cVar;
                        str14 = str5;
                        i11 = i8;
                        k3cVar2 = k3cVar;
                        i12 = -1;
                    }
                    String str17 = str14;
                    if (arrayList2.isEmpty()) {
                        vfaVar.a.remove(str17);
                        return;
                    }
                    return;
                }
                return;
            }
            w0e w0eVar = new w0e();
            w0eVar.file = p3cVar2;
            w0eVar.media_count = mfaVar3.b.size();
            w0eVar.peer = mfaVar3.g;
            mfaVar3.q.getConnectionsManager().sendRequest(w0eVar, new jfa(mfaVar3, w0eVar), 2);
        }
        c2 = 5;
        str2 = "_ct";
        qfaVar = (qfa) vfaVar.I.get(str14);
        if (qfaVar != null) {
        }
        arrayList2 = (ArrayList) vfaVar.a.get(str14);
        if (arrayList2 == null) {
        }
    }

    public final void e(TLRPC.TL_messages_sendMessage tL_messages_sendMessage, long j) {
        if (j != 0) {
            p5c n1 = getMessagesController().n1(j);
            t6c t6cVar = tL_messages_sendMessage.reply_to;
            if (t6cVar != null) {
                if (t6cVar instanceof v6c) {
                    t6cVar.monoforum_peer_id = n1;
                    t6cVar.flags |= 32;
                    return;
                }
                return;
            }
            b7c b7cVar = new b7c();
            tL_messages_sendMessage.reply_to = b7cVar;
            b7cVar.monoforum_peer_id = n1;
            tL_messages_sendMessage.flags |= 1;
        }
    }

    public final void e0(TLRPC.Message message, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            nm.h3(new zda(this, message, z, (byte) 2));
        } else {
            f0(message, z);
        }
    }

    public final void f(xa7 xa7Var) {
        int i;
        ArrayList t = ss6.t(xa7Var);
        if (xa7Var != null && xa7Var.D == 29) {
            Iterator it = this.a.entrySet().iterator();
            hfa hfaVar = null;
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
                for (0; i < arrayList.size(); i + 1) {
                    hfa hfaVar2 = (hfa) arrayList.get(i);
                    if (hfaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= hfaVar2.x.size()) {
                                break;
                            }
                            if (((xa7) hfaVar2.x.get(i2)).j1() == xa7Var.j1()) {
                                hfaVar = hfaVar2;
                                break;
                            }
                            i2++;
                        }
                    }
                    i = hfaVar == null ? i + 1 : 0;
                }
            }
            if (hfaVar != null) {
                t.clear();
                t.addAll(hfaVar.x);
            }
        }
        g(t);
    }

    public final void f0(TLRPC.Message message, boolean z) {
        if (message != null) {
            int i = message.id;
            if (i > 0) {
                this.d.put(i, message);
                return;
            }
            SparseArray sparseArray = this.c;
            boolean z2 = sparseArray.indexOfKey(i) >= 0;
            i0(message.id, z);
            sparseArray.put(message.id, message);
            if (z || z2 || xa7.p3(message)) {
                return;
            }
            long E0 = xa7.E0(message);
            xo6 xo6Var = this.f;
            xo6Var.k(E0, Integer.valueOf(((Integer) xo6Var.g(E0, 0)).intValue() + 1));
            getNotificationCenter().k(yv7.p1, new Object[0]);
        }
    }

    public final void g(ArrayList arrayList) {
        HashMap hashMap;
        int i;
        int i2;
        int i3;
        long j;
        xa7 xa7Var;
        int i4;
        String G;
        TLRPC.Message message;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        long j2 = 0;
        int i7 = 0;
        boolean z2 = false;
        while (true) {
            int size = arrayList.size();
            hashMap = this.a;
            if (i7 >= size) {
                break;
            }
            xa7 xa7Var2 = (xa7) arrayList.get(i7);
            int i8 = xa7Var2.r1 ? 1 : i5;
            long E0 = xa7.E0(xa7Var2.k);
            arrayList4.add(Integer.valueOf(xa7Var2.j1()));
            if (xa7.n4(xa7Var2.k)) {
                i6 = xa7.N1(xa7Var2.k);
            }
            TLRPC.Message h0 = h0(xa7Var2.j1(), xa7Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            o5b v = o5b.v(this.currentAccount, z);
            j5b j5bVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (j5bVar == null || j5bVar.b != xa7.E0(xa7Var2.k)) {
                i3 = i7;
                j = E0;
            } else {
                j5b j5bVar2 = v.N;
                int j1 = xa7Var2.j1();
                i5b i5bVar = j5bVar2.p;
                h41 h41Var = j5bVar2.d;
                i3 = i7;
                HashSet hashSet = j5bVar2.k;
                j = E0;
                if (!j5bVar2.n && !j5bVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            xa7Var = null;
                            break;
                        }
                        xa7Var = (xa7) it.next();
                        Iterator it2 = it;
                        if (xa7Var.j1() == j1) {
                            hashSet.remove(xa7Var);
                            break;
                        }
                        it = it2;
                    }
                    if (hashSet.isEmpty()) {
                        j5bVar2.n = true;
                        j5bVar2.c.b();
                        v.N = null;
                    } else {
                        j5bVar2.g--;
                        if (xa7Var != null && (message = xa7Var.k) != null) {
                            j5bVar2.h -= message.paid_message_stars;
                        }
                        n5b n5bVar = j5bVar2.f;
                        if (n5bVar != null) {
                            n5bVar.b = 3000L;
                            nm.r(i5bVar);
                            nm.i3(i5bVar, 3000L);
                        }
                        vo voVar = h41Var.b;
                        int i9 = j5bVar2.g;
                        if (i9 == 1) {
                            G = ki6.M0(2131747268, null);
                            i4 = 0;
                        } else {
                            i4 = 0;
                            G = ki6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        voVar.setText(G);
                        h41Var.c.setText(nm.X2(ki6.H(',', "PaidMessageSentSubtitle", Math.max(i4, (int) j5bVar2.h))));
                        h41Var.a.d();
                    }
                }
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                ArrayList arrayList6 = (ArrayList) entry.getValue();
                int i10 = 0;
                while (true) {
                    if (i10 < arrayList6.size()) {
                        hfa hfaVar = (hfa) arrayList6.get(i10);
                        if (hfaVar.e == 4) {
                            xa7 xa7Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 >= hfaVar.x.size()) {
                                    i11 = -1;
                                    break;
                                }
                                xa7Var3 = (xa7) hfaVar.x.get(i11);
                                if (xa7Var3.j1() == xa7Var2.j1()) {
                                    i0(xa7Var2.j1(), xa7Var2.r1);
                                    break;
                                }
                                i11++;
                            }
                            if (i11 >= 0) {
                                hfaVar.x.remove(i11);
                                hfaVar.z.remove(i11);
                                hfaVar.B.remove(i11);
                                if (!hfaVar.y.isEmpty()) {
                                    hfaVar.y.remove(i11);
                                }
                                TLMethod tLMethod = hfaVar.c;
                                if (tLMethod instanceof y2e) {
                                    ((y2e) tLMethod).multi_media.remove(i11);
                                } else {
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                        if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                            if (inputMedia2 instanceof TLRPC.TL_inputMediaPoll) {
                                                up8.i((TLRPC.TL_inputMediaPoll) inputMedia2, ((Integer) hfaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLMethod instanceof bud) {
                                        TLRPC.InputMedia inputMedia3 = ((bud) tLMethod).media;
                                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia3).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia4 = ((bud) tLMethod).media;
                                            if (inputMedia4 instanceof TLRPC.TL_inputMediaPoll) {
                                                up8.i((TLRPC.TL_inputMediaPoll) inputMedia4, ((Integer) hfaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) hfaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.x().c(xa7Var2);
                                String str = (String) hfaVar.E.get(xa7Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (hfaVar.x.isEmpty()) {
                                    hfaVar.d();
                                } else {
                                    if (hfaVar.G == xa7Var2.j1()) {
                                        xa7 xa7Var4 = (xa7) h50.g(1, hfaVar.x);
                                        hfaVar.G = xa7Var4.j1();
                                        xa7Var4.k.params.put("final", "1");
                                        rcd rcdVar = new rcd();
                                        rcdVar.messages.add(xa7Var4.k);
                                        getMessagesStorage().m1(-2, 0, i8, hfaVar.a, 0L, rcdVar, false);
                                    }
                                    if (!arrayList3.contains(hfaVar)) {
                                        arrayList3.add(hfaVar);
                                    }
                                }
                            }
                        } else if (hfaVar.m.j1() == xa7Var2.j1()) {
                            i0(xa7Var2.j1(), xa7Var2.r1);
                            arrayList6.remove(i10);
                            hfaVar.d();
                            MediaController.x().c(hfaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (hfaVar.d != null) {
                                    z2 = true;
                                }
                            }
                        } else {
                            i10++;
                        }
                    }
                }
            }
            i7 = i3 + 1;
            i5 = i8;
            arrayList4 = arrayList5;
            j2 = j;
            z = false;
        }
        ArrayList arrayList7 = arrayList4;
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            String str2 = (String) arrayList2.get(i12);
            if (str2.startsWith("http")) {
                xt5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((hfa) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((xa7) arrayList.get(0)).l3() && ((xa7) arrayList.get(0)).D1 != null) {
            k0((xa7) arrayList.get(0));
            return;
        }
        if (arrayList.size() == 1 && ((xa7) arrayList.get(0)).l3() && ((xa7) arrayList.get(0)).f4()) {
            return;
        }
        if (!arrayList.isEmpty() && xa7.q5(((xa7) arrayList.get(0)).k)) {
            i2 = 9;
        } else {
            if (arrayList.isEmpty() || !xa7.n4(((xa7) arrayList.get(0)).k)) {
                i = i5 != 0 ? 1 : 0;
                getMessagesController().X(arrayList7, null, null, j2, i6, false, i);
            }
            i2 = 5;
        }
        i = i2;
        getMessagesController().X(arrayList7, null, null, j2, i6, false, i);
    }

    public final void g0(xa7 xa7Var) {
        if (xa7Var == null || xa7Var.j1() > 0 || xa7Var.r1) {
            return;
        }
        TLRPC.Message message = xa7Var.k;
        int i = message.id;
        SparseArray sparseArray = this.e;
        boolean z = sparseArray.indexOfKey(i) >= 0;
        sparseArray.put(message.id, message);
        if (z || xa7.p3(message)) {
            return;
        }
        long E0 = xa7.E0(message);
        xo6 xo6Var = this.h;
        xo6Var.k(E0, Integer.valueOf(((Integer) xo6Var.g(E0, 0)).intValue() + 1));
        getNotificationCenter().k(yv7.p1, new Object[0]);
    }

    public final TLRPC.Message h0(int i, boolean z) {
        if (i > 0) {
            SparseArray sparseArray = this.d;
            TLRPC.Message message = (TLRPC.Message) sparseArray.get(i);
            if (message != null) {
                sparseArray.remove(i);
            }
            return message;
        }
        SparseArray sparseArray2 = this.c;
        TLRPC.Message message2 = (TLRPC.Message) sparseArray2.get(i);
        if (message2 != null) {
            sparseArray2.remove(i);
            if (!z) {
                long E0 = xa7.E0(message2);
                xo6 xo6Var = this.f;
                Integer num = (Integer) xo6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        xo6Var.l(E0);
                    } else {
                        xo6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(yv7.p1, new Object[0]);
                }
            }
        }
        return message2;
    }

    public final void i0(int i, boolean z) {
        if (i > 0 || z) {
            return;
        }
        SparseArray sparseArray = this.e;
        TLRPC.Message message = (TLRPC.Message) sparseArray.get(i);
        if (message != null) {
            sparseArray.remove(i);
            long E0 = xa7.E0(message);
            xo6 xo6Var = this.h;
            Integer num = (Integer) xo6Var.f(E0);
            if (num != null) {
                int intValue = num.intValue() - 1;
                if (intValue <= 0) {
                    xo6Var.l(E0);
                } else {
                    xo6Var.k(E0, Integer.valueOf(intValue));
                }
                getNotificationCenter().k(yv7.p1, new Object[0]);
            }
        }
    }

    public final boolean j0(long j, xa7 xa7Var, boolean z) {
        if (xa7Var.j1() < 0) {
            TLRPC.Message message = xa7Var.k;
            ibc ibcVar = message.action;
            if (!(ibcVar instanceof ucc)) {
                boolean z2 = ibcVar instanceof TLRPC.TL_messageEncryptedAction;
                int i = yv7.r;
                if (z2) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (xa7.E0(message) & 4294967295L)));
                    if (c1 == null) {
                        getMessagesStorage().R0(xa7Var.r1 ? 1 : 0, xa7Var.k);
                        xa7Var.k.send_state = 2;
                        getNotificationCenter().k(yv7.L, Integer.valueOf(xa7Var.j1()));
                        c0(xa7Var.j1());
                        return false;
                    }
                    TLRPC.Message message2 = xa7Var.k;
                    if (message2.random_id == 0) {
                        message2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = xa7Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(c1, xa7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(c1, null, xa7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(c1, xa7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(c1, xa7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(c1, null, xa7Var.k);
                        return true;
                    }
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                        y5a secretChatHelper = getSecretChatHelper();
                        TLRPC.Message message3 = xa7Var.k;
                        secretChatHelper.getClass();
                        if (c1 instanceof TLRPC.TL_encryptedChat) {
                            TLRPC.DecryptedMessage tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
                            if (message3 != null) {
                                tL_decryptedMessageService.action = message3.action.encryptedAction;
                            } else {
                                TLRPC.DecryptedMessageAction tL_decryptedMessageActionScreenshotMessages = new TLRPC.TL_decryptedMessageActionScreenshotMessages();
                                tL_decryptedMessageService.action = tL_decryptedMessageActionScreenshotMessages;
                                tL_decryptedMessageActionScreenshotMessages.random_ids = null;
                                message3 = secretChatHelper.d(c1, tL_decryptedMessageActionScreenshotMessages);
                                xa7 xa7Var2 = new xa7(secretChatHelper.currentAccount, message3, false, false);
                                xa7Var2.k.send_state = 1;
                                xa7Var2.Y1 = true;
                                secretChatHelper.getMessagesController().G5(0, message3.dialog_id, ss6.t(xa7Var2));
                                secretChatHelper.getNotificationCenter().k(i, new Object[0]);
                            }
                            TLRPC.Message message4 = message3;
                            tL_decryptedMessageService.random_id = message4.random_id;
                            secretChatHelper.j(tL_decryptedMessageService, message4, c1, null, null, null);
                            return true;
                        }
                    } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                            getSecretChatHelper().y(c1, 0, 0, xa7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                            getSecretChatHelper().s(c1, xa7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                            getSecretChatHelper().p(c1, xa7Var.k, 0L);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                            getSecretChatHelper().x(c1, xa7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                            getSecretChatHelper().q(c1, xa7Var.k);
                            return true;
                        }
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                            getSecretChatHelper().v(c1, xa7Var.k);
                        }
                    }
                    return true;
                }
                if (ibcVar instanceof udc) {
                    qzc b2 = getMessagesController().b2(Long.valueOf(xa7.E0(xa7Var.k)));
                    int S1 = xa7Var.S1();
                    TLRPC.Message message5 = xa7Var.k;
                    if (b2 != null && S1 != 0 && b2.id != getUserConfig().e()) {
                        d3e d3eVar = new d3e();
                        z5c z5cVar = new z5c();
                        d3eVar.peer = z5cVar;
                        z5cVar.access_hash = b2.access_hash;
                        z5cVar.user_id = b2.id;
                        if (message5 != null) {
                            v6c v6cVar = new v6c();
                            v6cVar.reply_to_msg_id = S1;
                            d3eVar.reply_to = v6cVar;
                            d3eVar.random_id = message5.random_id;
                        } else {
                            message5 = new TLRPC.TL_messageService();
                            message5.random_id = D();
                            message5.dialog_id = b2.id;
                            message5.unread = true;
                            message5.out = true;
                            int i2 = getUserConfig().i();
                            message5.id = i2;
                            message5.local_id = i2;
                            tic ticVar = new tic();
                            message5.from_id = ticVar;
                            ticVar.user_id = getUserConfig().e();
                            message5.flags |= yv7.m4;
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            message5.reply_to = tL_messageReplyHeader;
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = S1;
                            tic ticVar2 = new tic();
                            message5.peer_id = ticVar2;
                            ticVar2.user_id = b2.id;
                            message5.date = getConnectionsManager().getCurrentTime();
                            message5.action = new udc();
                            getUserConfig().u(false);
                        }
                        d3eVar.random_id = message5.random_id;
                        xa7 xa7Var3 = new xa7(this.currentAccount, message5, false, true);
                        xa7Var3.k.send_state = 1;
                        xa7Var3.Y1 = true;
                        getMessagesController().G5(0, message5.dialog_id, ss6.t(xa7Var3));
                        getNotificationCenter().k(i, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(message5);
                        getMessagesStorage().o1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(d3eVar, xa7Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(xa7Var.j1(), xa7Var);
                }
                long E0 = xa7.E0(xa7Var.k);
                TLRPC.Message message6 = xa7Var.k;
                tfa d = tfa.d(null, null, null, null, null, null, null, null, null, null, E0, message6.attachPath, null, null, null, true, xa7Var, null, message6.reply_markup, message6.params, !message6.silent, xa7Var.r1 ? message6.date : 0, 0, 0, null, null, false, false);
                TLRPC.Message message7 = xa7Var.k;
                if (message7 != null) {
                    q6c q6cVar = message7.quick_reply_shortcut;
                    if (q6cVar instanceof r6c) {
                        d.O = ((r6c) q6cVar).shortcut;
                    }
                    d.P = xa7.N1(message7);
                    message7 = xa7Var.k;
                    d.S = message7.paid_message_stars;
                }
                d.Z = message7 != null ? message7.ephemeralReceiverBotId : 0L;
                d.S = j;
                q0(d);
                return true;
            }
            if (z) {
                k(xa7Var, null, false);
            }
        } else if (xa7Var.l3()) {
            s(xa7Var, null, null, null, null, null, null, null, true, xa7Var.D2(), xa7Var);
            return false;
        }
        return false;
    }

    public final void k(xa7 xa7Var, ezc ezcVar, boolean z) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        ArrayList<zsc> arrayList;
        if (xa7Var == null) {
            return;
        }
        long E0 = xa7.E0(xa7Var.k);
        long j = xa7Var.k.random_id;
        byte b = 2;
        if (ezcVar != null) {
            ArrayList<zsc> arrayList2 = ezcVar.updates;
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i = 0;
                    break;
                }
                zsc zscVar = arrayList2.get(i2);
                i2++;
                zsc zscVar2 = zscVar;
                if (zscVar2 instanceof uvc) {
                    uvc uvcVar = (uvc) zscVar2;
                    arrayList = arrayList2;
                    if (uvcVar.random_id == j) {
                        i = uvcVar.id;
                        break;
                    }
                } else {
                    arrayList = arrayList2;
                }
                arrayList2 = arrayList;
            }
            for (int i3 = 0; i3 < ezcVar.updates.size(); i3++) {
                zsc zscVar3 = ezcVar.updates.get(i3);
                if (zscVar3 instanceof gwc) {
                    gwc gwcVar = (gwc) zscVar3;
                    message2 = gwcVar.message;
                    if ((message2.action instanceof ucc) && message2.out && fj3.n(message2.peer_id) == E0 && (i == 0 || message2.id == i)) {
                        ezcVar.updates.remove(i3);
                        Utilities.d.b(new nda(this, gwcVar, b));
                        break;
                    }
                }
            }
            message2 = null;
            if (message2 != null) {
                for (int size2 = ezcVar.updates.size() - 1; size2 >= 0; size2--) {
                    zsc zscVar4 = ezcVar.updates.get(size2);
                    if ((zscVar4 instanceof uvc) && ((uvc) zscVar4).random_id == j) {
                        ezcVar.updates.remove(size2);
                    }
                }
            }
            message = message2;
        } else {
            i = 0;
            message = null;
        }
        int i4 = xa7Var.k.local_id;
        if (i4 >= 0) {
            i4 = xa7Var.j1();
        }
        int i5 = i4;
        if (message != null) {
            message.dialog_id = E0;
            message.local_id = 0;
            message.send_state = 0;
            Integer num = (Integer) getMessagesController().V.get(Long.valueOf(E0));
            if (num == null) {
                num = Integer.valueOf(getMessagesStorage().V(E0, true));
                getMessagesController().V.put(Long.valueOf(E0), num);
            }
            message.unread = num.intValue() < message.id;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(message);
            getMessagesStorage().a.b(new og7(this, j, E0, i5, message, arrayList3, xa7Var));
            return;
        }
        if (xa7Var.j1() > 0) {
            c0(i5);
            h0(i5, false);
            return;
        }
        if (z || i != 0) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new ag7(messagesStorage, j, E0, Integer.valueOf(i5), i5, xa7Var.k.date));
            xa7Var.k.send_state = 0;
            xa7Var.M1 = true;
            getNotificationCenter().k(yv7.I, Integer.valueOf(i5));
        } else {
            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
            tL_messageService.id = i5;
            tL_messageService.dialog_id = E0;
            getMessagesStorage().R0(0, tL_messageService);
            xa7Var.k.send_state = 2;
            xa7Var.M1 = true;
            getNotificationCenter().k(yv7.L, Integer.valueOf(i5));
        }
        c0(i5);
        h0(i5, false);
    }

    public final void k0(xa7 xa7Var) {
        xa7Var.q1 = true;
        TLRPC.Message message = xa7Var.k;
        message.media = xa7Var.D1;
        message.message = xa7Var.C1;
        ArrayList<TLRPC.MessageEntity> arrayList = xa7Var.F1;
        message.entities = arrayList;
        message.attachPath = xa7Var.G1;
        message.send_state = 0;
        int i = message.flags;
        if (arrayList != null) {
            message.flags = i | 128;
        } else {
            message.flags = i & (-129);
        }
        xa7Var.D1 = null;
        xa7Var.C1 = null;
        xa7Var.F1 = null;
        xa7Var.G1 = null;
        xa7Var.r0 = null;
        xa7Var.D = -1;
        xa7Var.a6();
        xa7Var.z = null;
        if (xa7Var.D != 0) {
            xa7Var.l0();
        } else {
            xa7Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(xa7Var.k);
        getMessagesStorage().o1(arrayList2, false, true, false, 0, false, xa7Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(yv7.o0, Long.valueOf(xa7.E0(xa7Var.k)), ss6.t(xa7Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(boolean z, xa7 xa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity, yv1 yv1Var) {
        boolean z2;
        int i;
        List list;
        if (xa7Var == null || keyboardButtonProto == null || yv1Var == null) {
            return;
        }
        if (njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            i = 3;
        } else {
            if (!njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                z2 = z;
                i = njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) ? 2 : 0;
                String str = xa7.E0(xa7Var.k) + "_" + xa7Var.j1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i;
                this.r.put(str, Boolean.TRUE);
                String str2 = xa7.E0(xa7Var.k) + "_" + xa7Var.j1();
                HashMap hashMap = this.s;
                list = (List) hashMap.get(str2);
                if (list == null) {
                    String str3 = xa7.E0(xa7Var.k) + "_" + xa7Var.j1();
                    ArrayList arrayList = new ArrayList();
                    hashMap.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(str);
                TLObject[] tLObjectArr = new TLObject[1];
                hea heaVar = new hea(this, str, list, z2, xa7Var, keyboardButtonProto, yv1Var, twoStepVerificationActivity, tLObjectArr, y2cVar, z);
                if (!z2) {
                    getMessagesStorage().O(str, heaVar);
                    return;
                }
                TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                if (tL_inlineButtonTypeUrlAuth != null) {
                    h2e h2eVar = new h2e();
                    h2eVar.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
                    h2eVar.msg_id = xa7Var.j1();
                    h2eVar.button_id = tL_inlineButtonTypeUrlAuth.button_id;
                    h2eVar.flags |= 2;
                    tLObjectArr[0] = h2eVar;
                    getConnectionsManager().sendRequest(h2eVar, heaVar, 2);
                    return;
                }
                boolean c = njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class);
                TLRPC.Message message = xa7Var.k;
                if (!c) {
                    if (xa7.p3(message)) {
                        ytd ytdVar = new ytd();
                        ytdVar.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
                        ytdVar.id = xa7Var.T0();
                        ytdVar.data = keyboardButtonProto.getData();
                        getConnectionsManager().sendRequest(ytdVar, heaVar, 2);
                        return;
                    }
                    qxd qxdVar = new qxd();
                    qxdVar.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
                    qxdVar.msg_id = xa7Var.j1();
                    qxdVar.game = njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class);
                    TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
                    if (tL_inlineButtonTypeCallback != null && tL_inlineButtonTypeCallback.requires_password) {
                        qxdVar.password = y2cVar != null ? y2cVar : new x2c();
                    }
                    if (keyboardButtonProto.getData() != null) {
                        qxdVar.data = keyboardButtonProto.getData();
                    }
                    getConnectionsManager().sendRequest(qxdVar, heaVar, 2);
                    return;
                }
                if ((message.media.flags & 4) != 0) {
                    r5e r5eVar = new r5e();
                    r5eVar.msg_id = xa7Var.k.media.receipt_msg_id;
                    r5eVar.peer = getMessagesController().p1(xa7Var.k.peer_id);
                    tLObjectArr[0] = r5eVar;
                    getConnectionsManager().sendRequest(r5eVar, heaVar, 2);
                    return;
                }
                q5e q5eVar = new q5e();
                n4c n4cVar = new n4c();
                n4cVar.msg_id = xa7Var.j1();
                n4cVar.peer = getMessagesController().p1(xa7Var.k.peer_id);
                q5eVar.invoice = n4cVar;
                JSONObject u = ny0.u(null, false);
                if (u != null) {
                    vxb vxbVar = new vxb();
                    q5eVar.theme_params = vxbVar;
                    vxbVar.data = u.toString();
                }
                tLObjectArr[0] = q5eVar;
                getConnectionsManager().sendRequest(q5eVar, heaVar, 2);
                return;
            }
            i = 1;
        }
        z2 = false;
        String str4 = xa7.E0(xa7Var.k) + "_" + xa7Var.j1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i;
        this.r.put(str4, Boolean.TRUE);
        String str22 = xa7.E0(xa7Var.k) + "_" + xa7Var.j1();
        HashMap hashMap2 = this.s;
        list = (List) hashMap2.get(str22);
        if (list == null) {
        }
        list.add(str4);
        TLObject[] tLObjectArr2 = new TLObject[1];
        hea heaVar2 = new hea(this, str4, list, z2, xa7Var, keyboardButtonProto, yv1Var, twoStepVerificationActivity, tLObjectArr2, y2cVar, z);
        if (!z2) {
        }
    }

    public final void n0(xa7 xa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        if (xa7Var == null || keyboardButtonProto == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(xa7.E0(xa7Var.k));
        sb.append("_");
        sb.append(xa7Var.j1());
        sb.append("_");
        sb.append(Utilities.f(keyboardButtonProto.getData()));
        sb.append("_");
        sb.append(njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) ? "1" : "0");
        this.n.put(sb.toString(), xa7Var);
        this.K.p();
    }

    public final v6c o(TLRPC.TL_messageReplyHeader tL_messageReplyHeader) {
        v6c v6cVar = new v6c();
        v6cVar.reply_to_msg_id = tL_messageReplyHeader.reply_to_msg_id;
        int i = tL_messageReplyHeader.flags;
        if ((i & 2) != 0) {
            v6cVar.flags |= 1;
            v6cVar.top_msg_id = tL_messageReplyHeader.reply_to_top_id;
        }
        if ((i & 1) != 0) {
            v6cVar.flags |= 2;
            v6cVar.reply_to_peer_id = gj7.w1(this.currentAccount).p1(tL_messageReplyHeader.reply_to_peer_id);
        }
        if (tL_messageReplyHeader.quote) {
            ArrayList<TL_iv.RichText> arrayList = tL_messageReplyHeader.quote_rich;
            if (arrayList != null) {
                v6cVar.quote_rich = arrayList;
            } else if ((tL_messageReplyHeader.flags & 64) != 0) {
                v6cVar.flags |= 4;
                v6cVar.quote_text = tL_messageReplyHeader.quote_text;
            }
            if (arrayList == null && (tL_messageReplyHeader.flags & 128) != 0) {
                v6cVar.flags |= 8;
                v6cVar.quote_entities = tL_messageReplyHeader.quote_entities;
            }
            if ((tL_messageReplyHeader.flags & 1024) != 0) {
                v6cVar.flags |= 16;
                v6cVar.quote_offset = tL_messageReplyHeader.quote_offset;
            }
        }
        if ((tL_messageReplyHeader.flags & 2048) != 0) {
            v6cVar.flags |= 64;
            v6cVar.todo_item_id = tL_messageReplyHeader.todo_item_id;
        }
        byte[] bArr = tL_messageReplyHeader.poll_option;
        if (bArr != null) {
            v6cVar.poll_option = bArr;
        }
        return v6cVar;
    }

    public final void o0(p5c p5cVar, TLRPC.TL_inputMediaGame tL_inputMediaGame, long j, long j2) {
        NativeByteBuffer nativeByteBuffer;
        if (p5cVar == null || tL_inputMediaGame == null) {
            return;
        }
        TLRPC.TL_messages_sendMedia tL_messages_sendMedia = new TLRPC.TL_messages_sendMedia();
        tL_messages_sendMedia.peer = p5cVar;
        boolean z = p5cVar instanceof r5c;
        int i = this.currentAccount;
        if (z) {
            tL_messages_sendMedia.silent = gj7.w1(i).c4.getBoolean("silent_" + (-p5cVar.channel_id), false);
        } else if (p5cVar instanceof v5c) {
            tL_messages_sendMedia.silent = gj7.w1(i).c4.getBoolean("silent_" + (-p5cVar.chat_id), false);
        } else {
            tL_messages_sendMedia.silent = gj7.w1(i).c4.getBoolean("silent_" + p5cVar.user_id, false);
        }
        tL_messages_sendMedia.random_id = j != 0 ? j : D();
        tL_messages_sendMedia.message = "";
        tL_messages_sendMedia.media = tL_inputMediaGame;
        long M2 = pe2.M(getMessagesController().O0(Long.valueOf(p5cVar.chat_id)), getMessagesController().P0(p5cVar.chat_id), false);
        if (M2 != b6f.h(this.currentAccount).e()) {
            tL_messages_sendMedia.send_as = getMessagesController().n1(M2);
        }
        long Q1 = getMessagesController().Q1(fj3.m(p5cVar));
        if (Q1 <= 0) {
            Q1 = fj3.j(getMessagesController().T2(fj3.m(p5cVar)));
        }
        if (Q1 > 0) {
            tL_messages_sendMedia.flags |= TLObject.FLAG_21;
            tL_messages_sendMedia.allow_paid_stars = Q1;
        }
        if (j2 == 0) {
            NativeByteBuffer nativeByteBuffer2 = null;
            try {
                nativeByteBuffer = new NativeByteBuffer(p5cVar.getObjectSize() + tL_inputMediaGame.getObjectSize() + 12);
            } catch (Exception e) {
                e = e;
            }
            try {
                nativeByteBuffer.writeInt32(3);
                nativeByteBuffer.writeInt64(j);
                p5cVar.serializeToStream(nativeByteBuffer);
                tL_inputMediaGame.serializeToStream(nativeByteBuffer);
            } catch (Exception e2) {
                e = e2;
                nativeByteBuffer2 = nativeByteBuffer;
                tg4.g(e, true);
                nativeByteBuffer = nativeByteBuffer2;
                j2 = getMessagesStorage().B(nativeByteBuffer);
                getConnectionsManager().sendRequest(tL_messages_sendMedia, new vw2(this, j2, (byte) 6));
            }
            j2 = getMessagesStorage().B(nativeByteBuffer);
        }
        getConnectionsManager().sendRequest(tL_messages_sendMedia, new vw2(this, j2, (byte) 6));
    }

    public final c7c p(TL_stories.StoryItem storyItem) {
        c7c c7cVar = new c7c();
        c7cVar.story_id = storyItem.id;
        c7cVar.peer = getMessagesController().n1(storyItem.dialogId);
        return c7cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:250:0x0844, code lost:
    
        if (r13.contains(java.lang.Integer.valueOf(r4.reply_to_msg_id)) != false) goto L365;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0a22  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0a8c  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0aa1  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0ac9  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0b0f  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0b1a  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0a4c  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x09bd  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0998  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int p0(final ArrayList arrayList, long j, final boolean z, final boolean z2, final boolean z3, final int i, final int i2, final xa7 xa7Var, final int i3, long j2, final long j3, final hd7 hd7Var) {
        rzc c2;
        tub O0;
        long j4;
        boolean z4;
        boolean z5;
        long j5;
        String str;
        boolean s;
        boolean v;
        boolean o;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        boolean z12;
        boolean z13;
        long j6;
        long j7;
        tub tubVar;
        String str3;
        ArrayList<Integer> arrayList2;
        long j8;
        ArrayList<Long> arrayList3;
        xo6 xo6Var;
        boolean z14;
        ArrayList arrayList4;
        cic cicVar;
        ArrayList arrayList5;
        xo6 xo6Var2;
        int i4;
        int i5;
        int i6;
        TLRPC.TL_message tL_message;
        ArrayList<Long> arrayList6;
        xo6 xo6Var3;
        int i7;
        ArrayList<Integer> arrayList7;
        tub tubVar2;
        String str4;
        TLRPC.Message message;
        qzc b2;
        hfc hfcVar;
        cic cicVar2;
        TLRPC.MessageMedia messageMedia;
        long j9;
        ylc ylcVar;
        TLRPC.ReplyMarkup replyMarkup;
        long j10;
        tub tubVar3;
        long M2;
        String str5;
        long j11;
        ArrayList<Integer> arrayList8;
        boolean z15;
        boolean z16;
        TLRPC.Message message2;
        int i8;
        int i9;
        int i10;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i11;
        gxd gxdVar;
        ArrayList arrayList11;
        ArrayList arrayList12;
        cf7 cf7Var;
        TLRPC.Message message3;
        TLRPC.MessageReplyHeader messageReplyHeader;
        cic cicVar3;
        TLRPC.MessageReplyHeader messageReplyHeader2;
        int i12;
        int i13;
        TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow;
        hfc hfcVar2;
        long n;
        int i14;
        int i15;
        int i16;
        final vfa vfaVar = this;
        final long j12 = j;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        long e = vfaVar.getUserConfig().e();
        if (fj3.B(j12)) {
            long j13 = j3;
            hd7 hd7Var2 = hd7Var;
            long j14 = vfaVar.getMessagesController().c1(Integer.valueOf((int) j12)).user_id;
            boolean z17 = (!fj3.D(j14) || vfaVar.getMessagesController().b2(Long.valueOf(j14)) == null || (c2 = vfaVar.getMessagesController().c2(j14)) == null) ? true : !c2.voice_messages_forbidden;
            int i17 = 0;
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                xa7 xa7Var2 = (xa7) arrayList.get(i18);
                if (!z17) {
                    if (xa7.e5(xa7Var2.k)) {
                        if (i17 == 0) {
                            i17 = 7;
                        }
                    } else if (xa7.v4(xa7Var2.k) && i17 == 0) {
                        i17 = 8;
                    }
                }
            }
            if (i17 == 0) {
                int i19 = 0;
                while (i19 < arrayList.size()) {
                    vfaVar.b0((xa7) arrayList.get(i19), j12, j2, j13, hd7Var2);
                    i19++;
                    vfaVar = this;
                    j12 = j;
                    j13 = j3;
                    hd7Var2 = hd7Var;
                }
            }
            return i17;
        }
        cic C1 = vfaVar.getMessagesController().C1(j12);
        long Q1 = vfaVar.getMessagesController().Q1(j12);
        if (Q1 <= 0) {
            Q1 = fj3.j(vfaVar.getMessagesController().T2(j12));
        }
        if (Q1 != j2) {
            qk.X(vfaVar.currentAccount, j12, Math.max(1, arrayList.size()), new d8f() { // from class: rea
                @Override // d8f
                public final void a(Object obj) {
                    vfa.this.p0(arrayList, j12, z, z2, z3, i, i2, xa7Var, i3, ((Long) obj).longValue(), j3, hd7Var);
                }
            });
            return 0;
        }
        ArrayList arrayList13 = arrayList;
        int i20 = 0;
        int i21 = 1;
        if (!fj3.D(j12)) {
            O0 = getMessagesController().O0(Long.valueOf(-j12));
            if (pe2.T(O0)) {
                z4 = O0.signatures;
                boolean z18 = O0.megagroup;
                boolean z19 = !z18;
                if (z18 || !O0.has_link) {
                    z5 = z19;
                } else {
                    z5 = z19;
                    vub P0 = getMessagesController().P0(O0.id);
                    if (P0 != null) {
                        j4 = P0.linked_chat_id;
                    }
                }
                j4 = 0;
            } else {
                j4 = 0;
                z4 = false;
                z5 = false;
            }
            if (O0 != null) {
                j5 = j4;
                str = getMessagesController().D0(O0.id, e);
            } else {
                j5 = j4;
                str = null;
            }
            boolean t = pe2.t(O0);
            boolean p = pe2.p(O0);
            boolean u = pe2.u(O0);
            boolean l = pe2.l(O0);
            boolean m = pe2.m(O0);
            boolean r = pe2.r(O0);
            s = pe2.s(O0);
            v = pe2.v(O0);
            o = pe2.o(O0);
            z6 = r;
            z7 = m;
            z8 = l;
            z9 = u;
            z10 = z5;
            z11 = z4;
            str2 = str;
            long j15 = j5;
            z12 = t;
            z13 = p;
            j6 = j15;
        } else {
            if (getMessagesController().b2(Long.valueOf(j12)) == null) {
                return 0;
            }
            boolean z20 = getMessagesController().c2(j12) != null ? !r6.voice_messages_forbidden : true;
            v = z20;
            s = z20;
            j6 = 0;
            z11 = false;
            z10 = false;
            z12 = true;
            z13 = true;
            z9 = true;
            z8 = true;
            z7 = true;
            z6 = true;
            o = true;
            O0 = null;
            str2 = null;
        }
        xo6 xo6Var4 = new xo6();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList<Long> arrayList16 = new ArrayList<>();
        ArrayList<Integer> arrayList17 = new ArrayList<>();
        xo6 xo6Var5 = new xo6();
        p5c n1 = getMessagesController().n1(j12);
        boolean z21 = j12 == e;
        int i22 = 0;
        ArrayList arrayList18 = arrayList15;
        ArrayList<Long> arrayList19 = arrayList16;
        ArrayList<Integer> arrayList20 = arrayList17;
        xo6 xo6Var6 = xo6Var5;
        p5c p5cVar = n1;
        int i23 = 0;
        ArrayList arrayList21 = arrayList14;
        boolean z22 = false;
        while (i22 < arrayList13.size()) {
            xa7 xa7Var3 = (xa7) arrayList13.get(i22);
            if (xa7Var3.j1() <= 0 || xa7Var3.B5()) {
                j7 = e;
                tubVar = O0;
                str3 = str2;
                arrayList2 = arrayList20;
                j8 = j6;
                arrayList3 = arrayList19;
                xo6Var = xo6Var6;
                z14 = z21;
                arrayList4 = arrayList18;
                cicVar = C1;
                arrayList5 = arrayList21;
                xo6Var2 = xo6Var4;
                if (xa7Var3.D != 0 || TextUtils.isEmpty(xa7Var3.v)) {
                    j12 = j;
                    i4 = i22;
                } else {
                    TLRPC.MessageMedia messageMedia2 = xa7Var3.k.media;
                    j2d j2dVar = messageMedia2 != null ? messageMedia2.webpage : null;
                    i4 = i22;
                    tfa c = tfa.c(xa7Var3.v.toString(), j, null, xa7Var, j2dVar, j2dVar != null ? i21 : 0, xa7Var3.k.entities, null, null, z3, i, i2, null, false);
                    j12 = j;
                    c.V = hd7Var;
                    c.T = j3;
                    c.O = xa7.O1(xa7Var3.k);
                    c.P = xa7.N1(xa7Var3.k);
                    q0(c);
                }
            } else {
                if (xa7Var3.F4() || xa7Var3.U2()) {
                    i5 = i22;
                } else {
                    i5 = i22;
                    if (!xa7.G3(xa7Var3.k) && !(xa7.s1(xa7Var3.k) instanceof TLRPC.TL_messageMediaGame)) {
                        i6 = i20;
                        if (!z12 || i6 == 0) {
                            if (!z13) {
                                TLRPC.Message message4 = xa7Var3.k;
                                if ((message4.media instanceof TLRPC.TL_messageMediaPhoto) && !xa7.Y4(message4) && i6 == 0) {
                                    if (i23 == 0) {
                                        i15 = pe2.P(16, O0) ? 10 : 12;
                                        j7 = e;
                                        tubVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i23 = i15;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        cicVar = C1;
                                        arrayList5 = arrayList21;
                                        xo6Var2 = xo6Var4;
                                        i22 = i4 + 1;
                                        arrayList13 = arrayList;
                                        xo6Var4 = xo6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = cicVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = tubVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i20 = 0;
                                    }
                                    j7 = e;
                                    tubVar = O0;
                                    str3 = str2;
                                    arrayList2 = arrayList20;
                                    j8 = j6;
                                    xo6Var = xo6Var6;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    cicVar = C1;
                                    arrayList3 = arrayList19;
                                    arrayList5 = arrayList21;
                                    xo6Var2 = xo6Var4;
                                }
                            }
                            if (o && xa7Var3.V3()) {
                                if (i23 == 0) {
                                    i15 = pe2.P(18, O0) ? 19 : 20;
                                    j7 = e;
                                    tubVar = O0;
                                    str3 = str2;
                                    j8 = j6;
                                    i23 = i15;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    cicVar = C1;
                                    arrayList5 = arrayList21;
                                    xo6Var2 = xo6Var4;
                                    i22 = i4 + 1;
                                    arrayList13 = arrayList;
                                    xo6Var4 = xo6Var2;
                                    arrayList21 = arrayList5;
                                    C1 = cicVar;
                                    e = j7;
                                    z21 = z14;
                                    j6 = j8;
                                    O0 = tubVar;
                                    str2 = str3;
                                    arrayList18 = arrayList4;
                                    i20 = 0;
                                }
                                j7 = e;
                                tubVar = O0;
                                str3 = str2;
                                arrayList2 = arrayList20;
                                j8 = j6;
                                xo6Var = xo6Var6;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                cicVar = C1;
                                arrayList3 = arrayList19;
                                arrayList5 = arrayList21;
                                xo6Var2 = xo6Var4;
                            } else {
                                if (!z9) {
                                    TLRPC.Message message5 = xa7Var3.k;
                                    if ((message5.media instanceof TLRPC.TL_messageMediaPhoto) && xa7.Y4(message5) && i6 == 0) {
                                        if (i23 == 0) {
                                            i16 = pe2.P(17, O0) ? 9 : 11;
                                            i23 = i16;
                                            j7 = e;
                                            tubVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            cicVar = C1;
                                            arrayList5 = arrayList21;
                                            xo6Var2 = xo6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            xo6Var4 = xo6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = cicVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = tubVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                        j7 = e;
                                        tubVar = O0;
                                        str3 = str2;
                                        arrayList2 = arrayList20;
                                        j8 = j6;
                                        xo6Var = xo6Var6;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        cicVar = C1;
                                        arrayList3 = arrayList19;
                                        arrayList5 = arrayList21;
                                        xo6Var2 = xo6Var4;
                                    }
                                }
                                if (!z6) {
                                    TLRPC.MessageMedia messageMedia3 = xa7Var3.k.media;
                                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPoll) {
                                        if (i23 == 0) {
                                            i16 = pe2.P(10, O0) ? 6 : 3;
                                            i23 = i16;
                                            j7 = e;
                                            tubVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            cicVar = C1;
                                            arrayList5 = arrayList21;
                                            xo6Var2 = xo6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            xo6Var4 = xo6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = cicVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = tubVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                                        if (i23 == 0) {
                                            i14 = pe2.P(10, O0) ? 21 : 22;
                                            j7 = e;
                                            tubVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i23 = i14;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            cicVar = C1;
                                            arrayList5 = arrayList21;
                                            xo6Var2 = xo6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            xo6Var4 = xo6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = cicVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = tubVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    }
                                    j7 = e;
                                    tubVar = O0;
                                    str3 = str2;
                                    arrayList2 = arrayList20;
                                    j8 = j6;
                                    xo6Var = xo6Var6;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    cicVar = C1;
                                    arrayList3 = arrayList19;
                                    arrayList5 = arrayList21;
                                    xo6Var2 = xo6Var4;
                                }
                                if (v && xa7.e5(xa7Var3.k)) {
                                    if (O0 != null) {
                                        if (i23 == 0) {
                                            i16 = pe2.P(20, O0) ? 13 : 14;
                                            i23 = i16;
                                            j7 = e;
                                            tubVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            cicVar = C1;
                                            arrayList5 = arrayList21;
                                            xo6Var2 = xo6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            xo6Var4 = xo6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = cicVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = tubVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    } else if (i23 == 0) {
                                        j7 = e;
                                        tubVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i23 = 7;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        cicVar = C1;
                                        arrayList5 = arrayList21;
                                        xo6Var2 = xo6Var4;
                                        i22 = i4 + 1;
                                        arrayList13 = arrayList;
                                        xo6Var4 = xo6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = cicVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = tubVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i20 = 0;
                                    }
                                } else if (s && xa7.v4(xa7Var3.k)) {
                                    if (O0 != null) {
                                        if (i23 == 0) {
                                            i15 = pe2.P(21, O0) ? 15 : 16;
                                            j7 = e;
                                            tubVar = O0;
                                            str3 = str2;
                                            j8 = j6;
                                            i23 = i15;
                                            i4 = i5;
                                            z14 = z21;
                                            arrayList4 = arrayList18;
                                            cicVar = C1;
                                            arrayList5 = arrayList21;
                                            xo6Var2 = xo6Var4;
                                            i22 = i4 + 1;
                                            arrayList13 = arrayList;
                                            xo6Var4 = xo6Var2;
                                            arrayList21 = arrayList5;
                                            C1 = cicVar;
                                            e = j7;
                                            z21 = z14;
                                            j6 = j8;
                                            O0 = tubVar;
                                            str2 = str3;
                                            arrayList18 = arrayList4;
                                            i20 = 0;
                                        }
                                    } else if (i23 == 0) {
                                        j7 = e;
                                        tubVar = O0;
                                        str3 = str2;
                                        j8 = j6;
                                        i4 = i5;
                                        z14 = z21;
                                        arrayList4 = arrayList18;
                                        i23 = 8;
                                        cicVar = C1;
                                        arrayList5 = arrayList21;
                                        xo6Var2 = xo6Var4;
                                        i22 = i4 + 1;
                                        arrayList13 = arrayList;
                                        xo6Var4 = xo6Var2;
                                        arrayList21 = arrayList5;
                                        C1 = cicVar;
                                        e = j7;
                                        z21 = z14;
                                        j6 = j8;
                                        O0 = tubVar;
                                        str2 = str3;
                                        arrayList18 = arrayList4;
                                        i20 = 0;
                                    }
                                } else if (!z8 || !(xa7Var3.k.media instanceof TLRPC.TL_messageMediaDocument) || i6 != 0) {
                                    tL_message = new TLRPC.TL_message();
                                    if (z || (xa7Var3.k.media instanceof TLRPC.TL_messageMediaWidget)) {
                                        if (xa7.E0(xa7Var3.k) == e || !xa7Var3.C3()) {
                                            arrayList6 = arrayList19;
                                            xo6Var3 = xo6Var6;
                                        } else {
                                            arrayList6 = arrayList19;
                                            xo6Var3 = xo6Var6;
                                            if (xa7Var3.k.from_id.user_id == e) {
                                                i7 = i21;
                                                if (xa7.y3(xa7Var3.k)) {
                                                    ifc ifcVar = new ifc();
                                                    tL_message.fwd_from = ifcVar;
                                                    TLRPC.Message message6 = xa7Var3.k;
                                                    hfc hfcVar3 = message6.fwd_from;
                                                    if ((hfcVar3.flags & 1) != 0) {
                                                        ifcVar.flags |= 1;
                                                        ifcVar.from_id = hfcVar3.from_id;
                                                    }
                                                    if ((hfcVar3.flags & 32) != 0) {
                                                        ifcVar.flags |= 32;
                                                        ifcVar.from_name = hfcVar3.from_name;
                                                    }
                                                    if ((hfcVar3.flags & 4) != 0) {
                                                        ifcVar.flags |= 4;
                                                        ifcVar.channel_post = hfcVar3.channel_post;
                                                    }
                                                    if ((hfcVar3.flags & 8) != 0) {
                                                        ifcVar.flags |= 8;
                                                        ifcVar.post_author = hfcVar3.post_author;
                                                    }
                                                    if ((j12 == e || z10) && (hfcVar3.flags & 16) != 0 && !n6f.A(xa7.E0(message6))) {
                                                        hfc hfcVar4 = tL_message.fwd_from;
                                                        hfcVar4.flags |= 16;
                                                        hfc hfcVar5 = xa7Var3.k.fwd_from;
                                                        hfcVar4.saved_from_peer = hfcVar5.saved_from_peer;
                                                        hfcVar4.saved_from_msg_id = hfcVar5.saved_from_msg_id;
                                                    }
                                                    tL_message.fwd_from.date = xa7Var3.k.fwd_from.date;
                                                    tL_message.flags = 4;
                                                } else if (i7 == 0) {
                                                    long d1 = xa7Var3.d1();
                                                    ifc ifcVar2 = new ifc();
                                                    tL_message.fwd_from = ifcVar2;
                                                    ifcVar2.channel_post = xa7Var3.j1();
                                                    tL_message.fwd_from.flags |= 4;
                                                    boolean C3 = xa7Var3.C3();
                                                    hfc hfcVar6 = tL_message.fwd_from;
                                                    if (C3) {
                                                        message = xa7Var3.k;
                                                        hfcVar6.from_id = message.from_id;
                                                        hfcVar6.flags |= 1;
                                                        tubVar2 = O0;
                                                        str4 = str2;
                                                        arrayList7 = arrayList20;
                                                    } else {
                                                        hfcVar6.from_id = new pic();
                                                        hfc hfcVar7 = tL_message.fwd_from;
                                                        cic cicVar4 = hfcVar7.from_id;
                                                        TLRPC.Message message7 = xa7Var3.k;
                                                        arrayList7 = arrayList20;
                                                        cic cicVar5 = message7.peer_id;
                                                        tubVar2 = O0;
                                                        str4 = str2;
                                                        cicVar4.channel_id = cicVar5.channel_id;
                                                        hfcVar7.flags |= 1;
                                                        if (message7.post && d1 > 0) {
                                                            cic cicVar6 = message7.from_id;
                                                            if (cicVar6 != null) {
                                                                cicVar5 = cicVar6;
                                                            }
                                                            hfcVar7.from_id = cicVar5;
                                                        }
                                                        message = message7;
                                                    }
                                                    if (message.post_author == null && !xa7Var3.b4() && d1 > 0 && xa7Var3.k.post && (b2 = getMessagesController().b2(Long.valueOf(d1))) != null) {
                                                        tL_message.fwd_from.post_author = hx2.m(i20, b2.first_name, b2.last_name);
                                                        tL_message.fwd_from.flags |= 8;
                                                    }
                                                    tL_message.date = xa7Var3.k.date;
                                                    tL_message.flags = 4;
                                                    if (j12 == e && (hfcVar = tL_message.fwd_from) != null) {
                                                        hfcVar.flags |= 16;
                                                        hfcVar.saved_from_msg_id = xa7Var3.j1();
                                                        hfc hfcVar8 = tL_message.fwd_from;
                                                        TLRPC.Message message8 = xa7Var3.k;
                                                        cicVar2 = message8.peer_id;
                                                        hfcVar8.saved_from_peer = cicVar2;
                                                        if (cicVar2.user_id == e) {
                                                            cicVar2.user_id = xa7.E0(message8);
                                                        }
                                                    }
                                                }
                                                tubVar2 = O0;
                                                str4 = str2;
                                                arrayList7 = arrayList20;
                                                if (j12 == e) {
                                                    hfcVar.flags |= 16;
                                                    hfcVar.saved_from_msg_id = xa7Var3.j1();
                                                    hfc hfcVar82 = tL_message.fwd_from;
                                                    TLRPC.Message message82 = xa7Var3.k;
                                                    cicVar2 = message82.peer_id;
                                                    hfcVar82.saved_from_peer = cicVar2;
                                                    if (cicVar2.user_id == e) {
                                                    }
                                                }
                                            }
                                        }
                                        i7 = i20;
                                        if (xa7.y3(xa7Var3.k)) {
                                        }
                                        tubVar2 = O0;
                                        str4 = str2;
                                        arrayList7 = arrayList20;
                                        if (j12 == e) {
                                        }
                                    } else {
                                        tubVar2 = O0;
                                        str4 = str2;
                                        arrayList7 = arrayList20;
                                        arrayList6 = arrayList19;
                                        xo6Var3 = xo6Var6;
                                    }
                                    if (xa7Var3.o5() && (hfcVar2 = tL_message.fwd_from) != null && hfcVar2.from_id != null) {
                                        hfcVar2.from_id = (cic) TLObject.deepCopy(xa7Var3.k.peer_id, new j57((byte) 26));
                                        n = fj3.n(xa7Var3.k.from_id);
                                        if (n > 0) {
                                            tL_message.via_bot_id = n;
                                        }
                                    }
                                    HashMap<String, String> hashMap = new HashMap<>();
                                    tL_message.params = hashMap;
                                    hashMap.put("fwd_id", String.valueOf(xa7Var3.j1()));
                                    tL_message.params.put("fwd_peer", String.valueOf(xa7.E0(xa7Var3.k)));
                                    if (!xa7Var3.k.restriction_reason.isEmpty()) {
                                        tL_message.restriction_reason = xa7Var3.k.restriction_reason;
                                        tL_message.flags |= TLObject.FLAG_22;
                                    }
                                    if (z7 && (xa7Var3.k.media instanceof TLRPC.TL_messageMediaWebPage)) {
                                        messageMedia = new TLRPC.TL_messageMediaEmpty();
                                        tL_message.media = messageMedia;
                                    } else {
                                        messageMedia = xa7Var3.k.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaWidget) {
                                            tL_message.media = messageMedia;
                                        } else {
                                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = (TLRPC.TL_messageMediaWidget) messageMedia;
                                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget2 = new TLRPC.TL_messageMediaWidget();
                                            tL_messageMediaWidget2.is_copy = i21;
                                            tL_messageMediaWidget2.width = tL_messageMediaWidget.width;
                                            tL_messageMediaWidget2.height = tL_messageMediaWidget.height;
                                            tL_messageMediaWidget2.payload = tL_messageMediaWidget.payload;
                                            tL_messageMediaWidget2.public_data = tL_messageMediaWidget.public_data;
                                            tL_messageMediaWidget2.public_data_hash = tL_messageMediaWidget.public_data_hash;
                                            tL_messageMediaWidget2.widget_id = tL_messageMediaWidget.widget_id;
                                            tL_message.media = tL_messageMediaWidget2;
                                            messageMedia = tL_messageMediaWidget2;
                                        }
                                    }
                                    TLRPC.Message message9 = xa7Var3.k;
                                    tL_message.invert_media = message9.invert_media;
                                    if (messageMedia != null) {
                                        tL_message.flags |= 512;
                                    }
                                    j9 = message9.via_bot_id;
                                    if (j9 != 0) {
                                        tL_message.via_bot_id = j9;
                                        tL_message.flags |= 2048;
                                    }
                                    if (j6 != 0) {
                                        wfc wfcVar = new wfc();
                                        tL_message.replies = wfcVar;
                                        wfcVar.comments = true;
                                        wfcVar.channel_id = j6;
                                        wfcVar.flags |= 1;
                                        tL_message.flags |= TLObject.FLAG_23;
                                    }
                                    if (z2 || tL_message.media == null) {
                                        tL_message.message = xa7Var3.k.message;
                                    }
                                    ylcVar = xa7Var3.k.rich_message;
                                    if (ylcVar != null) {
                                        tL_message.flags2 |= TLObject.FLAG_13;
                                        tL_message.rich_message = ylcVar;
                                    }
                                    if (tL_message.message == null) {
                                        tL_message.message = "";
                                    }
                                    tL_message.fwd_msg_id = xa7Var3.j1();
                                    TLRPC.Message message10 = xa7Var3.k;
                                    tL_message.attachPath = message10.attachPath;
                                    tL_message.entities = message10.entities;
                                    replyMarkup = message10.reply_markup;
                                    if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                        j8 = j6;
                                    } else {
                                        TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                                        TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup2 = new TLRPC.TL_replyInlineMarkup();
                                        tL_message.reply_markup = tL_replyInlineMarkup2;
                                        int size = tL_replyInlineMarkup.rows.size();
                                        int i24 = 0;
                                        boolean z23 = false;
                                        while (true) {
                                            j8 = j6;
                                            if (i24 >= size) {
                                                break;
                                            }
                                            TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = tL_replyInlineMarkup.rows.get(i24);
                                            int size2 = keyboardInlineButtonRow.buttons.size();
                                            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup3 = tL_replyInlineMarkup;
                                            int i25 = 0;
                                            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow2 = null;
                                            while (true) {
                                                if (i25 >= size2) {
                                                    break;
                                                }
                                                int i26 = size2;
                                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = keyboardInlineButtonRow.buttons.get(i25);
                                                int i27 = i25;
                                                TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) njd.a(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                                                TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow2 = keyboardInlineButtonRow;
                                                if (tL_inlineButtonTypeUrlAuth == null && !njd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) && !njd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) && !njd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                                    z23 = true;
                                                    break;
                                                }
                                                if (tL_inlineButtonTypeUrlAuth != null) {
                                                    TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
                                                    i12 = size;
                                                    TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth2 = new TL_keyboard.TL_inlineButtonTypeUrlAuth();
                                                    tL_keyboardInlineButton.type = tL_inlineButtonTypeUrlAuth2;
                                                    i13 = i24;
                                                    tL_inlineButtonTypeUrlAuth2.flags = tL_inlineButtonTypeUrlAuth.flags;
                                                    tL_keyboardInlineButton.style = keyboardInlineButton.style;
                                                    String str6 = tL_inlineButtonTypeUrlAuth.fwd_text;
                                                    if (str6 != null) {
                                                        tL_inlineButtonTypeUrlAuth2.fwd_text = str6;
                                                        tL_keyboardInlineButton.text = str6;
                                                    } else {
                                                        tL_keyboardInlineButton.text = keyboardInlineButton.text;
                                                    }
                                                    tL_inlineButtonTypeUrlAuth2.url = tL_inlineButtonTypeUrlAuth.url;
                                                    tL_inlineButtonTypeUrlAuth2.button_id = tL_inlineButtonTypeUrlAuth.button_id;
                                                    keyboardInlineButton = tL_keyboardInlineButton;
                                                } else {
                                                    i12 = size;
                                                    i13 = i24;
                                                }
                                                if (tL_keyboardInlineButtonRow2 == null) {
                                                    tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
                                                    tL_replyInlineMarkup2.rows.add(tL_keyboardInlineButtonRow);
                                                } else {
                                                    tL_keyboardInlineButtonRow = tL_keyboardInlineButtonRow2;
                                                }
                                                tL_keyboardInlineButtonRow.buttons.add(keyboardInlineButton);
                                                tL_keyboardInlineButtonRow2 = tL_keyboardInlineButtonRow;
                                                i25 = i27 + 1;
                                                size2 = i26;
                                                keyboardInlineButtonRow = keyboardInlineButtonRow2;
                                                size = i12;
                                                i24 = i13;
                                            }
                                            int i28 = size;
                                            int i29 = i24;
                                            if (z23) {
                                                break;
                                            }
                                            i24 = i29 + 1;
                                            tL_replyInlineMarkup = tL_replyInlineMarkup3;
                                            j6 = j8;
                                            size = i28;
                                        }
                                        if (z23) {
                                            xa7Var3.k.reply_markup = null;
                                            tL_message.flags &= -65;
                                        } else {
                                            tL_message.flags |= 64;
                                        }
                                    }
                                    if (!tL_message.entities.isEmpty()) {
                                        tL_message.flags |= 128;
                                    }
                                    if (tL_message.attachPath == null) {
                                        tL_message.attachPath = "";
                                    }
                                    int i30 = getUserConfig().i();
                                    tL_message.id = i30;
                                    tL_message.local_id = i30;
                                    tL_message.out = true;
                                    j10 = xa7Var3.k.grouped_id;
                                    if (j10 != 0) {
                                        Long l2 = (Long) xo6Var4.f(j10);
                                        if (l2 == null) {
                                            l2 = Long.valueOf(Utilities.b.nextLong());
                                            xo6Var4.k(xa7Var3.k.grouped_id, l2);
                                        }
                                        tL_message.grouped_id = l2.longValue();
                                        tL_message.flags |= 131072;
                                    }
                                    if (C1.channel_id == 0 && z10) {
                                        if (z11) {
                                            tic ticVar = new tic();
                                            tL_message.from_id = ticVar;
                                            ticVar.user_id = e;
                                        } else {
                                            tL_message.from_id = C1;
                                        }
                                        tL_message.post = true;
                                        tubVar3 = tubVar2;
                                    } else {
                                        tubVar3 = tubVar2;
                                        M2 = pe2.M(tubVar3, getMessagesController().P0(-j12), true);
                                        if (M2 != e) {
                                            tic ticVar2 = new tic();
                                            tL_message.from_id = ticVar2;
                                            ticVar2.user_id = e;
                                            tL_message.flags |= 256;
                                        } else {
                                            tL_message.from_id = getMessagesController().C1(M2);
                                            str5 = str4;
                                            if (str4 != null) {
                                                tL_message.post_author = str5;
                                                tL_message.flags |= 65536;
                                            }
                                            j11 = tL_message.random_id;
                                            if (j11 == 0) {
                                                j11 = D();
                                                tL_message.random_id = j11;
                                            }
                                            ArrayList<Long> arrayList22 = arrayList6;
                                            arrayList22.add(Long.valueOf(j11));
                                            xo6 xo6Var7 = xo6Var3;
                                            xo6Var7.k(tL_message.random_id, tL_message);
                                            if (xa7.p3(xa7Var3.k)) {
                                                arrayList8 = arrayList7;
                                                arrayList8.add(Integer.valueOf(tL_message.fwd_msg_id));
                                                z15 = z22;
                                            } else {
                                                arrayList8 = arrayList7;
                                                arrayList8.add(Integer.valueOf(xa7Var3.T0()));
                                                z15 = true;
                                            }
                                            tL_message.date = i == 0 ? i : getConnectionsManager().getCurrentTime();
                                            p5c p5cVar2 = p5cVar;
                                            z16 = p5cVar2 instanceof r5c;
                                            if (z16 || !z10) {
                                                j7 = e;
                                                message2 = xa7Var3.k;
                                                if ((message2.flags & 1024) != 0 && i == 0) {
                                                    tL_message.views = message2.views;
                                                    tL_message.flags |= 1024;
                                                }
                                                tL_message.unread = true;
                                            } else {
                                                j7 = e;
                                                if (i == 0) {
                                                    tL_message.views = 1;
                                                    tL_message.flags |= 1024;
                                                }
                                            }
                                            tL_message.dialog_id = j12;
                                            tL_message.peer_id = C1;
                                            if (!xa7.e5(tL_message) || xa7.v4(tL_message)) {
                                                if (z16 || xa7.w0(xa7Var3.k) == 0) {
                                                    tL_message.media_unread = true;
                                                } else {
                                                    tL_message.media_unread = xa7Var3.k.media_unread;
                                                }
                                            }
                                            if (xa7Var == null && hd7Var == null && (messageReplyHeader = (message3 = xa7Var3.k).reply_to) != null) {
                                                cicVar3 = messageReplyHeader.reply_to_peer_id;
                                                if (cicVar3 != null || xa7.K5(cicVar3, message3.peer_id)) {
                                                    messageReplyHeader2 = xa7Var3.k.reply_to;
                                                    if ((messageReplyHeader2.flags & 16) != 0) {
                                                    }
                                                }
                                                tL_message.flags |= 8;
                                                tL_message.reply_to = xa7Var3.k.reply_to;
                                            }
                                            i8 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                            if (i8 <= 0) {
                                                tL_message.flags2 |= 64;
                                                i9 = i8;
                                                tL_message.paid_message_stars = j2;
                                            } else {
                                                i9 = i8;
                                            }
                                            cic cicVar7 = C1;
                                            if (j3 != 0) {
                                                tL_message.saved_peer_id = getMessagesController().C1(j3);
                                                tL_message.flags |= TLObject.FLAG_28;
                                            }
                                            if (hd7Var != null) {
                                                tL_message.suggested_post = hd7Var.c();
                                            }
                                            str3 = str5;
                                            i10 = i9;
                                            xa7 xa7Var4 = new xa7(this.currentAccount, tL_message, true, true);
                                            xa7Var4.r1 = i == 0;
                                            xa7Var4.k.send_state = 1;
                                            xa7Var4.Y1 = true;
                                            ArrayList arrayList23 = arrayList21;
                                            arrayList23.add(xa7Var4);
                                            arrayList9 = arrayList18;
                                            arrayList9.add(tL_message);
                                            tubVar = tubVar3;
                                            xo6Var2 = xo6Var4;
                                            o5b.v(this.currentAccount, false).b(xa7Var4);
                                            if (xa7Var3.C != null) {
                                                int i31 = 0;
                                                while (i31 < arrayList.size()) {
                                                    arrayList10 = arrayList;
                                                    int i32 = i31;
                                                    if (((xa7) arrayList10.get(i31)).j1() == xa7Var3.C.j1()) {
                                                        TLRPC.Message message11 = xa7Var4.k;
                                                        xa7 xa7Var5 = xa7Var3.C;
                                                        message11.replyMessage = xa7Var5.k;
                                                        xa7Var4.C = xa7Var5;
                                                        break;
                                                    }
                                                    i31 = i32 + 1;
                                                }
                                            }
                                            arrayList10 = arrayList;
                                            e0(tL_message, i == 0);
                                            if (y21.a) {
                                                StringBuilder sb = new StringBuilder("forward message user_id = ");
                                                sb.append(p5cVar2.user_id);
                                                sb.append(" chat_id = ");
                                                sb.append(p5cVar2.chat_id);
                                                sb.append(" channel_id = ");
                                                sb.append(p5cVar2.channel_id);
                                                sb.append(" access_hash = ");
                                                vs8.r(p5cVar2.access_hash, sb);
                                            }
                                            if (xa7Var != null && hd7Var == null) {
                                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                                tL_message.reply_to = tL_messageReplyHeader;
                                                tL_messageReplyHeader.flags |= 16;
                                                tL_messageReplyHeader.reply_to_msg_id = xa7Var.j1();
                                                if (xa7Var.p) {
                                                    TLRPC.MessageReplyHeader messageReplyHeader3 = tL_message.reply_to;
                                                    messageReplyHeader3.forum_topic = true;
                                                    messageReplyHeader3.flags |= 8;
                                                }
                                            }
                                            if (arrayList9.size() == 100) {
                                                i11 = i5;
                                                if (i11 != arrayList10.size() - 1 && (i11 == arrayList10.size() - 1 || xa7.E0(((xa7) arrayList10.get(i11 + 1)).k) == xa7.E0(xa7Var3.k))) {
                                                    arrayList4 = arrayList9;
                                                    arrayList3 = arrayList22;
                                                    arrayList2 = arrayList8;
                                                    cicVar = cicVar7;
                                                    xo6Var = xo6Var7;
                                                    i21 = 1;
                                                    p5cVar = p5cVar2;
                                                    z14 = z21;
                                                    arrayList5 = arrayList23;
                                                    j12 = j;
                                                    i4 = i11;
                                                    z22 = z15;
                                                }
                                            } else {
                                                i11 = i5;
                                            }
                                            getMessagesStorage().n1(0, i == 0 ? 1 : 0, 0L, new ArrayList(arrayList9), false);
                                            getMessagesController().G5(i == 0 ? 1 : 0, j12, arrayList23);
                                            getNotificationCenter().k(yv7.r, new Object[0]);
                                            getUserConfig().u(false);
                                            gxdVar = new gxd();
                                            gxdVar.to_peer = p5cVar2;
                                            gxdVar.silent = z3 || ss6.y("silent_", j12, gj7.w1(this.currentAccount).c4, false);
                                            if (xa7Var != null) {
                                                gxdVar.top_msg_id = xa7Var.j1();
                                                gxdVar.flags |= 512;
                                            }
                                            if (i != 0) {
                                                gxdVar.schedule_date = i;
                                                int i33 = gxdVar.flags;
                                                gxdVar.flags = i33 | 1024;
                                                if (i2 != 0) {
                                                    gxdVar.schedule_repeat_period = i2;
                                                    gxdVar.flags = i33 | 16778240;
                                                }
                                            }
                                            if (xa7Var3.k.peer_id instanceof pic) {
                                                arrayList11 = arrayList9;
                                                gxdVar.from_peer = new x5c();
                                            } else {
                                                arrayList11 = arrayList9;
                                                tub O02 = getMessagesController().O0(Long.valueOf(xa7Var3.k.peer_id.channel_id));
                                                r5c r5cVar = new r5c();
                                                gxdVar.from_peer = r5cVar;
                                                r5cVar.channel_id = xa7Var3.k.peer_id.channel_id;
                                                if (O02 != null) {
                                                    r5cVar.access_hash = O02.access_hash;
                                                }
                                            }
                                            gxdVar.random_id = arrayList22;
                                            gxdVar.id = arrayList8;
                                            gxdVar.drop_author = z;
                                            gxdVar.drop_media_captions = z2;
                                            gxdVar.with_my_score = arrayList10.size() != 1 && ((xa7) arrayList10.get(0)).k.with_my_score;
                                            gxdVar.from_ephemeral = z15;
                                            if (i3 >= 0) {
                                                gxdVar.flags |= TLObject.FLAG_20;
                                                gxdVar.video_timestamp = i3;
                                            }
                                            if (i10 > 0) {
                                                gxdVar.flags |= TLObject.FLAG_21;
                                                gxdVar.allow_paid_stars = gxdVar.id.size() * j2;
                                            }
                                            if (hd7Var != null) {
                                                gxdVar.suggested_post = hd7Var.c();
                                                if (xa7Var != null) {
                                                    v6c v6cVar = new v6c();
                                                    gxdVar.reply_to = v6cVar;
                                                    v6cVar.reply_to_msg_id = xa7Var.j1();
                                                }
                                            }
                                            a(gxdVar, j3);
                                            arrayList12 = new ArrayList(arrayList23);
                                            boolean z24 = z21;
                                            arrayList5 = arrayList23;
                                            p5cVar = p5cVar2;
                                            arrayList2 = arrayList8;
                                            ArrayList arrayList24 = arrayList11;
                                            i21 = 1;
                                            arrayList3 = arrayList22;
                                            xo6Var = xo6Var7;
                                            cicVar = cicVar7;
                                            arrayList4 = arrayList24;
                                            z14 = z24;
                                            cf7Var = new cf7(this, gxdVar, arrayList12, new sea(i, j, xo6Var7, xa7Var3, this, cicVar7, gxdVar, arrayList24, arrayList12, i != 2147483646, z24), (byte) 4);
                                            if (o5b.v(this.currentAccount, false).a(gxdVar, arrayList12, cf7Var)) {
                                                cf7Var.run();
                                            }
                                            if (i11 != arrayList.size() - 1) {
                                                arrayList5 = new ArrayList();
                                                arrayList4 = new ArrayList();
                                                arrayList19 = new ArrayList<>();
                                                arrayList20 = new ArrayList<>();
                                                xo6Var6 = new xo6();
                                                i4 = i11;
                                                z22 = z15;
                                                j12 = j;
                                                i22 = i4 + 1;
                                                arrayList13 = arrayList;
                                                xo6Var4 = xo6Var2;
                                                arrayList21 = arrayList5;
                                                C1 = cicVar;
                                                e = j7;
                                                z21 = z14;
                                                j6 = j8;
                                                O0 = tubVar;
                                                str2 = str3;
                                                arrayList18 = arrayList4;
                                                i20 = 0;
                                            }
                                            j12 = j;
                                            i4 = i11;
                                            z22 = z15;
                                        }
                                    }
                                    str5 = str4;
                                    j11 = tL_message.random_id;
                                    if (j11 == 0) {
                                    }
                                    ArrayList<Long> arrayList222 = arrayList6;
                                    arrayList222.add(Long.valueOf(j11));
                                    xo6 xo6Var72 = xo6Var3;
                                    xo6Var72.k(tL_message.random_id, tL_message);
                                    if (xa7.p3(xa7Var3.k)) {
                                    }
                                    tL_message.date = i == 0 ? i : getConnectionsManager().getCurrentTime();
                                    p5c p5cVar22 = p5cVar;
                                    z16 = p5cVar22 instanceof r5c;
                                    if (z16) {
                                    }
                                    j7 = e;
                                    message2 = xa7Var3.k;
                                    if ((message2.flags & 1024) != 0) {
                                        tL_message.views = message2.views;
                                        tL_message.flags |= 1024;
                                    }
                                    tL_message.unread = true;
                                    tL_message.dialog_id = j12;
                                    tL_message.peer_id = C1;
                                    if (!xa7.e5(tL_message)) {
                                    }
                                    if (z16) {
                                    }
                                    tL_message.media_unread = true;
                                    if (xa7Var == null) {
                                        cicVar3 = messageReplyHeader.reply_to_peer_id;
                                        if (cicVar3 != null) {
                                        }
                                        messageReplyHeader2 = xa7Var3.k.reply_to;
                                        if ((messageReplyHeader2.flags & 16) != 0) {
                                        }
                                    }
                                    i8 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                                    if (i8 <= 0) {
                                    }
                                    cic cicVar72 = C1;
                                    if (j3 != 0) {
                                    }
                                    if (hd7Var != null) {
                                    }
                                    str3 = str5;
                                    i10 = i9;
                                    xa7 xa7Var42 = new xa7(this.currentAccount, tL_message, true, true);
                                    xa7Var42.r1 = i == 0;
                                    xa7Var42.k.send_state = 1;
                                    xa7Var42.Y1 = true;
                                    ArrayList arrayList232 = arrayList21;
                                    arrayList232.add(xa7Var42);
                                    arrayList9 = arrayList18;
                                    arrayList9.add(tL_message);
                                    tubVar = tubVar3;
                                    xo6Var2 = xo6Var4;
                                    o5b.v(this.currentAccount, false).b(xa7Var42);
                                    if (xa7Var3.C != null) {
                                    }
                                    arrayList10 = arrayList;
                                    e0(tL_message, i == 0);
                                    if (y21.a) {
                                    }
                                    if (xa7Var != null) {
                                        TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                                        tL_message.reply_to = tL_messageReplyHeader2;
                                        tL_messageReplyHeader2.flags |= 16;
                                        tL_messageReplyHeader2.reply_to_msg_id = xa7Var.j1();
                                        if (xa7Var.p) {
                                        }
                                    }
                                    if (arrayList9.size() == 100) {
                                    }
                                    getMessagesStorage().n1(0, i == 0 ? 1 : 0, 0L, new ArrayList(arrayList9), false);
                                    getMessagesController().G5(i == 0 ? 1 : 0, j12, arrayList232);
                                    getNotificationCenter().k(yv7.r, new Object[0]);
                                    getUserConfig().u(false);
                                    gxdVar = new gxd();
                                    gxdVar.to_peer = p5cVar22;
                                    gxdVar.silent = z3 || ss6.y("silent_", j12, gj7.w1(this.currentAccount).c4, false);
                                    if (xa7Var != null) {
                                    }
                                    if (i != 0) {
                                    }
                                    if (xa7Var3.k.peer_id instanceof pic) {
                                    }
                                    gxdVar.random_id = arrayList222;
                                    gxdVar.id = arrayList8;
                                    gxdVar.drop_author = z;
                                    gxdVar.drop_media_captions = z2;
                                    gxdVar.with_my_score = arrayList10.size() != 1 && ((xa7) arrayList10.get(0)).k.with_my_score;
                                    gxdVar.from_ephemeral = z15;
                                    if (i3 >= 0) {
                                    }
                                    if (i10 > 0) {
                                    }
                                    if (hd7Var != null) {
                                    }
                                    a(gxdVar, j3);
                                    arrayList12 = new ArrayList(arrayList232);
                                    boolean z242 = z21;
                                    arrayList5 = arrayList232;
                                    p5cVar = p5cVar22;
                                    arrayList2 = arrayList8;
                                    ArrayList arrayList242 = arrayList11;
                                    i21 = 1;
                                    arrayList3 = arrayList222;
                                    xo6Var = xo6Var72;
                                    cicVar = cicVar72;
                                    arrayList4 = arrayList242;
                                    z14 = z242;
                                    cf7Var = new cf7(this, gxdVar, arrayList12, new sea(i, j, xo6Var72, xa7Var3, this, cicVar72, gxdVar, arrayList242, arrayList12, i != 2147483646, z242), (byte) 4);
                                    if (o5b.v(this.currentAccount, false).a(gxdVar, arrayList12, cf7Var)) {
                                    }
                                    if (i11 != arrayList.size() - 1) {
                                    }
                                    j12 = j;
                                    i4 = i11;
                                    z22 = z15;
                                } else if (i23 == 0) {
                                    i14 = pe2.P(19, O0) ? 17 : 18;
                                    j7 = e;
                                    tubVar = O0;
                                    str3 = str2;
                                    j8 = j6;
                                    i23 = i14;
                                    i4 = i5;
                                    z14 = z21;
                                    arrayList4 = arrayList18;
                                    cicVar = C1;
                                    arrayList5 = arrayList21;
                                    xo6Var2 = xo6Var4;
                                    i22 = i4 + 1;
                                    arrayList13 = arrayList;
                                    xo6Var4 = xo6Var2;
                                    arrayList21 = arrayList5;
                                    C1 = cicVar;
                                    e = j7;
                                    z21 = z14;
                                    j6 = j8;
                                    O0 = tubVar;
                                    str2 = str3;
                                    arrayList18 = arrayList4;
                                    i20 = 0;
                                }
                                j7 = e;
                                tubVar = O0;
                                str3 = str2;
                                arrayList2 = arrayList20;
                                j8 = j6;
                                xo6Var = xo6Var6;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                cicVar = C1;
                                arrayList3 = arrayList19;
                                arrayList5 = arrayList21;
                                xo6Var2 = xo6Var4;
                            }
                        } else {
                            if (i23 == 0) {
                                i15 = pe2.P(8, O0) ? 4 : i21;
                                j7 = e;
                                tubVar = O0;
                                str3 = str2;
                                j8 = j6;
                                i23 = i15;
                                i4 = i5;
                                z14 = z21;
                                arrayList4 = arrayList18;
                                cicVar = C1;
                                arrayList5 = arrayList21;
                                xo6Var2 = xo6Var4;
                                i22 = i4 + 1;
                                arrayList13 = arrayList;
                                xo6Var4 = xo6Var2;
                                arrayList21 = arrayList5;
                                C1 = cicVar;
                                e = j7;
                                z21 = z14;
                                j6 = j8;
                                O0 = tubVar;
                                str2 = str3;
                                arrayList18 = arrayList4;
                                i20 = 0;
                            }
                            j7 = e;
                            tubVar = O0;
                            str3 = str2;
                            arrayList2 = arrayList20;
                            j8 = j6;
                            xo6Var = xo6Var6;
                            i4 = i5;
                            z14 = z21;
                            arrayList4 = arrayList18;
                            cicVar = C1;
                            arrayList3 = arrayList19;
                            arrayList5 = arrayList21;
                            xo6Var2 = xo6Var4;
                        }
                    }
                }
                i6 = i21;
                if (z12) {
                }
                if (!z13) {
                }
                if (o) {
                }
                if (!z9) {
                }
                if (!z6) {
                }
                if (v) {
                }
                if (s) {
                }
                if (!z8) {
                }
                tL_message = new TLRPC.TL_message();
                if (z) {
                }
                if (xa7.E0(xa7Var3.k) == e) {
                }
                arrayList6 = arrayList19;
                xo6Var3 = xo6Var6;
                i7 = i20;
                if (xa7.y3(xa7Var3.k)) {
                }
                tubVar2 = O0;
                str4 = str2;
                arrayList7 = arrayList20;
                if (j12 == e) {
                }
                if (xa7Var3.o5()) {
                    hfcVar2.from_id = (cic) TLObject.deepCopy(xa7Var3.k.peer_id, new j57((byte) 26));
                    n = fj3.n(xa7Var3.k.from_id);
                    if (n > 0) {
                    }
                }
                HashMap<String, String> hashMap2 = new HashMap<>();
                tL_message.params = hashMap2;
                hashMap2.put("fwd_id", String.valueOf(xa7Var3.j1()));
                tL_message.params.put("fwd_peer", String.valueOf(xa7.E0(xa7Var3.k)));
                if (!xa7Var3.k.restriction_reason.isEmpty()) {
                }
                if (z7) {
                }
                messageMedia = xa7Var3.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaWidget) {
                }
                TLRPC.Message message92 = xa7Var3.k;
                tL_message.invert_media = message92.invert_media;
                if (messageMedia != null) {
                }
                j9 = message92.via_bot_id;
                if (j9 != 0) {
                }
                if (j6 != 0) {
                }
                if (z2) {
                }
                tL_message.message = xa7Var3.k.message;
                ylcVar = xa7Var3.k.rich_message;
                if (ylcVar != null) {
                }
                if (tL_message.message == null) {
                }
                tL_message.fwd_msg_id = xa7Var3.j1();
                TLRPC.Message message102 = xa7Var3.k;
                tL_message.attachPath = message102.attachPath;
                tL_message.entities = message102.entities;
                replyMarkup = message102.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                if (!tL_message.entities.isEmpty()) {
                }
                if (tL_message.attachPath == null) {
                }
                int i302 = getUserConfig().i();
                tL_message.id = i302;
                tL_message.local_id = i302;
                tL_message.out = true;
                j10 = xa7Var3.k.grouped_id;
                if (j10 != 0) {
                }
                if (C1.channel_id == 0) {
                }
                tubVar3 = tubVar2;
                M2 = pe2.M(tubVar3, getMessagesController().P0(-j12), true);
                if (M2 != e) {
                }
            }
            arrayList19 = arrayList3;
            xo6Var6 = xo6Var;
            arrayList20 = arrayList2;
            i22 = i4 + 1;
            arrayList13 = arrayList;
            xo6Var4 = xo6Var2;
            arrayList21 = arrayList5;
            C1 = cicVar;
            e = j7;
            z21 = z14;
            j6 = j8;
            O0 = tubVar;
            str2 = str3;
            arrayList18 = arrayList4;
            i20 = 0;
        }
        return i23;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Not initialized variable reg: 76, insn: 0x270d: MOVE (r3 I:??[OBJECT, ARRAY]) = (r76 I:??[OBJECT, ARRAY]), block:B:1521:0x270d */
    public final void q0(tfa r107) {
        /*
            Method dump skipped, instructions count: 11480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vfa.q0(tfa):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(xa7 xa7Var, ArrayList arrayList, id9 id9Var, boolean z, boolean z2, e eVar, hr1 hr1Var) {
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        if (xa7Var == null || eVar == null) {
            return;
        }
        b3e b3eVar = new b3e();
        b3eVar.reaction = new ArrayList<>();
        TLRPC.Message message = xa7Var.k;
        if (!message.isThreadMessage || message.fwd_from == null) {
            b3eVar.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
            b3eVar.msg_id = xa7Var.j1();
        } else {
            b3eVar.peer = getMessagesController().n1(xa7Var.d1());
            b3eVar.msg_id = xa7Var.k.fwd_from.saved_from_msg_id;
        }
        b3eVar.add_to_recent = z2;
        if (z2 && id9Var != null) {
            ArrayList arrayList2 = sy6.e0(this.currentAccount).I1;
            if (id9Var.f != null) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = id9Var.f;
                tL_reactionCustomEmoji = tL_reactionEmoji;
            } else {
                TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                tL_reactionCustomEmoji2.document_id = id9Var.g;
                tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
            }
            arrayList2.add(0, tL_reactionCustomEmoji);
        }
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                id9 id9Var2 = (id9) arrayList.get(i);
                if (id9Var2.g != 0) {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji3 = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji3.document_id = id9Var2.g;
                    b3eVar.reaction.add(tL_reactionCustomEmoji3);
                    b3eVar.flags |= 1;
                } else if (id9Var2.f != null) {
                    TLRPC.TL_reactionEmoji tL_reactionEmoji2 = new TLRPC.TL_reactionEmoji();
                    tL_reactionEmoji2.emoticon = id9Var2.f;
                    b3eVar.reaction.add(tL_reactionEmoji2);
                    b3eVar.flags |= 1;
                }
            }
        }
        if (z) {
            b3eVar.flags |= 2;
            b3eVar.big = true;
        }
        getConnectionsManager().sendRequest(b3eVar, new eh7(this, hr1Var, (byte) 22));
    }

    /* JADX WARN: Code restructure failed: missing block: B:236:0x0596, code lost:
    
        if (r10.u == false) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x06d1, code lost:
    
        if (r7 == 19) goto L310;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x06f5 A[Catch: Exception -> 0x0899, TryCatch #0 {Exception -> 0x0899, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c7, B:86:0x06cb, B:92:0x06d6, B:94:0x06f1, B:103:0x07c3, B:106:0x07df, B:112:0x07ec, B:114:0x0802, B:118:0x0809, B:124:0x0826, B:126:0x083c, B:132:0x084c, B:134:0x0862, B:138:0x086a, B:141:0x0880, B:143:0x06f5, B:145:0x06fb, B:146:0x0720, B:148:0x0733, B:149:0x073d, B:151:0x0741, B:153:0x0751, B:154:0x0759, B:156:0x0760, B:157:0x076b, B:159:0x076f, B:161:0x0781, B:162:0x07ac, B:163:0x078a, B:165:0x079e, B:167:0x07a4, B:169:0x07b3, B:170:0x0736, B:172:0x073a, B:173:0x0715, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f5, B:208:0x050b, B:210:0x0511, B:212:0x0519, B:215:0x051c, B:216:0x04d1, B:218:0x04ec, B:219:0x04f1, B:223:0x053e, B:225:0x0547, B:227:0x054f, B:229:0x0560, B:231:0x0575, B:232:0x0580, B:235:0x0592, B:238:0x059d, B:240:0x05ac, B:243:0x05db, B:245:0x05f3, B:247:0x0600, B:248:0x0604, B:250:0x060c, B:252:0x0624, B:254:0x061b, B:256:0x061f, B:257:0x05b7, B:259:0x05d2, B:260:0x05d7, B:265:0x0636, B:268:0x0673, B:271:0x0689, B:273:0x068d, B:275:0x069a, B:276:0x069e, B:277:0x0650, B:279:0x066b, B:280:0x0670, B:283:0x06ac, B:285:0x06b6, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03a9 A[Catch: Exception -> 0x0899, TryCatch #0 {Exception -> 0x0899, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c7, B:86:0x06cb, B:92:0x06d6, B:94:0x06f1, B:103:0x07c3, B:106:0x07df, B:112:0x07ec, B:114:0x0802, B:118:0x0809, B:124:0x0826, B:126:0x083c, B:132:0x084c, B:134:0x0862, B:138:0x086a, B:141:0x0880, B:143:0x06f5, B:145:0x06fb, B:146:0x0720, B:148:0x0733, B:149:0x073d, B:151:0x0741, B:153:0x0751, B:154:0x0759, B:156:0x0760, B:157:0x076b, B:159:0x076f, B:161:0x0781, B:162:0x07ac, B:163:0x078a, B:165:0x079e, B:167:0x07a4, B:169:0x07b3, B:170:0x0736, B:172:0x073a, B:173:0x0715, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f5, B:208:0x050b, B:210:0x0511, B:212:0x0519, B:215:0x051c, B:216:0x04d1, B:218:0x04ec, B:219:0x04f1, B:223:0x053e, B:225:0x0547, B:227:0x054f, B:229:0x0560, B:231:0x0575, B:232:0x0580, B:235:0x0592, B:238:0x059d, B:240:0x05ac, B:243:0x05db, B:245:0x05f3, B:247:0x0600, B:248:0x0604, B:250:0x060c, B:252:0x0624, B:254:0x061b, B:256:0x061f, B:257:0x05b7, B:259:0x05d2, B:260:0x05d7, B:265:0x0636, B:268:0x0673, B:271:0x0689, B:273:0x068d, B:275:0x069a, B:276:0x069e, B:277:0x0650, B:279:0x066b, B:280:0x0670, B:283:0x06ac, B:285:0x06b6, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03bb A[Catch: Exception -> 0x0899, TryCatch #0 {Exception -> 0x0899, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c7, B:86:0x06cb, B:92:0x06d6, B:94:0x06f1, B:103:0x07c3, B:106:0x07df, B:112:0x07ec, B:114:0x0802, B:118:0x0809, B:124:0x0826, B:126:0x083c, B:132:0x084c, B:134:0x0862, B:138:0x086a, B:141:0x0880, B:143:0x06f5, B:145:0x06fb, B:146:0x0720, B:148:0x0733, B:149:0x073d, B:151:0x0741, B:153:0x0751, B:154:0x0759, B:156:0x0760, B:157:0x076b, B:159:0x076f, B:161:0x0781, B:162:0x07ac, B:163:0x078a, B:165:0x079e, B:167:0x07a4, B:169:0x07b3, B:170:0x0736, B:172:0x073a, B:173:0x0715, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f5, B:208:0x050b, B:210:0x0511, B:212:0x0519, B:215:0x051c, B:216:0x04d1, B:218:0x04ec, B:219:0x04f1, B:223:0x053e, B:225:0x0547, B:227:0x054f, B:229:0x0560, B:231:0x0575, B:232:0x0580, B:235:0x0592, B:238:0x059d, B:240:0x05ac, B:243:0x05db, B:245:0x05f3, B:247:0x0600, B:248:0x0604, B:250:0x060c, B:252:0x0624, B:254:0x061b, B:256:0x061f, B:257:0x05b7, B:259:0x05d2, B:260:0x05d7, B:265:0x0636, B:268:0x0673, B:271:0x0689, B:273:0x068d, B:275:0x069a, B:276:0x069e, B:277:0x0650, B:279:0x066b, B:280:0x0670, B:283:0x06ac, B:285:0x06b6, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x06cb A[Catch: Exception -> 0x0899, TryCatch #0 {Exception -> 0x0899, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c7, B:86:0x06cb, B:92:0x06d6, B:94:0x06f1, B:103:0x07c3, B:106:0x07df, B:112:0x07ec, B:114:0x0802, B:118:0x0809, B:124:0x0826, B:126:0x083c, B:132:0x084c, B:134:0x0862, B:138:0x086a, B:141:0x0880, B:143:0x06f5, B:145:0x06fb, B:146:0x0720, B:148:0x0733, B:149:0x073d, B:151:0x0741, B:153:0x0751, B:154:0x0759, B:156:0x0760, B:157:0x076b, B:159:0x076f, B:161:0x0781, B:162:0x07ac, B:163:0x078a, B:165:0x079e, B:167:0x07a4, B:169:0x07b3, B:170:0x0736, B:172:0x073a, B:173:0x0715, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f5, B:208:0x050b, B:210:0x0511, B:212:0x0519, B:215:0x051c, B:216:0x04d1, B:218:0x04ec, B:219:0x04f1, B:223:0x053e, B:225:0x0547, B:227:0x054f, B:229:0x0560, B:231:0x0575, B:232:0x0580, B:235:0x0592, B:238:0x059d, B:240:0x05ac, B:243:0x05db, B:245:0x05f3, B:247:0x0600, B:248:0x0604, B:250:0x060c, B:252:0x0624, B:254:0x061b, B:256:0x061f, B:257:0x05b7, B:259:0x05d2, B:260:0x05d7, B:265:0x0636, B:268:0x0673, B:271:0x0689, B:273:0x068d, B:275:0x069a, B:276:0x069e, B:277:0x0650, B:279:0x066b, B:280:0x0670, B:283:0x06ac, B:285:0x06b6, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x06d6 A[Catch: Exception -> 0x0899, TryCatch #0 {Exception -> 0x0899, blocks: (B:7:0x0025, B:9:0x002f, B:11:0x0041, B:17:0x0054, B:20:0x005e, B:22:0x0062, B:24:0x0066, B:25:0x0092, B:28:0x0098, B:30:0x009e, B:31:0x00a5, B:32:0x02bc, B:34:0x02c0, B:35:0x02c4, B:40:0x02dc, B:44:0x02e6, B:46:0x02ea, B:49:0x02fe, B:50:0x0313, B:52:0x0317, B:54:0x031d, B:57:0x0371, B:59:0x03a9, B:60:0x03b2, B:62:0x03bb, B:64:0x03c3, B:66:0x03c7, B:67:0x03ce, B:70:0x03d6, B:72:0x0401, B:74:0x0409, B:81:0x042c, B:84:0x06c7, B:86:0x06cb, B:92:0x06d6, B:94:0x06f1, B:103:0x07c3, B:106:0x07df, B:112:0x07ec, B:114:0x0802, B:118:0x0809, B:124:0x0826, B:126:0x083c, B:132:0x084c, B:134:0x0862, B:138:0x086a, B:141:0x0880, B:143:0x06f5, B:145:0x06fb, B:146:0x0720, B:148:0x0733, B:149:0x073d, B:151:0x0741, B:153:0x0751, B:154:0x0759, B:156:0x0760, B:157:0x076b, B:159:0x076f, B:161:0x0781, B:162:0x07ac, B:163:0x078a, B:165:0x079e, B:167:0x07a4, B:169:0x07b3, B:170:0x0736, B:172:0x073a, B:173:0x0715, B:176:0x0432, B:178:0x0436, B:180:0x043a, B:183:0x044c, B:185:0x0450, B:188:0x0440, B:190:0x0444, B:193:0x047d, B:195:0x0486, B:197:0x048e, B:200:0x04a1, B:202:0x04b8, B:203:0x04c6, B:206:0x04f5, B:208:0x050b, B:210:0x0511, B:212:0x0519, B:215:0x051c, B:216:0x04d1, B:218:0x04ec, B:219:0x04f1, B:223:0x053e, B:225:0x0547, B:227:0x054f, B:229:0x0560, B:231:0x0575, B:232:0x0580, B:235:0x0592, B:238:0x059d, B:240:0x05ac, B:243:0x05db, B:245:0x05f3, B:247:0x0600, B:248:0x0604, B:250:0x060c, B:252:0x0624, B:254:0x061b, B:256:0x061f, B:257:0x05b7, B:259:0x05d2, B:260:0x05d7, B:265:0x0636, B:268:0x0673, B:271:0x0689, B:273:0x068d, B:275:0x069a, B:276:0x069e, B:277:0x0650, B:279:0x066b, B:280:0x0670, B:283:0x06ac, B:285:0x06b6, B:297:0x0307, B:299:0x030d, B:301:0x0327, B:302:0x0368, B:303:0x0334, B:305:0x034b, B:307:0x0351, B:308:0x035a, B:310:0x0362, B:314:0x02d3, B:316:0x02d9, B:318:0x006e, B:320:0x0072, B:324:0x0081, B:326:0x0084, B:331:0x00b7, B:333:0x00cb, B:334:0x00d0, B:337:0x00fc, B:339:0x0122, B:341:0x0135, B:343:0x013b, B:345:0x0141, B:348:0x02ab, B:349:0x0147, B:351:0x017d, B:356:0x019e, B:357:0x01a5, B:359:0x01ae, B:361:0x01c0, B:363:0x01e4, B:369:0x01f7, B:371:0x020a, B:373:0x0210, B:375:0x0216, B:377:0x0219, B:379:0x023d, B:384:0x025c, B:385:0x0263, B:387:0x0269, B:389:0x027b, B:391:0x029f), top: B:6:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x07b8  */
    /* JADX WARN: Type inference failed for: r7v13, types: [cxd, org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [org.telegram.tgnet.TLMethod, ovd] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(xa7 xa7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, TLRPC.TL_photo tL_photo, daf dafVar, TLRPC.TL_document tL_document, String str, TLRPC.PhotoSize photoSize, HashMap hashMap, boolean z, boolean z2, Object obj) {
        Object obj2;
        boolean z3;
        char c;
        Object obj3;
        HashMap hashMap2;
        daf dafVar2;
        char c2;
        TLRPC.TL_document tL_document2;
        String str2;
        daf dafVar3;
        String str3;
        char c3;
        char c4;
        long j;
        HashMap hashMap3;
        TLRPC.InputMedia inputMedia;
        boolean z4;
        TLRPC.InputMedia inputMedia2;
        hfa hfaVar;
        TLRPC.InputMedia inputMedia3;
        boolean z5;
        daf dafVar4;
        TLRPC.InputMedia inputMedia4;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.InputMedia inputMedia5;
        String str4;
        TLRPC.InputMedia inputMedia6;
        String str5;
        boolean z9;
        cxd cxdVar;
        TLMethod tLMethod;
        TLRPC.InputMedia inputMedia7;
        boolean z10;
        TLRPC.TL_forumTopic tL_forumTopic;
        char c5;
        TLRPC.EncryptedChat c1;
        TLRPC.TL_photo tL_photo2 = tL_photo;
        TLRPC.TL_document tL_document3 = tL_document;
        String str6 = str;
        if (xa7Var == null) {
            return;
        }
        HashMap hashMap4 = hashMap == null ? new HashMap() : hashMap;
        TLRPC.Message message = xa7Var.k;
        xa7Var.q1 = false;
        try {
            long D0 = xa7Var.D0();
            boolean z11 = !fj3.B(D0) || ((c1 = getMessagesController().c1(Integer.valueOf(fj3.h(D0)))) != null && nm.Z0(c1.layer) >= 101);
            if (z) {
                TLRPC.MessageMedia messageMedia = xa7Var.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) || messageMedia == null || (messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    dafVar2 = dafVar;
                    c5 = 1;
                } else if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    tL_photo2 = (TLRPC.TL_photo) messageMedia.photo;
                    dafVar2 = dafVar;
                    c5 = 2;
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    tL_document3 = (TLRPC.TL_document) messageMedia.document;
                    c5 = (xa7.X4(tL_document3) || dafVar != null) ? (char) 3 : (char) 7;
                    dafVar2 = xa7Var.r0;
                } else {
                    dafVar2 = dafVar;
                    c5 = messageMedia instanceof TLRPC.TL_messageMediaToDo ? '\n' : (char) 65535;
                }
                hashMap2 = message.params;
                obj3 = (obj == null && hashMap2 != null && hashMap2.containsKey("parentObject")) ? hashMap2.get("parentObject") : obj;
                xa7Var.y1 = message.message;
                xa7Var.z1 = message.entities;
                obj2 = "originalPath";
                z3 = z11;
                c = c5;
                str6 = message.attachPath;
            } else {
                TLRPC.MessageMedia messageMedia2 = message.media;
                xa7Var.D1 = messageMedia2;
                xa7Var.C1 = message.message;
                xa7Var.F1 = message.entities;
                xa7Var.G1 = message.attachPath;
                if (messageMedia2 == null) {
                    new TLRPC.TL_messageMediaEmpty();
                }
                SerializedData serializedData = new SerializedData(true);
                A0(message, serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.length());
                A0(message, serializedData2);
                hashMap4.put("prevMedia", Base64.encodeToString(serializedData2.toByteArray(), 0));
                serializedData2.cleanup();
                if (tL_inputPollAnswer != null) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) message.media;
                    TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                    obj2 = "originalPath";
                    tL_pollAnswer.text = tL_inputPollAnswer.text;
                    tL_pollAnswer.option = tL_inputPollAnswer.option;
                    int size = tL_messageMediaPoll.poll.answers.size();
                    tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                    xa7Var.E1 = tL_document3;
                    if (tL_photo2 != null) {
                        TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
                        tL_pollAnswer.media = tL_messageMediaPhoto;
                        tL_messageMediaPhoto.flags |= 3;
                        tL_messageMediaPhoto.photo = tL_photo2;
                        tL_messageMediaPhoto.spoiler = z2;
                        if (str6 == null || str6.length() <= 0 || !str6.startsWith("http")) {
                            ArrayList<TLRPC.PhotoSize> arrayList = tL_photo2.sizes;
                            TLRPC.FileLocation fileLocation = arrayList.get(arrayList.size() - 1).location;
                            og4.I(this.currentAccount);
                            message.attachPath = og4.N(fileLocation, true).toString();
                            og4.I(this.currentAccount);
                            up8.j(message, og4.N(fileLocation, true).toString(), size);
                        } else {
                            message.attachPath = str6;
                            up8.j(message, str6, size);
                        }
                        z3 = z11;
                        c2 = 2;
                    } else if (tL_document3 != null) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                        tL_pollAnswer.media = tL_messageMediaDocument;
                        z3 = z11;
                        tL_messageMediaDocument.flags |= 3;
                        tL_messageMediaDocument.document = tL_document3;
                        tL_messageMediaDocument.spoiler = z2;
                        c2 = (xa7.X4(tL_document3) || dafVar != null) ? (char) 3 : (char) 7;
                        if (dafVar != null) {
                            hashMap4.put("ve", dafVar.a());
                        }
                        message.attachPath = str6;
                        up8.j(message, str6, size);
                        if (photoSize instanceof ut5) {
                            TLRPC.MessageMedia messageMedia3 = tL_pollAnswer.media;
                            messageMedia3.flags |= 512;
                            messageMedia3.video_cover = ((ut5) photoSize).a;
                        } else if (photoSize != null) {
                            TLRPC.TL_photo tL_photo3 = new TLRPC.TL_photo();
                            tL_photo3.date = getConnectionsManager().getCurrentTime();
                            tL_photo3.sizes.add(photoSize);
                            tL_photo3.file_reference = new byte[0];
                            TLRPC.MessageMedia messageMedia4 = tL_pollAnswer.media;
                            messageMedia4.video_cover = tL_photo3;
                            messageMedia4.flags |= 512;
                        }
                    } else {
                        z3 = z11;
                        c2 = tL_inputPollAnswer.input_media != null ? (char) 11 : (char) 1;
                    }
                    c = c2;
                } else {
                    obj2 = "originalPath";
                    z3 = z11;
                    if (tL_photo2 != null) {
                        TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto2 = new TLRPC.TL_messageMediaPhoto();
                        message.media = tL_messageMediaPhoto2;
                        tL_messageMediaPhoto2.flags |= 3;
                        tL_messageMediaPhoto2.photo = tL_photo2;
                        tL_messageMediaPhoto2.spoiler = z2;
                        if (str6 == null || str6.length() <= 0 || !str6.startsWith("http")) {
                            ArrayList<TLRPC.PhotoSize> arrayList2 = tL_photo2.sizes;
                            TLRPC.FileLocation fileLocation2 = arrayList2.get(arrayList2.size() - 1).location;
                            og4.I(this.currentAccount);
                            message.attachPath = og4.N(fileLocation2, true).toString();
                        } else {
                            message.attachPath = str6;
                        }
                        c = 2;
                    } else if (tL_document3 != null) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument2 = new TLRPC.TL_messageMediaDocument();
                        message.media = tL_messageMediaDocument2;
                        tL_messageMediaDocument2.flags |= 3;
                        tL_messageMediaDocument2.document = tL_document3;
                        tL_messageMediaDocument2.spoiler = z2;
                        c = (xa7.X4(tL_document3) || dafVar != null) ? (char) 3 : (char) 7;
                        if (dafVar != null) {
                            hashMap4.put("ve", dafVar.a());
                        }
                        message.attachPath = str6;
                        if (photoSize instanceof ut5) {
                            TLRPC.MessageMedia messageMedia5 = message.media;
                            messageMedia5.flags |= 512;
                            messageMedia5.video_cover = ((ut5) photoSize).a;
                        } else if (photoSize != null) {
                            TLRPC.TL_photo tL_photo4 = new TLRPC.TL_photo();
                            tL_photo4.date = getConnectionsManager().getCurrentTime();
                            tL_photo4.sizes.add(photoSize);
                            tL_photo4.file_reference = new byte[0];
                            TLRPC.MessageMedia messageMedia6 = message.media;
                            messageMedia6.video_cover = tL_photo4;
                            messageMedia6.flags |= 512;
                        }
                    } else {
                        c = xa7Var.k.media instanceof TLRPC.TL_messageMediaToDo ? '\n' : (char) 1;
                    }
                }
                message.params = hashMap4;
                message.send_state = 3;
                message.errorNewPriceStars = 0L;
                message.errorAllowedPriceStars = 0L;
                obj3 = obj;
                hashMap2 = hashMap4;
                dafVar2 = dafVar;
            }
            String str7 = message.attachPath;
            if (str7 == null) {
                str7 = "";
                message.attachPath = "";
            }
            message.local_id = 0;
            int i = xa7Var.D;
            daf dafVar5 = dafVar2;
            if ((i == 3 || dafVar5 != null || i == 2) && !TextUtils.isEmpty(str7)) {
                xa7Var.y0 = true;
            }
            daf dafVar6 = xa7Var.r0;
            if (dafVar6 == null || dafVar5 != null) {
                dafVar6 = dafVar5;
            }
            if (z) {
                tL_document2 = tL_document3;
                str2 = str6;
                dafVar3 = dafVar6;
            } else {
                CharSequence charSequence = xa7Var.y1;
                if (charSequence != null) {
                    String str8 = message.message;
                    String charSequence2 = charSequence.toString();
                    message.message = charSequence2;
                    xa7Var.z = null;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = xa7Var.z1;
                    dafVar3 = dafVar6;
                    if (c == 1) {
                        if (arrayList3 != null) {
                            message.entities = arrayList3;
                            message.flags |= 128;
                        } else if (!TextUtils.equals(str8, charSequence2)) {
                            message.flags &= -129;
                        }
                        TLRPC.Message message2 = xa7Var.k;
                        if (message2 != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                            xa7Var.l0();
                        }
                        tL_document2 = tL_document3;
                    } else {
                        if (arrayList3 != null) {
                            message.entities = arrayList3;
                            message.flags |= 128;
                            tL_document2 = tL_document3;
                            z10 = z3;
                        } else {
                            tL_document2 = tL_document3;
                            z10 = z3;
                            ArrayList<TLRPC.MessageEntity> Z = getMediaDataController().Z(new CharSequence[]{xa7Var.y1}, z10, true);
                            if (Z != null && !Z.isEmpty()) {
                                message.entities = Z;
                                message.flags |= 128;
                            } else if (!TextUtils.equals(str8, message.message)) {
                                message.flags &= -129;
                            }
                        }
                        xa7Var.l0();
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(message);
                        getMessagesStorage().n1(0, xa7Var.r1 ? 1 : 0, 0L, arrayList4, false);
                        tte tteVar = getMessagesController().m4;
                        z3 = z10;
                        str2 = str6;
                        tL_forumTopic = (TLRPC.TL_forumTopic) tteVar.e.f(tte.q(message.id, -message.dialog_id));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = message;
                            tteVar.z(-message.dialog_id, true);
                        }
                        xa7Var.D = -1;
                        xa7Var.a6();
                        if (c == 1) {
                            TLRPC.MessageMedia messageMedia7 = xa7Var.k.media;
                            if ((messageMedia7 instanceof TLRPC.TL_messageMediaPhoto) || (messageMedia7 instanceof TLRPC.TL_messageMediaDocument)) {
                                xa7Var.l0();
                            } else {
                                xa7Var.S1 = false;
                                xa7Var.J();
                            }
                        }
                        xa7Var.Q(tL_inputPollAnswer == null);
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(xa7Var);
                        getNotificationCenter().k(yv7.o0, Long.valueOf(D0), arrayList5);
                    }
                } else {
                    tL_document2 = tL_document3;
                    dafVar3 = dafVar6;
                }
                z10 = z3;
                ArrayList arrayList42 = new ArrayList();
                arrayList42.add(message);
                getMessagesStorage().n1(0, xa7Var.r1 ? 1 : 0, 0L, arrayList42, false);
                tte tteVar2 = getMessagesController().m4;
                z3 = z10;
                str2 = str6;
                tL_forumTopic = (TLRPC.TL_forumTopic) tteVar2.e.f(tte.q(message.id, -message.dialog_id));
                if (tL_forumTopic != null) {
                }
                xa7Var.D = -1;
                xa7Var.a6();
                if (c == 1) {
                }
                xa7Var.Q(tL_inputPollAnswer == null);
                ArrayList arrayList52 = new ArrayList();
                arrayList52.add(xa7Var);
                getNotificationCenter().k(yv7.o0, Long.valueOf(D0), arrayList52);
            }
            if (hashMap2 != null) {
                Object obj4 = obj2;
                if (hashMap2.containsKey(obj4)) {
                    str3 = (String) hashMap2.get(obj4);
                    char c6 = '\b';
                    if ((c >= 1 || c > 3) && ((c < 5 || c > '\b') && c != '\n')) {
                        c3 = 11;
                        if (c == 11) {
                            return;
                        }
                    } else {
                        c3 = 11;
                    }
                    if (c != c3) {
                        if (c != 1) {
                            if (c == 2) {
                                TLRPC.InputMedia tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                                tL_inputMediaUploadedPhoto.spoiler = z2;
                                if (hashMap2 == null || (str5 = (String) hashMap2.get("masks")) == null) {
                                    c4 = '\b';
                                } else {
                                    SerializedData serializedData3 = new SerializedData(Utilities.w(str5));
                                    boolean z12 = false;
                                    int readInt32 = serializedData3.readInt32(false);
                                    int i2 = 0;
                                    while (true) {
                                        c4 = c6;
                                        if (i2 >= readInt32) {
                                            break;
                                        }
                                        tL_inputMediaUploadedPhoto.stickers.add(h3c.a(serializedData3, serializedData3.readInt32(z12), z12));
                                        i2++;
                                        readInt32 = readInt32;
                                        c6 = c4;
                                        z12 = false;
                                    }
                                    tL_inputMediaUploadedPhoto.flags |= 1;
                                    serializedData3.cleanup();
                                }
                                if (tL_photo2.access_hash == 0) {
                                    inputMedia6 = tL_inputMediaUploadedPhoto;
                                    z5 = true;
                                } else {
                                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                    f6c f6cVar = new f6c((byte) 0);
                                    tL_inputMediaPhoto.id = f6cVar;
                                    f6cVar.id = tL_photo2.id;
                                    f6cVar.access_hash = tL_photo2.access_hash;
                                    byte[] bArr = tL_photo2.file_reference;
                                    f6cVar.file_reference = bArr;
                                    if (bArr == null) {
                                        f6cVar.file_reference = new byte[0];
                                    }
                                    tL_inputMediaPhoto.spoiler = z2;
                                    inputMedia6 = tL_inputMediaPhoto;
                                    z5 = false;
                                }
                                j = D0;
                                hfa hfaVar2 = new hfa(this, j);
                                hfaVar2.e = (byte) 0;
                                hfaVar2.m = xa7Var;
                                hfaVar2.f = str3;
                                hfaVar2.K = obj3;
                                hfaVar2.t = tL_inputMediaUploadedPhoto;
                                hfaVar2.p = z5;
                                if (str2 != null && str2.length() > 0) {
                                    String str9 = str2;
                                    if (str9.startsWith("http")) {
                                        hfaVar2.l = str9;
                                        inputMedia3 = inputMedia6;
                                        hfaVar = hfaVar2;
                                        hashMap3 = hashMap2;
                                    }
                                }
                                hfaVar2.g = tL_photo2.sizes.get(r10.size() - 1);
                                hfaVar2.h = tL_photo2;
                                inputMedia3 = inputMedia6;
                                hfaVar = hfaVar2;
                                hashMap3 = hashMap2;
                            } else {
                                c4 = '\b';
                                j = D0;
                                if (c == 3) {
                                    TLRPC.InputMedia tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                                    tL_inputMediaUploadedDocument.spoiler = z2;
                                    if (hashMap2 != null && (str4 = (String) hashMap2.get("masks")) != null) {
                                        SerializedData serializedData4 = new SerializedData(Utilities.w(str4));
                                        boolean z13 = false;
                                        int readInt322 = serializedData4.readInt32(false);
                                        int i3 = 0;
                                        while (i3 < readInt322) {
                                            tL_inputMediaUploadedDocument.stickers.add(h3c.a(serializedData4, serializedData4.readInt32(z13), z13));
                                            i3++;
                                            readInt322 = readInt322;
                                            z13 = false;
                                        }
                                        tL_inputMediaUploadedDocument.flags |= 1;
                                        serializedData4.cleanup();
                                    }
                                    TLRPC.TL_document tL_document4 = tL_document2;
                                    tL_inputMediaUploadedDocument.mime_type = tL_document4.mime_type;
                                    tL_inputMediaUploadedDocument.attributes = tL_document4.attributes;
                                    if (xa7Var.D3()) {
                                        dafVar4 = dafVar3;
                                    } else {
                                        if (dafVar3 != null) {
                                            dafVar4 = dafVar3;
                                        } else {
                                            dafVar4 = dafVar3;
                                        }
                                        tL_inputMediaUploadedDocument.nosound_video = true;
                                        boolean z14 = y21.a;
                                        tg4.b("nosound_video = true");
                                    }
                                    hashMap3 = hashMap2;
                                    if (tL_document4.access_hash == 0) {
                                        inputMedia4 = tL_inputMediaUploadedDocument;
                                        z6 = true;
                                    } else {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                                        i3c i3cVar = new i3c((byte) 0);
                                        tL_inputMediaDocument.id = i3cVar;
                                        i3cVar.id = tL_document4.id;
                                        i3cVar.access_hash = tL_document4.access_hash;
                                        byte[] bArr2 = tL_document4.file_reference;
                                        i3cVar.file_reference = bArr2;
                                        if (bArr2 == null) {
                                            i3cVar.file_reference = new byte[0];
                                        }
                                        tL_inputMediaDocument.spoiler = z2;
                                        inputMedia4 = tL_inputMediaDocument;
                                        z6 = false;
                                    }
                                    hfaVar = new hfa(this, j);
                                    hfaVar.e = (byte) 1;
                                    hfaVar.m = xa7Var;
                                    hfaVar.f = str3;
                                    hfaVar.K = obj3;
                                    hfaVar.t = tL_inputMediaUploadedDocument;
                                    if (!tL_document4.thumbs.isEmpty()) {
                                        TLRPC.PhotoSize photoSize2 = tL_document4.thumbs.get(0);
                                        if (!(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                                            hfaVar.g = photoSize2;
                                            hfaVar.h = tL_document4;
                                        }
                                    }
                                    hfaVar.o = dafVar4;
                                    if (photoSize instanceof ut5) {
                                        tL_inputMediaUploadedDocument.video_cover = ((ut5) photoSize).b;
                                        tL_inputMediaUploadedDocument.flags |= 64;
                                    } else if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                                        hfaVar.i = photoSize;
                                        z7 = true;
                                        hfaVar.p = z6;
                                        hfaVar.q = z7;
                                        z5 = z6;
                                        z8 = z7;
                                        inputMedia5 = inputMedia4;
                                        z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                                        TLRPC.InputMedia inputMedia8 = inputMedia5;
                                        if (z9) {
                                            int i4 = xa7Var.D;
                                            if (i4 != 0) {
                                                inputMedia8 = inputMedia5;
                                            }
                                            inputMedia8 = null;
                                        }
                                        if (tL_inputPollAnswer == null) {
                                            tLMethod = new ovd();
                                            tL_inputPollAnswer.input_media = inputMedia8;
                                            tLMethod.answer = tL_inputPollAnswer;
                                            tLMethod.msg_id = xa7Var.j1();
                                            tLMethod.peer = getMessagesController().n1(j);
                                            if (hfaVar != null) {
                                                hfaVar.c = tLMethod;
                                            }
                                        } else {
                                            if (xa7Var.o3()) {
                                                TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
                                                tL_editMessage.id = xa7.T(xa7Var.j1());
                                                tL_editMessage.receiver_id = new d9c();
                                                tL_editMessage.welcome = true;
                                                cxdVar = tL_editMessage;
                                            } else {
                                                cxd cxdVar2 = new cxd();
                                                cxdVar2.id = xa7Var.j1();
                                                cxdVar = cxdVar2;
                                            }
                                            tLMethod = cxdVar;
                                            tLMethod.peer = getMessagesController().n1(j);
                                            TLRPC.Message message3 = xa7Var.k;
                                            tLMethod.invert_media = message3.invert_media;
                                            if (inputMedia8 != null) {
                                                tLMethod.media = inputMedia8;
                                            } else if (!xa7Var.A1) {
                                                tLMethod.no_webpage = true;
                                            }
                                            if (xa7Var.r1) {
                                                tLMethod.schedule_date = message3.date;
                                                int i5 = tLMethod.flags;
                                                tLMethod.flags = 32768 | i5;
                                                int i6 = message3.schedule_repeat_period;
                                                if (i6 != 0) {
                                                    tLMethod.schedule_repeat_period = i6;
                                                    tLMethod.flags = i5 | 294912;
                                                }
                                            }
                                            if ((message3.flags & TLObject.FLAG_30) != 0) {
                                                tLMethod.quick_reply_shortcut_id = message3.quick_reply_shortcut_id;
                                                tLMethod.flags |= 131072;
                                            }
                                            CharSequence charSequence3 = xa7Var.y1;
                                            if (charSequence3 != null) {
                                                tLMethod.message = charSequence3.toString();
                                                tLMethod.no_webpage = !xa7Var.A1;
                                                ArrayList<TLRPC.MessageEntity> arrayList6 = xa7Var.z1;
                                                if (arrayList6 != null) {
                                                    tLMethod.entities = arrayList6;
                                                    tLMethod.flags |= 8;
                                                } else {
                                                    ArrayList<TLRPC.MessageEntity> Z2 = getMediaDataController().Z(new CharSequence[]{xa7Var.y1}, z3, true);
                                                    if (Z2 != null && !Z2.isEmpty()) {
                                                        tLMethod.entities = Z2;
                                                        tLMethod.flags |= 8;
                                                    }
                                                }
                                                xa7Var.y1 = null;
                                                xa7Var.z1 = null;
                                            }
                                            if (hfaVar != null) {
                                                hfaVar.c = tLMethod;
                                            }
                                        }
                                        if (c != 1 || c == 11) {
                                            M(tLMethod, xa7Var, null, hfaVar, obj3, hashMap3, xa7Var.r1);
                                            return;
                                        }
                                        if (c == 2) {
                                            if (z5 || z8) {
                                                K(hfaVar);
                                                return;
                                            } else {
                                                N(tLMethod, xa7Var, str3, null, true, hfaVar, obj3, hashMap3, xa7Var.r1);
                                                return;
                                            }
                                        }
                                        HashMap hashMap5 = hashMap3;
                                        if (c == 3) {
                                            if (z5 || z8) {
                                                K(hfaVar);
                                                return;
                                            } else {
                                                M(tLMethod, xa7Var, str3, hfaVar, obj3, hashMap5, xa7Var.r1);
                                                return;
                                            }
                                        }
                                        if (c == 6) {
                                            M(tLMethod, xa7Var, str3, hfaVar, obj3, hashMap5, xa7Var.r1);
                                            return;
                                        }
                                        if (c == 7) {
                                            if (z5 || z8) {
                                                K(hfaVar);
                                                return;
                                            } else {
                                                M(tLMethod, xa7Var, str3, hfaVar, obj3, hashMap5, xa7Var.r1);
                                                return;
                                            }
                                        }
                                        if (c != c4) {
                                            if (c == '\n') {
                                                M(tLMethod, xa7Var, str3, hfaVar, obj3, hashMap5, xa7Var.r1);
                                                return;
                                            }
                                            return;
                                        } else if (z5 || z8) {
                                            K(hfaVar);
                                            return;
                                        } else {
                                            M(tLMethod, xa7Var, str3, hfaVar, obj3, hashMap5, xa7Var.r1);
                                            return;
                                        }
                                    }
                                    z7 = false;
                                    hfaVar.p = z6;
                                    hfaVar.q = z7;
                                    z5 = z6;
                                    z8 = z7;
                                    inputMedia5 = inputMedia4;
                                    z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                                    TLRPC.InputMedia inputMedia82 = inputMedia5;
                                    if (z9) {
                                    }
                                    if (tL_inputPollAnswer == null) {
                                    }
                                    if (c != 1) {
                                    }
                                    M(tLMethod, xa7Var, null, hfaVar, obj3, hashMap3, xa7Var.r1);
                                    return;
                                }
                                daf dafVar7 = dafVar3;
                                TLRPC.TL_document tL_document5 = tL_document2;
                                hashMap3 = hashMap2;
                                if (c == 7) {
                                    TLRPC.InputMedia tL_inputMediaUploadedDocument2 = new TLRPC.TL_inputMediaUploadedDocument();
                                    tL_inputMediaUploadedDocument2.mime_type = tL_document5.mime_type;
                                    tL_inputMediaUploadedDocument2.attributes = tL_document5.attributes;
                                    tL_inputMediaUploadedDocument2.spoiler = z2;
                                    if (tL_document5.access_hash == 0) {
                                        inputMedia2 = tL_inputMediaUploadedDocument2;
                                        z4 = true;
                                    } else {
                                        TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = new TLRPC.TL_inputMediaDocument();
                                        i3c i3cVar2 = new i3c((byte) 0);
                                        tL_inputMediaDocument2.id = i3cVar2;
                                        i3cVar2.id = tL_document5.id;
                                        i3cVar2.access_hash = tL_document5.access_hash;
                                        byte[] bArr3 = tL_document5.file_reference;
                                        i3cVar2.file_reference = bArr3;
                                        if (bArr3 == null) {
                                            i3cVar2.file_reference = new byte[0];
                                        }
                                        tL_inputMediaDocument2.spoiler = z2;
                                        z4 = false;
                                        inputMedia2 = tL_inputMediaDocument2;
                                    }
                                    hfaVar = new hfa(this, j);
                                    hfaVar.f = str3;
                                    hfaVar.e = (byte) 2;
                                    hfaVar.m = xa7Var;
                                    if (!tL_document5.thumbs.isEmpty() && (dafVar7 == null || !dafVar7.O)) {
                                        TLRPC.PhotoSize photoSize3 = tL_document5.thumbs.get(0);
                                        if (!(photoSize3 instanceof TLRPC.TL_photoStrippedSize)) {
                                            hfaVar.g = photoSize3;
                                            hfaVar.h = tL_document5;
                                        }
                                    }
                                    hfaVar.K = obj3;
                                    hfaVar.t = tL_inputMediaUploadedDocument2;
                                    hfaVar.p = z4;
                                    inputMedia3 = inputMedia2;
                                    z5 = z4;
                                } else if (c == '\n') {
                                    TLRPC.MessageMedia s1 = xa7.s1(xa7Var.k);
                                    if (s1 instanceof TLRPC.TL_messageMediaToDo) {
                                        TLRPC.TL_inputMediaTodo tL_inputMediaTodo = new TLRPC.TL_inputMediaTodo();
                                        tL_inputMediaTodo.todo = ((TLRPC.TL_messageMediaToDo) s1).todo;
                                        inputMedia = tL_inputMediaTodo;
                                        z5 = false;
                                        z8 = false;
                                        hfaVar = null;
                                        inputMedia5 = inputMedia;
                                        z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                                        TLRPC.InputMedia inputMedia822 = inputMedia5;
                                        if (z9) {
                                        }
                                        if (tL_inputPollAnswer == null) {
                                        }
                                        if (c != 1) {
                                        }
                                        M(tLMethod, xa7Var, null, hfaVar, obj3, hashMap3, xa7Var.r1);
                                        return;
                                    }
                                }
                            }
                            z8 = false;
                            inputMedia5 = inputMedia3;
                            z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                            TLRPC.InputMedia inputMedia8222 = inputMedia5;
                            if (z9) {
                            }
                            if (tL_inputPollAnswer == null) {
                            }
                            if (c != 1) {
                            }
                            M(tLMethod, xa7Var, null, hfaVar, obj3, hashMap3, xa7Var.r1);
                            return;
                        }
                        TLRPC.MessageMedia messageMedia8 = message.media;
                        if ((messageMedia8 == null || (messageMedia8 instanceof TLRPC.TL_messageMediaEmpty) || (messageMedia8.webpage instanceof l2d)) && !xa7Var.A1) {
                            inputMedia7 = new TLRPC.TL_inputMediaEmpty();
                        } else if (messageMedia8 == null || messageMedia8.webpage == null) {
                            c4 = '\b';
                            hashMap3 = hashMap2;
                            j = D0;
                        } else {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            TLRPC.MessageMedia messageMedia9 = message.media;
                            tL_inputMediaWebPage.url = messageMedia9.webpage.url;
                            tL_inputMediaWebPage.force_small_media = messageMedia9.force_small_media;
                            tL_inputMediaWebPage.force_large_media = messageMedia9.force_large_media;
                            inputMedia7 = tL_inputMediaWebPage;
                        }
                        inputMedia = null;
                        z5 = false;
                        z8 = false;
                        hfaVar = null;
                        inputMedia5 = inputMedia;
                        z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                        TLRPC.InputMedia inputMedia82222 = inputMedia5;
                        if (z9) {
                        }
                        if (tL_inputPollAnswer == null) {
                        }
                        if (c != 1) {
                        }
                        M(tLMethod, xa7Var, null, hfaVar, obj3, hashMap3, xa7Var.r1);
                        return;
                    }
                    inputMedia7 = tL_inputPollAnswer.input_media;
                    c4 = '\b';
                    hashMap3 = hashMap2;
                    j = D0;
                    inputMedia = inputMedia7;
                    z5 = false;
                    z8 = false;
                    hfaVar = null;
                    inputMedia5 = inputMedia;
                    z9 = inputMedia5 instanceof TLRPC.TL_inputMediaEmpty;
                    TLRPC.InputMedia inputMedia822222 = inputMedia5;
                    if (z9) {
                    }
                    if (tL_inputPollAnswer == null) {
                    }
                    if (c != 1) {
                    }
                    M(tLMethod, xa7Var, null, hfaVar, obj3, hashMap3, xa7Var.r1);
                    return;
                }
            }
            str3 = null;
            char c62 = '\b';
            if (c >= 1) {
            }
            c3 = 11;
            if (c == 11) {
            }
        } catch (Exception e) {
            tg4.f(e);
            k0(xa7Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(hfa hfaVar, boolean z) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2 = hfaVar.x;
        long j = hfaVar.a;
        if (arrayList2.isEmpty()) {
            hfaVar.c();
            return;
        }
        String str = "group_" + hfaVar.F;
        int i2 = 1;
        if (hfaVar.G != ((xa7) h50.g(1, hfaVar.x)).j1()) {
            if (!z) {
                boolean z2 = y21.a;
                tg4.b("final message not added");
                return;
            } else {
                boolean z3 = y21.a;
                tg4.b("final message not added, add");
                d0(str, hfaVar);
                return;
            }
        }
        if (z) {
            this.a.remove(str);
            xa7 xa7Var = hfaVar.m;
            if (xa7Var != null && xa7.q5(xa7Var.k)) {
                i2 = 9;
            } else if (!hfaVar.H) {
                xa7 xa7Var2 = hfaVar.m;
                if ((xa7Var2 == null || !xa7.n4(xa7Var2.k)) && ((arrayList = hfaVar.x) == null || arrayList.isEmpty() || !xa7.n4(((xa7) hfaVar.x.get(0)).k))) {
                    i = 0;
                    if (!hfaVar.I || hfaVar.J) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((xa7) hfaVar.x.get(0));
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((TLRPC.Message) hfaVar.z.get(0));
                        getMessagesStorage().o1(arrayList4, false, true, false, 0, false, i, 0L);
                        getMessagesController().G5(i, j, arrayList3);
                    } else {
                        getMessagesStorage().o1(hfaVar.z, false, true, false, 0, false, i, 0L);
                        getMessagesController().G5(i, j, hfaVar.x);
                    }
                    if (!hfaVar.H) {
                        getNotificationCenter().k(yv7.r, new Object[0]);
                    }
                    boolean z4 = y21.a;
                    tg4.b("add message");
                } else {
                    i2 = 5;
                }
            }
            i = i2;
            if (hfaVar.I) {
            }
            ArrayList arrayList32 = new ArrayList();
            arrayList32.add((xa7) hfaVar.x.get(0));
            ArrayList arrayList42 = new ArrayList();
            arrayList42.add((TLRPC.Message) hfaVar.z.get(0));
            getMessagesStorage().o1(arrayList42, false, true, false, 0, false, i, 0L);
            getMessagesController().G5(i, j, arrayList32);
            if (!hfaVar.H) {
            }
            boolean z42 = y21.a;
            tg4.b("add message");
        }
        TLMethod tLMethod = hfaVar.c;
        if (tLMethod instanceof y2e) {
            y2e y2eVar = (y2e) tLMethod;
            while (r4 < y2eVar.multi_media.size()) {
                TLRPC.InputMedia inputMedia = y2eVar.multi_media.get(r4).media;
                if ((inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto) || (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                    boolean z5 = y21.a;
                    tg4.b("multi media not ready");
                    return;
                }
                if ((inputMedia instanceof TLRPC.TL_inputMediaDocument) && r4 < hfaVar.x.size()) {
                    xa7 xa7Var3 = (xa7) hfaVar.x.get(r4);
                    String str2 = xa7Var3.k.attachPath;
                    if (str2 == null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(og4.B(4));
                        sb.append("/");
                        str2 = ss6.r(sb, xa7Var3.I0().id, ".mp4");
                    }
                    if (hfaVar.E.containsKey(str2.concat("_ct")) && inputMedia.video_cover == null) {
                        boolean z6 = y21.a;
                        tg4.b("cover media not ready");
                        return;
                    }
                }
                r4++;
            }
            hfa x = x(hfaVar.G, j);
            if (x != null) {
                x.a(hfaVar.c, hfaVar.x, hfaVar.B, hfaVar.y, hfaVar, hfaVar.H);
                ArrayList arrayList5 = hfaVar.b;
                if (arrayList5 != null) {
                    x.b.addAll(arrayList5);
                }
                boolean z7 = y21.a;
                tg4.b("has maxDelayedMessage, delay");
                return;
            }
        } else {
            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                if (inputMedia2 instanceof TLRPC.TL_inputMediaPoll) {
                    TLRPC.TL_inputMediaPoll tL_inputMediaPoll = (TLRPC.TL_inputMediaPoll) inputMedia2;
                    TLRPC.InputMedia inputMedia3 = tL_inputMediaPoll.attached_media;
                    if (!(inputMedia3 instanceof TLRPC.TL_inputMediaUploadedPhoto) && !(inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                        TLRPC.InputMedia inputMedia4 = tL_inputMediaPoll.solution_media;
                        if (!(inputMedia4 instanceof TLRPC.TL_inputMediaUploadedPhoto) && !(inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                            int size = tL_inputMediaPoll.poll.answers.size();
                            while (r4 < size) {
                                TLRPC.InputMedia e = up8.e(tL_inputMediaPoll, r4);
                                r4 = ((e instanceof TLRPC.TL_inputMediaUploadedPhoto) || (e instanceof TLRPC.TL_inputMediaUploadedDocument)) ? 0 : r4 + 1;
                            }
                            hfa x2 = x(hfaVar.G, j);
                            if (x2 != null) {
                                x2.a(hfaVar.c, hfaVar.x, hfaVar.B, hfaVar.y, hfaVar, hfaVar.H);
                                ArrayList arrayList6 = hfaVar.b;
                                if (arrayList6 != null) {
                                    x2.b.addAll(arrayList6);
                                }
                                boolean z8 = y21.a;
                                tg4.b("has maxDelayedMessage, delay");
                                return;
                            }
                        }
                    }
                    boolean z9 = y21.a;
                    tg4.b("multi media not ready");
                    return;
                }
                TLRPC.InputMedia inputMedia5 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                if (inputMedia5 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia5;
                    while (r4 < tL_inputMediaPaidMedia.extended_media.size()) {
                        TLRPC.InputMedia inputMedia6 = tL_inputMediaPaidMedia.extended_media.get(r4);
                        if ((inputMedia6 instanceof TLRPC.TL_inputMediaUploadedPhoto) || (inputMedia6 instanceof TLRPC.TL_inputMediaUploadedDocument)) {
                            boolean z10 = y21.a;
                            tg4.b("multi media not ready");
                            return;
                        }
                        r4++;
                    }
                    hfa x3 = x(hfaVar.G, j);
                    if (x3 != null) {
                        x3.a(hfaVar.c, hfaVar.x, hfaVar.B, hfaVar.y, hfaVar, hfaVar.H);
                        ArrayList arrayList7 = hfaVar.b;
                        if (arrayList7 != null) {
                            x3.b.addAll(arrayList7);
                        }
                        boolean z11 = y21.a;
                        tg4.b("has maxDelayedMessage, delay");
                        return;
                    }
                }
            }
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) hfaVar.d;
            while (r4 < tL_messages_sendEncryptedMultiMedia.files.size()) {
                if (tL_messages_sendEncryptedMultiMedia.files.get(r4) instanceof l3c) {
                    return;
                } else {
                    r4++;
                }
            }
        }
        TLMethod tLMethod2 = hfaVar.c;
        if (tLMethod2 instanceof y2e) {
            O((y2e) tLMethod2, hfaVar.x, hfaVar.B, hfaVar.y, hfaVar, hfaVar.H);
        } else if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
            O((TLRPC.TL_messages_sendMedia) tLMethod2, hfaVar.x, hfaVar.B, hfaVar.y, hfaVar, hfaVar.H);
        } else {
            getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) hfaVar.d, hfaVar);
        }
        hfaVar.d();
    }

    public final void t(xa7 xa7Var, e eVar, int i, int i2) {
        cxd cxdVar;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (xa7.p3(xa7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
            tL_editMessage.id = xa7.T(xa7Var.j1());
            tL_editMessage.receiver_id = new d9c();
            tL_editMessage.welcome = true;
            cxdVar = tL_editMessage;
        } else {
            cxd cxdVar2 = new cxd();
            cxdVar2.id = xa7Var.j1();
            cxdVar = cxdVar2;
        }
        cxdVar.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
        TLRPC.Message message = xa7Var.k;
        if (message != null && (message.flags & TLObject.FLAG_30) != 0) {
            cxdVar.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
            cxdVar.flags |= 131072;
        }
        if (i != 0) {
            cxdVar.schedule_date = i;
            int i3 = cxdVar.flags;
            cxdVar.flags = 32768 | i3;
            if (i2 != 0) {
                cxdVar.schedule_repeat_period = i2;
                cxdVar.flags = i3 | 294912;
            }
        }
        getConnectionsManager().sendRequest(cxdVar, new zv8(this, eVar, cxdVar, (byte) 10));
    }

    public final void t0(TLRPC.Document document, String str, long j, xa7 xa7Var, xa7 xa7Var2, TL_stories.StoryItem storyItem, pv1 pv1Var, sa7 sa7Var, boolean z, int i, int i2, boolean z2, Object obj, fda fdaVar, long j2, long j3, hd7 hd7Var) {
        u0(document, str, j, null, null, xa7Var, xa7Var2, storyItem, pv1Var, sa7Var, z, i, i2, z2, obj, fdaVar, j2, j3, hd7Var, false);
    }

    public final void u(xa7 xa7Var, ylc ylcVar, ArrayList arrayList, e eVar, boolean z) {
        cxd cxdVar;
        if (xa7Var == null || ylcVar == null || xa7Var.k == null) {
            return;
        }
        if (xa7Var.l3() && xa7Var.k.reqId != 0) {
            getConnectionsManager().cancelRequest(xa7Var.k.reqId, true);
            xa7Var.k.reqId = 0;
        }
        if (xa7.p3(xa7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage = new TL_ephemeral.TL_editMessage();
            tL_editMessage.id = xa7.T(xa7Var.j1());
            tL_editMessage.receiver_id = new d9c();
            tL_editMessage.welcome = true;
            cxdVar = tL_editMessage;
        } else {
            cxd cxdVar2 = new cxd();
            cxdVar2.id = xa7Var.j1();
            cxdVar = cxdVar2;
        }
        cxd cxdVar3 = cxdVar;
        cxdVar3.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
        cxdVar3.rich_message = l0(ylcVar, arrayList);
        int i = cxdVar3.flags;
        int i2 = 8388608 | i;
        cxdVar3.flags = i2;
        if (xa7Var.r1) {
            cxdVar3.schedule_date = xa7Var.k.date;
            i2 = 8421376 | i;
            cxdVar3.flags = i2;
        }
        TLRPC.Message message = xa7Var.k;
        if ((message.flags & TLObject.FLAG_30) != 0) {
            cxdVar3.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
            cxdVar3.flags = i2 | 131072;
        }
        message.rich_message = ylcVar;
        message.send_state = 3;
        int sendRequest = getConnectionsManager().sendRequest(cxdVar3, new bi2((Object) this, z, (Object) xa7Var, (Object) cxdVar3, (Object) eVar, (byte) 4));
        TLRPC.Message message2 = xa7Var.k;
        if (message2 != null) {
            message2.reqId = sendRequest;
        }
        getNotificationCenter().k(yv7.o0, Long.valueOf(xa7.E0(xa7Var.k)), ss6.t(xa7Var));
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final daf dafVar, final xa7 xa7Var, final xa7 xa7Var2, final TL_stories.StoryItem storyItem, final pv1 pv1Var, final sa7 sa7Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final fda fdaVar, final long j2, final long j3, final hd7 hd7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (fj3.B(j)) {
                if (getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))) == null) {
                    return;
                }
                document2 = new TLRPC.TL_document_layer82();
                document2.id = document.id;
                document2.access_hash = document.access_hash;
                document2.date = document.date;
                document2.mime_type = document.mime_type;
                byte[] bArr2 = document.file_reference;
                document2.file_reference = bArr2;
                if (bArr2 == null) {
                    document2.file_reference = new byte[0];
                }
                document2.size = document.size;
                document2.dc_id = document.dc_id;
                document2.attributes = new ArrayList<>();
                for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                        tL_documentAttributeVideo_layer159.flags = documentAttribute.flags;
                        tL_documentAttributeVideo_layer159.round_message = documentAttribute.round_message;
                        tL_documentAttributeVideo_layer159.supports_streaming = documentAttribute.supports_streaming;
                        tL_documentAttributeVideo_layer159.duration = documentAttribute.duration;
                        tL_documentAttributeVideo_layer159.w = documentAttribute.w;
                        tL_documentAttributeVideo_layer159.h = documentAttribute.h;
                        document2.attributes.add(tL_documentAttributeVideo_layer159);
                    } else {
                        document2.attributes.add(documentAttribute);
                    }
                }
                if (document2.mime_type == null) {
                    document2.mime_type = "";
                }
                TLRPC.PhotoSize y = og4.y(document.thumbs, 10, false, null, false);
                if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive) || (y instanceof TLRPC.TL_photoStrippedSize)) {
                    og4.I(this.currentAccount);
                    File M2 = og4.M(y, null, true, true);
                    if ((y instanceof TLRPC.TL_photoStrippedSize) || M2.exists()) {
                        try {
                            if (y instanceof TLRPC.TL_photoStrippedSize) {
                                photoSize = new TLRPC.TL_photoStrippedSize();
                                bArr = y.bytes;
                            } else {
                                TLRPC.TL_photoCachedSize tL_photoCachedSize = new TLRPC.TL_photoCachedSize();
                                M2.length();
                                byte[] bArr3 = new byte[(int) M2.length()];
                                new RandomAccessFile(M2, "r").readFully(bArr3);
                                photoSize = tL_photoCachedSize;
                                bArr = bArr3;
                            }
                            TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                            TLRPC.FileLocation fileLocation = y.location;
                            tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                            tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                            tL_fileLocation_layer82.local_id = fileLocation.local_id;
                            tL_fileLocation_layer82.secret = fileLocation.secret;
                            photoSize.location = tL_fileLocation_layer82;
                            photoSize.size = y.size;
                            photoSize.w = y.w;
                            photoSize.h = y.h;
                            photoSize.type = y.type;
                            photoSize.bytes = bArr;
                            document2.thumbs.add(photoSize);
                            document2.flags |= 1;
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                }
                if (document2.thumbs.isEmpty()) {
                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                    tL_photoSizeEmpty.type = "s";
                    document2.thumbs.add(tL_photoSizeEmpty);
                }
            } else {
                document2 = document;
            }
            if (xa7.F3(document2, false)) {
                M.b(new Runnable() { // from class: tea
                    @Override // java.lang.Runnable
                    public final void run() {
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = yt5.b(document3).q(null, null, false);
                        String str2 = "video/mp4".equals(document3.mime_type) ? ".mp4" : "video/x-matroska".equals(document3.mime_type) ? ".mkv" : "";
                        File file = new File(og4.B(3), rh4.q(q, str2));
                        if (!file.exists()) {
                            file = new File(og4.B(2), rh4.q(q, str2));
                        }
                        final vfa vfaVar = vfa.this;
                        vfa.v(vfaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {vfa.C(vfaVar.getAccountInstance(), og4.y(document3.thumbs, yv7.q5, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final daf dafVar2 = dafVar;
                        final xa7 xa7Var3 = xa7Var;
                        final xa7 xa7Var4 = xa7Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final sa7 sa7Var2 = sa7Var;
                        final TL_stories.StoryItem storyItem2 = storyItem;
                        final pv1 pv1Var2 = pv1Var;
                        final fda fdaVar2 = fdaVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final hd7 hd7Var2 = hd7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        nm.h3(new Runnable() { // from class: jda
                            @Override // java.lang.Runnable
                            public final void run() {
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        xt5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                tfa g = tfa.g(tL_document, fj3.B(j7) ? null : dafVar2, null, j7, xa7Var3, xa7Var4, null, null, null, null, z4, i4, i5, 0, obj2, sa7Var2, false);
                                g.H = storyItem2;
                                g.J = pv1Var2;
                                g.K = fdaVar2;
                                g.S = j5;
                                g.T = j6;
                                g.V = hd7Var2;
                                CharSequence charSequence3 = charSequence2;
                                g.b = charSequence3 != null ? charSequence3.toString() : null;
                                g.L = z5;
                                vfa.this.q0(g);
                            }
                        });
                    }
                });
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                hashMap = new HashMap();
                hashMap.put("query", str);
            }
            tfa g = tfa.g((TLRPC.TL_document) document2, null, null, j, xa7Var, xa7Var2, null, null, null, hashMap, z, i, i2, 0, obj, sa7Var, z2);
            g.H = storyItem;
            g.J = pv1Var;
            g.K = fdaVar;
            g.S = j2;
            g.T = j3;
            g.V = hd7Var;
            g.L = z3;
            q0(g);
        }
    }

    public final int v0(xa7 xa7Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (xa7Var != null) {
            String str = "poll_" + xa7Var.I1();
            if (!this.r.containsKey(str)) {
                e3e e3eVar = new e3e();
                e3eVar.options = new ArrayList<>();
                e3eVar.msg_id = xa7Var.j1();
                e3eVar.peer = getMessagesController().n1(xa7.E0(xa7Var.k));
                if (arrayList != null) {
                    bArr = new byte[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) arrayList.get(i);
                        if (pollAnswer != null) {
                            e3eVar.options.add(pollAnswer.option);
                            bArr[i] = pollAnswer.option[0];
                        }
                    }
                } else {
                    bArr = new byte[0];
                }
                this.w.put(str, bArr);
                return getConnectionsManager().sendRequest(e3eVar, new rv0((Object) this, (Object) xa7Var, (Object) str, (Object) runnable, (byte) 19));
            }
        }
        return 0;
    }

    public final hfa x(int i, long j) {
        int j1;
        Iterator it = this.a.entrySet().iterator();
        hfa hfaVar = null;
        int i2 = TLObject.FLAG_31;
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) ((Map.Entry) it.next()).getValue();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                hfa hfaVar2 = (hfa) arrayList.get(i3);
                byte b = hfaVar2.e;
                if ((b == 4 || b == 0) && hfaVar2.a == j) {
                    xa7 xa7Var = hfaVar2.m;
                    if (xa7Var != null) {
                        j1 = xa7Var.j1();
                    } else {
                        ArrayList arrayList2 = hfaVar2.x;
                        j1 = (arrayList2 == null || arrayList2.isEmpty()) ? 0 : ((xa7) h50.g(1, hfaVar2.x)).j1();
                    }
                    if (j1 != 0 && j1 > i && hfaVar == null && i2 < j1) {
                        hfaVar = hfaVar2;
                        i2 = j1;
                    }
                }
            }
        }
        return hfaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0a77  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0b3b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0a7a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(xa7 xa7Var, TLRPC.Message message, int i, List list, boolean z, int i2, HashMap hashMap) {
        List list2;
        String str;
        vfa vfaVar;
        xa7 xa7Var2;
        TLRPC.Message message2;
        boolean z2;
        TLRPC.MessageMedia messageMedia;
        ffc ffcVar;
        TLRPC.PhotoSize photoSize;
        ffc ffcVar2;
        boolean z3;
        String str2;
        String str3;
        ffc ffcVar3;
        String str4;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        byte[] bArr;
        TLRPC.Message message3;
        String str5;
        ffc ffcVar4;
        String str6;
        xa7 xa7Var3;
        TLRPC.Photo photo;
        boolean z4;
        TLRPC.Photo photo2;
        String str7;
        String str8;
        String str9;
        TLRPC.PhotoSize photoSize2;
        TLRPC.Photo photo3;
        TLRPC.PhotoSize photoSize3;
        int i3;
        boolean z5;
        TLRPC.Photo photo4;
        int i4;
        String str10;
        File file;
        daf dafVar;
        TLRPC.MessageMedia messageMedia2;
        String str11;
        ffc ffcVar5;
        TLRPC.PhotoSize photoSize4;
        int i5;
        TLRPC.Message message4;
        int i6;
        int i7;
        String str12;
        File file2;
        ffc ffcVar6;
        ffc ffcVar7;
        TLRPC.PhotoSize photoSize5;
        TLObject tLObject;
        boolean z6;
        TLRPC.PhotoSize photoSize6;
        TLObject tLObject2;
        TLRPC.PhotoSize photoSize7;
        TLRPC.Document document;
        TLRPC.Photo photo5;
        TLRPC.PhotoSize y;
        TLRPC.MessageMedia messageMedia3;
        j2d j2dVar;
        TLRPC.Document document2;
        TLRPC.MessageMedia messageMedia4;
        j2d j2dVar2;
        TLRPC.Photo photo6;
        TLRPC.MessageMedia messageMedia5;
        TLRPC.Document document3;
        TLRPC.MessageMedia messageMedia6;
        TLRPC.Photo photo7;
        ffc ffcVar8;
        TLRPC.MessageMedia messageMedia7;
        String sb;
        vfa vfaVar2 = this;
        TLRPC.Message message5 = message;
        TLRPC.Message message6 = xa7Var.k;
        if (list.isEmpty() || Math.max(0, i2) >= list.size()) {
            list2 = list;
            str = null;
        } else {
            list2 = list;
            str = (String) list2.get(Math.max(0, i2));
        }
        TLRPC.MessageMedia messageMedia8 = message5 == null ? null : message5.media;
        TLRPC.MessageMedia messageMedia9 = message6 == null ? null : message6.media;
        TLRPC.MessageMedia messageMedia10 = message6.media;
        if (messageMedia10 != null) {
            if (messageMedia10.storyItem != null) {
                message5.media = messageMedia10;
            } else if (!(messageMedia10 instanceof TLRPC.TL_messageMediaWidget)) {
                if (xa7Var.P3()) {
                    TLRPC.MessageMedia messageMedia11 = message5.media;
                    if (messageMedia11 instanceof TLRPC.TL_messageMediaGeoLive) {
                        message6.media.period = messageMedia11.period;
                    }
                }
                boolean g3 = xa7Var.g3();
                TLRPC.MessageMedia messageMedia12 = message6.media;
                if (g3) {
                    TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) messageMedia12;
                    TLRPC.TL_messageMediaDice tL_messageMediaDice2 = (TLRPC.TL_messageMediaDice) message5.media;
                    tL_messageMediaDice.value = tL_messageMediaDice2.value;
                    tL_messageMediaDice.flags = tL_messageMediaDice2.flags;
                    tL_messageMediaDice.game_outcome = tL_messageMediaDice2.game_outcome;
                    o5b.v(vfaVar2.currentAccount, true).L();
                } else {
                    TLRPC.Photo photo8 = messageMedia12.photo;
                    if (photo8 != null) {
                        photoSize5 = og4.y(photo8.sizes, 40, false, null, false);
                        y = (message5 == null || (messageMedia6 = message5.media) == null || (photo7 = messageMedia6.photo) == null) ? photoSize5 : og4.y(photo7.sizes, 40, false, null, false);
                        tLObject = message6.media.photo;
                    } else {
                        TLRPC.Document document4 = messageMedia12.document;
                        if (document4 != null) {
                            photoSize5 = og4.y(document4.thumbs, 40, false, null, false);
                            y = (message5 == null || (messageMedia5 = message5.media) == null || (document3 = messageMedia5.document) == null) ? photoSize5 : og4.y(document3.thumbs, 40, false, null, false);
                            tLObject = message6.media.document;
                        } else {
                            j2d j2dVar3 = messageMedia12.webpage;
                            if (j2dVar3 != null) {
                                TLRPC.Photo photo9 = j2dVar3.photo;
                                if (photo9 != null) {
                                    photoSize5 = og4.y(photo9.sizes, 40, false, null, false);
                                    y = (message5 == null || (messageMedia4 = message5.media) == null || (j2dVar2 = messageMedia4.webpage) == null || (photo6 = j2dVar2.photo) == null) ? photoSize5 : og4.y(photo6.sizes, 40, false, null, false);
                                    tLObject = message6.media.webpage.photo;
                                } else {
                                    TLRPC.Document document5 = j2dVar3.document;
                                    if (document5 != null) {
                                        photoSize5 = og4.y(document5.thumbs, 40, false, null, false);
                                        y = (message5 == null || (messageMedia3 = message5.media) == null || (j2dVar = messageMedia3.webpage) == null || (document2 = j2dVar.document) == null) ? photoSize5 : og4.y(document2.thumbs, 40, false, null, false);
                                        tLObject = message6.media.webpage.document;
                                    }
                                }
                            } else if ((messageMedia12 instanceof TLRPC.TL_messageMediaPaidMedia) && (messageMedia8 instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia12;
                                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) messageMedia8;
                                if (tL_messageMediaPaidMedia.extended_media.isEmpty() || tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                                    return;
                                }
                                if (i2 == -1) {
                                    int i8 = 0;
                                    while (i8 < tL_messageMediaPaidMedia.extended_media.size()) {
                                        vfaVar2.y0(xa7Var, message5, i, list2, z, i8, message5.params);
                                        i8++;
                                        vfaVar2 = vfaVar2;
                                        list2 = list;
                                    }
                                    return;
                                }
                                vfaVar = vfaVar2;
                                xa7Var2 = xa7Var;
                                z2 = z;
                                boolean z7 = tL_messageMediaPaidMedia2.extended_media.size() > 1;
                                if (i2 < 0 || i2 >= tL_messageMediaPaidMedia2.extended_media.size()) {
                                    return;
                                }
                                efc efcVar = tL_messageMediaPaidMedia2.extended_media.get(i2);
                                if (efcVar instanceof ffc) {
                                    ffc ffcVar9 = (ffc) efcVar;
                                    ffcVar6 = ffcVar9;
                                    messageMedia8 = ffcVar9.media;
                                } else {
                                    ffcVar6 = null;
                                }
                                efc efcVar2 = tL_messageMediaPaidMedia.extended_media.get(i2);
                                if (efcVar2 instanceof ffc) {
                                    ffc ffcVar10 = (ffc) efcVar2;
                                    messageMedia9 = ffcVar10.media;
                                    TLRPC.Photo photo10 = messageMedia9.photo;
                                    if (photo10 != null) {
                                        z6 = z7;
                                        TLRPC.PhotoSize y2 = og4.y(photo10.sizes, 40, false, null, false);
                                        photoSize = (messageMedia8 == null || (photo5 = messageMedia8.photo) == null) ? y2 : og4.y(photo5.sizes, 40, false, null, false);
                                        tLObject2 = messageMedia9.photo;
                                        photoSize6 = y2;
                                    } else {
                                        z6 = z7;
                                        TLRPC.Document document6 = messageMedia9.document;
                                        if (document6 != null) {
                                            TLRPC.PhotoSize y3 = og4.y(document6.thumbs, 40, false, null, false);
                                            if (messageMedia8 == null || (document = messageMedia8.document) == null) {
                                                photoSize7 = y3;
                                                photoSize = photoSize7;
                                            } else {
                                                photoSize7 = y3;
                                                photoSize = og4.y(document.thumbs, 40, false, null, false);
                                            }
                                            tLObject2 = messageMedia9.document;
                                            photoSize6 = photoSize7;
                                        } else {
                                            photoSize6 = null;
                                            photoSize = null;
                                            tLObject2 = null;
                                        }
                                    }
                                    photoSize5 = photoSize6;
                                    ffcVar7 = ffcVar10;
                                    TLObject tLObject3 = tLObject2;
                                    ffcVar2 = ffcVar6;
                                    tLObject = tLObject3;
                                    z3 = z6;
                                } else {
                                    z3 = z7;
                                    ffcVar2 = ffcVar6;
                                    ffcVar7 = null;
                                    photoSize5 = null;
                                    tLObject = null;
                                    photoSize = null;
                                }
                                if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || !(photoSize5 instanceof TLRPC.TL_photoStrippedSize)) {
                                    ffcVar8 = ffcVar7;
                                    messageMedia7 = messageMedia8;
                                    message2 = message6;
                                } else {
                                    StringBuilder sb2 = new StringBuilder("stripped");
                                    ffcVar8 = ffcVar7;
                                    sb2.append(qh4.o(xa7Var2));
                                    String sb3 = sb2.toString();
                                    if (message5 != null) {
                                        sb = "stripped" + qh4.o(message5);
                                        messageMedia7 = messageMedia8;
                                        message2 = message6;
                                    } else {
                                        StringBuilder m = emb.m(i, "strippedmessage", "_");
                                        messageMedia7 = messageMedia8;
                                        message2 = message6;
                                        m.append(xa7.w0(xa7Var2.k));
                                        m.append("_");
                                        m.append(xa7Var2.r1);
                                        sb = m.toString();
                                    }
                                    xt5.z().O(sb3, sb, yt5.f(photoSize, tLObject), z2);
                                }
                                ffcVar = ffcVar8;
                                messageMedia = messageMedia7;
                            }
                        }
                    }
                    z3 = false;
                    photoSize = y;
                    ffcVar2 = null;
                    vfaVar = vfaVar2;
                    xa7Var2 = xa7Var;
                    ffcVar7 = null;
                    z2 = z;
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                    }
                    ffcVar8 = ffcVar7;
                    messageMedia7 = messageMedia8;
                    message2 = message6;
                    ffcVar = ffcVar8;
                    messageMedia = messageMedia7;
                }
            } else if (messageMedia8 instanceof TLRPC.TL_messageMediaWidget) {
                message6.media = messageMedia8;
            }
            vfaVar = vfaVar2;
            xa7Var2 = xa7Var;
            z2 = z;
            ffcVar7 = null;
            photoSize5 = null;
            tLObject = null;
            photoSize = null;
            ffcVar2 = null;
            z3 = false;
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
            }
            ffcVar8 = ffcVar7;
            messageMedia7 = messageMedia8;
            message2 = message6;
            ffcVar = ffcVar8;
            messageMedia = messageMedia7;
        } else {
            vfaVar = vfaVar2;
            xa7Var2 = xa7Var;
            message2 = message6;
            z2 = z;
            messageMedia = messageMedia8;
            ffcVar = null;
            photoSize = null;
            ffcVar2 = null;
            z3 = false;
        }
        if (message5 == null) {
            return;
        }
        String str13 = "s";
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            ffc ffcVar11 = ffcVar2;
            if (messageMedia.photo != null && (messageMedia9 instanceof TLRPC.TL_messageMediaPhoto) && messageMedia9.photo != null) {
                if (messageMedia.ttl_seconds != 0 || xa7Var2.r1 || xa7.p3(message5)) {
                    str11 = "";
                    ffcVar5 = ffcVar;
                    photoSize4 = photoSize;
                } else {
                    boolean z8 = xa7Var2.v1;
                    int i9 = messageMedia.document != null ? z8 ? 8 : 2 : z8 ? 6 : 0;
                    str11 = "";
                    xl7 messagesStorage = vfaVar.getMessagesStorage();
                    ffcVar5 = ffcVar;
                    TLRPC.Photo photo11 = messageMedia.photo;
                    StringBuilder sb4 = new StringBuilder("sent_");
                    photoSize4 = photoSize;
                    sb4.append(message5.peer_id.channel_id);
                    sb4.append("_");
                    sb4.append(message5.id);
                    sb4.append("_");
                    sb4.append(fj3.n(message5.peer_id));
                    sb4.append("_1_");
                    sb4.append(xa7.u1(messageMedia9));
                    messagesStorage.q1(str, photo11, i9, sb4.toString());
                }
                if (messageMedia9.photo.sizes.size() == 1 && (messageMedia9.photo.sizes.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    messageMedia9.photo.sizes = messageMedia.photo.sizes;
                } else {
                    int i10 = 0;
                    while (i10 < messageMedia9.photo.sizes.size()) {
                        TLRPC.PhotoSize photoSize8 = messageMedia9.photo.sizes.get(i10);
                        if (photoSize8 == null || photoSize8.location == null || photoSize8.type == null) {
                            i5 = i10;
                            message4 = message5;
                        } else {
                            int i11 = 0;
                            while (i11 < messageMedia.photo.sizes.size()) {
                                TLRPC.PhotoSize photoSize9 = messageMedia.photo.sizes.get(i11);
                                if (photoSize9 == null || photoSize9.location == null || (photoSize9 instanceof TLRPC.TL_photoSizeEmpty) || (str12 = photoSize9.type) == null) {
                                    i7 = i10;
                                } else {
                                    int i12 = i10;
                                    if ((photoSize8.location.volume_id == -2147483648L && str12.equals(photoSize8.type)) || (photoSize9.w == photoSize8.w && photoSize9.h == photoSize8.h)) {
                                        String str14 = photoSize8.location.volume_id + "_" + photoSize8.location.local_id;
                                        String str15 = photoSize9.location.volume_id + "_" + photoSize9.location.local_id;
                                        if (str14.equals(str15)) {
                                            i6 = i12;
                                        } else {
                                            File file3 = new File(og4.B(4), str14.concat(".jpg"));
                                            if (messageMedia.ttl_seconds != 0 || ((messageMedia.photo.sizes.size() != 1 && photoSize9.w <= 90 && photoSize9.h <= 90) || z3)) {
                                                i6 = i12;
                                                file2 = new File(og4.B(4), str15.concat(".jpg"));
                                            } else {
                                                og4.I(vfaVar.currentAccount);
                                                file2 = og4.L(photoSize9);
                                                i6 = i12;
                                            }
                                            file3.renameTo(file2);
                                            xt5.z().O(str14, str15, yt5.i(photoSize9, messageMedia.photo), z2);
                                            photoSize8.location = photoSize9.location;
                                            photoSize8.size = photoSize9.size;
                                        }
                                        message4 = message;
                                        i5 = i6;
                                    } else {
                                        i7 = i12;
                                    }
                                }
                                i11++;
                                i10 = i7;
                            }
                            i6 = i10;
                            String str16 = photoSize8.location.volume_id + "_" + photoSize8.location.local_id;
                            new File(og4.B(4), str16.concat(".jpg")).delete();
                            if ("s".equals(photoSize8.type) && photoSize4 != null) {
                                i5 = i6;
                                TLRPC.PhotoSize photoSize10 = photoSize4;
                                messageMedia9.photo.sizes.set(i5, photoSize10);
                                yt5 i13 = yt5.i(photoSize10, messageMedia.photo);
                                message4 = message;
                                xt5.z().O(str16, i13.q(message4, null, false), i13, z2);
                            }
                            message4 = message;
                            i5 = i6;
                        }
                        i10 = i5 + 1;
                        message5 = message4;
                    }
                }
                TLRPC.Message message7 = message5;
                if (!xa7Var2.Q3()) {
                    TLRPC.Message message8 = message2;
                    ffc ffcVar12 = ffcVar5;
                    if (!z3) {
                        message8.message = message7.message;
                        message7.attachPath = message8.attachPath;
                    } else if (ffcVar12 != null && ffcVar11 != null) {
                        ffcVar12.attachPath = ffcVar11.attachPath;
                    }
                    TLRPC.Photo photo12 = messageMedia9.photo;
                    TLRPC.Photo photo13 = messageMedia.photo;
                    photo12.id = photo13.id;
                    photo12.dc_id = photo13.dc_id;
                    photo12.access_hash = photo13.access_hash;
                    return;
                }
                String str17 = xa7Var2.k.attachPath;
                String str18 = hashMap != null ? (String) Map.-EL.getOrDefault(hashMap, "imagePath", null) : null;
                TLRPC.Photo photo14 = messageMedia9.photo;
                TLRPC.Photo photo15 = messageMedia.photo;
                photo14.id = photo15.id;
                photo14.dc_id = photo15.dc_id;
                photo14.access_hash = photo15.access_hash;
                if (str18 != null && str18.startsWith(og4.B(4).getAbsolutePath())) {
                    File file4 = new File(str18);
                    og4.I(vfaVar.currentAccount);
                    if (file4.renameTo(og4.M(messageMedia.photo, null, messageMedia.ttl_seconds != 0, true))) {
                        xa7Var2.z0 = xa7Var2.y0;
                        xa7Var2.y0 = false;
                    }
                }
                TLRPC.Document document7 = message7.media.document;
                if (document7 != null) {
                    TLRPC.MessageMedia messageMedia13 = xa7Var2.k.media;
                    messageMedia13.flags |= 16;
                    messageMedia13.document = document7;
                }
                if (str17 == null || !str17.startsWith(og4.B(4).getAbsolutePath())) {
                    TLRPC.Message message9 = message2;
                    ffc ffcVar13 = ffcVar5;
                    if (ffcVar13 != null) {
                        ffcVar13.attachPath = str17;
                        return;
                    } else {
                        message7.attachPath = str17;
                        message7.message = message9.message;
                        return;
                    }
                }
                File file5 = new File(str17);
                og4.I(vfaVar.currentAccount);
                File M2 = og4.M(messageMedia.document, null, messageMedia.ttl_seconds != 0, true);
                if (file5.renameTo(M2)) {
                    TLRPC.Message message10 = message2;
                    ffc ffcVar14 = ffcVar5;
                    xa7Var2.z0 = xa7Var2.y0;
                    xa7Var2.y0 = false;
                    String str19 = str11;
                    if (ffcVar14 != null) {
                        ffcVar14.attachPath = str19;
                        return;
                    } else {
                        message10.attachPath = str19;
                        return;
                    }
                }
                ffc ffcVar15 = ffcVar5;
                if (file5.exists()) {
                    if (ffcVar5 != null) {
                        ffcVar15.attachPath = str17;
                    } else {
                        message7.attachPath = str17;
                    }
                } else if (ffcVar15 == null) {
                    xa7Var2.y0 = false;
                }
                if (ffcVar15 == null) {
                    xa7Var2.z0 = M2.exists();
                }
                message7.message = message2.message;
                return;
            }
        }
        ffc ffcVar16 = ffcVar;
        TLRPC.Message message11 = message2;
        if (!(messageMedia instanceof TLRPC.TL_messageMediaDocument) || messageMedia.document == null || !(messageMedia9 instanceof TLRPC.TL_messageMediaDocument) || messageMedia9.document == null) {
            TLRPC.MessageMedia messageMedia14 = message5.media;
            if ((messageMedia14 instanceof TLRPC.TL_messageMediaContact) && (message11.media instanceof TLRPC.TL_messageMediaContact)) {
                message11.media = messageMedia14;
                return;
            }
            if (messageMedia14 instanceof TLRPC.TL_messageMediaWebPage) {
                message11.media = messageMedia14;
                return;
            }
            if (messageMedia14 instanceof TLRPC.TL_messageMediaGeo) {
                t0c t0cVar = messageMedia14.geo;
                t0c t0cVar2 = message11.media.geo;
                t0cVar.lat = t0cVar2.lat;
                t0cVar._long = t0cVar2._long;
                return;
            }
            if (!(messageMedia14 instanceof TLRPC.TL_messageMediaGame) && !(messageMedia14 instanceof TLRPC.TL_messageMediaInvoice)) {
                if (messageMedia14 instanceof TLRPC.TL_messageMediaPoll) {
                    message11.media = messageMedia14;
                    return;
                }
                return;
            }
            message11.media = messageMedia14;
            if (!TextUtils.isEmpty(message5.message)) {
                message11.entities = message5.entities;
                message11.message = message5.message;
            }
            TLRPC.ReplyMarkup replyMarkup = message5.reply_markup;
            if (replyMarkup != null) {
                message11.reply_markup = replyMarkup;
                message11.flags |= 64;
                return;
            }
            return;
        }
        if (messageMedia.ttl_seconds == 0 && ((dafVar = xa7Var2.r0) == null || (dafVar.H == null && TextUtils.isEmpty(dafVar.C) && xa7Var2.r0.I == null))) {
            boolean Y4 = xa7.Y4(message5);
            if (Y4 || xa7.G3(message5)) {
                str2 = "";
                if (xa7.F3(messageMedia.document, false) == xa7.F3(messageMedia9.document, false)) {
                    if (xa7Var2.r1 || xa7.p3(message5)) {
                        str3 = ".jpg";
                        messageMedia2 = messageMedia;
                        ffcVar3 = ffcVar16;
                    } else {
                        xa7 xa7Var4 = new xa7(vfaVar.currentAccount, message5, false, false);
                        xl7 messagesStorage2 = vfaVar.getMessagesStorage();
                        TLRPC.Document document8 = messageMedia.document;
                        ffcVar3 = ffcVar16;
                        StringBuilder sb5 = new StringBuilder("sent_");
                        str3 = ".jpg";
                        messageMedia2 = messageMedia;
                        sb5.append(message5.peer_id.channel_id);
                        sb5.append("_");
                        sb5.append(message5.id);
                        sb5.append("_");
                        sb5.append(fj3.n(message5.peer_id));
                        sb5.append("_");
                        sb5.append(xa7Var4.D);
                        sb5.append("_");
                        sb5.append(xa7Var4.a2());
                        messagesStorage2.q1(str, document8, 2, sb5.toString());
                    }
                    if (Y4) {
                        message5.attachPath = message11.attachPath;
                    }
                    messageMedia = messageMedia2;
                }
            } else {
                str2 = "";
            }
            str3 = ".jpg";
            messageMedia2 = messageMedia;
            ffcVar3 = ffcVar16;
            if (!xa7.e5(message5) && !xa7.v4(message5) && !xa7Var2.r1 && !xa7.p3(message5)) {
                xa7 xa7Var5 = new xa7(vfaVar.currentAccount, message5, false, false);
                messageMedia = messageMedia2;
                vfaVar.getMessagesStorage().q1(str, messageMedia.document, 1, "sent_" + message5.peer_id.channel_id + "_" + message5.id + "_" + fj3.n(message5.peer_id) + "_" + xa7Var5.D + "_" + xa7Var5.a2());
            }
            messageMedia = messageMedia2;
        } else {
            str2 = "";
            str3 = ".jpg";
            ffcVar3 = ffcVar16;
        }
        TLRPC.Photo photo16 = messageMedia9.video_cover;
        if (photo16 == null || (photo = messageMedia.video_cover) == null) {
            boolean z9 = z2;
            str4 = str;
            String str20 = str3;
            TLRPC.PhotoSize y4 = og4.y(messageMedia9.document.thumbs, yv7.q5, false, null, false);
            TLRPC.PhotoSize y5 = og4.y(messageMedia.document.thumbs, yv7.q5, false, null, false);
            if (y4 != null && (fileLocation2 = y4.location) != null && fileLocation2.volume_id == -2147483648L && y5 != null && y5.location != null && !(y5 instanceof TLRPC.TL_photoSizeEmpty) && !(y4 instanceof TLRPC.TL_photoSizeEmpty)) {
                String str21 = y4.location.volume_id + "_" + y4.location.local_id;
                String str22 = y5.location.volume_id + "_" + y5.location.local_id;
                if (!str21.equals(str22)) {
                    new File(og4.B(4), str21.concat(str20)).renameTo(new File(og4.B(4), str22.concat(str20)));
                    xt5.z().O(str21, str22, yt5.c(y5, messageMedia.document), z9);
                    y4.location = y5.location;
                    y4.size = y5.size;
                }
            } else if (y5 != null && y4 != null && xa7.I4(message5) && (fileLocation = y4.location) != null) {
                y5.location = fileLocation;
            } else if (y4 == null || (y4.location instanceof TLRPC.TL_fileLocationUnavailable) || (y4 instanceof TLRPC.TL_photoSizeEmpty)) {
                messageMedia9.document.thumbs = messageMedia.document.thumbs;
            }
        } else {
            og4.y(photo16.sizes, 40, false, null, false);
            TLRPC.PhotoSize y6 = og4.y(photo.sizes, 40, false, null, false);
            if (photo16.sizes.size() == 1 && (photo16.sizes.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                photo16.sizes = photo.sizes;
            } else {
                int i14 = 0;
                while (i14 < photo16.sizes.size()) {
                    TLRPC.PhotoSize photoSize11 = photo16.sizes.get(i14);
                    if (photoSize11 == null || photoSize11.location == null || photoSize11.type == null) {
                        z4 = z2;
                        photo2 = photo16;
                        str7 = str13;
                        str8 = str;
                        str9 = str3;
                        photoSize2 = y6;
                    } else {
                        str8 = str;
                        int i15 = 0;
                        while (i15 < photo.sizes.size()) {
                            TLRPC.PhotoSize photoSize12 = photo.sizes.get(i15);
                            if (photoSize12 != null) {
                                i4 = i15;
                                if (photoSize12.location == null || (photoSize12 instanceof TLRPC.TL_photoSizeEmpty) || (str10 = photoSize12.type) == null) {
                                    z5 = z2;
                                    photo4 = photo16;
                                    photoSize3 = y6;
                                    i3 = i14;
                                } else {
                                    photoSize3 = y6;
                                    i3 = i14;
                                    if ((photoSize11.location.volume_id == -2147483648L && str10.equals(photoSize11.type)) || (photoSize12.w == photoSize11.w && photoSize12.h == photoSize11.h)) {
                                        StringBuilder sb6 = new StringBuilder();
                                        TLRPC.Photo photo17 = photo16;
                                        sb6.append(photoSize11.location.volume_id);
                                        sb6.append("_");
                                        sb6.append(photoSize11.location.local_id);
                                        String sb7 = sb6.toString();
                                        String str23 = photoSize12.location.volume_id + "_" + photoSize12.location.local_id;
                                        if (sb7.equals(str23)) {
                                            z4 = z;
                                            photo3 = photo17;
                                            str9 = str3;
                                        } else {
                                            photo3 = photo17;
                                            str9 = str3;
                                            File file6 = new File(og4.B(4), sb7.concat(str9));
                                            if (messageMedia.ttl_seconds != 0 || ((photo.sizes.size() != 1 && photoSize12.w <= 90 && photoSize12.h <= 90) || z3)) {
                                                file = new File(og4.B(4), str23.concat(str9));
                                            } else {
                                                og4.I(vfaVar.currentAccount);
                                                file = og4.M(photoSize12, null, true, true);
                                            }
                                            file6.renameTo(file);
                                            z4 = z;
                                            xt5.z().O(sb7, str23, yt5.i(photoSize12, photo), z4);
                                            photoSize11.location = photoSize12.location;
                                            photoSize11.size = photoSize12.size;
                                        }
                                        photoSize2 = photoSize3;
                                        i14 = i3;
                                        photo2 = photo3;
                                        str7 = str13;
                                    } else {
                                        z5 = z2;
                                        photo4 = photo16;
                                    }
                                }
                            } else {
                                z5 = z2;
                                photo4 = photo16;
                                photoSize3 = y6;
                                i3 = i14;
                                i4 = i15;
                            }
                            y6 = photoSize3;
                            i14 = i3;
                            photo16 = photo4;
                            str3 = str3;
                            i15 = i4 + 1;
                            z2 = z5;
                            vfaVar = this;
                        }
                        z4 = z2;
                        photo3 = photo16;
                        photoSize3 = y6;
                        i3 = i14;
                        str9 = str3;
                        String str24 = photoSize11.location.volume_id + "_" + photoSize11.location.local_id;
                        new File(og4.B(4), str24.concat(str9)).delete();
                        if (str13.equals(photoSize11.type) && photoSize3 != null) {
                            photo2 = photo3;
                            i14 = i3;
                            photo2.sizes.set(i14, photoSize3);
                            yt5 i16 = yt5.i(photoSize3, photo);
                            str7 = str13;
                            photoSize2 = photoSize3;
                            xt5.z().O(str24, i16.q(message5, null, false), i16, z4);
                        }
                        photoSize2 = photoSize3;
                        i14 = i3;
                        photo2 = photo3;
                        str7 = str13;
                    }
                    i14++;
                    str13 = str7;
                    z2 = z4;
                    photo16 = photo2;
                    str = str8;
                    y6 = photoSize2;
                    vfaVar = this;
                    str3 = str9;
                }
            }
            TLRPC.Photo photo18 = photo16;
            str4 = str;
            photo18.id = photo.id;
            photo18.dc_id = photo.dc_id;
            photo18.access_hash = photo.access_hash;
        }
        TLRPC.Document document9 = messageMedia9.document;
        TLRPC.Document document10 = messageMedia.document;
        document9.dc_id = document10.dc_id;
        document9.id = document10.id;
        document9.access_hash = document10.access_hash;
        int i17 = 0;
        while (true) {
            if (i17 >= messageMedia9.document.attributes.size()) {
                bArr = null;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = messageMedia9.document.attributes.get(i17);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                bArr = documentAttribute.waveform;
                break;
            }
            i17++;
        }
        messageMedia9.document.attributes = messageMedia.document.attributes;
        if (bArr != null) {
            for (int i18 = 0; i18 < messageMedia9.document.attributes.size(); i18++) {
                TLRPC.DocumentAttribute documentAttribute2 = messageMedia9.document.attributes.get(i18);
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                    documentAttribute2.waveform = bArr;
                    documentAttribute2.flags |= 4;
                }
            }
        }
        TLRPC.Document document11 = messageMedia9.document;
        TLRPC.Document document12 = messageMedia.document;
        document11.size = document12.size;
        document11.mime_type = document12.mime_type;
        if ((message5.flags & 4) == 0 && ((message5.out || message5.dialog_id == getUserConfig().e()) && !xa7.n4(message5))) {
            boolean Z3 = xa7.Z3(messageMedia.document);
            TLRPC.Document document13 = messageMedia.document;
            if (Z3) {
                if (xa7.i3(document13) ? getMessagesController().r4.a1.f : true) {
                    getMediaDataController().c(messageMedia.document, message5.date, true);
                }
            } else if (xa7.G4(document13) || xa7.V2(messageMedia.document, true)) {
                sy6 mediaDataController = getMediaDataController();
                TLRPC.Document document14 = messageMedia.document;
                int i19 = message5.date;
                message3 = message5;
                str5 = str2;
                mediaDataController.d(0, message3, document14, i19, false);
                ffcVar4 = ffcVar3;
                str6 = ffcVar3 == null ? ffcVar4.attachPath : message11.attachPath;
                if (str6 != null || !str6.startsWith(og4.B(4).getAbsolutePath()) || xa7.F3(messageMedia.document, false)) {
                    if (ffcVar4 == null) {
                        ffcVar4.attachPath = str6;
                        return;
                    } else {
                        message3.attachPath = str6;
                        message3.message = message11.message;
                        return;
                    }
                }
                File file7 = new File(str6);
                og4.I(this.currentAccount);
                File M3 = og4.M(messageMedia.document, null, messageMedia.ttl_seconds != 0, true);
                if (!file7.renameTo(M3)) {
                    if (file7.exists()) {
                        if (ffcVar4 != null) {
                            ffcVar4.attachPath = str6;
                        } else {
                            message3.attachPath = str6;
                        }
                        xa7Var3 = xa7Var;
                    } else {
                        xa7Var3 = xa7Var;
                        if (ffcVar4 == null) {
                            xa7Var3.y0 = false;
                        }
                    }
                    if (ffcVar4 == null) {
                        xa7Var3.z0 = M3.exists();
                    }
                    message3.message = message11.message;
                    return;
                }
                if (xa7.Y4(message3)) {
                    xa7Var.y0 = true;
                    return;
                }
                xa7Var.z0 = xa7Var.y0;
                xa7Var.y0 = false;
                if (ffcVar4 != null) {
                    ffcVar4.attachPath = str5;
                } else {
                    message11.attachPath = str5;
                }
                if (str4 != null) {
                    String str25 = str4;
                    if (str25.startsWith("http")) {
                        xl7 messagesStorage3 = getMessagesStorage();
                        String file8 = M3.toString();
                        TLRPC.Document document15 = messageMedia9.document;
                        messagesStorage3.getClass();
                        if (str25.length() != 0) {
                            if ((file8 == null || file8.length() == 0) && document15 == null) {
                                return;
                            }
                            messagesStorage3.a.b(new t47(messagesStorage3, document15, str25, file8, (byte) 11));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        message3 = message5;
        str5 = str2;
        ffcVar4 = ffcVar3;
        if (ffcVar3 == null) {
        }
        if (str6 != null) {
        }
        if (ffcVar4 == null) {
        }
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = xt5.H(str, uri, nm.b1(z), nm.b1(z), true);
        if (H == null) {
            H = xt5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = xt5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = xt5.X(null, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(z), nm.b1(z), 99, false, 101, 101, false);
        } else {
            X = xt5.X(null, bitmap, Bitmap.CompressFormat.JPEG, nm.b1(z), nm.b1(z), 80, false, 101, 101, false);
        }
        if (X != null) {
            arrayList.add(X);
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        getUserConfig().u(false);
        TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
        tL_photo.date = getConnectionsManager().getCurrentTime();
        tL_photo.sizes = arrayList;
        tL_photo.file_reference = new byte[0];
        return tL_photo;
    }

    public final void z0(hfa hfaVar, TLRPC.InputMedia inputMedia, k3c k3cVar, String str) {
        int i = yv7.Y1;
        byte b = 1;
        if (inputMedia == null) {
            if (k3cVar != null) {
                TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) hfaVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                        break;
                    }
                    if (tL_messages_sendEncryptedMultiMedia.files.get(i2) == k3cVar) {
                        e0((TLRPC.Message) hfaVar.z.get(i2), hfaVar.H);
                        getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                        break;
                    }
                    i2++;
                }
                s0(hfaVar, false);
                return;
            }
            return;
        }
        l4e l4eVar = new l4e();
        l4eVar.media = inputMedia;
        TLMethod tLMethod = hfaVar.c;
        if (tLMethod instanceof y2e) {
            y2e y2eVar = (y2e) tLMethod;
            l4eVar.peer = y2eVar.peer;
            int i3 = 0;
            while (true) {
                if (i3 >= y2eVar.multi_media.size()) {
                    break;
                }
                if (y2eVar.multi_media.get(i3).media == inputMedia) {
                    e0((TLRPC.Message) hfaVar.z.get(i3), hfaVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                }
                i3++;
            }
        } else {
            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
                if (inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    l4eVar.peer = tL_messages_sendMedia.peer;
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= tL_inputMediaPaidMedia.extended_media.size()) {
                            break;
                        }
                        if (tL_inputMediaPaidMedia.extended_media.get(i4) == inputMedia) {
                            e0((TLRPC.Message) hfaVar.z.get(i4), hfaVar.H);
                            getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                            break;
                        }
                        i4++;
                    }
                } else {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                    TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                    if (inputMedia3 instanceof TLRPC.TL_inputMediaPoll) {
                        l4eVar.peer = tL_messages_sendMedia2.peer;
                        int a = up8.a((TLRPC.TL_inputMediaPoll) inputMedia3, inputMedia);
                        int i5 = 0;
                        while (true) {
                            if (i5 >= hfaVar.C.size()) {
                                break;
                            }
                            if (((Integer) hfaVar.C.get(i5)).intValue() == a) {
                                e0((TLRPC.Message) hfaVar.z.get(i5), hfaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            }
                            i5++;
                        }
                    }
                }
            }
            if (tLMethod instanceof bud) {
                bud budVar = (bud) tLMethod;
                TLRPC.InputMedia inputMedia4 = budVar.media;
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    l4eVar.peer = budVar.peer;
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= tL_inputMediaPaidMedia2.extended_media.size()) {
                            break;
                        }
                        if (tL_inputMediaPaidMedia2.extended_media.get(i6) == inputMedia) {
                            e0((TLRPC.Message) hfaVar.z.get(i6), hfaVar.H);
                            getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                            break;
                        }
                        i6++;
                    }
                } else {
                    bud budVar2 = (bud) tLMethod;
                    TLRPC.InputMedia inputMedia5 = budVar2.media;
                    if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                        l4eVar.peer = budVar2.peer;
                        int a2 = up8.a((TLRPC.TL_inputMediaPoll) inputMedia5, inputMedia);
                        int i7 = 0;
                        while (true) {
                            if (i7 >= hfaVar.C.size()) {
                                break;
                            }
                            if (((Integer) hfaVar.C.get(i7)).intValue() == a2) {
                                e0((TLRPC.Message) hfaVar.z.get(i7), hfaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            }
                            i7++;
                        }
                    }
                }
            }
        }
        getConnectionsManager().sendRequest(l4eVar, new pea(this, inputMedia, hfaVar, b));
    }
}
