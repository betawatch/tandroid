// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xe8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af8 b;
    public final /* synthetic */ s83 c;
    public final /* synthetic */ qmb d;

    public /* synthetic */ xe8(af8 af8Var, qmb qmbVar, s83 s83Var) {
        this.a = (byte) 2;
        this.b = af8Var;
        this.d = qmbVar;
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
        qmb qmbVar = this.d;
        af8 af8Var = this.b;
        switch (b) {
            case 0:
                ff8 ff8Var = af8Var.x;
                af8 af8Var2 = ff8Var.U0;
                ef8 ef8Var = ff8Var.p1;
                if (af8Var2 != null) {
                    af8Var2.a();
                }
                bkb bkbVar = new bkb(ff8Var.getContext(), 86400, s83Var);
                bkbVar.K0();
                bkbVar.L0(mj7.s1(ff8Var.d2).j1(ff8Var.c1));
                bkbVar.B1 = true;
                View[] viewPages = bkbVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof vjb) {
                    vjb vjbVar = (vjb) view4;
                    vjbVar.b(vjbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof vjb) {
                    vjb vjbVar2 = (vjb) view5;
                    vjbVar2.b(vjbVar2.a);
                }
                bkbVar.z0(false);
                bkbVar.I0(1);
                bkbVar.G0(false);
                qg6 qg6Var = qmbVar.B0;
                if (qg6Var != null) {
                    TLRPC.GroupCall groupCall = qg6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = ef8Var.a();
                        TL_stories.StoryItem storyItem = ef8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        qg6 qg6Var2 = qmbVar.B0;
                        int m = qg6Var2 != null ? 0 : (int) qg6Var2.m();
                        bkbVar.r1 = z;
                        bkbVar.s1 = a;
                        bkbVar.t1 = z2;
                        bkbVar.x1 = m;
                        View[] viewPages2 = bkbVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof vjb) {
                            vjb vjbVar3 = (vjb) view2;
                            vjbVar3.b(vjbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof vjb) {
                            vjb vjbVar4 = (vjb) view3;
                            vjbVar4.b(vjbVar4.a);
                        }
                        bkbVar.J1 = new qe8(af8Var, bkbVar, (byte) 0);
                        bkbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = ef8Var.a();
                TL_stories.StoryItem storyItem2 = ef8Var.a;
                if (storyItem2 == null) {
                }
                qg6 qg6Var22 = qmbVar.B0;
                if (qg6Var22 != null) {
                }
                bkbVar.r1 = z;
                bkbVar.s1 = a2;
                bkbVar.t1 = z2;
                bkbVar.x1 = m;
                View[] viewPages22 = bkbVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof vjb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof vjb) {
                }
                bkbVar.J1 = new qe8(af8Var, bkbVar, (byte) 0);
                bkbVar.show();
            case 1:
                ff8 ff8Var2 = af8Var.x;
                af8 af8Var3 = ff8Var2.U0;
                if (af8Var3 != null) {
                    af8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s83Var, ff8Var2.getContext());
                String M0 = ii6.M0(2131748535, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.M0(2131748536, null);
                alertDialog$Builder.j(ii6.M0(2131748537, null), new qe8(af8Var, qmbVar, (byte) 1));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                ff8 ff8Var3 = af8Var.x;
                qmbVar.k1 = true;
                qmbVar.U();
                int i = ff8Var3.d2;
                Context context = ff8Var3.getContext();
                TL_stories.StoryItem storyItem3 = ff8Var3.p1.a;
                le8 le8Var = ff8Var3.D0;
                s83 s83Var2 = this.c;
                m41 m41Var = new m41(le8Var, s83Var2);
                mb7 mb7Var = new mb7(qmbVar, (byte) 14);
                int i2 = pk9.r1;
                pk9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), m41Var, s83Var2, new byte[0], null, mb7Var);
                af8 af8Var4 = ff8Var3.U0;
                if (af8Var4 != null) {
                    af8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xe8(af8 af8Var, s83 s83Var, qmb qmbVar, byte b) {
        this.a = b;
        this.b = af8Var;
        this.c = s83Var;
        this.d = qmbVar;
    }
}
