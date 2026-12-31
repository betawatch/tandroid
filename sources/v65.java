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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class v65 implements Runnable {
    public final /* synthetic */ yjf H;
    public final /* synthetic */ z95 I;
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ yjf d;
    public final /* synthetic */ wud e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String h;
    public final /* synthetic */ byte[] n;
    public final /* synthetic */ long r;
    public final /* synthetic */ t75 s;
    public final /* synthetic */ z95 w;
    public final /* synthetic */ s8d x;
    public final /* synthetic */ String y;

    public /* synthetic */ v65(c cVar, String str, yjf yjfVar, wud wudVar, String str2, String str3, byte[] bArr, long j, t75 t75Var, z95 z95Var, s8d s8dVar, String str4, yjf yjfVar2, z95 z95Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = yjfVar;
        this.e = wudVar;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = t75Var;
        this.w = z95Var;
        this.x = s8dVar;
        this.y = str4;
        this.H = yjfVar2;
        this.I = z95Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                yjf yjfVar = this.d;
                v65 v65Var = new v65(cVar, str, yjfVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T != null) {
                        uh0 uh0Var = new uh0();
                        uh0Var.a = true;
                        boolean[] zArr = {false};
                        k75 k75Var = new k75(zArr, yjfVar);
                        k75Var.Z = new hh4(zArr, v65Var, (byte) 29);
                        T.showAsSheet(k75Var, uh0Var);
                        break;
                    } else {
                        yjfVar.a("PASSCODE_FAILED");
                        break;
                    }
                } else {
                    v65Var.run();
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
                final yjf yjfVar2 = this.d;
                final wud wudVar = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final t75 t75Var = this.s;
                final z95 z95Var = this.w;
                final s8d s8dVar = this.x;
                final String str5 = this.y;
                final yjf yjfVar3 = this.H;
                final z95 z95Var2 = this.I;
                cVar2.H(false, true, true, new rjf() { // from class: y65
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
                    @Override // rjf
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void a(Object obj, Object obj2) {
                        wud wudVar2;
                        b bVar;
                        wud wudVar3;
                        b bVar2;
                        t75 t75Var2;
                        z77 z77Var;
                        yjf yjfVar4;
                        y7d y7dVar;
                        String str6;
                        y7d y7dVar2;
                        byte[] bArr2;
                        String textCommentFromBody;
                        int i;
                        String str7;
                        long j2;
                        v75 v75Var = (v75) obj;
                        String str8 = (String) obj2;
                        c cVar3 = c.this;
                        int i2 = cVar3.a;
                        yjf yjfVar5 = yjfVar2;
                        if (str8 != null) {
                            yjfVar5.a(str8);
                            return;
                        }
                        if (v75Var == null) {
                            yjfVar5.a("NULL_ERROR");
                            return;
                        }
                        if (cVar3.b == null) {
                            yjfVar5.a("NULL_ENGINE");
                            return;
                        }
                        wud wudVar4 = wudVar;
                        if (wudVar4 != null) {
                            if (!c.b(str3, cVar3.A())) {
                                yjfVar5.a("WALLET_CHANGED");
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
                        wallettransaction.comment_encrypted_preparing = (wudVar4 != null || bArr3 == null || TextUtils.isEmpty(str9)) ? false : true;
                        wallettransaction.date = ConnectionsManager.getInstance(i2).getCurrentTime();
                        long j3 = j;
                        wallettransaction.amount = j3;
                        wallettransaction.nft = wudVar4;
                        t75 t75Var3 = t75Var;
                        String str10 = str2;
                        z95 z95Var3 = z95Var;
                        s8d s8dVar2 = s8dVar;
                        if (t75Var3 != null) {
                            if (t75Var3.h != null) {
                                gcd gcdVar = new gcd();
                                pbd pbdVar = t75Var3.h;
                                gcdVar.action = pbdVar;
                                gcdVar.address = nz7.a(pbdVar);
                                wallettransaction.peer = gcdVar;
                                wallettransaction.nft = cVar3.i0(t75Var3.i);
                                pbd pbdVar2 = gcdVar.action;
                                if ((pbdVar2 instanceof tbd) || (pbdVar2 instanceof ubd)) {
                                    wudVar2 = wudVar4;
                                    bVar = J;
                                    j2 = 0;
                                } else {
                                    wudVar2 = wudVar4;
                                    bVar = J;
                                    j2 = -Math.abs(j3);
                                }
                                wallettransaction.amount = j2;
                            } else {
                                wudVar2 = wudVar4;
                                bVar = J;
                                if (t75Var3.k != null) {
                                    icd icdVar = new icd();
                                    icdVar.action = t75Var3.k;
                                    icdVar.address = str10;
                                    wallettransaction.peer = icdVar;
                                    wallettransaction.amount = t75Var3.l;
                                }
                            }
                            wud wudVar5 = wudVar2;
                            b bVar3 = bVar;
                            wo1 wo1Var = new wo1(cVar3, wallettransaction, wudVar5, bVar3, (byte) 23);
                            long nextLong = Utilities.b.nextLong();
                            wallettransaction.random_id = nextLong;
                            if (t75Var3 != null && t75Var3.j && t75Var3.i != null && (bArr2 = t75Var3.c) != null) {
                                textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                                if (!TextUtils.isEmpty(textCommentFromBody)) {
                                    cVar3.U();
                                    if (!cVar3.T.containsKey(textCommentFromBody)) {
                                        cVar3.S.add(textCommentFromBody);
                                    }
                                    cVar3.T.put(textCommentFromBody, t75Var3.i);
                                    while (cVar3.S.size() > 50) {
                                        cVar3.T.remove(cVar3.S.remove(0));
                                    }
                                    try {
                                        JSONArray jSONArray = new JSONArray();
                                        ArrayList arrayList = cVar3.S;
                                        int size = arrayList.size();
                                        wudVar3 = wudVar5;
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
                                                t75Var2 = t75Var3;
                                                c.p("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (wudVar3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.g0();
                                                hba B = hba.B(i2);
                                                if (s8dVar2 == null) {
                                                }
                                                z77Var = null;
                                                wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.j1();
                                                yjfVar4 = yjfVar3;
                                                if (yjfVar4 != null) {
                                                }
                                                yjfVar5.a(null);
                                                y7dVar = cVar3.f;
                                                if (y7dVar != null) {
                                                }
                                                str6 = null;
                                                c.V("prepare sending");
                                                wud wudVar6 = wudVar3;
                                                final byte b = 1;
                                                final c75 c75Var = new c75(cVar3, wo1Var, B, z77Var, wallettransaction, str10, bVar2, nextLong, s8dVar2, t75Var2);
                                                WalletEngine2 walletEngine2 = cVar3.b;
                                                if (z95Var3 == null) {
                                                }
                                            }
                                            try {
                                                fwc fwcVar = (fwc) cVar3.T.get(str7);
                                                ArrayList arrayList2 = arrayList;
                                                t75Var2 = t75Var3;
                                                try {
                                                    SerializedData serializedData = new SerializedData(fwcVar.getObjectSize());
                                                    fwcVar.serializeToStream(serializedData);
                                                    jSONArray.put(new JSONObject().put("comment", str7).put("gift", Base64.encodeToString(serializedData.toByteArray(), 2)));
                                                    serializedData.cleanup();
                                                    bVar3 = bVar2;
                                                    i3 = i;
                                                    arrayList = arrayList2;
                                                    t75Var3 = t75Var2;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    c.p("failed to save top-ups", e);
                                                    cVar3.p.add(0, wallettransaction);
                                                    if (wudVar3 != null) {
                                                    }
                                                    bVar2.l();
                                                    bVar2.j();
                                                    cVar3.g0();
                                                    hba B2 = hba.B(i2);
                                                    if (s8dVar2 == null) {
                                                    }
                                                    z77Var = null;
                                                    wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.j1();
                                                    yjfVar4 = yjfVar3;
                                                    if (yjfVar4 != null) {
                                                    }
                                                    yjfVar5.a(null);
                                                    y7dVar = cVar3.f;
                                                    if (y7dVar != null) {
                                                    }
                                                    str6 = null;
                                                    c.V("prepare sending");
                                                    wud wudVar62 = wudVar3;
                                                    final byte b2 = 1;
                                                    final c75 c75Var2 = new c75(cVar3, wo1Var, B2, z77Var, wallettransaction, str10, bVar2, nextLong, s8dVar2, t75Var2);
                                                    WalletEngine2 walletEngine22 = cVar3.b;
                                                    if (z95Var3 == null) {
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                t75Var2 = t75Var3;
                                                c.p("failed to save top-ups", e);
                                                cVar3.p.add(0, wallettransaction);
                                                if (wudVar3 != null) {
                                                }
                                                bVar2.l();
                                                bVar2.j();
                                                cVar3.g0();
                                                hba B22 = hba.B(i2);
                                                if (s8dVar2 == null) {
                                                }
                                                z77Var = null;
                                                wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.j1();
                                                yjfVar4 = yjfVar3;
                                                if (yjfVar4 != null) {
                                                }
                                                yjfVar5.a(null);
                                                y7dVar = cVar3.f;
                                                if (y7dVar != null) {
                                                }
                                                str6 = null;
                                                c.V("prepare sending");
                                                wud wudVar622 = wudVar3;
                                                final byte b22 = 1;
                                                final c75 c75Var22 = new c75(cVar3, wo1Var, B22, z77Var, wallettransaction, str10, bVar2, nextLong, s8dVar2, t75Var2);
                                                WalletEngine2 walletEngine222 = cVar3.b;
                                                if (z95Var3 == null) {
                                                }
                                            }
                                        }
                                        bVar2 = bVar3;
                                        t75Var2 = t75Var3;
                                        c.E().getSharedPreferences("gram_wallet_topups" + i2, 0).edit().putString("list", jSONArray.toString()).apply();
                                    } catch (Exception e4) {
                                        e = e4;
                                        wudVar3 = wudVar5;
                                    }
                                    cVar3.p.add(0, wallettransaction);
                                    if (wudVar3 != null) {
                                        q75 D = cVar3.D();
                                        D.c.add(wallettransaction);
                                        D.k();
                                        D.h();
                                    }
                                    bVar2.l();
                                    bVar2.j();
                                    cVar3.g0();
                                    hba B222 = hba.B(i2);
                                    if (s8dVar2 == null && s8dVar2.id != zhf.h(i2).e() && wudVar3 == null) {
                                        String str11 = wallettransaction.comment;
                                        boolean z = wallettransaction.comment_encrypted;
                                        boolean z2 = wallettransaction.comment_encrypted_preparing;
                                        whc whcVar = new whc();
                                        int i4 = B222.getUserConfig().i();
                                        whcVar.id = i4;
                                        whcVar.local_id = i4;
                                        whcVar.random_id = nextLong;
                                        whcVar.dialog_id = s8dVar2.id;
                                        whcVar.out = true;
                                        whcVar.unread = true;
                                        wnc wncVar = new wnc();
                                        whcVar.from_id = wncVar;
                                        wncVar.user_id = B222.getUserConfig().e();
                                        whcVar.flags |= 256;
                                        wnc wncVar2 = new wnc();
                                        whcVar.peer_id = wncVar2;
                                        wncVar2.user_id = s8dVar2.id;
                                        whcVar.date = B222.getConnectionsManager().getCurrentTime();
                                        whcVar.send_state = 1;
                                        xbc xbcVar = new xbc();
                                        xbcVar.amount = j3;
                                        xbcVar.peer_address = str10;
                                        xbcVar.transaction_id = "";
                                        xbcVar.comment = str11;
                                        xbcVar.comment_encrypted = z;
                                        xbcVar.comment_encrypted_preparing = z2;
                                        whcVar.action = xbcVar;
                                        B222.getUserConfig().u(false);
                                        z77 z77Var2 = new z77(B222.currentAccount, whcVar, false, true);
                                        z77Var2.Y1 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(whcVar);
                                        B222.getMessagesStorage().p1(arrayList3, false, true, false, 0, false, 0, 0L);
                                        B222.getMessagesController().E5(0, s8dVar2.id, zo6.t(z77Var2));
                                        B222.getNotificationCenter().k(3, new Object[0]);
                                        B222.e0(whcVar, false);
                                        z77Var = z77Var2;
                                    } else {
                                        z77Var = null;
                                    }
                                    wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.j1();
                                    yjfVar4 = yjfVar3;
                                    if (yjfVar4 != null) {
                                        yjfVar4.a(wallettransaction);
                                    }
                                    yjfVar5.a(null);
                                    y7dVar = cVar3.f;
                                    if (y7dVar != null && !TextUtils.isEmpty(y7dVar.relayer_address)) {
                                        y7dVar2 = cVar3.f;
                                        if (y7dVar2.available) {
                                            str6 = y7dVar2.relayer_address;
                                            c.V("prepare sending");
                                            wud wudVar6222 = wudVar3;
                                            final byte b222 = 1;
                                            final c75 c75Var222 = new c75(cVar3, wo1Var, B222, z77Var, wallettransaction, str10, bVar2, nextLong, s8dVar2, t75Var2);
                                            WalletEngine2 walletEngine2222 = cVar3.b;
                                            if (z95Var3 == null) {
                                                if (wudVar6222 == null) {
                                                    walletEngine2222.prepareSend(v75Var, str10, j3, str9, bArr3, str6, c75Var222);
                                                    return;
                                                } else {
                                                    final byte b3 = 2;
                                                    walletEngine2222.prepareSendNFT(v75Var, str10, wudVar6222.address, str9, new rjf() { // from class: d75
                                                        @Override // rjf
                                                        public final void a(Object obj4, Object obj5) {
                                                            byte b4 = b3;
                                                            c75 c75Var3 = c75Var222;
                                                            coe coeVar = (coe) obj4;
                                                            String str12 = (String) obj5;
                                                            switch (b4) {
                                                                case 0:
                                                                    c75Var3.a(coeVar, null, str12);
                                                                    break;
                                                                case 1:
                                                                    c75Var3.a(coeVar, null, str12);
                                                                    break;
                                                                default:
                                                                    c75Var3.a(coeVar, null, str12);
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            }
                                            z95 z95Var4 = z95Var2;
                                            if (z95Var4 == null) {
                                                walletEngine2222.prepareTonConnectTransfer(v75Var, z95Var3, zo6.n(nextLong, "deposit:"), new rjf() { // from class: d75
                                                    @Override // rjf
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b4 = b222;
                                                        c75 c75Var3 = c75Var222;
                                                        coe coeVar = (coe) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b4) {
                                                            case 0:
                                                                c75Var3.a(coeVar, null, str12);
                                                                break;
                                                            case 1:
                                                                c75Var3.a(coeVar, null, str12);
                                                                break;
                                                            default:
                                                                c75Var3.a(coeVar, null, str12);
                                                                break;
                                                        }
                                                    }
                                                });
                                                return;
                                            } else {
                                                final byte b4 = 0;
                                                walletEngine2222.prepareTonConnectTransferPair(v75Var, z95Var3, z95Var4, zo6.n(nextLong, "prepared:"), new rjf() { // from class: d75
                                                    @Override // rjf
                                                    public final void a(Object obj4, Object obj5) {
                                                        byte b42 = b4;
                                                        c75 c75Var3 = c75Var222;
                                                        coe coeVar = (coe) obj4;
                                                        String str12 = (String) obj5;
                                                        switch (b42) {
                                                            case 0:
                                                                c75Var3.a(coeVar, null, str12);
                                                                break;
                                                            case 1:
                                                                c75Var3.a(coeVar, null, str12);
                                                                break;
                                                            default:
                                                                c75Var3.a(coeVar, null, str12);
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
                                    wud wudVar62222 = wudVar3;
                                    final byte b2222 = 1;
                                    final c75 c75Var2222 = new c75(cVar3, wo1Var, B222, z77Var, wallettransaction, str10, bVar2, nextLong, s8dVar2, t75Var2);
                                    WalletEngine2 walletEngine22222 = cVar3.b;
                                    if (z95Var3 == null) {
                                    }
                                }
                            }
                            wudVar3 = wudVar5;
                            bVar2 = bVar3;
                            t75Var2 = t75Var3;
                            cVar3.p.add(0, wallettransaction);
                            if (wudVar3 != null) {
                            }
                            bVar2.l();
                            bVar2.j();
                            cVar3.g0();
                            hba B2222 = hba.B(i2);
                            if (s8dVar2 == null) {
                            }
                            z77Var = null;
                            wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.j1();
                            yjfVar4 = yjfVar3;
                            if (yjfVar4 != null) {
                            }
                            yjfVar5.a(null);
                            y7dVar = cVar3.f;
                            if (y7dVar != null) {
                                y7dVar2 = cVar3.f;
                                if (y7dVar2.available) {
                                }
                            }
                            str6 = null;
                            c.V("prepare sending");
                            wud wudVar622222 = wudVar3;
                            final byte b22222 = 1;
                            final c75 c75Var22222 = new c75(cVar3, wo1Var, B2222, z77Var, wallettransaction, str10, bVar2, nextLong, s8dVar2, t75Var2);
                            WalletEngine2 walletEngine222222 = cVar3.b;
                            if (z95Var3 == null) {
                            }
                        } else {
                            wudVar2 = wudVar4;
                            bVar = J;
                        }
                        if (z95Var3 == null || wudVar2 == null) {
                            wallettransaction.peer = c.i(s8dVar2, str10, str5);
                        } else {
                            jcd jcdVar = new jcd();
                            jcdVar.own_profile = s8dVar2 != null && s8dVar2.id == zhf.h(i2).e();
                            wallettransaction.peer = jcdVar;
                        }
                        wud wudVar52 = wudVar2;
                        b bVar32 = bVar;
                        wo1 wo1Var2 = new wo1(cVar3, wallettransaction, wudVar52, bVar32, (byte) 23);
                        long nextLong2 = Utilities.b.nextLong();
                        wallettransaction.random_id = nextLong2;
                        if (t75Var3 != null) {
                            textCommentFromBody = WalletEngine2.textCommentFromBody(Base64.encodeToString(bArr2, 2));
                            if (!TextUtils.isEmpty(textCommentFromBody)) {
                            }
                        }
                        wudVar3 = wudVar52;
                        bVar2 = bVar32;
                        t75Var2 = t75Var3;
                        cVar3.p.add(0, wallettransaction);
                        if (wudVar3 != null) {
                        }
                        bVar2.l();
                        bVar2.j();
                        cVar3.g0();
                        hba B22222 = hba.B(i2);
                        if (s8dVar2 == null) {
                        }
                        z77Var = null;
                        wallettransaction.localMessageId = z77Var != null ? 0 : z77Var.j1();
                        yjfVar4 = yjfVar3;
                        if (yjfVar4 != null) {
                        }
                        yjfVar5.a(null);
                        y7dVar = cVar3.f;
                        if (y7dVar != null) {
                        }
                        str6 = null;
                        c.V("prepare sending");
                        wud wudVar6222222 = wudVar3;
                        final byte b222222 = 1;
                        final c75 c75Var222222 = new c75(cVar3, wo1Var2, B22222, z77Var, wallettransaction, str10, bVar2, nextLong2, s8dVar2, t75Var2);
                        WalletEngine2 walletEngine2222222 = cVar3.b;
                        if (z95Var3 == null) {
                        }
                    }
                });
                break;
        }
    }
}
