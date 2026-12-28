// default package

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class yhf {
    public static long a;

    public static boolean a(odc odcVar) {
        xic xicVar = odcVar.reason;
        if (!(xicVar instanceof yic) && !(xicVar instanceof bjc)) {
            Iterator<String> it = gj7.w1(b6f.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
            while (it.hasNext()) {
                String[] split = it.next().split(" ");
                if (split.length >= 2) {
                    if (split[0].equals(odcVar.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final qzc qzcVar, final tub tubVar, final String str, final p5c p5cVar, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final j5 j5Var, boolean z5, boolean z6, boolean z7) {
        ne2 i1;
        vub P0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        vub P02;
        cic cicVar;
        if (activity != null) {
            if (qzcVar == null && tubVar == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (tubVar != null ? yv7.d3 : 2000)) {
                if (z5 && tubVar != null && !z4 && (P02 = gj7.w1(j5Var.a).P0(tubVar.id)) != null && (cicVar = P02.groupcall_default_join_as) != null) {
                    final p5c n1 = gj7.w1(j5Var.a).n1(xa7.G1(cicVar));
                    y26.z0(activity, -tubVar.id, j5Var, new ol7() { // from class: rhf
                        @Override // ol7
                        public final void n(boolean z8) {
                            String str2 = str;
                            Activity activity2 = activity;
                            tub tubVar2 = tubVar;
                            qzc qzcVar2 = qzcVar;
                            p5c p5cVar2 = n1;
                            boolean z9 = z2;
                            boolean z10 = z3;
                            e eVar2 = eVar;
                            j5 j5Var2 = j5Var;
                            if (z8 || str2 == null) {
                                yhf.b(qzcVar2, tubVar2, str2, p5cVar2, !z8, z9, z10, false, activity2, eVar2, j5Var2, false, false, false);
                                return;
                            }
                            whf whfVar = new whf(activity2, tubVar2, qzcVar2, tubVar2, str2, p5cVar2, z9, z10, activity2, eVar2, j5Var2);
                            if (eVar2 != null) {
                                eVar2.showDialog(whfVar);
                            }
                        }
                    });
                    return;
                }
                if (z5 && tubVar != null) {
                    y26.A0(activity, -tubVar.id, j5Var, eVar, !z4 ? 1 : 0, null, new phf(z4, activity, j5Var, tubVar, str, qzcVar, z2, z3, eVar));
                    return;
                }
                if (z6 && !z && (p5cVar instanceof z5c) && tubVar != null && (tL_chatAdminRights = tubVar.admin_rights) != null && tL_chatAdminRights.anonymous && (!pe2.T(tubVar) || tubVar.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ki6.M0(pe2.W(tubVar) ? 2131742892 : 2131742751, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(pe2.W(tubVar) ? 2131742922 : 2131742814, null);
                    alertDialog$Builder.j(ki6.M0(2131742887, null), new re() { // from class: shf
                        @Override // re
                        public final void u(ze zeVar2, int i) {
                            yhf.b(qzc.this, tubVar, str, p5cVar, false, z2, z3, z4, activity, eVar, j5Var, false, false, false);
                        }
                    });
                    vs8.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                if (tubVar != null && p5cVar != null && (P0 = gj7.w1(j5Var.a).P0(tubVar.id)) != null) {
                    if (p5cVar instanceof z5c) {
                        tic ticVar = new tic();
                        P0.groupcall_default_join_as = ticVar;
                        ticVar.user_id = p5cVar.user_id;
                    } else if (p5cVar instanceof v5c) {
                        ric ricVar = new ric();
                        P0.groupcall_default_join_as = ricVar;
                        ricVar.chat_id = p5cVar.chat_id;
                    } else if (p5cVar instanceof r5c) {
                        pic picVar = new pic();
                        P0.groupcall_default_join_as = picVar;
                        picVar.channel_id = p5cVar.channel_id;
                    }
                    boolean z8 = P0 instanceof qvb;
                    int i = P0.flags;
                    if (z8) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                }
                if (tubVar != null && !z4 && (i1 = gj7.w1(j5Var.a).i1(tubVar.id, false, null)) != null && i1.k()) {
                    mg5.O0((LaunchActivity) activity, j5Var, tubVar, p5cVar, z, str);
                    return;
                }
                a = SystemClock.elapsedRealtime();
                Intent intent = new Intent(activity, (Class<?>) VoIPService.class);
                if (qzcVar != null) {
                    intent.putExtra("user_id", qzcVar.id);
                } else {
                    intent.putExtra("chat_id", tubVar.id);
                    intent.putExtra("createGroupCall", z4);
                    intent.putExtra("hasFewPeers", z);
                    intent.putExtra("isRtmpStream", z7);
                    intent.putExtra("hash", str);
                    if (p5cVar != null) {
                        intent.putExtra("peerChannelId", p5cVar.channel_id);
                        intent.putExtra("peerChatId", p5cVar.chat_id);
                        intent.putExtra("peerUserId", p5cVar.user_id);
                        intent.putExtra("peerAccessHash", p5cVar.access_hash);
                    }
                }
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", true);
                intent.putExtra("video_call", z2);
                intent.putExtra("can_video_call", z3);
                intent.putExtra("account", b6f.w0);
                try {
                    activity.startService(intent);
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
            }
        }
    }

    public static int c() {
        boolean z = au3.q(0).N.f;
        boolean z2 = au3.q(0).O.f;
        boolean z3 = au3.q(0).P.f;
        if (z || z2 || z3) {
            if (z && !z2 && !z3) {
                return 3;
            }
            if (z && z2 && !z3) {
                return 1;
            }
            if (z && z2 && z3) {
                return 2;
            }
            if (y21.a) {
                tg4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
            }
        }
        return 0;
    }

    public static String d(String str) {
        Calendar calendar = Calendar.getInstance();
        return new File(a.b.getExternalFilesDir(null), String.format(Locale.US, "logs/%02d_%02d_%04d_%02d_%02d_%02d_%s.txt", Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)), str)).getAbsolutePath();
    }

    public static String e(String str) {
        File file = new File(a.b.getCacheDir(), "voip_logs");
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean z = y21.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(qzc qzcVar, tub tubVar, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, j5 j5Var) {
        j5 j5Var2;
        char c;
        long j;
        String str2;
        int i;
        if (activity != null) {
            if (qzcVar == null && tubVar == null) {
                return;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null) {
                if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    b(qzcVar, tubVar, str, null, false, z, z2, z3, activity, eVar, j5Var, bool != null ? bool.booleanValue() : true, true, false);
                    return;
                }
                return;
            }
            long j2 = qzcVar != null ? qzcVar.id : -tubVar.id;
            long callerId = sharedInstance.getCallerId();
            if (callerId == j2) {
                j5Var2 = j5Var;
                if (sharedInstance.getAccount() == j5Var2.a) {
                    if (qzcVar != null || !(activity instanceof LaunchActivity)) {
                        activity.startActivity(new Intent(activity, (Class<?>) LaunchActivity.class).setAction(qzcVar != null ? "voip" : "voip_chat"));
                        return;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        sharedInstance.setGroupCallHash(str);
                    }
                    mg5.O0((LaunchActivity) activity, j5.a(b6f.w0), null, null, false, null);
                    return;
                }
            } else {
                j5Var2 = j5Var;
            }
            if (sharedInstance.isConference()) {
                StringBuilder sb = new StringBuilder();
                c = 1;
                if (sharedInstance.groupCall != null) {
                    int account = sharedInstance.getAccount();
                    int i2 = 0;
                    int i3 = 0;
                    j = 0;
                    while (i2 < sharedInstance.groupCall.d.m()) {
                        int i4 = i2;
                        long n = fj3.n(((d1c) sharedInstance.groupCall.d.n(i2)).peer);
                        if (n != b6f.h(account).e()) {
                            i3++;
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(fj3.r(account, n));
                            if (i3 >= 2) {
                                break;
                            }
                        }
                        i2 = i4 + 1;
                    }
                    if (i3 < sharedInstance.groupCall.d.m() - 1) {
                        sb.append(ki6.G((sharedInstance.groupCall.d.m() - 1) - i3, "AndOther", new Object[0]));
                    }
                } else {
                    j = 0;
                }
                i = j2 > j ? 2131742712 : 2131742711;
                str2 = sb.toString();
            } else {
                c = 1;
                j = 0;
                if (callerId > 0) {
                    qzc user = sharedInstance.getUser();
                    str2 = hx2.m(0, user.first_name, user.last_name);
                    i = j2 > 0 ? 2131742718 : 2131742717;
                } else {
                    str2 = sharedInstance.getChat().title;
                    i = j2 > 0 ? 2131742714 : 2131742715;
                }
            }
            String m = qzcVar != null ? hx2.m(0, qzcVar.first_name, qzcVar.last_name) : tubVar.title;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = ki6.M0(callerId < j ? 2131742713 : 2131742716, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            Object[] objArr = new Object[2];
            objArr[0] = str2;
            objArr[c] = m;
            zeVar.X = nm.X2(ki6.a0(null, null, i, objArr));
            alertDialog$Builder.j(ki6.M0(2131747396, null), new phf(qzcVar, tubVar, str, z, z2, z3, activity, eVar, j5Var2));
            vs8.z(null, 2131752532, alertDialog$Builder, null);
        }
    }

    public static void g(Activity activity, int i, h4c h4cVar, boolean z, a1c a1cVar, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new ca5(activity, i, h4cVar, z, a1cVar, hashSet));
            return;
        }
        a = SystemClock.elapsedRealtime();
        Intent intent = new Intent(activity, (Class<?>) VoIPService.class);
        intent.putExtra("chat_id", 0L);
        int i2 = 0;
        intent.putExtra("createGroupCall", false);
        intent.putExtra("hasFewPeers", false);
        intent.putExtra("isRtmpStream", false);
        intent.putExtra("hash", (String) null);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", true);
        intent.putExtra("video_call", false);
        SerializedData serializedData = new SerializedData(h4cVar.getObjectSize());
        h4cVar.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (a1cVar != null) {
            SerializedData serializedData2 = new SerializedData(a1cVar.getObjectSize());
            a1cVar.serializeToStream(serializedData2);
            intent.putExtra("joinConferenceCall", serializedData2.toByteArray());
        }
        if (hashSet != null) {
            long[] jArr = new long[hashSet.size()];
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                jArr[i2] = ((Long) it.next()).longValue();
                i2++;
            }
            intent.putExtra("inviteUsers", jArr);
        }
        intent.putExtra("account", i);
        intent.putExtra("video_call", z);
        intent.putExtra("can_video_call", true);
        try {
            activity.startService(intent);
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z = i == 102;
        if (!activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") || (z && !activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            SpannableStringBuilder X2 = nm.X2(ki6.M0(z ? 2131742729 : 2131742728, null));
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = X2;
            alertDialog$Builder.j(ki6.M0(2131745051, null), new hg(activity, (byte) 4));
            alertDialog$Builder.g(ki6.M0(2131751695, null), null);
            zeVar.setOnDismissListener(new dg(runnable, (byte) 3));
            int i2 = z ? R.raw.permission_request_camera : R.raw.permission_request_microphone;
            int i3 = aje.F5;
            alertDialog$Builder.l(i2, 72, aje.v0(null, i3, false), null);
            alertDialog$Builder.m(i3, null);
            alertDialog$Builder.o();
        }
    }

    public static void i(Activity activity) {
        final SharedPreferences g1 = gj7.g1();
        final byte b = 1;
        LinearLayout m = rh4.m(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        cke.X(textView, aje.d5, null);
        m.addView(textView, nqh.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final xfe xfeVar = new xfe(activity);
        final byte b2 = 0;
        xfeVar.f("Force TCP", g1.getBoolean("dbg_force_tcp_in_calls", false), false);
        xfeVar.setOnClickListener(new View.OnClickListener() { // from class: thf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                xfe xfeVar2 = xfeVar;
                SharedPreferences sharedPreferences = g1;
                switch (b3) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        xfeVar2.setChecked(z2);
                        break;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        xfeVar2.setChecked(z4);
                        break;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        xfeVar2.setChecked(z6);
                        break;
                }
            }
        });
        m.addView(xfeVar);
        if (y21.a) {
            final xfe xfeVar2 = new xfe(activity);
            xfeVar2.f("Dump detailed stats", g1.getBoolean("dbg_dump_call_stats", false), false);
            xfeVar2.setOnClickListener(new View.OnClickListener() { // from class: thf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    xfe xfeVar22 = xfeVar2;
                    SharedPreferences sharedPreferences = g1;
                    switch (b3) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            xfeVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            xfeVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            xfeVar22.setChecked(z6);
                            break;
                    }
                }
            });
            m.addView(xfeVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final xfe xfeVar3 = new xfe(activity);
            xfeVar3.f("Enable ConnectionService", g1.getBoolean("dbg_force_connection_service", false), false);
            final byte b3 = 2;
            xfeVar3.setOnClickListener(new View.OnClickListener() { // from class: thf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    xfe xfeVar22 = xfeVar3;
                    SharedPreferences sharedPreferences = g1;
                    switch (b32) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            xfeVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            xfeVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            xfeVar22.setChecked(z6);
                            break;
                    }
                }
            });
            m.addView(xfeVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = ki6.M0(2131751568, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.o();
    }

    public static void j(Activity activity, odc odcVar) {
        Iterator<String> it = gj7.w1(b6f.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            if (split.length >= 2) {
                if (split[0].equals(odcVar.call_id + "")) {
                    try {
                        k(activity, null, odcVar.video, odcVar.call_id, Long.parseLong(split[1]), b6f.w0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void k(final Activity activity, dwe dweVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = y21.a;
        File file2 = new File(a.b.getExternalFilesDir(null), "logs");
        String[] list = file2.list();
        if (list != null) {
            for (String str4 : list) {
                if (str4.endsWith("voip" + j + ".txt")) {
                    file = new File(file2, str4);
                    break;
                }
            }
        }
        File file3 = new File(a.b.getCacheDir(), "voip_logs");
        if (!file3.exists()) {
            file3.mkdirs();
        }
        file = new File(file3, j + ".log");
        final File file4 = file;
        final int[] iArr = {0};
        int i2 = 1;
        LinearLayout m = rh4.m(activity, 1);
        int M = nm.M(16.0f);
        m.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        cke.X(textView, aje.d5, null);
        g59.p(textView, 17, null, 2131742701);
        m.addView(textView);
        final qj0 qj0Var = new qj0(activity);
        qj0Var.c = new Paint();
        qj0Var.d = (byte) 5;
        qj0Var.e = 0;
        qj0Var.a = BitmapFactory.decodeResource(qj0Var.getResources(), R.drawable.ic_rating_star_filled).extractAlpha();
        qj0Var.b = BitmapFactory.decodeResource(qj0Var.getResources(), R.drawable.ic_rating_star).extractAlpha();
        m.addView(qj0Var, nqh.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        z20 z20Var = new z20((byte) 16);
        if (z) {
            str = "distorted_video";
            str2 = "pixelated_video";
        } else {
            str = null;
            str2 = null;
        }
        String[] strArr = {str, str2, "echo", "noise", "interruptions", "distorted_speech", "silent_local", "silent_remote", "dropped"};
        int i3 = 0;
        while (i3 < 9) {
            if (strArr[i3] != null) {
                ni2 ni2Var = new ni2(activity, i2);
                ni2Var.setClipToPadding(false);
                ni2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = ki6.M0(2131745980, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = ki6.M0(2131745979, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = ki6.M0(2131745985, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = ki6.M0(2131745983, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = ki6.M0(2131745984, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = ki6.M0(2131745987, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = ki6.M0(2131745982, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = ki6.M0(2131745981, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = ki6.M0(2131745986, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                ni2Var.e(str3, null, false, false, false);
                ni2Var.setOnClickListener(z20Var);
                ni2Var.setTag(strArr[i3]);
                linearLayout.addView(ni2Var);
            }
            i3++;
            i2 = 1;
        }
        m.addView(linearLayout, nqh.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(ki6.M0(2131742852, null));
        editTextBoldCursor.setInputType(147457);
        cke.X(editTextBoldCursor, aje.d5, null);
        cke.D(editTextBoldCursor, aje.n5, null);
        editTextBoldCursor.setBackground(null);
        cke.F(editTextBoldCursor, aje.o5, aje.p5, aje.k7, null);
        editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        m.addView(editTextBoldCursor, nqh.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final ni2 ni2Var2 = new ni2(activity, 1);
        lde ldeVar = new lde(zArr, ni2Var2, (byte) 17);
        ni2Var2.e(ki6.M0(2131752547, null), null, true, false, false);
        ni2Var2.setClipToPadding(false);
        ni2Var2.setOnClickListener(ldeVar);
        m.addView(ni2Var2, nqh.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        vs8.y(textView2, aje.l5, null, null, 2131752546);
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setOnClickListener(ldeVar);
        m.addView(textView2);
        ni2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = ki6.M0(2131752557, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(ki6.M0(2131745196, null), new t6a((byte) 8));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.a.setOnDismissListener(new ri8(dweVar, (byte) 17));
        final ze zeVar = alertDialog$Builder.a;
        if (y21.a && file4.exists()) {
            vhf vhfVar = new vhf(activity, file4, (byte) 0);
            zeVar.v0 = "Send log";
            zeVar.w0 = vhfVar;
        }
        zeVar.show();
        zeVar.getWindow().setSoftInputMode(3);
        final View d = zeVar.d(-1);
        d.setEnabled(false);
        qj0Var.setOnRatingChangeListener(new eo0(d));
        d.setOnClickListener(new View.OnClickListener() { // from class: ohf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                qj0 qj0Var2 = qj0.this;
                int rating = qj0Var2.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                ze zeVar2 = zeVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        qj0Var2.setVisibility(8);
                        textView.setVisibility(8);
                        zeVar2.setTitle(ki6.M0(2131752548, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            ni2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) d).setText(ki6.M0(2131745196, null).toUpperCase());
                        return;
                    }
                }
                int i4 = b6f.w0;
                v8e v8eVar = new v8e();
                v8eVar.rating = qj0Var2.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    ni2 ni2Var3 = (ni2) linearLayout2.getChildAt(i5);
                    if (ni2Var3.b()) {
                        arrayList.add("#" + ni2Var3.getTag());
                    }
                }
                if (v8eVar.rating < 5) {
                    v8eVar.comment = editTextBoldCursor2.getText().toString();
                } else {
                    v8eVar.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    v8eVar.comment += " " + TextUtils.join(" ", arrayList);
                }
                d6c d6cVar = new d6c();
                v8eVar.peer = d6cVar;
                d6cVar.access_hash = j2;
                d6cVar.id = j;
                v8eVar.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(v8eVar, new av(i4, zArr2, file5, v8eVar, arrayList, activity));
                zeVar2.dismiss();
            }
        });
    }

    public static void l(tub tubVar, String str, boolean z, Boolean bool, Activity activity, e eVar, j5 j5Var) {
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(b6f.w0).getConnectionState() == 3) {
            f(null, tubVar, str, false, false, z, bool, activity, eVar, j5Var);
            return;
        }
        byte b = 0;
        boolean z2 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = ki6.M0(z2 ? 2131742721 : 2131742719, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(z2 ? 2131742800 : 2131742801, null);
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        if (z2) {
            Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                alertDialog$Builder.h(ki6.M0(2131742720, null), new uhf(activity, intent, b));
            }
        }
        try {
            alertDialog$Builder.o();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(qzc qzcVar, boolean z, boolean z2, Activity activity, rzc rzcVar, j5 j5Var) {
        int i;
        if (j5Var == null) {
            if (gj7.w1(b6f.w0).B2()) {
                i = b6f.w0;
                jog.b(i);
                return;
            }
            if (rzcVar == null && rzcVar.phone_calls_private) {
                qk.i0(activity, j5Var.a, qzcVar.id);
                return;
            }
            if (ConnectionsManager.getInstance(b6f.w0).getConnectionState() != 3) {
                ArrayList arrayList = new ArrayList();
                if (activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    arrayList.add("android.permission.RECORD_AUDIO");
                }
                if (z && activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    arrayList.add("android.permission.CAMERA");
                }
                if (arrayList.isEmpty()) {
                    f(qzcVar, null, null, z, z2, false, null, activity, null, j5Var);
                    return;
                } else {
                    activity.requestPermissions((String[]) arrayList.toArray(new String[0]), z ? yv7.m1 : 101);
                    return;
                }
            }
            byte b = 1;
            boolean z3 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = ki6.M0(z3 ? 2131742721 : 2131742719, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(z3 ? 2131742722 : 2131742723, null);
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            if (z3) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(ki6.M0(2131742720, null), new uhf(activity, intent, b));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        int i2 = j5Var.a;
        if (gj7.w1(i2).B2()) {
            i = i2;
            jog.b(i);
            return;
        }
        if (rzcVar == null) {
        }
        if (ConnectionsManager.getInstance(b6f.w0).getConnectionState() != 3) {
        }
    }
}
