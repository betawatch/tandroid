// default package

import android.os.Bundle;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ywa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t0b b;

    public /* synthetic */ ywa(t0b t0bVar, byte b) {
        this.a = b;
        this.b = t0bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        cya cyaVar;
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        t0b t0bVar = this.b;
        switch (b) {
            case 0:
                t0bVar.e2 = (int) t0bVar.G0.c(t0b.l2);
                t0bVar.n();
                if (t0bVar.O != null) {
                    t0bVar.J1();
                }
                pza[] pzaVarArr = t0bVar.b0;
                if (pzaVarArr != null) {
                    for (pza pzaVar : pzaVarArr) {
                        if (pzaVar != null) {
                            int paddingTop = pzaVar.h.getPaddingTop();
                            cya cyaVar2 = pzaVar.h;
                            int paddingLeft = cyaVar2.getPaddingLeft();
                            int U = t0bVar.U(pzaVar.y);
                            int paddingRight = pzaVar.h.getPaddingRight();
                            cya cyaVar3 = pzaVar.h;
                            int T = t0bVar.T(t0bVar.y0());
                            cyaVar3.l3 = T;
                            cyaVar2.setPadding(paddingLeft, U, paddingRight, T);
                            an.K(pzaVar.h, new bxa(pzaVar, paddingTop - pzaVar.h.getPaddingTop(), objArr == true ? 1 : 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                t0bVar.setVisibleHeight(t0bVar.D1);
                return;
            case 2:
                dl.P(t0bVar.getContext(), t0bVar.k1, t0bVar.u1, new zwa(t0bVar));
                return;
            case 3:
                Bundle i2 = dd9.i(2, TeXSymbolParser.TYPE_ATTR);
                i2.putLong("dialog_id", -t0bVar.W0.id);
                jz6 jz6Var = new jz6(i2, null);
                jz6Var.c = t0bVar.W0;
                t0bVar.k1.presentFragment(jz6Var);
                return;
            case 4:
                e eVar = t0bVar.k1;
                nub D = nub.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j = t0bVar.c1;
                String currentLang = t0bVar.N.getCurrentLang();
                D.z0 = j;
                D.A0 = currentLang;
                D.R(null);
                D.z0 = j;
                D.A0 = currentLang;
                return;
            case 5:
                t0bVar.N.f();
                return;
            case 6:
                uxa uxaVar = t0bVar.N;
                if (uxaVar.d()) {
                    uxaVar.h();
                    return;
                } else {
                    uxaVar.f();
                    return;
                }
            case 7:
                uxa uxaVar2 = t0bVar.N;
                uxaVar2.b(uxaVar2.getCurrentLang());
                return;
            case 8:
                e eVar2 = t0bVar.k1;
                eVar2.getMessagesController().i5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new qx1(bundle), true);
                return;
            case 9:
                e eVar3 = t0bVar.k1;
                try {
                    c57 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = c57.X1;
                    mediaDataController.A0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            case 10:
                e eVar4 = t0bVar.k1;
                TLRPC.User f = eVar4.getUserConfig().f();
                dl.r(eVar4, false, null, f, false, true, false, true, new m5a((Object) t0bVar, (Object) f, (byte) 9));
                return;
            case 11:
                vxa vxaVar = t0bVar.O;
                vxaVar.getClass();
                vxaVar.i(new u99(vxaVar, (byte) 1), null);
                return;
            case 12:
                t0bVar.O.setReordering(true);
                return;
            case 13:
                break;
            case 14:
                t0bVar.r1(false);
                o3b o3bVar = t0bVar.f;
                if (o3bVar != null) {
                    o3bVar.y(true);
                } else {
                    t0bVar.e.t(true);
                }
                t0bVar.T0 = 0;
                return;
            default:
                t0bVar.j0();
                return;
        }
        while (true) {
            pza[] pzaVarArr2 = t0bVar.b0;
            if (i >= pzaVarArr2.length) {
                t0bVar.G1();
                return;
            }
            pza pzaVar2 = pzaVarArr2[i];
            if (pzaVar2 != null && (cyaVar = pzaVar2.h) != null && cyaVar.g0()) {
                return;
            } else {
                i++;
            }
        }
    }
}
