// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vqb {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public long C;
    public CharSequence C0;
    public long D;
    public float E;
    public osb E0;
    public long H;
    public boolean H0;
    public long I;
    public long J;
    public long J0;
    public boolean K;
    public File L;
    public TLRPC.InputMedia L0;
    public boolean M;
    public Bitmap M0;
    public String N;
    public File N0;
    public Bitmap O;
    public File O0;
    public File P0;
    public int Q;
    public File Q0;
    public int R;
    public File R0;
    public ip2 S;
    public ArrayList T;
    public ArrayList T0;
    public ArrayList U0;
    public ArrayList V0;
    public File W0;
    public long X;
    public File X0;
    public boolean Y;
    public File Y0;
    public float Z;
    public File Z0;
    public h17 a1;
    public long b;
    public boolean b0;
    public Bitmap b1;
    public boolean c;
    public TLRPC.Document c0;
    public boolean c1;
    public long d;
    public xm7 d0;
    public uqb d1;
    public long e;
    public int f;
    public boolean f0;
    public boolean g;
    public Bitmap g0;
    public boolean h;
    public long h0;
    public boolean j;
    public boolean k;
    public int k0;
    public boolean l;
    public int l0;
    public ArrayList m;
    public x07 m0;
    public boolean n;
    public boolean o;
    public File o0;
    public SpannableStringBuilder p;
    public String p0;
    public TLRPC.Peer q;
    public long q0;
    public int r;
    public long r0;
    public String s;
    public float s0;
    public TLRPC.MessageMedia t;
    public boolean u;
    public ArrayList v;
    public TLRPC.InputPeer v0;
    public boolean w;
    public HashSet w0;
    public TLRPC.TL_error x;
    public Drawable x0;
    public String y;
    public TLRPC.InputDocument z;
    public final int a = aee.w0;
    public double i = -1.0d;
    public float F = 1.0f;
    public float G = 1.0f;
    public float P = 1.0f;
    public boolean U = false;
    public float V = 0.0f;
    public float W = 1.0f;
    public float a0 = 1.0f;
    public long e0 = -1;
    public int i0 = 720;
    public int j0 = 1280;
    public final Matrix n0 = new Matrix();
    public float t0 = 1.0f;
    public float u0 = 1.0f;
    public boolean y0 = fqd.I.o();
    public long z0 = Long.MIN_VALUE;
    public boolean D0 = true;
    public final ArrayList F0 = new ArrayList();
    public boolean G0 = true;
    public int I0 = 86400;
    public String K0 = "";
    public long S0 = 5000;
    public int e1 = 0;

    public static void B(BitmapFactory.Options options, int i) {
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (((i2 * i3) << 3) > maxMemory || Math.max(i2, i3) > 4200 || pwa.o() <= 0) {
            options.inScaled = true;
            options.inDensity = options.outWidth;
            options.inTargetDensity = i;
        }
    }

    public static Boolean C(hh7 hh7Var) {
        TLRPC.Peer peer;
        if (hh7Var != null) {
            int i = hh7Var.K1;
            TLRPC.Message message = hh7Var.k;
            if (message != null) {
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-cm3.n(message.peer_id)));
                if ((O0 == null || !O0.noforwards) && xg2.V(O0)) {
                    return Boolean.FALSE;
                }
                TLRPC.MessageFwdHeader messageFwdHeader = hh7Var.k.fwd_from;
                if (messageFwdHeader != null && (peer = messageFwdHeader.from_id) != null && (messageFwdHeader.flags & 4) != 0) {
                    long n = cm3.n(peer);
                    TLRPC.Chat O02 = wp7.w1(i).O0(Long.valueOf(-n));
                    if (n < 0 && ((O02 == null || !O02.noforwards) && xg2.V(O02))) {
                        return Boolean.TRUE;
                    }
                }
                return null;
            }
        }
        return null;
    }

    public static vqb a(ip2 ip2Var, ArrayList arrayList) {
        vqb vqbVar = new vqb();
        vqbVar.S = ip2Var;
        vqbVar.T = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vqb vqbVar2 = (vqb) obj;
            if (vqbVar2.K) {
                vqbVar.K = true;
                vqbVar2.V = 0.0f;
                vqbVar2.W = Math.min(1.0f, 59000.0f / vqbVar2.h0);
            }
        }
        if (vqbVar.K) {
            vqbVar.k0 = 720;
            vqbVar.l0 = 1280;
            vqbVar.i0 = 720;
            vqbVar.j0 = 1280;
        } else {
            vqbVar.k0 = 1080;
            vqbVar.l0 = 1920;
            vqbVar.i0 = 1080;
            vqbVar.j0 = 1920;
        }
        vqbVar.z();
        return vqbVar;
    }

    public static int d(BitmapFactory.Options options, int i, int i2) {
        double min = (options.outHeight > i2 || options.outWidth > i) ? Math.min((int) Math.ceil(r0 / i2), (int) Math.ceil(r6 / i)) : 1;
        return Math.max(1, (int) Math.pow(min, Math.floor(Math.log(min) / 0.6931471805599453d)));
    }

    public static void j(Canvas canvas, Drawable drawable, int i, int i2) {
        if (drawable == null) {
            return;
        }
        Rect rect = new Rect(drawable.getBounds());
        Drawable.Callback callback = drawable.getCallback();
        drawable.setCallback(null);
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            float width = bitmapDrawable.getBitmap().getWidth();
            float height = bitmapDrawable.getBitmap().getHeight();
            float max = Math.max(i / width, i2 / height);
            drawable.setBounds(0, 0, (int) (width * max), (int) (height * max));
            drawable.draw(canvas);
        } else {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
        }
        drawable.setBounds(rect);
        drawable.setCallback(callback);
    }

    public static String k(File file) {
        String path;
        int lastIndexOf;
        if (file == null || (lastIndexOf = (path = file.getPath()).lastIndexOf(46)) <= 0) {
            return null;
        }
        return path.substring(lastIndexOf + 1);
    }

    public static vqb l(f17 f17Var) {
        int i;
        vqb vqbVar = new vqb();
        vqbVar.L = new File(f17Var.I);
        vqbVar.Q = f17Var.J;
        vqbVar.R = f17Var.K;
        vqbVar.K = !f17Var.d() && f17Var.b;
        vqbVar.N = f17Var.c;
        long j = f17Var.E * 1000;
        vqbVar.h0 = j;
        vqbVar.Z = 0.0f;
        vqbVar.a0 = Math.min(1.0f, 59000.0f / j);
        if (vqbVar.K && vqbVar.N == null) {
            vqbVar.N = "vthumb://" + f17Var.C;
        }
        vqbVar.A0 = f17Var.T;
        vqbVar.B0 = f17Var.U;
        vqbVar.h(vqbVar.L.getAbsolutePath());
        int i2 = f17Var.F;
        if (i2 > 0 && (i = f17Var.G) > 0) {
            vqbVar.k0 = i2;
            vqbVar.l0 = i;
        }
        vqbVar.z();
        return vqbVar;
    }

    public static vqb m(File file, int i) {
        vqb vqbVar = new vqb();
        vqbVar.L = file;
        vqbVar.M = true;
        vqbVar.Q = i;
        vqbVar.R = 0;
        vqbVar.K = false;
        if (file != null) {
            vqbVar.h(file.getAbsolutePath());
        }
        vqbVar.z();
        return vqbVar;
    }

    public static vqb n(File file, TL_stories.StoryItem storyItem) {
        vqb vqbVar = new vqb();
        vqbVar.g = true;
        vqbVar.f = storyItem.id;
        vqbVar.L = file;
        vqbVar.M = false;
        vqbVar.k0 = 720;
        vqbVar.l0 = 1280;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        boolean z = messageMedia instanceof TLRPC.TL_messageMediaPhoto;
        int i = vqbVar.a;
        if (z) {
            vqbVar.K = false;
            if (file != null) {
                vqbVar.h(file.getAbsolutePath());
            }
        } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
            vqbVar.K = true;
            TLRPC.Document document = messageMedia.document;
            if (document != null && document.attributes != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= storyItem.media.document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        vqbVar.k0 = documentAttribute.w;
                        vqbVar.l0 = documentAttribute.h;
                        vqbVar.i = documentAttribute.duration;
                        break;
                    }
                    i2++;
                }
            }
            TLRPC.Document document2 = storyItem.media.document;
            if (document2 != null) {
                String str = storyItem.firstFramePath;
                if (str != null) {
                    vqbVar.N = str;
                } else if (document2.thumbs != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= storyItem.media.document.thumbs.size()) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i3);
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            vqbVar.O = lz5.B(null, photoSize.bytes);
                            break;
                        }
                        gk4.I(i);
                        File M = gk4.M(photoSize, null, true, true);
                        if (M != null && M.exists()) {
                            vqbVar.N = M.getAbsolutePath();
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        ArrayList arrayList = vqbVar.F0;
        arrayList.clear();
        ArrayList<TLRPC.PrivacyRule> arrayList2 = storyItem.privacy;
        wp7 w1 = wp7.w1(i);
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            TLRPC.PrivacyRule privacyRule = arrayList2.get(i4);
            if (privacyRule != null) {
                if (privacyRule instanceof TLRPC.TL_privacyValueAllowAll) {
                    arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowCloseFriends) {
                    arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowCloseFriends());
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowContacts) {
                    arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
                } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowUsers) {
                    TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = (TLRPC.TL_privacyValueDisallowUsers) privacyRule;
                    TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = new TLRPC.TL_inputPrivacyValueDisallowUsers();
                    for (int i5 = 0; i5 < tL_privacyValueDisallowUsers.users.size(); i5++) {
                        Long l = tL_privacyValueDisallowUsers.users.get(i5);
                        l.getClass();
                        TLRPC.InputUser u1 = w1.u1(w1.b2(l));
                        if (!(u1 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueDisallowUsers.users.add(u1);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueDisallowUsers);
                } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = (TLRPC.TL_privacyValueAllowUsers) privacyRule;
                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = new TLRPC.TL_inputPrivacyValueAllowUsers();
                    for (int i6 = 0; i6 < tL_privacyValueAllowUsers.users.size(); i6++) {
                        Long l2 = tL_privacyValueAllowUsers.users.get(i6);
                        l2.getClass();
                        TLRPC.InputUser u12 = w1.u1(w1.b2(l2));
                        if (!(u12 instanceof TLRPC.TL_inputUserEmpty)) {
                            tL_inputPrivacyValueAllowUsers.users.add(u12);
                        }
                    }
                    arrayList3.add(tL_inputPrivacyValueAllowUsers);
                }
            }
        }
        arrayList.addAll(arrayList3);
        vqbVar.I0 = storyItem.expire_date - storyItem.date;
        try {
            CharSequence m = o24.m(new SpannableString(storyItem.caption), fqd.i2.getFontMetricsInt(), true, null, 0);
            hh7.b(m, storyItem.entities, true, false, true, false, 0);
            vqbVar.C0 = hh7.O5(m, storyItem.entities, fqd.i2.getFontMetricsInt(), false);
        } catch (Exception unused) {
        }
        vqbVar.z();
        vqbVar.e(storyItem);
        vqbVar.m = storyItem.media_areas;
        vqbVar.v0 = wp7.w1(i).n1(storyItem.dialogId);
        return vqbVar;
    }

    public static vqb o(File file, String str, long j) {
        vqb vqbVar = new vqb();
        vqbVar.c1 = true;
        vqbVar.L = file;
        vqbVar.M = true;
        vqbVar.Q = 0;
        vqbVar.R = 0;
        vqbVar.K = true;
        vqbVar.h0 = j;
        vqbVar.N = str;
        vqbVar.Z = 0.0f;
        vqbVar.a0 = Math.min(1.0f, 59500.0f / j);
        return vqbVar;
    }

    public static long p(hh7 hh7Var) {
        Boolean C = C(hh7Var);
        if (C == null) {
            return 0L;
        }
        return C.booleanValue() ? cm3.n(hh7Var.k.fwd_from.from_id) : hh7.E0(hh7Var.k);
    }

    public static Bitmap q(tqb tqbVar, int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        if (i3 == 90 || i3 == 270) {
            i4 = i;
            i5 = i2;
        } else {
            i5 = i;
            i4 = i2;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        tqbVar.i(options);
        options.inJustDecodeBounds = false;
        options.inScaled = false;
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
        int i6 = options.outWidth;
        int i7 = options.outHeight;
        boolean z2 = ((double) ((((long) (i6 * i7)) << 2) + (((long) (i5 * i4)) << 2))) * 1.1d <= ((double) maxMemory);
        if (i6 <= i5 && i7 <= i4) {
            return tqbVar.i(options);
        }
        if (z && z2 && pwa.o() >= 1) {
            Bitmap i8 = tqbVar.i(options);
            float max = Math.max(i5 / i8.getWidth(), i4 / i8.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap((int) (i8.getWidth() * max), (int) (i8.getHeight() * max), Bitmap.Config.ARGB_8888);
            Utilities.y(i8, createBitmap);
            return createBitmap;
        }
        options.inScaled = true;
        int i9 = options.outWidth;
        float f = i5 / i9;
        int i10 = options.outHeight;
        if (f > i4 / i10) {
            options.inDensity = i9;
            options.inTargetDensity = i5;
        } else {
            options.inDensity = i10;
            options.inTargetDensity = i4;
        }
        return tqbVar.i(options);
    }

    public static boolean u(TLRPC.Document document, String str) {
        long j;
        if (document != null) {
            if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                if (hh7.U2(document, true)) {
                    RLottieNative a = RLottieNative.a(str, null, null, null, 0, null);
                    if (a != null) {
                        int i = a.a[0];
                        a.d();
                        j = i;
                    } else {
                        j = 0;
                    }
                    if (j > 1) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [org.telegram.tgnet.TLRPC$PhotoSize, org.telegram.tgnet.TLRPC$TL_photoSize_layer127] */
    public static File w(int i, String str) {
        TLRPC.TL_videoSize_layer127 tL_videoSize_layer127;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        tL_fileLocationToBeDeprecated.volume_id = -2147483648L;
        tL_fileLocationToBeDeprecated.dc_id = TLObject.FLAG_31;
        tL_fileLocationToBeDeprecated.local_id = pwa.p();
        tL_fileLocationToBeDeprecated.file_reference = new byte[0];
        if ("mp4".equals(str) || "webm".equals(str)) {
            TLRPC.TL_videoSize_layer127 tL_videoSize_layer1272 = new TLRPC.TL_videoSize_layer127();
            tL_videoSize_layer1272.location = tL_fileLocationToBeDeprecated;
            tL_videoSize_layer127 = tL_videoSize_layer1272;
        } else {
            ?? tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
            tL_photoSize_layer127.location = tL_fileLocationToBeDeprecated;
            tL_videoSize_layer127 = tL_photoSize_layer127;
        }
        gk4.I(i);
        return gk4.M(tL_videoSize_layer127, str, true, true);
    }

    public static vqb x(ArrayList arrayList) {
        hh7 hh7Var;
        int i;
        vqb vqbVar = new vqb();
        vqbVar.u = true;
        vqbVar.v = arrayList;
        vqbVar.i0 = 1080;
        vqbVar.j0 = 1920;
        vqbVar.z0 = p((hh7) arrayList.get(0));
        bie bieVar = new bie();
        bieVar.a = (byte) 6;
        bieVar.c = 0.5f;
        bieVar.d = 0.5f;
        ArrayList arrayList2 = new ArrayList();
        vqbVar.T0 = arrayList2;
        arrayList2.add(bieVar);
        if (arrayList.size() == 1 && (hh7Var = (hh7) arrayList.get(0)) != null && ((i = hh7Var.D) == 8 || i == 3 || i == 5)) {
            TLRPC.Message message = hh7Var.k;
            if (message != null && message.attachPath != null) {
                vqbVar.L = new File(hh7Var.k.attachPath);
            }
            File file = vqbVar.L;
            if (file == null || !file.exists()) {
                gk4.I(vqbVar.a);
                vqbVar.L = gk4.P(hh7Var.k, false, true);
            }
            File file2 = vqbVar.L;
            if (file2 != null && file2.exists()) {
                vqbVar.K = true;
                vqbVar.M = false;
                long P0 = (long) (hh7Var.P0() * 1000.0d);
                vqbVar.h0 = P0;
                vqbVar.Z = 0.0f;
                vqbVar.a0 = Math.min(1.0f, 59500.0f / P0);
                return vqbVar;
            }
            vqbVar.L = null;
        }
        return vqbVar;
    }

    public final void A() {
        if (!this.K || v() || this.g || this.n || this.h0 <= 69000 || !aee.h(this.a).p()) {
            return;
        }
        long j = this.h0 - 59000;
        long min = j > 10000 ? Math.min(59000L, j) + 59000 : 59000L;
        long j2 = this.h0 - min;
        if (j2 > 10000) {
            min += Math.min(59000L, j2);
        }
        this.a0 = Math.min(1.0f, min / this.h0);
    }

    public final boolean D() {
        ArrayList arrayList;
        ArrayList arrayList2;
        hh7 hh7Var;
        TLRPC.Message message;
        ArrayList arrayList3 = this.T0;
        if (!this.K && this.y == null && this.o0 == null && ((arrayList = this.v) == null || arrayList.size() != 1 || (hh7Var = (hh7) this.v.get(0)) == null || (message = hh7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionStarGiftUnique))) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    bie bieVar = (bie) arrayList3.get(i);
                    byte b = bieVar.a;
                    if (b != 0) {
                        if (b == 1 && (arrayList2 = bieVar.k) != null && !arrayList2.isEmpty()) {
                            for (int i2 = 0; i2 < bieVar.k.size(); i2++) {
                                aie aieVar = (aie) bieVar.k.get(i2);
                                if (!u(aieVar.document, aieVar.a)) {
                                }
                            }
                        }
                    } else if (!u(bieVar.B, bieVar.j)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0244 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v48, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap b(float f, Bitmap bitmap) {
        byte b;
        byte b2;
        Bitmap bitmap2;
        float f2;
        Paint paint;
        boolean z;
        Bitmap q;
        Paint paint2;
        Bitmap bitmap3;
        byte b3;
        boolean z2;
        boolean z3;
        Matrix matrix = new Matrix();
        Paint paint3 = new Paint(7);
        int i = (int) (this.i0 * f);
        int i2 = (int) (this.j0 * f);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        final byte b4 = 1;
        if (this.Y0 != null) {
            try {
                Bitmap q2 = q(new tqb(this) { // from class: qqb
                    public final /* synthetic */ vqb b;

                    {
                        this.b = this;
                    }

                    @Override // tqb
                    public final Bitmap i(BitmapFactory.Options options) {
                        byte b5 = b4;
                        vqb vqbVar = this.b;
                        switch (b5) {
                            case 0:
                                return BitmapFactory.decodeFile(vqbVar.R0.getPath(), options);
                            case 1:
                                return BitmapFactory.decodeFile(vqbVar.Y0.getPath(), options);
                            case 2:
                                return BitmapFactory.decodeFile(vqbVar.P0.getPath(), options);
                            default:
                                return BitmapFactory.decodeFile(vqbVar.W0.getPath(), options);
                        }
                    }
                }, i, i2, 0, true);
                canvas.save();
                float width = this.i0 / q2.getWidth();
                canvas.scale(width, width);
                matrix.postScale(f, f);
                canvas.drawBitmap(q2, 0.0f, 0.0f, paint3);
                canvas.restore();
                q2.recycle();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        } else {
            long j = this.z0;
            if (j == Long.MIN_VALUE) {
                Paint paint4 = new Paint(1);
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, canvas.getHeight(), new int[]{this.A0, this.B0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                b = 2;
                b2 = 0;
                canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), paint4);
                matrix.set(this.n0);
                if (bitmap == null) {
                    float width2 = this.k0 / bitmap.getWidth();
                    matrix.preScale(width2, width2);
                    matrix.postScale(f, f);
                    canvas.drawBitmap(bitmap, matrix, paint3);
                    return createBitmap;
                }
                if (v()) {
                    byte b5 = b2;
                    while (b5 < this.T.size()) {
                        vqb vqbVar = (vqb) this.T.get(b5);
                        File file = vqbVar.Z0;
                        if (file == null) {
                            file = vqbVar.L;
                        }
                        if (file != null) {
                            try {
                                z3 = true;
                            } catch (Exception e2) {
                                e = e2;
                                paint2 = paint3;
                                bitmap3 = createBitmap;
                                b3 = b5;
                                z2 = true;
                            }
                            try {
                                Bitmap q3 = q(new sqb(file, b2), i, i2, b2, true);
                                canvas.save();
                                RectF rectF = new RectF();
                                int width3 = q3.getWidth();
                                int height = q3.getHeight();
                                if ((((Integer) an.N0(file).first).intValue() / 90) % 2 == 1) {
                                    width3 = q3.getHeight();
                                    height = q3.getWidth();
                                }
                                hp2 hp2Var = (hp2) this.S.e.get(b5);
                                z2 = true;
                                float f3 = i;
                                bitmap3 = createBitmap;
                                float f4 = i2;
                                try {
                                    b3 = b5;
                                    try {
                                        paint2 = paint3;
                                    } catch (Exception e3) {
                                        e = e3;
                                        paint2 = paint3;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    paint2 = paint3;
                                    b3 = b5;
                                }
                                try {
                                    rectF.set(hp2Var.a(f3), hp2Var.c * (f4 / hp2Var.a.c), hp2Var.b(f3), (f4 / hp2Var.a.c) * (hp2Var.c + 1));
                                    canvas.translate(rectF.centerX(), rectF.centerY());
                                    canvas.clipRect((-rectF.width()) / 2.0f, (-rectF.height()) / 2.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
                                    float max = Math.max(rectF.width() / width3, rectF.height() / height);
                                    canvas.scale(max, max);
                                    canvas.rotate(((Integer) r3.first).intValue());
                                    canvas.translate((-q3.getWidth()) / 2.0f, (-q3.getHeight()) / 2.0f);
                                    canvas.drawBitmap(q3, 0.0f, 0.0f, (Paint) null);
                                    canvas.restore();
                                } catch (Exception e5) {
                                    e = e5;
                                    z3 = z2;
                                    lk4.g(e, z3);
                                    b5 = b3 + 1;
                                    createBitmap = bitmap3;
                                    paint3 = paint2;
                                    b2 = 0;
                                }
                            } catch (Exception e6) {
                                e = e6;
                                paint2 = paint3;
                                bitmap3 = createBitmap;
                                b3 = b5;
                                lk4.g(e, z3);
                                b5 = b3 + 1;
                                createBitmap = bitmap3;
                                paint3 = paint2;
                                b2 = 0;
                            }
                        } else {
                            paint2 = paint3;
                            bitmap3 = createBitmap;
                            b3 = b5;
                        }
                        b5 = b3 + 1;
                        createBitmap = bitmap3;
                        paint3 = paint2;
                        b2 = 0;
                    }
                    bitmap2 = createBitmap;
                    f2 = 0.0f;
                    paint = paint3;
                } else {
                    bitmap2 = createBitmap;
                    f2 = 0.0f;
                    File file2 = this.Z0;
                    if (file2 == null) {
                        file2 = this.L;
                    }
                    if (file2 != null) {
                        try {
                            q = q(new sqb(file2, (byte) 1), i, i2, this.Q, true);
                            float width4 = this.k0 / q.getWidth();
                            matrix.preScale(width4, width4);
                            matrix.postScale(f, f);
                            paint = paint3;
                        } catch (Exception e7) {
                            e = e7;
                            paint = paint3;
                        }
                        try {
                            canvas.drawBitmap(q, matrix, paint);
                            q.recycle();
                        } catch (Exception e8) {
                            e = e8;
                            z = true;
                            lk4.g(e, true);
                            if (this.P0 != null) {
                            }
                            if (this.W0 != null) {
                            }
                            if (this.R0 != null) {
                            }
                        }
                    } else {
                        paint = paint3;
                    }
                }
                z = true;
                if (this.P0 != null) {
                    try {
                        final byte b6 = b;
                        Bitmap q4 = q(new tqb(this) { // from class: qqb
                            public final /* synthetic */ vqb b;

                            {
                                this.b = this;
                            }

                            @Override // tqb
                            public final Bitmap i(BitmapFactory.Options options) {
                                byte b52 = b6;
                                vqb vqbVar2 = this.b;
                                switch (b52) {
                                    case 0:
                                        return BitmapFactory.decodeFile(vqbVar2.R0.getPath(), options);
                                    case 1:
                                        return BitmapFactory.decodeFile(vqbVar2.Y0.getPath(), options);
                                    case 2:
                                        return BitmapFactory.decodeFile(vqbVar2.P0.getPath(), options);
                                    default:
                                        return BitmapFactory.decodeFile(vqbVar2.W0.getPath(), options);
                                }
                            }
                        }, i, i2, 0, z);
                        canvas.save();
                        float width5 = this.i0 / q4.getWidth();
                        canvas.scale(width5, width5);
                        matrix.postScale(f, f);
                        canvas.drawBitmap(q4, f2, f2, paint);
                        canvas.restore();
                        q4.recycle();
                        z = true;
                    } catch (Exception e9) {
                        z = true;
                        lk4.g(e9, true);
                    }
                }
                if (this.W0 != null) {
                    try {
                        final byte b7 = 3;
                        Bitmap q5 = q(new tqb(this) { // from class: qqb
                            public final /* synthetic */ vqb b;

                            {
                                this.b = this;
                            }

                            @Override // tqb
                            public final Bitmap i(BitmapFactory.Options options) {
                                byte b52 = b7;
                                vqb vqbVar2 = this.b;
                                switch (b52) {
                                    case 0:
                                        return BitmapFactory.decodeFile(vqbVar2.R0.getPath(), options);
                                    case 1:
                                        return BitmapFactory.decodeFile(vqbVar2.Y0.getPath(), options);
                                    case 2:
                                        return BitmapFactory.decodeFile(vqbVar2.P0.getPath(), options);
                                    default:
                                        return BitmapFactory.decodeFile(vqbVar2.W0.getPath(), options);
                                }
                            }
                        }, i, i2, 0, z);
                        canvas.save();
                        float width6 = this.i0 / q5.getWidth();
                        canvas.scale(width6, width6);
                        matrix.postScale(f, f);
                        canvas.drawBitmap(q5, f2, f2, paint);
                        canvas.restore();
                        q5.recycle();
                        z = true;
                    } catch (Exception e10) {
                        z = true;
                        lk4.g(e10, true);
                    }
                }
                if (this.R0 != null) {
                    return bitmap2;
                }
                try {
                    final byte b8 = 0;
                    Bitmap q6 = q(new tqb(this) { // from class: qqb
                        public final /* synthetic */ vqb b;

                        {
                            this.b = this;
                        }

                        @Override // tqb
                        public final Bitmap i(BitmapFactory.Options options) {
                            byte b52 = b8;
                            vqb vqbVar2 = this.b;
                            switch (b52) {
                                case 0:
                                    return BitmapFactory.decodeFile(vqbVar2.R0.getPath(), options);
                                case 1:
                                    return BitmapFactory.decodeFile(vqbVar2.Y0.getPath(), options);
                                case 2:
                                    return BitmapFactory.decodeFile(vqbVar2.P0.getPath(), options);
                                default:
                                    return BitmapFactory.decodeFile(vqbVar2.W0.getPath(), options);
                            }
                        }
                    }, i, i2, 0, z);
                    canvas.save();
                    float width7 = this.i0 / q6.getWidth();
                    canvas.scale(width7, width7);
                    matrix.postScale(f, f);
                    canvas.drawBitmap(q6, f2, f2, paint);
                    canvas.restore();
                    q6.recycle();
                    return bitmap2;
                } catch (Exception e11) {
                    lk4.g(e11, true);
                    return bitmap2;
                }
            }
            Drawable drawable = this.x0;
            if (drawable == null) {
                drawable = n29.d(null, this.a, j, this.y0);
            }
            j(canvas, drawable, canvas.getWidth(), canvas.getHeight());
        }
        b = 2;
        b2 = 0;
        matrix.set(this.n0);
        if (bitmap == null) {
        }
    }

    public final void c(File file) {
        Bitmap b = b(1.0f, null);
        Bitmap bitmap = this.b1;
        if (bitmap != null) {
            bitmap.recycle();
            this.b1 = null;
        }
        this.b1 = Bitmap.createScaledBitmap(b, 40, 22, true);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            b.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
            fileOutputStream.close();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        b.recycle();
    }

    public final void e(TL_stories.StoryItem storyItem) {
        if (storyItem == null || storyItem.media == null) {
            return;
        }
        d4d d4dVar = new d4d();
        TLRPC.MessageMedia messageMedia = storyItem.media;
        TLRPC.Photo photo = messageMedia.photo;
        if (photo == null) {
            TLRPC.Document document = messageMedia.document;
            if (document == null || !hh7.h3(document)) {
                return;
            }
            y3c y3cVar = new y3c();
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            y3cVar.id = tL_inputDocument;
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            byte[] bArr = document.file_reference;
            tL_inputDocument.file_reference = bArr;
            if (bArr == null) {
                tL_inputDocument.file_reference = new byte[0];
            }
            d4dVar.media = y3cVar;
        } else {
            if (!photo.has_stickers) {
                return;
            }
            z3c z3cVar = new z3c();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            z3cVar.id = tL_inputPhoto;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            byte[] bArr2 = photo.file_reference;
            tL_inputPhoto.file_reference = bArr2;
            if (bArr2 == null) {
                tL_inputPhoto.file_reference = new byte[0];
            }
            d4dVar.media = z3cVar;
        }
        this.e1 = ConnectionsManager.getInstance(this.a).sendRequest(d4dVar, new rw0((Object) this, (Object) storyItem, (Object) d4dVar, (Object) new sia(this, (byte) 11), (byte) 27));
    }

    public final void f() {
        File file = this.P0;
        if (file != null) {
            file.delete();
            this.P0 = null;
        }
        File file2 = this.Y0;
        if (file2 != null) {
            file2.delete();
            this.Y0 = null;
        }
        File file3 = this.W0;
        if (file3 != null) {
            file3.delete();
            this.W0 = null;
        }
        File file4 = this.X0;
        if (file4 != null) {
            file4.delete();
            this.X0 = null;
        }
        File file5 = this.R0;
        if (file5 != null) {
            file5.delete();
            this.R0 = null;
        }
    }

    public final vqb g() {
        vqb vqbVar = new vqb();
        vqbVar.b = this.b;
        vqbVar.c = this.c;
        vqbVar.d = this.d;
        vqbVar.e = this.e;
        vqbVar.f = this.f;
        vqbVar.g = this.g;
        vqbVar.h = this.h;
        vqbVar.i = this.i;
        vqbVar.j = this.j;
        vqbVar.k = this.k;
        vqbVar.l = this.l;
        vqbVar.m = this.m;
        vqbVar.w = this.w;
        vqbVar.x = this.x;
        vqbVar.y = this.y;
        vqbVar.z = this.z;
        vqbVar.A = this.A;
        vqbVar.B = this.B;
        vqbVar.C = this.C;
        vqbVar.D = this.D;
        vqbVar.E = this.E;
        vqbVar.F = this.F;
        vqbVar.G = this.G;
        vqbVar.H = this.H;
        vqbVar.I = this.I;
        vqbVar.J = this.J;
        vqbVar.K = this.K;
        vqbVar.L = this.L;
        vqbVar.M = this.M;
        boolean z = this.M;
        int i = this.a;
        if (z) {
            File w = w(i, k(this.L));
            vqbVar.L = w;
            an.F(this.L, w);
        }
        vqbVar.N = this.N;
        vqbVar.Y = this.Y;
        vqbVar.Z = this.Z;
        vqbVar.a0 = this.a0;
        vqbVar.h0 = this.h0;
        vqbVar.k0 = this.k0;
        vqbVar.l0 = this.l0;
        vqbVar.i0 = this.i0;
        vqbVar.j0 = this.j0;
        vqbVar.v0 = this.v0;
        vqbVar.R = this.R;
        vqbVar.n0.set(this.n0);
        vqbVar.A0 = this.A0;
        vqbVar.B0 = this.B0;
        vqbVar.C0 = this.C0;
        vqbVar.D0 = this.D0;
        vqbVar.E0 = this.E0;
        ArrayList arrayList = vqbVar.F0;
        arrayList.clear();
        arrayList.addAll(this.F0);
        vqbVar.G0 = this.G0;
        vqbVar.H0 = this.H0;
        vqbVar.I0 = this.I0;
        vqbVar.M0 = this.M0;
        vqbVar.N0 = this.N0;
        vqbVar.w0 = this.w0;
        File file = this.N0;
        if (file != null && file.exists()) {
            File w2 = w(i, k(this.N0));
            vqbVar.N0 = w2;
            an.F(this.N0, w2);
        }
        vqbVar.O0 = this.O0;
        File file2 = this.O0;
        if (file2 != null && file2.exists()) {
            File w3 = w(i, k(this.O0));
            vqbVar.O0 = w3;
            an.F(this.O0, w3);
        }
        vqbVar.P0 = this.P0;
        File file3 = this.P0;
        if (file3 != null && file3.exists()) {
            File w4 = w(i, k(this.P0));
            vqbVar.P0 = w4;
            an.F(this.P0, w4);
        }
        vqbVar.W0 = this.W0;
        File file4 = this.W0;
        if (file4 != null && file4.exists()) {
            File w5 = w(i, k(this.W0));
            vqbVar.W0 = w5;
            an.F(this.W0, w5);
        }
        vqbVar.Y0 = this.Y0;
        File file5 = this.Y0;
        if (file5 != null && file5.exists()) {
            File w6 = w(i, k(this.Y0));
            vqbVar.Y0 = w6;
            an.F(this.Y0, w6);
        }
        vqbVar.Q0 = this.Q0;
        File file6 = this.Q0;
        if (file6 != null && file6.exists()) {
            File w7 = w(i, k(this.Q0));
            vqbVar.Q0 = w7;
            an.F(this.Q0, w7);
        }
        vqbVar.R0 = this.R0;
        File file7 = this.R0;
        if (file7 != null && file7.exists()) {
            File w8 = w(i, k(this.R0));
            vqbVar.R0 = w8;
            an.F(this.R0, w8);
        }
        vqbVar.S0 = this.S0;
        vqbVar.T0 = new ArrayList();
        if (this.T0 != null) {
            for (int i2 = 0; i2 < this.T0.size(); i2++) {
                vqbVar.T0.add(((bie) this.T0.get(i2)).a());
            }
        }
        vqbVar.U0 = this.U0;
        vqbVar.V0 = this.V0;
        vqbVar.Z0 = this.Z0;
        File file8 = this.Z0;
        if (file8 != null && file8.exists()) {
            File w9 = w(i, k(this.Z0));
            vqbVar.Z0 = w9;
            an.F(this.Z0, w9);
        }
        vqbVar.a1 = this.a1;
        vqbVar.b1 = this.b1;
        vqbVar.c1 = this.c1;
        vqbVar.O = this.O;
        vqbVar.n = this.n;
        vqbVar.o = this.o;
        vqbVar.o0 = this.o0;
        vqbVar.s0 = this.s0;
        vqbVar.t0 = this.t0;
        vqbVar.q0 = this.q0;
        vqbVar.p0 = this.p0;
        vqbVar.r0 = this.r0;
        vqbVar.u0 = this.u0;
        vqbVar.b0 = this.b0;
        vqbVar.J0 = this.J0;
        vqbVar.K0 = this.K0;
        vqbVar.L0 = this.L0;
        vqbVar.e0 = this.e0;
        vqbVar.T = this.T;
        vqbVar.S = this.S;
        vqbVar.U = this.U;
        vqbVar.X = this.X;
        vqbVar.P = this.P;
        return vqbVar;
    }

    public final void h(String str) {
        if (str != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                this.k0 = options.outWidth;
                this.l0 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        if (this.K) {
            return;
        }
        if (((int) Math.max(this.k0, (this.l0 / 16.0f) * 9.0f)) <= 900) {
            this.i0 = 720;
            this.j0 = 1280;
        } else {
            this.i0 = 1080;
            this.j0 = 1920;
        }
    }

    public final void i(boolean z) {
        if (this.M0 != null) {
            this.M0 = null;
        }
        File file = this.N0;
        if (file != null) {
            file.delete();
            this.N0 = null;
        }
        if (!z) {
            f();
            File file2 = this.Z0;
            if (file2 != null) {
                file2.delete();
                this.Z0 = null;
            }
            File file3 = this.L;
            if (file3 != null) {
                if (this.M && (!this.g || this.j)) {
                    file3.delete();
                }
                this.L = null;
            }
            if (this.N != null) {
                if (this.M) {
                    new File(this.N).delete();
                }
                this.N = null;
            }
            ArrayList arrayList = this.T0;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    bie bieVar = (bie) obj;
                    if (bieVar.a == 2 && !TextUtils.isEmpty(bieVar.t)) {
                        try {
                            new File(bieVar.t).delete();
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        bieVar.t = "";
                    }
                }
            }
            File file4 = this.o0;
            if (file4 != null && (!this.g || this.j)) {
                file4.delete();
                this.o0 = null;
            }
            if (this.p0 != null && (!this.g || this.j)) {
                try {
                    new File(this.p0).delete();
                } catch (Exception unused) {
                }
                this.p0 = null;
            }
        }
        this.O = null;
        if (this.T != null) {
            for (int i2 = 0; i2 < this.T.size(); i2++) {
                ((vqb) this.T.get(i2)).i(z);
            }
        }
        if (this.e1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.e1, true);
        }
    }

    public final int r() {
        if (!this.K || v() || this.g) {
            return 1;
        }
        long j = this.h0;
        if (j <= 0 || this.n) {
            return 1;
        }
        if (((long) ((this.a0 - this.Z) * j)) >= 68999) {
            return (int) Math.ceil(r0 / 59000.0f);
        }
        return 1;
    }

    public final void s(ege egeVar) {
        int i;
        if (!D()) {
            egeVar.a(null);
            return;
        }
        if (!this.K && ((i = this.i0) > 720 || this.j0 > 1280)) {
            float f = 720.0f / i;
            this.n0.postScale(f, f, 0.0f, 0.0f);
            this.i0 = 720;
            this.j0 = 1280;
        }
        File file = this.L;
        String absolutePath = file == null ? null : file.getAbsolutePath();
        byte b = 2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, Math.max(1, v() ? this.T.size() : 0), 11);
        iArr[0] = new int[11];
        nab nabVar = new nab((Object) this, (Object) absolutePath, (Object) iArr, (Object) egeVar, (byte) 12);
        if (!v()) {
            if (this.L == null) {
                nabVar.run();
                return;
            } else {
                Utilities.e.b(new znb(absolutePath, iArr, nabVar, (byte) 3));
                return;
            }
        }
        String[] strArr = new String[this.T.size()];
        for (int i2 = 0; i2 < this.T.size(); i2++) {
            strArr[i2] = ((vqb) this.T.get(i2)).L == null ? null : ((vqb) this.T.get(i2)).L.getAbsolutePath();
            iArr[i2] = new int[11];
        }
        Utilities.e.b(new znb(strArr, iArr, nabVar, b));
    }

    public final boolean t() {
        if (v()) {
            for (int i = 0; i < this.T.size(); i++) {
                if (((vqb) this.T.get(i)).K) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean v() {
        return (this.S == null || this.T == null) ? false : true;
    }

    public final void y(Runnable runnable) {
        Bitmap bitmap;
        if (this.K && this.A0 == 0 && this.B0 == 0) {
            if (this.N == null) {
                Bitmap bitmap2 = this.O;
                if (bitmap2 != null) {
                    int[] b = upg.b(bitmap2, true);
                    this.A0 = b[0];
                    this.B0 = b[1];
                    runnable.run();
                    return;
                }
                return;
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (this.N.startsWith("vthumb://")) {
                    long parseInt = Integer.parseInt(this.N.substring(9));
                    options.inJustDecodeBounds = true;
                    MediaStore.Video.Thumbnails.getThumbnail(a.b.getContentResolver(), parseInt, 1, options);
                    options.inSampleSize = d(options, q28.P3, q28.P3);
                    options.inJustDecodeBounds = false;
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                    options.inDither = true;
                    bitmap = MediaStore.Video.Thumbnails.getThumbnail(a.b.getContentResolver(), parseInt, 1, options);
                } else {
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(this.N);
                    options.inSampleSize = d(options, q28.P3, q28.P3);
                    options.inJustDecodeBounds = false;
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                    options.inDither = true;
                    bitmap = BitmapFactory.decodeFile(this.N);
                }
            } catch (Exception unused) {
                bitmap = null;
            }
            if (bitmap != null) {
                int[] b2 = upg.b(bitmap, true);
                this.A0 = b2[0];
                this.B0 = b2[1];
                bitmap.recycle();
                runnable.run();
            }
        }
    }

    public final void z() {
        Matrix matrix = this.n0;
        matrix.reset();
        int i = this.k0;
        int i2 = this.l0;
        int i3 = this.Q;
        int i4 = this.R;
        matrix.postScale(i4 == 1 ? -1.0f : 1.0f, i4 == 2 ? -1.0f : 1.0f, i / 2.0f, i2 / 2.0f);
        if (i3 != 0) {
            matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
            matrix.postRotate(i3);
            if (i3 == 90 || i3 == 270) {
                i2 = i;
                i = i2;
            }
            matrix.postTranslate(i / 2.0f, i2 / 2.0f);
        }
        float f = i;
        float f2 = this.i0 / f;
        if (this.J0 != 0) {
            f2 = Math.min(f2, this.j0 / i2);
        } else {
            float f3 = i2;
            if (f3 / f > 1.29f) {
                f2 = Math.max(f2, this.j0 / f3);
            }
        }
        matrix.postScale(f2, f2);
        matrix.postTranslate(w50.c(f, f2, this.i0, 2.0f), w50.c(i2, f2, this.j0, 2.0f));
    }
}
