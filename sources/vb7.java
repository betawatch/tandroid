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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;

    public /* synthetic */ vb7(fg7 fg7Var, byte b) {
        this.a = b;
        this.b = fg7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                nr7.f(fg7Var.currentAccount).k(nr7.Z2, new Object[0]);
                break;
            case 1:
                ve6.D0().j(fg7Var.currentAccount);
                break;
            case 2:
                u61 u61Var = fg7Var.w4;
                if (u61Var != null) {
                    u61Var.a(Boolean.TRUE);
                    fg7Var.w4 = null;
                    break;
                }
                break;
            case 3:
                fg7Var.getNotificationCenter().k(nr7.N2, new Object[0]);
                break;
            case 4:
                u61 u61Var2 = fg7Var.w4;
                if (u61Var2 != null) {
                    u61Var2.a(Boolean.TRUE);
                    fg7Var.w4 = null;
                    break;
                }
                break;
            case 5:
                u61 u61Var3 = fg7Var.w4;
                if (u61Var3 != null) {
                    u61Var3.a(Boolean.FALSE);
                    fg7Var.w4 = null;
                    break;
                }
                break;
            case 6:
                fg7Var.p3();
                break;
            case 7:
                fg7 messagesController = fg7Var.getMessagesController();
                fg7Var.getNotificationCenter().a(messagesController, nr7.U1);
                fg7Var.getNotificationCenter().a(messagesController, nr7.V1);
                fg7Var.getNotificationCenter().a(messagesController, nr7.W1);
                fg7Var.getNotificationCenter().a(messagesController, nr7.Y1);
                fg7Var.getNotificationCenter().a(messagesController, nr7.Z1);
                fg7Var.getNotificationCenter().a(messagesController, 21);
                fg7Var.getNotificationCenter().a(messagesController, 49);
                break;
            case 8:
                vb7 vb7Var = fg7Var.y4;
                gl.r(vb7Var);
                long currentTime = fg7Var.I3 - fg7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    gl.e3(vb7Var, currentTime);
                    break;
                }
                break;
            case 9:
                fg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
                fg7Var.w5();
                break;
            case 10:
                fg7Var.getNotificationCenter().k(47, new Object[0]);
                fg7Var.getNotificationCenter().k(2, 2);
                fg7Var.getUserConfig().u(true);
                break;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = fg7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                break;
            case 12:
                bgc userConfig = fg7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    break;
                }
                break;
            case 13:
                if (fg7Var.l4.B0.f) {
                    ConcurrentHashMap concurrentHashMap = d6d.a;
                    gl.d3(new nxa((byte) 24));
                    break;
                }
                break;
            case 14:
                fg7Var.a3(true);
                break;
            case 15:
                fg7Var.getNotificationsController().g(0);
                break;
            case 16:
                fg7Var.getNotificationsController().g(1);
                break;
            case 17:
                fg7Var.K(false);
                break;
            case 18:
                fg7Var.getNotificationsController().g(2);
                break;
            case 19:
                SharedPreferences sharedPreferences = fg7Var.X3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                fg7Var.y2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                break;
            case 20:
                fg7Var.q(null, null, null);
                break;
            case 21:
                fg7Var.getNotificationCenter().k(nr7.R3, new Object[0]);
                break;
            case 22:
                fg7Var.getNotificationCenter().k(nr7.E1, new Object[0]);
                break;
            case 23:
                fg7Var.getNotificationCenter().k(nr7.a3, new Object[0]);
                break;
            case 24:
                HashSet hashSet = fg7Var.U4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(fg7Var.q1(fg7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        fg7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new wx3(fg7Var, arrayList, (byte) 28));
                        break;
                    }
                }
                break;
            case 25:
                gl6 gl6Var = new gl6();
                HashSet hashSet2 = fg7Var.f5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) gl6Var.f(((b2b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((b2b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        gl6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((b2b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < gl6Var.m(); i++) {
                    Pair pair3 = (Pair) gl6Var.n(i);
                    long j2 = gl6Var.j(i);
                    HashSet hashSet3 = (HashSet) pair3.first;
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = fg7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll(hashSet3);
                    tL_reportMessagesDelivery.push = z;
                    fg7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                break;
            case 26:
                fg7Var.s2 = 0L;
                fg7Var.w2 = null;
                fg7Var.m2 = fg7Var.getConnectionsManager().getCurrentTime() + 3600;
                fg7.e1().edit().putLong("proxy_dialog", fg7Var.s2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", fg7Var.m2).commit();
                break;
            case 27:
                fg7Var.getNotificationCenter().k(2, 4);
                break;
            case 28:
                fg7Var.getNotificationCenter().k(2, 64);
                break;
            default:
                TLRPC.Dialog dialog = fg7Var.q2;
                if (dialog != null) {
                    long j3 = dialog.id;
                    if (j3 < 0) {
                        TLRPC.Chat M0 = fg7Var.M0(Long.valueOf(-j3));
                        if (ae2.r0(M0) || M0.restricted) {
                            fg7Var.q4(fg7Var.q2);
                        }
                    } else {
                        fg7Var.q4(dialog);
                    }
                    fg7Var.q2 = null;
                    fg7Var.h5(null);
                    fg7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
        }
    }
}
