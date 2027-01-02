// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vl1(ku1 ku1Var, int i) {
        this.a = (byte) 3;
        this.b = ku1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nb2 nb2Var;
        n57 messageObject;
        byte b = this.a;
        boolean z = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.e = ku1Var.getMessagesController().O0(Long.valueOf(ku1Var.e.id));
                if (ku1Var.h8()) {
                    jlb jlbVar = ku1Var.e;
                    if (jlbVar.in_news || !lc2.r0(jlbVar)) {
                        ku1Var.Eb = false;
                        if (z && !ku1Var.e.in_news) {
                            ku1Var.W4(true, false, true);
                            break;
                        } else {
                            ku1Var.pc(ku1Var.e.in_news ? 2131752458 : 2131752460);
                            if (z && ku1Var.e.in_news) {
                                hm1 hm1Var = ku1Var.Jb;
                                if (ku1Var.h8() && !ku1Var.isFinishing()) {
                                    ku1Var.Fb = true;
                                    pm.r(hm1Var);
                                    pm.i3(hm1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                ku1Var.hd(ku1Var.Fb);
                break;
            case 1:
                ku1Var.getNotificationsController().L(ku1Var.q6, 0L, !z);
                ku1Var.hd(false);
                ku1Var.pc(z ? 2131752269 : 2131752347);
                break;
            case 2:
                ku1Var.getMessagesController().b(!z ? 1 : 0, 0, ku1Var.q6);
                ku1Var.pc(z ? 2131752199 : 2131752395);
                break;
            case 3:
                cr1 cr1Var = ku1Var.E0;
                if (cr1Var != null) {
                    int childCount = cr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = ku1Var.E0.getChildAt(i);
                        if ((childAt instanceof nb2) && (messageObject = (nb2Var = (nb2) childAt).getMessageObject()) != null && messageObject.U(ku1Var.Z3)) {
                            nb2Var.d4(z ? 1 : 0, true, true);
                        }
                    }
                }
                ku1Var.Z3 = null;
                break;
            default:
                ku1Var.Bd(0, z);
                break;
        }
    }

    public /* synthetic */ vl1(ku1 ku1Var, boolean z, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = z;
    }
}
