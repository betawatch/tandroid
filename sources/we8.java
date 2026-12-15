// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class we8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze8 b;
    public final /* synthetic */ s83 c;
    public final /* synthetic */ nmb d;

    public /* synthetic */ we8(ze8 ze8Var, nmb nmbVar, s83 s83Var) {
        this.a = (byte) 2;
        this.b = ze8Var;
        this.d = nmbVar;
        this.c = s83Var;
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
        s83 s83Var = this.c;
        nmb nmbVar = this.d;
        ze8 ze8Var = this.b;
        switch (b) {
            case 0:
                ef8 ef8Var = ze8Var.x;
                ze8 ze8Var2 = ef8Var.U0;
                df8 df8Var = ef8Var.p1;
                if (ze8Var2 != null) {
                    ze8Var2.a();
                }
                yjb yjbVar = new yjb(ef8Var.getContext(), 86400, s83Var);
                yjbVar.K0();
                yjbVar.L0(lj7.s1(ef8Var.d2).j1(ef8Var.c1));
                yjbVar.B1 = true;
                View[] viewPages = yjbVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof sjb) {
                    sjb sjbVar = (sjb) view4;
                    sjbVar.b(sjbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof sjb) {
                    sjb sjbVar2 = (sjb) view5;
                    sjbVar2.b(sjbVar2.a);
                }
                yjbVar.z0(false);
                yjbVar.I0(1);
                yjbVar.G0(false);
                pg6 pg6Var = nmbVar.B0;
                if (pg6Var != null) {
                    TLRPC.GroupCall groupCall = pg6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = df8Var.a();
                        TL_stories.StoryItem storyItem = df8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        pg6 pg6Var2 = nmbVar.B0;
                        int m = pg6Var2 != null ? 0 : (int) pg6Var2.m();
                        yjbVar.r1 = z;
                        yjbVar.s1 = a;
                        yjbVar.t1 = z2;
                        yjbVar.x1 = m;
                        View[] viewPages2 = yjbVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof sjb) {
                            sjb sjbVar3 = (sjb) view2;
                            sjbVar3.b(sjbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof sjb) {
                            sjb sjbVar4 = (sjb) view3;
                            sjbVar4.b(sjbVar4.a);
                        }
                        yjbVar.J1 = new pe8(ze8Var, yjbVar, (byte) 0);
                        yjbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = df8Var.a();
                TL_stories.StoryItem storyItem2 = df8Var.a;
                if (storyItem2 == null) {
                }
                pg6 pg6Var22 = nmbVar.B0;
                if (pg6Var22 != null) {
                }
                yjbVar.r1 = z;
                yjbVar.s1 = a2;
                yjbVar.t1 = z2;
                yjbVar.x1 = m;
                View[] viewPages22 = yjbVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof sjb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof sjb) {
                }
                yjbVar.J1 = new pe8(ze8Var, yjbVar, (byte) 0);
                yjbVar.show();
            case 1:
                ef8 ef8Var2 = ze8Var.x;
                ze8 ze8Var3 = ef8Var2.U0;
                if (ze8Var3 != null) {
                    ze8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s83Var, ef8Var2.getContext());
                String M0 = hi6.M0(2131748535, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.M0(2131748536, null);
                alertDialog$Builder.j(hi6.M0(2131748537, null), new pe8(ze8Var, nmbVar, (byte) 1));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                ef8 ef8Var3 = ze8Var.x;
                nmbVar.k1 = true;
                nmbVar.U();
                int i = ef8Var3.d2;
                Context context = ef8Var3.getContext();
                TL_stories.StoryItem storyItem3 = ef8Var3.p1.a;
                ke8 ke8Var = ef8Var3.D0;
                s83 s83Var2 = this.c;
                m41 m41Var = new m41(ke8Var, s83Var2);
                lb7 lb7Var = new lb7(nmbVar, (byte) 14);
                int i2 = ok9.r1;
                ok9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), m41Var, s83Var2, new byte[0], null, lb7Var);
                ze8 ze8Var4 = ef8Var3.U0;
                if (ze8Var4 != null) {
                    ze8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ we8(ze8 ze8Var, s83 s83Var, nmb nmbVar, byte b) {
        this.a = b;
        this.b = ze8Var;
        this.c = s83Var;
        this.d = nmbVar;
    }
}
