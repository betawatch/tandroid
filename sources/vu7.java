// default package

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.core.content.FileProvider;
import androidx.core.graphics.drawable.IconCompat;
import j$.util.Comparator$-CC;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.AutoMessageHeardReceiver;
import org.telegram.messenger.CopyCodeReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.NotificationCallbackReceiver;
import org.telegram.messenger.NotificationDismissReceiver;
import org.telegram.messenger.NotificationImageProvider;
import org.telegram.messenger.NotificationRepeat;
import org.telegram.messenger.OpenChatReceiver;
import org.telegram.messenger.PopupReplyReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vu7 extends jh0 implements ss7 {
    public static String n0;
    public static bu7 p0;
    public static NotificationManager q0;
    public static AudioManager s0;
    public static volatile vu7[] t0;
    public static final Object[] u0;
    public static final bm6 v0;
    public final ArrayList H;
    public final bm6 I;
    public long J;
    public long K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public int P;
    public boolean Q;
    public int R;
    public long S;
    public Boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public final ju7 Y;
    public final PowerManager.WakeLock Z;
    public final ArrayList a;
    public long a0;
    public final ArrayList b;
    public SoundPool b0;
    public final bm6 c;
    public int c0;
    public final bm6 d;
    public int d0;
    public final bm6 e;
    public boolean e0;
    public final bm6 f;
    public boolean f0;
    public final AlarmManager g0;
    public final bm6 h;
    public final int h0;
    public final String i0;
    public final ssa j0;
    public final jv7 k0;
    public final char[] l0;
    public final ju7 m0;
    public final bm6 n;
    public final bm6 r;
    public final HashSet s;
    public final ArrayList w;
    public ArrayList x;
    public final HashSet y;
    public static final tq3 o0 = new tq3("notificationsQueue");
    public static final long r0 = nth.E(1);

    static {
        p0 = null;
        q0 = null;
        if (Build.VERSION.SDK_INT >= 26 && a.b != null) {
            p0 = new bu7(a.b);
            q0 = (NotificationManager) a.b.getSystemService("notification");
            c();
        }
        s0 = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        t0 = new vu7[4];
        u0 = new Object[4];
        for (int i = 0; i < 4; i++) {
            u0[i] = new Object();
        }
        v0 = new bm6();
    }

    public vu7(int i) {
        super(i);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new bm6();
        this.d = new bm6();
        this.e = new bm6();
        this.f = new bm6();
        this.h = new bm6();
        this.n = new bm6();
        this.r = new bm6();
        this.s = new HashSet();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new HashSet();
        this.H = new ArrayList();
        this.I = new bm6();
        this.J = 0L;
        this.K = 0L;
        this.L = 5000;
        this.M = 0;
        this.N = 0;
        this.O = false;
        this.P = 0;
        this.R = -1;
        this.j0 = new ssa();
        this.l0 = new char[]{10252, 10338, 10385, 10280, 10277, 10286, 10321};
        this.m0 = new ju7(this, (byte) 11);
        this.h0 = this.currentAccount + 1;
        StringBuilder sb = new StringBuilder("messages");
        int i2 = this.currentAccount;
        sb.append(i2 == 0 ? "" : Integer.valueOf(i2));
        this.i0 = sb.toString();
        SharedPreferences d = getAccountInstance().d();
        this.Q = d.getBoolean("EnableInChatSound", true);
        this.V = d.getBoolean("badgeNumber", true);
        this.W = d.getBoolean("badgeNumberMuted", false);
        this.X = d.getBoolean("badgeNumberMessages", true);
        p0 = new bu7(a.b);
        q0 = (NotificationManager) a.b.getSystemService("notification");
        try {
            s0 = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            this.g0 = (AlarmManager) a.b.getSystemService("alarm");
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        try {
            PowerManager.WakeLock newWakeLock = ((PowerManager) a.b.getSystemService("power")).newWakeLock(1, "telegram:notification_delay_lock");
            this.Z = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        } catch (Exception e3) {
            qe4.g(e3, true);
        }
        this.Y = new ju7(this, (byte) 12);
        this.k0 = new jv7(this.currentAccount);
        pm.h3(new ju7(this, (byte) 13));
    }

    public static boolean B(z77 z77Var) {
        gac gacVar;
        fac facVar = z77Var.k;
        bnc bncVar = facVar.peer_id;
        return (bncVar != null && bncVar.chat_id == 0 && bncVar.channel_id == 0 && ((gacVar = facVar.action) == null || (gacVar instanceof jbc))) || z77Var.J;
    }

    public static Bitmap I(ArrayList arrayList) {
        int i;
        Bitmap bitmap;
        Paint paint;
        boolean z;
        float f;
        float size;
        float size2;
        float f2;
        float f3;
        float f4;
        float f5;
        Object obj;
        ArrayList arrayList2 = arrayList;
        if (Build.VERSION.SDK_INT < 28 || arrayList2.size() == 0) {
            return null;
        }
        int M = pm.M(64.0f);
        Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Matrix matrix = new Matrix();
        Paint paint2 = new Paint(3);
        boolean z2 = true;
        Paint paint3 = new Paint(1);
        Rect rect = new Rect();
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        float f6 = arrayList2.size() == 1 ? 1.0f : arrayList2.size() == 2 ? 0.65f : 0.5f;
        int i2 = 0;
        TextPaint textPaint = null;
        while (i2 < arrayList2.size()) {
            float f7 = M;
            float f8 = (1.0f - f6) * f7;
            try {
                size = (f8 / arrayList2.size()) * ((arrayList2.size() - 1) - i2);
                size2 = i2 * (f8 / arrayList2.size());
                f2 = f7 * f6;
                f3 = f2 / 2.0f;
                i = M;
                f4 = size + f3;
                bitmap = createBitmap;
                f5 = size2 + f3;
                f = f6;
                try {
                    canvas.drawCircle(f4, f5, pm.M(2.0f) + f3, paint3);
                    obj = arrayList2.get(i2);
                    paint = paint3;
                } catch (Throwable unused) {
                    paint = paint3;
                }
            } catch (Throwable unused2) {
                i = M;
                bitmap = createBitmap;
                paint = paint3;
                z = z2;
                f = f6;
            }
            if (obj instanceof File) {
                String absolutePath = ((File) arrayList2.get(i2)).getAbsolutePath();
                BitmapFactory.Options options = new BitmapFactory.Options();
                z = true;
                try {
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(absolutePath, options);
                    int i3 = (int) f2;
                    options.inSampleSize = bbb.d(options, i3, i3);
                    options.inJustDecodeBounds = false;
                    options.inDither = true;
                    Bitmap decodeFile = BitmapFactory.decodeFile(absolutePath, options);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(decodeFile, tileMode, tileMode);
                    matrix.reset();
                    matrix.postScale(f2 / decodeFile.getWidth(), f2 / decodeFile.getHeight());
                    matrix.postTranslate(size, size2);
                    bitmapShader.setLocalMatrix(matrix);
                    paint2.setShader(bitmapShader);
                    canvas.drawCircle(f4, f5, f3, paint2);
                    decodeFile.recycle();
                    z = true;
                } catch (Throwable unused3) {
                }
                i2++;
                z2 = z;
                M = i;
                createBitmap = bitmap;
                f6 = f;
                paint3 = paint;
                arrayList2 = arrayList;
            } else {
                if (obj instanceof s8d) {
                    s8d s8dVar = (s8d) obj;
                    paint2.setShader(new LinearGradient(size, size2, size, size2 + f2, new int[]{ave.v0(null, ave.j8[nd0.d(s8dVar.id)], false), ave.v0(null, ave.k8[nd0.d(s8dVar.id)], false)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                    canvas.drawCircle(f4, f5, f3, paint2);
                    if (textPaint == null) {
                        z = true;
                        TextPaint textPaint2 = new TextPaint(1);
                        try {
                            textPaint2.setTypeface(pm.o());
                            textPaint2.setTextSize(f7 * 0.25f);
                            textPaint2.setColor(-1);
                            textPaint = textPaint2;
                        } catch (Throwable unused4) {
                            textPaint = textPaint2;
                        }
                    } else {
                        z = true;
                    }
                    StringBuilder sb = new StringBuilder();
                    nd0.a(s8dVar.first_name, s8dVar.last_name, null, sb);
                    String sb2 = sb.toString();
                    textPaint.getTextBounds(sb2, 0, sb2.length(), rect);
                    canvas.drawText(sb2, (f4 - (rect.width() / 2.0f)) - rect.left, (f5 - (rect.height() / 2.0f)) - rect.top, textPaint);
                    i2++;
                    z2 = z;
                    M = i;
                    createBitmap = bitmap;
                    f6 = f;
                    paint3 = paint;
                    arrayList2 = arrayList;
                }
                z = true;
                i2++;
                z2 = z;
                M = i;
                createBitmap = bitmap;
                f6 = f;
                paint3 = paint;
                arrayList2 = arrayList;
            }
        }
        return createBitmap;
    }

    public static void Z(Notification notification, jt7 jt7Var, boolean z) {
        if (z) {
            jt7Var.y = n0;
        } else {
            jt7Var.y = notification.getChannelId();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r0 == 2) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(ArrayList arrayList, z77 z77Var, long j, boolean z, SharedPreferences sharedPreferences) {
        int i;
        if (z77Var.J) {
            return 0;
        }
        if (!nth.B(j)) {
            if (zo6.y("custom_", j, sharedPreferences, false)) {
                i = sharedPreferences.getInt("popup_" + j, 0);
            } else {
                i = 0;
            }
            if (i == 0) {
                if (z) {
                    i = sharedPreferences.getInt("popupChannel", 0);
                } else {
                    i = sharedPreferences.getInt(nth.y(j) ? "popupGroup" : "popupAll", 0);
                }
            } else if (i == 1) {
                i = 3;
            }
            if (i != 0 && z77Var.k.peer_id.channel_id != 0 && !z77Var.N4()) {
                i = 0;
            }
            if (i != 0) {
                arrayList.add(0, z77Var);
            }
            return i;
        }
        i = 0;
        if (i != 0) {
            i = 0;
        }
        if (i != 0) {
        }
        return i;
    }

    public static void c() {
        String str;
        SharedPreferences sharedPreferences;
        if (Build.VERSION.SDK_INT >= 26) {
            String str2 = n0;
            if (str2 == null) {
                sharedPreferences = a.b.getSharedPreferences("Notifications", 0);
                str = sharedPreferences.getString("OtherKey", "Other3");
                n0 = str;
            } else {
                str = str2;
                sharedPreferences = null;
            }
            NotificationChannel notificationChannel = q0.getNotificationChannel(str);
            if (notificationChannel != null && notificationChannel.getImportance() == 0) {
                try {
                    q0.deleteNotificationChannel(n0);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                n0 = null;
                notificationChannel = null;
            }
            if (n0 == null) {
                if (sharedPreferences == null) {
                    sharedPreferences = a.b.getSharedPreferences("Notifications", 0);
                }
                n0 = "Other" + Utilities.b.nextLong();
                sharedPreferences.edit().putString("OtherKey", n0).commit();
            }
            String M0 = rf6.M0(2131748831, null);
            if (notificationChannel != null && !TextUtils.equals(notificationChannel.getName(), M0)) {
                notificationChannel.setName(M0);
                try {
                    q0.createNotificationChannel(notificationChannel);
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            }
            if (notificationChannel == null) {
                ol.g();
                NotificationChannel notificationChannel2 = new NotificationChannel(n0, M0, 3);
                notificationChannel2.enableLights(false);
                notificationChannel2.enableVibration(false);
                notificationChannel2.setSound(null, null);
                try {
                    q0.createNotificationChannel(notificationChannel2);
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
            }
        }
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(32);
        if (indexOf >= 0) {
            return str.substring(0, indexOf).concat(str.endsWith("…") ? "…" : "");
        }
        return str;
    }

    public static boolean e0() {
        return Build.VERSION.SDK_INT < 29 || !oia.l0;
    }

    public static HashMap k() {
        HashMap hashMap = new HashMap();
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                for (StatusBarNotification statusBarNotification : q0.getActiveNotifications()) {
                    if ((statusBarNotification.getNotification().flags & TLObject.FLAG_12) != 0) {
                        hashMap.put(Integer.valueOf(statusBarNotification.getId()), statusBarNotification.getNotification().getShortcutId());
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return hashMap;
            }
        }
        return hashMap;
    }

    public static String l(int i) {
        return i == 0 ? "EnableGroup2" : i == 1 ? "EnableAll2" : "EnableChannel2";
    }

    public static String m(z77 z77Var, String str) {
        fac facVar = z77Var.k;
        xbc xbcVar = (xbc) facVar.action;
        boolean C = iif.C(z77.E0(facVar));
        if (C && !TextUtils.isEmpty(xbcVar.onramp_provider_name)) {
            return rf6.a0(null, null, 2131747569, c.y(xbcVar.amount, false), b53.d(xbcVar.onramp_provider_name, Locale.getDefault()));
        }
        boolean z = (xbcVar.comment_encrypted || TextUtils.isEmpty(xbcVar.comment)) ? false : true;
        return rf6.a0(null, null, C ? z ? 2131747567 : 2131747568 : z ? 2131747570 : 2131747571, str, c.y(xbcVar.amount, false), xbcVar.comment);
    }

    public static fjc n(SharedPreferences sharedPreferences, String str, String str2, String str3) {
        long j = sharedPreferences.getLong(str2, 0L);
        String string = sharedPreferences.getString(str3, "NoSound");
        if (j != 0) {
            jjc jjcVar = new jjc();
            jjcVar.id = j;
            return jjcVar;
        }
        if (string == null) {
            return new gjc();
        }
        if (string.equalsIgnoreCase("NoSound")) {
            return new ijc();
        }
        hjc hjcVar = new hjc();
        hjcVar.title = sharedPreferences.getString(str, null);
        hjcVar.data = string;
        return hjcVar;
    }

    public static vu7 o(int i) {
        vu7 vu7Var;
        vu7 vu7Var2 = t0[i];
        if (vu7Var2 != null) {
            return vu7Var2;
        }
        synchronized (u0[i]) {
            vu7Var = t0[i];
            if (vu7Var == null) {
                vu7[] vu7VarArr = t0;
                vu7 vu7Var3 = new vu7(i);
                vu7VarArr[i] = vu7Var3;
                vu7Var = vu7Var3;
            }
        }
        return vu7Var;
    }

    public static HashMap q() {
        HashMap hashMap = new HashMap();
        try {
            List l = bna.l(a.b, 10);
            for (int i = 0; i < l.size(); i++) {
                wma wmaVar = (wma) l.get(i);
                PersistableBundle persistableBundle = wmaVar.n;
                if (persistableBundle != null && persistableBundle.containsKey("contentHash")) {
                    hashMap.put(wmaVar.b, Integer.valueOf(persistableBundle.getInt("contentHash")));
                }
            }
            return hashMap;
        } catch (Exception e) {
            qe4.g(e, true);
            return hashMap;
        }
    }

    public static String r(long j, long j2, boolean z) {
        String valueOf;
        if (z) {
            if (j2 == 0) {
                return String.valueOf(j);
            }
            Locale locale = Locale.US;
            return j + "_" + j2;
        }
        long j3 = (j2 << 12) + j;
        bm6 bm6Var = v0;
        int h = bm6Var.h(j3);
        if (h >= 0) {
            return (String) bm6Var.n(h);
        }
        if (j2 != 0) {
            Locale locale2 = Locale.US;
            valueOf = j + "_" + j2;
        } else {
            valueOf = String.valueOf(j);
        }
        bm6Var.k(j3, valueOf);
        return valueOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0016, code lost:
    
        if (r3.booleanValue() != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
    
        if (r1.megagroup == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(long j, Boolean bool, boolean z, boolean z2) {
        int i;
        if (z) {
            i = 4;
        } else if (z2) {
            i = 5;
        } else if (!nth.y(j)) {
            i = 1;
        } else if (bool == null) {
            iqb O0 = getMessagesController().O0(Long.valueOf(-j));
            if (gd2.T(O0)) {
            }
            i = 0;
        }
        return y(i);
    }

    public final void C() {
        PowerManager.WakeLock wakeLock = this.Z;
        p0.b(this.currentAccount, "wallet_tonconnect");
        this.J = 0L;
        this.K = 0L;
        this.M = 0;
        this.N = 0;
        this.a.clear();
        this.c.b();
        this.d.b();
        this.f.b();
        this.h.b();
        this.n.b();
        this.y.clear();
        this.b.clear();
        this.O = false;
        this.R = 0;
        try {
            if (wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        j();
        V(v());
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        edit.clear();
        edit.commit();
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                q0.deleteNotificationChannelGroup("channels" + this.currentAccount);
                q0.deleteNotificationChannelGroup("groups" + this.currentAccount);
                q0.deleteNotificationChannelGroup("private" + this.currentAccount);
                q0.deleteNotificationChannelGroup("stories" + this.currentAccount);
                q0.deleteNotificationChannelGroup("other" + this.currentAccount);
                String str = this.currentAccount + "channel";
                List<NotificationChannel> notificationChannels = q0.getNotificationChannels();
                int size = notificationChannels.size();
                for (int i = 0; i < size; i++) {
                    String id = xi7.f(notificationChannels.get(i)).getId();
                    if (id.startsWith(str)) {
                        try {
                            q0.deleteNotificationChannel(id);
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                        }
                        if (n21.a) {
                            qe4.b("delete channel cleanup " + id);
                        }
                    }
                }
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
    }

    public final void D() {
        try {
            SharedPreferences d = getAccountInstance().d();
            Map<String, ?> all = d.getAll();
            SharedPreferences.Editor edit = d.edit();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                if (key.startsWith("org.telegram.key")) {
                    if (!key.endsWith("_s")) {
                        String str = (String) entry.getValue();
                        q0.deleteNotificationChannel(str);
                        if (n21.a) {
                            qe4.b("delete all channel " + str);
                        }
                    }
                    edit.remove(key);
                }
            }
            edit.commit();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void F(ArrayList arrayList, bm6 bm6Var, ArrayList arrayList2, Collection collection) {
        long j;
        boolean z;
        long j2;
        boolean A;
        jfc jfcVar;
        long j3;
        fac facVar;
        long j4;
        fac facVar2;
        SparseArray sparseArray;
        z77 z77Var;
        long j5;
        boolean z2;
        SparseArray sparseArray2;
        this.f.b();
        this.a.clear();
        this.c.b();
        this.H.clear();
        this.I.b();
        this.M = 0;
        this.N = 0;
        getAccountInstance().d();
        bm6 bm6Var2 = new bm6();
        for (int i = 0; i < arrayList.size(); i++) {
            fac facVar3 = (fac) arrayList.get(i);
            if (facVar3 != null && ((jfcVar = facVar3.fwd_from) == null || !jfcVar.imported)) {
                gac gacVar = facVar3.action;
                if (!(gacVar instanceof edc) && (!facVar3.silent || (!(gacVar instanceof hbc) && !(gacVar instanceof TLRPC.TL_messageActionUserJoined)))) {
                    long j6 = facVar3.peer_id.channel_id;
                    long j7 = j6 != 0 ? -j6 : 0L;
                    SparseArray sparseArray3 = (SparseArray) this.c.f(j7);
                    if (sparseArray3 == null || sparseArray3.indexOfKey(facVar3.id) < 0) {
                        z77 z77Var2 = new z77(this.currentAccount, facVar3, false, false);
                        if (B(z77Var2)) {
                            this.N++;
                        }
                        long E0 = z77.E0(z77Var2.k);
                        long j22 = z77.j2(this.currentAccount, z77Var2.k, getMessagesController().A2(z77Var2), false);
                        if (z77Var2.k.mentioned) {
                            facVar = facVar3;
                            j4 = z77Var2.d1();
                            j3 = j7;
                        } else {
                            j3 = j7;
                            facVar = facVar3;
                            j4 = E0;
                        }
                        int h = bm6Var2.h(j4);
                        if (h < 0 || j22 != 0) {
                            int p = p(j4, j22);
                            if (p == -1) {
                                facVar2 = facVar;
                                sparseArray = sparseArray3;
                                j5 = j3;
                                z2 = A(j4, null, z77Var2.I, z77Var2.J);
                                z77Var = z77Var2;
                            } else {
                                facVar2 = facVar;
                                sparseArray = sparseArray3;
                                z77Var = z77Var2;
                                j5 = j3;
                                z2 = p != 2;
                            }
                            bm6Var2.k(j4, Boolean.valueOf(z2));
                        } else {
                            z2 = ((Boolean) bm6Var2.n(h)).booleanValue();
                            facVar2 = facVar;
                            sparseArray = sparseArray3;
                            z77Var = z77Var2;
                            j5 = j3;
                        }
                        if (z2 && (j4 != this.J || !a.w)) {
                            if (sparseArray == null) {
                                sparseArray2 = new SparseArray();
                                this.c.k(j5, sparseArray2);
                            } else {
                                sparseArray2 = sparseArray;
                            }
                            sparseArray2.put(facVar2.id, z77Var);
                            b(z77Var);
                            if (E0 != j4) {
                                Integer num = (Integer) this.r.f(E0);
                                this.r.k(E0, Integer.valueOf(num == null ? 1 : num.intValue() + 1));
                            }
                        }
                    }
                }
            }
        }
        long j8 = 0;
        int i2 = 0;
        while (i2 < bm6Var.m()) {
            long j9 = bm6Var.j(i2);
            int h2 = bm6Var2.h(j9);
            if (h2 >= 0) {
                A = ((Boolean) bm6Var2.n(h2)).booleanValue();
            } else {
                int p2 = p(j9, j8);
                A = p2 == -1 ? A(j9, null, false, false) : p2 != 2;
                bm6Var2.k(j9, Boolean.valueOf(A));
            }
            if (A) {
                Integer num2 = (Integer) bm6Var.n(i2);
                int intValue = num2.intValue();
                this.f.k(j9, num2);
                if (!getMessagesController().r2(j9)) {
                    boolean z22 = getMessagesController().z2(j9);
                    int i3 = this.M;
                    if (z22) {
                        this.M = i3 + (intValue > 0 ? 1 : 0);
                    } else {
                        this.M = i3 + intValue;
                    }
                }
            }
            i2++;
            j8 = 0;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            z77 z77Var3 = (z77) arrayList2.get(i4);
            int j1 = z77Var3.j1();
            if (this.c.h(j1) < 0) {
                if (B(z77Var3)) {
                    this.N++;
                }
                long E02 = z77.E0(z77Var3.k);
                long j23 = z77.j2(this.currentAccount, z77Var3.k, getMessagesController().A2(z77Var3), false);
                fac facVar4 = z77Var3.k;
                long j10 = facVar4.random_id;
                long d1 = facVar4.mentioned ? z77Var3.d1() : E02;
                int h3 = bm6Var2.h(d1);
                if (h3 < 0 || j23 != 0) {
                    int p3 = p(d1, j23);
                    if (p3 == -1) {
                        j = d1;
                        z = A(j, null, z77Var3.I, z77Var3.J);
                    } else {
                        j = d1;
                        z = p3 != 2;
                    }
                    bm6Var2.k(j, Boolean.valueOf(z));
                } else {
                    long j11 = d1;
                    z = ((Boolean) bm6Var2.n(h3)).booleanValue();
                    j = j11;
                }
                if (z && (j != this.J || !a.w)) {
                    if (j1 != 0) {
                        boolean z3 = z77Var3.J;
                        fac facVar5 = z77Var3.k;
                        if (z3) {
                            j2 = z77.E0(facVar5);
                        } else {
                            long j12 = facVar5.peer_id.channel_id;
                            j2 = j12 != 0 ? -j12 : 0L;
                        }
                        SparseArray sparseArray4 = (SparseArray) this.c.f(j2);
                        if (sparseArray4 == null) {
                            sparseArray4 = new SparseArray();
                            this.c.k(j2, sparseArray4);
                        }
                        sparseArray4.put(j1, z77Var3);
                    } else if (j10 != 0) {
                        this.d.k(j10, z77Var3);
                    }
                    b(z77Var3);
                    if (E02 != j) {
                        Integer num3 = (Integer) this.r.f(E02);
                        this.r.k(E02, Integer.valueOf(num3 == null ? 1 : num3.intValue() + 1));
                    }
                    Integer num4 = (Integer) this.f.f(j);
                    int intValue2 = num4 != null ? num4.intValue() + 1 : 1;
                    if (!getMessagesController().r2(j)) {
                        if (getMessagesController().z2(j)) {
                            if (num4 != null) {
                                this.M -= num4.intValue() > 0 ? 1 : 0;
                            }
                            this.M += intValue2 > 0 ? 1 : 0;
                        } else {
                            if (num4 != null) {
                                this.M -= num4.intValue();
                            }
                            this.M += intValue2;
                        }
                    }
                    this.f.k(j, Integer.valueOf(intValue2));
                }
            }
        }
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                uu7 uu7Var = (uu7) it.next();
                long j13 = uu7Var.a;
                uu7 uu7Var2 = (uu7) this.I.f(j13);
                if (uu7Var2 != null) {
                    uu7Var2.c.putAll(uu7Var.c);
                } else {
                    this.H.add(uu7Var);
                    this.I.k(j13, uu7Var);
                }
            }
            Collections.sort(this.H, Comparator$-CC.comparingLong(new sf((byte) 3)));
        }
        pm.h3(new pu7(this, this.f.m(), (byte) 4));
        c0(SystemClock.elapsedRealtime() / 1000 < 60);
        if (this.V) {
            V(v());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x02cc, code lost:
    
        if (vu7.s0.getRingerMode() == 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if ((r12 instanceof org.telegram.tgnet.TLRPC.TL_messageActionUserJoined) == false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0266  */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2, CountDownLatch countDownLatch) {
        boolean z3;
        int i;
        Integer num;
        long j;
        long j2;
        SharedPreferences sharedPreferences;
        boolean z4;
        long j3;
        long j4;
        z77 z77Var;
        int i2;
        boolean z5;
        long j5;
        z77 z77Var2;
        SharedPreferences sharedPreferences2;
        long j6;
        long j7;
        long j8;
        long j9;
        String str;
        SharedPreferences sharedPreferences3;
        SparseArray sparseArray;
        long j10;
        boolean z6;
        vu7 vu7Var;
        int i3;
        SparseArray sparseArray2;
        long j11;
        z77 z77Var3;
        vu7 vu7Var2 = this;
        ArrayList arrayList3 = arrayList;
        bm6 bm6Var = new bm6();
        SharedPreferences d = vu7Var2.getAccountInstance().d();
        boolean z7 = d.getBoolean("PinnedMessages", true);
        int i4 = 0;
        boolean z8 = false;
        int i5 = 0;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            byte b = 2;
            if (i4 >= arrayList3.size()) {
                break;
            }
            z77 z77Var4 = (z77) arrayList3.get(i4);
            if (z77Var4.k != null) {
                if (!z77Var4.M3()) {
                    fac facVar = z77Var4.k;
                    gac gacVar = facVar.action;
                    if (!(gacVar instanceof edc)) {
                        if (facVar.silent) {
                            if (!(gacVar instanceof hbc)) {
                            }
                        }
                    }
                }
                if (n21.a) {
                    qe4.b("skipped message because 1");
                }
                i2 = i4;
                z5 = z8;
                sharedPreferences2 = d;
                vu7Var = vu7Var2;
                sharedPreferences3 = sharedPreferences2;
                z8 = z5;
                i4 = i2 + 1;
                vu7Var2 = vu7Var;
                d = sharedPreferences3;
                arrayList3 = arrayList;
            }
            if (!z77.R4(z77Var4)) {
                if (z77Var4.K) {
                    long currentTimeMillis = z77Var4.k == null ? System.currentTimeMillis() : r5.date * 1000;
                    long E0 = z77.E0(z77Var4.k);
                    int j1 = z77Var4.j1();
                    uu7 uu7Var = (uu7) vu7Var2.I.f(E0);
                    byte b2 = 15;
                    if (uu7Var != null) {
                        uu7Var.c.put(Integer.valueOf(j1), new Pair(Long.valueOf(currentTimeMillis), Long.valueOf(currentTimeMillis + 86400000)));
                        boolean z12 = uu7Var.d;
                        boolean z13 = z77Var4.M;
                        if (z12 != z13) {
                            uu7Var.d = z13;
                            z11 = true;
                        }
                        uu7Var.e = uu7Var.a();
                        wi7 messagesStorage = vu7Var2.getMessagesStorage();
                        messagesStorage.a.b(new zf7(messagesStorage, uu7Var, b2));
                        z9 = true;
                    } else {
                        uu7 uu7Var2 = new uu7(z77Var4.b, E0, j1, currentTimeMillis, currentTimeMillis + 86400000);
                        uu7Var2.d = z77Var4.M;
                        vu7Var2.H.add(uu7Var2);
                        vu7Var2.I.k(E0, uu7Var2);
                        wi7 messagesStorage2 = vu7Var2.getMessagesStorage();
                        messagesStorage2.a.b(new zf7(messagesStorage2, uu7Var2, b2));
                        z8 = true;
                        z11 = true;
                    }
                    Collections.sort(vu7Var2.H, Comparator$-CC.comparingLong(new sf(b)));
                    vu7Var = vu7Var2;
                    i2 = i4;
                    sharedPreferences3 = d;
                } else {
                    if (z77Var4.O) {
                        fac facVar2 = z77Var4.k;
                        if (facVar2 != null) {
                            int i6 = facVar2.id;
                            long j12 = facVar2.date + 60;
                            long currentTime = ConnectionsManager.getInstance(vu7Var2.currentAccount).getCurrentTime();
                            if (currentTime <= j12) {
                                pm.i3(new pu7(vu7Var2, i6, (byte) 6), (j12 - currentTime) * 1000);
                            }
                        }
                        i2 = i4;
                        z5 = z8;
                        sharedPreferences2 = d;
                        vu7Var = vu7Var2;
                        sharedPreferences3 = sharedPreferences2;
                        z8 = z5;
                    }
                    int j13 = z77Var4.j1();
                    if (z77Var4.w3()) {
                        j = 0;
                        j2 = z77Var4.k.random_id;
                    } else {
                        j = 0;
                        j2 = 0;
                    }
                    long E02 = z77.E0(z77Var4.k);
                    if (z77Var4.w3()) {
                        z4 = z77Var4.f;
                        sharedPreferences = d;
                    } else if (nth.y(E02)) {
                        sharedPreferences = d;
                        iqb O0 = vu7Var2.getMessagesController().O0(Long.valueOf(-E02));
                        z4 = gd2.T(O0) && !O0.megagroup;
                    } else {
                        sharedPreferences = d;
                        z4 = false;
                    }
                    boolean z14 = z77Var4.J;
                    fac facVar3 = z77Var4.k;
                    if (z14) {
                        j3 = j2;
                        j4 = z77.E0(facVar3);
                    } else {
                        j3 = j2;
                        long j14 = facVar3.peer_id.channel_id;
                        j4 = j14 != j ? -j14 : j;
                    }
                    SparseArray sparseArray3 = (SparseArray) vu7Var2.c.f(j4);
                    z77 z77Var5 = sparseArray3 != null ? (z77) sparseArray3.get(j13) : null;
                    if (z77Var5 == null) {
                        z77Var = z77Var5;
                        i2 = i4;
                        long j15 = z77Var4.k.random_id;
                        if (j15 != j) {
                            z77Var2 = (z77) vu7Var2.d.f(j15);
                            if (z77Var2 != null) {
                                z5 = z8;
                                j5 = E02;
                                vu7Var2.d.l(z77Var4.k.random_id);
                            } else {
                                z5 = z8;
                                j5 = E02;
                            }
                            byte b3 = 10;
                            if (z77Var2 == null) {
                                if (z77Var2.w3()) {
                                    if (sparseArray3 == null) {
                                        sparseArray3 = new SparseArray();
                                        vu7Var2.c.k(j4, sparseArray3);
                                    }
                                    sparseArray3.put(j13, z77Var4);
                                    int indexOf = vu7Var2.a.indexOf(z77Var2);
                                    if (indexOf >= 0) {
                                        vu7Var2.a.set(indexOf, z77Var4);
                                        j11 = j4;
                                        z77Var3 = z77Var4;
                                        i5 = a(arrayList2, z77Var3, j5, z4, sharedPreferences);
                                    } else {
                                        j11 = j4;
                                        z77Var3 = z77Var4;
                                    }
                                    if (z) {
                                        boolean z15 = z77Var3.i;
                                        if (z15) {
                                            wi7 messagesStorage3 = vu7Var2.getMessagesStorage();
                                            messagesStorage3.a.b(new cf2(messagesStorage3, z77Var3, b3));
                                        }
                                        z9 = z15;
                                    }
                                } else {
                                    j11 = j4;
                                }
                                if (n21.a) {
                                    qe4.b("skipped message because old message with same dialog and message ids exist: did=" + j11 + ", mid=" + j13);
                                }
                                vu7Var = vu7Var2;
                                sharedPreferences3 = sharedPreferences;
                                z8 = z5;
                            } else {
                                long j16 = j4;
                                if (!z9) {
                                    if (z && !z77Var4.O) {
                                        wi7 messagesStorage4 = vu7Var2.getMessagesStorage();
                                        messagesStorage4.a.b(new cf2(messagesStorage4, z77Var4, b3));
                                    }
                                    long j22 = z77.j2(vu7Var2.currentAccount, z77Var4.k, vu7Var2.getMessagesController().A2(z77Var4), false);
                                    if (j5 != vu7Var2.J || !a.w || z77Var4.J || z77Var4.O) {
                                        sharedPreferences2 = sharedPreferences;
                                        long j17 = j5;
                                        fac facVar4 = z77Var4.k;
                                        if (!facVar4.mentioned) {
                                            j6 = j16;
                                            j7 = j17;
                                        } else if (z7 || !(facVar4.action instanceof scc)) {
                                            j6 = j16;
                                            j7 = z77Var4.d1();
                                        } else {
                                            if (n21.a) {
                                                qe4.b("skipped message because message is mention of pinned");
                                            }
                                            vu7Var = vu7Var2;
                                            sharedPreferences3 = sharedPreferences2;
                                            z8 = z5;
                                        }
                                        if (B(z77Var4)) {
                                            vu7Var2.N++;
                                        }
                                        int h = bm6Var.h(j7);
                                        if (h < 0 || j22 != j) {
                                            int p = vu7Var2.p(j7, j22);
                                            if (p == -1) {
                                                j8 = j22;
                                                sharedPreferences3 = sharedPreferences2;
                                                sparseArray = sparseArray3;
                                                j10 = j6;
                                                j9 = j7;
                                                boolean A = A(j9, Boolean.valueOf(z4), z77Var4.I, z77Var4.J);
                                                if (n21.a) {
                                                    qe4.b("NotificationsController: process new messages, isGlobalNotificationsEnabled(" + j9 + ", " + z4 + ", " + z77Var4.I + ", " + z77Var4.J + ") = " + A);
                                                }
                                                str = ", ";
                                                z6 = A;
                                            } else {
                                                j8 = j22;
                                                j9 = j7;
                                                str = ", ";
                                                sharedPreferences3 = sharedPreferences2;
                                                sparseArray = sparseArray3;
                                                j10 = j6;
                                                z6 = p != 2;
                                            }
                                            bm6Var.k(j9, Boolean.valueOf(z6));
                                        } else {
                                            z6 = ((Boolean) bm6Var.n(h)).booleanValue();
                                            j8 = j22;
                                            j9 = j7;
                                            str = ", ";
                                            sharedPreferences3 = sharedPreferences2;
                                            sparseArray = sparseArray3;
                                            j10 = j6;
                                        }
                                        if (n21.a) {
                                            qe4.b("NotificationsController: process new messages, value is " + z6 + " (" + j9 + str + z4 + str + z77Var4.I + str + z77Var4.J + ")");
                                        }
                                        vu7Var = this;
                                        if (z6) {
                                            if (!z) {
                                                long j18 = j9;
                                                i5 = a(arrayList2, z77Var4, j18, z4, sharedPreferences3);
                                                j9 = j18;
                                            }
                                            if (!z10) {
                                                z10 = z77Var4.k.from_scheduled;
                                            }
                                            vu7Var.b.add(z77Var4);
                                            vu7Var.b(z77Var4);
                                            if (j13 != 0) {
                                                if (sparseArray == null) {
                                                    SparseArray sparseArray4 = new SparseArray();
                                                    vu7Var.c.k(j10, sparseArray4);
                                                    sparseArray2 = sparseArray4;
                                                } else {
                                                    sparseArray2 = sparseArray;
                                                }
                                                i3 = j13;
                                                sparseArray2.put(i3, z77Var4);
                                            } else {
                                                i3 = j13;
                                                if (j3 != j) {
                                                    vu7Var.d.k(j3, z77Var4);
                                                }
                                            }
                                            if (j17 != j9) {
                                                Integer num2 = (Integer) vu7Var.r.f(j17);
                                                vu7Var.r.k(j17, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
                                            }
                                        } else {
                                            i3 = j13;
                                        }
                                        if (z77Var4.I) {
                                            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                                            sparseBooleanArray.put(i3, true);
                                            vu7Var.getMessagesController().N(j9, j8, sparseBooleanArray, true);
                                        }
                                        z8 = true;
                                    } else {
                                        if (!z && vu7Var2.Q) {
                                            MediaController x = MediaController.x();
                                            q40 q40Var = x.z1;
                                            if (x.A1 == null && (q40Var == null || !q40Var.g)) {
                                                try {
                                                } catch (Exception e) {
                                                    qe4.g(e, true);
                                                }
                                            }
                                        }
                                        if (n21.a) {
                                            qe4.b("skipped message because chat is already opened (openedDialogId = " + vu7Var2.J + ")");
                                        }
                                    }
                                } else if (n21.a) {
                                    qe4.b("skipped message because edited");
                                }
                                sharedPreferences2 = sharedPreferences;
                                vu7Var = vu7Var2;
                                sharedPreferences3 = sharedPreferences2;
                                z8 = z5;
                            }
                        }
                    } else {
                        z77Var = z77Var5;
                        i2 = i4;
                    }
                    z5 = z8;
                    j5 = E02;
                    z77Var2 = z77Var;
                    byte b32 = 10;
                    if (z77Var2 == null) {
                    }
                }
                i4 = i2 + 1;
                vu7Var2 = vu7Var;
                d = sharedPreferences3;
                arrayList3 = arrayList;
            }
            if (n21.a) {
            }
            i2 = i4;
            z5 = z8;
            sharedPreferences2 = d;
            vu7Var = vu7Var2;
            sharedPreferences3 = sharedPreferences2;
            z8 = z5;
            i4 = i2 + 1;
            vu7Var2 = vu7Var;
            d = sharedPreferences3;
            arrayList3 = arrayList;
        }
        vu7 vu7Var3 = vu7Var2;
        boolean z16 = z8;
        byte b4 = 0;
        if (z16) {
            vu7Var3.O = z2;
        }
        if (!arrayList2.isEmpty() && !pm.r2(false) && !oia.A) {
            pm.h3(new t85((Object) vu7Var3, (Object) arrayList2, i5, (byte) 20));
        }
        if (z || z10) {
            if (z9) {
                if (n21.a) {
                    qe4.b("NotificationsController processNewMessages: edited branch, showOrUpdateNotification " + vu7Var3.O);
                }
                vu7Var3.b.clear();
                vu7Var3.c0(vu7Var3.O);
            } else if (z16) {
                if (n21.a) {
                    qe4.b("NotificationsController processNewMessages: added branch");
                }
                z77 z77Var6 = (z77) arrayList.get(0);
                long E03 = z77.E0(z77Var6.k);
                long j23 = z77.j2(vu7Var3.currentAccount, z77Var6.k, vu7Var3.getMessagesController().z2(E03), false);
                Boolean valueOf = z77Var6.w3() ? Boolean.valueOf(z77Var6.f) : null;
                int i7 = vu7Var3.M;
                int p2 = vu7Var3.p(E03, j23);
                boolean A2 = p2 == -1 ? vu7Var3.A(E03, valueOf, z77Var6.I, z77Var6.J) : p2 != 2;
                Integer num3 = (Integer) vu7Var3.f.f(E03);
                if (num3 != null) {
                    z3 = true;
                    i = num3.intValue() + 1;
                } else {
                    z3 = true;
                    i = 1;
                }
                if (vu7Var3.O && !A2 && (num = (Integer) vu7Var3.r.f(E03)) != null && num.intValue() != 0) {
                    i = num.intValue();
                    A2 = z3;
                }
                if (A2 && !z77Var6.K) {
                    if (!vu7Var3.getMessagesController().r2(E03)) {
                        if (vu7Var3.getMessagesController().z2(E03)) {
                            int i8 = vu7Var3.M - ((num3 == null || num3.intValue() <= 0) ? 0 : z3);
                            vu7Var3.M = i8;
                            vu7Var3.M = i8 + (i > 0 ? z3 : 0);
                        } else {
                            if (num3 != null) {
                                vu7Var3.M -= num3.intValue();
                            }
                            vu7Var3.M += i;
                        }
                    }
                    vu7Var3.f.k(E03, Integer.valueOf(i));
                }
                boolean z17 = (vu7Var3.getMessagesController().z2(E03) && vu7Var3.w(E03)) ? z3 : false;
                if (i7 != vu7Var3.M || z11 || z17) {
                    vu7Var3.b.clear();
                    if (n21.a) {
                        qe4.b("NotificationsController processNewMessages: added branch: " + vu7Var3.O);
                    }
                    vu7Var3.c0(vu7Var3.O);
                    pm.h3(new pu7(vu7Var3, vu7Var3.f.m(), b4));
                }
                vu7Var3.O = false;
                if (vu7Var3.V) {
                    vu7Var3.V(vu7Var3.v());
                }
            }
        }
        if (z11) {
            vu7Var3.h0();
        }
        if (countDownLatch != null) {
            countDownLatch.countDown();
            return;
        }
        return;
        try {
            vu7Var2.getAccountInstance().d();
            if (vu7Var2.p(vu7Var2.J, vu7Var2.K) != 2) {
                o0.b(new ju7(vu7Var2, (byte) 5));
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        if (n21.a) {
        }
        sharedPreferences2 = sharedPreferences;
        vu7Var = vu7Var2;
        sharedPreferences3 = sharedPreferences2;
        z8 = z5;
        i4 = i2 + 1;
        vu7Var2 = vu7Var;
        d = sharedPreferences3;
        arrayList3 = arrayList;
    }

    public final void H(long j, String str) {
        if (getUserConfig().o()) {
            if (oia.M0 || this.currentAccount == zhf.w0) {
                try {
                    String str2 = "wallet_tonconnect_" + this.currentAccount;
                    if (Build.VERSION.SDK_INT >= 26) {
                        NotificationManager notificationManager = q0;
                        ol.g();
                        notificationManager.createNotificationChannel(new NotificationChannel(str2, "TON Connect", 3));
                    }
                    String M0 = (TextUtils.isEmpty(str) || (pm.r2(false) || oia.A || !getAccountInstance().d().getBoolean("EnablePreviewAll", true))) ? rf6.M0(2131747458, null) : rf6.a0(null, null, 2131747457, str);
                    Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse("tg://resolve?domain=sendgrams"));
                    intent.putExtra("currentAccount", this.currentAccount);
                    intent.addFlags(67108864);
                    PendingIntent activity = PendingIntent.getActivity(a.b, this.currentAccount, intent, 201326592);
                    jt7 jt7Var = new jt7(a.b, str2);
                    jt7Var.F.icon = R.drawable.notification;
                    jt7Var.e = jt7.c(rf6.M0(R.string.AppName, null));
                    jt7Var.f = jt7.c(M0);
                    et7 et7Var = new et7((byte) 0);
                    et7Var.f = jt7.c(M0);
                    jt7Var.i(et7Var);
                    jt7Var.u = "event";
                    jt7Var.x = 0;
                    jt7Var.F.when = j;
                    jt7Var.f(16, true);
                    jt7Var.g = activity;
                    p0.e("wallet_tonconnect", this.currentAccount, jt7Var.b());
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
    }

    public final void J(long j, long j2, boolean z) {
        int i = this.currentAccount;
        if (z) {
            o(i).K(j, ConnectionsManager.DEFAULT_DATACENTER_ID, j2);
            return;
        }
        boolean A = o(i).A(j, null, false, false);
        boolean z2 = j2 != 0;
        SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
        if (!A || z2) {
            edit.putInt("notify2_" + r(j, j2, false), 0);
        } else {
            edit.remove("notify2_" + r(j, j2, false));
        }
        if (j2 == 0) {
            getMessagesStorage().L1(j, 0L);
            qub qubVar = (qub) getMessagesController().W.f(j);
            if (qubVar != null) {
                qubVar.notify_settings = new lnc();
            }
        }
        edit.apply();
        g0(j, j2, true);
    }

    public final void K(long j, int i, long j2) {
        long j3 = 0;
        if (j != 0) {
            SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
            boolean z = j2 != 0;
            boolean A = o(this.currentAccount).A(j, null, false, false);
            String r = r(j, j2, false);
            if (i != Integer.MAX_VALUE) {
                edit.putInt("notify2_" + r, 3);
                edit.putInt("notifyuntil_" + r, getConnectionsManager().getCurrentTime() + i);
                j3 = (((long) i) << 32) | 1;
            } else if (A || z) {
                edit.putInt("notify2_" + r, 2);
                j3 = 1L;
            } else {
                edit.remove("notify2_" + r);
            }
            edit.apply();
            if (j2 == 0) {
                o(this.currentAccount).Q(j);
                wi7.c0(this.currentAccount).L1(j, j3);
                qub qubVar = (qub) gg7.w1(this.currentAccount).W.f(j);
                if (qubVar != null) {
                    lnc lncVar = new lnc();
                    qubVar.notify_settings = lncVar;
                    if (i != Integer.MAX_VALUE || A) {
                        lncVar.mute_until = i;
                    }
                }
            }
            o(this.currentAccount).g0(j, j2, true);
        }
    }

    public final Pair L(ArrayList arrayList, ArrayList arrayList2) {
        int i;
        String str;
        TLRPC.FileLocation fileLocation;
        ArrayList arrayList3 = this.H;
        int min = Math.min(3, arrayList3.size());
        boolean z = false;
        int i2 = 0;
        for (0; i < min; i + 1) {
            uu7 uu7Var = (uu7) arrayList3.get(i);
            HashMap hashMap = uu7Var.c;
            long j = uu7Var.a;
            i2 += hashMap.size();
            z |= uu7Var.d;
            s8d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 == null && (b2 = getMessagesStorage().l0(j)) != null) {
                getMessagesController().n4(b2, true, false);
            }
            File file = null;
            if (b2 != null) {
                str = iif.r(b2);
                q9d q9dVar = b2.photo;
                if (q9dVar != null && (fileLocation = q9dVar.photo_small) != null && fileLocation.volume_id != 0 && fileLocation.local_id != 0) {
                    le4 fileLoader = getFileLoader();
                    TLRPC.FileLocation fileLocation2 = b2.photo.photo_small;
                    fileLoader.getClass();
                    File M = le4.M(fileLocation2, null, true, true);
                    if (!M.exists()) {
                        if (b2.photo.photo_big != null) {
                            le4 fileLoader2 = getFileLoader();
                            TLRPC.FileLocation fileLocation3 = b2.photo.photo_big;
                            fileLoader2.getClass();
                            M = le4.M(fileLocation3, null, true, true);
                        } else {
                            M = null;
                        }
                        if (M != null && !M.exists()) {
                            M = null;
                        }
                    }
                    if (M != null) {
                        file = M;
                    }
                }
            } else {
                str = uu7Var.b;
                i = str == null ? i + 1 : 0;
            }
            if (str.length() > 50) {
                str = str.substring(0, 25).concat("…");
            }
            arrayList.add(str);
            if (file != null) {
                arrayList2.add(file);
            } else if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (z) {
            arrayList2.clear();
        }
        return new Pair(Integer.valueOf(i2), Boolean.valueOf(z));
    }

    public final void M(LongSparseIntArray longSparseIntArray) {
        o0.b(new ou7(this, longSparseIntArray, new ArrayList(), (byte) 0));
    }

    public final void N(ArrayList arrayList, boolean z, boolean z2, CountDownLatch countDownLatch) {
        boolean z3;
        boolean z4;
        if (n21.a) {
            StringBuilder sb = new StringBuilder("NotificationsController: processNewMessages msgs.size()=");
            sb.append(Integer.valueOf(arrayList.size()));
            sb.append(" isLast=");
            z3 = z;
            sb.append(z3);
            sb.append(" isFcm=");
            z4 = z2;
            sb.append(z4);
            sb.append(")");
            qe4.b(sb.toString());
        } else {
            z3 = z;
            z4 = z2;
        }
        int i = 0;
        while (i < arrayList.size()) {
            z77 z77Var = (z77) arrayList.get(i);
            if (z77Var != null && z77Var.k != null && !z77Var.c4()) {
                gac gacVar = z77Var.k.action;
                if (gacVar instanceof gbc) {
                    gbc gbcVar = (gbc) gacVar;
                    if (gbcVar.active || gbcVar.missed || getConnectionsManager().getCurrentTime() - z77Var.k.date >= getMessagesController().f3 / 1000) {
                        VoIPGroupNotification.hide(a.b, this.currentAccount, z77Var.j1());
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(z77.E0(z77Var.k)));
                        ArrayList<bnc> arrayList2 = gbcVar.other_participants;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            bnc bncVar = arrayList2.get(i2);
                            i2++;
                            hashSet.add(Long.valueOf(nth.n(bncVar)));
                        }
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            long longValue = ((Long) it.next()).longValue();
                            if (sb2.length() > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(nth.r(this.currentAccount, longValue));
                        }
                        VoIPGroupNotification.request(a.b, this.currentAccount, z77.E0(z77Var.k), sb2.toString(), gbcVar.call_id, z77Var.j1(), gbcVar.video);
                        arrayList.remove(i);
                        i--;
                    }
                }
            }
            i++;
        }
        if (!arrayList.isEmpty()) {
            o0.b(new ge7(this, arrayList, new ArrayList(0), z4, z3, countDownLatch, (byte) 2));
        } else if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public final void O(LongSparseIntArray longSparseIntArray, long j, int i, int i2, boolean z) {
        o0.b(new it6(this, longSparseIntArray, new ArrayList(0), j, i2, i, z));
    }

    public final void P(bm6 bm6Var, boolean z) {
        o0.b(new jf7((Object) this, (Object) bm6Var, z, (Object) new ArrayList(0), (byte) 5));
    }

    public final void Q(long j) {
        O(null, j, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        longSparseIntArray.put(j, 0);
        M(longSparseIntArray);
    }

    public final String R(z77 z77Var) {
        String str;
        fac facVar = z77Var.k;
        if (facVar == null || (str = facVar.message) == null || facVar.entities == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        if (z77Var.L2) {
            return sb.toString();
        }
        for (int i = 0; i < z77Var.k.entities.size(); i++) {
            if (z77Var.k.entities.get(i) instanceof zec) {
                zec zecVar = (zec) z77Var.k.entities.get(i);
                for (int i2 = 0; i2 < zecVar.length; i2++) {
                    int i3 = zecVar.offset + i2;
                    char[] cArr = this.l0;
                    sb.setCharAt(i3, cArr[i2 % cArr.length]);
                }
            }
        }
        return sb.toString();
    }

    public final void S(jt7 jt7Var, long j, long j2, String str, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        qe4.b("resetNotificationSound");
        Uri uri2 = Settings.System.DEFAULT_RINGTONE_URI;
        if (uri2 == null || uri == null || TextUtils.equals(uri2.toString(), uri.toString())) {
            return;
        }
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        String uri3 = uri2.toString();
        String M0 = rf6.M0(2131751522, null);
        if (z) {
            if (i3 == 2) {
                edit.putString("ChannelSound", M0);
            } else if (i3 == 0) {
                edit.putString("GroupSound", M0);
            } else if (i3 == 1) {
                edit.putString("GlobalSound", M0);
            } else if (i3 == 3) {
                edit.putString("StoriesSound", M0);
            } else if (i3 == 4 || i3 == 5) {
                edit.putString("ReactionSound", M0);
            }
            if (i3 == 2) {
                edit.putString("ChannelSoundPath", uri3);
            } else if (i3 == 0) {
                edit.putString("GroupSoundPath", uri3);
            } else if (i3 == 1) {
                edit.putString("GlobalSoundPath", uri3);
            } else if (i3 == 3) {
                edit.putString("StoriesSoundPath", uri3);
            } else if (i3 == 4 || i3 == 5) {
                edit.putString("ReactionSound", uri3);
            }
            getNotificationsController().h(i3);
        } else {
            edit.putString("sound_" + r(j, j2, false), M0);
            edit.putString("sound_path_" + r(j, j2, false), uri3);
            i(j, j2);
        }
        edit.commit();
        jt7Var.y = i0(j, j2, str, jArr, i, uri2, i2, z, z2, z3, i3);
        p0.e(null, this.h0, jt7Var.b());
    }

    public final void T(boolean z) {
        ju7 ju7Var = this.Y;
        try {
            if (n21.a) {
                qe4.b("delay notification start, onlineReason = " + z);
            }
            this.Z.acquire(10000L);
            tq3 tq3Var = o0;
            tq3Var.a(ju7Var);
            tq3Var.c(ju7Var, z ? 3000 : 1000);
        } catch (Exception e) {
            qe4.g(e, true);
            c0(this.O);
        }
    }

    public final void U() {
        try {
            Intent intent = new Intent(a.b, (Class<?>) NotificationRepeat.class);
            intent.putExtra("currentAccount", this.currentAccount);
            PendingIntent service = PendingIntent.getService(a.b, 0, intent, 33554432);
            if (getAccountInstance().d().getInt("repeat_messages", 60) <= 0 || this.N <= 0) {
                this.g0.cancel(service);
            } else {
                this.g0.set(2, SystemClock.elapsedRealtime() + (r1 * 60000), service);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void V(int i) {
        if (this.R != i) {
            qe4.b("setBadge " + i);
            this.R = i;
            try {
                if (ms7.c == null && !ms7.b) {
                    ms7.b();
                    ms7.b = true;
                }
                ks7 ks7Var = ms7.c;
                if (ks7Var != null) {
                    ks7Var.a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void W(long j, int i, long j2) {
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        qub qubVar = (qub) gg7.w1(zhf.w0).W.f(j);
        if (i == 4) {
            if (A(j, null, false, false)) {
                edit.remove("notify2_" + r(j, j2, false));
            } else {
                edit.putInt("notify2_" + r(j, j2, false), 0);
            }
            getMessagesStorage().L1(j, 0L);
            if (qubVar != null) {
                qubVar.notify_settings = new lnc();
            }
        } else {
            int currentTime = ConnectionsManager.getInstance(zhf.w0).getCurrentTime();
            if (i == 0) {
                currentTime += 3600;
            } else if (i == 1) {
                currentTime += 28800;
            } else if (i == 2) {
                currentTime += 172800;
            } else if (i == 3) {
                currentTime = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            long j3 = 1;
            if (i == 3) {
                edit.putInt("notify2_" + r(j, j2, false), 2);
            } else {
                edit.putInt("notify2_" + r(j, j2, false), 3);
                edit.putInt("notifyuntil_" + r(j, j2, false), currentTime);
                j3 = 1 | (((long) currentTime) << 32);
            }
            o(zhf.w0).Q(j);
            wi7.c0(zhf.w0).L1(j, j3);
            if (qubVar != null) {
                lnc lncVar = new lnc();
                qubVar.notify_settings = lncVar;
                lncVar.mute_until = currentTime;
            }
        }
        edit.commit();
        g0(j, j2, true);
    }

    public final void X(int i, int i2) {
        getAccountInstance().d().edit().putInt(l(i), i2).commit();
        f0(i);
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new sg7(messagesStorage, (byte) 14));
        g(i);
    }

    public final void Y(int i) {
        o0.b(new pu7(this, i, (byte) 7));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(80:114|(1:116)(3:750|751|(3:753|(1:755)(1:757)|756)(1:758))|117|(2:(1:748)(3:124|(1:126)(2:(2:744|745)|743)|127)|128)(1:749)|129|(2:704|(79:706|(5:708|(4:711|(2:719|720)|721|709)|726|727|(74:729|(1:731)|732|733|734|(1:736)(1:738)|737|134|(1:136)|137|(1:139)(1:696)|140|(1:695)(1:144)|145|146|(1:694)(4:149|(1:151)|(3:659|660|(4:664|665|666|(6:670|(1:672)(2:(2:684|685)|688)|673|674|675|676)))|153)|154|(1:658)(1:158)|(1:657)(1:161)|162|(1:656)|169|(1:655)(1:176)|177|(12:179|(1:181)(2:379|(4:381|382|383|57)(2:384|(1:(1:387)(1:388))(2:389|(1:391)(2:392|(1:397)(1:396)))))|182|(2:185|183)|186|187|(1:378)(1:190)|191|192|(1:194)|(1:196)(1:377)|197)(4:398|(6:400|(1:402)(3:407|(1:409)(2:640|(2:645|(1:647)(2:648|(1:652)))(1:644))|(3:411|(1:413)|414)(17:415|(1:417)|418|(2:636|(1:638)(1:639))(1:424)|425|426|(3:626|(1:628)(2:630|(1:632)(2:633|(1:635)))|629)(1:430)|431|(2:(2:434|(1:(2:437|(1:439))(1:620))(2:621|(1:623)))(1:624)|619)(1:625)|(4:550|(1:618)(5:556|(1:617)(3:559|(1:563)|(1:616)(1:573))|(1:615)(2:578|(3:580|(1:603)(2:586|(1:590))|591)(2:604|(1:614)))|(1:593)(1:(2:598|599))|594)|602|594)(1:443)|444|(7:446|(1:546)(8:459|(1:545)(2:463|(9:527|528|529|530|531|532|533|534|535)(1:465))|466|(1:468)(1:526)|469|470|(2:521|522)(3:472|(3:517|(1:519)|520)|474)|(7:476|(1:478)|479|(2:481|(1:483))|484|485|(2:490|(2:492|(3:494|(2:499|500)(1:496)|(1:498))(2:503|(2:505|(1:507)))))))|514|(3:516|485|(3:488|490|(0)))|484|485|(0))(2:547|(1:549))|508|(2:510|(3:512|513|406))|404|405|406))|403|404|405|406)|653|654)|198|199|(47:201|(1:203)(2:351|(1:353)(2:354|(46:356|(1:358)(1:(1:361))|359|205|(1:207)|208|(1:210)|211|(2:213|(1:215)(1:346))(2:347|(1:349)(1:350))|(1:217)|218|(4:220|(2:223|221)|224|225)(1:345)|226|(1:228)(1:344)|229|(1:343)(1:235)|236|237|238|239|(1:241)|(1:245)|246|(1:248)|(2:252|(22:254|(4:257|(2:258|(2:260|(2:263|264)(1:262))(1:337))|(1:266)(1:267)|255)|338|(1:269)|270|(2:(1:275)|(1:282))|283|(1:289)|290|(1:292)|(1:294)|295|(3:300|(4:302|(3:304|(4:306|(1:308)|309|310)(2:312|313)|311)|314|315)|316)|(1:336)(2:319|(2:323|(1:325)))|326|(1:328)|329|(1:331)(1:335)|332|333|334|57))|339|(0)|270|(3:272|(0)|(2:277|282))|283|(3:285|287|289)|290|(0)|(0)|295|(4:297|300|(0)|316)|(0)|336|326|(0)|329|(0)(0)|332|333|334|57)))|204|205|(0)|208|(0)|211|(0)(0)|(0)|218|(0)(0)|226|(0)(0)|229|(1:231)|343|236|237|238|239|(0)|(2:243|245)|246|(0)|(3:250|252|(0))|339|(0)|270|(0)|283|(0)|290|(0)|(0)|295|(0)|(0)|336|326|(0)|329|(0)(0)|332|333|334|57)|362|(4:364|(2:367|365)|368|369)(2:370|(1:372)(2:373|(1:375)(1:376)))|205|(0)|208|(0)|211|(0)(0)|(0)|218|(0)(0)|226|(0)(0)|229|(0)|343|236|237|238|239|(0)|(0)|246|(0)|(0)|339|(0)|270|(0)|283|(0)|290|(0)|(0)|295|(0)|(0)|336|326|(0)|329|(0)(0)|332|333|334|57))(1:740)|739|734|(0)(0)|737|134|(0)|137|(0)(0)|140|(1:142)|695|145|146|(0)|694|154|(1:156)|658|(0)|657|162|(1:164)|656|169|(1:172)|655|177|(0)(0)|198|199|(0)|362|(0)(0)|205|(0)|208|(0)|211|(0)(0)|(0)|218|(0)(0)|226|(0)(0)|229|(0)|343|236|237|238|239|(0)|(0)|246|(0)|(0)|339|(0)|270|(0)|283|(0)|290|(0)|(0)|295|(0)|(0)|336|326|(0)|329|(0)(0)|332|333|334|57)(1:741))(1:132)|133|134|(0)|137|(0)(0)|140|(0)|695|145|146|(0)|694|154|(0)|658|(0)|657|162|(0)|656|169|(0)|655|177|(0)(0)|198|199|(0)|362|(0)(0)|205|(0)|208|(0)|211|(0)(0)|(0)|218|(0)(0)|226|(0)(0)|229|(0)|343|236|237|238|239|(0)|(0)|246|(0)|(0)|339|(0)|270|(0)|283|(0)|290|(0)|(0)|295|(0)|(0)|336|326|(0)|329|(0)(0)|332|333|334|57) */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x13a7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x13a8, code lost:
    
        qe4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:805:0x0522, code lost:
    
        if (r8.local_id != 0) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:806:0x0547, code lost:
    
        r15 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:818:0x0545, code lost:
    
        if (r8.local_id != 0) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:841:0x03f5, code lost:
    
        if (r0.local_id != 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:863:0x04b5, code lost:
    
        if (r15.local_id != 0) goto L177;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0850 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0905 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x092e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x1130  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x11d5  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x11f7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x1251  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x12aa  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x12d0  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x1323  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x1351  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x1384 A[Catch: Exception -> 0x13a7, TryCatch #13 {Exception -> 0x13a7, blocks: (B:239:0x1366, B:241:0x1384, B:243:0x138c, B:245:0x1390, B:246:0x1396), top: B:238:0x1366 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x138c A[Catch: Exception -> 0x13a7, TryCatch #13 {Exception -> 0x13a7, blocks: (B:239:0x1366, B:241:0x1384, B:243:0x138c, B:245:0x1390, B:246:0x1396), top: B:238:0x1366 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x13ad  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x13b6  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x13c0  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x1408  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x144a  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x1450  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x146f  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x1484  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x1489  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x1496  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x14a3  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x150e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x1544  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x1564  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x1591  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x132a  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x12ef  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x1286  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x1180  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x11a6  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0afe  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0f17  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0f43  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0f9e  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x1015 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x1025  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x10bb  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x100b  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0f24 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0f1b  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:749:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x04f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:809:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:820:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x15e2  */
    /* JADX WARN: Removed duplicated region for block: B:914:0x1655  */
    /* JADX WARN: Removed duplicated region for block: B:926:0x16b4  */
    /* JADX WARN: Removed duplicated region for block: B:929:0x16c0  */
    /* JADX WARN: Removed duplicated region for block: B:932:0x16cc  */
    /* JADX WARN: Removed duplicated region for block: B:935:0x16df  */
    /* JADX WARN: Removed duplicated region for block: B:959:0x16ce  */
    /* JADX WARN: Removed duplicated region for block: B:962:0x16c2  */
    /* JADX WARN: Removed duplicated region for block: B:963:0x16b6  */
    /* JADX WARN: Removed duplicated region for block: B:970:0x1629  */
    /* JADX WARN: Removed duplicated region for block: B:976:0x01b7 A[EDGE_INSN: B:976:0x01b7->B:899:0x01b7 BREAK  A[LOOP:2: B:48:0x01a9->B:57:0x15c6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:977:0x0174  */
    /* JADX WARN: Type inference failed for: r0v264, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v133 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v49 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(jt7 jt7Var, String str, long j, long j2, String str2, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        boolean z4;
        bm6 bm6Var;
        boolean z5;
        long e;
        boolean z6;
        bm6 bm6Var2;
        int size;
        ArrayList arrayList;
        boolean z7;
        bm6 bm6Var3;
        ArrayList arrayList2;
        Notification notification;
        String str3;
        int i4;
        int size2;
        int i5;
        HashMap hashMap;
        bm6 bm6Var4;
        Notification notification2;
        ArrayList arrayList3;
        boolean z8;
        int i6;
        boolean z9;
        Notification notification3;
        int i7;
        long j3;
        bm6 bm6Var5;
        long j4;
        long j5;
        int j1;
        z77 z77Var;
        ArrayList arrayList4;
        bm6 bm6Var6;
        int i8;
        Integer num;
        bm6 bm6Var7;
        Notification notification4;
        bm6 bm6Var8;
        Integer num2;
        int i9;
        String str4;
        int i10;
        long j6;
        tu7 tu7Var;
        s8d s8dVar;
        s8d s8dVar2;
        String L0;
        iqb iqbVar;
        TLRPC.FileLocation fileLocation;
        boolean z10;
        boolean z11;
        boolean z12;
        SharedPreferences sharedPreferences;
        bm6 bm6Var9;
        ArrayList arrayList5;
        long j7;
        iqb O0;
        String u;
        int i11;
        s8d s8dVar3;
        s8d s8dVar4;
        TLRPC.FileLocation fileLocation2;
        long j8;
        String r;
        TLRPC.FileLocation fileLocation3;
        String L02;
        Notification notification5;
        int i12;
        File file;
        Bitmap bitmap;
        int i13;
        Bitmap bitmap2;
        long j9;
        String str5;
        String str6;
        iqb iqbVar2;
        File file2;
        int i14;
        String str7;
        String str8;
        s8d s8dVar5;
        ?? r4;
        boolean z13;
        String Z;
        ys7 b;
        Integer num3;
        tu7 tu7Var2;
        String format;
        int i15;
        long j10;
        ys7 ys7Var;
        rt7 rt7Var;
        int i16;
        long j11;
        long j12;
        Bitmap bitmap3;
        String str9;
        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList6;
        int i17;
        tu7 tu7Var3;
        String str10;
        String[] strArr;
        boolean[] zArr;
        int i18;
        int i19;
        long Z1;
        long j13;
        int i20;
        StringBuilder sb;
        String str11;
        z77 z77Var2;
        long j14;
        ArrayList arrayList7;
        IconCompat iconCompat;
        char c;
        int i21;
        int i22;
        File file3;
        wsb wsbVar;
        TLRPC.FileLocation fileLocation4;
        ArrayList arrayList8;
        q9d q9dVar;
        TLRPC.FileLocation fileLocation5;
        q9d q9dVar2;
        TLRPC.FileLocation fileLocation6;
        ArrayList arrayList9;
        bm6 bm6Var10;
        ArrayList arrayList10;
        char c2;
        ArrayList arrayList11;
        Uri uri2;
        File file4;
        Uri c3;
        long j15;
        z77 z77Var3;
        int i23;
        long j16;
        tu7 tu7Var4;
        Bitmap bitmap4;
        ys7 ys7Var2;
        String str12;
        ArrayList arrayList12;
        long j17;
        TL_keyboard.KeyboardInlineButton keyboardInlineButton;
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy;
        long j18;
        s8d s8dVar6;
        long j19;
        String str13;
        long j20;
        String str14;
        long[] jArr2;
        int i24;
        Uri uri3;
        int i25;
        boolean z14;
        boolean z15;
        ArrayList arrayList13;
        Integer num4;
        iqb iqbVar3;
        long j21;
        boolean z16;
        jt7 jt7Var2;
        String str15;
        int size3;
        int i26;
        int i27;
        fac facVar;
        TLRPC.ReplyMarkup replyMarkup;
        Intent intent;
        ArrayList arrayList14;
        boolean z17;
        ?? r5;
        String G;
        TLRPC.FileLocation fileLocation7;
        IconCompat iconCompat2;
        int i28;
        IconCompat iconCompat3;
        int i29;
        Bitmap bitmap5;
        String G2;
        q9d q9dVar3;
        TLRPC.FileLocation fileLocation8;
        qe4.b("showExtraNotifications pushMessages.size()=" + this.a.size());
        if (Build.VERSION.SDK_INT >= 26) {
            z4 = z3;
            jt7Var.y = i0(j, j2, str2, jArr, i, uri, i2, z, z2, z4, i3);
        } else {
            z4 = z3;
        }
        jt7Var.f(8, z4);
        Notification b2 = jt7Var.b();
        SharedPreferences d = getAccountInstance().d();
        ArrayList arrayList15 = new ArrayList();
        if (!this.H.isEmpty()) {
            arrayList15.add(new tu7(0L, 0L, true));
        }
        bm6 bm6Var11 = new bm6();
        int i30 = 0;
        for (int i31 = 0; i31 < this.a.size(); i31++) {
            z77 z77Var4 = (z77) this.a.get(i31);
            long D0 = z77Var4.D0();
            long i210 = z77.i2(this.currentAccount, z77Var4.k, getMessagesController().A2(z77Var4));
            int i32 = d.getInt("dismissDate" + D0, 0);
            if (z77Var4.K || z77Var4.k.date > i32) {
                ArrayList arrayList16 = (ArrayList) bm6Var11.f(D0);
                if (arrayList16 == null) {
                    arrayList16 = zo6.s(bm6Var11, D0);
                    qe4.b("showExtraNotifications: sortedDialogs += " + D0);
                    arrayList15.add(new tu7(D0, i210, false));
                }
                arrayList16.add(z77Var4);
            } else {
                StringBuilder o = qp8.o(D0, "showExtraNotifications: dialog ", " is skipped, message date (");
                o.append(z77Var4.k.date);
                o.append(" <= ");
                o.append(i32);
                o.append(")");
                qe4.b(o.toString());
            }
        }
        bm6 bm6Var12 = new bm6();
        int i33 = 0;
        while (true) {
            int m = this.h.m();
            bm6Var = this.h;
            if (i33 >= m) {
                break;
            }
            bm6Var12.k(bm6Var.j(i33), (Integer) this.h.n(i33));
            i33++;
        }
        bm6Var.b();
        ArrayList arrayList17 = new ArrayList();
        int i34 = Build.VERSION.SDK_INT;
        if (i34 > 27) {
            if (arrayList15.size() <= (this.H.isEmpty() ? 1 : 2)) {
                z5 = false;
                if (z5 && i34 >= 26) {
                    c();
                }
                e = getUserConfig().e();
                z6 = !pm.q2() || oia.A;
                qe4.b("showExtraNotifications: passcode=" + (oia.q.length() <= 0) + " waitingForPasscode=" + z6 + " selfUserId=" + e + " useSummaryNotification=" + z5);
                bm6Var2 = new bm6();
                size = arrayList15.size();
                arrayList = arrayList17;
                while (true) {
                    if (i30 >= size) {
                        break;
                    }
                    if (arrayList.size() >= 7) {
                        qe4.b("showExtraNotifications: break from holders, count over 7");
                        break;
                    }
                    tu7 tu7Var5 = (tu7) arrayList15.get(i30);
                    arrayList3 = arrayList15;
                    String str16 = "showExtraNotifications: [";
                    if (tu7Var5.c) {
                        ArrayList arrayList18 = new ArrayList();
                        if (this.H.isEmpty()) {
                            StringBuilder sb2 = new StringBuilder("showExtraNotifications: [");
                            z8 = z6;
                            sb2.append(tu7Var5.a);
                            sb2.append("] continue; story but storyPushMessages is empty");
                            qe4.b(sb2.toString());
                            z9 = z5;
                            notification5 = b2;
                            sharedPreferences = d;
                            bm6Var8 = bm6Var11;
                            i7 = i30;
                            bm6Var7 = bm6Var12;
                            bm6Var9 = bm6Var2;
                            i6 = size;
                            j7 = e;
                            arrayList5 = arrayList;
                            i30 = i7 + 1;
                            arrayList = arrayList5;
                            arrayList15 = arrayList3;
                            z5 = z9;
                            z6 = z8;
                            size = i6;
                            bm6Var12 = bm6Var7;
                            bm6Var11 = bm6Var8;
                            d = sharedPreferences;
                            e = j7;
                            b2 = notification5;
                            bm6Var2 = bm6Var9;
                        } else {
                            z8 = z6;
                            i6 = size;
                            long j22 = ((uu7) this.H.get(0)).a;
                            int i35 = 0;
                            for (Iterator it = ((uu7) this.H.get(0)).c.keySet().iterator(); it.hasNext(); it = it) {
                                i35 = Math.max(i35, ((Integer) it.next()).intValue());
                            }
                            z9 = z5;
                            arrayList4 = arrayList18;
                            i7 = i30;
                            j5 = j22;
                            j3 = e;
                            bm6Var5 = bm6Var11;
                            j1 = i35;
                            j4 = 0;
                            notification3 = b2;
                            z77Var = null;
                        }
                    } else {
                        z8 = z6;
                        i6 = size;
                        long j23 = tu7Var5.a;
                        z9 = z5;
                        notification3 = b2;
                        long j24 = tu7Var5.b;
                        ArrayList arrayList19 = (ArrayList) bm6Var11.f(j23);
                        i7 = i30;
                        j3 = e;
                        bm6Var5 = bm6Var11;
                        j4 = j24;
                        j5 = j23;
                        j1 = ((z77) arrayList19.get(0)).j1();
                        z77Var = (z77) arrayList19.get(0);
                        arrayList4 = arrayList19;
                    }
                    Integer num5 = (Integer) bm6Var12.f(tu7Var5.a);
                    if (tu7Var5.c) {
                        num = 2147483646;
                        bm6Var6 = bm6Var5;
                        i8 = 32;
                    } else {
                        bm6Var6 = bm6Var5;
                        i8 = 32;
                        long j25 = tu7Var5.a;
                        if (num5 == null) {
                            num5 = Integer.valueOf(((int) j25) + ((int) (j25 >> 32)));
                        } else {
                            bm6Var12.l(j25);
                        }
                        num = num5;
                    }
                    bm6Var7 = bm6Var12;
                    int i36 = 0;
                    for (int i37 = 0; i37 < arrayList4.size(); i37++) {
                        if (i36 < ((z77) arrayList4.get(i37)).k.date) {
                            i36 = ((z77) arrayList4.get(i37)).k.date;
                        }
                    }
                    if (tu7Var5.c) {
                        notification4 = notification3;
                        s8d b22 = getMessagesController().b2(Long.valueOf(j5));
                        bm6Var8 = bm6Var6;
                        if (this.H.size() == 1) {
                            G2 = b22 != null ? iif.j(b22) : ((uu7) this.H.get(0)).b;
                            num2 = num;
                        } else {
                            num2 = num;
                            G2 = rf6.G(this.H.size(), "Stories", new Object[0]);
                        }
                        if (b22 == null || (q9dVar3 = b22.photo) == null || (fileLocation8 = q9dVar3.photo_small) == null) {
                            i9 = i36;
                        } else {
                            i9 = i36;
                            if (fileLocation8.volume_id != 0 && fileLocation8.local_id != 0) {
                                str4 = "Stories";
                                i10 = j1;
                                fileLocation = fileLocation8;
                                j6 = j5;
                                z10 = false;
                                z11 = false;
                                z12 = false;
                                tu7Var = tu7Var5;
                                L0 = G2;
                                iqbVar = null;
                                s8dVar2 = b22;
                            }
                        }
                        str4 = "Stories";
                        L0 = G2;
                        i10 = j1;
                        j6 = j5;
                        iqbVar = null;
                        fileLocation = null;
                        z10 = false;
                        z11 = false;
                        z12 = false;
                        tu7Var = tu7Var5;
                        s8dVar2 = b22;
                    } else {
                        notification4 = notification3;
                        bm6Var8 = bm6Var6;
                        num2 = num;
                        i9 = i36;
                        if (nth.B(j5)) {
                            str4 = "Stories";
                            i10 = j1;
                            j6 = j5;
                            tu7Var = tu7Var5;
                            if (j6 != r0) {
                                int h = nth.h(j6);
                                TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf(h));
                                if (c1 != null) {
                                    s8dVar = getMessagesController().b2(Long.valueOf(c1.user_id));
                                    if (s8dVar == null) {
                                        if (n21.a) {
                                            qe4.l("not found secret chat user to show dialog notification " + c1.user_id);
                                        }
                                    }
                                } else if (n21.a) {
                                    qe4.l("not found secret chat to show dialog notification " + h);
                                }
                                sharedPreferences = d;
                                bm6Var9 = bm6Var2;
                                arrayList5 = arrayList;
                                j7 = j3;
                                notification5 = notification4;
                            } else {
                                s8dVar = null;
                            }
                            s8dVar2 = s8dVar;
                            L0 = rf6.L0(2131745222);
                            iqbVar = null;
                            fileLocation = null;
                            z10 = false;
                            z11 = false;
                            z12 = false;
                        } else {
                            boolean z18 = (z77Var == null || z77Var.I || z77Var.J || j5 == 777000) ? false : true;
                            if (nth.D(j5)) {
                                s8d b23 = getMessagesController().b2(Long.valueOf(j5));
                                if (b23 != null) {
                                    j8 = j5;
                                    r = iif.r(b23);
                                    z10 = z18;
                                    q9d q9dVar4 = b23.photo;
                                    if (q9dVar4 == null || (fileLocation3 = q9dVar4.photo_small) == null) {
                                        str4 = "Stories";
                                    } else {
                                        str4 = "Stories";
                                        tu7Var = tu7Var5;
                                        if (fileLocation3.volume_id != 0) {
                                        }
                                        fileLocation3 = null;
                                        if (j8 != 489001) {
                                            L02 = rf6.L0(2131753076);
                                        } else if (j8 == 489000) {
                                            L02 = rf6.L0(2131743029);
                                        } else if (iif.A(j8)) {
                                            L02 = rf6.L0(2131745795);
                                        } else if (j8 == j3) {
                                            L02 = rf6.L0(2131748133);
                                        } else {
                                            s8dVar3 = b23;
                                            i11 = j1;
                                            j6 = j8;
                                            u = r;
                                            z11 = false;
                                            z12 = false;
                                            fileLocation = fileLocation3;
                                            O0 = null;
                                            if (j6 == 489000 || z77Var == null || z77Var.a1() == null) {
                                                s8dVar4 = s8dVar3;
                                                i10 = i11;
                                            } else {
                                                Long a1 = z77Var.a1();
                                                s8dVar4 = s8dVar3;
                                                i10 = i11;
                                                long longValue = a1.longValue();
                                                if (nth.D(longValue)) {
                                                    q9d q9dVar5 = getMessagesController().b2(a1).photo;
                                                    if (q9dVar5 != null && (fileLocation2 = q9dVar5.photo_small) != null) {
                                                        L0 = u;
                                                        if (fileLocation2.volume_id != 0) {
                                                        }
                                                        iqbVar = O0;
                                                        s8dVar2 = s8dVar4;
                                                        if (j6 == 489000) {
                                                            z10 = false;
                                                        }
                                                    }
                                                } else {
                                                    L0 = u;
                                                    wsb wsbVar2 = getMessagesController().O0(Long.valueOf(-longValue)).photo;
                                                    if (wsbVar2 != null) {
                                                        fileLocation2 = wsbVar2.photo_small;
                                                        if (fileLocation2 != null) {
                                                            if (fileLocation2.volume_id != 0) {
                                                            }
                                                        }
                                                    }
                                                    iqbVar = O0;
                                                    s8dVar2 = s8dVar4;
                                                    if (j6 == 489000) {
                                                    }
                                                }
                                            }
                                            L0 = u;
                                            iqbVar = O0;
                                            s8dVar2 = s8dVar4;
                                            if (j6 == 489000) {
                                            }
                                        }
                                        u = L02;
                                        s8dVar3 = b23;
                                        fileLocation = fileLocation3;
                                        i11 = j1;
                                        j6 = j8;
                                        O0 = null;
                                        z11 = false;
                                        z12 = false;
                                        if (j6 == 489000) {
                                        }
                                        s8dVar4 = s8dVar3;
                                        i10 = i11;
                                        L0 = u;
                                        iqbVar = O0;
                                        s8dVar2 = s8dVar4;
                                        if (j6 == 489000) {
                                        }
                                    }
                                } else if (z77Var.w3()) {
                                    str4 = "Stories";
                                    r = z77Var.b;
                                    j8 = j5;
                                    z10 = z18;
                                } else {
                                    if (n21.a) {
                                        qe4.l("not found user to show dialog notification " + j5);
                                    }
                                    sharedPreferences = d;
                                    bm6Var9 = bm6Var2;
                                    arrayList5 = arrayList;
                                    j7 = j3;
                                    notification5 = notification4;
                                }
                                tu7Var = tu7Var5;
                                fileLocation3 = null;
                                if (j8 != 489001) {
                                }
                                u = L02;
                                s8dVar3 = b23;
                                fileLocation = fileLocation3;
                                i11 = j1;
                                j6 = j8;
                                O0 = null;
                                z11 = false;
                                z12 = false;
                                if (j6 == 489000) {
                                }
                                s8dVar4 = s8dVar3;
                                i10 = i11;
                                L0 = u;
                                iqbVar = O0;
                                s8dVar2 = s8dVar4;
                                if (j6 == 489000) {
                                }
                            } else {
                                str4 = "Stories";
                                long j26 = j5;
                                z10 = z18;
                                tu7Var = tu7Var5;
                                O0 = getMessagesController().O0(Long.valueOf(-j26));
                                if (O0 != null) {
                                    boolean z19 = O0.megagroup;
                                    boolean z20 = gd2.T(O0) && !O0.megagroup;
                                    u = u(O0);
                                    wsb wsbVar3 = O0.photo;
                                    if (wsbVar3 == null || (fileLocation = wsbVar3.photo_small) == null) {
                                        z11 = z19;
                                        z12 = z20;
                                    } else {
                                        z11 = z19;
                                        z12 = z20;
                                        if (fileLocation.volume_id != 0) {
                                        }
                                    }
                                    fileLocation = null;
                                    if (j4 != 0) {
                                        i11 = j1;
                                        j6 = j26;
                                        fyb g = getMessagesController().m4.g(O0.id, j4);
                                        if (g != null) {
                                            u = zo6.q(g.title, " in ", u, new StringBuilder());
                                        }
                                    } else {
                                        i11 = j1;
                                        j6 = j26;
                                    }
                                    if (z10) {
                                        z10 = gd2.q(O0);
                                    }
                                    s8dVar3 = null;
                                } else if (z77Var.w3()) {
                                    boolean N4 = z77Var.N4();
                                    String str17 = z77Var.b;
                                    z11 = N4;
                                    z12 = z77Var.f;
                                    j6 = j26;
                                    s8dVar3 = null;
                                    fileLocation = null;
                                    z10 = false;
                                    u = str17;
                                    i11 = j1;
                                } else {
                                    if (n21.a) {
                                        qe4.l("not found chat to show dialog notification " + j26);
                                    }
                                    sharedPreferences = d;
                                    bm6Var9 = bm6Var2;
                                    arrayList5 = arrayList;
                                    j7 = j3;
                                    notification5 = notification4;
                                }
                                if (j6 == 489000) {
                                }
                                s8dVar4 = s8dVar3;
                                i10 = i11;
                                L0 = u;
                                iqbVar = O0;
                                s8dVar2 = s8dVar4;
                                if (j6 == 489000) {
                                }
                            }
                        }
                        i30 = i7 + 1;
                        arrayList = arrayList5;
                        arrayList15 = arrayList3;
                        z5 = z9;
                        z6 = z8;
                        size = i6;
                        bm6Var12 = bm6Var7;
                        bm6Var11 = bm6Var8;
                        d = sharedPreferences;
                        e = j7;
                        b2 = notification5;
                        bm6Var2 = bm6Var9;
                    }
                    if (z77Var != null && z77Var.J && !d.getBoolean("EnableReactionsPreview", true)) {
                        L0 = rf6.L0(2131747553);
                        fileLocation = null;
                        z10 = false;
                    }
                    if (z8) {
                        L0 = nth.y(j6) ? rf6.L0(2131747553) : rf6.L0(2131747550);
                        fileLocation = null;
                        z10 = false;
                    }
                    if (fileLocation != null) {
                        getFileLoader().getClass();
                        i12 = 2131747550;
                        File N = le4.N(fileLocation, true);
                        if (Build.VERSION.SDK_INT < 28) {
                            BitmapDrawable y = sq5.z().y(fileLocation);
                            if (y != null) {
                                bitmap5 = y.getBitmap();
                            } else {
                                try {
                                    if (N.exists()) {
                                        float M = 160.0f / pm.M(50.0f);
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inSampleSize = M < 1.0f ? 1 : (int) M;
                                        bitmap5 = BitmapFactory.decodeFile(N.getAbsolutePath(), options);
                                    } else {
                                        bitmap5 = null;
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                            bitmap = bitmap5;
                            file = N;
                            if (iqbVar == null) {
                                if (file == null || !file.exists() || (i29 = Build.VERSION.SDK_INT) < 28) {
                                    i28 = i10;
                                    bitmap2 = bitmap;
                                    iconCompat3 = null;
                                } else {
                                    if (j6 == 489001) {
                                        iconCompat3 = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
                                    } else {
                                        if (i29 >= 28) {
                                            try {
                                                iconCompat3 = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(file), new nu7()));
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        iconCompat3 = null;
                                    }
                                    i28 = i10;
                                    bitmap2 = bitmap;
                                }
                                long j27 = -iqbVar.id;
                                sharedPreferences = d;
                                kc8 kc8Var = new kc8();
                                kc8Var.a = L0;
                                kc8Var.b = iconCompat3;
                                i13 = i28;
                                kc8Var.c = null;
                                kc8Var.d = null;
                                kc8Var.e = false;
                                kc8Var.f = false;
                                bm6Var2.k(j27, kc8Var);
                            } else {
                                sharedPreferences = d;
                                i13 = i10;
                                bitmap2 = bitmap;
                            }
                            if (!(z12 || z11) || !z10 || oia.A || j3 == j6 || iif.A(j6)) {
                                str5 = "max_id";
                                str6 = "dialog_id";
                                s8dVar5 = s8dVar2;
                                i14 = i13;
                                str7 = L0;
                                str8 = "currentAccount";
                                j9 = j6;
                                iqbVar2 = iqbVar;
                                file2 = file;
                            } else {
                                j9 = j6;
                                if (gg7.w1(this.currentAccount).Q1(j9) > 0) {
                                    iqbVar2 = iqbVar;
                                    file2 = file;
                                    Intent intent2 = new Intent(a.b, (Class<?>) WearReplyReceiver.class);
                                    intent2.putExtra("dialog_id", j9);
                                    int i38 = i13;
                                    intent2.putExtra("max_id", i38);
                                    intent2.putExtra("topic_id", j4);
                                    str7 = L0;
                                    str8 = "currentAccount";
                                    intent2.putExtra(str8, this.currentAccount);
                                    if (arrayList4.isEmpty()) {
                                        str5 = "max_id";
                                        s8dVar5 = s8dVar2;
                                    } else {
                                        ArrayList arrayList20 = new ArrayList();
                                        str5 = "max_id";
                                        s8dVar5 = s8dVar2;
                                        for (int i39 = 0; i39 < arrayList4.size(); i39++) {
                                            z77 z77Var5 = (z77) arrayList4.get(i39);
                                            if (z77Var5 != null && z77Var5.d5() && z77Var5.f3() && !z77Var5.b4()) {
                                                arrayList20.add(Integer.valueOf(z77Var5.j1()));
                                            }
                                        }
                                        if (!arrayList20.isEmpty()) {
                                            int size4 = arrayList20.size();
                                            int[] iArr = new int[size4];
                                            i14 = i38;
                                            for (int i40 = 0; i40 < size4; i40++) {
                                                iArr[i40] = ((Integer) arrayList20.get(i40)).intValue();
                                            }
                                            intent2.putExtra("voice_msg_ids", iArr);
                                            PendingIntent broadcast = PendingIntent.getBroadcast(a.b, num2.intValue(), intent2, 167772160);
                                            ge9 ge9Var = new ge9(rf6.L0(2131745792), new Bundle(), new HashSet());
                                            if (nth.y(j9)) {
                                                r4 = 1;
                                                z13 = false;
                                                Z = rf6.Z(2131745773, str7);
                                            } else {
                                                r4 = 1;
                                                z13 = false;
                                                Z = rf6.Z(2131745780, str7);
                                            }
                                            str6 = "dialog_id";
                                            xs7 xs7Var = new xs7(R.drawable.ic_reply_icon, broadcast, Z);
                                            xs7Var.d = r4;
                                            xs7Var.g = r4;
                                            xs7Var.a(ge9Var);
                                            xs7Var.h = z13;
                                            b = xs7Var.b();
                                            num3 = (Integer) this.f.f(j9);
                                            if (num3 == null) {
                                                num3 = 0;
                                            }
                                            tu7Var2 = tu7Var;
                                            int size5 = tu7Var2.c ? this.H.size() : Math.max(num3.intValue(), arrayList4.size());
                                            format = (size5 > 1 || Build.VERSION.SDK_INT >= 28) ? str7 : String.format("%1$s (%2$d)", str7, Integer.valueOf(size5));
                                            String str18 = str8;
                                            long j28 = j3;
                                            kc8 kc8Var2 = (kc8) bm6Var2.f(j28);
                                            i15 = Build.VERSION.SDK_INT;
                                            if (i15 >= 28 || kc8Var2 != null) {
                                                j10 = j4;
                                                ys7Var = b;
                                            } else {
                                                ys7Var = b;
                                                s8d b24 = getMessagesController().b2(Long.valueOf(j28));
                                                if (b24 == null) {
                                                    b24 = getUserConfig().f();
                                                }
                                                if (b24 != null) {
                                                    try {
                                                        q9d q9dVar6 = b24.photo;
                                                        if (q9dVar6 != null && (fileLocation7 = q9dVar6.photo_small) != null) {
                                                            j10 = j4;
                                                            try {
                                                                if (fileLocation7.volume_id != 0 && fileLocation7.local_id != 0) {
                                                                    String L03 = rf6.L0(2131750383);
                                                                    le4 fileLoader = getFileLoader();
                                                                    TLRPC.FileLocation fileLocation9 = b24.photo.photo_small;
                                                                    fileLoader.getClass();
                                                                    File N2 = le4.N(fileLocation9, true);
                                                                    if (getUserConfig().e() == 489001) {
                                                                        iconCompat2 = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
                                                                    } else {
                                                                        if (N2 != null && i15 >= 28) {
                                                                            try {
                                                                                iconCompat2 = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(N2), new nu7()));
                                                                            } catch (Throwable unused3) {
                                                                            }
                                                                        }
                                                                        iconCompat2 = null;
                                                                    }
                                                                    kc8 kc8Var3 = new kc8();
                                                                    kc8Var3.a = L03;
                                                                    kc8Var3.b = iconCompat2;
                                                                    kc8Var3.c = null;
                                                                    kc8Var3.d = null;
                                                                    kc8Var3.e = false;
                                                                    kc8Var3.f = false;
                                                                    try {
                                                                        bm6Var2.k(j28, kc8Var3);
                                                                        kc8Var2 = kc8Var3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        kc8Var2 = kc8Var3;
                                                                        qe4.f(th);
                                                                        kc8 kc8Var4 = kc8Var2;
                                                                        if (kc8Var4 == null) {
                                                                        }
                                                                        i16 = Build.VERSION.SDK_INT;
                                                                        if (i16 >= 28) {
                                                                        }
                                                                        rt7Var.h = format;
                                                                        rt7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && nth.y(j9)) || iif.A(j9));
                                                                        StringBuilder sb3 = new StringBuilder();
                                                                        String[] strArr2 = new String[1];
                                                                        boolean[] zArr2 = new boolean[1];
                                                                        if (tu7Var2.c) {
                                                                        }
                                                                        tu7 tu7Var6 = tu7Var2;
                                                                        StringBuilder sb4 = sb3;
                                                                        bm6 bm6Var13 = bm6Var2;
                                                                        j15 = j10;
                                                                        ArrayList arrayList21 = arrayList4;
                                                                        z77Var3 = z77Var;
                                                                        Intent intent3 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                                                        intent3.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                                        intent3.setFlags(67108864);
                                                                        intent3.addCategory("android.intent.category.LAUNCHER");
                                                                        if (z77Var3 != null) {
                                                                        }
                                                                        i23 = i17;
                                                                        j16 = j12;
                                                                        tu7Var4 = tu7Var6;
                                                                        if (!tu7Var4.c) {
                                                                        }
                                                                        qp8.r(j15, qp8.o(j16, "show extra notifications chatId ", " topicId "));
                                                                        if (j15 != 0) {
                                                                        }
                                                                        intent3.putExtra(str18, this.currentAccount);
                                                                        PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent3, 1140850688);
                                                                        sca scaVar = new sca((byte) 13);
                                                                        ys7 ys7Var3 = ys7Var;
                                                                        if (ys7Var != null) {
                                                                        }
                                                                        int i41 = i23;
                                                                        Intent intent4 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                                                        intent4.addFlags(i8);
                                                                        intent4.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                                                        intent4.putExtra(str6, j16);
                                                                        int i42 = i14;
                                                                        intent4.putExtra(str5, i42);
                                                                        intent4.putExtra(str18, this.currentAccount);
                                                                        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList22 = arrayList6;
                                                                        bitmap4 = bitmap3;
                                                                        xs7 xs7Var2 = new xs7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent4, 167772160), rf6.L0(2131748287));
                                                                        xs7Var2.g = (byte) 2;
                                                                        xs7Var2.h = false;
                                                                        ys7 b3 = xs7Var2.b();
                                                                        if (!nth.B(j16)) {
                                                                        }
                                                                        if (str12 != null) {
                                                                        }
                                                                        long j29 = j11;
                                                                        scaVar.e = zo6.n(j29, "tgaccount");
                                                                        j7 = j29;
                                                                        if (tu7Var4.c) {
                                                                        }
                                                                        jt7 jt7Var3 = new jt7(a.b);
                                                                        jt7Var3.e(str9);
                                                                        String str19 = str9;
                                                                        jt7Var3.F.icon = R.drawable.notification;
                                                                        jt7Var3.d(sb4.toString());
                                                                        jt7Var3.f(16, true);
                                                                        jt7Var3.i = !tu7Var4.c ? this.H.size() : arrayList12.size();
                                                                        jt7Var3.w = -15618822;
                                                                        jt7Var3.r = false;
                                                                        jt7Var3.F.when = j17;
                                                                        jt7Var3.k = true;
                                                                        jt7Var3.i(rt7Var);
                                                                        jt7Var3.g = activity;
                                                                        scaVar.n(jt7Var3);
                                                                        jt7Var3.s = String.valueOf(Long.MAX_VALUE - j17);
                                                                        jt7Var3.f(8, (z3 && j16 == j && j15 == j2) ? false : true);
                                                                        jt7Var3.u = "msg";
                                                                        intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                                        intent.putExtra("messageDate", i9);
                                                                        intent.putExtra("dialogId", j16);
                                                                        intent.putExtra(str18, this.currentAccount);
                                                                        if (tu7Var4.c) {
                                                                        }
                                                                        if (z77Var3 != null) {
                                                                        }
                                                                        jt7Var3.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                                                        if (z9) {
                                                                        }
                                                                        if (z77Var3 != null) {
                                                                        }
                                                                        keyboardInlineButton = null;
                                                                        tL_inlineButtonTypeCopy = null;
                                                                        if (keyboardInlineButton != null) {
                                                                        }
                                                                        j18 = tu7Var4.a;
                                                                        if (j18 != 489000) {
                                                                        }
                                                                        if (arrayList3.size() == 1) {
                                                                        }
                                                                        if (nth.B(j16)) {
                                                                        }
                                                                        if (bitmap4 != null) {
                                                                        }
                                                                        if (!pm.r2(false)) {
                                                                        }
                                                                        if (iqbVar2 == null) {
                                                                        }
                                                                        s8dVar6 = s8dVar5;
                                                                        boolean z21 = z9;
                                                                        Notification notification6 = notification4;
                                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                                        }
                                                                        qe4.b("showExtraNotifications: holders.add " + j16);
                                                                        int intValue = num2.intValue();
                                                                        boolean z22 = tu7Var4.c;
                                                                        if (file2 != null) {
                                                                        }
                                                                        su7 su7Var = new su7(this, intValue, j19, z22, j21, str15, s8dVar6, iqbVar3, jt7Var2, str13, j20, str14, jArr2, i24, uri3, i25, z14, z16, z15, i3);
                                                                        arrayList5 = arrayList13;
                                                                        arrayList5.add(su7Var);
                                                                        this.h.k(j19, num4);
                                                                        i30 = i7 + 1;
                                                                        arrayList = arrayList5;
                                                                        arrayList15 = arrayList3;
                                                                        z5 = z9;
                                                                        z6 = z8;
                                                                        size = i6;
                                                                        bm6Var12 = bm6Var7;
                                                                        bm6Var11 = bm6Var8;
                                                                        d = sharedPreferences;
                                                                        e = j7;
                                                                        b2 = notification5;
                                                                        bm6Var2 = bm6Var9;
                                                                    }
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        j10 = j4;
                                                    }
                                                }
                                                j10 = j4;
                                            }
                                            kc8 kc8Var42 = kc8Var2;
                                            rt7Var = (kc8Var42 == null && (z77Var != null || !(z77Var.k.action instanceof cbc))) ? new rt7(kc8Var42) : new rt7();
                                            i16 = Build.VERSION.SDK_INT;
                                            if (i16 >= 28 || ((nth.y(j9) && !z12) || iif.A(j9))) {
                                                rt7Var.h = format;
                                            }
                                            rt7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && nth.y(j9)) || iif.A(j9));
                                            StringBuilder sb32 = new StringBuilder();
                                            String[] strArr22 = new String[1];
                                            boolean[] zArr22 = new boolean[1];
                                            if (tu7Var2.c) {
                                                j11 = j28;
                                                int size6 = arrayList4.size() - 1;
                                                ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList23 = null;
                                                int i43 = 0;
                                                while (size6 >= 0) {
                                                    int i44 = size6;
                                                    z77 z77Var6 = (z77) arrayList4.get(size6);
                                                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList24 = arrayList23;
                                                    int i45 = i43;
                                                    long i211 = z77.i2(this.currentAccount, z77Var6.k, getMessagesController().A2(z77Var6));
                                                    if (j10 != i211) {
                                                        StringBuilder o2 = qp8.o(j9, str16, "] continue; topic id is not equal: topicId=");
                                                        tu7Var3 = tu7Var2;
                                                        str10 = str16;
                                                        long j30 = j10;
                                                        o2.append(j30);
                                                        o2.append(" messageTopicId=");
                                                        o2.append(i211);
                                                        o2.append("; selfId=");
                                                        o2.append(getUserConfig().e());
                                                        qe4.b(o2.toString());
                                                        arrayList9 = arrayList4;
                                                        z77Var2 = z77Var;
                                                        j13 = j30;
                                                        sb = sb32;
                                                        strArr = strArr22;
                                                        zArr = zArr22;
                                                    } else {
                                                        tu7Var3 = tu7Var2;
                                                        str10 = str16;
                                                        long j31 = j10;
                                                        String s = s(z77Var6, strArr22, zArr22);
                                                        int i46 = (j9 > 489001L ? 1 : (j9 == 489001L ? 0 : -1));
                                                        if (i46 == 0) {
                                                            strArr22[0] = rf6.L0(2131753076);
                                                            strArr = strArr22;
                                                            zArr = zArr22;
                                                            i18 = 2131747494;
                                                        } else if (j9 != 489000 || z77Var6.a1() == null) {
                                                            strArr = strArr22;
                                                            zArr = zArr22;
                                                            i18 = 2131747494;
                                                            if (j9 == j11) {
                                                                strArr[0] = str7;
                                                            } else if (nth.y(j9) && z77Var6.k.from_scheduled) {
                                                                strArr[0] = rf6.L0(2131747494);
                                                            }
                                                        } else {
                                                            i18 = 2131747494;
                                                            strArr = strArr22;
                                                            zArr = zArr22;
                                                            strArr[0] = getMessagesController().D1(z77Var6.a1().longValue());
                                                        }
                                                        if (s == null) {
                                                            if (n21.a) {
                                                                qe4.l("message text is null for " + z77Var6.j1() + " did = " + z77Var6.D0());
                                                            }
                                                            arrayList9 = arrayList4;
                                                            z77Var2 = z77Var;
                                                            j13 = j31;
                                                            sb = sb32;
                                                        } else {
                                                            if (sb32.length() > 0) {
                                                                sb32.append("\n\n");
                                                            }
                                                            if (j9 != j11 && z77Var6.k.from_scheduled && nth.D(j9)) {
                                                                s = String.format("%1$s: %2$s", rf6.L0(i18), s);
                                                                sb32.append(s);
                                                            } else {
                                                                String str20 = strArr[0];
                                                                if (str20 != null) {
                                                                    sb32.append(String.format("%1$s: %2$s", str20, s));
                                                                } else {
                                                                    sb32.append(s);
                                                                }
                                                            }
                                                            String str21 = s;
                                                            int i47 = (j9 > 489000L ? 1 : (j9 == 489000L ? 0 : -1));
                                                            if (i47 != 0 || z77Var6.a1() == null) {
                                                                if (nth.D(j9)) {
                                                                    i19 = i46;
                                                                } else {
                                                                    i19 = i46;
                                                                    if (z12) {
                                                                        Z1 = -j9;
                                                                    } else if (nth.y(j9)) {
                                                                        Z1 = z77Var6.Z1();
                                                                    }
                                                                }
                                                                Z1 = j9;
                                                            } else {
                                                                i19 = i46;
                                                                Z1 = z77Var6.a1().longValue();
                                                            }
                                                            j13 = j31;
                                                            kc8 kc8Var5 = (kc8) bm6Var2.f(Z1 + (j31 << 16));
                                                            String str22 = strArr[0];
                                                            if (str22 == null) {
                                                                if (z8) {
                                                                    i20 = i47;
                                                                    if (!nth.y(j9)) {
                                                                        sb = sb32;
                                                                        if (Build.VERSION.SDK_INT > 27) {
                                                                            str11 = rf6.L0(i12);
                                                                        }
                                                                    } else if (z12) {
                                                                        sb = sb32;
                                                                        if (Build.VERSION.SDK_INT > 27) {
                                                                            str11 = rf6.L0(2131747553);
                                                                        }
                                                                    } else {
                                                                        sb = sb32;
                                                                        str11 = rf6.L0(2131747552);
                                                                    }
                                                                } else {
                                                                    i20 = i47;
                                                                    sb = sb32;
                                                                }
                                                                str11 = "";
                                                            } else {
                                                                i20 = i47;
                                                                sb = sb32;
                                                                str11 = str22;
                                                            }
                                                            if (kc8Var5 == null || !TextUtils.equals(kc8Var5.a, str11)) {
                                                                if (!zArr[0] || nth.B(j9) || (i21 = Build.VERSION.SDK_INT) < 28) {
                                                                    z77Var2 = z77Var;
                                                                    j14 = j9;
                                                                    arrayList7 = arrayList4;
                                                                } else {
                                                                    if (nth.D(j9) || z12) {
                                                                        i22 = i19;
                                                                        j14 = j9;
                                                                        file3 = file2;
                                                                    } else {
                                                                        j14 = j9;
                                                                        long Z12 = z77Var6.Z1();
                                                                        i22 = i19;
                                                                        s8d b25 = getMessagesController().b2(Long.valueOf(Z12));
                                                                        if (b25 == null && (b25 = getMessagesStorage().l0(Z12)) != null) {
                                                                            getMessagesController().n4(b25, true, false);
                                                                        }
                                                                        if (b25 == null || (q9dVar2 = b25.photo) == null || (fileLocation6 = q9dVar2.photo_small) == null || fileLocation6.volume_id == 0 || fileLocation6.local_id == 0) {
                                                                            file3 = null;
                                                                        } else {
                                                                            le4 fileLoader2 = getFileLoader();
                                                                            TLRPC.FileLocation fileLocation10 = b25.photo.photo_small;
                                                                            fileLoader2.getClass();
                                                                            file3 = le4.N(fileLocation10, true);
                                                                        }
                                                                    }
                                                                    if (file3 != null || i20 != 0 || z77Var6.a1() == null) {
                                                                        z77Var2 = z77Var;
                                                                        arrayList7 = arrayList4;
                                                                    } else if (Z1 >= 0) {
                                                                        s8d b26 = getMessagesController().b2(Long.valueOf(Z1));
                                                                        if (b26 == null || (q9dVar = b26.photo) == null || (fileLocation5 = q9dVar.photo_small) == null) {
                                                                            arrayList8 = arrayList4;
                                                                            z77Var2 = z77Var;
                                                                        } else {
                                                                            arrayList8 = arrayList4;
                                                                            z77Var2 = z77Var;
                                                                            if (fileLocation5.volume_id != 0 && fileLocation5.local_id != 0) {
                                                                                le4 fileLoader3 = getFileLoader();
                                                                                TLRPC.FileLocation fileLocation11 = b26.photo.photo_small;
                                                                                fileLoader3.getClass();
                                                                                file3 = le4.N(fileLocation11, true);
                                                                            }
                                                                        }
                                                                        arrayList7 = arrayList8;
                                                                    } else {
                                                                        z77Var2 = z77Var;
                                                                        arrayList7 = arrayList4;
                                                                        iqb O02 = getMessagesController().O0(Long.valueOf(-Z1));
                                                                        if (O02 != null && (wsbVar = O02.photo) != null && (fileLocation4 = wsbVar.photo_small) != null && fileLocation4.volume_id != 0 && fileLocation4.local_id != 0) {
                                                                            le4 fileLoader4 = getFileLoader();
                                                                            TLRPC.FileLocation fileLocation12 = O02.photo.photo_small;
                                                                            fileLoader4.getClass();
                                                                            file3 = le4.N(fileLocation12, true);
                                                                        }
                                                                    }
                                                                    if (i22 == 0) {
                                                                        iconCompat = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
                                                                    } else if (file3 != null && i21 >= 28) {
                                                                        try {
                                                                            iconCompat = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(file3), new nu7()));
                                                                        } catch (Throwable unused4) {
                                                                        }
                                                                    }
                                                                    kc8Var5 = new kc8();
                                                                    kc8Var5.a = str11;
                                                                    kc8Var5.b = iconCompat;
                                                                    kc8Var5.c = null;
                                                                    kc8Var5.d = null;
                                                                    c = 0;
                                                                    kc8Var5.e = false;
                                                                    kc8Var5.f = false;
                                                                    bm6Var2.k(Z1, kc8Var5);
                                                                }
                                                                iconCompat = null;
                                                                kc8Var5 = new kc8();
                                                                kc8Var5.a = str11;
                                                                kc8Var5.b = iconCompat;
                                                                kc8Var5.c = null;
                                                                kc8Var5.d = null;
                                                                c = 0;
                                                                kc8Var5.e = false;
                                                                kc8Var5.f = false;
                                                                bm6Var2.k(Z1, kc8Var5);
                                                            } else {
                                                                z77Var2 = z77Var;
                                                                j14 = j9;
                                                                c = 0;
                                                                arrayList7 = arrayList4;
                                                            }
                                                            if (nth.B(j14)) {
                                                                arrayList9 = arrayList7;
                                                                bm6Var10 = bm6Var2;
                                                                qt7 qt7Var = new qt7(str21, z77Var6.k.date * 1000, kc8Var5);
                                                                ArrayList arrayList25 = rt7Var.e;
                                                                arrayList25.add(qt7Var);
                                                                if (arrayList25.size() > 25) {
                                                                    arrayList25.remove(0);
                                                                }
                                                            } else {
                                                                if (!zArr[c] || Build.VERSION.SDK_INT < 28 || ((ActivityManager) a.b.getSystemService("activity")).isLowRamDevice() || z8 || z77Var6.y4() || !(z77Var6.D == 1 || z77Var6.G4())) {
                                                                    arrayList9 = arrayList7;
                                                                    bm6Var10 = bm6Var2;
                                                                } else {
                                                                    le4 fileLoader5 = getFileLoader();
                                                                    fac facVar2 = z77Var6.k;
                                                                    fileLoader5.getClass();
                                                                    File O = le4.O(facVar2);
                                                                    if (O.exists() && z77Var6.E2()) {
                                                                        file4 = new File(O.getParentFile(), O.getName() + ".blur.jpg");
                                                                        if (file4.exists()) {
                                                                            arrayList9 = arrayList7;
                                                                            bm6Var10 = bm6Var2;
                                                                        } else {
                                                                            try {
                                                                                Bitmap decodeFile = BitmapFactory.decodeFile(O.getAbsolutePath());
                                                                                Bitmap D = Utilities.D(decodeFile);
                                                                                decodeFile.recycle();
                                                                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(D, decodeFile.getWidth(), decodeFile.getHeight(), true);
                                                                                Utilities.stackBlurBitmap(createScaledBitmap, 5);
                                                                                D.recycle();
                                                                                Canvas canvas = new Canvas(createScaledBitmap);
                                                                                arrayList9 = arrayList7;
                                                                                try {
                                                                                    this.j0.h(en2.p(-1, 82));
                                                                                    bm6Var10 = bm6Var2;
                                                                                } catch (Exception e2) {
                                                                                    e = e2;
                                                                                    bm6Var10 = bm6Var2;
                                                                                    qe4.f(e);
                                                                                    qt7 qt7Var2 = new qt7(str21, z77Var6.k.date * 1000, kc8Var5);
                                                                                    String str23 = z77Var6.G4() ? "image/webp" : "image/jpeg";
                                                                                    if (O.exists()) {
                                                                                    }
                                                                                    if (c3 != null) {
                                                                                    }
                                                                                    qt7 qt7Var3 = new qt7(str21, z77Var6.k.date * 1000, kc8Var5);
                                                                                    arrayList10 = rt7Var.e;
                                                                                    arrayList10.add(qt7Var3);
                                                                                    if (arrayList10.size() > 25) {
                                                                                    }
                                                                                    c2 = 0;
                                                                                    if (zArr[c2]) {
                                                                                    }
                                                                                    if (j14 == 777000) {
                                                                                    }
                                                                                    arrayList23 = arrayList24;
                                                                                    i43 = i45;
                                                                                    size6 = i44 - 1;
                                                                                    arrayList4 = arrayList9;
                                                                                    z77Var = z77Var2;
                                                                                    tu7Var2 = tu7Var3;
                                                                                    str16 = str10;
                                                                                    strArr22 = strArr;
                                                                                    zArr22 = zArr;
                                                                                    j10 = j13;
                                                                                    sb32 = sb;
                                                                                    j9 = j14;
                                                                                    bm6Var2 = bm6Var10;
                                                                                }
                                                                                try {
                                                                                    this.j0.setBounds(0, 0, createScaledBitmap.getWidth(), createScaledBitmap.getHeight());
                                                                                    this.j0.draw(canvas);
                                                                                    FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                                                                    createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                                                                                    fileOutputStream.close();
                                                                                    createScaledBitmap.recycle();
                                                                                    O = file4;
                                                                                } catch (Exception e3) {
                                                                                    e = e3;
                                                                                    qe4.f(e);
                                                                                    qt7 qt7Var22 = new qt7(str21, z77Var6.k.date * 1000, kc8Var5);
                                                                                    String str232 = z77Var6.G4() ? "image/webp" : "image/jpeg";
                                                                                    if (O.exists()) {
                                                                                    }
                                                                                    if (c3 != null) {
                                                                                    }
                                                                                    qt7 qt7Var32 = new qt7(str21, z77Var6.k.date * 1000, kc8Var5);
                                                                                    arrayList10 = rt7Var.e;
                                                                                    arrayList10.add(qt7Var32);
                                                                                    if (arrayList10.size() > 25) {
                                                                                    }
                                                                                    c2 = 0;
                                                                                    if (zArr[c2]) {
                                                                                    }
                                                                                    if (j14 == 777000) {
                                                                                    }
                                                                                    arrayList23 = arrayList24;
                                                                                    i43 = i45;
                                                                                    size6 = i44 - 1;
                                                                                    arrayList4 = arrayList9;
                                                                                    z77Var = z77Var2;
                                                                                    tu7Var2 = tu7Var3;
                                                                                    str16 = str10;
                                                                                    strArr22 = strArr;
                                                                                    zArr22 = zArr;
                                                                                    j10 = j13;
                                                                                    sb32 = sb;
                                                                                    j9 = j14;
                                                                                    bm6Var2 = bm6Var10;
                                                                                }
                                                                            } catch (Exception e4) {
                                                                                e = e4;
                                                                                arrayList9 = arrayList7;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        arrayList9 = arrayList7;
                                                                        bm6Var10 = bm6Var2;
                                                                        file4 = null;
                                                                    }
                                                                    qt7 qt7Var222 = new qt7(str21, z77Var6.k.date * 1000, kc8Var5);
                                                                    String str2322 = z77Var6.G4() ? "image/webp" : "image/jpeg";
                                                                    if (O.exists()) {
                                                                        try {
                                                                            Context context = a.b;
                                                                            StringBuilder sb5 = new StringBuilder();
                                                                            a.d();
                                                                            sb5.append("org.telegram.messenger.beta");
                                                                            sb5.append(".provider");
                                                                            c3 = FileProvider.c(context, sb5.toString(), O);
                                                                        } catch (Exception e5) {
                                                                            qe4.f(e5);
                                                                        }
                                                                    } else {
                                                                        if (getFileLoader().V(O.getName())) {
                                                                            Uri.Builder scheme = new Uri.Builder().scheme("content");
                                                                            String str24 = NotificationImageProvider.d;
                                                                            if (str24 == null) {
                                                                                a.d();
                                                                                str24 = "org.telegram.messenger.beta.notification_image_provider";
                                                                                NotificationImageProvider.d = "org.telegram.messenger.beta.notification_image_provider";
                                                                            }
                                                                            c3 = scheme.authority(str24).appendPath("msg_media_raw").appendPath(this.currentAccount + "").appendPath(O.getName()).appendQueryParameter("final_path", O.getAbsolutePath()).build();
                                                                        }
                                                                        c3 = null;
                                                                    }
                                                                    if (c3 != null) {
                                                                        qt7Var222.e = str2322;
                                                                        qt7Var222.f = c3;
                                                                        ArrayList arrayList26 = rt7Var.e;
                                                                        arrayList26.add(qt7Var222);
                                                                        if (arrayList26.size() > 25) {
                                                                            arrayList26.remove(0);
                                                                        }
                                                                        a.b.grantUriPermission("com.android.systemui", c3, 1);
                                                                        pm.i3(new dr7(c3, file4, (byte) 7), 20000L);
                                                                        if (!TextUtils.isEmpty(z77Var6.z)) {
                                                                            qt7 qt7Var4 = new qt7(z77Var6.z, z77Var6.k.date * 1000, kc8Var5);
                                                                            ArrayList arrayList27 = rt7Var.e;
                                                                            arrayList27.add(qt7Var4);
                                                                            if (arrayList27.size() > 25) {
                                                                                arrayList27.remove(0);
                                                                            }
                                                                        }
                                                                        c2 = 0;
                                                                        if (zArr[c2] && !z8 && z77Var6.d5()) {
                                                                            arrayList11 = rt7Var.e;
                                                                            if (!arrayList11.isEmpty()) {
                                                                                le4 fileLoader6 = getFileLoader();
                                                                                fac facVar3 = z77Var6.k;
                                                                                fileLoader6.getClass();
                                                                                File O2 = le4.O(facVar3);
                                                                                if (O2.exists()) {
                                                                                    if (Build.VERSION.SDK_INT >= 24) {
                                                                                        try {
                                                                                            Context context2 = a.b;
                                                                                            StringBuilder sb6 = new StringBuilder();
                                                                                            a.d();
                                                                                            sb6.append("org.telegram.messenger.beta");
                                                                                            sb6.append(".provider");
                                                                                            uri2 = FileProvider.c(context2, sb6.toString(), O2);
                                                                                        } catch (Exception unused5) {
                                                                                            uri2 = null;
                                                                                        }
                                                                                    } else {
                                                                                        uri2 = Uri.fromFile(O2);
                                                                                    }
                                                                                    if (uri2 != null) {
                                                                                        qt7 qt7Var5 = (qt7) c50.g(1, arrayList11);
                                                                                        qt7Var5.e = "audio/ogg";
                                                                                        qt7Var5.f = uri2;
                                                                                    }
                                                                                } else if (z77Var6.I0() != null) {
                                                                                    String u2 = le4.u(z77Var6.I0());
                                                                                    if (!this.s.contains(u2)) {
                                                                                        this.s.add(u2);
                                                                                        getFileLoader().a0(z77Var6.I0(), z77Var6, 3, 0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                qt7 qt7Var322 = new qt7(str21, z77Var6.k.date * 1000, kc8Var5);
                                                                arrayList10 = rt7Var.e;
                                                                arrayList10.add(qt7Var322);
                                                                if (arrayList10.size() > 25) {
                                                                    c2 = 0;
                                                                    arrayList10.remove(0);
                                                                    if (zArr[c2]) {
                                                                        arrayList11 = rt7Var.e;
                                                                        if (!arrayList11.isEmpty()) {
                                                                        }
                                                                    }
                                                                }
                                                                c2 = 0;
                                                                if (zArr[c2]) {
                                                                }
                                                            }
                                                            if (j14 == 777000) {
                                                                TLRPC.ReplyMarkup replyMarkup2 = z77Var6.k.reply_markup;
                                                                if (replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) {
                                                                    arrayList23 = ((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows;
                                                                    i43 = z77Var6.j1();
                                                                    size6 = i44 - 1;
                                                                    arrayList4 = arrayList9;
                                                                    z77Var = z77Var2;
                                                                    tu7Var2 = tu7Var3;
                                                                    str16 = str10;
                                                                    strArr22 = strArr;
                                                                    zArr22 = zArr;
                                                                    j10 = j13;
                                                                    sb32 = sb;
                                                                    j9 = j14;
                                                                    bm6Var2 = bm6Var10;
                                                                }
                                                            }
                                                            arrayList23 = arrayList24;
                                                            i43 = i45;
                                                            size6 = i44 - 1;
                                                            arrayList4 = arrayList9;
                                                            z77Var = z77Var2;
                                                            tu7Var2 = tu7Var3;
                                                            str16 = str10;
                                                            strArr22 = strArr;
                                                            zArr22 = zArr;
                                                            j10 = j13;
                                                            sb32 = sb;
                                                            j9 = j14;
                                                            bm6Var2 = bm6Var10;
                                                        }
                                                    }
                                                    bm6Var10 = bm6Var2;
                                                    j14 = j9;
                                                    arrayList23 = arrayList24;
                                                    i43 = i45;
                                                    size6 = i44 - 1;
                                                    arrayList4 = arrayList9;
                                                    z77Var = z77Var2;
                                                    tu7Var2 = tu7Var3;
                                                    str16 = str10;
                                                    strArr22 = strArr;
                                                    zArr22 = zArr;
                                                    j10 = j13;
                                                    sb32 = sb;
                                                    j9 = j14;
                                                    bm6Var2 = bm6Var10;
                                                }
                                                int i48 = i43;
                                                j12 = j9;
                                                bitmap3 = bitmap2;
                                                str9 = str7;
                                                arrayList6 = arrayList23;
                                                i17 = i48;
                                            } else {
                                                ArrayList arrayList28 = new ArrayList();
                                                ArrayList arrayList29 = new ArrayList();
                                                Pair L = L(arrayList28, arrayList29);
                                                int intValue2 = ((Integer) L.first).intValue();
                                                boolean booleanValue = ((Boolean) L.second).booleanValue();
                                                if (booleanValue) {
                                                    arrayList14 = arrayList29;
                                                    z17 = booleanValue;
                                                    sb32.append(rf6.G(intValue2, "StoryNotificationHidden", new Object[0]));
                                                } else {
                                                    arrayList14 = arrayList29;
                                                    z17 = booleanValue;
                                                    if (arrayList28.isEmpty()) {
                                                        qe4.b("showExtraNotifications: [" + j9 + "] continue; story but names is empty");
                                                        bm6Var9 = bm6Var2;
                                                        j7 = j28;
                                                        arrayList5 = arrayList;
                                                        notification5 = notification4;
                                                        i30 = i7 + 1;
                                                        arrayList = arrayList5;
                                                        arrayList15 = arrayList3;
                                                        z5 = z9;
                                                        z6 = z8;
                                                        size = i6;
                                                        bm6Var12 = bm6Var7;
                                                        bm6Var11 = bm6Var8;
                                                        d = sharedPreferences;
                                                        e = j7;
                                                        b2 = notification5;
                                                        bm6Var2 = bm6Var9;
                                                    } else if (arrayList28.size() == 1) {
                                                        if (intValue2 == 1) {
                                                            sb32.append(rf6.N0("StoryNotificationSingle"));
                                                        } else {
                                                            sb32.append(rf6.G(intValue2, "StoryNotification1", arrayList28.get(0)));
                                                        }
                                                    } else if (arrayList28.size() == 2) {
                                                        sb32.append(rf6.Z(2131744016, arrayList28.get(0), arrayList28.get(1)));
                                                    } else if (arrayList28.size() == 3 && this.H.size() == 3) {
                                                        sb32.append(rf6.Z(2131744015, e((String) arrayList28.get(0)), e((String) arrayList28.get(1)), e((String) arrayList28.get(2))));
                                                    } else {
                                                        sb32.append(rf6.G(this.H.size() - 2, "StoryNotification4", e((String) arrayList28.get(0)), e((String) arrayList28.get(1))));
                                                    }
                                                }
                                                j11 = j28;
                                                long j32 = Long.MAX_VALUE;
                                                for (int i49 = 0; i49 < this.H.size(); i49++) {
                                                    j32 = Math.min(((uu7) this.H.get(i49)).e, j32);
                                                }
                                                rt7Var.i = Boolean.FALSE;
                                                if (arrayList28.size() != 1 || z17) {
                                                    r5 = 0;
                                                    G = rf6.G(intValue2, str4, new Object[0]);
                                                } else {
                                                    r5 = 0;
                                                    G = (String) arrayList28.get(0);
                                                }
                                                str9 = G;
                                                kc8 kc8Var6 = new kc8();
                                                kc8Var6.a = str9;
                                                kc8Var6.b = null;
                                                kc8Var6.c = null;
                                                kc8Var6.d = null;
                                                kc8Var6.e = r5;
                                                kc8Var6.f = r5;
                                                qt7 qt7Var6 = new qt7(sb32, j32, kc8Var6);
                                                ?? r02 = rt7Var.e;
                                                r02.add(qt7Var6);
                                                if (r02.size() > 25) {
                                                    r02.remove(r5);
                                                }
                                                j12 = j9;
                                                arrayList6 = null;
                                                i17 = 0;
                                                bitmap3 = !z17 ? I(arrayList14) : null;
                                            }
                                            tu7 tu7Var62 = tu7Var2;
                                            StringBuilder sb42 = sb32;
                                            bm6 bm6Var132 = bm6Var2;
                                            j15 = j10;
                                            ArrayList arrayList212 = arrayList4;
                                            z77Var3 = z77Var;
                                            Intent intent32 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                            intent32.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                            intent32.setFlags(67108864);
                                            intent32.addCategory("android.intent.category.LAUNCHER");
                                            if (z77Var3 != null) {
                                                if (z77Var3.O) {
                                                    intent32.putExtra("oauth_url", z77Var3.b);
                                                } else if (z77Var3.J) {
                                                    intent32.putExtra("storyId", Math.abs(z77Var3.j1()));
                                                } else if (z77Var3.N) {
                                                    i23 = i17;
                                                    j16 = j12;
                                                    if (j12 < 0) {
                                                        intent32.putExtra("chatId", -j16);
                                                    } else if (j12 > 0) {
                                                        intent32.putExtra("userId", j16);
                                                    }
                                                    intent32.putExtra("storyId", Math.abs(z77Var3.j1()));
                                                    tu7Var4 = tu7Var62;
                                                    qp8.r(j15, qp8.o(j16, "show extra notifications chatId ", " topicId "));
                                                    if (j15 != 0) {
                                                        intent32.putExtra("topicId", j15);
                                                    }
                                                    intent32.putExtra(str18, this.currentAccount);
                                                    PendingIntent activity2 = PendingIntent.getActivity(a.b, 0, intent32, 1140850688);
                                                    sca scaVar2 = new sca((byte) 13);
                                                    ys7 ys7Var32 = ys7Var;
                                                    if (ys7Var != null) {
                                                        scaVar2.a(ys7Var32);
                                                    }
                                                    int i412 = i23;
                                                    Intent intent42 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                                    intent42.addFlags(i8);
                                                    intent42.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                                    intent42.putExtra(str6, j16);
                                                    int i422 = i14;
                                                    intent42.putExtra(str5, i422);
                                                    intent42.putExtra(str18, this.currentAccount);
                                                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList222 = arrayList6;
                                                    bitmap4 = bitmap3;
                                                    xs7 xs7Var22 = new xs7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent42, 167772160), rf6.L0(2131748287));
                                                    xs7Var22.g = (byte) 2;
                                                    xs7Var22.h = false;
                                                    ys7 b32 = xs7Var22.b();
                                                    if (!nth.B(j16)) {
                                                        ys7Var2 = ys7Var32;
                                                        str12 = j16 != r0 ? "tgenc" + nth.h(j16) + "_" + i422 : null;
                                                    } else if (nth.D(j16)) {
                                                        str12 = "tguser" + j16 + "_" + i422;
                                                        ys7Var2 = ys7Var32;
                                                    } else {
                                                        StringBuilder sb7 = new StringBuilder("tgchat");
                                                        ys7Var2 = ys7Var32;
                                                        sb7.append(-j16);
                                                        sb7.append("_");
                                                        sb7.append(i422);
                                                        str12 = sb7.toString();
                                                    }
                                                    if (str12 != null) {
                                                        scaVar2.b = str12;
                                                        sca scaVar3 = new sca((byte) 13);
                                                        scaVar3.b = "summary_".concat(str12);
                                                        scaVar3.n(jt7Var);
                                                    }
                                                    long j292 = j11;
                                                    scaVar2.e = zo6.n(j292, "tgaccount");
                                                    j7 = j292;
                                                    if (tu7Var4.c) {
                                                        arrayList12 = arrayList212;
                                                        j17 = ((z77) arrayList12.get(0)).k.date * 1000;
                                                    } else {
                                                        j17 = Long.MAX_VALUE;
                                                        for (int i50 = 0; i50 < this.H.size(); i50++) {
                                                            j17 = Math.min(((uu7) this.H.get(i50)).e, j17);
                                                        }
                                                        arrayList12 = arrayList212;
                                                    }
                                                    jt7 jt7Var32 = new jt7(a.b);
                                                    jt7Var32.e(str9);
                                                    String str192 = str9;
                                                    jt7Var32.F.icon = R.drawable.notification;
                                                    jt7Var32.d(sb42.toString());
                                                    jt7Var32.f(16, true);
                                                    jt7Var32.i = !tu7Var4.c ? this.H.size() : arrayList12.size();
                                                    jt7Var32.w = -15618822;
                                                    jt7Var32.r = false;
                                                    jt7Var32.F.when = j17;
                                                    jt7Var32.k = true;
                                                    jt7Var32.i(rt7Var);
                                                    jt7Var32.g = activity2;
                                                    scaVar2.n(jt7Var32);
                                                    jt7Var32.s = String.valueOf(Long.MAX_VALUE - j17);
                                                    jt7Var32.f(8, (z3 && j16 == j && j15 == j2) ? false : true);
                                                    jt7Var32.u = "msg";
                                                    intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                    intent.putExtra("messageDate", i9);
                                                    intent.putExtra("dialogId", j16);
                                                    intent.putExtra(str18, this.currentAccount);
                                                    if (tu7Var4.c) {
                                                        intent.putExtra("story", true);
                                                    }
                                                    if (z77Var3 != null && z77Var3.J) {
                                                        intent.putExtra("storyReaction", true);
                                                    }
                                                    jt7Var32.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                                    if (z9) {
                                                        jt7Var32.q = this.i0;
                                                        jt7Var32.C = true;
                                                    }
                                                    if (z77Var3 != null && (facVar = z77Var3.k) != null) {
                                                        replyMarkup = facVar.reply_markup;
                                                        if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                                            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                                                            keyboardInlineButton = null;
                                                            tL_inlineButtonTypeCopy = null;
                                                            for (int i51 = 0; i51 < tL_replyInlineMarkup.rows.size(); i51++) {
                                                                int i52 = 0;
                                                                while (true) {
                                                                    if (i52 >= tL_replyInlineMarkup.rows.get(i51).buttons.size()) {
                                                                        break;
                                                                    }
                                                                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = tL_replyInlineMarkup.rows.get(i51).buttons.get(i52);
                                                                    TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy2 = (TL_keyboard.TL_inlineButtonTypeCopy) jvd.a(keyboardInlineButton2, TL_keyboard.TL_inlineButtonTypeCopy.class);
                                                                    if (tL_inlineButtonTypeCopy2 != null) {
                                                                        keyboardInlineButton = keyboardInlineButton2;
                                                                        tL_inlineButtonTypeCopy = tL_inlineButtonTypeCopy2;
                                                                        break;
                                                                    } else {
                                                                        i52++;
                                                                        tL_inlineButtonTypeCopy = tL_inlineButtonTypeCopy2;
                                                                    }
                                                                }
                                                                if (keyboardInlineButton != null) {
                                                                    break;
                                                                }
                                                            }
                                                            if (keyboardInlineButton != null) {
                                                                Intent intent5 = new Intent(a.b, (Class<?>) CopyCodeReceiver.class);
                                                                intent5.addFlags(32);
                                                                intent5.setAction("org.telegram.messenger.ACTION_COPY_CODE");
                                                                intent5.putExtra("text", tL_inlineButtonTypeCopy.copy_text);
                                                                xs7 xs7Var3 = new xs7(R.drawable.msg_copy, PendingIntent.getBroadcast(a.b, num2.intValue(), intent5, 167772160), keyboardInlineButton.text);
                                                                xs7Var3.h = false;
                                                                jt7Var32.b.add(xs7Var3.b());
                                                            }
                                                            j18 = tu7Var4.a;
                                                            if (j18 != 489000 && j18 != 489001) {
                                                                if (ys7Var2 != null) {
                                                                    jt7Var32.b.add(ys7Var2);
                                                                }
                                                                if (!z8 && !tu7Var4.c && (z77Var3 == null || !z77Var3.J)) {
                                                                    jt7Var32.b.add(b32);
                                                                }
                                                            }
                                                            if (arrayList3.size() == 1 && !TextUtils.isEmpty(str) && !tu7Var4.c) {
                                                                jt7Var32.j(str);
                                                            }
                                                            if (nth.B(j16)) {
                                                                jt7Var32.t = true;
                                                            }
                                                            if (bitmap4 != null) {
                                                                jt7Var32.g(bitmap4);
                                                            }
                                                            if (!pm.r2(false) && !oia.A && arrayList222 != null) {
                                                                size3 = arrayList222.size();
                                                                i26 = 0;
                                                                while (i26 < size3) {
                                                                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList30 = arrayList222;
                                                                    TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList30.get(i26);
                                                                    int size7 = keyboardInlineButtonRow.buttons.size();
                                                                    int i53 = 0;
                                                                    while (i53 < size7) {
                                                                        TL_keyboard.KeyboardInlineButton keyboardInlineButton3 = keyboardInlineButtonRow.buttons.get(i53);
                                                                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) jvd.a(keyboardInlineButton3, TL_keyboard.TL_inlineButtonTypeCallback.class);
                                                                        if (tL_inlineButtonTypeCallback != null) {
                                                                            i27 = size3;
                                                                            Intent intent6 = new Intent(a.b, (Class<?>) NotificationCallbackReceiver.class);
                                                                            intent6.putExtra(str18, this.currentAccount);
                                                                            intent6.putExtra("did", j16);
                                                                            byte[] bArr = tL_inlineButtonTypeCallback.data;
                                                                            if (bArr != null) {
                                                                                intent6.putExtra("data", bArr);
                                                                            }
                                                                            intent6.putExtra("mid", i412);
                                                                            String str25 = keyboardInlineButton3.text;
                                                                            Context context3 = a.b;
                                                                            int i54 = this.L;
                                                                            this.L = i54 + 1;
                                                                            jt7Var32.a(0, PendingIntent.getBroadcast(context3, i54, intent6, 167772160), str25);
                                                                        } else {
                                                                            i27 = size3;
                                                                        }
                                                                        i53++;
                                                                        size3 = i27;
                                                                    }
                                                                    i26++;
                                                                    arrayList222 = arrayList30;
                                                                }
                                                            }
                                                            if (iqbVar2 == null || s8dVar5 == null) {
                                                                s8dVar6 = s8dVar5;
                                                            } else {
                                                                s8dVar6 = s8dVar5;
                                                                String str26 = s8dVar6.phone;
                                                                if (str26 != null && str26.length() > 0) {
                                                                    String str27 = "tel:+" + s8dVar6.phone;
                                                                    if (!str27.isEmpty()) {
                                                                        jt7Var32.G.add(str27);
                                                                    }
                                                                }
                                                            }
                                                            boolean z212 = z9;
                                                            Notification notification62 = notification4;
                                                            if (Build.VERSION.SDK_INT >= 26) {
                                                                Z(notification62, jt7Var32, z212);
                                                            }
                                                            qe4.b("showExtraNotifications: holders.add " + j16);
                                                            int intValue3 = num2.intValue();
                                                            boolean z222 = tu7Var4.c;
                                                            if (file2 != null) {
                                                                str13 = file2.getName();
                                                                j19 = j16;
                                                                j20 = j2;
                                                                str14 = str2;
                                                                jArr2 = jArr;
                                                                i24 = i;
                                                                uri3 = uri;
                                                                i25 = i2;
                                                                z14 = z;
                                                                z15 = z3;
                                                                z9 = z212;
                                                                jt7Var2 = jt7Var32;
                                                                arrayList13 = arrayList;
                                                                str15 = str192;
                                                                notification5 = notification62;
                                                                num4 = num2;
                                                                iqbVar3 = iqbVar2;
                                                                j21 = j15;
                                                                bm6Var9 = bm6Var132;
                                                                z16 = z2;
                                                            } else {
                                                                j19 = j16;
                                                                str13 = null;
                                                                j20 = j2;
                                                                str14 = str2;
                                                                jArr2 = jArr;
                                                                i24 = i;
                                                                uri3 = uri;
                                                                i25 = i2;
                                                                z14 = z;
                                                                z15 = z3;
                                                                z9 = z212;
                                                                arrayList13 = arrayList;
                                                                notification5 = notification62;
                                                                num4 = num2;
                                                                iqbVar3 = iqbVar2;
                                                                j21 = j15;
                                                                bm6Var9 = bm6Var132;
                                                                z16 = z2;
                                                                jt7Var2 = jt7Var32;
                                                                str15 = str192;
                                                            }
                                                            su7 su7Var2 = new su7(this, intValue3, j19, z222, j21, str15, s8dVar6, iqbVar3, jt7Var2, str13, j20, str14, jArr2, i24, uri3, i25, z14, z16, z15, i3);
                                                            arrayList5 = arrayList13;
                                                            arrayList5.add(su7Var2);
                                                            this.h.k(j19, num4);
                                                            i30 = i7 + 1;
                                                            arrayList = arrayList5;
                                                            arrayList15 = arrayList3;
                                                            z5 = z9;
                                                            z6 = z8;
                                                            size = i6;
                                                            bm6Var12 = bm6Var7;
                                                            bm6Var11 = bm6Var8;
                                                            d = sharedPreferences;
                                                            e = j7;
                                                            b2 = notification5;
                                                            bm6Var2 = bm6Var9;
                                                        }
                                                    }
                                                    keyboardInlineButton = null;
                                                    tL_inlineButtonTypeCopy = null;
                                                    if (keyboardInlineButton != null) {
                                                    }
                                                    j18 = tu7Var4.a;
                                                    if (j18 != 489000) {
                                                        if (ys7Var2 != null) {
                                                        }
                                                        if (!z8) {
                                                            jt7Var32.b.add(b32);
                                                        }
                                                    }
                                                    if (arrayList3.size() == 1) {
                                                        jt7Var32.j(str);
                                                    }
                                                    if (nth.B(j16)) {
                                                    }
                                                    if (bitmap4 != null) {
                                                    }
                                                    if (!pm.r2(false)) {
                                                        size3 = arrayList222.size();
                                                        i26 = 0;
                                                        while (i26 < size3) {
                                                        }
                                                    }
                                                    if (iqbVar2 == null) {
                                                    }
                                                    s8dVar6 = s8dVar5;
                                                    boolean z2122 = z9;
                                                    Notification notification622 = notification4;
                                                    if (Build.VERSION.SDK_INT >= 26) {
                                                    }
                                                    qe4.b("showExtraNotifications: holders.add " + j16);
                                                    int intValue32 = num2.intValue();
                                                    boolean z2222 = tu7Var4.c;
                                                    if (file2 != null) {
                                                    }
                                                    su7 su7Var22 = new su7(this, intValue32, j19, z2222, j21, str15, s8dVar6, iqbVar3, jt7Var2, str13, j20, str14, jArr2, i24, uri3, i25, z14, z16, z15, i3);
                                                    arrayList5 = arrayList13;
                                                    arrayList5.add(su7Var22);
                                                    this.h.k(j19, num4);
                                                    i30 = i7 + 1;
                                                    arrayList = arrayList5;
                                                    arrayList15 = arrayList3;
                                                    z5 = z9;
                                                    z6 = z8;
                                                    size = i6;
                                                    bm6Var12 = bm6Var7;
                                                    bm6Var11 = bm6Var8;
                                                    d = sharedPreferences;
                                                    e = j7;
                                                    b2 = notification5;
                                                    bm6Var2 = bm6Var9;
                                                }
                                                i23 = i17;
                                                tu7Var4 = tu7Var62;
                                                j16 = j12;
                                                qp8.r(j15, qp8.o(j16, "show extra notifications chatId ", " topicId "));
                                                if (j15 != 0) {
                                                }
                                                intent32.putExtra(str18, this.currentAccount);
                                                PendingIntent activity22 = PendingIntent.getActivity(a.b, 0, intent32, 1140850688);
                                                sca scaVar22 = new sca((byte) 13);
                                                ys7 ys7Var322 = ys7Var;
                                                if (ys7Var != null) {
                                                }
                                                int i4122 = i23;
                                                Intent intent422 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                                intent422.addFlags(i8);
                                                intent422.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                                intent422.putExtra(str6, j16);
                                                int i4222 = i14;
                                                intent422.putExtra(str5, i4222);
                                                intent422.putExtra(str18, this.currentAccount);
                                                ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList2222 = arrayList6;
                                                bitmap4 = bitmap3;
                                                xs7 xs7Var222 = new xs7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent422, 167772160), rf6.L0(2131748287));
                                                xs7Var222.g = (byte) 2;
                                                xs7Var222.h = false;
                                                ys7 b322 = xs7Var222.b();
                                                if (!nth.B(j16)) {
                                                }
                                                if (str12 != null) {
                                                }
                                                long j2922 = j11;
                                                scaVar22.e = zo6.n(j2922, "tgaccount");
                                                j7 = j2922;
                                                if (tu7Var4.c) {
                                                }
                                                jt7 jt7Var322 = new jt7(a.b);
                                                jt7Var322.e(str9);
                                                String str1922 = str9;
                                                jt7Var322.F.icon = R.drawable.notification;
                                                jt7Var322.d(sb42.toString());
                                                jt7Var322.f(16, true);
                                                jt7Var322.i = !tu7Var4.c ? this.H.size() : arrayList12.size();
                                                jt7Var322.w = -15618822;
                                                jt7Var322.r = false;
                                                jt7Var322.F.when = j17;
                                                jt7Var322.k = true;
                                                jt7Var322.i(rt7Var);
                                                jt7Var322.g = activity22;
                                                scaVar22.n(jt7Var322);
                                                jt7Var322.s = String.valueOf(Long.MAX_VALUE - j17);
                                                jt7Var322.f(8, (z3 && j16 == j && j15 == j2) ? false : true);
                                                jt7Var322.u = "msg";
                                                intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                intent.putExtra("messageDate", i9);
                                                intent.putExtra("dialogId", j16);
                                                intent.putExtra(str18, this.currentAccount);
                                                if (tu7Var4.c) {
                                                }
                                                if (z77Var3 != null) {
                                                    intent.putExtra("storyReaction", true);
                                                }
                                                jt7Var322.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                                if (z9) {
                                                }
                                                if (z77Var3 != null) {
                                                    replyMarkup = facVar.reply_markup;
                                                    if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                                    }
                                                }
                                                keyboardInlineButton = null;
                                                tL_inlineButtonTypeCopy = null;
                                                if (keyboardInlineButton != null) {
                                                }
                                                j18 = tu7Var4.a;
                                                if (j18 != 489000) {
                                                }
                                                if (arrayList3.size() == 1) {
                                                }
                                                if (nth.B(j16)) {
                                                }
                                                if (bitmap4 != null) {
                                                }
                                                if (!pm.r2(false)) {
                                                }
                                                if (iqbVar2 == null) {
                                                }
                                                s8dVar6 = s8dVar5;
                                                boolean z21222 = z9;
                                                Notification notification6222 = notification4;
                                                if (Build.VERSION.SDK_INT >= 26) {
                                                }
                                                qe4.b("showExtraNotifications: holders.add " + j16);
                                                int intValue322 = num2.intValue();
                                                boolean z22222 = tu7Var4.c;
                                                if (file2 != null) {
                                                }
                                                su7 su7Var222 = new su7(this, intValue322, j19, z22222, j21, str15, s8dVar6, iqbVar3, jt7Var2, str13, j20, str14, jArr2, i24, uri3, i25, z14, z16, z15, i3);
                                                arrayList5 = arrayList13;
                                                arrayList5.add(su7Var222);
                                                this.h.k(j19, num4);
                                                i30 = i7 + 1;
                                                arrayList = arrayList5;
                                                arrayList15 = arrayList3;
                                                z5 = z9;
                                                z6 = z8;
                                                size = i6;
                                                bm6Var12 = bm6Var7;
                                                bm6Var11 = bm6Var8;
                                                d = sharedPreferences;
                                                e = j7;
                                                b2 = notification5;
                                                bm6Var2 = bm6Var9;
                                            }
                                            i23 = i17;
                                            j16 = j12;
                                            tu7Var4 = tu7Var62;
                                            if (!tu7Var4.c) {
                                                long[] jArr3 = new long[this.H.size()];
                                                for (int i55 = 0; i55 < this.H.size(); i55++) {
                                                    jArr3[i55] = ((uu7) this.H.get(i55)).a;
                                                }
                                                intent32.putExtra("storyDialogIds", jArr3);
                                            } else if (nth.B(j16)) {
                                                intent32.putExtra("encId", nth.h(j16));
                                            } else if (nth.D(j16)) {
                                                intent32.putExtra("userId", j16);
                                            } else {
                                                intent32.putExtra("chatId", -j16);
                                            }
                                            qp8.r(j15, qp8.o(j16, "show extra notifications chatId ", " topicId "));
                                            if (j15 != 0) {
                                            }
                                            intent32.putExtra(str18, this.currentAccount);
                                            PendingIntent activity222 = PendingIntent.getActivity(a.b, 0, intent32, 1140850688);
                                            sca scaVar222 = new sca((byte) 13);
                                            ys7 ys7Var3222 = ys7Var;
                                            if (ys7Var != null) {
                                            }
                                            int i41222 = i23;
                                            Intent intent4222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                            intent4222.addFlags(i8);
                                            intent4222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                            intent4222.putExtra(str6, j16);
                                            int i42222 = i14;
                                            intent4222.putExtra(str5, i42222);
                                            intent4222.putExtra(str18, this.currentAccount);
                                            ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList22222 = arrayList6;
                                            bitmap4 = bitmap3;
                                            xs7 xs7Var2222 = new xs7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent4222, 167772160), rf6.L0(2131748287));
                                            xs7Var2222.g = (byte) 2;
                                            xs7Var2222.h = false;
                                            ys7 b3222 = xs7Var2222.b();
                                            if (!nth.B(j16)) {
                                            }
                                            if (str12 != null) {
                                            }
                                            long j29222 = j11;
                                            scaVar222.e = zo6.n(j29222, "tgaccount");
                                            j7 = j29222;
                                            if (tu7Var4.c) {
                                            }
                                            jt7 jt7Var3222 = new jt7(a.b);
                                            jt7Var3222.e(str9);
                                            String str19222 = str9;
                                            jt7Var3222.F.icon = R.drawable.notification;
                                            jt7Var3222.d(sb42.toString());
                                            jt7Var3222.f(16, true);
                                            jt7Var3222.i = !tu7Var4.c ? this.H.size() : arrayList12.size();
                                            jt7Var3222.w = -15618822;
                                            jt7Var3222.r = false;
                                            jt7Var3222.F.when = j17;
                                            jt7Var3222.k = true;
                                            jt7Var3222.i(rt7Var);
                                            jt7Var3222.g = activity222;
                                            scaVar222.n(jt7Var3222);
                                            jt7Var3222.s = String.valueOf(Long.MAX_VALUE - j17);
                                            jt7Var3222.f(8, (z3 && j16 == j && j15 == j2) ? false : true);
                                            jt7Var3222.u = "msg";
                                            intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                            intent.putExtra("messageDate", i9);
                                            intent.putExtra("dialogId", j16);
                                            intent.putExtra(str18, this.currentAccount);
                                            if (tu7Var4.c) {
                                            }
                                            if (z77Var3 != null) {
                                            }
                                            jt7Var3222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                            if (z9) {
                                            }
                                            if (z77Var3 != null) {
                                            }
                                            keyboardInlineButton = null;
                                            tL_inlineButtonTypeCopy = null;
                                            if (keyboardInlineButton != null) {
                                            }
                                            j18 = tu7Var4.a;
                                            if (j18 != 489000) {
                                            }
                                            if (arrayList3.size() == 1) {
                                            }
                                            if (nth.B(j16)) {
                                            }
                                            if (bitmap4 != null) {
                                            }
                                            if (!pm.r2(false)) {
                                            }
                                            if (iqbVar2 == null) {
                                            }
                                            s8dVar6 = s8dVar5;
                                            boolean z212222 = z9;
                                            Notification notification62222 = notification4;
                                            if (Build.VERSION.SDK_INT >= 26) {
                                            }
                                            qe4.b("showExtraNotifications: holders.add " + j16);
                                            int intValue3222 = num2.intValue();
                                            boolean z222222 = tu7Var4.c;
                                            if (file2 != null) {
                                            }
                                            su7 su7Var2222 = new su7(this, intValue3222, j19, z222222, j21, str15, s8dVar6, iqbVar3, jt7Var2, str13, j20, str14, jArr2, i24, uri3, i25, z14, z16, z15, i3);
                                            arrayList5 = arrayList13;
                                            arrayList5.add(su7Var2222);
                                            this.h.k(j19, num4);
                                            i30 = i7 + 1;
                                            arrayList = arrayList5;
                                            arrayList15 = arrayList3;
                                            z5 = z9;
                                            z6 = z8;
                                            size = i6;
                                            bm6Var12 = bm6Var7;
                                            bm6Var11 = bm6Var8;
                                            d = sharedPreferences;
                                            e = j7;
                                            b2 = notification5;
                                            bm6Var2 = bm6Var9;
                                        }
                                    }
                                    i14 = i38;
                                    PendingIntent broadcast2 = PendingIntent.getBroadcast(a.b, num2.intValue(), intent2, 167772160);
                                    ge9 ge9Var2 = new ge9(rf6.L0(2131745792), new Bundle(), new HashSet());
                                    if (nth.y(j9)) {
                                    }
                                    str6 = "dialog_id";
                                    xs7 xs7Var4 = new xs7(R.drawable.ic_reply_icon, broadcast2, Z);
                                    xs7Var4.d = r4;
                                    xs7Var4.g = r4;
                                    xs7Var4.a(ge9Var2);
                                    xs7Var4.h = z13;
                                    b = xs7Var4.b();
                                    num3 = (Integer) this.f.f(j9);
                                    if (num3 == null) {
                                    }
                                    tu7Var2 = tu7Var;
                                    if (tu7Var2.c) {
                                    }
                                    if (size5 > 1) {
                                    }
                                    String str182 = str8;
                                    long j282 = j3;
                                    kc8 kc8Var22 = (kc8) bm6Var2.f(j282);
                                    i15 = Build.VERSION.SDK_INT;
                                    if (i15 >= 28) {
                                    }
                                    j10 = j4;
                                    ys7Var = b;
                                    kc8 kc8Var422 = kc8Var22;
                                    if (kc8Var422 == null) {
                                    }
                                    i16 = Build.VERSION.SDK_INT;
                                    if (i16 >= 28) {
                                    }
                                    rt7Var.h = format;
                                    rt7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && nth.y(j9)) || iif.A(j9));
                                    StringBuilder sb322 = new StringBuilder();
                                    String[] strArr222 = new String[1];
                                    boolean[] zArr222 = new boolean[1];
                                    if (tu7Var2.c) {
                                    }
                                    tu7 tu7Var622 = tu7Var2;
                                    StringBuilder sb422 = sb322;
                                    bm6 bm6Var1322 = bm6Var2;
                                    j15 = j10;
                                    ArrayList arrayList2122 = arrayList4;
                                    z77Var3 = z77Var;
                                    Intent intent322 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                    intent322.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                    intent322.setFlags(67108864);
                                    intent322.addCategory("android.intent.category.LAUNCHER");
                                    if (z77Var3 != null) {
                                    }
                                    i23 = i17;
                                    j16 = j12;
                                    tu7Var4 = tu7Var622;
                                    if (!tu7Var4.c) {
                                    }
                                    qp8.r(j15, qp8.o(j16, "show extra notifications chatId ", " topicId "));
                                    if (j15 != 0) {
                                    }
                                    intent322.putExtra(str182, this.currentAccount);
                                    PendingIntent activity2222 = PendingIntent.getActivity(a.b, 0, intent322, 1140850688);
                                    sca scaVar2222 = new sca((byte) 13);
                                    ys7 ys7Var32222 = ys7Var;
                                    if (ys7Var != null) {
                                    }
                                    int i412222 = i23;
                                    Intent intent42222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                    intent42222.addFlags(i8);
                                    intent42222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                    intent42222.putExtra(str6, j16);
                                    int i422222 = i14;
                                    intent42222.putExtra(str5, i422222);
                                    intent42222.putExtra(str182, this.currentAccount);
                                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList222222 = arrayList6;
                                    bitmap4 = bitmap3;
                                    xs7 xs7Var22222 = new xs7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent42222, 167772160), rf6.L0(2131748287));
                                    xs7Var22222.g = (byte) 2;
                                    xs7Var22222.h = false;
                                    ys7 b32222 = xs7Var22222.b();
                                    if (!nth.B(j16)) {
                                    }
                                    if (str12 != null) {
                                    }
                                    long j292222 = j11;
                                    scaVar2222.e = zo6.n(j292222, "tgaccount");
                                    j7 = j292222;
                                    if (tu7Var4.c) {
                                    }
                                    jt7 jt7Var32222 = new jt7(a.b);
                                    jt7Var32222.e(str9);
                                    String str192222 = str9;
                                    jt7Var32222.F.icon = R.drawable.notification;
                                    jt7Var32222.d(sb422.toString());
                                    jt7Var32222.f(16, true);
                                    jt7Var32222.i = !tu7Var4.c ? this.H.size() : arrayList12.size();
                                    jt7Var32222.w = -15618822;
                                    jt7Var32222.r = false;
                                    jt7Var32222.F.when = j17;
                                    jt7Var32222.k = true;
                                    jt7Var32222.i(rt7Var);
                                    jt7Var32222.g = activity2222;
                                    scaVar2222.n(jt7Var32222);
                                    jt7Var32222.s = String.valueOf(Long.MAX_VALUE - j17);
                                    jt7Var32222.f(8, (z3 && j16 == j && j15 == j2) ? false : true);
                                    jt7Var32222.u = "msg";
                                    intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                    intent.putExtra("messageDate", i9);
                                    intent.putExtra("dialogId", j16);
                                    intent.putExtra(str182, this.currentAccount);
                                    if (tu7Var4.c) {
                                    }
                                    if (z77Var3 != null) {
                                    }
                                    jt7Var32222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                    if (z9) {
                                    }
                                    if (z77Var3 != null) {
                                    }
                                    keyboardInlineButton = null;
                                    tL_inlineButtonTypeCopy = null;
                                    if (keyboardInlineButton != null) {
                                    }
                                    j18 = tu7Var4.a;
                                    if (j18 != 489000) {
                                    }
                                    if (arrayList3.size() == 1) {
                                    }
                                    if (nth.B(j16)) {
                                    }
                                    if (bitmap4 != null) {
                                    }
                                    if (!pm.r2(false)) {
                                    }
                                    if (iqbVar2 == null) {
                                    }
                                    s8dVar6 = s8dVar5;
                                    boolean z2122222 = z9;
                                    Notification notification622222 = notification4;
                                    if (Build.VERSION.SDK_INT >= 26) {
                                    }
                                    qe4.b("showExtraNotifications: holders.add " + j16);
                                    int intValue32222 = num2.intValue();
                                    boolean z2222222 = tu7Var4.c;
                                    if (file2 != null) {
                                    }
                                    su7 su7Var22222 = new su7(this, intValue32222, j19, z2222222, j21, str15, s8dVar6, iqbVar3, jt7Var2, str13, j20, str14, jArr2, i24, uri3, i25, z14, z16, z15, i3);
                                    arrayList5 = arrayList13;
                                    arrayList5.add(su7Var22222);
                                    this.h.k(j19, num4);
                                    i30 = i7 + 1;
                                    arrayList = arrayList5;
                                    arrayList15 = arrayList3;
                                    z5 = z9;
                                    z6 = z8;
                                    size = i6;
                                    bm6Var12 = bm6Var7;
                                    bm6Var11 = bm6Var8;
                                    d = sharedPreferences;
                                    e = j7;
                                    b2 = notification5;
                                    bm6Var2 = bm6Var9;
                                } else {
                                    str5 = "max_id";
                                    str6 = "dialog_id";
                                    iqbVar2 = iqbVar;
                                    file2 = file;
                                    i14 = i13;
                                    str7 = L0;
                                    str8 = "currentAccount";
                                    s8dVar5 = s8dVar2;
                                }
                            }
                            b = null;
                            num3 = (Integer) this.f.f(j9);
                            if (num3 == null) {
                            }
                            tu7Var2 = tu7Var;
                            if (tu7Var2.c) {
                            }
                            if (size5 > 1) {
                            }
                            String str1822 = str8;
                            long j2822 = j3;
                            kc8 kc8Var222 = (kc8) bm6Var2.f(j2822);
                            i15 = Build.VERSION.SDK_INT;
                            if (i15 >= 28) {
                            }
                            j10 = j4;
                            ys7Var = b;
                            kc8 kc8Var4222 = kc8Var222;
                            if (kc8Var4222 == null) {
                            }
                            i16 = Build.VERSION.SDK_INT;
                            if (i16 >= 28) {
                            }
                            rt7Var.h = format;
                            rt7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && nth.y(j9)) || iif.A(j9));
                            StringBuilder sb3222 = new StringBuilder();
                            String[] strArr2222 = new String[1];
                            boolean[] zArr2222 = new boolean[1];
                            if (tu7Var2.c) {
                            }
                            tu7 tu7Var6222 = tu7Var2;
                            StringBuilder sb4222 = sb3222;
                            bm6 bm6Var13222 = bm6Var2;
                            j15 = j10;
                            ArrayList arrayList21222 = arrayList4;
                            z77Var3 = z77Var;
                            Intent intent3222 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                            intent3222.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                            intent3222.setFlags(67108864);
                            intent3222.addCategory("android.intent.category.LAUNCHER");
                            if (z77Var3 != null) {
                            }
                            i23 = i17;
                            j16 = j12;
                            tu7Var4 = tu7Var6222;
                            if (!tu7Var4.c) {
                            }
                            qp8.r(j15, qp8.o(j16, "show extra notifications chatId ", " topicId "));
                            if (j15 != 0) {
                            }
                            intent3222.putExtra(str1822, this.currentAccount);
                            PendingIntent activity22222 = PendingIntent.getActivity(a.b, 0, intent3222, 1140850688);
                            sca scaVar22222 = new sca((byte) 13);
                            ys7 ys7Var322222 = ys7Var;
                            if (ys7Var != null) {
                            }
                            int i4122222 = i23;
                            Intent intent422222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                            intent422222.addFlags(i8);
                            intent422222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                            intent422222.putExtra(str6, j16);
                            int i4222222 = i14;
                            intent422222.putExtra(str5, i4222222);
                            intent422222.putExtra(str1822, this.currentAccount);
                            ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList2222222 = arrayList6;
                            bitmap4 = bitmap3;
                            xs7 xs7Var222222 = new xs7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent422222, 167772160), rf6.L0(2131748287));
                            xs7Var222222.g = (byte) 2;
                            xs7Var222222.h = false;
                            ys7 b322222 = xs7Var222222.b();
                            if (!nth.B(j16)) {
                            }
                            if (str12 != null) {
                            }
                            long j2922222 = j11;
                            scaVar22222.e = zo6.n(j2922222, "tgaccount");
                            j7 = j2922222;
                            if (tu7Var4.c) {
                            }
                            jt7 jt7Var322222 = new jt7(a.b);
                            jt7Var322222.e(str9);
                            String str1922222 = str9;
                            jt7Var322222.F.icon = R.drawable.notification;
                            jt7Var322222.d(sb4222.toString());
                            jt7Var322222.f(16, true);
                            jt7Var322222.i = !tu7Var4.c ? this.H.size() : arrayList12.size();
                            jt7Var322222.w = -15618822;
                            jt7Var322222.r = false;
                            jt7Var322222.F.when = j17;
                            jt7Var322222.k = true;
                            jt7Var322222.i(rt7Var);
                            jt7Var322222.g = activity22222;
                            scaVar22222.n(jt7Var322222);
                            jt7Var322222.s = String.valueOf(Long.MAX_VALUE - j17);
                            jt7Var322222.f(8, (z3 && j16 == j && j15 == j2) ? false : true);
                            jt7Var322222.u = "msg";
                            intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                            intent.putExtra("messageDate", i9);
                            intent.putExtra("dialogId", j16);
                            intent.putExtra(str1822, this.currentAccount);
                            if (tu7Var4.c) {
                            }
                            if (z77Var3 != null) {
                            }
                            jt7Var322222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                            if (z9) {
                            }
                            if (z77Var3 != null) {
                            }
                            keyboardInlineButton = null;
                            tL_inlineButtonTypeCopy = null;
                            if (keyboardInlineButton != null) {
                            }
                            j18 = tu7Var4.a;
                            if (j18 != 489000) {
                            }
                            if (arrayList3.size() == 1) {
                            }
                            if (nth.B(j16)) {
                            }
                            if (bitmap4 != null) {
                            }
                            if (!pm.r2(false)) {
                            }
                            if (iqbVar2 == null) {
                            }
                            s8dVar6 = s8dVar5;
                            boolean z21222222 = z9;
                            Notification notification6222222 = notification4;
                            if (Build.VERSION.SDK_INT >= 26) {
                            }
                            qe4.b("showExtraNotifications: holders.add " + j16);
                            int intValue322222 = num2.intValue();
                            boolean z22222222 = tu7Var4.c;
                            if (file2 != null) {
                            }
                            su7 su7Var222222 = new su7(this, intValue322222, j19, z22222222, j21, str15, s8dVar6, iqbVar3, jt7Var2, str13, j20, str14, jArr2, i24, uri3, i25, z14, z16, z15, i3);
                            arrayList5 = arrayList13;
                            arrayList5.add(su7Var222222);
                            this.h.k(j19, num4);
                            i30 = i7 + 1;
                            arrayList = arrayList5;
                            arrayList15 = arrayList3;
                            z5 = z9;
                            z6 = z8;
                            size = i6;
                            bm6Var12 = bm6Var7;
                            bm6Var11 = bm6Var8;
                            d = sharedPreferences;
                            e = j7;
                            b2 = notification5;
                            bm6Var2 = bm6Var9;
                        }
                        file = N;
                    } else {
                        i12 = 2131747550;
                        file = null;
                    }
                    bitmap = null;
                    if (iqbVar == null) {
                    }
                    if (z12) {
                    }
                    j9 = j6;
                    if (gg7.w1(this.currentAccount).Q1(j9) > 0) {
                    }
                }
                z7 = z5;
                Notification notification7 = b2;
                bm6Var3 = bm6Var12;
                bm6 bm6Var14 = bm6Var2;
                ArrayList arrayList31 = arrayList;
                if (z7) {
                    arrayList2 = arrayList31;
                    notification = notification7;
                    if (this.y.isEmpty()) {
                        if (n21.a) {
                            c50.q(this.h0, new StringBuilder("cancel summary with id "));
                        }
                        str3 = null;
                        p0.b(this.h0, null);
                        i4 = 0;
                        while (i4 < bm6Var3.m()) {
                            bm6 bm6Var15 = bm6Var3;
                            if (!this.y.contains(Long.valueOf(bm6Var15.j(i4)))) {
                                Integer num6 = (Integer) bm6Var15.n(i4);
                                if (n21.a) {
                                    qe4.b("cancel notification id " + num6);
                                }
                                p0.b(num6.intValue(), str3);
                            }
                            i4++;
                            bm6Var3 = bm6Var15;
                        }
                        ArrayList arrayList32 = new ArrayList(arrayList2.size());
                        qe4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
                        HashMap q = !e0() ? str3 : q();
                        ?? k = !e0() ? str3 : k();
                        String channelId = Build.VERSION.SDK_INT >= 26 ? str3 : z7 ? n0 : notification.getChannelId();
                        size2 = arrayList2.size();
                        i5 = 0;
                        while (i5 < size2) {
                            ArrayList arrayList33 = arrayList2;
                            su7 su7Var3 = (su7) arrayList33.get(i5);
                            arrayList32.clear();
                            if (Build.VERSION.SDK_INT < 29 || nth.B(su7Var3.b)) {
                                hashMap = q;
                                bm6Var4 = bm6Var14;
                            } else {
                                jt7 jt7Var4 = su7Var3.h;
                                String str28 = k == 0 ? str3 : (String) k.get(Integer.valueOf(su7Var3.a));
                                long j33 = su7Var3.b;
                                bm6 bm6Var16 = bm6Var14;
                                bm6Var4 = bm6Var16;
                                HashMap hashMap2 = q;
                                String d2 = d(jt7Var4, channelId, hashMap2, str28, j33, su7Var3.c, su7Var3.d, su7Var3.e, su7Var3.f, su7Var3.g, (kc8) bm6Var16.f(j33), su7Var3.i);
                                hashMap = hashMap2;
                                if (d2 != null) {
                                    arrayList32.add(d2);
                                }
                            }
                            qe4.b("showExtraNotifications: holders[" + i5 + "].call()");
                            su7Var3.a();
                            if (!e0() && !arrayList32.isEmpty()) {
                                bna.p(a.b, arrayList32);
                            }
                            i5++;
                            arrayList2 = arrayList33;
                            q = hashMap;
                            bm6Var14 = bm6Var4;
                            str3 = null;
                        }
                    }
                } else {
                    if (n21.a) {
                        c50.q(this.h0, new StringBuilder("show summary with id "));
                    }
                    try {
                        notification2 = notification7;
                        try {
                            p0.d(this.h0, notification2);
                            arrayList2 = arrayList31;
                            notification = notification2;
                        } catch (SecurityException e6) {
                            e = e6;
                            qe4.f(e);
                            arrayList2 = arrayList31;
                            notification = notification2;
                            S(jt7Var, j, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                            str3 = null;
                            i4 = 0;
                            while (i4 < bm6Var3.m()) {
                            }
                            ArrayList arrayList322 = new ArrayList(arrayList2.size());
                            qe4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
                            if (!e0()) {
                            }
                            if (!e0()) {
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                            }
                            size2 = arrayList2.size();
                            i5 = 0;
                            while (i5 < size2) {
                            }
                        }
                    } catch (SecurityException e7) {
                        e = e7;
                        notification2 = notification7;
                    }
                }
                str3 = null;
                i4 = 0;
                while (i4 < bm6Var3.m()) {
                }
                ArrayList arrayList3222 = new ArrayList(arrayList2.size());
                qe4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
                if (!e0()) {
                }
                if (!e0()) {
                }
                if (Build.VERSION.SDK_INT >= 26) {
                }
                size2 = arrayList2.size();
                i5 = 0;
                while (i5 < size2) {
                }
            }
        }
        z5 = true;
        if (z5) {
            c();
        }
        e = getUserConfig().e();
        if (pm.q2()) {
        }
        if (oia.q.length() <= 0) {
        }
        qe4.b("showExtraNotifications: passcode=" + (oia.q.length() <= 0) + " waitingForPasscode=" + z6 + " selfUserId=" + e + " useSummaryNotification=" + z5);
        bm6Var2 = new bm6();
        size = arrayList15.size();
        arrayList = arrayList17;
        while (true) {
            if (i30 >= size) {
            }
            i30 = i7 + 1;
            arrayList = arrayList5;
            arrayList15 = arrayList3;
            z5 = z9;
            z6 = z8;
            size = i6;
            bm6Var12 = bm6Var7;
            bm6Var11 = bm6Var8;
            d = sharedPreferences;
            e = j7;
            b2 = notification5;
            bm6Var2 = bm6Var9;
        }
        z7 = z5;
        Notification notification72 = b2;
        bm6Var3 = bm6Var12;
        bm6 bm6Var142 = bm6Var2;
        ArrayList arrayList312 = arrayList;
        if (z7) {
        }
        str3 = null;
        i4 = 0;
        while (i4 < bm6Var3.m()) {
        }
        ArrayList arrayList32222 = new ArrayList(arrayList2.size());
        qe4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
        if (!e0()) {
        }
        if (!e0()) {
        }
        if (Build.VERSION.SDK_INT >= 26) {
        }
        size2 = arrayList2.size();
        i5 = 0;
        while (i5 < size2) {
        }
    }

    public final void b(z77 z77Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                arrayList.add(0, z77Var);
                return;
            } else if (((z77) arrayList.get(i)).j1() == z77Var.j1() && z77.E0(((z77) arrayList.get(i)).k) == z77.E0(z77Var.k) && ((z77) arrayList.get(i)).K == z77Var.K) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b0() {
        o0.b(new ju7(this, (byte) 4));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(57:589|(4:120|(2:122|(1:124)(1:584))(1:585)|125|(1:127)(3:579|580|(1:582)(1:583)))(1:586)|128|129|(3:558|(1:578)(1:562)|(4:(1:(2:572|(1:574)(1:575))(1:567))(1:576)|568|(1:570)|571)(1:577))(4:132|(5:134|(2:136|(7:143|(3:145|(1:151)(1:149)|150)|152|(1:163)(1:(1:156)(2:159|(1:161)(1:162)))|157|158|142))(1:164)|140|141|142)|165|166)|(3:169|(1:556)(1:174)|(50:178|(1:555)(5:183|(1:185)(1:554)|(2:187|(1:189)(2:190|(2:192|193)(2:549|(1:551)(1:552))))|553|193)|(2:195|(42:197|198|(5:200|(1:202)(1:545)|203|(1:205)(1:544)|206)(1:546)|207|208|(5:535|(1:537)(1:543)|538|(1:540)(1:542)|541)(1:(2:(3:214|(1:216)(1:511)|217)(3:512|(1:514)(1:516)|515)|218)(2:517|(6:(1:520)(1:533)|521|(1:523)(2:(1:530)(1:532)|531)|524|(1:526)(1:528)|527)(33:534|(1:221)(1:510)|222|(1:509)(1:226)|227|(1:508)(1:230)|(1:234)|(1:507)(1:239)|(6:241|(1:243)|244|(1:246)(1:505)|247|(1:249)(1:504))(1:506)|(3:253|254|(1:258))|(1:263)|264|(1:266)|267|268|(1:270)(3:442|443|(2:(2:446|447)(2:449|(1:451))|448)(2:452|(4:454|(2:457|455)|458|459)(17:460|(5:462|(1:(1:465)(2:466|(1:468)))|469|(21:(3:478|(1:486)|487)(3:488|(2:490|(1:498))|487)|274|(2:281|(1:283))|284|285|286|(1:288)|289|(1:291)(1:439)|292|(1:294)(1:(2:423|(1:425)(3:426|427|(4:429|(1:431)(1:436)|432|(1:434)))))|295|(2:419|420)(1:(4:300|301|(1:303)|399)(5:400|(2:402|(1:404)(3:405|(2:407|(1:409))(2:410|(2:412|(2:414|415)))|399))|416|(1:418)|399))|304|(1:398)(6:(3:393|(1:395)(1:397)|396)|(3:314|315|(5:317|(1:378)(1:(1:322)(1:377))|(1:324)(1:376)|325|(1:327)(2:365|(1:367)(1:(1:375)(2:371|(1:373)(1:374)))))(2:379|(1:381)(2:(2:383|(2:387|388))|391)))|392|(0)(0)|325|(0)(0))|328|(2:334|(7:336|(4:338|(3:340|(4:342|(1:344)|345|346)(2:348|349)|347)|350|351)|352|353|(1:361)|362|363))|364|(4:355|357|359|361)|362|363)|272)(2:499|(1:503))|273|274|(4:277|279|281|(0))|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(1:297)|419|420)))|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420)))|219|(0)(0)|222|(1:224)|509|227|(0)|508|(2:232|234)|(1:236)|507|(0)(0)|(4:251|253|254|(2:256|258))|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420))(1:548)|547|198|(0)(0)|207|208|(1:210)|535|(0)(0)|538|(0)(0)|541|219|(0)(0)|222|(0)|509|227|(0)|508|(0)|(0)|507|(0)(0)|(0)|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420))|557|(1:180)|555|(0)(0)|547|198|(0)(0)|207|208|(0)|535|(0)(0)|538|(0)(0)|541|219|(0)(0)|222|(0)|509|227|(0)|508|(0)|(0)|507|(0)(0)|(0)|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420) */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0baa, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 26) goto L522;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0b10, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0b11, code lost:
    
        qe4.f(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03b4 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0488 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0699 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x06d3 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x074a A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x089d A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x08af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x08b7 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x08d2 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x090d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0942 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x094f A[Catch: Exception -> 0x0e20, TRY_ENTER, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0aac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0ad1 A[Catch: Exception -> 0x0e20, TRY_LEAVE, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0af3 A[Catch: all -> 0x0b10, TryCatch #0 {all -> 0x0b10, blocks: (B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05), top: B:285:0x0ad8, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0afd A[Catch: all -> 0x0b10, TryCatch #0 {all -> 0x0b10, blocks: (B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05), top: B:285:0x0ad8, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0b16 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b70  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0ca5 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0cc3 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0ccd  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0cbe  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0b1c  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0b04  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x096a A[Catch: Exception -> 0x0e20, TRY_LEAVE, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x08f3  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0854 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0860 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0567 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:577:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x03ab A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Type inference failed for: r12v76 */
    /* JADX WARN: Type inference failed for: r12v77 */
    /* JADX WARN: Type inference failed for: r12v78 */
    /* JADX WARN: Type inference failed for: r12v79 */
    /* JADX WARN: Type inference failed for: r12v82 */
    /* JADX WARN: Type inference failed for: r12v86 */
    /* JADX WARN: Type inference failed for: r12v87 */
    /* JADX WARN: Type inference failed for: r53v0, types: [jh0, vu7] */
    /* JADX WARN: Type inference failed for: r5v82, types: [z77] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(boolean z) {
        long j;
        long j2;
        z77 z77Var;
        Bitmap bitmap;
        String str;
        long j3;
        long j4;
        String str2;
        String str3;
        long j5;
        iqb iqbVar;
        boolean z2;
        long j6;
        long j7;
        long j8;
        long j9;
        iqb iqbVar2;
        boolean z3;
        boolean z4;
        String L0;
        boolean z5;
        String str4;
        String L02;
        boolean z6;
        boolean z7;
        Bitmap bitmap2;
        boolean z8;
        String str5;
        SharedPreferences sharedPreferences;
        long j10;
        String t;
        String str6;
        boolean z9;
        String str7;
        boolean z10;
        boolean z11;
        String str8;
        SharedPreferences sharedPreferences2;
        long j11;
        boolean z12;
        boolean z13;
        String str9;
        String str10;
        boolean z14;
        long j12;
        long j13;
        Integer num;
        int i;
        boolean z15;
        String str11;
        int i2;
        boolean z16;
        long j14;
        String str12;
        long j15;
        String string;
        boolean z17;
        boolean z18;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z19;
        boolean z20;
        boolean z21;
        int i8;
        String str13;
        boolean z22;
        int i9;
        int i10;
        String str14;
        int i11;
        int i12;
        boolean z23;
        boolean z24;
        s8d s8dVar;
        iqb iqbVar3;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        int i13;
        int i14;
        int i15;
        long[] jArr;
        Uri uri;
        Uri uri2;
        int i16;
        int i17;
        boolean z25;
        Uri uri3;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        String str15;
        String str16;
        int ringerMode;
        String string2;
        boolean z26;
        boolean z27;
        int i23;
        boolean z28;
        int i24;
        boolean[] zArr;
        CharSequence charSequence;
        String G;
        String str17;
        if (!getUserConfig().o() || ((this.a.isEmpty() && this.H.isEmpty()) || !(oia.M0 || this.currentAccount == zhf.w0))) {
            j();
            return;
        }
        try {
            getConnectionsManager().resumeNetworkMaybe();
            long j16 = 0;
            uu7 uu7Var = null;
            for (int i25 = 0; i25 < this.a.size(); i25++) {
                ?? r5 = (z77) this.a.get(i25);
                long j17 = r5.k.date;
                if (j16 < j17) {
                    uu7Var = r5;
                    j16 = j17;
                }
            }
            for (int i26 = 0; i26 < this.H.size(); i26++) {
                uu7 uu7Var2 = (uu7) this.H.get(i26);
                long j18 = uu7Var2.e;
                if (j16 < j18 / 1000) {
                    uu7Var = uu7Var2;
                    j16 = j18 / 1000;
                }
            }
            if (uu7Var == null) {
                return;
            }
            if (uu7Var instanceof uu7) {
                uu7 uu7Var3 = uu7Var;
                thc thcVar = new thc();
                thcVar.date = (int) (System.currentTimeMillis() / 1000);
                boolean z29 = false;
                int i27 = 0;
                j = 1000;
                for (int i28 = 0; i28 < this.H.size(); i28++) {
                    z29 |= ((uu7) this.H.get(i28)).d;
                    thcVar.date = Math.min(thcVar.date, (int) (((uu7) this.H.get(i28)).e / 1000));
                    i27 += ((uu7) this.H.get(i28)).c.size();
                }
                j2 = 0;
                wnc wncVar = new wnc();
                long j19 = uu7Var3.a;
                wncVar.user_id = j19;
                thcVar.dialog_id = j19;
                thcVar.peer_id = wncVar;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                L(arrayList, arrayList2);
                Bitmap I = oia.o() >= 1 ? I(arrayList2) : null;
                String G2 = (z29 || this.H.size() >= 2 || arrayList.isEmpty()) ? rf6.G(i27, "Stories", new Object[0]) : (String) arrayList.get(0);
                if (z29) {
                    G = rf6.G(i27, "StoryNotificationHidden", new Object[0]);
                    thcVar.message = G;
                } else if (arrayList.isEmpty()) {
                    thcVar.message = "";
                    str17 = "";
                    z77 z77Var2 = new z77(this.currentAccount, thcVar, str17, G2, G2, false, false, false, false);
                    z77Var2.K = true;
                    z77Var = z77Var2;
                    bitmap = I;
                } else if (arrayList.size() == 1) {
                    if (i27 == 1) {
                        G = rf6.N0("StoryNotificationSingle");
                        thcVar.message = G;
                    } else {
                        G = rf6.G(i27, "StoryNotification1", arrayList.get(0));
                        thcVar.message = G;
                    }
                } else if (arrayList.size() == 2) {
                    G = rf6.Z(2131744016, arrayList.get(0), arrayList.get(1));
                    thcVar.message = G;
                } else if (arrayList.size() == 3 && this.H.size() == 3) {
                    G = rf6.Z(2131744015, e((String) arrayList.get(0)), e((String) arrayList.get(1)), e((String) arrayList.get(2)));
                    thcVar.message = G;
                } else {
                    G = rf6.G(this.H.size() - 2, "StoryNotification4", e((String) arrayList.get(0)), e((String) arrayList.get(1)));
                    thcVar.message = G;
                }
                str17 = G;
                z77 z77Var22 = new z77(this.currentAccount, thcVar, str17, G2, G2, false, false, false, false);
                z77Var22.K = true;
                z77Var = z77Var22;
                bitmap = I;
            } else {
                j = 1000;
                j2 = 0;
                z77Var = (z77) this.a.get(0);
                bitmap = null;
            }
            SharedPreferences d = getAccountInstance().d();
            int i29 = d.getInt("dismissDate", 0);
            if (!z77Var.K && z77Var.k.date <= i29) {
                j();
                return;
            }
            long D0 = z77Var.D0();
            long i210 = z77.i2(this.currentAccount, z77Var.k, getMessagesController().A2(z77Var));
            boolean z30 = z77Var.K;
            if (z77Var.k.mentioned) {
                str = "";
                j3 = z77Var.d1();
            } else {
                str = "";
                j3 = D0;
            }
            z77Var.j1();
            bnc bncVar = z77Var.k.peer_id;
            long j20 = bncVar.chat_id;
            if (j20 == j2) {
                j20 = bncVar.channel_id;
            }
            long j21 = j3;
            long j22 = bncVar.user_id;
            if (z77Var.D3() && (j22 == j2 || j22 == getUserConfig().e())) {
                j22 = z77Var.k.from_id.user_id;
            }
            if (z77Var.D0() == 489000 && z77Var.a1() != null) {
                if (z77Var.a1().longValue() >= j2) {
                    j22 = z77Var.a1().longValue();
                    j20 = j2;
                } else {
                    j20 = z77Var.a1().longValue();
                    j22 = j2;
                }
            }
            s8d b2 = getMessagesController().b2(Long.valueOf(j22));
            if (j20 != j2) {
                j4 = j20;
                iqbVar = getMessagesController().O0(Long.valueOf(j4));
                z2 = (iqbVar == null && z77Var.w3()) ? z77Var.f : gd2.T(iqbVar) && !iqbVar.megagroup;
                str2 = "file://";
                str3 = "currentAccount";
                j5 = j21;
            } else {
                j4 = j20;
                str2 = "file://";
                str3 = "currentAccount";
                j5 = j21;
                iqbVar = null;
                z2 = false;
            }
            int p = p(j5, i210);
            if (p == -1) {
                Boolean valueOf = Boolean.valueOf(z2);
                boolean z31 = z77Var.I;
                j7 = j5;
                j6 = i210;
                j9 = j4;
                iqbVar2 = iqbVar;
                z3 = A(D0, valueOf, z31, z31);
                j8 = D0;
            } else {
                j6 = i210;
                j7 = j5;
                j8 = D0;
                j9 = j4;
                iqbVar2 = iqbVar;
                z3 = p != 2;
            }
            String u = (((j20 == j2 || iqbVar2 != null) && b2 != null) || !z77Var.w3()) ? iqbVar2 != null ? u(iqbVar2) : iif.r(b2) : z77Var.b;
            boolean z32 = pm.q2() || oia.A;
            String str18 = u;
            boolean equalsIgnoreCase = "samsung".equalsIgnoreCase(Build.MANUFACTURER);
            if (nth.B(j8)) {
                z4 = equalsIgnoreCase;
            } else {
                if (equalsIgnoreCase) {
                    z4 = equalsIgnoreCase;
                } else {
                    z4 = equalsIgnoreCase;
                    if (this.f.m() <= 1) {
                    }
                }
                if (!z32) {
                    L0 = str18;
                    z5 = true;
                    if (!z77Var.I || z77Var.J) {
                        str4 = L0;
                        if (!d.getBoolean("EnableReactionsPreview", true)) {
                            L02 = rf6.L0(2131747550);
                            if (z4) {
                                z6 = z5;
                                z7 = z3;
                                bitmap2 = bitmap;
                                z8 = z30;
                                str5 = str;
                            } else {
                                z6 = z5;
                                if (zhf.c() <= 1) {
                                    str5 = str;
                                } else if (this.f.m() == 1) {
                                    str5 = iif.j(getUserConfig().f());
                                } else {
                                    str5 = iif.j(getUserConfig().f()) + "・";
                                }
                                z7 = z3;
                                if (this.f.m() == 1) {
                                    bitmap2 = bitmap;
                                    z8 = z30;
                                } else {
                                    z8 = z30;
                                    if (this.f.m() == 1) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(str5);
                                        bitmap2 = bitmap;
                                        sb.append(rf6.G(this.M, "NewMessages", new Object[0]));
                                        str5 = sb.toString();
                                    } else {
                                        bitmap2 = bitmap;
                                        str5 = str5 + rf6.Z(2131747477, rf6.G(this.M, "NewMessages", new Object[0]), rf6.G(this.f.m(), "FromChats", new Object[0]));
                                    }
                                }
                            }
                            jt7 jt7Var = new jt7(a.b);
                            iqb iqbVar4 = iqbVar2;
                            if (this.a.size() > 1 || z4) {
                                sharedPreferences = d;
                                j10 = j22;
                                String str19 = str;
                                boolean[] zArr2 = new boolean[1];
                                t = t(z77Var, zArr2);
                                boolean z33 = !z77Var.k.silent || z77Var.I;
                                if (t == null) {
                                    return;
                                }
                                if (!z6) {
                                    str6 = t;
                                } else if (iqbVar4 != null && !z4) {
                                    str6 = t.replace(" @ " + L02, str19);
                                } else if (zArr2[0]) {
                                    str6 = t.replace(L02 + ": ", str19);
                                } else {
                                    str6 = t.replace(L02 + " ", str19);
                                }
                                jt7Var.d(str6);
                                if (z4) {
                                    str5 = str6;
                                }
                                et7 et7Var = new et7((byte) 0);
                                et7Var.e(str6);
                                jt7Var.i(et7Var);
                                z9 = z33;
                                str7 = str19;
                            } else {
                                jt7Var.d(str5);
                                et7 et7Var2 = new et7((byte) 1);
                                et7Var2.f(L02);
                                j10 = j22;
                                int min = Math.min(10, this.a.size());
                                boolean[] zArr3 = new boolean[1];
                                sharedPreferences = d;
                                int i30 = 0;
                                ?? r12 = 2;
                                String str20 = null;
                                String str21 = str;
                                while (i30 < min) {
                                    int i31 = min;
                                    z77 z77Var3 = (z77) this.a.get(i30);
                                    int i32 = i30;
                                    String t2 = t(z77Var3, zArr3);
                                    if (t2 != null) {
                                        zArr = zArr3;
                                        if (z77Var3.K || z77Var3.k.date > i29) {
                                            r12 = r12;
                                            if (r12 == 2) {
                                                r12 = z77Var3.k.silent || z77Var3.I;
                                                str20 = t2;
                                            }
                                            if (this.f.m() != 1 || !z6) {
                                                charSequence = str21;
                                            } else if (iqbVar4 != null) {
                                                charSequence = str21;
                                                t2 = t2.replace(" @ " + L02, charSequence);
                                            } else {
                                                charSequence = str21;
                                                t2 = zArr[0] ? t2.replace(L02 + ": ", charSequence) : t2.replace(L02 + " ", charSequence);
                                            }
                                            et7Var2.d(t2);
                                            i30 = i32 + 1;
                                            str21 = charSequence;
                                            min = i31;
                                            zArr3 = zArr;
                                            r12 = r12;
                                        }
                                    } else {
                                        zArr = zArr3;
                                    }
                                    charSequence = str21;
                                    i30 = i32 + 1;
                                    str21 = charSequence;
                                    min = i31;
                                    zArr3 = zArr;
                                    r12 = r12;
                                }
                                str7 = str21;
                                et7Var2.g(str5);
                                jt7Var.i(et7Var2);
                                t = str20;
                                z9 = r12;
                            }
                            if (z && z7) {
                                MediaController x = MediaController.x();
                                q40 q40Var = x.z1;
                                if (!(x.A1 != null || (q40Var != null && q40Var.g)) && !z9) {
                                    z10 = false;
                                    if (z10 && j8 == j7 && iqbVar4 != null) {
                                        sharedPreferences2 = sharedPreferences;
                                        boolean z34 = sharedPreferences2.getBoolean("custom_" + j8, false);
                                        int i33 = ws7.J2;
                                        if (z34) {
                                            i24 = sharedPreferences2.getInt("smart_max_count_" + j8, 2);
                                            i33 = sharedPreferences2.getInt("smart_delay_" + j8, ws7.J2);
                                        } else {
                                            i24 = 2;
                                        }
                                        if (i24 != 0) {
                                            Point point = (Point) this.e.f(j8);
                                            if (point == null) {
                                                this.e.k(j8, new Point(1, (int) (SystemClock.elapsedRealtime() / j)));
                                            } else {
                                                z11 = z9;
                                                if (point.y + i33 < SystemClock.elapsedRealtime() / j) {
                                                    point.set(1, (int) (SystemClock.elapsedRealtime() / j));
                                                    str8 = str7;
                                                } else {
                                                    int i34 = point.x;
                                                    if (i34 < i24) {
                                                        str8 = str7;
                                                        point.set(i34 + 1, (int) (SystemClock.elapsedRealtime() / j));
                                                    } else {
                                                        str8 = str7;
                                                        z10 = true;
                                                    }
                                                }
                                            }
                                        }
                                        z11 = z9;
                                        str8 = str7;
                                    } else {
                                        z11 = z9;
                                        str8 = str7;
                                        sharedPreferences2 = sharedPreferences;
                                    }
                                    if (z10) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("sound_enabled_");
                                        j11 = j6;
                                        sb2.append(r(j8, j11, false));
                                        if (!sharedPreferences2.getBoolean(sb2.toString(), true)) {
                                            z12 = true;
                                            String path = Settings.System.DEFAULT_NOTIFICATION_URI.getPath();
                                            z13 = a.x;
                                            boolean z35 = !z13;
                                            r(j8, j11, false);
                                            if (this.k0.e(j8, j11)) {
                                                long j23 = j8;
                                                z14 = z8;
                                                long j24 = j11;
                                                int c = this.k0.c(0, j23, j24, "vibrate_");
                                                int c2 = this.k0.c(3, j23, j24, "priority_");
                                                j13 = j23;
                                                str9 = t;
                                                str10 = str8;
                                                long d2 = this.k0.d(j13, j24);
                                                if (d2 != j2) {
                                                    str11 = getMediaDataController().D0.e(d2);
                                                    z15 = true;
                                                } else {
                                                    str11 = this.k0.f(j13, j24);
                                                    z15 = false;
                                                }
                                                j12 = j24;
                                                int c3 = this.k0.c(0, j13, j12, "color_");
                                                num = c3 != 0 ? Integer.valueOf(c3) : null;
                                                i2 = c;
                                                i = c2;
                                            } else {
                                                str9 = t;
                                                str10 = str8;
                                                z14 = z8;
                                                j12 = j11;
                                                j13 = j8;
                                                num = null;
                                                i = 3;
                                                z15 = false;
                                                str11 = null;
                                                i2 = 0;
                                            }
                                            String str22 = str5;
                                            if (!z77Var.I || z77Var.J) {
                                                z16 = z12;
                                                j14 = j13;
                                                str12 = L02;
                                                j15 = sharedPreferences2.getLong("ReactionSoundDocId", 0L);
                                                if (j15 != 0) {
                                                    string = getMediaDataController().D0.e(j15);
                                                    z17 = true;
                                                } else {
                                                    string = sharedPreferences2.getString("ReactionSoundPath", path);
                                                    z17 = false;
                                                }
                                                int i35 = sharedPreferences2.getInt("vibrate_react", 0);
                                                int i36 = sharedPreferences2.getInt("priority_react", 1);
                                                int i37 = sharedPreferences2.getInt("ReactionsLed", -16776961);
                                                z18 = z17;
                                                i3 = z77Var.J ? 5 : 4;
                                                i4 = i37;
                                                i5 = i36;
                                                i6 = i35;
                                            } else if (j20 != j2) {
                                                if (z2) {
                                                    z16 = z12;
                                                    j14 = j13;
                                                    long j25 = j2;
                                                    str12 = L02;
                                                    long j26 = sharedPreferences2.getLong("ChannelSoundDocId", j25);
                                                    if (j26 != j25) {
                                                        string = getMediaDataController().D0.e(j26);
                                                        z28 = true;
                                                    } else {
                                                        string = sharedPreferences2.getString("ChannelSoundPath", path);
                                                        z28 = false;
                                                    }
                                                    int i38 = sharedPreferences2.getInt("vibrate_channel", 0);
                                                    int i39 = sharedPreferences2.getInt("priority_channel", 1);
                                                    i23 = sharedPreferences2.getInt("ChannelLed", -16776961);
                                                    z18 = z28;
                                                    i5 = i39;
                                                    i6 = i38;
                                                    i3 = 2;
                                                } else {
                                                    z16 = z12;
                                                    j14 = j13;
                                                    str12 = L02;
                                                    long j27 = sharedPreferences2.getLong("GroupSoundDocId", 0L);
                                                    if (j27 != 0) {
                                                        string = getMediaDataController().D0.e(j27);
                                                        z27 = true;
                                                    } else {
                                                        string = sharedPreferences2.getString("GroupSoundPath", path);
                                                        z27 = false;
                                                    }
                                                    int i40 = sharedPreferences2.getInt("vibrate_group", 0);
                                                    int i41 = sharedPreferences2.getInt("priority_group", 1);
                                                    i23 = sharedPreferences2.getInt("GroupLed", -16776961);
                                                    z18 = z27;
                                                    i5 = i41;
                                                    i6 = i40;
                                                    i3 = 0;
                                                }
                                                i4 = i23;
                                            } else {
                                                z16 = z12;
                                                j14 = j13;
                                                long j28 = j2;
                                                str12 = L02;
                                                if (j10 != j28) {
                                                    long j29 = sharedPreferences2.getLong(z14 ? "StoriesSoundDocId" : "GlobalSoundDocId", j28);
                                                    if (j29 != j28) {
                                                        string2 = getMediaDataController().D0.e(j29);
                                                        z26 = true;
                                                    } else {
                                                        string2 = sharedPreferences2.getString(z14 ? "StoriesSoundPath" : "GlobalSoundPath", path);
                                                        z26 = false;
                                                    }
                                                    i6 = sharedPreferences2.getInt("vibrate_messages", 0);
                                                    String str23 = string2;
                                                    i5 = sharedPreferences2.getInt("priority_messages", 1);
                                                    z18 = z26;
                                                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                                                    i3 = z14 ? 3 : 1;
                                                    string = str23;
                                                } else {
                                                    string = null;
                                                    i7 = 4;
                                                    i4 = -16776961;
                                                    i6 = 0;
                                                    i5 = 0;
                                                    i3 = 1;
                                                    z18 = false;
                                                    if (i6 != i7) {
                                                        z19 = true;
                                                        i6 = 0;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (!TextUtils.isEmpty(str11) || TextUtils.equals(string, str11)) {
                                                        str11 = string;
                                                        z15 = z18;
                                                        z20 = true;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                    z21 = z19;
                                                    if (i != 3 || i5 == i) {
                                                        i8 = i5;
                                                    } else {
                                                        i8 = i;
                                                        z20 = false;
                                                    }
                                                    if (num != null && num.intValue() != i4) {
                                                        i4 = num.intValue();
                                                        z20 = false;
                                                    }
                                                    if (i2 != 0 || i2 == 4 || i2 == i6) {
                                                        i2 = i6;
                                                        str13 = str12;
                                                        z22 = z20;
                                                    } else {
                                                        str13 = str12;
                                                        z22 = false;
                                                    }
                                                    if (z13) {
                                                        if (!sharedPreferences2.getBoolean("EnableInAppSounds", true)) {
                                                            str11 = null;
                                                        }
                                                        i10 = !sharedPreferences2.getBoolean("EnableInAppVibrate", true) ? 2 : i2;
                                                        i9 = sharedPreferences2.getBoolean("EnableInAppPopup", true) ? 2 : 0;
                                                    } else {
                                                        i9 = i8;
                                                        i10 = i2;
                                                    }
                                                    if (z21 && i10 != 2) {
                                                        try {
                                                            ringerMode = s0.getRingerMode();
                                                            if (ringerMode != 0 && ringerMode != 1) {
                                                                i10 = 2;
                                                            }
                                                        } catch (Exception e) {
                                                            qe4.f(e);
                                                        }
                                                    }
                                                    if (z16) {
                                                        i10 = 0;
                                                        i4 = 0;
                                                        i9 = 0;
                                                        str11 = null;
                                                    }
                                                    Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append("com.tmessages.openchat");
                                                    boolean z36 = z22;
                                                    sb3.append(Math.random());
                                                    sb3.append(ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    intent.setAction(sb3.toString());
                                                    intent.setFlags(67108864);
                                                    if (z77Var.O) {
                                                        intent.putExtra("oauth_url", z77Var.b);
                                                    }
                                                    if (z77Var.J) {
                                                        str14 = str13;
                                                        if (z77Var.N) {
                                                            if (j20 != j2) {
                                                                i11 = i10;
                                                                i13 = i4;
                                                                intent.putExtra("chatId", j9);
                                                            } else {
                                                                i11 = i10;
                                                                i13 = i4;
                                                                if (j10 != 0) {
                                                                    intent.putExtra("userId", j10);
                                                                }
                                                            }
                                                            intent.putExtra("storyId", Math.abs(z77Var.j1()));
                                                            z23 = z15;
                                                            i12 = i13;
                                                        } else {
                                                            i11 = i10;
                                                            long j30 = j10;
                                                            long j31 = j9;
                                                            i12 = i4;
                                                            z23 = z15;
                                                            if (z77Var.K) {
                                                                long[] jArr2 = new long[this.H.size()];
                                                                for (int i42 = 0; i42 < this.H.size(); i42++) {
                                                                    jArr2[i42] = ((uu7) this.H.get(i42)).a;
                                                                }
                                                                intent.putExtra("storyDialogIds", jArr2);
                                                            } else {
                                                                boolean B = nth.B(j14);
                                                                bm6 bm6Var = this.f;
                                                                if (B) {
                                                                    z24 = z36;
                                                                    s8dVar = b2;
                                                                    iqbVar3 = iqbVar4;
                                                                    if (bm6Var.m() == 1 && j14 != r0) {
                                                                        intent.putExtra("encId", nth.h(j14));
                                                                    }
                                                                } else {
                                                                    z24 = z36;
                                                                    if (bm6Var.m() == 1) {
                                                                        if (j20 != j2) {
                                                                            intent.putExtra("chatId", j31);
                                                                        } else if (j30 != 0) {
                                                                            intent.putExtra("userId", j30);
                                                                        }
                                                                    }
                                                                    if (!pm.q2() && !oia.A && this.f.m() == 1 && Build.VERSION.SDK_INT < 28) {
                                                                        if (iqbVar4 != null) {
                                                                            iqbVar3 = iqbVar4;
                                                                            wsb wsbVar = iqbVar3.photo;
                                                                            if (wsbVar != null && (fileLocation2 = wsbVar.photo_small) != null && fileLocation2.volume_id != 0 && fileLocation2.local_id != 0) {
                                                                                fileLocation = fileLocation2;
                                                                                s8dVar = b2;
                                                                            }
                                                                            s8dVar = b2;
                                                                        } else {
                                                                            iqbVar3 = iqbVar4;
                                                                            if (b2 != null) {
                                                                                s8dVar = b2;
                                                                                q9d q9dVar = s8dVar.photo;
                                                                                if (q9dVar != null && (fileLocation = q9dVar.photo_small) != null && fileLocation.volume_id != 0 && fileLocation.local_id != 0) {
                                                                                }
                                                                            }
                                                                            s8dVar = b2;
                                                                        }
                                                                        String str24 = str3;
                                                                        intent.putExtra(str24, this.currentAccount);
                                                                        PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                                        jt7Var.e(str14);
                                                                        jt7Var.F.icon = R.drawable.notification;
                                                                        jt7Var.f(16, true);
                                                                        jt7Var.i = this.M;
                                                                        jt7Var.g = activity;
                                                                        jt7Var.q = this.i0;
                                                                        jt7Var.r = true;
                                                                        jt7Var.k = true;
                                                                        jt7Var.F.when = z77Var.k.date * j;
                                                                        jt7Var.w = -15618822;
                                                                        jt7Var.u = "msg";
                                                                        if (iqbVar3 == null && s8dVar != null && (str15 = s8dVar.phone) != null && str15.length() > 0) {
                                                                            str16 = "tel:+" + s8dVar.phone;
                                                                            if (!str16.isEmpty()) {
                                                                                jt7Var.G.add(str16);
                                                                            }
                                                                        }
                                                                        Intent intent2 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                                        intent2.putExtra("messageDate", z77Var.k.date);
                                                                        intent2.putExtra(str24, this.currentAccount);
                                                                        if (z77Var.K) {
                                                                            intent2.putExtra("story", true);
                                                                        }
                                                                        if (z77Var.J) {
                                                                            i22 = 1;
                                                                        } else {
                                                                            i22 = 1;
                                                                            intent2.putExtra("storyReaction", true);
                                                                        }
                                                                        jt7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent2, 167772160);
                                                                        if (bitmap2 == null) {
                                                                            jt7Var.g(bitmap2);
                                                                        } else if (fileLocation != null) {
                                                                            BitmapDrawable y = sq5.z().y(fileLocation);
                                                                            if (y != null) {
                                                                                jt7Var.g(y.getBitmap());
                                                                            } else {
                                                                                try {
                                                                                    getFileLoader().getClass();
                                                                                    File N = le4.N(fileLocation, true);
                                                                                    if (N.exists()) {
                                                                                        float M = 160.0f / pm.M(50.0f);
                                                                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                                                                        options.inSampleSize = M < 1.0f ? 1 : (int) M;
                                                                                        Bitmap decodeFile = BitmapFactory.decodeFile(N.getAbsolutePath(), options);
                                                                                        if (decodeFile != null) {
                                                                                            jt7Var.g(decodeFile);
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable unused) {
                                                                                }
                                                                            }
                                                                        }
                                                                        boolean z37 = z11;
                                                                        if (z || z37) {
                                                                            jt7Var.j = -1;
                                                                        } else if (i9 == 0) {
                                                                            jt7Var.j = 0;
                                                                            if (Build.VERSION.SDK_INT >= 26) {
                                                                                i14 = 3;
                                                                            }
                                                                            i14 = 0;
                                                                        } else {
                                                                            int i43 = 1;
                                                                            if (i9 != 1) {
                                                                                if (i9 == 2) {
                                                                                    i43 = 1;
                                                                                } else {
                                                                                    if (i9 == 4) {
                                                                                        jt7Var.j = -2;
                                                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                                                            i14 = 1;
                                                                                        }
                                                                                    } else if (i9 == 5) {
                                                                                        jt7Var.j = -1;
                                                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                                                            i14 = 2;
                                                                                        }
                                                                                    }
                                                                                    i14 = 0;
                                                                                }
                                                                            }
                                                                            jt7Var.j = i43;
                                                                            if (Build.VERSION.SDK_INT >= 26) {
                                                                                i14 = 4;
                                                                            }
                                                                            i14 = 0;
                                                                        }
                                                                        if (z37 || z16) {
                                                                            i15 = i12;
                                                                            long[] jArr3 = {0, 0};
                                                                            jt7Var.F.vibrate = jArr3;
                                                                            jArr = jArr3;
                                                                            uri = null;
                                                                        } else {
                                                                            if (z13 || (sharedPreferences2.getBoolean("EnableInAppPreview", true) && str9 != null)) {
                                                                                jt7Var.k(str9.length() > 100 ? str9.substring(0, 100).replace('\n', ' ').trim() + "..." : str9);
                                                                            }
                                                                            if (str11 != null && !str11.equalsIgnoreCase("NoSound")) {
                                                                                int i44 = Build.VERSION.SDK_INT;
                                                                                if (i44 >= 26) {
                                                                                    if (str11.equalsIgnoreCase("Default") || str11.equals(path)) {
                                                                                        uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                                                                                    } else if (z23) {
                                                                                        Context context = a.b;
                                                                                        StringBuilder sb4 = new StringBuilder();
                                                                                        a.d();
                                                                                        sb4.append("org.telegram.messenger.beta");
                                                                                        sb4.append(".provider");
                                                                                        uri = FileProvider.c(context, sb4.toString(), new File(str11));
                                                                                        a.b.grantUriPermission("com.android.systemui", uri, 1);
                                                                                    } else {
                                                                                        uri = Uri.parse(str11);
                                                                                    }
                                                                                    if (i12 == 0) {
                                                                                        Notification notification = jt7Var.F;
                                                                                        i15 = i12;
                                                                                        notification.ledARGB = i15;
                                                                                        notification.ledOnMS = 1000;
                                                                                        notification.ledOffMS = 1000;
                                                                                        notification.flags = (notification.flags & (-2)) | 1;
                                                                                    } else {
                                                                                        i15 = i12;
                                                                                    }
                                                                                    i21 = i11;
                                                                                    if (i21 != 2) {
                                                                                        jArr = new long[]{0, 0};
                                                                                        jt7Var.F.vibrate = jArr;
                                                                                    } else if (i21 == 1) {
                                                                                        jArr = new long[]{0, 100, 0, 100};
                                                                                        jt7Var.F.vibrate = jArr;
                                                                                    } else if (i21 == 0 || i21 == 4) {
                                                                                        jt7Var.F.defaults = 2;
                                                                                        jArr = new long[0];
                                                                                    } else if (i21 == 3) {
                                                                                        jArr = new long[]{0, 1000};
                                                                                        jt7Var.F.vibrate = jArr;
                                                                                    } else {
                                                                                        jArr = null;
                                                                                    }
                                                                                } else if (str11.equals(path)) {
                                                                                    jt7Var.h(Settings.System.DEFAULT_NOTIFICATION_URI);
                                                                                } else {
                                                                                    if (i44 >= 24) {
                                                                                        String str25 = str2;
                                                                                        if (str11.startsWith(str25) && !pm.K1(Uri.parse(str11), 0)) {
                                                                                            try {
                                                                                                Context context2 = a.b;
                                                                                                StringBuilder sb5 = new StringBuilder();
                                                                                                a.d();
                                                                                                sb5.append("org.telegram.messenger.beta");
                                                                                                sb5.append(".provider");
                                                                                                Uri c4 = FileProvider.c(context2, sb5.toString(), new File(str11.replace(str25, str10)));
                                                                                                a.b.grantUriPermission("com.android.systemui", c4, 1);
                                                                                                jt7Var.h(c4);
                                                                                            } catch (Exception unused2) {
                                                                                                jt7Var.h(Uri.parse(str11));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    jt7Var.h(Uri.parse(str11));
                                                                                }
                                                                            }
                                                                            uri = null;
                                                                            if (i12 == 0) {
                                                                            }
                                                                            i21 = i11;
                                                                            if (i21 != 2) {
                                                                            }
                                                                        }
                                                                        if (!pm.q2() && !oia.A && z77Var.D0() == 777000) {
                                                                            TLRPC.ReplyMarkup replyMarkup = z77Var.k.reply_markup;
                                                                            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                                                                ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList3 = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
                                                                                int size = arrayList3.size();
                                                                                int i45 = 0;
                                                                                boolean z38 = false;
                                                                                while (i45 < size) {
                                                                                    TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList3.get(i45);
                                                                                    int size2 = keyboardInlineButtonRow.buttons.size();
                                                                                    boolean z39 = z38;
                                                                                    int i46 = 0;
                                                                                    while (i46 < size2) {
                                                                                        TL_keyboard.KeyboardInlineButton keyboardInlineButton = keyboardInlineButtonRow.buttons.get(i46);
                                                                                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) jvd.a(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class);
                                                                                        if (tL_inlineButtonTypeCallback != null) {
                                                                                            uri3 = uri;
                                                                                            i18 = i14;
                                                                                            i19 = size;
                                                                                            Intent intent3 = new Intent(a.b, (Class<?>) NotificationCallbackReceiver.class);
                                                                                            intent3.putExtra(str24, this.currentAccount);
                                                                                            i20 = i15;
                                                                                            long j32 = j14;
                                                                                            intent3.putExtra("did", j32);
                                                                                            byte[] bArr = tL_inlineButtonTypeCallback.data;
                                                                                            if (bArr != null) {
                                                                                                intent3.putExtra("data", bArr);
                                                                                            }
                                                                                            intent3.putExtra("mid", z77Var.j1());
                                                                                            String str26 = keyboardInlineButton.text;
                                                                                            Context context3 = a.b;
                                                                                            int i47 = this.L;
                                                                                            j14 = j32;
                                                                                            this.L = i47 + 1;
                                                                                            jt7Var.a(0, PendingIntent.getBroadcast(context3, i47, intent3, 167772160), str26);
                                                                                            z39 = true;
                                                                                        } else {
                                                                                            uri3 = uri;
                                                                                            i18 = i14;
                                                                                            i19 = size;
                                                                                            i20 = i15;
                                                                                        }
                                                                                        i46++;
                                                                                        uri = uri3;
                                                                                        i14 = i18;
                                                                                        size = i19;
                                                                                        i15 = i20;
                                                                                    }
                                                                                    i45++;
                                                                                    z38 = z39;
                                                                                    size = size;
                                                                                }
                                                                                uri2 = uri;
                                                                                i16 = i14;
                                                                                i17 = i15;
                                                                                z25 = z38;
                                                                                if (!z25 && Build.VERSION.SDK_INT < 24 && oia.q.length() == 0 && x()) {
                                                                                    Intent intent4 = new Intent(a.b, (Class<?>) PopupReplyReceiver.class);
                                                                                    intent4.putExtra(str24, this.currentAccount);
                                                                                    jt7Var.a(R.drawable.ic_ab_reply, PendingIntent.getBroadcast(a.b, 2, intent4, 167772160), rf6.L0(2131745792));
                                                                                }
                                                                                a0(jt7Var, str22, j14, j12, str18, jArr, i17, uri2, i16, z24, z35, z16, i3);
                                                                                U();
                                                                                return;
                                                                            }
                                                                        }
                                                                        uri2 = uri;
                                                                        i16 = i14;
                                                                        i17 = i15;
                                                                        z25 = false;
                                                                        if (!z25) {
                                                                            Intent intent42 = new Intent(a.b, (Class<?>) PopupReplyReceiver.class);
                                                                            intent42.putExtra(str24, this.currentAccount);
                                                                            jt7Var.a(R.drawable.ic_ab_reply, PendingIntent.getBroadcast(a.b, 2, intent42, 167772160), rf6.L0(2131745792));
                                                                        }
                                                                        a0(jt7Var, str22, j14, j12, str18, jArr, i17, uri2, i16, z24, z35, z16, i3);
                                                                        U();
                                                                        return;
                                                                    }
                                                                    s8dVar = b2;
                                                                    iqbVar3 = iqbVar4;
                                                                }
                                                                fileLocation = null;
                                                                String str242 = str3;
                                                                intent.putExtra(str242, this.currentAccount);
                                                                PendingIntent activity2 = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                                jt7Var.e(str14);
                                                                jt7Var.F.icon = R.drawable.notification;
                                                                jt7Var.f(16, true);
                                                                jt7Var.i = this.M;
                                                                jt7Var.g = activity2;
                                                                jt7Var.q = this.i0;
                                                                jt7Var.r = true;
                                                                jt7Var.k = true;
                                                                jt7Var.F.when = z77Var.k.date * j;
                                                                jt7Var.w = -15618822;
                                                                jt7Var.u = "msg";
                                                                if (iqbVar3 == null) {
                                                                    str16 = "tel:+" + s8dVar.phone;
                                                                    if (!str16.isEmpty()) {
                                                                    }
                                                                }
                                                                Intent intent22 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                                intent22.putExtra("messageDate", z77Var.k.date);
                                                                intent22.putExtra(str242, this.currentAccount);
                                                                if (z77Var.K) {
                                                                }
                                                                if (z77Var.J) {
                                                                }
                                                                jt7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent22, 167772160);
                                                                if (bitmap2 == null) {
                                                                }
                                                                boolean z372 = z11;
                                                                if (z) {
                                                                }
                                                                jt7Var.j = -1;
                                                            }
                                                        }
                                                    } else {
                                                        intent.putExtra("storyId", Math.abs(z77Var.j1()));
                                                        i11 = i10;
                                                        i12 = i4;
                                                        str14 = str13;
                                                        z23 = z15;
                                                    }
                                                    z24 = z36;
                                                    s8dVar = b2;
                                                    iqbVar3 = iqbVar4;
                                                    fileLocation = null;
                                                    String str2422 = str3;
                                                    intent.putExtra(str2422, this.currentAccount);
                                                    PendingIntent activity22 = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                    jt7Var.e(str14);
                                                    jt7Var.F.icon = R.drawable.notification;
                                                    jt7Var.f(16, true);
                                                    jt7Var.i = this.M;
                                                    jt7Var.g = activity22;
                                                    jt7Var.q = this.i0;
                                                    jt7Var.r = true;
                                                    jt7Var.k = true;
                                                    jt7Var.F.when = z77Var.k.date * j;
                                                    jt7Var.w = -15618822;
                                                    jt7Var.u = "msg";
                                                    if (iqbVar3 == null) {
                                                    }
                                                    Intent intent222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                    intent222.putExtra("messageDate", z77Var.k.date);
                                                    intent222.putExtra(str2422, this.currentAccount);
                                                    if (z77Var.K) {
                                                    }
                                                    if (z77Var.J) {
                                                    }
                                                    jt7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent222, 167772160);
                                                    if (bitmap2 == null) {
                                                    }
                                                    boolean z3722 = z11;
                                                    if (z) {
                                                    }
                                                    jt7Var.j = -1;
                                                }
                                            }
                                            i7 = 4;
                                            if (i6 != i7) {
                                            }
                                            if (TextUtils.isEmpty(str11)) {
                                            }
                                            str11 = string;
                                            z15 = z18;
                                            z20 = true;
                                            z21 = z19;
                                            if (i != 3) {
                                            }
                                            i8 = i5;
                                            if (num != null) {
                                                i4 = num.intValue();
                                                z20 = false;
                                            }
                                            if (i2 != 0) {
                                            }
                                            i2 = i6;
                                            str13 = str12;
                                            z22 = z20;
                                            if (z13) {
                                            }
                                            if (z21) {
                                                ringerMode = s0.getRingerMode();
                                                if (ringerMode != 0) {
                                                    i10 = 2;
                                                }
                                            }
                                            if (z16) {
                                            }
                                            Intent intent5 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                            StringBuilder sb32 = new StringBuilder();
                                            sb32.append("com.tmessages.openchat");
                                            boolean z362 = z22;
                                            sb32.append(Math.random());
                                            sb32.append(ConnectionsManager.DEFAULT_DATACENTER_ID);
                                            intent5.setAction(sb32.toString());
                                            intent5.setFlags(67108864);
                                            if (z77Var.O) {
                                            }
                                            if (z77Var.J) {
                                            }
                                            z24 = z362;
                                            s8dVar = b2;
                                            iqbVar3 = iqbVar4;
                                            fileLocation = null;
                                            String str24222 = str3;
                                            intent5.putExtra(str24222, this.currentAccount);
                                            PendingIntent activity222 = PendingIntent.getActivity(a.b, 0, intent5, 1140850688);
                                            jt7Var.e(str14);
                                            jt7Var.F.icon = R.drawable.notification;
                                            jt7Var.f(16, true);
                                            jt7Var.i = this.M;
                                            jt7Var.g = activity222;
                                            jt7Var.q = this.i0;
                                            jt7Var.r = true;
                                            jt7Var.k = true;
                                            jt7Var.F.when = z77Var.k.date * j;
                                            jt7Var.w = -15618822;
                                            jt7Var.u = "msg";
                                            if (iqbVar3 == null) {
                                            }
                                            Intent intent2222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                            intent2222.putExtra("messageDate", z77Var.k.date);
                                            intent2222.putExtra(str24222, this.currentAccount);
                                            if (z77Var.K) {
                                            }
                                            if (z77Var.J) {
                                            }
                                            jt7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent2222, 167772160);
                                            if (bitmap2 == null) {
                                            }
                                            boolean z37222 = z11;
                                            if (z) {
                                            }
                                            jt7Var.j = -1;
                                        }
                                    } else {
                                        j11 = j6;
                                    }
                                    z12 = z10;
                                    String path2 = Settings.System.DEFAULT_NOTIFICATION_URI.getPath();
                                    z13 = a.x;
                                    boolean z352 = !z13;
                                    r(j8, j11, false);
                                    if (this.k0.e(j8, j11)) {
                                    }
                                    String str222 = str5;
                                    if (z77Var.I) {
                                    }
                                    z16 = z12;
                                    j14 = j13;
                                    str12 = L02;
                                    j15 = sharedPreferences2.getLong("ReactionSoundDocId", 0L);
                                    if (j15 != 0) {
                                    }
                                    int i352 = sharedPreferences2.getInt("vibrate_react", 0);
                                    int i362 = sharedPreferences2.getInt("priority_react", 1);
                                    int i372 = sharedPreferences2.getInt("ReactionsLed", -16776961);
                                    z18 = z17;
                                    i3 = z77Var.J ? 5 : 4;
                                    i4 = i372;
                                    i5 = i362;
                                    i6 = i352;
                                    i7 = 4;
                                    if (i6 != i7) {
                                    }
                                    if (TextUtils.isEmpty(str11)) {
                                    }
                                    str11 = string;
                                    z15 = z18;
                                    z20 = true;
                                    z21 = z19;
                                    if (i != 3) {
                                    }
                                    i8 = i5;
                                    if (num != null) {
                                    }
                                    if (i2 != 0) {
                                    }
                                    i2 = i6;
                                    str13 = str12;
                                    z22 = z20;
                                    if (z13) {
                                    }
                                    if (z21) {
                                    }
                                    if (z16) {
                                    }
                                    Intent intent52 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                    StringBuilder sb322 = new StringBuilder();
                                    sb322.append("com.tmessages.openchat");
                                    boolean z3622 = z22;
                                    sb322.append(Math.random());
                                    sb322.append(ConnectionsManager.DEFAULT_DATACENTER_ID);
                                    intent52.setAction(sb322.toString());
                                    intent52.setFlags(67108864);
                                    if (z77Var.O) {
                                    }
                                    if (z77Var.J) {
                                    }
                                    z24 = z3622;
                                    s8dVar = b2;
                                    iqbVar3 = iqbVar4;
                                    fileLocation = null;
                                    String str242222 = str3;
                                    intent52.putExtra(str242222, this.currentAccount);
                                    PendingIntent activity2222 = PendingIntent.getActivity(a.b, 0, intent52, 1140850688);
                                    jt7Var.e(str14);
                                    jt7Var.F.icon = R.drawable.notification;
                                    jt7Var.f(16, true);
                                    jt7Var.i = this.M;
                                    jt7Var.g = activity2222;
                                    jt7Var.q = this.i0;
                                    jt7Var.r = true;
                                    jt7Var.k = true;
                                    jt7Var.F.when = z77Var.k.date * j;
                                    jt7Var.w = -15618822;
                                    jt7Var.u = "msg";
                                    if (iqbVar3 == null) {
                                    }
                                    Intent intent22222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                    intent22222.putExtra("messageDate", z77Var.k.date);
                                    intent22222.putExtra(str242222, this.currentAccount);
                                    if (z77Var.K) {
                                    }
                                    if (z77Var.J) {
                                    }
                                    jt7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent22222, 167772160);
                                    if (bitmap2 == null) {
                                    }
                                    boolean z372222 = z11;
                                    if (z) {
                                    }
                                    jt7Var.j = -1;
                                }
                            }
                            z10 = true;
                            if (z10) {
                            }
                            z11 = z9;
                            str8 = str7;
                            sharedPreferences2 = sharedPreferences;
                            if (z10) {
                            }
                            z12 = z10;
                            String path22 = Settings.System.DEFAULT_NOTIFICATION_URI.getPath();
                            z13 = a.x;
                            boolean z3522 = !z13;
                            r(j8, j11, false);
                            if (this.k0.e(j8, j11)) {
                            }
                            String str2222 = str5;
                            if (z77Var.I) {
                            }
                            z16 = z12;
                            j14 = j13;
                            str12 = L02;
                            j15 = sharedPreferences2.getLong("ReactionSoundDocId", 0L);
                            if (j15 != 0) {
                            }
                            int i3522 = sharedPreferences2.getInt("vibrate_react", 0);
                            int i3622 = sharedPreferences2.getInt("priority_react", 1);
                            int i3722 = sharedPreferences2.getInt("ReactionsLed", -16776961);
                            z18 = z17;
                            i3 = z77Var.J ? 5 : 4;
                            i4 = i3722;
                            i5 = i3622;
                            i6 = i3522;
                            i7 = 4;
                            if (i6 != i7) {
                            }
                            if (TextUtils.isEmpty(str11)) {
                            }
                            str11 = string;
                            z15 = z18;
                            z20 = true;
                            z21 = z19;
                            if (i != 3) {
                            }
                            i8 = i5;
                            if (num != null) {
                            }
                            if (i2 != 0) {
                            }
                            i2 = i6;
                            str13 = str12;
                            z22 = z20;
                            if (z13) {
                            }
                            if (z21) {
                            }
                            if (z16) {
                            }
                            Intent intent522 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                            StringBuilder sb3222 = new StringBuilder();
                            sb3222.append("com.tmessages.openchat");
                            boolean z36222 = z22;
                            sb3222.append(Math.random());
                            sb3222.append(ConnectionsManager.DEFAULT_DATACENTER_ID);
                            intent522.setAction(sb3222.toString());
                            intent522.setFlags(67108864);
                            if (z77Var.O) {
                            }
                            if (z77Var.J) {
                            }
                            z24 = z36222;
                            s8dVar = b2;
                            iqbVar3 = iqbVar4;
                            fileLocation = null;
                            String str2422222 = str3;
                            intent522.putExtra(str2422222, this.currentAccount);
                            PendingIntent activity22222 = PendingIntent.getActivity(a.b, 0, intent522, 1140850688);
                            jt7Var.e(str14);
                            jt7Var.F.icon = R.drawable.notification;
                            jt7Var.f(16, true);
                            jt7Var.i = this.M;
                            jt7Var.g = activity22222;
                            jt7Var.q = this.i0;
                            jt7Var.r = true;
                            jt7Var.k = true;
                            jt7Var.F.when = z77Var.k.date * j;
                            jt7Var.w = -15618822;
                            jt7Var.u = "msg";
                            if (iqbVar3 == null) {
                            }
                            Intent intent222222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                            intent222222.putExtra("messageDate", z77Var.k.date);
                            intent222222.putExtra(str2422222, this.currentAccount);
                            if (z77Var.K) {
                            }
                            if (z77Var.J) {
                            }
                            jt7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent222222, 167772160);
                            if (bitmap2 == null) {
                            }
                            boolean z3722222 = z11;
                            if (z) {
                            }
                            jt7Var.j = -1;
                        }
                    } else {
                        str4 = L0;
                    }
                    L02 = str4;
                    if (z4) {
                    }
                    jt7 jt7Var2 = new jt7(a.b);
                    iqb iqbVar42 = iqbVar2;
                    if (this.a.size() > 1) {
                    }
                    sharedPreferences = d;
                    j10 = j22;
                    String str192 = str;
                    boolean[] zArr22 = new boolean[1];
                    t = t(z77Var, zArr22);
                    if (z77Var.k.silent) {
                    }
                    if (t == null) {
                    }
                }
            }
            L0 = z32 ? j20 != j2 ? rf6.L0(2131747553) : rf6.L0(2131747550) : rf6.L0(R.string.AppName);
            z5 = false;
            if (z77Var.I) {
            }
            str4 = L0;
            if (!d.getBoolean("EnableReactionsPreview", true)) {
            }
            L02 = str4;
            if (z4) {
            }
            jt7 jt7Var22 = new jt7(a.b);
            iqb iqbVar422 = iqbVar2;
            if (this.a.size() > 1) {
            }
            sharedPreferences = d;
            j10 = j22;
            String str1922 = str;
            boolean[] zArr222 = new boolean[1];
            t = t(z77Var, zArr222);
            if (z77Var.k.silent) {
            }
            if (t == null) {
            }
        } catch (Exception e2) {
            qe4.f(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0198 A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02a6 A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0102 A[Catch: Exception -> 0x02ae, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01dd A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f1 A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021e A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0231 A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x025d A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x029c A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0224 A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String d(jt7 jt7Var, String str, HashMap hashMap, String str2, long j, long j2, boolean z, String str3, s8d s8dVar, iqb iqbVar, kc8 kc8Var, String str4) {
        String str5;
        Bitmap bitmap;
        Integer num;
        boolean z2;
        IconCompat d;
        if (e0()) {
            return null;
        }
        if (gd2.T(iqbVar) && !iqbVar.megagroup) {
            return null;
        }
        try {
            String str6 = "ndid_" + j;
            if (z) {
                str6 = str6.concat("_story");
            } else if (j2 != 0 && gd2.c0(iqbVar)) {
                str6 = str6 + "_" + j2;
            }
            if (str2 != null) {
                str6 = str2;
            }
            Intent intent = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
            intent.setAction("com.tmessages.openchat" + j);
            if (j > 0) {
                intent.putExtra("userId", j);
                str5 = "userId";
            } else {
                str5 = "userId";
                intent.putExtra("chatId", -j);
            }
            String k = iqbVar != null ? str3 : iif.k(s8dVar, true);
            Context context = a.b;
            wma wmaVar = new wma();
            wmaVar.a = context;
            wmaVar.b = str6;
            wmaVar.e = k;
            wmaVar.f = str3;
            new Intent("android.intent.action.VIEW");
            wmaVar.c = new Intent[]{intent};
            wmaVar.l = true;
            wmaVar.k = new zh6(str6);
            if (kc8Var != null) {
                wmaVar.i = new kc8[]{kc8Var};
                IconCompat iconCompat = kc8Var.b;
                wmaVar.h = iconCompat;
                if (iconCompat != null) {
                    bitmap = iconCompat.f();
                    int hash = Objects.hash(k, str3, bitmap == null ? str4 : null);
                    PersistableBundle persistableBundle = new PersistableBundle();
                    persistableBundle.putInt("contentHash", hash);
                    wmaVar.n = persistableBundle;
                    if (!TextUtils.isEmpty(wmaVar.e)) {
                        throw new IllegalArgumentException("Shortcut must have a non-empty label");
                    }
                    Intent[] intentArr = wmaVar.c;
                    Bitmap bitmap2 = bitmap;
                    if (intentArr == null || intentArr.length == 0) {
                        throw new IllegalArgumentException("Shortcut must have an intent");
                    }
                    Integer num2 = (Integer) hashMap.get(str6);
                    if (num2 != null) {
                        num = num2;
                        if (num.intValue() == hash || (str4 != null && num.intValue() == Objects.hash(k, str3, str4))) {
                            z2 = true;
                            if (z2 && str2 != null && num != null) {
                                int hash2 = Objects.hash(k, str3);
                                if (num.intValue() != hash2) {
                                    persistableBundle.putInt("contentHash", hash2);
                                    Context context2 = a.b;
                                    Context context3 = a.b;
                                    wma wmaVar2 = new wma();
                                    wmaVar2.a = context3;
                                    wmaVar2.b = str6;
                                    wmaVar2.e = k;
                                    wmaVar2.f = str3;
                                    wmaVar2.c = new Intent[]{intent};
                                    wmaVar2.l = true;
                                    wmaVar2.n = persistableBundle;
                                    if (TextUtils.isEmpty(k)) {
                                        throw new IllegalArgumentException("Shortcut must have a non-empty label");
                                    }
                                    Intent[] intentArr2 = wmaVar2.c;
                                    if (intentArr2 == null || intentArr2.length == 0) {
                                        throw new IllegalArgumentException("Shortcut must have an intent");
                                    }
                                    bna.A(context2, Collections.singletonList(wmaVar2));
                                }
                            } else if (!z2) {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    if (!p0.a()) {
                                        return null;
                                    }
                                    NotificationChannel notificationChannel = q0.getNotificationChannel(str, str6);
                                    if (notificationChannel != null) {
                                        if (notificationChannel.getImportance() == 0) {
                                            return null;
                                        }
                                        NotificationChannelGroup notificationChannelGroup = notificationChannel.getGroup() == null ? null : q0.getNotificationChannelGroup(notificationChannel.getGroup());
                                        if (notificationChannelGroup != null && notificationChannelGroup.isBlocked()) {
                                            return null;
                                        }
                                    }
                                }
                                bna.n(a.b, wmaVar);
                            }
                            String str7 = wmaVar.b;
                            jt7Var.z = str7;
                            if (jt7Var.A == null) {
                                zh6 zh6Var = wmaVar.k;
                                if (zh6Var != null) {
                                    jt7Var.A = zh6Var;
                                } else if (str7 != null) {
                                    jt7Var.A = new zh6(str7);
                                }
                            }
                            if (jt7Var.e == null) {
                                jt7Var.e(wmaVar.e);
                            }
                            Intent intent2 = new Intent(a.b, (Class<?>) BubbleActivity.class);
                            intent2.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                            if (nth.D(j)) {
                                intent2.putExtra("chatId", -j);
                            } else {
                                intent2.putExtra(str5, j);
                            }
                            intent2.putExtra("currentAccount", this.currentAccount);
                            if (bitmap2 == null) {
                                d = new IconCompat(5);
                                d.b = bitmap2;
                            } else if (s8dVar != null) {
                                d = IconCompat.d(a.b, s8dVar.bot ? R.drawable.book_bot : R.drawable.book_user);
                            } else {
                                d = IconCompat.d(a.b, R.drawable.book_group);
                            }
                            if (!z) {
                                jt7Var.E = null;
                                return str6;
                            }
                            PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent2, 167772160);
                            if (activity == null) {
                                throw new NullPointerException("Bubble requires non-null pending intent");
                            }
                            int i = (this.J > j ? 1 : (this.J == j ? 0 : -1)) == 0 ? 2 : 0;
                            int max = Math.max(pm.M(640.0f), 0);
                            ht7 ht7Var = new ht7();
                            ht7Var.a = activity;
                            ht7Var.b = d;
                            ht7Var.c = max;
                            ht7Var.d = i & (-2);
                            jt7Var.E = ht7Var;
                            return str6;
                        }
                    } else {
                        num = num2;
                    }
                    z2 = false;
                    if (z2) {
                    }
                    if (!z2) {
                    }
                    String str72 = wmaVar.b;
                    jt7Var.z = str72;
                    if (jt7Var.A == null) {
                    }
                    if (jt7Var.e == null) {
                    }
                    Intent intent22 = new Intent(a.b, (Class<?>) BubbleActivity.class);
                    intent22.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                    if (nth.D(j)) {
                    }
                    intent22.putExtra("currentAccount", this.currentAccount);
                    if (bitmap2 == null) {
                    }
                    if (!z) {
                    }
                }
            }
            bitmap = null;
            int hash3 = Objects.hash(k, str3, bitmap == null ? str4 : null);
            PersistableBundle persistableBundle2 = new PersistableBundle();
            persistableBundle2.putInt("contentHash", hash3);
            wmaVar.n = persistableBundle2;
            if (!TextUtils.isEmpty(wmaVar.e)) {
            }
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public final void d0(long j, String str) {
        o0.b(new ag6((Object) this, (Object) str, j, (byte) 24));
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.a2) {
            o0.b(new dr7(this, (String) objArr[0], (byte) 8));
        }
    }

    public final void f(long j, long j2) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new ku7(this, j, j2, (byte) 1));
    }

    public final void f0(int i) {
        SharedPreferences d = getAccountInstance().d();
        byte b = 2;
        byte b2 = 0;
        byte b3 = 1;
        if (i == 4 || i == 5) {
            oyd oydVar = new oyd();
            oydVar.settings = new yqc();
            boolean z = d.getBoolean("EnableReactionsMessages", true);
            tqc tqcVar = tqc.a;
            tqc tqcVar2 = tqc.b;
            if (z) {
                oydVar.settings.flags |= 1;
                boolean z2 = d.getBoolean("EnableReactionsMessagesContacts", false);
                yqc yqcVar = oydVar.settings;
                if (z2) {
                    yqcVar.messages_notify_from = tqcVar2;
                } else {
                    yqcVar.messages_notify_from = tqcVar;
                }
            }
            if (d.getBoolean("EnableReactionsStories", true)) {
                oydVar.settings.flags |= 2;
                boolean z3 = d.getBoolean("EnableReactionsStoriesContacts", false);
                yqc yqcVar2 = oydVar.settings;
                if (z3) {
                    yqcVar2.stories_notify_from = tqcVar2;
                } else {
                    yqcVar2.stories_notify_from = tqcVar;
                }
            }
            oydVar.settings.show_previews = d.getBoolean("EnableReactionsPreview", true);
            oydVar.settings.sound = n(d, "ReactionSound", "ReactionSoundDocId", "ReactionSoundPath");
            getConnectionsManager().sendRequest(oydVar, new mf1(b));
            return;
        }
        ezd ezdVar = new ezd();
        i4c i4cVar = new i4c();
        ezdVar.settings = i4cVar;
        i4cVar.flags = 5;
        if (i == 0) {
            ezdVar.peer = new v3c(b3);
            ezdVar.settings.mute_until = d.getInt("EnableGroup2", 0);
            ezdVar.settings.show_previews = d.getBoolean("EnablePreviewGroup", true);
            i4c i4cVar2 = ezdVar.settings;
            i4cVar2.flags |= 8;
            i4cVar2.sound = n(d, "GroupSound", "GroupSoundDocId", "GroupSoundPath");
        } else if (i == 1 || i == 3) {
            ezdVar.peer = new v3c(b);
            ezdVar.settings.mute_until = d.getInt("EnableAll2", 0);
            ezdVar.settings.show_previews = d.getBoolean("EnablePreviewAll", true);
            i4c i4cVar3 = ezdVar.settings;
            i4cVar3.flags |= 128;
            i4cVar3.stories_hide_sender = d.getBoolean("EnableHideStoriesSenders", false);
            if (d.contains("EnableAllStories")) {
                i4c i4cVar4 = ezdVar.settings;
                i4cVar4.flags |= 64;
                i4cVar4.stories_muted = !d.getBoolean("EnableAllStories", true);
            }
            i4c i4cVar5 = ezdVar.settings;
            i4cVar5.flags |= 8;
            i4cVar5.sound = n(d, "GlobalSound", "GlobalSoundDocId", "GlobalSoundPath");
            i4c i4cVar6 = ezdVar.settings;
            i4cVar6.flags |= 256;
            i4cVar6.stories_sound = n(d, "StoriesSound", "StoriesSoundDocId", "StoriesSoundPath");
        } else {
            ezdVar.peer = new v3c(b2);
            ezdVar.settings.mute_until = d.getInt("EnableChannel2", 0);
            ezdVar.settings.show_previews = d.getBoolean("EnablePreviewChannel", true);
            i4c i4cVar7 = ezdVar.settings;
            i4cVar7.flags |= 8;
            i4cVar7.sound = n(d, "ChannelSound", "ChannelSoundDocId", "ChannelSoundPath");
        }
        getConnectionsManager().sendRequest(ezdVar, new mf1(b));
    }

    public final void g(int i) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new pu7(this, i, (byte) 8));
    }

    public final void g0(long j, long j2, boolean z) {
        vu7 vu7Var;
        if (z) {
            getNotificationCenter().k(ws7.h0, new Object[0]);
        }
        if (nth.B(j)) {
            return;
        }
        SharedPreferences d = getAccountInstance().d();
        ezd ezdVar = new ezd();
        ezdVar.settings = new i4c();
        String r = r(j, j2, false);
        i4c i4cVar = ezdVar.settings;
        i4cVar.flags |= 1;
        i4cVar.show_previews = d.getBoolean("content_preview_" + r, true);
        i4c i4cVar2 = ezdVar.settings;
        byte b = 2;
        i4cVar2.flags |= 2;
        i4cVar2.silent = d.getBoolean("silent_" + r, false);
        if (d.contains("stories_" + r)) {
            i4c i4cVar3 = ezdVar.settings;
            i4cVar3.flags |= 64;
            i4cVar3.stories_muted = !d.getBoolean("stories_" + r, true);
        }
        int i = d.getInt("notify2_" + r(j, j2, false), -1);
        if (i != -1) {
            i4c i4cVar4 = ezdVar.settings;
            i4cVar4.flags |= 4;
            if (i == 3) {
                i4cVar4.mute_until = d.getInt("notifyuntil_" + r(j, j2, false), 0);
            } else {
                i4cVar4.mute_until = i != 2 ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
        }
        long j3 = d.getLong("sound_document_id_" + r(j, j2, false), 0L);
        String string = d.getString("sound_path_" + r(j, j2, false), null);
        i4c i4cVar5 = ezdVar.settings;
        i4cVar5.flags = i4cVar5.flags | 8;
        if (j3 != 0) {
            jjc jjcVar = new jjc();
            jjcVar.id = j3;
            ezdVar.settings.sound = jjcVar;
        } else if (string == null) {
            i4cVar5.sound = new gjc();
        } else if (string.equalsIgnoreCase("NoSound")) {
            ezdVar.settings.sound = new ijc();
        } else {
            hjc hjcVar = new hjc();
            hjcVar.title = d.getString("sound_" + r(j, j2, false), null);
            hjcVar.data = string;
            ezdVar.settings.sound = hjcVar;
        }
        if (j2 == 0 || j == getUserConfig().e()) {
            vu7Var = this;
            int i2 = vu7Var.currentAccount;
            if (j >= 0 || !gd2.Y(gg7.w1(i2).O0(Long.valueOf(-j)))) {
                y3c y3cVar = new y3c();
                y3cVar.peer = vu7Var.getMessagesController().n1(j);
                ezdVar.peer = y3cVar;
            } else {
                w3c w3cVar = new w3c();
                w3cVar.community = vu7Var.getMessagesController().j1(-j);
                ezdVar.peer = w3cVar;
            }
        } else {
            x3c x3cVar = new x3c();
            x3cVar.peer = getMessagesController().n1(j);
            x3cVar.top_msg_id = (int) j2;
            ezdVar.peer = x3cVar;
            vu7Var = this;
        }
        vu7Var.getConnectionsManager().sendRequest(ezdVar, new mf1(b));
    }

    public final void h(int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SharedPreferences d = getAccountInstance().d();
                SharedPreferences.Editor edit = d.edit();
                String str = i == 2 ? "channels" : i == 0 ? "groups" : i == 3 ? "stories" : (i == 4 || i == 5) ? "reactions" : "private";
                String string = d.getString(str, null);
                if (string != null) {
                    edit.remove(str).remove(str.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    if (n21.a) {
                        qe4.b("delete channel global internal ".concat(string));
                    }
                }
                String str2 = i == 2 ? "channels_ia" : i == 0 ? "groups_ia" : i == 3 ? "stories_ia" : (i == 4 || i == 5) ? "reactions_ia" : "private_ia";
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                    if (n21.a) {
                        qe4.b("delete channel global internal ".concat(string2));
                    }
                }
                edit.remove(i == 2 ? "overwrite_channel" : i == 0 ? "overwrite_group" : i == 3 ? "overwrite_stories" : (i == 4 || i == 5) ? "overwrite_reactions" : "overwrite_private");
                edit.commit();
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
        }
    }

    public final void h0() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            Iterator it = ((uu7) arrayList.get(i)).c.values().iterator();
            while (it.hasNext()) {
                j = Math.min(j, ((Long) ((Pair) it.next()).second).longValue());
            }
            i++;
        }
        tq3 tq3Var = o0;
        ju7 ju7Var = this.m0;
        tq3Var.a(ju7Var);
        long currentTimeMillis = j - System.currentTimeMillis();
        if (j != Long.MAX_VALUE) {
            tq3Var.c(ju7Var, Math.max(0L, currentTimeMillis));
        }
    }

    public final void i(long j, long j2) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SharedPreferences d = getAccountInstance().d();
                SharedPreferences.Editor edit = d.edit();
                String str = "org.telegram.key" + j;
                if (j2 != 0) {
                    str = str + ".topic" + j2;
                }
                String string = d.getString(str, null);
                if (string != null) {
                    edit.remove(str).remove(str.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    if (n21.a) {
                        qe4.b("delete channel internal ".concat(string));
                    }
                }
                String str2 = "org.telegram.keyia" + j;
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                    if (n21.a) {
                        qe4.b("delete channel internal ".concat(string2));
                    }
                }
                edit.commit();
            } catch (Exception e3) {
                qe4.g(e3, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0a59  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0a6e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0952 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0961 A[LOOP:3: B:138:0x095e->B:140:0x0961, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0972  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0980 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0991 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x09aa  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x04b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0925 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i0(long j, long j2, String str, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        String str2;
        String str3;
        boolean z4;
        String str4;
        int i4;
        int i5;
        SharedPreferences.Editor remove;
        StringBuilder sb;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        int i6;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        boolean z5;
        String a;
        String a0;
        String str19;
        String string;
        String str20;
        String str21;
        StringBuilder sb2;
        String str22;
        SharedPreferences sharedPreferences;
        String str23;
        String str24;
        boolean z6;
        boolean z7;
        long j3;
        long j4;
        long[] jArr2;
        int i7;
        String str25;
        String str26;
        String str27;
        String str28;
        boolean z8;
        StringBuilder sb3;
        int i8;
        String str29;
        String str30;
        Uri uri2;
        String str31;
        String str32;
        boolean z9;
        Uri uri3;
        long[] jArr3;
        boolean z10;
        String str33;
        String str34;
        String str35;
        boolean z11;
        boolean z12;
        int i9;
        String str36;
        boolean z13;
        long[] jArr4;
        SharedPreferences.Editor editor;
        boolean z14;
        boolean z15;
        SharedPreferences.Editor editor2;
        long j5;
        int i10;
        SharedPreferences.Editor editor3;
        boolean z16;
        boolean z17;
        String sb4;
        String str37;
        SharedPreferences d = getAccountInstance().d();
        Boolean bool = this.T;
        if (bool == null) {
            bool = Boolean.valueOf(d.getBoolean("groupsCreated5", false));
            this.T = bool;
        }
        String str38 = "vibrate_";
        String str39 = "vibrate_react";
        if (bool.booleanValue()) {
            str2 = "vibrate_react";
            str3 = "vibrate_";
        } else {
            try {
                String str40 = this.currentAccount + "channel";
                List<NotificationChannel> notificationChannels = q0.getNotificationChannels();
                int size = notificationChannels.size();
                int i11 = 0;
                SharedPreferences.Editor editor4 = null;
                while (i11 < size) {
                    NotificationChannel f = xi7.f(notificationChannels.get(i11));
                    List<NotificationChannel> list = notificationChannels;
                    String id = f.getId();
                    if (id.startsWith(str40)) {
                        str4 = str40;
                        int importance = f.getImportance();
                        i4 = size;
                        if (importance != 4 && importance != 5 && !id.contains("_ia_")) {
                            if (id.contains("_channels_")) {
                                SharedPreferences.Editor edit = editor4 == null ? getAccountInstance().d().edit() : editor4;
                                editor4 = edit;
                                edit.remove("priority_channel").remove("vibrate_channel").remove("ChannelSoundPath").remove("ChannelSound");
                            } else if (id.contains("_reactions_")) {
                                SharedPreferences.Editor edit2 = editor4 == null ? getAccountInstance().d().edit() : editor4;
                                editor4 = edit2;
                                edit2.remove("priority_react").remove(str39).remove("ReactionSoundPath").remove("ReactionSound");
                            } else if (id.contains("_groups_")) {
                                SharedPreferences.Editor edit3 = editor4 == null ? getAccountInstance().d().edit() : editor4;
                                editor4 = edit3;
                                edit3.remove("priority_group").remove("vibrate_group").remove("GroupSoundPath").remove("GroupSound");
                            } else if (id.contains("_private_")) {
                                SharedPreferences.Editor edit4 = editor4 == null ? getAccountInstance().d().edit() : editor4;
                                edit4.remove("priority_messages");
                                editor4 = edit4;
                                edit4.remove("priority_group").remove("vibrate_messages").remove("GlobalSoundPath").remove("GlobalSound");
                            } else {
                                i5 = i11;
                                long longValue = Utilities.B(id.substring(9, id.indexOf(95, 9))).longValue();
                                if (longValue != 0) {
                                    SharedPreferences.Editor edit5 = editor4 == null ? getAccountInstance().d().edit() : editor4;
                                    str2 = str39;
                                    try {
                                        editor4 = edit5;
                                        remove = edit5.remove("priority_" + longValue).remove(str38 + longValue);
                                        sb = new StringBuilder();
                                        str3 = str38;
                                    } catch (Exception e) {
                                        e = e;
                                        str3 = str38;
                                        z4 = true;
                                        qe4.g(e, true);
                                        d.edit().putBoolean("groupsCreated5", z4).commit();
                                        this.T = Boolean.TRUE;
                                        String str41 = "stories";
                                        if (this.U) {
                                        }
                                        SharedPreferences d2 = getAccountInstance().d();
                                        if (z3) {
                                        }
                                        if (z) {
                                        }
                                        if (z2) {
                                        }
                                        a = Utilities.a(uri == null ? "NoSound2" : uri.toString());
                                        if (a != null) {
                                            a = a.substring(0, 5);
                                        }
                                        if (z3) {
                                        }
                                        String o = zo6.o(str41, "_", a);
                                        string = d2.getString(o, null);
                                        String string2 = d2.getString(o.concat("_s"), null);
                                        StringBuilder sb5 = new StringBuilder();
                                        if (string != null) {
                                        }
                                        str25 = str16;
                                        str26 = str20;
                                        z5 = z7;
                                        str27 = str21;
                                        str28 = null;
                                        z8 = false;
                                        if (!z8) {
                                        }
                                        if (!z5) {
                                        }
                                        while (r3 < jArr2.length) {
                                        }
                                        sb3 = sb2;
                                        sb3.append(i7);
                                        if (uri != null) {
                                        }
                                        i8 = i2;
                                        sb3.append(i8);
                                        if (!z) {
                                        }
                                        str28 = Utilities.a(sb3.toString());
                                        if (!z3) {
                                        }
                                        str29 = str28;
                                        str30 = str26;
                                        if (str30 == null) {
                                        }
                                        return str30;
                                    }
                                    try {
                                        sb.append("sound_path_");
                                        sb.append(longValue);
                                        remove.remove(sb.toString()).remove("sound_" + longValue);
                                        q0.deleteNotificationChannel(id);
                                    } catch (Exception e2) {
                                        e = e2;
                                        z4 = true;
                                        qe4.g(e, true);
                                        d.edit().putBoolean("groupsCreated5", z4).commit();
                                        this.T = Boolean.TRUE;
                                        String str412 = "stories";
                                        if (this.U) {
                                        }
                                        SharedPreferences d22 = getAccountInstance().d();
                                        if (z3) {
                                        }
                                        if (z) {
                                        }
                                        if (z2) {
                                        }
                                        a = Utilities.a(uri == null ? "NoSound2" : uri.toString());
                                        if (a != null) {
                                        }
                                        if (z3) {
                                        }
                                        String o2 = zo6.o(str412, "_", a);
                                        string = d22.getString(o2, null);
                                        String string22 = d22.getString(o2.concat("_s"), null);
                                        StringBuilder sb52 = new StringBuilder();
                                        if (string != null) {
                                        }
                                        str25 = str16;
                                        str26 = str20;
                                        z5 = z7;
                                        str27 = str21;
                                        str28 = null;
                                        z8 = false;
                                        if (!z8) {
                                        }
                                        if (!z5) {
                                        }
                                        while (r3 < jArr2.length) {
                                        }
                                        sb3 = sb2;
                                        sb3.append(i7);
                                        if (uri != null) {
                                        }
                                        i8 = i2;
                                        sb3.append(i8);
                                        if (!z) {
                                        }
                                        str28 = Utilities.a(sb3.toString());
                                        if (!z3) {
                                        }
                                        str29 = str28;
                                        str30 = str26;
                                        if (str30 == null) {
                                        }
                                        return str30;
                                    }
                                } else {
                                    str2 = str39;
                                    str3 = str38;
                                    q0.deleteNotificationChannel(id);
                                }
                            }
                        }
                        str2 = str39;
                        i5 = i11;
                        str3 = str38;
                        q0.deleteNotificationChannel(id);
                    } else {
                        str4 = str40;
                        str2 = str39;
                        i4 = size;
                        i5 = i11;
                        str3 = str38;
                    }
                    i11 = i5 + 1;
                    size = i4;
                    notificationChannels = list;
                    str40 = str4;
                    str39 = str2;
                    str38 = str3;
                }
                str2 = str39;
                str3 = str38;
                if (editor4 != null) {
                    editor4.commit();
                }
                z4 = true;
            } catch (Exception e3) {
                e = e3;
                str2 = str39;
            }
            d.edit().putBoolean("groupsCreated5", z4).commit();
            this.T = Boolean.TRUE;
        }
        String str4122 = "stories";
        if (this.U) {
            str5 = "priority_group";
            str6 = "reactions";
            str7 = "priority_";
            str8 = "priority_channel";
            str9 = "vibrate_channel";
            str10 = "priority_react";
            str11 = "vibrate_messages";
            str12 = "priority_messages";
            str13 = "vibrate_group";
        } else {
            List<NotificationChannelGroup> notificationChannelGroups = q0.getNotificationChannelGroups();
            str11 = "vibrate_messages";
            StringBuilder sb6 = new StringBuilder("channels");
            str13 = "vibrate_group";
            sb6.append(this.currentAccount);
            String sb7 = sb6.toString();
            String str42 = "groups" + this.currentAccount;
            String str43 = "private" + this.currentAccount;
            String str44 = "stories" + this.currentAccount;
            String str45 = "reactions" + this.currentAccount;
            String str46 = "other" + this.currentAccount;
            int size2 = notificationChannelGroups.size();
            str5 = "priority_group";
            String str47 = str43;
            str10 = "priority_react";
            String str48 = str44;
            str12 = "priority_messages";
            String str49 = str45;
            str7 = "priority_";
            String str50 = str42;
            str9 = "vibrate_channel";
            String str51 = sb7;
            str8 = "priority_channel";
            String str52 = str46;
            int i12 = 0;
            while (i12 < size2) {
                List<NotificationChannelGroup> list2 = notificationChannelGroups;
                String id2 = notificationChannelGroups.get(i12).getId();
                if (str51 != null && str51.equals(id2)) {
                    str51 = null;
                } else if (str50 != null && str50.equals(id2)) {
                    str50 = null;
                } else if (str48 != null && str48.equals(id2)) {
                    str48 = null;
                } else if (str49 != null && str49.equals(id2)) {
                    str49 = null;
                } else if (str47 != null && str47.equals(id2)) {
                    str47 = null;
                } else if (str52 != null && str52.equals(id2)) {
                    str52 = null;
                }
                if (str51 == null && str48 == null && str49 == null && str50 == null && str47 == null && str52 == null) {
                    break;
                }
                i12++;
                notificationChannelGroups = list2;
            }
            if (str51 == null && str50 == null && str49 == null && str48 == null && str47 == null && str52 == null) {
                str6 = "reactions";
            } else {
                s8d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
                if (b2 == null) {
                    getUserConfig().f();
                    sb4 = "";
                    str6 = "reactions";
                } else {
                    StringBuilder sb8 = new StringBuilder(" (");
                    str6 = "reactions";
                    sb8.append(uv2.m(0, b2.first_name, b2.last_name));
                    sb8.append(")");
                    sb4 = sb8.toString();
                }
                ArrayList arrayList = new ArrayList();
                if (str51 != null) {
                    ol.f();
                    arrayList.add(new NotificationChannelGroup(str51, rf6.M0(2131747453, null).concat(sb4)));
                }
                if (str50 != null) {
                    ol.f();
                    str37 = null;
                    arrayList.add(new NotificationChannelGroup(str50, rf6.M0(2131747439, null).concat(sb4)));
                } else {
                    str37 = null;
                }
                if (str48 != null) {
                    ol.f();
                    arrayList.add(new NotificationChannelGroup(str48, rf6.M0(2131747397, str37).concat(sb4)));
                }
                if (str49 != null) {
                    ol.f();
                    arrayList.add(new NotificationChannelGroup(str49, rf6.M0(2131747409, str37).concat(sb4)));
                }
                if (str47 != null) {
                    ol.f();
                    arrayList.add(new NotificationChannelGroup(str47, rf6.M0(2131747410, str37).concat(sb4)));
                }
                if (str52 != null) {
                    ol.f();
                    arrayList.add(new NotificationChannelGroup(str52, rf6.M0(2131747423, str37).concat(sb4)));
                }
                q0.createNotificationChannelGroups(arrayList);
            }
            this.U = true;
        }
        SharedPreferences d222 = getAccountInstance().d();
        if (z3) {
            i6 = i3;
            str16 = "other" + this.currentAccount;
            str14 = str6;
            str15 = null;
        } else {
            i6 = i3;
            if (i6 == 2) {
                str17 = "channels" + this.currentAccount;
                str18 = "overwrite_channel";
            } else if (i6 == 0) {
                str17 = "groups" + this.currentAccount;
                str18 = "overwrite_group";
            } else if (i6 == 3) {
                str17 = "stories" + this.currentAccount;
                str18 = "overwrite_stories";
            } else if (i6 == 4 || i6 == 5) {
                str14 = str6;
                str15 = "overwrite_reactions";
                str16 = str14 + this.currentAccount;
            } else {
                str17 = "private" + this.currentAccount;
                str18 = "overwrite_private";
            }
            str16 = str17;
            str15 = str18;
            str14 = str6;
        }
        boolean z18 = z && nth.B(j);
        z5 = z2 && str15 != null && d222.getBoolean(str15, false);
        a = Utilities.a(uri == null ? "NoSound2" : uri.toString());
        if (a != null && a.length() > 5) {
            a = a.substring(0, 5);
        }
        if (z3) {
            str4122 = "silent";
            str19 = rf6.M0(2131747404, null);
        } else {
            if (z) {
                a0 = rf6.M0(z2 ? 2131747437 : 2131747448, null);
                if (i6 == 2) {
                    str19 = a0;
                    str4122 = z2 ? "channels_ia" : "channels";
                } else if (i6 == 0) {
                    str19 = a0;
                    str4122 = z2 ? "groups_ia" : "groups";
                } else if (i6 == 3) {
                    if (z2) {
                        str4122 = "stories_ia";
                    }
                } else if (i6 == 4 || i6 == 5) {
                    if (z2) {
                        str14 = "reactions_ia";
                    }
                    str19 = a0;
                    str4122 = str14;
                } else {
                    str19 = a0;
                    str4122 = z2 ? "private_ia" : "private";
                }
            } else {
                a0 = z2 ? rf6.a0(null, null, 2131747451, str) : str;
                str4122 = (z2 ? "org.telegram.keyia" : "org.telegram.key") + j + "_" + j2;
            }
            str19 = a0;
        }
        String o22 = zo6.o(str4122, "_", a);
        string = d222.getString(o22, null);
        String string222 = d222.getString(o22.concat("_s"), null);
        StringBuilder sb522 = new StringBuilder();
        if (string != null) {
            NotificationChannel notificationChannel = q0.getNotificationChannel(string);
            if (n21.a) {
                str32 = "_";
                sharedPreferences = d222;
                qe4.b("current channel for " + string + " = " + notificationChannel);
            } else {
                str32 = "_";
                sharedPreferences = d222;
            }
            if (notificationChannel == null) {
                jArr2 = jArr;
                i7 = i;
                sb2 = sb522;
                str23 = str19;
                z6 = z18;
                j3 = 0;
                str22 = str32;
                j4 = j;
                str24 = "secret";
                str25 = str16;
                str27 = null;
                str26 = null;
                str28 = null;
                z8 = false;
                if (!z8) {
                }
                if (!z5) {
                }
                while (r3 < jArr2.length) {
                }
                sb3 = sb2;
                sb3.append(i7);
                if (uri != null) {
                }
                i8 = i2;
                sb3.append(i8);
                if (!z) {
                    sb3.append(str24);
                }
                str28 = Utilities.a(sb3.toString());
                if (!z3) {
                    q0.deleteNotificationChannel(str26);
                    if (n21.a) {
                    }
                    str29 = str28;
                    str30 = null;
                    if (str30 == null) {
                    }
                    return str30;
                }
                str29 = str28;
                str30 = str26;
                if (str30 == null) {
                }
                return str30;
            }
            if (!z3 && !z5) {
                int importance2 = notificationChannel.getImportance();
                Uri sound = notificationChannel.getSound();
                long[] vibrationPattern = notificationChannel.getVibrationPattern();
                boolean shouldVibrate = notificationChannel.shouldVibrate();
                if (shouldVibrate || vibrationPattern != null) {
                    z9 = shouldVibrate;
                    uri3 = sound;
                    jArr3 = vibrationPattern;
                } else {
                    z9 = shouldVibrate;
                    uri3 = sound;
                    jArr3 = new long[]{0, 0};
                }
                int lightColor = notificationChannel.getLightColor();
                str23 = str19;
                z6 = z18;
                if (jArr3 != null) {
                    int i13 = 0;
                    while (true) {
                        z10 = z5;
                        if (i13 >= jArr3.length) {
                            break;
                        }
                        sb522.append(jArr3[i13]);
                        i13++;
                        z5 = z10;
                    }
                } else {
                    z10 = z5;
                }
                sb522.append(lightColor);
                if (uri3 != null) {
                    sb522.append(uri3.toString());
                }
                sb522.append(importance2);
                if (!z && z6) {
                    sb522.append("secret");
                }
                if (n21.a) {
                    StringBuilder sb9 = new StringBuilder("current channel settings for ");
                    sb9.append(string);
                    sb9.append(" = ");
                    sb9.append((Object) sb522);
                    sb9.append(" old = ");
                    dd8.q(string222, sb9);
                }
                String a2 = Utilities.a(sb522.toString());
                sb522.setLength(0);
                if (z2 && i2 != importance2) {
                    i7 = i;
                    str33 = string;
                    str34 = string222;
                    sb2 = sb522;
                    j3 = 0;
                    str22 = str32;
                    z12 = false;
                    z11 = true;
                    jArr2 = jArr;
                    str35 = a2;
                    str24 = "secret";
                    str25 = str16;
                    j4 = j;
                } else if (a2.equals(string222)) {
                    i7 = i;
                    str33 = string;
                    str34 = string222;
                    sb2 = sb522;
                    j3 = 0;
                    str22 = str32;
                    jArr2 = jArr;
                    str35 = a2;
                    str24 = "secret";
                    str25 = str16;
                    j4 = j;
                    z11 = z10;
                    z12 = false;
                } else {
                    str33 = string;
                    str34 = string222;
                    sb2 = sb522;
                    if (importance2 == 0) {
                        SharedPreferences.Editor edit6 = sharedPreferences.edit();
                        if (z) {
                            if (z2) {
                                z16 = z9;
                                editor3 = edit6;
                                j3 = 0;
                                z15 = true;
                            } else {
                                if (i6 == 3) {
                                    edit6.putBoolean("EnableAllStories", false);
                                    z17 = true;
                                } else {
                                    z17 = true;
                                    if (i6 == 4) {
                                        edit6.putBoolean("EnableReactionsMessages", true);
                                        edit6.putBoolean("EnableReactionsStories", true);
                                    } else {
                                        edit6.putInt(l(i6), ConnectionsManager.DEFAULT_DATACENTER_ID);
                                    }
                                }
                                f0(i6);
                                z16 = z9;
                                editor3 = edit6;
                                z15 = z17;
                                j3 = 0;
                            }
                            i10 = lightColor;
                        } else {
                            z15 = true;
                            if (i6 == 3) {
                                StringBuilder sb10 = new StringBuilder("stories_");
                                j5 = 0;
                                sb10.append(r(j, 0L, false));
                                edit6.putBoolean(sb10.toString(), false);
                                i10 = lightColor;
                                editor2 = edit6;
                            } else {
                                editor2 = edit6;
                                j5 = 0;
                                i10 = lightColor;
                                editor2.putInt("notify2_" + r(j, 0L, false), 2);
                            }
                            editor3 = editor2;
                            j3 = j5;
                            z16 = z9;
                            g0(j, 0L, true);
                        }
                        jArr4 = jArr3;
                        str25 = str16;
                        i9 = i10;
                        str22 = str32;
                        editor = editor3;
                        z13 = z16;
                        str35 = a2;
                        str24 = "secret";
                        z12 = z15;
                        str36 = str2;
                        j4 = j;
                    } else {
                        i9 = lightColor;
                        j3 = 0;
                        str22 = str32;
                        str35 = a2;
                        str24 = "secret";
                        str25 = str16;
                        str36 = str2;
                        z13 = z9;
                        jArr4 = jArr3;
                        j4 = j;
                        if (importance2 != i2) {
                            if (z2) {
                                editor = null;
                            } else {
                                SharedPreferences.Editor edit7 = sharedPreferences.edit();
                                int i14 = (importance2 == 4 || importance2 == 5) ? 1 : importance2 == 1 ? 4 : importance2 == 2 ? 5 : 0;
                                if (z) {
                                    if (i6 == 3) {
                                        edit7.putBoolean("EnableAllStories", true);
                                    } else if (i6 == 4) {
                                        edit7.putBoolean("EnableReactionsMessages", true);
                                        edit7.putBoolean("EnableReactionsStories", true);
                                    } else {
                                        edit7.putInt(l(i6), 0);
                                    }
                                    if (i6 == 2) {
                                        edit7.putInt(str8, i14);
                                    } else if (i6 == 0) {
                                        edit7.putInt(str5, i14);
                                    } else if (i6 == 3) {
                                        edit7.putInt("priority_stories", i14);
                                    } else if (i6 == 4 || i6 == 5) {
                                        edit7.putInt(str10, i14);
                                    } else {
                                        edit7.putInt(str12, i14);
                                    }
                                } else if (i6 == 3) {
                                    edit7.putBoolean("stories_" + j4, true);
                                } else {
                                    edit7.putInt("notify2_" + j4, 0);
                                    edit7.remove("notifyuntil_" + j4);
                                    edit7.putInt(str7 + j4, i14);
                                }
                                editor = edit7;
                            }
                            z12 = true;
                        } else {
                            z12 = false;
                            editor = null;
                        }
                    }
                    jArr2 = jArr;
                    if (jArr != null && jArr2.length != 0) {
                        for (long j6 : jArr2) {
                            if (j6 == j3) {
                            }
                        }
                        z14 = true;
                        if ((!z14) != z13) {
                            if (!z2) {
                                if (editor == null) {
                                    editor = sharedPreferences.edit();
                                }
                                if (!z) {
                                    editor.putInt(zo6.n(j4, str3), z13 ? 0 : 2);
                                } else if (i6 == 2) {
                                    editor.putInt(str9, z13 ? 0 : 2);
                                } else if (i6 == 0) {
                                    editor.putInt(str13, z13 ? 0 : 2);
                                } else if (i6 == 3) {
                                    editor.putInt("vibrate_stories", z13 ? 0 : 2);
                                } else if (i6 == 4 || i6 == 5) {
                                    editor.putInt(str36, z13 ? 0 : 2);
                                } else {
                                    editor.putInt(str11, z13 ? 0 : 2);
                                }
                            }
                            jArr2 = jArr4;
                            z12 = true;
                        }
                        i7 = i;
                        if (i9 != i7) {
                            if (!z2) {
                                if (editor == null) {
                                    editor = sharedPreferences.edit();
                                }
                                if (!z) {
                                    editor.putInt("color_" + j4, i9);
                                } else if (i6 == 2) {
                                    editor.putInt("ChannelLed", i9);
                                } else if (i6 == 0) {
                                    editor.putInt("GroupLed", i9);
                                } else if (i6 == 3) {
                                    editor.putInt("StoriesLed", i9);
                                } else if (i6 == 5 || i6 == 4) {
                                    editor.putInt("ReactionsLed", i9);
                                } else {
                                    editor.putInt("MessagesLed", i9);
                                }
                            }
                            i7 = i9;
                            z12 = true;
                        }
                        if (editor != null) {
                            editor.commit();
                        }
                        z11 = z10;
                    }
                    z14 = false;
                    if ((!z14) != z13) {
                    }
                    i7 = i;
                    if (i9 != i7) {
                    }
                    if (editor != null) {
                    }
                    z11 = z10;
                }
                str26 = str33;
                z8 = z12;
                z5 = z11;
                str28 = str35;
                str27 = str34;
                if (!z8 && str28 != null) {
                    sharedPreferences.edit().putString(o22, str26).putString(o22.concat("_s"), str28).commit();
                    if (n21.a) {
                        qe4.b("change edited channel " + str26);
                    }
                } else if (!z5 || str28 == null || !z2 || !z) {
                    for (long j7 : jArr2) {
                        sb2.append(j7);
                    }
                    sb3 = sb2;
                    sb3.append(i7);
                    if (uri != null) {
                        sb3.append(uri.toString());
                    }
                    i8 = i2;
                    sb3.append(i8);
                    if (!z && z6) {
                        sb3.append(str24);
                    }
                    str28 = Utilities.a(sb3.toString());
                    if (!z3 && str26 != null && (z5 || !str27.equals(str28))) {
                        try {
                            q0.deleteNotificationChannel(str26);
                        } catch (Exception e4) {
                            qe4.g(e4, true);
                        }
                        if (n21.a) {
                            qe4.b("delete channel by settings change ".concat(str26));
                        }
                        str29 = str28;
                        str30 = null;
                        if (str30 == null) {
                            int i15 = this.currentAccount;
                            str30 = z ? i15 + "channel_" + o22 + str22 + Utilities.b.nextLong() : i15 + "channel_" + j4 + str22 + Utilities.b.nextLong();
                            ol.g();
                            if (z6) {
                                uri2 = null;
                                str31 = rf6.M0(2131745222, null);
                            } else {
                                uri2 = null;
                                str31 = str23;
                            }
                            NotificationChannel notificationChannel2 = new NotificationChannel(str30, str31, i8);
                            notificationChannel2.setGroup(str25);
                            if (i7 != 0) {
                                notificationChannel2.enableLights(true);
                                notificationChannel2.setLightColor(i7);
                            } else {
                                notificationChannel2.enableLights(false);
                            }
                            if (jArr2 != null && jArr2.length != 0) {
                                for (long j8 : jArr2) {
                                    if (j8 == j3) {
                                    }
                                }
                                notificationChannel2.enableVibration(false);
                                AudioAttributes.Builder builder = new AudioAttributes.Builder();
                                builder.setContentType(4);
                                builder.setUsage(5);
                                if (uri == null) {
                                    notificationChannel2.setSound(uri, builder.build());
                                } else {
                                    notificationChannel2.setSound(uri2, builder.build());
                                }
                                if (n21.a) {
                                    qe4.b("create new channel ".concat(str30));
                                }
                                this.S = SystemClock.elapsedRealtime();
                                q0.createNotificationChannel(notificationChannel2);
                                sharedPreferences.edit().putString(o22, str30).putString(o22.concat("_s"), str29).commit();
                            }
                            notificationChannel2.enableVibration(true);
                            if (jArr2.length > 0) {
                                notificationChannel2.setVibrationPattern(jArr2);
                            }
                            AudioAttributes.Builder builder2 = new AudioAttributes.Builder();
                            builder2.setContentType(4);
                            builder2.setUsage(5);
                            if (uri == null) {
                            }
                            if (n21.a) {
                            }
                            this.S = SystemClock.elapsedRealtime();
                            q0.createNotificationChannel(notificationChannel2);
                            sharedPreferences.edit().putString(o22, str30).putString(o22.concat("_s"), str29).commit();
                        }
                        return str30;
                    }
                    str29 = str28;
                    str30 = str26;
                    if (str30 == null) {
                    }
                    return str30;
                }
                i8 = i2;
                str29 = str28;
                str30 = str26;
                if (str30 == null) {
                }
                return str30;
            }
            i7 = i;
            str20 = string;
            str21 = string222;
            sb2 = sb522;
            str23 = str19;
            z6 = z18;
            z7 = z5;
            j3 = 0;
            str22 = str32;
            j4 = j;
            jArr2 = jArr;
            str24 = "secret";
        } else {
            str20 = string;
            str21 = string222;
            sb2 = sb522;
            str22 = "_";
            sharedPreferences = d222;
            str23 = str19;
            str24 = "secret";
            z6 = z18;
            z7 = z5;
            j3 = 0;
            j4 = j;
            jArr2 = jArr;
            i7 = i;
        }
        str25 = str16;
        str26 = str20;
        z5 = z7;
        str27 = str21;
        str28 = null;
        z8 = false;
        if (!z8) {
        }
        if (!z5) {
        }
        while (r3 < jArr2.length) {
        }
        sb3 = sb2;
        sb3.append(i7);
        if (uri != null) {
        }
        i8 = i2;
        sb3.append(i8);
        if (!z) {
        }
        str28 = Utilities.a(sb3.toString());
        if (!z3) {
        }
        str29 = str28;
        str30 = str26;
        if (str30 == null) {
        }
        return str30;
    }

    public final void j() {
        bm6 bm6Var = this.h;
        qe4.b("NotificationsController dismissNotification");
        try {
            p0.b(this.h0, null);
            this.a.clear();
            this.c.b();
            this.n.b();
            for (int i = 0; i < bm6Var.m(); i++) {
                if (!this.y.contains(Long.valueOf(bm6Var.j(i)))) {
                    p0.b(((Integer) bm6Var.n(i)).intValue(), null);
                }
            }
            bm6Var.b();
            pm.h3(new uj6((byte) 10));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final int p(long j, long j2) {
        int c = this.k0.c(-1, j, j2, "notify2_");
        if (c != 3 || this.k0.c(0, j, j2, "notifyuntil_") < getConnectionsManager().getCurrentTime()) {
            return c;
        }
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x0200, code lost:
    
        if (r15.getBoolean("EnablePreviewAll", true) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:713:0x108a, code lost:
    
        if (z77.Y4(r3.document) != false) goto L738;
     */
    /* JADX WARN: Code restructure failed: missing block: B:714:0x1098, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:735:0x1096, code lost:
    
        if ((((ifc) r7).flags & 4) != 0) goto L738;
     */
    /* JADX WARN: Code restructure failed: missing block: B:874:0x020c, code lost:
    
        if (r15.getBoolean("EnablePreviewGroup", r7) == false) goto L890;
     */
    /* JADX WARN: Code restructure failed: missing block: B:878:0x0214, code lost:
    
        if (r15.getBoolean("EnablePreviewChannel", r7) != false) goto L146;
     */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String s(z77 z77Var, String[] strArr, boolean[] zArr) {
        long j;
        String u;
        long j2;
        iqb iqbVar;
        char c;
        String G;
        String u2;
        char c2;
        CharSequence charSequence;
        char c3;
        CharSequence charSequence2;
        char c4;
        CharSequence charSequence3;
        jfc jfcVar;
        bnc bncVar;
        jfc jfcVar2;
        bnc bncVar2;
        if (pm.q2() || oia.A) {
            return rf6.L0(2131747551);
        }
        fac facVar = z77Var.k;
        boolean z = z77Var.f;
        String str = z77Var.b;
        long j3 = facVar.dialog_id;
        bnc bncVar3 = facVar.peer_id;
        long j4 = bncVar3.chat_id;
        if (j4 == 0) {
            j4 = bncVar3.channel_id;
        }
        long j5 = bncVar3.user_id;
        zArr[0] = true;
        SharedPreferences d = getAccountInstance().d();
        boolean y = zo6.y("content_preview_", j3, d, true);
        boolean z2 = false;
        if (z77Var.w3()) {
            if (j4 != 0) {
                if (z77Var.k.peer_id.channel_id == 0 || z77Var.N4()) {
                    strArr[0] = z77Var.c;
                } else if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = str;
                }
                if (!y || (z ? !d.getBoolean("EnablePreviewChannel", true) : !d.getBoolean("EnablePreviewGroup", true))) {
                    zArr[0] = false;
                    return (z77Var.k.peer_id.channel_id == 0 || z77Var.N4()) ? rf6.Z(2131747522, z77Var.c, str) : rf6.Z(2131752297, str);
                }
            } else if (j5 != 0) {
                if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = str;
                }
                if (!y || !d.getBoolean("EnablePreviewAll", true)) {
                    zArr[0] = false;
                    return rf6.L0(2131748209);
                }
            }
            return R(z77Var);
        }
        long e = getUserConfig().e();
        if (j5 == 0) {
            j5 = z77Var.d1();
            if (j5 == 0) {
                j5 = -j4;
            }
        } else if (j5 == e) {
            j5 = z77Var.d1();
        }
        if (j3 == 0) {
            if (j4 != 0) {
                j3 = -j4;
            } else if (j5 != 0) {
                j3 = j5;
            }
        }
        if (iif.A(j3) && (jfcVar2 = z77Var.k.fwd_from) != null && (bncVar2 = jfcVar2.from_id) != null) {
            j5 = z77.G1(bncVar2);
        }
        if (j5 > 0) {
            j = e;
            s8d b2 = getMessagesController().b2(Long.valueOf(j5));
            if (b2 != null) {
                u = iif.r(b2);
                if (j4 != 0) {
                    strArr[0] = u;
                } else if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = u;
                } else {
                    strArr[0] = null;
                }
            }
            u = null;
        } else {
            j = e;
            iqb O0 = getMessagesController().O0(Long.valueOf(-j5));
            if (O0 != null) {
                u = u(O0);
                strArr[0] = u;
            }
            u = null;
        }
        if (u != null && j5 > 0 && iif.A(j3) && (jfcVar = z77Var.k.fwd_from) != null && (bncVar = jfcVar.saved_from_peer) != null) {
            long G1 = z77.G1(bncVar);
            if (nth.y(G1)) {
                j2 = j3;
                iqb O02 = getMessagesController().O0(Long.valueOf(-G1));
                if (O02 != null) {
                    StringBuilder l = c50.l(u, " @ ");
                    l.append(u(O02));
                    u = l.toString();
                    if (strArr[0] != null) {
                        strArr[0] = u;
                    }
                }
                if (u != null) {
                    if (j4 != 0) {
                        iqbVar = getMessagesController().O0(Long.valueOf(j4));
                        if (iqbVar != null) {
                            if (gd2.T(iqbVar) && !iqbVar.megagroup && Build.VERSION.SDK_INT <= 27) {
                                strArr[0] = null;
                            }
                        }
                    } else {
                        iqbVar = null;
                    }
                    if (nth.B(j2)) {
                        strArr[0] = null;
                        return rf6.L0(2131747551);
                    }
                    boolean z3 = gd2.T(iqbVar) && !iqbVar.megagroup;
                    fac facVar2 = z77Var.k;
                    if (facVar2 != null && facVar2.rich_message != null) {
                        return z77Var.v.toString();
                    }
                    if (y) {
                        boolean z4 = (j4 != 0 || j5 == 0) ? true : true;
                        if (j4 != 0) {
                            if (!z3) {
                            }
                            fac facVar3 = z77Var.k;
                            if (!(facVar3 instanceof whc)) {
                                if (z77Var.T3()) {
                                    return !TextUtils.isEmpty(z77Var.k.message) ? R(z77Var) : rf6.L0(2131748209);
                                }
                                if (z77Var.D == 29 && (z77.r1(z77Var) instanceof egc)) {
                                    egc egcVar = (egc) z77.r1(z77Var);
                                    int size = egcVar.extended_media.size();
                                    boolean z5 = false;
                                    for (int i = 0; i < size; i++) {
                                        gfc gfcVar = egcVar.extended_media.get(i);
                                        if (gfcVar instanceof hfc) {
                                            mfc mfcVar = ((hfc) gfcVar).media;
                                            if (mfcVar instanceof rfc) {
                                            }
                                            z5 = false;
                                        } else if (gfcVar instanceof ifc) {
                                        }
                                        if (z5) {
                                            break;
                                        }
                                    }
                                    if (size == 1) {
                                        G = rf6.L0(z5 ? 2131753886 : 2131753901);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G = rf6.G(size, z5 ? "Media" : "Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[1];
                                    objArr[c] = G;
                                    return rf6.Z(2131753902, objArr);
                                }
                                if (z77Var.g5()) {
                                    return rf6.L0(2131753904);
                                }
                                if (z77Var.t4()) {
                                    return rf6.L0(2131753903);
                                }
                                fac facVar4 = z77Var.k;
                                if (facVar4.media instanceof fgc) {
                                    if (TextUtils.isEmpty(facVar4.message)) {
                                        return z77Var.k.media.ttl_seconds != 0 ? rf6.L0(2131753930) : rf6.L0(2131753901);
                                    }
                                    return "🖼 " + R(z77Var);
                                }
                                boolean V4 = z77Var.V4();
                                fac facVar5 = z77Var.k;
                                if (V4) {
                                    if (TextUtils.isEmpty(facVar5.message)) {
                                        return z77Var.k.media.ttl_seconds != 0 ? rf6.L0(2131753929) : rf6.L0(2131753886);
                                    }
                                    return "📹 " + R(z77Var);
                                }
                                if (z77.s1(facVar5) instanceof wfc) {
                                    return rf6.L0(2131753925);
                                }
                                if (z77Var.d5()) {
                                    return rf6.L0(2131753935);
                                }
                                if (z77Var.u4()) {
                                    return rf6.L0(2131753894);
                                }
                                if (z77Var.W3()) {
                                    return rf6.L0(2131753905);
                                }
                                fac facVar6 = z77Var.k;
                                mfc mfcVar2 = facVar6.media;
                                if (mfcVar2 instanceof nfc) {
                                    return rf6.L0(2131753932);
                                }
                                if (mfcVar2 instanceof hgc) {
                                    return ((hgc) mfcVar2).poll.quiz ? rf6.L0(2131745976) : rf6.L0(2131746716);
                                }
                                if (mfcVar2 instanceof kgc) {
                                    return rf6.L0(2131743520);
                                }
                                if (mfcVar2 instanceof qgc) {
                                    return TextUtils.isEmpty(facVar6.message) ? rf6.L0(2131753879) : R(z77Var);
                                }
                                if (mfcVar2 instanceof agc) {
                                    return rf6.L0(2131753447);
                                }
                                if (mfcVar2 instanceof bgc) {
                                    return rf6.L0(2131753347);
                                }
                                if ((mfcVar2 instanceof xfc) || (mfcVar2 instanceof mgc)) {
                                    return rf6.L0(2131753914);
                                }
                                if (mfcVar2 instanceof yfc) {
                                    return rf6.L0(2131753919);
                                }
                                if (!(mfcVar2 instanceof rfc)) {
                                    if (!(mfcVar2 instanceof jgc)) {
                                        return !TextUtils.isEmpty(z77Var.v) ? R(z77Var) : rf6.L0(2131748209);
                                    }
                                    if (!((jgc) mfcVar2).via_mention) {
                                        return rf6.L0(2131744153);
                                    }
                                    String str2 = strArr[0];
                                    return rf6.Z(2131744009, str2 != null ? str2 : "");
                                }
                                if (z77Var.G4() || z77Var.V2()) {
                                    String d2 = z77Var.d2();
                                    if (d2 == null) {
                                        return rf6.L0(2131753889);
                                    }
                                    StringBuilder l2 = c50.l(d2, " ");
                                    l2.append(rf6.L0(2131753889));
                                    return l2.toString();
                                }
                                boolean E3 = z77Var.E3();
                                fac facVar7 = z77Var.k;
                                if (E3) {
                                    if (TextUtils.isEmpty(facVar7.message)) {
                                        return rf6.L0(2131753924);
                                    }
                                    return "🎬 " + R(z77Var);
                                }
                                if (TextUtils.isEmpty(facVar7.message)) {
                                    return rf6.L0(2131753928);
                                }
                                return "📎 " + R(z77Var);
                            }
                            strArr[0] = null;
                            gac gacVar = facVar3.action;
                            if (gacVar instanceof xbc) {
                                return m(z77Var, u);
                            }
                            if (gacVar instanceof gdc) {
                                return rf6.L0(2131742260);
                            }
                            if (gacVar instanceof cdc) {
                                return rf6.L0(2131742262);
                            }
                            if (gacVar instanceof lbc) {
                                return z77Var.v.toString();
                            }
                            if ((gacVar instanceof TLRPC.TL_messageActionUserJoined) || (gacVar instanceof hbc)) {
                                return rf6.Z(2131747579, u);
                            }
                            if (gacVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                return rf6.Z(2131747578, u);
                            }
                            if (gacVar instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                String Z = rf6.Z(2131742092, rf6.D0().B0().format(z77Var.k.date * 1000), rf6.D0().o0().format(z77Var.k.date * 1000));
                                String str3 = getUserConfig().f().first_name;
                                gac gacVar2 = z77Var.k.action;
                                return rf6.Z(2131747459, str3, Z, gacVar2.title, gacVar2.address);
                            }
                            if (d0f.g(gacVar, kbc.class, ncc.class, occ.class, hdc.class, obc.class, ldc.class, jcc.class, lcc.class, sbc.class, lac.class, idc.class)) {
                                return z77Var.v.toString();
                            }
                            fac facVar8 = z77Var.k;
                            gac gacVar3 = facVar8.action;
                            if (gacVar3 instanceof rcc) {
                                return gacVar3.video ? rf6.L0(2131752553) : rf6.L0(2131752560);
                            }
                            if (gacVar3 instanceof gbc) {
                                return gacVar3.video ? rf6.L0(2131752555) : rf6.L0(2131752562);
                            }
                            if (gacVar3 instanceof rac) {
                                long j6 = gacVar3.user_id;
                                if (j6 == 0 && gacVar3.users.size() == 1) {
                                    j6 = z77Var.k.action.users.get(0).longValue();
                                }
                                if (j6 == 0) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i2 = 0; i2 < z77Var.k.action.users.size(); i2++) {
                                        s8d b22 = getMessagesController().b2(z77Var.k.action.users.get(i2));
                                        if (b22 != null) {
                                            String r = iif.r(b22);
                                            if (sb.length() != 0) {
                                                sb.append(", ");
                                            }
                                            sb.append(r);
                                        }
                                    }
                                    return rf6.Z(2131747566, u, u(iqbVar), sb.toString());
                                }
                                if (z77Var.k.peer_id.channel_id != 0 && !iqbVar.megagroup) {
                                    return rf6.Z(2131752462, u, u(iqbVar));
                                }
                                if (j6 == j) {
                                    return rf6.Z(2131747549, u, u(iqbVar));
                                }
                                s8d b23 = getMessagesController().b2(Long.valueOf(j6));
                                if (b23 != null) {
                                    return j5 == b23.id ? iqbVar.megagroup ? rf6.Z(2131747564, u, u(iqbVar)) : rf6.Z(2131747565, u, u(iqbVar)) : rf6.Z(2131747566, u, u(iqbVar), iif.r(b23));
                                }
                            } else {
                                if (gacVar3 instanceof zbc) {
                                    return gacVar3.duration != 0 ? rf6.Z(2131747561, u, u(iqbVar)) : rf6.Z(2131747562, u, u(iqbVar));
                                }
                                if (gacVar3 instanceof acc) {
                                    return z77Var.v.toString();
                                }
                                if (gacVar3 instanceof ccc) {
                                    long j7 = gacVar3.user_id;
                                    if (j7 == 0 && gacVar3.users.size() == 1) {
                                        j7 = z77Var.k.action.users.get(0).longValue();
                                    }
                                    if (j7 == 0) {
                                        StringBuilder sb2 = new StringBuilder();
                                        for (int i3 = 0; i3 < z77Var.k.action.users.size(); i3++) {
                                            s8d b24 = getMessagesController().b2(z77Var.k.action.users.get(i3));
                                            if (b24 != null) {
                                                String r2 = iif.r(b24);
                                                if (sb2.length() != 0) {
                                                    sb2.append(", ");
                                                }
                                                sb2.append(r2);
                                            }
                                        }
                                        return rf6.Z(2131747558, u, u(iqbVar), sb2.toString());
                                    }
                                    if (j7 == j) {
                                        return rf6.Z(2131747557, u, u(iqbVar));
                                    }
                                    s8d b25 = getMessagesController().b2(Long.valueOf(j7));
                                    if (b25 != null) {
                                        return rf6.Z(2131747558, u, u(iqbVar), iif.r(b25));
                                    }
                                } else {
                                    if (gacVar3 instanceof mbc) {
                                        return rf6.L0(2131753265);
                                    }
                                    if (gacVar3 instanceof abc) {
                                        return rf6.Z(2131747548, u, u(iqbVar));
                                    }
                                    if (gacVar3 instanceof zac) {
                                        return rf6.Z(2131747576, u, gacVar3.title);
                                    }
                                    if ((gacVar3 instanceof yac) || (gacVar3 instanceof vac)) {
                                        return (facVar8.peer_id.channel_id == 0 || iqbVar.megagroup) ? z77Var.W4() ? rf6.Z(2131747574, u, u(iqbVar)) : rf6.Z(2131747575, u, u(iqbVar)) : z77Var.W4() ? rf6.Z(2131752189, u(iqbVar)) : rf6.Z(2131752260, u(iqbVar));
                                    }
                                    if (gacVar3 instanceof wac) {
                                        long j8 = gacVar3.user_id;
                                        if (j8 == j) {
                                            return rf6.Z(2131747555, u, u(iqbVar));
                                        }
                                        if (j8 == j5) {
                                            return rf6.Z(2131747554, u, u(iqbVar));
                                        }
                                        s8d b26 = getMessagesController().b2(Long.valueOf(z77Var.k.action.user_id));
                                        if (b26 != null) {
                                            return rf6.Z(2131747556, u, u(iqbVar), iif.r(b26));
                                        }
                                    } else {
                                        if (gacVar3 instanceof tac) {
                                            return z77Var.v.toString();
                                        }
                                        if (gacVar3 instanceof oac) {
                                            return z77Var.v.toString();
                                        }
                                        if (gacVar3 instanceof ebc) {
                                            return rf6.Z(2131754595, u(iqbVar));
                                        }
                                        if (gacVar3 instanceof pac) {
                                            return rf6.Z(2131754595, gacVar3.title);
                                        }
                                        if (gacVar3 instanceof ycc) {
                                            return z77Var.v.toString();
                                        }
                                        if (gacVar3 instanceof tbc) {
                                            return z77Var.v.toString();
                                        }
                                        if (gacVar3 instanceof vbc) {
                                            return z77Var.v.toString();
                                        }
                                        if (gacVar3 instanceof sdc) {
                                            return z77Var.v.toString();
                                        }
                                        if (gacVar3 instanceof scc) {
                                            if (iqbVar == null) {
                                                z77 z77Var2 = z77Var.C;
                                                if (z77Var2 == null) {
                                                    return rf6.Z(2131747619, u);
                                                }
                                                if (z77Var2.W3()) {
                                                    return rf6.Z(2131747622, u);
                                                }
                                                if (z77Var2.V4()) {
                                                    if (TextUtils.isEmpty(z77Var2.k.message)) {
                                                        return rf6.Z(2131747592, u);
                                                    }
                                                    return rf6.Z(2131747598, u, "📹 " + z77Var2.k.message);
                                                }
                                                if (z77Var2.E3()) {
                                                    if (TextUtils.isEmpty(z77Var2.k.message)) {
                                                        return rf6.Z(2131747628, u);
                                                    }
                                                    return rf6.Z(2131747598, u, "🎬 " + z77Var2.k.message);
                                                }
                                                if (z77Var2.d5()) {
                                                    return rf6.Z(2131747589, u);
                                                }
                                                if (z77Var2.u4()) {
                                                    return rf6.Z(2131747607, u);
                                                }
                                                if (z77Var2.G4() || z77Var2.V2()) {
                                                    String d22 = z77Var2.d2();
                                                    return d22 != null ? rf6.Z(2131747602, u, d22) : rf6.Z(2131747601, u);
                                                }
                                                fac facVar9 = z77Var2.k;
                                                mfc mfcVar3 = facVar9.media;
                                                if (mfcVar3 instanceof rfc) {
                                                    if (TextUtils.isEmpty(facVar9.message)) {
                                                        return rf6.Z(2131747643, u);
                                                    }
                                                    return rf6.Z(2131747598, u, "📎 " + z77Var2.k.message);
                                                }
                                                if ((mfcVar3 instanceof xfc) || (mfcVar3 instanceof mgc)) {
                                                    return rf6.Z(2131747631, u);
                                                }
                                                if (mfcVar3 instanceof yfc) {
                                                    return rf6.Z(2131747632, u);
                                                }
                                                if (mfcVar3 instanceof nfc) {
                                                    nfc nfcVar = (nfc) mfcVar3;
                                                    return rf6.Z(2131747646, u, uv2.o(nfcVar.first_name, nfcVar.last_name));
                                                }
                                                if (mfcVar3 instanceof hgc) {
                                                    soc socVar = ((hgc) mfcVar3).poll;
                                                    boolean z6 = socVar.quiz;
                                                    TLRPC.TL_textWithEntities tL_textWithEntities = socVar.question;
                                                    return z6 ? rf6.Z(2131747610, u, tL_textWithEntities.text) : rf6.Z(2131747613, u, tL_textWithEntities.text);
                                                }
                                                if (mfcVar3 instanceof kgc) {
                                                    return rf6.Z(2131747595, u, ((kgc) mfcVar3).todo.title.text);
                                                }
                                                if (mfcVar3 instanceof fgc) {
                                                    if (TextUtils.isEmpty(facVar9.message)) {
                                                        return rf6.Z(2131747616, u);
                                                    }
                                                    return rf6.Z(2131747598, u, "🖼 " + z77Var2.k.message);
                                                }
                                                if (mfcVar3 instanceof wfc) {
                                                    return rf6.Z(2131747637, u);
                                                }
                                                CharSequence charSequence4 = z77Var2.v;
                                                if (charSequence4 == null || charSequence4.length() <= 0) {
                                                    return rf6.Z(2131747619, u);
                                                }
                                                CharSequence charSequence5 = z77Var2.v;
                                                if (charSequence5.length() > 20) {
                                                    StringBuilder sb3 = new StringBuilder();
                                                    c2 = 0;
                                                    sb3.append((Object) charSequence5.subSequence(0, 20));
                                                    sb3.append("...");
                                                    charSequence = sb3.toString();
                                                } else {
                                                    c2 = 0;
                                                    charSequence = charSequence5;
                                                }
                                                Object[] objArr2 = new Object[2];
                                                objArr2[c2] = u;
                                                objArr2[1] = charSequence;
                                                return rf6.Z(2131747598, objArr2);
                                            }
                                            if (gd2.T(iqbVar) && !iqbVar.megagroup) {
                                                z77 z77Var3 = z77Var.C;
                                                if (z77Var3 == null) {
                                                    return rf6.Z(2131747620, u(iqbVar));
                                                }
                                                if (z77Var3.W3()) {
                                                    return rf6.Z(2131747623, u(iqbVar));
                                                }
                                                if (z77Var3.V4()) {
                                                    if (TextUtils.isEmpty(z77Var3.k.message)) {
                                                        return rf6.Z(2131747593, u(iqbVar));
                                                    }
                                                    return rf6.Z(2131747599, u(iqbVar), "📹 " + z77Var3.k.message);
                                                }
                                                if (z77Var3.E3()) {
                                                    if (TextUtils.isEmpty(z77Var3.k.message)) {
                                                        return rf6.Z(2131747629, u(iqbVar));
                                                    }
                                                    return rf6.Z(2131747599, u(iqbVar), "🎬 " + z77Var3.k.message);
                                                }
                                                if (z77Var3.d5()) {
                                                    return rf6.Z(2131747590, u(iqbVar));
                                                }
                                                if (z77Var3.u4()) {
                                                    return rf6.Z(2131747608, u(iqbVar));
                                                }
                                                if (z77Var3.G4() || z77Var3.V2()) {
                                                    String d23 = z77Var3.d2();
                                                    return d23 != null ? rf6.Z(2131747603, u(iqbVar), d23) : rf6.Z(2131747605, u(iqbVar));
                                                }
                                                fac facVar10 = z77Var3.k;
                                                mfc mfcVar4 = facVar10.media;
                                                if (mfcVar4 instanceof rfc) {
                                                    if (TextUtils.isEmpty(facVar10.message)) {
                                                        return rf6.Z(2131747644, u(iqbVar));
                                                    }
                                                    return rf6.Z(2131747599, u(iqbVar), "📎 " + z77Var3.k.message);
                                                }
                                                if ((mfcVar4 instanceof xfc) || (mfcVar4 instanceof mgc)) {
                                                    return rf6.Z(2131747635, u(iqbVar));
                                                }
                                                if (mfcVar4 instanceof yfc) {
                                                    return rf6.Z(2131747633, u(iqbVar));
                                                }
                                                if (mfcVar4 instanceof nfc) {
                                                    nfc nfcVar2 = (nfc) mfcVar4;
                                                    return rf6.Z(2131747647, u(iqbVar), uv2.o(nfcVar2.first_name, nfcVar2.last_name));
                                                }
                                                if (mfcVar4 instanceof hgc) {
                                                    hgc hgcVar = (hgc) mfcVar4;
                                                    return hgcVar.poll.quiz ? rf6.Z(2131747611, u(iqbVar), hgcVar.poll.question.text) : rf6.Z(2131747614, u(iqbVar), hgcVar.poll.question.text);
                                                }
                                                if (mfcVar4 instanceof kgc) {
                                                    return rf6.Z(2131747596, u(iqbVar), ((kgc) mfcVar4).todo.title.text);
                                                }
                                                if (mfcVar4 instanceof fgc) {
                                                    if (TextUtils.isEmpty(facVar10.message)) {
                                                        return rf6.Z(2131747617, u(iqbVar));
                                                    }
                                                    return rf6.Z(2131747599, u(iqbVar), "🖼 " + z77Var3.k.message);
                                                }
                                                if (mfcVar4 instanceof wfc) {
                                                    return rf6.Z(2131747641, u(iqbVar));
                                                }
                                                CharSequence charSequence6 = z77Var3.v;
                                                if (charSequence6 == null || charSequence6.length() <= 0) {
                                                    return rf6.Z(2131747620, u(iqbVar));
                                                }
                                                CharSequence charSequence7 = z77Var3.v;
                                                if (charSequence7.length() > 20) {
                                                    StringBuilder sb4 = new StringBuilder();
                                                    c4 = 0;
                                                    sb4.append((Object) charSequence7.subSequence(0, 20));
                                                    sb4.append("...");
                                                    charSequence3 = sb4.toString();
                                                } else {
                                                    c4 = 0;
                                                    charSequence3 = charSequence7;
                                                }
                                                Object[] objArr3 = new Object[2];
                                                objArr3[c4] = u(iqbVar);
                                                objArr3[1] = charSequence3;
                                                return rf6.Z(2131747599, objArr3);
                                            }
                                            z77 z77Var4 = z77Var.C;
                                            if (z77Var4 == null) {
                                                return rf6.Z(2131747621, u, u(iqbVar));
                                            }
                                            if (z77Var4.W3()) {
                                                return rf6.Z(2131747624, u, u(iqbVar));
                                            }
                                            if (z77Var4.V4()) {
                                                if (TextUtils.isEmpty(z77Var4.k.message)) {
                                                    return rf6.Z(2131747594, u, u(iqbVar));
                                                }
                                                return rf6.Z(2131747600, u, "📹 " + z77Var4.k.message, u(iqbVar));
                                            }
                                            if (z77Var4.E3()) {
                                                if (TextUtils.isEmpty(z77Var4.k.message)) {
                                                    return rf6.Z(2131747630, u, u(iqbVar));
                                                }
                                                return rf6.Z(2131747600, u, "🎬 " + z77Var4.k.message, u(iqbVar));
                                            }
                                            if (z77Var4.d5()) {
                                                return rf6.Z(2131747591, u, u(iqbVar));
                                            }
                                            if (z77Var4.u4()) {
                                                return rf6.Z(2131747609, u, u(iqbVar));
                                            }
                                            if (z77Var4.G4() || z77Var4.V2()) {
                                                String d24 = z77Var4.d2();
                                                return d24 != null ? rf6.Z(2131747604, u, u(iqbVar), d24) : rf6.Z(2131747606, u, u(iqbVar));
                                            }
                                            fac facVar11 = z77Var4.k;
                                            mfc mfcVar5 = facVar11.media;
                                            if (mfcVar5 instanceof rfc) {
                                                if (TextUtils.isEmpty(facVar11.message)) {
                                                    return rf6.Z(2131747645, u, u(iqbVar));
                                                }
                                                return rf6.Z(2131747600, u, "📎 " + z77Var4.k.message, u(iqbVar));
                                            }
                                            if ((mfcVar5 instanceof xfc) || (mfcVar5 instanceof mgc)) {
                                                return rf6.Z(2131747636, u, u(iqbVar));
                                            }
                                            if (mfcVar5 instanceof yfc) {
                                                return rf6.Z(2131747634, u, u(iqbVar));
                                            }
                                            if (mfcVar5 instanceof nfc) {
                                                nfc nfcVar3 = (nfc) mfcVar5;
                                                return rf6.Z(2131747648, u, u(iqbVar), uv2.o(nfcVar3.first_name, nfcVar3.last_name));
                                            }
                                            if (mfcVar5 instanceof hgc) {
                                                hgc hgcVar2 = (hgc) mfcVar5;
                                                return hgcVar2.poll.quiz ? rf6.Z(2131747612, u, u(iqbVar), hgcVar2.poll.question.text) : rf6.Z(2131747615, u, u(iqbVar), hgcVar2.poll.question.text);
                                            }
                                            if (mfcVar5 instanceof kgc) {
                                                return rf6.Z(2131747597, u, u(iqbVar), ((kgc) mfcVar5).todo.title.text);
                                            }
                                            if (mfcVar5 instanceof fgc) {
                                                if (TextUtils.isEmpty(facVar11.message)) {
                                                    return rf6.Z(2131747618, u, u(iqbVar));
                                                }
                                                return rf6.Z(2131747600, u, "🖼 " + z77Var4.k.message, u(iqbVar));
                                            }
                                            if (mfcVar5 instanceof wfc) {
                                                return rf6.Z(2131747642, u, u(iqbVar));
                                            }
                                            CharSequence charSequence8 = z77Var4.v;
                                            if (charSequence8 == null || charSequence8.length() <= 0) {
                                                return rf6.Z(2131747621, u, u(iqbVar));
                                            }
                                            CharSequence charSequence9 = z77Var4.v;
                                            if (charSequence9.length() > 20) {
                                                StringBuilder sb5 = new StringBuilder();
                                                c3 = 0;
                                                sb5.append((Object) charSequence9.subSequence(0, 20));
                                                sb5.append("...");
                                                charSequence2 = sb5.toString();
                                            } else {
                                                c3 = 0;
                                                charSequence2 = charSequence9;
                                            }
                                            String u3 = u(iqbVar);
                                            Object[] objArr4 = new Object[3];
                                            objArr4[c3] = u;
                                            objArr4[1] = charSequence2;
                                            objArr4[2] = u3;
                                            return rf6.Z(2131747600, objArr4);
                                        }
                                        if (gacVar3 instanceof adc) {
                                            String f = d0f.f(((adc) gacVar3).theme);
                                            return TextUtils.isEmpty(f) ? j2 == j ? rf6.Z(2131752124, new Object[0]) : rf6.Z(2131752125, u, f) : j2 == j ? rf6.Z(2131752127, f) : rf6.Z(2131752128, u, f);
                                        }
                                        if (gacVar3 instanceof cbc) {
                                            return z77Var.v.toString();
                                        }
                                        if (gacVar3 instanceof vcc) {
                                            vcc vccVar = (vcc) gacVar3;
                                            long n = nth.n(vccVar.boost_peer);
                                            if (n >= 0) {
                                                u2 = iif.l(getMessagesController().b2(Long.valueOf(n)));
                                            } else {
                                                iqb O03 = getMessagesController().O0(Long.valueOf(-n));
                                                u2 = O03 != null ? u(O03) : "";
                                            }
                                            return rf6.J((int) vccVar.stars, "BoostingReceivedStars", u2);
                                        }
                                        if (gacVar3 instanceof mcc) {
                                            return z77Var.v.toString();
                                        }
                                        if (gacVar3 instanceof ydc) {
                                            return z77Var.v.toString();
                                        }
                                        if (gacVar3 instanceof xdc) {
                                            return z77Var.v.toString();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z2 = false;
                    zArr[z2 ? 1 : 0] = z2;
                    return rf6.L0(2131748209);
                }
                return null;
            }
        }
        j2 = j3;
        if (u != null) {
        }
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v47 iqb, still in use, count: 2, list:
          (r5v47 iqb) from 0x018b: IF  (r5v47 iqb) == (null iqb)  -> B:964:0x1079 A[HIDDEN]
          (r5v47 iqb) from 0x0191: PHI (r5v2 iqb) = (r5v1 iqb), (r5v47 iqb) binds: [B:963:0x018f, B:74:0x018b] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.String t(z77 r30, boolean[] r31) {
        /*
            Method dump skipped, instructions count: 6084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vu7.t(z77, boolean[]):java.lang.String");
    }

    public final String u(iqb iqbVar) {
        if (iqbVar == null) {
            return null;
        }
        return iqbVar.monoforum ? xq4.i(this.currentAccount, iqbVar, false) : iqbVar.title;
    }

    public final int v() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (zhf.h(i2).o() && (oia.M0 || zhf.w0 == i2)) {
                vu7 o = o(i2);
                if (o.V) {
                    boolean z = o.X;
                    boolean z2 = o.W;
                    if (z) {
                        if (z2) {
                            try {
                                ArrayList arrayList = new ArrayList(gg7.w1(i2).y);
                                int size = arrayList.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    qub qubVar = (qub) arrayList.get(i3);
                                    if (qubVar != null && nth.y(qubVar.id)) {
                                        iqb O0 = getMessagesController().O0(Long.valueOf(-qubVar.id));
                                        if (!gd2.r0(O0)) {
                                            if (gd2.Y(O0)) {
                                            }
                                        }
                                    }
                                    if (qubVar != null) {
                                        i += gg7.w1(i2).X0(qubVar);
                                    }
                                }
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                        } else {
                            i += o.M;
                        }
                    } else if (z2) {
                        try {
                            int size2 = gg7.w1(i2).y.size();
                            for (int i4 = 0; i4 < size2; i4++) {
                                qub qubVar2 = (qub) gg7.w1(i2).y.get(i4);
                                if (nth.y(qubVar2.id)) {
                                    iqb O02 = getMessagesController().O0(Long.valueOf(-qubVar2.id));
                                    if (!gd2.r0(O02)) {
                                        if (gd2.Y(O02)) {
                                        }
                                    }
                                }
                                if (gg7.w1(i2).X0(qubVar2) != 0) {
                                    i++;
                                }
                            }
                        } catch (Exception e2) {
                            qe4.g(e2, false);
                        }
                    } else {
                        i += o.f.m();
                    }
                }
            }
        }
        return i;
    }

    public final boolean w(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (z77.E0(((z77) arrayList.get(i)).k) == j) {
                return true;
            }
            i++;
        }
    }

    public final boolean x() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return false;
            }
            z77 z77Var = (z77) arrayList.get(i);
            long E0 = z77.E0(z77Var.k);
            if (!z77Var.I) {
                fac facVar = z77Var.k;
                if ((!facVar.mentioned || !(facVar.action instanceof scc)) && !nth.B(E0) && ((z77Var.k.peer_id.channel_id == 0 || z77Var.N4()) && E0 != 489000 && E0 != 489001)) {
                    return true;
                }
            }
            i++;
        }
    }

    public final boolean y(int i) {
        return i == 4 ? getAccountInstance().d().getBoolean("EnableReactionsMessages", true) : i == 5 ? getAccountInstance().d().getBoolean("EnableReactionsStories", true) : i == 3 ? getAccountInstance().d().getBoolean("EnableAllStories", true) : getAccountInstance().d().getInt(l(i), 0) < getConnectionsManager().getCurrentTime();
    }

    public final boolean z(long j) {
        return A(j, null, false, false);
    }
}
