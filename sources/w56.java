// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w56 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ w56(Object obj, Object obj2, Object obj3, int i, String str, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                qh7 qh7Var = (qh7) obj3;
                p11 p11Var = (p11) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.C1;
                TLRPC.User X1 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : qh7Var.X1(l);
                int i = this.b;
                if (X1 != null && !ijc.D(X1)) {
                    launchActivity.X(i, X1, this.c, p11Var);
                    break;
                } else {
                    if (p11Var != null) {
                        p11Var.b();
                    }
                    if (X1 == null) {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            pvb.x(null, 2131747813, h41.b0(Q), null);
                            break;
                        }
                    } else {
                        launchActivity.m0(i, X1.id, null);
                        break;
                    }
                }
                break;
            default:
                Context context = (Context) obj3;
                nvb nvbVar = (nvb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new vya(context, nvbVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
