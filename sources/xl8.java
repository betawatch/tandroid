// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xl8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am8 b;
    public final /* synthetic */ ta3 c;
    public final /* synthetic */ gvb d;

    public /* synthetic */ xl8(am8 am8Var, gvb gvbVar, ta3 ta3Var) {
        this.a = (byte) 2;
        this.b = am8Var;
        this.d = gvbVar;
        this.c = ta3Var;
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
        ta3 ta3Var = this.c;
        gvb gvbVar = this.d;
        am8 am8Var = this.b;
        switch (b) {
            case 0:
                fm8 fm8Var = am8Var.x;
                am8 am8Var2 = fm8Var.X0;
                em8 em8Var = fm8Var.s1;
                if (am8Var2 != null) {
                    am8Var2.a();
                }
                qsb qsbVar = new qsb(fm8Var.getContext(), 86400, ta3Var);
                qsbVar.L0();
                qsbVar.M0(wp7.w1(fm8Var.g2).n1(fm8Var.f1));
                qsbVar.E1 = true;
                View[] viewPages = qsbVar.k1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof lsb) {
                    lsb lsbVar = (lsb) view4;
                    lsbVar.b(lsbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof lsb) {
                    lsb lsbVar2 = (lsb) view5;
                    lsbVar2.b(lsbVar2.a);
                }
                qsbVar.A0(false);
                qsbVar.J0(1);
                qsbVar.H0(false);
                wm6 wm6Var = gvbVar.E0;
                if (wm6Var != null) {
                    TLRPC.GroupCall groupCall = wm6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = em8Var.a();
                        TL_stories.StoryItem storyItem = em8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        wm6 wm6Var2 = gvbVar.E0;
                        int m = wm6Var2 != null ? 0 : (int) wm6Var2.m();
                        qsbVar.u1 = z;
                        qsbVar.v1 = a;
                        qsbVar.w1 = z2;
                        qsbVar.A1 = m;
                        View[] viewPages2 = qsbVar.k1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof lsb) {
                            lsb lsbVar3 = (lsb) view2;
                            lsbVar3.b(lsbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof lsb) {
                            lsb lsbVar4 = (lsb) view3;
                            lsbVar4.b(lsbVar4.a);
                        }
                        qsbVar.M1 = new hk8(am8Var, qsbVar, (byte) 3);
                        qsbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = em8Var.a();
                TL_stories.StoryItem storyItem2 = em8Var.a;
                if (storyItem2 == null) {
                }
                wm6 wm6Var22 = gvbVar.E0;
                if (wm6Var22 != null) {
                }
                qsbVar.u1 = z;
                qsbVar.v1 = a2;
                qsbVar.w1 = z2;
                qsbVar.A1 = m;
                View[] viewPages22 = qsbVar.k1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof lsb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof lsb) {
                }
                qsbVar.M1 = new hk8(am8Var, qsbVar, (byte) 3);
                qsbVar.show();
            case 1:
                fm8 fm8Var2 = am8Var.x;
                am8 am8Var3 = fm8Var2.X0;
                if (am8Var3 != null) {
                    am8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ta3Var, fm8Var2.getContext());
                String M0 = oo6.M0(2131748456, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131748457, null);
                alertDialog$Builder.j(oo6.M0(2131748458, null), new hk8(am8Var, gvbVar, (byte) 4));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                fm8 fm8Var3 = am8Var.x;
                gvbVar.n1 = true;
                gvbVar.U();
                int i = fm8Var3.g2;
                Context context = fm8Var3.getContext();
                TL_stories.StoryItem storyItem3 = fm8Var3.s1.a;
                ml8 ml8Var = fm8Var3.G0;
                ta3 ta3Var2 = this.c;
                w51 w51Var = new w51(ml8Var, ta3Var2);
                sh7 sh7Var = new sh7(gvbVar, (byte) 14);
                int i2 = as9.u1;
                as9.z0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), w51Var, ta3Var2, new byte[0], null, sh7Var);
                am8 am8Var4 = fm8Var3.X0;
                if (am8Var4 != null) {
                    am8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xl8(am8 am8Var, ta3 ta3Var, gvb gvbVar, byte b) {
        this.a = b;
        this.b = am8Var;
        this.c = ta3Var;
        this.d = gvbVar;
    }
}
