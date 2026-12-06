// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class vc8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc8 b;
    public final /* synthetic */ b83 c;
    public final /* synthetic */ dkb d;

    public /* synthetic */ vc8(yc8 yc8Var, dkb dkbVar, b83 b83Var) {
        this.a = (byte) 2;
        this.b = yc8Var;
        this.d = dkbVar;
        this.c = b83Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        View view2;
        View view3;
        byte b = this.a;
        b83 b83Var = this.c;
        dkb dkbVar = this.d;
        yc8 yc8Var = this.b;
        switch (b) {
            case 0:
                dd8 dd8Var = yc8Var.x;
                yc8 yc8Var2 = dd8Var.T0;
                cd8 cd8Var = dd8Var.o1;
                if (yc8Var2 != null) {
                    yc8Var2.a();
                }
                ohb ohbVar = new ohb(dd8Var.getContext(), 86400, b83Var);
                ohbVar.K0();
                ohbVar.L0(qh7.s1(dd8Var.c2).j1(dd8Var.b1));
                ohbVar.B1 = true;
                View[] viewPages = ohbVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof jhb) {
                    jhb jhbVar = (jhb) view4;
                    jhbVar.b(jhbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof jhb) {
                    jhb jhbVar2 = (jhb) view5;
                    jhbVar2.b(jhbVar2.a);
                }
                ohbVar.z0(false);
                ohbVar.I0(1);
                ohbVar.G0(false);
                ne6 ne6Var = dkbVar.B0;
                if (ne6Var != null) {
                    TLRPC.GroupCall groupCall = ne6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = cd8Var.a();
                        TL_stories.StoryItem storyItem = cd8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        ne6 ne6Var2 = dkbVar.B0;
                        int m = ne6Var2 != null ? 0 : (int) ne6Var2.m();
                        ohbVar.r1 = z;
                        ohbVar.s1 = a;
                        ohbVar.t1 = z2;
                        ohbVar.x1 = m;
                        View[] viewPages2 = ohbVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof jhb) {
                            jhb jhbVar3 = (jhb) view2;
                            jhbVar3.b(jhbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof jhb) {
                            jhb jhbVar4 = (jhb) view3;
                            jhbVar4.b(jhbVar4.a);
                        }
                        ohbVar.J1 = new ir6(yc8Var, ohbVar, (byte) 28);
                        ohbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = cd8Var.a();
                TL_stories.StoryItem storyItem2 = cd8Var.a;
                if (storyItem2 == null) {
                }
                ne6 ne6Var22 = dkbVar.B0;
                if (ne6Var22 != null) {
                }
                ohbVar.r1 = z;
                ohbVar.s1 = a2;
                ohbVar.t1 = z2;
                ohbVar.x1 = m;
                View[] viewPages22 = ohbVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof jhb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof jhb) {
                }
                ohbVar.J1 = new ir6(yc8Var, ohbVar, (byte) 28);
                ohbVar.show();
            case 1:
                dd8 dd8Var2 = yc8Var.x;
                yc8 yc8Var3 = dd8Var2.T0;
                if (yc8Var3 != null) {
                    yc8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b83Var, dd8Var2.getContext());
                String M0 = fg6.M0(2131748561, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131748562, null);
                alertDialog$Builder.j(fg6.M0(2131748563, null), new ir6(yc8Var, dkbVar, (byte) 29));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                dd8 dd8Var3 = yc8Var.x;
                dkbVar.k1 = true;
                dkbVar.U();
                int i = dd8Var3.c2;
                Context context = dd8Var3.getContext();
                TL_stories.StoryItem storyItem3 = dd8Var3.o1.a;
                kc8 kc8Var = dd8Var3.C0;
                b83 b83Var2 = this.c;
                h41 h41Var = new h41(kc8Var, b83Var2);
                cn7 cn7Var = new cn7(dkbVar, (byte) 12);
                int i2 = oi9.r1;
                oi9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), h41Var, b83Var2, new byte[0], null, cn7Var);
                yc8 yc8Var4 = dd8Var3.T0;
                if (yc8Var4 != null) {
                    yc8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vc8(yc8 yc8Var, b83 b83Var, dkb dkbVar, byte b) {
        this.a = b;
        this.b = yc8Var;
        this.c = b83Var;
        this.d = dkbVar;
    }
}
