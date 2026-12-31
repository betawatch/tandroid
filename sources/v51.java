// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v51 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x51 b;

    public /* synthetic */ v51(x51 x51Var, byte b) {
        this.a = b;
        this.b = x51Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final x51 x51Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                pm.h3(new Runnable() { // from class: u51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        x51 x51Var2 = x51Var;
                        switch (b3) {
                            case 0:
                                int i = x51Var2.a;
                                if (tLObject2 instanceof lnb) {
                                    lnb lnbVar = (lnb) tLObject2;
                                    x51Var2.b.add(lnbVar);
                                    ws7.f(i).k(128, new Object[0]);
                                    ws7.f(i).k(ws7.M1, lnbVar);
                                    x51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = x51Var2.b;
                                int i2 = x51Var2.a;
                                if (tLObject2 instanceof wdd) {
                                    wdd wddVar = (wdd) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(wddVar.links);
                                    gg7.w1(i2).o4(wddVar.users, false);
                                    gg7.w1(i2).h4(wddVar.chats, false);
                                    wi7.c0(i2).s1(wddVar.users, wddVar.chats, true, true);
                                    ws7.f(i2).k(128, new Object[0]);
                                    x51Var2.f();
                                } else {
                                    qe4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                x51Var2.c = false;
                                x51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: u51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        x51 x51Var2 = x51Var;
                        switch (b32) {
                            case 0:
                                int i = x51Var2.a;
                                if (tLObject2 instanceof lnb) {
                                    lnb lnbVar = (lnb) tLObject2;
                                    x51Var2.b.add(lnbVar);
                                    ws7.f(i).k(128, new Object[0]);
                                    ws7.f(i).k(ws7.M1, lnbVar);
                                    x51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = x51Var2.b;
                                int i2 = x51Var2.a;
                                if (tLObject2 instanceof wdd) {
                                    wdd wddVar = (wdd) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(wddVar.links);
                                    gg7.w1(i2).o4(wddVar.users, false);
                                    gg7.w1(i2).h4(wddVar.chats, false);
                                    wi7.c0(i2).s1(wddVar.users, wddVar.chats, true, true);
                                    ws7.f(i2).k(128, new Object[0]);
                                    x51Var2.f();
                                } else {
                                    qe4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                x51Var2.c = false;
                                x51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
