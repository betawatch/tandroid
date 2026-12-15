// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ze8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf8 b;
    public final /* synthetic */ s83 c;
    public final /* synthetic */ smb d;

    public /* synthetic */ ze8(cf8 cf8Var, smb smbVar, s83 s83Var) {
        this.a = (byte) 2;
        this.b = cf8Var;
        this.d = smbVar;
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
        smb smbVar = this.d;
        cf8 cf8Var = this.b;
        switch (b) {
            case 0:
                hf8 hf8Var = cf8Var.x;
                cf8 cf8Var2 = hf8Var.U0;
                gf8 gf8Var = hf8Var.p1;
                if (cf8Var2 != null) {
                    cf8Var2.a();
                }
                dkb dkbVar = new dkb(hf8Var.getContext(), 86400, s83Var);
                dkbVar.K0();
                dkbVar.L0(oj7.s1(hf8Var.d2).j1(hf8Var.c1));
                dkbVar.B1 = true;
                View[] viewPages = dkbVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof xjb) {
                    xjb xjbVar = (xjb) view4;
                    xjbVar.b(xjbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof xjb) {
                    xjb xjbVar2 = (xjb) view5;
                    xjbVar2.b(xjbVar2.a);
                }
                dkbVar.z0(false);
                dkbVar.I0(1);
                dkbVar.G0(false);
                sg6 sg6Var = smbVar.B0;
                if (sg6Var != null) {
                    TLRPC.GroupCall groupCall = sg6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = gf8Var.a();
                        TL_stories.StoryItem storyItem = gf8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        sg6 sg6Var2 = smbVar.B0;
                        int m = sg6Var2 != null ? 0 : (int) sg6Var2.m();
                        dkbVar.r1 = z;
                        dkbVar.s1 = a;
                        dkbVar.t1 = z2;
                        dkbVar.x1 = m;
                        View[] viewPages2 = dkbVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof xjb) {
                            xjb xjbVar3 = (xjb) view2;
                            xjbVar3.b(xjbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof xjb) {
                            xjb xjbVar4 = (xjb) view3;
                            xjbVar4.b(xjbVar4.a);
                        }
                        dkbVar.J1 = new se8(cf8Var, dkbVar, (byte) 0);
                        dkbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = gf8Var.a();
                TL_stories.StoryItem storyItem2 = gf8Var.a;
                if (storyItem2 == null) {
                }
                sg6 sg6Var22 = smbVar.B0;
                if (sg6Var22 != null) {
                }
                dkbVar.r1 = z;
                dkbVar.s1 = a2;
                dkbVar.t1 = z2;
                dkbVar.x1 = m;
                View[] viewPages22 = dkbVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof xjb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof xjb) {
                }
                dkbVar.J1 = new se8(cf8Var, dkbVar, (byte) 0);
                dkbVar.show();
            case 1:
                hf8 hf8Var2 = cf8Var.x;
                cf8 cf8Var3 = hf8Var2.U0;
                if (cf8Var3 != null) {
                    cf8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s83Var, hf8Var2.getContext());
                String M0 = ki6.M0(2131748535, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131748536, null);
                alertDialog$Builder.j(ki6.M0(2131748537, null), new se8(cf8Var, smbVar, (byte) 1));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                hf8 hf8Var3 = cf8Var.x;
                smbVar.k1 = true;
                smbVar.U();
                int i = hf8Var3.d2;
                Context context = hf8Var3.getContext();
                TL_stories.StoryItem storyItem3 = hf8Var3.p1.a;
                ne8 ne8Var = hf8Var3.D0;
                s83 s83Var2 = this.c;
                m41 m41Var = new m41(ne8Var, s83Var2);
                ob7 ob7Var = new ob7(smbVar, (byte) 14);
                int i2 = rk9.r1;
                rk9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), m41Var, s83Var2, new byte[0], null, ob7Var);
                cf8 cf8Var4 = hf8Var3.U0;
                if (cf8Var4 != null) {
                    cf8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ze8(cf8 cf8Var, s83 s83Var, smb smbVar, byte b) {
        this.a = b;
        this.b = cf8Var;
        this.c = s83Var;
        this.d = smbVar;
    }
}
