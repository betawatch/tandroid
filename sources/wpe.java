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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class wpe {
    public static long a;

    public static boolean a(TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = tL_messageActionPhoneCall.reason;
        if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed)) {
            Iterator<String> it = wp7.w1(aee.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
            while (it.hasNext()) {
                String[] split = it.next().split(" ");
                if (split.length >= 2) {
                    if (split[0].equals(tL_messageActionPhoneCall.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final TLRPC.User user, final TLRPC.Chat chat, final String str, final TLRPC.InputPeer inputPeer, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final k5 k5Var, boolean z5, boolean z6, boolean z7) {
        vg2 i1;
        TLRPC.ChatFull P0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.ChatFull P02;
        TLRPC.Peer peer;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (chat != null ? q28.d3 : 2000)) {
                if (z5 && chat != null && !z4 && (P02 = wp7.w1(k5Var.a).P0(chat.id)) != null && (peer = P02.groupcall_default_join_as) != null) {
                    final TLRPC.InputPeer n1 = wp7.w1(k5Var.a).n1(hh7.F1(peer));
                    t86.z0(activity, -chat.id, k5Var, new ds7() { // from class: npe
                        @Override // ds7
                        public final void p(boolean z8) {
                            String str2 = str;
                            Activity activity2 = activity;
                            TLRPC.Chat chat2 = chat;
                            TLRPC.User user2 = user;
                            TLRPC.InputPeer inputPeer2 = n1;
                            boolean z9 = z2;
                            boolean z10 = z3;
                            e eVar2 = eVar;
                            k5 k5Var2 = k5Var;
                            if (z8 || str2 == null) {
                                wpe.b(user2, chat2, str2, inputPeer2, !z8, z9, z10, false, activity2, eVar2, k5Var2, false, false, false);
                                return;
                            }
                            upe upeVar = new upe(activity2, chat2, user2, chat2, str2, inputPeer2, z9, z10, activity2, eVar2, k5Var2);
                            if (eVar2 != null) {
                                eVar2.showDialog(upeVar);
                            }
                        }
                    });
                    return;
                }
                if (z5 && chat != null) {
                    t86.A0(activity, -chat.id, k5Var, eVar, !z4 ? 1 : 0, null, new ope(z4, activity, k5Var, chat, str, user, z2, z3, eVar));
                    return;
                }
                if (z6 && !z && (inputPeer instanceof TLRPC.TL_inputPeerUser) && chat != null && (tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.anonymous && (!xg2.T(chat) || chat.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = oo6.M0(xg2.W(chat) ? 2131742892 : 2131742751, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = oo6.M0(xg2.W(chat) ? 2131742922 : 2131742814, null);
                    alertDialog$Builder.j(oo6.M0(2131742887, null), new ve() { // from class: ppe
                        @Override // ve
                        public final void o(df dfVar2, int i) {
                            wpe.b(TLRPC.User.this, chat, str, inputPeer, false, z2, z3, z4, activity, eVar, k5Var, false, false, false);
                        }
                    });
                    g09.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                if (chat != null && inputPeer != null && (P0 = wp7.w1(k5Var.a).P0(chat.id)) != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        P0.groupcall_default_join_as = tL_peerUser;
                        tL_peerUser.user_id = inputPeer.user_id;
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                        P0.groupcall_default_join_as = tL_peerChat;
                        tL_peerChat.chat_id = inputPeer.chat_id;
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                        P0.groupcall_default_join_as = tL_peerChannel;
                        tL_peerChannel.channel_id = inputPeer.channel_id;
                    }
                    boolean z8 = P0 instanceof TLRPC.TL_chatFull;
                    int i = P0.flags;
                    if (z8) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                }
                if (chat != null && !z4 && (i1 = wp7.w1(k5Var.a).i1(chat.id, false, null)) != null && i1.k()) {
                    nl5.O0((LaunchActivity) activity, k5Var, chat, inputPeer, z, str);
                    return;
                }
                a = SystemClock.elapsedRealtime();
                Intent intent = new Intent(activity, (Class<?>) VoIPService.class);
                if (user != null) {
                    intent.putExtra("user_id", user.id);
                } else {
                    intent.putExtra("chat_id", chat.id);
                    intent.putExtra("createGroupCall", z4);
                    intent.putExtra("hasFewPeers", z);
                    intent.putExtra("isRtmpStream", z7);
                    intent.putExtra("hash", str);
                    if (inputPeer != null) {
                        intent.putExtra("peerChannelId", inputPeer.channel_id);
                        intent.putExtra("peerChatId", inputPeer.chat_id);
                        intent.putExtra("peerUserId", inputPeer.user_id);
                        intent.putExtra("peerAccessHash", inputPeer.access_hash);
                    }
                }
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", true);
                intent.putExtra("video_call", z2);
                intent.putExtra("can_video_call", z3);
                intent.putExtra("account", aee.w0);
                try {
                    activity.startService(intent);
                } catch (Throwable th) {
                    lk4.g(th, true);
                }
            }
        }
    }

    public static int c() {
        boolean z = bx3.q(0).N.f;
        boolean z2 = bx3.q(0).O.f;
        boolean z3 = bx3.q(0).P.f;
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
            if (z31.a) {
                lk4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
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
        boolean z = z31.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(TLRPC.User user, TLRPC.Chat chat, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, k5 k5Var) {
        k5 k5Var2;
        char c;
        long j;
        String str2;
        int i;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null) {
                if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    b(user, chat, str, null, false, z, z2, z3, activity, eVar, k5Var, bool != null ? bool.booleanValue() : true, true, false);
                    return;
                }
                return;
            }
            long j2 = user != null ? user.id : -chat.id;
            long callerId = sharedInstance.getCallerId();
            if (callerId == j2) {
                k5Var2 = k5Var;
                if (sharedInstance.getAccount() == k5Var2.a) {
                    if (user != null || !(activity instanceof LaunchActivity)) {
                        activity.startActivity(new Intent(activity, (Class<?>) LaunchActivity.class).setAction(user != null ? "voip" : "voip_chat"));
                        return;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        sharedInstance.setGroupCallHash(str);
                    }
                    nl5.O0((LaunchActivity) activity, k5.a(aee.w0), null, null, false, null);
                    return;
                }
            } else {
                k5Var2 = k5Var;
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
                        long n = cm3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.n(i2)).peer);
                        if (n != aee.h(account).e()) {
                            i3++;
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(cm3.r(account, n));
                            if (i3 >= 2) {
                                break;
                            }
                        }
                        i2 = i4 + 1;
                    }
                    if (i3 < sharedInstance.groupCall.d.m() - 1) {
                        sb.append(oo6.G((sharedInstance.groupCall.d.m() - 1) - i3, "AndOther", new Object[0]));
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
                    TLRPC.User user2 = sharedInstance.getUser();
                    str2 = a03.m(0, user2.first_name, user2.last_name);
                    i = j2 > 0 ? 2131742718 : 2131742717;
                } else {
                    str2 = sharedInstance.getChat().title;
                    i = j2 > 0 ? 2131742714 : 2131742715;
                }
            }
            String m = user != null ? a03.m(0, user.first_name, user.last_name) : chat.title;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = oo6.M0(callerId < j ? 2131742713 : 2131742716, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            Object[] objArr = new Object[2];
            objArr[0] = str2;
            objArr[c] = m;
            dfVar.X = an.X2(oo6.a0(null, null, i, objArr));
            alertDialog$Builder.j(oo6.M0(2131747396, null), new ope(user, chat, str, z, z2, z3, activity, eVar, k5Var2));
            g09.z(null, 2131752532, alertDialog$Builder, null);
        }
    }

    public static void g(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new ee5(activity, i, inputGroupCall, z, groupCall, hashSet));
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
        SerializedData serializedData = new SerializedData(inputGroupCall.getObjectSize());
        inputGroupCall.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (groupCall != null) {
            SerializedData serializedData2 = new SerializedData(groupCall.getObjectSize());
            groupCall.serializeToStream(serializedData2);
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
            lk4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z = i == 102;
        if (!activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") || (z && !activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            SpannableStringBuilder X2 = an.X2(oo6.M0(z ? 2131742729 : 2131742728, null));
            df dfVar = alertDialog$Builder.a;
            dfVar.X = X2;
            alertDialog$Builder.j(oo6.M0(2131745051, null), new jg(activity, (byte) 4));
            alertDialog$Builder.g(oo6.M0(2131751695, null), null);
            dfVar.setOnDismissListener(new qf(runnable, (byte) 3));
            int i2 = z ? R.raw.permission_request_camera : R.raw.permission_request_microphone;
            int i3 = fqd.F5;
            alertDialog$Builder.l(i2, 72, fqd.v0(null, i3, false), null);
            alertDialog$Builder.m(i3, null);
            alertDialog$Builder.o();
        }
    }

    public static void i(Activity activity) {
        final SharedPreferences g1 = wp7.g1();
        final byte b = 1;
        LinearLayout m = jl4.m(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        hrd.X(textView, fqd.d5, null);
        m.addView(textView, hyg.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final cnd cndVar = new cnd(activity);
        final byte b2 = 0;
        cndVar.f("Force TCP", g1.getBoolean("dbg_force_tcp_in_calls", false), false);
        cndVar.setOnClickListener(new View.OnClickListener() { // from class: rpe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                cnd cndVar2 = cndVar;
                SharedPreferences sharedPreferences = g1;
                switch (b3) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        cndVar2.setChecked(z2);
                        break;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        cndVar2.setChecked(z4);
                        break;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        cndVar2.setChecked(z6);
                        break;
                }
            }
        });
        m.addView(cndVar);
        if (z31.a) {
            final cnd cndVar2 = new cnd(activity);
            cndVar2.f("Dump detailed stats", g1.getBoolean("dbg_dump_call_stats", false), false);
            cndVar2.setOnClickListener(new View.OnClickListener() { // from class: rpe
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    cnd cndVar22 = cndVar2;
                    SharedPreferences sharedPreferences = g1;
                    switch (b3) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            cndVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            cndVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            cndVar22.setChecked(z6);
                            break;
                    }
                }
            });
            m.addView(cndVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final cnd cndVar3 = new cnd(activity);
            cndVar3.f("Enable ConnectionService", g1.getBoolean("dbg_force_connection_service", false), false);
            final byte b3 = 2;
            cndVar3.setOnClickListener(new View.OnClickListener() { // from class: rpe
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    cnd cndVar22 = cndVar3;
                    SharedPreferences sharedPreferences = g1;
                    switch (b32) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            cndVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            cndVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            cndVar22.setChecked(z6);
                            break;
                    }
                }
            });
            m.addView(cndVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = oo6.M0(2131751568, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.o();
    }

    public static void j(final Activity activity, u6e u6eVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = z31.a;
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
        LinearLayout m = jl4.m(activity, 1);
        int M = an.M(16.0f);
        m.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        hrd.X(textView, fqd.d5, null);
        dd9.p(textView, 17, null, 2131742701);
        m.addView(textView);
        final jk0 jk0Var = new jk0(activity);
        jk0Var.c = new Paint();
        jk0Var.d = (byte) 5;
        jk0Var.e = 0;
        jk0Var.a = BitmapFactory.decodeResource(jk0Var.getResources(), R.drawable.ic_rating_star_filled).extractAlpha();
        jk0Var.b = BitmapFactory.decodeResource(jk0Var.getResources(), R.drawable.ic_rating_star).extractAlpha();
        m.addView(jk0Var, hyg.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        o30 o30Var = new o30((byte) 16);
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
                zk2 zk2Var = new zk2(activity, i2);
                zk2Var.setClipToPadding(false);
                zk2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = oo6.M0(2131745980, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = oo6.M0(2131745979, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = oo6.M0(2131745985, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = oo6.M0(2131745983, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = oo6.M0(2131745984, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = oo6.M0(2131745987, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = oo6.M0(2131745982, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = oo6.M0(2131745981, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = oo6.M0(2131745986, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                zk2Var.e(str3, null, false, false, false);
                zk2Var.setOnClickListener(o30Var);
                zk2Var.setTag(strArr[i3]);
                linearLayout.addView(zk2Var);
            }
            i3++;
            i2 = 1;
        }
        m.addView(linearLayout, hyg.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(oo6.M0(2131742852, null));
        editTextBoldCursor.setInputType(147457);
        hrd.X(editTextBoldCursor, fqd.d5, null);
        hrd.D(editTextBoldCursor, fqd.n5, null);
        editTextBoldCursor.setBackground(null);
        hrd.F(editTextBoldCursor, fqd.o5, fqd.p5, fqd.k7, null);
        editTextBoldCursor.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        m.addView(editTextBoldCursor, hyg.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final zk2 zk2Var2 = new zk2(activity, 1);
        kkd kkdVar = new kkd(zArr, zk2Var2, (byte) 17);
        zk2Var2.e(oo6.M0(2131752547, null), null, true, false, false);
        zk2Var2.setClipToPadding(false);
        zk2Var2.setOnClickListener(kkdVar);
        m.addView(zk2Var2, hyg.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        g09.y(textView2, fqd.l5, null, null, 2131752546);
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView2.setOnClickListener(kkdVar);
        m.addView(textView2);
        zk2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.V = oo6.M0(2131752557, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(oo6.M0(2131745196, null), new pfa((byte) 8));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.a.setOnDismissListener(new aq8(u6eVar, (byte) 17));
        final df dfVar = alertDialog$Builder.a;
        if (z31.a && file4.exists()) {
            tpe tpeVar = new tpe(activity, file4, (byte) 0);
            dfVar.v0 = "Send log";
            dfVar.w0 = tpeVar;
        }
        dfVar.show();
        dfVar.getWindow().setSoftInputMode(3);
        final View d = dfVar.d(-1);
        d.setEnabled(false);
        jk0Var.setOnRatingChangeListener(new ap0(d));
        d.setOnClickListener(new View.OnClickListener() { // from class: mpe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jk0 jk0Var2 = jk0.this;
                int rating = jk0Var2.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                df dfVar2 = dfVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        jk0Var2.setVisibility(8);
                        textView.setVisibility(8);
                        dfVar2.setTitle(oo6.M0(2131752548, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            zk2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) d).setText(oo6.M0(2131745196, null).toUpperCase());
                        return;
                    }
                }
                int i4 = aee.w0;
                nfd nfdVar = new nfd();
                nfdVar.rating = jk0Var2.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    zk2 zk2Var3 = (zk2) linearLayout2.getChildAt(i5);
                    if (zk2Var3.b()) {
                        arrayList.add("#" + zk2Var3.getTag());
                    }
                }
                if (nfdVar.rating < 5) {
                    nfdVar.comment = editTextBoldCursor2.getText().toString();
                } else {
                    nfdVar.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    nfdVar.comment += " " + TextUtils.join(" ", arrayList);
                }
                h3c h3cVar = new h3c();
                nfdVar.peer = h3cVar;
                h3cVar.access_hash = j2;
                h3cVar.id = j;
                nfdVar.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(nfdVar, new ov(i4, zArr2, file5, nfdVar, arrayList, activity));
                dfVar2.dismiss();
            }
        });
    }

    public static void k(Activity activity, TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        Iterator<String> it = wp7.w1(aee.w0).c4.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            if (split.length >= 2) {
                if (split[0].equals(tL_messageActionPhoneCall.call_id + "")) {
                    try {
                        j(activity, null, tL_messageActionPhoneCall.video, tL_messageActionPhoneCall.call_id, Long.parseLong(split[1]), aee.w0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void l(TLRPC.Chat chat, String str, boolean z, Boolean bool, Activity activity, e eVar, k5 k5Var) {
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(aee.w0).getConnectionState() == 3) {
            f(null, chat, str, false, false, z, bool, activity, eVar, k5Var);
            return;
        }
        byte b = 1;
        boolean z2 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = oo6.M0(z2 ? 2131742721 : 2131742719, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(z2 ? 2131742800 : 2131742801, null);
        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
        if (z2) {
            Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                alertDialog$Builder.h(oo6.M0(2131742720, null), new spe(activity, intent, b));
            }
        }
        try {
            alertDialog$Builder.o();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(TLRPC.User user, boolean z, boolean z2, Activity activity, TLRPC.UserFull userFull, k5 k5Var) {
        int i;
        if (k5Var == null) {
            if (wp7.w1(aee.w0).B2()) {
                i = aee.w0;
                i5.b(i);
                return;
            }
            if (userFull == null && userFull.phone_calls_private) {
                dl.i0(activity, k5Var.a, user.id);
                return;
            }
            byte b = 0;
            if (ConnectionsManager.getInstance(aee.w0).getConnectionState() != 3) {
                ArrayList arrayList = new ArrayList();
                if (activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    arrayList.add("android.permission.RECORD_AUDIO");
                }
                if (z && activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    arrayList.add("android.permission.CAMERA");
                }
                if (arrayList.isEmpty()) {
                    f(user, null, null, z, z2, false, null, activity, null, k5Var);
                    return;
                } else {
                    activity.requestPermissions((String[]) arrayList.toArray(new String[0]), z ? q28.m1 : 101);
                    return;
                }
            }
            boolean z3 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = oo6.M0(z3 ? 2131742721 : 2131742719, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(z3 ? 2131742722 : 2131742723, null);
            alertDialog$Builder.j(oo6.M0(2131747396, null), null);
            if (z3) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(oo6.M0(2131742720, null), new spe(activity, intent, b));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        int i2 = k5Var.a;
        if (wp7.w1(i2).B2()) {
            i = i2;
            i5.b(i);
            return;
        }
        if (userFull == null) {
        }
        byte b2 = 0;
        if (ConnectionsManager.getInstance(aee.w0).getConnectionState() != 3) {
        }
    }
}
