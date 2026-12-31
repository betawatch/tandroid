// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v92 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ga2 b;

    public /* synthetic */ v92(ga2 ga2Var, byte b) {
        this.a = b;
        this.b = ga2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final ga2 ga2Var = this.b;
        switch (b) {
            case 0:
                if (loa.d(flb.b, tLObject)) {
                    pm.h3(new w92(ga2Var, (byte) 3));
                    break;
                }
                break;
            case 1:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: y92
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        ga2 ga2Var2 = ga2Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = ga2Var2.j0;
                                ga2Var2.h0 = false;
                                if (tLObject2 != null && ga2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ga2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    wld wldVar = (wld) tLObject2;
                                    for (int i2 = 0; i2 < wldVar.chats.size(); i2++) {
                                        nb nbVar = new nb(ga2Var2.getParentActivity(), new z92(ga2Var2, b4), false, 0);
                                        iqb iqbVar = wldVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != wldVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(z, iqbVar);
                                        arrayList.add(nbVar);
                                        ga2Var2.y.addView(nbVar, g2i.o(-1, 72));
                                    }
                                    ga2Var2.p0();
                                    break;
                                }
                                break;
                            default:
                                if (loa.d(flb.b, tLObject2)) {
                                    for (int i3 = 0; i3 < ga2Var2.b0.usernames.size(); i3++) {
                                        sad sadVar = ga2Var2.b0.usernames.get(i3);
                                        if (sadVar != null && sadVar.active && !sadVar.editable) {
                                            sadVar.active = false;
                                        }
                                    }
                                }
                                ga2Var2.x0 = false;
                                pm.h3(new w92(ga2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            case 2:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: y92
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        ga2 ga2Var2 = ga2Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                ArrayList arrayList = ga2Var2.j0;
                                ga2Var2.h0 = false;
                                if (tLObject2 != null && ga2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ga2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    wld wldVar = (wld) tLObject2;
                                    for (int i2 = 0; i2 < wldVar.chats.size(); i2++) {
                                        nb nbVar = new nb(ga2Var2.getParentActivity(), new z92(ga2Var2, b4), false, 0);
                                        iqb iqbVar = wldVar.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != wldVar.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(z, iqbVar);
                                        arrayList.add(nbVar);
                                        ga2Var2.y.addView(nbVar, g2i.o(-1, 72));
                                    }
                                    ga2Var2.p0();
                                    break;
                                }
                                break;
                            default:
                                if (loa.d(flb.b, tLObject2)) {
                                    for (int i3 = 0; i3 < ga2Var2.b0.usernames.size(); i3++) {
                                        sad sadVar = ga2Var2.b0.usernames.get(i3);
                                        if (sadVar != null && sadVar.active && !sadVar.editable) {
                                            sadVar.active = false;
                                        }
                                    }
                                }
                                ga2Var2.x0 = false;
                                pm.h3(new w92(ga2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            default:
                pm.h3(new ay1(ga2Var, jxbVar, (byte) 26));
                break;
        }
    }
}
