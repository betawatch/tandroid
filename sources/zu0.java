// default package

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ zu0(ef efVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, z6c z6cVar, ww0 ww0Var, o oVar) {
        this.d = efVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = z6cVar;
        this.r = ww0Var;
        this.s = oVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0054  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String h;
        xg5 xg5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        Object obj3 = this.h;
        Object obj4 = this.n;
        Object obj5 = this.e;
        TLObject tLObject = this.f;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                ((ef) obj6).dismiss();
                new hv0((Context) obj5, this.c, this.b, (TLRPC.TL_messages_preparedInlineMessage) tLObject, ((File[]) obj3)[0], null, (z6c) obj4, (ww0) obj2, (o) obj).show();
                break;
            case 1:
                bh5 bh5Var = (bh5) obj6;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj5;
                TL_wallet.tonConnectRequest tonconnectrequest = (TL_wallet.tonConnectRequest) tLObject;
                ue5 ue5Var = (ue5) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                cj2 cj2Var = (cj2) obj;
                bh5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = bh5.f(ue5Var, tonconnectpending.session, str, bArr, tonconnectrequest.body, bh5Var.f.getCurrentTime());
                    ue5Var = ue5Var;
                    h = null;
                    xg5Var = new xg5(tonconnectpending, tonconnectrequest, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    ue5Var = ue5Var;
                    h = bh5.h("decode request", e);
                    xg5Var = null;
                    cn.g3(new mg(bh5Var, xg5Var, cj2Var, h, this.b, this.c, ue5Var, (byte) 1));
                    return;
                }
                cn.g3(new mg(bh5Var, xg5Var, cj2Var, h, this.b, this.c, ue5Var, (byte) 1));
            case 2:
                k5 k5Var = (k5) obj3;
                y86 y86Var = (y86) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                TLRPC.Peer peer = (TLRPC.Peer) obj;
                try {
                    ((ef) obj6).dismiss();
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                if (tLObject != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject;
                    if (joinaspeers.peers.size() != 1) {
                        a96.B1 = joinaspeers.peers;
                        long j = this.b;
                        a96.D1 = j;
                        a96.C1 = SystemClock.elapsedRealtime();
                        int i = k5Var.a;
                        a96.E1 = i;
                        cq7.w1(i).i4(joinaspeers.chats, false);
                        cq7.w1(k5Var.a).p4(joinaspeers.users, false);
                        a96.B0(context, j, joinaspeers.peers, eVar, this.c, peer, y86Var);
                        break;
                    } else {
                        y86Var.a(cq7.w1(k5Var.a).n1(qh7.F1(joinaspeers.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                z6c z6cVar = (z6c) obj4;
                b61 b61Var = (b61) obj3;
                Boolean bool = (Boolean) obj2;
                t88 t88Var = (t88) obj;
                ((cxc) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.c;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    cq7.w1(i2).p4(tL_payments_uniqueStarGift.users, false);
                    cq7.w1(i2).i4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            zfb.v(i2, false).b0(tL_starGiftUnique);
                            zt9.w0(i2, tL_starGiftUnique);
                            if (!b98.p(tL_starGiftUnique)) {
                                b98.u(context2, z6cVar, uo6.M0(b98.f(bool, 2131749512, 2131749511, 2131749511), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(kl.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context2);
                                        String M0 = uo6.M0(2131749477, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        efVar.X = cn.W2(uo6.a0(null, null, 2131749478, b98.j(tL_starGiftUnique), b98.k(j3), b98.k(j2)));
                                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(uo6.a0(null, null, 2131749479, b98.k(j2)), new tu6(t88Var, tL_starGiftUnique, (byte) 14));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                b98.v(context2, i2, z6cVar, b61Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            b98.v(context2, i2, z6cVar, b61Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ zu0(ef efVar, TLObject tLObject, k5 k5Var, y86 y86Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = efVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = y86Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public /* synthetic */ zu0(bh5 bh5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, ue5 ue5Var, String str, byte[] bArr, cj2 cj2Var, long j, int i) {
        this.d = bh5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = ue5Var;
        this.n = str;
        this.r = bArr;
        this.s = cj2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ zu0(cxc cxcVar, TLObject tLObject, int i, Context context, z6c z6cVar, b61 b61Var, Boolean bool, long j, t88 t88Var) {
        this.d = cxcVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = z6cVar;
        this.h = b61Var;
        this.r = bool;
        this.b = j;
        this.s = t88Var;
    }
}
