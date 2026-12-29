// default package

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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

    public /* synthetic */ wt0(ze zeVar, Context context, int i, long j, qfd qfdVar, File[] fileArr, ule uleVar, sv0 sv0Var, p pVar) {
        this.d = zeVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = qfdVar;
        this.h = fileArr;
        this.n = uleVar;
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
        rc5 rc5Var;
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
                new du0((Context) obj5, this.c, this.b, (qfd) tLObject, ((File[]) obj3)[0], null, (ule) obj4, (sv0) obj2, (p) obj).show();
                break;
            case 1:
                uc5 uc5Var = (uc5) obj6;
                dmd dmdVar = (dmd) obj5;
                kvc kvcVar = (kvc) tLObject;
                pa5 pa5Var = (pa5) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                kg2 kg2Var = (kg2) obj;
                uc5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = uc5.f(pa5Var, dmdVar.session, str, bArr, kvcVar.body, uc5Var.f.getCurrentTime());
                    pa5Var = pa5Var;
                    h = null;
                    rc5Var = new rc5(dmdVar, kvcVar, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    pa5Var = pa5Var;
                    h = uc5.h("decode request", e);
                    rc5Var = null;
                    nm.h3(new ig(uc5Var, rc5Var, kg2Var, h, this.b, this.c, pa5Var, (byte) 1));
                    return;
                }
                nm.h3(new ig(uc5Var, rc5Var, kg2Var, h, this.b, this.c, pa5Var, (byte) 1));
            case 2:
                j5 j5Var = (j5) obj3;
                y26 y26Var = (y26) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                ukc ukcVar = (ukc) obj;
                try {
                    ((ze) obj6).dismiss();
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                if (tLObject != null) {
                    njd njdVar = (njd) tLObject;
                    if (njdVar.peers.size() != 1) {
                        z26.B1 = njdVar.peers;
                        long j = this.b;
                        z26.D1 = j;
                        z26.C1 = SystemClock.elapsedRealtime();
                        int i = j5Var.a;
                        z26.E1 = i;
                        mk7.w1(i).h4(njdVar.chats, false);
                        mk7.w1(j5Var.a).o4(njdVar.users, false);
                        z26.B0(context, j, njdVar.peers, eVar, this.c, ukcVar, y26Var);
                        break;
                    } else {
                        y26Var.a(mk7.w1(j5Var.a).n1(dc7.G1(njdVar.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                ule uleVar = (ule) obj4;
                v41 v41Var = (v41) obj3;
                Boolean bool = (Boolean) obj2;
                n38 n38Var = (n38) obj;
                ((ubf) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof djd;
                int i2 = this.c;
                if (z) {
                    djd djdVar = (djd) tLObject;
                    mk7.w1(i2).o4(djdVar.users, false);
                    mk7.w1(i2).h4(djdVar.chats, false);
                    TL_stars.StarGift starGift = djdVar.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (tL_starGiftUnique == null) {
                            h7b.v(i2, false).b0(tL_starGiftUnique);
                            hn9.u0(i2, tL_starGiftUnique);
                            if (!v38.p(tL_starGiftUnique)) {
                                v38.u(context2, uleVar, fj6.M0(v38.f(bool, 2131749512, 2131749511, 2131749511), null), bool);
                                break;
                            } else {
                                long j2 = tL_starGiftUnique.getResellAmount(vk.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context2);
                                        String M0 = fj6.M0(2131749477, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M0;
                                        zeVar.X = nm.X2(fj6.a0(null, null, 2131749478, v38.j(tL_starGiftUnique), v38.k(j3), v38.k(j2)));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(fj6.a0(null, null, 2131749479, v38.k(j2)), new ao6(n38Var, tL_starGiftUnique, (byte) 16));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                v38.v(context2, i2, uleVar, v41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            v38.v(context2, i2, uleVar, v41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique == null) {
                }
        }
    }

    public /* synthetic */ wt0(ze zeVar, TLObject tLObject, j5 j5Var, y26 y26Var, long j, Context context, e eVar, int i, ukc ukcVar) {
        this.d = zeVar;
        this.f = tLObject;
        this.h = j5Var;
        this.n = y26Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = ukcVar;
    }

    public /* synthetic */ wt0(uc5 uc5Var, dmd dmdVar, kvc kvcVar, pa5 pa5Var, String str, byte[] bArr, kg2 kg2Var, long j, int i) {
        this.d = uc5Var;
        this.e = dmdVar;
        this.f = kvcVar;
        this.h = pa5Var;
        this.n = str;
        this.r = bArr;
        this.s = kg2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ wt0(ubf ubfVar, TLObject tLObject, int i, Context context, ule uleVar, v41 v41Var, Boolean bool, long j, n38 n38Var) {
        this.d = ubfVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = uleVar;
        this.h = v41Var;
        this.r = bool;
        this.b = j;
        this.s = n38Var;
    }
}
