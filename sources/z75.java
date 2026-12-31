// default package

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class z75 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final t65 d;
    public final t65 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final x75 l;
    public final x75 m;
    public final x75 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [x75] */
    /* JADX WARN: Type inference failed for: r0v2, types: [x75] */
    /* JADX WARN: Type inference failed for: r0v3, types: [x75] */
    public z75(int i, String str, String str2, t65 t65Var, t65 t65Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: x75
            public final /* synthetic */ z75 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final z75 z75Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = z75Var.a;
                        if (z75Var.f) {
                            StringBuilder n = loa.n(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            n.append(z75Var.b);
                            n.append(" no answer in 45000 ms");
                            qe4.b(n.toString());
                            z75Var.g++;
                            if (z75Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(z75Var.i, true);
                                z75Var.i = -1;
                            }
                            z75Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = z75Var.a;
                        if (z75Var.f && z75Var.k < 0) {
                            final int i4 = z75Var.j + 1;
                            z75Var.j = i4;
                            bne bneVar = new bne();
                            bneVar.endpoint = "/api/v3/traces";
                            bneVar.query = "msg_hash=" + Uri.encode(z75Var.b) + "&include_actions=false";
                            z75Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(bneVar, new mc(b3), new rjf() { // from class: y75
                                @Override // rjf
                                public final void a(Object obj, Object obj2) {
                                    nub nubVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    z75 z75Var2 = z75Var;
                                    switch (b5) {
                                        case 0:
                                            hvd hvdVar = (hvd) obj;
                                            jxb jxbVar = (jxb) obj2;
                                            if (z75Var2.f && z75Var2.g == i5) {
                                                z75Var2.i = -1;
                                                pm.r(z75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(hvdVar == null ? "none" : Integer.valueOf(hvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(jxbVar != null ? Integer.valueOf(jxbVar.code) : "none");
                                                qe4.b(sb.toString());
                                                if (jxbVar == null && hvdVar != null) {
                                                    t65 t65Var3 = z75Var2.d;
                                                    c cVar = t65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = t65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(hvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gg7.w1(i6).o4(hvdVar.users, false);
                                                        gg7.w1(i6).h4(hvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        z75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z75Var2.f && z75Var2.g == i5) {
                                                    z75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            otd otdVar = (otd) obj;
                                            jxb jxbVar2 = (jxb) obj2;
                                            String str3 = z75Var2.b;
                                            if (z75Var2.f && z75Var2.j == i5) {
                                                z75Var2.k = -1;
                                                if (otdVar == null || (nubVar = otdVar.response) == null) {
                                                    StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(jxbVar2 != null ? Integer.valueOf(jxbVar2.code) : "none");
                                                    qe4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z75Var2.a(l8i.c(nubVar.data));
                                                    } catch (Exception e) {
                                                        qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x75 x75Var = z75Var2.m;
                                                    if (z75Var2.f) {
                                                        pm.r(x75Var);
                                                        pm.i3(x75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z75Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, gg7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (z75Var.f) {
                            final int i5 = z75Var.g + 1;
                            z75Var.g = i5;
                            zne zneVar = new zne();
                            zneVar.msg_hash = new ArrayList<>();
                            zneVar.msg_hash.add(z75Var.b);
                            pm.i3(z75Var.l, 45000L);
                            z75Var.i = ConnectionsManager.getInstance(z75Var.a).sendRequestTyped(zneVar, new mc(b3), new rjf() { // from class: y75
                                @Override // rjf
                                public final void a(Object obj, Object obj2) {
                                    nub nubVar;
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    z75 z75Var2 = z75Var;
                                    switch (b5) {
                                        case 0:
                                            hvd hvdVar = (hvd) obj;
                                            jxb jxbVar = (jxb) obj2;
                                            if (z75Var2.f && z75Var2.g == i52) {
                                                z75Var2.i = -1;
                                                pm.r(z75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(hvdVar == null ? "none" : Integer.valueOf(hvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(jxbVar != null ? Integer.valueOf(jxbVar.code) : "none");
                                                qe4.b(sb.toString());
                                                if (jxbVar == null && hvdVar != null) {
                                                    t65 t65Var3 = z75Var2.d;
                                                    c cVar = t65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = t65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(hvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gg7.w1(i6).o4(hvdVar.users, false);
                                                        gg7.w1(i6).h4(hvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        z75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z75Var2.f && z75Var2.g == i52) {
                                                    z75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            otd otdVar = (otd) obj;
                                            jxb jxbVar2 = (jxb) obj2;
                                            String str3 = z75Var2.b;
                                            if (z75Var2.f && z75Var2.j == i52) {
                                                z75Var2.k = -1;
                                                if (otdVar == null || (nubVar = otdVar.response) == null) {
                                                    StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(jxbVar2 != null ? Integer.valueOf(jxbVar2.code) : "none");
                                                    qe4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z75Var2.a(l8i.c(nubVar.data));
                                                    } catch (Exception e) {
                                                        qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x75 x75Var = z75Var2.m;
                                                    if (z75Var2.f) {
                                                        pm.r(x75Var);
                                                        pm.i3(x75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z75Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.m = new Runnable(this) { // from class: x75
            public final /* synthetic */ z75 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final z75 z75Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = z75Var.a;
                        if (z75Var.f) {
                            StringBuilder n = loa.n(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            n.append(z75Var.b);
                            n.append(" no answer in 45000 ms");
                            qe4.b(n.toString());
                            z75Var.g++;
                            if (z75Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(z75Var.i, true);
                                z75Var.i = -1;
                            }
                            z75Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = z75Var.a;
                        if (z75Var.f && z75Var.k < 0) {
                            final int i4 = z75Var.j + 1;
                            z75Var.j = i4;
                            bne bneVar = new bne();
                            bneVar.endpoint = "/api/v3/traces";
                            bneVar.query = "msg_hash=" + Uri.encode(z75Var.b) + "&include_actions=false";
                            z75Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(bneVar, new mc(b3), new rjf() { // from class: y75
                                @Override // rjf
                                public final void a(Object obj, Object obj2) {
                                    nub nubVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    z75 z75Var2 = z75Var;
                                    switch (b5) {
                                        case 0:
                                            hvd hvdVar = (hvd) obj;
                                            jxb jxbVar = (jxb) obj2;
                                            if (z75Var2.f && z75Var2.g == i52) {
                                                z75Var2.i = -1;
                                                pm.r(z75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(hvdVar == null ? "none" : Integer.valueOf(hvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(jxbVar != null ? Integer.valueOf(jxbVar.code) : "none");
                                                qe4.b(sb.toString());
                                                if (jxbVar == null && hvdVar != null) {
                                                    t65 t65Var3 = z75Var2.d;
                                                    c cVar = t65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = t65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(hvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gg7.w1(i6).o4(hvdVar.users, false);
                                                        gg7.w1(i6).h4(hvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        z75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z75Var2.f && z75Var2.g == i52) {
                                                    z75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            otd otdVar = (otd) obj;
                                            jxb jxbVar2 = (jxb) obj2;
                                            String str3 = z75Var2.b;
                                            if (z75Var2.f && z75Var2.j == i52) {
                                                z75Var2.k = -1;
                                                if (otdVar == null || (nubVar = otdVar.response) == null) {
                                                    StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(jxbVar2 != null ? Integer.valueOf(jxbVar2.code) : "none");
                                                    qe4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z75Var2.a(l8i.c(nubVar.data));
                                                    } catch (Exception e) {
                                                        qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x75 x75Var = z75Var2.m;
                                                    if (z75Var2.f) {
                                                        pm.r(x75Var);
                                                        pm.i3(x75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z75Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, gg7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (z75Var.f) {
                            final int i5 = z75Var.g + 1;
                            z75Var.g = i5;
                            zne zneVar = new zne();
                            zneVar.msg_hash = new ArrayList<>();
                            zneVar.msg_hash.add(z75Var.b);
                            pm.i3(z75Var.l, 45000L);
                            z75Var.i = ConnectionsManager.getInstance(z75Var.a).sendRequestTyped(zneVar, new mc(b3), new rjf() { // from class: y75
                                @Override // rjf
                                public final void a(Object obj, Object obj2) {
                                    nub nubVar;
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    z75 z75Var2 = z75Var;
                                    switch (b5) {
                                        case 0:
                                            hvd hvdVar = (hvd) obj;
                                            jxb jxbVar = (jxb) obj2;
                                            if (z75Var2.f && z75Var2.g == i52) {
                                                z75Var2.i = -1;
                                                pm.r(z75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(hvdVar == null ? "none" : Integer.valueOf(hvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(jxbVar != null ? Integer.valueOf(jxbVar.code) : "none");
                                                qe4.b(sb.toString());
                                                if (jxbVar == null && hvdVar != null) {
                                                    t65 t65Var3 = z75Var2.d;
                                                    c cVar = t65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = t65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(hvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gg7.w1(i6).o4(hvdVar.users, false);
                                                        gg7.w1(i6).h4(hvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        z75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z75Var2.f && z75Var2.g == i52) {
                                                    z75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            otd otdVar = (otd) obj;
                                            jxb jxbVar2 = (jxb) obj2;
                                            String str3 = z75Var2.b;
                                            if (z75Var2.f && z75Var2.j == i52) {
                                                z75Var2.k = -1;
                                                if (otdVar == null || (nubVar = otdVar.response) == null) {
                                                    StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(jxbVar2 != null ? Integer.valueOf(jxbVar2.code) : "none");
                                                    qe4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z75Var2.a(l8i.c(nubVar.data));
                                                    } catch (Exception e) {
                                                        qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x75 x75Var = z75Var2.m;
                                                    if (z75Var2.f) {
                                                        pm.r(x75Var);
                                                        pm.i3(x75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z75Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.n = new Runnable(this) { // from class: x75
            public final /* synthetic */ z75 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final z75 z75Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = z75Var.a;
                        if (z75Var.f) {
                            StringBuilder n = loa.n(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            n.append(z75Var.b);
                            n.append(" no answer in 45000 ms");
                            qe4.b(n.toString());
                            z75Var.g++;
                            if (z75Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(z75Var.i, true);
                                z75Var.i = -1;
                            }
                            z75Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = z75Var.a;
                        if (z75Var.f && z75Var.k < 0) {
                            final int i4 = z75Var.j + 1;
                            z75Var.j = i4;
                            bne bneVar = new bne();
                            bneVar.endpoint = "/api/v3/traces";
                            bneVar.query = "msg_hash=" + Uri.encode(z75Var.b) + "&include_actions=false";
                            z75Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(bneVar, new mc(b32), new rjf() { // from class: y75
                                @Override // rjf
                                public final void a(Object obj, Object obj2) {
                                    nub nubVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    z75 z75Var2 = z75Var;
                                    switch (b5) {
                                        case 0:
                                            hvd hvdVar = (hvd) obj;
                                            jxb jxbVar = (jxb) obj2;
                                            if (z75Var2.f && z75Var2.g == i52) {
                                                z75Var2.i = -1;
                                                pm.r(z75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(hvdVar == null ? "none" : Integer.valueOf(hvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(jxbVar != null ? Integer.valueOf(jxbVar.code) : "none");
                                                qe4.b(sb.toString());
                                                if (jxbVar == null && hvdVar != null) {
                                                    t65 t65Var3 = z75Var2.d;
                                                    c cVar = t65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = t65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(hvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gg7.w1(i6).o4(hvdVar.users, false);
                                                        gg7.w1(i6).h4(hvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        z75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z75Var2.f && z75Var2.g == i52) {
                                                    z75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            otd otdVar = (otd) obj;
                                            jxb jxbVar2 = (jxb) obj2;
                                            String str3 = z75Var2.b;
                                            if (z75Var2.f && z75Var2.j == i52) {
                                                z75Var2.k = -1;
                                                if (otdVar == null || (nubVar = otdVar.response) == null) {
                                                    StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(jxbVar2 != null ? Integer.valueOf(jxbVar2.code) : "none");
                                                    qe4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z75Var2.a(l8i.c(nubVar.data));
                                                    } catch (Exception e) {
                                                        qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x75 x75Var = z75Var2.m;
                                                    if (z75Var2.f) {
                                                        pm.r(x75Var);
                                                        pm.i3(x75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z75Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, gg7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (z75Var.f) {
                            final int i5 = z75Var.g + 1;
                            z75Var.g = i5;
                            zne zneVar = new zne();
                            zneVar.msg_hash = new ArrayList<>();
                            zneVar.msg_hash.add(z75Var.b);
                            pm.i3(z75Var.l, 45000L);
                            z75Var.i = ConnectionsManager.getInstance(z75Var.a).sendRequestTyped(zneVar, new mc(b32), new rjf() { // from class: y75
                                @Override // rjf
                                public final void a(Object obj, Object obj2) {
                                    nub nubVar;
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    z75 z75Var2 = z75Var;
                                    switch (b5) {
                                        case 0:
                                            hvd hvdVar = (hvd) obj;
                                            jxb jxbVar = (jxb) obj2;
                                            if (z75Var2.f && z75Var2.g == i52) {
                                                z75Var2.i = -1;
                                                pm.r(z75Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z75Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z75Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(hvdVar == null ? "none" : Integer.valueOf(hvdVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(jxbVar != null ? Integer.valueOf(jxbVar.code) : "none");
                                                qe4.b(sb.toString());
                                                if (jxbVar == null && hvdVar != null) {
                                                    t65 t65Var3 = z75Var2.d;
                                                    c cVar = t65Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = t65Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(hvdVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        gg7.w1(i6).o4(hvdVar.users, false);
                                                        gg7.w1(i6).h4(hvdVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        z75Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z75Var2.f && z75Var2.g == i52) {
                                                    z75Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            otd otdVar = (otd) obj;
                                            jxb jxbVar2 = (jxb) obj2;
                                            String str3 = z75Var2.b;
                                            if (z75Var2.f && z75Var2.j == i52) {
                                                z75Var2.k = -1;
                                                if (otdVar == null || (nubVar = otdVar.response) == null) {
                                                    StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(jxbVar2 != null ? Integer.valueOf(jxbVar2.code) : "none");
                                                    qe4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z75Var2.a(l8i.c(nubVar.data));
                                                    } catch (Exception e) {
                                                        qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x75 x75Var = z75Var2.m;
                                                    if (z75Var2.f) {
                                                        pm.r(x75Var);
                                                        pm.i3(x75Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z75Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                        break;
                }
            }
        };
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = t65Var;
        this.e = t65Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        q75 q75Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            qe4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
            return false;
        }
        JSONObject optJSONObject3 = optJSONObject2.optJSONObject("trace_info");
        String optString = optJSONObject3 == null ? "" : optJSONObject3.optString("trace_state");
        boolean z = !optJSONObject2.optBoolean("is_incomplete", true) && "complete".equals(optString) && (optJSONObject3 == null || optJSONObject3.optInt("pending_messages", 0) == 0);
        JSONObject optJSONObject4 = optJSONObject2.optJSONObject("transactions");
        JSONArray optJSONArray2 = optJSONObject2.optJSONArray("transactions_order");
        if (optJSONObject4 == null || optJSONArray2 == null) {
            jSONObject2 = null;
        } else {
            jSONObject2 = null;
            for (int i = 0; i < optJSONArray2.length() && jSONObject2 == null; i++) {
                JSONObject optJSONObject5 = optJSONObject4.optJSONObject(optJSONArray2.optString(i));
                if (optJSONObject5 != null && c.b(optJSONObject5.optString("account"), this.c)) {
                    jSONObject2 = optJSONObject5;
                }
            }
        }
        if (jSONObject2 == null) {
            StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            dd8.q(", no transaction of the wallet yet", p);
            return false;
        }
        JSONObject optJSONObject6 = jSONObject2.optJSONObject("description");
        if (optJSONObject6 == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONObject6.optJSONObject("compute_ph");
            jSONObject3 = optJSONObject6.optJSONObject("action");
        }
        boolean z2 = (optJSONObject6 == null || optJSONObject6.optBoolean("aborted", false) || (optJSONObject != null && !optJSONObject.optBoolean("success", true)) || (jSONObject3 != null && !jSONObject3.optBoolean("success", true))) ? false : true;
        JSONObject optJSONObject7 = jSONObject2.optJSONObject("in_msg");
        String optString2 = jSONObject2.optString("hash");
        String str2 = jSONObject2.optString("lt") + ":" + optString2;
        StringBuilder p2 = qp8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        qp8.A(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        qe4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        t65 t65Var = this.e;
        c cVar = t65Var.a;
        TL_wallet.walletTransaction wallettransaction = t65Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        dd8.r(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (q75Var = cVar.o) != null) {
            q75Var.i(wallettransaction);
            cVar.o.d();
        }
        cVar.O();
        return true;
    }

    public final void b() {
        if (this.f) {
            int i = this.h;
            long j = o[i];
            if (i < 4) {
                this.h = i + 1;
            }
            pm.i3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        pm.r(this.n);
        pm.r(this.l);
        pm.r(this.m);
        int i = this.i;
        int i2 = this.a;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.i, true);
            this.i = -1;
        }
        if (this.k >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.k, true);
            this.k = -1;
        }
    }
}
