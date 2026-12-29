// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vm1(yv1 yv1Var, int i) {
        this.a = (byte) 3;
        this.b = yv1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pd2 pd2Var;
        dc7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.e = yv1Var.getMessagesController().O0(Long.valueOf(yv1Var.e.id));
                if (yv1Var.h8()) {
                    bxb bxbVar = yv1Var.e;
                    if (bxbVar.in_news || !qe2.r0(bxbVar)) {
                        yv1Var.Eb = false;
                        if (z && !yv1Var.e.in_news) {
                            yv1Var.W4(true, false, true);
                            break;
                        } else {
                            yv1Var.pc(yv1Var.e.in_news ? 2131752458 : 2131752460);
                            if (z && yv1Var.e.in_news) {
                                hn1 hn1Var = yv1Var.Jb;
                                if (yv1Var.h8() && !yv1Var.isFinishing()) {
                                    yv1Var.Fb = true;
                                    nm.r(hn1Var);
                                    nm.i3(hn1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                yv1Var.hd(yv1Var.Fb);
                break;
            case 1:
                yv1Var.getNotificationsController().G(yv1Var.q6, 0L, !z);
                yv1Var.hd(false);
                yv1Var.pc(z ? 2131752269 : 2131752347);
                break;
            case 2:
                yv1Var.getMessagesController().b(!z ? 1 : 0, 0, yv1Var.q6);
                yv1Var.pc(z ? 2131752199 : 2131752395);
                break;
            case 3:
                es1 es1Var = yv1Var.E0;
                if (es1Var != null) {
                    int childCount = es1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = yv1Var.E0.getChildAt(i);
                        if ((childAt instanceof pd2) && (messageObject = (pd2Var = (pd2) childAt).getMessageObject()) != null && messageObject.U(yv1Var.Z3)) {
                            pd2Var.d4(z ? 1 : 0, true, true);
                        }
                    }
                }
                yv1Var.Z3 = null;
                break;
            default:
                yv1Var.Bd(0, z);
                break;
        }
    }

    public /* synthetic */ vm1(yv1 yv1Var, boolean z, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = z;
    }
}
