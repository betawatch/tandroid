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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wza {
    public static volatile wza[][] S = (wza[][]) Array.newInstance((Class<?>) wza.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance((Class<?>) Object.class, 2, 4);
    public boolean A;
    public uza B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public rza N;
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

    public wza(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static kqb F() {
        e S2 = LaunchActivity.S();
        if (S2 != null) {
            return S2.getResourceProvider();
        }
        return null;
    }

    public static wza I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, nj njVar) {
        return njVar == null || u(i, njVar.a).p().b >= njVar.b;
    }

    public static void c(String str) {
        e Q = LaunchActivity.Q();
        ((Q == null || Q.visibleDialog != null) ? e31.Y() : e31.b0(Q)).Q(R.raw.error, 36, e31.W(str)).j();
    }

    public static void d0(Context context, kqb kqbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        String M0 = sc6.M0(2131744709, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131744710, null);
        b00.u(null, 2131747550, alertDialog$Builder, null);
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
        if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
            return ((TLRPC.TL_messages_sendMultiMedia) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
            return ((TLRPC.TL_messages_sendInlineBotResult) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
            return ((TLRPC.TL_messages_forwardMessages) tLObject).allow_paid_stars / r4.id.size();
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
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.H1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static wza t(int i) {
        return v(i, false);
    }

    public static wza u(int i, oj ojVar) {
        return v(i, ojVar == oj.b);
    }

    public static wza v(int i, boolean z) {
        wza wzaVar;
        wza wzaVar2 = S[z ? 1 : 0][i];
        if (wzaVar2 != null) {
            return wzaVar2;
        }
        synchronized (T[z ? 1 : 0][i]) {
            wzaVar = S[z ? 1 : 0][i];
            if (wzaVar == null) {
                wza[] wzaVarArr = S[z ? 1 : 0];
                wza wzaVar3 = new wza(i, z);
                wzaVarArr[i] = wzaVar3;
                wzaVar = wzaVar3;
            }
        }
        return wzaVar;
    }

    public final long A(int i, long j) {
        uza uzaVar = this.B;
        if (uzaVar == null) {
            return 0L;
        }
        pza pzaVar = uzaVar.a;
        if (pzaVar.a == j && pzaVar.b == i && uzaVar.l) {
            return uzaVar.h;
        }
        return 0L;
    }

    public final long B(y57 y57Var) {
        TLRPC.Message message;
        if (y57Var == null || (message = y57Var.k) == null) {
            return 0L;
        }
        return ((message.isThreadMessage || y57Var.k3()) && y57Var.k.fwd_from != null) ? A(y57Var.k.fwd_from.saved_from_msg_id, y57Var.Z0()) : A(y57Var.e1(), y57.B0(y57Var.k));
    }

    public final mza C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        mza mzaVar = (mza) longSparseArray.get(j);
        if (mzaVar != null || !z) {
            return mzaVar;
        }
        mza mzaVar2 = new mza(this.a, j);
        longSparseArray.put(j, mzaVar2);
        return mzaVar2;
    }

    public final nza D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        nza nzaVar = (nza) longSparseArray.get(j);
        if (nzaVar != null || !z) {
            return nzaVar;
        }
        nza nzaVar2 = new nza(this.a, j, true);
        longSparseArray.put(j, nzaVar2);
        return nzaVar2;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, gfc gfcVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        kqb F = F();
        if (starGift == null || context == null) {
            return;
        }
        if (!this.e) {
            o(new us0((Object) this, (Object) gfcVar, (Object) starGift, j, (Object) tL_textWithEntities, z, (byte) 8));
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ce7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = xw0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new tua(this, gfcVar, (byte) 3));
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

    public final void H(long j, gfc gfcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            gfcVar.a(stargiftupgradepreview);
            return;
        }
        TL_stars.getStarGiftUpgradePreview getstargiftupgradepreview = new TL_stars.getStarGiftUpgradePreview();
        getstargiftupgradepreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftupgradepreview, new w97((Object) this, j, (Object) gfcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, gfc gfcVar) {
        hd hdVar = new hd(3, null, a.b);
        hdVar.q(200L);
        TL_stars.getSavedStarGift getsavedstargift = new TL_stars.getSavedStarGift();
        getsavedstargift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(getsavedstargift, new au0((Object) this, (Object) hdVar, (Object) inputSavedStarGift, (Object) gfcVar, (byte) 21));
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
        nza D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        mza mzaVar = (mza) this.K.get(j);
        if (mzaVar != null) {
            mzaVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            nza D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            mza mzaVar = (mza) this.K.get(j);
            if (mzaVar != null) {
                mzaVar.g();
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
            if (((nza) longSparseArray.valueAt(i)).j(str)) {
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
            mza mzaVar = (mza) longSparseArray2.valueAt(i2);
            nza nzaVar = mzaVar.g;
            boolean z = nzaVar != null && nzaVar.j(str);
            Iterator it = mzaVar.h.values().iterator();
            while (it.hasNext()) {
                z = z || ((nza) it.next()).j(str);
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
        ce7.s1(i).j4(arrayList2, true);
        ce7.s1(i).c4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new mm((byte) 14)), new mm((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new mm((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        ep7.f(i).k(ep7.H3, new Object[0]);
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
                rg7 a0 = rg7.a0(i);
                a0.a.c(new bf7(a0, arrayList, i2, currentTimeMillis));
                return;
            }
            return;
        }
        TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
        ce7.s1(i).j4(tL_starGifts.users, false);
        ce7.s1(i).c4(tL_starGifts.chats, false);
        rg7.a0(i).n1(tL_starGifts.users, tL_starGifts.chats, true, true);
        arrayList.clear();
        arrayList.addAll(tL_starGifts.gifts);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, Comparator$-EL.thenComparingInt(Comparator$-CC.comparingInt(new mm((byte) 17)), new mm((byte) 18)));
        ArrayList arrayList3 = this.I;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        Collections.sort(arrayList3, Comparator$-CC.comparingInt(new mm((byte) 19)));
        this.F = tL_starGifts.hash;
        this.G = System.currentTimeMillis();
        ep7.f(i).k(ep7.H3, new Object[0]);
        ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
        int i3 = this.F;
        long j = this.G;
        rg7 a02 = rg7.a0(i);
        a02.a.c(new bf7(a02, arrayList4, i3, j));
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
                ak9 ak9Var = new ak9(this, (byte) 10);
                TL_stars.getStarGifts getstargifts = new TL_stars.getStarGifts();
                getstargifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(getstargifts, new is9(ak9Var, (byte) 3));
                return;
            }
            qia qiaVar = new qia(this, (byte) 7);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            rg7 a0 = rg7.a0(i);
            a0.a.c(new xq7((Object) a0, (Object) arrayList3, (Object) arrayList2, (Object) arrayList, (Object) qiaVar, (byte) 28));
        }
    }

    public final void V() {
        if (this.b || this.x || this.y) {
            return;
        }
        this.x = true;
        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
        String str = this.w;
        tL_getStarsSubscriptions.offset = str;
        if (str == null) {
            tL_getStarsSubscriptions.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_getStarsSubscriptions, new zya(this, (byte) 0));
    }

    public final void W(int i) {
        boolean[] zArr = this.t;
        if (zArr[i] || this.u[i]) {
            return;
        }
        zArr[i] = true;
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = this.b;
        tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
        tL_payments_getStarsTransactions.inbound = i == 1;
        tL_payments_getStarsTransactions.outbound = i == 2;
        String str = this.s[i];
        tL_payments_getStarsTransactions.offset = str;
        if (str == null) {
            tL_payments_getStarsTransactions.offset = "";
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsTransactions, new g22(this, i, (byte) 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04aa  */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(y57 y57Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, Runnable runnable, gfc gfcVar) {
        long j;
        boolean z;
        long j2;
        String str;
        boolean z2;
        nx0 nx0Var;
        ld9 ld9Var;
        gza gzaVar;
        y57 y57Var2;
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
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        int[] iArr;
        String M0;
        ViewGroup viewGroup2;
        TLRPC.Message message2;
        int i5;
        int i6;
        ViewGroup viewGroup3;
        j1b j1bVar;
        ViewGroup viewGroup4;
        io5 io5Var;
        TLRPC.Peer peer2;
        if (tL_payments_paymentFormStars == null || tL_payments_paymentFormStars.invoice == null) {
            return;
        }
        ce7.s1(this.a).j4(tL_payments_paymentFormStars.users, false);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        kqb F = F();
        if (context2 != null) {
            if (!this.e) {
                o(new r8a(this, runnable, y57Var, inputInvoice, tL_payments_paymentFormStars, gfcVar, (byte) 6));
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
            if (y57Var == null || y57Var.D != 29) {
                j = tL_payments_paymentFormStars.bot_id;
            } else {
                TLRPC.Message message3 = y57Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                j = (messageFwdHeader2 == null || (peer2 = messageFwdHeader2.from_id) == null) ? y57.B0(message3) : fg3.n(peer2);
            }
            long j4 = j;
            int i8 = this.a;
            if (j4 >= 0) {
                TLRPC.User X12 = ce7.s1(i8).X1(Long.valueOf(j4));
                String r = cec.r(X12);
                z2 = !cec.v(X12);
                str = r;
                z = false;
                j2 = j3;
            } else {
                ce7 s1 = ce7.s1(i8);
                z = false;
                j2 = j3;
                TLRPC.Chat M02 = s1.M0(Long.valueOf(-j4));
                str = M02 == null ? "" : M02.title;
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
            gza gzaVar2 = new gza(this, j5, zArr, gfcVar, context2, F, z2, str, y57Var, inputInvoice, tL_payments_paymentFormStars, i9, j4);
            ld9 ld9Var2 = new ld9(this, zArr, gfcVar);
            nx0 h = ck9.h(1, F, context2, false);
            TLRPC.User X13 = ce7.s1(i10).X1(Long.valueOf(j4));
            LinearLayout j6 = ck9.j(context2, 1);
            j6.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
            ViewGroup frameLayout = new FrameLayout(context2);
            frameLayout.addView(new i1b(context2, 40, 0), que.c(-1.0f, -1));
            if (y57Var == null || (message2 = y57Var.k) == null || !(message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                nx0Var = h;
                ld9Var = ld9Var2;
                gzaVar = gzaVar2;
                y57Var2 = y57Var;
                i = i9;
                f = 20.0f;
                ViewGroup viewGroup5 = frameLayout;
                if (webDocument != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    de0 de0Var = new de0(context2);
                    de0Var.setRoundRadius(gl.M(18.0f));
                    de0Var.q(io5.p(g0d.c(webDocument)), "80_80", null, null);
                    frameLayout2.addView(de0Var, que.e(80, 80, 48));
                    viewGroup5.addView(frameLayout2, que.e(80, 87, 17));
                    TextView textView = new TextView(context2);
                    textView.setTypeface(gl.o1("fonts/num.otf"));
                    r2 = 1;
                    textView.setTextSize(1, 13.0f);
                    textView.setTextColor(-1);
                    textView.setText(b2b.T0("XTR ".concat(sc6.E((int) j5, ',')), 0.85f, null));
                    textView.setPadding(gl.M(5.33f), 0, gl.M(5.33f), 0);
                    textView.setBackground(pqb.b0(gl.M(16.0f), -1133566));
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = gl.M(20.0f);
                    int i11 = pqb.h5;
                    ShapeDrawable b0 = pqb.b0(M, pqb.v0(i11, F));
                    jrb M2 = nrb.M(i11);
                    frameLayout3.setBackground(b0);
                    nrb.j(frameLayout3, b0, M2, null, F);
                    frameLayout3.setPadding(gl.M(1.33f), gl.M(1.33f), gl.M(1.33f), gl.M(1.33f));
                    frameLayout3.addView(textView, que.r(-2, 16, ep7.D1));
                    frameLayout2.addView(frameLayout3, que.a(-2.0f, 18.66f, 81));
                    viewGroup = viewGroup5;
                    q1b q1bVar = new q1b(i10, F, context2);
                    g1f.a(q1bVar);
                    q1bVar.setOnClickListener(new x0b(q1bVar, r2));
                    viewGroup.addView(q1bVar, que.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                    j6.addView(viewGroup, que.r(-1, ep7.B1, 7));
                    TextView textView2 = new TextView(context2);
                    textView2.setTextSize(r2, f);
                    textView2.setTypeface(gl.o());
                    int i12 = pqb.j5;
                    nrb.X(textView2, i12, F);
                    if (i <= 0) {
                        if (webDocument != null) {
                            M0 = str4;
                            iArr = null;
                        } else {
                            iArr = null;
                            M0 = sc6.M0(2131744764, null);
                        }
                        textView2.setText(yv3.m(M0, textView2.getPaint().getFontMetricsInt(), false, iArr, 0));
                    } else {
                        textView2.setText(yv3.m(webDocument != null ? str4 : sc6.M0(2131744771, null), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    }
                    ep7.i(textView2);
                    textView2.setGravity(17);
                    j6.addView(textView2, que.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
                    if (webDocument != null) {
                        LinearLayout j7 = ck9.j(context2, 0);
                        int M3 = gl.M(28.0f);
                        int i13 = pqb.a7;
                        Drawable b02 = pqb.b0(M3, pqb.v0(i13, F));
                        jrb M4 = nrb.M(i13);
                        j7.setBackground(b02);
                        nrb.j(j7, b02, M4, null, F);
                        de0 de0Var2 = new de0(context2);
                        de0Var2.setRoundRadius(gl.M(14.0f));
                        rb0 rb0Var = new rb0((kqb) null);
                        rb0Var.q(X13);
                        de0Var2.g(X13, rb0Var);
                        j7.addView(de0Var2, que.o(28, 28));
                        TextView textView3 = new TextView(context2);
                        textView3.setTextSize(r2, 13.0f);
                        nrb.X(textView3, pqb.G6, F);
                        textView3.setText(cec.r(X13));
                        j7.addView(textView3, que.t(-2, -2, 16, 6, 0, 10, 0));
                        j6.addView(j7, que.t(-2, 28, 1, 0, 8, 0, 2));
                    }
                    TextView textView4 = new TextView(context2);
                    textView4.setTextSize(r2, 14.0f);
                    nrb.X(textView4, i12, F);
                    if (y57Var2 == null && (message = y57Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                        long B0 = y57.B0(message);
                        TLRPC.Message message4 = y57Var2.k;
                        if (message4 != null && (messageFwdHeader = message4.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                            B0 = fg3.n(peer);
                        }
                        if (B0 < 0 && y57Var2.Z0() > 0 && (X1 = ce7.s1(i10).X1(Long.valueOf(y57Var2.Z0()))) != null && X1.bot) {
                            B0 = X1.id;
                        }
                        if (B0 >= 0) {
                            TLRPC.User X14 = ce7.s1(i10).X1(Long.valueOf(B0));
                            str2 = cec.r(X14);
                            if (X14 != null && X14.bot) {
                                z3 = r2;
                                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) y57Var2.k.media;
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
                                        G4 = sc6.M0(2131744780, null);
                                        c2 = 0;
                                    } else {
                                        c2 = 0;
                                        G4 = sc6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = G4;
                                    objArr[r2] = str2;
                                    G2 = sc6.G(i15, str3, objArr);
                                } else if (i14 == 0) {
                                    str3 = z3 ? "StarsConfirmPurchaseMediaBotOne2" : "StarsConfirmPurchaseMediaOne2";
                                    int i16 = (int) j5;
                                    if (i3 == r2) {
                                        G3 = sc6.M0(2131744779, null);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G3 = sc6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[0]);
                                    }
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c] = G3;
                                    objArr2[r2] = str2;
                                    G2 = sc6.G(i16, str3, objArr2);
                                } else {
                                    String str5 = z3 ? "StarsConfirmPurchaseMediaBotTwo2" : "StarsConfirmPurchaseMediaTwo2";
                                    int i17 = (int) j5;
                                    if (i14 == r2) {
                                        G = sc6.M0(2131744780, null);
                                        i4 = 0;
                                    } else {
                                        i4 = 0;
                                        G = sc6.G(i14, "StarsConfirmPurchaseMedia_Photos", new Object[0]);
                                    }
                                    String M03 = i3 == r2 ? sc6.M0(2131744779, null) : sc6.G(i3, "StarsConfirmPurchaseMedia_Videos", new Object[i4]);
                                    Object[] objArr3 = new Object[3];
                                    objArr3[i4] = G;
                                    objArr3[r2] = M03;
                                    objArr3[2] = str2;
                                    G2 = sc6.G(i17, str5, objArr3);
                                }
                                textView4.setText(gl.T2(G2));
                            }
                        } else {
                            TLRPC.Chat M04 = ce7.s1(i10).M0(Long.valueOf(-B0));
                            str2 = M04 != null ? M04.title : "";
                        }
                        z3 = false;
                        tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) y57Var2.k.media;
                        i3 = 0;
                        int i142 = 0;
                        while (i2 < tL_messageMediaPaidMedia.extended_media.size()) {
                        }
                        if (i3 != 0) {
                        }
                        textView4.setText(gl.T2(G2));
                    } else if (i <= 0) {
                        String r3 = cec.r(X13);
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = str4;
                        objArr4[r2] = r3;
                        textView4.setText(gl.T2(sc6.K("StarsConfirmSubscriptionText2", (int) j5, ',', objArr4)));
                    } else {
                        String r4 = cec.r(X13);
                        Object[] objArr5 = new Object[2];
                        objArr5[0] = str4;
                        objArr5[r2] = r4;
                        textView4.setText(gl.T2(sc6.K("StarsConfirmPurchaseText2", (int) j5, ',', objArr5)));
                    }
                    textView4.setMaxWidth(jh5.a(textView4.getText(), textView4.getPaint()));
                    textView4.setGravity(17);
                    j6.addView(textView4, que.t(-2, -2, 1, 0, 6, 0, 18));
                    d51 d51Var = new d51(F, context2, r2);
                    if (i <= 0) {
                        d51Var.i(b2b.S0(gl.T2(sc6.H(',', "StarsConfirmSubscriptionButton", (int) j5))), false, r2);
                    } else {
                        d51Var.i(b2b.S0(gl.T2(sc6.H(',', "StarsConfirmPurchaseButton", (int) j5))), false, r2);
                    }
                    j6.addView(d51Var, que.c(48.0f, -1));
                    s76 s76Var = new s76(context2, F);
                    nrb.X(s76Var, pqb.z6, F);
                    nrb.G(s76Var, pqb.Xc, F);
                    s76Var.setTextSize(r2, 14.0f);
                    s76Var.setText(gl.O2(sc6.M0(i <= 0 ? 2131744768 : 2131744775, null), -1, 0, new zf1(context2, (byte) 20), null));
                    s76Var.setGravity(17);
                    j6.addView(s76Var, que.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
                    nx0 nx0Var2 = nx0Var;
                    nx0Var2.O = j6;
                    d51Var.setOnClickListener(new ix4(gzaVar, nx0Var2, d51Var, (byte) 23));
                    nx0Var2.setOnDismissListener(new gn8(ld9Var, (byte) 9));
                    nx0Var2.J();
                    nx0Var2.show();
                }
                de0 de0Var3 = new de0(context2);
                de0Var3.setRoundRadius(gl.M(80.0f));
                rb0 rb0Var2 = new rb0((kqb) null);
                rb0Var2.q(X13);
                de0Var3.g(X13, rb0Var2);
                viewGroup5.addView(de0Var3, que.e(80, 80, 17));
                viewGroup2 = viewGroup5;
            } else {
                j1b j1bVar2 = new j1b(context2, context2);
                j1bVar2.setRoundRadius(gl.M(24.0f));
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) y57Var.k.media;
                if (tL_messageMediaPaidMedia2.extended_media.isEmpty()) {
                    nx0Var = h;
                    ld9Var = ld9Var2;
                    gzaVar = gzaVar2;
                    y57Var2 = y57Var;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = frameLayout;
                } else {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia2.extended_media.get(0);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        io5Var = io5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia2).thumb, y57Var.k);
                        j1bVar = j1bVar2;
                        ld9Var = ld9Var2;
                    } else {
                        if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia2).media;
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                j1bVar = j1bVar2;
                                ld9Var = ld9Var2;
                                io5Var = io5.i(tc4.x(messageMedia.photo.sizes, gl.M(80.0f), true, null, false), messageMedia.photo);
                            } else {
                                j1bVar = j1bVar2;
                                ld9Var = ld9Var2;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    io5Var = io5.c(tc4.x(messageMedia.document.thumbs, gl.M(80.0f), true, null, false), messageMedia.document);
                                }
                            }
                        } else {
                            j1bVar = j1bVar2;
                            ld9Var = ld9Var2;
                        }
                        viewGroup4 = frameLayout;
                        io5Var = null;
                        nx0Var = h;
                        gzaVar = gzaVar2;
                        i = i9;
                        i5 = 17;
                        i6 = 80;
                        f = 20.0f;
                        viewGroup3 = viewGroup4;
                        j1bVar2 = j1bVar;
                        j1bVar2.k(io5Var, "80_80_b2", null, null, null, y57Var);
                        y57Var2 = y57Var;
                    }
                    viewGroup4 = frameLayout;
                    nx0Var = h;
                    gzaVar = gzaVar2;
                    i = i9;
                    i5 = 17;
                    i6 = 80;
                    f = 20.0f;
                    viewGroup3 = viewGroup4;
                    j1bVar2 = j1bVar;
                    j1bVar2.k(io5Var, "80_80_b2", null, null, null, y57Var);
                    y57Var2 = y57Var;
                }
                viewGroup3.addView(j1bVar2, que.e(i6, i6, i5));
                viewGroup2 = viewGroup3;
            }
            r2 = 1;
            viewGroup = viewGroup2;
            q1b q1bVar2 = new q1b(i10, F, context2);
            g1f.a(q1bVar2);
            q1bVar2.setOnClickListener(new x0b(q1bVar2, r2));
            viewGroup.addView(q1bVar2, que.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j6.addView(viewGroup, que.r(-1, ep7.B1, 7));
            TextView textView22 = new TextView(context2);
            textView22.setTextSize(r2, f);
            textView22.setTypeface(gl.o());
            int i122 = pqb.j5;
            nrb.X(textView22, i122, F);
            if (i <= 0) {
            }
            ep7.i(textView22);
            textView22.setGravity(17);
            j6.addView(textView22, que.t(-2, -2, 1, 0, webDocument == null ? -8 : 8, 0, 0));
            if (webDocument != null) {
            }
            TextView textView42 = new TextView(context2);
            textView42.setTextSize(r2, 14.0f);
            nrb.X(textView42, i122, F);
            if (y57Var2 == null) {
            }
            if (i <= 0) {
            }
            textView42.setMaxWidth(jh5.a(textView42.getText(), textView42.getPaint()));
            textView42.setGravity(17);
            j6.addView(textView42, que.t(-2, -2, 1, 0, 6, 0, 18));
            d51 d51Var2 = new d51(F, context2, r2);
            if (i <= 0) {
            }
            j6.addView(d51Var2, que.c(48.0f, -1));
            s76 s76Var2 = new s76(context2, F);
            nrb.X(s76Var2, pqb.z6, F);
            nrb.G(s76Var2, pqb.Xc, F);
            s76Var2.setTextSize(r2, 14.0f);
            s76Var2.setText(gl.O2(sc6.M0(i <= 0 ? 2131744768 : 2131744775, null), -1, 0, new zf1(context2, (byte) 20), null));
            s76Var2.setGravity(17);
            j6.addView(s76Var2, que.k(0.0f, 12.0f, 0.0f, 2.0f, -1, -2));
            nx0 nx0Var22 = nx0Var;
            nx0Var22.O = j6;
            d51Var2.setOnClickListener(new ix4(gzaVar, nx0Var22, d51Var2, (byte) 23));
            nx0Var22.setOnDismissListener(new gn8(ld9Var, (byte) 9));
            nx0Var22.J();
            nx0Var22.show();
        }
    }

    public final void Y(final y57 y57Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final gfc gfcVar) {
        long j;
        String str;
        TLRPC.User X1;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final kqb F = F();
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
            if (y57Var != null) {
                TLRPC.Message message = y57Var.k;
                j = (message == null || (messageFwdHeader = message.fwd_from) == null || (peer = messageFwdHeader.from_id) == null) ? y57.B0(message) : fg3.n(peer);
                if (j < 0 && y57Var.Z0() > 0 && (X1 = ce7.s1(this.a).X1(Long.valueOf(y57Var.Z0()))) != null && X1.bot) {
                    j = X1.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = this.a;
            if (j3 >= 0) {
                str = cec.r(ce7.s1(i2).X1(Long.valueOf(j3)));
            } else {
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j3));
                str = M0 == null ? "" : M0.title;
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i3 = tL_payments_paymentFormStars.invoice.subscription_period;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tL_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: jya
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final wza wzaVar = wza.this;
                    final gfc gfcVar2 = gfcVar;
                    final y57 y57Var2 = y57Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i4 = i3;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final kqb kqbVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    gl.d3(new Runnable() { // from class: mya
                        /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
                        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            y57 y57Var3;
                            boolean z;
                            LaunchActivity launchActivity;
                            a36 a36Var;
                            TLRPC.Message message2;
                            wza wzaVar2 = wza.this;
                            TLObject tLObject2 = tLObject;
                            gfc gfcVar3 = gfcVar2;
                            y57 y57Var4 = y57Var2;
                            Context context3 = context2;
                            long j6 = j4;
                            String str6 = str4;
                            int i5 = i4;
                            String str7 = str5;
                            TLRPC.InputInvoice inputInvoice3 = inputInvoice2;
                            long j7 = j5;
                            TLRPC.TL_error tL_error2 = tL_error;
                            kqb kqbVar2 = kqbVar;
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars3 = tL_payments_paymentFormStars2;
                            e Q = LaunchActivity.Q();
                            e31 Y = (Q == null || Q.visibleDialog != null) ? e31.Y() : e31.b0(Q);
                            byte b = 0;
                            if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                                if (tL_error2 == null) {
                                    y57Var3 = y57Var4;
                                } else {
                                    if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                        if (!ce7.s1(wzaVar2.a).i5()) {
                                            gfcVar3.a(Boolean.FALSE);
                                            wza.d0(context3, kqbVar2);
                                            return;
                                        } else {
                                            boolean[] zArr = {false};
                                            r1b r1bVar = new r1b(context3, kqbVar2, j6, 0, str6, new r8a(wzaVar2, zArr, y57Var4, inputInvoice3, tL_payments_paymentFormStars3, gfcVar3, (byte) 5), j7);
                                            r1bVar.setOnDismissListener(new ux0(gfcVar3, zArr));
                                            r1bVar.show();
                                            return;
                                        }
                                    }
                                    y57Var3 = y57Var4;
                                    if ("FORM_EXPIRED".equals(tL_error2.text)) {
                                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                        JSONObject u = xw0.u(kqbVar2, false);
                                        if (u != null) {
                                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                            tL_dataJSON.data = u.toString();
                                            tL_payments_getPaymentForm.flags |= 1;
                                        }
                                        tL_payments_getPaymentForm.invoice = inputInvoice3;
                                        ConnectionsManager.getInstance(wzaVar2.a).sendRequest(tL_payments_getPaymentForm, new in0((Object) wzaVar2, (Object) y57Var3, (Object) inputInvoice3, (Object) gfcVar3, (Object) Y, (byte) 18));
                                        return;
                                    }
                                }
                                gfcVar3.a(Boolean.FALSE);
                                Y.Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                if (y57Var3 != null) {
                                    TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                                    tL_messages_getExtendedMedia.peer = ce7.s1(wzaVar2.a).j1(j7);
                                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(y57Var3.e1()));
                                    ConnectionsManager.getInstance(wzaVar2.a).sendRequest(tL_messages_getExtendedMedia, null);
                                    return;
                                }
                                return;
                            }
                            gfcVar3.a(Boolean.TRUE);
                            Utilities.d.c(new tya(wzaVar2, (TLRPC.TL_payments_paymentResult) tLObject2, b));
                            if (y57Var4 != null && (message2 = y57Var4.k) != null && (message2.media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                Drawable e = b00.e(context3, R.drawable.star_small_inner);
                                String M02 = sc6.M0(2131744737, null);
                                SpannableStringBuilder T2 = gl.T2(sc6.G((int) j6, "StarsMediaPurchaseCompletedInfo", str6));
                                Y.getClass();
                                t21 t21Var = new t21(Y.X(), Y.c);
                                t21Var.a.setImageDrawable(e);
                                t21Var.b.setText(M02);
                                t21Var.c.setText(T2);
                                Y.b(t21Var, 2750).j();
                            } else {
                                if (i5 <= 0) {
                                    z = true;
                                    Y.I(R.raw.stars_send, sc6.M0(2131744701, null), gl.T2(sc6.G((int) j6, "StarsPurchaseCompletedInfo", str7, str6))).j();
                                    launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null && (a36Var = launchActivity.w0) != null) {
                                        a36Var.c(z);
                                    }
                                    if ((inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) || !(((TLRPC.TL_inputInvoiceStars) inputInvoice3).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                                        wzaVar2.Q(true);
                                    }
                                    if (y57Var4 == null) {
                                        TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia2 = new TLRPC.TL_messages_getExtendedMedia();
                                        tL_messages_getExtendedMedia2.peer = ce7.s1(wzaVar2.a).j1(j7);
                                        tL_messages_getExtendedMedia2.id.add(Integer.valueOf(y57Var4.e1()));
                                        ConnectionsManager.getInstance(wzaVar2.a).sendRequest(tL_messages_getExtendedMedia2, null);
                                        return;
                                    }
                                    return;
                                }
                                Y.I(R.raw.stars_send, sc6.M0(2131744803, null), gl.T2(sc6.G((int) j6, "StarsBotSubscriptionCompletedInfo", str7, str6))).j();
                            }
                            z = true;
                            launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                a36Var.c(z);
                            }
                            if (inputInvoice3 instanceof TLRPC.TL_inputInvoiceStars) {
                            }
                            wzaVar2.Q(true);
                            if (y57Var4 == null) {
                            }
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, zec zecVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = a.b;
        kqb F = F();
        if (context != null) {
            long j = chatInvite.subscription_pricing.amount;
            String str2 = chatInvite.title;
            TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
            tL_inputInvoiceChatInviteSubscription.hash = str;
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
            tL_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new wa7(this, zecVar, j, str2, context, F, chatInvite, str));
        }
    }

    public final boolean a(TLObject tLObject, ArrayList arrayList, Runnable runnable) {
        if (arrayList == null || arrayList.isEmpty() || l(tLObject) <= 0) {
            return true;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int e1 = ((y57) obj).e1();
            hashSet.add(Integer.valueOf(e1));
            if (this.Q.remove(Integer.valueOf(e1))) {
                this.R.put(Integer.valueOf(e1), new dva((Object) this, (Object) hashSet, runnable, (byte) 6));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        h1c h1cVar = ce7.s1(i).h4;
        TLRPC.TL_forumTopic f = h1cVar.f(j, j2);
        if (f != null) {
            f.nopaid_messages_exception = z;
            ej6 ej6Var = h1cVar.a;
            if (((ArrayList) ej6Var.f(j)) != null) {
                h1cVar.getMessagesStorage().D1(h1cVar.getConnectionsManager().getCurrentTime(), -j, (List) ej6Var.f(j), true);
            }
            ep7.f(i).k(ep7.Q3, Long.valueOf(j2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c6, code lost:
    
        if (r10.a == r5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0072, code lost:
    
        if (r0.intValue() >= 3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0078, code lost:
    
        if (r1 >= 100) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(y57 y57Var) {
        boolean z;
        c74 c74Var;
        e S2;
        rza rzaVar;
        TLRPC.Message message = y57Var.k;
        if (message != null) {
            long j = message.paid_message_stars;
            if (j <= 0 || y57.c3(message)) {
                return;
            }
            rza rzaVar2 = this.N;
            if (rzaVar2 == null || rzaVar2.g <= 0 || !rzaVar2.m || rzaVar2.n || rzaVar2.o) {
                if (!ij.a0(this.a, y57.B0(y57Var.k))) {
                    Long l = (Long) this.O.get(Long.valueOf(y57.B0(y57Var.k)));
                    if (l == null || System.currentTimeMillis() - l.longValue() <= 5000) {
                        Integer num = (Integer) this.P.get(Long.valueOf(y57.B0(y57Var.k)));
                        if (num != null) {
                        }
                    }
                }
                z = false;
                int e1 = y57Var.e1();
                if (z) {
                    this.Q.add(Integer.valueOf(e1));
                }
                long B0 = y57.B0(y57Var.k);
                ra raVar = new ra((byte) 7, this, z);
                c74Var = new c74((Object) this, z, e1, (byte) 5);
                S2 = LaunchActivity.S();
                rzaVar = this.N;
                if (rzaVar != null && (rzaVar.o || rzaVar.n)) {
                    this.N = null;
                    rzaVar = null;
                }
                if (rzaVar != null) {
                    if (S2 != null && !S2.isRemovingFromStack()) {
                        rza rzaVar3 = this.N;
                        if (rzaVar3.b == B0) {
                        }
                    }
                    this.N.a();
                    this.N = null;
                }
                if (S2 != null || S2.isRemovingFromStack()) {
                    c74Var.run();
                }
                rza rzaVar4 = this.N;
                if (rzaVar4 == null) {
                    rzaVar4 = new rza(S2, B0);
                    this.N = rzaVar4;
                }
                u21 u21Var = rzaVar4.e;
                q21 q21Var = rzaVar4.d;
                qza qzaVar = rzaVar4.p;
                if (rzaVar4.n || rzaVar4.o) {
                    c74Var.run();
                    return;
                }
                rzaVar4.g++;
                rzaVar4.k.add(y57Var);
                rzaVar4.h += j;
                rzaVar4.i = raVar;
                rzaVar4.j.add(c74Var);
                if (rzaVar4.m && !z) {
                    rzaVar4.m = false;
                    gl.r(qzaVar);
                    w21 w21Var = rzaVar4.c;
                    w21Var.j = 5000;
                    w21Var.i(true);
                    if (System.currentTimeMillis() - rzaVar4.l > 500) {
                        u21Var.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                    } else {
                        u21Var.setAlpha(0.0f);
                        u21Var.setVisibility(8);
                    }
                }
                vza vzaVar = rzaVar4.f;
                if (vzaVar != null && rzaVar4.m) {
                    vzaVar.b = 3000L;
                    gl.r(qzaVar);
                    gl.e3(qzaVar, 3000L);
                }
                hn hnVar = q21Var.b;
                int i = rzaVar4.g;
                hnVar.setText(i == 1 ? sc6.M0(2131747422, null) : sc6.G(i, "PaidMessageSentTitle", new Object[0]));
                q21Var.c.setText(gl.T2(sc6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) rzaVar4.h))));
                q21Var.a.d();
                return;
            }
            z = true;
            int e12 = y57Var.e1();
            if (z) {
            }
            long B02 = y57.B0(y57Var.k);
            ra raVar2 = new ra((byte) 7, this, z);
            c74Var = new c74((Object) this, z, e12, (byte) 5);
            S2 = LaunchActivity.S();
            rzaVar = this.N;
            if (rzaVar != null) {
                this.N = null;
                rzaVar = null;
            }
            if (rzaVar != null) {
            }
            if (S2 != null) {
            }
            c74Var.run();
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
            ((nza) longSparseArray.valueAt(i2)).o(tL_starGiftUnique);
            i2++;
        }
        while (true) {
            LongSparseArray longSparseArray2 = this.K;
            if (i >= longSparseArray2.size()) {
                return;
            }
            mza mzaVar = (mza) longSparseArray2.valueAt(i);
            nza nzaVar = mzaVar.g;
            if (nzaVar != null) {
                nzaVar.o(tL_starGiftUnique);
            }
            Iterator it = mzaVar.h.values().iterator();
            while (it.hasNext()) {
                ((nza) it.next()).o(tL_starGiftUnique);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uza c0(final y57 y57Var, final cv1 cv1Var, final long j, boolean z, boolean z2, final Long l) {
        String str;
        boolean z3;
        String str2;
        pza b = pza.b(y57Var);
        int i = this.a;
        wza v = v(i, false);
        Context q = q(cv1Var);
        if (q == null) {
            return null;
        }
        str = "";
        if (z2 && v.e && v.n(null, false, false).amount <= 0) {
            long a = cv1Var.a();
            if (a >= 0) {
                str = cec.l(cv1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-a));
                if (M0 != null) {
                    str = M0.title;
                }
            }
            final byte b2 = 0;
            new r1b(q, cv1Var.getResourceProvider(), j, 5, str, new Runnable(this) { // from class: eza
                public final /* synthetic */ wza b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            this.b.c0(y57Var, cv1Var, j, true, true, l);
                            break;
                        default:
                            this.b.c0(y57Var, cv1Var, j, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        uza uzaVar = this.B;
        if (uzaVar == null || !uzaVar.a.equals(b)) {
            uza uzaVar2 = this.B;
            if (uzaVar2 != null) {
                uzaVar2.b();
            }
            ConnectionsManager.getInstance(i).getCurrentTime();
            uza uzaVar3 = new uza(this, b, y57Var, cv1Var, z);
            this.B = uzaVar3;
            uzaVar3.n = l;
        }
        if (this.B.h + j > ce7.s1(i).l4.G2.f()) {
            this.B.b();
            ConnectionsManager.getInstance(i).getCurrentTime();
            this.B = new uza(this, b, y57Var, cv1Var, z);
        }
        final long j2 = this.B.h + j;
        if (z2 && v.e && v.n(null, false, false).amount < j2) {
            this.B.a();
            long a2 = cv1Var.a();
            if (a2 >= 0) {
                str2 = cec.l(cv1Var.getMessagesController().X1(Long.valueOf(a2)));
            } else {
                TLRPC.Chat M02 = cv1Var.getMessagesController().M0(Long.valueOf(-a2));
                str2 = M02 != null ? M02.title : "";
            }
            final byte b3 = 1;
            new r1b(q, cv1Var.getResourceProvider(), j2, 5, str2, new Runnable(this) { // from class: eza
                public final /* synthetic */ wza b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b3) {
                        case 0:
                            this.b.c0(y57Var, cv1Var, j2, true, true, l);
                            break;
                        default:
                            this.b.c0(y57Var, cv1Var, j2, true, true, l);
                            break;
                    }
                }
            }, 0L).show();
            return null;
        }
        uza uzaVar4 = this.B;
        if (y57Var != null) {
            TLRPC.Message message = y57Var.k;
            if (message.reactions == null) {
                message.reactions = new TLRPC.TL_messageReactions();
                TLRPC.Message message2 = y57Var.k;
                message2.reactions.reactions_as_tags = y57.B0(message2) == pdc.h(y57Var.K1).e();
                y57Var.k.reactions.can_see_list = y57Var.o3() || y57Var.p3();
            }
            for (int i2 = 0; i2 < y57Var.k.reactions.results.size(); i2++) {
                if (!(y57Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid)) {
                }
            }
            z3 = true;
            sza szaVar = uzaVar4.p;
            wza wzaVar = uzaVar4.q;
            int i3 = wzaVar.a;
            q21 q21Var = uzaVar4.e;
            y57 y57Var2 = uzaVar4.b;
            if (!uzaVar4.i || uzaVar4.j) {
                boolean z4 = g11.a;
            } else {
                uzaVar4.h += j;
                System.currentTimeMillis();
                q21Var.c.a();
                q21Var.c.c(gl.T2(sc6.G((int) uzaVar4.h, "StarsSentText", new Object[0])), true, true);
                if (uzaVar4.m) {
                    uzaVar4.f.b = 5000L;
                    gl.r(szaVar);
                    gl.e3(szaVar, 5000L);
                }
                int i4 = ep7.o1;
                if (z3) {
                    uzaVar4.l = true;
                    y57Var2.f((int) j, uzaVar4.c(), true);
                    wzaVar.g += j;
                    ep7.f(i3).k(i4, Long.valueOf(y57.B0(y57Var2.k)), Integer.valueOf(y57Var2.e1()), y57Var2.k.reactions);
                    ep7.f(i3).k(ep7.A3, new Object[0]);
                } else {
                    uzaVar4.l = false;
                    TLRPC.Message message3 = y57Var2.k;
                    if (message3.reactions == null) {
                        message3.reactions = new TLRPC.TL_messageReactions();
                        TLRPC.Message message4 = y57Var2.k;
                        message4.reactions.reactions_as_tags = y57.B0(message4) == pdc.h(y57Var2.K1).e();
                        y57Var2.k.reactions.can_see_list = y57Var2.o3() || y57Var2.p3();
                    }
                    TLRPC.ReactionCount reactionCount = null;
                    for (int i5 = 0; i5 < y57Var2.k.reactions.results.size(); i5++) {
                        if (y57Var2.k.reactions.results.get(i5).reaction instanceof TLRPC.TL_reactionPaid) {
                            reactionCount = y57Var2.k.reactions.results.get(i5);
                        }
                    }
                    if (reactionCount == null) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = new TLRPC.TL_reactionPaid();
                        tL_reactionCount.count = 1;
                        tL_reactionCount.chosen = true;
                        y57Var2.k.reactions.results.add(0, tL_reactionCount);
                        uzaVar4.k--;
                    }
                    ep7.f(i3).k(i4, Long.valueOf(y57.B0(y57Var2.k)), Integer.valueOf(y57Var2.e1()), y57Var2.k.reactions);
                    uzaVar4.k += j;
                }
                q21Var.b.setText(uzaVar4.d());
            }
            uza uzaVar5 = this.B;
            uzaVar5.n = l;
            return uzaVar5;
        }
        if (!z) {
            z3 = false;
            sza szaVar2 = uzaVar4.p;
            wza wzaVar2 = uzaVar4.q;
            int i32 = wzaVar2.a;
            q21 q21Var2 = uzaVar4.e;
            y57 y57Var22 = uzaVar4.b;
            if (uzaVar4.i) {
            }
            boolean z42 = g11.a;
            uza uzaVar52 = this.B;
            uzaVar52.n = l;
            return uzaVar52;
        }
        z3 = true;
        sza szaVar22 = uzaVar4.p;
        wza wzaVar22 = uzaVar4.q;
        int i322 = wzaVar22.a;
        q21 q21Var22 = uzaVar4.e;
        y57 y57Var222 = uzaVar4.b;
        if (uzaVar4.i) {
        }
        boolean z422 = g11.a;
        uza uzaVar522 = this.B;
        uzaVar522.n = l;
        return uzaVar522;
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, zec zecVar, TLRPC.InputPeer inputPeer) {
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!ce7.s1(i).i5()) {
            e Q = LaunchActivity.Q();
            if (Q == null || Q.getContext() == null) {
                d0(activity, null);
                return;
            } else {
                d0(Q.getContext(), Q.getResourceProvider());
                return;
            }
        }
        boolean z = ce7.s1(this.a).l4.t0.f && inputPeer != null;
        if ((!g11.b() && di0.h().j()) || z) {
            if (!di0.h().j()) {
                zecVar.a(Boolean.FALSE, "INVOICE DISABLED");
                return;
            }
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            ff3 ff3Var = new ff3();
            ff3Var.b = "inapp";
            ff3Var.a = tL_starsTopupOption.store_product;
            s29 a = ff3Var.a();
            yc4.b("StarsController.buy starts queryProductDetails");
            di0.h().o(Arrays.asList(a), new ot((Object) zecVar, (Object) tL_inputStorePaymentStarsTopup, (Object) tL_starsTopupOption, (Object) activity, (byte) 25));
            return;
        }
        TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
        tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
        tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
        tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
        tL_inputStorePaymentStarsTopup2.spend_purpose_peer = inputPeer;
        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup2;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = xw0.u(F(), false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getPaymentForm, new qp8(this, zecVar, tL_inputInvoiceStars, (byte) 18));
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final zec zecVar) {
        int i;
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final kqb F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new lb7((Object) this, (Object) zecVar, j, (Object) tLObject, (Object) tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (!(tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) {
                return;
            } else {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            }
            final String k = fg3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = ce7.s1(this.a).o1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = xw0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: kya
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final wza wzaVar = wza.this;
                    final zec zecVar2 = zecVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final kqb kqbVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    gl.d3(new Runnable() { // from class: oya
                        @Override // java.lang.Runnable
                        public final void run() {
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final zec zecVar3 = zecVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                wza.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                                zecVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) tLObject4;
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoicePremiumGiftStars2;
                            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                                i2++;
                                j3 += tL_labeledPrice.amount;
                            }
                            final wza wzaVar2 = wza.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wzaVar2.a);
                            final Context context4 = context3;
                            final kqb kqbVar2 = kqbVar;
                            final String str2 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: vya
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final wza wzaVar3 = wza.this;
                                    final zec zecVar4 = zecVar3;
                                    final Context context5 = context4;
                                    final kqb kqbVar3 = kqbVar2;
                                    final long j5 = j3;
                                    final String str3 = str2;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    gl.d3(new Runnable() { // from class: aza
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            a36 a36Var;
                                            int i3;
                                            wza wzaVar4 = wza.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            zec zecVar5 = zecVar4;
                                            Context context6 = context5;
                                            kqb kqbVar4 = kqbVar3;
                                            long j7 = j5;
                                            String str4 = str3;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e Q = LaunchActivity.Q();
                                            e31 Y = (Q == null || Q.visibleDialog != null) ? e31.Y() : e31.b0(Q);
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 == null) {
                                                    i3 = 1;
                                                } else {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!ce7.s1(wzaVar4.a).i5()) {
                                                            zecVar5.a(Boolean.FALSE, null);
                                                            wza.d0(context6, kqbVar4);
                                                            return;
                                                        } else {
                                                            boolean[] zArr = {false};
                                                            r1b r1bVar = new r1b(context6, kqbVar4, j7, 6, str4, new pm1((Object) wzaVar4, (Object) zArr, j8, (Object) tLObject9, (Object) tL_textWithEntities5, (Object) zecVar5, (byte) 5), 0L);
                                                            r1bVar.setOnDismissListener(new uya((byte) 1, zecVar5, zArr));
                                                            r1bVar.show();
                                                            return;
                                                        }
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        zecVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                zecVar5.a(Boolean.FALSE, null);
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS";
                                                Y.Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.c(new tya(wzaVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            wzaVar4.Q(true);
                                            zecVar5.a(Boolean.TRUE, null);
                                            nj0 b = pj0.a(wzaVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                ce7.s1(wzaVar4.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            ce7.s1(wzaVar4.a).Y3.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.H1;
                                            if (launchActivity == null || (a36Var = launchActivity.w0) == null) {
                                                return;
                                            }
                                            a36Var.c(true);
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
        y57 y57Var = (y57) list.get(0);
        long B0 = y57.B0(y57Var.k);
        int i = this.a;
        if (B0 >= 0) {
            ce7.s1(i).f3(ce7.s1(i).X1(Long.valueOf(B0)), 0, true, null);
        } else {
            ce7.s1(i).e3(0, -B0, true);
        }
        e31.b0(LaunchActivity.S()).Q(R.raw.error, 36, b2b.S0(TextUtils.concat(sc6.G((int) y57Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", sc6.G((int) y57Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final zec zecVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final kqb F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new ss0(this, zecVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = fg3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = ce7.s1(this.a).j1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = xw0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
        tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
        tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftResale;
        ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            j2 += arrayList.get(i).amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: sya
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final wza wzaVar = wza.this;
                final zec zecVar2 = zecVar;
                final Context context3 = context2;
                final kqb kqbVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                gl.d3(new Runnable() { // from class: xya
                    @Override // java.lang.Runnable
                    public final void run() {
                        a36 a36Var;
                        final wza wzaVar2 = wza.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final zec zecVar3 = zecVar2;
                        Context context4 = context3;
                        kqb kqbVar2 = kqbVar;
                        long j6 = j4;
                        String str2 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e Q = LaunchActivity.Q();
                        e31 Y = (Q == null || Q.visibleDialog != null) ? e31.Y() : e31.b0(Q);
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!ce7.s1(wzaVar2.a).i5()) {
                                        zecVar3.a(Boolean.FALSE, null);
                                        wza.d0(context4, kqbVar2);
                                        return;
                                    } else {
                                        final boolean[] zArr = {false};
                                        r1b r1bVar = new r1b(context4, kqbVar2, j6, 6, str2, new Runnable() { // from class: cza
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                zArr[0] = true;
                                                wza.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, zecVar3);
                                            }
                                        }, 0L);
                                        r1bVar.setOnDismissListener(new uya((byte) 2, zecVar3, zArr));
                                        r1bVar.show();
                                        return;
                                    }
                                }
                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    zecVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            zecVar3.a(Boolean.FALSE, null);
                            Y.Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                            return;
                        }
                        Utilities.d.c(new tya(wzaVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        wzaVar2.D = false;
                        wzaVar2.E = true;
                        wzaVar2.G = 0L;
                        wzaVar2.U();
                        wzaVar2.M(j7);
                        wzaVar2.Q(true);
                        zecVar3.a(Boolean.TRUE, null);
                        nj0 b = pj0.a(wzaVar2.a).b();
                        if (b != null && b.a(j7)) {
                            ce7.s1(wzaVar2.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        ce7.s1(wzaVar2.a).Y3.edit().putBoolean("show_gift_for_" + j7, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity == null || (a36Var = launchActivity.w0) == null) {
                            return;
                        }
                        a36Var.c(true);
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (this.e) {
            g0(launchActivity, j, str);
        } else {
            o(new h39((Object) this, (Object) launchActivity, j, (Object) str, (byte) 8));
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final a7a a7aVar) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final kqb F = F();
        if (starGift == null || context2 == null) {
            return;
        }
        if (!this.e) {
            o(new Runnable() { // from class: dya
                @Override // java.lang.Runnable
                public final void run() {
                    wza wzaVar = wza.this;
                    boolean z3 = wzaVar.e;
                    a7a a7aVar2 = a7aVar;
                    if (z3) {
                        wzaVar.g(starGift, z, z2, j, tL_textWithEntities, a7aVar2);
                    } else {
                        wza.c("NO_BALANCE");
                        a7aVar2.a(Boolean.FALSE, null);
                    }
                }
            });
            return;
        }
        final String k = fg3.k(this.a, j);
        final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
        tL_inputInvoiceStarGift.hide_name = z;
        tL_inputInvoiceStarGift.peer = ce7.s1(this.a).j1(j);
        tL_inputInvoiceStarGift.gift_id = starGift.id;
        tL_inputInvoiceStarGift.include_upgrade = z2;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputInvoiceStarGift.flags |= 2;
            tL_inputInvoiceStarGift.message = tL_textWithEntities;
        }
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        JSONObject u = xw0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGift;
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new RequestDelegate() { // from class: eya
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final wza wzaVar = wza.this;
                final a7a a7aVar2 = a7aVar;
                final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                final Context context3 = context2;
                final kqb kqbVar = F;
                final String str = k;
                final TL_stars.StarGift starGift2 = starGift;
                final boolean z3 = z;
                final boolean z4 = z2;
                final long j2 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                gl.d3(new Runnable() { // from class: rya
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                        final a7a a7aVar3 = a7aVar2;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            wza.c(tL_error2 == null ? "NO_PAYMENT_FORM" : tL_error2.text);
                            a7aVar3.a(Boolean.FALSE, null);
                            return;
                        }
                        TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) tLObject2;
                        TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                        tL_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
                        tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGift2;
                        ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
                        int size = arrayList.size();
                        int i = 0;
                        final long j3 = 0;
                        while (i < size) {
                            TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                            i++;
                            j3 += tL_labeledPrice.amount;
                        }
                        final wza wzaVar2 = wza.this;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wzaVar2.a);
                        final Context context4 = context3;
                        final kqb kqbVar2 = kqbVar;
                        final String str2 = str;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final boolean z6 = z3;
                        final boolean z7 = z4;
                        final long j4 = j2;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        connectionsManager.sendRequest(tL_payments_sendStarsForm, new RequestDelegate() { // from class: wya
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                final wza wzaVar3 = wza.this;
                                final a7a a7aVar4 = a7aVar3;
                                final Context context5 = context4;
                                final kqb kqbVar3 = kqbVar2;
                                final long j5 = j3;
                                final String str3 = str2;
                                final TL_stars.StarGift starGift4 = starGift3;
                                final boolean z8 = z6;
                                final boolean z9 = z7;
                                final long j6 = j4;
                                final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                gl.d3(new Runnable() { // from class: iya
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v6 */
                                    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
                                    /* JADX WARN: Type inference failed for: r10v8 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str4;
                                        SpannableStringBuilder spannableStringBuilder;
                                        a36 a36Var;
                                        ?? r10;
                                        wza wzaVar4 = wza.this;
                                        TLObject tLObject4 = tLObject3;
                                        TLRPC.TL_error tL_error4 = tL_error3;
                                        a7a a7aVar5 = a7aVar4;
                                        Context context6 = context5;
                                        kqb kqbVar4 = kqbVar3;
                                        long j7 = j5;
                                        String str5 = str3;
                                        TL_stars.StarGift starGift5 = starGift4;
                                        boolean z10 = z8;
                                        boolean z11 = z9;
                                        long j8 = j6;
                                        TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                        e Q = LaunchActivity.Q();
                                        e31 Y = (Q == null || Q.visibleDialog != null) ? e31.Y() : e31.b0(Q);
                                        if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                            if (tL_error4 != null) {
                                                if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                    if (!ce7.s1(wzaVar4.a).i5()) {
                                                        a7aVar5.a(Boolean.FALSE, null);
                                                        wza.d0(context6, kqbVar4);
                                                        return;
                                                    } else {
                                                        boolean[] zArr = {false};
                                                        r1b r1bVar = new r1b(context6, kqbVar4, j7, 6, str5, new yya(wzaVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, a7aVar5), 0L);
                                                        r1bVar.setOnDismissListener(new ff(a7aVar5, zArr, (byte) 16));
                                                        r1bVar.show();
                                                        return;
                                                    }
                                                }
                                                if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    a7aVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                    return;
                                                } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                    a7aVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                    return;
                                                }
                                            }
                                            a7aVar5.a(Boolean.FALSE, null);
                                            Y.Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, tL_error4 != null ? tL_error4.text : "FAILED_SEND_STARS")).j();
                                            return;
                                        }
                                        Utilities.d.c(new tya(wzaVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                        wzaVar4.D = false;
                                        wzaVar4.E = true;
                                        wzaVar4.G = 0L;
                                        wzaVar4.U();
                                        wzaVar4.M(j8);
                                        wzaVar4.Q(true);
                                        a7aVar5.a(Boolean.TRUE, null);
                                        nj0 b = pj0.a(wzaVar4.a).b();
                                        if (b != null && b.a(j8)) {
                                            ce7.s1(wzaVar4.a).Y3.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                        }
                                        if (starGift5 == null || !starGift5.limited_per_user) {
                                            str4 = str5;
                                            spannableStringBuilder = null;
                                        } else {
                                            int i2 = starGift5.per_user_remains - 1;
                                            starGift5.per_user_remains = i2;
                                            spannableStringBuilder = gl.T2(sc6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                            str4 = str5;
                                        }
                                        if (j8 < 0) {
                                            long j9 = -j8;
                                            TLRPC.ChatFull N0 = ce7.s1(wzaVar4.a).N0(j9);
                                            if (N0 != null) {
                                                N0.stargifts_count++;
                                                N0.flags2 |= 262144;
                                                ce7.s1(wzaVar4.a).b4(N0);
                                            }
                                            if (Q instanceof ProfileActivity) {
                                                ProfileActivity profileActivity = (ProfileActivity) Q;
                                                if (profileActivity.a() == j8) {
                                                    mt8 mt8Var = profileActivity.O;
                                                    if (mt8Var != null) {
                                                        mt8Var.N1(true);
                                                        profileActivity.O.f1(14);
                                                        r10 = 0;
                                                        profileActivity.j3(false);
                                                    } else {
                                                        r10 = 0;
                                                    }
                                                    e31 b0 = e31.b0(Q);
                                                    TLRPC.Document document = starGift5.sticker;
                                                    String M0 = sc6.M0(2131744758, null);
                                                    if (spannableStringBuilder == null) {
                                                        Object[] objArr = new Object[1];
                                                        objArr[r10] = str4;
                                                        spannableStringBuilder = gl.T2(sc6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                    }
                                                    b0.s(document, M0, spannableStringBuilder).k(r10);
                                                }
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putLong("chat_id", j9);
                                            bundle.putBoolean("open_gifts", true);
                                            ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                            profileActivity2.whenFullyVisible(new lb7((Object) profileActivity2, (Object) starGift5, (Object) spannableStringBuilder, j7, (Object) str4, (byte) 19));
                                            Q.presentFragment(profileActivity2);
                                        } else if ((Q instanceof cv1) && ((cv1) Q).a() == j8) {
                                            e31 b02 = e31.b0(Q);
                                            TLRPC.Document document2 = starGift5.sticker;
                                            String M02 = sc6.M0(2131744758, null);
                                            if (spannableStringBuilder == null) {
                                                spannableStringBuilder = gl.T2(sc6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                            }
                                            b02.s(document2, M02, spannableStringBuilder).k(true);
                                        } else {
                                            ep7 f = ep7.f(wzaVar4.a);
                                            int i3 = ep7.u;
                                            Long valueOf = Long.valueOf(j8);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(i3, valueOf, bool);
                                            ep7.f(wzaVar4.a).k(ep7.t, Long.valueOf(j8), bool);
                                            cv1 ga = cv1.ga(j8);
                                            ga.whenFullyVisible(new h39((Object) ga, (Object) starGift5, (Object) spannableStringBuilder, j7, (byte) 7));
                                            Q.presentFragment(ga);
                                        }
                                        ce7.s1(wzaVar4.a).Y3.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        if (launchActivity == null || (a36Var = launchActivity.w0) == null) {
                                            return;
                                        }
                                        a36Var.c(true);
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
            new r1b(launchActivity, null, j, 4, str, new jc((byte) 10), 0L).show();
            return;
        }
        e S2 = LaunchActivity.S();
        if (S2 == null) {
            return;
        }
        w21 K = e31.b0(S2).K(R.raw.stars_topup, sc6.M0(2131744613, null), sc6.M0(2131744612, null), new bva((byte) 2));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TL_account.toggleNoPaidMessagesException togglenopaidmessagesexception = new TL_account.toggleNoPaidMessagesException();
        int i = this.a;
        togglenopaidmessagesexception.user_id = ce7.s1(i).o1(j);
        if (j2 != 0) {
            togglenopaidmessagesexception.parent_peer = ce7.s1(i).j1(j2);
        }
        togglenopaidmessagesexception.refund_charged = z;
        togglenopaidmessagesexception.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(togglenopaidmessagesexception, new RequestDelegate() { // from class: bza
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                gl.d3(new df7(wza.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, zec zecVar) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        Context context2 = context;
        kqb F = F();
        long j = chatInvite.subscription_pricing.amount;
        if (context2 != null) {
            int i = pdc.t0;
            byte b = 0;
            boolean[] zArr = {false};
            jza jzaVar = new jza(this, j, i, zArr, zecVar, context2, F, chatInvite, str);
            x9a x9aVar = new x9a(this, zArr, zecVar);
            nx0 h = ck9.h(1, F, context2, false);
            LinearLayout j2 = ck9.j(context2, 1);
            j2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(context2);
            frameLayout.addView(new i1b(context2, 40, 0), que.c(-1.0f, -1));
            de0 de0Var = new de0(context2);
            de0Var.setRoundRadius(gl.M(80.0f));
            rb0 rb0Var = new rb0((kqb) null);
            rb0Var.r(chatInvite.color);
            String str2 = chatInvite.title;
            rb0Var.A = true;
            rb0Var.n = (byte) 0;
            rb0Var.m = false;
            rb0.a(str2, null, null, rb0Var.q);
            TLRPC.Photo photo = chatInvite.photo;
            if (photo != null) {
                de0Var.n(io5.i(tc4.x(photo.sizes, gl.M(80.0f), false, null, false), chatInvite.photo), "80_80", rb0Var, chatInvite);
            } else {
                de0Var.setImageDrawable(rb0Var);
            }
            frameLayout.addView(de0Var, que.e(80, 80, 17));
            Drawable drawable = context2.getResources().getDrawable(R.drawable.star_small_outline);
            int i2 = pqb.h5;
            nrb.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
            Drawable drawable2 = context2.getResources().getDrawable(R.drawable.star_small_inner);
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView, que.e(26, 26, 17));
            imageView.setTranslationX(gl.M(26.0f));
            imageView.setTranslationY(gl.M(26.0f));
            imageView.setScaleX(1.2f);
            imageView.setScaleY(1.2f);
            ImageView imageView2 = new ImageView(context2);
            imageView2.setImageDrawable(drawable2);
            frameLayout.addView(imageView2, que.e(26, 26, 17));
            imageView2.setTranslationX(gl.M(26.0f));
            imageView2.setTranslationY(gl.M(26.0f));
            q1b q1bVar = new q1b(i, F, context2);
            g1f.a(q1bVar);
            q1bVar.setOnClickListener(new x0b(q1bVar, b));
            frameLayout.addView(q1bVar, que.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
            j2.addView(frameLayout, que.r(-1, ep7.B1, 7));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 20.0f);
            textView.setTypeface(gl.o());
            int i3 = pqb.j5;
            km8.x(textView, i3, F, null, 2131744661);
            textView.setGravity(17);
            TextView m = km8.m(j2, textView, que.t(-2, -2, 1, 0, 8, 0, 0), context2);
            m.setTextSize(1, 14.0f);
            nrb.X(m, i3, F);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
            int i4 = tL_starsSubscriptionPricing.period;
            if (i4 == 2592000) {
                m.setText(gl.T2(sc6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
            } else {
                m.setText(gl.T2(sc6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, i4 == 300 ? "5 minutes" : "a minute")));
            }
            m.setMaxWidth(jh5.a(m.getText(), m.getPaint()));
            m.setGravity(17);
            j2.addView(m, que.t(-2, -2, 1, 0, 6, 0, 22));
            if (!TextUtils.isEmpty(chatInvite.about)) {
                TextView textView2 = new TextView(context2);
                textView2.setTextSize(1, 14.0f);
                nrb.X(textView2, i3, F);
                textView2.setText(yv3.m(chatInvite.about, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setGravity(17);
                j2.addView(textView2, que.t(-2, -2, 1, 0, 6, 0, 22));
            }
            d51 d51Var = new d51(F, context2, true);
            d51Var.i(sc6.M0(2131744670, null), false, true);
            j2.addView(d51Var, que.o(-1, 48));
            s76 s76Var = new s76(context2, F);
            s76Var.setText(gl.O2(sc6.M0(2131744669, null), -1, 0, new zf1(context2, (byte) 19), null));
            s76Var.setGravity(17);
            s76Var.setTextSize(1, 13.0f);
            nrb.X(s76Var, pqb.B6, F);
            nrb.G(s76Var, pqb.Xc, F);
            j2.addView(s76Var, que.t(-1, -2, 49, 14, 14, 14, 6));
            h.O = j2;
            d51Var.setOnClickListener(new ix4(jzaVar, h, d51Var, (byte) 22));
            h.setOnDismissListener(new gn8(x9aVar, (byte) 8));
            h.L(i2);
            e S2 = LaunchActivity.S();
            if (!gl.P1() && S2 != null && !gl.t1(S2)) {
                h.X(S2);
            }
            h.show();
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = ep7.A3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            ep7.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            ep7.f(i2).k(i, new Object[0]);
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
            nza nzaVar = (nza) longSparseArray.valueAt(i);
            for (int i2 = 0; i2 < nzaVar.l.size(); i2++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) nzaVar.l.get(i2);
                if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                    return savedStarGift;
                }
            }
            i++;
        }
    }

    public final void k0(final y57 y57Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (y57Var == null) {
            runnable.run();
            return;
        }
        final long B0 = y57.B0(y57Var.k);
        final int e1 = y57Var.e1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) y57Var.k.media;
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        int i = this.a;
        tL_messages_editMessage.peer = ce7.s1(i).j1(B0);
        int i2 = tL_messages_editMessage.flags;
        tL_messages_editMessage.flags = 32768 | i2;
        tL_messages_editMessage.schedule_date = y57Var.k.date;
        tL_messages_editMessage.id = e1;
        tL_messages_editMessage.flags = i2 | 49152;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        int i3 = 0;
        while (i3 < tL_messageMediaPaidMedia2.extended_media.size()) {
            TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia2.extended_media.get(i3);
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
            i3++;
            tL_messageMediaPaidMedia2 = tL_messageMediaPaidMedia;
        }
        tL_messages_editMessage.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_editMessage, new RequestDelegate() { // from class: dza
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                gl.d3(new he7(wza.this, tLObject, runnable, tL_error, z, B0, e1, y57Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            TL_stars.TL_payments_getStarsStatus tL_payments_getStarsStatus = new TL_stars.TL_payments_getStarsStatus();
            tL_payments_getStarsStatus.ton = this.b;
            tL_payments_getStarsStatus.peer = new TLRPC.TL_inputPeerSelf();
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getStarsStatus, new tua(this, runnable, (byte) 2));
        }
        if (!z || this.g <= 0) {
            return this.f;
        }
        nj n = nj.n(this.f);
        return nj.h(Math.max(0L, n.a() - this.g), n.a).q();
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final nj p() {
        nj m = nj.m(m());
        if (m == null) {
            return nj.j(0L, this.b ? oj.b : oj.a);
        }
        return m;
    }

    public final ArrayList r() {
        if (this.k || this.l) {
            return this.m;
        }
        this.k = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiftOptions(), new zya(this, (byte) 3));
        return this.m;
    }

    public final ArrayList s() {
        if (this.n || this.o) {
            return this.p;
        }
        this.n = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsGiveawayOptions(), new zya(this, (byte) 4));
        return this.p;
    }

    public final ArrayList w() {
        if (this.h || this.i) {
            return this.j;
        }
        this.h = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new TL_stars.TL_payments_getStarsTopupOptions(), new zya(this, (byte) 1));
        return this.j;
    }

    public final long x(y57 y57Var) {
        Long l;
        uza uzaVar = this.B;
        if (uzaVar != null && uzaVar.a.equals(pza.b(y57Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long z1 = y57Var == null ? null : y57Var.z1();
        if (z1 != null) {
            return z1.longValue();
        }
        Long x1 = ce7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final long y(pza pzaVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        uza uzaVar = this.B;
        if (uzaVar != null && uzaVar.a.equals(pzaVar) && (l = this.B.n) != null) {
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
                        l2 = Long.valueOf(fg3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long x1 = ce7.s1(this.a).x1();
        if (x1 != null) {
            return x1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, gfc gfcVar) {
        TL_account.getPaidMessagesRevenue getpaidmessagesrevenue = new TL_account.getPaidMessagesRevenue();
        int i = this.a;
        getpaidmessagesrevenue.user_id = ce7.s1(i).o1(j);
        if (j2 != 0) {
            getpaidmessagesrevenue.parent_peer = ce7.s1(i).j1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(getpaidmessagesrevenue, new wg1(gfcVar, (byte) 2));
    }
}
