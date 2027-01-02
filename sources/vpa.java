// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vpa implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ kxc c;

    public /* synthetic */ vpa(bta btaVar, kxc kxcVar, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = kxcVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                final wk wkVar = (wk) obj;
                final Runnable runnable = (Runnable) obj2;
                ayc q = wkVar.q();
                lje ljeVar = new lje();
                final bta btaVar = this.b;
                ljeVar.stargift = btaVar.u1();
                ljeVar.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(btaVar.a);
                final byte b = 0;
                final kxc kxcVar = this.c;
                connectionsManager.sendRequest(ljeVar, new RequestDelegate() { // from class: gqa
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final bvb bvbVar) {
                        final byte b2 = 0;
                        switch (b) {
                            case 0:
                                boolean z = tLObject instanceof k8d;
                                final bta btaVar2 = btaVar;
                                final Runnable runnable2 = runnable;
                                if (!z) {
                                    if (bvbVar != null) {
                                        pm.h3(new Runnable() { // from class: tqa
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                Runnable runnable3 = runnable2;
                                                bvb bvbVar2 = bvbVar;
                                                bta btaVar3 = btaVar2;
                                                switch (b3) {
                                                    case 0:
                                                        btaVar3.j().f0(bvbVar2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        btaVar3.j().f0(bvbVar2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                } else {
                                    rd7.w1(btaVar2.a).d4((k8d) tLObject, false);
                                    final byte b3 = 0;
                                    final kxc kxcVar2 = kxcVar;
                                    final wk wkVar2 = wkVar;
                                    pm.h3(new Runnable() { // from class: sqa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            xk xkVar = xk.a;
                                            xk xkVar2 = xk.b;
                                            Runnable runnable3 = runnable2;
                                            wk wkVar3 = wkVar2;
                                            kxc kxcVar3 = kxcVar2;
                                            bta btaVar3 = btaVar2;
                                            switch (b4) {
                                                case 0:
                                                    kxcVar3.resale_ton_only = wkVar3.a == xkVar2;
                                                    ArrayList<ayc> arrayList = new ArrayList<>();
                                                    kxcVar3.resell_amount = arrayList;
                                                    arrayList.add(wkVar3.e(xkVar).q());
                                                    kxcVar3.resell_amount.add(wkVar3.e(xkVar2).q());
                                                    btaVar3.Z1.setResellPrice(wkVar3);
                                                    kv8 kv8Var = btaVar3.o3;
                                                    if (kv8Var != null) {
                                                        kv8Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    kxcVar3.resale_ton_only = wkVar3.a == xkVar2;
                                                    ArrayList<ayc> arrayList2 = new ArrayList<>();
                                                    kxcVar3.resell_amount = arrayList2;
                                                    arrayList2.add(wkVar3.e(xkVar).q());
                                                    kxcVar3.resell_amount.add(wkVar3.e(xkVar2).q());
                                                    btaVar3.Z1.setResellPrice(wkVar3);
                                                    kv8 kv8Var2 = btaVar3.o3;
                                                    if (kv8Var2 != null) {
                                                        kv8Var2.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    btaVar3.j().Q(R.raw.contact_check, 36, md6.a0(null, null, 2131749899, btaVar3.s1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof k8d;
                                final bta btaVar3 = btaVar;
                                final Runnable runnable3 = runnable;
                                if (!z2) {
                                    if (bvbVar != null) {
                                        if (!bvbVar.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            pm.h3(new Runnable() { // from class: tqa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    bvb bvbVar2 = bvbVar;
                                                    bta btaVar32 = btaVar3;
                                                    switch (b32) {
                                                        case 0:
                                                            btaVar32.j().f0(bvbVar2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            btaVar32.j().f0(bvbVar2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            break;
                                        } else {
                                            pm.h3(new ft9(btaVar3, Long.parseLong(bvbVar.text.substring(26)), runnable3, (byte) 3));
                                            break;
                                        }
                                    }
                                } else {
                                    rd7.w1(btaVar3.a).d4((k8d) tLObject, false);
                                    final byte b5 = 1;
                                    final kxc kxcVar3 = kxcVar;
                                    final wk wkVar3 = wkVar;
                                    pm.h3(new Runnable() { // from class: sqa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            xk xkVar = xk.a;
                                            xk xkVar2 = xk.b;
                                            Runnable runnable32 = runnable3;
                                            wk wkVar32 = wkVar3;
                                            kxc kxcVar32 = kxcVar3;
                                            bta btaVar32 = btaVar3;
                                            switch (b42) {
                                                case 0:
                                                    kxcVar32.resale_ton_only = wkVar32.a == xkVar2;
                                                    ArrayList<ayc> arrayList = new ArrayList<>();
                                                    kxcVar32.resell_amount = arrayList;
                                                    arrayList.add(wkVar32.e(xkVar).q());
                                                    kxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    btaVar32.Z1.setResellPrice(wkVar32);
                                                    kv8 kv8Var = btaVar32.o3;
                                                    if (kv8Var != null) {
                                                        kv8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    kxcVar32.resale_ton_only = wkVar32.a == xkVar2;
                                                    ArrayList<ayc> arrayList2 = new ArrayList<>();
                                                    kxcVar32.resell_amount = arrayList2;
                                                    arrayList2.add(wkVar32.e(xkVar).q());
                                                    kxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    btaVar32.Z1.setResellPrice(wkVar32);
                                                    kv8 kv8Var2 = btaVar32.o3;
                                                    if (kv8Var2 != null) {
                                                        kv8Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    btaVar32.j().Q(R.raw.contact_check, 36, md6.a0(null, null, 2131749899, btaVar32.s1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final wk wkVar2 = (wk) obj;
                final Runnable runnable2 = (Runnable) obj2;
                ayc q2 = wkVar2.q();
                lje ljeVar2 = new lje();
                final bta btaVar2 = this.b;
                ljeVar2.stargift = btaVar2.u1();
                ljeVar2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(btaVar2.a);
                final byte b2 = 1;
                final kxc kxcVar2 = this.c;
                connectionsManager2.sendRequest(ljeVar2, new RequestDelegate() { // from class: gqa
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final bvb bvbVar) {
                        final byte b22 = 0;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject instanceof k8d;
                                final bta btaVar22 = btaVar2;
                                final Runnable runnable22 = runnable2;
                                if (!z) {
                                    if (bvbVar != null) {
                                        pm.h3(new Runnable() { // from class: tqa
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                Runnable runnable32 = runnable22;
                                                bvb bvbVar2 = bvbVar;
                                                bta btaVar32 = btaVar22;
                                                switch (b32) {
                                                    case 0:
                                                        btaVar32.j().f0(bvbVar2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        btaVar32.j().f0(bvbVar2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                } else {
                                    rd7.w1(btaVar22.a).d4((k8d) tLObject, false);
                                    final byte b3 = 0;
                                    final kxc kxcVar22 = kxcVar2;
                                    final wk wkVar22 = wkVar2;
                                    pm.h3(new Runnable() { // from class: sqa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b3;
                                            xk xkVar = xk.a;
                                            xk xkVar2 = xk.b;
                                            Runnable runnable32 = runnable22;
                                            wk wkVar32 = wkVar22;
                                            kxc kxcVar32 = kxcVar22;
                                            bta btaVar32 = btaVar22;
                                            switch (b42) {
                                                case 0:
                                                    kxcVar32.resale_ton_only = wkVar32.a == xkVar2;
                                                    ArrayList<ayc> arrayList = new ArrayList<>();
                                                    kxcVar32.resell_amount = arrayList;
                                                    arrayList.add(wkVar32.e(xkVar).q());
                                                    kxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    btaVar32.Z1.setResellPrice(wkVar32);
                                                    kv8 kv8Var = btaVar32.o3;
                                                    if (kv8Var != null) {
                                                        kv8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    kxcVar32.resale_ton_only = wkVar32.a == xkVar2;
                                                    ArrayList<ayc> arrayList2 = new ArrayList<>();
                                                    kxcVar32.resell_amount = arrayList2;
                                                    arrayList2.add(wkVar32.e(xkVar).q());
                                                    kxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    btaVar32.Z1.setResellPrice(wkVar32);
                                                    kv8 kv8Var2 = btaVar32.o3;
                                                    if (kv8Var2 != null) {
                                                        kv8Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    btaVar32.j().Q(R.raw.contact_check, 36, md6.a0(null, null, 2131749899, btaVar32.s1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof k8d;
                                final bta btaVar3 = btaVar2;
                                final Runnable runnable3 = runnable2;
                                if (!z2) {
                                    if (bvbVar != null) {
                                        if (!bvbVar.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            pm.h3(new Runnable() { // from class: tqa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    bvb bvbVar2 = bvbVar;
                                                    bta btaVar32 = btaVar3;
                                                    switch (b32) {
                                                        case 0:
                                                            btaVar32.j().f0(bvbVar2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            btaVar32.j().f0(bvbVar2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            break;
                                        } else {
                                            pm.h3(new ft9(btaVar3, Long.parseLong(bvbVar.text.substring(26)), runnable3, (byte) 3));
                                            break;
                                        }
                                    }
                                } else {
                                    rd7.w1(btaVar3.a).d4((k8d) tLObject, false);
                                    final byte b5 = 1;
                                    final kxc kxcVar3 = kxcVar2;
                                    final wk wkVar3 = wkVar2;
                                    pm.h3(new Runnable() { // from class: sqa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            xk xkVar = xk.a;
                                            xk xkVar2 = xk.b;
                                            Runnable runnable32 = runnable3;
                                            wk wkVar32 = wkVar3;
                                            kxc kxcVar32 = kxcVar3;
                                            bta btaVar32 = btaVar3;
                                            switch (b42) {
                                                case 0:
                                                    kxcVar32.resale_ton_only = wkVar32.a == xkVar2;
                                                    ArrayList<ayc> arrayList = new ArrayList<>();
                                                    kxcVar32.resell_amount = arrayList;
                                                    arrayList.add(wkVar32.e(xkVar).q());
                                                    kxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    btaVar32.Z1.setResellPrice(wkVar32);
                                                    kv8 kv8Var = btaVar32.o3;
                                                    if (kv8Var != null) {
                                                        kv8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    kxcVar32.resale_ton_only = wkVar32.a == xkVar2;
                                                    ArrayList<ayc> arrayList2 = new ArrayList<>();
                                                    kxcVar32.resell_amount = arrayList2;
                                                    arrayList2.add(wkVar32.e(xkVar).q());
                                                    kxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    btaVar32.Z1.setResellPrice(wkVar32);
                                                    kv8 kv8Var2 = btaVar32.o3;
                                                    if (kv8Var2 != null) {
                                                        kv8Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    btaVar32.j().Q(R.raw.contact_check, 36, md6.a0(null, null, 2131749899, btaVar32.s1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                xjf xjfVar = (xjf) obj;
                Boolean bool = (Boolean) obj2;
                bta btaVar3 = this.b;
                xd9 xd9Var = btaVar3.X2;
                kxc kxcVar3 = this.c;
                if (xd9Var == null) {
                    xd9 xd9Var2 = new xd9(btaVar3.a, kxcVar3.gift_id);
                    btaVar3.X2 = xd9Var2;
                    xd9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    bsa[] bsaVarArr = btaVar3.Z1.Q.n;
                    if (i >= bsaVarArr.length) {
                        yd9 yd9Var = new yd9(btaVar3.getContext(), kxcVar3.title, btaVar3.X2);
                        yd9Var.e2.addAll(hashSet);
                        yd9Var.g2.O(true);
                        yd9Var.f2 = bool.booleanValue();
                        yd9Var.Y1.set(pm.X2(md6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        yd9Var.c2 = new h62(xjfVar, (byte) 4);
                        yd9Var.d2 = new uo1(btaVar3, xjfVar, (byte) 2);
                        yd9Var.a2 = new cqa(btaVar3, (byte) 0);
                        yd9Var.b2 = new opa(btaVar3, (byte) 2);
                        yd9Var.show();
                        break;
                    } else {
                        cwc cwcVar = bsaVarArr[i].r;
                        if ((cwcVar != null ? cwcVar : null) != null) {
                            if (cwcVar == null) {
                                cwcVar = null;
                            }
                            hashSet.add(Long.valueOf(cwcVar.id));
                        }
                        i++;
                    }
                }
        }
    }
}
