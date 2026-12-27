// default package

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ve5 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final qd5 d;
    public final qd5 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final te5 l;
    public final te5 m;
    public final te5 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [te5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [te5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [te5] */
    public ve5(int i, String str, String str2, qd5 qd5Var, qd5 qd5Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: te5
            public final /* synthetic */ ve5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final ve5 ve5Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = ve5Var.a;
                        if (ve5Var.f) {
                            StringBuilder l = ayb.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(ve5Var.b);
                            l.append(" no answer in 45000 ms");
                            mk4.b(l.toString());
                            ve5Var.g++;
                            if (ve5Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(ve5Var.i, true);
                                ve5Var.i = -1;
                            }
                            ve5Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = ve5Var.a;
                        if (ve5Var.f && ve5Var.k < 0) {
                            final int i4 = ve5Var.j + 1;
                            ve5Var.j = i4;
                            gjd gjdVar = new gjd();
                            gjdVar.endpoint = "/api/v3/traces";
                            gjdVar.query = "msg_hash=" + Uri.encode(ve5Var.b) + "&include_actions=false";
                            ve5Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(gjdVar, new oc(b3), new jhe() { // from class: ue5
                                @Override // jhe
                                public final void a(Object obj, Object obj2) {
                                    l2c l2cVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    ve5 ve5Var2 = ve5Var;
                                    switch (b5) {
                                        case 0:
                                            crc crcVar = (crc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ve5Var2.f && ve5Var2.g == i5) {
                                                ve5Var2.i = -1;
                                                an.r(ve5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ve5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ve5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(crcVar == null ? "none" : Integer.valueOf(crcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                mk4.b(sb.toString());
                                                if (tL_error == null && crcVar != null) {
                                                    qd5 qd5Var3 = ve5Var2.d;
                                                    c cVar = qd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = qd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(crcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        kq7.w1(i6).q4(crcVar.users, false);
                                                        kq7.w1(i6).j4(crcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ve5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ve5Var2.f && ve5Var2.g == i5) {
                                                    ve5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            cqc cqcVar = (cqc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ve5Var2.b;
                                            if (ve5Var2.f && ve5Var2.j == i5) {
                                                ve5Var2.k = -1;
                                                if (cqcVar == null || (l2cVar = cqcVar.response) == null) {
                                                    StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    mk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ve5Var2.a(d6h.c(l2cVar.data));
                                                    } catch (Exception e) {
                                                        mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    te5 te5Var = ve5Var2.m;
                                                    if (ve5Var2.f) {
                                                        an.r(te5Var);
                                                        an.i3(te5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ve5Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, kq7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (ve5Var.f) {
                            final int i5 = ve5Var.g + 1;
                            ve5Var.g = i5;
                            ikd ikdVar = new ikd();
                            ikdVar.msg_hash = new ArrayList<>();
                            ikdVar.msg_hash.add(ve5Var.b);
                            an.i3(ve5Var.l, 45000L);
                            ve5Var.i = ConnectionsManager.getInstance(ve5Var.a).sendRequestTyped(ikdVar, new oc(b3), new jhe() { // from class: ue5
                                @Override // jhe
                                public final void a(Object obj, Object obj2) {
                                    l2c l2cVar;
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    ve5 ve5Var2 = ve5Var;
                                    switch (b5) {
                                        case 0:
                                            crc crcVar = (crc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ve5Var2.f && ve5Var2.g == i52) {
                                                ve5Var2.i = -1;
                                                an.r(ve5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ve5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ve5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(crcVar == null ? "none" : Integer.valueOf(crcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                mk4.b(sb.toString());
                                                if (tL_error == null && crcVar != null) {
                                                    qd5 qd5Var3 = ve5Var2.d;
                                                    c cVar = qd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = qd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(crcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        kq7.w1(i6).q4(crcVar.users, false);
                                                        kq7.w1(i6).j4(crcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ve5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ve5Var2.f && ve5Var2.g == i52) {
                                                    ve5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            cqc cqcVar = (cqc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ve5Var2.b;
                                            if (ve5Var2.f && ve5Var2.j == i52) {
                                                ve5Var2.k = -1;
                                                if (cqcVar == null || (l2cVar = cqcVar.response) == null) {
                                                    StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    mk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ve5Var2.a(d6h.c(l2cVar.data));
                                                    } catch (Exception e) {
                                                        mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    te5 te5Var = ve5Var2.m;
                                                    if (ve5Var2.f) {
                                                        an.r(te5Var);
                                                        an.i3(te5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ve5Var2.c();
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
        this.m = new Runnable(this) { // from class: te5
            public final /* synthetic */ ve5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final ve5 ve5Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = ve5Var.a;
                        if (ve5Var.f) {
                            StringBuilder l = ayb.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(ve5Var.b);
                            l.append(" no answer in 45000 ms");
                            mk4.b(l.toString());
                            ve5Var.g++;
                            if (ve5Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(ve5Var.i, true);
                                ve5Var.i = -1;
                            }
                            ve5Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = ve5Var.a;
                        if (ve5Var.f && ve5Var.k < 0) {
                            final int i4 = ve5Var.j + 1;
                            ve5Var.j = i4;
                            gjd gjdVar = new gjd();
                            gjdVar.endpoint = "/api/v3/traces";
                            gjdVar.query = "msg_hash=" + Uri.encode(ve5Var.b) + "&include_actions=false";
                            ve5Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(gjdVar, new oc(b3), new jhe() { // from class: ue5
                                @Override // jhe
                                public final void a(Object obj, Object obj2) {
                                    l2c l2cVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    ve5 ve5Var2 = ve5Var;
                                    switch (b5) {
                                        case 0:
                                            crc crcVar = (crc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ve5Var2.f && ve5Var2.g == i52) {
                                                ve5Var2.i = -1;
                                                an.r(ve5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ve5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ve5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(crcVar == null ? "none" : Integer.valueOf(crcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                mk4.b(sb.toString());
                                                if (tL_error == null && crcVar != null) {
                                                    qd5 qd5Var3 = ve5Var2.d;
                                                    c cVar = qd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = qd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(crcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        kq7.w1(i6).q4(crcVar.users, false);
                                                        kq7.w1(i6).j4(crcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ve5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ve5Var2.f && ve5Var2.g == i52) {
                                                    ve5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            cqc cqcVar = (cqc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ve5Var2.b;
                                            if (ve5Var2.f && ve5Var2.j == i52) {
                                                ve5Var2.k = -1;
                                                if (cqcVar == null || (l2cVar = cqcVar.response) == null) {
                                                    StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    mk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ve5Var2.a(d6h.c(l2cVar.data));
                                                    } catch (Exception e) {
                                                        mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    te5 te5Var = ve5Var2.m;
                                                    if (ve5Var2.f) {
                                                        an.r(te5Var);
                                                        an.i3(te5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ve5Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, kq7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (ve5Var.f) {
                            final int i5 = ve5Var.g + 1;
                            ve5Var.g = i5;
                            ikd ikdVar = new ikd();
                            ikdVar.msg_hash = new ArrayList<>();
                            ikdVar.msg_hash.add(ve5Var.b);
                            an.i3(ve5Var.l, 45000L);
                            ve5Var.i = ConnectionsManager.getInstance(ve5Var.a).sendRequestTyped(ikdVar, new oc(b3), new jhe() { // from class: ue5
                                @Override // jhe
                                public final void a(Object obj, Object obj2) {
                                    l2c l2cVar;
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    ve5 ve5Var2 = ve5Var;
                                    switch (b5) {
                                        case 0:
                                            crc crcVar = (crc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ve5Var2.f && ve5Var2.g == i52) {
                                                ve5Var2.i = -1;
                                                an.r(ve5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ve5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ve5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(crcVar == null ? "none" : Integer.valueOf(crcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                mk4.b(sb.toString());
                                                if (tL_error == null && crcVar != null) {
                                                    qd5 qd5Var3 = ve5Var2.d;
                                                    c cVar = qd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = qd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(crcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        kq7.w1(i6).q4(crcVar.users, false);
                                                        kq7.w1(i6).j4(crcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ve5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ve5Var2.f && ve5Var2.g == i52) {
                                                    ve5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            cqc cqcVar = (cqc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ve5Var2.b;
                                            if (ve5Var2.f && ve5Var2.j == i52) {
                                                ve5Var2.k = -1;
                                                if (cqcVar == null || (l2cVar = cqcVar.response) == null) {
                                                    StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    mk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ve5Var2.a(d6h.c(l2cVar.data));
                                                    } catch (Exception e) {
                                                        mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    te5 te5Var = ve5Var2.m;
                                                    if (ve5Var2.f) {
                                                        an.r(te5Var);
                                                        an.i3(te5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ve5Var2.c();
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
        this.n = new Runnable(this) { // from class: te5
            public final /* synthetic */ ve5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final ve5 ve5Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = ve5Var.a;
                        if (ve5Var.f) {
                            StringBuilder l = ayb.l(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            l.append(ve5Var.b);
                            l.append(" no answer in 45000 ms");
                            mk4.b(l.toString());
                            ve5Var.g++;
                            if (ve5Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(ve5Var.i, true);
                                ve5Var.i = -1;
                            }
                            ve5Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = ve5Var.a;
                        if (ve5Var.f && ve5Var.k < 0) {
                            final int i4 = ve5Var.j + 1;
                            ve5Var.j = i4;
                            gjd gjdVar = new gjd();
                            gjdVar.endpoint = "/api/v3/traces";
                            gjdVar.query = "msg_hash=" + Uri.encode(ve5Var.b) + "&include_actions=false";
                            ve5Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(gjdVar, new oc(b32), new jhe() { // from class: ue5
                                @Override // jhe
                                public final void a(Object obj, Object obj2) {
                                    l2c l2cVar;
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    ve5 ve5Var2 = ve5Var;
                                    switch (b5) {
                                        case 0:
                                            crc crcVar = (crc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ve5Var2.f && ve5Var2.g == i52) {
                                                ve5Var2.i = -1;
                                                an.r(ve5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ve5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ve5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(crcVar == null ? "none" : Integer.valueOf(crcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                mk4.b(sb.toString());
                                                if (tL_error == null && crcVar != null) {
                                                    qd5 qd5Var3 = ve5Var2.d;
                                                    c cVar = qd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = qd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(crcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        kq7.w1(i6).q4(crcVar.users, false);
                                                        kq7.w1(i6).j4(crcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ve5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ve5Var2.f && ve5Var2.g == i52) {
                                                    ve5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            cqc cqcVar = (cqc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ve5Var2.b;
                                            if (ve5Var2.f && ve5Var2.j == i52) {
                                                ve5Var2.k = -1;
                                                if (cqcVar == null || (l2cVar = cqcVar.response) == null) {
                                                    StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    mk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ve5Var2.a(d6h.c(l2cVar.data));
                                                    } catch (Exception e) {
                                                        mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    te5 te5Var = ve5Var2.m;
                                                    if (ve5Var2.f) {
                                                        an.r(te5Var);
                                                        an.i3(te5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ve5Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, kq7.w1(i3).x3, 0);
                            break;
                        }
                        break;
                    default:
                        if (ve5Var.f) {
                            final int i5 = ve5Var.g + 1;
                            ve5Var.g = i5;
                            ikd ikdVar = new ikd();
                            ikdVar.msg_hash = new ArrayList<>();
                            ikdVar.msg_hash.add(ve5Var.b);
                            an.i3(ve5Var.l, 45000L);
                            ve5Var.i = ConnectionsManager.getInstance(ve5Var.a).sendRequestTyped(ikdVar, new oc(b32), new jhe() { // from class: ue5
                                @Override // jhe
                                public final void a(Object obj, Object obj2) {
                                    l2c l2cVar;
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    ve5 ve5Var2 = ve5Var;
                                    switch (b5) {
                                        case 0:
                                            crc crcVar = (crc) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (ve5Var2.f && ve5Var2.g == i52) {
                                                ve5Var2.i = -1;
                                                an.r(ve5Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(ve5Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(ve5Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(crcVar == null ? "none" : Integer.valueOf(crcVar.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                mk4.b(sb.toString());
                                                if (tL_error == null && crcVar != null) {
                                                    qd5 qd5Var3 = ve5Var2.d;
                                                    c cVar = qd5Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = qd5Var3.b;
                                                    int i6 = cVar.a;
                                                    c.q(crcVar.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        kq7.w1(i6).q4(crcVar.users, false);
                                                        kq7.w1(i6).j4(crcVar.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.O();
                                                        ve5Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (ve5Var2.f && ve5Var2.g == i52) {
                                                    ve5Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            cqc cqcVar = (cqc) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = ve5Var2.b;
                                            if (ve5Var2.f && ve5Var2.j == i52) {
                                                ve5Var2.k = -1;
                                                if (cqcVar == null || (l2cVar = cqcVar.response) == null) {
                                                    StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    mk4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = ve5Var2.a(d6h.c(l2cVar.data));
                                                    } catch (Exception e) {
                                                        mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    te5 te5Var = ve5Var2.m;
                                                    if (ve5Var2.f) {
                                                        an.r(te5Var);
                                                        an.i3(te5Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    ve5Var2.c();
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
        this.d = qd5Var;
        this.e = qd5Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        me5 me5Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            mk4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            de9.r(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = g19.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        g19.A(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        mk4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        qd5 qd5Var = this.e;
        c cVar = qd5Var.a;
        TL_wallet.walletTransaction wallettransaction = qd5Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        qz6.w(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (me5Var = cVar.o) != null) {
            me5Var.i(wallettransaction);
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
            an.i3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        an.r(this.n);
        an.r(this.l);
        an.r(this.m);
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
