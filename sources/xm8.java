// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xm8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an8 b;
    public final /* synthetic */ ua3 c;
    public final /* synthetic */ ewb d;

    public /* synthetic */ xm8(an8 an8Var, ewb ewbVar, ua3 ua3Var) {
        this.a = (byte) 2;
        this.b = an8Var;
        this.d = ewbVar;
        this.c = ua3Var;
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
        ua3 ua3Var = this.c;
        ewb ewbVar = this.d;
        an8 an8Var = this.b;
        switch (b) {
            case 0:
                fn8 fn8Var = an8Var.x;
                an8 an8Var2 = fn8Var.X0;
                en8 en8Var = fn8Var.s1;
                if (an8Var2 != null) {
                    an8Var2.a();
                }
                ptb ptbVar = new ptb(fn8Var.getContext(), 86400, ua3Var);
                ptbVar.L0();
                ptbVar.M0(kq7.w1(fn8Var.g2).n1(fn8Var.f1));
                ptbVar.E1 = true;
                View[] viewPages = ptbVar.k1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof ktb) {
                    ktb ktbVar = (ktb) view4;
                    ktbVar.b(ktbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof ktb) {
                    ktb ktbVar2 = (ktb) view5;
                    ktbVar2.b(ktbVar2.a);
                }
                ptbVar.A0(false);
                ptbVar.J0(1);
                ptbVar.H0(false);
                ym6 ym6Var = ewbVar.E0;
                if (ym6Var != null) {
                    TLRPC.GroupCall groupCall = ym6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = en8Var.a();
                        TL_stories.StoryItem storyItem = en8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        ym6 ym6Var2 = ewbVar.E0;
                        int m = ym6Var2 != null ? 0 : (int) ym6Var2.m();
                        ptbVar.u1 = z;
                        ptbVar.v1 = a;
                        ptbVar.w1 = z2;
                        ptbVar.A1 = m;
                        View[] viewPages2 = ptbVar.k1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof ktb) {
                            ktb ktbVar3 = (ktb) view2;
                            ktbVar3.b(ktbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof ktb) {
                            ktb ktbVar4 = (ktb) view3;
                            ktbVar4.b(ktbVar4.a);
                        }
                        ptbVar.M1 = new il8(an8Var, ptbVar, (byte) 3);
                        ptbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = en8Var.a();
                TL_stories.StoryItem storyItem2 = en8Var.a;
                if (storyItem2 == null) {
                }
                ym6 ym6Var22 = ewbVar.E0;
                if (ym6Var22 != null) {
                }
                ptbVar.u1 = z;
                ptbVar.v1 = a2;
                ptbVar.w1 = z2;
                ptbVar.A1 = m;
                View[] viewPages22 = ptbVar.k1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof ktb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof ktb) {
                }
                ptbVar.M1 = new il8(an8Var, ptbVar, (byte) 3);
                ptbVar.show();
            case 1:
                fn8 fn8Var2 = an8Var.x;
                an8 an8Var3 = fn8Var2.X0;
                if (an8Var3 != null) {
                    an8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ua3Var, fn8Var2.getContext());
                String M0 = qo6.M0(2131748456, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131748457, null);
                alertDialog$Builder.j(qo6.M0(2131748458, null), new il8(an8Var, ewbVar, (byte) 4));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                fn8 fn8Var3 = an8Var.x;
                ewbVar.n1 = true;
                ewbVar.U();
                int i = fn8Var3.g2;
                Context context = fn8Var3.getContext();
                TL_stories.StoryItem storyItem3 = fn8Var3.s1.a;
                mm8 mm8Var = fn8Var3.G0;
                ua3 ua3Var2 = this.c;
                x51 x51Var = new x51(mm8Var, ua3Var2);
                gi7 gi7Var = new gi7(ewbVar, (byte) 14);
                int i2 = zs9.u1;
                zs9.z0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), x51Var, ua3Var2, new byte[0], null, gi7Var);
                an8 an8Var4 = fn8Var3.X0;
                if (an8Var4 != null) {
                    an8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xm8(an8 an8Var, ua3 ua3Var, ewb ewbVar, byte b) {
        this.a = b;
        this.b = an8Var;
        this.c = ua3Var;
        this.d = ewbVar;
    }
}
