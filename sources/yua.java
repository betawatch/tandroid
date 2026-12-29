// default package

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yua extends ph0 {
    public static final yua[] a0 = new yua[4];
    public static volatile long b0;
    public static boolean c0;
    public boolean H;
    public int I;
    public kz6 J;
    public long K;
    public ubf L;
    public boolean M;
    public volatile long N;
    public volatile int O;
    public volatile String P;
    public int Q;
    public final ava R;
    public String S;
    public int T;
    public String U;
    public boolean V;
    public tua W;
    public String X;
    public hac Y;
    public jac Z;
    public volatile boolean a;
    public boolean b;
    public volatile f7d c;
    public int d;
    public long e;
    public final ArrayList f;
    public int h;
    public String n;
    public int r;
    public int s;
    public int w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yua(int i) {
        super(i);
        SerializedData serializedData;
        f7d f7dVar;
        f7d f7dVar2;
        String string;
        SerializedData serializedData2;
        jac jacVar;
        this.d = -1;
        this.f = new ArrayList();
        this.O = -1;
        this.Q = -1;
        this.R = new ava(i);
        SharedPreferences z = z();
        this.a = z.getBoolean("simb_frozen", false);
        SerializedData serializedData3 = null;
        String string2 = z.getString("simb_state", null);
        if (string2 != null) {
            try {
                serializedData = new SerializedData(Base64.decode(string2, 0));
                try {
                    int readInt32 = serializedData.readInt32(true);
                    if (102119109 != readInt32) {
                        int i2 = f7d.a;
                        f7dVar = null;
                    } else {
                        f7dVar = new f7d();
                    }
                    f7dVar2 = (f7d) TLObject.TLdeserialize("account.simBindState", f7dVar, (InputSerializedData) serializedData, readInt32, true);
                    serializedData.cleanup();
                } catch (Throwable th) {
                    th = th;
                    try {
                        ug4.g(th, true);
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                        f7dVar2 = null;
                        this.c = f7dVar2;
                        this.d = z.getInt("simb_anchor", -1);
                        this.e = z.getLong("simb_seq", 0L);
                        this.h = z.getInt("simb_last_report", 0);
                        this.r = z.getInt("simb_next_check_done", 0);
                        this.S = z.getString("simb_outcome", null);
                        this.T = z.getInt("simb_state_time", 0);
                        this.U = z.getString("simb_corr", null);
                        string = z.getString("simb_outbox", null);
                        if (string != null) {
                        }
                        if (this.a) {
                        }
                    } finally {
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                serializedData = null;
            }
            this.c = f7dVar2;
            this.d = z.getInt("simb_anchor", -1);
            this.e = z.getLong("simb_seq", 0L);
            this.h = z.getInt("simb_last_report", 0);
            this.r = z.getInt("simb_next_check_done", 0);
            this.S = z.getString("simb_outcome", null);
            this.T = z.getInt("simb_state_time", 0);
            this.U = z.getString("simb_corr", null);
            string = z.getString("simb_outbox", null);
            if (string != null) {
                try {
                    serializedData2 = new SerializedData(Base64.decode(string, 0));
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    int readInt322 = serializedData2.readInt32(true);
                    for (int i3 = 0; i3 < readInt322; i3++) {
                        ArrayList arrayList = this.f;
                        int readInt323 = serializedData2.readInt32(true);
                        if (-1093926184 != readInt323) {
                            int i4 = jac.a;
                            jacVar = null;
                        } else {
                            jacVar = new jac();
                        }
                        arrayList.add((jac) TLObject.TLdeserialize("inputSimStatus", jacVar, (InputSerializedData) serializedData2, readInt323, true));
                    }
                    serializedData2.cleanup();
                } catch (Throwable th4) {
                    th = th4;
                    serializedData3 = serializedData2;
                    try {
                        ug4.g(th, true);
                        this.f.clear();
                        if (this.a) {
                        }
                    } finally {
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                    }
                }
            }
            if (this.a) {
                return;
            }
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, true);
            return;
        }
        f7dVar2 = null;
        this.c = f7dVar2;
        this.d = z.getInt("simb_anchor", -1);
        this.e = z.getLong("simb_seq", 0L);
        this.h = z.getInt("simb_last_report", 0);
        this.r = z.getInt("simb_next_check_done", 0);
        this.S = z.getString("simb_outcome", null);
        this.T = z.getInt("simb_state_time", 0);
        this.U = z.getString("simb_corr", null);
        string = z.getString("simb_outbox", null);
        if (string != null) {
        }
        if (this.a) {
        }
    }

    public static String C(jac jacVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(jacVar.status);
        sb.append(':');
        sb.append(jacVar.matched_subscription_id);
        sb.append(':');
        sb.append(jacVar.ambiguous);
        sb.append(':');
        sb.append(jacVar.active_subscription_count);
        ArrayList<iac> arrayList = jacVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                iac iacVar = arrayList.get(i);
                i++;
                iac iacVar2 = iacVar;
                sb.append('/');
                sb.append(iacVar2.slot_index);
                sb.append(',');
                sb.append(iacVar2.subscription_id);
                sb.append(',');
                sb.append(iacVar2.number_readable);
                sb.append(',');
                sb.append(iacVar2.number_matches);
            }
        }
        return sb.toString();
    }

    public static String f(jac jacVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(jacVar.status);
        sb.append(" seq=");
        sb.append(jacVar.seq);
        sb.append(" matched=");
        sb.append(jacVar.matched_subscription_id);
        sb.append(" ambiguous=");
        sb.append(jacVar.ambiguous);
        sb.append(" count=");
        sb.append(jacVar.active_subscription_count);
        ArrayList<iac> arrayList = jacVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                iac iacVar = arrayList.get(i);
                i++;
                iac iacVar2 = iacVar;
                sb.append(" [slot ");
                sb.append(iacVar2.slot_index);
                sb.append(" sub=");
                sb.append(iacVar2.subscription_id);
                sb.append(" readable=");
                sb.append(iacVar2.number_readable);
                sb.append(" matches=");
                sb.append(iacVar2.number_matches);
                sb.append(" mcc=");
                sb.append(iacVar2.home_mcc_mnc);
                sb.append(']');
            }
        }
        if (jacVar.env != null) {
            sb.append(" env wifi=");
            sb.append(jacVar.env.wifi);
            sb.append(" cell=");
            sb.append(jacVar.env.cellular);
            sb.append(" vpn=");
            sb.append(jacVar.env.vpn);
            sb.append(" airplane=");
            sb.append(jacVar.env.airplane);
        }
        return sb.toString();
    }

    public static String g(f7d f7dVar) {
        if (f7dVar == null) {
            return "null";
        }
        return "bound=" + f7dVar.bound + " primary=" + f7dVar.primary + " weak=" + f7dVar.weak + " required=" + f7dVar.required + " restricted=" + f7dVar.restricted + " limited=" + f7dVar.limited + " until=" + f7dVar.until_date + " prompt=" + f7dVar.prompt + " next_check=" + f7dVar.next_check + " last_seq=" + f7dVar.last_seq;
    }

    public static yua n(int i) {
        yua yuaVar;
        yua[] yuaVarArr = a0;
        yua yuaVar2 = yuaVarArr[i];
        if (yuaVar2 != null) {
            return yuaVar2;
        }
        synchronized (yua.class) {
            yuaVar = yuaVarArr[i];
            if (yuaVar == null) {
                yuaVar = new yua(i);
                yuaVarArr[i] = yuaVar;
            }
        }
        return yuaVar;
    }

    public static boolean o(int i) {
        return n(i).a;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0048 -> B:15:0x004b). Please report as a decompilation issue!!! */
    public static void t() {
        if (c0) {
            return;
        }
        c0 = true;
        Context context = a.b;
        if (u4.o(context)) {
            try {
                pe.w(context, new et((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
            } catch (Throwable th) {
                ug4.g(th, true);
            }
            try {
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                if (subscriptionManager != null) {
                    xua xuaVar = new xua();
                    xuaVar.a = true;
                    if (Build.VERSION.SDK_INT >= 30) {
                        subscriptionManager.addOnSubscriptionsChangedListener(context.getMainExecutor(), xuaVar);
                    } else {
                        subscriptionManager.addOnSubscriptionsChangedListener(xuaVar);
                    }
                }
            } catch (Throwable th2) {
                ug4.g(th2, true);
            }
        }
    }

    public final void A(v0d v0dVar) {
        if (v0dVar.state == null) {
            return;
        }
        Utilities.d.b(new t8a((Object) this, (Object) v0dVar, (byte) 21));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int B() {
        int i;
        f7d f7dVar = this.c;
        if (f7dVar != null && f7dVar.prompt != null && !this.a && getMessagesController().r4.C.f) {
            rrc rrcVar = f7dVar.prompt;
            if (rrcVar == rrc.b) {
                if (!t4.j(a.b)) {
                    i = 0;
                    if (u4.q(a.b).b == 1) {
                        int f = getMessagesController().r4.F.f();
                        if ((this.M && i == 1) || getConnectionsManager().getCurrentTime() - z().getInt("simb_prompted", 0) >= f) {
                            return i;
                        }
                    }
                }
            } else if (rrcVar == rrc.a && !s()) {
                i = 1;
                if (u4.q(a.b).b == 1) {
                }
            }
        }
        return -1;
    }

    public final void D() {
        String encodeToString;
        SharedPreferences.Editor edit = z().edit();
        edit.putBoolean("simb_frozen", this.a);
        f7d f7dVar = this.c;
        if (f7dVar == null) {
            encodeToString = null;
        } else {
            SerializedData serializedData = new SerializedData(f7dVar.getObjectSize());
            f7dVar.serializeToStream(serializedData);
            encodeToString = Base64.encodeToString(serializedData.toByteArray(), 2);
            serializedData.cleanup();
        }
        edit.putString("simb_state", encodeToString);
        edit.putInt("simb_anchor", this.d);
        edit.putInt("simb_last_report", this.h);
        edit.putInt("simb_next_check_done", this.r);
        edit.putString("simb_outcome", this.S);
        edit.putInt("simb_state_time", this.T);
        edit.putString("simb_corr", this.U);
        if (this.f.isEmpty()) {
            edit.remove("simb_outbox");
        } else {
            SerializedData serializedData2 = new SerializedData();
            serializedData2.writeInt32(this.f.size());
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jac) obj).serializeToStream(serializedData2);
            }
            edit.putString("simb_outbox", Base64.encodeToString(serializedData2.toByteArray(), 2));
            serializedData2.cleanup();
        }
        edit.apply();
    }

    public final void E(long j, String str, boolean z) {
        if (this.J != null) {
            Utilities.d.a(this.J);
        }
        this.J = new kz6((Object) this, (Object) str, z, (byte) 26);
        Utilities.d.c(this.J, j);
    }

    public final void F(boolean z) {
        if (this.a != z) {
            this.a = z;
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, z);
            D();
            nm.h3(new tua(this, (byte) 4));
            if (z) {
                return;
            }
            v("unfrozen");
            nm.h3(new tua(this, (byte) 3));
        }
    }

    public final String a() {
        k2d f = getUserConfig().f();
        if (f != null) {
            return f.phone;
        }
        return null;
    }

    public final void b(y1d y1dVar, String str) {
        ArrayList z0 = mk7.z0(y1dVar, v0d.class);
        if (!z0.isEmpty()) {
            c(((v0d) h50.g(1, z0)).state, str);
        }
        getMessagesController().d4(y1dVar, false);
    }

    public final void c(f7d f7dVar, String str) {
        rrc rrcVar;
        int i;
        rrc rrcVar2 = rrc.c;
        StringBuilder p = nu8.p("state from ", str, ": ");
        p.append(g(f7dVar));
        v(p.toString());
        f7d f7dVar2 = this.c;
        this.c = f7dVar;
        this.T = (int) (System.currentTimeMillis() / 1000);
        byte b = 0;
        if (f7dVar.bound && f7dVar.primary) {
            nm.h3(new uua(b));
        }
        if ((f7dVar2 != null && f7dVar2.primary && !f7dVar.primary) || !f7dVar.bound) {
            this.d = -1;
            this.f.clear();
        }
        if (f7dVar.bound && f7dVar.primary && this.d <= 0 && (i = this.Q) > 0) {
            this.d = i;
        }
        this.Q = -1;
        D();
        nm.h3(new tua(this, (byte) 4));
        if (f7dVar.restricted != this.a) {
            F(f7dVar.restricted);
        }
        if (this.U != null && !this.a && !p() && (rrcVar = f7dVar.prompt) != rrc.a && rrcVar != rrc.b) {
            h("recovery", this.V ? "cleared_tap" : "cleared_auto", this.U);
            this.U = null;
            D();
        }
        boolean z = f7dVar2 != null && f7dVar2.prompt == rrcVar2;
        if (f7dVar.prompt == rrcVar2 && !z && r() && e()) {
            E(0L, "resume", false);
        }
        y();
    }

    public final long d(String str, boolean z) {
        if (r()) {
            boolean z2 = "recovery".equals(str) || "permission_result".equals(str);
            if (z2 || e()) {
                f51 m = t4.m(this.d, a.b, a());
                if (m.b) {
                    v("check (" + str + "): transitional SIM state");
                    int i = this.I;
                    this.I = i + 1;
                    if (i < 6) {
                        E(10000L, str, z);
                        return 0L;
                    }
                } else {
                    this.I = 0;
                    String C = C((jac) m.c);
                    int currentTime = getConnectionsManager().getCurrentTime();
                    if (z || !C.equals(this.n) || currentTime - this.h >= 180) {
                        jac jacVar = (jac) m.c;
                        jacVar.trigger = str;
                        jacVar.seq = w();
                        jacVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        jacVar.fresh = true;
                        this.n = C;
                        StringBuilder p = nu8.p("check (", str, "): ");
                        p.append(f(jacVar));
                        v(p.toString());
                        k(jacVar, C);
                        D();
                        if (z2) {
                            this.w = 0;
                        }
                        m();
                        return jacVar.seq;
                    }
                }
            }
        }
        return 0L;
    }

    public final boolean e() {
        f7d f7dVar = this.c;
        if (getMessagesController().r4.C.f) {
            return true;
        }
        return f7dVar != null && f7dVar.required;
    }

    public final void h(String str, String str2, String str3) {
        ava avaVar = this.R;
        if (avaVar.f()) {
            eac j = j(str);
            j.ui_event = str2;
            j.correlation_id = str3;
            avaVar.a(j);
        }
    }

    public final void i(String str, String str2) {
        if (this.R.f()) {
            eac j = j("bind");
            j.correlation_id = str2;
            j.code_entry = str;
            if (!"none".equals(str)) {
                if (SmsReceiver.d) {
                    j.retriever_result = SmsReceiver.b;
                    j.retriever_error = SmsReceiver.c;
                } else {
                    j.retriever_result = "not_started";
                }
            }
            this.R.a(j);
        }
    }

    public final eac j(String str) {
        String str2;
        int i;
        String str3;
        NetworkCapabilities networkCapabilities;
        Context context = a.b;
        eac eacVar = new eac();
        eacVar.event_id = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
        eacVar.trigger = str;
        String str4 = "other";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
            networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
        } catch (Throwable unused) {
        }
        if (networkCapabilities == null) {
            str2 = "offline";
        } else if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3)) {
            str2 = "wifi";
        } else {
            if (networkCapabilities.hasTransport(0)) {
                str2 = "cellular";
            }
            str2 = "other";
        }
        eacVar.network = str2;
        eacVar.client_date = (int) (System.currentTimeMillis() / 1000);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        h88 q = u4.q(context);
        int[] iArr = new int[1];
        eacVar.subscriptions = u4.r(context, iArr);
        eacVar.check_duration_ms = (int) Math.min(3600000L, SystemClock.elapsedRealtime() - elapsedRealtime);
        eacVar.active_subscription_count = iArr[0];
        eacVar.flags |= 10;
        f7d f7dVar = this.c;
        if (f7dVar != null && f7dVar.bound && f7dVar.primary) {
            byte b = q.b;
            if (b != 1) {
                if (b == 2) {
                    str4 = "no_subscription";
                }
            } else if (((int[]) q.c).length != 0) {
                int i2 = this.d;
                str4 = i2 <= 0 ? "bound_missing" : q.b(i2) ? "bound_ready" : "different_subscription";
            } else if (Build.VERSION.SDK_INT < 29 && context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
                str4 = "permission_missing";
            }
            eacVar.reason = str4;
            int i3 = this.d;
            eacVar.sim_changed = i3 > 0 && ((int[]) q.c).length > 0 && !q.b(i3);
        }
        byte b2 = q.b;
        eacVar.sim_present = b2 == 1;
        if (b2 == 1) {
            hac hacVar = new hac();
            int i4 = this.d;
            int i5 = (i4 <= 0 || !q.b(i4)) ? -1 : this.d;
            if (i5 < 0) {
                int[] iArr2 = (int[]) q.c;
                if (iArr2.length == 1) {
                    i5 = iArr2[0];
                }
            }
            if (i5 > 0) {
                hacVar.subscription_id = i5;
                hacVar.flags |= 1;
            } else if (((int[]) q.c).length > 1) {
                hacVar.ambiguous = true;
            }
            if (i5 > 0) {
                int i6 = 0;
                while (true) {
                    int[] iArr3 = (int[]) q.c;
                    if (i6 >= iArr3.length) {
                        str3 = null;
                        break;
                    }
                    if (iArr3[i6] == i5) {
                        str3 = ((String[]) q.d)[i6];
                        break;
                    }
                    i6++;
                }
            } else {
                str3 = (String) q.e;
            }
            hacVar.carrier = str3;
            eacVar.sim = ((hacVar.flags & 1) == 0 && !hacVar.ambiguous && TextUtils.isEmpty(str3)) ? null : hacVar;
        }
        int i7 = this.d;
        if (i7 > 0) {
            eacVar.local_bound_subscription_id = i7;
            eacVar.flags |= 64;
        }
        if (f7dVar != null && (i = this.T) > 0) {
            eacVar.cached_state_age_seconds = Math.max(0, Math.min(31536000, eacVar.client_date - i));
            eacVar.flags |= 512;
        }
        eacVar.last_server_outcome = this.S;
        return eacVar;
    }

    public final void k(jac jacVar, String str) {
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (str.equals(C((jac) arrayList.get(size)))) {
                arrayList.remove(size);
            }
        }
        arrayList.add(jacVar);
        while (arrayList.size() > 8) {
            arrayList.remove(0);
        }
    }

    public final void l(int i, ubf ubfVar) {
        this.V = false;
        if (i != 0) {
            h("recovery", "stuck", this.U);
        }
        nm.h3(new jx1(ubfVar, i, (byte) 5));
    }

    public final void m() {
        int currentTime;
        if (this.y) {
            return;
        }
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty() || (currentTime = getConnectionsManager().getCurrentTime()) < this.s || currentTime < this.w) {
            return;
        }
        this.y = true;
        jac jacVar = (jac) arrayList.get(0);
        mod modVar = new mod();
        modVar.status = jacVar;
        getConnectionsManager().sendRequest(modVar, new sua(this, jacVar, (byte) 0), 2);
    }

    public final boolean p() {
        f7d f7dVar = this.c;
        return (f7dVar == null || !f7dVar.limited || this.a) ? false : true;
    }

    public final boolean q(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : (Set) getMessagesController().r4.E.g) {
            if (!str2.isEmpty() && str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        f7d f7dVar = this.c;
        return f7dVar != null && f7dVar.bound && f7dVar.primary;
    }

    public final boolean s() {
        f7d f7dVar = this.c;
        return (f7dVar == null || !f7dVar.bound || f7dVar.primary) ? false : true;
    }

    public final void u(tua tuaVar) {
        Utilities.d.b(new t8a((Object) this, (Object) tuaVar, (byte) 25));
    }

    public final void v(String str) {
        if (z21.a) {
            ug4.b("simbind" + this.currentAccount + ": " + str);
        }
    }

    public final synchronized long w() {
        long currentTimeMillis;
        long j = this.e;
        currentTimeMillis = j > 0 ? j + 1 : System.currentTimeMillis();
        f7d f7dVar = this.c;
        if (f7dVar != null) {
            long j2 = f7dVar.last_seq;
            if (j2 > 0 && j2 + 1 > currentTimeMillis) {
                currentTimeMillis = j2 + 1;
            }
        }
        this.e = currentTimeMillis;
        z().edit().putLong("simb_seq", this.e).commit();
        return currentTimeMillis;
    }

    public final void x() {
        Utilities.d.b(new tua(this, (byte) 11));
    }

    public final void y() {
        if (p() || B() >= 0) {
            nm.h3(new tua(this, (byte) 5));
        }
    }

    public final SharedPreferences z() {
        return mk7.w1(this.currentAccount).d4;
    }
}
