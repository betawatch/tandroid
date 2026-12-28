// default package

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt0 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ wt0(ze zeVar, Context context, int i, long j, xcd xcdVar, File[] fileArr, wie wieVar, sv0 sv0Var, p pVar) {
        this.d = zeVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = xcdVar;
        this.h = fileArr;
        this.n = wieVar;
        this.r = sv0Var;
        this.s = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0054  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String h;
        pc5 pc5Var;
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
                ((ze) obj6).dismiss();
                new du0((Context) obj5, this.c, this.b, (xcd) tLObject, ((File[]) obj3)[0], null, (wie) obj4, (sv0) obj2, (p) obj).show();
                break;
            case 1:
                sc5 sc5Var = (sc5) obj6;
                jjd jjdVar = (jjd) obj5;
                rsc rscVar = (rsc) tLObject;
                oa5 oa5Var = (oa5) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                jg2 jg2Var = (jg2) obj;
                sc5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = sc5.f(oa5Var, jjdVar.session, str, bArr, rscVar.body, sc5Var.f.getCurrentTime());
                    oa5Var = oa5Var;
                    h = null;
                    pc5Var = new pc5(jjdVar, rscVar, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    oa5Var = oa5Var;
                    h = sc5.h("decode request", e);
                    pc5Var = null;
                    nm.h3(new ig(sc5Var, pc5Var, jg2Var, h, this.b, this.c, oa5Var, (byte) 1));
                    return;
                }
                nm.h3(new ig(sc5Var, pc5Var, jg2Var, h, this.b, this.c, oa5Var, (byte) 1));
            case 2:
                j5 j5Var = (j5) obj3;
                x26 x26Var = (x26) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                cic cicVar = (cic) obj;
                try {
                    ((ze) obj6).dismiss();
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                if (tLObject != null) {
                    tgd tgdVar = (tgd) tLObject;
                    if (tgdVar.peers.size() != 1) {
                        y26.B1 = tgdVar.peers;
                        long j = this.b;
                        y26.D1 = j;
                        y26.C1 = SystemClock.elapsedRealtime();
                        int i = j5Var.a;
                        y26.E1 = i;
                        gj7.w1(i).j4(tgdVar.chats, false);
                        gj7.w1(j5Var.a).q4(tgdVar.users, false);
                        y26.B0(context, j, tgdVar.peers, eVar, this.c, cicVar, x26Var);
                        break;
                    } else {
                        x26Var.a(gj7.w1(j5Var.a).n1(xa7.G1(tgdVar.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                wie wieVar = (wie) obj4;
                u41 u41Var = (u41) obj3;
                Boolean bool = (Boolean) obj2;
                v18 v18Var = (v18) obj;
                ((d8f) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof jgd;
                int i2 = this.c;
                if (z) {
                    jgd jgdVar = (jgd) tLObject;
                    gj7.w1(i2).q4(jgdVar.users, false);
                    gj7.w1(i2).j4(jgdVar.chats, false);
                    TL_stars.StarGift starGift = jgdVar.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            o5b.v(i2, false).b0(tL_starGiftUnique);
                            ol9.v0(i2, tL_starGiftUnique);
                            if (!d28.p(tL_starGiftUnique)) {
                                d28.u(context2, wieVar, ki6.M0(d28.f(bool, 2131749512, 2131749511, 2131749511), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(vk.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context2);
                                        String M0 = ki6.M0(2131749477, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M0;
                                        zeVar.X = nm.X2(ki6.a0(null, null, 2131749478, d28.j(tL_starGiftUnique), d28.k(j3), d28.k(j2)));
                                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(ki6.a0(null, null, 2131749479, d28.k(j2)), new ln6(v18Var, tL_starGiftUnique, (byte) 15));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                d28.v(context2, i2, wieVar, u41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            d28.v(context2, i2, wieVar, u41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ wt0(ze zeVar, TLObject tLObject, j5 j5Var, x26 x26Var, long j, Context context, e eVar, int i, cic cicVar) {
        this.d = zeVar;
        this.f = tLObject;
        this.h = j5Var;
        this.n = x26Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = cicVar;
    }

    public /* synthetic */ wt0(sc5 sc5Var, jjd jjdVar, rsc rscVar, oa5 oa5Var, String str, byte[] bArr, jg2 jg2Var, long j, int i) {
        this.d = sc5Var;
        this.e = jjdVar;
        this.f = rscVar;
        this.h = oa5Var;
        this.n = str;
        this.r = bArr;
        this.s = jg2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ wt0(d8f d8fVar, TLObject tLObject, int i, Context context, wie wieVar, u41 u41Var, Boolean bool, long j, v18 v18Var) {
        this.d = d8fVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = wieVar;
        this.h = u41Var;
        this.r = bool;
        this.b = j;
        this.s = v18Var;
    }
}
