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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class xsc {
    public static long a;

    public static boolean a(TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = tL_messageActionPhoneCall.reason;
        if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed)) {
            Iterator<String> it = qh7.s1(uic.t0).Z3.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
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
        qe2 g1;
        TLRPC.ChatFull N0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.ChatFull N02;
        TLRPC.Peer peer;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (chat != null ? yt7.d3 : 2000)) {
                if (z5 && chat != null && !z4 && (N02 = qh7.s1(k5Var.a).N0(chat.id)) != null && (peer = N02.groupcall_default_join_as) != null) {
                    final TLRPC.InputPeer j1 = qh7.s1(k5Var.a).j1(k97.C1(peer));
                    n06.y0(activity, -chat.id, k5Var, new xj7() { // from class: psc
                        @Override // xj7
                        public final void i(boolean z8) {
                            String str2 = str;
                            Activity activity2 = activity;
                            TLRPC.Chat chat2 = chat;
                            TLRPC.User user2 = user;
                            TLRPC.InputPeer inputPeer2 = j1;
                            boolean z9 = z2;
                            boolean z10 = z3;
                            e eVar2 = eVar;
                            k5 k5Var2 = k5Var;
                            if (z8 || str2 == null) {
                                xsc.b(user2, chat2, str2, inputPeer2, !z8, z9, z10, false, activity2, eVar2, k5Var2, false, false, false);
                                return;
                            }
                            vsc vscVar = new vsc(activity2, chat2, user2, chat2, str2, inputPeer2, z9, z10, activity2, eVar2, k5Var2);
                            if (eVar2 != null) {
                                eVar2.showDialog(vscVar);
                            }
                        }
                    });
                    return;
                }
                if (z5 && chat != null) {
                    n06.z0(activity, -chat.id, k5Var, eVar, !z4 ? 1 : 0, null, new qsc(z4, activity, k5Var, chat, str, user, z2, z3, eVar));
                    return;
                }
                if (z6 && !z && (inputPeer instanceof TLRPC.TL_inputPeerUser) && chat != null && (tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.anonymous && (!se2.T(chat) || chat.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fg6.M0(se2.W(chat) ? 2131743041 : 2131742900, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(se2.W(chat) ? 2131743071 : 2131742963, null);
                    alertDialog$Builder.j(fg6.M0(2131743036, null), new td() { // from class: rsc
                        @Override // td
                        public final void r(wd wdVar2, int i) {
                            xsc.b(TLRPC.User.this, chat, str, inputPeer, false, z2, z3, z4, activity, eVar, k5Var, false, false, false);
                        }
                    });
                    er8.y(null, 2131752563, alertDialog$Builder, null);
                    return;
                }
                if (chat != null && inputPeer != null && (N0 = qh7.s1(k5Var.a).N0(chat.id)) != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        N0.groupcall_default_join_as = tL_peerUser;
                        tL_peerUser.user_id = inputPeer.user_id;
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                        N0.groupcall_default_join_as = tL_peerChat;
                        tL_peerChat.chat_id = inputPeer.chat_id;
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                        N0.groupcall_default_join_as = tL_peerChannel;
                        tL_peerChannel.channel_id = inputPeer.channel_id;
                    }
                    boolean z8 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z8) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                if (chat != null && !z4 && (g1 = qh7.s1(k5Var.a).g1(chat.id, false, null)) != null && g1.k()) {
                    td5.N0((LaunchActivity) activity, k5Var, chat, inputPeer, z, str);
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
                intent.putExtra("account", uic.t0);
                try {
                    activity.startService(intent);
                } catch (Throwable th) {
                    if4.g(th, true);
                }
            }
        }
    }

    public static int c() {
        boolean z = ss3.q(0).K.f;
        boolean z2 = ss3.q(0).L.f;
        boolean z3 = ss3.q(0).M.f;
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
            if (j21.a) {
                if4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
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
        boolean z = j21.a;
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
                    td5.N0((LaunchActivity) activity, k5.a(uic.t0), null, null, false, null);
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
                        long n = ai3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.n(i2)).peer);
                        if (n != uic.h(account).e()) {
                            i3++;
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(ai3.r(account, n));
                            if (i3 >= 2) {
                                break;
                            }
                        }
                        i2 = i4 + 1;
                    }
                    if (i3 < sharedInstance.groupCall.d.m() - 1) {
                        sb.append(fg6.G((sharedInstance.groupCall.d.m() - 1) - i3, "AndOther", new Object[0]));
                    }
                } else {
                    j = 0;
                }
                i = j2 > j ? 2131742861 : 2131742860;
                str2 = sb.toString();
            } else {
                c = 1;
                j = 0;
                if (callerId > 0) {
                    TLRPC.User user2 = sharedInstance.getUser();
                    str2 = nx2.m(0, user2.first_name, user2.last_name);
                    i = j2 > 0 ? 2131742867 : 2131742866;
                } else {
                    str2 = sharedInstance.getChat().title;
                    i = j2 > 0 ? 2131742863 : 2131742864;
                }
            }
            String m = user != null ? nx2.m(0, user.first_name, user.last_name) : chat.title;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = fg6.M0(callerId < j ? 2131742862 : 2131742865, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            Object[] objArr = new Object[2];
            objArr[0] = str2;
            objArr[c] = m;
            wdVar.U = ul.U2(fg6.a0(null, null, i, objArr));
            alertDialog$Builder.j(fg6.M0(2131747506, null), new qsc(user, chat, str, z, z2, z3, activity, eVar, k5Var2));
            er8.y(null, 2131752563, alertDialog$Builder, null);
        }
    }

    public static void g(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new p65(activity, i, inputGroupCall, z, groupCall, hashSet));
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
            if4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z = i == 102;
        if (!activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") || (z && !activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            SpannableStringBuilder U2 = ul.U2(fg6.M0(z ? 2131742878 : 2131742877, null));
            wd wdVar = alertDialog$Builder.a;
            wdVar.U = U2;
            alertDialog$Builder.j(fg6.M0(2131745168, null), new cf(activity, (byte) 4));
            alertDialog$Builder.g(fg6.M0(2131751730, null), null);
            wdVar.setOnDismissListener(new ie(runnable, (byte) 3));
            int i2 = z ? R.raw.permission_request_camera : R.raw.permission_request_microphone;
            int i3 = svb.L5;
            alertDialog$Builder.l(i2, 72, svb.x0(null, i3, false), null);
            alertDialog$Builder.m(i3, null);
            alertDialog$Builder.o();
        }
    }

    public static void i(Activity activity) {
        final SharedPreferences e1 = qh7.e1();
        final byte b = 1;
        LinearLayout l = gu2.l(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        qwb.X(textView, svb.j5, null);
        l.addView(textView, n0f.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final osb osbVar = new osb(activity);
        final byte b2 = 0;
        osbVar.f("Force TCP", e1.getBoolean("dbg_force_tcp_in_calls", false), false);
        osbVar.setOnClickListener(new View.OnClickListener() { // from class: tsc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                osb osbVar2 = osbVar;
                SharedPreferences sharedPreferences = e1;
                switch (b3) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        osbVar2.setChecked(z2);
                        break;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        osbVar2.setChecked(z4);
                        break;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        osbVar2.setChecked(z6);
                        break;
                }
            }
        });
        l.addView(osbVar);
        if (j21.a) {
            final osb osbVar2 = new osb(activity);
            osbVar2.f("Dump detailed stats", e1.getBoolean("dbg_dump_call_stats", false), false);
            osbVar2.setOnClickListener(new View.OnClickListener() { // from class: tsc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    osb osbVar22 = osbVar2;
                    SharedPreferences sharedPreferences = e1;
                    switch (b3) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            osbVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            osbVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            osbVar22.setChecked(z6);
                            break;
                    }
                }
            });
            l.addView(osbVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final osb osbVar3 = new osb(activity);
            osbVar3.f("Enable ConnectionService", e1.getBoolean("dbg_force_connection_service", false), false);
            final byte b3 = 2;
            osbVar3.setOnClickListener(new View.OnClickListener() { // from class: tsc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    osb osbVar22 = osbVar3;
                    SharedPreferences sharedPreferences = e1;
                    switch (b32) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            osbVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            osbVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            osbVar22.setChecked(z6);
                            break;
                    }
                }
            });
            l.addView(osbVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = fg6.M0(2131751603, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.o();
    }

    public static void j(final Activity activity, unc uncVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = j21.a;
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
        LinearLayout l = gu2.l(activity, 1);
        int M = ul.M(16.0f);
        l.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        qwb.X(textView, svb.j5, null);
        to9.q(textView, 17, null, 2131742850);
        l.addView(textView);
        final ui0 ui0Var = new ui0(activity);
        ui0Var.c = new Paint();
        ui0Var.d = (byte) 5;
        ui0Var.e = 0;
        ui0Var.a = BitmapFactory.decodeResource(ui0Var.getResources(), R.drawable.ic_rating_star_filled).extractAlpha();
        ui0Var.b = BitmapFactory.decodeResource(ui0Var.getResources(), R.drawable.ic_rating_star).extractAlpha();
        l.addView(ui0Var, n0f.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        b20 b20Var = new b20((byte) 16);
        if (z) {
            str = "distorted_video";
            str2 = "pixelated_video";
        } else {
            str = null;
            str2 = null;
        }
        String[] strArr = {str, str2, "echo", "noise", "interruptions", "distorted_speech", "silent_local", "silent_remote", "dropped"};
        for (int i2 = 0; i2 < 9; i2++) {
            if (strArr[i2] != null) {
                ni2 ni2Var = new ni2(activity, 1);
                ni2Var.setClipToPadding(false);
                ni2Var.setTag(strArr[i2]);
                switch (i2) {
                    case 0:
                        M0 = fg6.M0(2131746091, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = fg6.M0(2131746090, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = fg6.M0(2131746096, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = fg6.M0(2131746094, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = fg6.M0(2131746095, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = fg6.M0(2131746098, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = fg6.M0(2131746093, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = fg6.M0(2131746092, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = fg6.M0(2131746097, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                ni2Var.e(str3, null, false, false, false);
                ni2Var.setOnClickListener(b20Var);
                ni2Var.setTag(strArr[i2]);
                linearLayout.addView(ni2Var);
            }
        }
        l.addView(linearLayout, n0f.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(fg6.M0(2131743001, null));
        editTextBoldCursor.setInputType(147457);
        qwb.X(editTextBoldCursor, svb.j5, null);
        qwb.D(editTextBoldCursor, svb.t5, null);
        editTextBoldCursor.setBackground(null);
        qwb.F(editTextBoldCursor, svb.u5, svb.v5, svb.q7, null);
        editTextBoldCursor.setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        l.addView(editTextBoldCursor, n0f.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final ni2 ni2Var2 = new ni2(activity, 1);
        vpb vpbVar = new vpb(zArr, ni2Var2, (byte) 17);
        ni2Var2.e(fg6.M0(2131752578, null), null, true, false, false);
        ni2Var2.setClipToPadding(false);
        ni2Var2.setOnClickListener(vpbVar);
        l.addView(ni2Var2, n0f.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        er8.x(textView2, svb.r5, null, null, 2131752577);
        textView2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        textView2.setOnClickListener(vpbVar);
        l.addView(textView2);
        ni2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = fg6.M0(2131752588, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(fg6.M0(2131745313, null), new dma((byte) 0));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.a.setOnDismissListener(new yg8(uncVar, (byte) 16));
        final wd wdVar = alertDialog$Builder.a;
        if (j21.a && file4.exists()) {
            b7a b7aVar = new b7a(activity, file4, (byte) 23);
            wdVar.s0 = "Send log";
            wdVar.t0 = b7aVar;
        }
        wdVar.show();
        wdVar.getWindow().setSoftInputMode(3);
        final View f = wdVar.f(-1);
        f.setEnabled(false);
        ui0Var.setOnRatingChangeListener(new hn0(f));
        f.setOnClickListener(new View.OnClickListener() { // from class: osc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ui0 ui0Var2 = ui0.this;
                int rating = ui0Var2.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                wd wdVar2 = wdVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        ui0Var2.setVisibility(8);
                        textView.setVisibility(8);
                        wdVar2.setTitle(fg6.M0(2131752579, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            ni2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) f).setText(fg6.M0(2131745313, null).toUpperCase());
                        return;
                    }
                }
                int i3 = uic.t0;
                TL_phone.setCallRating setcallrating = new TL_phone.setCallRating();
                setcallrating.rating = ui0Var2.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < linearLayout2.getChildCount(); i4++) {
                    ni2 ni2Var3 = (ni2) linearLayout2.getChildAt(i4);
                    if (ni2Var3.b()) {
                        arrayList.add("#" + ni2Var3.getTag());
                    }
                }
                if (setcallrating.rating < 5) {
                    setcallrating.comment = editTextBoldCursor2.getText().toString();
                } else {
                    setcallrating.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    setcallrating.comment += " " + TextUtils.join(" ", arrayList);
                }
                TLRPC.TL_inputPhoneCall tL_inputPhoneCall = new TLRPC.TL_inputPhoneCall();
                setcallrating.peer = tL_inputPhoneCall;
                tL_inputPhoneCall.access_hash = j2;
                tL_inputPhoneCall.id = j;
                setcallrating.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(setcallrating, new iu(i3, zArr2, file5, setcallrating, arrayList, activity));
                wdVar2.dismiss();
            }
        });
    }

    public static void k(Activity activity, TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        Iterator<String> it = qh7.s1(uic.t0).Z3.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            if (split.length >= 2) {
                if (split[0].equals(tL_messageActionPhoneCall.call_id + "")) {
                    try {
                        j(activity, null, tL_messageActionPhoneCall.video, tL_messageActionPhoneCall.call_id, Long.parseLong(split[1]), uic.t0, true);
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
        if (ConnectionsManager.getInstance(uic.t0).getConnectionState() == 3) {
            f(null, chat, str, false, false, z, bool, activity, eVar, k5Var);
            return;
        }
        byte b = 1;
        boolean z2 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = fg6.M0(z2 ? 2131742870 : 2131742868, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(z2 ? 2131742949 : 2131742950, null);
        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
        if (z2) {
            Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                alertDialog$Builder.h(fg6.M0(2131742869, null), new usc(activity, intent, b));
            }
        }
        try {
            alertDialog$Builder.o();
        } catch (Exception e) {
            if4.g(e, true);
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
            if (qh7.s1(uic.t0).x2()) {
                i = uic.t0;
                i5.b(i);
                return;
            }
            if (userFull == null && userFull.phone_calls_private) {
                xj.i0(activity, k5Var.a, user.id);
                return;
            }
            byte b = 0;
            if (ConnectionsManager.getInstance(uic.t0).getConnectionState() != 3) {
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
                    activity.requestPermissions((String[]) arrayList.toArray(new String[0]), z ? yt7.m1 : 101);
                    return;
                }
            }
            boolean z3 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = fg6.M0(z3 ? 2131742870 : 2131742868, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(z3 ? 2131742871 : 2131742872, null);
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            if (z3) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(fg6.M0(2131742869, null), new usc(activity, intent, b));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        int i2 = k5Var.a;
        if (qh7.s1(i2).x2()) {
            i = i2;
            i5.b(i);
            return;
        }
        if (userFull == null) {
        }
        byte b2 = 0;
        if (ConnectionsManager.getInstance(uic.t0).getConnectionState() != 3) {
        }
    }
}
