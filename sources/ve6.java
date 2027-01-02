// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ve6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df6 b;

    public /* synthetic */ ve6(df6 df6Var, byte b) {
        this.a = b;
        this.b = df6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                df6 df6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = df6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        cf6 cf6Var = new cf6();
                        cf6Var.a = queryFinalized.longValue(0);
                        cf6Var.b = queryFinalized.intValue(1);
                        cf6Var.c = queryFinalized.intValue(2);
                        cf6Var.d = queryFinalized.intValue(3);
                        cf6Var.f = queryFinalized.intValue(5);
                        cf6Var.e = df6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            n57 n57Var = new n57(df6Var2.currentAccount, a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            cf6Var.h = n57Var;
                            hg7.d(n57Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(cf6Var);
                        boolean y = pth.y(cf6Var.a);
                        long j = cf6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-cf6Var.a));
                            }
                        } else if (pth.D(j) && !arrayList4.contains(Long.valueOf(cf6Var.a))) {
                            arrayList4.add(Long.valueOf(cf6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        df6Var2.getMessagesStorage().T(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    df6Var2.getMessagesStorage().o0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    pm.h3(new x95((Object) df6Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList, (byte) 14));
                    break;
                }
                break;
            case 1:
                df6Var.M.clear();
                df6Var.N.b();
                df6.s();
                jq7.e().k(jq7.M4, new Object[0]);
                break;
            case 2:
                df6Var.L = 0L;
                df6Var.J.clear();
                df6Var.a.b();
                df6Var.b.clear();
                df6Var.s = null;
                df6Var.r(true);
                break;
            case 3:
                df6Var.O = Boolean.FALSE;
                try {
                    ((cfg) ((ya3) df6Var.Q).b).d();
                    df6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                df6 f = df6.f(df6Var.getAccountInstance().a);
                df6Var.getNotificationCenter().a(f, 1);
                df6Var.getNotificationCenter().a(f, 7);
                df6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = df6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    cf6 cf6Var2 = (cf6) arrayList6.get(i);
                    d9e d9eVar = new d9e();
                    d9eVar.peer = df6Var.getMessagesController().n1(cf6Var2.a);
                    d9eVar.id = cf6Var2.b;
                    j1c j1cVar = new j1c();
                    j1cVar.stopped = true;
                    j1cVar.geo_point = new i0c();
                    d9eVar.media = j1cVar;
                    df6Var.getConnectionsManager().sendRequest(d9eVar, new we6(df6Var, b2));
                }
                arrayList6.clear();
                df6Var.a.b();
                df6Var.l(null, 2);
                df6Var.r(true);
                pm.h3(new ve6(df6Var, b3));
                break;
            default:
                df6Var.a(true);
                break;
        }
    }
}
