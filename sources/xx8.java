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
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xx8(eta etaVar, String str, s7c s7cVar, mo9 mo9Var) {
        this.a = (byte) 27;
        this.b = etaVar;
        this.d = str;
        this.c = s7cVar;
        this.e = mo9Var;
    }

    private final void a() {
        s7c s7cVar;
        eta etaVar = (eta) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        mo9 mo9Var = (mo9) this.e;
        String str = "fallback";
        if (!(tLObject instanceof k4d)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            sb.append(tL_error != null ? tL_error.text : null);
            etaVar.v(sb.toString());
            if (tL_error != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error.text)) {
                str = tL_error.text;
            }
            mo9Var.a(str);
            return;
        }
        String str2 = ((k4d) tLObject).nonce;
        e51 m = t4.m(etaVar.d, a.b, etaVar.a());
        if (!m.b && (s7cVar = (s7c) m.c) != null && s7cVar.status == apc.a && !s7cVar.ambiguous) {
            if (((s7cVar == null || (s7cVar.flags & 2) == 0) ? -1 : s7cVar.matched_subscription_id) > 0) {
                s7cVar.trigger = etaVar.a ? "recovery" : "bind";
                s7cVar.seq = etaVar.w();
                s7cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                s7cVar.fresh = true;
                zjd zjdVar = new zjd();
                zjdVar.nonce = str2;
                zjdVar.status = s7cVar;
                etaVar.getConnectionsManager().sendRequest(zjdVar, new bi2((Object) etaVar, (Object) s7cVar, (Object) mo9Var, true, (Object) str2, (byte) 5), 2);
                return;
            }
        }
        etaVar.v("native: no match on the live check");
        mo9Var.a("fallback");
    }

    private final void b() {
        c3b c3bVar = (c3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        String str = (String) this.d;
        if (tLObject instanceof jgd) {
            jgd jgdVar = (jgd) tLObject;
            if ((jgdVar.gift instanceof TL_stars.TL_starGiftUnique) && !c3bVar.L && c3bVar.g3 == nftitem && TextUtils.equals(c3bVar.F2, str)) {
                gj7.w1(c3bVar.a).q4(jgdVar.users, false);
                gj7.w1(c3bVar.a).j4(jgdVar.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) jgdVar.gift;
                c.T(nftitem.gift, tL_starGiftUnique);
                nftitem.gift = tL_starGiftUnique;
                c3bVar.n2(str, tL_starGiftUnique, c3bVar.D2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:332:0x0877, code lost:
    
        if (r9 == null) goto L280;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46, types: [int] */
    /* JADX WARN: Type inference failed for: r9v59 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        Uri fromFile;
        int indexOf;
        int a;
        int i2;
        int i3;
        byte b = 6;
        byte b2 = 20;
        String str = null;
        r9 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        r10 = true;
        r10 = true;
        r10 = true;
        r10 = true;
        boolean z = true;
        boolean z2 = true;
        r10 = true;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                RectF rectF = ProfileActivity.o7;
                if (nm.G1(profileActivity.getParentActivity())) {
                    yye.N0(profileActivity.getParentActivity(), profileActivity, strArr[0], str2, str3, new x22(profileActivity, (byte) 7), null);
                    return;
                }
                return;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF2 = ProfileActivity.o7;
                if (emb.d(hqb.b, tLObject)) {
                    i = 0;
                } else {
                    profileActivity2.getClass();
                    i = 0;
                    u41.b0(profileActivity2).g0(tL_error, false);
                }
                if (profileActivity2.z4 == iArr[i]) {
                    profileActivity2.z4 = i;
                    return;
                }
                return;
            case 2:
                ze zeVar = (ze) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF3 = ProfileActivity.o7;
                try {
                    zeVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, ki6.M0(2131751028, null), 0).show();
                        return;
                    }
                    return;
                }
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i4 >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + ki6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                qz8 qz8Var = (qz8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                b6f b6fVar = (b6f) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = qz8Var.b;
                profileActivity3.r0.g1--;
                if (tLObject2 instanceof vgd) {
                    vgd vgdVar = (vgd) tLObject2;
                    profileActivity3.getMessagesController().q4(vgdVar.users, false);
                    qzc b22 = profileActivity3.getMessagesController().b2(Long.valueOf(b6fVar.n));
                    TLRPC.Photo photo2 = vgdVar.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.r0.Z0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (b22 != null) {
                            b22.photo.photo_id = vgdVar.photo.id;
                            b6fVar.v(b22);
                            b6fVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                a09 a09Var = (a09) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                g1d g1dVar = (g1d) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity4 = a09Var.c.e;
                profileActivity4.T3(null);
                if (!(tLObject3 instanceof j8d)) {
                    u41.e0(tL_error2);
                    return;
                }
                TLObject b23 = profileActivity4.h1 != 0 ? profileActivity4.getMessagesController().b2(Long.valueOf(profileActivity4.h1)) : profileActivity4.getMessagesController().O0(Long.valueOf(profileActivity4.i1));
                if (profileActivity4.getParentActivity() != null) {
                    bw4.a(profileActivity4.getParentActivity(), 0, g1dVar.username, b23, (j8d) tLObject3, profileActivity4.D0);
                    return;
                }
                return;
            case 5:
                final q29 q29Var = (q29) this.b;
                dmc dmcVar = (dmc) this.c;
                p45 p45Var = (p45) this.d;
                final View view = (View) this.e;
                loa loaVar = q29Var.a;
                if (dmcVar.unsaved) {
                    dmcVar.unsaved = false;
                    p45Var.i(dmcVar, true, false);
                    v6e v6eVar = new v6e();
                    v6eVar.stargift = q29Var.e.h(dmcVar);
                    v6eVar.unsave = dmcVar.unsaved;
                    ConnectionsManager.getInstance(q29Var.b).sendRequest(v6eVar, null, 64);
                }
                boolean z4 = dmcVar.pinned_to_top;
                final boolean z5 = !z4;
                if (q29Var.e.r(dmcVar, z5, false)) {
                    new s29(q29Var.getContext(), loaVar.c, dmcVar, q29Var.c, new v7f() { // from class: l29
                        @Override // v7f
                        public final Object run() {
                            ((p45) view).d(z5, true);
                            q29 q29Var2 = q29.this;
                            q29Var2.f.B0(0);
                            return u41.b0(q29Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z4) {
                    du2.v(null, 2131749746, u41.b0(loaVar.a), R.raw.ic_unpin, 36);
                } else {
                    u41.b0(loaVar.a).I(R.raw.ic_pin, ki6.M0(2131749953, null), ki6.M0(2131749954, null)).j();
                }
                ((p45) view).d(z5, true);
                q29Var.f.B0(0);
                return;
            case 6:
                q4f q4fVar = (q4f) this.b;
                y79 y79Var = (y79) this.c;
                e8f e8fVar = (e8f) this.d;
                d8f d8fVar = (d8f) this.e;
                if (y79.d(q4fVar.getParentActivity())) {
                    y79Var.e();
                    eg8 eg8Var = new eg8(10, false, false, null);
                    eg8Var.M = (byte) 1;
                    eg8Var.N = false;
                    eg8Var.I = false;
                    eg8Var.b0 = new wa7(e8fVar, q4fVar, d8fVar, b);
                    q4fVar.presentFragment(eg8Var);
                    return;
                }
                return;
            case 7:
                String str4 = (String) this.d;
                e8f e8fVar2 = (e8f) this.b;
                e eVar = (e) this.c;
                d8f d8fVar2 = (d8f) this.e;
                try {
                    Point f1 = nm.f1();
                    Bitmap H = xt5.H(str4, null, f1.x, f1.y, true);
                    if (H != null) {
                        str = y79.l(H, e8fVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
                nm.h3(new w79(eVar, str, d8fVar2));
                return;
            case 8:
                q99 q99Var = (q99) this.b;
                xl7 xl7Var = (xl7) this.c;
                p99 p99Var = (p99) this.d;
                a3e a3eVar = (a3e) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        int i5 = 0;
                        sQLiteCursor = xl7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(p99Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(i5)));
                            i5 = 0;
                        }
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th2;
                    }
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    break;
                }
                sQLiteCursor.dispose();
                nm.h3(new xx8((Object) q99Var, (Object) arrayList2, (Object) p99Var, (Object) a3eVar, (byte) 9));
                return;
            case 9:
                q99 q99Var2 = (q99) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                p99 p99Var2 = (p99) this.d;
                a3e a3eVar2 = (a3e) this.e;
                int i6 = q99Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < p99Var2.a()) {
                    pzd pzdVar = new pzd();
                    pzdVar.shortcut_id = p99Var2.a;
                    ConnectionsManager.getInstance(i6).sendRequest(pzdVar, new zv8(q99Var2, arrayList3, a3eVar2, b));
                    return;
                } else {
                    a3eVar2.id = arrayList3;
                    for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                        a3eVar2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i6).sendRequest(a3eVar2, null);
                    return;
                }
            case 10:
                v96 v96Var = (v96) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                ii9 ii9Var = (ii9) this.e;
                if (v96Var != null && ((fa6) v96Var).b.compareTo(u96.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, ii9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + ii9Var));
                return;
            case 11:
                ew9 ew9Var = (ew9) this.b;
                ix9 ix9Var = (ix9) this.c;
                ix9 ix9Var2 = (ix9) this.d;
                Handler handler = (Handler) this.e;
                if (ew9Var.W0 && ew9Var.z0 == 0 && ew9Var.w0) {
                    ew9Var.X.g(ew9Var.V, ew9Var.N, false);
                    ew9Var.x0 = false;
                    ew9Var.y0 = false;
                    ew9Var.F0 = 0.0f;
                    ew9Var.z0 = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    ew9Var.A0 = elapsedRealtimeNanos;
                    ew9Var.B0 = elapsedRealtimeNanos;
                    ew9Var.N0 = ew9Var.O0;
                    ew9Var.O0 = false;
                    ew9Var.i2 = 0L;
                    ew9Var.h2 = 0L;
                    ew9Var.g2 = 0L;
                    ew9Var.f2 = 0L;
                    ew9Var.G0 = ix9Var;
                    ew9Var.H0 = ix9Var2;
                    String[] strArr2 = ux9.a;
                    synchronized (ux9.class) {
                        ux9.b();
                        if (ix9Var == ix9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = ux9.a(ix9Var == ix9.b ? 0 : 1);
                    }
                    ew9Var.E0 = a;
                    ew9Var.C0 = ((Math.max(yv7.n3, Math.min(yv7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    ew9Var.D0 = (r3 - r4) * 1000000;
                    ew9Var.s.b("synthetic camera switch started: from=" + ix9Var + ", to=" + ix9Var2 + ", expectedWaitMs=" + ew9Var.E0 + ", targetBlurRadiusPx=" + (((ew9Var.X.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((ew9Var.C0 + ew9Var.D0) / 1000000));
                    ew9Var.t0 = -1L;
                    handler.removeCallbacks(ew9Var.d1);
                    handler.post(ew9Var.d1);
                    return;
                }
                return;
            case 12:
                s1a s1aVar = (s1a) this.b;
                q1a q1aVar = s1aVar.n;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ArrayList arrayList5 = s1aVar.i;
                ?? r6 = s1aVar.c;
                int i8 = s1aVar.a;
                boolean z6 = s1aVar.b;
                if (tLObject4 instanceof idd) {
                    s1aVar.e = true;
                    idd iddVar = (idd) tLObject4;
                    gj7.w1(i8).q4(iddVar.users, false);
                    gj7.w1(i8).j4(iddVar.chats, false);
                    xl7.b0(i8).r1(iddVar.users, iddVar.chats, true, true);
                    xl7.b0(i8).o1(iddVar.messages, false, true, false, 0, false, 3, 0L);
                    int i9 = 0;
                    while (i9 < iddVar.dialogs.size()) {
                        r1a b3 = r1a.b(i8, iddVar.dialogs.get(i9), iddVar.messages);
                        ?? r9 = r11;
                        while (true) {
                            if (r9 < r6.size()) {
                                if (((r1a) r6.get(r9)).a == b3.a) {
                                    b3.e = ((r1a) r6.get(r9)).e;
                                    ((r1a) r6.get(r9)).b = b3.b;
                                } else {
                                    r9++;
                                }
                            }
                        }
                        while (true) {
                            if (i3 < arrayList5.size()) {
                                i3 = ((r1a) arrayList5.get(i3)).a != b3.a ? i3 + 1 : 0;
                            } else {
                                arrayList5.add(b3);
                                if (b3.d()) {
                                    s1aVar.h++;
                                }
                            }
                        }
                        i9++;
                        r11 = false;
                    }
                    s1aVar.f = true;
                    s1aVar.g = iddVar.dialogs.size();
                    s1aVar.l();
                    nm.r(q1aVar);
                    nm.i3(q1aVar, 450L);
                    s1aVar.b = false;
                } else if (tLObject4 instanceof kdd) {
                    s1aVar.e = true;
                    kdd kddVar = (kdd) tLObject4;
                    gj7.w1(i8).q4(kddVar.users, false);
                    gj7.w1(i8).j4(kddVar.chats, false);
                    xl7.b0(i8).r1(kddVar.users, kddVar.chats, true, true);
                    xl7.b0(i8).o1(kddVar.messages, false, true, false, 0, false, 3, 0L);
                    for (int i10 = 0; i10 < kddVar.dialogs.size(); i10++) {
                        r1a b4 = r1a.b(i8, kddVar.dialogs.get(i10), kddVar.messages);
                        int i11 = 0;
                        while (true) {
                            if (i11 < r6.size()) {
                                if (((r1a) r6.get(i11)).a == b4.a) {
                                    b4.e = ((r1a) r6.get(i11)).e;
                                    ((r1a) r6.get(i11)).b = b4.b;
                                } else {
                                    i11++;
                                }
                            }
                        }
                        while (true) {
                            if (i2 < arrayList5.size()) {
                                i2 = ((r1a) arrayList5.get(i2)).a != b4.a ? i2 + 1 : 0;
                            } else {
                                arrayList5.add(b4);
                                if (b4.d()) {
                                    s1aVar.h++;
                                }
                            }
                        }
                    }
                    s1aVar.g = kddVar.count;
                    ArrayList arrayList6 = s1aVar.j;
                    int i12 = 0;
                    for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                        if (((r1a) arrayList6.get(i13)).b) {
                            i12++;
                        }
                    }
                    if (arrayList5.size() + i12 < s1aVar.g && kddVar.dialogs.size() != 0) {
                        z3 = false;
                    }
                    s1aVar.f = z3;
                    s1aVar.l();
                    nm.r(q1aVar);
                    nm.i3(q1aVar, 450L);
                    s1aVar.b = false;
                } else if (tLObject4 instanceof jdd) {
                    s1aVar.e = true;
                    arrayList5.addAll(arrayList4);
                    s1aVar.g = ((jdd) tLObject4).count;
                    s1aVar.h = 0;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        if (((r1a) arrayList4.get(i14)).d()) {
                            s1aVar.h++;
                        }
                    }
                    boolean z7 = s1aVar.f;
                    boolean z8 = arrayList5.size() >= s1aVar.g;
                    s1aVar.f = z8;
                    s1aVar.b = false;
                    if (z8 && !z7) {
                        s1aVar.l();
                    }
                } else if (tL_error3 != null) {
                    s1aVar.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error3.text)) {
                        s1aVar.b = true;
                    }
                }
                if (s1aVar.b != z6) {
                    gj7.w1(i8).d4.edit().putBoolean("savedMessagesUnsupported", s1aVar.b).apply();
                }
                s1aVar.d = false;
                return;
            case 13:
                i5a i5aVar = (i5a) this.b;
                zm3 zm3Var = (zm3) this.c;
                Activity activity2 = (Activity) this.d;
                g16 g16Var = (g16) this.e;
                zm3Var.showDialog(new lk5(activity2, zm3Var.getResourceProvider(), new or9(i5aVar, zm3Var, (byte) 21)));
                g16Var.v();
                return;
            case 14:
                i5a i5aVar2 = (i5a) this.b;
                zm3 zm3Var2 = (zm3) this.c;
                dpc dpcVar = (dpc) this.d;
                g16 g16Var2 = (g16) this.e;
                byte[] bArr = dpcVar.random_id;
                wie resourceProvider = zm3Var2.getResourceProvider();
                or9 or9Var = new or9(i5aVar2, dpcVar, b2);
                int i15 = uj9.u1;
                int currentAccount = zm3Var2.getCurrentAccount();
                Activity parentActivity = zm3Var2.getParentActivity();
                if (parentActivity != null) {
                    b2e b2eVar = new b2e();
                    b2eVar.random_id = bArr;
                    b2eVar.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(b2eVar, new av(parentActivity, resourceProvider, bArr, zm3Var2, or9Var, currentAccount));
                }
                g16Var2.v();
                return;
            case 15:
                vfa vfaVar = (vfa) this.b;
                hfa hfaVar = (hfa) this.c;
                File file2 = (File) this.d;
                xa7 xa7Var = (xa7) this.e;
                TLRPC.Document I0 = hfaVar.m.I0();
                if (I0.thumbs.isEmpty() || (I0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = xt5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            I0.thumbs.clear();
                            I0.thumbs.add(xt5.V(H2, 90.0f, 90.0f, 55, hfaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        I0.thumbs.clear();
                        tg4.g(e3, true);
                    }
                }
                nm.h3(new ml7(vfaVar, hfaVar, file2, I0, xa7Var, (byte) 25));
                return;
            case 16:
                vfa vfaVar2 = (vfa) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                hfa hfaVar2 = (hfa) this.e;
                String str6 = (String) this.d;
                if (tLObject5 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    sy6 mediaDataController = vfaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.M.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.R.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) hfaVar2.h;
                    h8c h8cVar = new h8c();
                    tL_documentAttributeSticker_layer55.stickerset = h8cVar;
                    h8cVar.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    z2 = false;
                }
                ArrayList arrayList7 = (ArrayList) vfaVar2.a.remove(str6);
                if (arrayList7 == null || arrayList7.isEmpty()) {
                    return;
                }
                if (z2) {
                    vfaVar2.getMessagesStorage().w1(((hfa) arrayList7.get(0)).m.k, null, null, false);
                }
                y5a secretChatHelper = vfaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) hfaVar2.d;
                xa7 xa7Var2 = hfaVar2.m;
                secretChatHelper.j(decryptedMessage, xa7Var2.k, hfaVar2.n, null, null, xa7Var2);
                return;
            case 17:
                jfa jfaVar = (jfa) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                w0e w0eVar = (w0e) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z9 = tLObject6 instanceof hcd;
                mfa mfaVar = jfaVar.b;
                vfa vfaVar3 = mfaVar.q;
                if (!z9) {
                    vfaVar3.H.l(mfaVar.j);
                    vfaVar3.getNotificationCenter().k(yv7.x1, Long.valueOf(mfaVar.j), w0eVar, tL_error4);
                    return;
                }
                mfaVar.k = ((hcd) tLObject6).id;
                ArrayList arrayList8 = mfaVar.f;
                HashSet hashSet = mfaVar.c;
                hashSet.remove(mfaVar.a);
                vfaVar3.getNotificationCenter().k(yv7.x1, Long.valueOf(mfaVar.j));
                if (hashSet.isEmpty()) {
                    p3e p3eVar = new p3e();
                    p3eVar.peer = mfaVar.g;
                    p3eVar.import_id = mfaVar.k;
                    vfaVar3.getConnectionsManager().sendRequest(p3eVar, new lfa(mfaVar, p3eVar));
                }
                mfaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList8.size();
                for (int i16 = 0; i16 < size; i16++) {
                    vfaVar3.getFileLoader().k0(false, 67108864, (String) arrayList8.get(i16), true);
                }
                return;
            case 18:
                pfa pfaVar = (pfa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                t9e t9eVar = (t9e) this.d;
                TLObject tLObject7 = (TLObject) this.e;
                qfa qfaVar = pfaVar.b;
                vfa vfaVar4 = qfaVar.o;
                vfaVar4.J.remove(qfaVar.e);
                if (tL_error5 == null) {
                    vfaVar4.getNotificationCenter().k(yv7.y1, qfaVar.e);
                } else {
                    vfaVar4.getNotificationCenter().k(yv7.y1, qfaVar.e, t9eVar, tL_error5);
                }
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    if (vfaVar4.getNotificationCenter().a.indexOfKey(yv7.z1) >= 0) {
                        vfaVar4.getNotificationCenter().k(yv7.z1, tLObject7);
                        return;
                    } else {
                        vfaVar4.getMediaDataController().j2(null, tLObject7, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 19:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ze zeVar2 = (ze) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                e2d e2dVar = (e2d) this.e;
                sessionsActivity.getClass();
                try {
                    zeVar2.dismiss();
                } catch (Exception e4) {
                    tg4.g(e4, true);
                }
                if (tL_error6 == null) {
                    sessionsActivity.d.remove(e2dVar);
                    sessionsActivity.z0();
                    m82 m82Var = sessionsActivity.a;
                    if (m82Var != null) {
                        m82Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ze zeVar3 = (ze) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                aqb aqbVar = (aqb) this.e;
                sessionsActivity2.getClass();
                try {
                    zeVar3.dismiss();
                } catch (Exception e5) {
                    tg4.g(e5, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity2.d.remove(aqbVar);
                    sessionsActivity2.e.remove(aqbVar);
                    sessionsActivity2.z0();
                    m82 m82Var2 = sessionsActivity2.a;
                    if (m82Var2 != null) {
                        m82Var2.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                cja cjaVar = (cja) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                tb1 tb1Var = (tb1) this.e;
                cjaVar.a = tLObject8;
                cjaVar.b = tL_error8;
                tb1Var.run();
                return;
            case 22:
                ((zja) this.b).m0((TLRPC.TL_error) this.c, (TLObject) this.e, (String) this.d);
                return;
            case 23:
                TLObject tLObject9 = (TLObject) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                pv0 pv0Var = (pv0) this.d;
                rzc rzcVar = (rzc) this.e;
                if (!emb.d(hqb.b, tLObject9)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    pv0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                rzcVar.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                pv0Var.a(Boolean.TRUE, "allowed");
                return;
            case 24:
                rma rmaVar = (rma) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                zla zlaVar = (zla) this.d;
                yxb yxbVar = (yxb) this.e;
                atomicReference.set(null);
                zlaVar.didReceivedNotification(yv7.z5, rmaVar.a, Long.valueOf(-yxbVar.id));
                return;
            case 25:
                eta etaVar = (eta) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                s7c s7cVar = (s7c) this.e;
                etaVar.y = false;
                int currentTime = etaVar.getConnectionsManager().getCurrentTime();
                if (tLObject10 instanceof ezc) {
                    etaVar.w = 0;
                    etaVar.h = currentTime;
                    etaVar.S = "ok";
                    etaVar.b((ezc) tLObject10, "report");
                    if (etaVar.c != null && etaVar.c.restricted) {
                        etaVar.S = "restricted";
                    }
                    r11 = true;
                } else {
                    if (tL_error9 != null) {
                        etaVar.v("report error " + tL_error9.text);
                        String h = gta.h(tL_error9);
                        if (h != null) {
                            etaVar.S = h;
                        }
                        String str8 = tL_error9.text;
                        if (str8 == null || !str8.startsWith("FLOOD_WAIT_")) {
                            int i17 = tL_error9.code;
                            if (i17 != 400 && i17 != 403 && !"SIM_BIND_NOT_IN_SCOPE".equals(tL_error9.text) && !"SIM_BIND_MOBILE_REQUIRED".equals(tL_error9.text)) {
                                etaVar.w = currentTime + 60;
                            }
                        } else {
                            etaVar.s = Math.max(60, Utilities.A(tL_error9.text).intValue()) + currentTime;
                        }
                    }
                    z = false;
                }
                if (z) {
                    etaVar.f.remove(s7cVar);
                }
                etaVar.D();
                d8f d8fVar3 = etaVar.L;
                if (d8fVar3 != null && etaVar.K == s7cVar.seq) {
                    etaVar.L = null;
                    etaVar.K = 0L;
                    d8fVar3.a(Boolean.valueOf(r11));
                }
                if (z) {
                    etaVar.m();
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                eta etaVar2 = (eta) this.b;
                String str9 = (String) this.d;
                s7c s7cVar2 = (s7c) this.c;
                mo9 mo9Var = (mo9) this.e;
                zjd zjdVar = new zjd();
                zjdVar.nonce = str9;
                zjdVar.status = s7cVar2;
                etaVar2.getConnectionsManager().sendRequest(zjdVar, new bi2((Object) etaVar2, (Object) s7cVar2, (Object) mo9Var, false, (Object) str9, (byte) 5), 2);
                return;
            case 28:
                b();
                return;
            default:
                c3b c3bVar = (c3b) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                fpc fpcVar = (fpc) this.d;
                r61[] r61VarArr = (r61[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift q1 = c3bVar.q1();
                g15.c(c3bVar.a).j(q1.gift_id, new yv0(c3bVar, q1, fpcVar, r61VarArr, zArr3, (byte) 8));
                return;
        }
    }

    public /* synthetic */ xx8(uv7 uv7Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = uv7Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }

    public /* synthetic */ xx8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ xx8(String str, e8f e8fVar, e eVar, d8f d8fVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = e8fVar;
        this.c = eVar;
        this.e = d8fVar;
    }
}
