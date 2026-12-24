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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_confirmSimBindNative;
import org.telegram.tlgen.TLMethod_messages_getQuickReplyMessages;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;
import org.telegram.tlgen.TLMethod_messages_reportSponsoredMessage;
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zz8(jia jiaVar, TLRPC.TL_error tL_error, TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 18;
        this.b = jiaVar;
        this.d = tL_error;
        this.e = tLMethod_stickers_createStickerSet;
        this.c = tLObject;
    }

    private final void a() {
        swa swaVar = (swa) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.e;
        boolean z = false;
        swaVar.y = false;
        int currentTime = swaVar.getConnectionsManager().getCurrentTime();
        boolean z2 = true;
        if (tLObject instanceof TLRPC.Updates) {
            swaVar.w = 0;
            swaVar.h = currentTime;
            swaVar.P = "ok";
            swaVar.b((TLRPC.Updates) tLObject, "report");
            if (swaVar.c != null && swaVar.c.restricted) {
                swaVar.P = "restricted";
            }
            z = true;
        } else {
            if (tL_error != null) {
                swaVar.v("report error " + tL_error.text);
                String h = uwa.h(tL_error);
                if (h != null) {
                    swaVar.P = h;
                }
                String str = tL_error.text;
                if (str == null || !str.startsWith("FLOOD_WAIT_")) {
                    int i = tL_error.code;
                    if (i == 400 || i == 403 || "SIM_BIND_NOT_IN_SCOPE".equals(tL_error.text) || "SIM_BIND_MOBILE_REQUIRED".equals(tL_error.text)) {
                        z2 = false;
                        z = true;
                    } else {
                        swaVar.w = currentTime + 60;
                    }
                } else {
                    swaVar.s = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                }
            }
            z2 = false;
        }
        if (z) {
            swaVar.f.remove(inputsimstatus);
        }
        swaVar.D();
        cqc cqcVar = swaVar.I;
        if (cqcVar != null && swaVar.H == inputsimstatus.seq) {
            swaVar.I = null;
            swaVar.H = 0L;
            cqcVar.a(Boolean.valueOf(z2));
        }
        if (z) {
            swaVar.m();
        }
    }

    private final void b() {
        swa swaVar = (swa) this.b;
        String str = (String) this.c;
        TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.d;
        gr9 gr9Var = (gr9) this.e;
        TLMethod_account_confirmSimBindNative tLMethod_account_confirmSimBindNative = new TLMethod_account_confirmSimBindNative();
        tLMethod_account_confirmSimBindNative.nonce = str;
        tLMethod_account_confirmSimBindNative.status = inputsimstatus;
        swaVar.getConnectionsManager().sendRequest(tLMethod_account_confirmSimBindNative, new qi2((Object) swaVar, (Object) inputsimstatus, (Object) gr9Var, false, (Object) str, (byte) 5), 2);
    }

    private final void c() {
        o6b o6bVar = (o6b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        String str = (String) this.e;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !o6bVar.I && o6bVar.d3 == nftitem && TextUtils.equals(o6bVar.C2, str)) {
                pk7.u1(o6bVar.a).m4(tL_payments_uniqueStarGift.users, false);
                pk7.u1(o6bVar.a).f4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                c.T(nftitem.gift, tL_starGiftUnique);
                nftitem.gift = tL_starGiftUnique;
                o6bVar.m2(str, tL_starGiftUnique, o6bVar.A2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:300:0x0790, code lost:
    
        if (r7 < 0.0d) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x08bf, code lost:
    
        if (r4 == null) goto L305;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri fromFile;
        int indexOf;
        double d;
        int a;
        TL_account.inputSimStatus inputsimstatus;
        String str = null;
        r4 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        char c = 1;
        r6 = true;
        boolean z = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF = ProfileActivity.g7;
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    profileActivity.getClass();
                    j41.b0(profileActivity).g0(tL_error, false);
                }
                if (profileActivity.r4 == iArr[0]) {
                    profileActivity.r4 = 0;
                    return;
                }
                return;
            case 1:
                de deVar = (de) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF2 = ProfileActivity.g7;
                try {
                    deVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, wi6.M0(2131751061, null), 0).show();
                        return;
                    }
                    return;
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + wi6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            case 2:
                t19 t19Var = (t19) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                znc zncVar = (znc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity2 = t19Var.b;
                profileActivity2.o0.d1--;
                if (tLObject2 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    profileActivity2.getMessagesController().m4(tL_photos_photo.users, false);
                    TLRPC.User Z1 = profileActivity2.getMessagesController().Z1(Long.valueOf(zncVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity2.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (Z1 != null) {
                            Z1.photo.photo_id = tL_photos_photo.photo.id;
                            zncVar.v(Z1);
                            zncVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                f29 f29Var = (f29) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                ProfileActivity profileActivity3 = f29Var.c.e;
                profileActivity3.J3(null);
                if (!(tLObject3 instanceof TL_fragment.TL_collectibleInfo)) {
                    j41.e0(tL_error2);
                    return;
                }
                TLObject Z12 = profileActivity3.e1 != 0 ? profileActivity3.getMessagesController().Z1(Long.valueOf(profileActivity3.e1)) : profileActivity3.getMessagesController().M0(Long.valueOf(profileActivity3.f1));
                if (profileActivity3.getParentActivity() != null) {
                    hv4.a(profileActivity3.getParentActivity(), 0, tL_username.username, Z12, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity3.A0);
                    return;
                }
                return;
            case 4:
                final x49 x49Var = (x49) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                u35 u35Var = (u35) this.d;
                final View view = (View) this.e;
                mra mraVar = x49Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    u35Var.i(savedStarGift, true, false);
                    TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                    tLMethod_payments_saveStarGift.stargift = x49Var.e.h(savedStarGift);
                    tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(x49Var.b).sendRequest(tLMethod_payments_saveStarGift, null, 64);
                }
                boolean z2 = savedStarGift.pinned_to_top;
                final boolean z3 = !z2;
                if (x49Var.e.r(savedStarGift, z3, false)) {
                    new a59(x49Var.getContext(), mraVar.c, savedStarGift, x49Var.c, new upc() { // from class: r49
                        @Override // upc
                        public final Object run() {
                            ((u35) view).d(z3, true);
                            x49 x49Var2 = x49.this;
                            x49Var2.f.B0(0);
                            return j41.b0(x49Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z2) {
                    xu2.u(null, 2131749780, j41.b0(mraVar.a), R.raw.ic_unpin, 36);
                } else {
                    j41.b0(mraVar.a).I(R.raw.ic_pin, wi6.M0(2131749987, null), wi6.M0(2131749988, null)).j();
                }
                ((u35) view).d(z3, true);
                x49Var.f.B0(0);
                return;
            case 5:
                lmc lmcVar = (lmc) this.b;
                ka9 ka9Var = (ka9) this.c;
                dqc dqcVar = (dqc) this.d;
                cqc cqcVar = (cqc) this.e;
                if (ka9.d(lmcVar.getParentActivity())) {
                    ka9Var.e();
                    ei8 ei8Var = new ei8(10, false, false, null);
                    ei8Var.J = (byte) 1;
                    ei8Var.K = false;
                    ei8Var.F = false;
                    ei8Var.Y = new ue3((Object) dqcVar, (Object) lmcVar, (Object) cqcVar, (byte) 28);
                    lmcVar.presentFragment(ei8Var);
                    return;
                }
                return;
            case 6:
                String str2 = (String) this.b;
                dqc dqcVar2 = (dqc) this.c;
                e eVar = (e) this.d;
                cqc cqcVar2 = (cqc) this.e;
                try {
                    Point f1 = bm.f1();
                    Bitmap H = fu5.H(str2, null, f1.x, f1.y, true);
                    if (H != null) {
                        str = ka9.l(H, dqcVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
                bm.g3(new ia9(eVar, str, cqcVar2));
                return;
            case 7:
                bc9 bc9Var = (bc9) this.b;
                en7 en7Var = (en7) this.c;
                ac9 ac9Var = (ac9) this.d;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = (TLMethod_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = en7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(ac9Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    bm.g3(new zz8((Object) bc9Var, (Object) arrayList2, (Object) ac9Var, (Object) tLMethod_messages_sendQuickReplyMessages, (byte) 8));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 8:
                bc9 bc9Var2 = (bc9) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                ac9 ac9Var2 = (ac9) this.d;
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages2 = (TLMethod_messages_sendQuickReplyMessages) this.e;
                int i2 = bc9Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < ac9Var2.a()) {
                    TLMethod_messages_getQuickReplyMessages tLMethod_messages_getQuickReplyMessages = new TLMethod_messages_getQuickReplyMessages();
                    tLMethod_messages_getQuickReplyMessages.shortcut_id = ac9Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_getQuickReplyMessages, new lc8((Object) bc9Var2, (Object) arrayList3, (Object) tLMethod_messages_sendQuickReplyMessages2, (byte) 9));
                    return;
                } else {
                    tLMethod_messages_sendQuickReplyMessages2.id = arrayList3;
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        tLMethod_messages_sendQuickReplyMessages2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_sendQuickReplyMessages2, null);
                    return;
                }
            case 9:
                ea6 ea6Var = (ea6) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str3 = (String) this.d;
                al9 al9Var = (al9) this.e;
                if (ea6Var != null && ((oa6) ea6Var).b.compareTo(da6.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str3, al9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str3, new IllegalStateException("Lifecycle is not at least created when dispatching " + al9Var));
                return;
            case 10:
                TLObject tLObject4 = (TLObject) this.c;
                HashMap hashMap = (HashMap) this.b;
                e15 e15Var = (e15) this.d;
                i15 i15Var = (i15) this.e;
                if (tLObject4 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList4 = ((TL_stars.resaleStarGifts) tLObject4).gifts;
                    int size = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            TL_stars.StarGift starGift = arrayList4.get(i4);
                            i4++;
                            TL_stars.StarGift starGift2 = starGift;
                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                ik resellAmount = tL_starGiftUnique.getResellAmount(jk.b);
                                d = !resellAmount.l() ? resellAmount.c() : ho9.A0(tL_starGiftUnique.getResellAmount(jk.a).a());
                                break;
                            }
                        }
                    }
                }
                d = -2.0d;
                hashMap.put(Long.valueOf(e15Var.a), Double.valueOf(d));
                long j = e15Var.a;
                ArrayList arrayList5 = i15Var.j1;
                ArrayList arrayList6 = i15Var.i1;
                int size2 = arrayList6.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList6.get(i5);
                        i5++;
                        e15 e15Var2 = (e15) obj;
                        if (e15Var2.a == j) {
                            e15Var2.h = d;
                        }
                    }
                }
                if (i15Var.C0() && i15Var.w1 != 0) {
                    i15Var.G0();
                }
                for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                    if (((e15) arrayList5.get(i6)).a == j) {
                        i15Var.r1.h(i6 + 1, i15.N1);
                        return;
                    }
                }
                return;
            case 11:
                ty9 ty9Var = (ty9) this.b;
                vz9 vz9Var = (vz9) this.c;
                vz9 vz9Var2 = (vz9) this.d;
                Handler handler = (Handler) this.e;
                if (ty9Var.r0 && ty9Var.W == 0 && ty9Var.T) {
                    ty9Var.N.f(ty9Var.L, ty9Var.D, false);
                    ty9Var.U = false;
                    ty9Var.V = false;
                    ty9Var.c0 = 0.0f;
                    ty9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    ty9Var.X = elapsedRealtimeNanos;
                    ty9Var.Y = elapsedRealtimeNanos;
                    ty9Var.d0 = vz9Var;
                    ty9Var.e0 = vz9Var2;
                    String[] strArr = h0a.a;
                    synchronized (h0a.class) {
                        h0a.b();
                        if (vz9Var == vz9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = h0a.a(vz9Var == vz9.b ? 0 : 1);
                    }
                    ty9Var.b0 = a;
                    ty9Var.Z = ((Math.max(xw7.n3, Math.min(xw7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    ty9Var.a0 = (r2 - r5) * 1000000;
                    ty9Var.i.b("synthetic camera switch started: from=" + vz9Var + ", to=" + vz9Var2 + ", expectedWaitMs=" + ty9Var.b0 + ", targetBlurRadiusPx=" + (((ty9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((ty9Var.Z + ty9Var.a0) / 1000000));
                    ty9Var.Q = -1L;
                    handler.removeCallbacks(ty9Var.y0);
                    handler.post(ty9Var.y0);
                    return;
                }
                return;
            case 12:
                h4a h4aVar = (h4a) this.b;
                e4a e4aVar = h4aVar.n;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList7 = (ArrayList) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                ArrayList arrayList8 = h4aVar.i;
                ArrayList arrayList9 = h4aVar.c;
                int i7 = h4aVar.a;
                boolean z4 = h4aVar.b;
                if (tLObject5 instanceof TLRPC.TL_messages_savedDialogs) {
                    h4aVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject5;
                    pk7.u1(i7).m4(tL_messages_savedDialogs.users, false);
                    pk7.u1(i7).f4(tL_messages_savedDialogs.chats, false);
                    en7.a0(i7).q1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    en7.a0(i7).n1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < tL_messages_savedDialogs.dialogs.size(); i8++) {
                        g4a b = g4a.b(i7, tL_messages_savedDialogs.dialogs.get(i8), tL_messages_savedDialogs.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList9.size()) {
                                if (((g4a) arrayList9.get(i9)).a == b.a) {
                                    b.e = ((g4a) arrayList9.get(i9)).e;
                                    ((g4a) arrayList9.get(i9)).b = b.b;
                                } else {
                                    i9++;
                                }
                            }
                        }
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList8.size()) {
                                arrayList8.add(b);
                                if (b.d()) {
                                    h4aVar.h++;
                                }
                            } else if (((g4a) arrayList8.get(i10)).a != b.a) {
                                i10++;
                            }
                        }
                    }
                    h4aVar.f = true;
                    h4aVar.g = tL_messages_savedDialogs.dialogs.size();
                    h4aVar.l();
                    bm.r(e4aVar);
                    bm.h3(e4aVar, 450L);
                    h4aVar.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                    h4aVar.e = true;
                    TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject5;
                    pk7.u1(i7).m4(tL_messages_savedDialogsSlice.users, false);
                    pk7.u1(i7).f4(tL_messages_savedDialogsSlice.chats, false);
                    en7.a0(i7).q1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                    en7.a0(i7).n1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                    for (int i11 = 0; i11 < tL_messages_savedDialogsSlice.dialogs.size(); i11++) {
                        g4a b2 = g4a.b(i7, tL_messages_savedDialogsSlice.dialogs.get(i11), tL_messages_savedDialogsSlice.messages);
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList9.size()) {
                                if (((g4a) arrayList9.get(i12)).a == b2.a) {
                                    b2.e = ((g4a) arrayList9.get(i12)).e;
                                    ((g4a) arrayList9.get(i12)).b = b2.b;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        int i13 = 0;
                        while (true) {
                            if (i13 >= arrayList8.size()) {
                                arrayList8.add(b2);
                                if (b2.d()) {
                                    h4aVar.h++;
                                }
                            } else if (((g4a) arrayList8.get(i13)).a != b2.a) {
                                i13++;
                            }
                        }
                    }
                    h4aVar.g = tL_messages_savedDialogsSlice.count;
                    ArrayList arrayList10 = h4aVar.j;
                    int i14 = 0;
                    for (int i15 = 0; i15 < arrayList10.size(); i15++) {
                        if (((g4a) arrayList10.get(i15)).b) {
                            i14++;
                        }
                    }
                    if (arrayList8.size() + i14 < h4aVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                        z = false;
                    }
                    h4aVar.f = z;
                    h4aVar.l();
                    bm.r(e4aVar);
                    bm.h3(e4aVar, 450L);
                    h4aVar.b = false;
                } else if (tLObject5 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                    h4aVar.e = true;
                    arrayList8.addAll(arrayList7);
                    h4aVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject5).count;
                    h4aVar.h = 0;
                    for (int i16 = 0; i16 < arrayList7.size(); i16++) {
                        if (((g4a) arrayList7.get(i16)).d()) {
                            h4aVar.h++;
                        }
                    }
                    boolean z5 = h4aVar.f;
                    boolean z6 = arrayList8.size() >= h4aVar.g;
                    h4aVar.f = z6;
                    h4aVar.b = false;
                    if (z6 && !z5) {
                        h4aVar.l();
                    }
                } else if (tL_error3 != null) {
                    h4aVar.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error3.text)) {
                        h4aVar.b = true;
                    }
                }
                if (h4aVar.b != z4) {
                    pk7.u1(i7).a4.edit().putBoolean("savedMessagesUnsupported", h4aVar.b).apply();
                }
                h4aVar.d = false;
                return;
            case 13:
                b8a b8aVar = (b8a) this.b;
                om3 om3Var = (om3) this.c;
                Activity activity2 = (Activity) this.d;
                g16 g16Var = (g16) this.e;
                om3Var.showDialog(new uk5(activity2, om3Var.getResourceProvider(), new ay9(b8aVar, om3Var, (byte) 14)));
                g16Var.v();
                return;
            case 14:
                b8a b8aVar2 = (b8a) this.b;
                om3 om3Var2 = (om3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                g16 g16Var2 = (g16) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                k0c resourceProvider = om3Var2.getResourceProvider();
                ay9 ay9Var = new ay9(b8aVar2, tL_sponsoredPeer, (byte) 13);
                int i17 = mm9.r1;
                int currentAccount = om3Var2.getCurrentAccount();
                Activity parentActivity = om3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
                    tLMethod_messages_reportSponsoredMessage.random_id = bArr;
                    tLMethod_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_messages_reportSponsoredMessage, new ou(parentActivity, resourceProvider, bArr, om3Var2, ay9Var, currentAccount));
                }
                g16Var2.v();
                return;
            case 15:
                pia piaVar = (pia) this.b;
                bia biaVar = (bia) this.c;
                File file2 = (File) this.d;
                fc7 fc7Var = (fc7) this.e;
                TLRPC.Document I0 = biaVar.m.I0();
                if (I0.thumbs.isEmpty() || (I0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = fu5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            I0.thumbs.clear();
                            I0.thumbs.add(fu5.V(H2, 90.0f, 90.0f, 55, biaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        I0.thumbs.clear();
                        zf4.g(e3, true);
                    }
                }
                bm.g3(new ht7((Object) piaVar, (Object) biaVar, (Object) file2, (Object) I0, (Object) fc7Var, (byte) 25));
                return;
            case 16:
                pia piaVar2 = (pia) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                bia biaVar2 = (bia) this.d;
                String str4 = (String) this.e;
                if (tLObject6 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    uz6 mediaDataController = piaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str5 = tL_messages_stickerSet.set.short_name;
                        if (str5 != null) {
                            mediaDataController.O.put(str5.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) biaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c = 0;
                }
                ArrayList arrayList11 = (ArrayList) piaVar2.a.remove(str4);
                if (arrayList11 == null || arrayList11.isEmpty()) {
                    return;
                }
                if (c != 0) {
                    piaVar2.getMessagesStorage().v1(((bia) arrayList11.get(0)).m.k, null, null, false);
                }
                q8a secretChatHelper = piaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) biaVar2.d;
                fc7 fc7Var2 = biaVar2.m;
                secretChatHelper.j(decryptedMessage, fc7Var2.k, biaVar2.n, null, null, fc7Var2);
                return;
            case 17:
                dia diaVar = (dia) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLMethod_messages_initHistoryImport tLMethod_messages_initHistoryImport = (TLMethod_messages_initHistoryImport) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                boolean z7 = tLObject7 instanceof TLRPC.TL_messages_historyImport;
                gia giaVar = diaVar.b;
                pia piaVar3 = giaVar.q;
                if (!z7) {
                    piaVar3.E.l(giaVar.j);
                    piaVar3.getNotificationCenter().k(xw7.x1, Long.valueOf(giaVar.j), tLMethod_messages_initHistoryImport, tL_error4);
                    return;
                }
                giaVar.k = ((TLRPC.TL_messages_historyImport) tLObject7).id;
                ArrayList arrayList12 = giaVar.f;
                HashSet hashSet = giaVar.c;
                hashSet.remove(giaVar.a);
                piaVar3.getNotificationCenter().k(xw7.x1, Long.valueOf(giaVar.j));
                if (hashSet.isEmpty()) {
                    TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport = new TLMethod_messages_startHistoryImport();
                    tLMethod_messages_startHistoryImport.peer = giaVar.g;
                    tLMethod_messages_startHistoryImport.import_id = giaVar.k;
                    piaVar3.getConnectionsManager().sendRequest(tLMethod_messages_startHistoryImport, new fia(giaVar, tLMethod_messages_startHistoryImport));
                }
                giaVar.n = SystemClock.elapsedRealtime();
                int size3 = arrayList12.size();
                for (int i18 = 0; i18 < size3; i18++) {
                    piaVar3.getFileLoader().k0(false, 67108864, (String) arrayList12.get(i18), true);
                }
                return;
            case 18:
                jia jiaVar = (jia) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet = (TLMethod_stickers_createStickerSet) this.e;
                TLObject tLObject8 = (TLObject) this.c;
                kia kiaVar = jiaVar.b;
                pia piaVar4 = kiaVar.o;
                piaVar4.G.remove(kiaVar.e);
                if (tL_error5 == null) {
                    piaVar4.getNotificationCenter().k(xw7.y1, kiaVar.e);
                } else {
                    piaVar4.getNotificationCenter().k(xw7.y1, kiaVar.e, tLMethod_stickers_createStickerSet, tL_error5);
                }
                if (tLObject8 instanceof TLRPC.TL_messages_stickerSet) {
                    if (piaVar4.getNotificationCenter().a.indexOfKey(xw7.z1) >= 0) {
                        piaVar4.getNotificationCenter().k(xw7.z1, tLObject8);
                        return;
                    } else {
                        piaVar4.getMediaDataController().j2(null, tLObject8, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 19:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                de deVar2 = (de) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    deVar2.dismiss();
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
                if (tL_error6 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.s0();
                    dma dmaVar = sessionsActivity.a;
                    if (dmaVar != null) {
                        dmaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                de deVar3 = (de) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    deVar3.dismiss();
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.s0();
                    dma dmaVar2 = sessionsActivity2.a;
                    if (dmaVar2 != null) {
                        dmaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                cma cmaVar = (cma) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                ob1 ob1Var = (ob1) this.e;
                cmaVar.a = tLObject9;
                cmaVar.b = tL_error8;
                ob1Var.run();
                return;
            case 22:
                ((bna) this.b).e0((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
                return;
            case 23:
                TLObject tLObject10 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                dv0 dv0Var = (dv0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject10 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    dv0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                dv0Var.a(Boolean.TRUE, "allowed");
                return;
            case 24:
                tpa tpaVar = (tpa) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                bpa bpaVar = (bpa) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                bpaVar.didReceivedNotification(xw7.y5, tpaVar.a, Long.valueOf(-dialog.id));
                return;
            case 25:
                a();
                return;
            case 26:
                swa swaVar = (swa) this.b;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                gr9 gr9Var = (gr9) this.e;
                String str6 = "fallback";
                if (!(tLObject11 instanceof TL_account.simBindNonce)) {
                    StringBuilder sb = new StringBuilder("requestSimBindNative error ");
                    sb.append(tL_error9 != null ? tL_error9.text : null);
                    swaVar.v(sb.toString());
                    if (tL_error9 != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error9.text)) {
                        str6 = tL_error9.text;
                    }
                    gr9Var.a(str6);
                    return;
                }
                String str7 = ((TL_account.simBindNonce) tLObject11).nonce;
                wwa d2 = xwa.d(swaVar.d, a.b, swaVar.a());
                if (!d2.b && (inputsimstatus = d2.a) != null && (inputsimstatus.status instanceof TL_account.simMatchStatusMatched) && !inputsimstatus.ambiguous) {
                    if (((inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? -1 : inputsimstatus.matched_subscription_id) > 0) {
                        inputsimstatus.trigger = swaVar.a ? "recovery" : "bind";
                        inputsimstatus.seq = swaVar.w();
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        inputsimstatus.fresh = true;
                        TLMethod_account_confirmSimBindNative tLMethod_account_confirmSimBindNative = new TLMethod_account_confirmSimBindNative();
                        tLMethod_account_confirmSimBindNative.nonce = str7;
                        tLMethod_account_confirmSimBindNative.status = inputsimstatus;
                        swaVar.getConnectionsManager().sendRequest(tLMethod_account_confirmSimBindNative, new qi2((Object) swaVar, (Object) inputsimstatus, (Object) gr9Var, true, (Object) str7, (byte) 5), 2);
                        return;
                    }
                }
                swaVar.v("native: no match on the live check");
                gr9Var.a("fallback");
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                o6b o6bVar = (o6b) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                h61[] h61VarArr = (h61[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift q1 = o6bVar.q1();
                l05.c(o6bVar.a).j(q1.gift_id, new mv0(o6bVar, q1, starGiftAttribute, h61VarArr, zArr3, (byte) 8));
                return;
        }
    }

    public /* synthetic */ zz8(byte b, Object obj, Object obj2, Object obj3, TLObject tLObject) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zz8(bna bnaVar, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.a = (byte) 22;
        this.b = bnaVar;
        this.d = tL_error;
        this.c = tLObject;
        this.e = str;
    }

    public /* synthetic */ zz8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ zz8(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
        this.e = obj2;
        this.d = tL_error;
    }
}
