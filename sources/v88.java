// default package

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class v88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a98 b;

    public /* synthetic */ v88(a98 a98Var, byte b) {
        this.a = b;
        this.b = a98Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a98 a98Var = this.b;
        switch (b) {
            case 0:
                f98 f98Var = a98Var.x;
                n3b n3bVar = f98Var.s1.b;
                if (n3bVar != null) {
                    n3bVar.a();
                    f98Var.b1();
                }
                a98 a98Var2 = f98Var.X0;
                if (a98Var2 != null) {
                    a98Var2.a();
                    break;
                }
                break;
            case 1:
                f98 f98Var2 = a98Var.x;
                f98Var2.o0();
                a98 a98Var3 = f98Var2.X0;
                if (a98Var3 != null) {
                    a98Var3.a();
                    break;
                }
                break;
            case 2:
                a98Var.x.h3.b();
                break;
            case 3:
                f98 f98Var3 = a98Var.x;
                ut6.e0(f98Var3.g2).S1(f98Var3.f1);
                f98Var3.w1.l0(f98Var3.f1, true, false);
                a98 a98Var4 = f98Var3.X0;
                if (a98Var4 != null) {
                    a98Var4.a();
                    break;
                }
                break;
            case 4:
                f98 f98Var4 = a98Var.x;
                f98Var4.U0(f98Var4.f1);
                a98 a98Var5 = f98Var4.X0;
                if (a98Var5 != null) {
                    a98Var5.a();
                    break;
                }
                break;
            case 5:
                f98 f98Var5 = a98Var.x;
                f98Var5.U0(f98Var5.f1);
                a98 a98Var6 = f98Var5.X0;
                if (a98Var6 != null) {
                    a98Var6.a();
                    break;
                }
                break;
            case 6:
                f98 f98Var6 = a98Var.x;
                f98Var6.G0();
                a98 a98Var7 = f98Var6.X0;
                if (a98Var7 != null) {
                    a98Var7.a();
                    break;
                }
                break;
            case 7:
                f98 f98Var7 = a98Var.x;
                pm.g(f98Var7.s1.b());
                f98Var7.C0();
                a98 a98Var8 = f98Var7.X0;
                if (a98Var8 != null) {
                    a98Var8.a();
                    break;
                }
                break;
            case 8:
                f98 f98Var8 = a98Var.x;
                f98Var8.N0(false);
                a98 a98Var9 = f98Var8.X0;
                if (a98Var9 != null) {
                    a98Var9.a();
                    break;
                }
                break;
            case 9:
                f98 f98Var9 = a98Var.x;
                e98 e98Var = f98Var9.s1;
                e98Var.a.translated = false;
                z3b z3bVar = rd7.w1(f98Var9.g2).S1().k;
                i0d i0dVar = e98Var.a;
                z3bVar.k(i0dVar.dialogId, i0dVar);
                f98Var9.Z();
                f98Var9.W0(false);
                a98 a98Var10 = f98Var9.X0;
                if (a98Var10 != null) {
                    a98Var10.a();
                    break;
                }
                break;
            case 10:
                f98 f98Var10 = a98Var.x;
                e98 e98Var2 = f98Var10.s1;
                e98Var2.a.translated = true;
                f98Var10.Z();
                b98 b98Var = f98Var10.u1;
                if (b98Var != null) {
                    v9b v9bVar = ((n9b) b98Var).d;
                    v9bVar.c1 = true;
                    v9bVar.U();
                }
                z3b z3bVar2 = rd7.w1(f98Var10.g2).S1().k;
                i0d i0dVar2 = e98Var2.a;
                z3bVar2.k(i0dVar2.dialogId, i0dVar2);
                long currentTimeMillis = System.currentTimeMillis();
                r88 r88Var = new r88(a98Var, (byte) 0);
                fcf fcfVar = rd7.w1(f98Var10.g2).o4;
                i0d i0dVar3 = e98Var2.a;
                uu uuVar = new uu(r88Var, currentTimeMillis, (byte) 25);
                HashSet hashSet = fcfVar.T;
                if (i0dVar3 != null) {
                    kci kciVar = new kci((byte) 29);
                    String E0 = qaf.E0();
                    if (i0dVar3.translatedText != null && TextUtils.equals(i0dVar3.translatedLng, E0)) {
                        uuVar.run();
                    } else if (hashSet.contains(kciVar)) {
                        uuVar.run();
                    } else {
                        hashSet.add(kciVar);
                        ige igeVar = new ige();
                        igeVar.flags |= 2;
                        h1d h1dVar = new h1d();
                        h1dVar.text = i0dVar3.caption;
                        h1dVar.entities = i0dVar3.entities;
                        igeVar.text.add(h1dVar);
                        igeVar.to_lang = fcf.J(E0);
                        fcfVar.getConnectionsManager().sendRequest(igeVar, new yo0((Object) fcfVar, (Object) i0dVar3, (Object) E0, (Object) kciVar, (Object) uuVar, (Object) h1dVar, (byte) 7));
                    }
                }
                f98Var10.W0(false);
                f98Var10.L2 = true;
                f98Var10.o0.E(true);
                a98 a98Var11 = f98Var10.X0;
                if (a98Var11 != null) {
                    a98Var11.a();
                    break;
                }
                break;
            case 11:
                f98 f98Var11 = a98Var.x;
                f98Var11.G0();
                a98 a98Var12 = f98Var11.X0;
                if (a98Var12 != null) {
                    a98Var12.a();
                    break;
                }
                break;
            case 12:
                f98 f98Var12 = a98Var.x;
                pm.g(f98Var12.s1.b());
                f98Var12.C0();
                a98 a98Var13 = f98Var12.X0;
                if (a98Var13 != null) {
                    a98Var13.a();
                    break;
                }
                break;
            case 13:
                f98 f98Var13 = a98Var.x;
                f98Var13.N0(false);
                a98 a98Var14 = f98Var13.X0;
                if (a98Var14 != null) {
                    a98Var14.a();
                    break;
                }
                break;
            case 14:
                gb6 gb6Var = gb6.Q;
                if (gb6Var != null) {
                    gb6Var.H();
                }
                a98 a98Var15 = a98Var.x.X0;
                if (a98Var15 != null) {
                    a98Var15.a();
                    break;
                }
                break;
            default:
                a98Var.x.i3.b();
                break;
        }
    }
}
