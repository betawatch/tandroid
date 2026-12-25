// default package

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class wr2 {
    public static final AtomicInteger a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX WARN: Can't wrap try/catch for region: R(75:0|1|(3:2|3|(1:5))|233|7|8|(3:209|210|(73:212|(66:214|(1:216)|11|(1:13)|14|(1:16)|17|(57:19|(1:195)|23|(1:25)|26|(1:28)(2:185|(1:190)(1:189))|29|(1:31)|32|(1:34)(5:173|(1:175)|176|(1:178)(1:184)|(1:180)(2:181|(1:183)))|35|(1:37)(6:152|(4:155|(2:162|163)(1:165)|164|153)|168|169|(1:171)|172)|38|(1:40)(1:151)|(1:42)|43|(39:147|148|(1:49)|50|(1:52)|53|(33:138|(1:142)|(1:57)|58|(29:133|(1:137)|(1:62)|63|(25:130|(1:132)|(1:67)|68|(21:126|127|(1:72)|73|(3:116|117|(18:119|(1:121)|122|(1:77)|78|(4:80|81|82|(2:84|(12:86|(3:88|(1:91)|92)|93|(1:95)|96|(1:98)|99|(1:101)|102|(1:104)|105|106)(2:108|109))(2:110|111))|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)(2:123|124))|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|45|(39:143|144|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|47|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|196|(2:204|205)|(1:203)|23|(0)|26|(0)(0)|29|(0)|32|(0)(0)|35|(0)(0)|38|(0)(0)|(0)|43|(0)|45|(0)|47|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|217|(69:219|(1:221)|11|(0)|14|(0)|17|(0)|196|(1:198)|204|205|(1:201)|203|23|(0)|26|(0)(0)|29|(0)|32|(0)(0)|35|(0)(0)|38|(0)(0)|(0)|43|(0)|45|(0)|47|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)(1:229)|222|(3:224|(1:226)(1:228)|227)|11|(0)|14|(0)|17|(0)|196|(0)|204|205|(0)|203|23|(0)|26|(0)(0)|29|(0)|32|(0)(0)|35|(0)(0)|38|(0)(0)|(0)|43|(0)|45|(0)|47|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106))|10|11|(0)|14|(0)|17|(0)|196|(0)|204|205|(0)|203|23|(0)|26|(0)(0)|29|(0)|32|(0)(0)|35|(0)(0)|38|(0)(0)|(0)|43|(0)|45|(0)|47|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106) */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0156, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0157, code lost:
    
        android.util.Log.w("FirebaseMessaging", "Couldn't get own application info: " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001a, code lost:
    
        if (r0 != null) goto L7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0423 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0303 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0503  */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v146 */
    /* JADX WARN: Type inference failed for: r0v147 */
    /* JADX WARN: Type inference failed for: r0v94, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static la7 a(FirebaseMessagingService firebaseMessagingService, jo4 jo4Var) {
        Bundle bundle;
        String string;
        String packageName;
        PackageManager packageManager;
        String K0;
        String K02;
        String L0;
        int i;
        String L02;
        Uri defaultUri;
        String L03;
        Intent launchIntentForPackage;
        PendingIntent activity;
        PendingIntent broadcast;
        String L04;
        Integer valueOf;
        String L05;
        Integer I0;
        Integer I02;
        Integer I03;
        String L06;
        Long valueOf2;
        JSONArray J0;
        long[] jArr;
        JSONArray J02;
        int[] iArr;
        ?? r0;
        String L07;
        int i2;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 128);
            if (applicationInfo != null) {
                bundle = applicationInfo.metaData;
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        }
        bundle = Bundle.EMPTY;
        Bundle bundle2 = bundle;
        String L08 = jo4Var.L0("gcm.n.android_channel_id");
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            if (firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 0).targetSdkVersion >= 26) {
                NotificationManager notificationManager = (NotificationManager) firebaseMessagingService.getSystemService(NotificationManager.class);
                if (!TextUtils.isEmpty(L08)) {
                    if (notificationManager.getNotificationChannel(L08) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel requested (" + L08 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                    }
                    packageName = firebaseMessagingService.getPackageName();
                    Resources resources = firebaseMessagingService.getResources();
                    packageManager = firebaseMessagingService.getPackageManager();
                    i38 i38Var = new i38(firebaseMessagingService, L08);
                    K0 = jo4Var.K0(resources, packageName, "gcm.n.title");
                    if (!TextUtils.isEmpty(K0)) {
                        i38Var.e(K0);
                    }
                    K02 = jo4Var.K0(resources, packageName, "gcm.n.body");
                    if (!TextUtils.isEmpty(K02)) {
                        i38Var.d(K02);
                        d38 d38Var = new d38((byte) 0);
                        d38Var.f = i38.c(K02);
                        i38Var.i(d38Var);
                    }
                    L0 = jo4Var.L0("gcm.n.icon");
                    if (!TextUtils.isEmpty(L0)) {
                        i = resources.getIdentifier(L0, "drawable", packageName);
                        if ((i == 0 || !b(resources, i)) && ((i = resources.getIdentifier(L0, "mipmap", packageName)) == 0 || !b(resources, i))) {
                            Log.w("FirebaseMessaging", "Icon resource " + L0 + " not found. Notification will use default icon.");
                        }
                        Notification notification = i38Var.F;
                        notification.icon = i;
                        L02 = jo4Var.L0("gcm.n.sound2");
                        if (TextUtils.isEmpty(L02)) {
                            L02 = jo4Var.L0("gcm.n.sound");
                        }
                        if (TextUtils.isEmpty(L02)) {
                            defaultUri = null;
                        } else if ("default".equals(L02) || resources.getIdentifier(L02, "raw", packageName) == 0) {
                            defaultUri = RingtoneManager.getDefaultUri(2);
                        } else {
                            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + L02);
                        }
                        if (defaultUri != null) {
                            notification.sound = defaultUri;
                            notification.audioStreamType = -1;
                            notification.audioAttributes = h38.a(h38.e(h38.c(h38.b(), 4), 5));
                        }
                        L03 = jo4Var.L0("gcm.n.click_action");
                        if (TextUtils.isEmpty(L03)) {
                            String L09 = jo4Var.L0("gcm.n.link_android");
                            if (TextUtils.isEmpty(L09)) {
                                L09 = jo4Var.L0("gcm.n.link");
                            }
                            Uri parse = !TextUtils.isEmpty(L09) ? Uri.parse(L09) : null;
                            if (parse != null) {
                                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                                launchIntentForPackage.setPackage(packageName);
                                launchIntentForPackage.setData(parse);
                            } else {
                                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                                if (launchIntentForPackage == null) {
                                    Log.w("FirebaseMessaging", "No activity found to launch app");
                                }
                            }
                        } else {
                            launchIntentForPackage = new Intent(L03);
                            launchIntentForPackage.setPackage(packageName);
                            launchIntentForPackage.setFlags(TLObject.FLAG_28);
                        }
                        AtomicInteger atomicInteger = a;
                        if (launchIntentForPackage == null) {
                            activity = null;
                        } else {
                            launchIntentForPackage.addFlags(67108864);
                            Bundle bundle3 = (Bundle) jo4Var.b;
                            Bundle bundle4 = new Bundle(bundle3);
                            for (String str : bundle3.keySet()) {
                                if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                                    bundle4.remove(str);
                                }
                            }
                            launchIntentForPackage.putExtras(bundle4);
                            if (jo4Var.H0("google.c.a.e")) {
                                launchIntentForPackage.putExtra("gcm.n.analytics_data", jo4Var.P0());
                            }
                            activity = PendingIntent.getActivity(firebaseMessagingService, atomicInteger.incrementAndGet(), launchIntentForPackage, 1140850688);
                        }
                        i38Var.g = activity;
                        broadcast = !jo4Var.H0("google.c.a.e") ? null : PendingIntent.getBroadcast(firebaseMessagingService, atomicInteger.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(jo4Var.P0())), 1140850688);
                        if (broadcast != null) {
                            notification.deleteIntent = broadcast;
                        }
                        L04 = jo4Var.L0("gcm.n.color");
                        if (!TextUtils.isEmpty(L04)) {
                            try {
                                valueOf = Integer.valueOf(Color.parseColor(L04));
                            } catch (IllegalArgumentException unused) {
                                Log.w("FirebaseMessaging", "Color is invalid: " + L04 + ". Notification will use default color.");
                            }
                            if (valueOf != null) {
                                i38Var.w = valueOf.intValue();
                            }
                            i38Var.f(16, !jo4Var.H0("gcm.n.sticky"));
                            i38Var.t = jo4Var.H0("gcm.n.local_only");
                            L05 = jo4Var.L0("gcm.n.ticker");
                            if (L05 != null) {
                                i38Var.k(L05);
                            }
                            I0 = jo4Var.I0("gcm.n.notification_priority");
                            if (I0 != null) {
                                if (I0.intValue() < -2 || I0.intValue() > 2) {
                                    Log.w("FirebaseMessaging", "notificationPriority is invalid " + I0 + ". Skipping setting notificationPriority.");
                                }
                                if (I0 != null) {
                                    i38Var.j = I0.intValue();
                                }
                                I02 = jo4Var.I0("gcm.n.visibility");
                                if (I02 != null) {
                                    if (I02.intValue() < -1 || I02.intValue() > 1) {
                                        Log.w("NotificationParams", "visibility is invalid: " + I02 + ". Skipping setting visibility.");
                                    }
                                    if (I02 != null) {
                                        i38Var.x = I02.intValue();
                                    }
                                    I03 = jo4Var.I0("gcm.n.notification_count");
                                    if (I03 != null) {
                                        if (I03.intValue() < 0) {
                                            Log.w("FirebaseMessaging", "notificationCount is invalid: " + I03 + ". Skipping setting notificationCount.");
                                        }
                                        if (I03 != null) {
                                            i38Var.i = I03.intValue();
                                        }
                                        L06 = jo4Var.L0("gcm.n.event_time");
                                        if (!TextUtils.isEmpty(L06)) {
                                            try {
                                                valueOf2 = Long.valueOf(Long.parseLong(L06));
                                            } catch (NumberFormatException unused2) {
                                                Log.w("NotificationParams", "Couldn't parse value of " + jo4.T0("gcm.n.event_time") + "(" + L06 + ") into a long");
                                            }
                                            if (valueOf2 != null) {
                                                i38Var.k = true;
                                                notification.when = valueOf2.longValue();
                                            }
                                            J0 = jo4Var.J0("gcm.n.vibrate_timings");
                                            if (J0 != null) {
                                                try {
                                                } catch (NumberFormatException | JSONException unused3) {
                                                    Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + J0 + ". Skipping setting vibrateTimings.");
                                                }
                                                if (J0.length() <= 1) {
                                                    throw new JSONException("vibrateTimings have invalid length");
                                                }
                                                int length = J0.length();
                                                jArr = new long[length];
                                                for (int i4 = 0; i4 < length; i4++) {
                                                    jArr[i4] = J0.optLong(i4);
                                                }
                                                if (jArr != null) {
                                                    notification.vibrate = jArr;
                                                }
                                                J02 = jo4Var.J0("gcm.n.light_settings");
                                                if (J02 != null) {
                                                    int[] iArr2 = new int[3];
                                                    try {
                                                    } catch (IllegalArgumentException e2) {
                                                        Log.w("NotificationParams", "LightSettings is invalid: " + J02 + ". " + e2.getMessage() + ". Skipping setting LightSettings");
                                                    } catch (JSONException unused4) {
                                                        Log.w("NotificationParams", "LightSettings is invalid: " + J02 + ". Skipping setting LightSettings");
                                                    }
                                                    if (J02.length() != 3) {
                                                        throw new JSONException("lightSettings don't have all three fields");
                                                    }
                                                    int parseColor = Color.parseColor(J02.optString(0));
                                                    if (parseColor == -16777216) {
                                                        throw new IllegalArgumentException("Transparent color is invalid");
                                                    }
                                                    iArr2[0] = parseColor;
                                                    iArr2[1] = J02.optInt(1);
                                                    iArr2[2] = J02.optInt(2);
                                                    iArr = iArr2;
                                                    if (iArr != null) {
                                                        int i5 = iArr[0];
                                                        int i6 = iArr[1];
                                                        int i7 = iArr[2];
                                                        notification.ledARGB = i5;
                                                        notification.ledOnMS = i6;
                                                        notification.ledOffMS = i7;
                                                        if (i6 != 0 && i7 != 0) {
                                                            i3 = 1;
                                                        }
                                                        notification.flags = (notification.flags & (-2)) | i3;
                                                    }
                                                    boolean H0 = jo4Var.H0("gcm.n.default_sound");
                                                    boolean z = H0;
                                                    if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                                                        z = (H0 ? 1 : 0) | 2;
                                                    }
                                                    r0 = z;
                                                    if (jo4Var.H0("gcm.n.default_light_settings")) {
                                                        r0 = (z ? 1 : 0) | 4;
                                                    }
                                                    notification.defaults = r0;
                                                    if ((r0 & 4) != 0) {
                                                        notification.flags |= 1;
                                                    }
                                                    L07 = jo4Var.L0("gcm.n.tag");
                                                    if (TextUtils.isEmpty(L07)) {
                                                        L07 = "FCM-Notification:" + SystemClock.uptimeMillis();
                                                    }
                                                    return new la7(i38Var, L07, (byte) 15);
                                                }
                                                iArr = null;
                                                if (iArr != null) {
                                                }
                                                boolean H02 = jo4Var.H0("gcm.n.default_sound");
                                                boolean z2 = H02;
                                                if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                                                }
                                                r0 = z2;
                                                if (jo4Var.H0("gcm.n.default_light_settings")) {
                                                }
                                                notification.defaults = r0;
                                                if ((r0 & 4) != 0) {
                                                }
                                                L07 = jo4Var.L0("gcm.n.tag");
                                                if (TextUtils.isEmpty(L07)) {
                                                }
                                                return new la7(i38Var, L07, (byte) 15);
                                            }
                                            jArr = null;
                                            if (jArr != null) {
                                            }
                                            J02 = jo4Var.J0("gcm.n.light_settings");
                                            if (J02 != null) {
                                            }
                                            iArr = null;
                                            if (iArr != null) {
                                            }
                                            boolean H022 = jo4Var.H0("gcm.n.default_sound");
                                            boolean z22 = H022;
                                            if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                                            }
                                            r0 = z22;
                                            if (jo4Var.H0("gcm.n.default_light_settings")) {
                                            }
                                            notification.defaults = r0;
                                            if ((r0 & 4) != 0) {
                                            }
                                            L07 = jo4Var.L0("gcm.n.tag");
                                            if (TextUtils.isEmpty(L07)) {
                                            }
                                            return new la7(i38Var, L07, (byte) 15);
                                        }
                                        valueOf2 = null;
                                        if (valueOf2 != null) {
                                        }
                                        J0 = jo4Var.J0("gcm.n.vibrate_timings");
                                        if (J0 != null) {
                                        }
                                        jArr = null;
                                        if (jArr != null) {
                                        }
                                        J02 = jo4Var.J0("gcm.n.light_settings");
                                        if (J02 != null) {
                                        }
                                        iArr = null;
                                        if (iArr != null) {
                                        }
                                        boolean H0222 = jo4Var.H0("gcm.n.default_sound");
                                        boolean z222 = H0222;
                                        if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                                        }
                                        r0 = z222;
                                        if (jo4Var.H0("gcm.n.default_light_settings")) {
                                        }
                                        notification.defaults = r0;
                                        if ((r0 & 4) != 0) {
                                        }
                                        L07 = jo4Var.L0("gcm.n.tag");
                                        if (TextUtils.isEmpty(L07)) {
                                        }
                                        return new la7(i38Var, L07, (byte) 15);
                                    }
                                    I03 = null;
                                    if (I03 != null) {
                                    }
                                    L06 = jo4Var.L0("gcm.n.event_time");
                                    if (!TextUtils.isEmpty(L06)) {
                                    }
                                    valueOf2 = null;
                                    if (valueOf2 != null) {
                                    }
                                    J0 = jo4Var.J0("gcm.n.vibrate_timings");
                                    if (J0 != null) {
                                    }
                                    jArr = null;
                                    if (jArr != null) {
                                    }
                                    J02 = jo4Var.J0("gcm.n.light_settings");
                                    if (J02 != null) {
                                    }
                                    iArr = null;
                                    if (iArr != null) {
                                    }
                                    boolean H02222 = jo4Var.H0("gcm.n.default_sound");
                                    boolean z2222 = H02222;
                                    if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                                    }
                                    r0 = z2222;
                                    if (jo4Var.H0("gcm.n.default_light_settings")) {
                                    }
                                    notification.defaults = r0;
                                    if ((r0 & 4) != 0) {
                                    }
                                    L07 = jo4Var.L0("gcm.n.tag");
                                    if (TextUtils.isEmpty(L07)) {
                                    }
                                    return new la7(i38Var, L07, (byte) 15);
                                }
                                I02 = null;
                                if (I02 != null) {
                                }
                                I03 = jo4Var.I0("gcm.n.notification_count");
                                if (I03 != null) {
                                }
                                I03 = null;
                                if (I03 != null) {
                                }
                                L06 = jo4Var.L0("gcm.n.event_time");
                                if (!TextUtils.isEmpty(L06)) {
                                }
                                valueOf2 = null;
                                if (valueOf2 != null) {
                                }
                                J0 = jo4Var.J0("gcm.n.vibrate_timings");
                                if (J0 != null) {
                                }
                                jArr = null;
                                if (jArr != null) {
                                }
                                J02 = jo4Var.J0("gcm.n.light_settings");
                                if (J02 != null) {
                                }
                                iArr = null;
                                if (iArr != null) {
                                }
                                boolean H022222 = jo4Var.H0("gcm.n.default_sound");
                                boolean z22222 = H022222;
                                if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                                }
                                r0 = z22222;
                                if (jo4Var.H0("gcm.n.default_light_settings")) {
                                }
                                notification.defaults = r0;
                                if ((r0 & 4) != 0) {
                                }
                                L07 = jo4Var.L0("gcm.n.tag");
                                if (TextUtils.isEmpty(L07)) {
                                }
                                return new la7(i38Var, L07, (byte) 15);
                            }
                            I0 = null;
                            if (I0 != null) {
                            }
                            I02 = jo4Var.I0("gcm.n.visibility");
                            if (I02 != null) {
                            }
                            I02 = null;
                            if (I02 != null) {
                            }
                            I03 = jo4Var.I0("gcm.n.notification_count");
                            if (I03 != null) {
                            }
                            I03 = null;
                            if (I03 != null) {
                            }
                            L06 = jo4Var.L0("gcm.n.event_time");
                            if (!TextUtils.isEmpty(L06)) {
                            }
                            valueOf2 = null;
                            if (valueOf2 != null) {
                            }
                            J0 = jo4Var.J0("gcm.n.vibrate_timings");
                            if (J0 != null) {
                            }
                            jArr = null;
                            if (jArr != null) {
                            }
                            J02 = jo4Var.J0("gcm.n.light_settings");
                            if (J02 != null) {
                            }
                            iArr = null;
                            if (iArr != null) {
                            }
                            boolean H0222222 = jo4Var.H0("gcm.n.default_sound");
                            boolean z222222 = H0222222;
                            if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                            }
                            r0 = z222222;
                            if (jo4Var.H0("gcm.n.default_light_settings")) {
                            }
                            notification.defaults = r0;
                            if ((r0 & 4) != 0) {
                            }
                            L07 = jo4Var.L0("gcm.n.tag");
                            if (TextUtils.isEmpty(L07)) {
                            }
                            return new la7(i38Var, L07, (byte) 15);
                        }
                        i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                        if (i2 != 0) {
                            try {
                                valueOf = Integer.valueOf(firebaseMessagingService.getColor(i2));
                            } catch (Resources.NotFoundException unused5) {
                                Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                            }
                            if (valueOf != null) {
                            }
                            i38Var.f(16, !jo4Var.H0("gcm.n.sticky"));
                            i38Var.t = jo4Var.H0("gcm.n.local_only");
                            L05 = jo4Var.L0("gcm.n.ticker");
                            if (L05 != null) {
                            }
                            I0 = jo4Var.I0("gcm.n.notification_priority");
                            if (I0 != null) {
                            }
                            I0 = null;
                            if (I0 != null) {
                            }
                            I02 = jo4Var.I0("gcm.n.visibility");
                            if (I02 != null) {
                            }
                            I02 = null;
                            if (I02 != null) {
                            }
                            I03 = jo4Var.I0("gcm.n.notification_count");
                            if (I03 != null) {
                            }
                            I03 = null;
                            if (I03 != null) {
                            }
                            L06 = jo4Var.L0("gcm.n.event_time");
                            if (!TextUtils.isEmpty(L06)) {
                            }
                            valueOf2 = null;
                            if (valueOf2 != null) {
                            }
                            J0 = jo4Var.J0("gcm.n.vibrate_timings");
                            if (J0 != null) {
                            }
                            jArr = null;
                            if (jArr != null) {
                            }
                            J02 = jo4Var.J0("gcm.n.light_settings");
                            if (J02 != null) {
                            }
                            iArr = null;
                            if (iArr != null) {
                            }
                            boolean H02222222 = jo4Var.H0("gcm.n.default_sound");
                            boolean z2222222 = H02222222;
                            if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                            }
                            r0 = z2222222;
                            if (jo4Var.H0("gcm.n.default_light_settings")) {
                            }
                            notification.defaults = r0;
                            if ((r0 & 4) != 0) {
                            }
                            L07 = jo4Var.L0("gcm.n.tag");
                            if (TextUtils.isEmpty(L07)) {
                            }
                            return new la7(i38Var, L07, (byte) 15);
                        }
                        valueOf = null;
                        if (valueOf != null) {
                        }
                        i38Var.f(16, !jo4Var.H0("gcm.n.sticky"));
                        i38Var.t = jo4Var.H0("gcm.n.local_only");
                        L05 = jo4Var.L0("gcm.n.ticker");
                        if (L05 != null) {
                        }
                        I0 = jo4Var.I0("gcm.n.notification_priority");
                        if (I0 != null) {
                        }
                        I0 = null;
                        if (I0 != null) {
                        }
                        I02 = jo4Var.I0("gcm.n.visibility");
                        if (I02 != null) {
                        }
                        I02 = null;
                        if (I02 != null) {
                        }
                        I03 = jo4Var.I0("gcm.n.notification_count");
                        if (I03 != null) {
                        }
                        I03 = null;
                        if (I03 != null) {
                        }
                        L06 = jo4Var.L0("gcm.n.event_time");
                        if (!TextUtils.isEmpty(L06)) {
                        }
                        valueOf2 = null;
                        if (valueOf2 != null) {
                        }
                        J0 = jo4Var.J0("gcm.n.vibrate_timings");
                        if (J0 != null) {
                        }
                        jArr = null;
                        if (jArr != null) {
                        }
                        J02 = jo4Var.J0("gcm.n.light_settings");
                        if (J02 != null) {
                        }
                        iArr = null;
                        if (iArr != null) {
                        }
                        boolean H022222222 = jo4Var.H0("gcm.n.default_sound");
                        boolean z22222222 = H022222222;
                        if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                        }
                        r0 = z22222222;
                        if (jo4Var.H0("gcm.n.default_light_settings")) {
                        }
                        notification.defaults = r0;
                        if ((r0 & 4) != 0) {
                        }
                        L07 = jo4Var.L0("gcm.n.tag");
                        if (TextUtils.isEmpty(L07)) {
                        }
                        return new la7(i38Var, L07, (byte) 15);
                    }
                    i = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                    if (i != 0 || !b(resources, i)) {
                        i = packageManager.getApplicationInfo(packageName, 0).icon;
                    }
                    if (i != 0 || !b(resources, i)) {
                        i = 17301651;
                    }
                    Notification notification2 = i38Var.F;
                    notification2.icon = i;
                    L02 = jo4Var.L0("gcm.n.sound2");
                    if (TextUtils.isEmpty(L02)) {
                    }
                    if (TextUtils.isEmpty(L02)) {
                    }
                    if (defaultUri != null) {
                    }
                    L03 = jo4Var.L0("gcm.n.click_action");
                    if (TextUtils.isEmpty(L03)) {
                    }
                    AtomicInteger atomicInteger2 = a;
                    if (launchIntentForPackage == null) {
                    }
                    i38Var.g = activity;
                    if (!jo4Var.H0("google.c.a.e")) {
                    }
                    if (broadcast != null) {
                    }
                    L04 = jo4Var.L0("gcm.n.color");
                    if (!TextUtils.isEmpty(L04)) {
                    }
                    i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i2 != 0) {
                    }
                    valueOf = null;
                    if (valueOf != null) {
                    }
                    i38Var.f(16, !jo4Var.H0("gcm.n.sticky"));
                    i38Var.t = jo4Var.H0("gcm.n.local_only");
                    L05 = jo4Var.L0("gcm.n.ticker");
                    if (L05 != null) {
                    }
                    I0 = jo4Var.I0("gcm.n.notification_priority");
                    if (I0 != null) {
                    }
                    I0 = null;
                    if (I0 != null) {
                    }
                    I02 = jo4Var.I0("gcm.n.visibility");
                    if (I02 != null) {
                    }
                    I02 = null;
                    if (I02 != null) {
                    }
                    I03 = jo4Var.I0("gcm.n.notification_count");
                    if (I03 != null) {
                    }
                    I03 = null;
                    if (I03 != null) {
                    }
                    L06 = jo4Var.L0("gcm.n.event_time");
                    if (!TextUtils.isEmpty(L06)) {
                    }
                    valueOf2 = null;
                    if (valueOf2 != null) {
                    }
                    J0 = jo4Var.J0("gcm.n.vibrate_timings");
                    if (J0 != null) {
                    }
                    jArr = null;
                    if (jArr != null) {
                    }
                    J02 = jo4Var.J0("gcm.n.light_settings");
                    if (J02 != null) {
                    }
                    iArr = null;
                    if (iArr != null) {
                    }
                    boolean H0222222222 = jo4Var.H0("gcm.n.default_sound");
                    boolean z222222222 = H0222222222;
                    if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                    }
                    r0 = z222222222;
                    if (jo4Var.H0("gcm.n.default_light_settings")) {
                    }
                    notification2.defaults = r0;
                    if ((r0 & 4) != 0) {
                    }
                    L07 = jo4Var.L0("gcm.n.tag");
                    if (TextUtils.isEmpty(L07)) {
                    }
                    return new la7(i38Var, L07, (byte) 15);
                }
                L08 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                if (!TextUtils.isEmpty(L08)) {
                    if (notificationManager.getNotificationChannel(L08) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    packageName = firebaseMessagingService.getPackageName();
                    Resources resources2 = firebaseMessagingService.getResources();
                    packageManager = firebaseMessagingService.getPackageManager();
                    i38 i38Var2 = new i38(firebaseMessagingService, L08);
                    K0 = jo4Var.K0(resources2, packageName, "gcm.n.title");
                    if (!TextUtils.isEmpty(K0)) {
                    }
                    K02 = jo4Var.K0(resources2, packageName, "gcm.n.body");
                    if (!TextUtils.isEmpty(K02)) {
                    }
                    L0 = jo4Var.L0("gcm.n.icon");
                    if (!TextUtils.isEmpty(L0)) {
                    }
                    i = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                    if (i != 0) {
                    }
                    i = packageManager.getApplicationInfo(packageName, 0).icon;
                    if (i != 0) {
                    }
                    i = 17301651;
                    Notification notification22 = i38Var2.F;
                    notification22.icon = i;
                    L02 = jo4Var.L0("gcm.n.sound2");
                    if (TextUtils.isEmpty(L02)) {
                    }
                    if (TextUtils.isEmpty(L02)) {
                    }
                    if (defaultUri != null) {
                    }
                    L03 = jo4Var.L0("gcm.n.click_action");
                    if (TextUtils.isEmpty(L03)) {
                    }
                    AtomicInteger atomicInteger22 = a;
                    if (launchIntentForPackage == null) {
                    }
                    i38Var2.g = activity;
                    if (!jo4Var.H0("google.c.a.e")) {
                    }
                    if (broadcast != null) {
                    }
                    L04 = jo4Var.L0("gcm.n.color");
                    if (!TextUtils.isEmpty(L04)) {
                    }
                    i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i2 != 0) {
                    }
                    valueOf = null;
                    if (valueOf != null) {
                    }
                    i38Var2.f(16, !jo4Var.H0("gcm.n.sticky"));
                    i38Var2.t = jo4Var.H0("gcm.n.local_only");
                    L05 = jo4Var.L0("gcm.n.ticker");
                    if (L05 != null) {
                    }
                    I0 = jo4Var.I0("gcm.n.notification_priority");
                    if (I0 != null) {
                    }
                    I0 = null;
                    if (I0 != null) {
                    }
                    I02 = jo4Var.I0("gcm.n.visibility");
                    if (I02 != null) {
                    }
                    I02 = null;
                    if (I02 != null) {
                    }
                    I03 = jo4Var.I0("gcm.n.notification_count");
                    if (I03 != null) {
                    }
                    I03 = null;
                    if (I03 != null) {
                    }
                    L06 = jo4Var.L0("gcm.n.event_time");
                    if (!TextUtils.isEmpty(L06)) {
                    }
                    valueOf2 = null;
                    if (valueOf2 != null) {
                    }
                    J0 = jo4Var.J0("gcm.n.vibrate_timings");
                    if (J0 != null) {
                    }
                    jArr = null;
                    if (jArr != null) {
                    }
                    J02 = jo4Var.J0("gcm.n.light_settings");
                    if (J02 != null) {
                    }
                    iArr = null;
                    if (iArr != null) {
                    }
                    boolean H02222222222 = jo4Var.H0("gcm.n.default_sound");
                    boolean z2222222222 = H02222222222;
                    if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                    }
                    r0 = z2222222222;
                    if (jo4Var.H0("gcm.n.default_light_settings")) {
                    }
                    notification22.defaults = r0;
                    if ((r0 & 4) != 0) {
                    }
                    L07 = jo4Var.L0("gcm.n.tag");
                    if (TextUtils.isEmpty(L07)) {
                    }
                    return new la7(i38Var2, L07, (byte) 15);
                }
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                L08 = "fcm_fallback_notification_channel";
                if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                    int identifier = firebaseMessagingService.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService.getPackageName());
                    if (identifier == 0) {
                        Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                        string = "Misc";
                    } else {
                        string = firebaseMessagingService.getString(identifier);
                    }
                    notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                }
                packageName = firebaseMessagingService.getPackageName();
                Resources resources22 = firebaseMessagingService.getResources();
                packageManager = firebaseMessagingService.getPackageManager();
                i38 i38Var22 = new i38(firebaseMessagingService, L08);
                K0 = jo4Var.K0(resources22, packageName, "gcm.n.title");
                if (!TextUtils.isEmpty(K0)) {
                }
                K02 = jo4Var.K0(resources22, packageName, "gcm.n.body");
                if (!TextUtils.isEmpty(K02)) {
                }
                L0 = jo4Var.L0("gcm.n.icon");
                if (!TextUtils.isEmpty(L0)) {
                }
                i = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                if (i != 0) {
                }
                i = packageManager.getApplicationInfo(packageName, 0).icon;
                if (i != 0) {
                }
                i = 17301651;
                Notification notification222 = i38Var22.F;
                notification222.icon = i;
                L02 = jo4Var.L0("gcm.n.sound2");
                if (TextUtils.isEmpty(L02)) {
                }
                if (TextUtils.isEmpty(L02)) {
                }
                if (defaultUri != null) {
                }
                L03 = jo4Var.L0("gcm.n.click_action");
                if (TextUtils.isEmpty(L03)) {
                }
                AtomicInteger atomicInteger222 = a;
                if (launchIntentForPackage == null) {
                }
                i38Var22.g = activity;
                if (!jo4Var.H0("google.c.a.e")) {
                }
                if (broadcast != null) {
                }
                L04 = jo4Var.L0("gcm.n.color");
                if (!TextUtils.isEmpty(L04)) {
                }
                i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i2 != 0) {
                }
                valueOf = null;
                if (valueOf != null) {
                }
                i38Var22.f(16, !jo4Var.H0("gcm.n.sticky"));
                i38Var22.t = jo4Var.H0("gcm.n.local_only");
                L05 = jo4Var.L0("gcm.n.ticker");
                if (L05 != null) {
                }
                I0 = jo4Var.I0("gcm.n.notification_priority");
                if (I0 != null) {
                }
                I0 = null;
                if (I0 != null) {
                }
                I02 = jo4Var.I0("gcm.n.visibility");
                if (I02 != null) {
                }
                I02 = null;
                if (I02 != null) {
                }
                I03 = jo4Var.I0("gcm.n.notification_count");
                if (I03 != null) {
                }
                I03 = null;
                if (I03 != null) {
                }
                L06 = jo4Var.L0("gcm.n.event_time");
                if (!TextUtils.isEmpty(L06)) {
                }
                valueOf2 = null;
                if (valueOf2 != null) {
                }
                J0 = jo4Var.J0("gcm.n.vibrate_timings");
                if (J0 != null) {
                }
                jArr = null;
                if (jArr != null) {
                }
                J02 = jo4Var.J0("gcm.n.light_settings");
                if (J02 != null) {
                }
                iArr = null;
                if (iArr != null) {
                }
                boolean H022222222222 = jo4Var.H0("gcm.n.default_sound");
                boolean z22222222222 = H022222222222;
                if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
                }
                r0 = z22222222222;
                if (jo4Var.H0("gcm.n.default_light_settings")) {
                }
                notification222.defaults = r0;
                if ((r0 & 4) != 0) {
                }
                L07 = jo4Var.L0("gcm.n.tag");
                if (TextUtils.isEmpty(L07)) {
                }
                return new la7(i38Var22, L07, (byte) 15);
            }
        }
        L08 = null;
        packageName = firebaseMessagingService.getPackageName();
        Resources resources222 = firebaseMessagingService.getResources();
        packageManager = firebaseMessagingService.getPackageManager();
        i38 i38Var222 = new i38(firebaseMessagingService, L08);
        K0 = jo4Var.K0(resources222, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(K0)) {
        }
        K02 = jo4Var.K0(resources222, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(K02)) {
        }
        L0 = jo4Var.L0("gcm.n.icon");
        if (!TextUtils.isEmpty(L0)) {
        }
        i = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i != 0) {
        }
        i = packageManager.getApplicationInfo(packageName, 0).icon;
        if (i != 0) {
        }
        i = 17301651;
        Notification notification2222 = i38Var222.F;
        notification2222.icon = i;
        L02 = jo4Var.L0("gcm.n.sound2");
        if (TextUtils.isEmpty(L02)) {
        }
        if (TextUtils.isEmpty(L02)) {
        }
        if (defaultUri != null) {
        }
        L03 = jo4Var.L0("gcm.n.click_action");
        if (TextUtils.isEmpty(L03)) {
        }
        AtomicInteger atomicInteger2222 = a;
        if (launchIntentForPackage == null) {
        }
        i38Var222.g = activity;
        if (!jo4Var.H0("google.c.a.e")) {
        }
        if (broadcast != null) {
        }
        L04 = jo4Var.L0("gcm.n.color");
        if (!TextUtils.isEmpty(L04)) {
        }
        i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i2 != 0) {
        }
        valueOf = null;
        if (valueOf != null) {
        }
        i38Var222.f(16, !jo4Var.H0("gcm.n.sticky"));
        i38Var222.t = jo4Var.H0("gcm.n.local_only");
        L05 = jo4Var.L0("gcm.n.ticker");
        if (L05 != null) {
        }
        I0 = jo4Var.I0("gcm.n.notification_priority");
        if (I0 != null) {
        }
        I0 = null;
        if (I0 != null) {
        }
        I02 = jo4Var.I0("gcm.n.visibility");
        if (I02 != null) {
        }
        I02 = null;
        if (I02 != null) {
        }
        I03 = jo4Var.I0("gcm.n.notification_count");
        if (I03 != null) {
        }
        I03 = null;
        if (I03 != null) {
        }
        L06 = jo4Var.L0("gcm.n.event_time");
        if (!TextUtils.isEmpty(L06)) {
        }
        valueOf2 = null;
        if (valueOf2 != null) {
        }
        J0 = jo4Var.J0("gcm.n.vibrate_timings");
        if (J0 != null) {
        }
        jArr = null;
        if (jArr != null) {
        }
        J02 = jo4Var.J0("gcm.n.light_settings");
        if (J02 != null) {
        }
        iArr = null;
        if (iArr != null) {
        }
        boolean H0222222222222 = jo4Var.H0("gcm.n.default_sound");
        boolean z222222222222 = H0222222222222;
        if (jo4Var.H0("gcm.n.default_vibrate_timings")) {
        }
        r0 = z222222222222;
        if (jo4Var.H0("gcm.n.default_light_settings")) {
        }
        notification2222.defaults = r0;
        if ((r0 & 4) != 0) {
        }
        L07 = jo4Var.L0("gcm.n.tag");
        if (TextUtils.isEmpty(L07)) {
        }
        return new la7(i38Var222, L07, (byte) 15);
    }

    public static boolean b(Resources resources, int i) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(resources.getDrawable(i, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i + ", treating it as an invalid icon");
            return false;
        }
    }
}
