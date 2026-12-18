// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.car.app.IOnDoneCallback;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class y49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ y49(String str, zvc zvcVar, e eVar, yvc yvcVar) {
        this.a = (byte) 9;
        this.e = str;
        this.b = zvcVar;
        this.d = eVar;
        this.c = yvcVar;
    }

    private final void a() {
        pcb pcbVar = (pcb) this.b;
        boolean[] zArr = (boolean[]) this.d;
        TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
        b71[] b71VarArr = (b71[]) this.e;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        TL_stars.StarGift o1 = pcbVar.o1();
        i45.c(pcbVar.a).j(o1.gift_id, new ew0(pcbVar, o1, starGiftAttribute, b71VarArr, zArr, (byte) 8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:275:0x071a, code lost:
    
        if (r4 < 0.0d) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x084d, code lost:
    
        if (r6 == null) goto L279;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26, types: [int] */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        Uri fromFile;
        int indexOf;
        double d;
        int a;
        int i2;
        int i3;
        int i4;
        String str = null;
        r6 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        boolean z = true;
        r7 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.c;
                String str2 = (String) this.e;
                RectF rectF = ProfileActivity.v7;
                profileActivity.T2(tL_error, tLObject, str2);
                return;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                RectF rectF2 = ProfileActivity.v7;
                if (tLObject2 instanceof TL_fragment.TL_collectibleInfo) {
                    cz4.a(profileActivity2.getParentActivity(), 0, tL_username.username, profileActivity2.h1 != 0 ? profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.h1)) : profileActivity2.getMessagesController().M0(Long.valueOf(profileActivity2.i1)), (TL_fragment.TL_collectibleInfo) tLObject2, profileActivity2.D0);
                    return;
                } else {
                    d51.e0(tL_error2);
                    return;
                }
            case 2:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.c;
                RectF rectF3 = ProfileActivity.v7;
                if (cm.F1(profileActivity3.getParentActivity())) {
                    rmc.M0(profileActivity3.getParentActivity(), profileActivity3, strArr[0], str3, str4, new f42(profileActivity3, (byte) 7), null);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF4 = ProfileActivity.v7;
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    i = 0;
                } else {
                    profileActivity4.getClass();
                    i = 0;
                    d51.b0(profileActivity4).g0(tL_error3, false);
                }
                if (profileActivity4.u4 == iArr[i]) {
                    profileActivity4.u4 = i;
                    return;
                }
                return;
            case 4:
                ee eeVar = (ee) this.b;
                boolean[] zArr = (boolean[]) this.d;
                Activity activity = (Activity) this.c;
                File file = (File) this.e;
                RectF rectF5 = ProfileActivity.v7;
                try {
                    eeVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, on6.M0(2131751064, null), 0).show();
                        return;
                    }
                    return;
                }
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i5 >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + on6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                return;
            case 5:
                z69 z69Var = (z69) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ztc ztcVar = (ztc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity5 = z69Var.b;
                profileActivity5.r0.g1--;
                if (tLObject4 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject4;
                    profileActivity5.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity5.getMessagesController().X1(Long.valueOf(ztcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity5.r0.Z0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            ztcVar.v(X1);
                            ztcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                k79 k79Var = (k79) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_username tL_username2 = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                ProfileActivity profileActivity6 = k79Var.c.f;
                profileActivity6.O3(null);
                if (!(tLObject5 instanceof TL_fragment.TL_collectibleInfo)) {
                    d51.e0(tL_error4);
                    return;
                }
                TLObject X12 = profileActivity6.h1 != 0 ? profileActivity6.getMessagesController().X1(Long.valueOf(profileActivity6.h1)) : profileActivity6.getMessagesController().M0(Long.valueOf(profileActivity6.i1));
                if (profileActivity6.getParentActivity() != null) {
                    cz4.a(profileActivity6.getParentActivity(), 0, tL_username2.username, X12, (TL_fragment.TL_collectibleInfo) tLObject5, profileActivity6.D0);
                    return;
                }
                return;
            case 7:
                final aa9 aa9Var = (aa9) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                o75 o75Var = (o75) this.c;
                final View view = (View) this.e;
                mxa mxaVar = aa9Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    o75Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = aa9Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(aa9Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z3 = savedStarGift.pinned_to_top;
                final boolean z4 = !z3;
                if (aa9Var.e.r(savedStarGift, z4, false)) {
                    new da9(aa9Var.getContext(), mxaVar.c, savedStarGift, j6c.a1(aa9Var.c), new qvc() { // from class: u99
                        @Override // qvc
                        public final Object run() {
                            ((o75) view).d(z4, true);
                            aa9 aa9Var2 = aa9.this;
                            aa9Var2.f.B0(0);
                            return d51.b0(aa9Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z3) {
                    xv2.v(null, 2131749793, d51.b0(mxaVar.a), R.raw.ic_unpin, 36);
                } else {
                    d51.b0(mxaVar.a).I(R.raw.ic_pin, on6.M0(2131750000, null), on6.M0(2131750001, null)).j();
                }
                ((o75) view).d(z4, true);
                aa9Var.f.B0(0);
                return;
            case 8:
                msc mscVar = (msc) this.b;
                jf9 jf9Var = (jf9) this.d;
                zvc zvcVar = (zvc) this.c;
                yvc yvcVar = (yvc) this.e;
                if (jf9.d(mscVar.getParentActivity())) {
                    jf9Var.e();
                    fn8 fn8Var = new fn8(10, false, false, null);
                    fn8Var.M = (byte) 1;
                    fn8Var.N = false;
                    fn8Var.I = false;
                    fn8Var.b0 = new e29(zvcVar, mscVar, yvcVar, false, (byte) 1);
                    mscVar.presentFragment(fn8Var);
                    return;
                }
                return;
            case 9:
                String str5 = (String) this.e;
                zvc zvcVar2 = (zvc) this.b;
                e eVar = (e) this.d;
                yvc yvcVar2 = (yvc) this.c;
                try {
                    Point e1 = cm.e1();
                    Bitmap H = py5.H(str5, null, e1.x, e1.y, true);
                    if (H != null) {
                        str = jf9.l(H, zvcVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
                cm.f3(new hf9(eVar, str, yvcVar2));
                return;
            case 10:
                bh9 bh9Var = (bh9) this.b;
                sr7 sr7Var = (sr7) this.d;
                ah9 ah9Var = (ah9) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        int i6 = 0;
                        sQLiteCursor = sr7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(ah9Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(i6)));
                            i6 = 0;
                        }
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    cm.f3(new y49((Object) bh9Var, (Object) arrayList2, (Object) ah9Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 11));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 11:
                bh9 bh9Var2 = (bh9) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.d;
                ah9 ah9Var2 = (ah9) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i7 = bh9Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < ah9Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = ah9Var2.a;
                    ConnectionsManager.getInstance(i7).sendRequest(tL_messages_getQuickReplyMessages, new nh8((Object) bh9Var2, (Object) arrayList3, (Object) tL_messages_sendQuickReplyMessages2, (byte) 9));
                    return;
                } else {
                    tL_messages_sendQuickReplyMessages2.id = arrayList3;
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        tL_messages_sendQuickReplyMessages2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i7).sendRequest(tL_messages_sendQuickReplyMessages2, null);
                    return;
                }
            case 12:
                we6 we6Var = (we6) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.d;
                String str6 = (String) this.e;
                bq9 bq9Var = (bq9) this.c;
                if (we6Var != null && ((gf6) we6Var).b.compareTo(ve6.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str6, bq9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str6, new IllegalStateException("Lifecycle is not at least created when dispatching " + bq9Var));
                return;
            case 13:
                TLObject tLObject6 = (TLObject) this.c;
                HashMap hashMap = (HashMap) this.b;
                y45 y45Var = (y45) this.d;
                c55 c55Var = (c55) this.e;
                if (tLObject6 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList4 = ((TL_stars.resaleStarGifts) tLObject6).gifts;
                    int size = arrayList4.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size) {
                            TL_stars.StarGift starGift = arrayList4.get(i9);
                            i9++;
                            TL_stars.StarGift starGift2 = starGift;
                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                jk resellAmount = tL_starGiftUnique.getResellAmount(kk.b);
                                d = !resellAmount.l() ? resellAmount.c() : it9.H0(tL_starGiftUnique.getResellAmount(kk.a).a());
                                break;
                            }
                        }
                    }
                }
                d = -2.0d;
                hashMap.put(Long.valueOf(y45Var.a), Double.valueOf(d));
                long j = y45Var.a;
                ArrayList arrayList5 = c55Var.m1;
                ArrayList arrayList6 = c55Var.l1;
                int size2 = arrayList6.size();
                int i10 = 0;
                while (true) {
                    if (i10 < size2) {
                        Object obj = arrayList6.get(i10);
                        i10++;
                        y45 y45Var2 = (y45) obj;
                        if (y45Var2.a == j) {
                            y45Var2.h = d;
                        }
                    }
                }
                if (c55Var.B0() && c55Var.z1 != 0) {
                    c55Var.F0();
                }
                for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                    if (((y45) arrayList5.get(i11)).a == j) {
                        c55Var.u1.h(i11 + 1, c55.Q1);
                        return;
                    }
                }
                return;
            case 14:
                g4a g4aVar = (g4a) this.b;
                k5a k5aVar = (k5a) this.d;
                k5a k5aVar2 = (k5a) this.c;
                Handler handler = (Handler) this.e;
                if (g4aVar.W0 && g4aVar.z0 == 0 && g4aVar.w0) {
                    g4aVar.X.g(g4aVar.V, g4aVar.N, false);
                    g4aVar.x0 = false;
                    g4aVar.y0 = false;
                    g4aVar.F0 = 0.0f;
                    g4aVar.z0 = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    g4aVar.A0 = elapsedRealtimeNanos;
                    g4aVar.B0 = elapsedRealtimeNanos;
                    g4aVar.N0 = g4aVar.O0;
                    g4aVar.O0 = false;
                    g4aVar.G0 = k5aVar;
                    g4aVar.H0 = k5aVar2;
                    String[] strArr2 = x5a.a;
                    synchronized (x5a.class) {
                        x5a.b();
                        if (k5aVar == k5aVar2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = x5a.a(k5aVar == k5a.b ? 0 : 1);
                    }
                    g4aVar.E0 = a;
                    g4aVar.C0 = ((Math.max(v18.n3, Math.min(v18.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    g4aVar.D0 = (r4 - r5) * 1000000;
                    g4aVar.s.b("synthetic camera switch started: from=" + k5aVar + ", to=" + k5aVar2 + ", expectedWaitMs=" + g4aVar.E0 + ", targetBlurRadiusPx=" + (((g4aVar.X.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((g4aVar.C0 + g4aVar.D0) / 1000000));
                    g4aVar.t0 = -1L;
                    handler.removeCallbacks(g4aVar.d1);
                    handler.post(g4aVar.d1);
                    return;
                }
                return;
            case 15:
                caa caaVar = (caa) this.b;
                z9a z9aVar = caaVar.n;
                TLObject tLObject7 = (TLObject) this.c;
                ArrayList arrayList7 = (ArrayList) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                ArrayList arrayList8 = caaVar.i;
                ?? r6 = caaVar.c;
                int i12 = caaVar.a;
                boolean z5 = caaVar.b;
                if (tLObject7 instanceof TLRPC.TL_messages_savedDialogs) {
                    caaVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject7;
                    ep7.s1(i12).k4(tL_messages_savedDialogs.users, false);
                    ep7.s1(i12).d4(tL_messages_savedDialogs.chats, false);
                    sr7.a0(i12).q1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    sr7.a0(i12).n1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    int i13 = 0;
                    while (i13 < tL_messages_savedDialogs.dialogs.size()) {
                        baa b = baa.b(i12, tL_messages_savedDialogs.dialogs.get(i13), tL_messages_savedDialogs.messages);
                        ?? r11 = r8;
                        while (true) {
                            if (r11 < r6.size()) {
                                i3 = i12;
                                if (((baa) r6.get(r11)).a == b.a) {
                                    b.e = ((baa) r6.get(r11)).e;
                                    ((baa) r6.get(r11)).b = b.b;
                                } else {
                                    i12 = i3;
                                    r11++;
                                }
                            } else {
                                i3 = i12;
                            }
                        }
                        while (true) {
                            if (i4 < arrayList8.size()) {
                                i4 = ((baa) arrayList8.get(i4)).a != b.a ? i4 + 1 : 0;
                            } else {
                                arrayList8.add(b);
                                if (b.d()) {
                                    caaVar.h++;
                                }
                            }
                        }
                        i13++;
                        i12 = i3;
                        r8 = false;
                    }
                    caaVar.f = true;
                    caaVar.g = tL_messages_savedDialogs.dialogs.size();
                    caaVar.l();
                    cm.r(z9aVar);
                    cm.g3(z9aVar, 450L);
                    caaVar.b = false;
                } else {
                    int i14 = i12;
                    if (tLObject7 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                        caaVar.e = true;
                        TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject7;
                        ep7.s1(i14).k4(tL_messages_savedDialogsSlice.users, false);
                        ep7.s1(i14).d4(tL_messages_savedDialogsSlice.chats, false);
                        sr7.a0(i14).q1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                        sr7.a0(i14).n1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                        int i15 = 0;
                        while (i15 < tL_messages_savedDialogsSlice.dialogs.size()) {
                            int i16 = i14;
                            baa b2 = baa.b(i16, tL_messages_savedDialogsSlice.dialogs.get(i15), tL_messages_savedDialogsSlice.messages);
                            int i17 = 0;
                            while (true) {
                                if (i17 < r6.size()) {
                                    if (((baa) r6.get(i17)).a == b2.a) {
                                        b2.e = ((baa) r6.get(i17)).e;
                                        ((baa) r6.get(i17)).b = b2.b;
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                            while (true) {
                                if (i2 < arrayList8.size()) {
                                    i2 = ((baa) arrayList8.get(i2)).a != b2.a ? i2 + 1 : 0;
                                } else {
                                    arrayList8.add(b2);
                                    if (b2.d()) {
                                        caaVar.h++;
                                    }
                                }
                            }
                            i15++;
                            i14 = i16;
                        }
                        i12 = i14;
                        caaVar.g = tL_messages_savedDialogsSlice.count;
                        ArrayList arrayList9 = caaVar.j;
                        int i18 = 0;
                        for (int i19 = 0; i19 < arrayList9.size(); i19++) {
                            if (((baa) arrayList9.get(i19)).b) {
                                i18++;
                            }
                        }
                        if (arrayList8.size() + i18 < caaVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                            z2 = false;
                        }
                        caaVar.f = z2;
                        caaVar.l();
                        cm.r(z9aVar);
                        cm.g3(z9aVar, 450L);
                        caaVar.b = false;
                    } else {
                        i12 = i14;
                        if (tLObject7 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                            caaVar.e = true;
                            arrayList8.addAll(arrayList7);
                            caaVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject7).count;
                            caaVar.h = 0;
                            for (int i20 = 0; i20 < arrayList7.size(); i20++) {
                                if (((baa) arrayList7.get(i20)).d()) {
                                    caaVar.h++;
                                }
                            }
                            boolean z6 = caaVar.f;
                            boolean z7 = arrayList8.size() >= caaVar.g;
                            caaVar.f = z7;
                            caaVar.b = false;
                            if (z7 && !z6) {
                                caaVar.l();
                            }
                        } else if (tL_error5 != null) {
                            caaVar.e = true;
                            if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error5.text)) {
                                caaVar.b = true;
                            }
                        }
                    }
                }
                if (caaVar.b != z5) {
                    ep7.s1(i12).d4.edit().putBoolean("savedMessagesUnsupported", caaVar.b).apply();
                }
                caaVar.d = false;
                return;
            case 16:
                wda wdaVar = (wda) this.b;
                bp3 bp3Var = (bp3) this.d;
                Activity activity2 = (Activity) this.c;
                y56 y56Var = (y56) this.e;
                bp3Var.showDialog(new bp5(activity2, bp3Var.getResourceProvider(), new ay9(wdaVar, bp3Var, (byte) 22)));
                y56Var.v();
                return;
            case 17:
                wda wdaVar2 = (wda) this.b;
                bp3 bp3Var2 = (bp3) this.d;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                y56 y56Var2 = (y56) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                f6c resourceProvider = bp3Var2.getResourceProvider();
                ay9 ay9Var = new ay9(wdaVar2, tL_sponsoredPeer, (byte) 21);
                int i21 = or9.u1;
                int currentAccount = bp3Var2.getCurrentAccount();
                Activity parentActivity = bp3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new qu(parentActivity, resourceProvider, bArr, bp3Var2, ay9Var, currentAccount));
                }
                y56Var2.v();
                return;
            case 18:
                noa noaVar = (noa) this.b;
                zna znaVar = (zna) this.d;
                File file2 = (File) this.c;
                ug7 ug7Var = (ug7) this.e;
                TLRPC.Document F0 = znaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = py5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(py5.V(H2, 90.0f, 90.0f, 55, znaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        pj4.g(e3, true);
                    }
                }
                cm.f3(new uf8((Object) noaVar, (Object) znaVar, (Object) file2, (Object) F0, (Object) ug7Var, (byte) 23));
                return;
            case 19:
                noa noaVar2 = (noa) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                zna znaVar2 = (zna) this.d;
                String str7 = (String) this.e;
                if (tLObject8 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject8;
                    l47 mediaDataController = noaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.M.k(stickerSet.id, tL_messages_stickerSet);
                        String str8 = tL_messages_stickerSet.set.short_name;
                        if (str8 != null) {
                            mediaDataController.R.put(str8.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) znaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    z = false;
                }
                ArrayList arrayList10 = (ArrayList) noaVar2.a.remove(str7);
                if (arrayList10 == null || arrayList10.isEmpty()) {
                    return;
                }
                if (z) {
                    noaVar2.getMessagesStorage().v1(((zna) arrayList10.get(0)).m.k, null, null, false);
                }
                lea secretChatHelper = noaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) znaVar2.d;
                ug7 ug7Var2 = znaVar2.m;
                secretChatHelper.j(decryptedMessage, ug7Var2.k, znaVar2.n, null, null, ug7Var2);
                return;
            case 20:
                boa boaVar = (boa) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                boolean z8 = tLObject9 instanceof TLRPC.TL_messages_historyImport;
                eoa eoaVar = boaVar.b;
                noa noaVar3 = eoaVar.q;
                if (!z8) {
                    noaVar3.H.l(eoaVar.j);
                    noaVar3.getNotificationCenter().k(v18.x1, Long.valueOf(eoaVar.j), tL_messages_initHistoryImport, tL_error6);
                    return;
                }
                eoaVar.k = ((TLRPC.TL_messages_historyImport) tLObject9).id;
                ArrayList arrayList11 = eoaVar.f;
                HashSet hashSet = eoaVar.c;
                hashSet.remove(eoaVar.a);
                noaVar3.getNotificationCenter().k(v18.x1, Long.valueOf(eoaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = eoaVar.g;
                    tL_messages_startHistoryImport.import_id = eoaVar.k;
                    noaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new doa(eoaVar, tL_messages_startHistoryImport));
                }
                eoaVar.n = SystemClock.elapsedRealtime();
                int size3 = arrayList11.size();
                for (int i22 = 0; i22 < size3; i22++) {
                    noaVar3.getFileLoader().j0(false, 67108864, (String) arrayList11.get(i22), true);
                }
                return;
            case 21:
                hoa hoaVar = (hoa) this.b;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                ioa ioaVar = hoaVar.b;
                noa noaVar4 = ioaVar.o;
                noaVar4.J.remove(ioaVar.e);
                if (tL_error7 == null) {
                    noaVar4.getNotificationCenter().k(v18.y1, ioaVar.e);
                } else {
                    noaVar4.getNotificationCenter().k(v18.y1, ioaVar.e, tL_stickers_createStickerSet, tL_error7);
                }
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    if (noaVar4.getNotificationCenter().a.indexOfKey(v18.z1) >= 0) {
                        noaVar4.getNotificationCenter().k(v18.z1, tLObject10);
                        return;
                    } else {
                        noaVar4.getMediaDataController().i2(null, tLObject10, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 22:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ee eeVar2 = (ee) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    eeVar2.dismiss();
                } catch (Exception e4) {
                    pj4.g(e4, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.y0();
                    csa csaVar = sessionsActivity.a;
                    if (csaVar != null) {
                        csaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ee eeVar3 = (ee) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    eeVar3.dismiss();
                } catch (Exception e5) {
                    pj4.g(e5, true);
                }
                if (tL_error9 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.y0();
                    csa csaVar2 = sessionsActivity2.a;
                    if (csaVar2 != null) {
                        csaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                bsa bsaVar = (bsa) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.d;
                ic1 ic1Var = (ic1) this.e;
                bsaVar.a = tLObject11;
                bsaVar.b = tL_error10;
                ic1Var.run();
                return;
            case 25:
                ((ata) this.b).l0((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
                return;
            case 26:
                TLObject tLObject12 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                vv0 vv0Var = (vv0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject12 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    vv0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                vv0Var.a(Boolean.TRUE, "allowed");
                return;
            case 27:
                tva tvaVar = (tva) this.b;
                AtomicReference atomicReference = (AtomicReference) this.d;
                bva bvaVar = (bva) this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                bvaVar.didReceivedNotification(v18.v5, tvaVar.a, Long.valueOf(-dialog.id));
                return;
            case 28:
                a();
                return;
            default:
                pcb pcbVar = (pcb) this.b;
                TLObject tLObject13 = (TLObject) this.c;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
                String str9 = (String) this.e;
                if (tLObject13 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject13;
                    if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !pcbVar.L && pcbVar.e3 == nftitem && TextUtils.equals(pcbVar.F2, str9)) {
                        ep7.s1(pcbVar.a).k4(tL_payments_uniqueStarGift.users, false);
                        ep7.s1(pcbVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                        nftitem.gift = tL_starGiftUnique2;
                        pcbVar.j2(str9, tL_starGiftUnique2, pcbVar.D2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ y49(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }

    public /* synthetic */ y49(Object obj, Object obj2, Object obj3, Object obj4, byte b, byte b2) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ y49(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
    }

    public /* synthetic */ y49(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }

    public /* synthetic */ y49(byte b, Object obj, Object obj2, Object obj3, TLObject tLObject) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
