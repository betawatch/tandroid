// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class z0b implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ z0b(c3b c3bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                final uk ukVar = (uk) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = ukVar.q();
                f7e f7eVar = new f7e();
                final c3b c3bVar = this.b;
                f7eVar.stargift = c3bVar.t1();
                f7eVar.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(c3bVar.a);
                final byte b = 1;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(f7eVar, new RequestDelegate() { // from class: xza
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b2 = 0;
                        switch (b) {
                            case 0:
                                boolean z = tLObject instanceof ezc;
                                final c3b c3bVar2 = c3bVar;
                                final Runnable runnable2 = runnable;
                                if (!z) {
                                    if (tL_error != null) {
                                        nm.h3(new Runnable() { // from class: f0b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                c3b c3bVar3 = c3bVar2;
                                                switch (b3) {
                                                    case 0:
                                                        c3bVar3.i().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        c3bVar3.i().g0(tL_error2, false);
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
                                    gj7.w1(c3bVar2.a).f4((ezc) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final uk ukVar2 = ukVar;
                                    nm.h3(new Runnable() { // from class: e0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            vk vkVar = vk.a;
                                            vk vkVar2 = vk.b;
                                            Runnable runnable3 = runnable2;
                                            uk ukVar3 = ukVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            c3b c3bVar3 = c3bVar2;
                                            switch (b4) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = ukVar3.a == vkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(ukVar3.e(vkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ukVar3.e(vkVar2).q());
                                                    c3bVar3.Z1.setResellPrice(ukVar3);
                                                    h29 h29Var = c3bVar3.o3;
                                                    if (h29Var != null) {
                                                        h29Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    tL_starGiftUnique3.resale_ton_only = ukVar3.a == vkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(ukVar3.e(vkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ukVar3.e(vkVar2).q());
                                                    c3bVar3.Z1.setResellPrice(ukVar3);
                                                    h29 h29Var2 = c3bVar3.o3;
                                                    if (h29Var2 != null) {
                                                        h29Var2.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    c3bVar3.i().Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131749899, c3bVar3.r1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof ezc;
                                final c3b c3bVar3 = c3bVar;
                                final Runnable runnable3 = runnable;
                                if (!z2) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            nm.h3(new Runnable() { // from class: f0b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    c3b c3bVar32 = c3bVar3;
                                                    switch (b32) {
                                                        case 0:
                                                            c3bVar32.i().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            c3bVar32.i().g0(tL_error2, false);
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
                                            nm.h3(new eoa(c3bVar3, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 2));
                                            break;
                                        }
                                    }
                                } else {
                                    gj7.w1(c3bVar3.a).f4((ezc) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final uk ukVar3 = ukVar;
                                    nm.h3(new Runnable() { // from class: e0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            vk vkVar = vk.a;
                                            vk vkVar2 = vk.b;
                                            Runnable runnable32 = runnable3;
                                            uk ukVar32 = ukVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            c3b c3bVar32 = c3bVar3;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ukVar32.a == vkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    c3bVar32.Z1.setResellPrice(ukVar32);
                                                    h29 h29Var = c3bVar32.o3;
                                                    if (h29Var != null) {
                                                        h29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ukVar32.a == vkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    c3bVar32.Z1.setResellPrice(ukVar32);
                                                    h29 h29Var2 = c3bVar32.o3;
                                                    if (h29Var2 != null) {
                                                        h29Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    c3bVar32.i().Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131749899, c3bVar32.r1())).j();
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
                d8f d8fVar = (d8f) obj;
                Boolean bool = (Boolean) obj2;
                c3b c3bVar2 = this.b;
                ml9 ml9Var = c3bVar2.X2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (ml9Var == null) {
                    ml9 ml9Var2 = new ml9(c3bVar2.a, tL_starGiftUnique2.gift_id);
                    c3bVar2.X2 = ml9Var2;
                    ml9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    z1b[] z1bVarArr = c3bVar2.Z1.Q.n;
                    if (i >= z1bVarArr.length) {
                        nl9 nl9Var = new nl9(c3bVar2.getContext(), tL_starGiftUnique2.title, c3bVar2.X2);
                        nl9Var.e2.addAll(hashSet);
                        nl9Var.g2.O(true);
                        nl9Var.f2 = bool.booleanValue();
                        nl9Var.Y1.set(nm.X2(ki6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        nl9Var.c2 = new z72(d8fVar, (byte) 4);
                        nl9Var.d2 = new qp1(c3bVar2, d8fVar, (byte) 2);
                        nl9Var.a2 = new sza(c3bVar2, (byte) 1);
                        nl9Var.b2 = new lza(c3bVar2, (byte) 5);
                        nl9Var.show();
                        break;
                    } else {
                        TL_stars.StarGift starGift = z1bVarArr[i].r;
                        if ((starGift != null ? starGift : null) != null) {
                            if (starGift == null) {
                                starGift = null;
                            }
                            hashSet.add(Long.valueOf(starGift.id));
                        }
                        i++;
                    }
                }
            default:
                final uk ukVar2 = (uk) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = ukVar2.q();
                f7e f7eVar2 = new f7e();
                final c3b c3bVar3 = this.b;
                f7eVar2.stargift = c3bVar3.t1();
                f7eVar2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(c3bVar3.a);
                final byte b2 = 0;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(f7eVar2, new RequestDelegate() { // from class: xza
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        final byte b22 = 0;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject instanceof ezc;
                                final c3b c3bVar22 = c3bVar3;
                                final Runnable runnable22 = runnable2;
                                if (!z) {
                                    if (tL_error != null) {
                                        nm.h3(new Runnable() { // from class: f0b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                c3b c3bVar32 = c3bVar22;
                                                switch (b32) {
                                                    case 0:
                                                        c3bVar32.i().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        c3bVar32.i().g0(tL_error2, false);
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
                                    gj7.w1(c3bVar22.a).f4((ezc) tLObject, false);
                                    final byte b3 = 0;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final uk ukVar22 = ukVar2;
                                    nm.h3(new Runnable() { // from class: e0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b3;
                                            vk vkVar = vk.a;
                                            vk vkVar2 = vk.b;
                                            Runnable runnable32 = runnable22;
                                            uk ukVar32 = ukVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            c3b c3bVar32 = c3bVar22;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ukVar32.a == vkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    c3bVar32.Z1.setResellPrice(ukVar32);
                                                    h29 h29Var = c3bVar32.o3;
                                                    if (h29Var != null) {
                                                        h29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    tL_starGiftUnique32.resale_ton_only = ukVar32.a == vkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    c3bVar32.Z1.setResellPrice(ukVar32);
                                                    h29 h29Var2 = c3bVar32.o3;
                                                    if (h29Var2 != null) {
                                                        h29Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    c3bVar32.i().Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131749899, c3bVar32.r1())).j();
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                }
                                break;
                            default:
                                boolean z2 = tLObject instanceof ezc;
                                final c3b c3bVar32 = c3bVar3;
                                final Runnable runnable3 = runnable2;
                                if (!z2) {
                                    if (tL_error != null) {
                                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                            final byte b4 = 1;
                                            nm.h3(new Runnable() { // from class: f0b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b4;
                                                    Runnable runnable32 = runnable3;
                                                    TLRPC.TL_error tL_error2 = tL_error;
                                                    c3b c3bVar322 = c3bVar32;
                                                    switch (b32) {
                                                        case 0:
                                                            c3bVar322.i().g0(tL_error2, false);
                                                            if (runnable32 != null) {
                                                                runnable32.run();
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            c3bVar322.i().g0(tL_error2, false);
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
                                            nm.h3(new eoa(c3bVar32, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 2));
                                            break;
                                        }
                                    }
                                } else {
                                    gj7.w1(c3bVar32.a).f4((ezc) tLObject, false);
                                    final byte b5 = 1;
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final uk ukVar3 = ukVar2;
                                    nm.h3(new Runnable() { // from class: e0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            vk vkVar = vk.a;
                                            vk vkVar2 = vk.b;
                                            Runnable runnable32 = runnable3;
                                            uk ukVar32 = ukVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            c3b c3bVar322 = c3bVar32;
                                            switch (b42) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = ukVar32.a == vkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    c3bVar322.Z1.setResellPrice(ukVar32);
                                                    h29 h29Var = c3bVar322.o3;
                                                    if (h29Var != null) {
                                                        h29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    tL_starGiftUnique322.resale_ton_only = ukVar32.a == vkVar2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    c3bVar322.Z1.setResellPrice(ukVar32);
                                                    h29 h29Var2 = c3bVar322.o3;
                                                    if (h29Var2 != null) {
                                                        h29Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    c3bVar322.i().Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131749899, c3bVar322.r1())).j();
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
        }
    }
}
