// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ va7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        int[] iArr = (int[]) this.c;
        uo3 uo3Var = (uo3) this.d;
        ud4 ud4Var = (ud4) this.e;
        TLRPC.Document document = (TLRPC.Document) this.f;
        or7 f = or7.f(this.b);
        for (int i = 0; i < 3; i++) {
            f.a(uo3Var, iArr[i]);
        }
        ud4Var.Z(document, "speech_model", 3, 1);
    }

    private final void b() {
        zb4 zb4Var = (zb4) this.c;
        int[] iArr = (int[]) this.d;
        TLMethod tLMethod = (TLMethod) this.e;
        af afVar = (af) this.f;
        int k = bc4.k(zb4Var.a, this.b, tLMethod, new xe(afVar, (byte) 25), 0);
        iArr[0] = k;
        if (k == 0) {
            bc4.e.postRunnable(new yb4(afVar, (byte) 2), 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        iic iicVar;
        jw4 jw4Var;
        long j;
        jw4 jw4Var2;
        int i;
        nw4 nw4Var = (nw4) this.c;
        int i2 = this.b;
        jw4 jw4Var3 = (jw4) this.d;
        mw4[] mw4VarArr = (mw4[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            nw4Var.b.c = new iw4(ue6.M0(2131754284, null), ue6.M0(2131754277, null), ue6.M0(2131754272, null), ue6.M0(2131748934, null), nw4.o);
            iicVar = nw4Var.b.s(i2);
            try {
                ow4 ow4Var = nw4Var.b;
                nw4Var.m = (((jw4) ow4Var.e) == null || ((jc4) ow4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                zd4.g(th, true);
                jw4Var = iicVar == null ? (jw4) iicVar.c : (jw4) nw4Var.b.e;
                if (jw4Var == null) {
                }
                if (r11.a) {
                }
                if (jw4Var2 == null) {
                }
                Object[] objArr = new Object[mw4VarArr.length];
                if (jw4Var2 != null) {
                    while (i < mw4VarArr.length) {
                    }
                }
                gl.d3(new zaa(nw4Var, jw4Var2, r5, iArr, jw4Var, mw4VarArr, jw4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            iicVar = null;
        }
        jw4Var = iicVar == null ? (jw4) iicVar.c : (jw4) nw4Var.b.e;
        if (jw4Var == null) {
            j = elapsedRealtime;
            jw4Var2 = jw4Var;
        } else if (jw4Var3 == null) {
            j = elapsedRealtime;
            jw4Var2 = jw4.l;
        } else {
            j = elapsedRealtime;
            jw4Var2 = null;
        }
        if (r11.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(iicVar == null ? " no change" : (iicVar.a ? " full" : " incremental") + ", " + iicVar.b + " rows read, " + (jw4Var2.a.length + jw4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            zd4.b(sb.toString());
        }
        boolean z = jw4Var2 == null && jw4Var2 != jw4Var3;
        Object[] objArr2 = new Object[mw4VarArr.length];
        if (jw4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < mw4VarArr.length; i++) {
                try {
                    mw4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    zd4.g(th3, true);
                }
            }
        }
        gl.d3(new zaa(nw4Var, jw4Var2, z, iArr, jw4Var, mw4VarArr, jw4Var3, objArr2));
    }

    private final void d() {
        boolean z;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        m05 m05Var = (m05) this.c;
        Context context = (Context) this.d;
        TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
        vhc vhcVar = (vhc) this.f;
        long j = m05Var.S1;
        sz4 sz4Var = new sz4(m05Var, vhcVar, (byte) 2);
        boolean z2 = starGift.limited;
        boolean z3 = true;
        if (z2 && (disallowedGiftsSettings2 = m05Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
            z = true;
        } else {
            z = true;
            z3 = false;
        }
        if (!z2 || (disallowedGiftsSettings = m05Var.R1) == null || !disallowedGiftsSettings.disallow_unique_stargifts) {
            z = false;
        }
        new xz4(m05Var, context, this.b, starGift, j, sz4Var, z3, z).show();
    }

    private final void e() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        hd hdVar = (hd) this.f;
        String str = LaunchActivity.C1;
        if (launchActivity.isFinishing()) {
            return;
        }
        if (tLObject == null || launchActivity.p0 == null) {
            ArrayList arrayList = launchActivity.X;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.X = arrayList;
            }
            arrayList.add(0, launchActivity.Y);
            launchActivity.Y = null;
            launchActivity.j0(true);
        } else {
            TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
            Bundle l = et2.l("onlySelect", true);
            l.putString("importTitle", tL_messages_historyImportParsed.title);
            l.putBoolean("allowSwitchAccount", true);
            if (tL_messages_historyImportParsed.pm) {
                l.putInt("dialogsType", 12);
            } else if (tL_messages_historyImportParsed.group) {
                l.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = fg7.s1(i).l4.O3.f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (uri2.contains((String) it.next())) {
                        l.putInt("dialogsType", 12);
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    Iterator it2 = fg7.s1(i).l4.N3.f.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (uri2.contains((String) it2.next())) {
                            l.putInt("dialogsType", 11);
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        l.putInt("dialogsType", 13);
                    }
                }
            }
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                PhotoViewer.r0().A(false, true);
            } else if (o.F() && o.u().W) {
                o.u().l(false, true);
            }
            vgb.w();
            jc5 jc5Var = jc5.o5;
            if (jc5Var != null) {
                jc5Var.dismiss();
            }
            yv9 yv9Var = yv9.Q0;
            if (yv9Var != null) {
                yv9Var.dismiss();
            }
            if (gl.P1()) {
                launchActivity.p0.W(true, true);
                launchActivity.r0.W(true, true);
            }
            yk3 yk3Var = new yk3(l);
            yk3Var.E2 = launchActivity;
            ((ActionBarLayout) launchActivity.N()).U(yk3Var, !gl.P1() ? launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof lm6) : launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof lm6), false);
        }
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    private final void f() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        tj5 tj5Var = (tj5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            tj5Var.run();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = ue6.M0(R.string.AppName, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                hdVar.U = ue6.M0(2131750639, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                hdVar.U = ue6.M0(2131748822, null);
            } else {
                hdVar.U = ue6.M0(2131748821, null);
            }
            alertDialog$Builder.j(ue6.M0(2131747545, null), null);
            launchActivity.F0(alertDialog$Builder);
            return;
        }
        if (launchActivity.p0 == null || updates == null || updates.chats.isEmpty()) {
            return;
        }
        TLRPC.Chat chat = updates.chats.get(0);
        chat.left = false;
        chat.kicked = false;
        int i = this.b;
        fg7.s1(i).j4(updates.users, false);
        fg7.s1(i).c4(updates.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (arrayList.isEmpty() || fg7.s1(i).C(bundle, (e) m00.g(1, arrayList), null, null)) {
            ov1 ov1Var = new ov1(bundle);
            or7.f(i).k(or7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.N()).U(ov1Var, false, true);
        }
    }

    private final void g() {
        p31 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        tj5 tj5Var = (tj5) this.f;
        String str2 = LaunchActivity.C1;
        e eVar = (e) m00.g(1, launchActivity.e0);
        try {
            if (tLObject instanceof TL_chatlists.chatlist_ChatlistInvite) {
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = (TL_chatlists.chatlist_ChatlistInvite) tLObject;
                boolean z = chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite;
                if (z) {
                    TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInvite.chats;
                    arrayList = tL_chatlists_chatlistInvite.users;
                } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                    TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInviteAlready.chats;
                    arrayList = tL_chatlists_chatlistInviteAlready.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                fg7.s1(i).c4(arrayList2, false);
                fg7.s1(i).j4(arrayList, false);
                if (!z || !((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    op4 op4Var = new op4(eVar, false);
                    op4Var.P1 = -1;
                    op4Var.T1 = "";
                    op4Var.U1 = new ArrayList();
                    op4Var.W1 = "";
                    op4Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    op4Var.Z1 = arrayList3;
                    op4Var.q2 = -1;
                    op4Var.t2 = -5;
                    op4Var.O1 = str;
                    op4Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        op4Var.T1 = tL_textWithEntities.text;
                        op4Var.U1 = tL_textWithEntities.entities;
                        op4Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        op4Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        op4Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        op4Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        op4Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().G0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                lf7 lf7Var = (lf7) arrayList4.get(i2);
                                if (lf7Var.a == op4Var.P1) {
                                    op4Var.T1 = lf7Var.b;
                                    op4Var.U1 = lf7Var.c;
                                    op4Var.V1 = lf7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    op4Var.V0();
                    eVar.showDialog(op4Var);
                    tj5Var.run();
                    return;
                }
                b0 = p31.b0(eVar);
            } else {
                b0 = p31.b0(eVar);
            }
            tj5Var.run();
            return;
        } catch (Exception e) {
            zd4.g(e, true);
            return;
        }
        psb.y(null, 2131747927, b0, null);
    }

    private final void h() {
        ((i96) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void i() {
        fk6 fk6Var = (fk6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        j5 j5Var = new j5();
        j5Var.b = "inapp";
        j5Var.a = str;
        arrayList.add(j5Var.a());
        zd4.b("LoginBilling querying \"" + str + "\" product");
        ni0.h().o(arrayList, new dg(fk6Var, str, str2, str3, this.b));
    }

    private final void j() {
        i37 i37Var = (i37) this.c;
        Pair pair = (Pair) this.d;
        i37Var.b.i.O(((Integer) pair.first).intValue(), (y27) pair.second, (od6) this.e, (mw6) this.f, this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd A[Catch: all -> 0x0103, Exception -> 0x0106, TRY_ENTER, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2 A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa A[Catch: all -> 0x0103, Exception -> 0x0106, TRY_ENTER, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void k() {
        SQLitePreparedStatement sQLitePreparedStatement;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        vi7 vi7Var = (vi7) this.c;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        TL_feed.FeedPosition feedPosition = (TL_feed.FeedPosition) this.e;
        TL_feed.FeedPosition feedPosition2 = (TL_feed.FeedPosition) this.f;
        int i2 = 1;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer3 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        sQLitePreparedStatement2 = null;
        sQLitePreparedStatement2 = null;
        int i3 = 0;
        try {
            vi7Var.b.beginTransaction();
            try {
                vi7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = vi7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
                while (i3 < arrayList.size()) {
                    try {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                        if (message != null && message.peer_id != null) {
                            NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(message.getObjectSize());
                            try {
                                message.serializeToStream(nativeByteBuffer5);
                                executeFast.requery();
                                executeFast.bindInteger(1, i);
                                executeFast.bindInteger(2, i3);
                                executeFast.bindLong(3, z77.B0(message));
                                executeFast.bindInteger(4, message.id);
                                executeFast.bindInteger(5, message.date);
                                executeFast.bindByteBuffer(6, nativeByteBuffer5);
                                executeFast.step();
                                nativeByteBuffer5.reuse();
                            } catch (Throwable th) {
                                nativeByteBuffer5.reuse();
                                throw th;
                            }
                        }
                        i3++;
                    } catch (Exception e) {
                        e = e;
                        i3 = 1;
                        sQLitePreparedStatement = null;
                        sQLitePreparedStatement2 = executeFast;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = null;
                    }
                }
                sQLitePreparedStatement = vi7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                try {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindInteger(1, i);
                    if (feedPosition != null) {
                        try {
                            if (feedPosition.peer != null) {
                                nativeByteBuffer = new NativeByteBuffer(feedPosition.getObjectSize());
                                try {
                                    feedPosition.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                                    if (feedPosition2 != null || feedPosition2.peer == null) {
                                        sQLitePreparedStatement.bindNull(3);
                                    } else {
                                        nativeByteBuffer2 = new NativeByteBuffer(feedPosition2.getObjectSize());
                                        try {
                                            feedPosition2.serializeToStream(nativeByteBuffer2);
                                            sQLitePreparedStatement.bindByteBuffer(3, nativeByteBuffer2);
                                            nativeByteBuffer4 = nativeByteBuffer2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            nativeByteBuffer3 = nativeByteBuffer;
                                            if (nativeByteBuffer3 != null) {
                                                nativeByteBuffer3.reuse();
                                            }
                                            if (nativeByteBuffer2 != null) {
                                                nativeByteBuffer2.reuse();
                                            }
                                            throw th;
                                        }
                                    }
                                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                                    sQLitePreparedStatement.step();
                                    if (nativeByteBuffer != null) {
                                        nativeByteBuffer.reuse();
                                    }
                                    if (nativeByteBuffer4 != null) {
                                        nativeByteBuffer4.reuse();
                                    }
                                    vi7Var.b.commitTransaction();
                                    if (executeFast != null) {
                                        executeFast.dispose();
                                    }
                                    sQLitePreparedStatement.dispose();
                                } catch (Throwable th4) {
                                    th = th4;
                                    nativeByteBuffer2 = nativeByteBuffer4;
                                    nativeByteBuffer3 = nativeByteBuffer;
                                    if (nativeByteBuffer3 != null) {
                                    }
                                    if (nativeByteBuffer2 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            nativeByteBuffer2 = null;
                            if (nativeByteBuffer3 != null) {
                            }
                            if (nativeByteBuffer2 != null) {
                            }
                            throw th;
                        }
                    }
                    sQLitePreparedStatement.bindNull(2);
                    nativeByteBuffer = null;
                    if (feedPosition2 != null) {
                    }
                    sQLitePreparedStatement.bindNull(3);
                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                    sQLitePreparedStatement.step();
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer4 != null) {
                    }
                    vi7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        vi7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                vi7Var.b.commitTransaction();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        i2 = i3;
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i2 != 0) {
                            try {
                                vi7Var.b.commitTransaction();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement2 = executeFast;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    if (i2 != 0) {
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                i3 = 1;
                sQLitePreparedStatement = null;
                vi7Var.p(e, true);
                if (sQLitePreparedStatement2 != null) {
                }
                if (sQLitePreparedStatement != null) {
                }
                if (i3 == 0) {
                }
            } catch (Throwable th8) {
                th = th8;
                sQLitePreparedStatement = null;
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th9) {
            th = th9;
            sQLitePreparedStatement = null;
            i2 = i3;
            if (sQLitePreparedStatement2 != null) {
            }
            if (sQLitePreparedStatement != null) {
            }
            if (i2 != 0) {
            }
            throw th;
        }
    }

    private final void l() {
        or7 or7Var = (or7) this.c;
        View view = (View) this.d;
        hr7 hr7Var = (hr7) this.e;
        gr7 gr7Var = (gr7) this.f;
        view.removeOnAttachStateChangeListener(hr7Var);
        or7Var.n(gr7Var, this.b);
    }

    private final void m() {
        f0a f0aVar = (f0a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == f0aVar.F) {
            f0aVar.d = arrayList;
            f0aVar.e = arrayList2;
            f0aVar.I = arrayList3;
            f0aVar.f.f(arrayList, null);
            f0aVar.E = false;
            f0aVar.f();
            f0aVar.F();
        }
    }

    private final void n() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        vhc vhcVar = (vhc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            vhcVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = dgc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            or7.f(i).k(or7.p5, f);
            fg7.s1(i).x5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        vhcVar.a(null);
    }

    private final void o() {
        int i;
        lsa lsaVar = (lsa) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        z77 z77Var = (z77) this.e;
        yc2 yc2Var = (yc2) this.f;
        int[] iArr = lsaVar.e;
        RLottieNative[] rLottieNativeArr = lsaVar.g1;
        if (lsaVar.X0) {
            gl.d3(new jsa(lsaVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            i = this.b;
            if (i2 >= length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                int i3 = i2 == 0 ? 1 : i2 == 1 ? 8 : i2 == 2 ? 14 : i2 == 3 ? 20 : 2;
                if (i3 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    ud4.H(dgc.t0);
                    String w2 = gl.w2(ud4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(w2)) {
                        gl.d3(new ksa(document, i, z77Var, yc2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(w2, iArr, null, null);
                        lsaVar.h1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            gl.d3(new jsa(lsaVar, (byte) 3));
        } else {
            gl.d3(new z39((Object) lsaVar, i, (Object) yc2Var, (byte) 12));
        }
    }

    private final void p() {
        o51 o51Var = (o51) this.c;
        yx0[] yx0VarArr = (yx0[]) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        o51Var.setLoading(false);
        yx0 yx0Var = yx0VarArr[0];
        if (yx0Var != null) {
            yx0Var.dismiss();
        }
        j2b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            p31.b0(S).V(Collections.singletonList(tLObject), ue6.M0(2131744623, null), gl.T2(ue6.a0(null, null, 2131744622, str)), null).k(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x05a9 A[Catch: Exception -> 0x091b, TryCatch #3 {Exception -> 0x091b, blocks: (B:235:0x0553, B:237:0x055d, B:239:0x0563, B:240:0x0566, B:242:0x05a3, B:244:0x05a9, B:246:0x05af, B:247:0x05b2, B:249:0x05b7, B:251:0x05bd, B:252:0x05c0, B:255:0x05c9, B:257:0x05d3, B:259:0x05e3, B:261:0x05ef, B:263:0x05fb, B:266:0x0643, B:268:0x0649, B:269:0x064c, B:271:0x0655, B:272:0x0658, B:273:0x0662, B:276:0x066c, B:282:0x067f, B:284:0x0685, B:292:0x06b6, B:294:0x06bc, B:296:0x06da, B:297:0x06eb, B:299:0x06ef, B:301:0x0706, B:302:0x070a, B:304:0x0710, B:305:0x0714, B:406:0x06e3, B:408:0x060b, B:410:0x061b, B:412:0x0625, B:414:0x063e, B:420:0x056c, B:422:0x0576, B:424:0x057c, B:425:0x057f, B:426:0x0583, B:428:0x058d, B:430:0x0593, B:432:0x0599, B:433:0x059c), top: B:234:0x0553 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05d3 A[Catch: Exception -> 0x091b, TryCatch #3 {Exception -> 0x091b, blocks: (B:235:0x0553, B:237:0x055d, B:239:0x0563, B:240:0x0566, B:242:0x05a3, B:244:0x05a9, B:246:0x05af, B:247:0x05b2, B:249:0x05b7, B:251:0x05bd, B:252:0x05c0, B:255:0x05c9, B:257:0x05d3, B:259:0x05e3, B:261:0x05ef, B:263:0x05fb, B:266:0x0643, B:268:0x0649, B:269:0x064c, B:271:0x0655, B:272:0x0658, B:273:0x0662, B:276:0x066c, B:282:0x067f, B:284:0x0685, B:292:0x06b6, B:294:0x06bc, B:296:0x06da, B:297:0x06eb, B:299:0x06ef, B:301:0x0706, B:302:0x070a, B:304:0x0710, B:305:0x0714, B:406:0x06e3, B:408:0x060b, B:410:0x061b, B:412:0x0625, B:414:0x063e, B:420:0x056c, B:422:0x0576, B:424:0x057c, B:425:0x057f, B:426:0x0583, B:428:0x058d, B:430:0x0593, B:432:0x0599, B:433:0x059c), top: B:234:0x0553 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x066c A[Catch: Exception -> 0x091b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x091b, blocks: (B:235:0x0553, B:237:0x055d, B:239:0x0563, B:240:0x0566, B:242:0x05a3, B:244:0x05a9, B:246:0x05af, B:247:0x05b2, B:249:0x05b7, B:251:0x05bd, B:252:0x05c0, B:255:0x05c9, B:257:0x05d3, B:259:0x05e3, B:261:0x05ef, B:263:0x05fb, B:266:0x0643, B:268:0x0649, B:269:0x064c, B:271:0x0655, B:272:0x0658, B:273:0x0662, B:276:0x066c, B:282:0x067f, B:284:0x0685, B:292:0x06b6, B:294:0x06bc, B:296:0x06da, B:297:0x06eb, B:299:0x06ef, B:301:0x0706, B:302:0x070a, B:304:0x0710, B:305:0x0714, B:406:0x06e3, B:408:0x060b, B:410:0x061b, B:412:0x0625, B:414:0x063e, B:420:0x056c, B:422:0x0576, B:424:0x057c, B:425:0x057f, B:426:0x0583, B:428:0x058d, B:430:0x0593, B:432:0x0599, B:433:0x059c), top: B:234:0x0553 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x080b A[Catch: Exception -> 0x094f, TryCatch #0 {Exception -> 0x094f, blocks: (B:309:0x0725, B:310:0x0738, B:312:0x073e, B:314:0x074a, B:316:0x0754, B:318:0x0762, B:319:0x0768, B:321:0x076e, B:323:0x0778, B:325:0x0786, B:326:0x078a, B:328:0x0790, B:330:0x079a, B:332:0x07a8, B:333:0x07ac, B:335:0x07b2, B:337:0x07b8, B:339:0x07c2, B:341:0x07c8, B:342:0x07cb, B:343:0x07d0, B:346:0x07d7, B:348:0x07dd, B:353:0x07ef, B:355:0x07f5, B:357:0x080b, B:364:0x081c, B:366:0x0828, B:368:0x0861, B:370:0x0878, B:371:0x087c, B:373:0x0882, B:374:0x0886, B:376:0x0890, B:377:0x089c, B:379:0x08a2, B:380:0x08ac, B:384:0x08b9, B:386:0x08bf, B:388:0x08cb, B:390:0x0904, B:391:0x0911, B:350:0x07eb), top: B:308:0x0725 }] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x05c7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e Q;
        boolean z;
        String lowerCase;
        cg6 cg6Var;
        int i;
        String str2;
        int i2;
        List<Address> fromLocationName;
        List<Address> fromLocationName2;
        HashSet hashSet;
        HashSet hashSet2;
        int i3;
        Locale locale;
        String str3;
        List<Address> list;
        List<Address> list2;
        HashSet hashSet3;
        HashSet hashSet4;
        int i4;
        String thoroughfare;
        Address address;
        boolean z2;
        boolean z3;
        String countryName;
        HashSet hashSet5;
        boolean z4;
        boolean z5;
        StringBuilder sb;
        boolean z6;
        String str4;
        int i5;
        final long j;
        long j2;
        long j3;
        str = "";
        long j4 = 0;
        Address address2 = null;
        int i6 = 0;
        switch (this.a) {
            case 0:
                fg7 fg7Var = (fg7) this.c;
                t54 t54Var = (t54) this.d;
                t54Var.b(fg7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                gl.d3(new xb7(fg7Var, t54Var, (byte) 1));
                break;
            case 1:
                int i7 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.E1 && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    o76 o76Var = new o76(11, i7, null, Q.getParentActivity(), Q);
                    o76Var.o1(chat, arrayList, arrayList2, arrayList3, null);
                    o76Var.show();
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                TLRPC.TL_help_support tL_help_support = (TLRPC.TL_help_support) this.d;
                hd hdVar = (hd) this.e;
                int i8 = this.b;
                e eVar = (e) this.f;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong("support_id2", tL_help_support.user.id);
                SerializedData serializedData = new SerializedData();
                tL_help_support.user.serializeToStream(serializedData);
                edit.putString("support_user", Base64.encodeToString(serializedData.toByteArray(), 0));
                edit.commit();
                serializedData.cleanup();
                try {
                    hdVar.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    zd4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(tL_help_support.user);
                vi7.a0(i8).n1(arrayList4, null, z, z);
                fg7.s1(i8).i4(tL_help_support.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tL_help_support.user.id);
                eVar.presentFragment(new ov1(bundle));
                break;
            case 3:
                hd[] hdVarArr = (hd[]) this.c;
                int[] iArr = (int[]) this.d;
                int i9 = this.b;
                vm1 vm1Var = (vm1) this.e;
                e eVar2 = (e) this.f;
                byte b = 0;
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    hdVar2.setOnCancelListener(new df(iArr, i9, vm1Var, b));
                    eVar2.showDialog(hdVarArr[0]);
                    break;
                }
                break;
            case 4:
                o oVar = (o) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                String str5 = (String) this.f;
                int i10 = this.b;
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    Object obj = arrayList5.get(i11);
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) hashMap.get(obj);
                    if (obj instanceof TL_iv.RichText) {
                        TL_iv.RichText richText = (TL_iv.RichText) obj;
                        CharSequence z7 = o.z(oVar, oVar.v0[0].c.F, null, richText, richText, pageBlock, 1000);
                        if (!TextUtils.isEmpty(z7)) {
                            lowerCase = z7.toString().toLowerCase();
                        }
                        lowerCase = null;
                    } else {
                        if (obj instanceof String) {
                            lowerCase = ((String) obj).toLowerCase();
                        }
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        int i12 = 0;
                        while (true) {
                            int indexOf = lowerCase.indexOf(str5, i12);
                            if (indexOf >= 0) {
                                int length = str5.length() + indexOf;
                                if (indexOf == 0 || gl.J1(lowerCase.charAt(indexOf - 1))) {
                                    nw nwVar = new nw();
                                    nwVar.a = indexOf;
                                    nwVar.c = pageBlock;
                                    nwVar.b = obj;
                                    arrayList6.add(nwVar);
                                }
                                i12 = length;
                            }
                        }
                    }
                }
                gl.d3(new ks6((Object) oVar, i10, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                cg6 cg6Var2 = (cg6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i13 = this.b;
                cg6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = cg6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = cg6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    i3 = 0;
                } catch (Exception unused) {
                }
                while (i3 < fromLocationName.size()) {
                    Address address3 = fromLocationName.get(i3);
                    Address address4 = (fromLocationName2 == null || i3 >= fromLocationName2.size()) ? address2 : fromLocationName2.get(i3);
                    if (address3.hasLatitude() && address3.hasLongitude()) {
                        HashSet hashSet6 = hashSet2;
                        double latitude = address3.getLatitude();
                        i4 = i3;
                        double longitude = address3.getLongitude();
                        locale = locale2;
                        StringBuilder sb2 = new StringBuilder();
                        str3 = str;
                        StringBuilder sb3 = new StringBuilder();
                        list = fromLocationName2;
                        StringBuilder sb4 = new StringBuilder();
                        String locality = address3.getLocality();
                        if (TextUtils.isEmpty(locality)) {
                            locality = address3.getAdminArea();
                        }
                        list2 = fromLocationName;
                        String str7 = locality;
                        if (address4 != null && TextUtils.isEmpty(address4.getLocality())) {
                            address4.getAdminArea();
                        }
                        i = i13;
                        try {
                            thoroughfare = address3.getThoroughfare();
                            str2 = str6;
                        } catch (Exception unused2) {
                            cg6Var = cg6Var2;
                        }
                        if (TextUtils.isEmpty(thoroughfare)) {
                            address = address4;
                        } else {
                            address = address4;
                            try {
                            } catch (Exception unused3) {
                                cg6Var = cg6Var2;
                            }
                            if (!TextUtils.equals(thoroughfare, address3.getAdminArea())) {
                                if (sb4.length() > 0) {
                                    sb4.append(", ");
                                }
                                sb4.append(thoroughfare);
                                z2 = false;
                                if (TextUtils.isEmpty(str7)) {
                                    z3 = true;
                                } else {
                                    if (sb3.length() > 0) {
                                        sb3.append(", ");
                                    }
                                    sb3.append(str7);
                                    if (sb4 != null) {
                                        if (sb4.length() > 0) {
                                            sb4.append(", ");
                                        }
                                        sb4.append(str7);
                                    }
                                    z3 = false;
                                }
                                StringBuilder sb5 = sb4;
                                countryName = address3.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                    hashSet5 = hashSet;
                                    z4 = z2;
                                    z5 = z3;
                                } else {
                                    z4 = z2;
                                    z5 = z3;
                                    if ("US".equals(address3.getCountryCode()) || "AE".equals(address3.getCountryCode()) || ("GB".equals(address3.getCountryCode()) && "en".equals(locale.getLanguage()))) {
                                        String[] split = countryName.split(" ");
                                        int length2 = split.length;
                                        hashSet5 = hashSet;
                                        str4 = str3;
                                        int i14 = 0;
                                        while (i14 < length2) {
                                            int i15 = i14;
                                            String str8 = split[i15];
                                            if (str8.length() > 0) {
                                                i5 = length2;
                                                str4 = str4 + str8.charAt(0);
                                            } else {
                                                i5 = length2;
                                            }
                                            i14 = i15 + 1;
                                            length2 = i5;
                                        }
                                    } else {
                                        hashSet5 = hashSet;
                                        str4 = countryName;
                                    }
                                    if (sb3.length() > 0) {
                                        sb3.append(", ");
                                    }
                                    sb3.append(str4);
                                    if (sb2.length() > 0) {
                                        sb2.append(", ");
                                    }
                                    sb2.append(countryName);
                                }
                                if (cg6Var2.e) {
                                    StringBuilder sb6 = new StringBuilder();
                                    try {
                                        String addressLine = address3.getAddressLine(0);
                                        if (!TextUtils.isEmpty(addressLine)) {
                                            sb6.append(addressLine);
                                        }
                                    } catch (Exception unused4) {
                                    }
                                    if (sb6.length() > 0) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaVenue.geo = tL_geoPoint;
                                        tL_geoPoint.lat = latitude;
                                        tL_geoPoint._long = longitude;
                                        tL_messageMediaVenue.query_id = -1L;
                                        tL_messageMediaVenue.title = sb6.toString();
                                        tL_messageMediaVenue.icon = "pin";
                                        tL_messageMediaVenue.address = ue6.M0(2131747316, null);
                                        arrayList7.add(tL_messageMediaVenue);
                                    }
                                    hashSet4 = hashSet6;
                                    cg6Var = cg6Var2;
                                } else {
                                    if (sb5 == null || sb5.length() <= 0) {
                                        cg6Var = cg6Var2;
                                        sb = sb2;
                                    } else {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                        TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                        tL_messageMediaVenue2.geo = tL_geoPoint2;
                                        tL_geoPoint2.lat = latitude;
                                        tL_geoPoint2._long = longitude;
                                        tL_messageMediaVenue2.query_id = -1L;
                                        tL_messageMediaVenue2.title = sb5.toString();
                                        tL_messageMediaVenue2.icon = "pin";
                                        tL_messageMediaVenue2.address = z4 ? ue6.M0(2131747309, null) : ue6.M0(2131747174, null);
                                        if (address != null) {
                                            TL_stories.TL_geoPointAddress tL_geoPointAddress = new TL_stories.TL_geoPointAddress();
                                            tL_messageMediaVenue2.geoAddress = tL_geoPointAddress;
                                            tL_geoPointAddress.country_iso2 = address.getCountryCode();
                                            String locality2 = address.getLocality();
                                            if (TextUtils.isEmpty(locality2)) {
                                                locality2 = address.getAdminArea();
                                            }
                                            if (TextUtils.isEmpty(locality2)) {
                                                locality2 = address.getSubAdminArea();
                                            }
                                            String adminArea = address.getAdminArea();
                                            StringBuilder sb7 = new StringBuilder();
                                            if (TextUtils.isEmpty(adminArea)) {
                                                cg6Var = cg6Var2;
                                                sb = sb2;
                                            } else {
                                                cg6Var = cg6Var2;
                                                try {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress2 = tL_messageMediaVenue2.geoAddress;
                                                    tL_geoPointAddress2.state = adminArea;
                                                    sb = sb2;
                                                    tL_geoPointAddress2.flags |= 1;
                                                } catch (Exception unused5) {
                                                }
                                            }
                                            if (!TextUtils.isEmpty(locality2)) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress3 = tL_messageMediaVenue2.geoAddress;
                                                tL_geoPointAddress3.city = locality2;
                                                tL_geoPointAddress3.flags |= 2;
                                            }
                                            if (!z4) {
                                                String thoroughfare2 = (TextUtils.equals(address.getThoroughfare(), str7) || TextUtils.equals(address.getThoroughfare(), address.getCountryName())) ? null : address.getThoroughfare();
                                                if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address.getSubLocality(), str7) && !TextUtils.equals(address.getSubLocality(), address.getCountryName())) {
                                                    thoroughfare2 = address.getSubLocality();
                                                }
                                                if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address.getLocality(), str7) && !TextUtils.equals(address.getLocality(), address.getCountryName())) {
                                                    thoroughfare2 = address.getLocality();
                                                }
                                                if (TextUtils.isEmpty(thoroughfare2) || TextUtils.equals(thoroughfare2, adminArea) || TextUtils.equals(thoroughfare2, address.getCountryName())) {
                                                    sb7 = null;
                                                } else {
                                                    if (sb7.length() > 0) {
                                                        sb7.append(", ");
                                                    }
                                                    sb7.append(thoroughfare2);
                                                }
                                                if (!TextUtils.isEmpty(sb7)) {
                                                    int i16 = 0;
                                                    while (true) {
                                                        String[] strArr = og6.Q;
                                                        if (i16 < 19) {
                                                            if (strArr[i16].equalsIgnoreCase(sb7.toString())) {
                                                                z6 = true;
                                                            } else {
                                                                i16++;
                                                            }
                                                        }
                                                    }
                                                }
                                                z6 = false;
                                                if (!TextUtils.isEmpty(sb7)) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress4 = tL_messageMediaVenue2.geoAddress;
                                                    tL_geoPointAddress4.flags |= 4;
                                                    tL_geoPointAddress4.street = sb7.toString();
                                                }
                                                if (!z6) {
                                                    arrayList7.add(tL_messageMediaVenue2);
                                                    if (arrayList7.size() >= i2) {
                                                        gl.d3(new ks6((Object) cg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            cg6Var = cg6Var2;
                                            sb = sb2;
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                    }
                                    if (z5) {
                                        hashSet4 = hashSet6;
                                    } else {
                                        String sb8 = sb3.toString();
                                        hashSet4 = hashSet6;
                                        if (!hashSet4.contains(sb8)) {
                                            TLRPC.TL_messageMediaVenue tL_messageMediaVenue3 = new TLRPC.TL_messageMediaVenue();
                                            TLRPC.TL_geoPoint tL_geoPoint3 = new TLRPC.TL_geoPoint();
                                            tL_messageMediaVenue3.geo = tL_geoPoint3;
                                            tL_geoPoint3.lat = latitude;
                                            tL_geoPoint3._long = longitude;
                                            tL_messageMediaVenue3.query_id = -1L;
                                            tL_messageMediaVenue3.title = sb3.toString();
                                            tL_messageMediaVenue3.icon = "city";
                                            tL_messageMediaVenue3.emoji = og6.b(address3.getCountryCode());
                                            hashSet4.add(tL_messageMediaVenue3.title);
                                            tL_messageMediaVenue3.address = ue6.M0(2131747309, null);
                                            if (address != null) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress5 = new TL_stories.TL_geoPointAddress();
                                                tL_messageMediaVenue3.geoAddress = tL_geoPointAddress5;
                                                tL_geoPointAddress5.country_iso2 = address.getCountryCode();
                                                String locality3 = address.getLocality();
                                                if (TextUtils.isEmpty(locality3)) {
                                                    locality3 = address.getAdminArea();
                                                }
                                                if (TextUtils.isEmpty(locality3)) {
                                                    locality3 = address.getSubAdminArea();
                                                }
                                                String adminArea2 = address.getAdminArea();
                                                if (!TextUtils.isEmpty(adminArea2)) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress6 = tL_messageMediaVenue3.geoAddress;
                                                    tL_geoPointAddress6.state = adminArea2;
                                                    tL_geoPointAddress6.flags |= 1;
                                                }
                                                if (!TextUtils.isEmpty(locality3)) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress7 = tL_messageMediaVenue3.geoAddress;
                                                    tL_geoPointAddress7.city = locality3;
                                                    tL_geoPointAddress7.flags |= 2;
                                                }
                                            }
                                            arrayList7.add(tL_messageMediaVenue3);
                                            if (arrayList7.size() >= i2) {
                                                gl.d3(new ks6((Object) cg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                            }
                                        }
                                    }
                                    if (sb.length() > 0) {
                                        hashSet3 = hashSet5;
                                        if (hashSet3.contains(sb.toString())) {
                                            continue;
                                        } else {
                                            TLRPC.TL_messageMediaVenue tL_messageMediaVenue4 = new TLRPC.TL_messageMediaVenue();
                                            TLRPC.TL_geoPoint tL_geoPoint4 = new TLRPC.TL_geoPoint();
                                            tL_messageMediaVenue4.geo = tL_geoPoint4;
                                            tL_geoPoint4.lat = latitude;
                                            tL_geoPoint4._long = longitude;
                                            tL_messageMediaVenue4.query_id = -1L;
                                            tL_messageMediaVenue4.title = sb.toString();
                                            tL_messageMediaVenue4.icon = "country";
                                            tL_messageMediaVenue4.emoji = og6.b(address3.getCountryCode());
                                            hashSet3.add(tL_messageMediaVenue4.title);
                                            tL_messageMediaVenue4.address = ue6.M0(2131751711, null);
                                            if (address != null) {
                                                TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                tL_geoPointAddress8.country_iso2 = address.getCountryCode();
                                            }
                                            arrayList7.add(tL_messageMediaVenue4);
                                            if (arrayList7.size() >= i2) {
                                                gl.d3(new ks6((Object) cg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                            }
                                        }
                                    }
                                }
                                hashSet3 = hashSet5;
                            }
                        }
                        String subLocality = address3.getSubLocality();
                        if (TextUtils.isEmpty(subLocality)) {
                            String locality4 = address3.getLocality();
                            if (TextUtils.isEmpty(locality4) || TextUtils.equals(locality4, str7)) {
                                sb4 = null;
                                z2 = true;
                                if (TextUtils.isEmpty(str7)) {
                                }
                                StringBuilder sb52 = sb4;
                                countryName = address3.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                }
                                if (cg6Var2.e) {
                                }
                                hashSet3 = hashSet5;
                            } else {
                                if (sb4.length() > 0) {
                                    sb4.append(", ");
                                }
                                sb4.append(locality4);
                            }
                        } else {
                            if (sb4.length() > 0) {
                                sb4.append(", ");
                            }
                            sb4.append(subLocality);
                        }
                        z2 = false;
                        if (TextUtils.isEmpty(str7)) {
                        }
                        StringBuilder sb522 = sb4;
                        countryName = address3.getCountryName();
                        if (TextUtils.isEmpty(countryName)) {
                        }
                        if (cg6Var2.e) {
                        }
                        hashSet3 = hashSet5;
                    } else {
                        locale = locale2;
                        str3 = str;
                        list = fromLocationName2;
                        list2 = fromLocationName;
                        hashSet3 = hashSet;
                        hashSet4 = hashSet2;
                        i4 = i3;
                        cg6Var = cg6Var2;
                        i = i13;
                        str2 = str6;
                    }
                    i3 = i4 + 1;
                    hashSet2 = hashSet4;
                    hashSet = hashSet3;
                    locale2 = locale;
                    str = str3;
                    fromLocationName2 = list;
                    i13 = i;
                    fromLocationName = list2;
                    str6 = str2;
                    cg6Var2 = cg6Var;
                    address2 = null;
                }
                cg6Var = cg6Var2;
                i = i13;
                str2 = str6;
                gl.d3(new ks6((Object) cg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i17 = this.b;
                HashSet hashSet7 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(i17).j4(updates.users, false);
                    fg7.s1(i17).c4(updates.chats, false);
                    ArrayList z0 = fg7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    while (i6 < size2) {
                        Object obj2 = z0.get(i6);
                        i6++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj2).call;
                    }
                    if (LaunchActivity.H1 != null && groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        gqc.g(LaunchActivity.H1, i17, tL_inputGroupCall, false, groupCall, hashSet7);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    fg7.s1(i17).j4(groupcall.users, false);
                    fg7.s1(i17).c4(groupcall.chats, false);
                    if (LaunchActivity.H1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        gqc.g(LaunchActivity.H1, i17, tL_inputGroupCall2, false, groupCall2, hashSet7);
                        break;
                    }
                } else if (tL_error != null) {
                    p31.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                ne0 ne0Var = (ne0) this.d;
                ne0 ne0Var2 = (ne0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    TLRPC.User X1 = fg7.s1(i18).X1(Long.valueOf(jArr[0]));
                    bc0 bc0Var = new bc0((atb) null);
                    bc0Var.q(X1);
                    ne0Var.g(X1, bc0Var);
                } else {
                    TLRPC.Chat M0 = fg7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    bc0 bc0Var2 = new bc0((atb) null);
                    bc0Var2.p(M0);
                    ne0Var.g(M0, bc0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User X12 = fg7.s1(i18).X1(Long.valueOf(jArr[0]));
                    if (ne0Var2 != null) {
                        bc0 bc0Var3 = new bc0((atb) null);
                        bc0Var3.q(X12);
                        ne0Var2.g(X12, bc0Var3);
                    }
                    if (textView != null) {
                        textView.setText(rgc.r(X12));
                        break;
                    }
                } else {
                    TLRPC.Chat M02 = fg7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    if (ne0Var2 != null) {
                        bc0 bc0Var4 = new bc0((atb) null);
                        bc0Var4.p(M02);
                        ne0Var2.g(M02, bc0Var4);
                    }
                    if (textView != null) {
                        textView.setText(M02 != null ? M02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((ov1) this.c).A9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (TL_account.getWebPagePreview) this.f);
                break;
            case 9:
                yu1 yu1Var = (yu1) this.c;
                rq1 rq1Var = (rq1) this.d;
                rq1Var.b = yu1Var.a.getMessagesController().r0(-((TLRPC.Chat) this.e).id, this.b, new tu1(yu1Var, rq1Var, (ov1) this.f));
                break;
            case 10:
                yu1 yu1Var2 = (yu1) this.c;
                int i19 = this.b;
                z77 z77Var = (z77) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                ov1 ov1Var = yu1Var2.a;
                ov1Var.tb(i19, z77Var.e1(), true, z77.B0(z77Var.k) == ov1Var.d7 ? 1 : 0, true, 0, num, bArr, new iu1(yu1Var2, z77Var, (byte) 1));
                break;
            case 11:
                ((sf3) this.c).V0((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final xm3 xm3Var = (xm3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                qm3 qm3Var = xm3Var.k0;
                ArrayList arrayList11 = xm3Var.w0;
                int i21 = xm3Var.t0;
                xm3Var.E0--;
                if (i20 == xm3Var.e0) {
                    xm3Var.g0 = i20;
                    if (xm3Var.f0 != i20) {
                        qm3Var.b();
                    }
                    if (xm3Var.h0 != i20) {
                        xm3Var.J.clear();
                    }
                    xm3Var.O = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!xm3Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    boolean z8 = true;
                    int size3 = arrayList11.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) obj3;
                            fg7.s1(i21).i4(user, z8, false);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            fg7.s1(i21).a4(chat2, z8);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                fg7.s1(i21).f4((TLRPC.EncryptedChat) obj3, z8);
                            }
                            j = j4;
                        }
                        if (j == j4 || ((TLRPC.Dialog) fg7.s1(i21).R.f(j)) != null) {
                            j2 = j4;
                            j3 = j;
                        } else {
                            vi7 a0 = vi7.a0(i21);
                            j2 = j4;
                            j3 = j;
                            a0.a.c(new vh7(a0, j3, new oi7() { // from class: om3
                                @Override // oi7
                                public final void a(int i24) {
                                    int i25 = xm3.this.t0;
                                    if (i24 != -1) {
                                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                        long j5 = j;
                                        tL_dialog.id = j5;
                                        if (i24 != 0) {
                                            tL_dialog.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof TLRPC.Chat) {
                                            tL_dialog.flags = ae2.T((TLRPC.Chat) obj4) ? 1 : 0;
                                        }
                                        fg7.s1(i25).R.k(j5, tL_dialog);
                                        fg7.s1(i25).y.add(tL_dialog);
                                        fg7.s1(i25).h5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (xm3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            hk3 hk3Var = xm3Var.V;
                            boolean z9 = hk3Var != null && hk3Var.a() == j3;
                            int i24 = 0;
                            while (true) {
                                if (z9) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (i24 < size3) {
                                    wm3 wm3Var = (wm3) arrayList11.get(i24);
                                    if (wm3Var != null && wm3Var.c == j3) {
                                        z9 = true;
                                    }
                                    i24++;
                                }
                            }
                        }
                        z8 = true;
                        i23++;
                        j4 = j2;
                    }
                    fg7.s1(i21).j4(arrayList10, z8);
                    xm3Var.s = arrayList8;
                    xm3Var.H = arrayList9;
                    qm3Var.f(arrayList8, arrayList11);
                    xm3Var.f();
                    hk3 hk3Var2 = xm3Var.V;
                    if (hk3Var2 != null) {
                        hk3Var2.d(xm3Var.E0 > 0 ? z8 : false, z8);
                        xm3Var.V.c();
                        break;
                    }
                }
                break;
            case 13:
                a();
                break;
            case 14:
                b();
                break;
            case 15:
                c();
                break;
            case 16:
                d();
                break;
            case 17:
                e();
                break;
            case 18:
                f();
                break;
            case 19:
                g();
                break;
            case 20:
                h();
                break;
            case 21:
                i();
                break;
            case 22:
                j();
                break;
            case 23:
                k();
                break;
            case 24:
                l();
                break;
            case 25:
                m();
                break;
            case 26:
                n();
                break;
            case 27:
                o();
                break;
            case 28:
                p();
                break;
            default:
                m8b m8bVar = (m8b) this.c;
                int i25 = this.b;
                List list3 = (List) this.d;
                ArrayList arrayList12 = (ArrayList) this.e;
                pe8 pe8Var = (pe8) this.f;
                if (m8bVar.J != null && !m8bVar.E) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / m8bVar.J.getWidth(), 1.0f / m8bVar.J.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i25);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i26 = (i25 / 90) % 2;
                    Bitmap bitmap = m8bVar.J;
                    if (i26 != 0) {
                        matrix.postScale(bitmap.getHeight(), m8bVar.J.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), m8bVar.J.getHeight());
                    }
                    if (list3.isEmpty()) {
                        j8b j8bVar = new j8b(m8bVar);
                        j8bVar.h.set(0.0f, 0.0f, m8bVar.J.getWidth(), m8bVar.J.getHeight());
                        j8bVar.i.set(j8bVar.h);
                        matrix.mapRect(j8bVar.i);
                        j8bVar.c = i25;
                        Bitmap e2 = m8bVar.e(0, 0, m8bVar.J, false);
                        j8bVar.d = e2;
                        if (e2 == null) {
                            zd4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            break;
                        } else {
                            j8bVar.f = j8bVar.g();
                            m8b.d(j8bVar, m8bVar.U, m8bVar.V);
                            m8bVar.P = j8bVar.j;
                            m8bVar.Q = j8bVar.k;
                            arrayList12.add(j8bVar);
                            gl.d3(new hxa((Object) m8bVar, (Object) arrayList12, (Object) pe8Var, (Object) j8bVar, (byte) 5));
                            m8bVar.F = j8bVar;
                            m8bVar.E = true;
                            m8bVar.y = false;
                            break;
                        }
                    } else {
                        for (int i27 = 0; i27 < list3.size(); i27++) {
                            l8b l8bVar = (l8b) list3.get(i27);
                            j8b j8bVar2 = new j8b(m8bVar);
                            j8bVar2.h.set(l8bVar.b, l8bVar.c, r13 + l8bVar.d, r15 + l8bVar.e);
                            j8bVar2.i.set(j8bVar2.h);
                            matrix.mapRect(j8bVar2.i);
                            j8bVar2.c = i25;
                            Bitmap e3 = m8bVar.e(l8bVar.b, l8bVar.c, l8bVar.a, false);
                            j8bVar2.d = e3;
                            if (e3 != null) {
                                j8bVar2.f = j8bVar2.g();
                                m8b.d(j8bVar2, m8bVar.U, m8bVar.V);
                                m8bVar.P = j8bVar2.j;
                                m8bVar.Q = j8bVar2.k;
                                arrayList12.add(j8bVar2);
                            }
                        }
                        m8bVar.F = null;
                        m8bVar.E = true;
                        m8bVar.y = false;
                        gl.d3(new w1b((Object) m8bVar, (Object) arrayList12, (byte) 5));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ va7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ va7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ va7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ va7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
