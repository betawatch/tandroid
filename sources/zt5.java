// default package

import android.app.ActivityManager;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.URL;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zt5 {
    public static Bitmap M;
    public final ConcurrentHashMap A;
    public final LinkedList B;
    public final HashMap C;
    public final HashMap D;
    public int E;
    public String F;
    public int G;
    public File H;
    public final gt5 b;
    public final gt5 c;
    public final ht5 d;
    public final gt5 e;
    public final py2 p;
    public final js3 q;
    public final js3 r;
    public final js3 s;
    public final HashMap t;
    public final ConcurrentHashMap u;
    public final HashMap v;
    public final HashMap w;
    public int x;
    public int y;
    public final boolean z;
    public static final ThreadLocal I = new ThreadLocal();
    public static final ThreadLocal J = new ThreadLocal();
    public static final byte[] K = new byte[12];
    public static final byte[] L = new byte[12];
    public static volatile zt5 N = null;
    public final HashMap a = new HashMap();
    public final ArrayList f = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashMap h = new HashMap();
    public final ConcurrentHashMap i = new ConcurrentHashMap();
    public final HashSet j = new HashSet();
    public final SparseArray k = new SparseArray();
    public final HashMap l = new HashMap();
    public final SparseArray m = new SparseArray();
    public final LinkedList n = new LinkedList();
    public final LinkedList o = new LinkedList();

    /* JADX WARN: Multi-variable type inference failed */
    public zt5() {
        byte b = 1;
        py2 py2Var = new py2(b);
        byte b2 = 6;
        py2Var.b = new ms3(py2Var, new PriorityBlockingQueue(10, new b27(b2)));
        this.p = py2Var;
        this.q = new js3("cacheThumbOutQueue");
        js3 js3Var = new js3("thumbGeneratingQueue");
        this.r = js3Var;
        this.s = new js3("imageLoadQueue");
        this.t = new HashMap();
        this.u = new ConcurrentHashMap();
        this.v = new HashMap();
        this.w = new HashMap();
        Object[] objArr = 0;
        this.x = 0;
        this.y = 0;
        this.A = new ConcurrentHashMap();
        this.B = new LinkedList();
        this.C = new HashMap();
        this.D = new HashMap();
        this.E = 0;
        this.F = null;
        this.G = 0;
        this.H = null;
        js3Var.setPriority(1);
        int memoryClass = ((ActivityManager) a.b.getSystemService("activity")).getMemoryClass();
        boolean z = memoryClass >= 192;
        this.z = z;
        int min = Math.min(z ? 30 : 15, memoryClass / 7) << 20;
        float f = min;
        this.c = new gt5(this, (int) (0.8f * f), objArr == true ? 1 : 0);
        this.b = new gt5(this, (int) (f * 0.2f), b);
        this.d = new ht5(min / 4);
        this.e = new gt5(this);
        SparseArray sparseArray = new SparseArray();
        File F0 = nm.F0();
        if (!F0.isDirectory()) {
            try {
                F0.mkdirs();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        nm.H(new File(F0, ".nomedia"));
        sparseArray.put(4, F0);
        for (int i = 0; i < 4; i++) {
            pg4.I(i).I = new ne(this, i, b2);
        }
        pg4.O = sparseArray;
        gl glVar = new gl(this, (byte) 5);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
        intentFilter.addAction("android.intent.action.MEDIA_CHECKING");
        intentFilter.addAction("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_NOFS");
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addAction("android.intent.action.MEDIA_SHARED");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTABLE");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addDataScheme("file");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                a.b.registerReceiver(glVar, intentFilter, 4);
            } else {
                a.b.registerReceiver(glVar, intentFilter);
            }
        } catch (Throwable unused) {
        }
        e(null);
    }

    public static File A() {
        File file = a.b.getExternalMediaDirs()[0];
        if (!TextUtils.isEmpty(apa.c0)) {
            for (int i = 0; i < a.b.getExternalMediaDirs().length; i++) {
                File file2 = a.b.getExternalMediaDirs()[i];
                if (file2 != null && file2.getPath().startsWith(apa.c0)) {
                    file = a.b.getExternalMediaDirs()[i];
                }
            }
        }
        return file;
    }

    public static Bitmap B(String str, byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return C();
        }
        try {
            int length = bArr.length;
            byte[] bArr2 = e13.a;
            byte[] bArr3 = e13.b;
            int i = length + 622;
            ThreadLocal threadLocal = I;
            byte[] bArr4 = (byte[]) threadLocal.get();
            if (bArr4 == null || bArr4.length < i) {
                bArr4 = null;
            }
            if (bArr4 == null) {
                bArr4 = new byte[i];
                threadLocal.set(bArr4);
            }
            System.arraycopy(bArr2, 0, bArr4, 0, 623);
            System.arraycopy(bArr, 3, bArr4, 623, bArr.length - 3);
            System.arraycopy(bArr3, 0, bArr4, bArr.length + 620, 2);
            bArr4[164] = bArr[1];
            bArr4[166] = bArr[2];
            BitmapFactory.Options options = new BitmapFactory.Options();
            boolean z = !TextUtils.isEmpty(str) && str.contains("r");
            options.inPreferredConfig = (apa.j() || z) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr4, 0, i, options);
            if (decodeByteArray == null) {
                return C();
            }
            if (z) {
                Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray.getWidth(), decodeByteArray.getHeight(), decodeByteArray.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.scale(1.2f, 1.2f, decodeByteArray.getWidth() / 2.0f, decodeByteArray.getHeight() / 2.0f);
                canvas.drawBitmap(decodeByteArray, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
                Path path = new Path();
                path.addCircle(decodeByteArray.getWidth() / 2.0f, decodeByteArray.getHeight() / 2.0f, Math.min(decodeByteArray.getWidth(), decodeByteArray.getHeight()) / 2.0f, Path.Direction.CW);
                canvas.clipPath(path);
                canvas.drawBitmap(decodeByteArray, 0.0f, 0.0f, (Paint) null);
                decodeByteArray.recycle();
                decodeByteArray = createBitmap;
            }
            if (!TextUtils.isEmpty(str) && str.contains("b")) {
                Utilities.blurBitmap(decodeByteArray, 3);
            }
            return decodeByteArray;
        } catch (Exception e) {
            ug4.g(e, true);
            return C();
        }
    }

    public static synchronized Bitmap C() {
        Bitmap bitmap;
        synchronized (zt5.class) {
            Bitmap bitmap2 = M;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                M = createBitmap;
                createBitmap.eraseColor(-16777216);
            }
            bitmap = M;
        }
        return bitmap;
    }

    public static boolean E(String str) {
        return str != null && str.endsWith("avatar");
    }

    public static boolean G(URL url) {
        InetAddress[] allByName;
        int i;
        byte[] address;
        int i2;
        String protocol = url.getProtocol();
        if ("http".equalsIgnoreCase(protocol) || "https".equalsIgnoreCase(protocol)) {
            String host = url.getHost();
            if (!TextUtils.isEmpty(host) && (allByName = InetAddress.getAllByName(host)) != null && allByName.length != 0) {
                for (InetAddress inetAddress : allByName) {
                    i = (inetAddress.isAnyLocalAddress() || inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isSiteLocalAddress() || inetAddress.isMulticastAddress() || ((address = inetAddress.getAddress()) != null && ((address.length == 4 && ((i2 = address[0] & 255) == 0 || (i2 == 100 && (address[1] & 192) == 64))) || (address.length == 16 && (address[0] & 254) == 252)))) ? 0 : i + 1;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:0|1|(27:6|(1:8)(2:154|(2:158|159))|9|10|(1:12)(1:(19:147|148|149|14|(1:16)(1:145)|17|(1:19)|20|(3:22|(2:23|(1:25)(1:26))|27)|28|29|(4:33|34|36|37)|44|(10:126|128|129|(5:131|(1:133)(1:138)|134|(1:136)|137)|139|(1:141)|49|(2:(1:52)|53)|54|(5:92|93|(3:97|98|(3:100|101|102))|95|96)(1:(7:57|58|(3:69|70|(5:72|73|61|62|64))|60|61|62|64)(1:91)))|48|49|(0)|54|(0)(0)))|13|14|(0)(0)|17|(0)|20|(0)|28|29|(5:31|33|34|36|37)|44|(1:46)|126|128|129|(0)|139|(0)|49|(0)|54|(0)(0))|163|10|(0)(0)|13|14|(0)(0)|17|(0)|20|(0)|28|29|(0)|44|(0)|126|128|129|(0)|139|(0)|49|(0)|54|(0)(0)|(2:(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c5, code lost:
    
        if (r10 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cb, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c9, code lost:
    
        if (r10 == null) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00f1 A[Catch: all -> 0x0126, TryCatch #3 {all -> 0x0126, blocks: (B:129:0x00e7, B:131:0x00f1, B:134:0x0100, B:137:0x010b, B:139:0x010e, B:141:0x0118), top: B:128:0x00e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0118 A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #3 {all -> 0x0126, blocks: (B:129:0x00e7, B:131:0x00f1, B:134:0x0100, B:137:0x010b, B:139:0x010e, B:141:0x0118), top: B:128:0x00e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad A[Catch: all -> 0x0125, TRY_LEAVE, TryCatch #1 {all -> 0x0125, blocks: (B:29:0x009f, B:31:0x00ad, B:39:0x00cb, B:44:0x00ce, B:46:0x00d8, B:126:0x00e2), top: B:28:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:29:0x009f, B:31:0x00ad, B:39:0x00cb, B:44:0x00ce, B:46:0x00d8, B:126:0x00e2), top: B:28:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap H(String str, Uri uri, float f, float f2, boolean z) {
        String str2;
        InputStream openInputStream;
        float max;
        int i;
        Matrix matrix;
        float f3;
        Bitmap bitmap;
        Bitmap decodeStream;
        Bitmap createBitmap;
        Pair P0;
        InputStream inputStream;
        String V0;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (str == null && uri != null && uri.getScheme() != null) {
            if (uri.getScheme().contains("file")) {
                V0 = uri.getPath();
            } else if (Build.VERSION.SDK_INT < 30 || !"content".equals(uri.getScheme())) {
                try {
                    V0 = nm.V0(uri);
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
            str2 = V0;
            Bitmap bitmap2 = null;
            if (str2 == null) {
                BitmapFactory.decodeFile(str2, options);
            } else if (uri != null) {
                try {
                    InputStream openInputStream2 = a.b.getContentResolver().openInputStream(uri);
                    BitmapFactory.decodeStream(openInputStream2, null, options);
                    openInputStream2.close();
                    openInputStream = a.b.getContentResolver().openInputStream(uri);
                    float f4 = options.outWidth / f;
                    float f5 = options.outHeight / f2;
                    max = z ? Math.max(f4, f5) : Math.min(f4, f5);
                    if (max < 1.0f) {
                        max = 1.0f;
                    }
                    options.inJustDecodeBounds = false;
                    i = (int) max;
                    options.inSampleSize = i;
                    if (i % 2 != 0) {
                        int i2 = 1;
                        while (true) {
                            int i3 = i2 << 1;
                            if (i3 >= options.inSampleSize) {
                                break;
                            }
                            i2 = i3;
                        }
                        options.inSampleSize = i2;
                    }
                    P0 = nm.P0(str2);
                    if (((Integer) P0.first).intValue() == 0 && ((Integer) P0.second).intValue() == 0) {
                        try {
                            inputStream = a.b.getContentResolver().openInputStream(uri);
                            try {
                                P0 = nm.O0(inputStream);
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            inputStream = null;
                        }
                    }
                    if (((Integer) P0.first).intValue() == 0 || ((Integer) P0.second).intValue() != 0) {
                        matrix = new Matrix();
                        if (((Integer) P0.second).intValue() != 0) {
                            matrix.postScale(((Integer) P0.second).intValue() == 1 ? -1.0f : 1.0f, ((Integer) P0.second).intValue() != 2 ? 1.0f : -1.0f);
                        }
                        if (((Integer) P0.first).intValue() != 0) {
                            matrix.postRotate(((Integer) P0.first).intValue());
                        }
                        f3 = max / options.inSampleSize;
                        if (f3 > 1.0f) {
                            if (matrix == null) {
                                matrix = new Matrix();
                            }
                            float f6 = 1.0f / f3;
                            matrix.postScale(f6, f6);
                        }
                        Matrix matrix2 = matrix;
                        if (str2 == null) {
                            try {
                                bitmap = BitmapFactory.decodeFile(str2, options);
                                if (bitmap != null) {
                                    try {
                                        Bitmap createBitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                        if (createBitmap2 != bitmap) {
                                            bitmap.recycle();
                                            return createBitmap2;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bitmap2 = bitmap;
                                        ug4.g(th, true);
                                        z().f();
                                        if (bitmap2 == null) {
                                            try {
                                                bitmap2 = BitmapFactory.decodeFile(str2, options);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                ug4.g(th, true);
                                                return bitmap2;
                                            }
                                        }
                                        bitmap = bitmap2;
                                        if (bitmap != null) {
                                            try {
                                                Bitmap createBitmap3 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true);
                                                if (createBitmap3 != bitmap) {
                                                    bitmap.recycle();
                                                    bitmap = createBitmap3;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                bitmap2 = bitmap;
                                                ug4.g(th, true);
                                                return bitmap2;
                                            }
                                        }
                                        return bitmap;
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                            return bitmap;
                        }
                        if (uri == null) {
                            return null;
                        }
                        try {
                            decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        try {
                            if (decodeStream != null) {
                                try {
                                    createBitmap = Bitmap.createBitmap(decodeStream, 0, 0, decodeStream.getWidth(), decodeStream.getHeight(), matrix2, true);
                                } catch (Throwable th7) {
                                    th = th7;
                                    bitmap2 = decodeStream;
                                    try {
                                        ug4.g(th, true);
                                        openInputStream.close();
                                        return bitmap2;
                                    } finally {
                                    }
                                }
                                if (createBitmap != decodeStream) {
                                    decodeStream.recycle();
                                    bitmap2 = createBitmap;
                                    openInputStream.close();
                                    return bitmap2;
                                }
                            }
                            openInputStream.close();
                            return bitmap2;
                        } catch (Throwable th8) {
                            ug4.g(th8, true);
                            return bitmap2;
                        }
                        bitmap2 = decodeStream;
                    }
                    matrix = null;
                    f3 = max / options.inSampleSize;
                    if (f3 > 1.0f) {
                    }
                    Matrix matrix22 = matrix;
                    if (str2 == null) {
                    }
                } catch (Throwable th9) {
                    ug4.g(th9, true);
                    return null;
                }
            }
            openInputStream = null;
            float f42 = options.outWidth / f;
            float f52 = options.outHeight / f2;
            if (z) {
            }
            if (max < 1.0f) {
            }
            options.inJustDecodeBounds = false;
            i = (int) max;
            options.inSampleSize = i;
            if (i % 2 != 0) {
            }
            P0 = nm.P0(str2);
            if (((Integer) P0.first).intValue() == 0) {
                inputStream = a.b.getContentResolver().openInputStream(uri);
                P0 = nm.O0(inputStream);
            }
            if (((Integer) P0.first).intValue() == 0) {
            }
            matrix = new Matrix();
            if (((Integer) P0.second).intValue() != 0) {
            }
            if (((Integer) P0.first).intValue() != 0) {
            }
            f3 = max / options.inSampleSize;
            if (f3 > 1.0f) {
            }
            Matrix matrix222 = matrix;
            if (str2 == null) {
            }
        }
        str2 = str;
        Bitmap bitmap22 = null;
        if (str2 == null) {
        }
        openInputStream = null;
        float f422 = options.outWidth / f;
        float f522 = options.outHeight / f2;
        if (z) {
        }
        if (max < 1.0f) {
        }
        options.inJustDecodeBounds = false;
        i = (int) max;
        options.inSampleSize = i;
        if (i % 2 != 0) {
        }
        P0 = nm.P0(str2);
        if (((Integer) P0.first).intValue() == 0) {
        }
        if (((Integer) P0.first).intValue() == 0) {
        }
        matrix = new Matrix();
        if (((Integer) P0.second).intValue() != 0) {
        }
        if (((Integer) P0.first).intValue() != 0) {
        }
        f3 = max / options.inSampleSize;
        if (f3 > 1.0f) {
        }
        Matrix matrix2222 = matrix;
        if (str2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void S(TLRPC.Message message) {
        byte[] bArr;
        boolean z;
        TLRPC.PhotoSize tL_photoSize_layer127;
        TLRPC.MessageMedia messageMedia;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize photoSize2;
        byte[] bArr2;
        TLRPC.FileLocation fileLocation;
        File M2;
        int i;
        TLRPC.PhotoSize tL_photoSize_layer1272;
        TLRPC.MessageMedia messageMedia3 = message.media;
        if (messageMedia3 != null) {
            long j = -2147483648L;
            int i2 = 50;
            int i3 = 0;
            if (!(messageMedia3 instanceof TLRPC.TL_messageMediaPaidMedia)) {
                TLRPC.PhotoSize p = p(message);
                if (p == null || (bArr = p.bytes) == null || bArr.length == 0) {
                    return;
                }
                TLRPC.FileLocation fileLocation2 = p.location;
                if (fileLocation2 == null || (fileLocation2 instanceof TLRPC.TL_fileLocationUnavailable)) {
                    TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
                    p.location = tL_fileLocationToBeDeprecated;
                    tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
                    tL_fileLocationToBeDeprecated.local_id = apa.p();
                }
                if (p.h > 50 || p.w > 50) {
                    pg4.I(t9f.w0);
                    File M3 = pg4.M(p, null, true, true);
                    if (dc7.h6(message)) {
                        M3 = new File(M3.getAbsolutePath() + ".enc");
                        z = true;
                    } else {
                        z = false;
                    }
                    if (M3.exists()) {
                        i2 = 0;
                    } else {
                        try {
                            if (z) {
                                try {
                                    RandomAccessFile randomAccessFile = new RandomAccessFile(new File(a.b.getCacheDir(), M3.getName() + ".key"), "rws");
                                    long length = randomAccessFile.length();
                                    byte[] bArr3 = new byte[32];
                                    byte[] bArr4 = new byte[16];
                                    if (length > 0) {
                                        if (length % 48 == 0) {
                                            i2 = 0;
                                            randomAccessFile.read(bArr3, 0, 32);
                                            randomAccessFile.read(bArr4, 0, 16);
                                            randomAccessFile.close();
                                            Utilities.aesCtrDecryptionByteArray(p.bytes, bArr3, bArr4, 0, r4.length, 0);
                                        }
                                    }
                                    i2 = 0;
                                    SecureRandom secureRandom = Utilities.b;
                                    secureRandom.nextBytes(bArr3);
                                    secureRandom.nextBytes(bArr4);
                                    randomAccessFile.write(bArr3);
                                    randomAccessFile.write(bArr4);
                                    randomAccessFile.close();
                                    Utilities.aesCtrDecryptionByteArray(p.bytes, bArr3, bArr4, 0, r4.length, 0);
                                } catch (Exception e) {
                                    e = e;
                                    i2 = 0;
                                    ug4.g(e, true);
                                    tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
                                    tL_photoSize_layer127.w = p.w;
                                    tL_photoSize_layer127.h = p.h;
                                    tL_photoSize_layer127.location = p.location;
                                    tL_photoSize_layer127.size = p.size;
                                    tL_photoSize_layer127.type = p.type;
                                    messageMedia = message.media;
                                    if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(M3, "rws");
                            randomAccessFile2.write(p.bytes);
                            randomAccessFile2.close();
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                    tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
                    tL_photoSize_layer127.w = p.w;
                    tL_photoSize_layer127.h = p.h;
                    tL_photoSize_layer127.location = p.location;
                    tL_photoSize_layer127.size = p.size;
                    tL_photoSize_layer127.type = p.type;
                } else {
                    tL_photoSize_layer127 = new TLRPC.TL_photoStrippedSize();
                    tL_photoSize_layer127.location = p.location;
                    tL_photoSize_layer127.bytes = p.bytes;
                    tL_photoSize_layer127.h = p.h;
                    tL_photoSize_layer127.w = p.w;
                    i2 = 0;
                }
                messageMedia = message.media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    int size = messageMedia.photo.sizes.size();
                    for (int i4 = i2; i4 < size; i4++) {
                        if (message.media.photo.sizes.get(i4) instanceof TLRPC.TL_photoCachedSize) {
                            message.media.photo.sizes.set(i4, tL_photoSize_layer127);
                            return;
                        }
                    }
                    return;
                }
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    int size2 = messageMedia.document.thumbs.size();
                    for (int i5 = i2; i5 < size2; i5++) {
                        if (message.media.document.thumbs.get(i5) instanceof TLRPC.TL_photoCachedSize) {
                            message.media.document.thumbs.set(i5, tL_photoSize_layer127);
                            return;
                        }
                    }
                    return;
                }
                if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                    int size3 = messageMedia.webpage.photo.sizes.size();
                    for (int i6 = i2; i6 < size3; i6++) {
                        if (message.media.webpage.photo.sizes.get(i6) instanceof TLRPC.TL_photoCachedSize) {
                            message.media.webpage.photo.sizes.set(i6, tL_photoSize_layer127);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia3;
            int i7 = 0;
            while (i7 < tL_messageMediaPaidMedia.extended_media.size()) {
                whc whcVar = tL_messageMediaPaidMedia.extended_media.get(i7);
                if ((whcVar instanceof xhc) && (messageMedia2 = ((xhc) whcVar).media) != null) {
                    boolean z2 = messageMedia2 instanceof TLRPC.TL_messageMediaPhoto;
                    if (z2) {
                        int size4 = messageMedia2.photo.sizes.size();
                        for (int i8 = i3; i8 < size4; i8++) {
                            photoSize = messageMedia2.photo.sizes.get(i8);
                            if (photoSize instanceof TLRPC.TL_photoCachedSize) {
                                break;
                            }
                        }
                        photoSize = null;
                        if (photoSize != null && (bArr2 = photoSize.bytes) != null && bArr2.length != 0) {
                            fileLocation = photoSize.location;
                            if (fileLocation != null || (fileLocation instanceof TLRPC.TL_fileLocationUnavailable)) {
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = new TLRPC.TL_fileLocationToBeDeprecated();
                                photoSize.location = tL_fileLocationToBeDeprecated2;
                                tL_fileLocationToBeDeprecated2.volume_id = j;
                                tL_fileLocationToBeDeprecated2.local_id = apa.p();
                            }
                            if (photoSize.h <= i2 || photoSize.w > i2) {
                                pg4.I(t9f.w0);
                                M2 = pg4.M(photoSize, null, true, true);
                                if (dc7.h6(message)) {
                                    i = i3;
                                } else {
                                    M2 = new File(M2.getAbsolutePath() + ".enc");
                                    i = 1;
                                }
                                if (!M2.exists()) {
                                    if (i != 0) {
                                        try {
                                            RandomAccessFile randomAccessFile3 = new RandomAccessFile(new File(a.b.getCacheDir(), M2.getName() + ".key"), "rws");
                                            long length2 = randomAccessFile3.length();
                                            byte[] bArr5 = new byte[32];
                                            byte[] bArr6 = new byte[16];
                                            if (length2 <= 0 || length2 % 48 != 0) {
                                                SecureRandom secureRandom2 = Utilities.b;
                                                secureRandom2.nextBytes(bArr5);
                                                secureRandom2.nextBytes(bArr6);
                                                randomAccessFile3.write(bArr5);
                                                randomAccessFile3.write(bArr6);
                                            } else {
                                                randomAccessFile3.read(bArr5, 0, 32);
                                                randomAccessFile3.read(bArr6, 0, 16);
                                            }
                                            randomAccessFile3.close();
                                            Utilities.aesCtrDecryptionByteArray(photoSize.bytes, bArr5, bArr6, 0, r4.length, 0);
                                        } catch (Exception e3) {
                                            ug4.g(e3, true);
                                        }
                                    }
                                    RandomAccessFile randomAccessFile4 = new RandomAccessFile(M2, "rws");
                                    randomAccessFile4.write(photoSize.bytes);
                                    randomAccessFile4.close();
                                }
                                tL_photoSize_layer1272 = new TLRPC.TL_photoSize_layer127();
                                tL_photoSize_layer1272.w = photoSize.w;
                                tL_photoSize_layer1272.h = photoSize.h;
                                tL_photoSize_layer1272.location = photoSize.location;
                                tL_photoSize_layer1272.size = photoSize.size;
                                tL_photoSize_layer1272.type = photoSize.type;
                            } else {
                                tL_photoSize_layer1272 = new TLRPC.TL_photoStrippedSize();
                                tL_photoSize_layer1272.location = photoSize.location;
                                tL_photoSize_layer1272.bytes = photoSize.bytes;
                                tL_photoSize_layer1272.h = photoSize.h;
                                tL_photoSize_layer1272.w = photoSize.w;
                            }
                            if (!z2) {
                                int size5 = messageMedia2.photo.sizes.size();
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size5) {
                                        break;
                                    }
                                    if (messageMedia2.photo.sizes.get(i9) instanceof TLRPC.TL_photoCachedSize) {
                                        messageMedia2.photo.sizes.set(i9, tL_photoSize_layer1272);
                                        break;
                                    }
                                    i9++;
                                }
                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                                int size6 = messageMedia2.document.thumbs.size();
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= size6) {
                                        break;
                                    }
                                    if (messageMedia2.document.thumbs.get(i10) instanceof TLRPC.TL_photoCachedSize) {
                                        messageMedia2.document.thumbs.set(i10, tL_photoSize_layer1272);
                                        break;
                                    }
                                    i10++;
                                }
                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                                int size7 = messageMedia2.webpage.photo.sizes.size();
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size7) {
                                        break;
                                    }
                                    if (messageMedia2.webpage.photo.sizes.get(i11) instanceof TLRPC.TL_photoCachedSize) {
                                        messageMedia2.webpage.photo.sizes.set(i11, tL_photoSize_layer1272);
                                        break;
                                    }
                                    i11++;
                                }
                            }
                        }
                    } else {
                        if (messageMedia2 instanceof TLRPC.TL_messageMediaDocument) {
                            TLRPC.Document document = messageMedia2.document;
                            if (document != null) {
                                int size8 = document.thumbs.size();
                                for (int i12 = i3; i12 < size8; i12++) {
                                    photoSize2 = messageMedia2.document.thumbs.get(i12);
                                    if (photoSize2 instanceof TLRPC.TL_photoCachedSize) {
                                        photoSize = photoSize2;
                                        break;
                                    }
                                }
                            }
                            photoSize = null;
                        } else {
                            if (messageMedia2 instanceof TLRPC.TL_messageMediaWebPage) {
                                TLRPC.Photo photo = messageMedia2.webpage.photo;
                                if (photo != null) {
                                    int size9 = photo.sizes.size();
                                    for (int i13 = i3; i13 < size9; i13++) {
                                        photoSize2 = messageMedia2.webpage.photo.sizes.get(i13);
                                        if (photoSize2 instanceof TLRPC.TL_photoCachedSize) {
                                            photoSize = photoSize2;
                                            break;
                                        }
                                    }
                                }
                            } else if ((messageMedia2 instanceof TLRPC.TL_messageMediaInvoice) && !messageMedia2.extended_media.isEmpty() && (messageMedia2.extended_media.get(i3) instanceof yhc)) {
                                photoSize = ((yhc) messageMedia2.extended_media.get(i3)).thumb;
                            }
                            photoSize = null;
                        }
                        if (photoSize != null) {
                            fileLocation = photoSize.location;
                            if (fileLocation != null) {
                            }
                            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated22 = new TLRPC.TL_fileLocationToBeDeprecated();
                            photoSize.location = tL_fileLocationToBeDeprecated22;
                            tL_fileLocationToBeDeprecated22.volume_id = j;
                            tL_fileLocationToBeDeprecated22.local_id = apa.p();
                            if (photoSize.h <= i2) {
                            }
                            pg4.I(t9f.w0);
                            M2 = pg4.M(photoSize, null, true, true);
                            if (dc7.h6(message)) {
                            }
                            if (!M2.exists()) {
                            }
                            tL_photoSize_layer1272 = new TLRPC.TL_photoSize_layer127();
                            tL_photoSize_layer1272.w = photoSize.w;
                            tL_photoSize_layer1272.h = photoSize.h;
                            tL_photoSize_layer1272.location = photoSize.location;
                            tL_photoSize_layer1272.size = photoSize.size;
                            tL_photoSize_layer1272.type = photoSize.type;
                            if (!z2) {
                            }
                        }
                    }
                }
                i7++;
                i3 = 0;
                j = -2147483648L;
                i2 = 50;
            }
        }
    }

    public static void T(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            S((TLRPC.Message) arrayList.get(i));
        }
    }

    public static TLRPC.PhotoSize U(Bitmap bitmap, float f, float f2, int i, int i2, int i3) {
        return X(null, bitmap, Bitmap.CompressFormat.JPEG, f, f2, i, false, i2, i3, false);
    }

    public static TLRPC.PhotoSize V(Bitmap bitmap, float f, float f2, int i, boolean z) {
        return X(null, bitmap, Bitmap.CompressFormat.JPEG, f, f2, i, z, 0, 0, false);
    }

    public static TLRPC.PhotoSize W(Bitmap bitmap, Bitmap.CompressFormat compressFormat, float f, float f2, int i) {
        return X(null, bitmap, compressFormat, f, f2, i, false, 101, 101, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (r4 < r25) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TLRPC.PhotoSize X(TLRPC.PhotoSize photoSize, Bitmap bitmap, Bitmap.CompressFormat compressFormat, float f, float f2, int i, boolean z, int i2, int i3, boolean z2) {
        boolean z3;
        float f3;
        int i4;
        int i5;
        float f4;
        if (bitmap != null) {
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            if (width != 0.0f && height != 0.0f) {
                float max = Math.max(width / f, height / f2);
                if (i2 != 0 && i3 != 0) {
                    float f5 = i2;
                    if (width < f5) {
                        if (height > i3) {
                            f4 = width / f5;
                            max = f4;
                            z3 = true;
                            f3 = max;
                            i4 = (int) (width / f3);
                            i5 = (int) (height / f3);
                            if (i5 != 0 && i4 != 0) {
                                try {
                                    return Y(photoSize, bitmap, compressFormat, i4, i5, f3, i, z, z3, z2);
                                } catch (Throwable th) {
                                    ug4.g(th, true);
                                    z().f();
                                    System.gc();
                                    try {
                                        return Y(photoSize, bitmap, compressFormat, i4, i5, f3, i, z, z3, z2);
                                    } catch (Throwable th2) {
                                        ug4.g(th2, true);
                                    }
                                }
                            }
                        }
                    }
                    if (width > f5) {
                        float f6 = i3;
                        if (height < f6) {
                            f4 = height / f6;
                            max = f4;
                            z3 = true;
                            f3 = max;
                            i4 = (int) (width / f3);
                            i5 = (int) (height / f3);
                            if (i5 != 0) {
                                return Y(photoSize, bitmap, compressFormat, i4, i5, f3, i, z, z3, z2);
                            }
                        }
                    }
                    f4 = Math.max(width / f5, height / i3);
                    max = f4;
                    z3 = true;
                    f3 = max;
                    i4 = (int) (width / f3);
                    i5 = (int) (height / f3);
                    if (i5 != 0) {
                    }
                }
                z3 = false;
                f3 = max;
                i4 = (int) (width / f3);
                i5 = (int) (height / f3);
                if (i5 != 0) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TLRPC.PhotoSize Y(TLRPC.PhotoSize photoSize, Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, int i2, float f, int i3, boolean z, boolean z2, boolean z3) {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        Bitmap createScaledBitmap = (f > 1.0f || z2) ? Bitmap.createScaledBitmap(bitmap, i, i2, true) : bitmap;
        if (photoSize != null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            if (fileLocation instanceof TLRPC.TL_fileLocationToBeDeprecated) {
                tL_fileLocationToBeDeprecated = (TLRPC.TL_fileLocationToBeDeprecated) fileLocation;
                int i4 = kt5.a[compressFormat.ordinal()];
                String str = (i4 != 1 || i4 == 2 || i4 == 3) ? ".webp" : ".jpg";
                StringBuilder sb = new StringBuilder();
                sb.append(tL_fileLocationToBeDeprecated.volume_id);
                sb.append("_");
                FileOutputStream fileOutputStream = new FileOutputStream(new File(!z3 ? pg4.B(4) : tL_fileLocationToBeDeprecated.volume_id != -2147483648L ? pg4.B(0) : pg4.B(4), mob.k(sb, tL_fileLocationToBeDeprecated.local_id, str)));
                createScaledBitmap.compress(compressFormat, i3, fileOutputStream);
                if (!z) {
                    photoSize.size = (int) fileOutputStream.getChannel().size();
                }
                fileOutputStream.close();
                if (z) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    createScaledBitmap.compress(compressFormat, i3, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    photoSize.bytes = byteArray;
                    photoSize.size = byteArray.length;
                    byteArrayOutputStream.close();
                }
                if (createScaledBitmap != bitmap) {
                    createScaledBitmap.recycle();
                }
                return photoSize;
            }
        }
        tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
        tL_fileLocationToBeDeprecated.dc_id = TLObject.FLAG_31;
        tL_fileLocationToBeDeprecated.local_id = apa.p();
        tL_fileLocationToBeDeprecated.file_reference = new byte[0];
        photoSize = new TLRPC.TL_photoSize_layer127();
        photoSize.location = tL_fileLocationToBeDeprecated;
        photoSize.w = createScaledBitmap.getWidth();
        int height = createScaledBitmap.getHeight();
        photoSize.h = height;
        int i5 = photoSize.w;
        if (i5 <= 100 && height <= 100) {
            photoSize.type = "s";
        } else if (i5 <= 320 && height <= 320) {
            photoSize.type = "m";
        } else if (i5 <= 800 && height <= 800) {
            photoSize.type = "x";
        } else if (i5 > 1280 || height > 1280) {
            photoSize.type = "w";
        } else {
            photoSize.type = "y";
        }
        int i42 = kt5.a[compressFormat.ordinal()];
        if (i42 != 1) {
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(tL_fileLocationToBeDeprecated.volume_id);
        sb2.append("_");
        FileOutputStream fileOutputStream2 = new FileOutputStream(new File(!z3 ? pg4.B(4) : tL_fileLocationToBeDeprecated.volume_id != -2147483648L ? pg4.B(0) : pg4.B(4), mob.k(sb2, tL_fileLocationToBeDeprecated.local_id, str)));
        createScaledBitmap.compress(compressFormat, i3, fileOutputStream2);
        if (!z) {
        }
        fileOutputStream2.close();
        if (z) {
        }
        if (createScaledBitmap != bitmap) {
        }
        return photoSize;
    }

    public static boolean Z(Uri uri, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (str == null && uri != null && uri.getScheme() != null) {
            if (uri.getScheme().contains("file")) {
                str = uri.getPath();
            } else {
                try {
                    str = nm.V0(uri);
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
        }
        if (str != null) {
            BitmapFactory.decodeFile(str, options);
        } else if (uri != null) {
            try {
                InputStream openInputStream = a.b.getContentResolver().openInputStream(uri);
                BitmapFactory.decodeStream(openInputStream, null, options);
                openInputStream.close();
            } catch (Throwable th2) {
                ug4.g(th2, true);
                return false;
            }
        }
        float f = options.outWidth;
        float f2 = options.outHeight;
        return f / f2 > 10.0f || f2 / f > 10.0f;
    }

    public static int a0(BitmapDrawable bitmapDrawable) {
        if (bitmapDrawable instanceof rn) {
            rn rnVar = (rn) bitmapDrawable;
            return (Math.max(rnVar.getIntrinsicHeight() * rnVar.getIntrinsicWidth(), rnVar.n0 * rnVar.m0) << 2) * 3;
        }
        if (!(bitmapDrawable instanceof ic9)) {
            return bitmapDrawable.getBitmap().getByteCount();
        }
        ic9 ic9Var = (ic9) bitmapDrawable;
        int i = ic9Var.b * ic9Var.c;
        return ic9Var.K ? i << 1 : i << 3;
    }

    public static boolean b(File file, File file2, int i) {
        File file3;
        File file4;
        byte[] bArr;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                if (i == 0) {
                    file3 = new File(file, "000000000_999999_temp.f");
                    file4 = new File(file2, "000000000_999999.f");
                } else if (i == 3 || i == 5 || i == 6) {
                    file3 = new File(file, "000000000_999999_temp.f");
                    file4 = new File(file2, "000000000_999999.f");
                } else if (i == 1) {
                    file3 = new File(file, "000000000_999999_temp.f");
                    file4 = new File(file2, "000000000_999999.f");
                } else if (i == 2) {
                    file3 = new File(file, "000000000_999999_temp.f");
                    file4 = new File(file2, "000000000_999999.f");
                } else {
                    file4 = null;
                    file3 = null;
                }
                bArr = new byte[1024];
                file3.createNewFile();
                randomAccessFile = new RandomAccessFile(file3, "rws");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            randomAccessFile.write(bArr);
            randomAccessFile.close();
            boolean renameTo = file3.renameTo(file4);
            file3.delete();
            file4.delete();
            return renameTo;
        } catch (Exception e2) {
            e = e2;
            randomAccessFile2 = randomAccessFile;
            ug4.g(e, true);
            if (randomAccessFile2 == null) {
                return false;
            }
            try {
                randomAccessFile2.close();
                return false;
            } catch (Exception e3) {
                ug4.g(e3, true);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (Exception e4) {
                    ug4.g(e4, true);
                }
            }
            throw th;
        }
    }

    public static boolean b0(au5 au5Var, String str) {
        if (str.endsWith("_firstframe") || str.endsWith("_lastframe")) {
            return false;
        }
        return (au5Var != null && (dc7.W2(au5Var.i, true) || au5Var.p == 1 || dc7.b5(au5Var.i))) || E(str);
    }

    public static BitmapDrawable i(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) instanceof TLRPC.TL_photoStrippedSize) {
                return new BitmapDrawable(a.b.getResources(), B("b", ((TLRPC.TL_photoStrippedSize) arrayList.get(i)).bytes));
            }
        }
        return null;
    }

    public static String j(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(64);
        return indexOf >= 0 ? str.substring(0, indexOf) : str;
    }

    public static String k(File file) {
        StringBuilder sb = new StringBuilder();
        if (file == null) {
            return "";
        }
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new FileInputStream(file));
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, "UTF-8"));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            String sb2 = sb.toString();
                            bufferedReader.close();
                            gZIPInputStream.close();
                            return sb2;
                        }
                        sb.append(readLine);
                    } finally {
                    }
                }
            } finally {
            }
        } catch (Exception unused) {
            return "";
        }
    }

    public static TLRPC.TL_photoSize_layer127 m(String str) {
        if (str == null) {
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
            tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
            tL_fileLocationToBeDeprecated.dc_id = TLObject.FLAG_31;
            tL_fileLocationToBeDeprecated.local_id = apa.p();
            tL_fileLocationToBeDeprecated.file_reference = new byte[0];
            TLRPC.TL_photoSize_layer127 tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
            tL_photoSize_layer127.location = tL_fileLocationToBeDeprecated;
            tL_photoSize_layer127.w = i;
            tL_photoSize_layer127.h = i2;
            if (i <= 100 && i2 <= 100) {
                tL_photoSize_layer127.type = "s";
            } else if (i <= 320 && i2 <= 320) {
                tL_photoSize_layer127.type = "m";
            } else if (i <= 800 && i2 <= 800) {
                tL_photoSize_layer127.type = "x";
            } else if (i > 1280 || i2 > 1280) {
                tL_photoSize_layer127.type = "w";
            } else {
                tL_photoSize_layer127.type = "y";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(tL_fileLocationToBeDeprecated.volume_id);
            sb.append("_");
            File file = new File(tL_fileLocationToBeDeprecated.volume_id != -2147483648L ? pg4.B(0) : pg4.B(4), mob.k(sb, tL_fileLocationToBeDeprecated.local_id, ".jpg"));
            new File(str).renameTo(file);
            tL_photoSize_layer127.size = (int) file.length();
            return tL_photoSize_layer127;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public static void n(TLRPC.PhotoSize photoSize) {
        if (photoSize != null) {
            byte[] bArr = photoSize.bytes;
            if (bArr == null || bArr.length == 0) {
                pg4.I(t9f.w0);
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(pg4.M(photoSize, null, true, true), "r");
                    if (((int) randomAccessFile.length()) < 20000) {
                        int length = (int) randomAccessFile.length();
                        byte[] bArr2 = new byte[length];
                        photoSize.bytes = bArr2;
                        randomAccessFile.readFully(bArr2, 0, length);
                    }
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
        }
    }

    public static Drawable o(String str, List list) {
        if (list == null) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            ImageReceiver imageReceiver = (ImageReceiver) list.get(i);
            if (str.equals(imageReceiver.U)) {
                return imageReceiver.W;
            }
            if (str.equals(imageReceiver.l0)) {
                return imageReceiver.n0;
            }
        }
        return null;
    }

    public static TLRPC.PhotoSize p(TLRPC.Message message) {
        TLRPC.MessageMedia messageMedia = message.media;
        int i = 0;
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            int size = messageMedia.photo.sizes.size();
            while (i < size) {
                TLRPC.PhotoSize photoSize = message.media.photo.sizes.get(i);
                if (photoSize instanceof TLRPC.TL_photoCachedSize) {
                    return photoSize;
                }
                i++;
            }
            return null;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            TLRPC.Document document = messageMedia.document;
            if (document == null) {
                return null;
            }
            int size2 = document.thumbs.size();
            while (i < size2) {
                TLRPC.PhotoSize photoSize2 = message.media.document.thumbs.get(i);
                if (photoSize2 instanceof TLRPC.TL_photoCachedSize) {
                    return photoSize2;
                }
                i++;
            }
            return null;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaWebPage)) {
            if ((messageMedia instanceof TLRPC.TL_messageMediaInvoice) && !messageMedia.extended_media.isEmpty() && (message.media.extended_media.get(0) instanceof yhc)) {
                return ((yhc) message.media.extended_media.get(0)).thumb;
            }
            return null;
        }
        TLRPC.Photo photo = messageMedia.webpage.photo;
        if (photo == null) {
            return null;
        }
        int size3 = photo.sizes.size();
        while (i < size3) {
            TLRPC.PhotoSize photoSize3 = message.media.webpage.photo.sizes.get(i);
            if (photoSize3 instanceof TLRPC.TL_photoCachedSize) {
                return photoSize3;
            }
            i++;
        }
        return null;
    }

    public static vt5 q(TLRPC.Message message) {
        int i;
        int i2;
        Bitmap B;
        byte[] bArr;
        TLRPC.PhotoSize p = p(message);
        if (p == null || (bArr = p.bytes) == null || bArr.length == 0) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                int size = messageMedia.document.thumbs.size();
                for (int i3 = 0; i3 < size; i3++) {
                    TLRPC.PhotoSize photoSize = message.media.document.thumbs.get(i3);
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        TLRPC.PhotoSize y = pg4.y(message.media.document.thumbs, ex7.q5, false, null, false);
                        if (y == null) {
                            int i4 = 0;
                            while (true) {
                                if (i4 >= message.media.document.attributes.size()) {
                                    i = 0;
                                    i2 = 0;
                                    break;
                                }
                                if (message.media.document.attributes.get(i4) instanceof b1c) {
                                    b1c b1cVar = (b1c) message.media.document.attributes.get(i4);
                                    i2 = b1cVar.h;
                                    i = b1cVar.w;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            i2 = y.h;
                            i = y.w;
                        }
                        PointF Y1 = pd2.Y1(i, i2, 0, 0);
                        Locale locale = Locale.US;
                        String s = au5.s(message, message, photoSize);
                        float f = Y1.x;
                        float f2 = nm.p;
                        String str = s + "_false@" + ((int) (f / f2)) + "_" + ((int) (Y1.y / f2)) + "_b";
                        if (!z().F(str, false) && (B = B(null, photoSize.bytes)) != null) {
                            Utilities.blurBitmap(B, 3);
                            float f3 = Y1.x;
                            float f4 = nm.p;
                            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(B, (int) (f3 / f4), (int) (Y1.y / f4), true);
                            if (createScaledBitmap != B) {
                                B.recycle();
                                B = createScaledBitmap;
                            }
                            return new vt5(str, new BitmapDrawable(B));
                        }
                    }
                }
            }
        } else {
            pg4.I(t9f.w0);
            File M2 = pg4.M(p, null, true, true);
            TLRPC.TL_photoSize_layer127 tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
            tL_photoSize_layer127.w = p.w;
            tL_photoSize_layer127.h = p.h;
            tL_photoSize_layer127.location = p.location;
            tL_photoSize_layer127.size = p.size;
            tL_photoSize_layer127.type = p.type;
            if (M2.exists() && message.grouped_id == 0) {
                PointF Y12 = pd2.Y1(p.w, p.h, 0, 0);
                Locale locale2 = Locale.US;
                TLRPC.FileLocation fileLocation = p.location;
                long j = fileLocation.volume_id;
                int i5 = fileLocation.local_id;
                float f5 = Y12.x;
                float f6 = nm.p;
                String str2 = j + "_" + i5 + "@" + ((int) (f5 / f6)) + "_" + ((int) (Y12.y / f6)) + "_b";
                if (!z().F(str2, false)) {
                    String path = M2.getPath();
                    float f7 = Y12.x;
                    float f8 = nm.p;
                    Bitmap H = H(path, null, (int) (f7 / f8), (int) (Y12.y / f8), false);
                    if (H != null) {
                        Utilities.blurBitmap(H, 3);
                        float f9 = Y12.x;
                        float f10 = nm.p;
                        Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(H, (int) (f9 / f10), (int) (Y12.y / f10), true);
                        if (createScaledBitmap2 != H) {
                            H.recycle();
                            H = createScaledBitmap2;
                        }
                        return new vt5(str2, new BitmapDrawable(H));
                    }
                }
            }
        }
        return null;
    }

    public static File w(String str) {
        String x = x(str, "jpg");
        return new File(pg4.B(4), Utilities.a(str) + "." + x);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String x(String str, String str2) {
        String str3;
        int indexOf;
        if (str != null && !str.isEmpty() && str.charAt(str.length() - 1) != '/' && str.indexOf(37) < 0 && str.indexOf(63) < 0 && str.indexOf(35) < 0) {
            int indexOf2 = str.indexOf(58);
            if (indexOf2 < 0) {
                indexOf = str.startsWith("//") ? str.indexOf(47, 2) : 0;
            } else if (str.startsWith("//", indexOf2 + 1)) {
                indexOf = str.indexOf(47, indexOf2 + 3);
            }
            if (indexOf >= 0) {
                int lastIndexOf = str.lastIndexOf(47);
                str3 = lastIndexOf < indexOf ? str.substring(indexOf) : str.substring(lastIndexOf + 1);
                if (str3 == null) {
                    str3 = Uri.parse(str).getLastPathSegment();
                }
                if (!TextUtils.isEmpty(str3) && str3.length() > 1) {
                    str = str3;
                }
                int lastIndexOf2 = str.lastIndexOf(46);
                String substring = lastIndexOf2 != -1 ? str.substring(lastIndexOf2 + 1) : null;
                return (substring != null || substring.length() == 0 || substring.length() > 4) ? str2 : substring;
            }
        }
        str3 = null;
        if (str3 == null) {
        }
        if (!TextUtils.isEmpty(str3)) {
            str = str3;
        }
        int lastIndexOf22 = str.lastIndexOf(46);
        if (lastIndexOf22 != -1) {
        }
        if (substring != null) {
        }
    }

    public static zt5 z() {
        zt5 zt5Var;
        zt5 zt5Var2 = N;
        if (zt5Var2 != null) {
            return zt5Var2;
        }
        synchronized (zt5.class) {
            zt5Var = N;
            if (zt5Var == null) {
                zt5Var = new zt5();
                N = zt5Var;
            }
        }
        return zt5Var;
    }

    public final void D(String str) {
        HashMap hashMap = this.a;
        Integer num = (Integer) hashMap.get(str);
        if (num == null) {
            hashMap.put(str, 1);
        } else {
            hashMap.put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    public final boolean F(String str, boolean z) {
        return z ? u(str) != null : v(str) != null;
    }

    public final void I(int i, String str, String str2) {
        if (str == null || str.length() == 0) {
            return;
        }
        HashMap hashMap = this.C;
        if (hashMap.containsKey(str)) {
            return;
        }
        String x = x(str, str2);
        File file = new File(pg4.B(4), Utilities.a(str) + "_temp." + x);
        file.delete();
        qt5 qt5Var = new qt5(this, str, file, x, i);
        this.B.add(qt5Var);
        hashMap.put(str, qt5Var);
        nm.h3(new lg4((Object) this, (Object) null, 0, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x022f, code lost:
    
        if (r4.local_id >= 0) goto L193;
     */
    /* JADX WARN: Removed duplicated region for block: B:182:0x030d A[EDGE_INSN: B:182:0x030d->B:183:0x030d BREAK  A[LOOP:0: B:96:0x01a6->B:105:0x0301], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x036d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0375 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x037d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x038c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x039e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(ImageReceiver imageReceiver, List list) {
        int i;
        String str;
        boolean z;
        boolean z2;
        String str2;
        boolean z3;
        String str3;
        int i2;
        boolean z4;
        Object obj;
        au5 au5Var;
        String str4;
        au5 au5Var2;
        au5 au5Var3;
        au5 au5Var4;
        boolean z5;
        String str5;
        String str6;
        au5 au5Var5;
        String str7;
        String str8;
        int i3;
        int i4;
        au5 au5Var6;
        String str9;
        int i5;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        int i6;
        String str18;
        ImageReceiver imageReceiver2;
        int i7;
        String str19;
        au5 au5Var7;
        boolean z6;
        au5 au5Var8;
        au5 au5Var9;
        String str20;
        Drawable drawable;
        Drawable o;
        String str21 = imageReceiver.l0;
        int i8 = imageReceiver.t0 + 1;
        imageReceiver.t0 = i8;
        ht5 ht5Var = this.d;
        gt5 gt5Var = this.b;
        gt5 gt5Var2 = this.c;
        if (str21 != null) {
            au5 au5Var10 = imageReceiver.j0;
            Drawable o2 = o(str21, list);
            if (o2 == null) {
                if (b0(au5Var10, str21)) {
                    o2 = u(str21);
                } else {
                    Drawable drawable2 = (Drawable) gt5Var2.j(str21);
                    if (drawable2 != null) {
                        gt5Var2.k(str21);
                    } else {
                        drawable2 = (Drawable) gt5Var.j(str21);
                        if (drawable2 != null) {
                            gt5Var.k(str21);
                        }
                    }
                    o2 = drawable2;
                    if (o2 == null && (o2 = (Drawable) ht5Var.j(str21)) != null) {
                        ht5Var.k(str21);
                    }
                }
            }
            Drawable drawable3 = o2;
            if ((drawable3 instanceof ic9 ? ((ic9) drawable3).q() : drawable3 instanceof rn ? ((rn) drawable3).s() : true) && drawable3 != null) {
                d(imageReceiver, true);
                imageReceiver.f0(drawable3, str21, 3, true, i8);
                if (!imageReceiver.W0) {
                    return;
                }
                z = true;
                i = i8;
                z2 = false;
                str = str21;
            } else if (drawable3 != null) {
                i = i8;
                imageReceiver.f0(drawable3, str21, 3, true, i);
                str = str21;
                z2 = true;
                z = false;
            }
            str2 = imageReceiver.U;
            if (!z && str2 != null) {
                au5 au5Var11 = imageReceiver.S;
                o = o(str2, list);
                if (o == null && b0(au5Var11, str2)) {
                    o = u(str2);
                }
                if (o == null) {
                    Drawable drawable4 = (Drawable) gt5Var2.j(str2);
                    if (drawable4 != null) {
                        gt5Var2.k(str2);
                    } else {
                        drawable4 = (Drawable) gt5Var.j(str2);
                        if (drawable4 != null) {
                            gt5Var.k(str2);
                        }
                    }
                    o = drawable4;
                    if (o == null && (o = (Drawable) ht5Var.j(str2)) != null) {
                        ht5Var.k(str2);
                    }
                }
                if (o != null) {
                    d(imageReceiver, true);
                    imageReceiver.f0(o, str2, 0, true, i);
                    if (!imageReceiver.W0 && (str == null || z2)) {
                        return;
                    }
                    z3 = true;
                    str3 = imageReceiver.c0;
                    if (str3 != null) {
                        if (b0(imageReceiver.a0, str3)) {
                            drawable = u(str3);
                        } else {
                            drawable = (Drawable) gt5Var2.j(str3);
                            if (drawable != null) {
                                gt5Var2.k(str3);
                            } else {
                                drawable = (Drawable) gt5Var.j(str3);
                                if (drawable != null) {
                                    gt5Var.k(str3);
                                }
                            }
                            if (drawable == null && (drawable = (Drawable) ht5Var.j(str3)) != null) {
                                ht5Var.k(str3);
                            }
                        }
                        if (drawable != null) {
                            imageReceiver.f0(drawable, str3, 1, true, i);
                            i2 = i;
                            d(imageReceiver, false);
                            if (z3 && imageReceiver.W0) {
                                return;
                            }
                            z4 = true;
                            obj = imageReceiver.h;
                            TLRPC.Document document = imageReceiver.L0;
                            au5Var = imageReceiver.a0;
                            str4 = imageReceiver.b0;
                            au5Var2 = imageReceiver.j0;
                            String str22 = imageReceiver.k0;
                            au5Var3 = imageReceiver.S;
                            String str23 = imageReceiver.T;
                            if (au5Var3 == null && imageReceiver.J0 && imageReceiver.M0) {
                                if (!(obj instanceof dc7)) {
                                    au5Var4 = au5.b(((dc7) obj).I0());
                                } else if (document != null) {
                                    au5Var4 = au5.b(document);
                                }
                                z5 = true;
                                String str24 = null;
                                String str25 = (au5Var4 == null && au5Var4.p == 2) ? "mp4" : null;
                                str5 = (au5Var2 == null && au5Var2.p == 2) ? "mp4" : null;
                                str6 = imageReceiver.r0;
                                if (str6 == null) {
                                    str6 = "jpg";
                                }
                                String str26 = str25 != null ? str6 : str25;
                                if (str5 == null) {
                                    str5 = str6;
                                }
                                boolean z7 = z4;
                                au5Var5 = au5Var2;
                                boolean z8 = z5;
                                au5 au5Var12 = au5Var3;
                                str7 = null;
                                str8 = null;
                                String str27 = null;
                                String str28 = null;
                                i3 = 0;
                                boolean z9 = false;
                                while (true) {
                                    i4 = i2;
                                    if (i3 < 2) {
                                        break;
                                    }
                                    if (i3 == 0) {
                                        au5Var7 = au5Var4;
                                        i7 = i3;
                                        str19 = str26;
                                    } else {
                                        i7 = i3;
                                        str19 = str5;
                                        au5Var7 = au5Var5;
                                    }
                                    boolean z10 = z2;
                                    if (au5Var7 == null) {
                                        z6 = z3;
                                    } else {
                                        z6 = z3;
                                        String q = au5Var7.q(obj, au5Var5 != null ? au5Var5 : au5Var4, false);
                                        if (q != null) {
                                            if (au5Var5 != null) {
                                                au5Var9 = au5Var4;
                                                au5Var8 = au5Var5;
                                            } else {
                                                au5Var8 = au5Var4;
                                                au5Var9 = au5Var8;
                                            }
                                            String q2 = au5Var7.q(obj, au5Var8, true);
                                            if (au5Var7.g != null) {
                                                q2 = q2 + "." + x(au5Var7.g, "jpg");
                                                str20 = str4;
                                            } else {
                                                TLRPC.PhotoSize photoSize = au5Var7.k;
                                                str20 = str4;
                                                if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
                                                    q2 = sh4.r(q2, ".", str19);
                                                } else {
                                                    if (au5Var7.f != null) {
                                                        q2 = sh4.r(q2, ".", str19);
                                                        if (imageReceiver.r0 == null) {
                                                            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = au5Var7.f;
                                                            if (tL_fileLocationToBeDeprecated.key == null) {
                                                                if (tL_fileLocationToBeDeprecated.volume_id == -2147483648L) {
                                                                }
                                                            }
                                                        }
                                                        z9 = true;
                                                    } else {
                                                        wyf wyfVar = au5Var7.v;
                                                        if (wyfVar != null) {
                                                            q2 = q2 + "." + x(au5Var7.v.a, pg4.J(wyfVar.e));
                                                        } else if (au5Var7.h != null) {
                                                            q2 = sh4.r(q2, ".", str19);
                                                        } else if (au5Var7.i != null) {
                                                            if (i7 == 0 && z8) {
                                                                q = "q_".concat(q);
                                                            }
                                                            String D = pg4.D(au5Var7.i);
                                                            int lastIndexOf = D.lastIndexOf(46);
                                                            String str29 = "";
                                                            String substring = lastIndexOf == -1 ? "" : D.substring(lastIndexOf);
                                                            if (substring.length() > 1) {
                                                                str29 = substring;
                                                            } else if ("video/mp4".equals(au5Var7.i.mime_type)) {
                                                                str29 = ".mp4";
                                                            } else if ("video/x-matroska".equals(au5Var7.i.mime_type)) {
                                                                str29 = ".mkv";
                                                            }
                                                            q2 = sh4.q(q2, str29);
                                                            if (dc7.Y4(au5Var7.i) || dc7.G3(au5Var7.i, false) || dc7.v4(au5Var7.i) || dc7.y(au5Var7.i)) {
                                                                z9 = false;
                                                            }
                                                            z9 = true;
                                                        } else if (obj instanceof TLRPC.StickerSet) {
                                                            q2 = sh4.r(q2, ".", str19);
                                                        }
                                                    }
                                                    i3 = i7 + 1;
                                                    i2 = i4;
                                                    z2 = z10;
                                                    z3 = z6;
                                                    str4 = str20;
                                                }
                                            }
                                            if (i7 == 0) {
                                                str8 = q;
                                                str27 = q2;
                                            } else {
                                                str7 = q;
                                                str28 = q2;
                                            }
                                            if (au5Var7 == au5Var) {
                                                if (i7 == 0) {
                                                    au5Var4 = null;
                                                    str8 = null;
                                                    str27 = null;
                                                    i3 = i7 + 1;
                                                    i2 = i4;
                                                    z2 = z10;
                                                    z3 = z6;
                                                    str4 = str20;
                                                } else {
                                                    str7 = null;
                                                    au5Var5 = null;
                                                    str28 = null;
                                                }
                                            }
                                            au5Var4 = au5Var9;
                                            i3 = i7 + 1;
                                            i2 = i4;
                                            z2 = z10;
                                            z3 = z6;
                                            str4 = str20;
                                        }
                                    }
                                    str20 = str4;
                                    i3 = i7 + 1;
                                    i2 = i4;
                                    z2 = z10;
                                    z3 = z6;
                                    str4 = str20;
                                }
                                au5Var6 = au5Var4;
                                str9 = str4;
                                boolean z11 = z2;
                                boolean z12 = z3;
                                if (au5Var == null) {
                                    au5 au5Var13 = imageReceiver.R;
                                    if (au5Var13 == null) {
                                        if (au5Var5 != null) {
                                            au5Var12 = au5Var5;
                                        }
                                        au5Var13 = au5Var12;
                                    }
                                    String q3 = au5Var.q(obj, au5Var13, false);
                                    i5 = 1;
                                    String q4 = au5Var.q(obj, au5Var13, true);
                                    if (au5Var.g != null) {
                                        q4 = q4 + "." + x(au5Var.g, "jpg");
                                    } else {
                                        TLRPC.PhotoSize photoSize2 = au5Var.k;
                                        if ((photoSize2 instanceof TLRPC.TL_photoStrippedSize) || (photoSize2 instanceof TLRPC.TL_photoPathSize)) {
                                            q4 = sh4.r(q4, ".", str6);
                                        } else if (au5Var.f != null) {
                                            q4 = sh4.r(q4, ".", str6);
                                        }
                                    }
                                    str24 = q4;
                                    str10 = q3;
                                } else {
                                    i5 = 1;
                                    str10 = null;
                                }
                                if (str7 != null && str22 != null) {
                                    str7 = zt6.o(str7, "@", str22);
                                }
                                if (str8 != null && str23 != null) {
                                    str8 = zt6.o(str8, "@", str23);
                                }
                                if (str10 != null || str9 == null) {
                                    str11 = str9;
                                } else {
                                    str11 = str9;
                                    str10 = zt6.o(str10, "@", str11);
                                }
                                if (imageReceiver.y1 != null && str8 != null) {
                                    str8 = h50.k(new StringBuilder(), imageReceiver.y1, str8);
                                }
                                String str30 = str8;
                                if (imageReceiver.y1 != null && str7 != null) {
                                    str7 = h50.k(new StringBuilder(), imageReceiver.y1, str7);
                                }
                                String str31 = str7;
                                if (au5Var6 != null) {
                                    str12 = str6;
                                    str13 = str10;
                                    str14 = str30;
                                    str15 = str24;
                                    str16 = str26;
                                    str17 = str27;
                                    i6 = i4;
                                } else {
                                    if (au5Var6.g != null) {
                                        g(imageReceiver, str10, str24, str6, au5Var, str11, 0L, 1, 1, z7 ? 2 : i5, i4);
                                        g(imageReceiver, str30, str27, str26, au5Var6, str23, imageReceiver.u0, 1, 0, 0, i4);
                                        return;
                                    }
                                    au5Var6 = au5Var6;
                                    str13 = str10;
                                    str14 = str30;
                                    str15 = str24;
                                    str16 = str26;
                                    str17 = str27;
                                    i6 = i4;
                                    str12 = str6;
                                }
                                int i9 = imageReceiver.v0;
                                if (au5Var5 != null) {
                                    int i10 = (i9 == 0 && z9) ? i5 : i9;
                                    g(imageReceiver, str13, str15, str12, au5Var, str11, 0L, i10 == 0 ? i5 : i10, 1, z7 ? 2 : i5, i6);
                                    g(imageReceiver, str14, str17, str16, au5Var6, str23, imageReceiver.u0, i10, 0, 0, i6);
                                    return;
                                }
                                int i11 = (i9 == 0 && z9) ? i5 : i9;
                                int i12 = i11 == 0 ? i5 : i11;
                                if (z7) {
                                    str18 = str22;
                                } else {
                                    str18 = str22;
                                    g(imageReceiver, str13, str15, str12, au5Var, str11, 0L, i12, 1, 1, i6);
                                }
                                if (z12) {
                                    imageReceiver2 = imageReceiver;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    g(imageReceiver2, str14, str17, str16, au5Var6, str23, 0L, 1, 0, 0, i6);
                                }
                                if (z11) {
                                    return;
                                }
                                g(imageReceiver2, str31, str28, str5, au5Var5, str18, imageReceiver2.u0, i11, 3, 0, i6);
                                return;
                            }
                            au5Var4 = au5Var3;
                            z5 = false;
                            String str242 = null;
                            String str252 = (au5Var4 == null && au5Var4.p == 2) ? "mp4" : null;
                            if (au5Var2 == null) {
                            }
                            str6 = imageReceiver.r0;
                            if (str6 == null) {
                            }
                            if (str252 != null) {
                            }
                            if (str5 == null) {
                            }
                            boolean z72 = z4;
                            au5Var5 = au5Var2;
                            boolean z82 = z5;
                            au5 au5Var122 = au5Var3;
                            str7 = null;
                            str8 = null;
                            String str272 = null;
                            String str282 = null;
                            i3 = 0;
                            boolean z92 = false;
                            while (true) {
                                i4 = i2;
                                if (i3 < 2) {
                                }
                                i3 = i7 + 1;
                                i2 = i4;
                                z2 = z10;
                                z3 = z6;
                                str4 = str20;
                            }
                            au5Var6 = au5Var4;
                            str9 = str4;
                            boolean z112 = z2;
                            boolean z122 = z3;
                            if (au5Var == null) {
                            }
                            if (str7 != null) {
                                str7 = zt6.o(str7, "@", str22);
                            }
                            if (str8 != null) {
                                str8 = zt6.o(str8, "@", str23);
                            }
                            if (str10 != null) {
                            }
                            str11 = str9;
                            if (imageReceiver.y1 != null) {
                                str8 = h50.k(new StringBuilder(), imageReceiver.y1, str8);
                            }
                            String str302 = str8;
                            if (imageReceiver.y1 != null) {
                                str7 = h50.k(new StringBuilder(), imageReceiver.y1, str7);
                            }
                            String str312 = str7;
                            if (au5Var6 != null) {
                            }
                            int i92 = imageReceiver.v0;
                            if (au5Var5 != null) {
                            }
                        }
                    }
                    i2 = i;
                    z4 = false;
                    obj = imageReceiver.h;
                    TLRPC.Document document2 = imageReceiver.L0;
                    au5Var = imageReceiver.a0;
                    str4 = imageReceiver.b0;
                    au5Var2 = imageReceiver.j0;
                    String str222 = imageReceiver.k0;
                    au5Var3 = imageReceiver.S;
                    String str232 = imageReceiver.T;
                    if (au5Var3 == null) {
                        if (!(obj instanceof dc7)) {
                        }
                        z5 = true;
                        String str2422 = null;
                        String str2522 = (au5Var4 == null && au5Var4.p == 2) ? "mp4" : null;
                        if (au5Var2 == null) {
                        }
                        str6 = imageReceiver.r0;
                        if (str6 == null) {
                        }
                        if (str2522 != null) {
                        }
                        if (str5 == null) {
                        }
                        boolean z722 = z4;
                        au5Var5 = au5Var2;
                        boolean z822 = z5;
                        au5 au5Var1222 = au5Var3;
                        str7 = null;
                        str8 = null;
                        String str2722 = null;
                        String str2822 = null;
                        i3 = 0;
                        boolean z922 = false;
                        while (true) {
                            i4 = i2;
                            if (i3 < 2) {
                            }
                            i3 = i7 + 1;
                            i2 = i4;
                            z2 = z10;
                            z3 = z6;
                            str4 = str20;
                        }
                        au5Var6 = au5Var4;
                        str9 = str4;
                        boolean z1122 = z2;
                        boolean z1222 = z3;
                        if (au5Var == null) {
                        }
                        if (str7 != null) {
                        }
                        if (str8 != null) {
                        }
                        if (str10 != null) {
                        }
                        str11 = str9;
                        if (imageReceiver.y1 != null) {
                        }
                        String str3022 = str8;
                        if (imageReceiver.y1 != null) {
                        }
                        String str3122 = str7;
                        if (au5Var6 != null) {
                        }
                        int i922 = imageReceiver.v0;
                        if (au5Var5 != null) {
                        }
                    }
                    au5Var4 = au5Var3;
                    z5 = false;
                    String str24222 = null;
                    String str25222 = (au5Var4 == null && au5Var4.p == 2) ? "mp4" : null;
                    if (au5Var2 == null) {
                    }
                    str6 = imageReceiver.r0;
                    if (str6 == null) {
                    }
                    if (str25222 != null) {
                    }
                    if (str5 == null) {
                    }
                    boolean z7222 = z4;
                    au5Var5 = au5Var2;
                    boolean z8222 = z5;
                    au5 au5Var12222 = au5Var3;
                    str7 = null;
                    str8 = null;
                    String str27222 = null;
                    String str28222 = null;
                    i3 = 0;
                    boolean z9222 = false;
                    while (true) {
                        i4 = i2;
                        if (i3 < 2) {
                        }
                        i3 = i7 + 1;
                        i2 = i4;
                        z2 = z10;
                        z3 = z6;
                        str4 = str20;
                    }
                    au5Var6 = au5Var4;
                    str9 = str4;
                    boolean z11222 = z2;
                    boolean z12222 = z3;
                    if (au5Var == null) {
                    }
                    if (str7 != null) {
                    }
                    if (str8 != null) {
                    }
                    if (str10 != null) {
                    }
                    str11 = str9;
                    if (imageReceiver.y1 != null) {
                    }
                    String str30222 = str8;
                    if (imageReceiver.y1 != null) {
                    }
                    String str31222 = str7;
                    if (au5Var6 != null) {
                    }
                    int i9222 = imageReceiver.v0;
                    if (au5Var5 != null) {
                    }
                }
            }
            z3 = z;
            str3 = imageReceiver.c0;
            if (str3 != null) {
            }
            i2 = i;
            z4 = false;
            obj = imageReceiver.h;
            TLRPC.Document document22 = imageReceiver.L0;
            au5Var = imageReceiver.a0;
            str4 = imageReceiver.b0;
            au5Var2 = imageReceiver.j0;
            String str2222 = imageReceiver.k0;
            au5Var3 = imageReceiver.S;
            String str2322 = imageReceiver.T;
            if (au5Var3 == null) {
            }
            au5Var4 = au5Var3;
            z5 = false;
            String str242222 = null;
            String str252222 = (au5Var4 == null && au5Var4.p == 2) ? "mp4" : null;
            if (au5Var2 == null) {
            }
            str6 = imageReceiver.r0;
            if (str6 == null) {
            }
            if (str252222 != null) {
            }
            if (str5 == null) {
            }
            boolean z72222 = z4;
            au5Var5 = au5Var2;
            boolean z82222 = z5;
            au5 au5Var122222 = au5Var3;
            str7 = null;
            str8 = null;
            String str272222 = null;
            String str282222 = null;
            i3 = 0;
            boolean z92222 = false;
            while (true) {
                i4 = i2;
                if (i3 < 2) {
                }
                i3 = i7 + 1;
                i2 = i4;
                z2 = z10;
                z3 = z6;
                str4 = str20;
            }
            au5Var6 = au5Var4;
            str9 = str4;
            boolean z112222 = z2;
            boolean z122222 = z3;
            if (au5Var == null) {
            }
            if (str7 != null) {
            }
            if (str8 != null) {
            }
            if (str10 != null) {
            }
            str11 = str9;
            if (imageReceiver.y1 != null) {
            }
            String str302222 = str8;
            if (imageReceiver.y1 != null) {
            }
            String str312222 = str7;
            if (au5Var6 != null) {
            }
            int i92222 = imageReceiver.v0;
            if (au5Var5 != null) {
            }
        }
        i = i8;
        str = str21;
        z = false;
        z2 = false;
        str2 = imageReceiver.U;
        if (!z) {
            au5 au5Var112 = imageReceiver.S;
            o = o(str2, list);
            if (o == null) {
                o = u(str2);
            }
            if (o == null) {
            }
            if (o != null) {
            }
        }
        z3 = z;
        str3 = imageReceiver.c0;
        if (str3 != null) {
        }
        i2 = i;
        z4 = false;
        obj = imageReceiver.h;
        TLRPC.Document document222 = imageReceiver.L0;
        au5Var = imageReceiver.a0;
        str4 = imageReceiver.b0;
        au5Var2 = imageReceiver.j0;
        String str22222 = imageReceiver.k0;
        au5Var3 = imageReceiver.S;
        String str23222 = imageReceiver.T;
        if (au5Var3 == null) {
        }
        au5Var4 = au5Var3;
        z5 = false;
        String str2422222 = null;
        String str2522222 = (au5Var4 == null && au5Var4.p == 2) ? "mp4" : null;
        if (au5Var2 == null) {
        }
        str6 = imageReceiver.r0;
        if (str6 == null) {
        }
        if (str2522222 != null) {
        }
        if (str5 == null) {
        }
        boolean z722222 = z4;
        au5Var5 = au5Var2;
        boolean z822222 = z5;
        au5 au5Var1222222 = au5Var3;
        str7 = null;
        str8 = null;
        String str2722222 = null;
        String str2822222 = null;
        i3 = 0;
        boolean z922222 = false;
        while (true) {
            i4 = i2;
            if (i3 < 2) {
            }
            i3 = i7 + 1;
            i2 = i4;
            z2 = z10;
            z3 = z6;
            str4 = str20;
        }
        au5Var6 = au5Var4;
        str9 = str4;
        boolean z1122222 = z2;
        boolean z1222222 = z3;
        if (au5Var == null) {
        }
        if (str7 != null) {
        }
        if (str8 != null) {
        }
        if (str10 != null) {
        }
        str11 = str9;
        if (imageReceiver.y1 != null) {
        }
        String str3022222 = str8;
        if (imageReceiver.y1 != null) {
        }
        String str3122222 = str7;
        if (au5Var6 != null) {
        }
        int i922222 = imageReceiver.v0;
        if (au5Var5 != null) {
        }
    }

    public final void K(String str, String str2) {
        gt5 gt5Var = this.c;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) gt5Var.j(str);
        if (bitmapDrawable == null) {
            gt5Var = this.b;
            bitmapDrawable = (BitmapDrawable) gt5Var.j(str);
        }
        this.t.put(str, str2);
        if (bitmapDrawable != null) {
            BitmapDrawable bitmapDrawable2 = (BitmapDrawable) gt5Var.j(str2);
            if (bitmapDrawable2 != null && bitmapDrawable2.getBitmap() != null && bitmapDrawable.getBitmap() != null) {
                Bitmap bitmap = bitmapDrawable2.getBitmap();
                Bitmap bitmap2 = bitmapDrawable.getBitmap();
                if (bitmap.getWidth() > bitmap2.getWidth() || bitmap.getHeight() > bitmap2.getHeight()) {
                    gt5Var.r(str);
                }
            }
            this.F = str;
            gt5Var.r(str);
            gt5Var.p(str2, bitmapDrawable);
            this.F = null;
        }
        HashMap hashMap = this.a;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            hashMap.put(str2, num);
            hashMap.remove(str);
        }
    }

    public final void L(BitmapDrawable bitmapDrawable, String str, boolean z) {
        if (str.endsWith("_nocache")) {
            return;
        }
        if (z) {
            this.b.p(str, bitmapDrawable);
        } else {
            this.c.p(str, bitmapDrawable);
        }
    }

    public final void M(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            L(((vt5) arrayList.get(i)).a, ((vt5) arrayList.get(i)).b, true);
        }
    }

    public final void N(String str) {
        this.a.remove(str);
        this.c.r(str);
        this.b.r(str);
    }

    public final void O(String str, String str2, au5 au5Var, boolean z) {
        if (z) {
            nm.h3(new me5((Object) this, str, (Serializable) str2, (Object) au5Var, (byte) 6));
        } else {
            P(str, str2, au5Var);
        }
    }

    public final void P(String str, String str2, au5 au5Var) {
        for (int i = 0; i < 2; i++) {
            ArrayList arrayList = null;
            if (i == 0) {
                ArrayList arrayList2 = (ArrayList) ((LinkedHashMap) this.c.d).get(str);
                if (arrayList2 != null) {
                    arrayList = new ArrayList(arrayList2);
                }
            } else {
                ArrayList arrayList3 = (ArrayList) ((LinkedHashMap) this.b.d).get(str);
                if (arrayList3 != null) {
                    arrayList = new ArrayList(arrayList3);
                }
            }
            int i2 = ex7.v4;
            if (arrayList != null) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String str3 = (String) arrayList.get(i3);
                    String o = zt6.o(str, "@", str3);
                    String str4 = str2 + "@" + str3;
                    K(o, str4);
                    ex7.e().k(i2, o, str4, au5Var);
                }
            } else {
                K(str, str2);
                ex7.e().k(i2, str, str2, au5Var);
            }
        }
    }

    public final void Q(boolean z) {
        if (z) {
            this.y--;
        }
        while (this.y < 4) {
            LinkedList linkedList = this.o;
            if (linkedList.isEmpty()) {
                return;
            }
            try {
                ((mt5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                this.y++;
            } catch (Throwable unused) {
                Q(false);
            }
        }
    }

    public final void R(boolean z) {
        if (z) {
            this.x--;
        }
        while (this.x < 4) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                return;
            }
            ut5 ut5Var = (ut5) linkedList.poll();
            if (ut5Var != null) {
                ut5Var.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                this.x++;
            }
        }
    }

    public final void a(String str, wyf wyfVar) {
        if (str == null || wyfVar == null) {
            return;
        }
        this.A.put(str, wyfVar);
    }

    public final void c(String str) {
        HashMap hashMap = this.C;
        qt5 qt5Var = (qt5) hashMap.get(str);
        if (qt5Var != null) {
            qt5Var.cancel(true);
            hashMap.remove(str);
            this.B.remove(qt5Var);
        }
        Runnable runnable = (Runnable) this.D.get(str);
        if (runnable != null) {
            nm.r(runnable);
        }
        nm.h3(new lg4((Object) this, (Object) null, 0, (byte) 4));
    }

    public final void d(ImageReceiver imageReceiver, boolean z) {
        ArrayList arrayList = imageReceiver.z1;
        HashMap hashMap = fzf.f;
        if (hashMap != null) {
            Iterator it = hashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                ArrayList arrayList2 = (ArrayList) entry.getValue();
                int i = 0;
                while (true) {
                    if (i >= arrayList2.size()) {
                        break;
                    }
                    if (((Pair) arrayList2.get(i)).first == imageReceiver) {
                        arrayList2.remove(i);
                        break;
                    }
                    i++;
                }
                if (arrayList2.isEmpty()) {
                    fzf.f.remove(str);
                    break;
                }
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        js3 js3Var = this.s;
        if (!isEmpty) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                js3Var.a((Runnable) arrayList.get(i2));
            }
            arrayList.clear();
        }
        arrayList.add(null);
        js3Var.b(new lh7((Object) this, z, (Object) imageReceiver, (byte) 25));
    }

    public final void e(Runnable runnable) {
        ((ms3) this.p.b).execute(new va5(this, runnable, (byte) 16));
    }

    public final void f() {
        this.b.w(-1, null);
        this.c.w(-1, null);
        this.e.w(-1, null);
    }

    public final void g(final ImageReceiver imageReceiver, final String str, final String str2, final String str3, final au5 au5Var, final String str4, final long j, final int i, final int i2, final int i3, final int i4) {
        if (str2 == null || str == null || au5Var == null) {
            return;
        }
        int z = imageReceiver.z(i2);
        if (z == 0) {
            z = this.G;
            if (i2 == 1) {
                imageReceiver.d0 = z;
            } else if (i2 == 3) {
                imageReceiver.m0 = z;
            } else {
                imageReceiver.V = z;
            }
            int i5 = z + 1;
            this.G = i5;
            if (i5 == Integer.MAX_VALUE) {
                this.G = 0;
            }
        }
        final int i6 = z;
        final boolean z2 = imageReceiver.J0;
        final Object obj = imageReceiver.h;
        final TLRPC.Document document = imageReceiver.L0;
        final boolean z3 = imageReceiver.K0;
        final int i7 = imageReceiver.d;
        final boolean z4 = i2 == 0 && imageReceiver.M0;
        Runnable runnable = new Runnable() { // from class: ft5
            /* JADX WARN: Code restructure failed: missing block: B:100:0x0611, code lost:
            
                if (r13.equals(r7) != false) goto L298;
             */
            /* JADX WARN: Code restructure failed: missing block: B:102:0x0617, code lost:
            
                if (zt5.E(r7) == false) goto L299;
             */
            /* JADX WARN: Code restructure failed: missing block: B:103:0x0620, code lost:
            
                r0 = r4;
                r1 = r32;
                r3 = r33;
             */
            /* JADX WARN: Code restructure failed: missing block: B:166:0x0619, code lost:
            
                r0 = r4;
                r1 = r32;
                r3 = r33;
                r15 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:167:0x0604, code lost:
            
                r0 = false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:173:0x05f3, code lost:
            
                if (zt5.E(r7) != false) goto L286;
             */
            /* JADX WARN: Code restructure failed: missing block: B:267:0x056d, code lost:
            
                if (r1.equals(r7) != false) goto L262;
             */
            /* JADX WARN: Code restructure failed: missing block: B:273:0x057a, code lost:
            
                if (r15.exists() == false) goto L269;
             */
            /* JADX WARN: Code restructure failed: missing block: B:92:0x05f5, code lost:
            
                r6.l = 2;
                r6.k = r2;
             */
            /* JADX WARN: Code restructure failed: missing block: B:93:0x05fa, code lost:
            
                if (r7 == null) goto L291;
             */
            /* JADX WARN: Code restructure failed: missing block: B:95:0x0600, code lost:
            
                if (r7.endsWith("pframe") == false) goto L291;
             */
            /* JADX WARN: Code restructure failed: missing block: B:96:0x0602, code lost:
            
                r0 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:97:0x0605, code lost:
            
                r6.c = r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:98:0x060b, code lost:
            
                if ("g".equals(r7) != false) goto L298;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0657  */
            /* JADX WARN: Removed duplicated region for block: B:109:0x065c  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x067f A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:13:0x00be A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:159:0x078e  */
            /* JADX WARN: Removed duplicated region for block: B:161:0x0796  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x00cc A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:279:0x0626  */
            /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:311:0x0223  */
            /* JADX WARN: Removed duplicated region for block: B:315:0x0233  */
            /* JADX WARN: Removed duplicated region for block: B:317:0x0237  */
            /* JADX WARN: Removed duplicated region for block: B:330:0x028b  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x02b7  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x0347  */
            /* JADX WARN: Type inference failed for: r3v16, types: [ns3] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z5;
                long j2;
                boolean z6;
                String str5;
                String str6;
                String str7;
                byte b;
                int i8;
                String str8;
                Object obj2;
                String str9;
                File file;
                boolean z7;
                boolean z8;
                String str10;
                int i9;
                TLRPC.Document document2;
                File file2;
                File file3;
                boolean z9;
                File file4;
                String str11;
                zt5 zt5Var;
                byte b2;
                ImageReceiver imageReceiver2;
                String str12;
                int i10;
                String str13;
                long j3;
                File file5;
                boolean z10;
                byte b3;
                byte b4;
                String str14;
                String str15;
                boolean z11;
                File file6;
                long j4;
                String str16;
                int i11;
                String str17;
                String str18;
                File file7;
                File file8;
                nt5 nt5Var;
                zt5 zt5Var2 = zt5.this;
                byte b5 = i3;
                String str19 = str2;
                String str20 = str;
                int i12 = i6;
                ImageReceiver imageReceiver3 = imageReceiver;
                int i13 = i4;
                String str21 = str4;
                byte b6 = i2;
                au5 au5Var2 = au5Var;
                boolean z12 = z4;
                Object obj3 = obj;
                int i14 = i7;
                TLRPC.Document document3 = document;
                boolean z13 = z2;
                boolean z14 = z3;
                String str22 = str3;
                int i15 = i;
                long j5 = j;
                if (b5 != 2) {
                    nt5 nt5Var2 = (nt5) zt5Var2.g.get(str19);
                    z5 = z13;
                    nt5 nt5Var3 = (nt5) zt5Var2.i.get(str20);
                    nt5 nt5Var4 = (nt5) zt5Var2.k.get(i12);
                    if (nt5Var4 != null) {
                        j2 = j5;
                        if (nt5Var4 == nt5Var3) {
                            int indexOf = nt5Var4.v.indexOf(imageReceiver3);
                            if (indexOf != -1) {
                                nt5Var4.w.set(indexOf, Integer.valueOf(i13));
                            }
                        } else if (nt5Var4 != nt5Var2) {
                            nt5Var = nt5Var2;
                            nt5Var4.b(imageReceiver3);
                        } else if (nt5Var3 == null) {
                            ArrayList arrayList = nt5Var4.v;
                            nt5Var = nt5Var2;
                            int indexOf2 = arrayList.indexOf(imageReceiver3);
                            if (indexOf2 != -1 && (((Integer) nt5Var4.z.get(indexOf2)).intValue() == b6 || (indexOf2 = arrayList.subList(indexOf2 + 1, arrayList.size()).indexOf(imageReceiver3)) != -1)) {
                                nt5Var4.w.set(indexOf2, Integer.valueOf(i13));
                                nt5Var4.x.set(indexOf2, str20);
                                nt5Var4.y.set(indexOf2, str21);
                            }
                            z6 = true;
                            if (!z6 || nt5Var3 == null) {
                                i13 = i13;
                            } else {
                                i13 = i13;
                                nt5Var3.a(imageReceiver3, str20, str21, b6, i13);
                                z6 = true;
                            }
                            if (!z6 && nt5Var != null) {
                                nt5Var.a(imageReceiver3, str20, str21, b6, i13);
                                z6 = true;
                            }
                        }
                        nt5Var = nt5Var2;
                        z6 = true;
                        if (z6) {
                        }
                        i13 = i13;
                        if (!z6) {
                            nt5Var.a(imageReceiver3, str20, str21, b6, i13);
                            z6 = true;
                        }
                    } else {
                        nt5Var = nt5Var2;
                        j2 = j5;
                    }
                    z6 = false;
                    if (z6) {
                    }
                    i13 = i13;
                    if (!z6) {
                    }
                } else {
                    z5 = z13;
                    j2 = j5;
                    z6 = false;
                }
                if (z6) {
                    return;
                }
                String str23 = au5Var2.g;
                if (str23 != null) {
                    if (str23.startsWith("http") || str23.startsWith("athumb")) {
                        z7 = false;
                        file = null;
                    } else if (str23.startsWith("thumb://")) {
                        int indexOf3 = str23.indexOf(":", 8);
                        if (indexOf3 >= 0) {
                            file = new File(str23.substring(indexOf3 + 1));
                            z7 = true;
                        }
                        file = null;
                        z7 = true;
                    } else {
                        if (str23.startsWith("vthumb://")) {
                            int indexOf4 = str23.indexOf(":", 9);
                            if (indexOf4 >= 0) {
                                file = new File(str23.substring(indexOf4 + 1));
                            }
                            file = null;
                        } else {
                            file = new File(str23);
                        }
                        z7 = true;
                    }
                    str5 = str19;
                    str6 = "_";
                    str7 = str20;
                    b = b6;
                    i8 = i13;
                    str8 = str22;
                    obj2 = obj3;
                    str9 = "athumb";
                } else if (b5 == 0 && z12) {
                    if (obj3 instanceof dc7) {
                        dc7 dc7Var = (dc7) obj3;
                        TLRPC.Document I0 = dc7Var.I0();
                        i8 = i13;
                        String str24 = dc7Var.k.attachPath;
                        pg4.I(i14);
                        str9 = "athumb";
                        file2 = pg4.P(dc7Var.k, false, true);
                        str10 = str24;
                        i9 = dc7.Z4(dc7Var.k) ? 2 : dc7.f5(dc7Var.k) ? 1 : dc7.s1(dc7Var.k) instanceof TLRPC.TL_messageMediaDocument ? 3 : dc7.s1(dc7Var.k) instanceof TLRPC.TL_messageMediaPhoto ? 0 : 4;
                        document2 = I0;
                        z8 = false;
                    } else {
                        i8 = i13;
                        str9 = "athumb";
                        if (document3 != null) {
                            pg4.I(i14);
                            File M2 = pg4.M(document3, null, true, true);
                            int i16 = dc7.Y4(document3) ? 2 : 3;
                            document2 = document3;
                            file2 = M2;
                            z8 = true;
                            i9 = i16;
                            str10 = null;
                        } else {
                            z8 = false;
                            str10 = null;
                            i9 = 0;
                            document2 = null;
                            file2 = null;
                        }
                    }
                    if (document2 != null) {
                        if (z5) {
                            obj2 = obj3;
                            str7 = str20;
                            File B = pg4.B(4);
                            b = b6;
                            str5 = str19;
                            StringBuilder sb = new StringBuilder("q_");
                            sb.append(document2.dc_id);
                            sb.append("_");
                            str6 = "_";
                            str8 = str22;
                            file3 = new File(B, zt6.r(sb, document2.id, ".jpg"));
                            if (file3.exists()) {
                                z9 = true;
                                if (!TextUtils.isEmpty(str10)) {
                                    File file9 = new File(str10);
                                    if (file9.exists()) {
                                        file4 = file9;
                                        if (file4 == null) {
                                            file4 = file2;
                                        }
                                        if (file3 == null) {
                                            String t = pg4.t(null, document2);
                                            xt5 xt5Var = (xt5) zt5Var2.l.get(t);
                                            if (xt5Var == null) {
                                                xt5Var = new xt5();
                                                xt5Var.c = new ArrayList();
                                                xt5Var.d = new ArrayList();
                                                xt5Var.a = document2;
                                                xt5Var.b = str21;
                                                xt5Var.e = z8;
                                                zt5Var2.l.put(t, xt5Var);
                                            }
                                            if (!xt5Var.c.contains(imageReceiver3)) {
                                                xt5Var.c.add(imageReceiver3);
                                                xt5Var.d.add(Integer.valueOf(i8));
                                            }
                                            zt5Var2.m.put(i12, t);
                                            if (file4.exists() && z14) {
                                                zt5Var2.r(i9, file4, xt5Var);
                                                return;
                                            }
                                            return;
                                        }
                                        file = file3;
                                        z7 = true;
                                        if (b5 != 2) {
                                            return;
                                        }
                                        boolean z15 = au5Var2.c != null;
                                        nt5 nt5Var5 = new nt5(zt5Var2);
                                        nt5Var5.a = imageReceiver3.w != 0;
                                        if (!z12) {
                                            byte b7 = 2;
                                            if (au5Var2.p == 2) {
                                                str11 = str8;
                                            } else if (dc7.F3(au5Var2.v) || dc7.G3(au5Var2.i, false) || dc7.v4(au5Var2.i) || dc7.b5(au5Var2.i)) {
                                                str11 = str8;
                                                b7 = 2;
                                            } else {
                                                String str25 = au5Var2.g;
                                                if (str25 != null && !str25.startsWith("vthumb") && !str25.startsWith("thumb")) {
                                                    String x = zt5.x(str25, "jpg");
                                                    if (x.equalsIgnoreCase("webm") || x.equalsIgnoreCase("mp4") || x.equalsIgnoreCase("gif")) {
                                                        str11 = str8;
                                                        nt5Var5.l = (byte) 2;
                                                    } else {
                                                        str11 = str8;
                                                        if ("tgs".equals(str11)) {
                                                            nt5Var5.l = (byte) 1;
                                                        }
                                                    }
                                                    if (file == null) {
                                                        TLRPC.PhotoSize photoSize = au5Var2.k;
                                                        j3 = 0;
                                                        if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
                                                            zt5Var = zt5Var2;
                                                            b2 = b5;
                                                            imageReceiver2 = imageReceiver3;
                                                            str14 = "gl";
                                                            str12 = str11;
                                                            i10 = i15;
                                                            str13 = str5;
                                                            str15 = str6;
                                                            z11 = z9;
                                                            file6 = file;
                                                            j4 = 0;
                                                            z10 = true;
                                                        } else {
                                                            n8a n8aVar = au5Var2.h;
                                                            if (n8aVar != null) {
                                                                nt5Var5.h = n8aVar;
                                                                boolean z16 = n8aVar.b.dc_id == Integer.MIN_VALUE;
                                                                str13 = str5;
                                                                zt5Var = zt5Var2;
                                                                b2 = b5;
                                                                z11 = z9;
                                                                imageReceiver2 = imageReceiver3;
                                                                str14 = "gl";
                                                                str12 = str11;
                                                                file6 = new File(pg4.B(4), str13);
                                                                j4 = 0;
                                                                i10 = i15;
                                                                str15 = str6;
                                                                z10 = z16;
                                                            } else {
                                                                str13 = str5;
                                                                boolean z17 = z7;
                                                                b2 = b5;
                                                                z11 = z9;
                                                                if ("g".equals(str21) || "gl".equals(str21) || zt5.E(str21) || (i15 == 0 && j2 > 0 && au5Var2.g == null && !z15)) {
                                                                    imageReceiver2 = imageReceiver3;
                                                                    TLRPC.Document document4 = au5Var2.i;
                                                                    if (document4 != null) {
                                                                        if (document4 instanceof TLRPC.TL_documentEncrypted) {
                                                                            zt5Var = zt5Var2;
                                                                            file7 = new File(pg4.B(4), str13);
                                                                        } else {
                                                                            zt5Var = zt5Var2;
                                                                            file7 = dc7.Y4(document4) ? new File(pg4.B(2), str13) : new File(pg4.B(3), str13);
                                                                        }
                                                                        if ((zt5.E(str21) || "g".equals(str21) || "gl".equals(str21)) && !file7.exists()) {
                                                                            File B2 = pg4.B(4);
                                                                            str12 = str11;
                                                                            StringBuilder sb2 = new StringBuilder();
                                                                            str14 = "gl";
                                                                            sb2.append(document4.dc_id);
                                                                            str15 = str6;
                                                                            sb2.append(str15);
                                                                            str17 = str21;
                                                                            i11 = i15;
                                                                            file8 = new File(B2, zt6.r(sb2, document4.id, ".temp"));
                                                                        } else {
                                                                            i11 = i15;
                                                                            str14 = "gl";
                                                                            str12 = str11;
                                                                            str15 = str6;
                                                                            str17 = str21;
                                                                            file8 = file7;
                                                                        }
                                                                        if (document4 instanceof at3) {
                                                                            if (((at3) document4).b == null) {
                                                                                z17 = true;
                                                                            }
                                                                            nt5Var5.l = (byte) 5;
                                                                        } else if ("application/x-tgsdice".equals(au5Var2.i.mime_type)) {
                                                                            nt5Var5.l = (byte) 1;
                                                                            z17 = true;
                                                                        } else if ("application/x-tgsticker".equals(document4.mime_type)) {
                                                                            nt5Var5.l = (byte) 1;
                                                                        } else if ("application/x-tgwallpattern".equals(document4.mime_type)) {
                                                                            nt5Var5.l = (byte) 3;
                                                                        } else if (pg4.D(au5Var2.i).endsWith(".svg")) {
                                                                            nt5Var5.l = (byte) 3;
                                                                        }
                                                                        j4 = document4.size;
                                                                        file6 = file8;
                                                                    } else {
                                                                        zt5Var = zt5Var2;
                                                                        i11 = i15;
                                                                        str14 = "gl";
                                                                        str12 = str11;
                                                                        str15 = str6;
                                                                        str17 = str21;
                                                                        if (au5Var2.v != null) {
                                                                            file6 = new File(pg4.B(3), str13);
                                                                            j4 = 0;
                                                                        } else {
                                                                            i10 = i11;
                                                                            File file10 = i10 == 1 ? new File(pg4.B(4), str13) : new File(pg4.B(0), str13);
                                                                            str21 = str17;
                                                                            if (zt5.E(str17)) {
                                                                                str18 = str14;
                                                                            } else {
                                                                                if ("g".equals(str21)) {
                                                                                    str18 = str14;
                                                                                } else {
                                                                                    str18 = str14;
                                                                                }
                                                                                if (au5Var2.f != null) {
                                                                                }
                                                                                str14 = str18;
                                                                                file6 = file10;
                                                                                j4 = 0;
                                                                                z10 = z17;
                                                                            }
                                                                            File B3 = pg4.B(4);
                                                                            StringBuilder sb3 = new StringBuilder();
                                                                            str14 = str18;
                                                                            sb3.append(au5Var2.f.volume_id);
                                                                            sb3.append(str15);
                                                                            file10 = new File(B3, mob.k(sb3, au5Var2.f.local_id, ".temp"));
                                                                            file6 = file10;
                                                                            j4 = 0;
                                                                            z10 = z17;
                                                                        }
                                                                    }
                                                                    z10 = z17;
                                                                    str21 = str17;
                                                                    i10 = i11;
                                                                } else {
                                                                    file6 = new File(pg4.B(4), str13);
                                                                    if (file6.exists()) {
                                                                        imageReceiver2 = imageReceiver3;
                                                                        i10 = i15;
                                                                        z11 = true;
                                                                    } else {
                                                                        i10 = i15;
                                                                        if (i10 == 2) {
                                                                            imageReceiver2 = imageReceiver3;
                                                                            file6 = new File(pg4.B(4), sh4.q(str13, ".enc"));
                                                                        } else {
                                                                            imageReceiver2 = imageReceiver3;
                                                                        }
                                                                    }
                                                                    TLRPC.Document document5 = au5Var2.i;
                                                                    if (document5 != null) {
                                                                        if (document5 instanceof at3) {
                                                                            if (((at3) document5).b == null) {
                                                                                z17 = true;
                                                                            }
                                                                            nt5Var5.l = (byte) 5;
                                                                        } else if ("application/x-tgsdice".equals(document5.mime_type)) {
                                                                            nt5Var5.l = (byte) 1;
                                                                            zt5Var = zt5Var2;
                                                                            z10 = true;
                                                                            str14 = "gl";
                                                                            str12 = str11;
                                                                            j4 = 0;
                                                                            str15 = str6;
                                                                        } else if ("application/x-tgsticker".equals(au5Var2.i.mime_type)) {
                                                                            nt5Var5.l = (byte) 1;
                                                                        } else if ("application/x-tgwallpattern".equals(au5Var2.i.mime_type)) {
                                                                            nt5Var5.l = (byte) 3;
                                                                        } else if (pg4.D(au5Var2.i).endsWith(".svg")) {
                                                                            nt5Var5.l = (byte) 3;
                                                                        }
                                                                    }
                                                                    zt5Var = zt5Var2;
                                                                    str14 = "gl";
                                                                    str12 = str11;
                                                                    j4 = 0;
                                                                    z10 = z17;
                                                                    str15 = str6;
                                                                }
                                                            }
                                                        }
                                                        if (str21 != null) {
                                                            String[] split = str21.split(str15);
                                                            int i17 = 0;
                                                            while (i17 < split.length) {
                                                                if (!"g".equals(split[i17])) {
                                                                    str16 = str14;
                                                                    if (str16.equals(split[i17]) || "pframe".equals(split[i17])) {
                                                                        break;
                                                                    }
                                                                    i17++;
                                                                    str14 = str16;
                                                                } else {
                                                                    str16 = str14;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        str16 = str14;
                                                    } else {
                                                        boolean z18 = z7;
                                                        zt5Var = zt5Var2;
                                                        b2 = b5;
                                                        imageReceiver2 = imageReceiver3;
                                                        str12 = str11;
                                                        i10 = i15;
                                                        str13 = str5;
                                                        j3 = 0;
                                                        file5 = file;
                                                        z10 = z18;
                                                        b3 = b;
                                                    }
                                                    nt5Var5.m = b3;
                                                    String str26 = str7;
                                                    nt5Var5.d = str26;
                                                    nt5Var5.n = i10;
                                                    nt5Var5.f = str21;
                                                    nt5Var5.i = au5Var2;
                                                    String str27 = str12;
                                                    nt5Var5.g = str27;
                                                    nt5Var5.o = i14;
                                                    Object obj4 = obj2;
                                                    nt5Var5.j = obj4;
                                                    b4 = au5Var2.p;
                                                    if (b4 != 0) {
                                                        nt5Var5.l = b4;
                                                    }
                                                    if (i10 == 2) {
                                                        Pattern pattern = pg4.M;
                                                        nt5Var5.r = new File(a.b.getCacheDir(), sh4.q(str13, ".enc.key"));
                                                    }
                                                    int i18 = i10;
                                                    ImageReceiver imageReceiver4 = imageReceiver2;
                                                    nt5Var5.a(imageReceiver4, str26, str21, b3, i8);
                                                    if (!z10 || z9 || file5.exists()) {
                                                        zt5 zt5Var3 = zt5Var;
                                                        nt5Var5.p = file5;
                                                        nt5Var5.i = au5Var2;
                                                        nt5Var5.u = new ot5(zt5Var3, nt5Var5);
                                                        zt5Var3.i.put(str26, nt5Var5);
                                                        zt5Var3.j.add(zt5.j(str26));
                                                        if (b2 != 0) {
                                                            zt5Var3.q.b(nt5Var5.u);
                                                            return;
                                                        }
                                                        py2 py2Var = zt5Var3.p;
                                                        ot5 ot5Var = nt5Var5.u;
                                                        boolean z19 = nt5Var5.a;
                                                        if (!z19) {
                                                            py2Var.getClass();
                                                            ot5Var = new ns3(z19 ? 1 : 0, ot5Var);
                                                        }
                                                        ((ms3) py2Var.b).execute(ot5Var);
                                                        nt5Var5.b = ot5Var;
                                                        return;
                                                    }
                                                    nt5Var5.e = str13;
                                                    zt5 zt5Var4 = zt5Var;
                                                    zt5Var4.g.put(str13, nt5Var5);
                                                    if (nt5Var5.c) {
                                                        zt5Var4.h.put(str13, nt5Var5);
                                                    }
                                                    String str28 = au5Var2.g;
                                                    if (str28 != null) {
                                                        nt5Var5.q = new File(pg4.B(4), sh4.q(Utilities.a(str28), "_temp.jpg"));
                                                        nt5Var5.p = file5;
                                                        if (au5Var2.g.startsWith(str9)) {
                                                            mt5 mt5Var = new mt5(zt5Var4, nt5Var5);
                                                            nt5Var5.s = mt5Var;
                                                            zt5Var4.o.add(mt5Var);
                                                            zt5Var4.Q(false);
                                                            return;
                                                        }
                                                        ut5 ut5Var = new ut5(zt5Var4, nt5Var5, j2);
                                                        nt5Var5.t = ut5Var;
                                                        zt5Var4.n.add(ut5Var);
                                                        zt5Var4.R(false);
                                                        return;
                                                    }
                                                    long j6 = j2;
                                                    byte b8 = b2 != 0 ? (byte) 3 : imageReceiver4.w;
                                                    if (au5Var2.f != null) {
                                                        pg4.I(i14).Y(au5Var2, obj4, str27, b8, (i18 != 0 || (j6 > j3 && au5Var2.c == null)) ? i18 : 1);
                                                    } else {
                                                        byte b9 = b8;
                                                        if (au5Var2.i != null) {
                                                            pg4.I(i14).a0(au5Var2.i, obj4, b9, i18);
                                                        } else if (au5Var2.h != null) {
                                                            pg4 I2 = pg4.I(i14);
                                                            n8a n8aVar2 = au5Var2.h;
                                                            if (n8aVar2 != null) {
                                                                I2.Z(null, n8aVar2, null, null, null, null, null, 0L, b9, 1);
                                                            }
                                                        } else if (au5Var2.v != null) {
                                                            pg4.I(i14).Z(null, null, au5Var2.v, null, null, null, null, 0L, b9, i18);
                                                        }
                                                    }
                                                    if (imageReceiver4.r) {
                                                        zt5Var4.w.put(nt5Var5.d, 0);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                            nt5Var5.l = b7;
                                            if (file == null) {
                                            }
                                            nt5Var5.m = b3;
                                            String str262 = str7;
                                            nt5Var5.d = str262;
                                            nt5Var5.n = i10;
                                            nt5Var5.f = str21;
                                            nt5Var5.i = au5Var2;
                                            String str272 = str12;
                                            nt5Var5.g = str272;
                                            nt5Var5.o = i14;
                                            Object obj42 = obj2;
                                            nt5Var5.j = obj42;
                                            b4 = au5Var2.p;
                                            if (b4 != 0) {
                                            }
                                            if (i10 == 2) {
                                            }
                                            int i182 = i10;
                                            ImageReceiver imageReceiver42 = imageReceiver2;
                                            nt5Var5.a(imageReceiver42, str262, str21, b3, i8);
                                            if (z10) {
                                            }
                                            zt5 zt5Var32 = zt5Var;
                                            nt5Var5.p = file5;
                                            nt5Var5.i = au5Var2;
                                            nt5Var5.u = new ot5(zt5Var32, nt5Var5);
                                            zt5Var32.i.put(str262, nt5Var5);
                                            zt5Var32.j.add(zt5.j(str262));
                                            if (b2 != 0) {
                                            }
                                        }
                                        str11 = str8;
                                        if (file == null) {
                                        }
                                        nt5Var5.m = b3;
                                        String str2622 = str7;
                                        nt5Var5.d = str2622;
                                        nt5Var5.n = i10;
                                        nt5Var5.f = str21;
                                        nt5Var5.i = au5Var2;
                                        String str2722 = str12;
                                        nt5Var5.g = str2722;
                                        nt5Var5.o = i14;
                                        Object obj422 = obj2;
                                        nt5Var5.j = obj422;
                                        b4 = au5Var2.p;
                                        if (b4 != 0) {
                                        }
                                        if (i10 == 2) {
                                        }
                                        int i1822 = i10;
                                        ImageReceiver imageReceiver422 = imageReceiver2;
                                        nt5Var5.a(imageReceiver422, str2622, str21, b3, i8);
                                        if (z10) {
                                        }
                                        zt5 zt5Var322 = zt5Var;
                                        nt5Var5.p = file5;
                                        nt5Var5.i = au5Var2;
                                        nt5Var5.u = new ot5(zt5Var322, nt5Var5);
                                        zt5Var322.i.put(str2622, nt5Var5);
                                        zt5Var322.j.add(zt5.j(str2622));
                                        if (b2 != 0) {
                                        }
                                    }
                                }
                                file4 = null;
                                if (file4 == null) {
                                }
                                if (file3 == null) {
                                }
                            }
                        } else {
                            str5 = str19;
                            str6 = "_";
                            str7 = str20;
                            b = b6;
                            str8 = str22;
                            obj2 = obj3;
                        }
                        z9 = false;
                        file3 = null;
                        if (!TextUtils.isEmpty(str10)) {
                        }
                        file4 = null;
                        if (file4 == null) {
                        }
                        if (file3 == null) {
                        }
                    } else {
                        str5 = str19;
                        str6 = "_";
                        str7 = str20;
                        b = b6;
                        str8 = str22;
                        obj2 = obj3;
                        file = null;
                        z7 = true;
                    }
                } else {
                    str5 = str19;
                    str6 = "_";
                    str7 = str20;
                    b = b6;
                    i8 = i13;
                    str8 = str22;
                    obj2 = obj3;
                    str9 = "athumb";
                    file = null;
                    z7 = false;
                }
                z9 = false;
                if (b5 != 2) {
                }
            }
        };
        this.s.c(runnable, imageReceiver.w == 0 ? 0L : 1L);
        imageReceiver.z1.add(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x0153, code lost:
    
        if (r2.canWrite() == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x014d, code lost:
    
        if (r2.mkdirs() != false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03c3 A[Catch: Exception -> 0x03d6, TRY_LEAVE, TryCatch #3 {Exception -> 0x03d6, blocks: (B:97:0x03a6, B:99:0x03b4, B:101:0x03ba, B:103:0x03c3), top: B:96:0x03a6, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0187 A[Catch: Exception -> 0x03f1, TryCatch #6 {Exception -> 0x03f1, blocks: (B:8:0x0047, B:10:0x0053, B:12:0x0061, B:16:0x006e, B:18:0x009c, B:21:0x009f, B:23:0x00ab, B:26:0x00b4, B:28:0x00b7, B:30:0x00bb, B:32:0x00d7, B:36:0x00da, B:198:0x011a, B:44:0x017c, B:46:0x0187, B:49:0x0190, B:51:0x0193, B:53:0x0197, B:55:0x019c, B:56:0x01a1, B:58:0x01a6, B:62:0x01ab, B:63:0x01b0, B:65:0x01b6, B:66:0x01bd, B:68:0x01c4, B:70:0x01cc, B:72:0x01d4, B:75:0x01e0, B:77:0x01eb, B:81:0x01ee, B:168:0x0367, B:170:0x0326, B:172:0x02e5, B:174:0x02a4, B:176:0x0264, B:85:0x036c, B:106:0x03d7, B:108:0x03a3, B:109:0x03e4, B:178:0x0230, B:201:0x0117, B:39:0x0128, B:41:0x0130, B:43:0x0174, B:179:0x013c, B:181:0x0142, B:184:0x014f, B:186:0x0155, B:187:0x0149, B:208:0x03db, B:210:0x03df, B:114:0x01ff, B:116:0x020f, B:118:0x0215, B:120:0x021c, B:97:0x03a6, B:99:0x03b4, B:101:0x03ba, B:103:0x03c3, B:159:0x0329, B:161:0x033b, B:163:0x0342, B:165:0x0351, B:150:0x02e8, B:152:0x02fa, B:154:0x0301, B:156:0x0310, B:141:0x02a7, B:143:0x02b9, B:145:0x02c0, B:147:0x02cf, B:132:0x0267, B:134:0x0279, B:136:0x027f, B:138:0x028e, B:123:0x0233, B:125:0x0243, B:127:0x0249, B:129:0x0250, B:88:0x0372, B:90:0x0380, B:92:0x0386, B:94:0x038f), top: B:7:0x0047, inners: #0, #3, #7, #8, #9, #10, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x038f A[Catch: Exception -> 0x03a2, TRY_LEAVE, TryCatch #12 {Exception -> 0x03a2, blocks: (B:88:0x0372, B:90:0x0380, B:92:0x0386, B:94:0x038f), top: B:87:0x0372, outer: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SparseArray h() {
        File file;
        File file2;
        File file3;
        File file4;
        File[] externalFilesDirs;
        SparseArray sparseArray = new SparseArray();
        File F0 = nm.F0();
        if (!F0.isDirectory()) {
            try {
                F0.mkdirs();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        nm.H(new File(F0, ".nomedia"));
        sparseArray.put(4, F0);
        if (z21.a) {
            ug4.b("cache path = " + F0);
        }
        y69.r(apa.c0, new StringBuilder("selected SD card = "));
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                ArrayList arrayList = null;
                if (!TextUtils.isEmpty(apa.c0)) {
                    ArrayList g1 = nm.g1();
                    int size = g1.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        File file5 = (File) g1.get(i);
                        ug4.b("root dir " + i + " " + file5);
                        if (file5.getAbsolutePath().startsWith(apa.c0)) {
                            externalStorageDirectory = file5;
                            break;
                        }
                        i++;
                    }
                    if (!externalStorageDirectory.getAbsolutePath().startsWith(apa.c0) && (externalFilesDirs = a.b.getExternalFilesDirs(null)) != null) {
                        for (int i2 = 0; i2 < externalFilesDirs.length; i2++) {
                            if (externalFilesDirs[i2] != null) {
                                ug4.b("dirsDebug " + i2 + " " + externalFilesDirs[i2]);
                            }
                        }
                    }
                }
                ug4.b("external storage = " + externalStorageDirectory);
                if (Build.VERSION.SDK_INT >= 30) {
                    try {
                        if (a.b.getExternalMediaDirs().length > 0) {
                            File A = A();
                            try {
                                file = new File(A, "Telegram");
                            } catch (Exception e2) {
                                file = A;
                                e = e2;
                            }
                            try {
                                file.mkdirs();
                            } catch (Exception e3) {
                                e = e3;
                                ug4.g(e, true);
                                file2 = new File(a.b.getExternalFilesDir(null), "Telegram");
                                this.H = file2;
                                file2.mkdirs();
                                if (!this.H.isDirectory()) {
                                }
                                if (this.H.isDirectory()) {
                                }
                                if (file != null) {
                                    try {
                                        file4 = new File(file, "Telegram Images");
                                        file4.mkdir();
                                        if (file4.isDirectory()) {
                                            sparseArray.put(100, file4);
                                            if (z21.a) {
                                            }
                                        }
                                    } catch (Exception e4) {
                                        ug4.g(e4, true);
                                    }
                                    try {
                                        file3 = new File(file, "Telegram Video");
                                        file3.mkdir();
                                        if (file3.isDirectory()) {
                                            sparseArray.put(101, file3);
                                            if (z21.a) {
                                            }
                                        }
                                    } catch (Exception e5) {
                                        ug4.g(e5, true);
                                    }
                                }
                                Utilities.e.b(new ln6((byte) 28));
                                return sparseArray;
                            }
                        } else {
                            file = null;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        file = null;
                    }
                    file2 = new File(a.b.getExternalFilesDir(null), "Telegram");
                    this.H = file2;
                } else {
                    if (TextUtils.isEmpty(apa.c0) || !externalStorageDirectory.getAbsolutePath().startsWith(apa.c0)) {
                        if (externalStorageDirectory.exists()) {
                            if (externalStorageDirectory.isDirectory()) {
                            }
                            ug4.b("can't write to this directory = " + externalStorageDirectory + " use files dir");
                            externalStorageDirectory = a.b.getExternalFilesDir(null);
                        }
                    }
                    file2 = new File(externalStorageDirectory, "Telegram");
                    this.H = file2;
                    file = null;
                }
                file2.mkdirs();
                if (!this.H.isDirectory()) {
                    File[] externalFilesDirs2 = a.b.getExternalFilesDirs(null);
                    if (externalFilesDirs2 != null) {
                        for (int i3 = 0; i3 < externalFilesDirs2.length; i3++) {
                            File file6 = externalFilesDirs2[i3];
                            if (file6 != null) {
                                file6.getAbsolutePath();
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(externalFilesDirs2[i3]);
                            }
                        }
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    if (arrayList.isEmpty()) {
                        arrayList.add(Environment.getExternalStorageDirectory());
                    }
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            break;
                        }
                        File file7 = (File) arrayList.get(i4);
                        if (file7 != null && !TextUtils.isEmpty(apa.c0) && file7.getAbsolutePath().startsWith(apa.c0)) {
                            File file8 = new File(file7, "Telegram");
                            this.H = file8;
                            file8.mkdirs();
                            break;
                        }
                        i4++;
                    }
                }
                if (this.H.isDirectory()) {
                    try {
                        File file9 = new File(this.H, "Telegram Images");
                        file9.mkdir();
                        if (file9.isDirectory() && b(F0, file9, 0)) {
                            sparseArray.put(0, file9);
                            if (z21.a) {
                                ug4.b("image path = " + file9);
                            }
                        }
                    } catch (Exception e7) {
                        ug4.g(e7, true);
                    }
                    try {
                        File file10 = new File(this.H, "Telegram Video");
                        file10.mkdir();
                        if (file10.isDirectory() && b(F0, file10, 2)) {
                            sparseArray.put(2, file10);
                            if (z21.a) {
                                ug4.b("video path = " + file10);
                            }
                        }
                    } catch (Exception e8) {
                        ug4.g(e8, true);
                    }
                    try {
                        File file11 = new File(this.H, "Telegram Audio");
                        file11.mkdir();
                        if (file11.isDirectory() && b(F0, file11, 1)) {
                            nm.H(new File(file11, ".nomedia"));
                            sparseArray.put(1, file11);
                            if (z21.a) {
                                ug4.b("audio path = " + file11);
                            }
                        }
                    } catch (Exception e9) {
                        ug4.g(e9, true);
                    }
                    try {
                        File file12 = new File(this.H, "Telegram Documents");
                        file12.mkdir();
                        if (file12.isDirectory() && b(F0, file12, 3)) {
                            nm.H(new File(file12, ".nomedia"));
                            sparseArray.put(3, file12);
                            if (z21.a) {
                                ug4.b("documents path = " + file12);
                            }
                        }
                    } catch (Exception e10) {
                        ug4.g(e10, true);
                    }
                    try {
                        File file13 = new File(this.H, "Telegram Files");
                        file13.mkdir();
                        if (file13.isDirectory() && b(F0, file13, 5)) {
                            nm.H(new File(file13, ".nomedia"));
                            sparseArray.put(5, file13);
                            if (z21.a) {
                                ug4.b("files path = " + file13);
                            }
                        }
                    } catch (Exception e11) {
                        ug4.g(e11, true);
                    }
                    try {
                        File file14 = new File(this.H, "Telegram Stories");
                        file14.mkdir();
                        if (file14.isDirectory() && b(F0, file14, 6)) {
                            nm.H(new File(file14, ".nomedia"));
                            sparseArray.put(6, file14);
                            if (z21.a) {
                                ug4.b("stories path = " + file14);
                            }
                        }
                    } catch (Exception e12) {
                        ug4.g(e12, true);
                    }
                }
                if (file != null && file.isDirectory()) {
                    file4 = new File(file, "Telegram Images");
                    file4.mkdir();
                    if (file4.isDirectory() && b(F0, file4, 0)) {
                        sparseArray.put(100, file4);
                        if (z21.a) {
                            ug4.b("image path = " + file4);
                        }
                    }
                    file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (file3.isDirectory() && b(F0, file3, 2)) {
                        sparseArray.put(101, file3);
                        if (z21.a) {
                            ug4.b("video path = " + file3);
                        }
                    }
                }
            } else if (z21.a) {
                ug4.b("this Android can't rename files");
            }
            Utilities.e.b(new ln6((byte) 28));
        } catch (Exception e13) {
            ug4.g(e13, true);
        }
        return sparseArray;
    }

    public final boolean l(String str) {
        HashMap hashMap = this.a;
        Integer num = (Integer) hashMap.get(str);
        if (num == null) {
            return true;
        }
        if (num.intValue() == 1) {
            hashMap.remove(str);
            return true;
        }
        hashMap.put(str, Integer.valueOf(num.intValue() - 1));
        return false;
    }

    public final void r(int i, File file, xt5 xt5Var) {
        if ((i == 0 || i == 2 || i == 3) && file != null) {
            if (((yt5) this.v.get(pg4.t(null, xt5Var.a))) == null) {
                this.r.b(new yt5(this, i, file, xt5Var));
            }
        }
    }

    public final Float s(String str) {
        long[] jArr;
        if (str == null || (jArr = (long[]) this.u.get(str)) == null) {
            return null;
        }
        long j = jArr[1];
        return j == 0 ? Float.valueOf(0.0f) : Float.valueOf(Math.min(1.0f, jArr[0] / j));
    }

    public final long[] t(String str) {
        if (str == null) {
            return null;
        }
        return (long[]) this.u.get(str);
    }

    public final BitmapDrawable u(String str) {
        BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e.j(str);
        if (!(bitmapDrawable instanceof rn)) {
            return bitmapDrawable;
        }
        rn rnVar = (rn) bitmapDrawable;
        if (!rnVar.g0 && rnVar.I0 < 15) {
            return bitmapDrawable;
        }
        this.e.r(str);
        return null;
    }

    public final BitmapDrawable v(String str) {
        BitmapDrawable bitmapDrawable = (BitmapDrawable) this.c.j(str);
        if (bitmapDrawable == null) {
            bitmapDrawable = (BitmapDrawable) this.b.j(str);
        }
        if (bitmapDrawable == null) {
            bitmapDrawable = (BitmapDrawable) this.d.j(str);
        }
        return bitmapDrawable == null ? u(str) : bitmapDrawable;
    }

    public final BitmapDrawable y(TLObject tLObject) {
        String str = null;
        if (tLObject == null) {
            return null;
        }
        if (tLObject instanceof TLRPC.FileLocation) {
            TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) tLObject;
            str = fileLocation.volume_id + "_" + fileLocation.local_id;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            str = document.dc_id + "_" + document.id;
        } else if (tLObject instanceof n8a) {
            jpc jpcVar = ((n8a) tLObject).b;
            str = jpcVar.dc_id + "_" + jpcVar.id;
        } else if (tLObject instanceof wyf) {
            str = Utilities.a(((wyf) tLObject).a);
        }
        return v(str + "@50_50");
    }
}
