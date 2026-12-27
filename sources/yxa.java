// default package

import android.os.Bundle;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s1b b;

    public /* synthetic */ yxa(s1b s1bVar, byte b) {
        this.a = b;
        this.b = s1bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        bza bzaVar;
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        s1b s1bVar = this.b;
        switch (b) {
            case 0:
                s1bVar.e2 = (int) s1bVar.G0.c(s1b.l2);
                s1bVar.n();
                if (s1bVar.O != null) {
                    s1bVar.J1();
                }
                o0b[] o0bVarArr = s1bVar.b0;
                if (o0bVarArr != null) {
                    for (o0b o0bVar : o0bVarArr) {
                        if (o0bVar != null) {
                            int paddingTop = o0bVar.h.getPaddingTop();
                            bza bzaVar2 = o0bVar.h;
                            int paddingLeft = bzaVar2.getPaddingLeft();
                            int U = s1bVar.U(o0bVar.y);
                            int paddingRight = o0bVar.h.getPaddingRight();
                            bza bzaVar3 = o0bVar.h;
                            int T = s1bVar.T(s1bVar.y0());
                            bzaVar3.l3 = T;
                            bzaVar2.setPadding(paddingLeft, U, paddingRight, T);
                            an.K(o0bVar.h, new bya(o0bVar, paddingTop - o0bVar.h.getPaddingTop(), objArr == true ? 1 : 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                s1bVar.setVisibleHeight(s1bVar.D1);
                return;
            case 2:
                dl.P(s1bVar.getContext(), s1bVar.k1, s1bVar.u1, new zxa(s1bVar));
                return;
            case 3:
                Bundle i2 = de9.i(2, TeXSymbolParser.TYPE_ATTR);
                i2.putLong("dialog_id", -s1bVar.W0.id);
                xz6 xz6Var = new xz6(i2, null);
                xz6Var.c = s1bVar.W0;
                s1bVar.k1.presentFragment(xz6Var);
                return;
            case 4:
                e eVar = s1bVar.k1;
                lvb D = lvb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j = s1bVar.c1;
                String currentLang = s1bVar.N.getCurrentLang();
                D.z0 = j;
                D.A0 = currentLang;
                D.R(null);
                D.z0 = j;
                D.A0 = currentLang;
                return;
            case 5:
                s1bVar.N.f();
                return;
            case 6:
                tya tyaVar = s1bVar.N;
                if (tyaVar.d()) {
                    tyaVar.h();
                    return;
                } else {
                    tyaVar.f();
                    return;
                }
            case 7:
                tya tyaVar2 = s1bVar.N;
                tyaVar2.b(tyaVar2.getCurrentLang());
                return;
            case 8:
                e eVar2 = s1bVar.k1;
                eVar2.getMessagesController().i5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new rx1(bundle), true);
                return;
            case 9:
                e eVar3 = s1bVar.k1;
                try {
                    q57 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = q57.X1;
                    mediaDataController.A0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 10:
                e eVar4 = s1bVar.k1;
                TLRPC.User f = eVar4.getUserConfig().f();
                dl.r(eVar4, false, null, f, false, true, false, true, new m6a((Object) s1bVar, (Object) f, (byte) 9));
                return;
            case 11:
                uya uyaVar = s1bVar.O;
                uyaVar.getClass();
                uyaVar.i(new ta9(uyaVar, (byte) 1), null);
                return;
            case 12:
                s1bVar.O.setReordering(true);
                return;
            case 13:
                break;
            case 14:
                s1bVar.r1(false);
                n4b n4bVar = s1bVar.f;
                if (n4bVar != null) {
                    n4bVar.y(true);
                } else {
                    s1bVar.e.t(true);
                }
                s1bVar.T0 = 0;
                return;
            default:
                s1bVar.j0();
                return;
        }
        while (true) {
            o0b[] o0bVarArr2 = s1bVar.b0;
            if (i >= o0bVarArr2.length) {
                s1bVar.G1();
                return;
            }
            o0b o0bVar2 = o0bVarArr2[i];
            if (o0bVar2 != null && (bzaVar = o0bVar2.h) != null && bzaVar.g0()) {
                return;
            } else {
                i++;
            }
        }
    }
}
