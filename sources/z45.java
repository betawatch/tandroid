// default package

import android.net.Uri;
import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class z45 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final u35 d;
    public final u35 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public final x45 l;
    public final x45 m;
    public final x45 n;
    public int i = -1;
    public int k = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [x45] */
    /* JADX WARN: Type inference failed for: r0v2, types: [x45] */
    /* JADX WARN: Type inference failed for: r0v3, types: [x45] */
    public z45(int i, String str, String str2, u35 u35Var, u35 u35Var2) {
        final byte b = 0;
        this.l = new Runnable(this) { // from class: x45
            public final /* synthetic */ z45 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                final byte b3 = 0;
                final z45 z45Var = this.b;
                final byte b4 = 1;
                switch (b2) {
                    case 0:
                        int i2 = z45Var.a;
                        if (z45Var.f) {
                            StringBuilder m = mk9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(z45Var.b);
                            m.append(" no answer in 45000 ms");
                            fd4.b(m.toString());
                            z45Var.g++;
                            if (z45Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(z45Var.i, true);
                                z45Var.i = -1;
                            }
                            z45Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = z45Var.a;
                        if (z45Var.f && z45Var.k < 0) {
                            final int i4 = z45Var.j + 1;
                            z45Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(z45Var.b) + "&include_actions=false";
                            z45Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new lc(b3), new kfc() { // from class: y45
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i5 = i4;
                                    z45 z45Var2 = z45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (z45Var2.f && z45Var2.g == i5) {
                                                z45Var2.i = -1;
                                                hm.r(z45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                fd4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    u35 u35Var3 = z45Var2.d;
                                                    c cVar = u35Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = u35Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ye7.t1(i6).k4(wallettransactions.users, false);
                                                        ye7.t1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        z45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z45Var2.f && z45Var2.g == i5) {
                                                    z45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = z45Var2.b;
                                            if (z45Var2.f && z45Var2.j == i5) {
                                                z45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = um8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    fd4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        fd4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x45 x45Var = z45Var2.m;
                                                    if (z45Var2.f) {
                                                        hm.r(x45Var);
                                                        hm.d3(x45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z45Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, ye7.t1(i3).s3, 0);
                            break;
                        }
                        break;
                    default:
                        if (z45Var.f) {
                            final int i5 = z45Var.g + 1;
                            z45Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(z45Var.b);
                            hm.d3(z45Var.l, 45000L);
                            z45Var.i = ConnectionsManager.getInstance(z45Var.a).sendRequestTyped(gettransactionsbymsghash, new lc(b3), new kfc() { // from class: y45
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    z45 z45Var2 = z45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (z45Var2.f && z45Var2.g == i52) {
                                                z45Var2.i = -1;
                                                hm.r(z45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                fd4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    u35 u35Var3 = z45Var2.d;
                                                    c cVar = u35Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = u35Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ye7.t1(i6).k4(wallettransactions.users, false);
                                                        ye7.t1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        z45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z45Var2.f && z45Var2.g == i52) {
                                                    z45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = z45Var2.b;
                                            if (z45Var2.f && z45Var2.j == i52) {
                                                z45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = um8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    fd4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        fd4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x45 x45Var = z45Var2.m;
                                                    if (z45Var2.f) {
                                                        hm.r(x45Var);
                                                        hm.d3(x45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z45Var2.c();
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
        this.m = new Runnable(this) { // from class: x45
            public final /* synthetic */ z45 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                final byte b3 = 0;
                final z45 z45Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = z45Var.a;
                        if (z45Var.f) {
                            StringBuilder m = mk9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(z45Var.b);
                            m.append(" no answer in 45000 ms");
                            fd4.b(m.toString());
                            z45Var.g++;
                            if (z45Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(z45Var.i, true);
                                z45Var.i = -1;
                            }
                            z45Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = z45Var.a;
                        if (z45Var.f && z45Var.k < 0) {
                            final int i4 = z45Var.j + 1;
                            z45Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(z45Var.b) + "&include_actions=false";
                            z45Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new lc(b3), new kfc() { // from class: y45
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    z45 z45Var2 = z45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (z45Var2.f && z45Var2.g == i52) {
                                                z45Var2.i = -1;
                                                hm.r(z45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                fd4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    u35 u35Var3 = z45Var2.d;
                                                    c cVar = u35Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = u35Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ye7.t1(i6).k4(wallettransactions.users, false);
                                                        ye7.t1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        z45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z45Var2.f && z45Var2.g == i52) {
                                                    z45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = z45Var2.b;
                                            if (z45Var2.f && z45Var2.j == i52) {
                                                z45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = um8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    fd4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        fd4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x45 x45Var = z45Var2.m;
                                                    if (z45Var2.f) {
                                                        hm.r(x45Var);
                                                        hm.d3(x45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z45Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, ye7.t1(i3).s3, 0);
                            break;
                        }
                        break;
                    default:
                        if (z45Var.f) {
                            final int i5 = z45Var.g + 1;
                            z45Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(z45Var.b);
                            hm.d3(z45Var.l, 45000L);
                            z45Var.i = ConnectionsManager.getInstance(z45Var.a).sendRequestTyped(gettransactionsbymsghash, new lc(b3), new kfc() { // from class: y45
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b3;
                                    boolean z = false;
                                    int i52 = i5;
                                    z45 z45Var2 = z45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (z45Var2.f && z45Var2.g == i52) {
                                                z45Var2.i = -1;
                                                hm.r(z45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                fd4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    u35 u35Var3 = z45Var2.d;
                                                    c cVar = u35Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = u35Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ye7.t1(i6).k4(wallettransactions.users, false);
                                                        ye7.t1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        z45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z45Var2.f && z45Var2.g == i52) {
                                                    z45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = z45Var2.b;
                                            if (z45Var2.f && z45Var2.j == i52) {
                                                z45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = um8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    fd4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        fd4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x45 x45Var = z45Var2.m;
                                                    if (z45Var2.f) {
                                                        hm.r(x45Var);
                                                        hm.d3(x45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z45Var2.c();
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
        this.n = new Runnable(this) { // from class: x45
            public final /* synthetic */ z45 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                final byte b32 = 0;
                final z45 z45Var = this.b;
                final byte b4 = 1;
                switch (b22) {
                    case 0:
                        int i2 = z45Var.a;
                        if (z45Var.f) {
                            StringBuilder m = mk9.m(i2, "[gram-wallet-polling] account=", " msg_hash=");
                            m.append(z45Var.b);
                            m.append(" no answer in 45000 ms");
                            fd4.b(m.toString());
                            z45Var.g++;
                            if (z45Var.i >= 0) {
                                ConnectionsManager.getInstance(i2).cancelRequest(z45Var.i, true);
                                z45Var.i = -1;
                            }
                            z45Var.b();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = z45Var.a;
                        if (z45Var.f && z45Var.k < 0) {
                            final int i4 = z45Var.j + 1;
                            z45Var.j = i4;
                            TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                            performapirequest.endpoint = "/api/v3/traces";
                            performapirequest.query = "msg_hash=" + Uri.encode(z45Var.b) + "&include_actions=false";
                            z45Var.k = ConnectionsManager.getInstance(i3).sendRequestTyped(performapirequest, new lc(b32), new kfc() { // from class: y45
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    int i52 = i4;
                                    z45 z45Var2 = z45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (z45Var2.f && z45Var2.g == i52) {
                                                z45Var2.i = -1;
                                                hm.r(z45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                fd4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    u35 u35Var3 = z45Var2.d;
                                                    c cVar = u35Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = u35Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ye7.t1(i6).k4(wallettransactions.users, false);
                                                        ye7.t1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        z45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z45Var2.f && z45Var2.g == i52) {
                                                    z45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = z45Var2.b;
                                            if (z45Var2.f && z45Var2.j == i52) {
                                                z45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = um8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    fd4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        fd4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x45 x45Var = z45Var2.m;
                                                    if (z45Var2.f) {
                                                        hm.r(x45Var);
                                                        hm.d3(x45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z45Var2.c();
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }, ye7.t1(i3).s3, 0);
                            break;
                        }
                        break;
                    default:
                        if (z45Var.f) {
                            final int i5 = z45Var.g + 1;
                            z45Var.g = i5;
                            TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                            gettransactionsbymsghash.msg_hash.add(z45Var.b);
                            hm.d3(z45Var.l, 45000L);
                            z45Var.i = ConnectionsManager.getInstance(z45Var.a).sendRequestTyped(gettransactionsbymsghash, new lc(b32), new kfc() { // from class: y45
                                @Override // kfc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b32;
                                    boolean z = false;
                                    int i52 = i5;
                                    z45 z45Var2 = z45Var;
                                    switch (b5) {
                                        case 0:
                                            TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                            if (z45Var2.f && z45Var2.g == i52) {
                                                z45Var2.i = -1;
                                                hm.r(z45Var2.l);
                                                StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                                sb.append(z45Var2.a);
                                                sb.append(" msg_hash=");
                                                sb.append(z45Var2.b);
                                                sb.append(" transactions=");
                                                sb.append(wallettransactions == null ? "none" : Integer.valueOf(wallettransactions.transactions.size()));
                                                sb.append(" errorCode=");
                                                sb.append(tL_error != null ? Integer.valueOf(tL_error.code) : "none");
                                                fd4.b(sb.toString());
                                                if (tL_error == null && wallettransactions != null) {
                                                    u35 u35Var3 = z45Var2.d;
                                                    c cVar = u35Var3.a;
                                                    TL_wallet.walletTransaction wallettransaction = u35Var3.b;
                                                    int i6 = cVar.a;
                                                    c.o(wallettransactions.transactions);
                                                    Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                    if (it.hasNext()) {
                                                        TL_wallet.walletTransaction next = it.next();
                                                        ye7.t1(i6).k4(wallettransactions.users, false);
                                                        ye7.t1(i6).d4(wallettransactions.chats, false);
                                                        cVar.c(wallettransaction, next);
                                                        cVar.J();
                                                        z45Var2.c();
                                                        break;
                                                    }
                                                }
                                                if (z45Var2.f && z45Var2.g == i52) {
                                                    z45Var2.b();
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                            String str3 = z45Var2.b;
                                            if (z45Var2.f && z45Var2.j == i52) {
                                                z45Var2.k = -1;
                                                if (apiresponse == null || apiresponse.response == null) {
                                                    StringBuilder p = um8.p("[gram-wallet-polling] chain: msg_hash=", str3, " errorCode=");
                                                    p.append(tL_error2 != null ? Integer.valueOf(tL_error2.code) : "none");
                                                    fd4.b(p.toString());
                                                } else {
                                                    try {
                                                        z = z45Var2.a(new JSONObject(apiresponse.response.data));
                                                    } catch (Exception e) {
                                                        fd4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str3, e);
                                                    }
                                                }
                                                if (!z) {
                                                    x45 x45Var = z45Var2.m;
                                                    if (z45Var2.f) {
                                                        hm.r(x45Var);
                                                        hm.d3(x45Var, 10000L);
                                                        break;
                                                    }
                                                } else {
                                                    z45Var2.c();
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
        this.d = u35Var;
        this.e = u35Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        q45 q45Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        JSONObject optJSONObject2 = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
        String str = this.b;
        if (optJSONObject2 == null) {
            fd4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = um8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject2.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            mk9.s(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = um8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject2.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject2.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        um8.z(", wallet tx id=", str2, " in_msg=", p2);
        p2.append(optJSONObject7 == null ? "none" : optJSONObject7.optString("hash"));
        p2.append(" success=");
        p2.append(z2);
        fd4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString2)) {
            return false;
        }
        u35 u35Var = this.e;
        c cVar = u35Var.a;
        TL_wallet.walletTransaction wallettransaction = u35Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        ow6.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.P(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString2);
        if (wallettransaction.nft != null && (q45Var = cVar.o) != null) {
            q45Var.h(wallettransaction);
            cVar.o.d();
        }
        cVar.J();
        return true;
    }

    public final void b() {
        if (this.f) {
            int i = this.h;
            long j = o[i];
            if (i < 4) {
                this.h = i + 1;
            }
            hm.d3(this.n, j);
        }
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        hm.r(this.n);
        hm.r(this.l);
        hm.r(this.m);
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
