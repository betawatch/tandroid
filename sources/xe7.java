// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;

    public /* synthetic */ xe7(lj7 lj7Var, byte b) {
        this.a = b;
        this.b = lj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                rv7.f(lj7Var.currentAccount).k(rv7.b3, new Object[0]);
                break;
            case 1:
                hi6.D0().j(lj7Var.currentAccount);
                break;
            case 2:
                u71 u71Var = lj7Var.y4;
                if (u71Var != null) {
                    u71Var.a(Boolean.TRUE);
                    lj7Var.y4 = null;
                    break;
                }
                break;
            case 3:
                lj7Var.getNotificationCenter().k(rv7.P2, new Object[0]);
                break;
            case 4:
                u71 u71Var2 = lj7Var.y4;
                if (u71Var2 != null) {
                    u71Var2.a(Boolean.TRUE);
                    lj7Var.y4 = null;
                    break;
                }
                break;
            case 5:
                u71 u71Var3 = lj7Var.y4;
                if (u71Var3 != null) {
                    u71Var3.a(Boolean.FALSE);
                    lj7Var.y4 = null;
                    break;
                }
                break;
            case 6:
                lj7Var.p3();
                break;
            case 7:
                lj7 messagesController = lj7Var.getMessagesController();
                lj7Var.getNotificationCenter().a(messagesController, rv7.W1);
                lj7Var.getNotificationCenter().a(messagesController, rv7.X1);
                lj7Var.getNotificationCenter().a(messagesController, rv7.Y1);
                lj7Var.getNotificationCenter().a(messagesController, rv7.a2);
                lj7Var.getNotificationCenter().a(messagesController, rv7.b2);
                lj7Var.getNotificationCenter().a(messagesController, 21);
                lj7Var.getNotificationCenter().a(messagesController, 51);
                break;
            case 8:
                xe7 xe7Var = lj7Var.C4;
                bm.r(xe7Var);
                long currentTime = lj7Var.K3 - lj7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    bm.g3(xe7Var, currentTime);
                    break;
                }
                break;
            case 9:
                lj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
                lj7Var.x5();
                break;
            case 10:
                lj7Var.q(null, null, null);
                break;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = lj7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                break;
            case 12:
                dlc userConfig = lj7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    break;
                }
                break;
            case 13:
                lj7Var.getNotificationCenter().k(49, new Object[0]);
                lj7Var.getNotificationCenter().k(2, 2);
                lj7Var.getUserConfig().u(true);
                break;
            case 14:
                lj7Var.getNotificationsController().g(0);
                break;
            case 15:
                lj7Var.getNotificationsController().g(1);
                break;
            case 16:
                lj7Var.getNotificationsController().g(2);
                break;
            case 17:
                if (lj7Var.n4.B0.f) {
                    ConcurrentHashMap concurrentHashMap = nbd.a;
                    bm.f3(new gxa((byte) 26));
                    break;
                }
                break;
            case 18:
                lj7Var.a3(true);
                break;
            case 19:
                lj7Var.K(false);
                break;
            case 20:
                SharedPreferences sharedPreferences = lj7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                lj7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                break;
            case 21:
                lj7Var.P = true;
                break;
            case 22:
                lj7Var.getNotificationCenter().k(rv7.G1, new Object[0]);
                break;
            case 23:
                lj7Var.getNotificationCenter().k(rv7.T3, new Object[0]);
                break;
            case 24:
                lj7Var.getNotificationCenter().k(rv7.c3, new Object[0]);
                break;
            case 25:
                HashSet hashSet = lj7Var.Y4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(lj7Var.q1(lj7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        lj7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new nz3(lj7Var, arrayList, (byte) 28));
                        break;
                    }
                }
                break;
            case 26:
                to6 to6Var = new to6();
                HashSet hashSet2 = lj7Var.j5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) to6Var.f(((w6b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((w6b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        to6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((w6b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < to6Var.m(); i++) {
                    Pair pair3 = (Pair) to6Var.n(i);
                    long j2 = to6Var.j(i);
                    HashSet hashSet3 = (HashSet) pair3.first;
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = lj7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll(hashSet3);
                    tL_reportMessagesDelivery.push = z;
                    lj7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                break;
            case 27:
                lj7Var.u2 = 0L;
                lj7Var.y2 = null;
                lj7Var.o2 = lj7Var.getConnectionsManager().getCurrentTime() + 3600;
                lj7.e1().edit().putLong("proxy_dialog", lj7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", lj7Var.o2).commit();
                break;
            case 28:
                lj7Var.getNotificationCenter().k(2, 4);
                break;
            default:
                lj7Var.p3();
                break;
        }
    }
}
