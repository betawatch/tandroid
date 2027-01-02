// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class x88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a98 b;
    public final /* synthetic */ e53 c;
    public final /* synthetic */ v9b d;

    public /* synthetic */ x88(a98 a98Var, v9b v9bVar, e53 e53Var) {
        this.a = (byte) 2;
        this.b = a98Var;
        this.d = v9bVar;
        this.c = e53Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0119  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        View view2;
        View view3;
        byte b = this.a;
        e53 e53Var = this.c;
        v9b v9bVar = this.d;
        a98 a98Var = this.b;
        switch (b) {
            case 0:
                f98 f98Var = a98Var.x;
                a98 a98Var2 = f98Var.X0;
                e98 e98Var = f98Var.s1;
                if (a98Var2 != null) {
                    a98Var2.a();
                }
                j7b j7bVar = new j7b(f98Var.getContext(), 86400, e53Var);
                j7bVar.L0();
                j7bVar.M0(rd7.w1(f98Var.g2).n1(f98Var.f1));
                j7bVar.E1 = true;
                View[] viewPages = j7bVar.k1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof e7b) {
                    e7b e7bVar = (e7b) view4;
                    e7bVar.b(e7bVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof e7b) {
                    e7b e7bVar2 = (e7b) view5;
                    e7bVar2.b(e7bVar2.a);
                }
                j7bVar.A0(false);
                j7bVar.J0(1);
                j7bVar.H0(false);
                gb6 gb6Var = v9bVar.E0;
                if (gb6Var != null) {
                    lwb lwbVar = gb6Var.s;
                    if (lwbVar == null ? true : lwbVar.messages_enabled) {
                        z = true;
                        boolean a = e98Var.a();
                        i0d i0dVar = e98Var.a;
                        boolean z2 = i0dVar == null && i0dVar.pinned;
                        gb6 gb6Var2 = v9bVar.E0;
                        int m = gb6Var2 != null ? 0 : (int) gb6Var2.m();
                        j7bVar.u1 = z;
                        j7bVar.v1 = a;
                        j7bVar.w1 = z2;
                        j7bVar.A1 = m;
                        View[] viewPages2 = j7bVar.k1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof e7b) {
                            e7b e7bVar3 = (e7b) view2;
                            e7bVar3.b(e7bVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof e7b) {
                            e7b e7bVar4 = (e7b) view3;
                            e7bVar4.b(e7bVar4.a);
                        }
                        j7bVar.M1 = new n78(a98Var, j7bVar, (byte) 3);
                        j7bVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = e98Var.a();
                i0d i0dVar2 = e98Var.a;
                if (i0dVar2 == null) {
                }
                gb6 gb6Var22 = v9bVar.E0;
                if (gb6Var22 != null) {
                }
                j7bVar.u1 = z;
                j7bVar.v1 = a2;
                j7bVar.w1 = z2;
                j7bVar.A1 = m;
                View[] viewPages22 = j7bVar.k1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof e7b) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof e7b) {
                }
                j7bVar.M1 = new n78(a98Var, j7bVar, (byte) 3);
                j7bVar.show();
            case 1:
                f98 f98Var2 = a98Var.x;
                a98 a98Var3 = f98Var2.X0;
                if (a98Var3 != null) {
                    a98Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e53Var, f98Var2.getContext());
                String M0 = md6.M0(2131748453, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131748454, null);
                alertDialog$Builder.j(md6.M0(2131748455, null), new n78(a98Var, v9bVar, (byte) 4));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                f98 f98Var3 = a98Var.x;
                v9bVar.n1 = true;
                v9bVar.U();
                int i = f98Var3.g2;
                Context context = f98Var3.getContext();
                i0d i0dVar3 = f98Var3.s1.a;
                m88 m88Var = f98Var3.G0;
                e53 e53Var2 = this.c;
                d41 d41Var = new d41(m88Var, e53Var2);
                w57 w57Var = new w57(v9bVar, (byte) 14);
                int i2 = ic9.u1;
                ic9.z0(i, context, i0dVar3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(i0dVar3.id))), d41Var, e53Var2, new byte[0], null, w57Var);
                a98 a98Var4 = f98Var3.X0;
                if (a98Var4 != null) {
                    a98Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x88(a98 a98Var, e53 e53Var, v9b v9bVar, byte b) {
        this.a = b;
        this.b = a98Var;
        this.c = e53Var;
        this.d = v9bVar;
    }
}
