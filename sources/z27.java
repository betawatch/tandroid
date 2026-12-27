// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class z27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;
    public final /* synthetic */ long c;

    public /* synthetic */ z27(c57 c57Var, long j, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        c57 c57Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                dv6 dv6Var = c57Var.C1;
                ArrayList arrayList = (ArrayList) dv6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i2);
                        int i3 = c57Var.currentAccount;
                        ls7 a = ls7.a(j, hh7.i2(i3, message, xg2.b0(i3, j), false));
                        c57Var.D1.remove(a);
                        c57Var.getNotificationCenter().k(72, null, a);
                    }
                }
                dv6Var.l(j);
                break;
            case 1:
                c57 c57Var2 = this.b;
                ArrayList[] arrayListArr = c57Var2.y0;
                arrayListArr[0].remove(Long.valueOf(j));
                c57Var2.z0[0].remove(Long.valueOf(j));
                long[] jArr = c57Var2.t0;
                ArrayList[] arrayListArr2 = c57Var2.w0;
                jArr[0] = c57Var2.r(arrayListArr2[0], false);
                c57Var2.getNotificationCenter().k(65, new Object[0]);
                c57Var2.L1(false, arrayListArr2[0], arrayListArr[0], c57Var2.u0[0], jArr[0], c57Var2.v0);
                break;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final c57 c57Var3 = this.b;
                c57Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = c57Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && c57Var3.getUserConfig().H != 0) {
                        d = i - c57Var3.getUserConfig().H;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                final double d2 = d;
                an.h3(new Runnable() { // from class: x27
                    @Override // java.lang.Runnable
                    public final void run() {
                        c57 c57Var4;
                        long j3;
                        l8c l8cVar;
                        int i5 = 0;
                        while (true) {
                            c57Var4 = c57.this;
                            int size = c57Var4.m1.size();
                            j3 = j2;
                            if (i5 >= size) {
                                l8cVar = null;
                                break;
                            }
                            l8cVar = (l8c) c57Var4.m1.get(i5);
                            if (l8cVar.peer.user_id == j3) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        if (l8cVar == null) {
                            l8cVar = new l8c();
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            l8cVar.peer = tL_peerUser;
                            tL_peerUser.user_id = j3;
                            c57Var4.m1.add(l8cVar);
                        }
                        l8cVar.rating = Math.exp(d2 / c57Var4.getMessagesController().X2) + l8cVar.rating;
                        Collections.sort(c57Var4.m1, new am6((byte) 7));
                        c57Var4.getMessagesStorage().a.b(new q37(c57Var4, j3, 0, l8cVar.rating));
                        c57Var4.getNotificationCenter().k(q28.U0, new Object[0]);
                    }
                });
                break;
            default:
                c57Var.t1.l(j);
                break;
        }
    }
}
