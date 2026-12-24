// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$-CC;
import j$.util.Comparator$-EL;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_getPaidMessagesRevenue;
import org.telegram.tlgen.TLMethod_account_toggleNoPaidMessagesException;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.tlgen.TLMethod_messages_getExtendedMedia;
import org.telegram.tlgen.TLMethod_messages_sendInlineBotResult;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_getSavedStarGift;
import org.telegram.tlgen.TLMethod_payments_getStarGiftUpgradePreview;
import org.telegram.tlgen.TLMethod_payments_getStarGifts;
import org.telegram.tlgen.TLMethod_payments_getStarsGiftOptions;
import org.telegram.tlgen.TLMethod_payments_getStarsGiveawayOptions;
import org.telegram.tlgen.TLMethod_payments_getStarsStatus;
import org.telegram.tlgen.TLMethod_payments_getStarsSubscriptions;
import org.telegram.tlgen.TLMethod_payments_getStarsTopupOptions;
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;
import org.telegram.tlgen.TLMethod_payments_sendStarsForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ygb {
    public static volatile ygb[][] S = (ygb[][]) Array.newInstance((Class<?>) ygb.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public wgb B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public tgb N;
    public final int a;
    public final boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public long g;
    public boolean h;
    public boolean i;
    public ArrayList j;
    public boolean k;
    public boolean l;
    public ArrayList m;
    public boolean n;
    public boolean o;
    public ArrayList p;
    public String w;
    public boolean x;
    public boolean y;
    public TL_stars.StarsAmount f = TL_stars.StarsAmount.ofStars(0);
    public final ArrayList[] q = {new ArrayList(), new ArrayList(), new ArrayList()};
    public final boolean[] r = new boolean[3];
    public final String[] s = new String[3];
    public final boolean[] t = new boolean[3];
    public final boolean[] u = new boolean[3];
    public final ArrayList v = new ArrayList();
    public final ArrayList z = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public final LongSparseArray K = new LongSparseArray();
    public final LongSparseArray L = new LongSparseArray();
    public final ConcurrentHashMap M = new ConcurrentHashMap();
    public final ConcurrentHashMap O = new ConcurrentHashMap();
    public final ConcurrentHashMap P = new ConcurrentHashMap();
    public final Set Q = Collections.newSetFromMap(new ConcurrentHashMap());
    public final ConcurrentHashMap R = new ConcurrentHashMap();

    static {
        for (int i = 0; i < 2; i++) {
            for (int i2 = 0; i2 < 4; i2++) {
                T[i][i2] = new Object();
            }
        }
    }

    public ygb(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static h8c F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static ygb I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, jl jlVar) {
        return jlVar == null || u(i, jlVar.a).p().b >= jlVar.b;
    }

    public static void c(String str) {
        e R = LaunchActivity.R();
        ((R == null || R.visibleDialog != null) ? d61.Y() : d61.b0(R)).Q(R.raw.error, 36, d61.W(str)).j();
    }

    public static void d0(Context context, h8c h8cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(2131744510, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131744511, null);
        y50.v(null, 2131747393, alertDialog$Builder, null);
    }

    public static boolean h(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
        int i = savedStarGift.flags;
        if ((i & 2048) == 0 || (savedStarGift2.flags & 2048) == 0 || savedStarGift.saved_id != savedStarGift2.saved_id) {
            return ((i & 8) == 0 || (savedStarGift2.flags & 8) == 0 || savedStarGift.msg_id != savedStarGift2.msg_id) ? false : true;
        }
        return true;
    }

    public static TL_stars.StarGiftAttribute i(ArrayList arrayList, Class cls) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj;
            if (cls.isInstance(starGiftAttribute)) {
                return (TL_stars.StarGiftAttribute) cls.cast(starGiftAttribute);
            }
        }
        return null;
    }

    public static ArrayList j(ArrayList arrayList, Class cls) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj;
            if (cls.isInstance(starGiftAttribute)) {
                arrayList2.add((TL_stars.StarGiftAttribute) cls.cast(starGiftAttribute));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLMethod_messages_sendMultiMedia) {
            return ((TLMethod_messages_sendMultiMedia) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLMethod_messages_sendInlineBotResult) {
            return ((TLMethod_messages_sendInlineBotResult) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLMethod_messages_forwardMessages) {
            return ((TLMethod_messages_forwardMessages) tLObject).allow_paid_stars / r4.id.size();
        }
        if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            return ((TLRPC.TL_messages_sendMedia) tLObject).allow_paid_stars;
        }
        return 0L;
    }

    public static Context q(e eVar) {
        if (eVar != null && eVar.getContext() != null) {
            return eVar.getContext();
        }
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.O1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static ygb t(int i) {
        return v(i, false);
    }

    public static ygb u(int i, kl klVar) {
        return v(i, klVar == kl.b);
    }

    public static ygb v(int i, boolean z) {
        ygb ygbVar;
        ygb ygbVar2 = S[z ? 1 : 0][i];
        if (ygbVar2 != null) {
            return ygbVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            ygbVar = S[z ? 1 : 0][i];
            if (ygbVar == null) {
                ygb[] ygbVarArr = S[z ? 1 : 0];
                ygb ygbVar3 = new ygb(i, z);
                ygbVarArr[i] = ygbVar3;
                ygbVar = ygbVar3;
            }
        }
        return ygbVar;
    }

    public final long A(int i, long j) {
        wgb wgbVar = this.B;
        if (wgbVar == null) {
            return 0L;
        }
        rgb rgbVar = wgbVar.a;
        if (rgbVar.a == j && rgbVar.b == i && wgbVar.l) {
            return wgbVar.h;
        }
        return 0L;
    }

    public final long B(fi7 fi7Var) {
        TLRPC.Message message;
        if (fi7Var == null || (message = fi7Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || fi7Var.w3()) && fi7Var.k.fwd_from != null) ? A(fi7Var.k.fwd_from.saved_from_msg_id, fi7Var.d1()) : A(fi7Var.i1(), fi7.E0(fi7Var.k));
    }

    public final ogb C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        ogb ogbVar = (ogb) longSparseArray.get(j);
        if (ogbVar != null || !z) {
            return ogbVar;
        }
        ogb ogbVar2 = new ogb(this.a, j);
        longSparseArray.put(j, ogbVar2);
        return ogbVar2;
    }

    public final pgb D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        pgb pgbVar = (pgb) longSparseArray.get(j);
        if (pgbVar != null || !z) {
            return pgbVar;
        }
        pgb pgbVar2 = new pgb(this.a, j, true);
        longSparseArray.put(j, pgbVar2);
        return pgbVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, kyc kycVar) {
        Context context = LaunchActivity.O1;
        if (context == null) {
            context = a.b;
        }
        h8c F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new rv0((Object) this, (Object) kycVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = pq7.v1(this.a).m1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        JSONObject u = sz0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new f4b(this, kycVar, (byte) 7));
    }

    public final TL_stars.StarGift G(long j) {
        U();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return null;
            }
            TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList.get(i);
            if (starGift.id == j) {
                return starGift;
            }
            i++;
        }
    }

    public final void H(long j, kyc kycVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            kycVar.a(stargiftupgradepreview);
            return;
        }
        TLMethod_payments_getStarGiftUpgradePreview tLMethod_payments_getStarGiftUpgradePreview = new TLMethod_payments_getStarGiftUpgradePreview();
        tLMethod_payments_getStarGiftUpgradePreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarGiftUpgradePreview, new im7((Object) this, j, (Object) kycVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, kyc kycVar) {
        ef efVar = new ef(3, null, a.b);
        efVar.r(200L);
        TLMethod_payments_getSavedStarGift tLMethod_payments_getSavedStarGift = new TLMethod_payments_getSavedStarGift();
        tLMethod_payments_getSavedStarGift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getSavedStarGift, new ww0((Object) this, (Object) efVar, (Object) inputSavedStarGift, (Object) kycVar, (byte) 23));
    }

    public final boolean K(int i) {
        return this.e && !this.q[i].isEmpty();
    }

    public final void L() {
        this.e = false;
        m();
        this.e = true;
    }

    public final void M(long j) {
        pgb D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        ogb ogbVar = (ogb) this.K.get(j);
        if (ogbVar != null) {
            ogbVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            pgb D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            ogb ogbVar = (ogb) this.K.get(j);
            if (ogbVar != null) {
                ogbVar.g();
            }
        }
    }

    public final void O(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i >= longSparseArray.size()) {
                break;
            }
            if (((pgb) longSparseArray.valueAt(i)).j(str)) {
                arrayList.add(Long.valueOf(longSparseArray.keyAt(i)));
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i2 >= longSparseArray2.size()) {
                break;
            }
            ogb ogbVar = (ogb) longSparseArray2.valueAt(i2);
            pgb pgbVar = ogbVar.g;
            boolean z = pgbVar != null && pgbVar.j(str);
            Iterator it = ogbVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((pgb) it.next()).j(str);
            }
            if (z && !arrayList.contains(Long.valueOf(longSparseArray2.keyAt(i2)))) {
                arrayList.add(Long.valueOf(longSparseArray2.keyAt(i2)));
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            M(((Long) arrayList.get(i3)).longValue());
        }
    }

    public final void P() {
        if (this.x) {
            return;
        }
        this.v.clear();
        this.w = null;
        this.x = false;
        this.y = false;
        V();
    }

    public final void Q(boolean z) {
        for (int i = 0; i < 3; i++) {
            boolean[] zArr = this.t;
            if (!zArr[i]) {
                this.q[i].clear();
                this.s[i] = null;
                zArr[i] = false;
                this.u[i] = false;
                if (z) {
                    W(i);
                }
            }
        }
    }

    public final /* synthetic */ void S(ArrayList arrayList, Integer num, Long l, ArrayList arrayList2, ArrayList arrayList3) {
        int i = this.a;
        pq7.v1(i).o4(arrayList2, true);
        pq7.v1(i).h4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new jo((byte) 14)), new jo((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new jo((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        j38.f(i).k(j38.L3, new Object[0]);
        U();
    }

    public final void T(TL_stars.StarGifts starGifts) {
        this.C = false;
        this.D = true;
        boolean z = starGifts instanceof TL_stars.TL_starGifts;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (!z) {
            if (starGifts instanceof TL_stars.TL_starGiftsNotModified) {
                int i2 = this.F;
                long currentTimeMillis = System.currentTimeMillis();
                this.G = currentTimeMillis;
                et7 a0 = et7.a0(i);
                a0.a.b(new vr7(a0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
        pq7.v1(i).o4(tL_starGifts.users, false);
        pq7.v1(i).h4(tL_starGifts.chats, false);
        et7.a0(i).q1(tL_starGifts.users, tL_starGifts.chats, true, true);
        arrayList.clear();
        arrayList.addAll(tL_starGifts.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new jo((byte) 17)), new jo((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new jo((byte) 19)));
        this.F = tL_starGifts.hash;
        this.G = System.currentTimeMillis();
        j38.f(i).k(j38.L3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
        int i3 = this.F;
        long j = this.G;
        et7 a02 = et7.a0(i);
        a02.a.b(new vr7(a02, arrayList4, i3, j));
    }

    public final void U() {
        if (this.C) {
            return;
        }
        if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
            this.C = true;
            boolean z = this.E;
            int i = this.a;
            if (z) {
                int i2 = this.F;
                fz9 fz9Var = new fz9(this, (byte) 14);
                TLMethod_payments_getStarGifts tLMethod_payments_getStarGifts = new TLMethod_payments_getStarGifts();
                tLMethod_payments_getStarGifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarGifts, new aka(fz9Var, (byte) 2));
                return;
            }
            wka wkaVar = new wka(this, (byte) 13);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            et7 a0 = et7.a0(i);
            a0.a.b(new vfb(a0, arrayList3, arrayList2, arrayList, wkaVar, (byte) 1));
        }
    }

    public final void V() {
        if (this.b || this.x || this.y) {
            return;
        }
        this.x = true;
        TLMethod_payments_getStarsSubscriptions tLMethod_payments_getStarsSubscriptions = new TLMethod_payments_getStarsSubscriptions();
        tLMethod_payments_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
        String str = this.w;
        tLMethod_payments_getStarsSubscriptions.offset = str;
        if (str == null) {
            tLMethod_payments_getStarsSubscriptions.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarsSubscriptions, new cgb(this, (byte) 0));
    }

    public final void W(int i) {
        boolean[] zArr = this.t;
        if (zArr[i] || this.u[i]) {
            return;
        }
        zArr[i] = true;
        TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
        tLMethod_payments_getStarsTransactions.ton = this.b;
        tLMethod_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
        tLMethod_payments_getStarsTransactions.inbound = i == 1;
        tLMethod_payments_getStarsTransactions.outbound = i == 2;
        String str = this.s[i];
        tLMethod_payments_getStarsTransactions.offset = str;
        if (str == null) {
            tLMethod_payments_getStarsTransactions.offset = "";
        }
        tLMethod_payments_getStarsTransactions.limit = 50;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarsTransactions, new n52(this, i, (byte) 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04a7  */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(fi7 fi7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, kyc kycVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        i01 i01Var;
        vs9 vs9Var;
        jgb jgbVar;
        fi7 fi7Var2;
        int i;
        float f;
        ?? r2;
        ViewGroup viewGroup;
        TLRPC.Message message;
        String str2;
        boolean z3;
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        int i2;
        int i3;
        int i4;
        String G;
        String G2;
        String str3;
        char c;
        String G3;
        char c2;
        String G4;
        boolean z4;
        TLRPC.User a2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        int[] iArr;
        String M0;
        ViewGroup viewGroup2;
        TLRPC.Message message2;
        int i5;
        int i6;
        ViewGroup viewGroup3;
        jib jibVar;
        ViewGroup viewGroup4;
        xz5 xz5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        pq7.v1(this.a).o4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.O1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        h8c F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new nba(this, runnable, fi7Var, inputInvoice, tL_payments_paymentFormStars, kycVar, (byte) 11));
                return;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            int i7 = 0;
            long j3 = 0;
            while (i7 < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i7);
                i7++;
                j3 += tL_labeledPrice.amount;
            }
            if (fi7Var == null || fi7Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = fi7Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? fi7.E0(message3) : km3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User a22 = pq7.v1(i8).a2(Long.valueOf(j4));
                String r = uwc.r(a22);
                z2 = !uwc.v(a22);
                str = r;
                z = false;
                j2 = j3;
            } else {
                pq7 v1 = pq7.v1(i8);
                z = false;
                j2 = j3;
                TLRPC.Chat N0 = v1.N0(Long.valueOf(-j4));
                str = N0 == null ? "" : N0.title;
                z2 = false;
            }
            String str4 = tL_payments_paymentFormStars.title;
            runnable.run();
            int i9 = tL_payments_paymentFormStars.invoice.subscription_period;
            boolean[] zArr = new boolean[1];
            zArr[z ? 1 : 0] = z;
            int i10 = this.a;
            TLRPC.WebDocument webDocument = tL_payments_paymentFormStars.photo;
            long j5 = j2;
            jgb jgbVar2 = new jgb(this, j5, zArr, kycVar, context2, F, z2, str, fi7Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            vs9 vs9Var2 = new vs9(this, zArr, kycVar);
            i01 h = dg9.h(1, F, context2, false);
            TLRPC.User a23 = pq7.v1(i10).a2(Long.valueOf(j4));
            LinearLayout j6 = dg9.j(context2, 1);
            j6.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new iib(context2, 40, 0), mgf.c(-1.0f, -1));
            if (fi7Var == null || (message2 = fi7Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                i01Var = h;
                vs9Var = vs9Var2;
                jgbVar = jgbVar2;
                fi7Var2 = fi7Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    yg0 yg0Var = new yg0(context2);
                    yg0Var.setRoundRadius(cn.M(18.0f));
                    yg0Var.q(xz5.p(kld.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(yg0Var, mgf.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, mgf.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(cn.r1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(djb.c1("XTR ".concat(xo6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(cn.M(5.33f), 0, cn.M(5.33f), 0);
                    textView.setBackground(l8c.Z(cn.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = cn.M(20.0f);
                    int i11 = l8c.b5;
                    ShapeDrawable Z = l8c.Z(M, l8c.u0(i11, F));
                    j9c M2 = n9c.M(i11);
                    frameLayout3.setBackground(Z);
                    n9c.j(frameLayout3, Z, M2, null, F);
                    frameLayout3.setPadding(cn.M(1.33f), cn.M(1.33f), cn.M(1.33f), cn.M(1.33f));
                    frameLayout3.addView(textView, mgf.r(-2, 16, j38.D1));
                    frameLayout2.addView(frameLayout3, mgf.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    rib ribVar = new rib(i10, F, context2);
                    anf.a(ribVar);
                    ribVar.setOnClickListener(new xhb(ribVar, r2));
                    viewGroup.addView(ribVar, mgf.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    j6.addView(viewGroup, mgf.r(-1, j38.B1, 7));
                    TextView k = dg9.k(context2, r2, f);
                    k.setTypeface(cn.o());
                    int i12 = l8c.d5;
                    n9c.X(k, i12, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = xo6.M0(2131744565, null);
                        }
                        k.setText(u24.m(M0, k.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        k.setText(u24.m(webDocument != null ? str4 : xo6.M0(2131744572, null), k.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    j38.i(k);
                    k.setGravity(17);
                    j6.addView(k, mgf.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout j7 = dg9.j(context2, 0);
                        int M3 = cn.M(28.0f);
                        int i13 = l8c.U6;
                        Drawable Z2 = l8c.Z(M3, l8c.u0(i13, F));
                        j9c M4 = n9c.M(i13);
                        j7.setBackground(Z2);
                        n9c.j(j7, Z2, M4, null, F);
                        yg0 yg0Var2 = new yg0(context2);
                        yg0Var2.setRoundRadius(cn.M(14.0f));
                        le0 le0Var = new le0((h8c) null);
                        le0Var.q(a23);
                        yg0Var2.g(a23, le0Var);
                        j7.addView(yg0Var2, mgf.o(28, 28));
                        TextView textView2 = new TextView(context2);
                        textView2.setTextSize(r2, 13.0f);
                        n9c.X(textView2, l8c.A6, F);
                        textView2.setText(uwc.r(a23));
                        j7.addView(textView2, mgf.t(-2, -2, 16, 6, 0, 10, 0));
                        j6.addView(j7, mgf.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(r2, 14.0f);
                    n9c.X(textView3, i12, F);
                    if (fi7Var2 == null && (message = fi7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long E0 = fi7.E0(message);
                        TLRPC.Message message4 = fi7Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            E0 = km3.n(peer);
                        }
                        if (E0 < 0 && fi7Var2.d1() > 0 && (a2 = pq7.v1(i10).a2(Long.valueOf(fi7Var2.d1()))) != null && a2.bot) {
                            E0 = a2.id;
                        }
                        if (E0 >= 0) {
                            TLRPC.User a24 = pq7.v1(i10).a2(Long.valueOf(E0));
                            str2 = uwc.r(a24);
                            if (a24 != null && a24.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) fi7Var2.k.media;
                                i3 = 0;
                                int i14 = 0;
                                for (i2 = 0; i2 < tL_messageMediaPaidMedia.extended_media.size(); i2++) {
                                    TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i2);
                                    if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
                                        if ((((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).flags & 4) != 0) {
                                            z4 = r2;
                                        }
                                        z4 = false;
                                    } else {
                                        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                                            z4 = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media instanceof TLRPC.TL_messageMediaDocument;
                                        }
                                        z4 = false;
                                    }
                                    if (z4) {
                                        i3++;
                                    } else {
                                        i14++;
                                    }
                                }
                                if (i3 != 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i15 = (int) j5;
                                    if (i14 == r2) {
                                        G4 = xo6.M0(2131744581, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = xo6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = xo6.G(i15, str3, objArr);
                                } else if (i14 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = xo6.M0(2131744580, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = xo6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = xo6.G(i16, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i17 = (int) j5;
                                    if (i14 == r2) {
                                        G = xo6.M0(2131744581, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = xo6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M02 = i3 == r2 ? xo6.M0(2131744580, null) : xo6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M02;
                                    objArr3[2] = str2;
                                    G2 = xo6.G(i17, str5, objArr3);
                                }
                                textView3.setText(cn.W2(G2));
                            }
                        } else {
                            TLRPC.Chat N02 = pq7.v1(i10).N0(Long.valueOf(-E0));
                            str2 = N02 != null ? N02.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) fi7Var2.k.media;
                        i3 = 0;
                        int i142 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView3.setText(cn.W2(G2));
                    } else if (i <= 0) {
                        String r3 = uwc.r(a23);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView3.setText(cn.W2(xo6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = uwc.r(a23);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView3.setText(cn.W2(xo6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView3.setMaxWidth(ws5.a(textView3.getText(), textView3.getPaint()));
                    textView3.setGravity(17);
                    j6.addView(textView3, mgf.t(-2, -2, 1, 0, 6, 0, 18));
                    f81 f81Var = new f81(F, context2, r2);
                    if (i <= 0) {
                        f81Var.i(djb.b1(cn.W2(xo6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        f81Var.i(djb.b1(cn.W2(xo6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    j6.addView(f81Var, mgf.c(48.0f, -1));
                    vj6 vj6Var = new vj6(context2, F);
                    n9c.X(vj6Var, l8c.t6, F);
                    n9c.G(vj6Var, l8c.Rc, F);
                    vj6Var.setTextSize(r2, 14.0f);
                    vj6Var.setText(cn.R2(xo6.M0(i <= 0 ? 2131744569 : 2131744576, null), -1, 0, new bj1(context2, (byte) 20), null));
                    vj6Var.setGravity(17);
                    j6.addView(vj6Var, mgf.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    i01 i01Var2 = i01Var;
                    i01Var2.Q = j6;
                    f81Var.setOnClickListener(new r75(jgbVar, i01Var2, f81Var, (byte) 23));
                    i01Var2.setOnDismissListener(new fr8(vs9Var, (byte) 10));
                    i01Var2.E();
                    i01Var2.show();
                }
                yg0 yg0Var3 = new yg0(context2);
                yg0Var3.setRoundRadius(cn.M(80.0f));
                le0 le0Var2 = new le0((h8c) null);
                le0Var2.q(a23);
                yg0Var3.g(a23, le0Var2);
                viewGroup5.addView(yg0Var3, mgf.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                jib jibVar2 = new jib(context2, context2);
                jibVar2.setRoundRadius(cn.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) fi7Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    i01Var = h;
                    vs9Var = vs9Var2;
                    jgbVar = jgbVar2;
                    fi7Var2 = fi7Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        xz5Var = xz5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, fi7Var.k);
                        jibVar = jibVar2;
                        vs9Var = vs9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                jibVar = jibVar2;
                                vs9Var = vs9Var2;
                                xz5Var = xz5.i(ok4.y(messageMedia.photo.sizes, cn.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                jibVar = jibVar2;
                                vs9Var = vs9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    xz5Var = xz5.c(ok4.y(messageMedia.document.thumbs, cn.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            jibVar = jibVar2;
                            vs9Var = vs9Var2;
                        }
                        viewGroup4 = frameLayout;
                        xz5Var = null;
                        i01Var = h;
                        jgbVar = jgbVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        jibVar2 = jibVar;
                        jibVar2.k(xz5Var, "80_80_b2", null, null, null, fi7Var);
                        fi7Var2 = fi7Var;
                    }
                    viewGroup4 = frameLayout;
                    i01Var = h;
                    jgbVar = jgbVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    jibVar2 = jibVar;
                    jibVar2.k(xz5Var, "80_80_b2", null, null, null, fi7Var);
                    fi7Var2 = fi7Var;
                }
                viewGroup3.addView(jibVar2, mgf.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            rib ribVar2 = new rib(i10, F, context2);
            anf.a(ribVar2);
            ribVar2.setOnClickListener(new xhb(ribVar2, r2));
            viewGroup.addView(ribVar2, mgf.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j6.addView(viewGroup, mgf.r(-1, j38.B1, 7));
            TextView k2 = dg9.k(context2, r2, f);
            k2.setTypeface(cn.o());
            int i122 = l8c.d5;
            n9c.X(k2, i122, F);
            if (i <= 0) {
            }
            j38.i(k2);
            k2.setGravity(17);
            j6.addView(k2, mgf.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView32 = new TextView(context2);
            textView32.setTextSize(r2, 14.0f);
            n9c.X(textView32, i122, F);
            if (fi7Var2 == null) {
            }
            if (i <= 0) {
            }
            textView32.setMaxWidth(ws5.a(textView32.getText(), textView32.getPaint()));
            textView32.setGravity(17);
            j6.addView(textView32, mgf.t(-2, -2, 1, 0, 6, 0, 18));
            f81 f81Var2 = new f81(F, context2, r2);
            if (i <= 0) {
            }
            j6.addView(f81Var2, mgf.c(48.0f, -1));
            vj6 vj6Var2 = new vj6(context2, F);
            n9c.X(vj6Var2, l8c.t6, F);
            n9c.G(vj6Var2, l8c.Rc, F);
            vj6Var2.setTextSize(r2, 14.0f);
            vj6Var2.setText(cn.R2(xo6.M0(i <= 0 ? 2131744569 : 2131744576, null), -1, 0, new bj1(context2, (byte) 20), null));
            vj6Var2.setGravity(17);
            j6.addView(vj6Var2, mgf.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            i01 i01Var22 = i01Var;
            i01Var22.Q = j6;
            f81Var2.setOnClickListener(new r75(jgbVar, i01Var22, f81Var2, (byte) 23));
            i01Var22.setOnDismissListener(new fr8(vs9Var, (byte) 10));
            i01Var22.E();
            i01Var22.show();
        }
    }

    public final void Y(final fi7 fi7Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final kyc kycVar) {
        long j;
        String str;
        TLRPC.User a2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final h8c F = F();
            if (context == null) {
                return;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            if (fi7Var != null) {
                TLRPC.Message message = fi7Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? fi7.E0(message) : km3.n(peer);
                if (j < 0 && fi7Var.d1() > 0 && (a2 = pq7.v1(this.a).a2(Long.valueOf(fi7Var.d1()))) != null && a2.bot) {
                    j = a2.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = uwc.r(pq7.v1(i2).a2(Long.valueOf(j3)));
            } else {
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-j3));
                str = N0 == null ? "" : N0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
            tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tLMethod_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() { // from class: kfb
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final ygb ygbVar = ygb.this;
                    final kyc kycVar2 = kycVar;
                    final fi7 fi7Var2 = fi7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final h8c h8cVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    cn.g3(new Runnable() { // from class: nfb
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            fi7 fi7Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            df6 df6Var;
                            TLRPC.Message message2;
                            ygb ygbVar2 = ygb.this;
                            TLObject tLObject2 = tLObject;
                            kyc kycVar3 = kycVar2;
                            fi7 fi7Var4 = fi7Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            h8c h8cVar2 = h8cVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e R = LaunchActivity.R();
                            d61 Y = (R == null || R.visibleDialog != null) ? d61.Y() : d61.b0(R);
                            byte b = 0;
                            if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                                if (tL_error2 == null) {
                                    fi7Var3 = fi7Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!pq7.v1(ygbVar2.a).n5()) {
                                            kycVar3.a(Boolean.FALSE);
                                            ygb.d0(context3, h8cVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            sib sibVar = new sib(context3, h8cVar2, j6, 0, str6, new nba(ygbVar2, zArr, fi7Var4, inputInvoice3, tL_payments_paymentFormStars3, kycVar3, (byte) 10), j7);
                                            sibVar.setOnDismissListener(new p01(kycVar3, zArr));
                                            sibVar.show();
                                            return;
                                        }
                                    }
                                    fi7Var3 = fi7Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                                        JSONObject u = sz0.u(h8cVar2, false);
                                        if (u != null) {
                                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                                            tL_dataJSON.data = u.toString();
                                        }
                                        tLMethod_payments_getPaymentForm.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(ygbVar2.a).sendRequest(tLMethod_payments_getPaymentForm, new hq0((Object) ygbVar2, (Object) fi7Var3, (Object) inputInvoice3, (Object) kycVar3, (Object) Y, (byte) 17));
                                        return;
                                    }
                                }
                                kycVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (fi7Var3 != null) {
                                    TLMethod_messages_getExtendedMedia tLMethod_messages_getExtendedMedia = new TLMethod_messages_getExtendedMedia();
                                    tLMethod_messages_getExtendedMedia.peer = pq7.v1(ygbVar2.a).m1(j7);
                                    tLMethod_messages_getExtendedMedia.id.add(Integer.valueOf(fi7Var3.i1()));
                                    ConnectionsManager.getInstance(ygbVar2.a).sendRequest(tLMethod_messages_getExtendedMedia, null);
                                    return;
                                }
                                return;
                            }
                            kycVar3.a(Boolean.TRUE);
                            Utilities.d.b(new ufb(ygbVar2, (TLRPC.TL_payments_paymentResult) tLObject2, b));
                            if (fi7Var4 != null && (message2 = fi7Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = y50.e(context3, R.drawable.star_small_inner);
                                String M0 = xo6.M0(2131744538, null);
                                SpannableStringBuilder W2 = cn.W2(xo6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                t51 t51Var = new t51(Y.X(), Y.c);
                                t51Var.a.setImageDrawable(e);
                                t51Var.b.setText(M0);
                                t51Var.c.setText(W2);
                                Y.b(t51Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, xo6.M0(2131744502, null), cn.W2(xo6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null && (df6Var = launchActivity.z0) != null) {
                                        df6Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        ygbVar2.Q(true);
                                    }
                                    if (fi7Var4 == null) {
                                        TLMethod_messages_getExtendedMedia tLMethod_messages_getExtendedMedia2 = new TLMethod_messages_getExtendedMedia();
                                        tLMethod_messages_getExtendedMedia2.peer = pq7.v1(ygbVar2.a).m1(j7);
                                        tLMethod_messages_getExtendedMedia2.id.add(Integer.valueOf(fi7Var4.i1()));
                                        ConnectionsManager.getInstance(ygbVar2.a).sendRequest(tLMethod_messages_getExtendedMedia2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, xo6.M0(2131744604, null), cn.W2(xo6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.O1;
                            if (launchActivity != null) {
                                df6Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            ygbVar2.Q(true);
                            if (fi7Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, dyc dycVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        h8c F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
            tLMethod_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new hn7(this, dycVar, j, str2, context, F, chatInvite, str));
        }
    }

    public final boolean a(TLMethod tLMethod, ArrayList arrayList, Runnable runnable) {
        if (arrayList == null || arrayList.isEmpty() || l(tLMethod) <= 0) {
            return true;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int i1 = ((fi7) obj).i1();
            hashSet.add(Integer.valueOf(i1));
            if (this.Q.remove(Integer.valueOf(i1))) {
                this.R.put(Integer.valueOf(i1), new sta((Object) this, (Object) hashSet, (Object) runnable, (byte) 21));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        qjc qjcVar = pq7.v1(i).m4;
        TLRPC.TL_forumTopic g = qjcVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            mv6 mv6Var = qjcVar.a;
            if (((ArrayList) mv6Var.f(j)) != null) {
                qjcVar.getMessagesStorage().G1(qjcVar.getConnectionsManager().getCurrentTime(), -j, (List) mv6Var.f(j), true);
            }
            j38.f(i).k(j38.U3, Long.valueOf(j2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ca, code lost:
    
        if (r13.a == r7) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0074, code lost:
    
        if (r2.intValue() >= 3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x007a, code lost:
    
        if (r3 >= 100) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(fi7 fi7Var) {
        boolean z;
        be4 be4Var;
        e T2;
        tgb tgbVar;
        ?? r15;
        int i;
        String G;
        boolean z2;
        TLRPC.Message message = fi7Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || fi7.o3(message)) {
                return;
            }
            tgb tgbVar2 = this.N;
            if (tgbVar2 == null || tgbVar2.g <= 0 || !tgbVar2.m || tgbVar2.n || tgbVar2.o) {
                if (!el.a0(this.a, fi7.E0(fi7Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(fi7.E0(fi7Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(fi7.E0(fi7Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int i1 = fi7Var.i1();
                if (z) {
                    this.Q.add(Integer.valueOf(i1));
                }
                long E0 = fi7.E0(fi7Var.k);
                va vaVar = new va((byte) 8, this, z);
                be4Var = new be4((Object) this, z, i1, (byte) 5);
                T2 = LaunchActivity.T();
                tgbVar = this.N;
                if (tgbVar != null && (tgbVar.o || tgbVar.n)) {
                    this.N = null;
                    tgbVar = null;
                }
                if (tgbVar == null) {
                    if (T2 == null || T2.isRemovingFromStack()) {
                        z2 = true;
                    } else {
                        tgb tgbVar3 = this.N;
                        z2 = true;
                        z2 = true;
                        r15 = 1;
                        if (tgbVar3.b == E0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                    r15 = z2;
                } else {
                    r15 = 1;
                }
                if (T2 != null || T2.isRemovingFromStack()) {
                    be4Var.run();
                }
                tgb tgbVar4 = this.N;
                if (tgbVar4 == null) {
                    tgbVar4 = new tgb(T2, E0);
                    this.N = tgbVar4;
                }
                u51 u51Var = tgbVar4.e;
                q51 q51Var = tgbVar4.d;
                sgb sgbVar = tgbVar4.p;
                if (tgbVar4.n || tgbVar4.o) {
                    be4Var.run();
                    return;
                }
                tgbVar4.g += r15;
                tgbVar4.k.add(fi7Var);
                tgbVar4.h += j;
                tgbVar4.i = vaVar;
                tgbVar4.j.add(be4Var);
                if (tgbVar4.m && !z) {
                    tgbVar4.m = false;
                    cn.r(sgbVar);
                    w51 w51Var = tgbVar4.c;
                    w51Var.j = 5000;
                    w51Var.i(r15);
                    if (System.currentTimeMillis() - tgbVar4.l > 500) {
                        u51Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        u51Var.setAlpha(0.0f);
                        u51Var.setVisibility(8);
                    }
                }
                xgb xgbVar = tgbVar4.f;
                if (xgbVar != null && tgbVar4.m) {
                    xgbVar.b = 3000L;
                    cn.r(sgbVar);
                    cn.h3(sgbVar, 3000L);
                }
                kp kpVar = q51Var.b;
                int i2 = tgbVar4.g;
                if (i2 == 1) {
                    G = xo6.M0(2131747265, null);
                    i = 0;
                } else {
                    i = 0;
                    G = xo6.G(i2, "PaidMessageSentTitle", new Object[0]);
                }
                kpVar.setText(G);
                q51Var.c.setText(cn.W2(xo6.H(',', "PaidMessageSentSubtitle", Math.max(i, (int) tgbVar4.h))));
                q51Var.a.d();
                return;
            }
            z = true;
            int i12 = fi7Var.i1();
            if (z) {
            }
            long E02 = fi7.E0(fi7Var.k);
            va vaVar2 = new va((byte) 8, this, z);
            be4Var = new be4((Object) this, z, i12, (byte) 5);
            T2 = LaunchActivity.T();
            tgbVar = this.N;
            if (tgbVar != null) {
                this.N = null;
                tgbVar = null;
            }
            if (tgbVar == null) {
            }
            if (T2 != null) {
            }
            be4Var.run();
        }
    }

    public final void b0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i2 >= longSparseArray.size()) {
                break;
            }
            ((pgb) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            ogb ogbVar = (ogb) longSparseArray2.valueAt(i);
            pgb pgbVar = ogbVar.g;
            if (pgbVar != null) {
                pgbVar.p(tL_starGiftUnique);
            }
            Iterator it = ogbVar.h.values().iterator();
            while (it.hasNext()) {
                ((pgb) it.next()).p(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wgb c0(final fi7 fi7Var, final yx1 yx1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        rgb b = rgb.b(fi7Var);
        int i = this.a;
        ygb v = v(i, false);
        Context q = q(yx1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = yx1Var.a();
            if (a >= 0) {
                str = uwc.l(yx1Var.getMessagesController().a2(Long.valueOf(a)));
            } else {
                TLRPC.Chat N0 = yx1Var.getMessagesController().N0(Long.valueOf(-a));
                if (N0 != null) {
                    str = N0.title;
                }
            }
            final byte b2 = 0;
            new sib(q, yx1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: hgb
                public final /* synthetic */ ygb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(fi7Var, yx1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(fi7Var, yx1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        wgb wgbVar = this.B;
        if (wgbVar == null || !wgbVar.a.equals(b)) {
            wgb wgbVar2 = this.B;
            if (wgbVar2 != null) {
                wgbVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            wgb wgbVar3 = new wgb(this, b, fi7Var, yx1Var, z);
            this.B = wgbVar3;
            wgbVar3.n = l;
        }
        if (this.B.h + j > pq7.v1(i).r4.N2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new wgb(this, b, fi7Var, yx1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = yx1Var.a();
            if (a2 >= 0) {
                str2 = uwc.l(yx1Var.getMessagesController().a2(Long.valueOf(a2)));
            } else {
                TLRPC.Chat N02 = yx1Var.getMessagesController().N0(Long.valueOf(-a2));
                str2 = N02 != null ? N02.title : "";
            }
            final byte b3 = 1;
            new sib(q, yx1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: hgb
                public final /* synthetic */ ygb b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(fi7Var, yx1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(fi7Var, yx1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        wgb wgbVar4 = this.B;
        if (fi7Var != null) {
            TLRPC.Message message = fi7Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = fi7Var.k;
                message2.reactions.reactions_as_tags = fi7.E0(message2) == hwc.h(fi7Var.K1).e();
                fi7Var.k.reactions.can_see_list = fi7Var.A3() || fi7Var.B3();
            }
            for (int i2 = 0; i2 < fi7Var.k.reactions.results.size(); i2++) {
                if (!(fi7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            ugb ugbVar = wgbVar4.p;
            ygb ygbVar = wgbVar4.q;
            int i3 = ygbVar.a;
            q51 q51Var = wgbVar4.e;
            fi7 fi7Var2 = wgbVar4.b;
            if (!wgbVar4.i || wgbVar4.j) {
                boolean z4 = g41.a;
            } else {
                wgbVar4.h += j;
                System.currentTimeMillis();
                q51Var.c.a();
                q51Var.c.c(cn.W2(xo6.G((int) wgbVar4.h, "StarsSentText", new Object[0])), true, true);
                if (wgbVar4.m) {
                    wgbVar4.f.b = 5000L;
                    cn.r(ugbVar);
                    cn.h3(ugbVar, 5000L);
                }
                int i4 = j38.q1;
                if (z3) {
                    wgbVar4.l = true;
                    fi7Var2.f((int) j, wgbVar4.c(), true);
                    ygbVar.g += j;
                    j38.f(i3).k(i4, Long.valueOf(fi7.E0(fi7Var2.k)), Integer.valueOf(fi7Var2.i1()), fi7Var2.k.reactions);
                    j38.f(i3).k(j38.E3, new Object[0]);
                } else {
                    wgbVar4.l = false;
                    TLRPC.Message message3 = fi7Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = fi7Var2.k;
                        message4.reactions.reactions_as_tags = fi7.E0(message4) == hwc.h(fi7Var2.K1).e();
                        fi7Var2.k.reactions.can_see_list = fi7Var2.A3() || fi7Var2.B3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < fi7Var2.k.reactions.results.size(); i5++) {
                        if (fi7Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = fi7Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        fi7Var2.k.reactions.results.add(0, tL_reactionCount);
                        wgbVar4.k--;
                    }
                    j38.f(i3).k(i4, Long.valueOf(fi7.E0(fi7Var2.k)), Integer.valueOf(fi7Var2.i1()), fi7Var2.k.reactions);
                    wgbVar4.k += j;
                }
                q51Var.b.setText(wgbVar4.d());
            }
            wgb wgbVar5 = this.B;
            wgbVar5.n = l;
            return wgbVar5;
        }
        if (!z) {
            z3 = false;
            ugb ugbVar2 = wgbVar4.p;
            ygb ygbVar2 = wgbVar4.q;
            int i32 = ygbVar2.a;
            q51 q51Var2 = wgbVar4.e;
            fi7 fi7Var22 = wgbVar4.b;
            if (wgbVar4.i) {
            }
            boolean z42 = g41.a;
            wgb wgbVar52 = this.B;
            wgbVar52.n = l;
            return wgbVar52;
        }
        z3 = true;
        ugb ugbVar22 = wgbVar4.p;
        ygb ygbVar22 = wgbVar4.q;
        int i322 = ygbVar22.a;
        q51 q51Var22 = wgbVar4.e;
        fi7 fi7Var222 = wgbVar4.b;
        if (wgbVar4.i) {
        }
        boolean z422 = g41.a;
        wgb wgbVar522 = this.B;
        wgbVar522.n = l;
        return wgbVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, dyc dycVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!pq7.v1(i).n5()) {
            e R = LaunchActivity.R();
            if (R == null || R.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(R.getContext(), R.getResourceProvider());
                return;
            }
        }
        boolean z = pq7.v1(this.a).r4.z0.f && inputPeer != null;
        if ((!g41.b() && yk0.h().j()) || z) {
            if (!yk0.h().j()) {
                dycVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            z53 z53Var = new z53();
            z53Var.c = "inapp";
            z53Var.b = tL_starsTopupOption.store_product;
            fi9 a = z53Var.a();
            tk4.b("StarsController.buy starts queryProductDetails");
            yk0.h().o(Arrays.asList(a), new ov((Object) dycVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
            return;
        }
        TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
        tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
        tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
        tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
        tL_inputStorePaymentStarsTopup2.spend_purpose_peer = inputPeer;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup2;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        JSONObject u = sz0.u(F(), false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getPaymentForm, new zi8((Object) this, (Object) dycVar, (Object) tL_inputInvoiceStars, (byte) 23));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final dyc dycVar) {
        int i;
        Context context = LaunchActivity.O1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final h8c F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new sn7((Object) this, (Object) dycVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = km3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = pq7.v1(this.a).r1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            JSONObject u = sz0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new RequestDelegate() { // from class: lfb
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final ygb ygbVar = ygb.this;
                    final dyc dycVar2 = dycVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final h8c h8cVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    cn.g3(new Runnable() { // from class: pfb
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final dyc dycVar3 = dycVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                ygb.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                dycVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) tLObject4;
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoicePremiumGiftStars2;
                            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                                i2++;
                                j3 += tL_labeledPrice.amount;
                            }
                            final ygb ygbVar2 = ygb.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygbVar2.a);
                            final Context context4 = context3;
                            final h8c h8cVar2 = h8cVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() { // from class: xfb
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final ygb ygbVar3 = ygb.this;
                                    final dyc dycVar4 = dycVar3;
                                    final Context context5 = context4;
                                    final h8c h8cVar3 = h8cVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    cn.g3(new Runnable() { // from class: dgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            df6 df6Var;
                                            int i3;
                                            ygb ygbVar4 = ygb.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            dyc dycVar5 = dycVar4;
                                            Context context6 = context5;
                                            h8c h8cVar4 = h8cVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            d61 Y = (R == null || R.visibleDialog != null) ? d61.Y() : d61.b0(R);
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!pq7.v1(ygbVar4.a).n5()) {
                                                            dycVar5.a(Boolean.FALSE, null);
                                                            ygb.d0(context6, h8cVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            sib sibVar = new sib(context6, h8cVar4, j7, 6, str4, new op1((Object) ygbVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) dycVar5, (byte) 5), 0L);
                                                            sibVar.setOnDismissListener(new wfb((byte) 1, dycVar5, zArr));
                                                            sibVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        dycVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                dycVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new ufb(ygbVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            ygbVar4.Q(true);
                                            dycVar5.a(Boolean.TRUE, null);
                                            im0 b = km0.a(ygbVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                pq7.v1(ygbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            pq7.v1(ygbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.O1;
                                            if (launchActivity == null || (df6Var = launchActivity.z0) == null) {
                                                return;
                                            }
                                            df6Var.c(true);
                                        }
                                    });
                                }
                            });
                        }
                    });
                }
            });
        }
    }

    public final void e0(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        fi7 fi7Var = (fi7) list.get(0);
        long E0 = fi7.E0(fi7Var.k);
        int i = this.a;
        if (E0 >= 0) {
            pq7.v1(i).j3(pq7.v1(i).a2(Long.valueOf(E0)), 0, true, null);
        } else {
            pq7.v1(i).i3(0, -E0, true);
        }
        d61.b0(LaunchActivity.T()).Q(R.raw.error, 36, djb.b1(TextUtils.concat(xo6.G((int) fi7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", xo6.G((int) fi7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final dyc dycVar) {
        Context context = LaunchActivity.O1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final h8c F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new pv0(this, dycVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = km3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = pq7.v1(this.a).m1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        JSONObject u = sz0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
        tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
        tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftResale;
        ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() { // from class: tfb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final ygb ygbVar = ygb.this;
                final dyc dycVar2 = dycVar;
                final Context context3 = context2;
                final h8c h8cVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                cn.g3(new Runnable() { // from class: zfb
                    @Override // java.lang.Runnable
                    public final void run() {
                        df6 df6Var;
                        final ygb ygbVar2 = ygb.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final dyc dycVar3 = dycVar2;
                        Context context4 = context3;
                        h8c h8cVar2 = h8cVar;
                        long j6 = j4;
                        String str2 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        d61 Y = (R == null || R.visibleDialog != null) ? d61.Y() : d61.b0(R);
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!pq7.v1(ygbVar2.a).n5()) {
                                        dycVar3.a(Boolean.FALSE, null);
                                        ygb.d0(context4, h8cVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        sib sibVar = new sib(context4, h8cVar2, j6, 6, str2, new Runnable() { // from class: fgb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                ygb.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, dycVar3);
                                            }
                                        }, 0L);
                                        sibVar.setOnDismissListener(new wfb((byte) 2, dycVar3, zArr));
                                        sibVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    dycVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            dycVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.b(new ufb(ygbVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        ygbVar2.D = false;
                        ygbVar2.E = true;
                        ygbVar2.G = 0L;
                        ygbVar2.U();
                        ygbVar2.M(j7);
                        ygbVar2.Q(true);
                        dycVar3.a(Boolean.TRUE, null);
                        im0 b = km0.a(ygbVar2.a).b();
                        if (b != null && b.a(j7)) {
                            pq7.v1(ygbVar2.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        pq7.v1(ygbVar2.a).d4.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.O1;
                        if (launchActivity == null || (df6Var = launchActivity.z0) == null) {
                            return;
                        }
                        df6Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new ti9((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final cna cnaVar) {
        Context context = LaunchActivity.O1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final h8c F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: efb
                @Override // java.lang.Runnable
                public final void run() {
                    ygb ygbVar = ygb.this;
                    boolean z3 = ygbVar.e;
                    cna cnaVar2 = cnaVar;
                    if (z3) {
                        ygbVar.g(starGift, z, z2, j, tL_textWithEntities, cnaVar2);
                    } else {
                        ygb.c("NO_BALANCE");
                        cnaVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = km3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = pq7.v1(this.a).m1(j);
        tL_inputInvoiceStarGift.gift_id = starGift.id;
        tL_inputInvoiceStarGift.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputInvoiceStarGift.flags |= 2;
            tL_inputInvoiceStarGift.message = tL_textWithEntities;
        }
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        JSONObject u = sz0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGift;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new RequestDelegate() { // from class: ffb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final ygb ygbVar = ygb.this;
                final cna cnaVar2 = cnaVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final h8c h8cVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                cn.g3(new Runnable() { // from class: sfb
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final cna cnaVar3 = cnaVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            ygb.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            cnaVar3.a(Boolean.FALSE, null);
                            return;
                        }
                        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) tLObject2;
                        TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                        tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
                        tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGift2;
                        ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
                        int size = arrayList.size();
                        int i = 0;
                        final long j3 = 0;
                        while (i < size) {
                            TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                            i++;
                            j3 += tL_labeledPrice.amount;
                        }
                        final ygb ygbVar2 = ygb.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygbVar2.a);
                        final Context context4 = context3;
                        final h8c h8cVar2 = h8cVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() { // from class: yfb
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final ygb ygbVar3 = ygb.this;
                                final cna cnaVar4 = cnaVar3;
                                final Context context5 = context4;
                                final h8c h8cVar3 = h8cVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                cn.g3(new Runnable() { // from class: jfb
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        df6 df6Var;
                                        ?? r10;
                                        ygb ygbVar4 = ygb.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        cna cnaVar5 = cnaVar4;
                                        Context context6 = context5;
                                        h8c h8cVar4 = h8cVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e R = LaunchActivity.R();
                                        d61 Y = (R == null || R.visibleDialog != null) ? d61.Y() : d61.b0(R);
                                        if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!pq7.v1(ygbVar4.a).n5()) {
                                                        cnaVar5.a(Boolean.FALSE, null);
                                                        ygb.d0(context6, h8cVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        sib sibVar = new sib(context6, h8cVar4, j7, 6, str5, new agb(ygbVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, cnaVar5), 0L);
                                                        sibVar.setOnDismissListener(new ch(cnaVar5, zArr, (byte) 16));
                                                        sibVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    cnaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    cnaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            cnaVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.b(new ufb(ygbVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                        ygbVar4.D = false;
                                        ygbVar4.E = true;
                                        ygbVar4.G = 0L;
                                        ygbVar4.U();
                                        ygbVar4.M(j8);
                                        ygbVar4.Q(true);
                                        cnaVar5.a(Boolean.TRUE, null);
                                        im0 b = km0.a(ygbVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            pq7.v1(ygbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = cn.W2(xo6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull O0 = pq7.v1(ygbVar4.a).O0(j9);
                                            if (O0 != null) {
                                                O0.stargifts_count++;
                                                O0.flags2 |= 262144;
                                                pq7.v1(ygbVar4.a).g4(O0);
                                            }
                                            if (R instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) R;
                                                if (profileActivity.a() == j8) {
                                                    f79 f79Var = profileActivity.R;
                                                    if (f79Var != null) {
                                                        f79Var.S1(true);
                                                        profileActivity.R.l1(14);
                                                        r10 = 0;
                                                        profileActivity.H3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    d61 b0 = d61.b0(R);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = xo6.M0(2131744559, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = cn.W2(xo6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new sn7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            R.presentFragment(profileActivity2);
                                        } else if ((R instanceof yx1) && ((yx1) R).a() == j8) {
                                            d61 b02 = d61.b0(R);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = xo6.M0(2131744559, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = cn.W2(xo6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            j38 f = j38.f(ygbVar4.a);
                                            int i3 = j38.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            j38.f(ygbVar4.a).k(j38.t, Long.valueOf(j8), bool);
                                            yx1 na = yx1.na(j8);
                                            na.whenFullyVisible(new ti9((Object) na, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            R.presentFragment(na);
                                        }
                                        pq7.v1(ygbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.O1;
                                        if (launchActivity == null || (df6Var = launchActivity.z0) == null) {
                                            return;
                                        }
                                        df6Var.c(true);
                                    }
                                });
                            }
                        });
                    }
                });
            }
        });
    }

    public final void g0(LaunchActivity launchActivity, long j, String str) {
        if (m().amount < j && j > 0) {
            new sib(launchActivity, null, j, 4, str, new wd((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        w51 K = d61.b0(T2).K(R.raw.stars_topup, xo6.M0(2131744414, null), xo6.M0(2131744413, null), new ccb((byte) 3));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TLMethod_account_toggleNoPaidMessagesException tLMethod_account_toggleNoPaidMessagesException = new TLMethod_account_toggleNoPaidMessagesException();
        int i = this.a;
        tLMethod_account_toggleNoPaidMessagesException.user_id = pq7.v1(i).r1(j);
        if (j2 != 0) {
            tLMethod_account_toggleNoPaidMessagesException.parent_peer = pq7.v1(i).m1(j2);
        }
        tLMethod_account_toggleNoPaidMessagesException.refund_charged = z;
        tLMethod_account_toggleNoPaidMessagesException.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_toggleNoPaidMessagesException, new RequestDelegate() { // from class: egb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                cn.g3(new yr7(ygb.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, dyc dycVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.O1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        h8c F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = hwc.w0;
            byte b = 0;
            boolean[] zArr = {false};
            lgb lgbVar = new lgb(this, j, i, zArr, dycVar, context2, F, chatInvite, str);
            abb abbVar = new abb(this, zArr, dycVar);
            i01 h = dg9.h(1, F, context2, false);
            LinearLayout j2 = dg9.j(context2, 1);
            j2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new iib(context2, 40, 0), mgf.c(-1.0f, -1));
            yg0 yg0Var = new yg0(context2);
            yg0Var.setRoundRadius(cn.M(80.0f));
            le0 le0Var = new le0((h8c) null);
            le0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            le0Var.A = true;
            le0Var.n = (byte) 0;
            le0Var.m = false;
            le0.a(str2, null, null, le0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                yg0Var.m(xz5.i(ok4.y(photo.sizes, cn.M(80.0f), false, null, false), chatInvite.photo), "80_80", le0Var, chatInvite);
            } else {
                yg0Var.setImageDrawable(le0Var);
            }
            frameLayout.addView(yg0Var, mgf.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i2 = l8c.b5;
            n9c.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, mgf.e(26, 26, 17));
            imageView.setTranslationX(cn.M(26.0f));
            imageView.setTranslationY(cn.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, mgf.e(26, 26, 17));
            imageView2.setTranslationX(cn.M(26.0f));
            imageView2.setTranslationY(cn.M(26.0f));
            rib ribVar = new rib(i, F, context2);
            anf.a(ribVar);
            ribVar.setOnClickListener(new xhb(ribVar, b));
            frameLayout.addView(ribVar, mgf.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j2.addView(frameLayout, mgf.r(-1, j38.B1, 7));
            TextView k = dg9.k(context2, 1, 20.0f);
            k.setTypeface(cn.o());
            int i3 = l8c.d5;
            j19.y(k, i3, F, null, 2131744462);
            k.setGravity(17);
            TextView l = dg9.l(j2, k, mgf.t(-2, -2, 1, 0, 8, 0, 0), context2);
            l.setTextSize(1, 14.0f);
            n9c.X(l, i3, F);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
            int i4 = tL_starsSubscriptionPricing.period;
            if (i4 == 2592000) {
                l.setText(cn.W2(xo6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                l.setText(cn.W2(xo6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, i4 == 300 ? "5 minutes" : "a minute")));
            }
            l.setMaxWidth(ws5.a(l.getText(), l.getPaint()));
            l.setGravity(17);
            j2.addView(l, mgf.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 14.0f);
                n9c.X(textView, i3, F);
                textView.setText(u24.m(chatInvite.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                textView.setGravity(17);
                j2.addView(textView, mgf.t(-2, -2, 1, 0, 6, 0, 22));
            }
            f81 f81Var = new f81(F, context2, true);
            f81Var.i(xo6.M0(2131744471, null), false, true);
            j2.addView(f81Var, mgf.o(-1, 48));
            vj6 vj6Var = new vj6(context2, F);
            vj6Var.setText(cn.R2(xo6.M0(2131744470, null), -1, 0, new bj1(context2, (byte) 19), null));
            vj6Var.setGravity(17);
            vj6Var.setTextSize(1, 13.0f);
            n9c.X(vj6Var, l8c.v6, F);
            n9c.G(vj6Var, l8c.Rc, F);
            j2.addView(vj6Var, mgf.t(-1, -2, 49, 14, 14, 14, 6));
            h.Q = j2;
            f81Var.setOnClickListener(new r75(lgbVar, h, f81Var, (byte) 22));
            h.setOnDismissListener(new fr8(abbVar, (byte) 9));
            h.H(i2);
            e T2 = LaunchActivity.T();
            if (!cn.S1() && T2 != null && !cn.w1(T2)) {
                h.U(T2);
            }
            h.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = j38.E3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            j38.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            j38.f(i2).k(i, new Object[0]);
        }
    }

    public final TL_stars.SavedStarGift k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i >= longSparseArray.size()) {
                return null;
            }
            pgb pgbVar = (pgb) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < pgbVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) pgbVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final fi7 fi7Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (fi7Var == null) {
            runnable.run();
            return;
        }
        final long E0 = fi7.E0(fi7Var.k);
        final int i1 = fi7Var.i1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) fi7Var.k.media;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
        int i = this.a;
        tLMethod_messages_editMessage.peer = pq7.v1(i).m1(E0);
        tLMethod_messages_editMessage.flags |= 32768;
        tLMethod_messages_editMessage.schedule_date = fi7Var.k.date;
        tLMethod_messages_editMessage.id = i1;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        int i2 = 0;
        while (i2 < tL_messageMediaPaidMedia2.extended_media.size()) {
            TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia2.extended_media.get(i2);
            if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
                runnable.run();
                return;
            }
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.access_hash = photo.access_hash;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputMediaPhoto.id = tL_inputPhoto;
                tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaPhoto);
            } else {
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) messageMedia).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = tL_inputDocument;
                    tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaDocument);
                }
            }
            i2++;
            tL_messageMediaPaidMedia2 = tL_messageMediaPaidMedia;
        }
        tLMethod_messages_editMessage.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_editMessage, new RequestDelegate() { // from class: ggb
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                cn.g3(new uq7(ygb.this, tLObject, runnable, tL_error, z, E0, i1, fi7Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            TLMethod_payments_getStarsStatus tLMethod_payments_getStarsStatus = new TLMethod_payments_getStarsStatus();
            tLMethod_payments_getStarsStatus.ton = this.b;
            tLMethod_payments_getStarsStatus.peer = new TLRPC.TL_inputPeerSelf();
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarsStatus, new f4b(this, runnable, (byte) 6));
        }
        if (!z || this.g <= 0) {
            return this.f;
        }
        jl n = jl.n(this.f);
        return jl.h(Math.max(0L, n.a() - this.g), n.a).q();
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final jl p() {
        jl m = jl.m(m());
        if (m == null) {
            return jl.j(0L, this.b ? kl.b : kl.a);
        }
        return m;
    }

    public final ArrayList r() {
        if (this.k || this.l) {
            return this.m;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_payments_getStarsGiftOptions(), new cgb(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_payments_getStarsGiveawayOptions(), new cgb(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_payments_getStarsTopupOptions(), new cgb(this, (byte) 1));
        return this.j;
    }

    public final long x(fi7 fi7Var) {
        Long l;
        wgb wgbVar = this.B;
        if (wgbVar != null && wgbVar.a.equals(rgb.b(fi7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long D1 = fi7Var == null ? null : fi7Var.D1();
        if (D1 != null) {
            return D1.longValue();
        }
        Long A1 = pq7.v1(this.a).A1();
        if (A1 != null) {
            return A1.longValue();
        }
        return 0L;
    }

    public final long y(rgb rgbVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        wgb wgbVar = this.B;
        if (wgbVar != null && wgbVar.a.equals(rgbVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (tL_messageReactions != null && (arrayList = tL_messageReactions.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                TLRPC.MessageReactor messageReactor = arrayList.get(i);
                i++;
                TLRPC.MessageReactor messageReactor2 = messageReactor;
                if (messageReactor2 != null && messageReactor2.my) {
                    if (messageReactor2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    TLRPC.Peer peer = messageReactor2.peer_id;
                    if (peer != null) {
                        l2 = Long.valueOf(km3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long A1 = pq7.v1(this.a).A1();
        if (A1 != null) {
            return A1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, kyc kycVar) {
        TLMethod_account_getPaidMessagesRevenue tLMethod_account_getPaidMessagesRevenue = new TLMethod_account_getPaidMessagesRevenue();
        int i = this.a;
        tLMethod_account_getPaidMessagesRevenue.user_id = pq7.v1(i).r1(j);
        if (j2 != 0) {
            tLMethod_account_getPaidMessagesRevenue.parent_peer = pq7.v1(i).m1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPaidMessagesRevenue, new yj1(kycVar, (byte) 2));
    }
}
