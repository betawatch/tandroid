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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        fic ficVar;
        kw4 kw4Var;
        long j;
        kw4 kw4Var2;
        int i;
        ow4 ow4Var = (ow4) this.c;
        int i2 = this.b;
        kw4 kw4Var3 = (kw4) this.d;
        nw4[] nw4VarArr = (nw4[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            ow4Var.b.c = new jw4(ve6.M0(2131754284, null), ve6.M0(2131754277, null), ve6.M0(2131754272, null), ve6.M0(2131748934, null), ow4.o);
            ficVar = ow4Var.b.s(i2);
            try {
                pw4 pw4Var = ow4Var.b;
                ow4Var.m = (((kw4) pw4Var.e) == null || ((kc4) pw4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                ae4.g(th, true);
                kw4Var = ficVar == null ? (kw4) ficVar.c : (kw4) ow4Var.b.e;
                if (kw4Var == null) {
                }
                if (r11.a) {
                }
                if (kw4Var2 == null) {
                }
                Object[] objArr = new Object[nw4VarArr.length];
                if (kw4Var2 != null) {
                    while (i < nw4VarArr.length) {
                    }
                }
                gl.d3(new yaa(ow4Var, kw4Var2, r5, iArr, kw4Var, nw4VarArr, kw4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            ficVar = null;
        }
        kw4Var = ficVar == null ? (kw4) ficVar.c : (kw4) ow4Var.b.e;
        if (kw4Var == null) {
            j = elapsedRealtime;
            kw4Var2 = kw4Var;
        } else if (kw4Var3 == null) {
            j = elapsedRealtime;
            kw4Var2 = kw4.l;
        } else {
            j = elapsedRealtime;
            kw4Var2 = null;
        }
        if (r11.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(ficVar == null ? " no change" : (ficVar.a ? " full" : " incremental") + ", " + ficVar.b + " rows read, " + (kw4Var2.a.length + kw4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            ae4.b(sb.toString());
        }
        boolean z = kw4Var2 == null && kw4Var2 != kw4Var3;
        Object[] objArr2 = new Object[nw4VarArr.length];
        if (kw4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < nw4VarArr.length; i++) {
                try {
                    nw4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    ae4.g(th3, true);
                }
            }
        }
        gl.d3(new yaa(ow4Var, kw4Var2, z, iArr, kw4Var, nw4VarArr, kw4Var3, objArr2));
    }

    private final void b() {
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
            ugb.w();
            jc5 jc5Var = jc5.o5;
            if (jc5Var != null) {
                jc5Var.dismiss();
            }
            xv9 xv9Var = xv9.Q0;
            if (xv9Var != null) {
                xv9Var.dismiss();
            }
            if (gl.P1()) {
                launchActivity.p0.W(true, true);
                launchActivity.r0.W(true, true);
            }
            yk3 yk3Var = new yk3(l);
            yk3Var.E2 = launchActivity;
            ((ActionBarLayout) launchActivity.N()).U(yk3Var, !gl.P1() ? launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof mm6) : launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof mm6), false);
        }
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    private final void c() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        uj5 uj5Var = (uj5) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.C1;
        ArrayList arrayList = launchActivity.e0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            uj5Var.run();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = ve6.M0(R.string.AppName, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                hdVar.U = ve6.M0(2131750639, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                hdVar.U = ve6.M0(2131748822, null);
            } else {
                hdVar.U = ve6.M0(2131748821, null);
            }
            alertDialog$Builder.j(ve6.M0(2131747550, null), null);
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
            nr7.f(i).k(nr7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.N()).U(ov1Var, false, true);
        }
    }

    private final void d() {
        p31 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        uj5 uj5Var = (uj5) this.f;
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
                    pp4 pp4Var = new pp4(eVar, false);
                    pp4Var.P1 = -1;
                    pp4Var.T1 = "";
                    pp4Var.U1 = new ArrayList();
                    pp4Var.W1 = "";
                    pp4Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    pp4Var.Z1 = arrayList3;
                    pp4Var.q2 = -1;
                    pp4Var.t2 = -5;
                    pp4Var.O1 = str;
                    pp4Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        pp4Var.T1 = tL_textWithEntities.text;
                        pp4Var.U1 = tL_textWithEntities.entities;
                        pp4Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        pp4Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        pp4Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        pp4Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        pp4Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().G0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                lf7 lf7Var = (lf7) arrayList4.get(i2);
                                if (lf7Var.a == pp4Var.P1) {
                                    pp4Var.T1 = lf7Var.b;
                                    pp4Var.U1 = lf7Var.c;
                                    pp4Var.V1 = lf7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    pp4Var.V0();
                    eVar.showDialog(pp4Var);
                    uj5Var.run();
                    return;
                }
                b0 = p31.b0(eVar);
            } else {
                b0 = p31.b0(eVar);
            }
            uj5Var.run();
            return;
        } catch (Exception e) {
            ae4.g(e, true);
            return;
        }
        nsb.y(null, 2131747932, b0, null);
    }

    private final void e() {
        ((i96) this.c).v((String) this.d, this.b + 1, (String) this.e, (String) this.f);
    }

    private final void f() {
        gk6 gk6Var = (gk6) this.c;
        String str = (String) this.d;
        String str2 = (String) this.e;
        String str3 = (String) this.f;
        ArrayList arrayList = new ArrayList();
        j5 j5Var = new j5();
        j5Var.b = "inapp";
        j5Var.a = str;
        arrayList.add(j5Var.a());
        ae4.b("LoginBilling querying \"" + str + "\" product");
        ni0.h().o(arrayList, new dg(gk6Var, str, str2, str3, this.b));
    }

    private final void g() {
        j37 j37Var = (j37) this.c;
        Pair pair = (Pair) this.d;
        j37Var.b.i.O(((Integer) pair.first).intValue(), (z27) pair.second, (pd6) this.e, (nw6) this.f, this.b);
    }

    private final void h() {
        nr7 nr7Var = (nr7) this.c;
        View view = (View) this.d;
        gr7 gr7Var = (gr7) this.e;
        fr7 fr7Var = (fr7) this.f;
        view.removeOnAttachStateChangeListener(gr7Var);
        nr7Var.n(fr7Var, this.b);
    }

    private final void i() {
        e0a e0aVar = (e0a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == e0aVar.F) {
            e0aVar.d = arrayList;
            e0aVar.e = arrayList2;
            e0aVar.I = arrayList3;
            e0aVar.f.f(arrayList, null);
            e0aVar.E = false;
            e0aVar.f();
            e0aVar.F();
        }
    }

    private final void j() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        shc shcVar = (shc) this.e;
        TL_account.updateEmojiStatus updateemojistatus = (TL_account.updateEmojiStatus) this.f;
        if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            shcVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        TLRPC.User f = bgc.h(i).f();
        if (f != null) {
            f.emoji_status = updateemojistatus.emoji_status;
            nr7.f(i).k(nr7.p5, f);
            fg7.s1(i).x5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        shcVar.a(null);
    }

    private final void k() {
        int i;
        ksa ksaVar = (ksa) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        a87 a87Var = (a87) this.e;
        yc2 yc2Var = (yc2) this.f;
        int[] iArr = ksaVar.e;
        RLottieNative[] rLottieNativeArr = ksaVar.g1;
        if (ksaVar.X0) {
            gl.d3(new isa(ksaVar, (byte) 2));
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
                    vd4.H(bgc.t0);
                    String w2 = gl.w2(vd4.L(document, null, true, true), 0);
                    if (TextUtils.isEmpty(w2)) {
                        gl.d3(new jsa(document, i, a87Var, yc2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(w2, iArr, null, null);
                        ksaVar.h1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            gl.d3(new isa(ksaVar, (byte) 3));
        } else {
            gl.d3(new q79((Object) ksaVar, i, (Object) yc2Var, (byte) 11));
        }
    }

    private final void l() {
        o51 o51Var = (o51) this.c;
        yx0[] yx0VarArr = (yx0[]) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        o51Var.setLoading(false);
        yx0 yx0Var = yx0VarArr[0];
        if (yx0Var != null) {
            yx0Var.dismiss();
        }
        i2b.v(this.b, false).P();
        e S = LaunchActivity.S();
        if (S != null) {
            p31.b0(S).V(Collections.singletonList(tLObject), ve6.M0(2131744628, null), gl.T2(ve6.a0(null, null, 2131744627, str)), null).k(false);
        }
    }

    private final void m() {
        l8b l8bVar = (l8b) this.c;
        int i = this.b;
        List list = (List) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        oe8 oe8Var = (oe8) this.f;
        if (l8bVar.J == null || l8bVar.E) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f / l8bVar.J.getWidth(), 1.0f / l8bVar.J.getHeight());
        matrix.postTranslate(-0.5f, -0.5f);
        matrix.postRotate(i);
        matrix.postTranslate(0.5f, 0.5f);
        int i2 = (i / 90) % 2;
        Bitmap bitmap = l8bVar.J;
        if (i2 != 0) {
            matrix.postScale(bitmap.getHeight(), l8bVar.J.getWidth());
        } else {
            matrix.postScale(bitmap.getWidth(), l8bVar.J.getHeight());
        }
        if (list.isEmpty()) {
            i8b i8bVar = new i8b(l8bVar);
            i8bVar.h.set(0.0f, 0.0f, l8bVar.J.getWidth(), l8bVar.J.getHeight());
            i8bVar.i.set(i8bVar.h);
            matrix.mapRect(i8bVar.i);
            i8bVar.c = i;
            Bitmap e = l8bVar.e(0, 0, l8bVar.J, false);
            i8bVar.d = e;
            if (e == null) {
                ae4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                return;
            }
            i8bVar.f = i8bVar.g();
            l8b.d(i8bVar, l8bVar.U, l8bVar.V);
            l8bVar.P = i8bVar.j;
            l8bVar.Q = i8bVar.k;
            arrayList.add(i8bVar);
            gl.d3(new gxa((Object) l8bVar, (Object) arrayList, (Object) oe8Var, (Object) i8bVar, (byte) 5));
            l8bVar.F = i8bVar;
            l8bVar.E = true;
            l8bVar.y = false;
            return;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            k8b k8bVar = (k8b) list.get(i3);
            i8b i8bVar2 = new i8b(l8bVar);
            i8bVar2.h.set(k8bVar.b, k8bVar.c, r10 + k8bVar.d, r12 + k8bVar.e);
            i8bVar2.i.set(i8bVar2.h);
            matrix.mapRect(i8bVar2.i);
            i8bVar2.c = i;
            Bitmap e2 = l8bVar.e(k8bVar.b, k8bVar.c, k8bVar.a, false);
            i8bVar2.d = e2;
            if (e2 != null) {
                i8bVar2.f = i8bVar2.g();
                l8b.d(i8bVar2, l8bVar.U, l8bVar.V);
                l8bVar.P = i8bVar2.j;
                l8bVar.Q = i8bVar2.k;
                arrayList.add(i8bVar2);
            }
        }
        l8bVar.F = null;
        l8bVar.E = true;
        l8bVar.y = false;
        gl.d3(new y1b(l8bVar, arrayList, (byte) 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0593 A[Catch: Exception -> 0x0902, TryCatch #4 {Exception -> 0x0902, blocks: (B:252:0x053c, B:254:0x0546, B:256:0x054c, B:257:0x054f, B:259:0x058d, B:261:0x0593, B:263:0x0599, B:264:0x059c, B:266:0x05a1, B:268:0x05a7, B:269:0x05aa, B:272:0x05b4, B:274:0x05be, B:276:0x05ce, B:278:0x05da, B:280:0x05e6, B:283:0x062e, B:285:0x0634, B:286:0x0637, B:288:0x0640, B:289:0x0643, B:290:0x064d, B:293:0x0657, B:299:0x066a, B:301:0x0670, B:309:0x06a1, B:311:0x06a7, B:425:0x05f6, B:427:0x0606, B:429:0x0610, B:431:0x0629, B:437:0x0555, B:439:0x055f, B:441:0x0565, B:442:0x0568, B:443:0x056c, B:445:0x0576, B:447:0x057c, B:449:0x0582, B:450:0x0585), top: B:251:0x053c }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05be A[Catch: Exception -> 0x0902, TryCatch #4 {Exception -> 0x0902, blocks: (B:252:0x053c, B:254:0x0546, B:256:0x054c, B:257:0x054f, B:259:0x058d, B:261:0x0593, B:263:0x0599, B:264:0x059c, B:266:0x05a1, B:268:0x05a7, B:269:0x05aa, B:272:0x05b4, B:274:0x05be, B:276:0x05ce, B:278:0x05da, B:280:0x05e6, B:283:0x062e, B:285:0x0634, B:286:0x0637, B:288:0x0640, B:289:0x0643, B:290:0x064d, B:293:0x0657, B:299:0x066a, B:301:0x0670, B:309:0x06a1, B:311:0x06a7, B:425:0x05f6, B:427:0x0606, B:429:0x0610, B:431:0x0629, B:437:0x0555, B:439:0x055f, B:441:0x0565, B:442:0x0568, B:443:0x056c, B:445:0x0576, B:447:0x057c, B:449:0x0582, B:450:0x0585), top: B:251:0x053c }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0657 A[Catch: Exception -> 0x0902, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0902, blocks: (B:252:0x053c, B:254:0x0546, B:256:0x054c, B:257:0x054f, B:259:0x058d, B:261:0x0593, B:263:0x0599, B:264:0x059c, B:266:0x05a1, B:268:0x05a7, B:269:0x05aa, B:272:0x05b4, B:274:0x05be, B:276:0x05ce, B:278:0x05da, B:280:0x05e6, B:283:0x062e, B:285:0x0634, B:286:0x0637, B:288:0x0640, B:289:0x0643, B:290:0x064d, B:293:0x0657, B:299:0x066a, B:301:0x0670, B:309:0x06a1, B:311:0x06a7, B:425:0x05f6, B:427:0x0606, B:429:0x0610, B:431:0x0629, B:437:0x0555, B:439:0x055f, B:441:0x0565, B:442:0x0568, B:443:0x056c, B:445:0x0576, B:447:0x057c, B:449:0x0582, B:450:0x0585), top: B:251:0x053c }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x07f8 A[Catch: Exception -> 0x0934, TryCatch #3 {Exception -> 0x0934, blocks: (B:314:0x06bd, B:316:0x06ca, B:317:0x06d9, B:319:0x06dd, B:321:0x06f4, B:322:0x06f8, B:324:0x06fe, B:325:0x0702, B:327:0x0711, B:328:0x0724, B:330:0x072a, B:332:0x0736, B:334:0x0740, B:336:0x074e, B:337:0x0754, B:339:0x075a, B:341:0x0764, B:343:0x0772, B:344:0x0776, B:346:0x077c, B:348:0x0786, B:350:0x0794, B:351:0x0798, B:353:0x079e, B:355:0x07a4, B:357:0x07ae, B:359:0x07b4, B:360:0x07b7, B:361:0x07bc, B:364:0x07c3, B:366:0x07c9, B:371:0x07dc, B:373:0x07e2, B:375:0x07f8, B:382:0x080d, B:384:0x0817, B:386:0x0850, B:388:0x0867, B:389:0x086b, B:391:0x0871, B:392:0x0875, B:394:0x087f, B:395:0x0889, B:397:0x088f, B:398:0x0899, B:401:0x08a2, B:403:0x08a8, B:405:0x08b2, B:407:0x08eb, B:408:0x08f8, B:368:0x07d8, B:421:0x06d2), top: B:313:0x06bd }] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x05b1  */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v101 */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v108 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [int] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r9v21, types: [l0a, rm3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e Q;
        boolean z;
        String lowerCase;
        dg6 dg6Var;
        int i;
        String str2;
        int i2;
        List<Address> fromLocationName;
        List<Address> fromLocationName2;
        HashSet hashSet;
        HashSet hashSet2;
        int i3;
        byte b;
        Address address;
        Locale locale;
        String str3;
        List<Address> list;
        byte b2;
        List<Address> list2;
        int i4;
        byte b3;
        byte b4;
        String countryName;
        byte b5;
        byte b6;
        StringBuilder sb;
        StringBuilder sb2;
        Address address2;
        byte b7;
        String str4;
        int i5;
        final long j;
        boolean z2;
        long j2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        str = "";
        byte b8 = 2;
        long j3 = 0;
        Address address3 = null;
        byte b9 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                fg7 fg7Var = (fg7) this.c;
                u54 u54Var = (u54) this.d;
                u54Var.b(fg7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                gl.d3(new xb7(fg7Var, u54Var, (byte) 1));
                break;
            case 1:
                int i6 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.E1 && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    p76 p76Var = new p76(11, i6, null, Q.getParentActivity(), Q);
                    p76Var.o1(chat, arrayList, arrayList2, arrayList3, null);
                    p76Var.show();
                    break;
                }
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                TLRPC.TL_help_support tL_help_support = (TLRPC.TL_help_support) this.d;
                hd hdVar = (hd) this.e;
                int i7 = this.b;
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
                    ae4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(tL_help_support.user);
                vi7.a0(i7).n1(arrayList4, null, z, z);
                fg7.s1(i7).i4(tL_help_support.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", tL_help_support.user.id);
                eVar.presentFragment(new ov1(bundle));
                break;
            case 3:
                hd[] hdVarArr = (hd[]) this.c;
                int[] iArr = (int[]) this.d;
                int i8 = this.b;
                vm1 vm1Var = (vm1) this.e;
                e eVar2 = (e) this.f;
                byte b10 = 0;
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    hdVar2.setOnCancelListener(new df(iArr, i8, vm1Var, b10));
                    eVar2.showDialog(hdVarArr[0]);
                    break;
                }
                break;
            case 4:
                o oVar = (o) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                String str5 = (String) this.f;
                int i9 = this.b;
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = arrayList5.get(i10);
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) hashMap.get(obj);
                    if (obj instanceof TL_iv.RichText) {
                        TL_iv.RichText richText = (TL_iv.RichText) obj;
                        CharSequence z4 = o.z(oVar, oVar.v0[0].c.F, null, richText, richText, pageBlock, 1000);
                        if (!TextUtils.isEmpty(z4)) {
                            lowerCase = z4.toString().toLowerCase();
                        }
                        lowerCase = null;
                    } else {
                        if (obj instanceof String) {
                            lowerCase = ((String) obj).toLowerCase();
                        }
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        int i11 = 0;
                        while (true) {
                            int indexOf = lowerCase.indexOf(str5, i11);
                            if (indexOf >= 0) {
                                int length = str5.length() + indexOf;
                                if (indexOf == 0 || gl.J1(lowerCase.charAt(indexOf - 1))) {
                                    nw nwVar = new nw();
                                    nwVar.a = indexOf;
                                    nwVar.c = pageBlock;
                                    nwVar.b = obj;
                                    arrayList6.add(nwVar);
                                }
                                i11 = length;
                            }
                        }
                    }
                }
                gl.d3(new ls6((Object) oVar, i9, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                dg6 dg6Var2 = (dg6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                dg6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = dg6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = dg6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    i3 = 0;
                } catch (Exception unused) {
                }
                while (i3 < fromLocationName.size()) {
                    Address address4 = fromLocationName.get(i3);
                    if (fromLocationName2 != null) {
                        b = b8;
                        if (i3 < fromLocationName2.size()) {
                            address = fromLocationName2.get(i3);
                            if (address4.hasLatitude() || !address4.hasLongitude()) {
                                locale = locale2;
                                str3 = str;
                                list = fromLocationName2;
                                b2 = b9;
                                list2 = fromLocationName;
                                dg6Var = dg6Var2;
                                i = i12;
                                str2 = str6;
                                i4 = i3;
                            } else {
                                b2 = b9;
                                list2 = fromLocationName;
                                double latitude = address4.getLatitude();
                                double longitude = address4.getLongitude();
                                StringBuilder sb3 = new StringBuilder();
                                locale = locale2;
                                StringBuilder sb4 = new StringBuilder();
                                str3 = str;
                                StringBuilder sb5 = new StringBuilder();
                                String locality = address4.getLocality();
                                if (TextUtils.isEmpty(locality)) {
                                    locality = address4.getAdminArea();
                                }
                                Address address5 = address;
                                String str7 = locality;
                                if (address5 != null && TextUtils.isEmpty(address5.getLocality())) {
                                    address5.getAdminArea();
                                }
                                list = fromLocationName2;
                                String thoroughfare = address4.getThoroughfare();
                                i = i12;
                                if (TextUtils.isEmpty(thoroughfare)) {
                                    str2 = str6;
                                } else {
                                    str2 = str6;
                                    try {
                                    } catch (Exception unused2) {
                                        dg6Var = dg6Var2;
                                    }
                                    if (!TextUtils.equals(thoroughfare, address4.getAdminArea())) {
                                        if (sb5.length() > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(thoroughfare);
                                        b3 = 0;
                                        if (TextUtils.isEmpty(str7)) {
                                            b4 = b2;
                                        } else {
                                            if (sb4.length() > 0) {
                                                sb4.append(", ");
                                            }
                                            sb4.append(str7);
                                            if (sb5 != null) {
                                                if (sb5.length() > 0) {
                                                    sb5.append(", ");
                                                }
                                                sb5.append(str7);
                                            }
                                            b4 = 0;
                                        }
                                        StringBuilder sb6 = sb5;
                                        countryName = address4.getCountryName();
                                        if (TextUtils.isEmpty(countryName)) {
                                            b5 = b3;
                                            b6 = b4;
                                            i4 = i3;
                                        } else {
                                            b5 = b3;
                                            b6 = b4;
                                            if ("US".equals(address4.getCountryCode()) || "AE".equals(address4.getCountryCode()) || ("GB".equals(address4.getCountryCode()) && "en".equals(locale.getLanguage()))) {
                                                String[] split = countryName.split(" ");
                                                int length2 = split.length;
                                                i4 = i3;
                                                str4 = str3;
                                                int i13 = 0;
                                                while (i13 < length2) {
                                                    int i14 = i13;
                                                    String str8 = split[i14];
                                                    if (str8.length() > 0) {
                                                        i5 = length2;
                                                        str4 = str4 + str8.charAt(0);
                                                    } else {
                                                        i5 = length2;
                                                    }
                                                    i13 = i14 + 1;
                                                    length2 = i5;
                                                }
                                            } else {
                                                i4 = i3;
                                                str4 = countryName;
                                            }
                                            if (sb4.length() > 0) {
                                                sb4.append(", ");
                                            }
                                            sb4.append(str4);
                                            if (sb3.length() > 0) {
                                                sb3.append(", ");
                                            }
                                            sb3.append(countryName);
                                        }
                                        if (dg6Var2.e) {
                                            StringBuilder sb7 = new StringBuilder();
                                            try {
                                                String addressLine = address4.getAddressLine(0);
                                                if (!TextUtils.isEmpty(addressLine)) {
                                                    sb7.append(addressLine);
                                                }
                                            } catch (Exception unused3) {
                                            }
                                            if (sb7.length() > 0) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue.geo = tL_geoPoint;
                                                tL_geoPoint.lat = latitude;
                                                tL_geoPoint._long = longitude;
                                                tL_messageMediaVenue.query_id = -1L;
                                                tL_messageMediaVenue.title = sb7.toString();
                                                tL_messageMediaVenue.icon = "pin";
                                                tL_messageMediaVenue.address = ve6.M0(2131747321, null);
                                                arrayList7.add(tL_messageMediaVenue);
                                            }
                                            dg6Var = dg6Var2;
                                        } else {
                                            if (sb6 == null || sb6.length() <= 0) {
                                                sb = sb3;
                                                dg6Var = dg6Var2;
                                                sb2 = sb4;
                                                address2 = address4;
                                            } else {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                                sb = sb3;
                                                TLRPC.TL_geoPoint tL_geoPoint2 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue2.geo = tL_geoPoint2;
                                                tL_geoPoint2.lat = latitude;
                                                tL_geoPoint2._long = longitude;
                                                dg6Var = dg6Var2;
                                                try {
                                                    tL_messageMediaVenue2.query_id = -1L;
                                                    tL_messageMediaVenue2.title = sb6.toString();
                                                    tL_messageMediaVenue2.icon = "pin";
                                                    tL_messageMediaVenue2.address = b5 != 0 ? ve6.M0(2131747314, null) : ve6.M0(2131747179, null);
                                                } catch (Exception unused4) {
                                                }
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue2.geoAddress = tL_geoPointAddress;
                                                    tL_geoPointAddress.country_iso2 = address5.getCountryCode();
                                                    String locality2 = address5.getLocality();
                                                    if (TextUtils.isEmpty(locality2)) {
                                                        locality2 = address5.getAdminArea();
                                                    }
                                                    if (TextUtils.isEmpty(locality2)) {
                                                        locality2 = address5.getSubAdminArea();
                                                    }
                                                    String adminArea = address5.getAdminArea();
                                                    StringBuilder sb8 = new StringBuilder();
                                                    if (TextUtils.isEmpty(adminArea)) {
                                                        sb2 = sb4;
                                                        address2 = address4;
                                                    } else {
                                                        sb2 = sb4;
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress2 = tL_messageMediaVenue2.geoAddress;
                                                        tL_geoPointAddress2.state = adminArea;
                                                        address2 = address4;
                                                        tL_geoPointAddress2.flags |= 1;
                                                    }
                                                    if (!TextUtils.isEmpty(locality2)) {
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress3 = tL_messageMediaVenue2.geoAddress;
                                                        tL_geoPointAddress3.city = locality2;
                                                        tL_geoPointAddress3.flags |= 2;
                                                    }
                                                    if (b5 == 0) {
                                                        String thoroughfare2 = (TextUtils.equals(address5.getThoroughfare(), str7) || TextUtils.equals(address5.getThoroughfare(), address5.getCountryName())) ? null : address5.getThoroughfare();
                                                        if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address5.getSubLocality(), str7) && !TextUtils.equals(address5.getSubLocality(), address5.getCountryName())) {
                                                            thoroughfare2 = address5.getSubLocality();
                                                        }
                                                        if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address5.getLocality(), str7) && !TextUtils.equals(address5.getLocality(), address5.getCountryName())) {
                                                            thoroughfare2 = address5.getLocality();
                                                        }
                                                        if (TextUtils.isEmpty(thoroughfare2) || TextUtils.equals(thoroughfare2, adminArea) || TextUtils.equals(thoroughfare2, address5.getCountryName())) {
                                                            sb8 = null;
                                                        } else {
                                                            if (sb8.length() > 0) {
                                                                sb8.append(", ");
                                                            }
                                                            sb8.append(thoroughfare2);
                                                        }
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                            int i15 = 0;
                                                            while (true) {
                                                                String[] strArr = pg6.Q;
                                                                if (i15 < 19) {
                                                                    if (strArr[i15].equalsIgnoreCase(sb8.toString())) {
                                                                        b7 = b2;
                                                                    } else {
                                                                        i15++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        b7 = 0;
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                            TL_stories.TL_geoPointAddress tL_geoPointAddress4 = tL_messageMediaVenue2.geoAddress;
                                                            tL_geoPointAddress4.flags |= 4;
                                                            tL_geoPointAddress4.street = sb8.toString();
                                                        }
                                                        if (b7 == 0) {
                                                            arrayList7.add(tL_messageMediaVenue2);
                                                            if (arrayList7.size() >= i2) {
                                                                gl.d3(new ls6((Object) dg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    sb2 = sb4;
                                                    address2 = address4;
                                                }
                                                b7 = 0;
                                                if (b7 == 0) {
                                                }
                                            }
                                            if (b6 == 0 && !hashSet2.contains(sb2.toString())) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue3 = new TLRPC.TL_messageMediaVenue();
                                                TLRPC.TL_geoPoint tL_geoPoint3 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue3.geo = tL_geoPoint3;
                                                tL_geoPoint3.lat = latitude;
                                                tL_geoPoint3._long = longitude;
                                                tL_messageMediaVenue3.query_id = -1L;
                                                tL_messageMediaVenue3.title = sb2.toString();
                                                tL_messageMediaVenue3.icon = "city";
                                                tL_messageMediaVenue3.emoji = pg6.b(address2.getCountryCode());
                                                hashSet2.add(tL_messageMediaVenue3.title);
                                                tL_messageMediaVenue3.address = ve6.M0(2131747314, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress5 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue3.geoAddress = tL_geoPointAddress5;
                                                    tL_geoPointAddress5.country_iso2 = address5.getCountryCode();
                                                    String locality3 = address5.getLocality();
                                                    if (TextUtils.isEmpty(locality3)) {
                                                        locality3 = address5.getAdminArea();
                                                    }
                                                    if (TextUtils.isEmpty(locality3)) {
                                                        locality3 = address5.getSubAdminArea();
                                                    }
                                                    String adminArea2 = address5.getAdminArea();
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
                                                    gl.d3(new ls6((Object) dg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                            if (sb.length() > 0 && !hashSet.contains(sb.toString())) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue4 = new TLRPC.TL_messageMediaVenue();
                                                TLRPC.TL_geoPoint tL_geoPoint4 = new TLRPC.TL_geoPoint();
                                                tL_messageMediaVenue4.geo = tL_geoPoint4;
                                                tL_geoPoint4.lat = latitude;
                                                tL_geoPoint4._long = longitude;
                                                tL_messageMediaVenue4.query_id = -1L;
                                                tL_messageMediaVenue4.title = sb.toString();
                                                tL_messageMediaVenue4.icon = "country";
                                                tL_messageMediaVenue4.emoji = pg6.b(address2.getCountryCode());
                                                hashSet.add(tL_messageMediaVenue4.title);
                                                tL_messageMediaVenue4.address = ve6.M0(2131751711, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                    tL_geoPointAddress8.country_iso2 = address5.getCountryCode();
                                                }
                                                arrayList7.add(tL_messageMediaVenue4);
                                                if (arrayList7.size() >= i2) {
                                                    gl.d3(new ls6((Object) dg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                        }
                                    }
                                }
                                String subLocality = address4.getSubLocality();
                                if (TextUtils.isEmpty(subLocality)) {
                                    String locality4 = address4.getLocality();
                                    if (TextUtils.isEmpty(locality4) || TextUtils.equals(locality4, str7)) {
                                        b3 = b2;
                                        sb5 = null;
                                        if (TextUtils.isEmpty(str7)) {
                                        }
                                        StringBuilder sb62 = sb5;
                                        countryName = address4.getCountryName();
                                        if (TextUtils.isEmpty(countryName)) {
                                        }
                                        if (dg6Var2.e) {
                                        }
                                    } else {
                                        if (sb5.length() > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(locality4);
                                    }
                                } else {
                                    if (sb5.length() > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(subLocality);
                                }
                                b3 = 0;
                                if (TextUtils.isEmpty(str7)) {
                                }
                                StringBuilder sb622 = sb5;
                                countryName = address4.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                }
                                if (dg6Var2.e) {
                                }
                            }
                            i3 = i4 + 1;
                            fromLocationName = list2;
                            b8 = b;
                            b9 = b2;
                            locale2 = locale;
                            str = str3;
                            fromLocationName2 = list;
                            str6 = str2;
                            i12 = i;
                            dg6Var2 = dg6Var;
                            address3 = null;
                        }
                    } else {
                        b = b8;
                    }
                    address = address3;
                    if (address4.hasLatitude()) {
                    }
                    locale = locale2;
                    str3 = str;
                    list = fromLocationName2;
                    b2 = b9;
                    list2 = fromLocationName;
                    dg6Var = dg6Var2;
                    i = i12;
                    str2 = str6;
                    i4 = i3;
                    i3 = i4 + 1;
                    fromLocationName = list2;
                    b8 = b;
                    b9 = b2;
                    locale2 = locale;
                    str = str3;
                    fromLocationName2 = list;
                    str6 = str2;
                    i12 = i;
                    dg6Var2 = dg6Var;
                    address3 = null;
                }
                dg6Var = dg6Var2;
                i = i12;
                str2 = str6;
                gl.d3(new ls6((Object) dg6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(i16).j4(updates.users, false);
                    fg7.s1(i16).c4(updates.chats, false);
                    ArrayList z0 = fg7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = z0.size();
                    TLRPC.GroupCall groupCall = null;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj2 = z0.get(i17);
                        i17++;
                        groupCall = ((TL_update.TL_updateGroupCall) obj2).call;
                    }
                    if (LaunchActivity.H1 != null && groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        dqc.g(LaunchActivity.H1, i16, tL_inputGroupCall, false, groupCall, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    fg7.s1(i16).j4(groupcall.users, false);
                    fg7.s1(i16).c4(groupcall.chats, false);
                    if (LaunchActivity.H1 != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall2.id = groupCall2.id;
                        tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                        dqc.g(LaunchActivity.H1, i16, tL_inputGroupCall2, false, groupCall2, hashSet3);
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
                    bc0 bc0Var = new bc0((ysb) null);
                    bc0Var.q(X1);
                    ne0Var.g(X1, bc0Var);
                } else {
                    TLRPC.Chat M0 = fg7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    bc0 bc0Var2 = new bc0((ysb) null);
                    bc0Var2.p(M0);
                    ne0Var.g(M0, bc0Var2);
                }
                if (jArr[0] >= 0) {
                    TLRPC.User X12 = fg7.s1(i18).X1(Long.valueOf(jArr[0]));
                    if (ne0Var2 != null) {
                        bc0 bc0Var3 = new bc0((ysb) null);
                        bc0Var3.q(X12);
                        ne0Var2.g(X12, bc0Var3);
                    }
                    if (textView != null) {
                        textView.setText(ogc.r(X12));
                        break;
                    }
                } else {
                    TLRPC.Chat M02 = fg7.s1(i18).M0(Long.valueOf(-jArr[0]));
                    if (ne0Var2 != null) {
                        bc0 bc0Var4 = new bc0((ysb) null);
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
                ((ov1) this.c).z9(this.b, (Boolean) this.d, (TLRPC.WebPage) this.e, (TL_account.getWebPagePreview) this.f);
                break;
            case 9:
                yu1 yu1Var = (yu1) this.c;
                rq1 rq1Var = (rq1) this.d;
                rq1Var.b = yu1Var.a.getMessagesController().r0(-((TLRPC.Chat) this.e).id, this.b, new tu1(yu1Var, rq1Var, (ov1) this.f));
                break;
            case 10:
                yu1 yu1Var2 = (yu1) this.c;
                int i19 = this.b;
                a87 a87Var = (a87) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                ov1 ov1Var = yu1Var2.a;
                ov1Var.sb(i19, a87Var.e1(), true, a87.B0(a87Var.k) == ov1Var.d7 ? 1 : 0, true, 0, num, bArr, new iu1(yu1Var2, a87Var, b9));
                break;
            case 11:
                ((sf3) this.c).V0((TLObject) this.d, (TLRPC.InputPeer) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final ym3 ym3Var = (ym3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ?? r9 = ym3Var.k0;
                ?? r10 = ym3Var.w0;
                int i21 = ym3Var.t0;
                ym3Var.E0--;
                if (i20 == ym3Var.e0) {
                    ym3Var.g0 = i20;
                    if (ym3Var.f0 != i20) {
                        r9.b();
                    }
                    if (ym3Var.h0 != i20) {
                        ym3Var.J.clear();
                    }
                    ym3Var.O = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!ym3Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    int size3 = r10.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) obj3;
                            fg7.s1(i21).i4(user, true, z3);
                            j = user.id;
                        } else if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            fg7.s1(i21).a4(chat2, true);
                            j = -chat2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                fg7.s1(i21).f4((TLRPC.EncryptedChat) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((TLRPC.Dialog) fg7.s1(i21).R.f(j)) != null) {
                            z2 = z3;
                            j2 = j;
                        } else {
                            vi7 a0 = vi7.a0(i21);
                            z2 = z3;
                            j2 = j;
                            a0.a.c(new wh7(a0, j2, new pi7() { // from class: pm3
                                @Override // pi7
                                public final void a(int i24) {
                                    int i25 = ym3.this.t0;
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
                        if (ym3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            hk3 hk3Var = ym3Var.V;
                            ?? r5 = z2;
                            char c = (hk3Var == null || hk3Var.a() != j2) ? z2 : 1;
                            while (true) {
                                if (c != 0) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (r5 < size3) {
                                    xm3 xm3Var = (xm3) r10.get(r5);
                                    if (xm3Var != null && xm3Var.c == j2) {
                                        c = 1;
                                    }
                                    c = c;
                                    r5++;
                                }
                            }
                        }
                        i23++;
                        j3 = j4;
                        z3 = z2;
                    }
                    boolean z5 = z3;
                    fg7.s1(i21).j4(arrayList10, true);
                    ym3Var.s = arrayList8;
                    ym3Var.H = arrayList9;
                    r9.f(arrayList8, r10);
                    ym3Var.f();
                    hk3 hk3Var2 = ym3Var.V;
                    if (hk3Var2 != null) {
                        hk3Var2.d(ym3Var.E0 > 0 ? true : z5, true);
                        ym3Var.V.c();
                        break;
                    }
                }
                break;
            case 13:
                int i24 = this.b;
                int[] iArr2 = (int[]) this.c;
                vo3 vo3Var = (vo3) this.d;
                vd4 vd4Var = (vd4) this.e;
                TLRPC.Document document = (TLRPC.Document) this.f;
                nr7 f = nr7.f(i24);
                for (int i25 = 0; i25 < 3; i25++) {
                    f.a(vo3Var, iArr2[i25]);
                }
                vd4Var.Z(document, "speech_model", 3, 1);
                break;
            case 14:
                ac4 ac4Var = (ac4) this.c;
                int[] iArr3 = (int[]) this.d;
                int i26 = this.b;
                TLMethod tLMethod = (TLMethod) this.e;
                af afVar = (af) this.f;
                int k = cc4.k(ac4Var.a, i26, tLMethod, new xe(afVar, (byte) 25), 0);
                iArr3[0] = k;
                if (k == 0) {
                    cc4.e.postRunnable(new zb4(afVar, b8), 0L);
                    break;
                }
                break;
            case 15:
                a();
                break;
            case 16:
                n05 n05Var = (n05) this.c;
                Context context = (Context) this.d;
                int i27 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                shc shcVar = (shc) this.f;
                long j5 = n05Var.S1;
                tz4 tz4Var = new tz4(n05Var, shcVar, b8);
                boolean z6 = starGift.limited;
                new yz4(n05Var, context, i27, starGift, j5, tz4Var, z6 && (disallowedGiftsSettings2 = n05Var.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts, z6 && (disallowedGiftsSettings = n05Var.R1) != null && disallowedGiftsSettings.disallow_unique_stargifts).show();
                break;
            case 17:
                b();
                break;
            case 18:
                c();
                break;
            case 19:
                d();
                break;
            case 20:
                e();
                break;
            case 21:
                f();
                break;
            case 22:
                g();
                break;
            case 23:
                h();
                break;
            case 24:
                i();
                break;
            case 25:
                j();
                break;
            case 26:
                k();
                break;
            case 27:
                l();
                break;
            case 28:
                m();
                break;
            default:
                gpb gpbVar = (gpb) this.c;
                int i28 = this.b;
                ArrayList arrayList11 = (ArrayList) this.d;
                gl6 gl6Var = (gl6) this.e;
                gl6 gl6Var2 = (gl6) this.f;
                ArrayList arrayList12 = gpbVar.o;
                gl6 gl6Var3 = gpbVar.i;
                gl6 gl6Var4 = gpbVar.h;
                ArrayList arrayList13 = gpbVar.g;
                if (i28 == gpbVar.c) {
                    arrayList13.clear();
                    arrayList13.addAll(arrayList11);
                    gl6Var4.b();
                    for (int i29 = 0; i29 < gl6Var.m(); i29++) {
                        gl6Var4.k(gl6Var.j(i29), (TLRPC.User) gl6Var.n(i29));
                    }
                    gl6Var3.b();
                    for (int i30 = 0; i30 < gl6Var2.m(); i30++) {
                        gl6Var3.k(gl6Var2.j(i30), (TLRPC.Chat) gl6Var2.n(i30));
                    }
                    gpbVar.e = true;
                    gpbVar.f = false;
                    if (gpbVar.d == 0 && !arrayList13.isEmpty()) {
                        gpbVar.d = ((Long) arrayList13.get(0)).longValue();
                    }
                    ArrayList arrayList14 = new ArrayList(arrayList12);
                    arrayList12.clear();
                    for (int i31 = 0; i31 < arrayList14.size(); i31++) {
                        epb epbVar = (epb) arrayList14.get(i31);
                        gpbVar.c(epbVar.a, epbVar.b);
                    }
                    break;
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
