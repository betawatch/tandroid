// default package

import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class y45 implements Runnable {
    public final /* synthetic */ xjf H;
    public final /* synthetic */ d85 I;
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ xjf d;
    public final /* synthetic */ bvd e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String h;
    public final /* synthetic */ byte[] n;
    public final /* synthetic */ long r;
    public final /* synthetic */ x55 s;
    public final /* synthetic */ d85 w;
    public final /* synthetic */ w8d x;
    public final /* synthetic */ String y;

    public /* synthetic */ y45(c cVar, String str, xjf xjfVar, bvd bvdVar, String str2, String str3, byte[] bArr, long j, x55 x55Var, d85 d85Var, w8d w8dVar, String str4, xjf xjfVar2, d85 d85Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = xjfVar;
        this.e = bvdVar;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = x55Var;
        this.w = d85Var;
        this.x = w8dVar;
        this.y = str4;
        this.H = xjfVar2;
        this.I = d85Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                xjf xjfVar = this.d;
                y45 y45Var = new y45(cVar, str, xjfVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T != null) {
                        th0 th0Var = new th0();
                        th0Var.a = true;
                        boolean[] zArr = {false};
                        o55 o55Var = new o55(zArr, xjfVar);
                        o55Var.Z = new of4(zArr, y45Var, (byte) 29);
                        T.showAsSheet(o55Var, th0Var);
                        break;
                    } else {
                        xjfVar.a("PASSCODE_FAILED");
                        break;
                    }
                } else {
                    y45Var.run();
                    break;
                }
                break;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.V(sb.toString());
                final c cVar2 = this.b;
                final xjf xjfVar2 = this.d;
                final bvd bvdVar = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final x55 x55Var = this.s;
                final d85 d85Var = this.w;
                final w8d w8dVar = this.x;
                final String str5 = this.y;
                final xjf xjfVar3 = this.H;
                final d85 d85Var2 = this.I;
                cVar2.H(false, true, true, new qjf() { // from class: b55
                    /* JADX WARN: Removed duplicated region for block: B:103:0x0305  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x013a  */
                    /* JADX WARN: Removed duplicated region for block: B:69:0x0218  */
                    /* JADX WARN: Removed duplicated region for block: B:72:0x0236  */
                    /* JADX WARN: Removed duplicated region for block: B:77:0x0303  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x0311  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x031c  */
                    /* JADX WARN: Removed duplicated region for block: B:87:0x032a  */
                    /* JADX WARN: Removed duplicated region for block: B:90:0x034c  */
                    /* JADX WARN: Removed duplicated region for block: B:96:0x037a  */
                    @Override // qjf
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj, Object obj2) {
                        bvd bvdVar2;
                        b bVar;
                        bvd bvdVar3;
                        b bVar2;
                        x55 x55Var2;
                        n57 n57Var;
                        xjf xjfVar4;
                        c8d c8dVar;
                        String str6;
                        c8d c8dVar2;
                        byte[] bArr2;
                        String textCommentFromBody;
                        int i;
                        String str7;
                        long j2;
                        z55 z55Var = (z55) obj;
                        String str8 = (String) obj2;
                        c cVar3 = c.this;
                        int i2 = cVar3.a;
                        xjf xjfVar5 = xjfVar2;
                        if (str8 != null) {
                            xjfVar5.a(str8);
                            return;
                        }
                        if (z55Var == null) {
                            xjfVar5.a("NULL_ERROR");
                            return;
                        }
                        if (cVar3.b == null) {
                            xjfVar5.a("NULL_ENGINE");
                            return;
                        }
                        bvd bvdVar4 = bvdVar;
                        if (bvdVar4 != null) {
                            if (!c.b(str3, cVar3.A())) {
                                xjfVar5.a("WALLET_CHANGED");
                                return;
                            }
                        }
                        b J = cVar3.J();
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.incoming = false;
                        wallettransaction.pending = true;
                        String str9 = str4;
                        wallettransaction.comment = str9;
                        wallettransaction.comment_encrypted = false;
                        byte[] bArr3 = bArr;
                        wallettransaction.comment_encrypted_preparing = (bvdVar4 != null || bArr3 == null || TextUtils.isEmpty(str9)) ? false : true;
                        wallettransaction.date = ConnectionsManager.getInstance(i2).getCurrentTime();
                        long j3 = j;
                        wallettransaction.amount = j3;
                        wallettransaction.nft = bvdVar4;
                        x55 x55Var3 = x55Var;
                        String str10 = str2;
                        d85 d85Var3 = d85Var;
                        w8d w8dVar2 = w8dVar;
                        if (x55Var3 != null) {
                            if (x55Var3.h != null) {
                                kcd kcdVar = new kcd();
                                tbd tbdVar = x55Var3.h;
                                kcdVar.action = tbdVar;
                                kcdVar.address = xw7.a(tbdVar);
                                wallettransaction.peer = kcdVar;
                                wallettransaction.nft = cVar3.i0(x55Var3.i);
                                tbd tbdVar2 = kcdVar.action;
                                if ((tbdVar2 instanceof xbd) || (tbdVar2 instanceof ybd)) {
                                    bvdVar2 = bvdVar4;
                                    bVar = J;
                                    j2 = 0;
                                } else {
                                    bvdVar2 = bvdVar4;
                                    bVar = J;
                                    j2 = -Math.abs(j3);
                                }
                                wallettransaction.amount = j2;
                            } else {
                                bvdVar2 = bvdVar4;
                                bVar = J;
                                if (x55Var3.k != null) {
                                    mcd mcdVar = new mcd();
                                    mcdVar.action = x55Var3.k;
                                    mcdVar.address = str10;
                                    wallettransaction.peer = mcdVar;
                                    wallettransaction.amount = x55Var3.l;
                                }
                            }
                            bvd bvdVar5 = bvdVar2;
                            b bVar3 = bVar;
                            po1 po1Var = new po1(cVar3, wallettransaction, bvdVar5, bVar3, (byte) 23);
                            long nextLong = Utilities.b.nextLong();
                            wallettransaction.random_id = nextLong;
                            if (x55Var3 != null && x55Var3.j && x55Var3.i != null && (bArr2 = x55Var3.c) != null) {
                                textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                                if (!TextUtils.isEmpty(textCommentFromBody)) {
                                    cVar3.U();
                                    if (!cVar3.T.containsKey(textCommentFromBody)) {
                                        cVar3.S.add(textCommentFromBody);
                                    }
                                    cVar3.T.put(textCommentFromBody, x55Var3.i);
                                    while (cVar3.S.size() > 50) {
                                        cVar3.T.remove(cVar3.S.remove(0));
                                    }
                                    try {
                                        JSONArray jSONArray = new JSONArray();
                                        ArrayList arrayList = cVar3.S;
                                        int size = arrayList.size();
                                        bvdVar3 = bvdVar5;
                                        int i3 = 0;
                                        while (i3 < size) {
                                            try {
                                                Object obj3 = arrayList.get(i3);
                                                i = i3 + 1;
                                                str7 = (String) obj3;
                                                bVar2 = bVar3;
                                            } catch (Exception e) {
                                                e = e;
                                                bVar2 = bVar3;
                                                x55Var2 = x55Var3;
                                                c.p("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (bvdVar3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.g0();
                                                u6a B = u6a.B(i2);
                                                if (w8dVar2 == null) {
                                                }
                                                n57Var = null;
                                                wallettransaction.localMessageId = n57Var != null ? 0 : n57Var.j1();
                                                xjfVar4 = xjfVar3;
                                                if (xjfVar4 != null) {
                                                }
                                                xjfVar5.a(null);
                                                c8dVar = cVar3.f;
                                                if (c8dVar != null) {
                                                }
                                                str6 = null;
                                                c.V("prepare sending");
                                                bvd bvdVar6 = bvdVar3;
                                                final byte b = 1;
                                                final g55 g55Var = new g55(cVar3, po1Var, B, n57Var, wallettransaction, str10, bVar2, nextLong, w8dVar2, x55Var2);
                                                WalletEngine2 walletEngine2 = cVar3.b;
                                                if (d85Var3 == null) {
                                                }
                                            }
                                            try {
                                                cwc cwcVar = (cwc) cVar3.T.get(str7);
                                                ArrayList arrayList2 = arrayList;
                                                x55Var2 = x55Var3;
                                                try {
                                                    SerializedData serializedData = new SerializedData(cwcVar.getObjectSize());
                                                    cwcVar.serializeToStream(serializedData);
                                                    jSONArray.put(new JSONObject().put("comment", str7).put("gift", Base64.encodeToString(serializedData.toByteArray(), 2)));
                                                    serializedData.cleanup();
                                                    bVar3 = bVar2;
                                                    i3 = i;
                                                    arrayList = arrayList2;
                                                    x55Var3 = x55Var2;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    c.p("failed to save top-ups", e);
                                                    cVar3.p.add(0, wallettransaction);
                                                    if (bvdVar3 != null) {
                                                    }
                                                    bVar2.l();
                                                    bVar2.j();
                                                    cVar3.g0();
                                                    u6a B2 = u6a.B(i2);
                                                    if (w8dVar2 == null) {
                                                    }
                                                    n57Var = null;
                                                    wallettransaction.localMessageId = n57Var != null ? 0 : n57Var.j1();
                                                    xjfVar4 = xjfVar3;
                                                    if (xjfVar4 != null) {
                                                    }
                                                    xjfVar5.a(null);
                                                    c8dVar = cVar3.f;
                                                    if (c8dVar != null) {
                                                    }
                                                    str6 = null;
                                                    c.V("prepare sending");
                                                    bvd bvdVar62 = bvdVar3;
                                                    final byte b2 = 1;
                                                    final g55 g55Var2 = new g55(cVar3, po1Var, B2, n57Var, wallettransaction, str10, bVar2, nextLong, w8dVar2, x55Var2);
                                                    WalletEngine2 walletEngine22 = cVar3.b;
                                                    if (d85Var3 == null) {
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                x55Var2 = x55Var3;
                                                c.p("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (bvdVar3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.g0();
                                                u6a B22 = u6a.B(i2);
                                                if (w8dVar2 == null) {
                                                }
                                                n57Var = null;
                                                wallettransaction.localMessageId = n57Var != null ? 0 : n57Var.j1();
                                                xjfVar4 = xjfVar3;
                                                if (xjfVar4 != null) {
                                                }
                                                xjfVar5.a(null);
                                                c8dVar = cVar3.f;
                                                if (c8dVar != null) {
                                                }
                                                str6 = null;
                                                c.V("prepare sending");
                                                bvd bvdVar622 = bvdVar3;
                                                final byte b22 = 1;
                                                final g55 g55Var22 = new g55(cVar3, po1Var, B22, n57Var, wallettransaction, str10, bVar2, nextLong, w8dVar2, x55Var2);
                                                WalletEngine2 walletEngine222 = cVar3.b;
                                                if (d85Var3 == null) {
                                                }
                                            }
                                        }
                                        bVar2 = bVar3;
                                        x55Var2 = x55Var3;
                                        c.E().getSharedPreferences("gram_wallet_topups" + i2, 0).edit().putString("list", jSONArray.toString()).apply();
                                    } catch (Exception e4) {
                                        e = e4;
                                        bvdVar3 = bvdVar5;
                                    }
                                    cVar3.p.add(0, wallettransaction);
                                    if (bvdVar3 != null) {
                                        u55 D = cVar3.D();
                                        D.c.add(wallettransaction);
                                        D.k();
                                        D.h();
                                    }
                                    bVar2.l();
                                    bVar2.j();
                                    cVar3.g0();
                                    u6a B222 = u6a.B(i2);
                                    if (w8dVar2 == null && w8dVar2.id != yhf.h(i2).e() && bvdVar3 == null) {
                                        String str11 = wallettransaction.comment;
                                        boolean z = wallettransaction.comment_encrypted;
                                        boolean z2 = wallettransaction.comment_encrypted_preparing;
                                        ogc ogcVar = new ogc();
                                        int i4 = B222.getUserConfig().i();
                                        ogcVar.id = i4;
                                        ogcVar.local_id = i4;
                                        ogcVar.random_id = nextLong;
                                        ogcVar.dialog_id = w8dVar2.id;
                                        ogcVar.out = true;
                                        ogcVar.unread = true;
                                        umc umcVar = new umc();
                                        ogcVar.from_id = umcVar;
                                        umcVar.user_id = B222.getUserConfig().e();
                                        ogcVar.flags |= 256;
                                        umc umcVar2 = new umc();
                                        ogcVar.peer_id = umcVar2;
                                        umcVar2.user_id = w8dVar2.id;
                                        ogcVar.date = B222.getConnectionsManager().getCurrentTime();
                                        ogcVar.send_state = 1;
                                        rac racVar = new rac();
                                        racVar.amount = j3;
                                        racVar.peer_address = str10;
                                        racVar.transaction_id = "";
                                        racVar.comment = str11;
                                        racVar.comment_encrypted = z;
                                        racVar.comment_encrypted_preparing = z2;
                                        ogcVar.action = racVar;
                                        B222.getUserConfig().u(false);
                                        n57 n57Var2 = new n57(B222.currentAccount, ogcVar, false, true);
                                        n57Var2.Y1 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(ogcVar);
                                        B222.getMessagesStorage().p1(arrayList3, false, true, false, 0, false, 0, 0L);
                                        B222.getMessagesController().E5(0, w8dVar2.id, tm6.u(n57Var2));
                                        B222.getNotificationCenter().k(3, new Object[0]);
                                        B222.e0(ogcVar, false);
                                        n57Var = n57Var2;
                                    } else {
                                        n57Var = null;
                                    }
                                    wallettransaction.localMessageId = n57Var != null ? 0 : n57Var.j1();
                                    xjfVar4 = xjfVar3;
                                    if (xjfVar4 != null) {
                                        xjfVar4.a(wallettransaction);
                                    }
                                    xjfVar5.a(null);
                                    c8dVar = cVar3.f;
                                    if (c8dVar != null && !TextUtils.isEmpty(c8dVar.relayer_address)) {
                                        c8dVar2 = cVar3.f;
                                        if (c8dVar2.available) {
                                            str6 = c8dVar2.relayer_address;
                                            c.V("prepare sending");
                                            bvd bvdVar6222 = bvdVar3;
                                            final byte b222 = 1;
                                            final g55 g55Var222 = new g55(cVar3, po1Var, B222, n57Var, wallettransaction, str10, bVar2, nextLong, w8dVar2, x55Var2);
                                            WalletEngine2 walletEngine2222 = cVar3.b;
                                            if (d85Var3 == null) {
                                                if (bvdVar6222 == null) {
                                                    walletEngine2222.prepareSend(z55Var, str10, j3, str9, bArr3, str6, g55Var222);
                                                    return;
                                                } else {
                                                    final byte b3 = 2;
                                                    walletEngine2222.prepareSendNFT(z55Var, str10, bvdVar6222.address, str9, new qjf() { // from class: h55
                                                        @Override // qjf
                                                        public final void a(Object obj4, Object obj5) {
                                                            byte b4 = b3;
                                                            g55 g55Var3 = g55Var222;
                                                            joe joeVar = (joe) obj4;
                                                            String str12 = (String) obj5;
                                                            switch (b4) {
                                                                case 0:
                                                                    g55Var3.a(joeVar, null, str12);
                                                                    break;
                                                                case 1:
                                                                    g55Var3.a(joeVar, null, str12);
                                                                    break;
                                                                default:
                                                                    g55Var3.a(joeVar, null, str12);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            }
                                            d85 d85Var4 = d85Var2;
                                            if (d85Var4 == null) {
                                                walletEngine2222.prepareTonConnectTransfer(z55Var, d85Var3, tm6.o(nextLong, "deposit:"), new qjf() { // from class: h55
                                                    @Override // qjf
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b222;
                                                        g55 g55Var3 = g55Var222;
                                                        joe joeVar = (joe) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                g55Var3.a(joeVar, null, str12);
                                                                break;
                                                            case 1:
                                                                g55Var3.a(joeVar, null, str12);
                                                                break;
                                                            default:
                                                                g55Var3.a(joeVar, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            } else {
                                                final byte b4 = 0;
                                                walletEngine2222.prepareTonConnectTransferPair(z55Var, d85Var3, d85Var4, tm6.o(nextLong, "prepared:"), new qjf() { // from class: h55
                                                    @Override // qjf
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b42 = b4;
                                                        g55 g55Var3 = g55Var222;
                                                        joe joeVar = (joe) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b42) {
                                                            case 0:
                                                                g55Var3.a(joeVar, null, str12);
                                                                break;
                                                            case 1:
                                                                g55Var3.a(joeVar, null, str12);
                                                                break;
                                                            default:
                                                                g55Var3.a(joeVar, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                    str6 = null;
                                    c.V("prepare sending");
                                    bvd bvdVar62222 = bvdVar3;
                                    final byte b2222 = 1;
                                    final g55 g55Var2222 = new g55(cVar3, po1Var, B222, n57Var, wallettransaction, str10, bVar2, nextLong, w8dVar2, x55Var2);
                                    WalletEngine2 walletEngine22222 = cVar3.b;
                                    if (d85Var3 == null) {
                                    }
                                }
                            }
                            bvdVar3 = bvdVar5;
                            bVar2 = bVar3;
                            x55Var2 = x55Var3;
                            cVar3.p.add(0, wallettransaction);
                            if (bvdVar3 != null) {
                            }
                            bVar2.l();
                            bVar2.j();
                            cVar3.g0();
                            u6a B2222 = u6a.B(i2);
                            if (w8dVar2 == null) {
                            }
                            n57Var = null;
                            wallettransaction.localMessageId = n57Var != null ? 0 : n57Var.j1();
                            xjfVar4 = xjfVar3;
                            if (xjfVar4 != null) {
                            }
                            xjfVar5.a(null);
                            c8dVar = cVar3.f;
                            if (c8dVar != null) {
                                c8dVar2 = cVar3.f;
                                if (c8dVar2.available) {
                                }
                            }
                            str6 = null;
                            c.V("prepare sending");
                            bvd bvdVar622222 = bvdVar3;
                            final byte b22222 = 1;
                            final g55 g55Var22222 = new g55(cVar3, po1Var, B2222, n57Var, wallettransaction, str10, bVar2, nextLong, w8dVar2, x55Var2);
                            WalletEngine2 walletEngine222222 = cVar3.b;
                            if (d85Var3 == null) {
                            }
                        } else {
                            bvdVar2 = bvdVar4;
                            bVar = J;
                        }
                        if (d85Var3 == null || bvdVar2 == null) {
                            wallettransaction.peer = c.i(w8dVar2, str10, str5);
                        } else {
                            ncd ncdVar = new ncd();
                            ncdVar.own_profile = w8dVar2 != null && w8dVar2.id == yhf.h(i2).e();
                            wallettransaction.peer = ncdVar;
                        }
                        bvd bvdVar52 = bvdVar2;
                        b bVar32 = bVar;
                        po1 po1Var2 = new po1(cVar3, wallettransaction, bvdVar52, bVar32, (byte) 23);
                        long nextLong2 = Utilities.b.nextLong();
                        wallettransaction.random_id = nextLong2;
                        if (x55Var3 != null) {
                            textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                            if (!TextUtils.isEmpty(textCommentFromBody)) {
                            }
                        }
                        bvdVar3 = bvdVar52;
                        bVar2 = bVar32;
                        x55Var2 = x55Var3;
                        cVar3.p.add(0, wallettransaction);
                        if (bvdVar3 != null) {
                        }
                        bVar2.l();
                        bVar2.j();
                        cVar3.g0();
                        u6a B22222 = u6a.B(i2);
                        if (w8dVar2 == null) {
                        }
                        n57Var = null;
                        wallettransaction.localMessageId = n57Var != null ? 0 : n57Var.j1();
                        xjfVar4 = xjfVar3;
                        if (xjfVar4 != null) {
                        }
                        xjfVar5.a(null);
                        c8dVar = cVar3.f;
                        if (c8dVar != null) {
                        }
                        str6 = null;
                        c.V("prepare sending");
                        bvd bvdVar6222222 = bvdVar3;
                        final byte b222222 = 1;
                        final g55 g55Var222222 = new g55(cVar3, po1Var2, B22222, n57Var, wallettransaction, str10, bVar2, nextLong2, w8dVar2, x55Var2);
                        WalletEngine2 walletEngine2222222 = cVar3.b;
                        if (d85Var3 == null) {
                        }
                    }
                });
                break;
        }
    }
}
